package androidx.work.impl;

/* JADX INFO: compiled from: WorkDatabase_AutoMigration_22_23_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
final class u0 extends androidx.room.migration.b {
    public u0() {
        super(22, 23);
    }

    @Override // androidx.room.migration.b
    public void b(@androidx.annotation.o0 final v3.d db2) {
        db2.J2("ALTER TABLE `WorkSpec` ADD COLUMN `trace_tag` TEXT DEFAULT NULL");
    }
}