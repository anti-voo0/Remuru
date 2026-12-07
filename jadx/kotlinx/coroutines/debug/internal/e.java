package kotlinx.coroutines.debug.internal;

import kotlin.Metadata;
import kotlinx.coroutines.internal.x0;

/* JADX INFO: compiled from: ConcurrentWeakMap.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\t\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0011\"\u0014\u0010\u0013\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0014"}, d2 = {"", "Lkotlinx/coroutines/debug/internal/p;", "d", "(Ljava/lang/Object;)Lkotlinx/coroutines/debug/internal/p;", "", "e", "()Ljava/lang/Void;", "", "a", "I", "MAGIC", "b", "MIN_CAPACITY", "Lkotlinx/coroutines/internal/x0;", "c", "Lkotlinx/coroutines/internal/x0;", "REHASH", "Lkotlinx/coroutines/debug/internal/p;", "MARKED_NULL", "MARKED_TRUE", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f109345a = -1640531527;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f109346b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final x0 f109347c = new x0("REHASH");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final p f109348d = new p(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final p f109349e = new p(Boolean.TRUE);

    public static final /* synthetic */ Void c() {
        e();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p d(Object obj) {
        return obj == null ? f109348d : obj.equals(Boolean.TRUE) ? f109349e : new p(obj);
    }

    private static final Void e() {
        throw new UnsupportedOperationException("not implemented");
    }
}