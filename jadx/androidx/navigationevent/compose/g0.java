package androidx.navigationevent.compose;

import androidx.compose.runtime.j0;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.y1;
import androidx.navigationevent.compose.g0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: RememberNavigationEventDispatcherOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "enabled", "Landroidx/navigationevent/d;", "parent", "b", "(ZLandroidx/navigationevent/d;Landroidx/compose/runtime/h0;II)Landroidx/navigationevent/d;", "navigationevent-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRememberNavigationEventDispatcherOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberNavigationEventDispatcherOwner.kt\nandroidx/navigationevent/compose/RememberNavigationEventDispatcherOwnerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,94:1\n1282#2,6:95\n1282#2,6:101\n1282#2,6:107\n1282#2,6:113\n66#3,5:119\n*S KotlinDebug\n*F\n+ 1 RememberNavigationEventDispatcherOwner.kt\nandroidx/navigationevent/compose/RememberNavigationEventDispatcherOwnerKt\n*L\n68#1:95,6\n77#1:101,6\n80#1:107,6\n82#1:113,6\n80#1:119,5\n*E\n"})
public final class g0 {

    /* JADX INFO: compiled from: RememberNavigationEventDispatcherOwner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.navigationevent.compose.RememberNavigationEventDispatcherOwnerKt$rememberNavigationEventDispatcherOwner$2$1", f = "RememberNavigationEventDispatcherOwner.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.navigationevent.c f59486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f59487c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.navigationevent.c cVar, boolean z10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f59486b = cVar;
            this.f59487c = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f59486b, this.f59487c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f59485a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f59486b.t(this.f59487c);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 RememberNavigationEventDispatcherOwner.kt\nandroidx/navigationevent/compose/RememberNavigationEventDispatcherOwnerKt\n*L\n1#1,69:1\n80#2:70\n*E\n"})
    public static final class b implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.navigationevent.c f59488a;

        public b(androidx.navigationevent.c cVar) {
            this.f59488a = cVar;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f59488a.k();
        }
    }

    public static r1 a(androidx.navigationevent.c cVar, s1 s1Var) {
        return new b(cVar);
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.navigationevent.d b(boolean z10, @qd.m androidx.navigationevent.d dVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        boolean z11 = true;
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0 && (dVar = i.f59493a.c(h0Var, 6)) == null) {
            throw new IllegalStateException("No NavigationEventDispatcherOwner provided in LocalNavigationEventDispatcherOwner. If you intended to create a root dispatcher, explicitly pass null as the parent.");
        }
        if (j0.G()) {
            j0.Q(-336636597, i10, -1, "androidx.navigationevent.compose.rememberNavigationEventDispatcherOwner (RememberNavigationEventDispatcherOwner.kt:65)");
        }
        boolean zM = h0Var.M(dVar);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = dVar != null ? new androidx.navigationevent.c(dVar.getNavigationEventDispatcher()) : new androidx.navigationevent.c();
            h0Var.h0(objR0);
        }
        final androidx.navigationevent.c cVar = (androidx.navigationevent.c) objR0;
        Boolean boolValueOf = Boolean.valueOf(z10);
        boolean zT0 = h0Var.t0(cVar);
        int i12 = i10 & 14;
        if (((i12 ^ 6) <= 4 || !h0Var.P(z10)) && (i10 & 6) != 4) {
            z11 = false;
        }
        boolean z12 = zT0 | z11;
        Object objR02 = h0Var.r0();
        if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new a(cVar, z10, null);
            h0Var.h0(objR02);
        }
        y1.i(boolValueOf, (Function2) objR02, h0Var, i12);
        boolean zT02 = h0Var.t0(cVar);
        Object objR03 = h0Var.r0();
        if (zT02 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
            objR03 = new Function1() { // from class: androidx.navigationevent.compose.f0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new g0.b(cVar);
                }
            };
            h0Var.h0(objR03);
        }
        y1.d(cVar, (Function1) objR03, h0Var, 0);
        boolean zM2 = h0Var.M(cVar);
        Object objR04 = h0Var.r0();
        if (zM2 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
            objR04 = new androidx.navigationevent.compose.a(cVar);
            h0Var.h0(objR04);
        }
        androidx.navigationevent.compose.a aVar = (androidx.navigationevent.compose.a) objR04;
        if (j0.G()) {
            j0.P();
        }
        return aVar;
    }

    private static final r1 c(androidx.navigationevent.c cVar, s1 s1Var) {
        return new b(cVar);
    }
}