package androidx.constraintlayout.core.motion.utils;

import java.io.PrintStream;
import java.util.Arrays;

/* JADX INFO: compiled from: KeyFrameArray.java */
/* JADX INFO: loaded from: classes2.dex */
public class i {

    /* JADX INFO: compiled from: KeyFrameArray.java */
    public static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f39199d = 999;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f39200a = new int[101];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.constraintlayout.core.motion.a[] f39201b = new androidx.constraintlayout.core.motion.a[101];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f39202c;

        public a() {
            b();
        }

        public void a(int i10, androidx.constraintlayout.core.motion.a aVar) {
            if (this.f39201b[i10] != null) {
                e(i10);
            }
            this.f39201b[i10] = aVar;
            int[] iArr = this.f39200a;
            int i11 = this.f39202c;
            this.f39202c = i11 + 1;
            iArr[i11] = i10;
            Arrays.sort(iArr);
        }

        public void b() {
            Arrays.fill(this.f39200a, 999);
            Arrays.fill(this.f39201b, (Object) null);
            this.f39202c = 0;
        }

        public void c() {
            System.out.println("V: " + Arrays.toString(Arrays.copyOf(this.f39200a, this.f39202c)));
            System.out.print("K: [");
            int i10 = 0;
            while (i10 < this.f39202c) {
                PrintStream printStream = System.out;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10 == 0 ? "" : ", ");
                sb2.append(g(i10));
                printStream.print(sb2.toString());
                i10++;
            }
            System.out.println("]");
        }

        public int d(int i10) {
            return this.f39200a[i10];
        }

        public void e(int i10) {
            this.f39201b[i10] = null;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int i13 = this.f39202c;
                if (i11 >= i13) {
                    this.f39202c = i13 - 1;
                    return;
                }
                int[] iArr = this.f39200a;
                if (i10 == iArr[i11]) {
                    iArr[i11] = 999;
                    i12++;
                }
                if (i11 != i12) {
                    iArr[i11] = iArr[i12];
                }
                i12++;
                i11++;
            }
        }

        public int f() {
            return this.f39202c;
        }

        public androidx.constraintlayout.core.motion.a g(int i10) {
            return this.f39201b[this.f39200a[i10]];
        }
    }

    /* JADX INFO: compiled from: KeyFrameArray.java */
    public static class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f39203d = 999;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f39204a = new int[101];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        androidx.constraintlayout.core.motion.b[] f39205b = new androidx.constraintlayout.core.motion.b[101];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f39206c;

        public b() {
            b();
        }

        public void a(int i10, androidx.constraintlayout.core.motion.b bVar) {
            if (this.f39205b[i10] != null) {
                e(i10);
            }
            this.f39205b[i10] = bVar;
            int[] iArr = this.f39204a;
            int i11 = this.f39206c;
            this.f39206c = i11 + 1;
            iArr[i11] = i10;
            Arrays.sort(iArr);
        }

        public void b() {
            Arrays.fill(this.f39204a, 999);
            Arrays.fill(this.f39205b, (Object) null);
            this.f39206c = 0;
        }

        public void c() {
            System.out.println("V: " + Arrays.toString(Arrays.copyOf(this.f39204a, this.f39206c)));
            System.out.print("K: [");
            int i10 = 0;
            while (i10 < this.f39206c) {
                PrintStream printStream = System.out;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10 == 0 ? "" : ", ");
                sb2.append(g(i10));
                printStream.print(sb2.toString());
                i10++;
            }
            System.out.println("]");
        }

        public int d(int i10) {
            return this.f39204a[i10];
        }

        public void e(int i10) {
            this.f39205b[i10] = null;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int i13 = this.f39206c;
                if (i11 >= i13) {
                    this.f39206c = i13 - 1;
                    return;
                }
                int[] iArr = this.f39204a;
                if (i10 == iArr[i11]) {
                    iArr[i11] = 999;
                    i12++;
                }
                if (i11 != i12) {
                    iArr[i11] = iArr[i12];
                }
                i12++;
                i11++;
            }
        }

        public int f() {
            return this.f39206c;
        }

        public androidx.constraintlayout.core.motion.b g(int i10) {
            return this.f39205b[this.f39204a[i10]];
        }
    }

    /* JADX INFO: compiled from: KeyFrameArray.java */
    static class c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f39207d = 999;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f39208a = new int[101];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float[][] f39209b = new float[101][];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f39210c;

        c() {
            b();
        }

        public void a(int i10, float[] fArr) {
            if (this.f39209b[i10] != null) {
                e(i10);
            }
            this.f39209b[i10] = fArr;
            int[] iArr = this.f39208a;
            int i11 = this.f39210c;
            this.f39210c = i11 + 1;
            iArr[i11] = i10;
            Arrays.sort(iArr);
        }

        public void b() {
            Arrays.fill(this.f39208a, 999);
            Arrays.fill(this.f39209b, (Object) null);
            this.f39210c = 0;
        }

        public void c() {
            System.out.println("V: " + Arrays.toString(Arrays.copyOf(this.f39208a, this.f39210c)));
            System.out.print("K: [");
            int i10 = 0;
            while (i10 < this.f39210c) {
                PrintStream printStream = System.out;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i10 == 0 ? "" : ", ");
                sb2.append(Arrays.toString(g(i10)));
                printStream.print(sb2.toString());
                i10++;
            }
            System.out.println("]");
        }

        public int d(int i10) {
            return this.f39208a[i10];
        }

        public void e(int i10) {
            this.f39209b[i10] = null;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int i13 = this.f39210c;
                if (i11 >= i13) {
                    this.f39210c = i13 - 1;
                    return;
                }
                int[] iArr = this.f39208a;
                if (i10 == iArr[i11]) {
                    iArr[i11] = 999;
                    i12++;
                }
                if (i11 != i12) {
                    iArr[i11] = iArr[i12];
                }
                i12++;
                i11++;
            }
        }

        public int f() {
            return this.f39210c;
        }

        public float[] g(int i10) {
            return this.f39209b[this.f39208a[i10]];
        }
    }
}