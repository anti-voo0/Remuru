package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioTrack;
import android.os.Build;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.o1;

/* JADX INFO: compiled from: DefaultAudioTrackProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
@Deprecated
public class q1 implements o1.f {
    private AudioAttributes d(androidx.media3.common.h hVar, boolean z10) {
        return z10 ? e() : hVar.d();
    }

    private AudioAttributes e() {
        return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
    }

    @androidx.annotation.x0(29)
    private void f(AudioTrack.Builder builder, boolean z10) {
        a1.a(builder, z10);
    }

    @Override // androidx.media3.exoplayer.audio.o1.f
    public final AudioTrack b(AudioSink.a aVar, androidx.media3.common.h hVar, int i10, @androidx.annotation.q0 Context context) {
        AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(d(hVar, aVar.f50794d)).setAudioFormat(androidx.media3.common.util.r1.c0(aVar.f50792b, aVar.f50793c, aVar.f50791a)).setTransferMode(1).setBufferSizeInBytes(aVar.f50796f).setSessionId(i10);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            a1.a(sessionId, aVar.f50795e);
        }
        if (i11 >= 34 && context != null) {
            b1.a(sessionId, context);
        }
        return c(sessionId).build();
    }

    @y5.a
    protected AudioTrack.Builder c(AudioTrack.Builder builder) {
        return builder;
    }
}