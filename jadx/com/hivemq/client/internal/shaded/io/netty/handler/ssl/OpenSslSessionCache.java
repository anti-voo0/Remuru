package com.hivemq.client.internal.shaded.io.netty.handler.ssl;

import androidx.media3.datasource.cache.CacheDataSink;
import com.hivemq.client.internal.shaded.io.netty.internal.tcnative.SSLSession;
import com.hivemq.client.internal.shaded.io.netty.internal.tcnative.SSLSessionCache;
import com.hivemq.client.internal.shaded.io.netty.util.ResourceLeakDetector;
import com.hivemq.client.internal.shaded.io.netty.util.ResourceLeakDetectorFactory;
import com.hivemq.client.internal.shaded.io.netty.util.ResourceLeakTracker;
import com.hivemq.client.internal.shaded.io.netty.util.internal.EmptyArrays;
import com.hivemq.client.internal.shaded.io.netty.util.internal.SystemPropertyUtil;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import javax.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes5.dex */
class OpenSslSessionCache implements SSLSessionCache {
    private static final int DEFAULT_CACHE_SIZE;
    private static final OpenSslSession[] EMPTY_SESSIONS = new OpenSslSession[0];
    private final OpenSslEngineMap engineMap;
    private int sessionCounter;
    private final Map<OpenSslSessionId, NativeSslSession> sessions = new LinkedHashMap<OpenSslSessionId, NativeSslSession>() { // from class: com.hivemq.client.internal.shaded.io.netty.handler.ssl.OpenSslSessionCache.1
        private static final long serialVersionUID = -7773696788135734448L;

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<OpenSslSessionId, NativeSslSession> entry) {
            int i10 = OpenSslSessionCache.this.maximumCacheSize.get();
            if (i10 < 0 || size() <= i10) {
                return false;
            }
            OpenSslSessionCache.this.removeSessionWithId(entry.getKey());
            return false;
        }
    };
    private final AtomicInteger maximumCacheSize = new AtomicInteger(DEFAULT_CACHE_SIZE);
    private final AtomicInteger sessionTimeout = new AtomicInteger(300);

    static final class NativeSslSession implements OpenSslSession {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        static final ResourceLeakDetector<NativeSslSession> LEAK_DETECTOR = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(NativeSslSession.class);
        private final long creationTime;
        private boolean freed;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final OpenSslSessionId f91427id;
        private volatile long lastAccessedTime;
        private final ResourceLeakTracker<NativeSslSession> leakTracker;
        private final String peerHost;
        private final int peerPort;
        private final long session;
        private final long timeout;
        private volatile boolean valid;

        NativeSslSession(long j10, String str, int i10, long j11) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.creationTime = jCurrentTimeMillis;
            this.lastAccessedTime = jCurrentTimeMillis;
            this.valid = true;
            this.session = j10;
            this.peerHost = str;
            this.peerPort = i10;
            this.timeout = j11;
            this.f91427id = new OpenSslSessionId(SSLSession.getSessionId(j10));
            this.leakTracker = LEAK_DETECTOR.track(this);
        }

        void close() {
            this.freed = true;
            invalidate();
            ResourceLeakTracker<NativeSslSession> resourceLeakTracker = this.leakTracker;
            if (resourceLeakTracker != null) {
                resourceLeakTracker.close(this);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof OpenSslSession) {
                return this.f91427id.equals(((OpenSslSession) obj).sessionId());
            }
            return false;
        }

        synchronized void free() {
            close();
            SSLSession.free(this.session);
        }

        @Override // javax.net.ssl.SSLSession
        public int getApplicationBufferSize() {
            return ReferenceCountedOpenSslEngine.MAX_PLAINTEXT_LENGTH;
        }

        @Override // javax.net.ssl.SSLSession
        public String getCipherSuite() {
            return null;
        }

        @Override // javax.net.ssl.SSLSession
        public long getCreationTime() {
            return this.creationTime;
        }

        @Override // javax.net.ssl.SSLSession
        public byte[] getId() {
            return this.f91427id.cloneBytes();
        }

        @Override // javax.net.ssl.SSLSession
        public long getLastAccessedTime() {
            return this.lastAccessedTime;
        }

        @Override // javax.net.ssl.SSLSession
        public Certificate[] getLocalCertificates() {
            throw new UnsupportedOperationException();
        }

        @Override // javax.net.ssl.SSLSession
        public Principal getLocalPrincipal() {
            throw new UnsupportedOperationException();
        }

        @Override // javax.net.ssl.SSLSession
        public int getPacketBufferSize() {
            return ReferenceCountedOpenSslEngine.MAX_RECORD_SIZE;
        }

        @Override // javax.net.ssl.SSLSession
        public X509Certificate[] getPeerCertificateChain() {
            throw new UnsupportedOperationException();
        }

        @Override // javax.net.ssl.SSLSession
        public Certificate[] getPeerCertificates() {
            throw new UnsupportedOperationException();
        }

        @Override // javax.net.ssl.SSLSession
        public String getPeerHost() {
            return this.peerHost;
        }

        @Override // javax.net.ssl.SSLSession
        public int getPeerPort() {
            return this.peerPort;
        }

        @Override // javax.net.ssl.SSLSession
        public Principal getPeerPrincipal() {
            throw new UnsupportedOperationException();
        }

        @Override // javax.net.ssl.SSLSession
        public String getProtocol() {
            return null;
        }

        @Override // javax.net.ssl.SSLSession
        public OpenSslSessionContext getSessionContext() {
            return null;
        }

        @Override // javax.net.ssl.SSLSession
        public Object getValue(String str) {
            return null;
        }

        @Override // javax.net.ssl.SSLSession
        public String[] getValueNames() {
            return EmptyArrays.EMPTY_STRINGS;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.ssl.OpenSslSession
        public void handshakeFinished(byte[] bArr, String str, String str2, byte[] bArr2, byte[][] bArr3, long j10, long j11) {
            throw new UnsupportedOperationException();
        }

        public int hashCode() {
            return this.f91427id.hashCode();
        }

        @Override // javax.net.ssl.SSLSession
        public void invalidate() {
            this.valid = false;
        }

        boolean isValid(long j10) {
            return this.creationTime + this.timeout >= j10 && this.valid;
        }

        @Override // javax.net.ssl.SSLSession
        public void putValue(String str, Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // javax.net.ssl.SSLSession
        public void removeValue(String str) {
        }

        long session() {
            return this.session;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.ssl.OpenSslSession
        public OpenSslSessionId sessionId() {
            return this.f91427id;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.ssl.OpenSslSession
        public void setLocalCertificate(Certificate[] certificateArr) {
            throw new UnsupportedOperationException();
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.ssl.OpenSslSession
        public void setSessionId(OpenSslSessionId openSslSessionId) {
            throw new UnsupportedOperationException();
        }

        boolean shouldBeSingleUse() {
            return SSLSession.shouldBeSingleUse(this.session);
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.handler.ssl.OpenSslSession
        public void tryExpandApplicationBufferSize(int i10) {
            throw new UnsupportedOperationException();
        }

        boolean upRef() {
            return SSLSession.upRef(this.session);
        }

        void updateLastAccessedTime() {
            this.lastAccessedTime = System.currentTimeMillis();
        }

        @Override // javax.net.ssl.SSLSession
        public boolean isValid() {
            return isValid(System.currentTimeMillis());
        }
    }

    static {
        int i10 = SystemPropertyUtil.getInt("javax.net.ssl.sessionCacheSize", CacheDataSink.f49893l);
        if (i10 >= 0) {
            DEFAULT_CACHE_SIZE = i10;
        } else {
            DEFAULT_CACHE_SIZE = CacheDataSink.f49893l;
        }
    }

    OpenSslSessionCache(OpenSslEngineMap openSslEngineMap) {
        this.engineMap = openSslEngineMap;
    }

    private void expungeInvalidSessions() {
        if (this.sessions.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<Map.Entry<OpenSslSessionId, NativeSslSession>> it = this.sessions.entrySet().iterator();
        while (it.hasNext()) {
            NativeSslSession value = it.next().getValue();
            if (value.isValid(jCurrentTimeMillis)) {
                return;
            }
            it.remove();
            notifyRemovalAndFree(value);
        }
    }

    private void notifyRemovalAndFree(NativeSslSession nativeSslSession) {
        sessionRemoved(nativeSslSession);
        nativeSslSession.free();
    }

    synchronized void clear() {
        Iterator<Map.Entry<OpenSslSessionId, NativeSslSession>> it = this.sessions.entrySet().iterator();
        while (it.hasNext()) {
            NativeSslSession value = it.next().getValue();
            it.remove();
            notifyRemovalAndFree(value);
        }
    }

    final synchronized boolean containsSessionWithId(OpenSslSessionId openSslSessionId) {
        return this.sessions.containsKey(openSslSessionId);
    }

    final List<OpenSslSessionId> getIds() {
        OpenSslSession[] openSslSessionArr;
        synchronized (this) {
            openSslSessionArr = (OpenSslSession[]) this.sessions.values().toArray(EMPTY_SESSIONS);
        }
        ArrayList arrayList = new ArrayList(openSslSessionArr.length);
        for (OpenSslSession openSslSession : openSslSessionArr) {
            if (openSslSession.isValid()) {
                arrayList.add(openSslSession.sessionId());
            }
        }
        return arrayList;
    }

    public final long getSession(long j10, byte[] bArr) {
        OpenSslSessionId openSslSessionId = new OpenSslSessionId(bArr);
        synchronized (this) {
            try {
                NativeSslSession nativeSslSession = this.sessions.get(openSslSessionId);
                if (nativeSslSession == null) {
                    return -1L;
                }
                if (nativeSslSession.isValid() && nativeSslSession.upRef()) {
                    if (nativeSslSession.shouldBeSingleUse()) {
                        removeSessionWithId(nativeSslSession.sessionId());
                    }
                    nativeSslSession.updateLastAccessedTime();
                    return nativeSslSession.session();
                }
                removeSessionWithId(nativeSslSession.sessionId());
                return -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final int getSessionCacheSize() {
        return this.maximumCacheSize.get();
    }

    final int getSessionTimeout() {
        return this.sessionTimeout.get();
    }

    final synchronized void removeSessionWithId(OpenSslSessionId openSslSessionId) {
        NativeSslSession nativeSslSessionRemove = this.sessions.remove(openSslSessionId);
        if (nativeSslSessionRemove != null) {
            notifyRemovalAndFree(nativeSslSessionRemove);
        }
    }

    protected boolean sessionCreated(NativeSslSession nativeSslSession) {
        return true;
    }

    protected void sessionRemoved(NativeSslSession nativeSslSession) {
    }

    void setSession(long j10, String str, int i10) {
    }

    final void setSessionCacheSize(int i10) {
        if (this.maximumCacheSize.getAndSet(i10) > i10 || i10 == 0) {
            clear();
        }
    }

    final void setSessionTimeout(int i10) {
        if (this.sessionTimeout.getAndSet(i10) > i10) {
            clear();
        }
    }

    public final boolean sessionCreated(long j10, long j11) {
        ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = this.engineMap.get(j10);
        if (referenceCountedOpenSslEngine == null) {
            return false;
        }
        NativeSslSession nativeSslSession = new NativeSslSession(j11, referenceCountedOpenSslEngine.getPeerHost(), referenceCountedOpenSslEngine.getPeerPort(), 1000 * ((long) getSessionTimeout()));
        referenceCountedOpenSslEngine.setSessionId(nativeSslSession.sessionId());
        synchronized (this) {
            try {
                int i10 = this.sessionCounter + 1;
                this.sessionCounter = i10;
                if (i10 == 255) {
                    this.sessionCounter = 0;
                    expungeInvalidSessions();
                }
                if (!sessionCreated(nativeSslSession)) {
                    nativeSslSession.close();
                    return false;
                }
                NativeSslSession nativeSslSessionPut = this.sessions.put(nativeSslSession.sessionId(), nativeSslSession);
                if (nativeSslSessionPut != null) {
                    notifyRemovalAndFree(nativeSslSessionPut);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final synchronized OpenSslSession getSession(OpenSslSessionId openSslSessionId) {
        NativeSslSession nativeSslSession = this.sessions.get(openSslSessionId);
        if (nativeSslSession == null || nativeSslSession.isValid()) {
            return nativeSslSession;
        }
        removeSessionWithId(nativeSslSession.sessionId());
        return null;
    }
}