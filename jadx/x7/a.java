package x7;

import android.animation.Animator;
import android.view.View;
import android.view.WindowManager;
import com.lzf.easyfloat.data.FloatConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AnimatorManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lx7/a;", "", "Landroid/view/View;", "view", "Landroid/view/WindowManager$LayoutParams;", "params", "Landroid/view/WindowManager;", "windowManager", "Lcom/lzf/easyfloat/data/FloatConfig;", "config", "<init>", "(Landroid/view/View;Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;Lcom/lzf/easyfloat/data/FloatConfig;)V", "Landroid/animation/Animator;", "a", "()Landroid/animation/Animator;", "b", "Landroid/view/View;", "Landroid/view/WindowManager$LayoutParams;", "c", "Landroid/view/WindowManager;", "d", "Lcom/lzf/easyfloat/data/FloatConfig;", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final View f119667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final WindowManager.LayoutParams f119668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final WindowManager f119669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final FloatConfig f119670d;

    public a(@l View view, @l WindowManager.LayoutParams params, @l WindowManager windowManager, @l FloatConfig config) {
        Intrinsics.p(view, "view");
        Intrinsics.p(params, "params");
        Intrinsics.p(windowManager, "windowManager");
        Intrinsics.p(config, "config");
        this.f119667a = view;
        this.f119668b = params;
        this.f119669c = windowManager;
        this.f119670d = config;
    }

    @m
    public final Animator a() {
        com.lzf.easyfloat.interfaces.c floatAnimator = this.f119670d.getFloatAnimator();
        if (floatAnimator == null) {
            return null;
        }
        return floatAnimator.b(this.f119667a, this.f119668b, this.f119669c, this.f119670d.getSidePattern());
    }

    @m
    public final Animator b() {
        com.lzf.easyfloat.interfaces.c floatAnimator = this.f119670d.getFloatAnimator();
        if (floatAnimator == null) {
            return null;
        }
        return floatAnimator.a(this.f119667a, this.f119668b, this.f119669c, this.f119670d.getSidePattern());
    }
}