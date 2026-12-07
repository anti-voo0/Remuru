package coil3.network.okhttp;

import coil3.PlatformContext;
import coil3.network.ConnectivityChecker;
import coil3.network.i;
import coil3.network.m;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import okhttp3.b0;
import okhttp3.e;
import qd.l;

/* JADX INFO: compiled from: OkHttpNetworkFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\b\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u0007¢\u0006\u0004\b\f\u0010\r\u001aE\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcoil3/network/m$a;", "p", "()Lcoil3/network/m$a;", "Lokhttp3/e$a;", "callFactory", "t", "(Lokhttp3/e$a;)Lcoil3/network/m$a;", "Lkotlin/Function0;", "q", "(Lkotlin/jvm/functions/Function0;)Lcoil3/network/m$a;", "Lcoil3/network/c;", "cacheStrategy", "r", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lcoil3/network/m$a;", "Lkotlin/Function1;", "Lcoil3/PlatformContext;", "Lcoil3/network/ConnectivityChecker;", "connectivityChecker", "s", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Lcoil3/network/m$a;", "Lcoil3/network/i;", "o", "(Lokhttp3/e$a;)Lcoil3/network/i;", "coil-network-okhttp"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "OkHttpNetworkFetcher")
public final class h {

    /* JADX INFO: compiled from: OkHttpNetworkFetcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function0<b0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f69369a = new a();

        a() {
            super(0, b0.class, "<init>", "<init>()V", 0);
        }

        public final b0 i() {
            return new b0();
        }

        @Override // kotlin.jvm.functions.Function0
        public b0 invoke() {
            return new b0();
        }
    }

    /* JADX INFO: compiled from: OkHttpNetworkFetcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b extends FunctionReferenceImpl implements Function0<b0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f69370a = new b();

        b() {
            super(0, b0.class, "<init>", "<init>()V", 0);
        }

        public final b0 i() {
            return new b0();
        }

        @Override // kotlin.jvm.functions.Function0
        public b0 invoke() {
            return new b0();
        }
    }

    /* JADX INFO: compiled from: OkHttpNetworkFetcher.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class c extends FunctionReferenceImpl implements Function1<PlatformContext, ConnectivityChecker> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f69371a = new c();

        c() {
            super(1, coil3.network.g.class, "ConnectivityChecker", "ConnectivityChecker(Lcoil3/PlatformContext;)Lcoil3/network/ConnectivityChecker;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final ConnectivityChecker invoke(PlatformContext platformContext) {
            return coil3.network.g.ConnectivityChecker(platformContext);
        }
    }

    public static coil3.network.c a() {
        return coil3.network.c.f69291b;
    }

    public static i f(e.a aVar) {
        return coil3.network.okhttp.internal.a.b(aVar);
    }

    public static coil3.network.c g() {
        return coil3.network.c.f69291b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i h() {
        return coil3.network.okhttp.internal.a.b(new b0());
    }

    private static final i i(e.a aVar) {
        return coil3.network.okhttp.internal.a.b(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i j(Function0 function0) {
        return coil3.network.okhttp.internal.a.b((e.a) function0.invoke());
    }

    private static final coil3.network.c k() {
        return coil3.network.c.f69291b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i l(Function0 function0) {
        return coil3.network.okhttp.internal.a.b((e.a) function0.invoke());
    }

    private static final coil3.network.c m() {
        return coil3.network.c.f69291b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i n(Function0 function0) {
        return coil3.network.okhttp.internal.a.b((e.a) function0.invoke());
    }

    @l
    public static final i o(@l e.a aVar) {
        return coil3.network.okhttp.internal.a.b(aVar);
    }

    @l
    @JvmName(name = "factory")
    public static final m.a p() {
        return new m.a(new coil3.network.okhttp.c(), null, null, 6, null);
    }

    @l
    @JvmName(name = "factory")
    public static final m.a q(@l final Function0<? extends e.a> function0) {
        return new m.a(new Function0() { // from class: coil3.network.okhttp.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return h.j(function0);
            }
        }, null, null, 6, null);
    }

    @l
    @JvmName(name = "factory")
    public static final m.a r(@l final Function0<? extends e.a> function0, @l Function0<? extends coil3.network.c> function02) {
        return new m.a(new Function0() { // from class: coil3.network.okhttp.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return h.l(function0);
            }
        }, function02, null, 4, null);
    }

    @l
    @JvmName(name = "factory")
    public static final m.a s(@l final Function0<? extends e.a> function0, @l Function0<? extends coil3.network.c> function02, @l Function1<? super PlatformContext, ? extends ConnectivityChecker> function1) {
        return new m.a(new Function0() { // from class: coil3.network.okhttp.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return h.n(function0);
            }
        }, function02, function1);
    }

    @l
    @JvmName(name = "factory")
    public static final m.a t(@l final e.a aVar) {
        return new m.a(new Function0() { // from class: coil3.network.okhttp.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return coil3.network.okhttp.internal.a.b(aVar);
            }
        }, null, null, 6, null);
    }

    public static /* synthetic */ m.a u(Function0 function0, Function0 function02, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = a.f69369a;
        }
        if ((i10 & 2) != 0) {
            function02 = new d();
        }
        return r(function0, function02);
    }

    public static /* synthetic */ m.a v(Function0 function0, Function0 function02, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = b.f69370a;
        }
        if ((i10 & 2) != 0) {
            function02 = new g();
        }
        if ((i10 & 4) != 0) {
            function1 = c.f69371a;
        }
        return s(function0, function02, function1);
    }
}