package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0018\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b \u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/material3/ys;", "", "Landroidx/compose/material3/ct;", "state", "Landroidx/compose/foundation/interaction/j;", "startInteractionSource", "endInteractionSource", "<init>", "(Landroidx/compose/material3/ct;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;)V", "", "draggingStart", "a", "(Z)Landroidx/compose/foundation/interaction/j;", "", "eventX", "", "c", "(F)I", "posX", "Landroidx/compose/foundation/interaction/g;", "interaction", "Lkotlinx/coroutines/r0;", "scope", "", "b", "(ZFLandroidx/compose/foundation/interaction/g;Lkotlinx/coroutines/r0;)V", "Landroidx/compose/material3/ct;", "f", "()Landroidx/compose/material3/ct;", "Landroidx/compose/foundation/interaction/j;", "e", "()Landroidx/compose/foundation/interaction/j;", "d", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ys {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ct f29225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.j f29226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.interaction.j f29227c;

    /* JADX INFO: compiled from: Slider.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.RangeSliderLogic$captureThumb$1", f = "Slider.kt", i = {}, l = {2527}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f29228a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f29230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.g f29231d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z10, androidx.compose.foundation.interaction.g gVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29230c = z10;
            this.f29231d = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ys.this.new a(this.f29230c, this.f29231d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f29228a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVarA = ys.this.a(this.f29230c);
                androidx.compose.foundation.interaction.g gVar = this.f29231d;
                this.f29228a = 1;
                if (jVarA.b(gVar, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public ys(@qd.l ct ctVar, @qd.l androidx.compose.foundation.interaction.j jVar, @qd.l androidx.compose.foundation.interaction.j jVar2) {
        this.f29225a = ctVar;
        this.f29226b = jVar;
        this.f29227c = jVar2;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.j a(boolean z10) {
        return z10 ? this.f29226b : this.f29227c;
    }

    public final void b(boolean z10, float f10, @qd.l androidx.compose.foundation.interaction.g gVar, @qd.l kotlinx.coroutines.r0 r0Var) {
        ct ctVar = this.f29225a;
        ctVar.B(z10, f10 - (z10 ? ctVar.r() : ctVar.q()));
        kotlinx.coroutines.k.f(r0Var, null, null, new a(z10, gVar, null), 3, null);
    }

    public final int c(float f10) {
        return Float.compare(Math.abs(this.f29225a.r() - f10), Math.abs(this.f29225a.q() - f10));
    }

    @qd.l
    public final androidx.compose.foundation.interaction.j d() {
        return this.f29227c;
    }

    @qd.l
    public final androidx.compose.foundation.interaction.j e() {
        return this.f29226b;
    }

    @qd.l
    public final ct f() {
        return this.f29225a;
    }
}