package androidx.navigation;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: NavGraphBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000e\u001aD\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001ak\u0010\u0012\u001a\u00020\t*\u00020\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\f2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\u001d\b\u0002\u0010\u0011\u001a\u0017\u0012\u0004\u0012\u00020\u000e\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u00100\r2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001ag\u0010\u0015\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00142\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\u001d\b\u0002\u0010\u0011\u001a\u0017\u0012\u0004\u0012\u00020\u000e\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u00100\r2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a@\u0010\u0017\u001a\u00020\u0006*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001ai\u0010\u001a\u001a\u00020\u0006\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u0014*\u00020\u00052\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\f2\u001d\b\u0002\u0010\u0011\u001a\u0017\u0012\u0004\u0012\u00020\u000e\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u00100\r2\u0019\b\b\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001am\u0010\u001c\u001a\u00020\u0006\"\b\b\u0000\u0010\u0019*\u00020\u0014*\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\f2\u001d\b\u0002\u0010\u0011\u001a\u0017\u0012\u0004\u0012\u00020\u000e\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u00100\r2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001ae\u0010\u001e\u001a\u00020\u0006\"\n\b\u0000\u0010\u0019\u0018\u0001*\u00020\u0014*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00142\u001d\b\u0002\u0010\u0011\u001a\u0017\u0012\u0004\u0012\u00020\u000e\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u00100\r2\u0019\b\b\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001ai\u0010 \u001a\u00020\u0006\"\b\b\u0000\u0010\u0019*\u00020\u0014*\u00020\u00052\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u0002\u001a\u00020\u00142\u001d\b\u0002\u0010\u0011\u001a\u0017\u0012\u0004\u0012\u00020\u000e\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u00100\r2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b \u0010!\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\""}, d2 = {"Landroidx/navigation/u3;", "", "startDestination", "route", "Lkotlin/Function1;", "Landroidx/navigation/i2;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/navigation/g2;", "b", "(Landroidx/navigation/u3;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/g2;", "Lkotlin/reflect/KClass;", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "c", "(Landroidx/navigation/u3;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/g2;", "", "a", "(Landroidx/navigation/u3;Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/g2;", "e", "(Landroidx/navigation/i2;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "T", "g", "(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "h", "(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "d", "(Landroidx/navigation/i2;Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "f", "(Landroidx/navigation/i2;Lkotlin/reflect/KClass;Ljava/lang/Object;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "navigation-common_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/NavGraphBuilderKt")
final /* synthetic */ class k2 {
    @qd.l
    public static final g2 a(@qd.l u3 u3Var, @qd.l Object startDestination, @qd.m KClass<?> kClass, @qd.l Map<KType, g3<?>> typeMap, @qd.l Function1<? super i2, Unit> builder) {
        Intrinsics.p(u3Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(u3Var, startDestination, kClass, typeMap);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    @qd.l
    public static final g2 b(@qd.l u3 u3Var, @qd.l String startDestination, @qd.m String str, @qd.l Function1<? super i2, Unit> builder) {
        Intrinsics.p(u3Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(u3Var, startDestination, str);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    @qd.l
    public static final g2 c(@qd.l u3 u3Var, @qd.l KClass<?> startDestination, @qd.m KClass<?> kClass, @qd.l Map<KType, g3<?>> typeMap, @qd.l Function1<? super i2, Unit> builder) {
        Intrinsics.p(u3Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(u3Var, (KClass) startDestination, (KClass) kClass, (Map) typeMap);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    public static final <T> void d(i2 i2Var, Object startDestination, Map<KType, g3<?>> typeMap, Function1<? super i2, Unit> builder) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        Intrinsics.P();
        throw null;
    }

    public static final void e(@qd.l i2 i2Var, @qd.l String startDestination, @qd.l String route, @qd.l Function1<? super i2, Unit> builder) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(route, "route");
        Intrinsics.p(builder, "builder");
        i2 i2Var2 = new i2(i2Var.v(), startDestination, route);
        builder.invoke(i2Var2);
        i2Var.u(i2Var2);
    }

    public static final <T> void f(@qd.l i2 i2Var, @qd.l KClass<T> route, @qd.l Object startDestination, @qd.l Map<KType, g3<?>> typeMap, @qd.l Function1<? super i2, Unit> builder) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(route, "route");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        i2 i2Var2 = new i2(i2Var.v(), startDestination, route, typeMap);
        builder.invoke(i2Var2);
        i2Var.u(i2Var2);
    }

    public static final <T> void g(i2 i2Var, KClass<?> startDestination, Map<KType, g3<?>> typeMap, Function1<? super i2, Unit> builder) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        Intrinsics.P();
        throw null;
    }

    public static final <T> void h(@qd.l i2 i2Var, @qd.l KClass<T> route, @qd.l KClass<?> startDestination, @qd.l Map<KType, g3<?>> typeMap, @qd.l Function1<? super i2, Unit> builder) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(route, "route");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        i2 i2Var2 = new i2(i2Var.v(), (KClass) startDestination, (KClass) route, (Map) typeMap);
        builder.invoke(i2Var2);
        i2Var.u(i2Var2);
    }

    public static /* synthetic */ g2 i(u3 u3Var, Object startDestination, KClass kClass, Map typeMap, Function1 builder, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            kClass = null;
        }
        if ((i10 & 4) != 0) {
            typeMap = MapsKt.z();
        }
        Intrinsics.p(u3Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(u3Var, startDestination, kClass, typeMap);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    public static /* synthetic */ g2 j(u3 u3Var, String startDestination, String str, Function1 builder, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        Intrinsics.p(u3Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(u3Var, startDestination, str);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    public static /* synthetic */ g2 k(u3 u3Var, KClass startDestination, KClass kClass, Map typeMap, Function1 builder, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            kClass = null;
        }
        if ((i10 & 4) != 0) {
            typeMap = MapsKt.z();
        }
        Intrinsics.p(u3Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(u3Var, startDestination, kClass, typeMap);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    public static void l(i2 i2Var, Object startDestination, Map typeMap, Function1 builder, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            typeMap = MapsKt.z();
        }
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        Intrinsics.P();
        throw null;
    }

    public static void m(i2 i2Var, KClass kClass, Object obj, Map map, Function1 function1, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            map = MapsKt.z();
        }
        f(i2Var, kClass, obj, map, function1);
    }

    public static void n(i2 i2Var, KClass startDestination, Map typeMap, Function1 builder, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            typeMap = MapsKt.z();
        }
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        Intrinsics.P();
        throw null;
    }

    public static void o(i2 i2Var, KClass kClass, KClass kClass2, Map map, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = MapsKt.z();
        }
        h(i2Var, kClass, kClass2, map, function1);
    }
}