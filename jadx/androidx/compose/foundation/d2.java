package androidx.compose.foundation;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ClipScrollableContainer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\t\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/gestures/u3;", "orientation", "a", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/u3;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "F", "b", "()F", "MaxSupportedElevation", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClipScrollableContainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipScrollableContainer.kt\nandroidx/compose/foundation/ClipScrollableContainerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,99:1\n118#2:100\n*S KotlinDebug\n*F\n+ 1 ClipScrollableContainer.kt\nandroidx/compose/foundation/ClipScrollableContainerKt\n*L\n62#1:100\n*E\n"})
public final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f8070a = 30;

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.foundation.gestures.u3 u3Var) {
        return g0Var.w3(u3Var == androidx.compose.foundation.gestures.u3.Vertical ? androidx.compose.ui.draw.l.a(androidx.compose.ui.g0.O, b7.f7837b) : androidx.compose.ui.draw.l.a(androidx.compose.ui.g0.O, o3.f12289b));
    }

    public static final float b() {
        return f8070a;
    }
}