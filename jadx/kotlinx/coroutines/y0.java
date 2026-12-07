package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.PublishedApi;

/* JADX INFO: compiled from: DefaultExecutor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005\" \u0010\n\u001a\u00020\u00008\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u0012\u0004\b\u0007\u0010\t\u001a\u0004\b\u0004\u0010\u0002¨\u0006\u000b"}, d2 = {"Lkotlinx/coroutines/b1;", "c", "()Lkotlinx/coroutines/b1;", "", "a", "Z", "defaultMainDelayOptIn", "b", "Lkotlinx/coroutines/b1;", "()V", "DefaultDelay", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f110852a = kotlinx.coroutines.internal.a1.f("kotlinx.coroutines.main.delay", false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final b1 f110853b = c();

    @qd.l
    public static final b1 a() {
        return f110853b;
    }

    @PublishedApi
    public static /* synthetic */ void b() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final b1 c() {
        if (!f110852a) {
            return x0.f110841i;
        }
        w2 w2VarE = j1.e();
        return (kotlinx.coroutines.internal.j0.d(w2VarE) || !(w2VarE instanceof b1)) ? x0.f110841i : (b1) w2VarE;
    }
}