package androidx.compose.ui.platform;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidComposeView.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/platform/d0;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/compose/ui/input/pointer/a0;", "icon", "Landroid/view/PointerIcon;", "b", "(Landroid/content/Context;Landroidx/compose/ui/input/pointer/a0;)Landroid/view/PointerIcon;", "Landroid/view/View;", "view", "", "a", "(Landroid/view/View;Landroidx/compose/ui/input/pointer/a0;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(24)
final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final d0 f35225a = new d0();

    private d0() {
    }

    @androidx.annotation.u
    @androidx.annotation.x0(24)
    public final void a(@qd.l View view, @qd.m androidx.compose.ui.input.pointer.a0 a0Var) {
        PointerIcon pointerIconB = b(view.getContext(), a0Var);
        if (Intrinsics.g(view.getPointerIcon(), pointerIconB)) {
            return;
        }
        view.setPointerIcon(pointerIconB);
    }

    @qd.l
    @androidx.annotation.x0(24)
    public final PointerIcon b(@qd.l Context context, @qd.m androidx.compose.ui.input.pointer.a0 a0Var) {
        return a0Var instanceof androidx.compose.ui.input.pointer.a ? ((androidx.compose.ui.input.pointer.a) a0Var).a() : a0Var instanceof androidx.compose.ui.input.pointer.b ? PointerIcon.getSystemIcon(context, ((androidx.compose.ui.input.pointer.b) a0Var).a()) : PointerIcon.getSystemIcon(context, 1000);
    }
}