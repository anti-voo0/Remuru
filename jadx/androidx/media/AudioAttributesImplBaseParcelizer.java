package androidx.media;

import androidx.annotation.c1;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f47169a = versionedParcel.M(audioAttributesImplBase.f47169a, 1);
        audioAttributesImplBase.f47170b = versionedParcel.M(audioAttributesImplBase.f47170b, 2);
        audioAttributesImplBase.f47171c = versionedParcel.M(audioAttributesImplBase.f47171c, 3);
        audioAttributesImplBase.f47172d = versionedParcel.M(audioAttributesImplBase.f47172d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, VersionedParcel versionedParcel) {
        versionedParcel.j0(false, false);
        versionedParcel.M0(audioAttributesImplBase.f47169a, 1);
        versionedParcel.M0(audioAttributesImplBase.f47170b, 2);
        versionedParcel.M0(audioAttributesImplBase.f47171c, 3);
        versionedParcel.M0(audioAttributesImplBase.f47172d, 4);
    }
}