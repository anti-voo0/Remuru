package com.google.common.collect;

import com.google.common.collect.m6;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.UShort;

/* JADX INFO: compiled from: RegularImmutableMap.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b(emulated = true, serializable = true)
final class m9<K, V> extends m6<K, V> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte f82977j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f82978k = 128;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f82979l = 32768;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f82980m = 255;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f82981n = 65535;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final m6<Object, Object> f82982o = new m9(null, new Object[0], 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @com.google.common.annotations.d
    private static final long f82983p = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @tb.a
    private final transient Object f82984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @com.google.common.annotations.e
    final transient Object[] f82985h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final transient int f82986i;

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static class a<K, V> extends y6<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final transient m6<K, V> f82987i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final transient Object[] f82988j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final transient int f82989k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final transient int f82990l;

        /* JADX INFO: renamed from: com.google.common.collect.m9$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RegularImmutableMap.java */
        class C0879a extends k6<Map.Entry<K, V>> {
            C0879a() {
            }

            @Override // com.google.common.collect.g6
            public boolean j() {
                return true;
            }

            @Override // com.google.common.collect.k6, com.google.common.collect.g6
            @com.google.common.annotations.d
            Object n() {
                return super.n();
            }

            @Override // java.util.List
            /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(int index) {
                com.google.common.base.j0.C(index, a.this.f82990l);
                int i10 = index * 2;
                Object obj = a.this.f82988j[a.this.f82989k + i10];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f82988j[i10 + (a.this.f82989k ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f82990l;
            }
        }

        a(m6<K, V> map, Object[] alternatingKeysAndValues, int keyOffset, int size) {
            this.f82987i = map;
            this.f82988j = alternatingKeysAndValues;
            this.f82989k = keyOffset;
            this.f82990l = size;
        }

        @Override // com.google.common.collect.y6
        k6<Map.Entry<K, V>> G() {
            return new C0879a();
        }

        @Override // com.google.common.collect.g6
        int c(Object[] dst, int offset) {
            return b().c(dst, offset);
        }

        @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            if (object instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) object;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f82987i.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return true;
        }

        @Override // com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
        /* JADX INFO: renamed from: l */
        public mb<Map.Entry<K, V>> iterator() {
            return b().iterator();
        }

        @Override // com.google.common.collect.y6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f82990l;
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static final class b<K> extends y6<K> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final transient m6<K, ?> f82992i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final transient k6<K> f82993j;

        b(m6<K, ?> map, k6<K> list) {
            this.f82992i = map;
            this.f82993j = list;
        }

        @Override // com.google.common.collect.y6, com.google.common.collect.g6
        public k6<K> b() {
            return this.f82993j;
        }

        @Override // com.google.common.collect.g6
        int c(Object[] dst, int offset) {
            return this.f82993j.c(dst, offset);
        }

        @Override // com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tb.a Object object) {
            return this.f82992i.get(object) != null;
        }

        @Override // com.google.common.collect.y6, com.google.common.collect.g6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet, com.google.common.collect.ba
        public Iterator iterator() {
            return this.f82993j.iterator();
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return true;
        }

        @Override // com.google.common.collect.y6, com.google.common.collect.g6
        /* JADX INFO: renamed from: l */
        public mb<K> iterator() {
            return this.f82993j.iterator();
        }

        @Override // com.google.common.collect.y6, com.google.common.collect.g6
        @com.google.common.annotations.c
        @com.google.common.annotations.d
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f82992i.size();
        }
    }

    /* JADX INFO: compiled from: RegularImmutableMap.java */
    static final class c extends k6<Object> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final transient Object[] f82994f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final transient int f82995g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final transient int f82996h;

        c(Object[] alternatingKeysAndValues, int offset, int size) {
            this.f82994f = alternatingKeysAndValues;
            this.f82995g = offset;
            this.f82996h = size;
        }

        @Override // java.util.List
        public Object get(int index) {
            com.google.common.base.j0.C(index, this.f82996h);
            Object obj = this.f82994f[(index * 2) + this.f82995g];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // com.google.common.collect.g6
        boolean j() {
            return true;
        }

        @Override // com.google.common.collect.k6, com.google.common.collect.g6
        Object n() {
            return super.n();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f82996h;
        }
    }

    private m9(@tb.a Object hashTable, Object[] alternatingKeysAndValues, int size) {
        this.f82984g = hashTable;
        this.f82985h = alternatingKeysAndValues;
        this.f82986i = size;
    }

    static <K, V> m9<K, V> I(int n10, Object[] alternatingKeysAndValues) {
        return J(n10, alternatingKeysAndValues, null);
    }

    static <K, V> m9<K, V> J(int n10, Object[] alternatingKeysAndValues, m6.b<K, V> builder) {
        if (n10 == 0) {
            return (m9) f82982o;
        }
        if (n10 == 1) {
            Objects.requireNonNull(alternatingKeysAndValues[0]);
            Objects.requireNonNull(alternatingKeysAndValues[1]);
            return new m9<>(null, alternatingKeysAndValues, 1);
        }
        com.google.common.base.j0.d0(n10, alternatingKeysAndValues.length >> 1);
        Object objK = K(alternatingKeysAndValues, n10, y6.w(n10), 0);
        if (objK instanceof Object[]) {
            Object[] objArr = (Object[]) objK;
            m6.b.a aVar = (m6.b.a) objArr[2];
            if (builder == null) {
                throw aVar.a();
            }
            builder.f82926e = aVar;
            Object obj = objArr[0];
            int iIntValue = ((Integer) objArr[1]).intValue();
            alternatingKeysAndValues = Arrays.copyOf(alternatingKeysAndValues, iIntValue * 2);
            objK = obj;
            n10 = iIntValue;
        }
        return new m9<>(objK, alternatingKeysAndValues, n10);
    }

    @tb.a
    private static Object K(Object[] alternatingKeysAndValues, int n10, int tableSize, int keyOffset) {
        int i10;
        m6.b.a aVar = null;
        int i11 = 1;
        if (n10 == 1) {
            Objects.requireNonNull(alternatingKeysAndValues[keyOffset]);
            Objects.requireNonNull(alternatingKeysAndValues[keyOffset ^ 1]);
            return null;
        }
        int i12 = tableSize - 1;
        if (tableSize <= 128) {
            byte[] bArr = new byte[tableSize];
            Arrays.fill(bArr, (byte) -1);
            int i13 = 0;
            for (int i14 = 0; i14 < n10; i14++) {
                int i15 = (i14 * 2) + keyOffset;
                int i16 = (i13 * 2) + keyOffset;
                Object obj = alternatingKeysAndValues[i15];
                Objects.requireNonNull(obj);
                Object obj2 = alternatingKeysAndValues[i15 ^ 1];
                Objects.requireNonNull(obj2);
                int iC = b6.c(obj.hashCode());
                while (true) {
                    int i17 = iC & i12;
                    int i18 = bArr[i17] & 255;
                    if (i18 == 255) {
                        bArr[i17] = (byte) i16;
                        if (i13 < i14) {
                            alternatingKeysAndValues[i16] = obj;
                            alternatingKeysAndValues[i16 ^ 1] = obj2;
                        }
                        i13++;
                    } else {
                        if (obj.equals(alternatingKeysAndValues[i18])) {
                            int i19 = i18 ^ 1;
                            Object obj3 = alternatingKeysAndValues[i19];
                            Objects.requireNonNull(obj3);
                            aVar = new m6.b.a(obj, obj2, obj3);
                            alternatingKeysAndValues[i19] = obj2;
                            break;
                        }
                        iC = i17 + 1;
                    }
                }
            }
            return i13 == n10 ? bArr : new Object[]{bArr, Integer.valueOf(i13), aVar};
        }
        if (tableSize <= 32768) {
            short[] sArr = new short[tableSize];
            Arrays.fill(sArr, (short) -1);
            int i20 = 0;
            for (int i21 = 0; i21 < n10; i21++) {
                int i22 = (i21 * 2) + keyOffset;
                int i23 = (i20 * 2) + keyOffset;
                Object obj4 = alternatingKeysAndValues[i22];
                Objects.requireNonNull(obj4);
                Object obj5 = alternatingKeysAndValues[i22 ^ 1];
                Objects.requireNonNull(obj5);
                int iC2 = b6.c(obj4.hashCode());
                while (true) {
                    int i24 = iC2 & i12;
                    int i25 = sArr[i24] & UShort.f107783d;
                    if (i25 == 65535) {
                        sArr[i24] = (short) i23;
                        if (i20 < i21) {
                            alternatingKeysAndValues[i23] = obj4;
                            alternatingKeysAndValues[i23 ^ 1] = obj5;
                        }
                        i20++;
                    } else {
                        if (obj4.equals(alternatingKeysAndValues[i25])) {
                            int i26 = i25 ^ 1;
                            Object obj6 = alternatingKeysAndValues[i26];
                            Objects.requireNonNull(obj6);
                            aVar = new m6.b.a(obj4, obj5, obj6);
                            alternatingKeysAndValues[i26] = obj5;
                            break;
                        }
                        iC2 = i24 + 1;
                    }
                }
            }
            return i20 == n10 ? sArr : new Object[]{sArr, Integer.valueOf(i20), aVar};
        }
        int[] iArr = new int[tableSize];
        Arrays.fill(iArr, -1);
        int i27 = 0;
        int i28 = 0;
        while (i27 < n10) {
            int i29 = (i27 * 2) + keyOffset;
            int i30 = (i28 * 2) + keyOffset;
            Object obj7 = alternatingKeysAndValues[i29];
            Objects.requireNonNull(obj7);
            Object obj8 = alternatingKeysAndValues[i29 ^ i11];
            Objects.requireNonNull(obj8);
            int iC3 = b6.c(obj7.hashCode());
            while (true) {
                int i31 = iC3 & i12;
                int i32 = iArr[i31];
                if (i32 == -1) {
                    iArr[i31] = i30;
                    if (i28 < i27) {
                        alternatingKeysAndValues[i30] = obj7;
                        alternatingKeysAndValues[i30 ^ 1] = obj8;
                    }
                    i28++;
                    i10 = i11;
                } else {
                    i10 = i11;
                    if (obj7.equals(alternatingKeysAndValues[i32])) {
                        int i33 = i32 ^ 1;
                        Object obj9 = alternatingKeysAndValues[i33];
                        Objects.requireNonNull(obj9);
                        aVar = new m6.b.a(obj7, obj8, obj9);
                        alternatingKeysAndValues[i33] = obj8;
                        break;
                    }
                    iC3 = i31 + 1;
                    i11 = i10;
                }
            }
            i27++;
            i11 = i10;
        }
        int i34 = i11;
        if (i28 == n10) {
            return iArr;
        }
        Object[] objArr = new Object[3];
        objArr[0] = iArr;
        objArr[i34] = Integer.valueOf(i28);
        objArr[2] = aVar;
        return objArr;
    }

    @tb.a
    static Object L(Object[] alternatingKeysAndValues, int n10, int tableSize, int keyOffset) {
        Object objK = K(alternatingKeysAndValues, n10, tableSize, keyOffset);
        if (objK instanceof Object[]) {
            throw ((m6.b.a) ((Object[]) objK)[2]).a();
        }
        return objK;
    }

    @tb.a
    static Object M(@tb.a Object hashTableObject, Object[] alternatingKeysAndValues, int size, int keyOffset, @tb.a Object key) {
        if (key == null) {
            return null;
        }
        if (size == 1) {
            Object obj = alternatingKeysAndValues[keyOffset];
            Objects.requireNonNull(obj);
            if (!obj.equals(key)) {
                return null;
            }
            Object obj2 = alternatingKeysAndValues[keyOffset ^ 1];
            Objects.requireNonNull(obj2);
            return obj2;
        }
        if (hashTableObject == null) {
            return null;
        }
        if (hashTableObject instanceof byte[]) {
            byte[] bArr = (byte[]) hashTableObject;
            int length = bArr.length - 1;
            int iC = b6.c(key.hashCode());
            while (true) {
                int i10 = iC & length;
                int i11 = bArr[i10] & 255;
                if (i11 == 255) {
                    return null;
                }
                if (key.equals(alternatingKeysAndValues[i11])) {
                    return alternatingKeysAndValues[i11 ^ 1];
                }
                iC = i10 + 1;
            }
        } else if (hashTableObject instanceof short[]) {
            short[] sArr = (short[]) hashTableObject;
            int length2 = sArr.length - 1;
            int iC2 = b6.c(key.hashCode());
            while (true) {
                int i12 = iC2 & length2;
                int i13 = sArr[i12] & UShort.f107783d;
                if (i13 == 65535) {
                    return null;
                }
                if (key.equals(alternatingKeysAndValues[i13])) {
                    return alternatingKeysAndValues[i13 ^ 1];
                }
                iC2 = i12 + 1;
            }
        } else {
            int[] iArr = (int[]) hashTableObject;
            int length3 = iArr.length - 1;
            int iC3 = b6.c(key.hashCode());
            while (true) {
                int i14 = iC3 & length3;
                int i15 = iArr[i14];
                if (i15 == -1) {
                    return null;
                }
                if (key.equals(alternatingKeysAndValues[i15])) {
                    return alternatingKeysAndValues[i15 ^ 1];
                }
                iC3 = i14 + 1;
            }
        }
    }

    @Override // com.google.common.collect.m6
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    Object H() {
        return new m6.e(this);
    }

    @Override // com.google.common.collect.m6, java.util.Map
    @tb.a
    public V get(@tb.a Object obj) {
        V v10 = (V) M(this.f82984g, this.f82985h, this.f82986i, 0, obj);
        if (v10 == null) {
            return null;
        }
        return v10;
    }

    @Override // com.google.common.collect.m6
    y6<Map.Entry<K, V>> i() {
        return new a(this, this.f82985h, 0, this.f82986i);
    }

    @Override // com.google.common.collect.m6
    y6<K> j() {
        return new b(this, new c(this.f82985h, 0, this.f82986i));
    }

    @Override // com.google.common.collect.m6
    g6<V> k() {
        return new c(this.f82985h, 1, this.f82986i);
    }

    @Override // com.google.common.collect.m6
    boolean o() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f82986i;
    }
}