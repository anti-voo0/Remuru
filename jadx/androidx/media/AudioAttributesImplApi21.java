package androidx.media;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.os.Bundle;
import androidx.annotation.o0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(21)
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f47165c = "AudioAttributesCompat21";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static Method f47166d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AudioAttributes f47167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f47168b;

    AudioAttributesImplApi21() {
        this.f47168b = -1;
    }

    public static AudioAttributesImpl a(Bundle bundle) {
        AudioAttributes audioAttributes;
        if (bundle == null || (audioAttributes = (AudioAttributes) bundle.getParcelable("androidx.media.audio_attrs.FRAMEWORKS")) == null) {
            return null;
        }
        return new AudioAttributesImplApi21(audioAttributes, bundle.getInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", -1));
    }

    static Method b() {
        try {
            if (f47166d == null) {
                f47166d = AudioAttributes.class.getMethod("toLegacyStreamType", AudioAttributes.class);
            }
            return f47166d;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f47167a.equals(((AudioAttributesImplApi21) obj).f47167a);
        }
        return false;
    }

    @Override // androidx.media.AudioAttributesImpl
    public Object f() {
        return this.f47167a;
    }

    @Override // androidx.media.AudioAttributesImpl
    public int g() {
        int i10 = this.f47168b;
        if (i10 != -1) {
            return i10;
        }
        Method methodB = b();
        if (methodB == null) {
            return -1;
        }
        try {
            return ((Integer) methodB.invoke(null, this.f47167a)).intValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return -1;
        }
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getContentType() {
        return this.f47167a.getContentType();
    }

    @Override // androidx.media.AudioAttributesImpl
    public int getFlags() {
        return this.f47167a.getFlags();
    }

    @Override // androidx.media.AudioAttributesImpl
    public int h() {
        return this.f47168b;
    }

    public int hashCode() {
        return this.f47167a.hashCode();
    }

    @Override // androidx.media.AudioAttributesImpl
    public int i() {
        return this.f47167a.getUsage();
    }

    @Override // androidx.media.AudioAttributesImpl
    public int j() {
        return this.f47167a.getVolumeControlStream();
    }

    @Override // androidx.media.AudioAttributesImpl
    @o0
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("androidx.media.audio_attrs.FRAMEWORKS", this.f47167a);
        int i10 = this.f47168b;
        if (i10 != -1) {
            bundle.putInt("androidx.media.audio_attrs.LEGACY_STREAM_TYPE", i10);
        }
        return bundle;
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f47167a;
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes) {
        this(audioAttributes, -1);
    }

    AudioAttributesImplApi21(AudioAttributes audioAttributes, int i10) {
        this.f47167a = audioAttributes;
        this.f47168b = i10;
    }
}