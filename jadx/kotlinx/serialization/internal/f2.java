package kotlinx.serialization.internal;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.SerializationException;

/* JADX INFO: compiled from: Platform.common.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0006*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\t*\u0006\u0012\u0002\b\u00030\nH\u0081\b¢\u0006\u0004\b\u000b\u0010\f\u001a$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\t*\u0006\u0012\u0002\b\u00030\rH\u0081\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\"\u0004\b\u0000\u0010\t*\u0006\u0012\u0002\b\u00030\u0010H\u0081\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u0014*\u0006\u0012\u0002\b\u00030\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u0013H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0019\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0013*\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0013\u0010!\u001a\u00020\u001c*\u00020 H\u0000¢\u0006\u0004\b!\u0010\"\u001a=\u0010(\u001a\u00020'\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010#*\b\u0012\u0004\u0012\u00028\u00000$2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010%H\u0080\bø\u0001\u0000¢\u0006\u0004\b(\u0010)\"\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006,"}, d2 = {"Lkotlinx/serialization/descriptors/f;", "", "", "a", "(Lkotlinx/serialization/descriptors/f;)Ljava/util/Set;", "", "", "e", "(Ljava/util/List;)[Lkotlinx/serialization/descriptors/f;", "T", "Lkotlinx/serialization/j;", "c", "(Lkotlinx/serialization/j;)Lkotlinx/serialization/j;", "Lkotlinx/serialization/b0;", "d", "(Lkotlinx/serialization/b0;)Lkotlinx/serialization/b0;", "Lkotlinx/serialization/e;", "b", "(Lkotlinx/serialization/e;)Lkotlinx/serialization/e;", "Lkotlin/reflect/KClass;", "", "j", "(Lkotlin/reflect/KClass;)Ljava/lang/Void;", "i", "(Lkotlin/reflect/KClass;)Ljava/lang/String;", "className", "h", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/reflect/KType;", "", "g", "(Lkotlin/reflect/KType;)Lkotlin/reflect/KClass;", "Lkotlin/reflect/KTypeProjection;", "k", "(Lkotlin/reflect/KTypeProjection;)Lkotlin/reflect/KType;", "K", "", "Lkotlin/Function1;", "selector", "", "f", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function1;)I", "[Lkotlinx/serialization/descriptors/f;", "EMPTY_DESCRIPTOR_ARRAY", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatform.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1#2:191\n37#3,2:192\n1797#4,3:194\n*S KotlinDebug\n*F\n+ 1 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n74#1:192,2\n160#1:194,3\n*E\n"})
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final kotlinx.serialization.descriptors.f[] f110950a = new kotlinx.serialization.descriptors.f[0];

    @qd.l
    public static final Set<String> a(@qd.l kotlinx.serialization.descriptors.f fVar) {
        Intrinsics.p(fVar, "<this>");
        if (fVar instanceof n) {
            return ((n) fVar).a();
        }
        HashSet hashSet = new HashSet(fVar.e());
        int iE = fVar.e();
        for (int i10 = 0; i10 < iE; i10++) {
            hashSet.add(fVar.f(i10));
        }
        return hashSet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    @PublishedApi
    public static final <T> kotlinx.serialization.e<T> b(@qd.l kotlinx.serialization.e<?> eVar) {
        Intrinsics.p(eVar, "<this>");
        return eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    @PublishedApi
    public static final <T> kotlinx.serialization.j<T> c(@qd.l kotlinx.serialization.j<?> jVar) {
        Intrinsics.p(jVar, "<this>");
        return jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    @PublishedApi
    public static final <T> kotlinx.serialization.b0<T> d(@qd.l kotlinx.serialization.b0<?> b0Var) {
        Intrinsics.p(b0Var, "<this>");
        return b0Var;
    }

    @qd.l
    public static final kotlinx.serialization.descriptors.f[] e(@qd.m List<? extends kotlinx.serialization.descriptors.f> list) {
        kotlinx.serialization.descriptors.f[] fVarArr;
        List<? extends kotlinx.serialization.descriptors.f> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (fVarArr = (kotlinx.serialization.descriptors.f[]) list.toArray(new kotlinx.serialization.descriptors.f[0])) == null) ? f110950a : fVarArr;
    }

    public static final <T, K> int f(@qd.l Iterable<? extends T> iterable, @qd.l Function1<? super T, ? extends K> function1) {
        Iterator itA = kotlin.collections.x.a(iterable, "<this>", function1, "selector");
        int iHashCode = 1;
        while (itA.hasNext()) {
            int i10 = iHashCode * 31;
            Object objInvoke = function1.invoke(itA.next());
            iHashCode = i10 + (objInvoke != null ? objInvoke.hashCode() : 0);
        }
        return iHashCode;
    }

    @qd.l
    public static final KClass<Object> g(@qd.l KType kType) {
        Intrinsics.p(kType, "<this>");
        KClassifier kClassifierG = kType.G();
        if (kClassifierG instanceof KClass) {
            return (KClass) kClassifierG;
        }
        if (!(kClassifierG instanceof KTypeParameter)) {
            throw new IllegalArgumentException("Only KClass supported as classifier, got " + kClassifierG);
        }
        throw new IllegalArgumentException("Captured type parameter " + kClassifierG + " from generic non-reified function. Such functionality cannot be supported because " + kClassifierG + " is erased, either specify serializer explicitly or make calling function inline with reified " + kClassifierG + org.apache.commons.io.j.f116242a);
    }

    @qd.l
    public static final String h(@qd.l String className) {
        Intrinsics.p(className, "className");
        return "Serializer for class '" + className + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n";
    }

    @qd.l
    public static final String i(@qd.l KClass<?> kClass) {
        Intrinsics.p(kClass, "<this>");
        String strV = kClass.V();
        if (strV == null) {
            strV = "<local class name not available>";
        }
        return h(strV);
    }

    @qd.l
    public static final Void j(@qd.l KClass<?> kClass) {
        Intrinsics.p(kClass, "<this>");
        throw new SerializationException(i(kClass));
    }

    @qd.l
    public static final KType k(@qd.l KTypeProjection kTypeProjection) {
        Intrinsics.p(kTypeProjection, "<this>");
        KType kTypeG = kTypeProjection.g();
        if (kTypeG != null) {
            return kTypeG;
        }
        throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + kTypeProjection.g()).toString());
    }
}