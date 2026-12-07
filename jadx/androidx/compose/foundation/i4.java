package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Magnifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0099\u0001\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012\u001b\b\u0002\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0002\b\u0006\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u000e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0013\u0010&\u001a\u00020\n*\u00020%H\u0016¢\u0006\u0004\b&\u0010'R%\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010(R'\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0002\b\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010(R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010*R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010*R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010*R\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010,R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103¨\u00064"}, d2 = {"Landroidx/compose/foundation/i4;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/n4;", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/e;", "Lo0/g;", "Lkotlin/ExtensionFunctionType;", "sourceCenter", "magnifierCenter", "Landroidx/compose/ui/unit/m;", "", "onSizeChanged", "", "zoom", "", "useTextDefault", "size", "Landroidx/compose/ui/unit/i;", "cornerRadius", "elevation", "clippingEnabled", "Landroidx/compose/foundation/m5;", "platformMagnifierFactory", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/m5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()Landroidx/compose/foundation/n4;", "node", "f", "(Landroidx/compose/foundation/n4;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Lkotlin/jvm/functions/Function1;", "d", "F", "g", "Z", "h", "J", "i", "j", "k", "l", "Landroidx/compose/foundation/m5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class i4 extends androidx.compose.ui.node.g1<n4> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f9571m = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.unit.e, o0.g> f9572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Function1<androidx.compose.ui.unit.e, o0.g> f9573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Function1<androidx.compose.ui.unit.m, Unit> f9574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f9575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f9576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f9577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f9578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f9579j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f9580k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final m5 f9581l;

    public /* synthetic */ i4(Function1 function1, Function1 function12, Function1 function13, float f10, boolean z10, long j10, float f11, float f12, boolean z11, m5 m5Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function12, function13, f10, z10, j10, f11, f12, z11, m5Var);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("magnifier");
        n2Var.b().c("sourceCenter", this.f9572c);
        n2Var.b().c("magnifierCenter", this.f9573d);
        n2Var.b().c("zoom", Float.valueOf(this.f9575f));
        n2Var.b().c("size", androidx.compose.ui.unit.m.c(this.f9577h));
        g4.a(this.f9579j, g4.a(this.f9578i, n2Var.b(), "cornerRadius", n2Var), "elevation", n2Var).c("clippingEnabled", Boolean.valueOf(this.f9580k));
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public n4 a() {
        return new n4(this.f9572c, this.f9573d, this.f9574e, this.f9575f, this.f9576g, this.f9577h, this.f9578i, this.f9579j, this.f9580k, this.f9581l, null);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i4)) {
            return false;
        }
        i4 i4Var = (i4) obj;
        return this.f9572c == i4Var.f9572c && this.f9573d == i4Var.f9573d && this.f9575f == i4Var.f9575f && this.f9576g == i4Var.f9576g && androidx.compose.ui.unit.m.l(this.f9577h, i4Var.f9577h) && androidx.compose.ui.unit.i.l(this.f9578i, i4Var.f9578i) && androidx.compose.ui.unit.i.l(this.f9579j, i4Var.f9579j) && this.f9580k == i4Var.f9580k && this.f9574e == i4Var.f9574e && Intrinsics.g(this.f9581l, i4Var.f9581l);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l n4 n4Var) {
        n4Var.Lc(this.f9572c, this.f9573d, this.f9575f, this.f9576g, this.f9577h, this.f9578i, this.f9579j, this.f9580k, this.f9574e, this.f9581l);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = this.f9572c.hashCode() * 31;
        Function1<androidx.compose.ui.unit.e, o0.g> function1 = this.f9573d;
        int iA = androidx.compose.animation.y2.a(this.f9580k, androidx.compose.animation.v0.a(this.f9579j, androidx.compose.animation.v0.a(this.f9578i, h4.a(this.f9577h, androidx.compose.animation.y2.a(this.f9576g, androidx.compose.animation.v0.a(this.f9575f, (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31);
        Function1<androidx.compose.ui.unit.m, Unit> function12 = this.f9574e;
        return this.f9581l.hashCode() + ((iA + (function12 != null ? function12.hashCode() : 0)) * 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private i4(Function1<? super androidx.compose.ui.unit.e, o0.g> function1, Function1<? super androidx.compose.ui.unit.e, o0.g> function12, Function1<? super androidx.compose.ui.unit.m, Unit> function13, float f10, boolean z10, long j10, float f11, float f12, boolean z11, m5 m5Var) {
        this.f9572c = function1;
        this.f9573d = function12;
        this.f9574e = function13;
        this.f9575f = f10;
        this.f9576g = z10;
        this.f9577h = j10;
        this.f9578i = f11;
        this.f9579j = f12;
        this.f9580k = z11;
        this.f9581l = m5Var;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i4(Function1 function1, Function1 function12, Function1 function13, float f10, boolean z10, long j10, float f11, float f12, boolean z11, m5 m5Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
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
        this(function1, function12, function13, f10, z10, j11, f11, f12, (i10 & 256) != 0 ? true : z11, m5Var);
    }
}