package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Padding.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BP\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\f*\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\"\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b'\u0010!\"\u0004\b(\u0010#R\"\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b)\u0010!\"\u0004\b*\u0010#R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b0\u00102¨\u00063"}, d2 = {"Landroidx/compose/foundation/layout/x7;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/layout/f8;", "Landroidx/compose/ui/unit/i;", "start", "top", "end", "bottom", "", "rtlAware", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(FFFFZLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()Landroidx/compose/foundation/layout/f8;", "node", "s", "(Landroidx/compose/foundation/layout/f8;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "c", "(Landroidx/compose/ui/platform/n2;)V", "F", "k", "()F", "q", "(F)V", "d", "l", "r", "g", "n", "f", "m", "Z", "j", "()Z", "p", "(Z)V", "h", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingElement\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/layout/internal/InlineClassHelperKt\n*L\n1#1,520:1\n107#2:521\n107#2:522\n107#2:523\n107#2:524\n118#2:529\n118#2:530\n118#2:531\n118#2:532\n93#3,4:525\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingElement\n*L\n389#1:521\n390#1:522\n391#1:523\n392#1:524\n379#1:529\n380#1:530\n381#1:531\n382#1:532\n388#1:525,4\n*E\n"})
final class x7 extends androidx.compose.ui.node.g1<f8> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f10663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f10664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f10665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f10666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f10667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.platform.n2, Unit> f10668h;

    public x7(float f10, float f11, float f12, float f13, boolean z10, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0 : f10, (i10 & 2) != 0 ? 0 : f11, (i10 & 4) != 0 ? 0 : f12, (i10 & 8) != 0 ? 0 : f13, z10, function1);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        this.f10668h.invoke(n2Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f8 a() {
        return new f8(this.f10663c, this.f10664d, this.f10665e, this.f10666f, this.f10667g, null);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        x7 x7Var = obj instanceof x7 ? (x7) obj : null;
        return x7Var != null && androidx.compose.ui.unit.i.l(this.f10663c, x7Var.f10663c) && androidx.compose.ui.unit.i.l(this.f10664d, x7Var.f10664d) && androidx.compose.ui.unit.i.l(this.f10665e, x7Var.f10665e) && androidx.compose.ui.unit.i.l(this.f10666f, x7Var.f10666f) && this.f10667g == x7Var.f10667g;
    }

    public final float f() {
        return this.f10666f;
    }

    public final float g() {
        return this.f10665e;
    }

    @qd.l
    public final Function1<androidx.compose.ui.platform.n2, Unit> h() {
        return this.f10668h;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Boolean.hashCode(this.f10667g) + androidx.compose.animation.v0.a(this.f10666f, androidx.compose.animation.v0.a(this.f10665e, androidx.compose.animation.v0.a(this.f10664d, Float.hashCode(this.f10663c) * 31, 31), 31), 31);
    }

    public final boolean j() {
        return this.f10667g;
    }

    public final float k() {
        return this.f10663c;
    }

    public final float l() {
        return this.f10664d;
    }

    public final void m(float f10) {
        this.f10666f = f10;
    }

    public final void n(float f10) {
        this.f10665e = f10;
    }

    public final void p(boolean z10) {
        this.f10667g = z10;
    }

    public final void q(float f10) {
        this.f10663c = f10;
    }

    public final void r(float f10) {
        this.f10664d = f10;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l f8 f8Var) {
        f8Var.qc(this.f10663c);
        f8Var.rc(this.f10664d);
        f8Var.oc(this.f10665e);
        f8Var.nc(this.f10666f);
        f8Var.pc(this.f10667g);
    }

    public /* synthetic */ x7(float f10, float f11, float f12, float f13, boolean z10, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, z10, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private x7(float f10, float f11, float f12, float f13, boolean z10, Function1<? super androidx.compose.ui.platform.n2, Unit> function1) {
        this.f10663c = f10;
        this.f10664d = f11;
        this.f10665e = f12;
        this.f10666f = f13;
        this.f10667g = z10;
        this.f10668h = function1;
        boolean z11 = true;
        boolean z12 = f10 >= 0.0f || Float.isNaN(f10);
        float f14 = this.f10664d;
        boolean z13 = z12 & (f14 >= 0.0f || Float.isNaN(f14));
        float f15 = this.f10665e;
        boolean z14 = z13 & (f15 >= 0.0f || Float.isNaN(f15));
        float f16 = this.f10666f;
        if (f16 < 0.0f && !Float.isNaN(f16)) {
            z11 = false;
        }
        if (!z14 || !z11) {
            w.a.f("Padding must be non-negative");
        }
    }
}