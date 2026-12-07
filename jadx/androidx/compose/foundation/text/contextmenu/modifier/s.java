package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t8;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.t0;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: TextContextMenuToolbarHandlerModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Be\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001e\u0010\n\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006\u0012\u001e\u0010\u000b\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u0006\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0015J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u0013R:\u0010\n\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R:\u0010\u000b\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010(\u001a\u0004\b1\u0010*\"\u0004\b2\u0010,R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010:\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010!R\u0016\u0010=\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/s;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/foundation/text/contextmenu/provider/k;", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "requester", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "onShow", "onHide", "Landroidx/compose/ui/layout/j0;", "Lo0/j;", "computeContentBounds", "<init>", "(Landroidx/compose/foundation/text/contextmenu/modifier/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "toolbarRequester", "Ec", "(Landroidx/compose/foundation/text/contextmenu/modifier/u;)V", "Pb", "()V", "Qb", "Dc", "yc", "destinationCoordinates", "Lo0/g;", "H5", "(Landroidx/compose/ui/layout/j0;)J", "Oa", "(Landroidx/compose/ui/layout/j0;)Lo0/j;", "La0/d;", "o", "()La0/d;", "s", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "xc", "()Landroidx/compose/foundation/text/contextmenu/modifier/u;", "Cc", "t", "Lkotlin/jvm/functions/Function1;", "wc", "()Lkotlin/jvm/functions/Function1;", "Bc", "(Lkotlin/jvm/functions/Function1;)V", "u", "vc", "Ac", "v", "tc", "zc", "Lkotlinx/coroutines/m2;", "w", "Lkotlinx/coroutines/m2;", "textToolbarJob", "x", "Landroidx/compose/runtime/d9;", "uc", "derivedData", "y", "Lo0/j;", "previousContentBounds", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextContextMenuToolbarHandlerModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuToolbarHandlerModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,259:1\n85#2:260\n*S KotlinDebug\n*F\n+ 1 TextContextMenuToolbarHandlerModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuToolbarHandlerNode\n*L\n166#1:260\n*E\n"})
public final class s extends androidx.compose.ui.node.m implements androidx.compose.ui.node.h, androidx.compose.foundation.text.contextmenu.provider.k {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f13396z = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private u f13397s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private Function1<? super Continuation<? super Unit>, ? extends Object> f13398t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private Function1<? super Continuation<? super Unit>, ? extends Object> f13399u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private Function1<? super j0, o0.j> f13400v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private m2 f13401w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final d9 f13402x = t8.e(new Function0() { // from class: androidx.compose.foundation.text.contextmenu.modifier.r
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return s.sc(this.f13395a);
        }
    });

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private o0.j f13403y;

    /* JADX INFO: compiled from: TextContextMenuToolbarHandlerModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1", f = "TextContextMenuToolbarHandlerModifier.kt", i = {}, l = {HttpStatus.SC_RESET_CONTENT, 206, 208, 208}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f13404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f13405b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.contextmenu.provider.l f13407d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.foundation.text.contextmenu.provider.l lVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13407d = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return s.this.new a(this.f13407d, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x005f, code lost:
        
            if (r7.invoke(r6) == r0) goto L37;
         */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            Function1<Continuation<? super Unit>, Object> function1Vc;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13405b;
            try {
            } catch (Throwable th2) {
                Function1<Continuation<? super Unit>, Object> function1Vc2 = s.this.vc();
                if (function1Vc2 == null) {
                    throw th2;
                }
                this.f13404a = th2;
                this.f13405b = 4;
                if (function1Vc2.invoke(this) != coroutineSingletons) {
                    th = th2;
                }
                return coroutineSingletons;
            }
            if (i10 == 0) {
                ResultKt.n(obj);
                Function1<Continuation<? super Unit>, Object> function1Wc = s.this.wc();
                if (function1Wc != null) {
                    this.f13405b = 1;
                    if (function1Wc.invoke(this) == coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    if (i10 == 2) {
                        ResultKt.n(obj);
                        function1Vc = s.this.vc();
                        if (function1Vc != null) {
                            this.f13405b = 3;
                        }
                        return Unit.f107790a;
                    }
                    if (i10 == 3) {
                        ResultKt.n(obj);
                        return Unit.f107790a;
                    }
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) this.f13404a;
                    ResultKt.n(obj);
                    throw th;
                }
                ResultKt.n(obj);
            }
            androidx.compose.foundation.text.contextmenu.provider.l lVar = this.f13407d;
            s sVar = s.this;
            this.f13405b = 2;
            if (lVar.a(sVar, this) != coroutineSingletons) {
                function1Vc = s.this.vc();
                if (function1Vc != null) {
                }
                return Unit.f107790a;
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public s(@qd.l u uVar, @qd.m Function1<? super Continuation<? super Unit>, ? extends Object> function1, @qd.m Function1<? super Continuation<? super Unit>, ? extends Object> function12, @qd.l Function1<? super j0, o0.j> function13) {
        this.f13397s = uVar;
        this.f13398t = function1;
        this.f13399u = function12;
        this.f13400v = function13;
        o0.j.f114495e.getClass();
        this.f13403y = o0.j.f114497g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a0.d sc(s sVar) {
        if (sVar.Lb()) {
            return n.d(sVar);
        }
        a0.d.f11b.getClass();
        return a0.d.a();
    }

    private final a0.d uc() {
        return (a0.d) this.f13402x.getValue();
    }

    public final void Ac(@qd.m Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        this.f13399u = function1;
    }

    public final void Bc(@qd.m Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        this.f13398t = function1;
    }

    public final void Cc(@qd.l u uVar) {
        this.f13397s = uVar;
    }

    public final void Dc() {
        androidx.compose.foundation.text.contextmenu.provider.l lVar;
        if (Lb()) {
            m2 m2Var = this.f13401w;
            if ((m2Var == null || !m2Var.isActive()) && (lVar = (androidx.compose.foundation.text.contextmenu.provider.l) androidx.compose.ui.node.i.a(this, androidx.compose.foundation.text.contextmenu.provider.o.f())) != null) {
                this.f13401w = kotlinx.coroutines.k.f(Bb(), null, t0.UNDISPATCHED, new a(lVar, null), 1, null);
            }
        }
    }

    public final void Ec(@qd.l u uVar) {
        this.f13397s.e(null);
        this.f13397s = uVar;
        uVar.e(this);
        this.f13397s.f(Lb() ? t.Attached : t.Detached);
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.k
    public long H5(@qd.l j0 j0Var) {
        return Oa(j0Var).E();
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.k
    @qd.l
    public o0.j Oa(@qd.l j0 j0Var) {
        if (!Lb()) {
            return this.f13403y;
        }
        o0.j jVarInvoke = this.f13400v.invoke(j0Var);
        if (jVarInvoke == null) {
            return this.f13403y;
        }
        this.f13403y = jVarInvoke;
        return jVarInvoke;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        this.f13397s.f(t.Attached);
        this.f13397s.e(this);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.f13397s.f(t.Detached);
        this.f13397s.e(null);
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.k
    @qd.l
    public a0.d o() {
        return uc();
    }

    @qd.l
    public final Function1<j0, o0.j> tc() {
        return this.f13400v;
    }

    @qd.m
    public final Function1<Continuation<? super Unit>, Object> vc() {
        return this.f13399u;
    }

    @qd.m
    public final Function1<Continuation<? super Unit>, Object> wc() {
        return this.f13398t;
    }

    @qd.l
    public final u xc() {
        return this.f13397s;
    }

    public final void yc() {
        m2 m2Var = this.f13401w;
        if (m2Var == null) {
            return;
        }
        m2.a.b(m2Var, null, 1, null);
        this.f13401w = null;
    }

    public final void zc(@qd.l Function1<? super j0, o0.j> function1) {
        this.f13400v = function1;
    }
}