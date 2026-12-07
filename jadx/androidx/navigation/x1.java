package androidx.navigation;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: NavDeepLinkDslBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a&\u0010\u0006\u001a\u00020\u00052\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001aa\u0010\u0011\u001a\u00020\u0005\"\n\b\u0000\u0010\t\u0018\u0001*\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u001d\b\u0002\u0010\u0010\u001a\u0017\u0012\u0004\u0012\u00020\r\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000e¢\u0006\u0002\b\u000f0\f2\u0019\b\n\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001ag\u0010\u0015\u001a\u00020\u0005\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\u000b\u001a\u00020\n2\u001d\b\u0002\u0010\u0010\u001a\u0017\u0012\u0004\u0012\u00020\r\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u000e¢\u0006\u0002\b\u000f0\f2\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0002\b\u0003H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0017"}, d2 = {"Lkotlin/Function1;", "Landroidx/navigation/v1;", "", "Lkotlin/ExtensionFunctionType;", "deepLinkBuilder", "Landroidx/navigation/q1;", "b", "(Lkotlin/jvm/functions/Function1;)Landroidx/navigation/q1;", "", "T", "", "basePath", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "a", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/q1;", "Lkotlin/reflect/KClass;", "route", "c", "(Lkotlin/reflect/KClass;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/navigation/q1;", "navigation-common_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/navigation/NavDeepLinkDslBuilderKt")
final /* synthetic */ class x1 {

    /* JADX INFO: compiled from: NavDeepLinkDslBuilder.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class a implements Function1<v1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f59381a = new a();

        public final void d(v1 v1Var) {
            Intrinsics.p(v1Var, "<this>");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(v1 v1Var) {
            d(v1Var);
            return Unit.f107790a;
        }
    }

    public static final <T> q1 a(String basePath, Map<KType, g3<?>> typeMap, Function1<? super v1, Unit> deepLinkBuilder) {
        Intrinsics.p(basePath, "basePath");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(deepLinkBuilder, "deepLinkBuilder");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final q1 b(@qd.l Function1<? super v1, Unit> deepLinkBuilder) {
        Intrinsics.p(deepLinkBuilder, "deepLinkBuilder");
        v1 v1Var = new v1();
        deepLinkBuilder.invoke(v1Var);
        return v1Var.a();
    }

    @JvmOverloads
    @qd.l
    public static final <T> q1 c(@qd.l KClass<T> route, @qd.l String basePath, @qd.l Map<KType, g3<?>> typeMap, @qd.l Function1<? super v1, Unit> deepLinkBuilder) {
        Intrinsics.p(route, "route");
        Intrinsics.p(basePath, "basePath");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(deepLinkBuilder, "deepLinkBuilder");
        v1 v1Var = new v1(basePath, route, typeMap);
        deepLinkBuilder.invoke(v1Var);
        return v1Var.a();
    }

    @JvmOverloads
    @qd.l
    public static final <T> q1 d(@qd.l KClass<T> route, @qd.l String basePath, @qd.l Function1<? super v1, Unit> deepLinkBuilder) {
        Intrinsics.p(route, "route");
        Intrinsics.p(basePath, "basePath");
        Intrinsics.p(deepLinkBuilder, "deepLinkBuilder");
        return f(route, basePath, null, deepLinkBuilder, 4, null);
    }

    public static q1 e(String basePath, Map typeMap, Function1 deepLinkBuilder, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            typeMap = MapsKt.z();
        }
        if ((i10 & 4) != 0) {
            deepLinkBuilder = a.f59381a;
        }
        Intrinsics.p(basePath, "basePath");
        Intrinsics.p(typeMap, "typeMap");
        Intrinsics.p(deepLinkBuilder, "deepLinkBuilder");
        Intrinsics.P();
        throw null;
    }

    public static q1 f(KClass kClass, String str, Map map, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            map = MapsKt.z();
        }
        return c(kClass, str, map, function1);
    }
}