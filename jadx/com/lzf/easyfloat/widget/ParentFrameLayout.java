package com.lzf.easyfloat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.lzf.easyfloat.data.FloatConfig;
import com.lzf.easyfloat.interfaces.d;
import com.lzf.easyfloat.interfaces.e;
import com.lzf.easyfloat.utils.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ParentFrameLayout.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001fB-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010.\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010*\u001a\u0004\b\"\u0010+\"\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010/¨\u00061"}, d2 = {"Lcom/lzf/easyfloat/widget/ParentFrameLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Lcom/lzf/easyfloat/data/FloatConfig;", "config", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Lcom/lzf/easyfloat/data/FloatConfig;Landroid/util/AttributeSet;I)V", "", "changed", "left", "top", "right", "bottom", "", "onLayout", "(ZIIII)V", "Landroid/view/MotionEvent;", "event", "onInterceptTouchEvent", "(Landroid/view/MotionEvent;)Z", "onTouchEvent", "Landroid/view/KeyEvent;", "dispatchKeyEventPreIme", "(Landroid/view/KeyEvent;)Z", "onDetachedFromWindow", "()V", "a", "Lcom/lzf/easyfloat/data/FloatConfig;", "Lcom/lzf/easyfloat/interfaces/e;", "b", "Lcom/lzf/easyfloat/interfaces/e;", "c", "()Lcom/lzf/easyfloat/interfaces/e;", "e", "(Lcom/lzf/easyfloat/interfaces/e;)V", "touchListener", "Lcom/lzf/easyfloat/widget/ParentFrameLayout$a;", "Lcom/lzf/easyfloat/widget/ParentFrameLayout$a;", "()Lcom/lzf/easyfloat/widget/ParentFrameLayout$a;", "d", "(Lcom/lzf/easyfloat/widget/ParentFrameLayout$a;)V", "layoutListener", "Z", "isCreated", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"ViewConstructor"})
public final class ParentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final FloatConfig f93004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private e f93005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private a f93006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f93007d;

    /* JADX INFO: compiled from: ParentFrameLayout.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/lzf/easyfloat/widget/ParentFrameLayout$a;", "", "", "a", "()V", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface a {
        void a();
    }

    public /* synthetic */ ParentFrameLayout(Context context, FloatConfig floatConfig, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, floatConfig, (i11 & 4) != 0 ? null : attributeSet, (i11 & 8) != 0 ? 0 : i10);
    }

    public void a() {
    }

    @m
    public final a b() {
        return this.f93006c;
    }

    @m
    public final e c() {
        return this.f93005b;
    }

    public final void d(@m a aVar) {
        this.f93006c = aVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(@m KeyEvent keyEvent) {
        if (this.f93004a.getHasEditText() && keyEvent != null && keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 4) {
            f.d(this.f93004a.getFloatTag());
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    public final void e(@m e eVar) {
        this.f93005b = eVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Function0<Unit> function0F;
        super.onDetachedFromWindow();
        d callbacks = this.f93004a.getCallbacks();
        if (callbacks != null) {
            callbacks.dismiss();
        }
        com.lzf.easyfloat.interfaces.a floatCallbacks = this.f93004a.getFloatCallbacks();
        if (floatCallbacks == null || (function0F = floatCallbacks.a().f()) == null) {
            return;
        }
        function0F.invoke();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@m MotionEvent motionEvent) {
        e eVar;
        if (motionEvent != null && (eVar = this.f93005b) != null) {
            eVar.a(motionEvent);
        }
        return this.f93004a.isDrag() || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f93007d) {
            return;
        }
        this.f93007d = true;
        a aVar = this.f93006c;
        if (aVar == null) {
            return;
        }
        aVar.a();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(@m MotionEvent motionEvent) {
        e eVar;
        if (motionEvent != null && (eVar = this.f93005b) != null) {
            eVar.a(motionEvent);
        }
        return this.f93004a.isDrag() || super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParentFrameLayout(@l Context context, @l FloatConfig config, @m AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.p(context, "context");
        Intrinsics.p(config, "config");
        this.f93004a = config;
    }
}