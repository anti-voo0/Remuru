package androidx.compose.material3.carousel;

import androidx.compose.foundation.gestures.b5;
import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.lazy.layout.x1;
import androidx.compose.foundation.pager.e1;
import androidx.compose.foundation.z4;
import androidx.compose.material3.af;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: CarouselState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001 B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJA\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2'\u0010\u0015\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000f¢\u0006\u0002\b\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00022\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010&\u001a\u00020\u001f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010(R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Landroidx/compose/material3/carousel/j0;", "Landroidx/compose/foundation/gestures/b5;", "", "currentItem", "", "currentItemOffsetFraction", "Lkotlin/Function0;", "itemCount", "<init>", "(IFLkotlin/jvm/functions/Function0;)V", "delta", "b", "(F)F", "Landroidx/compose/foundation/z4;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/d4;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "item", "z", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/animation/core/n;", "animationSpec", "v", "(ILandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/material3/carousel/f0;", "a", "Landroidx/compose/material3/carousel/f0;", "y", "()Landroidx/compose/material3/carousel/f0;", "A", "(Landroidx/compose/material3/carousel/f0;)V", "pagerState", "", "()Z", "isScrollInProgress", "x", "()I", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class j0 implements b5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f20879c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private f0 f20881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f20878b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<j0, ?> f20880d = androidx.compose.runtime.saveable.b.b(new h0(), new i0());

    /* JADX INFO: compiled from: CarouselState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/material3/carousel/j0$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/carousel/j0;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @af
    public static final class a {
        private a() {
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<j0, ?> a() {
            return j0.f20880d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: CarouselState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/d4;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d4;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.carousel.CarouselState$animateScrollToItem$2$1", f = "CarouselState.kt", i = {}, l = {org.objectweb.asm.w.X1}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<d4, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f20883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f0 f20884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f20885d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f20886e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f0 f0Var, int i10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f20884c = f0Var;
            this.f20885d = i10;
            this.f20886e = nVar;
        }

        public static Unit j(f0 f0Var, d4 d4Var, int i10) {
            f0Var.Z0(d4Var, i10);
            return Unit.f107790a;
        }

        private static final Unit n(f0 f0Var, d4 d4Var, int i10) {
            f0Var.Z0(d4Var, i10);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f20884c, this.f20885d, this.f20886e, continuation);
            bVar.f20883b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f20882a;
            if (i10 == 0) {
                ResultKt.n(obj);
                x1 x1VarA = e1.a(this.f20884c, (d4) this.f20883b);
                final f0 f0Var = this.f20884c;
                int i11 = this.f20885d;
                androidx.compose.animation.core.n<Float> nVar = this.f20886e;
                Function2 function2 = new Function2() { // from class: androidx.compose.material3.carousel.k0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        f0Var.Z0((d4) obj2, ((Integer) obj3).intValue());
                        return Unit.f107790a;
                    }
                };
                this.f20882a = 1;
                if (n0.d(x1VarA, f0Var, i11, 0.0f, nVar, function2, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(d4 d4Var, Continuation<? super Unit> continuation) {
            return ((b) create(d4Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public j0(int i10, @androidx.annotation.x(from = -0.5d, to = androidx.media3.exoplayer.upstream.experimental.i.f54232h) float f10, @qd.l Function0<Integer> function0) {
        this.f20881a = new f0(i10, f10, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(androidx.compose.runtime.saveable.h0 h0Var, j0 j0Var) {
        return CollectionsKt.Q(Integer.valueOf(j0Var.f20881a.L()), Float.valueOf(j0Var.f20881a.M()), Integer.valueOf(j0Var.f20881a.d0()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 s(final List list) {
        Object obj = list.get(0);
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj).intValue();
        Object obj2 = list.get(1);
        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Float");
        return new j0(iIntValue, ((Float) obj2).floatValue(), new Function0() { // from class: androidx.compose.material3.carousel.g0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(j0.t(list));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int t(List list) {
        Object obj = list.get(2);
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) obj).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object w(j0 j0Var, int i10, androidx.compose.animation.core.n nVar, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            nVar = androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);
        }
        return j0Var.v(i10, nVar, continuation);
    }

    public final void A(@qd.l f0 f0Var) {
        this.f20881a = f0Var;
    }

    @Override // androidx.compose.foundation.gestures.b5
    public boolean a() {
        return this.f20881a.a();
    }

    @Override // androidx.compose.foundation.gestures.b5
    public float b(float f10) {
        return this.f20881a.b(f10);
    }

    @Override // androidx.compose.foundation.gestures.b5
    @qd.m
    public Object c(@qd.l z4 z4Var, @qd.l Function2<? super d4, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation) {
        Object objC = this.f20881a.c(z4Var, function2, continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    @qd.m
    public final Object v(int i10, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Continuation<? super Unit> continuation) {
        f0 f0Var = this.f20881a;
        if ((i10 == f0Var.L() && f0Var.M() == 0.0f) || f0Var.d0() == 0) {
            return Unit.f107790a;
        }
        Object objI = b5.i(f0Var, null, new b(f0Var, f0Var.d0() > 0 ? RangesKt.I(i10, 0, f0Var.d0() - 1) : 0, nVar, null), continuation, 1, null);
        return objI == CoroutineSingletons.COROUTINE_SUSPENDED ? objI : Unit.f107790a;
    }

    public final int x() {
        return this.f20881a.L();
    }

    @qd.l
    public final f0 y() {
        return this.f20881a;
    }

    @qd.m
    public final Object z(int i10, @qd.l Continuation<? super Unit> continuation) {
        Object objE0 = this.f20881a.E0(i10, 0.0f, continuation);
        return objE0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objE0 : Unit.f107790a;
    }

    public /* synthetic */ j0(int i10, float f10, Function0 function0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? 0.0f : f10, function0);
    }
}