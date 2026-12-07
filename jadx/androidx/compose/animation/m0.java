package androidx.compose.animation;

import androidx.compose.animation.core.n3;
import androidx.compose.runtime.d9;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001aJ#\u0010%\u001a\u00020$*\u00020\u001f2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b'\u0010\u001aR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R:\u0010\b\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R:\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b5\u00101\"\u0004\b6\u00103R:\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005R\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010/\u001a\u0004\b8\u00101\"\u0004\b9\u00103R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010W\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR$\u0010\\\u001a\u00020\"2\u0006\u0010X\u001a\u00020\"8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bY\u0010V\"\u0004\bZ\u0010[R$\u0010d\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR4\u0010m\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060g0e¢\u0006\u0002\bh8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR4\u0010p\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0g0e¢\u0006\u0002\bh8\u0006¢\u0006\f\n\u0004\bn\u0010j\u001a\u0004\bo\u0010lR\u0013\u0010r\u001a\u0004\u0018\u00010]8F¢\u0006\u0006\u001a\u0004\bq\u0010a¨\u0006s"}, d2 = {"Landroidx/compose/animation/m0;", "Landroidx/compose/animation/b1;", "Landroidx/compose/animation/core/n3;", "Landroidx/compose/animation/i0;", "transition", "Landroidx/compose/animation/core/n3$a;", "Landroidx/compose/ui/unit/v;", "Landroidx/compose/animation/core/s;", "sizeAnimation", "Landroidx/compose/ui/unit/r;", "offsetAnimation", "slideAnimation", "Landroidx/compose/animation/n0;", "enter", "Landroidx/compose/animation/p0;", "exit", "Lkotlin/Function0;", "", "isEnabled", "Landroidx/compose/animation/y0;", "graphicsLayerBlock", "<init>", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/y0;)V", "targetState", "fullSize", "Cc", "(Landroidx/compose/animation/i0;J)J", "", "Pb", "()V", "Ec", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Dc", "q", "Landroidx/compose/animation/core/n3;", "qc", "()Landroidx/compose/animation/core/n3;", "Bc", "(Landroidx/compose/animation/core/n3;)V", "r", "Landroidx/compose/animation/core/n3$a;", "mc", "()Landroidx/compose/animation/core/n3$a;", "zc", "(Landroidx/compose/animation/core/n3$a;)V", "s", "lc", "yc", "t", "oc", "Ac", "u", "Landroidx/compose/animation/n0;", "ic", "()Landroidx/compose/animation/n0;", "uc", "(Landroidx/compose/animation/n0;)V", "v", "Landroidx/compose/animation/p0;", "jc", "()Landroidx/compose/animation/p0;", "vc", "(Landroidx/compose/animation/p0;)V", "w", "Lkotlin/jvm/functions/Function0;", "rc", "()Lkotlin/jvm/functions/Function0;", "tc", "(Lkotlin/jvm/functions/Function0;)V", "x", "Landroidx/compose/animation/y0;", "kc", "()Landroidx/compose/animation/y0;", "wc", "(Landroidx/compose/animation/y0;)V", "y", "Z", "lookaheadConstraintsAvailable", "z", "J", "lookaheadSize", "value", "A", "xc", "(J)V", "lookaheadConstraints", "Landroidx/compose/ui/e;", "B", "Landroidx/compose/ui/e;", "hc", "()Landroidx/compose/ui/e;", "sc", "(Landroidx/compose/ui/e;)V", "currentAlignment", "Lkotlin/Function1;", "Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/core/z0;", "Lkotlin/ExtensionFunctionType;", "C", "Lkotlin/jvm/functions/Function1;", "nc", "()Lkotlin/jvm/functions/Function1;", "sizeTransitionSpec", "D", "pc", "slideSpec", "gc", "alignment", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionModifierNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1464:1\n30#2:1465\n30#2:1471\n80#3:1466\n85#3:1468\n90#3:1470\n80#3:1472\n85#3:1474\n90#3:1476\n54#4:1467\n59#4:1469\n54#4:1473\n59#4:1475\n1#5:1477\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/EnterExitTransitionModifierNode\n*L\n1259#1:1465\n1270#1:1471\n1259#1:1466\n1262#1:1468\n1262#1:1470\n1270#1:1472\n1287#1:1474\n1287#1:1476\n1262#1:1467\n1262#1:1469\n1287#1:1473\n1287#1:1475\n*E\n"})
final class m0 extends b1 {

