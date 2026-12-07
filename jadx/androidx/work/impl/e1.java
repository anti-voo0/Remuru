package androidx.work.impl;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkDatabaseMigrations.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/work/impl/e1;", "Landroidx/room/migration/b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lv3/d;", "db", "", "b", "(Lv3/d;)V", "c", "Landroid/content/Context;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e1 extends androidx.room.migration.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Context f65324c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(@qd.l Context context) {
        super(9, 10);
        Intrinsics.p(context, "context");
        this.f65324c = context;
    }

    @Override // androidx.room.migration.b
    public void b(@qd.l v3.d db2) {
        Intrinsics.p(db2, "db");
        db2.J2("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        androidx.work.impl.utils.h0.f(this.f65324c, db2);
        androidx.work.impl.utils.q.c(this.f65324c, db2);
    }
}