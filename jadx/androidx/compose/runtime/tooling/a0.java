package androidx.compose.runtime.tooling;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposeStackTraceBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\bJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/tooling/a0;", "", "", "group", "dataOffset", "<init>", "(ILjava/lang/Integer;)V", "a", "()I", "b", "()Ljava/lang/Integer;", "c", "(ILjava/lang/Integer;)Landroidx/compose/runtime/tooling/a0;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "f", "Ljava/lang/Integer;", "e", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f31372c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f31373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Integer f31374b;

    public a0(int i10, @qd.m Integer num) {
        this.f31373a = i10;
        this.f31374b = num;
    }

    public static a0 d(a0 a0Var, int i10, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = a0Var.f31373a;
        }
        if ((i11 & 2) != 0) {
            num = a0Var.f31374b;
        }
        a0Var.getClass();
        return new a0(i10, num);
    }

    public final int a() {
        return this.f31373a;
    }

    @qd.m
    public final Integer b() {
        return this.f31374b;
    }

    @qd.l
    public final a0 c(int i10, @qd.m Integer num) {
        return new a0(i10, num);
    }

    @qd.m
    public final Integer e() {
        return this.f31374b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f31373a == a0Var.f31373a && Intrinsics.g(this.f31374b, a0Var.f31374b);
    }

    public final int f() {
        return this.f31373a;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f31373a) * 31;
        Integer num = this.f31374b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @qd.l
    public String toString() {
        return "ObjectLocation(group=" + this.f31373a + ", dataOffset=" + this.f31374b + ')';
    }
}