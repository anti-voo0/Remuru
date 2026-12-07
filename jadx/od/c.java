package od;

import android.util.Log;
import java.util.logging.Level;

/* JADX INFO: compiled from: AndroidLogger.java */
/* JADX INFO: loaded from: classes7.dex */
public class c implements org.greenrobot.eventbus.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f114558a;

    public c(String str) {
        this.f114558a = str;
    }

    private int c(Level level) {
        int iIntValue = level.intValue();
        if (iIntValue < 800) {
            return iIntValue < 500 ? 2 : 3;
        }
        if (iIntValue < 900) {
            return 4;
        }
        return iIntValue < 1000 ? 5 : 6;
    }

    @Override // org.greenrobot.eventbus.f
    public void a(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(c(level), this.f114558a, str);
        }
    }

    @Override // org.greenrobot.eventbus.f
    public void b(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            int iC = c(level);
            String str2 = this.f114558a;
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(str, "\n");
            sbA.append(Log.getStackTraceString(th));
            Log.println(iC, str2, sbA.toString());
        }
    }
}