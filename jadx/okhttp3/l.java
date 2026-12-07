package okhttp3;

import androidx.camera.core.impl.r3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConnectionSpec.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u0000 /2\u00020\u0001:\u0002\u0012\u0016B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00022\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0012\u0010&\u001a\u0004\b'\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0016\u0010&\u001a\u0004\b(\u0010\u0017R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010)R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u0019\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108G¢\u0006\u0006\u001a\u0004\b+\u0010\u0013R\u0019\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00108G¢\u0006\u0006\u001a\u0004\b-\u0010\u0013¨\u00060"}, d2 = {"Lokhttp3/l;", "", "", "isTls", "supportsTlsExtensions", "", "", "cipherSuitesAsString", "tlsVersionsAsString", "<init>", "(ZZ[Ljava/lang/String;[Ljava/lang/String;)V", "Ljavax/net/ssl/SSLSocket;", "sslSocket", "isFallback", "j", "(Ljavax/net/ssl/SSLSocket;Z)Lokhttp3/l;", "", "Lokhttp3/i;", "a", "()Ljava/util/List;", "Lokhttp3/i0;", "c", "b", "()Z", "", "f", "(Ljavax/net/ssl/SSLSocket;Z)V", "socket", "h", "(Ljavax/net/ssl/SSLSocket;)Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Z", "i", "k", "[Ljava/lang/String;", "d", "g", "cipherSuites", "l", "tlsVersions", "e", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectionSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionSpec.kt\nokhttp3/ConnectionSpec\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,350:1\n11065#2:351\n11400#2,3:352\n11065#2:355\n11400#2,3:356\n*S KotlinDebug\n*F\n+ 1 ConnectionSpec.kt\nokhttp3/ConnectionSpec\n*L\n59#1:351\n59#1:352,3\n75#1:355\n75#1:356,3\n*E\n"})
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final b f115558e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final i[] f115559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final i[] f115560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final l f115561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final l f115562i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final l f115563j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final l f115564k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f115565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f115566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String[] f115567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final String[] f115568d;

    /* JADX INFO: compiled from: ConnectionSpec.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lokhttp3/l$b;", "", "<init>", "()V", "", "Lokhttp3/i;", "APPROVED_CIPHER_SUITES", "[Lokhttp3/i;", "Lokhttp3/l;", "CLEARTEXT", "Lokhttp3/l;", "COMPATIBLE_TLS", "MODERN_TLS", "RESTRICTED_CIPHER_SUITES", "RESTRICTED_TLS", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        i iVar = i.f114811o1;
        i iVar2 = i.f114814p1;
        i iVar3 = i.f114817q1;
        i iVar4 = i.f114769a1;
        i iVar5 = i.f114781e1;
        i iVar6 = i.f114772b1;
        i iVar7 = i.f114784f1;
        i iVar8 = i.f114802l1;
        i iVar9 = i.f114799k1;
        i[] iVarArr = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9};
        f115559f = iVarArr;
        i[] iVarArr2 = {iVar, iVar2, iVar3, iVar4, iVar5, iVar6, iVar7, iVar8, iVar9, i.L0, i.M0, i.f114795j0, i.f114798k0, i.H, i.L, i.f114800l};
        f115560g = iVarArr2;
        a aVar = new a(true);
        aVar.e((i[]) Arrays.copyOf(iVarArr, iVarArr.length));
        i0 i0Var = i0.TLS_1_3;
        i0 i0Var2 = i0.TLS_1_2;
        aVar.p(i0Var, i0Var2);
        aVar.n(true);
        f115561h = aVar.c();
        a aVar2 = new a(true);
        aVar2.e((i[]) Arrays.copyOf(iVarArr2, iVarArr2.length));
        aVar2.p(i0Var, i0Var2);
        aVar2.n(true);
        f115562i = aVar2.c();
        a aVar3 = new a(true);
        aVar3.e((i[]) Arrays.copyOf(iVarArr2, iVarArr2.length));
        aVar3.p(i0Var, i0Var2, i0.TLS_1_1, i0.TLS_1_0);
        aVar3.n(true);
        f115563j = aVar3.c();
        f115564k = new a(false).c();
    }

    public l(boolean z10, boolean z11, @qd.m String[] strArr, @qd.m String[] strArr2) {
        this.f115565a = z10;
        this.f115566b = z11;
        this.f115567c = strArr;
        this.f115568d = strArr2;
    }

    private final l j(SSLSocket sSLSocket, boolean z10) {
        String[] cipherSuitesIntersection;
        String[] tlsVersionsIntersection;
        if (this.f115567c != null) {
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            Intrinsics.o(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            String[] strArr = this.f115567c;
            i.f114770b.getClass();
            cipherSuitesIntersection = gc.f.L(enabledCipherSuites, strArr, i.f114773c);
        } else {
            cipherSuitesIntersection = sSLSocket.getEnabledCipherSuites();
        }
        if (this.f115568d != null) {
            String[] enabledProtocols = sSLSocket.getEnabledProtocols();
            Intrinsics.o(enabledProtocols, "sslSocket.enabledProtocols");
            tlsVersionsIntersection = gc.f.L(enabledProtocols, this.f115568d, ComparisonsKt.q());
        } else {
            tlsVersionsIntersection = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        Intrinsics.o(supportedCipherSuites, "supportedCipherSuites");
        i.f114770b.getClass();
        int iD = gc.f.D(supportedCipherSuites, "TLS_FALLBACK_SCSV", i.f114773c);
        if (z10 && iD != -1) {
            Intrinsics.o(cipherSuitesIntersection, "cipherSuitesIntersection");
            String str = supportedCipherSuites[iD];
            Intrinsics.o(str, "supportedCipherSuites[indexOfFallbackScsv]");
            cipherSuitesIntersection = gc.f.r(cipherSuitesIntersection, str);
        }
        a aVar = new a(this);
        Intrinsics.o(cipherSuitesIntersection, "cipherSuitesIntersection");
        aVar.d((String[]) Arrays.copyOf(cipherSuitesIntersection, cipherSuitesIntersection.length));
        Intrinsics.o(tlsVersionsIntersection, "tlsVersionsIntersection");
        aVar.o((String[]) Arrays.copyOf(tlsVersionsIntersection, tlsVersionsIntersection.length));
        return aVar.c();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "cipherSuites", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_cipherSuites")
    public final List<i> a() {
        return g();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "supportsTlsExtensions", imports = {}))
    @JvmName(name = "-deprecated_supportsTlsExtensions")
    public final boolean b() {
        return this.f115566b;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "tlsVersions", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_tlsVersions")
    public final List<i0> c() {
        return l();
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z10 = this.f115565a;
        l lVar = (l) obj;
        if (z10 != lVar.f115565a) {
            return false;
        }
        return !z10 || (Arrays.equals(this.f115567c, lVar.f115567c) && Arrays.equals(this.f115568d, lVar.f115568d) && this.f115566b == lVar.f115566b);
    }

    public final void f(@qd.l SSLSocket sslSocket, boolean z10) {
        Intrinsics.p(sslSocket, "sslSocket");
        l lVarJ = j(sslSocket, z10);
        if (lVarJ.l() != null) {
            sslSocket.setEnabledProtocols(lVarJ.f115568d);
        }
        if (lVarJ.g() != null) {
            sslSocket.setEnabledCipherSuites(lVarJ.f115567c);
        }
    }

    @qd.m
    @JvmName(name = "cipherSuites")
    public final List<i> g() {
        String[] strArr = this.f115567c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(i.f114770b.b(str));
        }
        return CollectionsKt.a6(arrayList);
    }

    public final boolean h(@qd.l SSLSocket socket) {
        Intrinsics.p(socket, "socket");
        if (!this.f115565a) {
            return false;
        }
        String[] strArr = this.f115568d;
        if (strArr != null && !gc.f.z(strArr, socket.getEnabledProtocols(), ComparisonsKt.q())) {
            return false;
        }
        String[] strArr2 = this.f115567c;
        if (strArr2 == null) {
            return true;
        }
        String[] enabledCipherSuites = socket.getEnabledCipherSuites();
        i.f114770b.getClass();
        return gc.f.z(strArr2, enabledCipherSuites, i.f114773c);
    }

    public int hashCode() {
        if (!this.f115565a) {
            return 17;
        }
        String[] strArr = this.f115567c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.f115568d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.f115566b ? 1 : 0);
    }

    @JvmName(name = "isTls")
    public final boolean i() {
        return this.f115565a;
    }

    @JvmName(name = "supportsTlsExtensions")
    public final boolean k() {
        return this.f115566b;
    }

    @qd.m
    @JvmName(name = "tlsVersions")
    public final List<i0> l() {
        String[] strArr = this.f115568d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(i0.Companion.a(str));
        }
        return CollectionsKt.a6(arrayList);
    }

    @qd.l
    public String toString() {
        if (!this.f115565a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb2 = new StringBuilder("ConnectionSpec(cipherSuites=");
        sb2.append(Objects.toString(g(), "[all enabled]"));
        sb2.append(", tlsVersions=");
        sb2.append(Objects.toString(l(), "[all enabled]"));
        sb2.append(", supportsTlsExtensions=");
        return r3.a(sb2, this.f115566b, ')');
    }

    /* JADX INFO: compiled from: ConnectionSpec.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\r\u0010\t\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00002\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b\"\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00002\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b\"\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\nJ!\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u000b\"\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00002\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000b\"\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0005R*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\"\u0010\u0019\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b)\u0010 \"\u0004\b*\u0010\u0005¨\u0006+"}, d2 = {"Lokhttp3/l$a;", "", "", "tls", "<init>", "(Z)V", "Lokhttp3/l;", "connectionSpec", "(Lokhttp3/l;)V", "a", "()Lokhttp3/l$a;", "", "Lokhttp3/i;", "cipherSuites", "e", "([Lokhttp3/i;)Lokhttp3/l$a;", "", "d", "([Ljava/lang/String;)Lokhttp3/l$a;", "b", "Lokhttp3/i0;", "tlsVersions", "p", "([Lokhttp3/i0;)Lokhttp3/l$a;", "o", "supportsTlsExtensions", "n", "(Z)Lokhttp3/l$a;", "c", "()Lokhttp3/l;", "Z", "h", "()Z", "l", "[Ljava/lang/String;", "f", "()[Ljava/lang/String;", "j", "([Ljava/lang/String;)V", "i", "m", "g", "k", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nConnectionSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionSpec.kt\nokhttp3/ConnectionSpec$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,350:1\n1#2:351\n11065#3:352\n11400#3,3:353\n11065#3:358\n11400#3,3:359\n37#4,2:356\n37#4,2:362\n*S KotlinDebug\n*F\n+ 1 ConnectionSpec.kt\nokhttp3/ConnectionSpec$Builder\n*L\n225#1:352\n225#1:353,3\n244#1:358\n244#1:359,3\n225#1:356,2\n244#1:362,2\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f115569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private String[] f115570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private String[] f115571c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f115572d;

        public a(boolean z10) {
            this.f115569a = z10;
        }

        @qd.l
        public final a a() {
            if (!this.f115569a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            this.f115570b = null;
            return this;
        }

        @qd.l
        public final a b() {
            if (!this.f115569a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            this.f115571c = null;
            return this;
        }

        @qd.l
        public final l c() {
            return new l(this.f115569a, this.f115572d, this.f115570b, this.f115571c);
        }

        @qd.l
        public final a d(@qd.l String... cipherSuites) {
            Intrinsics.p(cipherSuites, "cipherSuites");
            if (!this.f115569a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.f115570b = (String[]) cipherSuites.clone();
            return this;
        }

        @qd.l
        public final a e(@qd.l i... cipherSuites) {
            Intrinsics.p(cipherSuites, "cipherSuites");
            if (!this.f115569a) {
                throw new IllegalArgumentException("no cipher suites for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(cipherSuites.length);
            for (i iVar : cipherSuites) {
                arrayList.add(iVar.e());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            d((String[]) Arrays.copyOf(strArr, strArr.length));
            return this;
        }

        @qd.m
        public final String[] f() {
            return this.f115570b;
        }

        public final boolean g() {
            return this.f115572d;
        }

        public final boolean h() {
            return this.f115569a;
        }

        @qd.m
        public final String[] i() {
            return this.f115571c;
        }

        public final void j(@qd.m String[] strArr) {
            this.f115570b = strArr;
        }

        public final void k(boolean z10) {
            this.f115572d = z10;
        }

        public final void l(boolean z10) {
            this.f115569a = z10;
        }

        public final void m(@qd.m String[] strArr) {
            this.f115571c = strArr;
        }

        @Deprecated(message = "since OkHttp 3.13 all TLS-connections are expected to support TLS extensions.\nIn a future release setting this to true will be unnecessary and setting it to false\nwill have no effect.")
        @qd.l
        public final a n(boolean z10) {
            if (!this.f115569a) {
                throw new IllegalArgumentException("no TLS extensions for cleartext connections");
            }
            this.f115572d = z10;
            return this;
        }

        @qd.l
        public final a o(@qd.l String... tlsVersions) {
            Intrinsics.p(tlsVersions, "tlsVersions");
            if (!this.f115569a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.f115571c = (String[]) tlsVersions.clone();
            return this;
        }

        @qd.l
        public final a p(@qd.l i0... tlsVersions) {
            Intrinsics.p(tlsVersions, "tlsVersions");
            if (!this.f115569a) {
                throw new IllegalArgumentException("no TLS versions for cleartext connections");
            }
            ArrayList arrayList = new ArrayList(tlsVersions.length);
            for (i0 i0Var : tlsVersions) {
                arrayList.add(i0Var.d());
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            o((String[]) Arrays.copyOf(strArr, strArr.length));
            return this;
        }

        public a(@qd.l l connectionSpec) {
            Intrinsics.p(connectionSpec, "connectionSpec");
            this.f115569a = connectionSpec.i();
            this.f115570b = connectionSpec.f115567c;
            this.f115571c = connectionSpec.f115568d;
            this.f115572d = connectionSpec.k();
        }
    }
}