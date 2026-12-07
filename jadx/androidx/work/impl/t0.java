package androidx.work.impl;

/* JADX INFO: compiled from: WorkDatabase_AutoMigration_20_21_Impl.java */
/* JADX INFO: loaded from: classes3.dex */
final class t0 extends androidx.room.migration.b {
    public t0() {
        super(20, 21);
    }

    @Override // androidx.room.migration.b
    public void b(@androidx.annotation.o0 final v3.d db2) {
        db2.J2("ALTER TABLE `WorkSpec` ADD COLUMN `required_network_request` BLOB NOT NULL DEFAULT x''");
    }
}