package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PointerInputEvent.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u000b\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/input/pointer/h0;", "", "", "uptime", "", "Landroidx/compose/ui/input/pointer/i0;", "pointers", "Landroid/view/MotionEvent;", "motionEvent", "<init>", "(JLjava/util/List;Landroid/view/MotionEvent;)V", "a", "J", "c", "()J", "b", "Ljava/util/List;", "()Ljava/util/List;", "Landroid/view/MotionEvent;", "()Landroid/view/MotionEvent;", "d", "(Landroid/view/MotionEvent;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class h0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f33881d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<i0> f33883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private MotionEvent f33884c;

    public h0(long j10, @qd.l List<i0> list, @qd.m MotionEvent motionEvent) {
        this.f33882a = j10;
        this.f33883b = list;
        this.f33884c = motionEvent;
    }

    @qd.m
    public final MotionEvent a() {
        return this.f33884c;
    }

    @qd.l
    public final List<i0> b() {
        return this.f33883b;
    }

    public final long c() {
        return this.f33882a;
    }

    public final void d(@qd.m MotionEvent motionEvent) {
        this.f33884c = motionEvent;
    }
}