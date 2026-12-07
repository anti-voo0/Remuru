package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.h2;
import com.google.crypto.tink.shaded.protobuf.r1;
import com.google.crypto.tink.shaded.protobuf.t4;
import com.google.crypto.tink.shaded.protobuf.w4;
import com.google.crypto.tink.shaded.protobuf.y4;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: compiled from: BinaryWriter.java */
/* JADX INFO: loaded from: classes5.dex */
@y
abstract class n extends t implements y4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f86914e = 4096;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f86915f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f86916g = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f86917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f86918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayDeque<com.google.crypto.tink.shaded.protobuf.d> f86919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f86920d;

    /* JADX INFO: compiled from: BinaryWriter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86921a;

        static {
            int[] iArr = new int[w4.b.values().length];
            f86921a = iArr;
            try {
                iArr[w4.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86921a[w4.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86921a[w4.b.FIXED64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86921a[w4.b.INT32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86921a[w4.b.INT64.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86921a[w4.b.SFIXED32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86921a[w4.b.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f86921a[w4.b.SINT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f86921a[w4.b.SINT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f86921a[w4.b.STRING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f86921a[w4.b.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f86921a[w4.b.UINT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f86921a[w4.b.FLOAT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f86921a[w4.b.DOUBLE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f86921a[w4.b.MESSAGE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f86921a[w4.b.BYTES.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f86921a[w4.b.ENUM.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: compiled from: BinaryWriter.java */
    private static final class b extends n {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ByteBuffer f86922h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f86923i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f86924j;

        b(r alloc, int chunkSize) {
            super(alloc, chunkSize, null);
            Z0();
        }

        private int Y0() {
            return this.f86923i - this.f86924j;
        }

        private void Z0() {
            b1(f0());
        }

        private void a1(int capacity) {
            b1(g0(capacity));
        }

        private void b1(com.google.crypto.tink.shaded.protobuf.d allocatedBuffer) {
            if (!allocatedBuffer.d()) {
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            }
            ByteBuffer byteBufferF = allocatedBuffer.f();
            if (!byteBufferF.isDirect()) {
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            b0();
            this.f86919c.addFirst(allocatedBuffer);
            this.f86922h = byteBufferF;
            byteBufferF.limit(byteBufferF.capacity());
            this.f86922h.position(0);
            this.f86922h.order(ByteOrder.LITTLE_ENDIAN);
            int iLimit = this.f86922h.limit() - 1;
            this.f86923i = iLimit;
            this.f86924j = iLimit;
        }

        private int c1() {
            return this.f86924j + 1;
        }

        private void d1(int value) {
            ByteBuffer byteBuffer = this.f86922h;
            int i10 = this.f86924j;
            this.f86924j = i10 - 1;
            byteBuffer.put(i10, (byte) (value >>> 28));
            int i11 = this.f86924j;
            this.f86924j = i11 - 4;
            this.f86922h.putInt(i11 - 3, (value & 127) | 128 | ((((value >>> 21) & 127) | 128) << 24) | ((((value >>> 14) & 127) | 128) << 16) | ((((value >>> 7) & 127) | 128) << 8));
        }

        private void e1(int value) {
            int i10 = this.f86924j;
            this.f86924j = i10 - 4;
            this.f86922h.putInt(i10 - 3, (value & 127) | 128 | ((266338304 & value) << 3) | (((2080768 & value) | 2097152) << 2) | (((value & 16256) | 16384) << 1));
        }

        private void f1(int value) {
            ByteBuffer byteBuffer = this.f86922h;
            int i10 = this.f86924j;
            this.f86924j = i10 - 1;
            byteBuffer.put(i10, (byte) value);
        }

        private void g1(int value) {
            int i10 = this.f86924j - 3;
            this.f86924j = i10;
            this.f86922h.putInt(i10, (((value & 127) | 128) << 8) | ((2080768 & value) << 10) | (((value & 16256) | 16384) << 9));
        }

        private void h1(int value) {
            int i10 = this.f86924j;
            this.f86924j = i10 - 2;
            this.f86922h.putShort(i10 - 1, (short) ((value & 127) | 128 | ((value & 16256) << 1)));
        }

        private void i1(long value) {
            int i10 = this.f86924j;
            this.f86924j = i10 - 8;
            this.f86922h.putLong(i10 - 7, (value & 127) | 128 | ((71494644084506624L & value) << 7) | (((558551906910208L & value) | 562949953421312L) << 6) | (((4363686772736L & value) | 4398046511104L) << 5) | (((34091302912L & value) | 34359738368L) << 4) | (((266338304 & value) | 268435456) << 3) | (((2080768 & value) | 2097152) << 2) | (((16256 & value) | 16384) << 1));
        }

        private void j1(long value) {
            int i10 = this.f86924j;
            this.f86924j = i10 - 8;
            this.f86922h.putLong(i10 - 7, (value & 127) | 128 | (((71494644084506624L & value) | 72057594037927936L) << 7) | (((558551906910208L & value) | 562949953421312L) << 6) | (((4363686772736L & value) | 4398046511104L) << 5) | (((34091302912L & value) | 34359738368L) << 4) | (((266338304 & value) | 268435456) << 3) | (((2080768 & value) | 2097152) << 2) | (((16256 & value) | 16384) << 1));
        }

        private void k1(long value) {
            int i10 = this.f86924j;
            this.f86924j = i10 - 5;
            this.f86922h.putLong(i10 - 7, (((value & 127) | 128) << 24) | ((34091302912L & value) << 28) | (((266338304 & value) | 268435456) << 27) | (((2080768 & value) | 2097152) << 26) | (((16256 & value) | 16384) << 25));
        }

        private void l1(long value) {
            e1((int) value);
        }

        private void m1(long value) {
            ByteBuffer byteBuffer = this.f86922h;
            int i10 = this.f86924j;
            this.f86924j = i10 - 1;
            byteBuffer.put(i10, (byte) (value >>> 56));
            j1(value & 72057594037927935L);
        }

        private void n1(long value) {
            f1((int) value);
        }

        private void o1(long value) {
            int i10 = this.f86924j - 7;
            this.f86924j = i10;
            this.f86922h.putLong(i10, (((value & 127) | 128) << 8) | ((558551906910208L & value) << 14) | (((4363686772736L & value) | 4398046511104L) << 13) | (((34091302912L & value) | 34359738368L) << 12) | (((266338304 & value) | 268435456) << 11) | (((2080768 & value) | 2097152) << 10) | (((16256 & value) | 16384) << 9));
        }

        private void p1(long value) {
            int i10 = this.f86924j;
            this.f86924j = i10 - 6;
            this.f86922h.putLong(i10 - 7, (((value & 127) | 128) << 16) | ((4363686772736L & value) << 21) | (((34091302912L & value) | 34359738368L) << 20) | (((266338304 & value) | 268435456) << 19) | (((2080768 & value) | 2097152) << 18) | (((16256 & value) | 16384) << 17));
        }

        private void q1(long value) {
            ByteBuffer byteBuffer = this.f86922h;
            int i10 = this.f86924j;
            this.f86924j = i10 - 1;
            byteBuffer.put(i10, (byte) (value >>> 63));
            ByteBuffer byteBuffer2 = this.f86922h;
            int i11 = this.f86924j;
            this.f86924j = i11 - 1;
            byteBuffer2.put(i11, (byte) (((value >>> 56) & 127) | 128));
            j1(value & 72057594037927935L);
        }

        private void r1(long value) {
            g1((int) value);
        }

        private void s1(long value) {
            h1((int) value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void A0(long value) {
            int i10 = this.f86924j;
            this.f86924j = i10 - 8;
            this.f86922h.putLong(i10 - 7, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void E(int fieldNumber, Object value) throws IOException {
            int iC0 = c0();
            i3.a().k(value, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(fieldNumber, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void F0(int value) {
            if (value >= 0) {
                W0(value);
            } else {
                X0(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        @Deprecated
        public void I(int fieldNumber, Object value) throws IOException {
            R0(fieldNumber, 4);
            i3.a().k(value, this);
            R0(fieldNumber, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void K0(int value) {
            W0(CodedOutputStream.c1(value));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void M(int fieldNumber, int value) {
            r0(10);
            K0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void N0(long value) {
            X0(CodedOutputStream.d1(value));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void O(int fieldNumber, Object value, o3 schema) throws IOException {
            R0(fieldNumber, 4);
            schema.h(value, this);
            R0(fieldNumber, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void Q(int fieldNumber, Object value, o3 schema) throws IOException {
            int iC0 = c0();
            schema.h(value, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(fieldNumber, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void Q0(String in) {
            int i10;
            int i11;
            int i12;
            char cCharAt;
            r0(in.length());
            int length = in.length() - 1;
            this.f86924j -= length;
            while (length >= 0 && (cCharAt = in.charAt(length)) < 128) {
                this.f86922h.put(this.f86924j + length, (byte) cCharAt);
                length--;
            }
            if (length == -1) {
                this.f86924j--;
                return;
            }
            this.f86924j += length;
            while (length >= 0) {
                char cCharAt2 = in.charAt(length);
                if (cCharAt2 < 128 && (i12 = this.f86924j) >= 0) {
                    ByteBuffer byteBuffer = this.f86922h;
                    this.f86924j = i12 - 1;
                    byteBuffer.put(i12, (byte) cCharAt2);
                } else if (cCharAt2 < 2048 && (i11 = this.f86924j) > 0) {
                    ByteBuffer byteBuffer2 = this.f86922h;
                    this.f86924j = i11 - 1;
                    byteBuffer2.put(i11, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer3 = this.f86922h;
                    int i13 = this.f86924j;
                    this.f86924j = i13 - 1;
                    byteBuffer3.put(i13, (byte) ((cCharAt2 >>> 6) | 960));
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i10 = this.f86924j) > 1) {
                    ByteBuffer byteBuffer4 = this.f86922h;
                    this.f86924j = i10 - 1;
                    byteBuffer4.put(i10, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer5 = this.f86922h;
                    int i14 = this.f86924j;
                    this.f86924j = i14 - 1;
                    byteBuffer5.put(i14, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    ByteBuffer byteBuffer6 = this.f86922h;
                    int i15 = this.f86924j;
                    this.f86924j = i15 - 1;
                    byteBuffer6.put(i15, (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h));
                } else {
                    if (this.f86924j > 2) {
                        if (length != 0) {
                            char cCharAt3 = in.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                ByteBuffer byteBuffer7 = this.f86922h;
                                int i16 = this.f86924j;
                                this.f86924j = i16 - 1;
                                byteBuffer7.put(i16, (byte) ((codePoint & 63) | 128));
                                ByteBuffer byteBuffer8 = this.f86922h;
                                int i17 = this.f86924j;
                                this.f86924j = i17 - 1;
                                byteBuffer8.put(i17, (byte) (((codePoint >>> 6) & 63) | 128));
                                ByteBuffer byteBuffer9 = this.f86922h;
                                int i18 = this.f86924j;
                                this.f86924j = i18 - 1;
                                byteBuffer9.put(i18, (byte) (((codePoint >>> 12) & 63) | 128));
                                ByteBuffer byteBuffer10 = this.f86922h;
                                int i19 = this.f86924j;
                                this.f86924j = i19 - 1;
                                byteBuffer10.put(i19, (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A));
                            }
                        }
                        throw new t4.d(length - 1, length);
                    }
                    r0(length);
                    length++;
                }
                length--;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void R0(int fieldNumber, int wireType) {
            W0((fieldNumber << 3) | wireType);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void S(int fieldNumber, u value) {
            try {
                value.L0(this);
                r0(10);
                W0(value.size());
                R0(fieldNumber, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void T(byte value) {
            ByteBuffer byteBuffer = this.f86922h;
            int i10 = this.f86924j;
            this.f86924j = i10 - 1;
            byteBuffer.put(i10, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void U(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (this.f86924j + 1 < iRemaining) {
                a1(iRemaining);
            }
            int i10 = this.f86924j - iRemaining;
            this.f86924j = i10;
            this.f86922h.position(i10 + 1);
            this.f86922h.put(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void V(byte[] value, int offset, int length) {
            if (this.f86924j + 1 < length) {
                a1(length);
            }
            int i10 = this.f86924j - length;
            this.f86924j = i10;
            this.f86922h.position(i10 + 1);
            this.f86922h.put(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void W(ByteBuffer value) {
            int iRemaining = value.remaining();
            int i10 = this.f86924j;
            if (i10 + 1 < iRemaining) {
                this.f86920d += iRemaining;
                this.f86919c.addFirst(com.google.crypto.tink.shaded.protobuf.d.j(value));
                Z0();
            } else {
                int i11 = i10 - iRemaining;
                this.f86924j = i11;
                this.f86922h.position(i11 + 1);
                this.f86922h.put(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void W0(int value) {
            if ((value & androidx.work.z0.f65976n) == 0) {
                f1(value);
                return;
            }
            if ((value & (-16384)) == 0) {
                h1(value);
                return;
            }
            if (((-2097152) & value) == 0) {
                g1(value);
            } else if (((-268435456) & value) == 0) {
                e1(value);
            } else {
                d1(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void X(byte[] value, int offset, int length) {
            int i10 = this.f86924j;
            if (i10 + 1 < length) {
                this.f86920d += length;
                this.f86919c.addFirst(com.google.crypto.tink.shaded.protobuf.d.l(value, offset, length));
                Z0();
            } else {
                int i11 = i10 - length;
                this.f86924j = i11;
                this.f86922h.position(i11 + 1);
                this.f86922h.put(value, offset, length);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void X0(long value) {
            switch (n.a0(value)) {
                case 1:
                    f1((int) value);
                    break;
                case 2:
                    h1((int) value);
                    break;
                case 3:
                    g1((int) value);
                    break;
                case 4:
                    e1((int) value);
                    break;
                case 5:
                    k1(value);
                    break;
                case 6:
                    p1(value);
                    break;
                case 7:
                    o1(value);
                    break;
                case 8:
                    i1(value);
                    break;
                case 9:
                    m1(value);
                    break;
                case 10:
                    q1(value);
                    break;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void b0() {
            if (this.f86922h != null) {
                this.f86920d += Y0();
                this.f86922h.position(this.f86924j + 1);
                this.f86922h = null;
                this.f86924j = 0;
                this.f86923i = 0;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void c(int fieldNumber, int value) {
            r0(9);
            x0(value);
            R0(fieldNumber, 5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        public int c0() {
            return this.f86920d + Y0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void e(int fieldNumber, String value) {
            int iC0 = c0();
            Q0(value);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(fieldNumber, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void f(int fieldNumber, long value) {
            r0(15);
            X0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void h(int fieldNumber, int value) {
            r0(15);
            F0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void k(int fieldNumber, long value) {
            r0(15);
            N0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void l(int fieldNumber, int value) {
            r0(10);
            W0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void n(int fieldNumber, long value) {
            r0(13);
            A0(value);
            R0(fieldNumber, 1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void p(int i10, boolean z10) {
            r0(6);
            T(z10 ? (byte) 1 : (byte) 0);
            R0(i10, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        @Deprecated
        public void r(int fieldNumber) {
            R0(fieldNumber, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void r0(int size) {
            if (this.f86924j + 1 < size) {
                a1(size);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void s0(boolean z10) {
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        @Deprecated
        public void t(int fieldNumber) {
            R0(fieldNumber, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void x0(int value) {
            int i10 = this.f86924j;
            this.f86924j = i10 - 4;
            this.f86922h.putInt(i10 - 3, value);
        }
    }

    /* JADX INFO: compiled from: BinaryWriter.java */
    private static final class c extends n {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private com.google.crypto.tink.shaded.protobuf.d f86925h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f86926i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f86927j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f86928k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f86929l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f86930m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f86931n;

        c(r alloc, int chunkSize) {
            super(alloc, chunkSize, null);
            Z0();
        }

        private void Z0() {
            b1(j0());
        }

        private void a1(int capacity) {
            b1(k0(capacity));
        }

        private void b1(com.google.crypto.tink.shaded.protobuf.d allocatedBuffer) {
            if (!allocatedBuffer.c()) {
                throw new RuntimeException("Allocator returned non-heap buffer");
            }
            b0();
            this.f86919c.addFirst(allocatedBuffer);
            this.f86925h = allocatedBuffer;
            this.f86926i = allocatedBuffer.a();
            int iB = allocatedBuffer.b();
            this.f86928k = allocatedBuffer.e() + iB;
            int iG = iB + allocatedBuffer.g();
            this.f86927j = iG;
            this.f86929l = iG - 1;
            int i10 = this.f86928k - 1;
            this.f86930m = i10;
            this.f86931n = i10;
        }

        private void d1(int value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (value >>> 28);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) (((value >>> 21) & 127) | 128);
            int i13 = i10 - 3;
            this.f86931n = i13;
            bArr[i12] = (byte) (((value >>> 14) & 127) | 128);
            int i14 = i10 - 4;
            this.f86931n = i14;
            bArr[i13] = (byte) (((value >>> 7) & 127) | 128);
            this.f86931n = i10 - 5;
            bArr[i14] = (byte) ((value & 127) | 128);
        }

        private void e1(int value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (value >>> 21);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) (((value >>> 14) & 127) | 128);
            int i13 = i10 - 3;
            this.f86931n = i13;
            bArr[i12] = (byte) (((value >>> 7) & 127) | 128);
            this.f86931n = i10 - 4;
            bArr[i13] = (byte) ((value & 127) | 128);
        }

        private void f1(int value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            this.f86931n = i10 - 1;
            bArr[i10] = (byte) value;
        }

        private void g1(int value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (value >>> 14);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) (((value >>> 7) & 127) | 128);
            this.f86931n = i10 - 3;
            bArr[i12] = (byte) ((value & 127) | 128);
        }

        private void h1(int value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (value >>> 7);
            this.f86931n = i10 - 2;
            bArr[i11] = (byte) ((value & 127) | 128);
        }

        private void i1(long value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (value >>> 49);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) (((value >>> 42) & 127) | 128);
            int i13 = i10 - 3;
            this.f86931n = i13;
            bArr[i12] = (byte) (((value >>> 35) & 127) | 128);
            int i14 = i10 - 4;
            this.f86931n = i14;
            bArr[i13] = (byte) (((value >>> 28) & 127) | 128);
            int i15 = i10 - 5;
            this.f86931n = i15;
            bArr[i14] = (byte) (((value >>> 21) & 127) | 128);
            int i16 = i10 - 6;
            this.f86931n = i16;
            bArr[i15] = (byte) (((value >>> 14) & 127) | 128);
            int i17 = i10 - 7;
            this.f86931n = i17;
            bArr[i16] = (byte) (((value >>> 7) & 127) | 128);
            this.f86931n = i10 - 8;
            bArr[i17] = (byte) ((value & 127) | 128);
        }

        private void j1(long value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (value >>> 28);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) (((value >>> 21) & 127) | 128);
            int i13 = i10 - 3;
            this.f86931n = i13;
            bArr[i12] = (byte) (((value >>> 14) & 127) | 128);
            int i14 = i10 - 4;
            this.f86931n = i14;
            bArr[i13] = (byte) (((value >>> 7) & 127) | 128);
            this.f86931n = i10 - 5;
            bArr[i14] = (byte) ((value & 127) | 128);
        }

        private void k1(long value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (value >>> 21);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) (((value >>> 14) & 127) | 128);
            int i13 = i10 - 3;
            this.f86931n = i13;
            bArr[i12] = (byte) (((value >>> 7) & 127) | 128);
            this.f86931n = i10 - 4;
            bArr[i13] = (byte) ((value & 127) | 128);
        }

        private void l1(long value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (value >>> 56);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) (((value >>> 49) & 127) | 128);
            int i13 = i10 - 3;
            this.f86931n = i13;
            bArr[i12] = (byte) (((value >>> 42) & 127) | 128);
            int i14 = i10 - 4;
            this.f86931n = i14;
            bArr[i13] = (byte) (((value >>> 35) & 127) | 128);
            int i15 = i10 - 5;
            this.f86931n = i15;
            bArr[i14] = (byte) (((value >>> 28) & 127) | 128);
            int i16 = i10 - 6;
            this.f86931n = i16;
            bArr[i15] = (byte) (((value >>> 21) & 127) | 128);
            int i17 = i10 - 7;
            this.f86931n = i17;
            bArr[i16] = (byte) (((value >>> 14) & 127) | 128);
            int i18 = i10 - 8;
            this.f86931n = i18;
            bArr[i17] = (byte) (((value >>> 7) & 127) | 128);
            this.f86931n = i10 - 9;
            bArr[i18] = (byte) ((value & 127) | 128);
        }

        private void m1(long value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            this.f86931n = i10 - 1;
            bArr[i10] = (byte) value;
        }

        private void n1(long value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (value >>> 42);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) (((value >>> 35) & 127) | 128);
            int i13 = i10 - 3;
            this.f86931n = i13;
            bArr[i12] = (byte) (((value >>> 28) & 127) | 128);
            int i14 = i10 - 4;
            this.f86931n = i14;
            bArr[i13] = (byte) (((value >>> 21) & 127) | 128);
            int i15 = i10 - 5;
            this.f86931n = i15;
            bArr[i14] = (byte) (((value >>> 14) & 127) | 128);
            int i16 = i10 - 6;
            this.f86931n = i16;
            bArr[i15] = (byte) (((value >>> 7) & 127) | 128);
            this.f86931n = i10 - 7;
            bArr[i16] = (byte) ((value & 127) | 128);
        }

        private void o1(long value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (value >>> 35);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) (((value >>> 28) & 127) | 128);
            int i13 = i10 - 3;
            this.f86931n = i13;
            bArr[i12] = (byte) (((value >>> 21) & 127) | 128);
            int i14 = i10 - 4;
            this.f86931n = i14;
            bArr[i13] = (byte) (((value >>> 14) & 127) | 128);
            int i15 = i10 - 5;
            this.f86931n = i15;
            bArr[i14] = (byte) (((value >>> 7) & 127) | 128);
            this.f86931n = i10 - 6;
            bArr[i15] = (byte) ((value & 127) | 128);
        }

        private void p1(long value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (value >>> 63);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) (((value >>> 56) & 127) | 128);
            int i13 = i10 - 3;
            this.f86931n = i13;
            bArr[i12] = (byte) (((value >>> 49) & 127) | 128);
            int i14 = i10 - 4;
            this.f86931n = i14;
            bArr[i13] = (byte) (((value >>> 42) & 127) | 128);
            int i15 = i10 - 5;
            this.f86931n = i15;
            bArr[i14] = (byte) (((value >>> 35) & 127) | 128);
            int i16 = i10 - 6;
            this.f86931n = i16;
            bArr[i15] = (byte) (((value >>> 28) & 127) | 128);
            int i17 = i10 - 7;
            this.f86931n = i17;
            bArr[i16] = (byte) (((value >>> 21) & 127) | 128);
            int i18 = i10 - 8;
            this.f86931n = i18;
            bArr[i17] = (byte) (((value >>> 14) & 127) | 128);
            int i19 = i10 - 9;
            this.f86931n = i19;
            bArr[i18] = (byte) (((value >>> 7) & 127) | 128);
            this.f86931n = i10 - 10;
            bArr[i19] = (byte) ((value & 127) | 128);
        }

        private void q1(long value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (((int) value) >>> 14);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) (((value >>> 7) & 127) | 128);
            this.f86931n = i10 - 3;
            bArr[i12] = (byte) ((value & 127) | 128);
        }

        private void r1(long value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (value >>> 7);
            this.f86931n = i10 - 2;
            bArr[i11] = (byte) ((((int) value) & 127) | 128);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void A0(long value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) (((int) (value >> 56)) & 255);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) (((int) (value >> 48)) & 255);
            int i13 = i10 - 3;
            this.f86931n = i13;
            bArr[i12] = (byte) (((int) (value >> 40)) & 255);
            int i14 = i10 - 4;
            this.f86931n = i14;
            bArr[i13] = (byte) (((int) (value >> 32)) & 255);
            int i15 = i10 - 5;
            this.f86931n = i15;
            bArr[i14] = (byte) (((int) (value >> 24)) & 255);
            int i16 = i10 - 6;
            this.f86931n = i16;
            bArr[i15] = (byte) (((int) (value >> 16)) & 255);
            int i17 = i10 - 7;
            this.f86931n = i17;
            bArr[i16] = (byte) (((int) (value >> 8)) & 255);
            this.f86931n = i10 - 8;
            bArr[i17] = (byte) (((int) value) & 255);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void E(int fieldNumber, Object value) throws IOException {
            int iC0 = c0();
            i3.a().k(value, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(fieldNumber, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void F0(int value) {
            if (value >= 0) {
                W0(value);
            } else {
                X0(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        @Deprecated
        public void I(int fieldNumber, Object value) throws IOException {
            R0(fieldNumber, 4);
            i3.a().k(value, this);
            R0(fieldNumber, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void K0(int value) {
            W0(CodedOutputStream.c1(value));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void M(int fieldNumber, int value) throws IOException {
            r0(10);
            K0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void N0(long value) {
            X0(CodedOutputStream.d1(value));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void O(int fieldNumber, Object value, o3 schema) throws IOException {
            R0(fieldNumber, 4);
            schema.h(value, this);
            R0(fieldNumber, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void Q(int fieldNumber, Object value, o3 schema) throws IOException {
            int iC0 = c0();
            schema.h(value, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(fieldNumber, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void Q0(String in) {
            int i10;
            int i11;
            int i12;
            char cCharAt;
            r0(in.length());
            int length = in.length() - 1;
            this.f86931n -= length;
            while (length >= 0 && (cCharAt = in.charAt(length)) < 128) {
                this.f86926i[this.f86931n + length] = (byte) cCharAt;
                length--;
            }
            if (length == -1) {
                this.f86931n--;
                return;
            }
            this.f86931n += length;
            while (length >= 0) {
                char cCharAt2 = in.charAt(length);
                if (cCharAt2 < 128 && (i12 = this.f86931n) > this.f86929l) {
                    byte[] bArr = this.f86926i;
                    this.f86931n = i12 - 1;
                    bArr[i12] = (byte) cCharAt2;
                } else if (cCharAt2 < 2048 && (i11 = this.f86931n) > this.f86927j) {
                    byte[] bArr2 = this.f86926i;
                    int i13 = i11 - 1;
                    this.f86931n = i13;
                    bArr2[i11] = (byte) ((cCharAt2 & '?') | 128);
                    this.f86931n = i11 - 2;
                    bArr2[i13] = (byte) ((cCharAt2 >>> 6) | 960);
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i10 = this.f86931n) > this.f86927j + 1) {
                    byte[] bArr3 = this.f86926i;
                    int i14 = i10 - 1;
                    this.f86931n = i14;
                    bArr3[i10] = (byte) ((cCharAt2 & '?') | 128);
                    int i15 = i10 - 2;
                    this.f86931n = i15;
                    bArr3[i14] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    this.f86931n = i10 - 3;
                    bArr3[i15] = (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h);
                } else {
                    if (this.f86931n > this.f86927j + 2) {
                        if (length != 0) {
                            char cCharAt3 = in.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                byte[] bArr4 = this.f86926i;
                                int i16 = this.f86931n;
                                int i17 = i16 - 1;
                                this.f86931n = i17;
                                bArr4[i16] = (byte) ((codePoint & 63) | 128);
                                int i18 = i16 - 2;
                                this.f86931n = i18;
                                bArr4[i17] = (byte) (((codePoint >>> 6) & 63) | 128);
                                int i19 = i16 - 3;
                                this.f86931n = i19;
                                bArr4[i18] = (byte) (((codePoint >>> 12) & 63) | 128);
                                this.f86931n = i16 - 4;
                                bArr4[i19] = (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A);
                            }
                        }
                        throw new t4.d(length - 1, length);
                    }
                    r0(length);
                    length++;
                }
                length--;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void R0(int fieldNumber, int wireType) {
            W0((fieldNumber << 3) | wireType);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void S(int fieldNumber, u value) throws IOException {
            try {
                value.L0(this);
                r0(10);
                W0(value.size());
                R0(fieldNumber, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void T(byte value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            this.f86931n = i10 - 1;
            bArr[i10] = value;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void U(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (c1() < iRemaining) {
                a1(iRemaining);
            }
            int i10 = this.f86931n - iRemaining;
            this.f86931n = i10;
            value.get(this.f86926i, i10 + 1, iRemaining);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void V(byte[] value, int offset, int length) {
            if (c1() < length) {
                a1(length);
            }
            int i10 = this.f86931n - length;
            this.f86931n = i10;
            System.arraycopy(value, offset, this.f86926i, i10 + 1, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void W(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (c1() < iRemaining) {
                this.f86920d += iRemaining;
                this.f86919c.addFirst(com.google.crypto.tink.shaded.protobuf.d.j(value));
                Z0();
            }
            int i10 = this.f86931n - iRemaining;
            this.f86931n = i10;
            value.get(this.f86926i, i10 + 1, iRemaining);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void W0(int value) {
            if ((value & androidx.work.z0.f65976n) == 0) {
                f1(value);
                return;
            }
            if ((value & (-16384)) == 0) {
                h1(value);
                return;
            }
            if (((-2097152) & value) == 0) {
                g1(value);
            } else if (((-268435456) & value) == 0) {
                e1(value);
            } else {
                d1(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void X(byte[] value, int offset, int length) {
            if (c1() < length) {
                this.f86920d += length;
                this.f86919c.addFirst(com.google.crypto.tink.shaded.protobuf.d.l(value, offset, length));
                Z0();
            } else {
                int i10 = this.f86931n - length;
                this.f86931n = i10;
                System.arraycopy(value, offset, this.f86926i, i10 + 1, length);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void X0(long value) {
            switch (n.a0(value)) {
                case 1:
                    m1(value);
                    break;
                case 2:
                    r1(value);
                    break;
                case 3:
                    q1(value);
                    break;
                case 4:
                    k1(value);
                    break;
                case 5:
                    j1(value);
                    break;
                case 6:
                    o1(value);
                    break;
                case 7:
                    n1(value);
                    break;
                case 8:
                    i1(value);
                    break;
                case 9:
                    l1(value);
                    break;
                case 10:
                    p1(value);
                    break;
            }
        }

        int Y0() {
            return this.f86930m - this.f86931n;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void b0() {
            if (this.f86925h != null) {
                this.f86920d += Y0();
                com.google.crypto.tink.shaded.protobuf.d dVar = this.f86925h;
                dVar.h((this.f86931n - dVar.b()) + 1);
                this.f86925h = null;
                this.f86931n = 0;
                this.f86930m = 0;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void c(int fieldNumber, int value) throws IOException {
            r0(9);
            x0(value);
            R0(fieldNumber, 5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        public int c0() {
            return this.f86920d + Y0();
        }

        int c1() {
            return this.f86931n - this.f86929l;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void e(int fieldNumber, String value) throws IOException {
            int iC0 = c0();
            Q0(value);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(fieldNumber, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void f(int fieldNumber, long value) throws IOException {
            r0(15);
            X0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void h(int fieldNumber, int value) throws IOException {
            r0(15);
            F0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void k(int fieldNumber, long value) throws IOException {
            r0(15);
            N0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void l(int fieldNumber, int value) throws IOException {
            r0(10);
            W0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void n(int fieldNumber, long value) throws IOException {
            r0(13);
            A0(value);
            R0(fieldNumber, 1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void p(int i10, boolean z10) throws IOException {
            r0(6);
            T(z10 ? (byte) 1 : (byte) 0);
            R0(i10, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void r(int fieldNumber) {
            R0(fieldNumber, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void r0(int size) {
            if (c1() < size) {
                a1(size);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void s0(boolean z10) {
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void t(int fieldNumber) {
            R0(fieldNumber, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void x0(int value) {
            byte[] bArr = this.f86926i;
            int i10 = this.f86931n;
            int i11 = i10 - 1;
            this.f86931n = i11;
            bArr[i10] = (byte) ((value >> 24) & 255);
            int i12 = i10 - 2;
            this.f86931n = i12;
            bArr[i11] = (byte) ((value >> 16) & 255);
            int i13 = i10 - 3;
            this.f86931n = i13;
            bArr[i12] = (byte) ((value >> 8) & 255);
            this.f86931n = i10 - 4;
            bArr[i13] = (byte) (value & 255);
        }
    }

    /* JADX INFO: compiled from: BinaryWriter.java */
    private static final class d extends n {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ByteBuffer f86932h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f86933i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f86934j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f86935k;

        d(r alloc, int chunkSize) {
            super(alloc, chunkSize, null);
            c1();
        }

        static boolean Y0() {
            return s4.V();
        }

        private int Z0() {
            return (int) (this.f86935k - this.f86933i);
        }

        private int a1() {
            return (int) (this.f86934j - this.f86935k);
        }

        private static boolean b1() {
            return s4.V();
        }

        private void c1() {
            e1(f0());
        }

        private void d1(int capacity) {
            e1(g0(capacity));
        }

        private void e1(com.google.crypto.tink.shaded.protobuf.d allocatedBuffer) {
            if (!allocatedBuffer.d()) {
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            }
            ByteBuffer byteBufferF = allocatedBuffer.f();
            if (!byteBufferF.isDirect()) {
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            b0();
            this.f86919c.addFirst(allocatedBuffer);
            this.f86932h = byteBufferF;
            byteBufferF.limit(byteBufferF.capacity());
            this.f86932h.position(0);
            long jK = s4.k(this.f86932h);
            this.f86933i = jK;
            long jLimit = jK + ((long) (this.f86932h.limit() - 1));
            this.f86934j = jLimit;
            this.f86935k = jLimit;
        }

        private int f1() {
            return Z0() + 1;
        }

        private void g1(int value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (value >>> 28));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) (((value >>> 21) & 127) | 128));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) (((value >>> 14) & 127) | 128));
            long j13 = this.f86935k;
            this.f86935k = j13 - 1;
            s4.e0(j13, (byte) (((value >>> 7) & 127) | 128));
            long j14 = this.f86935k;
            this.f86935k = j14 - 1;
            s4.e0(j14, (byte) ((value & 127) | 128));
        }

        private void h1(int value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (value >>> 21));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) (((value >>> 14) & 127) | 128));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) (((value >>> 7) & 127) | 128));
            long j13 = this.f86935k;
            this.f86935k = j13 - 1;
            s4.e0(j13, (byte) ((value & 127) | 128));
        }

        private void i1(int value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) value);
        }

        private void j1(int value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (value >>> 14));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) (((value >>> 7) & 127) | 128));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) ((value & 127) | 128));
        }

        private void k1(int value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (value >>> 7));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) ((value & 127) | 128));
        }

        private void l1(long value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (value >>> 49));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) (((value >>> 42) & 127) | 128));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) (((value >>> 35) & 127) | 128));
            long j13 = this.f86935k;
            this.f86935k = j13 - 1;
            s4.e0(j13, (byte) (((value >>> 28) & 127) | 128));
            long j14 = this.f86935k;
            this.f86935k = j14 - 1;
            s4.e0(j14, (byte) (((value >>> 21) & 127) | 128));
            long j15 = this.f86935k;
            this.f86935k = j15 - 1;
            s4.e0(j15, (byte) (((value >>> 14) & 127) | 128));
            long j16 = this.f86935k;
            this.f86935k = j16 - 1;
            s4.e0(j16, (byte) (((value >>> 7) & 127) | 128));
            long j17 = this.f86935k;
            this.f86935k = j17 - 1;
            s4.e0(j17, (byte) ((value & 127) | 128));
        }

        private void m1(long value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (value >>> 28));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) (((value >>> 21) & 127) | 128));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) (((value >>> 14) & 127) | 128));
            long j13 = this.f86935k;
            this.f86935k = j13 - 1;
            s4.e0(j13, (byte) (((value >>> 7) & 127) | 128));
            long j14 = this.f86935k;
            this.f86935k = j14 - 1;
            s4.e0(j14, (byte) ((value & 127) | 128));
        }

        private void n1(long value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (value >>> 21));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) (((value >>> 14) & 127) | 128));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) (((value >>> 7) & 127) | 128));
            long j13 = this.f86935k;
            this.f86935k = j13 - 1;
            s4.e0(j13, (byte) ((value & 127) | 128));
        }

        private void o1(long value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (value >>> 56));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) (((value >>> 49) & 127) | 128));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) (((value >>> 42) & 127) | 128));
            long j13 = this.f86935k;
            this.f86935k = j13 - 1;
            s4.e0(j13, (byte) (((value >>> 35) & 127) | 128));
            long j14 = this.f86935k;
            this.f86935k = j14 - 1;
            s4.e0(j14, (byte) (((value >>> 28) & 127) | 128));
            long j15 = this.f86935k;
            this.f86935k = j15 - 1;
            s4.e0(j15, (byte) (((value >>> 21) & 127) | 128));
            long j16 = this.f86935k;
            this.f86935k = j16 - 1;
            s4.e0(j16, (byte) (((value >>> 14) & 127) | 128));
            long j17 = this.f86935k;
            this.f86935k = j17 - 1;
            s4.e0(j17, (byte) (((value >>> 7) & 127) | 128));
            long j18 = this.f86935k;
            this.f86935k = j18 - 1;
            s4.e0(j18, (byte) ((value & 127) | 128));
        }

        private void p1(long value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) value);
        }

        private void q1(long value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (value >>> 42));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) (((value >>> 35) & 127) | 128));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) (((value >>> 28) & 127) | 128));
            long j13 = this.f86935k;
            this.f86935k = j13 - 1;
            s4.e0(j13, (byte) (((value >>> 21) & 127) | 128));
            long j14 = this.f86935k;
            this.f86935k = j14 - 1;
            s4.e0(j14, (byte) (((value >>> 14) & 127) | 128));
            long j15 = this.f86935k;
            this.f86935k = j15 - 1;
            s4.e0(j15, (byte) (((value >>> 7) & 127) | 128));
            long j16 = this.f86935k;
            this.f86935k = j16 - 1;
            s4.e0(j16, (byte) ((value & 127) | 128));
        }

        private void r1(long value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (value >>> 35));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) (((value >>> 28) & 127) | 128));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) (((value >>> 21) & 127) | 128));
            long j13 = this.f86935k;
            this.f86935k = j13 - 1;
            s4.e0(j13, (byte) (((value >>> 14) & 127) | 128));
            long j14 = this.f86935k;
            this.f86935k = j14 - 1;
            s4.e0(j14, (byte) (((value >>> 7) & 127) | 128));
            long j15 = this.f86935k;
            this.f86935k = j15 - 1;
            s4.e0(j15, (byte) ((value & 127) | 128));
        }

        private void s1(long value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (value >>> 63));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) (((value >>> 56) & 127) | 128));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) (((value >>> 49) & 127) | 128));
            long j13 = this.f86935k;
            this.f86935k = j13 - 1;
            s4.e0(j13, (byte) (((value >>> 42) & 127) | 128));
            long j14 = this.f86935k;
            this.f86935k = j14 - 1;
            s4.e0(j14, (byte) (((value >>> 35) & 127) | 128));
            long j15 = this.f86935k;
            this.f86935k = j15 - 1;
            s4.e0(j15, (byte) (((value >>> 28) & 127) | 128));
            long j16 = this.f86935k;
            this.f86935k = j16 - 1;
            s4.e0(j16, (byte) (((value >>> 21) & 127) | 128));
            long j17 = this.f86935k;
            this.f86935k = j17 - 1;
            s4.e0(j17, (byte) (((value >>> 14) & 127) | 128));
            long j18 = this.f86935k;
            this.f86935k = j18 - 1;
            s4.e0(j18, (byte) (((value >>> 7) & 127) | 128));
            long j19 = this.f86935k;
            this.f86935k = j19 - 1;
            s4.e0(j19, (byte) ((value & 127) | 128));
        }

        private void t1(long value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (((int) value) >>> 14));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) (((value >>> 7) & 127) | 128));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) ((value & 127) | 128));
        }

        private void u1(long value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (value >>> 7));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) ((((int) value) & 127) | 128));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void A0(long value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) (((int) (value >> 56)) & 255));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) (((int) (value >> 48)) & 255));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) (((int) (value >> 40)) & 255));
            long j13 = this.f86935k;
            this.f86935k = j13 - 1;
            s4.e0(j13, (byte) (((int) (value >> 32)) & 255));
            long j14 = this.f86935k;
            this.f86935k = j14 - 1;
            s4.e0(j14, (byte) (((int) (value >> 24)) & 255));
            long j15 = this.f86935k;
            this.f86935k = j15 - 1;
            s4.e0(j15, (byte) (((int) (value >> 16)) & 255));
            long j16 = this.f86935k;
            this.f86935k = j16 - 1;
            s4.e0(j16, (byte) (((int) (value >> 8)) & 255));
            long j17 = this.f86935k;
            this.f86935k = j17 - 1;
            s4.e0(j17, (byte) (((int) value) & 255));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void E(int fieldNumber, Object value) throws IOException {
            int iC0 = c0();
            i3.a().k(value, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(fieldNumber, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void F0(int value) {
            if (value >= 0) {
                W0(value);
            } else {
                X0(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void I(int fieldNumber, Object value) throws IOException {
            R0(fieldNumber, 4);
            i3.a().k(value, this);
            R0(fieldNumber, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void K0(int value) {
            W0(CodedOutputStream.c1(value));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void M(int fieldNumber, int value) {
            r0(10);
            K0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void N0(long value) {
            X0(CodedOutputStream.d1(value));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void O(int fieldNumber, Object value, o3 schema) throws IOException {
            R0(fieldNumber, 4);
            schema.h(value, this);
            R0(fieldNumber, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void Q(int fieldNumber, Object value, o3 schema) throws IOException {
            int iC0 = c0();
            schema.h(value, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(fieldNumber, 2);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
        @Override // com.google.crypto.tink.shaded.protobuf.n
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void Q0(String in) {
            char cCharAt;
            r0(in.length());
            int length = in.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt = in.charAt(length)) >= 128) {
                    break;
                }
                long j10 = this.f86935k;
                this.f86935k = j10 - 1;
                s4.e0(j10, (byte) cCharAt);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt2 = in.charAt(length);
                if (cCharAt2 < 128) {
                    long j11 = this.f86935k;
                    if (j11 >= this.f86933i) {
                        this.f86935k = j11 - 1;
                        s4.e0(j11, (byte) cCharAt2);
                    } else if (cCharAt2 < 2048) {
                        long j12 = this.f86935k;
                        if (j12 > this.f86933i) {
                            this.f86935k = j12 - 1;
                            s4.e0(j12, (byte) ((cCharAt2 & '?') | 128));
                            long j13 = this.f86935k;
                            this.f86935k = j13 - 1;
                            s4.e0(j13, (byte) ((cCharAt2 >>> 6) | 960));
                        } else if (cCharAt2 < 55296 || 57343 < cCharAt2) {
                            long j14 = this.f86935k;
                            if (j14 > this.f86933i + 1) {
                                this.f86935k = j14 - 1;
                                s4.e0(j14, (byte) ((cCharAt2 & '?') | 128));
                                long j15 = this.f86935k;
                                this.f86935k = j15 - 1;
                                s4.e0(j15, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                                long j16 = this.f86935k;
                                this.f86935k = j16 - 1;
                                s4.e0(j16, (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h));
                            } else {
                                if (this.f86935k > this.f86933i + 2) {
                                    if (length != 0) {
                                        char cCharAt3 = in.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                            long j17 = this.f86935k;
                                            this.f86935k = j17 - 1;
                                            s4.e0(j17, (byte) ((codePoint & 63) | 128));
                                            long j18 = this.f86935k;
                                            this.f86935k = j18 - 1;
                                            s4.e0(j18, (byte) (((codePoint >>> 6) & 63) | 128));
                                            long j19 = this.f86935k;
                                            this.f86935k = j19 - 1;
                                            s4.e0(j19, (byte) (((codePoint >>> 12) & 63) | 128));
                                            long j20 = this.f86935k;
                                            this.f86935k = j20 - 1;
                                            s4.e0(j20, (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A));
                                        }
                                    }
                                    throw new t4.d(length - 1, length);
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

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void R0(int fieldNumber, int wireType) {
            W0((fieldNumber << 3) | wireType);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void S(int fieldNumber, u value) {
            try {
                value.L0(this);
                r0(10);
                W0(value.size());
                R0(fieldNumber, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void T(byte value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void U(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (f1() < iRemaining) {
                d1(iRemaining);
            }
            this.f86935k -= (long) iRemaining;
            this.f86932h.position(Z0() + 1);
            this.f86932h.put(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void V(byte[] value, int offset, int length) {
            if (f1() < length) {
                d1(length);
            }
            this.f86935k -= (long) length;
            this.f86932h.position(Z0() + 1);
            this.f86932h.put(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void W(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (f1() < iRemaining) {
                this.f86920d += iRemaining;
                this.f86919c.addFirst(com.google.crypto.tink.shaded.protobuf.d.j(value));
                c1();
            } else {
                this.f86935k -= (long) iRemaining;
                this.f86932h.position(Z0() + 1);
                this.f86932h.put(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void W0(int value) {
            if ((value & androidx.work.z0.f65976n) == 0) {
                i1(value);
                return;
            }
            if ((value & (-16384)) == 0) {
                k1(value);
                return;
            }
            if (((-2097152) & value) == 0) {
                j1(value);
            } else if (((-268435456) & value) == 0) {
                h1(value);
            } else {
                g1(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void X(byte[] value, int offset, int length) {
            if (f1() < length) {
                this.f86920d += length;
                this.f86919c.addFirst(com.google.crypto.tink.shaded.protobuf.d.l(value, offset, length));
                c1();
            } else {
                this.f86935k -= (long) length;
                this.f86932h.position(Z0() + 1);
                this.f86932h.put(value, offset, length);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void X0(long value) {
            switch (n.a0(value)) {
                case 1:
                    p1(value);
                    break;
                case 2:
                    u1(value);
                    break;
                case 3:
                    t1(value);
                    break;
                case 4:
                    n1(value);
                    break;
                case 5:
                    m1(value);
                    break;
                case 6:
                    r1(value);
                    break;
                case 7:
                    q1(value);
                    break;
                case 8:
                    l1(value);
                    break;
                case 9:
                    o1(value);
                    break;
                case 10:
                    s1(value);
                    break;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void b0() {
            if (this.f86932h != null) {
                this.f86920d += a1();
                this.f86932h.position(Z0() + 1);
                this.f86932h = null;
                this.f86935k = 0L;
                this.f86934j = 0L;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void c(int fieldNumber, int value) {
            r0(9);
            x0(value);
            R0(fieldNumber, 5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        public int c0() {
            return this.f86920d + a1();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void e(int fieldNumber, String value) {
            int iC0 = c0();
            Q0(value);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(fieldNumber, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void f(int fieldNumber, long value) {
            r0(15);
            X0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void h(int fieldNumber, int value) {
            r0(15);
            F0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void k(int fieldNumber, long value) {
            r0(15);
            N0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void l(int fieldNumber, int value) {
            r0(10);
            W0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void n(int fieldNumber, long value) {
            r0(13);
            A0(value);
            R0(fieldNumber, 1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void p(int i10, boolean z10) {
            r0(6);
            T(z10 ? (byte) 1 : (byte) 0);
            R0(i10, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        @Deprecated
        public void r(int fieldNumber) {
            R0(fieldNumber, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void r0(int size) {
            if (f1() < size) {
                d1(size);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void s0(boolean z10) {
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        @Deprecated
        public void t(int fieldNumber) {
            R0(fieldNumber, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void x0(int value) {
            long j10 = this.f86935k;
            this.f86935k = j10 - 1;
            s4.e0(j10, (byte) ((value >> 24) & 255));
            long j11 = this.f86935k;
            this.f86935k = j11 - 1;
            s4.e0(j11, (byte) ((value >> 16) & 255));
            long j12 = this.f86935k;
            this.f86935k = j12 - 1;
            s4.e0(j12, (byte) ((value >> 8) & 255));
            long j13 = this.f86935k;
            this.f86935k = j13 - 1;
            s4.e0(j13, (byte) (value & 255));
        }
    }

    /* JADX INFO: compiled from: BinaryWriter.java */
    private static final class e extends n {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private com.google.crypto.tink.shaded.protobuf.d f86936h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private byte[] f86937i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f86938j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f86939k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f86940l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f86941m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f86942n;

        e(r alloc, int chunkSize) {
            super(alloc, chunkSize, null);
            b1();
        }

        private int Y0() {
            return (int) this.f86942n;
        }

        static boolean a1() {
            return s4.U();
        }

        private void b1() {
            d1(j0());
        }

        private void c1(int capacity) {
            d1(k0(capacity));
        }

        private void d1(com.google.crypto.tink.shaded.protobuf.d allocatedBuffer) {
            if (!allocatedBuffer.c()) {
                throw new RuntimeException("Allocator returned non-heap buffer");
            }
            b0();
            this.f86919c.addFirst(allocatedBuffer);
            this.f86936h = allocatedBuffer;
            this.f86937i = allocatedBuffer.a();
            long jB = allocatedBuffer.b();
            this.f86939k = ((long) allocatedBuffer.e()) + jB;
            long jG = jB + ((long) allocatedBuffer.g());
            this.f86938j = jG;
            this.f86940l = jG - 1;
            long j10 = this.f86939k - 1;
            this.f86941m = j10;
            this.f86942n = j10;
        }

        private void f1(int value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (value >>> 28));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr4 = this.f86937i;
            long j13 = this.f86942n;
            this.f86942n = j13 - 1;
            s4.g0(bArr4, j13, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr5 = this.f86937i;
            long j14 = this.f86942n;
            this.f86942n = j14 - 1;
            s4.g0(bArr5, j14, (byte) ((value & 127) | 128));
        }

        private void g1(int value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (value >>> 21));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr4 = this.f86937i;
            long j13 = this.f86942n;
            this.f86942n = j13 - 1;
            s4.g0(bArr4, j13, (byte) ((value & 127) | 128));
        }

        private void h1(int value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) value);
        }

        private void i1(int value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (value >>> 14));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) ((value & 127) | 128));
        }

        private void j1(int value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (value >>> 7));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) ((value & 127) | 128));
        }

        private void k1(long value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (value >>> 49));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) (((value >>> 42) & 127) | 128));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) (((value >>> 35) & 127) | 128));
            byte[] bArr4 = this.f86937i;
            long j13 = this.f86942n;
            this.f86942n = j13 - 1;
            s4.g0(bArr4, j13, (byte) (((value >>> 28) & 127) | 128));
            byte[] bArr5 = this.f86937i;
            long j14 = this.f86942n;
            this.f86942n = j14 - 1;
            s4.g0(bArr5, j14, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr6 = this.f86937i;
            long j15 = this.f86942n;
            this.f86942n = j15 - 1;
            s4.g0(bArr6, j15, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr7 = this.f86937i;
            long j16 = this.f86942n;
            this.f86942n = j16 - 1;
            s4.g0(bArr7, j16, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr8 = this.f86937i;
            long j17 = this.f86942n;
            this.f86942n = j17 - 1;
            s4.g0(bArr8, j17, (byte) ((value & 127) | 128));
        }

        private void l1(long value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (value >>> 28));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr4 = this.f86937i;
            long j13 = this.f86942n;
            this.f86942n = j13 - 1;
            s4.g0(bArr4, j13, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr5 = this.f86937i;
            long j14 = this.f86942n;
            this.f86942n = j14 - 1;
            s4.g0(bArr5, j14, (byte) ((value & 127) | 128));
        }

        private void m1(long value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (value >>> 21));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr4 = this.f86937i;
            long j13 = this.f86942n;
            this.f86942n = j13 - 1;
            s4.g0(bArr4, j13, (byte) ((value & 127) | 128));
        }

        private void n1(long value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (value >>> 56));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) (((value >>> 49) & 127) | 128));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) (((value >>> 42) & 127) | 128));
            byte[] bArr4 = this.f86937i;
            long j13 = this.f86942n;
            this.f86942n = j13 - 1;
            s4.g0(bArr4, j13, (byte) (((value >>> 35) & 127) | 128));
            byte[] bArr5 = this.f86937i;
            long j14 = this.f86942n;
            this.f86942n = j14 - 1;
            s4.g0(bArr5, j14, (byte) (((value >>> 28) & 127) | 128));
            byte[] bArr6 = this.f86937i;
            long j15 = this.f86942n;
            this.f86942n = j15 - 1;
            s4.g0(bArr6, j15, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr7 = this.f86937i;
            long j16 = this.f86942n;
            this.f86942n = j16 - 1;
            s4.g0(bArr7, j16, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr8 = this.f86937i;
            long j17 = this.f86942n;
            this.f86942n = j17 - 1;
            s4.g0(bArr8, j17, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr9 = this.f86937i;
            long j18 = this.f86942n;
            this.f86942n = j18 - 1;
            s4.g0(bArr9, j18, (byte) ((value & 127) | 128));
        }

        private void o1(long value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) value);
        }

        private void p1(long value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (value >>> 42));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) (((value >>> 35) & 127) | 128));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) (((value >>> 28) & 127) | 128));
            byte[] bArr4 = this.f86937i;
            long j13 = this.f86942n;
            this.f86942n = j13 - 1;
            s4.g0(bArr4, j13, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr5 = this.f86937i;
            long j14 = this.f86942n;
            this.f86942n = j14 - 1;
            s4.g0(bArr5, j14, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr6 = this.f86937i;
            long j15 = this.f86942n;
            this.f86942n = j15 - 1;
            s4.g0(bArr6, j15, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr7 = this.f86937i;
            long j16 = this.f86942n;
            this.f86942n = j16 - 1;
            s4.g0(bArr7, j16, (byte) ((value & 127) | 128));
        }

        private void q1(long value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (value >>> 35));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) (((value >>> 28) & 127) | 128));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr4 = this.f86937i;
            long j13 = this.f86942n;
            this.f86942n = j13 - 1;
            s4.g0(bArr4, j13, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr5 = this.f86937i;
            long j14 = this.f86942n;
            this.f86942n = j14 - 1;
            s4.g0(bArr5, j14, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr6 = this.f86937i;
            long j15 = this.f86942n;
            this.f86942n = j15 - 1;
            s4.g0(bArr6, j15, (byte) ((value & 127) | 128));
        }

        private void r1(long value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (value >>> 63));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) (((value >>> 56) & 127) | 128));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) (((value >>> 49) & 127) | 128));
            byte[] bArr4 = this.f86937i;
            long j13 = this.f86942n;
            this.f86942n = j13 - 1;
            s4.g0(bArr4, j13, (byte) (((value >>> 42) & 127) | 128));
            byte[] bArr5 = this.f86937i;
            long j14 = this.f86942n;
            this.f86942n = j14 - 1;
            s4.g0(bArr5, j14, (byte) (((value >>> 35) & 127) | 128));
            byte[] bArr6 = this.f86937i;
            long j15 = this.f86942n;
            this.f86942n = j15 - 1;
            s4.g0(bArr6, j15, (byte) (((value >>> 28) & 127) | 128));
            byte[] bArr7 = this.f86937i;
            long j16 = this.f86942n;
            this.f86942n = j16 - 1;
            s4.g0(bArr7, j16, (byte) (((value >>> 21) & 127) | 128));
            byte[] bArr8 = this.f86937i;
            long j17 = this.f86942n;
            this.f86942n = j17 - 1;
            s4.g0(bArr8, j17, (byte) (((value >>> 14) & 127) | 128));
            byte[] bArr9 = this.f86937i;
            long j18 = this.f86942n;
            this.f86942n = j18 - 1;
            s4.g0(bArr9, j18, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr10 = this.f86937i;
            long j19 = this.f86942n;
            this.f86942n = j19 - 1;
            s4.g0(bArr10, j19, (byte) ((value & 127) | 128));
        }

        private void s1(long value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (((int) value) >>> 14));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) (((value >>> 7) & 127) | 128));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) ((value & 127) | 128));
        }

        private void t1(long value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (value >>> 7));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) ((((int) value) & 127) | 128));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void A0(long value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) (((int) (value >> 56)) & 255));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) (((int) (value >> 48)) & 255));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) (((int) (value >> 40)) & 255));
            byte[] bArr4 = this.f86937i;
            long j13 = this.f86942n;
            this.f86942n = j13 - 1;
            s4.g0(bArr4, j13, (byte) (((int) (value >> 32)) & 255));
            byte[] bArr5 = this.f86937i;
            long j14 = this.f86942n;
            this.f86942n = j14 - 1;
            s4.g0(bArr5, j14, (byte) (((int) (value >> 24)) & 255));
            byte[] bArr6 = this.f86937i;
            long j15 = this.f86942n;
            this.f86942n = j15 - 1;
            s4.g0(bArr6, j15, (byte) (((int) (value >> 16)) & 255));
            byte[] bArr7 = this.f86937i;
            long j16 = this.f86942n;
            this.f86942n = j16 - 1;
            s4.g0(bArr7, j16, (byte) (((int) (value >> 8)) & 255));
            byte[] bArr8 = this.f86937i;
            long j17 = this.f86942n;
            this.f86942n = j17 - 1;
            s4.g0(bArr8, j17, (byte) (((int) value) & 255));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void E(int fieldNumber, Object value) throws IOException {
            int iC0 = c0();
            i3.a().k(value, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(fieldNumber, 2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void F0(int value) {
            if (value >= 0) {
                W0(value);
            } else {
                X0(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void I(int fieldNumber, Object value) throws IOException {
            R0(fieldNumber, 4);
            i3.a().k(value, this);
            R0(fieldNumber, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void K0(int value) {
            W0(CodedOutputStream.c1(value));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void M(int fieldNumber, int value) {
            r0(10);
            K0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void N0(long value) {
            X0(CodedOutputStream.d1(value));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void O(int fieldNumber, Object value, o3 schema) throws IOException {
            R0(fieldNumber, 4);
            schema.h(value, this);
            R0(fieldNumber, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void Q(int fieldNumber, Object value, o3 schema) throws IOException {
            int iC0 = c0();
            schema.h(value, this);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(fieldNumber, 2);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00b6  */
        @Override // com.google.crypto.tink.shaded.protobuf.n
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void Q0(String in) {
            char cCharAt;
            r0(in.length());
            int length = in.length();
            while (true) {
                length--;
                if (length < 0 || (cCharAt = in.charAt(length)) >= 128) {
                    break;
                }
                byte[] bArr = this.f86937i;
                long j10 = this.f86942n;
                this.f86942n = j10 - 1;
                s4.g0(bArr, j10, (byte) cCharAt);
            }
            if (length == -1) {
                return;
            }
            while (length >= 0) {
                char cCharAt2 = in.charAt(length);
                if (cCharAt2 < 128) {
                    long j11 = this.f86942n;
                    if (j11 > this.f86940l) {
                        byte[] bArr2 = this.f86937i;
                        this.f86942n = j11 - 1;
                        s4.g0(bArr2, j11, (byte) cCharAt2);
                    } else if (cCharAt2 < 2048) {
                        long j12 = this.f86942n;
                        if (j12 > this.f86938j) {
                            byte[] bArr3 = this.f86937i;
                            this.f86942n = j12 - 1;
                            s4.g0(bArr3, j12, (byte) ((cCharAt2 & '?') | 128));
                            byte[] bArr4 = this.f86937i;
                            long j13 = this.f86942n;
                            this.f86942n = j13 - 1;
                            s4.g0(bArr4, j13, (byte) ((cCharAt2 >>> 6) | 960));
                        } else if (cCharAt2 < 55296 || 57343 < cCharAt2) {
                            long j14 = this.f86942n;
                            if (j14 > this.f86938j + 1) {
                                byte[] bArr5 = this.f86937i;
                                this.f86942n = j14 - 1;
                                s4.g0(bArr5, j14, (byte) ((cCharAt2 & '?') | 128));
                                byte[] bArr6 = this.f86937i;
                                long j15 = this.f86942n;
                                this.f86942n = j15 - 1;
                                s4.g0(bArr6, j15, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                                byte[] bArr7 = this.f86937i;
                                long j16 = this.f86942n;
                                this.f86942n = j16 - 1;
                                s4.g0(bArr7, j16, (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h));
                            } else {
                                if (this.f86942n > this.f86938j + 2) {
                                    if (length != 0) {
                                        char cCharAt3 = in.charAt(length - 1);
                                        if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                            length--;
                                            int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                            byte[] bArr8 = this.f86937i;
                                            long j17 = this.f86942n;
                                            this.f86942n = j17 - 1;
                                            s4.g0(bArr8, j17, (byte) ((codePoint & 63) | 128));
                                            byte[] bArr9 = this.f86937i;
                                            long j18 = this.f86942n;
                                            this.f86942n = j18 - 1;
                                            s4.g0(bArr9, j18, (byte) (((codePoint >>> 6) & 63) | 128));
                                            byte[] bArr10 = this.f86937i;
                                            long j19 = this.f86942n;
                                            this.f86942n = j19 - 1;
                                            s4.g0(bArr10, j19, (byte) (((codePoint >>> 12) & 63) | 128));
                                            byte[] bArr11 = this.f86937i;
                                            long j20 = this.f86942n;
                                            this.f86942n = j20 - 1;
                                            s4.g0(bArr11, j20, (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A));
                                        }
                                    }
                                    throw new t4.d(length - 1, length);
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

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void R0(int fieldNumber, int wireType) {
            W0((fieldNumber << 3) | wireType);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void S(int fieldNumber, u value) {
            try {
                value.L0(this);
                r0(10);
                W0(value.size());
                R0(fieldNumber, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void T(byte value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void U(ByteBuffer value) {
            int iRemaining = value.remaining();
            r0(iRemaining);
            long j10 = this.f86942n - ((long) iRemaining);
            this.f86942n = j10;
            value.get(this.f86937i, ((int) j10) + 1, iRemaining);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void V(byte[] value, int offset, int length) {
            if (offset < 0 || offset + length > value.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(value.length), Integer.valueOf(offset), Integer.valueOf(length)));
            }
            r0(length);
            long j10 = this.f86942n - ((long) length);
            this.f86942n = j10;
            System.arraycopy(value, offset, this.f86937i, ((int) j10) + 1, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void W(ByteBuffer value) {
            int iRemaining = value.remaining();
            if (e1() < iRemaining) {
                this.f86920d += iRemaining;
                this.f86919c.addFirst(com.google.crypto.tink.shaded.protobuf.d.j(value));
                b1();
            }
            long j10 = this.f86942n - ((long) iRemaining);
            this.f86942n = j10;
            value.get(this.f86937i, ((int) j10) + 1, iRemaining);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void W0(int value) {
            if ((value & androidx.work.z0.f65976n) == 0) {
                h1(value);
                return;
            }
            if ((value & (-16384)) == 0) {
                j1(value);
                return;
            }
            if (((-2097152) & value) == 0) {
                i1(value);
            } else if (((-268435456) & value) == 0) {
                g1(value);
            } else {
                f1(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t
        public void X(byte[] value, int offset, int length) {
            if (offset < 0 || offset + length > value.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(value.length), Integer.valueOf(offset), Integer.valueOf(length)));
            }
            if (e1() < length) {
                this.f86920d += length;
                this.f86919c.addFirst(com.google.crypto.tink.shaded.protobuf.d.l(value, offset, length));
                b1();
            } else {
                long j10 = this.f86942n - ((long) length);
                this.f86942n = j10;
                System.arraycopy(value, offset, this.f86937i, ((int) j10) + 1, length);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void X0(long value) {
            switch (n.a0(value)) {
                case 1:
                    o1(value);
                    break;
                case 2:
                    t1(value);
                    break;
                case 3:
                    s1(value);
                    break;
                case 4:
                    m1(value);
                    break;
                case 5:
                    l1(value);
                    break;
                case 6:
                    q1(value);
                    break;
                case 7:
                    p1(value);
                    break;
                case 8:
                    k1(value);
                    break;
                case 9:
                    n1(value);
                    break;
                case 10:
                    r1(value);
                    break;
            }
        }

        int Z0() {
            return (int) (this.f86941m - this.f86942n);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void b0() {
            if (this.f86936h != null) {
                this.f86920d += Z0();
                com.google.crypto.tink.shaded.protobuf.d dVar = this.f86936h;
                dVar.h((((int) this.f86942n) - dVar.b()) + 1);
                this.f86936h = null;
                this.f86942n = 0L;
                this.f86941m = 0L;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void c(int fieldNumber, int value) {
            r0(9);
            x0(value);
            R0(fieldNumber, 5);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        public int c0() {
            return this.f86920d + Z0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void e(int fieldNumber, String value) {
            int iC0 = c0();
            Q0(value);
            int iC02 = c0() - iC0;
            r0(10);
            W0(iC02);
            R0(fieldNumber, 2);
        }

        int e1() {
            return (int) (this.f86942n - this.f86940l);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void f(int fieldNumber, long value) {
            r0(15);
            X0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void h(int fieldNumber, int value) {
            r0(15);
            F0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void k(int fieldNumber, long value) {
            r0(15);
            N0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void l(int fieldNumber, int value) {
            r0(10);
            W0(value);
            R0(fieldNumber, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void n(int fieldNumber, long value) {
            r0(13);
            A0(value);
            R0(fieldNumber, 1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void p(int i10, boolean z10) {
            r0(6);
            T(z10 ? (byte) 1 : (byte) 0);
            R0(i10, 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void r(int fieldNumber) {
            R0(fieldNumber, 3);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void r0(int size) {
            if (e1() < size) {
                c1(size);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void s0(boolean z10) {
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y4
        public void t(int fieldNumber) {
            R0(fieldNumber, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.n
        void x0(int value) {
            byte[] bArr = this.f86937i;
            long j10 = this.f86942n;
            this.f86942n = j10 - 1;
            s4.g0(bArr, j10, (byte) ((value >> 24) & 255));
            byte[] bArr2 = this.f86937i;
            long j11 = this.f86942n;
            this.f86942n = j11 - 1;
            s4.g0(bArr2, j11, (byte) ((value >> 16) & 255));
            byte[] bArr3 = this.f86937i;
            long j12 = this.f86942n;
            this.f86942n = j12 - 1;
            s4.g0(bArr3, j12, (byte) ((value >> 8) & 255));
            byte[] bArr4 = this.f86937i;
            long j13 = this.f86942n;
            this.f86942n = j13 - 1;
            s4.g0(bArr4, j13, (byte) (value & 255));
        }
    }

    private n(r alloc, int chunkSize) {
        this.f86919c = new ArrayDeque<>(4);
        if (chunkSize <= 0) {
            throw new IllegalArgumentException("chunkSize must be > 0");
        }
        r1.e(alloc, "alloc");
        this.f86917a = alloc;
        this.f86918b = chunkSize;
    }

    private void B0(int fieldNumber, f2 list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                n(fieldNumber, list.getLong(size));
            }
            return;
        }
        r0((list.size() * 8) + 10);
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            A0(list.getLong(size2));
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void C0(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                n(fieldNumber, list.get(size).longValue());
            }
            return;
        }
        r0(androidx.datastore.preferences.protobuf.n.a(list, 8, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            A0(list.get(size2).longValue());
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void D0(int fieldNumber, g1 list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                J(fieldNumber, list.getFloat(size));
            }
            return;
        }
        r0((list.size() * 4) + 10);
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            x0(Float.floatToRawIntBits(list.getFloat(size2)));
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void E0(int fieldNumber, List<Float> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                J(fieldNumber, list.get(size).floatValue());
            }
            return;
        }
        r0(androidx.datastore.preferences.protobuf.n.a(list, 4, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            x0(Float.floatToRawIntBits(list.get(size2).floatValue()));
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void G0(int fieldNumber, q1 list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                h(fieldNumber, list.getInt(size));
            }
            return;
        }
        r0((list.size() * 10) + 10);
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            F0(list.getInt(size2));
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void H0(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                h(fieldNumber, list.get(size).intValue());
            }
            return;
        }
        r0(androidx.datastore.preferences.protobuf.n.a(list, 10, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            F0(list.get(size2).intValue());
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void I0(int fieldNumber, Object value) throws IOException {
        if (value instanceof String) {
            e(fieldNumber, (String) value);
        } else {
            S(fieldNumber, (u) value);
        }
    }

    static final void J0(y4 writer, int fieldNumber, w4.b fieldType, Object object) throws IOException {
        switch (a.f86921a[fieldType.ordinal()]) {
            case 1:
                writer.p(fieldNumber, ((Boolean) object).booleanValue());
                return;
            case 2:
                writer.c(fieldNumber, ((Integer) object).intValue());
                return;
            case 3:
                writer.n(fieldNumber, ((Long) object).longValue());
                return;
            case 4:
                writer.h(fieldNumber, ((Integer) object).intValue());
                return;
            case 5:
                writer.F(fieldNumber, ((Long) object).longValue());
                return;
            case 6:
                writer.q(fieldNumber, ((Integer) object).intValue());
                return;
            case 7:
                writer.y(fieldNumber, ((Long) object).longValue());
                return;
            case 8:
                writer.M(fieldNumber, ((Integer) object).intValue());
                return;
            case 9:
                writer.k(fieldNumber, ((Long) object).longValue());
                return;
            case 10:
                writer.e(fieldNumber, (String) object);
                return;
            case 11:
                writer.l(fieldNumber, ((Integer) object).intValue());
                return;
            case 12:
                writer.f(fieldNumber, ((Long) object).longValue());
                return;
            case 13:
                writer.J(fieldNumber, ((Float) object).floatValue());
                return;
            case 14:
                writer.B(fieldNumber, ((Double) object).doubleValue());
                return;
            case 15:
                writer.E(fieldNumber, object);
                return;
            case 16:
                writer.S(fieldNumber, (u) object);
                return;
            case 17:
                if (object instanceof r1.c) {
                    writer.K(fieldNumber, ((r1.c) object).getNumber());
                    return;
                } else {
                    if (!(object instanceof Integer)) {
                        throw new IllegalArgumentException("Unexpected type for enum in map.");
                    }
                    writer.K(fieldNumber, ((Integer) object).intValue());
                    return;
                }
            default:
                throw new IllegalArgumentException("Unsupported map value type for: " + fieldType);
        }
    }

    private void L0(int fieldNumber, q1 list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                M(fieldNumber, list.getInt(size));
            }
            return;
        }
        r0((list.size() * 5) + 10);
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            K0(list.getInt(size2));
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void M0(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                M(fieldNumber, list.get(size).intValue());
            }
            return;
        }
        r0(androidx.datastore.preferences.protobuf.n.a(list, 5, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            K0(list.get(size2).intValue());
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void O0(int fieldNumber, f2 list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                k(fieldNumber, list.getLong(size));
            }
            return;
        }
        r0((list.size() * 10) + 10);
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            N0(list.getLong(size2));
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void P0(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                k(fieldNumber, list.get(size).longValue());
            }
            return;
        }
        r0(androidx.datastore.preferences.protobuf.n.a(list, 10, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            N0(list.get(size2).longValue());
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void S0(int fieldNumber, q1 list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                l(fieldNumber, list.getInt(size));
            }
            return;
        }
        r0((list.size() * 5) + 10);
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            W0(list.getInt(size2));
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void T0(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                l(fieldNumber, list.get(size).intValue());
            }
            return;
        }
        r0(androidx.datastore.preferences.protobuf.n.a(list, 5, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            W0(list.get(size2).intValue());
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void U0(int fieldNumber, f2 list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                f(fieldNumber, list.getLong(size));
            }
            return;
        }
        r0((list.size() * 10) + 10);
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            X0(list.getLong(size2));
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void V0(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                f(fieldNumber, list.get(size).longValue());
            }
            return;
        }
        r0(androidx.datastore.preferences.protobuf.n.a(list, 10, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            X0(list.get(size2).longValue());
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte a0(long value) {
        byte b10;
        if (((-128) & value) == 0) {
            return (byte) 1;
        }
        if (value < 0) {
            return (byte) 10;
        }
        if (((-34359738368L) & value) != 0) {
            b10 = (byte) 6;
            value >>>= 28;
        } else {
            b10 = 2;
        }
        if (((-2097152) & value) != 0) {
            b10 = (byte) (b10 + 2);
            value >>>= 14;
        }
        return (value & (-16384)) != 0 ? (byte) (b10 + 1) : b10;
    }

    static boolean d0() {
        return s4.V();
    }

    static boolean e0() {
        return s4.U();
    }

    public static n h0(r alloc) {
        return i0(alloc, 4096);
    }

    public static n i0(r alloc, int chunkSize) {
        return s4.V() ? p0(alloc, chunkSize) : new b(alloc, chunkSize);
    }

    public static n l0(r alloc) {
        return m0(alloc, 4096);
    }

    public static n m0(r alloc, int chunkSize) {
        return s4.U() ? q0(alloc, chunkSize) : new c(alloc, chunkSize);
    }

    static n n0(r alloc, int chunkSize) {
        return new b(alloc, chunkSize);
    }

    static n o0(r alloc, int chunkSize) {
        return new c(alloc, chunkSize);
    }

    static n p0(r alloc, int chunkSize) {
        if (s4.V()) {
            return new d(alloc, chunkSize);
        }
        throw new UnsupportedOperationException("Unsafe operations not supported");
    }

    static n q0(r alloc, int chunkSize) {
        if (s4.U()) {
            return new e(alloc, chunkSize);
        }
        throw new UnsupportedOperationException("Unsafe operations not supported");
    }

    private void t0(int fieldNumber, q list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                p(fieldNumber, list.getBoolean(size));
            }
            return;
        }
        r0(list.size() + 10);
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            s0(list.getBoolean(size2));
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void u0(int fieldNumber, List<Boolean> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                p(fieldNumber, list.get(size).booleanValue());
            }
            return;
        }
        r0(list.size() + 10);
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            s0(list.get(size2).booleanValue());
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void v0(int fieldNumber, e0 list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                B(fieldNumber, list.getDouble(size));
            }
            return;
        }
        r0((list.size() * 8) + 10);
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            A0(Double.doubleToRawLongBits(list.getDouble(size2)));
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void w0(int fieldNumber, List<Double> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                B(fieldNumber, list.get(size).doubleValue());
            }
            return;
        }
        r0(androidx.datastore.preferences.protobuf.n.a(list, 8, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            A0(Double.doubleToRawLongBits(list.get(size2).doubleValue()));
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void y0(int fieldNumber, q1 list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c(fieldNumber, list.getInt(size));
            }
            return;
        }
        r0((list.size() * 4) + 10);
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            x0(list.getInt(size2));
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    private void z0(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (!packed) {
            for (int size = list.size() - 1; size >= 0; size--) {
                c(fieldNumber, list.get(size).intValue());
            }
            return;
        }
        r0(androidx.datastore.preferences.protobuf.n.a(list, 4, 10));
        int iC0 = c0();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            x0(list.get(size2).intValue());
        }
        W0(c0() - iC0);
        R0(fieldNumber, 2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void A(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        g(fieldNumber, list, packed);
    }

    abstract void A0(long value);

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void B(int fieldNumber, double value) throws IOException {
        n(fieldNumber, Double.doubleToRawLongBits(value));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void C(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        s(fieldNumber, list, packed);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final y4.a D() {
        return y4.a.DESCENDING;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void F(int fieldNumber, long value) throws IOException {
        f(fieldNumber, value);
    }

    abstract void F0(int value);

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void G(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        i(fieldNumber, list, packed);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void H(int fieldNumber, List<Boolean> list, boolean packed) throws IOException {
        if (list instanceof q) {
            t0(fieldNumber, (q) list, packed);
        } else {
            u0(fieldNumber, list, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void J(int fieldNumber, float value) throws IOException {
        c(fieldNumber, Float.floatToRawIntBits(value));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void K(int fieldNumber, int value) throws IOException {
        h(fieldNumber, value);
    }

    abstract void K0(int value);

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void L(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        m(fieldNumber, list, packed);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public <K, V> void N(int fieldNumber, h2.b<K, V> metadata, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            int iC0 = c0();
            J0(this, 2, metadata.f86848c, entry.getValue());
            J0(this, 1, metadata.f86846a, entry.getKey());
            W0(c0() - iC0);
            R0(fieldNumber, 2);
        }
    }

    abstract void N0(long value);

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void P(int fieldNumber, List<?> list, o3 schema) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            Q(fieldNumber, list.get(size), schema);
        }
    }

    abstract void Q0(String in);

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    @Deprecated
    public final void R(int fieldNumber, List<?> list, o3 schema) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            O(fieldNumber, list.get(size), schema);
        }
    }

    abstract void R0(int fieldNumber, int wireType);

    abstract void W0(int value);

    abstract void X0(long value);

    @x
    public final Queue<com.google.crypto.tink.shaded.protobuf.d> Z() {
        b0();
        return this.f86919c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void a(int fieldNumber, List<Float> list, boolean packed) throws IOException {
        if (list instanceof g1) {
            D0(fieldNumber, (g1) list, packed);
        } else {
            E0(fieldNumber, list, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void b(int fieldNumber, Object value) throws IOException {
        R0(1, 4);
        if (value instanceof u) {
            S(3, (u) value);
        } else {
            E(3, value);
        }
        l(2, fieldNumber);
        R0(1, 3);
    }

    abstract void b0();

    public abstract int c0();

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    @Deprecated
    public final void d(int fieldNumber, List<?> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            I(fieldNumber, list.get(size));
        }
    }

    final com.google.crypto.tink.shaded.protobuf.d f0() {
        return this.f86917a.a(this.f86918b);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void g(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (list instanceof q1) {
            G0(fieldNumber, (q1) list, packed);
        } else {
            H0(fieldNumber, list, packed);
        }
    }

    final com.google.crypto.tink.shaded.protobuf.d g0(int capacity) {
        return this.f86917a.a(Math.max(capacity, this.f86918b));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void i(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (list instanceof q1) {
            y0(fieldNumber, (q1) list, packed);
        } else {
            z0(fieldNumber, list, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void j(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (list instanceof q1) {
            S0(fieldNumber, (q1) list, packed);
        } else {
            T0(fieldNumber, list, packed);
        }
    }

    final com.google.crypto.tink.shaded.protobuf.d j0() {
        return this.f86917a.b(this.f86918b);
    }

    final com.google.crypto.tink.shaded.protobuf.d k0(int capacity) {
        return this.f86917a.b(Math.max(capacity, this.f86918b));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void m(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        if (list instanceof f2) {
            U0(fieldNumber, (f2) list, packed);
        } else {
            V0(fieldNumber, list, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void o(int fieldNumber, List<?> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            E(fieldNumber, list.get(size));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void q(int fieldNumber, int value) throws IOException {
        c(fieldNumber, value);
    }

    abstract void r0(int size);

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void s(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        if (list instanceof f2) {
            B0(fieldNumber, (f2) list, packed);
        } else {
            C0(fieldNumber, list, packed);
        }
    }

    abstract void s0(boolean value);

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void u(int fieldNumber, List<Integer> list, boolean packed) throws IOException {
        if (list instanceof q1) {
            L0(fieldNumber, (q1) list, packed);
        } else {
            M0(fieldNumber, list, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void v(int fieldNumber, List<Double> list, boolean packed) throws IOException {
        if (list instanceof e0) {
            v0(fieldNumber, (e0) list, packed);
        } else {
            w0(fieldNumber, list, packed);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void w(int fieldNumber, List<u> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            S(fieldNumber, list.get(size));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void x(int fieldNumber, List<String> list) throws IOException {
        if (!(list instanceof z1)) {
            for (int size = list.size() - 1; size >= 0; size--) {
                e(fieldNumber, list.get(size));
            }
            return;
        }
        z1 z1Var = (z1) list;
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            I0(fieldNumber, z1Var.k0(size2));
        }
    }

    abstract void x0(int value);

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void y(int fieldNumber, long value) throws IOException {
        n(fieldNumber, value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.y4
    public final void z(int fieldNumber, List<Long> list, boolean packed) throws IOException {
        if (list instanceof f2) {
            O0(fieldNumber, (f2) list, packed);
        } else {
            P0(fieldNumber, list, packed);
        }
    }

    /* synthetic */ n(r rVar, int i10, a aVar) {
        this(rVar, i10);
    }
}