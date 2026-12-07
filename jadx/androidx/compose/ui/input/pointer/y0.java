package androidx.compose.ui.input.pointer;

import androidx.compose.ui.input.pointer.t0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PointerIcon.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/input/pointer/y0;", "Landroidx/compose/ui/input/pointer/g;", "Landroidx/compose/ui/input/pointer/a0;", "icon", "", "overrideDescendants", "Landroidx/compose/ui/node/s;", "touchBoundsExpansion", "<init>", "(Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)V", "Landroidx/compose/ui/input/pointer/t0;", "pointerType", "sc", "(I)Z", "", "ic", "(Landroidx/compose/ui/input/pointer/a0;)V", "", "u", "Ljava/lang/String;", "yc", "()Ljava/lang/String;", "traverseKey", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class y0 extends g {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f33996v = 8;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final String f33997u;

    public y0(@qd.l a0 a0Var, boolean z10, @qd.m androidx.compose.ui.node.s sVar) {
        super(a0Var, z10, sVar);
        this.f33997u = "androidx.compose.ui.input.pointer.StylusHoverIcon";
    }

    @Override // androidx.compose.ui.input.pointer.g
    public void ic(@qd.m a0 a0Var) {
        c0 c0VarRc = rc();
        if (c0VarRc != null) {
            c0VarRc.a(a0Var);
        }
    }

    @Override // androidx.compose.ui.input.pointer.g
    public boolean sc(int i10) {
        t0.a aVar = t0.f33964b;
        aVar.getClass();
        if (i10 == t0.c()) {
            return true;
        }
        aVar.getClass();
        return i10 == t0.a();
    }

    @Override // androidx.compose.ui.node.r2
    public Object v6() {
        return this.f33997u;
    }

    @qd.l
    public String yc() {
        return this.f33997u;
    }

    public /* synthetic */ y0(a0 a0Var, boolean z10, androidx.compose.ui.node.s sVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(a0Var, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : sVar);
    }
}