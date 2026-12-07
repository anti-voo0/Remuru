package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.h2;
import com.google.crypto.tink.shaded.protobuf.w4;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BinaryReader.java */
/* JADX INFO: loaded from: classes5.dex */
@y
abstract class m implements m3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f86901c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f86902d = 7;

    /* JADX INFO: compiled from: BinaryReader.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86903a;

        static {
            int[] iArr = new int[w4.b.values().length];
            f86903a = iArr;
            try {
                iArr[w4.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86903a[w4.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86903a[w4.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86903a[w4.b.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86903a[w4.b.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86903a[w4.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86903a[w4.b.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f86903a[w4.b.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f86903a[w4.b.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f86903a[w4.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f86903a[w4.b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f86903a[w4.b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f86903a[w4.b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f86903a[w4.b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f86903a[w4.b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f86903a[w4.b.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f86903a[w4.b.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: compiled from: BinaryReader.java */
    private static final class b extends m {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f86904e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final byte[] f86905f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f86906g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f86907h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f86908i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f86909j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f86910k;

        public b(ByteBuffer bytebuf, boolean bufferIsImmutable) {
            this.f86904e = bufferIsImmutable;
            this.f86905f = bytebuf.array();
            int iPosition = bytebuf.position() + bytebuf.arrayOffset();
            this.f86906g = iPosition;
            this.f86907h = iPosition;
            this.f86908i = bytebuf.limit() + bytebuf.arrayOffset();
        }

        private boolean W() {
            return this.f86906g == this.f86908i;
        }

        private byte X() throws IOException {
            int i10 = this.f86906g;
            if (i10 == this.f86908i) {
                throw InvalidProtocolBufferException.n();
            }
            byte[] bArr = this.f86905f;
            this.f86906g = i10 + 1;
            return bArr[i10];
        }

        private Object Y(w4.b fieldType, Class<?> messageType, u0 extensionRegistry) throws IOException {
            switch (a.f86903a[fieldType.ordinal()]) {
                case 1:
                    return Boolean.valueOf(w());
                case 2:
                    return g();
                case 3:
                    return Double.valueOf(readDouble());
                case 4:
                    return Integer.valueOf(d());
                case 5:
                    return Integer.valueOf(E());
                case 6:
                    return Long.valueOf(u());
                case 7:
                    return Float.valueOf(readFloat());
                case 8:
                    return Integer.valueOf(B());
                case 9:
                    return Long.valueOf(t());
                case 10:
                    return R(messageType, extensionRegistry);
                case 11:
                    return Integer.valueOf(H());
                case 12:
                    return Long.valueOf(b());
                case 13:
                    return Integer.valueOf(e());
                case 14:
                    return Long.valueOf(F());
                case 15:
                    return f0(true);
                case 16:
                    return Integer.valueOf(c());
                case 17:
                    return Long.valueOf(i());
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        private <T> T Z(o3<T> schema, u0 extensionRegistry) throws IOException {
            T tE = schema.e();
            J(tE, schema, extensionRegistry);
            schema.c(tE);
            return tE;
        }

        private int a0() throws IOException {
            k0(4);
            return b0();
        }

        private int b0() {
            int i10 = this.f86906g;
            byte[] bArr = this.f86905f;
            this.f86906g = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        private long c0() throws IOException {
            k0(8);
            return d0();
        }

        private long d0() {
            int i10 = this.f86906g;
            byte[] bArr = this.f86905f;
            this.f86906g = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        private <T> T e0(o3<T> schema, u0 extensionRegistry) throws IOException {
            T tE = schema.e();
            Q(tE, schema, extensionRegistry);
            schema.c(tE);
            return tE;
        }

        private int h0() throws IOException {
            int i10;
            int i11 = this.f86906g;
            int i12 = this.f86908i;
            if (i12 == i11) {
                throw InvalidProtocolBufferException.n();
            }
            byte[] bArr = this.f86905f;
            int i13 = i11 + 1;
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                this.f86906g = i13;
                return b10;
            }
            if (i12 - i13 < 9) {
                return (int) j0();
            }
            int i14 = i11 + 2;
            int i15 = (bArr[i13] << 7) ^ b10;
            if (i15 < 0) {
                i10 = i15 ^ androidx.work.z0.f65976n;
            } else {
                int i16 = i11 + 3;
                int i17 = (bArr[i14] << com.google.common.base.c.f81825p) ^ i15;
                if (i17 >= 0) {
                    i10 = i17 ^ 16256;
                } else {
                    int i18 = i11 + 4;
                    int i19 = i17 ^ (bArr[i16] << com.google.common.base.c.f81834y);
                    if (i19 < 0) {
                        i10 = (-2080896) ^ i19;
                    } else {
                        i16 = i11 + 5;
                        byte b11 = bArr[i18];
                        int i20 = (i19 ^ (b11 << com.google.common.base.c.F)) ^ 266354560;
                        if (b11 < 0) {
                            i18 = i11 + 6;
                            if (bArr[i16] < 0) {
                                i16 = i11 + 7;
                                if (bArr[i18] < 0) {
                                    i18 = i11 + 8;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 9;
                                        if (bArr[i18] < 0) {
                                            int i21 = i11 + 10;
                                            if (bArr[i16] < 0) {
                                                throw InvalidProtocolBufferException.g();
                                            }
                                            i14 = i21;
                                            i10 = i20;
                                        }
                                    }
                                }
                            }
                            i10 = i20;
                        }
                        i10 = i20;
                    }
                    i14 = i18;
                }
                i14 = i16;
            }
            this.f86906g = i14;
            return i10;
        }

        private long j0() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bX = X();
                j10 |= ((long) (bX & 127)) << i10;
                if ((bX & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        private void k0(int size) throws IOException {
            if (size < 0 || size > this.f86908i - this.f86906g) {
                throw InvalidProtocolBufferException.n();
            }
        }

        private void l0(int expectedPosition) throws IOException {
            if (this.f86906g != expectedPosition) {
                throw InvalidProtocolBufferException.n();
            }
        }

        private void m0(int requiredWireType) throws IOException {
            if ((this.f86909j & 7) != requiredWireType) {
                throw InvalidProtocolBufferException.f();
            }
        }

        private void n0(final int size) throws IOException {
            k0(size);
            this.f86906g += size;
        }

        private void o0() throws IOException {
            int i10 = this.f86910k;
            this.f86910k = ((this.f86909j >>> 3) << 3) | 4;
            while (m() != Integer.MAX_VALUE && q()) {
            }
            if (this.f86909j != this.f86910k) {
                throw InvalidProtocolBufferException.i();
            }
            this.f86910k = i10;
        }

        private void p0() throws IOException {
            int i10 = this.f86908i;
            int i11 = this.f86906g;
            if (i10 - i11 >= 10) {
                byte[] bArr = this.f86905f;
                int i12 = 0;
                while (i12 < 10) {
                    int i13 = i11 + 1;
                    if (bArr[i11] >= 0) {
                        this.f86906g = i13;
                        return;
                    } else {
                        i12++;
                        i11 = i13;
                    }
                }
            }
            q0();
        }

        private void q0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (X() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        private void r0(int bytes) throws IOException {
            k0(bytes);
            if ((bytes & 3) != 0) {
                throw InvalidProtocolBufferException.i();
            }
        }

        private void s0(int bytes) throws IOException {
            k0(bytes);
            if ((bytes & 7) != 0) {
                throw InvalidProtocolBufferException.i();
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void A(List<String> target) throws IOException {
            g0(target, true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public int B() throws IOException {
            m0(0);
            return h0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void C(List<Long> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof f2)) {
                int i12 = this.f86909j & 7;
                if (i12 == 1) {
                    do {
                        target.add(Long.valueOf(u()));
                        if (W()) {
                            return;
                        } else {
                            i10 = this.f86906g;
                        }
                    } while (h0() == this.f86909j);
                    this.f86906g = i10;
                    return;
                }
                if (i12 != 2) {
                    throw InvalidProtocolBufferException.f();
                }
                int iH0 = h0();
                s0(iH0);
                int i13 = this.f86906g + iH0;
                while (this.f86906g < i13) {
                    target.add(Long.valueOf(d0()));
                }
                return;
            }
            f2 f2Var = (f2) target;
            int i14 = this.f86909j & 7;
            if (i14 == 1) {
                do {
                    f2Var.H(u());
                    if (W()) {
                        return;
                    } else {
                        i11 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i11;
                return;
            }
            if (i14 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int iH02 = h0();
            s0(iH02);
            int i15 = this.f86906g + iH02;
            while (this.f86906g < i15) {
                f2Var.H(d0());
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void D(List<Integer> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof q1)) {
                int i12 = this.f86909j & 7;
                if (i12 != 0) {
                    if (i12 != 2) {
                        throw InvalidProtocolBufferException.f();
                    }
                    int iH0 = this.f86906g + h0();
                    while (this.f86906g < iH0) {
                        target.add(Integer.valueOf(h0()));
                    }
                    return;
                }
                do {
                    target.add(Integer.valueOf(c()));
                    if (W()) {
                        return;
                    } else {
                        i10 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i10;
                return;
            }
            q1 q1Var = (q1) target;
            int i13 = this.f86909j & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw InvalidProtocolBufferException.f();
                }
                int iH02 = this.f86906g + h0();
                while (this.f86906g < iH02) {
                    q1Var.d0(h0());
                }
                return;
            }
            do {
                q1Var.d0(c());
                if (W()) {
                    return;
                } else {
                    i11 = this.f86906g;
                }
            } while (h0() == this.f86909j);
            this.f86906g = i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public int E() throws IOException {
            m0(5);
            return a0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public long F() throws IOException {
            m0(0);
            return z.d(i0());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public String G() throws IOException {
            return f0(false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public int H() throws IOException {
            m0(5);
            return a0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public String I() throws IOException {
            return f0(true);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public <T> void J(T target, o3<T> schema, u0 extensionRegistry) throws IOException {
            int i10 = this.f86910k;
            this.f86910k = ((this.f86909j >>> 3) << 3) | 4;
            try {
                schema.g(target, this, extensionRegistry);
                if (this.f86909j == this.f86910k) {
                } else {
                    throw InvalidProtocolBufferException.i();
                }
            } finally {
                this.f86910k = i10;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        @Deprecated
        public <T> T K(o3<T> o3Var, u0 u0Var) throws IOException {
            m0(3);
            return (T) Z(o3Var, u0Var);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        @Deprecated
        public <T> T L(Class<T> cls, u0 u0Var) throws IOException {
            m0(3);
            o3 o3VarI = i3.a().i(cls);
            T tE = o3VarI.e();
            J(tE, o3VarI, u0Var);
            o3VarI.c(tE);
            return tE;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public <K, V> void M(Map<K, V> target, h2.b<K, V> metadata, u0 extensionRegistry) throws IOException {
            m0(2);
            int iH0 = h0();
            k0(iH0);
            int i10 = this.f86908i;
            this.f86908i = this.f86906g + iH0;
            try {
                Object objY = metadata.f86847b;
                Object objY2 = metadata.f86849d;
                while (true) {
                    int iM = m();
                    if (iM == Integer.MAX_VALUE) {
                        target.put(objY, objY2);
                        return;
                    }
                    if (iM == 1) {
                        objY = Y(metadata.f86846a, null, null);
                    } else if (iM != 2) {
                        try {
                            if (!q()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!q()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        objY2 = Y(metadata.f86848c, metadata.f86849d.getClass(), extensionRegistry);
                    }
                }
            } finally {
                this.f86908i = i10;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public <T> void N(List<T> target, o3<T> schema, u0 extensionRegistry) throws IOException {
            int i10;
            int i11 = this.f86909j;
            if ((i11 & 7) != 2) {
                throw InvalidProtocolBufferException.f();
            }
            do {
                target.add(e0(schema, extensionRegistry));
                if (W()) {
                    return;
                } else {
                    i10 = this.f86906g;
                }
            } while (h0() == i11);
            this.f86906g = i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public <T> T O(o3<T> o3Var, u0 u0Var) throws IOException {
            m0(2);
            return (T) e0(o3Var, u0Var);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public <T> void P(List<T> target, Class<T> targetType, u0 extensionRegistry) throws IOException {
            N(target, i3.a().i(targetType), extensionRegistry);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public <T> void Q(T target, o3<T> schema, u0 extensionRegistry) throws IOException {
            int iH0 = h0();
            k0(iH0);
            int i10 = this.f86908i;
            int i11 = this.f86906g + iH0;
            this.f86908i = i11;
            try {
                schema.g(target, this, extensionRegistry);
                if (this.f86906g == i11) {
                } else {
                    throw InvalidProtocolBufferException.i();
                }
            } finally {
                this.f86908i = i10;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public <T> T R(Class<T> cls, u0 u0Var) throws IOException {
            m0(2);
            o3 o3VarI = i3.a().i(cls);
            T tE = o3VarI.e();
            Q(tE, o3VarI, u0Var);
            o3VarI.c(tE);
            return tE;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        @Deprecated
        public <T> void S(List<T> target, Class<T> targetType, u0 extensionRegistry) throws IOException {
            T(target, i3.a().i(targetType), extensionRegistry);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.m3
        @Deprecated
        public <T> void T(List<T> target, o3<T> schema, u0 extensionRegistry) throws IOException {
            int i10;
            int i11 = this.f86909j;
            if ((i11 & 7) != 3) {
                throw InvalidProtocolBufferException.f();
            }
            do {
                target.add(Z(schema, extensionRegistry));
                if (W()) {
                    return;
                } else {
                    i10 = this.f86906g;
                }
            } while (h0() == i11);
            this.f86906g = i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m
        public int U() {
            return this.f86906g - this.f86907h;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void a(List<Long> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof f2)) {
                int i12 = this.f86909j & 7;
                if (i12 != 0) {
                    if (i12 != 2) {
                        throw InvalidProtocolBufferException.f();
                    }
                    int iH0 = this.f86906g + h0();
                    while (this.f86906g < iH0) {
                        target.add(Long.valueOf(z.d(i0())));
                    }
                    return;
                }
                do {
                    target.add(Long.valueOf(F()));
                    if (W()) {
                        return;
                    } else {
                        i10 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i10;
                return;
            }
            f2 f2Var = (f2) target;
            int i13 = this.f86909j & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw InvalidProtocolBufferException.f();
                }
                int iH02 = this.f86906g + h0();
                while (this.f86906g < iH02) {
                    f2Var.H(z.d(i0()));
                }
                return;
            }
            do {
                f2Var.H(F());
                if (W()) {
                    return;
                } else {
                    i11 = this.f86906g;
                }
            } while (h0() == this.f86909j);
            this.f86906g = i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public long b() throws IOException {
            m0(1);
            return c0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public int c() throws IOException {
            m0(0);
            return h0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public int d() throws IOException {
            m0(0);
            return h0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public int e() throws IOException {
            m0(0);
            return z.c(h0());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void f(List<Boolean> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof q)) {
                int i12 = this.f86909j & 7;
                if (i12 != 0) {
                    if (i12 != 2) {
                        throw InvalidProtocolBufferException.f();
                    }
                    int iH0 = this.f86906g + h0();
                    while (this.f86906g < iH0) {
                        target.add(Boolean.valueOf(h0() != 0));
                    }
                    l0(iH0);
                    return;
                }
                do {
                    target.add(Boolean.valueOf(w()));
                    if (W()) {
                        return;
                    } else {
                        i10 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i10;
                return;
            }
            q qVar = (q) target;
            int i13 = this.f86909j & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw InvalidProtocolBufferException.f();
                }
                int iH02 = this.f86906g + h0();
                while (this.f86906g < iH02) {
                    qVar.C(h0() != 0);
                }
                l0(iH02);
                return;
            }
            do {
                qVar.C(w());
                if (W()) {
                    return;
                } else {
                    i11 = this.f86906g;
                }
            } while (h0() == this.f86909j);
            this.f86906g = i11;
        }

        public String f0(boolean requireUtf8) throws IOException {
            m0(2);
            int iH0 = h0();
            if (iH0 == 0) {
                return "";
            }
            k0(iH0);
            if (requireUtf8) {
                byte[] bArr = this.f86905f;
                int i10 = this.f86906g;
                if (!t4.u(bArr, i10, i10 + iH0)) {
                    throw InvalidProtocolBufferException.e();
                }
            }
            String str = new String(this.f86905f, this.f86906g, iH0, r1.f86999b);
            this.f86906g += iH0;
            return str;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public u g() throws IOException {
            m0(2);
            int iH0 = h0();
            if (iH0 == 0) {
                return u.f87125f;
            }
            k0(iH0);
            u uVarG0 = this.f86904e ? u.G0(this.f86905f, this.f86906g, iH0) : u.x(this.f86905f, this.f86906g, iH0);
            this.f86906g += iH0;
            return uVarG0;
        }

        public void g0(List<String> target, boolean requireUtf8) throws IOException {
            int i10;
            int i11;
            if ((this.f86909j & 7) != 2) {
                throw InvalidProtocolBufferException.f();
            }
            if (!(target instanceof z1) || requireUtf8) {
                do {
                    target.add(f0(requireUtf8));
                    if (W()) {
                        return;
                    } else {
                        i10 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i10;
                return;
            }
            z1 z1Var = (z1) target;
            do {
                z1Var.p2(g());
                if (W()) {
                    return;
                } else {
                    i11 = this.f86906g;
                }
            } while (h0() == this.f86909j);
            this.f86906g = i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public int getTag() {
            return this.f86909j;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void h(List<Integer> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof q1)) {
                int i12 = this.f86909j & 7;
                if (i12 != 0) {
                    if (i12 != 2) {
                        throw InvalidProtocolBufferException.f();
                    }
                    int iH0 = this.f86906g + h0();
                    while (this.f86906g < iH0) {
                        target.add(Integer.valueOf(z.c(h0())));
                    }
                    return;
                }
                do {
                    target.add(Integer.valueOf(e()));
                    if (W()) {
                        return;
                    } else {
                        i10 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i10;
                return;
            }
            q1 q1Var = (q1) target;
            int i13 = this.f86909j & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw InvalidProtocolBufferException.f();
                }
                int iH02 = this.f86906g + h0();
                while (this.f86906g < iH02) {
                    q1Var.d0(z.c(h0()));
                }
                return;
            }
            do {
                q1Var.d0(e());
                if (W()) {
                    return;
                } else {
                    i11 = this.f86906g;
                }
            } while (h0() == this.f86909j);
            this.f86906g = i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public long i() throws IOException {
            m0(0);
            return i0();
        }

        public long i0() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10 = this.f86906g;
            int i11 = this.f86908i;
            if (i11 == i10) {
                throw InvalidProtocolBufferException.n();
            }
            byte[] bArr = this.f86905f;
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f86906g = i12;
                return b10;
            }
            if (i11 - i12 < 9) {
                return j0();
            }
            int i13 = i10 + 2;
            int i14 = (bArr[i12] << 7) ^ b10;
            if (i14 < 0) {
                j10 = i14 ^ androidx.work.z0.f65976n;
            } else {
                int i15 = i10 + 3;
                int i16 = (bArr[i13] << com.google.common.base.c.f81825p) ^ i14;
                if (i16 >= 0) {
                    j10 = i16 ^ 16256;
                    i13 = i15;
                } else {
                    int i17 = i10 + 4;
                    int i18 = i16 ^ (bArr[i15] << com.google.common.base.c.f81834y);
                    if (i18 < 0) {
                        long j13 = (-2080896) ^ i18;
                        i13 = i17;
                        j10 = j13;
                    } else {
                        long j14 = i18;
                        i13 = i10 + 5;
                        long j15 = j14 ^ (((long) bArr[i17]) << 28);
                        if (j15 >= 0) {
                            j12 = 266354560;
                        } else {
                            int i19 = i10 + 6;
                            long j16 = j15 ^ (((long) bArr[i13]) << 35);
                            if (j16 < 0) {
                                j11 = -34093383808L;
                            } else {
                                i13 = i10 + 7;
                                j15 = j16 ^ (((long) bArr[i19]) << 42);
                                if (j15 >= 0) {
                                    j12 = 4363953127296L;
                                } else {
                                    i19 = i10 + 8;
                                    j16 = j15 ^ (((long) bArr[i13]) << 49);
                                    if (j16 < 0) {
                                        j11 = -558586000294016L;
                                    } else {
                                        i13 = i10 + 9;
                                        long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                        if (j17 < 0) {
                                            int i20 = i10 + 10;
                                            if (bArr[i13] < 0) {
                                                throw InvalidProtocolBufferException.g();
                                            }
                                            i13 = i20;
                                        }
                                        j10 = j17;
                                    }
                                }
                            }
                            j10 = j16 ^ j11;
                            i13 = i19;
                        }
                        j10 = j15 ^ j12;
                    }
                }
            }
            this.f86906g = i13;
            return j10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void j(List<Long> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof f2)) {
                int i12 = this.f86909j & 7;
                if (i12 == 1) {
                    do {
                        target.add(Long.valueOf(b()));
                        if (W()) {
                            return;
                        } else {
                            i10 = this.f86906g;
                        }
                    } while (h0() == this.f86909j);
                    this.f86906g = i10;
                    return;
                }
                if (i12 != 2) {
                    throw InvalidProtocolBufferException.f();
                }
                int iH0 = h0();
                s0(iH0);
                int i13 = this.f86906g + iH0;
                while (this.f86906g < i13) {
                    target.add(Long.valueOf(d0()));
                }
                return;
            }
            f2 f2Var = (f2) target;
            int i14 = this.f86909j & 7;
            if (i14 == 1) {
                do {
                    f2Var.H(b());
                    if (W()) {
                        return;
                    } else {
                        i11 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i11;
                return;
            }
            if (i14 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int iH02 = h0();
            s0(iH02);
            int i15 = this.f86906g + iH02;
            while (this.f86906g < i15) {
                f2Var.H(d0());
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void k(List<Integer> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof q1)) {
                int i12 = this.f86909j & 7;
                if (i12 == 0) {
                    do {
                        target.add(Integer.valueOf(B()));
                        if (W()) {
                            return;
                        } else {
                            i10 = this.f86906g;
                        }
                    } while (h0() == this.f86909j);
                    this.f86906g = i10;
                    return;
                }
                if (i12 != 2) {
                    throw InvalidProtocolBufferException.f();
                }
                int iH0 = this.f86906g + h0();
                while (this.f86906g < iH0) {
                    target.add(Integer.valueOf(h0()));
                }
                l0(iH0);
                return;
            }
            q1 q1Var = (q1) target;
            int i13 = this.f86909j & 7;
            if (i13 == 0) {
                do {
                    q1Var.d0(B());
                    if (W()) {
                        return;
                    } else {
                        i11 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i11;
                return;
            }
            if (i13 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int iH02 = this.f86906g + h0();
            while (this.f86906g < iH02) {
                q1Var.d0(h0());
            }
            l0(iH02);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void l(List<Integer> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof q1)) {
                int i12 = this.f86909j & 7;
                if (i12 == 2) {
                    int iH0 = h0();
                    r0(iH0);
                    int i13 = this.f86906g + iH0;
                    while (this.f86906g < i13) {
                        target.add(Integer.valueOf(b0()));
                    }
                    return;
                }
                if (i12 != 5) {
                    throw InvalidProtocolBufferException.f();
                }
                do {
                    target.add(Integer.valueOf(E()));
                    if (W()) {
                        return;
                    } else {
                        i10 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i10;
                return;
            }
            q1 q1Var = (q1) target;
            int i14 = this.f86909j & 7;
            if (i14 == 2) {
                int iH02 = h0();
                r0(iH02);
                int i15 = this.f86906g + iH02;
                while (this.f86906g < i15) {
                    q1Var.d0(b0());
                }
                return;
            }
            if (i14 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            do {
                q1Var.d0(E());
                if (W()) {
                    return;
                } else {
                    i11 = this.f86906g;
                }
            } while (h0() == this.f86909j);
            this.f86906g = i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public int m() throws IOException {
            if (W()) {
                return Integer.MAX_VALUE;
            }
            int iH0 = h0();
            this.f86909j = iH0;
            if (iH0 == this.f86910k) {
                return Integer.MAX_VALUE;
            }
            return iH0 >>> 3;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void n(List<String> target) throws IOException {
            g0(target, false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void o(List<Float> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof g1)) {
                int i12 = this.f86909j & 7;
                if (i12 == 2) {
                    int iH0 = h0();
                    r0(iH0);
                    int i13 = this.f86906g + iH0;
                    while (this.f86906g < i13) {
                        target.add(Float.valueOf(Float.intBitsToFloat(b0())));
                    }
                    return;
                }
                if (i12 != 5) {
                    throw InvalidProtocolBufferException.f();
                }
                do {
                    target.add(Float.valueOf(readFloat()));
                    if (W()) {
                        return;
                    } else {
                        i10 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i10;
                return;
            }
            g1 g1Var = (g1) target;
            int i14 = this.f86909j & 7;
            if (i14 == 2) {
                int iH02 = h0();
                r0(iH02);
                int i15 = this.f86906g + iH02;
                while (this.f86906g < i15) {
                    g1Var.P(Float.intBitsToFloat(b0()));
                }
                return;
            }
            if (i14 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            do {
                g1Var.P(readFloat());
                if (W()) {
                    return;
                } else {
                    i11 = this.f86906g;
                }
            } while (h0() == this.f86909j);
            this.f86906g = i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public boolean q() throws IOException {
            int i10;
            if (W() || (i10 = this.f86909j) == this.f86910k) {
                return false;
            }
            int i11 = i10 & 7;
            if (i11 == 0) {
                p0();
                return true;
            }
            if (i11 == 1) {
                n0(8);
                return true;
            }
            if (i11 == 2) {
                n0(h0());
                return true;
            }
            if (i11 == 3) {
                o0();
                return true;
            }
            if (i11 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            n0(4);
            return true;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void r(List<u> target) throws IOException {
            int i10;
            if ((this.f86909j & 7) != 2) {
                throw InvalidProtocolBufferException.f();
            }
            do {
                target.add(g());
                if (W()) {
                    return;
                } else {
                    i10 = this.f86906g;
                }
            } while (h0() == this.f86909j);
            this.f86906g = i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public double readDouble() throws IOException {
            m0(1);
            return Double.longBitsToDouble(c0());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public float readFloat() throws IOException {
            m0(5);
            return Float.intBitsToFloat(a0());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void s(List<Double> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof e0)) {
                int i12 = this.f86909j & 7;
                if (i12 == 1) {
                    do {
                        target.add(Double.valueOf(readDouble()));
                        if (W()) {
                            return;
                        } else {
                            i10 = this.f86906g;
                        }
                    } while (h0() == this.f86909j);
                    this.f86906g = i10;
                    return;
                }
                if (i12 != 2) {
                    throw InvalidProtocolBufferException.f();
                }
                int iH0 = h0();
                s0(iH0);
                int i13 = this.f86906g + iH0;
                while (this.f86906g < i13) {
                    target.add(Double.valueOf(Double.longBitsToDouble(d0())));
                }
                return;
            }
            e0 e0Var = (e0) target;
            int i14 = this.f86909j & 7;
            if (i14 == 1) {
                do {
                    e0Var.L(readDouble());
                    if (W()) {
                        return;
                    } else {
                        i11 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i11;
                return;
            }
            if (i14 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int iH02 = h0();
            s0(iH02);
            int i15 = this.f86906g + iH02;
            while (this.f86906g < i15) {
                e0Var.L(Double.longBitsToDouble(d0()));
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public long t() throws IOException {
            m0(0);
            return i0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public long u() throws IOException {
            m0(1);
            return c0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void v(List<Integer> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof q1)) {
                int i12 = this.f86909j & 7;
                if (i12 == 2) {
                    int iH0 = h0();
                    r0(iH0);
                    int i13 = this.f86906g + iH0;
                    while (this.f86906g < i13) {
                        target.add(Integer.valueOf(b0()));
                    }
                    return;
                }
                if (i12 != 5) {
                    throw InvalidProtocolBufferException.f();
                }
                do {
                    target.add(Integer.valueOf(H()));
                    if (W()) {
                        return;
                    } else {
                        i10 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i10;
                return;
            }
            q1 q1Var = (q1) target;
            int i14 = this.f86909j & 7;
            if (i14 == 2) {
                int iH02 = h0();
                r0(iH02);
                int i15 = this.f86906g + iH02;
                while (this.f86906g < i15) {
                    q1Var.d0(b0());
                }
                return;
            }
            if (i14 != 5) {
                throw InvalidProtocolBufferException.f();
            }
            do {
                q1Var.d0(H());
                if (W()) {
                    return;
                } else {
                    i11 = this.f86906g;
                }
            } while (h0() == this.f86909j);
            this.f86906g = i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public boolean w() throws IOException {
            m0(0);
            return h0() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void x(List<Long> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof f2)) {
                int i12 = this.f86909j & 7;
                if (i12 == 0) {
                    do {
                        target.add(Long.valueOf(i()));
                        if (W()) {
                            return;
                        } else {
                            i10 = this.f86906g;
                        }
                    } while (h0() == this.f86909j);
                    this.f86906g = i10;
                    return;
                }
                if (i12 != 2) {
                    throw InvalidProtocolBufferException.f();
                }
                int iH0 = this.f86906g + h0();
                while (this.f86906g < iH0) {
                    target.add(Long.valueOf(i0()));
                }
                l0(iH0);
                return;
            }
            f2 f2Var = (f2) target;
            int i13 = this.f86909j & 7;
            if (i13 == 0) {
                do {
                    f2Var.H(i());
                    if (W()) {
                        return;
                    } else {
                        i11 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i11;
                return;
            }
            if (i13 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int iH02 = this.f86906g + h0();
            while (this.f86906g < iH02) {
                f2Var.H(i0());
            }
            l0(iH02);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void y(List<Long> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof f2)) {
                int i12 = this.f86909j & 7;
                if (i12 == 0) {
                    do {
                        target.add(Long.valueOf(t()));
                        if (W()) {
                            return;
                        } else {
                            i10 = this.f86906g;
                        }
                    } while (h0() == this.f86909j);
                    this.f86906g = i10;
                    return;
                }
                if (i12 != 2) {
                    throw InvalidProtocolBufferException.f();
                }
                int iH0 = this.f86906g + h0();
                while (this.f86906g < iH0) {
                    target.add(Long.valueOf(i0()));
                }
                l0(iH0);
                return;
            }
            f2 f2Var = (f2) target;
            int i13 = this.f86909j & 7;
            if (i13 == 0) {
                do {
                    f2Var.H(t());
                    if (W()) {
                        return;
                    } else {
                        i11 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i11;
                return;
            }
            if (i13 != 2) {
                throw InvalidProtocolBufferException.f();
            }
            int iH02 = this.f86906g + h0();
            while (this.f86906g < iH02) {
                f2Var.H(i0());
            }
            l0(iH02);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.m3
        public void z(List<Integer> target) throws IOException {
            int i10;
            int i11;
            if (!(target instanceof q1)) {
                int i12 = this.f86909j & 7;
                if (i12 != 0) {
                    if (i12 != 2) {
                        throw InvalidProtocolBufferException.f();
                    }
                    int iH0 = this.f86906g + h0();
                    while (this.f86906g < iH0) {
                        target.add(Integer.valueOf(h0()));
                    }
                    return;
                }
                do {
                    target.add(Integer.valueOf(d()));
                    if (W()) {
                        return;
                    } else {
                        i10 = this.f86906g;
                    }
                } while (h0() == this.f86909j);
                this.f86906g = i10;
                return;
            }
            q1 q1Var = (q1) target;
            int i13 = this.f86909j & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw InvalidProtocolBufferException.f();
                }
                int iH02 = this.f86906g + h0();
                while (this.f86906g < iH02) {
                    q1Var.d0(h0());
                }
                return;
            }
            do {
                q1Var.d0(d());
                if (W()) {
                    return;
                } else {
                    i11 = this.f86906g;
                }
            } while (h0() == this.f86909j);
            this.f86906g = i11;
        }
    }

    private m() {
    }

    public static m V(ByteBuffer buffer, boolean bufferIsImmutable) {
        if (buffer.hasArray()) {
            return new b(buffer, bufferIsImmutable);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    public abstract int U();

    @Override // com.google.crypto.tink.shaded.protobuf.m3
    public boolean p() {
        return false;
    }

    m(a aVar) {
    }
}