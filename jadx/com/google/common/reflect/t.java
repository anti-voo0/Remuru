package com.google.common.reflect;

import com.google.common.base.a0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import com.google.common.base.l0;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import com.google.common.collect.mb;
import com.google.common.collect.n7;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessControlException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Types.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.reflect.d
final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a0 f84746a = a0.p(", ").s("null");

    /* JADX INFO: compiled from: Types.java */
    class a extends s {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicReference f84747b;

        a(final AtomicReference val$result) {
            this.f84747b = val$result;
        }

        @Override // com.google.common.reflect.s
        void b(Class<?> t10) {
            this.f84747b.set(t10.getComponentType());
        }

        @Override // com.google.common.reflect.s
        void c(GenericArrayType t10) {
            this.f84747b.set(t10.getGenericComponentType());
        }

        @Override // com.google.common.reflect.s
        void e(TypeVariable<?> t10) {
            this.f84747b.set(t.p(t10.getBounds()));
        }

        @Override // com.google.common.reflect.s
        void f(WildcardType t10) {
            this.f84747b.set(t.p(t10.getUpperBounds()));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Types.java */
    private static abstract class b {
        public static final b OWNED_BY_ENCLOSING_CLASS = new a("OWNED_BY_ENCLOSING_CLASS", 0);
        public static final b LOCAL_CLASS_HAS_NO_OWNER = new c("LOCAL_CLASS_HAS_NO_OWNER", 1);
        private static final /* synthetic */ b[] $VALUES = a();
        static final b JVM_BEHAVIOR = b();

        /* JADX INFO: compiled from: Types.java */
        enum a extends b {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.reflect.t.b
            @tb.a
            Class<?> c(Class<?> rawType) {
                return rawType.getEnclosingClass();
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.t$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Types.java */
        class C0900b<T> {
            C0900b() {
            }
        }

        /* JADX INFO: compiled from: Types.java */
        enum c extends b {
            c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.reflect.t.b
            @tb.a
            Class<?> c(Class<?> rawType) {
                if (rawType.isLocalClass()) {
                    return null;
                }
                return rawType.getEnclosingClass();
            }
        }

        /* JADX INFO: compiled from: Types.java */
        class d extends C0900b<String> {
            d() {
            }
        }

        private b(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ b[] a() {
            return new b[]{OWNED_BY_ENCLOSING_CLASS, LOCAL_CLASS_HAS_NO_OWNER};
        }

        private static b b() {
            new d();
            ParameterizedType parameterizedType = (ParameterizedType) d.class.getGenericSuperclass();
            Objects.requireNonNull(parameterizedType);
            for (b bVar : values()) {
                if (bVar.c(C0900b.class) == parameterizedType.getOwnerType()) {
                    return bVar;
                }
            }
            throw new AssertionError();
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        @tb.a
        abstract Class<?> c(Class<?> rawType);

        b(String str, int i10, a aVar) {
        }
    }

    /* JADX INFO: compiled from: Types.java */
    private static final class c implements GenericArrayType, Serializable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f84748b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Type f84749a;

        c(Type componentType) {
            this.f84749a = d.CURRENT.f(componentType);
        }

        public boolean equals(@tb.a Object obj) {
            if (obj instanceof GenericArrayType) {
                return d0.a(this.f84749a, ((GenericArrayType) obj).getGenericComponentType());
            }
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f84749a;
        }

        public int hashCode() {
            return this.f84749a.hashCode();
        }

        public String toString() {
            return android.support.v4.media.c.a(new StringBuilder(), t.s(this.f84749a), "[]");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Types.java */
    static abstract class d {
        private static final /* synthetic */ d[] $VALUES;
        static final d CURRENT;
        public static final d JAVA6;
        public static final d JAVA7;
        public static final d JAVA8;
        public static final d JAVA9;

        /* JADX INFO: compiled from: Types.java */
        enum a extends d {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.reflect.t.d
            Type c(Type componentType) {
                return new c(componentType);
            }

            @Override // com.google.common.reflect.t.d
            Type f(Type type) {
                type.getClass();
                if (!(type instanceof Class)) {
                    return type;
                }
                Class cls = (Class) type;
                return cls.isArray() ? new c(cls.getComponentType()) : type;
            }

            GenericArrayType g(Type componentType) {
                return new c(componentType);
            }
        }

        /* JADX INFO: compiled from: Types.java */
        enum b extends d {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.reflect.t.d
            Type c(Type componentType) {
                return componentType instanceof Class ? t.h((Class) componentType) : new c(componentType);
            }

            @Override // com.google.common.reflect.t.d
            Type f(Type type) {
                type.getClass();
                return type;
            }
        }

        /* JADX INFO: compiled from: Types.java */
        enum c extends d {
            c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.reflect.t.d
            Type c(Type componentType) {
                return d.JAVA7.c(componentType);
            }

            @Override // com.google.common.reflect.t.d
            String d(Type type) {
                try {
                    return (String) Type.class.getMethod("getTypeName", null).invoke(type, null);
                } catch (IllegalAccessException e10) {
                    e = e10;
                    throw new RuntimeException(e);
                } catch (NoSuchMethodException unused) {
                    throw new AssertionError("Type.getTypeName should be available in Java 8");
                } catch (InvocationTargetException e11) {
                    e = e11;
                    throw new RuntimeException(e);
                }
            }

            @Override // com.google.common.reflect.t.d
            Type f(Type type) {
                return d.JAVA7.f(type);
            }
        }

        /* JADX INFO: renamed from: com.google.common.reflect.t$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Types.java */
        enum C0901d extends d {
            C0901d(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.reflect.t.d
            Type c(Type componentType) {
                return d.JAVA8.c(componentType);
            }

            @Override // com.google.common.reflect.t.d
            String d(Type type) {
                return d.JAVA8.d(type);
            }

            @Override // com.google.common.reflect.t.d
            Type f(Type type) {
                return d.JAVA8.f(type);
            }
        }

        /* JADX INFO: compiled from: Types.java */
        class e extends m<Map.Entry<String, int[][]>> {
            e() {
            }
        }

        /* JADX INFO: compiled from: Types.java */
        class f extends m<int[]> {
            f() {
            }
        }

        static {
            a aVar = new a("JAVA6", 0);
            JAVA6 = aVar;
            b bVar = new b("JAVA7", 1);
            JAVA7 = bVar;
            c cVar = new c("JAVA8", 2);
            JAVA8 = cVar;
            C0901d c0901d = new C0901d("JAVA9", 3);
            JAVA9 = c0901d;
            $VALUES = a();
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
                if (new e().a().toString().contains("java.util.Map.java.util.Map")) {
                    CURRENT = cVar;
                    return;
                } else {
                    CURRENT = c0901d;
                    return;
                }
            }
            if (new f().a() instanceof Class) {
                CURRENT = bVar;
            } else {
                CURRENT = aVar;
            }
        }

        private d(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ d[] a() {
            return new d[]{JAVA6, JAVA7, JAVA8, JAVA9};
        }

        public static d valueOf(String name) {
            return (d) Enum.valueOf(d.class, name);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        boolean b() {
            return !(this instanceof C0901d);
        }

        abstract Type c(Type componentType);

        String d(Type type) {
            return t.s(type);
        }

        final k6<Type> e(Type[] types) {
            k6.a aVarS = k6.s();
            for (Type type : types) {
                aVarS.j(f(type));
            }
            return aVarS.l();
        }

        abstract Type f(Type type);

        d(String str, int i10, a aVar) {
        }
    }

    /* JADX INFO: compiled from: Types.java */
    static final class e<X> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final boolean f84750a = !e.class.getTypeParameters()[0].equals(t.k(e.class, "X", new Type[0]));

        e() {
        }
    }

    /* JADX INFO: compiled from: Types.java */
    private static final class f implements ParameterizedType, Serializable {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f84751d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        private final Type f84752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k6<Type> f84753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Class<?> f84754c;

        f(@tb.a Type ownerType, Class<?> rawType, Type[] typeArguments) {
            rawType.getClass();
            j0.d(typeArguments.length == rawType.getTypeParameters().length);
            t.f(typeArguments, "type parameter");
            this.f84752a = ownerType;
            this.f84754c = rawType;
            this.f84753b = d.CURRENT.e(typeArguments);
        }

        public boolean equals(@tb.a Object other) {
            if (!(other instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) other;
            return this.f84754c.equals(parameterizedType.getRawType()) && d0.a(this.f84752a, parameterizedType.getOwnerType()) && Arrays.equals(t.r(this.f84753b), parameterizedType.getActualTypeArguments());
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return t.r(this.f84753b);
        }

        @Override // java.lang.reflect.ParameterizedType
        @tb.a
        public Type getOwnerType() {
            return this.f84752a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f84754c;
        }

        public int hashCode() {
            Type type = this.f84752a;
            return ((type == null ? 0 : type.hashCode()) ^ this.f84753b.hashCode()) ^ this.f84754c.hashCode();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            if (this.f84752a != null) {
                d dVar = d.CURRENT;
                if (dVar.b()) {
                    sb2.append(dVar.d(this.f84752a));
                    sb2.append(org.apache.commons.io.j.f116242a);
                }
            }
            sb2.append(this.f84754c.getName());
            sb2.append(Typography.f108790e);
            a0 a0Var = t.f84746a;
            k6<Type> k6Var = this.f84753b;
            final d dVar2 = d.CURRENT;
            Objects.requireNonNull(dVar2);
            Iterable iterableT = n7.T(k6Var, new com.google.common.base.t() { // from class: com.google.common.reflect.u
                @Override // com.google.common.base.t
                public final Object apply(Object obj) {
                    return dVar2.d((Type) obj);
                }
            });
            a0Var.getClass();
            sb2.append(a0Var.m(iterableT.iterator()));
            sb2.append(Typography.f108791f);
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Types.java */
    private static final class g<D extends GenericDeclaration> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final D f84755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f84756b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final k6<Type> f84757c;

        g(D genericDeclaration, String name, Type[] bounds) {
            t.f(bounds, "bound for type variable");
            genericDeclaration.getClass();
            this.f84755a = genericDeclaration;
            name.getClass();
            this.f84756b = name;
            this.f84757c = k6.E(bounds);
        }

        public Type[] a() {
            return t.r(this.f84757c);
        }

        public D b() {
            return this.f84755a;
        }

        public String c() {
            return this.f84756b;
        }

        public String d() {
            return this.f84756b;
        }

        public boolean equals(@tb.a Object obj) {
            if (!e.f84750a) {
                if (obj instanceof TypeVariable) {
                    TypeVariable typeVariable = (TypeVariable) obj;
                    if (this.f84756b.equals(typeVariable.getName()) && this.f84755a.equals(typeVariable.getGenericDeclaration())) {
                        return true;
                    }
                }
                return false;
            }
            if (obj != null && Proxy.isProxyClass(obj.getClass()) && (Proxy.getInvocationHandler(obj) instanceof h)) {
                g gVar = ((h) Proxy.getInvocationHandler(obj)).f84759a;
                if (this.f84756b.equals(gVar.f84756b) && this.f84755a.equals(gVar.f84755a) && this.f84757c.equals(gVar.f84757c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.f84755a.hashCode() ^ this.f84756b.hashCode();
        }

        public String toString() {
            return this.f84756b;
        }
    }

    /* JADX INFO: compiled from: Types.java */
    private static final class h implements InvocationHandler {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final m6<String, Method> f84758b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g<?> f84759a;

        static {
            m6.b bVar = new m6.b();
            for (Method method : g.class.getMethods()) {
                if (method.getDeclaringClass().equals(g.class)) {
                    try {
                        method.setAccessible(true);
                    } catch (AccessControlException unused) {
                    }
                    bVar.i(method.getName(), method);
                }
            }
            f84758b = bVar.c();
        }

        h(g<?> typeVariableImpl) {
            this.f84759a = typeVariableImpl;
        }

        @Override // java.lang.reflect.InvocationHandler
        @tb.a
        public Object invoke(Object proxy, Method method, @tb.a Object[] args) throws Throwable {
            String name = method.getName();
            Method method2 = (Method) f84758b.get(name);
            if (method2 == null) {
                throw new UnsupportedOperationException(name);
            }
            try {
                return method2.invoke(this.f84759a, args);
            } catch (InvocationTargetException e10) {
                throw e10.getCause();
            }
        }
    }

    /* JADX INFO: compiled from: Types.java */
    static final class i implements WildcardType, Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f84760c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k6<Type> f84761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k6<Type> f84762b;

        i(Type[] lowerBounds, Type[] upperBounds) {
            t.f(lowerBounds, "lower bound for wildcard");
            t.f(upperBounds, "upper bound for wildcard");
            d dVar = d.CURRENT;
            this.f84761a = dVar.e(lowerBounds);
            this.f84762b = dVar.e(upperBounds);
        }

        public boolean equals(@tb.a Object obj) {
            if (obj instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) obj;
                if (this.f84761a.equals(Arrays.asList(wildcardType.getLowerBounds())) && this.f84762b.equals(Arrays.asList(wildcardType.getUpperBounds()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            return t.r(this.f84761a);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return t.r(this.f84762b);
        }

        public int hashCode() {
            return this.f84761a.hashCode() ^ this.f84762b.hashCode();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("?");
            mb it = this.f84761a.iterator();
            while (it.hasNext()) {
                Type type = (Type) it.next();
                sb2.append(" super ");
                sb2.append(d.CURRENT.d(type));
            }
            for (Type type2 : t.g(this.f84762b)) {
                sb2.append(" extends ");
                sb2.append(d.CURRENT.d(type2));
            }
            return sb2.toString();
        }
    }

    private t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(Type[] types, String usedAs) {
        for (Type type : types) {
            if (type instanceof Class) {
                j0.y(!r2.isPrimitive(), "Primitive type '%s' used as %s", (Class) type, usedAs);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Iterable<Type> g(Iterable<Type> bounds) {
        return n7.o(bounds, l0.q(l0.m(Object.class)));
    }

    static Class<?> h(Class<?> componentType) {
        return Array.newInstance(componentType, 0).getClass();
    }

    @tb.a
    static Type i(Type type) {
        type.getClass();
        AtomicReference atomicReference = new AtomicReference();
        new a(atomicReference).a(type);
        return (Type) atomicReference.get();
    }

    static Type j(Type componentType) {
        if (!(componentType instanceof WildcardType)) {
            return d.CURRENT.c(componentType);
        }
        WildcardType wildcardType = (WildcardType) componentType;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        j0.e(lowerBounds.length <= 1, "Wildcard cannot have more than one lower bounds.");
        if (lowerBounds.length == 1) {
            return q(j(lowerBounds[0]));
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        j0.e(upperBounds.length == 1, "Wildcard should have only one upper bound.");
        return o(j(upperBounds[0]));
    }

    static <D extends GenericDeclaration> TypeVariable<D> k(D declaration, String name, Type... bounds) {
        if (bounds.length == 0) {
            bounds = new Type[]{Object.class};
        }
        return n(declaration, name, bounds);
    }

    static ParameterizedType l(Class<?> rawType, Type... arguments) {
        return new f(b.JVM_BEHAVIOR.c(rawType), rawType, arguments);
    }

    static ParameterizedType m(@tb.a Type ownerType, Class<?> rawType, Type... arguments) {
        if (ownerType == null) {
            return l(rawType, arguments);
        }
        arguments.getClass();
        j0.u(rawType.getEnclosingClass() != null, "Owner type for unenclosed %s", rawType);
        return new f(ownerType, rawType, arguments);
    }

    private static <D extends GenericDeclaration> TypeVariable<D> n(D genericDeclaration, String name, Type[] bounds) {
        return (TypeVariable) l.d(TypeVariable.class, new h(new g(genericDeclaration, name, bounds)));
    }

    @com.google.common.annotations.e
    static WildcardType o(Type upperBound) {
        return new i(new Type[0], new Type[]{upperBound});
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tb.a
    public static Type p(Type[] bounds) {
        for (Type type : bounds) {
            Type typeI = i(type);
            if (typeI != null) {
                if (typeI instanceof Class) {
                    Class cls = (Class) typeI;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return o(typeI);
            }
        }
        return null;
    }

    @com.google.common.annotations.e
    static WildcardType q(Type lowerBound) {
        return new i(new Type[]{lowerBound}, new Type[]{Object.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Type[] r(Collection<Type> types) {
        return (Type[]) types.toArray(new Type[0]);
    }

    static String s(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}