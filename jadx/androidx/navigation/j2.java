package androidx.navigation;

import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"androidx/navigation/k2", "androidx/navigation/l2"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class j2 {
    @Deprecated(message = "Use routes to build your NavGraph instead", replaceWith = @ReplaceWith(expression = "navigation(startDestination = startDestination.toString(), route = id.toString()) { builder.invoke() }", imports = {}))
    @qd.l
    public static final g2 a(@qd.l u3 u3Var, @androidx.annotation.d0 int i10, @androidx.annotation.d0 int i11, @qd.l Function1<? super i2, Unit> function1) {
        return l2.a(u3Var, i10, i11, function1);
    }

    @qd.l
    public static final g2 b(@qd.l u3 u3Var, @qd.l Object obj, @qd.m KClass<?> kClass, @qd.l Map<KType, g3<?>> map, @qd.l Function1<? super i2, Unit> function1) {
        return k2.a(u3Var, obj, kClass, map, function1);
    }

    @qd.l
    public static final g2 c(@qd.l u3 u3Var, @qd.l String str, @qd.m String str2, @qd.l Function1<? super i2, Unit> function1) {
        return k2.b(u3Var, str, str2, function1);
    }

    @qd.l
    public static final g2 d(@qd.l u3 u3Var, @qd.l KClass<?> kClass, @qd.m KClass<?> kClass2, @qd.l Map<KType, g3<?>> map, @qd.l Function1<? super i2, Unit> function1) {
        return k2.c(u3Var, kClass, kClass2, map, function1);
    }

    @Deprecated(message = "Use routes to build your nested NavGraph instead", replaceWith = @ReplaceWith(expression = "navigation(startDestination = startDestination.toString(), route = id.toString()) { builder.invoke() }", imports = {}))
    public static final void e(@qd.l i2 i2Var, @androidx.annotation.d0 int i10, @androidx.annotation.d0 int i11, @qd.l Function1<? super i2, Unit> function1) {
        l2.b(i2Var, i10, i11, function1);
    }

    public static final /* synthetic */ <T> void f(i2 i2Var, Object obj, Map<KType, g3<?>> map, Function1<? super i2, Unit> function1) {
        k2.d(i2Var, obj, map, function1);
        throw null;
    }

    public static final void g(@qd.l i2 i2Var, @qd.l String str, @qd.l String str2, @qd.l Function1<? super i2, Unit> function1) {
        k2.e(i2Var, str, str2, function1);
    }

    public static final <T> void h(@qd.l i2 i2Var, @qd.l KClass<T> kClass, @qd.l Object obj, @qd.l Map<KType, g3<?>> map, @qd.l Function1<? super i2, Unit> function1) {
        k2.f(i2Var, kClass, obj, map, function1);
    }

    public static final /* synthetic */ <T> void i(i2 i2Var, KClass<?> kClass, Map<KType, g3<?>> map, Function1<? super i2, Unit> function1) {
        k2.g(i2Var, kClass, map, function1);
        throw null;
    }

    public static final <T> void j(@qd.l i2 i2Var, @qd.l KClass<T> kClass, @qd.l KClass<?> kClass2, @qd.l Map<KType, g3<?>> map, @qd.l Function1<? super i2, Unit> function1) {
        k2.h(i2Var, kClass, kClass2, map, function1);
    }

    public static /* synthetic */ void o(i2 i2Var, Object obj, Map map, Function1 function1, int i10, Object obj2) {
        k2.l(i2Var, obj, map, function1, i10, obj2);
        throw null;
    }

    public static /* synthetic */ void q(i2 i2Var, KClass kClass, Map map, Function1 function1, int i10, Object obj) {
        k2.n(i2Var, kClass, map, function1, i10, obj);
        throw null;
    }
}