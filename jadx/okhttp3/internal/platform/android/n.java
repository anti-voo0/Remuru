package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StandardAndroidSocketAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B3\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00050\u0002\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0016"}, d2 = {"Lokhttp3/internal/platform/android/n;", "Lokhttp3/internal/platform/android/h;", "Ljava/lang/Class;", "Ljavax/net/ssl/SSLSocket;", "sslSocketClass", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactoryClass", "paramClass", "<init>", "(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V", "sslSocketFactory", "", "e", "(Ljavax/net/ssl/SSLSocketFactory;)Z", "Ljavax/net/ssl/X509TrustManager;", "d", "(Ljavax/net/ssl/SSLSocketFactory;)Ljavax/net/ssl/X509TrustManager;", "h", "Ljava/lang/Class;", "i", "j", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class n extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final a f115402j = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Class<? super SSLSocketFactory> f115403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final Class<?> f115404i;

    /* JADX INFO: compiled from: StandardAndroidSocketAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lokhttp3/internal/platform/android/n$a;", "", "<init>", "()V", "", "packageName", "Lokhttp3/internal/platform/android/m;", "a", "(Ljava/lang/String;)Lokhttp3/internal/platform/android/m;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static /* synthetic */ m b(a aVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return aVar.a(str);
        }

        @qd.m
        public final m a(@qd.l String packageName) {
            Intrinsics.p(packageName, "packageName");
            try {
                return new n(Class.forName(packageName.concat(".OpenSSLSocketImpl")), Class.forName(packageName.concat(".OpenSSLSocketFactoryImpl")), Class.forName(packageName.concat(".SSLParametersImpl")));
            } catch (Exception e10) {
                okhttp3.internal.platform.j.f115432a.getClass();
                okhttp3.internal.platform.j.f115433b.m("unable to load android socket classes", 5, e10);
                return null;
            }
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@qd.l Class<? super SSLSocket> sslSocketClass, @qd.l Class<? super SSLSocketFactory> sslSocketFactoryClass, @qd.l Class<?> paramClass) {
        super(sslSocketClass);
        Intrinsics.p(sslSocketClass, "sslSocketClass");
        Intrinsics.p(sslSocketFactoryClass, "sslSocketFactoryClass");
        Intrinsics.p(paramClass, "paramClass");
        this.f115403h = sslSocketFactoryClass;
        this.f115404i = paramClass;
    }

    @Override // okhttp3.internal.platform.android.h, okhttp3.internal.platform.android.m
    @qd.m
    public X509TrustManager d(@qd.l SSLSocketFactory sslSocketFactory) throws IllegalAccessException {
        Intrinsics.p(sslSocketFactory, "sslSocketFactory");
        Object objU = gc.f.U(sslSocketFactory, this.f115404i, "sslParameters");
        Intrinsics.m(objU);
        X509TrustManager x509TrustManager = (X509TrustManager) gc.f.U(objU, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager == null ? (X509TrustManager) gc.f.U(objU, X509TrustManager.class, "trustManager") : x509TrustManager;
    }

    @Override // okhttp3.internal.platform.android.h, okhttp3.internal.platform.android.m
    public boolean e(@qd.l SSLSocketFactory sslSocketFactory) {
        Intrinsics.p(sslSocketFactory, "sslSocketFactory");
        return this.f115403h.isInstance(sslSocketFactory);
    }
}