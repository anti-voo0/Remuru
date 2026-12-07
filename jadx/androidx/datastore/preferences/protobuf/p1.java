package androidx.datastore.preferences.protobuf;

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
/* JADX INFO: loaded from: classes2.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f45010a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f45011b = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f45012c = 4096;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f45013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f45014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final z f45015f;

    /* JADX INFO: compiled from: Internal.java */
    public interface a extends k<Boolean> {
        void C(boolean z10);

        @Override // androidx.datastore.preferences.protobuf.p1.k, androidx.datastore.preferences.protobuf.p1.b
        /* JADX INFO: renamed from: a */
        k<Boolean> a2(int i10);

        boolean getBoolean(int i10);

        boolean h(int i10, boolean z10);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface b extends k<Double> {
        void L(double d10);

        @Override // 
        /* JADX INFO: renamed from: a */
        k<Double> a2(int i10);

        double getDouble(int i10);

        double u(int i10, double d10);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface c {
        int getNumber();
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface d<T extends c> {
        T a(int i10);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface e {
        boolean a(int i10);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface f extends k<Float> {
        void P(float f10);

        @Override // androidx.datastore.preferences.protobuf.p1.k, androidx.datastore.preferences.protobuf.p1.b
        /* JADX INFO: renamed from: a */
        k<Float> a2(int i10);

        float getFloat(int i10);

        float r(int i10, float f10);
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface g extends k<Integer> {
        @Override // androidx.datastore.preferences.protobuf.p1.k, androidx.datastore.preferences.protobuf.p1.b
        /* JADX INFO: renamed from: a */
        k<Integer> a2(int i10);

        void d0(int i10);

        int getInt(int i10);

        int p(int i10, int i11);
    }

    /* JADX INFO: compiled from: Internal.java */
    public static class h<F, T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<F> f45016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<F, T> f45017b;

        /* JADX INFO: compiled from: Internal.java */
        public interface a<F, T> {
            T a(F f10);
        }

        public h(List<F> list, a<F, T> aVar) {
            this.f45016a = list;
            this.f45017b = aVar;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i10) {
            return (T) this.f45017b.a(this.f45016a.get(i10));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f45016a.size();
        }
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface i extends k<Long> {
        void H(long j10);

        @Override // androidx.datastore.preferences.protobuf.p1.k, androidx.datastore.preferences.protobuf.p1.b
        /* JADX INFO: renamed from: a */
        k<Long> a2(int i10);

        long getLong(int i10);

        long v(int i10, long j10);
    }

    /* JADX INFO: compiled from: Internal.java */
    public static class j<K, V, RealValue> extends AbstractMap<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<K, RealValue> f45018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b<RealValue, V> f45019b;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: compiled from: Internal.java */
        static class a<T> implements b<Integer, T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f45020a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f45021b;

            a(d dVar, c cVar) {
                this.f45020a = dVar;
                this.f45021b = cVar;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)Ljava/lang/Integer; */
            @Override // androidx.datastore.preferences.protobuf.p1.j.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Integer b(c cVar) {
                return Integer.valueOf(cVar.getNumber());
            }

            /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Integer;)TT; */
            @Override // androidx.datastore.preferences.protobuf.p1.j.b
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public c a(Integer num) {
                c cVarA = this.f45020a.a(num.intValue());
                return cVarA == null ? this.f45021b : cVarA;
            }
        }

        /* JADX INFO: compiled from: Internal.java */
        public interface b<A, B> {
            B a(A a10);

            A b(B b10);
        }

        /* JADX INFO: compiled from: Internal.java */
        private class c implements Map.Entry<K, V> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Map.Entry<K, RealValue> f45022a;

            public c(Map.Entry<K, RealValue> entry) {
                this.f45022a = entry;
            }

            @Override // java.util.Map.Entry
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                return (obj instanceof Map.Entry) && getKey().equals(((Map.Entry) obj).getKey()) && getValue().equals(getValue());
            }

            @Override // java.util.Map.Entry
            public K getKey() {
                return this.f45022a.getKey();
            }

            @Override // java.util.Map.Entry
            public V getValue() {
                return (V) j.this.f45019b.a(this.f45022a.getValue());
            }

            @Override // java.util.Map.Entry
            public int hashCode() {
                return this.f45022a.hashCode();
            }

            @Override // java.util.Map.Entry
            public V setValue(V v10) {
                RealValue value = this.f45022a.setValue((RealValue) j.this.f45019b.b(v10));
                if (value == null) {
                    return null;
                }
                return (V) j.this.f45019b.a(value);
            }
        }

        /* JADX INFO: compiled from: Internal.java */
        private class d implements Iterator<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Iterator<Map.Entry<K, RealValue>> f45024a;

            public d(Iterator<Map.Entry<K, RealValue>> it) {
                this.f45024a = it;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> next() {
                return new c(this.f45024a.next());
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f45024a.hasNext();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.f45024a.remove();
            }
        }

        /* JADX INFO: compiled from: Internal.java */
        private class e extends AbstractSet<Map.Entry<K, V>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Set<Map.Entry<K, RealValue>> f45026a;

            public e(Set<Map.Entry<K, RealValue>> set) {
                this.f45026a = set;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new d(this.f45026a.iterator());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.f45026a.size();
            }
        }

        public j(Map<K, RealValue> map, b<RealValue, V> bVar) {
            this.f45018a = map;
            this.f45019b = bVar;
        }

        public static <T extends c> b<Integer, T> b(d<T> dVar, T t10) {
            return new a(dVar, t10);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new e(this.f45018a.entrySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            RealValue realvalue = this.f45018a.get(obj);
            if (realvalue == null) {
                return null;
            }
            return this.f45019b.a(realvalue);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.AbstractMap, java.util.Map
        public V put(K k10, V v10) {
            RealValue realvaluePut = this.f45018a.put(k10, this.f45019b.b(v10));
            if (realvaluePut == null) {
                return null;
            }
            return this.f45019b.a(realvaluePut);
        }
    }

    /* JADX INFO: compiled from: Internal.java */
    public interface k<E> extends List<E>, RandomAccess {
        void R();

        /* JADX INFO: renamed from: a */
        k<E> a2(int i10);

        boolean b0();
    }

    static {
        byte[] bArr = new byte[0];
        f45013d = bArr;
        f45014e = ByteBuffer.wrap(bArr);
        f45015f = z.r(bArr, 0, bArr.length, false);
    }

    private p1() {
    }

    public static byte[] a(String str) {
        return str.getBytes(f45011b);
    }

    public static ByteBuffer b(String str) {
        return ByteBuffer.wrap(str.getBytes(f45011b));
    }

    public static w c(String str) {
        return w.w(str.getBytes(f45011b));
    }

    static <T> T d(T t10) {
        t10.getClass();
        return t10;
    }

    static <T> T e(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    public static ByteBuffer f(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBufferDuplicate.capacity());
        byteBufferAllocate.put(byteBufferDuplicate);
        byteBufferAllocate.clear();
        return byteBufferAllocate;
    }

    public static boolean g(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (byteBuffer.capacity() != byteBuffer2.capacity()) {
            return false;
        }
        return byteBuffer.duplicate().clear().equals(byteBuffer2.duplicate().clear());
    }

    public static boolean i(List<ByteBuffer> list, List<ByteBuffer> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!h(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static <T extends i2> T j(Class<T> cls) {
        try {
            Method method = cls.getMethod("getDefaultInstance", null);
            return (T) method.invoke(method, null);
        } catch (Exception e10) {
            throw new RuntimeException(o1.a("Failed to get default instance for ", cls), e10);
        }
    }

    public static int k(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    public static int l(List<byte[]> list) {
        int iN = 1;
        for (byte[] bArr : list) {
            iN = (iN * 31) + n(bArr, 0, bArr.length);
        }
        return iN;
    }

    public static int m(byte[] bArr) {
        return n(bArr, 0, bArr.length);
    }

    static int n(byte[] bArr, int i10, int i11) {
        int iW = w(i11, bArr, i10, i11);
        if (iW == 0) {
            return 1;
        }
        return iW;
    }

    public static int o(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            int iW = w(byteBuffer.capacity(), byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
            if (iW == 0) {
                return 1;
            }
            return iW;
        }
        int iCapacity = byteBuffer.capacity() <= 4096 ? byteBuffer.capacity() : 4096;
        byte[] bArr = new byte[iCapacity];
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        int iCapacity2 = byteBuffer.capacity();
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

    public static int q(c cVar) {
        return cVar.getNumber();
    }

    public static int r(List<? extends c> list) {
        Iterator<? extends c> it = list.iterator();
        int number = 1;
        while (it.hasNext()) {
            number = (number * 31) + it.next().getNumber();
        }
        return number;
    }

    public static int s(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static boolean t(w wVar) {
        return wVar.Q();
    }

    public static boolean u(byte[] bArr) {
        return r4.t(bArr);
    }

    static Object v(Object obj, Object obj2) {
        return ((i2) obj).u1().u2((i2) obj2).J1();
    }

    static int w(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    public static String x(String str) {
        return new String(str.getBytes(f45011b), f45010a);
    }

    public static byte[] y(String str) {
        return str.getBytes(f45010a);
    }

    public static String z(byte[] bArr) {
        return new String(bArr, f45010a);
    }
}