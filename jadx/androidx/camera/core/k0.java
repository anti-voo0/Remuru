package androidx.camera.core;

import android.graphics.Bitmap;
import androidx.camera.core.u1;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageCaptureExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00010\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/camera/core/k0;", "Landroidx/camera/core/u1$k;", "delegate", "<init>", "(Landroidx/camera/core/u1$k;)V", "", "f", "()V", "b", "", "progress", "a", "(I)V", "Landroid/graphics/Bitmap;", "bitmap", "c", "(Landroid/graphics/Bitmap;)V", "Landroidx/camera/core/u1$m;", "outputFileResults", "e", "(Landroidx/camera/core/u1$m;)V", "Landroidx/camera/core/ImageCaptureException;", "exception", "d", "(Landroidx/camera/core/ImageCaptureException;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/atomic/AtomicReference;", "_delegate", "g", "()Landroidx/camera/core/u1$k;", "camera-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class k0 implements u1.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AtomicReference<u1.k> f5097a;

    public k0(@qd.l u1.k delegate) {
        Intrinsics.p(delegate, "delegate");
        this.f5097a = new AtomicReference<>(delegate);
    }

    private final u1.k g() {
        return this.f5097a.get();
    }

    @Override // androidx.camera.core.u1.k
    public void a(int i10) {
        u1.k kVarG = g();
        if (kVarG != null) {
            kVarG.a(i10);
        }
    }

    @Override // androidx.camera.core.u1.k
    public void b() {
        u1.k kVarG = g();
        if (kVarG != null) {
            kVarG.b();
        }
    }

    @Override // androidx.camera.core.u1.k
    public void c(@qd.l Bitmap bitmap) {
        Intrinsics.p(bitmap, "bitmap");
        u1.k kVarG = g();
        if (kVarG != null) {
            kVarG.c(bitmap);
        }
    }

    @Override // androidx.camera.core.u1.k
    public void d(@qd.l ImageCaptureException exception) {
        Intrinsics.p(exception, "exception");
        u1.k kVarG = g();
        if (kVarG != null) {
            kVarG.d(exception);
        }
    }

    @Override // androidx.camera.core.u1.k
    public void e(@qd.l u1.m outputFileResults) {
        Intrinsics.p(outputFileResults, "outputFileResults");
        u1.k kVarG = g();
        if (kVarG != null) {
            kVarG.e(outputFileResults);
        }
    }

    public final void f() {
        this.f5097a.set(null);
    }
}