package androidx.constraintlayout.motion.utils;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.t;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ViewTimeCycle.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f40233p = "ViewTimeCycle";

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class a extends f {
        a() {
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setAlpha(g(f10, j10, view, gVar));
            return this.f39312h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    public static class b extends f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        String f40234q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        SparseArray<androidx.constraintlayout.widget.a> f40235r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        SparseArray<float[]> f40236s = new SparseArray<>();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        float[] f40237t;

        public b(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
            this.f40234q = str.split(",")[1];
            this.f40235r = sparseArray;
        }

        @Override // androidx.constraintlayout.core.motion.utils.t
        public void c(int i10, float f10, float f11, int i11, float f12) {
            throw new RuntimeException("Wrong call for custom attribute");
        }

        @Override // androidx.constraintlayout.core.motion.utils.t
        public void f(int i10) {
            int size = this.f40235r.size();
            int iP = this.f40235r.valueAt(0).p();
            double[] dArr = new double[size];
            int i11 = iP + 2;
            this.f40237t = new float[i11];
            this.f39311g = new float[iP];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i11);
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = this.f40235r.keyAt(i12);
                androidx.constraintlayout.widget.a aVarValueAt = this.f40235r.valueAt(i12);
                float[] fArrValueAt = this.f40236s.valueAt(i12);
                dArr[i12] = ((double) iKeyAt) * 0.01d;
                aVarValueAt.l(this.f40237t);
                int i13 = 0;
                while (true) {
                    if (i13 < this.f40237t.length) {
                        dArr2[i12][i13] = r8[i13];
                        i13++;
                    }
                }
                double[] dArr3 = dArr2[i12];
                dArr3[iP] = fArrValueAt[0];
                dArr3[iP + 1] = fArrValueAt[1];
            }
            this.f39305a = androidx.constraintlayout.core.motion.utils.b.a(i10, dArr, dArr2);
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            this.f39305a.e(f10, this.f40237t);
            float[] fArr = this.f40237t;
            float f11 = fArr[fArr.length - 2];
            float f12 = fArr[fArr.length - 1];
            long j11 = j10 - this.f39313i;
            if (Float.isNaN(this.f39314j)) {
                float fA = gVar.a(view, this.f40234q, 0);
                this.f39314j = fA;
                if (Float.isNaN(fA)) {
                    this.f39314j = 0.0f;
                }
            }
            float f13 = (float) ((((j11 * 1.0E-9d) * ((double) f11)) + ((double) this.f39314j)) % 1.0d);
            this.f39314j = f13;
            this.f39313i = j10;
            float fA2 = a(f13);
            this.f39312h = false;
            int i10 = 0;
            while (true) {
                float[] fArr2 = this.f39311g;
                if (i10 >= fArr2.length) {
                    break;
                }
                boolean z10 = this.f39312h;
                float f14 = this.f40237t[i10];
                this.f39312h = z10 | (((double) f14) != 0.0d);
                fArr2[i10] = (f14 * fA2) + f12;
                i10++;
            }
            androidx.constraintlayout.motion.utils.a.b(this.f40235r.valueAt(0), view, this.f39311g);
            if (f11 != 0.0f) {
                this.f39312h = true;
            }
            return this.f39312h;
        }

        public void k(int i10, androidx.constraintlayout.widget.a aVar, float f10, int i11, float f11) {
            this.f40235r.append(i10, aVar);
            this.f40236s.append(i10, new float[]{f10, f11});
            this.f39306b = Math.max(this.f39306b, i11);
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class c extends f {
        c() {
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setElevation(g(f10, j10, view, gVar));
            return this.f39312h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    public static class d extends f {
        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            return this.f39312h;
        }

        public boolean k(View view, androidx.constraintlayout.core.motion.utils.g gVar, float f10, long j10, double d10, double d11) {
            view.setRotation(g(f10, j10, view, gVar) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
            return this.f39312h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class e extends f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f40238q = false;

        e() {
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            e eVar;
            Method method;
            if (view instanceof MotionLayout) {
                eVar = this;
                ((MotionLayout) view).J1(eVar.g(f10, j10, view, gVar));
            } else {
                eVar = this;
                if (eVar.f40238q) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    eVar.f40238q = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(eVar.g(f10, j10, view, gVar)));
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            return eVar.f39312h;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.utils.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class C0321f extends f {
        C0321f() {
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setRotation(g(f10, j10, view, gVar));
            return this.f39312h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class g extends f {
        g() {
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setRotationX(g(f10, j10, view, gVar));
            return this.f39312h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class h extends f {
        h() {
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setRotationY(g(f10, j10, view, gVar));
            return this.f39312h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class i extends f {
        i() {
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setScaleX(g(f10, j10, view, gVar));
            return this.f39312h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class j extends f {
        j() {
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setScaleY(g(f10, j10, view, gVar));
            return this.f39312h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class k extends f {
        k() {
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setTranslationX(g(f10, j10, view, gVar));
            return this.f39312h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class l extends f {
        l() {
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setTranslationY(g(f10, j10, view, gVar));
            return this.f39312h;
        }
    }

    /* JADX INFO: compiled from: ViewTimeCycle.java */
    static class m extends f {
        m() {
        }

        @Override // androidx.constraintlayout.motion.utils.f
        public boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar) {
            view.setTranslationZ(g(f10, j10, view, gVar));
            return this.f39312h;
        }
    }

    public static f h(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
        return new b(str, sparseArray);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static f i(String str, long j10) {
        f gVar;
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    b10 = 0;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b10 = 1;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b10 = 2;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b10 = 3;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b10 = 4;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    b10 = 5;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b10 = 6;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b10 = 7;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    b10 = 8;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b10 = 9;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b10 = 10;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
        }
        switch (b10) {
            case 0:
                gVar = new g();
                break;
            case 1:
                gVar = new h();
                break;
            case 2:
                gVar = new k();
                break;
            case 3:
                gVar = new l();
                break;
            case 4:
                gVar = new m();
                break;
            case 5:
                gVar = new e();
                break;
            case 6:
                gVar = new i();
                break;
            case 7:
                gVar = new j();
                break;
            case 8:
                gVar = new C0321f();
                break;
            case 9:
                gVar = new c();
                break;
            case 10:
                gVar = new d();
                break;
            case 11:
                gVar = new a();
                break;
            default:
                return null;
        }
        gVar.d(j10);
        return gVar;
    }

    public float g(float f10, long j10, View view, androidx.constraintlayout.core.motion.utils.g gVar) {
        this.f39305a.e(f10, this.f39311g);
        float[] fArr = this.f39311g;
        float f11 = fArr[1];
        if (f11 == 0.0f) {
            this.f39312h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f39314j)) {
            float fA = gVar.a(view, this.f39310f, 0);
            this.f39314j = fA;
            if (Float.isNaN(fA)) {
                this.f39314j = 0.0f;
            }
        }
        float f12 = (float) (((((j10 - this.f39313i) * 1.0E-9d) * ((double) f11)) + ((double) this.f39314j)) % 1.0d);
        this.f39314j = f12;
        gVar.b(view, this.f39310f, 0, f12);
        this.f39313i = j10;
        float f13 = this.f39311g[0];
        float fA2 = (a(this.f39314j) * f13) + this.f39311g[2];
        this.f39312h = (f13 == 0.0f && f11 == 0.0f) ? false : true;
        return fA2;
    }

    public abstract boolean j(View view, float f10, long j10, androidx.constraintlayout.core.motion.utils.g gVar);
}