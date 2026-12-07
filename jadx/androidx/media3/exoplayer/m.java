package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.o1;
import androidx.media3.exoplayer.image.a;
import androidx.media3.exoplayer.image.c;
import androidx.media3.exoplayer.mediacodec.u;
import androidx.media3.exoplayer.video.k;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: compiled from: DefaultRenderersFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class m implements m5 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f52137n = 5000;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f52138o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f52139p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f52140q = 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f52141r = 50;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f52142s = 4;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f52143t = "DefaultRenderersFactory";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f52144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.exoplayer.mediacodec.m f52145b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f52148e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f52150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f52151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f52152i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f52155l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f52156m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f52146c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f52147d = 5000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.media3.exoplayer.mediacodec.h0 f52149f = androidx.media3.exoplayer.mediacodec.h0.f52261a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f52153j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f52154k = 15000;

    /* JADX INFO: compiled from: DefaultRenderersFactory.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public m(Context context) {
        this.f52144a = context;
        this.f52145b = new androidx.media3.exoplayer.mediacodec.m(context, null, null);
    }

    @androidx.media3.common.util.u
    @y5.a
    public m A(boolean z10) {
        this.f52156m = z10;
        return this;
    }

    @y5.a
    public final m B(int i10) {
        this.f52146c = i10;
        return this;
    }

    @y5.a
    public final m C(androidx.media3.exoplayer.mediacodec.h0 h0Var) {
        this.f52149f = h0Var;
        return this;
    }

    @Override // androidx.media3.exoplayer.m5
    @androidx.annotation.q0
    public h5 a(h5 h5Var, Handler handler, androidx.media3.exoplayer.video.r0 r0Var, androidx.media3.exoplayer.audio.f0 f0Var, androidx.media3.exoplayer.text.h hVar, androidx.media3.exoplayer.metadata.b bVar) {
        if (h5Var.h() == 2) {
            return j(h5Var, this.f52144a, this.f52146c, this.f52149f, this.f52148e, handler, r0Var, this.f52147d);
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.m5
    public h5[] b(Handler handler, androidx.media3.exoplayer.video.r0 r0Var, androidx.media3.exoplayer.audio.f0 f0Var, androidx.media3.exoplayer.text.h hVar, androidx.media3.exoplayer.metadata.b bVar) {
        ArrayList<h5> arrayList = new ArrayList<>();
        l(this.f52144a, this.f52146c, this.f52149f, this.f52148e, handler, r0Var, this.f52147d, arrayList);
        c(this.f52144a, this.f52146c, this.f52149f, this.f52148e, d(this.f52144a, this.f52150g, this.f52151h), handler, f0Var, arrayList);
        k(this.f52144a, hVar, handler.getLooper(), this.f52146c, arrayList);
        h(this.f52144a, bVar, handler.getLooper(), this.f52146c, arrayList);
        e(this.f52144a, this.f52146c, arrayList);
        f(this.f52144a, arrayList);
        return (h5[]) arrayList.toArray(new h5[0]);
    }

    protected void c(Context context, int i10, androidx.media3.exoplayer.mediacodec.h0 h0Var, boolean z10, AudioSink audioSink, Handler handler, androidx.media3.exoplayer.audio.f0 f0Var, ArrayList<h5> arrayList) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        arrayList.add(new androidx.media3.exoplayer.audio.w1(context, t(), h0Var, z10, handler, f0Var, audioSink));
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                i11 = size + 1;
            } catch (ClassNotFoundException unused) {
            }
            try {
                arrayList.add(size, (h5) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, androidx.media3.exoplayer.audio.f0.class, AudioSink.class).newInstance(context, handler, f0Var, audioSink));
                androidx.media3.common.util.c0.h("DefaultRenderersFactory", "Loaded MidiRenderer.");
            } catch (ClassNotFoundException unused2) {
                size = i11;
                i11 = size;
            }
            try {
                try {
                    i12 = i11 + 1;
                    try {
                        arrayList.add(i11, (h5) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.f0.class, AudioSink.class).newInstance(handler, f0Var, audioSink));
                        androidx.media3.common.util.c0.h("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i11 = i12;
                        i12 = i11;
                    }
                } catch (ClassNotFoundException unused4) {
                }
                try {
                    try {
                        i13 = i12 + 1;
                    } catch (ClassNotFoundException unused5) {
                    }
                    try {
                        arrayList.add(i12, (h5) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.f0.class, AudioSink.class).newInstance(handler, f0Var, audioSink));
                        androidx.media3.common.util.c0.h("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused6) {
                        i12 = i13;
                        i13 = i12;
                    }
                    try {
                        try {
                            i14 = i13 + 1;
                        } catch (ClassNotFoundException unused7) {
                        }
                        try {
                            arrayList.add(i13, (h5) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.f0.class, AudioSink.class).newInstance(handler, f0Var, audioSink));
                            androidx.media3.common.util.c0.h("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                        } catch (ClassNotFoundException unused8) {
                            i13 = i14;
                            i14 = i13;
                        }
                        try {
                            try {
                                Class<?> cls = Class.forName("androidx.media3.decoder.iamf.IamfAudioRenderer$Builder");
                                Object objNewInstance = cls.getConstructor(AudioSink.class).newInstance(audioSink);
                                cls.getMethod("setEventHandlerAndListener", Handler.class, androidx.media3.exoplayer.audio.f0.class).invoke(objNewInstance, handler, f0Var);
                                h5 h5Var = (h5) cls.getMethod("build", null).invoke(objNewInstance, null);
                                h5Var.getClass();
                                i15 = i14 + 1;
                                try {
                                    arrayList.add(i14, h5Var);
                                    androidx.media3.common.util.c0.h("DefaultRenderersFactory", "Loaded IamfAudioRenderer.");
                                } catch (ReflectiveOperationException unused9) {
                                    i14 = i15;
                                    i15 = i14;
                                }
                            } catch (Exception e10) {
                                throw new IllegalStateException("Error instantiating IAMF extension", e10);
                            }
                        } catch (ReflectiveOperationException unused10) {
                        }
                        try {
                            arrayList.add(i15, (h5) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.f0.class, AudioSink.class).newInstance(handler, f0Var, audioSink));
                            androidx.media3.common.util.c0.h("DefaultRenderersFactory", "Loaded MpeghAudioRenderer.");
                        } catch (ClassNotFoundException unused11) {
                        } catch (Exception e11) {
                            throw new IllegalStateException("Error instantiating MPEG-H extension", e11);
                        }
                    } catch (Exception e12) {
                        throw new IllegalStateException("Error instantiating FFmpeg extension", e12);
                    }
                } catch (Exception e13) {
                    throw new IllegalStateException("Error instantiating FLAC extension", e13);
                }
            } catch (Exception e14) {
                throw new IllegalStateException("Error instantiating Opus extension", e14);
            }
        } catch (Exception e15) {
            throw new IllegalStateException("Error instantiating MIDI extension", e15);
        }
    }

    @androidx.annotation.q0
    protected AudioSink d(Context context, boolean z10, boolean z11) {
        o1.g gVar = new o1.g(context);
        gVar.q(z10);
        gVar.o(z11);
        return gVar.g();
    }

    protected void e(Context context, int i10, ArrayList<h5> arrayList) {
        arrayList.add(new androidx.media3.exoplayer.video.spherical.b());
    }

    protected void f(Context context, ArrayList<h5> arrayList) {
        g(arrayList);
    }

    @Deprecated
    protected void g(ArrayList<h5> arrayList) {
        arrayList.add(new androidx.media3.exoplayer.image.f(u(this.f52144a), null));
    }

    protected void h(Context context, androidx.media3.exoplayer.metadata.b bVar, Looper looper, int i10, ArrayList<h5> arrayList) {
        for (int i11 = 0; i11 < 4; i11++) {
            arrayList.add(new androidx.media3.exoplayer.metadata.c(bVar, looper));
        }
    }

    protected void i(Context context, Handler handler, int i10, ArrayList<h5> arrayList) {
    }

    @androidx.annotation.q0
    protected h5 j(h5 h5Var, Context context, int i10, androidx.media3.exoplayer.mediacodec.h0 h0Var, boolean z10, Handler handler, androidx.media3.exoplayer.video.r0 r0Var, long j10) {
        if (!this.f52152i || h5Var.getClass() != androidx.media3.exoplayer.video.k.class) {
            return null;
        }
        k.d dVar = new k.d(context);
        dVar.u(t());
        dVar.A(h0Var);
        dVar.s(j10);
        dVar.v(z10);
        dVar.x(handler);
        dVar.y(r0Var);
        dVar.z(50);
        dVar.r(this.f52153j);
        dVar.q(this.f52154k);
        if (Build.VERSION.SDK_INT >= 34) {
            dVar.p(this.f52155l);
        }
        return dVar.o();
    }

    protected void k(Context context, androidx.media3.exoplayer.text.h hVar, Looper looper, int i10, ArrayList<h5> arrayList) {
        arrayList.add(new androidx.media3.exoplayer.text.i(hVar, looper));
    }

    protected void l(Context context, int i10, androidx.media3.exoplayer.mediacodec.h0 h0Var, boolean z10, Handler handler, androidx.media3.exoplayer.video.r0 r0Var, long j10, ArrayList<h5> arrayList) {
        int i11;
        int i12;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        k.d dVar = new k.d(context);
        dVar.u(t());
        dVar.A(h0Var);
        dVar.s(j10);
        dVar.v(z10);
        dVar.x(handler);
        dVar.y(r0Var);
        dVar.z(50);
        dVar.r(this.f52153j);
        dVar.q(this.f52154k);
        dVar.w(this.f52156m);
        if (Build.VERSION.SDK_INT >= 34) {
            dVar.p(this.f52155l);
        }
        arrayList.add(dVar.o());
        if (i10 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i10 == 2) {
            size--;
        }
        try {
            try {
                i11 = size + 1;
                try {
                    arrayList.add(size, (h5) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, androidx.media3.exoplayer.video.r0.class, cls).newInstance(Long.valueOf(j10), handler, r0Var, 50));
                    androidx.media3.common.util.c0.h("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i11;
                    i11 = size;
                }
            } catch (ClassNotFoundException unused2) {
            }
            try {
                try {
                    i12 = i11 + 1;
                    try {
                        arrayList.add(i11, (h5) Class.forName("androidx.media3.decoder.av1.Libdav1dVideoRenderer").getConstructor(cls2, Handler.class, androidx.media3.exoplayer.video.r0.class, cls).newInstance(Long.valueOf(j10), handler, r0Var, 50));
                        androidx.media3.common.util.c0.h("DefaultRenderersFactory", "Loaded Libdav1dVideoRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i11 = i12;
                        i12 = i11;
                    }
                } catch (ClassNotFoundException unused4) {
                }
                try {
                    arrayList.add(i12, (h5) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(cls2, Handler.class, androidx.media3.exoplayer.video.r0.class, cls).newInstance(Long.valueOf(j10), handler, r0Var, 50));
                    androidx.media3.common.util.c0.h("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                } catch (ClassNotFoundException unused5) {
                } catch (Exception e10) {
                    throw new IllegalStateException("Error instantiating FFmpeg extension", e10);
                }
            } catch (Exception e11) {
                throw new IllegalStateException("Error instantiating AV1 extension", e11);
            }
        } catch (Exception e12) {
            throw new IllegalStateException("Error instantiating VP9 extension", e12);
        }
    }

    @androidx.media3.common.util.u
    @androidx.annotation.x0(34)
    @y5.a
    public m m(boolean z10) {
        this.f52155l = z10;
        return this;
    }

    @androidx.media3.common.util.u
    @y5.a
    public final m n(boolean z10) {
        this.f52152i = z10;
        return this;
    }

    @androidx.media3.common.util.u
    @y5.a
    public final m o(long j10) {
        this.f52154k = j10;
        return this;
    }

    @androidx.media3.common.util.u
    @y5.a
    public final m p(boolean z10) {
        this.f52145b.c(z10);
        return this;
    }

    @androidx.media3.common.util.u
    @y5.a
    public final m q(boolean z10) {
        this.f52153j = z10;
        return this;
    }

    @y5.a
    public final m r() {
        this.f52145b.d();
        return this;
    }

    @y5.a
    public final m s() {
        this.f52145b.e();
        return this;
    }

    protected u.b t() {
        return this.f52145b;
    }

    @y5.g
    protected c.a u(Context context) {
        return new a.b(context);
    }

    @y5.a
    public final m v(long j10) {
        this.f52147d = j10;
        return this;
    }

    @y5.a
    public final m w(boolean z10) {
        this.f52150g = z10;
        return this;
    }

    @y5.a
    public final m x(boolean z10) {
        this.f52151h = z10;
        return this;
    }

    @Deprecated
    @y5.a
    public final m y(boolean z10) {
        this.f52151h = z10;
        return this;
    }

    @y5.a
    public final m z(boolean z10) {
        this.f52148e = z10;
        return this;
    }
}