package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidImageBitmap.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JG\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\f\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0018R\u0014\u0010 \u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/ui/graphics/q0;", "Landroidx/compose/ui/graphics/l3;", "Landroid/graphics/Bitmap;", "bitmap", "<init>", "(Landroid/graphics/Bitmap;)V", "", "buffer", "", "startX", "startY", "width", "height", "bufferOffset", "stride", "", "a", "([IIIIIII)V", "b", "()V", "Landroid/graphics/Bitmap;", "g", "()Landroid/graphics/Bitmap;", "getWidth", "()I", "getHeight", "Landroidx/compose/ui/graphics/m3;", "d", "config", "Landroidx/compose/ui/graphics/colorspace/c;", "f", "()Landroidx/compose/ui/graphics/colorspace/c;", "colorSpace", "", "c", "()Z", "hasAlpha", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidImageBitmap.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidImageBitmap.android.kt\nandroidx/compose/ui/graphics/AndroidImageBitmap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,199:1\n1#2:200\n*E\n"})
public final class q0 implements l3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f32858c = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Bitmap f32859b;

    public q0(@qd.l Bitmap bitmap) {
        this.f32859b = bitmap;
    }

    @Override // androidx.compose.ui.graphics.l3
    public void a(@qd.l int[] iArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        Bitmap bitmapB = r0.b(this);
        boolean z10 = false;
        if (bitmapB.getConfig() == Bitmap.Config.HARDWARE) {
            bitmapB = bitmapB.copy(Bitmap.Config.ARGB_8888, false);
            z10 = true;
        }
        Bitmap bitmap = bitmapB;
        bitmap.getPixels(iArr, i14, i15, i10, i11, i12, i13);
        if (z10) {
            bitmap.recycle();
        }
    }

    @Override // androidx.compose.ui.graphics.l3
    public void b() {
        this.f32859b.prepareToDraw();
    }

    @Override // androidx.compose.ui.graphics.l3
    public boolean c() {
        return this.f32859b.hasAlpha();
    }

    @Override // androidx.compose.ui.graphics.l3
    public int d() {
        Bitmap.Config config = this.f32859b.getConfig();
        Intrinsics.m(config);
        return r0.f(config);
    }

    @Override // androidx.compose.ui.graphics.l3
    @qd.l
    public androidx.compose.ui.graphics.colorspace.c f() {
        return l1.a(this.f32859b);
    }

    @qd.l
    public final Bitmap g() {
        return this.f32859b;
    }

    @Override // androidx.compose.ui.graphics.l3
    public int getHeight() {
        return this.f32859b.getHeight();
    }

    @Override // androidx.compose.ui.graphics.l3
    public int getWidth() {
        return this.f32859b.getWidth();
    }
}