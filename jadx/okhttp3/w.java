package okhttp3;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Interceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0002\u0005\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lokhttp3/w;", "", "Lokhttp3/w$a;", "chain", "Lokhttp3/f0;", "a", "(Lokhttp3/w$a;)Lokhttp3/f0;", "b", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f115663a = b.f115664a;

    /* JADX INFO: compiled from: Interceptor.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH&¢\u0006\u0004\b\u0017\u0010\u0011J\u001f\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u000fH&¢\u0006\u0004\b\u0019\u0010\u0011J\u001f\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, d2 = {"Lokhttp3/w$a;", "", "Lokhttp3/d0;", "z", "()Lokhttp3/d0;", "request", "Lokhttp3/f0;", "c", "(Lokhttp3/d0;)Lokhttp3/f0;", "Lokhttp3/j;", "A", "()Lokhttp3/j;", "Lokhttp3/e;", "call", "()Lokhttp3/e;", "", "g", "()I", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "b", "(ILjava/util/concurrent/TimeUnit;)Lokhttp3/w$a;", "a", "d", "f", "e", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {
        @qd.m
        j A();

        int a();

        @qd.l
        a b(int i10, @qd.l TimeUnit timeUnit);

        @qd.l
        f0 c(@qd.l d0 d0Var) throws IOException;

        @qd.l
        e call();

        @qd.l
        a d(int i10, @qd.l TimeUnit timeUnit);

        @qd.l
        a e(int i10, @qd.l TimeUnit timeUnit);

        int f();

        int g();

        @qd.l
        d0 z();
    }

    /* JADX INFO: compiled from: Interceptor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\f\u001a\u00020\u000b2#\b\u0004\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0086\nø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u000e"}, d2 = {"Lokhttp3/w$b;", "", "<init>", "()V", "Lkotlin/Function1;", "Lokhttp3/w$a;", "Lkotlin/ParameterName;", "name", "chain", "Lokhttp3/f0;", "block", "Lokhttp3/w;", "a", "(Lkotlin/jvm/functions/Function1;)Lokhttp3/w;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ b f115664a = new b();

        /* JADX INFO: compiled from: Interceptor.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lokhttp3/w$a;", "it", "Lokhttp3/f0;", "a", "(Lokhttp3/w$a;)Lokhttp3/f0;"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Interceptor.kt\nokhttp3/Interceptor$Companion$invoke$1\n*L\n1#1,105:1\n*E\n"})
        public static final class a implements w {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1<a, f0> f115665b;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super a, f0> function1) {
                this.f115665b = function1;
            }

            @Override // okhttp3.w
            @qd.l
            public final f0 a(@qd.l a it) {
                Intrinsics.p(it, "it");
                return this.f115665b.invoke(it);
            }
        }

        private b() {
        }

        @qd.l
        public final w a(@qd.l Function1<? super a, f0> block) {
            Intrinsics.p(block, "block");
            return new a(block);
        }
    }

    @qd.l
    f0 a(@qd.l a aVar) throws IOException;
}