package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.f1;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.l0;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.graphics.i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VectorPainter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012R+\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010!\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R$\u0010/\u001a\u0004\u0018\u00010(8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R+\u00104\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0016\u00107\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00109\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00108R(\u0010?\u001a\u0004\u0018\u00010\u000f2\b\u0010:\u001a\u0004\u0018\u00010\u000f8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010B\u001a\u00020\u00132\u0006\u0010:\u001a\u00020\u00138@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b@\u0010\u0018\"\u0004\bA\u0010\u001aR$\u0010H\u001a\u00020C2\u0006\u0010:\u001a\u00020C8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018¨\u0006N"}, d2 = {"Landroidx/compose/ui/graphics/vector/u;", "Landroidx/compose/ui/graphics/painter/e;", "Landroidx/compose/ui/graphics/vector/c;", "root", "<init>", "(Landroidx/compose/ui/graphics/vector/c;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "", "l", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "", "alpha", "", "a", "(F)Z", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "b", "(Landroidx/compose/ui/graphics/i2;)Z", "Lo0/n;", "<set-?>", "h", "Landroidx/compose/runtime/e5;", "u", "()J", "D", "(J)V", "size", "i", "n", "()Z", "y", "(Z)V", "autoMirror", "Landroidx/compose/ui/graphics/vector/n;", "j", "Landroidx/compose/ui/graphics/vector/n;", "v", "()Landroidx/compose/ui/graphics/vector/n;", "vector", "Landroidx/compose/runtime/l0;", "k", "Landroidx/compose/runtime/l0;", "p", "()Landroidx/compose/runtime/l0;", "z", "(Landroidx/compose/runtime/l0;)V", "composition", "r", "()Lkotlin/Unit;", "A", "(Lkotlin/Unit;)V", "drawInvalidation", "m", "F", "currentAlpha", "Landroidx/compose/ui/graphics/i2;", "currentColorFilter", "value", "s", "()Landroidx/compose/ui/graphics/i2;", "B", "(Landroidx/compose/ui/graphics/i2;)V", "intrinsicColorFilter", "x", "E", "viewportSize", "", "t", "()Ljava/lang/String;", "C", "(Ljava/lang/String;)V", "name", "Landroidx/compose/ui/graphics/m3;", "o", "()I", "bitmapConfig", "intrinsicSize", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nVectorPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainter\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainterKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,469:1\n85#2:470\n117#2,2:471\n85#2:473\n117#2,2:474\n85#2:476\n117#2,2:477\n257#3:479\n258#3:500\n167#4,6:480\n249#4,14:486\n*S KotlinDebug\n*F\n+ 1 VectorPainter.kt\nandroidx/compose/ui/graphics/vector/VectorPainter\n*L\n188#1:470\n188#1:471,2\n190#1:473\n190#1:474,2\n224#1:476\n224#1:477,2\n236#1:479\n236#1:500\n236#1:480,6\n236#1:486,14\n*E\n"})
public final class u extends androidx.compose.ui.graphics.painter.e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f33376o = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final e5 f33377h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final e5 f33378i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final n f33379j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private l0 f33380k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final e5 f33381l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f33382m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private i2 f33383n;

    /* JADX INFO: compiled from: VectorPainter.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        public final void d() {
            u.this.A(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public u() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(Unit unit) {
        this.f33381l.setValue(unit);
    }

    private final Unit r() {
        this.f33381l.getValue();
        return Unit.f107790a;
    }

    public final void B(@qd.m i2 i2Var) {
        this.f33379j.p(i2Var);
    }

    public final void C(@qd.l String str) {
        this.f33379j.r(str);
    }

    public final void D(long j10) {
        this.f33377h.setValue(o0.n.c(j10));
    }

    public final void E(long j10) {
        this.f33379j.s(j10);
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean a(float f10) {
        this.f33382m = f10;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean b(@qd.m i2 i2Var) {
        this.f33383n = i2Var;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    public long i() {
        return u();
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected void l(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
        n nVar = this.f33379j;
        i2 i2VarK = this.f33383n;
        if (i2VarK == null) {
            i2VarK = nVar.k();
        }
        if (n() && fVar.getLayoutDirection() == androidx.compose.ui.unit.x.Rtl) {
            long jD0 = fVar.d0();
            androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
            long jE = dVarJ5.e();
            dVarJ5.g().I();
            try {
                dVarJ5.j().g(-1.0f, 1.0f, jD0);
                nVar.i(fVar, this.f33382m, i2VarK);
            } finally {
                f1.a(dVarJ5, jE);
            }
        } else {
            nVar.i(fVar, this.f33382m, i2VarK);
        }
        r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean n() {
        return ((Boolean) this.f33378i.getValue()).booleanValue();
    }

    public final int o() {
        return this.f33379j.j();
    }

    @qd.m
    public final l0 p() {
        return this.f33380k;
    }

    @qd.m
    public final i2 s() {
        return this.f33379j.k();
    }

    @qd.l
    public final String t() {
        return this.f33379j.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long u() {
        return ((o0.n) this.f33377h.getValue()).y();
    }

    @qd.l
    public final n v() {
        return this.f33379j;
    }

    public final long x() {
        return this.f33379j.o();
    }

    public final void y(boolean z10) {
        this.f33378i.setValue(Boolean.valueOf(z10));
    }

    public final void z(@qd.m l0 l0Var) {
        this.f33380k = l0Var;
    }

    public u(@qd.l c cVar) {
        o0.n.f114514b.getClass();
        this.f33377h = y8.g(o0.n.c(o0.n.f114515c), null, 2, null);
        this.f33378i = y8.g(Boolean.FALSE, null, 2, null);
        n nVar = new n(cVar);
        nVar.q(new a());
        this.f33379j = nVar;
        this.f33381l = t8.k(Unit.f107790a, t8.o());
        this.f33382m = 1.0f;
    }

    public /* synthetic */ u(c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new c() : cVar);
    }
}