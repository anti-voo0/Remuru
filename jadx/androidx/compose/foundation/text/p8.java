package androidx.compose.foundation.text;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.text.font.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001d\u001a\u00020\u001c*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\u0012H\u0016¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\u0016J\u0015\u0010\"\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u00100\u001a\u00020+8\u0016X\u0096D¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Landroidx/compose/foundation/text/p8;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/text/v4;", "style", "<init>", "(Landroidx/compose/ui/text/v4;)V", "Landroidx/compose/runtime/d9;", "", "ic", "()Landroidx/compose/runtime/d9;", "Landroidx/compose/foundation/text/i8;", "jc", "()Landroidx/compose/foundation/text/i8;", "resolvedStyle", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "", "lc", "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;)V", "Pb", "()V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "u7", "r0", "Qb", "kc", "p", "Landroidx/compose/ui/text/v4;", "q", "Landroidx/compose/runtime/d9;", "fontResolutionState", "r", "Landroidx/compose/foundation/text/i8;", "minSizeState", "", "s", "Z", "Ib", "()Z", "shouldAutoInvalidate", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSize.kt\nandroidx/compose/foundation/text/TextFieldSizeNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,298:1\n109#2,5:299\n109#2,5:304\n54#3:309\n59#3:311\n85#4:310\n90#4:312\n*S KotlinDebug\n*F\n+ 1 TextFieldSize.kt\nandroidx/compose/foundation/text/TextFieldSizeNode\n*L\n90#1:299,5\n93#1:304,5\n121#1:309\n121#1:311\n121#1:310\n121#1:312\n*E\n"})
final class p8 extends g0.d implements androidx.compose.ui.node.h, androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f15118p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.d9<? extends Object> f15119q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private i8 f15120r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f15121s;

    public p8(@qd.l androidx.compose.ui.text.v4 v4Var) {
        this.f15118p = v4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hc(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    private final androidx.compose.runtime.d9<Object> ic() {
        androidx.compose.runtime.d9<? extends Object> d9Var = this.f15119q;
        if (d9Var != null) {
            return d9Var;
        }
        throw androidx.compose.foundation.internal.f.a("Font resolution state is not set.");
    }

    private final i8 jc() {
        i8 i8Var = this.f15120r;
        if (i8Var != null) {
            return i8Var;
        }
        throw androidx.compose.foundation.internal.f.a("Min size state is not set.");
    }

    private final void lc(androidx.compose.ui.text.v4 v4Var, y.b bVar) {
        int iJ;
        int iN;
        androidx.compose.ui.text.font.y yVarV = v4Var.v();
        androidx.compose.ui.text.font.v0 v0VarA = v4Var.A();
        if (v0VarA == null) {
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            v0VarA = androidx.compose.ui.text.font.v0.f36570p;
        }
        androidx.compose.ui.text.font.q0 q0VarY = v4Var.y();
        if (q0VarY != null) {
            iJ = q0VarY.j();
        } else {
            androidx.compose.ui.text.font.q0.f36507b.getClass();
            iJ = androidx.compose.ui.text.font.q0.f36508c;
        }
        androidx.compose.ui.text.font.r0 r0VarZ = v4Var.z();
        if (r0VarZ != null) {
            iN = r0VarZ.n();
        } else {
            androidx.compose.ui.text.font.r0.f36516b.getClass();
            iN = androidx.compose.ui.text.font.r0.f36520f;
        }
        this.f15119q = bVar.b(yVarV, v0VarA, iJ, iN);
        androidx.compose.ui.node.k.z(this).f1();
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f15121s;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        androidx.compose.ui.text.v4 v4VarD = androidx.compose.ui.text.w4.d(this.f15118p, androidx.compose.ui.node.k.z(this).getLayoutDirection());
        y.b bVar = (y.b) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.o());
        lc(v4VarD, bVar);
        this.f15120r = new i8(androidx.compose.ui.node.k.z(this).getLayoutDirection(), androidx.compose.ui.node.k.z(this).a(), bVar, v4VarD, ic().getValue());
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.f15119q = null;
        this.f15120r = null;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        long jA = jc().a(ic().getValue());
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.g(j10, androidx.compose.ui.unit.d.b((int) (jA >> 32), 0, (int) (jA & 4294967295L), 0, 10, null)));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.text.o8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return p8.hc(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    public final void kc(@qd.l androidx.compose.ui.text.v4 v4Var) {
        androidx.compose.ui.text.v4 v4VarD = androidx.compose.ui.text.w4.d(v4Var, androidx.compose.ui.node.k.z(this).getLayoutDirection());
        lc(v4VarD, (y.b) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.o()));
        i8.p(jc(), null, null, null, v4VarD, null, 23, null);
        androidx.compose.ui.node.k.z(this).f1();
    }

    @Override // androidx.compose.ui.node.j, androidx.compose.ui.node.f2
    public void r0() {
        i8 i8Var = this.f15120r;
        if (i8Var != null) {
            i8.p(i8Var, null, androidx.compose.ui.node.k.z(this).a(), null, null, null, 29, null);
        }
        androidx.compose.ui.node.k.z(this).f1();
    }

    @Override // androidx.compose.ui.node.j
    public void u7() {
        i8 i8Var = this.f15120r;
        if (i8Var != null) {
            i8.p(i8Var, androidx.compose.ui.node.k.z(this).getLayoutDirection(), null, null, null, null, 30, null);
        }
        androidx.compose.ui.node.k.z(this).f1();
    }
}