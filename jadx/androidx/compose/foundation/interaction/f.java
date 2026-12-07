package androidx.compose.foundation.interaction;

import androidx.compose.foundation.interaction.e;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;
import org.objectweb.asm.d0;

/* JADX INFO: compiled from: HoverInteraction.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/interaction/h;", "Landroidx/compose/runtime/d9;", "", "a", "(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHoverInteraction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HoverInteraction.kt\nandroidx/compose/foundation/interaction/HoverInteractionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,78:1\n1047#2,6:79\n1047#2,6:85\n*S KotlinDebug\n*F\n+ 1 HoverInteraction.kt\nandroidx/compose/foundation/interaction/HoverInteractionKt\n*L\n65#1:79,6\n66#1:85,6\n*E\n"})
public final class f {

    /* JADX INFO: compiled from: HoverInteraction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.interaction.HoverInteractionKt$collectIsHoveredAsState$1$1", f = "HoverInteraction.kt", i = {}, l = {d0.f117360p}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h f9606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e5<Boolean> f9607c;

        /* JADX INFO: renamed from: androidx.compose.foundation.interaction.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HoverInteraction.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0072a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ List<e.a> f9608a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e5<Boolean> f9609b;

            C0072a(List<e.a> list, e5<Boolean> e5Var) {
                this.f9608a = list;
                this.f9609b = e5Var;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof e.a) {
                    this.f9608a.add(gVar);
                } else if (gVar instanceof e.b) {
                    this.f9608a.remove(((e.b) gVar).a());
                }
                this.f9609b.setValue(Boolean.valueOf(!this.f9608a.isEmpty()));
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h hVar, e5<Boolean> e5Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9606b = hVar;
            this.f9607c = e5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f9606b, this.f9607c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9605a;
            if (i10 == 0) {
                ResultKt.n(obj);
                ArrayList arrayList = new ArrayList();
                kotlinx.coroutines.flow.i<g> iVarC = this.f9606b.c();
                C0072a c0072a = new C0072a(arrayList, this.f9607c);
                this.f9605a = 1;
                if (iVarC.collect(c0072a, this) == coroutineSingletons) {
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
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @k0(endOffset = 2638, key = 1206586544, startOffset = 2058)
    @qd.l
    @q
    public static final d9<Boolean> a(@qd.l h hVar, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(1206586544, i10, -1, "androidx.compose.foundation.interaction.collectIsHoveredAsState (HoverInteraction.kt:63)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = y8.g(Boolean.FALSE, null, 2, null);
            h0Var.h0(objR0);
        }
        e5 e5Var = (e5) objR0;
        int i11 = i10 & 14;
        boolean z10 = ((i11 ^ 6) > 4 && h0Var.M(hVar)) || (i10 & 6) == 4;
        Object objR02 = h0Var.r0();
        if (z10 || objR02 == aVar.a()) {
            objR02 = new a(hVar, e5Var, null);
            h0Var.h0(objR02);
        }
        y1.i(hVar, (Function2) objR02, h0Var, i11);
        if (j0.G()) {
            j0.P();
        }
        return e5Var;
    }
}