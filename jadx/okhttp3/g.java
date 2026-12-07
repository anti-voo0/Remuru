package okhttp3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import okio.o;

/* JADX INFO: compiled from: CertificatePinner.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0003\u000f\u0017\u0014B#\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u000b0\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u0016\"\u00020\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lokhttp3/g;", "", "", "Lokhttp3/g$c;", "pins", "Ljc/c;", "certificateChainCleaner", "<init>", "(Ljava/util/Set;Ljc/c;)V", "", "hostname", "", "Ljava/security/cert/Certificate;", "peerCertificates", "", "a", "(Ljava/lang/String;Ljava/util/List;)V", "Lkotlin/Function0;", "Ljava/security/cert/X509Certificate;", "cleanedPeerCertificatesFn", "c", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "", "b", "(Ljava/lang/String;[Ljava/security/cert/Certificate;)V", "d", "(Ljava/lang/String;)Ljava/util/List;", "j", "(Ljc/c;)Lokhttp3/g;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/util/Set;", "f", "()Ljava/util/Set;", "Ljc/c;", "e", "()Ljc/c;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCertificatePinner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CertificatePinner.kt\nokhttp3/CertificatePinner\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,370:1\n625#2,8:371\n*S KotlinDebug\n*F\n+ 1 CertificatePinner.kt\nokhttp3/CertificatePinner\n*L\n216#1:371,8\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final b f114743c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g f114744d = new a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Set<c> f114745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final jc.c f114746b;

    /* JADX INFO: compiled from: CertificatePinner.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lokhttp3/g$a;", "", "<init>", "()V", "", "pattern", "", "pins", "a", "(Ljava/lang/String;[Ljava/lang/String;)Lokhttp3/g$a;", "Lokhttp3/g;", "b", "()Lokhttp3/g;", "", "Lokhttp3/g$c;", "Ljava/util/List;", "c", "()Ljava/util/List;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final List<c> f114747a = new ArrayList();

        @qd.l
        public final a a(@qd.l String pattern, @qd.l String... pins) {
            Intrinsics.p(pattern, "pattern");
            Intrinsics.p(pins, "pins");
            for (String str : pins) {
                this.f114747a.add(new c(pattern, str));
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @qd.l
        public final g b() {
            return new g(CollectionsKt.f6(this.f114747a), null, 2, 0 == true ? 1 : 0);
        }

        @qd.l
        public final List<c> c() {
            return this.f114747a;
        }
    }

    /* JADX INFO: compiled from: CertificatePinner.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lokhttp3/g$b;", "", "<init>", "()V", "Ljava/security/cert/X509Certificate;", "Lokio/o;", "b", "(Ljava/security/cert/X509Certificate;)Lokio/o;", "c", "Ljava/security/cert/Certificate;", "certificate", "", "a", "(Ljava/security/cert/Certificate;)Ljava/lang/String;", "Lokhttp3/g;", "DEFAULT", "Lokhttp3/g;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCertificatePinner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CertificatePinner.kt\nokhttp3/CertificatePinner$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,370:1\n1#2:371\n*E\n"})
    public static final class b {
        private b() {
        }

        @JvmStatic
        @qd.l
        public final String a(@qd.l Certificate certificate) {
            Intrinsics.p(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
            }
            return "sha256/" + c((X509Certificate) certificate).d();
        }

        @JvmStatic
        @qd.l
        public final okio.o b(@qd.l X509Certificate x509Certificate) {
            Intrinsics.p(x509Certificate, "<this>");
            o.a aVar = okio.o.f115904d;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            Intrinsics.o(encoded, "publicKey.encoded");
            return o.a.p(aVar, encoded, 0, 0, 3, null).k("SHA-1");
        }

        @JvmStatic
        @qd.l
        public final okio.o c(@qd.l X509Certificate x509Certificate) {
            Intrinsics.p(x509Certificate, "<this>");
            o.a aVar = okio.o.f115904d;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            Intrinsics.o(encoded, "publicKey.encoded");
            return o.a.p(aVar, encoded, 0, 0, 3, null).k("SHA-256");
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: CertificatePinner.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u001f\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u0017\u0010\u001e¨\u0006 "}, d2 = {"Lokhttp3/g$c;", "", "", "pattern", "pin", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "hostname", "", "e", "(Ljava/lang/String;)Z", "Ljava/security/cert/X509Certificate;", "certificate", "d", "(Ljava/security/cert/X509Certificate;)Z", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/lang/String;", "c", "b", "hashAlgorithm", "Lokio/o;", "Lokio/o;", "()Lokio/o;", "hash", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f114748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final String f114749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final okio.o f114750c;

        /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public c(@qd.l String pattern, @qd.l String pin) {
            String str;
            String strE;
            Intrinsics.p(pattern, "pattern");
            Intrinsics.p(pin, "pin");
            if (StringsKt.J2(pattern, "*.", false, 2, null)) {
                str = pattern;
                if (StringsKt.J3(str, "*", 1, false, 4, null) != -1) {
                }
                strE = gc.a.e(str);
                if (strE != null) {
                    throw new IllegalArgumentException("Invalid pattern: ".concat(str));
                }
                this.f114748a = strE;
                if (StringsKt.J2(pin, "sha1/", false, 2, null)) {
                    this.f114749b = "sha1";
                    o.a aVar = okio.o.f115904d;
                    String strSubstring = pin.substring(5);
                    Intrinsics.o(strSubstring, "this as java.lang.String).substring(startIndex)");
                    okio.o oVarH = aVar.h(strSubstring);
                    if (oVarH == null) {
                        throw new IllegalArgumentException("Invalid pin hash: ".concat(pin));
                    }
                    this.f114750c = oVarH;
                    return;
                }
                if (!StringsKt.J2(pin, "sha256/", false, 2, null)) {
                    throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': ".concat(pin));
                }
                this.f114749b = "sha256";
                o.a aVar2 = okio.o.f115904d;
                String strSubstring2 = pin.substring(7);
                Intrinsics.o(strSubstring2, "this as java.lang.String).substring(startIndex)");
                okio.o oVarH2 = aVar2.h(strSubstring2);
                if (oVarH2 == null) {
                    throw new IllegalArgumentException("Invalid pin hash: ".concat(pin));
                }
                this.f114750c = oVarH2;
                return;
            }
            str = pattern;
            if ((!StringsKt.J2(str, "**.", false, 2, null) || StringsKt.J3(str, "*", 2, false, 4, null) != -1) && StringsKt.J3(str, "*", 0, false, 6, null) != -1) {
                throw new IllegalArgumentException("Unexpected pattern: ".concat(str).toString());
            }
            strE = gc.a.e(str);
            if (strE != null) {
            }
        }

        @qd.l
        public final okio.o a() {
            return this.f114750c;
        }

        @qd.l
        public final String b() {
            return this.f114749b;
        }

        @qd.l
        public final String c() {
            return this.f114748a;
        }

        public final boolean d(@qd.l X509Certificate certificate) {
            Intrinsics.p(certificate, "certificate");
            String str = this.f114749b;
            if (Intrinsics.g(str, "sha256")) {
                return Intrinsics.g(this.f114750c, g.f114743c.c(certificate));
            }
            if (Intrinsics.g(str, "sha1")) {
                return Intrinsics.g(this.f114750c, g.f114743c.b(certificate));
            }
            return false;
        }

        public final boolean e(@qd.l String hostname) {
            Intrinsics.p(hostname, "hostname");
            if (StringsKt.J2(this.f114748a, "**.", false, 2, null)) {
                int length = this.f114748a.length() - 3;
                int length2 = hostname.length() - length;
                return StringsKt.u2(hostname, hostname.length() - length, this.f114748a, 3, length, false, 16, null) && (length2 == 0 || hostname.charAt(length2 - 1) == '.');
            }
            if (!StringsKt.J2(this.f114748a, "*.", false, 2, null)) {
                return hostname.equals(this.f114748a);
            }
            int length3 = this.f114748a.length() - 1;
            return StringsKt.u2(hostname, hostname.length() - length3, this.f114748a, 1, length3, false, 16, null) && StringsKt.X3(hostname, org.apache.commons.io.j.f116242a, (hostname.length() - length3) + (-1), false, 4, null) == -1;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.g(this.f114748a, cVar.f114748a) && Intrinsics.g(this.f114749b, cVar.f114749b) && Intrinsics.g(this.f114750c, cVar.f114750c);
        }

        public int hashCode() {
            return this.f114750c.hashCode() + androidx.compose.foundation.text.modifiers.k0.a(this.f114749b, this.f114748a.hashCode() * 31, 31);
        }

        @qd.l
        public String toString() {
            return this.f114749b + '/' + this.f114750c.d();
        }
    }

    /* JADX INFO: compiled from: CertificatePinner.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Ljava/security/cert/X509Certificate;", "d", "()Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nCertificatePinner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CertificatePinner.kt\nokhttp3/CertificatePinner$check$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,370:1\n1549#2:371\n1620#2,3:372\n*S KotlinDebug\n*F\n+ 1 CertificatePinner.kt\nokhttp3/CertificatePinner$check$1\n*L\n152#1:371\n152#1:372,3\n*E\n"})
    static final class d extends Lambda implements Function0<List<? extends X509Certificate>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List<Certificate> f114752c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f114753d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(List<? extends Certificate> list, String str) {
            super(0);
            this.f114752c = list;
            this.f114753d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<X509Certificate> invoke() {
            jc.c cVarE = g.this.e();
            List<Certificate> listA = cVarE != null ? cVarE.a(this.f114752c, this.f114753d) : this.f114752c;
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(listA, 10));
            for (Certificate certificate : listA) {
                Intrinsics.n(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public g(@qd.l Set<c> pins, @qd.m jc.c cVar) {
        Intrinsics.p(pins, "pins");
        this.f114745a = pins;
        this.f114746b = cVar;
    }

    @JvmStatic
    @qd.l
    public static final String g(@qd.l Certificate certificate) {
        return f114743c.a(certificate);
    }

    @JvmStatic
    @qd.l
    public static final okio.o h(@qd.l X509Certificate x509Certificate) {
        return f114743c.b(x509Certificate);
    }

    @JvmStatic
    @qd.l
    public static final okio.o i(@qd.l X509Certificate x509Certificate) {
        return f114743c.c(x509Certificate);
    }

    public final void a(@qd.l String hostname, @qd.l List<? extends Certificate> peerCertificates) throws SSLPeerUnverifiedException {
        Intrinsics.p(hostname, "hostname");
        Intrinsics.p(peerCertificates, "peerCertificates");
        c(hostname, new d(peerCertificates, hostname));
    }

    @Deprecated(message = "replaced with {@link #check(String, List)}.", replaceWith = @ReplaceWith(expression = "check(hostname, peerCertificates.toList())", imports = {}))
    public final void b(@qd.l String hostname, @qd.l Certificate... peerCertificates) throws SSLPeerUnverifiedException {
        Intrinsics.p(hostname, "hostname");
        Intrinsics.p(peerCertificates, "peerCertificates");
        a(hostname, ArraysKt.cz(peerCertificates));
    }

    public final void c(@qd.l String hostname, @qd.l Function0<? extends List<? extends X509Certificate>> cleanedPeerCertificatesFn) throws SSLPeerUnverifiedException {
        Intrinsics.p(hostname, "hostname");
        Intrinsics.p(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        List<c> listD = d(hostname);
        if (listD.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) cleanedPeerCertificatesFn.invoke();
        for (X509Certificate x509Certificate : list) {
            okio.o oVarC = null;
            okio.o oVarB = null;
            for (c cVar : listD) {
                String strB = cVar.b();
                if (Intrinsics.g(strB, "sha256")) {
                    if (oVarC == null) {
                        oVarC = f114743c.c(x509Certificate);
                    }
                    if (Intrinsics.g(cVar.a(), oVarC)) {
                        return;
                    }
                } else {
                    if (!Intrinsics.g(strB, "sha1")) {
                        throw new AssertionError("unsupported hashAlgorithm: " + cVar.b());
                    }
                    if (oVarB == null) {
                        oVarB = f114743c.b(x509Certificate);
                    }
                    if (Intrinsics.g(cVar.a(), oVarB)) {
                        return;
                    }
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb2.append("\n    ");
            sb2.append(f114743c.a(x509Certificate2));
            sb2.append(": ");
            sb2.append(x509Certificate2.getSubjectDN().getName());
        }
        sb2.append("\n  Pinned certificates for ");
        sb2.append(hostname);
        sb2.append(":");
        for (c cVar2 : listD) {
            sb2.append("\n    ");
            sb2.append(cVar2);
        }
        String string = sb2.toString();
        Intrinsics.o(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    @qd.l
    public final List<c> d(@qd.l String hostname) {
        Intrinsics.p(hostname, "hostname");
        Set<c> set = this.f114745a;
        List arrayList = EmptyList.f107855a;
        for (Object obj : set) {
            if (((c) obj).e(hostname)) {
                if (arrayList.isEmpty()) {
                    arrayList = new ArrayList();
                }
                TypeIntrinsics.g(arrayList).add(obj);
            }
        }
        return arrayList;
    }

    @qd.m
    public final jc.c e() {
        return this.f114746b;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.g(gVar.f114745a, this.f114745a) && Intrinsics.g(gVar.f114746b, this.f114746b);
    }

    @qd.l
    public final Set<c> f() {
        return this.f114745a;
    }

    public int hashCode() {
        int iHashCode = (this.f114745a.hashCode() + 1517) * 41;
        jc.c cVar = this.f114746b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    @qd.l
    public final g j(@qd.l jc.c certificateChainCleaner) {
        Intrinsics.p(certificateChainCleaner, "certificateChainCleaner");
        return Intrinsics.g(this.f114746b, certificateChainCleaner) ? this : new g(this.f114745a, certificateChainCleaner);
    }

    public /* synthetic */ g(Set set, jc.c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i10 & 2) != 0 ? null : cVar);
    }
}