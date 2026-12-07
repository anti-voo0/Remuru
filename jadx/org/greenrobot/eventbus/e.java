package org.greenrobot.eventbus;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: compiled from: HandlerPoster.java */
/* JADX INFO: loaded from: classes7.dex */
public class e extends Handler implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f116466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f116467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f116468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f116469d;

    public e(c cVar, Looper looper, int i10) {
        super(looper);
        this.f116468c = cVar;
        this.f116467b = i10;
        this.f116466a = new j();
    }

    @Override // org.greenrobot.eventbus.k
    public void a(p pVar, Object obj) {
        i iVarA = i.a(pVar, obj);
        synchronized (this) {
            try {
                this.f116466a.a(iVarA);
                if (!this.f116469d) {
                    this.f116469d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new EventBusException("Could not send handler message");
                    }
                }
            } finally {
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                i iVarB = this.f116466a.b();
                if (iVarB == null) {
                    synchronized (this) {
                        iVarB = this.f116466a.b();
                        if (iVarB == null) {
                            this.f116469d = false;
                            return;
                        }
                    }
                }
                this.f116468c.l(iVarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f116467b);
            if (!sendMessage(obtainMessage())) {
                throw new EventBusException("Could not send handler message");
            }
            this.f116469d = true;
        } catch (Throwable th) {
            this.f116469d = false;
            throw th;
        }
    }
}