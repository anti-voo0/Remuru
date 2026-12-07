package kotlinx.serialization;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.t2;

/* JADX INFO: compiled from: SerializersJvm.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\t\u001a-\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002*\u00020\u00072\n\u0010\u0001\u001a\u0006\u0012\u0002\b\u00030\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001aI\u0010\u0016\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\b\b\u0000\u0010\u0012*\u00020\u0003*\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0014\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a+\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002*\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u000f*\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Ljava/lang/reflect/Type;", "type", "Lkotlinx/serialization/j;", "", "d", "(Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;", "h", "Lkotlinx/serialization/modules/f;", "e", "(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;)Lkotlinx/serialization/j;", "i", "", "failOnMissingTypeArgSerializer", "f", "(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/Type;Z)Lkotlinx/serialization/j;", "Ljava/lang/Class;", "j", "(Lkotlinx/serialization/modules/f;Ljava/lang/Class;Z)Lkotlinx/serialization/j;", "T", "jClass", "", "typeArgumentsSerializers", "c", "(Lkotlinx/serialization/modules/f;Ljava/lang/Class;Ljava/util/List;)Lkotlinx/serialization/j;", "Ljava/lang/reflect/GenericArrayType;", "a", "(Lkotlinx/serialization/modules/f;Ljava/lang/reflect/GenericArrayType;Z)Lkotlinx/serialization/j;", "b", "(Ljava/lang/reflect/Type;)Ljava/lang/Class;", "kotlinx-serialization-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/serialization/SerializersKt")
@SourceDebugExtension({"SMAP\nSerializersJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersJvm.kt\nkotlinx/serialization/SerializersKt__SerializersJvmKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,201:1\n11165#2:202\n11500#2,3:203\n1557#3:206\n1628#3,3:207\n37#4,2:210\n1#5:212\n*S KotlinDebug\n*F\n+ 1 SerializersJvm.kt\nkotlinx/serialization/SerializersKt__SerializersJvmKt\n*L\n113#1:202\n113#1:203,3\n140#1:206\n140#1:207,3\n169#1:210,2\n*E\n"})
final /* synthetic */ class l0 {
    private static final j<Object> a(kotlinx.serialization.modules.f fVar, GenericArrayType genericArrayType, boolean z10) {
        j<Object> jVarI;
        KClass kClassD;
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (genericComponentType instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) genericComponentType).getUpperBounds();
            Intrinsics.o(upperBounds, "getUpperBounds(...)");
            genericComponentType = (Type) ArraysKt.jc(upperBounds);
        }
        Intrinsics.m(genericComponentType);
        if (z10) {
            jVarI = e(fVar, genericComponentType);
        } else {
            jVarI = i(fVar, genericComponentType);
            if (jVarI == null) {
                return null;
            }
        }
        if (genericComponentType instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) genericComponentType).getRawType();
            Intrinsics.n(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            kClassD = Reflection.d((Class) rawType);
        } else {
            if (!(genericComponentType instanceof KClass)) {
                throw new IllegalStateException("unsupported type in GenericArray: " + Reflection.d(genericComponentType.getClass()));
            }
            kClassD = (KClass) genericComponentType;
        }
        Intrinsics.n(kClassD, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        return cc.a.a(kClassD, jVarI);
    }

    private static final Class<?> b(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            Intrinsics.o(rawType, "getRawType(...)");
            return b(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            Intrinsics.o(upperBounds, "getUpperBounds(...)");
            Object objJc = ArraysKt.jc(upperBounds);
            Intrinsics.o(objJc, "first(...)");
            return b((Type) objJc);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            Intrinsics.o(genericComponentType, "getGenericComponentType(...)");
            return b(genericComponentType);
        }
        throw new IllegalArgumentException("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument " + type + " has type " + Reflection.d(type.getClass()));
    }

    private static final <T> j<T> c(kotlinx.serialization.modules.f fVar, Class<T> cls, List<? extends j<Object>> list) throws IllegalAccessException, InvocationTargetException {
        j[] jVarArr = (j[]) list.toArray(new j[0]);
        j<T> jVarC = e2.c(cls, (j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        if (jVarC != null) {
            return jVarC;
        }
        KClass<T> kClassD = Reflection.d(cls);
        j<T> jVarB = t2.b(kClassD);
        if (jVarB != null) {
            return jVarB;
        }
        j<T> jVarC2 = fVar.c(kClassD, list);
        if (jVarC2 != null) {
            return jVarC2;
        }
        if (cls.isInterface()) {
            return new p(Reflection.d(cls));
        }
        return null;
    }

    @qd.l
    public static final j<Object> d(@qd.l Type type) {
        Intrinsics.p(type, "type");
        return e(kotlinx.serialization.modules.k.a(), type);
    }

    @qd.l
    public static final j<Object> e(@qd.l kotlinx.serialization.modules.f fVar, @qd.l Type type) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(type, "type");
        j<Object> jVarF = f(fVar, type, true);
        if (jVarF != null) {
            return jVarF;
        }
        e2.t(b(type));
        throw null;
    }

    private static final j<Object> f(kotlinx.serialization.modules.f fVar, Type type, boolean z10) {
        ArrayList arrayList;
        if (type instanceof GenericArrayType) {
            return a(fVar, (GenericArrayType) type, z10);
        }
        if (type instanceof Class) {
            return j(fVar, (Class) type, z10);
        }
        int i10 = 0;
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof WildcardType) {
                Type[] upperBounds = ((WildcardType) type).getUpperBounds();
                Intrinsics.o(upperBounds, "getUpperBounds(...)");
                Object objJc = ArraysKt.jc(upperBounds);
                Intrinsics.o(objJc, "first(...)");
                return g(fVar, (Type) objJc, false, 2, null);
            }
            throw new IllegalArgumentException("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument " + type + " has type " + Reflection.d(type.getClass()));
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type rawType = parameterizedType.getRawType();
        Intrinsics.n(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
        Class cls = (Class) rawType;
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.m(actualTypeArguments);
        if (z10) {
            arrayList = new ArrayList(actualTypeArguments.length);
            for (Type type2 : actualTypeArguments) {
                Intrinsics.m(type2);
                arrayList.add(e(fVar, type2));
            }
        } else {
            arrayList = new ArrayList(actualTypeArguments.length);
            for (Type type3 : actualTypeArguments) {
                Intrinsics.m(type3);
                j<Object> jVarI = i(fVar, type3);
                if (jVarI == null) {
                    return null;
                }
                arrayList.add(jVarI);
            }
        }
        if (Set.class.isAssignableFrom(cls)) {
            return cc.a.o((j) arrayList.get(0));
        }
        if (List.class.isAssignableFrom(cls) || Collection.class.isAssignableFrom(cls)) {
            return cc.a.i((j) arrayList.get(0));
        }
        if (Map.class.isAssignableFrom(cls)) {
            return cc.a.l((j) arrayList.get(0), (j) arrayList.get(1));
        }
        if (Map.Entry.class.isAssignableFrom(cls)) {
            return cc.a.k((j) arrayList.get(0), (j) arrayList.get(1));
        }
        if (Pair.class.isAssignableFrom(cls)) {
            return cc.a.n((j) arrayList.get(0), (j) arrayList.get(1));
        }
        if (Triple.class.isAssignableFrom(cls)) {
            return cc.a.q((j) arrayList.get(0), (j) arrayList.get(1), (j) arrayList.get(2));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(arrayList, 10));
        int size = arrayList.size();
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            j jVar = (j) obj;
            Intrinsics.n(jVar, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<kotlin.Any?>");
            arrayList2.add(jVar);
        }
        return c(fVar, cls, arrayList2);
    }

    static /* synthetic */ j g(kotlinx.serialization.modules.f fVar, Type type, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return f(fVar, type, z10);
    }

    @qd.m
    public static final j<Object> h(@qd.l Type type) {
        Intrinsics.p(type, "type");
        return i(kotlinx.serialization.modules.k.a(), type);
    }

    @qd.m
    public static final j<Object> i(@qd.l kotlinx.serialization.modules.f fVar, @qd.l Type type) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(type, "type");
        return f(fVar, type, false);
    }

    private static final j<Object> j(kotlinx.serialization.modules.f fVar, Class<?> cls, boolean z10) {
        j<Object> jVarI;
        if (!cls.isArray() || cls.getComponentType().isPrimitive()) {
            return c(fVar, cls, EmptyList.f107855a);
        }
        Class<?> componentType = cls.getComponentType();
        Intrinsics.o(componentType, "getComponentType(...)");
        if (z10) {
            jVarI = e(fVar, componentType);
        } else {
            jVarI = i(fVar, componentType);
            if (jVarI == null) {
                return null;
            }
        }
        return cc.a.a(Reflection.d(componentType), jVarI);
    }
}