package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.s9;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewTreeHostDefaultProvider.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/platform/q5;", "Landroidx/compose/runtime/u2;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "T", "Landroidx/compose/runtime/t2;", "key", "a", "(Landroidx/compose/runtime/t2;)Ljava/lang/Object;", "Landroid/view/View;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class q5 implements androidx.compose.runtime.u2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35640b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f35641a;

    public q5(@qd.l View view) {
        this.f35641a = view;
    }

    @Override // androidx.compose.runtime.u2
    public <T> T a(@qd.l androidx.compose.runtime.t2<T> t2Var) {
        if (!(t2Var instanceof s9)) {
            return null;
        }
        View view = this.f35641a;
        while (view != null) {
            T t10 = (T) view.getTag(((s9) t2Var).a());
            if (t10 != null) {
                return t10;
            }
            Object objA = r1.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }
}