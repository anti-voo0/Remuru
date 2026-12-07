package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Utf8.java */
/* JADX INFO: loaded from: classes2.dex */
final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f45105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f45106b = -9187201950435737472L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f45107c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f45108d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f45109e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f45110f = 16;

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
        public static void h(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws InvalidProtocolBufferException {
            if (!m(b11)) {
                if ((((b11 + 112) + (b10 << com.google.common.base.c.F)) >> 30) == 0 && !m(b12) && !m(b13)) {
                    int i11 = ((b10 & 7) << 18) | ((b11 & okio.h1.f115764a) << 12) | ((b12 & okio.h1.f115764a) << 6) | (b13 & okio.h1.f115764a);
                    cArr[i10] = l(i11);
                    cArr[i10 + 1] = q(i11);
                    return;
                }
            }
            throw InvalidProtocolBufferException.d();
        }

        private static void i(byte b10, char[] cArr, int i10) {
            cArr[i10] = (char) b10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void j(byte b10, byte b11, byte b12, char[] cArr, int i10) throws InvalidProtocolBufferException {
            if (m(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || m(b12)))) {
                throw InvalidProtocolBufferException.d();
            }
            cArr[i10] = (char) (((b10 & com.google.common.base.c.f81826q) << 12) | ((b11 & okio.h1.f115764a) << 6) | (b12 & okio.h1.f115764a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void k(byte b10, byte b11, char[] cArr, int i10) throws InvalidProtocolBufferException {
            if (b10 < -62 || m(b11)) {
                throw InvalidProtocolBufferException.d();
            }
            cArr[i10] = (char) (((b10 & com.google.common.base.c.I) << 6) | (b11 & okio.h1.f115764a));
        }

        private static char l(int i10) {
            return (char) ((i10 >>> 10) + okio.h1.f115767d);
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

        private static char q(int i10) {
            return (char) ((i10 & 1023) + okio.h1.f115768e);
        }

        private static int r(byte b10) {
            return b10 & okio.h1.f115764a;
        }
    }

    /* JADX INFO: compiled from: Utf8.java */
    static abstract class b {
        b() {
        }

        private static int m(ByteBuffer byteBuffer, int i10, int i11) {
            int iM = i10 + r4.m(byteBuffer, i10, i11);
            while (iM < i11) {
                int i12 = iM + 1;
                byte b10 = byteBuffer.get(iM);
                if (b10 >= 0) {
                    iM = i12;
                } else if (b10 < -32) {
                    if (i12 >= i11) {
                        return b10;
                    }
                    if (b10 < -62 || byteBuffer.get(i12) > -65) {
                        return -1;
                    }
                    iM += 2;
                } else {
                    if (b10 >= -16) {
                        if (i12 >= i11 - 2) {
                            return r4.q(byteBuffer, b10, i12, i11 - i12);
                        }
                        int i13 = iM + 2;
                        byte b11 = byteBuffer.get(i12);
                        if (b11 <= -65) {
                            if ((((b11 + 112) + (b10 << com.google.common.base.c.F)) >> 30) == 0) {
                                int i14 = iM + 3;
                                if (byteBuffer.get(i13) <= -65) {
                                    iM += 4;
                                    if (byteBuffer.get(i14) > -65) {
                                    }
                                }
                            }
                        }
                        return -1;
                    }
                    if (i12 >= i11 - 1) {
                        return r4.q(byteBuffer, b10, i12, i11 - i12);
                    }
                    int i15 = iM + 2;
                    byte b12 = byteBuffer.get(i12);
                    if (b12 > -65 || ((b10 == -32 && b12 < -96) || ((b10 == -19 && b12 >= -96) || byteBuffer.get(i15) > -65))) {
                        return -1;
                    }
                    iM += 3;
                }
            }
            return 0;
        }

        final String a(ByteBuffer byteBuffer, int i10, int i11) throws InvalidProtocolBufferException {
            if (byteBuffer.hasArray()) {
                return b(byteBuffer.array(), byteBuffer.arrayOffset() + i10, i11);
            }
            return byteBuffer.isDirect() ? d(byteBuffer, i10, i11) : c(byteBuffer, i10, i11);
        }

        abstract String b(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException;

        final String c(ByteBuffer byteBuffer, int i10, int i11) throws InvalidProtocolBufferException {
            if ((i10 | i11 | ((byteBuffer.limit() - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte b10 = byteBuffer.get(i10);
                if (b10 < 0) {
                    break;
                }
                i10++;
                cArr[i13] = (char) b10;
                i13++;
            }
            int i14 = i13;
            while (i10 < i12) {
                int i15 = i10 + 1;
                byte b11 = byteBuffer.get(i10);
                if (b11 >= 0) {
                    int i16 = i14 + 1;
                    cArr[i14] = (char) b11;
                    int i17 = i15;
                    while (i17 < i12) {
                        byte b12 = byteBuffer.get(i17);
                        if (b12 < 0) {
                            break;
                        }
                        i17++;
                        cArr[i16] = (char) b12;
                        i16++;
                    }
                    i14 = i16;
                    i10 = i17;
                } else if (a.p(b11)) {
                    if (i15 >= i12) {
                        throw InvalidProtocolBufferException.d();
                    }
                    i10 += 2;
                    a.k(b11, byteBuffer.get(i15), cArr, i14);
                    i14++;
                } else if (a.o(b11)) {
                    if (i15 >= i12 - 1) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int i18 = i10 + 2;
                    i10 += 3;
                    a.j(b11, byteBuffer.get(i15), byteBuffer.get(i18), cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    byte b13 = byteBuffer.get(i15);
                    int i19 = i10 + 3;
                    byte b14 = byteBuffer.get(i10 + 2);
                    i10 += 4;
                    a.h(b11, b13, b14, byteBuffer.get(i19), cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        abstract String d(ByteBuffer byteBuffer, int i10, int i11) throws InvalidProtocolBufferException;

        abstract int e(CharSequence charSequence, byte[] bArr, int i10, int i11);

        final void f(CharSequence charSequence, ByteBuffer byteBuffer) {
            if (byteBuffer.hasArray()) {
                int iArrayOffset = byteBuffer.arrayOffset();
                byteBuffer.position(r4.i(charSequence, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
            } else if (byteBuffer.isDirect()) {
                h(charSequence, byteBuffer);
            } else {
                g(charSequence, byteBuffer);
            }
        }

        final void g(CharSequence charSequence, ByteBuffer byteBuffer) {
            int i10;
            int length = charSequence.length();
            int iPosition = byteBuffer.position();
            int i11 = 0;
            while (i11 < length) {
                try {
                    char cCharAt = charSequence.charAt(i11);
                    if (cCharAt >= 128) {
                        break;
                    }
                    byteBuffer.put(iPosition + i11, (byte) cCharAt);
                    i11++;
                } catch (IndexOutOfBoundsException unused) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i11) + " at index " + (Math.max(i11, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position()));
                }
            }
            if (i11 == length) {
                byteBuffer.position(iPosition + i11);
                return;
            }
            iPosition += i11;
            while (i11 < length) {
                char cCharAt2 = charSequence.charAt(i11);
                if (cCharAt2 < 128) {
                    byteBuffer.put(iPosition, (byte) cCharAt2);
                } else if (cCharAt2 < 2048) {
                    int i12 = iPosition + 1;
                    try {
                        byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> 6) | 192));
                        byteBuffer.put(i12, (byte) ((cCharAt2 & '?') | 128));
                        iPosition = i12;
                    } catch (IndexOutOfBoundsException unused2) {
                        iPosition = i12;
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i11) + " at index " + (Math.max(i11, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position()));
                    }
                } else {
                    if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                        int i13 = i11 + 1;
                        if (i13 != length) {
                            try {
                                char cCharAt3 = charSequence.charAt(i13);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    int i14 = iPosition + 1;
                                    try {
                                        byteBuffer.put(iPosition, (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A));
                                        i10 = iPosition + 2;
                                    } catch (IndexOutOfBoundsException unused3) {
                                        iPosition = i14;
                                        i11 = i13;
                                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i11) + " at index " + (Math.max(i11, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position()));
                                    }
                                    try {
                                        byteBuffer.put(i14, (byte) (((codePoint >>> 12) & 63) | 128));
                                        iPosition += 3;
                                        byteBuffer.put(i10, (byte) (((codePoint >>> 6) & 63) | 128));
                                        byteBuffer.put(iPosition, (byte) ((codePoint & 63) | 128));
                                        i11 = i13;
                                    } catch (IndexOutOfBoundsException unused4) {
                                        i11 = i13;
                                        iPosition = i10;
                                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(i11) + " at index " + (Math.max(i11, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position()));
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
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> '\f') | 224));
                    iPosition += 2;
                    byteBuffer.put(i15, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 & '?') | 128));
                }
                i11++;
                iPosition++;
            }
            byteBuffer.position(iPosition);
        }

        abstract void h(CharSequence charSequence, ByteBuffer byteBuffer);

        final boolean i(ByteBuffer byteBuffer, int i10, int i11) {
            return k(0, byteBuffer, i10, i11) == 0;
        }

        final boolean j(byte[] bArr, int i10, int i11) {
            return l(0, bArr, i10, i11) == 0;
        }

        final int k(int i10, ByteBuffer byteBuffer, int i11, int i12) {
            if (!byteBuffer.hasArray()) {
                return byteBuffer.isDirect() ? o(i10, byteBuffer, i11, i12) : n(i10, byteBuffer, i11, i12);
            }
            int iArrayOffset = byteBuffer.arrayOffset();
            return l(i10, byteBuffer.array(), i11 + iArrayOffset, iArrayOffset + i12);
        }

        abstract int l(int i10, byte[] bArr, int i11, int i12);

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
        final int n(int i10, ByteBuffer byteBuffer, int i11, int i12) {
            byte b10;
            int i13;
            int i14;
            if (i10 != 0) {
                if (i11 >= i12) {
                    return i10;
                }
                byte b11 = (byte) i10;
                if (b11 < -32) {
                    if (b11 >= -62) {
                        i14 = i11 + 1;
                    }
                    return -1;
                }
                if (b11 < -16) {
                    byte b12 = (byte) (~(i10 >> 8));
                    if (b12 == 0) {
                        int i15 = i11 + 1;
                        byte b13 = byteBuffer.get(i11);
                        if (i15 >= i12) {
                            return r4.o(b11, b13);
                        }
                        i11 = i15;
                        b12 = b13;
                    }
                    if (b12 <= -65 && ((b11 != -32 || b12 >= -96) && (b11 != -19 || b12 < -96))) {
                        i14 = i11 + 1;
                    }
                    return -1;
                }
                byte b14 = (byte) (~(i10 >> 8));
                if (b14 == 0) {
                    i13 = i11 + 1;
                    b14 = byteBuffer.get(i11);
                    if (i13 >= i12) {
                        return r4.o(b11, b14);
                    }
                    b10 = 0;
                } else {
                    b10 = (byte) (i10 >> 16);
                    i13 = i11;
                }
                if (b10 == 0) {
                    int i16 = i13 + 1;
                    byte b15 = byteBuffer.get(i13);
                    if (i16 >= i12) {
                        return r4.p(b11, b14, b15);
                    }
                    b10 = b15;
                    i13 = i16;
                }
                if (b14 <= -65) {
                    if ((((b14 + 112) + (b11 << com.google.common.base.c.F)) >> 30) == 0 && b10 <= -65) {
                        i11 = i13 + 1;
                    }
                }
                return -1;
                i11 = i14;
            }
            return m(byteBuffer, i11, i12);
        }

        abstract int o(int i10, ByteBuffer byteBuffer, int i11, int i12);
    }

    /* JADX INFO: compiled from: Utf8.java */
    static final class c extends b {
        c() {
        }

        private static int p(byte[] bArr, int i10, int i11) {
            while (i10 < i11 && bArr[i10] >= 0) {
                i10++;
            }
            if (i10 >= i11) {
                return 0;
            }
            return q(bArr, i10, i11);
        }

        private static int q(byte[] bArr, int i10, int i11) {
            while (i10 < i11) {
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 < 0) {
                    if (b10 < -32) {
                        if (i12 >= i11) {
                            return b10;
                        }
                        if (b10 >= -62) {
                            i10 += 2;
                            if (bArr[i12] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (b10 < -16) {
                        if (i12 >= i11 - 1) {
                            return r4.r(bArr, i12, i11);
                        }
                        int i13 = i10 + 2;
                        byte b11 = bArr[i12];
                        if (b11 <= -65 && ((b10 != -32 || b11 >= -96) && (b10 != -19 || b11 < -96))) {
                            i10 += 3;
                            if (bArr[i13] > -65) {
                            }
                        }
                        return -1;
                    }
                    if (i12 >= i11 - 2) {
                        return r4.r(bArr, i12, i11);
                    }
                    int i14 = i10 + 2;
                    byte b12 = bArr[i12];
                    if (b12 <= -65) {
                        if ((((b12 + 112) + (b10 << com.google.common.base.c.F)) >> 30) == 0) {
                            int i15 = i10 + 3;
                            if (bArr[i14] <= -65) {
                                i10 += 4;
                                if (bArr[i15] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                i10 = i12;
            }
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.r4.b
        String b(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            if ((i10 | i11 | ((bArr.length - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte b10 = bArr[i10];
                if (b10 < 0) {
                    break;
                }
                i10++;
                cArr[i13] = (char) b10;
                i13++;
            }
            int i14 = i13;
            while (i10 < i12) {
                int i15 = i10 + 1;
                byte b11 = bArr[i10];
                if (b11 >= 0) {
                    int i16 = i14 + 1;
                    cArr[i14] = (char) b11;
                    int i17 = i15;
                    while (i17 < i12) {
                        byte b12 = bArr[i17];
                        if (b12 < 0) {
                            break;
                        }
                        i17++;
                        cArr[i16] = (char) b12;
                        i16++;
                    }
                    i14 = i16;
                    i10 = i17;
                } else if (a.p(b11)) {
                    if (i15 >= i12) {
                        throw InvalidProtocolBufferException.d();
                    }
                    i10 += 2;
                    a.k(b11, bArr[i15], cArr, i14);
                    i14++;
                } else if (a.o(b11)) {
                    if (i15 >= i12 - 1) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int i18 = i10 + 2;
                    i10 += 3;
                    a.j(b11, bArr[i15], bArr[i18], cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    byte b13 = bArr[i15];
                    int i19 = i10 + 3;
                    byte b14 = bArr[i10 + 2];
                    i10 += 4;
                    a.h(b11, b13, b14, bArr[i19], cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        @Override // androidx.datastore.preferences.protobuf.r4.b
        String d(ByteBuffer byteBuffer, int i10, int i11) throws InvalidProtocolBufferException {
            return c(byteBuffer, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.r4.b
        int e(CharSequence charSequence, byte[] bArr, int i10, int i11) {
            int i12;
            int i13;
            char cCharAt;
            int length = charSequence.length();
            int i14 = i11 + i10;
            int i15 = 0;
            while (i15 < length && (i13 = i15 + i10) < i14 && (cCharAt = charSequence.charAt(i15)) < 128) {
                bArr[i13] = (byte) cCharAt;
                i15++;
            }
            if (i15 == length) {
                return i10 + length;
            }
            int i16 = i10 + i15;
            while (i15 < length) {
                char cCharAt2 = charSequence.charAt(i15);
                if (cCharAt2 < 128 && i16 < i14) {
                    bArr[i16] = (byte) cCharAt2;
                    i16++;
                } else if (cCharAt2 < 2048 && i16 <= i14 - 2) {
                    int i17 = i16 + 1;
                    bArr[i16] = (byte) ((cCharAt2 >>> 6) | 960);
                    i16 += 2;
                    bArr[i17] = (byte) ((cCharAt2 & '?') | 128);
                } else {
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i16 > i14 - 3) {
                        if (i16 > i14 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i12 = i15 + 1) == charSequence.length() || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i12)))) {
                                throw new d(i15, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i16);
                        }
                        int i18 = i15 + 1;
                        if (i18 != charSequence.length()) {
                            char cCharAt3 = charSequence.charAt(i18);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i16] = (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A);
                                bArr[i16 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i19 = i16 + 3;
                                bArr[i16 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i16 += 4;
                                bArr[i19] = (byte) ((codePoint & 63) | 128);
                                i15 = i18;
                            } else {
                                i15 = i18;
                            }
                        }
                        throw new d(i15 - 1, length);
                    }
                    bArr[i16] = (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h);
                    int i20 = i16 + 2;
                    bArr[i16 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    i16 += 3;
                    bArr[i20] = (byte) ((cCharAt2 & '?') | 128);
                }
                i15++;
            }
            return i16;
        }

        @Override // androidx.datastore.preferences.protobuf.r4.b
        void h(CharSequence charSequence, ByteBuffer byteBuffer) {
            g(charSequence, byteBuffer);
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
        @Override // androidx.datastore.preferences.protobuf.r4.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int l(int i10, byte[] bArr, int i11, int i12) {
            byte b10;
            int i13;
            int i14;
            if (i10 != 0) {
                if (i11 >= i12) {
                    return i10;
                }
                byte b11 = (byte) i10;
                if (b11 < -32) {
                    if (b11 >= -62) {
                        i14 = i11 + 1;
                    }
                    return -1;
                }
                if (b11 < -16) {
                    byte b12 = (byte) (~(i10 >> 8));
                    if (b12 == 0) {
                        int i15 = i11 + 1;
                        byte b13 = bArr[i11];
                        if (i15 >= i12) {
                            return r4.o(b11, b13);
                        }
                        i11 = i15;
                        b12 = b13;
                    }
                    if (b12 <= -65 && ((b11 != -32 || b12 >= -96) && (b11 != -19 || b12 < -96))) {
                        i14 = i11 + 1;
                    }
                    return -1;
                }
                byte b14 = (byte) (~(i10 >> 8));
                if (b14 == 0) {
                    i13 = i11 + 1;
                    b14 = bArr[i11];
                    if (i13 >= i12) {
                        return r4.o(b11, b14);
                    }
                    b10 = 0;
                } else {
                    b10 = (byte) (i10 >> 16);
                    i13 = i11;
                }
                if (b10 == 0) {
                    int i16 = i13 + 1;
                    byte b15 = bArr[i13];
                    if (i16 >= i12) {
                        return r4.p(b11, b14, b15);
                    }
                    b10 = b15;
                    i13 = i16;
                }
                if (b14 <= -65) {
                    if ((((b14 + 112) + (b11 << com.google.common.base.c.F)) >> 30) == 0 && b10 <= -65) {
                        i11 = i13 + 1;
                    }
                }
                return -1;
                i11 = i14;
            }
            return p(bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.r4.b
        int o(int i10, ByteBuffer byteBuffer, int i11, int i12) {
            return n(i10, byteBuffer, i11, i12);
        }
    }

    /* JADX INFO: compiled from: Utf8.java */
    static class d extends IllegalArgumentException {
        d(int i10, int i11) {
            super(androidx.compose.foundation.text.input.j.a("Unpaired surrogate at index ", i10, " of ", i11));
        }
    }

    /* JADX INFO: compiled from: Utf8.java */
    static final class e extends b {
        e() {
        }

        static boolean p() {
            return q4.S() && q4.T();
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
        private static int q(long j10, int i10) {
            int iS = s(j10, i10);
            long j11 = j10 + ((long) iS);
            int i11 = i10 - iS;
            while (true) {
                byte bY = 0;
                while (true) {
                    if (i11 <= 0) {
                        break;
                    }
                    long j12 = j11 + 1;
                    bY = q4.y(j11);
                    if (bY < 0) {
                        j11 = j12;
                        break;
                    }
                    i11--;
                    j11 = j12;
                }
                if (i11 != 0) {
                    int i12 = i11 - 1;
                    if (bY >= -32) {
                        if (bY >= -16) {
                            if (i12 >= 3) {
                                i11 -= 4;
                                long j13 = 1 + j11;
                                byte bY2 = q4.y(j11);
                                if (bY2 > -65) {
                                    break;
                                }
                                if ((((bY2 + 112) + (bY << com.google.common.base.c.F)) >> 30) != 0) {
                                    break;
                                }
                                long j14 = 2 + j11;
                                if (q4.y(j13) > -65) {
                                    break;
                                }
                                j11 += 3;
                                if (q4.y(j14) > -65) {
                                    break;
                                }
                            } else {
                                return u(j11, bY, i12);
                            }
                        } else {
                            if (i12 < 2) {
                                return u(j11, bY, i12);
                            }
                            i11 -= 3;
                            long j15 = 1 + j11;
                            byte bY3 = q4.y(j11);
                            if (bY3 > -65 || ((bY == -32 && bY3 < -96) || (bY == -19 && bY3 >= -96))) {
                                break;
                            }
                            j11 += 2;
                            if (q4.y(j15) > -65) {
                                break;
                            }
                        }
                    } else if (i12 != 0) {
                        i11 -= 2;
                        if (bY < -62) {
                            break;
                        }
                        long j16 = 1 + j11;
                        if (q4.y(j11) > -65) {
                            break;
                        }
                        j11 = j16;
                    } else {
                        return bY;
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
        private static int r(byte[] bArr, long j10, int i10) {
            int iT = t(bArr, j10, i10);
            int i11 = i10 - iT;
            long j11 = j10 + ((long) iT);
            while (true) {
                byte bA = 0;
                while (true) {
                    if (i11 <= 0) {
                        break;
                    }
                    long j12 = j11 + 1;
                    bA = q4.A(bArr, j11);
                    if (bA < 0) {
                        j11 = j12;
                        break;
                    }
                    i11--;
                    j11 = j12;
                }
                if (i11 != 0) {
                    int i12 = i11 - 1;
                    if (bA >= -32) {
                        if (bA >= -16) {
                            if (i12 >= 3) {
                                i11 -= 4;
                                long j13 = 1 + j11;
                                byte bA2 = q4.A(bArr, j11);
                                if (bA2 > -65) {
                                    break;
                                }
                                if ((((bA2 + 112) + (bA << com.google.common.base.c.F)) >> 30) != 0) {
                                    break;
                                }
                                long j14 = 2 + j11;
                                if (q4.A(bArr, j13) > -65) {
                                    break;
                                }
                                j11 += 3;
                                if (q4.A(bArr, j14) > -65) {
                                    break;
                                }
                            } else {
                                return v(bArr, bA, j11, i12);
                            }
                        } else {
                            if (i12 < 2) {
                                return v(bArr, bA, j11, i12);
                            }
                            i11 -= 3;
                            long j15 = 1 + j11;
                            byte bA3 = q4.A(bArr, j11);
                            if (bA3 > -65 || ((bA == -32 && bA3 < -96) || (bA == -19 && bA3 >= -96))) {
                                break;
                            }
                            j11 += 2;
                            if (q4.A(bArr, j15) > -65) {
                                break;
                            }
                        }
                    } else if (i12 != 0) {
                        i11 -= 2;
                        if (bA < -62) {
                            break;
                        }
                        long j16 = 1 + j11;
                        if (q4.A(bArr, j11) > -65) {
                            break;
                        }
                        j11 = j16;
                    } else {
                        return bA;
                    }
                } else {
                    return 0;
                }
            }
            return -1;
        }

        private static int s(long j10, int i10) {
            if (i10 < 16) {
                return 0;
            }
            int i11 = 8 - (((int) j10) & 7);
            int i12 = i11;
            while (i12 > 0) {
                long j11 = 1 + j10;
                if (q4.y(j10) < 0) {
                    return i11 - i12;
                }
                i12--;
                j10 = j11;
            }
            int i13 = i10 - i11;
            while (i13 >= 8 && (q4.K(j10) & (-9187201950435737472L)) == 0) {
                j10 += 8;
                i13 -= 8;
            }
            return i10 - i13;
        }

        private static int t(byte[] bArr, long j10, int i10) {
            int i11 = 0;
            if (i10 < 16) {
                return 0;
            }
            while (i11 < i10) {
                long j11 = 1 + j10;
                if (q4.A(bArr, j10) < 0) {
                    return i11;
                }
                i11++;
                j10 = j11;
            }
            return i10;
        }

        private static int u(long j10, int i10, int i11) {
            if (i11 == 0) {
                return r4.n(i10);
            }
            if (i11 == 1) {
                return r4.o(i10, q4.y(j10));
            }
            if (i11 == 2) {
                return r4.p(i10, q4.y(j10), q4.y(j10 + 1));
            }
            throw new AssertionError();
        }

        private static int v(byte[] bArr, int i10, long j10, int i11) {
            if (i11 == 0) {
                return r4.n(i10);
            }
            if (i11 == 1) {
                return r4.o(i10, q4.A(bArr, j10));
            }
            if (i11 == 2) {
                return r4.p(i10, q4.A(bArr, j10), q4.A(bArr, j10 + 1));
            }
            throw new AssertionError();
        }

        @Override // androidx.datastore.preferences.protobuf.r4.b
        String b(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            if ((i10 | i11 | ((bArr.length - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            int i12 = i10 + i11;
            char[] cArr = new char[i11];
            int i13 = 0;
            while (i10 < i12) {
                byte bA = q4.A(bArr, i10);
                if (bA < 0) {
                    break;
                }
                i10++;
                cArr[i13] = (char) bA;
                i13++;
            }
            int i14 = i13;
            while (i10 < i12) {
                int i15 = i10 + 1;
                byte bA2 = q4.A(bArr, i10);
                if (bA2 >= 0) {
                    int i16 = i14 + 1;
                    cArr[i14] = (char) bA2;
                    while (i15 < i12) {
                        byte bA3 = q4.A(bArr, i15);
                        if (bA3 < 0) {
                            break;
                        }
                        i15++;
                        cArr[i16] = (char) bA3;
                        i16++;
                    }
                    i14 = i16;
                    i10 = i15;
                } else if (a.p(bA2)) {
                    if (i15 >= i12) {
                        throw InvalidProtocolBufferException.d();
                    }
                    i10 += 2;
                    a.k(bA2, q4.A(bArr, i15), cArr, i14);
                    i14++;
                } else if (a.o(bA2)) {
                    if (i15 >= i12 - 1) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int i17 = i10 + 2;
                    i10 += 3;
                    a.j(bA2, q4.A(bArr, i15), q4.A(bArr, i17), cArr, i14);
                    i14++;
                } else {
                    if (i15 >= i12 - 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    byte bA4 = q4.A(bArr, i15);
                    int i18 = i10 + 3;
                    byte bA5 = q4.A(bArr, i10 + 2);
                    i10 += 4;
                    a.h(bA2, bA4, bA5, q4.A(bArr, i18), cArr, i14);
                    i14 += 2;
                }
            }
            return new String(cArr, 0, i14);
        }

        @Override // androidx.datastore.preferences.protobuf.r4.b
        String d(ByteBuffer byteBuffer, int i10, int i11) throws InvalidProtocolBufferException {
            byte bY;
            byte bY2;
            if ((i10 | i11 | ((byteBuffer.limit() - i10) - i11)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            long jI = q4.i(byteBuffer) + ((long) i10);
            long j10 = ((long) i11) + jI;
            char[] cArr = new char[i11];
            int i12 = 0;
            while (jI < j10 && (bY2 = q4.y(jI)) >= 0) {
                jI++;
                cArr[i12] = (char) bY2;
                i12++;
            }
            int i13 = i12;
            while (jI < j10) {
                long j11 = jI + 1;
                byte bY3 = q4.y(jI);
                if (bY3 >= 0) {
                    int i14 = i13 + 1;
                    cArr[i13] = (char) bY3;
                    long j12 = j11;
                    while (j12 < j10 && (bY = q4.y(j12)) >= 0) {
                        j12++;
                        cArr[i14] = (char) bY;
                        i14++;
                    }
                    i13 = i14;
                    jI = j12;
                } else if (a.p(bY3)) {
                    if (j11 >= j10) {
                        throw InvalidProtocolBufferException.d();
                    }
                    jI += 2;
                    a.k(bY3, q4.y(j11), cArr, i13);
                    i13++;
                } else if (a.o(bY3)) {
                    if (j11 >= j10 - 1) {
                        throw InvalidProtocolBufferException.d();
                    }
                    long j13 = 2 + jI;
                    jI += 3;
                    a.j(bY3, q4.y(j11), q4.y(j13), cArr, i13);
                    i13++;
                } else {
                    if (j11 >= j10 - 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    byte bY4 = q4.y(j11);
                    long j14 = jI + 3;
                    byte bY5 = q4.y(2 + jI);
                    jI += 4;
                    a.h(bY3, bY4, bY5, q4.y(j14), cArr, i13);
                    i13 += 2;
                }
            }
            return new String(cArr, 0, i13);
        }

        @Override // androidx.datastore.preferences.protobuf.r4.b
        int e(CharSequence charSequence, byte[] bArr, int i10, int i11) {
            long j10;
            long j11;
            long j12;
            int i12;
            char cCharAt;
            long j13 = i10;
            long j14 = ((long) i11) + j13;
            int length = charSequence.length();
            if (length > i11 || bArr.length - i11 < i10) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i10 + i11));
            }
            int i13 = 0;
            while (true) {
                j10 = 1;
                if (i13 >= length || (cCharAt = charSequence.charAt(i13)) >= 128) {
                    break;
                }
                q4.d0(bArr, j13, (byte) cCharAt);
                i13++;
                j13 = 1 + j13;
            }
            if (i13 == length) {
                return (int) j13;
            }
            while (i13 < length) {
                char cCharAt2 = charSequence.charAt(i13);
                if (cCharAt2 < 128 && j13 < j14) {
                    q4.d0(bArr, j13, (byte) cCharAt2);
                    j12 = j14;
                    j11 = j10;
                    j13 += j10;
                } else if (cCharAt2 >= 2048 || j13 > j14 - 2) {
                    j11 = j10;
                    if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || j13 > j14 - 3) {
                        j12 = j14;
                        if (j13 > j12 - 4) {
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i12 = i13 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i12)))) {
                                throw new d(i13, length);
                            }
                            throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + j13);
                        }
                        int i14 = i13 + 1;
                        if (i14 != length) {
                            char cCharAt3 = charSequence.charAt(i14);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                q4.d0(bArr, j13, (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A));
                                q4.d0(bArr, j13 + j11, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j15 = j13 + 3;
                                q4.d0(bArr, j13 + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                j13 += 4;
                                q4.d0(bArr, j15, (byte) ((codePoint & 63) | 128));
                                i13 = i14;
                            } else {
                                i13 = i14;
                            }
                        }
                        throw new d(i13 - 1, length);
                    }
                    q4.d0(bArr, j13, (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h));
                    long j16 = j13 + 2;
                    j12 = j14;
                    q4.d0(bArr, j13 + j11, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    j13 += 3;
                    q4.d0(bArr, j16, (byte) ((cCharAt2 & '?') | 128));
                } else {
                    j11 = j10;
                    long j17 = j13 + j11;
                    q4.d0(bArr, j13, (byte) ((cCharAt2 >>> 6) | 960));
                    j13 += 2;
                    q4.d0(bArr, j17, (byte) ((cCharAt2 & '?') | 128));
                    j12 = j14;
                }
                i13++;
                j10 = j11;
                j14 = j12;
            }
            return (int) j13;
        }

        @Override // androidx.datastore.preferences.protobuf.r4.b
        void h(CharSequence charSequence, ByteBuffer byteBuffer) {
            long j10;
            char c10;
            long j11;
            long j12;
            long j13;
            int i10;
            char c11;
            char cCharAt;
            long jI = q4.i(byteBuffer);
            long jPosition = ((long) byteBuffer.position()) + jI;
            long jLimit = ((long) byteBuffer.limit()) + jI;
            int length = charSequence.length();
            if (length > jLimit - jPosition) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + byteBuffer.limit());
            }
            int i11 = 0;
            while (true) {
                j10 = 1;
                c10 = 128;
                if (i11 >= length || (cCharAt = charSequence.charAt(i11)) >= 128) {
                    break;
                }
                q4.b0(jPosition, (byte) cCharAt);
                i11++;
                jPosition = 1 + jPosition;
            }
            if (i11 == length) {
                byteBuffer.position((int) (jPosition - jI));
                return;
            }
            while (i11 < length) {
                char cCharAt2 = charSequence.charAt(i11);
                if (cCharAt2 >= c10 || jPosition >= jLimit) {
                    j11 = j10;
                    if (cCharAt2 < 2048 && jPosition <= jLimit - 2) {
                        long j14 = jPosition + j11;
                        q4.b0(jPosition, (byte) ((cCharAt2 >>> 6) | 960));
                        jPosition += 2;
                        q4.b0(j14, (byte) ((cCharAt2 & '?') | 128));
                        j12 = jI;
                        j13 = jLimit;
                    } else {
                        if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || jPosition > jLimit - 3) {
                            j12 = jI;
                            j13 = jLimit;
                            if (jPosition > j13 - 4) {
                                if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i10 = i11 + 1) == length || !Character.isSurrogatePair(cCharAt2, charSequence.charAt(i10)))) {
                                    throw new d(i11, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + jPosition);
                            }
                            int i12 = i11 + 1;
                            if (i12 != length) {
                                char cCharAt3 = charSequence.charAt(i12);
                                if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                    int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                    q4.b0(jPosition, (byte) ((codePoint >>> 18) | androidx.media3.extractor.ts.c0.A));
                                    c11 = 128;
                                    q4.b0(jPosition + j11, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j15 = jPosition + 3;
                                    q4.b0(jPosition + 2, (byte) (((codePoint >>> 6) & 63) | 128));
                                    jPosition += 4;
                                    q4.b0(j15, (byte) ((codePoint & 63) | 128));
                                    i11 = i12;
                                } else {
                                    i11 = i12;
                                }
                            }
                            throw new d(i11 - 1, length);
                        }
                        q4.b0(jPosition, (byte) ((cCharAt2 >>> '\f') | g4.b.f96925h));
                        j12 = jI;
                        long j16 = jPosition + 2;
                        j13 = jLimit;
                        q4.b0(jPosition + j11, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                        jPosition += 3;
                        q4.b0(j16, (byte) ((cCharAt2 & '?') | 128));
                    }
                    c11 = 128;
                } else {
                    q4.b0(jPosition, (byte) cCharAt2);
                    j12 = jI;
                    j13 = jLimit;
                    c11 = c10;
                    jPosition += j10;
                    j11 = j10;
                }
                i11++;
                c10 = c11;
                j10 = j11;
                jI = j12;
                jLimit = j13;
            }
            byteBuffer.position((int) (jPosition - jI));
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0058, code lost:
        
            if (androidx.datastore.preferences.protobuf.q4.A(r12, r0) > (-65)) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x009e, code lost:
        
            if (androidx.datastore.preferences.protobuf.q4.A(r12, r0) > (-65)) goto L59;
         */
        @Override // androidx.datastore.preferences.protobuf.r4.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int l(int i10, byte[] bArr, int i11, int i12) {
            byte bA;
            long j10;
            if ((i11 | i12 | (bArr.length - i12)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            long j11 = i11;
            long j12 = i12;
            if (i10 != 0) {
                if (j11 >= j12) {
                    return i10;
                }
                byte b10 = (byte) i10;
                if (b10 < -32) {
                    if (b10 >= -62) {
                        long j13 = 1 + j11;
                        if (q4.A(bArr, j11) <= -65) {
                            j11 = j13;
                        }
                    }
                    return -1;
                }
                if (b10 < -16) {
                    byte bA2 = (byte) (~(i10 >> 8));
                    if (bA2 == 0) {
                        long j14 = j11 + 1;
                        bA2 = q4.A(bArr, j11);
                        if (j14 >= j12) {
                            return r4.o(b10, bA2);
                        }
                        j11 = j14;
                    }
                    if (bA2 <= -65 && ((b10 != -32 || bA2 >= -96) && (b10 != -19 || bA2 < -96))) {
                        j10 = j11 + 1;
                    }
                    return -1;
                }
                byte bA3 = (byte) (~(i10 >> 8));
                if (bA3 == 0) {
                    long j15 = j11 + 1;
                    bA3 = q4.A(bArr, j11);
                    if (j15 >= j12) {
                        return r4.o(b10, bA3);
                    }
                    bA = 0;
                    j11 = j15;
                } else {
                    bA = (byte) (i10 >> 16);
                }
                if (bA == 0) {
                    long j16 = j11 + 1;
                    bA = q4.A(bArr, j11);
                    if (j16 >= j12) {
                        return r4.p(b10, bA3, bA);
                    }
                    j11 = j16;
                }
                if (bA3 <= -65) {
                    if ((((bA3 + 112) + (b10 << com.google.common.base.c.F)) >> 30) == 0 && bA <= -65) {
                        j10 = j11 + 1;
                    }
                }
                return -1;
                j11 = j10;
            }
            return r(bArr, j11, (int) (j12 - j11));
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        
            if (androidx.datastore.preferences.protobuf.q4.y(r0) > (-65)) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0061, code lost:
        
            if (androidx.datastore.preferences.protobuf.q4.y(r0) > (-65)) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
        
            if (androidx.datastore.preferences.protobuf.q4.y(r0) > (-65)) goto L57;
         */
        @Override // androidx.datastore.preferences.protobuf.r4.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        int o(int i10, ByteBuffer byteBuffer, int i11, int i12) {
            byte bY;
            long j10;
            if ((i11 | i12 | (byteBuffer.limit() - i12)) < 0) {
                throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i11), Integer.valueOf(i12)));
            }
            long jI = q4.i(byteBuffer) + ((long) i11);
            long j11 = ((long) (i12 - i11)) + jI;
            if (i10 != 0) {
                if (jI >= j11) {
                    return i10;
                }
                byte b10 = (byte) i10;
                if (b10 < -32) {
                    if (b10 >= -62) {
                        j10 = 1 + jI;
                    }
                    return -1;
                }
                if (b10 < -16) {
                    byte bY2 = (byte) (~(i10 >> 8));
                    if (bY2 == 0) {
                        long j12 = jI + 1;
                        bY2 = q4.y(jI);
                        if (j12 >= j11) {
                            return r4.o(b10, bY2);
                        }
                        jI = j12;
                    }
                    if (bY2 <= -65 && ((b10 != -32 || bY2 >= -96) && (b10 != -19 || bY2 < -96))) {
                        j10 = 1 + jI;
                    }
                    return -1;
                }
                byte bY3 = (byte) (~(i10 >> 8));
                if (bY3 == 0) {
                    long j13 = jI + 1;
                    bY3 = q4.y(jI);
                    if (j13 >= j11) {
                        return r4.o(b10, bY3);
                    }
                    bY = 0;
                    jI = j13;
                } else {
                    bY = (byte) (i10 >> 16);
                }
                if (bY == 0) {
                    long j14 = jI + 1;
                    bY = q4.y(jI);
                    if (j14 >= j11) {
                        return r4.p(b10, bY3, bY);
                    }
                    jI = j14;
                }
                if (bY3 <= -65) {
                    if ((((bY3 + 112) + (b10 << com.google.common.base.c.F)) >> 30) == 0 && bY <= -65) {
                        j10 = 1 + jI;
                    }
                }
                return -1;
                jI = j10;
            }
            return q(jI, (int) (j11 - jI));
        }
    }

    static {
        f45105a = (!e.p() || androidx.datastore.preferences.protobuf.e.c()) ? new c() : new e();
    }

    private r4() {
    }

    static String g(ByteBuffer byteBuffer, int i10, int i11) throws InvalidProtocolBufferException {
        return f45105a.a(byteBuffer, i10, i11);
    }

    static String h(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
        return f45105a.b(bArr, i10, i11);
    }

    static int i(CharSequence charSequence, byte[] bArr, int i10, int i11) {
        return f45105a.e(charSequence, bArr, i10, i11);
    }

    static void j(CharSequence charSequence, ByteBuffer byteBuffer) {
        f45105a.f(charSequence, byteBuffer);
    }

    static int k(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length && charSequence.charAt(i10) < 128) {
            i10++;
        }
        int iL = length;
        while (true) {
            if (i10 < length) {
                char cCharAt = charSequence.charAt(i10);
                if (cCharAt >= 2048) {
                    iL += l(charSequence, i10);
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

    private static int l(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = 0;
        while (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            if (cCharAt < 2048) {
                i11 += (127 - cCharAt) >>> 31;
            } else {
                i11 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i10) < 65536) {
                        throw new d(i10, length);
                    }
                    i10++;
                }
            }
            i10++;
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int m(ByteBuffer byteBuffer, int i10, int i11) {
        int i12 = i11 - 7;
        int i13 = i10;
        while (i13 < i12 && (byteBuffer.getLong(i13) & (-9187201950435737472L)) == 0) {
            i13 += 8;
        }
        return i13 - i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int n(int i10) {
        if (i10 > -12) {
            return -1;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int o(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int p(int i10, int i11, int i12) {
        if (i10 > -12 || i11 > -65 || i12 > -65) {
            return -1;
        }
        return (i10 ^ (i11 << 8)) ^ (i12 << 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int q(ByteBuffer byteBuffer, int i10, int i11, int i12) {
        if (i12 == 0) {
            return n(i10);
        }
        if (i12 == 1) {
            return o(i10, byteBuffer.get(i11));
        }
        if (i12 == 2) {
            return p(i10, byteBuffer.get(i11), byteBuffer.get(i11 + 1));
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int r(byte[] bArr, int i10, int i11) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            return n(b10);
        }
        if (i12 == 1) {
            return o(b10, bArr[i10]);
        }
        if (i12 == 2) {
            return p(b10, bArr[i10], bArr[i10 + 1]);
        }
        throw new AssertionError();
    }

    static boolean s(ByteBuffer byteBuffer) {
        return f45105a.k(0, byteBuffer, byteBuffer.position(), byteBuffer.remaining()) == 0;
    }

    public static boolean t(byte[] bArr) {
        return f45105a.j(bArr, 0, bArr.length);
    }

    public static boolean u(byte[] bArr, int i10, int i11) {
        return f45105a.j(bArr, i10, i11);
    }

    static int v(int i10, ByteBuffer byteBuffer, int i11, int i12) {
        return f45105a.k(i10, byteBuffer, i11, i12);
    }

    public static int w(int i10, byte[] bArr, int i11, int i12) {
        return f45105a.l(i10, bArr, i11, i12);
    }
}