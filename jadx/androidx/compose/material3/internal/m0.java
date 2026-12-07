package androidx.compose.material3.internal;

import androidx.compose.material3.internal.g0;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.t8;
import androidx.media3.exoplayer.i5;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicEdgeToEdgeDialog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a/\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\f²\u0006\u0012\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/internal/h3;", "f", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/internal/h3;", "state", "", "enabled", "Lkotlin/Function0;", "", "onBack", "b", "(Landroidx/compose/material3/internal/h3;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)V", "currentOnBack", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicEdgeToEdgeDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicEdgeToEdgeDialog.kt\nandroidx/compose/material3/internal/BasicEdgeToEdgeDialogKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,122:1\n1282#2,6:123\n1282#2,6:129\n85#3:135\n*S KotlinDebug\n*F\n+ 1 BasicEdgeToEdgeDialog.kt\nandroidx/compose/material3/internal/BasicEdgeToEdgeDialogKt\n*L\n78#1:123,6\n97#1:129,6\n93#1:135\n*E\n"})
public final class m0 {

    /* JADX INFO: compiled from: BasicEdgeToEdgeDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/i;", "Landroidx/activity/m;", "Landroidx/compose/material3/internal/BackEventCompat;", "progress", "", "<anonymous>", "(Lkotlinx/coroutines/flow/i;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.BasicEdgeToEdgeDialogKt$PredictiveBackStateHandler$1$1", f = "BasicEdgeToEdgeDialog.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.flow.i<? extends androidx.activity.m>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f23347b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h3 f23348c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d9<Function0<Unit>> f23349d;

        /* JADX INFO: renamed from: androidx.compose.material3.internal.m0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BasicEdgeToEdgeDialog.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0177a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ h3 f23350a;

            C0177a(h3 h3Var) {
                this.f23350a = h3Var;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.activity.m mVar, Continuation<? super Unit> continuation) {
                i3 i3Var = (i3) this.f23350a;
                float fD = mVar.d();
                float fE = mVar.e();
                float fB = mVar.b();
                int iC = mVar.c();
                i3Var.a(new g0.b(fD, fE, fB, iC != 0 ? iC != 1 ? n3.None : n3.Right : n3.Left));
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(h3 h3Var, d9<? extends Function0<Unit>> d9Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f23348c = h3Var;
            this.f23349d = d9Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f23348c, this.f23349d, continuation);
            aVar.f23347b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23346a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.i iVar = (kotlinx.coroutines.flow.i) this.f23347b;
                    C0177a c0177a = new C0177a(this.f23348c);
                    this.f23346a = 1;
                    if (iVar.collect(c0177a, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                ((i3) this.f23348c).a(g0.a.f23248a);
                this.f23349d.getValue().invoke();
                return Unit.f107790a;
            } catch (CancellationException e10) {
                ((i3) this.f23348c).a(g0.c.f23255a);
                throw e10;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.i<androidx.activity.m> iVar, Continuation<? super Unit> continuation) {
            return ((a) create(iVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @androidx.compose.runtime.q
    public static final void b(@qd.l final h3 h3Var, boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(698755635);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? h0VarA0.M(h3Var) : h0VarA0.t0(h3Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= i5.R0;
        } else if ((i10 & i5.R0) == 0) {
            i12 |= h0VarA0.t0(function0) ? 256 : 128;
        }
        boolean z11 = true;
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (i13 != 0) {
                z10 = true;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(698755635, i12, -1, "androidx.compose.material3.internal.PredictiveBackStateHandler (BasicEdgeToEdgeDialog.kt:90)");
            }
            d9 d9VarW = t8.w(function0, h0VarA0, (i12 >> 6) & 14);
            h0VarA0.v0(1489276985, h3Var);
            Intrinsics.n(h3Var, "null cannot be cast to non-null type androidx.compose.material3.internal.PredictiveBackStateImpl");
            boolean z12 = z10 && !(((i3) h3Var).getValue() instanceof g0.a);
            if ((i12 & 14) != 4 && ((i12 & 8) == 0 || !h0VarA0.t0(h3Var))) {
                z11 = false;
            }
            boolean zM = h0VarA0.M(d9VarW) | z11;
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a(h3Var, d9VarW, null);
                h0VarA0.h0(objR0);
            }
            k0.e(z12, (Function2) objR0, h0VarA0, 0, 0);
            h0VarA0.E0();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        final boolean z13 = z10;
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.internal.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return m0.d(h3Var, z13, function0, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Function0<Unit> c(d9<? extends Function0<Unit>> d9Var) {
        return d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(h3 h3Var, boolean z10, Function0 function0, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        b(h3Var, z10, function0, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static final Function0 e(d9 d9Var) {
        return (Function0) d9Var.getValue();
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final h3 f(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1883443352, i10, -1, "androidx.compose.material3.internal.rememberPredictiveBackState (BasicEdgeToEdgeDialog.kt:77)");
        }
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new i3();
            h0Var.h0(objR0);
        }
        i3 i3Var = (i3) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return i3Var;
    }
}