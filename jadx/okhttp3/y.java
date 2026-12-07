package okhttp3;

import androidx.navigation.o0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.e0;
import okhttp3.u;
import okhttp3.x;

/* JADX INFO: compiled from: MultipartBody.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0014\u0018\u0000 52\u00020\u0001:\u0003 \u0016&B'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0017R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001fR\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010'R\u0016\u00100\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0011\u00102\u001a\u00020\u00198G¢\u0006\u0006\u001a\u0004\b1\u0010\u001bR\u0011\u00104\u001a\u00020\u00128G¢\u0006\u0006\u001a\u0004\b3\u0010\u001d¨\u00066"}, d2 = {"Lokhttp3/y;", "Lokhttp3/e0;", "Lokio/o;", "boundaryByteString", "Lokhttp3/x;", "type", "", "Lokhttp3/y$c;", "parts", "<init>", "(Lokio/o;Lokhttp3/x;Ljava/util/List;)V", "Lokio/m;", "sink", "", "countBytes", "", "B", "(Lokio/m;Z)J", "", "index", "x", "(I)Lokhttp3/y$c;", "b", "()Lokhttp3/x;", "v", "", "s", "()Ljava/lang/String;", "u", "()I", "t", "()Ljava/util/List;", "a", "()J", "", "r", "(Lokio/m;)V", "Lokio/o;", "c", "Lokhttp3/x;", "A", "d", "Ljava/util/List;", "y", "e", "contentType", "f", "J", "contentLength", "w", "boundary", "z", "size", "g", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class y extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final b f115675g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final x f115676h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final x f115677i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final x f115678j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final x f115679k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final x f115680l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final byte[] f115681m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final byte[] f115682n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final byte[] f115683o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final okio.o f115684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final x f115685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<c> f115686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final x f115687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f115688f;

    /* JADX INFO: compiled from: MultipartBody.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$¨\u0006&"}, d2 = {"Lokhttp3/y$a;", "", "", "boundary", "<init>", "(Ljava/lang/String;)V", "Lokhttp3/x;", "type", "g", "(Lokhttp3/x;)Lokhttp3/y$a;", "Lokhttp3/e0;", "body", "e", "(Lokhttp3/e0;)Lokhttp3/y$a;", "Lokhttp3/u;", "headers", "c", "(Lokhttp3/u;Lokhttp3/e0;)Lokhttp3/y$a;", "name", "value", "a", "(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/y$a;", "filename", "b", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/e0;)Lokhttp3/y$a;", "Lokhttp3/y$c;", "part", "d", "(Lokhttp3/y$c;)Lokhttp3/y$a;", "Lokhttp3/y;", "f", "()Lokhttp3/y;", "Lokio/o;", "Lokio/o;", "Lokhttp3/x;", "", "Ljava/util/List;", "parts", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMultipartBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartBody.kt\nokhttp3/MultipartBody$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final okio.o f115689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private x f115690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final List<c> f115691c;

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @qd.l
        public final a a(@qd.l String name, @qd.l String value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            d(c.f115692c.c(name, value));
            return this;
        }

        @qd.l
        public final a b(@qd.l String name, @qd.m String str, @qd.l e0 body) {
            Intrinsics.p(name, "name");
            Intrinsics.p(body, "body");
            d(c.f115692c.d(name, str, body));
            return this;
        }

        @qd.l
        public final a c(@qd.m u uVar, @qd.l e0 body) {
            Intrinsics.p(body, "body");
            d(c.f115692c.a(uVar, body));
            return this;
        }

        @qd.l
        public final a d(@qd.l c part) {
            Intrinsics.p(part, "part");
            this.f115691c.add(part);
            return this;
        }

        @qd.l
        public final a e(@qd.l e0 body) {
            Intrinsics.p(body, "body");
            c.a aVar = c.f115692c;
            aVar.getClass();
            d(aVar.a(null, body));
            return this;
        }

        @qd.l
        public final y f() {
            if (this.f115691c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new y(this.f115689a, this.f115690b, gc.f.h0(this.f115691c));
        }

        @qd.l
        public final a g(@qd.l x type) {
            Intrinsics.p(type, "type");
            if (Intrinsics.g(type.l(), "multipart")) {
                this.f115690b = type;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }

        @JvmOverloads
        public a(@qd.l String boundary) {
            Intrinsics.p(boundary, "boundary");
            this.f115689a = okio.o.f115904d.l(boundary);
            this.f115690b = y.f115676h;
            this.f115691c = new ArrayList();
        }

        public /* synthetic */ a(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? o0.a("randomUUID().toString()") : str);
        }
    }

    /* JADX INFO: compiled from: MultipartBody.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b*\u00060\u0004j\u0002`\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\r¨\u0006\u0017"}, d2 = {"Lokhttp3/y$b;", "", "<init>", "()V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "", "key", "", "a", "(Ljava/lang/StringBuilder;Ljava/lang/String;)V", "Lokhttp3/x;", "ALTERNATIVE", "Lokhttp3/x;", "", "COLONSPACE", "[B", "CRLF", "DASHDASH", "DIGEST", "FORM", "MIXED", "PARALLEL", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public final void a(@qd.l StringBuilder sb2, @qd.l String key) {
            Intrinsics.p(sb2, "<this>");
            Intrinsics.p(key, "key");
            sb2.append('\"');
            int length = key.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = key.charAt(i10);
                if (cCharAt == '\n') {
                    sb2.append("%0A");
                } else if (cCharAt == '\r') {
                    sb2.append("%0D");
                } else if (cCharAt == '\"') {
                    sb2.append("%22");
                } else {
                    sb2.append(cCharAt);
                }
            }
            sb2.append('\"');
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: MultipartBody.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u000f2\u00020\u0001:\u0001\nB\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\b\u0010\u000e\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lokhttp3/y$c;", "", "Lokhttp3/u;", "headers", "Lokhttp3/e0;", "body", "<init>", "(Lokhttp3/u;Lokhttp3/e0;)V", "b", "()Lokhttp3/u;", "a", "()Lokhttp3/e0;", "Lokhttp3/u;", "h", "Lokhttp3/e0;", "c", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        public static final a f115692c = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private final u f115693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final e0 f115694b;

        /* JADX INFO: compiled from: MultipartBody.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lokhttp3/y$c$a;", "", "<init>", "()V", "Lokhttp3/e0;", "body", "Lokhttp3/y$c;", "b", "(Lokhttp3/e0;)Lokhttp3/y$c;", "Lokhttp3/u;", "headers", "a", "(Lokhttp3/u;Lokhttp3/e0;)Lokhttp3/y$c;", "", "name", "value", "c", "(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/y$c;", "filename", "d", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/e0;)Lokhttp3/y$c;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nMultipartBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartBody.kt\nokhttp3/MultipartBody$Part$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n"})
        public static final class a {
            private a() {
            }

            @JvmStatic
            @qd.l
            public final c a(@qd.m u uVar, @qd.l e0 body) {
                Intrinsics.p(body, "body");
                DefaultConstructorMarker defaultConstructorMarker = null;
                if ((uVar != null ? uVar.e("Content-Type") : null) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((uVar != null ? uVar.e("Content-Length") : null) == null) {
                    return new c(uVar, body, defaultConstructorMarker);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            @JvmStatic
            @qd.l
            public final c b(@qd.l e0 body) {
                Intrinsics.p(body, "body");
                return a(null, body);
            }

            @JvmStatic
            @qd.l
            public final c c(@qd.l String name, @qd.l String value) {
                Intrinsics.p(name, "name");
                Intrinsics.p(value, "value");
                return d(name, null, e0.a.o(e0.f114707a, value, null, 1, null));
            }

            @JvmStatic
            @qd.l
            public final c d(@qd.l String name, @qd.m String str, @qd.l e0 body) {
                Intrinsics.p(name, "name");
                Intrinsics.p(body, "body");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("form-data; name=");
                b bVar = y.f115675g;
                bVar.a(sb2, name);
                if (str != null) {
                    sb2.append("; filename=");
                    bVar.a(sb2, str);
                }
                String string = sb2.toString();
                Intrinsics.o(string, "StringBuilder().apply(builderAction).toString()");
                u.a aVar = new u.a();
                aVar.h("Content-Disposition", string);
                return a(aVar.i(), body);
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public /* synthetic */ c(u uVar, e0 e0Var, DefaultConstructorMarker defaultConstructorMarker) {
            this(uVar, e0Var);
        }

        @JvmStatic
        @qd.l
        public static final c d(@qd.m u uVar, @qd.l e0 e0Var) {
            return f115692c.a(uVar, e0Var);
        }

        @JvmStatic
        @qd.l
        public static final c e(@qd.l e0 e0Var) {
            return f115692c.b(e0Var);
        }

        @JvmStatic
        @qd.l
        public static final c f(@qd.l String str, @qd.l String str2) {
            return f115692c.c(str, str2);
        }

        @JvmStatic
        @qd.l
        public static final c g(@qd.l String str, @qd.m String str2, @qd.l e0 e0Var) {
            return f115692c.d(str, str2, e0Var);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "body", imports = {}))
        @qd.l
        @JvmName(name = "-deprecated_body")
        public final e0 a() {
            return this.f115694b;
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "headers", imports = {}))
        @qd.m
        @JvmName(name = "-deprecated_headers")
        public final u b() {
            return this.f115693a;
        }

        @qd.l
        @JvmName(name = "body")
        public final e0 c() {
            return this.f115694b;
        }

        @qd.m
        @JvmName(name = "headers")
        public final u h() {
            return this.f115693a;
        }

        private c(u uVar, e0 e0Var) {
            this.f115693a = uVar;
            this.f115694b = e0Var;
        }
    }

    static {
        x.a aVar = x.f115666e;
        f115676h = aVar.c("multipart/mixed");
        f115677i = aVar.c("multipart/alternative");
        f115678j = aVar.c("multipart/digest");
        f115679k = aVar.c("multipart/parallel");
        f115680l = aVar.c("multipart/form-data");
        f115681m = new byte[]{58, 32};
        f115682n = new byte[]{13, 10};
        f115683o = new byte[]{45, 45};
    }

    public y(@qd.l okio.o boundaryByteString, @qd.l x type, @qd.l List<c> parts) {
        Intrinsics.p(boundaryByteString, "boundaryByteString");
        Intrinsics.p(type, "type");
        Intrinsics.p(parts, "parts");
        this.f115684b = boundaryByteString;
        this.f115685c = type;
        this.f115686d = parts;
        this.f115687e = x.f115666e.c(type + "; boundary=" + boundaryByteString.s0());
        this.f115688f = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long B(okio.m mVar, boolean z10) throws IOException {
        okio.l lVar;
        if (z10) {
            mVar = new okio.l();
            lVar = mVar;
        } else {
            lVar = 0;
        }
        int size = this.f115686d.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = this.f115686d.get(i10);
            u uVarH = cVar.h();
            e0 e0VarC = cVar.c();
            Intrinsics.m(mVar);
            mVar.write(f115683o);
            mVar.v2(this.f115684b);
            mVar.write(f115682n);
            if (uVarH != null) {
                int size2 = uVarH.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    mVar.i3(uVarH.l(i11)).write(f115681m).i3(uVarH.s(i11)).write(f115682n);
                }
            }
            x xVarB = e0VarC.b();
            if (xVarB != null) {
                mVar.i3("Content-Type: ").i3(xVarB.toString()).write(f115682n);
            }
            long jA = e0VarC.a();
            if (jA != -1) {
                mVar.i3("Content-Length: ").s1(jA).write(f115682n);
            } else if (z10) {
                Intrinsics.m(lVar);
                lVar.c();
                return -1L;
            }
            byte[] bArr = f115682n;
            mVar.write(bArr);
            if (z10) {
                j10 += jA;
            } else {
                e0VarC.r(mVar);
            }
            mVar.write(bArr);
        }
        Intrinsics.m(mVar);
        byte[] bArr2 = f115683o;
        mVar.write(bArr2);
        mVar.v2(this.f115684b);
        mVar.write(bArr2);
        mVar.write(f115682n);
        if (!z10) {
            return j10;
        }
        Intrinsics.m(lVar);
        long size3 = lVar.size() + j10;
        lVar.c();
        return size3;
    }

    @qd.l
    @JvmName(name = "type")
    public final x A() {
        return this.f115685c;
    }

    @Override // okhttp3.e0
    public long a() throws IOException {
        long j10 = this.f115688f;
        if (j10 != -1) {
            return j10;
        }
        long jB = B(null, true);
        this.f115688f = jB;
        return jB;
    }

    @Override // okhttp3.e0
    @qd.l
    public x b() {
        return this.f115687e;
    }

    @Override // okhttp3.e0
    public void r(@qd.l okio.m sink) throws IOException {
        Intrinsics.p(sink, "sink");
        B(sink, false);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "boundary", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_boundary")
    public final String s() {
        return this.f115684b.s0();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "parts", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_parts")
    public final List<c> t() {
        return this.f115686d;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}))
    @JvmName(name = "-deprecated_size")
    public final int u() {
        return this.f115686d.size();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "type", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_type")
    public final x v() {
        return this.f115685c;
    }

    @qd.l
    @JvmName(name = "boundary")
    public final String w() {
        return this.f115684b.s0();
    }

    @qd.l
    public final c x(int i10) {
        return this.f115686d.get(i10);
    }

    @qd.l
    @JvmName(name = "parts")
    public final List<c> y() {
        return this.f115686d;
    }

    @JvmName(name = "size")
    public final int z() {
        return this.f115686d.size();
    }
}