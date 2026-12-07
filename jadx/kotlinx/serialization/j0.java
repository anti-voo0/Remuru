package kotlinx.serialization;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.x2;

/* JADX INFO: compiled from: SerializersCache.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\u001a/\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aC\u0010\f\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00050\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\"\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\u0000H\u0080\b¢\u0006\u0004\b\u000f\u0010\u0010\"(\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00118\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015\"\"\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00118\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u0012\u0004\b\u001a\u0010\u0017\"\"\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u001c8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b\u001f\u0010\u0017\"\"\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001c8\u0002X\u0083\u0004¢\u0006\f\n\u0004\b!\u0010\u001e\u0012\u0004\b\"\u0010\u0017¨\u0006$"}, d2 = {"Lkotlin/reflect/KClass;", "", "clazz", "", "isNullable", "Lkotlinx/serialization/j;", "m", "(Lkotlin/reflect/KClass;Z)Lkotlinx/serialization/j;", "", "Lkotlin/reflect/KType;", "types", "Lkotlin/Result;", "n", "(Lkotlin/reflect/KClass;Ljava/util/List;Z)Ljava/lang/Object;", "Lkotlinx/serialization/p;", "t", "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/p;", "Lkotlinx/serialization/internal/x2;", "a", "Lkotlinx/serialization/internal/x2;", "q", "()Lkotlinx/serialization/internal/x2;", "r", "()V", "SERIALIZERS_CACHE", "b", "s", "SERIALIZERS_CACHE_NULLABLE", "Lkotlinx/serialization/internal/d2;", "c", "Lkotlinx/serialization/internal/d2;", "o", "PARAMETRIZED_SERIALIZERS_CACHE", "d", "p", "PARAMETRIZED_SERIALIZERS_CACHE_NULLABLE", "kotlinx-serialization-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSerializersCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerializersCache.kt\nkotlinx/serialization/SerializersCacheKt\n+ 2 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,79:1\n78#1:81\n78#1:82\n78#2:80\n78#2:83\n78#2:84\n*S KotlinDebug\n*F\n+ 1 SerializersCache.kt\nkotlinx/serialization/SerializersCacheKt\n*L\n22#1:81\n28#1:82\n54#1:80\n28#1:83\n45#1:84\n*E\n"})
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final x2<? extends Object> f111118a = kotlinx.serialization.internal.o.a(new d0());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final x2<Object> f111119b = kotlinx.serialization.internal.o.a(new e0());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final d2<? extends Object> f111120c = kotlinx.serialization.internal.o.b(new f0());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final d2<Object> f111121d = kotlinx.serialization.internal.o.b(new g0());

    /* JADX INFO: Access modifiers changed from: private */
    public static final j g(KClass clazz, final List types) {
        Intrinsics.p(clazz, "clazz");
        Intrinsics.p(types, "types");
        List<j<Object>> listZ = o0.z(kotlinx.serialization.modules.k.a(), types, true);
        Intrinsics.m(listZ);
        return o0.k(clazz, listZ, new Function0() { // from class: kotlinx.serialization.h0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return j0.h(types);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KClassifier h(List list) {
        return ((KType) list.get(0)).G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j i(KClass clazz, final List types) {
        Intrinsics.p(clazz, "clazz");
        Intrinsics.p(types, "types");
        List<j<Object>> listZ = o0.z(kotlinx.serialization.modules.k.a(), types, true);
        Intrinsics.m(listZ);
        j<? extends Object> jVarK = o0.k(clazz, listZ, new Function0() { // from class: kotlinx.serialization.i0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return j0.j(types);
            }
        });
        if (jVarK != null) {
            return cc.a.v(jVarK);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final KClassifier j(List list) {
        return ((KType) list.get(0)).G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j k(KClass it) {
        Intrinsics.p(it, "it");
        j jVarW = o0.w(it);
        if (jVarW != null) {
            return jVarW;
        }
        if (e2.n(it)) {
            return new p(it);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j l(KClass it) {
        Intrinsics.p(it, "it");
        j jVarW = o0.w(it);
        if (jVarW == null) {
            jVarW = e2.n(it) ? new p(it) : null;
        }
        if (jVarW != null) {
            return cc.a.v(jVarW);
        }
        return null;
    }

    @qd.m
    public static final j<Object> m(@qd.l KClass<Object> clazz, boolean z10) {
        Intrinsics.p(clazz, "clazz");
        if (z10) {
            return f111119b.a(clazz);
        }
        j<? extends Object> jVarA = f111118a.a(clazz);
        if (jVarA != null) {
            return jVarA;
        }
        return null;
    }

    @qd.l
    public static final Object n(@qd.l KClass<Object> clazz, @qd.l List<? extends KType> types, boolean z10) {
        Intrinsics.p(clazz, "clazz");
        Intrinsics.p(types, "types");
        return !z10 ? f111120c.a(clazz, types) : f111121d.a(clazz, types);
    }

    private static /* synthetic */ void o() {
    }

    private static /* synthetic */ void p() {
    }

    @qd.l
    public static final x2<? extends Object> q() {
        return f111118a;
    }

    public static /* synthetic */ void r() {
    }

    private static /* synthetic */ void s() {
    }

    @qd.m
    public static final p<? extends Object> t(@qd.l KClass<?> kClass) {
        Intrinsics.p(kClass, "<this>");
        if (e2.n(kClass)) {
            return new p<>(kClass);
        }
        return null;
    }
}