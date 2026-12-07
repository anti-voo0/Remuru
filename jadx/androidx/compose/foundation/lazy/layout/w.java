package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.u3;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyLayoutBeyondBoundsModifierLocal.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a3\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/lazy/layout/z;", "state", "Landroidx/compose/foundation/lazy/layout/u;", "beyondBoundsInfo", "", "reverseLayout", "Landroidx/compose/foundation/gestures/u3;", "orientation", "b", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/layout/z;Landroidx/compose/foundation/lazy/layout/u;ZLandroidx/compose/foundation/gestures/u3;)Landroidx/compose/ui/g0;", "", "c", "()Ljava/lang/Void;", "", "a", "I", "BeyondBoundsViewportFactor", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f11679a = 2;

    public static final /* synthetic */ Void a() {
        c();
        throw null;
    }

    @qd.l
    public static final androidx.compose.ui.g0 b(@qd.l androidx.compose.ui.g0 g0Var, @qd.l z zVar, @qd.l u uVar, boolean z10, @qd.l u3 u3Var) {
        return g0Var.w3(new v(zVar, uVar, z10, u3Var));
    }

    private static final Void c() {
        throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
    }
}