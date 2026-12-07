package androidx.work.impl;

/* JADX INFO: compiled from: WorkDatabase_AutoMigration_17_18_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
final class q0 extends androidx.room.migration.b {
    public q0() {
        super(17, 18);
    }

    @Override // androidx.room.migration.b
    public void b(@androidx.annotation.o0 final v3.d db2) {
        db2.J2("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807");
        db2.J2("ALTER TABLE `WorkSpec` ADD COLUMN `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0");
    }
}