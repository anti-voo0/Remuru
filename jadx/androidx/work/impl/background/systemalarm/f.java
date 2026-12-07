package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.c1;
import androidx.annotation.n1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.work.d0;
import androidx.work.impl.background.systemalarm.g;
import androidx.work.impl.constraints.b;
import androidx.work.impl.constraints.j;
import androidx.work.impl.constraints.trackers.n;
import androidx.work.impl.model.p;
import androidx.work.impl.model.x;
import androidx.work.impl.utils.p0;
import androidx.work.impl.utils.w0;
import androidx.work.impl.z;
import java.util.Objects;
import java.util.concurrent.Executor;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: DelayMetCommandHandler.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class f implements androidx.work.impl.constraints.f, w0.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f65132o = d0.i("DelayMetCommandHandler");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f65133p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f65134q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f65135r = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f65136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p f65138c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f65139d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.work.impl.constraints.i f65140e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f65141f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f65142g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f65143h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f65144i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @q0
    private PowerManager.WakeLock f65145j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f65146k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final z f65147l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final m0 f65148m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile m2 f65149n;

    f(@o0 Context context, int startId, @o0 g dispatcher, @o0 z startStopToken) {
        this.f65136a = context;
        this.f65137b = startId;
        this.f65139d = dispatcher;
        this.f65138c = startStopToken.a();
        this.f65147l = startStopToken;
        n nVarT = dispatcher.g().T();
        this.f65143h = dispatcher.f().d();
        this.f65144i = dispatcher.f().c();
        this.f65148m = dispatcher.f().a();
        this.f65140e = new androidx.work.impl.constraints.i(nVarT);
        this.f65146k = false;
        this.f65142g = 0;
        this.f65141f = new Object();
    }

    private void d() {
        synchronized (this.f65141f) {
            try {
                if (this.f65149n != null) {
                    this.f65149n.d(null);
                }
                this.f65139d.h().d(this.f65138c);
                PowerManager.WakeLock wakeLock = this.f65145j;
                if (wakeLock != null && wakeLock.isHeld()) {
                    d0 d0VarE = d0.e();
                    Objects.toString(this.f65145j);
                    Objects.toString(this.f65138c);
                    d0VarE.getClass();
                    this.f65145j.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        if (this.f65142g != 0) {
            d0 d0VarE = d0.e();
            Objects.toString(this.f65138c);
            d0VarE.getClass();
            return;
        }
        this.f65142g = 1;
        d0 d0VarE2 = d0.e();
        Objects.toString(this.f65138c);
        d0VarE2.getClass();
        if (this.f65139d.e().p(this.f65147l)) {
            this.f65139d.h().c(this.f65138c, 600000L, this);
        } else {
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        this.f65138c.f();
        if (this.f65142g >= 2) {
            d0.e().getClass();
            return;
        }
        this.f65142g = 2;
        d0.e().getClass();
        this.f65144i.execute(new g.b(this.f65139d, b.g(this.f65136a, this.f65138c), this.f65137b));
        if (!this.f65139d.e().l(this.f65138c.f())) {
            d0.e().getClass();
            return;
        }
        d0.e().getClass();
        this.f65144i.execute(new g.b(this.f65139d, b.f(this.f65136a, this.f65138c), this.f65137b));
    }

    @Override // androidx.work.impl.utils.w0.a
    public void a(@o0 p id2) {
        d0 d0VarE = d0.e();
        Objects.toString(id2);
        d0VarE.getClass();
        this.f65143h.execute(new d(this));
    }

    @Override // androidx.work.impl.constraints.f
    public void e(@o0 x workSpec, @o0 androidx.work.impl.constraints.b state) {
        if (state instanceof b.a) {
            this.f65143h.execute(new e(this));
        } else {
            this.f65143h.execute(new d(this));
        }
    }

    @n1
    void f() {
        String strF = this.f65138c.f();
        Context context = this.f65136a;
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(strF, " (");
        sbA.append(this.f65137b);
        sbA.append(")");
        this.f65145j = p0.b(context, sbA.toString());
        d0 d0VarE = d0.e();
        Objects.toString(this.f65145j);
        d0VarE.getClass();
        this.f65145j.acquire();
        x xVarG = this.f65139d.g().U().y0().G(strF);
        if (xVarG == null) {
            this.f65143h.execute(new d(this));
            return;
        }
        boolean zJ = xVarG.J();
        this.f65146k = zJ;
        if (zJ) {
            this.f65149n = j.c(this.f65140e, xVarG, this.f65148m, this);
        } else {
            d0.e().getClass();
            this.f65143h.execute(new e(this));
        }
    }

    void g(boolean needsReschedule) {
        d0 d0VarE = d0.e();
        Objects.toString(this.f65138c);
        d0VarE.getClass();
        d();
        if (needsReschedule) {
            this.f65144i.execute(new g.b(this.f65139d, b.f(this.f65136a, this.f65138c), this.f65137b));
        }
        if (this.f65146k) {
            this.f65144i.execute(new g.b(this.f65139d, b.a(this.f65136a), this.f65137b));
        }
    }
}