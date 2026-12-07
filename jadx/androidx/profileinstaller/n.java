package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.n1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import com.google.common.util.concurrent.t1;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: compiled from: ProfileVerifier.java */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f61224a = "/data/misc/profiles/ref/";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f61225b = "/data/misc/profiles/cur/0/";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f61226c = "primary.prof";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f61227d = "profileInstalled";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f61230g = "ProfileVerifier";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final androidx.concurrent.futures.g<c> f61228e = androidx.concurrent.futures.g.u();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f61229f = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    private static c f61231h = null;

    /* JADX INFO: compiled from: ProfileVerifier.java */
    @x0(33)
    private static class a {
        private a() {
        }

        static PackageInfo a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    /* JADX INFO: compiled from: ProfileVerifier.java */
    @c1({c1.a.LIBRARY})
    static class b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f61232e = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f61233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f61234b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f61235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f61236d;

        b(int i10, int i11, long j10, long j11) {
            this.f61233a = i10;
            this.f61234b = i11;
            this.f61235c = j10;
            this.f61236d = j11;
        }

        static b a(@o0 File file) throws IOException {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } finally {
            }
        }

        void b(@o0 File file) throws IOException {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f61233a);
                dataOutputStream.writeInt(this.f61234b);
                dataOutputStream.writeLong(this.f61235c);
                dataOutputStream.writeLong(this.f61236d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f61234b == bVar.f61234b && this.f61235c == bVar.f61235c && this.f61233a == bVar.f61233a && this.f61236d == bVar.f61236d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f61234b), Long.valueOf(this.f61235c), Integer.valueOf(this.f61233a), Long.valueOf(this.f61236d));
        }
    }

    /* JADX INFO: compiled from: ProfileVerifier.java */
    public static class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f61237e = 16;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f61238f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @Deprecated
        public static final int f61239g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f61240h = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f61241i = 2;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final int f61242j = 3;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f61243k = 65536;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final int f61244l = 131072;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f61245m = 196608;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f61246n = 262144;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f61247o = 327680;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f61248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f61249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f61250c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f61251d;

        /* JADX INFO: compiled from: ProfileVerifier.java */
        @c1({c1.a.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        c(int i10, boolean z10, boolean z11, boolean z12) {
            this.f61248a = i10;
            this.f61250c = z11;
            this.f61249b = z10;
            this.f61251d = z12;
        }

        public boolean a() {
            return this.f61251d;
        }

        public int b() {
            return this.f61248a;
        }

        public boolean c() {
            return this.f61250c;
        }

        public boolean d() {
            return this.f61249b;
        }
    }

    private n() {
    }

    @o0
    public static t1<c> a() {
        return f61228e;
    }

    private static long b(Context context) throws PackageManager.NameNotFoundException {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static c c(int i10, boolean z10, boolean z11, boolean z12) {
        c cVar = new c(i10, z10, z11, z12);
        f61231h = cVar;
        f61228e.p(cVar);
        return f61231h;
    }

    @n1
    @o0
    public static c d(@o0 Context context) {
        return e(context, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    @n1
    @c1({c1.a.LIBRARY})
    @o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static c e(@o0 Context context, boolean z10) {
        int i10;
        boolean z11;
        int i11;
        boolean z12;
        long length;
        boolean z13;
        File file;
        b bVarA;
        b bVar;
        int i12;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        c cVar;
        if (!z10 && (cVar = f61231h) != null) {
            return cVar;
        }
        synchronized (f61229f) {
            if (z10) {
                i10 = 0;
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                if (assetFileDescriptorOpenFd.getLength() <= 0) {
                }
                assetFileDescriptorOpenFd.close();
                i11 = Build.VERSION.SDK_INT;
                if (i11 >= 28) {
                    File file2 = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    if (file2.exists()) {
                        File file3 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                        length = file3.length();
                        if (file3.exists()) {
                            long jB = b(context);
                            file = new File(context.getFilesDir(), "profileInstalled");
                            if (file.exists()) {
                            }
                            if (bVarA == null) {
                                if (z11) {
                                }
                            }
                            if (z10) {
                                i10 = 2;
                            }
                            if (bVarA != null) {
                                i10 = 3;
                            }
                            int i13 = i10;
                            bVar = new b(1, i13, jB, length);
                            if (bVarA != null) {
                                bVar.b(file);
                            }
                            return c(i13, z12, z13, z11);
                        }
                    }
                }
                return c(262144, false, false, z11);
            }
            c cVar2 = f61231h;
            if (cVar2 != null) {
                return cVar2;
            }
            i10 = 0;
            try {
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                try {
                    z11 = assetFileDescriptorOpenFd.getLength() <= 0;
                    assetFileDescriptorOpenFd.close();
                } finally {
                }
            } catch (IOException unused) {
                z11 = false;
            }
            i11 = Build.VERSION.SDK_INT;
            if (i11 >= 28 && i11 != 30) {
                File file22 = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length22 = file22.length();
                z12 = !file22.exists() && length22 > 0;
                File file32 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                length = file32.length();
                z13 = !file32.exists() && length > 0;
                try {
                    long jB2 = b(context);
                    file = new File(context.getFilesDir(), "profileInstalled");
                    if (file.exists()) {
                        bVarA = null;
                    } else {
                        try {
                            bVarA = b.a(file);
                        } catch (IOException unused2) {
                            return c(131072, z12, z13, z11);
                        }
                    }
                    if (bVarA == null && bVarA.f61235c == jB2 && (i12 = bVarA.f61234b) != 2) {
                        i10 = i12;
                    } else if (z11) {
                        i10 = 327680;
                    } else if (z12) {
                        i10 = 1;
                    } else if (z13) {
                        i10 = 2;
                    }
                    if (z10 && z13 && i10 != 1) {
                        i10 = 2;
                    }
                    if (bVarA != null && bVarA.f61234b == 2 && i10 == 1 && length22 < bVarA.f61236d) {
                        i10 = 3;
                    }
                    int i132 = i10;
                    bVar = new b(1, i132, jB2, length);
                    if (bVarA != null || !bVarA.equals(bVar)) {
                        try {
                            bVar.b(file);
                        } catch (IOException unused3) {
                            i132 = c.f61245m;
                        }
                    }
                    return c(i132, z12, z13, z11);
                } catch (PackageManager.NameNotFoundException unused4) {
                    return c(65536, z12, z13, z11);
                }
            }
            return c(262144, false, false, z11);
        }
    }
}