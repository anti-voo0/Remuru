package okhttp3;

import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.u;
import okhttp3.v;

/* JADX INFO: compiled from: Request.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001$BC\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00172\u000e\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0004H\u0016¢\u0006\u0004\b)\u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b$\u0010*\u001a\u0004\b+\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b-\u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\"\u0010.\u001a\u0004\b/\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0007¢\u0006\f\n\u0004\b \u00100\u001a\u0004\b1\u0010%R*\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\u00010\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u00102\u001a\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00105R\u0011\u0010:\u001a\u0002078F¢\u0006\u0006\u001a\u0004\b8\u00109R\u0011\u0010<\u001a\u00020&8G¢\u0006\u0006\u001a\u0004\b;\u0010(¨\u0006="}, d2 = {"Lokhttp3/d0;", "", "Lokhttp3/v;", "url", "", "method", "Lokhttp3/u;", "headers", "Lokhttp3/e0;", "body", "", "Ljava/lang/Class;", "tags", "<init>", "(Lokhttp3/v;Ljava/lang/String;Lokhttp3/u;Lokhttp3/e0;Ljava/util/Map;)V", "name", "i", "(Ljava/lang/String;)Ljava/lang/String;", "", "j", "(Ljava/lang/String;)Ljava/util/List;", "o", "()Ljava/lang/Object;", "T", "type", "p", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lokhttp3/d0$a;", "n", "()Lokhttp3/d0$a;", "e", "()Lokhttp3/v;", "d", "()Ljava/lang/String;", "c", "()Lokhttp3/u;", "a", "()Lokhttp3/e0;", "Lokhttp3/d;", "b", "()Lokhttp3/d;", "toString", "Lokhttp3/v;", "q", "Ljava/lang/String;", "m", "Lokhttp3/u;", "k", "Lokhttp3/e0;", "f", "Ljava/util/Map;", "h", "()Ljava/util/Map;", "Lokhttp3/d;", "lazyCacheControl", "", "l", "()Z", "isHttps", "g", "cacheControl", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Request.kt\nokhttp3/Request\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,298:1\n1864#2,3:299\n*S KotlinDebug\n*F\n+ 1 Request.kt\nokhttp3/Request\n*L\n119#1:299,3\n*E\n"})
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final v f114696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f114697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final u f114698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final e0 f114699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Map<Class<?>, Object> f114700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private d f114701f;

    public d0(@qd.l v url, @qd.l String method, @qd.l u headers, @qd.m e0 e0Var, @qd.l Map<Class<?>, ? extends Object> tags) {
        Intrinsics.p(url, "url");
        Intrinsics.p(method, "method");
        Intrinsics.p(headers, "headers");
        Intrinsics.p(tags, "tags");
        this.f114696a = url;
        this.f114697b = method;
        this.f114698c = headers;
        this.f114699d = e0Var;
        this.f114700e = tags;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "body", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_body")
    public final e0 a() {
        return this.f114699d;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "cacheControl", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_cacheControl")
    public final d b() {
        return g();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "headers", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_headers")
    public final u c() {
        return this.f114698c;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "method", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_method")
    public final String d() {
        return this.f114697b;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "url", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_url")
    public final v e() {
        return this.f114696a;
    }

    @qd.m
    @JvmName(name = "body")
    public final e0 f() {
        return this.f114699d;
    }

    @qd.l
    @JvmName(name = "cacheControl")
    public final d g() {
        d dVar = this.f114701f;
        if (dVar != null) {
            return dVar;
        }
        d dVarC = d.f114672n.c(this.f114698c);
        this.f114701f = dVarC;
        return dVarC;
    }

    @qd.l
    public final Map<Class<?>, Object> h() {
        return this.f114700e;
    }

    @qd.m
    public final String i(@qd.l String name) {
        Intrinsics.p(name, "name");
        return this.f114698c.e(name);
    }

    @qd.l
    public final List<String> j(@qd.l String name) {
        Intrinsics.p(name, "name");
        return this.f114698c.t(name);
    }

    @qd.l
    @JvmName(name = "headers")
    public final u k() {
        return this.f114698c;
    }

    public final boolean l() {
        return this.f114696a.G();
    }

    @qd.l
    @JvmName(name = "method")
    public final String m() {
        return this.f114697b;
    }

    @qd.l
    public final a n() {
        return new a(this);
    }

    @qd.m
    public final Object o() {
        return p(Object.class);
    }

    @qd.m
    public final <T> T p(@qd.l Class<? extends T> type) {
        Intrinsics.p(type, "type");
        return type.cast(this.f114700e.get(type));
    }

    @qd.l
    @JvmName(name = "url")
    public final v q() {
        return this.f114696a;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Request{method=");
        sb2.append(this.f114697b);
        sb2.append(", url=");
        sb2.append(this.f114696a);
        if (this.f114698c.size() != 0) {
            sb2.append(", headers=[");
            int i10 = 0;
            for (Pair<? extends String, ? extends String> pair : this.f114698c) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.b0();
                    throw null;
                }
                Pair<? extends String, ? extends String> pair2 = pair;
                String strA = pair2.a();
                String strB = pair2.b();
                if (i10 > 0) {
                    sb2.append(", ");
                }
                sb2.append(strA);
                sb2.append(':');
                sb2.append(strB);
                i10 = i11;
            }
            sb2.append(']');
        }
        if (!this.f114700e.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(this.f114700e);
        }
        return androidx.collection.c.a(sb2, '}', "StringBuilder().apply(builderAction).toString()");
    }

    /* JADX INFO: compiled from: Request.kt */
    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0000H\u0016¢\u0006\u0004\b!\u0010 J\u0017\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u00020\u00002\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0017¢\u0006\u0004\b&\u0010%J\u0017\u0010'\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b'\u0010%J\u0017\u0010(\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b(\u0010%J!\u0010*\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b-\u0010.J/\u00102\u001a\u00020\u0000\"\u0004\b\u0000\u0010/2\u000e\u00101\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u0000002\b\u0010,\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0004H\u0016¢\u0006\u0004\b4\u00105R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010)\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b4\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010\u0018\u001a\u00020@8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010#\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR2\u0010R\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u000300\u0012\u0004\u0012\u00020\u00010L8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lokhttp3/d0$a;", "", "<init>", "()V", "Lokhttp3/d0;", "request", "(Lokhttp3/d0;)V", "Lokhttp3/v;", "url", "D", "(Lokhttp3/v;)Lokhttp3/d0$a;", "", "B", "(Ljava/lang/String;)Lokhttp3/d0$a;", "Ljava/net/URL;", "C", "(Ljava/net/URL;)Lokhttp3/d0$a;", "name", "value", "n", "(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;", "a", "t", "Lokhttp3/u;", "headers", "o", "(Lokhttp3/u;)Lokhttp3/d0$a;", "Lokhttp3/d;", "cacheControl", "c", "(Lokhttp3/d;)Lokhttp3/d0$a;", "g", "()Lokhttp3/d0$a;", "m", "Lokhttp3/e0;", "body", "r", "(Lokhttp3/e0;)Lokhttp3/d0$a;", "e", "s", "q", "method", "p", "(Ljava/lang/String;Lokhttp3/e0;)Lokhttp3/d0$a;", "tag", "A", "(Ljava/lang/Object;)Lokhttp3/d0$a;", "T", "Ljava/lang/Class;", "type", "z", "(Ljava/lang/Class;Ljava/lang/Object;)Lokhttp3/d0$a;", "b", "()Lokhttp3/d0;", "Lokhttp3/v;", "l", "()Lokhttp3/v;", "y", "(Lokhttp3/v;)V", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "w", "(Ljava/lang/String;)V", "Lokhttp3/u$a;", "Lokhttp3/u$a;", "i", "()Lokhttp3/u$a;", "v", "(Lokhttp3/u$a;)V", "d", "Lokhttp3/e0;", "h", "()Lokhttp3/e0;", "u", "(Lokhttp3/e0;)V", "", "Ljava/util/Map;", "k", "()Ljava/util/Map;", "x", "(Ljava/util/Map;)V", "tags", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Request.kt\nokhttp3/Request$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,298:1\n1#2:299\n*E\n"})
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private v f114702a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private String f114703b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private u.a f114704c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private e0 f114705d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private Map<Class<?>, Object> f114706e;

        public a() {
            this.f114706e = new LinkedHashMap();
            this.f114703b = "GET";
            this.f114704c = new u.a();
        }

        public static /* synthetic */ a f(a aVar, e0 e0Var, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
            }
            if ((i10 & 1) != 0) {
                e0Var = gc.f.f98157d;
            }
            return aVar.e(e0Var);
        }

        @qd.l
        public a A(@qd.m Object obj) {
            return z(Object.class, obj);
        }

        @qd.l
        public a B(@qd.l String url) {
            Intrinsics.p(url, "url");
            if (StringsKt.H2(url, "ws:", true)) {
                String strSubstring = url.substring(3);
                Intrinsics.o(strSubstring, "this as java.lang.String).substring(startIndex)");
                url = "http:".concat(strSubstring);
            } else if (StringsKt.H2(url, "wss:", true)) {
                String strSubstring2 = url.substring(4);
                Intrinsics.o(strSubstring2, "this as java.lang.String).substring(startIndex)");
                url = "https:".concat(strSubstring2);
            }
            return D(v.f115630k.h(url));
        }

        @qd.l
        public a C(@qd.l URL url) {
            Intrinsics.p(url, "url");
            v.b bVar = v.f115630k;
            String string = url.toString();
            Intrinsics.o(string, "url.toString()");
            return D(bVar.h(string));
        }

        @qd.l
        public a D(@qd.l v url) {
            Intrinsics.p(url, "url");
            this.f114702a = url;
            return this;
        }

        @qd.l
        public a a(@qd.l String name, @qd.l String value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            this.f114704c.b(name, value);
            return this;
        }

        @qd.l
        public d0 b() {
            v vVar = this.f114702a;
            if (vVar != null) {
                return new d0(vVar, this.f114703b, this.f114704c.i(), this.f114705d, gc.f.i0(this.f114706e));
            }
            throw new IllegalStateException("url == null");
        }

        @qd.l
        public a c(@qd.l d cacheControl) {
            Intrinsics.p(cacheControl, "cacheControl");
            String string = cacheControl.toString();
            return string.length() == 0 ? t("Cache-Control") : n("Cache-Control", string);
        }

        @JvmOverloads
        @qd.l
        public final a d() {
            return f(this, null, 1, null);
        }

        @JvmOverloads
        @qd.l
        public a e(@qd.m e0 e0Var) {
            return p("DELETE", e0Var);
        }

        @qd.l
        public a g() {
            return p("GET", null);
        }

        @qd.m
        public final e0 h() {
            return this.f114705d;
        }

        @qd.l
        public final u.a i() {
            return this.f114704c;
        }

        @qd.l
        public final String j() {
            return this.f114703b;
        }

        @qd.l
        public final Map<Class<?>, Object> k() {
            return this.f114706e;
        }

        @qd.m
        public final v l() {
            return this.f114702a;
        }

        @qd.l
        public a m() {
            return p("HEAD", null);
        }

        @qd.l
        public a n(@qd.l String name, @qd.l String value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            this.f114704c.m(name, value);
            return this;
        }

        @qd.l
        public a o(@qd.l u headers) {
            Intrinsics.p(headers, "headers");
            this.f114704c = headers.m();
            return this;
        }

        @qd.l
        public a p(@qd.l String method, @qd.m e0 e0Var) {
            Intrinsics.p(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (e0Var == null) {
                if (okhttp3.internal.http.f.e(method)) {
                    throw new IllegalArgumentException(android.support.v4.media.d.a("method ", method, " must have a request body.").toString());
                }
            } else if (!okhttp3.internal.http.f.b(method)) {
                throw new IllegalArgumentException(android.support.v4.media.d.a("method ", method, " must not have a request body.").toString());
            }
            this.f114703b = method;
            this.f114705d = e0Var;
            return this;
        }

        @qd.l
        public a q(@qd.l e0 body) {
            Intrinsics.p(body, "body");
            return p("PATCH", body);
        }

        @qd.l
        public a r(@qd.l e0 body) {
            Intrinsics.p(body, "body");
            return p("POST", body);
        }

        @qd.l
        public a s(@qd.l e0 body) {
            Intrinsics.p(body, "body");
            return p("PUT", body);
        }

        @qd.l
        public a t(@qd.l String name) {
            Intrinsics.p(name, "name");
            this.f114704c.l(name);
            return this;
        }

        public final void u(@qd.m e0 e0Var) {
            this.f114705d = e0Var;
        }

        public final void v(@qd.l u.a aVar) {
            Intrinsics.p(aVar, "<set-?>");
            this.f114704c = aVar;
        }

        public final void w(@qd.l String str) {
            Intrinsics.p(str, "<set-?>");
            this.f114703b = str;
        }

        public final void x(@qd.l Map<Class<?>, Object> map) {
            Intrinsics.p(map, "<set-?>");
            this.f114706e = map;
        }

        public final void y(@qd.m v vVar) {
            this.f114702a = vVar;
        }

        @qd.l
        public <T> a z(@qd.l Class<? super T> type, @qd.m T t10) {
            Intrinsics.p(type, "type");
            if (t10 == null) {
                this.f114706e.remove(type);
                return this;
            }
            if (this.f114706e.isEmpty()) {
                this.f114706e = new LinkedHashMap();
            }
            Map<Class<?>, Object> map = this.f114706e;
            T tCast = type.cast(t10);
            Intrinsics.m(tCast);
            map.put(type, tCast);
            return this;
        }

        public a(@qd.l d0 request) {
            Map<Class<?>, Object> mapJ0;
            Intrinsics.p(request, "request");
            this.f114706e = new LinkedHashMap();
            this.f114702a = request.q();
            this.f114703b = request.m();
            this.f114705d = request.f();
            if (request.h().isEmpty()) {
                mapJ0 = new LinkedHashMap<>();
            } else {
                mapJ0 = MapsKt.J0(request.h());
            }
            this.f114706e = mapJ0;
            this.f114704c = request.k().m();
        }
    }
}