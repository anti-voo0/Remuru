package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import androidx.core.view.r2;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsets.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\rJ\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\"\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010%R\"\u0010,\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010/\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010'\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u00105\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, d2 = {"Landroidx/compose/foundation/layout/o6;", "Landroidx/core/view/r2$b;", "Ljava/lang/Runnable;", "Landroidx/core/view/d1;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/compose/foundation/layout/xa;", "composeInsets", "<init>", "(Landroidx/compose/foundation/layout/xa;)V", "Landroidx/core/view/r2;", "animation", "", "c", "(Landroidx/core/view/r2;)V", "Landroidx/core/view/r2$a;", "bounds", "e", "(Landroidx/core/view/r2;Landroidx/core/view/r2$a;)Landroidx/core/view/r2$a;", "Landroidx/core/view/o3;", "insets", "", "runningAnimations", "d", "(Landroidx/core/view/o3;Ljava/util/List;)Landroidx/core/view/o3;", "b", "Landroid/view/View;", "view", "onApplyWindowInsets", "(Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;", "run", "()V", "onViewAttachedToWindow", "(Landroid/view/View;)V", "v", "onViewDetachedFromWindow", "Landroidx/compose/foundation/layout/xa;", "f", "()Landroidx/compose/foundation/layout/xa;", "", "Z", "g", "()Z", "j", "(Z)V", "prepared", "h", "k", "runningAnimation", "Landroidx/core/view/o3;", "i", "()Landroidx/core/view/o3;", "l", "(Landroidx/core/view/o3;)V", "savedInsets", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class o6 extends r2.b implements Runnable, androidx.core.view.d1, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final xa f10304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f10306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private androidx.core.view.o3 f10307h;

    public o6(@qd.l xa xaVar) {
        super(!xaVar.f() ? 1 : 0);
        this.f10304e = xaVar;
    }

    @Override // androidx.core.view.r2.b
    public void b(@qd.l androidx.core.view.r2 r2Var) {
        this.f10305f = false;
        this.f10306g = false;
        androidx.core.view.o3 o3Var = this.f10307h;
        if (r2Var.b() > 0 && o3Var != null) {
            this.f10304e.E(o3Var);
            this.f10304e.F(o3Var);
            xa.D(this.f10304e, o3Var, 0, 2, null);
        }
        this.f10307h = null;
    }

    @Override // androidx.core.view.r2.b
    public void c(@qd.l androidx.core.view.r2 r2Var) {
        this.f10305f = true;
        this.f10306g = true;
    }

    @Override // androidx.core.view.r2.b
    @qd.l
    public androidx.core.view.o3 d(@qd.l androidx.core.view.o3 o3Var, @qd.l List<androidx.core.view.r2> list) {
        xa.D(this.f10304e, o3Var, 0, 2, null);
        return this.f10304e.f() ? androidx.core.view.o3.f44128c : o3Var;
    }

    @Override // androidx.core.view.r2.b
    @qd.l
    public r2.a e(@qd.l androidx.core.view.r2 r2Var, @qd.l r2.a aVar) {
        this.f10305f = false;
        return aVar;
    }

    @qd.l
    public final xa f() {
        return this.f10304e;
    }

    public final boolean g() {
        return this.f10305f;
    }

    public final boolean h() {
        return this.f10306g;
    }

    @qd.m
    public final androidx.core.view.o3 i() {
        return this.f10307h;
    }

    public final void j(boolean z10) {
        this.f10305f = z10;
    }

    public final void k(boolean z10) {
        this.f10306g = z10;
    }

    public final void l(@qd.m androidx.core.view.o3 o3Var) {
        this.f10307h = o3Var;
    }

    @Override // androidx.core.view.d1
    @qd.l
    public androidx.core.view.o3 onApplyWindowInsets(@qd.l View view, @qd.l androidx.core.view.o3 o3Var) {
        this.f10307h = o3Var;
        this.f10304e.F(o3Var);
        if (this.f10305f) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f10306g) {
            this.f10304e.E(o3Var);
            xa.D(this.f10304e, o3Var, 0, 2, null);
        }
        return this.f10304e.f() ? androidx.core.view.o3.f44128c : o3Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@qd.l View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@qd.l View view) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f10305f) {
            this.f10305f = false;
            this.f10306g = false;
            androidx.core.view.o3 o3Var = this.f10307h;
            if (o3Var != null) {
                this.f10304e.E(o3Var);
                xa.D(this.f10304e, o3Var, 0, 2, null);
                this.f10307h = null;
            }
        }
    }
}