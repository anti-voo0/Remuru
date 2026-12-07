package okhttp3;

import androidx.compose.animation.y2;
import androidx.compose.foundation.h4;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: Cookie.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b \u0018\u0000 62\u00020\u0001:\u0002# BQ\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0007¢\u0006\u0004\b\"\u0010\u001fJ\u000f\u0010#\u001a\u00020\u0002H\u0007¢\u0006\u0004\b#\u0010\u001bJ\u000f\u0010$\u001a\u00020\u0002H\u0007¢\u0006\u0004\b$\u0010\u001bJ\u000f\u0010%\u001a\u00020\tH\u0007¢\u0006\u0004\b%\u0010\u001fJ\u000f\u0010&\u001a\u00020\tH\u0007¢\u0006\u0004\b&\u0010\u001fJ\u0017\u0010(\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\tH\u0000¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b#\u0010*\u001a\u0004\b+\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b \u0010*\u001a\u0004\b,\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\"\u0010-\u001a\u0004\b.\u0010!R\u0017\u0010\u0007\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b%\u0010*\u001a\u0004\b/\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001c\u0010*\u001a\u0004\b0\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b$\u00101\u001a\u0004\b2\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\u001e\u00101\u001a\u0004\b3\u0010\u001fR\u0017\u0010\f\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b&\u00101\u001a\u0004\b4\u0010\u001fR\u0017\u0010\r\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\u001d\u00101\u001a\u0004\b5\u0010\u001f¨\u00067"}, d2 = {"Lokhttp3/m;", "", "", "name", "value", "", "expiresAt", "domain", "path", "", "secure", "httpOnly", "persistent", "hostOnly", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZZZZ)V", "Lokhttp3/v;", "url", "r", "(Lokhttp3/v;)Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "e", "i", "g", "()Z", "b", "()J", "c", "a", "f", "d", "h", "forObsoleteRfc2965", "y", "(Z)Ljava/lang/String;", "Ljava/lang/String;", "s", "z", "J", "o", "n", "v", "Z", "x", "q", "w", "p", "j", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final b f115573j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f115574k = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f115575l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f115576m = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Pattern f115577n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f115578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f115579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f115580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f115581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final String f115582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f115583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f115584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f115585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f115586i;

    /* JADX INFO: compiled from: Cookie.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\fJ\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\fJ\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\fJ\r\u0010\u0017\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0016\u0010\u0015\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0016\u0010 \u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0016\u0010!\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001f¨\u0006#"}, d2 = {"Lokhttp3/m$a;", "", "<init>", "()V", "", "domain", "", "hostOnly", "c", "(Ljava/lang/String;Z)Lokhttp3/m$a;", "name", "g", "(Ljava/lang/String;)Lokhttp3/m$a;", "value", "j", "", "expiresAt", "d", "(J)Lokhttp3/m$a;", "b", "e", "path", "h", "i", "()Lokhttp3/m$a;", "f", "Lokhttp3/m;", "a", "()Lokhttp3/m;", "Ljava/lang/String;", "J", "Z", "secure", "httpOnly", "persistent", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCookie.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cookie.kt\nokhttp3/Cookie$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,614:1\n1#2:615\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private String f115587a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private String f115588b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private String f115590d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f115592f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f115593g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f115594h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f115595i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f115589c = okhttp3.internal.http.c.f115070a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private String f115591e = "/";

        private final a c(String str, boolean z10) {
            String strE = gc.a.e(str);
            if (strE == null) {
                throw new IllegalArgumentException("unexpected domain: ".concat(str));
            }
            this.f115590d = strE;
            this.f115595i = z10;
            return this;
        }

        @qd.l
        public final m a() {
            String str = this.f115587a;
            if (str == null) {
                throw new NullPointerException("builder.name == null");
            }
            String str2 = this.f115588b;
            if (str2 == null) {
                throw new NullPointerException("builder.value == null");
            }
            long j10 = this.f115589c;
            String str3 = this.f115590d;
            if (str3 != null) {
                return new m(str, str2, j10, str3, this.f115591e, this.f115592f, this.f115593g, this.f115594h, this.f115595i, null);
            }
            throw new NullPointerException("builder.domain == null");
        }

        @qd.l
        public final a b(@qd.l String domain) {
            Intrinsics.p(domain, "domain");
            c(domain, false);
            return this;
        }

        @qd.l
        public final a d(long j10) {
            if (j10 <= 0) {
                j10 = Long.MIN_VALUE;
            }
            if (j10 > okhttp3.internal.http.c.f115070a) {
                j10 = 253402300799999L;
            }
            this.f115589c = j10;
            this.f115594h = true;
            return this;
        }

        @qd.l
        public final a e(@qd.l String domain) {
            Intrinsics.p(domain, "domain");
            c(domain, true);
            return this;
        }

        @qd.l
        public final a f() {
            this.f115593g = true;
            return this;
        }

        @qd.l
        public final a g(@qd.l String name) {
            Intrinsics.p(name, "name");
            if (!Intrinsics.g(StringsKt.b6(name).toString(), name)) {
                throw new IllegalArgumentException("name is not trimmed");
            }
            this.f115587a = name;
            return this;
        }

        @qd.l
        public final a h(@qd.l String path) {
            Intrinsics.p(path, "path");
            if (!StringsKt.J2(path, "/", false, 2, null)) {
                throw new IllegalArgumentException("path must start with '/'");
            }
            this.f115591e = path;
            return this;
        }

        @qd.l
        public final a i() {
            this.f115592f = true;
            return this;
        }

        @qd.l
        public final a j(@qd.l String value) {
            Intrinsics.p(value, "value");
            if (!Intrinsics.g(StringsKt.b6(value).toString(), value)) {
                throw new IllegalArgumentException("value is not trimmed");
            }
            this.f115588b = value;
            return this;
        }
    }

    /* JADX INFO: compiled from: Cookie.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b \u0010!J)\u0010#\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0004H\u0000¢\u0006\u0004\b#\u0010$J%\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0'2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b(\u0010)R\u001c\u0010,\u001a\n +*\u0004\u0018\u00010*0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001c\u0010.\u001a\n +*\u0004\u0018\u00010*0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-R\u001c\u0010/\u001a\n +*\u0004\u0018\u00010*0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010-R\u001c\u00100\u001a\n +*\u0004\u0018\u00010*0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010-¨\u00061"}, d2 = {"Lokhttp3/m$b;", "", "<init>", "()V", "", "urlHost", "domain", "", "d", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lokhttp3/v;", "url", "path", "k", "(Lokhttp3/v;Ljava/lang/String;)Z", "s", "", "pos", "limit", "", "i", "(Ljava/lang/String;II)J", "input", "invert", "c", "(Ljava/lang/String;IIZ)I", "j", "(Ljava/lang/String;)J", "h", "(Ljava/lang/String;)Ljava/lang/String;", "setCookie", "Lokhttp3/m;", "e", "(Lokhttp3/v;Ljava/lang/String;)Lokhttp3/m;", "currentTimeMillis", "f", "(JLokhttp3/v;Ljava/lang/String;)Lokhttp3/m;", "Lokhttp3/u;", "headers", "", "g", "(Lokhttp3/v;Lokhttp3/u;)Ljava/util/List;", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "DAY_OF_MONTH_PATTERN", "Ljava/util/regex/Pattern;", "MONTH_PATTERN", "TIME_PATTERN", "YEAR_PATTERN", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        private final int c(String str, int i10, int i11, boolean z10) {
            while (i10 < i11) {
                char cCharAt = str.charAt(i10);
                if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z10)) {
                    return i10;
                }
                i10++;
            }
            return i11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(String str, String str2) {
            if (Intrinsics.g(str, str2)) {
                return true;
            }
            return StringsKt.b2(str, str2, false, 2, null) && str.charAt((str.length() - str2.length()) - 1) == '.' && !gc.f.k(str);
        }

        private final String h(String str) {
            if (StringsKt.b2(str, ".", false, 2, null)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String strE = gc.a.e(StringsKt.x4(str, "."));
            if (strE != null) {
                return strE;
            }
            throw new IllegalArgumentException();
        }

        private final long i(String str, int i10, int i11) {
            int iC = c(str, i10, i11, false);
            Matcher matcher = m.f115577n.matcher(str);
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int iJ3 = -1;
            int i15 = -1;
            int i16 = -1;
            while (iC < i11) {
                int iC2 = c(str, iC + 1, i11, true);
                matcher.region(iC, iC2);
                if (i13 == -1 && matcher.usePattern(m.f115577n).matches()) {
                    String strGroup = matcher.group(1);
                    Intrinsics.o(strGroup, "matcher.group(1)");
                    i13 = Integer.parseInt(strGroup);
                    String strGroup2 = matcher.group(2);
                    Intrinsics.o(strGroup2, "matcher.group(2)");
                    i15 = Integer.parseInt(strGroup2);
                    String strGroup3 = matcher.group(3);
                    Intrinsics.o(strGroup3, "matcher.group(3)");
                    i16 = Integer.parseInt(strGroup3);
                } else if (i14 == -1 && matcher.usePattern(m.f115576m).matches()) {
                    String strGroup4 = matcher.group(1);
                    Intrinsics.o(strGroup4, "matcher.group(1)");
                    i14 = Integer.parseInt(strGroup4);
                } else if (iJ3 == -1 && matcher.usePattern(m.f115575l).matches()) {
                    String strGroup5 = matcher.group(1);
                    Intrinsics.o(strGroup5, "matcher.group(1)");
                    Locale US = Locale.US;
                    Intrinsics.o(US, "US");
                    String lowerCase = strGroup5.toLowerCase(US);
                    Intrinsics.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = m.f115575l.pattern();
                    Intrinsics.o(strPattern, "MONTH_PATTERN.pattern()");
                    iJ3 = StringsKt.J3(strPattern, lowerCase, 0, false, 6, null) / 4;
                } else if (i12 == -1 && matcher.usePattern(m.f115574k).matches()) {
                    String strGroup6 = matcher.group(1);
                    Intrinsics.o(strGroup6, "matcher.group(1)");
                    i12 = Integer.parseInt(strGroup6);
                }
                iC = c(str, iC2 + 1, i11, false);
            }
            if (70 <= i12 && i12 < 100) {
                i12 += AMapException.f71899s3;
            }
            if (i12 >= 0 && i12 < 70) {
                i12 += 2000;
            }
            if (i12 < 1601) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iJ3 == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (1 > i14 || i14 >= 32) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i13 < 0 || i13 >= 24) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i15 < 0 || i15 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (i16 < 0 || i16 >= 60) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(gc.f.f98159f);
            gregorianCalendar.setLenient(false);
            gregorianCalendar.set(1, i12);
            gregorianCalendar.set(2, iJ3 - 1);
            gregorianCalendar.set(5, i14);
            gregorianCalendar.set(11, i13);
            gregorianCalendar.set(12, i15);
            gregorianCalendar.set(13, i16);
            gregorianCalendar.set(14, 0);
            return gregorianCalendar.getTimeInMillis();
        }

        private final long j(String str) {
            try {
                long j10 = Long.parseLong(str);
                if (j10 <= 0) {
                    return Long.MIN_VALUE;
                }
                return j10;
            } catch (NumberFormatException e10) {
                if (new Regex("-?\\d+").m(str)) {
                    return StringsKt.J2(str, "-", false, 2, null) ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                throw e10;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean k(v vVar, String str) {
            String strX = vVar.x();
            if (strX.equals(str)) {
                return true;
            }
            return StringsKt.J2(strX, str, false, 2, null) && (StringsKt.b2(str, "/", false, 2, null) || strX.charAt(str.length()) == '/');
        }

        @JvmStatic
        @qd.m
        public final m e(@qd.l v url, @qd.l String setCookie) {
            Intrinsics.p(url, "url");
            Intrinsics.p(setCookie, "setCookie");
            return f(System.currentTimeMillis(), url, setCookie);
        }

        @qd.m
        public final m f(long j10, @qd.l v url, @qd.l String setCookie) {
            long j11;
            Intrinsics.p(url, "url");
            Intrinsics.p(setCookie, "setCookie");
            int iU = gc.f.u(setCookie, ';', 0, 0, 6, null);
            int iU2 = gc.f.u(setCookie, org.objectweb.asm.signature.b.f117579d, 0, iU, 2, null);
            m mVar = null;
            if (iU2 == iU) {
                return null;
            }
            String strM0 = gc.f.m0(setCookie, 0, iU2, 1, null);
            if (strM0.length() == 0 || gc.f.E(strM0) != -1) {
                return null;
            }
            String strL0 = gc.f.l0(setCookie, iU2 + 1, iU);
            if (gc.f.E(strL0) != -1) {
                return null;
            }
            int i10 = iU + 1;
            int length = setCookie.length();
            String strH = null;
            String str = null;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = true;
            long j12 = -1;
            long jI = okhttp3.internal.http.c.f115070a;
            while (i10 < length) {
                int iS = gc.f.s(setCookie, ';', i10, length);
                int iS2 = gc.f.s(setCookie, org.objectweb.asm.signature.b.f117579d, i10, iS);
                String strL02 = gc.f.l0(setCookie, i10, iS2);
                String strL03 = iS2 < iS ? gc.f.l0(setCookie, iS2 + 1, iS) : "";
                m mVar2 = mVar;
                if (StringsKt.c2(strL02, "expires", true)) {
                    try {
                        jI = i(strL03, 0, strL03.length());
                        z11 = true;
                    } catch (NumberFormatException | IllegalArgumentException unused) {
                    }
                } else if (StringsKt.c2(strL02, "max-age", true)) {
                    j12 = j(strL03);
                    z11 = true;
                } else if (StringsKt.c2(strL02, "domain", true)) {
                    strH = h(strL03);
                    z13 = false;
                } else if (StringsKt.c2(strL02, "path", true)) {
                    str = strL03;
                } else if (StringsKt.c2(strL02, "secure", true)) {
                    z12 = true;
                } else if (StringsKt.c2(strL02, "httponly", true)) {
                    z10 = true;
                }
                i10 = iS + 1;
                mVar = mVar2;
            }
            m mVar3 = mVar;
            if (j12 == Long.MIN_VALUE) {
                j11 = Long.MIN_VALUE;
            } else if (j12 != -1) {
                long j13 = j10 + (j12 <= 9223372036854775L ? j12 * ((long) 1000) : Long.MAX_VALUE);
                j11 = (j13 < j10 || j13 > okhttp3.internal.http.c.f115070a) ? 253402300799999L : j13;
            } else {
                j11 = jI;
            }
            String strF = url.F();
            if (strH == null) {
                strH = strF;
            } else if (!d(strF, strH)) {
                return mVar3;
            }
            if (strF.length() != strH.length()) {
                PublicSuffixDatabase.f115437e.getClass();
                if (PublicSuffixDatabase.f115442j.c(strH) == null) {
                    return mVar3;
                }
            }
            String strSubstring = "/";
            if (str == null || !StringsKt.J2(str, "/", false, 2, mVar3)) {
                String strX = url.x();
                int iX3 = StringsKt.X3(strX, '/', 0, false, 6, null);
                if (iX3 != 0) {
                    strSubstring = strX.substring(0, iX3);
                    Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                str = strSubstring;
            }
            return new m(strM0, strL0, j11, strH, str, z12, z10, z11, z13, null);
        }

        @JvmStatic
        @qd.l
        public final List<m> g(@qd.l v url, @qd.l u headers) {
            Intrinsics.p(url, "url");
            Intrinsics.p(headers, "headers");
            List<String> listT = headers.t("Set-Cookie");
            int size = listT.size();
            ArrayList arrayList = null;
            for (int i10 = 0; i10 < size; i10++) {
                m mVarE = e(url, listT.get(i10));
                if (mVarE != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(mVarE);
                }
            }
            if (arrayList == null) {
                return EmptyList.f107855a;
            }
            List<m> listUnmodifiableList = Collections.unmodifiableList(arrayList);
            Intrinsics.o(listUnmodifiableList, "{\n        Collections.un…ableList(cookies)\n      }");
            return listUnmodifiableList;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ m(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j10, str3, str4, z10, z11, z12, z13);
    }

    @JvmStatic
    @qd.m
    public static final m t(@qd.l v vVar, @qd.l String str) {
        return f115573j.e(vVar, str);
    }

    @JvmStatic
    @qd.l
    public static final List<m> u(@qd.l v vVar, @qd.l u uVar) {
        return f115573j.g(vVar, uVar);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "domain", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_domain")
    public final String a() {
        return this.f115581d;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "expiresAt", imports = {}))
    @JvmName(name = "-deprecated_expiresAt")
    public final long b() {
        return this.f115580c;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "hostOnly", imports = {}))
    @JvmName(name = "-deprecated_hostOnly")
    public final boolean c() {
        return this.f115586i;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "httpOnly", imports = {}))
    @JvmName(name = "-deprecated_httpOnly")
    public final boolean d() {
        return this.f115584g;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "name", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_name")
    public final String e() {
        return this.f115578a;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.g(mVar.f115578a, this.f115578a) && Intrinsics.g(mVar.f115579b, this.f115579b) && mVar.f115580c == this.f115580c && Intrinsics.g(mVar.f115581d, this.f115581d) && Intrinsics.g(mVar.f115582e, this.f115582e) && mVar.f115583f == this.f115583f && mVar.f115584g == this.f115584g && mVar.f115585h == this.f115585h && mVar.f115586i == this.f115586i;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "path", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_path")
    public final String f() {
        return this.f115582e;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "persistent", imports = {}))
    @JvmName(name = "-deprecated_persistent")
    public final boolean g() {
        return this.f115585h;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "secure", imports = {}))
    @JvmName(name = "-deprecated_secure")
    public final boolean h() {
        return this.f115583f;
    }

    @IgnoreJRERequirement
    public int hashCode() {
        return Boolean.hashCode(this.f115586i) + y2.a(this.f115585h, y2.a(this.f115584g, y2.a(this.f115583f, androidx.compose.foundation.text.modifiers.k0.a(this.f115582e, androidx.compose.foundation.text.modifiers.k0.a(this.f115581d, h4.a(this.f115580c, androidx.compose.foundation.text.modifiers.k0.a(this.f115579b, androidx.compose.foundation.text.modifiers.k0.a(this.f115578a, 527, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "value", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_value")
    public final String i() {
        return this.f115579b;
    }

    @qd.l
    @JvmName(name = "domain")
    public final String n() {
        return this.f115581d;
    }

    @JvmName(name = "expiresAt")
    public final long o() {
        return this.f115580c;
    }

    @JvmName(name = "hostOnly")
    public final boolean p() {
        return this.f115586i;
    }

    @JvmName(name = "httpOnly")
    public final boolean q() {
        return this.f115584g;
    }

    public final boolean r(@qd.l v url) {
        Intrinsics.p(url, "url");
        if ((this.f115586i ? Intrinsics.g(url.F(), this.f115581d) : f115573j.d(url.F(), this.f115581d)) && f115573j.k(url, this.f115582e)) {
            return !this.f115583f || url.G();
        }
        return false;
    }

    @qd.l
    @JvmName(name = "name")
    public final String s() {
        return this.f115578a;
    }

    @qd.l
    public String toString() {
        return y(false);
    }

    @qd.l
    @JvmName(name = "path")
    public final String v() {
        return this.f115582e;
    }

    @JvmName(name = "persistent")
    public final boolean w() {
        return this.f115585h;
    }

    @JvmName(name = "secure")
    public final boolean x() {
        return this.f115583f;
    }

    @qd.l
    public final String y(boolean z10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f115578a);
        sb2.append(org.objectweb.asm.signature.b.f117579d);
        sb2.append(this.f115579b);
        if (this.f115585h) {
            if (this.f115580c == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                sb2.append(okhttp3.internal.http.c.b(new Date(this.f115580c)));
            }
        }
        if (!this.f115586i) {
            sb2.append("; domain=");
            if (z10) {
                sb2.append(".");
            }
            sb2.append(this.f115581d);
        }
        sb2.append("; path=");
        sb2.append(this.f115582e);
        if (this.f115583f) {
            sb2.append("; secure");
        }
        if (this.f115584g) {
            sb2.append("; httponly");
        }
        String string = sb2.toString();
        Intrinsics.o(string, "toString()");
        return string;
    }

    @qd.l
    @JvmName(name = "value")
    public final String z() {
        return this.f115579b;
    }

    private m(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f115578a = str;
        this.f115579b = str2;
        this.f115580c = j10;
        this.f115581d = str3;
        this.f115582e = str4;
        this.f115583f = z10;
        this.f115584g = z11;
        this.f115585h = z12;
        this.f115586i = z13;
    }
}