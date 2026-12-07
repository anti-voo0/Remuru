package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.foundation.a5;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q;
import androidx.compose.runtime.y8;
import androidx.compose.ui.layout.j0;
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
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.p;
import kotlinx.coroutines.channels.s;

/* JADX INFO: compiled from: BasicTextContextMenuProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0011B_\u0012V\u0010\u000e\u001aR\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0002¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016Rd\u0010\u000e\u001aR\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0002¢\u0006\u0002\b\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR7\u0010\u0006\u001a\b\u0018\u00010\u001cR\u00020\u00002\f\u0010\u001d\u001a\b\u0018\u00010\u001cR\u00020\u00008B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/provider/c;", "Landroidx/compose/foundation/text/contextmenu/provider/l;", "Lkotlin/Function3;", "La0/h;", "Lkotlin/ParameterName;", "name", "session", "Landroidx/compose/foundation/text/contextmenu/provider/k;", "dataProvider", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/j0;", "anchorLayoutCoordinates", "", "Landroidx/compose/runtime/q;", "contextMenuBlock", "<init>", "(Lkotlin/jvm/functions/Function5;)V", "a", "(Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V", "h", "()V", "Lkotlin/jvm/functions/Function5;", "Landroidx/compose/foundation/a5;", "b", "Landroidx/compose/foundation/a5;", "mutatorMutex", "Landroidx/compose/foundation/text/contextmenu/provider/c$a;", "<set-?>", "c", "Landroidx/compose/runtime/e5;", "i", "()Landroidx/compose/foundation/text/contextmenu/provider/c$a;", "j", "(Landroidx/compose/foundation/text/contextmenu/provider/c$a;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nBasicTextContextMenuProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProvider\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,160:1\n85#2:161\n117#2,2:162\n*S KotlinDebug\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProvider\n*L\n123#1:161\n123#1:162,2\n*E\n"})
public final class c implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13418d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function5<a0.h, k, Function0<? extends j0>, h0, Integer, Unit> f13419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final a5 f13420b = new a5();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e5 f13421c = y8.g(null, null, 2, null);

    /* JADX INFO: compiled from: BasicTextContextMenuProvider.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/provider/c$a;", "La0/h;", "Landroidx/compose/foundation/text/contextmenu/provider/k;", "dataProvider", "<init>", "(Landroidx/compose/foundation/text/contextmenu/provider/c;Landroidx/compose/foundation/text/contextmenu/provider/k;)V", "", "close", "()V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/text/contextmenu/provider/k;", "b", "()Landroidx/compose/foundation/text/contextmenu/provider/k;", "Lkotlinx/coroutines/channels/p;", "Lkotlinx/coroutines/channels/p;", "channel", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a implements a0.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final k f13422a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final p<Unit> f13423b = s.d(0, null, null, 7, null);

        public a(@qd.l k kVar) {
            this.f13422a = kVar;
        }

        @qd.m
        public final Object a(@qd.l Continuation<? super Unit> continuation) {
            Object objX = this.f13423b.X(continuation);
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        }

        @qd.l
        public final k b() {
            return this.f13422a;
        }

        @Override // a0.h
        public void close() {
            this.f13423b.n(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BasicTextContextMenuProvider.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider$showTextContextMenu$2", f = "BasicTextContextMenuProvider.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13425a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a f13427c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a aVar, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f13427c = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return c.this.new b(this.f13427c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13425a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    c.this.j(this.f13427c);
                    a aVar = this.f13427c;
                    this.f13425a = 1;
                    if (aVar.a(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                c.this.j(null);
                return Unit.f107790a;
            } catch (Throwable th) {
                c.this.j(null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@qd.l Function5<? super a0.h, ? super k, ? super Function0<? extends j0>, ? super h0, ? super Integer, Unit> function5) {
        this.f13419a = function5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(c cVar, Function0 function0, int i10, h0 h0Var, int i11) {
        cVar.d(function0, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(c cVar, Function0 function0, int i10, h0 h0Var, int i11) {
        cVar.d(function0, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final a i() {
        return (a) this.f13421c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(a aVar) {
        this.f13421c.setValue(aVar);
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.l
    @qd.m
    public Object a(@qd.l k kVar, @qd.l Continuation<? super Unit> continuation) {
        Object objE = a5.e(this.f13420b, null, new b(new a(kVar), null), continuation, 1, null);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    @k0(endOffset = 5518, key = 723898654, startOffset = 5324)
    @q
    public final void d(@qd.l final Function0<? extends j0> function0, @qd.m h0 h0Var, final int i10) {
        int i11;
        final Function0<? extends j0> function02;
        h0 h0VarA0 = h0Var.a0(723898654);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(this) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(723898654, i11, -1, "androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider.ContextMenu (BasicTextContextMenuProvider.kt:137)");
            }
            a aVarI = i();
            if (aVarI == null) {
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                o7 o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.provider.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return c.e(this.f13412a, function0, i10, (h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            function02 = function0;
            this.f13419a.v(aVarI, aVarI.b(), function02, h0VarA0, Integer.valueOf((i11 << 6) & 896));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            function02 = function0;
            h0VarA0.E();
        }
        o7 o7VarC02 = h0VarA0.c0();
        if (o7VarC02 != null) {
            ((m6) o7VarC02).a(new Function2() { // from class: androidx.compose.foundation.text.contextmenu.provider.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return c.f(this.f13415a, function02, i10, (h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void h() {
        a aVarI = i();
        if (aVarI != null) {
            aVarI.close();
        }
    }
}