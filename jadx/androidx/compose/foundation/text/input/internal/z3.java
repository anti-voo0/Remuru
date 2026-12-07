package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.internal.d4;
import androidx.compose.runtime.y8;
import androidx.compose.ui.g0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LegacyAdaptingPlatformTextInputModifierNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J:\u0010 \u001a\u0004\u0018\u00010\u001f2'\u0010\u001e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0018¢\u0006\u0002\b\u001dH\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R/\u00106\u001a\u0004\u0018\u00010\u00142\b\u00100\u001a\u0004\u0018\u00010\u00148V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u0010\u0017R\u0016\u0010:\u001a\u0004\u0018\u0001078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Landroidx/compose/foundation/text/input/internal/z3;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/platform/f3;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/v;", "Landroidx/compose/foundation/text/input/internal/d4$a;", "Landroidx/compose/foundation/text/input/internal/d4;", "serviceAdapter", "Landroidx/compose/foundation/text/s5;", "legacyTextFieldState", "Landroidx/compose/foundation/text/selection/s4;", "textFieldSelectionManager", "<init>", "(Landroidx/compose/foundation/text/input/internal/d4;Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;)V", "", "ic", "(Landroidx/compose/foundation/text/input/internal/d4;)V", "Pb", "()V", "Qb", "Landroidx/compose/ui/layout/j0;", "coordinates", "t0", "(Landroidx/compose/ui/layout/j0;)V", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/h3;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/m2;", "q9", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/m2;", "p", "Landroidx/compose/foundation/text/input/internal/d4;", "q", "Landroidx/compose/foundation/text/s5;", "Q5", "()Landroidx/compose/foundation/text/s5;", "hc", "(Landroidx/compose/foundation/text/s5;)V", "r", "Landroidx/compose/foundation/text/selection/s4;", "r4", "()Landroidx/compose/foundation/text/selection/s4;", "jc", "(Landroidx/compose/foundation/text/selection/s4;)V", "<set-?>", "s", "Landroidx/compose/runtime/e5;", "O", "()Landroidx/compose/ui/layout/j0;", "gc", "layoutCoordinates", "Landroidx/compose/ui/platform/v4;", "W", "()Landroidx/compose/ui/platform/v4;", "softwareKeyboardController", "Landroidx/compose/ui/platform/l5;", "c", "()Landroidx/compose/ui/platform/l5;", "viewConfiguration", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLegacyAdaptingPlatformTextInputModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyAdaptingPlatformTextInputModifierNode.kt\nandroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,141:1\n85#2:142\n117#2,2:143\n*S KotlinDebug\n*F\n+ 1 LegacyAdaptingPlatformTextInputModifierNode.kt\nandroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode\n*L\n100#1:142\n100#1:143,2\n*E\n"})
public final class z3 extends g0.d implements androidx.compose.ui.platform.f3, androidx.compose.ui.node.h, androidx.compose.ui.node.v, d4.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f14595t = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private d4 f14596p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.text.s5 f14597q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private androidx.compose.foundation.text.selection.s4 f14598r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f14599s = y8.g(null, null, 2, null);

    /* JADX INFO: compiled from: LegacyAdaptingPlatformTextInputModifierNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1", f = "LegacyAdaptingPlatformTextInputModifierNode.kt", i = {}, l = {org.objectweb.asm.w.f117755x2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14600a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.ui.platform.h3, Continuation<?>, Object> f14602c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super androidx.compose.ui.platform.h3, ? super Continuation<?>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14602c = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z3.this.new a(this.f14602c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14600a;
            if (i10 == 0) {
                ResultKt.n(obj);
                z3 z3Var = z3.this;
                Function2<androidx.compose.ui.platform.h3, Continuation<?>, Object> function2 = this.f14602c;
                this.f14600a = 1;
                if (androidx.compose.ui.platform.g3.c(z3Var, function2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public z3(@qd.l d4 d4Var, @qd.l androidx.compose.foundation.text.s5 s5Var, @qd.l androidx.compose.foundation.text.selection.s4 s4Var) {
        this.f14596p = d4Var;
        this.f14597q = s5Var;
        this.f14598r = s4Var;
    }

    private void gc(androidx.compose.ui.layout.j0 j0Var) {
        this.f14599s.setValue(j0Var);
    }

    @Override // androidx.compose.foundation.text.input.internal.d4.a
    @qd.m
    public androidx.compose.ui.layout.j0 O() {
        return (androidx.compose.ui.layout.j0) this.f14599s.getValue();
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        this.f14596p.j(this);
    }

    @Override // androidx.compose.foundation.text.input.internal.d4.a
    @qd.l
    public androidx.compose.foundation.text.s5 Q5() {
        return this.f14597q;
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.f14596p.l(this);
    }

    @Override // androidx.compose.foundation.text.input.internal.d4.a
    @qd.m
    public androidx.compose.ui.platform.v4 W() {
        return (androidx.compose.ui.platform.v4) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.B());
    }

    @Override // androidx.compose.foundation.text.input.internal.d4.a
    @qd.l
    public androidx.compose.ui.platform.l5 c() {
        return (androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.G());
    }

    public void hc(@qd.l androidx.compose.foundation.text.s5 s5Var) {
        this.f14597q = s5Var;
    }

    public final void ic(@qd.l d4 d4Var) {
        if (Lb()) {
            this.f14596p.a();
            this.f14596p.l(this);
        }
        this.f14596p = d4Var;
        if (Lb()) {
            this.f14596p.j(this);
        }
    }

    public void jc(@qd.l androidx.compose.foundation.text.selection.s4 s4Var) {
        this.f14598r = s4Var;
    }

    @Override // androidx.compose.foundation.text.input.internal.d4.a
    @qd.m
    public kotlinx.coroutines.m2 q9(@qd.l Function2<? super androidx.compose.ui.platform.h3, ? super Continuation<?>, ? extends Object> function2) {
        if (Lb()) {
            return kotlinx.coroutines.k.f(Bb(), null, kotlinx.coroutines.t0.UNDISPATCHED, new a(function2, null), 1, null);
        }
        return null;
    }

    @Override // androidx.compose.foundation.text.input.internal.d4.a
    @qd.l
    public androidx.compose.foundation.text.selection.s4 r4() {
        return this.f14598r;
    }

    @Override // androidx.compose.ui.node.v
    public void t0(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        gc(j0Var);
    }
}