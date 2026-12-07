package okhttp3.internal.platform;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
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
import qd.l;

/* JADX INFO: compiled from: Android10Platform.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001c0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001d¨\u0006!"}, d2 = {"Lokhttp3/internal/platform/a;", "Lokhttp3/internal/platform/j;", "<init>", "()V", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactory", "Ljavax/net/ssl/X509TrustManager;", "s", "(Ljavax/net/ssl/SSLSocketFactory;)Ljavax/net/ssl/X509TrustManager;", "Ljavax/net/ssl/SSLSocket;", "sslSocket", "", "hostname", "", "Lokhttp3/c0;", "protocols", "", "f", "(Ljavax/net/ssl/SSLSocket;Ljava/lang/String;Ljava/util/List;)V", "j", "(Ljavax/net/ssl/SSLSocket;)Ljava/lang/String;", "", "l", "(Ljava/lang/String;)Z", "trustManager", "Ljc/c;", "d", "(Ljavax/net/ssl/X509TrustManager;)Ljc/c;", "Lokhttp3/internal/platform/android/m;", "Ljava/util/List;", "socketAdapters", "g", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@gc.c
@SourceDebugExtension({"SMAP\nAndroid10Platform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Android10Platform.kt\nokhttp3/internal/platform/Android10Platform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n766#2:73\n857#2,2:74\n1#3:76\n*S KotlinDebug\n*F\n+ 1 Android10Platform.kt\nokhttp3/internal/platform/Android10Platform\n*L\n43#1:73\n43#1:74,2\n*E\n"})
public final class a extends j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    public static final C1267a f115372g = new C1267a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final boolean f115373h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final List<m> f115374f;

    /* JADX INFO: renamed from: okhttp3.internal.platform.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Android10Platform.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lokhttp3/internal/platform/a$a;", "", "<init>", "()V", "Lokhttp3/internal/platform/j;", "a", "()Lokhttp3/internal/platform/j;", "", "isSupported", "Z", "b", "()Z", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C1267a {
        private C1267a() {
        }

        @qd.m
        public final j a() {
            if (a.f115373h) {
                return new a();
            }
            return null;
        }

        public final boolean b() {
            return a.f115373h;
        }

        public C1267a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        f115373h = j.f115432a.h() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        m mVarA = okhttp3.internal.platform.android.c.f115375a.a();
        okhttp3.internal.platform.android.h.f115384f.getClass();
        okhttp3.internal.platform.android.l lVar = new okhttp3.internal.platform.android.l(okhttp3.internal.platform.android.h.f115385g);
        k.f115398a.getClass();
        okhttp3.internal.platform.android.l lVar2 = new okhttp3.internal.platform.android.l(k.f115399b);
        okhttp3.internal.platform.android.i.f115392a.getClass();
        List listS = CollectionsKt.S(mVarA, lVar, lVar2, new okhttp3.internal.platform.android.l(okhttp3.internal.platform.android.i.f115393b));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listS) {
            if (((m) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.f115374f = arrayList;
    }

    @Override // okhttp3.internal.platform.j
    @l
    public jc.c d(@l X509TrustManager trustManager) {
        Intrinsics.p(trustManager, "trustManager");
        okhttp3.internal.platform.android.d dVarA = okhttp3.internal.platform.android.d.f115376d.a(trustManager);
        return dVarA != null ? dVarA : super.d(trustManager);
    }

    @Override // okhttp3.internal.platform.j
    public void f(@l SSLSocket sslSocket, @qd.m String str, @l List<? extends c0> protocols) {
        Object next;
        Intrinsics.p(sslSocket, "sslSocket");
        Intrinsics.p(protocols, "protocols");
        Iterator<T> it = this.f115374f.iterator();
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
    @qd.m
    public String j(@l SSLSocket sslSocket) {
        Object next;
        Intrinsics.p(sslSocket, "sslSocket");
        Iterator<T> it = this.f115374f.iterator();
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
    @SuppressLint({"NewApi"})
    public boolean l(@l String hostname) {
        Intrinsics.p(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }

    @Override // okhttp3.internal.platform.j
    @qd.m
    public X509TrustManager s(@l SSLSocketFactory sslSocketFactory) {
        Object next;
        Intrinsics.p(sslSocketFactory, "sslSocketFactory");
        Iterator<T> it = this.f115374f.iterator();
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