package androidx.compose.foundation.layout;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010\u0019R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Landroidx/compose/foundation/layout/f8;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/unit/i;", "start", "top", "end", "bottom", "", "rtlAware", "<init>", "(FFFFZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "p", "F", "kc", "()F", "qc", "(F)V", "q", "lc", "rc", "r", "ic", "oc", "s", "hc", "nc", "t", "Z", "jc", "()Z", "pc", "(Z)V", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,520:1\n118#2:521\n118#2:522\n118#2:523\n118#2:524\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingNode\n*L\n434#1:521\n435#1:522\n436#1:523\n437#1:524\n*E\n"})
final class f8 extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f9937p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f9938q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f9939r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f9940s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f9941t;

    public f8(float f10, float f11, float f12, float f13, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : f10, (i10 & 2) != 0 ? 0 : f11, (i10 & 4) != 0 ? 0 : f12, (i10 & 8) != 0 ? 0 : f13, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mc(f8 f8Var, androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        if (f8Var.f9941t) {
            t2.a.e0(aVar, t2Var, aVar.f8(f8Var.f9937p), aVar.f8(f8Var.f9938q), 0.0f, 4, null);
        } else {
            t2.a.P(aVar, t2Var, aVar.f8(f8Var.f9937p), aVar.f8(f8Var.f9938q), 0.0f, 4, null);
        }
        return Unit.f107790a;
    }

    public final float hc() {
        return this.f9940s;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        int iF8 = h1Var.f8(this.f9939r) + h1Var.f8(this.f9937p);
        int iF82 = h1Var.f8(this.f9940s) + h1Var.f8(this.f9938q);
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.q(j10, -iF8, -iF82));
        return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.d.i(j10, t2VarZ0.w1() + iF8), androidx.compose.ui.unit.d.h(j10, t2VarZ0.t1() + iF82), null, new Function1() { // from class: androidx.compose.foundation.layout.e8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return f8.mc(this.f9914a, t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    public final float ic() {
        return this.f9939r;
    }

    public final boolean jc() {
        return this.f9941t;
    }

    public final float kc() {
        return this.f9937p;
    }

    public final float lc() {
        return this.f9938q;
    }

    public final void nc(float f10) {
        this.f9940s = f10;
    }

    public final void oc(float f10) {
        this.f9939r = f10;
    }

    public final void pc(boolean z10) {
        this.f9941t = z10;
    }

    public final void qc(float f10) {
        this.f9937p = f10;
    }

    public final void rc(float f10) {
        this.f9938q = f10;
    }

    public /* synthetic */ f8(float f10, float f11, float f12, float f13, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, z10);
    }

    private f8(float f10, float f11, float f12, float f13, boolean z10) {
        this.f9937p = f10;
        this.f9938q = f11;
        this.f9939r = f12;
        this.f9940s = f13;
        this.f9941t = z10;
    }
}