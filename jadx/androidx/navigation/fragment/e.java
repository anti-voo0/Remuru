package androidx.navigation.fragment;

import androidx.annotation.d0;
import androidx.navigation.g3;
import androidx.navigation.i2;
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

/* JADX INFO: compiled from: DialogFragmentNavigatorDestinationBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a*\u0010\u0006\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\u0087\b¢\u0006\u0004\b\u0006\u0010\u0007\u001aF\u0010\f\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0002\b\nH\u0087\bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a(\u0010\u0010\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011\u001aD\u0010\u0012\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0002\b\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001aK\u0010\u001b\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0015\u0018\u0001*\u00020\u0014*\u00020\u00022\u001d\b\u0002\u0010\u001a\u001a\u0017\u0012\u0004\u0012\u00020\u0017\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0018¢\u0006\u0002\b\u00190\u0016H\u0086\b¢\u0006\u0004\b\u001b\u0010\u001c\u001ag\u0010\u001d\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0015\u0018\u0001*\u00020\u0014*\u00020\u00022\u001d\b\u0002\u0010\u001a\u001a\u0017\u0012\u0004\u0012\u00020\u0017\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0018¢\u0006\u0002\b\u00190\u00162\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b¢\u0006\u0002\b\nH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f"}, d2 = {"Landroidx/fragment/app/o;", "F", "Landroidx/navigation/i2;", "", "id", "", "a", "(Landroidx/navigation/i2;I)V", "Lkotlin/Function1;", "Landroidx/navigation/fragment/d;", "Lkotlin/ExtensionFunctionType;", "builder", "b", "(Landroidx/navigation/i2;ILkotlin/jvm/functions/Function1;)V", "", "route", "c", "(Landroidx/navigation/i2;Ljava/lang/String;)V", "d", "(Landroidx/navigation/i2;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "T", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "e", "(Landroidx/navigation/i2;Ljava/util/Map;)V", "f", "(Landroidx/navigation/i2;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "navigation-fragment_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDialogFragmentNavigatorDestinationBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogFragmentNavigatorDestinationBuilder.kt\nandroidx/navigation/fragment/DialogFragmentNavigatorDestinationBuilderKt\n+ 2 NavigatorProvider.android.kt\nandroidx/navigation/NavigatorProviderKt__NavigatorProvider_androidKt\n*L\n1#1,197:1\n57#1,3:198\n60#1,5:202\n84#1,3:208\n87#1,5:212\n116#1,3:218\n120#1,5:222\n116#1,9:227\n115#2:201\n115#2:207\n115#2:211\n115#2:217\n115#2:221\n115#2:236\n*S KotlinDebug\n*F\n+ 1 DialogFragmentNavigatorDestinationBuilder.kt\nandroidx/navigation/fragment/DialogFragmentNavigatorDestinationBuilderKt\n*L\n40#1:198,3\n40#1:202,5\n72#1:208,3\n72#1:212,5\n102#1:218,3\n102#1:222,5\n102#1:227,9\n40#1:201\n59#1:207\n72#1:211\n86#1:217\n102#1:221\n118#1:236\n*E\n"})
public final class e {
    @Deprecated(message = "Use routes to create your DialogFragmentDestination instead", replaceWith = @ReplaceWith(expression = "dialog<F>(route = id.toString())", imports = {}))
    public static final <F extends androidx.fragment.app.o> void a(i2 i2Var, @d0 int i10) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.P();
        throw null;
    }

    @Deprecated(message = "Use routes to create your DialogFragmentDestination instead", replaceWith = @ReplaceWith(expression = "dialog<F>(route = id.toString()) { builder.invoke() }", imports = {}))
    public static final <F extends androidx.fragment.app.o> void b(i2 i2Var, @d0 int i10, Function1<? super d, Unit> builder) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(builder, "builder");
        Intrinsics.P();
        throw null;
    }

    public static final <F extends androidx.fragment.app.o> void c(i2 i2Var, String route) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(route, "route");
        Intrinsics.P();
        throw null;
    }

    public static final <F extends androidx.fragment.app.o> void d(i2 i2Var, String route, Function1<? super d, Unit> builder) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(route, "route");
        Intrinsics.p(builder, "builder");
        Intrinsics.P();
        throw null;
    }

    public static final <F extends androidx.fragment.app.o, T> void e(i2 i2Var, Map<KType, g3<?>> typeMap) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.P();
        throw null;
    }

    public static final <F extends androidx.fragment.app.o, T> void f(i2 i2Var, Map<KType, g3<?>> typeMap, Function1<? super d, Unit> builder) {
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(builder, "builder");
        Intrinsics.P();
        throw null;
    }

    public static void g(i2 i2Var, Map typeMap, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            typeMap = MapsKt.z();
        }
        Intrinsics.p(i2Var, "<this>");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.P();
        throw null;
    }

    public static void h(i2 i2Var, Map typeMap, Function1 builder, int i10, Object obj) {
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