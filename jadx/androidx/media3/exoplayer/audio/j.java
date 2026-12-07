package androidx.media3.exoplayer.audio;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import com.google.common.collect.k6;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f50998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f50999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f51000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f51001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f51002e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private final c f51003f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.exoplayer.util.n f51004g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.exoplayer.audio.e f51005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private AudioDeviceInfo f51006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private androidx.media3.common.h f51007j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f51008k;

    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private final class b extends AudioDeviceCallback {
        private b() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            j.this.o();
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (androidx.media3.common.util.r1.A(audioDeviceInfoArr, j.this.f51006i)) {
                j.this.f51006i = null;
            }
            j.this.o();
        }
    }

    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private final class c extends ContentObserver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f51010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f51011b;

        public c(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.f51010a = contentResolver;
            this.f51011b = uri;
        }

        public void a() {
            this.f51010a.registerContentObserver(this.f51011b, false, this);
        }

        public void b() {
            this.f51010a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            j.this.o();
        }
    }

    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    private final class d extends BroadcastReceiver {
        private d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            List listH = j.this.h();
            j jVar = j.this;
            jVar.i(androidx.media3.exoplayer.audio.e.h(context, intent, jVar.f51007j, j.this.f51006i, listH));
        }
    }

    /* JADX INFO: compiled from: AudioCapabilitiesReceiver.java */
    public interface e {
        void a(androidx.media3.exoplayer.audio.e eVar);
    }

    @Deprecated
    public j(Context context, e eVar) {
        this(context, eVar, androidx.media3.common.h.f48100i, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Integer> h() {
        androidx.media3.exoplayer.util.n nVar;
        return (Build.VERSION.SDK_INT < 32 || (nVar = this.f51004g) == null) ? k6.I() : nVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(androidx.media3.exoplayer.audio.e eVar) {
        if (!this.f51008k || eVar.equals(this.f51005h)) {
            return;
        }
        this.f51005h = eVar;
        this.f50999b.a(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        i(androidx.media3.exoplayer.audio.e.i(this.f50998a, this.f51007j, this.f51006i, h()));
    }

    public void j(androidx.media3.exoplayer.audio.e eVar) {
        i(eVar);
    }

    public androidx.media3.exoplayer.audio.e k() {
        if (this.f51008k) {
            androidx.media3.exoplayer.audio.e eVar = this.f51005h;
            eVar.getClass();
            return eVar;
        }
        this.f51008k = true;
        c cVar = this.f51003f;
        if (cVar != null) {
            cVar.a();
        }
        androidx.media3.common.audio.m.c(this.f50998a).registerAudioDeviceCallback(this.f51001d, this.f51000c);
        if (Build.VERSION.SDK_INT >= 32 && this.f51004g == null) {
            this.f51004g = new androidx.media3.exoplayer.util.n(this.f50998a, new Runnable() { // from class: androidx.media3.exoplayer.audio.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f50997a.o();
                }
            }, Boolean.valueOf(androidx.media3.common.util.r1.y1(this.f50998a)));
        }
        androidx.media3.exoplayer.audio.e eVarH = androidx.media3.exoplayer.audio.e.h(this.f50998a, this.f50998a.registerReceiver(this.f51002e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f51000c), this.f51007j, this.f51006i, h());
        this.f51005h = eVarH;
        return eVarH;
    }

    public void l(androidx.media3.common.h hVar) {
        if (Objects.equals(hVar, this.f51007j)) {
            return;
        }
        this.f51007j = hVar;
        i(androidx.media3.exoplayer.audio.e.i(this.f50998a, hVar, this.f51006i, h()));
    }

    public void m(@androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo) {
        if (Objects.equals(audioDeviceInfo, this.f51006i)) {
            return;
        }
        this.f51006i = audioDeviceInfo;
        i(androidx.media3.exoplayer.audio.e.i(this.f50998a, this.f51007j, audioDeviceInfo, h()));
    }

    public void n() {
        androidx.media3.exoplayer.util.n nVar;
        if (this.f51008k) {
            this.f51005h = null;
            androidx.media3.common.audio.m.c(this.f50998a).unregisterAudioDeviceCallback(this.f51001d);
            if (Build.VERSION.SDK_INT >= 32 && (nVar = this.f51004g) != null) {
                nVar.g();
                this.f51004g = null;
            }
            this.f50998a.unregisterReceiver(this.f51002e);
            c cVar = this.f51003f;
            if (cVar != null) {
                cVar.b();
            }
            this.f51008k = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j(Context context, e eVar, androidx.media3.common.h hVar, @androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.f50998a = applicationContext;
        eVar.getClass();
        this.f50999b = eVar;
        this.f51007j = hVar;
        this.f51006i = audioDeviceInfo;
        Handler handlerL = androidx.media3.common.util.r1.L();
        this.f51000c = handlerL;
        this.f51001d = new b();
        this.f51002e = new d();
        Uri uriM = androidx.media3.exoplayer.audio.e.m();
        this.f51003f = uriM != null ? new c(handlerL, applicationContext.getContentResolver(), uriM) : null;
    }
}