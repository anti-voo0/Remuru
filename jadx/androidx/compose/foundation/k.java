package androidx.compose.foundation;

import android.graphics.Rect;
import android.view.SurfaceHolder;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidExternalSurface.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u000bR\"\u0010\u0019\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/k;", "Landroidx/compose/foundation/b0;", "Landroid/view/SurfaceHolder$Callback;", "Lkotlinx/coroutines/r0;", "scope", "<init>", "(Lkotlinx/coroutines/r0;)V", "Landroid/view/SurfaceHolder;", "holder", "", "surfaceCreated", "(Landroid/view/SurfaceHolder;)V", "", "format", "width", "height", "surfaceChanged", "(Landroid/view/SurfaceHolder;III)V", "surfaceDestroyed", "f", "I", "k", "()I", "m", "(I)V", "lastWidth", "g", "j", "l", "lastHeight", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class k extends b0 implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9683g;

    public k(@qd.l kotlinx.coroutines.r0 r0Var) {
        super(r0Var);
        this.f9682f = -1;
        this.f9683g = -1;
    }

    public final int j() {
        return this.f9683g;
    }

    public final int k() {
        return this.f9682f;
    }

    public final void l(int i10) {
        this.f9683g = i10;
    }

    public final void m(int i10) {
        this.f9682f = i10;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(@qd.l SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        if (this.f9682f == i11 && this.f9683g == i12) {
            return;
        }
        this.f9682f = i11;
        this.f9683g = i12;
        f(surfaceHolder.getSurface(), i11, i12);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(@qd.l SurfaceHolder surfaceHolder) {
        Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
        this.f9682f = surfaceFrame.width();
        this.f9683g = surfaceFrame.height();
        g(surfaceHolder.getSurface(), this.f9682f, this.f9683g);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(@qd.l SurfaceHolder surfaceHolder) {
        h(surfaceHolder.getSurface());
    }
}