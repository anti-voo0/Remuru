package androidx.activity;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.activity.m1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PipHintTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0087@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/app/Activity;", "Landroid/view/View;", "view", "", "b", "(Landroid/app/Activity;Landroid/view/View;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activity"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class m1 {

    /* JADX INFO: compiled from: PipHintTracker.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f1405a;

        a(Activity activity) {
            this.f1405a = activity;
        }

        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Rect rect, Continuation<? super Unit> continuation) {
            c.f1243a.a(this.f1405a, rect);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: PipHintTracker.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/j0;", "Landroid/graphics/Rect;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/j0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1", f = "PipHintTracker.kt", i = {}, l = {org.objectweb.asm.w.f117759y1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.channels.j0<? super Rect>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f1407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f1408c;

        /* JADX INFO: compiled from: PipHintTracker.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"androidx/activity/m1$b$a", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a implements View.OnAttachStateChangeListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.channels.j0<Rect> f1409a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f1410b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnScrollChangedListener f1411c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ View.OnLayoutChangeListener f1412d;

            /* JADX WARN: Multi-variable type inference failed */
            a(kotlinx.coroutines.channels.j0<? super Rect> j0Var, View view, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener, View.OnLayoutChangeListener onLayoutChangeListener) {
                this.f1409a = j0Var;
                this.f1410b = view;
                this.f1411c = onScrollChangedListener;
                this.f1412d = onLayoutChangeListener;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v10) {
                Intrinsics.p(v10, "v");
                this.f1409a.n(m1.c(this.f1410b));
                this.f1410b.getViewTreeObserver().addOnScrollChangedListener(this.f1411c);
                this.f1410b.addOnLayoutChangeListener(this.f1412d);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v10) {
                Intrinsics.p(v10, "v");
                v10.getViewTreeObserver().removeOnScrollChangedListener(this.f1411c);
                v10.removeOnLayoutChangeListener(this.f1412d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(View view, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f1408c = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void A(kotlinx.coroutines.channels.j0 j0Var, View view) {
            j0Var.n(m1.c(view));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit B(View view, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener, View.OnLayoutChangeListener onLayoutChangeListener, a aVar) {
            view.getViewTreeObserver().removeOnScrollChangedListener(onScrollChangedListener);
            view.removeOnLayoutChangeListener(onLayoutChangeListener);
            view.removeOnAttachStateChangeListener(aVar);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void z(kotlinx.coroutines.channels.j0 j0Var, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (i10 == i14 && i12 == i16 && i11 == i15 && i13 == i17) {
                return;
            }
            Intrinsics.m(view);
            j0Var.n(m1.c(view));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f1408c, continuation);
            bVar.f1407b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f1406a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final kotlinx.coroutines.channels.j0 j0Var = (kotlinx.coroutines.channels.j0) this.f1407b;
                final View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: androidx.activity.n1
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                        m1.b.z(j0Var, view, i11, i12, i13, i14, i15, i16, i17, i18);
                    }
                };
                final View view = this.f1408c;
                final ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.activity.o1
                    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                    public final void onScrollChanged() {
                        m1.b.A(j0Var, view);
                    }
                };
                final a aVar = new a(j0Var, view, onScrollChangedListener, onLayoutChangeListener);
                if (view.isAttachedToWindow()) {
                    j0Var.n(m1.c(this.f1408c));
                    this.f1408c.getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
                    this.f1408c.addOnLayoutChangeListener(onLayoutChangeListener);
                }
                this.f1408c.addOnAttachStateChangeListener(aVar);
                final View view2 = this.f1408c;
                Function0 function0 = new Function0() { // from class: androidx.activity.p1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return m1.b.B(view2, onScrollChangedListener, onLayoutChangeListener, aVar);
                    }
                };
                this.f1406a = 1;
                if (kotlinx.coroutines.channels.h0.b(j0Var, function0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.channels.j0<? super Rect> j0Var, Continuation<? super Unit> continuation) {
            return ((b) create(j0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.m
    @androidx.annotation.x0(26)
    public static final Object b(@qd.l Activity activity, @qd.l View view, @qd.l Continuation<? super Unit> continuation) {
        Object objCollect = ((kotlinx.coroutines.flow.internal.d) kotlinx.coroutines.flow.k.r(new b(view, null))).collect(new a(activity), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect c(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }
}