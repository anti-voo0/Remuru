package com.google.common.reflect;

import com.google.common.base.a0;
import com.google.common.base.j0;
import com.google.common.base.k0;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import com.google.common.collect.mb;
import com.google.common.collect.n5;
import com.google.common.collect.r4;
import com.google.common.collect.y6;
import com.google.common.collect.z8;
import com.google.common.reflect.g;
import com.google.common.reflect.o;
import com.google.common.reflect.t;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: TypeToken.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.reflect.d
public abstract class q<T> extends m<T> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f84717d = 3637540370352322684L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Type f84718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient o f84719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z5.b
    @tb.a
    private transient o f84720c;

    /* JADX INFO: compiled from: TypeToken.java */
    class a extends g.b<T> {
        a(Method method) {
            super(method);
        }

        @Override // com.google.common.reflect.g.b, com.google.common.reflect.g
        Type[] d() {
            o oVarR = q.this.r();
            Type[] genericExceptionTypes = this.f84694d.getGenericExceptionTypes();
            oVarR.l(genericExceptionTypes);
            return genericExceptionTypes;
        }

        @Override // com.google.common.reflect.g.b, com.google.common.reflect.g
        Type[] e() {
            o oVarU = q.this.u();
            Type[] genericParameterTypes = this.f84694d.getGenericParameterTypes();
            oVarU.l(genericParameterTypes);
            return genericParameterTypes;
        }

        @Override // com.google.common.reflect.g.b, com.google.common.reflect.g
        Type f() {
            return q.this.r().j(this.f84694d.getGenericReturnType());
        }

        @Override // com.google.common.reflect.g
        public q<T> g() {
            return q.this;
        }

        @Override // com.google.common.reflect.g
        public String toString() {
            return g() + "." + super.toString();
        }
    }

    /* JADX INFO: compiled from: TypeToken.java */
    class b extends g.a<T> {
        b(Constructor constructor) {
            super(constructor);
        }

        @Override // com.google.common.reflect.g.a, com.google.common.reflect.g
        Type[] d() {
            o oVarR = q.this.r();
            Type[] genericExceptionTypes = this.f84693d.getGenericExceptionTypes();
            oVarR.l(genericExceptionTypes);
            return genericExceptionTypes;
        }

        @Override // com.google.common.reflect.g.a, com.google.common.reflect.g
        Type[] e() {
            o oVarU = q.this.u();
            Type[] typeArrE = super.e();
            oVarU.l(typeArrE);
            return typeArrE;
        }

        @Override // com.google.common.reflect.g.a, com.google.common.reflect.g
        Type f() {
            return q.this.r().j(super.f());
        }

        @Override // com.google.common.reflect.g
        public q<T> g() {
            return q.this;
        }

        @Override // com.google.common.reflect.g
        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(g());
            sb2.append("(");
            return android.support.v4.media.c.a(sb2, a0.p(", ").n(e()), ")");
        }
    }

    /* JADX INFO: compiled from: TypeToken.java */
    class c extends s {
        c() {
        }

        @Override // com.google.common.reflect.s
        void c(GenericArrayType type) {
            a(type.getGenericComponentType());
        }

        @Override // com.google.common.reflect.s
        void d(ParameterizedType type) {
            a(type.getActualTypeArguments());
            a(type.getOwnerType());
        }

        @Override // com.google.common.reflect.s
        void e(TypeVariable<?> type) {
            throw new IllegalArgumentException(q.this.f84718a + "contains a type variable and is not safe for the operation");
        }

        @Override // com.google.common.reflect.s
        void f(WildcardType type) {
            a(type.getLowerBounds());
            a(type.getUpperBounds());
        }
    }

    /* JADX INFO: compiled from: TypeToken.java */
    class d extends s {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y6.a f84724b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q f84725c;

        d(final q this$0, final y6.a val$builder) {
            this.f84724b = val$builder;
            this.f84725c = this$0;
        }

        @Override // com.google.common.reflect.s
        void b(Class<?> t10) {
            this.f84724b.a(t10);
        }

        @Override // com.google.common.reflect.s
        void c(GenericArrayType t10) {
            this.f84724b.a(t.h(q.T(t10.getGenericComponentType()).w()));
        }

        @Override // com.google.common.reflect.s
        void d(ParameterizedType t10) {
            this.f84724b.a((Class) t10.getRawType());
        }

        @Override // com.google.common.reflect.s
        void e(TypeVariable<?> t10) {
            a(t10.getBounds());
        }

        @Override // com.google.common.reflect.s
        void f(WildcardType t10) {
            a(t10.getUpperBounds());
        }
    }

    /* JADX INFO: compiled from: TypeToken.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type[] f84726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f84727b;

        e(Type[] bounds, boolean target) {
            this.f84726a = bounds;
            this.f84727b = target;
        }

        boolean a(Type supertype) {
            for (Type type : this.f84726a) {
                boolean zJ = q.T(type).J(supertype);
                boolean z10 = this.f84727b;
                if (zJ == z10) {
                    return z10;
                }
            }
            return !this.f84727b;
        }

        boolean b(Type subtype) {
            q<?> qVarT = q.T(subtype);
            for (Type type : this.f84726a) {
                boolean zJ = qVarT.J(type);
                boolean z10 = this.f84727b;
                if (zJ == z10) {
                    return z10;
                }
            }
            return !this.f84727b;
        }
    }

    /* JADX INFO: compiled from: TypeToken.java */
    private final class f extends q<T>.k {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f84728f = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @tb.a
        private transient y6<q<? super T>> f84729d;

        private f() {
            super();
        }

        private Object h5() {
            q qVar = q.this;
            qVar.getClass();
            return new k().e5();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.reflect.q.k, com.google.common.collect.n5, com.google.common.collect.u4
        /* JADX INFO: renamed from: b5 */
        public Set<q<? super T>> P4() {
            y6<q<? super T>> y6Var = this.f84729d;
            if (y6Var != null) {
                return y6Var;
            }
            i<q<?>> iVar = i.f84736a;
            iVar.getClass();
            y6<q<? super T>> y6VarC0 = r4.E(new i.c(iVar).d(q.this)).t(j.IGNORE_TYPE_VARIABLE_OR_WILDCARD).c0();
            this.f84729d = y6VarC0;
            return y6VarC0;
        }

        @Override // com.google.common.reflect.q.k
        public q<T>.k e5() {
            return this;
        }

        @Override // com.google.common.reflect.q.k
        public q<T>.k f5() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        @Override // com.google.common.reflect.q.k
        public Set<Class<? super T>> g5() {
            i<Class<?>> iVar = i.f84737b;
            iVar.getClass();
            return y6.B(new i.c(iVar).c(q.this.x()));
        }

        /* synthetic */ f(q qVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: TypeToken.java */
    private final class g extends q<T>.k {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f84731g = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final transient q<T>.k f84732d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.a
        private transient y6<q<? super T>> f84733e;

        g(q<T>.k allTypes) {
            super();
            this.f84732d = allTypes;
        }

        private Object h5() {
            q qVar = q.this;
            qVar.getClass();
            return new k().f5();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.reflect.q.k, com.google.common.collect.n5, com.google.common.collect.u4
        /* JADX INFO: renamed from: b5 */
        public Set<q<? super T>> P4() {
            y6<q<? super T>> y6Var = this.f84733e;
            if (y6Var != null) {
                return y6Var;
            }
            y6<q<? super T>> y6VarC0 = r4.E(this.f84732d).t(j.INTERFACE_ONLY).c0();
            this.f84733e = y6VarC0;
            return y6VarC0;
        }

        @Override // com.google.common.reflect.q.k
        public q<T>.k e5() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override // com.google.common.reflect.q.k
        public q<T>.k f5() {
            return this;
        }

        @Override // com.google.common.reflect.q.k
        public Set<Class<? super T>> g5() {
            return r4.E(i.f84737b.c(q.this.x())).t(new r()).c0();
        }
    }

    /* JADX INFO: compiled from: TypeToken.java */
    private static final class h<T> extends q<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f84735e = 0;

        h(Type type) {
            super(type, null);
        }
    }

    /* JADX INFO: compiled from: TypeToken.java */
    private static abstract class i<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i<q<?>> f84736a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final i<Class<?>> f84737b = new b();

        /* JADX INFO: compiled from: TypeToken.java */
        class a extends i<q<?>> {
            a() {
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.q.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public Iterable<? extends q<?>> e(q<?> type) {
                return type.s();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.q.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Class<?> f(q<?> type) {
                return type.w();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.q.i
            @tb.a
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public q<?> g(q<?> type) {
                return type.t();
            }
        }

        /* JADX INFO: compiled from: TypeToken.java */
        class b extends i<Class<?>> {
            b() {
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.q.i
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public Iterable<? extends Class<?>> e(Class<?> type) {
                return Arrays.asList(type.getInterfaces());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.q.i
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Class<?> f(Class<?> type) {
                return type;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.google.common.reflect.q.i
            @tb.a
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public Class<?> g(Class<?> type) {
                return type.getSuperclass();
            }
        }

        /* JADX INFO: compiled from: TypeToken.java */
        class c extends e<K> {
            c(i delegate) {
                super(delegate);
            }

            @Override // com.google.common.reflect.q.i
            k6<K> c(Iterable<? extends K> types) {
                k6.a aVarS = k6.s();
                for (K k10 : types) {
                    if (!f(k10).isInterface()) {
                        aVarS.j(k10);
                    }
                }
                return super.c(aVarS.l());
            }

            @Override // com.google.common.reflect.q.i.e, com.google.common.reflect.q.i
            Iterable<? extends K> e(K type) {
                return y6.J();
            }
        }

        /* JADX INFO: compiled from: TypeToken.java */
        class d extends z8<K> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Comparator f84739c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f84740d;

            d(final Comparator val$valueComparator, final Map val$map) {
                this.f84739c = val$valueComparator;
                this.f84740d = val$map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.z8, java.util.Comparator
            public int compare(K left, K right) {
                Comparator comparator = this.f84739c;
                Object obj = this.f84740d.get(left);
                Objects.requireNonNull(obj);
                Object obj2 = this.f84740d.get(right);
                Objects.requireNonNull(obj2);
                return comparator.compare(obj, obj2);
            }
        }

        /* JADX INFO: compiled from: TypeToken.java */
        private static class e<K> extends i<K> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final i<K> f84741c;

            e(i<K> delegate) {
                this.f84741c = delegate;
            }

            @Override // com.google.common.reflect.q.i
            Iterable<? extends K> e(K type) {
                return this.f84741c.e(type);
            }

            @Override // com.google.common.reflect.q.i
            Class<?> f(K type) {
                return this.f84741c.f(type);
            }

            @Override // com.google.common.reflect.q.i
            @tb.a
            K g(K type) {
                return this.f84741c.g(type);
            }
        }

        private i() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @y5.a
        private int b(K k10, Map<? super K, Integer> map) {
            Integer num = map.get(k10);
            if (num != null) {
                return num.intValue();
            }
            boolean zIsInterface = f(k10).isInterface();
            Iterator<? extends K> it = e(k10).iterator();
            int iMax = zIsInterface;
            while (it.hasNext()) {
                iMax = Math.max(iMax, b(it.next(), map));
            }
            K kG = g(k10);
            int iMax2 = iMax;
            if (kG != null) {
                iMax2 = Math.max(iMax, b(kG, map));
            }
            int i10 = iMax2 + 1;
            map.put(k10, Integer.valueOf(i10));
            return i10;
        }

        private static <K, V> k6<K> h(Map<K, V> map, Comparator<? super V> valueComparator) {
            return k6.i0(new d(valueComparator, map), map.keySet());
        }

        final i<K> a() {
            return new c(this);
        }

        k6<K> c(Iterable<? extends K> types) {
            HashMap map = new HashMap();
            Iterator<? extends K> it = types.iterator();
            while (it.hasNext()) {
                b(it.next(), map);
            }
            return h(map, z8.c0().l0());
        }

        final k6<K> d(K type) {
            return c(k6.J(type));
        }

        abstract Iterable<? extends K> e(K type);

        abstract Class<?> f(K type);

        @tb.a
        abstract K g(K type);

        i(a aVar) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: TypeToken.java */
    private static abstract class j implements k0<q<?>> {
        public static final j IGNORE_TYPE_VARIABLE_OR_WILDCARD = new a("IGNORE_TYPE_VARIABLE_OR_WILDCARD", 0);
        public static final j INTERFACE_ONLY = new b("INTERFACE_ONLY", 1);
        private static final /* synthetic */ j[] $VALUES = a();

        /* JADX INFO: compiled from: TypeToken.java */
        enum a extends j {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.base.k0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public boolean apply(q<?> type) {
                return ((((q) type).f84718a instanceof TypeVariable) || (((q) type).f84718a instanceof WildcardType)) ? false : true;
            }
        }

        /* JADX INFO: compiled from: TypeToken.java */
        enum b extends j {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.base.k0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public boolean apply(q<?> type) {
                return type.w().isInterface();
            }
        }

        private j(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ j[] a() {
            return new j[]{IGNORE_TYPE_VARIABLE_OR_WILDCARD, INTERFACE_ONLY};
        }

        public static j valueOf(String name) {
            return (j) Enum.valueOf(j.class, name);
        }

        public static j[] values() {
            return (j[]) $VALUES.clone();
        }

        j(String str, int i10, a aVar) {
        }
    }

    /* JADX INFO: compiled from: TypeToken.java */
    public class k extends n5<q<? super T>> implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f84742c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        private transient y6<q<? super T>> f84743a;

        k() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.collect.n5, com.google.common.collect.u4
        /* JADX INFO: renamed from: b5 */
        public Set<q<? super T>> P4() {
            y6<q<? super T>> y6Var = this.f84743a;
            if (y6Var != null) {
                return y6Var;
            }
            y6<q<? super T>> y6VarC0 = r4.E(i.f84736a.d(q.this)).t(j.IGNORE_TYPE_VARIABLE_OR_WILDCARD).c0();
            this.f84743a = y6VarC0;
            return y6VarC0;
        }

        public q<T>.k e5() {
            return new f(q.this, null);
        }

        public q<T>.k f5() {
            return new g(this);
        }

        public Set<Class<? super T>> g5() {
            return y6.B(i.f84737b.c(q.this.x()));
        }
    }

    protected q() {
        Type typeA = a();
        this.f84718a = typeA;
        j0.x0(!(typeA instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", typeA);
    }

    private q<? super T> B(Class<? super T> cls, Type[] typeArr) {
        for (Type type : typeArr) {
            q<?> qVarT = T(type);
            if (qVarT.J(cls)) {
                return (q<? super T>) qVarT.A(cls);
            }
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    private boolean E(Type formalType, TypeVariable<?> declaration) {
        if (this.f84718a.equals(formalType)) {
            return true;
        }
        if (!(formalType instanceof WildcardType)) {
            return l(this.f84718a).equals(l(formalType));
        }
        t.i iVar = (t.i) j(declaration, (WildcardType) formalType);
        return n(iVar.getUpperBounds()).b(this.f84718a) && n(iVar.getLowerBounds()).a(this.f84718a);
    }

    private boolean G(Type supertype) {
        Iterator it = new k().iterator();
        while (it.hasNext()) {
            Type typeV = ((q) it.next()).v();
            if (typeV != null && new h(typeV).J(supertype)) {
                return true;
            }
        }
        return false;
    }

    private boolean K(GenericArrayType supertype) {
        Type type = this.f84718a;
        if (!(type instanceof Class)) {
            if (type instanceof GenericArrayType) {
                return T(((GenericArrayType) type).getGenericComponentType()).J(supertype.getGenericComponentType());
            }
            return false;
        }
        Class cls = (Class) type;
        if (cls.isArray()) {
            return S(cls.getComponentType()).J(supertype.getGenericComponentType());
        }
        return false;
    }

    private boolean L(ParameterizedType supertype) {
        Class<? super Object> clsW = T(supertype).w();
        if (!Y(clsW)) {
            return false;
        }
        TypeVariable<Class<? super Object>>[] typeParameters = clsW.getTypeParameters();
        Type[] actualTypeArguments = supertype.getActualTypeArguments();
        for (int i10 = 0; i10 < typeParameters.length; i10++) {
            if (!T(r().j(typeParameters[i10])).E(actualTypeArguments[i10], typeParameters[i10])) {
                return false;
            }
        }
        return Modifier.isStatic(((Class) supertype.getRawType()).getModifiers()) || supertype.getOwnerType() == null || G(supertype.getOwnerType());
    }

    private boolean O(GenericArrayType subtype) {
        Type type = this.f84718a;
        if (type instanceof Class) {
            Class cls = (Class) type;
            return !cls.isArray() ? cls.isAssignableFrom(Object[].class) : T(subtype.getGenericComponentType()).J(cls.getComponentType());
        }
        if (type instanceof GenericArrayType) {
            return T(subtype.getGenericComponentType()).J(((GenericArrayType) this.f84718a).getGenericComponentType());
        }
        return false;
    }

    private boolean P() {
        return com.google.common.primitives.q.c().contains(this.f84718a);
    }

    private static Type R(Type componentType) {
        return t.d.JAVA7.c(componentType);
    }

    public static <T> q<T> S(Class<T> type) {
        return new h(type, null);
    }

    public static q<?> T(Type type) {
        return new h(type, null);
    }

    private q<?> V(Type type) {
        q<?> qVarT = T(r().j(type));
        qVarT.f84720c = this.f84720c;
        qVarT.f84719b = this.f84719b;
        return qVarT;
    }

    private Type X(Class<?> subclass) {
        if ((this.f84718a instanceof Class) && (subclass.getTypeParameters().length == 0 || w().getTypeParameters().length != 0)) {
            return subclass;
        }
        q qVarZ = Z(subclass);
        return new o().n(qVarZ.A(w()).f84718a, this.f84718a).j(qVarZ.f84718a);
    }

    private boolean Y(Class<?> superclass) {
        mb it = x().iterator();
        while (it.hasNext()) {
            if (superclass.isAssignableFrom((Class) it.next())) {
                return true;
            }
        }
        return false;
    }

    @com.google.common.annotations.e
    static <T> q<? extends T> Z(Class<T> cls) {
        if (cls.isArray()) {
            return (q<? extends T>) T(t.j(Z(cls.getComponentType()).f84718a));
        }
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        a aVar = null;
        Type type = (!cls.isMemberClass() || Modifier.isStatic(cls.getModifiers())) ? null : Z(cls.getEnclosingClass()).f84718a;
        return (typeParameters.length > 0 || !(type == null || type == cls.getEnclosingClass())) ? new h(t.m(type, cls, typeParameters), aVar) : new h(cls, aVar);
    }

    private static e f(Type[] bounds) {
        return new e(bounds, true);
    }

    @tb.a
    private q<? super T> g(Type type) {
        q<? super T> qVar = (q<? super T>) T(type);
        if (qVar.w().isInterface()) {
            return null;
        }
        return qVar;
    }

    private k6<q<? super T>> h(Type[] bounds) {
        k6.a aVarS = k6.s();
        for (Type type : bounds) {
            q<?> qVarT = T(type);
            if (qVarT.w().isInterface()) {
                aVarS.j(qVarT);
            }
        }
        return aVarS.l();
    }

    private static Type i(TypeVariable<?> declaration, Type typeArg) {
        return typeArg instanceof WildcardType ? j(declaration, (WildcardType) typeArg) : l(typeArg);
    }

    private static WildcardType j(TypeVariable<?> declaration, WildcardType type) {
        Type[] bounds = declaration.getBounds();
        ArrayList arrayList = new ArrayList();
        for (Type type2 : type.getUpperBounds()) {
            if (!f(bounds).a(type2)) {
                arrayList.add(l(type2));
            }
        }
        return new t.i(type.getLowerBounds(), (Type[]) arrayList.toArray(new Type[0]));
    }

    private static ParameterizedType k(ParameterizedType type) {
        Class cls = (Class) type.getRawType();
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        Type[] actualTypeArguments = type.getActualTypeArguments();
        for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
            actualTypeArguments[i10] = i(typeParameters[i10], actualTypeArguments[i10]);
        }
        return t.m(type.getOwnerType(), cls, actualTypeArguments);
    }

    private static Type l(Type type) {
        return type instanceof ParameterizedType ? k((ParameterizedType) type) : type instanceof GenericArrayType ? t.j(l(((GenericArrayType) type).getGenericComponentType())) : type;
    }

    private static e n(Type[] bounds) {
        return new e(bounds, false);
    }

    private q<? extends T> o(Class<?> cls) {
        Class<?> componentType = cls.getComponentType();
        if (componentType != null) {
            q<?> qVarQ = q();
            Objects.requireNonNull(qVarQ);
            return (q<? extends T>) T(t.d.JAVA7.c(qVarQ.y(componentType).f84718a));
        }
        throw new IllegalArgumentException(cls + " does not appear to be a subtype of " + this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private q<? super T> p(Class<? super T> cls) {
        q<?> qVarQ = q();
        if (qVarQ != 0) {
            Class<?> componentType = cls.getComponentType();
            Objects.requireNonNull(componentType);
            return (q<? super T>) T(t.d.JAVA7.c(qVarQ.A(componentType).f84718a));
        }
        throw new IllegalArgumentException(cls + " isn't a super type of " + this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public o r() {
        o oVar = this.f84720c;
        if (oVar != null) {
            return oVar;
        }
        o oVarD = o.d(this.f84718a);
        this.f84720c = oVarD;
        return oVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public o u() {
        o oVar = this.f84719b;
        if (oVar != null) {
            return oVar;
        }
        o oVarF = o.f(this.f84718a);
        this.f84719b = oVarF;
        return oVarF;
    }

    @tb.a
    private Type v() {
        Type type = this.f84718a;
        if (type instanceof ParameterizedType) {
            return ((ParameterizedType) type).getOwnerType();
        }
        if (type instanceof Class) {
            return ((Class) type).getEnclosingClass();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public y6<Class<? super T>> x() {
        y6.a aVarS = y6.s();
        new d(this, aVarS).a(this.f84718a);
        return aVarS.l();
    }

    private q<? extends T> z(Class<?> cls, Type[] typeArr) {
        if (typeArr.length > 0) {
            return (q<? extends T>) T(typeArr[0]).y(cls);
        }
        throw new IllegalArgumentException(cls + " isn't a subclass of " + this);
    }

    public final q<? super T> A(Class<? super T> cls) {
        j0.y(Y(cls), "%s is not a super class of %s", cls, this);
        Type type = this.f84718a;
        return type instanceof TypeVariable ? B(cls, ((TypeVariable) type).getBounds()) : type instanceof WildcardType ? B(cls, ((WildcardType) type).getUpperBounds()) : cls.isArray() ? p(cls) : (q<? super T>) V(Z(cls).f84718a);
    }

    public final Type C() {
        return this.f84718a;
    }

    public final q<T>.k D() {
        return new k();
    }

    public final boolean F() {
        return q() != null;
    }

    public final boolean H() {
        Type type = this.f84718a;
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    public final boolean I(q<?> type) {
        return J(type.f84718a);
    }

    public final boolean J(Type supertype) {
        supertype.getClass();
        if (supertype instanceof WildcardType) {
            return f(((WildcardType) supertype).getLowerBounds()).b(this.f84718a);
        }
        Type type = this.f84718a;
        if (type instanceof WildcardType) {
            return f(((WildcardType) type).getUpperBounds()).a(supertype);
        }
        if (type instanceof TypeVariable) {
            return type.equals(supertype) || f(((TypeVariable) this.f84718a).getBounds()).a(supertype);
        }
        if (type instanceof GenericArrayType) {
            return new h(supertype).O((GenericArrayType) this.f84718a);
        }
        if (supertype instanceof Class) {
            return Y((Class) supertype);
        }
        if (supertype instanceof ParameterizedType) {
            return L((ParameterizedType) supertype);
        }
        if (supertype instanceof GenericArrayType) {
            return K((GenericArrayType) supertype);
        }
        return false;
    }

    public final boolean M(q<?> type) {
        return type.J(this.f84718a);
    }

    public final boolean N(Type type) {
        return T(type).J(this.f84718a);
    }

    public final com.google.common.reflect.g<T, Object> Q(Method method) {
        j0.y(Y(method.getDeclaringClass()), "%s not declared by %s", method, this);
        return new a(method);
    }

    @y5.a
    final q<T> U() {
        new c().a(this.f84718a);
        return this;
    }

    public final q<?> W(Type type) {
        type.getClass();
        return T(u().j(type));
    }

    public final q<T> a0() {
        return P() ? new h(com.google.common.primitives.q.e((Class) this.f84718a), null) : this;
    }

    public final <X> q<T> b0(n<X> typeParam, q<X> typeArg) {
        return new h(new o().o(m6.s(new o.d(typeParam.f84703a), typeArg.f84718a)).j(this.f84718a), null);
    }

    public final <X> q<T> c0(n<X> typeParam, Class<X> typeArg) {
        return b0(typeParam, S(typeArg));
    }

    public final q<T> d0() {
        return H() ? new h(com.google.common.primitives.q.f((Class) this.f84718a), null) : this;
    }

    protected Object e0() {
        return T(new o().j(this.f84718a));
    }

    public boolean equals(@tb.a Object o10) {
        if (o10 instanceof q) {
            return this.f84718a.equals(((q) o10).f84718a);
        }
        return false;
    }

    public int hashCode() {
        return this.f84718a.hashCode();
    }

    public final com.google.common.reflect.g<T, T> m(Constructor<?> constructor) {
        j0.y(constructor.getDeclaringClass() == w(), "%s not declared by %s", constructor, w());
        return new b(constructor);
    }

    @tb.a
    public final q<?> q() {
        Type typeI = t.i(this.f84718a);
        a aVar = null;
        if (typeI == null) {
            return null;
        }
        return new h(typeI, aVar);
    }

    final k6<q<? super T>> s() {
        Type type = this.f84718a;
        if (type instanceof TypeVariable) {
            return h(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return h(((WildcardType) type).getUpperBounds());
        }
        k6.a aVarS = k6.s();
        for (Type type2 : w().getGenericInterfaces()) {
            aVarS.j(V(type2));
        }
        return aVarS.l();
    }

    @tb.a
    final q<? super T> t() {
        Type type = this.f84718a;
        if (type instanceof TypeVariable) {
            return g(((TypeVariable) type).getBounds()[0]);
        }
        if (type instanceof WildcardType) {
            return g(((WildcardType) type).getUpperBounds()[0]);
        }
        Type genericSuperclass = w().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        return (q<? super T>) V(genericSuperclass);
    }

    public String toString() {
        return t.s(this.f84718a);
    }

    public final Class<? super T> w() {
        return (Class) x().iterator().next();
    }

    public final q<? extends T> y(Class<?> cls) {
        j0.u(!(this.f84718a instanceof TypeVariable), "Cannot get subtype of type variable <%s>", this);
        Type type = this.f84718a;
        if (type instanceof WildcardType) {
            return z(cls, ((WildcardType) type).getLowerBounds());
        }
        if (F()) {
            return o(cls);
        }
        j0.y(w().isAssignableFrom(cls), "%s isn't a subclass of %s", cls, this);
        q<? extends T> qVar = (q<? extends T>) T(X(cls));
        j0.y(qVar.J(this.f84718a), "%s does not appear to be a subtype of %s", qVar, this);
        return qVar;
    }

    protected q(Class<?> declaringClass) {
        Type typeA = a();
        if (typeA instanceof Class) {
            this.f84718a = typeA;
        } else {
            this.f84718a = o.d(declaringClass).j(typeA);
        }
    }

    private q(Type type) {
        type.getClass();
        this.f84718a = type;
    }

    /* synthetic */ q(Type type, a aVar) {
        this(type);
    }
}