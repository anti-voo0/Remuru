package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.r4;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CodedOutputStream extends v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f44755c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f44756d = q4.S();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final int f44757e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f44758f = 4096;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b0 f44759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f44760b;

    public static class OutOfSpaceException extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final long f44761a = -6947486886997889499L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f44762b = "CodedOutputStream was writing to a flat byte array and ran out of space.";

        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        OutOfSpaceException(String str) {
            super(androidx.camera.camera2.internal.q2.a("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str));
        }

        OutOfSpaceException(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        OutOfSpaceException(String str, Throwable th) {
            super(androidx.camera.camera2.internal.q2.a("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), th);
        }
    }

    private static abstract class b extends CodedOutputStream {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final byte[] f44763g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final int f44764h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f44765i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f44766j;

        b(int i10) {
            super();
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f44763g = bArr;
            this.f44764h = bArr.length;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int f1() {
            return this.f44766j;
        }

        final void j2(byte b10) {
            byte[] bArr = this.f44763g;
            int i10 = this.f44765i;
            this.f44765i = i10 + 1;
            bArr[i10] = b10;
            this.f44766j++;
        }

        final void k2(int i10) {
            byte[] bArr = this.f44763g;
            int i11 = this.f44765i;
            int i12 = i11 + 1;
            this.f44765i = i12;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f44765i = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f44765i = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f44765i = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
            this.f44766j += 4;
        }

        final void l2(long j10) {
            byte[] bArr = this.f44763g;
            int i10 = this.f44765i;
            int i11 = i10 + 1;
            this.f44765i = i11;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f44765i = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f44765i = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f44765i = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f44765i = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f44765i = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f44765i = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f44765i = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            this.f44766j += 8;
        }

        final void m2(int i10) {
            if (i10 >= 0) {
                o2(i10);
            } else {
                p2(i10);
            }
        }

        final void n2(int i10, int i11) {
            o2((i10 << 3) | i11);
        }

        final void o2(int i10) {
            if (!CodedOutputStream.f44756d) {
                while ((i10 & androidx.work.z0.f65976n) != 0) {
                    byte[] bArr = this.f44763g;
                    int i11 = this.f44765i;
                    this.f44765i = i11 + 1;
                    bArr[i11] = (byte) ((i10 & 127) | 128);
                    this.f44766j++;
                    i10 >>>= 7;
                }
                byte[] bArr2 = this.f44763g;
                int i12 = this.f44765i;
                this.f44765i = i12 + 1;
                bArr2[i12] = (byte) i10;
                this.f44766j++;
                return;
            }
            long j10 = this.f44765i;
            while ((i10 & androidx.work.z0.f65976n) != 0) {
                byte[] bArr3 = this.f44763g;
                int i13 = this.f44765i;
                this.f44765i = i13 + 1;
                q4.d0(bArr3, i13, (byte) ((i10 & 127) | 128));
                i10 >>>= 7;
            }
            byte[] bArr4 = this.f44763g;
            int i14 = this.f44765i;
            this.f44765i = i14 + 1;
            q4.d0(bArr4, i14, (byte) i10);
            this.f44766j += (int) (((long) this.f44765i) - j10);
        }

        final void p2(long j10) {
            if (!CodedOutputStream.f44756d) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f44763g;
                    int i10 = this.f44765i;
                    this.f44765i = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) & 127) | 128);
                    this.f44766j++;
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f44763g;
                int i11 = this.f44765i;
                this.f44765i = i11 + 1;
                bArr2[i11] = (byte) j10;
                this.f44766j++;
                return;
            }
            long j11 = this.f44765i;
            while ((j10 & (-128)) != 0) {
                byte[] bArr3 = this.f44763g;
                int i12 = this.f44765i;
                this.f44765i = i12 + 1;
                q4.d0(bArr3, i12, (byte) ((((int) j10) & 127) | 128));
                j10 >>>= 7;
            }
            byte[] bArr4 = this.f44763g;
            int i13 = this.f44765i;
            this.f44765i = i13 + 1;
            q4.d0(bArr4, i13, (byte) j10);
            this.f44766j += (int) (((long) this.f44765i) - j11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int r1() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    private static class c extends CodedOutputStream {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f44767g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f44768h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f44769i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f44770j;

        c(byte[] bArr, int i10, int i11) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i12 = i10 + i11;
            if ((i10 | i11 | (bArr.length - i12)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            this.f44767g = bArr;
            this.f44768h = i10;
            this.f44770j = i10;
            this.f44769i = i12;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void C1(int i10) throws IOException {
            try {
                byte[] bArr = this.f44767g;
                int i11 = this.f44770j;
                int i12 = i11 + 1;
                this.f44770j = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f44770j = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f44770j = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f44770j = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f44770j), Integer.valueOf(this.f44769i), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void D1(long j10) throws IOException {
            try {
                byte[] bArr = this.f44767g;
                int i10 = this.f44770j;
                int i11 = i10 + 1;
                this.f44770j = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f44770j = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f44770j = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f44770j = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f44770j = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f44770j = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f44770j = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f44770j = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f44770j), Integer.valueOf(this.f44769i), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void J1(int i10) throws IOException {
            if (i10 >= 0) {
                h2(i10);
            } else {
                i2(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void L1(int i10, i2 i2Var) throws IOException {
            g2(i10, 2);
            N1(i2Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        final void M1(int i10, i2 i2Var, n3 n3Var) throws IOException {
            g2(i10, 2);
            h2(((androidx.datastore.preferences.protobuf.a) i2Var).Y(n3Var));
            n3Var.f(i2Var, this.f44759a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void N(int i10, w wVar) throws IOException {
            g2(i10, 2);
            z1(wVar);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void N1(i2 i2Var) throws IOException {
            h2(i2Var.F1());
            i2Var.q2(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        final void O1(i2 i2Var, n3 n3Var) throws IOException {
            h2(((androidx.datastore.preferences.protobuf.a) i2Var).Y(n3Var));
            n3Var.f(i2Var, this.f44759a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void P1(int i10, i2 i2Var) throws IOException {
            g2(1, 3);
            l(2, i10);
            L1(3, i2Var);
            g2(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public final void T(byte b10) throws IOException {
            try {
                byte[] bArr = this.f44767g;
                int i10 = this.f44770j;
                this.f44770j = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f44770j), Integer.valueOf(this.f44769i), 1), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void T1(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                V(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            U(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public final void U(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f44767g, this.f44770j, iRemaining);
                this.f44770j += iRemaining;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f44770j), Integer.valueOf(this.f44769i), Integer.valueOf(iRemaining)), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public final void V(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f44767g, this.f44770j, i11);
                this.f44770j += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f44770j), Integer.valueOf(this.f44769i), Integer.valueOf(i11)), e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public final void W(ByteBuffer byteBuffer) throws IOException {
            U(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public final void X(byte[] bArr, int i10, int i11) throws IOException {
            V(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void Y1(int i10, w wVar) throws IOException {
            g2(1, 3);
            l(2, i10);
            N(3, wVar);
            g2(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void c(int i10, int i11) throws IOException {
            g2(i10, 5);
            C1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void e(int i10, String str) throws IOException {
            g2(i10, 2);
            f2(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void e1() {
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void f(int i10, long j10) throws IOException {
            g2(i10, 0);
            i2(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int f1() {
            return this.f44770j - this.f44768h;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void f2(String str) throws IOException {
            int i10 = this.f44770j;
            try {
                int iZ0 = CodedOutputStream.Z0(str.length() * 3);
                int iZ02 = CodedOutputStream.Z0(str.length());
                if (iZ02 != iZ0) {
                    h2(r4.k(str));
                    this.f44770j = r4.i(str, this.f44767g, this.f44770j, r1());
                    return;
                }
                int i11 = i10 + iZ02;
                this.f44770j = i11;
                int i12 = r4.i(str, this.f44767g, i11, r1());
                this.f44770j = i10;
                h2((i12 - i10) - iZ02);
                this.f44770j = i12;
            } catch (r4.d e10) {
                this.f44770j = i10;
                g1(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void g2(int i10, int i11) throws IOException {
            h2((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void h(int i10, int i11) throws IOException {
            g2(i10, 0);
            J1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void h2(int i10) throws IOException {
            if (!CodedOutputStream.f44756d || androidx.datastore.preferences.protobuf.e.c() || r1() < 5) {
                while ((i10 & androidx.work.z0.f65976n) != 0) {
                    try {
                        byte[] bArr = this.f44767g;
                        int i11 = this.f44770j;
                        this.f44770j = i11 + 1;
                        bArr[i11] = (byte) ((i10 & 127) | 128);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f44770j), Integer.valueOf(this.f44769i), 1), e10);
                    }
                }
                byte[] bArr2 = this.f44767g;
                int i12 = this.f44770j;
                this.f44770j = i12 + 1;
                bArr2[i12] = (byte) i10;
                return;
            }
            if ((i10 & androidx.work.z0.f65976n) == 0) {
                byte[] bArr3 = this.f44767g;
                int i13 = this.f44770j;
                this.f44770j = i13 + 1;
                q4.d0(bArr3, i13, (byte) i10);
                return;
            }
            byte[] bArr4 = this.f44767g;
            int i14 = this.f44770j;
            this.f44770j = i14 + 1;
            q4.d0(bArr4, i14, (byte) (i10 | 128));
            int i15 = i10 >>> 7;
            if ((i15 & androidx.work.z0.f65976n) == 0) {
                byte[] bArr5 = this.f44767g;
                int i16 = this.f44770j;
                this.f44770j = i16 + 1;
                q4.d0(bArr5, i16, (byte) i15);
                return;
            }
            byte[] bArr6 = this.f44767g;
            int i17 = this.f44770j;
            this.f44770j = i17 + 1;
            q4.d0(bArr6, i17, (byte) (i15 | 128));
            int i18 = i10 >>> 14;
            if ((i18 & androidx.work.z0.f65976n) == 0) {
                byte[] bArr7 = this.f44767g;
                int i19 = this.f44770j;
                this.f44770j = i19 + 1;
                q4.d0(bArr7, i19, (byte) i18);
                return;
            }
            byte[] bArr8 = this.f44767g;
            int i20 = this.f44770j;
            this.f44770j = i20 + 1;
            q4.d0(bArr8, i20, (byte) (i18 | 128));
            int i21 = i10 >>> 21;
            if ((i21 & androidx.work.z0.f65976n) == 0) {
                byte[] bArr9 = this.f44767g;
                int i22 = this.f44770j;
                this.f44770j = i22 + 1;
                q4.d0(bArr9, i22, (byte) i21);
                return;
            }
            byte[] bArr10 = this.f44767g;
            int i23 = this.f44770j;
            this.f44770j = i23 + 1;
            q4.d0(bArr10, i23, (byte) (i21 | 128));
            byte[] bArr11 = this.f44767g;
            int i24 = this.f44770j;
            this.f44770j = i24 + 1;
            q4.d0(bArr11, i24, (byte) (i10 >>> 28));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void i2(long j10) throws IOException {
            if (CodedOutputStream.f44756d && r1() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f44767g;
                    int i10 = this.f44770j;
                    this.f44770j = i10 + 1;
                    q4.d0(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f44767g;
                int i11 = this.f44770j;
                this.f44770j = i11 + 1;
                q4.d0(bArr2, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f44767g;
                    int i12 = this.f44770j;
                    this.f44770j = i12 + 1;
                    bArr3[i12] = (byte) ((((int) j10) & 127) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f44770j), Integer.valueOf(this.f44769i), 1), e10);
                }
            }
            byte[] bArr4 = this.f44767g;
            int i13 = this.f44770j;
            this.f44770j = i13 + 1;
            bArr4[i13] = (byte) j10;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void l(int i10, int i11) throws IOException {
            g2(i10, 0);
            h2(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void n(int i10, long j10) throws IOException {
            g2(i10, 1);
            D1(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void p(int i10, boolean z10) throws IOException {
            g2(i10, 0);
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final int r1() {
            return this.f44769i - this.f44770j;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void u1(int i10, byte[] bArr) throws IOException {
            v1(i10, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void v1(int i10, byte[] bArr, int i11, int i12) throws IOException {
            g2(i10, 2);
            x1(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void x1(byte[] bArr, int i10, int i11) throws IOException {
            h2(i11);
            V(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void y1(int i10, ByteBuffer byteBuffer) throws IOException {
            g2(i10, 2);
            h2(byteBuffer.capacity());
            T1(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public final void z1(w wVar) throws IOException {
            h2(wVar.size());
            wVar.B0(this);
        }
    }

    private static final class d extends b {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final v f44771k;

        d(v vVar, int i10) {
            super(i10);
            if (vVar == null) {
                throw new NullPointerException("out");
            }
            this.f44771k = vVar;
        }

        private void q2() throws IOException {
            this.f44771k.V(this.f44763g, 0, this.f44765i);
            this.f44765i = 0;
        }

        private void r2(int i10) throws IOException {
            if (this.f44764h - this.f44765i < i10) {
                q2();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void C1(int i10) throws IOException {
            r2(4);
            k2(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void D1(long j10) throws IOException {
            r2(8);
            l2(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void J1(int i10) throws IOException {
            if (i10 >= 0) {
                h2(i10);
            } else {
                i2(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void L1(int i10, i2 i2Var) throws IOException {
            g2(i10, 2);
            N1(i2Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void M1(int i10, i2 i2Var, n3 n3Var) throws IOException {
            g2(i10, 2);
            O1(i2Var, n3Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void N(int i10, w wVar) throws IOException {
            g2(i10, 2);
            z1(wVar);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void N1(i2 i2Var) throws IOException {
            h2(i2Var.F1());
            i2Var.q2(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void O1(i2 i2Var, n3 n3Var) throws IOException {
            h2(((androidx.datastore.preferences.protobuf.a) i2Var).Y(n3Var));
            n3Var.f(i2Var, this.f44759a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void P1(int i10, i2 i2Var) throws IOException {
            g2(1, 3);
            l(2, i10);
            L1(3, i2Var);
            g2(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void T(byte b10) throws IOException {
            if (this.f44765i == this.f44764h) {
                q2();
            }
            j2(b10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void T1(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                V(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            U(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void U(ByteBuffer byteBuffer) throws IOException {
            e1();
            int iRemaining = byteBuffer.remaining();
            this.f44771k.U(byteBuffer);
            this.f44766j += iRemaining;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void V(byte[] bArr, int i10, int i11) throws IOException {
            e1();
            this.f44771k.V(bArr, i10, i11);
            this.f44766j += i11;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void W(ByteBuffer byteBuffer) throws IOException {
            e1();
            int iRemaining = byteBuffer.remaining();
            this.f44771k.W(byteBuffer);
            this.f44766j += iRemaining;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void X(byte[] bArr, int i10, int i11) throws IOException {
            e1();
            this.f44771k.X(bArr, i10, i11);
            this.f44766j += i11;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void Y1(int i10, w wVar) throws IOException {
            g2(1, 3);
            l(2, i10);
            N(3, wVar);
            g2(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void c(int i10, int i11) throws IOException {
            r2(14);
            n2(i10, 5);
            k2(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void e(int i10, String str) throws IOException {
            g2(i10, 2);
            f2(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void e1() throws IOException {
            if (this.f44765i > 0) {
                q2();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void f(int i10, long j10) throws IOException {
            r2(20);
            n2(i10, 0);
            p2(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void f2(String str) throws IOException {
            int length = str.length() * 3;
            int iZ0 = CodedOutputStream.Z0(length);
            int i10 = iZ0 + length;
            int i11 = this.f44764h;
            if (i10 > i11) {
                byte[] bArr = new byte[length];
                int i12 = r4.i(str, bArr, 0, length);
                h2(i12);
                X(bArr, 0, i12);
                return;
            }
            if (i10 > i11 - this.f44765i) {
                q2();
            }
            int i13 = this.f44765i;
            try {
                int iZ02 = CodedOutputStream.Z0(str.length());
                if (iZ02 != iZ0) {
                    int iK = r4.k(str);
                    o2(iK);
                    this.f44765i = r4.i(str, this.f44763g, this.f44765i, iK);
                    this.f44766j += iK;
                    return;
                }
                int i14 = i13 + iZ02;
                this.f44765i = i14;
                int i15 = r4.i(str, this.f44763g, i14, this.f44764h - i14);
                this.f44765i = i13;
                int i16 = (i15 - i13) - iZ02;
                o2(i16);
                this.f44765i = i15;
                this.f44766j += i16;
            } catch (r4.d e10) {
                this.f44766j -= this.f44765i - i13;
                this.f44765i = i13;
                g1(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void g2(int i10, int i11) throws IOException {
            h2((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void h(int i10, int i11) throws IOException {
            r2(20);
            n2(i10, 0);
            m2(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void h2(int i10) throws IOException {
            r2(5);
            o2(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void i2(long j10) throws IOException {
            r2(10);
            p2(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void l(int i10, int i11) throws IOException {
            r2(20);
            n2(i10, 0);
            o2(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void n(int i10, long j10) throws IOException {
            r2(18);
            n2(i10, 1);
            l2(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void p(int i10, boolean z10) throws IOException {
            r2(11);
            n2(i10, 0);
            j2(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void u1(int i10, byte[] bArr) throws IOException {
            v1(i10, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void v1(int i10, byte[] bArr, int i11, int i12) throws IOException {
            g2(i10, 2);
            x1(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void x1(byte[] bArr, int i10, int i11) throws IOException {
            h2(i11);
            V(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void y1(int i10, ByteBuffer byteBuffer) throws IOException {
            g2(i10, 2);
            h2(byteBuffer.capacity());
            T1(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void z1(w wVar) throws IOException {
            h2(wVar.size());
            wVar.B0(this);
        }
    }

    private static final class e extends c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final ByteBuffer f44772k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f44773l;

        e(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
            this.f44772k = byteBuffer;
            this.f44773l = byteBuffer.position();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream.c, androidx.datastore.preferences.protobuf.CodedOutputStream
        public void e1() {
            this.f44772k.position(this.f44773l + f1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class f extends b {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final OutputStream f44774k;

        f(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f44774k = outputStream;
        }

        private void q2() throws IOException {
            this.f44774k.write(this.f44763g, 0, this.f44765i);
            this.f44765i = 0;
        }

        private void r2(int i10) throws IOException {
            if (this.f44764h - this.f44765i < i10) {
                q2();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void C1(int i10) throws IOException {
            r2(4);
            k2(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void D1(long j10) throws IOException {
            r2(8);
            l2(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void J1(int i10) throws IOException {
            if (i10 >= 0) {
                h2(i10);
            } else {
                i2(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void L1(int i10, i2 i2Var) throws IOException {
            g2(i10, 2);
            N1(i2Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void M1(int i10, i2 i2Var, n3 n3Var) throws IOException {
            g2(i10, 2);
            O1(i2Var, n3Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void N(int i10, w wVar) throws IOException {
            g2(i10, 2);
            z1(wVar);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void N1(i2 i2Var) throws IOException {
            h2(i2Var.F1());
            i2Var.q2(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void O1(i2 i2Var, n3 n3Var) throws IOException {
            h2(((androidx.datastore.preferences.protobuf.a) i2Var).Y(n3Var));
            n3Var.f(i2Var, this.f44759a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void P1(int i10, i2 i2Var) throws IOException {
            g2(1, 3);
            l(2, i10);
            L1(3, i2Var);
            g2(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void T(byte b10) throws IOException {
            if (this.f44765i == this.f44764h) {
                q2();
            }
            j2(b10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void T1(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                V(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            U(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void U(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i10 = this.f44764h;
            int i11 = this.f44765i;
            if (i10 - i11 >= iRemaining) {
                byteBuffer.get(this.f44763g, i11, iRemaining);
                this.f44765i += iRemaining;
                this.f44766j += iRemaining;
                return;
            }
            int i12 = i10 - i11;
            byteBuffer.get(this.f44763g, i11, i12);
            int i13 = iRemaining - i12;
            this.f44765i = this.f44764h;
            this.f44766j += i12;
            q2();
            while (true) {
                int i14 = this.f44764h;
                if (i13 <= i14) {
                    byteBuffer.get(this.f44763g, 0, i13);
                    this.f44765i = i13;
                    this.f44766j += i13;
                    return;
                } else {
                    byteBuffer.get(this.f44763g, 0, i14);
                    this.f44774k.write(this.f44763g, 0, this.f44764h);
                    int i15 = this.f44764h;
                    i13 -= i15;
                    this.f44766j += i15;
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void V(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f44764h;
            int i13 = this.f44765i;
            if (i12 - i13 >= i11) {
                System.arraycopy(bArr, i10, this.f44763g, i13, i11);
                this.f44765i += i11;
                this.f44766j += i11;
                return;
            }
            int i14 = i12 - i13;
            System.arraycopy(bArr, i10, this.f44763g, i13, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f44765i = this.f44764h;
            this.f44766j += i14;
            q2();
            if (i16 <= this.f44764h) {
                System.arraycopy(bArr, i15, this.f44763g, 0, i16);
                this.f44765i = i16;
            } else {
                this.f44774k.write(bArr, i15, i16);
            }
            this.f44766j += i16;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void W(ByteBuffer byteBuffer) throws IOException {
            U(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void X(byte[] bArr, int i10, int i11) throws IOException {
            V(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void Y1(int i10, w wVar) throws IOException {
            g2(1, 3);
            l(2, i10);
            N(3, wVar);
            g2(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void c(int i10, int i11) throws IOException {
            r2(14);
            n2(i10, 5);
            k2(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void e(int i10, String str) throws IOException {
            g2(i10, 2);
            f2(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void e1() throws IOException {
            if (this.f44765i > 0) {
                q2();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void f(int i10, long j10) throws IOException {
            r2(20);
            n2(i10, 0);
            p2(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void f2(String str) throws IOException {
            int iK;
            try {
                int length = str.length() * 3;
                int iZ0 = CodedOutputStream.Z0(length);
                int i10 = iZ0 + length;
                int i11 = this.f44764h;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int i12 = r4.i(str, bArr, 0, length);
                    h2(i12);
                    V(bArr, 0, i12);
                    return;
                }
                if (i10 > i11 - this.f44765i) {
                    q2();
                }
                int iZ02 = CodedOutputStream.Z0(str.length());
                int i13 = this.f44765i;
                try {
                    if (iZ02 == iZ0) {
                        int i14 = i13 + iZ02;
                        this.f44765i = i14;
                        int i15 = r4.i(str, this.f44763g, i14, this.f44764h - i14);
                        this.f44765i = i13;
                        iK = (i15 - i13) - iZ02;
                        o2(iK);
                        this.f44765i = i15;
                    } else {
                        iK = r4.k(str);
                        o2(iK);
                        this.f44765i = r4.i(str, this.f44763g, this.f44765i, iK);
                    }
                    this.f44766j += iK;
                } catch (r4.d e10) {
                    this.f44766j -= this.f44765i - i13;
                    this.f44765i = i13;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(e11);
                }
            } catch (r4.d e12) {
                g1(str, e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void g2(int i10, int i11) throws IOException {
            h2((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void h(int i10, int i11) throws IOException {
            r2(20);
            n2(i10, 0);
            m2(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void h2(int i10) throws IOException {
            r2(5);
            o2(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void i2(long j10) throws IOException {
            r2(10);
            p2(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void l(int i10, int i11) throws IOException {
            r2(20);
            n2(i10, 0);
            o2(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void n(int i10, long j10) throws IOException {
            r2(18);
            n2(i10, 1);
            l2(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void p(int i10, boolean z10) throws IOException {
            r2(11);
            n2(i10, 0);
            j2(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void u1(int i10, byte[] bArr) throws IOException {
            v1(i10, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void v1(int i10, byte[] bArr, int i11, int i12) throws IOException {
            g2(i10, 2);
            x1(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void x1(byte[] bArr, int i10, int i11) throws IOException {
            h2(i11);
            V(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void y1(int i10, ByteBuffer byteBuffer) throws IOException {
            g2(i10, 2);
            h2(byteBuffer.capacity());
            T1(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void z1(w wVar) throws IOException {
            h2(wVar.size());
            wVar.B0(this);
        }
    }

    private static final class g extends CodedOutputStream {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ByteBuffer f44775g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ByteBuffer f44776h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f44777i;

        g(ByteBuffer byteBuffer) {
            super();
            this.f44775g = byteBuffer;
            this.f44776h = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            this.f44777i = byteBuffer.position();
        }

        private void j2(String str) throws IOException {
            try {
                r4.j(str, this.f44776h);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void C1(int i10) throws IOException {
            try {
                this.f44776h.putInt(i10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void D1(long j10) throws IOException {
            try {
                this.f44776h.putLong(j10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void J1(int i10) throws IOException {
            if (i10 >= 0) {
                h2(i10);
            } else {
                i2(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void L1(int i10, i2 i2Var) throws IOException {
            g2(i10, 2);
            N1(i2Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void M1(int i10, i2 i2Var, n3 n3Var) throws IOException {
            g2(i10, 2);
            O1(i2Var, n3Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void N(int i10, w wVar) throws IOException {
            g2(i10, 2);
            z1(wVar);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void N1(i2 i2Var) throws IOException {
            h2(i2Var.F1());
            i2Var.q2(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void O1(i2 i2Var, n3 n3Var) throws IOException {
            h2(((androidx.datastore.preferences.protobuf.a) i2Var).Y(n3Var));
            n3Var.f(i2Var, this.f44759a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void P1(int i10, i2 i2Var) throws IOException {
            g2(1, 3);
            l(2, i10);
            L1(3, i2Var);
            g2(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void T(byte b10) throws IOException {
            try {
                this.f44776h.put(b10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void T1(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                V(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            U(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void U(ByteBuffer byteBuffer) throws IOException {
            try {
                this.f44776h.put(byteBuffer);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void V(byte[] bArr, int i10, int i11) throws IOException {
            try {
                this.f44776h.put(bArr, i10, i11);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(e10);
            } catch (BufferOverflowException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void W(ByteBuffer byteBuffer) throws IOException {
            U(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void X(byte[] bArr, int i10, int i11) throws IOException {
            V(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void Y1(int i10, w wVar) throws IOException {
            g2(1, 3);
            l(2, i10);
            N(3, wVar);
            g2(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void c(int i10, int i11) throws IOException {
            g2(i10, 5);
            C1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void e(int i10, String str) throws IOException {
            g2(i10, 2);
            f2(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void e1() {
            this.f44775g.position(this.f44776h.position());
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void f(int i10, long j10) throws IOException {
            g2(i10, 0);
            i2(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public int f1() {
            return this.f44776h.position() - this.f44777i;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void f2(String str) throws IOException {
            int iPosition = this.f44776h.position();
            try {
                int iZ0 = CodedOutputStream.Z0(str.length() * 3);
                int iZ02 = CodedOutputStream.Z0(str.length());
                if (iZ02 != iZ0) {
                    h2(r4.k(str));
                    j2(str);
                    return;
                }
                int iPosition2 = this.f44776h.position() + iZ02;
                this.f44776h.position(iPosition2);
                j2(str);
                int iPosition3 = this.f44776h.position();
                this.f44776h.position(iPosition);
                h2(iPosition3 - iPosition2);
                this.f44776h.position(iPosition3);
            } catch (r4.d e10) {
                this.f44776h.position(iPosition);
                g1(str, e10);
            } catch (IllegalArgumentException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void g2(int i10, int i11) throws IOException {
            h2((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void h(int i10, int i11) throws IOException {
            g2(i10, 0);
            J1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void h2(int i10) throws IOException {
            while ((i10 & androidx.work.z0.f65976n) != 0) {
                try {
                    this.f44776h.put((byte) ((i10 & 127) | 128));
                    i10 >>>= 7;
                } catch (BufferOverflowException e10) {
                    throw new OutOfSpaceException(e10);
                }
            }
            this.f44776h.put((byte) i10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void i2(long j10) throws IOException {
            while (((-128) & j10) != 0) {
                try {
                    this.f44776h.put((byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                } catch (BufferOverflowException e10) {
                    throw new OutOfSpaceException(e10);
                }
            }
            this.f44776h.put((byte) j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void l(int i10, int i11) throws IOException {
            g2(i10, 0);
            h2(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void n(int i10, long j10) throws IOException {
            g2(i10, 1);
            D1(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void p(int i10, boolean z10) throws IOException {
            g2(i10, 0);
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public int r1() {
            return this.f44776h.remaining();
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void u1(int i10, byte[] bArr) throws IOException {
            v1(i10, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void v1(int i10, byte[] bArr, int i11, int i12) throws IOException {
            g2(i10, 2);
            x1(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void x1(byte[] bArr, int i10, int i11) throws IOException {
            h2(i11);
            V(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void y1(int i10, ByteBuffer byteBuffer) throws IOException {
            g2(i10, 2);
            h2(byteBuffer.capacity());
            T1(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void z1(w wVar) throws IOException {
            h2(wVar.size());
            wVar.B0(this);
        }
    }

    private static final class h extends CodedOutputStream {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ByteBuffer f44778g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ByteBuffer f44779h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f44780i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f44781j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final long f44782k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final long f44783l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f44784m;

        h(ByteBuffer byteBuffer) {
            super();
            this.f44778g = byteBuffer;
            this.f44779h = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jI = q4.i(byteBuffer);
            this.f44780i = jI;
            long jPosition = ((long) byteBuffer.position()) + jI;
            this.f44781j = jPosition;
            long jLimit = jI + ((long) byteBuffer.limit());
            this.f44782k = jLimit;
            this.f44783l = jLimit - 10;
            this.f44784m = jPosition;
        }

        private int j2(long j10) {
            return (int) (j10 - this.f44780i);
        }

        static boolean k2() {
            return q4.T();
        }

        private void l2(long j10) {
            this.f44779h.position((int) (j10 - this.f44780i));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void C1(int i10) throws IOException {
            this.f44779h.putInt((int) (this.f44784m - this.f44780i), i10);
            this.f44784m += 4;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void D1(long j10) throws IOException {
            this.f44779h.putLong((int) (this.f44784m - this.f44780i), j10);
            this.f44784m += 8;
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void J1(int i10) throws IOException {
            if (i10 >= 0) {
                h2(i10);
            } else {
                i2(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void L1(int i10, i2 i2Var) throws IOException {
            g2(i10, 2);
            N1(i2Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void M1(int i10, i2 i2Var, n3 n3Var) throws IOException {
            g2(i10, 2);
            O1(i2Var, n3Var);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void N(int i10, w wVar) throws IOException {
            g2(i10, 2);
            z1(wVar);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void N1(i2 i2Var) throws IOException {
            h2(i2Var.F1());
            i2Var.q2(this);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        void O1(i2 i2Var, n3 n3Var) throws IOException {
            h2(((androidx.datastore.preferences.protobuf.a) i2Var).Y(n3Var));
            n3Var.f(i2Var, this.f44759a);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void P1(int i10, i2 i2Var) throws IOException {
            g2(1, 3);
            l(2, i10);
            L1(3, i2Var);
            g2(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void T(byte b10) throws IOException {
            long j10 = this.f44784m;
            if (j10 >= this.f44782k) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f44784m), Long.valueOf(this.f44782k), 1));
            }
            this.f44784m = 1 + j10;
            q4.b0(j10, b10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void T1(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                V(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            U(byteBufferDuplicate);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void U(ByteBuffer byteBuffer) throws IOException {
            try {
                int iRemaining = byteBuffer.remaining();
                l2(this.f44784m);
                this.f44779h.put(byteBuffer);
                this.f44784m += (long) iRemaining;
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void V(byte[] bArr, int i10, int i11) throws IOException {
            if (bArr != null && i10 >= 0 && i11 >= 0 && bArr.length - i11 >= i10) {
                long j10 = i11;
                long j11 = this.f44782k - j10;
                long j12 = this.f44784m;
                if (j11 >= j12) {
                    q4.o(bArr, i10, j12, j10);
                    this.f44784m += j10;
                    return;
                }
            }
            if (bArr != null) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f44784m), Long.valueOf(this.f44782k), Integer.valueOf(i11)));
            }
            throw new NullPointerException("value");
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void W(ByteBuffer byteBuffer) throws IOException {
            U(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream, androidx.datastore.preferences.protobuf.v
        public void X(byte[] bArr, int i10, int i11) throws IOException {
            V(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void Y1(int i10, w wVar) throws IOException {
            g2(1, 3);
            l(2, i10);
            N(3, wVar);
            g2(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void c(int i10, int i11) throws IOException {
            g2(i10, 5);
            C1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void e(int i10, String str) throws IOException {
            g2(i10, 2);
            f2(str);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void e1() {
            this.f44778g.position((int) (this.f44784m - this.f44780i));
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void f(int i10, long j10) throws IOException {
            g2(i10, 0);
            i2(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public int f1() {
            return (int) (this.f44784m - this.f44781j);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void f2(String str) throws IOException {
            long j10 = this.f44784m;
            try {
                int iZ0 = CodedOutputStream.Z0(str.length() * 3);
                int iZ02 = CodedOutputStream.Z0(str.length());
                if (iZ02 != iZ0) {
                    int iK = r4.k(str);
                    h2(iK);
                    l2(this.f44784m);
                    r4.j(str, this.f44779h);
                    this.f44784m += (long) iK;
                    return;
                }
                int i10 = ((int) (this.f44784m - this.f44780i)) + iZ02;
                this.f44779h.position(i10);
                r4.j(str, this.f44779h);
                int iPosition = this.f44779h.position() - i10;
                h2(iPosition);
                this.f44784m += (long) iPosition;
            } catch (r4.d e10) {
                this.f44784m = j10;
                l2(j10);
                g1(str, e10);
            } catch (IllegalArgumentException e11) {
                throw new OutOfSpaceException(e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException(e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void g2(int i10, int i11) throws IOException {
            h2((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void h(int i10, int i11) throws IOException {
            g2(i10, 0);
            J1(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void h2(int i10) throws IOException {
            if (this.f44784m <= this.f44783l) {
                while ((i10 & androidx.work.z0.f65976n) != 0) {
                    long j10 = this.f44784m;
                    this.f44784m = j10 + 1;
                    q4.b0(j10, (byte) ((i10 & 127) | 128));
                    i10 >>>= 7;
                }
                long j11 = this.f44784m;
                this.f44784m = 1 + j11;
                q4.b0(j11, (byte) i10);
                return;
            }
            while (true) {
                long j12 = this.f44784m;
                if (j12 >= this.f44782k) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f44784m), Long.valueOf(this.f44782k), 1));
                }
                if ((i10 & androidx.work.z0.f65976n) == 0) {
                    this.f44784m = 1 + j12;
                    q4.b0(j12, (byte) i10);
                    return;
                } else {
                    this.f44784m = j12 + 1;
                    q4.b0(j12, (byte) ((i10 & 127) | 128));
                    i10 >>>= 7;
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void i2(long j10) throws IOException {
            if (this.f44784m <= this.f44783l) {
                while ((j10 & (-128)) != 0) {
                    long j11 = this.f44784m;
                    this.f44784m = j11 + 1;
                    q4.b0(j11, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                long j12 = this.f44784m;
                this.f44784m = 1 + j12;
                q4.b0(j12, (byte) j10);
                return;
            }
            while (true) {
                long j13 = this.f44784m;
                if (j13 >= this.f44782k) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f44784m), Long.valueOf(this.f44782k), 1));
                }
                if ((j10 & (-128)) == 0) {
                    this.f44784m = 1 + j13;
                    q4.b0(j13, (byte) j10);
                    return;
                } else {
                    this.f44784m = j13 + 1;
                    q4.b0(j13, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
            }
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void l(int i10, int i11) throws IOException {
            g2(i10, 0);
            h2(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void n(int i10, long j10) throws IOException {
            g2(i10, 1);
            D1(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void p(int i10, boolean z10) throws IOException {
            g2(i10, 0);
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public int r1() {
            return (int) (this.f44782k - this.f44784m);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void u1(int i10, byte[] bArr) throws IOException {
            v1(i10, bArr, 0, bArr.length);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void v1(int i10, byte[] bArr, int i11, int i12) throws IOException {
            g2(i10, 2);
            x1(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void x1(byte[] bArr, int i10, int i11) throws IOException {
            h2(i11);
            V(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void y1(int i10, ByteBuffer byteBuffer) throws IOException {
            g2(i10, 2);
            h2(byteBuffer.capacity());
            T1(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.CodedOutputStream
        public void z1(w wVar) throws IOException {
            h2(wVar.size());
            wVar.B0(this);
        }
    }

    private CodedOutputStream() {
    }

    public static int A0(int i10, t1 t1Var) {
        return B0(3, t1Var) + Y0(2, i10) + (X0(1) * 2);
    }

    public static int B0(int i10, t1 t1Var) {
        return C0(t1Var) + X0(i10);
    }

    public static int C0(t1 t1Var) {
        int iF = t1Var.f();
        return Z0(iF) + iF;
    }

    static int D0(int i10) {
        return Z0(i10) + i10;
    }

    public static int E0(int i10, i2 i2Var) {
        return F0(3, i2Var) + Y0(2, i10) + (X0(1) * 2);
    }

    public static int F0(int i10, i2 i2Var) {
        return H0(i2Var) + X0(i10);
    }

    static int G0(int i10, i2 i2Var, n3 n3Var) {
        return X0(i10) + I0(i2Var, n3Var);
    }

    public static int H0(i2 i2Var) {
        int iF1 = i2Var.F1();
        return Z0(iF1) + iF1;
    }

    static int I0(i2 i2Var, n3 n3Var) {
        int iY = ((androidx.datastore.preferences.protobuf.a) i2Var).Y(n3Var);
        return Z0(iY) + iY;
    }

    static int J0(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    public static int K0(int i10, w wVar) {
        return g0(3, wVar) + Y0(2, i10) + (X0(1) * 2);
    }

    @Deprecated
    public static int L0(int i10) {
        return Z0(i10);
    }

    @Deprecated
    public static int M0(long j10) {
        return b1(j10);
    }

    public static int N0(int i10, int i11) {
        return X0(i10) + 4;
    }

    public static int O0(int i10) {
        return 4;
    }

    public static int P0(int i10, long j10) {
        return X0(i10) + 8;
    }

    public static int Q0(long j10) {
        return 8;
    }

    public static int R0(int i10, int i11) {
        return S0(i11) + X0(i10);
    }

    public static int S0(int i10) {
        return Z0(c1(i10));
    }

    public static int T0(int i10, long j10) {
        return U0(j10) + X0(i10);
    }

    public static int U0(long j10) {
        return b1(d1(j10));
    }

    public static int V0(int i10, String str) {
        return W0(str) + X0(i10);
    }

    public static int W0(String str) {
        int length;
        try {
            length = r4.k(str);
        } catch (r4.d unused) {
            length = str.getBytes(p1.f45010a).length;
        }
        return Z0(length) + length;
    }

    public static int X0(int i10) {
        return Z0(i10 << 3);
    }

    public static int Y0(int i10, int i11) {
        return Z0(i11) + X0(i10);
    }

    public static int Z0(int i10) {
        if ((i10 & androidx.work.z0.f65976n) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int a0(int i10, boolean z10) {
        return X0(i10) + 1;
    }

    public static int a1(int i10, long j10) {
        return b1(j10) + X0(i10);
    }

    public static int b0(boolean z10) {
        return 1;
    }

    public static int b1(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }

    public static int c0(int i10, byte[] bArr) {
        return d0(bArr) + X0(i10);
    }

    public static int c1(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    public static int d0(byte[] bArr) {
        int length = bArr.length;
        return Z0(length) + length;
    }

    public static long d1(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    public static int e0(int i10, ByteBuffer byteBuffer) {
        return f0(byteBuffer) + X0(i10);
    }

    public static int f0(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity();
        return Z0(iCapacity) + iCapacity;
    }

    public static int g0(int i10, w wVar) {
        return h0(wVar) + X0(i10);
    }

    public static int h0(w wVar) {
        int size = wVar.size();
        return Z0(size) + size;
    }

    public static int i0(int i10, double d10) {
        return X0(i10) + 8;
    }

    static CodedOutputStream i1(v vVar, int i10) {
        if (i10 >= 0) {
            return new d(vVar, i10);
        }
        throw new IllegalArgumentException("bufferSize must be positive");
    }

    public static int j0(double d10) {
        return 8;
    }

    public static CodedOutputStream j1(OutputStream outputStream) {
        return new f(outputStream, 4096);
    }

    public static int k0(int i10, int i11) {
        return x0(i11) + X0(i10);
    }

    public static CodedOutputStream k1(OutputStream outputStream, int i10) {
        return new f(outputStream, i10);
    }

    public static int l0(int i10) {
        return x0(i10);
    }

    public static CodedOutputStream l1(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new e(byteBuffer);
        }
        if (!byteBuffer.isDirect() || byteBuffer.isReadOnly()) {
            throw new IllegalArgumentException("ByteBuffer is read-only");
        }
        return q4.T() ? new h(byteBuffer) : new g(byteBuffer);
    }

    public static int m0(int i10, int i11) {
        return X0(i10) + 4;
    }

    @Deprecated
    public static CodedOutputStream m1(ByteBuffer byteBuffer, int i10) {
        return l1(byteBuffer);
    }

    public static int n0(int i10) {
        return 4;
    }

    public static CodedOutputStream n1(byte[] bArr) {
        return new c(bArr, 0, bArr.length);
    }

    public static int o0(int i10, long j10) {
        return X0(i10) + 8;
    }

    public static CodedOutputStream o1(byte[] bArr, int i10, int i11) {
        return new c(bArr, i10, i11);
    }

    public static int p0(long j10) {
        return 8;
    }

    static CodedOutputStream p1(ByteBuffer byteBuffer) {
        return new g(byteBuffer);
    }

    public static int q0(int i10, float f10) {
        return X0(i10) + 4;
    }

    static CodedOutputStream q1(ByteBuffer byteBuffer) {
        return new h(byteBuffer);
    }

    public static int r0(float f10) {
        return 4;
    }

    @Deprecated
    public static int s0(int i10, i2 i2Var) {
        return i2Var.F1() + (X0(i10) * 2);
    }

    @Deprecated
    static int t0(int i10, i2 i2Var, n3 n3Var) {
        return (X0(i10) * 2) + ((androidx.datastore.preferences.protobuf.a) i2Var).Y(n3Var);
    }

    @Deprecated
    public static int u0(i2 i2Var) {
        return i2Var.F1();
    }

    @Deprecated
    static int v0(i2 i2Var, n3 n3Var) {
        return ((androidx.datastore.preferences.protobuf.a) i2Var).Y(n3Var);
    }

    public static int w0(int i10, int i11) {
        return x0(i11) + X0(i10);
    }

    public static int x0(int i10) {
        if (i10 >= 0) {
            return Z0(i10);
        }
        return 10;
    }

    public static int y0(int i10, long j10) {
        return b1(j10) + X0(i10);
    }

    public static int z0(long j10) {
        return b1(j10);
    }

    public final void A1(double d10) throws IOException {
        D1(Double.doubleToRawLongBits(d10));
    }

    public final void B(int i10, double d10) throws IOException {
        n(i10, Double.doubleToRawLongBits(d10));
    }

    public final void B1(int i10) throws IOException {
        J1(i10);
    }

    public abstract void C1(int i10) throws IOException;

    public abstract void D1(long j10) throws IOException;

    public final void E1(float f10) throws IOException {
        C1(Float.floatToRawIntBits(f10));
    }

    public final void F(int i10, long j10) throws IOException {
        f(i10, j10);
    }

    @Deprecated
    public final void F1(int i10, i2 i2Var) throws IOException {
        g2(i10, 3);
        i2Var.q2(this);
        g2(i10, 4);
    }

    @Deprecated
    final void G1(int i10, i2 i2Var, n3 n3Var) throws IOException {
        g2(i10, 3);
        I1(i2Var, n3Var);
        g2(i10, 4);
    }

    @Deprecated
    public final void H1(i2 i2Var) throws IOException {
        i2Var.q2(this);
    }

    @Deprecated
    final void I1(i2 i2Var, n3 n3Var) throws IOException {
        n3Var.f(i2Var, this.f44759a);
    }

    public final void J(int i10, float f10) throws IOException {
        c(i10, Float.floatToRawIntBits(f10));
    }

    public abstract void J1(int i10) throws IOException;

    public final void K(int i10, int i11) throws IOException {
        h(i10, i11);
    }

    public final void K1(long j10) throws IOException {
        i2(j10);
    }

    public abstract void L1(int i10, i2 i2Var) throws IOException;

    public final void M(int i10, int i11) throws IOException {
        l(i10, c1(i11));
    }

    abstract void M1(int i10, i2 i2Var, n3 n3Var) throws IOException;

    public abstract void N(int i10, w wVar) throws IOException;

    public abstract void N1(i2 i2Var) throws IOException;

    abstract void O1(i2 i2Var, n3 n3Var) throws IOException;

    public abstract void P1(int i10, i2 i2Var) throws IOException;

    public final void Q1(byte b10) throws IOException {
        T(b10);
    }

    public final void R1(int i10) throws IOException {
        T((byte) i10);
    }

    public final void S1(w wVar) throws IOException {
        wVar.B0(this);
    }

    @Override // androidx.datastore.preferences.protobuf.v
    public abstract void T(byte b10) throws IOException;

    public abstract void T1(ByteBuffer byteBuffer) throws IOException;

    @Override // androidx.datastore.preferences.protobuf.v
    public abstract void U(ByteBuffer byteBuffer) throws IOException;

    public final void U1(byte[] bArr) throws IOException {
        V(bArr, 0, bArr.length);
    }

    @Override // androidx.datastore.preferences.protobuf.v
    public abstract void V(byte[] bArr, int i10, int i11) throws IOException;

    public final void V1(byte[] bArr, int i10, int i11) throws IOException {
        V(bArr, i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.v
    public abstract void W(ByteBuffer byteBuffer) throws IOException;

    @Deprecated
    public final void W1(int i10) throws IOException {
        C1(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.v
    public abstract void X(byte[] bArr, int i10, int i11) throws IOException;

    @Deprecated
    public final void X1(long j10) throws IOException {
        D1(j10);
    }

    public abstract void Y1(int i10, w wVar) throws IOException;

    public final void Z() {
        if (r1() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    @Deprecated
    public final void Z1(int i10) throws IOException {
        h2(i10);
    }

    @Deprecated
    public final void a2(long j10) throws IOException {
        i2(j10);
    }

    public final void b2(int i10) throws IOException {
        C1(i10);
    }

    public abstract void c(int i10, int i11) throws IOException;

    public final void c2(long j10) throws IOException {
        D1(j10);
    }

    public final void d2(int i10) throws IOException {
        h2(c1(i10));
    }

    public abstract void e(int i10, String str) throws IOException;

    public abstract void e1() throws IOException;

    public final void e2(long j10) throws IOException {
        i2(d1(j10));
    }

    public abstract void f(int i10, long j10) throws IOException;

    public abstract int f1();

    public abstract void f2(String str) throws IOException;

    final void g1(String str, r4.d dVar) throws IOException {
        f44755c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(p1.f45010a);
        try {
            h2(bytes.length);
            X(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new OutOfSpaceException(e11);
        }
    }

    public abstract void g2(int i10, int i11) throws IOException;

    public abstract void h(int i10, int i11) throws IOException;

    boolean h1() {
        return this.f44760b;
    }

    public abstract void h2(int i10) throws IOException;

    public abstract void i2(long j10) throws IOException;

    public final void k(int i10, long j10) throws IOException {
        f(i10, d1(j10));
    }

    public abstract void l(int i10, int i11) throws IOException;

    public abstract void n(int i10, long j10) throws IOException;

    public abstract void p(int i10, boolean z10) throws IOException;

    public final void q(int i10, int i11) throws IOException {
        c(i10, i11);
    }

    public abstract int r1();

    public void s1() {
        this.f44760b = true;
    }

    public final void t1(boolean z10) throws IOException {
        T(z10 ? (byte) 1 : (byte) 0);
    }

    public abstract void u1(int i10, byte[] bArr) throws IOException;

    public abstract void v1(int i10, byte[] bArr, int i11, int i12) throws IOException;

    public final void w1(byte[] bArr) throws IOException {
        x1(bArr, 0, bArr.length);
    }

    abstract void x1(byte[] bArr, int i10, int i11) throws IOException;

    public final void y(int i10, long j10) throws IOException {
        n(i10, j10);
    }

    public abstract void y1(int i10, ByteBuffer byteBuffer) throws IOException;

    public abstract void z1(w wVar) throws IOException;
}