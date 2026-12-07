package androidx.navigation;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: SavedStateHandle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\b\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u001d\b\u0002\u0010\u0007\u001a\u0017\u0012\u0004\u0012\u00020\u0004\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0005¢\u0006\u0002\b\u00060\u0003H\u0086\b¢\u0006\u0004\b\b\u0010\t\u001aH\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u001d\b\u0002\u0010\u0007\u001a\u0017\u0012\u0004\u0012\u00020\u0004\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0005¢\u0006\u0002\b\u00060\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "T", "Landroidx/lifecycle/m1;", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "a", "(Landroidx/lifecycle/m1;Ljava/util/Map;)Ljava/lang/Object;", "Lkotlin/reflect/KClass;", "route", "b", "(Landroidx/lifecycle/m1;Lkotlin/reflect/KClass;Ljava/util/Map;)Ljava/lang/Object;", "navigation-common_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/SavedStateHandleKt")
@SourceDebugExtension({"SMAP\nSavedStateHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandle.kt\nandroidx/navigation/SavedStateHandleKt__SavedStateHandleKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n2642#2:68\n1#3:69\n*S KotlinDebug\n*F\n+ 1 SavedStateHandle.kt\nandroidx/navigation/SavedStateHandleKt__SavedStateHandleKt\n*L\n64#1:68\n64#1:69\n*E\n"})
final /* synthetic */ class d4 {
    public static final <T> T a(androidx.lifecycle.m1 m1Var, Map<KType, g3<?>> typeMap) {
        Intrinsics.p(m1Var, "<this>");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final <T> T b(@qd.l androidx.lifecycle.m1 m1Var, @qd.l KClass<T> route, @qd.l Map<KType, g3<?>> typeMap) {
        Intrinsics.p(m1Var, "<this>");
        Intrinsics.p(route, "route");
        Intrinsics.p(typeMap, "typeMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kotlinx.serialization.j jVarI = kotlinx.serialization.k0.i(route);
        for (c0 c0Var : androidx.navigation.serialization.p.l(jVarI, typeMap)) {
            linkedHashMap.put(c0Var.d(), c0Var.c().b());
        }
        return (T) androidx.navigation.serialization.i.b(jVarI, m1Var, linkedHashMap);
    }

    public static Object c(androidx.lifecycle.m1 m1Var, Map typeMap, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            typeMap = MapsKt.z();
        }
        Intrinsics.p(m1Var, "<this>");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.P();
        throw null;
    }

    public static Object d(androidx.lifecycle.m1 m1Var, KClass kClass, Map map, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            map = MapsKt.z();
        }
        return b(m1Var, kClass, map);
    }
}