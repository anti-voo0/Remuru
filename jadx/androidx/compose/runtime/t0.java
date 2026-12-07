package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompositionLocal.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/t0;", "", "Landroidx/compose/runtime/y5;", "compositionLocals", "<init>", "(Landroidx/compose/runtime/y5;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/compose/runtime/y5;", "()Landroidx/compose/runtime/y5;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31361b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final y5 f31362a;

    public t0(@qd.l y5 y5Var) {
        this.f31362a = y5Var;
    }

    @qd.l
    public final y5 a() {
        return this.f31362a;
    }

    public boolean equals(@qd.m Object obj) {
        return (obj instanceof t0) && Intrinsics.g(((t0) obj).f31362a, this.f31362a);
    }

    public int hashCode() {
        return this.f31362a.hashCode();
    }
}