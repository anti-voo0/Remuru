package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lkotlinx/coroutines/r2;", "Lkotlinx/coroutines/internal/d0;", "Lkotlinx/coroutines/m1;", "Lkotlinx/coroutines/f2;", "<init>", "()V", "", "dispose", "", "toString", "()Ljava/lang/String;", "", "cause", "D", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/s2;", "d", "Lkotlinx/coroutines/s2;", "B", "()Lkotlinx/coroutines/s2;", "E", "(Lkotlinx/coroutines/s2;)V", "job", "", "C", "()Z", "onCancelling", "isActive", "Lkotlinx/coroutines/x2;", "a", "()Lkotlinx/coroutines/x2;", "list", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class r2 extends kotlinx.coroutines.internal.d0 implements m1, f2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s2 f110573d;

    @qd.l
    public final s2 B() {
        s2 s2Var = this.f110573d;
        if (s2Var != null) {
            return s2Var;
        }
        Intrinsics.S("job");
        throw null;
    }

    public abstract boolean C();

    public abstract void D(@qd.m Throwable th);

    public final void E(@qd.l s2 s2Var) {
        this.f110573d = s2Var;
    }

    @Override // kotlinx.coroutines.f2
    @qd.m
    public x2 a() {
        return null;
    }

    @Override // kotlinx.coroutines.m1
    public void dispose() {
        B().L1(this);
    }

    @Override // kotlinx.coroutines.f2
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.internal.d0
    @qd.l
    public String toString() {
        return getClass().getSimpleName() + '@' + w0.b(this) + "[job@" + w0.b(B()) + ']';
    }
}