package androidx.compose.ui.input.pointer;

import androidx.camera.core.impl.r3;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PointerIcon.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\"\u001a\u0004\b#\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0015¨\u0006'"}, d2 = {"Landroidx/compose/ui/input/pointer/y;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/input/pointer/z;", "Landroidx/compose/ui/input/pointer/a0;", "icon", "", "overrideDescendants", "<init>", "(Landroidx/compose/ui/input/pointer/a0;Z)V", "j", "()Landroidx/compose/ui/input/pointer/z;", "node", "", "m", "(Landroidx/compose/ui/input/pointer/z;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Landroidx/compose/ui/input/pointer/a0;", "f", "()Z", "g", "(Landroidx/compose/ui/input/pointer/a0;Z)Landroidx/compose/ui/input/pointer/y;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/input/pointer/a0;", "k", "d", "Z", "l", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class y extends g1<z> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f33993e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final a0 f33994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f33995d;

    public y(@qd.l a0 a0Var, boolean z10) {
        this.f33994c = a0Var;
        this.f33995d = z10;
    }

    public static y h(y yVar, a0 a0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            a0Var = yVar.f33994c;
        }
        if ((i10 & 2) != 0) {
            z10 = yVar.f33995d;
        }
        yVar.getClass();
        return new y(a0Var, z10);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("pointerHoverIcon");
        n2Var.b().c("icon", this.f33994c);
        n2Var.b().c("overrideDescendants", Boolean.valueOf(this.f33995d));
    }

    @qd.l
    public final a0 e() {
        return this.f33994c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.g(this.f33994c, yVar.f33994c) && this.f33995d == yVar.f33995d;
    }

    public final boolean f() {
        return this.f33995d;
    }

    @qd.l
    public final y g(@qd.l a0 a0Var, boolean z10) {
        return new y(a0Var, z10);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Boolean.hashCode(this.f33995d) + (this.f33994c.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public z a() {
        return new z(this.f33994c, this.f33995d);
    }

    @qd.l
    public final a0 k() {
        return this.f33994c;
    }

    public final boolean l() {
        return this.f33995d;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l z zVar) {
        zVar.wc(this.f33994c);
        zVar.xc(this.f33995d);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PointerHoverIconModifierElement(icon=");
        sb2.append(this.f33994c);
        sb2.append(", overrideDescendants=");
        return r3.a(sb2, this.f33995d, ')');
    }

    public /* synthetic */ y(a0 a0Var, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(a0Var, (i10 & 2) != 0 ? false : z10);
    }
}