package okhttp3;

import java.io.IOException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Handshake.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u0000 \u00142\u00020\u0001:\u0001\u000fB;\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0016\u0010\u0012J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0015J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\"\u001a\u0004\b#\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0016\u0010$\u001a\u0004\b%\u0010\u0010R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\f\n\u0004\b\u0017\u0010&\u001a\u0004\b'\u0010\u0012R!\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010\u0012R\u0018\u0010-\u001a\u00020\u001f*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0013\u0010/\u001a\u0004\u0018\u00010\u00138G¢\u0006\u0006\u001a\u0004\b.\u0010\u0015R\u0013\u00101\u001a\u0004\u0018\u00010\u00138G¢\u0006\u0006\u001a\u0004\b0\u0010\u0015¨\u00062"}, d2 = {"Lokhttp3/t;", "", "Lokhttp3/i0;", "tlsVersion", "Lokhttp3/i;", "cipherSuite", "", "Ljava/security/cert/Certificate;", "localCertificates", "Lkotlin/Function0;", "peerCertificatesFn", "<init>", "(Lokhttp3/i0;Lokhttp3/i;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "f", "()Lokhttp3/i0;", "a", "()Lokhttp3/i;", "d", "()Ljava/util/List;", "Ljava/security/Principal;", "e", "()Ljava/security/Principal;", "b", "c", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lokhttp3/i0;", "o", "Lokhttp3/i;", "g", "Ljava/util/List;", "k", "Lkotlin/Lazy;", "m", "peerCertificates", "j", "(Ljava/security/cert/Certificate;)Ljava/lang/String;", "name", "n", "peerPrincipal", "l", "localPrincipal", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHandshake.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Handshake.kt\nokhttp3/Handshake\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n1549#2:201\n1620#2,3:202\n1549#2:205\n1620#2,3:206\n*S KotlinDebug\n*F\n+ 1 Handshake.kt\nokhttp3/Handshake\n*L\n129#1:201\n129#1:202,3\n134#1:205\n134#1:206,3\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f115619e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final i0 f115620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final i f115621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<Certificate> f115622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Lazy f115623d;

    /* JADX INFO: compiled from: Handshake.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0006*\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\fJ;\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lokhttp3/t$a;", "", "<init>", "()V", "", "Ljava/security/cert/Certificate;", "", "d", "([Ljava/security/cert/Certificate;)Ljava/util/List;", "Ljavax/net/ssl/SSLSession;", "Lokhttp3/t;", "b", "(Ljavax/net/ssl/SSLSession;)Lokhttp3/t;", "sslSession", "a", "Lokhttp3/i0;", "tlsVersion", "Lokhttp3/i;", "cipherSuite", "peerCertificates", "localCertificates", "c", "(Lokhttp3/i0;Lokhttp3/i;Ljava/util/List;Ljava/util/List;)Lokhttp3/t;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHandshake.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Handshake.kt\nokhttp3/Handshake$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n1#2:201\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: okhttp3.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Handshake.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Ljava/security/cert/Certificate;", "d", "()Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
        static final class C1273a extends Lambda implements Function0<List<? extends Certificate>> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List<Certificate> f115624b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C1273a(List<? extends Certificate> list) {
                super(0);
                this.f115624b = list;
            }

            @qd.l
            public final List<Certificate> d() {
                return this.f115624b;
            }

            @Override // kotlin.jvm.functions.Function0
            public List<? extends Certificate> invoke() {
                return this.f115624b;
            }
        }

        /* JADX INFO: compiled from: Handshake.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Ljava/security/cert/Certificate;", "d", "()Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
        static final class b extends Lambda implements Function0<List<? extends Certificate>> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List<Certificate> f115625b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(List<? extends Certificate> list) {
                super(0);
                this.f115625b = list;
            }

            @qd.l
            public final List<Certificate> d() {
                return this.f115625b;
            }

            @Override // kotlin.jvm.functions.Function0
            public List<? extends Certificate> invoke() {
                return this.f115625b;
            }
        }

        private a() {
        }

        private final List<Certificate> d(Certificate[] certificateArr) {
            return certificateArr != null ? gc.f.C(Arrays.copyOf(certificateArr, certificateArr.length)) : EmptyList.f107855a;
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "sslSession.handshake()", imports = {}))
        @qd.l
        @JvmName(name = "-deprecated_get")
        public final t a(@qd.l SSLSession sslSession) throws IOException {
            Intrinsics.p(sslSession, "sslSession");
            return b(sslSession);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "get")
        public final t b(@qd.l SSLSession sSLSession) throws IOException {
            List<Certificate> listD;
            Intrinsics.p(sSLSession, "<this>");
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null");
            }
            if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") ? true : cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == ".concat(cipherSuite));
            }
            i iVarB = i.f114770b.b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            }
            if ("NONE".equals(protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            i0 i0VarA = i0.Companion.a(protocol);
            try {
                listD = d(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listD = EmptyList.f107855a;
            }
            return new t(i0VarA, iVarB, d(sSLSession.getLocalCertificates()), new b(listD));
        }

        @JvmStatic
        @qd.l
        public final t c(@qd.l i0 tlsVersion, @qd.l i cipherSuite, @qd.l List<? extends Certificate> peerCertificates, @qd.l List<? extends Certificate> localCertificates) {
            Intrinsics.p(tlsVersion, "tlsVersion");
            Intrinsics.p(cipherSuite, "cipherSuite");
            Intrinsics.p(peerCertificates, "peerCertificates");
            Intrinsics.p(localCertificates, "localCertificates");
            return new t(tlsVersion, cipherSuite, gc.f.h0(localCertificates), new C1273a(gc.f.h0(peerCertificates)));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Handshake.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Ljava/security/cert/Certificate;", "d", "()Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function0<List<? extends Certificate>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<List<Certificate>> f115626b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function0<? extends List<? extends Certificate>> function0) {
            super(0);
            this.f115626b = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<Certificate> invoke() {
            try {
                return this.f115626b.invoke();
            } catch (SSLPeerUnverifiedException unused) {
                return EmptyList.f107855a;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t(@qd.l i0 tlsVersion, @qd.l i cipherSuite, @qd.l List<? extends Certificate> localCertificates, @qd.l Function0<? extends List<? extends Certificate>> peerCertificatesFn) {
        Intrinsics.p(tlsVersion, "tlsVersion");
        Intrinsics.p(cipherSuite, "cipherSuite");
        Intrinsics.p(localCertificates, "localCertificates");
        Intrinsics.p(peerCertificatesFn, "peerCertificatesFn");
        this.f115620a = tlsVersion;
        this.f115621b = cipherSuite;
        this.f115622c = localCertificates;
        this.f115623d = LazyKt.c(new b(peerCertificatesFn));
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "get")
    public static final t h(@qd.l SSLSession sSLSession) throws IOException {
        return f115619e.b(sSLSession);
    }

    @JvmStatic
    @qd.l
    public static final t i(@qd.l i0 i0Var, @qd.l i iVar, @qd.l List<? extends Certificate> list, @qd.l List<? extends Certificate> list2) {
        return f115619e.c(i0Var, iVar, list, list2);
    }

    private final String j(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        Intrinsics.o(type, "type");
        return type;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "cipherSuite", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_cipherSuite")
    public final i a() {
        return this.f115621b;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "localCertificates", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_localCertificates")
    public final List<Certificate> b() {
        return this.f115622c;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "localPrincipal", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_localPrincipal")
    public final Principal c() {
        return l();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "peerCertificates", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_peerCertificates")
    public final List<Certificate> d() {
        return m();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "peerPrincipal", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_peerPrincipal")
    public final Principal e() {
        return n();
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return tVar.f115620a == this.f115620a && Intrinsics.g(tVar.f115621b, this.f115621b) && Intrinsics.g(tVar.m(), m()) && Intrinsics.g(tVar.f115622c, this.f115622c);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "tlsVersion", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_tlsVersion")
    public final i0 f() {
        return this.f115620a;
    }

    @qd.l
    @JvmName(name = "cipherSuite")
    public final i g() {
        return this.f115621b;
    }

    public int hashCode() {
        return this.f115622c.hashCode() + ((m().hashCode() + ((this.f115621b.hashCode() + ((this.f115620a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    @qd.l
    @JvmName(name = "localCertificates")
    public final List<Certificate> k() {
        return this.f115622c;
    }

    @qd.m
    @JvmName(name = "localPrincipal")
    public final Principal l() {
        Object objL2 = CollectionsKt.L2(this.f115622c);
        X509Certificate x509Certificate = objL2 instanceof X509Certificate ? (X509Certificate) objL2 : null;
        if (x509Certificate != null) {
            return x509Certificate.getSubjectX500Principal();
        }
        return null;
    }

    @qd.l
    @JvmName(name = "peerCertificates")
    public final List<Certificate> m() {
        return (List) this.f115623d.getValue();
    }

    @qd.m
    @JvmName(name = "peerPrincipal")
    public final Principal n() {
        Object objL2 = CollectionsKt.L2(m());
        X509Certificate x509Certificate = objL2 instanceof X509Certificate ? (X509Certificate) objL2 : null;
        if (x509Certificate != null) {
            return x509Certificate.getSubjectX500Principal();
        }
        return null;
    }

    @qd.l
    @JvmName(name = "tlsVersion")
    public final i0 o() {
        return this.f115620a;
    }

    @qd.l
    public String toString() {
        List<Certificate> listM = m();
        ArrayList arrayList = new ArrayList(CollectionsKt.d0(listM, 10));
        Iterator<T> it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(j((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sb2 = new StringBuilder("Handshake{tlsVersion=");
        sb2.append(this.f115620a);
        sb2.append(" cipherSuite=");
        sb2.append(this.f115621b);
        sb2.append(" peerCertificates=");
        sb2.append(string);
        sb2.append(" localCertificates=");
        List<Certificate> list = this.f115622c;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(j((Certificate) it2.next()));
        }
        sb2.append(arrayList2);
        sb2.append('}');
        return sb2.toString();
    }
}