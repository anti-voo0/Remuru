package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.concurrent.futures.d;
import com.google.common.util.concurrent.t1;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.z0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: CoroutineAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Lkotlinx/coroutines/z0;", "", "tag", "Lcom/google/common/util/concurrent/t1;", "b", "(Lkotlinx/coroutines/z0;Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;", "ads-adservices-java_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class b {

    /* JADX INFO: compiled from: CoroutineAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "it", "", "d", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d.a<T> f61058b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z0<T> f61059c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(d.a<T> aVar, z0<? extends T> z0Var) {
            super(1);
            this.f61058b = aVar;
            this.f61059c = z0Var;
        }

        public final void d(@m Throwable th) {
            if (th == null) {
                this.f61058b.c(this.f61059c.r());
            } else if (th instanceof CancellationException) {
                this.f61058b.d();
            } else {
                this.f61058b.f(th);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    public static /* synthetic */ Object a(z0 z0Var, Object obj, d.a aVar) {
        d(z0Var, obj, aVar);
        return obj;
    }

    @l
    public static final <T> t1<T> b(@l final z0<? extends T> z0Var, @m final Object obj) {
        Intrinsics.p(z0Var, "<this>");
        return d.a(new d.c() { // from class: androidx.privacysandbox.ads.adservices.java.internal.a
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                z0 z0Var2 = z0Var;
                Object obj2 = obj;
                b.a(z0Var2, obj2, aVar);
                return obj2;
            }
        });
    }

    public static /* synthetic */ t1 c(z0 z0Var, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return b(z0Var, obj);
    }

    private static final Object d(z0 this_asListenableFuture, Object obj, d.a completer) {
        Intrinsics.p(this_asListenableFuture, "$this_asListenableFuture");
        Intrinsics.p(completer, "completer");
        this_asListenableFuture.A(new a(completer, this_asListenableFuture));
        return obj;
    }
}