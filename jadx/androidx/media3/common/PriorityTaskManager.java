package androidx.media3.common;

import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class PriorityTaskManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f47558a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PriorityQueue<Integer> f47559b = new PriorityQueue<>(10, Collections.reverseOrder());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f47560c = Integer.MIN_VALUE;

    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i10, int i11) {
            super(androidx.compose.runtime.collection.e.a("Priority too low [priority=", i10, ", highest=", i11, "]"));
        }
    }

    public void a(int i10) {
        synchronized (this.f47558a) {
            this.f47559b.add(Integer.valueOf(i10));
            this.f47560c = Math.max(this.f47560c, i10);
        }
    }

    public void b(int i10) throws InterruptedException {
        synchronized (this.f47558a) {
            while (this.f47560c != i10) {
                try {
                    this.f47558a.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean c(int i10) {
        boolean z10;
        synchronized (this.f47558a) {
            z10 = this.f47560c == i10;
        }
        return z10;
    }

    public void d(int i10) throws PriorityTooLowException {
        synchronized (this.f47558a) {
            try {
                if (this.f47560c != i10) {
                    throw new PriorityTooLowException(i10, this.f47560c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(int i10) {
        int iIntValue;
        synchronized (this.f47558a) {
            this.f47559b.remove(Integer.valueOf(i10));
            if (this.f47559b.isEmpty()) {
                iIntValue = Integer.MIN_VALUE;
            } else {
                Integer numPeek = this.f47559b.peek();
                androidx.media3.common.util.r1.o(numPeek);
                iIntValue = numPeek.intValue();
            }
            this.f47560c = iIntValue;
            this.f47558a.notifyAll();
        }
    }
}