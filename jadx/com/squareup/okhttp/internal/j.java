package com.squareup.okhttp.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.squareup.okhttp.s;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import okio.c1;
import okio.l;
import okio.o;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f95170a = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f95171b = new String[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Charset f95172c = Charset.forName("UTF-8");

    /* JADX INFO: compiled from: Util.java */
    static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f95173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f95174b;

        a(String str, boolean z10) {
            this.f95173a = str;
            this.f95174b = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.f95173a);
            thread.setDaemon(this.f95174b);
            return thread;
        }
    }

    private j() {
    }

    public static void a(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static void b(Closeable closeable, Closeable closeable2) throws IOException {
        try {
            closeable.close();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            closeable2.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        if (th == null) {
            return;
        }
        if (th instanceof IOException) {
            throw ((IOException) th);
        }
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (!(th instanceof Error)) {
            throw new AssertionError(th);
        }
        throw ((Error) th);
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static void d(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static void e(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e10) {
                if (!p(e10)) {
                    throw e10;
                }
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused) {
            }
        }
    }

    public static String[] f(String[] strArr, String str) {
        int length = strArr.length;
        String[] strArr2 = new String[length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
        strArr2[length] = str;
        return strArr2;
    }

    public static boolean g(String[] strArr, String str) {
        return Arrays.asList(strArr).contains(str);
    }

    public static boolean h(c1 c1Var, int i10, TimeUnit timeUnit) {
        try {
            return t(c1Var, i10, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean i(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static String j(s sVar) {
        if (sVar.H() == s.i(sVar.R())) {
            return sVar.u();
        }
        return sVar.u() + ":" + sVar.H();
    }

    public static <T> List<T> k(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <T> List<T> l(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static <K, V> Map<K, V> m(Map<K, V> map) {
        return Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    private static <T> List<T> n(T[] tArr, T[] tArr2) {
        ArrayList arrayList = new ArrayList();
        for (T t10 : tArr) {
            int length = tArr2.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    T t11 = tArr2[i10];
                    if (t10.equals(t11)) {
                        arrayList.add(t11);
                        break;
                    }
                    i10++;
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T[] o(Class<T> cls, T[] tArr, T[] tArr2) {
        ArrayList arrayList = (ArrayList) n(tArr, tArr2);
        return (T[]) arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, arrayList.size()));
    }

    public static boolean p(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static String q(String str) {
        try {
            return o.P(MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"))).u();
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }

    public static o r(o oVar) {
        try {
            return o.f115904d.n(MessageDigest.getInstance("SHA-1").digest(oVar.r0()));
        } catch (NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }

    public static String s(String str) {
        try {
            return o.P(MessageDigest.getInstance("SHA-1").digest(str.getBytes("UTF-8"))).d();
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }

    public static boolean t(c1 c1Var, int i10, TimeUnit timeUnit) throws IOException {
        long jNanoTime = System.nanoTime();
        long jF = c1Var.I().h() ? c1Var.I().f() - jNanoTime : Long.MAX_VALUE;
        c1Var.I().g(Math.min(jF, timeUnit.toNanos(i10)) + jNanoTime);
        try {
            l lVar = new l();
            while (c1Var.D4(lVar, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH) != -1) {
                lVar.c();
            }
            if (jF == Long.MAX_VALUE) {
                c1Var.I().c();
                return true;
            }
            c1Var.I().g(jNanoTime + jF);
            return true;
        } catch (InterruptedIOException unused) {
            if (jF == Long.MAX_VALUE) {
                c1Var.I().c();
                return false;
            }
            c1Var.I().g(jNanoTime + jF);
            return false;
        } catch (Throwable th) {
            if (jF == Long.MAX_VALUE) {
                c1Var.I().c();
            } else {
                c1Var.I().g(jNanoTime + jF);
            }
            throw th;
        }
    }

    public static ThreadFactory u(String str, boolean z10) {
        return new a(str, z10);
    }

    public static String v(String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt <= 31 || iCodePointAt >= 127) {
                l lVar = new l();
                lVar.m1(str, 0, iCharCount);
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    lVar.r1((iCodePointAt2 <= 31 || iCodePointAt2 >= 127) ? 63 : iCodePointAt2);
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return lVar.r2();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str;
    }
}