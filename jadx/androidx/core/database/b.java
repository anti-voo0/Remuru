package androidx.core.database;

import android.database.CursorWindow;
import android.os.Build;
import androidx.annotation.x0;

/* JADX INFO: compiled from: CursorWindowCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: compiled from: CursorWindowCompat.java */
    @x0(28)
    static class a {
        private a() {
        }

        static CursorWindow a(String str, long j10) {
            return new CursorWindow(str, j10);
        }
    }

    private b() {
    }

    public static CursorWindow a(String str, long j10) {
        return Build.VERSION.SDK_INT >= 28 ? a.a(str, j10) : new CursorWindow(str);
    }
}