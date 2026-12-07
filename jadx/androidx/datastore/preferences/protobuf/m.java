package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.b2;
import androidx.datastore.preferences.protobuf.u4;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BinaryReader.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class m implements l3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f44912c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f44913d = 7;

    /* JADX INFO: compiled from: BinaryReader.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44914a;

        static {
            int[] iArr = new int[u4.b.values().length];
            f44914a = iArr;
            try {
                iArr[u4.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44914a[u4.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44914a[u4.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44914a[u4.b.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44914a[u4.b.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44914a[u4.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44914a[u4.b.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f44914a[u4.b.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f44914a[u4.b.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f44914a[u4.b.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f44914a[u4.b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f44914a[u4.b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f44914a[u4.b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f44914a[u4.b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f44914a[u4.b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f44914a[u4.b.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f44914a[u4.b.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BinaryReader.java */
    static final class b extends m {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f44915e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final byte[] f44916f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f44917g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f44918h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f44919i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f44920j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f44921k;

        public b(ByteBuffer byteBuffer, boolean z10) {
            this.f44915e = z10;
            this.f44916f = byteBuffer.array();
            int iPosition = byteBuffer.position() + byteBuffer.arrayOffset();
            this.f44917g = iPosition;
            this.f44918h = iPosition;
            this.f44919i = byteBuffer.limit() + byteBuffer.arrayOffset();
        }

        private boolean U() {
            return this.f44917g == this.f44919i;
        }

        private byte V() throws IOException {
            int i10 = this.f44917g;
            if (i10 == this.f44919i) {
                throw InvalidProtocolBufferException.l();
            }
            byte[] bArr = this.f44916f;
            this.f44917g = i10 + 1;
            return bArr[i10];
        }

        private Object W(u4.b bVar, Class<?> cls, s0 s0Var) throws IOException {
            switch (a.f44914a[bVar.ordinal()]) {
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
                    return K(cls, s0Var);
                case 11:
                    return Integer.valueOf(H());
                case 12:
                    return Long.valueOf(b());
                case 13:
                    return Integer.valueOf(e());
                case 14:
                    return Long.valueOf(F());
                case 15:
                    return d0(true);
                case 16:
                    return Integer.valueOf(c());
                case 17:
                    return Long.valueOf(i());
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        private <T> T X(n3<T> n3Var, s0 s0Var) throws IOException {
            int i10 = this.f44921k;
            this.f44921k = ((this.f44920j >>> 3) << 3) | 4;
            try {
                T tE = n3Var.e();
                n3Var.g(tE, this, s0Var);
                n3Var.c(tE);
                if (this.f44920j == this.f44921k) {
                    return tE;
                }
                throw InvalidProtocolBufferException.h();
            } finally {
                this.f44921k = i10;
            }
        }

        private int Y() throws IOException {
            i0(4);
            return Z();
        }

        private int Z() {
            int i10 = this.f44917g;
            byte[] bArr = this.f44916f;
            this.f44917g = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        private long a0() throws IOException {
            i0(8);
            return b0();
        }

        private long b0() {
            int i10 = this.f44917g;
            byte[] bArr = this.f44916f;
            this.f44917g = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        private <T> T c0(n3<T> n3Var, s0 s0Var) throws IOException {
            int iF0 = f0();
            i0(iF0);
            int i10 = this.f44919i;
            int i11 = this.f44917g + iF0;
            this.f44919i = i11;
            try {
                T tE = n3Var.e();
                n3Var.g(tE, this, s0Var);
                n3Var.c(tE);
                if (this.f44917g == i11) {
                    return tE;
                }
                throw InvalidProtocolBufferException.h();
            } finally {
                this.f44919i = i10;
            }
        }

        private int f0() throws IOException {
            int i10;
            int i11 = this.f44917g;
            int i12 = this.f44919i;
            if (i12 == i11) {
                throw InvalidProtocolBufferException.l();
            }
            byte[] bArr = this.f44916f;
            int i13 = i11 + 1;
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                this.f44917g = i13;
                return b10;
            }
            if (i12 - i13 < 9) {
                return (int) h0();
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
                                                throw InvalidProtocolBufferException.f();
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
            this.f44917g = i14;
            return i10;
        }

        private long h0() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte bV = V();
                j10 |= ((long) (bV & 127)) << i10;
                if ((bV & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void i0(int i10) throws IOException {
            if (i10 < 0 || i10 > this.f44919i - this.f44917g) {
                throw InvalidProtocolBufferException.l();
            }
        }

        private void j0(int i10) throws IOException {
            if (this.f44917g != i10) {
                throw InvalidProtocolBufferException.l();
            }
        }

        private void k0(int i10) throws IOException {
            if ((this.f44920j & 7) != i10) {
                throw InvalidProtocolBufferException.e();
            }
        }

        private void l0(int i10) throws IOException {
            i0(i10);
            this.f44917g += i10;
        }

        private void m0() throws IOException {
            int i10 = this.f44921k;
            this.f44921k = ((this.f44920j >>> 3) << 3) | 4;
            while (m() != Integer.MAX_VALUE && q()) {
            }
            if (this.f44920j != this.f44921k) {
                throw InvalidProtocolBufferException.h();
            }
            this.f44921k = i10;
        }

        private void n0() throws IOException {
            int i10 = this.f44919i;
            int i11 = this.f44917g;
            if (i10 - i11 >= 10) {
                byte[] bArr = this.f44916f;
                int i12 = 0;
                while (i12 < 10) {
                    int i13 = i11 + 1;
                    if (bArr[i11] >= 0) {
                        this.f44917g = i13;
                        return;
                    } else {
                        i12++;
                        i11 = i13;
                    }
                }
            }
            o0();
        }

        private void o0() throws IOException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (V() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void p0(int i10) throws IOException {
            i0(i10);
            if ((i10 & 3) != 0) {
                throw InvalidProtocolBufferException.h();
            }
        }

        private void q0(int i10) throws IOException {
            i0(i10);
            if ((i10 & 7) != 0) {
                throw InvalidProtocolBufferException.h();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void A(List<String> list) throws IOException {
            e0(list, true);
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public int B() throws IOException {
            k0(0);
            return f0();
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void C(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof z1)) {
                int i12 = this.f44920j & 7;
                if (i12 == 1) {
                    do {
                        list.add(Long.valueOf(u()));
                        if (U()) {
                            return;
                        } else {
                            i10 = this.f44917g;
                        }
                    } while (f0() == this.f44920j);
                    this.f44917g = i10;
                    return;
                }
                if (i12 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iF0 = f0();
                q0(iF0);
                int i13 = this.f44917g + iF0;
                while (this.f44917g < i13) {
                    list.add(Long.valueOf(b0()));
                }
                return;
            }
            z1 z1Var = (z1) list;
            int i14 = this.f44920j & 7;
            if (i14 == 1) {
                do {
                    z1Var.H(u());
                    if (U()) {
                        return;
                    } else {
                        i11 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i11;
                return;
            }
            if (i14 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF02 = f0();
            q0(iF02);
            int i15 = this.f44917g + iF02;
            while (this.f44917g < i15) {
                z1Var.H(b0());
            }
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void D(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof n1)) {
                int i12 = this.f44920j & 7;
                if (i12 != 0) {
                    if (i12 != 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    int iF0 = this.f44917g + f0();
                    while (this.f44917g < iF0) {
                        list.add(Integer.valueOf(f0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(c()));
                    if (U()) {
                        return;
                    } else {
                        i10 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i10;
                return;
            }
            n1 n1Var = (n1) list;
            int i13 = this.f44920j & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iF02 = this.f44917g + f0();
                while (this.f44917g < iF02) {
                    n1Var.d0(f0());
                }
                return;
            }
            do {
                n1Var.d0(c());
                if (U()) {
                    return;
                } else {
                    i11 = this.f44917g;
                }
            } while (f0() == this.f44920j);
            this.f44917g = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public int E() throws IOException {
            k0(5);
            return Y();
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public long F() throws IOException {
            k0(0);
            return z.c(g0());
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public String G() throws IOException {
            return d0(false);
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public int H() throws IOException {
            k0(5);
            return Y();
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public String I() throws IOException {
            return d0(true);
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public <T> T J(n3<T> n3Var, s0 s0Var) throws IOException {
            k0(3);
            return (T) X(n3Var, s0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public <T> T K(Class<T> cls, s0 s0Var) throws IOException {
            k0(2);
            return (T) c0(g3.a().i(cls), s0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public <T> void L(List<T> list, Class<T> cls, s0 s0Var) throws IOException {
            R(list, g3.a().i(cls), s0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public <T> T M(n3<T> n3Var, s0 s0Var) throws IOException {
            k0(2);
            return (T) c0(n3Var, s0Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.l3
        public <T> void N(List<T> list, n3<T> n3Var, s0 s0Var) throws IOException {
            int i10;
            int i11 = this.f44920j;
            if ((i11 & 7) != 2) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(c0(n3Var, s0Var));
                if (U()) {
                    return;
                } else {
                    i10 = this.f44917g;
                }
            } while (f0() == i11);
            this.f44917g = i10;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public <T> T O(Class<T> cls, s0 s0Var) throws IOException {
            k0(3);
            return (T) X(g3.a().i(cls), s0Var);
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public <T> void P(List<T> list, Class<T> cls, s0 s0Var) throws IOException {
            N(list, g3.a().i(cls), s0Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.l3
        public <K, V> void Q(Map<K, V> map, b2.b<K, V> bVar, s0 s0Var) throws IOException {
            k0(2);
            int iF0 = f0();
            i0(iF0);
            int i10 = this.f44919i;
            this.f44919i = this.f44917g + iF0;
            try {
                Object objW = bVar.f44816b;
                Object objW2 = bVar.f44818d;
                while (true) {
                    int iM = m();
                    if (iM == Integer.MAX_VALUE) {
                        map.put(objW, objW2);
                        return;
                    }
                    if (iM == 1) {
                        objW = W(bVar.f44815a, null, null);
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
                        objW2 = W(bVar.f44817c, bVar.f44818d.getClass(), s0Var);
                    }
                }
            } finally {
                this.f44919i = i10;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.l3
        public <T> void R(List<T> list, n3<T> n3Var, s0 s0Var) throws IOException {
            int i10;
            int i11 = this.f44920j;
            if ((i11 & 7) != 3) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(X(n3Var, s0Var));
                if (U()) {
                    return;
                } else {
                    i10 = this.f44917g;
                }
            } while (f0() == i11);
            this.f44917g = i10;
        }

        @Override // androidx.datastore.preferences.protobuf.m
        public int S() {
            return this.f44917g - this.f44918h;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void a(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof z1)) {
                int i12 = this.f44920j & 7;
                if (i12 != 0) {
                    if (i12 != 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    int iF0 = this.f44917g + f0();
                    while (this.f44917g < iF0) {
                        list.add(Long.valueOf(z.c(g0())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(F()));
                    if (U()) {
                        return;
                    } else {
                        i10 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i10;
                return;
            }
            z1 z1Var = (z1) list;
            int i13 = this.f44920j & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iF02 = this.f44917g + f0();
                while (this.f44917g < iF02) {
                    z1Var.H(z.c(g0()));
                }
                return;
            }
            do {
                z1Var.H(F());
                if (U()) {
                    return;
                } else {
                    i11 = this.f44917g;
                }
            } while (f0() == this.f44920j);
            this.f44917g = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public long b() throws IOException {
            k0(1);
            return a0();
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public int c() throws IOException {
            k0(0);
            return f0();
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public int d() throws IOException {
            k0(0);
            return f0();
        }

        public String d0(boolean z10) throws IOException {
            k0(2);
            int iF0 = f0();
            if (iF0 == 0) {
                return "";
            }
            i0(iF0);
            if (z10) {
                byte[] bArr = this.f44916f;
                int i10 = this.f44917g;
                if (!r4.u(bArr, i10, i10 + iF0)) {
                    throw InvalidProtocolBufferException.d();
                }
            }
            String str = new String(this.f44916f, this.f44917g, iF0, p1.f45010a);
            this.f44917g += iF0;
            return str;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public int e() throws IOException {
            k0(0);
            return z.b(f0());
        }

        public void e0(List<String> list, boolean z10) throws IOException {
            int i10;
            int i11;
            if ((this.f44920j & 7) != 2) {
                throw InvalidProtocolBufferException.e();
            }
            if (!(list instanceof v1) || z10) {
                do {
                    list.add(d0(z10));
                    if (U()) {
                        return;
                    } else {
                        i10 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i10;
                return;
            }
            v1 v1Var = (v1) list;
            do {
                v1Var.T1(g());
                if (U()) {
                    return;
                } else {
                    i11 = this.f44917g;
                }
            } while (f0() == this.f44920j);
            this.f44917g = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void f(List<Boolean> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof s)) {
                int i12 = this.f44920j & 7;
                if (i12 != 0) {
                    if (i12 != 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    int iF0 = this.f44917g + f0();
                    while (this.f44917g < iF0) {
                        list.add(Boolean.valueOf(f0() != 0));
                    }
                    j0(iF0);
                    return;
                }
                do {
                    list.add(Boolean.valueOf(w()));
                    if (U()) {
                        return;
                    } else {
                        i10 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i10;
                return;
            }
            s sVar = (s) list;
            int i13 = this.f44920j & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iF02 = this.f44917g + f0();
                while (this.f44917g < iF02) {
                    sVar.C(f0() != 0);
                }
                j0(iF02);
                return;
            }
            do {
                sVar.C(w());
                if (U()) {
                    return;
                } else {
                    i11 = this.f44917g;
                }
            } while (f0() == this.f44920j);
            this.f44917g = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public w g() throws IOException {
            k0(2);
            int iF0 = f0();
            if (iF0 == 0) {
                return w.f45174e;
            }
            i0(iF0);
            w wVarA0 = this.f44915e ? w.A0(this.f44916f, this.f44917g, iF0) : w.x(this.f44916f, this.f44917g, iF0);
            this.f44917g += iF0;
            return wVarA0;
        }

        public long g0() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10 = this.f44917g;
            int i11 = this.f44919i;
            if (i11 == i10) {
                throw InvalidProtocolBufferException.l();
            }
            byte[] bArr = this.f44916f;
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f44917g = i12;
                return b10;
            }
            if (i11 - i12 < 9) {
                return h0();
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
                                                throw InvalidProtocolBufferException.f();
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
            this.f44917g = i13;
            return j10;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public int getTag() {
            return this.f44920j;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void h(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof n1)) {
                int i12 = this.f44920j & 7;
                if (i12 != 0) {
                    if (i12 != 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    int iF0 = this.f44917g + f0();
                    while (this.f44917g < iF0) {
                        list.add(Integer.valueOf(z.b(f0())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(e()));
                    if (U()) {
                        return;
                    } else {
                        i10 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i10;
                return;
            }
            n1 n1Var = (n1) list;
            int i13 = this.f44920j & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iF02 = this.f44917g + f0();
                while (this.f44917g < iF02) {
                    n1Var.d0(z.b(f0()));
                }
                return;
            }
            do {
                n1Var.d0(e());
                if (U()) {
                    return;
                } else {
                    i11 = this.f44917g;
                }
            } while (f0() == this.f44920j);
            this.f44917g = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public long i() throws IOException {
            k0(0);
            return g0();
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void j(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof z1)) {
                int i12 = this.f44920j & 7;
                if (i12 == 1) {
                    do {
                        list.add(Long.valueOf(b()));
                        if (U()) {
                            return;
                        } else {
                            i10 = this.f44917g;
                        }
                    } while (f0() == this.f44920j);
                    this.f44917g = i10;
                    return;
                }
                if (i12 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iF0 = f0();
                q0(iF0);
                int i13 = this.f44917g + iF0;
                while (this.f44917g < i13) {
                    list.add(Long.valueOf(b0()));
                }
                return;
            }
            z1 z1Var = (z1) list;
            int i14 = this.f44920j & 7;
            if (i14 == 1) {
                do {
                    z1Var.H(b());
                    if (U()) {
                        return;
                    } else {
                        i11 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i11;
                return;
            }
            if (i14 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF02 = f0();
            q0(iF02);
            int i15 = this.f44917g + iF02;
            while (this.f44917g < i15) {
                z1Var.H(b0());
            }
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void k(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof n1)) {
                int i12 = this.f44920j & 7;
                if (i12 == 0) {
                    do {
                        list.add(Integer.valueOf(B()));
                        if (U()) {
                            return;
                        } else {
                            i10 = this.f44917g;
                        }
                    } while (f0() == this.f44920j);
                    this.f44917g = i10;
                    return;
                }
                if (i12 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iF0 = this.f44917g + f0();
                while (this.f44917g < iF0) {
                    list.add(Integer.valueOf(f0()));
                }
                j0(iF0);
                return;
            }
            n1 n1Var = (n1) list;
            int i13 = this.f44920j & 7;
            if (i13 == 0) {
                do {
                    n1Var.d0(B());
                    if (U()) {
                        return;
                    } else {
                        i11 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i11;
                return;
            }
            if (i13 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF02 = this.f44917g + f0();
            while (this.f44917g < iF02) {
                n1Var.d0(f0());
            }
            j0(iF02);
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void l(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof n1)) {
                int i12 = this.f44920j & 7;
                if (i12 == 2) {
                    int iF0 = f0();
                    p0(iF0);
                    int i13 = this.f44917g + iF0;
                    while (this.f44917g < i13) {
                        list.add(Integer.valueOf(Z()));
                    }
                    return;
                }
                if (i12 != 5) {
                    throw InvalidProtocolBufferException.e();
                }
                do {
                    list.add(Integer.valueOf(E()));
                    if (U()) {
                        return;
                    } else {
                        i10 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i10;
                return;
            }
            n1 n1Var = (n1) list;
            int i14 = this.f44920j & 7;
            if (i14 == 2) {
                int iF02 = f0();
                p0(iF02);
                int i15 = this.f44917g + iF02;
                while (this.f44917g < i15) {
                    n1Var.d0(Z());
                }
                return;
            }
            if (i14 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                n1Var.d0(E());
                if (U()) {
                    return;
                } else {
                    i11 = this.f44917g;
                }
            } while (f0() == this.f44920j);
            this.f44917g = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public int m() throws IOException {
            if (U()) {
                return Integer.MAX_VALUE;
            }
            int iF0 = f0();
            this.f44920j = iF0;
            if (iF0 == this.f44921k) {
                return Integer.MAX_VALUE;
            }
            return iF0 >>> 3;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void n(List<String> list) throws IOException {
            e0(list, false);
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void o(List<Float> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof e1)) {
                int i12 = this.f44920j & 7;
                if (i12 == 2) {
                    int iF0 = f0();
                    p0(iF0);
                    int i13 = this.f44917g + iF0;
                    while (this.f44917g < i13) {
                        list.add(Float.valueOf(Float.intBitsToFloat(Z())));
                    }
                    return;
                }
                if (i12 != 5) {
                    throw InvalidProtocolBufferException.e();
                }
                do {
                    list.add(Float.valueOf(readFloat()));
                    if (U()) {
                        return;
                    } else {
                        i10 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i10;
                return;
            }
            e1 e1Var = (e1) list;
            int i14 = this.f44920j & 7;
            if (i14 == 2) {
                int iF02 = f0();
                p0(iF02);
                int i15 = this.f44917g + iF02;
                while (this.f44917g < i15) {
                    e1Var.P(Float.intBitsToFloat(Z()));
                }
                return;
            }
            if (i14 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                e1Var.P(readFloat());
                if (U()) {
                    return;
                } else {
                    i11 = this.f44917g;
                }
            } while (f0() == this.f44920j);
            this.f44917g = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public boolean q() throws IOException {
            int i10;
            if (U() || (i10 = this.f44920j) == this.f44921k) {
                return false;
            }
            int i11 = i10 & 7;
            if (i11 == 0) {
                n0();
                return true;
            }
            if (i11 == 1) {
                l0(8);
                return true;
            }
            if (i11 == 2) {
                l0(f0());
                return true;
            }
            if (i11 == 3) {
                m0();
                return true;
            }
            if (i11 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            l0(4);
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void r(List<w> list) throws IOException {
            int i10;
            if ((this.f44920j & 7) != 2) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(g());
                if (U()) {
                    return;
                } else {
                    i10 = this.f44917g;
                }
            } while (f0() == this.f44920j);
            this.f44917g = i10;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public double readDouble() throws IOException {
            k0(1);
            return Double.longBitsToDouble(a0());
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public float readFloat() throws IOException {
            k0(5);
            return Float.intBitsToFloat(Y());
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void s(List<Double> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof c0)) {
                int i12 = this.f44920j & 7;
                if (i12 == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (U()) {
                            return;
                        } else {
                            i10 = this.f44917g;
                        }
                    } while (f0() == this.f44920j);
                    this.f44917g = i10;
                    return;
                }
                if (i12 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iF0 = f0();
                q0(iF0);
                int i13 = this.f44917g + iF0;
                while (this.f44917g < i13) {
                    list.add(Double.valueOf(Double.longBitsToDouble(b0())));
                }
                return;
            }
            c0 c0Var = (c0) list;
            int i14 = this.f44920j & 7;
            if (i14 == 1) {
                do {
                    c0Var.L(readDouble());
                    if (U()) {
                        return;
                    } else {
                        i11 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i11;
                return;
            }
            if (i14 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF02 = f0();
            q0(iF02);
            int i15 = this.f44917g + iF02;
            while (this.f44917g < i15) {
                c0Var.L(Double.longBitsToDouble(b0()));
            }
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public long t() throws IOException {
            k0(0);
            return g0();
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public long u() throws IOException {
            k0(1);
            return a0();
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void v(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof n1)) {
                int i12 = this.f44920j & 7;
                if (i12 == 2) {
                    int iF0 = f0();
                    p0(iF0);
                    int i13 = this.f44917g + iF0;
                    while (this.f44917g < i13) {
                        list.add(Integer.valueOf(Z()));
                    }
                    return;
                }
                if (i12 != 5) {
                    throw InvalidProtocolBufferException.e();
                }
                do {
                    list.add(Integer.valueOf(H()));
                    if (U()) {
                        return;
                    } else {
                        i10 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i10;
                return;
            }
            n1 n1Var = (n1) list;
            int i14 = this.f44920j & 7;
            if (i14 == 2) {
                int iF02 = f0();
                p0(iF02);
                int i15 = this.f44917g + iF02;
                while (this.f44917g < i15) {
                    n1Var.d0(Z());
                }
                return;
            }
            if (i14 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                n1Var.d0(H());
                if (U()) {
                    return;
                } else {
                    i11 = this.f44917g;
                }
            } while (f0() == this.f44920j);
            this.f44917g = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public boolean w() throws IOException {
            k0(0);
            return f0() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void x(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof z1)) {
                int i12 = this.f44920j & 7;
                if (i12 == 0) {
                    do {
                        list.add(Long.valueOf(i()));
                        if (U()) {
                            return;
                        } else {
                            i10 = this.f44917g;
                        }
                    } while (f0() == this.f44920j);
                    this.f44917g = i10;
                    return;
                }
                if (i12 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iF0 = this.f44917g + f0();
                while (this.f44917g < iF0) {
                    list.add(Long.valueOf(g0()));
                }
                j0(iF0);
                return;
            }
            z1 z1Var = (z1) list;
            int i13 = this.f44920j & 7;
            if (i13 == 0) {
                do {
                    z1Var.H(i());
                    if (U()) {
                        return;
                    } else {
                        i11 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i11;
                return;
            }
            if (i13 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF02 = this.f44917g + f0();
            while (this.f44917g < iF02) {
                z1Var.H(g0());
            }
            j0(iF02);
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void y(List<Long> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof z1)) {
                int i12 = this.f44920j & 7;
                if (i12 == 0) {
                    do {
                        list.add(Long.valueOf(t()));
                        if (U()) {
                            return;
                        } else {
                            i10 = this.f44917g;
                        }
                    } while (f0() == this.f44920j);
                    this.f44917g = i10;
                    return;
                }
                if (i12 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iF0 = this.f44917g + f0();
                while (this.f44917g < iF0) {
                    list.add(Long.valueOf(g0()));
                }
                j0(iF0);
                return;
            }
            z1 z1Var = (z1) list;
            int i13 = this.f44920j & 7;
            if (i13 == 0) {
                do {
                    z1Var.H(t());
                    if (U()) {
                        return;
                    } else {
                        i11 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i11;
                return;
            }
            if (i13 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iF02 = this.f44917g + f0();
            while (this.f44917g < iF02) {
                z1Var.H(g0());
            }
            j0(iF02);
        }

        @Override // androidx.datastore.preferences.protobuf.l3
        public void z(List<Integer> list) throws IOException {
            int i10;
            int i11;
            if (!(list instanceof n1)) {
                int i12 = this.f44920j & 7;
                if (i12 != 0) {
                    if (i12 != 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    int iF0 = this.f44917g + f0();
                    while (this.f44917g < iF0) {
                        list.add(Integer.valueOf(f0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(d()));
                    if (U()) {
                        return;
                    } else {
                        i10 = this.f44917g;
                    }
                } while (f0() == this.f44920j);
                this.f44917g = i10;
                return;
            }
            n1 n1Var = (n1) list;
            int i13 = this.f44920j & 7;
            if (i13 != 0) {
                if (i13 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iF02 = this.f44917g + f0();
                while (this.f44917g < iF02) {
                    n1Var.d0(f0());
                }
                return;
            }
            do {
                n1Var.d0(d());
                if (U()) {
                    return;
                } else {
                    i11 = this.f44917g;
                }
            } while (f0() == this.f44920j);
            this.f44917g = i11;
        }
    }

    private m() {
    }

    public static m T(ByteBuffer byteBuffer, boolean z10) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer, z10);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    public abstract int S();

    @Override // androidx.datastore.preferences.protobuf.l3
    public boolean p() {
        return false;
    }

    m(a aVar) {
    }
}