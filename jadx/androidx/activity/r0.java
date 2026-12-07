package androidx.activity;

import android.view.Window;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EdgeToEdge.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0013\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/activity/r0;", "Landroidx/activity/q0;", "<init>", "()V", "Landroid/view/Window;", "window", "", "a", "(Landroid/view/Window;)V", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.annotation.x0(30)
class r0 extends q0 {
    @Override // androidx.activity.n0, androidx.activity.t0, androidx.activity.u0
    @androidx.annotation.u
    public void a(@qd.l Window window) {
        Intrinsics.p(window, "window");
        window.getAttributes().layoutInDisplayCutoutMode = 3;
    }
}