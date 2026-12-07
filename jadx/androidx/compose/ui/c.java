package androidx.compose.ui;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Actual.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\t\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"", "delayMillis", "Lkotlin/Function0;", "", "block", "", "b", "(JLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "token", "d", "(Ljava/lang/Object;)V", "Landroid/os/Handler;", "a", "Landroid/os/Handler;", "handler", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Handler f31789a = new Handler(Looper.getMainLooper());

    public static void a(Function0 function0) {
        function0.invoke();
    }

    @qd.l
    public static final Object b(long j10, @qd.l final Function0<Unit> function0) {
        Runnable runnable = new Runnable() { // from class: androidx.compose.ui.b
            @Override // java.lang.Runnable
            public final void run() {
                c.a(function0);
            }
        };
        f31789a.postDelayed(runnable, j10);
        return runnable;
    }

    private static final void c(Function0 function0) {
        function0.invoke();
    }

    public static final void d(@qd.m Object obj) {
        if ((obj instanceof Runnable ? (Runnable) obj : null) == null) {
            return;
        }
        f31789a.removeCallbacks((Runnable) obj);
    }
}