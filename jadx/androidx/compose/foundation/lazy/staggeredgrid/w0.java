package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.p;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LazyStaggeredGridSpan.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/w0;", "", "Landroidx/compose/foundation/lazy/layout/p;", "Landroidx/compose/foundation/lazy/staggeredgrid/l;", "intervals", "<init>", "(Landroidx/compose/foundation/lazy/layout/p;)V", "", "itemIndex", "", "b", "(I)Z", "a", "Landroidx/compose/foundation/lazy/layout/p;", "()Landroidx/compose/foundation/lazy/layout/p;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f12166b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.p<l> f12167a;

    public w0(@qd.l androidx.compose.foundation.lazy.layout.p<l> pVar) {
        this.f12167a = pVar;
    }

    @qd.l
    public final androidx.compose.foundation.lazy.layout.p<l> a() {
        return this.f12167a;
    }

    public final boolean b(int i10) {
        if (i10 < 0 || i10 >= this.f12167a.m()) {
            return false;
        }
        p.a aVar = this.f12167a.get(i10);
        Function1<Integer, f1> function1B = ((l) aVar.c()).b();
        int iB = i10 - aVar.b();
        if (function1B == null) {
            return false;
        }
        f1 f1VarInvoke = function1B.invoke(Integer.valueOf(iB));
        f1.f11968b.getClass();
        return f1VarInvoke == f1.f11970d;
    }
}