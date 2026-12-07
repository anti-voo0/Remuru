package androidx.window.area;

import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.window.extensions.area.ExtensionWindowAreaPresentation;
import androidx.window.extensions.area.WindowAreaComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RearDisplayPresentationSessionPresenterImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.core.f
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/window/area/c;", "Landroidx/window/area/y;", "Landroidx/window/extensions/area/WindowAreaComponent;", "windowAreaComponent", "Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;", "presentation", "", "vendorApiLevel", "<init>", "(Landroidx/window/extensions/area/WindowAreaComponent;Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;I)V", "Landroid/view/View;", "view", "", "a", "(Landroid/view/View;)V", "close", "()V", "Landroidx/window/extensions/area/WindowAreaComponent;", "b", "Landroidx/window/extensions/area/ExtensionWindowAreaPresentation;", "Landroid/content/Context;", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "Landroid/view/Window;", "d", "Landroid/view/Window;", "getWindow", "()Landroid/view/Window;", "window", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final WindowAreaComponent f64133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final ExtensionWindowAreaPresentation f64134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Context f64135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Window f64136d;

    public c(@qd.l WindowAreaComponent windowAreaComponent, @qd.l ExtensionWindowAreaPresentation presentation, int i10) {
        Intrinsics.p(windowAreaComponent, "windowAreaComponent");
        Intrinsics.p(presentation, "presentation");
        this.f64133a = windowAreaComponent;
        this.f64134b = presentation;
        Context presentationContext = presentation.getPresentationContext();
        Intrinsics.o(presentationContext, "getPresentationContext(...)");
        this.f64135c = presentationContext;
        this.f64136d = i10 >= 4 ? presentation.getWindow() : f4.a.f96726a.a(presentation);
    }

    @Override // androidx.window.area.y
    public void a(@qd.l View view) {
        Intrinsics.p(view, "view");
        this.f64134b.setPresentationView(view);
    }

    @Override // androidx.window.area.w
    public void close() {
        this.f64133a.endRearDisplayPresentationSession();
    }

    @Override // androidx.window.area.y
    @qd.l
    public Context getContext() {
        return this.f64135c;
    }

    @Override // androidx.window.area.y
    @qd.m
    public Window getWindow() {
        return this.f64136d;
    }
}