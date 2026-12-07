package androidx.camera.core;

import android.util.Size;
import androidx.camera.core.c2;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ImageProxyDownsampler.java */
/* JADX INFO: loaded from: classes.dex */
final class d2 {

    /* JADX INFO: compiled from: ImageProxyDownsampler.java */
    class a implements c2.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ByteBuffer f4154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f4155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4156c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f4157d;

        a(byte[] bArr, int i10, int i11) {
            this.f4155b = bArr;
            this.f4156c = i10;
            this.f4157d = i11;
            this.f4154a = ByteBuffer.wrap(bArr);
        }

        @Override // androidx.camera.core.c2.a
        public int a() {
            return this.f4156c;
        }

        @Override // androidx.camera.core.c2.a
        public int b() {
            return this.f4157d;
        }

        @Override // androidx.camera.core.c2.a
        @androidx.annotation.o0
        public ByteBuffer getBuffer() {
            return this.f4154a;
        }
    }

    /* JADX INFO: compiled from: ImageProxyDownsampler.java */
    enum b {
        NEAREST_NEIGHBOR,
        AVERAGING
    }

    /* JADX INFO: compiled from: ImageProxyDownsampler.java */
    private static final class c extends z0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c2.a[] f4158d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f4159e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f4160f;

        c(c2 c2Var, c2.a[] aVarArr, int i10, int i11) {
            super(c2Var);
            this.f4158d = aVarArr;
            this.f4159e = i10;
            this.f4160f = i11;
        }

        @Override // androidx.camera.core.z0, androidx.camera.core.c2
        public int getHeight() {
            return this.f4160f;
        }

        @Override // androidx.camera.core.z0, androidx.camera.core.c2
        public int getWidth() {
            return this.f4159e;
        }

        @Override // androidx.camera.core.z0, androidx.camera.core.c2
        @androidx.annotation.o0
        public c2.a[] w1() {
            return this.f4158d;
        }
    }

    private d2() {
    }

    private static c2.a a(int i10, int i11, byte[] bArr) {
        return new a(bArr, i10, i11);
    }

    static z0 b(c2 c2Var, int i10, int i11, b bVar) {
        byte[] bArr;
        int i12;
        byte[] bArr2;
        if (c2Var.getFormat() != 35) {
            throw new UnsupportedOperationException("Only YUV_420_888 format is currently supported.");
        }
        if (c2Var.getWidth() < i10 || c2Var.getHeight() < i11) {
            throw new IllegalArgumentException("Downsampled dimension " + new Size(i10, i11) + " is not <= original dimension " + new Size(c2Var.getWidth(), c2Var.getHeight()) + ".");
        }
        if (c2Var.getWidth() == i10 && c2Var.getHeight() == i11) {
            return new c(c2Var, c2Var.w1(), i10, i11);
        }
        int[] iArr = {c2Var.getWidth(), c2Var.getWidth() / 2, c2Var.getWidth() / 2};
        int[] iArr2 = {c2Var.getHeight(), c2Var.getHeight() / 2, c2Var.getHeight() / 2};
        int i13 = i10 / 2;
        int[] iArr3 = {i10, i13, i13};
        int i14 = i11 / 2;
        int[] iArr4 = {i11, i14, i14};
        c2.a[] aVarArr = new c2.a[3];
        for (int i15 = 0; i15 < 3; i15++) {
            c2.a aVar = c2Var.w1()[i15];
            ByteBuffer buffer = aVar.getBuffer();
            byte[] bArr3 = new byte[iArr3[i15] * iArr4[i15]];
            int iOrdinal = bVar.ordinal();
            if (iOrdinal == 0) {
                bArr = bArr3;
                int i16 = iArr[i15];
                int iB = aVar.b();
                int iA = aVar.a();
                i12 = 1;
                d(buffer, i16, iB, iA, iArr2[i15], bArr, iArr3[i15], iArr4[i15]);
            } else if (iOrdinal != 1) {
                bArr2 = bArr3;
                i12 = 1;
                aVarArr[i15] = new a(bArr2, iArr3[i15], i12);
            } else {
                bArr = bArr3;
                int i17 = iArr[i15];
                int iB2 = aVar.b();
                int iA2 = aVar.a();
                i12 = 1;
                c(buffer, i17, iB2, iA2, iArr2[i15], bArr, iArr3[i15], iArr4[i15]);
            }
            bArr2 = bArr;
            aVarArr[i15] = new a(bArr2, iArr3[i15], i12);
        }
        return new c(c2Var, aVarArr, i10, i11);
    }

    private static void c(ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, byte[] bArr, int i14, int i15) {
        float f10 = i10 / i14;
        float f11 = i13 / i15;
        byte[] bArr2 = new byte[i12];
        byte[] bArr3 = new byte[i12];
        int[] iArr = new int[i14];
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17++) {
            iArr[i17] = ((int) (i17 * f10)) * i11;
        }
        synchronized (byteBuffer) {
            try {
                byteBuffer.rewind();
                int i18 = 0;
                while (i18 < i15) {
                    int i19 = (int) (i18 * f11);
                    int i20 = i13 - 1;
                    int iMin = Math.min(i19, i20) * i12;
                    int iMin2 = Math.min(i19 + 1, i20) * i12;
                    int i21 = i18 * i14;
                    byteBuffer.position(iMin);
                    byteBuffer.get(bArr2, i16, Math.min(i12, byteBuffer.remaining()));
                    byteBuffer.position(iMin2);
                    byteBuffer.get(bArr3, i16, Math.min(i12, byteBuffer.remaining()));
                    for (int i22 = i16; i22 < i14; i22++) {
                        int i23 = iArr[i22];
                        bArr[i21 + i22] = (byte) ((((((bArr2[i23] & 255) + (bArr2[i23 + i11] & 255)) + (bArr3[i23] & 255)) + (bArr3[i23 + i11] & 255)) / 4) & 255);
                    }
                    i18++;
                    i16 = 0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void d(ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, byte[] bArr, int i14, int i15) {
        float f10 = i10 / i14;
        float f11 = i13 / i15;
        byte[] bArr2 = new byte[i12];
        int[] iArr = new int[i14];
        for (int i16 = 0; i16 < i14; i16++) {
            iArr[i16] = ((int) (i16 * f10)) * i11;
        }
        synchronized (byteBuffer) {
            try {
                byteBuffer.rewind();
                for (int i17 = 0; i17 < i15; i17++) {
                    int i18 = i17 * i14;
                    byteBuffer.position(Math.min((int) (i17 * f11), i13 - 1) * i12);
                    byteBuffer.get(bArr2, 0, Math.min(i12, byteBuffer.remaining()));
                    for (int i19 = 0; i19 < i14; i19++) {
                        bArr[i18 + i19] = bArr2[iArr[i19]];
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}