package com.google.common.reflect;

import com.google.common.collect.k6;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;

/* JADX INFO: compiled from: Invokable.java */
/* JADX INFO: loaded from: classes4.dex */
@d
public abstract class g<T, R> implements AnnotatedElement, Member {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f84690c = l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AccessibleObject f84691a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Member f84692b;

    /* JADX INFO: compiled from: Invokable.java */
    static class a<T> extends g<T, T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Constructor<?> f84693d;

        a(Constructor<?> constructor) {
            super(constructor);
            this.f84693d = constructor;
        }

        private boolean G() {
            Class<?> declaringClass = this.f84693d.getDeclaringClass();
            if (declaringClass.getEnclosingConstructor() != null) {
                return true;
            }
            return declaringClass.getEnclosingMethod() != null ? !Modifier.isStatic(r1.getModifiers()) : (declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) ? false : true;
        }

        @Override // com.google.common.reflect.g
        public final boolean A() {
            return this.f84693d.isVarArgs();
        }

        @Override // com.google.common.reflect.g
        Type[] d() {
            return this.f84693d.getGenericExceptionTypes();
        }

        @Override // com.google.common.reflect.g
        Type[] e() {
            Type[] genericParameterTypes = this.f84693d.getGenericParameterTypes();
            if (genericParameterTypes.length <= 0 || !G()) {
                return genericParameterTypes;
            }
            Class<?>[] parameterTypes = this.f84693d.getParameterTypes();
            return (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == getDeclaringClass().getEnclosingClass()) ? (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length) : genericParameterTypes;
        }

        @Override // com.google.common.reflect.g
        Type f() {
            Class<? super T> declaringClass = getDeclaringClass();
            TypeVariable<Class<? super T>>[] typeParameters = declaringClass.getTypeParameters();
            return typeParameters.length > 0 ? t.l(declaringClass, typeParameters) : declaringClass;
        }

        @Override // com.google.common.reflect.g
        final Annotation[][] h() {
            return this.f84693d.getParameterAnnotations();
        }

        @Override // com.google.common.reflect.g
        public final TypeVariable<?>[] k() {
            TypeVariable<Class<? super T>>[] typeParameters = getDeclaringClass().getTypeParameters();
            TypeVariable<Constructor<?>>[] typeParameters2 = this.f84693d.getTypeParameters();
            TypeVariable<?>[] typeVariableArr = new TypeVariable[typeParameters.length + typeParameters2.length];
            System.arraycopy(typeParameters, 0, typeVariableArr, 0, typeParameters.length);
            System.arraycopy(typeParameters2, 0, typeVariableArr, typeParameters.length, typeParameters2.length);
            return typeVariableArr;
        }

        @Override // com.google.common.reflect.g
        final Object n(@tb.a Object receiver, Object[] args) throws IllegalAccessException, InvocationTargetException {
            try {
                return this.f84693d.newInstance(args);
            } catch (InstantiationException e10) {
                throw new RuntimeException(this.f84693d + " failed.", e10);
            }
        }

