package androidx.compose.ui.graphics.layer.view;

import android.graphics.Rect;
import android.view.HardwareCanvas;
import android.view.RenderNode;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: PlaceholderHardwareCanvas.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/graphics/layer/view/a;", "Landroid/view/HardwareCanvas;", "<init>", "()V", "Landroid/view/RenderNode;", "renderNode", "Landroid/graphics/Rect;", "dirty", "", "flags", "drawRenderNode", "(Landroid/view/RenderNode;Landroid/graphics/Rect;I)I", "", "isHardwareAccelerated", "()Z", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class a extends HardwareCanvas {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f32744a = 8;

    public int drawRenderNode(@l RenderNode renderNode, @l Rect rect, int i10) {
        return 0;
    }

    public boolean isHardwareAccelerated() {
        return true;
    }
}