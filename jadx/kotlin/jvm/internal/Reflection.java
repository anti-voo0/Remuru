package kotlin.jvm.internal;

import java.util.Arrays;
import java.util.Collections;
import kotlin.SinceKotlin;
import kotlin.collections.ArraysKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

/* JADX INFO: loaded from: classes7.dex */
public class Reflection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ReflectionFactory f108338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f108339b = " (Kotlin reflection is not available)";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final KClass[] f108340c;

    static {
        ReflectionFactory reflectionFactory = null;
        try {
            reflectionFactory = (ReflectionFactory) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (reflectionFactory == null) {
            reflectionFactory = new ReflectionFactory();
        }
        f108338a = reflectionFactory;
        f108340c = new KClass[0];
    }

    @SinceKotlin(version = "1.4")
    public static KType A(Class cls) {
        ReflectionFactory reflectionFactory = f108338a;
        return reflectionFactory.s(reflectionFactory.d(cls), Collections.EMPTY_LIST, false);
    }

    @SinceKotlin(version = "1.4")
    public static KType B(Class cls, KTypeProjection kTypeProjection) {
        ReflectionFactory reflectionFactory = f108338a;
        return reflectionFactory.s(reflectionFactory.d(cls), Collections.singletonList(kTypeProjection), false);
    }

    @SinceKotlin(version = "1.4")
    public static KType C(Class cls, KTypeProjection kTypeProjection, KTypeProjection kTypeProjection2) {
        ReflectionFactory reflectionFactory = f108338a;
        return reflectionFactory.s(reflectionFactory.d(cls), Arrays.asList(kTypeProjection, kTypeProjection2), false);
    }

    @SinceKotlin(version = "1.4")
    public static KType D(Class cls, KTypeProjection... kTypeProjectionArr) {
        ReflectionFactory reflectionFactory = f108338a;
        return reflectionFactory.s(reflectionFactory.d(cls), ArraysKt.cz(kTypeProjectionArr), false);
    }

    @SinceKotlin(version = "1.4")
    public static KType E(KClassifier kClassifier) {
        return f108338a.s(kClassifier, Collections.EMPTY_LIST, false);
    }

    @SinceKotlin(version = "1.4")
    public static KTypeParameter F(Object obj, String str, KVariance kVariance, boolean z10) {
        return f108338a.t(obj, str, kVariance, z10);
    }

    public static KClass a(Class cls) {
        return f108338a.a(cls);
    }

    public static KClass b(Class cls, String str) {
        return f108338a.b(cls, str);
    }

    public static KFunction c(FunctionReference functionReference) {
        return f108338a.c(functionReference);
    }

    public static KClass d(Class cls) {
        return f108338a.d(cls);
    }

    public static KClass e(Class cls, String str) {
        return f108338a.e(cls, str);
    }

    public static KClass[] f(Class[] clsArr) {
        int length = clsArr.length;
        if (length == 0) {
            return f108340c;
        }
        KClass[] kClassArr = new KClass[length];
        for (int i10 = 0; i10 < length; i10++) {
            kClassArr[i10] = f108338a.d(clsArr[i10]);
        }
        return kClassArr;
    }

    @SinceKotlin(version = "1.4")
    public static KDeclarationContainer g(Class cls) {
        return f108338a.f(cls, "");
    }

    public static KDeclarationContainer h(Class cls, String str) {
        return f108338a.f(cls, str);
    }

    @SinceKotlin(version = "1.6")
    public static KType i(KType kType) {
        return f108338a.g(kType);
    }

    public static KMutableProperty0 j(MutablePropertyReference0 mutablePropertyReference0) {
        return f108338a.h(mutablePropertyReference0);
    }

    public static KMutableProperty1 k(MutablePropertyReference1 mutablePropertyReference1) {
        return f108338a.i(mutablePropertyReference1);
    }

    public static KMutableProperty2 l(MutablePropertyReference2 mutablePropertyReference2) {
        return f108338a.j(mutablePropertyReference2);
    }

    @SinceKotlin(version = "1.6")
    public static KType m(KType kType) {
        return f108338a.k(kType);
    }

    @SinceKotlin(version = "1.4")
    public static KType n(Class cls) {
        ReflectionFactory reflectionFactory = f108338a;
        return reflectionFactory.s(reflectionFactory.d(cls), Collections.EMPTY_LIST, true);
    }

    @SinceKotlin(version = "1.4")
    public static KType o(Class cls, KTypeProjection kTypeProjection) {
        ReflectionFactory reflectionFactory = f108338a;
        return reflectionFactory.s(reflectionFactory.d(cls), Collections.singletonList(kTypeProjection), true);
    }

    @SinceKotlin(version = "1.4")
    public static KType p(Class cls, KTypeProjection kTypeProjection, KTypeProjection kTypeProjection2) {
        ReflectionFactory reflectionFactory = f108338a;
        return reflectionFactory.s(reflectionFactory.d(cls), Arrays.asList(kTypeProjection, kTypeProjection2), true);
    }

    @SinceKotlin(version = "1.4")
    public static KType q(Class cls, KTypeProjection... kTypeProjectionArr) {
        ReflectionFactory reflectionFactory = f108338a;
        return reflectionFactory.s(reflectionFactory.d(cls), ArraysKt.cz(kTypeProjectionArr), true);
    }

    @SinceKotlin(version = "1.4")
    public static KType r(KClassifier kClassifier) {
        return f108338a.s(kClassifier, Collections.EMPTY_LIST, true);
    }

    @SinceKotlin(version = "1.6")
    public static KType s(KType kType, KType kType2) {
        return f108338a.l(kType, kType2);
    }

    public static KProperty0 t(PropertyReference0 propertyReference0) {
        return f108338a.m(propertyReference0);
    }

    public static KProperty1 u(PropertyReference1 propertyReference1) {
        return f108338a.n(propertyReference1);
    }

    public static KProperty2 v(PropertyReference2 propertyReference2) {
        return f108338a.o(propertyReference2);
    }

    @SinceKotlin(version = "1.3")
    public static String w(FunctionBase functionBase) {
        return f108338a.p(functionBase);
    }

    @SinceKotlin(version = "1.1")
    public static String x(Lambda lambda) {
        return f108338a.q(lambda);
    }

    @SinceKotlin(version = "1.4")
    public static void y(KTypeParameter kTypeParameter, KType kType) {
        f108338a.r(kTypeParameter, Collections.singletonList(kType));
    }

    @SinceKotlin(version = "1.4")
    public static void z(KTypeParameter kTypeParameter, KType... kTypeArr) {
        f108338a.r(kTypeParameter, ArraysKt.cz(kTypeArr));
    }
}