package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Challenge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR%\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00020\u00048G¢\u0006\f\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b \u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u00028G¢\u0006\u0006\u001a\u0004\b!\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\"\u0010\u0014¨\u0006#"}, d2 = {"Lokhttp3/h;", "", "", "scheme", "", "authParams", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "realm", "(Ljava/lang/String;Ljava/lang/String;)V", "Ljava/nio/charset/Charset;", "charset", "i", "(Ljava/nio/charset/Charset;)Lokhttp3/h;", "d", "()Ljava/lang/String;", "a", "()Ljava/util/Map;", "c", "b", "()Ljava/nio/charset/Charset;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "h", "Ljava/util/Map;", "e", "g", "f", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f114763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<String, String> f114764b;

    public h(@qd.l String scheme, @qd.l Map<String, String> authParams) {
        String lowerCase;
        Intrinsics.p(scheme, "scheme");
        Intrinsics.p(authParams, "authParams");
        this.f114763a = scheme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : authParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null) {
                Locale US = Locale.US;
                Intrinsics.o(US, "US");
                lowerCase = key.toLowerCase(US);
                Intrinsics.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, value);
        }
        Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        Intrinsics.o(mapUnmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f114764b = mapUnmodifiableMap;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "authParams", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_authParams")
    public final Map<String, String> a() {
        return this.f114764b;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "charset", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_charset")
    public final Charset b() {
        return f();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "realm", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_realm")
    public final String c() {
        return g();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "scheme", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_scheme")
    public final String d() {
        return this.f114763a;
    }

    @qd.l
    @JvmName(name = "authParams")
    public final Map<String, String> e() {
        return this.f114764b;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.g(hVar.f114763a, this.f114763a) && Intrinsics.g(hVar.f114764b, this.f114764b);
    }

    @qd.l
    @JvmName(name = "charset")
    public final Charset f() {
        String str = this.f114764b.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                Intrinsics.o(charsetForName, "forName(charset)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
        Intrinsics.o(ISO_8859_1, "ISO_8859_1");
        return ISO_8859_1;
    }

    @qd.m
    @JvmName(name = "realm")
    public final String g() {
        return this.f114764b.get("realm");
    }

    @qd.l
    @JvmName(name = "scheme")
    public final String h() {
        return this.f114763a;
    }

    public int hashCode() {
        return this.f114764b.hashCode() + androidx.compose.foundation.text.modifiers.k0.a(this.f114763a, 899, 31);
    }

    @qd.l
    public final h i(@qd.l Charset charset) {
        Intrinsics.p(charset, "charset");
        Map mapJ0 = MapsKt.J0(this.f114764b);
        String strName = charset.name();
        Intrinsics.o(strName, "charset.name()");
        mapJ0.put("charset", strName);
        return new h(this.f114763a, (Map<String, String>) mapJ0);
    }

    @qd.l
    public String toString() {
        return this.f114763a + " authParams=" + this.f114764b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(@qd.l String scheme, @qd.l String realm) {
        Intrinsics.p(scheme, "scheme");
        Intrinsics.p(realm, "realm");
        Map mapSingletonMap = Collections.singletonMap("realm", realm);
        Intrinsics.o(mapSingletonMap, "singletonMap(\"realm\", realm)");
        this(scheme, (Map<String, String>) mapSingletonMap);
    }
}