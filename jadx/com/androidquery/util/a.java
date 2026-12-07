package com.androidquery.util;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.AsyncTask;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AlphaAnimation;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.Thread;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AQUtility.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f72864a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f72865b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Thread.UncaughtExceptionHandler f72866c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map<String, Long> f72867d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Handler f72868e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f72869f = 4096;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static ScheduledExecutorService f72870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static File f72871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static File f72872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Context f72873j;

    /* JADX INFO: renamed from: com.androidquery.util.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AQUtility.java */
    static class RunnableC0732a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f72874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f72875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Class[] f72876c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object[] f72877d;

        RunnableC0732a(Object obj, String str, Class[] clsArr, Object[] objArr) {
            this.f72874a = obj;
            this.f72875b = str;
            this.f72876c = clsArr;
            this.f72877d = objArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.C(this.f72874a, this.f72875b, false, true, this.f72876c, this.f72877d);
        }
    }

    /* JADX INFO: compiled from: AQUtility.java */
    static class b extends AsyncTask<Void, Void, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f72878a;

        b(Runnable runnable) {
            this.f72878a = runnable;
        }

        protected String a(Void... voidArr) {
            try {
                this.f72878a.run();
                return null;
            } catch (Exception e10) {
                a.R(e10);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        protected /* bridge */ /* synthetic */ String doInBackground(Void[] voidArr) {
            a(voidArr);
            return null;
        }
    }

    /* JADX INFO: compiled from: AQUtility.java */
    static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f72879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f72880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Class[] f72881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object[] f72882d;

        c(Object obj, String str, Class[] clsArr, Object[] objArr) {
            this.f72879a = obj;
            this.f72880b = str;
            this.f72881c = clsArr;
            this.f72882d = objArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.C(this.f72879a, this.f72880b, false, true, this.f72881c, this.f72882d);
        }
    }

    public static File A() {
        File file = new File(Environment.getExternalStorageDirectory(), "aquery/temp");
        file.mkdirs();
        if (file.exists() && file.canWrite()) {
            return file;
        }
        return null;
    }

    public static Object B(Object obj, String str, boolean z10, boolean z11, Class<?>[] clsArr, Class<?>[] clsArr2, Object... objArr) {
        try {
            return D(obj, str, z10, clsArr, clsArr2, objArr);
        } catch (Exception e10) {
            if (z11) {
                R(e10);
                return null;
            }
            k(e10);
            return null;
        }
    }

    public static Object C(Object obj, String str, boolean z10, boolean z11, Class<?>[] clsArr, Object... objArr) {
        return B(obj, str, z10, z11, clsArr, null, objArr);
    }

    private static Object D(Object obj, String str, boolean z10, Class<?>[] clsArr, Class<?>[] clsArr2, Object... objArr) throws Exception {
        if (obj != null && str != null) {
            if (clsArr == null) {
                try {
                    clsArr = new Class[0];
                } catch (NoSuchMethodException unused) {
                    if (z10) {
                        try {
                            return clsArr2 == null ? obj.getClass().getMethod(str, null).invoke(obj, null) : obj.getClass().getMethod(str, clsArr2).invoke(obj, objArr);
                        } catch (NoSuchMethodException unused2) {
                        }
                    }
                }
            }
            return obj.getClass().getMethod(str, clsArr).invoke(obj, objArr);
        }
        return null;
    }

    public static boolean E() {
        return f72864a;
    }

    public static boolean F() {
        return Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId();
    }

    private static void G(File file) {
        file.setLastModified(System.currentTimeMillis());
    }

    private static File H(File file, String str) {
        return new File(file, str);
    }

    public static float I(Context context, float f10) {
        return f10 / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static void J(Object obj, String str) {
        K(obj, str, new Class[0], new Object[0]);
    }

    public static void K(Object obj, String str, Class<?>[] clsArr, Object... objArr) {
        L(new RunnableC0732a(obj, str, clsArr, objArr));
    }

    public static void L(Runnable runnable) {
        x().post(runnable);
    }

    public static void M(Object obj, String str) {
        N(obj, str, new Class[0], new Object[0]);
    }

    public static void N(Object obj, String str, Class<?>[] clsArr, Object... objArr) {
        O(new c(obj, str, clsArr, objArr));
    }

    public static void O(Runnable runnable) {
        new b(runnable).execute(new Void[0]);
    }

    public static void P(Runnable runnable, long j10) {
        x().postDelayed(runnable, j10);
    }

    public static void Q(Runnable runnable) {
        x().removeCallbacks(runnable);
    }

    public static void R(Throwable th) {
        if (th == null) {
            return;
        }
        try {
            e0("reporting", Log.getStackTraceString(th));
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = f72866c;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private static void S(View view, float f10) {
        if (f10 == 1.0f) {
            view.clearAnimation();
            return;
        }
        AlphaAnimation alphaAnimation = new AlphaAnimation(f10, f10);
        alphaAnimation.setDuration(0L);
        alphaAnimation.setFillAfter(true);
        view.startAnimation(alphaAnimation);
    }

    public static void T(File file) {
        f72871h = file;
        if (file != null) {
            file.mkdirs();
        }
    }

    public static void U(Application application) {
        f72873j = application.getApplicationContext();
    }

    public static void V(boolean z10) {
        f72864a = z10;
    }

    public static void W(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        f72866c = uncaughtExceptionHandler;
    }

    public static void X(File file, byte[] bArr) {
        if (file != null) {
            try {
                f0(file, bArr);
            } catch (Exception e10) {
                R(e10);
            }
        }
    }

    public static void Y(File file, byte[] bArr, long j10) {
        ScheduledExecutorService scheduledExecutorServiceW = w();
        com.androidquery.util.c cVar = new com.androidquery.util.c();
        cVar.u(1, file, bArr);
        scheduledExecutorServiceW.schedule(cVar, j10, TimeUnit.MILLISECONDS);
    }

    private static boolean Z(File[] fileArr, long j10) {
        long length = 0;
        for (File file : fileArr) {
            length += file.length();
            if (length > j10) {
                return true;
            }
        }
        return false;
    }

    public static void a(SharedPreferences.Editor editor) {
        if (d.N >= 9) {
            B(editor, "apply", false, true, null, null, null);
        } else {
            editor.commit();
        }
    }

    public static void a0(String str) {
        f72867d.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public static void b(File file, long j10, long j11) {
        try {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            Arrays.sort(fileArrListFiles, new com.androidquery.util.c());
            if (Z(fileArrListFiles, j10)) {
                c(fileArrListFiles, j11);
            }
            File fileA = A();
            if (fileA == null || !fileA.exists()) {
                return;
            }
            c(fileA.listFiles(), 0L);
        } catch (Exception e10) {
            R(e10);
        }
    }

    public static long b0(String str, long j10) {
        Long l10 = f72867d.get(str);
        if (l10 == null) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - l10.longValue();
        if (j10 != 0 && jCurrentTimeMillis <= j10) {
            return jCurrentTimeMillis;
        }
        j(str, Long.valueOf(jCurrentTimeMillis));
        return jCurrentTimeMillis;
    }

    private static void c(File[] fileArr, long j10) {
        long j11 = 0;
        int i10 = 0;
        for (File file : fileArr) {
            if (file.isFile()) {
                long length = file.length() + j11;
                if (length >= j10) {
                    file.delete();
                    i10++;
                }
                j11 = length;
            }
        }
        j("deleted", Integer.valueOf(i10));
    }

    public static byte[] c0(InputStream inputStream) {
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            g(inputStream, byteArrayOutputStream);
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            R(e10);
            byteArray = null;
        }
        f(inputStream);
        return byteArray;
    }

    public static void d(Context context) {
        e(context, 3000000L, 2000000L);
    }

    public static void d0(View view, boolean z10) {
        S(view, z10 ? 0.5f : 1.0f);
    }

    public static void e(Context context, long j10, long j11) {
        try {
            File fileP = p(context);
            com.androidquery.util.c cVar = new com.androidquery.util.c();
            cVar.u(2, fileP, Long.valueOf(j10), Long.valueOf(j11));
            w().schedule(cVar, 0L, TimeUnit.MILLISECONDS);
        } catch (Exception e10) {
            R(e10);
        }
    }

    public static void e0(Object obj, Object obj2) {
        Objects.toString(obj);
        Objects.toString(obj2);
    }

    public static void f(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    public static void f0(File file, byte[] bArr) {
        try {
            if (!file.exists()) {
                try {
                    file.createNewFile();
                } catch (Exception e10) {
                    j("file create fail", file);
                    R(e10);
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (Exception e11) {
            R(e11);
        }
    }

    public static void g(InputStream inputStream, OutputStream outputStream) throws IOException {
        h(inputStream, outputStream, 0, null);
    }

    public static void h(InputStream inputStream, OutputStream outputStream, int i10, f fVar) throws IOException {
        if (fVar != null) {
            fVar.e();
            fVar.f(i10);
        }
        byte[] bArr = new byte[4096];
        while (true) {
            int i11 = inputStream.read(bArr);
            if (i11 == -1) {
                break;
            }
            outputStream.write(bArr, 0, i11);
            if (fVar != null) {
                fVar.d(i11);
            }
        }
        if (fVar != null) {
            fVar.b();
        }
    }

    public static void i(Object obj) {
        if (f72864a) {
            Objects.toString(obj);
        }
    }

    public static void j(Object obj, Object obj2) {
        if (f72864a) {
            Objects.toString(obj);
            Objects.toString(obj2);
        }
    }

    public static void k(Throwable th) {
        if (f72864a) {
            Log.getStackTraceString(th);
        }
    }

    public static void l() {
        Object obj;
        if (!f72864a || (obj = f72865b) == null) {
            return;
        }
        synchronized (obj) {
            f72865b.notifyAll();
        }
    }

    public static void m(long j10) {
        if (f72864a) {
            if (f72865b == null) {
                f72865b = new Object();
            }
            synchronized (f72865b) {
                try {
                    f72865b.wait(j10);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    public static int n(Context context, float f10) {
        return (int) TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
    }

    public static void o() {
        if (F()) {
            return;
        }
        R(new IllegalStateException("Not UI Thread"));
    }

    public static File p(Context context) {
        if (f72871h == null) {
            File file = new File(context.getCacheDir(), "aquery");
            f72871h = file;
            file.mkdirs();
        }
        return f72871h;
    }

    public static File q(Context context, int i10) {
        if (i10 != 1) {
            return p(context);
        }
        File file = f72872i;
        if (file != null) {
            return file;
        }
        File file2 = new File(p(context), "persistent");
        f72872i = file2;
        file2.mkdirs();
        return f72872i;
    }

    public static File r(File file, String str) {
        if (str == null) {
            return null;
        }
        return str.startsWith(File.separator) ? new File(str) : new File(file, z(str));
    }

    private static String s(String str) {
        return z(str);
    }

    public static Context t() {
        if (f72873j == null) {
            e0("warn", "getContext with null");
            k(new IllegalStateException());
        }
        return f72873j;
    }

    public static File u(File file, String str) {
        File fileR = r(file, str);
        if (fileR == null || !fileR.exists()) {
            return null;
        }
        return fileR;
    }

    public static File v(File file, String str) {
        File fileU = u(file, str);
        if (fileU != null) {
            G(fileU);
        }
        return fileU;
    }

    private static ScheduledExecutorService w() {
        if (f72870g == null) {
            f72870g = Executors.newSingleThreadScheduledExecutor();
        }
        return f72870g;
    }

    public static Handler x() {
        if (f72868e == null) {
            f72868e = new Handler(Looper.getMainLooper());
        }
        return f72868e;
    }

    private static byte[] y(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e10) {
            R(e10);
            return null;
        }
    }

    private static String z(String str) {
        return new BigInteger(y(str.getBytes())).abs().toString(36);
    }
}