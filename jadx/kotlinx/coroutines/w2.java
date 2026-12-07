package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: compiled from: MainCoroutineDispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\n\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0005¢\u0006\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lkotlinx/coroutines/w2;", "Lkotlinx/coroutines/m0;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "parallelism", "name", "M0", "(ILjava/lang/String;)Lkotlinx/coroutines/m0;", "V0", "U0", "()Lkotlinx/coroutines/w2;", "immediate", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class w2 extends m0 {
    @Override // kotlinx.coroutines.m0
    @qd.l
    public m0 M0(int i10, @qd.m String str) {
        kotlinx.coroutines.internal.y.a(i10);
        return kotlinx.coroutines.internal.y.b(this, str);
    }

    @qd.l
    public abstract w2 U0();

    @h2
    @qd.m
    protected final String V0() {
        w2 w2VarU0;
        w2 w2VarE = j1.e();
        if (this == w2VarE) {
            return "Dispatchers.Main";
        }
        try {
            w2VarU0 = w2VarE.U0();
        } catch (UnsupportedOperationException unused) {
            w2VarU0 = null;
        }
        if (this == w2VarU0) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // kotlinx.coroutines.m0
    @qd.l
    public String toString() {
        String strV0 = V0();
        if (strV0 != null) {
            return strV0;
        }
        return getClass().getSimpleName() + '@' + w0.b(this);
    }
}