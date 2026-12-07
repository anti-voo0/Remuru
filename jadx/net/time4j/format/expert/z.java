package net.time4j.format.expert;

import java.util.AbstractSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import net.time4j.engine.ChronoException;
import net.time4j.m0;

/* JADX INFO: compiled from: ParsedValues.java */
/* JADX INFO: loaded from: classes7.dex */
class z extends x<z> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f113806k = 0.75f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f113807l = -1640531527;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set<net.time4j.engine.q<?>> f113808m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f113809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f113810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<net.time4j.engine.q<?>, Object> f113811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f113812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f113813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f113814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f113815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f113816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f113817i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f113818j = -1;

    /* JADX INFO: compiled from: ParsedValues.java */
    private class b implements Iterator<net.time4j.engine.q<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f113819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f113820b;

        private b() {
            this.f113819a = z.this.f113813e;
            this.f113820b = z.this.f113816h;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public net.time4j.engine.q<?> next() {
            Object obj;
            if (this.f113820b > 0) {
                Object[] objArr = z.this.f113809a;
                do {
                    int i10 = this.f113819a - 1;
                    this.f113819a = i10;
                    if (i10 >= 0) {
                        obj = objArr[i10];
                    }
                } while (obj == null);
                this.f113820b--;
                return (net.time4j.engine.q) net.time4j.engine.q.class.cast(obj);
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f113820b > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    /* JADX INFO: compiled from: ParsedValues.java */
    private class c extends AbstractSet<net.time4j.engine.q<?>> {
        private c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<net.time4j.engine.q<?>> iterator() {
            return new b();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return z.this.f113816h;
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(net.time4j.l0.f114067q);
        hashSet.add(net.time4j.l0.f114071u);
        hashSet.add(net.time4j.l0.f114072v);
        hashSet.add(m0.f114117x);
        hashSet.add(m0.f114119z);
        hashSet.add(m0.B);
        hashSet.add(m0.F);
        f113808m = Collections.unmodifiableSet(hashSet);
    }

    z(int i10, boolean z10) {
        if (z10) {
            this.f113813e = Integer.MIN_VALUE;
            this.f113814f = Integer.MIN_VALUE;
            this.f113815g = Integer.MIN_VALUE;
            this.f113816h = Integer.MIN_VALUE;
            this.f113809a = null;
            this.f113810b = null;
            this.f113812d = new int[3];
            for (int i11 = 0; i11 < 3; i11++) {
                this.f113812d[i11] = Integer.MIN_VALUE;
            }
        } else {
            int iU = U(i10);
            this.f113813e = iU;
            this.f113814f = iU - 1;
            this.f113815g = Z(iU);
            int i12 = this.f113813e;
            this.f113809a = new Object[i12];
            this.f113810b = null;
            this.f113812d = new int[i12];
            this.f113816h = 0;
        }
        this.f113811c = null;
    }

    private static int U(int i10) {
        return Math.max(2, c0((int) Math.ceil(i10 / 0.75f)));
    }

    private static net.time4j.engine.q<Integer> V(int i10) {
        switch (i10) {
            case 0:
                return net.time4j.l0.f114067q;
            case 1:
                return net.time4j.l0.f114071u;
            case 2:
                return net.time4j.l0.f114072v;
            case 3:
                return m0.f114117x;
            case 4:
                return m0.f114119z;
            case 5:
                return m0.B;
            case 6:
                return m0.F;
            default:
                throw new IllegalStateException(android.support.v4.media.a.a("No element index: ", i10));
        }
    }

    private int W(net.time4j.engine.q<?> qVar) {
        Object obj;
        Object[] objArr = this.f113809a;
        if (objArr != null) {
            int iB0 = b0(qVar.hashCode()) & this.f113814f;
            Object obj2 = objArr[iB0];
            if (obj2 == null) {
                return Integer.MIN_VALUE;
            }
            if (qVar.equals(obj2)) {
                return this.f113812d[iB0];
            }
            do {
                iB0 = (iB0 + 1) & this.f113814f;
                obj = objArr[iB0];
                if (obj == null) {
                    return Integer.MIN_VALUE;
                }
            } while (!qVar.equals(obj));
            return this.f113812d[iB0];
        }
        if (qVar == net.time4j.l0.f114067q) {
            return this.f113812d[0];
        }
        if (qVar == net.time4j.l0.f114071u) {
            return this.f113812d[1];
        }
        if (qVar == net.time4j.l0.f114072v) {
            return this.f113812d[2];
        }
        if (qVar == m0.f114117x) {
            return this.f113813e;
        }
        if (qVar == m0.f114119z) {
            return this.f113814f;
        }
        if (qVar == m0.B) {
            return this.f113815g;
        }
        if (qVar == m0.F) {
            return this.f113816h;
        }
        Map<net.time4j.engine.q<?>, Object> map = this.f113811c;
        if (map == null || !map.containsKey(qVar)) {
            return Integer.MIN_VALUE;
        }
        return ((Integer) Integer.class.cast(map.get(qVar))).intValue();
    }

    static boolean Y(net.time4j.engine.q<?> qVar) {
        return f113808m.contains(qVar);
    }

    private static int Z(int i10) {
        return Math.min((int) Math.ceil(i10 * 0.75f), i10 - 1);
    }

    private static int b0(int i10) {
        int i11 = i10 * f113807l;
        return i11 ^ (i11 >>> 16);
    }

    private static int c0(int i10) {
        if (i10 == 0) {
            return 1;
        }
        int i11 = i10 - 1;
        int i12 = i11 | (i11 >> 1);
        int i13 = i12 | (i12 >> 2);
        int i14 = i13 | (i13 >> 4);
        int i15 = i14 | (i14 >> 8);
        return (i15 | (i15 >> 16)) + 1;
    }

    private void f0(int i10) {
        Object obj;
        Object[] objArr = this.f113809a;
        Object[] objArr2 = this.f113810b;
        int[] iArr = this.f113812d;
        int i11 = i10 - 1;
        Object[] objArr3 = new Object[i10];
        Object[] objArr4 = objArr2 == null ? null : new Object[i10];
        int[] iArr2 = new int[i10];
        int i12 = this.f113813e;
        int i13 = this.f113816h;
        for (int i14 = 0; i14 < i13; i14++) {
            do {
                i12--;
                obj = objArr[i12];
            } while (obj == null);
            int iB0 = b0(obj.hashCode()) & i11;
            if (objArr3[iB0] != null) {
                do {
                    iB0 = (iB0 + 1) & i11;
                } while (objArr3[iB0] != null);
            }
            objArr3[iB0] = objArr[i12];
            if (objArr2 != null) {
                objArr4[iB0] = objArr2[i12];
            }
            iArr2[iB0] = iArr[i12];
        }
        this.f113813e = i10;
        this.f113814f = i11;
        this.f113815g = Z(i10);
        this.f113809a = objArr3;
        this.f113810b = objArr4;
        this.f113812d = iArr2;
    }

    private void g0(Object obj) {
        Object obj2;
        Object[] objArr = this.f113809a;
        if (objArr != null) {
            int iB0 = b0(obj.hashCode()) & this.f113814f;
            Object obj3 = objArr[iB0];
            if (obj3 == null) {
                return;
            }
            if (obj.equals(obj3)) {
                h0(iB0);
                return;
            }
            do {
                iB0 = (iB0 + 1) & this.f113814f;
                obj2 = objArr[iB0];
                if (obj2 == null) {
                    return;
                }
            } while (!obj.equals(obj2));
            h0(iB0);
            return;
        }
        if (obj == net.time4j.l0.f114067q) {
            this.f113812d[0] = Integer.MIN_VALUE;
            return;
        }
        if (obj == net.time4j.l0.f114071u) {
            this.f113812d[1] = Integer.MIN_VALUE;
            return;
        }
        if (obj == net.time4j.l0.f114072v) {
            this.f113812d[2] = Integer.MIN_VALUE;
            return;
        }
        if (obj == m0.f114117x) {
            this.f113813e = Integer.MIN_VALUE;
            return;
        }
        if (obj == m0.f114119z) {
            this.f113814f = Integer.MIN_VALUE;
            return;
        }
        if (obj == m0.B) {
            this.f113815g = Integer.MIN_VALUE;
            return;
        }
        if (obj == m0.F) {
            this.f113816h = Integer.MIN_VALUE;
            return;
        }
        Map<net.time4j.engine.q<?>, Object> map = this.f113811c;
        if (map != null) {
            map.remove(obj);
        }
    }

    private void h0(int i10) {
        Object obj;
        this.f113816h--;
        Object[] objArr = this.f113809a;
        while (true) {
            int i11 = (i10 + 1) & this.f113814f;
            while (true) {
                obj = objArr[i11];
                if (obj != null) {
                    int iB0 = b0(obj.hashCode());
                    int i12 = this.f113814f;
                    int i13 = iB0 & i12;
                    if (i10 > i11) {
                        if (i10 >= i13 && i13 > i11) {
                            break;
                        } else {
                            i11 = (i11 + 1) & i12;
                        }
                    } else if (i10 >= i13 || i13 > i11) {
                        break;
                    } else {
                        i11 = (i11 + 1) & i12;
                    }
                } else {
                    objArr[i10] = null;
                    return;
                }
            }
            objArr[i10] = obj;
            Object[] objArr2 = this.f113810b;
            if (objArr2 != null) {
                objArr2[i10] = objArr2[i11];
            }
            int[] iArr = this.f113812d;
            iArr[i10] = iArr[i11];
            i10 = i11;
        }
    }

    @Override // net.time4j.engine.r
    public Set<net.time4j.engine.q<?>> B() {
        if (this.f113809a != null) {
            return new c();
        }
        HashSet hashSet = new HashSet();
        if (this.f113812d[0] != Integer.MIN_VALUE) {
            hashSet.add(net.time4j.l0.f114067q);
        }
        if (this.f113812d[1] != Integer.MIN_VALUE) {
            hashSet.add(net.time4j.l0.f114071u);
        }
        if (this.f113812d[2] != Integer.MIN_VALUE) {
            hashSet.add(net.time4j.l0.f114072v);
        }
        if (this.f113813e != Integer.MIN_VALUE) {
            hashSet.add(m0.f114117x);
        }
        if (this.f113814f != Integer.MIN_VALUE) {
            hashSet.add(m0.f114119z);
        }
        if (this.f113815g != Integer.MIN_VALUE) {
            hashSet.add(m0.B);
        }
        if (this.f113816h != Integer.MIN_VALUE) {
            hashSet.add(m0.F);
        }
        Map<net.time4j.engine.q<?>, Object> map = this.f113811c;
        if (map != null) {
            hashSet.addAll(map.keySet());
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // net.time4j.format.expert.x
    <E> E L() {
        return null;
    }

    @Override // net.time4j.format.expert.x
    void M(net.time4j.engine.q<?> qVar, int i10) {
        Object obj;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Object[] objArr = this.f113809a;
        if (objArr != null) {
            int iB0 = b0(qVar.hashCode()) & this.f113814f;
            Object obj2 = objArr[iB0];
            if (obj2 != null) {
                if (obj2.equals(qVar)) {
                    if (!this.f113817i && this.f113812d[iB0] != i10) {
                        throw new net.time4j.format.expert.a(qVar);
                    }
                    this.f113812d[iB0] = i10;
                    return;
                }
                do {
                    iB0 = (iB0 + 1) & this.f113814f;
                    obj = objArr[iB0];
                    if (obj != null) {
                    }
                } while (!obj.equals(qVar));
                if (!this.f113817i && this.f113812d[iB0] != i10) {
                    throw new net.time4j.format.expert.a(qVar);
                }
                this.f113812d[iB0] = i10;
                return;
            }
            objArr[iB0] = qVar;
            this.f113812d[iB0] = i10;
            int i18 = this.f113816h;
            int i19 = i18 + 1;
            this.f113816h = i19;
            if (i18 >= this.f113815g) {
                f0(U(i19));
                return;
            }
            return;
        }
        if (qVar == net.time4j.l0.f114067q) {
            if (!this.f113817i && (i17 = this.f113812d[0]) != Integer.MIN_VALUE && i17 != i10) {
                throw new net.time4j.format.expert.a(qVar);
            }
            this.f113812d[0] = i10;
            return;
        }
        if (qVar == net.time4j.l0.f114071u) {
            if (!this.f113817i && (i16 = this.f113812d[1]) != Integer.MIN_VALUE && i16 != i10) {
                throw new net.time4j.format.expert.a(qVar);
            }
            this.f113812d[1] = i10;
            return;
        }
        if (qVar == net.time4j.l0.f114072v) {
            if (!this.f113817i && (i15 = this.f113812d[2]) != Integer.MIN_VALUE && i15 != i10) {
                throw new net.time4j.format.expert.a(qVar);
            }
            this.f113812d[2] = i10;
            return;
        }
        if (qVar == m0.f114117x) {
            if (!this.f113817i && (i14 = this.f113813e) != Integer.MIN_VALUE && i14 != i10) {
                throw new net.time4j.format.expert.a(qVar);
            }
            this.f113813e = i10;
            return;
        }
        if (qVar == m0.f114119z) {
            if (!this.f113817i && (i13 = this.f113814f) != Integer.MIN_VALUE && i13 != i10) {
                throw new net.time4j.format.expert.a(qVar);
            }
            this.f113814f = i10;
            return;
        }
        if (qVar == m0.B) {
            if (!this.f113817i && (i12 = this.f113815g) != Integer.MIN_VALUE && i12 != i10) {
                throw new net.time4j.format.expert.a(qVar);
            }
            this.f113815g = i10;
            return;
        }
        if (qVar == m0.F) {
            if (!this.f113817i && (i11 = this.f113816h) != Integer.MIN_VALUE && i11 != i10) {
                throw new net.time4j.format.expert.a(qVar);
            }
            this.f113816h = i10;
            return;
        }
        Map map = this.f113811c;
        if (map == null) {
            map = new HashMap();
            this.f113811c = map;
        }
        Integer numValueOf = Integer.valueOf(i10);
        if (!this.f113817i && map.containsKey(qVar) && !numValueOf.equals(map.get(qVar))) {
            throw new net.time4j.format.expert.a(qVar);
        }
        map.put(qVar, numValueOf);
    }

    @Override // net.time4j.format.expert.x
    void N(net.time4j.engine.q<?> qVar, Object obj) {
        Object obj2;
        if (obj == null) {
            g0(qVar);
            return;
        }
        if (qVar.getType() == Integer.class) {
            M(qVar, ((Integer) Integer.class.cast(obj)).intValue());
            return;
        }
        Object[] objArr = this.f113809a;
        if (objArr == null) {
            Map map = this.f113811c;
            if (map == null) {
                map = new HashMap();
                this.f113811c = map;
            }
            if (!this.f113817i && map.containsKey(qVar) && !obj.equals(map.get(qVar))) {
                throw new net.time4j.format.expert.a(qVar);
            }
            map.put(qVar, obj);
            return;
        }
        if (this.f113810b == null) {
            this.f113810b = new Object[this.f113813e];
        }
        int iB0 = b0(qVar.hashCode()) & this.f113814f;
        Object obj3 = objArr[iB0];
        if (obj3 != null) {
            if (obj3.equals(qVar)) {
                if (!this.f113817i && !obj.equals(this.f113810b[iB0])) {
                    throw new net.time4j.format.expert.a(qVar);
                }
                this.f113810b[iB0] = obj;
                return;
            }
            do {
                iB0 = (iB0 + 1) & this.f113814f;
                obj2 = objArr[iB0];
                if (obj2 != null) {
                }
            } while (!obj2.equals(qVar));
            if (!this.f113817i && !obj.equals(this.f113810b[iB0])) {
                throw new net.time4j.format.expert.a(qVar);
            }
            this.f113810b[iB0] = obj;
            return;
        }
        objArr[iB0] = qVar;
        this.f113810b[iB0] = obj;
        int i10 = this.f113816h;
        int i11 = i10 + 1;
        this.f113816h = i11;
        if (i10 >= this.f113815g) {
            f0(U(i11));
        }
    }

    @Override // net.time4j.format.expert.x
    void O(Object obj) {
    }

    int X() {
        return this.f113818j;
    }

    void d0(z zVar) {
        int i10 = 0;
        if (this.f113809a != null) {
            Object[] objArr = zVar.f113809a;
            while (i10 < objArr.length) {
                Object obj = objArr[i10];
                if (obj != null) {
                    net.time4j.engine.q<?> qVar = (net.time4j.engine.q) net.time4j.engine.q.class.cast(obj);
                    if (qVar.getType() == Integer.class) {
                        M(qVar, zVar.f113812d[i10]);
                    } else {
                        N(qVar, zVar.f113810b[i10]);
                    }
                }
                i10++;
            }
            return;
        }
        int i11 = zVar.f113813e;
        if (i11 != Integer.MIN_VALUE) {
            int i12 = this.f113813e;
            if (i12 != Integer.MIN_VALUE && !this.f113817i && i12 != i11) {
                throw new net.time4j.format.expert.a(m0.f114117x);
            }
            this.f113813e = i11;
        }
        int i13 = zVar.f113814f;
        if (i13 != Integer.MIN_VALUE) {
            int i14 = this.f113814f;
            if (i14 != Integer.MIN_VALUE && !this.f113817i && i14 != i13) {
                throw new net.time4j.format.expert.a(m0.f114119z);
            }
            this.f113814f = i13;
        }
        int i15 = zVar.f113815g;
        if (i15 != Integer.MIN_VALUE) {
            int i16 = this.f113815g;
            if (i16 != Integer.MIN_VALUE && !this.f113817i && i16 != i15) {
                throw new net.time4j.format.expert.a(m0.B);
            }
            this.f113815g = i15;
        }
        int i17 = zVar.f113816h;
        if (i17 != Integer.MIN_VALUE) {
            int i18 = this.f113816h;
            if (i18 != Integer.MIN_VALUE && !this.f113817i && i18 != i17) {
                throw new net.time4j.format.expert.a(m0.F);
            }
            this.f113816h = i17;
        }
        while (i10 < 3) {
            int i19 = zVar.f113812d[i10];
            if (i19 != Integer.MIN_VALUE) {
                int[] iArr = this.f113812d;
                int i20 = iArr[i10];
                if (i20 != Integer.MIN_VALUE && !this.f113817i && i20 != i19) {
                    throw new net.time4j.format.expert.a(V(i10));
                }
                iArr[i10] = i19;
            }
            i10++;
        }
        Map<net.time4j.engine.q<?>, Object> map = zVar.f113811c;
        if (map != null) {
            for (net.time4j.engine.q<?> qVar2 : map.keySet()) {
                N(qVar2, map.get(qVar2));
            }
        }
    }

    void i0() {
        Object[] objArr = this.f113809a;
        if (objArr == null) {
            this.f113813e = Integer.MIN_VALUE;
            this.f113814f = Integer.MIN_VALUE;
            this.f113815g = Integer.MIN_VALUE;
            this.f113816h = Integer.MIN_VALUE;
            for (int i10 = 0; i10 < 3; i10++) {
                this.f113812d[i10] = Integer.MIN_VALUE;
            }
            this.f113811c = null;
        } else {
            this.f113809a = new Object[objArr.length];
        }
        this.f113816h = 0;
    }

    void j0() {
        this.f113817i = true;
    }

    void k0(int i10) {
        this.f113818j = i10;
    }

    @Override // net.time4j.engine.r, net.time4j.engine.p
    public boolean o(net.time4j.engine.q<?> qVar) {
        Object obj;
        if (qVar == null) {
            return false;
        }
        Object[] objArr = this.f113809a;
        if (objArr != null) {
            int iB0 = b0(qVar.hashCode()) & this.f113814f;
            Object obj2 = objArr[iB0];
            if (obj2 == null) {
                return false;
            }
            if (qVar.equals(obj2)) {
                return true;
            }
            do {
                iB0 = (iB0 + 1) & this.f113814f;
                obj = objArr[iB0];
                if (obj == null) {
                    return false;
                }
            } while (!qVar.equals(obj));
            return true;
        }
        if (qVar == net.time4j.l0.f114067q) {
            return this.f113812d[0] != Integer.MIN_VALUE;
        }
        if (qVar == net.time4j.l0.f114071u) {
            return this.f113812d[1] != Integer.MIN_VALUE;
        }
        if (qVar == net.time4j.l0.f114072v) {
            return this.f113812d[2] != Integer.MIN_VALUE;
        }
        if (qVar == m0.f114117x) {
            return this.f113813e != Integer.MIN_VALUE;
        }
        if (qVar == m0.f114119z) {
            return this.f113814f != Integer.MIN_VALUE;
        }
        if (qVar == m0.B) {
            return this.f113815g != Integer.MIN_VALUE;
        }
        if (qVar == m0.F) {
            return this.f113816h != Integer.MIN_VALUE;
        }
        Map<net.time4j.engine.q<?>, Object> map = this.f113811c;
        return map != null && map.containsKey(qVar);
    }

    @Override // net.time4j.engine.r, net.time4j.engine.p
    public int s(net.time4j.engine.q<Integer> qVar) {
        return W(qVar);
    }

    @Override // net.time4j.engine.r, net.time4j.engine.p
    public <V> V v(net.time4j.engine.q<V> qVar) {
        int iB0;
        Object obj;
        Object obj2;
        Class type = qVar.getType();
        if (type == Integer.class) {
            int iW = W(qVar);
            if (iW != Integer.MIN_VALUE) {
                return (V) type.cast(Integer.valueOf(iW));
            }
            throw new ChronoException(net.time4j.g0.a(qVar, new StringBuilder("No value found for: ")));
        }
        Object[] objArr = this.f113809a;
        if (objArr == null) {
            Map<net.time4j.engine.q<?>, Object> map = this.f113811c;
            if (map == null || !map.containsKey(qVar)) {
                throw new ChronoException(net.time4j.g0.a(qVar, new StringBuilder("No value found for: ")));
            }
            return (V) qVar.getType().cast(map.get(qVar));
        }
        if (this.f113810b == null || (obj = objArr[(iB0 = b0(qVar.hashCode()) & this.f113814f)]) == null) {
            throw new ChronoException(net.time4j.g0.a(qVar, new StringBuilder("No value found for: ")));
        }
        if (qVar.equals(obj)) {
            return (V) type.cast(this.f113810b[iB0]);
        }
        do {
            iB0 = (iB0 + 1) & this.f113814f;
            obj2 = objArr[iB0];
            if (obj2 == null) {
                throw new ChronoException(net.time4j.g0.a(qVar, new StringBuilder("No value found for: ")));
            }
        } while (!qVar.equals(obj2));
        return (V) type.cast(this.f113810b[iB0]);
    }
}