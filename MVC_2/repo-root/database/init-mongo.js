db = db.getSiblingDB("rumor_db");

// collections
db.createCollection("users");
db.createCollection("rumours");
db.createCollection("reports");

// indexes
db.reports.createIndex({ reporterUserId: 1, rumourId: 1 }, { unique: true });
db.rumours.createIndex({ reportCount: -1 });

