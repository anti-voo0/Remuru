package androidx.work.impl;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkDatabaseMigrations.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/work/impl/u;", "Landroidx/room/migration/b;", "Landroid/content/Context;", "mContext", "", "startVersion", "endVersion", "<init>", "(Landroid/content/Context;II)V", "Lv3/d;", "db", "", "b", "(Lv3/d;)V", "c", "Landroid/content/Context;", "()Landroid/content/Context;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class u extends androidx.room.migration.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Context f65703c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(@qd.l Context mContext, int i10, int i11) {
        super(i10, i11);
        Intrinsics.p(mContext, "mContext");
        this.f65703c = mContext;
    }

    @Override // androidx.room.migration.b
    public void b(@qd.l v3.d db2) {
        Intrinsics.p(db2, "db");
        if (this.f62467b >= 10) {
            db2.f3("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
        } else {
            this.f65703c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
        }
    }

    @qd.l
    public final Context c() {
        return this.f65703c;
    }
}