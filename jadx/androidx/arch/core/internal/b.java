package androidx.arch.core.internal;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: SafeIterableMap.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class b<K, V> implements Iterable<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c<K, V> f3120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c<K, V> f3121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakHashMap<f<K, V>, Boolean> f3122c = new WeakHashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3123d = 0;

    /* JADX INFO: compiled from: SafeIterableMap.java */
    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // androidx.arch.core.internal.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f3127d;
        }

        @Override // androidx.arch.core.internal.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f3126c;
        }
    }

    /* JADX INFO: renamed from: androidx.arch.core.internal.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SafeIterableMap.java */
    private static class C0011b<K, V> extends e<K, V> {
        C0011b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // androidx.arch.core.internal.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.f3126c;
        }

        @Override // androidx.arch.core.internal.b.e
        c<K, V> c(c<K, V> cVar) {
            return cVar.f3127d;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    static class c<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        final K f3124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        final V f3125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        c<K, V> f3126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        c<K, V> f3127d;

        c(@o0 K k10, @o0 V v10) {
            this.f3124a = k10;
            this.f3125b = v10;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f3124a.equals(cVar.f3124a) && this.f3125b.equals(cVar.f3125b);
        }

        @Override // java.util.Map.Entry
        @o0
        public K getKey() {
            return this.f3124a;
        }

        @Override // java.util.Map.Entry
        @o0
        public V getValue() {
            return this.f3125b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f3124a.hashCode() ^ this.f3125b.hashCode();
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f3124a + "=" + this.f3125b;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public class d extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c<K, V> f3128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3129b = true;

        d() {
        }

        @Override // androidx.arch.core.internal.b.f
        void a(@o0 c<K, V> cVar) {
            c<K, V> cVar2 = this.f3128a;
            if (cVar == cVar2) {
                c<K, V> cVar3 = cVar2.f3127d;
                this.f3128a = cVar3;
                this.f3129b = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.f3129b) {
                this.f3129b = false;
                this.f3128a = b.this.f3120a;
            } else {
                c<K, V> cVar = this.f3128a;
                this.f3128a = cVar != null ? cVar.f3126c : null;
            }
            return this.f3128a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f3129b) {
                return b.this.f3120a != null;
            }
            c<K, V> cVar = this.f3128a;
            return (cVar == null || cVar.f3126c == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    private static abstract class e<K, V> extends f<K, V> implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        c<K, V> f3131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c<K, V> f3132b;

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.f3131a = cVar2;
            this.f3132b = cVar;
        }

        private c<K, V> e() {
            c<K, V> cVar = this.f3132b;
            c<K, V> cVar2 = this.f3131a;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return c(cVar);
        }

        @Override // androidx.arch.core.internal.b.f
        public void a(@o0 c<K, V> cVar) {
            if (this.f3131a == cVar && cVar == this.f3132b) {
                this.f3132b = null;
                this.f3131a = null;
            }
            c<K, V> cVar2 = this.f3131a;
            if (cVar2 == cVar) {
                this.f3131a = b(cVar2);
            }
            if (this.f3132b == cVar) {
                this.f3132b = e();
            }
        }

        abstract c<K, V> b(c<K, V> cVar);

        abstract c<K, V> c(c<K, V> cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.f3132b;
            this.f3132b = e();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3132b != null;
        }
    }

    /* JADX INFO: compiled from: SafeIterableMap.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static abstract class f<K, V> {
        abstract void a(@o0 c<K, V> cVar);
    }

    @q0
    public Map.Entry<K, V> b() {
        return this.f3120a;
    }

    @q0
    protected c<K, V> c(K k10) {
        c<K, V> cVar = this.f3120a;
        while (cVar != null && !cVar.f3124a.equals(k10)) {
            cVar = cVar.f3126c;
        }
        return cVar;
    }

    @o0
    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0011b c0011b = new C0011b(this.f3121b, this.f3120a);
        this.f3122c.put(c0011b, Boolean.FALSE);
        return c0011b;
    }

    @o0
    public b<K, V>.d e() {
        b<K, V>.d dVar = new d();
        this.f3122c.put(dVar, Boolean.FALSE);
        return dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
    
        if (((androidx.arch.core.internal.b.e) r5).hasNext() != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (obj != this) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (size() == bVar.size()) {
                Iterator<Map.Entry<K, V>> it = iterator();
                Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
                while (true) {
                    e eVar = (e) it;
                    if (!eVar.hasNext()) {
                        break;
                    }
                    e eVar2 = (e) it2;
                    if (!eVar2.hasNext()) {
                        break;
                    }
                    Map.Entry<K, V> next = eVar.next();
                    Map.Entry<K, V> next2 = eVar2.next();
                    if (next == null && next2 != null) {
                        return false;
                    }
                    if (next != null && !next.equals(next2)) {
                        return false;
                    }
                }
            } else {
                return false;
            }
        } else {
            return true;
        }
    }

    @q0
    public Map.Entry<K, V> f() {
        return this.f3121b;
    }

    public int hashCode() {
        Iterator<Map.Entry<K, V>> it = iterator();
        int iHashCode = 0;
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                return iHashCode;
            }
            iHashCode += eVar.next().hashCode();
        }
    }

    c<K, V> i(@o0 K k10, @o0 V v10) {
        c<K, V> cVar = new c<>(k10, v10);
        this.f3123d++;
        c<K, V> cVar2 = this.f3121b;
        if (cVar2 == null) {
            this.f3120a = cVar;
            this.f3121b = cVar;
            return cVar;
        }
        cVar2.f3126c = cVar;
        cVar.f3127d = cVar2;
        this.f3121b = cVar;
        return cVar;
    }

    @Override // java.lang.Iterable
    @o0
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.f3120a, this.f3121b);
        this.f3122c.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public V j(@o0 K k10, @o0 V v10) {
        c<K, V> cVarC = c(k10);
        if (cVarC != null) {
            return cVarC.f3125b;
        }
        i(k10, v10);
        return null;
    }

    public V l(@o0 K k10) {
        c<K, V> cVarC = c(k10);
        if (cVarC == null) {
            return null;
        }
        this.f3123d--;
        if (!this.f3122c.isEmpty()) {
            Iterator<f<K, V>> it = this.f3122c.keySet().iterator();
            while (it.hasNext()) {
                it.next().a(cVarC);
            }
        }
        c<K, V> cVar = cVarC.f3127d;
        if (cVar != null) {
            cVar.f3126c = cVarC.f3126c;
        } else {
            this.f3120a = cVarC.f3126c;
        }
        c<K, V> cVar2 = cVarC.f3126c;
        if (cVar2 != null) {
            cVar2.f3127d = cVar;
        } else {
            this.f3121b = cVar;
        }
        cVarC.f3126c = null;
        cVarC.f3127d = null;
        return cVarC.f3125b;
    }

    public int size() {
        return this.f3123d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (true) {
            e eVar = (e) it;
            if (!eVar.hasNext()) {
                sb2.append("]");
                return sb2.toString();
            }
            sb2.append(eVar.next().toString());
            if (eVar.hasNext()) {
                sb2.append(", ");
            }
        }
    }
}