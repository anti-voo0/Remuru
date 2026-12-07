package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.p1;
import androidx.datastore.preferences.protobuf.u4;
import java.io.IOException;

/* JADX INFO: compiled from: ArrayDecoders.java */
/* JADX INFO: loaded from: classes2.dex */
final class l {

    /* JADX INFO: compiled from: ArrayDecoders.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44903a;

        static {
            int[] iArr = new int[u4.b.values().length];
            f44903a = iArr;
            try {
                iArr[u4.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44903a[u4.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44903a[u4.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44903a[u4.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44903a[u4.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44903a[u4.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44903a[u4.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f44903a[u4.b.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f44903a[u4.b.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f44903a[u4.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f44903a[u4.b.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f44903a[u4.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f44903a[u4.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f44903a[u4.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f44903a[u4.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f44903a[u4.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f44903a[u4.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f44903a[u4.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    l() {
    }

    static int A(int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) {
        n1 n1Var = (n1) kVar;
        int I = I(bArr, i11, bVar);
        n1Var.d0(z.b(bVar.f44904a));
        while (I < i12) {
            int I2 = I(bArr, I, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            I = I(bArr, I2, bVar);
            n1Var.d0(z.b(bVar.f44904a));
        }
        return I;
    }

    static int B(int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) {
        z1 z1Var = (z1) kVar;
        int iL = L(bArr, i11, bVar);
        z1Var.H(z.c(bVar.f44905b));
        while (iL < i12) {
            int I = I(bArr, iL, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            iL = L(bArr, I, bVar);
            z1Var.H(z.c(bVar.f44905b));
        }
        return iL;
    }

    static int C(byte[] bArr, int i10, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f44904a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i11 == 0) {
            bVar.f44906c = "";
            return I;
        }
        bVar.f44906c = new String(bArr, I, i11, p1.f45010a);
        return I + i11;
    }

    static int D(int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i11, bVar);
        int i13 = bVar.f44904a;
        if (i13 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i13 == 0) {
            kVar.add("");
        } else {
            kVar.add(new String(bArr, I, i13, p1.f45010a));
            I += i13;
        }
        while (I < i12) {
            int I2 = I(bArr, I, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            I = I(bArr, I2, bVar);
            int i14 = bVar.f44904a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i14 == 0) {
                kVar.add("");
            } else {
                kVar.add(new String(bArr, I, i14, p1.f45010a));
                I += i14;
            }
        }
        return I;
    }

    static int E(int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i11, bVar);
        int i13 = bVar.f44904a;
        if (i13 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i13 == 0) {
            kVar.add("");
        } else {
            int i14 = I + i13;
            if (!r4.u(bArr, I, i14)) {
                throw InvalidProtocolBufferException.d();
            }
            kVar.add(new String(bArr, I, i13, p1.f45010a));
            I = i14;
        }
        while (I < i12) {
            int I2 = I(bArr, I, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            I = I(bArr, I2, bVar);
            int i15 = bVar.f44904a;
            if (i15 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i15 == 0) {
                kVar.add("");
            } else {
                int i16 = I + i15;
                if (!r4.u(bArr, I, i16)) {
                    throw InvalidProtocolBufferException.d();
                }
                kVar.add(new String(bArr, I, i15, p1.f45010a));
                I = i16;
            }
        }
        return I;
    }

    static int F(byte[] bArr, int i10, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f44904a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i11 == 0) {
            bVar.f44906c = "";
            return I;
        }
        bVar.f44906c = r4.h(bArr, I, i11);
        return I + i11;
    }

    static int G(int i10, byte[] bArr, int i11, int i12, n4 n4Var, b bVar) throws InvalidProtocolBufferException {
        if ((i10 >>> 3) == 0) {
            throw InvalidProtocolBufferException.c();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            int iL = L(bArr, i11, bVar);
            n4Var.r(i10, Long.valueOf(bVar.f44905b));
            return iL;
        }
        if (i13 == 1) {
            n4Var.r(i10, Long.valueOf(j(bArr, i11)));
            return i11 + 8;
        }
        if (i13 == 2) {
            int I = I(bArr, i11, bVar);
            int i14 = bVar.f44904a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i14 > bArr.length - I) {
                throw InvalidProtocolBufferException.l();
            }
            if (i14 == 0) {
                n4Var.r(i10, w.f45174e);
            } else {
                n4Var.r(i10, w.x(bArr, I, i14));
            }
            return I + i14;
        }
        if (i13 != 3) {
            if (i13 != 5) {
                throw InvalidProtocolBufferException.c();
            }
            n4Var.r(i10, Integer.valueOf(h(bArr, i11)));
            return i11 + 4;
        }
        n4 n4VarP = n4.p();
        int i15 = (i10 & (-8)) | 4;
        int i16 = 0;
        while (true) {
            if (i11 >= i12) {
                break;
            }
            int I2 = I(bArr, i11, bVar);
            i16 = bVar.f44904a;
            if (i16 == i15) {
                i11 = I2;
                break;
            }
            i11 = G(i16, bArr, I2, i12, n4VarP, bVar);
        }
        if (i11 > i12 || i16 != i15) {
            throw InvalidProtocolBufferException.h();
        }
        n4Var.r(i10, n4VarP);
        return i11;
    }

    static int H(int i10, byte[] bArr, int i11, b bVar) {
        int i12 = i10 & 127;
        int i13 = i11 + 1;
        byte b10 = bArr[i11];
        if (b10 >= 0) {
            bVar.f44904a = i12 | (b10 << 7);
            return i13;
        }
        int i14 = i12 | ((b10 & 127) << 7);
        int i15 = i11 + 2;
        byte b11 = bArr[i13];
        if (b11 >= 0) {
            bVar.f44904a = i14 | (b11 << com.google.common.base.c.f81825p);
            return i15;
        }
        int i16 = i14 | ((b11 & 127) << 14);
        int i17 = i11 + 3;
        byte b12 = bArr[i15];
        if (b12 >= 0) {
            bVar.f44904a = i16 | (b12 << com.google.common.base.c.f81834y);
            return i17;
        }
        int i18 = i16 | ((b12 & 127) << 21);
        int i19 = i11 + 4;
        byte b13 = bArr[i17];
        if (b13 >= 0) {
            bVar.f44904a = i18 | (b13 << com.google.common.base.c.F);
            return i19;
        }
        int i20 = i18 | ((b13 & 127) << 28);
        while (true) {
            int i21 = i19 + 1;
            if (bArr[i19] >= 0) {
                bVar.f44904a = i20;
                return i21;
            }
            i19 = i21;
        }
    }

    static int I(byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 < 0) {
            return H(b10, bArr, i11, bVar);
        }
        bVar.f44904a = b10;
        return i11;
    }

    static int J(int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) {
        n1 n1Var = (n1) kVar;
        int I = I(bArr, i11, bVar);
        n1Var.d0(bVar.f44904a);
        while (I < i12) {
            int I2 = I(bArr, I, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            I = I(bArr, I2, bVar);
            n1Var.d0(bVar.f44904a);
        }
        return I;
    }

    static int K(long j10, byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        byte b10 = bArr[i10];
        long j11 = (j10 & 127) | (((long) (b10 & 127)) << 7);
        int i12 = 7;
        while (b10 < 0) {
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            i12 += 7;
            j11 |= ((long) (b11 & 127)) << i12;
            i11 = i13;
            b10 = b11;
        }
        bVar.f44905b = j11;
        return i11;
    }

    static int L(byte[] bArr, int i10, b bVar) {
        int i11 = i10 + 1;
        long j10 = bArr[i10];
        if (j10 < 0) {
            return K(j10, bArr, i11, bVar);
        }
        bVar.f44905b = j10;
        return i11;
    }

    static int M(int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) {
        z1 z1Var = (z1) kVar;
        int iL = L(bArr, i11, bVar);
        z1Var.H(bVar.f44905b);
        while (iL < i12) {
            int I = I(bArr, iL, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            iL = L(bArr, I, bVar);
            z1Var.H(bVar.f44905b);
        }
        return iL;
    }

    static int N(int i10, byte[] bArr, int i11, int i12, b bVar) throws InvalidProtocolBufferException {
        if ((i10 >>> 3) == 0) {
            throw InvalidProtocolBufferException.c();
        }
        int i13 = i10 & 7;
        if (i13 == 0) {
            return L(bArr, i11, bVar);
        }
        if (i13 == 1) {
            return i11 + 8;
        }
        if (i13 == 2) {
            return I(bArr, i11, bVar) + bVar.f44904a;
        }
        if (i13 != 3) {
            if (i13 == 5) {
                return i11 + 4;
            }
            throw InvalidProtocolBufferException.c();
        }
        int i14 = (i10 & (-8)) | 4;
        int i15 = 0;
        while (i11 < i12) {
            i11 = I(bArr, i11, bVar);
            i15 = bVar.f44904a;
            if (i15 == i14) {
                break;
            }
            i11 = N(i15, bArr, i11, i12, bVar);
        }
        if (i11 > i12 || i15 != i14) {
            throw InvalidProtocolBufferException.h();
        }
        return i11;
    }

    static int a(int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) {
        s sVar = (s) kVar;
        int iL = L(bArr, i11, bVar);
        sVar.C(bVar.f44905b != 0);
        while (iL < i12) {
            int I = I(bArr, iL, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            iL = L(bArr, I, bVar);
            sVar.C(bVar.f44905b != 0);
        }
        return iL;
    }

    static int b(byte[] bArr, int i10, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f44904a;
        if (i11 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i11 > bArr.length - I) {
            throw InvalidProtocolBufferException.l();
        }
        if (i11 == 0) {
            bVar.f44906c = w.f45174e;
            return I;
        }
        bVar.f44906c = w.x(bArr, I, i11);
        return I + i11;
    }

    static int c(int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) throws InvalidProtocolBufferException {
        int I = I(bArr, i11, bVar);
        int i13 = bVar.f44904a;
        if (i13 < 0) {
            throw InvalidProtocolBufferException.g();
        }
        if (i13 > bArr.length - I) {
            throw InvalidProtocolBufferException.l();
        }
        if (i13 == 0) {
            kVar.add(w.f45174e);
        } else {
            kVar.add(w.x(bArr, I, i13));
            I += i13;
        }
        while (I < i12) {
            int I2 = I(bArr, I, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            I = I(bArr, I2, bVar);
            int i14 = bVar.f44904a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.g();
            }
            if (i14 > bArr.length - I) {
                throw InvalidProtocolBufferException.l();
            }
            if (i14 == 0) {
                kVar.add(w.f45174e);
            } else {
                kVar.add(w.x(bArr, I, i14));
                I += i14;
            }
        }
        return I;
    }

    static double d(byte[] bArr, int i10) {
        return Double.longBitsToDouble(j(bArr, i10));
    }

    static int e(int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) {
        c0 c0Var = (c0) kVar;
        c0Var.L(d(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int I = I(bArr, i13, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            c0Var.L(Double.longBitsToDouble(j(bArr, I)));
            i13 = I + 8;
        }
        return i13;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static int f(int i10, byte[] bArr, int i11, int i12, i1.e<?, ?> eVar, i1.h<?, ?> hVar, m4<n4, n4> m4Var, b bVar) throws IOException {
        int i13;
        Object objValueOf;
        int i14;
        Object objU;
        c1<i1.g> c1Var = eVar.extensions;
        int i15 = i10 >>> 3;
        i1.g gVar = hVar.f44887d;
        if (gVar.f44882d && gVar.f44883e) {
            switch (a.f44903a[hVar.b().ordinal()]) {
                case 1:
                    c0 c0Var = new c0();
                    int iS = s(bArr, i11, c0Var, bVar);
                    c1Var.O(hVar.f44887d, c0Var);
                    return iS;
                case 2:
                    e1 e1Var = new e1();
                    int iV = v(bArr, i11, e1Var, bVar);
                    c1Var.O(hVar.f44887d, e1Var);
                    return iV;
                case 3:
                case 4:
                    z1 z1Var = new z1();
                    int iZ = z(bArr, i11, z1Var, bVar);
                    c1Var.O(hVar.f44887d, z1Var);
                    return iZ;
                case 5:
                case 6:
                    n1 n1Var = new n1();
                    int iY = y(bArr, i11, n1Var, bVar);
                    c1Var.O(hVar.f44887d, n1Var);
                    return iY;
                case 7:
                case 8:
                    z1 z1Var2 = new z1();
                    int iU = u(bArr, i11, z1Var2, bVar);
                    c1Var.O(hVar.f44887d, z1Var2);
                    return iU;
                case 9:
                case 10:
                    n1 n1Var2 = new n1();
                    int iT = t(bArr, i11, n1Var2, bVar);
                    c1Var.O(hVar.f44887d, n1Var2);
                    return iT;
                case 11:
                    s sVar = new s();
                    int iR = r(bArr, i11, sVar, bVar);
                    c1Var.O(hVar.f44887d, sVar);
                    return iR;
                case 12:
                    n1 n1Var3 = new n1();
                    int iW = w(bArr, i11, n1Var3, bVar);
                    c1Var.O(hVar.f44887d, n1Var3);
                    return iW;
                case 13:
                    z1 z1Var3 = new z1();
                    int iX = x(bArr, i11, z1Var3, bVar);
                    c1Var.O(hVar.f44887d, z1Var3);
                    return iX;
                case 14:
                    n1 n1Var4 = new n1();
                    int iY2 = y(bArr, i11, n1Var4, bVar);
                    n4 n4Var = eVar.unknownFields;
                    n4 n4Var2 = (n4) p3.B(i15, n1Var4, hVar.f44887d.f44879a, n4Var != n4.e() ? n4Var : null, m4Var);
                    if (n4Var2 != null) {
                        eVar.unknownFields = n4Var2;
                    }
                    c1Var.O(hVar.f44887d, n1Var4);
                    return iY2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + hVar.f44887d.f44881c);
            }
        }
        if (hVar.b() != u4.b.ENUM) {
            switch (a.f44903a[hVar.b().ordinal()]) {
                case 1:
                    i13 = i11;
                    objValueOf = Double.valueOf(d(bArr, i13));
                    i11 = i13 + 8;
                    objValueOf = objValueOf;
                    break;
                case 2:
                    i14 = i11;
                    objValueOf = Float.valueOf(l(bArr, i14));
                    i11 = i14 + 4;
                    objValueOf = objValueOf;
                    break;
                case 3:
                case 4:
                    i11 = L(bArr, i11, bVar);
                    objValueOf = Long.valueOf(bVar.f44905b);
                    break;
                case 5:
                case 6:
                    i11 = I(bArr, i11, bVar);
                    objValueOf = Integer.valueOf(bVar.f44904a);
                    break;
                case 7:
                case 8:
                    i13 = i11;
                    objValueOf = Long.valueOf(j(bArr, i13));
                    i11 = i13 + 8;
                    objValueOf = objValueOf;
                    break;
                case 9:
                case 10:
                    i14 = i11;
                    objValueOf = Integer.valueOf(h(bArr, i14));
                    i11 = i14 + 4;
                    objValueOf = objValueOf;
                    break;
                case 11:
                    i11 = L(bArr, i11, bVar);
                    objValueOf = Boolean.valueOf(bVar.f44905b != 0);
                    break;
                case 12:
                    i11 = I(bArr, i11, bVar);
                    objValueOf = Integer.valueOf(z.b(bVar.f44904a));
                    break;
                case 13:
                    i11 = L(bArr, i11, bVar);
                    objValueOf = Long.valueOf(z.c(bVar.f44905b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    i11 = b(bArr, i11, bVar);
                    objValueOf = bVar.f44906c;
                    break;
                case 16:
                    i11 = C(bArr, i11, bVar);
                    objValueOf = bVar.f44906c;
                    break;
                case 17:
                    i11 = n(g3.a().i(hVar.c().getClass()), bArr, i11, i12, (i15 << 3) | 4, bVar);
                    objValueOf = bVar.f44906c;
                    break;
                case 18:
                    i11 = p(g3.a().i(hVar.c().getClass()), bArr, i11, i12, bVar);
                    objValueOf = bVar.f44906c;
                    break;
            }
        } else {
            i11 = I(bArr, i11, bVar);
            if (hVar.f44887d.f44879a.a(bVar.f44904a) == null) {
                n4 n4VarP = eVar.unknownFields;
                if (n4VarP == n4.e()) {
                    n4VarP = n4.p();
                    eVar.unknownFields = n4VarP;
                }
                p3.Q(i15, bVar.f44904a, n4VarP, m4Var);
                return i11;
            }
            objValueOf = Integer.valueOf(bVar.f44904a);
        }
        if (hVar.f()) {
            c1Var.h(hVar.f44887d, objValueOf);
            return i11;
        }
        int i16 = a.f44903a[hVar.b().ordinal()];
        if ((i16 == 17 || i16 == 18) && (objU = c1Var.u(hVar.f44887d)) != null) {
            objValueOf = p1.v(objU, objValueOf);
        }
        c1Var.O(hVar.f44887d, objValueOf);
        return i11;
    }

    static int g(int i10, byte[] bArr, int i11, int i12, Object obj, i2 i2Var, m4<n4, n4> m4Var, b bVar) throws IOException {
        i1.h hVarC = bVar.f44907d.c(i2Var, i10 >>> 3);
        if (hVarC == null) {
            return G(i10, bArr, i11, i12, o2.u(obj), bVar);
        }
        i1.e eVar = (i1.e) obj;
        eVar.C2();
        return f(i10, bArr, i11, i12, eVar, hVarC, m4Var, bVar);
    }

    static int h(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
    }

    static int i(int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) {
        n1 n1Var = (n1) kVar;
        n1Var.d0(h(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int I = I(bArr, i13, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            n1Var.d0(h(bArr, I));
            i13 = I + 4;
        }
        return i13;
    }

    static long j(byte[] bArr, int i10) {
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    static int k(int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) {
        z1 z1Var = (z1) kVar;
        z1Var.H(j(bArr, i11));
        int i13 = i11 + 8;
        while (i13 < i12) {
            int I = I(bArr, i13, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            z1Var.H(j(bArr, I));
            i13 = I + 8;
        }
        return i13;
    }

    static float l(byte[] bArr, int i10) {
        return Float.intBitsToFloat(h(bArr, i10));
    }

    static int m(int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) {
        e1 e1Var = (e1) kVar;
        e1Var.P(l(bArr, i11));
        int i13 = i11 + 4;
        while (i13 < i12) {
            int I = I(bArr, i13, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            e1Var.P(Float.intBitsToFloat(h(bArr, I)));
            i13 = I + 4;
        }
        return i13;
    }

    static int n(n3 n3Var, byte[] bArr, int i10, int i11, int i12, b bVar) throws IOException {
        o2 o2Var = (o2) n3Var;
        Object objE = o2Var.e();
        int iC0 = o2Var.c0(objE, bArr, i10, i11, i12, bVar);
        o2Var.c(objE);
        bVar.f44906c = objE;
        return iC0;
    }

    static int o(n3 n3Var, int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) throws IOException {
        int i13 = (i10 & (-8)) | 4;
        int iN = n(n3Var, bArr, i11, i12, i13, bVar);
        kVar.add(bVar.f44906c);
        while (iN < i12) {
            int I = I(bArr, iN, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            iN = n(n3Var, bArr, I, i12, i13, bVar);
            kVar.add(bVar.f44906c);
        }
        return iN;
    }

    static int p(n3 n3Var, byte[] bArr, int i10, int i11, b bVar) throws IOException {
        int iH = i10 + 1;
        int i12 = bArr[i10];
        if (i12 < 0) {
            iH = H(i12, bArr, iH, bVar);
            i12 = bVar.f44904a;
        }
        int i13 = iH;
        if (i12 < 0 || i12 > i11 - i13) {
            throw InvalidProtocolBufferException.l();
        }
        Object objE = n3Var.e();
        int i14 = i13 + i12;
        n3Var.h(objE, bArr, i13, i14, bVar);
        n3Var.c(objE);
        bVar.f44906c = objE;
        return i14;
    }

    static int q(n3<?> n3Var, int i10, byte[] bArr, int i11, int i12, p1.k<?> kVar, b bVar) throws IOException {
        int iP = p(n3Var, bArr, i11, i12, bVar);
        kVar.add(bVar.f44906c);
        while (iP < i12) {
            int I = I(bArr, iP, bVar);
            if (i10 != bVar.f44904a) {
                break;
            }
            iP = p(n3Var, bArr, I, i12, bVar);
            kVar.add(bVar.f44906c);
        }
        return iP;
    }

    static int r(byte[] bArr, int i10, p1.k<?> kVar, b bVar) throws IOException {
        s sVar = (s) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f44904a + I;
        while (I < i11) {
            I = L(bArr, I, bVar);
            sVar.C(bVar.f44905b != 0);
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.l();
    }

    static int s(byte[] bArr, int i10, p1.k<?> kVar, b bVar) throws IOException {
        c0 c0Var = (c0) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f44904a + I;
        while (I < i11) {
            c0Var.L(Double.longBitsToDouble(j(bArr, I)));
            I += 8;
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.l();
    }

    static int t(byte[] bArr, int i10, p1.k<?> kVar, b bVar) throws IOException {
        n1 n1Var = (n1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f44904a + I;
        while (I < i11) {
            n1Var.d0(h(bArr, I));
            I += 4;
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.l();
    }

    static int u(byte[] bArr, int i10, p1.k<?> kVar, b bVar) throws IOException {
        z1 z1Var = (z1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f44904a + I;
        while (I < i11) {
            z1Var.H(j(bArr, I));
            I += 8;
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.l();
    }

    static int v(byte[] bArr, int i10, p1.k<?> kVar, b bVar) throws IOException {
        e1 e1Var = (e1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f44904a + I;
        while (I < i11) {
            e1Var.P(Float.intBitsToFloat(h(bArr, I)));
            I += 4;
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.l();
    }

    static int w(byte[] bArr, int i10, p1.k<?> kVar, b bVar) throws IOException {
        n1 n1Var = (n1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f44904a + I;
        while (I < i11) {
            I = I(bArr, I, bVar);
            n1Var.d0(z.b(bVar.f44904a));
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.l();
    }

    static int x(byte[] bArr, int i10, p1.k<?> kVar, b bVar) throws IOException {
        z1 z1Var = (z1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f44904a + I;
        while (I < i11) {
            I = L(bArr, I, bVar);
            z1Var.H(z.c(bVar.f44905b));
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.l();
    }

    static int y(byte[] bArr, int i10, p1.k<?> kVar, b bVar) throws IOException {
        n1 n1Var = (n1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f44904a + I;
        while (I < i11) {
            I = I(bArr, I, bVar);
            n1Var.d0(bVar.f44904a);
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.l();
    }

    static int z(byte[] bArr, int i10, p1.k<?> kVar, b bVar) throws IOException {
        z1 z1Var = (z1) kVar;
        int I = I(bArr, i10, bVar);
        int i11 = bVar.f44904a + I;
        while (I < i11) {
            I = L(bArr, I, bVar);
            z1Var.H(bVar.f44905b);
        }
        if (I == i11) {
            return I;
        }
        throw InvalidProtocolBufferException.l();
    }

    /* JADX INFO: compiled from: ArrayDecoders.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f44905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f44906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final s0 f44907d;

        b() {
            this.f44907d = s0.d();
        }

        b(s0 s0Var) {
            s0Var.getClass();
            this.f44907d = s0Var;
        }
    }
}