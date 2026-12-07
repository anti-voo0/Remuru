package androidx.camera.core.impl.compat;

import android.media.EncoderProfiles;
import androidx.annotation.o0;
import androidx.annotation.x0;
import androidx.camera.core.impl.k1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EncoderProfilesProxyCompatApi33Impl.java */
/* JADX INFO: loaded from: classes.dex */
@x0(33)
class c {
    private c() {
    }

    @o0
    public static k1 a(@o0 EncoderProfiles encoderProfiles) {
        return k1.b.h(encoderProfiles.getDefaultDurationSeconds(), encoderProfiles.getRecommendedFileFormat(), b(encoderProfiles.getAudioProfiles()), c(encoderProfiles.getVideoProfiles()));
    }

    @o0
    private static List<k1.a> b(@o0 List<EncoderProfiles.AudioProfile> list) {
        ArrayList arrayList = new ArrayList();
        for (EncoderProfiles.AudioProfile audioProfile : list) {
            arrayList.add(k1.a.a(audioProfile.getCodec(), audioProfile.getMediaType(), audioProfile.getBitrate(), audioProfile.getSampleRate(), audioProfile.getChannels(), audioProfile.getProfile()));
        }
        return arrayList;
    }

    @o0
    private static List<k1.c> c(@o0 List<EncoderProfiles.VideoProfile> list) {
        ArrayList arrayList = new ArrayList();
        for (EncoderProfiles.VideoProfile videoProfile : list) {
            arrayList.add(k1.c.a(videoProfile.getCodec(), videoProfile.getMediaType(), videoProfile.getBitrate(), videoProfile.getFrameRate(), videoProfile.getWidth(), videoProfile.getHeight(), videoProfile.getProfile(), videoProfile.getBitDepth(), videoProfile.getChromaSubsampling(), videoProfile.getHdrFormat()));
        }
        return arrayList;
    }
}