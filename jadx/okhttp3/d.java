package okhttp3;

import androidx.collection.n3;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CacheControl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b!\u0018\u0000 &2\u00020\u0001:\u0002\u001f\u0017Bs\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001c\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001d\u0010\u0015J\u000f\u0010\u001e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001e\u0010\u0015J\u000f\u0010\u001f\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001f\u0010\u0015J\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b#\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0017\u0010\"\u001a\u0004\b$\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b'\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b(\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\"\u001a\u0004\b)\u0010\u0015R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b*\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b+\u0010\u0018R\u0017\u0010\f\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u001d\u0010%\u001a\u0004\b,\u0010\u0018R\u0017\u0010\r\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b-\u0010\u0015R\u0017\u0010\u000e\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b/\u0010\u0015R\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b.\u0010\u0015R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00100¨\u00061"}, d2 = {"Lokhttp3/d;", "", "", "noCache", "noStore", "", "maxAgeSeconds", "sMaxAgeSeconds", "isPrivate", "isPublic", "mustRevalidate", "maxStaleSeconds", "minFreshSeconds", "onlyIfCached", "noTransform", "immutable", "", "headerValue", "<init>", "(ZZIIZZZIIZZZLjava/lang/String;)V", "f", "()Z", "g", "b", "()I", "j", "e", "c", "d", "i", "h", "a", "toString", "()Ljava/lang/String;", "Z", "r", "s", "I", "n", "w", "l", "m", "q", "o", "p", "u", "k", "t", "Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    public static final b f114672n = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final d f114673o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final d f114674p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f114675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f114676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f114677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f114678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f114679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f114680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f114681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f114682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f114683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f114684j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f114685k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f114686l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private String f114687m;

    /* JADX INFO: compiled from: CacheControl.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fJ\r\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\tJ\r\u0010\u0015\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\tJ\r\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\tJ\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u0016\u0010 \u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u0016\u0010!\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u0016\u0010#\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u0016\u0010$\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001b¨\u0006%"}, d2 = {"Lokhttp3/d$a;", "", "<init>", "()V", "", "", "b", "(J)I", "g", "()Lokhttp3/d$a;", "h", "maxAge", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "d", "(ILjava/util/concurrent/TimeUnit;)Lokhttp3/d$a;", "maxStale", "e", "minFresh", "f", "j", "i", "c", "Lokhttp3/d;", "a", "()Lokhttp3/d;", "", "Z", "noCache", "noStore", "I", "maxAgeSeconds", "maxStaleSeconds", "minFreshSeconds", "onlyIfCached", "noTransform", "immutable", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCacheControl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CacheControl.kt\nokhttp3/CacheControl$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n1#2:417\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f114688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f114689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f114690c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f114691d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f114692e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f114693f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f114694g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f114695h;

        private final int b(long j10) {
            if (j10 > n3.f6103c) {
                return Integer.MAX_VALUE;
            }
            return (int) j10;
        }

        @qd.l
        public final d a() {
            return new d(this.f114688a, this.f114689b, this.f114690c, -1, false, false, false, this.f114691d, this.f114692e, this.f114693f, this.f114694g, this.f114695h, null, null);
        }

        @qd.l
        public final a c() {
            this.f114695h = true;
            return this;
        }

        @qd.l
        public final a d(int i10, @qd.l TimeUnit timeUnit) {
            Intrinsics.p(timeUnit, "timeUnit");
            if (i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("maxAge < 0: ", i10).toString());
            }
            this.f114690c = b(timeUnit.toSeconds(i10));
            return this;
        }

        @qd.l
        public final a e(int i10, @qd.l TimeUnit timeUnit) {
            Intrinsics.p(timeUnit, "timeUnit");
            if (i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("maxStale < 0: ", i10).toString());
            }
            this.f114691d = b(timeUnit.toSeconds(i10));
            return this;
        }

        @qd.l
        public final a f(int i10, @qd.l TimeUnit timeUnit) {
            Intrinsics.p(timeUnit, "timeUnit");
            if (i10 < 0) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("minFresh < 0: ", i10).toString());
            }
            this.f114692e = b(timeUnit.toSeconds(i10));
            return this;
        }

        @qd.l
        public final a g() {
            this.f114688a = true;
            return this;
        }

        @qd.l
        public final a h() {
            this.f114689b = true;
            return this;
        }

        @qd.l
        public final a i() {
            this.f114694g = true;
            return this;
        }

        @qd.l
        public final a j() {
            this.f114693f = true;
            return this;
        }
    }

    /* JADX INFO: compiled from: CacheControl.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Lokhttp3/d$b;", "", "<init>", "()V", "", "characters", "", "startIndex", "a", "(Ljava/lang/String;Ljava/lang/String;I)I", "Lokhttp3/u;", "headers", "Lokhttp3/d;", "c", "(Lokhttp3/u;)Lokhttp3/d;", "FORCE_CACHE", "Lokhttp3/d;", "FORCE_NETWORK", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        private final int a(String str, String str2, int i10) {
            int length = str.length();
            while (i10 < length) {
                if (StringsKt.m3(str2, str.charAt(i10), false, 2, null)) {
                    return i10;
                }
                i10++;
            }
            return str.length();
        }

        static /* synthetic */ int b(b bVar, String str, String str2, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                i10 = 0;
            }
            return bVar.a(str, str2, i10);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00e6  */
        @JvmStatic
        @qd.l
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final d c(@qd.l u uVar) {
            int i10;
            int i11;
            String str;
            int iA;
            String string;
            u headers = uVar;
            Intrinsics.p(headers, "headers");
            int size = headers.size();
            boolean z10 = true;
            boolean z11 = true;
            int i12 = 0;
            String str2 = null;
            boolean z12 = false;
            boolean z13 = false;
            int iK0 = -1;
            int iK02 = -1;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            int iK03 = -1;
            int iK04 = -1;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            while (i12 < size) {
                String strL = headers.l(i12);
                String strS = headers.s(i12);
                if (StringsKt.c2(strL, "Cache-Control", z10)) {
                    if (str2 == null) {
                        str2 = strS;
                    }
                    i10 = 0;
                    while (i10 < strS.length()) {
                        int iA2 = a(strS, "=,;", i10);
                        String strSubstring = strS.substring(i10, iA2);
                        boolean z20 = z10;
                        Intrinsics.o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        String string2 = StringsKt.b6(strSubstring).toString();
                        if (iA2 != strS.length()) {
                            i11 = size;
                            if (strS.charAt(iA2) != ',' && strS.charAt(iA2) != ';') {
                                int iJ = gc.f.J(strS, iA2 + 1);
                                if (iJ >= strS.length() || strS.charAt(iJ) != '\"') {
                                    str = strS;
                                    iA = a(str, ",;", iJ);
                                    String strSubstring2 = str.substring(iJ, iA);
                                    Intrinsics.o(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                    string = StringsKt.b6(strSubstring2).toString();
                                } else {
                                    int i13 = iJ + 1;
                                    String str3 = strS;
                                    int iI3 = StringsKt.I3(str3, '\"', i13, false, 4, null);
                                    str = str3;
                                    String strSubstring3 = str.substring(i13, iI3);
                                    Intrinsics.o(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                                    iA = iI3 + 1;
                                    string = strSubstring3;
                                }
                            }
                            if (!StringsKt.c2("no-cache", string2, z20)) {
                                i10 = iA;
                                z10 = z20;
                                z12 = z10;
                            } else if (StringsKt.c2("no-store", string2, z20)) {
                                i10 = iA;
                                z10 = z20;
                                z13 = z10;
                            } else {
                                if (StringsKt.c2("max-age", string2, z20)) {
                                    iK0 = gc.f.k0(string, -1);
                                } else if (StringsKt.c2("s-maxage", string2, z20)) {
                                    iK02 = gc.f.k0(string, -1);
                                } else if (StringsKt.c2("private", string2, z20)) {
                                    i10 = iA;
                                    z10 = z20;
                                    z14 = z10;
                                } else if (StringsKt.c2("public", string2, z20)) {
                                    i10 = iA;
                                    z10 = z20;
                                    z15 = z10;
                                } else if (StringsKt.c2("must-revalidate", string2, z20)) {
                                    i10 = iA;
                                    z10 = z20;
                                    z16 = z10;
                                } else if (StringsKt.c2("max-stale", string2, z20)) {
                                    iK03 = gc.f.k0(string, Integer.MAX_VALUE);
                                } else if (StringsKt.c2("min-fresh", string2, z20)) {
                                    iK04 = gc.f.k0(string, -1);
                                } else if (StringsKt.c2("only-if-cached", string2, z20)) {
                                    i10 = iA;
                                    z10 = z20;
                                    z17 = z10;
                                } else if (StringsKt.c2("no-transform", string2, z20)) {
                                    i10 = iA;
                                    z10 = z20;
                                    z18 = z10;
                                } else if (StringsKt.c2("immutable", string2, z20)) {
                                    i10 = iA;
                                    z10 = z20;
                                    z19 = z10;
                                }
                                i10 = iA;
                                z10 = z20;
                            }
                            strS = str;
                            size = i11;
                        } else {
                            i11 = size;
                        }
                        str = strS;
                        iA = iA2 + 1;
                        string = null;
                        if (!StringsKt.c2("no-cache", string2, z20)) {
                        }
                        strS = str;
                        size = i11;
                    }
                    i12++;
                    headers = uVar;
                    z10 = z10;
                    size = size;
                } else if (!StringsKt.c2(strL, "Pragma", z10)) {
                    i12++;
                    headers = uVar;
                    z10 = z10;
                    size = size;
                }
                z11 = false;
                i10 = 0;
                while (i10 < strS.length()) {
                }
                i12++;
                headers = uVar;
                z10 = z10;
                size = size;
            }
            return new d(z12, z13, iK0, iK02, z14, z15, z16, iK03, iK04, z17, z18, z19, !z11 ? null : str2, null);
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        a aVar = new a();
        aVar.g();
        f114673o = aVar.a();
        a aVar2 = new a();
        aVar2.j();
        aVar2.e(Integer.MAX_VALUE, TimeUnit.SECONDS);
        f114674p = aVar2.a();
    }

    public /* synthetic */ d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, z11, i10, i11, z12, z13, z14, i12, i13, z15, z16, z17, str);
    }

    @JvmStatic
    @qd.l
    public static final d v(@qd.l u uVar) {
        return f114672n.c(uVar);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "immutable", imports = {}))
    @JvmName(name = "-deprecated_immutable")
    public final boolean a() {
        return this.f114686l;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "maxAgeSeconds", imports = {}))
    @JvmName(name = "-deprecated_maxAgeSeconds")
    public final int b() {
        return this.f114677c;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "maxStaleSeconds", imports = {}))
    @JvmName(name = "-deprecated_maxStaleSeconds")
    public final int c() {
        return this.f114682h;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "minFreshSeconds", imports = {}))
    @JvmName(name = "-deprecated_minFreshSeconds")
    public final int d() {
        return this.f114683i;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "mustRevalidate", imports = {}))
    @JvmName(name = "-deprecated_mustRevalidate")
    public final boolean e() {
        return this.f114681g;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "noCache", imports = {}))
    @JvmName(name = "-deprecated_noCache")
    public final boolean f() {
        return this.f114675a;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "noStore", imports = {}))
    @JvmName(name = "-deprecated_noStore")
    public final boolean g() {
        return this.f114676b;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "noTransform", imports = {}))
    @JvmName(name = "-deprecated_noTransform")
    public final boolean h() {
        return this.f114685k;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "onlyIfCached", imports = {}))
    @JvmName(name = "-deprecated_onlyIfCached")
    public final boolean i() {
        return this.f114684j;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "sMaxAgeSeconds", imports = {}))
    @JvmName(name = "-deprecated_sMaxAgeSeconds")
    public final int j() {
        return this.f114678d;
    }

    @JvmName(name = "immutable")
    public final boolean k() {
        return this.f114686l;
    }

    public final boolean l() {
        return this.f114679e;
    }

    public final boolean m() {
        return this.f114680f;
    }

    @JvmName(name = "maxAgeSeconds")
    public final int n() {
        return this.f114677c;
    }

    @JvmName(name = "maxStaleSeconds")
    public final int o() {
        return this.f114682h;
    }

    @JvmName(name = "minFreshSeconds")
    public final int p() {
        return this.f114683i;
    }

    @JvmName(name = "mustRevalidate")
    public final boolean q() {
        return this.f114681g;
    }

    @JvmName(name = "noCache")
    public final boolean r() {
        return this.f114675a;
    }

    @JvmName(name = "noStore")
    public final boolean s() {
        return this.f114676b;
    }

    @JvmName(name = "noTransform")
    public final boolean t() {
        return this.f114685k;
    }

    @qd.l
    public String toString() {
        String str = this.f114687m;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f114675a) {
            sb2.append("no-cache, ");
        }
        if (this.f114676b) {
            sb2.append("no-store, ");
        }
        if (this.f114677c != -1) {
            sb2.append("max-age=");
            sb2.append(this.f114677c);
            sb2.append(", ");
        }
        if (this.f114678d != -1) {
            sb2.append("s-maxage=");
            sb2.append(this.f114678d);
            sb2.append(", ");
        }
        if (this.f114679e) {
            sb2.append("private, ");
        }
        if (this.f114680f) {
            sb2.append("public, ");
        }
        if (this.f114681g) {
            sb2.append("must-revalidate, ");
        }
        if (this.f114682h != -1) {
            sb2.append("max-stale=");
            sb2.append(this.f114682h);
            sb2.append(", ");
        }
        if (this.f114683i != -1) {
            sb2.append("min-fresh=");
            sb2.append(this.f114683i);
            sb2.append(", ");
        }
        if (this.f114684j) {
            sb2.append("only-if-cached, ");
        }
        if (this.f114685k) {
            sb2.append("no-transform, ");
        }
        if (this.f114686l) {
            sb2.append("immutable, ");
        }
        if (sb2.length() == 0) {
            return "";
        }
        sb2.delete(sb2.length() - 2, sb2.length());
        String string = sb2.toString();
        Intrinsics.o(string, "StringBuilder().apply(builderAction).toString()");
        this.f114687m = string;
        return string;
    }

    @JvmName(name = "onlyIfCached")
    public final boolean u() {
        return this.f114684j;
    }

    @JvmName(name = "sMaxAgeSeconds")
    public final int w() {
        return this.f114678d;
    }

    private d(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.f114675a = z10;
        this.f114676b = z11;
        this.f114677c = i10;
        this.f114678d = i11;
        this.f114679e = z12;
        this.f114680f = z13;
        this.f114681g = z14;
        this.f114682h = i12;
        this.f114683i = i13;
        this.f114684j = z15;
        this.f114685k = z16;
        this.f114686l = z17;
        this.f114687m = str;
    }
}