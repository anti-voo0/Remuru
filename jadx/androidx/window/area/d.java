package androidx.window.area;

import androidx.window.extensions.area.WindowAreaComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RearDisplaySessionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.window.core.f
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/window/area/d;", "Landroidx/window/area/w;", "Landroidx/window/extensions/area/WindowAreaComponent;", "windowAreaComponent", "<init>", "(Landroidx/window/extensions/area/WindowAreaComponent;)V", "", "close", "()V", "a", "Landroidx/window/extensions/area/WindowAreaComponent;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final WindowAreaComponent f64137a;

    public d(@qd.l WindowAreaComponent windowAreaComponent) {
        Intrinsics.p(windowAreaComponent, "windowAreaComponent");
        this.f64137a = windowAreaComponent;
    }

    @Override // androidx.window.area.w
    public void close() {
        this.f64137a.endRearDisplaySession();
    }
}