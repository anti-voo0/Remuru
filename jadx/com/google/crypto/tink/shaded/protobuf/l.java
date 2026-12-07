package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.r1;
import com.google.crypto.tink.shaded.protobuf.w4;
import java.io.IOException;

/* JADX INFO: compiled from: ArrayDecoders.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f86884a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile int f86885b = 100;

    /* JADX INFO: compiled from: ArrayDecoders.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86886a;

        static {
            int[] iArr = new int[w4.b.values().length];
            f86886a = iArr;
            try {
                iArr[w4.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86886a[w4.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86886a[w4.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86886a[w4.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86886a[w4.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86886a[w4.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f86886a[w4.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f86886a[w4.b.SFIXED64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f86886a[w4.b.FIXED32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f86886a[w4.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f86886a[w4.b.BOOL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f86886a[w4.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f86886a[w4.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f86886a[w4.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f86886a[w4.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f86886a[w4.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f86886a[w4.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f86886a[w4.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    private l() {
    }

    static int A(byte[] data, int position, r1.l<?> list, b registers) throws IOException {
        f2 f2Var = (f2) list;
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a + iJ;
        while (iJ < i10) {
            iJ = M(data, iJ, registers);
            f2Var.H(registers.f86888b);
        }
        if (iJ == i10) {
            return iJ;
        }
        throw InvalidProtocolBufferException.n();
    }

    static int B(int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) {
        q1 q1Var = (q1) list;
        int iJ = J(data, position, registers);
        q1Var.d0(z.c(registers.f86887a));
        while (iJ < limit) {
            int iJ2 = J(data, iJ, registers);
            if (tag != registers.f86887a) {
                break;
            }
            iJ = J(data, iJ2, registers);
            q1Var.d0(z.c(registers.f86887a));
        }
        return iJ;
    }

    static int C(int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) {
        f2 f2Var = (f2) list;
        int iM = M(data, position, registers);
        f2Var.H(z.d(registers.f86888b));
        while (iM < limit) {
            int iJ = J(data, iM, registers);
            if (tag != registers.f86887a) {
                break;
            }
            iM = M(data, iJ, registers);
            f2Var.H(z.d(registers.f86888b));
        }
        return iM;
    }

    static int D(byte[] data, int position, b registers) throws InvalidProtocolBufferException {
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.h();
        }
        if (i10 == 0) {
            registers.f86889c = "";
            return iJ;
        }
        registers.f86889c = new String(data, iJ, i10, r1.f86999b);
        return iJ + i10;
    }

    static int E(int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) throws InvalidProtocolBufferException {
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.h();
        }
        if (i10 == 0) {
            list.add("");
        } else {
            list.add(new String(data, iJ, i10, r1.f86999b));
            iJ += i10;
        }
        while (iJ < limit) {
            int iJ2 = J(data, iJ, registers);
            if (tag != registers.f86887a) {
                break;
            }
            iJ = J(data, iJ2, registers);
            int i11 = registers.f86887a;
            if (i11 < 0) {
                throw InvalidProtocolBufferException.h();
            }
            if (i11 == 0) {
                list.add("");
            } else {
                list.add(new String(data, iJ, i11, r1.f86999b));
                iJ += i11;
            }
        }
        return iJ;
    }

    static int F(int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) throws InvalidProtocolBufferException {
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.h();
        }
        if (i10 == 0) {
            list.add("");
        } else {
            int i11 = iJ + i10;
            if (!t4.u(data, iJ, i11)) {
                throw InvalidProtocolBufferException.e();
            }
            list.add(new String(data, iJ, i10, r1.f86999b));
            iJ = i11;
        }
        while (iJ < limit) {
            int iJ2 = J(data, iJ, registers);
            if (tag != registers.f86887a) {
                break;
            }
            iJ = J(data, iJ2, registers);
            int i12 = registers.f86887a;
            if (i12 < 0) {
                throw InvalidProtocolBufferException.h();
            }
            if (i12 == 0) {
                list.add("");
            } else {
                int i13 = iJ + i12;
                if (!t4.u(data, iJ, i13)) {
                    throw InvalidProtocolBufferException.e();
                }
                list.add(new String(data, iJ, i12, r1.f86999b));
                iJ = i13;
            }
        }
        return iJ;
    }

    static int G(byte[] data, int position, b registers) throws InvalidProtocolBufferException {
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.h();
        }
        if (i10 == 0) {
            registers.f86889c = "";
            return iJ;
        }
        registers.f86889c = t4.h(data, iJ, i10);
        return iJ + i10;
    }

    static int H(int tag, byte[] data, int position, int limit, o4 unknownFields, b registers) throws InvalidProtocolBufferException {
        if ((tag >>> 3) == 0) {
            throw InvalidProtocolBufferException.d();
        }
        int i10 = tag & 7;
        if (i10 == 0) {
            int iM = M(data, position, registers);
            unknownFields.r(tag, Long.valueOf(registers.f86888b));
            return iM;
        }
        if (i10 == 1) {
            unknownFields.r(tag, Long.valueOf(k(data, position)));
            return position + 8;
        }
        if (i10 == 2) {
            int iJ = J(data, position, registers);
            int i11 = registers.f86887a;
            if (i11 < 0) {
                throw InvalidProtocolBufferException.h();
            }
            if (i11 > data.length - iJ) {
                throw InvalidProtocolBufferException.n();
            }
            if (i11 == 0) {
                unknownFields.r(tag, u.f87125f);
            } else {
                unknownFields.r(tag, u.x(data, iJ, i11));
            }
            return iJ + i11;
        }
        if (i10 != 3) {
            if (i10 != 5) {
                throw InvalidProtocolBufferException.d();
            }
            unknownFields.r(tag, Integer.valueOf(i(data, position)));
            return position + 4;
        }
        o4 o4VarO = o4.o();
        int i12 = (tag & (-8)) | 4;
        int i13 = registers.f86891e + 1;
        registers.f86891e = i13;
        a(i13);
        int i14 = 0;
        while (true) {
            if (position >= limit) {
                break;
            }
            int iJ2 = J(data, position, registers);
            i14 = registers.f86887a;
            if (i14 == i12) {
                position = iJ2;
                break;
            }
            position = H(i14, data, iJ2, limit, o4VarO, registers);
        }
        registers.f86891e--;
        if (position > limit || i14 != i12) {
            throw InvalidProtocolBufferException.i();
        }
        unknownFields.r(tag, o4VarO);
        return position;
    }

    static int I(int firstByte, byte[] data, int position, b registers) {
        int i10 = firstByte & 127;
        int i11 = position + 1;
        byte b10 = data[position];
        if (b10 >= 0) {
            registers.f86887a = i10 | (b10 << 7);
            return i11;
        }
        int i12 = i10 | ((b10 & 127) << 7);
        int i13 = position + 2;
        byte b11 = data[i11];
        if (b11 >= 0) {
            registers.f86887a = i12 | (b11 << com.google.common.base.c.f81825p);
            return i13;
        }
        int i14 = i12 | ((b11 & 127) << 14);
        int i15 = position + 3;
        byte b12 = data[i13];
        if (b12 >= 0) {
            registers.f86887a = i14 | (b12 << com.google.common.base.c.f81834y);
            return i15;
        }
        int i16 = i14 | ((b12 & 127) << 21);
        int i17 = position + 4;
        byte b13 = data[i15];
        if (b13 >= 0) {
            registers.f86887a = i16 | (b13 << com.google.common.base.c.F);
            return i17;
        }
        int i18 = i16 | ((b13 & 127) << 28);
        while (true) {
            int i19 = i17 + 1;
            if (data[i17] >= 0) {
                registers.f86887a = i18;
                return i19;
            }
            i17 = i19;
        }
    }

    static int J(byte[] data, int position, b registers) {
        int i10 = position + 1;
        byte b10 = data[position];
        if (b10 < 0) {
            return I(b10, data, i10, registers);
        }
        registers.f86887a = b10;
        return i10;
    }

    static int K(int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) {
        q1 q1Var = (q1) list;
        int iJ = J(data, position, registers);
        q1Var.d0(registers.f86887a);
        while (iJ < limit) {
            int iJ2 = J(data, iJ, registers);
            if (tag != registers.f86887a) {
                break;
            }
            iJ = J(data, iJ2, registers);
            q1Var.d0(registers.f86887a);
        }
        return iJ;
    }

    static int L(long firstByte, byte[] data, int position, b registers) {
        int i10 = position + 1;
        byte b10 = data[position];
        long j10 = (firstByte & 127) | (((long) (b10 & 127)) << 7);
        int i11 = 7;
        while (b10 < 0) {
            int i12 = i10 + 1;
            byte b11 = data[i10];
            i11 += 7;
            j10 |= ((long) (b11 & 127)) << i11;
            i10 = i12;
            b10 = b11;
        }
        registers.f86888b = j10;
        return i10;
    }

    static int M(byte[] data, int position, b registers) {
        int i10 = position + 1;
        long j10 = data[position];
        if (j10 < 0) {
            return L(j10, data, i10, registers);
        }
        registers.f86888b = j10;
        return i10;
    }

    static int N(int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) {
        f2 f2Var = (f2) list;
        int iM = M(data, position, registers);
        f2Var.H(registers.f86888b);
        while (iM < limit) {
            int iJ = J(data, iM, registers);
            if (tag != registers.f86887a) {
                break;
            }
            iM = M(data, iJ, registers);
            f2Var.H(registers.f86888b);
        }
        return iM;
    }

    static int O(Object msg, o3 schema, byte[] data, int position, int limit, int endGroup, b registers) throws IOException {
        int i10 = registers.f86891e + 1;
        registers.f86891e = i10;
        a(i10);
        int iD0 = ((r2) schema).d0(msg, data, position, limit, endGroup, registers);
        registers.f86891e--;
        registers.f86889c = msg;
        return iD0;
    }

    static int P(Object msg, o3 schema, byte[] data, int position, int limit, b registers) throws IOException {
        int I = position + 1;
        int i10 = data[position];
        if (i10 < 0) {
            I = I(i10, data, I, registers);
            i10 = registers.f86887a;
        }
        int i11 = I;
        if (i10 < 0 || i10 > limit - i11) {
            throw InvalidProtocolBufferException.n();
        }
        int i12 = registers.f86891e + 1;
        registers.f86891e = i12;
        a(i12);
        int i13 = i11 + i10;
        schema.f(msg, data, i11, i13, registers);
        registers.f86891e--;
        registers.f86889c = msg;
        return i13;
    }

    public static void Q(int limit) {
        f86885b = limit;
    }

    static int R(int tag, byte[] data, int position, int limit, b registers) throws InvalidProtocolBufferException {
        if ((tag >>> 3) == 0) {
            throw InvalidProtocolBufferException.d();
        }
        int i10 = tag & 7;
        if (i10 == 0) {
            return M(data, position, registers);
        }
        if (i10 == 1) {
            return position + 8;
        }
        if (i10 == 2) {
            return J(data, position, registers) + registers.f86887a;
        }
        if (i10 != 3) {
            if (i10 == 5) {
                return position + 4;
            }
            throw InvalidProtocolBufferException.d();
        }
        int i11 = (tag & (-8)) | 4;
        int i12 = 0;
        while (position < limit) {
            position = J(data, position, registers);
            i12 = registers.f86887a;
            if (i12 == i11) {
                break;
            }
            position = R(i12, data, position, limit, registers);
        }
        if (position > limit || i12 != i11) {
            throw InvalidProtocolBufferException.i();
        }
        return position;
    }

    private static void a(int depth) throws InvalidProtocolBufferException {
        if (depth >= f86885b) {
            throw InvalidProtocolBufferException.j();
        }
    }

    static int b(int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) {
        q qVar = (q) list;
        int iM = M(data, position, registers);
        qVar.C(registers.f86888b != 0);
        while (iM < limit) {
            int iJ = J(data, iM, registers);
            if (tag != registers.f86887a) {
                break;
            }
            iM = M(data, iJ, registers);
            qVar.C(registers.f86888b != 0);
        }
        return iM;
    }

    static int c(byte[] data, int position, b registers) throws InvalidProtocolBufferException {
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.h();
        }
        if (i10 > data.length - iJ) {
            throw InvalidProtocolBufferException.n();
        }
        if (i10 == 0) {
            registers.f86889c = u.f87125f;
            return iJ;
        }
        registers.f86889c = u.x(data, iJ, i10);
        return iJ + i10;
    }

    static int d(int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) throws InvalidProtocolBufferException {
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.h();
        }
        if (i10 > data.length - iJ) {
            throw InvalidProtocolBufferException.n();
        }
        if (i10 == 0) {
            list.add(u.f87125f);
        } else {
            list.add(u.x(data, iJ, i10));
            iJ += i10;
        }
        while (iJ < limit) {
            int iJ2 = J(data, iJ, registers);
            if (tag != registers.f86887a) {
                break;
            }
            iJ = J(data, iJ2, registers);
            int i11 = registers.f86887a;
            if (i11 < 0) {
                throw InvalidProtocolBufferException.h();
            }
            if (i11 > data.length - iJ) {
                throw InvalidProtocolBufferException.n();
            }
            if (i11 == 0) {
                list.add(u.f87125f);
            } else {
                list.add(u.x(data, iJ, i11));
                iJ += i11;
            }
        }
        return iJ;
    }

    static double e(byte[] data, int position) {
        return Double.longBitsToDouble(k(data, position));
    }

    static int f(int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) {
        e0 e0Var = (e0) list;
        e0Var.L(e(data, position));
        int i10 = position + 8;
        while (i10 < limit) {
            int iJ = J(data, i10, registers);
            if (tag != registers.f86887a) {
                break;
            }
            e0Var.L(Double.longBitsToDouble(k(data, iJ)));
            i10 = iJ + 8;
        }
        return i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static int g(int tag, byte[] data, int position, int limit, k1.e<?, ?> message, k1.h<?, ?> extension, n4<o4, o4> unknownFieldSchema, b registers) throws IOException {
        int i10;
        int i11;
        e1<k1.g> e1Var = message.extensions;
        int i12 = tag >>> 3;
        k1.g gVar = extension.f86879d;
        if (gVar.f86874d && gVar.f86875e) {
            switch (a.f86886a[extension.b().ordinal()]) {
                case 1:
                    e0 e0Var = new e0();
                    int iT = t(data, position, e0Var, registers);
                    e1Var.P(extension.f86879d, e0Var);
                    return iT;
                case 2:
                    g1 g1Var = new g1();
                    int iW = w(data, position, g1Var, registers);
                    e1Var.P(extension.f86879d, g1Var);
                    return iW;
                case 3:
                case 4:
                    f2 f2Var = new f2();
                    int iA = A(data, position, f2Var, registers);
                    e1Var.P(extension.f86879d, f2Var);
                    return iA;
                case 5:
                case 6:
                    q1 q1Var = new q1();
                    int iZ = z(data, position, q1Var, registers);
                    e1Var.P(extension.f86879d, q1Var);
                    return iZ;
                case 7:
                case 8:
                    f2 f2Var2 = new f2();
                    int iV = v(data, position, f2Var2, registers);
                    e1Var.P(extension.f86879d, f2Var2);
                    return iV;
                case 9:
                case 10:
                    q1 q1Var2 = new q1();
                    int iU = u(data, position, q1Var2, registers);
                    e1Var.P(extension.f86879d, q1Var2);
                    return iU;
                case 11:
                    q qVar = new q();
                    int iS = s(data, position, qVar, registers);
                    e1Var.P(extension.f86879d, qVar);
                    return iS;
                case 12:
                    q1 q1Var3 = new q1();
                    int iX = x(data, position, q1Var3, registers);
                    e1Var.P(extension.f86879d, q1Var3);
                    return iX;
                case 13:
                    f2 f2Var3 = new f2();
                    int iY = y(data, position, f2Var3, registers);
                    e1Var.P(extension.f86879d, f2Var3);
                    return iY;
                case 14:
                    q1 q1Var4 = new q1();
                    int iZ2 = z(data, position, q1Var4, registers);
                    q3.B(message, i12, q1Var4, extension.f86879d.f86871a, null, unknownFieldSchema);
                    e1Var.P(extension.f86879d, q1Var4);
                    return iZ2;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + extension.f86879d.f86873c);
            }
        }
        Object objValueOf = null;
        if (extension.b() == w4.b.ENUM) {
            position = J(data, position, registers);
            if (extension.f86879d.f86871a.a(registers.f86887a) == null) {
                q3.O(message, i12, registers.f86887a, null, unknownFieldSchema);
                return position;
            }
            objValueOf = Integer.valueOf(registers.f86887a);
        } else {
            switch (a.f86886a[extension.b().ordinal()]) {
                case 1:
                    i10 = position;
                    objValueOf = Double.valueOf(e(data, i10));
                    position = i10 + 8;
                    break;
                case 2:
                    i11 = position;
                    objValueOf = Float.valueOf(m(data, i11));
                    position = i11 + 4;
                    break;
                case 3:
                case 4:
                    position = M(data, position, registers);
                    objValueOf = Long.valueOf(registers.f86888b);
                    break;
                case 5:
                case 6:
                    position = J(data, position, registers);
                    objValueOf = Integer.valueOf(registers.f86887a);
                    break;
                case 7:
                case 8:
                    i10 = position;
                    objValueOf = Long.valueOf(k(data, i10));
                    position = i10 + 8;
                    break;
                case 9:
                case 10:
                    i11 = position;
                    objValueOf = Integer.valueOf(i(data, i11));
                    position = i11 + 4;
                    break;
                case 11:
                    position = M(data, position, registers);
                    objValueOf = Boolean.valueOf(registers.f86888b != 0);
                    break;
                case 12:
                    position = J(data, position, registers);
                    objValueOf = Integer.valueOf(z.c(registers.f86887a));
                    break;
                case 13:
                    position = M(data, position, registers);
                    objValueOf = Long.valueOf(z.d(registers.f86888b));
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    position = c(data, position, registers);
                    objValueOf = registers.f86889c;
                    break;
                case 16:
                    position = D(data, position, registers);
                    objValueOf = registers.f86889c;
                    break;
                case 17:
                    int i13 = (i12 << 3) | 4;
                    o3 o3VarI = i3.a().i(extension.c().getClass());
                    if (extension.f()) {
                        int iO = o(o3VarI, data, position, limit, i13, registers);
                        e1Var.h(extension.f86879d, registers.f86889c);
                        return iO;
                    }
                    Object objU = e1Var.u(extension.f86879d);
                    if (objU == null) {
                        objU = o3VarI.e();
                        e1Var.P(extension.f86879d, objU);
                    }
                    return O(objU, o3VarI, data, position, limit, i13, registers);
                case 18:
                    o3 o3VarI2 = i3.a().i(extension.c().getClass());
                    if (extension.f()) {
                        int iQ = q(o3VarI2, data, position, limit, registers);
                        e1Var.h(extension.f86879d, registers.f86889c);
                        return iQ;
                    }
                    Object objU2 = e1Var.u(extension.f86879d);
                    if (objU2 == null) {
                        objU2 = o3VarI2.e();
                        e1Var.P(extension.f86879d, objU2);
                    }
                    return P(objU2, o3VarI2, data, position, limit, registers);
            }
        }
        if (extension.f()) {
            e1Var.h(extension.f86879d, objValueOf);
            return position;
        }
        e1Var.P(extension.f86879d, objValueOf);
        return position;
    }

    static int h(int tag, byte[] data, int position, int limit, Object message, o2 defaultInstance, n4<o4, o4> unknownFieldSchema, b registers) throws IOException {
        k1.h hVarC = registers.f86890d.c(defaultInstance, tag >>> 3);
        if (hVarC == null) {
            return H(tag, data, position, limit, r2.v(message), registers);
        }
        k1.e eVar = (k1.e) message;
        eVar.Q9();
        return g(tag, data, position, limit, eVar, hVarC, unknownFieldSchema, registers);
    }

    static int i(byte[] data, int position) {
        return ((data[position + 3] & 255) << 24) | (data[position] & 255) | ((data[position + 1] & 255) << 8) | ((data[position + 2] & 255) << 16);
    }

    static int j(int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) {
        q1 q1Var = (q1) list;
        q1Var.d0(i(data, position));
        int i10 = position + 4;
        while (i10 < limit) {
            int iJ = J(data, i10, registers);
            if (tag != registers.f86887a) {
                break;
            }
            q1Var.d0(i(data, iJ));
            i10 = iJ + 4;
        }
        return i10;
    }

    static long k(byte[] data, int position) {
        return ((((long) data[position + 7]) & 255) << 56) | (((long) data[position]) & 255) | ((((long) data[position + 1]) & 255) << 8) | ((((long) data[position + 2]) & 255) << 16) | ((((long) data[position + 3]) & 255) << 24) | ((((long) data[position + 4]) & 255) << 32) | ((((long) data[position + 5]) & 255) << 40) | ((((long) data[position + 6]) & 255) << 48);
    }

    static int l(int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) {
        f2 f2Var = (f2) list;
        f2Var.H(k(data, position));
        int i10 = position + 8;
        while (i10 < limit) {
            int iJ = J(data, i10, registers);
            if (tag != registers.f86887a) {
                break;
            }
            f2Var.H(k(data, iJ));
            i10 = iJ + 8;
        }
        return i10;
    }

    static float m(byte[] data, int position) {
        return Float.intBitsToFloat(i(data, position));
    }

    static int n(int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) {
        g1 g1Var = (g1) list;
        g1Var.P(m(data, position));
        int i10 = position + 4;
        while (i10 < limit) {
            int iJ = J(data, i10, registers);
            if (tag != registers.f86887a) {
                break;
            }
            g1Var.P(Float.intBitsToFloat(i(data, iJ)));
            i10 = iJ + 4;
        }
        return i10;
    }

    static int o(o3 schema, byte[] data, int position, int limit, int endGroup, b registers) throws IOException {
        Object objE = schema.e();
        int iO = O(objE, schema, data, position, limit, endGroup, registers);
        schema.c(objE);
        registers.f86889c = objE;
        return iO;
    }

    static int p(o3 schema, int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) throws IOException {
        int i10 = (tag & (-8)) | 4;
        int iO = o(schema, data, position, limit, i10, registers);
        list.add(registers.f86889c);
        while (iO < limit) {
            int iJ = J(data, iO, registers);
            if (tag != registers.f86887a) {
                break;
            }
            iO = o(schema, data, iJ, limit, i10, registers);
            list.add(registers.f86889c);
        }
        return iO;
    }

    static int q(o3 schema, byte[] data, int position, int limit, b registers) throws IOException {
        Object objE = schema.e();
        int iP = P(objE, schema, data, position, limit, registers);
        schema.c(objE);
        registers.f86889c = objE;
        return iP;
    }

    static int r(o3<?> schema, int tag, byte[] data, int position, int limit, r1.l<?> list, b registers) throws IOException {
        int iQ = q(schema, data, position, limit, registers);
        list.add(registers.f86889c);
        while (iQ < limit) {
            int iJ = J(data, iQ, registers);
            if (tag != registers.f86887a) {
                break;
            }
            iQ = q(schema, data, iJ, limit, registers);
            list.add(registers.f86889c);
        }
        return iQ;
    }

    static int s(byte[] data, int position, r1.l<?> list, b registers) throws IOException {
        q qVar = (q) list;
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a + iJ;
        while (iJ < i10) {
            iJ = M(data, iJ, registers);
            qVar.C(registers.f86888b != 0);
        }
        if (iJ == i10) {
            return iJ;
        }
        throw InvalidProtocolBufferException.n();
    }

    static int t(byte[] data, int position, r1.l<?> list, b registers) throws IOException {
        e0 e0Var = (e0) list;
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a + iJ;
        while (iJ < i10) {
            e0Var.L(Double.longBitsToDouble(k(data, iJ)));
            iJ += 8;
        }
        if (iJ == i10) {
            return iJ;
        }
        throw InvalidProtocolBufferException.n();
    }

    static int u(byte[] data, int position, r1.l<?> list, b registers) throws IOException {
        q1 q1Var = (q1) list;
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a + iJ;
        while (iJ < i10) {
            q1Var.d0(i(data, iJ));
            iJ += 4;
        }
        if (iJ == i10) {
            return iJ;
        }
        throw InvalidProtocolBufferException.n();
    }

    static int v(byte[] data, int position, r1.l<?> list, b registers) throws IOException {
        f2 f2Var = (f2) list;
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a + iJ;
        while (iJ < i10) {
            f2Var.H(k(data, iJ));
            iJ += 8;
        }
        if (iJ == i10) {
            return iJ;
        }
        throw InvalidProtocolBufferException.n();
    }

    static int w(byte[] data, int position, r1.l<?> list, b registers) throws IOException {
        g1 g1Var = (g1) list;
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a + iJ;
        while (iJ < i10) {
            g1Var.P(Float.intBitsToFloat(i(data, iJ)));
            iJ += 4;
        }
        if (iJ == i10) {
            return iJ;
        }
        throw InvalidProtocolBufferException.n();
    }

    static int x(byte[] data, int position, r1.l<?> list, b registers) throws IOException {
        q1 q1Var = (q1) list;
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a + iJ;
        while (iJ < i10) {
            iJ = J(data, iJ, registers);
            q1Var.d0(z.c(registers.f86887a));
        }
        if (iJ == i10) {
            return iJ;
        }
        throw InvalidProtocolBufferException.n();
    }

    static int y(byte[] data, int position, r1.l<?> list, b registers) throws IOException {
        f2 f2Var = (f2) list;
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a + iJ;
        while (iJ < i10) {
            iJ = M(data, iJ, registers);
            f2Var.H(z.d(registers.f86888b));
        }
        if (iJ == i10) {
            return iJ;
        }
        throw InvalidProtocolBufferException.n();
    }

    static int z(byte[] data, int position, r1.l<?> list, b registers) throws IOException {
        q1 q1Var = (q1) list;
        int iJ = J(data, position, registers);
        int i10 = registers.f86887a + iJ;
        while (iJ < i10) {
            iJ = J(data, iJ, registers);
            q1Var.d0(registers.f86887a);
        }
        if (iJ == i10) {
            return iJ;
        }
        throw InvalidProtocolBufferException.n();
    }

    /* JADX INFO: compiled from: ArrayDecoders.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f86887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f86888b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f86889c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final u0 f86890d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f86891e;

        b() {
            this.f86890d = u0.d();
        }

        b(u0 extensionRegistry) {
            extensionRegistry.getClass();
            this.f86890d = extensionRegistry;
        }
    }
}