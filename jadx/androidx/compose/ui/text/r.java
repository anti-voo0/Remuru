package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextMeasurer.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/r;", "", "Landroidx/compose/ui/text/l4;", "textLayoutInput", "<init>", "(Landroidx/compose/ui/text/l4;)V", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/ui/text/l4;", "()Landroidx/compose/ui/text/l4;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36980b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l4 f36981a;

    public r(@qd.l l4 l4Var) {
        this.f36981a = l4Var;
    }

    @qd.l
    public final l4 a() {
        return this.f36981a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        l4 l4Var = this.f36981a;
        r rVar = (r) obj;
        return Intrinsics.g(l4Var.n(), rVar.f36981a.n()) && l4Var.m().a0(rVar.f36981a.m()) && Intrinsics.g(l4Var.i(), rVar.f36981a.i()) && l4Var.g() == rVar.f36981a.g() && l4Var.l() == rVar.f36981a.l() && l4Var.h() == rVar.f36981a.h() && Intrinsics.g(l4Var.d(), rVar.f36981a.d()) && l4Var.f() == rVar.f36981a.f() && l4Var.e() == rVar.f36981a.e() && androidx.compose.ui.unit.c.g(l4Var.c(), rVar.f36981a.c());
    }

    public int hashCode() {
        l4 l4Var = this.f36981a;
        return Long.hashCode(l4Var.c()) + ((l4Var.e().hashCode() + ((l4Var.f().hashCode() + ((l4Var.d().hashCode() + ((Integer.hashCode(l4Var.h()) + ((Boolean.hashCode(l4Var.l()) + ((l4Var.g() + ((l4Var.i().hashCode() + ((l4Var.m().b0() + (l4Var.n().hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }
}