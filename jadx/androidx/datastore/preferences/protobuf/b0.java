package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.b2;
import androidx.datastore.preferences.protobuf.u4;
import androidx.datastore.preferences.protobuf.w4;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedOutputStreamWriter.java */
/* JADX INFO: loaded from: classes2.dex */
final class b0 implements w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f44807a;

    /* JADX INFO: compiled from: CodedOutputStreamWriter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44808a;

        static {
            int[] iArr = new int[u4.b.values().length];
            f44808a = iArr;
            try {
                iArr[u4.b.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44808a[u4.b.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44808a[u4.b.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44808a[u4.b.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44808a[u4.b.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f44808a[u4.b.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f44808a[u4.b.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f44808a[u4.b.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f44808a[u4.b.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f44808a[u4.b.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f44808a[u4.b.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f44808a[u4.b.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private b0(CodedOutputStream codedOutputStream) {
        p1.e(codedOutputStream, "output");
        this.f44807a = codedOutputStream;
        codedOutputStream.f44759a = this;
    }

    public static b0 T(CodedOutputStream codedOutputStream) {
        b0 b0Var = codedOutputStream.f44759a;
        return b0Var != null ? b0Var : new b0(codedOutputStream);
    }

    private <V> void V(int i10, boolean z10, V v10, b2.b<Boolean, V> bVar) throws IOException {
        this.f44807a.g2(i10, 2);
        this.f44807a.h2(b2.b(bVar, Boolean.valueOf(z10), v10));
        b2.l(this.f44807a, bVar, Boolean.valueOf(z10), v10);
    }

    private <V> void W(int i10, b2.b<Integer, V> bVar, Map<Integer, V> map) throws IOException {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator<Integer> it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = it.next().intValue();
            i11++;
        }
        Arrays.sort(iArr);
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = iArr[i12];
            V v10 = map.get(Integer.valueOf(i13));
            this.f44807a.g2(i10, 2);
            this.f44807a.h2(b2.b(bVar, Integer.valueOf(i13), v10));
            b2.l(this.f44807a, bVar, Integer.valueOf(i13), v10);
        }
    }

    private <V> void X(int i10, b2.b<Long, V> bVar, Map<Long, V> map) throws IOException {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator<Long> it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            jArr[i11] = it.next().longValue();
            i11++;
        }
        Arrays.sort(jArr);
        for (int i12 = 0; i12 < size; i12++) {
            long j10 = jArr[i12];
            V v10 = map.get(Long.valueOf(j10));
            this.f44807a.g2(i10, 2);
            this.f44807a.h2(b2.b(bVar, Long.valueOf(j10), v10));
            b2.l(this.f44807a, bVar, Long.valueOf(j10), v10);
        }
    }

    private <K, V> void Y(int i10, b2.b<K, V> bVar, Map<K, V> map) throws IOException {
        switch (a.f44808a[bVar.f44815a.ordinal()]) {
            case 1:
                V v10 = map.get(Boolean.FALSE);
                if (v10 != null) {
                    V(i10, false, v10, bVar);
                }
                V v11 = map.get(Boolean.TRUE);
                if (v11 != null) {
                    V(i10, true, v11, bVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                W(i10, bVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                X(i10, bVar, map);
                return;
            case 12:
                Z(i10, bVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + bVar.f44815a);
        }
    }

    private <V> void Z(int i10, b2.b<String, V> bVar, Map<String, V> map) throws IOException {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator<String> it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            strArr[i11] = it.next();
            i11++;
        }
        Arrays.sort(strArr);
        for (int i12 = 0; i12 < size; i12++) {
            String str = strArr[i12];
            V v10 = map.get(str);
            this.f44807a.g2(i10, 2);
            this.f44807a.h2(b2.b(bVar, str, v10));
            b2.l(this.f44807a, bVar, str, v10);
        }
    }

    private void a0(int i10, Object obj) throws IOException {
        if (obj instanceof String) {
            this.f44807a.e(i10, (String) obj);
        } else {
            this.f44807a.N(i10, (w) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void A(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.h(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int iX0 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iX0 += CodedOutputStream.x0(list.get(i12).intValue());
        }
        this.f44807a.h2(iX0);
        while (i11 < list.size()) {
            this.f44807a.J1(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void B(int i10, double d10) throws IOException {
        this.f44807a.B(i10, d10);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void C(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.n(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            i12 += 8;
        }
        this.f44807a.h2(i12);
        while (i11 < list.size()) {
            this.f44807a.D1(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public w4.a D() {
        return w4.a.ASCENDING;
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void E(int i10, Object obj) throws IOException {
        this.f44807a.L1(i10, (i2) obj);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void F(int i10, long j10) throws IOException {
        this.f44807a.f(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void G(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.c(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            i12 += 4;
        }
        this.f44807a.h2(i12);
        while (i11 < list.size()) {
            this.f44807a.C1(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void H(int i10, List<Boolean> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.p(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            i12++;
        }
        this.f44807a.h2(i12);
        while (i11 < list.size()) {
            this.f44807a.T(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void I(int i10, Object obj) throws IOException {
        this.f44807a.F1(i10, (i2) obj);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void J(int i10, float f10) throws IOException {
        this.f44807a.J(i10, f10);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void K(int i10, int i11) throws IOException {
        this.f44807a.h(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void L(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.f(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int iB1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iB1 += CodedOutputStream.b1(list.get(i12).longValue());
        }
        this.f44807a.h2(iB1);
        while (i11 < list.size()) {
            this.f44807a.i2(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void M(int i10, int i11) throws IOException {
        this.f44807a.M(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void N(int i10, w wVar) throws IOException {
        this.f44807a.N(i10, wVar);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void O(int i10, Object obj, n3 n3Var) throws IOException {
        this.f44807a.M1(i10, (i2) obj, n3Var);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public <K, V> void P(int i10, b2.b<K, V> bVar, Map<K, V> map) throws IOException {
        if (this.f44807a.h1()) {
            Y(i10, bVar, map);
            return;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            this.f44807a.g2(i10, 2);
            this.f44807a.h2(b2.b(bVar, entry.getKey(), entry.getValue()));
            b2.l(this.f44807a, bVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void Q(int i10, List<?> list, n3 n3Var) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            R(i10, list.get(i11), n3Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void R(int i10, Object obj, n3 n3Var) throws IOException {
        this.f44807a.G1(i10, (i2) obj, n3Var);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void S(int i10, List<?> list, n3 n3Var) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            O(i10, list.get(i11), n3Var);
        }
    }

    public int U() {
        return this.f44807a.f1();
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void a(int i10, List<Float> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.J(i10, list.get(i11).floatValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            i12 += 4;
        }
        this.f44807a.h2(i12);
        while (i11 < list.size()) {
            this.f44807a.E1(list.get(i11).floatValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public final void b(int i10, Object obj) throws IOException {
        if (obj instanceof w) {
            this.f44807a.Y1(i10, (w) obj);
        } else {
            this.f44807a.P1(i10, (i2) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void c(int i10, int i11) throws IOException {
        this.f44807a.c(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void d(int i10, List<?> list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            I(i10, list.get(i11));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void e(int i10, String str) throws IOException {
        this.f44807a.e(i10, str);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void f(int i10, long j10) throws IOException {
        this.f44807a.f(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void g(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.h(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int iX0 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iX0 += CodedOutputStream.x0(list.get(i12).intValue());
        }
        this.f44807a.h2(iX0);
        while (i11 < list.size()) {
            this.f44807a.J1(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void h(int i10, int i11) throws IOException {
        this.f44807a.h(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void i(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.c(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            i12 += 4;
        }
        this.f44807a.h2(i12);
        while (i11 < list.size()) {
            this.f44807a.C1(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void j(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.l(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int iZ0 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZ0 += CodedOutputStream.Z0(list.get(i12).intValue());
        }
        this.f44807a.h2(iZ0);
        while (i11 < list.size()) {
            this.f44807a.h2(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void k(int i10, long j10) throws IOException {
        this.f44807a.k(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void l(int i10, int i11) throws IOException {
        this.f44807a.l(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void m(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.f(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int iB1 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iB1 += CodedOutputStream.b1(list.get(i12).longValue());
        }
        this.f44807a.h2(iB1);
        while (i11 < list.size()) {
            this.f44807a.i2(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void n(int i10, long j10) throws IOException {
        this.f44807a.n(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void o(int i10, List<?> list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            E(i10, list.get(i11));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void p(int i10, boolean z10) throws IOException {
        this.f44807a.p(i10, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void q(int i10, int i11) throws IOException {
        this.f44807a.c(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void r(int i10) throws IOException {
        this.f44807a.g2(i10, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void s(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.n(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            i12 += 8;
        }
        this.f44807a.h2(i12);
        while (i11 < list.size()) {
            this.f44807a.D1(list.get(i11).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void t(int i10) throws IOException {
        this.f44807a.g2(i10, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void u(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.M(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int iS0 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iS0 += CodedOutputStream.S0(list.get(i12).intValue());
        }
        this.f44807a.h2(iS0);
        while (i11 < list.size()) {
            this.f44807a.d2(list.get(i11).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void v(int i10, List<Double> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.B(i10, list.get(i11).doubleValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).getClass();
            i12 += 8;
        }
        this.f44807a.h2(i12);
        while (i11 < list.size()) {
            this.f44807a.A1(list.get(i11).doubleValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void w(int i10, List<w> list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f44807a.N(i10, list.get(i11));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void x(int i10, List<String> list) throws IOException {
        int i11 = 0;
        if (!(list instanceof v1)) {
            while (i11 < list.size()) {
                this.f44807a.e(i10, list.get(i11));
                i11++;
            }
        } else {
            v1 v1Var = (v1) list;
            while (i11 < list.size()) {
                a0(i10, v1Var.k0(i11));
                i11++;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void y(int i10, long j10) throws IOException {
        this.f44807a.n(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.w4
    public void z(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f44807a.k(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.f44807a.g2(i10, 2);
        int iU0 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iU0 += CodedOutputStream.U0(list.get(i12).longValue());
        }
        this.f44807a.h2(iU0);
        while (i11 < list.size()) {
            this.f44807a.e2(list.get(i11).longValue());
            i11++;
        }
    }
}