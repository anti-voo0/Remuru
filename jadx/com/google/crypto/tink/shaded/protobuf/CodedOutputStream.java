package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.t4;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CodedOutputStream extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f86695c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f86696d = s4.U();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final int f86697e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f86698f = 4096;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b0 f86699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f86700b;

    public static class OutOfSpaceException extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final long f86701a = -6947486886997889499L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f86702b = "CodedOutputStream was writing to a flat byte array and ran out of space.";

        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        OutOfSpaceException(String explanationMessage) {
            super(androidx.camera.camera2.internal.q2.a("CodedOutputStream was writing to a flat byte array and ran out of space.: ", explanationMessage));
        }

        OutOfSpaceException(Throwable cause) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", cause);
        }

        OutOfSpaceException(String explanationMessage, Throwable cause) {
            super(androidx.camera.camera2.internal.q2.a("CodedOutputStream was writing to a flat byte array and ran out of space.: ", explanationMessage), cause);
        }
    }

    private static abstract class b extends CodedOutputStream {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final byte[] f86703g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final int f86704h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f86705i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f86706j;

        b(int bufferSize) {
            super();
            if (bufferSize < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(bufferSize, 20)];
            this.f86703g = bArr;
            this.f86704h = bArr.length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final int f1() {
            return this.f86706j;
        }

        final void j2(byte value) {
            byte[] bArr = this.f86703g;
            int i10 = this.f86705i;
            this.f86705i = i10 + 1;
            bArr[i10] = value;
            this.f86706j++;
        }

        final void k2(int value) {
            byte[] bArr = this.f86703g;
            int i10 = this.f86705i;
            int i11 = i10 + 1;
            this.f86705i = i11;
            bArr[i10] = (byte) (value & 255);
            int i12 = i10 + 2;
            this.f86705i = i12;
            bArr[i11] = (byte) ((value >> 8) & 255);
            int i13 = i10 + 3;
            this.f86705i = i13;
            bArr[i12] = (byte) ((value >> 16) & 255);
            this.f86705i = i10 + 4;
            bArr[i13] = (byte) ((value >> 24) & 255);
            this.f86706j += 4;
        }

        final void l2(long value) {
            byte[] bArr = this.f86703g;
            int i10 = this.f86705i;
            int i11 = i10 + 1;
            this.f86705i = i11;
            bArr[i10] = (byte) (value & 255);
            int i12 = i10 + 2;
            this.f86705i = i12;
            bArr[i11] = (byte) ((value >> 8) & 255);
            int i13 = i10 + 3;
            this.f86705i = i13;
            bArr[i12] = (byte) ((value >> 16) & 255);
            int i14 = i10 + 4;
            this.f86705i = i14;
            bArr[i13] = (byte) (255 & (value >> 24));
            int i15 = i10 + 5;
            this.f86705i = i15;
            bArr[i14] = (byte) (((int) (value >> 32)) & 255);
            int i16 = i10 + 6;
            this.f86705i = i16;
            bArr[i15] = (byte) (((int) (value >> 40)) & 255);
            int i17 = i10 + 7;
            this.f86705i = i17;
            bArr[i16] = (byte) (((int) (value >> 48)) & 255);
            this.f86705i = i10 + 8;
            bArr[i17] = (byte) (((int) (value >> 56)) & 255);
            this.f86706j += 8;
        }

        final void m2(final int value) {
            if (value >= 0) {
                o2(value);
            } else {
                p2(value);
            }
        }

        final void n2(final int fieldNumber, final int wireType) {
            o2((fieldNumber << 3) | wireType);
        }

        final void o2(int value) {
            if (!CodedOutputStream.f86696d) {
                while ((value & androidx.work.z0.f65976n) != 0) {
                    byte[] bArr = this.f86703g;
                    int i10 = this.f86705i;
                    this.f86705i = i10 + 1;
                    bArr[i10] = (byte) ((value | 128) & 255);
                    this.f86706j++;
                    value >>>= 7;
                }
                byte[] bArr2 = this.f86703g;
                int i11 = this.f86705i;
                this.f86705i = i11 + 1;
                bArr2[i11] = (byte) value;
                this.f86706j++;
                return;
            }
            long j10 = this.f86705i;
            while ((value & androidx.work.z0.f65976n) != 0) {
                byte[] bArr3 = this.f86703g;
                int i12 = this.f86705i;
                this.f86705i = i12 + 1;
                s4.g0(bArr3, i12, (byte) ((value | 128) & 255));
                value >>>= 7;
            }
            byte[] bArr4 = this.f86703g;
            int i13 = this.f86705i;
            this.f86705i = i13 + 1;
            s4.g0(bArr4, i13, (byte) value);
            this.f86706j += (int) (((long) this.f86705i) - j10);
        }

        final void p2(long value) {
            if (!CodedOutputStream.f86696d) {
                while ((value & (-128)) != 0) {
                    byte[] bArr = this.f86703g;
                    int i10 = this.f86705i;
                    this.f86705i = i10 + 1;
                    bArr[i10] = (byte) ((((int) value) | 128) & 255);
                    this.f86706j++;
                    value >>>= 7;
                }
                byte[] bArr2 = this.f86703g;
                int i11 = this.f86705i;
                this.f86705i = i11 + 1;
                bArr2[i11] = (byte) value;
                this.f86706j++;
                return;
            }
            long j10 = this.f86705i;
            while ((value & (-128)) != 0) {
                byte[] bArr3 = this.f86703g;
                int i12 = this.f86705i;
                this.f86705i = i12 + 1;
                s4.g0(bArr3, i12, (byte) ((((int) value) | 128) & 255));
                value >>>= 7;
            }
            byte[] bArr4 = this.f86703g;
            int i13 = this.f86705i;
            this.f86705i = i13 + 1;
            s4.g0(bArr4, i13, (byte) value);
            this.f86706j += (int) (((long) this.f86705i) - j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final int r1() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }
    }

    private static class c extends CodedOutputStream {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f86707g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f86708h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f86709i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f86710j;

        c(byte[] buffer, int offset, int length) {
            super();
            if (buffer == null) {
                throw new NullPointerException("buffer");
            }
            int i10 = offset + length;
            if ((offset | length | (buffer.length - i10)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(buffer.length), Integer.valueOf(offset), Integer.valueOf(length)));
            }
            this.f86707g = buffer;
            this.f86708h = offset;
            this.f86710j = offset;
            this.f86709i = i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void C1(int value) throws IOException {
            try {
                byte[] bArr = this.f86707g;
                int i10 = this.f86710j;
                int i11 = i10 + 1;
                this.f86710j = i11;
                bArr[i10] = (byte) (value & 255);
                int i12 = i10 + 2;
                this.f86710j = i12;
                bArr[i11] = (byte) ((value >> 8) & 255);
                int i13 = i10 + 3;
                this.f86710j = i13;
                bArr[i12] = (byte) ((value >> 16) & 255);
                this.f86710j = i10 + 4;
                bArr[i13] = (byte) ((value >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f86710j), Integer.valueOf(this.f86709i), 1), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void D1(long value) throws IOException {
            try {
                byte[] bArr = this.f86707g;
                int i10 = this.f86710j;
                int i11 = i10 + 1;
                this.f86710j = i11;
                bArr[i10] = (byte) (((int) value) & 255);
                int i12 = i10 + 2;
                this.f86710j = i12;
                bArr[i11] = (byte) (((int) (value >> 8)) & 255);
                int i13 = i10 + 3;
                this.f86710j = i13;
                bArr[i12] = (byte) (((int) (value >> 16)) & 255);
                int i14 = i10 + 4;
                this.f86710j = i14;
                bArr[i13] = (byte) (((int) (value >> 24)) & 255);
                int i15 = i10 + 5;
                this.f86710j = i15;
                bArr[i14] = (byte) (((int) (value >> 32)) & 255);
                int i16 = i10 + 6;
                this.f86710j = i16;
                bArr[i15] = (byte) (((int) (value >> 40)) & 255);
                int i17 = i10 + 7;
                this.f86710j = i17;
                bArr[i16] = (byte) (((int) (value >> 48)) & 255);
                this.f86710j = i10 + 8;
                bArr[i17] = (byte) (((int) (value >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f86710j), Integer.valueOf(this.f86709i), 1), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void J1(int value) throws IOException {
            if (value >= 0) {
                h2(value);
            } else {
                i2(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void L1(final int fieldNumber, final o2 value) throws IOException {
            g2(fieldNumber, 2);
            N1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        final void M1(final int fieldNumber, final o2 value, o3 schema) throws IOException {
            g2(fieldNumber, 2);
            h2(((com.google.crypto.tink.shaded.protobuf.a) value).g1(schema));
            schema.h(value, this.f86699a);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void N1(final o2 value) throws IOException {
            h2(value.F1());
            value.x7(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        final void O1(final o2 value, o3 schema) throws IOException {
            h2(((com.google.crypto.tink.shaded.protobuf.a) value).g1(schema));
            schema.h(value, this.f86699a);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void P1(final int fieldNumber, final o2 value) throws IOException {
            g2(1, 3);
            l(2, fieldNumber);
            L1(3, value);
            g2(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void S(final int fieldNumber, final u value) throws IOException {
            g2(fieldNumber, 2);
            z1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public final void T(byte value) throws IOException {
            try {
                byte[] bArr = this.f86707g;
                int i10 = this.f86710j;
                this.f86710j = i10 + 1;
                bArr[i10] = value;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f86710j), Integer.valueOf(this.f86709i), 1), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void T1(final ByteBuffer value) throws IOException {
            if (value.hasArray()) {
                V(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = value.duplicate();
            byteBufferDuplicate.clear();
            U(byteBufferDuplicate);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public final void U(ByteBuffer value) throws IOException {
            int iRemaining = value.remaining();
            try {
                value.get(this.f86707g, this.f86710j, iRemaining);
                this.f86710j += iRemaining;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f86710j), Integer.valueOf(this.f86709i), Integer.valueOf(iRemaining)), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public final void V(byte[] value, int offset, int length) throws IOException {
            try {
                System.arraycopy(value, offset, this.f86707g, this.f86710j, length);
                this.f86710j += length;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f86710j), Integer.valueOf(this.f86709i), Integer.valueOf(length)), e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public final void W(ByteBuffer value) throws IOException {
            U(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public final void X(byte[] value, int offset, int length) throws IOException {
            V(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void Y1(final int fieldNumber, final u value) throws IOException {
            g2(1, 3);
            l(2, fieldNumber);
            S(3, value);
            g2(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void c(final int fieldNumber, final int value) throws IOException {
            g2(fieldNumber, 5);
            C1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void e(final int fieldNumber, final String value) throws IOException {
            g2(fieldNumber, 2);
            f2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void e1() {
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void f(final int fieldNumber, final long value) throws IOException {
            g2(fieldNumber, 0);
            i2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final int f1() {
            return this.f86710j - this.f86708h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void f2(String value) throws IOException {
            int i10 = this.f86710j;
            try {
                int iZ0 = CodedOutputStream.Z0(value.length() * 3);
                int iZ02 = CodedOutputStream.Z0(value.length());
                if (iZ02 != iZ0) {
                    h2(t4.k(value));
                    this.f86710j = t4.i(value, this.f86707g, this.f86710j, r1());
                    return;
                }
                int i11 = i10 + iZ02;
                this.f86710j = i11;
                int i12 = t4.i(value, this.f86707g, i11, r1());
                this.f86710j = i10;
                h2((i12 - i10) - iZ02);
                this.f86710j = i12;
            } catch (t4.d e10) {
                this.f86710j = i10;
                g1(value, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void g2(final int fieldNumber, final int wireType) throws IOException {
            h2((fieldNumber << 3) | wireType);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void h(final int fieldNumber, final int value) throws IOException {
            g2(fieldNumber, 0);
            J1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void h2(int value) throws IOException {
            while ((value & androidx.work.z0.f65976n) != 0) {
                try {
                    byte[] bArr = this.f86707g;
                    int i10 = this.f86710j;
                    this.f86710j = i10 + 1;
                    bArr[i10] = (byte) ((value | 128) & 255);
                    value >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f86710j), Integer.valueOf(this.f86709i), 1), e10);
                }
            }
            byte[] bArr2 = this.f86707g;
            int i11 = this.f86710j;
            this.f86710j = i11 + 1;
            bArr2[i11] = (byte) value;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void i2(long value) throws IOException {
            if (CodedOutputStream.f86696d && r1() >= 10) {
                while ((value & (-128)) != 0) {
                    byte[] bArr = this.f86707g;
                    int i10 = this.f86710j;
                    this.f86710j = i10 + 1;
                    s4.g0(bArr, i10, (byte) ((((int) value) | 128) & 255));
                    value >>>= 7;
                }
                byte[] bArr2 = this.f86707g;
                int i11 = this.f86710j;
                this.f86710j = i11 + 1;
                s4.g0(bArr2, i11, (byte) value);
                return;
            }
            while ((value & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f86707g;
                    int i12 = this.f86710j;
                    this.f86710j = i12 + 1;
                    bArr3[i12] = (byte) ((((int) value) | 128) & 255);
                    value >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f86710j), Integer.valueOf(this.f86709i), 1), e10);
                }
            }
            byte[] bArr4 = this.f86707g;
            int i13 = this.f86710j;
            this.f86710j = i13 + 1;
            bArr4[i13] = (byte) value;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void l(final int fieldNumber, final int value) throws IOException {
            g2(fieldNumber, 0);
            h2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void n(final int fieldNumber, final long value) throws IOException {
            g2(fieldNumber, 1);
            D1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void p(int i10, boolean z10) throws IOException {
            g2(i10, 0);
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final int r1() {
            return this.f86709i - this.f86710j;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void u1(final int fieldNumber, final byte[] value) throws IOException {
            v1(fieldNumber, value, 0, value.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void v1(final int fieldNumber, final byte[] value, final int offset, final int length) throws IOException {
            g2(fieldNumber, 2);
            x1(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void x1(final byte[] value, int offset, int length) throws IOException {
            h2(length);
            V(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void y1(final int fieldNumber, final ByteBuffer value) throws IOException {
            g2(fieldNumber, 2);
            h2(value.capacity());
            T1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public final void z1(final u value) throws IOException {
            h2(value.size());
            value.H0(this);
        }
    }

    private static final class d extends b {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final t f86711k;

        d(t out, int bufferSize) {
            super(bufferSize);
            if (out == null) {
                throw new NullPointerException("out");
            }
            this.f86711k = out;
        }

        private void q2() throws IOException {
            this.f86711k.V(this.f86703g, 0, this.f86705i);
            this.f86705i = 0;
        }

        private void r2(int requiredSize) throws IOException {
            if (this.f86704h - this.f86705i < requiredSize) {
                q2();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void C1(final int value) throws IOException {
            r2(4);
            k2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void D1(final long value) throws IOException {
            r2(8);
            l2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void J1(int value) throws IOException {
            if (value >= 0) {
                h2(value);
            } else {
                i2(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void L1(final int fieldNumber, final o2 value) throws IOException {
            g2(fieldNumber, 2);
            N1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void M1(final int fieldNumber, final o2 value, o3 schema) throws IOException {
            g2(fieldNumber, 2);
            O1(value, schema);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void N1(final o2 value) throws IOException {
            h2(value.F1());
            value.x7(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void O1(final o2 value, o3 schema) throws IOException {
            h2(((com.google.crypto.tink.shaded.protobuf.a) value).g1(schema));
            schema.h(value, this.f86699a);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void P1(final int fieldNumber, final o2 value) throws IOException {
            g2(1, 3);
            l(2, fieldNumber);
            L1(3, value);
            g2(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void S(final int fieldNumber, final u value) throws IOException {
            g2(fieldNumber, 2);
            z1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void T(byte value) throws IOException {
            if (this.f86705i == this.f86704h) {
                q2();
            }
            j2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void T1(final ByteBuffer value) throws IOException {
            if (value.hasArray()) {
                V(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = value.duplicate();
            byteBufferDuplicate.clear();
            U(byteBufferDuplicate);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void U(ByteBuffer value) throws IOException {
            e1();
            int iRemaining = value.remaining();
            this.f86711k.U(value);
            this.f86706j += iRemaining;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void V(byte[] value, int offset, int length) throws IOException {
            e1();
            this.f86711k.V(value, offset, length);
            this.f86706j += length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void W(ByteBuffer value) throws IOException {
            e1();
            int iRemaining = value.remaining();
            this.f86711k.W(value);
            this.f86706j += iRemaining;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void X(byte[] value, int offset, int length) throws IOException {
            e1();
            this.f86711k.X(value, offset, length);
            this.f86706j += length;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Y1(final int fieldNumber, final u value) throws IOException {
            g2(1, 3);
            l(2, fieldNumber);
            S(3, value);
            g2(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void c(final int fieldNumber, final int value) throws IOException {
            r2(14);
            n2(fieldNumber, 5);
            k2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void e(final int fieldNumber, final String value) throws IOException {
            g2(fieldNumber, 2);
            f2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void e1() throws IOException {
            if (this.f86705i > 0) {
                q2();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void f(final int fieldNumber, final long value) throws IOException {
            r2(20);
            n2(fieldNumber, 0);
            p2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void f2(String value) throws IOException {
            int length = value.length() * 3;
            int iZ0 = CodedOutputStream.Z0(length);
            int i10 = iZ0 + length;
            int i11 = this.f86704h;
            if (i10 > i11) {
                byte[] bArr = new byte[length];
                int i12 = t4.i(value, bArr, 0, length);
                h2(i12);
                X(bArr, 0, i12);
                return;
            }
            if (i10 > i11 - this.f86705i) {
                q2();
            }
            int i13 = this.f86705i;
            try {
                int iZ02 = CodedOutputStream.Z0(value.length());
                if (iZ02 != iZ0) {
                    int iK = t4.k(value);
                    o2(iK);
                    this.f86705i = t4.i(value, this.f86703g, this.f86705i, iK);
                    this.f86706j += iK;
                    return;
                }
                int i14 = i13 + iZ02;
                this.f86705i = i14;
                int i15 = t4.i(value, this.f86703g, i14, this.f86704h - i14);
                this.f86705i = i13;
                int i16 = (i15 - i13) - iZ02;
                o2(i16);
                this.f86705i = i15;
                this.f86706j += i16;
            } catch (t4.d e10) {
                this.f86706j -= this.f86705i - i13;
                this.f86705i = i13;
                g1(value, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void g2(final int fieldNumber, final int wireType) throws IOException {
            h2((fieldNumber << 3) | wireType);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void h(final int fieldNumber, final int value) throws IOException {
            r2(20);
            n2(fieldNumber, 0);
            m2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void h2(int value) throws IOException {
            r2(5);
            o2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void i2(long value) throws IOException {
            r2(10);
            p2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void l(final int fieldNumber, final int value) throws IOException {
            r2(20);
            n2(fieldNumber, 0);
            o2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void n(final int fieldNumber, final long value) throws IOException {
            r2(18);
            n2(fieldNumber, 1);
            l2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void p(int i10, boolean z10) throws IOException {
            r2(11);
            n2(i10, 0);
            j2(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void u1(final int fieldNumber, final byte[] value) throws IOException {
            v1(fieldNumber, value, 0, value.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void v1(final int fieldNumber, final byte[] value, final int offset, final int length) throws IOException {
            g2(fieldNumber, 2);
            x1(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void x1(final byte[] value, int offset, int length) throws IOException {
            h2(length);
            V(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void y1(final int fieldNumber, final ByteBuffer value) throws IOException {
            g2(fieldNumber, 2);
            h2(value.capacity());
            T1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void z1(final u value) throws IOException {
            h2(value.size());
            value.H0(this);
        }
    }

    private static final class e extends c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final ByteBuffer f86712k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f86713l;

        e(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
            this.f86712k = byteBuffer;
            this.f86713l = byteBuffer.position();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream.c, com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void e1() {
            this.f86712k.position(this.f86713l + f1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class f extends b {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final OutputStream f86714k;

        f(OutputStream out, int bufferSize) {
            super(bufferSize);
            if (out == null) {
                throw new NullPointerException("out");
            }
            this.f86714k = out;
        }

        private void q2() throws IOException {
            this.f86714k.write(this.f86703g, 0, this.f86705i);
            this.f86705i = 0;
        }

        private void r2(int requiredSize) throws IOException {
            if (this.f86704h - this.f86705i < requiredSize) {
                q2();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void C1(final int value) throws IOException {
            r2(4);
            k2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void D1(final long value) throws IOException {
            r2(8);
            l2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void J1(int value) throws IOException {
            if (value >= 0) {
                h2(value);
            } else {
                i2(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void L1(final int fieldNumber, final o2 value) throws IOException {
            g2(fieldNumber, 2);
            N1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void M1(final int fieldNumber, final o2 value, o3 schema) throws IOException {
            g2(fieldNumber, 2);
            O1(value, schema);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void N1(final o2 value) throws IOException {
            h2(value.F1());
            value.x7(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void O1(final o2 value, o3 schema) throws IOException {
            h2(((com.google.crypto.tink.shaded.protobuf.a) value).g1(schema));
            schema.h(value, this.f86699a);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void P1(final int fieldNumber, final o2 value) throws IOException {
            g2(1, 3);
            l(2, fieldNumber);
            L1(3, value);
            g2(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void S(final int fieldNumber, final u value) throws IOException {
            g2(fieldNumber, 2);
            z1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void T(byte value) throws IOException {
            if (this.f86705i == this.f86704h) {
                q2();
            }
            j2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void T1(final ByteBuffer value) throws IOException {
            if (value.hasArray()) {
                V(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = value.duplicate();
            byteBufferDuplicate.clear();
            U(byteBufferDuplicate);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void U(ByteBuffer value) throws IOException {
            int iRemaining = value.remaining();
            int i10 = this.f86704h;
            int i11 = this.f86705i;
            if (i10 - i11 >= iRemaining) {
                value.get(this.f86703g, i11, iRemaining);
                this.f86705i += iRemaining;
                this.f86706j += iRemaining;
                return;
            }
            int i12 = i10 - i11;
            value.get(this.f86703g, i11, i12);
            int i13 = iRemaining - i12;
            this.f86705i = this.f86704h;
            this.f86706j += i12;
            q2();
            while (true) {
                int i14 = this.f86704h;
                if (i13 <= i14) {
                    value.get(this.f86703g, 0, i13);
                    this.f86705i = i13;
                    this.f86706j += i13;
                    return;
                } else {
                    value.get(this.f86703g, 0, i14);
                    this.f86714k.write(this.f86703g, 0, this.f86704h);
                    int i15 = this.f86704h;
                    i13 -= i15;
                    this.f86706j += i15;
                }
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void V(byte[] value, int offset, int length) throws IOException {
            int i10 = this.f86704h;
            int i11 = this.f86705i;
            if (i10 - i11 >= length) {
                System.arraycopy(value, offset, this.f86703g, i11, length);
                this.f86705i += length;
                this.f86706j += length;
                return;
            }
            int i12 = i10 - i11;
            System.arraycopy(value, offset, this.f86703g, i11, i12);
            int i13 = offset + i12;
            int i14 = length - i12;
            this.f86705i = this.f86704h;
            this.f86706j += i12;
            q2();
            if (i14 <= this.f86704h) {
                System.arraycopy(value, i13, this.f86703g, 0, i14);
                this.f86705i = i14;
            } else {
                this.f86714k.write(value, i13, i14);
            }
            this.f86706j += i14;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void W(ByteBuffer value) throws IOException {
            U(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void X(byte[] value, int offset, int length) throws IOException {
            V(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Y1(final int fieldNumber, final u value) throws IOException {
            g2(1, 3);
            l(2, fieldNumber);
            S(3, value);
            g2(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void c(final int fieldNumber, final int value) throws IOException {
            r2(14);
            n2(fieldNumber, 5);
            k2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void e(final int fieldNumber, final String value) throws IOException {
            g2(fieldNumber, 2);
            f2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void e1() throws IOException {
            if (this.f86705i > 0) {
                q2();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void f(final int fieldNumber, final long value) throws IOException {
            r2(20);
            n2(fieldNumber, 0);
            p2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void f2(String value) throws IOException {
            int iK;
            try {
                int length = value.length() * 3;
                int iZ0 = CodedOutputStream.Z0(length);
                int i10 = iZ0 + length;
                int i11 = this.f86704h;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int i12 = t4.i(value, bArr, 0, length);
                    h2(i12);
                    V(bArr, 0, i12);
                    return;
                }
                if (i10 > i11 - this.f86705i) {
                    q2();
                }
                int iZ02 = CodedOutputStream.Z0(value.length());
                int i13 = this.f86705i;
                try {
                    if (iZ02 == iZ0) {
                        int i14 = i13 + iZ02;
                        this.f86705i = i14;
                        int i15 = t4.i(value, this.f86703g, i14, this.f86704h - i14);
                        this.f86705i = i13;
                        iK = (i15 - i13) - iZ02;
                        o2(iK);
                        this.f86705i = i15;
                    } else {
                        iK = t4.k(value);
                        o2(iK);
                        this.f86705i = t4.i(value, this.f86703g, this.f86705i, iK);
                    }
                    this.f86706j += iK;
                } catch (t4.d e10) {
                    this.f86706j -= this.f86705i - i13;
                    this.f86705i = i13;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(e11);
                }
            } catch (t4.d e12) {
                g1(value, e12);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void g2(final int fieldNumber, final int wireType) throws IOException {
            h2((fieldNumber << 3) | wireType);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void h(final int fieldNumber, final int value) throws IOException {
            r2(20);
            n2(fieldNumber, 0);
            m2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void h2(int value) throws IOException {
            r2(5);
            o2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void i2(long value) throws IOException {
            r2(10);
            p2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void l(final int fieldNumber, final int value) throws IOException {
            r2(20);
            n2(fieldNumber, 0);
            o2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void n(final int fieldNumber, final long value) throws IOException {
            r2(18);
            n2(fieldNumber, 1);
            l2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void p(int i10, boolean z10) throws IOException {
            r2(11);
            n2(i10, 0);
            j2(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void u1(final int fieldNumber, final byte[] value) throws IOException {
            v1(fieldNumber, value, 0, value.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void v1(final int fieldNumber, final byte[] value, final int offset, final int length) throws IOException {
            g2(fieldNumber, 2);
            x1(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void x1(final byte[] value, int offset, int length) throws IOException {
            h2(length);
            V(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void y1(final int fieldNumber, final ByteBuffer value) throws IOException {
            g2(fieldNumber, 2);
            h2(value.capacity());
            T1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void z1(final u value) throws IOException {
            h2(value.size());
            value.H0(this);
        }
    }

    private static final class g extends CodedOutputStream {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ByteBuffer f86715g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ByteBuffer f86716h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f86717i;

        g(ByteBuffer buffer) {
            super();
            this.f86715g = buffer;
            this.f86716h = buffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            this.f86717i = buffer.position();
        }

        private void j2(String value) throws IOException {
            try {
                t4.j(value, this.f86716h);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void C1(int value) throws IOException {
            try {
                this.f86716h.putInt(value);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void D1(long value) throws IOException {
            try {
                this.f86716h.putLong(value);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void J1(int value) throws IOException {
            if (value >= 0) {
                h2(value);
            } else {
                i2(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void L1(final int fieldNumber, final o2 value) throws IOException {
            g2(fieldNumber, 2);
            N1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void M1(final int fieldNumber, final o2 value, o3 schema) throws IOException {
            g2(fieldNumber, 2);
            O1(value, schema);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void N1(final o2 value) throws IOException {
            h2(value.F1());
            value.x7(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void O1(final o2 value, o3 schema) throws IOException {
            h2(((com.google.crypto.tink.shaded.protobuf.a) value).g1(schema));
            schema.h(value, this.f86699a);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void P1(final int fieldNumber, final o2 value) throws IOException {
            g2(1, 3);
            l(2, fieldNumber);
            L1(3, value);
            g2(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void S(final int fieldNumber, final u value) throws IOException {
            g2(fieldNumber, 2);
            z1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void T(byte value) throws IOException {
            try {
                this.f86716h.put(value);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void T1(final ByteBuffer value) throws IOException {
            if (value.hasArray()) {
                V(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = value.duplicate();
            byteBufferDuplicate.clear();
            U(byteBufferDuplicate);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void U(ByteBuffer value) throws IOException {
            try {
                this.f86716h.put(value);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void V(byte[] value, int offset, int length) throws IOException {
            try {
                this.f86716h.put(value, offset, length);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(e10);
            } catch (BufferOverflowException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void W(ByteBuffer value) throws IOException {
            U(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void X(byte[] value, int offset, int length) throws IOException {
            V(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Y1(final int fieldNumber, final u value) throws IOException {
            g2(1, 3);
            l(2, fieldNumber);
            S(3, value);
            g2(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void c(final int fieldNumber, final int value) throws IOException {
            g2(fieldNumber, 5);
            C1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void e(final int fieldNumber, final String value) throws IOException {
            g2(fieldNumber, 2);
            f2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void e1() {
            this.f86715g.position(this.f86716h.position());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void f(final int fieldNumber, final long value) throws IOException {
            g2(fieldNumber, 0);
            i2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public int f1() {
            return this.f86716h.position() - this.f86717i;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void f2(String value) throws IOException {
            int iPosition = this.f86716h.position();
            try {
                int iZ0 = CodedOutputStream.Z0(value.length() * 3);
                int iZ02 = CodedOutputStream.Z0(value.length());
                if (iZ02 != iZ0) {
                    h2(t4.k(value));
                    j2(value);
                    return;
                }
                int iPosition2 = this.f86716h.position() + iZ02;
                this.f86716h.position(iPosition2);
                j2(value);
                int iPosition3 = this.f86716h.position();
                this.f86716h.position(iPosition);
                h2(iPosition3 - iPosition2);
                this.f86716h.position(iPosition3);
            } catch (t4.d e10) {
                this.f86716h.position(iPosition);
                g1(value, e10);
            } catch (IllegalArgumentException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void g2(final int fieldNumber, final int wireType) throws IOException {
            h2((fieldNumber << 3) | wireType);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void h(final int fieldNumber, final int value) throws IOException {
            g2(fieldNumber, 0);
            J1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void h2(int value) throws IOException {
            while ((value & androidx.work.z0.f65976n) != 0) {
                try {
                    this.f86716h.put((byte) ((value | 128) & 255));
                    value >>>= 7;
                } catch (BufferOverflowException e10) {
                    throw new OutOfSpaceException(e10);
                }
            }
            this.f86716h.put((byte) value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void i2(long value) throws IOException {
            while (((-128) & value) != 0) {
                try {
                    this.f86716h.put((byte) ((((int) value) | 128) & 255));
                    value >>>= 7;
                } catch (BufferOverflowException e10) {
                    throw new OutOfSpaceException(e10);
                }
            }
            this.f86716h.put((byte) value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void l(final int fieldNumber, final int value) throws IOException {
            g2(fieldNumber, 0);
            h2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void n(final int fieldNumber, final long value) throws IOException {
            g2(fieldNumber, 1);
            D1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void p(int i10, boolean z10) throws IOException {
            g2(i10, 0);
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public int r1() {
            return this.f86716h.remaining();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void u1(final int fieldNumber, final byte[] value) throws IOException {
            v1(fieldNumber, value, 0, value.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void v1(final int fieldNumber, final byte[] value, final int offset, final int length) throws IOException {
            g2(fieldNumber, 2);
            x1(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void x1(final byte[] value, int offset, int length) throws IOException {
            h2(length);
            V(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void y1(final int fieldNumber, final ByteBuffer value) throws IOException {
            g2(fieldNumber, 2);
            h2(value.capacity());
            T1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void z1(final u value) throws IOException {
            h2(value.size());
            value.H0(this);
        }
    }

    private static final class h extends CodedOutputStream {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ByteBuffer f86718g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final ByteBuffer f86719h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f86720i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f86721j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final long f86722k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final long f86723l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private long f86724m;

        h(ByteBuffer buffer) {
            super();
            this.f86718g = buffer;
            this.f86719h = buffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jK = s4.k(buffer);
            this.f86720i = jK;
            long jPosition = ((long) buffer.position()) + jK;
            this.f86721j = jPosition;
            long jLimit = jK + ((long) buffer.limit());
            this.f86722k = jLimit;
            this.f86723l = jLimit - 10;
            this.f86724m = jPosition;
        }

        private int j2(long pos) {
            return (int) (pos - this.f86720i);
        }

        static boolean k2() {
            return s4.V();
        }

        private void l2(long pos) {
            this.f86719h.position((int) (pos - this.f86720i));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void C1(int value) throws IOException {
            this.f86719h.putInt((int) (this.f86724m - this.f86720i), value);
            this.f86724m += 4;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void D1(long value) throws IOException {
            this.f86719h.putLong((int) (this.f86724m - this.f86720i), value);
            this.f86724m += 8;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void J1(int value) throws IOException {
            if (value >= 0) {
                h2(value);
            } else {
                i2(value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void L1(int fieldNumber, o2 value) throws IOException {
            g2(fieldNumber, 2);
            N1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void M1(int fieldNumber, o2 value, o3 schema) throws IOException {
            g2(fieldNumber, 2);
            O1(value, schema);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void N1(o2 value) throws IOException {
            h2(value.F1());
            value.x7(this);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        void O1(o2 value, o3 schema) throws IOException {
            h2(((com.google.crypto.tink.shaded.protobuf.a) value).g1(schema));
            schema.h(value, this.f86699a);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void P1(int fieldNumber, o2 value) throws IOException {
            g2(1, 3);
            l(2, fieldNumber);
            L1(3, value);
            g2(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void S(int fieldNumber, u value) throws IOException {
            g2(fieldNumber, 2);
            z1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void T(byte value) throws IOException {
            long j10 = this.f86724m;
            if (j10 >= this.f86722k) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f86724m), Long.valueOf(this.f86722k), 1));
            }
            this.f86724m = 1 + j10;
            s4.e0(j10, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void T1(ByteBuffer value) throws IOException {
            if (value.hasArray()) {
                V(value.array(), value.arrayOffset(), value.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = value.duplicate();
            byteBufferDuplicate.clear();
            U(byteBufferDuplicate);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void U(ByteBuffer value) throws IOException {
            try {
                int iRemaining = value.remaining();
                l2(this.f86724m);
                this.f86719h.put(value);
                this.f86724m += (long) iRemaining;
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void V(byte[] value, int offset, int length) throws IOException {
            if (value != null && offset >= 0 && length >= 0 && value.length - length >= offset) {
                long j10 = length;
                long j11 = this.f86722k - j10;
                long j12 = this.f86724m;
                if (j11 >= j12) {
                    s4.q(value, offset, j12, j10);
                    this.f86724m += j10;
                    return;
                }
            }
            if (value != null) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f86724m), Long.valueOf(this.f86722k), Integer.valueOf(length)));
            }
            throw new NullPointerException("value");
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void W(ByteBuffer value) throws IOException {
            U(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream, com.google.crypto.tink.shaded.protobuf.t
        public void X(byte[] value, int offset, int length) throws IOException {
            V(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void Y1(int fieldNumber, u value) throws IOException {
            g2(1, 3);
            l(2, fieldNumber);
            S(3, value);
            g2(1, 4);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void c(int fieldNumber, int value) throws IOException {
            g2(fieldNumber, 5);
            C1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void e(int fieldNumber, String value) throws IOException {
            g2(fieldNumber, 2);
            f2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void e1() {
            this.f86718g.position((int) (this.f86724m - this.f86720i));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void f(int fieldNumber, long value) throws IOException {
            g2(fieldNumber, 0);
            i2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public int f1() {
            return (int) (this.f86724m - this.f86721j);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void f2(String value) throws IOException {
            long j10 = this.f86724m;
            try {
                int iZ0 = CodedOutputStream.Z0(value.length() * 3);
                int iZ02 = CodedOutputStream.Z0(value.length());
                if (iZ02 != iZ0) {
                    int iK = t4.k(value);
                    h2(iK);
                    l2(this.f86724m);
                    t4.j(value, this.f86719h);
                    this.f86724m += (long) iK;
                    return;
                }
                int i10 = ((int) (this.f86724m - this.f86720i)) + iZ02;
                this.f86719h.position(i10);
                t4.j(value, this.f86719h);
                int iPosition = this.f86719h.position() - i10;
                h2(iPosition);
                this.f86724m += (long) iPosition;
            } catch (t4.d e10) {
                this.f86724m = j10;
                l2(j10);
                g1(value, e10);
            } catch (IllegalArgumentException e11) {
                throw new OutOfSpaceException(e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException(e12);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void g2(int fieldNumber, int wireType) throws IOException {
            h2((fieldNumber << 3) | wireType);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void h(int fieldNumber, int value) throws IOException {
            g2(fieldNumber, 0);
            J1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void h2(int value) throws IOException {
            if (this.f86724m <= this.f86723l) {
                while ((value & androidx.work.z0.f65976n) != 0) {
                    long j10 = this.f86724m;
                    this.f86724m = j10 + 1;
                    s4.e0(j10, (byte) ((value | 128) & 255));
                    value >>>= 7;
                }
                long j11 = this.f86724m;
                this.f86724m = 1 + j11;
                s4.e0(j11, (byte) value);
                return;
            }
            while (true) {
                long j12 = this.f86724m;
                if (j12 >= this.f86722k) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f86724m), Long.valueOf(this.f86722k), 1));
                }
                if ((value & androidx.work.z0.f65976n) == 0) {
                    this.f86724m = 1 + j12;
                    s4.e0(j12, (byte) value);
                    return;
                } else {
                    this.f86724m = j12 + 1;
                    s4.e0(j12, (byte) ((value | 128) & 255));
                    value >>>= 7;
                }
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void i2(long value) throws IOException {
            if (this.f86724m <= this.f86723l) {
                while ((value & (-128)) != 0) {
                    long j10 = this.f86724m;
                    this.f86724m = j10 + 1;
                    s4.e0(j10, (byte) ((((int) value) | 128) & 255));
                    value >>>= 7;
                }
                long j11 = this.f86724m;
                this.f86724m = 1 + j11;
                s4.e0(j11, (byte) value);
                return;
            }
            while (true) {
                long j12 = this.f86724m;
                if (j12 >= this.f86722k) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f86724m), Long.valueOf(this.f86722k), 1));
                }
                if ((value & (-128)) == 0) {
                    this.f86724m = 1 + j12;
                    s4.e0(j12, (byte) value);
                    return;
                } else {
                    this.f86724m = j12 + 1;
                    s4.e0(j12, (byte) ((((int) value) | 128) & 255));
                    value >>>= 7;
                }
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void l(int fieldNumber, int value) throws IOException {
            g2(fieldNumber, 0);
            h2(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void n(int fieldNumber, long value) throws IOException {
            g2(fieldNumber, 1);
            D1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void p(int i10, boolean z10) throws IOException {
            g2(i10, 0);
            T(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public int r1() {
            return (int) (this.f86722k - this.f86724m);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void u1(int fieldNumber, byte[] value) throws IOException {
            v1(fieldNumber, value, 0, value.length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void v1(int fieldNumber, byte[] value, int offset, int length) throws IOException {
            g2(fieldNumber, 2);
            x1(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void x1(byte[] value, int offset, int length) throws IOException {
            h2(length);
            V(value, offset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void y1(int fieldNumber, ByteBuffer value) throws IOException {
            g2(fieldNumber, 2);
            h2(value.capacity());
            T1(value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.CodedOutputStream
        public void z1(u value) throws IOException {
            h2(value.size());
            value.H0(this);
        }
    }

    private CodedOutputStream() {
    }

    public static int A0(final int fieldNumber, final x1 value) {
        return B0(3, value) + Y0(2, fieldNumber) + (X0(1) * 2);
    }

    public static int B0(final int fieldNumber, final x1 value) {
        return C0(value) + X0(fieldNumber);
    }

    public static int C0(final x1 value) {
        int iF = value.f();
        return Z0(iF) + iF;
    }

    static int D0(int fieldLength) {
        return Z0(fieldLength) + fieldLength;
    }

    public static int E0(final int fieldNumber, final o2 value) {
        return F0(3, value) + Y0(2, fieldNumber) + (X0(1) * 2);
    }

    public static int F0(final int fieldNumber, final o2 value) {
        return H0(value) + X0(fieldNumber);
    }

    static int G0(final int fieldNumber, final o2 value, final o3 schema) {
        return X0(fieldNumber) + I0(value, schema);
    }

    public static int H0(final o2 value) {
        int iF1 = value.F1();
        return Z0(iF1) + iF1;
    }

    static int I0(final o2 value, final o3 schema) {
        int iG1 = ((com.google.crypto.tink.shaded.protobuf.a) value).g1(schema);
        return Z0(iG1) + iG1;
    }

    static int J0(int dataLength) {
        if (dataLength > 4096) {
            return 4096;
        }
        return dataLength;
    }

    public static int K0(final int fieldNumber, final u value) {
        return g0(3, value) + Y0(2, fieldNumber) + (X0(1) * 2);
    }

    @l1(imports = {"com.google.crypto.tink.shaded.protobuf.CodedOutputStream"}, replacement = "CodedOutputStream.computeUInt32SizeNoTag(value)")
    @Deprecated
    public static int L0(final int value) {
        return Z0(value);
    }

    @l1(imports = {"com.google.crypto.tink.shaded.protobuf.CodedOutputStream"}, replacement = "CodedOutputStream.computeUInt64SizeNoTag(value)")
    @Deprecated
    public static int M0(long value) {
        return b1(value);
    }

    public static int N0(final int fieldNumber, final int value) {
        return X0(fieldNumber) + 4;
    }

    public static int O0(final int unused) {
        return 4;
    }

    public static int P0(final int fieldNumber, final long value) {
        return X0(fieldNumber) + 8;
    }

    public static int Q0(final long unused) {
        return 8;
    }

    public static int R0(final int fieldNumber, final int value) {
        return S0(value) + X0(fieldNumber);
    }

    public static int S0(final int value) {
        return Z0(c1(value));
    }

    public static int T0(final int fieldNumber, final long value) {
        return U0(value) + X0(fieldNumber);
    }

    public static int U0(final long value) {
        return b1(d1(value));
    }

    public static int V0(final int fieldNumber, final String value) {
        return W0(value) + X0(fieldNumber);
    }

    public static int W0(final String value) {
        int length;
        try {
            length = t4.k(value);
        } catch (t4.d unused) {
            length = value.getBytes(r1.f86999b).length;
        }
        return Z0(length) + length;
    }

    public static int X0(final int fieldNumber) {
        return Z0(fieldNumber << 3);
    }

    public static int Y0(final int fieldNumber, final int value) {
        return Z0(value) + X0(fieldNumber);
    }

    public static int Z0(final int value) {
        return (352 - (Integer.numberOfLeadingZeros(value) * 9)) >>> 6;
    }

    public static int a0(final int fieldNumber, final boolean value) {
        return X0(fieldNumber) + 1;
    }

    public static int a1(final int fieldNumber, final long value) {
        return b1(value) + X0(fieldNumber);
    }

    public static int b0(final boolean unused) {
        return 1;
    }

    public static int b1(long value) {
        return (640 - (Long.numberOfLeadingZeros(value) * 9)) >>> 6;
    }

    public static int c0(final int fieldNumber, final byte[] value) {
        return d0(value) + X0(fieldNumber);
    }

    public static int c1(final int n10) {
        return (n10 >> 31) ^ (n10 << 1);
    }

    public static int d0(final byte[] value) {
        int length = value.length;
        return Z0(length) + length;
    }

    public static long d1(final long n10) {
        return (n10 >> 63) ^ (n10 << 1);
    }

    public static int e0(final int fieldNumber, final ByteBuffer value) {
        return f0(value) + X0(fieldNumber);
    }

    public static int f0(final ByteBuffer value) {
        int iCapacity = value.capacity();
        return Z0(iCapacity) + iCapacity;
    }

    public static int g0(final int fieldNumber, final u value) {
        return h0(value) + X0(fieldNumber);
    }

    public static int h0(final u value) {
        int size = value.size();
        return Z0(size) + size;
    }

    public static int i0(final int fieldNumber, final double value) {
        return X0(fieldNumber) + 8;
    }

    static CodedOutputStream i1(t byteOutput, int bufferSize) {
        if (bufferSize >= 0) {
            return new d(byteOutput, bufferSize);
        }
        throw new IllegalArgumentException("bufferSize must be positive");
    }

    public static int j0(final double unused) {
        return 8;
    }

    public static CodedOutputStream j1(final OutputStream output) {
        return new f(output, 4096);
    }

    public static int k0(final int fieldNumber, final int value) {
        return b1(value) + X0(fieldNumber);
    }

    public static CodedOutputStream k1(final OutputStream output, final int bufferSize) {
        return new f(output, bufferSize);
    }

    public static int l0(final int value) {
        return b1(value);
    }

    public static CodedOutputStream l1(ByteBuffer buffer) {
        if (buffer.hasArray()) {
            return new e(buffer);
        }
        if (!buffer.isDirect() || buffer.isReadOnly()) {
            throw new IllegalArgumentException("ByteBuffer is read-only");
        }
        return s4.V() ? new h(buffer) : new g(buffer);
    }

    public static int m0(final int fieldNumber, final int value) {
        return X0(fieldNumber) + 4;
    }

    @Deprecated
    public static CodedOutputStream m1(ByteBuffer byteBuffer, int unused) {
        return l1(byteBuffer);
    }

    public static int n0(final int unused) {
        return 4;
    }

    public static CodedOutputStream n1(final byte[] flatArray) {
        return new c(flatArray, 0, flatArray.length);
    }

    public static int o0(final int fieldNumber, final long value) {
        return X0(fieldNumber) + 8;
    }

    public static CodedOutputStream o1(final byte[] flatArray, final int offset, final int length) {
        return new c(flatArray, offset, length);
    }

    public static int p0(final long unused) {
        return 8;
    }

    static CodedOutputStream p1(ByteBuffer buffer) {
        return new g(buffer);
    }

    public static int q0(final int fieldNumber, final float value) {
        return X0(fieldNumber) + 4;
    }

    static CodedOutputStream q1(ByteBuffer buffer) {
        return new h(buffer);
    }

    public static int r0(final float unused) {
        return 4;
    }

    @Deprecated
    public static int s0(final int fieldNumber, final o2 value) {
        return value.F1() + (X0(fieldNumber) * 2);
    }

    @Deprecated
    static int t0(final int fieldNumber, final o2 value, o3 schema) {
        return (X0(fieldNumber) * 2) + ((com.google.crypto.tink.shaded.protobuf.a) value).g1(schema);
    }

    @l1(replacement = "value.getSerializedSize()")
    @Deprecated
    public static int u0(final o2 value) {
        return value.F1();
    }

    @Deprecated
    static int v0(final o2 value, o3 schema) {
        return ((com.google.crypto.tink.shaded.protobuf.a) value).g1(schema);
    }

    public static int w0(final int fieldNumber, final int value) {
        return b1(value) + X0(fieldNumber);
    }

    public static int x0(final int value) {
        return b1(value);
    }

    public static int y0(final int fieldNumber, final long value) {
        return b1(value) + X0(fieldNumber);
    }

    public static int z0(final long value) {
        return b1(value);
    }

    public final void A1(final double value) throws IOException {
        D1(Double.doubleToRawLongBits(value));
    }

    public final void B(final int fieldNumber, final double value) throws IOException {
        n(fieldNumber, Double.doubleToRawLongBits(value));
    }

    public final void B1(final int value) throws IOException {
        J1(value);
    }

    public abstract void C1(int value) throws IOException;

    public abstract void D1(long value) throws IOException;

    public final void E1(final float value) throws IOException {
        C1(Float.floatToRawIntBits(value));
    }

    public final void F(final int fieldNumber, final long value) throws IOException {
        f(fieldNumber, value);
    }

    @Deprecated
    public final void F1(final int fieldNumber, final o2 value) throws IOException {
        g2(fieldNumber, 3);
        value.x7(this);
        g2(fieldNumber, 4);
    }

    @Deprecated
    final void G1(final int fieldNumber, final o2 value, o3 schema) throws IOException {
        g2(fieldNumber, 3);
        I1(value, schema);
        g2(fieldNumber, 4);
    }

    @Deprecated
    public final void H1(final o2 value) throws IOException {
        value.x7(this);
    }

    @Deprecated
    final void I1(final o2 value, o3 schema) throws IOException {
        schema.h(value, this.f86699a);
    }

    public final void J(final int fieldNumber, final float value) throws IOException {
        c(fieldNumber, Float.floatToRawIntBits(value));
    }

    public abstract void J1(final int value) throws IOException;

    public final void K(final int fieldNumber, final int value) throws IOException {
        h(fieldNumber, value);
    }

    public final void K1(final long value) throws IOException {
        i2(value);
    }

    public abstract void L1(final int fieldNumber, final o2 value) throws IOException;

    public final void M(final int fieldNumber, final int value) throws IOException {
        l(fieldNumber, c1(value));
    }

    abstract void M1(final int fieldNumber, final o2 value, o3 schema) throws IOException;

    public abstract void N1(final o2 value) throws IOException;

    abstract void O1(final o2 value, o3 schema) throws IOException;

    public abstract void P1(final int fieldNumber, final o2 value) throws IOException;

    public final void Q1(final byte value) throws IOException {
        T(value);
    }

    public final void R1(final int value) throws IOException {
        T((byte) value);
    }

    public abstract void S(int fieldNumber, u value) throws IOException;

    public final void S1(final u value) throws IOException {
        value.H0(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t
    public abstract void T(byte value) throws IOException;

    public abstract void T1(final ByteBuffer value) throws IOException;

    @Override // com.google.crypto.tink.shaded.protobuf.t
    public abstract void U(ByteBuffer value) throws IOException;

    public final void U1(final byte[] value) throws IOException {
        V(value, 0, value.length);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t
    public abstract void V(byte[] value, int offset, int length) throws IOException;

    public final void V1(final byte[] value, int offset, int length) throws IOException {
        V(value, offset, length);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t
    public abstract void W(ByteBuffer value) throws IOException;

    @l1(replacement = "this.writeFixed32NoTag(value)")
    @Deprecated
    public final void W1(final int value) throws IOException {
        C1(value);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t
    public abstract void X(byte[] value, int offset, int length) throws IOException;

    @l1(replacement = "this.writeFixed64NoTag(value)")
    @Deprecated
    public final void X1(final long value) throws IOException {
        D1(value);
    }

    public abstract void Y1(final int fieldNumber, final u value) throws IOException;

    public final void Z() {
        if (r1() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    @l1(replacement = "this.writeUInt32NoTag(value)")
    @Deprecated
    public final void Z1(int value) throws IOException {
        h2(value);
    }

    @l1(replacement = "this.writeUInt64NoTag(value)")
    @Deprecated
    public final void a2(long value) throws IOException {
        i2(value);
    }

    public final void b2(final int value) throws IOException {
        C1(value);
    }

    public abstract void c(int fieldNumber, int value) throws IOException;

    public final void c2(final long value) throws IOException {
        D1(value);
    }

    public final void d2(final int value) throws IOException {
        h2(c1(value));
    }

    public abstract void e(int fieldNumber, String value) throws IOException;

    public abstract void e1() throws IOException;

    public final void e2(final long value) throws IOException {
        i2(d1(value));
    }

    public abstract void f(int fieldNumber, long value) throws IOException;

    public abstract int f1();

    public abstract void f2(String value) throws IOException;

    final void g1(String value, t4.d cause) throws IOException {
        f86695c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) cause);
        byte[] bytes = value.getBytes(r1.f86999b);
        try {
            h2(bytes.length);
            X(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new OutOfSpaceException(e10);
        }
    }

    public abstract void g2(int fieldNumber, int wireType) throws IOException;

    public abstract void h(int fieldNumber, int value) throws IOException;

    boolean h1() {
        return this.f86700b;
    }

    public abstract void h2(int value) throws IOException;

    public abstract void i2(long value) throws IOException;

    public final void k(final int fieldNumber, final long value) throws IOException {
        f(fieldNumber, d1(value));
    }

    public abstract void l(int fieldNumber, int value) throws IOException;

    public abstract void n(int fieldNumber, long value) throws IOException;

    public abstract void p(int fieldNumber, boolean value) throws IOException;

    public final void q(final int fieldNumber, final int value) throws IOException {
        c(fieldNumber, value);
    }

    public abstract int r1();

    public void s1() {
        this.f86700b = true;
    }

    public final void t1(boolean z10) throws IOException {
        T(z10 ? (byte) 1 : (byte) 0);
    }

    public abstract void u1(int fieldNumber, byte[] value) throws IOException;

    public abstract void v1(int fieldNumber, byte[] value, int offset, int length) throws IOException;

    public final void w1(final byte[] value) throws IOException {
        x1(value, 0, value.length);
    }

    abstract void x1(final byte[] value, final int offset, final int length) throws IOException;

    public final void y(final int fieldNumber, final long value) throws IOException {
        n(fieldNumber, value);
    }

    public abstract void y1(int fieldNumber, ByteBuffer value) throws IOException;

    public abstract void z1(final u value) throws IOException;
}