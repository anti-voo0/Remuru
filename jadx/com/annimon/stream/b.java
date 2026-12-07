package com.annimon.stream;

import com.annimon.stream.function.a1;
import com.annimon.stream.function.q;
import com.annimon.stream.function.s1;
import com.annimon.stream.function.t1;
import com.annimon.stream.function.u1;
import com.annimon.stream.function.v1;
import com.annimon.stream.function.z0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Collectors.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a1<long[]> f72952a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a1<double[]> f72953b = new v();

    /* JADX INFO: Add missing generic type declarations: [T, M] */
    /* JADX INFO: compiled from: Collectors.java */
    static class a<M, T> implements com.annimon.stream.function.a<M, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.q f72954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.q f72955b;

        a(com.annimon.stream.function.q qVar, com.annimon.stream.function.q qVar2) {
            this.f72954a = qVar;
            this.f72955b = qVar2;
        }

        /* JADX WARN: Incorrect types in method signature: (TM;TT;)V */
        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map map, Object obj) {
            Object objApply = this.f72954a.apply(obj);
            Object objApply2 = this.f72955b.apply(obj);
            objApply2.getClass();
            Object objPut = map.put(objApply, objApply2);
            if (objPut == null) {
                return;
            }
            map.put(objApply, objPut);
            throw b.k(objApply, objPut, objApply2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: Collectors.java */
    static class a0<R> implements com.annimon.stream.function.q<u0<R>, R> {
        a0() {
        }

        public R a(u0<R> u0Var) {
            return u0Var.f72989a;
        }

        @Override // com.annimon.stream.function.q
        public Object apply(Object obj) {
            return ((u0) obj).f72989a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, M] */
    /* JADX INFO: renamed from: com.annimon.stream.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Collectors.java */
    static class C0733b<M, T> implements com.annimon.stream.function.a<M, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.q f72956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.q f72957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.c f72958c;

        C0733b(com.annimon.stream.function.q qVar, com.annimon.stream.function.q qVar2, com.annimon.stream.function.c cVar) {
            this.f72956a = qVar;
            this.f72957b = qVar2;
            this.f72958c = cVar;
        }

        /* JADX WARN: Incorrect types in method signature: (TM;TT;)V */
        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map map, Object obj) {
            b.v(map, this.f72956a.apply(obj), this.f72957b.apply(obj), this.f72958c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [A, T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class b0<A, T> implements com.annimon.stream.function.a<A, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z0 f72959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.a f72960b;

        b0(z0 z0Var, com.annimon.stream.function.a aVar) {
            this.f72959a = z0Var;
            this.f72960b = aVar;
        }

        @Override // com.annimon.stream.function.a
        public void accept(A a10, T t10) {
            if (this.f72959a.test(t10)) {
                this.f72960b.accept(a10, t10);
            }
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    static class c implements a1<StringBuilder> {
        c() {
        }

        public StringBuilder a() {
            return new StringBuilder();
        }

        @Override // com.annimon.stream.function.a1
        public StringBuilder get() {
            return new StringBuilder();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [A, T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class c0<A, T> implements com.annimon.stream.function.a<A, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.a f72961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.q f72962b;

        c0(com.annimon.stream.function.a aVar, com.annimon.stream.function.q qVar) {
            this.f72961a = aVar;
            this.f72962b = qVar;
        }

        @Override // com.annimon.stream.function.a
        public void accept(A a10, T t10) {
            this.f72961a.accept(a10, this.f72962b.apply(t10));
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    static class d implements com.annimon.stream.function.a<StringBuilder, CharSequence> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f72963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f72964b;

        d(CharSequence charSequence, CharSequence charSequence2) {
            this.f72963a = charSequence;
            this.f72964b = charSequence2;
        }

        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(StringBuilder sb2, CharSequence charSequence) {
            if (sb2.length() > 0) {
                sb2.append(this.f72963a);
            } else {
                sb2.append(this.f72964b);
            }
            sb2.append(charSequence);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [A, T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class d0<A, T> implements com.annimon.stream.function.a<A, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.q f72965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.a f72966b;

        /* JADX INFO: Add missing generic type declarations: [U] */
        /* JADX INFO: compiled from: Collectors.java */
        class a<U> implements com.annimon.stream.function.h<U> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object f72967a;

            a(Object obj) {
                this.f72967a = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.annimon.stream.function.h
            public void accept(U u10) {
                d0.this.f72966b.accept(this.f72967a, u10);
            }
        }

        d0(com.annimon.stream.function.q qVar, com.annimon.stream.function.a aVar) {
            this.f72965a = qVar;
            this.f72966b = aVar;
        }

        @Override // com.annimon.stream.function.a
        public void accept(A a10, T t10) {
            com.annimon.stream.p pVar = (com.annimon.stream.p) this.f72965a.apply(t10);
            if (pVar == null) {
                return;
            }
            pVar.T(new a(a10));
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    static class e implements com.annimon.stream.function.q<StringBuilder, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f72969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CharSequence f72970b;

        e(String str, CharSequence charSequence) {
            this.f72969a = str;
            this.f72970b = charSequence;
        }

        @Override // com.annimon.stream.function.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(StringBuilder sb2) {
            if (sb2.length() == 0) {
                return this.f72969a;
            }
            sb2.append(this.f72970b);
            return sb2.toString();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [A, K, M] */
    /* JADX INFO: compiled from: Collectors.java */
    static class e0<A, K, M> implements com.annimon.stream.function.q<Map<K, A>, M> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.q f72971a;

        e0(com.annimon.stream.function.q qVar) {
            this.f72971a = qVar;
        }

        /* JADX WARN: Incorrect return type in method signature: (Ljava/util/Map<TK;TA;>;)TM; */
        public Map a(Map map) {
            for (Map.Entry entry : map.entrySet()) {
                entry.setValue(this.f72971a.apply(entry.getValue()));
            }
            return map;
        }

        @Override // com.annimon.stream.function.q
        public /* bridge */ /* synthetic */ Object apply(Object obj) {
            Map map = (Map) obj;
            a(map);
            return map;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class f<T> implements s1<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.q f72972a;

        f(com.annimon.stream.function.q qVar) {
            this.f72972a = qVar;
        }

        @Override // com.annimon.stream.function.s1
        public double a(T t10) {
            return ((Double) this.f72972a.apply(t10)).doubleValue();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [A, T, K] */
    /* JADX INFO: compiled from: Collectors.java */
    static class f0<A, K, T> implements com.annimon.stream.function.a<Map<K, A>, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.q f72973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.a f72974b;

        f0(com.annimon.stream.function.q qVar, com.annimon.stream.a aVar) {
            this.f72973a = qVar;
            this.f72974b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map<K, A> map, T t10) {
            Object objApply = this.f72973a.apply(t10);
            com.annimon.stream.i.l(objApply, "element cannot be mapped to a null key");
            Object obj = map.get(objApply);
            if (obj == null) {
                obj = this.f72974b.b().get();
                map.put(objApply, obj);
            }
            this.f72974b.c().accept(obj, t10);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class g<T> implements com.annimon.stream.function.a<long[], T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t1 f72975a;

        g(t1 t1Var) {
            this.f72975a = t1Var;
        }

        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(long[] jArr, T t10) {
            jArr[0] = jArr[0] + 1;
            jArr[1] = jArr[1] + ((long) this.f72975a.applyAsInt(t10));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class g0<R, T> implements com.annimon.stream.function.a<R, T> {
        g0() {
        }

        /* JADX WARN: Incorrect types in method signature: (TR;TT;)V */
        public void a(Collection collection, Object obj) {
            collection.add(obj);
        }

        @Override // com.annimon.stream.function.a
        public void accept(Object obj, Object obj2) {
            ((Collection) obj).add(obj2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class h<T> implements com.annimon.stream.function.a<long[], T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u1 f72976a;

        h(u1 u1Var) {
            this.f72976a = u1Var;
        }

        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(long[] jArr, T t10) {
            jArr[0] = jArr[0] + 1;
            jArr[1] = this.f72976a.a(t10) + jArr[1];
        }
    }

    /* JADX INFO: Add missing generic type declarations: [A] */
    /* JADX INFO: compiled from: Collectors.java */
    static class h0<A> implements a1<v0<A>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.a f72977a;

        h0(com.annimon.stream.a aVar) {
            this.f72977a = aVar;
        }

        @Override // com.annimon.stream.function.a1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public v0<A> get() {
            return new v0<>(this.f72977a.b().get(), this.f72977a.b().get());
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    static class i implements com.annimon.stream.function.q<long[], Double> {
        i() {
        }

        @Override // com.annimon.stream.function.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Double apply(long[] jArr) {
            long j10 = jArr[0];
            return j10 == 0 ? Double.valueOf(0.0d) : Double.valueOf(jArr[1] / j10);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [A, T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class i0<A, T> implements com.annimon.stream.function.a<v0<A>, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.a f72978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z0 f72979b;

        i0(com.annimon.stream.function.a aVar, z0 z0Var) {
            this.f72978a = aVar;
            this.f72979b = z0Var;
        }

        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(v0<A> v0Var, T t10) {
            this.f72978a.accept(this.f72979b.test(t10) ? v0Var.f72990a : v0Var.f72991b, t10);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class j<T> implements com.annimon.stream.function.a<double[], T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s1 f72980a;

        j(s1 s1Var) {
            this.f72980a = s1Var;
        }

        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(double[] dArr, T t10) {
            dArr[0] = dArr[0] + 1.0d;
            dArr[1] = this.f72980a.a(t10) + dArr[1];
        }
    }

    /* JADX INFO: Add missing generic type declarations: [A, D] */
    /* JADX INFO: compiled from: Collectors.java */
    static class j0<A, D> implements com.annimon.stream.function.q<v0<A>, Map<Boolean, D>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.a f72981a;

        j0(com.annimon.stream.a aVar) {
            this.f72981a = aVar;
        }

        @Override // com.annimon.stream.function.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<Boolean, D> apply(v0<A> v0Var) {
            com.annimon.stream.function.q qVarA = this.f72981a.a();
            if (qVarA == null) {
                qVarA = new m0();
            }
            HashMap map = new HashMap(2);
            map.put(Boolean.TRUE, qVarA.apply(v0Var.f72990a));
            map.put(Boolean.FALSE, qVarA.apply(v0Var.f72991b));
            return map;
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    static class k implements a1<long[]> {
        k() {
        }

        public long[] a() {
            return new long[]{0, 0};
        }

        @Override // com.annimon.stream.function.a1
        public long[] get() {
            return new long[]{0, 0};
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: compiled from: Collectors.java */
    static class k0<K, V> implements a1<Map<K, V>> {
        k0() {
        }

        public Map<K, V> a() {
            return new HashMap();
        }

        @Override // com.annimon.stream.function.a1
        public Object get() {
            return new HashMap();
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    static class l implements com.annimon.stream.function.q<double[], Double> {
        l() {
        }

        @Override // com.annimon.stream.function.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Double apply(double[] dArr) {
            double d10 = dArr[0];
            return d10 == 0.0d ? Double.valueOf(0.0d) : Double.valueOf(dArr[1] / d10);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: compiled from: Collectors.java */
    static class l0<K, V> implements v1<Map<K, V>> {
        l0() {
        }

        @Override // com.annimon.stream.function.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<K, V> apply(Map<K, V> map) {
            com.annimon.stream.i.m(map.keySet());
            com.annimon.stream.i.m(map.values());
            return Collections.unmodifiableMap(map);
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    static class m implements a1<int[]> {
        m() {
        }

        public int[] a() {
            return new int[]{0};
        }

        @Override // com.annimon.stream.function.a1
        public int[] get() {
            return new int[]{0};
        }
    }

    /* JADX INFO: Add missing generic type declarations: [A, R] */
    /* JADX INFO: compiled from: Collectors.java */
    static class m0<A, R> implements com.annimon.stream.function.q<A, R> {
        m0() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.annimon.stream.function.q
        public R apply(A a10) {
            return a10;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class n<T> implements com.annimon.stream.function.a<int[], T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t1 f72982a;

        n(t1 t1Var) {
            this.f72982a = t1Var;
        }

        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(int[] iArr, T t10) {
            iArr[0] = this.f72982a.applyAsInt(t10) + iArr[0];
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class n0<T> implements a1<List<T>> {
        n0() {
        }

        public List<T> a() {
            return new ArrayList();
        }

        @Override // com.annimon.stream.function.a1
        public Object get() {
            return new ArrayList();
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    static class o implements com.annimon.stream.function.q<int[], Integer> {
        o() {
        }

        @Override // com.annimon.stream.function.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer apply(int[] iArr) {
            return Integer.valueOf(iArr[0]);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class o0<T> implements com.annimon.stream.function.a<List<T>, T> {
        o0() {
        }

        public void a(List<T> list, T t10) {
            list.add(t10);
        }

        @Override // com.annimon.stream.function.a
        public void accept(Object obj, Object obj2) {
            ((List) obj).add(obj2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class p<T> implements com.annimon.stream.function.a<long[], T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ u1 f72983a;

        p(u1 u1Var) {
            this.f72983a = u1Var;
        }

        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(long[] jArr, T t10) {
            jArr[0] = this.f72983a.a(t10) + jArr[0];
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class p0<T> implements v1<List<T>> {
        p0() {
        }

        @Override // com.annimon.stream.function.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> apply(List<T> list) {
            com.annimon.stream.i.m(list);
            return Collections.unmodifiableList(list);
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    static class q implements com.annimon.stream.function.q<long[], Long> {
        q() {
        }

        @Override // com.annimon.stream.function.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long apply(long[] jArr) {
            return Long.valueOf(jArr[0]);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class q0<T> implements a1<Set<T>> {
        q0() {
        }

        public Set<T> a() {
            return new HashSet();
        }

        @Override // com.annimon.stream.function.a1
        public Object get() {
            return new HashSet();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class r<T> implements com.annimon.stream.function.a<double[], T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ s1 f72984a;

        r(s1 s1Var) {
            this.f72984a = s1Var;
        }

        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(double[] dArr, T t10) {
            dArr[0] = this.f72984a.a(t10) + dArr[0];
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class r0<T> implements com.annimon.stream.function.a<Set<T>, T> {
        r0() {
        }

        public void a(Set<T> set, T t10) {
            set.add(t10);
        }

        @Override // com.annimon.stream.function.a
        public void accept(Object obj, Object obj2) {
            ((Set) obj).add(obj2);
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    static class s implements com.annimon.stream.function.q<double[], Double> {
        s() {
        }

        @Override // com.annimon.stream.function.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Double apply(double[] dArr) {
            return Double.valueOf(dArr[0]);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class s0<T> implements v1<Set<T>> {
        s0() {
        }

        @Override // com.annimon.stream.function.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set<T> apply(Set<T> set) {
            com.annimon.stream.i.m(set);
            return Collections.unmodifiableSet(set);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class t<T> implements u1<T> {
        t() {
        }

        @Override // com.annimon.stream.function.u1
        public long a(T t10) {
            return 1L;
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    private static final class t0<T, A, R> implements com.annimon.stream.a<T, A, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a1<A> f72985a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.annimon.stream.function.a<A, T> f72986b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.annimon.stream.function.q<A, R> f72987c;

        public t0(a1<A> a1Var, com.annimon.stream.function.a<A, T> aVar) {
            this(a1Var, aVar, null);
        }

        @Override // com.annimon.stream.a
        public com.annimon.stream.function.q<A, R> a() {
            return this.f72987c;
        }

        @Override // com.annimon.stream.a
        public a1<A> b() {
            return this.f72985a;
        }

        @Override // com.annimon.stream.a
        public com.annimon.stream.function.a<A, T> c() {
            return this.f72986b;
        }

        public t0(a1<A> a1Var, com.annimon.stream.function.a<A, T> aVar, com.annimon.stream.function.q<A, R> qVar) {
            this.f72985a = a1Var;
            this.f72986b = aVar;
            this.f72987c = qVar;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class u<T> implements a1<u0<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f72988a;

        u(Object obj) {
            this.f72988a = obj;
        }

        @Override // com.annimon.stream.function.a1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u0<T> get() {
            return new u0<>(this.f72988a);
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    private static final class u0<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        A f72989a;

        u0(A a10) {
            this.f72989a = a10;
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    static class v implements a1<double[]> {
        v() {
        }

        public double[] a() {
            return new double[]{0.0d, 0.0d};
        }

        @Override // com.annimon.stream.function.a1
        public double[] get() {
            return new double[]{0.0d, 0.0d};
        }
    }

    /* JADX INFO: compiled from: Collectors.java */
    private static final class v0<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final A f72990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final A f72991b;

        v0(A a10, A a11) {
            this.f72990a = a10;
            this.f72991b = a11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class w<T> implements com.annimon.stream.function.a<u0<T>, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.c f72992a;

        w(com.annimon.stream.function.c cVar) {
            this.f72992a = cVar;
        }

        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(u0<T> u0Var, T t10) {
            u0Var.f72989a = this.f72992a.apply(u0Var.f72989a, t10);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class x<T> implements com.annimon.stream.function.q<u0<T>, T> {
        x() {
        }

        public T a(u0<T> u0Var) {
            return u0Var.f72989a;
        }

        @Override // com.annimon.stream.function.q
        public Object apply(Object obj) {
            return ((u0) obj).f72989a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: Collectors.java */
    static class y<R> implements a1<u0<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f72993a;

        y(Object obj) {
            this.f72993a = obj;
        }

        @Override // com.annimon.stream.function.a1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u0<R> get() {
            return new u0<>(this.f72993a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: compiled from: Collectors.java */
    static class z<R, T> implements com.annimon.stream.function.a<u0<R>, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.c f72994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.annimon.stream.function.q f72995b;

        z(com.annimon.stream.function.c cVar, com.annimon.stream.function.q qVar) {
            this.f72994a = cVar;
            this.f72995b = qVar;
        }

        /* JADX WARN: Type inference failed for: r5v2, types: [A, java.lang.Object] */
        @Override // com.annimon.stream.function.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(u0<R> u0Var, T t10) {
            u0Var.f72989a = this.f72994a.apply(u0Var.f72989a, this.f72995b.apply(t10));
        }
    }

    private b() {
    }

    public static <T, R> com.annimon.stream.a<T, ?, R> A(R r10, com.annimon.stream.function.q<? super T, ? extends R> qVar, com.annimon.stream.function.c<R> cVar) {
        return new t0(new y(r10), new z(cVar, qVar), new a0());
    }

    public static <T> com.annimon.stream.a<T, ?, Double> B(s1<? super T> s1Var) {
        return new t0(f72953b, new r(s1Var), new s());
    }

    public static <T> com.annimon.stream.a<T, ?, Integer> C(t1<? super T> t1Var) {
        return new t0(new m(), new n(t1Var), new o());
    }

    public static <T> com.annimon.stream.a<T, ?, Long> D(u1<? super T> u1Var) {
        return new t0(f72952a, new p(u1Var), new q());
    }

    public static <T, R extends Collection<T>> com.annimon.stream.a<T, ?, R> E(a1<R> a1Var) {
        return new t0(a1Var, new g0(), null);
    }

    public static <T> com.annimon.stream.a<T, ?, List<T>> F() {
        return new t0(new n0(), new o0(), null);
    }

    public static <T, K> com.annimon.stream.a<T, ?, Map<K, T>> G(com.annimon.stream.function.q<? super T, ? extends K> qVar) {
        return H(qVar, v1.a.a());
    }

    public static <T, K, V> com.annimon.stream.a<T, ?, Map<K, V>> H(com.annimon.stream.function.q<? super T, ? extends K> qVar, com.annimon.stream.function.q<? super T, ? extends V> qVar2) {
        return K(qVar, qVar2, new k0());
    }

    public static <T, K, V> com.annimon.stream.a<T, ?, Map<K, V>> I(com.annimon.stream.function.q<? super T, ? extends K> qVar, com.annimon.stream.function.q<? super T, ? extends V> qVar2, com.annimon.stream.function.c<V> cVar) {
        return J(qVar, qVar2, cVar, new k0());
    }

    public static <T, K, V, M extends Map<K, V>> com.annimon.stream.a<T, ?, M> J(com.annimon.stream.function.q<? super T, ? extends K> qVar, com.annimon.stream.function.q<? super T, ? extends V> qVar2, com.annimon.stream.function.c<V> cVar, a1<M> a1Var) {
        return new t0(a1Var, new C0733b(qVar, qVar2, cVar), null);
    }

    public static <T, K, V, M extends Map<K, V>> com.annimon.stream.a<T, ?, M> K(com.annimon.stream.function.q<? super T, ? extends K> qVar, com.annimon.stream.function.q<? super T, ? extends V> qVar2, a1<M> a1Var) {
        return new t0(a1Var, new a(qVar, qVar2), null);
    }

    public static <T> com.annimon.stream.a<T, ?, Set<T>> L() {
        return new t0(new q0(), new r0(), null);
    }

    public static <T> com.annimon.stream.a<T, ?, List<T>> M() {
        return i(F(), new p0());
    }

    public static <T, K, V> com.annimon.stream.a<T, ?, Map<K, V>> N(com.annimon.stream.function.q<? super T, ? extends K> qVar, com.annimon.stream.function.q<? super T, ? extends V> qVar2) {
        return i(H(qVar, qVar2), new l0());
    }

    public static <T, K, V> com.annimon.stream.a<T, ?, Map<K, V>> O(com.annimon.stream.function.q<? super T, ? extends K> qVar, com.annimon.stream.function.q<? super T, ? extends V> qVar2, com.annimon.stream.function.c<V> cVar) {
        return i(J(qVar, qVar2, cVar, new k0()), new l0());
    }

    private static <K, V> v1<Map<K, V>> P() {
        return new l0();
    }

    public static <T> com.annimon.stream.a<T, ?, Set<T>> Q() {
        return i(L(), new s0());
    }

    @Deprecated
    public static <T> com.annimon.stream.a<T, ?, Double> c(com.annimon.stream.function.q<? super T, Double> qVar) {
        return d(new f(qVar));
    }

    public static <T> com.annimon.stream.a<T, ?, Double> d(s1<? super T> s1Var) {
        return new t0(f72953b, new j(s1Var), new l());
    }

    private static <T> com.annimon.stream.a<T, ?, Double> e(com.annimon.stream.function.a<long[], T> aVar) {
        return new t0(f72952a, aVar, new i());
    }

    public static <T> com.annimon.stream.a<T, ?, Double> f(t1<? super T> t1Var) {
        return e(new g(t1Var));
    }

    public static <T> com.annimon.stream.a<T, ?, Double> g(u1<? super T> u1Var) {
        return e(new h(u1Var));
    }

    static <A, R> com.annimon.stream.function.q<A, R> h() {
        return new m0();
    }

    public static <T, A, IR, OR> com.annimon.stream.a<T, A, OR> i(com.annimon.stream.a<T, A, IR> aVar, com.annimon.stream.function.q<IR, OR> qVar) {
        com.annimon.stream.function.q qVarA = aVar.a();
        if (qVarA == null) {
            qVarA = new m0();
        }
        return new t0(aVar.b(), aVar.c(), q.a.a(qVarA, qVar));
    }

    public static <T> com.annimon.stream.a<T, ?, Long> j() {
        return D(new t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IllegalStateException k(Object obj, Object obj2, Object obj3) {
        return new IllegalStateException(String.format("Duplicate key %s (attempted merging values %s and %s)", obj, obj2, obj3));
    }

    public static <T, A, R> com.annimon.stream.a<T, ?, R> l(z0<? super T> z0Var, com.annimon.stream.a<? super T, A, R> aVar) {
        return new t0(aVar.b(), new b0(z0Var, aVar.c()), aVar.a());
    }

    public static <T, U, A, R> com.annimon.stream.a<T, ?, R> m(com.annimon.stream.function.q<? super T, ? extends com.annimon.stream.p<? extends U>> qVar, com.annimon.stream.a<? super U, A, R> aVar) {
        return new t0(aVar.b(), new d0(qVar, aVar.c()), aVar.a());
    }

    public static <T, K> com.annimon.stream.a<T, ?, Map<K, List<T>>> n(com.annimon.stream.function.q<? super T, ? extends K> qVar) {
        return p(qVar, new k0(), F());
    }

    public static <T, K, A, D> com.annimon.stream.a<T, ?, Map<K, D>> o(com.annimon.stream.function.q<? super T, ? extends K> qVar, com.annimon.stream.a<? super T, A, D> aVar) {
        return p(qVar, new k0(), aVar);
    }

    public static <T, K, D, A, M extends Map<K, D>> com.annimon.stream.a<T, ?, M> p(com.annimon.stream.function.q<? super T, ? extends K> qVar, a1<M> a1Var, com.annimon.stream.a<? super T, A, D> aVar) {
        com.annimon.stream.function.q qVarA = aVar.a();
        return new t0(a1Var, new f0(qVar, aVar), qVarA != null ? new e0(qVarA) : null);
    }

    private static <K, V> a1<Map<K, V>> q() {
        return new k0();
    }

    public static com.annimon.stream.a<CharSequence, ?, String> r() {
        return t("", "", "");
    }

    public static com.annimon.stream.a<CharSequence, ?, String> s(CharSequence charSequence) {
        return t(charSequence, "", "");
    }

    public static com.annimon.stream.a<CharSequence, ?, String> t(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        return u(charSequence, charSequence2, charSequence3, charSequence2.toString() + charSequence3.toString());
    }

    public static com.annimon.stream.a<CharSequence, ?, String> u(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, String str) {
        return new t0(new c(), new d(charSequence, charSequence2), new e(str, charSequence3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void v(Map<K, V> map, K k10, V v10, com.annimon.stream.function.c<V> cVar) {
        V v11 = map.get(k10);
        if (v11 != null) {
            v10 = (V) cVar.apply(v11, v10);
        }
        if (v10 == null) {
            map.remove(k10);
        } else {
            map.put(k10, v10);
        }
    }

    public static <T, U, A, R> com.annimon.stream.a<T, ?, R> w(com.annimon.stream.function.q<? super T, ? extends U> qVar, com.annimon.stream.a<? super U, A, R> aVar) {
        return new t0(aVar.b(), new c0(aVar.c(), qVar), aVar.a());
    }

    public static <T> com.annimon.stream.a<T, ?, Map<Boolean, List<T>>> x(z0<? super T> z0Var) {
        return y(z0Var, F());
    }

    public static <T, D, A> com.annimon.stream.a<T, ?, Map<Boolean, D>> y(z0<? super T> z0Var, com.annimon.stream.a<? super T, A, D> aVar) {
        return new t0(new h0(aVar), new i0(aVar.c(), z0Var), new j0(aVar));
    }

    public static <T> com.annimon.stream.a<T, ?, T> z(T t10, com.annimon.stream.function.c<T> cVar) {
        return new t0(new u(t10), new w(cVar), new x());
    }
}