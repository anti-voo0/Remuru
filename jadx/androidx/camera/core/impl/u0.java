package androidx.camera.core.impl;

import android.util.Range;
import androidx.camera.core.impl.w0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: CaptureConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f4665i = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f4670n = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<DeferrableSurface> f4671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final w0 f4672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f4673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f4674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<r> f4675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f4676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.o0
    private final j3 f4677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private final v f4678h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f4669m = "CAPTURE_CONFIG_ID_KEY";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final w0.a<Integer> f4666j = w0.a.a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final w0.a<Integer> f4667k = w0.a.a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final w0.a<Range<Integer>> f4668l = w0.a.a("camerax.core.captureConfig.resolvedFrameRate", Range.class);

    /* JADX INFO: compiled from: CaptureConfig.java */
    public interface b {
        void a(@androidx.annotation.o0 s3<?> s3Var, @androidx.annotation.o0 a aVar);
    }

    u0(List<DeferrableSurface> list, w0 w0Var, int i10, boolean z10, List<r> list2, boolean z11, @androidx.annotation.o0 j3 j3Var, @androidx.annotation.q0 v vVar) {
        this.f4671a = list;
        this.f4672b = w0Var;
        this.f4673c = i10;
        this.f4675e = Collections.unmodifiableList(list2);
        this.f4676f = z11;
        this.f4677g = j3Var;
        this.f4678h = vVar;
        this.f4674d = z10;
    }

    @androidx.annotation.o0
    public static u0 b() {
        return new a().h();
    }

    @androidx.annotation.o0
    public List<r> c() {
        return this.f4675e;
    }

    @androidx.annotation.q0
    public v d() {
        return this.f4678h;
    }

    @androidx.annotation.o0
    public Range<Integer> e() {
        Range<Integer> range = (Range) this.f4672b.f(f4668l, f3.f4514a);
        Objects.requireNonNull(range);
        return range;
    }

    public int f() {
        Object objD = this.f4677g.d("CAPTURE_CONFIG_ID_KEY");
        if (objD == null) {
            return -1;
        }
        return ((Integer) objD).intValue();
    }

    @androidx.annotation.o0
    public w0 g() {
        return this.f4672b;
    }

    public int h() {
        Integer num = (Integer) this.f4672b.f(s3.G, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    @androidx.annotation.o0
    public List<DeferrableSurface> i() {
        return Collections.unmodifiableList(this.f4671a);
    }

    @androidx.annotation.o0
    public j3 j() {
        return this.f4677g;
    }

    public int k() {
        return this.f4673c;
    }

    public int l() {
        Integer num = (Integer) this.f4672b.f(s3.H, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public boolean m() {
        return this.f4674d;
    }

    public boolean n() {
        return this.f4676f;
    }

    /* JADX INFO: compiled from: CaptureConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<DeferrableSurface> f4679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private g2 f4680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4681c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f4682d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<r> f4683e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f4684f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private j2 f4685g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @androidx.annotation.q0
        private v f4686h;

        public a() {
            this.f4679a = new HashSet();
            this.f4680b = h2.s0();
            this.f4681c = -1;
            this.f4682d = false;
            this.f4683e = new ArrayList();
            this.f4684f = false;
            this.f4685g = j2.g();
        }

        @androidx.annotation.o0
        public static a j(@androidx.annotation.o0 s3<?> s3Var) {
            b bVarP = s3Var.p(null);
            if (bVarP != null) {
                a aVar = new a();
                bVarP.a(s3Var, aVar);
                return aVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + s3Var.s(s3Var.toString()));
        }

        @androidx.annotation.o0
        public static a k(@androidx.annotation.o0 u0 u0Var) {
            return new a(u0Var);
        }

        public void A(boolean z10) {
            this.f4684f = z10;
        }

        public void B(int i10) {
            if (i10 != 0) {
                d(s3.H, Integer.valueOf(i10));
            }
        }

        public void a(@androidx.annotation.o0 Collection<r> collection) {
            Iterator<r> it = collection.iterator();
            while (it.hasNext()) {
                c(it.next());
            }
        }

        public void b(@androidx.annotation.o0 j3 j3Var) {
            this.f4685g.f(j3Var);
        }

        public void c(@androidx.annotation.o0 r rVar) {
            if (this.f4683e.contains(rVar)) {
                return;
            }
            this.f4683e.add(rVar);
        }

        public <T> void d(@androidx.annotation.o0 w0.a<T> aVar, @androidx.annotation.o0 T t10) {
            this.f4680b.U(aVar, t10);
        }

        public void e(@androidx.annotation.o0 w0 w0Var) {
            for (w0.a<?> aVar : w0Var.i()) {
                Object objF = this.f4680b.f(aVar, null);
                Object objC = w0Var.c(aVar);
                if (objF instanceof f2) {
                    ((f2) objF).a(((f2) objC).c());
                } else {
                    if (objC instanceof f2) {
                        objC = ((f2) objC).clone();
                    }
                    this.f4680b.o(aVar, w0Var.j(aVar), objC);
                }
            }
        }

        public void f(@androidx.annotation.o0 DeferrableSurface deferrableSurface) {
            this.f4679a.add(deferrableSurface);
        }

        public void g(@androidx.annotation.o0 String str, @androidx.annotation.o0 Object obj) {
            this.f4685g.i(str, obj);
        }

        @androidx.annotation.o0
        public u0 h() {
            return new u0(new ArrayList(this.f4679a), m2.r0(this.f4680b), this.f4681c, this.f4682d, new ArrayList(this.f4683e), this.f4684f, j3.c(this.f4685g), this.f4686h);
        }

        public void i() {
            this.f4679a.clear();
        }

        @androidx.annotation.q0
        public Range<Integer> l() {
            return (Range) this.f4680b.f(u0.f4668l, f3.f4514a);
        }

        @androidx.annotation.o0
        public w0 m() {
            return this.f4680b;
        }

        @androidx.annotation.o0
        public Set<DeferrableSurface> n() {
            return this.f4679a;
        }

        @androidx.annotation.q0
        public Object o(@androidx.annotation.o0 String str) {
            return this.f4685g.d(str);
        }

        public int p() {
            return this.f4681c;
        }

        public boolean q() {
            return this.f4684f;
        }

        public boolean r(@androidx.annotation.o0 r rVar) {
            return this.f4683e.remove(rVar);
        }

        public void s(@androidx.annotation.o0 DeferrableSurface deferrableSurface) {
            this.f4679a.remove(deferrableSurface);
        }

        public void t(@androidx.annotation.o0 v vVar) {
            this.f4686h = vVar;
        }

        public void u(@androidx.annotation.o0 Range<Integer> range) {
            d(u0.f4668l, range);
        }

        public void v(int i10) {
            this.f4685g.i("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i10));
        }

        public void w(@androidx.annotation.o0 w0 w0Var) {
            this.f4680b = h2.t0(w0Var);
        }

        public void x(boolean z10) {
            this.f4682d = z10;
        }

        public void y(int i10) {
            if (i10 != 0) {
                d(s3.G, Integer.valueOf(i10));
            }
        }

        public void z(int i10) {
            this.f4681c = i10;
        }

        private a(u0 u0Var) {
            HashSet hashSet = new HashSet();
            this.f4679a = hashSet;
            this.f4680b = h2.s0();
            this.f4681c = -1;
            this.f4682d = false;
            this.f4683e = new ArrayList();
            this.f4684f = false;
            this.f4685g = j2.g();
            hashSet.addAll(u0Var.f4671a);
            this.f4680b = h2.t0(u0Var.f4672b);
            this.f4681c = u0Var.f4673c;
            this.f4683e.addAll(u0Var.f4675e);
            this.f4684f = u0Var.n();
            this.f4685g = j2.h(u0Var.j());
            this.f4682d = u0Var.f4674d;
        }
    }
}