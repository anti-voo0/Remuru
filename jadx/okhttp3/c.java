package okhttp3;

import androidx.collection.n3;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.text.StringsKt;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.internal.cache.d;
import okhttp3.internal.platform.j;
import okhttp3.u;
import okio.a1;
import okio.c1;
import okio.m0;
import okio.o;
import okio.v0;
import okio.w0;

/* JADX INFO: compiled from: Cache.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010)\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 =2\u00020\u00012\u00020\u0002:\u00042\u0010#HB!\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0018\u00010\fR\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u000f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000f¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\u000f¢\u0006\u0004\b$\u0010\"J\u0013\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%¢\u0006\u0004\b'\u0010(J\r\u0010*\u001a\u00020)¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020)¢\u0006\u0004\b,\u0010+J\r\u0010-\u001a\u00020\u0005¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0005¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020\u000fH\u0016¢\u0006\u0004\b0\u0010\"J\u000f\u00101\u001a\u00020\u000fH\u0016¢\u0006\u0004\b1\u0010\"J\u000f\u00102\u001a\u00020\u0003H\u0007¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\u000f2\u0006\u00105\u001a\u000204H\u0000¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u000fH\u0000¢\u0006\u0004\b8\u0010\"J\r\u00109\u001a\u00020)¢\u0006\u0004\b9\u0010+J\r\u0010:\u001a\u00020)¢\u0006\u0004\b:\u0010+J\r\u0010;\u001a\u00020)¢\u0006\u0004\b;\u0010+R\u001a\u0010?\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010<\u001a\u0004\b=\u0010>R\"\u0010D\u001a\u00020)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010@\u001a\u0004\bA\u0010+\"\u0004\bB\u0010CR\"\u0010G\u001a\u00020)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010@\u001a\u0004\bE\u0010+\"\u0004\bF\u0010CR\u0016\u0010I\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010@R\u0016\u0010J\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010@R\u0016\u0010K\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010@R\u0011\u0010M\u001a\u00020L8F¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0011\u0010\u0004\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\bH\u00103¨\u0006O"}, d2 = {"Lokhttp3/c;", "Ljava/io/Closeable;", "Ljava/io/Flushable;", "Ljava/io/File;", "directory", "", "maxSize", "Lokhttp3/internal/io/a;", "fileSystem", "<init>", "(Ljava/io/File;JLokhttp3/internal/io/a;)V", "(Ljava/io/File;J)V", "Lokhttp3/internal/cache/d$b;", "Lokhttp3/internal/cache/d;", "editor", "", "b", "(Lokhttp3/internal/cache/d$b;)V", "Lokhttp3/d0;", "request", "Lokhttp3/f0;", "f", "(Lokhttp3/d0;)Lokhttp3/f0;", "response", "Lokhttp3/internal/cache/b;", "u", "(Lokhttp3/f0;)Lokhttp3/internal/cache/b;", "v", "(Lokhttp3/d0;)V", "cached", "network", "D", "(Lokhttp3/f0;Lokhttp3/f0;)V", "o", "()V", "c", "e", "", "", "H", "()Ljava/util/Iterator;", "", "K", "()I", "L", "size", "()J", "r", "flush", "close", "a", "()Ljava/io/File;", "Lokhttp3/internal/cache/c;", "cacheStrategy", "C", "(Lokhttp3/internal/cache/c;)V", "A", "t", "k", "x", "Lokhttp3/internal/cache/d;", "g", "()Lokhttp3/internal/cache/d;", "cache", "I", "i", "z", "(I)V", "writeSuccessCount", "h", "y", "writeAbortCount", "d", "networkCount", "hitCount", "requestCount", "", "isClosed", "()Z", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c implements Closeable, Flushable, AutoCloseable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final b f114633g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f114634h = 201105;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f114635i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f114636j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f114637k = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final okhttp3.internal.cache.d f114638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f114639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f114640c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f114641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f114642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f114643f;

    /* JADX INFO: compiled from: Cache.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B'\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lokhttp3/c$a;", "Lokhttp3/g0;", "Lokhttp3/internal/cache/d$d;", "Lokhttp3/internal/cache/d;", "snapshot", "", "contentType", "contentLength", "<init>", "(Lokhttp3/internal/cache/d$d;Ljava/lang/String;Ljava/lang/String;)V", "Lokhttp3/x;", "h", "()Lokhttp3/x;", "", "g", "()J", "Lokio/n;", "source", "()Lokio/n;", "c", "Lokhttp3/internal/cache/d$d;", "y", "()Lokhttp3/internal/cache/d$d;", "d", "Ljava/lang/String;", "e", "f", "Lokio/n;", "bodySource", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a extends g0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final d.C1255d f114644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private final String f114645d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private final String f114646e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final okio.n f114647f;

        /* JADX INFO: renamed from: okhttp3.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Cache.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"okhttp3/c$a$a", "Lokio/y;", "", "close", "()V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C1251a extends okio.y {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f114648b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1251a(c1 c1Var, a aVar) {
                super(c1Var);
                this.f114648b = aVar;
            }

            @Override // okio.y, okio.c1, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.f114648b.y().close();
                super.close();
            }
        }

        public a(@qd.l d.C1255d snapshot, @qd.m String str, @qd.m String str2) {
            Intrinsics.p(snapshot, "snapshot");
            this.f114644c = snapshot;
            this.f114645d = str;
            this.f114646e = str2;
            this.f114647f = m0.e(new C1251a(snapshot.c(1), this));
        }

        @Override // okhttp3.g0
        public long g() {
            String str = this.f114646e;
            if (str != null) {
                return gc.f.j0(str, -1L);
            }
            return -1L;
        }

        @Override // okhttp3.g0
        @qd.m
        public x h() {
            String str = this.f114645d;
            if (str != null) {
                return x.f115666e.d(str);
            }
            return null;
        }

        @Override // okhttp3.g0
        @qd.l
        public okio.n source() {
            return this.f114647f;
        }

        @qd.l
        public final d.C1255d y() {
            return this.f114644c;
        }
    }

    /* JADX INFO: compiled from: Cache.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001e\u001a\u00020\u001b*\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u00020\u0004*\u00020\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010%\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b&\u0010#¨\u0006'"}, d2 = {"Lokhttp3/c$b;", "", "<init>", "()V", "Lokhttp3/u;", "", "", "d", "(Lokhttp3/u;)Ljava/util/Set;", "requestHeaders", "responseHeaders", "e", "(Lokhttp3/u;Lokhttp3/u;)Lokhttp3/u;", "Lokhttp3/v;", "url", "b", "(Lokhttp3/v;)Ljava/lang/String;", "Lokio/n;", "source", "", "c", "(Lokio/n;)I", "Lokhttp3/f0;", "cachedResponse", "cachedRequest", "Lokhttp3/d0;", "newRequest", "", "g", "(Lokhttp3/f0;Lokhttp3/u;Lokhttp3/d0;)Z", "a", "(Lokhttp3/f0;)Z", "f", "(Lokhttp3/f0;)Lokhttp3/u;", "ENTRY_BODY", "I", "ENTRY_COUNT", "ENTRY_METADATA", "VERSION", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cache.kt\nokhttp3/Cache$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,788:1\n2624#2,3:789\n*S KotlinDebug\n*F\n+ 1 Cache.kt\nokhttp3/Cache$Companion\n*L\n729#1:789,3\n*E\n"})
    public static final class b {
        private b() {
        }

        private final Set<String> d(u uVar) {
            int size = uVar.size();
            TreeSet treeSet = null;
            for (int i10 = 0; i10 < size; i10++) {
                if (StringsKt.c2("Vary", uVar.l(i10), true)) {
                    String strS = uVar.s(i10);
                    if (treeSet == null) {
                        StringsKt.i2(StringCompanionObject.f108349a);
                        treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                    }
                    Iterator it = StringsKt.n5(strS, new char[]{','}, false, 0, 6, null).iterator();
                    while (it.hasNext()) {
                        treeSet.add(StringsKt.b6((String) it.next()).toString());
                    }
                }
            }
            return treeSet == null ? EmptySet.f107857a : treeSet;
        }

        private final u e(u uVar, u uVar2) {
            Set<String> setD = d(uVar2);
            if (setD.isEmpty()) {
                return gc.f.f98155b;
            }
            u.a aVar = new u.a();
            int size = uVar.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strL = uVar.l(i10);
                if (setD.contains(strL)) {
                    aVar.b(strL, uVar.s(i10));
                }
            }
            return aVar.i();
        }

        public final boolean a(@qd.l f0 f0Var) {
            Intrinsics.p(f0Var, "<this>");
            return d(f0Var.L()).contains("*");
        }

        @JvmStatic
        @qd.l
        public final String b(@qd.l v url) {
            Intrinsics.p(url, "url");
            return okio.o.f115904d.l(url.toString()).k("MD5").u();
        }

        public final int c(@qd.l okio.n source) throws IOException {
            Intrinsics.p(source, "source");
            try {
                long jH4 = source.h4();
                String strV3 = source.v3();
                if (jH4 >= 0 && jH4 <= n3.f6103c && strV3.length() <= 0) {
                    return (int) jH4;
                }
                throw new IOException("expected an int but was \"" + jH4 + strV3 + '\"');
            } catch (NumberFormatException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        @qd.l
        public final u f(@qd.l f0 f0Var) {
            Intrinsics.p(f0Var, "<this>");
            f0 f0VarQ = f0Var.Q();
            Intrinsics.m(f0VarQ);
            return e(f0VarQ.a0().k(), f0Var.L());
        }

        public final boolean g(@qd.l f0 cachedResponse, @qd.l u cachedRequest, @qd.l d0 newRequest) {
            Intrinsics.p(cachedResponse, "cachedResponse");
            Intrinsics.p(cachedRequest, "cachedRequest");
            Intrinsics.p(newRequest, "newRequest");
            Set<String> setD = d(cachedResponse.L());
            if ((setD instanceof Collection) && setD.isEmpty()) {
                return true;
            }
            for (String str : setD) {
                if (!Intrinsics.g(cachedRequest.t(str), newRequest.j(str))) {
                    return false;
                }
            }
            return true;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Cache.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016\"\u0004\b\u0014\u0010\u0017¨\u0006\u0019"}, d2 = {"Lokhttp3/c$d;", "Lokhttp3/internal/cache/b;", "Lokhttp3/internal/cache/d$b;", "Lokhttp3/internal/cache/d;", "editor", "<init>", "(Lokhttp3/c;Lokhttp3/internal/cache/d$b;)V", "", "abort", "()V", "Lokio/a1;", "a", "()Lokio/a1;", "Lokhttp3/internal/cache/d$b;", "b", "Lokio/a1;", "cacheOut", "c", "body", "", "d", "Z", "()Z", "(Z)V", "done", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private final class d implements okhttp3.internal.cache.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final d.b f114662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final a1 f114663b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final a1 f114664c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f114665d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ c f114666e;

        /* JADX INFO: compiled from: Cache.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"okhttp3/c$d$a", "Lokio/x;", "", "close", "()V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends okio.x {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f114667b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d f114668c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, d dVar, a1 a1Var) {
                super(a1Var);
                this.f114667b = cVar;
                this.f114668c = dVar;
            }

            @Override // okio.x, okio.a1, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                c cVar = this.f114667b;
                d dVar = this.f114668c;
                synchronized (cVar) {
                    if (dVar.c()) {
                        return;
                    }
                    dVar.d(true);
                    cVar.z(cVar.i() + 1);
                    super.close();
                    this.f114668c.f114662a.b();
                }
            }
        }

        public d(@qd.l c cVar, d.b editor) {
            Intrinsics.p(editor, "editor");
            this.f114666e = cVar;
            this.f114662a = editor;
            a1 a1VarF = editor.f(1);
            this.f114663b = a1VarF;
            this.f114664c = new a(cVar, this, a1VarF);
        }

        @Override // okhttp3.internal.cache.b
        @qd.l
        public a1 a() {
            return this.f114664c;
        }

        @Override // okhttp3.internal.cache.b
        public void abort() {
            c cVar = this.f114666e;
            synchronized (cVar) {
                if (this.f114665d) {
                    return;
                }
                this.f114665d = true;
                cVar.y(cVar.h() + 1);
                gc.f.o(this.f114663b);
                try {
                    this.f114662a.a();
                } catch (IOException unused) {
                }
            }
        }

        public final boolean c() {
            return this.f114665d;
        }

        public final void d(boolean z10) {
            this.f114665d = z10;
        }
    }

    /* JADX INFO: compiled from: Cache.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010)\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001e\u0010\u000e\u001a\f\u0012\b\u0012\u00060\u000bR\u00020\f0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"okhttp3/c$e", "", "", "", "hasNext", "()Z", "a", "()Ljava/lang/String;", "", "remove", "()V", "Lokhttp3/internal/cache/d$d;", "Lokhttp3/internal/cache/d;", "Ljava/util/Iterator;", "delegate", "b", "Ljava/lang/String;", "nextUrl", "c", "Z", "canRemove", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cache.kt\nokhttp3/Cache$urls$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,788:1\n1#2:789\n*E\n"})
    public static final class e implements Iterator<String>, KMutableIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Iterator<d.C1255d> f114669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private String f114670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f114671c;

        e(c cVar) {
            this.f114669a = cVar.g().b0();
        }

        @Override // java.util.Iterator
        @qd.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f114670b;
            Intrinsics.m(str);
            this.f114670b = null;
            this.f114671c = true;
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f114670b != null) {
                return true;
            }
            this.f114671c = false;
            while (this.f114669a.hasNext()) {
                try {
                    d.C1255d next = this.f114669a.next();
                    try {
                        continue;
                        this.f114670b = ((w0) m0.e(next.c(0))).a3(Long.MAX_VALUE);
                        CloseableKt.a(next, null);
                        return true;
                    } finally {
                        try {
                            continue;
                        } catch (Throwable th) {
                        }
                    }
                } catch (IOException unused) {
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f114671c) {
                throw new IllegalStateException("remove() before next()");
            }
            this.f114669a.remove();
        }
    }

    public c(@qd.l File directory, long j10, @qd.l okhttp3.internal.io.a fileSystem) {
        Intrinsics.p(directory, "directory");
        Intrinsics.p(fileSystem, "fileSystem");
        this.f114638a = new okhttp3.internal.cache.d(fileSystem, directory, f114634h, 2, j10, okhttp3.internal.concurrent.d.f114953i);
    }

    private final void b(d.b bVar) {
        if (bVar != null) {
            try {
                bVar.a();
            } catch (IOException unused) {
            }
        }
    }

    @JvmStatic
    @qd.l
    public static final String p(@qd.l v vVar) {
        return f114633g.b(vVar);
    }

    public final synchronized void A() {
        this.f114642e++;
    }

    public final synchronized void C(@qd.l okhttp3.internal.cache.c cacheStrategy) {
        try {
            Intrinsics.p(cacheStrategy, "cacheStrategy");
            this.f114643f++;
            if (cacheStrategy.b() != null) {
                this.f114641d++;
            } else if (cacheStrategy.a() != null) {
                this.f114642e++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void D(@qd.l f0 cached, @qd.l f0 network) throws Throwable {
        d.b bVarA;
        Intrinsics.p(cached, "cached");
        Intrinsics.p(network, "network");
        C1252c c1252c = new C1252c(network);
        g0 g0VarT = cached.t();
        Intrinsics.n(g0VarT, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        try {
            bVarA = ((a) g0VarT).y().a();
            if (bVarA == null) {
                return;
            }
            try {
                c1252c.f(bVarA);
                bVarA.b();
            } catch (IOException unused) {
                b(bVarA);
            }
        } catch (IOException unused2) {
            bVarA = null;
        }
    }

    @qd.l
    public final Iterator<String> H() throws IOException {
        return new e(this);
    }

    public final synchronized int K() {
        return this.f114640c;
    }

    public final synchronized int L() {
        return this.f114639b;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "directory", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_directory")
    public final File a() {
        return this.f114638a.y();
    }

    public final void c() throws IOException {
        this.f114638a.o();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f114638a.close();
    }

    @qd.l
    @JvmName(name = "directory")
    public final File d() {
        return this.f114638a.y();
    }

    public final void e() throws IOException {
        this.f114638a.u();
    }

    @qd.m
    public final f0 f(@qd.l d0 request) {
        Intrinsics.p(request, "request");
        try {
            d.C1255d c1255dV = this.f114638a.v(f114633g.b(request.q()));
            if (c1255dV != null) {
                try {
                    C1252c c1252c = new C1252c(c1255dV.c(0));
                    f0 f0VarD = c1252c.d(c1255dV);
                    if (c1252c.b(request, f0VarD)) {
                        return f0VarD;
                    }
                    g0 g0VarT = f0VarD.t();
                    if (g0VarT != null) {
                        gc.f.o(g0VarT);
                        return null;
                    }
                } catch (IOException unused) {
                    gc.f.o(c1255dV);
                }
            }
        } catch (IOException unused2) {
        }
        return null;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.f114638a.flush();
    }

    @qd.l
    public final okhttp3.internal.cache.d g() {
        return this.f114638a;
    }

    public final int h() {
        return this.f114640c;
    }

    public final int i() {
        return this.f114639b;
    }

    public final boolean isClosed() {
        return this.f114638a.isClosed();
    }

    public final synchronized int k() {
        return this.f114642e;
    }

    public final void o() throws IOException {
        this.f114638a.H();
    }

    public final long r() {
        return this.f114638a.C();
    }

    public final long size() throws IOException {
        return this.f114638a.size();
    }

    public final synchronized int t() {
        return this.f114641d;
    }

    @qd.m
    public final okhttp3.internal.cache.b u(@qd.l f0 response) throws Throwable {
        d.b bVarT;
        Intrinsics.p(response, "response");
        String strM = response.a0().m();
        if (okhttp3.internal.http.f.f115080a.a(response.a0().m())) {
            try {
                v(response.a0());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!Intrinsics.g(strM, "GET")) {
            return null;
        }
        b bVar = f114633g;
        if (bVar.a(response)) {
            return null;
        }
        C1252c c1252c = new C1252c(response);
        try {
            bVarT = okhttp3.internal.cache.d.t(this.f114638a, bVar.b(response.a0().q()), 0L, 2, null);
            if (bVarT == null) {
                return null;
            }
            try {
                c1252c.f(bVarT);
                return new d(this, bVarT);
            } catch (IOException unused2) {
                b(bVarT);
                return null;
            }
        } catch (IOException unused3) {
            bVarT = null;
        }
    }

    public final void v(@qd.l d0 request) throws IOException {
        Intrinsics.p(request, "request");
        this.f114638a.T(f114633g.b(request.q()));
    }

    public final synchronized int x() {
        return this.f114643f;
    }

    public final void y(int i10) {
        this.f114640c = i10;
    }

    public final void z(int i10) {
        this.f114639b = i10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(@qd.l File directory, long j10) {
        this(directory, j10, okhttp3.internal.io.a.f115370b);
        Intrinsics.p(directory, "directory");
    }

    /* JADX INFO: renamed from: okhttp3.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Cache.kt */
    @Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\b\u0002\u0018\u0000 B2\u00020\u0001:\u0001$B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00122\n\u0010\u0017\u001a\u00060\u0015R\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00062\n\u0010 \u001a\u00060\u001fR\u00020\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00101R\u0014\u00103\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010+R\u0014\u00105\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010(R\u0016\u00109\u001a\u0004\u0018\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010A\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010@¨\u0006C"}, d2 = {"Lokhttp3/c$c;", "", "Lokio/c1;", "rawSource", "<init>", "(Lokio/c1;)V", "Lokhttp3/f0;", "response", "(Lokhttp3/f0;)V", "Lokio/n;", "source", "", "Ljava/security/cert/Certificate;", "c", "(Lokio/n;)Ljava/util/List;", "Lokio/m;", "sink", "certificates", "", "e", "(Lokio/m;Ljava/util/List;)V", "Lokhttp3/internal/cache/d$b;", "Lokhttp3/internal/cache/d;", "editor", "f", "(Lokhttp3/internal/cache/d$b;)V", "Lokhttp3/d0;", "request", "", "b", "(Lokhttp3/d0;Lokhttp3/f0;)Z", "Lokhttp3/internal/cache/d$d;", "snapshot", "d", "(Lokhttp3/internal/cache/d$d;)Lokhttp3/f0;", "Lokhttp3/v;", "a", "Lokhttp3/v;", "url", "Lokhttp3/u;", "Lokhttp3/u;", "varyHeaders", "", "Ljava/lang/String;", "requestMethod", "Lokhttp3/c0;", "Lokhttp3/c0;", "protocol", "", "I", "code", "message", "g", "responseHeaders", "Lokhttp3/t;", "h", "Lokhttp3/t;", "handshake", "", "i", "J", "sentRequestMillis", "j", "receivedResponseMillis", "()Z", "isHttps", "k", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class C1252c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        public static final a f114649k = new a();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.l
        private static final String f114650l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.l
        private static final String f114651m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final v f114652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final u f114653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final String f114654c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final c0 f114655d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f114656e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final String f114657f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private final u f114658g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private final t f114659h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f114660i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f114661j;

        /* JADX INFO: renamed from: okhttp3.c$c$a */
        /* JADX INFO: compiled from: Cache.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lokhttp3/c$c$a;", "", "<init>", "()V", "", "RECEIVED_MILLIS", "Ljava/lang/String;", "SENT_MILLIS", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        static {
            j.a aVar = okhttp3.internal.platform.j.f115432a;
            aVar.getClass();
            okhttp3.internal.platform.j.f115433b.getClass();
            f114650l = "OkHttp-Sent-Millis";
            aVar.getClass();
            okhttp3.internal.platform.j.f115433b.getClass();
            f114651m = "OkHttp-Received-Millis";
        }

        public C1252c(@qd.l c1 rawSource) throws IOException {
            Intrinsics.p(rawSource, "rawSource");
            try {
                okio.n nVarE = m0.e(rawSource);
                String strA3 = ((w0) nVarE).a3(Long.MAX_VALUE);
                v vVarL = v.f115630k.l(strA3);
                if (vVarL == null) {
                    IOException iOException = new IOException("Cache corruption for ".concat(strA3));
                    okhttp3.internal.platform.j.f115432a.getClass();
                    okhttp3.internal.platform.j.f115433b.m("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.f114652a = vVarL;
                this.f114654c = ((w0) nVarE).a3(Long.MAX_VALUE);
                u.a aVar = new u.a();
                int iC = c.f114633g.c(nVarE);
                for (int i10 = 0; i10 < iC; i10++) {
                    aVar.f(((w0) nVarE).a3(Long.MAX_VALUE));
                }
                this.f114653b = aVar.i();
                okhttp3.internal.http.k kVarB = okhttp3.internal.http.k.f115097d.b(((w0) nVarE).a3(Long.MAX_VALUE));
                this.f114655d = kVarB.f115102a;
                this.f114656e = kVarB.f115103b;
                this.f114657f = kVarB.f115104c;
                u.a aVar2 = new u.a();
                int iC2 = c.f114633g.c(nVarE);
                for (int i11 = 0; i11 < iC2; i11++) {
                    aVar2.f(((w0) nVarE).a3(Long.MAX_VALUE));
                }
                String str = f114650l;
                String strJ = aVar2.j(str);
                String str2 = f114651m;
                String strJ2 = aVar2.j(str2);
                aVar2.l(str);
                aVar2.l(str2);
                this.f114660i = strJ != null ? Long.parseLong(strJ) : 0L;
                this.f114661j = strJ2 != null ? Long.parseLong(strJ2) : 0L;
                this.f114658g = aVar2.i();
                if (a()) {
                    String strA32 = ((w0) nVarE).a3(Long.MAX_VALUE);
                    if (strA32.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strA32 + '\"');
                    }
                    this.f114659h = t.f115619e.c(!((w0) nVarE).c4() ? i0.Companion.a(((w0) nVarE).a3(Long.MAX_VALUE)) : i0.SSL_3_0, i.f114770b.b(((w0) nVarE).a3(Long.MAX_VALUE)), c(nVarE), c(nVarE));
                } else {
                    this.f114659h = null;
                }
                Unit unit = Unit.f107790a;
                rawSource.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.a(rawSource, th);
                    throw th2;
                }
            }
        }

        private final boolean a() {
            return Intrinsics.g(this.f114652a.X(), "https");
        }

        private final List<Certificate> c(okio.n nVar) throws IOException {
            int iC = c.f114633g.c(nVar);
            if (iC == -1) {
                return EmptyList.f107855a;
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(iC);
                for (int i10 = 0; i10 < iC; i10++) {
                    String strV3 = nVar.v3();
                    okio.l lVar = new okio.l();
                    okio.o oVarH = okio.o.f115904d.h(strV3);
                    if (oVarH == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    lVar.k0(oVarH);
                    arrayList.add(certificateFactory.generateCertificate(lVar.r0()));
                }
                return arrayList;
            } catch (CertificateException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        private final void e(okio.m mVar, List<? extends Certificate> list) throws IOException {
            try {
                mVar.s1(list.size()).writeByte(10);
                Iterator<? extends Certificate> it = list.iterator();
                while (it.hasNext()) {
                    byte[] bytes = it.next().getEncoded();
                    o.a aVar = okio.o.f115904d;
                    Intrinsics.o(bytes, "bytes");
                    mVar.i3(o.a.p(aVar, bytes, 0, 0, 3, null).d()).writeByte(10);
                }
            } catch (CertificateEncodingException e10) {
                throw new IOException(e10.getMessage());
            }
        }

        public final boolean b(@qd.l d0 request, @qd.l f0 response) {
            Intrinsics.p(request, "request");
            Intrinsics.p(response, "response");
            return Intrinsics.g(this.f114652a, request.q()) && Intrinsics.g(this.f114654c, request.m()) && c.f114633g.g(response, this.f114653b, request);
        }

        @qd.l
        public final f0 d(@qd.l d.C1255d snapshot) {
            Intrinsics.p(snapshot, "snapshot");
            String strE = this.f114658g.e("Content-Type");
            String strE2 = this.f114658g.e("Content-Length");
            d0.a aVar = new d0.a();
            aVar.D(this.f114652a);
            aVar.p(this.f114654c, null);
            aVar.o(this.f114653b);
            d0 d0VarB = aVar.b();
            f0.a aVar2 = new f0.a();
            aVar2.E(d0VarB);
            aVar2.B(this.f114655d);
            aVar2.g(this.f114656e);
            aVar2.y(this.f114657f);
            aVar2.w(this.f114658g);
            aVar2.b(new a(snapshot, strE, strE2));
            aVar2.u(this.f114659h);
            aVar2.F(this.f114660i);
            aVar2.C(this.f114661j);
            return aVar2.c();
        }

        public final void f(@qd.l d.b editor) throws Throwable {
            Intrinsics.p(editor, "editor");
            okio.m mVarD = m0.d(editor.f(0));
            try {
                v0 v0Var = (v0) mVarD;
                v0Var.i3(this.f114652a.toString()).writeByte(10);
                v0Var.i3(this.f114654c).writeByte(10);
                v0Var.s1(this.f114653b.size());
                v0Var.writeByte(10);
                int size = this.f114653b.size();
                for (int i10 = 0; i10 < size; i10++) {
                    v0Var.i3(this.f114653b.l(i10)).i3(": ").i3(this.f114653b.s(i10)).writeByte(10);
                }
                v0Var.i3(new okhttp3.internal.http.k(this.f114655d, this.f114656e, this.f114657f).toString()).writeByte(10);
                v0Var.s1(this.f114658g.size() + 2);
                v0Var.writeByte(10);
                int size2 = this.f114658g.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    v0Var.i3(this.f114658g.l(i11)).i3(": ").i3(this.f114658g.s(i11)).writeByte(10);
                }
                v0Var.i3(f114650l).i3(": ").s1(this.f114660i).writeByte(10);
                v0Var.i3(f114651m).i3(": ").s1(this.f114661j).writeByte(10);
                if (a()) {
                    v0Var.writeByte(10);
                    t tVar = this.f114659h;
                    Intrinsics.m(tVar);
                    v0Var.i3(tVar.g().e()).writeByte(10);
                    e(mVarD, this.f114659h.m());
                    e(mVarD, this.f114659h.k());
                    v0Var.i3(this.f114659h.o().d()).writeByte(10);
                }
                Unit unit = Unit.f107790a;
                v0Var.close();
            } finally {
            }
        }

        public C1252c(@qd.l f0 response) {
            Intrinsics.p(response, "response");
            this.f114652a = response.a0().q();
            this.f114653b = c.f114633g.f(response);
            this.f114654c = response.a0().m();
            this.f114655d = response.W();
            this.f114656e = response.y();
            this.f114657f = response.P();
            this.f114658g = response.L();
            this.f114659h = response.A();
            this.f114660i = response.b0();
            this.f114661j = response.Z();
        }
    }
}