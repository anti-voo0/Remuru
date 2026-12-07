package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.s0;

/* JADX INFO: compiled from: JvmSystemFileSystem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000b*\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b&\u0010%J\u001f\u0010'\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010-\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010(J\u001f\u0010.\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004H\u0016¢\u0006\u0004\b.\u0010,J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"Lokio/i0;", "Lokio/v;", "<init>", "()V", "Lokio/s0;", "dir", "", "throwOnFailure", "", "N", "(Lokio/s0;Z)Ljava/util/List;", "", "P", "(Lokio/s0;)V", "O", "path", "h", "(Lokio/s0;)Lokio/s0;", "Lokio/u;", "E", "(Lokio/s0;)Lokio/u;", "y", "(Lokio/s0;)Ljava/util/List;", "z", "file", "Lokio/t;", "F", "(Lokio/s0;)Lokio/t;", "mustCreate", "mustExist", "H", "(Lokio/s0;ZZ)Lokio/t;", "Lokio/c1;", "M", "(Lokio/s0;)Lokio/c1;", "Lokio/a1;", "K", "(Lokio/s0;Z)Lokio/a1;", "e", "n", "(Lokio/s0;Z)V", "source", "target", "g", "(Lokio/s0;Lokio/s0;)V", "r", "p", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJvmSystemFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmSystemFileSystem.kt\nokio/JvmSystemFileSystem\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,158:1\n11400#2,3:159\n*S KotlinDebug\n*F\n+ 1 JvmSystemFileSystem.kt\nokio/JvmSystemFileSystem\n*L\n77#1:159,3\n*E\n"})
public class i0 extends v {
    private final List<s0> N(s0 s0Var, boolean z10) throws IOException {
        File fileB = s0Var.B();
        String[] list = fileB.list();
        if (list == null) {
            if (!z10) {
                return null;
            }
            if (fileB.exists()) {
                throw new IOException(h0.a("failed to list ", s0Var));
            }
            throw new FileNotFoundException(h0.a("no such file: ", s0Var));
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            Intrinsics.m(str);
            arrayList.add(s0Var.s(str));
        }
        CollectionsKt.o0(arrayList);
        return arrayList;
    }

    private final void O(s0 s0Var) throws IOException {
        if (w(s0Var)) {
            throw new IOException(s0Var + " already exists.");
        }
    }

    private final void P(s0 s0Var) throws IOException {
        if (w(s0Var)) {
            return;
        }
        throw new IOException(s0Var + " doesn't exist.");
    }

    @Override // okio.v
    @qd.m
    public u E(@qd.l s0 path) {
        Intrinsics.p(path, "path");
        File fileB = path.B();
        boolean zIsFile = fileB.isFile();
        boolean zIsDirectory = fileB.isDirectory();
        long jLastModified = fileB.lastModified();
        long length = fileB.length();
        if (!zIsFile && !zIsDirectory && jLastModified == 0 && length == 0 && !fileB.exists()) {
            return null;
        }
        return new u(zIsFile, zIsDirectory, null, Long.valueOf(length), null, Long.valueOf(jLastModified), null, null, 128, null);
    }

    @Override // okio.v
    @qd.l
    public t F(@qd.l s0 file) {
        Intrinsics.p(file, "file");
        return new g0(false, new RandomAccessFile(file.B(), "r"));
    }

    @Override // okio.v
    @qd.l
    public t H(@qd.l s0 file, boolean z10, boolean z11) throws IOException {
        Intrinsics.p(file, "file");
        if (z10 && z11) {
            throw new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.");
        }
        if (z10) {
            O(file);
        }
        if (z11) {
            P(file);
        }
        return new g0(true, new RandomAccessFile(file.B(), "rw"));
    }

    @Override // okio.v
    @qd.l
    public a1 K(@qd.l s0 file, boolean z10) throws IOException {
        Intrinsics.p(file, "file");
        if (z10) {
            O(file);
        }
        return n0.p(file.B(), false, 1, null);
    }

    @Override // okio.v
    @qd.l
    public c1 M(@qd.l s0 file) {
        Intrinsics.p(file, "file");
        return n0.q(file.B());
    }

    @Override // okio.v
    @qd.l
    public a1 e(@qd.l s0 file, boolean z10) throws IOException {
        Intrinsics.p(file, "file");
        if (z10) {
            P(file);
        }
        return n0.l(file.B(), true);
    }

    @Override // okio.v
    public void g(@qd.l s0 source, @qd.l s0 target) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(target, "target");
        if (source.B().renameTo(target.B())) {
            return;
        }
        throw new IOException("failed to move " + source + " to " + target);
    }

    @Override // okio.v
    @qd.l
    public s0 h(@qd.l s0 path) throws IOException {
        Intrinsics.p(path, "path");
        File canonicalFile = path.B().getCanonicalFile();
        if (canonicalFile.exists()) {
            return s0.a.g(s0.f115928b, canonicalFile, false, 1, null);
        }
        throw new FileNotFoundException("no such file");
    }

    @Override // okio.v
    public void n(@qd.l s0 dir, boolean z10) throws IOException {
        Intrinsics.p(dir, "dir");
        if (dir.B().mkdir()) {
            return;
        }
        u uVarE = E(dir);
        if (uVarE == null || !uVarE.j()) {
            throw new IOException(h0.a("failed to create directory: ", dir));
        }
        if (z10) {
            throw new IOException(dir + " already exists.");
        }
    }

    @Override // okio.v
    public void p(@qd.l s0 source, @qd.l s0 target) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(target, "target");
        throw new IOException("unsupported");
    }

    @Override // okio.v
    public void r(@qd.l s0 path, boolean z10) throws IOException {
        Intrinsics.p(path, "path");
        if (Thread.interrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        File fileB = path.B();
        if (fileB.delete()) {
            return;
        }
        if (fileB.exists()) {
            throw new IOException(h0.a("failed to delete ", path));
        }
        if (z10) {
            throw new FileNotFoundException(h0.a("no such file: ", path));
        }
    }

    @qd.l
    public String toString() {
        return "JvmSystemFileSystem";
    }

    @Override // okio.v
    @qd.l
    public List<s0> y(@qd.l s0 dir) throws IOException {
        Intrinsics.p(dir, "dir");
        List<s0> listN = N(dir, true);
        Intrinsics.m(listN);
        return listN;
    }

    @Override // okio.v
    @qd.m
    public List<s0> z(@qd.l s0 dir) {
        Intrinsics.p(dir, "dir");
        return N(dir, false);
    }
}