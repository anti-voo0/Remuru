package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import androidx.media3.common.o4;
import androidx.media3.common.z0;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.source.s1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ConcatenatingMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
@Deprecated
public final class j extends androidx.media3.exoplayer.source.f<e> {
    private static final int A = 5;
    private static final int B = 6;
    private static final androidx.media3.common.z0 C;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f53220w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f53221x = 2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f53222y = 3;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f53223z = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private final List<e> f53224k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private final Set<d> f53225l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("this")
    private Handler f53226m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List<e> f53227n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final IdentityHashMap<r0, e> f53228o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Map<Object, e> f53229p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Set<e> f53230q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f53231r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f53232s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f53233t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Set<d> f53234u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private s1 f53235v;

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    private static final class b extends androidx.media3.exoplayer.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f53236h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f53237i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final int[] f53238j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final int[] f53239k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final o4[] f53240l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final Object[] f53241m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final HashMap<Object, Integer> f53242n;

        public b(Collection<e> collection, s1 s1Var, boolean z10) {
            super(z10, s1Var);
            int size = collection.size();
            this.f53238j = new int[size];
            this.f53239k = new int[size];
            this.f53240l = new o4[size];
            this.f53241m = new Object[size];
            this.f53242n = new HashMap<>();
            int iY = 0;
            int iP = 0;
            int i10 = 0;
            for (e eVar : collection) {
                this.f53240l[i10] = eVar.f53245a.U0();
                this.f53239k[i10] = iY;
                this.f53238j[i10] = iP;
                iY += this.f53240l[i10].y();
                iP += this.f53240l[i10].p();
                Object[] objArr = this.f53241m;
                Object obj = eVar.f53246b;
                objArr[i10] = obj;
                this.f53242n.put(obj, Integer.valueOf(i10));
                i10++;
            }
            this.f53236h = iY;
            this.f53237i = iP;
        }

