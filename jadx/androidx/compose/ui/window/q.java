package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.x0;
import androidx.compose.foundation.t2;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: AndroidPopup.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0013\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/window/q;", "Landroidx/compose/ui/window/u;", "<init>", "()V", "Landroid/view/View;", "composeView", "", "width", "height", "", "b", "(Landroid/view/View;II)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@x0(29)
class q extends u {
    @Override // androidx.compose.ui.window.u, androidx.compose.ui.window.p
    public void b(@qd.l View view, int i10, int i11) {
        t2.a(view, CollectionsKt.U(new Rect(0, 0, i10, i11)));
    }
}