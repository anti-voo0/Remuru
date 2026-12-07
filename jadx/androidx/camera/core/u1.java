package androidx.camera.core;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.location.Location;
import android.net.Uri;
import android.os.Looper;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.c1;
import androidx.camera.core.impl.f3;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.t1;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.w0;
import androidx.camera.core.impl.w1;
import androidx.camera.core.impl.z2;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import androidx.camera.core.internal.h;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.resolutionselector.c;
import java.io.File;
import java.io.OutputStream;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ImageCapture.java */
/* JADX INFO: loaded from: classes.dex */
public final class u1 extends t3 {
    public static final int C = 0;
    public static final int D = 1;
    public static final int E = 2;
    public static final int F = 3;
    public static final int G = 4;
    public static final int H = 0;
    public static final int I = 1;

    @u0
    public static final int J = 2;
    private static final int K = -1;
    public static final int L = 0;
    public static final int M = 1;
    public static final int N = 2;
    public static final int O = 3;

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final long P = 3;

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final int Q = 0;

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final int R = 1;

    @p0
    public static final int S = 0;

    @p0
    public static final int T = 1;
    private static final int W = 2;
    private static final byte X = 100;
    private static final byte Y = 95;
    private static final int Z = 1;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final int f5648a0 = 2;

    @androidx.annotation.q0
    private z2.c A;
    private final androidx.camera.core.imagecapture.y B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final w1.a f5650q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f5651r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.b0("mLockedFlashMode")
    private final AtomicReference<Integer> f5652s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f5653t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.b0("mLockedFlashMode")
    private int f5654u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Rational f5655v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.o0
    private androidx.camera.core.internal.j f5656w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    z2.b f5657x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.camera.core.imagecapture.z f5658y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.camera.core.imagecapture.z0 f5659z;
    private static final String V = "ImageCapture";

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final d U = new d();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    static final androidx.camera.core.internal.compat.workaround.b f5649b0 = new androidx.camera.core.internal.compat.workaround.b();

    /* JADX INFO: compiled from: ImageCapture.java */
    class a implements androidx.camera.core.imagecapture.y {
        a() {
        }

        @Override // androidx.camera.core.imagecapture.y
        @androidx.annotation.l0
        public void a() {
            u1.this.P0();
        }

        @Override // androidx.camera.core.imagecapture.y
        @androidx.annotation.l0
        public void b() {
            u1.this.c1();
        }

