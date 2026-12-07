package androidx.compose.foundation;

import android.view.View;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.t8;
import androidx.compose.ui.g0;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Magnifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u009b\u0001\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t\u0012\u001b\b\u0002\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u008f\u0001\u0010 \u001a\u00020\r2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t2\u0019\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u000f\u0010#\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010\u001dJ\u000f\u0010$\u001a\u00020\rH\u0016¢\u0006\u0004\b$\u0010\u001dJ\u0013\u0010&\u001a\u00020\r*\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\r2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0013\u0010-\u001a\u00020\r*\u00020,H\u0016¢\u0006\u0004\b-\u0010.R3\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R5\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u00102\"\u0004\b7\u00104R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00100\u001a\u0004\b9\u00102\"\u0004\b:\u00104R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010<\u001a\u0004\bN\u0010>\"\u0004\bO\u0010@R\"\u0010\u0016\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010<\u001a\u0004\bQ\u0010>\"\u0004\bR\u0010@R\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010B\u001a\u0004\bT\u0010D\"\u0004\bU\u0010FR\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR/\u0010m\u001a\u0004\u0018\u00010(2\b\u0010g\u001a\u0004\u0018\u00010(8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010+R\u001e\u0010q\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010s\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010HR\u0018\u0010v\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010uR\u001e\u0010z\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010|\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b{\u0010J¨\u0006}"}, d2 = {"Landroidx/compose/foundation/n4;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/v;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/node/s1;", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/e;", "Lo0/g;", "Lkotlin/ExtensionFunctionType;", "sourceCenter", "magnifierCenter", "Landroidx/compose/ui/unit/m;", "", "onSizeChanged", "", "zoom", "", "useTextDefault", "size", "Landroidx/compose/ui/unit/i;", "cornerRadius", "elevation", "clippingEnabled", "Landroidx/compose/foundation/m5;", "platformMagnifierFactory", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "zc", "()V", "Mc", "Nc", "Lc", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLkotlin/jvm/functions/Function1;Landroidx/compose/foundation/m5;)V", "Pb", "Qb", "X7", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Landroidx/compose/ui/layout/j0;", "coordinates", "t0", "(Landroidx/compose/ui/layout/j0;)V", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "p", "Lkotlin/jvm/functions/Function1;", "vc", "()Lkotlin/jvm/functions/Function1;", "Ic", "(Lkotlin/jvm/functions/Function1;)V", "q", "rc", "Ec", "r", "sc", "Fc", "s", "F", "xc", "()F", "Kc", "(F)V", "t", "Z", "wc", "()Z", "Jc", "(Z)V", "u", "J", "uc", "()J", "Hc", "(J)V", "v", "pc", "Bc", "w", "qc", "Cc", "x", "oc", "Ac", "y", "Landroidx/compose/foundation/m5;", "tc", "()Landroidx/compose/foundation/m5;", "Gc", "(Landroidx/compose/foundation/m5;)V", "Landroid/view/View;", "z", "Landroid/view/View;", "view", "A", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/foundation/l5;", "B", "Landroidx/compose/foundation/l5;", "magnifier", "<set-?>", "C", "Landroidx/compose/runtime/e5;", "O", "()Landroidx/compose/ui/layout/j0;", "Dc", "layoutCoordinates", "Landroidx/compose/runtime/d9;", "D", "Landroidx/compose/runtime/d9;", "anchorPositionInRootState", "E", "sourceCenterInRoot", "Landroidx/compose/ui/unit/v;", "Landroidx/compose/ui/unit/v;", "previousSize", "Lkotlinx/coroutines/channels/p;", "G", "Lkotlinx/coroutines/channels/p;", "drawSignalChannel", "mc", "anchorPositionInRoot", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Magnifier.android.kt\nandroidx/compose/foundation/MagnifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,496:1\n85#2:497\n117#2,2:498\n1#3:500\n273#4:501\n273#4:502\n*S KotlinDebug\n*F\n+ 1 Magnifier.android.kt\nandroidx/compose/foundation/MagnifierNode\n*L\n282#1:497\n282#1:498,2\n427#1:501\n434#1:502\n*E\n"})
public final class n4 extends g0.d implements androidx.compose.ui.node.v, androidx.compose.ui.node.t, androidx.compose.ui.node.k2, androidx.compose.ui.node.s1 {
    public static final int H = 8;

