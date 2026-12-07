package com.google.common.base;

import com.google.common.base.b0;
import com.google.common.base.z;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Predicates.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.b(emulated = true)
@com.google.common.base.k
public final class l0 {

    /* JADX INFO: compiled from: Predicates.java */
    private static class b<T> implements k0<T>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f81913b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<? extends k0<? super T>> f81914a;

        @Override // com.google.common.base.k0
        public boolean apply(@g0 T t10) {
            for (int i10 = 0; i10 < this.f81914a.size(); i10++) {
                if (!this.f81914a.get(i10).apply(t10)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.base.k0
        public boolean equals(@tb.a Object obj) {
            if (obj instanceof b) {
                return this.f81914a.equals(((b) obj).f81914a);
            }
            return false;
        }

        public int hashCode() {
            return this.f81914a.hashCode() + 306654252;
        }

        public String toString() {
            return l0.w("and", this.f81914a);
        }

        private b(List<? extends k0<? super T>> components) {
            this.f81914a = components;
        }
    }

    /* JADX INFO: compiled from: Predicates.java */
    private static class c<A, B> implements k0<A>, Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f81915c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final k0<B> f81916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final t<A, ? extends B> f81917b;

        @Override // com.google.common.base.k0
        public boolean apply(@g0 A a10) {
            return this.f81916a.apply(this.f81917b.apply(a10));
        }

        @Override // com.google.common.base.k0
        public boolean equals(@tb.a Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (this.f81917b.equals(cVar.f81917b) && this.f81916a.equals(cVar.f81916a)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f81917b.hashCode() ^ this.f81916a.hashCode();
        }

        public String toString() {
            return this.f81916a + "(" + this.f81917b + ")";
        }

        private c(k0<B> p10, t<A, ? extends B> f10) {
            p10.getClass();
            this.f81916a = p10;
            f10.getClass();
            this.f81917b = f10;
        }
    }

    /* JADX INFO: compiled from: Predicates.java */
    @com.google.common.annotations.c
    private static class d extends e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f81918c = 0;

        d(String string) {
            super(i0.a(string));
        }

        @Override // com.google.common.base.l0.e
        public String toString() {
            return android.support.v4.media.c.a(new StringBuilder("Predicates.containsPattern("), this.f81920a.e(), ")");
        }
    }

    /* JADX INFO: compiled from: Predicates.java */
    @com.google.common.annotations.c
    private static class e implements k0<CharSequence>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f81919b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.google.common.base.h f81920a;

        e(com.google.common.base.h pattern) {
            pattern.getClass();
            this.f81920a = pattern;
        }

        @Override // com.google.common.base.k0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(CharSequence t10) {
            return ((z.a) this.f81920a.d(t10)).f82036a.find();
        }

