package coil3.target;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ImageViewTarget.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR(\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcoil3/target/b;", "Lcoil3/target/a;", "Landroid/widget/ImageView;", "view", "<init>", "(Landroid/widget/ImageView;)V", "b", "Landroid/widget/ImageView;", "h", "()Landroid/widget/ImageView;", "Landroid/graphics/drawable/Drawable;", "value", "()Landroid/graphics/drawable/Drawable;", "e", "(Landroid/graphics/drawable/Drawable;)V", "drawable", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class b extends a<ImageView> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final ImageView f69585b;

    public b(@l ImageView imageView) {
        this.f69585b = imageView;
    }

    @Override // coil3.target.a, coil3.transition.e
    @m
    public Drawable b() {
        return getView().getDrawable();
    }

    @Override // coil3.target.a
    public void e(@m Drawable drawable) {
        getView().setImageDrawable(drawable);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.g(this.f69585b, ((b) obj).f69585b);
    }

    @Override // coil3.target.d, coil3.transition.e
    @l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public ImageView getView() {
        return this.f69585b;
    }

    public int hashCode() {
        return this.f69585b.hashCode();
    }

    @l
    public String toString() {
        return "ImageViewTarget(view=" + this.f69585b + ')';
    }
}