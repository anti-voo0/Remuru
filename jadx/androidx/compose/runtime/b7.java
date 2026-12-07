package androidx.compose.runtime;

import androidx.compose.runtime.w6;
import kotlin.Metadata;

/* JADX INFO: compiled from: Recomposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\bf\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/b7;", "", "Landroidx/compose/runtime/tooling/v;", "observer", "Landroidx/compose/runtime/tooling/t;", "d", "(Landroidx/compose/runtime/tooling/v;)Landroidx/compose/runtime/tooling/t;", "Lkotlinx/coroutines/flow/x0;", "Landroidx/compose/runtime/a7;", "c", "()Lkotlinx/coroutines/flow/x0;", "b", "()V", "errorState", "Lkotlinx/coroutines/flow/i;", "Landroidx/compose/runtime/w6$e;", "getState", "()Lkotlinx/coroutines/flow/i;", "state", "", "e", "()Z", "hasPendingWork", "", "a", "()J", "changeCount", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ a f29564a = a.f29565a;

    /* JADX INFO: compiled from: Recomposer.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\u0006\u0010\u0003¨\u0006\t"}, d2 = {"Landroidx/compose/runtime/b7$a;", "", "<init>", "()V", "Lkotlinx/coroutines/flow/x0;", "Landroidx/compose/runtime/a7;", "b", "Lkotlinx/coroutines/flow/x0;", "DefaultErrorStateFlow", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f29565a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final kotlinx.coroutines.flow.x0<a7> f29566b = kotlinx.coroutines.flow.z0.a(null);

        private a() {
        }

        @androidx.compose.runtime.tooling.g
        private static /* synthetic */ void b() {
        }
    }

    @androidx.compose.runtime.tooling.g
    static /* synthetic */ void b() {
    }

    long a();

    @qd.l
    default kotlinx.coroutines.flow.x0<a7> c() {
        return a.f29566b;
    }

    @a2
    @qd.m
    default androidx.compose.runtime.tooling.t d(@qd.l androidx.compose.runtime.tooling.v vVar) {
        return null;
    }

    boolean e();

    @qd.l
    kotlinx.coroutines.flow.i<w6.e> getState();
}