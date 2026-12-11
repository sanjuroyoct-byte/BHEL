const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_bhel_2027";
const BOB_UID = "bob_bhel_2027";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function pastTime(offsetMs = 5000) {
  return new Date(Date.now() - offsetMs);
}

function futureTime(offsetMs = 60000) {
  return new Date(Date.now() + offsetMs);
}

function validUserProfile(uid, ts = pastTime()) {
  return {
    userId: uid,
    candidateName: "Arjun Electrical",
    email: "arjun@example.com",
    themeMode: "dark",
    targetExamEpochDay: 20845,
    dailyTargetMinutes: 480,
    lastTopicId: "ee_05_machines",
    plannerStartEpochDay: 20800,
    lastSyncedEpochMillis: Date.now(),
    createdAt: ts,
    updatedAt: ts,
  };
}

function validSubtopicProgress(ts = pastTime()) {
  return {
    topicId: "ee_01_basic",
    completed: true,
    needsRevision: false,
    weak: false,
    bookmarked: true,
    personalNotes: "KVL sum of voltages in closed loop is zero.",
    clientUpdatedAt: Date.now(),
    createdAt: ts,
    updatedAt: ts,
  };
}

function validPlannerTask(ts = pastTime()) {
  return {
    dayNumber: 1,
    sortOrder: 0,
    subject: "Electrical Engineering",
    topicId: "ee_01_basic",
    topicTitle: "Basic Electrical Engineering",
    subtopicId: "ee_01_sub_01",
    subtopicTitle: "Basic terminology and their concept",
    durationMinutes: 60,
    taskType: "CORE_STUDY",
    spacedLabel: "",
    completed: true,
    testScoreCorrect: 4,
    testScoreTotal: 5,
    revisionStatus: "FIRST_PASS",
    rescheduled: false,
    clientUpdatedAt: Date.now(),
    createdAt: ts,
    updatedAt: ts,
  };
}

function validMockResult(ts = pastTime()) {
  return {
    testId: "mock_full_01",
    testTitle: "BHEL ST 2027 Full Mock Test 1 (150Q)",
    totalQuestions: 150,
    correctCount: 112,
    wrongCount: 20,
    unattemptedCount: 18,
    netScore: 107.0,
    maxScore: 150.0,
    negativeMarksDeducted: 5.0,
    accuracyPercent: 85,
    durationSeconds: 6840,
    dayKey: "2026-12-10",
    clientTimestampMillis: Date.now(),
    questionIdsSerialized: "q_001,q_002,q_003",
    answersSerialized: "q_001:1,q_002:0",
    markedForReviewSerialized: "q_003",
    autoSubmitted: false,
    createdAt: ts,
    updatedAt: ts,
  };
}

function validMistakeNote(ts = pastTime()) {
  return {
    topicId: "ee_05_machines",
    subject: "Electrical Engineering",
    wrongCount: 2,
    retestCorrectCount: 0,
    lastWrongOptionIndex: 2,
    resolved: false,
    personalNote: "Check synchronous speed formula Ns = 120f/P.",
    lastMistakeDayKey: "2026-12-10",
    lastMistakeMillis: Date.now(),
    lastRetestedMillis: 0,
    createdAt: ts,
    updatedAt: ts,
  };
}

function validStudyLog(ts = pastTime()) {
  return {
    dayKey: "2026-12-10",
    epochDay: 20797,
    minutesStudied: 60,
    subject: "Electrical Engineering",
    topicId: "ee_01_basic",
    source: "PLANNER_TASK",
    referenceId: "task_d1_01",
    clientTimestampMillis: Date.now(),
    createdAt: ts,
    updatedAt: ts,
  };
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user: denied across all collections and subcollections", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("users").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set(validUserProfile(ALICE_UID))
  );
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("subtopic_progress")
      .get()
  );
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("mock_results")
      .doc("attempt_1")
      .set(validMockResult())
  );
});

test("UserProfile: owner create/update/read succeeds; cross-user, ghost fields, future timestamps, and immutable edits fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = pastTime(10000);

  // Valid create
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set(validUserProfile(ALICE_UID, created))
  );

  // Owner read succeeds; collection list denied
  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).get());
  await assertFails(aliceDb.collection("users").get());

  // Cross-user PII read & write denied
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).update({
      candidateName: "Hijacked",
      updatedAt: pastTime(1000),
    })
  );

  // Valid partial update preserving userId & createdAt
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      candidateName: "Arjun ST 2027",
      dailyTargetMinutes: 540,
      updatedAt: pastTime(1000),
    })
  );

  // Reject createdAt mutation
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: pastTime(500),
      updatedAt: pastTime(500),
    })
  );

  // Reject shadow/ghost field injection
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: pastTime(500),
    })
  );

  // Reject future timestamp tampering
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      candidateName: "Tampered",
      updatedAt: futureTime(),
    })
  );

  // Reject out-of-bounds dailyTargetMinutes
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      dailyTargetMinutes: 9999,
      updatedAt: pastTime(500),
    })
  );
});

