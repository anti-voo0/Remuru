package androidx.work.impl;

/* JADX INFO: compiled from: WorkDatabase_AutoMigration_18_19_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
final class r0 extends androidx.room.migration.b {
    public r0() {
        super(18, 19);
    }

    @Override // androidx.room.migration.b
    public void b(@androidx.annotation.o0 final v3.d db2) {
        db2.J2("ALTER TABLE `WorkSpec` ADD COLUMN `stop_reason` INTEGER NOT NULL DEFAULT -256");
    }
}