package androidx.navigation;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: NavDeepLinkDslBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"androidx/navigation/x1"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class w1 {
    public static final /* synthetic */ <T> q1 a(String str, Map<KType, g3<?>> map, Function1<? super v1, Unit> function1) {
        x1.a(str, map, function1);
        throw null;
    }

    @qd.l
    public static final q1 b(@qd.l Function1<? super v1, Unit> function1) {
        return x1.b(function1);
    }

    @JvmOverloads
    @qd.l
    public static final <T> q1 c(@qd.l KClass<T> kClass, @qd.l String str, @qd.l Map<KType, g3<?>> map, @qd.l Function1<? super v1, Unit> function1) {
        return x1.c(kClass, str, map, function1);
    }

    @JvmOverloads
    @qd.l
    public static final <T> q1 d(@qd.l KClass<T> kClass, @qd.l String str, @qd.l Function1<? super v1, Unit> function1) {
        return x1.d(kClass, str, function1);
    }

    public static /* synthetic */ q1 e(String str, Map map, Function1 function1, int i10, Object obj) {
        x1.e(str, map, function1, i10, obj);
        throw null;
    }
}