package androidx.compose.material;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: BackdropScaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001\u001bBA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0019\u0010\u001aR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R \u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R$\u0010.\u001a\u0004\u0018\u00010\u000e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0010\"\u0004\b,\u0010-R\u001a\u00104\u001a\u00020/8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0011\u00107\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0011\u00109\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b8\u00106R\u0011\u0010<\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0011\u0010>\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b=\u0010;¨\u0006@"}, d2 = {"Landroidx/compose/material/l2;", "", "Landroidx/compose/material/m2;", "initialValue", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmValueChange", "Landroidx/compose/material/gk;", "snackbarHostState", "<init>", "(Landroidx/compose/material/m2;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/gk;)V", "Landroidx/compose/ui/unit/e;", "r", "()Landroidx/compose/ui/unit/e;", "s", "()F", "", "t", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "from", "to", "q", "(Landroidx/compose/material/m2;Landroidx/compose/material/m2;)F", "a", "Lkotlin/jvm/functions/Function1;", "i", "()Lkotlin/jvm/functions/Function1;", "b", "Landroidx/compose/material/gk;", "m", "()Landroidx/compose/material/gk;", "Landroidx/compose/material/z;", "c", "Landroidx/compose/material/z;", "h", "()Landroidx/compose/material/z;", "anchoredDraggableState", "d", "Landroidx/compose/ui/unit/e;", "k", "u", "(Landroidx/compose/ui/unit/e;)V", "density", "Landroidx/compose/ui/input/nestedscroll/a;", "e", "Landroidx/compose/ui/input/nestedscroll/a;", "l", "()Landroidx/compose/ui/input/nestedscroll/a;", "nestedScrollConnection", "j", "()Landroidx/compose/material/m2;", "currentValue", "n", "targetValue", "p", "()Z", "isRevealed", "o", "isConcealed", "f", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackdropScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackdropScaffold.kt\nandroidx/compose/material/BackdropScaffoldState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,696:1\n1#2:697\n*E\n"})
public final class l2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f18015f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f18016g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<m2, Boolean> f18017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final gk f18018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final z<m2> f18019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.e f18020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.input.nestedscroll.a f18021e;

    /* JADX INFO: compiled from: BackdropScaffold.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u0010\u0012\u0002\b\u00030\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/material/l2$a;", "", "<init>", "()V", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "Landroidx/compose/material/m2;", "", "confirmStateChange", "Landroidx/compose/material/gk;", "snackbarHostState", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material/l2;", "c", "(Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/gk;Landroidx/compose/ui/unit/e;)Landroidx/compose/runtime/saveable/d0;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static l2 b(androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.n nVar, Function1 function1, gk gkVar, m2 m2Var) {
            return e2.N(m2Var, eVar, nVar, function1, gkVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final m2 d(androidx.compose.runtime.saveable.h0 h0Var, l2 l2Var) {
            return l2Var.h().y();
        }

        private static final l2 e(androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.n nVar, Function1 function1, gk gkVar, m2 m2Var) {
            return e2.N(m2Var, eVar, nVar, function1, gkVar);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<l2, ?> c(@qd.l final androidx.compose.animation.core.n<Float> nVar, @qd.l final Function1<? super m2, Boolean> function1, @qd.l final gk gkVar, @qd.l final androidx.compose.ui.unit.e eVar) {
            return androidx.compose.runtime.saveable.g0.e(new j2(), new Function1() { // from class: androidx.compose.material.k2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return e2.N((m2) obj, eVar, nVar, function1, gkVar);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "This constructor is deprecated. Density must be provided by the component. Please use the constructor that provides a [Density].", replaceWith = @ReplaceWith(expression = "\n            BackdropScaffoldState(\n                initialValue = initialValue,\n                density = LocalDensity.current,\n                animationSpec = animationSpec,\n                confirmValueChange = confirmValueChange\n            )\n            ", imports = {}))
    public l2(@qd.l m2 m2Var, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Function1<? super m2, Boolean> function1, @qd.l gk gkVar) {
        this.f18017a = function1;
        this.f18018b = gkVar;
        z<m2> zVar = new z<>(m2Var, new Function1() { // from class: androidx.compose.material.g2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(l2.e(this.f17272a, ((Float) obj).floatValue()));
            }
        }, new Function0() { // from class: androidx.compose.material.h2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(l2.f(this.f17393a));
            }
        }, nVar, function1);
        this.f18019c = zVar;
        this.f18021e = e2.i0(zVar, androidx.compose.foundation.gestures.u3.Vertical);
    }

    public static /* synthetic */ boolean a(m2 m2Var) {
        return true;
    }

    private static final boolean d(m2 m2Var) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(l2 l2Var, float f10) {
        return l2Var.r().va(e2.n0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(l2 l2Var) {
        return l2Var.r().va(e2.o0());
    }

    private final androidx.compose.ui.unit.e r() {
        androidx.compose.ui.unit.e eVar = this.f18020d;
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalArgumentException(("The density on BackdropScaffoldState (" + this + ") was not set. Did you use BackdropScaffoldState with the BackdropScaffold composable?").toString());
    }

    @qd.m
    public final Object g(@qd.l Continuation<? super Unit> continuation) {
        Object objG = r.g(this.f18019c, m2.Concealed, 0.0f, continuation, 2, null);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    @qd.l
    public final z<m2> h() {
        return this.f18019c;
    }

    @qd.l
    public final Function1<m2, Boolean> i() {
        return this.f18017a;
    }

    @qd.l
    public final m2 j() {
        return this.f18019c.y();
    }

    @qd.m
    public final androidx.compose.ui.unit.e k() {
        return this.f18020d;
    }

    @qd.l
    public final androidx.compose.ui.input.nestedscroll.a l() {
        return this.f18021e;
    }

    @qd.l
    public final gk m() {
        return this.f18018b;
    }

    @qd.l
    public final m2 n() {
        return this.f18019c.F();
    }

    public final boolean o() {
        return this.f18019c.y() == m2.Concealed;
    }

    public final boolean p() {
        return this.f18019c.y() == m2.Revealed;
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final float q(@qd.l m2 m2Var, @qd.l m2 m2Var2) {
        float fC = this.f18019c.u().c(m2Var);
        float fC2 = this.f18019c.u().c(m2Var2);
        float fH = (RangesKt.H(this.f18019c.C(), Math.min(fC, fC2), Math.max(fC, fC2)) - fC) / (fC2 - fC);
        if (Float.isNaN(fH)) {
            return 1.0f;
        }
        return Math.abs(fH);
    }

    public final float s() {
        return this.f18019c.K();
    }

    @qd.m
    public final Object t(@qd.l Continuation<? super Unit> continuation) {
        Object objG = r.g(this.f18019c, m2.Revealed, 0.0f, continuation, 2, null);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    public final void u(@qd.m androidx.compose.ui.unit.e eVar) {
        this.f18020d = eVar;
    }

    public /* synthetic */ l2(m2 m2Var, androidx.compose.animation.core.n nVar, Function1 function1, gk gkVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(m2Var, (i10 & 2) != 0 ? a1.f16220a.a() : nVar, (i10 & 4) != 0 ? new i2() : function1, (i10 & 8) != 0 ? new gk() : gkVar);
    }
}