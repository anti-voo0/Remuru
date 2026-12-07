package androidx.media3.exoplayer.mediacodec;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.mediacodec.f;
import androidx.media3.exoplayer.mediacodec.s0;
import androidx.media3.exoplayer.mediacodec.u;
import java.io.IOException;

/* JADX INFO: compiled from: DefaultMediaCodecAdapterFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class m implements u.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f52304h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f52305i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f52306j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f52307k = "DMCodecAdapterFactory";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final Context f52308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final com.google.common.base.s0<HandlerThread> f52309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private final com.google.common.base.s0<HandlerThread> f52310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f52311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f52312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f52313g;

    @Deprecated
    public m() {
        this.f52311e = 0;
        this.f52308b = null;
        this.f52309c = null;
        this.f52310d = null;
    }

    private boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return true;
        }
        Context context = this.f52308b;
        return context != null && i10 >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen");
    }

    @Override // androidx.media3.exoplayer.mediacodec.u.b
    public u a(u.a aVar) throws IOException {
        com.google.common.base.s0<HandlerThread> s0Var;
        int i10 = this.f52311e;
        if (i10 != 1 && (i10 != 0 || !g())) {
            return new s0.b().a(aVar);
        }
        int iN = androidx.media3.common.h1.n(aVar.f52332c.f48328p);
        androidx.media3.common.util.c0.h("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + r1.W0(iN));
        com.google.common.base.s0<HandlerThread> s0Var2 = this.f52309c;
        f.b bVar = (s0Var2 == null || (s0Var = this.f52310d) == null) ? new f.b(iN) : new f.b(s0Var2, s0Var);
        bVar.f(this.f52312f);
        bVar.g(this.f52313g);
        return bVar.a(aVar);
    }

    @androidx.media3.common.util.u
    @y5.a
    public m c(boolean z10) {
        this.f52312f = z10;
        return this;
    }

    @y5.a
    public m d() {
        this.f52311e = 2;
        return this;
    }

    @y5.a
    public m e() {
        this.f52311e = 1;
        return this;
    }

    @androidx.media3.common.util.u
    @y5.a
    public m f(boolean z10) {
        this.f52313g = z10;
        return this;
    }

    public m(Context context) {
        this(context, null, null);
    }

    public m(Context context, @androidx.annotation.q0 com.google.common.base.s0<HandlerThread> s0Var, @androidx.annotation.q0 com.google.common.base.s0<HandlerThread> s0Var2) {
        this.f52308b = context;
        this.f52311e = 0;
        this.f52312f = true;
        this.f52309c = s0Var;
        this.f52310d = s0Var2;
    }
}