        @Override // androidx.camera.core.imagecapture.y
        @androidx.annotation.o0
        @androidx.annotation.l0
        public com.google.common.util.concurrent.t1<Void> c(@androidx.annotation.o0 List<androidx.camera.core.impl.u0> list) {
            return u1.this.X0(list);
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class b implements s3.a<u1, androidx.camera.core.impl.q1, b>, u1.a<b>, h.a<b>, t1.a<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.camera.core.impl.h2 f5661a;

        public b() {
            this(androidx.camera.core.impl.h2.s0());
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public static b y(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var) {
            return new b(androidx.camera.core.impl.h2.t0(w0Var));
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        static b z(@androidx.annotation.o0 androidx.camera.core.impl.q1 q1Var) {
            return new b(androidx.camera.core.impl.h2.t0(q1Var));
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public androidx.camera.core.impl.q1 u() {
            return new androidx.camera.core.impl.q1(androidx.camera.core.impl.m2.r0(this.f5661a));
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b B(int i10) {
            this.f5661a.U(androidx.camera.core.impl.q1.Q, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.o0
        public b C(int i10) {
            this.f5661a.U(androidx.camera.core.impl.q1.N, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b D(@androidx.annotation.o0 u0.b bVar) {
            this.f5661a.U(androidx.camera.core.impl.s3.A, bVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b E(@androidx.annotation.o0 t3.b bVar) {
            this.f5661a.U(androidx.camera.core.impl.s3.F, bVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b F(@androidx.annotation.o0 List<Size> list) {
            this.f5661a.U(androidx.camera.core.impl.u1.f4698w, list);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b G(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var) {
            this.f5661a.U(androidx.camera.core.impl.s3.f4658y, u0Var);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b H(@androidx.annotation.o0 Size size) {
            this.f5661a.U(androidx.camera.core.impl.u1.f4694s, size);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b I(@androidx.annotation.o0 androidx.camera.core.impl.z2 z2Var) {
            this.f5661a.U(androidx.camera.core.impl.s3.f4657x, z2Var);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY})
        @androidx.annotation.o0
        public b J(@androidx.annotation.o0 m0 m0Var) {
            this.f5661a.U(androidx.camera.core.impl.t1.f4662k, m0Var);
            return this;
        }

        @androidx.annotation.o0
        public b K(int i10) {
            this.f5661a.U(androidx.camera.core.impl.q1.O, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b L(int i10) {
            this.f5661a.U(androidx.camera.core.impl.q1.V, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b M(boolean z10) {
            this.f5661a.U(androidx.camera.core.impl.s3.E, Boolean.valueOf(z10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b N(@androidx.annotation.o0 f2 f2Var) {
            this.f5661a.U(androidx.camera.core.impl.q1.T, f2Var);
            return this;
        }

        @androidx.annotation.o0
        public b O(@androidx.annotation.o0 Executor executor) {
            this.f5661a.U(androidx.camera.core.internal.h.I, executor);
            return this;
        }

        @androidx.annotation.o0
        public b P(@androidx.annotation.g0(from = 1, to = 100) int i10) {
            androidx.core.util.t.g(i10, 1, 100, "jpegQuality");
            this.f5661a.U(androidx.camera.core.impl.q1.W, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b Q(@androidx.annotation.o0 Size size) {
            this.f5661a.U(androidx.camera.core.impl.u1.f4695t, size);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b R(int i10) {
            throw new UnsupportedOperationException("setMirrorMode is not supported.");
        }

        @androidx.annotation.o0
        @p0
        public b S(int i10) {
            this.f5661a.U(androidx.camera.core.impl.q1.R, Integer.valueOf(i10));
            return this;
        }

        @androidx.annotation.o0
        public b T(boolean z10) {
            this.f5661a.U(androidx.camera.core.impl.q1.Z, Boolean.valueOf(z10));
            return this;
        }

        @androidx.annotation.o0
        public b U(@androidx.annotation.o0 androidx.camera.core.resolutionselector.c cVar) {
            this.f5661a.U(androidx.camera.core.impl.q1.Y, cVar);
            return this;
        }

        @androidx.annotation.o0
        public b V(@androidx.annotation.o0 androidx.camera.core.resolutionselector.c cVar) {
            this.f5661a.U(androidx.camera.core.impl.u1.f4697v, cVar);
            return this;
        }

        @androidx.annotation.o0
        public b W(@androidx.annotation.o0 o oVar) {
            this.f5661a.U(androidx.camera.core.impl.q1.X, oVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b X(@androidx.annotation.o0 z2.e eVar) {
            this.f5661a.U(androidx.camera.core.impl.s3.f4659z, eVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b Y(boolean z10) {
            this.f5661a.U(androidx.camera.core.impl.q1.U, Boolean.valueOf(z10));
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b Z(@androidx.annotation.o0 List<Pair<Integer, Size[]>> list) {
            this.f5661a.U(androidx.camera.core.impl.u1.f4696u, list);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b a(boolean z10) {
            g0(z10);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b a0(int i10) {
            this.f5661a.U(androidx.camera.core.impl.s3.B, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b b(int i10) {
            R(i10);
            throw null;
        }

        @androidx.annotation.o0
        @Deprecated
        public b b0(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            this.f5661a.U(androidx.camera.core.impl.u1.f4689n, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b c(int i10) {
            f0(i10);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b c0(@androidx.annotation.o0 Class<u1> cls) {
            Object objC;
            this.f5661a.U(androidx.camera.core.internal.m.K, cls);
            androidx.camera.core.impl.h2 h2Var = this.f5661a;
            w0.a<String> aVar = androidx.camera.core.internal.m.J;
            h2Var.getClass();
            try {
                objC = h2Var.c(aVar);
            } catch (IllegalArgumentException unused) {
                objC = null;
            }
            if (objC == null) {
                d0(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b d(boolean z10) {
            M(z10);
            return this;
        }

        @androidx.annotation.o0
        public b d0(@androidx.annotation.o0 String str) {
            this.f5661a.U(androidx.camera.core.internal.m.J, str);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b e(@androidx.annotation.o0 androidx.camera.core.impl.z2 z2Var) {
            I(z2Var);
            return this;
        }

        @androidx.annotation.o0
        @Deprecated
        public b e0(@androidx.annotation.o0 Size size) {
            this.f5661a.U(androidx.camera.core.impl.u1.f4693r, size);
            return this;
        }

        @Override // androidx.camera.core.internal.m.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ Object f(@androidx.annotation.o0 Class cls) {
            c0(cls);
            return this;
        }

        @androidx.annotation.o0
        public b f0(int i10) {
            this.f5661a.U(androidx.camera.core.impl.u1.f4690o, Integer.valueOf(i10));
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b g(@androidx.annotation.o0 t3.b bVar) {
            E(bVar);
            return this;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public b g0(boolean z10) {
            this.f5661a.U(androidx.camera.core.impl.s3.D, Boolean.valueOf(z10));
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b h(@androidx.annotation.o0 androidx.camera.core.impl.u0 u0Var) {
            G(u0Var);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b i(int i10) {
            a0(i10);
            return this;
        }

        @Override // androidx.camera.core.w0
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public androidx.camera.core.impl.g2 j() {
            return this.f5661a;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b k(@androidx.annotation.o0 u0.b bVar) {
            D(bVar);
            return this;
        }

        @Override // androidx.camera.core.internal.h.a
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b l(@androidx.annotation.o0 Executor executor) {
            O(executor);
            return this;
        }

        @Override // androidx.camera.core.internal.m.a
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ Object m(@androidx.annotation.o0 String str) {
            d0(str);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b n(@androidx.annotation.o0 Size size) {
            H(size);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b o(@androidx.annotation.o0 List list) {
            F(list);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b p(@androidx.annotation.o0 androidx.camera.core.resolutionselector.c cVar) {
            V(cVar);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b q(@androidx.annotation.o0 Size size) {
            Q(size);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.o0
        @Deprecated
        public /* bridge */ /* synthetic */ b r(@androidx.annotation.o0 Size size) {
            e0(size);
            return this;
        }

        @Override // androidx.camera.core.impl.t1.a
        @androidx.annotation.c1({c1.a.LIBRARY})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b s(@androidx.annotation.o0 m0 m0Var) {
            J(m0Var);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.o0
        @Deprecated
        public /* bridge */ /* synthetic */ b t(int i10) {
            b0(i10);
            return this;
        }

        @Override // androidx.camera.core.impl.s3.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b v(@androidx.annotation.o0 z2.e eVar) {
            X(eVar);
            return this;
        }

        @Override // androidx.camera.core.impl.u1.a
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public /* bridge */ /* synthetic */ b w(@androidx.annotation.o0 List list) {
            Z(list);
            return this;
        }

        @Override // androidx.camera.core.w0
        @androidx.annotation.o0
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public u1 build() {
            Object objC;
            Object objC2;
            androidx.camera.core.impl.h2 h2Var = this.f5661a;
            w0.a<Integer> aVar = androidx.camera.core.impl.q1.Q;
            h2Var.getClass();
            Object objC3 = null;
            try {
                objC = h2Var.c(aVar);
            } catch (IllegalArgumentException unused) {
                objC = null;
            }
            Integer num = (Integer) objC;
            if (num != null) {
                this.f5661a.U(androidx.camera.core.impl.t1.f4661j, num);
            } else if (u1.K0(this.f5661a)) {
                this.f5661a.U(androidx.camera.core.impl.t1.f4661j, 4101);
                this.f5661a.U(androidx.camera.core.impl.t1.f4662k, m0.f5148m);
            } else {
                this.f5661a.U(androidx.camera.core.impl.t1.f4661j, 256);
            }
            androidx.camera.core.impl.q1 q1VarU = u();
            androidx.camera.core.impl.u1.Y(q1VarU);
            u1 u1Var = new u1(q1VarU);
            androidx.camera.core.impl.h2 h2Var2 = this.f5661a;
            w0.a<Size> aVar2 = androidx.camera.core.impl.u1.f4693r;
            h2Var2.getClass();
            try {
                objC2 = h2Var2.c(aVar2);
            } catch (IllegalArgumentException unused2) {
                objC2 = null;
            }
            Size size = (Size) objC2;
            if (size != null) {
                u1Var.R0(new Rational(size.getWidth(), size.getHeight()));
            }
            androidx.camera.core.impl.h2 h2Var3 = this.f5661a;
            w0.a<Executor> aVar3 = androidx.camera.core.internal.h.I;
            Object objD = androidx.camera.core.impl.utils.executor.c.d();
            h2Var3.getClass();
            try {
                objD = h2Var3.c(aVar3);
            } catch (IllegalArgumentException unused3) {
            }
            androidx.core.util.t.m((Executor) objD, "The IO executor can't be null");
            androidx.camera.core.impl.h2 h2Var4 = this.f5661a;
            w0.a<Integer> aVar4 = androidx.camera.core.impl.q1.O;
            if (h2Var4.g(aVar4)) {
                Integer num2 = (Integer) this.f5661a.c(aVar4);
                if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
                }
                if (num2.intValue() == 3) {
                    androidx.camera.core.impl.h2 h2Var5 = this.f5661a;
                    w0.a<o> aVar5 = androidx.camera.core.impl.q1.X;
                    h2Var5.getClass();
                    try {
                        objC3 = h2Var5.c(aVar5);
                    } catch (IllegalArgumentException unused4) {
                    }
                    if (objC3 == null) {
                        throw new IllegalArgumentException("The flash mode is not allowed to set to FLASH_MODE_SCREEN without setting ScreenFlash");
                    }
                }
            }
            return u1Var;
        }

        private b(androidx.camera.core.impl.h2 h2Var) {
            Object objC;
            this.f5661a = h2Var;
            w0.a<Class<?>> aVar = androidx.camera.core.internal.m.K;
            h2Var.getClass();
            try {
                objC = h2Var.c(aVar);
            } catch (IllegalArgumentException unused) {
                objC = null;
            }
            Class cls = (Class) objC;
            if (cls == null || cls.equals(u1.class)) {
                E(t3.b.IMAGE_CAPTURE);
                c0(u1.class);
            } else {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    @androidx.annotation.s0(markerClass = {u0.class})
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    @androidx.annotation.s0(markerClass = {p0.class})
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final class d implements androidx.camera.core.impl.x0<androidx.camera.core.impl.q1> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int f5662a = 4;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f5663b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f5664c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final androidx.camera.core.resolutionselector.c f5665d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final androidx.camera.core.impl.q1 f5666e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final m0 f5667f;

        static {
            c.b bVar = new c.b();
            bVar.d(androidx.camera.core.resolutionselector.a.f5535e);
            bVar.f(androidx.camera.core.resolutionselector.d.f5549c);
            androidx.camera.core.resolutionselector.c cVarA = bVar.a();
            f5665d = cVarA;
            m0 m0Var = m0.f5149n;
            f5667f = m0Var;
            b bVar2 = new b();
            bVar2.a0(4);
            bVar2.b0(0);
            bVar2.V(cVarA);
            bVar2.S(0);
            bVar2.J(m0Var);
            f5666e = bVar2.u();
        }

        @androidx.annotation.o0
        public androidx.camera.core.impl.q1 a() {
            return f5666e;
        }

        @Override // androidx.camera.core.impl.x0
        @androidx.annotation.o0
        public androidx.camera.core.impl.w0 getConfig() {
            return f5666e;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    private static class g implements v1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v f5668a;

        g(@androidx.annotation.o0 v vVar) {
            this.f5668a = vVar;
        }

        private boolean c() {
            v vVar = this.f5668a;
            if (vVar instanceof androidx.camera.core.impl.h0) {
                return ((androidx.camera.core.impl.h0) vVar).e().contains(4101);
            }
            return false;
        }

        @Override // androidx.camera.core.v1
        public boolean a() {
            v vVar = this.f5668a;
            if (vVar instanceof androidx.camera.core.impl.h0) {
                return ((androidx.camera.core.impl.h0) vVar).a();
            }
            return false;
        }

        @Override // androidx.camera.core.v1
        public boolean b() {
            v vVar = this.f5668a;
            if (vVar instanceof androidx.camera.core.impl.h0) {
                return ((androidx.camera.core.impl.h0) vVar).b();
            }
            return false;
        }

        @Override // androidx.camera.core.v1
        @androidx.annotation.o0
        @p0
        public Set<Integer> e() {
            HashSet hashSet = new HashSet();
            hashSet.add(0);
            if (c()) {
                hashSet.add(1);
            }
            return hashSet;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f5669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5670b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f5671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private Location f5672d;

        @androidx.annotation.q0
        public Location a() {
            return this.f5672d;
        }

        public boolean b() {
            return this.f5669a;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public boolean c() {
            return this.f5670b;
        }

        public boolean d() {
            return this.f5671c;
        }

        public void e(@androidx.annotation.q0 Location location) {
            this.f5672d = location;
        }

        public void f(boolean z10) {
            this.f5669a = z10;
            this.f5670b = true;
        }

        public void g(boolean z10) {
            this.f5671c = z10;
        }

        @androidx.annotation.o0
        public String toString() {
            return "Metadata{mIsReversedHorizontal=" + this.f5669a + ", mIsReversedVertical=" + this.f5671c + ", mLocation=" + this.f5672d + "}";
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static abstract class j {
        public void a(int i10) {
        }

        public void b() {
        }

        public void c(@androidx.annotation.o0 c2 c2Var) {
        }

        public void d(@androidx.annotation.o0 ImageCaptureException imageCaptureException) {
        }

        public void e(@androidx.annotation.o0 Bitmap bitmap) {
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface k {
        default void a(int i10) {
        }

        default void b() {
        }

        default void c(@androidx.annotation.o0 Bitmap bitmap) {
        }

        void d(@androidx.annotation.o0 ImageCaptureException imageCaptureException);

        void e(@androidx.annotation.o0 m mVar);
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private final File f5673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private final ContentResolver f5674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private final Uri f5675c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private final ContentValues f5676d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        private final OutputStream f5677e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.o0
        private final i f5678f;

        l(@androidx.annotation.q0 File file, @androidx.annotation.q0 ContentResolver contentResolver, @androidx.annotation.q0 Uri uri, @androidx.annotation.q0 ContentValues contentValues, @androidx.annotation.q0 OutputStream outputStream, @androidx.annotation.q0 i iVar) {
            this.f5673a = file;
            this.f5674b = contentResolver;
            this.f5675c = uri;
            this.f5676d = contentValues;
            this.f5677e = outputStream;
            this.f5678f = iVar == null ? new i() : iVar;
        }

        @androidx.annotation.q0
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public ContentResolver a() {
            return this.f5674b;
        }

        @androidx.annotation.q0
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public ContentValues b() {
            return this.f5676d;
        }

        @androidx.annotation.q0
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public File c() {
            return this.f5673a;
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        @androidx.annotation.o0
        public i d() {
            return this.f5678f;
        }

        @androidx.annotation.q0
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public OutputStream e() {
            return this.f5677e;
        }

        @androidx.annotation.q0
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public Uri f() {
            return this.f5675c;
        }

        @androidx.annotation.o0
        public String toString() {
            return "OutputFileOptions{mFile=" + this.f5673a + ", mContentResolver=" + this.f5674b + ", mSaveCollection=" + this.f5675c + ", mContentValues=" + this.f5676d + ", mOutputStream=" + this.f5677e + ", mMetadata=" + this.f5678f + "}";
        }

        /* JADX INFO: compiled from: ImageCapture.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @androidx.annotation.q0
            private File f5679a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @androidx.annotation.q0
            private ContentResolver f5680b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @androidx.annotation.q0
            private Uri f5681c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @androidx.annotation.q0
            private ContentValues f5682d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            @androidx.annotation.q0
            private OutputStream f5683e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            @androidx.annotation.q0
            private i f5684f;

            public a(@androidx.annotation.o0 File file) {
                this.f5679a = file;
            }

            @androidx.annotation.o0
            public l a() {
                return new l(this.f5679a, this.f5680b, this.f5681c, this.f5682d, this.f5683e, this.f5684f);
            }

            @androidx.annotation.o0
            public a b(@androidx.annotation.o0 i iVar) {
                this.f5684f = iVar;
                return this;
            }

            public a(@androidx.annotation.o0 ContentResolver contentResolver, @androidx.annotation.o0 Uri uri, @androidx.annotation.o0 ContentValues contentValues) {
                this.f5680b = contentResolver;
                this.f5681c = uri;
                this.f5682d = contentValues;
            }

            public a(@androidx.annotation.o0 OutputStream outputStream) {
                this.f5683e = outputStream;
            }
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public static class m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private final Uri f5685a;

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public m(@androidx.annotation.q0 Uri uri) {
            this.f5685a = uri;
        }

        @androidx.annotation.q0
        public Uri a() {
            return this.f5685a;
        }
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    @Target({ElementType.TYPE_USE})
    @androidx.annotation.s0(markerClass = {p0.class})
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface n {
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface o {
        @androidx.annotation.l1
        void a(long j10, @androidx.annotation.o0 p pVar);

        @androidx.annotation.l1
        void clear();
    }

    /* JADX INFO: compiled from: ImageCapture.java */
    public interface p {
        void a();
    }

    u1(@androidx.annotation.o0 androidx.camera.core.impl.q1 q1Var) {
        super(q1Var);
        this.f5650q = new s1();
        this.f5652s = new AtomicReference<>(null);
        this.f5654u = -1;
        this.f5655v = null;
        this.B = new a();
        androidx.camera.core.impl.q1 q1Var2 = (androidx.camera.core.impl.q1) j();
        if (q1Var2.g(androidx.camera.core.impl.q1.N)) {
            this.f5651r = q1Var2.t0();
        } else {
            this.f5651r = 1;
        }
        this.f5653t = q1Var2.x0(0);
        this.f5656w = androidx.camera.core.internal.j.f5045e.a(q1Var2.E0());
    }

    @androidx.annotation.q0
    private androidx.camera.core.impl.b3 F0() {
        return g().d().P(null);
    }

    @androidx.annotation.o0
    private Rect G0() {
        Rect rectC = C();
        Size sizeF = f();
        Objects.requireNonNull(sizeF);
        if (rectC != null) {
            return rectC;
        }
        if (!ImageUtil.k(this.f5655v)) {
            return new Rect(0, 0, sizeF.getWidth(), sizeF.getHeight());
        }
        androidx.camera.core.impl.i0 i0VarG = g();
        Objects.requireNonNull(i0VarG);
        int iR = r(i0VarG, false);
        Rational rational = new Rational(this.f5655v.getDenominator(), this.f5655v.getNumerator());
        if (!androidx.camera.core.impl.utils.y.j(iR)) {
            rational = this.f5655v;
        }
        Rect rectA = ImageUtil.a(sizeF, rational);
        Objects.requireNonNull(rectA);
        return rectA;
    }

    private static boolean J0(List<Pair<Integer, Size[]>> list, int i10) {
        if (list == null) {
            return false;
        }
        Iterator<Pair<Integer, Size[]>> it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) it.next().first).equals(Integer.valueOf(i10))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.s0(markerClass = {p0.class})
    public static boolean K0(@androidx.annotation.o0 androidx.camera.core.impl.g2 g2Var) {
        return Objects.equals(g2Var.f(androidx.camera.core.impl.q1.R, null), 1);
    }

    private boolean N0() {
        return (g() == null || g().d().P(null) == null) ? false : true;
    }

    private static /* synthetic */ Void O0(List list) {
        return null;
    }

    private void Q0(@androidx.annotation.o0 Executor executor, @androidx.annotation.q0 j jVar, @androidx.annotation.q0 k kVar) {
        ImageCaptureException imageCaptureException = new ImageCaptureException(4, "Not bound to a valid Camera [" + this + "]", null);
        if (jVar != null) {
            jVar.d(imageCaptureException);
        } else {
            if (kVar == null) {
                throw new IllegalArgumentException("Must have either in-memory or on-disk callback.");
            }
            kVar.d(imageCaptureException);
        }
    }

    private void U0() {
        V0(this.f5656w);
    }

    private void V0(@androidx.annotation.q0 o oVar) {
        h().u(oVar);
    }

    @androidx.annotation.l0
    private void a1(@androidx.annotation.o0 Executor executor, @androidx.annotation.q0 j jVar, @androidx.annotation.q0 k kVar, @androidx.annotation.q0 l lVar) {
        androidx.camera.core.impl.utils.x.c();
        if (u0() == 3 && this.f5656w.h() == null) {
            throw new IllegalArgumentException("ScreenFlash not set for FLASH_MODE_SCREEN");
        }
        androidx.camera.core.impl.i0 i0VarG = g();
        if (i0VarG == null) {
            Q0(executor, jVar, kVar);
            return;
        }
        androidx.camera.core.imagecapture.z0 z0Var = this.f5659z;
        Objects.requireNonNull(z0Var);
        z0Var.k(androidx.camera.core.imagecapture.f1.s(executor, jVar, kVar, lVar, G0(), w(), r(i0VarG, false), y0(), this.f5651r, this.f5657x.s()));
    }

    private void b1() {
        synchronized (this.f5652s) {
            try {
                if (this.f5652s.get() != null) {
                    return;
                }
                h().q(u0());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ Void f0(List list) {
        return null;
    }

    public static /* synthetic */ void g0(androidx.camera.core.impl.w1 w1Var) {
        try {
            c2 c2VarE = w1Var.e();
            try {
                Objects.toString(c2VarE);
                if (c2VarE != null) {
                    c2VarE.close();
                }
            } finally {
            }
        } catch (IllegalStateException unused) {
        }
    }

    public static void h0(u1 u1Var, androidx.camera.core.impl.z2 z2Var, z2.g gVar) {
        if (u1Var.g() == null) {
            return;
        }
        u1Var.f5659z.l();
        u1Var.n0(true);
        String strI = u1Var.i();
        androidx.camera.core.impl.q1 q1Var = (androidx.camera.core.impl.q1) u1Var.j();
        androidx.camera.core.impl.f3 f3VarE = u1Var.e();
        f3VarE.getClass();
        z2.b bVarP0 = u1Var.p0(strI, q1Var, f3VarE);
        u1Var.f5657x = bVarP0;
        u1Var.c0(b1.a(new Object[]{bVarP0.p()}));
        u1Var.J();
        u1Var.f5659z.m();
    }

    @androidx.annotation.l1
    private void k0() {
        this.f5656w.f();
        androidx.camera.core.imagecapture.z0 z0Var = this.f5659z;
        if (z0Var != null) {
            z0Var.e();
        }
    }

    @androidx.annotation.l0
    private void m0() {
        n0(false);
    }

    @androidx.annotation.l0
    private void n0(boolean z10) {
        androidx.camera.core.imagecapture.z0 z0Var;
        androidx.camera.core.impl.utils.x.c();
        z2.c cVar = this.A;
        if (cVar != null) {
            cVar.b();
            this.A = null;
        }
        androidx.camera.core.imagecapture.z zVar = this.f5658y;
        if (zVar != null) {
            zVar.a();
            this.f5658y = null;
        }
        if (z10 || (z0Var = this.f5659z) == null) {
            return;
        }
        z0Var.e();
        this.f5659z = null;
    }

    @androidx.annotation.o0
    static Rect o0(@androidx.annotation.q0 Rect rect, @androidx.annotation.q0 Rational rational, int i10, @androidx.annotation.o0 Size size, int i11) {
        if (rect != null) {
            return ImageUtil.b(rect, i10, size, i11);
        }
        if (rational != null) {
            if (i11 % org.objectweb.asm.w.f117711o3 != 0) {
                rational = new Rational(rational.getDenominator(), rational.getNumerator());
            }
            if (ImageUtil.l(size, rational)) {
                Rect rectA = ImageUtil.a(size, rational);
                Objects.requireNonNull(rectA);
                return rectA;
            }
        }
        return new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    @androidx.annotation.s0(markerClass = {u0.class})
    @androidx.annotation.l0
    private z2.b p0(@androidx.annotation.o0 String str, @androidx.annotation.o0 androidx.camera.core.impl.q1 q1Var, @androidx.annotation.o0 androidx.camera.core.impl.f3 f3Var) {
        androidx.camera.core.impl.b3 b3VarF0;
        androidx.camera.core.impl.utils.x.c();
        String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, f3Var);
        Size sizeE = f3Var.e();
        androidx.camera.core.impl.i0 i0VarG = g();
        Objects.requireNonNull(i0VarG);
        boolean z10 = !i0VarG.s();
        Size size = null;
        if (this.f5658y != null) {
            androidx.core.util.t.o(z10, null);
            this.f5658y.a();
        }
        int i10 = 35;
        if (((Boolean) j().f(androidx.camera.core.impl.q1.Z, Boolean.FALSE)).booleanValue() && (b3VarF0 = F0()) != null) {
            androidx.camera.core.resolutionselector.c cVar = (androidx.camera.core.resolutionselector.c) j().f(androidx.camera.core.impl.q1.Y, null);
            b3VarF0.g(sizeE);
            Map map = Collections.EMPTY_MAP;
            List list = (List) map.get(35);
            if (list == null || list.isEmpty()) {
                i10 = 256;
                list = (List) map.get(256);
            }
            List list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                if (cVar != null) {
                    Collections.sort(list2, new androidx.camera.core.impl.utils.g(true));
                    androidx.camera.core.impl.i0 i0VarG2 = g();
                    Rect rectP = i0VarG2.m().p();
                    androidx.camera.core.impl.h0 h0VarF = i0VarG2.f();
                    List<Size> listP = androidx.camera.core.internal.k.p(cVar, list2, null, A(), new Rational(rectP.width(), rectP.height()), h0VarF.t(), h0VarF.l());
                    if (listP.isEmpty()) {
                        throw new IllegalArgumentException("The postview ResolutionSelector cannot select a valid size for the postview.");
                    }
                    size = listP.get(0);
                } else {
                    size = (Size) Collections.max(list2, new androidx.camera.core.impl.utils.g(false));
                }
            }
        }
        this.f5658y = new androidx.camera.core.imagecapture.z(q1Var, sizeE, l(), z10, size, i10);
        if (this.f5659z == null) {
            this.f5659z = new androidx.camera.core.imagecapture.z0(this.B);
        }
        this.f5659z.n(this.f5658y);
        z2.b bVarF = this.f5658y.f(f3Var.e());
        if (this.f5651r == 2 && !f3Var.f()) {
            h().c(bVarF);
        }
        if (f3Var.d() != null) {
            bVarF.g(f3Var.d());
        }
        z2.c cVar2 = this.A;
        if (cVar2 != null) {
            cVar2.b();
        }
        z2.c cVar3 = new z2.c(new z2.d() { // from class: androidx.camera.core.p1
            @Override // androidx.camera.core.impl.z2.d
            public final void a(androidx.camera.core.impl.z2 z2Var, z2.g gVar) {
                u1.h0(this.f5201a, z2Var, gVar);
            }
        });
        this.A = cVar3;
        bVarF.v(cVar3);
        return bVarF;
    }

    private int r0() {
        androidx.camera.core.impl.i0 i0VarG = g();
        if (i0VarG != null) {
            return i0VarG.b().l();
        }
        return -1;
    }

    static int t0(Throwable th) {
        if (th instanceof q) {
            return 3;
        }
        if (th instanceof ImageCaptureException) {
            return ((ImageCaptureException) th).a();
        }
        return 0;
    }

    @androidx.annotation.o0
    public static v1 v0(@androidx.annotation.o0 v vVar) {
        return new g(vVar);
    }

    @androidx.annotation.g0(from = 1, to = 100)
    @androidx.annotation.s0(markerClass = {u0.class})
    private int y0() {
        androidx.camera.core.impl.q1 q1Var = (androidx.camera.core.impl.q1) j();
        if (q1Var.g(androidx.camera.core.impl.q1.W)) {
            return q1Var.z0();
        }
        int i10 = this.f5651r;
        if (i10 == 0) {
            return 100;
        }
        if (i10 == 1 || i10 == 2) {
            return 95;
        }
        throw new IllegalStateException(android.support.v4.media.b.a(new StringBuilder("CaptureMode "), this.f5651r, " is invalid"));
    }

    @androidx.annotation.q0
    public androidx.camera.core.resolutionselector.c A0() {
        return (androidx.camera.core.resolutionselector.c) j().f(androidx.camera.core.impl.q1.Y, null);
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public s3.a<?, ?, ?> B(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var) {
        return b.y(w0Var);
    }

    @androidx.annotation.o0
    public x1 B0() {
        androidx.camera.core.impl.i0 i0VarG = g();
        if (i0VarG == null) {
            return x1.f5766f;
        }
        i0VarG.d().Z().getClass();
        return x1.f5766f;
    }

    @androidx.annotation.q0
    public x2 C0() {
        return s();
    }

    @androidx.annotation.q0
    public androidx.camera.core.resolutionselector.c D0() {
        return ((androidx.camera.core.impl.u1) j()).a0(null);
    }

    @androidx.annotation.q0
    public o E0() {
        return this.f5656w.h();
    }

    @androidx.annotation.o0
    @androidx.annotation.m1
    androidx.camera.core.imagecapture.z0 H0() {
        androidx.camera.core.imagecapture.z0 z0Var = this.f5659z;
        Objects.requireNonNull(z0Var);
        return z0Var;
    }

    public int I0() {
        return A();
    }

    public boolean L0() {
        return ((Boolean) j().f(androidx.camera.core.impl.q1.Z, Boolean.FALSE)).booleanValue();
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void M() {
        androidx.core.util.t.m(g(), "Attached camera cannot be null");
        if (u0() == 3 && r0() != 0) {
            throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
        }
    }

    @androidx.annotation.m1
    boolean M0() {
        return (this.f5658y == null || this.f5659z == null) ? false : true;
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void N() {
        j2.a("ImageCapture", "onCameraControlReady");
        b1();
        U0();
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.s3<?> O(@androidx.annotation.o0 androidx.camera.core.impl.h0 h0Var, @androidx.annotation.o0 s3.a<?, ?, ?> aVar) {
        Object objC;
        Object objC2;
        if (h0Var.A().b(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            androidx.camera.core.impl.w0 w0VarJ = aVar.j();
            w0.a<Boolean> aVar2 = androidx.camera.core.impl.q1.U;
            Boolean bool2 = Boolean.TRUE;
            androidx.camera.core.impl.m2 m2Var = (androidx.camera.core.impl.m2) w0VarJ;
            m2Var.getClass();
            try {
                objC2 = m2Var.c(aVar2);
            } catch (IllegalArgumentException unused) {
                objC2 = bool2;
            }
            if (bool.equals(objC2)) {
                j2.q("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                j2.f("ImageCapture", "Requesting software JPEG due to device quirk.");
                ((androidx.camera.core.impl.h2) aVar.j()).U(aVar2, bool2);
            }
        }
        boolean zQ0 = q0(aVar.j());
        androidx.camera.core.impl.w0 w0VarJ2 = aVar.j();
        w0.a<Integer> aVar3 = androidx.camera.core.impl.q1.Q;
        androidx.camera.core.impl.m2 m2Var2 = (androidx.camera.core.impl.m2) w0VarJ2;
        m2Var2.getClass();
        Object objC3 = null;
        try {
            objC = m2Var2.c(aVar3);
        } catch (IllegalArgumentException unused2) {
            objC = null;
        }
        Integer num = (Integer) objC;
        if (num != null) {
            androidx.core.util.t.b(!N0() || num.intValue() == 256, "Cannot set non-JPEG buffer format with Extensions enabled.");
            ((androidx.camera.core.impl.h2) aVar.j()).U(androidx.camera.core.impl.t1.f4661j, Integer.valueOf(zQ0 ? 35 : num.intValue()));
        } else if (K0(aVar.j())) {
            ((androidx.camera.core.impl.h2) aVar.j()).U(androidx.camera.core.impl.t1.f4661j, 4101);
            ((androidx.camera.core.impl.h2) aVar.j()).U(androidx.camera.core.impl.t1.f4662k, m0.f5148m);
        } else if (zQ0) {
            ((androidx.camera.core.impl.h2) aVar.j()).U(androidx.camera.core.impl.t1.f4661j, 35);
        } else {
            androidx.camera.core.impl.w0 w0VarJ3 = aVar.j();
            w0.a<List<Pair<Integer, Size[]>>> aVar4 = androidx.camera.core.impl.u1.f4696u;
            androidx.camera.core.impl.m2 m2Var3 = (androidx.camera.core.impl.m2) w0VarJ3;
            m2Var3.getClass();
            try {
                objC3 = m2Var3.c(aVar4);
            } catch (IllegalArgumentException unused3) {
            }
            List list = (List) objC3;
            if (list == null) {
                ((androidx.camera.core.impl.h2) aVar.j()).U(androidx.camera.core.impl.t1.f4661j, 256);
            } else if (J0(list, 256)) {
                ((androidx.camera.core.impl.h2) aVar.j()).U(androidx.camera.core.impl.t1.f4661j, 256);
            } else if (J0(list, 35)) {
                ((androidx.camera.core.impl.h2) aVar.j()).U(androidx.camera.core.impl.t1.f4661j, 35);
            }
        }
        return aVar.u();
    }

    void P0() {
        synchronized (this.f5652s) {
            try {
                if (this.f5652s.get() != null) {
                    return;
                }
                this.f5652s.set(Integer.valueOf(u0()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.l1
    public void Q() {
        k0();
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.f3 R(@androidx.annotation.o0 androidx.camera.core.impl.w0 w0Var) {
        this.f5657x.g(w0Var);
        c0(b1.a(new Object[]{this.f5657x.p()}));
        f3.a aVarG = e().g();
        aVarG.d(w0Var);
        return aVarG.a();
    }

    public void R0(@androidx.annotation.o0 Rational rational) {
        this.f5655v = rational;
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    protected androidx.camera.core.impl.f3 S(@androidx.annotation.o0 androidx.camera.core.impl.f3 f3Var, @androidx.annotation.q0 androidx.camera.core.impl.f3 f3Var2) {
        z2.b bVarP0 = p0(i(), (androidx.camera.core.impl.q1) j(), f3Var);
        this.f5657x = bVarP0;
        c0(b1.a(new Object[]{bVarP0.p()}));
        H();
        return f3Var;
    }

    public void S0(int i10) {
        j2.a("ImageCapture", "setFlashMode: flashMode = " + i10);
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid flash mode: ", i10));
            }
            if (this.f5656w.h() == null) {
                throw new IllegalArgumentException("ScreenFlash not set for FLASH_MODE_SCREEN");
            }
            if (g() != null && r0() != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN");
            }
        }
        synchronized (this.f5652s) {
            this.f5654u = i10;
            b1();
        }
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void T() {
        k0();
        n0(false);
        V0(null);
    }

    public void T0(@androidx.annotation.q0 o oVar) {
        this.f5656w = androidx.camera.core.internal.j.f5045e.a(oVar);
        U0();
    }

    public void W0(int i10) {
        int iA = A();
        if (!Y(i10) || this.f5655v == null) {
            return;
        }
        this.f5655v = ImageUtil.i(Math.abs(androidx.camera.core.impl.utils.e.c(i10) - androidx.camera.core.impl.utils.e.c(iA)), this.f5655v);
    }

    @androidx.annotation.l0
    com.google.common.util.concurrent.t1<Void> X0(@androidx.annotation.o0 List<androidx.camera.core.impl.u0> list) {
        androidx.camera.core.impl.utils.x.c();
        return androidx.camera.core.impl.utils.futures.n.x(h().h(list, this.f5651r, this.f5653t), new t1(), androidx.camera.core.impl.utils.executor.c.b());
    }

    public void Y0(@androidx.annotation.o0 final l lVar, @androidx.annotation.o0 final Executor executor, @androidx.annotation.o0 final k kVar) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.r1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5494a.Y0(lVar, executor, kVar);
                }
            });
        } else {
            a1(executor, null, kVar, lVar);
        }
    }

    public void Z0(@androidx.annotation.o0 final Executor executor, @androidx.annotation.o0 final j jVar) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            androidx.camera.core.impl.utils.executor.c.f().execute(new Runnable() { // from class: androidx.camera.core.q1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5472a.Z0(executor, jVar);
                }
            });
        } else {
            a1(executor, jVar, null, null);
        }
    }

    void c1() {
        synchronized (this.f5652s) {
            try {
                Integer andSet = this.f5652s.getAndSet(null);
                if (andSet == null) {
                    return;
                }
                if (andSet.intValue() != u0()) {
                    b1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public androidx.camera.core.impl.s3<?> k(boolean z10, @androidx.annotation.o0 androidx.camera.core.impl.t3 t3Var) {
        d dVar = U;
        androidx.camera.core.impl.w0 w0VarA = t3Var.a(dVar.a().l0(), this.f5651r);
        if (z10) {
            w0VarA = androidx.camera.core.impl.w0.m0(w0VarA, dVar.a());
        }
        if (w0VarA == null) {
            return null;
        }
        return b.y(w0VarA).u();
    }

    boolean q0(@androidx.annotation.o0 androidx.camera.core.impl.g2 g2Var) {
        boolean z10;
        Boolean bool = Boolean.TRUE;
        w0.a<Boolean> aVar = androidx.camera.core.impl.q1.U;
        Boolean bool2 = Boolean.FALSE;
        boolean z11 = false;
        if (bool.equals(g2Var.f(aVar, bool2))) {
            if (N0()) {
                j2.q("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z10 = false;
            } else {
                z10 = true;
            }
            Integer num = (Integer) g2Var.f(androidx.camera.core.impl.q1.Q, null);
            if (num == null || num.intValue() == 256) {
                z11 = z10;
            } else {
                j2.q("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z11) {
                j2.q("ImageCapture", "Unable to support software JPEG. Disabling.");
                g2Var.U(aVar, bool2);
            }
        }
        return z11;
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    protected x2 s() {
        androidx.camera.core.impl.i0 i0VarG = g();
        Size sizeF = f();
        if (i0VarG == null || sizeF == null) {
            return null;
        }
        Rect rectC = C();
        Rational rational = this.f5655v;
        if (rectC == null) {
            rectC = rational != null ? ImageUtil.a(sizeF, rational) : new Rect(0, 0, sizeF.getWidth(), sizeF.getHeight());
        }
        int iR = r(i0VarG, false);
        Objects.requireNonNull(rectC);
        return new x2(sizeF, rectC, iR);
    }

    public int s0() {
        return this.f5651r;
    }

    @androidx.annotation.o0
    public String toString() {
        return "ImageCapture:".concat(o());
    }

    public int u0() {
        int iV0;
        synchronized (this.f5652s) {
            iV0 = this.f5654u;
            if (iV0 == -1) {
                iV0 = ((androidx.camera.core.impl.q1) j()).v0(2);
            }
        }
        return iV0;
    }

    @androidx.annotation.q0
    @androidx.annotation.m1
    androidx.camera.core.imagecapture.z w0() {
        return this.f5658y;
    }

    @androidx.annotation.g0(from = 1, to = 100)
    public int x0() {
        return y0();
    }

    @Override // androidx.camera.core.t3
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public Set<Integer> y() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @p0
    public int z0() {
        Integer num = (Integer) j().f(androidx.camera.core.impl.q1.R, 0);
        num.getClass();
        return num.intValue();
    }
}