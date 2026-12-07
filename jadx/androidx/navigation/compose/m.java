package androidx.navigation.compose;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.r1;
import androidx.compose.runtime.s1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.m2;
import androidx.lifecycle.d0;
import androidx.navigation.a2;
import androidx.navigation.compose.m;
import androidx.navigation.compose.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DialogHost.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0007H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u0012²\u0006\u0012\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8\nX\u008a\u0084\u0002²\u0006\u0012\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/navigation/compose/n;", "dialogNavigator", "", "f", "(Landroidx/navigation/compose/n;Landroidx/compose/runtime/h0;I)V", "", "Landroidx/navigation/p0;", "", "backStack", "k", "(Ljava/util/List;Ljava/util/Collection;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "p", "(Ljava/util/Collection;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/snapshots/SnapshotStateList;", "", "dialogBackStack", "", "transitionInProgress", "navigation-compose_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDialogHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,137:1\n1225#2,6:138\n1225#2,6:145\n1225#2,6:152\n1225#2,6:160\n1225#2,3:168\n1228#2,3:174\n1863#3:144\n1864#3:151\n1863#3:159\n1864#3:166\n774#3:171\n865#3,2:172\n77#4:158\n77#4:167\n81#5:177\n81#5:178\n64#6,5:179\n*S KotlinDebug\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt\n*L\n48#1:138,6\n53#1:145,6\n74#1:152,6\n92#1:160,6\n123#1:168,3\n123#1:174,3\n50#1:144\n50#1:151\n91#1:159\n91#1:166\n126#1:171\n126#1:172,2\n90#1:158\n122#1:167\n43#1:177\n47#1:178\n112#1:179,5\n*E\n"})
public final class m {

