package androidx.media3.common.audio;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import java.util.Objects;

/* JADX INFO: compiled from: AudioFocusRequestCompat.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f47719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager.OnAudioFocusChangeListener f47720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f47721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.common.h f47722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f47723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f47724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private final Object f47725g;

    /* JADX INFO: compiled from: AudioFocusRequestCompat.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f47726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private AudioManager.OnAudioFocusChangeListener f47727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        private Handler f47728c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.media3.common.h f47729d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f47730e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f47731f;

        private static boolean b(int i10) {
            return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4;
        }

        public i a() {
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.f47727b;
            if (onAudioFocusChangeListener == null) {
                throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
            }
            int i10 = this.f47726a;
            Handler handler = this.f47728c;
            handler.getClass();
            return new i(i10, onAudioFocusChangeListener, handler, this.f47729d, this.f47730e, this.f47731f);
        }

        @y5.a
        public b c(boolean z10) {
            this.f47731f = z10;
            return this;
        }

        @y5.a
        public b d(androidx.media3.common.h hVar) {
            hVar.getClass();
            this.f47729d = hVar;
            return this;
        }

        @y5.a
        public b e(int i10) {
            j0.d(b(i10));
            this.f47726a = i10;
            return this;
        }

        @y5.a
        public b f(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
            g(onAudioFocusChangeListener, new Handler(Looper.getMainLooper()));
            return this;
        }

        @y5.a
        public b g(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            onAudioFocusChangeListener.getClass();
            handler.getClass();
            this.f47727b = onAudioFocusChangeListener;
            this.f47728c = handler;
            return this;
        }

        @y5.a
        public b h(boolean z10) {
            this.f47730e = z10;
            return this;
        }

        public b(int i10) {
            this.f47729d = androidx.media3.common.h.f48100i;
            this.f47726a = i10;
        }

        private b(i iVar) {
            this.f47726a = iVar.f();
            this.f47727b = iVar.g();
            this.f47728c = iVar.e();
            this.f47729d = iVar.c();
            this.f47730e = iVar.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AudioFocusRequestCompat.java */
    static class c implements AudioManager.OnAudioFocusChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f47732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioManager.OnAudioFocusChangeListener f47733b;

        c(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            this.f47733b = onAudioFocusChangeListener;
            this.f47732a = r1.I(handler.getLooper(), null);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i10) {
            r1.a2(this.f47732a, new Runnable() { // from class: androidx.media3.common.audio.j
                @Override // java.lang.Runnable
                public final void run() {
                    this.f47734a.f47733b.onAudioFocusChange(i10);
                }
            });
        }
    }

    i(int i10, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, androidx.media3.common.h hVar, boolean z10, boolean z11) {
        this.f47719a = i10;
        this.f47721c = handler;
        this.f47722d = hVar;
        this.f47723e = z10;
        this.f47724f = z11;
        this.f47720b = onAudioFocusChangeListener;
        this.f47725g = new AudioFocusRequest.Builder(i10).setAudioAttributes(hVar.d()).setWillPauseWhenDucked(z10).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).setAcceptsDelayedFocusGain(z11).build();
    }

    public boolean a() {
        return this.f47724f;
    }

    public b b() {
        return new b();
    }

    public androidx.media3.common.h c() {
        return this.f47722d;
    }

    @x0(26)
    AudioFocusRequest d() {
        Object obj = this.f47725g;
        obj.getClass();
        return (AudioFocusRequest) obj;
    }

    public Handler e() {
        return this.f47721c;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f47719a == iVar.f47719a && this.f47723e == iVar.f47723e && Objects.equals(this.f47720b, iVar.f47720b) && Objects.equals(this.f47721c, iVar.f47721c) && Objects.equals(this.f47722d, iVar.f47722d);
    }

    public int f() {
        return this.f47719a;
    }

    public AudioManager.OnAudioFocusChangeListener g() {
        return this.f47720b;
    }

    public boolean h() {
        return this.f47723e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f47719a), this.f47720b, this.f47721c, this.f47722d, Boolean.valueOf(this.f47723e));
    }
}