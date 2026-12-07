package coil3;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import androidx.camera.core.impl.r3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Image.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000eB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcoil3/i;", "Lcoil3/n;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "shareable", "<init>", "(Landroid/graphics/drawable/Drawable;Z)V", "Landroid/graphics/Canvas;", "Lcoil3/Canvas;", "canvas", "", "draw", "(Landroid/graphics/Canvas;)V", "a", "Landroid/graphics/drawable/Drawable;", "b", "()Landroid/graphics/drawable/Drawable;", "Z", "()Z", "", "m", "()J", "size", "", "getWidth", "()I", "width", "getHeight", "height", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Drawable f69138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f69139b;

    /* JADX INFO: compiled from: Image.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcoil3/i$a;", "", "", "m", "()J", "size", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        long m();
    }

    public i(@qd.l Drawable drawable, boolean z10) {
        this.f69138a = drawable;
        this.f69139b = z10;
    }

    @Override // coil3.n
    public boolean a() {
        return this.f69139b;
    }

    @qd.l
    public final Drawable b() {
        return this.f69138a;
    }

    @Override // coil3.n
    public void draw(@qd.l Canvas canvas) {
        this.f69138a.draw(canvas);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.g(this.f69138a, iVar.f69138a) && this.f69139b == iVar.f69139b;
    }

    @Override // coil3.n
    public int getHeight() {
        return coil3.util.k0.c(this.f69138a);
    }

    @Override // coil3.n
    public int getWidth() {
        return coil3.util.k0.i(this.f69138a);
    }

    public int hashCode() {
        return Boolean.hashCode(this.f69139b) + (this.f69138a.hashCode() * 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // coil3.n
    public long m() {
        Drawable drawable = this.f69138a;
        long jM = drawable instanceof a ? ((a) drawable).m() : ((long) coil3.util.k0.i(drawable)) * 4 * ((long) coil3.util.k0.c(this.f69138a));
        if (jM < 0) {
            return 0L;
        }
        return jM;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DrawableImage(drawable=");
        sb2.append(this.f69138a);
        sb2.append(", shareable=");
        return r3.a(sb2, this.f69139b, ')');
    }
}