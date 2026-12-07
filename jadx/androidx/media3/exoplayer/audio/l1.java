package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;
import androidx.media3.exoplayer.audio.o1;
import androidx.media3.exoplayer.audio.q;

/* JADX INFO: compiled from: DefaultAudioOffloadSupportProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class l1 implements o1.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f51014c = "offloadVariableRateSupported";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    private final Context f51015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f51016b;

    public l1() {
        this(null);
    }

    @androidx.annotation.x0(29)
    private static q b(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
        if (!AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return q.f51124d;
        }
        q.b bVar = new q.b();
        bVar.e(true);
        bVar.g(z10);
        return bVar.d();
    }

    @androidx.annotation.x0(31)
    private static q c(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
        int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (playbackOffloadSupport == 0) {
            return q.f51124d;
        }
        q.b bVar = new q.b();
        boolean z11 = Build.VERSION.SDK_INT > 32 && playbackOffloadSupport == 2;
        bVar.e(true);
        bVar.f(z11);
        bVar.g(z10);
        return bVar.d();
    }

    @androidx.annotation.x0(33)
    private static q d(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
        int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(audioFormat, audioAttributes);
        if ((directPlaybackSupport & 1) == 0) {
            return q.f51124d;
        }
        boolean z11 = (directPlaybackSupport & 3) == 3;
        q.b bVar = new q.b();
        bVar.e(true);
        bVar.f(z11);
        bVar.g(z10);
        return bVar.d();
    }

    private boolean e(@androidx.annotation.q0 Context context) {
        Boolean bool = this.f51016b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context != null) {
            String parameters = androidx.media3.common.audio.m.c(context).getParameters("offloadVariableRateSupported");
            this.f51016b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
        } else {
            this.f51016b = Boolean.FALSE;
        }
        return this.f51016b.booleanValue();
    }

    @Override // androidx.media3.exoplayer.audio.o1.b
    public q a(androidx.media3.common.m0 m0Var, androidx.media3.common.h hVar) {
        m0Var.getClass();
        hVar.getClass();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || m0Var.I == -1) {
            return q.f51124d;
        }
        boolean zE = e(this.f51015a);
        String str = m0Var.f48328p;
        str.getClass();
        int iG = androidx.media3.common.h1.g(str, m0Var.f48323k);
        if (iG == 0 || i10 < androidx.media3.common.util.r1.a0(iG)) {
            return q.f51124d;
        }
        int iD0 = androidx.media3.common.util.r1.d0(m0Var.H);
        if (iD0 == 0) {
            return q.f51124d;
        }
        try {
            AudioFormat audioFormatC0 = androidx.media3.common.util.r1.c0(m0Var.I, iD0, iG);
            return i10 >= 33 ? d(audioFormatC0, hVar.d(), zE) : i10 >= 31 ? c(audioFormatC0, hVar.d(), zE) : b(audioFormatC0, hVar.d(), zE);
        } catch (IllegalArgumentException unused) {
            return q.f51124d;
        }
    }

    public l1(@androidx.annotation.q0 Context context) {
        this.f51015a = context == null ? null : context.getApplicationContext();
    }
}