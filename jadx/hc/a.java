package hc;

import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.b;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.h;
import okhttp3.h0;
import okhttp3.o;
import okhttp3.q;
import okhttp3.v;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: JavaNetAuthenticator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lhc/a;", "Lokhttp3/b;", "Lokhttp3/q;", "defaultDns", "<init>", "(Lokhttp3/q;)V", "Ljava/net/Proxy;", "Lokhttp3/v;", "url", "dns", "Ljava/net/InetAddress;", "b", "(Ljava/net/Proxy;Lokhttp3/v;Lokhttp3/q;)Ljava/net/InetAddress;", "Lokhttp3/h0;", "route", "Lokhttp3/f0;", "response", "Lokhttp3/d0;", "a", "(Lokhttp3/h0;Lokhttp3/f0;)Lokhttp3/d0;", "d", "Lokhttp3/q;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final q f98392d;

    /* JADX INFO: renamed from: hc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JavaNetAuthenticator.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class C1060a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f98393a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f98393a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final InetAddress b(Proxy proxy, v vVar, q qVar) throws IOException {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : C1060a.f98393a[type.ordinal()]) == 1) {
            return (InetAddress) CollectionsKt.G2(qVar.lookup(vVar.F()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        Intrinsics.n(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        Intrinsics.o(address, "address() as InetSocketAddress).address");
        return address;
    }

    @Override // okhttp3.b
    @m
    public d0 a(@m h0 h0Var, @l f0 response) throws IOException {
        Proxy proxy;
        q qVarN;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        okhttp3.a aVarD;
        Intrinsics.p(response, "response");
        List<h> listX = response.x();
        d0 d0VarA0 = response.a0();
        v vVarQ = d0VarA0.q();
        boolean z10 = response.y() == 407;
        if (h0Var == null || (proxy = h0Var.e()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (h hVar : listX) {
            if (StringsKt.c2("Basic", hVar.h(), true)) {
                if (h0Var == null || (aVarD = h0Var.d()) == null || (qVarN = aVarD.n()) == null) {
                    qVarN = this.f98392d;
                }
                if (z10) {
                    SocketAddress socketAddressAddress = proxy.address();
                    Intrinsics.n(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(inetSocketAddress.getHostName(), b(proxy, vVarQ, qVarN), inetSocketAddress.getPort(), vVarQ.X(), hVar.g(), hVar.h(), vVarQ.a0(), Authenticator.RequestorType.PROXY);
                } else {
                    String strF = vVarQ.F();
                    Intrinsics.o(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strF, b(proxy, vVarQ, qVarN), vVarQ.N(), vVarQ.X(), hVar.g(), hVar.h(), vVarQ.a0(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z10 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    Intrinsics.o(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    Intrinsics.o(password, "auth.password");
                    String strB = o.b(userName, new String(password), hVar.f());
                    d0.a aVar = new d0.a(d0VarA0);
                    aVar.n(str, strB);
                    return aVar.b();
                }
            }
        }
        return null;
    }

    public a(@l q defaultDns) {
        Intrinsics.p(defaultDns, "defaultDns");
        this.f98392d = defaultDns;
    }

    public /* synthetic */ a(q qVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? q.f115608b : qVar);
    }
}