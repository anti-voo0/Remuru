package okhttp3;

import androidx.collection.n3;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: ResponseBody.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u001f2\u00020\u0001:\u0002\u0017\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u0006H\u0082\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H&¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010\u0003R\u0018\u0010*\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010)¨\u0006+"}, d2 = {"Lokhttp3/g0;", "Ljava/io/Closeable;", "<init>", "()V", "", "T", "Lkotlin/Function1;", "Lokio/n;", "consumer", "", "sizeMapper", "f", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Ljava/nio/charset/Charset;", "e", "()Ljava/nio/charset/Charset;", "Lokhttp3/x;", "h", "()Lokhttp3/x;", "", "g", "()J", "Ljava/io/InputStream;", "a", "()Ljava/io/InputStream;", "source", "()Lokio/n;", "", "c", "()[B", "Lokio/o;", "b", "()Lokio/o;", "Ljava/io/Reader;", "d", "()Ljava/io/Reader;", "", "x", "()Ljava/lang/String;", "", "close", "Ljava/io/Reader;", "reader", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResponseBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResponseBody.kt\nokhttp3/ResponseBody\n*L\n1#1,321:1\n140#1,11:322\n140#1,11:333\n*S KotlinDebug\n*F\n+ 1 ResponseBody.kt\nokhttp3/ResponseBody\n*L\n124#1:322,11\n134#1:333,11\n*E\n"})
public abstract class g0 implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final b f114754b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private Reader f114755a;

    /* JADX INFO: compiled from: ResponseBody.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lokhttp3/g0$a;", "Ljava/io/Reader;", "Lokio/n;", "source", "Ljava/nio/charset/Charset;", "charset", "<init>", "(Lokio/n;Ljava/nio/charset/Charset;)V", "", "cbuf", "", "off", "len", "read", "([CII)I", "", "close", "()V", "a", "Lokio/n;", "b", "Ljava/nio/charset/Charset;", "", "c", "Z", "closed", "d", "Ljava/io/Reader;", "delegate", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nResponseBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResponseBody.kt\nokhttp3/ResponseBody$BomAwareReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n1#2:322\n*E\n"})
    public static final class a extends Reader implements AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final okio.n f114756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Charset f114757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f114758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private Reader f114759d;

        public a(@qd.l okio.n source, @qd.l Charset charset) {
            Intrinsics.p(source, "source");
            Intrinsics.p(charset, "charset");
            this.f114756a = source;
            this.f114757b = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Unit unit;
            this.f114758c = true;
            Reader reader = this.f114759d;
            if (reader != null) {
                reader.close();
                unit = Unit.f107790a;
            } else {
                unit = null;
            }
            if (unit == null) {
                this.f114756a.close();
            }
        }

        @Override // java.io.Reader
        public int read(@qd.l char[] cbuf, int i10, int i11) throws IOException {
            Intrinsics.p(cbuf, "cbuf");
            if (this.f114758c) {
                throw new IOException("Stream closed");
            }
            Reader inputStreamReader = this.f114759d;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.f114756a.r0(), gc.f.T(this.f114756a, this.f114757b));
                this.f114759d = inputStreamReader;
            }
            return inputStreamReader.read(cbuf, i10, i11);
        }
    }

    /* JADX INFO: compiled from: ResponseBody.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u0007*\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u0007*\u00020\u00102\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001c\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lokhttp3/g0$b;", "", "<init>", "()V", "", "Lokhttp3/x;", "contentType", "Lokhttp3/g0;", "a", "(Ljava/lang/String;Lokhttp3/x;)Lokhttp3/g0;", "", "h", "([BLokhttp3/x;)Lokhttp3/g0;", "Lokio/o;", "g", "(Lokio/o;Lokhttp3/x;)Lokhttp3/g0;", "Lokio/n;", "", "contentLength", "f", "(Lokio/n;Lokhttp3/x;J)Lokhttp3/g0;", "content", "c", "(Lokhttp3/x;Ljava/lang/String;)Lokhttp3/g0;", "e", "(Lokhttp3/x;[B)Lokhttp3/g0;", "d", "(Lokhttp3/x;Lokio/o;)Lokhttp3/g0;", "b", "(Lokhttp3/x;JLokio/n;)Lokhttp3/g0;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: compiled from: ResponseBody.kt */
        @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"okhttp3/g0$b$a", "Lokhttp3/g0;", "Lokhttp3/x;", "h", "()Lokhttp3/x;", "", "g", "()J", "Lokio/n;", "source", "()Lokio/n;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends g0 {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x f114760c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ long f114761d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ okio.n f114762e;

            a(x xVar, long j10, okio.n nVar) {
                this.f114760c = xVar;
                this.f114761d = j10;
                this.f114762e = nVar;
            }

            @Override // okhttp3.g0
            public long g() {
                return this.f114761d;
            }

            @Override // okhttp3.g0
            @qd.m
            public x h() {
                return this.f114760c;
            }

            @Override // okhttp3.g0
            @qd.l
            public okio.n source() {
                return this.f114762e;
            }
        }

        private b() {
        }

        public static /* synthetic */ g0 i(b bVar, String str, x xVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            return bVar.a(str, xVar);
        }

        public static /* synthetic */ g0 j(b bVar, okio.n nVar, x xVar, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            if ((i10 & 2) != 0) {
                j10 = -1;
            }
            return bVar.f(nVar, xVar, j10);
        }

        public static /* synthetic */ g0 k(b bVar, okio.o oVar, x xVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            return bVar.g(oVar, xVar);
        }

        public static /* synthetic */ g0 l(b bVar, byte[] bArr, x xVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            return bVar.h(bArr, xVar);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "create")
        public final g0 a(@qd.l String str, @qd.m x xVar) {
            Intrinsics.p(str, "<this>");
            Charset charset = Charsets.f108688b;
            if (xVar != null) {
                Charset charsetG = x.g(xVar, null, 1, null);
                if (charsetG == null) {
                    xVar = x.f115666e.d(xVar + "; charset=utf-8");
                } else {
                    charset = charsetG;
                }
            }
            okio.l lVar = new okio.l();
            lVar.S0(str, charset);
            return f(lVar, xVar, lVar.size());
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.asResponseBody(contentType, contentLength)", imports = {"okhttp3.ResponseBody.Companion.asResponseBody"}))
        @JvmStatic
        @qd.l
        public final g0 b(@qd.m x xVar, long j10, @qd.l okio.n content) {
            Intrinsics.p(content, "content");
            return f(content, xVar, j10);
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
        @JvmStatic
        @qd.l
        public final g0 c(@qd.m x xVar, @qd.l String content) {
            Intrinsics.p(content, "content");
            return a(content, xVar);
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
        @JvmStatic
        @qd.l
        public final g0 d(@qd.m x xVar, @qd.l okio.o content) {
            Intrinsics.p(content, "content");
            return g(content, xVar);
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
        @JvmStatic
        @qd.l
        public final g0 e(@qd.m x xVar, @qd.l byte[] content) {
            Intrinsics.p(content, "content");
            return h(content, xVar);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "create")
        public final g0 f(@qd.l okio.n nVar, @qd.m x xVar, long j10) {
            Intrinsics.p(nVar, "<this>");
            return new a(xVar, j10, nVar);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "create")
        public final g0 g(@qd.l okio.o oVar, @qd.m x xVar) {
            Intrinsics.p(oVar, "<this>");
            okio.l lVar = new okio.l();
            lVar.k0(oVar);
            return f(lVar, xVar, oVar.s());
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "create")
        public final g0 h(@qd.l byte[] bArr, @qd.m x xVar) {
            Intrinsics.p(bArr, "<this>");
            okio.l lVar = new okio.l();
            lVar.n0(bArr);
            return f(lVar, xVar, bArr.length);
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private final Charset e() {
        Charset charsetF;
        x xVarH = h();
        return (xVarH == null || (charsetF = xVarH.f(Charsets.f108688b)) == null) ? Charsets.f108688b : charsetF;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [T, java.lang.Object] */
    private final <T> T f(Function1<? super okio.n, ? extends T> function1, Function1<? super T, Integer> function12) throws IOException {
        long jG = g();
        if (jG > n3.f6103c) {
            throw new IOException(androidx.camera.camera2.internal.u.a("Cannot buffer entire body for content length: ", jG));
        }
        okio.n nVarSource = source();
        try {
            T tInvoke = function1.invoke(nVarSource);
            CloseableKt.a(nVarSource, null);
            int iIntValue = function12.invoke(tInvoke).intValue();
            if (jG == -1 || jG == iIntValue) {
                return tInvoke;
            }
            throw new IOException("Content-Length (" + jG + ") and stream length (" + iIntValue + ") disagree");
        } finally {
        }
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "create")
    public static final g0 i(@qd.l String str, @qd.m x xVar) {
        return f114754b.a(str, xVar);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.asResponseBody(contentType, contentLength)", imports = {"okhttp3.ResponseBody.Companion.asResponseBody"}))
    @JvmStatic
    @qd.l
    public static final g0 k(@qd.m x xVar, long j10, @qd.l okio.n nVar) {
        return f114754b.b(xVar, j10, nVar);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    @JvmStatic
    @qd.l
    public static final g0 o(@qd.m x xVar, @qd.l String str) {
        return f114754b.c(xVar, str);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    @JvmStatic
    @qd.l
    public static final g0 p(@qd.m x xVar, @qd.l okio.o oVar) {
        return f114754b.d(xVar, oVar);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    @JvmStatic
    @qd.l
    public static final g0 r(@qd.m x xVar, @qd.l byte[] bArr) {
        return f114754b.e(xVar, bArr);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "create")
    public static final g0 t(@qd.l okio.n nVar, @qd.m x xVar, long j10) {
        return f114754b.f(nVar, xVar, j10);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "create")
    public static final g0 u(@qd.l okio.o oVar, @qd.m x xVar) {
        return f114754b.g(oVar, xVar);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "create")
    public static final g0 v(@qd.l byte[] bArr, @qd.m x xVar) {
        return f114754b.h(bArr, xVar);
    }

    @qd.l
    public final InputStream a() {
        return source().r0();
    }

    @qd.l
    public final okio.o b() throws IOException {
        long jG = g();
        if (jG > n3.f6103c) {
            throw new IOException(androidx.camera.camera2.internal.u.a("Cannot buffer entire body for content length: ", jG));
        }
        okio.n nVarSource = source();
        try {
            okio.o oVarJ2 = nVarSource.j2();
            CloseableKt.a(nVarSource, null);
            int iS = oVarJ2.s();
            if (jG == -1 || jG == iS) {
                return oVarJ2;
            }
            throw new IOException("Content-Length (" + jG + ") and stream length (" + iS + ") disagree");
        } finally {
        }
    }

    @qd.l
    public final byte[] c() throws IOException {
        long jG = g();
        if (jG > n3.f6103c) {
            throw new IOException(androidx.camera.camera2.internal.u.a("Cannot buffer entire body for content length: ", jG));
        }
        okio.n nVarSource = source();
        try {
            byte[] bArrL1 = nVarSource.L1();
            nVarSource.close();
            int length = bArrL1.length;
            if (jG == -1 || jG == length) {
                return bArrL1;
            }
            throw new IOException("Content-Length (" + jG + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        gc.f.o(source());
    }

    @qd.l
    public final Reader d() {
        Reader reader = this.f114755a;
        if (reader != null) {
            return reader;
        }
        a aVar = new a(source(), e());
        this.f114755a = aVar;
        return aVar;
    }

    public abstract long g();

    @qd.m
    public abstract x h();

    @qd.l
    public abstract okio.n source();

    @qd.l
    public final String x() throws IOException {
        okio.n nVarSource = source();
        try {
            String strC2 = nVarSource.c2(gc.f.T(nVarSource, e()));
            nVarSource.close();
            return strC2;
        } finally {
        }
    }
}