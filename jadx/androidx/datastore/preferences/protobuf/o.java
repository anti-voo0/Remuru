package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.b2;
import androidx.datastore.preferences.protobuf.p1;
import androidx.datastore.preferences.protobuf.r4;
import androidx.datastore.preferences.protobuf.u4;
import androidx.datastore.preferences.protobuf.w4;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: compiled from: BinaryWriter.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class o extends v implements w4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f44953e = 4096;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f44954f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f44955g = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f44956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f44957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayDeque<androidx.datastore.preferences.protobuf.d> f44958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f44959d;

    /* JADX INFO: compiled from: BinaryWriter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44960a;

        static {
            int[] iArr = new int[u4.b.values().length];
            f44960a = iArr;
            try {
                iArr[u4.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44960a[u4.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44960a[u4.b.FIXED64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44960a[u4.b.INT32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44960a[u4.b.INT64.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44960a[u4.b.SFIXED32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44960a[u4.b.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f44960a[u4.b.SINT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f44960a[u4.b.SINT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f44960a[u4.b.STRING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f44960a[u4.b.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f44960a[u4.b.UINT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f44960a[u4.b.FLOAT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f44960a[u4.b.DOUBLE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f44960a[u4.b.MESSAGE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f44960a[u4.b.BYTES.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f44960a[u4.b.ENUM.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: compiled from: BinaryWriter.java */
    private static final class b extends o {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ByteBuffer f44961h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f44962i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f44963j;

        b(t tVar, int i10) {
            super(tVar, i10, null);
            Z0();
        }

        private int Y0() {
            return this.f44962i - this.f44963j;
        }

        private void Z0() {
            b1(f0());
        }

        private void a1(int i10) {
            b1(g0(i10));
        }

        private void b1(androidx.datastore.preferences.protobuf.d dVar) {
            if (!dVar.d()) {
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            }
            ByteBuffer byteBufferF = dVar.f();
            if (!byteBufferF.isDirect()) {
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            b0();
            this.f44958c.addFirst(dVar);
            this.f44961h = byteBufferF;
            byteBufferF.limit(byteBufferF.capacity());
            this.f44961h.position(0);
            this.f44961h.order(ByteOrder.LITTLE_ENDIAN);
            int iLimit = this.f44961h.limit() - 1;
            this.f44962i = iLimit;
            this.f44963j = iLimit;
        }

        private int c1() {
            return this.f44963j + 1;
        }

        private void d1(int i10) {
            ByteBuffer byteBuffer = this.f44961h;
            int i11 = this.f44963j;
            this.f44963j = i11 - 1;
            byteBuffer.put(i11, (byte) (i10 >>> 28));
            int i12 = this.f44963j;
            this.f44963j = i12 - 4;
            this.f44961h.putInt(i12 - 3, (i10 & 127) | 128 | ((((i10 >>> 21) & 127) | 128) << 24) | ((((i10 >>> 14) & 127) | 128) << 16) | ((((i10 >>> 7) & 127) | 128) << 8));
        }

        private void e1(int i10) {
            int i11 = this.f44963j;
            this.f44963j = i11 - 4;
            this.f44961h.putInt(i11 - 3, (i10 & 127) | 128 | ((266338304 & i10) << 3) | (((2080768 & i10) | 2097152) << 2) | (((i10 & 16256) | 16384) << 1));
        }

        private void f1(int i10) {
            ByteBuffer byteBuffer = this.f44961h;
            int i11 = this.f44963j;
            this.f44963j = i11 - 1;
            byteBuffer.put(i11, (byte) i10);
        }

        private void g1(int i10) {
            int i11 = this.f44963j - 3;
            this.f44963j = i11;
            this.f44961h.putInt(i11, (((i10 & 127) | 128) << 8) | ((2080768 & i10) << 10) | (((i10 & 16256) | 16384) << 9));
        }

        private void h1(int i10) {
            int i11 = this.f44963j;
            this.f44963j = i11 - 2;
            this.f44961h.putShort(i11 - 1, (short) ((i10 & 127) | 128 | ((i10 & 16256) << 1)));
        }

        private void i1(long j10) {
            int i10 = this.f44963j;
            this.f44963j = i10 - 8;
            this.f44961h.putLong(i10 - 7, (j10 & 127) | 128 | ((71494644084506624L & j10) << 7) | (((558551906910208L & j10) | 562949953421312L) << 6) | (((4363686772736L & j10) | 4398046511104L) << 5) | (((34091302912L & j10) | 34359738368L) << 4) | (((266338304 & j10) | 268435456) << 3) | (((2080768 & j10) | 2097152) << 2) | (((16256 & j10) | 16384) << 1));
        }

        private void j1(long j10) {
            int i10 = this.f44963j;
            this.f44963j = i10 - 8;
            this.f44961h.putLong(i10 - 7, (j10 & 127) | 128 | (((71494644084506624L & j10) | 72057594037927936L) << 7) | (((558551906910208L & j10) | 562949953421312L) << 6) | (((4363686772736L & j10) | 4398046511104L) << 5) | (((34091302912L & j10) | 34359738368L) << 4) | (((266338304 & j10) | 268435456) << 3) | (((2080768 & j10) | 2097152) << 2) | (((16256 & j10) | 16384) << 1));
        }

        private void k1(long j10) {
            int i10 = this.f44963j;
            this.f44963j = i10 - 5;
            this.f44961h.putLong(i10 - 7, (((j10 & 127) | 128) << 24) | ((34091302912L & j10) << 28) | (((266338304 & j10) | 268435456) << 27) | (((2080768 & j10) | 2097152) << 26) | (((16256 & j10) | 16384) << 25));
        }

        private void l1(long j10) {
            e1((int) j10);
        }

        private void m1(long j10) {
            ByteBuffer byteBuffer = this.f44961h;
            int i10 = this.f44963j;
            this.f44963j = i10 - 1;
            byteBuffer.put(i10, (byte) (j10 >>> 56));
            j1(j10 & 72057594037927935L);
        }

        private void n1(long j10) {
            f1((int) j10);
        }

        private void o1(long j10) {
            int i10 = this.f44963j - 7;
            this.f44963j = i10;
            this.f44961h.putLong(i10, (((j10 & 127) | 128) << 8) | ((558551906910208L & j10) << 14) | (((4363686772736L & j10) | 4398046511104L) << 13) | (((34091302912L & j10) | 34359738368L) << 12) | (((266338304 & j10) | 268435456) << 11) | (((2080768 & j10) | 2097152) << 10) | (((16256 & j10) | 16384) << 9));
        }

        private void p1(long j10) {
            int i10 = this.f44963j;
            this.f44963j = i10 - 6;
            this.f44961h.putLong(i10 - 7, (((j10 & 127) | 128) << 16) | ((4363686772736L & j10) << 21) | (((34091302912L & j10) | 34359738368L) << 20) | (((266338304 & j10) | 268435456) << 19) | (((2080768 & j10) | 2097152) << 18) | (((16256 & j10) | 16384) << 17));
        }

        private void q1(long j10) {
            ByteBuffer byteBuffer = this.f44961h;
            int i10 = this.f44963j;
            this.f44963j = i10 - 1;
            byteBuffer.put(i10, (byte) (j10 >>> 63));
            ByteBuffer byteBuffer2 = this.f44961h;
            int i11 = this.f44963j;
            this.f44963j = i11 - 1;
            byteBuffer2.put(i11, (byte) (((j10 >>> 56) & 127) | 128));
            j1(j10 & 72057594037927935L);
        }

        private void r1(long j10) {
            g1((int) j10);
        }

        private void s1(long j10) {
            h1((int) j10);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void A0(long j10) {
            int i10 = this.f44963j;
            this.f44963j = i10 - 8;
            this.f44961h.putLong(i10 - 7, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void E(int i10, Object obj) throws IOException {
            int iC0 = c0();
            g3.a().k(obj, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(i10, 2);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void F0(int i10) {
            if (i10 >= 0) {
                W0(i10);
            } else {
                X0(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void I(int i10, Object obj) throws IOException {
            R0(i10, 4);
            g3.a().k(obj, this);
            R0(i10, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void K0(int i10) {
            W0(CodedOutputStream.c1(i10));
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void M(int i10, int i11) {
            r0(10);
            K0(i11);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void N(int i10, w wVar) {
            try {
                wVar.F0(this);
                r0(10);
                W0(wVar.size());
                R0(i10, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void N0(long j10) {
            X0(CodedOutputStream.d1(j10));
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void O(int i10, Object obj, n3 n3Var) throws IOException {
            int iC0 = c0();
            n3Var.f(obj, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(i10, 2);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void Q0(String str) {
            int i10;
            int i11;
            int i12;
            char cCharAt;
            r0(str.length());
            int length = str.length() - 1;
            this.f44963j -= length;
            while (length >= 0 && (cCharAt = str.charAt(length)) < 128) {
                this.f44961h.put(this.f44963j + length, (byte) cCharAt);
                length--;
            }
            if (length == -1) {
                this.f44963j--;
                return;
            }
            this.f44963j += length;
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < 128 && (i12 = this.f44963j) >= 0) {
                    ByteBuffer byteBuffer = this.f44961h;
                    this.f44963j = i12 - 1;
                    byteBuffer.put(i12, (byte) cCharAt2);
                } else if (cCharAt2 < 2048 && (i11 = this.f44963j) > 0) {
                    ByteBuffer byteBuffer2 = this.f44961h;
                    this.f44963j = i11 - 1;
                    byteBuffer2.put(i11, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer3 = this.f44961h;
                    int i13 = this.f44963j;
                    this.f44963j = i13 - 1;
                    byteBuffer3.put(i13, (byte) ((cCharAt2 >>> 6) | 960));
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i10 = this.f44963j) > 1) {
                    ByteBuffer byteBuffer4 = this.f44961h;
                    this.f44963j = i10 - 1;
                    byteBuffer4.put(i10, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer5 = this.f44961h;
                    int i14 = this.f44963j;
                    this.f44963j = i14 - 1;
                    byteBuffer5.put(i14, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    ByteBuffer byteBuffer6 = this.f44961h;
                    int i15 = this.f44963j;
                    this.f44963j = i15 - 1;
                    byteBuffer6.put(i15, (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h));
                } else {
                    if (this.f44963j > 2) {
                        if (length != 0) {
                            char cCharAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                ByteBuffer byteBuffer7 = this.f44961h;
                                int i16 = this.f44963j;
                                this.f44963j = i16 - 1;
                                byteBuffer7.put(i16, (byte) ((codePoint & 63) | 128));
                                ByteBuffer byteBuffer8 = this.f44961h;
                                int i17 = this.f44963j;
                                this.f44963j = i17 - 1;
                                byteBuffer8.put(i17, (byte) (((codePoint >>> 6) & 63) | 128));
                                ByteBuffer byteBuffer9 = this.f44961h;
                                int i18 = this.f44963j;
                                this.f44963j = i18 - 1;
                                byteBuffer9.put(i18, (byte) (((codePoint >>> 12) & 63) | 128));
                                ByteBuffer byteBuffer10 = this.f44961h;
                                int i19 = this.f44963j;
                                this.f44963j = i19 - 1;
                                byteBuffer10.put(i19, (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A));
                            }
                        }
                        throw new r4.d(length - 1, length);
                    }
                    r0(length);
                    length++;
                }
                length--;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void R(int i10, Object obj, n3 n3Var) throws IOException {
            R0(i10, 4);
            n3Var.f(obj, this);
            R0(i10, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void R0(int i10, int i11) {
            W0((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void T(byte b10) {
            ByteBuffer byteBuffer = this.f44961h;
            int i10 = this.f44963j;
            this.f44963j = i10 - 1;
            byteBuffer.put(i10, b10);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void U(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (this.f44963j + 1 < iRemaining) {
                a1(iRemaining);
            }
            int i10 = this.f44963j - iRemaining;
            this.f44963j = i10;
            this.f44961h.position(i10 + 1);
            this.f44961h.put(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void V(byte[] bArr, int i10, int i11) {
            if (this.f44963j + 1 < i11) {
                a1(i11);
            }
            int i12 = this.f44963j - i11;
            this.f44963j = i12;
            this.f44961h.position(i12 + 1);
            this.f44961h.put(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void W(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            int i10 = this.f44963j;
            if (i10 + 1 < iRemaining) {
                this.f44959d += iRemaining;
                this.f44958c.addFirst(androidx.datastore.preferences.protobuf.d.j(byteBuffer));
                Z0();
            } else {
                int i11 = i10 - iRemaining;
                this.f44963j = i11;
                this.f44961h.position(i11 + 1);
                this.f44961h.put(byteBuffer);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void W0(int i10) {
            if ((i10 & androidx.work.z0.f65976n) == 0) {
                f1(i10);
                return;
            }
            if ((i10 & (-16384)) == 0) {
                h1(i10);
                return;
            }
            if (((-2097152) & i10) == 0) {
                g1(i10);
            } else if (((-268435456) & i10) == 0) {
                e1(i10);
            } else {
                d1(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void X(byte[] bArr, int i10, int i11) {
            int i12 = this.f44963j;
            if (i12 + 1 < i11) {
                this.f44959d += i11;
                this.f44958c.addFirst(androidx.datastore.preferences.protobuf.d.l(bArr, i10, i11));
                Z0();
            } else {
                int i13 = i12 - i11;
                this.f44963j = i13;
                this.f44961h.position(i13 + 1);
                this.f44961h.put(bArr, i10, i11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void X0(long j10) {
            switch (o.a0(j10)) {
                case 1:
                    f1((int) j10);
                    break;
                case 2:
                    h1((int) j10);
                    break;
                case 3:
                    g1((int) j10);
                    break;
                case 4:
                    e1((int) j10);
                    break;
                case 5:
                    k1(j10);
                    break;
                case 6:
                    p1(j10);
                    break;
                case 7:
                    o1(j10);
                    break;
                case 8:
                    i1(j10);
                    break;
                case 9:
                    m1(j10);
                    break;
                case 10:
                    q1(j10);
                    break;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void b0() {
            if (this.f44961h != null) {
                this.f44959d += Y0();
                this.f44961h.position(this.f44963j + 1);
                this.f44961h = null;
                this.f44963j = 0;
                this.f44962i = 0;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void c(int i10, int i11) {
            r0(9);
            x0(i11);
            R0(i10, 5);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        public int c0() {
            return this.f44959d + Y0();
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void e(int i10, String str) {
            int iC0 = c0();
            Q0(str);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(i10, 2);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void f(int i10, long j10) {
            r0(15);
            X0(j10);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void h(int i10, int i11) {
            r0(15);
            F0(i11);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void k(int i10, long j10) {
            r0(15);
            N0(j10);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void l(int i10, int i11) {
            r0(10);
            W0(i11);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void n(int i10, long j10) {
            r0(13);
            A0(j10);
            R0(i10, 1);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void p(int i10, boolean z10) {
            r0(6);
            T(z10 ? (byte) 1 : (byte) 0);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void r(int i10) {
            R0(i10, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void r0(int i10) {
            if (this.f44963j + 1 < i10) {
                a1(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void s0(boolean z10) {
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void t(int i10) {
            R0(i10, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void x0(int i10) {
            int i11 = this.f44963j;
            this.f44963j = i11 - 4;
            this.f44961h.putInt(i11 - 3, i10);
        }
    }

    /* JADX INFO: compiled from: BinaryWriter.java */
    private static final class c extends o {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private androidx.datastore.preferences.protobuf.d f44964h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f44965i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f44966j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f44967k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f44968l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f44969m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f44970n;

        c(t tVar, int i10) {
            super(tVar, i10, null);
            Z0();
        }

        private void Z0() {
            b1(j0());
        }

        private void a1(int i10) {
            b1(k0(i10));
        }

        private void b1(androidx.datastore.preferences.protobuf.d dVar) {
            if (!dVar.c()) {
                throw new RuntimeException("Allocator returned non-heap buffer");
            }
            b0();
            this.f44958c.addFirst(dVar);
            this.f44964h = dVar;
            this.f44965i = dVar.a();
            int iB = dVar.b();
            this.f44967k = dVar.e() + iB;
            int iG = iB + dVar.g();
            this.f44966j = iG;
            this.f44968l = iG - 1;
            int i10 = this.f44967k - 1;
            this.f44969m = i10;
            this.f44970n = i10;
        }

        private void d1(int i10) {
            byte[] bArr = this.f44965i;
            int i11 = this.f44970n;
            int i12 = i11 - 1;
            this.f44970n = i12;
            bArr[i11] = (byte) (i10 >>> 28);
            int i13 = i11 - 2;
            this.f44970n = i13;
            bArr[i12] = (byte) (((i10 >>> 21) & 127) | 128);
            int i14 = i11 - 3;
            this.f44970n = i14;
            bArr[i13] = (byte) (((i10 >>> 14) & 127) | 128);
            int i15 = i11 - 4;
            this.f44970n = i15;
            bArr[i14] = (byte) (((i10 >>> 7) & 127) | 128);
            this.f44970n = i11 - 5;
            bArr[i15] = (byte) ((i10 & 127) | 128);
        }

        private void e1(int i10) {
            byte[] bArr = this.f44965i;
            int i11 = this.f44970n;
            int i12 = i11 - 1;
            this.f44970n = i12;
            bArr[i11] = (byte) (i10 >>> 21);
            int i13 = i11 - 2;
            this.f44970n = i13;
            bArr[i12] = (byte) (((i10 >>> 14) & 127) | 128);
            int i14 = i11 - 3;
            this.f44970n = i14;
            bArr[i13] = (byte) (((i10 >>> 7) & 127) | 128);
            this.f44970n = i11 - 4;
            bArr[i14] = (byte) ((i10 & 127) | 128);
        }

        private void f1(int i10) {
            byte[] bArr = this.f44965i;
            int i11 = this.f44970n;
            this.f44970n = i11 - 1;
            bArr[i11] = (byte) i10;
        }

        private void g1(int i10) {
            byte[] bArr = this.f44965i;
            int i11 = this.f44970n;
            int i12 = i11 - 1;
            this.f44970n = i12;
            bArr[i11] = (byte) (i10 >>> 14);
            int i13 = i11 - 2;
            this.f44970n = i13;
            bArr[i12] = (byte) (((i10 >>> 7) & 127) | 128);
            this.f44970n = i11 - 3;
            bArr[i13] = (byte) ((i10 & 127) | 128);
        }

        private void h1(int i10) {
            byte[] bArr = this.f44965i;
            int i11 = this.f44970n;
            int i12 = i11 - 1;
            this.f44970n = i12;
            bArr[i11] = (byte) (i10 >>> 7);
            this.f44970n = i11 - 2;
            bArr[i12] = (byte) ((i10 & 127) | 128);
        }

        private void i1(long j10) {
            byte[] bArr = this.f44965i;
            int i10 = this.f44970n;
            int i11 = i10 - 1;
            this.f44970n = i11;
            bArr[i10] = (byte) (j10 >>> 49);
            int i12 = i10 - 2;
            this.f44970n = i12;
            bArr[i11] = (byte) (((j10 >>> 42) & 127) | 128);
            int i13 = i10 - 3;
            this.f44970n = i13;
            bArr[i12] = (byte) (((j10 >>> 35) & 127) | 128);
            int i14 = i10 - 4;
            this.f44970n = i14;
            bArr[i13] = (byte) (((j10 >>> 28) & 127) | 128);
            int i15 = i10 - 5;
            this.f44970n = i15;
            bArr[i14] = (byte) (((j10 >>> 21) & 127) | 128);
            int i16 = i10 - 6;
            this.f44970n = i16;
            bArr[i15] = (byte) (((j10 >>> 14) & 127) | 128);
            int i17 = i10 - 7;
            this.f44970n = i17;
            bArr[i16] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f44970n = i10 - 8;
            bArr[i17] = (byte) ((j10 & 127) | 128);
        }

        private void j1(long j10) {
            byte[] bArr = this.f44965i;
            int i10 = this.f44970n;
            int i11 = i10 - 1;
            this.f44970n = i11;
            bArr[i10] = (byte) (j10 >>> 28);
            int i12 = i10 - 2;
            this.f44970n = i12;
            bArr[i11] = (byte) (((j10 >>> 21) & 127) | 128);
            int i13 = i10 - 3;
            this.f44970n = i13;
            bArr[i12] = (byte) (((j10 >>> 14) & 127) | 128);
            int i14 = i10 - 4;
            this.f44970n = i14;
            bArr[i13] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f44970n = i10 - 5;
            bArr[i14] = (byte) ((j10 & 127) | 128);
        }

        private void k1(long j10) {
            byte[] bArr = this.f44965i;
            int i10 = this.f44970n;
            int i11 = i10 - 1;
            this.f44970n = i11;
            bArr[i10] = (byte) (j10 >>> 21);
            int i12 = i10 - 2;
            this.f44970n = i12;
            bArr[i11] = (byte) (((j10 >>> 14) & 127) | 128);
            int i13 = i10 - 3;
            this.f44970n = i13;
            bArr[i12] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f44970n = i10 - 4;
            bArr[i13] = (byte) ((j10 & 127) | 128);
        }

        private void l1(long j10) {
            byte[] bArr = this.f44965i;
            int i10 = this.f44970n;
            int i11 = i10 - 1;
            this.f44970n = i11;
            bArr[i10] = (byte) (j10 >>> 56);
            int i12 = i10 - 2;
            this.f44970n = i12;
            bArr[i11] = (byte) (((j10 >>> 49) & 127) | 128);
            int i13 = i10 - 3;
            this.f44970n = i13;
            bArr[i12] = (byte) (((j10 >>> 42) & 127) | 128);
            int i14 = i10 - 4;
            this.f44970n = i14;
            bArr[i13] = (byte) (((j10 >>> 35) & 127) | 128);
            int i15 = i10 - 5;
            this.f44970n = i15;
            bArr[i14] = (byte) (((j10 >>> 28) & 127) | 128);
            int i16 = i10 - 6;
            this.f44970n = i16;
            bArr[i15] = (byte) (((j10 >>> 21) & 127) | 128);
            int i17 = i10 - 7;
            this.f44970n = i17;
            bArr[i16] = (byte) (((j10 >>> 14) & 127) | 128);
            int i18 = i10 - 8;
            this.f44970n = i18;
            bArr[i17] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f44970n = i10 - 9;
            bArr[i18] = (byte) ((j10 & 127) | 128);
        }

        private void m1(long j10) {
            byte[] bArr = this.f44965i;
            int i10 = this.f44970n;
            this.f44970n = i10 - 1;
            bArr[i10] = (byte) j10;
        }

        private void n1(long j10) {
            byte[] bArr = this.f44965i;
            int i10 = this.f44970n;
            int i11 = i10 - 1;
            this.f44970n = i11;
            bArr[i10] = (byte) (j10 >>> 42);
            int i12 = i10 - 2;
            this.f44970n = i12;
            bArr[i11] = (byte) (((j10 >>> 35) & 127) | 128);
            int i13 = i10 - 3;
            this.f44970n = i13;
            bArr[i12] = (byte) (((j10 >>> 28) & 127) | 128);
            int i14 = i10 - 4;
            this.f44970n = i14;
            bArr[i13] = (byte) (((j10 >>> 21) & 127) | 128);
            int i15 = i10 - 5;
            this.f44970n = i15;
            bArr[i14] = (byte) (((j10 >>> 14) & 127) | 128);
            int i16 = i10 - 6;
            this.f44970n = i16;
            bArr[i15] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f44970n = i10 - 7;
            bArr[i16] = (byte) ((j10 & 127) | 128);
        }

        private void o1(long j10) {
            byte[] bArr = this.f44965i;
            int i10 = this.f44970n;
            int i11 = i10 - 1;
            this.f44970n = i11;
            bArr[i10] = (byte) (j10 >>> 35);
            int i12 = i10 - 2;
            this.f44970n = i12;
            bArr[i11] = (byte) (((j10 >>> 28) & 127) | 128);
            int i13 = i10 - 3;
            this.f44970n = i13;
            bArr[i12] = (byte) (((j10 >>> 21) & 127) | 128);
            int i14 = i10 - 4;
            this.f44970n = i14;
            bArr[i13] = (byte) (((j10 >>> 14) & 127) | 128);
            int i15 = i10 - 5;
            this.f44970n = i15;
            bArr[i14] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f44970n = i10 - 6;
            bArr[i15] = (byte) ((j10 & 127) | 128);
        }

        private void p1(long j10) {
            byte[] bArr = this.f44965i;
            int i10 = this.f44970n;
            int i11 = i10 - 1;
            this.f44970n = i11;
            bArr[i10] = (byte) (j10 >>> 63);
            int i12 = i10 - 2;
            this.f44970n = i12;
            bArr[i11] = (byte) (((j10 >>> 56) & 127) | 128);
            int i13 = i10 - 3;
            this.f44970n = i13;
            bArr[i12] = (byte) (((j10 >>> 49) & 127) | 128);
            int i14 = i10 - 4;
            this.f44970n = i14;
            bArr[i13] = (byte) (((j10 >>> 42) & 127) | 128);
            int i15 = i10 - 5;
            this.f44970n = i15;
            bArr[i14] = (byte) (((j10 >>> 35) & 127) | 128);
            int i16 = i10 - 6;
            this.f44970n = i16;
            bArr[i15] = (byte) (((j10 >>> 28) & 127) | 128);
            int i17 = i10 - 7;
            this.f44970n = i17;
            bArr[i16] = (byte) (((j10 >>> 21) & 127) | 128);
            int i18 = i10 - 8;
            this.f44970n = i18;
            bArr[i17] = (byte) (((j10 >>> 14) & 127) | 128);
            int i19 = i10 - 9;
            this.f44970n = i19;
            bArr[i18] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f44970n = i10 - 10;
            bArr[i19] = (byte) ((j10 & 127) | 128);
        }

        private void q1(long j10) {
            byte[] bArr = this.f44965i;
            int i10 = this.f44970n;
            int i11 = i10 - 1;
            this.f44970n = i11;
            bArr[i10] = (byte) (((int) j10) >>> 14);
            int i12 = i10 - 2;
            this.f44970n = i12;
            bArr[i11] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f44970n = i10 - 3;
            bArr[i12] = (byte) ((j10 & 127) | 128);
        }

        private void r1(long j10) {
            byte[] bArr = this.f44965i;
            int i10 = this.f44970n;
            int i11 = i10 - 1;
            this.f44970n = i11;
            bArr[i10] = (byte) (j10 >>> 7);
            this.f44970n = i10 - 2;
            bArr[i11] = (byte) ((((int) j10) & 127) | 128);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void A0(long j10) {
            byte[] bArr = this.f44965i;
            int i10 = this.f44970n;
            int i11 = i10 - 1;
            this.f44970n = i11;
            bArr[i10] = (byte) (((int) (j10 >> 56)) & 255);
            int i12 = i10 - 2;
            this.f44970n = i12;
            bArr[i11] = (byte) (((int) (j10 >> 48)) & 255);
            int i13 = i10 - 3;
            this.f44970n = i13;
            bArr[i12] = (byte) (((int) (j10 >> 40)) & 255);
            int i14 = i10 - 4;
            this.f44970n = i14;
            bArr[i13] = (byte) (((int) (j10 >> 32)) & 255);
            int i15 = i10 - 5;
            this.f44970n = i15;
            bArr[i14] = (byte) (((int) (j10 >> 24)) & 255);
            int i16 = i10 - 6;
            this.f44970n = i16;
            bArr[i15] = (byte) (((int) (j10 >> 16)) & 255);
            int i17 = i10 - 7;
            this.f44970n = i17;
            bArr[i16] = (byte) (((int) (j10 >> 8)) & 255);
            this.f44970n = i10 - 8;
            bArr[i17] = (byte) (((int) j10) & 255);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void E(int i10, Object obj) throws IOException {
            int iC0 = c0();
            g3.a().k(obj, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(i10, 2);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void F0(int i10) {
            if (i10 >= 0) {
                W0(i10);
            } else {
                X0(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void I(int i10, Object obj) throws IOException {
            R0(i10, 4);
            g3.a().k(obj, this);
            R0(i10, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void K0(int i10) {
            W0(CodedOutputStream.c1(i10));
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void M(int i10, int i11) throws IOException {
            r0(10);
            K0(i11);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void N(int i10, w wVar) throws IOException {
            try {
                wVar.F0(this);
                r0(10);
                W0(wVar.size());
                R0(i10, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void N0(long j10) {
            X0(CodedOutputStream.d1(j10));
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void O(int i10, Object obj, n3 n3Var) throws IOException {
            int iC0 = c0();
            n3Var.f(obj, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(i10, 2);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void Q0(String str) {
            int i10;
            int i11;
            int i12;
            char cCharAt;
            r0(str.length());
            int length = str.length() - 1;
            this.f44970n -= length;
            while (length >= 0 && (cCharAt = str.charAt(length)) < 128) {
                this.f44965i[this.f44970n + length] = (byte) cCharAt;
                length--;
            }
            if (length == -1) {
                this.f44970n--;
                return;
            }
            this.f44970n += length;
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < 128 && (i12 = this.f44970n) > this.f44968l) {
                    byte[] bArr = this.f44965i;
                    this.f44970n = i12 - 1;
                    bArr[i12] = (byte) cCharAt2;
                } else if (cCharAt2 < 2048 && (i11 = this.f44970n) > this.f44966j) {
                    byte[] bArr2 = this.f44965i;
                    int i13 = i11 - 1;
                    this.f44970n = i13;
                    bArr2[i11] = (byte) ((cCharAt2 & '?') | 128);
                    this.f44970n = i11 - 2;
                    bArr2[i13] = (byte) ((cCharAt2 >>> 6) | 960);
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i10 = this.f44970n) > this.f44966j + 1) {
                    byte[] bArr3 = this.f44965i;
                    int i14 = i10 - 1;
                    this.f44970n = i14;
                    bArr3[i10] = (byte) ((cCharAt2 & '?') | 128);
                    int i15 = i10 - 2;
                    this.f44970n = i15;
                    bArr3[i14] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    this.f44970n = i10 - 3;
                    bArr3[i15] = (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h);
                } else {
                    if (this.f44970n > this.f44966j + 2) {
                        if (length != 0) {
                            char cCharAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                byte[] bArr4 = this.f44965i;
                                int i16 = this.f44970n;
                                int i17 = i16 - 1;
                                this.f44970n = i17;
                                bArr4[i16] = (byte) ((codePoint & 63) | 128);
                                int i18 = i16 - 2;
                                this.f44970n = i18;
                                bArr4[i17] = (byte) (((codePoint >>> 6) & 63) | 128);
                                int i19 = i16 - 3;
                                this.f44970n = i19;
                                bArr4[i18] = (byte) (((codePoint >>> 12) & 63) | 128);
                                this.f44970n = i16 - 4;
                                bArr4[i19] = (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A);
                            }
                        }
                        throw new r4.d(length - 1, length);
                    }
                    r0(length);
                    length++;
                }
                length--;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void R(int i10, Object obj, n3 n3Var) throws IOException {
            R0(i10, 4);
            n3Var.f(obj, this);
            R0(i10, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void R0(int i10, int i11) {
            W0((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void T(byte b10) {
            byte[] bArr = this.f44965i;
            int i10 = this.f44970n;
            this.f44970n = i10 - 1;
            bArr[i10] = b10;
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void U(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (c1() < iRemaining) {
                a1(iRemaining);
            }
            int i10 = this.f44970n - iRemaining;
            this.f44970n = i10;
            byteBuffer.get(this.f44965i, i10 + 1, iRemaining);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void V(byte[] bArr, int i10, int i11) {
            if (c1() < i11) {
                a1(i11);
            }
            int i12 = this.f44970n - i11;
            this.f44970n = i12;
            System.arraycopy(bArr, i10, this.f44965i, i12 + 1, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void W(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (c1() < iRemaining) {
                this.f44959d += iRemaining;
                this.f44958c.addFirst(androidx.datastore.preferences.protobuf.d.j(byteBuffer));
                Z0();
            }
            int i10 = this.f44970n - iRemaining;
            this.f44970n = i10;
            byteBuffer.get(this.f44965i, i10 + 1, iRemaining);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void W0(int i10) {
            if ((i10 & androidx.work.z0.f65976n) == 0) {
                f1(i10);
                return;
            }
            if ((i10 & (-16384)) == 0) {
                h1(i10);
                return;
            }
            if (((-2097152) & i10) == 0) {
                g1(i10);
            } else if (((-268435456) & i10) == 0) {
                e1(i10);
            } else {
                d1(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void X(byte[] bArr, int i10, int i11) {
            if (c1() < i11) {
                this.f44959d += i11;
                this.f44958c.addFirst(androidx.datastore.preferences.protobuf.d.l(bArr, i10, i11));
                Z0();
            } else {
                int i12 = this.f44970n - i11;
                this.f44970n = i12;
                System.arraycopy(bArr, i10, this.f44965i, i12 + 1, i11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void X0(long j10) {
            switch (o.a0(j10)) {
                case 1:
                    m1(j10);
                    break;
                case 2:
                    r1(j10);
                    break;
                case 3:
                    q1(j10);
                    break;
                case 4:
                    k1(j10);
                    break;
                case 5:
                    j1(j10);
                    break;
                case 6:
                    o1(j10);
                    break;
                case 7:
                    n1(j10);
                    break;
                case 8:
                    i1(j10);
                    break;
                case 9:
                    l1(j10);
                    break;
                case 10:
                    p1(j10);
                    break;
            }
        }

        int Y0() {
            return this.f44969m - this.f44970n;
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void b0() {
            if (this.f44964h != null) {
                this.f44959d += Y0();
                androidx.datastore.preferences.protobuf.d dVar = this.f44964h;
                dVar.h((this.f44970n - dVar.b()) + 1);
                this.f44964h = null;
                this.f44970n = 0;
                this.f44969m = 0;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void c(int i10, int i11) throws IOException {
            r0(9);
            x0(i11);
            R0(i10, 5);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        public int c0() {
            return this.f44959d + Y0();
        }

        int c1() {
            return this.f44970n - this.f44968l;
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void e(int i10, String str) throws IOException {
            int iC0 = c0();
            Q0(str);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(i10, 2);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void f(int i10, long j10) throws IOException {
            r0(15);
            X0(j10);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void h(int i10, int i11) throws IOException {
            r0(15);
            F0(i11);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void k(int i10, long j10) throws IOException {
            r0(15);
            N0(j10);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void l(int i10, int i11) throws IOException {
            r0(10);
            W0(i11);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void n(int i10, long j10) throws IOException {
            r0(13);
            A0(j10);
            R0(i10, 1);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void p(int i10, boolean z10) throws IOException {
            r0(6);
            T(z10 ? (byte) 1 : (byte) 0);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void r(int i10) {
            R0(i10, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void r0(int i10) {
            if (c1() < i10) {
                a1(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void s0(boolean z10) {
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void t(int i10) {
            R0(i10, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void x0(int i10) {
            byte[] bArr = this.f44965i;
            int i11 = this.f44970n;
            int i12 = i11 - 1;
            this.f44970n = i12;
            bArr[i11] = (byte) ((i10 >> 24) & 255);
            int i13 = i11 - 2;
            this.f44970n = i13;
            bArr[i12] = (byte) ((i10 >> 16) & 255);
            int i14 = i11 - 3;
            this.f44970n = i14;
            bArr[i13] = (byte) ((i10 >> 8) & 255);
            this.f44970n = i11 - 4;
            bArr[i14] = (byte) (i10 & 255);
        }
    }

    /* JADX INFO: compiled from: BinaryWriter.java */
    private static final class d extends o {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ByteBuffer f44971h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f44972i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f44973j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f44974k;

        d(t tVar, int i10) {
            super(tVar, i10, null);
            c1();
        }

        static boolean Y0() {
            return q4.T();
        }

        private int Z0() {
            return (int) (this.f44974k - this.f44972i);
        }

        private int a1() {
            return (int) (this.f44973j - this.f44974k);
        }

        private static boolean b1() {
            return q4.T();
        }

        private void c1() {
            e1(f0());
        }

        private void d1(int i10) {
            e1(g0(i10));
        }

        private void e1(androidx.datastore.preferences.protobuf.d dVar) {
            if (!dVar.d()) {
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            }
            ByteBuffer byteBufferF = dVar.f();
            if (!byteBufferF.isDirect()) {
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            b0();
            this.f44958c.addFirst(dVar);
            this.f44971h = byteBufferF;
            byteBufferF.limit(byteBufferF.capacity());
            this.f44971h.position(0);
            long jI = q4.i(this.f44971h);
            this.f44972i = jI;
            long jLimit = jI + ((long) (this.f44971h.limit() - 1));
            this.f44973j = jLimit;
            this.f44974k = jLimit;
        }

        private int f1() {
            return Z0() + 1;
        }

        private void g1(int i10) {
            long j10 = this.f44974k;
            this.f44974k = j10 - 1;
            q4.b0(j10, (byte) (i10 >>> 28));
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (((i10 >>> 21) & 127) | 128));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) (((i10 >>> 14) & 127) | 128));
            long j13 = this.f44974k;
            this.f44974k = j13 - 1;
            q4.b0(j13, (byte) (((i10 >>> 7) & 127) | 128));
            long j14 = this.f44974k;
            this.f44974k = j14 - 1;
            q4.b0(j14, (byte) ((i10 & 127) | 128));
        }

        private void h1(int i10) {
            long j10 = this.f44974k;
            this.f44974k = j10 - 1;
            q4.b0(j10, (byte) (i10 >>> 21));
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (((i10 >>> 14) & 127) | 128));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) (((i10 >>> 7) & 127) | 128));
            long j13 = this.f44974k;
            this.f44974k = j13 - 1;
            q4.b0(j13, (byte) ((i10 & 127) | 128));
        }

        private void i1(int i10) {
            long j10 = this.f44974k;
            this.f44974k = j10 - 1;
            q4.b0(j10, (byte) i10);
        }

        private void j1(int i10) {
            long j10 = this.f44974k;
            this.f44974k = j10 - 1;
            q4.b0(j10, (byte) (i10 >>> 14));
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (((i10 >>> 7) & 127) | 128));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) ((i10 & 127) | 128));
        }

        private void k1(int i10) {
            long j10 = this.f44974k;
            this.f44974k = j10 - 1;
            q4.b0(j10, (byte) (i10 >>> 7));
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) ((i10 & 127) | 128));
        }

        private void l1(long j10) {
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (j10 >>> 49));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) (((j10 >>> 42) & 127) | 128));
            long j13 = this.f44974k;
            this.f44974k = j13 - 1;
            q4.b0(j13, (byte) (((j10 >>> 35) & 127) | 128));
            long j14 = this.f44974k;
            this.f44974k = j14 - 1;
            q4.b0(j14, (byte) (((j10 >>> 28) & 127) | 128));
            long j15 = this.f44974k;
            this.f44974k = j15 - 1;
            q4.b0(j15, (byte) (((j10 >>> 21) & 127) | 128));
            long j16 = this.f44974k;
            this.f44974k = j16 - 1;
            q4.b0(j16, (byte) (((j10 >>> 14) & 127) | 128));
            long j17 = this.f44974k;
            this.f44974k = j17 - 1;
            q4.b0(j17, (byte) (((j10 >>> 7) & 127) | 128));
            long j18 = this.f44974k;
            this.f44974k = j18 - 1;
            q4.b0(j18, (byte) ((j10 & 127) | 128));
        }

        private void m1(long j10) {
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (j10 >>> 28));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) (((j10 >>> 21) & 127) | 128));
            long j13 = this.f44974k;
            this.f44974k = j13 - 1;
            q4.b0(j13, (byte) (((j10 >>> 14) & 127) | 128));
            long j14 = this.f44974k;
            this.f44974k = j14 - 1;
            q4.b0(j14, (byte) (((j10 >>> 7) & 127) | 128));
            long j15 = this.f44974k;
            this.f44974k = j15 - 1;
            q4.b0(j15, (byte) ((j10 & 127) | 128));
        }

        private void n1(long j10) {
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (j10 >>> 21));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) (((j10 >>> 14) & 127) | 128));
            long j13 = this.f44974k;
            this.f44974k = j13 - 1;
            q4.b0(j13, (byte) (((j10 >>> 7) & 127) | 128));
            long j14 = this.f44974k;
            this.f44974k = j14 - 1;
            q4.b0(j14, (byte) ((j10 & 127) | 128));
        }

        private void o1(long j10) {
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (j10 >>> 56));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) (((j10 >>> 49) & 127) | 128));
            long j13 = this.f44974k;
            this.f44974k = j13 - 1;
            q4.b0(j13, (byte) (((j10 >>> 42) & 127) | 128));
            long j14 = this.f44974k;
            this.f44974k = j14 - 1;
            q4.b0(j14, (byte) (((j10 >>> 35) & 127) | 128));
            long j15 = this.f44974k;
            this.f44974k = j15 - 1;
            q4.b0(j15, (byte) (((j10 >>> 28) & 127) | 128));
            long j16 = this.f44974k;
            this.f44974k = j16 - 1;
            q4.b0(j16, (byte) (((j10 >>> 21) & 127) | 128));
            long j17 = this.f44974k;
            this.f44974k = j17 - 1;
            q4.b0(j17, (byte) (((j10 >>> 14) & 127) | 128));
            long j18 = this.f44974k;
            this.f44974k = j18 - 1;
            q4.b0(j18, (byte) (((j10 >>> 7) & 127) | 128));
            long j19 = this.f44974k;
            this.f44974k = j19 - 1;
            q4.b0(j19, (byte) ((j10 & 127) | 128));
        }

        private void p1(long j10) {
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) j10);
        }

        private void q1(long j10) {
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (j10 >>> 42));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) (((j10 >>> 35) & 127) | 128));
            long j13 = this.f44974k;
            this.f44974k = j13 - 1;
            q4.b0(j13, (byte) (((j10 >>> 28) & 127) | 128));
            long j14 = this.f44974k;
            this.f44974k = j14 - 1;
            q4.b0(j14, (byte) (((j10 >>> 21) & 127) | 128));
            long j15 = this.f44974k;
            this.f44974k = j15 - 1;
            q4.b0(j15, (byte) (((j10 >>> 14) & 127) | 128));
            long j16 = this.f44974k;
            this.f44974k = j16 - 1;
            q4.b0(j16, (byte) (((j10 >>> 7) & 127) | 128));
            long j17 = this.f44974k;
            this.f44974k = j17 - 1;
            q4.b0(j17, (byte) ((j10 & 127) | 128));
        }

        private void r1(long j10) {
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (j10 >>> 35));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) (((j10 >>> 28) & 127) | 128));
            long j13 = this.f44974k;
            this.f44974k = j13 - 1;
            q4.b0(j13, (byte) (((j10 >>> 21) & 127) | 128));
            long j14 = this.f44974k;
            this.f44974k = j14 - 1;
            q4.b0(j14, (byte) (((j10 >>> 14) & 127) | 128));
            long j15 = this.f44974k;
            this.f44974k = j15 - 1;
            q4.b0(j15, (byte) (((j10 >>> 7) & 127) | 128));
            long j16 = this.f44974k;
            this.f44974k = j16 - 1;
            q4.b0(j16, (byte) ((j10 & 127) | 128));
        }

        private void s1(long j10) {
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (j10 >>> 63));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) (((j10 >>> 56) & 127) | 128));
            long j13 = this.f44974k;
            this.f44974k = j13 - 1;
            q4.b0(j13, (byte) (((j10 >>> 49) & 127) | 128));
            long j14 = this.f44974k;
            this.f44974k = j14 - 1;
            q4.b0(j14, (byte) (((j10 >>> 42) & 127) | 128));
            long j15 = this.f44974k;
            this.f44974k = j15 - 1;
            q4.b0(j15, (byte) (((j10 >>> 35) & 127) | 128));
            long j16 = this.f44974k;
            this.f44974k = j16 - 1;
            q4.b0(j16, (byte) (((j10 >>> 28) & 127) | 128));
            long j17 = this.f44974k;
            this.f44974k = j17 - 1;
            q4.b0(j17, (byte) (((j10 >>> 21) & 127) | 128));
            long j18 = this.f44974k;
            this.f44974k = j18 - 1;
            q4.b0(j18, (byte) (((j10 >>> 14) & 127) | 128));
            long j19 = this.f44974k;
            this.f44974k = j19 - 1;
            q4.b0(j19, (byte) (((j10 >>> 7) & 127) | 128));
            long j20 = this.f44974k;
            this.f44974k = j20 - 1;
            q4.b0(j20, (byte) ((j10 & 127) | 128));
        }

        private void t1(long j10) {
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (((int) j10) >>> 14));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) (((j10 >>> 7) & 127) | 128));
            long j13 = this.f44974k;
            this.f44974k = j13 - 1;
            q4.b0(j13, (byte) ((j10 & 127) | 128));
        }

        private void u1(long j10) {
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (j10 >>> 7));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) ((((int) j10) & 127) | 128));
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void A0(long j10) {
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) (((int) (j10 >> 56)) & 255));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) (((int) (j10 >> 48)) & 255));
            long j13 = this.f44974k;
            this.f44974k = j13 - 1;
            q4.b0(j13, (byte) (((int) (j10 >> 40)) & 255));
            long j14 = this.f44974k;
            this.f44974k = j14 - 1;
            q4.b0(j14, (byte) (((int) (j10 >> 32)) & 255));
            long j15 = this.f44974k;
            this.f44974k = j15 - 1;
            q4.b0(j15, (byte) (((int) (j10 >> 24)) & 255));
            long j16 = this.f44974k;
            this.f44974k = j16 - 1;
            q4.b0(j16, (byte) (((int) (j10 >> 16)) & 255));
            long j17 = this.f44974k;
            this.f44974k = j17 - 1;
            q4.b0(j17, (byte) (((int) (j10 >> 8)) & 255));
            long j18 = this.f44974k;
            this.f44974k = j18 - 1;
            q4.b0(j18, (byte) (((int) j10) & 255));
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void E(int i10, Object obj) throws IOException {
            int iC0 = c0();
            g3.a().k(obj, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(i10, 2);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void F0(int i10) {
            if (i10 >= 0) {
                W0(i10);
            } else {
                X0(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void I(int i10, Object obj) throws IOException {
            R0(i10, 4);
            g3.a().k(obj, this);
            R0(i10, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void K0(int i10) {
            W0(CodedOutputStream.c1(i10));
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void M(int i10, int i11) {
            r0(10);
            K0(i11);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void N(int i10, w wVar) {
            try {
                wVar.F0(this);
                r0(10);
                W0(wVar.size());
                R0(i10, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void N0(long j10) {
            X0(CodedOutputStream.d1(j10));
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void O(int i10, Object obj, n3 n3Var) throws IOException {
            int iC0 = c0();
            n3Var.f(obj, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(i10, 2);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
        @Override // androidx.datastore.preferences.protobuf.o
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void Q0(String str) {
            char cCharAt;
            r0(str.length());
            int length = str.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt = str.charAt(length)) >= 128) {
                    break;
                }
                long j10 = this.f44974k;
                this.f44974k = j10 - 1;
                q4.b0(j10, (byte) cCharAt);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < 128) {
                    long j11 = this.f44974k;
                    if (j11 >= this.f44972i) {
                        this.f44974k = j11 - 1;
                        q4.b0(j11, (byte) cCharAt2);
                    } else if (cCharAt2 < 2048) {
                        long j12 = this.f44974k;
                        if (j12 > this.f44972i) {
                            this.f44974k = j12 - 1;
                            q4.b0(j12, (byte) ((cCharAt2 & '?') | 128));
                            long j13 = this.f44974k;
                            this.f44974k = j13 - 1;
                            q4.b0(j13, (byte) ((cCharAt2 >>> 6) | 960));
                        } else if (cCharAt2 < 55296 || 57343 < cCharAt2) {
                            long j14 = this.f44974k;
                            if (j14 > this.f44972i + 1) {
                                this.f44974k = j14 - 1;
                                q4.b0(j14, (byte) ((cCharAt2 & '?') | 128));
                                long j15 = this.f44974k;
                                this.f44974k = j15 - 1;
                                q4.b0(j15, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                                long j16 = this.f44974k;
                                this.f44974k = j16 - 1;
                                q4.b0(j16, (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h));
                            } else {
                                if (this.f44974k > this.f44972i + 2) {
                                    if (length != 0) {
                                        char cCharAt3 = str.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                            long j17 = this.f44974k;
                                            this.f44974k = j17 - 1;
                                            q4.b0(j17, (byte) ((codePoint & 63) | 128));
                                            long j18 = this.f44974k;
                                            this.f44974k = j18 - 1;
                                            q4.b0(j18, (byte) (((codePoint >>> 6) & 63) | 128));
                                            long j19 = this.f44974k;
                                            this.f44974k = j19 - 1;
                                            q4.b0(j19, (byte) (((codePoint >>> 12) & 63) | 128));
                                            long j20 = this.f44974k;
                                            this.f44974k = j20 - 1;
                                            q4.b0(j20, (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A));
                                        }
                                    }
                                    throw new r4.d(length - 1, length);
                                }
                                r0(length);
                                length++;
                            }
                        }
                    }
                }
                length--;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void R(int i10, Object obj, n3 n3Var) throws IOException {
            R0(i10, 4);
            n3Var.f(obj, this);
            R0(i10, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void R0(int i10, int i11) {
            W0((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void T(byte b10) {
            long j10 = this.f44974k;
            this.f44974k = j10 - 1;
            q4.b0(j10, b10);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void U(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (f1() < iRemaining) {
                d1(iRemaining);
            }
            this.f44974k -= (long) iRemaining;
            this.f44971h.position(Z0() + 1);
            this.f44971h.put(byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void V(byte[] bArr, int i10, int i11) {
            if (f1() < i11) {
                d1(i11);
            }
            this.f44974k -= (long) i11;
            this.f44971h.position(Z0() + 1);
            this.f44971h.put(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void W(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (f1() < iRemaining) {
                this.f44959d += iRemaining;
                this.f44958c.addFirst(androidx.datastore.preferences.protobuf.d.j(byteBuffer));
                c1();
            } else {
                this.f44974k -= (long) iRemaining;
                this.f44971h.position(Z0() + 1);
                this.f44971h.put(byteBuffer);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void W0(int i10) {
            if ((i10 & androidx.work.z0.f65976n) == 0) {
                i1(i10);
                return;
            }
            if ((i10 & (-16384)) == 0) {
                k1(i10);
                return;
            }
            if (((-2097152) & i10) == 0) {
                j1(i10);
            } else if (((-268435456) & i10) == 0) {
                h1(i10);
            } else {
                g1(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void X(byte[] bArr, int i10, int i11) {
            if (f1() < i11) {
                this.f44959d += i11;
                this.f44958c.addFirst(androidx.datastore.preferences.protobuf.d.l(bArr, i10, i11));
                c1();
            } else {
                this.f44974k -= (long) i11;
                this.f44971h.position(Z0() + 1);
                this.f44971h.put(bArr, i10, i11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void X0(long j10) {
            switch (o.a0(j10)) {
                case 1:
                    p1(j10);
                    break;
                case 2:
                    u1(j10);
                    break;
                case 3:
                    t1(j10);
                    break;
                case 4:
                    n1(j10);
                    break;
                case 5:
                    m1(j10);
                    break;
                case 6:
                    r1(j10);
                    break;
                case 7:
                    q1(j10);
                    break;
                case 8:
                    l1(j10);
                    break;
                case 9:
                    o1(j10);
                    break;
                case 10:
                    s1(j10);
                    break;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void b0() {
            if (this.f44971h != null) {
                this.f44959d += a1();
                this.f44971h.position(Z0() + 1);
                this.f44971h = null;
                this.f44974k = 0L;
                this.f44973j = 0L;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void c(int i10, int i11) {
            r0(9);
            x0(i11);
            R0(i10, 5);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        public int c0() {
            return this.f44959d + a1();
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void e(int i10, String str) {
            int iC0 = c0();
            Q0(str);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(i10, 2);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void f(int i10, long j10) {
            r0(15);
            X0(j10);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void h(int i10, int i11) {
            r0(15);
            F0(i11);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void k(int i10, long j10) {
            r0(15);
            N0(j10);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void l(int i10, int i11) {
            r0(10);
            W0(i11);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void n(int i10, long j10) {
            r0(13);
            A0(j10);
            R0(i10, 1);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void p(int i10, boolean z10) {
            r0(6);
            T(z10 ? (byte) 1 : (byte) 0);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void r(int i10) {
            R0(i10, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void r0(int i10) {
            if (f1() < i10) {
                d1(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void s0(boolean z10) {
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void t(int i10) {
            R0(i10, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void x0(int i10) {
            long j10 = this.f44974k;
            this.f44974k = j10 - 1;
            q4.b0(j10, (byte) ((i10 >> 24) & 255));
            long j11 = this.f44974k;
            this.f44974k = j11 - 1;
            q4.b0(j11, (byte) ((i10 >> 16) & 255));
            long j12 = this.f44974k;
            this.f44974k = j12 - 1;
            q4.b0(j12, (byte) ((i10 >> 8) & 255));
            long j13 = this.f44974k;
            this.f44974k = j13 - 1;
            q4.b0(j13, (byte) (i10 & 255));
        }
    }

    /* JADX INFO: compiled from: BinaryWriter.java */
    private static final class e extends o {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private androidx.datastore.preferences.protobuf.d f44975h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f44976i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f44977j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f44978k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f44979l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f44980m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f44981n;

        e(t tVar, int i10) {
            super(tVar, i10, null);
            b1();
        }

        private int Y0() {
            return (int) this.f44981n;
        }

        static boolean a1() {
            return q4.S();
        }

        private void b1() {
            d1(j0());
        }

        private void c1(int i10) {
            d1(k0(i10));
        }

        private void d1(androidx.datastore.preferences.protobuf.d dVar) {
            if (!dVar.c()) {
                throw new RuntimeException("Allocator returned non-heap buffer");
            }
            b0();
            this.f44958c.addFirst(dVar);
            this.f44975h = dVar;
            this.f44976i = dVar.a();
            int iB = dVar.b();
            this.f44978k = dVar.e() + iB;
            long jG = iB + dVar.g();
            this.f44977j = jG;
            this.f44979l = jG - 1;
            long j10 = this.f44978k - 1;
            this.f44980m = j10;
            this.f44981n = j10;
        }

        private void f1(int i10) {
            byte[] bArr = this.f44976i;
            long j10 = this.f44981n;
            this.f44981n = j10 - 1;
            q4.d0(bArr, j10, (byte) (i10 >>> 28));
            byte[] bArr2 = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr2, j11, (byte) (((i10 >>> 21) & 127) | 128));
            byte[] bArr3 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr3, j12, (byte) (((i10 >>> 14) & 127) | 128));
            byte[] bArr4 = this.f44976i;
            long j13 = this.f44981n;
            this.f44981n = j13 - 1;
            q4.d0(bArr4, j13, (byte) (((i10 >>> 7) & 127) | 128));
            byte[] bArr5 = this.f44976i;
            long j14 = this.f44981n;
            this.f44981n = j14 - 1;
            q4.d0(bArr5, j14, (byte) ((i10 & 127) | 128));
        }

        private void g1(int i10) {
            byte[] bArr = this.f44976i;
            long j10 = this.f44981n;
            this.f44981n = j10 - 1;
            q4.d0(bArr, j10, (byte) (i10 >>> 21));
            byte[] bArr2 = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr2, j11, (byte) (((i10 >>> 14) & 127) | 128));
            byte[] bArr3 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr3, j12, (byte) (((i10 >>> 7) & 127) | 128));
            byte[] bArr4 = this.f44976i;
            long j13 = this.f44981n;
            this.f44981n = j13 - 1;
            q4.d0(bArr4, j13, (byte) ((i10 & 127) | 128));
        }

        private void h1(int i10) {
            byte[] bArr = this.f44976i;
            long j10 = this.f44981n;
            this.f44981n = j10 - 1;
            q4.d0(bArr, j10, (byte) i10);
        }

        private void i1(int i10) {
            byte[] bArr = this.f44976i;
            long j10 = this.f44981n;
            this.f44981n = j10 - 1;
            q4.d0(bArr, j10, (byte) (i10 >>> 14));
            byte[] bArr2 = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr2, j11, (byte) (((i10 >>> 7) & 127) | 128));
            byte[] bArr3 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr3, j12, (byte) ((i10 & 127) | 128));
        }

        private void j1(int i10) {
            byte[] bArr = this.f44976i;
            long j10 = this.f44981n;
            this.f44981n = j10 - 1;
            q4.d0(bArr, j10, (byte) (i10 >>> 7));
            byte[] bArr2 = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr2, j11, (byte) ((i10 & 127) | 128));
        }

        private void k1(long j10) {
            byte[] bArr = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr, j11, (byte) (j10 >>> 49));
            byte[] bArr2 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr2, j12, (byte) (((j10 >>> 42) & 127) | 128));
            byte[] bArr3 = this.f44976i;
            long j13 = this.f44981n;
            this.f44981n = j13 - 1;
            q4.d0(bArr3, j13, (byte) (((j10 >>> 35) & 127) | 128));
            byte[] bArr4 = this.f44976i;
            long j14 = this.f44981n;
            this.f44981n = j14 - 1;
            q4.d0(bArr4, j14, (byte) (((j10 >>> 28) & 127) | 128));
            byte[] bArr5 = this.f44976i;
            long j15 = this.f44981n;
            this.f44981n = j15 - 1;
            q4.d0(bArr5, j15, (byte) (((j10 >>> 21) & 127) | 128));
            byte[] bArr6 = this.f44976i;
            long j16 = this.f44981n;
            this.f44981n = j16 - 1;
            q4.d0(bArr6, j16, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr7 = this.f44976i;
            long j17 = this.f44981n;
            this.f44981n = j17 - 1;
            q4.d0(bArr7, j17, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr8 = this.f44976i;
            long j18 = this.f44981n;
            this.f44981n = j18 - 1;
            q4.d0(bArr8, j18, (byte) ((j10 & 127) | 128));
        }

        private void l1(long j10) {
            byte[] bArr = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr, j11, (byte) (j10 >>> 28));
            byte[] bArr2 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr2, j12, (byte) (((j10 >>> 21) & 127) | 128));
            byte[] bArr3 = this.f44976i;
            long j13 = this.f44981n;
            this.f44981n = j13 - 1;
            q4.d0(bArr3, j13, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr4 = this.f44976i;
            long j14 = this.f44981n;
            this.f44981n = j14 - 1;
            q4.d0(bArr4, j14, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr5 = this.f44976i;
            long j15 = this.f44981n;
            this.f44981n = j15 - 1;
            q4.d0(bArr5, j15, (byte) ((j10 & 127) | 128));
        }

        private void m1(long j10) {
            byte[] bArr = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr, j11, (byte) (j10 >>> 21));
            byte[] bArr2 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr2, j12, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr3 = this.f44976i;
            long j13 = this.f44981n;
            this.f44981n = j13 - 1;
            q4.d0(bArr3, j13, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr4 = this.f44976i;
            long j14 = this.f44981n;
            this.f44981n = j14 - 1;
            q4.d0(bArr4, j14, (byte) ((j10 & 127) | 128));
        }

        private void n1(long j10) {
            byte[] bArr = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr, j11, (byte) (j10 >>> 56));
            byte[] bArr2 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr2, j12, (byte) (((j10 >>> 49) & 127) | 128));
            byte[] bArr3 = this.f44976i;
            long j13 = this.f44981n;
            this.f44981n = j13 - 1;
            q4.d0(bArr3, j13, (byte) (((j10 >>> 42) & 127) | 128));
            byte[] bArr4 = this.f44976i;
            long j14 = this.f44981n;
            this.f44981n = j14 - 1;
            q4.d0(bArr4, j14, (byte) (((j10 >>> 35) & 127) | 128));
            byte[] bArr5 = this.f44976i;
            long j15 = this.f44981n;
            this.f44981n = j15 - 1;
            q4.d0(bArr5, j15, (byte) (((j10 >>> 28) & 127) | 128));
            byte[] bArr6 = this.f44976i;
            long j16 = this.f44981n;
            this.f44981n = j16 - 1;
            q4.d0(bArr6, j16, (byte) (((j10 >>> 21) & 127) | 128));
            byte[] bArr7 = this.f44976i;
            long j17 = this.f44981n;
            this.f44981n = j17 - 1;
            q4.d0(bArr7, j17, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr8 = this.f44976i;
            long j18 = this.f44981n;
            this.f44981n = j18 - 1;
            q4.d0(bArr8, j18, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr9 = this.f44976i;
            long j19 = this.f44981n;
            this.f44981n = j19 - 1;
            q4.d0(bArr9, j19, (byte) ((j10 & 127) | 128));
        }

        private void o1(long j10) {
            byte[] bArr = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr, j11, (byte) j10);
        }

        private void p1(long j10) {
            byte[] bArr = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr, j11, (byte) (j10 >>> 42));
            byte[] bArr2 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr2, j12, (byte) (((j10 >>> 35) & 127) | 128));
            byte[] bArr3 = this.f44976i;
            long j13 = this.f44981n;
            this.f44981n = j13 - 1;
            q4.d0(bArr3, j13, (byte) (((j10 >>> 28) & 127) | 128));
            byte[] bArr4 = this.f44976i;
            long j14 = this.f44981n;
            this.f44981n = j14 - 1;
            q4.d0(bArr4, j14, (byte) (((j10 >>> 21) & 127) | 128));
            byte[] bArr5 = this.f44976i;
            long j15 = this.f44981n;
            this.f44981n = j15 - 1;
            q4.d0(bArr5, j15, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr6 = this.f44976i;
            long j16 = this.f44981n;
            this.f44981n = j16 - 1;
            q4.d0(bArr6, j16, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr7 = this.f44976i;
            long j17 = this.f44981n;
            this.f44981n = j17 - 1;
            q4.d0(bArr7, j17, (byte) ((j10 & 127) | 128));
        }

        private void q1(long j10) {
            byte[] bArr = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr, j11, (byte) (j10 >>> 35));
            byte[] bArr2 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr2, j12, (byte) (((j10 >>> 28) & 127) | 128));
            byte[] bArr3 = this.f44976i;
            long j13 = this.f44981n;
            this.f44981n = j13 - 1;
            q4.d0(bArr3, j13, (byte) (((j10 >>> 21) & 127) | 128));
            byte[] bArr4 = this.f44976i;
            long j14 = this.f44981n;
            this.f44981n = j14 - 1;
            q4.d0(bArr4, j14, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr5 = this.f44976i;
            long j15 = this.f44981n;
            this.f44981n = j15 - 1;
            q4.d0(bArr5, j15, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr6 = this.f44976i;
            long j16 = this.f44981n;
            this.f44981n = j16 - 1;
            q4.d0(bArr6, j16, (byte) ((j10 & 127) | 128));
        }

        private void r1(long j10) {
            byte[] bArr = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr, j11, (byte) (j10 >>> 63));
            byte[] bArr2 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr2, j12, (byte) (((j10 >>> 56) & 127) | 128));
            byte[] bArr3 = this.f44976i;
            long j13 = this.f44981n;
            this.f44981n = j13 - 1;
            q4.d0(bArr3, j13, (byte) (((j10 >>> 49) & 127) | 128));
            byte[] bArr4 = this.f44976i;
            long j14 = this.f44981n;
            this.f44981n = j14 - 1;
            q4.d0(bArr4, j14, (byte) (((j10 >>> 42) & 127) | 128));
            byte[] bArr5 = this.f44976i;
            long j15 = this.f44981n;
            this.f44981n = j15 - 1;
            q4.d0(bArr5, j15, (byte) (((j10 >>> 35) & 127) | 128));
            byte[] bArr6 = this.f44976i;
            long j16 = this.f44981n;
            this.f44981n = j16 - 1;
            q4.d0(bArr6, j16, (byte) (((j10 >>> 28) & 127) | 128));
            byte[] bArr7 = this.f44976i;
            long j17 = this.f44981n;
            this.f44981n = j17 - 1;
            q4.d0(bArr7, j17, (byte) (((j10 >>> 21) & 127) | 128));
            byte[] bArr8 = this.f44976i;
            long j18 = this.f44981n;
            this.f44981n = j18 - 1;
            q4.d0(bArr8, j18, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr9 = this.f44976i;
            long j19 = this.f44981n;
            this.f44981n = j19 - 1;
            q4.d0(bArr9, j19, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr10 = this.f44976i;
            long j20 = this.f44981n;
            this.f44981n = j20 - 1;
            q4.d0(bArr10, j20, (byte) ((j10 & 127) | 128));
        }

        private void s1(long j10) {
            byte[] bArr = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr, j11, (byte) (((int) j10) >>> 14));
            byte[] bArr2 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr2, j12, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr3 = this.f44976i;
            long j13 = this.f44981n;
            this.f44981n = j13 - 1;
            q4.d0(bArr3, j13, (byte) ((j10 & 127) | 128));
        }

        private void t1(long j10) {
            byte[] bArr = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr, j11, (byte) (j10 >>> 7));
            byte[] bArr2 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr2, j12, (byte) ((((int) j10) & 127) | 128));
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void A0(long j10) {
            byte[] bArr = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr, j11, (byte) (((int) (j10 >> 56)) & 255));
            byte[] bArr2 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr2, j12, (byte) (((int) (j10 >> 48)) & 255));
            byte[] bArr3 = this.f44976i;
            long j13 = this.f44981n;
            this.f44981n = j13 - 1;
            q4.d0(bArr3, j13, (byte) (((int) (j10 >> 40)) & 255));
            byte[] bArr4 = this.f44976i;
            long j14 = this.f44981n;
            this.f44981n = j14 - 1;
            q4.d0(bArr4, j14, (byte) (((int) (j10 >> 32)) & 255));
            byte[] bArr5 = this.f44976i;
            long j15 = this.f44981n;
            this.f44981n = j15 - 1;
            q4.d0(bArr5, j15, (byte) (((int) (j10 >> 24)) & 255));
            byte[] bArr6 = this.f44976i;
            long j16 = this.f44981n;
            this.f44981n = j16 - 1;
            q4.d0(bArr6, j16, (byte) (((int) (j10 >> 16)) & 255));
            byte[] bArr7 = this.f44976i;
            long j17 = this.f44981n;
            this.f44981n = j17 - 1;
            q4.d0(bArr7, j17, (byte) (((int) (j10 >> 8)) & 255));
            byte[] bArr8 = this.f44976i;
            long j18 = this.f44981n;
            this.f44981n = j18 - 1;
            q4.d0(bArr8, j18, (byte) (((int) j10) & 255));
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void E(int i10, Object obj) throws IOException {
            int iC0 = c0();
            g3.a().k(obj, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(i10, 2);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void F0(int i10) {
            if (i10 >= 0) {
                W0(i10);
            } else {
                X0(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void I(int i10, Object obj) throws IOException {
            R0(i10, 4);
            g3.a().k(obj, this);
            R0(i10, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void K0(int i10) {
            W0(CodedOutputStream.c1(i10));
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void M(int i10, int i11) {
            r0(10);
            K0(i11);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void N(int i10, w wVar) {
            try {
                wVar.F0(this);
                r0(10);
                W0(wVar.size());
                R0(i10, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void N0(long j10) {
            X0(CodedOutputStream.d1(j10));
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void O(int i10, Object obj, n3 n3Var) throws IOException {
            int iC0 = c0();
            n3Var.f(obj, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(i10, 2);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
        @Override // androidx.datastore.preferences.protobuf.o
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void Q0(String str) {
            char cCharAt;
            r0(str.length());
            int length = str.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt = str.charAt(length)) >= 128) {
                    break;
                }
                byte[] bArr = this.f44976i;
                long j10 = this.f44981n;
                this.f44981n = j10 - 1;
                q4.d0(bArr, j10, (byte) cCharAt);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < 128) {
                    long j11 = this.f44981n;
                    if (j11 > this.f44979l) {
                        byte[] bArr2 = this.f44976i;
                        this.f44981n = j11 - 1;
                        q4.d0(bArr2, j11, (byte) cCharAt2);
                    } else if (cCharAt2 < 2048) {
                        long j12 = this.f44981n;
                        if (j12 > this.f44977j) {
                            byte[] bArr3 = this.f44976i;
                            this.f44981n = j12 - 1;
                            q4.d0(bArr3, j12, (byte) ((cCharAt2 & '?') | 128));
                            byte[] bArr4 = this.f44976i;
                            long j13 = this.f44981n;
                            this.f44981n = j13 - 1;
                            q4.d0(bArr4, j13, (byte) ((cCharAt2 >>> 6) | 960));
                        } else if (cCharAt2 < 55296 || 57343 < cCharAt2) {
                            long j14 = this.f44981n;
                            if (j14 > this.f44977j + 1) {
                                byte[] bArr5 = this.f44976i;
                                this.f44981n = j14 - 1;
                                q4.d0(bArr5, j14, (byte) ((cCharAt2 & '?') | 128));
                                byte[] bArr6 = this.f44976i;
                                long j15 = this.f44981n;
                                this.f44981n = j15 - 1;
                                q4.d0(bArr6, j15, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                                byte[] bArr7 = this.f44976i;
                                long j16 = this.f44981n;
                                this.f44981n = j16 - 1;
                                q4.d0(bArr7, j16, (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h));
                            } else {
                                if (this.f44981n > this.f44977j + 2) {
                                    if (length != 0) {
                                        char cCharAt3 = str.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                            byte[] bArr8 = this.f44976i;
                                            long j17 = this.f44981n;
                                            this.f44981n = j17 - 1;
                                            q4.d0(bArr8, j17, (byte) ((codePoint & 63) | 128));
                                            byte[] bArr9 = this.f44976i;
                                            long j18 = this.f44981n;
                                            this.f44981n = j18 - 1;
                                            q4.d0(bArr9, j18, (byte) (((codePoint >>> 6) & 63) | 128));
                                            byte[] bArr10 = this.f44976i;
                                            long j19 = this.f44981n;
                                            this.f44981n = j19 - 1;
                                            q4.d0(bArr10, j19, (byte) (((codePoint >>> 12) & 63) | 128));
                                            byte[] bArr11 = this.f44976i;
                                            long j20 = this.f44981n;
                                            this.f44981n = j20 - 1;
                                            q4.d0(bArr11, j20, (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A));
                                        }
                                    }
                                    throw new r4.d(length - 1, length);
                                }
                                r0(length);
                                length++;
                            }
                        }
                    }
                }
                length--;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void R(int i10, Object obj, n3 n3Var) throws IOException {
            R0(i10, 4);
            n3Var.f(obj, this);
            R0(i10, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void R0(int i10, int i11) {
            W0((i10 << 3) | i11);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void T(byte b10) {
            byte[] bArr = this.f44976i;
            long j10 = this.f44981n;
            this.f44981n = j10 - 1;
            q4.d0(bArr, j10, b10);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void U(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            r0(iRemaining);
            long j10 = this.f44981n - ((long) iRemaining);
            this.f44981n = j10;
            byteBuffer.get(this.f44976i, ((int) j10) + 1, iRemaining);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void V(byte[] bArr, int i10, int i11) {
            if (i10 < 0 || i10 + i11 > bArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            r0(i11);
            long j10 = this.f44981n - ((long) i11);
            this.f44981n = j10;
            System.arraycopy(bArr, i10, this.f44976i, ((int) j10) + 1, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void W(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (e1() < iRemaining) {
                this.f44959d += iRemaining;
                this.f44958c.addFirst(androidx.datastore.preferences.protobuf.d.j(byteBuffer));
                b1();
            }
            long j10 = this.f44981n - ((long) iRemaining);
            this.f44981n = j10;
            byteBuffer.get(this.f44976i, ((int) j10) + 1, iRemaining);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void W0(int i10) {
            if ((i10 & androidx.work.z0.f65976n) == 0) {
                h1(i10);
                return;
            }
            if ((i10 & (-16384)) == 0) {
                j1(i10);
                return;
            }
            if (((-2097152) & i10) == 0) {
                i1(i10);
            } else if (((-268435456) & i10) == 0) {
                g1(i10);
            } else {
                f1(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.v
        public void X(byte[] bArr, int i10, int i11) {
            if (i10 < 0 || i10 + i11 > bArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            if (e1() < i11) {
                this.f44959d += i11;
                this.f44958c.addFirst(androidx.datastore.preferences.protobuf.d.l(bArr, i10, i11));
                b1();
            } else {
                long j10 = this.f44981n - ((long) i11);
                this.f44981n = j10;
                System.arraycopy(bArr, i10, this.f44976i, ((int) j10) + 1, i11);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void X0(long j10) {
            switch (o.a0(j10)) {
                case 1:
                    o1(j10);
                    break;
                case 2:
                    t1(j10);
                    break;
                case 3:
                    s1(j10);
                    break;
                case 4:
                    m1(j10);
                    break;
                case 5:
                    l1(j10);
                    break;
                case 6:
                    q1(j10);
                    break;
                case 7:
                    p1(j10);
                    break;
                case 8:
                    k1(j10);
                    break;
                case 9:
                    n1(j10);
                    break;
                case 10:
                    r1(j10);
                    break;
            }
        }

        int Z0() {
            return (int) (this.f44980m - this.f44981n);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void b0() {
            if (this.f44975h != null) {
                this.f44959d += Z0();
                androidx.datastore.preferences.protobuf.d dVar = this.f44975h;
                dVar.h((((int) this.f44981n) - dVar.b()) + 1);
                this.f44975h = null;
                this.f44981n = 0L;
                this.f44980m = 0L;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void c(int i10, int i11) {
            r0(9);
            x0(i11);
            R0(i10, 5);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        public int c0() {
            return this.f44959d + Z0();
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void e(int i10, String str) {
            int iC0 = c0();
            Q0(str);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(i10, 2);
        }

        int e1() {
            return (int) (this.f44981n - this.f44979l);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void f(int i10, long j10) {
            r0(15);
            X0(j10);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void h(int i10, int i11) {
            r0(15);
            F0(i11);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void k(int i10, long j10) {
            r0(15);
            N0(j10);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void l(int i10, int i11) {
            r0(10);
            W0(i11);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void n(int i10, long j10) {
            r0(13);
            A0(j10);
            R0(i10, 1);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void p(int i10, boolean z10) {
            r0(6);
            T(z10 ? (byte) 1 : (byte) 0);
            R0(i10, 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void r(int i10) {
            R0(i10, 3);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void r0(int i10) {
            if (e1() < i10) {
                c1(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void s0(boolean z10) {
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // androidx.datastore.preferences.protobuf.w4
        public void t(int i10) {
            R0(i10, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.o
        void x0(int i10) {
            byte[] bArr = this.f44976i;
            long j10 = this.f44981n;
            this.f44981n = j10 - 1;
            q4.d0(bArr, j10, (byte) ((i10 >> 24) & 255));
            byte[] bArr2 = this.f44976i;
            long j11 = this.f44981n;
            this.f44981n = j11 - 1;
            q4.d0(bArr2, j11, (byte) ((i10 >> 16) & 255));
            byte[] bArr3 = this.f44976i;
            long j12 = this.f44981n;
            this.f44981n = j12 - 1;
            q4.d0(bArr3, j12, (byte) ((i10 >> 8) & 255));
            byte[] bArr4 = this.f44976i;
            long j13 = this.f44981n;
            this.f44981n = j13 - 1;
            q4.d0(bArr4, j13, (byte) (i10 & 255));
        }
    }

    private o(t tVar, int i10) {
        this.f44958c = new ArrayDeque<>(4);
        if (i10 <= 0) {
            throw new IllegalArgumentException("chunkSize must be > 0");
        }
        p1.e(tVar, "alloc");
        this.f44956a = tVar;
        this.f44957b = i10;
    }

    private final void B0(int i10, z1 z1Var, boolean z10) throws IOException {
        if (!z10) {
            for (int size = z1Var.size() - 1; size >= 0; size--) {
                n(i10, z1Var.getLong(size));
            }
            return;
        }
        r0((z1Var.size() * 8) + 10);
        int iC0 = c0();
        for (int size2 = z1Var.size() - 1; size2 >= 0; size2--) {
            A0(z1Var.getLong(size2));
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void C0(int i10, List<Long> list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                n(i10, list.get(size).longValue());
            }
            return;
        }
        r0(n.a(list, 8, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            A0(list.get(size2).longValue());
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void D0(int i10, e1 e1Var, boolean z10) throws IOException {
        if (!z10) {
            for (int size = e1Var.size() - 1; size >= 0; size--) {
                J(i10, e1Var.getFloat(size));
            }
            return;
        }
        r0((e1Var.size() * 4) + 10);
        int iC0 = c0();
        for (int size2 = e1Var.size() - 1; size2 >= 0; size2--) {
            x0(Float.floatToRawIntBits(e1Var.getFloat(size2)));
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void E0(int i10, List<Float> list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                J(i10, list.get(size).floatValue());
            }
            return;
        }
        r0(n.a(list, 4, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            x0(Float.floatToRawIntBits(list.get(size2).floatValue()));
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void G0(int i10, n1 n1Var, boolean z10) throws IOException {
        if (!z10) {
            for (int size = n1Var.size() - 1; size >= 0; size--) {
                h(i10, n1Var.getInt(size));
            }
            return;
        }
        r0((n1Var.size() * 10) + 10);
        int iC0 = c0();
        for (int size2 = n1Var.size() - 1; size2 >= 0; size2--) {
            F0(n1Var.getInt(size2));
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void H0(int i10, List<Integer> list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                h(i10, list.get(size).intValue());
            }
            return;
        }
        r0(n.a(list, 10, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            F0(list.get(size2).intValue());
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private void I0(int i10, Object obj) throws IOException {
        if (obj instanceof String) {
            e(i10, (String) obj);
        } else {
            N(i10, (w) obj);
        }
    }

    static final void J0(w4 w4Var, int i10, u4.b bVar, Object obj) throws IOException {
        switch (a.f44960a[bVar.ordinal()]) {
            case 1:
                w4Var.p(i10, ((Boolean) obj).booleanValue());
                return;
            case 2:
                w4Var.c(i10, ((Integer) obj).intValue());
                return;
            case 3:
                w4Var.n(i10, ((Long) obj).longValue());
                return;
            case 4:
                w4Var.h(i10, ((Integer) obj).intValue());
                return;
            case 5:
                w4Var.F(i10, ((Long) obj).longValue());
                return;
            case 6:
                w4Var.q(i10, ((Integer) obj).intValue());
                return;
            case 7:
                w4Var.y(i10, ((Long) obj).longValue());
                return;
            case 8:
                w4Var.M(i10, ((Integer) obj).intValue());
                return;
            case 9:
                w4Var.k(i10, ((Long) obj).longValue());
                return;
            case 10:
                w4Var.e(i10, (String) obj);
                return;
            case 11:
                w4Var.l(i10, ((Integer) obj).intValue());
                return;
            case 12:
                w4Var.f(i10, ((Long) obj).longValue());
                return;
            case 13:
                w4Var.J(i10, ((Float) obj).floatValue());
                return;
            case 14:
                w4Var.B(i10, ((Double) obj).doubleValue());
                return;
            case 15:
                w4Var.E(i10, obj);
                return;
            case 16:
                w4Var.N(i10, (w) obj);
                return;
            case 17:
                if (obj instanceof p1.c) {
                    w4Var.K(i10, ((p1.c) obj).getNumber());
                    return;
                } else {
                    if (!(obj instanceof Integer)) {
                        throw new IllegalArgumentException("Unexpected type for enum in map.");
                    }
                    w4Var.K(i10, ((Integer) obj).intValue());
                    return;
                }
            default:
                throw new IllegalArgumentException("Unsupported map value type for: " + bVar);
        }
    }

    private final void L0(int i10, n1 n1Var, boolean z10) throws IOException {
        if (!z10) {
            for (int size = n1Var.size() - 1; size >= 0; size--) {
                M(i10, n1Var.getInt(size));
            }
            return;
        }
        r0((n1Var.size() * 5) + 10);
        int iC0 = c0();
        for (int size2 = n1Var.size() - 1; size2 >= 0; size2--) {
            K0(n1Var.getInt(size2));
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void M0(int i10, List<Integer> list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                M(i10, list.get(size).intValue());
            }
            return;
        }
        r0(n.a(list, 5, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            K0(list.get(size2).intValue());
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void O0(int i10, z1 z1Var, boolean z10) throws IOException {
        if (!z10) {
            for (int size = z1Var.size() - 1; size >= 0; size--) {
                k(i10, z1Var.getLong(size));
            }
            return;
        }
        r0((z1Var.size() * 10) + 10);
        int iC0 = c0();
        for (int size2 = z1Var.size() - 1; size2 >= 0; size2--) {
            N0(z1Var.getLong(size2));
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void P0(int i10, List<Long> list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                k(i10, list.get(size).longValue());
            }
            return;
        }
        r0(n.a(list, 10, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            N0(list.get(size2).longValue());
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void S0(int i10, n1 n1Var, boolean z10) throws IOException {
        if (!z10) {
            for (int size = n1Var.size() - 1; size >= 0; size--) {
                l(i10, n1Var.getInt(size));
            }
            return;
        }
        r0((n1Var.size() * 5) + 10);
        int iC0 = c0();
        for (int size2 = n1Var.size() - 1; size2 >= 0; size2--) {
            W0(n1Var.getInt(size2));
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void T0(int i10, List<Integer> list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                l(i10, list.get(size).intValue());
            }
            return;
        }
        r0(n.a(list, 5, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            W0(list.get(size2).intValue());
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void U0(int i10, z1 z1Var, boolean z10) throws IOException {
        if (!z10) {
            for (int size = z1Var.size() - 1; size >= 0; size--) {
                f(i10, z1Var.getLong(size));
            }
            return;
        }
        r0((z1Var.size() * 10) + 10);
        int iC0 = c0();
        for (int size2 = z1Var.size() - 1; size2 >= 0; size2--) {
            X0(z1Var.getLong(size2));
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void V0(int i10, List<Long> list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                f(i10, list.get(size).longValue());
            }
            return;
        }
        r0(n.a(list, 10, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            X0(list.get(size2).longValue());
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte a0(long j10) {
        byte b10;
        if (((-128) & j10) == 0) {
            return (byte) 1;
        }
        if (j10 < 0) {
            return (byte) 10;
        }
        if (((-34359738368L) & j10) != 0) {
            b10 = (byte) 6;
            j10 >>>= 28;
        } else {
            b10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            b10 = (byte) (b10 + 2);
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? (byte) (b10 + 1) : b10;
    }

    static boolean d0() {
        return q4.T();
    }

    static boolean e0() {
        return q4.S();
    }

    public static o h0(t tVar) {
        return i0(tVar, 4096);
    }

    public static o i0(t tVar, int i10) {
        return q4.T() ? p0(tVar, i10) : new b(tVar, i10);
    }

    public static o l0(t tVar) {
        return m0(tVar, 4096);
    }

    public static o m0(t tVar, int i10) {
        return q4.S() ? q0(tVar, i10) : new c(tVar, i10);
    }

    static o n0(t tVar, int i10) {
        return new b(tVar, i10);
    }

    static o o0(t tVar, int i10) {
        return new c(tVar, i10);
    }

    static o p0(t tVar, int i10) {
        if (q4.T()) {
            return new d(tVar, i10);
        }
        throw new UnsupportedOperationException("Unsafe operations not supported");
    }

    static o q0(t tVar, int i10) {
        if (q4.S()) {
            return new e(tVar, i10);
        }
        throw new UnsupportedOperationException("Unsafe operations not supported");
    }

    private final void t0(int i10, s sVar, boolean z10) throws IOException {
        if (!z10) {
            for (int size = sVar.size() - 1; size >= 0; size--) {
                p(i10, sVar.getBoolean(size));
            }
            return;
        }
        r0(sVar.size() + 10);
        int iC0 = c0();
        for (int size2 = sVar.size() - 1; size2 >= 0; size2--) {
            s0(sVar.getBoolean(size2));
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void u0(int i10, List<Boolean> list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                p(i10, list.get(size).booleanValue());
            }
            return;
        }
        r0(list.size() + 10);
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            s0(list.get(size2).booleanValue());
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void v0(int i10, c0 c0Var, boolean z10) throws IOException {
        if (!z10) {
            for (int size = c0Var.size() - 1; size >= 0; size--) {
                B(i10, c0Var.getDouble(size));
            }
            return;
        }
        r0((c0Var.size() * 8) + 10);
        int iC0 = c0();
        for (int size2 = c0Var.size() - 1; size2 >= 0; size2--) {
            A0(Double.doubleToRawLongBits(c0Var.getDouble(size2)));
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void w0(int i10, List<Double> list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                B(i10, list.get(size).doubleValue());
            }
            return;
        }
        r0(n.a(list, 8, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            A0(Double.doubleToRawLongBits(list.get(size2).doubleValue()));
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void y0(int i10, n1 n1Var, boolean z10) throws IOException {
        if (!z10) {
            for (int size = n1Var.size() - 1; size >= 0; size--) {
                c(i10, n1Var.getInt(size));
            }
            return;
        }
        r0((n1Var.size() * 4) + 10);
        int iC0 = c0();
        for (int size2 = n1Var.size() - 1; size2 >= 0; size2--) {
            x0(n1Var.getInt(size2));
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    private final void z0(int i10, List<Integer> list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c(i10, list.get(size).intValue());
            }
            return;
        }
        r0(n.a(list, 4, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            x0(list.get(size2).intValue());
        }
        W0(c0() - iC0);
        R0(i10, 2);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void A(int i10, List<Integer> list, boolean z10) throws IOException {
        g(i10, list, z10);
    }

    abstract void A0(long j10);

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void B(int i10, double d10) throws IOException {
        n(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void C(int i10, List<Long> list, boolean z10) throws IOException {
        s(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final w4.a D() {
        return w4.a.DESCENDING;
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void F(int i10, long j10) throws IOException {
        f(i10, j10);
    }

    abstract void F0(int i10);

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void G(int i10, List<Integer> list, boolean z10) throws IOException {
        i(i10, list, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void H(int i10, List<Boolean> list, boolean z10) throws IOException {
        if (list instanceof s) {
            t0(i10, (s) list, z10);
        } else {
            u0(i10, list, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void J(int i10, float f10) throws IOException {
        c(i10, Float.floatToRawIntBits(f10));
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void K(int i10, int i11) throws IOException {
        h(i10, i11);
    }

    abstract void K0(int i10);

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void L(int i10, List<Long> list, boolean z10) throws IOException {
        m(i10, list, z10);
    }

    abstract void N0(long j10);

    @Override // androidx.datastore.preferences.protobuf.w4
    public <K, V> void P(int i10, b2.b<K, V> bVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            int iC0 = c0();
            J0(this, 2, bVar.f44817c, entry.getValue());
            J0(this, 1, bVar.f44815a, entry.getKey());
            W0(c0() - iC0);
            R0(i10, 2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void Q(int i10, List<?> list, n3 n3Var) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            R(i10, list.get(size), n3Var);
        }
    }

    abstract void Q0(String str);

    abstract void R0(int i10, int i11);

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void S(int i10, List<?> list, n3 n3Var) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            O(i10, list.get(size), n3Var);
        }
    }

    abstract void W0(int i10);

    abstract void X0(long j10);

    public final Queue<androidx.datastore.preferences.protobuf.d> Z() {
        b0();
        return this.f44958c;
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void a(int i10, List<Float> list, boolean z10) throws IOException {
        if (list instanceof e1) {
            D0(i10, (e1) list, z10);
        } else {
            E0(i10, list, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void b(int i10, Object obj) throws IOException {
        R0(1, 4);
        if (obj instanceof w) {
            N(3, (w) obj);
        } else {
            E(3, obj);
        }
        l(2, i10);
        R0(1, 3);
    }

    abstract void b0();

    public abstract int c0();

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void d(int i10, List<?> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            I(i10, list.get(size));
        }
    }

    final androidx.datastore.preferences.protobuf.d f0() {
        return this.f44956a.a(this.f44957b);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void g(int i10, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof n1) {
            G0(i10, (n1) list, z10);
        } else {
            H0(i10, list, z10);
        }
    }

    final androidx.datastore.preferences.protobuf.d g0(int i10) {
        return this.f44956a.a(Math.max(i10, this.f44957b));
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void i(int i10, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof n1) {
            y0(i10, (n1) list, z10);
        } else {
            z0(i10, list, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void j(int i10, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof n1) {
            S0(i10, (n1) list, z10);
        } else {
            T0(i10, list, z10);
        }
    }

    final androidx.datastore.preferences.protobuf.d j0() {
        return this.f44956a.b(this.f44957b);
    }

    final androidx.datastore.preferences.protobuf.d k0(int i10) {
        return this.f44956a.b(Math.max(i10, this.f44957b));
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void m(int i10, List<Long> list, boolean z10) throws IOException {
        if (list instanceof z1) {
            U0(i10, (z1) list, z10);
        } else {
            V0(i10, list, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void o(int i10, List<?> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            E(i10, list.get(size));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void q(int i10, int i11) throws IOException {
        c(i10, i11);
    }

    abstract void r0(int i10);

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void s(int i10, List<Long> list, boolean z10) throws IOException {
        if (list instanceof z1) {
            B0(i10, (z1) list, z10);
        } else {
            C0(i10, list, z10);
        }
    }

    abstract void s0(boolean z10);

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void u(int i10, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof n1) {
            L0(i10, (n1) list, z10);
        } else {
            M0(i10, list, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void v(int i10, List<Double> list, boolean z10) throws IOException {
        if (list instanceof c0) {
            v0(i10, (c0) list, z10);
        } else {
            w0(i10, list, z10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void w(int i10, List<w> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            N(i10, list.get(size));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void x(int i10, List<String> list) throws IOException {
        if (!(list instanceof v1)) {
            for (int size = list.size() - 1; size >= 0; size--) {
                e(i10, list.get(size));
            }
            return;
        }
        v1 v1Var = (v1) list;
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            I0(i10, v1Var.k0(size2));
        }
    }

    abstract void x0(int i10);

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void y(int i10, long j10) throws IOException {
        n(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void z(int i10, List<Long> list, boolean z10) throws IOException {
        if (list instanceof z1) {
            O0(i10, (z1) list, z10);
        } else {
            P0(i10, list, z10);
        }
    }

    /* synthetic */ o(t tVar, int i10, a aVar) {
        this(tVar, i10);
    }
}