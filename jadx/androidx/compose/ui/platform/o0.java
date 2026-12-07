package androidx.compose.ui.platform;

import android.os.Build;
import android.view.ViewConfiguration;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidViewConfiguration.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\nR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/platform/o0;", "Landroidx/compose/ui/platform/l5;", "Landroid/view/ViewConfiguration;", "viewConfiguration", "<init>", "(Landroid/view/ViewConfiguration;)V", "a", "Landroid/view/ViewConfiguration;", "", "j", "()J", "longPressTimeoutMillis", "i", "doubleTapTimeoutMillis", "doubleTapMinTimeMillis", "", "g", "()F", "touchSlop", "b", "handwritingSlop", "m", "maximumFlingVelocity", "k", "minimumFlingVelocity", "h", "handwritingGestureLineMargin", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class o0 implements l5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f35517b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ViewConfiguration f35518a;

    public o0(@qd.l ViewConfiguration viewConfiguration) {
        this.f35518a = viewConfiguration;
    }

    @Override // androidx.compose.ui.platform.l5
    public long a() {
        return 40L;
    }

    @Override // androidx.compose.ui.platform.l5
    public float b() {
        if (Build.VERSION.SDK_INT < 34) {
            return 2.0f;
        }
        r0 r0Var = r0.f35646a;
        ViewConfiguration viewConfiguration = this.f35518a;
        r0Var.getClass();
        return viewConfiguration.getScaledHandwritingSlop();
    }

    @Override // androidx.compose.ui.platform.l5
    public float g() {
        return this.f35518a.getScaledTouchSlop();
    }

    @Override // androidx.compose.ui.platform.l5
    public float h() {
        if (Build.VERSION.SDK_INT < 34) {
            return 16.0f;
        }
        r0 r0Var = r0.f35646a;
        ViewConfiguration viewConfiguration = this.f35518a;
        r0Var.getClass();
        return viewConfiguration.getScaledHandwritingGestureLineMargin();
    }

    @Override // androidx.compose.ui.platform.l5
    public long i() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // androidx.compose.ui.platform.l5
    public long j() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // androidx.compose.ui.platform.l5
    public float k() {
        return this.f35518a.getScaledMinimumFlingVelocity();
    }

    @Override // androidx.compose.ui.platform.l5
    public float m() {
        return this.f35518a.getScaledMaximumFlingVelocity();
    }
}