package androidx.compose.foundation;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidExternalSurface.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010#\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/foundation/i;", "Landroidx/compose/foundation/b0;", "Landroid/view/TextureView$SurfaceTextureListener;", "Lkotlinx/coroutines/r0;", "scope", "<init>", "(Lkotlinx/coroutines/r0;)V", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "", "width", "height", "", "onSurfaceTextureAvailable", "(Landroid/graphics/SurfaceTexture;II)V", "onSurfaceTextureSizeChanged", "", "onSurfaceTextureDestroyed", "(Landroid/graphics/SurfaceTexture;)Z", "surface", "onSurfaceTextureUpdated", "(Landroid/graphics/SurfaceTexture;)V", "Landroidx/compose/ui/unit/v;", "f", "J", "k", "()J", "l", "(J)V", "surfaceSize", "Landroid/graphics/Matrix;", "g", "Landroid/graphics/Matrix;", "j", "()Landroid/graphics/Matrix;", "matrix", "Landroid/view/Surface;", "h", "Landroid/view/Surface;", "surfaceTextureSurface", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidExternalSurface.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidExternalSurface.android.kt\nandroidx/compose/foundation/AndroidEmbeddedExternalSurfaceState\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,456:1\n54#2:457\n59#2:459\n54#2:461\n59#2:463\n85#3:458\n90#3:460\n85#3:462\n90#3:464\n*S KotlinDebug\n*F\n+ 1 AndroidExternalSurface.android.kt\nandroidx/compose/foundation/AndroidEmbeddedExternalSurfaceState\n*L\n330#1:457\n331#1:459\n350#1:461\n351#1:463\n330#1:458\n331#1:460\n350#1:462\n351#1:464\n*E\n"})
final class i extends b0 implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f9552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Matrix f9553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private Surface f9554h;

    public i(@qd.l kotlinx.coroutines.r0 r0Var) {
        super(r0Var);
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f9552f = androidx.compose.ui.unit.v.f37267c;
        this.f9553g = new Matrix();
    }

    @qd.l
    public final Matrix j() {
        return this.f9553g;
    }

    public final long k() {
        return this.f9552f;
    }

    public final void l(long j10) {
        this.f9552f = j10;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(@qd.l SurfaceTexture surfaceTexture, int i10, int i11) {
        if (!h.a(androidx.compose.ui.unit.v.f37266b, this.f9552f)) {
            long j10 = this.f9552f;
            int i12 = (int) (j10 >> 32);
            i11 = (int) (j10 & 4294967295L);
            surfaceTexture.setDefaultBufferSize(i12, i11);
            i10 = i12;
        }
        Surface surface = new Surface(surfaceTexture);
        this.f9554h = surface;
        g(surface, i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(@qd.l SurfaceTexture surfaceTexture) {
        Surface surface = this.f9554h;
        Intrinsics.m(surface);
        h(surface);
        this.f9554h = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(@qd.l SurfaceTexture surfaceTexture, int i10, int i11) {
        if (!h.a(androidx.compose.ui.unit.v.f37266b, this.f9552f)) {
            long j10 = this.f9552f;
            int i12 = (int) (j10 >> 32);
            i11 = (int) (j10 & 4294967295L);
            surfaceTexture.setDefaultBufferSize(i12, i11);
            i10 = i12;
        }
        Surface surface = this.f9554h;
        Intrinsics.m(surface);
        f(surface, i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(@qd.l SurfaceTexture surfaceTexture) {
    }
}