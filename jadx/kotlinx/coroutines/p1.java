package kotlinx.coroutines;

import androidx.compose.foundation.layout.bc;
import kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\r¨\u0006\u000f"}, d2 = {"Lkotlinx/coroutines/p1;", "Lkotlinx/coroutines/f2;", "", "isActive", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "a", "Z", "()Z", "Lkotlinx/coroutines/x2;", "()Lkotlinx/coroutines/x2;", "list", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class p1 implements f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f110549a;

    public p1(boolean z10) {
        this.f110549a = z10;
    }

    @Override // kotlinx.coroutines.f2
    @qd.m
    public x2 a() {
        return null;
    }

    @Override // kotlinx.coroutines.f2
    public boolean isActive() {
        return this.f110549a;
    }

    @qd.l
    public String toString() {
        return bc.a(new StringBuilder("Empty{"), this.f110549a ? "Active" : "New", '}');
    }
}