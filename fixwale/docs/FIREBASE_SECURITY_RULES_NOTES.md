## Notes on Free-tier Security Rules

- Reads are public where necessary (e.g., providers, categories), writes are restricted to owners
- Chat messages immutable; visible to participants only
- Reviews writable by the booking user
- Admin operations: add `admins/{uid}` document in Firestore to grant elevated rights

