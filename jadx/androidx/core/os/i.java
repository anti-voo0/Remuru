package androidx.core.os;

import android.os.Environment;
import androidx.annotation.x0;
import java.io.File;

/* JADX INFO: compiled from: EnvironmentCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final String f43226a = "unknown";

    /* JADX INFO: compiled from: EnvironmentCompat.java */
    @x0(21)
    static class a {
        private a() {
        }

        static String a(File file) {
            return Environment.getExternalStorageState(file);
        }
    }

    private i() {
    }

    public static String a(File file) {
        return Environment.getExternalStorageState(file);
    }
}