package androidx.media3.common;

import android.annotation.SuppressLint;
import android.media.AudioAttributes;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: compiled from: AudioAttributes.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f48100i = new e().a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f48101j = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f48102k = Integer.toString(1, 36);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f48103l = Integer.toString(2, 36);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f48104m = Integer.toString(3, 36);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f48105n = Integer.toString(4, 36);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f48106o = Integer.toString(5, 36);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f48107p = Integer.toString(6, 36);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f48109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f48111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f48112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public final boolean f48113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public final boolean f48114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private AudioAttributes f48115h;

    /* JADX INFO: compiled from: AudioAttributes.java */
    @androidx.annotation.x0(29)
    private static final class b {
        private b() {
        }

        static void a(AudioAttributes.Builder builder, boolean z10) {
            builder.setHapticChannelsMuted(z10);
        }

        @SuppressLint({"WrongConstant"})
        public static void b(AudioAttributes.Builder builder, int i10) {
            builder.setAllowedCapturePolicy(i10);
        }

        private static void c(AudioAttributes.Builder builder, boolean z10) {
            builder.setHapticChannelsMuted(z10);
        }
    }

    /* JADX INFO: compiled from: AudioAttributes.java */
    @androidx.annotation.x0(32)
    private static final class c {
        private c() {
        }

        public static void a(AudioAttributes.Builder builder, boolean z10) {
            builder.setIsContentSpatialized(z10);
        }

        @SuppressLint({"WrongConstant"})
        public static void b(AudioAttributes.Builder builder, int i10) {
            builder.setSpatializationBehavior(i10);
        }
    }

    /* JADX INFO: compiled from: AudioAttributes.java */
    @Deprecated
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioAttributes f48116a;

        private d(AudioAttributes audioAttributes) {
            this.f48116a = audioAttributes;
        }
    }

    /* JADX INFO: compiled from: AudioAttributes.java */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f48117a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f48118b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f48119c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f48120d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f48121e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f48122f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f48123g = true;

        public h a() {
            return new h(this.f48117a, this.f48118b, this.f48119c, this.f48120d, this.f48121e, this.f48122f, this.f48123g);
        }

        @y5.a
        public e b(int i10) {
            this.f48120d = i10;
            return this;
        }

        @y5.a
        public e c(int i10) {
            this.f48117a = i10;
            return this;
        }

        @y5.a
        public e d(int i10) {
            this.f48118b = i10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public e e(boolean z10) {
            this.f48123g = z10;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public e f(boolean z10) {
            this.f48122f = z10;
            return this;
        }

        @y5.a
        public e g(int i10) {
            this.f48121e = i10;
            return this;
        }

        @y5.a
        public e h(int i10) {
            this.f48119c = i10;
            return this;
        }
    }

    @androidx.media3.common.util.h1
    public static h a(Bundle bundle) {
        e eVar = new e();
        String str = f48101j;
        if (bundle.containsKey(str)) {
            eVar.c(bundle.getInt(str));
        }
        String str2 = f48102k;
        if (bundle.containsKey(str2)) {
            eVar.d(bundle.getInt(str2));
        }
        String str3 = f48103l;
        if (bundle.containsKey(str3)) {
            eVar.h(bundle.getInt(str3));
        }
        String str4 = f48104m;
        if (bundle.containsKey(str4)) {
            eVar.b(bundle.getInt(str4));
        }
        String str5 = f48105n;
        if (bundle.containsKey(str5)) {
            eVar.g(bundle.getInt(str5));
        }
        String str6 = f48106o;
        if (bundle.containsKey(str6)) {
            eVar.f(bundle.getBoolean(str6));
        }
        String str7 = f48107p;
        if (bundle.containsKey(str7)) {
            eVar.e(bundle.getBoolean(str7));
        }
        return eVar.a();
    }

    @SuppressLint({"WrongConstant"})
    public static h b(AudioAttributes audioAttributes) {
        e eVar = new e();
        eVar.c(audioAttributes.getContentType());
        eVar.d(audioAttributes.getFlags());
        eVar.h(audioAttributes.getUsage());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            eVar.b(audioAttributes.getAllowedCapturePolicy());
            eVar.e(audioAttributes.areHapticChannelsMuted());
        }
        if (i10 >= 32) {
            eVar.g(audioAttributes.getSpatializationBehavior());
            eVar.f(audioAttributes.isContentSpatialized());
        }
        return eVar.a();
    }

    private int f() {
        try {
            int volumeControlStream = d().getVolumeControlStream();
            if (volumeControlStream == Integer.MIN_VALUE) {
                return 3;
            }
            return volumeControlStream;
        } catch (RuntimeException unused) {
            return 3;
        }
    }

    @Deprecated
    public d c() {
        return new d(d());
    }

    public AudioAttributes d() {
        if (this.f48115h == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f48108a).setFlags(this.f48109b).setUsage(this.f48110c);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 29) {
                usage.setAllowedCapturePolicy(this.f48111d);
                usage.setHapticChannelsMuted(this.f48114g);
            }
            if (i10 >= 32) {
                usage.setSpatializationBehavior(this.f48112e);
                usage.setIsContentSpatialized(this.f48113f);
            }
            this.f48115h = usage.build();
        }
        return this.f48115h;
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public int e() {
        return f();
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h.class == obj.getClass()) {
            h hVar = (h) obj;
            if (this.f48108a == hVar.f48108a && this.f48109b == hVar.f48109b && this.f48110c == hVar.f48110c && this.f48111d == hVar.f48111d && this.f48112e == hVar.f48112e && this.f48113f == hVar.f48113f && this.f48114g == hVar.f48114g) {
                return true;
            }
        }
        return false;
    }

    public int g() {
        return f();
    }

    @androidx.media3.common.util.h1
    public Bundle h() {
        Bundle bundle = new Bundle();
        int i10 = this.f48108a;
        if (i10 != 0) {
            bundle.putInt(f48101j, i10);
        }
        int i11 = this.f48109b;
        if (i11 != 0) {
            bundle.putInt(f48102k, i11);
        }
        int i12 = this.f48110c;
        if (i12 != 1) {
            bundle.putInt(f48103l, i12);
        }
        int i13 = this.f48111d;
        if (i13 != 1) {
            bundle.putInt(f48104m, i13);
        }
        int i14 = this.f48112e;
        if (i14 != 0) {
            bundle.putInt(f48105n, i14);
        }
        boolean z10 = this.f48113f;
        if (z10) {
            bundle.putBoolean(f48106o, z10);
        }
        boolean z11 = this.f48114g;
        if (!z11) {
            bundle.putBoolean(f48107p, z11);
        }
        return bundle;
    }

    public int hashCode() {
        return ((((((((((((527 + this.f48108a) * 31) + this.f48109b) * 31) + this.f48110c) * 31) + this.f48111d) * 31) + this.f48112e) * 31) + (this.f48113f ? 1 : 0)) * 31) + (this.f48114g ? 1 : 0);
    }

    private h(int i10, int i11, int i12, int i13, int i14, boolean z10, boolean z11) {
        this.f48108a = i10;
        this.f48109b = i11;
        this.f48110c = i12;
        this.f48111d = i13;
        this.f48112e = i14;
        this.f48113f = z10;
        this.f48114g = z11;
    }
}