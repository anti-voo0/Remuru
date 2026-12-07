package androidx.media3.exoplayer.audio;

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import androidx.media3.common.util.b0;
import androidx.media3.exoplayer.a4;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.audio.AudioOutput;
import androidx.media3.exoplayer.audio.AudioOutputProvider;
import androidx.media3.exoplayer.audio.AudioTrackAudioOutput;
import androidx.media3.exoplayer.audio.f1;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioTrackAudioOutput implements AudioOutput {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f50798u = -32;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f50799v = 20;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("releaseExecutorLock")
    private static ScheduledExecutorService f50801x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.b0("releaseExecutorLock")
    private static int f50802y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioTrack f50803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioOutputProvider.e f50804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f50805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private final b f50806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private c f50807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f1 f50808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f50809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f50810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private final e f50811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.common.util.b0<AudioOutput.a> f50812j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f50813k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f50814l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f50815m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f50816n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.q0
    private ByteBuffer f50817o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f50818p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f50819q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f50820r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f50821s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f50797t = "AudioTrackAudioOutput";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final Object f50800w = new Object();

    @androidx.media3.common.util.h1
    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        private InvalidAudioTrackTimestampException(String str) {
            super(str);
        }

        InvalidAudioTrackTimestampException(String str, a aVar) {
            super(str);
        }
    }

    interface b {
        void a();

        void b(AudioDeviceInfo audioDeviceInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.x0(24)
    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f50822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f50823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f50824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private AudioRouting.OnRoutingChangedListener f50825d;

        public static /* synthetic */ void b(final c cVar, AudioRouting audioRouting) {
            cVar.getClass();
            final AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
            if (routedDevice != null) {
                cVar.f50824c.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioTrackAudioOutput.c.c(this.f51131a, routedDevice);
                    }
                });
            }
        }

        public static /* synthetic */ void c(c cVar, AudioDeviceInfo audioDeviceInfo) {
            if (cVar.f50825d == null) {
                return;
            }
            cVar.f50823b.b(audioDeviceInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(final AudioRouting audioRouting) {
            if (this.f50825d == null) {
                return;
            }
            androidx.media3.common.util.c.a().execute(new Runnable() { // from class: androidx.media3.exoplayer.audio.r0
                @Override // java.lang.Runnable
                public final void run() {
                    AudioTrackAudioOutput.c.b(this.f51135a, audioRouting);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            AudioTrack audioTrack = this.f50822a;
            AudioRouting.OnRoutingChangedListener onRoutingChangedListener = this.f50825d;
            onRoutingChangedListener.getClass();
            audioTrack.removeOnRoutingChangedListener(onRoutingChangedListener);
            this.f50825d = null;
        }

        private c(AudioTrack audioTrack, b bVar) {
            this.f50822a = audioTrack;
            this.f50823b = bVar;
            Handler handlerJ = androidx.media3.common.util.r1.J();
            this.f50824c = handlerJ;
            AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: androidx.media3.exoplayer.audio.p0
                @Override // android.media.AudioRouting.OnRoutingChangedListener
                public final void onRoutingChanged(AudioRouting audioRouting) {
                    this.f51102a.e(audioRouting);
                }
            };
            this.f50825d = onRoutingChangedListener;
            audioTrack.addOnRoutingChangedListener(onRoutingChangedListener, handlerJ);
        }
    }

    private final class d implements f1.a {
        private d() {
        }

        @Override // androidx.media3.exoplayer.audio.f1.a
        public void a(final long j10) {
            if (AudioTrackAudioOutput.this.f50812j.k()) {
                AudioTrackAudioOutput.this.f50812j.p(-1, new b0.a() { // from class: androidx.media3.exoplayer.audio.s0
                    @Override // androidx.media3.common.util.b0.a
                    public final void invoke(Object obj) {
                        ((AudioOutput.a) obj).a(j10);
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.audio.f1.a
        public void b(long j10, long j11, long j12, long j13) {
            StringBuilder sbA = androidx.compose.runtime.snapshots.p0.a("Spurious audio timestamp (frame position mismatch): ", j10, ", ");
            sbA.append(j11);
            t0.a(sbA, ", ", j12, ", ");
            sbA.append(j13);
            sbA.append(", ");
            sbA.append(AudioTrackAudioOutput.this.A());
            String string = sbA.toString();
            if (e1.f50866r) {
                throw new InvalidAudioTrackTimestampException(string);
            }
            androidx.media3.common.util.c0.n("AudioTrackAudioOutput", string);
        }

        @Override // androidx.media3.exoplayer.audio.f1.a
        public void c(long j10, long j11, long j12, long j13) {
            StringBuilder sbA = androidx.compose.runtime.snapshots.p0.a("Spurious audio timestamp (system clock mismatch): ", j10, ", ");
            sbA.append(j11);
            t0.a(sbA, ", ", j12, ", ");
            sbA.append(j13);
            sbA.append(", ");
            sbA.append(AudioTrackAudioOutput.this.A());
            String string = sbA.toString();
            if (e1.f50866r) {
                throw new InvalidAudioTrackTimestampException(string);
            }
            androidx.media3.common.util.c0.n("AudioTrackAudioOutput", string);
        }

        @Override // androidx.media3.exoplayer.audio.f1.a
        public void d(long j10) {
            androidx.media3.common.util.c0.n("AudioTrackAudioOutput", "Ignoring impossibly large audio latency: " + j10);
        }
    }

    @androidx.annotation.x0(29)
    private final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f50827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTrack$StreamEventCallback f50828b;

        class a extends AudioTrack$StreamEventCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AudioTrackAudioOutput f50830a;

            a(AudioTrackAudioOutput audioTrackAudioOutput) {
                this.f50830a = audioTrackAudioOutput;
            }

            public void onDataRequest(AudioTrack audioTrack, int i10) {
                AudioTrackAudioOutput.this.f50812j.p(-1, new w0());
            }

            public void onPresentationEnded(AudioTrack audioTrack) {
                AudioTrackAudioOutput.this.f50812j.p(-1, new x0());
            }

            public void onTearDown(AudioTrack audioTrack) {
                AudioTrackAudioOutput.this.f50812j.p(-1, new w0());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            AudioTrackAudioOutput.this.f50803a.unregisterStreamEventCallback(this.f50828b);
            this.f50827a.removeCallbacksAndMessages(null);
        }

        private e() {
            Handler handlerJ = androidx.media3.common.util.r1.J();
            this.f50827a = handlerJ;
            a aVar = new a(AudioTrackAudioOutput.this);
            this.f50828b = aVar;
            AudioTrack audioTrack = AudioTrackAudioOutput.this.f50803a;
            Objects.requireNonNull(handlerJ);
            audioTrack.registerStreamEventCallback(new androidx.emoji2.text.a(handlerJ), aVar);
        }
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public AudioTrackAudioOutput(AudioTrack audioTrack, AudioOutputProvider.e eVar, @androidx.annotation.q0 b bVar, androidx.media3.common.util.k kVar) {
        this(audioTrack, eVar, bVar, 8.0f, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long A() {
        return this.f50809g ? androidx.media3.common.util.r1.r(this.f50814l, this.f50810h) : this.f50815m;
    }

    private boolean B(long j10) {
        int underrunCount = this.f50803a.getUnderrunCount();
        boolean z10 = underrunCount > this.f50820r;
        this.f50820r = underrunCount;
        return z10;
    }

    private static boolean C(int i10) {
        return i10 == -6 || i10 == f50798u;
    }

    private void D() {
        if (this.f50812j.k() && B(A())) {
            this.f50812j.p(-1, new l0());
        }
    }

    private static void E(final AudioTrack audioTrack, final androidx.media3.common.util.b0<AudioOutput.a> b0Var) {
        final Handler handlerJ = androidx.media3.common.util.r1.J();
        synchronized (f50800w) {
            try {
                if (f50801x == null) {
                    f50801x = androidx.media3.common.util.r1.P1("ExoPlayer:AudioTrackReleaseThread");
                }
                f50802y++;
                f50801x.schedule(new Runnable() { // from class: androidx.media3.exoplayer.audio.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioTrackAudioOutput.a(audioTrack, handlerJ, b0Var);
                    }
                }, 20L, TimeUnit.MILLISECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int F(AudioTrack audioTrack, ByteBuffer byteBuffer, long j10) {
        return audioTrack.write(byteBuffer, byteBuffer.remaining(), 1, j10 * 1000);
    }

    public static void a(AudioTrack audioTrack, Handler handler, final androidx.media3.common.util.b0 b0Var) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.n0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioTrackAudioOutput.b(b0Var);
                    }
                });
            }
            synchronized (f50800w) {
                try {
                    int i10 = f50802y - 1;
                    f50802y = i10;
                    if (i10 == 0) {
                        ScheduledExecutorService scheduledExecutorService = f50801x;
                        scheduledExecutorService.getClass();
                        scheduledExecutorService.shutdown();
                        f50801x = null;
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.n0
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioTrackAudioOutput.b(b0Var);
                    }
                });
            }
            synchronized (f50800w) {
                try {
                    int i11 = f50802y - 1;
                    f50802y = i11;
                    if (i11 == 0) {
                        ScheduledExecutorService scheduledExecutorService2 = f50801x;
                        scheduledExecutorService2.getClass();
                        scheduledExecutorService2.shutdown();
                        f50801x = null;
                    }
                    throw th;
                } finally {
                }
            }
        }
    }

    public static void b(androidx.media3.common.util.b0 b0Var) {
        if (b0Var.k()) {
            b0Var.p(-1, new m0());
        }
    }

    private int y(long j10) {
        return this.f50803a.getUnderrunCount();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void c(androidx.media3.common.l1 l1Var) {
        try {
            this.f50803a.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(androidx.media3.common.util.r1.w(l1Var.f48274a, 0.1f, this.f50805c)).setPitch(androidx.media3.common.util.r1.w(l1Var.f48275b, 0.1f, 8.0f)).setAudioFallbackMode(2));
        } catch (IllegalArgumentException e10) {
            androidx.media3.common.util.c0.o("AudioTrackAudioOutput", "Failed to set playback params", e10);
        }
        this.f50808f.p(this.f50803a.getPlaybackParams().getSpeed());
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public androidx.media3.common.l1 d() {
        PlaybackParams playbackParams = this.f50803a.getPlaybackParams();
        return new androidx.media3.common.l1(playbackParams.getSpeed(), playbackParams.getPitch());
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    @androidx.media3.common.util.h1
    public void e(j4 j4Var) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        LogSessionId logSessionIdA = j4Var.a();
        if (a4.a(logSessionIdA, LogSessionId.LOG_SESSION_ID_NONE)) {
            return;
        }
        this.f50803a.setLogSessionId(logSessionIdA);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void flush() {
        this.f50817o = null;
        this.f50818p = 0;
        this.f50814l = 0L;
        this.f50815m = 0L;
        this.f50813k = false;
        this.f50819q = 0;
        this.f50803a.flush();
        this.f50808f.n();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void g(float f10) {
        this.f50803a.setVolume(f10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void i(@androidx.annotation.q0 AudioDeviceInfo audioDeviceInfo) {
        this.f50803a.setPreferredDevice(audioDeviceInfo);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public long j() {
        return this.f50808f.b();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void k(int i10, int i11) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        this.f50803a.setOffloadDelayPadding(i10, i11);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public boolean l() {
        return this.f50808f.i(A());
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void n(int i10) {
        this.f50803a.attachAuxEffect(i10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void o() {
        if (Build.VERSION.SDK_INT >= 29 && this.f50803a.getPlayState() == 3) {
            this.f50803a.setOffloadEndOfStream();
            this.f50808f.a();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public boolean p(ByteBuffer byteBuffer, int i10, long j10) throws AudioOutput.WriteException {
        int iWrite;
        b bVar;
        if (!this.f50809g && this.f50819q == 0) {
            this.f50819q = o1.c0(this.f50804b.f50753a, byteBuffer);
        }
        D();
        int iRemaining = byteBuffer.remaining();
        if (this.f50804b.f50756d) {
            if (j10 == Long.MIN_VALUE) {
                j10 = this.f50816n;
            } else {
                this.f50816n = j10;
            }
            iWrite = F(this.f50803a, byteBuffer, j10);
        } else {
            iWrite = this.f50803a.write(byteBuffer, byteBuffer.remaining(), 1);
        }
        if (iWrite < 0) {
            boolean zC = C(iWrite);
            if (zC && (bVar = this.f50806d) != null) {
                bVar.a();
            }
            throw new AudioOutput.WriteException(iWrite, zC);
        }
        boolean z10 = iWrite == iRemaining;
        if (this.f50809g) {
            this.f50814l += (long) iWrite;
            return z10;
        }
        if (z10) {
            this.f50815m = (((long) this.f50819q) * ((long) i10)) + this.f50815m;
        }
        return z10;
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void pause() {
        this.f50808f.m();
        if (!this.f50813k || v()) {
            this.f50803a.pause();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void play() {
        this.f50808f.q();
        if (!this.f50813k || v()) {
            this.f50803a.play();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void q(AudioOutput.a aVar) {
        this.f50812j.o(aVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void r(AudioOutput.a aVar) {
        this.f50812j.c(aVar);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void release() {
        if (this.f50808f.h()) {
            this.f50803a.pause();
        }
        if (Build.VERSION.SDK_INT >= 29 && v()) {
            e eVar = this.f50811i;
            eVar.getClass();
            eVar.b();
        }
        c cVar = this.f50807e;
        if (cVar != null) {
            cVar.f();
            this.f50807e = null;
        }
        E(this.f50803a, this.f50812j);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public int s() {
        return this.f50803a.getAudioSessionId();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void stop() {
        if (this.f50813k) {
            return;
        }
        this.f50813k = true;
        this.f50808f.g(A());
        this.f50803a.stop();
        this.f50818p = 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public int t() {
        return this.f50803a.getSampleRate();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public void u(float f10) {
        this.f50803a.setAuxEffectSendLevel(f10);
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public boolean v() {
        return Build.VERSION.SDK_INT >= 29 && this.f50803a.isOffloadedPlayback();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutput
    public long w() {
        return this.f50803a.getBufferSizeInFrames();
    }

    public AudioTrack z() {
        return this.f50803a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.media3.common.util.h1
    public AudioTrackAudioOutput(AudioTrack audioTrack, AudioOutputProvider.e eVar, @androidx.annotation.q0 b bVar, float f10, androidx.media3.common.util.k kVar) {
        this.f50803a = audioTrack;
        this.f50804b = eVar;
        this.f50805c = f10;
        this.f50806d = bVar;
        this.f50812j = new androidx.media3.common.util.b0<>(Thread.currentThread());
        boolean zP1 = androidx.media3.common.util.r1.p1(eVar.f50753a);
        this.f50809g = zP1;
        if (zP1) {
            this.f50810h = androidx.media3.common.util.r1.j0(eVar.f50753a) * Integer.bitCount(eVar.f50755c);
        } else {
            this.f50810h = -1;
        }
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        this.f50808f = new f1(new d(), kVar, audioTrack, eVar.f50753a, this.f50810h, eVar.f50758f);
        if (bVar != null) {
            this.f50807e = new c(audioTrack, bVar);
        }
        this.f50811i = v() ? new e() : null;
    }
}