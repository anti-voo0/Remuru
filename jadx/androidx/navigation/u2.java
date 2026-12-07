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
@Metadata(d1 = {"androidx/navigation/v2", "androidx/navigation/w2"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class u2 {
    @Deprecated(message = "Use routes to create your NavGraph instead", replaceWith = @ReplaceWith(expression = "createGraph(startDestination = startDestination.toString(), route = id.toString()) { builder.invoke() }", imports = {}))
    @qd.l
    public static final g2 a(@qd.l s2 s2Var, @androidx.annotation.d0 int i10, @androidx.annotation.d0 int i11, @qd.l Function1<? super i2, Unit> function1) {
        return w2.a(s2Var, i10, i11, function1);
    }

    @qd.l
    public static final g2 b(@qd.l s2 s2Var, @qd.l Object obj, @qd.m KClass<?> kClass, @qd.l Map<KType, g3<?>> map, @qd.l Function1<? super i2, Unit> function1) {
        return v2.a(s2Var, obj, kClass, map, function1);
    }

    @qd.l
    public static final g2 c(@qd.l s2 s2Var, @qd.l String str, @qd.m String str2, @qd.l Function1<? super i2, Unit> function1) {
        return v2.b(s2Var, str, str2, function1);
    }

    @qd.l
    public static final g2 d(@qd.l s2 s2Var, @qd.l KClass<?> kClass, @qd.m KClass<?> kClass2, @qd.l Map<KType, g3<?>> map, @qd.l Function1<? super i2, Unit> function1) {
        return v2.c(s2Var, kClass, kClass2, map, function1);
    }
}