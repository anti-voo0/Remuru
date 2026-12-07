package kotlin.io;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FileTreeWalk;
import kotlin.io.FileTreeWalk.FileTreeWalkIterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.commons.io.j;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0010\u001a1\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a1\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0019\u0010\t\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000b\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\r\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\f\u001a\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u0003*\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\f\u001a\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u0000*\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\n\u001a-\u0010\u0015\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016\u001a?\u0010\u001b\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u001a\b\u0002\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001d\u001a\u00020\u0011*\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010 \u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b \u0010!\u001a\u0019\u0010\"\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0019\u0010$\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003¢\u0006\u0004\b$\u0010!\u001a\u0019\u0010%\u001a\u00020\u0011*\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0000¢\u0006\u0004\b%\u0010#\u001a\u0011\u0010&\u001a\u00020\u0003*\u00020\u0003¢\u0006\u0004\b&\u0010'\u001a\u0013\u0010)\u001a\u00020(*\u00020(H\u0002¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030+*\b\u0012\u0004\u0012\u00020\u00030+H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010/\u001a\u00020\u0003*\u00020\u00032\u0006\u0010.\u001a\u00020\u0003¢\u0006\u0004\b/\u0010\f\u001a\u0019\u00100\u001a\u00020\u0003*\u00020\u00032\u0006\u0010.\u001a\u00020\u0000¢\u0006\u0004\b0\u00101\u001a\u0019\u00102\u001a\u00020\u0003*\u00020\u00032\u0006\u0010.\u001a\u00020\u0003¢\u0006\u0004\b2\u0010\f\u001a\u0019\u00103\u001a\u00020\u0003*\u00020\u00032\u0006\u0010.\u001a\u00020\u0000¢\u0006\u0004\b3\u00101\"\u0015\u00106\u001a\u00020\u0000*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b4\u00105\"\u0015\u00108\u001a\u00020\u0000*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b7\u00105\"\u0015\u0010:\u001a\u00020\u0000*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b9\u00105¨\u0006;"}, d2 = {"", "prefix", "suffix", "Ljava/io/File;", "directory", "Y", "(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;", "a0", "base", "u0", "(Ljava/io/File;Ljava/io/File;)Ljava/lang/String;", "l0", "(Ljava/io/File;Ljava/io/File;)Ljava/io/File;", "n0", "m0", "v0", "target", "", "overwrite", "", "bufferSize", "W", "(Ljava/io/File;Ljava/io/File;ZI)Ljava/io/File;", "Lkotlin/Function2;", "Ljava/io/IOException;", "Lkotlin/io/OnErrorAction;", "onError", "T", "(Ljava/io/File;Ljava/io/File;ZLkotlin/jvm/functions/Function2;)Z", "c0", "(Ljava/io/File;)Z", "other", "s0", "(Ljava/io/File;Ljava/io/File;)Z", "t0", "(Ljava/io/File;Ljava/lang/String;)Z", "d0", "e0", "i0", "(Ljava/io/File;)Ljava/io/File;", "Lkotlin/io/FilePathComponents;", "k0", "(Lkotlin/io/FilePathComponents;)Lkotlin/io/FilePathComponents;", "", "j0", "(Ljava/util/List;)Ljava/util/List;", "relative", "o0", "p0", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "q0", "r0", "f0", "(Ljava/io/File;)Ljava/lang/String;", "extension", "g0", "invariantSeparatorsPath", "h0", "nameWithoutExtension", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/io/FilesKt")
@SourceDebugExtension({"SMAP\nUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Utils.kt\nkotlin/io/FilesKt__UtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,473:1\n1#2:474\n1292#3,3:475\n*S KotlinDebug\n*F\n+ 1 Utils.kt\nkotlin/io/FilesKt__UtilsKt\n*L\n347#1:475,3\n*E\n"})
public class g extends e {

    /* JADX INFO: compiled from: Utils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f108163a = new a();

        a() {
        }

        public final Void d(File file, IOException exception) throws IOException {
            Intrinsics.p(file, "<unused var>");
            Intrinsics.p(exception, "exception");
            throw exception;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
            d((File) obj, (IOException) obj2);
            throw null;
        }
    }

    public static final boolean T(@l File file, @l File target, boolean z10, @l final Function2<? super File, ? super IOException, ? extends OnErrorAction> onError) throws IOException {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(target, "target");
        Intrinsics.p(onError, "onError");
        if (!file.exists()) {
            return onError.invoke(file, new NoSuchFileException(file, null, "The source file doesn't exist.", 2, null)) != OnErrorAction.TERMINATE;
        }
        try {
            FileTreeWalk.FileTreeWalkIterator fileTreeWalkIterator = e.R(file).k(new Function2() { // from class: kotlin.io.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return g.V(onError, (File) obj, (IOException) obj2);
                }
            }).new FileTreeWalkIterator();
            while (fileTreeWalkIterator.hasNext()) {
                File file2 = (File) fileTreeWalkIterator.next();
                if (file2.exists()) {
                    File file3 = new File(target, u0(file2, file));
                    if (file3.exists() && (!file2.isDirectory() || !file3.isDirectory())) {
                        if (z10) {
                            if (file3.isDirectory()) {
                                if (!c0(file3)) {
                                }
                            } else if (!file3.delete()) {
                            }
                        }
                        if (onError.invoke(file3, new FileAlreadyExistsException(file2, file3, "The destination file already exists.")) == OnErrorAction.TERMINATE) {
                            return false;
                        }
                    }
                    if (file2.isDirectory()) {
                        file3.mkdirs();
                    } else {
                        boolean z11 = z10;
                        X(file2, file3, z11, 0, 4, null);
                        if (file3.length() != file2.length() && onError.invoke(file2, new IOException("Source file wasn't copied completely, length of destination file differs.")) == OnErrorAction.TERMINATE) {
                            return false;
                        }
                        z10 = z11;
                    }
                } else {
                    if (onError.invoke(file2, new NoSuchFileException(file2, null, "The source file doesn't exist.", 2, null)) == OnErrorAction.TERMINATE) {
                        return false;
                    }
                }
            }
            return true;
        } catch (h unused) {
            return false;
        }
    }

    public static /* synthetic */ boolean U(File file, File file2, boolean z10, Function2 function2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            function2 = a.f108163a;
        }
        return T(file, file2, z10, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(Function2 function2, File f10, IOException e10) throws h {
        Intrinsics.p(f10, "f");
        Intrinsics.p(e10, "e");
        if (function2.invoke(f10, e10) != OnErrorAction.TERMINATE) {
            return Unit.f107790a;
        }
        throw new h(f10);
    }

    @l
    public static final File W(@l File file, @l File target, boolean z10, int i10) throws IOException {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(target, "target");
        if (!file.exists()) {
            throw new NoSuchFileException(file, null, "The source file doesn't exist.", 2, null);
        }
        if (target.exists()) {
            if (!z10) {
                throw new FileAlreadyExistsException(file, target, "The destination file already exists.");
            }
            if (!target.delete()) {
                throw new FileAlreadyExistsException(file, target, "Tried to overwrite the destination, but failed to delete it.");
            }
        }
        if (file.isDirectory()) {
            if (target.mkdirs()) {
                return target;
            }
            throw new FileSystemException(file, target, "Failed to create target directory.");
        }
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(target);
            try {
                ByteStreamsKt.k(fileInputStream, fileOutputStream, i10);
                fileOutputStream.close();
                fileInputStream.close();
                return target;
            } finally {
            }
        } finally {
        }
    }

    public static /* synthetic */ File X(File file, File file2, boolean z10, int i10, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 8192;
        }
        W(file, file2, z10, i10);
        return file2;
    }

    @Deprecated(message = "Avoid creating temporary directories in the default temp location with this function due to too wide permissions on the newly created directory. Use kotlin.io.path.createTempDirectory instead.")
    @l
    public static final File Y(@l String prefix, @m String str, @m File file) throws IOException {
        Intrinsics.p(prefix, "prefix");
        File fileCreateTempFile = File.createTempFile(prefix, str, file);
        fileCreateTempFile.delete();
        if (fileCreateTempFile.mkdir()) {
            return fileCreateTempFile;
        }
        throw new IOException("Unable to create temporary directory " + fileCreateTempFile + j.f116242a);
    }

    public static /* synthetic */ File Z(String str, String str2, File file, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "tmp";
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            file = null;
        }
        return Y(str, str2, file);
    }

    @Deprecated(message = "Avoid creating temporary files in the default temp location with this function due to too wide permissions on the newly created file. Use kotlin.io.path.createTempFile instead or resort to java.io.File.createTempFile.")
    @l
    public static final File a0(@l String prefix, @m String str, @m File file) throws IOException {
        Intrinsics.p(prefix, "prefix");
        File fileCreateTempFile = File.createTempFile(prefix, str, file);
        Intrinsics.o(fileCreateTempFile, "createTempFile(...)");
        return fileCreateTempFile;
    }

    public static /* synthetic */ File b0(String str, String str2, File file, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "tmp";
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            file = null;
        }
        return a0(str, str2, file);
    }

    public static final boolean c0(@l File file) {
        Intrinsics.p(file, "<this>");
        while (true) {
            boolean z10 = true;
            for (File file2 : e.Q(file)) {
                if (!file2.delete() && file2.exists()) {
                    z10 = false;
                } else {
                    if (z10) {
                        break;
                    }
                    z10 = false;
                }
            }
            return z10;
        }
    }

    public static final boolean d0(@l File file, @l File other) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(other, "other");
        FilePathComponents filePathComponentsF = b.f(file);
        FilePathComponents filePathComponentsF2 = b.f(other);
        if (filePathComponentsF2.i()) {
            return file.equals(other);
        }
        int iH = filePathComponentsF.h() - filePathComponentsF2.h();
        if (iH < 0) {
            return false;
        }
        return filePathComponentsF.g().subList(iH, filePathComponentsF.h()).equals(filePathComponentsF2.g());
    }

    public static final boolean e0(@l File file, @l String other) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(other, "other");
        return d0(file, new File(other));
    }

    @l
    public static String f0(@l File file) {
        Intrinsics.p(file, "<this>");
        String name = file.getName();
        Intrinsics.o(name, "getName(...)");
        return StringsKt.N5(name, j.f116242a, "");
    }

    @l
    public static final String g0(@l File file) {
        Intrinsics.p(file, "<this>");
        char c10 = File.separatorChar;
        if (c10 != '/') {
            String path = file.getPath();
            Intrinsics.o(path, "getPath(...)");
            return StringsKt.y2(path, c10, '/', false, 4, null);
        }
        String path2 = file.getPath();
        Intrinsics.o(path2, "getPath(...)");
        return path2;
    }

    @l
    public static final String h0(@l File file) {
        Intrinsics.p(file, "<this>");
        String name = file.getName();
        Intrinsics.o(name, "getName(...)");
        return StringsKt.Y5(name, ".", null, 2, null);
    }

    @l
    public static final File i0(@l File file) {
        Intrinsics.p(file, "<this>");
        FilePathComponents filePathComponentsF = b.f(file);
        File fileE = filePathComponentsF.e();
        List<File> listJ0 = j0(filePathComponentsF.g());
        String separator = File.separator;
        Intrinsics.o(separator, "separator");
        return p0(fileE, CollectionsKt.r3(listJ0, separator, null, null, 0, null, null, 62, null));
    }

    private static final List<File> j0(List<? extends File> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (File file : list) {
            String name = file.getName();
            if (Intrinsics.g(name, ".")) {
                Unit unit = Unit.f107790a;
            } else if (!Intrinsics.g(name, "..")) {
                arrayList.add(file);
            } else if (arrayList.isEmpty() || Intrinsics.g(((File) CollectionsKt.u3(arrayList)).getName(), "..")) {
                arrayList.add(file);
            }
        }
        return arrayList;
    }

    private static final FilePathComponents k0(FilePathComponents filePathComponents) {
        return new FilePathComponents(filePathComponents.e(), j0(filePathComponents.g()));
    }

    @l
    public static final File l0(@l File file, @l File base) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(base, "base");
        return new File(u0(file, base));
    }

    @m
    public static final File m0(@l File file, @l File base) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(base, "base");
        String strV0 = v0(file, base);
        if (strV0 != null) {
            return new File(strV0);
        }
        return null;
    }

    @l
    public static final File n0(@l File file, @l File base) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(base, "base");
        String strV0 = v0(file, base);
        return strV0 != null ? new File(strV0) : file;
    }

    @l
    public static final File o0(@l File file, @l File relative) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(relative, "relative");
        if (b.d(relative)) {
            return relative;
        }
        String string = file.toString();
        Intrinsics.o(string, "toString(...)");
        if (string.length() != 0) {
            char c10 = File.separatorChar;
            if (!StringsKt.s3(string, c10, false, 2, null)) {
                return new File(string + c10 + relative);
            }
        }
        return new File(string + relative);
    }

    @l
    public static final File p0(@l File file, @l String relative) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(relative, "relative");
        return o0(file, new File(relative));
    }

    @l
    public static final File q0(@l File file, @l File relative) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(relative, "relative");
        FilePathComponents filePathComponentsF = b.f(file);
        return o0(o0(filePathComponentsF.e(), filePathComponentsF.h() == 0 ? new File("..") : filePathComponentsF.j(0, filePathComponentsF.h() - 1)), relative);
    }

    @l
    public static final File r0(@l File file, @l String relative) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(relative, "relative");
        return q0(file, new File(relative));
    }

    public static boolean s0(@l File file, @l File other) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(other, "other");
        FilePathComponents filePathComponentsF = b.f(file);
        FilePathComponents filePathComponentsF2 = b.f(other);
        if (Intrinsics.g(filePathComponentsF.e(), filePathComponentsF2.e()) && filePathComponentsF.h() >= filePathComponentsF2.h()) {
            return filePathComponentsF.g().subList(0, filePathComponentsF2.h()).equals(filePathComponentsF2.g());
        }
        return false;
    }

    public static final boolean t0(@l File file, @l String other) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(other, "other");
        return s0(file, new File(other));
    }

    @l
    public static final String u0(@l File file, @l File base) {
        Intrinsics.p(file, "<this>");
        Intrinsics.p(base, "base");
        String strV0 = v0(file, base);
        if (strV0 != null) {
            return strV0;
        }
        throw new IllegalArgumentException("this and base files have different roots: " + file + " and " + base + j.f116242a);
    }

    private static final String v0(File file, File file2) {
        FilePathComponents filePathComponentsK0 = k0(b.f(file));
        FilePathComponents filePathComponentsK02 = k0(b.f(file2));
        if (!Intrinsics.g(filePathComponentsK0.e(), filePathComponentsK02.e())) {
            return null;
        }
        int iH = filePathComponentsK02.h();
        int iH2 = filePathComponentsK0.h();
        int iMin = Math.min(iH2, iH);
        int i10 = 0;
        while (i10 < iMin && Intrinsics.g(filePathComponentsK0.g().get(i10), filePathComponentsK02.g().get(i10))) {
            i10++;
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = iH - 1;
        if (i10 <= i11) {
            while (!Intrinsics.g(((File) filePathComponentsK02.g().get(i11)).getName(), "..")) {
                sb2.append("..");
                if (i11 != i10) {
                    sb2.append(File.separatorChar);
                }
                if (i11 != i10) {
                    i11--;
                }
            }
            return null;
        }
        if (i10 < iH2) {
            if (i10 < iH) {
                sb2.append(File.separatorChar);
            }
            List listG2 = CollectionsKt.g2(filePathComponentsK0.g(), i10);
            String separator = File.separator;
            Intrinsics.o(separator, "separator");
            CollectionsKt.p3(listG2, sb2, separator, null, null, 0, null, null, w.f117690k2, null);
        }
        return sb2.toString();
    }
}