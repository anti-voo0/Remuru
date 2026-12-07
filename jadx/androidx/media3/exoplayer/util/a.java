package androidx.media3.exoplayer.util;

import android.annotation.SuppressLint;
import android.os.Looper;
import android.widget.TextView;
import androidx.annotation.q0;
import androidx.media3.common.a0;
import androidx.media3.common.b5;
import androidx.media3.common.m0;
import androidx.media3.common.m1;
import androidx.media3.common.util.h1;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.common.base.j0;
import java.util.Locale;

/* JADX INFO: compiled from: DebugTextViewHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f54449e = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExoPlayer f54450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f54451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f54452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f54453d;

    /* JADX INFO: compiled from: DebugTextViewHelper.java */
    private final class b implements m1.g, Runnable {
        private b() {
        }

        @Override // androidx.media3.common.m1.g
        public void U(boolean z10, int i10) {
            a.this.k();
        }

        @Override // androidx.media3.common.m1.g
        public void X(m1.k kVar, m1.k kVar2, int i10) {
            a.this.k();
        }

        @Override // androidx.media3.common.m1.g
        public void b0(int i10) {
            a.this.k();
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.k();
        }
    }

    public a(ExoPlayer exoPlayer, TextView textView) {
        j0.d(exoPlayer.O1() == Looper.getMainLooper());
        this.f54450a = exoPlayer;
        this.f54451b = textView;
        this.f54452c = new b();
    }

    private static String b(@q0 a0 a0Var) {
        if (a0Var == null || !a0Var.n()) {
            return "";
        }
        return " colr:" + a0Var.s();
    }

    private static String d(androidx.media3.exoplayer.e eVar) {
        if (eVar == null) {
            return "";
        }
        synchronized (eVar) {
        }
        return " sib:" + eVar.f51811d + " sb:" + eVar.f51813f + " rb:" + eVar.f51812e + " dib:" + eVar.f51815h + " db:" + eVar.f51814g + " mcdb:" + eVar.f51816i + " dk:" + eVar.f51817j;
    }

    private static String e(float f10) {
        return (f10 == -1.0f || f10 == 1.0f) ? "" : " par:".concat(String.format(Locale.US, "%.02f", Float.valueOf(f10)));
    }

    private static String g(long j10, int i10) {
        return i10 == 0 ? "N/A" : String.valueOf((long) (j10 / ((double) i10)));
    }

    @h1
    protected String a() {
        m0 m0VarI2 = this.f54450a.i2();
        androidx.media3.exoplayer.e eVarY0 = this.f54450a.Y0();
        if (m0VarI2 == null || eVarY0 == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(m0VarI2.f48328p);
        sb2.append("(id:");
        sb2.append(m0VarI2.f48313a);
        sb2.append(" hz:");
        sb2.append(m0VarI2.I);
        sb2.append(" ch:");
        sb2.append(m0VarI2.H);
        return android.support.v4.media.c.a(sb2, d(eVarY0), ")");
    }

    @h1
    protected String c() {
        return f() + h() + a();
    }

    @h1
    protected String f() {
        int playbackState = this.f54450a.getPlaybackState();
        return String.format("playWhenReady:%s playbackState:%s item:%s", Boolean.valueOf(this.f54450a.p0()), playbackState != 1 ? playbackState != 2 ? playbackState != 3 ? playbackState != 4 ? "unknown" : "ended" : "ready" : "buffering" : "idle", Integer.valueOf(this.f54450a.s2()));
    }

    @h1
    protected String h() {
        m0 m0VarB1 = this.f54450a.B1();
        b5 b5VarY1 = this.f54450a.Y1();
        androidx.media3.exoplayer.e eVarI0 = this.f54450a.I0();
        if (m0VarB1 == null || eVarI0 == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder("\n");
        sb2.append(m0VarB1.f48328p);
        sb2.append("(id:");
        sb2.append(m0VarB1.f48313a);
        sb2.append(" r:");
        sb2.append(b5VarY1.f47842a);
        sb2.append("x");
        sb2.append(b5VarY1.f47843b);
        sb2.append(b(m0VarB1.F));
        sb2.append(e(b5VarY1.f47845d));
        sb2.append(d(eVarI0));
        sb2.append(" vfpo: ");
        return android.support.v4.media.c.a(sb2, g(eVarI0.f51818k, eVarI0.f51819l), ")");
    }

    public final void i() {
        if (this.f54453d) {
            return;
        }
        this.f54453d = true;
        this.f54450a.L1(this.f54452c);
        k();
    }

    public final void j() {
        if (this.f54453d) {
            this.f54453d = false;
            this.f54450a.H1(this.f54452c);
            this.f54451b.removeCallbacks(this.f54452c);
        }
    }

    @h1
    @SuppressLint({"SetTextI18n"})
    protected final void k() {
        this.f54451b.setText(c());
        this.f54451b.removeCallbacks(this.f54452c);
        this.f54451b.postDelayed(this.f54452c, 1000L);
    }
}