package com.google.common.io;

import androidx.camera.camera2.internal.q2;
import androidx.compose.runtime.l2;
import com.google.common.collect.k6;
import com.google.common.collect.y6;
import com.google.common.graph.s1;
import com.google.common.graph.t1;
import com.google.common.io.f.a;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Files.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s1<File> f84274a = new b();

    /* JADX INFO: compiled from: Files.java */
    class a implements z<List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<String> f84275a = new ArrayList();

        a() {
        }

        @Override // com.google.common.io.z
        public boolean b(String line) {
            this.f84275a.add(line);
            return true;
        }

        @Override // com.google.common.io.z
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<String> a() {
            return this.f84275a;
        }
    }

    /* JADX INFO: compiled from: Files.java */
    class b implements s1<File> {
        b() {
        }

        @Override // com.google.common.graph.s1
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public Iterable<File> a(File file) {
            File[] fileArrListFiles;
            return (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) ? k6.I() : Collections.unmodifiableList(Arrays.asList(fileArrListFiles));
        }
    }

    /* JADX INFO: compiled from: Files.java */
    private static final class d extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f84278a;

        /* synthetic */ d(File file, a aVar) {
            this(file);
        }

        @Override // com.google.common.io.f
        public byte[] o() throws IOException {
            o oVarB = o.b();
            try {
                FileInputStream fileInputStreamM = m();
                oVarB.c(fileInputStreamM);
                return h.v(fileInputStreamM, fileInputStreamM.getChannel().size());
            } finally {
            }
        }

        @Override // com.google.common.io.f
        public long p() throws IOException {
            if (this.f84278a.isFile()) {
                return this.f84278a.length();
            }
            throw new FileNotFoundException(this.f84278a.toString());
        }

        @Override // com.google.common.io.f
        public com.google.common.base.e0<Long> q() {
            return this.f84278a.isFile() ? com.google.common.base.e0.f(Long.valueOf(this.f84278a.length())) : com.google.common.base.e0.a();
        }

        @Override // com.google.common.io.f
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public FileInputStream m() throws IOException {
            return new FileInputStream(this.f84278a);
        }

        public String toString() {
            return "Files.asByteSource(" + this.f84278a + ")";
        }

        private d(File file) {
            file.getClass();
            this.f84278a = file;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Files.java */
    private static abstract class e implements com.google.common.base.k0<File> {
        public static final e IS_DIRECTORY = new a("IS_DIRECTORY", 0);
        public static final e IS_FILE = new b("IS_FILE", 1);
        private static final /* synthetic */ e[] $VALUES = a();

        /* JADX INFO: compiled from: Files.java */
        enum a extends e {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.base.k0
            public boolean apply(File file) {
                return file.isDirectory();
            }

            public boolean b(File file) {
                return file.isDirectory();
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Files.isDirectory()";
            }
        }

        /* JADX INFO: compiled from: Files.java */
        enum b extends e {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.base.k0
            public boolean apply(File file) {
                return file.isFile();
            }

            public boolean b(File file) {
                return file.isFile();
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Files.isFile()";
            }
        }

        private e(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ e[] a() {
            return new e[]{IS_DIRECTORY, IS_FILE};
        }

        public static e valueOf(String name) {
            return (e) Enum.valueOf(e.class, name);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }

        e(String str, int i10, a aVar) {
        }
    }

    private u() {
    }

    @f0
    @Deprecated
    @y5.a
    @y5.l(imports = {"com.google.common.io.Files"}, replacement = "Files.asCharSource(file, charset).readLines(callback)")
    public static <T> T A(File file, Charset charset, z<T> zVar) throws IOException {
        return (T) e(file, charset).q(zVar);
    }

    public static List<String> B(File file, Charset charset) throws IOException {
        return (List) e(file, charset).q(new a());
    }

    public static String C(String pathname) {
        pathname.getClass();
        if (pathname.length() == 0) {
            return ".";
        }
        Iterable<String> iterableN = com.google.common.base.o0.h('/').g().n(pathname);
        ArrayList arrayList = new ArrayList();
        for (String str : iterableN) {
            str.getClass();
            if (!str.equals(".")) {
                if (!str.equals("..")) {
                    arrayList.add(str);
                } else if (arrayList.size() <= 0 || ((String) l2.a(arrayList, 1)).equals("..")) {
                    arrayList.add("..");
                } else {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
        }
        String strM = com.google.common.base.a0.o('/').m(arrayList.iterator());
        if (pathname.charAt(0) == '/') {
            strM = q2.a("/", strM);
        }
        while (strM.startsWith("/../")) {
            strM = strM.substring(3);
        }
        return strM.equals("/..") ? "/" : "".equals(strM) ? "." : strM;
    }

    public static byte[] D(File file) throws IOException {
        return c(file).o();
    }

    @y5.l(imports = {"com.google.common.io.Files"}, replacement = "Files.asCharSource(file, charset).read()")
    @Deprecated
    public static String E(File file, Charset charset) throws IOException {
        return e(file, charset).n();
    }

    public static void F(File file) throws IOException {
        file.getClass();
        if (!file.createNewFile() && !file.setLastModified(System.currentTimeMillis())) {
            throw new IOException(androidx.core.content.h.a("Unable to update modification time of ", file));
        }
    }

    @y5.l(imports = {"com.google.common.io.Files"}, replacement = "Files.asCharSink(to, charset).write(from)")
    @Deprecated
    public static void G(CharSequence from, File to, Charset charset) throws IOException {
        d(to, charset, new t[0]).c(from);
    }

    public static void H(byte[] from, File to) throws IOException {
        b(to, new t[0]).d(from);
    }

    @y5.l(imports = {"com.google.common.io.FileWriteMode", "com.google.common.io.Files"}, replacement = "Files.asCharSink(to, charset, FileWriteMode.APPEND).write(from)")
    @Deprecated
    public static void a(CharSequence from, File to, Charset charset) throws IOException {
        d(to, charset, t.APPEND).c(from);
    }

    public static com.google.common.io.e b(File file, t... modes) {
        return new c(file, modes, null);
    }

    public static f c(File file) {
        return new d(file, null);
    }

    public static j d(File file, Charset charset, t... modes) {
        return b(file, modes).a(charset);
    }

    public static k e(File file, Charset charset) {
        return c(file).new a(charset);
    }

    public static void f(File from, File to) throws IOException {
        com.google.common.base.j0.y(!from.equals(to), "Source %s and destination %s must be different", from, to);
        c(from).f(b(to, new t[0]));
    }

    public static void g(File from, OutputStream to) throws IOException {
        c(from).g(to);
    }

    @y5.l(imports = {"com.google.common.io.Files"}, replacement = "Files.asCharSource(from, charset).copyTo(to)")
    @Deprecated
    public static void h(File from, Charset charset, Appendable to) throws IOException {
        e(from, charset).f(to);
    }

    public static void i(File file) throws IOException {
        file.getClass();
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (!parentFile.isDirectory()) {
            throw new IOException(androidx.core.content.h.a("Unable to create parent directories of ", file));
        }
    }

    @com.google.common.annotations.a
    @Deprecated
    public static File j() {
        return j0.f84240a.a();
    }

    public static boolean k(File file1, File file2) throws IOException {
        file1.getClass();
        file2.getClass();
        if (file1 == file2 || file1.equals(file2)) {
            return true;
        }
        long length = file1.length();
        long length2 = file2.length();
        if (length == 0 || length2 == 0 || length == length2) {
            return c(file1).e(c(file2));
        }
        return false;
    }

    public static t1<File> l() {
        return t1.h(f84274a);
    }

    public static String m(String fullName) {
        fullName.getClass();
        String name = new File(fullName).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? "" : name.substring(iLastIndexOf + 1);
    }

    public static String n(String file) {
        file.getClass();
        String name = new File(file).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf == -1 ? name : name.substring(0, iLastIndexOf);
    }

    @y5.l(imports = {"com.google.common.io.Files"}, replacement = "Files.asByteSource(file).hash(hashFunction)")
    @Deprecated
    public static com.google.common.hash.p o(File file, com.google.common.hash.q hashFunction) throws IOException {
        return c(file).j(hashFunction);
    }

    public static com.google.common.base.k0<File> p() {
        return e.IS_DIRECTORY;
    }

    public static com.google.common.base.k0<File> q() {
        return e.IS_FILE;
    }

    public static MappedByteBuffer r(File file) throws IOException {
        file.getClass();
        return u(file, FileChannel.MapMode.READ_ONLY, -1L);
    }

    public static MappedByteBuffer s(File file, FileChannel.MapMode mode) throws IOException {
        return u(file, mode, -1L);
    }

    public static MappedByteBuffer t(File file, FileChannel.MapMode mode, long size) throws IOException {
        com.google.common.base.j0.p(size >= 0, "size (%s) may not be negative", size);
        return u(file, mode, size);
    }

    private static MappedByteBuffer u(File file, FileChannel.MapMode mode, long size) throws IOException {
        file.getClass();
        mode.getClass();
        o oVarB = o.b();
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, mode == FileChannel.MapMode.READ_ONLY ? "r" : "rw");
            oVarB.c(randomAccessFile);
            FileChannel channel = randomAccessFile.getChannel();
            oVarB.c(channel);
            if (size == -1) {
                size = channel.size();
            }
            return channel.map(mode, 0L, size);
        } finally {
        }
    }

    public static void v(File from, File to) throws IOException {
        from.getClass();
        to.getClass();
        com.google.common.base.j0.y(!from.equals(to), "Source %s and destination %s must be different", from, to);
        if (from.renameTo(to)) {
            return;
        }
        f(from, to);
        if (from.delete()) {
            return;
        }
        if (!to.delete()) {
            throw new IOException(androidx.core.content.h.a("Unable to delete ", to));
        }
        throw new IOException(androidx.core.content.h.a("Unable to delete ", from));
    }

    public static BufferedReader w(File file, Charset charset) throws FileNotFoundException {
        file.getClass();
        charset.getClass();
        return new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
    }

    public static BufferedWriter x(File file, Charset charset) throws FileNotFoundException {
        file.getClass();
        charset.getClass();
        return new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset));
    }

    @f0
    @Deprecated
    @y5.a
    @y5.l(imports = {"com.google.common.io.Files"}, replacement = "Files.asByteSource(file).read(processor)")
    public static <T> T y(File file, com.google.common.io.d<T> dVar) throws IOException {
        return (T) c(file).n(dVar);
    }

    @Deprecated
    @y5.l(imports = {"com.google.common.io.Files"}, replacement = "Files.asCharSource(file, charset).readFirstLine()")
    @tb.a
    public static String z(File file, Charset charset) throws IOException {
        return e(file, charset).o();
    }

    /* JADX INFO: compiled from: Files.java */
    private static final class c extends com.google.common.io.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f84276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y6<t> f84277b;

        private c(File file, t... modes) {
            file.getClass();
            this.f84276a = file;
            this.f84277b = y6.F(modes);
        }

        @Override // com.google.common.io.e
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public FileOutputStream c() throws IOException {
            return new FileOutputStream(this.f84276a, this.f84277b.contains(t.APPEND));
        }

        public String toString() {
            return "Files.asByteSink(" + this.f84276a + ", " + this.f84277b + ")";
        }

        /* synthetic */ c(File file, t[] tVarArr, a aVar) {
            this(file, tVarArr);
        }
    }
}