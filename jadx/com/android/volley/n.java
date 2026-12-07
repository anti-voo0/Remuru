package com.android.volley;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.b0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.q2;
import com.android.volley.e;
import com.android.volley.q;
import com.android.volley.t;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.Map;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class n<T> implements Comparable<n<T>> {
    private static final String DEFAULT_PARAMS_ENCODING = "UTF-8";

    @q0
    private e.a mCacheEntry;

    @b0("mLock")
    private boolean mCanceled;
    private final int mDefaultTrafficStatsTag;

    @q0
    @b0("mLock")
    private q.a mErrorListener;
    private final t.a mEventLog;
    private final Object mLock;
    private final int mMethod;

    @b0("mLock")
    private c mRequestCompleteListener;
    private o mRequestQueue;

    @b0("mLock")
    private boolean mResponseDelivered;
    private s mRetryPolicy;
    private Integer mSequence;
    private boolean mShouldCache;
    private boolean mShouldRetryConnectionErrors;
    private boolean mShouldRetryServerErrors;
    private Object mTag;
    private final String mUrl;

    /* JADX INFO: compiled from: Request.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f72579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f72580b;

        a(String str, long j10) {
            this.f72579a = str;
            this.f72580b = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.mEventLog.a(this.f72579a, this.f72580b);
            n.this.mEventLog.b(n.this.toString());
        }
    }

    /* JADX INFO: compiled from: Request.java */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f72582a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f72583b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f72584c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f72585d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f72586e = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f72587f = 4;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final int f72588g = 5;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f72589h = 6;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f72590i = 7;
    }

    /* JADX INFO: compiled from: Request.java */
    interface c {
        void a(n<?> nVar);

        void b(n<?> nVar, q<?> qVar);
    }

    /* JADX INFO: compiled from: Request.java */
    public enum d {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    @Deprecated
    public n(String str, q.a aVar) {
        this(-1, str, aVar);
    }

    private byte[] encodeParameters(Map<String, String> map, String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() == null || entry.getValue() == null) {
                    throw new IllegalArgumentException(String.format("Request#getParams() or Request#getPostParams() returned a map containing a null key or value: (%s, %s). All keys and values must be non-null.", entry.getKey(), entry.getValue()));
                }
                sb2.append(URLEncoder.encode(entry.getKey(), str));
                sb2.append(org.objectweb.asm.signature.b.f117579d);
                sb2.append(URLEncoder.encode(entry.getValue(), str));
                sb2.append(Typography.f108789d);
            }
            return sb2.toString().getBytes(str);
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(q2.a("Encoding not supported: ", str), e10);
        }
    }

    private static int findDefaultTrafficStatsTag(String str) {
        Uri uri;
        String host;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || (host = uri.getHost()) == null) {
            return 0;
        }
        return host.hashCode();
    }

    public void addMarker(String str) {
        if (t.a.f72613c) {
            this.mEventLog.a(str, Thread.currentThread().getId());
        }
    }

    @androidx.annotation.i
    public void cancel() {
        synchronized (this.mLock) {
            this.mCanceled = true;
            this.mErrorListener = null;
        }
    }

    public void deliverError(VolleyError volleyError) {
        q.a aVar;
        synchronized (this.mLock) {
            aVar = this.mErrorListener;
        }
        if (aVar != null) {
            aVar.onErrorResponse(volleyError);
        }
    }

    protected abstract void deliverResponse(T t10);

    void finish(String str) {
        o oVar = this.mRequestQueue;
        if (oVar != null) {
            oVar.g(this);
        }
        if (t.a.f72613c) {
            long id2 = Thread.currentThread().getId();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                new Handler(Looper.getMainLooper()).post(new a(str, id2));
            } else {
                this.mEventLog.a(str, id2);
                this.mEventLog.b(toString());
            }
        }
    }

    public byte[] getBody() throws AuthFailureError {
        Map<String, String> params = getParams();
        if (params == null || params.size() <= 0) {
            return null;
        }
        return encodeParameters(params, getParamsEncoding());
    }

    public String getBodyContentType() {
        return "application/x-www-form-urlencoded; charset=" + getParamsEncoding();
    }

    @q0
    public e.a getCacheEntry() {
        return this.mCacheEntry;
    }

    public String getCacheKey() {
        String url = getUrl();
        int method = getMethod();
        if (method == 0 || method == -1) {
            return url;
        }
        return Integer.toString(method) + org.objectweb.asm.signature.b.f117578c + url;
    }

    @q0
    public q.a getErrorListener() {
        q.a aVar;
        synchronized (this.mLock) {
            aVar = this.mErrorListener;
        }
        return aVar;
    }

    public Map<String, String> getHeaders() throws AuthFailureError {
        return Collections.EMPTY_MAP;
    }

    public int getMethod() {
        return this.mMethod;
    }

    @q0
    protected Map<String, String> getParams() throws AuthFailureError {
        return null;
    }

    protected String getParamsEncoding() {
        return "UTF-8";
    }

    @Deprecated
    public byte[] getPostBody() throws AuthFailureError {
        Map<String, String> postParams = getPostParams();
        if (postParams == null || postParams.size() <= 0) {
            return null;
        }
        return encodeParameters(postParams, getPostParamsEncoding());
    }

    @Deprecated
    public String getPostBodyContentType() {
        return getBodyContentType();
    }

    @q0
    @Deprecated
    protected Map<String, String> getPostParams() throws AuthFailureError {
        return getParams();
    }

    @Deprecated
    protected String getPostParamsEncoding() {
        return getParamsEncoding();
    }

    public d getPriority() {
        return d.NORMAL;
    }

    public s getRetryPolicy() {
        return this.mRetryPolicy;
    }

    public final int getSequence() {
        Integer num = this.mSequence;
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("getSequence called before setSequence");
    }

    public Object getTag() {
        return this.mTag;
    }

    public final int getTimeoutMs() {
        return getRetryPolicy().c();
    }

    public int getTrafficStatsTag() {
        return this.mDefaultTrafficStatsTag;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public boolean hasHadResponseDelivered() {
        boolean z10;
        synchronized (this.mLock) {
            z10 = this.mResponseDelivered;
        }
        return z10;
    }

    public boolean isCanceled() {
        boolean z10;
        synchronized (this.mLock) {
            z10 = this.mCanceled;
        }
        return z10;
    }

    public void markDelivered() {
        synchronized (this.mLock) {
            this.mResponseDelivered = true;
        }
    }

    void notifyListenerResponseNotUsable() {
        c cVar;
        synchronized (this.mLock) {
            cVar = this.mRequestCompleteListener;
        }
        if (cVar != null) {
            cVar.a(this);
        }
    }

    void notifyListenerResponseReceived(q<?> qVar) {
        c cVar;
        synchronized (this.mLock) {
            cVar = this.mRequestCompleteListener;
        }
        if (cVar != null) {
            cVar.b(this, qVar);
        }
    }

    protected VolleyError parseNetworkError(VolleyError volleyError) {
        return volleyError;
    }

    protected abstract q<T> parseNetworkResponse(l lVar);

    void sendEvent(int i10) {
        o oVar = this.mRequestQueue;
        if (oVar != null) {
            oVar.m(this, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n<?> setCacheEntry(e.a aVar) {
        this.mCacheEntry = aVar;
        return this;
    }

    void setNetworkRequestCompleteListener(c cVar) {
        synchronized (this.mLock) {
            this.mRequestCompleteListener = cVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n<?> setRequestQueue(o oVar) {
        this.mRequestQueue = oVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n<?> setRetryPolicy(s sVar) {
        this.mRetryPolicy = sVar;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final n<?> setSequence(int i10) {
        this.mSequence = Integer.valueOf(i10);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final n<?> setShouldCache(boolean z10) {
        this.mShouldCache = z10;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final n<?> setShouldRetryConnectionErrors(boolean z10) {
        this.mShouldRetryConnectionErrors = z10;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final n<?> setShouldRetryServerErrors(boolean z10) {
        this.mShouldRetryServerErrors = z10;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n<?> setTag(Object obj) {
        this.mTag = obj;
        return this;
    }

    public final boolean shouldCache() {
        return this.mShouldCache;
    }

    public final boolean shouldRetryConnectionErrors() {
        return this.mShouldRetryConnectionErrors;
    }

    public final boolean shouldRetryServerErrors() {
        return this.mShouldRetryServerErrors;
    }

    public String toString() {
        String str = "0x" + Integer.toHexString(getTrafficStatsTag());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(isCanceled() ? "[X] " : "[ ] ");
        sb2.append(getUrl());
        sb2.append(" ");
        sb2.append(str);
        sb2.append(" ");
        sb2.append(getPriority());
        sb2.append(" ");
        sb2.append(this.mSequence);
        return sb2.toString();
    }

    public n(int i10, String str, @q0 q.a aVar) {
        this.mEventLog = t.a.f72613c ? new t.a() : null;
        this.mLock = new Object();
        this.mShouldCache = true;
        this.mCanceled = false;
        this.mResponseDelivered = false;
        this.mShouldRetryServerErrors = false;
        this.mShouldRetryConnectionErrors = false;
        this.mCacheEntry = null;
        this.mMethod = i10;
        this.mUrl = str;
        this.mErrorListener = aVar;
        setRetryPolicy(new g());
        this.mDefaultTrafficStatsTag = findDefaultTrafficStatsTag(str);
    }

    @Override // java.lang.Comparable
    public int compareTo(n<T> nVar) {
        d priority = getPriority();
        d priority2 = nVar.getPriority();
        return priority == priority2 ? this.mSequence.intValue() - nVar.mSequence.intValue() : priority2.ordinal() - priority.ordinal();
    }
}