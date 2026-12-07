package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lkotlinx/coroutines/e2;", "Lkotlinx/coroutines/f2;", "Lkotlinx/coroutines/x2;", "list", "<init>", "(Lkotlinx/coroutines/x2;)V", "", "toString", "()Ljava/lang/String;", "a", "Lkotlinx/coroutines/x2;", "()Lkotlinx/coroutines/x2;", "", "isActive", "()Z", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e2 implements f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final x2 f109411a;

    public e2(@qd.l x2 x2Var) {
        this.f109411a = x2Var;
    }

    @Override // kotlinx.coroutines.f2
    @qd.l
    public x2 a() {
        return this.f109411a;
    }

    @Override // kotlinx.coroutines.f2
    public boolean isActive() {
        return false;
    }

    @qd.l
    public String toString() {
        return super.toString();
    }
}