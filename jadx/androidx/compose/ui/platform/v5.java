package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.w6;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowRecomposer.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.ui.x
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/v5;", "", "Landroid/view/View;", "windowRootView", "Landroidx/compose/runtime/w6;", "a", "(Landroid/view/View;)Landroidx/compose/runtime/w6;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface v5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f35737a = a.f35738a;

    /* JADX INFO: compiled from: WindowRecomposer.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/platform/v5$a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/v5;", "b", "Landroidx/compose/ui/platform/v5;", "c", "()Landroidx/compose/ui/platform/v5;", "LifecycleAware", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f35738a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final v5 f35739b = new u5();

        private a() {
        }

        public static w6 a(View view) {
            return x5.d(view, null, null, 3, null);
        }

        private static final w6 b(View view) {
            return x5.d(view, null, null, 3, null);
        }

        @qd.l
        public final v5 c() {
            return f35739b;
        }
    }

    @qd.l
    w6 a(@qd.l View view);
}