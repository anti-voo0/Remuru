package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.h2;
import com.google.crypto.tink.shaded.protobuf.l;
import com.google.crypto.tink.shaded.protobuf.r1;
import com.google.crypto.tink.shaded.protobuf.u;
import com.google.crypto.tink.shaded.protobuf.w4;
import com.google.crypto.tink.shaded.protobuf.y4;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MessageSchema.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class r2<T> implements o3<T> {
    private static final int A = 256;
    private static final int B = 512;
    private static final int C = 1024;
    private static final int D = 2048;
    private static final int E = 4096;
    static final int F = 51;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f87019r = 3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f87020s = 20;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f87021t = 1048575;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f87022u = 267386880;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f87023v = 268435456;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f87024w = 536870912;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f87025x = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f87026y = 1048575;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f87028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f87029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f87030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f87031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o2 f87032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f87033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f87034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h3 f87035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f87036i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f87037j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f87038k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f87039l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final y2 f87040m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final a2 f87041n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final n4<?, ?> f87042o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final v0<?> f87043p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final j2 f87044q;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f87027z = new int[0];
    private static final Unsafe G = s4.T();

    /* JADX INFO: compiled from: MessageSchema.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f87045a;

        static {
            int[] iArr = new int[w4.b.values().length];
            f87045a = iArr;
            try {
                iArr[w4.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87045a[w4.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87045a[w4.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87045a[w4.b.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87045a[w4.b.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87045a[w4.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87045a[w4.b.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f87045a[w4.b.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f87045a[w4.b.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f87045a[w4.b.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f87045a[w4.b.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f87045a[w4.b.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f87045a[w4.b.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f87045a[w4.b.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f87045a[w4.b.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f87045a[w4.b.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f87045a[w4.b.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private r2(int[] buffer, Object[] objects, int minFieldNumber, int maxFieldNumber, o2 defaultInstance, h3 syntax, boolean useCachedSizeField, int[] intArray, int checkInitialized, int mapFieldPositions, y2 newInstanceSchema, a2 listFieldSchema, n4<?, ?> unknownFieldSchema, v0<?> extensionSchema, j2 mapFieldSchema) {
        this.f87028a = buffer;
        this.f87029b = objects;
        this.f87030c = minFieldNumber;
        this.f87031d = maxFieldNumber;
        this.f87034g = defaultInstance instanceof k1;
        this.f87035h = syntax;
        this.f87033f = extensionSchema != null && extensionSchema.e(defaultInstance);
        this.f87036i = useCachedSizeField;
        this.f87037j = intArray;
        this.f87038k = checkInitialized;
        this.f87039l = mapFieldPositions;
        this.f87040m = newInstanceSchema;
        this.f87041n = listFieldSchema;
        this.f87042o = unknownFieldSchema;
        this.f87043p = extensionSchema;
        this.f87032e = defaultInstance;
        this.f87044q = mapFieldSchema;
    }

    private boolean A(T message, int pos) {
        int iI0 = i0(pos);
        long j10 = iI0 & 1048575;
        if (j10 != 1048575) {
            return (s4.K(message, j10) & (1 << (iI0 >>> 20))) != 0;
        }
        int iV0 = v0(pos);
        long j11 = iV0 & 1048575;
        switch (u0(iV0)) {
            case 0:
                return Double.doubleToRawLongBits(s4.F(message, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(s4.H(message, j11)) != 0;
            case 2:
                return s4.N(message, j11) != 0;
            case 3:
                return s4.N(message, j11) != 0;
            case 4:
                return s4.K(message, j11) != 0;
            case 5:
                return s4.N(message, j11) != 0;
            case 6:
                return s4.K(message, j11) != 0;
            case 7:
                return s4.w(message, j11);
            case 8:
                Object objQ = s4.Q(message, j11);
                if (objQ instanceof String) {
                    return !((String) objQ).isEmpty();
                }
                if (objQ instanceof u) {
                    return !u.f87125f.equals(objQ);
                }
                throw new IllegalArgumentException();
            case 9:
                return s4.Q(message, j11) != null;
            case 10:
                return !u.f87125f.equals(s4.Q(message, j11));
            case 11:
                return s4.K(message, j11) != 0;
            case 12:
                return s4.K(message, j11) != 0;
            case 13:
                return s4.K(message, j11) != 0;
            case 14:
                return s4.N(message, j11) != 0;
            case 15:
                return s4.K(message, j11) != 0;
            case 16:
                return s4.N(message, j11) != 0;
            case 17:
                return s4.Q(message, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private <UT, UB> void A0(n4<UT, UB> schema, T message, y4 writer) throws IOException {
        schema.u(schema.g(message), writer);
    }

    private boolean B(T message, int pos, int presenceFieldOffset, int presenceField, int presenceMask) {
        return presenceFieldOffset == 1048575 ? A(message, pos) : (presenceField & presenceMask) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean C(Object message, int typeAndOffset, o3 schema) {
        return schema.b(s4.Q(message, typeAndOffset & 1048575));
    }

    private static boolean D(int value) {
        return (value & Integer.MIN_VALUE) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean E(Object message, int typeAndOffset, int pos) {
        List list = (List) s4.Q(message, typeAndOffset & 1048575);
        if (list.isEmpty()) {
            return true;
        }
        o3 o3VarU = u(pos);
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!o3VarU.b(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [com.google.crypto.tink.shaded.protobuf.o3] */
    private boolean F(T t10, int i10, int i11) {
        HashMap map = (HashMap) this.f87044q.g(s4.Q(t10, i10 & 1048575));
        if (map.isEmpty()) {
            return true;
        }
        if (this.f87044q.b(t(i11)).f86848c.a() != w4.c.MESSAGE) {
            return true;
        }
        ?? I = 0;
        for (Object obj : ((LinkedHashMap) map).values()) {
            I = I;
            if (I == 0) {
                I = i3.a().i(obj.getClass());
            }
            if (!I.b(obj)) {
                return false;
            }
        }
        return true;
    }

    private static boolean G(Object message) {
        if (message == null) {
            return false;
        }
        if (message instanceof k1) {
            return ((k1) message).d9();
        }
        return true;
    }

    private boolean H(T message, T other, int pos) {
        long jI0 = i0(pos) & 1048575;
        return s4.K(message, jI0) == s4.K(other, jI0);
    }

    private boolean I(T message, int fieldNumber, int pos) {
        return s4.K(message, (long) (i0(pos) & 1048575)) == fieldNumber;
    }

    private static boolean J(int value) {
        return (value & 268435456) != 0;
    }

    private static <T> long K(T message, long offset) {
        return s4.N(message, offset);
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    private <UT, UB, ET extends com.google.crypto.tink.shaded.protobuf.e1.c<ET>> void L(com.google.crypto.tink.shaded.protobuf.n4<UT, UB> r18, com.google.crypto.tink.shaded.protobuf.v0<ET> r19, T r20, com.google.crypto.tink.shaded.protobuf.m3 r21, com.google.crypto.tink.shaded.protobuf.u0 r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2002
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.r2.L(com.google.crypto.tink.shaded.protobuf.n4, com.google.crypto.tink.shaded.protobuf.v0, java.lang.Object, com.google.crypto.tink.shaded.protobuf.m3, com.google.crypto.tink.shaded.protobuf.u0):void");
    }

    private final <K, V> void M(Object message, int pos, Object mapDefaultEntry, u0 extensionRegistry, m3 reader) throws IOException {
        long jV0 = v0(pos) & 1048575;
        Object objQ = s4.Q(message, jV0);
        if (objQ == null) {
            objQ = this.f87044q.f(mapDefaultEntry);
            s4.t0(message, jV0, objQ);
        } else if (this.f87044q.h(objQ)) {
            Object objF = this.f87044q.f(mapDefaultEntry);
            this.f87044q.a(objF, objQ);
            s4.t0(message, jV0, objF);
            objQ = objF;
        }
        reader.M(this.f87044q.e(objQ), this.f87044q.b(mapDefaultEntry), extensionRegistry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void N(T targetParent, T sourceParent, int pos) {
        if (A(sourceParent, pos)) {
            long jV0 = v0(pos) & 1048575;
            Unsafe unsafe = G;
            Object object = unsafe.getObject(sourceParent, jV0);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f87028a[pos] + " is present but null: " + sourceParent);
            }
            o3 o3VarU = u(pos);
            if (!A(targetParent, pos)) {
                if (G(object)) {
                    Object objE = o3VarU.e();
                    o3VarU.a(objE, object);
                    unsafe.putObject(targetParent, jV0, objE);
                } else {
                    unsafe.putObject(targetParent, jV0, object);
                }
                o0(targetParent, pos);
                return;
            }
            Object object2 = unsafe.getObject(targetParent, jV0);
            if (!G(object2)) {
                Object objE2 = o3VarU.e();
                o3VarU.a(objE2, object2);
                unsafe.putObject(targetParent, jV0, objE2);
                object2 = objE2;
            }
            o3VarU.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void O(T targetParent, T sourceParent, int pos) {
        int i10 = this.f87028a[pos];
        if (I(sourceParent, i10, pos)) {
            long jV0 = v0(pos) & 1048575;
            Unsafe unsafe = G;
            Object object = unsafe.getObject(sourceParent, jV0);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f87028a[pos] + " is present but null: " + sourceParent);
            }
            o3 o3VarU = u(pos);
            if (!I(targetParent, i10, pos)) {
                if (G(object)) {
                    Object objE = o3VarU.e();
                    o3VarU.a(objE, object);
                    unsafe.putObject(targetParent, jV0, objE);
                } else {
                    unsafe.putObject(targetParent, jV0, object);
                }
                p0(targetParent, i10, pos);
                return;
            }
            Object object2 = unsafe.getObject(targetParent, jV0);
            if (!G(object2)) {
                Object objE2 = o3VarU.e();
                o3VarU.a(objE2, object2);
                unsafe.putObject(targetParent, jV0, objE2);
                object2 = objE2;
            }
            o3VarU.a(object2, object);
        }
    }

    private void P(T message, T other, int pos) {
        int iV0 = v0(pos);
        long j10 = 1048575 & iV0;
        int i10 = this.f87028a[pos];
        switch (u0(iV0)) {
            case 0:
                if (A(other, pos)) {
                    s4.j0(message, j10, s4.F(other, j10));
                    o0(message, pos);
                }
                break;
            case 1:
                if (A(other, pos)) {
                    s4.l0(message, j10, s4.H(other, j10));
                    o0(message, pos);
                }
                break;
            case 2:
                if (A(other, pos)) {
                    s4.r0(message, j10, s4.N(other, j10));
                    o0(message, pos);
                }
                break;
            case 3:
                if (A(other, pos)) {
                    s4.r0(message, j10, s4.N(other, j10));
                    o0(message, pos);
                }
                break;
            case 4:
                if (A(other, pos)) {
                    s4.o0(message, j10, s4.K(other, j10));
                    o0(message, pos);
                }
                break;
            case 5:
                if (A(other, pos)) {
                    s4.r0(message, j10, s4.N(other, j10));
                    o0(message, pos);
                }
                break;
            case 6:
                if (A(other, pos)) {
                    s4.o0(message, j10, s4.K(other, j10));
                    o0(message, pos);
                }
                break;
            case 7:
                if (A(other, pos)) {
                    s4.a0(message, j10, s4.w(other, j10));
                    o0(message, pos);
                }
                break;
            case 8:
                if (A(other, pos)) {
                    s4.t0(message, j10, s4.Q(other, j10));
                    o0(message, pos);
                }
                break;
            case 9:
                N(message, other, pos);
                break;
            case 10:
                if (A(other, pos)) {
                    s4.t0(message, j10, s4.Q(other, j10));
                    o0(message, pos);
                }
                break;
            case 11:
                if (A(other, pos)) {
                    s4.o0(message, j10, s4.K(other, j10));
                    o0(message, pos);
                }
                break;
            case 12:
                if (A(other, pos)) {
                    s4.o0(message, j10, s4.K(other, j10));
                    o0(message, pos);
                }
                break;
            case 13:
                if (A(other, pos)) {
                    s4.o0(message, j10, s4.K(other, j10));
                    o0(message, pos);
                }
                break;
            case 14:
                if (A(other, pos)) {
                    s4.r0(message, j10, s4.N(other, j10));
                    o0(message, pos);
                }
                break;
            case 15:
                if (A(other, pos)) {
                    s4.o0(message, j10, s4.K(other, j10));
                    o0(message, pos);
                }
                break;
            case 16:
                if (A(other, pos)) {
                    s4.r0(message, j10, s4.N(other, j10));
                    o0(message, pos);
                }
                break;
            case 17:
                N(message, other, pos);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.f87041n.a(message, other, j10);
                break;
            case 50:
                q3.I(this.f87044q, message, other, j10);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case org.objectweb.asm.w.f117752x /* 59 */:
                if (I(other, i10, pos)) {
                    s4.t0(message, j10, s4.Q(other, j10));
                    p0(message, i10, pos);
                }
                break;
            case 60:
                O(message, other, pos);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (I(other, i10, pos)) {
                    s4.t0(message, j10, s4.Q(other, j10));
                    p0(message, i10, pos);
                }
                break;
            case org.objectweb.asm.d0.f117360p /* 68 */:
                O(message, other, pos);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object Q(T message, int pos) {
        o3 o3VarU = u(pos);
        long jV0 = v0(pos) & 1048575;
        if (!A(message, pos)) {
            return o3VarU.e();
        }
        Object object = G.getObject(message, jV0);
        if (G(object)) {
            return object;
        }
        Object objE = o3VarU.e();
        if (object != null) {
            o3VarU.a(objE, object);
        }
        return objE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Object R(T message, int fieldNumber, int pos) {
        o3 o3VarU = u(pos);
        if (!I(message, fieldNumber, pos)) {
            return o3VarU.e();
        }
        Object object = G.getObject(message, v0(pos) & 1048575);
        if (G(object)) {
            return object;
        }
        Object objE = o3VarU.e();
        if (object != null) {
            o3VarU.a(objE, object);
        }
        return objE;
    }

    static <T> r2<T> S(Class<T> messageClass, m2 messageInfo, y2 newInstanceSchema, a2 listFieldSchema, n4<?, ?> unknownFieldSchema, v0<?> extensionSchema, j2 mapFieldSchema) {
        return messageInfo instanceof l3 ? U((l3) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema) : T((a4) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    static <T> r2<T> T(a4 messageInfo, y2 newInstanceSchema, a2 listFieldSchema, n4<?, ?> unknownFieldSchema, v0<?> extensionSchema, j2 mapFieldSchema) {
        int iO;
        int iO2;
        int i10;
        z0[] z0VarArrD = messageInfo.d();
        if (z0VarArrD.length == 0) {
            iO = 0;
            iO2 = 0;
        } else {
            iO = z0VarArrD[0].o();
            iO2 = z0VarArrD[z0VarArrD.length - 1].o();
        }
        int length = z0VarArrD.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i11 = 0;
        int i12 = 0;
        for (z0 z0Var : z0VarArrD) {
            if (z0Var.w() == f1.MAP) {
                i11++;
            } else if (z0Var.w().id() >= 18 && z0Var.w().id() <= 49) {
                i12++;
            }
        }
        int[] iArr2 = i11 > 0 ? new int[i11] : null;
        int[] iArr3 = i12 > 0 ? new int[i12] : null;
        int[] iArrC = messageInfo.c();
        if (iArrC == null) {
            iArrC = f87027z;
        }
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i13 < z0VarArrD.length) {
            z0 z0Var2 = z0VarArrD[i13];
            int iO3 = z0Var2.o();
            r0(z0Var2, iArr, i14, objArr);
            if (i15 < iArrC.length && iArrC[i15] == iO3) {
                iArrC[i15] = i14;
                i15++;
            }
            if (z0Var2.w() == f1.MAP) {
                iArr2[i16] = i14;
                i16++;
            } else {
                if (z0Var2.w().id() >= 18 && z0Var2.w().id() <= 49) {
                    i10 = i14;
                    iArr3[i17] = (int) s4.Z(z0Var2.n());
                    i17++;
                }
                i13++;
                i14 = i10 + 3;
            }
            i10 = i14;
            i13++;
            i14 = i10 + 3;
        }
        if (iArr2 == null) {
            iArr2 = f87027z;
        }
        if (iArr3 == null) {
            iArr3 = f87027z;
        }
        int[] iArr4 = new int[iArrC.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrC, 0, iArr4, 0, iArrC.length);
        System.arraycopy(iArr2, 0, iArr4, iArrC.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrC.length + iArr2.length, iArr3.length);
        return new r2<>(iArr, objArr, iO, iO2, messageInfo.b(), messageInfo.i(), true, iArr4, iArrC.length, iArrC.length + iArr2.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static <T> r2<T> U(l3 messageInfo, y2 newInstanceSchema, a2 listFieldSchema, n4<?, ?> unknownFieldSchema, v0<?> extensionSchema, j2 mapFieldSchema) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
        int i15;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int iObjectFieldOffset;
        char c10;
        int iObjectFieldOffset2;
        int i32;
        int i33;
        int i34;
        int i35;
        Field fieldN0;
        char cCharAt9;
        int i36;
        int i37;
        Field fieldN02;
        Field fieldN03;
        int i38;
        char cCharAt10;
        int i39;
        char cCharAt11;
        int i40;
        char cCharAt12;
        int i41;
        char cCharAt13;
        String strD = messageInfo.d();
        int length = strD.length();
        char c11 = 55296;
        if (strD.charAt(0) >= 55296) {
            int i42 = 1;
            while (true) {
                i10 = i42 + 1;
                if (strD.charAt(i42) < 55296) {
                    break;
                }
                i42 = i10;
            }
        } else {
            i10 = 1;
        }
        int i43 = i10 + 1;
        int iCharAt2 = strD.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i44 = iCharAt2 & 8191;
            int i45 = 13;
            while (true) {
                i41 = i43 + 1;
                cCharAt13 = strD.charAt(i43);
                if (cCharAt13 < 55296) {
                    break;
                }
                i44 |= (cCharAt13 & 8191) << i45;
                i45 += 13;
                i43 = i41;
            }
            iCharAt2 = i44 | (cCharAt13 << i45);
            i43 = i41;
        }
        if (iCharAt2 == 0) {
            i13 = 0;
            iCharAt = 0;
            i12 = 0;
            i16 = 0;
            i11 = 0;
            i15 = 0;
            iArr = f87027z;
            i14 = 0;
        } else {
            int i46 = i43 + 1;
            int iCharAt3 = strD.charAt(i43);
            if (iCharAt3 >= 55296) {
                int i47 = iCharAt3 & 8191;
                int i48 = 13;
                while (true) {
                    i24 = i46 + 1;
                    cCharAt8 = strD.charAt(i46);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt8 & 8191) << i48;
                    i48 += 13;
                    i46 = i24;
                }
                iCharAt3 = i47 | (cCharAt8 << i48);
                i46 = i24;
            }
            int i49 = i46 + 1;
            int iCharAt4 = strD.charAt(i46);
            if (iCharAt4 >= 55296) {
                int i50 = iCharAt4 & 8191;
                int i51 = 13;
                while (true) {
                    i23 = i49 + 1;
                    cCharAt7 = strD.charAt(i49);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt7 & 8191) << i51;
                    i51 += 13;
                    i49 = i23;
                }
                iCharAt4 = i50 | (cCharAt7 << i51);
                i49 = i23;
            }
            int i52 = i49 + 1;
            int iCharAt5 = strD.charAt(i49);
            if (iCharAt5 >= 55296) {
                int i53 = iCharAt5 & 8191;
                int i54 = 13;
                while (true) {
                    i22 = i52 + 1;
                    cCharAt6 = strD.charAt(i52);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt6 & 8191) << i54;
                    i54 += 13;
                    i52 = i22;
                }
                iCharAt5 = i53 | (cCharAt6 << i54);
                i52 = i22;
            }
            int i55 = i52 + 1;
            int iCharAt6 = strD.charAt(i52);
            if (iCharAt6 >= 55296) {
                int i56 = iCharAt6 & 8191;
                int i57 = 13;
                while (true) {
                    i21 = i55 + 1;
                    cCharAt5 = strD.charAt(i55);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt5 & 8191) << i57;
                    i57 += 13;
                    i55 = i21;
                }
                iCharAt6 = i56 | (cCharAt5 << i57);
                i55 = i21;
            }
            int i58 = i55 + 1;
            iCharAt = strD.charAt(i55);
            if (iCharAt >= 55296) {
                int i59 = iCharAt & 8191;
                int i60 = 13;
                while (true) {
                    i20 = i58 + 1;
                    cCharAt4 = strD.charAt(i58);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt4 & 8191) << i60;
                    i60 += 13;
                    i58 = i20;
                }
                iCharAt = i59 | (cCharAt4 << i60);
                i58 = i20;
            }
            int i61 = i58 + 1;
            int iCharAt7 = strD.charAt(i58);
            if (iCharAt7 >= 55296) {
                int i62 = iCharAt7 & 8191;
                int i63 = 13;
                while (true) {
                    i19 = i61 + 1;
                    cCharAt3 = strD.charAt(i61);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt3 & 8191) << i63;
                    i63 += 13;
                    i61 = i19;
                }
                iCharAt7 = i62 | (cCharAt3 << i63);
                i61 = i19;
            }
            int i64 = i61 + 1;
            int iCharAt8 = strD.charAt(i61);
            if (iCharAt8 >= 55296) {
                int i65 = iCharAt8 & 8191;
                int i66 = 13;
                while (true) {
                    i18 = i64 + 1;
                    cCharAt2 = strD.charAt(i64);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i65 |= (cCharAt2 & 8191) << i66;
                    i66 += 13;
                    i64 = i18;
                }
                iCharAt8 = i65 | (cCharAt2 << i66);
                i64 = i18;
            }
            int i67 = i64 + 1;
            int iCharAt9 = strD.charAt(i64);
            if (iCharAt9 >= 55296) {
                int i68 = iCharAt9 & 8191;
                int i69 = 13;
                while (true) {
                    i17 = i67 + 1;
                    cCharAt = strD.charAt(i67);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i68 |= (cCharAt & 8191) << i69;
                    i69 += 13;
                    i67 = i17;
                }
                iCharAt9 = i68 | (cCharAt << i69);
                i67 = i17;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            i11 = (iCharAt3 * 2) + iCharAt4;
            int i70 = iCharAt7;
            i12 = iCharAt5;
            i13 = i70;
            i14 = iCharAt3;
            iArr = iArr2;
            i15 = iCharAt9;
            i43 = i67;
            i16 = iCharAt6;
        }
        Unsafe unsafe = G;
        Object[] objArrC = messageInfo.c();
        Class<?> cls = messageInfo.b().getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[iCharAt * 2];
        int i71 = i15 + i13;
        int i72 = i71;
        int i73 = i15;
        int i74 = 0;
        int i75 = 0;
        while (i43 < length) {
            int i76 = i43 + 1;
            int iCharAt10 = strD.charAt(i43);
            if (iCharAt10 >= c11) {
                int i77 = iCharAt10 & 8191;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i40 = i78 + 1;
                    cCharAt12 = strD.charAt(i78);
                    if (cCharAt12 < c11) {
                        break;
                    }
                    i77 |= (cCharAt12 & 8191) << i79;
                    i79 += 13;
                    i78 = i40;
                }
                iCharAt10 = i77 | (cCharAt12 << i79);
                i25 = i40;
            } else {
                i25 = i76;
            }
            int i80 = i25 + 1;
            int iCharAt11 = strD.charAt(i25);
            if (iCharAt11 >= c11) {
                int i81 = iCharAt11 & 8191;
                int i82 = i80;
                int i83 = 13;
                while (true) {
                    i39 = i82 + 1;
                    cCharAt11 = strD.charAt(i82);
                    i26 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i81 |= (cCharAt11 & 8191) << i83;
                    i83 += 13;
                    i82 = i39;
                    length = i26;
                }
                iCharAt11 = i81 | (cCharAt11 << i83);
                i27 = i39;
            } else {
                i26 = length;
                i27 = i80;
            }
            int i84 = iCharAt11 & 255;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i75] = i74;
                i75++;
            }
            int i85 = iCharAt10;
            if (i84 >= 51) {
                int i86 = i27 + 1;
                int iCharAt12 = strD.charAt(i27);
                char c12 = 55296;
                if (iCharAt12 >= 55296) {
                    int i87 = iCharAt12 & 8191;
                    int i88 = 13;
                    while (true) {
                        i38 = i86 + 1;
                        cCharAt10 = strD.charAt(i86);
                        if (cCharAt10 < c12) {
                            break;
                        }
                        i87 |= (cCharAt10 & 8191) << i88;
                        i88 += 13;
                        i86 = i38;
                        c12 = 55296;
                    }
                    iCharAt12 = i87 | (cCharAt10 << i88);
                    i86 = i38;
                }
                int i89 = i84 - 51;
                int i90 = iCharAt12;
                if (i89 == 9 || i89 == 17) {
                    i37 = i86;
                    objArr[androidx.datastore.preferences.protobuf.n2.a(i74, 3, 2, 1)] = objArrC[i11];
                    i11++;
                } else if (i89 != 12 || (!messageInfo.i().equals(h3.PROTO2) && (iCharAt11 & 2048) == 0)) {
                    i37 = i86;
                } else {
                    i37 = i86;
                    objArr[androidx.datastore.preferences.protobuf.n2.a(i74, 3, 2, 1)] = objArrC[i11];
                    i11++;
                }
                int i91 = i90 * 2;
                Object obj = objArrC[i91];
                if (obj instanceof Field) {
                    fieldN02 = (Field) obj;
                } else {
                    fieldN02 = n0(cls, (String) obj);
                    objArrC[i91] = fieldN02;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldN02);
                int i92 = i91 + 1;
                Object obj2 = objArrC[i92];
                if (obj2 instanceof Field) {
                    fieldN03 = (Field) obj2;
                } else {
                    fieldN03 = n0(cls, (String) obj2);
                    objArrC[i92] = fieldN03;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldN03);
                i29 = i71;
                i43 = i37;
                i35 = iObjectFieldOffset3;
                c10 = 2;
                i28 = i14;
                i30 = iCharAt11;
                i34 = i11;
                iObjectFieldOffset2 = iObjectFieldOffset4;
                i33 = 0;
            } else {
                int i93 = i11 + 1;
                Field fieldN04 = n0(cls, (String) objArrC[i11]);
                if (i84 == 9 || i84 == 17) {
                    i28 = i14;
                    i29 = i71;
                    objArr[androidx.datastore.preferences.protobuf.n2.a(i74, 3, 2, 1)] = fieldN04.getType();
                } else {
                    if (i84 == 27 || i84 == 49) {
                        i28 = i14;
                        i29 = i71;
                        i36 = i11 + 2;
                        objArr[androidx.datastore.preferences.protobuf.n2.a(i74, 3, 2, 1)] = objArrC[i93];
                    } else {
                        if (i84 == 12 || i84 == 30 || i84 == 44) {
                            i28 = i14;
                            if (messageInfo.i() == h3.PROTO2 || (iCharAt11 & 2048) != 0) {
                                i29 = i71;
                                i36 = i11 + 2;
                                objArr[androidx.datastore.preferences.protobuf.n2.a(i74, 3, 2, 1)] = objArrC[i93];
                            }
                        } else if (i84 == 50) {
                            int i94 = i73 + 1;
                            iArr[i73] = i74;
                            int i95 = (i74 / 3) * 2;
                            int i96 = i11 + 2;
                            objArr[i95] = objArrC[i93];
                            if ((iCharAt11 & 2048) != 0) {
                                i31 = i11 + 3;
                                objArr[i95 + 1] = objArrC[i96];
                                i28 = i14;
                                i29 = i71;
                                i73 = i94;
                            } else {
                                i29 = i71;
                                i31 = i96;
                                i73 = i94;
                                i28 = i14;
                            }
                            i30 = iCharAt11;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN04);
                            if ((i30 & 4096) == 0 || i84 > 17) {
                                c10 = 2;
                                iObjectFieldOffset2 = 1048575;
                                i32 = i27;
                                i33 = 0;
                            } else {
                                int i97 = i27 + 1;
                                int iCharAt13 = strD.charAt(i27);
                                if (iCharAt13 >= 55296) {
                                    int i98 = iCharAt13 & 8191;
                                    int i99 = 13;
                                    while (true) {
                                        i32 = i97 + 1;
                                        cCharAt9 = strD.charAt(i97);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i98 |= (cCharAt9 & 8191) << i99;
                                        i99 += 13;
                                        i97 = i32;
                                    }
                                    iCharAt13 = i98 | (cCharAt9 << i99);
                                } else {
                                    i32 = i97;
                                }
                                c10 = 2;
                                int i100 = (iCharAt13 / 32) + (i28 * 2);
                                Object obj3 = objArrC[i100];
                                if (obj3 instanceof Field) {
                                    fieldN0 = (Field) obj3;
                                } else {
                                    fieldN0 = n0(cls, (String) obj3);
                                    objArrC[i100] = fieldN0;
                                }
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldN0);
                                i33 = iCharAt13 % 32;
                            }
                            if (i84 >= 18 && i84 <= 49) {
                                iArr[i72] = iObjectFieldOffset;
                                i72++;
                            }
                            i34 = i31;
                            i35 = iObjectFieldOffset;
                            i43 = i32;
                        } else {
                            i28 = i14;
                        }
                        i29 = i71;
                    }
                    i30 = iCharAt11;
                    i31 = i36;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN04);
                    if ((i30 & 4096) == 0) {
                        c10 = 2;
                        iObjectFieldOffset2 = 1048575;
                        i32 = i27;
                        i33 = 0;
                        if (i84 >= 18) {
                            iArr[i72] = iObjectFieldOffset;
                            i72++;
                        }
                        i34 = i31;
                        i35 = iObjectFieldOffset;
                        i43 = i32;
                    }
                }
                i30 = iCharAt11;
                i31 = i93;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN04);
                if ((i30 & 4096) == 0) {
                }
            }
            int i101 = i74 + 1;
            iArr4[i74] = i85;
            int i102 = i74 + 2;
            String str = strD;
            iArr4[i101] = ((i30 & 256) != 0 ? 268435456 : 0) | ((i30 & 512) != 0 ? 536870912 : 0) | ((i30 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i84 << 20) | i35;
            i74 += 3;
            iArr4[i102] = (i33 << 20) | iObjectFieldOffset2;
            i11 = i34;
            i71 = i29;
            iArr3 = iArr4;
            i14 = i28;
            length = i26;
            strD = str;
            c11 = 55296;
        }
        return new r2<>(iArr3, objArr, i12, i16, messageInfo.b(), messageInfo.i(), false, iArr, i15, i71, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private int V(int pos) {
        return this.f87028a[pos];
    }

    private static long W(int value) {
        return value & 1048575;
    }

    private static <T> boolean X(T message, long offset) {
        return ((Boolean) s4.Q(message, offset)).booleanValue();
    }

    private static <T> double Y(T message, long offset) {
        return ((Double) s4.Q(message, offset)).doubleValue();
    }

    private static <T> float Z(T message, long offset) {
        return ((Float) s4.Q(message, offset)).floatValue();
    }

    private static <T> int a0(T message, long offset) {
        return ((Integer) s4.Q(message, offset)).intValue();
    }

    private static <T> long b0(T message, long offset) {
        return ((Long) s4.Q(message, offset)).longValue();
    }

    private <K, V> int c0(T message, byte[] data, int position, int limit, int bufferPosition, long fieldOffset, l.b registers) throws IOException {
        Unsafe unsafe = G;
        Object objT = t(bufferPosition);
        Object object = unsafe.getObject(message, fieldOffset);
        if (this.f87044q.h(object)) {
            Object objF = this.f87044q.f(objT);
            this.f87044q.a(objF, object);
            unsafe.putObject(message, fieldOffset, objF);
            object = objF;
        }
        return l(data, position, limit, this.f87044q.b(objT), this.f87044q.e(object), registers);
    }

    private int e0(T message, byte[] data, int position, int limit, int tag, int number, int wireType, int typeAndOffset, int fieldType, long fieldOffset, int bufferPosition, l.b registers) throws IOException {
        Unsafe unsafe = G;
        long j10 = this.f87028a[bufferPosition + 2] & 1048575;
        switch (fieldType) {
            case 51:
                if (wireType != 1) {
                    return position;
                }
                unsafe.putObject(message, fieldOffset, Double.valueOf(l.e(data, position)));
                int i10 = position + 8;
                unsafe.putInt(message, j10, number);
                return i10;
            case 52:
                if (wireType != 5) {
                    return position;
                }
                unsafe.putObject(message, fieldOffset, Float.valueOf(l.m(data, position)));
                int i11 = position + 4;
                unsafe.putInt(message, j10, number);
                return i11;
            case 53:
            case 54:
                if (wireType != 0) {
                    return position;
                }
                int iM = l.M(data, position, registers);
                unsafe.putObject(message, fieldOffset, Long.valueOf(registers.f86888b));
                unsafe.putInt(message, j10, number);
                return iM;
            case 55:
            case 62:
                if (wireType != 0) {
                    return position;
                }
                int iJ = l.J(data, position, registers);
                unsafe.putObject(message, fieldOffset, Integer.valueOf(registers.f86887a));
                unsafe.putInt(message, j10, number);
                return iJ;
            case 56:
            case 65:
                if (wireType != 1) {
                    return position;
                }
                unsafe.putObject(message, fieldOffset, Long.valueOf(l.k(data, position)));
                int i12 = position + 8;
                unsafe.putInt(message, j10, number);
                return i12;
            case 57:
            case 64:
                if (wireType != 5) {
                    return position;
                }
                unsafe.putObject(message, fieldOffset, Integer.valueOf(l.i(data, position)));
                int i13 = position + 4;
                unsafe.putInt(message, j10, number);
                return i13;
            case 58:
                if (wireType != 0) {
                    return position;
                }
                int iM2 = l.M(data, position, registers);
                unsafe.putObject(message, fieldOffset, Boolean.valueOf(registers.f86888b != 0));
                unsafe.putInt(message, j10, number);
                return iM2;
            case org.objectweb.asm.w.f117752x /* 59 */:
                if (wireType != 2) {
                    return position;
                }
                int iJ2 = l.J(data, position, registers);
                int i14 = registers.f86887a;
                if (i14 == 0) {
                    unsafe.putObject(message, fieldOffset, "");
                } else {
                    if ((typeAndOffset & 536870912) != 0 && !t4.u(data, iJ2, iJ2 + i14)) {
                        throw InvalidProtocolBufferException.e();
                    }
                    unsafe.putObject(message, fieldOffset, new String(data, iJ2, i14, r1.f86999b));
                    iJ2 += i14;
                }
                unsafe.putInt(message, j10, number);
                return iJ2;
            case 60:
                if (wireType != 2) {
                    return position;
                }
                Object objR = R(message, number, bufferPosition);
                int iP = l.P(objR, u(bufferPosition), data, position, limit, registers);
                t0(message, number, bufferPosition, objR);
                return iP;
            case 61:
                if (wireType != 2) {
                    return position;
                }
                int iC = l.c(data, position, registers);
                unsafe.putObject(message, fieldOffset, registers.f86889c);
                unsafe.putInt(message, j10, number);
                return iC;
            case 63:
                if (wireType != 0) {
                    return position;
                }
                int iJ3 = l.J(data, position, registers);
                int i15 = registers.f86887a;
                r1.e eVarS = s(bufferPosition);
                if (eVarS != null && !eVarS.a(i15)) {
                    v(message).r(tag, Long.valueOf(i15));
                    return iJ3;
                }
                unsafe.putObject(message, fieldOffset, Integer.valueOf(i15));
                unsafe.putInt(message, j10, number);
                return iJ3;
            case 66:
                if (wireType != 0) {
                    return position;
                }
                int iJ4 = l.J(data, position, registers);
                unsafe.putObject(message, fieldOffset, Integer.valueOf(z.c(registers.f86887a)));
                unsafe.putInt(message, j10, number);
                return iJ4;
            case 67:
                if (wireType != 0) {
                    return position;
                }
                int iM3 = l.M(data, position, registers);
                unsafe.putObject(message, fieldOffset, Long.valueOf(z.d(registers.f86888b)));
                unsafe.putInt(message, j10, number);
                return iM3;
            case org.objectweb.asm.d0.f117360p /* 68 */:
                if (wireType == 3) {
                    Object objR2 = R(message, number, bufferPosition);
                    int iO = l.O(objR2, u(bufferPosition), data, position, limit, (tag & (-8)) | 4, registers);
                    t0(message, number, bufferPosition, objR2);
                    return iO;
                }
                break;
        }
        return position;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int f0(T message, byte[] data, int position, int limit, int tag, int number, int wireType, int bufferPosition, long typeAndOffset, int fieldType, long fieldOffset, l.b registers) throws IOException {
        int iK;
        Unsafe unsafe = G;
        r1.l lVarA2 = (r1.l) unsafe.getObject(message, fieldOffset);
        if (!lVarA2.b0()) {
            int size = lVarA2.size();
            lVarA2 = lVarA2.a2(size == 0 ? 10 : size * 2);
            unsafe.putObject(message, fieldOffset, lVarA2);
        }
        r1.l lVar = lVarA2;
        switch (fieldType) {
            case 18:
            case 35:
                if (wireType == 2) {
                    return l.t(data, position, lVar, registers);
                }
                if (wireType == 1) {
                    return l.f(tag, data, position, limit, lVar, registers);
                }
                return position;
            case 19:
            case 36:
                if (wireType == 2) {
                    return l.w(data, position, lVar, registers);
                }
                if (wireType == 5) {
                    return l.n(tag, data, position, limit, lVar, registers);
                }
                return position;
            case 20:
            case 21:
            case 37:
            case 38:
                if (wireType == 2) {
                    return l.A(data, position, lVar, registers);
                }
                if (wireType == 0) {
                    return l.N(tag, data, position, limit, lVar, registers);
                }
                return position;
            case 22:
            case 29:
            case 39:
            case 43:
                if (wireType == 2) {
                    return l.z(data, position, lVar, registers);
                }
                if (wireType == 0) {
                    return l.K(tag, data, position, limit, lVar, registers);
                }
                return position;
            case 23:
            case 32:
            case 40:
            case 46:
                if (wireType == 2) {
                    return l.v(data, position, lVar, registers);
                }
                if (wireType == 1) {
                    return l.l(tag, data, position, limit, lVar, registers);
                }
                return position;
            case 24:
            case 31:
            case 41:
            case 45:
                if (wireType == 2) {
                    return l.u(data, position, lVar, registers);
                }
                if (wireType == 5) {
                    return l.j(tag, data, position, limit, lVar, registers);
                }
                return position;
            case 25:
            case 42:
                if (wireType == 2) {
                    return l.s(data, position, lVar, registers);
                }
                if (wireType == 0) {
                    return l.b(tag, data, position, limit, lVar, registers);
                }
                return position;
            case 26:
                if (wireType == 2) {
                    return (typeAndOffset & 536870912) == 0 ? l.E(tag, data, position, limit, lVar, registers) : l.F(tag, data, position, limit, lVar, registers);
                }
                return position;
            case 27:
                if (wireType == 2) {
                    return l.r(u(bufferPosition), tag, data, position, limit, lVar, registers);
                }
                return position;
            case 28:
                if (wireType == 2) {
                    return l.d(tag, data, position, limit, lVar, registers);
                }
                return position;
            case 30:
            case 44:
                if (wireType != 2) {
                    if (wireType == 0) {
                        iK = l.K(tag, data, position, limit, lVar, registers);
                    }
                    return position;
                }
                iK = l.z(data, position, lVar, registers);
                q3.C(message, number, lVar, s(bufferPosition), null, this.f87042o);
                return iK;
            case 33:
            case 47:
                if (wireType == 2) {
                    return l.x(data, position, lVar, registers);
                }
                if (wireType == 0) {
                    return l.B(tag, data, position, limit, lVar, registers);
                }
                return position;
            case 34:
            case 48:
                if (wireType == 2) {
                    return l.y(data, position, lVar, registers);
                }
                if (wireType == 0) {
                    return l.C(tag, data, position, limit, lVar, registers);
                }
                return position;
            case 49:
                if (wireType == 3) {
                    return l.p(u(bufferPosition), tag, data, position, limit, lVar, registers);
                }
                return position;
            default:
                return position;
        }
    }

    private int g0(final int number) {
        if (number < this.f87030c || number > this.f87031d) {
            return -1;
        }
        return q0(number, 0);
    }

    private int h0(final int number, final int min) {
        if (number < this.f87030c || number > this.f87031d) {
            return -1;
        }
        return q0(number, min);
    }

    private boolean i(T message, T other, int pos) {
        return A(message, pos) == A(other, pos);
    }

    private int i0(int pos) {
        return this.f87028a[pos + 2];
    }

    private static <T> boolean j(T message, long offset) {
        return s4.w(message, offset);
    }

    private <E> void j0(Object message, long offset, m3 reader, o3<E> schema, u0 extensionRegistry) throws IOException {
        reader.T(this.f87041n.c(message, offset), schema, extensionRegistry);
    }

    private static void k(Object message) {
        if (!G(message)) {
            throw new IllegalArgumentException(androidx.compose.runtime.d0.a("Mutating immutable message: ", message));
        }
    }

    private <E> void k0(Object message, int typeAndOffset, m3 reader, o3<E> schema, u0 extensionRegistry) throws IOException {
        reader.N(this.f87041n.c(message, typeAndOffset & 1048575), schema, extensionRegistry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int l(byte[] data, int position, int limit, h2.b<K, V> metadata, Map<K, V> target, l.b registers) throws IOException {
        int iJ = l.J(data, position, registers);
        int i10 = registers.f86887a;
        if (i10 < 0 || i10 > limit - iJ) {
            throw InvalidProtocolBufferException.n();
        }
        int i11 = iJ + i10;
        Object obj = metadata.f86847b;
        Object obj2 = metadata.f86849d;
        while (iJ < i11) {
            int I = iJ + 1;
            int i12 = data[iJ];
            if (i12 < 0) {
                I = l.I(i12, data, I, registers);
                i12 = registers.f86887a;
            }
            int i13 = I;
            int i14 = i12 >>> 3;
            int i15 = i12 & 7;
            if (i14 != 1) {
                if (i14 == 2 && i15 == metadata.f86848c.b()) {
                    iJ = m(data, i13, limit, metadata.f86848c, metadata.f86849d.getClass(), registers);
                    obj2 = registers.f86889c;
                } else {
                    iJ = l.R(i12, data, i13, limit, registers);
                }
            } else if (i15 == metadata.f86846a.b()) {
                iJ = m(data, i13, limit, metadata.f86846a, null, registers);
                obj = registers.f86889c;
            } else {
                iJ = l.R(i12, data, i13, limit, registers);
            }
        }
        if (iJ != i11) {
            throw InvalidProtocolBufferException.i();
        }
        target.put(obj, obj2);
        return i11;
    }

    private void l0(Object message, int typeAndOffset, m3 reader) throws IOException {
        if (z(typeAndOffset)) {
            s4.t0(message, typeAndOffset & 1048575, reader.I());
        } else if (this.f87034g) {
            s4.t0(message, typeAndOffset & 1048575, reader.G());
        } else {
            s4.t0(message, typeAndOffset & 1048575, reader.g());
        }
    }

    private int m(byte[] data, int position, int limit, w4.b fieldType, Class<?> messageType, l.b registers) throws IOException {
        switch (a.f87045a[fieldType.ordinal()]) {
            case 1:
                int iM = l.M(data, position, registers);
                registers.f86889c = Boolean.valueOf(registers.f86888b != 0);
                return iM;
            case 2:
                return l.c(data, position, registers);
            case 3:
                registers.f86889c = Double.valueOf(l.e(data, position));
                return position + 8;
            case 4:
            case 5:
                registers.f86889c = Integer.valueOf(l.i(data, position));
                return position + 4;
            case 6:
            case 7:
                registers.f86889c = Long.valueOf(l.k(data, position));
                return position + 8;
            case 8:
                registers.f86889c = Float.valueOf(l.m(data, position));
                return position + 4;
            case 9:
            case 10:
            case 11:
                int iJ = l.J(data, position, registers);
                registers.f86889c = Integer.valueOf(registers.f86887a);
                return iJ;
            case 12:
            case 13:
                int iM2 = l.M(data, position, registers);
                registers.f86889c = Long.valueOf(registers.f86888b);
                return iM2;
            case 14:
                return l.q(i3.a().i(messageType), data, position, limit, registers);
            case 15:
                int iJ2 = l.J(data, position, registers);
                registers.f86889c = Integer.valueOf(z.c(registers.f86887a));
                return iJ2;
            case 16:
                int iM3 = l.M(data, position, registers);
                registers.f86889c = Long.valueOf(z.d(registers.f86888b));
                return iM3;
            case 17:
                return l.G(data, position, registers);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private void m0(Object message, int typeAndOffset, m3 reader) throws IOException {
        if (z(typeAndOffset)) {
            reader.A(this.f87041n.c(message, typeAndOffset & 1048575));
        } else {
            reader.n(this.f87041n.c(message, typeAndOffset & 1048575));
        }
    }

    private static <T> double n(T message, long offset) {
        return s4.F(message, offset);
    }

    private static Field n0(Class<?> messageClass, String fieldName) {
        try {
            return messageClass.getDeclaredField(fieldName);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = messageClass.getDeclaredFields();
            for (Field field : declaredFields) {
                if (fieldName.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbA = androidx.appcompat.view.g.a("Field ", fieldName, " for ");
            androidx.datastore.preferences.protobuf.m2.a(messageClass, sbA, " not found. Known fields are ");
            sbA.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbA.toString());
        }
    }

    private boolean o(T message, T other, int pos) {
        int iV0 = v0(pos);
        long j10 = 1048575 & iV0;
        switch (u0(iV0)) {
            case 0:
                if (!i(message, other, pos) || Double.doubleToLongBits(s4.F(message, j10)) != Double.doubleToLongBits(s4.F(other, j10))) {
                }
                break;
            case 1:
                if (!i(message, other, pos) || Float.floatToIntBits(s4.H(message, j10)) != Float.floatToIntBits(s4.H(other, j10))) {
                }
                break;
            case 2:
                if (!i(message, other, pos) || s4.N(message, j10) != s4.N(other, j10)) {
                }
                break;
            case 3:
                if (!i(message, other, pos) || s4.N(message, j10) != s4.N(other, j10)) {
                }
                break;
            case 4:
                if (!i(message, other, pos) || s4.K(message, j10) != s4.K(other, j10)) {
                }
                break;
            case 5:
                if (!i(message, other, pos) || s4.N(message, j10) != s4.N(other, j10)) {
                }
                break;
            case 6:
                if (!i(message, other, pos) || s4.K(message, j10) != s4.K(other, j10)) {
                }
                break;
            case 7:
                if (!i(message, other, pos) || s4.w(message, j10) != s4.w(other, j10)) {
                }
                break;
            case 8:
                if (!i(message, other, pos) || !q3.L(s4.Q(message, j10), s4.Q(other, j10))) {
                }
                break;
            case 9:
                if (!i(message, other, pos) || !q3.L(s4.Q(message, j10), s4.Q(other, j10))) {
                }
                break;
            case 10:
                if (!i(message, other, pos) || !q3.L(s4.Q(message, j10), s4.Q(other, j10))) {
                }
                break;
            case 11:
                if (!i(message, other, pos) || s4.K(message, j10) != s4.K(other, j10)) {
                }
                break;
            case 12:
                if (!i(message, other, pos) || s4.K(message, j10) != s4.K(other, j10)) {
                }
                break;
            case 13:
                if (!i(message, other, pos) || s4.K(message, j10) != s4.K(other, j10)) {
                }
                break;
            case 14:
                if (!i(message, other, pos) || s4.N(message, j10) != s4.N(other, j10)) {
                }
                break;
            case 15:
                if (!i(message, other, pos) || s4.K(message, j10) != s4.K(other, j10)) {
                }
                break;
            case 16:
                if (!i(message, other, pos) || s4.N(message, j10) != s4.N(other, j10)) {
                }
                break;
            case 17:
                if (!i(message, other, pos) || !q3.L(s4.Q(message, j10), s4.Q(other, j10))) {
                }
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case org.objectweb.asm.w.f117752x /* 59 */:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case org.objectweb.asm.d0.f117360p /* 68 */:
                if (!H(message, other, pos) || !q3.L(s4.Q(message, j10), s4.Q(other, j10))) {
                }
                break;
        }
        return true;
    }

    private void o0(T message, int pos) {
        int iI0 = i0(pos);
        long j10 = 1048575 & iI0;
        if (j10 == 1048575) {
            return;
        }
        s4.o0(message, j10, (1 << (iI0 >>> 20)) | s4.K(message, j10));
    }

    private <UT, UB> UB p(Object obj, int i10, UB ub2, n4<UT, UB> n4Var, Object obj2) {
        r1.e eVarS;
        int i11 = this.f87028a[i10];
        Object objQ = s4.Q(obj, v0(i10) & 1048575);
        return (objQ == null || (eVarS = s(i10)) == null) ? ub2 : (UB) q(i10, i11, this.f87044q.e(objQ), eVarS, ub2, n4Var, obj2);
    }

    private void p0(T message, int fieldNumber, int pos) {
        s4.o0(message, i0(pos) & 1048575, fieldNumber);
    }

    private <K, V, UT, UB> UB q(int i10, int i11, Map<K, V> map, r1.e eVar, UB ub2, n4<UT, UB> n4Var, Object obj) {
        h2.b<?, ?> bVarB = this.f87044q.b(t(i10));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = n4Var.f(obj);
                }
                u.h hVarA0 = u.a0(h2.b(bVarB, next.getKey(), next.getValue()));
                try {
                    h2.l(hVarA0.b(), bVarB, next.getKey(), next.getValue());
                    n4Var.d(ub2, i11, hVarA0.a());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    private int q0(final int number, int min) {
        int length = (this.f87028a.length / 3) - 1;
        while (min <= length) {
            int i10 = (length + min) >>> 1;
            int i11 = i10 * 3;
            int i12 = this.f87028a[i11];
            if (number == i12) {
                return i11;
            }
            if (number < i12) {
                length = i10 - 1;
            } else {
                min = i10 + 1;
            }
        }
        return -1;
    }

    private static <T> float r(T message, long offset) {
        return s4.H(message, offset);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void r0(z0 fi, int[] buffer, int bufferIndex, Object[] objects) {
        int iZ;
        int iId;
        long jZ;
        int iZ2;
        int iNumberOfTrailingZeros;
        c3 c3VarS = fi.s();
        if (c3VarS == null) {
            f1 f1VarW = fi.w();
            iZ = (int) s4.Z(fi.n());
            iId = f1VarW.id();
            if (!f1VarW.e() && !f1VarW.f()) {
                Field fieldU = fi.u();
                iZ2 = fieldU == null ? 1048575 : (int) s4.Z(fieldU);
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(fi.v());
            } else if (fi.l() == null) {
                iZ2 = 0;
                iNumberOfTrailingZeros = 0;
            } else {
                jZ = s4.Z(fi.l());
            }
            buffer[bufferIndex] = fi.o();
            buffer[bufferIndex + 1] = (fi.z() ? 268435456 : 0) | (!fi.x() ? 536870912 : 0) | (iId << 20) | iZ;
            buffer[bufferIndex + 2] = iZ2 | (iNumberOfTrailingZeros << 20);
            Class<?> clsR = fi.r();
            if (fi.q() != null) {
                if (clsR != null) {
                    objects[androidx.datastore.preferences.protobuf.n2.a(bufferIndex, 3, 2, 1)] = clsR;
                    return;
                } else {
                    if (fi.m() != null) {
                        objects[androidx.datastore.preferences.protobuf.n2.a(bufferIndex, 3, 2, 1)] = fi.m();
                        return;
                    }
                    return;
                }
            }
            int i10 = (bufferIndex / 3) * 2;
            objects[i10] = fi.q();
            if (clsR != null) {
                objects[i10 + 1] = clsR;
                return;
            } else {
                if (fi.m() != null) {
                    objects[i10 + 1] = fi.m();
                    return;
                }
                return;
            }
        }
        iId = fi.w().id() + 51;
        iZ = (int) s4.Z(c3VarS.c());
        jZ = s4.Z(c3VarS.a());
        iZ2 = (int) jZ;
        iNumberOfTrailingZeros = 0;
        buffer[bufferIndex] = fi.o();
        if (!fi.x()) {
        }
        buffer[bufferIndex + 1] = (fi.z() ? 268435456 : 0) | (!fi.x() ? 536870912 : 0) | (iId << 20) | iZ;
        buffer[bufferIndex + 2] = iZ2 | (iNumberOfTrailingZeros << 20);
        Class<?> clsR2 = fi.r();
        if (fi.q() != null) {
        }
    }

    private r1.e s(int pos) {
        return (r1.e) this.f87029b[androidx.datastore.preferences.protobuf.n2.a(pos, 3, 2, 1)];
    }

    private void s0(T message, int pos, Object field) {
        G.putObject(message, v0(pos) & 1048575, field);
        o0(message, pos);
    }

    private Object t(int pos) {
        return this.f87029b[(pos / 3) * 2];
    }

    private void t0(T message, int fieldNumber, int pos, Object field) {
        G.putObject(message, v0(pos) & 1048575, field);
        p0(message, fieldNumber, pos);
    }

    private o3 u(int pos) {
        int i10 = (pos / 3) * 2;
        o3 o3Var = (o3) this.f87029b[i10];
        if (o3Var != null) {
            return o3Var;
        }
        o3<T> o3VarI = i3.a().i((Class) this.f87029b[i10 + 1]);
        this.f87029b[i10] = o3VarI;
        return o3VarI;
    }

    private static int u0(int value) {
        return (value & f87022u) >>> 20;
    }

    static o4 v(Object message) {
        k1 k1Var = (k1) message;
        o4 o4Var = k1Var.unknownFields;
        if (o4Var != o4.c()) {
            return o4Var;
        }
        o4 o4VarO = o4.o();
        k1Var.unknownFields = o4VarO;
        return o4VarO;
    }

    private int v0(int pos) {
        return this.f87028a[pos + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void w0(T message, y4 writer) throws IOException {
        Map.Entry<?, ?> entry;
        Iterator it;
        boolean z10;
        Map.Entry<?, ?> entry2;
        int i10;
        int i11;
        int i12;
        boolean z11;
        r2<T> r2Var = this;
        if (r2Var.f87033f) {
            e1<T> e1VarC = r2Var.f87043p.c(message);
            if (e1VarC.C()) {
                entry = null;
                it = null;
            } else {
                Iterator itI = e1VarC.I();
                entry = (Map.Entry) itI.next();
                it = itI;
            }
        }
        int length = r2Var.f87028a.length;
        Unsafe unsafe = G;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int iV0 = r2Var.v0(i14);
            int i16 = r2Var.f87028a[i14];
            int iU0 = u0(iV0);
            if (iU0 <= 17) {
                int i17 = r2Var.f87028a[i14 + 2];
                z10 = true;
                int i18 = i17 & 1048575;
                if (i18 != i13) {
                    i15 = i18 == 1048575 ? 0 : unsafe.getInt(message, i18);
                    i13 = i18;
                }
                int i19 = 1 << (i17 >>> 20);
                entry2 = entry;
                i10 = i13;
                i11 = i15;
                i12 = i19;
            } else {
                z10 = true;
                entry2 = entry;
                i10 = i13;
                i11 = i15;
                i12 = 0;
            }
            while (entry2 != null && r2Var.f87043p.a(entry2) <= i16) {
                r2Var.f87043p.j(writer, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j10 = iV0 & 1048575;
            switch (iU0) {
                case 0:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.B(i16, s4.F(message, j10));
                    }
                    break;
                case 1:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.J(i16, s4.H(message, j10));
                    }
                    r2Var = this;
                    break;
                case 2:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.F(i16, unsafe.getLong(message, j10));
                    }
                    r2Var = this;
                    break;
                case 3:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.f(i16, unsafe.getLong(message, j10));
                    }
                    r2Var = this;
                    break;
                case 4:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.h(i16, unsafe.getInt(message, j10));
                    }
                    r2Var = this;
                    break;
                case 5:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.n(i16, unsafe.getLong(message, j10));
                    }
                    r2Var = this;
                    break;
                case 6:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.c(i16, unsafe.getInt(message, j10));
                    }
                    r2Var = this;
                    break;
                case 7:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.p(i16, s4.w(message, j10));
                    }
                    r2Var = this;
                    break;
                case 8:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        r2Var.z0(i16, unsafe.getObject(message, j10), writer);
                    }
                    break;
                case 9:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.Q(i16, unsafe.getObject(message, j10), r2Var.u(i14));
                    }
                    break;
                case 10:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.S(i16, (u) unsafe.getObject(message, j10));
                    }
                    r2Var = this;
                    break;
                case 11:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.l(i16, unsafe.getInt(message, j10));
                    }
                    r2Var = this;
                    break;
                case 12:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.K(i16, unsafe.getInt(message, j10));
                    }
                    r2Var = this;
                    break;
                case 13:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.q(i16, unsafe.getInt(message, j10));
                    }
                    r2Var = this;
                    break;
                case 14:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.y(i16, unsafe.getLong(message, j10));
                    }
                    r2Var = this;
                    break;
                case 15:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.M(i16, unsafe.getInt(message, j10));
                    }
                    r2Var = this;
                    break;
                case 16:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.k(i16, unsafe.getLong(message, j10));
                    }
                    r2Var = this;
                    break;
                case 17:
                    if (r2Var.B(message, i14, i10, i11, i12)) {
                        writer.O(i16, unsafe.getObject(message, j10), r2Var.u(i14));
                    }
                    break;
                case 18:
                    q3.X(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 19:
                    q3.f0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 20:
                    q3.l0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 21:
                    q3.E0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 22:
                    q3.j0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 23:
                    q3.d0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 24:
                    q3.b0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 25:
                    q3.T(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 26:
                    q3.A0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer);
                    break;
                case 27:
                    q3.p0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, r2Var.u(i14));
                    break;
                case 28:
                    q3.V(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer);
                    break;
                case 29:
                    z11 = false;
                    q3.C0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 30:
                    z11 = false;
                    q3.Z(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 31:
                    z11 = false;
                    q3.r0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 32:
                    z11 = false;
                    q3.t0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 33:
                    z11 = false;
                    q3.v0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 34:
                    z11 = false;
                    q3.x0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, false);
                    break;
                case 35:
                    q3.X(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 36:
                    q3.f0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 37:
                    q3.l0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 38:
                    q3.E0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 39:
                    q3.j0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 40:
                    q3.d0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 41:
                    q3.b0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 42:
                    q3.T(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 43:
                    q3.C0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 44:
                    q3.Z(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 45:
                    q3.r0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 46:
                    q3.t0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 47:
                    q3.v0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 48:
                    q3.x0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, z10);
                    break;
                case 49:
                    q3.h0(r2Var.f87028a[i14], (List) unsafe.getObject(message, j10), writer, r2Var.u(i14));
                    break;
                case 50:
                    r2Var.y0(writer, i16, unsafe.getObject(message, j10), i14);
                    break;
                case 51:
                    if (r2Var.I(message, i16, i14)) {
                        writer.B(i16, Y(message, j10));
                    }
                    break;
                case 52:
                    if (r2Var.I(message, i16, i14)) {
                        writer.J(i16, Z(message, j10));
                    }
                    break;
                case 53:
                    if (r2Var.I(message, i16, i14)) {
                        writer.F(i16, b0(message, j10));
                    }
                    break;
                case 54:
                    if (r2Var.I(message, i16, i14)) {
                        writer.f(i16, b0(message, j10));
                    }
                    break;
                case 55:
                    if (r2Var.I(message, i16, i14)) {
                        writer.h(i16, a0(message, j10));
                    }
                    break;
                case 56:
                    if (r2Var.I(message, i16, i14)) {
                        writer.n(i16, b0(message, j10));
                    }
                    break;
                case 57:
                    if (r2Var.I(message, i16, i14)) {
                        writer.c(i16, a0(message, j10));
                    }
                    break;
                case 58:
                    if (r2Var.I(message, i16, i14)) {
                        writer.p(i16, X(message, j10));
                    }
                    break;
                case org.objectweb.asm.w.f117752x /* 59 */:
                    if (r2Var.I(message, i16, i14)) {
                        r2Var.z0(i16, unsafe.getObject(message, j10), writer);
                    }
                    break;
                case 60:
                    if (r2Var.I(message, i16, i14)) {
                        writer.Q(i16, unsafe.getObject(message, j10), r2Var.u(i14));
                    }
                    break;
                case 61:
                    if (r2Var.I(message, i16, i14)) {
                        writer.S(i16, (u) unsafe.getObject(message, j10));
                    }
                    break;
                case 62:
                    if (r2Var.I(message, i16, i14)) {
                        writer.l(i16, a0(message, j10));
                    }
                    break;
                case 63:
                    if (r2Var.I(message, i16, i14)) {
                        writer.K(i16, a0(message, j10));
                    }
                    break;
                case 64:
                    if (r2Var.I(message, i16, i14)) {
                        writer.q(i16, a0(message, j10));
                    }
                    break;
                case 65:
                    if (r2Var.I(message, i16, i14)) {
                        writer.y(i16, b0(message, j10));
                    }
                    break;
                case 66:
                    if (r2Var.I(message, i16, i14)) {
                        writer.M(i16, a0(message, j10));
                    }
                    break;
                case 67:
                    if (r2Var.I(message, i16, i14)) {
                        writer.k(i16, b0(message, j10));
                    }
                    break;
                case org.objectweb.asm.d0.f117360p /* 68 */:
                    if (r2Var.I(message, i16, i14)) {
                        writer.O(i16, unsafe.getObject(message, j10), r2Var.u(i14));
                    }
                    break;
            }
            i14 += 3;
            i15 = i11;
            i13 = i10;
            entry = entry2;
        }
        while (entry != null) {
            r2Var.f87043p.j(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        r2Var.A0(r2Var.f87042o, message, writer);
    }

    private <UT, UB> int x(n4<UT, UB> schema, T message) {
        return schema.h(schema.g(message));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void x0(T message, y4 writer) throws IOException {
        Iterator itR;
        Map.Entry<?, ?> entry;
        A0(this.f87042o, message, writer);
        if (this.f87033f) {
            e1<T> e1VarC = this.f87043p.c(message);
            if (e1VarC.C()) {
                itR = null;
                entry = null;
            } else {
                itR = e1VarC.r();
                entry = (Map.Entry) itR.next();
            }
        }
        for (int length = this.f87028a.length - 3; length >= 0; length -= 3) {
            int iV0 = v0(length);
            int i10 = this.f87028a[length];
            while (entry != null && this.f87043p.a(entry) > i10) {
                this.f87043p.j(writer, entry);
                entry = itR.hasNext() ? (Map.Entry) itR.next() : null;
            }
            switch (u0(iV0)) {
                case 0:
                    if (A(message, length)) {
                        writer.B(i10, s4.F(message, iV0 & 1048575));
                    }
                    break;
                case 1:
                    if (A(message, length)) {
                        writer.J(i10, s4.H(message, iV0 & 1048575));
                    }
                    break;
                case 2:
                    if (A(message, length)) {
                        writer.F(i10, s4.N(message, iV0 & 1048575));
                    }
                    break;
                case 3:
                    if (A(message, length)) {
                        writer.f(i10, s4.N(message, iV0 & 1048575));
                    }
                    break;
                case 4:
                    if (A(message, length)) {
                        writer.h(i10, s4.K(message, iV0 & 1048575));
                    }
                    break;
                case 5:
                    if (A(message, length)) {
                        writer.n(i10, s4.N(message, iV0 & 1048575));
                    }
                    break;
                case 6:
                    if (A(message, length)) {
                        writer.c(i10, s4.K(message, iV0 & 1048575));
                    }
                    break;
                case 7:
                    if (A(message, length)) {
                        writer.p(i10, s4.w(message, iV0 & 1048575));
                    }
                    break;
                case 8:
                    if (A(message, length)) {
                        z0(i10, s4.Q(message, iV0 & 1048575), writer);
                    }
                    break;
                case 9:
                    if (A(message, length)) {
                        writer.Q(i10, s4.Q(message, iV0 & 1048575), u(length));
                    }
                    break;
                case 10:
                    if (A(message, length)) {
                        writer.S(i10, (u) s4.Q(message, iV0 & 1048575));
                    }
                    break;
                case 11:
                    if (A(message, length)) {
                        writer.l(i10, s4.K(message, iV0 & 1048575));
                    }
                    break;
                case 12:
                    if (A(message, length)) {
                        writer.K(i10, s4.K(message, iV0 & 1048575));
                    }
                    break;
                case 13:
                    if (A(message, length)) {
                        writer.q(i10, s4.K(message, iV0 & 1048575));
                    }
                    break;
                case 14:
                    if (A(message, length)) {
                        writer.y(i10, s4.N(message, iV0 & 1048575));
                    }
                    break;
                case 15:
                    if (A(message, length)) {
                        writer.M(i10, s4.K(message, iV0 & 1048575));
                    }
                    break;
                case 16:
                    if (A(message, length)) {
                        writer.k(i10, s4.N(message, iV0 & 1048575));
                    }
                    break;
                case 17:
                    if (A(message, length)) {
                        writer.O(i10, s4.Q(message, iV0 & 1048575), u(length));
                    }
                    break;
                case 18:
                    q3.X(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 19:
                    q3.f0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 20:
                    q3.l0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 21:
                    q3.E0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 22:
                    q3.j0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 23:
                    q3.d0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 24:
                    q3.b0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 25:
                    q3.T(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 26:
                    q3.A0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer);
                    break;
                case 27:
                    q3.p0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, u(length));
                    break;
                case 28:
                    q3.V(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer);
                    break;
                case 29:
                    q3.C0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 30:
                    q3.Z(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 31:
                    q3.r0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 32:
                    q3.t0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 33:
                    q3.v0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 34:
                    q3.x0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, false);
                    break;
                case 35:
                    q3.X(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 36:
                    q3.f0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 37:
                    q3.l0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 38:
                    q3.E0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 39:
                    q3.j0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 40:
                    q3.d0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 41:
                    q3.b0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 42:
                    q3.T(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 43:
                    q3.C0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 44:
                    q3.Z(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 45:
                    q3.r0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 46:
                    q3.t0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 47:
                    q3.v0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 48:
                    q3.x0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, true);
                    break;
                case 49:
                    q3.h0(this.f87028a[length], (List) s4.Q(message, iV0 & 1048575), writer, u(length));
                    break;
                case 50:
                    y0(writer, i10, s4.Q(message, iV0 & 1048575), length);
                    break;
                case 51:
                    if (I(message, i10, length)) {
                        writer.B(i10, Y(message, iV0 & 1048575));
                    }
                    break;
                case 52:
                    if (I(message, i10, length)) {
                        writer.J(i10, Z(message, iV0 & 1048575));
                    }
                    break;
                case 53:
                    if (I(message, i10, length)) {
                        writer.F(i10, b0(message, iV0 & 1048575));
                    }
                    break;
                case 54:
                    if (I(message, i10, length)) {
                        writer.f(i10, b0(message, iV0 & 1048575));
                    }
                    break;
                case 55:
                    if (I(message, i10, length)) {
                        writer.h(i10, a0(message, iV0 & 1048575));
                    }
                    break;
                case 56:
                    if (I(message, i10, length)) {
                        writer.n(i10, b0(message, iV0 & 1048575));
                    }
                    break;
                case 57:
                    if (I(message, i10, length)) {
                        writer.c(i10, a0(message, iV0 & 1048575));
                    }
                    break;
                case 58:
                    if (I(message, i10, length)) {
                        writer.p(i10, X(message, iV0 & 1048575));
                    }
                    break;
                case org.objectweb.asm.w.f117752x /* 59 */:
                    if (I(message, i10, length)) {
                        z0(i10, s4.Q(message, iV0 & 1048575), writer);
                    }
                    break;
                case 60:
                    if (I(message, i10, length)) {
                        writer.Q(i10, s4.Q(message, iV0 & 1048575), u(length));
                    }
                    break;
                case 61:
                    if (I(message, i10, length)) {
                        writer.S(i10, (u) s4.Q(message, iV0 & 1048575));
                    }
                    break;
                case 62:
                    if (I(message, i10, length)) {
                        writer.l(i10, a0(message, iV0 & 1048575));
                    }
                    break;
                case 63:
                    if (I(message, i10, length)) {
                        writer.K(i10, a0(message, iV0 & 1048575));
                    }
                    break;
                case 64:
                    if (I(message, i10, length)) {
                        writer.q(i10, a0(message, iV0 & 1048575));
                    }
                    break;
                case 65:
                    if (I(message, i10, length)) {
                        writer.y(i10, b0(message, iV0 & 1048575));
                    }
                    break;
                case 66:
                    if (I(message, i10, length)) {
                        writer.M(i10, a0(message, iV0 & 1048575));
                    }
                    break;
                case 67:
                    if (I(message, i10, length)) {
                        writer.k(i10, b0(message, iV0 & 1048575));
                    }
                    break;
                case org.objectweb.asm.d0.f117360p /* 68 */:
                    if (I(message, i10, length)) {
                        writer.O(i10, s4.Q(message, iV0 & 1048575), u(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f87043p.j(writer, entry);
            entry = itR.hasNext() ? (Map.Entry) itR.next() : null;
        }
    }

    private static <T> int y(T message, long offset) {
        return s4.K(message, offset);
    }

    private <K, V> void y0(y4 writer, int number, Object mapField, int pos) throws IOException {
        if (mapField != null) {
            writer.N(number, this.f87044q.b(t(pos)), this.f87044q.g(mapField));
        }
    }

    private static boolean z(int value) {
        return (value & 536870912) != 0;
    }

    private void z0(int fieldNumber, Object value, y4 writer) throws IOException {
        if (value instanceof String) {
            writer.e(fieldNumber, (String) value);
        } else {
            writer.S(fieldNumber, (u) value);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public void a(T message, T other) {
        k(message);
        other.getClass();
        for (int i10 = 0; i10 < this.f87028a.length; i10 += 3) {
            P(message, other, i10);
        }
        q3.J(this.f87042o, message, other);
        if (this.f87033f) {
            q3.H(this.f87043p, message, other);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    @Override // com.google.crypto.tink.shaded.protobuf.o3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(T message) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.f87038k) {
            int i15 = this.f87037j[i13];
            int i16 = this.f87028a[i15];
            int iV0 = v0(i15);
            int i17 = this.f87028a[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i12) {
                if (i18 != 1048575) {
                    i14 = G.getInt(message, i18);
                }
                i11 = i14;
                i10 = i18;
            } else {
                i10 = i12;
                i11 = i14;
            }
            T t10 = message;
            if (J(iV0) && !B(t10, i15, i10, i11, i19)) {
                return false;
            }
            int iU0 = u0(iV0);
            if (iU0 == 9 || iU0 == 17) {
                if (B(t10, i15, i10, i11, i19) && !C(t10, iV0, u(i15))) {
                    return false;
                }
            } else if (iU0 == 27) {
                if (!E(t10, iV0, i15)) {
                    return false;
                }
            } else if (iU0 == 60 || iU0 == 68) {
                if (I(t10, i16, i15) && !C(t10, iV0, u(i15))) {
                    return false;
                }
            } else if (iU0 != 49) {
                if (iU0 == 50 && !F(t10, iV0, i15)) {
                    return false;
                }
            }
            i13++;
            message = t10;
            i12 = i10;
            i14 = i11;
        }
        return !this.f87033f || this.f87043p.c(message).E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    @Override // com.google.crypto.tink.shaded.protobuf.o3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(T message) {
        if (G(message)) {
            if (message instanceof k1) {
                k1 k1Var = (k1) message;
                k1Var.N6();
                k1Var.K6();
                k1Var.f9();
            }
            int length = this.f87028a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iV0 = v0(i10);
                long j10 = 1048575 & iV0;
                int iU0 = u0(iV0);
                if (iU0 != 9) {
                    if (iU0 != 60 && iU0 != 68) {
                        switch (iU0) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.f87041n.b(message, j10);
                                break;
                            case 50:
                                Unsafe unsafe = G;
                                Object object = unsafe.getObject(message, j10);
                                if (object != null) {
                                    unsafe.putObject(message, j10, this.f87044q.c(object));
                                }
                                break;
                        }
                    } else if (I(message, this.f87028a[i10], i10)) {
                        u(i10).c(G.getObject(message, j10));
                    }
                } else if (A(message, i10)) {
                    u(i10).c(G.getObject(message, j10));
                }
            }
            this.f87042o.j(message);
            if (this.f87033f) {
                this.f87043p.f(message);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0554 A[PHI: r0 r1
      0x0554: PHI (r0v2 com.google.crypto.tink.shaded.protobuf.r2<T>) = 
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v26 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v32 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
      (r0v1 com.google.crypto.tink.shaded.protobuf.r2<T>)
     binds: [B:21:0x0056, B:248:0x054a, B:217:0x04ab, B:203:0x0462, B:195:0x043b, B:188:0x0414, B:165:0x032b, B:159:0x030d, B:153:0x02ef, B:147:0x02d1, B:141:0x02b3, B:135:0x0295, B:129:0x0277, B:123:0x0259, B:117:0x023b, B:111:0x021e, B:105:0x0201, B:99:0x01e4, B:93:0x01c7, B:86:0x01a5, B:81:0x0171, B:78:0x0165, B:75:0x0155, B:72:0x0145, B:69:0x0135, B:66:0x0129, B:63:0x011d, B:60:0x0110, B:53:0x00f0, B:50:0x00dd, B:47:0x00cc, B:44:0x00bd, B:41:0x00ae, B:38:0x00a3, B:35:0x0098, B:32:0x0089, B:28:0x0077, B:24:0x005f] A[DONT_GENERATE, DONT_INLINE]
      0x0554: PHI (r1v4 T) = 
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v5 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
      (r1v1 T)
     binds: [B:21:0x0056, B:248:0x054a, B:217:0x04ab, B:203:0x0462, B:195:0x043b, B:188:0x0414, B:165:0x032b, B:159:0x030d, B:153:0x02ef, B:147:0x02d1, B:141:0x02b3, B:135:0x0295, B:129:0x0277, B:123:0x0259, B:117:0x023b, B:111:0x021e, B:105:0x0201, B:99:0x01e4, B:93:0x01c7, B:86:0x01a5, B:81:0x0171, B:78:0x0165, B:75:0x0155, B:72:0x0145, B:69:0x0135, B:66:0x0129, B:63:0x011d, B:60:0x0110, B:53:0x00f0, B:50:0x00dd, B:47:0x00cc, B:44:0x00bd, B:41:0x00ae, B:38:0x00a3, B:35:0x0098, B:32:0x0089, B:28:0x0077, B:24:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.crypto.tink.shaded.protobuf.o3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int d(T message) {
        int i10;
        int iI0;
        int iQ0;
        int iY0;
        int iP;
        int i11;
        int iX0;
        int iZ0;
        r2<T> r2Var = this;
        T t10 = message;
        Unsafe unsafe = G;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int iG0 = 0;
        int i15 = 1048575;
        while (i13 < r2Var.f87028a.length) {
            int iV0 = r2Var.v0(i13);
            int iU0 = u0(iV0);
            int[] iArr = r2Var.f87028a;
            int i16 = iArr[i13];
            int i17 = iArr[i13 + 2];
            int i18 = i17 & i12;
            if (iU0 <= 17) {
                if (i18 != i15) {
                    i14 = i18 == i12 ? 0 : unsafe.getInt(t10, i18);
                    i15 = i18;
                }
                i10 = 1 << (i17 >>> 20);
            } else {
                i10 = 0;
            }
            int i19 = iG0;
            long j10 = iV0 & i12;
            if (iU0 < f1.DOUBLE_LIST_PACKED.id() || iU0 > f1.SINT64_LIST_PACKED.id()) {
                i18 = 0;
            }
            switch (iU0) {
                case 0:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iI0 = CodedOutputStream.i0(i16, 0.0d);
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 1:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iQ0 = CodedOutputStream.q0(i16, 0.0f);
                        iG0 = iQ0 + i19;
                        r2Var = this;
                        t10 = message;
                    }
                    r2Var = this;
                    t10 = message;
                    iG0 = i19;
                    break;
                case 2:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iY0 = CodedOutputStream.y0(i16, unsafe.getLong(t10, j10));
                        iG0 = iY0 + i19;
                        r2Var = this;
                    }
                    r2Var = this;
                    iG0 = i19;
                    break;
                case 3:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iY0 = CodedOutputStream.a1(i16, unsafe.getLong(t10, j10));
                        iG0 = iY0 + i19;
                        r2Var = this;
                    }
                    r2Var = this;
                    iG0 = i19;
                    break;
                case 4:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iY0 = CodedOutputStream.w0(i16, unsafe.getInt(t10, j10));
                        iG0 = iY0 + i19;
                        r2Var = this;
                    }
                    r2Var = this;
                    iG0 = i19;
                    break;
                case 5:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iQ0 = CodedOutputStream.o0(i16, 0L);
                        iG0 = iQ0 + i19;
                        r2Var = this;
                        t10 = message;
                    }
                    r2Var = this;
                    t10 = message;
                    iG0 = i19;
                    break;
                case 6:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iQ0 = CodedOutputStream.m0(i16, 0);
                        iG0 = iQ0 + i19;
                        r2Var = this;
                        t10 = message;
                    }
                    r2Var = this;
                    t10 = message;
                    iG0 = i19;
                    break;
                case 7:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iQ0 = CodedOutputStream.a0(i16, true);
                        iG0 = iQ0 + i19;
                        r2Var = this;
                        t10 = message;
                    }
                    r2Var = this;
                    t10 = message;
                    iG0 = i19;
                    break;
                case 8:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        Object object = unsafe.getObject(t10, j10);
                        iG0 = (object instanceof u ? CodedOutputStream.g0(i16, (u) object) : CodedOutputStream.V0(i16, (String) object)) + i19;
                        r2Var = this;
                    }
                    r2Var = this;
                    iG0 = i19;
                    break;
                case 9:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iP = q3.p(i16, unsafe.getObject(t10, j10), r2Var.u(i13));
                        iG0 = i19 + iP;
                    }
                    iG0 = i19;
                    break;
                case 10:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iY0 = CodedOutputStream.g0(i16, (u) unsafe.getObject(t10, j10));
                        iG0 = iY0 + i19;
                        r2Var = this;
                    }
                    r2Var = this;
                    iG0 = i19;
                    break;
                case 11:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iY0 = CodedOutputStream.Y0(i16, unsafe.getInt(t10, j10));
                        iG0 = iY0 + i19;
                        r2Var = this;
                    }
                    r2Var = this;
                    iG0 = i19;
                    break;
                case 12:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iY0 = CodedOutputStream.k0(i16, unsafe.getInt(t10, j10));
                        iG0 = iY0 + i19;
                        r2Var = this;
                    }
                    r2Var = this;
                    iG0 = i19;
                    break;
                case 13:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iQ0 = CodedOutputStream.N0(i16, 0);
                        iG0 = iQ0 + i19;
                        r2Var = this;
                        t10 = message;
                    }
                    r2Var = this;
                    t10 = message;
                    iG0 = i19;
                    break;
                case 14:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iQ0 = CodedOutputStream.P0(i16, 0L);
                        iG0 = iQ0 + i19;
                        r2Var = this;
                        t10 = message;
                    }
                    r2Var = this;
                    t10 = message;
                    iG0 = i19;
                    break;
                case 15:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iY0 = CodedOutputStream.R0(i16, unsafe.getInt(t10, j10));
                        iG0 = iY0 + i19;
                        r2Var = this;
                    }
                    r2Var = this;
                    iG0 = i19;
                    break;
                case 16:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iY0 = CodedOutputStream.T0(i16, unsafe.getLong(t10, j10));
                        iG0 = iY0 + i19;
                        r2Var = this;
                    }
                    r2Var = this;
                    iG0 = i19;
                    break;
                case 17:
                    if (r2Var.B(t10, i13, i15, i14, i10)) {
                        iP = CodedOutputStream.t0(i16, (o2) unsafe.getObject(t10, j10), r2Var.u(i13));
                        iG0 = i19 + iP;
                    }
                    iG0 = i19;
                    break;
                case 18:
                    iP = q3.h(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 19:
                    iP = q3.f(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 20:
                    iP = q3.n(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 21:
                    iP = q3.z(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 22:
                    iP = q3.l(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 23:
                    iP = q3.h(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 24:
                    iP = q3.f(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 25:
                    iP = q3.a(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 26:
                    iP = q3.w(i16, (List) unsafe.getObject(t10, j10));
                    iG0 = i19 + iP;
                    break;
                case 27:
                    iP = q3.r(i16, (List) unsafe.getObject(t10, j10), r2Var.u(i13));
                    iG0 = i19 + iP;
                    break;
                case 28:
                    iP = q3.c(i16, (List) unsafe.getObject(t10, j10));
                    iG0 = i19 + iP;
                    break;
                case 29:
                    iP = q3.x(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 30:
                    iP = q3.d(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 31:
                    iP = q3.f(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 32:
                    iP = q3.h(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 33:
                    iP = q3.s(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 34:
                    iP = q3.u(i16, (List) unsafe.getObject(t10, j10), false);
                    iG0 = i19 + iP;
                    break;
                case 35:
                    i11 = q3.i((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 36:
                    i11 = q3.g((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 37:
                    i11 = q3.o((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 38:
                    i11 = q3.A((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 39:
                    i11 = q3.m((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 40:
                    i11 = q3.i((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 41:
                    i11 = q3.g((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 42:
                    i11 = q3.b((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 43:
                    i11 = q3.y((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 44:
                    i11 = q3.e((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 45:
                    i11 = q3.g((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 46:
                    i11 = q3.i((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 47:
                    i11 = q3.t((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 48:
                    i11 = q3.v((List) unsafe.getObject(t10, j10));
                    if (i11 > 0) {
                        if (r2Var.f87036i) {
                            unsafe.putInt(t10, i18, i11);
                        }
                        iX0 = CodedOutputStream.X0(i16);
                        iZ0 = CodedOutputStream.Z0(i11);
                        iG0 = iZ0 + iX0 + i11 + i19;
                    }
                    iG0 = i19;
                    break;
                case 49:
                    iP = q3.k(i16, (List) unsafe.getObject(t10, j10), r2Var.u(i13));
                    iG0 = i19 + iP;
                    break;
                case 50:
                    iP = r2Var.f87044q.d(i16, unsafe.getObject(t10, j10), r2Var.t(i13));
                    iG0 = i19 + iP;
                    break;
                case 51:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.i0(i16, 0.0d);
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 52:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.q0(i16, 0.0f);
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 53:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.y0(i16, b0(t10, j10));
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 54:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.a1(i16, b0(t10, j10));
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 55:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.w0(i16, a0(t10, j10));
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 56:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.o0(i16, 0L);
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 57:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.m0(i16, 0);
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 58:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.a0(i16, true);
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case org.objectweb.asm.w.f117752x /* 59 */:
                    if (!r2Var.I(t10, i16, i13)) {
                        iG0 = i19;
                    } else {
                        Object object2 = unsafe.getObject(t10, j10);
                        iG0 = (object2 instanceof u ? CodedOutputStream.g0(i16, (u) object2) : CodedOutputStream.V0(i16, (String) object2)) + i19;
                    }
                    break;
                case 60:
                    if (r2Var.I(t10, i16, i13)) {
                        iP = q3.p(i16, unsafe.getObject(t10, j10), r2Var.u(i13));
                        iG0 = i19 + iP;
                    }
                    iG0 = i19;
                    break;
                case 61:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.g0(i16, (u) unsafe.getObject(t10, j10));
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 62:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.Y0(i16, a0(t10, j10));
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 63:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.k0(i16, a0(t10, j10));
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 64:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.N0(i16, 0);
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 65:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.P0(i16, 0L);
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 66:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.R0(i16, a0(t10, j10));
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case 67:
                    if (r2Var.I(t10, i16, i13)) {
                        iI0 = CodedOutputStream.T0(i16, b0(t10, j10));
                        iG0 = iI0 + i19;
                    }
                    iG0 = i19;
                    break;
                case org.objectweb.asm.d0.f117360p /* 68 */:
                    if (r2Var.I(t10, i16, i13)) {
                        iP = CodedOutputStream.t0(i16, (o2) unsafe.getObject(t10, j10), r2Var.u(i13));
                        iG0 = i19 + iP;
                    }
                    iG0 = i19;
                    break;
            }
            i13 += 3;
            i12 = 1048575;
        }
        int iX = iG0 + r2Var.x(r2Var.f87042o, t10);
        return r2Var.f87033f ? iX + r2Var.f87043p.c(t10).z() : iX;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x009f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:145:0x043d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x046e  */
    @x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    int d0(T t10, byte[] bArr, int i10, int i11, int i12, l.b bVar) throws IOException {
        T t11;
        int i13;
        int i14;
        Unsafe unsafe;
        r2<T> r2Var;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        l.b bVar2;
        T t12;
        int i21;
        int iH;
        int i22;
        int i23;
        int i24;
        l.b bVar3;
        Unsafe unsafe2;
        int i25;
        int i26;
        byte[] bArr2;
        Unsafe unsafe3;
        l.b bVar4;
        T t13;
        byte[] bArr3;
        int iM;
        int i27;
        byte[] bArr4;
        Unsafe unsafe4;
        int i28;
        l.b bVar5;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        r2<T> r2Var2 = this;
        T t14 = t10;
        byte[] bArr5 = bArr;
        int i34 = i11;
        l.b bVar6 = bVar;
        k(t14);
        Unsafe unsafe5 = G;
        int i35 = -1;
        int iO = i10;
        int i36 = -1;
        int i37 = 0;
        int i38 = 0;
        int i39 = 0;
        int i40 = 1048575;
        while (true) {
            if (iO < i34) {
                int I = iO + 1;
                int i41 = bArr5[iO];
                if (i41 < 0) {
                    I = l.I(i41, bArr5, I, bVar6);
                    i41 = bVar6.f86887a;
                }
                int i42 = I;
                i39 = i41;
                int i43 = (i39 == true ? 1 : 0) >>> 3;
                int i44 = (i39 == true ? 1 : 0) & 7;
                int iH0 = i43 > i36 ? r2Var2.h0(i43, i37 / 3) : r2Var2.g0(i43);
                if (iH0 == i35) {
                    i16 = i42;
                    i14 = i40;
                    unsafe = unsafe5;
                    i17 = i35;
                    i18 = i39 == true ? 1 : 0;
                    i19 = i43;
                    i20 = 0;
                    bVar2 = bVar;
                } else {
                    int i45 = r2Var2.f87028a[iH0 + 1];
                    int i46 = i35;
                    int iU0 = u0(i45);
                    long j10 = i45 & 1048575;
                    if (iU0 <= 17) {
                        int i47 = r2Var2.f87028a[iH0 + 2];
                        int i48 = 1 << (i47 >>> 20);
                        int i49 = i47 & 1048575;
                        if (i49 != i40) {
                            if (i40 != 1048575) {
                                unsafe5.putInt(t14, i40, i38);
                                i29 = i49;
                            } else {
                                i29 = i49;
                            }
                            if (i29 == 1048575) {
                                i23 = iU0;
                                i30 = 0;
                            } else {
                                i23 = iU0;
                                i30 = unsafe5.getInt(t14, i29);
                            }
                            i24 = i29;
                            i38 = i30;
                        } else {
                            i23 = iU0;
                            i24 = i40;
                        }
                        switch (i23) {
                            case 0:
                                bVar3 = bVar;
                                i20 = iH0;
                                unsafe2 = unsafe5;
                                i25 = i24;
                                i26 = i42;
                                bArr2 = bArr;
                                if (i44 == 1) {
                                    s4.j0(t14, j10, Double.longBitsToDouble(l.k(bArr2, i26)));
                                    iO = i26 + 8;
                                    i38 |= i48;
                                    bVar6 = bVar3;
                                    bArr5 = bArr2;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    i40 = i25;
                                    unsafe5 = unsafe2;
                                    i34 = i11;
                                } else {
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 1:
                                bVar3 = bVar;
                                i20 = iH0;
                                unsafe2 = unsafe5;
                                i25 = i24;
                                i26 = i42;
                                bArr2 = bArr;
                                if (i44 == 5) {
                                    s4.l0(t14, j10, Float.intBitsToFloat(l.i(bArr2, i26)));
                                    iO = i26 + 4;
                                    i38 |= i48;
                                    bVar6 = bVar3;
                                    bArr5 = bArr2;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    i40 = i25;
                                    unsafe5 = unsafe2;
                                    i34 = i11;
                                } else {
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 2:
                            case 3:
                                bVar3 = bVar;
                                i20 = iH0;
                                unsafe3 = unsafe5;
                                i25 = i24;
                                i26 = i42;
                                bArr2 = bArr;
                                if (i44 == 0) {
                                    int iM2 = l.M(bArr2, i26, bVar3);
                                    T t15 = t14;
                                    unsafe3.putLong(t15, j10, bVar3.f86888b);
                                    unsafe2 = unsafe3;
                                    t14 = t15;
                                    i38 |= i48;
                                    iO = iM2;
                                    bVar6 = bVar3;
                                    bArr5 = bArr2;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    i40 = i25;
                                    unsafe5 = unsafe2;
                                    i34 = i11;
                                } else {
                                    unsafe2 = unsafe3;
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 4:
                            case 11:
                                bVar3 = bVar;
                                i20 = iH0;
                                unsafe3 = unsafe5;
                                i25 = i24;
                                i26 = i42;
                                if (i44 == 0) {
                                    int iJ = l.J(bArr, i26, bVar3);
                                    unsafe3.putInt(t14, j10, bVar3.f86887a);
                                    i38 |= i48;
                                    unsafe5 = unsafe3;
                                    bArr5 = bArr;
                                    i34 = i11;
                                    iO = iJ;
                                    bVar6 = bVar3;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    i40 = i25;
                                } else {
                                    unsafe2 = unsafe3;
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 5:
                            case 14:
                                T t16 = t14;
                                i20 = iH0;
                                i25 = i24;
                                i26 = i42;
                                if (i44 == 1) {
                                    Unsafe unsafe6 = unsafe5;
                                    bVar3 = bVar;
                                    unsafe6.putLong(t16, j10, l.k(bArr, i26));
                                    t14 = t16;
                                    iO = i26 + 8;
                                    i38 |= i48;
                                    unsafe5 = unsafe6;
                                    bArr5 = bArr;
                                    i34 = i11;
                                    bVar6 = bVar3;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    i40 = i25;
                                } else {
                                    unsafe3 = unsafe5;
                                    bVar3 = bVar;
                                    unsafe2 = unsafe3;
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 6:
                            case 13:
                                bVar4 = bVar;
                                t13 = t14;
                                i20 = iH0;
                                i25 = i24;
                                i26 = i42;
                                bArr3 = bArr;
                                if (i44 == 5) {
                                    unsafe5.putInt(t13, j10, l.i(bArr3, i26));
                                    iM = i26 + 4;
                                    i38 |= i48;
                                    i34 = i11;
                                    bVar6 = bVar4;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    iO = iM;
                                    bArr5 = bArr3;
                                    t14 = t13;
                                    i40 = i25;
                                } else {
                                    unsafe2 = unsafe5;
                                    bVar3 = bVar4;
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 7:
                                bVar4 = bVar;
                                t13 = t14;
                                i20 = iH0;
                                i25 = i24;
                                i27 = i42;
                                bArr3 = bArr;
                                if (i44 == 0) {
                                    iM = l.M(bArr3, i27, bVar4);
                                    s4.a0(t13, j10, bVar4.f86888b != 0);
                                    i38 |= i48;
                                    i34 = i11;
                                    bVar6 = bVar4;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    iO = iM;
                                    bArr5 = bArr3;
                                    t14 = t13;
                                    i40 = i25;
                                } else {
                                    i26 = i27;
                                    unsafe2 = unsafe5;
                                    bVar3 = bVar4;
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 8:
                                bVar4 = bVar;
                                t13 = t14;
                                i20 = iH0;
                                i25 = i24;
                                i27 = i42;
                                bArr3 = bArr;
                                if (i44 == 2) {
                                    iM = z(i45) ? l.G(bArr3, i27, bVar4) : l.D(bArr3, i27, bVar4);
                                    unsafe5.putObject(t13, j10, bVar4.f86889c);
                                    i38 |= i48;
                                    i34 = i11;
                                    bVar6 = bVar4;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    iO = iM;
                                    bArr5 = bArr3;
                                    t14 = t13;
                                    i40 = i25;
                                } else {
                                    i26 = i27;
                                    unsafe2 = unsafe5;
                                    bVar3 = bVar4;
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 9:
                                i20 = iH0;
                                Unsafe unsafe7 = unsafe5;
                                if (i44 == 2) {
                                    T t17 = t14;
                                    Object objQ = r2Var2.Q(t17, i20);
                                    unsafe5 = unsafe7;
                                    int iP = l.P(objQ, r2Var2.u(i20), bArr, i42, i11, bVar);
                                    r2Var2.s0(t17, i20, objQ);
                                    i38 |= i48;
                                    i34 = i11;
                                    bVar6 = bVar;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    iO = iP;
                                    bArr5 = bArr;
                                    t14 = t17;
                                    i40 = i24;
                                } else {
                                    t13 = t14;
                                    bVar4 = bVar;
                                    unsafe2 = unsafe7;
                                    i25 = i24;
                                    i26 = i42;
                                    bVar3 = bVar4;
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 10:
                                bArr4 = bArr;
                                i20 = iH0;
                                unsafe4 = unsafe5;
                                i28 = i42;
                                bVar5 = bVar;
                                if (i44 == 2) {
                                    iO = l.c(bArr4, i28, bVar5);
                                    unsafe4.putObject(t14, j10, bVar5.f86889c);
                                    i38 |= i48;
                                    i34 = i11;
                                    bVar6 = bVar5;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    unsafe5 = unsafe4;
                                    bArr5 = bArr4;
                                    i40 = i24;
                                } else {
                                    bVar3 = bVar5;
                                    unsafe2 = unsafe4;
                                    i25 = i24;
                                    i26 = i28;
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 12:
                                bArr4 = bArr;
                                i20 = iH0;
                                unsafe4 = unsafe5;
                                i28 = i42;
                                bVar5 = bVar;
                                if (i44 == 0) {
                                    int iJ2 = l.J(bArr4, i28, bVar5);
                                    int i50 = bVar5.f86887a;
                                    r1.e eVarS = r2Var2.s(i20);
                                    if (!D(i45) || eVarS == null || eVarS.a(i50)) {
                                        unsafe4.putInt(t14, j10, i50);
                                        i38 |= i48;
                                    } else {
                                        v(t14).r(i39 == true ? 1 : 0, Long.valueOf(i50));
                                    }
                                    iO = iJ2;
                                    i34 = i11;
                                    bVar6 = bVar5;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    unsafe5 = unsafe4;
                                    bArr5 = bArr4;
                                    i40 = i24;
                                } else {
                                    bVar3 = bVar5;
                                    unsafe2 = unsafe4;
                                    i25 = i24;
                                    i26 = i28;
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 15:
                                bArr4 = bArr;
                                i20 = iH0;
                                unsafe4 = unsafe5;
                                i28 = i42;
                                bVar5 = bVar;
                                if (i44 == 0) {
                                    iO = l.J(bArr4, i28, bVar5);
                                    unsafe4.putInt(t14, j10, z.c(bVar5.f86887a));
                                    i38 |= i48;
                                    i34 = i11;
                                    bVar6 = bVar5;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    unsafe5 = unsafe4;
                                    bArr5 = bArr4;
                                    i40 = i24;
                                } else {
                                    bVar3 = bVar5;
                                    unsafe2 = unsafe4;
                                    i25 = i24;
                                    i26 = i28;
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 16:
                                bArr4 = bArr;
                                i20 = iH0;
                                i28 = i42;
                                if (i44 == 0) {
                                    int iM3 = l.M(bArr4, i28, bVar);
                                    T t18 = t14;
                                    Unsafe unsafe8 = unsafe5;
                                    bVar5 = bVar;
                                    unsafe8.putLong(t18, j10, z.d(bVar.f86888b));
                                    unsafe4 = unsafe8;
                                    t14 = t18;
                                    i38 |= i48;
                                    i34 = i11;
                                    iO = iM3;
                                    bVar6 = bVar5;
                                    i37 = i20;
                                    i36 = i43;
                                    i35 = i46;
                                    unsafe5 = unsafe4;
                                    bArr5 = bArr4;
                                    i40 = i24;
                                } else {
                                    Unsafe unsafe9 = unsafe5;
                                    bVar5 = bVar;
                                    unsafe4 = unsafe9;
                                    bVar3 = bVar5;
                                    unsafe2 = unsafe4;
                                    i25 = i24;
                                    i26 = i28;
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            case 17:
                                if (i44 == 3) {
                                    Object objQ2 = r2Var2.Q(t14, iH0);
                                    int i51 = iH0;
                                    iO = l.O(objQ2, r2Var2.u(iH0), bArr, i42, i34, (i43 << 3) | 4, bVar);
                                    r2Var2.s0(t14, i51, objQ2);
                                    i38 |= i48;
                                    i34 = i11;
                                    bVar6 = bVar;
                                    bArr5 = bArr;
                                    i40 = i24;
                                    i37 = i51;
                                    i36 = i43;
                                    i35 = i46;
                                } else {
                                    i20 = iH0;
                                    bVar3 = bVar;
                                    unsafe2 = unsafe5;
                                    i25 = i24;
                                    i26 = i42;
                                    i14 = i25;
                                    unsafe = unsafe2;
                                    i16 = i26;
                                    i18 = i39 == true ? 1 : 0;
                                    i19 = i43;
                                    i17 = i46;
                                    bVar2 = bVar3;
                                }
                                break;
                            default:
                                bVar3 = bVar;
                                i20 = iH0;
                                unsafe2 = unsafe5;
                                i25 = i24;
                                i26 = i42;
                                i14 = i25;
                                unsafe = unsafe2;
                                i16 = i26;
                                i18 = i39 == true ? 1 : 0;
                                i19 = i43;
                                i17 = i46;
                                bVar2 = bVar3;
                                break;
                        }
                    } else {
                        Unsafe unsafe10 = unsafe5;
                        int i52 = i38;
                        i20 = iH0;
                        if (iU0 == 27) {
                            if (i44 == 2) {
                                r1.l lVarA2 = (r1.l) unsafe10.getObject(t14, j10);
                                if (!lVarA2.b0()) {
                                    int size = lVarA2.size();
                                    lVarA2 = lVarA2.a2(size == 0 ? 10 : size * 2);
                                    unsafe10.putObject(t14, j10, lVarA2);
                                }
                                bVar6 = bVar;
                                unsafe5 = unsafe10;
                                int iR = l.r(r2Var2.u(i20), i39 == true ? 1 : 0, bArr, i42, i11, lVarA2, bVar6);
                                bArr5 = bArr;
                                i34 = i11;
                                iO = iR;
                                i39 = i39 == true ? 1 : 0;
                                i37 = i20;
                                i36 = i43;
                                i38 = i52;
                                i35 = i46;
                                t14 = t10;
                            } else {
                                i39 = i39 == true ? 1 : 0;
                                unsafe = unsafe10;
                                i31 = i42;
                                i32 = i43;
                                i17 = i46;
                                i33 = i52;
                                i14 = i40;
                                r2Var = this;
                                i16 = i31;
                            }
                        } else if (iU0 <= 49) {
                            unsafe = unsafe10;
                            i17 = i46;
                            i33 = i52;
                            i14 = i40;
                            int iF0 = r2Var2.f0(t10, bArr, i42, i11, i39 == true ? 1 : 0, i43, i44, i20, i45, iU0, j10, bVar);
                            i39 = i39 == true ? 1 : 0;
                            i19 = i43;
                            i20 = i20;
                            if (iF0 != i42) {
                                r2Var2 = this;
                                t14 = t10;
                                bArr5 = bArr;
                                i34 = i11;
                                iO = iF0;
                                i36 = i19;
                                i37 = i20;
                                i40 = i14;
                                i38 = i33;
                                i35 = i17;
                                unsafe5 = unsafe;
                                bVar6 = bVar;
                            } else {
                                r2Var = this;
                                i16 = iF0;
                                i18 = i39;
                                i38 = i33;
                                bVar2 = bVar;
                                if (i18 == i12 || i12 == 0) {
                                    if (r2Var.f87033f || bVar2.f86890d == u0.d()) {
                                        t12 = t10;
                                        i21 = i18;
                                        iH = l.H(i21 == true ? 1 : 0, bArr, i16, i11, v(t12), bVar);
                                        i22 = i11;
                                    } else {
                                        i21 = i18;
                                        iH = l.h(i21 == true ? 1 : 0, bArr, i16, i11, t10, r2Var.f87032e, r2Var.f87042o, bVar2);
                                        t12 = t10;
                                        i22 = i11;
                                    }
                                    iO = iH;
                                    bArr5 = bArr;
                                    i39 = i21 == true ? 1 : 0;
                                    t14 = t12;
                                    i34 = i22;
                                    r2Var2 = r2Var;
                                    i36 = i19;
                                    i37 = i20;
                                    i40 = i14;
                                    i35 = i17;
                                    unsafe5 = unsafe;
                                    bVar6 = bVar;
                                } else {
                                    t11 = t10;
                                    i13 = i11;
                                    i15 = i16;
                                    i39 = i18;
                                }
                            }
                        } else {
                            unsafe = unsafe10;
                            i32 = i43;
                            i17 = i46;
                            i31 = i42;
                            i39 = i39 == true ? 1 : 0;
                            i33 = i52;
                            i14 = i40;
                            if (iU0 != 50) {
                                i18 = i39 == true ? 1 : 0;
                                bVar2 = bVar;
                                int iE0 = e0(t10, bArr, i31, i11, i18 == true ? 1 : 0, i32, i44, i45, iU0, j10, i20, bVar2);
                                r2Var = this;
                                i19 = i32;
                                i20 = i20;
                                if (iE0 != i31) {
                                    t14 = t10;
                                    bArr5 = bArr;
                                    i34 = i11;
                                    iO = iE0;
                                    r2Var2 = r2Var;
                                    i37 = i20;
                                    bVar6 = bVar2;
                                    i40 = i14;
                                    i38 = i33;
                                    i35 = i17;
                                    i39 = i18 == true ? 1 : 0;
                                    i36 = i19;
                                } else {
                                    i16 = iE0;
                                    i38 = i33;
                                    if (i18 == i12) {
                                    }
                                    if (r2Var.f87033f) {
                                        t12 = t10;
                                        i21 = i18;
                                        iH = l.H(i21 == true ? 1 : 0, bArr, i16, i11, v(t12), bVar);
                                        i22 = i11;
                                        iO = iH;
                                        bArr5 = bArr;
                                        i39 = i21 == true ? 1 : 0;
                                        t14 = t12;
                                        i34 = i22;
                                        r2Var2 = r2Var;
                                        i36 = i19;
                                        i37 = i20;
                                        i40 = i14;
                                        i35 = i17;
                                        unsafe5 = unsafe;
                                        bVar6 = bVar;
                                    }
                                }
                            } else if (i44 == 2) {
                                int iC0 = c0(t10, bArr, i31, i11, i20, j10, bVar);
                                if (iC0 != i31) {
                                    r2Var2 = this;
                                    t14 = t10;
                                    bArr5 = bArr;
                                    i34 = i11;
                                    bVar6 = bVar;
                                    iO = iC0;
                                    i36 = i32;
                                    i37 = i20;
                                    i40 = i14;
                                    i38 = i33;
                                    i35 = i17;
                                } else {
                                    r2Var = this;
                                    i16 = iC0;
                                }
                            } else {
                                r2Var = this;
                                i16 = i31;
                            }
                            unsafe5 = unsafe;
                        }
                        i19 = i32;
                        i18 = i39;
                        i38 = i33;
                        bVar2 = bVar;
                        if (i18 == i12) {
                        }
                        if (r2Var.f87033f) {
                        }
                    }
                }
                r2Var = r2Var2;
                if (i18 == i12) {
                }
                if (r2Var.f87033f) {
                }
            } else {
                t11 = t14;
                i13 = i34;
                i14 = i40;
                unsafe = unsafe5;
                r2Var = r2Var2;
                i15 = iO;
            }
        }
        int i53 = i14;
        if (i53 != 1048575) {
            unsafe.putInt(t11, i53, i38);
        }
        o4 o4Var = null;
        for (int i54 = r2Var.f87038k; i54 < r2Var.f87039l; i54++) {
            o4Var = (o4) r2Var.p(t11, r2Var.f87037j[i54], o4Var, r2Var.f87042o, t10);
        }
        T t19 = t11;
        r2<T> r2Var3 = r2Var;
        if (o4Var != null) {
            r2Var3.f87042o.o(t19, o4Var);
        }
        if (i12 == 0) {
            if (i15 != i13) {
                throw InvalidProtocolBufferException.i();
            }
        } else if (i15 > i13 || i39 != i12) {
            throw InvalidProtocolBufferException.i();
        }
        return i15;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public T e() {
        return (T) this.f87040m.a(this.f87032e);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public boolean equals(T message, T other) {
        int length = this.f87028a.length;
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                if (!o(message, other, i10)) {
                    break;
                }
                i10 += 3;
            } else if (this.f87042o.g(message).equals(this.f87042o.g(other))) {
                if (this.f87033f) {
                    return this.f87043p.c(message).equals(this.f87043p.c(other));
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public void f(T message, byte[] data, int position, int limit, l.b registers) throws IOException {
        d0(message, data, position, limit, 0, registers);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public void g(T message, m3 reader, u0 extensionRegistry) throws IOException {
        extensionRegistry.getClass();
        k(message);
        L(this.f87042o, this.f87043p, message, reader, extensionRegistry);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public void h(T message, y4 writer) throws IOException {
        if (writer.D() == y4.a.DESCENDING) {
            x0(message, writer);
        } else {
            w0(message, writer);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.o3
    public int hashCode(T message) {
        int i10;
        int iS;
        int i11;
        int iK;
        int length = this.f87028a.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iV0 = v0(i13);
            int i14 = this.f87028a[i13];
            long j10 = 1048575 & iV0;
            int iHashCode = 37;
            switch (u0(iV0)) {
                case 0:
                    i10 = i12 * 53;
                    iS = r1.s(Double.doubleToLongBits(s4.F(message, j10)));
                    i12 = iS + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iS = Float.floatToIntBits(s4.H(message, j10));
                    i12 = iS + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iS = r1.s(s4.N(message, j10));
                    i12 = iS + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iS = r1.s(s4.N(message, j10));
                    i12 = iS + i10;
                    break;
                case 4:
                    i11 = i12 * 53;
                    iK = s4.K(message, j10);
                    i12 = i11 + iK;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iS = r1.s(s4.N(message, j10));
                    i12 = iS + i10;
                    break;
                case 6:
                    i11 = i12 * 53;
                    iK = s4.K(message, j10);
                    i12 = i11 + iK;
                    break;
                case 7:
                    i10 = i12 * 53;
                    iS = r1.k(s4.w(message, j10));
                    i12 = iS + i10;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iS = ((String) s4.Q(message, j10)).hashCode();
                    i12 = iS + i10;
                    break;
                case 9:
                    Object objQ = s4.Q(message, j10);
                    if (objQ != null) {
                        iHashCode = objQ.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iS = s4.Q(message, j10).hashCode();
                    i12 = iS + i10;
                    break;
                case 11:
                    i11 = i12 * 53;
                    iK = s4.K(message, j10);
                    i12 = i11 + iK;
                    break;
                case 12:
                    i11 = i12 * 53;
                    iK = s4.K(message, j10);
                    i12 = i11 + iK;
                    break;
                case 13:
                    i11 = i12 * 53;
                    iK = s4.K(message, j10);
                    i12 = i11 + iK;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iS = r1.s(s4.N(message, j10));
                    i12 = iS + i10;
                    break;
                case 15:
                    i11 = i12 * 53;
                    iK = s4.K(message, j10);
                    i12 = i11 + iK;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iS = r1.s(s4.N(message, j10));
                    i12 = iS + i10;
                    break;
                case 17:
                    Object objQ2 = s4.Q(message, j10);
                    if (objQ2 != null) {
                        iHashCode = objQ2.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i12 * 53;
                    iS = s4.Q(message, j10).hashCode();
                    i12 = iS + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iS = s4.Q(message, j10).hashCode();
                    i12 = iS + i10;
                    break;
                case 51:
                    if (I(message, i14, i13)) {
                        i10 = i12 * 53;
                        iS = r1.s(Double.doubleToLongBits(Y(message, j10)));
                        i12 = iS + i10;
                    }
                    break;
                case 52:
                    if (I(message, i14, i13)) {
                        i10 = i12 * 53;
                        iS = Float.floatToIntBits(Z(message, j10));
                        i12 = iS + i10;
                    }
                    break;
                case 53:
                    if (I(message, i14, i13)) {
                        i10 = i12 * 53;
                        iS = r1.s(b0(message, j10));
                        i12 = iS + i10;
                    }
                    break;
                case 54:
                    if (I(message, i14, i13)) {
                        i10 = i12 * 53;
                        iS = r1.s(b0(message, j10));
                        i12 = iS + i10;
                    }
                    break;
                case 55:
                    if (I(message, i14, i13)) {
                        i11 = i12 * 53;
                        iK = a0(message, j10);
                        i12 = i11 + iK;
                    }
                    break;
                case 56:
                    if (I(message, i14, i13)) {
                        i10 = i12 * 53;
                        iS = r1.s(b0(message, j10));
                        i12 = iS + i10;
                    }
                    break;
                case 57:
                    if (I(message, i14, i13)) {
                        i11 = i12 * 53;
                        iK = a0(message, j10);
                        i12 = i11 + iK;
                    }
                    break;
                case 58:
                    if (I(message, i14, i13)) {
                        i10 = i12 * 53;
                        iS = r1.k(X(message, j10));
                        i12 = iS + i10;
                    }
                    break;
                case org.objectweb.asm.w.f117752x /* 59 */:
                    if (I(message, i14, i13)) {
                        i10 = i12 * 53;
                        iS = ((String) s4.Q(message, j10)).hashCode();
                        i12 = iS + i10;
                    }
                    break;
                case 60:
                    if (I(message, i14, i13)) {
                        i10 = i12 * 53;
                        iS = s4.Q(message, j10).hashCode();
                        i12 = iS + i10;
                    }
                    break;
                case 61:
                    if (I(message, i14, i13)) {
                        i10 = i12 * 53;
                        iS = s4.Q(message, j10).hashCode();
                        i12 = iS + i10;
                    }
                    break;
                case 62:
                    if (I(message, i14, i13)) {
                        i11 = i12 * 53;
                        iK = a0(message, j10);
                        i12 = i11 + iK;
                    }
                    break;
                case 63:
                    if (I(message, i14, i13)) {
                        i11 = i12 * 53;
                        iK = a0(message, j10);
                        i12 = i11 + iK;
                    }
                    break;
                case 64:
                    if (I(message, i14, i13)) {
                        i11 = i12 * 53;
                        iK = a0(message, j10);
                        i12 = i11 + iK;
                    }
                    break;
                case 65:
                    if (I(message, i14, i13)) {
                        i10 = i12 * 53;
                        iS = r1.s(b0(message, j10));
                        i12 = iS + i10;
                    }
                    break;
                case 66:
                    if (I(message, i14, i13)) {
                        i11 = i12 * 53;
                        iK = a0(message, j10);
                        i12 = i11 + iK;
                    }
                    break;
                case 67:
                    if (I(message, i14, i13)) {
                        i10 = i12 * 53;
                        iS = r1.s(b0(message, j10));
                        i12 = iS + i10;
                    }
                    break;
                case org.objectweb.asm.d0.f117360p /* 68 */:
                    if (I(message, i14, i13)) {
                        i10 = i12 * 53;
                        iS = s4.Q(message, j10).hashCode();
                        i12 = iS + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.f87042o.g(message).hashCode() + (i12 * 53);
        return this.f87033f ? (iHashCode2 * 53) + this.f87043p.c(message).hashCode() : iHashCode2;
    }

    int w() {
        return this.f87028a.length * 3;
    }
}