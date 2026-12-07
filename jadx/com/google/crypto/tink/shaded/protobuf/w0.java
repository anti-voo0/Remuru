package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.k1;
import com.google.crypto.tink.shaded.protobuf.o2;
import com.google.crypto.tink.shaded.protobuf.w4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionSchemaLite.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class w0 extends v0<k1.g> {

    /* JADX INFO: compiled from: ExtensionSchemaLite.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87166a;

        static {
            int[] iArr = new int[w4.b.values().length];
            f87166a = iArr;
            try {
                iArr[w4.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87166a[w4.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87166a[w4.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87166a[w4.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87166a[w4.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87166a[w4.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87166a[w4.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f87166a[w4.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f87166a[w4.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f87166a[w4.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f87166a[w4.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f87166a[w4.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f87166a[w4.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f87166a[w4.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f87166a[w4.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f87166a[w4.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f87166a[w4.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f87166a[w4.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    w0() {
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    int a(Map.Entry<?, ?> extension) {
        return ((k1.g) extension.getKey()).f86872b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    Object b(u0 extensionRegistry, o2 defaultInstance, int number) {
        return extensionRegistry.c(defaultInstance, number);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    e1<k1.g> c(Object message) {
        return ((k1.e) message).extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    e1<k1.g> d(Object message) {
        return ((k1.e) message).Q9();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    boolean e(o2 prototype) {
        return prototype instanceof k1.e;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    void f(Object message) {
        ((k1.e) message).extensions.J();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    <UT, UB> UB g(Object obj, m3 m3Var, Object obj2, u0 u0Var, e1<k1.g> e1Var, UB ub2, n4<UT, UB> n4Var) throws IOException {
        Object objValueOf;
        Object objU;
        ArrayList arrayList;
        k1.h hVar = (k1.h) obj2;
        int iD = hVar.d();
        k1.g gVar = hVar.f86879d;
        if (gVar.f86874d && gVar.f86875e) {
            switch (a.f87166a[hVar.b().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    m3Var.s(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    m3Var.o(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    m3Var.y(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    m3Var.x(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    m3Var.k(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    m3Var.C(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    m3Var.l(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    m3Var.f(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    m3Var.D(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    m3Var.v(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    m3Var.j(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    m3Var.h(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    m3Var.a(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    m3Var.z(arrayList);
                    ub2 = (UB) q3.B(obj, iD, arrayList, hVar.f86879d.f86871a, ub2, n4Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + hVar.f86879d.f86873c);
            }
            e1Var.P(hVar.f86879d, arrayList);
            return ub2;
        }
        if (hVar.b() != w4.b.ENUM) {
            switch (a.f87166a[hVar.b().ordinal()]) {
                case 1:
                    objValueOf = Double.valueOf(m3Var.readDouble());
                    break;
                case 2:
                    objValueOf = Float.valueOf(m3Var.readFloat());
                    break;
                case 3:
                    objValueOf = Long.valueOf(m3Var.t());
                    break;
                case 4:
                    objValueOf = Long.valueOf(m3Var.i());
                    break;
                case 5:
                    objValueOf = Integer.valueOf(m3Var.B());
                    break;
                case 6:
                    objValueOf = Long.valueOf(m3Var.u());
                    break;
                case 7:
                    objValueOf = Integer.valueOf(m3Var.E());
                    break;
                case 8:
                    objValueOf = Boolean.valueOf(m3Var.w());
                    break;
                case 9:
                    objValueOf = Integer.valueOf(m3Var.c());
                    break;
                case 10:
                    objValueOf = Integer.valueOf(m3Var.H());
                    break;
                case 11:
                    objValueOf = Long.valueOf(m3Var.b());
                    break;
                case 12:
                    objValueOf = Integer.valueOf(m3Var.e());
                    break;
                case 13:
                    objValueOf = Long.valueOf(m3Var.F());
                    break;
                case 14:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 15:
                    objValueOf = m3Var.g();
                    break;
                case 16:
                    objValueOf = m3Var.G();
                    break;
                case 17:
                    if (!hVar.f()) {
                        Object objU2 = e1Var.u(hVar.f86879d);
                        if (objU2 instanceof k1) {
                            o3 o3VarJ = i3.a().j(objU2);
                            if (!((k1) objU2).d9()) {
                                Object objE = o3VarJ.e();
                                o3VarJ.a(objE, objU2);
                                e1Var.P(hVar.f86879d, objE);
                                objU2 = objE;
                            }
                            m3Var.J(objU2, o3VarJ, u0Var);
                            return ub2;
                        }
                    }
                    objValueOf = m3Var.L(hVar.c().getClass(), u0Var);
                    break;
                case 18:
                    if (!hVar.f()) {
                        Object objU3 = e1Var.u(hVar.f86879d);
                        if (objU3 instanceof k1) {
                            o3 o3VarJ2 = i3.a().j(objU3);
                            if (!((k1) objU3).d9()) {
                                Object objE2 = o3VarJ2.e();
                                o3VarJ2.a(objE2, objU3);
                                e1Var.P(hVar.f86879d, objE2);
                                objU3 = objE2;
                            }
                            m3Var.Q(objU3, o3VarJ2, u0Var);
                            return ub2;
                        }
                    }
                    objValueOf = m3Var.R(hVar.c().getClass(), u0Var);
                    break;
                default:
                    objValueOf = null;
                    break;
            }
        } else {
            int iB = m3Var.B();
            if (hVar.f86879d.f86871a.a(iB) == null) {
                return (UB) q3.O(obj, iD, iB, ub2, n4Var);
            }
            objValueOf = Integer.valueOf(iB);
        }
        if (hVar.f()) {
            e1Var.h(hVar.f86879d, objValueOf);
            return ub2;
        }
        int i10 = a.f87166a[hVar.b().ordinal()];
        if ((i10 == 17 || i10 == 18) && (objU = e1Var.u(hVar.f86879d)) != null) {
            objValueOf = r1.v(objU, objValueOf);
        }
        e1Var.P(hVar.f86879d, objValueOf);
        return ub2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    void h(m3 reader, Object extensionObject, u0 extensionRegistry, e1<k1.g> extensions) throws IOException {
        k1.h hVar = (k1.h) extensionObject;
        extensions.P(hVar.f86879d, reader.R(hVar.c().getClass(), extensionRegistry));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    void i(u data, Object extensionObject, u0 extensionRegistry, e1<k1.g> extensions) throws IOException {
        k1.h hVar = (k1.h) extensionObject;
        o2.a aVarN1 = hVar.c().N1();
        z zVarC0 = data.c0();
        aVarN1.r7(zVarC0, extensionRegistry);
        extensions.P(hVar.f86879d, aVarN1.J1());
        zVarC0.a(0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    void j(y4 writer, Map.Entry<?, ?> extension) throws IOException {
        k1.g gVar = (k1.g) extension.getKey();
        if (!gVar.f86874d) {
            switch (a.f87166a[gVar.f86873c.ordinal()]) {
                case 1:
                    writer.B(gVar.f86872b, ((Double) extension.getValue()).doubleValue());
                    break;
                case 2:
                    writer.J(gVar.f86872b, ((Float) extension.getValue()).floatValue());
                    break;
                case 3:
                    writer.F(gVar.f86872b, ((Long) extension.getValue()).longValue());
                    break;
                case 4:
                    writer.f(gVar.f86872b, ((Long) extension.getValue()).longValue());
                    break;
                case 5:
                    writer.h(gVar.f86872b, ((Integer) extension.getValue()).intValue());
                    break;
                case 6:
                    writer.n(gVar.f86872b, ((Long) extension.getValue()).longValue());
                    break;
                case 7:
                    writer.c(gVar.f86872b, ((Integer) extension.getValue()).intValue());
                    break;
                case 8:
                    writer.p(gVar.f86872b, ((Boolean) extension.getValue()).booleanValue());
                    break;
                case 9:
                    writer.l(gVar.f86872b, ((Integer) extension.getValue()).intValue());
                    break;
                case 10:
                    writer.q(gVar.f86872b, ((Integer) extension.getValue()).intValue());
                    break;
                case 11:
                    writer.y(gVar.f86872b, ((Long) extension.getValue()).longValue());
                    break;
                case 12:
                    writer.M(gVar.f86872b, ((Integer) extension.getValue()).intValue());
                    break;
                case 13:
                    writer.k(gVar.f86872b, ((Long) extension.getValue()).longValue());
                    break;
                case 14:
                    writer.h(gVar.f86872b, ((Integer) extension.getValue()).intValue());
                    break;
                case 15:
                    writer.S(gVar.f86872b, (u) extension.getValue());
                    break;
                case 16:
                    writer.e(gVar.f86872b, (String) extension.getValue());
                    break;
                case 17:
                    writer.O(gVar.f86872b, extension.getValue(), i3.a().i(extension.getValue().getClass()));
                    break;
                case 18:
                    writer.Q(gVar.f86872b, extension.getValue(), i3.a().i(extension.getValue().getClass()));
                    break;
            }
        }
        switch (a.f87166a[gVar.f86873c.ordinal()]) {
            case 1:
                q3.X(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 2:
                q3.f0(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 3:
                q3.l0(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 4:
                q3.E0(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 5:
                q3.j0(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 6:
                q3.d0(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 7:
                q3.b0(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 8:
                q3.T(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 9:
                q3.C0(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 10:
                q3.r0(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 11:
                q3.t0(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 12:
                q3.v0(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 13:
                q3.x0(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 14:
                q3.j0(gVar.f86872b, (List) extension.getValue(), writer, gVar.f86875e);
                break;
            case 15:
                q3.V(gVar.f86872b, (List) extension.getValue(), writer);
                break;
            case 16:
                q3.A0(gVar.f86872b, (List) extension.getValue(), writer);
                break;
            case 17:
                List list = (List) extension.getValue();
                if (list != null && !list.isEmpty()) {
                    q3.h0(gVar.f86872b, (List) extension.getValue(), writer, i3.a().i(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) extension.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    q3.p0(gVar.f86872b, (List) extension.getValue(), writer, i3.a().i(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.v0
    void k(Object message, e1<k1.g> extensions) {
        ((k1.e) message).extensions = extensions;
    }
}