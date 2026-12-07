package androidx.media;

import android.media.AudioAttributes;
import android.os.Bundle;
import android.util.SparseIntArray;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.y4;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class AudioAttributesCompat implements androidx.versionedparcelable.g {
    private static final SparseIntArray A;
    static boolean B = false;
    private static final int[] C;
    public static final int D = 1;
    static final int E = 2;
    static final int F = 4;
    static final int G = 8;
    public static final int H = 16;
    static final int I = 32;
    static final int J = 64;
    static final int K = 128;
    static final int L = 256;
    static final int M = 512;
    static final int N = 1023;
    static final int O = 273;
    static final int P = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f47132c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f47133d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f47134e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f47135f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f47136g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f47137h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f47138i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f47139j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f47140k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f47141l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f47142m = 5;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f47143n = 6;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f47144o = 7;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f47145p = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f47146q = 9;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f47147r = 10;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f47148s = 11;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f47149t = 12;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f47150u = 13;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f47151v = 14;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f47152w = 15;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f47153x = 16;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f47154y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f47155z = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    AudioAttributesImpl f47156a;
    static final String Q = "androidx.media.audio_attrs.FRAMEWORKS";
    static final String R = "androidx.media.audio_attrs.USAGE";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f47131b = "AudioAttributesCompat";
    static final String S = "androidx.media.audio_attrs.CONTENT_TYPE";
    static final String T = "androidx.media.audio_attrs.FLAGS";
    static final String U = "androidx.media.audio_attrs.LEGACY_STREAM_TYPE";

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @c1({c1.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f47157a = 6;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f47158b = 7;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f47159c = 9;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f47160d = 10;

        private c() {
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
        C = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 16};
    }

    AudioAttributesCompat() {
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static AudioAttributesCompat a(Bundle bundle) {
        AudioAttributesImpl audioAttributesImplA = AudioAttributesImplApi21.a(bundle);
        if (audioAttributesImplA == null) {
            return null;
        }
        return new AudioAttributesCompat(audioAttributesImplA);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static void b(boolean z10) {
        B = z10;
    }

    static int c(boolean z10, int i10, int i11) {
        if ((i10 & 1) == 1) {
            return z10 ? 1 : 7;
        }
        if ((i10 & 4) == 4) {
            return z10 ? 0 : 6;
        }
        switch (i11) {
            case 0:
                return z10 ? Integer.MIN_VALUE : 3;
            case 1:
            case 12:
            case 14:
            case 16:
                return 3;
            case 2:
                return 0;
            case 3:
                return z10 ? 0 : 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 13:
                return 1;
            case 15:
            default:
                if (z10) {
                    throw new IllegalArgumentException(y4.a("Unknown usage value ", i11, " in audio attributes"));
                }
                return 3;
        }
    }

    static int d(boolean z10, AudioAttributesCompat audioAttributesCompat) {
        return c(z10, audioAttributesCompat.getFlags(), audioAttributesCompat.i());
    }

    static int k(int i10) {
        switch (i10) {
        }
        return 2;
    }

    static String l(int i10) {
        switch (i10) {
            case 0:
                return "USAGE_UNKNOWN";
            case 1:
                return "USAGE_MEDIA";
            case 2:
                return "USAGE_VOICE_COMMUNICATION";
            case 3:
                return "USAGE_VOICE_COMMUNICATION_SIGNALLING";
            case 4:
                return "USAGE_ALARM";
            case 5:
                return "USAGE_NOTIFICATION";
            case 6:
                return "USAGE_NOTIFICATION_RINGTONE";
            case 7:
                return "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
            case 8:
                return "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
            case 9:
                return "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
            case 10:
                return "USAGE_NOTIFICATION_EVENT";
            case 11:
                return "USAGE_ASSISTANCE_ACCESSIBILITY";
            case 12:
                return "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
            case 13:
                return "USAGE_ASSISTANCE_SONIFICATION";
            case 14:
                return "USAGE_GAME";
            case 15:
            default:
                return android.support.v4.media.a.a("unknown usage ", i10);
            case 16:
                return "USAGE_ASSISTANT";
        }
    }

    @q0
    public static AudioAttributesCompat m(@o0 Object obj) {
        if (B) {
            return null;
        }
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21((AudioAttributes) obj, -1);
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f47156a = audioAttributesImplApi21;
        return audioAttributesCompat;
    }

    @q0
    public Object e() {
        return this.f47156a.f();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f47156a;
        return audioAttributesImpl == null ? audioAttributesCompat.f47156a == null : audioAttributesImpl.equals(audioAttributesCompat.f47156a);
    }

    public int g() {
        return this.f47156a.g();
    }

    public int getContentType() {
        return this.f47156a.getContentType();
    }

    public int getFlags() {
        return this.f47156a.getFlags();
    }

    int h() {
        return this.f47156a.h();
    }

    public int hashCode() {
        return this.f47156a.hashCode();
    }

    public int i() {
        return this.f47156a.i();
    }

    public int j() {
        return this.f47156a.j();
    }

    @c1({c1.a.LIBRARY_GROUP})
    @o0
    public Bundle toBundle() {
        return this.f47156a.toBundle();
    }

    public String toString() {
        return this.f47156a.toString();
    }

    AudioAttributesCompat(AudioAttributesImpl audioAttributesImpl) {
        this.f47156a = audioAttributesImpl;
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f47161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f47162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f47163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f47164d;

        public d() {
            this.f47161a = 0;
            this.f47162b = 0;
            this.f47163c = 0;
            this.f47164d = -1;
        }

        public AudioAttributesCompat a() {
            AudioAttributesImpl audioAttributesImplBase;
            if (AudioAttributesCompat.B) {
                audioAttributesImplBase = new AudioAttributesImplBase(this.f47162b, this.f47163c, this.f47161a, this.f47164d);
            } else {
                AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f47162b).setFlags(this.f47163c).setUsage(this.f47161a);
                int i10 = this.f47164d;
                if (i10 != -1) {
                    usage.setLegacyStreamType(i10);
                }
                audioAttributesImplBase = new AudioAttributesImplApi21(usage.build(), this.f47164d);
            }
            return new AudioAttributesCompat(audioAttributesImplBase);
        }

        public d b(int i10) {
            if (i10 == 0 || i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                this.f47162b = i10;
                return this;
            }
            this.f47161a = 0;
            return this;
        }

        public d c(int i10) {
            this.f47163c = (i10 & 1023) | this.f47163c;
            return this;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        d d(int i10) {
            switch (i10) {
                case 0:
                    this.f47162b = 1;
                    break;
                case 1:
                    this.f47162b = 4;
                    break;
                case 2:
                    this.f47162b = 4;
                    break;
                case 3:
                    this.f47162b = 2;
                    break;
                case 4:
                    this.f47162b = 4;
                    break;
                case 5:
                    this.f47162b = 4;
                    break;
                case 6:
                    this.f47162b = 1;
                    this.f47163c |= 4;
                    break;
                case 7:
                    this.f47163c = 1 | this.f47163c;
                    this.f47162b = 4;
                    break;
                case 8:
                    this.f47162b = 4;
                    break;
                case 9:
                    this.f47162b = 4;
                    break;
                case 10:
                    this.f47162b = 1;
                    break;
            }
            this.f47161a = AudioAttributesCompat.k(i10);
            return this;
        }

        public d e(int i10) {
            if (i10 == 10) {
                throw new IllegalArgumentException("STREAM_ACCESSIBILITY is not a legacy stream type that was used for audio playback");
            }
            this.f47164d = i10;
            return d(i10);
        }

        public d f(int i10) {
            switch (i10) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    this.f47161a = i10;
                    break;
                case 16:
                    if (!AudioAttributesCompat.B) {
                        this.f47161a = i10;
                    } else {
                        this.f47161a = 12;
                    }
                    break;
                default:
                    this.f47161a = 0;
                    break;
            }
            return this;
        }

        public d(AudioAttributesCompat audioAttributesCompat) {
            this.f47161a = 0;
            this.f47162b = 0;
            this.f47163c = 0;
            this.f47164d = -1;
            this.f47161a = audioAttributesCompat.i();
            this.f47162b = audioAttributesCompat.getContentType();
            this.f47163c = audioAttributesCompat.getFlags();
            this.f47164d = audioAttributesCompat.h();
        }
    }
}