    @qd.m
    private androidx.compose.ui.unit.e A;

    @qd.m
    private l5 B;

    @qd.l
    private final androidx.compose.runtime.e5 C;

    @qd.m
    private d9<o0.g> D;
    private long E;

    @qd.m
    private androidx.compose.ui.unit.v F;

    @qd.m
    private kotlinx.coroutines.channels.p<Unit> G;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.unit.e, o0.g> f12253p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private Function1<? super androidx.compose.ui.unit.e, o0.g> f12254q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private Function1<? super androidx.compose.ui.unit.m, Unit> f12255r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f12256s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f12257t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f12258u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f12259v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f12260w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f12261x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private m5 f12262y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private View f12263z;

    /* JADX INFO: compiled from: Magnifier.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.MagnifierNode$onAttach$1", f = "Magnifier.android.kt", i = {}, l = {382, 386}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12264a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public static Unit j(long j10) {
            return Unit.f107790a;
        }

        private static final Unit n(long j10) {
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return n4.this.new a(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
        
            if (androidx.compose.runtime.b4.d(r5, r4) == r0) goto L20;
         */
        /* JADX WARN: Path cross not found for [B:13:0x0027, B:16:0x0030], limit reached: 23 */
        /* JADX WARN: Path cross not found for [B:16:0x0030, B:13:0x0027], limit reached: 23 */
        /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0036 -> B:11:0x001f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0043 -> B:21:0x0046). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.channels.p pVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12264a;
            if (i10 == 0) {
                ResultKt.n(obj);
                pVar = n4.this.G;
                if (pVar != null) {
                }
                if (n4.this.B == null) {
                }
                return coroutineSingletons;
            }
            if (i10 == 1) {
                ResultKt.n(obj);
                if (n4.this.B == null) {
                }
                return coroutineSingletons;
            }
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            l5 l5Var = n4.this.B;
            if (l5Var != null) {
                l5Var.d();
            }
            pVar = n4.this.G;
            if (pVar != null) {
                this.f12264a = 1;
                if (pVar.X(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (n4.this.B == null) {
                m4 m4Var = new m4();
                this.f12264a = 2;
            } else {
                pVar = n4.this.G;
                if (pVar != null) {
                }
                if (n4.this.B == null) {
                }
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ n4(Function1 function1, Function1 function12, Function1 function13, float f10, boolean z10, long j10, float f11, float f12, boolean z11, m5 m5Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function12, function13, f10, z10, j10, f11, f12, z11, m5Var);
    }

    private final void Dc(androidx.compose.ui.layout.j0 j0Var) {
        this.C.setValue(j0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void Mc() {
        long jW;
        androidx.compose.ui.unit.e eVarA = this.A;
        if (eVarA == null) {
            eVarA = androidx.compose.ui.node.k.z(this).a();
            this.A = eVarA;
        }
        long jB = this.f12253p.invoke(eVarA).B();
        if ((jB & 9223372034707292159L) == o0.d.f114479d || (mc() & 9223372034707292159L) == o0.d.f114479d) {
            o0.g.f114490b.getClass();
            this.E = o0.g.f114493e;
            l5 l5Var = this.B;
            if (l5Var != null) {
                l5Var.dismiss();
                return;
            }
            return;
        }
        this.E = o0.g.w(mc(), jB);
        Function1<? super androidx.compose.ui.unit.e, o0.g> function1 = this.f12254q;
        if (function1 != null) {
            o0.g gVarD = o0.g.d(function1.invoke(eVarA).B());
            if ((gVarD.B() & 9223372034707292159L) == o0.d.f114479d) {
                gVarD = null;
            }
            if (gVarD != null) {
                jW = o0.g.w(mc(), gVarD.B());
            } else {
                o0.g.f114490b.getClass();
                jW = o0.g.f114493e;
            }
        }
        long j10 = jW;
        if (this.B == null) {
            zc();
        }
        l5 l5Var2 = this.B;
        if (l5Var2 != null) {
            l5Var2.c(this.E, j10, this.f12256s);
        }
        Nc();
    }

    private final void Nc() {
        androidx.compose.ui.unit.e eVar;
        l5 l5Var = this.B;
        if (l5Var == null || (eVar = this.A) == null || androidx.compose.ui.unit.v.g(l5Var.b(), this.F)) {
            return;
        }
        Function1<? super androidx.compose.ui.unit.m, Unit> function1 = this.f12255r;
        if (function1 != null) {
            function1.invoke(androidx.compose.ui.unit.m.c(eVar.O0(androidx.compose.ui.unit.w.h(l5Var.b()))));
        }
        this.F = androidx.compose.ui.unit.v.b(l5Var.b());
    }

    private final androidx.compose.ui.layout.j0 O() {
        return (androidx.compose.ui.layout.j0) this.C.getValue();
    }

    public static Unit gc(n4 n4Var) {
        n4Var.Mc();
        return Unit.f107790a;
    }

    public static o0.g hc(n4 n4Var) {
        return o0.g.d(n4Var.E);
    }

    private static final o0.g lc(n4 n4Var) {
        return o0.g.d(n4Var.E);
    }

    private final long mc() {
        if (this.D == null) {
            this.D = t8.e(new Function0() { // from class: androidx.compose.foundation.l4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return n4.nc(this.f9728a);
                }
            });
        }
        d9<o0.g> d9Var = this.D;
        if (d9Var != null) {
            return d9Var.getValue().B();
        }
        o0.g.f114490b.getClass();
        return o0.g.f114493e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g nc(n4 n4Var) {
        long jH;
        androidx.compose.ui.layout.j0 j0VarO = n4Var.O();
        if (j0VarO != null) {
            jH = androidx.compose.ui.layout.k0.h(j0VarO);
        } else {
            o0.g.f114490b.getClass();
            jH = o0.g.f114493e;
        }
        return o0.g.d(jH);
    }

    private static final Unit yc(n4 n4Var) {
        n4Var.Mc();
        return Unit.f107790a;
    }

    private final void zc() {
        l5 l5Var = this.B;
        if (l5Var != null) {
            l5Var.dismiss();
        }
        View viewA = this.f12263z;
        if (viewA == null) {
            viewA = androidx.compose.ui.node.l.a(this);
        }
        View view = viewA;
        this.f12263z = view;
        androidx.compose.ui.unit.e eVarA = this.A;
        if (eVarA == null) {
            eVarA = androidx.compose.ui.node.k.z(this).a();
        }
        androidx.compose.ui.unit.e eVar = eVarA;
        this.A = eVar;
        this.B = this.f12262y.a(view, this.f12257t, this.f12258u, this.f12259v, this.f12260w, this.f12261x, eVar, this.f12256s);
        Nc();
    }

    public final void Ac(boolean z10) {
        this.f12261x = z10;
    }

    public final void Bc(float f10) {
        this.f12259v = f10;
    }

    public final void Cc(float f10) {
        this.f12260w = f10;
    }

    public final void Ec(@qd.m Function1<? super androidx.compose.ui.unit.e, o0.g> function1) {
        this.f12254q = function1;
    }

    public final void Fc(@qd.m Function1<? super androidx.compose.ui.unit.m, Unit> function1) {
        this.f12255r = function1;
    }

    public final void Gc(@qd.l m5 m5Var) {
        this.f12262y = m5Var;
    }

    public final void Hc(long j10) {
        this.f12258u = j10;
    }

    public final void Ic(@qd.l Function1<? super androidx.compose.ui.unit.e, o0.g> function1) {
        this.f12253p = function1;
    }

    public final void Jc(boolean z10) {
        this.f12257t = z10;
    }

    public final void Kc(float f10) {
        this.f12256s = f10;
    }

    public final void Lc(@qd.l Function1<? super androidx.compose.ui.unit.e, o0.g> function1, @qd.m Function1<? super androidx.compose.ui.unit.e, o0.g> function12, float f10, boolean z10, long j10, float f11, float f12, boolean z11, @qd.m Function1<? super androidx.compose.ui.unit.m, Unit> function13, @qd.l m5 m5Var) {
        float f13 = this.f12256s;
        long j11 = this.f12258u;
        float f14 = this.f12259v;
        boolean z12 = this.f12257t;
        float f15 = this.f12260w;
        boolean z13 = this.f12261x;
        m5 m5Var2 = this.f12262y;
        View view = this.f12263z;
        androidx.compose.ui.unit.e eVar = this.A;
        this.f12253p = function1;
        this.f12254q = function12;
        this.f12256s = f10;
        this.f12257t = z10;
        this.f12258u = j10;
        this.f12259v = f11;
        this.f12260w = f12;
        this.f12261x = z11;
        this.f12255r = function13;
        this.f12262y = m5Var;
        View viewA = androidx.compose.ui.node.l.a(this);
        androidx.compose.ui.unit.e eVarA = androidx.compose.ui.node.k.z(this).a();
        if (this.B != null && ((!o4.a(f10, f13) && !m5Var.b()) || !androidx.compose.ui.unit.m.l(j10, j11) || !androidx.compose.ui.unit.i.l(f11, f14) || !androidx.compose.ui.unit.i.l(f12, f15) || z10 != z12 || z11 != z13 || !Intrinsics.g(m5Var, m5Var2) || !viewA.equals(view) || !Intrinsics.g(eVarA, eVar))) {
            zc();
        }
        Mc();
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        X7();
        this.G = kotlinx.coroutines.channels.s.d(0, null, null, 7, null);
        kotlinx.coroutines.k.f(Bb(), null, kotlinx.coroutines.t0.UNDISPATCHED, new a(null), 1, null);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        l5 l5Var = this.B;
        if (l5Var != null) {
            l5Var.dismiss();
        }
        this.B = null;
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        kotlinx.coroutines.channels.p<Unit> pVar = this.G;
        if (pVar != null) {
            pVar.n(Unit.f107790a);
        }
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        androidx.compose.ui.node.t1.a(this, new Function0() { // from class: androidx.compose.foundation.j4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return n4.gc(this.f9679a);
            }
        });
    }

    public final boolean oc() {
        return this.f12261x;
    }

    public final float pc() {
        return this.f12259v;
    }

    public final float qc() {
        return this.f12260w;
    }

    @qd.m
    public final Function1<androidx.compose.ui.unit.e, o0.g> rc() {
        return this.f12254q;
    }

    @qd.m
    public final Function1<androidx.compose.ui.unit.m, Unit> sc() {
        return this.f12255r;
    }

    @Override // androidx.compose.ui.node.v
    public void t0(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        Dc(j0Var);
    }

    @qd.l
    public final m5 tc() {
        return this.f12262y;
    }

    public final long uc() {
        return this.f12258u;
    }

    @qd.l
    public final Function1<androidx.compose.ui.unit.e, o0.g> vc() {
        return this.f12253p;
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        k0Var.b(o4.b(), new Function0() { // from class: androidx.compose.foundation.k4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return n4.hc(this.f9708a);
            }
        });
    }

    public final boolean wc() {
        return this.f12257t;
    }

    public final float xc() {
        return this.f12256s;
    }

    private n4(Function1<? super androidx.compose.ui.unit.e, o0.g> function1, Function1<? super androidx.compose.ui.unit.e, o0.g> function12, Function1<? super androidx.compose.ui.unit.m, Unit> function13, float f10, boolean z10, long j10, float f11, float f12, boolean z11, m5 m5Var) {
        this.f12253p = function1;
        this.f12254q = function12;
        this.f12255r = function13;
        this.f12256s = f10;
        this.f12257t = z10;
        this.f12258u = j10;
        this.f12259v = f11;
        this.f12260w = f12;
        this.f12261x = z11;
        this.f12262y = m5Var;
        this.C = t8.k(null, t8.o());
        o0.g.f114490b.getClass();
        this.E = o0.g.f114493e;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public n4(Function1 function1, Function1 function12, Function1 function13, float f10, boolean z10, long j10, float f11, float f12, boolean z11, m5 m5Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        function12 = (i10 & 2) != 0 ? null : function12;
        function13 = (i10 & 4) != 0 ? null : function13;
        f10 = (i10 & 8) != 0 ? Float.NaN : f10;
        z10 = (i10 & 16) != 0 ? false : z10;
        if ((i10 & 32) != 0) {
            androidx.compose.ui.unit.m.f37250b.getClass();
            j10 = androidx.compose.ui.unit.m.f37252d;
        }
        if ((i10 & 64) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 128) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f12 = androidx.compose.ui.unit.i.f37238e;
        }
        long j11 = j10;
        this(function1, function12, function13, f10, z10, j11, f11, f12, (i10 & 256) != 0 ? true : z11, (i10 & 512) != 0 ? m5.f12218a.a() : m5Var);
    }
}