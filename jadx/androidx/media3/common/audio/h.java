package androidx.media3.common.audio;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.audio.i;
import androidx.media3.common.util.h1;
import com.google.common.base.j0;
import com.google.common.base.s0;
import com.google.common.base.t0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;

/* JADX INFO: compiled from: AudioFocusManager.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f47699j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f47700k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f47701l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f47702m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f47703n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f47704o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f47705p = 3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f47706q = 4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f47707r = "AudioFocusManager";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final float f47708s = 0.2f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final float f47709t = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0<AudioManager> f47710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f47711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private b f47712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private androidx.media3.common.h f47713d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f47715f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i f47717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f47718i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f47716g = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f47714e = 0;

    /* JADX INFO: compiled from: AudioFocusManager.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: AudioFocusManager.java */
    public interface b {
        void e(float f10);

        void f(int i10);
    }

    public h(final Context context, Looper looper, b bVar) {
        this.f47710a = t0.b(new s0() { // from class: androidx.media3.common.audio.f
            @Override // com.google.common.base.s0
            public final Object get() {
                return m.c(context);
            }
        });
        this.f47712c = bVar;
        this.f47711b = new Handler(looper);
    }

    private void c() {
        int i10 = this.f47714e;
        if (i10 == 1 || i10 == 0 || this.f47717h == null) {
            return;
        }
        m.b(this.f47710a.get(), this.f47717h);
    }

    private static int d(@q0 androidx.media3.common.h hVar) {
        if (hVar == null) {
            return 0;
        }
        switch (hVar.f48110c) {
            case 0:
                androidx.media3.common.util.c0.n("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (hVar.f48108a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                androidx.media3.common.util.c0.n("AudioFocusManager", "Unidentified audio usage: " + hVar.f48110c);
                return 0;
            case 16:
                return 4;
        }
    }

    private void e(int i10) {
        b bVar = this.f47712c;
        if (bVar != null) {
            bVar.f(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i10) {
        if (i10 == -3 || i10 == -2) {
            if (i10 != -2 && !p()) {
                m(4);
                return;
            } else {
                e(0);
                m(3);
                return;
            }
        }
        if (i10 == -1) {
            e(-1);
            c();
            m(1);
        } else if (i10 != 1) {
            g.a("Unknown focus change type: ", i10, "AudioFocusManager");
        } else {
            m(2);
            e(1);
        }
    }

    private int j() {
        if (this.f47714e == 2) {
            return 1;
        }
        int iK = k();
        if (iK == 1 || iK == 2) {
            m(2);
            return 1;
        }
        m(1);
        return -1;
    }

    private int k() {
        i iVar = this.f47717h;
        if (iVar == null || this.f47718i) {
            i.b bVar = iVar == null ? new i.b(this.f47715f) : iVar.b();
            boolean zP = p();
            androidx.media3.common.h hVar = this.f47713d;
            hVar.getClass();
            bVar.d(hVar);
            bVar.h(zP);
            bVar.c(true);
            bVar.g(new e(this), this.f47711b);
            this.f47717h = bVar.a();
            this.f47718i = false;
        }
        return m.h(this.f47710a.get(), this.f47717h);
    }

    private void m(int i10) {
        if (this.f47714e == i10) {
            return;
        }
        this.f47714e = i10;
        float f10 = i10 == 4 ? 0.2f : 1.0f;
        if (this.f47716g == f10) {
            return;
        }
        this.f47716g = f10;
        b bVar = this.f47712c;
        if (bVar != null) {
            bVar.e(f10);
        }
    }

    private boolean n(int i10) {
        return i10 != 1 && this.f47715f == 1;
    }

    private boolean p() {
        androidx.media3.common.h hVar = this.f47713d;
        return hVar != null && hVar.f48108a == 1;
    }

    @m1
    AudioManager.OnAudioFocusChangeListener f() {
        return new e(this);
    }

    public float g() {
        return this.f47716g;
    }

    public void i() {
        this.f47712c = null;
        c();
        m(0);
    }

    public void l(@q0 androidx.media3.common.h hVar) {
        if (Objects.equals(this.f47713d, hVar)) {
            return;
        }
        this.f47713d = hVar;
        int iD = d(hVar);
        this.f47715f = iD;
        boolean z10 = true;
        if (iD != 1 && iD != 0) {
            z10 = false;
        }
        j0.e(z10, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int o(boolean z10, int i10) {
        if (!n(i10)) {
            c();
            m(0);
            return 1;
        }
        if (z10) {
            return j();
        }
        int i11 = this.f47714e;
        if (i11 != 1) {
            return i11 != 3 ? 1 : 0;
        }
        return -1;
    }
}