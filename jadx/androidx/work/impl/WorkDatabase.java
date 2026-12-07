package androidx.work.impl;

import android.content.Context;
import androidx.annotation.c1;
import androidx.room.f3;
import androidx.room.u1;
import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import v3.e;

/* JADX INFO: compiled from: WorkDatabase.kt */
/* JADX INFO: loaded from: classes3.dex */
@f3({androidx.work.g.class, androidx.work.impl.model.h0.class})
@androidx.room.o(autoMigrations = {@androidx.room.e(from = 13, to = 14), @androidx.room.e(from = 14, spec = b.class, to = 15), @androidx.room.e(from = 16, to = 17), @androidx.room.e(from = 17, to = 18), @androidx.room.e(from = 18, to = 19), @androidx.room.e(from = 19, spec = c.class, to = 20), @androidx.room.e(from = 20, to = 21), @androidx.room.e(from = 22, to = 23)}, entities = {androidx.work.impl.model.a.class, androidx.work.impl.model.x.class, androidx.work.impl.model.e0.class, androidx.work.impl.model.l.class, androidx.work.impl.model.q.class, androidx.work.impl.model.t.class, androidx.work.impl.model.d.class}, version = 23)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "Landroidx/room/u1;", "<init>", "()V", "Landroidx/work/impl/model/y;", "y0", "()Landroidx/work/impl/model/y;", "Landroidx/work/impl/model/b;", "s0", "()Landroidx/work/impl/model/b;", "Landroidx/work/impl/model/f0;", "z0", "()Landroidx/work/impl/model/f0;", "Landroidx/work/impl/model/m;", "v0", "()Landroidx/work/impl/model/m;", "Landroidx/work/impl/model/r;", "w0", "()Landroidx/work/impl/model/r;", "Landroidx/work/impl/model/u;", "x0", "()Landroidx/work/impl/model/u;", "Landroidx/work/impl/model/e;", "t0", "()Landroidx/work/impl/model/e;", "Landroidx/work/impl/model/g;", "u0", "()Landroidx/work/impl/model/g;", "r", "a", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public abstract class WorkDatabase extends u1 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    public static final a f65043r = new a();

    /* JADX INFO: compiled from: WorkDatabase.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/work/impl/WorkDatabase$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/concurrent/Executor;", "queryExecutor", "Landroidx/work/b;", "clock", "", "useTestDatabase", "Landroidx/work/impl/WorkDatabase;", "b", "(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/work/b;Z)Landroidx/work/impl/WorkDatabase;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final v3.e c(Context context, e.b configuration) {
            Intrinsics.p(configuration, "configuration");
            e.b.a aVarA = e.b.f119220f.a(context);
            aVarA.d(configuration.f119222b);
            aVarA.c(configuration.f119223c);
            aVarA.e(true);
            aVarA.a(true);
            return new androidx.sqlite.db.framework.j().a(aVarA.b());
        }

        @JvmStatic
        @qd.l
        public final WorkDatabase b(@qd.l final Context context, @qd.l Executor queryExecutor, @qd.l androidx.work.b clock, boolean z10) {
            u1.a aVarA;
            Intrinsics.p(context, "context");
            Intrinsics.p(queryExecutor, "queryExecutor");
            Intrinsics.p(clock, "clock");
            if (z10) {
                aVarA = androidx.room.m1.d(context, WorkDatabase.class);
                aVarA.e();
            } else {
                aVarA = androidx.room.m1.a(context, WorkDatabase.class, "androidx.work.workdb");
                aVarA.t(new e.c() { // from class: androidx.work.impl.h0
                    @Override // v3.e.c
                    public final v3.e a(e.b bVar) {
                        return WorkDatabase.a.c(context, bVar);
                    }
                });
            }
            return (WorkDatabase) aVarA.C(queryExecutor).b(new d(clock)).c(k.f65402c).c(new u(context, 2, 3)).c(l.f65448c).c(m.f65454c).c(new u(context, 5, 6)).c(n.f65676c).c(o.f65677c).c(p.f65679c).c(new e1(context)).c(new u(context, 10, 11)).c(g.f65353c).c(h.f65371c).c(i.f65382c).c(j.f65387c).c(new u(context, 21, 22)).n().f();
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmStatic
    @qd.l
    public static final WorkDatabase r0(@qd.l Context context, @qd.l Executor executor, @qd.l androidx.work.b bVar, boolean z10) {
        return f65043r.b(context, executor, bVar, z10);
    }

    @qd.l
    public abstract androidx.work.impl.model.b s0();

    @qd.l
    public abstract androidx.work.impl.model.e t0();

    @qd.l
    public abstract androidx.work.impl.model.g u0();

    @qd.l
    public abstract androidx.work.impl.model.m v0();

    @qd.l
    public abstract androidx.work.impl.model.r w0();

    @qd.l
    public abstract androidx.work.impl.model.u x0();

    @qd.l
    public abstract androidx.work.impl.model.y y0();

    @qd.l
    public abstract androidx.work.impl.model.f0 z0();
}