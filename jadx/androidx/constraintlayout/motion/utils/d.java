package androidx.constraintlayout.motion.utils;

import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ViewSpline.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends androidx.constraintlayout.core.motion.utils.o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f40223g = "ViewSpline";

    /* JADX INFO: compiled from: ViewSpline.java */
    static class a extends d {
        a() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            view.setAlpha(a(f10));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    public static class b extends d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        String f40224h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        SparseArray<androidx.constraintlayout.widget.a> f40225i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float[] f40226j;

        public b(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
            this.f40224h = str.split(",")[1];
            this.f40225i = sparseArray;
        }

        @Override // androidx.constraintlayout.core.motion.utils.o
        public void g(int i10, float f10) {
            throw new RuntimeException("call of custom attribute setPoint");
        }

        @Override // androidx.constraintlayout.core.motion.utils.o
        public void j(int i10) {
            int size = this.f40225i.size();
            int iP = this.f40225i.valueAt(0).p();
            double[] dArr = new double[size];
            this.f40226j = new float[iP];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iP);
            for (int i11 = 0; i11 < size; i11++) {
                int iKeyAt = this.f40225i.keyAt(i11);
                androidx.constraintlayout.widget.a aVarValueAt = this.f40225i.valueAt(i11);
                dArr[i11] = ((double) iKeyAt) * 0.01d;
                aVarValueAt.l(this.f40226j);
                int i12 = 0;
                while (true) {
                    if (i12 < this.f40226j.length) {
                        dArr2[i11][i12] = r6[i12];
                        i12++;
                    }
                }
            }
            this.f39249a = androidx.constraintlayout.core.motion.utils.b.a(i10, dArr, dArr2);
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            this.f39249a.e(f10, this.f40226j);
            androidx.constraintlayout.motion.utils.a.b(this.f40225i.valueAt(0), view, this.f40226j);
        }

        public void n(int i10, androidx.constraintlayout.widget.a aVar) {
            this.f40225i.append(i10, aVar);
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class c extends d {
        c() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            view.setElevation(a(f10));
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.utils.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewSpline.java */
    public static class C0320d extends d {
        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
        }

        public void n(View view, float f10, double d10, double d11) {
            view.setRotation(a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class e extends d {
        e() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            view.setPivotX(a(f10));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class f extends d {
        f() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            view.setPivotY(a(f10));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class g extends d {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f40227h = false;

        g() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).J1(a(f10));
                return;
            }
            if (this.f40227h) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f40227h = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f10)));
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            }
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class h extends d {
        h() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            view.setRotation(a(f10));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class i extends d {
        i() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            view.setRotationX(a(f10));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class j extends d {
        j() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            view.setRotationY(a(f10));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class k extends d {
        k() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            view.setScaleX(a(f10));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class l extends d {
        l() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            view.setScaleY(a(f10));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class m extends d {
        m() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            view.setTranslationX(a(f10));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class n extends d {
        n() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            view.setTranslationY(a(f10));
        }
    }

    /* JADX INFO: compiled from: ViewSpline.java */
    static class o extends d {
        o() {
        }

        @Override // androidx.constraintlayout.motion.utils.d
        public void m(View view, float f10) {
            view.setTranslationZ(a(f10));
        }
    }

    public static d k(String str, SparseArray<androidx.constraintlayout.widget.a> sparseArray) {
        return new b(str, sparseArray);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static d l(String str) {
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
            case -797520672:
                if (str.equals("waveVariesBy")) {
                    b10 = 8;
                }
                break;
            case -760884510:
                if (str.equals("transformPivotX")) {
                    b10 = 9;
                }
                break;
            case -760884509:
                if (str.equals("transformPivotY")) {
                    b10 = 10;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    b10 = com.google.common.base.c.f81822m;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b10 = com.google.common.base.c.f81823n;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b10 = 13;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b10 = com.google.common.base.c.f81825p;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    b10 = com.google.common.base.c.f81826q;
                }
                break;
        }
        switch (b10) {
        }
        return new a();
    }

    public abstract void m(View view, float f10);
}