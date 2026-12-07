package ta;

import android.content.Context;
import android.os.Environment;
import de.mindpipe.android.logging.log4j.LogConfigurator;
import java.io.File;
import org.apache.log4j.Level;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f118841c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f118842d = 2097152;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f118844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f118840b = "%d - [%-6p-%c] - %m%n";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f118843e = "sand.log";

    public a(Context context) {
        this.f118844a = context;
    }

    private File a(String str) {
        try {
            externalFilesDir = d() ? this.f118844a.getExternalFilesDir(str) : null;
            if (externalFilesDir != null) {
                return externalFilesDir;
            }
            return new File("/sdcard/android/data/" + this.f118844a.getPackageName() + "/" + str);
        } catch (Exception e10) {
            e10.printStackTrace();
            return externalFilesDir;
        }
    }

    private String b() {
        return new File(a(null), "sand.log").getAbsolutePath();
    }

    private boolean d() {
        try {
            return "mounted".equals(Environment.getExternalStorageState());
        } catch (Exception unused) {
            return false;
        }
    }

    public void c(Level level) {
        try {
            LogConfigurator logConfigurator = new LogConfigurator();
            logConfigurator.setFileName(b());
            logConfigurator.setFilePattern("%d - [%-6p-%c] - %m%n");
            logConfigurator.setMaxBackupSize(2);
            logConfigurator.setMaxFileSize(2097152L);
            if (level != null) {
                logConfigurator.setRootLevel(level);
            } else {
                logConfigurator.setRootLevel(Level.ALL);
            }
            logConfigurator.setLevel("org.apache", Level.ALL);
            logConfigurator.configure();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}