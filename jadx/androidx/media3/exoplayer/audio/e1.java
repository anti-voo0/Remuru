package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.exoplayer.audio.AudioOutputProvider;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.AudioTrackAudioOutput;
import androidx.media3.exoplayer.audio.j;
import androidx.media3.exoplayer.audio.o1;
import java.util.Objects;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: AudioTrackAudioOutputProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e1 implements AudioOutputProvider {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f50865q = "ATAudioOutputProvider";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static boolean f50866r;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private final Context f50867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private final o1.f f50868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private final BiConsumer<AudioTrack.Builder, AudioOutputProvider.e> f50869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o1.e f50870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final o1.b f50871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private final c f50872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f50873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.media3.common.util.b0<AudioOutputProvider.d> f50874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.media3.common.util.k f50875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private e f50876m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private j f50877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.q0
    private Looper f50878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    private Context f50879p;

    /* JADX INFO: compiled from: AudioTrackAudioOutputProvider.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private final Context f50880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private BiConsumer<AudioTrack.Builder, AudioOutputProvider.e> f50881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o1.b f50882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private o1.e f50883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        private e f50884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f50885f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.annotation.q0
        private o1.f f50886g;

        public b(@androidx.annotation.q0 Context context) {
            this.f50880a = context != null ? context.getApplicationContext() : null;
            this.f50883d = o1.e.f51070a;
            if (context == null) {
                this.f50884e = e.f50850i;
            }
            this.f50885f = 8.0f;
        }

        public e1 h() {
            if (this.f50882c == null) {
                this.f50882c = new l1(this.f50880a);
            }
            return new e1(this);
        }

        @androidx.media3.common.util.h1
        @y5.a
        b i(@androidx.annotation.q0 e eVar) {
            if (this.f50880a == null) {
                this.f50884e = eVar;
            }
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b j(o1.b bVar) {
            this.f50882c = bVar;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b k(o1.e eVar) {
            this.f50883d = eVar;
            return this;
        }

        @androidx.annotation.x0(24)
        @y5.a
        public b l(BiConsumer<AudioTrack.Builder, AudioOutputProvider.e> biConsumer) {
            this.f50881b = biConsumer;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        b m(@androidx.annotation.q0 o1.f fVar) {
            this.f50886g = fVar;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b n(float f10) {
            com.google.common.base.j0.d(f10 >= 1.0f);
            this.f50885f = f10;
            return this;
        }
    }

    /* JADX INFO: compiled from: AudioTrackAudioOutputProvider.java */
    private final class c implements AudioTrackAudioOutput.b {
        private c() {
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackAudioOutput.b
        public void a() {
            if (e1.this.f50877n != null) {
                e1 e1Var = e1.this;
                e eVar = e.f50850i;
                e1Var.f50876m = eVar;
                e1.this.f50877n.j(eVar);
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioTrackAudioOutput.b
        public void b(AudioDeviceInfo audioDeviceInfo) {
            if (e1.this.f50877n != null) {
                e1.this.f50877n.m(audioDeviceInfo);
            }
        }
    }

    private int e(int i10) {
        o1.f fVar = this.f50868e;
        return fVar != null ? fVar.a(i10) : androidx.media3.common.util.r1.d0(i10);
    }

    private AudioAttributes f(androidx.media3.common.h hVar, boolean z10) {
        return z10 ? o() : hVar.d();
    }

    private AudioSink.a g(AudioOutputProvider.e eVar) {
        return new AudioSink.a(eVar.f50753a, eVar.f50754b, eVar.f50755c, eVar.f50756d, eVar.f50757e, eVar.f50758f);
    }

    private int n(int i10, int i11, int i12) {
        int minBufferSize = AudioTrack.getMinBufferSize(i10, i11, i12);
        com.google.common.base.j0.g0(minBufferSize != -2);
        return minBufferSize;
    }

    private AudioAttributes o() {
        return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
    }

    @xc.m({"audioCapabilities"})
    private int p(AudioOutputProvider.b bVar) {
        androidx.media3.common.m0 m0Var = bVar.f50724a;
        if (!Objects.equals(m0Var.f48328p, "audio/raw")) {
            return this.f50876m.l(m0Var, bVar.f50725b) != null ? 2 : 0;
        }
        int i10 = m0Var.J;
        if (i10 == 2) {
            return 2;
        }
        if (!bVar.f50727d) {
            return 0;
        }
        if (androidx.media3.common.util.r1.p1(i10)) {
            return Build.VERSION.SDK_INT < androidx.media3.common.util.r1.a0(m0Var.J) ? 0 : 2;
        }
        androidx.media3.common.util.c0.n("ATAudioOutputProvider", "Invalid PCM encoding: " + m0Var.J);
        return 0;
    }

    private static String q(@androidx.annotation.q0 Looper looper) {
        return looper == null ? "null" : looper.getThread().getName();
    }

    @xc.d({"audioCapabilities"})
    private void s(AudioOutputProvider.b bVar) {
        Context context;
        t();
        j jVar = this.f50877n;
        if (jVar == null && (context = this.f50867d) != null) {
            j jVar2 = new j(context, new j.e() { // from class: androidx.media3.exoplayer.audio.c1
                @Override // androidx.media3.exoplayer.audio.j.e
                public final void a(e eVar) {
                    this.f50839a.r(eVar);
                }
            }, bVar.f50725b, bVar.f50726c);
            this.f50877n = jVar2;
            this.f50876m = jVar2.k();
        } else if (jVar != null) {
            AudioDeviceInfo audioDeviceInfo = bVar.f50726c;
            if (audioDeviceInfo != null) {
                jVar.m(audioDeviceInfo);
            }
            this.f50877n.l(bVar.f50725b);
        }
        this.f50876m.getClass();
    }

    private void t() {
        if (this.f50867d == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f50878o;
        com.google.common.base.j0.B0(looper == null || looper == looperMyLooper, "AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", q(looper), q(looperMyLooper));
        this.f50878o = looperMyLooper;
    }

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    public e c() {
        return this.f50876m;
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public AudioTrackAudioOutput k(AudioOutputProvider.e eVar) throws AudioOutputProvider.InitializationException {
        Context context;
        AudioTrack audioTrackBuild;
        try {
            int i10 = eVar.f50760h;
            if (eVar.f50761i == -1 || this.f50867d == null || Build.VERSION.SDK_INT < 34) {
                context = null;
            } else {
                Context context2 = this.f50879p;
                if (context2 == null || context2.getDeviceId() != eVar.f50761i) {
                    this.f50879p = this.f50867d.createDeviceContext(eVar.f50761i);
                }
                context = this.f50879p;
                i10 = 0;
            }
            if (this.f50868e != null) {
                audioTrackBuild = this.f50868e.b(g(eVar), eVar.f50759g, i10, context);
            } else {
                AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(f(eVar.f50759g, eVar.f50756d)).setAudioFormat(new AudioFormat.Builder().setSampleRate(eVar.f50754b).setChannelMask(eVar.f50755c).setEncoding(eVar.f50753a).build()).setTransferMode(1).setBufferSizeInBytes(eVar.f50758f).setSessionId(i10);
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 29) {
                    sessionId.setOffloadedPlayback(eVar.f50757e);
                }
                if (i11 >= 34 && context != null) {
                    sessionId.setContext(context);
                }
                BiConsumer<AudioTrack.Builder, AudioOutputProvider.e> biConsumer = this.f50869f;
                if (biConsumer != null) {
                    biConsumer.accept(sessionId, eVar);
                }
                audioTrackBuild = sessionId.build();
            }
            AudioTrack audioTrack = audioTrackBuild;
            if (audioTrack.getState() == 1) {
                return new AudioTrackAudioOutput(audioTrack, eVar, this.f50872i, this.f50873j, this.f50875l);
            }
            try {
                audioTrack.release();
            } catch (Exception unused) {
            }
            throw new AudioOutputProvider.InitializationException();
        } catch (IllegalArgumentException e10) {
            e = e10;
            throw new AudioOutputProvider.InitializationException(e);
        } catch (UnsupportedOperationException e11) {
            e = e11;
            throw new AudioOutputProvider.InitializationException(e);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    @androidx.media3.common.util.h1
    public void h(androidx.media3.common.util.k kVar) {
        this.f50875l = kVar;
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public AudioOutputProvider.c i(AudioOutputProvider.b bVar) {
        s(bVar);
        q qVarA = this.f50871h.a(bVar.f50724a, bVar.f50725b);
        AudioOutputProvider.c.a aVar = new AudioOutputProvider.c.a();
        aVar.f(p(bVar));
        aVar.g(qVarA.f51125a);
        aVar.h(qVarA.f51126b);
        aVar.i(qVarA.f51127c);
        return aVar.e();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public void j(AudioOutputProvider.d dVar) {
        androidx.media3.common.util.b0<AudioOutputProvider.d> b0Var = this.f50874k;
        if (b0Var != null) {
            b0Var.o(dVar);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public AudioOutputProvider.e l(AudioOutputProvider.b bVar) throws AudioOutputProvider.ConfigurationException {
        int i10;
        boolean z10;
        int i11;
        int i12;
        int iE;
        int iJ0;
        boolean z11;
        int i13;
        double d10;
        androidx.media3.common.m0 m0Var = bVar.f50724a;
        s(bVar);
        if (Objects.equals(m0Var.f48328p, "audio/raw")) {
            com.google.common.base.j0.d(androidx.media3.common.util.r1.p1(m0Var.J));
            int i14 = m0Var.J;
            i10 = m0Var.I;
            iE = e(m0Var.H);
            iJ0 = androidx.media3.common.util.r1.j0(i14) * m0Var.H;
            z10 = bVar.f50728e;
            i11 = i14;
            z11 = false;
            i12 = 0;
        } else {
            i10 = m0Var.I;
            q qVarA = bVar.f50729f ? this.f50871h.a(m0Var, bVar.f50725b) : q.f51124d;
            if (bVar.f50729f && qVarA.f51125a) {
                String str = m0Var.f48328p;
                str.getClass();
                int iG = androidx.media3.common.h1.g(str, m0Var.f48323k);
                int iE2 = e(m0Var.H);
                z11 = qVarA.f51126b;
                iJ0 = -1;
                i12 = 1;
                i11 = iG;
                iE = iE2;
                z10 = true;
            } else {
                Pair<Integer, Integer> pairL = this.f50876m.l(m0Var, bVar.f50725b);
                if (pairL == null) {
                    throw new AudioOutputProvider.ConfigurationException("Unable to configure passthrough for: " + m0Var);
                }
                int iIntValue = ((Integer) pairL.first).intValue();
                int iIntValue2 = ((Integer) pairL.second).intValue();
                z10 = bVar.f50728e;
                i11 = iIntValue;
                i12 = 2;
                iE = iIntValue2;
                iJ0 = -1;
                z11 = false;
            }
        }
        int i15 = m0Var.f48322j;
        if (Objects.equals(m0Var.f48328p, "audio/vnd.dts.hd;profile=lbr") && i15 == -1) {
            i15 = 768000;
        }
        int i16 = i15;
        int iA = bVar.f50733j;
        if (iA == -1) {
            o1.e eVar = this.f50870g;
            int iN = n(i10, iE, i11);
            int i17 = iJ0 != -1 ? iJ0 : 1;
            if (z10) {
                i13 = i10;
                d10 = this.f50873j;
            } else {
                i13 = i10;
                d10 = 1.0d;
            }
            iA = eVar.a(iN, i11, i12, i17, i13, i16, d10);
            i10 = i13;
        }
        AudioOutputProvider.e.a aVar = new AudioOutputProvider.e.a();
        aVar.t(i10);
        aVar.p(iE);
        aVar.q(i11);
        aVar.o(iA);
        aVar.n(bVar.f50730g);
        aVar.m(bVar.f50725b);
        aVar.r(i12 == 1);
        aVar.s(bVar.f50732i);
        aVar.v(z10);
        aVar.u(z11);
        aVar.w(bVar.f50731h);
        return aVar.l();
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public void m(AudioOutputProvider.d dVar) {
        t();
        if (this.f50874k == null) {
            this.f50874k = new androidx.media3.common.util.b0<>(Thread.currentThread());
        }
        this.f50874k.c(dVar);
    }

    void r(e eVar) {
        t();
        e eVar2 = this.f50876m;
        if (eVar2 == null || eVar.equals(eVar2)) {
            return;
        }
        this.f50876m = eVar;
        androidx.media3.common.util.b0<AudioOutputProvider.d> b0Var = this.f50874k;
        if (b0Var != null) {
            b0Var.p(-1, new d1());
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioOutputProvider
    public void release() {
        androidx.media3.common.util.b0<AudioOutputProvider.d> b0Var = this.f50874k;
        if (b0Var != null) {
            b0Var.n();
        }
        j jVar = this.f50877n;
        if (jVar != null) {
            jVar.n();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private e1(b bVar) {
        this.f50867d = bVar.f50880a;
        this.f50869f = bVar.f50881b;
        o1.b bVar2 = bVar.f50882c;
        bVar2.getClass();
        this.f50871h = bVar2;
        this.f50870g = bVar.f50883d;
        this.f50876m = bVar.f50884e;
        this.f50868e = bVar.f50886g;
        this.f50872i = bVar.f50880a != null ? new c() : null;
        this.f50873j = bVar.f50885f;
        this.f50875l = androidx.media3.common.util.k.f48919a;
    }
}