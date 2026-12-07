package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Offset.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B8\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\n*\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'R(\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006+"}, d2 = {"Landroidx/compose/foundation/layout/l7;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/layout/s7;", "Landroidx/compose/ui/unit/i;", "x", "y", "", "rtlAware", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(FFZLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()Landroidx/compose/foundation/layout/s7;", "node", "k", "(Landroidx/compose/foundation/layout/s7;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "c", "(Landroidx/compose/ui/platform/n2;)V", "F", "h", "()F", "d", "j", "Z", "g", "()Z", "f", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class l7 extends androidx.compose.ui.node.g1<s7> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f10208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f10209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f10210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.platform.n2, Unit> f10211f;

    public /* synthetic */ l7(float f10, float f11, boolean z10, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, z10, function1);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        this.f10211f.invoke(n2Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public s7 a() {
        return new s7(this.f10208c, this.f10209d, this.f10210e, null);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        l7 l7Var = obj instanceof l7 ? (l7) obj : null;
        return l7Var != null && androidx.compose.ui.unit.i.l(this.f10208c, l7Var.f10208c) && androidx.compose.ui.unit.i.l(this.f10209d, l7Var.f10209d) && this.f10210e == l7Var.f10210e;
    }

    @qd.l
    public final Function1<androidx.compose.ui.platform.n2, Unit> f() {
        return this.f10211f;
    }

    public final boolean g() {
        return this.f10210e;
    }

    public final float h() {
        return this.f10208c;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Boolean.hashCode(this.f10210e) + androidx.compose.animation.v0.a(this.f10209d, Float.hashCode(this.f10208c) * 31, 31);
    }

    public final float j() {
        return this.f10209d;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l s7 s7Var) {
        s7Var.oc(this.f10208c, this.f10209d, this.f10210e);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("OffsetModifierElement(x=");
        androidx.compose.foundation.j1.a(this.f10208c, sb2, ", y=");
        androidx.compose.foundation.j1.a(this.f10209d, sb2, ", rtlAware=");
        return androidx.camera.core.impl.r3.a(sb2, this.f10210e, ')');
    }

    /* JADX WARN: Multi-variable type inference failed */
    private l7(float f10, float f11, boolean z10, Function1<? super androidx.compose.ui.platform.n2, Unit> function1) {
        this.f10208c = f10;
        this.f10209d = f11;
        this.f10210e = z10;
        this.f10211f = function1;
    }
}