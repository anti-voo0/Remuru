package androidx.media3.exoplayer.util;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import com.google.common.collect.k6;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: SpatializerWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
@x0(32)
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final Spatializer f54490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f54491b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private final Handler f54492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private final Spatializer$OnSpatializerStateChangedListener f54493d;

    /* JADX INFO: compiled from: SpatializerWrapper.java */
    class a implements Spatializer$OnSpatializerStateChangedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f54494a;

        a(Runnable runnable) {
            this.f54494a = runnable;
        }

        public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z10) {
            this.f54494a.run();
        }

        public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z10) {
            this.f54494a.run();
        }
    }

    public n(@q0 Context context, @q0 Runnable runnable, @q0 Boolean bool) {
        AudioManager audioManagerC = context == null ? null : androidx.media3.common.audio.m.c(context);
        if (audioManagerC == null || (bool != null && bool.booleanValue())) {
            this.f54490a = null;
            this.f54491b = false;
            this.f54492c = null;
            this.f54493d = null;
            return;
        }
        Spatializer spatializer = audioManagerC.getSpatializer();
        this.f54490a = spatializer;
        this.f54491b = spatializer.getImmersiveAudioLevel() != 0;
        if (runnable == null) {
            this.f54492c = null;
            this.f54493d = null;
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        Handler handler = new Handler(looperMyLooper);
        this.f54492c = handler;
        a aVar = new a(runnable);
        this.f54493d = aVar;
        Objects.requireNonNull(handler);
        spatializer.addOnSpatializerStateChangedListener(new androidx.emoji2.text.a(handler), aVar);
    }

    public boolean a(androidx.media3.common.h hVar, m0 m0Var) {
        int i10;
        if (!f()) {
            return false;
        }
        if (Objects.equals(m0Var.f48328p, "audio/eac3-joc")) {
            i10 = m0Var.H;
            if (i10 == 16) {
                i10 = 12;
            }
        } else if (Objects.equals(m0Var.f48328p, "audio/iamf")) {
            i10 = m0Var.H;
            if (i10 == -1) {
                i10 = 6;
            }
        } else if (Objects.equals(m0Var.f48328p, "audio/ac4")) {
            i10 = m0Var.H;
            if (i10 == 18 || i10 == 21) {
                i10 = 24;
            }
        } else {
            i10 = m0Var.H;
        }
        int iD0 = r1.d0(i10);
        if (iD0 == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iD0);
        int i11 = m0Var.I;
        if (i11 != -1) {
            channelMask.setSampleRate(i11);
        }
        Spatializer spatializer = this.f54490a;
        spatializer.getClass();
        return e.a(spatializer).canBeSpatialized(hVar.d(), channelMask.build());
    }

    public List<Integer> b() {
        if (!f()) {
            return k6.I();
        }
        if (Build.VERSION.SDK_INT < 36) {
            return k6.J(252);
        }
        Spatializer spatializer = this.f54490a;
        spatializer.getClass();
        return e.a(spatializer).getSpatializedChannelMasks();
    }

    public boolean c() {
        Spatializer spatializer = this.f54490a;
        return spatializer != null && spatializer.isAvailable();
    }

    public boolean d() {
        Spatializer spatializer = this.f54490a;
        return spatializer != null && spatializer.isEnabled();
    }

    public boolean e() {
        return this.f54491b;
    }

    public boolean f() {
        return this.f54490a != null && this.f54491b && c() && d();
    }

    public void g() {
        Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener;
        Spatializer spatializer = this.f54490a;
        if (spatializer == null || (spatializer$OnSpatializerStateChangedListener = this.f54493d) == null || this.f54492c == null) {
            return;
        }
        spatializer.removeOnSpatializerStateChangedListener(spatializer$OnSpatializerStateChangedListener);
        this.f54492c.removeCallbacksAndMessages(null);
    }
}