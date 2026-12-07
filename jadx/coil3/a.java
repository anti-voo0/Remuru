package coil3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.camera.core.impl.r3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Image.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcoil3/a;", "Lcoil3/n;", "Landroid/graphics/Bitmap;", "bitmap", "", "shareable", "<init>", "(Landroid/graphics/Bitmap;Z)V", "Landroid/graphics/Canvas;", "Lcoil3/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "a", "Landroid/graphics/Bitmap;", "b", "()Landroid/graphics/Bitmap;", "Z", "()Z", "", "m", "()J", "size", "", "getWidth", "()I", "width", "getHeight", "height", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Bitmap f68662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f68663b;

    public a(@qd.l Bitmap bitmap, boolean z10) {
        this.f68662a = bitmap;
        this.f68663b = z10;
    }

    @Override // coil3.n
    public boolean a() {
        return this.f68663b;
    }

    @qd.l
    public final Bitmap b() {
        return this.f68662a;
    }

    @Override // coil3.n
    public void draw(@qd.l Canvas canvas) {
        canvas.drawBitmap(this.f68662a, 0.0f, 0.0f, (Paint) null);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.f68662a, aVar.f68662a) && this.f68663b == aVar.f68663b;
    }

    @Override // coil3.n
    public int getHeight() {
        return this.f68662a.getHeight();
    }

    @Override // coil3.n
    public int getWidth() {
        return this.f68662a.getWidth();
    }

    public int hashCode() {
        return Boolean.hashCode(this.f68663b) + (this.f68662a.hashCode() * 31);
    }

    @Override // coil3.n
    public long m() {
        return coil3.util.b.a(this.f68662a);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BitmapImage(bitmap=");
        sb2.append(this.f68662a);
        sb2.append(", shareable=");
        return r3.a(sb2, this.f68663b, ')');
    }
}