        @Override // androidx.media3.exoplayer.a
        protected int D(Object obj) {
            Integer num = this.f53242n.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // androidx.media3.exoplayer.a
        protected int E(int i10) {
            return androidx.media3.common.util.r1.m(this.f53238j, i10 + 1, false, false);
        }

        @Override // androidx.media3.exoplayer.a
        protected int F(int i10) {
            return androidx.media3.common.util.r1.m(this.f53239k, i10 + 1, false, false);
        }

        @Override // androidx.media3.exoplayer.a
        protected Object I(int i10) {
            return this.f53241m[i10];
        }

        @Override // androidx.media3.exoplayer.a
        protected int K(int i10) {
            return this.f53238j[i10];
        }

        @Override // androidx.media3.exoplayer.a
        protected int L(int i10) {
            return this.f53239k[i10];
        }

        @Override // androidx.media3.exoplayer.a
        protected o4 O(int i10) {
            return this.f53240l[i10];
        }

        @Override // androidx.media3.common.o4
        public int p() {
            return this.f53237i;
        }

        @Override // androidx.media3.common.o4
        public int y() {
            return this.f53236h;
        }
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    private static final class c extends androidx.media3.exoplayer.source.a {
        private c() {
        }

        @Override // androidx.media3.exoplayer.source.s0
        public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.exoplayer.source.s0
        public androidx.media3.common.z0 b() {
            return j.C;
        }

        @Override // androidx.media3.exoplayer.source.a
        protected void o0(@androidx.annotation.q0 androidx.media3.datasource.m1 m1Var) {
        }

        @Override // androidx.media3.exoplayer.source.a
        protected void q0() {
        }

        @Override // androidx.media3.exoplayer.source.s0
        public void r(r0 r0Var) {
        }

        @Override // androidx.media3.exoplayer.source.s0
        public void v() {
        }

        c(a aVar) {
        }
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f53243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f53244b;

        public d(Handler handler, Runnable runnable) {
            this.f53243a = handler;
            this.f53244b = runnable;
        }

        public void a() {
            this.f53243a.post(this.f53244b);
        }
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f0 f53245a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f53248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f53249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f53250f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<s0.b> f53247c = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f53246b = new Object();

        public e(s0 s0Var, boolean z10) {
            this.f53245a = new f0(s0Var, z10);
        }

        public void a(int i10, int i11) {
            this.f53248d = i10;
            this.f53249e = i11;
            this.f53250f = false;
            this.f53247c.clear();
        }
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource.java */
    private static final class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f53251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f53252b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        public final d f53253c;

        public f(int i10, T t10, @androidx.annotation.q0 d dVar) {
            this.f53251a = i10;
            this.f53252b = t10;
            this.f53253c = dVar;
        }
    }

    static {
        z0.c cVar = new z0.c();
        cVar.M(Uri.EMPTY);
        C = cVar.a();
    }

    public j(s0... s0VarArr) {
        this(false, s0VarArr);
    }

    public static /* synthetic */ boolean E0(j jVar, Message message) {
        jVar.g1(message);
        return true;
    }

    private void K0(int i10, e eVar) {
        if (i10 > 0) {
            e eVar2 = this.f53227n.get(i10 - 1);
            eVar.a(i10, ((a0) eVar2.f53245a.U0()).f52912e.y() + eVar2.f53249e);
        } else {
            eVar.a(i10, 0);
        }
        T0(i10, 1, ((a0) eVar.f53245a.U0()).f52912e.y());
        this.f53227n.add(i10, eVar);
        this.f53229p.put(eVar.f53246b, eVar);
        C0(eVar, eVar.f53245a);
        if (g0() && this.f53228o.isEmpty()) {
            this.f53230q.add(eVar);
        } else {
            w0(eVar);
        }
    }

    private void P0(int i10, Collection<e> collection) {
        Iterator<e> it = collection.iterator();
        while (it.hasNext()) {
            K0(i10, it.next());
            i10++;
        }
    }

    @androidx.annotation.b0("this")
    private void Q0(int i10, Collection<s0> collection, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 Runnable runnable) {
        com.google.common.base.j0.d((handler == null) == (runnable == null));
        Handler handler2 = this.f53226m;
        Iterator<s0> it = collection.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<s0> it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(new e(it2.next(), this.f53232s));
        }
        this.f53224k.addAll(i10, arrayList);
        if (handler2 != null && !collection.isEmpty()) {
            handler2.obtainMessage(1, new f(i10, arrayList, U0(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    private void T0(int i10, int i11, int i12) {
        while (i10 < this.f53227n.size()) {
            e eVar = this.f53227n.get(i10);
            eVar.f53248d += i11;
            eVar.f53249e += i12;
            i10++;
        }
    }

    @androidx.annotation.q0
    @androidx.annotation.b0("this")
    private d U0(@androidx.annotation.q0 Handler handler, @androidx.annotation.q0 Runnable runnable) {
        if (handler == null || runnable == null) {
            return null;
        }
        d dVar = new d(handler, runnable);
        this.f53225l.add(dVar);
        return dVar;
    }

    private void V0() {
        Iterator<e> it = this.f53230q.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.f53247c.isEmpty()) {
                w0(next);
                it.remove();
            }
        }
    }

    private synchronized void W0(Set<d> set) {
        try {
            Iterator<d> it = set.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            this.f53225l.removeAll(set);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void X0(e eVar) {
        this.f53230q.add(eVar);
        x0(eVar);
    }

    private static Object Y0(Object obj) {
        return androidx.media3.exoplayer.a.G(obj);
    }

    private static Object b1(Object obj) {
        return androidx.media3.exoplayer.a.H(obj);
    }

    private static Object c1(e eVar, Object obj) {
        return androidx.media3.exoplayer.a.J(eVar.f53246b, obj);
    }

    private Handler d1() {
        Handler handler = this.f53226m;
        handler.getClass();
        return handler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean g1(Message message) {
        switch (message.what) {
            case 1:
                Object obj = message.obj;
                androidx.media3.common.util.r1.o(obj);
                f fVar = (f) obj;
                this.f53235v = this.f53235v.i(fVar.f53251a, ((Collection) fVar.f53252b).size());
                P0(fVar.f53251a, (Collection) fVar.f53252b);
                u1(fVar.f53253c);
                return true;
            case 2:
                Object obj2 = message.obj;
                androidx.media3.common.util.r1.o(obj2);
                f fVar2 = (f) obj2;
                int i10 = fVar2.f53251a;
                int iIntValue = ((Integer) fVar2.f53252b).intValue();
                if (i10 == 0 && iIntValue == this.f53235v.getLength()) {
                    this.f53235v = this.f53235v.d();
                } else {
                    this.f53235v = this.f53235v.g(i10, iIntValue);
                }
                for (int i11 = iIntValue - 1; i11 >= i10; i11--) {
                    p1(i11);
                }
                u1(fVar2.f53253c);
                return true;
            case 3:
                Object obj3 = message.obj;
                androidx.media3.common.util.r1.o(obj3);
                f fVar3 = (f) obj3;
                s1 s1Var = this.f53235v;
                int i12 = fVar3.f53251a;
                s1 s1VarG = s1Var.g(i12, i12 + 1);
                this.f53235v = s1VarG;
                this.f53235v = s1VarG.i(((Integer) fVar3.f53252b).intValue(), 1);
                k1(fVar3.f53251a, ((Integer) fVar3.f53252b).intValue());
                u1(fVar3.f53253c);
                return true;
            case 4:
                Object obj4 = message.obj;
                androidx.media3.common.util.r1.o(obj4);
                f fVar4 = (f) obj4;
                this.f53235v = (s1) fVar4.f53252b;
                u1(fVar4.f53253c);
                return true;
            case 5:
                z1();
                return true;
            case 6:
                Object obj5 = message.obj;
                androidx.media3.common.util.r1.o(obj5);
                W0((Set) obj5);
                return true;
            default:
                throw new IllegalStateException();
        }
    }

    private void h1(e eVar) {
        if (eVar.f53250f && eVar.f53247c.isEmpty()) {
            this.f53230q.remove(eVar);
            D0(eVar);
        }
    }

    private void k1(int i10, int i11) {
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        int iY = this.f53227n.get(iMin).f53249e;
        List<e> list = this.f53227n;
        list.add(i11, list.remove(i10));
        while (iMin <= iMax) {
            e eVar = this.f53227n.get(iMin);
            eVar.f53248d = iMin;
            eVar.f53249e = iY;
            iY += ((a0) eVar.f53245a.U0()).f52912e.y();
            iMin++;
        }
    }

    @androidx.annotation.b0("this")
    private void l1(int i10, int i11, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 Runnable runnable) {
        com.google.common.base.j0.d((handler == null) == (runnable == null));
        Handler handler2 = this.f53226m;
        List<e> list = this.f53224k;
        list.add(i11, list.remove(i10));
        if (handler2 != null) {
            handler2.obtainMessage(3, new f(i10, Integer.valueOf(i11), U0(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    private void p1(int i10) {
        e eVarRemove = this.f53227n.remove(i10);
        this.f53229p.remove(eVarRemove.f53246b);
        T0(i10, -1, -((a0) eVarRemove.f53245a.U0()).f52912e.y());
        eVarRemove.f53250f = true;
        h1(eVarRemove);
    }

    @androidx.annotation.b0("this")
    private void s1(int i10, int i11, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 Runnable runnable) {
        com.google.common.base.j0.d((handler == null) == (runnable == null));
        Handler handler2 = this.f53226m;
        androidx.media3.common.util.r1.h2(this.f53224k, i10, i11);
        if (handler2 != null) {
            handler2.obtainMessage(2, new f(i10, Integer.valueOf(i11), U0(handler, runnable))).sendToTarget();
        } else {
            if (runnable == null || handler == null) {
                return;
            }
            handler.post(runnable);
        }
    }

    private void t1() {
        u1(null);
    }

    private void u1(@androidx.annotation.q0 d dVar) {
        if (!this.f53233t) {
            Handler handler = this.f53226m;
            handler.getClass();
            handler.obtainMessage(5).sendToTarget();
            this.f53233t = true;
        }
        if (dVar != null) {
            this.f53234u.add(dVar);
        }
    }

    @androidx.annotation.b0("this")
    private void v1(s1 s1Var, @androidx.annotation.q0 Handler handler, @androidx.annotation.q0 Runnable runnable) {
        com.google.common.base.j0.d((handler == null) == (runnable == null));
        Handler handler2 = this.f53226m;
        if (handler2 != null) {
            int iE1 = e1();
            if (s1Var.getLength() != iE1) {
                s1Var = s1Var.d().i(0, iE1);
            }
            handler2.obtainMessage(4, new f(0, s1Var, U0(handler, runnable))).sendToTarget();
            return;
        }
        if (s1Var.getLength() > 0) {
            s1Var = s1Var.d();
        }
        this.f53235v = s1Var;
        if (runnable == null || handler == null) {
            return;
        }
        handler.post(runnable);
    }

    private void y1(e eVar, o4 o4Var) {
        if (eVar.f53248d + 1 < this.f53227n.size()) {
            int iY = o4Var.y() - (this.f53227n.get(eVar.f53248d + 1).f53249e - eVar.f53249e);
            if (iY != 0) {
                T0(eVar.f53248d + 1, 0, iY);
            }
        }
        u1(null);
    }

    private void z1() {
        this.f53233t = false;
        Set<d> set = this.f53234u;
        this.f53234u = new HashSet();
        p0(new b(this.f53227n, this.f53235v, this.f53231r));
        Handler handler = this.f53226m;
        handler.getClass();
        handler.obtainMessage(6, set).sendToTarget();
    }

    @Override // androidx.media3.exoplayer.source.f
    protected int A0(e eVar, int i10) {
        return i10 + eVar.f53249e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.f
    public void B0(e eVar, s0 s0Var, o4 o4Var) {
        y1(eVar, o4Var);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        Object objH = androidx.media3.exoplayer.a.H(bVar.f53722a);
        s0.b bVarA = bVar.a(androidx.media3.exoplayer.a.G(bVar.f53722a));
        e eVar = this.f53229p.get(objH);
        if (eVar == null) {
            eVar = new e(new c(), this.f53232s);
            eVar.f53250f = true;
            C0(eVar, eVar.f53245a);
        }
        X0(eVar);
        eVar.f53247c.add(bVarA);
        e0 e0VarD = eVar.f53245a.D(bVarA, bVar2, j10);
        this.f53228o.put(e0VarD, eVar);
        V0();
        return e0VarD;
    }

    public synchronized void G0(int i10, s0 s0Var) {
        Q0(i10, Collections.singletonList(s0Var), null, null);
    }

    public synchronized void H0(int i10, s0 s0Var, Handler handler, Runnable runnable) {
        Q0(i10, Collections.singletonList(s0Var), handler, runnable);
    }

    public synchronized void I0(s0 s0Var) {
        G0(this.f53224k.size(), s0Var);
    }

    public synchronized void J0(s0 s0Var, Handler handler, Runnable runnable) {
        H0(this.f53224k.size(), s0Var, handler, runnable);
    }

    public synchronized void L0(int i10, Collection<s0> collection) {
        Q0(i10, collection, null, null);
    }

    public synchronized void M0(int i10, Collection<s0> collection, Handler handler, Runnable runnable) {
        Q0(i10, collection, handler, runnable);
    }

    public synchronized void N0(Collection<s0> collection) {
        Q0(this.f53224k.size(), collection, null, null);
    }

    public synchronized void O0(Collection<s0> collection, Handler handler, Runnable runnable) {
        Q0(this.f53224k.size(), collection, handler, runnable);
    }

    public synchronized void R0() {
        q1(0, e1());
    }

    public synchronized void S0(Handler handler, Runnable runnable) {
        r1(0, e1(), handler, runnable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.f
    @androidx.annotation.q0
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public s0.b y0(e eVar, s0.b bVar) {
        for (int i10 = 0; i10 < eVar.f53247c.size(); i10++) {
            if (eVar.f53247c.get(i10).f53725d == bVar.f53725d) {
                return bVar.a(androidx.media3.exoplayer.a.J(eVar.f53246b, bVar.f53722a));
            }
        }
        return null;
    }

    public synchronized s0 a1(int i10) {
        return this.f53224k.get(i10).f53245a;
    }

    @Override // androidx.media3.exoplayer.source.s0
    public androidx.media3.common.z0 b() {
        return C;
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected void d0() {
        super.d0();
        this.f53230q.clear();
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected void e0() {
    }

    public synchronized int e1() {
        return this.f53224k.size();
    }

    protected int f1(e eVar, int i10) {
        return i10 + eVar.f53249e;
    }

    public synchronized void i1(int i10, int i11) {
        l1(i10, i11, null, null);
    }

    public synchronized void j1(int i10, int i11, Handler handler, Runnable runnable) {
        l1(i10, i11, handler, runnable);
    }

    protected void m1(e eVar, s0 s0Var, o4 o4Var) {
        y1(eVar, o4Var);
    }

    public synchronized s0 n1(int i10) {
        s0 s0VarA1;
        s0VarA1 = a1(i10);
        s1(i10, i10 + 1, null, null);
        return s0VarA1;
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected synchronized void o0(@androidx.annotation.q0 androidx.media3.datasource.m1 m1Var) {
        try {
            super.o0(m1Var);
            this.f53226m = new Handler(new Handler.Callback() { // from class: androidx.media3.exoplayer.source.i
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    j.E0(this.f53217a, message);
                    return true;
                }
            });
            if (this.f53224k.isEmpty()) {
                z1();
            } else {
                this.f53235v = this.f53235v.i(0, this.f53224k.size());
                P0(0, this.f53224k);
                u1(null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized s0 o1(int i10, Handler handler, Runnable runnable) {
        s0 s0VarA1;
        s0VarA1 = a1(i10);
        s1(i10, i10 + 1, handler, runnable);
        return s0VarA1;
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected synchronized void q0() {
        try {
            super.q0();
            this.f53227n.clear();
            this.f53230q.clear();
            this.f53229p.clear();
            this.f53235v = this.f53235v.d();
            Handler handler = this.f53226m;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                this.f53226m = null;
            }
            this.f53233t = false;
            this.f53234u.clear();
            W0(this.f53225l);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void q1(int i10, int i11) {
        s1(i10, i11, null, null);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        e eVarRemove = this.f53228o.remove(r0Var);
        eVarRemove.getClass();
        eVarRemove.f53245a.r(r0Var);
        eVarRemove.f53247c.remove(((e0) r0Var).f53164a);
        if (!this.f53228o.isEmpty()) {
            V0();
        }
        h1(eVarRemove);
    }

    public synchronized void r1(int i10, int i11, Handler handler, Runnable runnable) {
        s1(i10, i11, handler, runnable);
    }

    public synchronized void w1(s1 s1Var) {
        v1(s1Var, null, null);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public synchronized o4 x() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return new b(this.f53224k, this.f53235v.getLength() != this.f53224k.size() ? this.f53235v.d().i(0, this.f53224k.size()) : this.f53235v, this.f53231r);
    }

    public synchronized void x1(s1 s1Var, Handler handler, Runnable runnable) {
        v1(s1Var, handler, runnable);
    }

    public j(boolean z10, s0... s0VarArr) {
        this(z10, false, new s1.a(0), s0VarArr);
    }

    public j(boolean z10, s1 s1Var, s0... s0VarArr) {
        this(z10, false, s1Var, s0VarArr);
    }

    public j(boolean z10, boolean z11, s1 s1Var, s0... s0VarArr) {
        for (s0 s0Var : s0VarArr) {
            s0Var.getClass();
        }
        this.f53235v = s1Var.getLength() > 0 ? s1Var.d() : s1Var;
        this.f53228o = new IdentityHashMap<>();
        this.f53229p = new HashMap();
        this.f53224k = new ArrayList();
        this.f53227n = new ArrayList();
        this.f53234u = new HashSet();
        this.f53225l = new HashSet();
        this.f53230q = new HashSet();
        this.f53231r = z10;
        this.f53232s = z11;
        N0(Arrays.asList(s0VarArr));
    }
}