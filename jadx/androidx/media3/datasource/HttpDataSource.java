package androidx.media3.datasource;

import android.text.TextUtils;
import androidx.camera.camera2.internal.q2;
import androidx.media3.datasource.o;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface HttpDataSource extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final com.google.common.base.k0<String> f49794a = new d0();

    public static final class CleartextNotPermittedException extends HttpDataSourceException {
        @androidx.media3.common.util.h1
        public CleartextNotPermittedException(IOException iOException, v vVar) {
            super("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, vVar, 2007, 1);
        }
    }

    public static class HttpDataSourceException extends DataSourceException {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f49795e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f49796f = 2;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f49797g = 3;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public final v f49798c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f49799d;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        @androidx.media3.common.util.h1
        @Deprecated
        public HttpDataSourceException(v vVar, int i10) {
            this(vVar, 2000, i10);
        }

        private static int b(int i10, int i11) {
            if (i10 == 2000 && i11 == 1) {
                return 2001;
            }
            return i10;
        }

        @androidx.media3.common.util.h1
        public static HttpDataSourceException c(IOException iOException, v vVar, int i10) {
            String message = iOException.getMessage();
            int i11 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !com.google.common.base.c.g(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
            return i11 == 2007 ? new CleartextNotPermittedException(iOException, vVar) : new HttpDataSourceException(iOException, vVar, i11, i10);
        }

        @androidx.media3.common.util.h1
        public HttpDataSourceException(v vVar, int i10, int i11) {
            super(b(i10, i11));
            this.f49798c = vVar;
            this.f49799d = i11;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        public HttpDataSourceException(String str, v vVar, int i10) {
            this(str, vVar, 2000, i10);
        }

        @androidx.media3.common.util.h1
        public HttpDataSourceException(String str, v vVar, int i10, int i11) {
            super(str, b(i10, i11));
            this.f49798c = vVar;
            this.f49799d = i11;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        public HttpDataSourceException(IOException iOException, v vVar, int i10) {
            this(iOException, vVar, 2000, i10);
        }

        @androidx.media3.common.util.h1
        public HttpDataSourceException(IOException iOException, v vVar, int i10, int i11) {
            super(iOException, b(i10, i11));
            this.f49798c = vVar;
            this.f49799d = i11;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        public HttpDataSourceException(String str, IOException iOException, v vVar, int i10) {
            this(str, iOException, vVar, 2000, i10);
        }

        @androidx.media3.common.util.h1
        public HttpDataSourceException(String str, @androidx.annotation.q0 IOException iOException, v vVar, int i10, int i11) {
            super(str, iOException, b(i10, i11));
            this.f49798c = vVar;
            this.f49799d = i11;
        }
    }

    public static final class InvalidContentTypeException extends HttpDataSourceException {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f49800h;

        @androidx.media3.common.util.h1
        public InvalidContentTypeException(String str, v vVar) {
            super(q2.a("Invalid content type: ", str), vVar, 2003, 1);
            this.f49800h = str;
        }
    }

    public static final class InvalidResponseCodeException extends HttpDataSourceException {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f49801h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @androidx.annotation.q0
        public final String f49802i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @androidx.media3.common.util.h1
        public final Map<String, List<String>> f49803j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final byte[] f49804k;

        @androidx.media3.common.util.h1
        public InvalidResponseCodeException(int i10, @androidx.annotation.q0 String str, @androidx.annotation.q0 IOException iOException, Map<String, List<String>> map, v vVar, byte[] bArr) {
            super(android.support.v4.media.a.a("Response code: ", i10), iOException, vVar, 2004, 1);
            this.f49801h = i10;
            this.f49802i = str;
            this.f49803j = map;
            this.f49804k = bArr;
        }
    }

    @androidx.media3.common.util.h1
    public static abstract class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f49805a = new c();

        @Override // androidx.media3.datasource.HttpDataSource.b, androidx.media3.datasource.o.a
        public o a() {
            return c(this.f49805a);
        }

        @Override // androidx.media3.datasource.HttpDataSource.b
        @y5.a
        public final b b(Map<String, String> map) {
            this.f49805a.b(map);
            return this;
        }

        protected abstract HttpDataSource c(c cVar);

        @Override // androidx.media3.datasource.HttpDataSource.b, androidx.media3.datasource.o.a
        public final HttpDataSource a() {
            return c(this.f49805a);
        }
    }

    public interface b extends o.a {
        @Override // androidx.media3.datasource.o.a
        @androidx.media3.common.util.h1
        HttpDataSource a();

        @androidx.media3.common.util.h1
        b b(Map<String, String> map);
    }

    @androidx.media3.common.util.h1
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<String, String> f49806a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private Map<String, String> f49807b;

        public synchronized void a() {
            this.f49807b = null;
            this.f49806a.clear();
        }

        public synchronized void b(Map<String, String> map) {
            this.f49807b = null;
            this.f49806a.clear();
            this.f49806a.putAll(map);
        }

        public synchronized Map<String, String> c() {
            try {
                if (this.f49807b == null) {
                    this.f49807b = Collections.unmodifiableMap(new HashMap(this.f49806a));
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f49807b;
        }

        public synchronized void d(String str) {
            this.f49807b = null;
            this.f49806a.remove(str);
        }

        public synchronized void e(String str, String str2) {
            this.f49807b = null;
            this.f49806a.put(str, str2);
        }

        public synchronized void f(Map<String, String> map) {
            this.f49807b = null;
            this.f49806a.putAll(map);
        }
    }

    static /* synthetic */ boolean m(String str) {
        if (str == null) {
            return false;
        }
        String strG = com.google.common.base.c.g(str);
        if (TextUtils.isEmpty(strG)) {
            return false;
        }
        return ((strG.contains("text") && !strG.contains("text/vtt")) || strG.contains("html") || strG.contains("xml")) ? false : true;
    }

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    long a(v vVar) throws HttpDataSourceException;

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    Map<String, List<String>> b();

    @Override // androidx.media3.datasource.o
    @androidx.media3.common.util.h1
    void close() throws HttpDataSourceException;

    @androidx.media3.common.util.h1
    int f();

    @androidx.media3.common.util.h1
    void i();

    @androidx.media3.common.util.h1
    void l(String str, String str2);

    @Override // androidx.media3.common.b0
    @androidx.media3.common.util.h1
    int read(byte[] bArr, int i10, int i11) throws HttpDataSourceException;

    @androidx.media3.common.util.h1
    void t(String str);
}