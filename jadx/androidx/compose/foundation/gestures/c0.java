package androidx.compose.foundation.gestures;

import android.view.ViewConfiguration;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidScrollable.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/node/h;", "Landroidx/compose/foundation/gestures/y3;", "a", "(Landroidx/compose/ui/node/h;)Landroidx/compose/foundation/gestures/y3;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c0 {
    @qd.l
    public static final y3 a(@qd.l androidx.compose.ui.node.h hVar) {
        return new b0(ViewConfiguration.get(androidx.compose.ui.node.l.a(hVar).getContext()));
    }
}