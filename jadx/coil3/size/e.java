package coil3.size;

import android.view.View;
import androidx.camera.core.impl.r3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealViewSizeResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcoil3/size/e;", "Landroid/view/View;", "T", "Lcoil3/size/m;", "view", "", "subtractPadding", "<init>", "(Landroid/view/View;Z)V", "a", "Landroid/view/View;", "getView", "()Landroid/view/View;", "b", "Z", "d", "()Z", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e<T extends View> implements m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final T f69555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f69556b;

    public e(@qd.l T t10, boolean z10) {
        this.f69555a = t10;
        this.f69556b = z10;
    }

    @Override // coil3.size.m
    public boolean d() {
        return this.f69556b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.g(this.f69555a, eVar.f69555a) && this.f69556b == eVar.f69556b;
    }

    @Override // coil3.size.m
    @qd.l
    public T getView() {
        return this.f69555a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f69556b) + (this.f69555a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("RealViewSizeResolver(view=");
        sb2.append(this.f69555a);
        sb2.append(", subtractPadding=");
        return r3.a(sb2, this.f69556b, ')');
    }
}