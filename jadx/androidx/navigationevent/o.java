package androidx.navigationevent;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.x0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnBackInvokedInput.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0082\u0001\u0002\u001e\u001f¨\u0006 "}, d2 = {"Landroidx/navigationevent/o;", "Landroidx/navigationevent/h;", "Landroid/window/OnBackInvokedDispatcher;", "onBackInvokedDispatcher", "", "onBackInvokedCallbackPriority", "<init>", "(Landroid/window/OnBackInvokedDispatcher;I)V", "", "shouldBeRegistered", "", "v", "(Z)V", "Landroid/window/OnBackInvokedCallback;", "t", "()Landroid/window/OnBackInvokedCallback;", "q", "()V", "hasEnabledHandlers", "o", "d", "Landroid/window/OnBackInvokedDispatcher;", "e", "I", "f", "Landroid/window/OnBackInvokedCallback;", "onBackInvokedCallback", "g", "Z", "backInvokedCallbackRegistered", "Landroidx/navigationevent/m;", "Landroidx/navigationevent/p;", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
@x0(33)
public abstract class o extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final OnBackInvokedDispatcher f59574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f59575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final OnBackInvokedCallback f59576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f59577g;

    /* JADX INFO: compiled from: OnBackInvokedInput.android.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"androidx/navigationevent/o$a", "Landroid/window/OnBackAnimationCallback;", "Landroid/window/BackEvent;", "backEvent", "", "onBackStarted", "(Landroid/window/BackEvent;)V", "onBackProgressed", "onBackInvoked", "()V", "onBackCancelled", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements OnBackAnimationCallback {
        a() {
        }

        public void onBackCancelled() {
            o.this.a();
        }

        public void onBackInvoked() {
            o.this.b();
        }

        public void onBackProgressed(BackEvent backEvent) {
            Intrinsics.p(backEvent, "backEvent");
            o.this.c(k.a(backEvent));
        }

        public void onBackStarted(BackEvent backEvent) {
            Intrinsics.p(backEvent, "backEvent");
            o.this.d(k.a(backEvent));
        }
    }

    public /* synthetic */ o(OnBackInvokedDispatcher onBackInvokedDispatcher, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(onBackInvokedDispatcher, i10);
    }

    public static void s(o oVar) {
        oVar.b();
    }

    @x0(34)
    private final OnBackInvokedCallback t() {
        return androidx.appcompat.app.i.a(new a());
    }

    private static final void u(o oVar) {
        oVar.b();
    }

    private final void v(boolean z10) {
        if (z10 && !this.f59577g) {
            androidx.appcompat.app.m.a(this.f59574d, this.f59575e, this.f59576f);
            this.f59577g = true;
        } else {
            if (z10 || !this.f59577g) {
                return;
            }
            androidx.appcompat.app.k.a(this.f59574d, this.f59576f);
            this.f59577g = false;
        }
    }

    @Override // androidx.navigationevent.h
    protected void o(boolean z10) {
        v(z10);
    }

    @Override // androidx.navigationevent.h
    protected void q() {
        v(false);
    }

    private o(OnBackInvokedDispatcher onBackInvokedDispatcher, int i10) {
        this.f59574d = onBackInvokedDispatcher;
        this.f59575e = i10;
        this.f59576f = Build.VERSION.SDK_INT == 33 ? new OnBackInvokedCallback() { // from class: androidx.navigationevent.n
            public final void onBackInvoked() {
                this.f59573a.b();
            }
        } : t();
    }
}