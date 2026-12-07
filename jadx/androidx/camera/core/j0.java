package androidx.camera.core;

import android.graphics.Bitmap;
import androidx.camera.core.u1;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageCaptureExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00010\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/camera/core/j0;", "Landroidx/camera/core/u1$j;", "delegate", "<init>", "(Landroidx/camera/core/u1$j;)V", "", "f", "()V", "b", "", "progress", "a", "(I)V", "Landroid/graphics/Bitmap;", "bitmap", "e", "(Landroid/graphics/Bitmap;)V", "Landroidx/camera/core/c2;", "imageProxy", "c", "(Landroidx/camera/core/c2;)V", "Landroidx/camera/core/ImageCaptureException;", "exception", "d", "(Landroidx/camera/core/ImageCaptureException;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/atomic/AtomicReference;", "_delegate", "g", "()Landroidx/camera/core/u1$j;", "camera-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class j0 extends u1.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AtomicReference<u1.j> f5084a;

    public j0(@qd.l u1.j delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f5084a = new AtomicReference<>(delegate);
    }

    private final u1.j g() {
        return this.f5084a.get();
    }

    @Override // androidx.camera.core.u1.j
    public void a(int i10) {
        u1.j jVarG = g();
        if (jVarG != null) {
            jVarG.a(i10);
        }
    }

    @Override // androidx.camera.core.u1.j
    public void b() {
        u1.j jVarG = g();
        if (jVarG != null) {
            jVarG.b();
        }
    }

    @Override // androidx.camera.core.u1.j
    public void c(@qd.l c2 imageProxy) {
        Intrinsics.p(imageProxy, "imageProxy");
        u1.j jVarG = g();
        if (jVarG != null) {
            jVarG.c(imageProxy);
        }
    }

    @Override // androidx.camera.core.u1.j
    public void d(@qd.l ImageCaptureException exception) {
        Intrinsics.p(exception, "exception");
        u1.j jVarG = g();
        if (jVarG != null) {
            jVarG.d(exception);
        }
    }

    @Override // androidx.camera.core.u1.j
    public void e(@qd.l Bitmap bitmap) {
        Intrinsics.p(bitmap, "bitmap");
        u1.j jVarG = g();
        if (jVarG != null) {
            jVarG.e(bitmap);
        }
    }

    public final void f() {
        this.f5084a.set(null);
    }
}