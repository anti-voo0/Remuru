package androidx.core.database.sqlite;

import android.database.sqlite.SQLiteCursor;
import android.os.Build;
import androidx.annotation.x0;

/* JADX INFO: compiled from: SQLiteCursorCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: androidx.core.database.sqlite.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SQLiteCursorCompat.java */
    @x0(28)
    static class C0339a {
        private C0339a() {
        }

        static void a(SQLiteCursor sQLiteCursor, boolean z10) {
            sQLiteCursor.setFillWindowForwardOnly(z10);
        }
    }

    private a() {
    }

    public static void a(SQLiteCursor sQLiteCursor, boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            C0339a.a(sQLiteCursor, z10);
        }
    }
}