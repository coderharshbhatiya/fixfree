import functions from 'firebase-functions';
import admin from 'firebase-admin';

admin.initializeApp();
const db = admin.firestore();

// Utility: send push notification
async function sendToUser(userId, payload) {
  const tokenDoc = await db.collection('users').doc(userId).get();
  const token = tokenDoc.get('fcmToken');
  if (!token) return;
  await admin.messaging().send({ token, notification: payload.notification, data: payload.data || {} });
}

// onRequestCreated → notify nearby providers (by pinCode and category)
export const onRequestCreated = functions.firestore
  .document('requests/{requestId}')
  .onCreate(async (snap) => {
    const request = snap.data();
    const { pinCode, categoryId } = request;
    if (!pinCode || !categoryId) return;

    const providersSnap = await db
      .collection('providers')
      .where('servicePinCodes', 'array-contains', pinCode)
      .where('serviceCategoryIds', 'array-contains', categoryId)
      .get();

    const batchSends = [];
    providersSnap.forEach((doc) => {
      const provider = doc.data();
      if (!provider.userId) return;
      batchSends.push(
        sendToUser(provider.userId, {
          notification: {
            title: 'New request near you',
            body: `${request.title || 'Service request'} in ${pinCode}`,
          },
          data: {
            type: 'new_request',
            requestId: snap.id,
          },
        })
      );
    });
    await Promise.all(batchSends);
  });

// onBidSubmitted → notify the requesting user
export const onBidSubmitted = functions.firestore
  .document('bids/{bidId}')
  .onCreate(async (snap) => {
    const bid = snap.data();
    const requestDoc = await db.collection('requests').doc(bid.requestId).get();
    if (!requestDoc.exists) return;
    const request = requestDoc.data();
    await sendToUser(request.userId, {
      notification: {
        title: 'You got a new bid!',
        body: `Bid: ₹${bid.amount} from a provider`,
      },
      data: { type: 'new_bid', requestId: bid.requestId, bidId: snap.id },
    });
  });

// onJobCompleted → update provider rating aggregates and unlock referral badge
export const onBookingUpdated = functions.firestore
  .document('bookings/{bookingId}')
  .onUpdate(async (change) => {
    const before = change.before.data();
    const after = change.after.data();
    if (before.status === 'completed' || after.status !== 'completed') return;

    const providerId = after.providerId;
    const providerRef = db.collection('providers').doc(providerId);
    await db.runTransaction(async (tx) => {
      const providerDoc = await tx.get(providerRef);
      const stats = providerDoc.get('stats') || { completedJobs: 0, ratingSum: 0, ratingCount: 0 };
      const newStats = { ...stats, completedJobs: (stats.completedJobs || 0) + 1 };
      tx.update(providerRef, { stats: newStats, badges: admin.firestore.FieldValue.arrayUnion('Fast Responder') });
    });
  });

