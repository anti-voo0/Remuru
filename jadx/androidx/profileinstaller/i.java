package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import androidx.annotation.c1;
import androidx.annotation.n1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ProfileInstaller.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {
    public static final int A = 14;
    public static final int B = 15;
    public static final int C = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f61184a = "dexopt/baseline.prof";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f61185b = "ProfileInstaller";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f61186c = "/data/misc/profiles/cur/0";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f61187d = "primary.prof";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f61188e = "dexopt/baseline.profm";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f61189f = "profileinstaller_profileWrittenFor_lastUpdateTime.dat";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final d f61190g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @o0
    static final d f61191h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f61192i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f61193j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f61194k = 3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f61195l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f61196m = 5;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f61197n = 1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f61198o = 2;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f61199p = 3;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f61200q = 4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f61201r = 5;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f61202s = 6;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f61203t = 7;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f61204u = 8;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f61205v = 9;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f61206w = 10;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f61207x = 11;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f61208y = 12;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f61209z = 13;

    /* JADX INFO: compiled from: ProfileInstaller.java */
    class a implements d {
        a() {
        }

        @Override // androidx.profileinstaller.i.d
        public void a(int i10, @q0 Object obj) {
        }

        @Override // androidx.profileinstaller.i.d
        public void b(int i10, @q0 Object obj) {
        }
    }

    /* JADX INFO: compiled from: ProfileInstaller.java */
    class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final String f61210a = "ProfileInstaller";

        b() {
        }

        @Override // androidx.profileinstaller.i.d
        public void a(int i10, @q0 Object obj) {
            if (i10 == 6 || i10 == 7 || i10 == 8) {
            }
        }

        @Override // androidx.profileinstaller.i.d
        public void b(int i10, @q0 Object obj) {
        }
    }

    /* JADX INFO: compiled from: ProfileInstaller.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: ProfileInstaller.java */
    public interface d {
        void a(int i10, @q0 Object obj);

        void b(int i10, @q0 Object obj);
    }

    /* JADX INFO: compiled from: ProfileInstaller.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    private i() {
    }

    @c1({c1.a.LIBRARY})
    static boolean c(@o0 File file) {
        return new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
    }

    @n1
    static void d(@o0 Context context, @o0 Executor executor, @o0 d dVar) {
        c(context.getFilesDir());
        h(executor, dVar, 11, null);
    }

    static void e(@o0 Executor executor, @o0 final d dVar, final int i10, @q0 final Object obj) {
        executor.execute(new Runnable() { // from class: androidx.profileinstaller.h
            @Override // java.lang.Runnable
            public final void run() {
                dVar.b(i10, obj);
            }
        });
    }

    @n1
    @c1({c1.a.LIBRARY})
    static boolean f(PackageInfo packageInfo, File file, d dVar) {
        File file2 = new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
        if (!file2.exists()) {
            return false;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file2));
            try {
                long j10 = dataInputStream.readLong();
                dataInputStream.close();
                boolean z10 = j10 == packageInfo.lastUpdateTime;
                if (z10) {
                    dVar.a(2, null);
                }
                return z10;
            } finally {
            }
        } catch (IOException unused) {
            return false;
        }
    }

    @c1({c1.a.LIBRARY})
    static void g(@o0 PackageInfo packageInfo, @o0 File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    static void h(@o0 Executor executor, @o0 final d dVar, final int i10, @q0 final Object obj) {
        executor.execute(new Runnable() { // from class: androidx.profileinstaller.g
            @Override // java.lang.Runnable
            public final void run() {
                dVar.a(i10, obj);
            }
        });
    }

    private static boolean i(@o0 AssetManager assetManager, @o0 String str, @o0 PackageInfo packageInfo, @o0 File file, @o0 String str2, @o0 Executor executor, @o0 d dVar) {
        androidx.profileinstaller.c cVar = new androidx.profileinstaller.c(assetManager, executor, dVar, str2, "dexopt/baseline.prof", "dexopt/baseline.profm", new File(new File("/data/misc/profiles/cur/0", str), "primary.prof"));
        if (!cVar.e()) {
            return false;
        }
        boolean zM = cVar.h().l().m();
        if (zM) {
            g(packageInfo, file);
        }
        return zM;
    }

    @n1
    public static void j(@o0 Context context) {
        l(context, new androidx.media3.exoplayer.dash.offline.b(), f61190g, false);
    }

    @n1
    public static void k(@o0 Context context, @o0 Executor executor, @o0 d dVar) {
        l(context, executor, dVar, false);
    }

    @n1
    static void l(@o0 Context context, @o0 Executor executor, @o0 d dVar, boolean z10) {
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z11 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z10 && f(packageInfo, filesDir, dVar)) {
                context.getPackageName();
                n.e(context, false);
                return;
            }
            context.getPackageName();
            if (i(assets, packageName, packageInfo, filesDir, name, executor, dVar) && z10) {
                z11 = true;
            }
            n.e(context, z11);
        } catch (PackageManager.NameNotFoundException e10) {
            dVar.a(7, e10);
            n.e(context, false);
        }
    }

    @n1
    static void m(@o0 Context context, @o0 Executor executor, @o0 d dVar) {
        try {
            g(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
            h(executor, dVar, 10, null);
        } catch (PackageManager.NameNotFoundException e10) {
            h(executor, dVar, 7, e10);
        }
    }
}