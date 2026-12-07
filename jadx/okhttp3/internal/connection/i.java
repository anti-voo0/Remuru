package okhttp3.internal.connection;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.h0;
import okhttp3.r;
import okhttp3.v;
import qd.l;

/* JADX INFO: compiled from: RouteSelector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 /2\u00020\u0001:\u0002\u001a\u0014B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\u001bH\u0086\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010&R\u001c\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010#R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020,0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010#¨\u00060"}, d2 = {"Lokhttp3/internal/connection/i;", "", "Lokhttp3/a;", "address", "Lokhttp3/internal/connection/h;", "routeDatabase", "Lokhttp3/e;", "call", "Lokhttp3/r;", "eventListener", "<init>", "(Lokhttp3/a;Lokhttp3/internal/connection/h;Lokhttp3/e;Lokhttp3/r;)V", "Lokhttp3/v;", "url", "Ljava/net/Proxy;", "proxy", "", "f", "(Lokhttp3/v;Ljava/net/Proxy;)V", "", "b", "()Z", "d", "()Ljava/net/Proxy;", "e", "(Ljava/net/Proxy;)V", "a", "Lokhttp3/internal/connection/i$b;", "c", "()Lokhttp3/internal/connection/i$b;", "Lokhttp3/a;", "Lokhttp3/internal/connection/h;", "Lokhttp3/e;", "Lokhttp3/r;", "", "Ljava/util/List;", "proxies", "", "I", "nextProxyIndex", "Ljava/net/InetSocketAddress;", "g", "inetSocketAddresses", "", "Lokhttp3/h0;", "h", "postponedRoutes", "i", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    public static final a f115057i = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final okhttp3.a f115058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final h f115059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final okhttp3.e f115060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final r f115061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private List<? extends Proxy> f115062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f115063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private List<? extends InetSocketAddress> f115064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private final List<h0> f115065h;

    /* JADX INFO: compiled from: RouteSelector.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lokhttp3/internal/connection/i$a;", "", "<init>", "()V", "Ljava/net/InetSocketAddress;", "", "a", "(Ljava/net/InetSocketAddress;)Ljava/lang/String;", "socketHost", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @l
        public final String a(@l InetSocketAddress inetSocketAddress) {
            Intrinsics.p(inetSocketAddress, "<this>");
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                String hostName = inetSocketAddress.getHostName();
                Intrinsics.o(hostName, "hostName");
                return hostName;
            }
            String hostAddress = address.getHostAddress();
            Intrinsics.o(hostAddress, "address.hostAddress");
            return hostAddress;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: RouteSelector.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0010¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/connection/i$b;", "", "", "Lokhttp3/h0;", "routes", "<init>", "(Ljava/util/List;)V", "", "b", "()Z", "c", "()Lokhttp3/h0;", "a", "Ljava/util/List;", "()Ljava/util/List;", "", "I", "nextRouteIndex", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final List<h0> f115066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f115067b;

        public b(@l List<h0> routes) {
            Intrinsics.p(routes, "routes");
            this.f115066a = routes;
        }

        @l
        public final List<h0> a() {
            return this.f115066a;
        }

        public final boolean b() {
            return this.f115067b < this.f115066a.size();
        }

        @l
        public final h0 c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List<h0> list = this.f115066a;
            int i10 = this.f115067b;
            this.f115067b = i10 + 1;
            return list.get(i10);
        }
    }

    public i(@l okhttp3.a address, @l h routeDatabase, @l okhttp3.e call, @l r eventListener) {
        Intrinsics.p(address, "address");
        Intrinsics.p(routeDatabase, "routeDatabase");
        Intrinsics.p(call, "call");
        Intrinsics.p(eventListener, "eventListener");
        this.f115058a = address;
        this.f115059b = routeDatabase;
        this.f115060c = call;
        this.f115061d = eventListener;
        EmptyList emptyList = EmptyList.f107855a;
        this.f115062e = emptyList;
        this.f115064g = emptyList;
        this.f115065h = new ArrayList();
        f(address.w(), address.r());
    }

    private final boolean b() {
        return this.f115063f < this.f115062e.size();
    }

    private final Proxy d() throws IOException {
        if (!b()) {
            throw new SocketException("No route to " + this.f115058a.w().F() + "; exhausted proxy configurations: " + this.f115062e);
        }
        List<? extends Proxy> list = this.f115062e;
        int i10 = this.f115063f;
        this.f115063f = i10 + 1;
        Proxy proxy = list.get(i10);
        e(proxy);
        return proxy;
    }

    private final void e(Proxy proxy) throws IOException {
        String strF;
        int iN;
        List<InetAddress> listLookup;
        ArrayList arrayList = new ArrayList();
        this.f115064g = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strF = this.f115058a.w().F();
            iN = this.f115058a.w().N();
        } else {
            SocketAddress proxyAddress = proxy.address();
            if (!(proxyAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + proxyAddress.getClass()).toString());
            }
            a aVar = f115057i;
            Intrinsics.o(proxyAddress, "proxyAddress");
            InetSocketAddress inetSocketAddress = (InetSocketAddress) proxyAddress;
            strF = aVar.a(inetSocketAddress);
            iN = inetSocketAddress.getPort();
        }
        if (1 > iN || iN >= 65536) {
            throw new SocketException("No route to " + strF + ':' + iN + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(strF, iN));
            return;
        }
        if (gc.f.k(strF)) {
            listLookup = CollectionsKt.l(InetAddress.getByName(strF));
        } else {
            this.f115061d.n(this.f115060c, strF);
            listLookup = this.f115058a.n().lookup(strF);
            if (listLookup.isEmpty()) {
                throw new UnknownHostException(this.f115058a.n() + " returned no addresses for " + strF);
            }
            this.f115061d.m(this.f115060c, strF, listLookup);
        }
        Iterator<InetAddress> it = listLookup.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress(it.next(), iN));
        }
    }

    private final void f(v vVar, Proxy proxy) {
        this.f115061d.p(this.f115060c, vVar);
        List<Proxy> listG = g(proxy, vVar, this);
        this.f115062e = listG;
        this.f115063f = 0;
        this.f115061d.o(this.f115060c, vVar, listG);
    }

    private static final List<Proxy> g(Proxy proxy, v vVar, i iVar) {
        if (proxy != null) {
            return CollectionsKt.l(proxy);
        }
        URI uriZ = vVar.Z();
        if (uriZ.getHost() == null) {
            return gc.f.C(Proxy.NO_PROXY);
        }
        List<Proxy> proxiesOrNull = iVar.f115058a.t().select(uriZ);
        List<Proxy> list = proxiesOrNull;
        if (list == null || list.isEmpty()) {
            return gc.f.C(Proxy.NO_PROXY);
        }
        Intrinsics.o(proxiesOrNull, "proxiesOrNull");
        return gc.f.h0(proxiesOrNull);
    }

    public final boolean a() {
        return b() || !this.f115065h.isEmpty();
    }

    @l
    public final b c() throws IOException {
        if (!a()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (b()) {
            Proxy proxyD = d();
            Iterator<? extends InetSocketAddress> it = this.f115064g.iterator();
            while (it.hasNext()) {
                h0 h0Var = new h0(this.f115058a, proxyD, it.next());
                if (this.f115059b.c(h0Var)) {
                    this.f115065h.add(h0Var);
                } else {
                    arrayList.add(h0Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            CollectionsKt.s0(arrayList, this.f115065h);
            this.f115065h.clear();
        }
        return new b(arrayList);
    }
}