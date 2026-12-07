package androidx.navigation;

import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: ActivityNavigatorDestinationBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"androidx/navigation/j"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class i {
    @Deprecated(message = "Use routes to build your ActivityDestination instead", replaceWith = @ReplaceWith(expression = "activity(route = id.toString()) { builder.invoke() }", imports = {}))
    public static final void a(@qd.l i2 i2Var, @androidx.annotation.d0 int i10, @qd.l Function1<? super h, Unit> function1) {
        j.a(i2Var, i10, function1);
    }

    public static final void b(@qd.l i2 i2Var, @qd.l String str, @qd.l Function1<? super h, Unit> function1) {
        j.b(i2Var, str, function1);
    }

    public static final /* synthetic */ <T> void c(i2 i2Var, Map<KType, g3<?>> map, Function1<? super h, Unit> function1) {
        j.c(i2Var, map, function1);
        throw null;
    }

    public static /* synthetic */ void d(i2 i2Var, Map map, Function1 function1, int i10, Object obj) {
        j.d(i2Var, map, function1, i10, obj);
        throw null;
    }
}