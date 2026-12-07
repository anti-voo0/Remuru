package androidx.compose.ui.platform;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidComposeView.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/platform/x;", "", "<init>", "()V", "Landroid/view/View;", "view", "Landroidx/compose/ui/draganddrop/l;", "transferData", "Landroidx/compose/ui/draganddrop/b;", "dragShadowBuilder", "", "a", "(Landroid/view/View;Landroidx/compose/ui/draganddrop/l;Landroidx/compose/ui/draganddrop/b;)Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(24)
final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final x f35753a = new x();

    private x() {
    }

    @androidx.annotation.u
    @androidx.annotation.x0(24)
    public final boolean a(@qd.l View view, @qd.l androidx.compose.ui.draganddrop.l lVar, @qd.l androidx.compose.ui.draganddrop.b bVar) {
        return view.startDragAndDrop(lVar.a(), bVar, lVar.c(), lVar.b());
    }
}