package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.collection.i1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InternalPointerEvent.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001b8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/input/pointer/h;", "", "Landroidx/collection/i1;", "Landroidx/compose/ui/input/pointer/f0;", "changes", "Landroidx/compose/ui/input/pointer/h0;", "pointerInputEvent", "<init>", "(Landroidx/collection/i1;Landroidx/compose/ui/input/pointer/h0;)V", "Landroidx/compose/ui/input/pointer/e0;", "pointerId", "", "a", "(J)Z", "Landroidx/collection/i1;", "b", "()Landroidx/collection/i1;", "Landroidx/compose/ui/input/pointer/h0;", "d", "()Landroidx/compose/ui/input/pointer/h0;", "c", "Z", "e", "()Z", "f", "(Z)V", "suppressMovementConsumption", "Landroid/view/MotionEvent;", "()Landroid/view/MotionEvent;", "motionEvent", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nInternalPointerEvent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalPointerEvent.android.kt\nandroidx/compose/ui/input/pointer/InternalPointerEvent\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,38:1\n118#2:39\n35#2,5:40\n119#2:45\n*S KotlinDebug\n*F\n+ 1 InternalPointerEvent.android.kt\nandroidx/compose/ui/input/pointer/InternalPointerEvent\n*L\n34#1:39\n34#1:40,5\n34#1:45\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f33877d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final i1<f0> f33878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final h0 f33879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33880c;

    public h(@qd.l i1<f0> i1Var, @qd.l h0 h0Var) {
        this.f33878a = i1Var;
        this.f33879b = h0Var;
    }

    public final boolean a(long j10) {
        i0 i0Var;
        List<i0> listB = this.f33879b.b();
        int size = listB.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i0Var = null;
                break;
            }
            i0Var = listB.get(i10);
            if (e0.d(i0Var.s(), j10)) {
                break;
            }
            i10++;
        }
        i0 i0Var2 = i0Var;
        if (i0Var2 != null) {
            return i0Var2.p();
        }
        return false;
    }

    @qd.l
    public final i1<f0> b() {
        return this.f33878a;
    }

    @qd.m
    public final MotionEvent c() {
        return this.f33879b.a();
    }

    @qd.l
    public final h0 d() {
        return this.f33879b;
    }

    public final boolean e() {
        return this.f33880c;
    }

    public final void f(boolean z10) {
        this.f33880c = z10;
    }
}