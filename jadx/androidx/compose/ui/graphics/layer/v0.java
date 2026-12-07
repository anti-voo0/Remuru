package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.view.Surface;
import kotlin.Metadata;

/* JADX INFO: compiled from: LayerSnapshot.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/layer/v0;", "", "<init>", "()V", "Landroid/view/Surface;", "surface", "Landroid/graphics/Canvas;", "a", "(Landroid/view/Surface;)Landroid/graphics/Canvas;", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(23)
final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final v0 f32740a = new v0();

    private v0() {
    }

    @qd.l
    public final Canvas a(@qd.l Surface surface) {
        return surface.lockHardwareCanvas();
    }
}