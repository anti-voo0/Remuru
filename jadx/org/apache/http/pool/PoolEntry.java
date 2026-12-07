package org.apache.http.pool;

import androidx.camera.core.impl.d;
import java.util.concurrent.TimeUnit;
import org.apache.http.annotation.GuardedBy;
import org.apache.http.annotation.ThreadSafe;
import org.apache.http.util.Args;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
public abstract class PoolEntry<T, C> {
    private final C conn;
    private final long created;

    @GuardedBy("this")
    private long expiry;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final String f116334id;
    private final T route;
    private volatile Object state;

    @GuardedBy("this")
    private long updated;
    private final long validUnit;

    public PoolEntry(String str, T t10, C c10, long j10, TimeUnit timeUnit) {
        Args.notNull(t10, "Route");
        Args.notNull(c10, "Connection");
        Args.notNull(timeUnit, "Time unit");
        this.f116334id = str;
        this.route = t10;
        this.conn = c10;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.created = jCurrentTimeMillis;
        if (j10 > 0) {
            this.validUnit = timeUnit.toMillis(j10) + jCurrentTimeMillis;
        } else {
            this.validUnit = Long.MAX_VALUE;
        }
        this.expiry = this.validUnit;
    }

    public abstract void close();

    public C getConnection() {
        return this.conn;
    }

    public long getCreated() {
        return this.created;
    }

    public synchronized long getExpiry() {
        return this.expiry;
    }

    public String getId() {
        return this.f116334id;
    }

    public T getRoute() {
        return this.route;
    }

    public Object getState() {
        return this.state;
    }

    public synchronized long getUpdated() {
        return this.updated;
    }

    public long getValidUnit() {
        return this.validUnit;
    }

    public abstract boolean isClosed();

    public synchronized boolean isExpired(long j10) {
        return j10 >= this.expiry;
    }

    public void setState(Object obj) {
        this.state = obj;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[id:");
        sb2.append(this.f116334id);
        sb2.append("][route:");
        sb2.append(this.route);
        sb2.append("][state:");
        return d.a(sb2, this.state, "]");
    }

    public synchronized void updateExpiry(long j10, TimeUnit timeUnit) {
        try {
            Args.notNull(timeUnit, "Time unit");
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.updated = jCurrentTimeMillis;
            this.expiry = Math.min(j10 > 0 ? jCurrentTimeMillis + timeUnit.toMillis(j10) : Long.MAX_VALUE, this.validUnit);
        } catch (Throwable th) {
            throw th;
        }
    }

    public PoolEntry(String str, T t10, C c10) {
        this(str, t10, c10, 0L, TimeUnit.MILLISECONDS);
    }
}