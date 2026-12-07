package okhttp3;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import okio.c1;
import okio.m0;

/* JADX INFO: compiled from: RequestBody.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lokhttp3/e0;", "", "<init>", "()V", "Lokhttp3/x;", "b", "()Lokhttp3/x;", "", "a", "()J", "Lokio/m;", "sink", "", "r", "(Lokio/m;)V", "", "p", "()Z", "q", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f114707a = new a();

    /* JADX INFO: compiled from: RequestBody.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0011\u001a\u00020\u0007*\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u0007*\u00020\u00132\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lokhttp3/e0$a;", "", "<init>", "()V", "", "Lokhttp3/x;", "contentType", "Lokhttp3/e0;", "b", "(Ljava/lang/String;Lokhttp3/x;)Lokhttp3/e0;", "Lokio/o;", "i", "(Lokio/o;Lokhttp3/x;)Lokhttp3/e0;", "", "", "offset", "byteCount", "m", "([BLokhttp3/x;II)Lokhttp3/e0;", "Ljava/io/File;", "a", "(Ljava/io/File;Lokhttp3/x;)Lokhttp3/e0;", "content", "d", "(Lokhttp3/x;Ljava/lang/String;)Lokhttp3/e0;", "e", "(Lokhttp3/x;Lokio/o;)Lokhttp3/e0;", "h", "(Lokhttp3/x;[BII)Lokhttp3/e0;", "file", "c", "(Lokhttp3/x;Ljava/io/File;)Lokhttp3/e0;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: okhttp3.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestBody.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"okhttp3/e0$a$a", "Lokhttp3/e0;", "Lokhttp3/x;", "b", "()Lokhttp3/x;", "", "a", "()J", "Lokio/m;", "sink", "", "r", "(Lokio/m;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nRequestBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestBody.kt\nokhttp3/RequestBody$Companion$asRequestBody$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,222:1\n1#2:223\n*E\n"})
        public static final class C1253a extends e0 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x f114708b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ File f114709c;

            C1253a(x xVar, File file) {
                this.f114708b = xVar;
                this.f114709c = file;
            }

            @Override // okhttp3.e0
            public long a() {
                return this.f114709c.length();
            }

            @Override // okhttp3.e0
            @qd.m
            public x b() {
                return this.f114708b;
            }

            @Override // okhttp3.e0
            public void r(@qd.l okio.m sink) throws IOException {
                Intrinsics.p(sink, "sink");
                c1 c1VarT = m0.t(this.f114709c);
                try {
                    sink.o3(c1VarT);
                    c1VarT.close();
                } finally {
                }
            }
        }

        /* JADX INFO: compiled from: RequestBody.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"okhttp3/e0$a$b", "Lokhttp3/e0;", "Lokhttp3/x;", "b", "()Lokhttp3/x;", "", "a", "()J", "Lokio/m;", "sink", "", "r", "(Lokio/m;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class b extends e0 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x f114710b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ okio.o f114711c;

            b(x xVar, okio.o oVar) {
                this.f114710b = xVar;
                this.f114711c = oVar;
            }

            @Override // okhttp3.e0
            public long a() {
                return this.f114711c.s();
            }

            @Override // okhttp3.e0
            @qd.m
            public x b() {
                return this.f114710b;
            }

            @Override // okhttp3.e0
            public void r(@qd.l okio.m sink) throws IOException {
                Intrinsics.p(sink, "sink");
                sink.v2(this.f114711c);
            }
        }

        /* JADX INFO: compiled from: RequestBody.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"okhttp3/e0$a$c", "Lokhttp3/e0;", "Lokhttp3/x;", "b", "()Lokhttp3/x;", "", "a", "()J", "Lokio/m;", "sink", "", "r", "(Lokio/m;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class c extends e0 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x f114712b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f114713c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ byte[] f114714d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f114715e;

            c(x xVar, int i10, byte[] bArr, int i11) {
                this.f114712b = xVar;
                this.f114713c = i10;
                this.f114714d = bArr;
                this.f114715e = i11;
            }

            @Override // okhttp3.e0
            public long a() {
                return this.f114713c;
            }

            @Override // okhttp3.e0
            @qd.m
            public x b() {
                return this.f114712b;
            }

            @Override // okhttp3.e0
            public void r(@qd.l okio.m sink) throws IOException {
                Intrinsics.p(sink, "sink");
                sink.write(this.f114714d, this.f114715e, this.f114713c);
            }
        }

        private a() {
        }

        public static /* synthetic */ e0 n(a aVar, File file, x xVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            return aVar.a(file, xVar);
        }

        public static /* synthetic */ e0 o(a aVar, String str, x xVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            return aVar.b(str, xVar);
        }

        public static /* synthetic */ e0 p(a aVar, x xVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                i10 = 0;
            }
            if ((i12 & 8) != 0) {
                i11 = bArr.length;
            }
            return aVar.h(xVar, bArr, i10, i11);
        }

        public static /* synthetic */ e0 q(a aVar, okio.o oVar, x xVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                xVar = null;
            }
            return aVar.i(oVar, xVar);
        }

        public static /* synthetic */ e0 r(a aVar, byte[] bArr, x xVar, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                xVar = null;
            }
            if ((i12 & 2) != 0) {
                i10 = 0;
            }
            if ((i12 & 4) != 0) {
                i11 = bArr.length;
            }
            return aVar.m(bArr, xVar, i10, i11);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "create")
        public final e0 a(@qd.l File file, @qd.m x xVar) {
            Intrinsics.p(file, "<this>");
            return new C1253a(xVar, file);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "create")
        public final e0 b(@qd.l String str, @qd.m x xVar) {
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
            byte[] bytes = str.getBytes(charset);
            Intrinsics.o(bytes, "this as java.lang.String).getBytes(charset)");
            return m(bytes, xVar, 0, bytes.length);
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'file' argument first to fix Java", replaceWith = @ReplaceWith(expression = "file.asRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.asRequestBody"}))
        @JvmStatic
        @qd.l
        public final e0 c(@qd.m x xVar, @qd.l File file) {
            Intrinsics.p(file, "file");
            return a(file, xVar);
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @JvmStatic
        @qd.l
        public final e0 d(@qd.m x xVar, @qd.l String content) {
            Intrinsics.p(content, "content");
            return b(content, xVar);
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @JvmStatic
        @qd.l
        public final e0 e(@qd.m x xVar, @qd.l okio.o content) {
            Intrinsics.p(content, "content");
            return i(content, xVar);
        }

        @JvmStatic
        @qd.l
        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @JvmOverloads
        public final e0 f(@qd.m x xVar, @qd.l byte[] content) {
            Intrinsics.p(content, "content");
            return p(this, xVar, content, 0, 0, 12, null);
        }

        @JvmStatic
        @qd.l
        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @JvmOverloads
        public final e0 g(@qd.m x xVar, @qd.l byte[] content, int i10) {
            Intrinsics.p(content, "content");
            return p(this, xVar, content, i10, 0, 8, null);
        }

        @JvmStatic
        @qd.l
        @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @JvmOverloads
        public final e0 h(@qd.m x xVar, @qd.l byte[] content, int i10, int i11) {
            Intrinsics.p(content, "content");
            return m(content, xVar, i10, i11);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "create")
        public final e0 i(@qd.l okio.o oVar, @qd.m x xVar) {
            Intrinsics.p(oVar, "<this>");
            return new b(xVar, oVar);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "create")
        @JvmOverloads
        public final e0 j(@qd.l byte[] bArr) {
            Intrinsics.p(bArr, "<this>");
            return r(this, bArr, null, 0, 0, 7, null);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "create")
        @JvmOverloads
        public final e0 k(@qd.l byte[] bArr, @qd.m x xVar) {
            Intrinsics.p(bArr, "<this>");
            return r(this, bArr, xVar, 0, 0, 6, null);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "create")
        @JvmOverloads
        public final e0 l(@qd.l byte[] bArr, @qd.m x xVar, int i10) {
            Intrinsics.p(bArr, "<this>");
            return r(this, bArr, xVar, i10, 0, 4, null);
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "create")
        @JvmOverloads
        public final e0 m(@qd.l byte[] bArr, @qd.m x xVar, int i10, int i11) {
            Intrinsics.p(bArr, "<this>");
            gc.f.n(bArr.length, i10, i11);
            return new c(xVar, i11, bArr, i10);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "create")
    public static final e0 c(@qd.l File file, @qd.m x xVar) {
        return f114707a.a(file, xVar);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "create")
    public static final e0 d(@qd.l String str, @qd.m x xVar) {
        return f114707a.b(str, xVar);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'file' argument first to fix Java", replaceWith = @ReplaceWith(expression = "file.asRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.asRequestBody"}))
    @JvmStatic
    @qd.l
    public static final e0 e(@qd.m x xVar, @qd.l File file) {
        return f114707a.c(xVar, file);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmStatic
    @qd.l
    public static final e0 f(@qd.m x xVar, @qd.l String str) {
        return f114707a.d(xVar, str);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmStatic
    @qd.l
    public static final e0 g(@qd.m x xVar, @qd.l okio.o oVar) {
        return f114707a.e(xVar, oVar);
    }

    @JvmStatic
    @qd.l
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmOverloads
    public static final e0 h(@qd.m x xVar, @qd.l byte[] bArr) {
        return f114707a.f(xVar, bArr);
    }

    @JvmStatic
    @qd.l
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmOverloads
    public static final e0 i(@qd.m x xVar, @qd.l byte[] bArr, int i10) {
        return f114707a.g(xVar, bArr, i10);
    }

    @JvmStatic
    @qd.l
    @Deprecated(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @ReplaceWith(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @JvmOverloads
    public static final e0 j(@qd.m x xVar, @qd.l byte[] bArr, int i10, int i11) {
        return f114707a.h(xVar, bArr, i10, i11);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "create")
    public static final e0 k(@qd.l okio.o oVar, @qd.m x xVar) {
        return f114707a.i(oVar, xVar);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "create")
    @JvmOverloads
    public static final e0 l(@qd.l byte[] bArr) {
        return f114707a.j(bArr);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "create")
    @JvmOverloads
    public static final e0 m(@qd.l byte[] bArr, @qd.m x xVar) {
        return f114707a.k(bArr, xVar);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "create")
    @JvmOverloads
    public static final e0 n(@qd.l byte[] bArr, @qd.m x xVar, int i10) {
        return f114707a.l(bArr, xVar, i10);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "create")
    @JvmOverloads
    public static final e0 o(@qd.l byte[] bArr, @qd.m x xVar, int i10, int i11) {
        return f114707a.m(bArr, xVar, i10, i11);
    }

    public long a() throws IOException {
        return -1L;
    }

    @qd.m
    public abstract x b();

    public boolean p() {
        return false;
    }

    public boolean q() {
        return false;
    }

    public abstract void r(@qd.l okio.m mVar) throws IOException;
}