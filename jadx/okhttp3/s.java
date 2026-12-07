package okhttp3;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.v;

/* JADX INFO: compiled from: FormBody.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 $2\u00020\u0001:\u0002\u001b\u0019B%\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0011\u0010#\u001a\u00020\u000f8G¢\u0006\u0006\u001a\u0004\b\"\u0010\u0011¨\u0006%"}, d2 = {"Lokhttp3/s;", "Lokhttp3/e0;", "", "", "encodedNames", "encodedValues", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Lokio/m;", "sink", "", "countBytes", "", "y", "(Lokio/m;Z)J", "", "s", "()I", "index", "t", "(I)Ljava/lang/String;", "v", "u", "x", "Lokhttp3/x;", "b", "()Lokhttp3/x;", "a", "()J", "", "r", "(Lokio/m;)V", "Ljava/util/List;", "c", "w", "size", "d", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class s extends e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final b f115612d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final x f115613e = x.f115666e.c("application/x-www-form-urlencoded");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<String> f115614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<String> f115615c;

    /* JADX INFO: compiled from: FormBody.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0014"}, d2 = {"Lokhttp3/s$a;", "", "Ljava/nio/charset/Charset;", "charset", "<init>", "(Ljava/nio/charset/Charset;)V", "", "name", "value", "a", "(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/s$a;", "b", "Lokhttp3/s;", "c", "()Lokhttp3/s;", "Ljava/nio/charset/Charset;", "", "Ljava/util/List;", "names", "values", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private final Charset f115616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final List<String> f115617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final List<String> f115618c;

        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @qd.l
        public final a a(@qd.l String name, @qd.l String value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            List<String> list = this.f115617b;
            v.b bVar = v.f115630k;
            list.add(v.b.f(bVar, name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.f115616a, 91, null));
            this.f115618c.add(v.b.f(bVar, value, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.f115616a, 91, null));
            return this;
        }

        @qd.l
        public final a b(@qd.l String name, @qd.l String value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            List<String> list = this.f115617b;
            v.b bVar = v.f115630k;
            list.add(v.b.f(bVar, name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.f115616a, 83, null));
            this.f115618c.add(v.b.f(bVar, value, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.f115616a, 83, null));
            return this;
        }

        @qd.l
        public final s c() {
            return new s(this.f115617b, this.f115618c);
        }

        @JvmOverloads
        public a(@qd.m Charset charset) {
            this.f115616a = charset;
            this.f115617b = new ArrayList();
            this.f115618c = new ArrayList();
        }

        public /* synthetic */ a(Charset charset, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : charset);
        }
    }

    /* JADX INFO: compiled from: FormBody.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/s$b;", "", "<init>", "()V", "Lokhttp3/x;", "CONTENT_TYPE", "Lokhttp3/x;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public s(@qd.l List<String> encodedNames, @qd.l List<String> encodedValues) {
        Intrinsics.p(encodedNames, "encodedNames");
        Intrinsics.p(encodedValues, "encodedValues");
        this.f115614b = gc.f.h0(encodedNames);
        this.f115615c = gc.f.h0(encodedValues);
    }

    private final long y(okio.m mVar, boolean z10) {
        okio.l buffer;
        if (z10) {
            buffer = new okio.l();
        } else {
            Intrinsics.m(mVar);
            buffer = mVar.getBuffer();
        }
        int size = this.f115614b.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                buffer.p0(38);
            }
            buffer.h1(this.f115614b.get(i10));
            buffer.p0(61);
            buffer.h1(this.f115615c.get(i10));
        }
        if (!z10) {
            return 0L;
        }
        long size2 = buffer.size();
        buffer.c();
        return size2;
    }

    @Override // okhttp3.e0
    public long a() {
        return y(null, true);
    }

    @Override // okhttp3.e0
    @qd.l
    public x b() {
        return f115613e;
    }

    @Override // okhttp3.e0
    public void r(@qd.l okio.m sink) throws IOException {
        Intrinsics.p(sink, "sink");
        y(sink, false);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}))
    @JvmName(name = "-deprecated_size")
    public final int s() {
        return this.f115614b.size();
    }

    @qd.l
    public final String t(int i10) {
        return this.f115614b.get(i10);
    }

    @qd.l
    public final String u(int i10) {
        return this.f115615c.get(i10);
    }

    @qd.l
    public final String v(int i10) {
        return v.b.n(v.f115630k, t(i10), 0, 0, true, 3, null);
    }

    @JvmName(name = "size")
    public final int w() {
        return this.f115614b.size();
    }

    @qd.l
    public final String x(int i10) {
        return v.b.n(v.f115630k, u(i10), 0, 0, true, 3, null);
    }
}