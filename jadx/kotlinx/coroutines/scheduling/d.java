package kotlinx.coroutines.scheduling;

import kotlin.Metadata;
import kotlinx.coroutines.internal.y;
import kotlinx.coroutines.m0;

/* JADX INFO: compiled from: Dispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/scheduling/d;", "Lkotlinx/coroutines/scheduling/g;", "<init>", "()V", "", "parallelism", "", "name", "Lkotlinx/coroutines/m0;", "M0", "(ILjava/lang/String;)Lkotlinx/coroutines/m0;", "", "r1", "close", "toString", "()Ljava/lang/String;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d extends g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final d f110638i = new d();

    private d() {
        super(k.f110650c, k.f110651d, k.f110652e, k.f110648a);
    }

    @Override // kotlinx.coroutines.m0
    @qd.l
    public m0 M0(int i10, @qd.m String str) {
        y.a(i10);
        return i10 >= k.f110650c ? y.b(this, str) : super.M0(i10, str);
    }

    @Override // kotlinx.coroutines.scheduling.g, kotlinx.coroutines.x1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    public final void r1() {
        super.close();
    }

    @Override // kotlinx.coroutines.m0
    @qd.l
    public String toString() {
        return "Dispatchers.Default";
    }
}