test("SubtopicProgress: owner CRUD & list succeed; cross-user, @DocumentId id key, and oversized notes fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = pastTime(10000);
  const aliceSubCol = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("subtopic_progress");

  // Empty subcollection list succeeds for owner
  await assertSucceeds(aliceSubCol.get());

  // Valid create
  await assertSucceeds(
    aliceSubCol.doc("ee_01_sub_01").set(validSubtopicProgress(created))
  );

  // Valid partial update
  await assertSucceeds(
    aliceSubCol.doc("ee_01_sub_01").update({
      needsRevision: true,
      personalNotes: "Revise Thevenin and Norton equivalents.",
      clientUpdatedAt: Date.now(),
      updatedAt: pastTime(1000),
    })
  );

  // Reject redundant id key (matches @DocumentId invariant)
  await assertFails(
    aliceSubCol.doc("ee_01_sub_02").set({
      ...validSubtopicProgress(created),
      id: "ee_01_sub_02",
    })
  );

  // Reject oversized personalNotes (>4000 chars)
  await assertFails(
    aliceSubCol.doc("ee_01_sub_03").set({
      ...validSubtopicProgress(created),
      personalNotes: "x".repeat(4001),
    })
  );

  // Cross-user list & get denied
  const bobRef = bobDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("subtopic_progress");
  await assertFails(bobRef.get());
  await assertFails(bobRef.doc("ee_01_sub_01").get());
});

test("PlannerTaskSync: optional testScore keys omitted or valid both succeed; invalid enum rejected", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = pastTime(10000);
  const col = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("planner_progress");

  // With scores
  await assertSucceeds(col.doc("task_d1_01").set(validPlannerTask(created)));

  // Without optional score fields (matching .filterValues { it != null })
  const withoutScores = validPlannerTask(created);
  delete withoutScores.testScoreCorrect;
  delete withoutScores.testScoreTotal;
  await assertSucceeds(col.doc("task_d1_02").set(withoutScores));

  // Partial update
  await assertSucceeds(
    col.doc("task_d1_01").update({
      revisionStatus: "REVISED",
      completed: true,
      clientUpdatedAt: Date.now(),
      updatedAt: pastTime(1000),
    })
  );

  // Invalid taskType enum rejected
  await assertFails(
    col.doc("task_d1_bad").set({
      ...validPlannerTask(created),
      taskType: "UNKNOWN_TYPE",
    })
  );

  // Invalid doc ID rejected
  await assertFails(
    col.doc("bad id with spaces").set(validPlannerTask(created))
  );
});

test("MockTestResultSync: owner create/list succeed; update denied (terminal-state lock); cross-user denied", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const col = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("mock_results");

  await assertSucceeds(col.doc("attempt_abc123").set(validMockResult()));
  await assertSucceeds(col.get());

  // Terminal-state lock: submitted mock result cannot be tampered with
  await assertFails(
    col.doc("attempt_abc123").update({
      netScore: 150.0,
      updatedAt: pastTime(1000),
    })
  );

  // Cross-user read denied
  await assertFails(
    bobDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("mock_results")
      .get()
  );
});

test("MistakeNoteSync & StudySessionLogSync: owner CRUD succeeds; cross-user & bad bounds fail", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const created = pastTime(10000);

  const mistakeCol = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("mistake_notes");
  await assertSucceeds(mistakeCol.doc("q_ee_01").set(validMistakeNote(created)));
  await assertSucceeds(
    mistakeCol.doc("q_ee_01").update({
      resolved: true,
      retestCorrectCount: 1,
      personalNote: "Mastered after retest.",
      lastRetestedMillis: Date.now(),
      updatedAt: pastTime(1000),
    })
  );
  await assertSucceeds(mistakeCol.get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("mistake_notes").get()
  );

  const logCol = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("study_logs");
  await assertSucceeds(logCol.doc("log_20797_1").set(validStudyLog(created)));
  await assertSucceeds(logCol.get());
  // Invalid source enum fails
  await assertFails(
    logCol.doc("log_20797_bad").set({
      ...validStudyLog(created),
      source: "FAKE_SOURCE",
    })
  );
  // Zero minutes fails (>= 1 required)
  await assertFails(
    logCol.doc("log_20797_zero").set({
      ...validStudyLog(created),
      minutesStudied: 0,
    })
  );
});
