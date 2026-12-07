package androidx.work.impl;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkDatabaseMigrations.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/m;", "Landroidx/room/migration/b;", "<init>", "()V", "Lv3/d;", "db", "", "b", "(Lv3/d;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class m extends androidx.room.migration.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final m f65454c = new m();

    private m() {
        super(4, 5);
    }

    @Override // androidx.room.migration.b
    public void b(@qd.l v3.d db2) {
        Intrinsics.p(db2, "db");
        db2.J2("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
        db2.J2("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
    }
}