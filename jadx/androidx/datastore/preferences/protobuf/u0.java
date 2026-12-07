package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i1;
import androidx.datastore.preferences.protobuf.m;
import androidx.datastore.preferences.protobuf.u4;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionSchemaLite.java */
/* JADX INFO: loaded from: classes2.dex */
final class u0 extends t0<i1.g> {

    /* JADX INFO: compiled from: ExtensionSchemaLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45140a;

        static {
            int[] iArr = new int[u4.b.values().length];
            f45140a = iArr;
            try {
                iArr[u4.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45140a[u4.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45140a[u4.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45140a[u4.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45140a[u4.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45140a[u4.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45140a[u4.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f45140a[u4.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f45140a[u4.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f45140a[u4.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f45140a[u4.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f45140a[u4.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f45140a[u4.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f45140a[u4.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f45140a[u4.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f45140a[u4.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f45140a[u4.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f45140a[u4.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    u0() {
    }

    @Override // androidx.datastore.preferences.protobuf.t0
    int a(Map.Entry<?, ?> entry) {
        return ((i1.g) entry.getKey()).f44880b;
    }

    @Override // androidx.datastore.preferences.protobuf.t0
    Object b(s0 s0Var, i2 i2Var, int i10) {
        return s0Var.c(i2Var, i10);
    }

    @Override // androidx.datastore.preferences.protobuf.t0
    c1<i1.g> c(Object obj) {
        return ((i1.e) obj).extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.t0
    c1<i1.g> d(Object obj) {
        return ((i1.e) obj).C2();
    }

    @Override // androidx.datastore.preferences.protobuf.t0
    boolean e(i2 i2Var) {
        return i2Var instanceof i1.e;
    }

    @Override // androidx.datastore.preferences.protobuf.t0
    void f(Object obj) {
        ((i1.e) obj).extensions.I();
    }

    @Override // androidx.datastore.preferences.protobuf.t0
    <UT, UB> UB g(l3 l3Var, Object obj, s0 s0Var, c1<i1.g> c1Var, UB ub2, m4<UT, UB> m4Var) throws IOException {
        Object objValueOf;
        Object objU;
        ArrayList arrayList;
        i1.h hVar = (i1.h) obj;
        int iD = hVar.d();
        i1.g gVar = hVar.f44887d;
        if (gVar.f44882d && gVar.f44883e) {
            switch (a.f45140a[hVar.b().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    l3Var.s(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    l3Var.o(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    l3Var.y(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    l3Var.x(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    l3Var.k(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    l3Var.C(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    l3Var.l(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    l3Var.f(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    l3Var.D(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    l3Var.v(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    l3Var.j(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    l3Var.h(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    l3Var.a(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    l3Var.z(arrayList);
                    ub2 = (UB) p3.B(iD, arrayList, hVar.f44887d.f44879a, ub2, m4Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + hVar.f44887d.f44881c);
            }
            c1Var.O(hVar.f44887d, arrayList);
            return ub2;
        }
        if (hVar.b() != u4.b.ENUM) {
            switch (a.f45140a[hVar.b().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(l3Var.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(l3Var.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(l3Var.t());
                    break;
                case 4:
                    objValueOf = Long.valueOf(l3Var.i());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(l3Var.B());
                    break;
                case 6:
                    objValueOf = Long.valueOf(l3Var.u());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(l3Var.E());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(l3Var.w());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(l3Var.c());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(l3Var.H());
                    break;
                case 11:
                    objValueOf = Long.valueOf(l3Var.b());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(l3Var.e());
                    break;
                case 13:
                    objValueOf = Long.valueOf(l3Var.F());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = l3Var.g();
                    break;
                case 16:
                    objValueOf = l3Var.G();
                    break;
                case 17:
                    objValueOf = l3Var.O(hVar.c().getClass(), s0Var);
                    break;
                case 18:
                    objValueOf = l3Var.K(hVar.c().getClass(), s0Var);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int iB = l3Var.B();
            if (hVar.f44887d.f44879a.a(iB) == null) {
                return (UB) p3.Q(iD, iB, ub2, m4Var);
            }
            objValueOf = Integer.valueOf(iB);
        }
        if (hVar.f()) {
            c1Var.h(hVar.f44887d, objValueOf);
            return ub2;
        }
        int i10 = a.f45140a[hVar.b().ordinal()];
        if ((i10 == 17 || i10 == 18) && (objU = c1Var.u(hVar.f44887d)) != null) {
            objValueOf = p1.v(objU, objValueOf);
        }
        c1Var.O(hVar.f44887d, objValueOf);
        return ub2;
    }

    @Override // androidx.datastore.preferences.protobuf.t0
    void h(l3 l3Var, Object obj, s0 s0Var, c1<i1.g> c1Var) throws IOException {
        i1.h hVar = (i1.h) obj;
        c1Var.O(hVar.f44887d, l3Var.K(hVar.c().getClass(), s0Var));
    }

    @Override // androidx.datastore.preferences.protobuf.t0
    void i(w wVar, Object obj, s0 s0Var, c1<i1.g> c1Var) throws IOException {
        i1.h hVar = (i1.h) obj;
        i2 i2VarJ1 = hVar.c().N1().J1();
        m mVarT = m.T(ByteBuffer.wrap(wVar.p0()), true);
        g3.a().f(i2VarJ1, mVarT, s0Var);
        c1Var.O(hVar.f44887d, i2VarJ1);
        if (((m.b) mVarT).m() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.b();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t0
    void j(w4 w4Var, Map.Entry<?, ?> entry) throws IOException {
        i1.g gVar = (i1.g) entry.getKey();
        if (!gVar.f44882d) {
            switch (a.f45140a[gVar.f44881c.ordinal()]) {
                case 1:
                    w4Var.B(gVar.f44880b, ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    w4Var.J(gVar.f44880b, ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    w4Var.F(gVar.f44880b, ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    w4Var.f(gVar.f44880b, ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    w4Var.h(gVar.f44880b, ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    w4Var.n(gVar.f44880b, ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    w4Var.c(gVar.f44880b, ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    w4Var.p(gVar.f44880b, ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    w4Var.l(gVar.f44880b, ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    w4Var.q(gVar.f44880b, ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    w4Var.y(gVar.f44880b, ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    w4Var.M(gVar.f44880b, ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    w4Var.k(gVar.f44880b, ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    w4Var.h(gVar.f44880b, ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    w4Var.N(gVar.f44880b, (w) entry.getValue());
                    break;
                case 16:
                    w4Var.e(gVar.f44880b, (String) entry.getValue());
                    break;
                case 17:
                    w4Var.R(gVar.f44880b, entry.getValue(), g3.a().i(entry.getValue().getClass()));
                    break;
                case 18:
                    w4Var.O(gVar.f44880b, entry.getValue(), g3.a().i(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.f45140a[gVar.f44881c.ordinal()]) {
            case 1:
                p3.Y(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 2:
                p3.g0(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 3:
                p3.m0(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 4:
                p3.F0(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 5:
                p3.k0(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 6:
                p3.e0(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 7:
                p3.c0(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 8:
                p3.U(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 9:
                p3.D0(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 10:
                p3.s0(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 11:
                p3.u0(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 12:
                p3.w0(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 13:
                p3.y0(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 14:
                p3.k0(gVar.f44880b, (List) entry.getValue(), w4Var, gVar.f44883e);
                break;
            case 15:
                p3.W(gVar.f44880b, (List) entry.getValue(), w4Var);
                break;
            case 16:
                p3.B0(gVar.f44880b, (List) entry.getValue(), w4Var);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    p3.i0(gVar.f44880b, (List) entry.getValue(), w4Var, g3.a().i(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    p3.q0(gVar.f44880b, (List) entry.getValue(), w4Var, g3.a().i(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.t0
    void k(Object obj, c1<i1.g> c1Var) {
        ((i1.e) obj).extensions = c1Var;
    }
}