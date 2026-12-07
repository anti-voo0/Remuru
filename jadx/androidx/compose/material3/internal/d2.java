package androidx.compose.material3.internal;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DraggableAnchors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001ay\u0010\u0010\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u00042H\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u0006H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\u00128\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013¨\u0006\u0015"}, d2 = {"T", "Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/gestures/y;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/v;", "Lkotlin/ParameterName;", "name", "size", "Landroidx/compose/ui/unit/c;", "constraints", "Lkotlin/Pair;", "Landroidx/compose/foundation/gestures/p2;", "anchors", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/y;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;", "", "Ljava/lang/String;", "ConfirmValueChangeDeprecated", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f23175a = "confirmValueChange is deprecated without replacement. Rather than relying on a callback to veto state changes, the anchor set should not include disallowed anchors. See androidx.compose.foundation.samples.AnchoredDraggableDynamicAnchorsSample for an example of using dynamic anchors over confirmValueChange.";

    @a9
    @qd.l
    public static final <T> androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.foundation.gestures.y<T> yVar, @qd.l androidx.compose.foundation.gestures.u3 u3Var, @qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.c, ? extends Pair<? extends androidx.compose.foundation.gestures.p2<T>, ? extends T>> function2) {
        return g0Var.w3(new c2(yVar, function2, u3Var));
    }
}