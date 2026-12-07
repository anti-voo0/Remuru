package androidx.compose.ui.input.pointer;

import androidx.compose.ui.internal.PlatformOptimizedCancellationException;
import kotlin.Metadata;

/* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/CancelTimeoutCancellationException;", "Landroidx/compose/ui/internal/PlatformOptimizedCancellationException;", "<init>", "()V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class CancelTimeoutCancellationException extends PlatformOptimizedCancellationException {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final CancelTimeoutCancellationException f33767b = new CancelTimeoutCancellationException();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f33768c = 8;

    private CancelTimeoutCancellationException() {
        super(null, 1, null);
    }
}