package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes7.dex */
@h2
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lkotlinx/coroutines/z2;", "Lkotlinx/coroutines/m1;", "Lkotlinx/coroutines/u;", "<init>", "()V", "", "dispose", "", "cause", "", "b", "(Ljava/lang/Throwable;)Z", "", "toString", "()Ljava/lang/String;", "Lkotlinx/coroutines/m2;", "getParent", "()Lkotlinx/coroutines/m2;", "parent", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z2 implements m1, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final z2 f110858a = new z2();

    private z2() {
    }

    @Override // kotlinx.coroutines.u
    public boolean b(@qd.l Throwable th) {
        return false;
    }

    @Override // kotlinx.coroutines.m1
    public void dispose() {
    }

    @Override // kotlinx.coroutines.u
    @qd.m
    public m2 getParent() {
        return null;
    }

    @qd.l
    public String toString() {
        return "NonDisposableHandle";
    }
}