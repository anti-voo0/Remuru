package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.text.k9;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.b0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: HandwritingDetector.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function0;", "", "callback", "a", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e {
    @qd.l
    public static final g0 a(@qd.l g0 g0Var, @qd.l Function0<Unit> function0) {
        return m.a() ? b0.c(g0Var, k9.a(), false, k.a()).w3(new a(function0)) : g0Var;
    }
}