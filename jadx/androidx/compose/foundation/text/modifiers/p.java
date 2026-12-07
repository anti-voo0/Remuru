package androidx.compose.foundation.text.modifiers;

import androidx.compose.animation.f1;
import androidx.compose.foundation.text.selection.t0;
import androidx.compose.foundation.text.selection.w0;
import androidx.compose.foundation.text.selection.w3;
import androidx.compose.runtime.f7;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.g2;
import androidx.compose.ui.text.m4;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SelectionController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001eR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0017\u0010+\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b$\u0010*¨\u0006,"}, d2 = {"Landroidx/compose/foundation/text/modifiers/p;", "Landroidx/compose/runtime/f7;", "", "selectableId", "Landroidx/compose/foundation/text/selection/w3;", "selectionRegistrar", "Landroidx/compose/ui/graphics/h2;", "backgroundSelectionColor", "Landroidx/compose/foundation/text/modifiers/t;", "params", "<init>", "(JLandroidx/compose/foundation/text/selection/w3;JLandroidx/compose/foundation/text/modifiers/t;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "j", "()V", "w", "q", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "k", "(Landroidx/compose/ui/text/m4;)V", "Landroidx/compose/ui/layout/j0;", "coordinates", "i", "(Landroidx/compose/ui/layout/j0;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "drawScope", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "a", "J", "b", "Landroidx/compose/foundation/text/selection/w3;", "c", "Landroidx/compose/foundation/text/modifiers/t;", "Landroidx/compose/foundation/text/selection/t0;", "e", "Landroidx/compose/foundation/text/selection/t0;", "selectable", "Landroidx/compose/ui/g0;", "f", "Landroidx/compose/ui/g0;", "()Landroidx/compose/ui/g0;", "modifier", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSelectionController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionController.kt\nandroidx/compose/foundation/text/modifiers/SelectionController\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,365:1\n202#2,4:366\n206#2:373\n207#2,3:376\n249#2,14:379\n57#3:370\n61#3:374\n60#4:371\n70#4:375\n23#5:372\n*S KotlinDebug\n*F\n+ 1 SelectionController.kt\nandroidx/compose/foundation/text/modifiers/SelectionController\n*L\n160#1:366,4\n160#1:373\n160#1:376,3\n160#1:379,14\n160#1:370\n160#1:374\n160#1:371\n160#1:375\n160#1:372\n*E\n"})
public final class p implements f7 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f14946g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f14947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final w3 f14948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f14949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private t f14950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private t0 f14951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f14952f;

    public /* synthetic */ p(long j10, w3 w3Var, long j11, t tVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, w3Var, j11, tVar);
    }

    public static androidx.compose.ui.layout.j0 a(p pVar) {
        return pVar.f14950d.d();
    }

    public static androidx.compose.ui.layout.j0 b(p pVar) {
        return pVar.f14950d.d();
    }

    public static m4 c(p pVar) {
        return pVar.f14950d.g();
    }

    private static final androidx.compose.ui.layout.j0 f(p pVar) {
        return pVar.f14950d.d();
    }

    private static final androidx.compose.ui.layout.j0 g(p pVar) {
        return pVar.f14950d.d();
    }

    private static final m4 h(p pVar) {
        return pVar.f14950d.g();
    }

    public final void d(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
        w0 w0Var = (w0) this.f14948b.f().n(this.f14947a);
        if (w0Var == null) {
            return;
        }
        int iG = !w0Var.g() ? w0Var.h().g() : w0Var.f().g();
        int iG2 = !w0Var.g() ? w0Var.f().g() : w0Var.h().g();
        if (iG == iG2) {
            return;
        }
        t0 t0Var = this.f14951e;
        int i10 = t0Var != null ? t0Var.i() : 0;
        if (iG > i10) {
            iG = i10;
        }
        if (iG2 > i10) {
            iG2 = i10;
        }
        d4 d4VarE = this.f14950d.e(iG, iG2);
        if (d4VarE == null) {
            return;
        }
        if (!this.f14950d.f()) {
            androidx.compose.ui.graphics.drawscope.f.m2(fVar, d4VarE, this.f14949c, 0.0f, null, null, 0, 60, null);
            return;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.e() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.e() & 4294967295L));
        g2.f32486b.getClass();
        int i11 = g2.f32488d;
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().b(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, i11);
            androidx.compose.ui.graphics.drawscope.f.m2(fVar, d4VarE, this.f14949c, 0.0f, null, null, 0, 60, null);
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    @qd.l
    public final androidx.compose.ui.g0 e() {
        return this.f14952f;
    }

    public final void i(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        this.f14950d = t.c(this.f14950d, j0Var, null, 2, null);
        this.f14948b.a(this.f14947a);
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
        this.f14951e = this.f14948b.h(new androidx.compose.foundation.text.selection.y(this.f14947a, new Function0() { // from class: androidx.compose.foundation.text.modifiers.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return p.a(this.f14940a);
            }
        }, new Function0() { // from class: androidx.compose.foundation.text.modifiers.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return p.c(this.f14941a);
            }
        }));
    }

    public final void k(@qd.l m4 m4Var) {
        m4 m4VarG = this.f14950d.g();
        if (m4VarG != null && !Intrinsics.g(m4VarG.l().n(), m4Var.l().n())) {
            this.f14948b.g(this.f14947a);
        }
        this.f14950d = t.c(this.f14950d, null, m4Var, 1, null);
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
        t0 t0Var = this.f14951e;
        if (t0Var != null) {
            this.f14948b.b(t0Var);
            this.f14951e = null;
        }
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        t0 t0Var = this.f14951e;
        if (t0Var != null) {
            this.f14948b.b(t0Var);
            this.f14951e = null;
        }
    }

    private p(long j10, w3 w3Var, long j11, t tVar) {
        this.f14947a = j10;
        this.f14948b = w3Var;
        this.f14949c = j11;
        this.f14950d = tVar;
        this.f14952f = androidx.compose.ui.input.pointer.b0.b(q.a(w3Var, j10, new Function0() { // from class: androidx.compose.foundation.text.modifiers.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return p.b(this.f14945a);
            }
        }), androidx.compose.ui.input.pointer.a0.f33773a.d(), false, 2, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public p(long j10, w3 w3Var, long j11, t tVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 8) != 0) {
            t.f14966c.getClass();
            tVar = t.f14968e;
        }
        this(j10, w3Var, j11, tVar);
    }
}