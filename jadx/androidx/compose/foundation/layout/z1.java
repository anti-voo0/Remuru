package androidx.compose.foundation.layout;

import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContextualFlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0013\u001a\u00020\u000b*\u00020\u000b2\b\b\u0001\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0017\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0097\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u001b\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0097\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ(\u0010 \u001a\u00020\u000b*\u00020\u000b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00030\u001dH\u0097\u0001¢\u0006\u0004\b \u0010!J\u0014\u0010\"\u001a\u00020\u000b*\u00020\u000bH\u0097\u0001¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u001a\u0010\u0005\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010&R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b,\u0010+¨\u0006-"}, d2 = {"Landroidx/compose/foundation/layout/z1;", "Landroidx/compose/foundation/layout/f9;", "Landroidx/compose/foundation/layout/y1;", "", "lineIndex", "indexInLine", "Landroidx/compose/ui/unit/i;", "maxWidthInLine", "maxHeight", "<init>", "(IIFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/g0;", "", "fraction", "f", "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;", "weight", "", "fill", "g", "(Landroidx/compose/ui/g0;FZ)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/e$c;", "alignment", "n", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/e$c;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/u;", "alignmentLine", "j", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/u;)Landroidx/compose/ui/g0;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j1;", "alignmentLineBlock", "d", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "o", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "b", "I", "()I", "c", "e", "F", "p", "()F", "l", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nContextualFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextualFlowLayout.kt\nandroidx/compose/foundation/layout/ContextualFlowRowScopeImpl\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,584:1\n93#2,4:585\n*S KotlinDebug\n*F\n+ 1 ContextualFlowLayout.kt\nandroidx/compose/foundation/layout/ContextualFlowRowScopeImpl\n*L\n343#1:585,4\n*E\n"})
public final class z1 implements f9, y1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10727f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ h9 f10728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f10731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f10732e;

    public /* synthetic */ z1(int i10, int i11, float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, f10, f11);
    }

    @Override // androidx.compose.foundation.layout.y1
    public int b() {
        return this.f10729b;
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var, @qd.l Function1<? super androidx.compose.ui.layout.j1, Integer> function1) {
        return this.f10728a.d(g0Var, function1);
    }

    @Override // androidx.compose.foundation.layout.y1
    public int e() {
        return this.f10730c;
    }

    @Override // androidx.compose.foundation.layout.y1
    @qd.l
    public androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var, float f10) {
        if (0.0f > f10 || f10 > 1.0f) {
            w.a.f("invalid fraction " + f10 + "; must be >= 0 and <= 1.0");
        }
        return g0Var.w3(new p2(f10));
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 g(@qd.l androidx.compose.ui.g0 g0Var, @androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10, boolean z10) {
        return this.f10728a.g(g0Var, f10, z10);
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.layout.u uVar) {
        return this.f10728a.j(g0Var, uVar);
    }

    @Override // androidx.compose.foundation.layout.y1
    public float l() {
        return this.f10732e;
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 n(@qd.l androidx.compose.ui.g0 g0Var, @qd.l e.c cVar) {
        return this.f10728a.n(g0Var, cVar);
    }

    @Override // androidx.compose.foundation.layout.f9
    @androidx.compose.runtime.a9
    @qd.l
    public androidx.compose.ui.g0 o(@qd.l androidx.compose.ui.g0 g0Var) {
        return this.f10728a.o(g0Var);
    }

    @Override // androidx.compose.foundation.layout.y1
    public float p() {
        return this.f10731d;
    }

    private z1(int i10, int i11, float f10, float f11) {
        this.f10728a = h9.f10034a;
        this.f10729b = i10;
        this.f10730c = i11;
        this.f10731d = f10;
        this.f10732e = f11;
    }
}