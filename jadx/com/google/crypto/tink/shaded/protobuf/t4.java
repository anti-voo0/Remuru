package com.google.crypto.tink.shaded.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: Utf8.java */
/* JADX INFO: loaded from: classes5.dex */
final class t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f87115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f87116b = -9187201950435737472L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f87117c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f87118d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f87119e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f87120f = 16;

    /* JADX INFO: compiled from: Utf8.java */
    private static class a {
        private a() {
        }

        static boolean b(byte b10) {
            return b10 >= 0;
        }

        static void c(byte b10, char[] cArr, int i10) {
            cArr[i10] = (char) b10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void h(byte byte1, byte byte2, byte byte3, byte byte4, char[] resultArr, int resultPos) throws InvalidProtocolBufferException {
            if (!m(byte2)) {
                if ((((byte2 + 112) + (byte1 << com.google.common.base.c.F)) >> 30) == 0 && !m(byte3) && !m(byte4)) {
                    int i10 = ((byte1 & 7) << 18) | ((byte2 & okio.h1.f115764a) << 12) | ((byte3 & okio.h1.f115764a) << 6) | (byte4 & okio.h1.f115764a);
                    resultArr[resultPos] = l(i10);
                    resultArr[resultPos + 1] = q(i10);
                    return;
                }
            }
            throw InvalidProtocolBufferException.e();
        }

        private static void i(byte byte1, char[] resultArr, int resultPos) {
            resultArr[resultPos] = (char) byte1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void j(byte byte1, byte byte2, byte byte3, char[] resultArr, int resultPos) throws InvalidProtocolBufferException {
            if (m(byte2) || ((byte1 == -32 && byte2 < -96) || ((byte1 == -19 && byte2 >= -96) || m(byte3)))) {
                throw InvalidProtocolBufferException.e();
            }
            resultArr[resultPos] = (char) (((byte1 & com.google.common.base.c.f81826q) << 12) | ((byte2 & okio.h1.f115764a) << 6) | (byte3 & okio.h1.f115764a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void k(byte byte1, byte byte2, char[] resultArr, int resultPos) throws InvalidProtocolBufferException {
            if (byte1 < -62 || m(byte2)) {
                throw InvalidProtocolBufferException.e();
            }
            resultArr[resultPos] = (char) (((byte1 & com.google.common.base.c.I) << 6) | (byte2 & okio.h1.f115764a));
        }

        private static char l(int codePoint) {
            return (char) ((codePoint >>> 10) + okio.h1.f115767d);
        }

        private static boolean m(byte b10) {
            return b10 > -65;
        }

        private static boolean n(byte b10) {
            return b10 >= 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean o(byte b10) {
            return b10 < -16;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean p(byte b10) {
            return b10 < -32;
        }

        private static char q(int codePoint) {
            return (char) ((codePoint & 1023) + okio.h1.f115768e);
        }

        private static int r(byte b10) {
            return b10 & okio.h1.f115764a;
        }
    }

    /* JADX INFO: compiled from: Utf8.java */
    static abstract class b {
        b() {
        }

        private static int m(final ByteBuffer buffer, int index, final int limit) {
            int iM = index + t4.m(buffer, index, limit);
            while (iM < limit) {
                int i10 = iM + 1;
                byte b10 = buffer.get(iM);
                if (b10 >= 0) {
                    iM = i10;
                } else if (b10 < -32) {
                    if (i10 >= limit) {
                        return b10;
                    }
                    if (b10 < -62 || buffer.get(i10) > -65) {
                        return -1;
                    }
                    iM += 2;
                } else {
                    if (b10 >= -16) {
                        if (i10 >= limit - 2) {
                            return t4.q(buffer, b10, i10, limit - i10);
                        }
                        int i11 = iM + 2;
                        byte b11 = buffer.get(i10);
                        if (b11 <= -65) {
                            if ((((b11 + 112) + (b10 << com.google.common.base.c.F)) >> 30) == 0) {
                                int i12 = iM + 3;
                                if (buffer.get(i11) <= -65) {
                                    iM += 4;
                                    if (buffer.get(i12) > -65) {
                                    }
                                }
                            }
                        }
                        return -1;
                    }
                    if (i10 >= limit - 1) {
                        return t4.q(buffer, b10, i10, limit - i10);
                    }
                    int i13 = iM + 2;
                    byte b12 = buffer.get(i10);
                    if (b12 > -65 || ((b10 == -32 && b12 < -96) || ((b10 == -19 && b12 >= -96) || buffer.get(i13) > -65))) {
                        return -1;
                    }
                    iM += 3;
                }
            }
            return 0;
        }

        final String a(ByteBuffer buffer, int index, int size) throws InvalidProtocolBufferException {
            if (buffer.hasArray()) {
                return b(buffer.array(), buffer.arrayOffset() + index, size);
            }
            return buffer.isDirect() ? d(buffer, index, size) : c(buffer, index, size);
        }

        abstract String b(byte[] bytes, int index, int size) throws InvalidProtocolBufferException;

        final String c(ByteBuffer buffer, int index, int size) throws InvalidProtocolBufferException {
            if ((index | size | ((buffer.limit() - index) - size)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(buffer.limit()), Integer.valueOf(index), Integer.valueOf(size)));
            }
            int i10 = index + size;
            char[] cArr = new char[size];
            int i11 = 0;
            while (index < i10) {
                byte b10 = buffer.get(index);
                if (b10 < 0) {
                    break;
                }
                index++;
                cArr[i11] = (char) b10;
                i11++;
            }
            int i12 = i11;
            while (index < i10) {
                int i13 = index + 1;
                byte b11 = buffer.get(index);
                if (b11 >= 0) {
                    int i14 = i12 + 1;
                    cArr[i12] = (char) b11;
                    int i15 = i13;
                    while (i15 < i10) {
                        byte b12 = buffer.get(i15);
                        if (b12 < 0) {
                            break;
                        }
                        i15++;
                        cArr[i14] = (char) b12;
                        i14++;
                    }
                    i12 = i14;
                    index = i15;
                } else if (a.p(b11)) {
                    if (i13 >= i10) {
                        throw InvalidProtocolBufferException.e();
                    }
                    index += 2;
                    a.k(b11, buffer.get(i13), cArr, i12);
                    i12++;
                } else if (a.o(b11)) {
                    if (i13 >= i10 - 1) {
                        throw InvalidProtocolBufferException.e();
                    }
                    int i16 = index + 2;
                    index += 3;
                    a.j(b11, buffer.get(i13), buffer.get(i16), cArr, i12);
                    i12++;
                } else {
                    if (i13 >= i10 - 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    byte b13 = buffer.get(i13);
                    int i17 = index + 3;
                    byte b14 = buffer.get(index + 2);
                    index += 4;
                    a.h(b11, b13, b14, buffer.get(i17), cArr, i12);
                    i12 += 2;
                }
            }
            return new String(cArr, 0, i12);
        }

        abstract String d(ByteBuffer buffer, int index, int size) throws InvalidProtocolBufferException;

        abstract int e(String in, byte[] out, int offset, int length);

        final void f(String in, ByteBuffer out) {
            if (out.hasArray()) {
                int iArrayOffset = out.arrayOffset();
                out.position(t4.i(in, out.array(), out.position() + iArrayOffset, out.remaining()) - iArrayOffset);
            } else if (out.isDirect()) {
                h(in, out);
            } else {
                g(in, out);
            }
        }

        final void g(String in, ByteBuffer out) {
            int i10;
            int length = in.length();
            int iPosition = out.position();
            int i11 = 0;
            while (i11 < length) {
                try {
                    char cCharAt = in.charAt(i11);
                    if (cCharAt >= 128) {
                        break;
                    }
                    out.put(iPosition + i11, (byte) cCharAt);
                    i11++;
                } catch (IndexOutOfBoundsException unused) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + in.charAt(i11) + " at index " + (Math.max(i11, (iPosition - out.position()) + 1) + out.position()));
                }
            }
            if (i11 == length) {
                out.position(iPosition + i11);
                return;
            }
            iPosition += i11;
            while (i11 < length) {
                char cCharAt2 = in.charAt(i11);
                if (cCharAt2 < 128) {
                    out.put(iPosition, (byte) cCharAt2);
                } else if (cCharAt2 < 2048) {
                    int i12 = iPosition + 1;
                    try {
                        out.put(iPosition, (byte) ((cCharAt2 >>> 6) | 192));
                        out.put(i12, (byte) ((cCharAt2 & '?') | 128));
                        iPosition = i12;
                    } catch (IndexOutOfBoundsException unused2) {
                        iPosition = i12;
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + in.charAt(i11) + " at index " + (Math.max(i11, (iPosition - out.position()) + 1) + out.position()));
                    }
                } else {
                    if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                        int i13 = i11 + 1;
                        if (i13 != length) {
                            try {
                                char cCharAt3 = in.charAt(i13);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    int i14 = iPosition + 1;
                                    try {
                                        out.put(iPosition, (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A));
                                        i10 = iPosition + 2;
                                    } catch (IndexOutOfBoundsException unused3) {
                                        iPosition = i14;
                                        i11 = i13;
                                        throw new ArrayIndexOutOfBoundsException("Failed writing " + in.charAt(i11) + " at index " + (Math.max(i11, (iPosition - out.position()) + 1) + out.position()));
                                    }
                                    try {
                                        out.put(i14, (byte) (((codePoint >>> 12) & 63) | 128));
                                        iPosition += 3;
                                        out.put(i10, (byte) (((codePoint >>> 6) & 63) | 128));
                                        out.put(iPosition, (byte) ((codePoint & 63) | 128));
                                        i11 = i13;
                                    } catch (IndexOutOfBoundsException unused4) {
                                        i11 = i13;
                                        iPosition = i10;
                                        throw new ArrayIndexOutOfBoundsException("Failed writing " + in.charAt(i11) + " at index " + (Math.max(i11, (iPosition - out.position()) + 1) + out.position()));
                                    }
                                } else {
                                    i11 = i13;
                                }
                            } catch (IndexOutOfBoundsException unused5) {
                            }
                        }
                        throw new d(i11, length);
                    }
                    int i15 = iPosition + 1;
                    out.put(iPosition, (byte) ((cCharAt2 >>> '\f') | 224));
                    iPosition += 2;
                    out.put(i15, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    out.put(iPosition, (byte) ((cCharAt2 & '?') | 128));
                }
                i11++;
                iPosition++;
            }
            out.position(iPosition);
        }

        abstract void h(String in, ByteBuffer out);

        final boolean i(ByteBuffer buffer, int index, int limit) {
            return k(0, buffer, index, limit) == 0;
        }

        final boolean j(byte[] bytes, int index, int limit) {
            return l(0, bytes, index, limit) == 0;
        }

        final int k(final int state, final ByteBuffer buffer, int index, final int limit) {
            if (!buffer.hasArray()) {
                return buffer.isDirect() ? o(state, buffer, index, limit) : n(state, buffer, index, limit);
            }
            int iArrayOffset = buffer.arrayOffset();
            return l(state, buffer.array(), index + iArrayOffset, iArrayOffset + limit);
        }

        abstract int l(int state, byte[] bytes, int index, int limit);

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0017, code lost:
        
            if (r8.get(r9) > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x004c, code lost:
        
            if (r8.get(r9) > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
        
            if (r8.get(r7) > (-65)) goto L53;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        final int n(final int state, final ByteBuffer buffer, int index, final int limit) {
            byte b10;
            int i10;
            int i11;
            if (state != 0) {
                if (index >= limit) {
                    return state;
                }
                byte b11 = (byte) state;
                if (b11 < -32) {
                    if (b11 >= -62) {
                        i11 = index + 1;
                    }
                    return -1;
                }
                if (b11 < -16) {
                    byte b12 = (byte) (~(state >> 8));
                    if (b12 == 0) {
                        int i12 = index + 1;
                        byte b13 = buffer.get(index);
                        if (i12 >= limit) {
                            return t4.o(b11, b13);
                        }
                        index = i12;
                        b12 = b13;
                    }
                    if (b12 <= -65 && ((b11 != -32 || b12 >= -96) && (b11 != -19 || b12 < -96))) {
                        i11 = index + 1;
                    }
                    return -1;
                }
                byte b14 = (byte) (~(state >> 8));
                if (b14 == 0) {
                    i10 = index + 1;
                    b14 = buffer.get(index);
                    if (i10 >= limit) {
                        return t4.o(b11, b14);
                    }
                    b10 = 0;
                } else {
                    b10 = (byte) (state >> 16);
                    i10 = index;
                }
                if (b10 == 0) {
                    int i13 = i10 + 1;
                    byte b15 = buffer.get(i10);
                    if (i13 >= limit) {
                        return t4.p(b11, b14, b15);
                    }
                    b10 = b15;
                    i10 = i13;
                }
                if (b14 <= -65) {
                    if ((((b14 + 112) + (b11 << com.google.common.base.c.F)) >> 30) == 0 && b10 <= -65) {
                        index = i10 + 1;
                    }
                }
                return -1;
                index = i11;
            }
            return m(buffer, index, limit);
        }

        abstract int o(final int state, final ByteBuffer buffer, int index, final int limit);
    }

    /* JADX INFO: compiled from: Utf8.java */
    static final class c extends b {
        c() {
        }

        private static int p(byte[] bytes, int index, int limit) {
            while (index < limit && bytes[index] >= 0) {
                index++;
            }
            if (index >= limit) {
                return 0;
            }
            return q(bytes, index, limit);
        }

        private static int q(byte[] bytes, int index, int limit) {
            while (index < limit) {
                int i10 = index + 1;
                byte b10 = bytes[index];
                if (b10 < 0) {
                    if (b10 < -32) {
                        if (i10 >= limit) {
                            return b10;
                        }
                        if (b10 >= -62) {
                            index += 2;
                            if (bytes[i10] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b10 < -16) {
                        if (i10 >= limit - 1) {
                            return t4.r(bytes, i10, limit);
                        }
                        int i11 = index + 2;
                        byte b11 = bytes[i10];
                        if (b11 <= -65 && ((b10 != -32 || b11 >= -96) && (b10 != -19 || b11 < -96))) {
                            index += 3;
                            if (bytes[i11] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (i10 >= limit - 2) {
                        return t4.r(bytes, i10, limit);
                    }
                    int i12 = index + 2;
                    byte b12 = bytes[i10];
                    if (b12 <= -65) {
                        if ((((b12 + 112) + (b10 << com.google.common.base.c.F)) >> 30) == 0) {
                            int i13 = index + 3;
                            if (bytes[i12] <= -65) {
                                index += 4;
                                if (bytes[i13] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                index = i10;
            }
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t4.b
        String b(byte[] bytes, int index, int size) throws InvalidProtocolBufferException {
            if ((index | size | ((bytes.length - index) - size)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bytes.length), Integer.valueOf(index), Integer.valueOf(size)));
            }
            int i10 = index + size;
            char[] cArr = new char[size];
            int i11 = 0;
            while (index < i10) {
                byte b10 = bytes[index];
                if (b10 < 0) {
                    break;
                }
                index++;
                cArr[i11] = (char) b10;
                i11++;
            }
            int i12 = i11;
            while (index < i10) {
                int i13 = index + 1;
                byte b11 = bytes[index];
                if (b11 >= 0) {
                    int i14 = i12 + 1;
                    cArr[i12] = (char) b11;
                    int i15 = i13;
                    while (i15 < i10) {
                        byte b12 = bytes[i15];
                        if (b12 < 0) {
                            break;
                        }
                        i15++;
                        cArr[i14] = (char) b12;
                        i14++;
                    }
                    i12 = i14;
                    index = i15;
                } else if (a.p(b11)) {
                    if (i13 >= i10) {
                        throw InvalidProtocolBufferException.e();
                    }
                    index += 2;
                    a.k(b11, bytes[i13], cArr, i12);
                    i12++;
                } else if (a.o(b11)) {
                    if (i13 >= i10 - 1) {
                        throw InvalidProtocolBufferException.e();
                    }
                    int i16 = index + 2;
                    index += 3;
                    a.j(b11, bytes[i13], bytes[i16], cArr, i12);
                    i12++;
                } else {
                    if (i13 >= i10 - 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    byte b13 = bytes[i13];
                    int i17 = index + 3;
                    byte b14 = bytes[index + 2];
                    index += 4;
                    a.h(b11, b13, b14, bytes[i17], cArr, i12);
                    i12 += 2;
                }
            }
            return new String(cArr, 0, i12);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t4.b
        String d(ByteBuffer buffer, int index, int size) throws InvalidProtocolBufferException {
            return c(buffer, index, size);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t4.b
        int e(String in, byte[] out, int offset, int length) {
            int i10;
            int i11;
            char cCharAt;
            int length2 = in.length();
            int i12 = length + offset;
            int i13 = 0;
            while (i13 < length2 && (i11 = i13 + offset) < i12 && (cCharAt = in.charAt(i13)) < 128) {
                out[i11] = (byte) cCharAt;
                i13++;
            }
            if (i13 == length2) {
                return offset + length2;
            }
            int i14 = offset + i13;
            while (i13 < length2) {
                char cCharAt2 = in.charAt(i13);
                if (cCharAt2 < 128 && i14 < i12) {
                    out[i14] = (byte) cCharAt2;
                    i14++;
                } else if (cCharAt2 < 2048 && i14 <= i12 - 2) {
                    int i15 = i14 + 1;
                    out[i14] = (byte) ((cCharAt2 >>> 6) | 960);
                    i14 += 2;
                    out[i15] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i14 > i12 - 3) {
                        if (i14 > i12 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i10 = i13 + 1) == in.length() || !Character.isSurrogatePair(cCharAt2, in.charAt(i10)))) {
                                throw new d(i13, length2);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i14);
                        }
                        int i16 = i13 + 1;
                        if (i16 != in.length()) {
                            char cCharAt3 = in.charAt(i16);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                out[i14] = (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A);
                                out[i14 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i17 = i14 + 3;
                                out[i14 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i14 += 4;
                                out[i17] = (byte) ((codePoint & 63) | 128);
                                i13 = i16;
                            } else {
                                i13 = i16;
                            }
                        }
                        throw new d(i13 - 1, length2);
                    }
                    out[i14] = (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h);
                    int i18 = i14 + 2;
                    out[i14 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i14 += 3;
                    out[i18] = (byte) ((cCharAt2 & '?') | 128);
                }
                i13++;
            }
            return i14;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t4.b
        void h(String in, ByteBuffer out) {
            g(in, out);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
        
            if (r8[r9] > (-65)) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
        
            if (r8[r9] > (-65)) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
        
            if (r8[r7] > (-65)) goto L53;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.t4.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int l(int state, byte[] bytes, int index, int limit) {
            byte b10;
            int i10;
            int i11;
            if (state != 0) {
                if (index >= limit) {
                    return state;
                }
                byte b11 = (byte) state;
                if (b11 < -32) {
                    if (b11 >= -62) {
                        i11 = index + 1;
                    }
                    return -1;
                }
                if (b11 < -16) {
                    byte b12 = (byte) (~(state >> 8));
                    if (b12 == 0) {
                        int i12 = index + 1;
                        byte b13 = bytes[index];
                        if (i12 >= limit) {
                            return t4.o(b11, b13);
                        }
                        index = i12;
                        b12 = b13;
                    }
                    if (b12 <= -65 && ((b11 != -32 || b12 >= -96) && (b11 != -19 || b12 < -96))) {
                        i11 = index + 1;
                    }
                    return -1;
                }
                byte b14 = (byte) (~(state >> 8));
                if (b14 == 0) {
                    i10 = index + 1;
                    b14 = bytes[index];
                    if (i10 >= limit) {
                        return t4.o(b11, b14);
                    }
                    b10 = 0;
                } else {
                    b10 = (byte) (state >> 16);
                    i10 = index;
                }
                if (b10 == 0) {
                    int i13 = i10 + 1;
                    byte b15 = bytes[i10];
                    if (i13 >= limit) {
                        return t4.p(b11, b14, b15);
                    }
                    b10 = b15;
                    i10 = i13;
                }
                if (b14 <= -65) {
                    if ((((b14 + 112) + (b11 << com.google.common.base.c.F)) >> 30) == 0 && b10 <= -65) {
                        index = i10 + 1;
                    }
                }
                return -1;
                index = i11;
            }
            return p(bytes, index, limit);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t4.b
        int o(int state, ByteBuffer buffer, int index, int limit) {
            return n(state, buffer, index, limit);
        }
    }

    /* JADX INFO: compiled from: Utf8.java */
    static class d extends IllegalArgumentException {
        d(int index, int length) {
            super(androidx.compose.foundation.text.input.j.a("Unpaired surrogate at index ", index, " of ", length));
        }
    }

    /* JADX INFO: compiled from: Utf8.java */
    static final class e extends b {
        e() {
        }

        static boolean p() {
            return s4.U() && s4.V();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
        
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static int q(long address, int remaining) {
            int iS = s(address, remaining);
            long j10 = address + ((long) iS);
            int i10 = remaining - iS;
            while (true) {
                byte bA = 0;
                while (true) {
                    if (i10 <= 0) {
                        break;
                    }
                    long j11 = j10 + 1;
                    bA = s4.A(j10);
                    if (bA < 0) {
                        j10 = j11;
                        break;
                    }
                    i10--;
                    j10 = j11;
                }
                if (i10 != 0) {
                    int i11 = i10 - 1;
                    if (bA >= -32) {
                        if (bA >= -16) {
                            if (i11 >= 3) {
                                i10 -= 4;
                                long j12 = 1 + j10;
                                byte bA2 = s4.A(j10);
                                if (bA2 > -65) {
                                    break;
                                }
                                if ((((bA2 + 112) + (bA << com.google.common.base.c.F)) >> 30) != 0) {
                                    break;
                                }
                                long j13 = 2 + j10;
                                if (s4.A(j12) > -65) {
                                    break;
                                }
                                j10 += 3;
                                if (s4.A(j13) > -65) {
                                    break;
                                }
                            } else {
                                return u(j10, bA, i11);
                            }
                        } else {
                            if (i11 < 2) {
                                return u(j10, bA, i11);
                            }
                            i10 -= 3;
                            long j14 = 1 + j10;
                            byte bA3 = s4.A(j10);
                            if (bA3 > -65 || ((bA == -32 && bA3 < -96) || (bA == -19 && bA3 >= -96))) {
                                break;
                            }
                            j10 += 2;
                            if (s4.A(j14) > -65) {
                                break;
                            }
                        }
                    } else if (i11 != 0) {
                        i10 -= 2;
                        if (bA < -62) {
                            break;
                        }
                        long j15 = 1 + j10;
                        if (s4.A(j10) > -65) {
                            break;
                        }
                        j10 = j15;
                    } else {
                        return bA;
                    }
                } else {
                    return 0;
                }
            }
            return -1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0039, code lost:
        
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0064, code lost:
        
            return -1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static int r(final byte[] bytes, long offset, int remaining) {
            int iT = t(bytes, offset, remaining);
            int i10 = remaining - iT;
            long j10 = offset + ((long) iT);
            while (true) {
                byte bC = 0;
                while (true) {
                    if (i10 <= 0) {
                        break;
                    }
                    long j11 = j10 + 1;
                    bC = s4.C(bytes, j10);
                    if (bC < 0) {
                        j10 = j11;
                        break;
                    }
                    i10--;
                    j10 = j11;
                }
                if (i10 != 0) {
                    int i11 = i10 - 1;
                    if (bC >= -32) {
                        if (bC >= -16) {
                            if (i11 >= 3) {
                                i10 -= 4;
                                long j12 = 1 + j10;
                                byte bC2 = s4.C(bytes, j10);
                                if (bC2 > -65) {
                                    break;
                                }
                                if ((((bC2 + 112) + (bC << com.google.common.base.c.F)) >> 30) != 0) {
                                    break;
                                }
                                long j13 = 2 + j10;
                                if (s4.C(bytes, j12) > -65) {
                                    break;
                                }
                                j10 += 3;
                                if (s4.C(bytes, j13) > -65) {
                                    break;
                                }
                            } else {
                                return v(bytes, bC, j10, i11);
                            }
                        } else {
                            if (i11 < 2) {
                                return v(bytes, bC, j10, i11);
                            }
                            i10 -= 3;
                            long j14 = 1 + j10;
                            byte bC3 = s4.C(bytes, j10);
                            if (bC3 > -65 || ((bC == -32 && bC3 < -96) || (bC == -19 && bC3 >= -96))) {
                                break;
                            }
                            j10 += 2;
                            if (s4.C(bytes, j14) > -65) {
                                break;
                            }
                        }
                    } else if (i11 != 0) {
                        i10 -= 2;
                        if (bC < -62) {
                            break;
                        }
                        long j15 = 1 + j10;
                        if (s4.C(bytes, j10) > -65) {
                            break;
                        }
                        j10 = j15;
                    } else {
                        return bC;
                    }
                } else {
                    return 0;
                }
            }
            return -1;
        }

        private static int s(long address, final int maxChars) {
            if (maxChars < 16) {
                return 0;
            }
            int i10 = (int) ((-address) & 7);
            int i11 = i10;
            while (i11 > 0) {
                long j10 = 1 + address;
                if (s4.A(address) < 0) {
                    return i10 - i11;
                }
                i11--;
                address = j10;
            }
            int i12 = maxChars - i10;
            while (i12 >= 8 && (s4.M(address) & (-9187201950435737472L)) == 0) {
                address += 8;
                i12 -= 8;
            }
            return maxChars - i12;
        }

        private static int t(byte[] bytes, long offset, final int maxChars) {
            int i10 = 0;
            if (maxChars < 16) {
                return 0;
            }
            int i11 = 8 - (((int) offset) & 7);
            while (i10 < i11) {
                long j10 = 1 + offset;
                if (s4.C(bytes, offset) < 0) {
                    return i10;
                }
                i10++;
                offset = j10;
            }
            while (true) {
                int i12 = i10 + 8;
                if (i12 > maxChars || (s4.N(bytes, s4.f87092h + offset) & (-9187201950435737472L)) != 0) {
                    break;
                }
                offset += 8;
                i10 = i12;
            }
            while (i10 < maxChars) {
                long j11 = offset + 1;
                if (s4.C(bytes, offset) < 0) {
                    return i10;
                }
                i10++;
                offset = j11;
            }
            return maxChars;
        }

        private static int u(long address, final int byte1, int remaining) {
            if (remaining == 0) {
                return t4.n(byte1);
            }
            if (remaining == 1) {
                return t4.o(byte1, s4.A(address));
            }
            if (remaining == 2) {
                return t4.p(byte1, s4.A(address), s4.A(address + 1));
            }
            throw new AssertionError();
        }

        private static int v(byte[] bytes, int byte1, long offset, int remaining) {
            if (remaining == 0) {
                return t4.n(byte1);
            }
            if (remaining == 1) {
                return t4.o(byte1, s4.C(bytes, offset));
            }
            if (remaining == 2) {
                return t4.p(byte1, s4.C(bytes, offset), s4.C(bytes, offset + 1));
            }
            throw new AssertionError();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t4.b
        String b(byte[] bytes, int index, int size) throws InvalidProtocolBufferException {
            Charset charset = r1.f86999b;
            String str = new String(bytes, index, size, charset);
            if (str.indexOf(okio.h1.f115766c) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bytes, index, size + index))) {
                throw InvalidProtocolBufferException.e();
            }
            return str;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t4.b
        String d(ByteBuffer buffer, int index, int size) throws InvalidProtocolBufferException {
            byte bA;
            byte bA2;
            if ((index | size | ((buffer.limit() - index) - size)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(buffer.limit()), Integer.valueOf(index), Integer.valueOf(size)));
            }
            long jK = s4.k(buffer) + ((long) index);
            long j10 = ((long) size) + jK;
            char[] cArr = new char[size];
            int i10 = 0;
            while (jK < j10 && (bA2 = s4.A(jK)) >= 0) {
                jK++;
                cArr[i10] = (char) bA2;
                i10++;
            }
            int i11 = i10;
            while (jK < j10) {
                long j11 = jK + 1;
                byte bA3 = s4.A(jK);
                if (bA3 >= 0) {
                    int i12 = i11 + 1;
                    cArr[i11] = (char) bA3;
                    long j12 = j11;
                    while (j12 < j10 && (bA = s4.A(j12)) >= 0) {
                        j12++;
                        cArr[i12] = (char) bA;
                        i12++;
                    }
                    i11 = i12;
                    jK = j12;
                } else if (a.p(bA3)) {
                    if (j11 >= j10) {
                        throw InvalidProtocolBufferException.e();
                    }
                    jK += 2;
                    a.k(bA3, s4.A(j11), cArr, i11);
                    i11++;
                } else if (a.o(bA3)) {
                    if (j11 >= j10 - 1) {
                        throw InvalidProtocolBufferException.e();
                    }
                    long j13 = 2 + jK;
                    jK += 3;
                    a.j(bA3, s4.A(j11), s4.A(j13), cArr, i11);
                    i11++;
                } else {
                    if (j11 >= j10 - 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    byte bA4 = s4.A(j11);
                    long j14 = jK + 3;
                    byte bA5 = s4.A(2 + jK);
                    jK += 4;
                    a.h(bA3, bA4, bA5, s4.A(j14), cArr, i11);
                    i11 += 2;
                }
            }
            return new String(cArr, 0, i11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t4.b
        int e(final String in, final byte[] out, final int offset, final int length) {
            long j10;
            long j11;
            long j12;
            int i10;
            char cCharAt;
            long j13 = offset;
            long j14 = ((long) length) + j13;
            int length2 = in.length();
            if (length2 > length || out.length - length < offset) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + in.charAt(length2 - 1) + " at index " + (offset + length));
            }
            int i11 = 0;
            while (true) {
                j10 = 1;
                if (i11 >= length2 || (cCharAt = in.charAt(i11)) >= 128) {
                    break;
                }
                s4.g0(out, j13, (byte) cCharAt);
                i11++;
                j13 = 1 + j13;
            }
            if (i11 == length2) {
                return (int) j13;
            }
            while (i11 < length2) {
                char cCharAt2 = in.charAt(i11);
                if (cCharAt2 < 128 && j13 < j14) {
                    s4.g0(out, j13, (byte) cCharAt2);
                    j12 = j14;
                    j11 = j10;
                    j13 += j10;
                } else if (cCharAt2 >= 2048 || j13 > j14 - 2) {
                    j11 = j10;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j13 > j14 - 3) {
                        j12 = j14;
                        if (j13 > j12 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i10 = i11 + 1) == length2 || !Character.isSurrogatePair(cCharAt2, in.charAt(i10)))) {
                                throw new d(i11, length2);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j13);
                        }
                        int i12 = i11 + 1;
                        if (i12 != length2) {
                            char cCharAt3 = in.charAt(i12);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                s4.g0(out, j13, (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A));
                                s4.g0(out, j13 + j11, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j15 = j13 + 3;
                                s4.g0(out, j13 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j13 += 4;
                                s4.g0(out, j15, (byte) ((codePoint & 63) | 128));
                                i11 = i12;
                            } else {
                                i11 = i12;
                            }
                        }
                        throw new d(i11 - 1, length2);
                    }
                    s4.g0(out, j13, (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h));
                    long j16 = j13 + 2;
                    j12 = j14;
                    s4.g0(out, j13 + j11, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j13 += 3;
                    s4.g0(out, j16, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j11 = j10;
                    long j17 = j13 + j11;
                    s4.g0(out, j13, (byte) ((cCharAt2 >>> 6) | 960));
                    j13 += 2;
                    s4.g0(out, j17, (byte) ((cCharAt2 & '?') | 128));
                    j12 = j14;
                }
                i11++;
                j10 = j11;
                j14 = j12;
            }
            return (int) j13;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t4.b
        void h(String in, ByteBuffer out) {
            long j10;
            char c10;
            long j11;
            long j12;
            long j13;
            int i10;
            char c11;
            char cCharAt;
            long jK = s4.k(out);
            long jPosition = ((long) out.position()) + jK;
            long jLimit = ((long) out.limit()) + jK;
            int length = in.length();
            if (length > jLimit - jPosition) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + in.charAt(length - 1) + " at index " + out.limit());
            }
            int i11 = 0;
            while (true) {
                j10 = 1;
                c10 = 128;
                if (i11 >= length || (cCharAt = in.charAt(i11)) >= 128) {
                    break;
                }
                s4.e0(jPosition, (byte) cCharAt);
                i11++;
                jPosition = 1 + jPosition;
            }
            if (i11 == length) {
                out.position((int) (jPosition - jK));
                return;
            }
            while (i11 < length) {
                char cCharAt2 = in.charAt(i11);
                if (cCharAt2 >= c10 || jPosition >= jLimit) {
                    j11 = j10;
                    if (cCharAt2 < 2048 && jPosition <= jLimit - 2) {
                        long j14 = jPosition + j11;
                        s4.e0(jPosition, (byte) ((cCharAt2 >>> 6) | 960));
                        jPosition += 2;
                        s4.e0(j14, (byte) ((cCharAt2 & '?') | 128));
                        j12 = jK;
                        j13 = jLimit;
                    } else {
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || jPosition > jLimit - 3) {
                            j12 = jK;
                            j13 = jLimit;
                            if (jPosition > j13 - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i10 = i11 + 1) == length || !Character.isSurrogatePair(cCharAt2, in.charAt(i10)))) {
                                    throw new d(i11, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + jPosition);
                            }
                            int i12 = i11 + 1;
                            if (i12 != length) {
                                char cCharAt3 = in.charAt(i12);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    s4.e0(jPosition, (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A));
                                    c11 = 128;
                                    s4.e0(jPosition + j11, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j15 = jPosition + 3;
                                    s4.e0(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    jPosition += 4;
                                    s4.e0(j15, (byte) ((codePoint & 63) | 128));
                                    i11 = i12;
                                } else {
                                    i11 = i12;
                                }
                            }
                            throw new d(i11 - 1, length);
                        }
                        s4.e0(jPosition, (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h));
                        j12 = jK;
                        long j16 = jPosition + 2;
                        j13 = jLimit;
                        s4.e0(jPosition + j11, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        jPosition += 3;
                        s4.e0(j16, (byte) ((cCharAt2 & '?') | 128));
                    }
                    c11 = 128;
                } else {
                    s4.e0(jPosition, (byte) cCharAt2);
                    j12 = jK;
                    j13 = jLimit;
                    c11 = c10;
                    jPosition += j10;
                    j11 = j10;
                }
                i11++;
                c10 = c11;
                j10 = j11;
                jK = j12;
                jLimit = j13;
            }
            out.position((int) (jPosition - jK));
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.s4.C(r12, r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.s4.C(r12, r0) > (-65)) goto L59;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.t4.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int l(int state, byte[] bytes, final int index, final int limit) {
            byte bC;
            long j10;
            if ((index | limit | (bytes.length - limit)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bytes.length), Integer.valueOf(index), Integer.valueOf(limit)));
            }
            long j11 = index;
            long j12 = limit;
            if (state != 0) {
                if (j11 >= j12) {
                    return state;
                }
                byte b10 = (byte) state;
                if (b10 < -32) {
                    if (b10 >= -62) {
                        long j13 = 1 + j11;
                        if (s4.C(bytes, j11) <= -65) {
                            j11 = j13;
                        }
                    }
                    return -1;
                }
                if (b10 < -16) {
                    byte bC2 = (byte) (~(state >> 8));
                    if (bC2 == 0) {
                        long j14 = j11 + 1;
                        bC2 = s4.C(bytes, j11);
                        if (j14 >= j12) {
                            return t4.o(b10, bC2);
                        }
                        j11 = j14;
                    }
                    if (bC2 <= -65 && ((b10 != -32 || bC2 >= -96) && (b10 != -19 || bC2 < -96))) {
                        j10 = j11 + 1;
                    }
                    return -1;
                }
                byte bC3 = (byte) (~(state >> 8));
                if (bC3 == 0) {
                    long j15 = j11 + 1;
                    bC3 = s4.C(bytes, j11);
                    if (j15 >= j12) {
                        return t4.o(b10, bC3);
                    }
                    bC = 0;
                    j11 = j15;
                } else {
                    bC = (byte) (state >> 16);
                }
                if (bC == 0) {
                    long j16 = j11 + 1;
                    bC = s4.C(bytes, j11);
                    if (j16 >= j12) {
                        return t4.p(b10, bC3, bC);
                    }
                    j11 = j16;
                }
                if (bC3 <= -65) {
                    if ((((bC3 + 112) + (b10 << com.google.common.base.c.F)) >> 30) == 0 && bC <= -65) {
                        j10 = j11 + 1;
                    }
                }
                return -1;
                j11 = j10;
            }
            return r(bytes, j11, (int) (j12 - j11));
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.s4.A(r0) > (-65)) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0061, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.s4.A(r0) > (-65)) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
        
            if (com.google.crypto.tink.shaded.protobuf.s4.A(r0) > (-65)) goto L57;
         */
        @Override // com.google.crypto.tink.shaded.protobuf.t4.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int o(final int state, ByteBuffer buffer, final int index, final int limit) {
            byte bA;
            long j10;
            if ((index | limit | (buffer.limit() - limit)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(buffer.limit()), Integer.valueOf(index), Integer.valueOf(limit)));
            }
            long jK = s4.k(buffer) + ((long) index);
            long j11 = ((long) (limit - index)) + jK;
            if (state != 0) {
                if (jK >= j11) {
                    return state;
                }
                byte b10 = (byte) state;
                if (b10 < -32) {
                    if (b10 >= -62) {
                        j10 = 1 + jK;
                    }
                    return -1;
                }
                if (b10 < -16) {
                    byte bA2 = (byte) (~(state >> 8));
                    if (bA2 == 0) {
                        long j12 = jK + 1;
                        bA2 = s4.A(jK);
                        if (j12 >= j11) {
                            return t4.o(b10, bA2);
                        }
                        jK = j12;
                    }
                    if (bA2 <= -65 && ((b10 != -32 || bA2 >= -96) && (b10 != -19 || bA2 < -96))) {
                        j10 = 1 + jK;
                    }
                    return -1;
                }
                byte bA3 = (byte) (~(state >> 8));
                if (bA3 == 0) {
                    long j13 = jK + 1;
                    bA3 = s4.A(jK);
                    if (j13 >= j11) {
                        return t4.o(b10, bA3);
                    }
                    bA = 0;
                    jK = j13;
                } else {
                    bA = (byte) (state >> 16);
                }
                if (bA == 0) {
                    long j14 = jK + 1;
                    bA = s4.A(jK);
                    if (j14 >= j11) {
                        return t4.p(b10, bA3, bA);
                    }
                    jK = j14;
                }
                if (bA3 <= -65) {
                    if ((((bA3 + 112) + (b10 << com.google.common.base.c.F)) >> 30) == 0 && bA <= -65) {
                        j10 = 1 + jK;
                    }
                }
                return -1;
                jK = j10;
            }
            return q(jK, (int) (j11 - jK));
        }
    }

    static {
        f87115a = (!e.p() || com.google.crypto.tink.shaded.protobuf.e.c()) ? new c() : new e();
    }

    private t4() {
    }

    static String g(ByteBuffer buffer, int index, int size) throws InvalidProtocolBufferException {
        return f87115a.a(buffer, index, size);
    }

    static String h(byte[] bytes, int index, int size) throws InvalidProtocolBufferException {
        return f87115a.b(bytes, index, size);
    }

    static int i(String in, byte[] out, int offset, int length) {
        return f87115a.e(in, out, offset, length);
    }

    static void j(String in, ByteBuffer out) {
        f87115a.f(in, out);
    }

    static int k(String string) {
        int length = string.length();
        int i10 = 0;
        while (i10 < length && string.charAt(i10) < 128) {
            i10++;
        }
        int iL = length;
        while (true) {
            if (i10 < length) {
                char cCharAt = string.charAt(i10);
                if (cCharAt >= 2048) {
                    iL += l(string, i10);
                    break;
                }
                iL += (127 - cCharAt) >>> 31;
                i10++;
            } else {
                break;
            }
        }
        if (iL >= length) {
            return iL;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iL) + 4294967296L));
    }

    private static int l(String string, int start) {
        int length = string.length();
        int i10 = 0;
        while (start < length) {
            char cCharAt = string.charAt(start);
            if (cCharAt < 2048) {
                i10 += (127 - cCharAt) >>> 31;
            } else {
                i10 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(string, start) < 65536) {
                        throw new d(start, length);
                    }
                    start++;
                }
            }
            start++;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(ByteBuffer buffer, int index, int limit) {
        int i10 = limit - 7;
        int i11 = index;
        while (i11 < i10 && (buffer.getLong(i11) & (-9187201950435737472L)) == 0) {
            i11 += 8;
        }
        return i11 - index;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n(int byte1) {
        if (byte1 > -12) {
            return -1;
        }
        return byte1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int o(int byte1, int byte2) {
        if (byte1 > -12 || byte2 > -65) {
            return -1;
        }
        return byte1 ^ (byte2 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int p(int byte1, int byte2, int byte3) {
        if (byte1 > -12 || byte2 > -65 || byte3 > -65) {
            return -1;
        }
        return (byte1 ^ (byte2 << 8)) ^ (byte3 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int q(final ByteBuffer buffer, final int byte1, final int index, final int remaining) {
        if (remaining == 0) {
            return n(byte1);
        }
        if (remaining == 1) {
            return o(byte1, buffer.get(index));
        }
        if (remaining == 2) {
            return p(byte1, buffer.get(index), buffer.get(index + 1));
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int r(byte[] bytes, int index, int limit) {
        byte b10 = bytes[index - 1];
        int i10 = limit - index;
        if (i10 == 0) {
            return n(b10);
        }
        if (i10 == 1) {
            return o(b10, bytes[index]);
        }
        if (i10 == 2) {
            return p(b10, bytes[index], bytes[index + 1]);
        }
        throw new AssertionError();
    }

    static boolean s(ByteBuffer buffer) {
        return f87115a.k(0, buffer, buffer.position(), buffer.remaining()) == 0;
    }

    static boolean t(byte[] bytes) {
        return f87115a.j(bytes, 0, bytes.length);
    }

    static boolean u(byte[] bytes, int index, int limit) {
        return f87115a.j(bytes, index, limit);
    }

    static int v(int state, ByteBuffer buffer, int index, int limit) {
        return f87115a.k(state, buffer, index, limit);
    }

    static int w(int state, byte[] bytes, int index, int limit) {
        return f87115a.l(state, bytes, index, limit);
    }
}