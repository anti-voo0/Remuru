package androidx.work.impl;

import androidx.room.u1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkDatabase.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/work/impl/d;", "Landroidx/room/u1$b;", "Landroidx/work/b;", "clock", "<init>", "(Landroidx/work/b;)V", "Lv3/d;", "db", "", "f", "(Lv3/d;)V", "a", "Landroidx/work/b;", "g", "()Landroidx/work/b;", "", "i", "()Ljava/lang/String;", "pruneSQL", "", "h", "()J", "pruneDate", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d extends u1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.work.b f65306a;

    public d(@qd.l androidx.work.b clock) {
        Intrinsics.p(clock, "clock");
        this.f65306a = clock;
    }

    private final long h() {
        return this.f65306a.currentTimeMillis() - i0.f65385c;
    }

    private final String i() {
        return android.support.v4.media.session.b.a(new StringBuilder("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < "), h(), " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
    }

    @Override // androidx.room.u1.b
    public void f(@qd.l v3.d db2) {
        Intrinsics.p(db2, "db");
        db2.u0();
        try {
            db2.J2(i());
            db2.d3();
        } finally {
            db2.l3();
        }
    }

    @qd.l
    public final androidx.work.b g() {
        return this.f65306a;
    }
}