package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: Applier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\bÁ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J!\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0015\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/i9;", "Landroidx/compose/runtime/h;", "", "<init>", "()V", "", "p", "o", "", "index", "count", "b", "(II)V", "from", "to", "i", "(III)V", "clear", "instance", "m", "(ILjava/lang/Object;)V", "l", "node", "n", "(Ljava/lang/Object;)V", "a", "()Ljava/lang/Object;", "current", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class i9 implements h<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final i9 f30490a = new i9();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30491b = 0;

    private i9() {
    }

    private final void p() {
        j0.d("ChangeList cannot call the Applier when executing pending changes outside of the applier phase.");
    }

    @Override // androidx.compose.runtime.h
    @qd.l
    public Object a() {
        p();
        return Unit.f107790a;
    }

    @Override // androidx.compose.runtime.h
    public void b(int i10, int i11) {
        p();
    }

    @Override // androidx.compose.runtime.h
    public void clear() {
        p();
    }

    @Override // androidx.compose.runtime.h
    public void i(int i10, int i11, int i12) {
        p();
    }

    @Override // androidx.compose.runtime.h
    public void l(int i10, @qd.m Object obj) {
        p();
    }

    @Override // androidx.compose.runtime.h
    public void m(int i10, @qd.m Object obj) {
        p();
    }

    @Override // androidx.compose.runtime.h
    public void n(@qd.m Object obj) {
        p();
    }

    @Override // androidx.compose.runtime.h
    public void o() {
        p();
    }
}