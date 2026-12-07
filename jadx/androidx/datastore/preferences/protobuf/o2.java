package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.b2;
import androidx.datastore.preferences.protobuf.c1;
import androidx.datastore.preferences.protobuf.l;
import androidx.datastore.preferences.protobuf.p1;
import androidx.datastore.preferences.protobuf.u4;
import androidx.datastore.preferences.protobuf.w;
import androidx.datastore.preferences.protobuf.w4;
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
/* JADX INFO: loaded from: classes2.dex */
final class o2<T> implements n3<T> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f44982r = 3;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f44983s = 20;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f44984t = 1048575;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f44985u = 267386880;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f44986v = 268435456;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f44987w = 536870912;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final int f44989y = 51;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f44991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f44992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f44993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f44994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i2 f44995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f44996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f44997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f44998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f44999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f45000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f45001k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f45002l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v2 f45003m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final w1 f45004n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final m4<?, ?> f45005o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final t0<?> f45006p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d2 f45007q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int[] f44988x = new int[0];

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final Unsafe f44990z = q4.R();

    /* JADX INFO: compiled from: MessageSchema.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45008a;

        static {
            int[] iArr = new int[u4.b.values().length];
            f45008a = iArr;
            try {
                iArr[u4.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f45008a[u4.b.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f45008a[u4.b.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f45008a[u4.b.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f45008a[u4.b.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f45008a[u4.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f45008a[u4.b.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f45008a[u4.b.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f45008a[u4.b.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f45008a[u4.b.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f45008a[u4.b.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f45008a[u4.b.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f45008a[u4.b.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f45008a[u4.b.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f45008a[u4.b.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f45008a[u4.b.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f45008a[u4.b.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private o2(int[] iArr, Object[] objArr, int i10, int i11, i2 i2Var, boolean z10, boolean z11, int[] iArr2, int i12, int i13, v2 v2Var, w1 w1Var, m4<?, ?> m4Var, t0<?> t0Var, d2 d2Var) {
        this.f44991a = iArr;
        this.f44992b = objArr;
        this.f44993c = i10;
        this.f44994d = i11;
        this.f44997g = i2Var instanceof i1;
        this.f44998h = z10;
        this.f44996f = t0Var != null && t0Var.e(i2Var);
        this.f44999i = z11;
        this.f45000j = iArr2;
        this.f45001k = i12;
        this.f45002l = i13;
        this.f45003m = v2Var;
        this.f45004n = w1Var;
        this.f45005o = m4Var;
        this.f45006p = t0Var;
        this.f44995e = i2Var;
        this.f45007q = d2Var;
    }

    private static boolean A(int i10) {
        return (i10 & 536870912) != 0;
    }

    private boolean B(T t10, int i10) {
        if (!this.f44998h) {
            int iH0 = h0(i10);
            return (q4.I(t10, (long) (iH0 & f44984t)) & (1 << (iH0 >>> 20))) != 0;
        }
        int iS0 = s0(i10);
        long j10 = iS0 & f44984t;
        switch (r0(iS0)) {
            case 0:
                return q4.D(t10, j10) != 0.0d;
            case 1:
                return q4.F(t10, j10) != 0.0f;
            case 2:
                return q4.L(t10, j10) != 0;
            case 3:
                return q4.L(t10, j10) != 0;
            case 4:
                return q4.I(t10, j10) != 0;
            case 5:
                return q4.L(t10, j10) != 0;
            case 6:
                return q4.I(t10, j10) != 0;
            case 7:
                return q4.u(t10, j10);
            case 8:
                Object objO = q4.O(t10, j10);
                if (objO instanceof String) {
                    return !((String) objO).isEmpty();
                }
                if (objO instanceof w) {
                    return !w.f45174e.equals(objO);
                }
                throw new IllegalArgumentException();
            case 9:
                return q4.O(t10, j10) != null;
            case 10:
                return !w.f45174e.equals(q4.O(t10, j10));
            case 11:
                return q4.I(t10, j10) != 0;
            case 12:
                return q4.I(t10, j10) != 0;
            case 13:
                return q4.I(t10, j10) != 0;
            case 14:
                return q4.L(t10, j10) != 0;
            case 15:
                return q4.I(t10, j10) != 0;
            case 16:
                return q4.L(t10, j10) != 0;
            case 17:
                return q4.O(t10, j10) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean C(T t10, int i10, int i11, int i12) {
        return this.f44998h ? B(t10, i10) : (i11 & i12) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean D(Object obj, int i10, n3 n3Var) {
        return n3Var.b(q4.O(obj, i10 & f44984t));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean E(Object obj, int i10, int i11) {
        List list = (List) q4.O(obj, i10 & f44984t);
        if (list.isEmpty()) {
            return true;
        }
        n3 n3VarT = t(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!n3VarT.b(list.get(i12))) {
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
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.datastore.preferences.protobuf.n3] */
    private boolean F(T t10, int i10, int i11) {
        HashMap map = (HashMap) this.f45007q.g(q4.O(t10, i10 & f44984t));
        if (map.isEmpty()) {
            return true;
        }
        if (this.f45007q.b(s(i11)).f44817c.a() != u4.c.MESSAGE) {
            return true;
        }
        ?? I = 0;
        for (Object obj : ((LinkedHashMap) map).values()) {
            I = I;
            if (I == 0) {
                I = g3.a().i(obj.getClass());
            }
            if (!I.b(obj)) {
                return false;
            }
        }
        return true;
    }

    private boolean G(T t10, T t11, int i10) {
        long jH0 = h0(i10) & f44984t;
        return q4.I(t10, jH0) == q4.I(t11, jH0);
    }

    private boolean H(T t10, int i10, int i11) {
        return q4.I(t10, (long) (h0(i11) & f44984t)) == i10;
    }

    private static boolean I(int i10) {
        return (i10 & 268435456) != 0;
    }

    private static List<?> J(Object obj, long j10) {
        return (List) q4.O(obj, j10);
    }

    private static <T> long K(T t10, long j10) {
        return q4.L(t10, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05e0 A[Catch: all -> 0x004e, TryCatch #10 {all -> 0x004e, blocks: (B:19:0x0042, B:35:0x006e, B:53:0x00a2, B:170:0x05db, B:172:0x05e0, B:173:0x05e5), top: B:206:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0607 A[LOOP:2: B:183:0x0603->B:185:0x0607, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05eb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0007 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v0, types: [androidx.datastore.preferences.protobuf.m4, androidx.datastore.preferences.protobuf.m4<UT, UB>, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private <UT, UB, ET extends c1.c<ET>> void L(m4<UT, UB> m4Var, t0<ET> t0Var, T t10, l3 l3Var, s0 s0Var) throws Throwable {
        int i10;
        t0<ET> t0Var2;
        Object objB;
        Object obj;
        T t11 = t10;
        s0 s0Var2 = s0Var;
        Object objO = null;
        c1 c1VarD = null;
        while (true) {
            try {
                int iM = l3Var.m();
                int iF0 = f0(iM);
                if (iF0 >= 0) {
                    l3 l3Var2 = l3Var;
                    obj = objO;
                    int iS0 = s0(iF0);
                    switch (r0(iS0)) {
                        case 0:
                            q4.g0(t11, U(iS0), l3Var2.readDouble());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 1:
                            q4.i0(t11, U(iS0), l3Var2.readFloat());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 2:
                            q4.o0(t11, U(iS0), l3Var2.t());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 3:
                            q4.o0(t11, U(iS0), l3Var2.i());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 4:
                            q4.l0(t11, U(iS0), l3Var2.B());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 5:
                            q4.o0(t11, U(iS0), l3Var2.u());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 6:
                            q4.l0(t11, U(iS0), l3Var2.E());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 7:
                            q4.X(t11, U(iS0), l3Var2.w());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 8:
                            k0(t11, iS0, l3Var2);
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 9:
                            if (B(t11, iF0)) {
                                q4.q0(t11, U(iS0), p1.v(q4.O(t11, U(iS0)), l3Var2.M(t(iF0), s0Var2)));
                            } else {
                                q4.q0(t11, U(iS0), l3Var2.M(t(iF0), s0Var2));
                                n0(t11, iF0);
                            }
                            objO = obj;
                            break;
                        case 10:
                            q4.q0(t11, U(iS0), l3Var2.g());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 11:
                            q4.l0(t11, U(iS0), l3Var2.c());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 12:
                            int iD = l3Var2.d();
                            p1.e eVarR = r(iF0);
                            if (eVarR != null && !eVarR.a(iD)) {
                                objO = p3.Q(iM, iD, obj, m4Var);
                            }
                            q4.l0(t11, U(iS0), iD);
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 13:
                            q4.l0(t11, U(iS0), l3Var2.H());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 14:
                            q4.o0(t11, U(iS0), l3Var2.b());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 15:
                            q4.l0(t11, U(iS0), l3Var2.e());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 16:
                            q4.o0(t11, U(iS0), l3Var2.F());
                            n0(t11, iF0);
                            objO = obj;
                            break;
                        case 17:
                            if (B(t11, iF0)) {
                                q4.q0(t11, U(iS0), p1.v(q4.O(t11, U(iS0)), l3Var2.J(t(iF0), s0Var2)));
                            } else {
                                q4.q0(t11, U(iS0), l3Var2.J(t(iF0), s0Var2));
                                n0(t11, iF0);
                            }
                            objO = obj;
                            break;
                        case 18:
                            l3Var2.s(this.f45004n.e(t11, U(iS0)));
                            objO = obj;
                            break;
                        case 19:
                            l3Var2.o(this.f45004n.e(t11, U(iS0)));
                            objO = obj;
                            break;
                        case 20:
                            l3Var2.y(this.f45004n.e(t11, U(iS0)));
                            objO = obj;
                            break;
                        case 21:
                            l3Var2.x(this.f45004n.e(t11, U(iS0)));
                            objO = obj;
                            break;
                        case 22:
                            l3Var2.k(this.f45004n.e(t11, U(iS0)));
                            objO = obj;
                            break;
                        case 23:
                            l3Var2.C(this.f45004n.e(t11, U(iS0)));
                            objO = obj;
                            break;
                        case 24:
                            l3Var2.l(this.f45004n.e(t11, U(iS0)));
                            objO = obj;
                            break;
                        case 25:
                            l3Var2.f(this.f45004n.e(t11, U(iS0)));
                            objO = obj;
                            break;
                        case 26:
                            l0(t11, iS0, l3Var2);
                            objO = obj;
                            break;
                        case 27:
                            T t12 = t11;
                            try {
                                j0(t12, iS0, l3Var2, t(iF0), s0Var);
                                t11 = t12;
                                s0Var2 = s0Var;
                                objO = obj;
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                t11 = t12;
                                s0Var2 = s0Var;
                                objO = obj;
                                m4Var.getClass();
                                if (objO == null) {
                                }
                                if (!m4Var.m(objO, l3Var2)) {
                                }
                            }
                            break;
                        case 28:
                            l3Var2.r(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 29:
                            l3Var2.D(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 30:
                            List<Integer> listE = this.f45004n.e(t11, U(iS0));
                            l3Var2.z(listE);
                            objO = p3.C(iM, listE, r(iF0), obj, m4Var);
                            s0Var2 = s0Var;
                            break;
                        case 31:
                            l3Var2.v(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 32:
                            l3Var2.j(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 33:
                            l3Var2.h(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 34:
                            l3Var2.a(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 35:
                            l3Var2.s(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 36:
                            l3Var2.o(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 37:
                            l3Var2.y(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 38:
                            l3Var2.x(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 39:
                            l3Var2.k(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 40:
                            l3Var2.C(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 41:
                            l3Var2.l(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 42:
                            l3Var2.f(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 43:
                            l3Var2.D(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 44:
                            List<Integer> listE2 = this.f45004n.e(t11, U(iS0));
                            l3Var2.z(listE2);
                            objO = p3.C(iM, listE2, r(iF0), obj, m4Var);
                            s0Var2 = s0Var;
                            break;
                        case 45:
                            l3Var2.v(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 46:
                            l3Var2.j(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 47:
                            l3Var2.h(this.f45004n.e(t11, U(iS0)));
                            s0Var2 = s0Var;
                            objO = obj;
                            break;
                        case 48:
                            try {
                                l3Var2.a(this.f45004n.e(t11, U(iS0)));
                                s0Var2 = s0Var;
                                objO = obj;
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                s0Var2 = s0Var;
                                objO = obj;
                                m4Var.getClass();
                                if (objO == null) {
                                }
                                if (!m4Var.m(objO, l3Var2)) {
                                }
                            }
                            break;
                        case 49:
                            try {
                                try {
                                    i0(t10, U(iS0), l3Var, t(iF0), s0Var);
                                    t11 = t10;
                                    s0Var2 = s0Var;
                                    objO = obj;
                                } catch (Throwable th) {
                                    th = th;
                                    t11 = t10;
                                    objO = obj;
                                    while (i10 < this.f45002l) {
                                    }
                                    if (objO != null) {
                                    }
                                    throw th;
                                }
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                t11 = t10;
                                l3Var2 = l3Var;
                                objO = obj;
                                s0Var2 = s0Var;
                                m4Var.getClass();
                                if (objO == null) {
                                }
                                if (!m4Var.m(objO, l3Var2)) {
                                }
                            }
                            break;
                        case 50:
                            try {
                                M(t11, iF0, s(iF0), s0Var2, l3Var);
                                t11 = t10;
                                s0Var2 = s0Var;
                                objO = obj;
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                t11 = t10;
                                l3Var2 = l3Var;
                                s0Var2 = s0Var;
                                objO = obj;
                                m4Var.getClass();
                                if (objO == null) {
                                }
                                if (!m4Var.m(objO, l3Var2)) {
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                t11 = t10;
                                objO = obj;
                                while (i10 < this.f45002l) {
                                }
                                if (objO != null) {
                                }
                                throw th;
                            }
                            break;
                        case 51:
                            q4.q0(t11, U(iS0), Double.valueOf(l3Var2.readDouble()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 52:
                            q4.q0(t11, U(iS0), Float.valueOf(l3Var2.readFloat()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 53:
                            q4.q0(t11, U(iS0), Long.valueOf(l3Var2.t()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 54:
                            q4.q0(t11, U(iS0), Long.valueOf(l3Var2.i()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 55:
                            q4.q0(t11, U(iS0), Integer.valueOf(l3Var2.B()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 56:
                            q4.q0(t11, U(iS0), Long.valueOf(l3Var2.u()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 57:
                            q4.q0(t11, U(iS0), Integer.valueOf(l3Var2.E()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 58:
                            q4.q0(t11, U(iS0), Boolean.valueOf(l3Var2.w()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case org.objectweb.asm.w.f117752x /* 59 */:
                            k0(t11, iS0, l3Var2);
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 60:
                            if (H(t11, iM, iF0)) {
                                q4.q0(t11, U(iS0), p1.v(q4.O(t11, U(iS0)), l3Var2.M(t(iF0), s0Var2)));
                            } else {
                                q4.q0(t11, U(iS0), l3Var2.M(t(iF0), s0Var2));
                                n0(t11, iF0);
                            }
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 61:
                            q4.q0(t11, U(iS0), l3Var2.g());
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 62:
                            q4.q0(t11, U(iS0), Integer.valueOf(l3Var2.c()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 63:
                            int iD2 = l3Var2.d();
                            p1.e eVarR2 = r(iF0);
                            if (eVarR2 != null && !eVarR2.a(iD2)) {
                                objO = p3.Q(iM, iD2, obj, m4Var);
                            }
                            q4.q0(t11, U(iS0), Integer.valueOf(iD2));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 64:
                            q4.q0(t11, U(iS0), Integer.valueOf(l3Var2.H()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 65:
                            q4.q0(t11, U(iS0), Long.valueOf(l3Var2.b()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 66:
                            q4.q0(t11, U(iS0), Integer.valueOf(l3Var2.e()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case 67:
                            q4.q0(t11, U(iS0), Long.valueOf(l3Var2.F()));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        case org.objectweb.asm.d0.f117360p /* 68 */:
                            q4.q0(t11, U(iS0), l3Var2.J(t(iF0), s0Var2));
                            o0(t11, iM, iF0);
                            objO = obj;
                            break;
                        default:
                            objO = obj == null ? m4Var.n() : obj;
                            try {
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                m4Var.getClass();
                                if (objO == null) {
                                    objO = m4Var.f(t11);
                                }
                                if (!m4Var.m(objO, l3Var2)) {
                                    for (int i11 = this.f45001k; i11 < this.f45002l; i11++) {
                                        objO = o(t11, this.f45000j[i11], objO, m4Var);
                                    }
                                    if (objO == null) {
                                        return;
                                    }
                                    m4Var.o(t11, objO);
                                    return;
                                }
                            }
                            if (!m4Var.m(objO, l3Var2)) {
                                for (int i12 = this.f45001k; i12 < this.f45002l; i12++) {
                                    objO = o(t11, this.f45000j[i12], objO, m4Var);
                                }
                                if (objO == null) {
                                    return;
                                }
                            }
                            break;
                    }
                } else if (iM == Integer.MAX_VALUE) {
                    for (int i13 = this.f45001k; i13 < this.f45002l; i13++) {
                        objO = o(t11, this.f45000j[i13], objO, m4Var);
                    }
                    if (objO == null) {
                        return;
                    }
                } else {
                    if (this.f44996f) {
                        t0Var2 = t0Var;
                        objB = t0Var2.b(s0Var2, this.f44995e, iM);
                    } else {
                        t0Var2 = t0Var;
                        objB = null;
                    }
                    if (objB != null) {
                        if (c1VarD == null) {
                            try {
                                c1VarD = t0Var.d(t10);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        }
                        c1 c1Var = c1VarD;
                        objO = t0Var2.g(l3Var, objB, s0Var2, c1Var, objO, m4Var);
                        c1VarD = c1Var;
                    } else {
                        obj = objO;
                        try {
                            m4Var.getClass();
                            objO = obj == null ? m4Var.f(t11) : obj;
                            if (!m4Var.m(objO, l3Var)) {
                                for (int i14 = this.f45001k; i14 < this.f45002l; i14++) {
                                    objO = o(t11, this.f45000j[i14], objO, m4Var);
                                }
                                if (objO == null) {
                                    return;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            objO = obj;
                            while (i10 < this.f45002l) {
                            }
                            if (objO != null) {
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
            for (i10 = this.f45001k; i10 < this.f45002l; i10++) {
                objO = o(t11, this.f45000j[i10], objO, m4Var);
            }
            if (objO != null) {
                m4Var.o(t11, objO);
            }
            throw th;
        }
    }

    private final <K, V> void M(Object obj, int i10, Object obj2, s0 s0Var, l3 l3Var) throws IOException {
        long jS0 = s0(i10) & f44984t;
        Object objO = q4.O(obj, jS0);
        if (objO == null) {
            objO = this.f45007q.f(obj2);
            q4.q0(obj, jS0, objO);
        } else if (this.f45007q.h(objO)) {
            Object objF = this.f45007q.f(obj2);
            this.f45007q.a(objF, objO);
            q4.q0(obj, jS0, objF);
            objO = objF;
        }
        l3Var.Q(this.f45007q.e(objO), this.f45007q.b(obj2), s0Var);
    }

    private void N(T t10, T t11, int i10) {
        long jS0 = s0(i10) & f44984t;
        if (B(t11, i10)) {
            Object objO = q4.O(t10, jS0);
            Object objO2 = q4.O(t11, jS0);
            if (objO != null && objO2 != null) {
                q4.q0(t10, jS0, p1.v(objO, objO2));
                n0(t10, i10);
            } else if (objO2 != null) {
                q4.q0(t10, jS0, objO2);
                n0(t10, i10);
            }
        }
    }

    private void O(T t10, T t11, int i10) {
        int iS0 = s0(i10);
        int i11 = this.f44991a[i10];
        long j10 = iS0 & f44984t;
        if (H(t11, i11, i10)) {
            Object objO = q4.O(t10, j10);
            Object objO2 = q4.O(t11, j10);
            if (objO != null && objO2 != null) {
                q4.q0(t10, j10, p1.v(objO, objO2));
                o0(t10, i11, i10);
            } else if (objO2 != null) {
                q4.q0(t10, j10, objO2);
                o0(t10, i11, i10);
            }
        }
    }

    private void P(T t10, T t11, int i10) {
        int iS0 = s0(i10);
        long j10 = f44984t & iS0;
        int i11 = this.f44991a[i10];
        switch (r0(iS0)) {
            case 0:
                if (B(t11, i10)) {
                    q4.g0(t10, j10, q4.D(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 1:
                if (B(t11, i10)) {
                    q4.i0(t10, j10, q4.F(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 2:
                if (B(t11, i10)) {
                    q4.o0(t10, j10, q4.L(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 3:
                if (B(t11, i10)) {
                    q4.o0(t10, j10, q4.L(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 4:
                if (B(t11, i10)) {
                    q4.l0(t10, j10, q4.I(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 5:
                if (B(t11, i10)) {
                    q4.o0(t10, j10, q4.L(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 6:
                if (B(t11, i10)) {
                    q4.l0(t10, j10, q4.I(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 7:
                if (B(t11, i10)) {
                    q4.X(t10, j10, q4.u(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 8:
                if (B(t11, i10)) {
                    q4.q0(t10, j10, q4.O(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 9:
                N(t10, t11, i10);
                break;
            case 10:
                if (B(t11, i10)) {
                    q4.q0(t10, j10, q4.O(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 11:
                if (B(t11, i10)) {
                    q4.l0(t10, j10, q4.I(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 12:
                if (B(t11, i10)) {
                    q4.l0(t10, j10, q4.I(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 13:
                if (B(t11, i10)) {
                    q4.l0(t10, j10, q4.I(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 14:
                if (B(t11, i10)) {
                    q4.o0(t10, j10, q4.L(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 15:
                if (B(t11, i10)) {
                    q4.l0(t10, j10, q4.I(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 16:
                if (B(t11, i10)) {
                    q4.o0(t10, j10, q4.L(t11, j10));
                    n0(t10, i10);
                }
                break;
            case 17:
                N(t10, t11, i10);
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
                this.f45004n.d(t10, t11, j10);
                break;
            case 50:
                p3.I(this.f45007q, t10, t11, j10);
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
                if (H(t11, i11, i10)) {
                    q4.q0(t10, j10, q4.O(t11, j10));
                    o0(t10, i11, i10);
                }
                break;
            case 60:
                O(t10, t11, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (H(t11, i11, i10)) {
                    q4.q0(t10, j10, q4.O(t11, j10));
                    o0(t10, i11, i10);
                }
                break;
            case org.objectweb.asm.d0.f117360p /* 68 */:
                O(t10, t11, i10);
                break;
        }
    }

    static <T> o2<T> Q(Class<T> cls, g2 g2Var, v2 v2Var, w1 w1Var, m4<?, ?> m4Var, t0<?> t0Var, d2 d2Var) {
        return g2Var instanceof k3 ? S((k3) g2Var, v2Var, w1Var, m4Var, t0Var, d2Var) : R((z3) g2Var, v2Var, w1Var, m4Var, t0Var, d2Var);
    }

    static <T> o2<T> R(z3 z3Var, v2 v2Var, w1 w1Var, m4<?, ?> m4Var, t0<?> t0Var, d2 d2Var) {
        int iO;
        int iO2;
        int i10;
        boolean z10 = z3Var.i() == f3.PROTO3;
        x0[] x0VarArrD = z3Var.d();
        if (x0VarArrD.length == 0) {
            iO = 0;
            iO2 = 0;
        } else {
            iO = x0VarArrD[0].o();
            iO2 = x0VarArrD[x0VarArrD.length - 1].o();
        }
        int length = x0VarArrD.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i11 = 0;
        int i12 = 0;
        for (x0 x0Var : x0VarArrD) {
            if (x0Var.w() == d1.MAP) {
                i11++;
            } else if (x0Var.w().id() >= 18 && x0Var.w().id() <= 49) {
                i12++;
            }
        }
        int[] iArr2 = i11 > 0 ? new int[i11] : null;
        int[] iArr3 = i12 > 0 ? new int[i12] : null;
        int[] iArrC = z3Var.c();
        if (iArrC == null) {
            iArrC = f44988x;
        }
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i13 < x0VarArrD.length) {
            x0 x0Var2 = x0VarArrD[i13];
            int iO3 = x0Var2.o();
            q0(x0Var2, iArr, i14, z10, objArr);
            if (i15 < iArrC.length && iArrC[i15] == iO3) {
                iArrC[i15] = i14;
                i15++;
            }
            if (x0Var2.w() == d1.MAP) {
                iArr2[i16] = i14;
                i16++;
            } else {
                if (x0Var2.w().id() >= 18 && x0Var2.w().id() <= 49) {
                    i10 = i14;
                    iArr3[i17] = (int) q4.W(x0Var2.n());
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
            iArr2 = f44988x;
        }
        if (iArr3 == null) {
            iArr3 = f44988x;
        }
        int[] iArr4 = new int[iArrC.length + iArr2.length + iArr3.length];
        System.arraycopy(iArrC, 0, iArr4, 0, iArrC.length);
        System.arraycopy(iArr2, 0, iArr4, iArrC.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, iArrC.length + iArr2.length, iArr3.length);
        return new o2<>(iArr, objArr, iO, iO2, z3Var.b(), z10, true, iArr4, iArrC.length, iArrC.length + iArr2.length, v2Var, w1Var, m4Var, t0Var, d2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static <T> o2<T> S(k3 k3Var, v2 v2Var, w1 w1Var, m4<?, ?> m4Var, t0<?> t0Var, d2 d2Var) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i11;
        int i12;
        int i13;
        int[] iArr;
        int i14;
        char cCharAt;
        int i15;
        char cCharAt2;
        int i16;
        char cCharAt3;
        int i17;
        char cCharAt4;
        int i18;
        char cCharAt5;
        int i19;
        char cCharAt6;
        int i20;
        char cCharAt7;
        int i21;
        char cCharAt8;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z10;
        int i26;
        int iObjectFieldOffset;
        int i27;
        int i28;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        Field fieldM0;
        char cCharAt9;
        int i31;
        int i32;
        Field fieldM02;
        Field fieldM03;
        int i33;
        char cCharAt10;
        int i34;
        char cCharAt11;
        int i35;
        int i36;
        char cCharAt12;
        int i37;
        char cCharAt13;
        char cCharAt14;
        int i38 = 0;
        boolean z11 = k3Var.i() == f3.PROTO3;
        String strD = k3Var.d();
        int length = strD.length();
        int iCharAt4 = strD.charAt(0);
        if (iCharAt4 >= 55296) {
            int i39 = iCharAt4 & 8191;
            int i40 = 1;
            int i41 = 13;
            while (true) {
                i10 = i40 + 1;
                cCharAt14 = strD.charAt(i40);
                if (cCharAt14 < 55296) {
                    break;
                }
                i39 |= (cCharAt14 & 8191) << i41;
                i41 += 13;
                i40 = i10;
            }
            iCharAt4 = i39 | (cCharAt14 << i41);
        } else {
            i10 = 1;
        }
        int i42 = i10 + 1;
        int iCharAt5 = strD.charAt(i10);
        if (iCharAt5 >= 55296) {
            int i43 = iCharAt5 & 8191;
            int i44 = 13;
            while (true) {
                i37 = i42 + 1;
                cCharAt13 = strD.charAt(i42);
                if (cCharAt13 < 55296) {
                    break;
                }
                i43 |= (cCharAt13 & 8191) << i44;
                i44 += 13;
                i42 = i37;
            }
            iCharAt5 = i43 | (cCharAt13 << i44);
            i42 = i37;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            i13 = 0;
            iCharAt2 = 0;
            i11 = 0;
            iCharAt3 = 0;
            iArr = f44988x;
            i12 = 0;
        } else {
            int i45 = i42 + 1;
            int iCharAt6 = strD.charAt(i42);
            if (iCharAt6 >= 55296) {
                int i46 = iCharAt6 & 8191;
                int i47 = 13;
                while (true) {
                    i21 = i45 + 1;
                    cCharAt8 = strD.charAt(i45);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt8 & 8191) << i47;
                    i47 += 13;
                    i45 = i21;
                }
                iCharAt6 = i46 | (cCharAt8 << i47);
                i45 = i21;
            }
            int i48 = i45 + 1;
            int iCharAt7 = strD.charAt(i45);
            if (iCharAt7 >= 55296) {
                int i49 = iCharAt7 & 8191;
                int i50 = 13;
                while (true) {
                    i20 = i48 + 1;
                    cCharAt7 = strD.charAt(i48);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt7 & 8191) << i50;
                    i50 += 13;
                    i48 = i20;
                }
                iCharAt7 = i49 | (cCharAt7 << i50);
                i48 = i20;
            }
            int i51 = i48 + 1;
            iCharAt = strD.charAt(i48);
            if (iCharAt >= 55296) {
                int i52 = iCharAt & 8191;
                int i53 = 13;
                while (true) {
                    i19 = i51 + 1;
                    cCharAt6 = strD.charAt(i51);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i19;
                }
                iCharAt = i52 | (cCharAt6 << i53);
                i51 = i19;
            }
            int i54 = i51 + 1;
            int iCharAt8 = strD.charAt(i51);
            if (iCharAt8 >= 55296) {
                int i55 = iCharAt8 & 8191;
                int i56 = 13;
                while (true) {
                    i18 = i54 + 1;
                    cCharAt5 = strD.charAt(i54);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i18;
                }
                iCharAt8 = i55 | (cCharAt5 << i56);
                i54 = i18;
            }
            int i57 = i54 + 1;
            int iCharAt9 = strD.charAt(i54);
            if (iCharAt9 >= 55296) {
                int i58 = iCharAt9 & 8191;
                int i59 = 13;
                while (true) {
                    i17 = i57 + 1;
                    cCharAt4 = strD.charAt(i57);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt4 & 8191) << i59;
                    i59 += 13;
                    i57 = i17;
                }
                iCharAt9 = i58 | (cCharAt4 << i59);
                i57 = i17;
            }
            int i60 = i57 + 1;
            iCharAt2 = strD.charAt(i57);
            if (iCharAt2 >= 55296) {
                int i61 = iCharAt2 & 8191;
                int i62 = 13;
                while (true) {
                    i16 = i60 + 1;
                    cCharAt3 = strD.charAt(i60);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt3 & 8191) << i62;
                    i62 += 13;
                    i60 = i16;
                }
                iCharAt2 = i61 | (cCharAt3 << i62);
                i60 = i16;
            }
            int i63 = i60 + 1;
            int iCharAt10 = strD.charAt(i60);
            if (iCharAt10 >= 55296) {
                int i64 = iCharAt10 & 8191;
                int i65 = 13;
                while (true) {
                    i15 = i63 + 1;
                    cCharAt2 = strD.charAt(i63);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt2 & 8191) << i65;
                    i65 += 13;
                    i63 = i15;
                }
                iCharAt10 = i64 | (cCharAt2 << i65);
                i63 = i15;
            }
            int i66 = i63 + 1;
            iCharAt3 = strD.charAt(i63);
            if (iCharAt3 >= 55296) {
                int i67 = iCharAt3 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i14 = i68 + 1;
                    cCharAt = strD.charAt(i68);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i67 |= (cCharAt & 8191) << i69;
                    i69 += 13;
                    i68 = i14;
                }
                iCharAt3 = i67 | (cCharAt << i69);
                i66 = i14;
            }
            int[] iArr2 = new int[iCharAt3 + iCharAt2 + iCharAt10];
            i11 = (iCharAt6 * 2) + iCharAt7;
            i12 = iCharAt8;
            i13 = iCharAt9;
            iArr = iArr2;
            i38 = iCharAt6;
            i42 = i66;
        }
        Unsafe unsafe = f44990z;
        Object[] objArrC = k3Var.c();
        Class<?> cls = k3Var.b().getClass();
        int[] iArr3 = new int[i13 * 3];
        int i70 = i38;
        Object[] objArr = new Object[i13 * 2];
        int i71 = iCharAt2 + iCharAt3;
        int i72 = i71;
        int i73 = iCharAt3;
        int i74 = 0;
        int i75 = 0;
        while (i42 < length) {
            int i76 = i42 + 1;
            int iCharAt11 = strD.charAt(i42);
            int i77 = length;
            if (iCharAt11 >= 55296) {
                int i78 = iCharAt11 & 8191;
                int i79 = i76;
                int i80 = 13;
                while (true) {
                    i36 = i79 + 1;
                    cCharAt12 = strD.charAt(i79);
                    i22 = iCharAt4;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i78 |= (cCharAt12 & 8191) << i80;
                    i80 += 13;
                    i79 = i36;
                    iCharAt4 = i22;
                }
                iCharAt11 = i78 | (cCharAt12 << i80);
                i23 = i36;
            } else {
                i22 = iCharAt4;
                i23 = i76;
            }
            int i81 = i23 + 1;
            int iCharAt12 = strD.charAt(i23);
            if (iCharAt12 >= 55296) {
                int i82 = iCharAt12 & 8191;
                int i83 = i81;
                int i84 = 13;
                while (true) {
                    i34 = i83 + 1;
                    cCharAt11 = strD.charAt(i83);
                    i35 = i82;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i82 = i35 | ((cCharAt11 & 8191) << i84);
                    i84 += 13;
                    i83 = i34;
                }
                iCharAt12 = i35 | (cCharAt11 << i84);
                i24 = i34;
            } else {
                i24 = i81;
            }
            int[] iArr4 = iArr3;
            int i85 = iCharAt12 & 255;
            int i86 = iCharAt11;
            if ((iCharAt12 & 1024) != 0) {
                iArr[i75] = i74;
                i75++;
            }
            int i87 = i12;
            if (i85 >= 51) {
                int i88 = i24 + 1;
                int iCharAt13 = strD.charAt(i24);
                char c10 = 55296;
                if (iCharAt13 >= 55296) {
                    int i89 = iCharAt13 & 8191;
                    int i90 = 13;
                    while (true) {
                        i33 = i88 + 1;
                        cCharAt10 = strD.charAt(i88);
                        if (cCharAt10 < c10) {
                            break;
                        }
                        i89 |= (cCharAt10 & 8191) << i90;
                        i90 += 13;
                        i88 = i33;
                        c10 = 55296;
                    }
                    iCharAt13 = i89 | (cCharAt10 << i90);
                    i88 = i33;
                }
                int i91 = i85 - 51;
                int i92 = iCharAt13;
                if (i91 == 9 || i91 == 17) {
                    i32 = i88;
                    objArr[n2.a(i74, 3, 2, 1)] = objArrC[i11];
                    i11++;
                } else if (i91 == 12 && (i22 & 1) == 1) {
                    i32 = i88;
                    objArr[n2.a(i74, 3, 2, 1)] = objArrC[i11];
                    i11++;
                } else {
                    i32 = i88;
                }
                int i93 = i92 * 2;
                Object obj = objArrC[i93];
                if (obj instanceof Field) {
                    fieldM02 = (Field) obj;
                } else {
                    fieldM02 = m0(cls, (String) obj);
                    objArrC[i93] = fieldM02;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldM02);
                int i94 = i93 + 1;
                Object obj2 = objArrC[i94];
                if (obj2 instanceof Field) {
                    fieldM03 = (Field) obj2;
                } else {
                    fieldM03 = m0(cls, (String) obj2);
                    objArrC[i94] = fieldM03;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldM03);
                z10 = z11;
                i29 = i11;
                i27 = i32;
                i25 = iCharAt;
                iObjectFieldOffset2 = iObjectFieldOffset4;
                i30 = iObjectFieldOffset3;
                i28 = 0;
            } else {
                int i95 = i11 + 1;
                Field fieldM04 = m0(cls, (String) objArrC[i11]);
                if (i85 == 9 || i85 == 17) {
                    i25 = iCharAt;
                    z10 = z11;
                    objArr[n2.a(i74, 3, 2, 1)] = fieldM04.getType();
                } else {
                    if (i85 == 27 || i85 == 49) {
                        i25 = iCharAt;
                        z10 = z11;
                        i31 = i11 + 2;
                        objArr[n2.a(i74, 3, 2, 1)] = objArrC[i95];
                    } else if (i85 == 12 || i85 == 30 || i85 == 44) {
                        i25 = iCharAt;
                        if ((i22 & 1) == 1) {
                            z10 = z11;
                            i31 = i11 + 2;
                            objArr[n2.a(i74, 3, 2, 1)] = objArrC[i95];
                        } else {
                            z10 = z11;
                        }
                    } else if (i85 == 50) {
                        int i96 = i73 + 1;
                        iArr[i73] = i74;
                        int i97 = (i74 / 3) * 2;
                        int i98 = i11 + 2;
                        objArr[i97] = objArrC[i95];
                        if ((iCharAt12 & 2048) != 0) {
                            i26 = i11 + 3;
                            objArr[i97 + 1] = objArrC[i98];
                            i25 = iCharAt;
                            z10 = z11;
                            i73 = i96;
                        } else {
                            z10 = z11;
                            i26 = i98;
                            i73 = i96;
                            i25 = iCharAt;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM04);
                        if ((i22 & 1) != 1 || i85 > 17) {
                            i27 = i24;
                            i28 = 0;
                            iObjectFieldOffset2 = 0;
                        } else {
                            int i99 = i24 + 1;
                            int iCharAt14 = strD.charAt(i24);
                            if (iCharAt14 >= 55296) {
                                int i100 = iCharAt14 & 8191;
                                int i101 = 13;
                                while (true) {
                                    i27 = i99 + 1;
                                    cCharAt9 = strD.charAt(i99);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i100 |= (cCharAt9 & 8191) << i101;
                                    i101 += 13;
                                    i99 = i27;
                                }
                                iCharAt14 = i100 | (cCharAt9 << i101);
                            } else {
                                i27 = i99;
                            }
                            int i102 = (iCharAt14 / 32) + (i70 * 2);
                            Object obj3 = objArrC[i102];
                            if (obj3 instanceof Field) {
                                fieldM0 = (Field) obj3;
                            } else {
                                fieldM0 = m0(cls, (String) obj3);
                                objArrC[i102] = fieldM0;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldM0);
                            i28 = iCharAt14 % 32;
                        }
                        if (i85 >= 18 || i85 > 49) {
                            i29 = i26;
                            i30 = iObjectFieldOffset;
                        } else {
                            iArr[i72] = iObjectFieldOffset;
                            i29 = i26;
                            i30 = iObjectFieldOffset;
                            i72++;
                        }
                    } else {
                        i25 = iCharAt;
                        z10 = z11;
                    }
                    i26 = i31;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM04);
                    if ((i22 & 1) != 1) {
                        i27 = i24;
                        i28 = 0;
                        iObjectFieldOffset2 = 0;
                        if (i85 >= 18) {
                            i29 = i26;
                            i30 = iObjectFieldOffset;
                        }
                    }
                }
                i26 = i95;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldM04);
                if ((i22 & 1) != 1) {
                }
            }
            int i103 = i74 + 1;
            iArr4[i74] = i86;
            int i104 = i74 + 2;
            iArr4[i103] = ((iCharAt12 & 256) != 0 ? 268435456 : 0) | ((iCharAt12 & 512) != 0 ? 536870912 : 0) | (i85 << 20) | i30;
            i74 += 3;
            iArr4[i104] = (i28 << 20) | iObjectFieldOffset2;
            i11 = i29;
            z11 = z10;
            iArr3 = iArr4;
            length = i77;
            iCharAt4 = i22;
            iCharAt = i25;
            i42 = i27;
            i12 = i87;
        }
        return new o2<>(iArr3, objArr, iCharAt, i12, k3Var.b(), z11, false, iArr, iCharAt3, i71, v2Var, w1Var, m4Var, t0Var, d2Var);
    }

    private int T(int i10) {
        return this.f44991a[i10];
    }

    private static long U(int i10) {
        return i10 & f44984t;
    }

    private static <T> boolean V(T t10, long j10) {
        return ((Boolean) q4.O(t10, j10)).booleanValue();
    }

    private static <T> double W(T t10, long j10) {
        return ((Double) q4.O(t10, j10)).doubleValue();
    }

    private static <T> float X(T t10, long j10) {
        return ((Float) q4.O(t10, j10)).floatValue();
    }

    private static <T> int Y(T t10, long j10) {
        return ((Integer) q4.O(t10, j10)).intValue();
    }

    private static <T> long Z(T t10, long j10) {
        return ((Long) q4.O(t10, j10)).longValue();
    }

    private <K, V> int a0(T t10, byte[] bArr, int i10, int i11, int i12, long j10, l.b bVar) throws IOException {
        Unsafe unsafe = f44990z;
        Object objS = s(i12);
        Object object = unsafe.getObject(t10, j10);
        if (this.f45007q.h(object)) {
            Object objF = this.f45007q.f(objS);
            this.f45007q.a(objF, object);
            unsafe.putObject(t10, j10, objF);
            object = objF;
        }
        return k(bArr, i10, i11, this.f45007q.b(objS), this.f45007q.e(object), bVar);
    }

    private int b0(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, l.b bVar) throws IOException {
        Object object;
        Unsafe unsafe = f44990z;
        long j11 = this.f44991a[i17 + 2] & f44984t;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Double.valueOf(l.d(bArr, i10)));
                int i18 = i10 + 8;
                unsafe.putInt(t10, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Float.valueOf(l.l(bArr, i10)));
                int i19 = i10 + 4;
                unsafe.putInt(t10, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iL = l.L(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Long.valueOf(bVar.f44905b));
                unsafe.putInt(t10, j11, i13);
                return iL;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int I = l.I(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Integer.valueOf(bVar.f44904a));
                unsafe.putInt(t10, j11, i13);
                return I;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Long.valueOf(l.j(bArr, i10)));
                int i20 = i10 + 8;
                unsafe.putInt(t10, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Integer.valueOf(l.h(bArr, i10)));
                int i21 = i10 + 4;
                unsafe.putInt(t10, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iL2 = l.L(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Boolean.valueOf(bVar.f44905b != 0));
                unsafe.putInt(t10, j11, i13);
                return iL2;
            case org.objectweb.asm.w.f117752x /* 59 */:
                if (i14 != 2) {
                    return i10;
                }
                int I2 = l.I(bArr, i10, bVar);
                int i22 = bVar.f44904a;
                if (i22 == 0) {
                    unsafe.putObject(t10, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !r4.u(bArr, I2, I2 + i22)) {
                        throw InvalidProtocolBufferException.d();
                    }
                    unsafe.putObject(t10, j10, new String(bArr, I2, i22, p1.f45010a));
                    I2 += i22;
                }
                unsafe.putInt(t10, j11, i13);
                return I2;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                int iP = l.p(t(i17), bArr, i10, i11, bVar);
                object = unsafe.getInt(t10, j11) == i13 ? unsafe.getObject(t10, j10) : null;
                if (object == null) {
                    unsafe.putObject(t10, j10, bVar.f44906c);
                } else {
                    unsafe.putObject(t10, j10, p1.v(object, bVar.f44906c));
                }
                unsafe.putInt(t10, j11, i13);
                return iP;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iB = l.b(bArr, i10, bVar);
                unsafe.putObject(t10, j10, bVar.f44906c);
                unsafe.putInt(t10, j11, i13);
                return iB;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int I3 = l.I(bArr, i10, bVar);
                int i23 = bVar.f44904a;
                p1.e eVarR = r(i17);
                if (eVarR != null && !eVarR.a(i23)) {
                    u(t10).r(i12, Long.valueOf(i23));
                    return I3;
                }
                unsafe.putObject(t10, j10, Integer.valueOf(i23));
                unsafe.putInt(t10, j11, i13);
                return I3;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int I4 = l.I(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Integer.valueOf(z.b(bVar.f44904a)));
                unsafe.putInt(t10, j11, i13);
                return I4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iL3 = l.L(bArr, i10, bVar);
                unsafe.putObject(t10, j10, Long.valueOf(z.c(bVar.f44905b)));
                unsafe.putInt(t10, j11, i13);
                return iL3;
            case org.objectweb.asm.d0.f117360p /* 68 */:
                if (i14 == 3) {
                    int iN = l.n(t(i17), bArr, i10, i11, (i12 & (-8)) | 4, bVar);
                    object = unsafe.getInt(t10, j11) == i13 ? unsafe.getObject(t10, j10) : null;
                    if (object == null) {
                        unsafe.putObject(t10, j10, bVar.f44906c);
                    } else {
                        unsafe.putObject(t10, j10, p1.v(object, bVar.f44906c));
                    }
                    unsafe.putInt(t10, j11, i13);
                    return iN;
                }
                break;
        }
        return i10;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0056. Please report as an issue. */
    private int d0(T t10, byte[] bArr, int i10, int i11, l.b bVar) throws IOException {
        Unsafe unsafe;
        int i12;
        int i13;
        int i14;
        boolean z10;
        Unsafe unsafe2;
        boolean z11;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z12;
        boolean z13;
        int iL;
        T t11;
        o2<T> o2Var = this;
        byte[] bArr2 = bArr;
        int i19 = i11;
        l.b bVar2 = bVar;
        Unsafe unsafe3 = f44990z;
        int i20 = -1;
        int iG = i10;
        int i21 = -1;
        int i22 = 0;
        while (iG < i19) {
            int iH = iG + 1;
            int i23 = bArr2[iG];
            if (i23 < 0) {
                iH = l.H(i23, bArr2, iH, bVar2);
                i23 = bVar2.f44904a;
            }
            int i24 = iH;
            int i25 = i23;
            int i26 = (i25 == true ? 1 : 0) >>> 3;
            int i27 = (i25 == true ? 1 : 0) & 7;
            int iG0 = i26 > i21 ? o2Var.g0(i26, i22 / 3) : o2Var.f0(i26);
            if (iG0 == i20) {
                unsafe = unsafe3;
                i12 = i24;
                i13 = i26;
                i14 = 0;
                z10 = i25 == true ? 1 : 0;
            } else {
                int i28 = o2Var.f44991a[iG0 + 1];
                int iR0 = r0(i28);
                long j10 = f44984t & i28;
                if (iR0 <= 17) {
                    switch (iR0) {
                        case 0:
                            unsafe2 = unsafe3;
                            if (i27 != 1) {
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                q4.g0(t10, j10, Double.longBitsToDouble(l.j(bArr2, i24)));
                                iG = i24 + 8;
                                unsafe3 = unsafe2;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        case 1:
                            unsafe2 = unsafe3;
                            if (i27 != 5) {
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                q4.i0(t10, j10, Float.intBitsToFloat(l.h(bArr2, i24)));
                                iG = i24 + 4;
                                unsafe3 = unsafe2;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        case 2:
                        case 3:
                            unsafe2 = unsafe3;
                            if (i27 != 0) {
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                iL = l.L(bArr2, i24, bVar2);
                                t11 = t10;
                                unsafe3 = unsafe2;
                                unsafe3.putLong(t11, j10, bVar2.f44905b);
                                unsafe3 = unsafe3;
                                iG = iL;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        case 4:
                        case 11:
                            unsafe2 = unsafe3;
                            if (i27 != 0) {
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                iG = l.I(bArr2, i24, bVar2);
                                unsafe2.putInt(t10, j10, bVar2.f44904a);
                                unsafe3 = unsafe2;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        case 5:
                        case 14:
                            unsafe2 = unsafe3;
                            if (i27 != 1) {
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                unsafe2.putLong(t10, j10, l.j(bArr2, i24));
                                unsafe2 = unsafe2;
                                iG = i24 + 8;
                                unsafe3 = unsafe2;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        case 6:
                        case 13:
                            unsafe2 = unsafe3;
                            bArr2 = bArr;
                            if (i27 != 5) {
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                unsafe2.putInt(t10, j10, l.h(bArr2, i24));
                                iG = i24 + 4;
                                unsafe3 = unsafe2;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        case 7:
                            unsafe2 = unsafe3;
                            if (i27 != 0) {
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                iG = l.L(bArr2, i24, bVar2);
                                q4.X(t10, j10, bVar2.f44905b != 0);
                                bArr2 = bArr;
                                unsafe3 = unsafe2;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        case 8:
                            unsafe2 = unsafe3;
                            if (i27 != 2) {
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                iG = (536870912 & i28) == 0 ? l.C(bArr2, i24, bVar2) : l.F(bArr2, i24, bVar2);
                                unsafe2.putObject(t10, j10, bVar2.f44906c);
                                unsafe3 = unsafe2;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        case 9:
                            unsafe2 = unsafe3;
                            if (i27 != 2) {
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                iG = l.p(o2Var.t(iG0), bArr2, i24, i19, bVar2);
                                Object object = unsafe2.getObject(t10, j10);
                                if (object == null) {
                                    unsafe2.putObject(t10, j10, bVar2.f44906c);
                                } else {
                                    unsafe2.putObject(t10, j10, p1.v(object, bVar2.f44906c));
                                }
                                unsafe3 = unsafe2;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        case 10:
                            unsafe2 = unsafe3;
                            if (i27 != 2) {
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                iG = l.b(bArr2, i24, bVar2);
                                unsafe2.putObject(t10, j10, bVar2.f44906c);
                                unsafe3 = unsafe2;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        case 12:
                            unsafe2 = unsafe3;
                            if (i27 != 0) {
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                iG = l.I(bArr2, i24, bVar2);
                                unsafe2.putInt(t10, j10, bVar2.f44904a);
                                unsafe3 = unsafe2;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        case 15:
                            unsafe2 = unsafe3;
                            if (i27 != 0) {
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                iG = l.I(bArr2, i24, bVar2);
                                unsafe2.putInt(t10, j10, z.b(bVar2.f44904a));
                                unsafe3 = unsafe2;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        case 16:
                            if (i27 != 0) {
                                unsafe2 = unsafe3;
                                unsafe = unsafe2;
                                i18 = i24;
                                i17 = i26;
                                i16 = iG0;
                                z13 = i25 == true ? 1 : 0;
                            } else {
                                iL = l.L(bArr2, i24, bVar2);
                                t11 = t10;
                                unsafe3.putLong(t11, j10, z.c(bVar2.f44905b));
                                unsafe3 = unsafe3;
                                iG = iL;
                                i21 = i26;
                                i22 = iG0;
                                i20 = -1;
                            }
                            break;
                        default:
                            unsafe = unsafe3;
                            i18 = i24;
                            i17 = i26;
                            i16 = iG0;
                            z13 = i25 == true ? 1 : 0;
                            break;
                    }
                } else {
                    unsafe2 = unsafe3;
                    if (iR0 != 27) {
                        unsafe = unsafe2;
                        if (iR0 <= 49) {
                            int iE0 = o2Var.e0(t10, bArr, i24, i11, i25 == true ? 1 : 0, i26, i27, iG0, i28, iR0, j10, bVar);
                            z11 = i25 == true ? 1 : 0;
                            i15 = iG0;
                            if (iE0 != i24) {
                                o2Var = this;
                                i19 = i11;
                                bVar2 = bVar;
                                i22 = i15;
                                iG = iE0;
                                i21 = i26;
                            } else {
                                i12 = iE0;
                                i13 = i26;
                                i14 = i15;
                                z10 = z11;
                            }
                        } else {
                            i16 = iG0;
                            i17 = i26;
                            boolean z14 = i25 == true ? 1 : 0;
                            if (iR0 != 50) {
                                i13 = i17;
                                int iB0 = b0(t10, bArr, i24, i11, z14 ? 1 : 0, i13, i27, i28, iR0, j10, i16, bVar);
                                z11 = z14 ? 1 : 0;
                                i15 = i16;
                                if (iB0 != i24) {
                                    o2Var = this;
                                    i19 = i11;
                                    bVar2 = bVar;
                                    i22 = i15;
                                    i21 = i13;
                                    iG = iB0;
                                } else {
                                    i12 = iB0;
                                    i14 = i15;
                                    z10 = z11;
                                }
                            } else if (i27 == 2) {
                                int iA0 = a0(t10, bArr, i24, i11, i16, j10, bVar);
                                if (iA0 != i24) {
                                    o2Var = this;
                                    bArr2 = bArr;
                                    i19 = i11;
                                    bVar2 = bVar;
                                    i22 = i16;
                                    iG = iA0;
                                    i21 = i17;
                                } else {
                                    i14 = i16;
                                    i12 = iA0;
                                    z12 = z14;
                                    i13 = i17;
                                    z10 = z12;
                                }
                            } else {
                                i18 = i24;
                                z13 = z14;
                            }
                        }
                        unsafe3 = unsafe;
                        i20 = -1;
                        bArr2 = bArr;
                    } else if (i27 == 2) {
                        p1.k kVarA2 = (p1.k) unsafe2.getObject(t10, j10);
                        if (!kVarA2.b0()) {
                            int size = kVarA2.size();
                            kVarA2 = kVarA2.a2(size == 0 ? 10 : size * 2);
                            unsafe2.putObject(t10, j10, kVarA2);
                        }
                        unsafe = unsafe2;
                        iG = l.q(o2Var.t(iG0), i25 == true ? 1 : 0, bArr2, i24, i19, kVarA2, bVar2);
                        bArr2 = bArr;
                        i19 = i11;
                        bVar2 = bVar;
                        i21 = i26;
                        i22 = iG0;
                    } else {
                        unsafe = unsafe2;
                        i18 = i24;
                        i17 = i26;
                        i16 = iG0;
                        z13 = i25 == true ? 1 : 0;
                    }
                    unsafe3 = unsafe;
                    i20 = -1;
                }
                i12 = i18;
                i14 = i16;
                z12 = z13;
                i13 = i17;
                z10 = z12;
            }
            iG = l.G(z10 ? 1 : 0, bArr, i12, i11, u(t10), bVar);
            o2Var = this;
            bVar2 = bVar;
            i19 = i11;
            i21 = i13;
            i22 = i14;
            unsafe3 = unsafe;
            i20 = -1;
            bArr2 = bArr;
        }
        if (iG == i19) {
            return iG;
        }
        throw InvalidProtocolBufferException.h();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    private int e0(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, l.b bVar) throws IOException {
        int iJ;
        Unsafe unsafe = f44990z;
        p1.k kVarA2 = (p1.k) unsafe.getObject(t10, j11);
        if (!kVarA2.b0()) {
            int size = kVarA2.size();
            kVarA2 = kVarA2.a2(size == 0 ? 10 : size * 2);
            unsafe.putObject(t10, j11, kVarA2);
        }
        p1.k kVar = kVarA2;
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    return l.s(bArr, i10, kVar, bVar);
                }
                if (i14 == 1) {
                    return l.e(i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            case 19:
            case 36:
                if (i14 == 2) {
                    return l.v(bArr, i10, kVar, bVar);
                }
                if (i14 == 5) {
                    return l.m(i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    return l.z(bArr, i10, kVar, bVar);
                }
                if (i14 == 0) {
                    return l.M(i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 == 2) {
                    return l.y(bArr, i10, kVar, bVar);
                }
                if (i14 == 0) {
                    return l.J(i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    return l.u(bArr, i10, kVar, bVar);
                }
                if (i14 == 1) {
                    return l.k(i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    return l.t(bArr, i10, kVar, bVar);
                }
                if (i14 == 5) {
                    return l.i(i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            case 25:
            case 42:
                if (i14 == 2) {
                    return l.r(bArr, i10, kVar, bVar);
                }
                if (i14 == 0) {
                    return l.a(i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            case 26:
                if (i14 == 2) {
                    return (j10 & 536870912) == 0 ? l.D(i12, bArr, i10, i11, kVar, bVar) : l.E(i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            case 27:
                if (i14 == 2) {
                    return l.q(t(i15), i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            case 28:
                if (i14 == 2) {
                    return l.c(i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        iJ = l.J(i12, bArr, i10, i11, kVar, bVar);
                    }
                    return i10;
                }
                iJ = l.y(bArr, i10, kVar, bVar);
                i1 i1Var = (i1) t10;
                n4 n4Var = i1Var.unknownFields;
                if (n4Var == n4.e()) {
                    n4Var = null;
                }
                n4 n4Var2 = (n4) p3.C(i13, kVar, r(i15), n4Var, this.f45005o);
                if (n4Var2 != null) {
                    i1Var.unknownFields = n4Var2;
                }
                return iJ;
            case 33:
            case 47:
                if (i14 == 2) {
                    return l.w(bArr, i10, kVar, bVar);
                }
                if (i14 == 0) {
                    return l.A(i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            case 34:
            case 48:
                if (i14 == 2) {
                    return l.x(bArr, i10, kVar, bVar);
                }
                if (i14 == 0) {
                    return l.B(i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            case 49:
                if (i14 == 3) {
                    return l.o(t(i15), i12, bArr, i10, i11, kVar, bVar);
                }
                return i10;
            default:
                return i10;
        }
    }

    private int f0(int i10) {
        if (i10 < this.f44993c || i10 > this.f44994d) {
            return -1;
        }
        return p0(i10, 0);
    }

    private int g0(int i10, int i11) {
        if (i10 < this.f44993c || i10 > this.f44994d) {
            return -1;
        }
        return p0(i10, i11);
    }

    private int h0(int i10) {
        return this.f44991a[i10 + 2];
    }

    private boolean i(T t10, T t11, int i10) {
        return B(t10, i10) == B(t11, i10);
    }

    private <E> void i0(Object obj, long j10, l3 l3Var, n3<E> n3Var, s0 s0Var) throws IOException {
        l3Var.R(this.f45004n.e(obj, j10), n3Var, s0Var);
    }

    private static <T> boolean j(T t10, long j10) {
        return q4.u(t10, j10);
    }

    private <E> void j0(Object obj, int i10, l3 l3Var, n3<E> n3Var, s0 s0Var) throws IOException {
        l3Var.N(this.f45004n.e(obj, i10 & f44984t), n3Var, s0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int k(byte[] bArr, int i10, int i11, b2.b<K, V> bVar, Map<K, V> map, l.b bVar2) throws IOException {
        int I = l.I(bArr, i10, bVar2);
        int i12 = bVar2.f44904a;
        if (i12 < 0 || i12 > i11 - I) {
            throw InvalidProtocolBufferException.l();
        }
        int i13 = I + i12;
        Object obj = bVar.f44816b;
        Object obj2 = bVar.f44818d;
        while (I < i13) {
            int iH = I + 1;
            int i14 = bArr[I];
            if (i14 < 0) {
                iH = l.H(i14, bArr, iH, bVar2);
                i14 = bVar2.f44904a;
            }
            int i15 = iH;
            int i16 = i14 >>> 3;
            int i17 = i14 & 7;
            if (i16 != 1) {
                if (i16 == 2 && i17 == bVar.f44817c.b()) {
                    I = l(bArr, i15, i11, bVar.f44817c, bVar.f44818d.getClass(), bVar2);
                    obj2 = bVar2.f44906c;
                } else {
                    I = l.N(i14, bArr, i15, i11, bVar2);
                }
            } else if (i17 == bVar.f44815a.b()) {
                I = l(bArr, i15, i11, bVar.f44815a, null, bVar2);
                obj = bVar2.f44906c;
            } else {
                I = l.N(i14, bArr, i15, i11, bVar2);
            }
        }
        if (I != i13) {
            throw InvalidProtocolBufferException.h();
        }
        map.put(obj, obj2);
        return i13;
    }

    private void k0(Object obj, int i10, l3 l3Var) throws IOException {
        if (A(i10)) {
            q4.q0(obj, i10 & f44984t, l3Var.I());
        } else if (this.f44997g) {
            q4.q0(obj, i10 & f44984t, l3Var.G());
        } else {
            q4.q0(obj, i10 & f44984t, l3Var.g());
        }
    }

    private int l(byte[] bArr, int i10, int i11, u4.b bVar, Class<?> cls, l.b bVar2) throws IOException {
        switch (a.f45008a[bVar.ordinal()]) {
            case 1:
                int iL = l.L(bArr, i10, bVar2);
                bVar2.f44906c = Boolean.valueOf(bVar2.f44905b != 0);
                return iL;
            case 2:
                return l.b(bArr, i10, bVar2);
            case 3:
                bVar2.f44906c = Double.valueOf(l.d(bArr, i10));
                return i10 + 8;
            case 4:
            case 5:
                bVar2.f44906c = Integer.valueOf(l.h(bArr, i10));
                return i10 + 4;
            case 6:
            case 7:
                bVar2.f44906c = Long.valueOf(l.j(bArr, i10));
                return i10 + 8;
            case 8:
                bVar2.f44906c = Float.valueOf(l.l(bArr, i10));
                return i10 + 4;
            case 9:
            case 10:
            case 11:
                int I = l.I(bArr, i10, bVar2);
                bVar2.f44906c = Integer.valueOf(bVar2.f44904a);
                return I;
            case 12:
            case 13:
                int iL2 = l.L(bArr, i10, bVar2);
                bVar2.f44906c = Long.valueOf(bVar2.f44905b);
                return iL2;
            case 14:
                return l.p(g3.a().i(cls), bArr, i10, i11, bVar2);
            case 15:
                int I2 = l.I(bArr, i10, bVar2);
                bVar2.f44906c = Integer.valueOf(z.b(bVar2.f44904a));
                return I2;
            case 16:
                int iL3 = l.L(bArr, i10, bVar2);
                bVar2.f44906c = Long.valueOf(z.c(bVar2.f44905b));
                return iL3;
            case 17:
                return l.F(bArr, i10, bVar2);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private void l0(Object obj, int i10, l3 l3Var) throws IOException {
        if (A(i10)) {
            l3Var.A(this.f45004n.e(obj, i10 & f44984t));
        } else {
            l3Var.n(this.f45004n.e(obj, i10 & f44984t));
        }
    }

    private static <T> double m(T t10, long j10) {
        return q4.D(t10, j10);
    }

    private static Field m0(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbA = androidx.appcompat.view.g.a("Field ", str, " for ");
            m2.a(cls, sbA, " not found. Known fields are ");
            sbA.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbA.toString());
        }
    }

    private boolean n(T t10, T t11, int i10) {
        int iS0 = s0(i10);
        long j10 = f44984t & iS0;
        switch (r0(iS0)) {
            case 0:
                if (!i(t10, t11, i10) || Double.doubleToLongBits(q4.D(t10, j10)) != Double.doubleToLongBits(q4.D(t11, j10))) {
                }
                break;
            case 1:
                if (!i(t10, t11, i10) || Float.floatToIntBits(q4.F(t10, j10)) != Float.floatToIntBits(q4.F(t11, j10))) {
                }
                break;
            case 2:
                if (!i(t10, t11, i10) || q4.L(t10, j10) != q4.L(t11, j10)) {
                }
                break;
            case 3:
                if (!i(t10, t11, i10) || q4.L(t10, j10) != q4.L(t11, j10)) {
                }
                break;
            case 4:
                if (!i(t10, t11, i10) || q4.I(t10, j10) != q4.I(t11, j10)) {
                }
                break;
            case 5:
                if (!i(t10, t11, i10) || q4.L(t10, j10) != q4.L(t11, j10)) {
                }
                break;
            case 6:
                if (!i(t10, t11, i10) || q4.I(t10, j10) != q4.I(t11, j10)) {
                }
                break;
            case 7:
                if (!i(t10, t11, i10) || q4.u(t10, j10) != q4.u(t11, j10)) {
                }
                break;
            case 8:
                if (!i(t10, t11, i10) || !p3.N(q4.O(t10, j10), q4.O(t11, j10))) {
                }
                break;
            case 9:
                if (!i(t10, t11, i10) || !p3.N(q4.O(t10, j10), q4.O(t11, j10))) {
                }
                break;
            case 10:
                if (!i(t10, t11, i10) || !p3.N(q4.O(t10, j10), q4.O(t11, j10))) {
                }
                break;
            case 11:
                if (!i(t10, t11, i10) || q4.I(t10, j10) != q4.I(t11, j10)) {
                }
                break;
            case 12:
                if (!i(t10, t11, i10) || q4.I(t10, j10) != q4.I(t11, j10)) {
                }
                break;
            case 13:
                if (!i(t10, t11, i10) || q4.I(t10, j10) != q4.I(t11, j10)) {
                }
                break;
            case 14:
                if (!i(t10, t11, i10) || q4.L(t10, j10) != q4.L(t11, j10)) {
                }
                break;
            case 15:
                if (!i(t10, t11, i10) || q4.I(t10, j10) != q4.I(t11, j10)) {
                }
                break;
            case 16:
                if (!i(t10, t11, i10) || q4.L(t10, j10) != q4.L(t11, j10)) {
                }
                break;
            case 17:
                if (!i(t10, t11, i10) || !p3.N(q4.O(t10, j10), q4.O(t11, j10))) {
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
                if (!G(t10, t11, i10) || !p3.N(q4.O(t10, j10), q4.O(t11, j10))) {
                }
                break;
        }
        return true;
    }

    private void n0(T t10, int i10) {
        if (this.f44998h) {
            return;
        }
        int iH0 = h0(i10);
        long j10 = iH0 & f44984t;
        q4.l0(t10, j10, q4.I(t10, j10) | (1 << (iH0 >>> 20)));
    }

    private final <UT, UB> UB o(Object obj, int i10, UB ub2, m4<UT, UB> m4Var) {
        p1.e eVarR;
        int i11 = this.f44991a[i10];
        Object objO = q4.O(obj, s0(i10) & f44984t);
        return (objO == null || (eVarR = r(i10)) == null) ? ub2 : (UB) p(i10, i11, this.f45007q.e(objO), eVarR, ub2, m4Var);
    }

    private void o0(T t10, int i10, int i11) {
        q4.l0(t10, h0(i11) & f44984t, i10);
    }

    private final <K, V, UT, UB> UB p(int i10, int i11, Map<K, V> map, p1.e eVar, UB ub2, m4<UT, UB> m4Var) {
        b2.b<?, ?> bVarB = this.f45007q.b(s(i10));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!eVar.a(((Integer) next.getValue()).intValue())) {
                if (ub2 == null) {
                    ub2 = m4Var.n();
                }
                w.h hVarT = w.T(b2.b(bVarB, next.getKey(), next.getValue()));
                try {
                    b2.l(hVarT.b(), bVarB, next.getKey(), next.getValue());
                    m4Var.d(ub2, i11, hVarT.a());
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return ub2;
    }

    private int p0(int i10, int i11) {
        int length = (this.f44991a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.f44991a[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static <T> float q(T t10, long j10) {
        return q4.F(t10, j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void q0(x0 x0Var, int[] iArr, int i10, boolean z10, Object[] objArr) {
        int iW;
        int iW2;
        int iId;
        int iNumberOfTrailingZeros;
        int i11;
        int i12;
        a3 a3VarS = x0Var.s();
        if (a3VarS == null) {
            d1 d1VarW = x0Var.w();
            iW = (int) q4.W(x0Var.n());
            int iId2 = d1VarW.id();
            if (!z10 && !d1VarW.e() && !d1VarW.f()) {
                int iW3 = (int) q4.W(x0Var.u());
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(x0Var.v());
                iId = iId2;
                i11 = iW;
                i12 = iW3;
            } else if (x0Var.l() == null) {
                iNumberOfTrailingZeros = 0;
                iId = iId2;
                i11 = iW;
                i12 = 0;
            } else {
                iW2 = (int) q4.W(x0Var.l());
                iId = iId2;
            }
            iArr[i10] = x0Var.o();
            iArr[i10 + 1] = (iId << 20) | (x0Var.z() ? 268435456 : 0) | (!x0Var.x() ? 536870912 : 0) | i11;
            iArr[i10 + 2] = (iNumberOfTrailingZeros << 20) | i12;
            Class<?> clsR = x0Var.r();
            if (x0Var.q() != null) {
                if (clsR != null) {
                    objArr[n2.a(i10, 3, 2, 1)] = clsR;
                    return;
                } else {
                    if (x0Var.m() != null) {
                        objArr[n2.a(i10, 3, 2, 1)] = x0Var.m();
                        return;
                    }
                    return;
                }
            }
            int i13 = (i10 / 3) * 2;
            objArr[i13] = x0Var.q();
            if (clsR != null) {
                objArr[i13 + 1] = clsR;
                return;
            } else {
                if (x0Var.m() != null) {
                    objArr[i13 + 1] = x0Var.m();
                    return;
                }
                return;
            }
        }
        iId = x0Var.w().id() + 51;
        iW = (int) q4.W(a3VarS.c());
        iW2 = (int) q4.W(a3VarS.a());
        i11 = iW;
        i12 = iW2;
        iNumberOfTrailingZeros = 0;
        iArr[i10] = x0Var.o();
        if (!x0Var.x()) {
        }
        iArr[i10 + 1] = (iId << 20) | (x0Var.z() ? 268435456 : 0) | (!x0Var.x() ? 536870912 : 0) | i11;
        iArr[i10 + 2] = (iNumberOfTrailingZeros << 20) | i12;
        Class<?> clsR2 = x0Var.r();
        if (x0Var.q() != null) {
        }
    }

    private p1.e r(int i10) {
        return (p1.e) this.f44992b[n2.a(i10, 3, 2, 1)];
    }

    private static int r0(int i10) {
        return (i10 & f44985u) >>> 20;
    }

    private Object s(int i10) {
        return this.f44992b[(i10 / 3) * 2];
    }

    private int s0(int i10) {
        return this.f44991a[i10 + 1];
    }

    private n3 t(int i10) {
        int i11 = (i10 / 3) * 2;
        n3 n3Var = (n3) this.f44992b[i11];
        if (n3Var != null) {
            return n3Var;
        }
        n3<T> n3VarI = g3.a().i((Class) this.f44992b[i11 + 1]);
        this.f44992b[i11] = n3VarI;
        return n3VarI;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void t0(T t10, w4 w4Var) throws IOException {
        Iterator itH;
        Map.Entry<?, ?> entry;
        boolean z10;
        int i10;
        boolean z11;
        if (this.f44996f) {
            c1<T> c1VarC = this.f45006p.c(t10);
            if (c1VarC.C()) {
                itH = null;
                entry = null;
            } else {
                itH = c1VarC.H();
                entry = (Map.Entry) itH.next();
            }
        }
        int length = this.f44991a.length;
        Unsafe unsafe = f44990z;
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            int iS0 = s0(i12);
            int i14 = this.f44991a[i12];
            int iR0 = r0(iS0);
            if (this.f44998h || iR0 > 17) {
                z10 = true;
                entry = entry;
                i10 = 0;
            } else {
                int i15 = this.f44991a[i12 + 2];
                int i16 = i15 & f44984t;
                Map.Entry<?, ?> entry2 = entry;
                z10 = true;
                if (i16 != i11) {
                    i13 = unsafe.getInt(t10, i16);
                    i11 = i16;
                }
                i10 = 1 << (i15 >>> 20);
                entry = entry2;
            }
            while (entry != null && this.f45006p.a(entry) <= i14) {
                this.f45006p.j(w4Var, entry);
                entry = itH.hasNext() ? (Map.Entry) itH.next() : null;
            }
            int i17 = iS0 & f44984t;
            Iterator it = itH;
            int i18 = i10;
            long j10 = i17;
            switch (iR0) {
                case 0:
                    if ((i13 & i18) != 0) {
                        w4Var.B(i14, q4.D(t10, j10));
                    }
                    break;
                case 1:
                    if ((i13 & i18) != 0) {
                        w4Var.J(i14, q4.F(t10, j10));
                    }
                    break;
                case 2:
                    if ((i13 & i18) != 0) {
                        w4Var.F(i14, unsafe.getLong(t10, j10));
                    }
                    break;
                case 3:
                    if ((i13 & i18) != 0) {
                        w4Var.f(i14, unsafe.getLong(t10, j10));
                    }
                    break;
                case 4:
                    if ((i13 & i18) != 0) {
                        w4Var.h(i14, unsafe.getInt(t10, j10));
                    }
                    break;
                case 5:
                    if ((i13 & i18) != 0) {
                        w4Var.n(i14, unsafe.getLong(t10, j10));
                    }
                    break;
                case 6:
                    if ((i13 & i18) != 0) {
                        w4Var.c(i14, unsafe.getInt(t10, j10));
                    }
                    break;
                case 7:
                    if ((i13 & i18) != 0) {
                        w4Var.p(i14, q4.u(t10, j10));
                    }
                    break;
                case 8:
                    if ((i13 & i18) != 0) {
                        x0(i14, unsafe.getObject(t10, j10), w4Var);
                    }
                    break;
                case 9:
                    if ((i13 & i18) != 0) {
                        w4Var.O(i14, unsafe.getObject(t10, j10), t(i12));
                    }
                    break;
                case 10:
                    if ((i13 & i18) != 0) {
                        w4Var.N(i14, (w) unsafe.getObject(t10, j10));
                    }
                    break;
                case 11:
                    if ((i13 & i18) != 0) {
                        w4Var.l(i14, unsafe.getInt(t10, j10));
                    }
                    break;
                case 12:
                    if ((i13 & i18) != 0) {
                        w4Var.K(i14, unsafe.getInt(t10, j10));
                    }
                    break;
                case 13:
                    if ((i13 & i18) != 0) {
                        w4Var.q(i14, unsafe.getInt(t10, j10));
                    }
                    break;
                case 14:
                    if ((i13 & i18) != 0) {
                        w4Var.y(i14, unsafe.getLong(t10, j10));
                    }
                    break;
                case 15:
                    if ((i13 & i18) != 0) {
                        w4Var.M(i14, unsafe.getInt(t10, j10));
                    }
                    break;
                case 16:
                    if ((i13 & i18) != 0) {
                        w4Var.k(i14, unsafe.getLong(t10, j10));
                    }
                    break;
                case 17:
                    if ((i13 & i18) != 0) {
                        w4Var.R(i14, unsafe.getObject(t10, j10), t(i12));
                    }
                    break;
                case 18:
                    p3.Y(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 19:
                    p3.g0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 20:
                    p3.m0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 21:
                    p3.F0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 22:
                    p3.k0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 23:
                    p3.e0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 24:
                    p3.c0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 25:
                    p3.U(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 26:
                    p3.B0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var);
                    break;
                case 27:
                    p3.q0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, t(i12));
                    break;
                case 28:
                    p3.W(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var);
                    break;
                case 29:
                    z11 = false;
                    p3.D0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 30:
                    z11 = false;
                    p3.a0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 31:
                    z11 = false;
                    p3.s0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 32:
                    z11 = false;
                    p3.u0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 33:
                    z11 = false;
                    p3.w0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 34:
                    z11 = false;
                    p3.y0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, false);
                    break;
                case 35:
                    p3.Y(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 36:
                    p3.g0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 37:
                    p3.m0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 38:
                    p3.F0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 39:
                    p3.k0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 40:
                    p3.e0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 41:
                    p3.c0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 42:
                    p3.U(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 43:
                    p3.D0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 44:
                    p3.a0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 45:
                    p3.s0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 46:
                    p3.u0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 47:
                    p3.w0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 48:
                    p3.y0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, z10);
                    break;
                case 49:
                    p3.i0(this.f44991a[i12], (List) unsafe.getObject(t10, j10), w4Var, t(i12));
                    break;
                case 50:
                    w0(w4Var, i14, unsafe.getObject(t10, j10), i12);
                    break;
                case 51:
                    if (H(t10, i14, i12)) {
                        w4Var.B(i14, W(t10, j10));
                    }
                    break;
                case 52:
                    if (H(t10, i14, i12)) {
                        w4Var.J(i14, X(t10, j10));
                    }
                    break;
                case 53:
                    if (H(t10, i14, i12)) {
                        w4Var.F(i14, Z(t10, j10));
                    }
                    break;
                case 54:
                    if (H(t10, i14, i12)) {
                        w4Var.f(i14, Z(t10, j10));
                    }
                    break;
                case 55:
                    if (H(t10, i14, i12)) {
                        w4Var.h(i14, Y(t10, j10));
                    }
                    break;
                case 56:
                    if (H(t10, i14, i12)) {
                        w4Var.n(i14, Z(t10, j10));
                    }
                    break;
                case 57:
                    if (H(t10, i14, i12)) {
                        w4Var.c(i14, Y(t10, j10));
                    }
                    break;
                case 58:
                    if (H(t10, i14, i12)) {
                        w4Var.p(i14, V(t10, j10));
                    }
                    break;
                case org.objectweb.asm.w.f117752x /* 59 */:
                    if (H(t10, i14, i12)) {
                        x0(i14, unsafe.getObject(t10, j10), w4Var);
                    }
                    break;
                case 60:
                    if (H(t10, i14, i12)) {
                        w4Var.O(i14, unsafe.getObject(t10, j10), t(i12));
                    }
                    break;
                case 61:
                    if (H(t10, i14, i12)) {
                        w4Var.N(i14, (w) unsafe.getObject(t10, j10));
                    }
                    break;
                case 62:
                    if (H(t10, i14, i12)) {
                        w4Var.l(i14, Y(t10, j10));
                    }
                    break;
                case 63:
                    if (H(t10, i14, i12)) {
                        w4Var.K(i14, Y(t10, j10));
                    }
                    break;
                case 64:
                    if (H(t10, i14, i12)) {
                        w4Var.q(i14, Y(t10, j10));
                    }
                    break;
                case 65:
                    if (H(t10, i14, i12)) {
                        w4Var.y(i14, Z(t10, j10));
                    }
                    break;
                case 66:
                    if (H(t10, i14, i12)) {
                        w4Var.M(i14, Y(t10, j10));
                    }
                    break;
                case 67:
                    if (H(t10, i14, i12)) {
                        w4Var.k(i14, Z(t10, j10));
                    }
                    break;
                case org.objectweb.asm.d0.f117360p /* 68 */:
                    if (H(t10, i14, i12)) {
                        w4Var.R(i14, unsafe.getObject(t10, j10), t(i12));
                    }
                    break;
            }
            i12 += 3;
            itH = it;
        }
        Iterator it2 = itH;
        while (entry != null) {
            this.f45006p.j(w4Var, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        y0(this.f45005o, t10, w4Var);
    }

    static n4 u(Object obj) {
        i1 i1Var = (i1) obj;
        n4 n4Var = i1Var.unknownFields;
        if (n4Var != n4.e()) {
            return n4Var;
        }
        n4 n4VarP = n4.p();
        i1Var.unknownFields = n4VarP;
        return n4VarP;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void u0(T t10, w4 w4Var) throws IOException {
        Iterator itH;
        Map.Entry<?, ?> entry;
        if (this.f44996f) {
            c1<T> c1VarC = this.f45006p.c(t10);
            if (c1VarC.C()) {
                itH = null;
                entry = null;
            } else {
                itH = c1VarC.H();
                entry = (Map.Entry) itH.next();
            }
        }
        int length = this.f44991a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iS0 = s0(i10);
            int i11 = this.f44991a[i10];
            while (entry != null && this.f45006p.a(entry) <= i11) {
                this.f45006p.j(w4Var, entry);
                entry = itH.hasNext() ? (Map.Entry) itH.next() : null;
            }
            switch (r0(iS0)) {
                case 0:
                    if (B(t10, i10)) {
                        w4Var.B(i11, q4.D(t10, iS0 & f44984t));
                    }
                    break;
                case 1:
                    if (B(t10, i10)) {
                        w4Var.J(i11, q4.F(t10, iS0 & f44984t));
                    }
                    break;
                case 2:
                    if (B(t10, i10)) {
                        w4Var.F(i11, q4.L(t10, iS0 & f44984t));
                    }
                    break;
                case 3:
                    if (B(t10, i10)) {
                        w4Var.f(i11, q4.L(t10, iS0 & f44984t));
                    }
                    break;
                case 4:
                    if (B(t10, i10)) {
                        w4Var.h(i11, q4.I(t10, iS0 & f44984t));
                    }
                    break;
                case 5:
                    if (B(t10, i10)) {
                        w4Var.n(i11, q4.L(t10, iS0 & f44984t));
                    }
                    break;
                case 6:
                    if (B(t10, i10)) {
                        w4Var.c(i11, q4.I(t10, iS0 & f44984t));
                    }
                    break;
                case 7:
                    if (B(t10, i10)) {
                        w4Var.p(i11, q4.u(t10, iS0 & f44984t));
                    }
                    break;
                case 8:
                    if (B(t10, i10)) {
                        x0(i11, q4.O(t10, iS0 & f44984t), w4Var);
                    }
                    break;
                case 9:
                    if (B(t10, i10)) {
                        w4Var.O(i11, q4.O(t10, iS0 & f44984t), t(i10));
                    }
                    break;
                case 10:
                    if (B(t10, i10)) {
                        w4Var.N(i11, (w) q4.O(t10, iS0 & f44984t));
                    }
                    break;
                case 11:
                    if (B(t10, i10)) {
                        w4Var.l(i11, q4.I(t10, iS0 & f44984t));
                    }
                    break;
                case 12:
                    if (B(t10, i10)) {
                        w4Var.K(i11, q4.I(t10, iS0 & f44984t));
                    }
                    break;
                case 13:
                    if (B(t10, i10)) {
                        w4Var.q(i11, q4.I(t10, iS0 & f44984t));
                    }
                    break;
                case 14:
                    if (B(t10, i10)) {
                        w4Var.y(i11, q4.L(t10, iS0 & f44984t));
                    }
                    break;
                case 15:
                    if (B(t10, i10)) {
                        w4Var.M(i11, q4.I(t10, iS0 & f44984t));
                    }
                    break;
                case 16:
                    if (B(t10, i10)) {
                        w4Var.k(i11, q4.L(t10, iS0 & f44984t));
                    }
                    break;
                case 17:
                    if (B(t10, i10)) {
                        w4Var.R(i11, q4.O(t10, iS0 & f44984t), t(i10));
                    }
                    break;
                case 18:
                    p3.Y(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 19:
                    p3.g0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 20:
                    p3.m0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 21:
                    p3.F0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 22:
                    p3.k0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 23:
                    p3.e0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 24:
                    p3.c0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 25:
                    p3.U(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 26:
                    p3.B0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var);
                    break;
                case 27:
                    p3.q0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, t(i10));
                    break;
                case 28:
                    p3.W(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var);
                    break;
                case 29:
                    p3.D0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 30:
                    p3.a0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 31:
                    p3.s0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 32:
                    p3.u0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 33:
                    p3.w0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 34:
                    p3.y0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 35:
                    p3.Y(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 36:
                    p3.g0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 37:
                    p3.m0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 38:
                    p3.F0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 39:
                    p3.k0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 40:
                    p3.e0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 41:
                    p3.c0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 42:
                    p3.U(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 43:
                    p3.D0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 44:
                    p3.a0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 45:
                    p3.s0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 46:
                    p3.u0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 47:
                    p3.w0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 48:
                    p3.y0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 49:
                    p3.i0(this.f44991a[i10], (List) q4.O(t10, iS0 & f44984t), w4Var, t(i10));
                    break;
                case 50:
                    w0(w4Var, i11, q4.O(t10, iS0 & f44984t), i10);
                    break;
                case 51:
                    if (H(t10, i11, i10)) {
                        w4Var.B(i11, W(t10, iS0 & f44984t));
                    }
                    break;
                case 52:
                    if (H(t10, i11, i10)) {
                        w4Var.J(i11, X(t10, iS0 & f44984t));
                    }
                    break;
                case 53:
                    if (H(t10, i11, i10)) {
                        w4Var.F(i11, Z(t10, iS0 & f44984t));
                    }
                    break;
                case 54:
                    if (H(t10, i11, i10)) {
                        w4Var.f(i11, Z(t10, iS0 & f44984t));
                    }
                    break;
                case 55:
                    if (H(t10, i11, i10)) {
                        w4Var.h(i11, Y(t10, iS0 & f44984t));
                    }
                    break;
                case 56:
                    if (H(t10, i11, i10)) {
                        w4Var.n(i11, Z(t10, iS0 & f44984t));
                    }
                    break;
                case 57:
                    if (H(t10, i11, i10)) {
                        w4Var.c(i11, Y(t10, iS0 & f44984t));
                    }
                    break;
                case 58:
                    if (H(t10, i11, i10)) {
                        w4Var.p(i11, V(t10, iS0 & f44984t));
                    }
                    break;
                case org.objectweb.asm.w.f117752x /* 59 */:
                    if (H(t10, i11, i10)) {
                        x0(i11, q4.O(t10, iS0 & f44984t), w4Var);
                    }
                    break;
                case 60:
                    if (H(t10, i11, i10)) {
                        w4Var.O(i11, q4.O(t10, iS0 & f44984t), t(i10));
                    }
                    break;
                case 61:
                    if (H(t10, i11, i10)) {
                        w4Var.N(i11, (w) q4.O(t10, iS0 & f44984t));
                    }
                    break;
                case 62:
                    if (H(t10, i11, i10)) {
                        w4Var.l(i11, Y(t10, iS0 & f44984t));
                    }
                    break;
                case 63:
                    if (H(t10, i11, i10)) {
                        w4Var.K(i11, Y(t10, iS0 & f44984t));
                    }
                    break;
                case 64:
                    if (H(t10, i11, i10)) {
                        w4Var.q(i11, Y(t10, iS0 & f44984t));
                    }
                    break;
                case 65:
                    if (H(t10, i11, i10)) {
                        w4Var.y(i11, Z(t10, iS0 & f44984t));
                    }
                    break;
                case 66:
                    if (H(t10, i11, i10)) {
                        w4Var.M(i11, Y(t10, iS0 & f44984t));
                    }
                    break;
                case 67:
                    if (H(t10, i11, i10)) {
                        w4Var.k(i11, Z(t10, iS0 & f44984t));
                    }
                    break;
                case org.objectweb.asm.d0.f117360p /* 68 */:
                    if (H(t10, i11, i10)) {
                        w4Var.R(i11, q4.O(t10, iS0 & f44984t), t(i10));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f45006p.j(w4Var, entry);
            entry = itH.hasNext() ? (Map.Entry) itH.next() : null;
        }
        y0(this.f45005o, t10, w4Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void v0(T t10, w4 w4Var) throws IOException {
        Iterator itR;
        Map.Entry<?, ?> entry;
        y0(this.f45005o, t10, w4Var);
        if (this.f44996f) {
            c1<T> c1VarC = this.f45006p.c(t10);
            if (c1VarC.C()) {
                itR = null;
                entry = null;
            } else {
                itR = c1VarC.r();
                entry = (Map.Entry) itR.next();
            }
        }
        for (int length = this.f44991a.length - 3; length >= 0; length -= 3) {
            int iS0 = s0(length);
            int i10 = this.f44991a[length];
            while (entry != null && this.f45006p.a(entry) > i10) {
                this.f45006p.j(w4Var, entry);
                entry = itR.hasNext() ? (Map.Entry) itR.next() : null;
            }
            switch (r0(iS0)) {
                case 0:
                    if (B(t10, length)) {
                        w4Var.B(i10, q4.D(t10, iS0 & f44984t));
                    }
                    break;
                case 1:
                    if (B(t10, length)) {
                        w4Var.J(i10, q4.F(t10, iS0 & f44984t));
                    }
                    break;
                case 2:
                    if (B(t10, length)) {
                        w4Var.F(i10, q4.L(t10, iS0 & f44984t));
                    }
                    break;
                case 3:
                    if (B(t10, length)) {
                        w4Var.f(i10, q4.L(t10, iS0 & f44984t));
                    }
                    break;
                case 4:
                    if (B(t10, length)) {
                        w4Var.h(i10, q4.I(t10, iS0 & f44984t));
                    }
                    break;
                case 5:
                    if (B(t10, length)) {
                        w4Var.n(i10, q4.L(t10, iS0 & f44984t));
                    }
                    break;
                case 6:
                    if (B(t10, length)) {
                        w4Var.c(i10, q4.I(t10, iS0 & f44984t));
                    }
                    break;
                case 7:
                    if (B(t10, length)) {
                        w4Var.p(i10, q4.u(t10, iS0 & f44984t));
                    }
                    break;
                case 8:
                    if (B(t10, length)) {
                        x0(i10, q4.O(t10, iS0 & f44984t), w4Var);
                    }
                    break;
                case 9:
                    if (B(t10, length)) {
                        w4Var.O(i10, q4.O(t10, iS0 & f44984t), t(length));
                    }
                    break;
                case 10:
                    if (B(t10, length)) {
                        w4Var.N(i10, (w) q4.O(t10, iS0 & f44984t));
                    }
                    break;
                case 11:
                    if (B(t10, length)) {
                        w4Var.l(i10, q4.I(t10, iS0 & f44984t));
                    }
                    break;
                case 12:
                    if (B(t10, length)) {
                        w4Var.K(i10, q4.I(t10, iS0 & f44984t));
                    }
                    break;
                case 13:
                    if (B(t10, length)) {
                        w4Var.q(i10, q4.I(t10, iS0 & f44984t));
                    }
                    break;
                case 14:
                    if (B(t10, length)) {
                        w4Var.y(i10, q4.L(t10, iS0 & f44984t));
                    }
                    break;
                case 15:
                    if (B(t10, length)) {
                        w4Var.M(i10, q4.I(t10, iS0 & f44984t));
                    }
                    break;
                case 16:
                    if (B(t10, length)) {
                        w4Var.k(i10, q4.L(t10, iS0 & f44984t));
                    }
                    break;
                case 17:
                    if (B(t10, length)) {
                        w4Var.R(i10, q4.O(t10, iS0 & f44984t), t(length));
                    }
                    break;
                case 18:
                    p3.Y(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 19:
                    p3.g0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 20:
                    p3.m0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 21:
                    p3.F0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 22:
                    p3.k0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 23:
                    p3.e0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 24:
                    p3.c0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 25:
                    p3.U(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 26:
                    p3.B0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var);
                    break;
                case 27:
                    p3.q0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, t(length));
                    break;
                case 28:
                    p3.W(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var);
                    break;
                case 29:
                    p3.D0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 30:
                    p3.a0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 31:
                    p3.s0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 32:
                    p3.u0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 33:
                    p3.w0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 34:
                    p3.y0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, false);
                    break;
                case 35:
                    p3.Y(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 36:
                    p3.g0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 37:
                    p3.m0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 38:
                    p3.F0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 39:
                    p3.k0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 40:
                    p3.e0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 41:
                    p3.c0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 42:
                    p3.U(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 43:
                    p3.D0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 44:
                    p3.a0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 45:
                    p3.s0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 46:
                    p3.u0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 47:
                    p3.w0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 48:
                    p3.y0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, true);
                    break;
                case 49:
                    p3.i0(this.f44991a[length], (List) q4.O(t10, iS0 & f44984t), w4Var, t(length));
                    break;
                case 50:
                    w0(w4Var, i10, q4.O(t10, iS0 & f44984t), length);
                    break;
                case 51:
                    if (H(t10, i10, length)) {
                        w4Var.B(i10, W(t10, iS0 & f44984t));
                    }
                    break;
                case 52:
                    if (H(t10, i10, length)) {
                        w4Var.J(i10, X(t10, iS0 & f44984t));
                    }
                    break;
                case 53:
                    if (H(t10, i10, length)) {
                        w4Var.F(i10, Z(t10, iS0 & f44984t));
                    }
                    break;
                case 54:
                    if (H(t10, i10, length)) {
                        w4Var.f(i10, Z(t10, iS0 & f44984t));
                    }
                    break;
                case 55:
                    if (H(t10, i10, length)) {
                        w4Var.h(i10, Y(t10, iS0 & f44984t));
                    }
                    break;
                case 56:
                    if (H(t10, i10, length)) {
                        w4Var.n(i10, Z(t10, iS0 & f44984t));
                    }
                    break;
                case 57:
                    if (H(t10, i10, length)) {
                        w4Var.c(i10, Y(t10, iS0 & f44984t));
                    }
                    break;
                case 58:
                    if (H(t10, i10, length)) {
                        w4Var.p(i10, V(t10, iS0 & f44984t));
                    }
                    break;
                case org.objectweb.asm.w.f117752x /* 59 */:
                    if (H(t10, i10, length)) {
                        x0(i10, q4.O(t10, iS0 & f44984t), w4Var);
                    }
                    break;
                case 60:
                    if (H(t10, i10, length)) {
                        w4Var.O(i10, q4.O(t10, iS0 & f44984t), t(length));
                    }
                    break;
                case 61:
                    if (H(t10, i10, length)) {
                        w4Var.N(i10, (w) q4.O(t10, iS0 & f44984t));
                    }
                    break;
                case 62:
                    if (H(t10, i10, length)) {
                        w4Var.l(i10, Y(t10, iS0 & f44984t));
                    }
                    break;
                case 63:
                    if (H(t10, i10, length)) {
                        w4Var.K(i10, Y(t10, iS0 & f44984t));
                    }
                    break;
                case 64:
                    if (H(t10, i10, length)) {
                        w4Var.q(i10, Y(t10, iS0 & f44984t));
                    }
                    break;
                case 65:
                    if (H(t10, i10, length)) {
                        w4Var.y(i10, Z(t10, iS0 & f44984t));
                    }
                    break;
                case 66:
                    if (H(t10, i10, length)) {
                        w4Var.M(i10, Y(t10, iS0 & f44984t));
                    }
                    break;
                case 67:
                    if (H(t10, i10, length)) {
                        w4Var.k(i10, Z(t10, iS0 & f44984t));
                    }
                    break;
                case org.objectweb.asm.d0.f117360p /* 68 */:
                    if (H(t10, i10, length)) {
                        w4Var.R(i10, q4.O(t10, iS0 & f44984t), t(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f45006p.j(w4Var, entry);
            entry = itR.hasNext() ? (Map.Entry) itR.next() : null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int w(T t10) {
        int i10;
        int i11;
        int i12;
        int iI0;
        int iA0;
        int iG0;
        int iP;
        boolean z10;
        int iF;
        Unsafe unsafe = f44990z;
        int i13 = -1;
        int i14 = 0;
        int iA = 0;
        int i15 = 0;
        while (i14 < this.f44991a.length) {
            int iS0 = s0(i14);
            int i16 = this.f44991a[i14];
            int iR0 = r0(iS0);
            if (iR0 <= 17) {
                i11 = this.f44991a[i14 + 2];
                int i17 = i11 & f44984t;
                i12 = 1 << (i11 >>> 20);
                i10 = f44984t;
                if (i17 != i13) {
                    i15 = unsafe.getInt(t10, i17);
                    i13 = i17;
                }
            } else {
                i10 = f44984t;
                i11 = (!this.f44999i || iR0 < d1.DOUBLE_LIST_PACKED.id() || iR0 > d1.SINT64_LIST_PACKED.id()) ? 0 : this.f44991a[i14 + 2] & i10;
                i12 = 0;
            }
            long j10 = iS0 & i10;
            int i18 = i13;
            switch (iR0) {
                case 0:
                    if ((i15 & i12) != 0) {
                        iI0 = CodedOutputStream.i0(i16, 0.0d);
                        iA += iI0;
                    }
                    break;
                case 1:
                    if ((i15 & i12) != 0) {
                        iI0 = CodedOutputStream.q0(i16, 0.0f);
                        iA += iI0;
                    }
                    break;
                case 2:
                    if ((i15 & i12) != 0) {
                        iI0 = CodedOutputStream.y0(i16, unsafe.getLong(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 3:
                    if ((i15 & i12) != 0) {
                        iI0 = CodedOutputStream.a1(i16, unsafe.getLong(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 4:
                    if ((i15 & i12) != 0) {
                        iI0 = CodedOutputStream.w0(i16, unsafe.getInt(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 5:
                    if ((i15 & i12) != 0) {
                        iI0 = CodedOutputStream.o0(i16, 0L);
                        iA += iI0;
                    }
                    break;
                case 6:
                    if ((i15 & i12) != 0) {
                        iI0 = CodedOutputStream.m0(i16, 0);
                        iA += iI0;
                    }
                    break;
                case 7:
                    if ((i15 & i12) != 0) {
                        iA0 = CodedOutputStream.a0(i16, true);
                        iA += iA0;
                    }
                    break;
                case 8:
                    if ((i15 & i12) != 0) {
                        Object object = unsafe.getObject(t10, j10);
                        iG0 = object instanceof w ? CodedOutputStream.g0(i16, (w) object) : CodedOutputStream.V0(i16, (String) object);
                        iA = iG0 + iA;
                    }
                    break;
                case 9:
                    if ((i15 & i12) != 0) {
                        iP = p3.p(i16, unsafe.getObject(t10, j10), t(i14));
                        iA += iP;
                    }
                    break;
                case 10:
                    if ((i15 & i12) != 0) {
                        iA0 = CodedOutputStream.g0(i16, (w) unsafe.getObject(t10, j10));
                        iA += iA0;
                    }
                    break;
                case 11:
                    if ((i15 & i12) != 0) {
                        iA0 = CodedOutputStream.Y0(i16, unsafe.getInt(t10, j10));
                        iA += iA0;
                    }
                    break;
                case 12:
                    if ((i15 & i12) != 0) {
                        iA0 = CodedOutputStream.k0(i16, unsafe.getInt(t10, j10));
                        iA += iA0;
                    }
                    break;
                case 13:
                    if ((i15 & i12) != 0) {
                        iA0 = CodedOutputStream.N0(i16, 0);
                        iA += iA0;
                    }
                    break;
                case 14:
                    if ((i15 & i12) != 0) {
                        iA0 = CodedOutputStream.P0(i16, 0L);
                        iA += iA0;
                    }
                    break;
                case 15:
                    if ((i15 & i12) != 0) {
                        iA0 = CodedOutputStream.R0(i16, unsafe.getInt(t10, j10));
                        iA += iA0;
                    }
                    break;
                case 16:
                    if ((i15 & i12) != 0) {
                        iA0 = CodedOutputStream.T0(i16, unsafe.getLong(t10, j10));
                        iA += iA0;
                    }
                    break;
                case 17:
                    if ((i15 & i12) != 0) {
                        iP = CodedOutputStream.t0(i16, (i2) unsafe.getObject(t10, j10), t(i14));
                        iA += iP;
                    }
                    break;
                case 18:
                    iP = p3.h(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iP;
                    break;
                case 19:
                    z10 = false;
                    iF = p3.f(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iF;
                    break;
                case 20:
                    z10 = false;
                    iF = p3.n(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iF;
                    break;
                case 21:
                    z10 = false;
                    iF = p3.z(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iF;
                    break;
                case 22:
                    z10 = false;
                    iF = p3.l(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iF;
                    break;
                case 23:
                    z10 = false;
                    iF = p3.h(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iF;
                    break;
                case 24:
                    z10 = false;
                    iF = p3.f(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iF;
                    break;
                case 25:
                    z10 = false;
                    iF = p3.a(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iF;
                    break;
                case 26:
                    iP = p3.w(i16, (List) unsafe.getObject(t10, j10));
                    iA += iP;
                    break;
                case 27:
                    iP = p3.r(i16, (List) unsafe.getObject(t10, j10), t(i14));
                    iA += iP;
                    break;
                case 28:
                    iP = p3.c(i16, (List) unsafe.getObject(t10, j10));
                    iA += iP;
                    break;
                case 29:
                    iP = p3.x(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iP;
                    break;
                case 30:
                    z10 = false;
                    iF = p3.d(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iF;
                    break;
                case 31:
                    z10 = false;
                    iF = p3.f(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iF;
                    break;
                case 32:
                    z10 = false;
                    iF = p3.h(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iF;
                    break;
                case 33:
                    z10 = false;
                    iF = p3.s(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iF;
                    break;
                case 34:
                    z10 = false;
                    iF = p3.u(i16, (List) unsafe.getObject(t10, j10), false);
                    iA += iF;
                    break;
                case 35:
                    int i19 = p3.i((List) unsafe.getObject(t10, j10));
                    if (i19 > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, i19);
                        }
                        iA = l2.a(i19, CodedOutputStream.X0(i16), i19, iA);
                    }
                    break;
                case 36:
                    int iG = p3.g((List) unsafe.getObject(t10, j10));
                    if (iG > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, iG);
                        }
                        iA = l2.a(iG, CodedOutputStream.X0(i16), iG, iA);
                    }
                    break;
                case 37:
                    int iO = p3.o((List) unsafe.getObject(t10, j10));
                    if (iO > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, iO);
                        }
                        iA = l2.a(iO, CodedOutputStream.X0(i16), iO, iA);
                    }
                    break;
                case 38:
                    int iA2 = p3.A((List) unsafe.getObject(t10, j10));
                    if (iA2 > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, iA2);
                        }
                        iA = l2.a(iA2, CodedOutputStream.X0(i16), iA2, iA);
                    }
                    break;
                case 39:
                    int iM = p3.m((List) unsafe.getObject(t10, j10));
                    if (iM > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, iM);
                        }
                        iA = l2.a(iM, CodedOutputStream.X0(i16), iM, iA);
                    }
                    break;
                case 40:
                    int i20 = p3.i((List) unsafe.getObject(t10, j10));
                    if (i20 > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, i20);
                        }
                        iA = l2.a(i20, CodedOutputStream.X0(i16), i20, iA);
                    }
                    break;
                case 41:
                    int iG2 = p3.g((List) unsafe.getObject(t10, j10));
                    if (iG2 > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, iG2);
                        }
                        iA = l2.a(iG2, CodedOutputStream.X0(i16), iG2, iA);
                    }
                    break;
                case 42:
                    int iB = p3.b((List) unsafe.getObject(t10, j10));
                    if (iB > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, iB);
                        }
                        iA = l2.a(iB, CodedOutputStream.X0(i16), iB, iA);
                    }
                    break;
                case 43:
                    int iY = p3.y((List) unsafe.getObject(t10, j10));
                    if (iY > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, iY);
                        }
                        iA = l2.a(iY, CodedOutputStream.X0(i16), iY, iA);
                    }
                    break;
                case 44:
                    int iE = p3.e((List) unsafe.getObject(t10, j10));
                    if (iE > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, iE);
                        }
                        iA = l2.a(iE, CodedOutputStream.X0(i16), iE, iA);
                    }
                    break;
                case 45:
                    int iG3 = p3.g((List) unsafe.getObject(t10, j10));
                    if (iG3 > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, iG3);
                        }
                        iA = l2.a(iG3, CodedOutputStream.X0(i16), iG3, iA);
                    }
                    break;
                case 46:
                    int i21 = p3.i((List) unsafe.getObject(t10, j10));
                    if (i21 > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, i21);
                        }
                        iA = l2.a(i21, CodedOutputStream.X0(i16), i21, iA);
                    }
                    break;
                case 47:
                    int iT = p3.t((List) unsafe.getObject(t10, j10));
                    if (iT > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, iT);
                        }
                        iA = l2.a(iT, CodedOutputStream.X0(i16), iT, iA);
                    }
                    break;
                case 48:
                    int iV = p3.v((List) unsafe.getObject(t10, j10));
                    if (iV > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i11, iV);
                        }
                        iA = l2.a(iV, CodedOutputStream.X0(i16), iV, iA);
                    }
                    break;
                case 49:
                    iP = p3.k(i16, (List) unsafe.getObject(t10, j10), t(i14));
                    iA += iP;
                    break;
                case 50:
                    iP = this.f45007q.d(i16, unsafe.getObject(t10, j10), s(i14));
                    iA += iP;
                    break;
                case 51:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.i0(i16, 0.0d);
                        iA += iA0;
                    }
                    break;
                case 52:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.q0(i16, 0.0f);
                        iA += iA0;
                    }
                    break;
                case 53:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.y0(i16, Z(t10, j10));
                        iA += iA0;
                    }
                    break;
                case 54:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.a1(i16, Z(t10, j10));
                        iA += iA0;
                    }
                    break;
                case 55:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.w0(i16, Y(t10, j10));
                        iA += iA0;
                    }
                    break;
                case 56:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.o0(i16, 0L);
                        iA += iA0;
                    }
                    break;
                case 57:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.m0(i16, 0);
                        iA += iA0;
                    }
                    break;
                case 58:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.a0(i16, true);
                        iA += iA0;
                    }
                    break;
                case org.objectweb.asm.w.f117752x /* 59 */:
                    if (H(t10, i16, i14)) {
                        Object object2 = unsafe.getObject(t10, j10);
                        iG0 = object2 instanceof w ? CodedOutputStream.g0(i16, (w) object2) : CodedOutputStream.V0(i16, (String) object2);
                        iA = iG0 + iA;
                    }
                    break;
                case 60:
                    if (H(t10, i16, i14)) {
                        iP = p3.p(i16, unsafe.getObject(t10, j10), t(i14));
                        iA += iP;
                    }
                    break;
                case 61:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.g0(i16, (w) unsafe.getObject(t10, j10));
                        iA += iA0;
                    }
                    break;
                case 62:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.Y0(i16, Y(t10, j10));
                        iA += iA0;
                    }
                    break;
                case 63:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.k0(i16, Y(t10, j10));
                        iA += iA0;
                    }
                    break;
                case 64:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.N0(i16, 0);
                        iA += iA0;
                    }
                    break;
                case 65:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.P0(i16, 0L);
                        iA += iA0;
                    }
                    break;
                case 66:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.R0(i16, Y(t10, j10));
                        iA += iA0;
                    }
                    break;
                case 67:
                    if (H(t10, i16, i14)) {
                        iA0 = CodedOutputStream.T0(i16, Z(t10, j10));
                        iA += iA0;
                    }
                    break;
                case org.objectweb.asm.d0.f117360p /* 68 */:
                    if (H(t10, i16, i14)) {
                        iP = CodedOutputStream.t0(i16, (i2) unsafe.getObject(t10, j10), t(i14));
                        iA += iP;
                    }
                    break;
            }
            i14 += 3;
            i13 = i18;
        }
        int iY2 = iA + y(this.f45005o, t10);
        return this.f44996f ? iY2 + this.f45006p.c(t10).z() : iY2;
    }

    private <K, V> void w0(w4 w4Var, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            w4Var.P(i10, this.f45007q.b(s(i11)), this.f45007q.g(obj));
        }
    }

    private int x(T t10) {
        int iI0;
        int iG0;
        int iP;
        Unsafe unsafe = f44990z;
        int iA = 0;
        for (int i10 = 0; i10 < this.f44991a.length; i10 += 3) {
            int iS0 = s0(i10);
            int iR0 = r0(iS0);
            int i11 = this.f44991a[i10];
            long j10 = iS0 & f44984t;
            int i12 = (iR0 < d1.DOUBLE_LIST_PACKED.id() || iR0 > d1.SINT64_LIST_PACKED.id()) ? 0 : this.f44991a[i10 + 2] & f44984t;
            switch (iR0) {
                case 0:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.i0(i11, 0.0d);
                        iA += iI0;
                    }
                    break;
                case 1:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.q0(i11, 0.0f);
                        iA += iI0;
                    }
                    break;
                case 2:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.y0(i11, q4.L(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 3:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.a1(i11, q4.L(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 4:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.w0(i11, q4.I(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 5:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.o0(i11, 0L);
                        iA += iI0;
                    }
                    break;
                case 6:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.m0(i11, 0);
                        iA += iI0;
                    }
                    break;
                case 7:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.a0(i11, true);
                        iA += iI0;
                    }
                    break;
                case 8:
                    if (B(t10, i10)) {
                        Object objO = q4.O(t10, j10);
                        iG0 = objO instanceof w ? CodedOutputStream.g0(i11, (w) objO) : CodedOutputStream.V0(i11, (String) objO);
                        iA = iG0 + iA;
                    }
                    break;
                case 9:
                    if (B(t10, i10)) {
                        iP = p3.p(i11, q4.O(t10, j10), t(i10));
                        iA += iP;
                    }
                    break;
                case 10:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.g0(i11, (w) q4.O(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 11:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.Y0(i11, q4.I(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 12:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.k0(i11, q4.I(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 13:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.N0(i11, 0);
                        iA += iI0;
                    }
                    break;
                case 14:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.P0(i11, 0L);
                        iA += iI0;
                    }
                    break;
                case 15:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.R0(i11, q4.I(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 16:
                    if (B(t10, i10)) {
                        iI0 = CodedOutputStream.T0(i11, q4.L(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 17:
                    if (B(t10, i10)) {
                        iP = CodedOutputStream.t0(i11, (i2) q4.O(t10, j10), t(i10));
                        iA += iP;
                    }
                    break;
                case 18:
                    iP = p3.h(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 19:
                    iP = p3.f(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 20:
                    iP = p3.n(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 21:
                    iP = p3.z(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 22:
                    iP = p3.l(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 23:
                    iP = p3.h(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 24:
                    iP = p3.f(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 25:
                    iP = p3.a(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 26:
                    iP = p3.w(i11, (List) q4.O(t10, j10));
                    iA += iP;
                    break;
                case 27:
                    iP = p3.r(i11, (List) q4.O(t10, j10), t(i10));
                    iA += iP;
                    break;
                case 28:
                    iP = p3.c(i11, (List) q4.O(t10, j10));
                    iA += iP;
                    break;
                case 29:
                    iP = p3.x(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 30:
                    iP = p3.d(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 31:
                    iP = p3.f(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 32:
                    iP = p3.h(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 33:
                    iP = p3.s(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 34:
                    iP = p3.u(i11, (List) q4.O(t10, j10), false);
                    iA += iP;
                    break;
                case 35:
                    int i13 = p3.i((List) unsafe.getObject(t10, j10));
                    if (i13 > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, i13);
                        }
                        iA = l2.a(i13, CodedOutputStream.X0(i11), i13, iA);
                    }
                    break;
                case 36:
                    int iG = p3.g((List) unsafe.getObject(t10, j10));
                    if (iG > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, iG);
                        }
                        iA = l2.a(iG, CodedOutputStream.X0(i11), iG, iA);
                    }
                    break;
                case 37:
                    int iO = p3.o((List) unsafe.getObject(t10, j10));
                    if (iO > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, iO);
                        }
                        iA = l2.a(iO, CodedOutputStream.X0(i11), iO, iA);
                    }
                    break;
                case 38:
                    int iA2 = p3.A((List) unsafe.getObject(t10, j10));
                    if (iA2 > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, iA2);
                        }
                        iA = l2.a(iA2, CodedOutputStream.X0(i11), iA2, iA);
                    }
                    break;
                case 39:
                    int iM = p3.m((List) unsafe.getObject(t10, j10));
                    if (iM > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, iM);
                        }
                        iA = l2.a(iM, CodedOutputStream.X0(i11), iM, iA);
                    }
                    break;
                case 40:
                    int i14 = p3.i((List) unsafe.getObject(t10, j10));
                    if (i14 > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, i14);
                        }
                        iA = l2.a(i14, CodedOutputStream.X0(i11), i14, iA);
                    }
                    break;
                case 41:
                    int iG2 = p3.g((List) unsafe.getObject(t10, j10));
                    if (iG2 > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, iG2);
                        }
                        iA = l2.a(iG2, CodedOutputStream.X0(i11), iG2, iA);
                    }
                    break;
                case 42:
                    int iB = p3.b((List) unsafe.getObject(t10, j10));
                    if (iB > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, iB);
                        }
                        iA = l2.a(iB, CodedOutputStream.X0(i11), iB, iA);
                    }
                    break;
                case 43:
                    int iY = p3.y((List) unsafe.getObject(t10, j10));
                    if (iY > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, iY);
                        }
                        iA = l2.a(iY, CodedOutputStream.X0(i11), iY, iA);
                    }
                    break;
                case 44:
                    int iE = p3.e((List) unsafe.getObject(t10, j10));
                    if (iE > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, iE);
                        }
                        iA = l2.a(iE, CodedOutputStream.X0(i11), iE, iA);
                    }
                    break;
                case 45:
                    int iG3 = p3.g((List) unsafe.getObject(t10, j10));
                    if (iG3 > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, iG3);
                        }
                        iA = l2.a(iG3, CodedOutputStream.X0(i11), iG3, iA);
                    }
                    break;
                case 46:
                    int i15 = p3.i((List) unsafe.getObject(t10, j10));
                    if (i15 > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, i15);
                        }
                        iA = l2.a(i15, CodedOutputStream.X0(i11), i15, iA);
                    }
                    break;
                case 47:
                    int iT = p3.t((List) unsafe.getObject(t10, j10));
                    if (iT > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, iT);
                        }
                        iA = l2.a(iT, CodedOutputStream.X0(i11), iT, iA);
                    }
                    break;
                case 48:
                    int iV = p3.v((List) unsafe.getObject(t10, j10));
                    if (iV > 0) {
                        if (this.f44999i) {
                            unsafe.putInt(t10, i12, iV);
                        }
                        iA = l2.a(iV, CodedOutputStream.X0(i11), iV, iA);
                    }
                    break;
                case 49:
                    iP = p3.k(i11, (List) q4.O(t10, j10), t(i10));
                    iA += iP;
                    break;
                case 50:
                    iP = this.f45007q.d(i11, q4.O(t10, j10), s(i10));
                    iA += iP;
                    break;
                case 51:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.i0(i11, 0.0d);
                        iA += iI0;
                    }
                    break;
                case 52:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.q0(i11, 0.0f);
                        iA += iI0;
                    }
                    break;
                case 53:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.y0(i11, Z(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 54:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.a1(i11, Z(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 55:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.w0(i11, Y(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 56:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.o0(i11, 0L);
                        iA += iI0;
                    }
                    break;
                case 57:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.m0(i11, 0);
                        iA += iI0;
                    }
                    break;
                case 58:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.a0(i11, true);
                        iA += iI0;
                    }
                    break;
                case org.objectweb.asm.w.f117752x /* 59 */:
                    if (H(t10, i11, i10)) {
                        Object objO2 = q4.O(t10, j10);
                        iG0 = objO2 instanceof w ? CodedOutputStream.g0(i11, (w) objO2) : CodedOutputStream.V0(i11, (String) objO2);
                        iA = iG0 + iA;
                    }
                    break;
                case 60:
                    if (H(t10, i11, i10)) {
                        iP = p3.p(i11, q4.O(t10, j10), t(i10));
                        iA += iP;
                    }
                    break;
                case 61:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.g0(i11, (w) q4.O(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 62:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.Y0(i11, Y(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 63:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.k0(i11, Y(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 64:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.N0(i11, 0);
                        iA += iI0;
                    }
                    break;
                case 65:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.P0(i11, 0L);
                        iA += iI0;
                    }
                    break;
                case 66:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.R0(i11, Y(t10, j10));
                        iA += iI0;
                    }
                    break;
                case 67:
                    if (H(t10, i11, i10)) {
                        iI0 = CodedOutputStream.T0(i11, Z(t10, j10));
                        iA += iI0;
                    }
                    break;
                case org.objectweb.asm.d0.f117360p /* 68 */:
                    if (H(t10, i11, i10)) {
                        iP = CodedOutputStream.t0(i11, (i2) q4.O(t10, j10), t(i10));
                        iA += iP;
                    }
                    break;
            }
        }
        return iA + y(this.f45005o, t10);
    }

    private void x0(int i10, Object obj, w4 w4Var) throws IOException {
        if (obj instanceof String) {
            w4Var.e(i10, (String) obj);
        } else {
            w4Var.N(i10, (w) obj);
        }
    }

    private <UT, UB> int y(m4<UT, UB> m4Var, T t10) {
        return m4Var.h(m4Var.g(t10));
    }

    private <UT, UB> void y0(m4<UT, UB> m4Var, T t10, w4 w4Var) throws IOException {
        m4Var.t(m4Var.g(t10), w4Var);
    }

    private static <T> int z(T t10, long j10) {
        return q4.I(t10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public void a(T t10, T t11) {
        t11.getClass();
        for (int i10 = 0; i10 < this.f44991a.length; i10 += 3) {
            P(t10, t11, i10);
        }
        if (this.f44998h) {
            return;
        }
        p3.J(this.f45005o, t10, t11);
        if (this.f44996f) {
            p3.H(this.f45006p, t10, t11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0078  */
    @Override // androidx.datastore.preferences.protobuf.n3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(T t10) {
        int i10;
        int i11 = -1;
        int i12 = 0;
        for (int i13 = 0; i13 < this.f45001k; i13++) {
            int i14 = this.f45000j[i13];
            int i15 = this.f44991a[i14];
            int iS0 = s0(i14);
            if (this.f44998h) {
                i10 = 0;
            } else {
                int i16 = this.f44991a[i14 + 2];
                int i17 = f44984t & i16;
                i10 = 1 << (i16 >>> 20);
                if (i17 != i11) {
                    i12 = f44990z.getInt(t10, i17);
                    i11 = i17;
                }
            }
            if (I(iS0) && !C(t10, i14, i12, i10)) {
                return false;
            }
            int iR0 = r0(iS0);
            if (iR0 == 9 || iR0 == 17) {
                if (C(t10, i14, i12, i10) && !D(t10, iS0, t(i14))) {
                    return false;
                }
            } else if (iR0 == 27) {
                if (!E(t10, iS0, i14)) {
                    return false;
                }
            } else if (iR0 == 60 || iR0 == 68) {
                if (H(t10, i15, i14) && !D(t10, iS0, t(i14))) {
                    return false;
                }
            } else if (iR0 != 49) {
                if (iR0 == 50 && !F(t10, iS0, i14)) {
                    return false;
                }
            }
        }
        return !this.f44996f || this.f45006p.c(t10).E();
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public void c(T t10) {
        int i10;
        int i11 = this.f45001k;
        while (true) {
            i10 = this.f45002l;
            if (i11 >= i10) {
                break;
            }
            long jS0 = s0(this.f45000j[i11]) & f44984t;
            Object objO = q4.O(t10, jS0);
            if (objO != null) {
                q4.q0(t10, jS0, this.f45007q.c(objO));
            }
            i11++;
        }
        int length = this.f45000j.length;
        while (i10 < length) {
            this.f45004n.c(t10, this.f45000j[i10]);
            i10++;
        }
        this.f45005o.j(t10);
        if (this.f44996f) {
            this.f45006p.f(t10);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x0089. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0426 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0453  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    int c0(T t10, byte[] bArr, int i10, int i11, int i12, l.b bVar) throws IOException {
        int i13;
        T t11;
        Unsafe unsafe;
        int i14;
        o2<T> o2Var;
        int i15;
        int i16;
        int i17;
        int i18;
        l.b bVar2;
        T t12;
        int i19;
        int iG;
        int i20;
        byte[] bArr2;
        int i21;
        Unsafe unsafe2;
        int i22;
        int i23;
        int i24;
        int i25;
        int I;
        l.b bVar3;
        int i26;
        int i27;
        int i28;
        l.b bVar4;
        int iL;
        Unsafe unsafe3;
        int i29;
        int i30;
        o2<T> o2Var2 = this;
        T t13 = t10;
        byte[] bArr3 = bArr;
        int i31 = i11;
        l.b bVar5 = bVar;
        Unsafe unsafe4 = f44990z;
        int i32 = -1;
        int i33 = i10;
        int i34 = -1;
        int i35 = -1;
        int i36 = 0;
        int i37 = 0;
        int i38 = 0;
        while (true) {
            if (i33 < i31) {
                int iH = i33 + 1;
                int i39 = bArr3[i33];
                if (i39 < 0) {
                    iH = l.H(i39, bArr3, iH, bVar5);
                    i39 = bVar5.f44904a;
                }
                int i40 = iH;
                int i41 = i39;
                int i42 = (i41 == true ? 1 : 0) >>> 3;
                int i43 = (i41 == true ? 1 : 0) & 7;
                int iG0 = i42 > i34 ? o2Var2.g0(i42, i36 / 3) : o2Var2.f0(i42);
                if (iG0 == i32) {
                    i13 = i12;
                    i15 = i40;
                    unsafe = unsafe4;
                    i14 = i32;
                    i16 = i41 == true ? 1 : 0;
                    i17 = i42;
                    i18 = 0;
                    bVar2 = bVar;
                } else {
                    int i44 = o2Var2.f44991a[iG0 + 1];
                    int iR0 = r0(i44);
                    i17 = i42;
                    long j10 = i44 & f44984t;
                    if (iR0 <= 17) {
                        int i45 = o2Var2.f44991a[iG0 + 2];
                        int i46 = 1 << (i45 >>> 20);
                        int i47 = i45 & f44984t;
                        if (i47 != i35) {
                            i14 = -1;
                            i20 = i40;
                            if (i35 != -1) {
                                unsafe4.putInt(t13, i35, i37);
                            }
                            i37 = unsafe4.getInt(t13, i47);
                            i35 = i47;
                        } else {
                            i20 = i40;
                            i14 = -1;
                        }
                        switch (iR0) {
                            case 0:
                                bArr2 = bArr;
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                i22 = i35;
                                i23 = i20;
                                i16 = i41 == true ? 1 : 0;
                                i24 = i31;
                                i25 = i37;
                                if (i43 == 1) {
                                    q4.g0(t13, j10, Double.longBitsToDouble(l.j(bArr2, i23)));
                                    I = i23 + 8;
                                    i37 = i25 | i46;
                                    i35 = i22;
                                    bVar5 = bVar;
                                    i38 = i16;
                                    i31 = i24;
                                    i36 = i21;
                                    i32 = i14;
                                    i34 = i17;
                                    unsafe4 = unsafe2;
                                    i33 = I;
                                    bArr3 = bArr2;
                                } else {
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 1:
                                bArr2 = bArr;
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                i22 = i35;
                                i23 = i20;
                                i16 = i41 == true ? 1 : 0;
                                i24 = i31;
                                i25 = i37;
                                if (i43 == 5) {
                                    q4.i0(t13, j10, Float.intBitsToFloat(l.h(bArr2, i23)));
                                    I = i23 + 4;
                                    i37 = i25 | i46;
                                    i35 = i22;
                                    bVar5 = bVar;
                                    i38 = i16;
                                    i31 = i24;
                                    i36 = i21;
                                    i32 = i14;
                                    i34 = i17;
                                    unsafe4 = unsafe2;
                                    i33 = I;
                                    bArr3 = bArr2;
                                } else {
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 2:
                            case 3:
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                i22 = i35;
                                i23 = i20;
                                i38 = i41 == true ? 1 : 0;
                                bVar4 = bVar;
                                int i48 = i31;
                                i25 = i37;
                                if (i43 == 0) {
                                    iL = l.L(bArr, i23, bVar4);
                                    T t14 = t13;
                                    unsafe2.putLong(t14, j10, bVar4.f44905b);
                                    unsafe3 = unsafe2;
                                    t13 = t14;
                                    i37 = i25 | i46;
                                    i35 = i22;
                                    i31 = i48;
                                    i36 = i21;
                                    bArr3 = bArr;
                                    i32 = i14;
                                    i34 = i17;
                                    unsafe4 = unsafe3;
                                    i33 = iL;
                                    bVar5 = bVar4;
                                } else {
                                    i16 = i38;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                i22 = i35;
                                i23 = i20;
                                i38 = i41 == true ? 1 : 0;
                                bVar3 = bVar;
                                i26 = i31;
                                i25 = i37;
                                if (i43 == 0) {
                                    I = l.I(bArr2, i23, bVar3);
                                    unsafe2.putInt(t13, j10, bVar3.f44904a);
                                    i37 = i25 | i46;
                                    i35 = i22;
                                    i31 = i26;
                                    i36 = i21;
                                    bVar5 = bVar3;
                                    i32 = i14;
                                    i34 = i17;
                                    unsafe4 = unsafe2;
                                    i33 = I;
                                    bArr3 = bArr2;
                                } else {
                                    i16 = i38;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                i22 = i35;
                                i26 = i31;
                                i27 = i20;
                                i25 = i37;
                                i38 = i41 == true ? 1 : 0;
                                bVar3 = bVar;
                                if (i43 == 1) {
                                    T t15 = t13;
                                    unsafe2.putLong(t15, j10, l.j(bArr2, i27));
                                    unsafe2 = unsafe2;
                                    t13 = t15;
                                    I = i27 + 8;
                                    i37 = i25 | i46;
                                    i35 = i22;
                                    i31 = i26;
                                    i36 = i21;
                                    bVar5 = bVar3;
                                    i32 = i14;
                                    i34 = i17;
                                    unsafe4 = unsafe2;
                                    i33 = I;
                                    bArr3 = bArr2;
                                } else {
                                    i23 = i27;
                                    i16 = i38;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                i22 = i35;
                                i26 = i31;
                                i27 = i20;
                                i25 = i37;
                                i38 = i41 == true ? 1 : 0;
                                bVar3 = bVar;
                                if (i43 == 5) {
                                    unsafe2.putInt(t13, j10, l.h(bArr2, i27));
                                    I = i27 + 4;
                                    i37 = i25 | i46;
                                    i35 = i22;
                                    i31 = i26;
                                    i36 = i21;
                                    bVar5 = bVar3;
                                    i32 = i14;
                                    i34 = i17;
                                    unsafe4 = unsafe2;
                                    i33 = I;
                                    bArr3 = bArr2;
                                } else {
                                    i23 = i27;
                                    i16 = i38;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                i22 = i35;
                                i26 = i31;
                                i27 = i20;
                                i25 = i37;
                                i38 = i41 == true ? 1 : 0;
                                bVar3 = bVar;
                                if (i43 == 0) {
                                    I = l.L(bArr2, i27, bVar3);
                                    q4.X(t13, j10, bVar3.f44905b != 0);
                                    i37 = i25 | i46;
                                    i35 = i22;
                                    i31 = i26;
                                    i36 = i21;
                                    bVar5 = bVar3;
                                    i32 = i14;
                                    i34 = i17;
                                    unsafe4 = unsafe2;
                                    i33 = I;
                                    bArr3 = bArr2;
                                } else {
                                    i23 = i27;
                                    i16 = i38;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                i22 = i35;
                                i26 = i31;
                                i27 = i20;
                                i25 = i37;
                                i38 = i41 == true ? 1 : 0;
                                bVar3 = bVar;
                                if (i43 == 2) {
                                    I = (536870912 & i44) == 0 ? l.C(bArr2, i27, bVar3) : l.F(bArr2, i27, bVar3);
                                    unsafe2.putObject(t13, j10, bVar3.f44906c);
                                    i37 = i25 | i46;
                                    i35 = i22;
                                    i31 = i26;
                                    i36 = i21;
                                    bVar5 = bVar3;
                                    i32 = i14;
                                    i34 = i17;
                                    unsafe4 = unsafe2;
                                    i33 = I;
                                    bArr3 = bArr2;
                                } else {
                                    i23 = i27;
                                    i16 = i38;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 9:
                                bArr2 = bArr;
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                i38 = i41 == true ? 1 : 0;
                                bVar3 = bVar;
                                i26 = i31;
                                i28 = i20;
                                if (i43 == 2) {
                                    I = l.p(o2Var2.t(i21), bArr2, i28, i26, bVar3);
                                    if ((i37 & i46) == 0) {
                                        unsafe2.putObject(t13, j10, bVar3.f44906c);
                                    } else {
                                        unsafe2.putObject(t13, j10, p1.v(unsafe2.getObject(t13, j10), bVar3.f44906c));
                                    }
                                    i37 |= i46;
                                    i31 = i26;
                                    i36 = i21;
                                    bVar5 = bVar3;
                                    i32 = i14;
                                    i34 = i17;
                                    unsafe4 = unsafe2;
                                    i33 = I;
                                    bArr3 = bArr2;
                                } else {
                                    i22 = i35;
                                    i25 = i37;
                                    i16 = i38;
                                    i23 = i28;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 10:
                                bArr2 = bArr;
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                i38 = i41 == true ? 1 : 0;
                                bVar3 = bVar;
                                i26 = i31;
                                i28 = i20;
                                if (i43 == 2) {
                                    I = l.b(bArr2, i28, bVar3);
                                    unsafe2.putObject(t13, j10, bVar3.f44906c);
                                    i37 |= i46;
                                    i31 = i26;
                                    i36 = i21;
                                    bVar5 = bVar3;
                                    i32 = i14;
                                    i34 = i17;
                                    unsafe4 = unsafe2;
                                    i33 = I;
                                    bArr3 = bArr2;
                                } else {
                                    i22 = i35;
                                    i25 = i37;
                                    i16 = i38;
                                    i23 = i28;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 12:
                                bArr2 = bArr;
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                bVar3 = bVar;
                                i26 = i31;
                                i28 = i20;
                                if (i43 == 0) {
                                    I = l.I(bArr2, i28, bVar3);
                                    int i49 = bVar3.f44904a;
                                    p1.e eVarR = o2Var2.r(i21);
                                    if (eVarR == null || eVarR.a(i49)) {
                                        i38 = i41 == true ? 1 : 0;
                                        unsafe2.putInt(t13, j10, i49);
                                        i37 |= i46;
                                        i31 = i26;
                                        i36 = i21;
                                        bVar5 = bVar3;
                                        i32 = i14;
                                        i34 = i17;
                                        unsafe4 = unsafe2;
                                        i33 = I;
                                        bArr3 = bArr2;
                                    } else {
                                        n4 n4VarU = u(t13);
                                        Long lValueOf = Long.valueOf(i49);
                                        i38 = i41 == true ? 1 : 0;
                                        n4VarU.r(i38 == true ? 1 : 0, lValueOf);
                                        i31 = i26;
                                        i36 = i21;
                                        bVar5 = bVar3;
                                        i32 = i14;
                                        i34 = i17;
                                        unsafe4 = unsafe2;
                                        i33 = I;
                                        bArr3 = bArr2;
                                    }
                                } else {
                                    i22 = i35;
                                    i25 = i37;
                                    i16 = i41 == true ? 1 : 0;
                                    i23 = i28;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 15:
                                bArr2 = bArr;
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                int i50 = i31;
                                i28 = i20;
                                if (i43 == 0) {
                                    I = l.I(bArr2, i28, bVar);
                                    unsafe2.putInt(t13, j10, z.b(bVar.f44904a));
                                    i37 |= i46;
                                    i31 = i50;
                                    i36 = i21;
                                    bVar5 = bVar;
                                    i32 = i14;
                                    i38 = i41 == true ? 1 : 0;
                                    i34 = i17;
                                    unsafe4 = unsafe2;
                                    i33 = I;
                                    bArr3 = bArr2;
                                } else {
                                    i22 = i35;
                                    i25 = i37;
                                    i16 = i41 == true ? 1 : 0;
                                    i23 = i28;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 16:
                                i21 = iG0;
                                i28 = i20;
                                if (i43 == 0) {
                                    iL = l.L(bArr, i28, bVar);
                                    bVar4 = bVar;
                                    T t16 = t13;
                                    Unsafe unsafe5 = unsafe4;
                                    unsafe5.putLong(t16, j10, z.c(bVar.f44905b));
                                    unsafe3 = unsafe5;
                                    t13 = t16;
                                    i37 |= i46;
                                    i31 = i11;
                                    i36 = i21;
                                    bArr3 = bArr;
                                    i32 = i14;
                                    i38 = i41 == true ? 1 : 0;
                                    i34 = i17;
                                    unsafe4 = unsafe3;
                                    i33 = iL;
                                    bVar5 = bVar4;
                                } else {
                                    unsafe2 = unsafe4;
                                    i22 = i35;
                                    i25 = i37;
                                    i16 = i41 == true ? 1 : 0;
                                    i23 = i28;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            case 17:
                                if (i43 == 3) {
                                    int i51 = iG0;
                                    I = l.n(o2Var2.t(iG0), bArr, i20, i31, (i17 << 3) | 4, bVar);
                                    bArr2 = bArr;
                                    if ((i37 & i46) == 0) {
                                        unsafe4.putObject(t13, j10, bVar.f44906c);
                                    } else {
                                        unsafe4.putObject(t13, j10, p1.v(unsafe4.getObject(t13, j10), bVar.f44906c));
                                    }
                                    i37 |= i46;
                                    i31 = i11;
                                    bVar5 = bVar;
                                    i36 = i51;
                                    i32 = i14;
                                    i38 = i41 == true ? 1 : 0;
                                    i34 = i17;
                                    i33 = I;
                                    bArr3 = bArr2;
                                } else {
                                    i21 = iG0;
                                    unsafe2 = unsafe4;
                                    i22 = i35;
                                    i23 = i20;
                                    i16 = i41 == true ? 1 : 0;
                                    i25 = i37;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    unsafe = unsafe2;
                                    i18 = i21;
                                    i15 = i23;
                                    i37 = i25;
                                    i35 = i22;
                                }
                                break;
                            default:
                                i21 = iG0;
                                unsafe2 = unsafe4;
                                i22 = i35;
                                i23 = i20;
                                i16 = i41 == true ? 1 : 0;
                                i25 = i37;
                                i13 = i12;
                                bVar2 = bVar;
                                unsafe = unsafe2;
                                i18 = i21;
                                i15 = i23;
                                i37 = i25;
                                i35 = i22;
                                break;
                        }
                    } else {
                        int i52 = i31;
                        Unsafe unsafe6 = unsafe4;
                        int i53 = iG0;
                        i14 = -1;
                        if (iR0 == 27) {
                            if (i43 == 2) {
                                p1.k kVarA2 = (p1.k) unsafe6.getObject(t13, j10);
                                if (!kVarA2.b0()) {
                                    int size = kVarA2.size();
                                    kVarA2 = kVarA2.a2(size == 0 ? 10 : size * 2);
                                    unsafe6.putObject(t13, j10, kVarA2);
                                }
                                bVar5 = bVar;
                                unsafe4 = unsafe6;
                                int iQ = l.q(o2Var2.t(i53), i41 == true ? 1 : 0, bArr, i40, i52, kVarA2, bVar5);
                                bArr3 = bArr;
                                i31 = i11;
                                i33 = iQ;
                                i38 = i41 == true ? 1 : 0;
                                i36 = i53;
                                i32 = -1;
                                i34 = i17;
                                t13 = t10;
                            } else {
                                unsafe = unsafe6;
                                i38 = i41 == true ? 1 : 0;
                                i18 = i53;
                                i29 = i35;
                                i30 = i37;
                                o2Var = this;
                                i35 = i29;
                                i13 = i12;
                                bVar2 = bVar;
                                i15 = i40;
                            }
                        } else if (iR0 <= 49) {
                            i18 = i53;
                            int i54 = i35;
                            unsafe = unsafe6;
                            i30 = i37;
                            int iE0 = o2Var2.e0(t10, bArr, i40, i11, i41 == true ? 1 : 0, i17, i43, i18, i44, iR0, j10, bVar);
                            i38 = i41 == true ? 1 : 0;
                            if (iE0 != i40) {
                                o2Var2 = this;
                                t13 = t10;
                                bArr3 = bArr;
                                i35 = i54;
                                i31 = i11;
                                i33 = iE0;
                                i36 = i18;
                                i32 = -1;
                                i37 = i30;
                                unsafe4 = unsafe;
                                i34 = i17;
                                bVar5 = bVar;
                            } else {
                                o2Var = this;
                                i35 = i54;
                                i13 = i12;
                                bVar2 = bVar;
                                i15 = iE0;
                            }
                        } else {
                            unsafe = unsafe6;
                            i18 = i53;
                            i29 = i35;
                            i30 = i37;
                            i38 = i41 == true ? 1 : 0;
                            if (iR0 != 50) {
                                bVar2 = bVar;
                                i16 = i38 == true ? 1 : 0;
                                int iB0 = b0(t10, bArr, i40, i11, i16 == true ? 1 : 0, i17, i43, i44, iR0, j10, i18, bVar2);
                                o2Var = this;
                                i18 = i18;
                                if (iB0 != i40) {
                                    t13 = t10;
                                    bArr3 = bArr;
                                    i35 = i29;
                                    i31 = i11;
                                    i38 = i16 == true ? 1 : 0;
                                    i33 = iB0;
                                    i36 = i18;
                                    o2Var2 = o2Var;
                                    bVar5 = bVar2;
                                } else {
                                    i35 = i29;
                                    i13 = i12;
                                    i15 = iB0;
                                    i37 = i30;
                                    if (i16 == i13 || i13 == 0) {
                                        if (!o2Var.f44996f || bVar2.f44907d == s0.d()) {
                                            t12 = t10;
                                            i19 = i16;
                                            iG = l.G(i19 == true ? 1 : 0, bArr, i15, i11, u(t12), bVar);
                                            i31 = i11;
                                        } else {
                                            int i55 = i16;
                                            i2 i2Var = o2Var.f44995e;
                                            m4<?, ?> m4Var = o2Var.f45005o;
                                            i19 = i55 == true ? 1 : 0;
                                            iG = l.g(i19 == true ? 1 : 0, bArr, i15, i11, t10, i2Var, m4Var, bVar2);
                                            t12 = t10;
                                            i31 = i11;
                                        }
                                        i33 = iG;
                                        bArr3 = bArr;
                                        bVar5 = bVar;
                                        i38 = i19 == true ? 1 : 0;
                                        t13 = t12;
                                        i36 = i18;
                                        o2Var2 = o2Var;
                                        i32 = i14;
                                        unsafe4 = unsafe;
                                        i34 = i17;
                                    } else {
                                        t11 = t10;
                                        i31 = i11;
                                        i33 = i15;
                                        i38 = i16;
                                    }
                                }
                            } else if (i43 == 2) {
                                int iA0 = a0(t10, bArr, i40, i11, i18, j10, bVar);
                                i18 = i18;
                                if (iA0 != i40) {
                                    o2Var2 = this;
                                    t13 = t10;
                                    bArr3 = bArr;
                                    i35 = i29;
                                    i31 = i11;
                                    bVar5 = bVar;
                                    i33 = iA0;
                                    i36 = i18;
                                } else {
                                    o2Var = this;
                                    i35 = i29;
                                    i13 = i12;
                                    bVar2 = bVar;
                                    i15 = iA0;
                                }
                            } else {
                                o2Var = this;
                                i35 = i29;
                                i13 = i12;
                                bVar2 = bVar;
                                i15 = i40;
                            }
                            i32 = -1;
                            i37 = i30;
                            unsafe4 = unsafe;
                            i34 = i17;
                        }
                        i16 = i38;
                        i37 = i30;
                        if (i16 == i13) {
                        }
                        if (o2Var.f44996f) {
                            t12 = t10;
                            i19 = i16;
                            iG = l.G(i19 == true ? 1 : 0, bArr, i15, i11, u(t12), bVar);
                            i31 = i11;
                            i33 = iG;
                            bArr3 = bArr;
                            bVar5 = bVar;
                            i38 = i19 == true ? 1 : 0;
                            t13 = t12;
                            i36 = i18;
                            o2Var2 = o2Var;
                            i32 = i14;
                            unsafe4 = unsafe;
                            i34 = i17;
                        }
                    }
                }
                o2Var = o2Var2;
                if (i16 == i13) {
                }
                if (o2Var.f44996f) {
                }
            } else {
                i13 = i12;
                t11 = t13;
                unsafe = unsafe4;
                i14 = i32;
                o2Var = o2Var2;
            }
        }
        if (i35 != i14) {
            unsafe.putInt(t11, i35, i37);
        }
        n4 n4Var = null;
        for (int i56 = o2Var.f45001k; i56 < o2Var.f45002l; i56++) {
            n4Var = (n4) o2Var.o(t11, o2Var.f45000j[i56], n4Var, o2Var.f45005o);
        }
        if (n4Var != null) {
            o2Var.f45005o.o(t11, n4Var);
        }
        if (i13 == 0) {
            if (i33 != i31) {
                throw InvalidProtocolBufferException.h();
            }
        } else if (i33 > i31 || i38 != i13) {
            throw InvalidProtocolBufferException.h();
        }
        return i33;
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public int d(T t10) {
        return this.f44998h ? x(t10) : w(t10);
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public T e() {
        return (T) this.f45003m.a(this.f44995e);
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public boolean equals(T t10, T t11) {
        int length = this.f44991a.length;
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                if (!n(t10, t11, i10)) {
                    break;
                }
                i10 += 3;
            } else if (this.f45005o.g(t10).equals(this.f45005o.g(t11))) {
                if (this.f44996f) {
                    return this.f45006p.c(t10).equals(this.f45006p.c(t11));
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public void f(T t10, w4 w4Var) throws IOException {
        if (w4Var.D() == w4.a.DESCENDING) {
            v0(t10, w4Var);
        } else if (this.f44998h) {
            u0(t10, w4Var);
        } else {
            t0(t10, w4Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public void g(T t10, l3 l3Var, s0 s0Var) throws Throwable {
        s0Var.getClass();
        L(this.f45005o, this.f45006p, t10, l3Var, s0Var);
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public void h(T t10, byte[] bArr, int i10, int i11, l.b bVar) throws IOException {
        if (this.f44998h) {
            d0(t10, bArr, i10, i11, bVar);
        } else {
            c0(t10, bArr, i10, i11, 0, bVar);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.n3
    public int hashCode(T t10) {
        int i10;
        int iS;
        int i11;
        int I;
        int length = this.f44991a.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iS0 = s0(i13);
            int i14 = this.f44991a[i13];
            long j10 = f44984t & iS0;
            int iHashCode = 37;
            switch (r0(iS0)) {
                case 0:
                    i10 = i12 * 53;
                    iS = p1.s(Double.doubleToLongBits(q4.D(t10, j10)));
                    i12 = iS + i10;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iS = Float.floatToIntBits(q4.F(t10, j10));
                    i12 = iS + i10;
                    break;
                case 2:
                    i10 = i12 * 53;
                    iS = p1.s(q4.L(t10, j10));
                    i12 = iS + i10;
                    break;
                case 3:
                    i10 = i12 * 53;
                    iS = p1.s(q4.L(t10, j10));
                    i12 = iS + i10;
                    break;
                case 4:
                    i11 = i12 * 53;
                    I = q4.I(t10, j10);
                    i12 = i11 + I;
                    break;
                case 5:
                    i10 = i12 * 53;
                    iS = p1.s(q4.L(t10, j10));
                    i12 = iS + i10;
                    break;
                case 6:
                    i11 = i12 * 53;
                    I = q4.I(t10, j10);
                    i12 = i11 + I;
                    break;
                case 7:
                    i10 = i12 * 53;
                    iS = p1.k(q4.u(t10, j10));
                    i12 = iS + i10;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iS = ((String) q4.O(t10, j10)).hashCode();
                    i12 = iS + i10;
                    break;
                case 9:
                    Object objO = q4.O(t10, j10);
                    if (objO != null) {
                        iHashCode = objO.hashCode();
                    }
                    i12 = (i12 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iS = q4.O(t10, j10).hashCode();
                    i12 = iS + i10;
                    break;
                case 11:
                    i11 = i12 * 53;
                    I = q4.I(t10, j10);
                    i12 = i11 + I;
                    break;
                case 12:
                    i11 = i12 * 53;
                    I = q4.I(t10, j10);
                    i12 = i11 + I;
                    break;
                case 13:
                    i11 = i12 * 53;
                    I = q4.I(t10, j10);
                    i12 = i11 + I;
                    break;
                case 14:
                    i10 = i12 * 53;
                    iS = p1.s(q4.L(t10, j10));
                    i12 = iS + i10;
                    break;
                case 15:
                    i11 = i12 * 53;
                    I = q4.I(t10, j10);
                    i12 = i11 + I;
                    break;
                case 16:
                    i10 = i12 * 53;
                    iS = p1.s(q4.L(t10, j10));
                    i12 = iS + i10;
                    break;
                case 17:
                    Object objO2 = q4.O(t10, j10);
                    if (objO2 != null) {
                        iHashCode = objO2.hashCode();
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
                    iS = q4.O(t10, j10).hashCode();
                    i12 = iS + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iS = q4.O(t10, j10).hashCode();
                    i12 = iS + i10;
                    break;
                case 51:
                    if (H(t10, i14, i13)) {
                        i10 = i12 * 53;
                        iS = p1.s(Double.doubleToLongBits(W(t10, j10)));
                        i12 = iS + i10;
                    }
                    break;
                case 52:
                    if (H(t10, i14, i13)) {
                        i10 = i12 * 53;
                        iS = Float.floatToIntBits(X(t10, j10));
                        i12 = iS + i10;
                    }
                    break;
                case 53:
                    if (H(t10, i14, i13)) {
                        i10 = i12 * 53;
                        iS = p1.s(Z(t10, j10));
                        i12 = iS + i10;
                    }
                    break;
                case 54:
                    if (H(t10, i14, i13)) {
                        i10 = i12 * 53;
                        iS = p1.s(Z(t10, j10));
                        i12 = iS + i10;
                    }
                    break;
                case 55:
                    if (H(t10, i14, i13)) {
                        i11 = i12 * 53;
                        I = Y(t10, j10);
                        i12 = i11 + I;
                    }
                    break;
                case 56:
                    if (H(t10, i14, i13)) {
                        i10 = i12 * 53;
                        iS = p1.s(Z(t10, j10));
                        i12 = iS + i10;
                    }
                    break;
                case 57:
                    if (H(t10, i14, i13)) {
                        i11 = i12 * 53;
                        I = Y(t10, j10);
                        i12 = i11 + I;
                    }
                    break;
                case 58:
                    if (H(t10, i14, i13)) {
                        i10 = i12 * 53;
                        iS = p1.k(V(t10, j10));
                        i12 = iS + i10;
                    }
                    break;
                case org.objectweb.asm.w.f117752x /* 59 */:
                    if (H(t10, i14, i13)) {
                        i10 = i12 * 53;
                        iS = ((String) q4.O(t10, j10)).hashCode();
                        i12 = iS + i10;
                    }
                    break;
                case 60:
                    if (H(t10, i14, i13)) {
                        i10 = i12 * 53;
                        iS = q4.O(t10, j10).hashCode();
                        i12 = iS + i10;
                    }
                    break;
                case 61:
                    if (H(t10, i14, i13)) {
                        i10 = i12 * 53;
                        iS = q4.O(t10, j10).hashCode();
                        i12 = iS + i10;
                    }
                    break;
                case 62:
                    if (H(t10, i14, i13)) {
                        i11 = i12 * 53;
                        I = Y(t10, j10);
                        i12 = i11 + I;
                    }
                    break;
                case 63:
                    if (H(t10, i14, i13)) {
                        i11 = i12 * 53;
                        I = Y(t10, j10);
                        i12 = i11 + I;
                    }
                    break;
                case 64:
                    if (H(t10, i14, i13)) {
                        i11 = i12 * 53;
                        I = Y(t10, j10);
                        i12 = i11 + I;
                    }
                    break;
                case 65:
                    if (H(t10, i14, i13)) {
                        i10 = i12 * 53;
                        iS = p1.s(Z(t10, j10));
                        i12 = iS + i10;
                    }
                    break;
                case 66:
                    if (H(t10, i14, i13)) {
                        i11 = i12 * 53;
                        I = Y(t10, j10);
                        i12 = i11 + I;
                    }
                    break;
                case 67:
                    if (H(t10, i14, i13)) {
                        i10 = i12 * 53;
                        iS = p1.s(Z(t10, j10));
                        i12 = iS + i10;
                    }
                    break;
                case org.objectweb.asm.d0.f117360p /* 68 */:
                    if (H(t10, i14, i13)) {
                        i10 = i12 * 53;
                        iS = q4.O(t10, j10).hashCode();
                        i12 = iS + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.f45005o.g(t10).hashCode() + (i12 * 53);
        return this.f44996f ? (iHashCode2 * 53) + this.f45006p.c(t10).hashCode() : iHashCode2;
    }

    int v() {
        return this.f44991a.length * 3;
    }
}