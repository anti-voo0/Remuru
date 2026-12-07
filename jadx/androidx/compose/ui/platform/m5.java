package androidx.compose.ui.platform;

import android.view.View;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewLayer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Landroidx/compose/ui/platform/m5;", "", "<init>", "()V", "Landroid/view/View;", "view", "", "target", "", "a", "(Landroid/view/View;I)V", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(28)
final class m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final m5 f35486a = new m5();

    private m5() {
    }

    public final void a(@qd.l View view, int i10) {
        androidx.compose.ui.graphics.layer.y0.a(view, i10);
    }

    public final void b(@qd.l View view, int i10) {
        androidx.compose.ui.graphics.layer.w0.a(view, i10);
    }
}