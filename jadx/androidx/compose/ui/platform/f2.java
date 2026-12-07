package androidx.compose.ui.platform;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import s0.d;

/* JADX INFO: compiled from: AndroidComposeView.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/ui/platform/f2;", "", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/h;", "", "onMoveFocus", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "Ls0/c;", "indirectPointerEvent", "", "isConsumed", "e", "(Ls0/c;Z)Z", "c", "()V", "a", "Lkotlin/jvm/functions/Function1;", "Ls0/d;", "b", "I", "d", "()I", "f", "(I)V", "primaryDirectionalMotionAxis", "Z", "ignoreCurrentGestureStream", "Landroid/view/GestureDetector;", "Landroid/view/GestureDetector;", "gestureDetector", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class f2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35268e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.focus.h, Unit> f35269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final GestureDetector f35272d;

    /* JADX INFO: compiled from: AndroidComposeView.android.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006J1\u0010\u0010\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\tJ1\u0010\u0015\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"androidx/compose/ui/platform/f2$a", "Landroid/view/GestureDetector$OnGestureListener;", "Landroid/view/MotionEvent;", "e", "", "onDown", "(Landroid/view/MotionEvent;)Z", "", "onShowPress", "(Landroid/view/MotionEvent;)V", "onSingleTapUp", "e1", "e2", "", "distanceX", "distanceY", "onScroll", "(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z", "onLongPress", "velocityX", "velocityY", "onFling", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements GestureDetector.OnGestureListener {
        a() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            int iF;
            int iF2;
            if (f2.this.f35271c) {
                return true;
            }
            int iD = f2.this.d();
            d.a aVar = s0.d.f118511b;
            aVar.getClass();
            if (iD != s0.d.f118513d) {
                int iD2 = f2.this.d();
                aVar.getClass();
                if (iD2 == s0.d.f118514e && Math.abs(f11) > Math.abs(f10)) {
                    if (f11 > 0.0f) {
                        androidx.compose.ui.focus.h.f32076b.getClass();
                        iF = androidx.compose.ui.focus.h.e();
                    } else {
                        androidx.compose.ui.focus.h.f32076b.getClass();
                        iF = androidx.compose.ui.focus.h.f();
                    }
                    f2.this.f35269a.invoke(androidx.compose.ui.focus.h.i(iF));
                }
            } else if (Math.abs(f10) > Math.abs(f11)) {
                if (f10 > 0.0f) {
                    androidx.compose.ui.focus.h.f32076b.getClass();
                    iF2 = androidx.compose.ui.focus.h.e();
                } else {
                    androidx.compose.ui.focus.h.f32076b.getClass();
                    iF2 = androidx.compose.ui.focus.h.f();
                }
                f2.this.f35269a.invoke(androidx.compose.ui.focus.h.i(iF2));
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f2(@qd.l Context context, @qd.l Function1<? super androidx.compose.ui.focus.h, Unit> function1) {
        this.f35269a = function1;
        s0.d.f118511b.getClass();
        this.f35270b = s0.d.f118512c;
        this.f35272d = new GestureDetector(context, new a());
    }

    public final void c() {
        s0.d.f118511b.getClass();
        this.f35270b = s0.d.f118512c;
        this.f35271c = true;
    }

    public final int d() {
        return this.f35270b;
    }

    public final boolean e(@qd.l s0.c cVar, boolean z10) {
        MotionEvent motionEventD = s0.b.d(cVar);
        int action = motionEventD.getAction();
        if (action == 0) {
            this.f35270b = cVar.a();
            this.f35271c = false;
        } else if ((action == 1 || action == 2) && z10) {
            c();
        }
        return this.f35272d.onTouchEvent(motionEventD);
    }

    public final void f(int i10) {
        this.f35270b = i10;
    }
}