        @Override // com.google.common.reflect.g
        public final boolean s() {
            return false;
        }
    }

    /* JADX INFO: compiled from: Invokable.java */
    static class b<T> extends g<T, Object> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Method f84694d;

        b(Method method) {
            super(method);
            this.f84694d = method;
        }

        @Override // com.google.common.reflect.g
        public final boolean A() {
            return this.f84694d.isVarArgs();
        }

        @Override // com.google.common.reflect.g
        Type[] d() {
            return this.f84694d.getGenericExceptionTypes();
        }

        @Override // com.google.common.reflect.g
        Type[] e() {
            return this.f84694d.getGenericParameterTypes();
        }

        @Override // com.google.common.reflect.g
        Type f() {
            return this.f84694d.getGenericReturnType();
        }

        @Override // com.google.common.reflect.g
        final Annotation[][] h() {
            return this.f84694d.getParameterAnnotations();
        }

        @Override // com.google.common.reflect.g
        public final TypeVariable<?>[] k() {
            return this.f84694d.getTypeParameters();
        }

        @Override // com.google.common.reflect.g
        @tb.a
        final Object n(@tb.a Object receiver, Object[] args) throws IllegalAccessException, InvocationTargetException {
            return this.f84694d.invoke(receiver, args);
        }

        @Override // com.google.common.reflect.g
        public final boolean s() {
            return (q() || u() || x() || Modifier.isFinal(getDeclaringClass().getModifiers())) ? false : true;
        }
    }

    <M extends AccessibleObject & Member> g(M member) {
        member.getClass();
        this.f84691a = member;
        this.f84692b = member;
    }

    public static <T> g<T, T> a(Constructor<T> constructor) {
        return new a(constructor);
    }

    public static g<?, Object> b(Method method) {
        return new b(method);
    }

    private static boolean l() {
        try {
            Class.forName("java.lang.reflect.AnnotatedType");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public abstract boolean A();

    final boolean B() {
        return Modifier.isVolatile(this.f84692b.getModifiers());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R1 extends R> g<T, R1> C(q<R1> returnType) {
        if (returnType.M(j())) {
            return this;
        }
        throw new IllegalArgumentException("Invokable is known to return " + j() + ", not " + returnType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R1 extends R> g<T, R1> D(Class<R1> returnType) {
        C(q.S(returnType));
        return this;
    }

    public final void E(boolean flag) {
        this.f84691a.setAccessible(flag);
    }

    public final boolean F() {
        try {
            this.f84691a.setAccessible(true);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final k6<q<? extends Throwable>> c() {
        k6.a aVarS = k6.s();
        for (Type type : d()) {
            aVarS.j(q.T(type));
        }
        return aVarS.l();
    }

    abstract Type[] d();

    abstract Type[] e();

    public boolean equals(@tb.a Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (g().equals(gVar.g()) && this.f84692b.equals(gVar.f84692b)) {
                return true;
            }
        }
        return false;
    }

    abstract Type f();

    public q<T> g() {
        return q.S(this.f84692b.getDeclaringClass());
    }

    @Override // java.lang.reflect.AnnotatedElement
    @tb.a
    public final <A extends Annotation> A getAnnotation(Class<A> cls) {
        return (A) this.f84691a.getAnnotation(cls);
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getAnnotations() {
        return this.f84691a.getAnnotations();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final Annotation[] getDeclaredAnnotations() {
        return this.f84691a.getDeclaredAnnotations();
    }

    @Override // java.lang.reflect.Member
    public final Class<? super T> getDeclaringClass() {
        return (Class<? super T>) this.f84692b.getDeclaringClass();
    }

    @Override // java.lang.reflect.Member
    public final int getModifiers() {
        return this.f84692b.getModifiers();
    }

    @Override // java.lang.reflect.Member
    public final String getName() {
        return this.f84692b.getName();
    }

    abstract Annotation[][] h();

    public int hashCode() {
        return this.f84692b.hashCode();
    }

    @e
    public final k6<j> i() {
        Type[] typeArrE = e();
        Annotation[][] annotationArrH = h();
        Object[] objArr = new Object[typeArrE.length];
        k6.a aVarS = k6.s();
        for (int i10 = 0; i10 < typeArrE.length; i10++) {
            aVarS.j(new j(this, i10, q.T(typeArrE[i10]), annotationArrH[i10], objArr[i10]));
        }
        return aVarS.l();
    }

    @Override // java.lang.reflect.AnnotatedElement
    public final boolean isAnnotationPresent(Class<? extends Annotation> annotationClass) {
        return this.f84691a.isAnnotationPresent(annotationClass);
    }

    @Override // java.lang.reflect.Member
    public final boolean isSynthetic() {
        return this.f84692b.isSynthetic();
    }

    public final q<? extends R> j() {
        return (q<? extends R>) q.T(f());
    }

    public abstract TypeVariable<?>[] k();

    @y5.a
    @tb.a
    public final R m(@tb.a T t10, Object... objArr) throws IllegalAccessException, InvocationTargetException {
        objArr.getClass();
        return (R) n(t10, objArr);
    }

    @tb.a
    abstract Object n(@tb.a Object receiver, Object[] args) throws IllegalAccessException, InvocationTargetException;

    public final boolean o() {
        return Modifier.isAbstract(this.f84692b.getModifiers());
    }

    public final boolean p() {
        return this.f84691a.isAccessible();
    }

    public final boolean q() {
        return Modifier.isFinal(this.f84692b.getModifiers());
    }

    public final boolean r() {
        return Modifier.isNative(this.f84692b.getModifiers());
    }

    public abstract boolean s();

    public final boolean t() {
        return (u() || w() || v()) ? false : true;
    }

    public String toString() {
        return this.f84692b.toString();
    }

    public final boolean u() {
        return Modifier.isPrivate(this.f84692b.getModifiers());
    }

    public final boolean v() {
        return Modifier.isProtected(this.f84692b.getModifiers());
    }

    public final boolean w() {
        return Modifier.isPublic(this.f84692b.getModifiers());
    }

    public final boolean x() {
        return Modifier.isStatic(this.f84692b.getModifiers());
    }

    public final boolean y() {
        return Modifier.isSynchronized(this.f84692b.getModifiers());
    }

    final boolean z() {
        return Modifier.isTransient(this.f84692b.getModifiers());
    }
}