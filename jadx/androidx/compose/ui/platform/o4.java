package androidx.compose.ui.platform;

import android.view.RenderNode;
import kotlin.Metadata;

/* JADX INFO: compiled from: RenderNodeApi23.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/o4;", "", "<init>", "()V", "Landroid/view/RenderNode;", "renderNode", "", "a", "(Landroid/view/RenderNode;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(23)
final class o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final o4 f35576a = new o4();

    private o4() {
    }

    public final void a(@qd.l RenderNode renderNode) {
        renderNode.destroyDisplayListData();
    }
}