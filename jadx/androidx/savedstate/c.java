package androidx.savedstate;

import android.os.Bundle;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"androidx/savedstate/d", "androidx/savedstate/e"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class c {
    public static final <T> T a(@qd.l Bundle bundle, @qd.l Function1<? super f, ? extends T> function1) {
        return (T) d.a(bundle, function1);
    }

    @qd.l
    public static final Bundle b(@qd.l Bundle bundle, @qd.l Function1<? super n, Unit> function1) {
        return e.a(bundle, function1);
    }

    @qd.l
    public static final Bundle c(@qd.l Map<String, ? extends Object> map, @qd.l Function1<? super n, Unit> function1) {
        return e.b(map, function1);
    }

    public static final <T> T f(@qd.l Bundle bundle, @qd.l Function1<? super n, ? extends T> function1) {
        return (T) d.b(bundle, function1);
    }
}