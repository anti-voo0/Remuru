package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Executors.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/g3;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "Lkotlinx/coroutines/m0;", "dispatcher", "Lkotlinx/coroutines/n;", "", "continuation", "<init>", "(Lkotlinx/coroutines/m0;Lkotlinx/coroutines/n;)V", "run", "()V", "a", "Lkotlinx/coroutines/m0;", "b", "Lkotlinx/coroutines/n;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExecutors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Executors.kt\nkotlinx/coroutines/ResumeUndispatchedRunnable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,211:1\n1#2:212\n*E\n"})
final class g3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m0 f110389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final n<Unit> f110390b;

    /* JADX WARN: Multi-variable type inference failed */
    public g3(@qd.l m0 m0Var, @qd.l n<? super Unit> nVar) {
        this.f110389a = m0Var;
        this.f110390b = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f110390b.h0(this.f110389a, Unit.f107790a);
    }
}