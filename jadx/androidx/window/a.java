package androidx.window;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: WindowSdkExtensions.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/window/a;", "Landroidx/window/i;", "<init>", "()V", "Landroidx/window/h;", "windowSdkExtensions", "a", "(Landroidx/window/h;)Landroidx/window/h;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final a f64131a = new a();

    private a() {
    }

    @Override // androidx.window.i
    @l
    public h a(@l h windowSdkExtensions) {
        Intrinsics.p(windowSdkExtensions, "windowSdkExtensions");
        return windowSdkExtensions;
    }
}