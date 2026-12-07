package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.s0;

/* JADX INFO: compiled from: ZipFileSystem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0000\u0018\u0000 92\u00020\u0001:\u0001:B7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u000eJ\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020'2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020'2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b*\u0010)J\u001f\u0010,\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0010H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020+2\u0006\u0010.\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020+2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0010H\u0016¢\u0006\u0004\b2\u0010-J\u001f\u00103\u001a\u00020+2\u0006\u0010.\u001a\u00020\u00022\u0006\u0010/\u001a\u00020\u0002H\u0016¢\u0006\u0004\b3\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00104R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00107R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00108¨\u0006;"}, d2 = {"Lokio/i1;", "Lokio/v;", "Lokio/s0;", "zipPath", "fileSystem", "", "Lokio/internal/l;", "entries", "", "comment", "<init>", "(Lokio/s0;Lokio/v;Ljava/util/Map;Ljava/lang/String;)V", "path", "O", "(Lokio/s0;)Lokio/s0;", "dir", "", "throwOnFailure", "", "P", "(Lokio/s0;Z)Ljava/util/List;", "h", "Lokio/u;", "E", "(Lokio/s0;)Lokio/u;", "file", "Lokio/t;", "F", "(Lokio/s0;)Lokio/t;", "mustCreate", "mustExist", "H", "(Lokio/s0;ZZ)Lokio/t;", "y", "(Lokio/s0;)Ljava/util/List;", "z", "Lokio/c1;", "M", "(Lokio/s0;)Lokio/c1;", "Lokio/a1;", "K", "(Lokio/s0;Z)Lokio/a1;", "e", "", "n", "(Lokio/s0;Z)V", "source", "target", "g", "(Lokio/s0;Lokio/s0;)V", "r", "p", "Lokio/s0;", "f", "Lokio/v;", "Ljava/util/Map;", "Ljava/lang/String;", "i", "a", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nZipFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipFileSystem.kt\nokio/ZipFileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,142:1\n52#2,4:143\n52#2,22:147\n60#2,10:169\n56#2,3:179\n71#2,3:182\n52#2,22:185\n*S KotlinDebug\n*F\n+ 1 ZipFileSystem.kt\nokio/ZipFileSystem\n*L\n55#1:143,4\n56#1:147,22\n55#1:169,10\n55#1:179,3\n55#1:182,3\n99#1:185,22\n*E\n"})
public final class i1 extends v {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final a f115774i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final s0 f115775j = s0.a.h(s0.f115928b, "/", false, 1, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final s0 f115776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final v f115777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Map<s0, okio.internal.l> f115778g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final String f115779h;

    /* JADX INFO: compiled from: ZipFileSystem.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lokio/i1$a;", "", "<init>", "()V", "Lokio/s0;", "ROOT", "Lokio/s0;", "a", "()Lokio/s0;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        @qd.l
        public final s0 a() {
            return i1.f115775j;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public i1(@qd.l s0 zipPath, @qd.l v fileSystem, @qd.l Map<s0, okio.internal.l> entries, @qd.m String str) {
        Intrinsics.p(zipPath, "zipPath");
        Intrinsics.p(fileSystem, "fileSystem");
        Intrinsics.p(entries, "entries");
        this.f115776e = zipPath;
        this.f115777f = fileSystem;
        this.f115778g = entries;
        this.f115779h = str;
    }

    private final s0 O(s0 s0Var) {
        return f115775j.x(s0Var, true);
    }

    private final List<s0> P(s0 s0Var, boolean z10) throws IOException {
        okio.internal.l lVar = this.f115778g.get(O(s0Var));
        if (lVar != null) {
            return CollectionsKt.a6(lVar.c());
        }
        if (z10) {
            throw new IOException(h0.a("not a directory: ", s0Var));
        }
        return null;
    }

    @Override // okio.v
    @qd.m
    public u E(@qd.l s0 path) throws Throwable {
        Throwable th;
        Throwable th2;
        Intrinsics.p(path, "path");
        s0 s0Var = f115775j;
        s0Var.getClass();
        okio.internal.l lVarK = this.f115778g.get(okio.internal.e.x(s0Var, path, true));
        if (lVarK == null) {
            return null;
        }
        if (lVarK.s() != -1) {
            t tVarF = this.f115777f.F(this.f115776e);
            try {
                n nVarC = o0.c(tVarF.L(lVarK.s()));
                try {
                    lVarK = okio.internal.m.k(nVarC, lVarK);
                    try {
                        ((w0) nVarC).close();
                        th2 = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        ((w0) nVarC).close();
                    } catch (Throwable th5) {
                        ExceptionsKt.a(th4, th5);
                    }
                    th2 = th4;
                    lVarK = null;
                }
                if (th2 != null) {
                    throw th2;
                }
                try {
                    tVarF.close();
                    th = null;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                if (tVarF != null) {
                    try {
                        tVarF.close();
                    } catch (Throwable th8) {
                        ExceptionsKt.a(th7, th8);
                    }
                }
                th = th7;
                lVarK = null;
            }
            if (th != null) {
                throw th;
            }
        }
        return new u(!lVarK.u(), lVarK.u(), null, lVarK.u() ? null : Long.valueOf(lVarK.t()), lVarK.h(), lVarK.o(), lVarK.n(), null, 128, null);
    }

    @Override // okio.v
    @qd.l
    public t F(@qd.l s0 file) {
        Intrinsics.p(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // okio.v
    @qd.l
    public t H(@qd.l s0 file, boolean z10, boolean z11) throws IOException {
        Intrinsics.p(file, "file");
        throw new IOException("zip entries are not writable");
    }

    @Override // okio.v
    @qd.l
    public a1 K(@qd.l s0 file, boolean z10) throws IOException {
        Intrinsics.p(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // okio.v
    @qd.l
    public c1 M(@qd.l s0 file) throws IOException {
        Intrinsics.p(file, "file");
        s0 s0Var = f115775j;
        s0Var.getClass();
        okio.internal.l lVar = this.f115778g.get(okio.internal.e.x(s0Var, file, true));
        if (lVar == null) {
            throw new FileNotFoundException(h0.a("no such file: ", file));
        }
        t tVarF = this.f115777f.F(this.f115776e);
        n th = null;
        try {
            n nVarC = o0.c(tVarF.L(lVar.s()));
            try {
                tVarF.close();
            } catch (Throwable th2) {
                th = th2;
            }
            th = th;
            th = nVarC;
        } catch (Throwable th3) {
            th = th3;
            if (tVarF != null) {
                try {
                    tVarF.close();
                } catch (Throwable th4) {
                    ExceptionsKt.a(th, th4);
                }
            }
        }
        if (th != 0) {
            throw th;
        }
        okio.internal.m.n(th);
        return lVar.f() == 0 ? new okio.internal.j(th, lVar.t(), true) : new okio.internal.j(new e0(new okio.internal.j(th, lVar.e(), true), new Inflater(true)), lVar.t(), false);
    }

    @Override // okio.v
    @qd.l
    public a1 e(@qd.l s0 file, boolean z10) throws IOException {
        Intrinsics.p(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.v
    public void g(@qd.l s0 source, @qd.l s0 target) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.v
    @qd.l
    public s0 h(@qd.l s0 path) throws FileNotFoundException {
        Intrinsics.p(path, "path");
        s0 s0VarX = f115775j.x(path, true);
        if (this.f115778g.containsKey(s0VarX)) {
            return s0VarX;
        }
        throw new FileNotFoundException(String.valueOf(path));
    }

    @Override // okio.v
    public void n(@qd.l s0 dir, boolean z10) throws IOException {
        Intrinsics.p(dir, "dir");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.v
    public void p(@qd.l s0 source, @qd.l s0 target) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(target, "target");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.v
    public void r(@qd.l s0 path, boolean z10) throws IOException {
        Intrinsics.p(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // okio.v
    @qd.l
    public List<s0> y(@qd.l s0 dir) throws IOException {
        Intrinsics.p(dir, "dir");
        List<s0> listP = P(dir, true);
        Intrinsics.m(listP);
        return listP;
    }

    @Override // okio.v
    @qd.m
    public List<s0> z(@qd.l s0 dir) {
        Intrinsics.p(dir, "dir");
        return P(dir, false);
    }
}