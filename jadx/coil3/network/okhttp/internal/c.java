package coil3.network.okhttp.internal;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n;
import okhttp3.f;
import okhttp3.f0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: calls.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012#\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002j\u0002`\bB\u001d\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\n\u0010\u0011\u001a\u00060\u0013j\u0002`\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcoil3/network/okhttp/internal/c;", "Lokhttp3/f;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "Lkotlinx/coroutines/CompletionHandler;", "Lokhttp3/e;", "call", "Lkotlinx/coroutines/n;", "Lokhttp3/f0;", "continuation", "<init>", "(Lokhttp3/e;Lkotlinx/coroutines/n;)V", "response", "e", "(Lokhttp3/e;Lokhttp3/f0;)V", "Ljava/io/IOException;", "Lokio/IOException;", "d", "(Lokhttp3/e;Ljava/io/IOException;)V", "h", "(Ljava/lang/Throwable;)V", "a", "Lokhttp3/e;", "b", "Lkotlinx/coroutines/n;", "coil-network-okhttp"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class c implements f, Function1<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final okhttp3.e f69377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final n<f0> f69378b;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@l okhttp3.e eVar, @l n<? super f0> nVar) {
        this.f69377a = eVar;
        this.f69378b = nVar;
    }

    @Override // okhttp3.f
    public void d(@l okhttp3.e eVar, @l IOException iOException) {
        if (eVar.g1()) {
            return;
        }
        n<f0> nVar = this.f69378b;
        Result.Companion companion = Result.f107742b;
        nVar.resumeWith(ResultKt.a(iOException));
    }

    @Override // okhttp3.f
    public void e(@l okhttp3.e eVar, @l f0 f0Var) {
        n<f0> nVar = this.f69378b;
        Result.Companion companion = Result.f107742b;
        nVar.resumeWith(f0Var);
    }

    public void h(@m Throwable th) {
        try {
            this.f69377a.cancel();
        } catch (Throwable unused) {
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        h(th);
        return Unit.f107790a;
    }
}