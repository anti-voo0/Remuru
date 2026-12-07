package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u007f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0006\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u000f*\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010&R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010)R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010)R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010+R\u001c\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u001c\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010/R\u0014\u0010\u0014\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010)¨\u00064"}, d2 = {"Landroidx/compose/foundation/e2;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/g2;", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/e4;", "indicationNodeFactory", "", "useLocalIndication", "enabled", "", "onClickLabel", "Landroidx/compose/ui/semantics/n;", "role", "Lkotlin/Function0;", "", "onClick", "onLongClickLabel", "onLongClick", "onDoubleClick", "hapticFeedbackEnabled", "<init>", "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()Landroidx/compose/foundation/g2;", "node", "f", "(Landroidx/compose/foundation/g2;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/interaction/j;", "d", "Landroidx/compose/foundation/e4;", "Z", "g", "Ljava/lang/String;", "h", "Landroidx/compose/ui/semantics/n;", "i", "Lkotlin/jvm/functions/Function0;", "j", "k", "l", "m", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e2 extends androidx.compose.ui.node.g1<g2> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.interaction.j f8145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final e4 f8146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f8147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f8148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final String f8149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.semantics.n f8150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f8151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final String f8152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final Function0<Unit> f8153k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private final Function0<Unit> f8154l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f8155m;

    public /* synthetic */ e2(androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z10, boolean z11, String str, androidx.compose.ui.semantics.n nVar, Function0 function0, String str2, Function0 function02, Function0 function03, boolean z12, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, e4Var, z10, z11, str, nVar, function0, str2, function02, function03, z12);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("combinedClickable");
        n2Var.b().c("indicationNodeFactory", this.f8146d);
        n2Var.b().c("interactionSource", this.f8145c);
        s1.a(this.f8148f, n2Var.b(), "enabled", n2Var).c("onClickLabel", this.f8149g);
        n2Var.b().c("role", this.f8150h);
        n2Var.b().c("onClick", this.f8151i);
        n2Var.b().c("onDoubleClick", this.f8154l);
        n2Var.b().c("onLongClick", this.f8153k);
        n2Var.b().c("onLongClickLabel", this.f8152j);
        n2Var.b().c("hapticFeedbackEnabled", Boolean.valueOf(this.f8155m));
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public g2 a() {
        return new g2(this.f8151i, this.f8152j, this.f8153k, this.f8154l, this.f8155m, this.f8145c, this.f8146d, this.f8147e, this.f8148f, this.f8149g, this.f8150h, null);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e2.class != obj.getClass()) {
            return false;
        }
        e2 e2Var = (e2) obj;
        return Intrinsics.g(this.f8145c, e2Var.f8145c) && Intrinsics.g(this.f8146d, e2Var.f8146d) && this.f8147e == e2Var.f8147e && this.f8148f == e2Var.f8148f && Intrinsics.g(this.f8149g, e2Var.f8149g) && Intrinsics.g(this.f8150h, e2Var.f8150h) && this.f8151i == e2Var.f8151i && Intrinsics.g(this.f8152j, e2Var.f8152j) && this.f8153k == e2Var.f8153k && this.f8154l == e2Var.f8154l && this.f8155m == e2Var.f8155m;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l g2 g2Var) {
        g2Var.Hd(this.f8155m);
        g2Var.Id(this.f8151i, this.f8152j, this.f8153k, this.f8154l, this.f8145c, this.f8146d, this.f8147e, this.f8148f, this.f8149g, this.f8150h);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        androidx.compose.foundation.interaction.j jVar = this.f8145c;
        int iHashCode = (jVar != null ? jVar.hashCode() : 0) * 31;
        e4 e4Var = this.f8146d;
        int iA = androidx.compose.animation.y2.a(this.f8148f, androidx.compose.animation.y2.a(this.f8147e, (iHashCode + (e4Var != null ? e4Var.hashCode() : 0)) * 31, 31), 31);
        String str = this.f8149g;
        int iHashCode2 = (iA + (str != null ? str.hashCode() : 0)) * 31;
        androidx.compose.ui.semantics.n nVar = this.f8150h;
        int iHashCode3 = (this.f8151i.hashCode() + ((iHashCode2 + (nVar != null ? Integer.hashCode(nVar.p()) : 0)) * 31)) * 31;
        String str2 = this.f8152j;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Function0<Unit> function0 = this.f8153k;
        int iHashCode5 = (iHashCode4 + (function0 != null ? function0.hashCode() : 0)) * 31;
        Function0<Unit> function02 = this.f8154l;
        return Boolean.hashCode(this.f8155m) + ((iHashCode5 + (function02 != null ? function02.hashCode() : 0)) * 31);
    }

    private e2(androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z10, boolean z11, String str, androidx.compose.ui.semantics.n nVar, Function0<Unit> function0, String str2, Function0<Unit> function02, Function0<Unit> function03, boolean z12) {
        this.f8145c = jVar;
        this.f8146d = e4Var;
        this.f8147e = z10;
        this.f8148f = z11;
        this.f8149g = str;
        this.f8150h = nVar;
        this.f8151i = function0;
        this.f8152j = str2;
        this.f8153k = function02;
        this.f8154l = function03;
        this.f8155m = z12;
    }
}