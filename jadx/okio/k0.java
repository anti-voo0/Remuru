package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.nio.file.CopyOption;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.io.path.PathsKt;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.s0;

/* JADX INFO: compiled from: NioFileSystemWrappingFileSystem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\r2\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010'\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010&J\u001f\u0010)\u001a\u00020(2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020(2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020(2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u0010*J\u001f\u00100\u001a\u00020(2\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010.J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00104¨\u00065"}, d2 = {"Lokio/k0;", "Lokio/l0;", "Ljava/nio/file/FileSystem;", "nioFileSystem", "<init>", "(Ljava/nio/file/FileSystem;)V", "Lokio/s0;", "Ljava/nio/file/Path;", "S", "(Lokio/s0;)Ljava/nio/file/Path;", "dir", "", "throwOnFailure", "", "N", "(Lokio/s0;Z)Ljava/util/List;", "path", "h", "(Lokio/s0;)Lokio/s0;", "Lokio/u;", "E", "(Lokio/s0;)Lokio/u;", "y", "(Lokio/s0;)Ljava/util/List;", "z", "file", "Lokio/t;", "F", "(Lokio/s0;)Lokio/t;", "mustCreate", "mustExist", "H", "(Lokio/s0;ZZ)Lokio/t;", "Lokio/c1;", "M", "(Lokio/s0;)Lokio/c1;", "Lokio/a1;", "K", "(Lokio/s0;Z)Lokio/a1;", "e", "", "n", "(Lokio/s0;Z)V", "source", "target", "g", "(Lokio/s0;Lokio/s0;)V", "r", "p", "", "toString", "()Ljava/lang/String;", "Ljava/nio/file/FileSystem;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNioFileSystemWrappingFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NioFileSystemWrappingFileSystem.kt\nokio/NioFileSystemWrappingFileSystem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,192:1\n1620#2,3:193\n1#3:196\n37#4,2:197\n37#4,2:199\n37#4,2:201\n*S KotlinDebug\n*F\n+ 1 NioFileSystemWrappingFileSystem.kt\nokio/NioFileSystemWrappingFileSystem\n*L\n77#1:193,3\n104#1:197,2\n125#1:199,2\n138#1:201,2\n*E\n"})
public final class k0 extends l0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final FileSystem f115891e;

    public k0(@qd.l FileSystem nioFileSystem) {
        Intrinsics.p(nioFileSystem, "nioFileSystem");
        this.f115891e = nioFileSystem;
    }

    private final List<s0> N(s0 s0Var, boolean z10) throws IOException {
        Path pathS = S(s0Var);
        try {
            List listU1 = PathsKt.u1(pathS, null, 1, null);
            ArrayList arrayList = new ArrayList();
            Iterator it = listU1.iterator();
            while (it.hasNext()) {
                arrayList.add(s0.a.i(s0.f115928b, (Path) it.next(), false, 1, null));
            }
            CollectionsKt.o0(arrayList);
            return arrayList;
        } catch (Exception unused) {
            if (!z10) {
                return null;
            }
            if (Files.exists(pathS, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                throw new IOException(h0.a("failed to list ", s0Var));
            }
            throw new FileNotFoundException(h0.a("no such file: ", s0Var));
        }
    }

    private final Path S(s0 s0Var) {
        Path path = this.f115891e.getPath(s0Var.toString(), new String[0]);
        Intrinsics.o(path, "getPath(...)");
        return path;
    }

    @Override // okio.l0, okio.i0, okio.v
    @qd.m
    public u E(@qd.l s0 path) {
        Intrinsics.p(path, "path");
        return Q(S(path));
    }

    @Override // okio.i0, okio.v
    @qd.l
    public t F(@qd.l s0 file) throws IOException {
        Intrinsics.p(file, "file");
        try {
            FileChannel fileChannelOpen = FileChannel.open(S(file), StandardOpenOption.READ);
            Intrinsics.m(fileChannelOpen);
            return new j0(false, fileChannelOpen);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException(h0.a("no such file: ", file));
        }
    }

    @Override // okio.i0, okio.v
    @qd.l
    public t H(@qd.l s0 file, boolean z10, boolean z11) throws IOException {
        Intrinsics.p(file, "file");
        if (z10 && z11) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
        }
        List listJ = CollectionsKt.j();
        ListBuilder listBuilder = (ListBuilder) listJ;
        listBuilder.add(StandardOpenOption.READ);
        listBuilder.add(StandardOpenOption.WRITE);
        if (z10) {
            listBuilder.add(StandardOpenOption.CREATE_NEW);
        } else if (!z11) {
            listBuilder.add(StandardOpenOption.CREATE);
        }
        List listB = CollectionsKt.b(listJ);
        try {
            Path pathS = S(file);
            StandardOpenOption[] standardOpenOptionArr = (StandardOpenOption[]) listB.toArray(new StandardOpenOption[0]);
            FileChannel fileChannelOpen = FileChannel.open(pathS, (OpenOption[]) Arrays.copyOf(standardOpenOptionArr, standardOpenOptionArr.length));
            Intrinsics.m(fileChannelOpen);
            return new j0(true, fileChannelOpen);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException(h0.a("no such file: ", file));
        }
    }

    @Override // okio.i0, okio.v
    @qd.l
    public a1 K(@qd.l s0 file, boolean z10) throws IOException {
        Intrinsics.p(file, "file");
        List listJ = CollectionsKt.j();
        if (z10) {
            ((ListBuilder) listJ).add(StandardOpenOption.CREATE_NEW);
        }
        List listB = CollectionsKt.b(listJ);
        try {
            Path pathS = S(file);
            StandardOpenOption[] standardOpenOptionArr = (StandardOpenOption[]) listB.toArray(new StandardOpenOption[0]);
            OpenOption[] openOptionArr = (OpenOption[]) Arrays.copyOf(standardOpenOptionArr, standardOpenOptionArr.length);
            OutputStream outputStreamNewOutputStream = Files.newOutputStream(pathS, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
            Intrinsics.o(outputStreamNewOutputStream, "newOutputStream(...)");
            return n0.m(outputStreamNewOutputStream);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException(h0.a("no such file: ", file));
        }
    }

    @Override // okio.i0, okio.v
    @qd.l
    public c1 M(@qd.l s0 file) throws IOException {
        Intrinsics.p(file, "file");
        try {
            InputStream inputStreamNewInputStream = Files.newInputStream(S(file), (OpenOption[]) Arrays.copyOf(new OpenOption[0], 0));
            Intrinsics.o(inputStreamNewInputStream, "newInputStream(...)");
            return n0.r(inputStreamNewInputStream);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException(h0.a("no such file: ", file));
        }
    }

    @Override // okio.i0, okio.v
    @qd.l
    public a1 e(@qd.l s0 file, boolean z10) throws IOException {
        Intrinsics.p(file, "file");
        List listJ = CollectionsKt.j();
        ListBuilder listBuilder = (ListBuilder) listJ;
        listBuilder.add(StandardOpenOption.APPEND);
        if (!z10) {
            listBuilder.add(StandardOpenOption.CREATE);
        }
        List listB = CollectionsKt.b(listJ);
        Path pathS = S(file);
        StandardOpenOption[] standardOpenOptionArr = (StandardOpenOption[]) listB.toArray(new StandardOpenOption[0]);
        OpenOption[] openOptionArr = (OpenOption[]) Arrays.copyOf(standardOpenOptionArr, standardOpenOptionArr.length);
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(pathS, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        Intrinsics.o(outputStreamNewOutputStream, "newOutputStream(...)");
        return n0.m(outputStreamNewOutputStream);
    }

    @Override // okio.l0, okio.i0, okio.v
    public void g(@qd.l s0 source, @qd.l s0 target) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(target, "target");
        try {
            Intrinsics.o(Files.move(S(source), S(target), (CopyOption[]) Arrays.copyOf(new CopyOption[]{StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING}, 2)), "move(...)");
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e10) {
            throw new FileNotFoundException(e10.getMessage());
        }
    }

    @Override // okio.i0, okio.v
    @qd.l
    public s0 h(@qd.l s0 path) throws IOException {
        Intrinsics.p(path, "path");
        try {
            s0.a aVar = s0.f115928b;
            Path realPath = S(path).toRealPath(new LinkOption[0]);
            Intrinsics.o(realPath, "toRealPath(...)");
            return s0.a.i(aVar, realPath, false, 1, null);
        } catch (NoSuchFileException unused) {
            throw new FileNotFoundException(h0.a("no such file: ", path));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // okio.i0, okio.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void n(@qd.l s0 dir, boolean z10) throws IOException {
        boolean z11;
        Intrinsics.p(dir, "dir");
        u uVarE = E(dir);
        if (uVarE != null) {
            z11 = uVarE.j();
        }
        if (z11 && z10) {
            throw new IOException(dir + " already exists.");
        }
        try {
            Intrinsics.o(Files.createDirectory(S(dir), (FileAttribute[]) Arrays.copyOf(new FileAttribute[0], 0)), "createDirectory(...)");
        } catch (IOException e10) {
            if (!z11) {
                throw new IOException(h0.a("failed to create directory: ", dir), e10);
            }
        }
    }

    @Override // okio.l0, okio.i0, okio.v
    public void p(@qd.l s0 source, @qd.l s0 target) {
        Intrinsics.p(source, "source");
        Intrinsics.p(target, "target");
        Intrinsics.o(Files.createSymbolicLink(S(source), S(target), (FileAttribute[]) Arrays.copyOf(new FileAttribute[0], 0)), "createSymbolicLink(...)");
    }

    @Override // okio.i0, okio.v
    public void r(@qd.l s0 path, boolean z10) throws IOException {
        Intrinsics.p(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        Path pathS = S(path);
        try {
            Files.delete(pathS);
        } catch (NoSuchFileException unused) {
            if (z10) {
                throw new FileNotFoundException(h0.a("no such file: ", path));
            }
        } catch (IOException unused2) {
            if (Files.exists(pathS, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                throw new IOException(h0.a("failed to delete ", path));
            }
        }
    }

    @Override // okio.l0, okio.i0
    @qd.l
    public String toString() {
        String strV = ((ClassReference) Reflection.d(this.f115891e.getClass())).V();
        Intrinsics.m(strV);
        return strV;
    }

    @Override // okio.i0, okio.v
    @qd.l
    public List<s0> y(@qd.l s0 dir) throws IOException {
        Intrinsics.p(dir, "dir");
        List<s0> listN = N(dir, true);
        Intrinsics.m(listN);
        return listN;
    }

    @Override // okio.i0, okio.v
    @qd.m
    public List<s0> z(@qd.l s0 dir) {
        Intrinsics.p(dir, "dir");
        return N(dir, false);
    }
}