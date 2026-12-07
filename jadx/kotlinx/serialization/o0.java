package kotlinx.serialization;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.Triple;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlinx.serialization.internal.e1;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.f2;
import kotlinx.serialization.internal.g1;
import kotlinx.serialization.internal.t0;
import kotlinx.serialization.internal.t2;

/* JADX INFO: compiled from: Serializers.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0006\u001a\u001e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\u0086\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0004H\u0086\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a=\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00012\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u000b\u001a!\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001*\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aA\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001*\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u0019\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0001*\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0019\u0010\u0016\u001a-\u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0001*\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001aI\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0001*\u00020\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\f2\u0014\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u0018\u001a9\u0010 \u001a\u0012\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0001\u0018\u00010\u000e*\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u001a\u001a\u00020\u0010H\u0000¢\u0006\u0004\b \u0010!\u001a)\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\b\b\u0000\u0010\u0000*\u00020\t*\b\u0012\u0004\u0012\u00028\u00000\fH\u0007¢\u0006\u0004\b\"\u0010#\u001a+\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0001\"\b\b\u0000\u0010\u0000*\u00020\t*\b\u0012\u0004\u0012\u00028\u00000\fH\u0007¢\u0006\u0004\b$\u0010#\u001aI\u0010)\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\t0\f2\u0014\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00010\u000e2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0&H\u0000¢\u0006\u0004\b)\u0010*\u001a9\u0010+\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\t0\f2\u0014\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00010\u000eH\u0002¢\u0006\u0004\b+\u0010,\u001aI\u0010-\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\u0001*\b\u0012\u0004\u0012\u00020\t0\f2\u0014\u0010%\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00010\u000e2\u000e\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0&H\u0002¢\u0006\u0004\b-\u0010*\u001a3\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001\"\b\b\u0000\u0010\u0000*\u00020\t*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010.\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u00100\u001a\u001b\u00103\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u00102\u001a\u000201H\u0001¢\u0006\u0004\b3\u00104\u001a'\u00106\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u00105\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0001¢\u0006\u0004\b6\u00107\u001a9\u0010:\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u00105\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0010\u00109\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000108H\u0001¢\u0006\u0004\b:\u0010;\u001a'\u0010<\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u00105\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0001¢\u0006\u0004\b<\u00107\u001a9\u0010=\u001a\u0006\u0012\u0002\b\u00030\u00012\u0006\u00105\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0010\u00109\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000108H\u0001¢\u0006\u0004\b=\u0010;¨\u0006>"}, d2 = {"T", "Lkotlinx/serialization/j;", "l", "()Lkotlinx/serialization/j;", "Lkotlinx/serialization/modules/f;", "p", "(Lkotlinx/serialization/modules/f;)Lkotlinx/serialization/j;", "Lkotlin/reflect/KType;", "type", "", "o", "(Lkotlin/reflect/KType;)Lkotlinx/serialization/j;", "Lkotlin/reflect/KClass;", "kClass", "", "typeArgumentsSerializers", "", "isNullable", "n", "(Lkotlin/reflect/KClass;Ljava/util/List;Z)Lkotlinx/serialization/j;", "x", "r", "(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;)Lkotlinx/serialization/j;", "q", "(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;Ljava/util/List;Z)Lkotlinx/serialization/j;", "y", "failOnMissingTypeArgSerializer", "u", "(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KType;Z)Lkotlinx/serialization/j;", "rootClass", "s", "typeArguments", "z", "(Lkotlinx/serialization/modules/f;Ljava/util/List;Z)Ljava/util/List;", "m", "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;", "w", "serializers", "Lkotlin/Function0;", "Lkotlin/reflect/KClassifier;", "elementClassifierIfArray", "k", "(Lkotlin/reflect/KClass;Ljava/util/List;Lkotlin/jvm/functions/Function0;)Lkotlinx/serialization/j;", "d", "(Lkotlin/reflect/KClass;Ljava/util/List;)Lkotlinx/serialization/j;", "c", "shouldBeNullable", "j", "(Lkotlinx/serialization/j;Z)Lkotlinx/serialization/j;", "", "forClass", "g", "(Ljava/lang/String;)Lkotlinx/serialization/j;", "module", "h", "(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;)Lkotlinx/serialization/j;", "", "argSerializers", "i", "(Lkotlinx/serialization/modules/f;Lkotlin/reflect/KClass;[Lkotlinx/serialization/j;)Lkotlinx/serialization/j;", "e", "f", "kotlinx-serialization-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/serialization/SerializersKt")
@SourceDebugExtension({"SMAP\nSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 2 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SerializersCache.kt\nkotlinx/serialization/SerializersCacheKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,421:1\n78#2:422\n78#2:423\n78#2:430\n78#2:431\n1557#3:424\n1628#3,3:425\n1557#3:432\n1628#3,3:433\n1557#3:436\n1628#3,3:437\n78#4:428\n78#4:429\n37#5,2:440\n*S KotlinDebug\n*F\n+ 1 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n*L\n35#1:422\n54#1:423\n232#1:430\n256#1:431\n190#1:424\n190#1:425,3\n267#1:432\n267#1:433,3\n269#1:436\n269#1:437,3\n223#1:428\n230#1:429\n334#1:440,2\n*E\n"})
final /* synthetic */ class o0 {
    public static /* synthetic */ KClassifier a() {
        t();
        throw null;
    }

    private static final j<? extends Object> c(KClass<Object> kClass, List<? extends j<Object>> list, Function0<? extends KClassifier> function0) {
        if (Intrinsics.g(kClass, Reflection.d(Collection.class)) || Intrinsics.g(kClass, Reflection.d(List.class)) || Intrinsics.g(kClass, Reflection.d(List.class)) || Intrinsics.g(kClass, Reflection.d(ArrayList.class))) {
            return new kotlinx.serialization.internal.f(list.get(0));
        }
        if (Intrinsics.g(kClass, Reflection.d(HashSet.class))) {
            return new t0(list.get(0));
        }
        if (Intrinsics.g(kClass, Reflection.d(Set.class)) || Intrinsics.g(kClass, Reflection.d(Set.class)) || Intrinsics.g(kClass, Reflection.d(LinkedHashSet.class))) {
            return new g1(list.get(0));
        }
        if (Intrinsics.g(kClass, Reflection.d(HashMap.class))) {
            return new kotlinx.serialization.internal.r0(list.get(0), list.get(1));
        }
        if (Intrinsics.g(kClass, Reflection.d(Map.class)) || Intrinsics.g(kClass, Reflection.d(Map.class)) || Intrinsics.g(kClass, Reflection.d(LinkedHashMap.class))) {
            return new e1(list.get(0), list.get(1));
        }
        if (Intrinsics.g(kClass, Reflection.d(Map.Entry.class))) {
            return cc.a.k(list.get(0), list.get(1));
        }
        if (Intrinsics.g(kClass, Reflection.d(Pair.class))) {
            return cc.a.n(list.get(0), list.get(1));
        }
        if (Intrinsics.g(kClass, Reflection.d(Triple.class))) {
            return cc.a.q(list.get(0), list.get(1), list.get(2));
        }
        if (!e2.q(kClass)) {
            return null;
        }
        Object objInvoke = function0.invoke();
        Intrinsics.n(objInvoke, "null cannot be cast to non-null type kotlin.reflect.KClass<kotlin.Any>");
        return cc.a.a((KClass) objInvoke, list.get(0));
    }

    private static final j<? extends Object> d(KClass<Object> kClass, List<? extends j<Object>> list) {
        j[] jVarArr = (j[]) list.toArray(new j[0]);
        return e2.d(kClass, (j[]) Arrays.copyOf(jVarArr, jVarArr.length));
    }

    @qd.l
    @PublishedApi
    public static final j<?> e(@qd.l kotlinx.serialization.modules.f module, @qd.l KClass<?> kClass) {
        Intrinsics.p(module, "module");
        Intrinsics.p(kClass, "kClass");
        j<?> jVarD = kotlinx.serialization.modules.f.d(module, kClass, null, 2, null);
        return jVarD == null ? new p(kClass) : jVarD;
    }

    @qd.l
    @PublishedApi
    public static final j<?> f(@qd.l kotlinx.serialization.modules.f module, @qd.l KClass<?> kClass, @qd.l j<?>[] argSerializers) {
        Intrinsics.p(module, "module");
        Intrinsics.p(kClass, "kClass");
        Intrinsics.p(argSerializers, "argSerializers");
        j<?> jVarC = module.c(kClass, ArraysKt.t(argSerializers));
        return jVarC == null ? new p(kClass) : jVarC;
    }

    @qd.l
    @PublishedApi
    public static final j<?> g(@qd.l String forClass) {
        Intrinsics.p(forClass, "forClass");
        throw new SerializationException(f2.h(forClass));
    }

    @qd.l
    @PublishedApi
    public static final j<?> h(@qd.l kotlinx.serialization.modules.f module, @qd.l KClass<?> kClass) {
        Intrinsics.p(module, "module");
        Intrinsics.p(kClass, "kClass");
        j<?> jVarD = kotlinx.serialization.modules.f.d(module, kClass, null, 2, null);
        if (jVarD != null) {
            return jVarD;
        }
        f2.j(kClass);
        throw null;
    }

    @qd.l
    @PublishedApi
    public static final j<?> i(@qd.l kotlinx.serialization.modules.f module, @qd.l KClass<?> kClass, @qd.l j<?>[] argSerializers) {
        Intrinsics.p(module, "module");
        Intrinsics.p(kClass, "kClass");
        Intrinsics.p(argSerializers, "argSerializers");
        j<?> jVarC = module.c(kClass, ArraysKt.t(argSerializers));
        if (jVarC != null) {
            return jVarC;
        }
        f2.j(kClass);
        throw null;
    }

    private static final <T> j<T> j(j<T> jVar, boolean z10) {
        if (z10) {
            return cc.a.v(jVar);
        }
        Intrinsics.n(jVar, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.SerializersKt__SerializersKt.nullable?>");
        return jVar;
    }

    @qd.m
    public static final j<? extends Object> k(@qd.l KClass<Object> kClass, @qd.l List<? extends j<Object>> serializers, @qd.l Function0<? extends KClassifier> elementClassifierIfArray) {
        Intrinsics.p(kClass, "<this>");
        Intrinsics.p(serializers, "serializers");
        Intrinsics.p(elementClassifierIfArray, "elementClassifierIfArray");
        j<? extends Object> jVarC = c(kClass, serializers, elementClassifierIfArray);
        return jVarC == null ? d(kClass, serializers) : jVarC;
    }

    public static final <T> j<T> l() {
        Intrinsics.P();
        throw null;
    }

    @i
    @qd.l
    public static final <T> j<T> m(@qd.l KClass<T> kClass) {
        Intrinsics.p(kClass, "<this>");
        j<T> jVarW = w(kClass);
        if (jVarW != null) {
            return jVarW;
        }
        f2.j(kClass);
        throw null;
    }

    @qd.l
    @g
    public static final j<Object> n(@qd.l KClass<?> kClass, @qd.l List<? extends j<?>> typeArgumentsSerializers, boolean z10) {
        Intrinsics.p(kClass, "kClass");
        Intrinsics.p(typeArgumentsSerializers, "typeArgumentsSerializers");
        return q(kotlinx.serialization.modules.k.a(), kClass, typeArgumentsSerializers, z10);
    }

    @qd.l
    public static final j<Object> o(@qd.l KType type) {
        Intrinsics.p(type, "type");
        return r(kotlinx.serialization.modules.k.a(), type);
    }

    public static final <T> j<T> p(kotlinx.serialization.modules.f fVar) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    @g
    public static final j<Object> q(@qd.l kotlinx.serialization.modules.f fVar, @qd.l KClass<?> kClass, @qd.l List<? extends j<?>> typeArgumentsSerializers, boolean z10) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(kClass, "kClass");
        Intrinsics.p(typeArgumentsSerializers, "typeArgumentsSerializers");
        j<Object> jVarS = s(fVar, kClass, typeArgumentsSerializers, z10);
        if (jVarS != null) {
            return jVarS;
        }
        e2.s(kClass);
        throw null;
    }

    @qd.l
    public static final j<Object> r(@qd.l kotlinx.serialization.modules.f fVar, @qd.l KType type) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(type, "type");
        j<Object> jVarU = u(fVar, type, true);
        if (jVarU != null) {
            return jVarU;
        }
        e2.s(f2.g(type));
        throw null;
    }

    private static final j<Object> s(kotlinx.serialization.modules.f fVar, KClass<Object> kClass, List<? extends j<Object>> list, boolean z10) {
        j<? extends Object> jVarC;
        if (list.isEmpty()) {
            jVarC = w(kClass);
            if (jVarC == null) {
                jVarC = kotlinx.serialization.modules.f.d(fVar, kClass, null, 2, null);
            }
        } else {
            try {
                j<? extends Object> jVarK = k(kClass, list, new m0());
                jVarC = jVarK == null ? fVar.c(kClass, list) : jVarK;
            } catch (IndexOutOfBoundsException e10) {
                throw new SerializationException("Unable to retrieve a serializer, the number of passed type serializers differs from the actual number of generic parameters", e10);
            }
        }
        if (jVarC != null) {
            return j(jVarC, z10);
        }
        return null;
    }

    private static final KClassifier t() {
        throw new SerializationException("It is not possible to retrieve an array serializer using KClass alone, use KType instead or ArraySerializer factory");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final j<Object> u(kotlinx.serialization.modules.f fVar, KType kType, boolean z10) {
        j<Object> jVarM;
        j<? extends Object> jVarC;
        p pVar;
        KClass kClassG = f2.g(kType);
        boolean zB = kType.B();
        List listE = kType.e();
        final ArrayList arrayList = new ArrayList(CollectionsKt.d0(listE, 10));
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(f2.k((KTypeProjection) it.next()));
        }
        if (arrayList.isEmpty()) {
            jVarM = (!e2.n(kClassG) || kotlinx.serialization.modules.f.d(fVar, kClassG, null, 2, null) == null) ? j0.m(kClassG, zB) : null;
        } else if (!fVar.e()) {
            Object objN = j0.n(kClassG, arrayList, zB);
            if (Result.i(objN)) {
                objN = null;
            }
            jVarM = (j) objN;
        }
        if (jVarM != null) {
            return jVarM;
        }
        if (arrayList.isEmpty()) {
            jVarC = w(kClassG);
            if (jVarC == null && (jVarC = kotlinx.serialization.modules.f.d(fVar, kClassG, null, 2, null)) == null) {
                if (e2.n(kClassG)) {
                    pVar = new p(kClassG);
                    jVarC = pVar;
                }
                jVarC = null;
            }
            if (jVarC != null) {
                return j(jVarC, zB);
            }
        } else {
            List<j<Object>> listZ = z(fVar, arrayList, z10);
            if (listZ != null) {
                j<? extends Object> jVarK = k(kClassG, listZ, new Function0() { // from class: kotlinx.serialization.n0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return o0.v(arrayList);
                    }
                });
                if (jVarK == null) {
                    jVarC = fVar.c(kClassG, listZ);
                    if (jVarC == null) {
                        if (e2.n(kClassG)) {
                            pVar = new p(kClassG);
                            jVarC = pVar;
                        }
                        jVarC = null;
                    }
                } else {
                    jVarC = jVarK;
                }
                if (jVarC != null) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KClassifier v(List list) {
        return ((KType) list.get(0)).G();
    }

    @qd.m
    @i
    public static final <T> j<T> w(@qd.l KClass<T> kClass) {
        Intrinsics.p(kClass, "<this>");
        j<T> jVarB = e2.b(kClass);
        return jVarB == null ? t2.b(kClass) : jVarB;
    }

    @qd.m
    public static final j<Object> x(@qd.l KType type) {
        Intrinsics.p(type, "type");
        return y(kotlinx.serialization.modules.k.a(), type);
    }

    @qd.m
    public static final j<Object> y(@qd.l kotlinx.serialization.modules.f fVar, @qd.l KType type) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(type, "type");
        return u(fVar, type, false);
    }

    @qd.m
    public static final List<j<Object>> z(@qd.l kotlinx.serialization.modules.f fVar, @qd.l List<? extends KType> typeArguments, boolean z10) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(typeArguments, "typeArguments");
        if (z10) {
            List<? extends KType> list = typeArguments;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(k0.o(fVar, (KType) it.next()));
            }
            return arrayList;
        }
        List<? extends KType> list2 = typeArguments;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            j<Object> jVarY = y(fVar, (KType) it2.next());
            if (jVarY == null) {
                return null;
            }
            arrayList2.add(jVarY);
        }
        return arrayList2;
    }
}