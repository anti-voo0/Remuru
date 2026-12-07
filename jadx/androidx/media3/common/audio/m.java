package androidx.media3.common.audio;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Looper;
import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: AudioManagerCompat.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f47738a = "AudioManagerCompat";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f47739b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f47740c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f47741d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f47742e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f47743f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private static AudioManager f47744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Context f47745h;

    /* JADX INFO: compiled from: AudioManagerCompat.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private m() {
    }

    public static /* synthetic */ void a(Context context, androidx.media3.common.util.p pVar) {
        f47744g = (AudioManager) context.getSystemService("audio");
        pVar.g();
    }

    public static int b(AudioManager audioManager, i iVar) {
        return audioManager.abandonAudioFocusRequest(iVar.d());
    }

    public static synchronized AudioManager c(Context context) {
        try {
            final Context applicationContext = context.getApplicationContext();
            if (f47745h != applicationContext) {
                f47744g = null;
            }
            AudioManager audioManager = f47744g;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                final androidx.media3.common.util.p pVar = new androidx.media3.common.util.p();
                androidx.media3.common.util.c.a().execute(new Runnable() { // from class: androidx.media3.common.audio.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        m.a(applicationContext, pVar);
                    }
                });
                pVar.c();
                AudioManager audioManager2 = f47744g;
                audioManager2.getClass();
                return audioManager2;
            }
            AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService("audio");
            f47744g = audioManager3;
            audioManager3.getClass();
            return audioManager3;
        } catch (Throwable th) {
            throw th;
        }
    }

    @androidx.annotation.g0(from = 0)
    public static int d(AudioManager audioManager, int i10) {
        return audioManager.getStreamMaxVolume(i10);
    }

    @androidx.annotation.g0(from = 0)
    public static int e(AudioManager audioManager, int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            return audioManager.getStreamMinVolume(i10);
        }
        return 0;
    }

    public static int f(AudioManager audioManager, int i10) {
        try {
            return audioManager.getStreamVolume(i10);
        } catch (RuntimeException e10) {
            androidx.media3.common.util.c0.o("AudioManagerCompat", "Could not retrieve stream volume for stream type " + i10, e10);
            return audioManager.getStreamMaxVolume(i10);
        }
    }

    public static boolean g(AudioManager audioManager, int i10) {
        return audioManager.isStreamMute(i10);
    }

    public static int h(AudioManager audioManager, i iVar) {
        return audioManager.requestAudioFocus(iVar.d());
    }
}