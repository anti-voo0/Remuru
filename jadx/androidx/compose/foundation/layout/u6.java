package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/u6;", "", "", "left", "top", "right", "bottom", "<init>", "(IIII)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "b", "d", "c", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class u6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10498e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10502d;

    public u6(int i10, int i11, int i12, int i13) {
        this.f10499a = i10;
        this.f10500b = i11;
        this.f10501c = i12;
        this.f10502d = i13;
    }

    public final int a() {
        return this.f10502d;
    }

    public final int b() {
        return this.f10499a;
    }

    public final int c() {
        return this.f10501c;
    }

    public final int d() {
        return this.f10500b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u6)) {
            return false;
        }
        u6 u6Var = (u6) obj;
        return this.f10499a == u6Var.f10499a && this.f10500b == u6Var.f10500b && this.f10501c == u6Var.f10501c && this.f10502d == u6Var.f10502d;
    }

    public int hashCode() {
        return (((((this.f10499a * 31) + this.f10500b) * 31) + this.f10501c) * 31) + this.f10502d;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("InsetsValues(left=");
        sb2.append(this.f10499a);
        sb2.append(", top=");
        sb2.append(this.f10500b);
        sb2.append(", right=");
        sb2.append(this.f10501c);
        sb2.append(", bottom=");
        return androidx.collection.j0.a(sb2, this.f10502d, ')');
    }
}