package androidx.work.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkDatabaseMigrations.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/l;", "Landroidx/room/migration/b;", "<init>", "()V", "Lv3/d;", "db", "", "b", "(Lv3/d;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class l extends androidx.room.migration.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final l f65448c = new l();

    private l() {
        super(3, 4);
    }

    @Override // androidx.room.migration.b
    public void b(@qd.l v3.d db2) {
        Intrinsics.p(db2, "db");
        db2.J2("\n    UPDATE workspec SET schedule_requested_at = 0\n    WHERE state NOT IN (2, 3, 5)\n        AND schedule_requested_at = -1\n        AND interval_duration <> 0\n    ");
    }
}