        @Override // com.google.common.base.k0
        public boolean equals(@tb.a Object obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (d0.a(this.f81920a.e(), eVar.f81920a.e()) && this.f81920a.b() == eVar.f81920a.b()) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f81920a.e(), Integer.valueOf(this.f81920a.b())});
        }

        public String toString() {
            b0.b bVarC = b0.c(this.f81920a);
            bVarC.f("pattern", this.f81920a.e());
            bVarC.d("pattern.flags", this.f81920a.b());
            return android.support.v4.media.d.a("Predicates.contains(", bVarC.toString(), ")");
        }
    }

    /* JADX INFO: compiled from: Predicates.java */
    private static class f<T> implements k0<T>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f81921b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Collection<?> f81922a;

        @Override // com.google.common.base.k0
        public boolean apply(@g0 T t10) {
            try {
                return this.f81922a.contains(t10);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // com.google.common.base.k0
        public boolean equals(@tb.a Object obj) {
            if (obj instanceof f) {
                return this.f81922a.equals(((f) obj).f81922a);
            }
            return false;
        }

        public int hashCode() {
            return this.f81922a.hashCode();
        }

        public String toString() {
            return "Predicates.in(" + this.f81922a + ")";
        }

        private f(Collection<?> target) {
            target.getClass();
            this.f81922a = target;
        }
    }

    /* JADX INFO: compiled from: Predicates.java */
    @com.google.common.annotations.c
    private static class g<T> implements k0<T>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @com.google.common.annotations.d
        private static final long f81923b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f81924a;

        @Override // com.google.common.base.k0
        public boolean apply(@g0 T o10) {
            return this.f81924a.isInstance(o10);
        }

        @Override // com.google.common.base.k0
        public boolean equals(@tb.a Object obj) {
            return (obj instanceof g) && this.f81924a == ((g) obj).f81924a;
        }

        public int hashCode() {
            return this.f81924a.hashCode();
        }

        public String toString() {
            return "Predicates.instanceOf(" + this.f81924a.getName() + ")";
        }

        private g(Class<?> clazz) {
            clazz.getClass();
            this.f81924a = clazz;
        }
    }

    /* JADX INFO: compiled from: Predicates.java */
    private static class h implements k0<Object>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f81925b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f81926a;

        <T> k0<T> a() {
            return this;
        }

        @Override // com.google.common.base.k0
        public boolean apply(@tb.a Object o10) {
            return this.f81926a.equals(o10);
        }

        @Override // com.google.common.base.k0
        public boolean equals(@tb.a Object obj) {
            if (obj instanceof h) {
                return this.f81926a.equals(((h) obj).f81926a);
            }
            return false;
        }

        public int hashCode() {
            return this.f81926a.hashCode();
        }

        public String toString() {
            return androidx.camera.core.impl.d.a(new StringBuilder("Predicates.equalTo("), this.f81926a, ")");
        }

        private h(Object target) {
            this.f81926a = target;
        }
    }

    /* JADX INFO: compiled from: Predicates.java */
    private static class i<T> implements k0<T>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f81927b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final k0<T> f81928a;

        i(k0<T> predicate) {
            predicate.getClass();
            this.f81928a = predicate;
        }

        @Override // com.google.common.base.k0
        public boolean apply(@g0 T t10) {
            return !this.f81928a.apply(t10);
        }

        @Override // com.google.common.base.k0
        public boolean equals(@tb.a Object obj) {
            if (obj instanceof i) {
                return this.f81928a.equals(((i) obj).f81928a);
            }
            return false;
        }

        public int hashCode() {
            return ~this.f81928a.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.f81928a + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Predicates.java */
    static abstract class j implements k0<Object> {
        public static final j ALWAYS_TRUE = new a("ALWAYS_TRUE", 0);
        public static final j ALWAYS_FALSE = new b("ALWAYS_FALSE", 1);
        public static final j IS_NULL = new c("IS_NULL", 2);
        public static final j NOT_NULL = new d("NOT_NULL", 3);
        private static final /* synthetic */ j[] $VALUES = a();

        /* JADX INFO: compiled from: Predicates.java */
        enum a extends j {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.base.k0
            public boolean apply(@tb.a Object o10) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        }

        /* JADX INFO: compiled from: Predicates.java */
        enum b extends j {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.base.k0
            public boolean apply(@tb.a Object o10) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        }

        /* JADX INFO: compiled from: Predicates.java */
        enum c extends j {
            c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.base.k0
            public boolean apply(@tb.a Object o10) {
                return o10 == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        }

        /* JADX INFO: compiled from: Predicates.java */
        enum d extends j {
            d(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.base.k0
            public boolean apply(@tb.a Object o10) {
                return o10 != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        }

        private j(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ j[] a() {
            return new j[]{ALWAYS_TRUE, ALWAYS_FALSE, IS_NULL, NOT_NULL};
        }

        public static j valueOf(String name) {
            return (j) Enum.valueOf(j.class, name);
        }

        public static j[] values() {
            return (j[]) $VALUES.clone();
        }

        <T> k0<T> b() {
            return this;
        }

        j(String str, int i10, a aVar) {
        }
    }

    /* JADX INFO: compiled from: Predicates.java */
    private static class k<T> implements k0<T>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f81929b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<? extends k0<? super T>> f81930a;

        @Override // com.google.common.base.k0
        public boolean apply(@g0 T t10) {
            for (int i10 = 0; i10 < this.f81930a.size(); i10++) {
                if (this.f81930a.get(i10).apply(t10)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.base.k0
        public boolean equals(@tb.a Object obj) {
            if (obj instanceof k) {
                return this.f81930a.equals(((k) obj).f81930a);
            }
            return false;
        }

        public int hashCode() {
            return this.f81930a.hashCode() + 87855567;
        }

        public String toString() {
            return l0.w("or", this.f81930a);
        }

        private k(List<? extends k0<? super T>> components) {
            this.f81930a = components;
        }
    }

    /* JADX INFO: compiled from: Predicates.java */
    @com.google.common.annotations.c
    @com.google.common.annotations.d
    private static class l implements k0<Class<?>>, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f81931b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f81932a;

        @Override // com.google.common.base.k0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean apply(Class<?> input) {
            return this.f81932a.isAssignableFrom(input);
        }

        @Override // com.google.common.base.k0
        public boolean equals(@tb.a Object obj) {
            return (obj instanceof l) && this.f81932a == ((l) obj).f81932a;
        }

        public int hashCode() {
            return this.f81932a.hashCode();
        }

        public String toString() {
            return "Predicates.subtypeOf(" + this.f81932a.getName() + ")";
        }

        private l(Class<?> clazz) {
            clazz.getClass();
            this.f81932a = clazz;
        }
    }

    private l0() {
    }

    @com.google.common.annotations.b(serializable = true)
    public static <T> k0<T> b() {
        return j.ALWAYS_FALSE.b();
    }

    @com.google.common.annotations.b(serializable = true)
    public static <T> k0<T> c() {
        return j.ALWAYS_TRUE.b();
    }

    public static <T> k0<T> d(k0<? super T> first, k0<? super T> second) {
        first.getClass();
        second.getClass();
        return new b(g(first, second));
    }

    public static <T> k0<T> e(Iterable<? extends k0<? super T>> components) {
        return new b(k(components));
    }

    @SafeVarargs
    public static <T> k0<T> f(k0<? super T>... components) {
        return new b(l(components));
    }

    private static <T> List<k0<? super T>> g(k0<? super T> first, k0<? super T> second) {
        return Arrays.asList(first, second);
    }

    public static <A, B> k0<A> h(k0<B> predicate, t<A, ? extends B> function) {
        return new c(predicate, function);
    }

    @com.google.common.annotations.c("java.util.regex.Pattern")
    public static k0<CharSequence> i(Pattern pattern) {
        return new e(new z(pattern));
    }

    @com.google.common.annotations.c
    public static k0<CharSequence> j(String pattern) {
        return new d(pattern);
    }

    static <T> List<T> k(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        for (T t10 : iterable) {
            t10.getClass();
            arrayList.add(t10);
        }
        return arrayList;
    }

    private static <T> List<T> l(T... array) {
        return k(Arrays.asList(array));
    }

    public static <T> k0<T> m(@g0 T target) {
        return target == null ? j.IS_NULL.b() : new h(target);
    }

    public static <T> k0<T> n(Collection<? extends T> target) {
        return new f(target);
    }

    @com.google.common.annotations.c
    public static <T> k0<T> o(Class<?> clazz) {
        return new g(clazz);
    }

    @com.google.common.annotations.b(serializable = true)
    public static <T> k0<T> p() {
        return j.IS_NULL.b();
    }

    public static <T> k0<T> q(k0<T> predicate) {
        return new i(predicate);
    }

    @com.google.common.annotations.b(serializable = true)
    public static <T> k0<T> r() {
        return j.NOT_NULL.b();
    }

    public static <T> k0<T> s(k0<? super T> first, k0<? super T> second) {
        first.getClass();
        second.getClass();
        return new k(g(first, second));
    }

    public static <T> k0<T> t(Iterable<? extends k0<? super T>> components) {
        return new k(k(components));
    }

    @SafeVarargs
    public static <T> k0<T> u(k0<? super T>... components) {
        return new k(l(components));
    }

    @com.google.common.annotations.c
    @com.google.common.annotations.d
    public static k0<Class<?>> v(Class<?> clazz) {
        return new l(clazz);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String w(String methodName, Iterable<?> components) {
        StringBuilder sb2 = new StringBuilder("Predicates.");
        sb2.append(methodName);
        sb2.append('(');
        boolean z10 = true;
        for (Object obj : components) {
            if (!z10) {
                sb2.append(StringUtil.COMMA);
            }
            sb2.append(obj);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }
}