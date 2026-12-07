package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\n\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, d2 = {"Lkotlinx/coroutines/n2;", "Lkotlinx/coroutines/s2;", "Lkotlinx/coroutines/a0;", "Lkotlinx/coroutines/m2;", "parent", "<init>", "(Lkotlinx/coroutines/m2;)V", "", "a2", "()Z", "b", "", "exception", "g", "(Ljava/lang/Throwable;)Z", "c", "Z", "Z0", "handlesException", "c1", "onCancelComplete", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
public class n2 extends s2 implements a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f110538c;

    public n2(@qd.m m2 m2Var) {
        super(true);
        n1(m2Var);
        this.f110538c = a2();
    }

    private final boolean a2() {
        u uVarF1 = f1();
        v vVar = uVarF1 instanceof v ? (v) uVarF1 : null;
        if (vVar == null) {
            return false;
        }
        s2 s2VarB = vVar.B();
        while (!s2VarB.Z0()) {
            u uVarF12 = s2VarB.f1();
            v vVar2 = uVarF12 instanceof v ? (v) uVarF12 : null;
            if (vVar2 == null) {
                return false;
            }
            s2VarB = vVar2.B();
        }
        return true;
    }

    @Override // kotlinx.coroutines.s2
    public boolean Z0() {
        return this.f110538c;
    }

    @Override // kotlinx.coroutines.a0
    public boolean b() {
        return w1(Unit.f107790a);
    }

    @Override // kotlinx.coroutines.s2
    public boolean c1() {
        return true;
    }

    @Override // kotlinx.coroutines.a0
    public boolean g(@qd.l Throwable th) {
        return w1(new c0(th, false, 2, null));
    }
}