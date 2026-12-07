package androidx.compose.material3.pulltorefresh;

import androidx.compose.animation.y2;
import androidx.compose.foundation.s1;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0006*\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b%\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Landroidx/compose/material3/pulltorefresh/j;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/material3/pulltorefresh/r;", "", "isRefreshing", "Lkotlin/Function0;", "", "onRefresh", "enabled", "Landroidx/compose/material3/pulltorefresh/s;", "state", "Landroidx/compose/ui/unit/i;", "threshold", "<init>", "(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/material3/pulltorefresh/s;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "()Landroidx/compose/material3/pulltorefresh/r;", "node", "l", "(Landroidx/compose/material3/pulltorefresh/r;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Z", "k", "()Z", "d", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "f", "Landroidx/compose/material3/pulltorefresh/s;", "h", "()Landroidx/compose/material3/pulltorefresh/s;", "F", "j", "()F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 1)
public final class j extends g1<r> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f26167h = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f26168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f26169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f26170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final s f26171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f26172g;

    public /* synthetic */ j(boolean z10, Function0 function0, boolean z11, s sVar, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, function0, z11, sVar, f10);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("PullToRefreshModifierNode");
        s1.a(this.f26168c, n2Var.b(), "isRefreshing", n2Var).c("onRefresh", this.f26169d);
        s1.a(this.f26170e, n2Var.b(), "enabled", n2Var).c("state", this.f26171f);
        n2Var.b().c("threshold", androidx.compose.ui.unit.i.d(this.f26172g));
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public r a() {
        return new r(this.f26168c, this.f26169d, this.f26170e, this.f26171f, this.f26172g, null);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f26168c == jVar.f26168c && this.f26170e == jVar.f26170e && this.f26169d == jVar.f26169d && Intrinsics.g(this.f26171f, jVar.f26171f) && androidx.compose.ui.unit.i.l(this.f26172g, jVar.f26172g);
    }

    public final boolean f() {
        return this.f26170e;
    }

    @qd.l
    public final Function0<Unit> g() {
        return this.f26169d;
    }

    @qd.l
    public final s h() {
        return this.f26171f;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Float.hashCode(this.f26172g) + ((this.f26171f.hashCode() + ((this.f26169d.hashCode() + y2.a(this.f26170e, Boolean.hashCode(this.f26168c) * 31, 31)) * 31)) * 31);
    }

    public final float j() {
        return this.f26172g;
    }

    public final boolean k() {
        return this.f26168c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l r rVar) {
        rVar.Nc(this.f26169d);
        rVar.Mc(this.f26170e);
        rVar.Pc(this.f26171f);
        rVar.Qc(this.f26172g);
        boolean zJc = rVar.Jc();
        boolean z10 = this.f26168c;
        if (zJc != z10) {
            rVar.Oc(z10);
            rVar.Sc();
        }
    }

    private j(boolean z10, Function0<Unit> function0, boolean z11, s sVar, float f10) {
        this.f26168c = z10;
        this.f26169d = function0;
        this.f26170e = z11;
        this.f26171f = sVar;
        this.f26172g = f10;
    }
}