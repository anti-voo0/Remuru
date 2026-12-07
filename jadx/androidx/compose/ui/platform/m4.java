package androidx.compose.ui.platform;

import android.graphics.RenderNode;
import kotlin.Metadata;

/* JADX INFO: compiled from: RenderNodeApi29.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/m4;", "", "<init>", "()V", "Landroid/graphics/RenderNode;", "renderNode", "Landroidx/compose/ui/graphics/x4;", "target", "", "a", "(Landroid/graphics/RenderNode;Landroidx/compose/ui/graphics/x4;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(31)
final class m4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final m4 f35485a = new m4();

    private m4() {
    }

    public final void a(@qd.l RenderNode renderNode, @qd.m androidx.compose.ui.graphics.x4 x4Var) {
        androidx.compose.ui.graphics.layer.p0.a(renderNode, x4Var != null ? x4Var.a() : null);
    }
}