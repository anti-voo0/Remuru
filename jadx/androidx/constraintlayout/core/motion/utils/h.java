package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.utils.v;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: compiled from: KeyCycleOscillator.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f39163h = "KeyCycleOscillator";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.b f39164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f39165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f39166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39167d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f39168e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f39169f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ArrayList<e> f39170g = new ArrayList<>();

    /* JADX INFO: compiled from: KeyCycleOscillator.java */
    class a implements Comparator<e> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(e eVar, e eVar2) {
            return Integer.compare(eVar.f39194a, eVar2.f39194a);
        }
    }

    /* JADX INFO: compiled from: KeyCycleOscillator.java */
    private static class b extends h {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        String f39172i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f39173j;

        b(String str) {
            this.f39172i = str;
            this.f39173j = v.c.a(str);
        }

        @Override // androidx.constraintlayout.core.motion.utils.h
        public void h(androidx.constraintlayout.core.motion.f fVar, float f10) {
            fVar.c(this.f39173j, a(f10));
        }
    }

    /* JADX INFO: compiled from: KeyCycleOscillator.java */
    static class c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final int f39174q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final String f39175r = "CycleOscillator";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f39176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l f39177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f39178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f39179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f39180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float[] f39181f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double[] f39182g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        float[] f39183h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        float[] f39184i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float[] f39185j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float[] f39186k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f39187l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        androidx.constraintlayout.core.motion.utils.b f39188m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double[] f39189n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double[] f39190o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f39191p;

        c(int i10, String str, int i11, int i12) {
            l lVar = new l();
            this.f39177b = lVar;
            this.f39178c = 0;
            this.f39179d = 1;
            this.f39180e = 2;
            this.f39187l = i10;
            this.f39176a = i11;
            lVar.g(i10, str);
            this.f39181f = new float[i12];
            this.f39182g = new double[i12];
            this.f39183h = new float[i12];
            this.f39184i = new float[i12];
            this.f39185j = new float[i12];
            this.f39186k = new float[i12];
        }

        public double a() {
            return this.f39189n[1];
        }

        public double b(float f10) {
            androidx.constraintlayout.core.motion.utils.b bVar = this.f39188m;
            if (bVar != null) {
                double d10 = f10;
                bVar.g(d10, this.f39190o);
                this.f39188m.d(d10, this.f39189n);
            } else {
                double[] dArr = this.f39190o;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d11 = f10;
            double dE = this.f39177b.e(d11, this.f39189n[1]);
            double d12 = this.f39177b.d(d11, this.f39189n[1], this.f39190o[1]);
            double[] dArr2 = this.f39190o;
            return (d12 * this.f39189n[2]) + (dE * dArr2[2]) + dArr2[0];
        }

        public double c(float f10) {
            androidx.constraintlayout.core.motion.utils.b bVar = this.f39188m;
            if (bVar != null) {
                bVar.d(f10, this.f39189n);
            } else {
                double[] dArr = this.f39189n;
                dArr[0] = this.f39184i[0];
                dArr[1] = this.f39185j[0];
                dArr[2] = this.f39181f[0];
            }
            double[] dArr2 = this.f39189n;
            return (this.f39177b.e(f10, dArr2[1]) * this.f39189n[2]) + dArr2[0];
        }

        public void d(int i10, int i11, float f10, float f11, float f12, float f13) {
            this.f39182g[i10] = ((double) i11) / 100.0d;
            this.f39183h[i10] = f10;
            this.f39184i[i10] = f11;
            this.f39185j[i10] = f12;
            this.f39181f[i10] = f13;
        }

        public void e(float f10) {
            this.f39191p = f10;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f39182g.length, 3);
            float[] fArr = this.f39181f;
            this.f39189n = new double[fArr.length + 2];
            this.f39190o = new double[fArr.length + 2];
            if (this.f39182g[0] > 0.0d) {
                this.f39177b.a(0.0d, this.f39183h[0]);
            }
            double[] dArr2 = this.f39182g;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f39177b.a(1.0d, this.f39183h[length]);
            }
            for (int i10 = 0; i10 < dArr.length; i10++) {
                double[] dArr3 = dArr[i10];
                dArr3[0] = this.f39184i[i10];
                dArr3[1] = this.f39185j[i10];
                dArr3[2] = this.f39181f[i10];
                this.f39177b.a(this.f39182g[i10], this.f39183h[i10]);
            }
            this.f39177b.f();
            double[] dArr4 = this.f39182g;
            if (dArr4.length > 1) {
                this.f39188m = androidx.constraintlayout.core.motion.utils.b.a(0, dArr4, dArr);
            } else {
                this.f39188m = null;
            }
        }
    }

    /* JADX INFO: compiled from: KeyCycleOscillator.java */
    public static class d extends h {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        String f39192i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f39193j;

        public d(String str) {
            this.f39192i = str;
            this.f39193j = v.c.a(str);
        }

        @Override // androidx.constraintlayout.core.motion.utils.h
        public void h(androidx.constraintlayout.core.motion.f fVar, float f10) {
            fVar.c(this.f39193j, a(f10));
        }

        public void l(androidx.constraintlayout.core.motion.f fVar, float f10, double d10, double d11) {
            fVar.R(a(f10) + ((float) Math.toDegrees(Math.atan2(d11, d10))));
        }
    }

    /* JADX INFO: compiled from: KeyCycleOscillator.java */
    static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f39194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f39195b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        float f39196c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        float f39197d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f39198e;

        e(int i10, float f10, float f11, float f12, float f13) {
            this.f39194a = i10;
            this.f39195b = f13;
            this.f39196c = f11;
            this.f39197d = f10;
            this.f39198e = f12;
        }
    }

    public static h d(String str) {
        return str.equals("pathRotate") ? new d(str) : new b(str);
    }

    public float a(float f10) {
        return (float) this.f39165b.c(f10);
    }

    public androidx.constraintlayout.core.motion.utils.b b() {
        return this.f39164a;
    }

    public float c(float f10) {
        return (float) this.f39165b.b(f10);
    }

    protected void e(Object obj) {
    }

    public void f(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13) {
        this.f39170g.add(new e(i10, f10, f11, f12, f13));
        if (i12 != -1) {
            this.f39169f = i12;
        }
        this.f39167d = i11;
        this.f39168e = str;
    }

    public void g(int i10, int i11, String str, int i12, float f10, float f11, float f12, float f13, Object obj) {
        this.f39170g.add(new e(i10, f10, f11, f12, f13));
        if (i12 != -1) {
            this.f39169f = i12;
        }
        this.f39167d = i11;
        e(obj);
        this.f39168e = str;
    }

    public void h(androidx.constraintlayout.core.motion.f fVar, float f10) {
    }

    public void i(String str) {
        this.f39166c = str;
    }

    public void j(float f10) {
        int size = this.f39170g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f39170g, new a());
        double[] dArr = new double[size];
        char c10 = 2;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f39165b = new c(this.f39167d, this.f39168e, this.f39169f, size);
        ArrayList<e> arrayList = this.f39170g;
        int size2 = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size2) {
            int i12 = i10 + 1;
            e eVar = arrayList.get(i10);
            float f11 = eVar.f39197d;
            dArr[i11] = ((double) f11) * 0.01d;
            double[] dArr3 = dArr2[i11];
            float f12 = eVar.f39195b;
            dArr3[0] = f12;
            float f13 = eVar.f39196c;
            char c11 = c10;
            dArr3[1] = f13;
            float f14 = eVar.f39198e;
            dArr3[c11] = f14;
            this.f39165b.d(i11, eVar.f39194a, f11, f13, f14, f12);
            i11++;
            i10 = i12;
            c10 = c11;
            dArr2 = dArr2;
        }
        this.f39165b.e(f10);
        this.f39164a = androidx.constraintlayout.core.motion.utils.b.a(0, dArr, dArr2);
    }

    public boolean k() {
        return this.f39169f == 1;
    }

    public String toString() {
        String string = this.f39166c;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        ArrayList<e> arrayList = this.f39170g;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            e eVar = arrayList.get(i10);
            i10++;
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(string, "[");
            sbA.append(eVar.f39194a);
            sbA.append(" , ");
            sbA.append(decimalFormat.format(r5.f39195b));
            sbA.append("] ");
            string = sbA.toString();
        }
        return string;
    }
}