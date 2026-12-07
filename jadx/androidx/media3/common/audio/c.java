package androidx.media3.common.audio;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Looper;
import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f47654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f47655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.common.util.x f47656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f47657d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
    final class b extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InterfaceC0427c f47658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.common.util.x f47659b;

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            if (c.this.f47657d) {
                this.f47658a.v();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                this.f47659b.l(new Runnable() { // from class: androidx.media3.common.audio.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f47679a.b();
                    }
                });
            }
        }

        private b(androidx.media3.common.util.x xVar, InterfaceC0427c interfaceC0427c) {
            this.f47659b = xVar;
            this.f47658a = interfaceC0427c;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.common.audio.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AudioBecomingNoisyManager.java */
    public interface InterfaceC0427c {
        void v();
    }

    public c(Context context, Looper looper, Looper looper2, InterfaceC0427c interfaceC0427c, androidx.media3.common.util.k kVar) {
        this.f47654a = context.getApplicationContext();
        this.f47656c = kVar.c(looper, null);
        this.f47655b = new b(kVar.c(looper2, null), interfaceC0427c);
    }

    @SuppressLint({"UnprotectedReceiver"})
    public void d(boolean z10) {
        if (z10 == this.f47657d) {
            return;
        }
        if (z10) {
            this.f47656c.l(new Runnable() { // from class: androidx.media3.common.audio.a
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = this.f47612a;
                    cVar.f47654a.registerReceiver(cVar.f47655b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
                }
            });
            this.f47657d = true;
        } else {
            this.f47656c.l(new Runnable() { // from class: androidx.media3.common.audio.b
                @Override // java.lang.Runnable
                public final void run() {
                    c cVar = this.f47615a;
                    cVar.f47654a.unregisterReceiver(cVar.f47655b);
                }
            });
            this.f47657d = false;
        }
    }
}