    @qd.m
    private androidx.compose.ui.e B;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private n3<i0> f7351q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private n3<i0>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> f7352r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> f7353s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> f7354t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private n0 f7355u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private p0 f7356v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private Function0<Boolean> f7357w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private y0 f7358x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f7359y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f7360z = s.e();
    private long A = androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null);

    @qd.l
    private final Function1<n3.b<i0>, androidx.compose.animation.core.z0<androidx.compose.ui.unit.v>> C = new i();

    @qd.l
    private final Function1<n3.b<i0>, androidx.compose.animation.core.z0<androidx.compose.ui.unit.r>> D = new j();

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7361a;

        static {
            int[] iArr = new int[i0.values().length];
            try {
                iArr[i0.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i0.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i0.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f7361a = iArr;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f7362b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.layout.t2 t2Var) {
            super(1);
            this.f7362b = t2Var;
        }

        public final void d(t2.a aVar) {
            t2.a.P(aVar, this.f7362b, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f7363b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f7364c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f7365d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<j3, Unit> f7366e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(androidx.compose.ui.layout.t2 t2Var, long j10, long j11, Function1<? super j3, Unit> function1) {
            super(1);
            this.f7363b = t2Var;
            this.f7364c = j10;
            this.f7365d = j11;
            this.f7366e = function1;
        }

        public final void d(t2.a aVar) {
            androidx.compose.ui.layout.t2 t2Var = this.f7363b;
            long j10 = this.f7364c;
            long j11 = this.f7365d;
            aVar.C0(t2Var, ((int) (j10 >> 32)) + ((int) (j11 >> 32)), ((int) (j10 & 4294967295L)) + ((int) (j11 & 4294967295L)), 0.0f, this.f7366e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f7367b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.ui.layout.t2 t2Var) {
            super(1);
            this.f7367b = t2Var;
        }

        public final void d(t2.a aVar) {
            t2.a.P(aVar, this.f7367b, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/i0;", "it", "Landroidx/compose/ui/unit/v;", "d", "(Landroidx/compose/animation/i0;)J"}, k = 3, mv = {2, 1, 0})
    static final class e extends Lambda implements Function1<i0, androidx.compose.ui.unit.v> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f7369c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j10) {
            super(1);
            this.f7369c = j10;
        }

        public final long d(i0 i0Var) {
            return m0.this.Cc(i0Var, this.f7369c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.v invoke(i0 i0Var) {
            return androidx.compose.ui.unit.v.b(d(i0Var));
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/i0;", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/ui/unit/r;", "d", "(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;"}, k = 3, mv = {2, 1, 0})
    static final class f extends Lambda implements Function1<n3.b<i0>, androidx.compose.animation.core.z0<androidx.compose.ui.unit.r>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final f f7370b = new f(1);

        f() {
            super(1);
        }

        public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> d(n3.b<i0> bVar) {
            return l0.f7298d;
        }

        @Override // kotlin.jvm.functions.Function1
        public androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> invoke(n3.b<i0> bVar) {
            return l0.f7298d;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/i0;", "it", "Landroidx/compose/ui/unit/r;", "d", "(Landroidx/compose/animation/i0;)J"}, k = 3, mv = {2, 1, 0})
    static final class g extends Lambda implements Function1<i0, androidx.compose.ui.unit.r> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f7372c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(long j10) {
            super(1);
            this.f7372c = j10;
        }

        public final long d(i0 i0Var) {
            return m0.this.Ec(i0Var, this.f7372c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.r invoke(i0 i0Var) {
            return androidx.compose.ui.unit.r.c(d(i0Var));
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/i0;", "it", "Landroidx/compose/ui/unit/r;", "d", "(Landroidx/compose/animation/i0;)J"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function1<i0, androidx.compose.ui.unit.r> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f7374c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(long j10) {
            super(1);
            this.f7374c = j10;
        }

        public final long d(i0 i0Var) {
            return m0.this.Dc(i0Var, this.f7374c);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.unit.r invoke(i0 i0Var) {
            return androidx.compose.ui.unit.r.c(d(i0Var));
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/i0;", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/ui/unit/v;", "d", "(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;"}, k = 3, mv = {2, 1, 0})
    static final class i extends Lambda implements Function1<n3.b<i0>, androidx.compose.animation.core.z0<androidx.compose.ui.unit.v>> {
        i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.v> invoke(n3.b<i0> bVar) {
            i0 i0Var = i0.PreEnter;
            i0 i0Var2 = i0.Visible;
            androidx.compose.animation.core.z0 z0VarH = null;
            if (bVar.f(i0Var, i0Var2)) {
                b0 b0VarJ = m0.this.ic().b().j();
                if (b0VarJ != null) {
                    z0VarH = b0VarJ.h();
                }
            } else if (bVar.f(i0Var2, i0.PostExit)) {
                b0 b0VarJ2 = m0.this.jc().c().j();
                if (b0VarJ2 != null) {
                    z0VarH = b0VarJ2.h();
                }
            } else {
                z0VarH = l0.f7299e;
            }
            return z0VarH == null ? l0.f7299e : z0VarH;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/i0;", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/ui/unit/r;", "d", "(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;"}, k = 3, mv = {2, 1, 0})
    static final class j extends Lambda implements Function1<n3.b<i0>, androidx.compose.animation.core.z0<androidx.compose.ui.unit.r>> {
        j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> invoke(n3.b<i0> bVar) {
            androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0VarE;
            androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0VarE2;
            i0 i0Var = i0.PreEnter;
            i0 i0Var2 = i0.Visible;
            if (bVar.f(i0Var, i0Var2)) {
                q2 q2VarO = m0.this.ic().b().o();
                return (q2VarO == null || (z0VarE2 = q2VarO.e()) == null) ? l0.f7298d : z0VarE2;
            }
            if (!bVar.f(i0Var2, i0.PostExit)) {
                return l0.f7298d;
            }
            q2 q2VarO2 = m0.this.jc().c().o();
            return (q2VarO2 == null || (z0VarE = q2VarO2.e()) == null) ? l0.f7298d : z0VarE;
        }
    }

    public m0(@qd.l n3<i0> n3Var, @qd.m n3<i0>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> aVar, @qd.m n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> aVar2, @qd.m n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> aVar3, @qd.l n0 n0Var, @qd.l p0 p0Var, @qd.l Function0<Boolean> function0, @qd.l y0 y0Var) {
        this.f7351q = n3Var;
        this.f7352r = aVar;
        this.f7353s = aVar2;
        this.f7354t = aVar3;
        this.f7355u = n0Var;
        this.f7356v = p0Var;
        this.f7357w = function0;
        this.f7358x = y0Var;
    }

    private final void xc(long j10) {
        this.f7359y = true;
        this.A = j10;
    }

    public final void Ac(@qd.m n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> aVar) {
        this.f7354t = aVar;
    }

    public final void Bc(@qd.l n3<i0> n3Var) {
        this.f7351q = n3Var;
    }

    public final long Cc(@qd.l i0 i0Var, long j10) {
        Function1 function1J;
        Function1 function1J2;
        int i10 = a.f7361a[i0Var.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                b0 b0VarJ = this.f7355u.b().j();
                if (b0VarJ != null && (function1J = b0VarJ.j()) != null) {
                    return ((androidx.compose.ui.unit.v) function1J.invoke(androidx.compose.ui.unit.v.b(j10))).q();
                }
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                b0 b0VarJ2 = this.f7356v.c().j();
                if (b0VarJ2 != null && (function1J2 = b0VarJ2.j()) != null) {
                    return ((androidx.compose.ui.unit.v) function1J2.invoke(androidx.compose.ui.unit.v.b(j10))).q();
                }
            }
        }
        return j10;
    }

    public final long Dc(@qd.l i0 i0Var, long j10) {
        long jX;
        long jX2;
        Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> function1F;
        Function1<androidx.compose.ui.unit.v, androidx.compose.ui.unit.r> function1F2;
        q2 q2VarO = this.f7355u.b().o();
        if (q2VarO == null || (function1F2 = q2VarO.f()) == null) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            jX = androidx.compose.ui.unit.r.f37256c;
        } else {
            jX = function1F2.invoke(androidx.compose.ui.unit.v.b(j10)).x();
        }
        q2 q2VarO2 = this.f7356v.c().o();
        if (q2VarO2 == null || (function1F = q2VarO2.f()) == null) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            jX2 = androidx.compose.ui.unit.r.f37256c;
        } else {
            jX2 = function1F.invoke(androidx.compose.ui.unit.v.b(j10)).x();
        }
        int i10 = a.f7361a[i0Var.ordinal()];
        if (i10 == 1) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            return androidx.compose.ui.unit.r.f37256c;
        }
        if (i10 == 2) {
            return jX;
        }
        if (i10 == 3) {
            return jX2;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final long Ec(@qd.l i0 i0Var, long j10) {
        if (this.B == null) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            return androidx.compose.ui.unit.r.f37256c;
        }
        if (gc() == null) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            return androidx.compose.ui.unit.r.f37256c;
        }
        if (Intrinsics.g(this.B, gc())) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            return androidx.compose.ui.unit.r.f37256c;
        }
        int i10 = a.f7361a[i0Var.ordinal()];
        if (i10 == 1) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            return androidx.compose.ui.unit.r.f37256c;
        }
        if (i10 == 2) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            return androidx.compose.ui.unit.r.f37256c;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        b0 b0VarJ = this.f7356v.c().j();
        if (b0VarJ == null) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            return androidx.compose.ui.unit.r.f37256c;
        }
        long jQ = ((androidx.compose.ui.unit.v) b0VarJ.j().invoke(androidx.compose.ui.unit.v.b(j10))).q();
        androidx.compose.ui.e eVarGc = gc();
        Intrinsics.m(eVarGc);
        androidx.compose.ui.unit.x xVar = androidx.compose.ui.unit.x.Ltr;
        long jA = eVarGc.a(j10, jQ, xVar);
        androidx.compose.ui.e eVar = this.B;
        Intrinsics.m(eVar);
        return androidx.compose.ui.unit.r.r(jA, eVar.a(j10, jQ, xVar));
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        this.f7359y = false;
        this.f7360z = s.e();
    }

    @qd.m
    public final androidx.compose.ui.e gc() {
        androidx.compose.ui.e eVarG;
        androidx.compose.ui.e eVarG2;
        if (this.f7351q.w().f(i0.PreEnter, i0.Visible)) {
            b0 b0VarJ = this.f7355u.b().j();
            if (b0VarJ != null && (eVarG2 = b0VarJ.g()) != null) {
                return eVarG2;
            }
            b0 b0VarJ2 = this.f7356v.c().j();
            if (b0VarJ2 != null) {
                return b0VarJ2.g();
            }
            return null;
        }
        b0 b0VarJ3 = this.f7356v.c().j();
        if (b0VarJ3 != null && (eVarG = b0VarJ3.g()) != null) {
            return eVarG;
        }
        b0 b0VarJ4 = this.f7355u.b().j();
        if (b0VarJ4 != null) {
            return b0VarJ4.g();
        }
        return null;
    }

    @qd.m
    public final androidx.compose.ui.e hc() {
        return this.B;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        long jX;
        long jX2;
        long jA;
        if (this.f7351q.p() == this.f7351q.y()) {
            this.B = null;
        } else if (this.B == null) {
            androidx.compose.ui.e eVarGc = gc();
            if (eVarGc == null) {
                eVarGc = androidx.compose.ui.e.f31990a.C();
            }
            this.B = eVarGc;
        }
        if (h1Var.M7()) {
            androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
            long jW1 = (((long) t2VarZ0.w1()) << 32) | (((long) t2VarZ0.t1()) & 4294967295L);
            this.f7360z = jW1;
            xc(j10);
            return androidx.compose.ui.layout.h1.h8(h1Var, (int) (jW1 >> 32), (int) (jW1 & 4294967295L), null, new b(t2VarZ0), 4, null);
        }
        if (!this.f7357w.invoke().booleanValue()) {
            androidx.compose.ui.layout.t2 t2VarZ02 = e1Var.Z0(j10);
            return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ02.w1(), t2VarZ02.t1(), null, new d(t2VarZ02), 4, null);
        }
        Function1<j3, Unit> function1Init = this.f7358x.init();
        androidx.compose.ui.layout.t2 t2VarZ03 = e1Var.Z0(j10);
        long jW12 = (((long) t2VarZ03.w1()) << 32) | (((long) t2VarZ03.t1()) & 4294967295L);
        long j11 = s.f(this.f7360z) ? this.f7360z : jW12;
        n3<i0>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> aVar = this.f7352r;
        d9 d9VarA = aVar != null ? aVar.a(this.C, new e(j11)) : null;
        if (d9VarA != null) {
            jW12 = ((androidx.compose.ui.unit.v) ((n3.a.C0038a) d9VarA).getValue()).q();
        }
        long jF = androidx.compose.ui.unit.d.f(j10, jW12);
        n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> aVar2 = this.f7353s;
        if (aVar2 != null) {
            jX = ((androidx.compose.ui.unit.r) ((n3.a.C0038a) aVar2.a(f.f7370b, new g(j11))).getValue()).x();
        } else {
            androidx.compose.ui.unit.r.f37255b.getClass();
            jX = androidx.compose.ui.unit.r.f37256c;
        }
        n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> aVar3 = this.f7354t;
        if (aVar3 != null) {
            jX2 = ((androidx.compose.ui.unit.r) ((n3.a.C0038a) aVar3.a(this.D, new h(j11))).getValue()).x();
        } else {
            androidx.compose.ui.unit.r.f37255b.getClass();
            jX2 = androidx.compose.ui.unit.r.f37256c;
        }
        androidx.compose.ui.e eVar = this.B;
        if (eVar != null) {
            jA = eVar.a(j11, jF, androidx.compose.ui.unit.x.Ltr);
        } else {
            androidx.compose.ui.unit.r.f37255b.getClass();
            jA = androidx.compose.ui.unit.r.f37256c;
        }
        return androidx.compose.ui.layout.h1.h8(h1Var, (int) (jF >> 32), (int) (jF & 4294967295L), null, new c(t2VarZ03, androidx.compose.ui.unit.r.s(jA, jX2), jX, function1Init), 4, null);
    }

    @qd.l
    public final n0 ic() {
        return this.f7355u;
    }

    @qd.l
    public final p0 jc() {
        return this.f7356v;
    }

    @qd.l
    public final y0 kc() {
        return this.f7358x;
    }

    @qd.m
    public final n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> lc() {
        return this.f7353s;
    }

    @qd.m
    public final n3<i0>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> mc() {
        return this.f7352r;
    }

    @qd.l
    public final Function1<n3.b<i0>, androidx.compose.animation.core.z0<androidx.compose.ui.unit.v>> nc() {
        return this.C;
    }

    @qd.m
    public final n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> oc() {
        return this.f7354t;
    }

    @qd.l
    public final Function1<n3.b<i0>, androidx.compose.animation.core.z0<androidx.compose.ui.unit.r>> pc() {
        return this.D;
    }

    @qd.l
    public final n3<i0> qc() {
        return this.f7351q;
    }

    @qd.l
    public final Function0<Boolean> rc() {
        return this.f7357w;
    }

    public final void sc(@qd.m androidx.compose.ui.e eVar) {
        this.B = eVar;
    }

    public final void tc(@qd.l Function0<Boolean> function0) {
        this.f7357w = function0;
    }

    public final void uc(@qd.l n0 n0Var) {
        this.f7355u = n0Var;
    }

    public final void vc(@qd.l p0 p0Var) {
        this.f7356v = p0Var;
    }

    public final void wc(@qd.l y0 y0Var) {
        this.f7358x = y0Var;
    }

    public final void yc(@qd.m n3<i0>.a<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> aVar) {
        this.f7353s = aVar;
    }

    public final void zc(@qd.m n3<i0>.a<androidx.compose.ui.unit.v, androidx.compose.animation.core.s> aVar) {
        this.f7352r = aVar;
    }
}