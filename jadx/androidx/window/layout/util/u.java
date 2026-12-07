package androidx.window.layout.util;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.WindowMetrics;
import androidx.annotation.x0;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowMetricsCompatHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u0013\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Landroidx/window/layout/util/u;", "", "Landroid/view/WindowMetrics;", "windowMetrics", "", "density", "Landroidx/window/layout/w;", "a", "(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;", "Landroid/content/Context;", "context", "Landroidx/window/layout/util/l;", "densityCompatHelper", "b", "(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;", "Landroid/app/Activity;", "activity", "c", "(Landroid/app/Activity;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;", "d", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f64853a = a.f64854a;

    /* JADX INFO: compiled from: WindowMetricsCompatHelper.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/window/layout/util/u$a;", "", "<init>", "()V", "Landroidx/window/layout/util/u;", "a", "()Landroidx/window/layout/util/u;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f64854a = new a();

        private a() {
        }

        @qd.l
        public final u a() {
            int i10 = Build.VERSION.SDK_INT;
            return i10 >= 34 ? w.f64856b : i10 >= 30 ? v.f64855b : x.f64857b;
        }
    }

    @qd.l
    @x0(30)
    androidx.window.layout.w a(@qd.l WindowMetrics windowMetrics, float f10);

    @qd.l
    androidx.window.layout.w b(@qd.l Context context, @qd.l l lVar);

    @qd.l
    androidx.window.layout.w c(@qd.l Activity activity, @qd.l l lVar);

    @qd.l
    androidx.window.layout.w d(@qd.l Context context, @qd.l l lVar);
}