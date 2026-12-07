package androidx.compose.runtime.tooling;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposeStackTrace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ2\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, d2 = {"Landroidx/compose/runtime/tooling/d;", "", "", "groupKey", "Landroidx/compose/runtime/tooling/h0;", "sourceInfo", "groupOffset", "<init>", "(ILandroidx/compose/runtime/tooling/h0;Ljava/lang/Integer;)V", "a", "()I", "b", "()Landroidx/compose/runtime/tooling/h0;", "c", "()Ljava/lang/Integer;", "d", "(ILandroidx/compose/runtime/tooling/h0;Ljava/lang/Integer;)Landroidx/compose/runtime/tooling/d;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "f", "Landroidx/compose/runtime/tooling/h0;", "h", "Ljava/lang/Integer;", "g", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f31381d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f31382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final h0 f31383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Integer f31384c;

    public d(int i10, @qd.m h0 h0Var, @qd.m Integer num) {
        this.f31382a = i10;
        this.f31383b = h0Var;
        this.f31384c = num;
    }

    public static d e(d dVar, int i10, h0 h0Var, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = dVar.f31382a;
        }
        if ((i11 & 2) != 0) {
            h0Var = dVar.f31383b;
        }
        if ((i11 & 4) != 0) {
            num = dVar.f31384c;
        }
        dVar.getClass();
        return new d(i10, h0Var, num);
    }

    public final int a() {
        return this.f31382a;
    }

    @qd.m
    public final h0 b() {
        return this.f31383b;
    }

    @qd.m
    public final Integer c() {
        return this.f31384c;
    }

    @qd.l
    public final d d(int i10, @qd.m h0 h0Var, @qd.m Integer num) {
        return new d(i10, h0Var, num);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f31382a == dVar.f31382a && Intrinsics.g(this.f31383b, dVar.f31383b) && Intrinsics.g(this.f31384c, dVar.f31384c);
    }

    public final int f() {
        return this.f31382a;
    }

    @qd.m
    public final Integer g() {
        return this.f31384c;
    }

    @qd.m
    public final h0 h() {
        return this.f31383b;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f31382a) * 31;
        h0 h0Var = this.f31383b;
        int iHashCode2 = (iHashCode + (h0Var == null ? 0 : h0Var.hashCode())) * 31;
        Integer num = this.f31384c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        return "ComposeStackTraceFrame(groupKey=" + this.f31382a + ", sourceInfo=" + this.f31383b + ", groupOffset=" + this.f31384c + ')';
    }
}