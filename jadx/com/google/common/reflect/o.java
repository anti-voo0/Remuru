package com.google.common.reflect;

import com.google.common.base.a0;
import com.google.common.base.j0;
import com.google.common.collect.m6;
import com.google.common.reflect.t;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.text.Typography;

/* JADX INFO: compiled from: TypeResolver.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.reflect.d
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f84704a;

    /* JADX INFO: compiled from: TypeResolver.java */
    class a extends s {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map f84705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Type f84706c;

        a(final Map val$mappings, final Type val$to) {
            this.f84705b = val$mappings;
            this.f84706c = val$to;
        }

        @Override // com.google.common.reflect.s
        void b(Class<?> fromClass) {
            if (this.f84706c instanceof WildcardType) {
                return;
            }
            throw new IllegalArgumentException("No type mapping from " + fromClass + " to " + this.f84706c);
        }

        @Override // com.google.common.reflect.s
        void c(GenericArrayType fromArrayType) {
            Type type = this.f84706c;
            if (type instanceof WildcardType) {
                return;
            }
            Type typeI = t.i(type);
            j0.u(typeI != null, "%s is not an array type.", this.f84706c);
            o.g(this.f84705b, fromArrayType.getGenericComponentType(), typeI);
        }

        @Override // com.google.common.reflect.s
        void d(ParameterizedType fromParameterizedType) {
            Type type = this.f84706c;
            if (type instanceof WildcardType) {
                return;
            }
            ParameterizedType parameterizedType = (ParameterizedType) o.e(ParameterizedType.class, type);
            if (fromParameterizedType.getOwnerType() != null && parameterizedType.getOwnerType() != null) {
                o.g(this.f84705b, fromParameterizedType.getOwnerType(), parameterizedType.getOwnerType());
            }
            j0.y(fromParameterizedType.getRawType().equals(parameterizedType.getRawType()), "Inconsistent raw type: %s vs. %s", fromParameterizedType, this.f84706c);
            Type[] actualTypeArguments = fromParameterizedType.getActualTypeArguments();
            Type[] actualTypeArguments2 = parameterizedType.getActualTypeArguments();
            j0.y(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", fromParameterizedType, parameterizedType);
            for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
                o.g(this.f84705b, actualTypeArguments[i10], actualTypeArguments2[i10]);
            }
        }

        @Override // com.google.common.reflect.s
        void e(TypeVariable<?> typeVariable) {
            this.f84705b.put(new d(typeVariable), this.f84706c);
        }

        @Override // com.google.common.reflect.s
        void f(WildcardType fromWildcardType) {
            Type type = this.f84706c;
            if (type instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                Type[] upperBounds = fromWildcardType.getUpperBounds();
                Type[] upperBounds2 = wildcardType.getUpperBounds();
                Type[] lowerBounds = fromWildcardType.getLowerBounds();
                Type[] lowerBounds2 = wildcardType.getLowerBounds();
                j0.y(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", fromWildcardType, this.f84706c);
                for (int i10 = 0; i10 < upperBounds.length; i10++) {
                    o.g(this.f84705b, upperBounds[i10], upperBounds2[i10]);
                }
                for (int i11 = 0; i11 < lowerBounds.length; i11++) {
                    o.g(this.f84705b, lowerBounds[i11], lowerBounds2[i11]);
                }
            }
        }
    }

    /* JADX INFO: compiled from: TypeResolver.java */
    private static final class b extends s {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<d, Type> f84707b = new HashMap();

        private b() {
        }

        static m6<d, Type> g(Type contextType) {
            contextType.getClass();
            b bVar = new b();
            bVar.a(contextType);
            return m6.h(bVar.f84707b);
        }

        private void h(d var, Type arg) {
            if (this.f84707b.containsKey(var)) {
                return;
            }
            Type type = arg;
            while (type != null) {
                if (var.a(type)) {
                    while (arg != null) {
                        arg = this.f84707b.remove(d.c(arg));
                    }
                    return;
                }
                type = this.f84707b.get(d.c(type));
            }
            this.f84707b.put(var, arg);
        }

        @Override // com.google.common.reflect.s
        void b(Class<?> clazz) {
            a(clazz.getGenericSuperclass());
            a(clazz.getGenericInterfaces());
        }

        @Override // com.google.common.reflect.s
        void d(ParameterizedType parameterizedType) {
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            j0.g0(typeParameters.length == actualTypeArguments.length);
            for (int i10 = 0; i10 < typeParameters.length; i10++) {
                h(new d(typeParameters[i10]), actualTypeArguments[i10]);
            }
            a(cls);
            a(parameterizedType.getOwnerType());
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

    /* JADX INFO: compiled from: TypeResolver.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final TypeVariable<?> f84712a;

        d(TypeVariable<?> var) {
            var.getClass();
            this.f84712a = var;
        }

        private boolean b(TypeVariable<?> that) {
            return this.f84712a.getGenericDeclaration().equals(that.getGenericDeclaration()) && this.f84712a.getName().equals(that.getName());
        }

        @tb.a
        static d c(Type t10) {
            if (t10 instanceof TypeVariable) {
                return new d((TypeVariable) t10);
            }
            return null;
        }

        boolean a(Type type) {
            if (type instanceof TypeVariable) {
                return b((TypeVariable) type);
            }
            return false;
        }

        public boolean equals(@tb.a Object obj) {
            if (obj instanceof d) {
                return b(((d) obj).f84712a);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.f84712a.getGenericDeclaration(), this.f84712a.getName()});
        }

        public String toString() {
            return this.f84712a.toString();
        }
    }

    /* JADX INFO: compiled from: TypeResolver.java */
    private static class e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final e f84713b = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f84714a;

        /* JADX INFO: compiled from: TypeResolver.java */
        class a extends e {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ TypeVariable f84715c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e f84716d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(final e this$0, AtomicInteger id2, final TypeVariable val$typeParam) {
                super(id2, null);
                this.f84715c = val$typeParam;
                this.f84716d = this$0;
            }

            @Override // com.google.common.reflect.o.e
            TypeVariable<?> b(Type[] upperBounds) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(upperBounds));
                linkedHashSet.addAll(Arrays.asList(this.f84715c.getBounds()));
                if (linkedHashSet.size() > 1) {
                    linkedHashSet.remove(Object.class);
                }
                return super.b((Type[]) linkedHashSet.toArray(new Type[0]));
            }
        }

        /* synthetic */ e(AtomicInteger atomicInteger, a aVar) {
            this(atomicInteger);
        }

        @tb.a
        private Type c(@tb.a Type type) {
            if (type == null) {
                return null;
            }
            return a(type);
        }

        private e d(TypeVariable<?> typeParam) {
            return new a(this, this.f84714a, typeParam);
        }

        private e e() {
            return new e(this.f84714a);
        }

        final Type a(Type type) {
            type.getClass();
            if ((type instanceof Class) || (type instanceof TypeVariable)) {
                return type;
            }
            if (type instanceof GenericArrayType) {
                return t.j(e().a(((GenericArrayType) type).getGenericComponentType()));
            }
            if (!(type instanceof ParameterizedType)) {
                if (!(type instanceof WildcardType)) {
                    throw new AssertionError("must have been one of the known types");
                }
                WildcardType wildcardType = (WildcardType) type;
                return wildcardType.getLowerBounds().length == 0 ? b(wildcardType.getUpperBounds()) : type;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable<?>[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
                actualTypeArguments[i10] = d(typeParameters[i10]).a(actualTypeArguments[i10]);
            }
            return t.m(e().c(parameterizedType.getOwnerType()), cls, actualTypeArguments);
        }

        TypeVariable<?> b(Type[] upperBounds) {
            return t.k(e.class, "capture#" + this.f84714a.incrementAndGet() + "-of ? extends " + a0.o(Typography.f108789d).n(upperBounds), upperBounds);
        }

        private e() {
            this(new AtomicInteger());
        }

        private e(AtomicInteger id2) {
            this.f84714a = id2;
        }
    }

    /* synthetic */ o(c cVar, a aVar) {
        this(cVar);
    }

    static o d(Type contextType) {
        return new o().o(b.g(contextType));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> T e(Class<T> type, Object arg) {
        try {
            return type.cast(arg);
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException(arg + " is not a " + type.getSimpleName());
        }
    }

    static o f(Type contextType) {
        return new o().o(b.g(e.f84713b.a(contextType)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void g(Map<d, Type> mappings, Type from, Type to) {
        if (from.equals(to)) {
            return;
        }
        new a(mappings, to).a(from);
    }

    private Type h(GenericArrayType type) {
        return t.j(j(type.getGenericComponentType()));
    }

    private ParameterizedType i(ParameterizedType type) {
        Type ownerType = type.getOwnerType();
        return t.m(ownerType == null ? null : j(ownerType), (Class) j(type.getRawType()), k(type.getActualTypeArguments()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Type[] k(Type[] types) {
        Type[] typeArr = new Type[types.length];
        for (int i10 = 0; i10 < types.length; i10++) {
            typeArr[i10] = j(types[i10]);
        }
        return typeArr;
    }

    private WildcardType m(WildcardType type) {
        return new t.i(k(type.getLowerBounds()), k(type.getUpperBounds()));
    }

    public Type j(Type type) {
        type.getClass();
        return type instanceof TypeVariable ? this.f84704a.a((TypeVariable) type) : type instanceof ParameterizedType ? i((ParameterizedType) type) : type instanceof GenericArrayType ? t.j(j(((GenericArrayType) type).getGenericComponentType())) : type instanceof WildcardType ? m((WildcardType) type) : type;
    }

    Type[] l(Type[] types) {
        for (int i10 = 0; i10 < types.length; i10++) {
            types[i10] = j(types[i10]);
        }
        return types;
    }

    public o n(Type formal, Type actual) {
        HashMap map = new HashMap();
        formal.getClass();
        actual.getClass();
        g(map, formal, actual);
        return o(map);
    }

    o o(Map<d, ? extends Type> mappings) {
        return new o(this.f84704a.c(mappings));
    }

    /* JADX INFO: compiled from: TypeResolver.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m6<d, Type> f84708a;

        /* JADX INFO: compiled from: TypeResolver.java */
        class a extends c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ TypeVariable f84709b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c f84710c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ c f84711d;

            a(final c this$0, final TypeVariable val$var, final c val$unguarded) {
                this.f84709b = val$var;
                this.f84710c = val$unguarded;
                this.f84711d = this$0;
            }

            @Override // com.google.common.reflect.o.c
            public Type b(TypeVariable<?> intermediateVar, c forDependent) {
                return intermediateVar.getGenericDeclaration().equals(this.f84709b.getGenericDeclaration()) ? intermediateVar : this.f84710c.b(intermediateVar, forDependent);
            }
        }

        c() {
            this.f84708a = m6.r();
        }

        final Type a(TypeVariable<?> var) {
            return b(var, new a(this, var, this));
        }

        Type b(TypeVariable<?> var, c forDependants) {
            Type type = (Type) this.f84708a.get(new d(var));
            a aVar = null;
            if (type != null) {
                return new o(forDependants, aVar).j(type);
            }
            Type[] bounds = var.getBounds();
            if (bounds.length != 0) {
                Type[] typeArrK = new o(forDependants, aVar).k(bounds);
                if (!t.e.f84750a || !Arrays.equals(bounds, typeArrK)) {
                    return t.k(var.getGenericDeclaration(), var.getName(), typeArrK);
                }
            }
            return var;
        }

        final c c(Map<d, ? extends Type> mappings) {
            m6.b bVar = new m6.b();
            bVar.l(this.f84708a);
            for (Map.Entry<d, ? extends Type> entry : mappings.entrySet()) {
                d key = entry.getKey();
                Type value = entry.getValue();
                j0.u(!key.a(value), "Type variable %s bound to itself", key);
                bVar.i(key, value);
            }
            return new c(bVar.d());
        }

        private c(m6<d, Type> map) {
            this.f84708a = map;
        }
    }

    public o() {
        this.f84704a = new c();
    }

    private o(c typeTable) {
        this.f84704a = typeTable;
    }
}