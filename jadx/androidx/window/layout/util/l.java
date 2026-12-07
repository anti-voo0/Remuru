package androidx.window.layout.util;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.WindowMetrics;
import kotlin.Metadata;

/* JADX INFO: compiled from: DensityCompatHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Landroidx/window/layout/util/l;", "", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)F", "Landroid/content/res/Configuration;", "configuration", "Landroid/view/WindowMetrics;", "windowMetrics", "b", "(Landroid/content/res/Configuration;Landroid/view/WindowMetrics;)F", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f64847a = a.f64848a;

    /* JADX INFO: compiled from: DensityCompatHelper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/window/layout/util/l$a;", "", "<init>", "()V", "Landroidx/window/layout/util/l;", "a", "()Landroidx/window/layout/util/l;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f64848a = new a();

        private a() {
        }

        @qd.l
        public final l a() {
            return Build.VERSION.SDK_INT >= 34 ? m.f64849b : n.f64850b;
        }
    }

    float a(@qd.l Context context);

    float b(@qd.l Configuration configuration, @qd.l WindowMetrics windowMetrics);
}