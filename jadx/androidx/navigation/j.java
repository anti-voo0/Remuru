package androidx.navigation;

import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: ActivityNavigatorDestinationBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a:\u0010\b\u001a\u00020\u0005*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0087\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a8\u0010\f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a[\u0010\u0015\u001a\u00020\u0005\"\n\b\u0000\u0010\u000f\u0018\u0001*\u00020\u000e*\u00020\u00002\u001d\b\u0002\u0010\u0014\u001a\u0017\u0012\u0004\u0012\u00020\u0011\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0012¢\u0006\u0002\b\u00130\u00102\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, d2 = {"Landroidx/navigation/i2;", "", "id", "Lkotlin/Function1;", "Landroidx/navigation/h;", "", "Lkotlin/ExtensionFunctionType;", "builder", "a", "(Landroidx/navigation/i2;ILkotlin/jvm/functions/Function1;)V", "", "route", "b", "(Landroidx/navigation/i2;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "T", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "c", "(Landroidx/navigation/i2;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "navigation-runtime_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/ActivityNavigatorDestinationBuilderKt")
@SourceDebugExtension({"SMAP\nActivityNavigatorDestinationBuilder.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityNavigatorDestinationBuilder.android.kt\nandroidx/navigation/ActivityNavigatorDestinationBuilderKt__ActivityNavigatorDestinationBuilder_androidKt\n+ 2 NavigatorProvider.android.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProvider_androidKt\n*L\n1#1,127:1\n115#2:128\n115#2:129\n115#2:130\n*S KotlinDebug\n*F\n+ 1 ActivityNavigatorDestinationBuilder.android.kt\nandroidx/navigation/ActivityNavigatorDestinationBuilderKt__ActivityNavigatorDestinationBuilder_androidKt\n*L\n41#1:128\n50#1:129\n67#1:130\n*E\n"})
final /* synthetic */ class j {
    @Deprecated(message = "Use routes to build your ActivityDestination instead", replaceWith = @ReplaceWith(expression = "activity(route = id.toString()) { builder.invoke() }", imports = {}))
    public static final void a(@qd.l i2 i2Var, @androidx.annotation.d0 int i10, @qd.l Function1<? super h, Unit> builder) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(builder, "builder");
        h hVar = new h((g) i2Var.v().e(g.class), i10);
        builder.invoke(hVar);
        i2Var.u(hVar);
    }

    public static final void b(@qd.l i2 i2Var, @qd.l String route, @qd.l Function1<? super h, Unit> builder) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(route, "route");
        Intrinsics.p(builder, "builder");
        h hVar = new h((g) i2Var.v().e(g.class), route);
        builder.invoke(hVar);
        i2Var.u(hVar);
    }

    public static final <T> void c(i2 i2Var, Map<KType, g3<?>> typeMap, Function1<? super h, Unit> builder) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        Intrinsics.P();
        throw null;
    }

    public static void d(i2 i2Var, Map typeMap, Function1 builder, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            typeMap = MapsKt.z();
        }
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        Intrinsics.P();
        throw null;
    }
}