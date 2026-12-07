package androidx.navigation;

import android.content.Intent;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"androidx/navigation/c1", "androidx/navigation/d1"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class b1 {
    @qd.l
    public static final y1 a(@qd.l Intent intent) {
        return d1.a(intent);
    }

    @Deprecated(message = "Use routes to create your NavGraph instead", replaceWith = @ReplaceWith(expression = "createGraph(startDestination = startDestination.toString(), route = id.toString()) { builder.invoke() }", imports = {}))
    @qd.l
    public static final g2 b(@qd.l y0 y0Var, @androidx.annotation.d0 int i10, @androidx.annotation.d0 int i11, @qd.l Function1<? super i2, Unit> function1) {
        return d1.b(y0Var, i10, i11, function1);
    }

    @qd.l
    public static final g2 c(@qd.l y0 y0Var, @qd.l Object obj, @qd.m KClass<?> kClass, @qd.l Map<KType, g3<?>> map, @qd.l Function1<? super i2, Unit> function1) {
        return c1.a(y0Var, obj, kClass, map, function1);
    }

    @qd.l
    public static final g2 d(@qd.l y0 y0Var, @qd.l String str, @qd.m String str2, @qd.l Function1<? super i2, Unit> function1) {
        return c1.b(y0Var, str, str2, function1);
    }

    @qd.l
    public static final g2 e(@qd.l y0 y0Var, @qd.l KClass<?> kClass, @qd.m KClass<?> kClass2, @qd.l Map<KType, g3<?>> map, @qd.l Function1<? super i2, Unit> function1) {
        return c1.c(y0Var, kClass, kClass2, map, function1);
    }
}