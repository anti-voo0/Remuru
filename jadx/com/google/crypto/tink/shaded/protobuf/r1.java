package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: Internal.java */
/* JADX INFO: loaded from: classes5.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f86998a = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f86999b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Charset f87000c = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f87001d = 4096;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f87002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ByteBuffer f87003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final z f87004g;

    /* JADX INFO: compiled from: Internal.java */
    public interface a extends l<Boolean> {
        void C(boolean element);

        @Override // com.google.crypto.tink.shaded.protobuf.r1.l, com.google.crypto.tink.shaded.protobuf.r1.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        l<Boolean> a2(int capacity);

        boolean getBoolean(int index);

        @x
        boolean h(int index, boolean element);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface b extends l<Double> {
        void L(double element);

        @Override // com.google.crypto.tink.shaded.protobuf.r1.l, com.google.crypto.tink.shaded.protobuf.r1.b
        /* JADX INFO: renamed from: a */
        l<Double> a2(int capacity);

        double getDouble(int index);

        @x
        double u(int index, double element);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface c {
        int getNumber();
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface d<T extends c> {
        T a(int number);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface e {
        boolean a(int number);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface f extends l<Float> {
        void P(float element);

        @Override // com.google.crypto.tink.shaded.protobuf.r1.l, com.google.crypto.tink.shaded.protobuf.r1.b
        /* JADX INFO: renamed from: a */
        l<Float> a2(int capacity);

        float getFloat(int index);

        @x
        float r(int index, float element);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface g extends l<Integer> {
        @Override // com.google.crypto.tink.shaded.protobuf.r1.l, com.google.crypto.tink.shaded.protobuf.r1.b
        /* JADX INFO: renamed from: a */
        l<Integer> a2(int capacity);

        void d0(int element);

        int getInt(int index);

        @x
        int p(int index, int element);
    }

    /* JADX INFO: compiled from: Internal.java */
    public static class h<T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f87005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<T> f87006b;

        /* JADX INFO: compiled from: Internal.java */
        public interface a<T> {
            T a(int from);
        }

        public h(g fromList, a<T> converter) {
            this.f87005a = fromList;
            this.f87006b = converter;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int index) {
            return this.f87006b.a(this.f87005a.getInt(index));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f87005a.size();
        }
    }

    /* JADX INFO: compiled from: Internal.java */
    public static class i<F, T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<F> f87007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<F, T> f87008b;

        /* JADX INFO: compiled from: Internal.java */
        public interface a<F, T> {
            T a(F from);
        }

        public i(List<F> fromList, a<F, T> converter) {
            this.f87007a = fromList;
            this.f87008b = converter;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i10) {
            return (T) this.f87008b.a(this.f87007a.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f87007a.size();
        }
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface j extends l<Long> {
        void H(long element);

        @Override // com.google.crypto.tink.shaded.protobuf.r1.l, com.google.crypto.tink.shaded.protobuf.r1.b
        /* JADX INFO: renamed from: a */
        l<Long> a2(int capacity);

        long getLong(int index);

        @x
        long v(int index, long element);
    }

    /* JADX INFO: compiled from: Internal.java */
    public static class k<K, V, RealValue> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<K, RealValue> f87009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b<RealValue, V> f87010b;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: Internal.java */
        class a<T> implements b<Integer, T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f87011a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f87012b;

            a(final d val$enumMap, final c val$unrecognizedValue) {
                this.f87011a = val$enumMap;
                this.f87012b = val$unrecognizedValue;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Integer; */
            @Override // com.google.crypto.tink.shaded.protobuf.r1.k.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Integer b(c value) {
                return Integer.valueOf(value.getNumber());
            }

            /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Integer;)TT; */
            @Override // com.google.crypto.tink.shaded.protobuf.r1.k.b
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public c a(Integer value) {
                c cVarA = this.f87011a.a(value.intValue());
                return cVarA == null ? this.f87012b : cVarA;
            }
        }

        /* JADX INFO: compiled from: Internal.java */
        public interface b<A, B> {
            B a(A object);

            A b(B object);
        }

        /* JADX INFO: compiled from: Internal.java */
        private class c implements Map.Entry<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Map.Entry<K, RealValue> f87013a;

            public c(Map.Entry<K, RealValue> realEntry) {
                this.f87013a = realEntry;
            }

            @Override // java.util.Map.Entry
            public boolean equals(Object o10) {
                if (o10 == this) {
                    return true;
                }
                return (o10 instanceof Map.Entry) && getKey().equals(((Map.Entry) o10).getKey()) && getValue().equals(getValue());
            }

            @Override // java.util.Map.Entry
            public K getKey() {
                return this.f87013a.getKey();
            }

            @Override // java.util.Map.Entry
            public V getValue() {
                return (V) k.this.f87010b.a(this.f87013a.getValue());
            }

            @Override // java.util.Map.Entry
            public int hashCode() {
                return this.f87013a.hashCode();
            }

            @Override // java.util.Map.Entry
            public V setValue(V v10) {
                RealValue value = this.f87013a.setValue((RealValue) k.this.f87010b.b(v10));
                if (value == null) {
                    return null;
                }
                return (V) k.this.f87010b.a(value);
            }
        }

        /* JADX INFO: compiled from: Internal.java */
        private class d implements Iterator<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator<Map.Entry<K, RealValue>> f87015a;

            public d(Iterator<Map.Entry<K, RealValue>> realIterator) {
                this.f87015a = realIterator;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return new c(this.f87015a.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f87015a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f87015a.remove();
            }
        }

        /* JADX INFO: compiled from: Internal.java */
        private class e extends AbstractSet<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Set<Map.Entry<K, RealValue>> f87017a;

            public e(Set<Map.Entry<K, RealValue>> realSet) {
                this.f87017a = realSet;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new d(this.f87017a.iterator());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.f87017a.size();
            }
        }

        public k(Map<K, RealValue> realMap, b<RealValue, V> valueConverter) {
            this.f87009a = realMap;
            this.f87010b = valueConverter;
        }

        public static <T extends c> b<Integer, T> b(final d<T> enumMap, final T unrecognizedValue) {
            return new a(enumMap, unrecognizedValue);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new e(this.f87009a.entrySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object key) {
            RealValue realvalue = this.f87009a.get(key);
            if (realvalue == null) {
                return null;
            }
            return this.f87010b.a(realvalue);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k10, V v10) {
            RealValue realvaluePut = this.f87009a.put(k10, this.f87010b.b(v10));
            if (realvaluePut == null) {
                return null;
            }
            return this.f87010b.a(realvaluePut);
        }
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface l<E> extends List<E>, RandomAccess {
        void R();

        /* JADX INFO: renamed from: a */
        l<E> a2(int capacity);

        boolean b0();
    }

    static {
        byte[] bArr = new byte[0];
        f87002e = bArr;
        f87003f = ByteBuffer.wrap(bArr);
        f87004g = z.s(bArr, 0, bArr.length, false);
    }

    private r1() {
    }

    public static byte[] a(String bytes) {
        return bytes.getBytes(f87000c);
    }

    public static ByteBuffer b(String bytes) {
        return ByteBuffer.wrap(bytes.getBytes(f87000c));
    }

    public static u c(String bytes) {
        return u.w(bytes.getBytes(f87000c));
    }

    static <T> T d(T obj) {
        obj.getClass();
        return obj;
    }

    static <T> T e(T obj, String message) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(message);
    }

    public static ByteBuffer f(ByteBuffer source) {
        ByteBuffer byteBufferDuplicate = source.duplicate();
        byteBufferDuplicate.clear();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferDuplicate.capacity());
        byteBufferAllocate.put(byteBufferDuplicate);
        byteBufferAllocate.clear();
        return byteBufferAllocate;
    }

    public static boolean g(List<byte[]> a10, List<byte[]> b10) {
        if (a10.size() != b10.size()) {
            return false;
        }
        for (int i10 = 0; i10 < a10.size(); i10++) {
            if (!Arrays.equals(a10.get(i10), b10.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(ByteBuffer a10, ByteBuffer b10) {
        if (a10.capacity() != b10.capacity()) {
            return false;
        }
        ByteBuffer byteBufferDuplicate = a10.duplicate();
        byteBufferDuplicate.clear();
        ByteBuffer byteBufferDuplicate2 = b10.duplicate();
        byteBufferDuplicate2.clear();
        return byteBufferDuplicate.equals(byteBufferDuplicate2);
    }

    public static boolean i(List<ByteBuffer> a10, List<ByteBuffer> b10) {
        if (a10.size() != b10.size()) {
            return false;
        }
        for (int i10 = 0; i10 < a10.size(); i10++) {
            if (!h(a10.get(i10), b10.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static <T extends o2> T j(Class<T> clazz) {
        try {
            Method method = clazz.getMethod("getDefaultInstance", null);
            return (T) method.invoke(method, null);
        } catch (Exception e10) {
            throw new RuntimeException(androidx.datastore.preferences.protobuf.o1.a("Failed to get default instance for ", clazz), e10);
        }
    }

    public static int k(boolean b10) {
        return b10 ? 1231 : 1237;
    }

    public static int l(List<byte[]> list) {
        int iN = 1;
        for (byte[] bArr : list) {
            iN = (iN * 31) + n(bArr, 0, bArr.length);
        }
        return iN;
    }

    public static int m(byte[] bytes) {
        return n(bytes, 0, bytes.length);
    }

    static int n(byte[] bytes, int offset, int length) {
        int iW = w(length, bytes, offset, length);
        if (iW == 0) {
            return 1;
        }
        return iW;
    }

    public static int o(ByteBuffer bytes) {
        if (bytes.hasArray()) {
            int iW = w(bytes.capacity(), bytes.array(), bytes.arrayOffset(), bytes.capacity());
            if (iW == 0) {
                return 1;
            }
            return iW;
        }
        int iCapacity = bytes.capacity() <= 4096 ? bytes.capacity() : 4096;
        byte[] bArr = new byte[iCapacity];
        ByteBuffer byteBufferDuplicate = bytes.duplicate();
        byteBufferDuplicate.clear();
        int iCapacity2 = bytes.capacity();
        while (byteBufferDuplicate.remaining() > 0) {
            int iRemaining = byteBufferDuplicate.remaining() <= iCapacity ? byteBufferDuplicate.remaining() : iCapacity;
            byteBufferDuplicate.get(bArr, 0, iRemaining);
            iCapacity2 = w(iCapacity2, bArr, 0, iRemaining);
        }
        if (iCapacity2 == 0) {
            return 1;
        }
        return iCapacity2;
    }

    public static int p(List<ByteBuffer> list) {
        Iterator<ByteBuffer> it = list.iterator();
        int iO = 1;
        while (it.hasNext()) {
            iO = (iO * 31) + o(it.next());
        }
        return iO;
    }

    public static int q(c e10) {
        return e10.getNumber();
    }

    public static int r(List<? extends c> list) {
        Iterator<? extends c> it = list.iterator();
        int number = 1;
        while (it.hasNext()) {
            number = (number * 31) + it.next().getNumber();
        }
        return number;
    }

    public static int s(long n10) {
        return (int) (n10 ^ (n10 >>> 32));
    }

    public static boolean t(u byteString) {
        return byteString.X();
    }

    public static boolean u(byte[] byteArray) {
        return t4.t(byteArray);
    }

    static Object v(Object destination, Object source) {
        return ((o2) destination).u1().Z7((o2) source).J1();
    }

    static int w(int h10, byte[] bytes, int offset, int length) {
        for (int i10 = offset; i10 < offset + length; i10++) {
            h10 = (h10 * 31) + bytes[i10];
        }
        return h10;
    }

    public static String x(String bytes) {
        return new String(bytes.getBytes(f87000c), f86999b);
    }

    public static byte[] y(String value) {
        return value.getBytes(f86999b);
    }

    public static String z(byte[] bytes) {
        return new String(bytes, f86999b);
    }
}