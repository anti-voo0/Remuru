package androidx.camera.core.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.s0;
import androidx.camera.core.CameraControl;
import androidx.camera.core.i2;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.a0;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.f3;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.h2;
import androidx.camera.core.impl.h3;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.o1;
import androidx.camera.core.impl.p2;
import androidx.camera.core.impl.q1;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.utils.y;
import androidx.camera.core.impl.w0;
import androidx.camera.core.impl.w2;
import androidx.camera.core.impl.x;
import androidx.camera.core.impl.x2;
import androidx.camera.core.impl.z2;
import androidx.camera.core.j2;
import androidx.camera.core.m0;
import androidx.camera.core.p0;
import androidx.camera.core.processing.z0;
import androidx.camera.core.r;
import androidx.camera.core.r3;
import androidx.camera.core.u1;
import androidx.camera.core.u2;
import androidx.camera.core.v;
import androidx.camera.core.v3;
import androidx.core.util.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class CameraUseCaseAdapter implements androidx.camera.core.p {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f4991v = "CameraUseCaseAdapter";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final i0 f4992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final i0 f4993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b0 f4994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t3 f4995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f4996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final List<androidx.camera.core.t3> f4997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final List<androidx.camera.core.t3> f4998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private final o.a f4999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    @androidx.annotation.b0("mLock")
    private v3 f5000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    @o0
    private List<r> f5001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    @o0
    private final x f5002k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f5003l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private boolean f5004m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private w0 f5005n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    @androidx.annotation.b0("mLock")
    private androidx.camera.core.t3 f5006o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    @androidx.annotation.b0("mLock")
    private androidx.camera.core.streamsharing.f f5007p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @o0
    private final w2 f5008q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @o0
    private final x2 f5009r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @q0
    private final x2 f5010s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @o0
    private final i2 f5011t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @o0
    private final i2 f5012u;

    public static final class CameraException extends Exception {
        public CameraException() {
        }

        public CameraException(@o0 String str) {
            super(str);
        }

        public CameraException(@o0 Throwable th) {
            super(th);
        }
    }

    @r5.c
    public static abstract class a {
        @o0
        public static a a(@o0 String str, @o0 o1 o1Var) {
            return new androidx.camera.core.internal.a(str, o1Var);
        }

        @o0
        public abstract o1 b();

        @o0
        public abstract String c();
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        s3<?> f5013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        s3<?> f5014b;

        b(s3<?> s3Var, s3<?> s3Var2) {
            this.f5013a = s3Var;
            this.f5014b = s3Var2;
        }
    }

    public CameraUseCaseAdapter(@o0 i0 i0Var, @o0 o.a aVar, @o0 b0 b0Var, @o0 t3 t3Var) {
        x2 x2Var = new x2(i0Var.f(), a0.a());
        i2 i2Var = i2.f4235f;
        this(i0Var, null, x2Var, null, i2Var, i2Var, aVar, b0Var, t3Var);
    }

    private u1 A() {
        u1.b bVar = new u1.b();
        bVar.d0("ImageCapture-Extra");
        return bVar.build();
    }

    private u2 B() {
        u2.a aVar = new u2.a();
        aVar.U("Preview-Extra");
        u2 u2VarBuild = aVar.build();
        u2VarBuild.y0(new f());
        return u2VarBuild;
    }

    @q0
    private androidx.camera.core.streamsharing.f C(@o0 Collection<androidx.camera.core.t3> collection, boolean z10) {
        synchronized (this.f5003l) {
            try {
                Set<androidx.camera.core.t3> setM = M(collection, z10);
                if (((HashSet) setM).size() >= 2 || (O() && S(setM))) {
                    androidx.camera.core.streamsharing.f fVar = this.f5007p;
                    if (fVar != null && fVar.q0().equals(setM)) {
                        androidx.camera.core.streamsharing.f fVar2 = this.f5007p;
                        Objects.requireNonNull(fVar2);
                        return fVar2;
                    }
                    if (!a0(setM)) {
                        return null;
                    }
                    return new androidx.camera.core.streamsharing.f(this.f4992a, this.f4993b, this.f5011t, this.f5012u, setM, this.f4995d);
                }
                return null;
            } finally {
            }
        }
    }

    @o0
    public static a E(@o0 x2 x2Var, @q0 x2 x2Var2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(x2Var.h());
        sb2.append(x2Var2 == null ? "" : x2Var2.h());
        return new androidx.camera.core.internal.a(sb2.toString(), x2Var.L().L());
    }

    private static s3<?> F(@o0 t3 t3Var, @o0 androidx.camera.core.streamsharing.f fVar) {
        s3<?> s3VarK = new u2.a().build().k(false, t3Var);
        if (s3VarK == null) {
            return null;
        }
        h2 h2VarT0 = h2.t0(s3VarK);
        h2VarT0.c0(m.K);
        return fVar.B(h2VarT0).u();
    }

    private int H() {
        synchronized (this.f5003l) {
            try {
                return this.f4999h.e() == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Map<androidx.camera.core.t3, b> J(@o0 Collection<androidx.camera.core.t3> collection, @o0 t3 t3Var, @o0 t3 t3Var2) {
        HashMap map = new HashMap();
        for (androidx.camera.core.t3 t3Var3 : collection) {
            map.put(t3Var3, new b(t3Var3 instanceof androidx.camera.core.streamsharing.f ? F(t3Var, (androidx.camera.core.streamsharing.f) t3Var3) : t3Var3.k(false, t3Var), t3Var3.k(true, t3Var2)));
        }
        return map;
    }

    private int L(boolean z10) {
        int iG;
        synchronized (this.f5003l) {
            try {
                Iterator<r> it = this.f5001j.iterator();
                r rVar = null;
                while (true) {
                    iG = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    r next = it.next();
                    if (z0.d(next.g()) > 1) {
                        t.o(rVar == null, "Can only have one sharing effect.");
                        rVar = next;
                    }
                }
                if (rVar != null) {
                    iG = rVar.g();
                }
                if (z10) {
                    iG |= 3;
                }
            } finally {
            }
        }
        return iG;
    }

    @o0
    private Set<androidx.camera.core.t3> M(@o0 Collection<androidx.camera.core.t3> collection, boolean z10) {
        HashSet hashSet = new HashSet();
        int iL = L(z10);
        for (androidx.camera.core.t3 t3Var : collection) {
            t.b(!(t3Var instanceof androidx.camera.core.streamsharing.f), "Only support one level of sharing for now.");
            if (t3Var.E(iL)) {
                hashSet.add(t3Var);
            }
        }
        return hashSet;
    }

    private boolean O() {
        boolean z10;
        synchronized (this.f5003l) {
            z10 = this.f5002k.P(null) != null;
        }
        return z10;
    }

    private static boolean P(f3 f3Var, z2 z2Var) {
        w0 w0VarD = f3Var.d();
        w0 w0VarG = z2Var.g();
        if (w0VarD.i().size() != z2Var.g().i().size()) {
            return true;
        }
        for (w0.a aVar : w0VarD.i()) {
            if (!w0VarG.g(aVar) || !Objects.equals(w0VarG.c(aVar), w0VarD.c(aVar))) {
                return true;
            }
        }
        return false;
    }

    private static boolean Q(@o0 Collection<androidx.camera.core.t3> collection) {
        Iterator<androidx.camera.core.t3> it = collection.iterator();
        while (it.hasNext()) {
            if (Y(it.next().j().B())) {
                return true;
            }
        }
        return false;
    }

    @s0(markerClass = {p0.class})
    private static boolean R(@o0 Collection<androidx.camera.core.t3> collection) {
        for (androidx.camera.core.t3 t3Var : collection) {
            if (t3Var instanceof u1) {
                s3<?> s3VarJ = t3Var.j();
                w0.a aVar = q1.R;
                if (s3VarJ.g(aVar)) {
                    Integer num = (Integer) s3VarJ.c(aVar);
                    num.getClass();
                    if (num.intValue() == 1) {
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    private static boolean S(@o0 Collection<androidx.camera.core.t3> collection) {
        Iterator<androidx.camera.core.t3> it = collection.iterator();
        while (it.hasNext()) {
            if (b0(it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean T() {
        boolean z10;
        synchronized (this.f5003l) {
            z10 = true;
            if (this.f5002k.X() != 1) {
                z10 = false;
            }
        }
        return z10;
    }

    private static boolean V(@o0 Collection<androidx.camera.core.t3> collection) {
        boolean z10 = false;
        boolean z11 = false;
        for (androidx.camera.core.t3 t3Var : collection) {
            if ((t3Var instanceof u2) || (t3Var instanceof androidx.camera.core.streamsharing.f)) {
                z10 = true;
            } else if (t3Var instanceof u1) {
                z11 = true;
            }
        }
        return z10 && !z11;
    }

    private static boolean W(@o0 Collection<androidx.camera.core.t3> collection) {
        boolean z10 = false;
        boolean z11 = false;
        for (androidx.camera.core.t3 t3Var : collection) {
            if ((t3Var instanceof u2) || (t3Var instanceof androidx.camera.core.streamsharing.f)) {
                z11 = true;
            } else if (t3Var instanceof u1) {
                z10 = true;
            }
        }
        return z10 && !z11;
    }

    private static boolean X(@q0 androidx.camera.core.t3 t3Var) {
        return t3Var instanceof u1;
    }

    private static boolean Y(@o0 m0 m0Var) {
        return (m0Var.a() == 10) || (m0Var.b() != 1 && m0Var.b() != 0);
    }

    private static boolean Z(@q0 androidx.camera.core.t3 t3Var) {
        return t3Var instanceof u2;
    }

    static boolean a0(@o0 Collection<androidx.camera.core.t3> collection) {
        int[] iArr = {1, 2, 4};
        HashSet hashSet = new HashSet();
        for (androidx.camera.core.t3 t3Var : collection) {
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = iArr[i10];
                if (t3Var.E(i11)) {
                    if (hashSet.contains(Integer.valueOf(i11))) {
                        return false;
                    }
                    hashSet.add(Integer.valueOf(i11));
                }
            }
        }
        return true;
    }

    private static boolean b0(@q0 androidx.camera.core.t3 t3Var) {
        if (t3Var != null) {
            if (!t3Var.j().g(s3.F)) {
                t3Var.toString();
            } else if (t3Var.j().l0() == t3.b.VIDEO_CAPTURE) {
                return true;
            }
        }
        return false;
    }

    private void d0() {
        synchronized (this.f5003l) {
            try {
                if (this.f5005n != null) {
                    this.f4992a.m().k(this.f5005n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void e(r3 r3Var) {
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(r3Var.p().getWidth(), r3Var.p().getHeight());
        surfaceTexture.detachFromGLContext();
        final Surface surface = new Surface(surfaceTexture);
        r3Var.u(surface, androidx.camera.core.impl.utils.executor.c.b(), new androidx.core.util.e() { // from class: androidx.camera.core.internal.e
            @Override // androidx.core.util.e
            public final void accept(Object obj) {
                CameraUseCaseAdapter.k(surface, surfaceTexture, (r3.g) obj);
            }
        });
    }

    @o0
    private static List<r> f0(@o0 List<r> list, @o0 Collection<androidx.camera.core.t3> collection) {
        ArrayList arrayList = new ArrayList(list);
        for (androidx.camera.core.t3 t3Var : collection) {
            t3Var.V(null);
            for (r rVar : list) {
                if (t3Var.E(rVar.g())) {
                    t.o(t3Var.l() == null, t3Var + " already has effect" + t3Var.l());
                    t3Var.V(rVar);
                    arrayList.remove(rVar);
                }
            }
        }
        return arrayList;
    }

    @m1
    static void h0(@o0 List<r> list, @o0 Collection<androidx.camera.core.t3> collection, @o0 Collection<androidx.camera.core.t3> collection2) {
        List<r> listF0 = f0(list, collection);
        ArrayList arrayList = new ArrayList(collection2);
        arrayList.removeAll(collection);
        List<r> listF02 = f0(listF0, arrayList);
        if (((ArrayList) listF02).size() > 0) {
            j2.q("CameraUseCaseAdapter", "Unused effects: " + listF02);
        }
    }

    public static /* synthetic */ void k(Surface surface, SurfaceTexture surfaceTexture, r3.g gVar) {
        surface.release();
        surfaceTexture.release();
    }

    private void k0(@o0 Map<androidx.camera.core.t3, f3> map, @o0 Collection<androidx.camera.core.t3> collection) {
        Map<androidx.camera.core.t3, f3> map2;
        synchronized (this.f5003l) {
            try {
                if (this.f5000i == null || collection.isEmpty()) {
                    map2 = map;
                } else {
                    map2 = map;
                    Map<androidx.camera.core.t3, Rect> mapA = o.a(this.f4992a.m().p(), this.f4992a.f().l() == 0, this.f5000i.a(), this.f4992a.f().p(this.f5000i.c()), this.f5000i.d(), this.f5000i.b(), map2);
                    for (androidx.camera.core.t3 t3Var : collection) {
                        Rect rect = (Rect) ((HashMap) mapA).get(t3Var);
                        rect.getClass();
                        t3Var.Z(rect);
                    }
                }
                for (androidx.camera.core.t3 t3Var2 : collection) {
                    Rect rectP = this.f4992a.m().p();
                    f3 f3Var = map2.get(t3Var2);
                    f3Var.getClass();
                    t3Var2.X(x(rectP, f3Var.e()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void u() {
        synchronized (this.f5003l) {
            CameraControlInternal cameraControlInternalM = this.f4992a.m();
            this.f5005n = cameraControlInternalM.r();
            cameraControlInternalM.v();
        }
    }

    static Collection<androidx.camera.core.t3> v(@o0 Collection<androidx.camera.core.t3> collection, @q0 androidx.camera.core.t3 t3Var, @q0 androidx.camera.core.streamsharing.f fVar) {
        ArrayList arrayList = new ArrayList(collection);
        if (t3Var != null) {
            arrayList.add(t3Var);
        }
        if (fVar != null) {
            arrayList.add(fVar);
            arrayList.removeAll(fVar.q0());
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    @q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private androidx.camera.core.t3 w(@o0 Collection<androidx.camera.core.t3> collection, @q0 androidx.camera.core.streamsharing.f fVar) {
        androidx.camera.core.t3 t3VarA;
        synchronized (this.f5003l) {
            try {
                ArrayList arrayList = new ArrayList(collection);
                if (fVar != null) {
                    arrayList.add(fVar);
                    arrayList.removeAll(fVar.q0());
                }
                if (!T()) {
                    t3VarA = null;
                } else if (W(arrayList)) {
                    t3VarA = this.f5006o;
                    if (!(t3VarA instanceof u2)) {
                        t3VarA = B();
                    }
                } else if (V(arrayList)) {
                    t3VarA = this.f5006o;
                    if (!(t3VarA instanceof u1)) {
                        t3VarA = A();
                    }
                }
            } finally {
            }
        }
        return t3VarA;
    }

    @o0
    private static Matrix x(@o0 Rect rect, @o0 Size size) {
        t.b(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight()), rectF, Matrix.ScaleToFit.CENTER);
        matrix.invert(matrix);
        return matrix;
    }

    private Map<androidx.camera.core.t3, f3> y(int i10, @o0 h0 h0Var, @o0 Collection<androidx.camera.core.t3> collection, @o0 Collection<androidx.camera.core.t3> collection2, @o0 Map<androidx.camera.core.t3, b> map) {
        Rect rectP;
        ArrayList arrayList = new ArrayList();
        String strH = h0Var.h();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        Iterator<androidx.camera.core.t3> it = collection2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            androidx.camera.core.t3 next = it.next();
            h3 h3VarA = this.f4994c.a(i10, strH, next.m(), next.f());
            int iM = next.m();
            Size sizeF = next.f();
            f3 f3VarE = next.e();
            f3VarE.getClass();
            androidx.camera.core.impl.a aVarA = androidx.camera.core.impl.a.a(h3VarA, iM, sizeF, f3VarE.b(), androidx.camera.core.streamsharing.f.o0(next), next.e().d(), next.j().b0(null));
            arrayList.add(aVarA);
            map3.put(aVarA, next);
            map2.put(next, next.e());
        }
        if (!collection.isEmpty()) {
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            try {
                rectP = this.f4992a.m().p();
            } catch (NullPointerException unused) {
                rectP = null;
            }
            k kVar = new k(h0Var, rectP != null ? y.p(rectP) : null);
            boolean z10 = false;
            for (androidx.camera.core.t3 t3Var : collection) {
                b bVar = map.get(t3Var);
                s3<?> s3VarG = t3Var.G(h0Var, bVar.f5013a, bVar.f5014b);
                map4.put(s3VarG, t3Var);
                map5.put(s3VarG, kVar.m(s3VarG));
                if (t3Var.j() instanceof p2) {
                    z10 = ((p2) t3Var.j()).x() == 2;
                }
            }
            Pair pairB = this.f4994c.b(i10, strH, arrayList, map5, z10, S(collection));
            for (Map.Entry entry : map4.entrySet()) {
                map2.put((androidx.camera.core.t3) entry.getValue(), (f3) ((Map) pairB.first).get(entry.getKey()));
            }
            for (Map.Entry entry2 : ((Map) pairB.second).entrySet()) {
                if (map3.containsKey(entry2.getKey())) {
                    map2.put((androidx.camera.core.t3) map3.get(entry2.getKey()), (f3) entry2.getValue());
                }
            }
        }
        return map2;
    }

    private void z(@o0 Collection<androidx.camera.core.t3> collection) throws IllegalArgumentException {
        if (O()) {
            if (Q(collection)) {
                throw new IllegalArgumentException("Extensions are only supported for use with standard dynamic range.");
            }
            if (R(collection)) {
                throw new IllegalArgumentException("Extensions are not supported for use with Ultra HDR image capture.");
            }
        }
        synchronized (this.f5003l) {
            try {
                if (!this.f5001j.isEmpty() && R(collection)) {
                    throw new IllegalArgumentException("Ultra HDR image capture does not support for use with CameraEffect.");
                }
            } finally {
            }
        }
    }

    public void D() {
        synchronized (this.f5003l) {
            try {
                if (this.f5004m) {
                    this.f4992a.p(new ArrayList(this.f4998g));
                    i0 i0Var = this.f4993b;
                    if (i0Var != null) {
                        i0Var.p(new ArrayList(this.f4998g));
                    }
                    u();
                    this.f5004m = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @o0
    public a G() {
        return this.f4996e;
    }

    @o0
    @m1
    public Collection<androidx.camera.core.t3> I() {
        ArrayList arrayList;
        synchronized (this.f5003l) {
            arrayList = new ArrayList(this.f4998g);
        }
        return arrayList;
    }

    @q0
    public v K() {
        return this.f5010s;
    }

    @o0
    public List<androidx.camera.core.t3> N() {
        ArrayList arrayList;
        synchronized (this.f5003l) {
            arrayList = new ArrayList(this.f4997f);
        }
        return arrayList;
    }

    public boolean U(@o0 CameraUseCaseAdapter cameraUseCaseAdapter) {
        return this.f4996e.equals(cameraUseCaseAdapter.f4996e);
    }

    @Override // androidx.camera.core.p
    @o0
    public CameraControl a() {
        return this.f5008q;
    }

    @Override // androidx.camera.core.p
    @o0
    public v b() {
        return this.f5009r;
    }

    public void c0(@o0 Collection<androidx.camera.core.t3> collection) {
        synchronized (this.f5003l) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.f4997f);
            linkedHashSet.removeAll(collection);
            i0 i0Var = this.f4993b;
            j0(linkedHashSet, i0Var != null, i0Var != null);
        }
    }

    @Override // androidx.camera.core.p
    @o0
    public x d() {
        x xVar;
        synchronized (this.f5003l) {
            xVar = this.f5002k;
        }
        return xVar;
    }

    public void e0(@q0 List<r> list) {
        synchronized (this.f5003l) {
            this.f5001j = list;
        }
    }

    @Override // androidx.camera.core.p
    public boolean g(boolean z10, @o0 androidx.camera.core.t3... t3VarArr) {
        Collection<androidx.camera.core.t3> collectionAsList = Arrays.asList(t3VarArr);
        if (z10) {
            collectionAsList = v(collectionAsList, null, C(collectionAsList, true));
        }
        Collection<androidx.camera.core.t3> collection = collectionAsList;
        synchronized (this.f5003l) {
            try {
                try {
                    y(H(), this.f4992a.f(), collection, Collections.EMPTY_LIST, J(collection, this.f5002k.l(), this.f4995d));
                } catch (IllegalArgumentException unused) {
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    public void g0(@q0 v3 v3Var) {
        synchronized (this.f5003l) {
            this.f5000i = v3Var;
        }
    }

    void i0(@o0 Collection<androidx.camera.core.t3> collection) {
        j0(collection, false, false);
    }

    void j0(@o0 Collection<androidx.camera.core.t3> collection, boolean z10, boolean z11) {
        int i10;
        int i11;
        f3 f3Var;
        w0 w0VarD;
        synchronized (this.f5003l) {
            try {
                z(collection);
                if (!z10 && O() && S(collection)) {
                    j0(collection, true, z11);
                    return;
                }
                androidx.camera.core.streamsharing.f fVarC = C(collection, z10);
                androidx.camera.core.t3 t3VarW = w(collection, fVarC);
                Collection<androidx.camera.core.t3> collectionV = v(collection, t3VarW, fVarC);
                ArrayList arrayList = new ArrayList(collectionV);
                arrayList.removeAll(this.f4998g);
                ArrayList arrayList2 = new ArrayList(collectionV);
                arrayList2.retainAll(this.f4998g);
                ArrayList arrayList3 = new ArrayList(this.f4998g);
                arrayList3.removeAll(collectionV);
                Map<androidx.camera.core.t3, b> mapJ = J(arrayList, this.f5002k.l(), this.f4995d);
                Map<androidx.camera.core.t3, f3> mapY = Collections.EMPTY_MAP;
                try {
                    Map<androidx.camera.core.t3, f3> mapY2 = y(H(), this.f4992a.f(), arrayList, arrayList2, mapJ);
                    if (this.f4993b != null) {
                        int iH = H();
                        i0 i0Var = this.f4993b;
                        Objects.requireNonNull(i0Var);
                        mapY = y(iH, i0Var.f(), arrayList, arrayList2, mapJ);
                    }
                    k0(mapY2, collectionV);
                    h0(this.f5001j, collectionV, collection);
                    int size = arrayList3.size();
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj = arrayList3.get(i12);
                        i12++;
                        ((androidx.camera.core.t3) obj).b0(this.f4992a);
                    }
                    this.f4992a.p(arrayList3);
                    if (this.f4993b != null) {
                        int size2 = arrayList3.size();
                        int i13 = 0;
                        while (i13 < size2) {
                            Object obj2 = arrayList3.get(i13);
                            i13++;
                            i0 i0Var2 = this.f4993b;
                            Objects.requireNonNull(i0Var2);
                            ((androidx.camera.core.t3) obj2).b0(i0Var2);
                        }
                        i0 i0Var3 = this.f4993b;
                        Objects.requireNonNull(i0Var3);
                        i0Var3.p(arrayList3);
                    }
                    if (arrayList3.isEmpty()) {
                        int size3 = arrayList2.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            Object obj3 = arrayList2.get(i14);
                            i14++;
                            androidx.camera.core.t3 t3Var = (androidx.camera.core.t3) obj3;
                            HashMap map = (HashMap) mapY2;
                            if (!map.containsKey(t3Var) || (w0VarD = (f3Var = (f3) map.get(t3Var)).d()) == null) {
                                i11 = size3;
                            } else {
                                i11 = size3;
                                if (P(f3Var, t3Var.x())) {
                                    t3Var.e0(w0VarD);
                                    if (this.f5004m) {
                                        this.f4992a.e(t3Var);
                                        i0 i0Var4 = this.f4993b;
                                        if (i0Var4 != null) {
                                            i0Var4.e(t3Var);
                                        }
                                    }
                                }
                            }
                            size3 = i11;
                        }
                    }
                    int size4 = arrayList.size();
                    int i15 = 0;
                    while (i15 < size4) {
                        Object obj4 = arrayList.get(i15);
                        i15++;
                        androidx.camera.core.t3 t3Var2 = (androidx.camera.core.t3) obj4;
                        b bVar = (b) ((HashMap) mapJ).get(t3Var2);
                        Objects.requireNonNull(bVar);
                        i0 i0Var5 = this.f4993b;
                        if (i0Var5 != null) {
                            i10 = size4;
                            t3Var2.b(this.f4992a, i0Var5, bVar.f5013a, bVar.f5014b);
                            f3 f3Var2 = (f3) ((HashMap) mapY2).get(t3Var2);
                            f3Var2.getClass();
                            t3Var2.d0(f3Var2, mapY.get(t3Var2));
                        } else {
                            i10 = size4;
                            t3Var2.b(this.f4992a, null, bVar.f5013a, bVar.f5014b);
                            f3 f3Var3 = (f3) ((HashMap) mapY2).get(t3Var2);
                            f3Var3.getClass();
                            t3Var2.d0(f3Var3, null);
                        }
                        size4 = i10;
                    }
                    if (this.f5004m) {
                        this.f4992a.o(arrayList);
                        i0 i0Var6 = this.f4993b;
                        if (i0Var6 != null) {
                            i0Var6.o(arrayList);
                        }
                    }
                    int size5 = arrayList.size();
                    int i16 = 0;
                    while (i16 < size5) {
                        Object obj5 = arrayList.get(i16);
                        i16++;
                        ((androidx.camera.core.t3) obj5).K();
                    }
                    this.f4997f.clear();
                    this.f4997f.addAll(collection);
                    this.f4998g.clear();
                    this.f4998g.addAll(collectionV);
                    this.f5006o = t3VarW;
                    this.f5007p = fVarC;
                } catch (IllegalArgumentException e10) {
                    if (z10 || O() || this.f4999h.e() == 2) {
                        throw e10;
                    }
                    j0(collection, true, z11);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void n(boolean z10) {
        this.f4992a.n(z10);
    }

    public void q(@o0 Collection<androidx.camera.core.t3> collection) throws CameraException {
        synchronized (this.f5003l) {
            try {
                this.f4992a.i(this.f5002k);
                i0 i0Var = this.f4993b;
                if (i0Var != null) {
                    i0Var.i(this.f5002k);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(this.f4997f);
                linkedHashSet.addAll(collection);
                try {
                    i0 i0Var2 = this.f4993b;
                    j0(linkedHashSet, i0Var2 != null, i0Var2 != null);
                } catch (IllegalArgumentException e10) {
                    throw new CameraException(e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void t() {
        synchronized (this.f5003l) {
            try {
                if (!this.f5004m) {
                    if (!this.f4998g.isEmpty()) {
                        this.f4992a.i(this.f5002k);
                        i0 i0Var = this.f4993b;
                        if (i0Var != null) {
                            i0Var.i(this.f5002k);
                        }
                    }
                    this.f4992a.o(this.f4998g);
                    i0 i0Var2 = this.f4993b;
                    if (i0Var2 != null) {
                        i0Var2.o(this.f4998g);
                    }
                    d0();
                    Iterator<androidx.camera.core.t3> it = this.f4998g.iterator();
                    while (it.hasNext()) {
                        it.next().K();
                    }
                    this.f5004m = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public CameraUseCaseAdapter(@o0 i0 i0Var, @q0 i0 i0Var2, @o0 x2 x2Var, @q0 x2 x2Var2, @o0 i2 i2Var, @o0 i2 i2Var2, @o0 o.a aVar, @o0 b0 b0Var, @o0 t3 t3Var) {
        this.f4997f = new ArrayList();
        this.f4998g = new ArrayList();
        this.f5001j = Collections.EMPTY_LIST;
        this.f5003l = new Object();
        this.f5004m = true;
        this.f5005n = null;
        this.f4992a = i0Var;
        this.f4993b = i0Var2;
        this.f5011t = i2Var;
        this.f5012u = i2Var2;
        this.f4999h = aVar;
        this.f4994c = b0Var;
        this.f4995d = t3Var;
        x xVarL = x2Var.L();
        this.f5002k = xVarL;
        this.f5008q = new w2(i0Var.m(), xVarL.P(null));
        this.f5009r = x2Var;
        this.f5010s = x2Var2;
        this.f4996e = E(x2Var, x2Var2);
    }
}