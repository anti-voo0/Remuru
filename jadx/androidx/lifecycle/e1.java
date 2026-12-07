package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PausingDispatcher.jvm.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/lifecycle/e1;", "Lkotlinx/coroutines/m0;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "", "H0", "(Lkotlin/coroutines/CoroutineContext;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "Landroidx/lifecycle/s;", "c", "Landroidx/lifecycle/s;", "dispatchQueue", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class e1 extends kotlinx.coroutines.m0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public final s f46732c = new s();

    @Override // kotlinx.coroutines.m0
    public boolean H0(@qd.l CoroutineContext context) {
        Intrinsics.p(context, "context");
        if (kotlinx.coroutines.j1.e().U0().H0(context)) {
            return true;
        }
        return !this.f46732c.b();
    }

    @Override // kotlinx.coroutines.m0
    public void q0(@qd.l CoroutineContext context, @qd.l Runnable block) {
        Intrinsics.p(context, "context");
        Intrinsics.p(block, "block");
        this.f46732c.c(context, block);
    }
}