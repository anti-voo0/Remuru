package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextLinkStyles.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/text/n4;", "", "Landroidx/compose/ui/text/z3;", "style", "focusedStyle", "hoveredStyle", "pressedStyle", "<init>", "(Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/z3;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/compose/ui/text/z3;", "d", "()Landroidx/compose/ui/text/z3;", "b", "c", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n4 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f36872e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final z3 f36873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final z3 f36874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final z3 f36875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final z3 f36876d;

    public n4() {
        this(null, null, null, null, 15, null);
    }

    @qd.m
    public final z3 a() {
        return this.f36874b;
    }

    @qd.m
    public final z3 b() {
        return this.f36875c;
    }

    @qd.m
    public final z3 c() {
        return this.f36876d;
    }

    @qd.m
    public final z3 d() {
        return this.f36873a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof n4)) {
            return false;
        }
        n4 n4Var = (n4) obj;
        return Intrinsics.g(this.f36873a, n4Var.f36873a) && Intrinsics.g(this.f36874b, n4Var.f36874b) && Intrinsics.g(this.f36875c, n4Var.f36875c) && Intrinsics.g(this.f36876d, n4Var.f36876d);
    }

    public int hashCode() {
        z3 z3Var = this.f36873a;
        int iHashCode = (z3Var != null ? z3Var.hashCode() : 0) * 31;
        z3 z3Var2 = this.f36874b;
        int iHashCode2 = (iHashCode + (z3Var2 != null ? z3Var2.hashCode() : 0)) * 31;
        z3 z3Var3 = this.f36875c;
        int iHashCode3 = (iHashCode2 + (z3Var3 != null ? z3Var3.hashCode() : 0)) * 31;
        z3 z3Var4 = this.f36876d;
        return iHashCode3 + (z3Var4 != null ? z3Var4.hashCode() : 0);
    }

    public n4(@qd.m z3 z3Var, @qd.m z3 z3Var2, @qd.m z3 z3Var3, @qd.m z3 z3Var4) {
        this.f36873a = z3Var;
        this.f36874b = z3Var2;
        this.f36875c = z3Var3;
        this.f36876d = z3Var4;
    }

    public /* synthetic */ n4(z3 z3Var, z3 z3Var2, z3 z3Var3, z3 z3Var4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : z3Var, (i10 & 2) != 0 ? null : z3Var2, (i10 & 4) != 0 ? null : z3Var3, (i10 & 8) != 0 ? null : z3Var4);
    }
}