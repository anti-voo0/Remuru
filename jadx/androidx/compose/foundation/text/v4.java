package androidx.compose.foundation.text;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.text.font.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: HeightInLinesModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0014J#\u0010#\u001a\u00020\"*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0012H\u0016¢\u0006\u0004\b%\u0010\u0014J\u000f\u0010&\u001a\u00020\u0012H\u0016¢\u0006\u0004\b&\u0010\u0014J\u000f\u0010'\u001a\u00020\u0012H\u0016¢\u0006\u0004\b'\u0010\u0014J\u000f\u0010(\u001a\u00020\u0012H\u0016¢\u0006\u0004\b(\u0010\u0014J%\u0010)\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b)\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\t\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010-R\u0016\u00106\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010-R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010+R\u001e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010>\u001a\u00020/8\u0016X\u0096D¢\u0006\f\n\u0004\b;\u00101\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"Landroidx/compose/foundation/text/v4;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/ui/text/v4;", "textStyle", "", "minLines", "maxLines", "<init>", "(Landroidx/compose/ui/text/v4;II)V", "pc", "()Landroidx/compose/ui/text/v4;", "Landroidx/compose/runtime/d9;", "", "oc", "()Landroidx/compose/runtime/d9;", "", "mc", "()V", "Landroidx/compose/ui/unit/e;", "density", "resolvedStyle", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "jc", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;)V", "Pb", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "X7", "u7", "r0", "Qb", "qc", "p", "Landroidx/compose/ui/text/v4;", "q", "I", "r", "", "s", "Z", "dirty", "t", "precomputedMinLinesHeight", "u", "precomputedMaxLinesHeight", "v", "w", "Landroidx/compose/runtime/d9;", "fontResolutionState", "x", "Ib", "()Z", "shouldAutoInvalidate", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeightInLinesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,360:1\n109#2,5:361\n109#2,5:366\n59#3:371\n59#3:373\n90#4:372\n90#4:374\n*S KotlinDebug\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesNode\n*L\n138#1:361,5\n141#1:366,5\n254#1:371\n264#1:373\n254#1:372\n264#1:374\n*E\n"})
final class v4 extends g0.d implements androidx.compose.ui.node.h, androidx.compose.ui.node.g0, androidx.compose.ui.node.s1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.v4 f15941p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f15942q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f15943r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f15944s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f15945t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f15946u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.v4 f15947v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.d9<? extends Object> f15948w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f15949x;

    public v4(@qd.l androidx.compose.ui.text.v4 v4Var, int i10, int i11) {
        this.f15941p = v4Var;
        this.f15942q = i10;
        this.f15943r = i11;
    }

    private final void jc(androidx.compose.ui.unit.e eVar, androidx.compose.ui.text.v4 v4Var, y.b bVar) {
        int iA = (int) (z6.a(v4Var, eVar, bVar, z6.d(), 1) & 4294967295L);
        int iA2 = ((int) (z6.a(v4Var, eVar, bVar, z6.d() + '\n' + z6.d(), 2) & 4294967295L)) - iA;
        int i10 = this.f15942q;
        this.f15945t = i10 == 1 ? -1 : u4.a(i10, 1, iA2, iA);
        int i11 = this.f15943r;
        this.f15946u = i11 != Integer.MAX_VALUE ? u4.a(i11, 1, iA2, iA) : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit kc(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lc(v4 v4Var) {
        v4Var.oc().getValue();
        return Unit.f107790a;
    }

    private final void mc() {
        if (this.f15948w != null) {
            androidx.compose.ui.node.t1.a(this, new Function0() { // from class: androidx.compose.foundation.text.s4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return v4.nc(this.f15252a);
                }
            });
        }
        this.f15944s = true;
        androidx.compose.ui.node.k.z(this).f1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit nc(v4 v4Var) {
        v4Var.oc().getValue();
        return Unit.f107790a;
    }

    private final androidx.compose.runtime.d9<Object> oc() {
        androidx.compose.runtime.d9<? extends Object> d9Var = this.f15948w;
        if (d9Var != null) {
            return d9Var;
        }
        throw androidx.compose.foundation.internal.f.a("Font resolution state is not set.");
    }

    private final androidx.compose.ui.text.v4 pc() {
        androidx.compose.ui.text.v4 v4Var = this.f15947v;
        if (v4Var != null) {
            return v4Var;
        }
        throw androidx.compose.foundation.internal.f.a("Resolved style is not set.");
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f15949x;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        int iJ;
        int iN;
        y.b bVar = (y.b) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.o());
        this.f15947v = androidx.compose.ui.text.w4.d(this.f15941p, androidx.compose.ui.node.k.z(this).getLayoutDirection());
        androidx.compose.ui.text.font.y yVarV = pc().v();
        androidx.compose.ui.text.font.v0 v0VarA = pc().A();
        if (v0VarA == null) {
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            v0VarA = androidx.compose.ui.text.font.v0.f36570p;
        }
        androidx.compose.ui.text.font.q0 q0VarY = pc().y();
        if (q0VarY != null) {
            iJ = q0VarY.j();
        } else {
            androidx.compose.ui.text.font.q0.f36507b.getClass();
            iJ = androidx.compose.ui.text.font.q0.f36508c;
        }
        androidx.compose.ui.text.font.r0 r0VarZ = pc().z();
        if (r0VarZ != null) {
            iN = r0VarZ.n();
        } else {
            androidx.compose.ui.text.font.r0.f36516b.getClass();
            iN = androidx.compose.ui.text.font.r0.f36520f;
        }
        this.f15948w = bVar.b(yVarV, v0VarA, iJ, iN);
        androidx.compose.ui.node.t1.a(this, new Function0() { // from class: androidx.compose.foundation.text.r4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return v4.lc(this.f15198a);
            }
        });
        this.f15944s = true;
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.f15947v = null;
        this.f15948w = null;
        this.f15944s = false;
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        mc();
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        if (this.f15944s) {
            jc(h1Var, pc(), (y.b) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.o()));
            this.f15944s = false;
        }
        int i10 = this.f15945t;
        int I = i10 != -1 ? RangesKt.I(i10, androidx.compose.ui.unit.c.q(j10), androidx.compose.ui.unit.c.o(j10)) : androidx.compose.ui.unit.c.q(j10);
        int i11 = this.f15946u;
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(j10, 0, 0, I, i11 != -1 ? RangesKt.I(i11, androidx.compose.ui.unit.c.q(j10), androidx.compose.ui.unit.c.o(j10)) : androidx.compose.ui.unit.c.o(j10), 3, null));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.foundation.text.t4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return v4.kc(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    public final void qc(@qd.l androidx.compose.ui.text.v4 v4Var, int i10, int i11) {
        if (Intrinsics.g(this.f15941p, v4Var) && this.f15942q == i10 && this.f15943r == i11) {
            return;
        }
        this.f15941p = v4Var;
        this.f15942q = i10;
        this.f15943r = i11;
        this.f15947v = androidx.compose.ui.text.w4.d(v4Var, androidx.compose.ui.node.k.z(this).getLayoutDirection());
        this.f15944s = true;
        androidx.compose.ui.node.k.z(this).f1();
    }

    @Override // androidx.compose.ui.node.j, androidx.compose.ui.node.f2
    public void r0() {
        this.f15944s = true;
        androidx.compose.ui.node.k.z(this).f1();
    }

    @Override // androidx.compose.ui.node.j
    public void u7() {
        this.f15947v = androidx.compose.ui.text.w4.d(this.f15941p, androidx.compose.ui.node.k.z(this).getLayoutDirection());
        this.f15944s = true;
        androidx.compose.ui.node.k.z(this).f1();
    }
}