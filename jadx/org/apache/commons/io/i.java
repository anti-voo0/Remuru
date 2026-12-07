package org.apache.commons.io;

import com.loc.o0;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.math.BigInteger;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.Checksum;
import org.apache.commons.io.filefilter.v;
import org.apache.commons.io.filefilter.w;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f116122a = 1024;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f116123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f116124c = 1048576;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final BigInteger f116125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f116126e = 31457280;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f116127f = 1073741824;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f116128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f116129h = 1099511627776L;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigInteger f116130i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f116131j = 1125899906842624L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final BigInteger f116132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long f116133l = 1152921504606846976L;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final BigInteger f116134m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final BigInteger f116135n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final BigInteger f116136o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final File[] f116137p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Charset f116138q;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(1024L);
        f116123b = bigIntegerValueOf;
        BigInteger bigIntegerMultiply = bigIntegerValueOf.multiply(bigIntegerValueOf);
        f116125d = bigIntegerMultiply;
        BigInteger bigIntegerMultiply2 = bigIntegerValueOf.multiply(bigIntegerMultiply);
        f116128g = bigIntegerMultiply2;
        BigInteger bigIntegerMultiply3 = bigIntegerValueOf.multiply(bigIntegerMultiply2);
        f116130i = bigIntegerMultiply3;
        BigInteger bigIntegerMultiply4 = bigIntegerValueOf.multiply(bigIntegerMultiply3);
        f116132k = bigIntegerMultiply4;
        f116134m = bigIntegerValueOf.multiply(bigIntegerMultiply4);
        BigInteger bigIntegerMultiply5 = BigInteger.valueOf(1024L).multiply(BigInteger.valueOf(1152921504606846976L));
        f116135n = bigIntegerMultiply5;
        f116136o = bigIntegerValueOf.multiply(bigIntegerMultiply5);
        f116137p = new File[0];
        f116138q = Charset.forName("UTF-8");
    }

    public static boolean A(File file) {
        if (file == null) {
            return false;
        }
        try {
            if (file.isDirectory()) {
                f(file);
            }
        } catch (Exception unused) {
        }
        try {
            return file.delete();
        } catch (Exception unused2) {
            return false;
        }
    }

    private static String[] A0(String[] strArr) {
        String[] strArr2 = new String[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            strArr2[i10] = "." + strArr[i10];
        }
        return strArr2;
    }

    public static boolean B(File file, File file2) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("Directory must not be null");
        }
        if (!file.isDirectory()) {
            throw new IllegalArgumentException(androidx.core.content.h.a("Not a directory: ", file));
        }
        if (file2 != null && file.exists() && file2.exists()) {
            return j.b(file.getCanonicalPath(), file2.getCanonicalPath());
        }
        return false;
    }

    public static URL[] B0(File[] fileArr) throws IOException {
        int length = fileArr.length;
        URL[] urlArr = new URL[length];
        for (int i10 = 0; i10 < length; i10++) {
            urlArr[i10] = fileArr[i10].toURI().toURL();
        }
        return urlArr;
    }

    private static void C(File file, File file2, FileFilter fileFilter, boolean z10, List<String> list) throws Throwable {
        File[] fileArrListFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
        if (fileArrListFiles == null) {
            throw new IOException(androidx.core.content.h.a("Failed to list contents of ", file));
        }
        if (file2.exists()) {
            if (!file2.isDirectory()) {
                throw new IOException(o0.a("Destination '", file2, "' exists but is not a directory"));
            }
        } else if (!file2.mkdirs() && !file2.isDirectory()) {
            throw new IOException(o0.a("Destination '", file2, "' directory cannot be created"));
        }
        if (!file2.canWrite()) {
            throw new IOException(o0.a("Destination '", file2, "' cannot be written to"));
        }
        for (File file3 : fileArrListFiles) {
            File file4 = new File(file2, file3.getName());
            if (list == null || !list.contains(file3.getCanonicalPath())) {
                if (file3.isDirectory()) {
                    C(file3, file4, fileFilter, z10, list);
                } else {
                    D(file3, file4, z10);
                }
            }
        }
        if (z10) {
            file2.setLastModified(file.lastModified());
        }
    }

    public static void C0(File file) throws IOException {
        if (!file.exists()) {
            m.d(k0(file, false));
        }
        if (!file.setLastModified(System.currentTimeMillis())) {
            throw new IOException(androidx.core.content.h.a("Unable to set the last modification time for ", file));
        }
    }

    private static void D(File file, File file2, boolean z10) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        Closeable closeable;
        long j10;
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException(o0.a("Destination '", file2, "' exists but is a directory"));
        }
        FileChannel fileChannel = null;
        fileChannel = null;
        fileChannel = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    try {
                        FileChannel channel2 = fileOutputStream.getChannel();
                        try {
                            long size = channel.size();
                            for (long jTransferFrom = 0; jTransferFrom < size; jTransferFrom += channel2.transferFrom(channel, jTransferFrom, j10)) {
                                j10 = size - jTransferFrom;
                                if (j10 > f116126e) {
                                    j10 = 31457280;
                                }
                            }
                            m.b(channel2);
                            m.b(fileOutputStream);
                            m.b(channel);
                            m.b(fileInputStream);
                            if (file.length() != file2.length()) {
                                throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "'");
                            }
                            if (z10) {
                                file2.setLastModified(file.lastModified());
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            fileChannel = channel2;
                            closeable = channel;
                            m.b(fileChannel);
                            m.b(fileOutputStream);
                            m.b(closeable);
                            m.b(fileInputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        closeable = channel;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    closeable = null;
                }
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
                closeable = fileOutputStream;
                m.b(fileChannel);
                m.b(fileOutputStream);
                m.b(closeable);
                m.b(fileInputStream);
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            fileInputStream = null;
            fileOutputStream = null;
        }
    }

    private static void D0(File file, org.apache.commons.io.filefilter.n nVar) {
        if (!file.isDirectory()) {
            throw new IllegalArgumentException("Parameter 'directory' is not a directory");
        }
        if (nVar == null) {
            throw new NullPointerException("Parameter 'fileFilter' is null");
        }
    }

    public static void E(File file) throws IOException {
        if (file.isDirectory()) {
            y(file);
            return;
        }
        boolean zExists = file.exists();
        if (file.delete()) {
            return;
        }
        if (!zExists) {
            throw new FileNotFoundException(androidx.core.content.h.a("File does not exist: ", file));
        }
        throw new IOException(androidx.core.content.h.a("Unable to delete file: ", file));
    }

    public static boolean E0(File file, int i10) {
        int i11 = 0;
        int i12 = 0;
        while (!file.exists()) {
            int i13 = i11 + 1;
            if (i11 >= 10) {
                int i14 = i12 + 1;
                if (i12 > i10) {
                    return false;
                }
                i12 = i14;
                i11 = 0;
            } else {
                i11 = i13;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            } catch (Exception unused2) {
                return true;
            }
        }
        return true;
    }

    public static void F(File file) throws IOException {
        if (file.isDirectory()) {
            z(file);
        } else {
            file.deleteOnExit();
        }
    }

    public static void F0(File file, CharSequence charSequence) throws Throwable {
        J0(file, charSequence, Charset.defaultCharset(), false);
    }

    public static void G(File file) throws IOException {
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new IOException(o0.a("File ", file, " exists and is not a directory. Unable to create directory."));
            }
        } else if (!file.mkdirs() && !file.isDirectory()) {
            throw new IOException(androidx.core.content.h.a("Unable to create directory ", file));
        }
    }

    public static void G0(File file, CharSequence charSequence, String str) throws Throwable {
        H0(file, charSequence, str, false);
    }

    public static File H(File file, String... strArr) {
        if (file == null) {
            throw new NullPointerException("directorydirectory must not be null");
        }
        if (strArr == null) {
            throw new NullPointerException("names must not be null");
        }
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            File file2 = new File(file, strArr[i10]);
            i10++;
            file = file2;
        }
        return file;
    }

    public static void H0(File file, CharSequence charSequence, String str, boolean z10) throws Throwable {
        J0(file, charSequence, b.a(str), z10);
    }

    public static File I(String... strArr) {
        if (strArr == null) {
            throw new NullPointerException("names must not be null");
        }
        File file = null;
        for (String str : strArr) {
            file = file == null ? new File(str) : new File(file, str);
        }
        return file;
    }

    public static void I0(File file, CharSequence charSequence, Charset charset) throws Throwable {
        J0(file, charSequence, charset, false);
    }

    public static File J() {
        return new File(System.getProperty("java.io.tmpdir"));
    }

    public static void J0(File file, CharSequence charSequence, Charset charset, boolean z10) throws Throwable {
        Z0(file, charSequence == null ? null : charSequence.toString(), charset, z10);
    }

    public static String K() {
        return System.getProperty("java.io.tmpdir");
    }

    public static void K0(File file, CharSequence charSequence, boolean z10) throws Throwable {
        J0(file, charSequence, Charset.defaultCharset(), z10);
    }

    public static File L() {
        return new File(System.getProperty("user.home"));
    }

    public static void L0(File file, byte[] bArr) throws Throwable {
        M0(file, bArr, false);
    }

    public static String M() {
        return System.getProperty("user.home");
    }

    public static void M0(File file, byte[] bArr, boolean z10) throws Throwable {
        FileOutputStream fileOutputStreamK0;
        try {
            fileOutputStreamK0 = k0(file, z10);
        } catch (Throwable th) {
            th = th;
            fileOutputStreamK0 = null;
        }
        try {
            fileOutputStreamK0.write(bArr);
            fileOutputStreamK0.close();
            m.d(fileOutputStreamK0);
        } catch (Throwable th2) {
            th = th2;
            m.d(fileOutputStreamK0);
            throw th;
        }
    }

    private static void N(Collection<File> collection, File file, org.apache.commons.io.filefilter.n nVar, boolean z10) {
        File[] fileArrListFiles = file.listFiles((FileFilter) nVar);
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    if (z10) {
                        collection.add(file2);
                    }
                    N(collection, file2, nVar, z10);
                } else {
                    collection.add(file2);
                }
            }
        }
    }

    public static void N0(File file, String str, Collection<?> collection) throws Throwable {
        P0(file, str, collection, null, false);
    }

    public static boolean O(File file, long j10) {
        if (file != null) {
            return file.exists() && file.lastModified() > j10;
        }
        throw new IllegalArgumentException("No specified file");
    }

    public static void O0(File file, String str, Collection<?> collection, String str2) throws Throwable {
        P0(file, str, collection, str2, false);
    }

    public static boolean P(File file, File file2) {
        if (file2 == null) {
            throw new IllegalArgumentException("No specified reference file");
        }
        if (file2.exists()) {
            return O(file, file2.lastModified());
        }
        throw new IllegalArgumentException(o0.a("The reference file '", file2, "' doesn't exist"));
    }

    public static void P0(File file, String str, Collection<?> collection, String str2, boolean z10) throws Throwable {
        FileOutputStream fileOutputStreamK0;
        try {
            fileOutputStreamK0 = k0(file, z10);
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStreamK0);
                m.X0(collection, str2, bufferedOutputStream, str);
                bufferedOutputStream.flush();
                fileOutputStreamK0.close();
                m.b(fileOutputStreamK0);
            } catch (Throwable th) {
                th = th;
                m.d(fileOutputStreamK0);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStreamK0 = null;
        }
    }

    public static boolean Q(File file, Date date) {
        if (date != null) {
            return O(file, date.getTime());
        }
        throw new IllegalArgumentException("No specified date");
    }

    public static void Q0(File file, String str, Collection<?> collection, boolean z10) throws Throwable {
        P0(file, str, collection, null, z10);
    }

    public static boolean R(File file, long j10) {
        if (file != null) {
            return file.exists() && file.lastModified() < j10;
        }
        throw new IllegalArgumentException("No specified file");
    }

    public static void R0(File file, Collection<?> collection) throws Throwable {
        P0(file, null, collection, null, false);
    }

    public static boolean S(File file, File file2) {
        if (file2 == null) {
            throw new IllegalArgumentException("No specified reference file");
        }
        if (file2.exists()) {
            return R(file, file2.lastModified());
        }
        throw new IllegalArgumentException(o0.a("The reference file '", file2, "' doesn't exist"));
    }

    public static void S0(File file, Collection<?> collection, String str) throws Throwable {
        P0(file, null, collection, str, false);
    }

    public static boolean T(File file, Date date) {
        if (date != null) {
            return R(file, date.getTime());
        }
        throw new IllegalArgumentException("No specified date");
    }

    public static void T0(File file, Collection<?> collection, String str, boolean z10) throws Throwable {
        P0(file, null, collection, str, z10);
    }

    public static boolean U(File file) throws IOException {
        if (file == null) {
            throw new NullPointerException("File must not be null");
        }
        if (j.z()) {
            return false;
        }
        if (file.getParent() != null) {
            file = new File(file.getParentFile().getCanonicalFile(), file.getName());
        }
        return !file.getCanonicalFile().equals(file.getAbsoluteFile());
    }

    public static void U0(File file, Collection<?> collection, boolean z10) throws Throwable {
        P0(file, null, collection, null, z10);
    }

    public static Iterator<File> V(File file, org.apache.commons.io.filefilter.n nVar, org.apache.commons.io.filefilter.n nVar2) {
        return a0(file, nVar, nVar2).iterator();
    }

    public static void V0(File file, String str) throws Throwable {
        Z0(file, str, Charset.defaultCharset(), false);
    }

    public static Iterator<File> W(File file, String[] strArr, boolean z10) {
        return b0(file, strArr, z10).iterator();
    }

    public static void W0(File file, String str, String str2) throws Throwable {
        X0(file, str, str2, false);
    }

    public static Iterator<File> X(File file, org.apache.commons.io.filefilter.n nVar, org.apache.commons.io.filefilter.n nVar2) {
        return c0(file, nVar, nVar2).iterator();
    }

    public static void X0(File file, String str, String str2, boolean z10) throws Throwable {
        Z0(file, str, b.a(str2), z10);
    }

    public static n Y(File file) throws IOException {
        return Z(file, null);
    }

    public static void Y0(File file, String str, Charset charset) throws Throwable {
        Z0(file, str, charset, false);
    }

    public static n Z(File file, String str) throws IOException {
        FileInputStream fileInputStreamI0 = null;
        try {
            fileInputStreamI0 = i0(file);
            return m.C(fileInputStreamI0, str);
        } catch (IOException e10) {
            m.c(fileInputStreamI0);
            throw e10;
        } catch (RuntimeException e11) {
            m.c(fileInputStreamI0);
            throw e11;
        }
    }

    public static void Z0(File file, String str, Charset charset, boolean z10) throws Throwable {
        FileOutputStream fileOutputStreamK0;
        try {
            fileOutputStreamK0 = k0(file, z10);
        } catch (Throwable th) {
            th = th;
            fileOutputStreamK0 = null;
        }
        try {
            m.J0(str, fileOutputStreamK0, charset);
            fileOutputStreamK0.close();
            m.b(fileOutputStreamK0);
        } catch (Throwable th2) {
            th = th2;
            m.d(fileOutputStreamK0);
            throw th;
        }
    }

    public static String a(long j10) {
        return b(BigInteger.valueOf(j10));
    }

    public static Collection<File> a0(File file, org.apache.commons.io.filefilter.n nVar, org.apache.commons.io.filefilter.n nVar2) {
        D0(file, nVar);
        org.apache.commons.io.filefilter.n nVarT0 = t0(nVar);
        org.apache.commons.io.filefilter.n nVarS0 = s0(nVar2);
        LinkedList linkedList = new LinkedList();
        N(linkedList, file, org.apache.commons.io.filefilter.l.F(nVarT0, nVarS0), false);
        return linkedList;
    }

    public static void a1(File file, String str, boolean z10) throws Throwable {
        Z0(file, str, Charset.defaultCharset(), z10);
    }

    public static String b(BigInteger bigInteger) {
        BigInteger bigInteger2 = f116134m;
        BigInteger bigIntegerDivide = bigInteger.divide(bigInteger2);
        BigInteger bigInteger3 = BigInteger.ZERO;
        if (bigIntegerDivide.compareTo(bigInteger3) > 0) {
            return String.valueOf(bigInteger.divide(bigInteger2)).concat(" EB");
        }
        BigInteger bigInteger4 = f116132k;
        if (bigInteger.divide(bigInteger4).compareTo(bigInteger3) > 0) {
            return String.valueOf(bigInteger.divide(bigInteger4)).concat(" PB");
        }
        BigInteger bigInteger5 = f116130i;
        if (bigInteger.divide(bigInteger5).compareTo(bigInteger3) > 0) {
            return String.valueOf(bigInteger.divide(bigInteger5)).concat(" TB");
        }
        BigInteger bigInteger6 = f116128g;
        if (bigInteger.divide(bigInteger6).compareTo(bigInteger3) > 0) {
            return String.valueOf(bigInteger.divide(bigInteger6)).concat(" GB");
        }
        BigInteger bigInteger7 = f116125d;
        if (bigInteger.divide(bigInteger7).compareTo(bigInteger3) > 0) {
            return String.valueOf(bigInteger.divide(bigInteger7)).concat(" MB");
        }
        BigInteger bigInteger8 = f116123b;
        return bigInteger.divide(bigInteger8).compareTo(bigInteger3) > 0 ? String.valueOf(bigInteger.divide(bigInteger8)).concat(" KB") : String.valueOf(bigInteger).concat(" bytes");
    }

    public static Collection<File> b0(File file, String[] strArr, boolean z10) {
        return a0(file, strArr == null ? w.f116107b : new v(A0(strArr)), z10 ? w.f116107b : org.apache.commons.io.filefilter.j.f116086b);
    }

    private static void c(File file) {
        if (!file.exists()) {
            throw new IllegalArgumentException(file + " does not exist");
        }
        if (file.isDirectory()) {
            return;
        }
        throw new IllegalArgumentException(file + " is not a directory");
    }

    public static Collection<File> c0(File file, org.apache.commons.io.filefilter.n nVar, org.apache.commons.io.filefilter.n nVar2) {
        D0(file, nVar);
        org.apache.commons.io.filefilter.n nVarT0 = t0(nVar);
        org.apache.commons.io.filefilter.n nVarS0 = s0(nVar2);
        LinkedList linkedList = new LinkedList();
        if (file.isDirectory()) {
            linkedList.add(file);
        }
        N(linkedList, file, org.apache.commons.io.filefilter.l.F(nVarT0, nVarS0), true);
        return linkedList;
    }

    public static Checksum d(File file, Checksum checksum) throws Throwable {
        CheckedInputStream checkedInputStream;
        if (file.isDirectory()) {
            throw new IllegalArgumentException("Checksums can't be computed on directories");
        }
        CheckedInputStream checkedInputStream2 = null;
        try {
            checkedInputStream = new CheckedInputStream(new FileInputStream(file), checksum);
        } catch (Throwable th) {
            th = th;
        }
        try {
            m.m(checkedInputStream, new org.apache.commons.io.output.j());
            m.b(checkedInputStream);
            return checksum;
        } catch (Throwable th2) {
            th = th2;
            checkedInputStream2 = checkedInputStream;
            m.c(checkedInputStream2);
            throw th;
        }
    }

    public static void d0(File file, File file2) throws Throwable {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (!file.exists()) {
            throw new FileNotFoundException(o0.a("Source '", file, "' does not exist"));
        }
        if (!file.isDirectory()) {
            throw new IOException(o0.a("Source '", file, "' is not a directory"));
        }
        if (file2.exists()) {
            throw new FileExistsException(o0.a("Destination '", file2, "' already exists"));
        }
        if (file.renameTo(file2)) {
            return;
        }
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            throw new IOException("Cannot move directory: " + file + " to a subdirectory of itself: " + file2);
        }
        m(file, file2, null, true);
        y(file);
        if (file.exists()) {
            throw new IOException("Failed to delete original directory '" + file + "' after copy to '" + file2 + "'");
        }
    }

    public static long e(File file) throws Throwable {
        CRC32 crc32 = new CRC32();
        d(file, crc32);
        return crc32.getValue();
    }

    public static void e0(File file, File file2, boolean z10) throws Throwable {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination directory must not be null");
        }
        if (!file2.exists() && z10) {
            file2.mkdirs();
        }
        if (file2.exists()) {
            if (!file2.isDirectory()) {
                throw new IOException(o0.a("Destination '", file2, "' is not a directory"));
            }
            d0(file, new File(file2, file.getName()));
        } else {
            throw new FileNotFoundException("Destination directory '" + file2 + "' does not exist [createDestDir=" + z10 + "]");
        }
    }

    public static void f(File file) throws IOException {
        if (!file.exists()) {
            throw new IllegalArgumentException(file + " does not exist");
        }
        if (!file.isDirectory()) {
            throw new IllegalArgumentException(file + " is not a directory");
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException(androidx.core.content.h.a("Failed to list contents of ", file));
        }
        IOException e10 = null;
        for (File file2 : fileArrListFiles) {
            try {
                E(file2);
            } catch (IOException e11) {
                e10 = e11;
            }
        }
        if (e10 != null) {
            throw e10;
        }
    }

    public static void f0(File file, File file2) throws Throwable {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (!file.exists()) {
            throw new FileNotFoundException(o0.a("Source '", file, "' does not exist"));
        }
        if (file.isDirectory()) {
            throw new IOException(o0.a("Source '", file, "' is a directory"));
        }
        if (file2.exists()) {
            throw new FileExistsException(o0.a("Destination '", file2, "' already exists"));
        }
        if (file2.isDirectory()) {
            throw new IOException(o0.a("Destination '", file2, "' is a directory"));
        }
        if (file.renameTo(file2)) {
            return;
        }
        r(file, file2, true);
        if (file.delete()) {
            return;
        }
        A(file2);
        throw new IOException("Failed to delete original file '" + file + "' after copy to '" + file2 + "'");
    }

    private static void g(File file) throws IOException {
        if (!file.exists()) {
            throw new IllegalArgumentException(file + " does not exist");
        }
        if (!file.isDirectory()) {
            throw new IllegalArgumentException(file + " is not a directory");
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException(androidx.core.content.h.a("Failed to list contents of ", file));
        }
        IOException e10 = null;
        for (File file2 : fileArrListFiles) {
            try {
                F(file2);
            } catch (IOException e11) {
                e10 = e11;
            }
        }
        if (e10 != null) {
            throw e10;
        }
    }

    public static void g0(File file, File file2, boolean z10) throws Throwable {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination directory must not be null");
        }
        if (!file2.exists() && z10) {
            file2.mkdirs();
        }
        if (file2.exists()) {
            if (!file2.isDirectory()) {
                throw new IOException(o0.a("Destination '", file2, "' is not a directory"));
            }
            f0(file, new File(file2, file.getName()));
        } else {
            throw new FileNotFoundException("Destination directory '" + file2 + "' does not exist [createDestDir=" + z10 + "]");
        }
    }

    public static boolean h(File file, File file2) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        boolean zExists = file.exists();
        if (zExists != file2.exists()) {
            return false;
        }
        if (!zExists) {
            return true;
        }
        if (file.isDirectory() || file2.isDirectory()) {
            throw new IOException("Can't compare directories, only files");
        }
        if (file.length() != file2.length()) {
            return false;
        }
        if (file.getCanonicalFile().equals(file2.getCanonicalFile())) {
            return true;
        }
        FileInputStream fileInputStream3 = null;
        try {
            fileInputStream2 = new FileInputStream(file);
            try {
                fileInputStream = new FileInputStream(file2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream = null;
        }
        try {
            boolean zJ = m.j(fileInputStream2, fileInputStream);
            m.b(fileInputStream2);
            m.b(fileInputStream);
            return zJ;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream3 = fileInputStream2;
            m.c(fileInputStream3);
            m.b(fileInputStream);
            throw th;
        }
    }

    public static void h0(File file, File file2, boolean z10) throws Throwable {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (!file.exists()) {
            throw new FileNotFoundException(o0.a("Source '", file, "' does not exist"));
        }
        if (file.isDirectory()) {
            e0(file, file2, z10);
        } else {
            g0(file, file2, z10);
        }
    }

    public static boolean i(File file, File file2, String str) throws Throwable {
        InputStreamReader inputStreamReader;
        InputStreamReader inputStreamReader2;
        boolean zExists = file.exists();
        if (zExists != file2.exists()) {
            return false;
        }
        if (!zExists) {
            return true;
        }
        if (file.isDirectory() || file2.isDirectory()) {
            throw new IOException("Can't compare directories, only files");
        }
        if (file.getCanonicalFile().equals(file2.getCanonicalFile())) {
            return true;
        }
        InputStreamReader inputStreamReader3 = null;
        try {
            if (str != null) {
                InputStreamReader inputStreamReader4 = new InputStreamReader(new FileInputStream(file), str);
                try {
                    inputStreamReader2 = new InputStreamReader(new FileInputStream(file2), str);
                    inputStreamReader3 = inputStreamReader4;
                    boolean zL = m.l(inputStreamReader3, inputStreamReader2);
                    m.b(inputStreamReader3);
                    m.b(inputStreamReader2);
                    return zL;
                } catch (Throwable th) {
                    th = th;
                    inputStreamReader = null;
                    inputStreamReader3 = inputStreamReader4;
                    m.e(inputStreamReader3);
                    m.b(inputStreamReader);
                    throw th;
                }
            }
            InputStreamReader inputStreamReader5 = new InputStreamReader(new FileInputStream(file));
            try {
                inputStreamReader2 = new InputStreamReader(new FileInputStream(file2));
                inputStreamReader3 = inputStreamReader5;
            } catch (Throwable th2) {
                th = th2;
                inputStreamReader = null;
                inputStreamReader3 = inputStreamReader5;
                m.e(inputStreamReader3);
                m.b(inputStreamReader);
                throw th;
            }
            try {
                boolean zL2 = m.l(inputStreamReader3, inputStreamReader2);
                m.b(inputStreamReader3);
                m.b(inputStreamReader2);
                return zL2;
            } catch (Throwable th3) {
                inputStreamReader = inputStreamReader2;
                th = th3;
                m.e(inputStreamReader3);
                m.b(inputStreamReader);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamReader = inputStreamReader3;
        }
        m.e(inputStreamReader3);
        m.b(inputStreamReader);
        throw th;
    }

    public static FileInputStream i0(File file) throws IOException {
        if (!file.exists()) {
            throw new FileNotFoundException(o0.a("File '", file, "' does not exist"));
        }
        if (file.isDirectory()) {
            throw new IOException(o0.a("File '", file, "' exists but is a directory"));
        }
        if (file.canRead()) {
            return new FileInputStream(file);
        }
        throw new IOException(o0.a("File '", file, "' cannot be read"));
    }

    public static File[] j(Collection<File> collection) {
        return (File[]) collection.toArray(new File[collection.size()]);
    }

    public static FileOutputStream j0(File file) throws IOException {
        return k0(file, false);
    }

    public static void k(File file, File file2) throws Throwable {
        m(file, file2, null, true);
    }

    public static FileOutputStream k0(File file, boolean z10) throws IOException {
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
                throw new IOException(o0.a("Directory '", parentFile, "' could not be created"));
            }
        } else {
            if (file.isDirectory()) {
                throw new IOException(o0.a("File '", file, "' exists but is a directory"));
            }
            if (!file.canWrite()) {
                throw new IOException(o0.a("File '", file, "' cannot be written to"));
            }
        }
        return new FileOutputStream(file, z10);
    }

    public static void l(File file, File file2, FileFilter fileFilter) throws Throwable {
        m(file, file2, fileFilter, true);
    }

    public static byte[] l0(File file) throws Throwable {
        FileInputStream fileInputStreamI0;
        try {
            fileInputStreamI0 = i0(file);
            try {
                byte[] bArrZ = m.Z(fileInputStreamI0, file.length());
                m.b(fileInputStreamI0);
                return bArrZ;
            } catch (Throwable th) {
                th = th;
                m.c(fileInputStreamI0);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStreamI0 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(File file, File file2, FileFilter fileFilter, boolean z10) throws Throwable {
        ArrayList arrayList;
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (!file.exists()) {
            throw new FileNotFoundException(o0.a("Source '", file, "' does not exist"));
        }
        if (!file.isDirectory()) {
            throw new IOException(o0.a("Source '", file, "' exists but is not a directory"));
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            throw new IOException("Source '" + file + "' and destination '" + file2 + "' are the same");
        }
        if (file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
            File[] fileArrListFiles = fileFilter == null ? file.listFiles() : file.listFiles(fileFilter);
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                arrayList = new ArrayList(fileArrListFiles.length);
                for (File file3 : fileArrListFiles) {
                    arrayList.add(new File(file2, file3.getName()).getCanonicalPath());
                }
            }
        } else {
            arrayList = null;
        }
        C(file, file2, fileFilter, z10, arrayList);
    }

    public static String m0(File file) throws IOException {
        return o0(file, Charset.defaultCharset());
    }

    public static void n(File file, File file2, boolean z10) throws Throwable {
        m(file, file2, null, z10);
    }

    public static String n0(File file, String str) throws IOException {
        return o0(file, b.a(str));
    }

    public static void o(File file, File file2) throws Throwable {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file.exists() && !file.isDirectory()) {
            throw new IllegalArgumentException(o0.a("Source '", file2, "' is not a directory"));
        }
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (file2.exists() && !file2.isDirectory()) {
            throw new IllegalArgumentException(o0.a("Destination '", file2, "' is not a directory"));
        }
        m(file, new File(file2, file.getName()), null, true);
    }

    public static String o0(File file, Charset charset) throws Throwable {
        FileInputStream fileInputStreamI0;
        try {
            fileInputStreamI0 = i0(file);
            try {
                String strT0 = m.t0(fileInputStreamI0, b.b(charset));
                m.b(fileInputStreamI0);
                return strT0;
            } catch (Throwable th) {
                th = th;
                m.c(fileInputStreamI0);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStreamI0 = null;
        }
    }

    public static long p(File file, OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return m.u(fileInputStream, outputStream);
        } finally {
            fileInputStream.close();
        }
    }

    public static List<String> p0(File file) throws IOException {
        return r0(file, Charset.defaultCharset());
    }

    public static void q(File file, File file2) throws Throwable {
        r(file, file2, true);
    }

    public static List<String> q0(File file, String str) throws IOException {
        return r0(file, b.a(str));
    }

    public static void r(File file, File file2, boolean z10) throws Throwable {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (!file.exists()) {
            throw new FileNotFoundException(o0.a("Source '", file, "' does not exist"));
        }
        if (file.isDirectory()) {
            throw new IOException(o0.a("Source '", file, "' exists but is a directory"));
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            throw new IOException("Source '" + file + "' and destination '" + file2 + "' are the same");
        }
        File parentFile = file2.getParentFile();
        if (parentFile != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
            throw new IOException(o0.a("Destination '", parentFile, "' directory cannot be created"));
        }
        if (file2.exists() && !file2.canWrite()) {
            throw new IOException(o0.a("Destination '", file2, "' exists but is read-only"));
        }
        D(file, file2, z10);
    }

    public static List<String> r0(File file, Charset charset) throws Throwable {
        FileInputStream fileInputStreamI0;
        try {
            fileInputStreamI0 = i0(file);
            try {
                List<String> listP = m.P(fileInputStreamI0, b.b(charset));
                m.b(fileInputStreamI0);
                return listP;
            } catch (Throwable th) {
                th = th;
                m.c(fileInputStreamI0);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStreamI0 = null;
        }
    }

    public static void s(File file, File file2) throws Throwable {
        t(file, file2, true);
    }

    private static org.apache.commons.io.filefilter.n s0(org.apache.commons.io.filefilter.n nVar) {
        return nVar == null ? org.apache.commons.io.filefilter.j.f116086b : org.apache.commons.io.filefilter.l.g(nVar, org.apache.commons.io.filefilter.h.f116082b);
    }

    public static void t(File file, File file2, boolean z10) throws Throwable {
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (file2.exists() && !file2.isDirectory()) {
            throw new IllegalArgumentException(o0.a("Destination '", file2, "' is not a directory"));
        }
        r(file, new File(file2, file.getName()), z10);
    }

    private static org.apache.commons.io.filefilter.n t0(org.apache.commons.io.filefilter.n nVar) {
        return org.apache.commons.io.filefilter.l.g(nVar, org.apache.commons.io.filefilter.l.E(org.apache.commons.io.filefilter.h.f116082b));
    }

    public static void u(InputStream inputStream, File file) throws IOException {
        try {
            FileOutputStream fileOutputStreamK0 = k0(file, false);
            try {
                m.m(inputStream, fileOutputStreamK0);
                fileOutputStreamK0.close();
                m.b(fileOutputStreamK0);
                m.b(inputStream);
            } catch (Throwable th) {
                m.d(fileOutputStreamK0);
                throw th;
            }
        } catch (Throwable th2) {
            m.c(inputStream);
            throw th2;
        }
    }

    public static long u0(File file) {
        if (file.exists()) {
            return file.isDirectory() ? w0(file) : file.length();
        }
        throw new IllegalArgumentException(file + " does not exist");
    }

    public static void v(URL url, File file) throws IOException {
        u(url.openStream(), file);
    }

    public static BigInteger v0(File file) {
        if (file.exists()) {
            return file.isDirectory() ? x0(file) : BigInteger.valueOf(file.length());
        }
        throw new IllegalArgumentException(file + " does not exist");
    }

    public static void w(URL url, File file, int i10, int i11) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        uRLConnectionOpenConnection.setConnectTimeout(i10);
        uRLConnectionOpenConnection.setReadTimeout(i11);
        u(uRLConnectionOpenConnection.getInputStream(), file);
    }

    public static long w0(File file) {
        c(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0L;
        }
        long jU0 = 0;
        for (File file2 : fileArrListFiles) {
            try {
                if (!U(file2)) {
                    jU0 += u0(file2);
                    if (jU0 < 0) {
                        break;
                    }
                } else {
                    continue;
                }
            } catch (IOException unused) {
            }
        }
        return jU0;
    }

    static String x(String str) {
        int i10;
        if (str == null || str.indexOf(37) < 0) {
            return str;
        }
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        int i11 = 0;
        while (i11 < length) {
            if (str.charAt(i11) == '%') {
                while (true) {
                    i10 = i11 + 3;
                    try {
                        try {
                            byteBufferAllocate.put((byte) Integer.parseInt(str.substring(i11 + 1, i10), 16));
                            if (i10 >= length) {
                                break;
                            }
                            try {
                                if (str.charAt(i10) != '%') {
                                    break;
                                }
                                i11 = i10;
                            } catch (RuntimeException unused) {
                                i11 = i10;
                                if (byteBufferAllocate.position() > 0) {
                                    byteBufferAllocate.flip();
                                    stringBuffer.append(f116138q.decode(byteBufferAllocate).toString());
                                    byteBufferAllocate.clear();
                                }
                                stringBuffer.append(str.charAt(i11));
                                i11++;
                            }
                        } catch (RuntimeException unused2) {
                        }
                    } finally {
                        if (byteBufferAllocate.position() > 0) {
                            byteBufferAllocate.flip();
                            stringBuffer.append(f116138q.decode(byteBufferAllocate).toString());
                            byteBufferAllocate.clear();
                        }
                    }
                }
                i11 = i10;
            }
            stringBuffer.append(str.charAt(i11));
            i11++;
        }
        return stringBuffer.toString();
    }

    public static BigInteger x0(File file) {
        c(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return BigInteger.ZERO;
        }
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (File file2 : fileArrListFiles) {
            try {
                if (!U(file2)) {
                    bigIntegerAdd = bigIntegerAdd.add(BigInteger.valueOf(u0(file2)));
                }
            } catch (IOException unused) {
            }
        }
        return bigIntegerAdd;
    }

    public static void y(File file) throws IOException {
        if (file.exists()) {
            if (!U(file)) {
                f(file);
            }
            if (!file.delete()) {
                throw new IOException(o0.a("Unable to delete directory ", file, "."));
            }
        }
    }

    public static File y0(URL url) {
        if (url == null || !"file".equalsIgnoreCase(url.getProtocol())) {
            return null;
        }
        return new File(x(url.getFile().replace('/', File.separatorChar)));
    }

    private static void z(File file) throws IOException {
        if (file.exists()) {
            file.deleteOnExit();
            if (U(file)) {
                return;
            }
            g(file);
        }
    }

    public static File[] z0(URL[] urlArr) {
        if (urlArr == null || urlArr.length == 0) {
            return f116137p;
        }
        File[] fileArr = new File[urlArr.length];
        for (int i10 = 0; i10 < urlArr.length; i10++) {
            URL url = urlArr[i10];
            if (url != null) {
                if (!url.getProtocol().equals("file")) {
                    throw new IllegalArgumentException("URL could not be converted to a File: " + url);
                }
                fileArr[i10] = y0(url);
            }
        }
        return fileArr;
    }
}