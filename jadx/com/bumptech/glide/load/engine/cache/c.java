package com.bumptech.glide.load.engine.cache;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: DiskCacheWriteLocker.java */
/* JADX INFO: loaded from: classes3.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, a> f75183a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f75184b = new b();

    /* JADX INFO: compiled from: DiskCacheWriteLocker.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Lock f75185a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f75186b;

        a() {
        }
    }

    /* JADX INFO: compiled from: DiskCacheWriteLocker.java */
    private static class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f75187b = 10;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<a> f75188a = new ArrayDeque();

        b() {
        }

        a a() {
            a aVarPoll;
            synchronized (this.f75188a) {
                aVarPoll = this.f75188a.poll();
            }
            return aVarPoll == null ? new a() : aVarPoll;
        }

        void b(a aVar) {
            synchronized (this.f75188a) {
                try {
                    if (this.f75188a.size() < 10) {
                        this.f75188a.offer(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    c() {
    }

    void a(String str) {
        a aVarA;
        synchronized (this) {
            try {
                aVarA = this.f75183a.get(str);
                if (aVarA == null) {
                    aVarA = this.f75184b.a();
                    this.f75183a.put(str, aVarA);
                }
                aVarA.f75186b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        aVarA.f75185a.lock();
    }

    void b(String str) {
        a aVar;
        synchronized (this) {
            try {
                a aVar2 = this.f75183a.get(str);
                com.bumptech.glide.util.k.e(aVar2, "Argument must not be null");
                aVar = aVar2;
                int i10 = aVar.f75186b;
                if (i10 < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f75186b);
                }
                int i11 = i10 - 1;
                aVar.f75186b = i11;
                if (i11 == 0) {
                    a aVarRemove = this.f75183a.remove(str);
                    if (!aVarRemove.equals(aVar)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                    }
                    this.f75184b.b(aVarRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        aVar.f75185a.unlock();
    }
}