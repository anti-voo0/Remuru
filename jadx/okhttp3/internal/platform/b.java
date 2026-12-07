package okhttp3.internal.platform;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.c0;
import okhttp3.internal.platform.android.k;
import okhttp3.internal.platform.android.m;
import okhttp3.internal.platform.android.n;
import qd.l;

/* JADX INFO: compiled from: AndroidPlatform.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\u00020\u0001:\u000278B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J4\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0011\u0010\u0019\u001a\r\u0012\t\u0012\u00070\u0017¢\u0006\u0002\b\u00180\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001e\u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020\u000fH\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020-2\u0006\u0010)\u001a\u00020\u000fH\u0016¢\u0006\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00104¨\u00069"}, d2 = {"Lokhttp3/internal/platform/b;", "Lokhttp3/internal/platform/j;", "<init>", "()V", "Ljava/net/Socket;", "socket", "Ljava/net/InetSocketAddress;", "address", "", "connectTimeout", "", "g", "(Ljava/net/Socket;Ljava/net/InetSocketAddress;I)V", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactory", "Ljavax/net/ssl/X509TrustManager;", "s", "(Ljavax/net/ssl/SSLSocketFactory;)Ljavax/net/ssl/X509TrustManager;", "Ljavax/net/ssl/SSLSocket;", "sslSocket", "", "hostname", "", "Lokhttp3/c0;", "Lkotlin/jvm/JvmSuppressWildcards;", "protocols", "f", "(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V", "j", "(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;", "closer", "", "k", "(Ljava/lang/String;)Ljava/lang/Object;", "message", "stackTrace", "o", "(Ljava/lang/String;Ljava/lang/Object;)V", "", "l", "(Ljava/lang/String;)Z", "trustManager", "Ljc/c;", "d", "(Ljavax/net/ssl/X509TrustManager;)Ljc/c;", "Ljc/e;", "e", "(Ljavax/net/ssl/X509TrustManager;)Ljc/e;", "Lokhttp3/internal/platform/android/m;", "Ljava/util/List;", "socketAdapters", "Lokhttp3/internal/platform/android/j;", "Lokhttp3/internal/platform/android/j;", "closeGuard", "h", "a", "b", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@gc.c
@SourceDebugExtension({"SMAP\nAndroidPlatform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPlatform.kt\nokhttp3/internal/platform/AndroidPlatform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n766#2:164\n857#2,2:165\n1#3:167\n*S KotlinDebug\n*F\n+ 1 AndroidPlatform.kt\nokhttp3/internal/platform/AndroidPlatform\n*L\n52#1:164\n52#1:165,2\n*E\n"})
public final class b extends j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    public static final a f115405h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final boolean f115406i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final List<m> f115407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final okhttp3.internal.platform.android.j f115408g;

    /* JADX INFO: compiled from: AndroidPlatform.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lokhttp3/internal/platform/b$a;", "", "<init>", "()V", "Lokhttp3/internal/platform/j;", "a", "()Lokhttp3/internal/platform/j;", "", "isSupported", "Z", "b", "()Z", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.m
        public final j a() {
            if (b.f115406i) {
                return new b();
            }
            return null;
        }

        public final boolean b() {
            return b.f115406i;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.platform.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidPlatform.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001e¨\u0006\u001f"}, d2 = {"Lokhttp3/internal/platform/b$b;", "Ljc/e;", "Ljavax/net/ssl/X509TrustManager;", "trustManager", "Ljava/lang/reflect/Method;", "findByIssuerAndSignatureMethod", "<init>", "(Ljavax/net/ssl/X509TrustManager;Ljava/lang/reflect/Method;)V", "b", "()Ljavax/net/ssl/X509TrustManager;", "c", "()Ljava/lang/reflect/Method;", "Ljava/security/cert/X509Certificate;", "cert", "a", "(Ljava/security/cert/X509Certificate;)Ljava/security/cert/X509Certificate;", "d", "(Ljavax/net/ssl/X509TrustManager;Ljava/lang/reflect/Method;)Lokhttp3/internal/platform/b$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljavax/net/ssl/X509TrustManager;", "Ljava/lang/reflect/Method;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C1269b implements jc.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final X509TrustManager f115409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final Method f115410b;

        public C1269b(@l X509TrustManager trustManager, @l Method findByIssuerAndSignatureMethod) {
            Intrinsics.p(trustManager, "trustManager");
            Intrinsics.p(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
            this.f115409a = trustManager;
            this.f115410b = findByIssuerAndSignatureMethod;
        }

        private final X509TrustManager b() {
            return this.f115409a;
        }

        private final Method c() {
            return this.f115410b;
        }

        public static /* synthetic */ C1269b e(C1269b c1269b, X509TrustManager x509TrustManager, Method method, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                x509TrustManager = c1269b.f115409a;
            }
            if ((i10 & 2) != 0) {
                method = c1269b.f115410b;
            }
            return c1269b.d(x509TrustManager, method);
        }

        @Override // jc.e
        @qd.m
        public X509Certificate a(@l X509Certificate cert) {
            Intrinsics.p(cert, "cert");
            try {
                Object objInvoke = this.f115410b.invoke(this.f115409a, cert);
                Intrinsics.n(objInvoke, "null cannot be cast to non-null type java.security.cert.TrustAnchor");
                return ((TrustAnchor) objInvoke).getTrustedCert();
            } catch (IllegalAccessException e10) {
                throw new AssertionError("unable to get issues and signature", e10);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        @l
        public final C1269b d(@l X509TrustManager trustManager, @l Method findByIssuerAndSignatureMethod) {
            Intrinsics.p(trustManager, "trustManager");
            Intrinsics.p(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
            return new C1269b(trustManager, findByIssuerAndSignatureMethod);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1269b)) {
                return false;
            }
            C1269b c1269b = (C1269b) obj;
            return Intrinsics.g(this.f115409a, c1269b.f115409a) && Intrinsics.g(this.f115410b, c1269b.f115410b);
        }

        public int hashCode() {
            return this.f115410b.hashCode() + (this.f115409a.hashCode() * 31);
        }

        @l
        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f115409a + ", findByIssuerAndSignatureMethod=" + this.f115410b + ')';
        }
    }

    static {
        boolean z10 = false;
        if (j.f115432a.h() && Build.VERSION.SDK_INT < 30) {
            z10 = true;
        }
        f115406i = z10;
    }

    public b() {
        m mVarB = n.a.b(n.f115402j, null, 1, null);
        okhttp3.internal.platform.android.h.f115384f.getClass();
        okhttp3.internal.platform.android.l lVar = new okhttp3.internal.platform.android.l(okhttp3.internal.platform.android.h.f115385g);
        k.f115398a.getClass();
        okhttp3.internal.platform.android.l lVar2 = new okhttp3.internal.platform.android.l(k.f115399b);
        okhttp3.internal.platform.android.i.f115392a.getClass();
        List listS = CollectionsKt.S(mVarB, lVar, lVar2, new okhttp3.internal.platform.android.l(okhttp3.internal.platform.android.i.f115393b));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (((m) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.f115407f = arrayList;
        this.f115408g = okhttp3.internal.platform.android.j.f115394d.a();
    }

    @Override // okhttp3.internal.platform.j
    @l
    public jc.c d(@l X509TrustManager trustManager) {
        Intrinsics.p(trustManager, "trustManager");
        okhttp3.internal.platform.android.d dVarA = okhttp3.internal.platform.android.d.f115376d.a(trustManager);
        return dVarA != null ? dVarA : super.d(trustManager);
    }

    @Override // okhttp3.internal.platform.j
    @l
    public jc.e e(@l X509TrustManager trustManager) {
        Intrinsics.p(trustManager, "trustManager");
        try {
            Method declaredMethod = trustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new C1269b(trustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.e(trustManager);
        }
    }

    @Override // okhttp3.internal.platform.j
    public void f(@l SSLSocket sslSocket, @qd.m String str, @l List<c0> protocols) {
        Object next;
        Intrinsics.p(sslSocket, "sslSocket");
        Intrinsics.p(protocols, "protocols");
        Iterator<T> it = this.f115407f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((m) next).a(sslSocket)) {
                    break;
                }
            }
        }
        m mVar = (m) next;
        if (mVar != null) {
            mVar.c(sslSocket, str, protocols);
        }
    }

    @Override // okhttp3.internal.platform.j
    public void g(@l Socket socket, @l InetSocketAddress address, int i10) throws IOException {
        Intrinsics.p(socket, "socket");
        Intrinsics.p(address, "address");
        try {
            socket.connect(address, i10);
        } catch (ClassCastException e10) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e10;
            }
            throw new IOException("Exception in connect", e10);
        }
    }

    @Override // okhttp3.internal.platform.j
    @qd.m
    public String j(@l SSLSocket sslSocket) {
        Object next;
        Intrinsics.p(sslSocket, "sslSocket");
        Iterator<T> it = this.f115407f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((m) next).a(sslSocket)) {
                break;
            }
        }
        m mVar = (m) next;
        if (mVar != null) {
            return mVar.b(sslSocket);
        }
        return null;
    }

    @Override // okhttp3.internal.platform.j
    @qd.m
    public Object k(@l String closer) {
        Intrinsics.p(closer, "closer");
        return this.f115408g.a(closer);
    }

    @Override // okhttp3.internal.platform.j
    public boolean l(@l String hostname) {
        Intrinsics.p(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }

    @Override // okhttp3.internal.platform.j
    public void o(@l String message, @qd.m Object obj) {
        Intrinsics.p(message, "message");
        if (this.f115408g.b(obj)) {
            return;
        }
        j.n(this, message, 5, null, 4, null);
    }

    @Override // okhttp3.internal.platform.j
    @qd.m
    public X509TrustManager s(@l SSLSocketFactory sslSocketFactory) {
        Object next;
        Intrinsics.p(sslSocketFactory, "sslSocketFactory");
        Iterator<T> it = this.f115407f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((m) next).e(sslSocketFactory)) {
                break;
            }
        }
        m mVar = (m) next;
        if (mVar != null) {
            return mVar.d(sslSocketFactory);
        }
        return null;
    }
}