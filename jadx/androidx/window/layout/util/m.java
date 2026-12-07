package androidx.window.layout.util;

import android.content.Context;
import android.content.res.Configuration;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.annotation.x0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DensityCompatHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/window/layout/util/m;", "Landroidx/window/layout/util/l;", "<init>", "()V", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)F", "Landroid/content/res/Configuration;", "configuration", "Landroid/view/WindowMetrics;", "windowMetrics", "b", "(Landroid/content/res/Configuration;Landroid/view/WindowMetrics;)F", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@x0(34)
final class m implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final m f64849b = new m();

    private m() {
    }

    @Override // androidx.window.layout.util.l
    public float a(@qd.l Context context) {
        Intrinsics.p(context, "context");
        return ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getDensity();
    }

    @Override // androidx.window.layout.util.l
    public float b(@qd.l Configuration configuration, @qd.l WindowMetrics windowMetrics) {
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(windowMetrics, "windowMetrics");
        return windowMetrics.getDensity();
    }
}