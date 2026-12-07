package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextFieldTextLayoutModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bg\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u00126\u0010\u0014\u001a2\u0012\u0004\u0012\u00020\f\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000b¢\u0006\u0002\b\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u0012*\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010,RD\u0010\u0014\u001a2\u0012\u0004\u0012\u00020\f\u0012\u001b\u0012\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000b¢\u0006\u0002\b\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Landroidx/compose/foundation/text/input/internal/y6;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/text/input/internal/a7;", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/ui/text/v4;", "textStyle", "", "singleLine", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/e;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/m4;", "Lkotlin/ParameterName;", "name", "getResult", "", "Lkotlin/ExtensionFunctionType;", "onTextLayout", "Landroidx/compose/foundation/text/m5;", "keyboardOptions", "<init>", "(Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/ui/text/v4;ZLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/m5;)V", "e", "()Landroidx/compose/foundation/text/input/internal/a7;", "node", "f", "(Landroidx/compose/foundation/text/input/internal/a7;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/text/input/internal/d7;", "d", "Landroidx/compose/foundation/text/input/internal/n7;", "Landroidx/compose/ui/text/v4;", "Z", "g", "Lkotlin/jvm/functions/Function2;", "h", "Landroidx/compose/foundation/text/m5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class y6 extends androidx.compose.ui.node.g1<a7> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f14586i = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final d7 f14587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final n7 f14588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.v4 f14589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f14590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final Function2<androidx.compose.ui.unit.e, Function0<androidx.compose.ui.text.m4>, Unit> f14591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.text.m5 f14592h;

    /* JADX WARN: Multi-variable type inference failed */
    public y6(@qd.l d7 d7Var, @qd.l n7 n7Var, @qd.l androidx.compose.ui.text.v4 v4Var, boolean z10, @qd.m Function2<? super androidx.compose.ui.unit.e, ? super Function0<androidx.compose.ui.text.m4>, Unit> function2, @qd.l androidx.compose.foundation.text.m5 m5Var) {
        this.f14587c = d7Var;
        this.f14588d = n7Var;
        this.f14589e = v4Var;
        this.f14590f = z10;
        this.f14591g = function2;
        this.f14592h = m5Var;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a7 a() {
        return new a7(this.f14587c, this.f14588d, this.f14589e, this.f14590f, this.f14591g, this.f14592h);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y6)) {
            return false;
        }
        y6 y6Var = (y6) obj;
        return this.f14590f == y6Var.f14590f && Intrinsics.g(this.f14587c, y6Var.f14587c) && Intrinsics.g(this.f14588d, y6Var.f14588d) && Intrinsics.g(this.f14589e, y6Var.f14589e) && this.f14591g == y6Var.f14591g && Intrinsics.g(this.f14592h, y6Var.f14592h);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l a7 a7Var) {
        a7Var.uc(this.f14587c, this.f14588d, this.f14589e, this.f14590f, this.f14591g, this.f14592h);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iA = x6.a(this.f14589e, (this.f14588d.hashCode() + ((this.f14587c.hashCode() + (Boolean.hashCode(this.f14590f) * 31)) * 31)) * 31, 31);
        Function2<androidx.compose.ui.unit.e, Function0<androidx.compose.ui.text.m4>, Unit> function2 = this.f14591g;
        return this.f14592h.hashCode() + ((iA + (function2 != null ? function2.hashCode() : 0)) * 31);
    }
}