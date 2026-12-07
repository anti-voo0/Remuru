package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsets.android.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010#R:\u0010-\u001a\u00070$¢\u0006\u0002\b%2\u0010\u0010'\u001a\f0$¢\u0006\u0002\b%¢\u0006\u0002\b&8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R+\u00102\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010(\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00063"}, d2 = {"Landroidx/compose/foundation/layout/k;", "Landroidx/compose/foundation/layout/qa;", "", "type", "", "name", "<init>", "(ILjava/lang/String;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "d", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I", "a", "(Landroidx/compose/ui/unit/e;)I", "b", "c", "Landroidx/core/view/o3;", "windowInsetsCompat", "typeMask", "", "j", "(Landroidx/core/view/o3;I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "I", "f", "Ljava/lang/String;", "Landroidx/core/graphics/m;", "Lrd/a;", "Lkotlin/jvm/internal/EnhancedNullability;", "<set-?>", "Landroidx/compose/runtime/e5;", "e", "()Landroidx/core/graphics/m;", "h", "(Landroidx/core/graphics/m;)V", "insets", "g", "()Z", "i", "(Z)V", "isVisible", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsets.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/AndroidWindowInsets\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,723:1\n85#2:724\n117#2,2:725\n85#2:727\n117#2,2:728\n*S KotlinDebug\n*F\n+ 1 WindowInsets.android.kt\nandroidx/compose/foundation/layout/AndroidWindowInsets\n*L\n59#1:724\n59#1:725,2\n65#1:727\n65#1:728,2\n*E\n"})
public final class k implements qa {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10102f = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f10104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f10105d = androidx.compose.runtime.y8.g(androidx.core.graphics.m.f43019e, null, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f10106e = androidx.compose.runtime.y8.g(Boolean.TRUE, null, 2, null);

    public k(int i10, @qd.l String str) {
        this.f10103b = i10;
        this.f10104c = str;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int a(@qd.l androidx.compose.ui.unit.e eVar) {
        return e().f43021b;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int b(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        return e().f43022c;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int c(@qd.l androidx.compose.ui.unit.e eVar) {
        return e().f43023d;
    }

    @Override // androidx.compose.foundation.layout.qa
    public int d(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        return e().f43020a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final androidx.core.graphics.m e() {
        return (androidx.core.graphics.m) this.f10105d.getValue();
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && this.f10103b == ((k) obj).f10103b;
    }

    public final int f() {
        return this.f10103b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean g() {
        return ((Boolean) this.f10106e.getValue()).booleanValue();
    }

    public final void h(@qd.l androidx.core.graphics.m mVar) {
        this.f10105d.setValue(mVar);
    }

    public int hashCode() {
        return this.f10103b;
    }

    public final void i(boolean z10) {
        this.f10106e.setValue(Boolean.valueOf(z10));
    }

    public final void j(@qd.l androidx.core.view.o3 o3Var, int i10) {
        if (i10 == 0 || (i10 & this.f10103b) != 0) {
            h(o3Var.f(this.f10103b));
            i(o3Var.C(this.f10103b));
        }
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f10104c);
        sb2.append('(');
        sb2.append(e().f43020a);
        sb2.append(", ");
        sb2.append(e().f43021b);
        sb2.append(", ");
        sb2.append(e().f43022c);
        sb2.append(", ");
        return androidx.collection.j0.a(sb2, e().f43023d, ')');
    }
}