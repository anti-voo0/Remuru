package androidx.camera.core.impl.compat;

import android.media.CamcorderProfile;
import androidx.annotation.o0;
import androidx.camera.core.impl.k1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EncoderProfilesProxyCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class d {
    private d() {
    }

    @o0
    public static k1 a(@o0 CamcorderProfile camcorderProfile) {
        return k1.b.h(camcorderProfile.duration, camcorderProfile.fileFormat, b(camcorderProfile), c(camcorderProfile));
    }

    @o0
    private static List<k1.a> b(@o0 CamcorderProfile camcorderProfile) {
        ArrayList arrayList = new ArrayList();
        int i10 = camcorderProfile.audioCodec;
        arrayList.add(k1.a.a(i10, k1.g(i10), camcorderProfile.audioBitRate, camcorderProfile.audioSampleRate, camcorderProfile.audioChannels, k1.a(camcorderProfile.audioCodec)));
        return arrayList;
    }

    @o0
    private static List<k1.c> c(@o0 CamcorderProfile camcorderProfile) {
        ArrayList arrayList = new ArrayList();
        int i10 = camcorderProfile.videoCodec;
        arrayList.add(k1.c.a(i10, k1.f(i10), camcorderProfile.videoBitRate, camcorderProfile.videoFrameRate, camcorderProfile.videoFrameWidth, camcorderProfile.videoFrameHeight, -1, 8, 0, 0));
        return arrayList;
    }
}