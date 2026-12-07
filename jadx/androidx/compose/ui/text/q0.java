package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiParagraphIntrinsics.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/text/q0;", "", "Landroidx/compose/ui/text/r0;", "intrinsics", "", "startIndex", "endIndex", "<init>", "(Landroidx/compose/ui/text/r0;II)V", "a", "()Landroidx/compose/ui/text/r0;", "b", "()I", "c", "d", "(Landroidx/compose/ui/text/r0;II)Landroidx/compose/ui/text/q0;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/text/r0;", "g", "I", "h", "f", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class q0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f36975d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r0 f36976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36978c;

    public q0(@qd.l r0 r0Var, int i10, int i11) {
        this.f36976a = r0Var;
        this.f36977b = i10;
        this.f36978c = i11;
    }

    public static q0 e(q0 q0Var, r0 r0Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            r0Var = q0Var.f36976a;
        }
        if ((i12 & 2) != 0) {
            i10 = q0Var.f36977b;
        }
        if ((i12 & 4) != 0) {
            i11 = q0Var.f36978c;
        }
        q0Var.getClass();
        return new q0(r0Var, i10, i11);
    }

    @qd.l
    public final r0 a() {
        return this.f36976a;
    }

    public final int b() {
        return this.f36977b;
    }

    public final int c() {
        return this.f36978c;
    }

    @qd.l
    public final q0 d(@qd.l r0 r0Var, int i10, int i11) {
        return new q0(r0Var, i10, i11);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return Intrinsics.g(this.f36976a, q0Var.f36976a) && this.f36977b == q0Var.f36977b && this.f36978c == q0Var.f36978c;
    }

    public final int f() {
        return this.f36978c;
    }

    @qd.l
    public final r0 g() {
        return this.f36976a;
    }

    public final int h() {
        return this.f36977b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f36978c) + androidx.compose.animation.core.r1.a(this.f36977b, this.f36976a.hashCode() * 31, 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphIntrinsicInfo(intrinsics=");
        sb2.append(this.f36976a);
        sb2.append(", startIndex=");
        sb2.append(this.f36977b);
        sb2.append(", endIndex=");
        return androidx.collection.j0.a(sb2, this.f36978c, ')');
    }
}