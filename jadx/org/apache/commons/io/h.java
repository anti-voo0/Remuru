package org.apache.commons.io;

import androidx.camera.camera2.internal.q2;
import androidx.constraintlayout.core.dsl.p;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: FileSystemUtils.java */
/* JADX INFO: loaded from: classes7.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f116114a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f116115b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f116116c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f116117d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f116118e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f116119f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f116120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f116121h;

    static {
        String property;
        String str = "df";
        int i10 = -1;
        try {
            property = System.getProperty("os.name");
        } catch (Exception unused) {
        }
        if (property == null) {
            throw new IOException("os.name not found");
        }
        String lowerCase = property.toLowerCase(Locale.ENGLISH);
        if (lowerCase.indexOf("windows") != -1) {
            i10 = 1;
        } else if (lowerCase.indexOf("linux") == -1 && lowerCase.indexOf("mpe/ix") == -1 && lowerCase.indexOf("freebsd") == -1 && lowerCase.indexOf("irix") == -1 && lowerCase.indexOf("digital unix") == -1 && lowerCase.indexOf("unix") == -1 && lowerCase.indexOf("mac os x") == -1) {
            if (lowerCase.indexOf("sun os") != -1 || lowerCase.indexOf("sunos") != -1 || lowerCase.indexOf("solaris") != -1) {
                str = "/usr/xpg4/bin/df";
            } else if (lowerCase.indexOf("hp-ux") == -1 && lowerCase.indexOf("aix") == -1) {
                i10 = 0;
            }
            i10 = 3;
        } else {
            i10 = 2;
        }
        f116120g = i10;
        f116121h = str;
    }

    @Deprecated
    public static long a(String str) throws IOException {
        return f116114a.f(str, f116120g, false, -1L);
    }

    public static long b() throws IOException {
        return c(-1L);
    }

    public static long c(long j10) throws IOException {
        return e(new File(".").getAbsolutePath(), j10);
    }

    public static long d(String str) throws IOException {
        return e(str, -1L);
    }

    public static long e(String str, long j10) throws IOException {
        return f116114a.f(str, f116120g, true, j10);
    }

    long f(String str, int i10, boolean z10, long j10) throws IOException {
        if (str == null) {
            throw new IllegalArgumentException("Path must not be empty");
        }
        if (i10 == 0) {
            throw new IllegalStateException("Unsupported operating system");
        }
        if (i10 == 1) {
            long jH = h(str, j10);
            return z10 ? jH / 1024 : jH;
        }
        if (i10 == 2) {
            return g(str, z10, false, j10);
        }
        if (i10 == 3) {
            return g(str, z10, true, j10);
        }
        throw new IllegalStateException("Exception caught when determining operating system");
    }

    long g(String str, boolean z10, boolean z11, long j10) throws Throwable {
        if (str.length() == 0) {
            throw new IllegalArgumentException("Path must not be empty");
        }
        String strConcat = z10 ? "-k" : "-";
        if (z11) {
            strConcat = strConcat.concat("P");
        }
        List<String> listL = l(strConcat.length() > 1 ? new String[]{f116121h, strConcat, str} : new String[]{f116121h, str}, 3, j10);
        ArrayList arrayList = (ArrayList) listL;
        if (arrayList.size() < 2) {
            StringBuilder sb2 = new StringBuilder("Command line '");
            p.a(sb2, f116121h, "' did not return info as expected for path '", str, "'- response was ");
            sb2.append(listL);
            throw new IOException(sb2.toString());
        }
        StringTokenizer stringTokenizer = new StringTokenizer((String) arrayList.get(1), " ");
        if (stringTokenizer.countTokens() >= 4) {
            stringTokenizer.nextToken();
        } else {
            if (stringTokenizer.countTokens() != 1 || arrayList.size() < 3) {
                throw new IOException(androidx.fragment.app.c.a(new StringBuilder("Command line '"), f116121h, "' did not return data as expected for path '", str, "'- check path is valid"));
            }
            stringTokenizer = new StringTokenizer((String) arrayList.get(2), " ");
        }
        stringTokenizer.nextToken();
        stringTokenizer.nextToken();
        return j(stringTokenizer.nextToken(), str);
    }

    long h(String str, long j10) throws IOException {
        String strB = j.B(str, false);
        if (strB.length() > 0 && strB.charAt(0) != '\"') {
            strB = android.support.v4.media.d.a("\"", strB, "\"");
        }
        ArrayList arrayList = (ArrayList) l(new String[]{"cmd.exe", "/C", q2.a("dir /a /-c ", strB)}, Integer.MAX_VALUE, j10);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            String str2 = (String) arrayList.get(size);
            if (str2.length() > 0) {
                return k(str2, strB);
            }
        }
        throw new IOException(android.support.v4.media.d.a("Command line 'dir /-c' did not return any info for path '", strB, "'"));
    }

    Process i(String[] strArr) throws IOException {
        return Runtime.getRuntime().exec(strArr);
    }

    long j(String str, String str2) throws IOException {
        try {
            long j10 = Long.parseLong(str);
            if (j10 >= 0) {
                return j10;
            }
            throw new IOException("Command line '" + f116121h + "' did not find free space in response for path '" + str2 + "'- check path is valid");
        } catch (NumberFormatException e10) {
            throw new IOExceptionWithCause(androidx.fragment.app.c.a(new StringBuilder("Command line '"), f116121h, "' did not return numeric data as expected for path '", str2, "'- check path is valid"), e10);
        }
    }

    long k(String str, String str2) throws IOException {
        int i10;
        int i11;
        int i12;
        int length = str.length();
        while (true) {
            length--;
            i10 = 0;
            if (length < 0) {
                i11 = 0;
                break;
            }
            if (Character.isDigit(str.charAt(length))) {
                i11 = length + 1;
                break;
            }
        }
        while (true) {
            if (length < 0) {
                i12 = 0;
                break;
            }
            char cCharAt = str.charAt(length);
            if (!Character.isDigit(cCharAt) && cCharAt != ',' && cCharAt != '.') {
                i12 = length + 1;
                break;
            }
            length--;
        }
        if (length < 0) {
            throw new IOException(android.support.v4.media.d.a("Command line 'dir /-c' did not return valid info for path '", str2, "'"));
        }
        StringBuilder sb2 = new StringBuilder(str.substring(i12, i11));
        while (i10 < sb2.length()) {
            if (sb2.charAt(i10) == ',' || sb2.charAt(i10) == '.') {
                sb2.deleteCharAt(i10);
                i10--;
            }
            i10++;
        }
        return j(sb2.toString(), str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010d  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.BufferedReader, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    List<String> l(String[] strArr, int i10, long j10) throws Throwable {
        Process processI;
        OutputStream outputStream;
        InputStream inputStream;
        InputStream errorStream;
        ?? bufferedReader;
        ?? r72;
        Thread threadA;
        ArrayList arrayList = new ArrayList(20);
        InputStream inputStream2 = null;
        try {
            threadA = o.a(j10);
            processI = i(strArr);
            try {
                inputStream = processI.getInputStream();
                try {
                    outputStream = processI.getOutputStream();
                } catch (InterruptedException e10) {
                    e = e10;
                    outputStream = null;
                    errorStream = outputStream;
                    bufferedReader = errorStream;
                    inputStream2 = processI;
                    bufferedReader = bufferedReader;
                    try {
                        throw new IOExceptionWithCause("Command line threw an InterruptedException for command " + Arrays.asList(strArr) + " timeout=" + j10, e);
                    } catch (Throwable th) {
                        th = th;
                        processI = inputStream2;
                        inputStream2 = inputStream;
                        r72 = bufferedReader;
                        m.c(inputStream2);
                        m.b(outputStream);
                        m.b(errorStream);
                        m.b(r72);
                        if (processI != null) {
                            processI.destroy();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = null;
                    errorStream = null;
                }
            } catch (InterruptedException e11) {
                e = e11;
                inputStream = null;
                outputStream = null;
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
                errorStream = outputStream;
                r72 = errorStream;
                m.c(inputStream2);
                m.b(outputStream);
                m.b(errorStream);
                m.b(r72);
                if (processI != null) {
                }
                throw th;
            }
        } catch (InterruptedException e12) {
            e = e12;
            inputStream = null;
            outputStream = null;
            errorStream = null;
            bufferedReader = 0;
        } catch (Throwable th4) {
            th = th4;
            processI = null;
            outputStream = null;
        }
        try {
            errorStream = processI.getErrorStream();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                try {
                    for (String line = bufferedReader.readLine(); line != null && arrayList.size() < i10; line = bufferedReader.readLine()) {
                        arrayList.add(line.toLowerCase(Locale.ENGLISH).trim());
                    }
                    processI.waitFor();
                    o.c(threadA);
                    if (processI.exitValue() != 0) {
                        throw new IOException("Command line returned OS error code '" + processI.exitValue() + "' for command " + Arrays.asList(strArr));
                    }
                    if (arrayList.isEmpty()) {
                        throw new IOException("Command line did not return any info for command " + Arrays.asList(strArr));
                    }
                    m.c(inputStream);
                    m.b(outputStream);
                    m.b(errorStream);
                    m.b(bufferedReader);
                    processI.destroy();
                    return arrayList;
                } catch (InterruptedException e13) {
                    e = e13;
                    inputStream2 = processI;
                    bufferedReader = bufferedReader;
                    throw new IOExceptionWithCause("Command line threw an InterruptedException for command " + Arrays.asList(strArr) + " timeout=" + j10, e);
                } catch (Throwable th5) {
                    th = th5;
                    inputStream2 = inputStream;
                    r72 = bufferedReader;
                    m.c(inputStream2);
                    m.b(outputStream);
                    m.b(errorStream);
                    m.b(r72);
                    if (processI != null) {
                    }
                    throw th;
                }
            } catch (InterruptedException e14) {
                e = e14;
                bufferedReader = 0;
            } catch (Throwable th6) {
                th = th6;
                bufferedReader = 0;
            }
        } catch (InterruptedException e15) {
            e = e15;
            errorStream = null;
            bufferedReader = errorStream;
            inputStream2 = processI;
            bufferedReader = bufferedReader;
            throw new IOExceptionWithCause("Command line threw an InterruptedException for command " + Arrays.asList(strArr) + " timeout=" + j10, e);
        } catch (Throwable th7) {
            th = th7;
            errorStream = null;
            bufferedReader = errorStream;
            inputStream2 = inputStream;
            r72 = bufferedReader;
            m.c(inputStream2);
            m.b(outputStream);
            m.b(errorStream);
            m.b(r72);
            if (processI != null) {
            }
            throw th;
        }
    }
}