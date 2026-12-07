package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.a1;
import androidx.compose.ui.input.pointer.n0;
import androidx.compose.ui.layout.j0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u0000  2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002!\"B<\u00123\u0010\f\u001a/\b\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u0012\u001a\u00020\n23\u0010\f\u001a/\b\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016RC\u0010\f\u001a/\b\u0001\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R/\u0010\u001f\u001a\u0004\u0018\u00010\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0016¨\u0006#"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/j;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/v;", "Lkotlin/Function2;", "Lo0/g;", "Lkotlin/ParameterName;", "name", "clickLocation", "Lkotlin/coroutines/Continuation;", "", "", "onPreShowContextMenu", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "localClickOffset", "wc", "(J)V", "xc", "Landroidx/compose/ui/layout/j0;", "coordinates", "t0", "(Landroidx/compose/ui/layout/j0;)V", "s", "Lkotlin/jvm/functions/Function2;", "<set-?>", "t", "Landroidx/compose/runtime/e5;", "uc", "()Landroidx/compose/ui/layout/j0;", "vc", "localCoordinates", "u", "c", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextContextMenuGesturesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuGesturesModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,125:1\n85#2:126\n117#2,2:127\n*S KotlinDebug\n*F\n+ 1 TextContextMenuGesturesModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureNode\n*L\n89#1:126\n89#1:127,2\n*E\n"})
final class j extends androidx.compose.ui.node.m implements androidx.compose.ui.node.h, androidx.compose.ui.node.v {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private Function2<? super o0.g, ? super Continuation<? super Unit>, ? extends Object> f13375s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final e5 f13376t = t8.k(null, t8.o());

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final String f13374v = "Tried to open context menu before the anchor was placed.";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private static final c f13373u = new c();

    /* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.modifier.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final /* synthetic */ class C0103a extends FunctionReferenceImpl implements Function1<o0.g, Unit> {
            C0103a(Object obj) {
                super(1, obj, j.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0);
            }

            public final void i(long j10) {
                ((j) this.receiver).wc(j10);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(o0.g gVar) {
                i(gVar.B());
                return Unit.f107790a;
            }
        }

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            Object objC = androidx.compose.foundation.text.contextmenu.gestures.a.c(n0Var, new C0103a(j.this), continuation);
            return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/j$b;", "Landroidx/compose/foundation/text/contextmenu/provider/k;", "Lo0/g;", "localClickOffset", "<init>", "(Landroidx/compose/foundation/text/contextmenu/modifier/j;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/j0;", "destinationCoordinates", "H5", "(Landroidx/compose/ui/layout/j0;)J", "Lo0/j;", "Oa", "(Landroidx/compose/ui/layout/j0;)Lo0/j;", "La0/d;", "o", "()La0/d;", "a", "J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextContextMenuGesturesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuGesturesModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureNode$ClickTextContextMenuDataProvider\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,125:1\n72#2,5:126\n*S KotlinDebug\n*F\n+ 1 TextContextMenuGesturesModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/TextContextMenuGestureNode$ClickTextContextMenuDataProvider\n*L\n115#1:126,5\n*E\n"})
    private final class b implements androidx.compose.foundation.text.contextmenu.provider.k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f13378a;

        public /* synthetic */ b(j jVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(j10);
        }

        @Override // androidx.compose.foundation.text.contextmenu.provider.k
        public long H5(@qd.l j0 j0Var) {
            j0 j0VarUc = j.this.uc();
            if (j0VarUc != null) {
                return j0Var.w0(j0VarUc, this.f13378a);
            }
            androidx.compose.foundation.internal.g.j("Tried to open context menu before the anchor was placed.");
            throw new KotlinNothingValueException();
        }

        @Override // androidx.compose.foundation.text.contextmenu.provider.k
        @qd.l
        public o0.j Oa(@qd.l j0 j0Var) {
            long jH5 = H5(j0Var);
            o0.n.f114514b.getClass();
            return o0.k.c(jH5, o0.n.f114515c);
        }

        @Override // androidx.compose.foundation.text.contextmenu.provider.k
        @qd.l
        public a0.d o() {
            return n.d(j.this);
        }

        private b(long j10) {
            this.f13378a = j10;
        }
    }

    /* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/j$c;", "", "<init>", "()V", "", "MESSAGE", "Ljava/lang/String;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class c {
        private c() {
        }

        public c(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: TextContextMenuGesturesModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGestureNode$tryShowContextMenu$1", f = "TextContextMenuGesturesModifier.kt", i = {}, l = {w.T1, 108}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13380a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f13382c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.text.contextmenu.provider.l f13383d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b f13384e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j10, androidx.compose.foundation.text.contextmenu.provider.l lVar, b bVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f13382c = j10;
            this.f13383d = lVar;
            this.f13384e = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return j.this.new d(this.f13382c, this.f13383d, this.f13384e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
        
            if (r7.a(r1, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13380a;
            if (i10 == 0) {
                ResultKt.n(obj);
                Function2 function2 = j.this.f13375s;
                if (function2 != null) {
                    o0.g gVarD = o0.g.d(this.f13382c);
                    this.f13380a = 1;
                    if (function2.invoke(gVarD, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                ResultKt.n(obj);
            }
            androidx.compose.foundation.text.contextmenu.provider.l lVar = this.f13383d;
            b bVar = this.f13384e;
            this.f13380a = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public j(@qd.m Function2<? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f13375s = function2;
        gc(a1.a(new a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j0 uc() {
        return (j0) this.f13376t.getValue();
    }

    private final void vc(j0 j0Var) {
        this.f13376t.setValue(j0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wc(long j10) {
        androidx.compose.foundation.text.contextmenu.provider.l lVar = (androidx.compose.foundation.text.contextmenu.provider.l) androidx.compose.ui.node.i.a(this, androidx.compose.foundation.text.contextmenu.provider.o.e());
        if (lVar == null) {
            return;
        }
        kotlinx.coroutines.k.f(Bb(), null, null, new d(j10, lVar, new b(this, j10, null), null), 3, null);
    }

    @Override // androidx.compose.ui.node.v
    public void t0(@qd.l j0 j0Var) {
        vc(j0Var);
    }

    public final void xc(@qd.m Function2<? super o0.g, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f13375s = function2;
    }
}