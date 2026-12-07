package androidx.compose.ui.graphics;

import android.graphics.Paint;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidPaint.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/y5;", "", "<init>", "()V", "Landroid/graphics/Paint;", "paint", "Landroidx/compose/ui/graphics/n1;", "mode", "", "a", "(Landroid/graphics/Paint;I)V", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(29)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final y5 f33492a = new y5();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f33493b = 0;

    private y5() {
    }

    public final void a(@qd.l Paint paint, int i10) {
        paint.setBlendMode(f0.b(i10));
    }
}