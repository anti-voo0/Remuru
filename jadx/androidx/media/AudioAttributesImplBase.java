package androidx.media;

import android.os.Bundle;
import androidx.annotation.o0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f47169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f47170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f47171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f47172d;

    AudioAttributesImplBase() {
        this.f47169a = 0;
        this.f47170b = 0;
        this.f47171c = 0;
        this.f47172d = -1;
    }

    public static AudioAttributesImpl a(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return new AudioAttributesImplBase(bundle.getInt("androidx.media.audio_attrs.CONTENT_TYPE", 0), bundle.getInt("androidx.media.audio_attrs.FLAGS", 0), bundle.getInt("androidx.media.audio_attrs.USAGE", 0), bundle.getInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", -1));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f47170b == audioAttributesImplBase.getContentType() && this.f47171c == audioAttributesImplBase.getFlags() && this.f47169a == audioAttributesImplBase.i() && this.f47172d == audioAttributesImplBase.f47172d;
    }

    @Override // androidx.media.AudioAttributesImpl
    public Object f() {
        return null;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int g() {
        int i10 = this.f47172d;
        return i10 != -1 ? i10 : AudioAttributesCompat.c(false, this.f47171c, this.f47169a);
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getContentType() {
        return this.f47170b;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getFlags() {
        int i10 = this.f47171c;
        int iG = g();
        if (iG == 6) {
            i10 |= 4;
        } else if (iG == 7) {
            i10 |= 1;
        }
        return i10 & 273;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int h() {
        return this.f47172d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f47170b), Integer.valueOf(this.f47171c), Integer.valueOf(this.f47169a), Integer.valueOf(this.f47172d)});
    }

    @Override // androidx.media.AudioAttributesImpl
    public int i() {
        return this.f47169a;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int j() {
        return AudioAttributesCompat.c(true, this.f47171c, this.f47169a);
    }

    @Override // androidx.media.AudioAttributesImpl
    @o0
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("androidx.media.audio_attrs.USAGE", this.f47169a);
        bundle.putInt("androidx.media.audio_attrs.CONTENT_TYPE", this.f47170b);
        bundle.putInt("androidx.media.audio_attrs.FLAGS", this.f47171c);
        int i10 = this.f47172d;
        if (i10 != -1) {
            bundle.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", i10);
        }
        return bundle;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AudioAttributesCompat:");
        if (this.f47172d != -1) {
            sb2.append(" stream=");
            sb2.append(this.f47172d);
            sb2.append(" derived");
        }
        sb2.append(" usage=");
        sb2.append(AudioAttributesCompat.l(this.f47169a));
        sb2.append(" content=");
        sb2.append(this.f47170b);
        sb2.append(" flags=0x");
        sb2.append(Integer.toHexString(this.f47171c).toUpperCase());
        return sb2.toString();
    }

    AudioAttributesImplBase(int i10, int i11, int i12, int i13) {
        this.f47170b = i10;
        this.f47171c = i11;
        this.f47169a = i12;
        this.f47172d = i13;
    }
}