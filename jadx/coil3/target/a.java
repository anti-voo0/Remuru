package coil3.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.lifecycle.o0;
import androidx.lifecycle.p;
import coil3.n;
import coil3.transition.e;
import coil3.x;
import kotlin.Metadata;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: GenericViewTarget.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0004¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0004¢\u0006\u0004\b\u0018\u0010\u0007R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u001e\u0010!\u001a\u0004\u0018\u00010\u001c8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcoil3/target/a;", "Landroid/view/View;", "T", "Lcoil3/target/d;", "Lcoil3/transition/e;", "Landroidx/lifecycle/p;", "<init>", "()V", "Lcoil3/n;", "placeholder", "", "a", "(Lcoil3/n;)V", "error", "d", "result", "c", "Landroidx/lifecycle/o0;", "owner", "onStart", "(Landroidx/lifecycle/o0;)V", "onStop", "image", "g", "f", "", "Z", "isStarted", "Landroid/graphics/drawable/Drawable;", "b", "()Landroid/graphics/drawable/Drawable;", "e", "(Landroid/graphics/drawable/Drawable;)V", "drawable", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a<T extends View> implements d<T>, e, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f69584a;

    @Override // coil3.target.c
    public void a(@m n nVar) {
        g(nVar);
    }

    @Override // coil3.transition.e
    @m
    public abstract Drawable b();

    @Override // coil3.target.c
    public void c(@l n nVar) {
        g(nVar);
    }

    @Override // coil3.target.c
    public void d(@m n nVar) {
        g(nVar);
    }

    public abstract void e(@m Drawable drawable);

    protected final void f() {
        Object objB = b();
        Animatable animatable = objB instanceof Animatable ? (Animatable) objB : null;
        if (animatable == null) {
            return;
        }
        if (this.f69584a) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    protected final void g(@m n nVar) {
        Drawable drawableB = nVar != null ? x.b(nVar, getView().getResources()) : null;
        Object objB = b();
        Animatable animatable = objB instanceof Animatable ? (Animatable) objB : null;
        if (animatable != null) {
            animatable.stop();
        }
        e(drawableB);
        f();
    }

    @Override // androidx.lifecycle.p
    public void onStart(@l o0 o0Var) {
        this.f69584a = true;
        f();
    }

    @Override // androidx.lifecycle.p
    public void onStop(@l o0 o0Var) {
        this.f69584a = false;
        f();
    }
}