package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Offset.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u000b*\u00020\nH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR(\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R(\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b'\u0010\"¨\u0006("}, d2 = {"Landroidx/compose/foundation/layout/t7;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/layout/v7;", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/r;", "Lkotlin/ExtensionFunctionType;", "offset", "", "rtlAware", "Landroidx/compose/ui/platform/n2;", "", "inspectorInfo", "<init>", "(Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;)V", "e", "()Landroidx/compose/foundation/layout/v7;", "node", "j", "(Landroidx/compose/foundation/layout/v7;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "c", "(Landroidx/compose/ui/platform/n2;)V", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "d", "Z", "h", "()Z", "f", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class t7 extends androidx.compose.ui.node.g1<v7> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.unit.e, androidx.compose.ui.unit.r> f10470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f10471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.platform.n2, Unit> f10472e;

    /* JADX WARN: Multi-variable type inference failed */
    public t7(@qd.l Function1<? super androidx.compose.ui.unit.e, androidx.compose.ui.unit.r> function1, boolean z10, @qd.l Function1<? super androidx.compose.ui.platform.n2, Unit> function12) {
        this.f10470c = function1;
        this.f10471d = z10;
        this.f10472e = function12;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        this.f10472e.invoke(n2Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public v7 a() {
        return new v7(this.f10470c, this.f10471d);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        t7 t7Var = obj instanceof t7 ? (t7) obj : null;
        return t7Var != null && this.f10470c == t7Var.f10470c && this.f10471d == t7Var.f10471d;
    }

    @qd.l
    public final Function1<androidx.compose.ui.platform.n2, Unit> f() {
        return this.f10472e;
    }

    @qd.l
    public final Function1<androidx.compose.ui.unit.e, androidx.compose.ui.unit.r> g() {
        return this.f10470c;
    }

    public final boolean h() {
        return this.f10471d;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Boolean.hashCode(this.f10471d) + (this.f10470c.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l v7 v7Var) {
        v7Var.mc(this.f10470c, this.f10471d);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("OffsetPxModifier(offset=");
        sb2.append(this.f10470c);
        sb2.append(", rtlAware=");
        return androidx.camera.core.impl.r3.a(sb2, this.f10471d, ')');
    }
}