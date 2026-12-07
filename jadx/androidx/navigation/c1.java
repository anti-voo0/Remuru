package androidx.navigation;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: NavController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u001aD\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001ak\u0010\u0012\u001a\u00020\t*\u00020\u00002\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\f2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\u001d\b\u0002\u0010\u0011\u001a\u0017\u0012\u0004\u0012\u00020\u000e\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u00100\r2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001ag\u0010\u0015\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00142\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\u001d\b\u0002\u0010\u0011\u001a\u0017\u0012\u0004\u0012\u00020\u000e\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000f¢\u0006\u0002\b\u00100\r2\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, d2 = {"Landroidx/navigation/y0;", "", "startDestination", "route", "Lkotlin/Function1;", "Landroidx/navigation/i2;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Landroidx/navigation/g2;", "b", "(Landroidx/navigation/y0;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/g2;", "Lkotlin/reflect/KClass;", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "c", "(Landroidx/navigation/y0;Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/g2;", "", "a", "(Landroidx/navigation/y0;Ljava/lang/Object;Lkotlin/reflect/KClass;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/g2;", "navigation-runtime_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/NavControllerKt")
@SourceDebugExtension({"SMAP\nNavController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavController.kt\nandroidx/navigation/NavControllerKt__NavControllerKt\n+ 2 NavGraphBuilder.kt\nandroidx/navigation/NavGraphBuilderKt__NavGraphBuilderKt\n*L\n1#1,693:1\n40#2:694\n58#2:695\n76#2:696\n*S KotlinDebug\n*F\n+ 1 NavController.kt\nandroidx/navigation/NavControllerKt__NavControllerKt\n*L\n658#1:694\n675#1:695\n692#1:696\n*E\n"})
final /* synthetic */ class c1 {
    @qd.l
    public static final g2 a(@qd.l y0 y0Var, @qd.l Object startDestination, @qd.m KClass<?> kClass, @qd.l Map<KType, g3<?>> typeMap, @qd.l Function1<? super i2, Unit> builder) {
        Intrinsics.p(y0Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(y0Var.P(), startDestination, kClass, typeMap);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    @qd.l
    public static final g2 b(@qd.l y0 y0Var, @qd.l String startDestination, @qd.m String str, @qd.l Function1<? super i2, Unit> builder) {
        Intrinsics.p(y0Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(y0Var.P(), startDestination, str);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    @qd.l
    public static final g2 c(@qd.l y0 y0Var, @qd.l KClass<?> startDestination, @qd.m KClass<?> kClass, @qd.l Map<KType, g3<?>> typeMap, @qd.l Function1<? super i2, Unit> builder) {
        Intrinsics.p(y0Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(y0Var.P(), startDestination, kClass, typeMap);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    public static /* synthetic */ g2 d(y0 y0Var, Object startDestination, KClass kClass, Map typeMap, Function1 builder, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            kClass = null;
        }
        if ((i10 & 4) != 0) {
            typeMap = MapsKt.z();
        }
        Intrinsics.p(y0Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(y0Var.P(), startDestination, (KClass<?>) kClass, (Map<KType, g3<?>>) typeMap);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    public static /* synthetic */ g2 e(y0 y0Var, String startDestination, String str, Function1 builder, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        Intrinsics.p(y0Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(y0Var.P(), startDestination, str);
        builder.invoke(i2Var);
        return i2Var.d();
    }

    public static /* synthetic */ g2 f(y0 y0Var, KClass startDestination, KClass kClass, Map typeMap, Function1 builder, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            kClass = null;
        }
        if ((i10 & 4) != 0) {
            typeMap = MapsKt.z();
        }
        Intrinsics.p(y0Var, "<this>");
        Intrinsics.p(startDestination, "startDestination");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        i2 i2Var = new i2(y0Var.P(), (KClass<?>) startDestination, (KClass<?>) kClass, (Map<KType, g3<?>>) typeMap);
        builder.invoke(i2Var);
        return i2Var.d();
    }
}