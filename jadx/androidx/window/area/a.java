package androidx.window.area;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WindowAreaController.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.core.f
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/window/area/a;", "Landroidx/window/area/j;", "<init>", "()V", "Landroidx/window/area/i;", "controller", "a", "(Landroidx/window/area/i;)Landroidx/window/area/i;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f64132a = new a();

    private a() {
    }

    @Override // androidx.window.area.j
    @qd.l
    public i a(@qd.l i controller) {
        Intrinsics.p(controller, "controller");
        return controller;
    }
}