    /* JADX INFO: compiled from: DialogHost.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDialogHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$1$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,137:1\n1225#2,6:138\n64#3,5:144\n*S KotlinDebug\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$1$2\n*L\n56#1:138,6\n58#1:144,5\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.navigation.p0 f58843a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f58844b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.saveable.n f58845c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<androidx.navigation.p0> f58846d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ n.b f58847e;

        /* JADX INFO: renamed from: androidx.navigation.compose.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DialogHost.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0484a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n.b f58848a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.navigation.p0 f58849b;

            C0484a(n.b bVar, androidx.navigation.p0 p0Var) {
                this.f58848a = bVar;
                this.f58849b = p0Var;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if ((i10 & 3) == 2 && h0Var.n()) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-497631156, i10, -1, "androidx.navigation.compose.DialogHost.<anonymous>.<anonymous>.<anonymous> (DialogHost.kt:66)");
                }
                this.f58848a.v0().r(this.f58849b, h0Var, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: Effects.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$1$2\n*L\n1#1,490:1\n59#2,3:491\n*E\n"})
        public static final class b implements r1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ n f58850a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.navigation.p0 f58851b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList f58852c;

            public b(n nVar, androidx.navigation.p0 p0Var, SnapshotStateList snapshotStateList) {
                this.f58850a = nVar;
                this.f58851b = p0Var;
                this.f58852c = snapshotStateList;
            }

            @Override // androidx.compose.runtime.r1
            public void dispose() {
                this.f58850a.u(this.f58851b);
                this.f58852c.remove(this.f58851b);
            }
        }

        a(androidx.navigation.p0 p0Var, n nVar, androidx.compose.runtime.saveable.n nVar2, SnapshotStateList<androidx.navigation.p0> snapshotStateList, n.b bVar) {
            this.f58843a = p0Var;
            this.f58844b = nVar;
            this.f58845c = nVar2;
            this.f58846d = snapshotStateList;
            this.f58847e = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r1 h(SnapshotStateList snapshotStateList, androidx.navigation.p0 p0Var, n nVar, s1 s1Var) {
            snapshotStateList.add(p0Var);
            return new b(nVar, p0Var, snapshotStateList);
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 3) == 2 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1129586364, i10, -1, "androidx.navigation.compose.DialogHost.<anonymous>.<anonymous> (DialogHost.kt:55)");
            }
            androidx.navigation.p0 p0Var = this.f58843a;
            boolean zT0 = h0Var.t0(p0Var) | h0Var.t0(this.f58844b);
            final SnapshotStateList<androidx.navigation.p0> snapshotStateList = this.f58846d;
            final androidx.navigation.p0 p0Var2 = this.f58843a;
            final n nVar = this.f58844b;
            Object objR0 = h0Var.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.navigation.compose.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return m.a.h(snapshotStateList, p0Var2, nVar, (s1) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            y1.d(p0Var, (Function1) objR0, h0Var, 0);
            androidx.navigation.p0 p0Var3 = this.f58843a;
            s.d(p0Var3, this.f58845c, androidx.compose.runtime.internal.a0.e(-497631156, true, new C0484a(this.f58847e, p0Var3), h0Var, 54), h0Var, 384);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DialogHost.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.navigation.compose.DialogHostKt$DialogHost$2$1", f = "DialogHost.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDialogHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,137:1\n1863#2,2:138\n*S KotlinDebug\n*F\n+ 1 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt$DialogHost$2$1\n*L\n75#1:138,2\n*E\n"})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f58853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d9<Set<androidx.navigation.p0>> f58854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n f58855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<androidx.navigation.p0> f58856d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(d9<? extends Set<androidx.navigation.p0>> d9Var, n nVar, SnapshotStateList<androidx.navigation.p0> snapshotStateList, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f58854b = d9Var;
            this.f58855c = nVar;
            this.f58856d = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f58854b, this.f58855c, this.f58856d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f58853a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            Set<androidx.navigation.p0> set = (Set) this.f58854b.getValue();
            n nVar = this.f58855c;
            SnapshotStateList<androidx.navigation.p0> snapshotStateList = this.f58856d;
            for (androidx.navigation.p0 p0Var : set) {
                if (!nVar.s().getValue().contains(p0Var) && !snapshotStateList.contains(p0Var)) {
                    nVar.u(p0Var);
                }
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Effects.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"androidx/compose/runtime/s1$a", "Landroidx/compose/runtime/r1;", "", "dispose", "()V", "runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 DialogHost.kt\nandroidx/navigation/compose/DialogHostKt\n*L\n1#1,490:1\n112#2:491\n*E\n"})
    public static final class c implements r1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.navigation.p0 f58857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.j0 f58858b;

        public c(androidx.navigation.p0 p0Var, androidx.lifecycle.j0 j0Var) {
            this.f58857a = p0Var;
            this.f58858b = j0Var;
        }

        @Override // androidx.compose.runtime.r1
        public void dispose() {
            this.f58857a.getLifecycle().g(this.f58858b);
        }
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void f(@qd.l final n nVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final n nVar2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(294589392);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(nVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && h0VarA0.n()) {
            h0VarA0.E();
            nVar2 = nVar;
        } else {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(294589392, i11, -1, "androidx.navigation.compose.DialogHost (DialogHost.kt:40)");
            }
            androidx.compose.runtime.saveable.n nVarB = androidx.compose.runtime.saveable.v.b(h0VarA0, 0);
            d9 d9VarB = t8.b(nVar.s(), null, h0VarA0, 0, 1);
            SnapshotStateList<androidx.navigation.p0> snapshotStateListP = p((List) d9VarB.getValue(), h0VarA0, 0);
            k(snapshotStateListP, (List) d9VarB.getValue(), h0VarA0, 0);
            d9 d9VarB2 = t8.b(nVar.t(), null, h0VarA0, 0, 1);
            Object objR0 = h0VarA0.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new SnapshotStateList();
                h0VarA0.h0(objR0);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objR0;
            h0VarA0.N(-367418626);
            ListIterator listIterator = snapshotStateListP.listIterator();
            while (true) {
                androidx.compose.runtime.snapshots.w0 w0Var = (androidx.compose.runtime.snapshots.w0) listIterator;
                if (!w0Var.hasNext()) {
                    break;
                }
                final androidx.navigation.p0 p0Var = (androidx.navigation.p0) w0Var.next();
                a2 a2VarF = p0Var.f();
                Intrinsics.n(a2VarF, "null cannot be cast to non-null type androidx.navigation.compose.DialogNavigator.Destination");
                n.b bVar = (n.b) a2VarF;
                boolean zT0 = h0VarA0.t0(nVar) | h0VarA0.t0(p0Var);
                Object objR02 = h0VarA0.r0();
                if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new Function0() { // from class: androidx.navigation.compose.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return m.i(nVar, p0Var);
                        }
                    };
                    h0VarA0.h0(objR02);
                }
                n nVar3 = nVar;
                androidx.compose.ui.window.b.a((Function0) objR02, bVar.w0(), androidx.compose.runtime.internal.a0.e(1129586364, true, new a(p0Var, nVar3, nVarB, snapshotStateList, bVar), h0VarA0, 54), h0VarA0, 384, 0);
                nVar = nVar3;
            }
            nVar2 = nVar;
            h0VarA0.J();
            Set set = (Set) d9VarB2.getValue();
            boolean zM = h0VarA0.M(d9VarB2) | h0VarA0.t0(nVar2);
            Object objR03 = h0VarA0.r0();
            if (zM || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new b(d9VarB2, nVar2, snapshotStateList, null);
                h0VarA0.h0(objR03);
            }
            y1.h(set, snapshotStateList, (Function2) objR03, h0VarA0, 48);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigation.compose.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return m.j(nVar2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<androidx.navigation.p0> g(d9<? extends List<androidx.navigation.p0>> d9Var) {
        return (List) d9Var.getValue();
    }

    private static final Set<androidx.navigation.p0> h(d9<? extends Set<androidx.navigation.p0>> d9Var) {
        return (Set) d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(n nVar, androidx.navigation.p0 p0Var) {
        nVar.o(p0Var, false);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(n nVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        f(nVar, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    public static final void k(@qd.l final List<androidx.navigation.p0> list, @qd.l final Collection<androidx.navigation.p0> collection, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1537894851);
        int i11 = (i10 & 6) == 0 ? (h0VarA0.t0(list) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(collection) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && h0VarA0.n()) {
            h0VarA0.E();
        } else {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1537894851, i11, -1, "androidx.navigation.compose.PopulateVisibleList (DialogHost.kt:88)");
            }
            final boolean zBooleanValue = ((Boolean) h0VarA0.f0(m2.a())).booleanValue();
            for (final androidx.navigation.p0 p0Var : collection) {
                androidx.lifecycle.d0 lifecycle = p0Var.getLifecycle();
                boolean zP = h0VarA0.P(zBooleanValue) | h0VarA0.t0(list) | h0VarA0.t0(p0Var);
                Object objR0 = h0VarA0.r0();
                if (zP || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function1() { // from class: androidx.navigation.compose.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return m.l(p0Var, zBooleanValue, list, (s1) obj);
                        }
                    };
                    h0VarA0.h0(objR0);
                }
                y1.d(lifecycle, (Function1) objR0, h0VarA0, 0);
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.navigation.compose.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return m.n(list, collection, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r1 l(final androidx.navigation.p0 p0Var, final boolean z10, final List list, s1 s1Var) {
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0() { // from class: androidx.navigation.compose.i
            @Override // androidx.lifecycle.j0
            public final void k(androidx.lifecycle.o0 o0Var, d0.a aVar) {
                m.m(z10, list, p0Var, o0Var, aVar);
            }
        };
        p0Var.getLifecycle().c(j0Var);
        return new c(p0Var, j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(boolean z10, List list, androidx.navigation.p0 p0Var, androidx.lifecycle.o0 o0Var, d0.a aVar) {
        if (z10 && !list.contains(p0Var)) {
            list.add(p0Var);
        }
        if (aVar == d0.a.ON_START && !list.contains(p0Var)) {
            list.add(p0Var);
        }
        if (aVar == d0.a.ON_STOP) {
            list.remove(p0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(List list, Collection collection, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        k(list, collection, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static final Set o(d9 d9Var) {
        return (Set) d9Var.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    @qd.l
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final SnapshotStateList<androidx.navigation.p0> p(@qd.l Collection<androidx.navigation.p0> collection, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        Object obj;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(467378629, i10, -1, "androidx.navigation.compose.rememberVisibleList (DialogHost.kt:119)");
        }
        boolean zBooleanValue = ((Boolean) h0Var.f0(m2.a())).booleanValue();
        boolean zM = h0Var.M(collection);
        Object objR0 = h0Var.r0();
        if (!zM) {
            obj = objR0;
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                SnapshotStateList snapshotStateList = new SnapshotStateList();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : collection) {
                    if (zBooleanValue ? true : ((androidx.navigation.p0) obj2).getLifecycle().d().c(d0.b.STARTED)) {
                        arrayList.add(obj2);
                    }
                }
                snapshotStateList.addAll(arrayList);
                h0Var.h0(snapshotStateList);
                obj = snapshotStateList;
            }
        }
        SnapshotStateList<androidx.navigation.p0> snapshotStateList2 = (SnapshotStateList) obj;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return snapshotStateList2;
    }
}