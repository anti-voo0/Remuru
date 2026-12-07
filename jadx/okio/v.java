package okio;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import okio.s0;

/* JADX INFO: compiled from: FileSystem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0012\b&\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u0013\u0010\u0012J'\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010 \u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\f2\b\b\u0002\u0010\u001f\u001a\u00020\fH&¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u001dJ\u0017\u0010$\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b$\u0010%J:\u0010+\u001a\u00028\u0000\"\u0004\b\u0000\u0010&2\u0006\u0010\u001a\u001a\u00020\u00042\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00028\u00000'¢\u0006\u0002\b)H\u0087\bø\u0001\u0000¢\u0006\u0004\b+\u0010,J!\u0010.\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\fH&¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b0\u00101JD\u00104\u001a\u00028\u0000\"\u0004\b\u0000\u0010&2\u0006\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\f2\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00028\u00000'¢\u0006\u0002\b)H\u0087\bø\u0001\u0000¢\u0006\u0004\b4\u00105J!\u00106\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\fH&¢\u0006\u0004\b6\u0010/J\u0015\u00107\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b7\u00101J!\u00109\u001a\u0002082\u0006\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\fH&¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u0002082\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u0002082\u0006\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b=\u0010:J\u0015\u0010>\u001a\u0002082\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b>\u0010<J\u001f\u0010A\u001a\u0002082\u0006\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004H&¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u0002082\u0006\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004H\u0016¢\u0006\u0004\bC\u0010BJ!\u0010D\u001a\u0002082\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\fH&¢\u0006\u0004\bD\u0010:J\u0015\u0010E\u001a\u0002082\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\bE\u0010<J!\u0010G\u001a\u0002082\u0006\u0010F\u001a\u00020\u00042\b\b\u0002\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\bG\u0010:J\u0015\u0010H\u001a\u0002082\u0006\u0010F\u001a\u00020\u0004¢\u0006\u0004\bH\u0010<J\u001f\u0010I\u001a\u0002082\u0006\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004H&¢\u0006\u0004\bI\u0010B\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006J"}, d2 = {"Lokio/v;", "", "<init>", "()V", "Lokio/s0;", "path", "h", "(Lokio/s0;)Lokio/s0;", "Lokio/u;", "D", "(Lokio/s0;)Lokio/u;", "E", "", "w", "(Lokio/s0;)Z", "dir", "", "y", "(Lokio/s0;)Ljava/util/List;", "z", "followSymlinks", "Lkotlin/sequences/Sequence;", "B", "(Lokio/s0;Z)Lkotlin/sequences/Sequence;", "A", "(Lokio/s0;)Lkotlin/sequences/Sequence;", "file", "Lokio/t;", "F", "(Lokio/s0;)Lokio/t;", "mustCreate", "mustExist", "H", "(Lokio/s0;ZZ)Lokio/t;", "G", "Lokio/c1;", "M", "(Lokio/s0;)Lokio/c1;", "T", "Lkotlin/Function1;", "Lokio/n;", "Lkotlin/ExtensionFunctionType;", "readerAction", "a", "(Lokio/s0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lokio/a1;", "K", "(Lokio/s0;Z)Lokio/a1;", "J", "(Lokio/s0;)Lokio/a1;", "Lokio/m;", "writerAction", "b", "(Lokio/s0;ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "e", "d", "", "n", "(Lokio/s0;Z)V", "m", "(Lokio/s0;)V", "k", "j", "source", "target", "g", "(Lokio/s0;Lokio/s0;)V", "i", "r", "q", "fileOrDirectory", "u", "t", "p", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,165:1\n52#2,22:166\n52#2,22:188\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n*L\n67#1:166,22\n81#1:188,22\n*E\n"})
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f115969a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final v f115970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final s0 f115971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final v f115972d;

    /* JADX INFO: compiled from: FileSystem.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lokio/v$a;", "", "<init>", "()V", "Ljava/nio/file/FileSystem;", "Lokio/v;", "a", "(Ljava/nio/file/FileSystem;)Lokio/v;", "RESOURCES", "Lokio/v;", "SYSTEM", "Lokio/s0;", "SYSTEM_TEMPORARY_DIRECTORY", "Lokio/s0;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        @qd.l
        @JvmName(name = "get")
        public final v a(@qd.l FileSystem fileSystem) {
            Intrinsics.p(fileSystem, "<this>");
            return new k0(fileSystem);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        v i0Var;
        try {
            Class.forName("java.nio.file.Files");
            i0Var = new l0();
        } catch (ClassNotFoundException unused) {
            i0Var = new i0();
        }
        f115970b = i0Var;
        s0.a aVar = s0.f115928b;
        String property = System.getProperty("java.io.tmpdir");
        Intrinsics.o(property, "getProperty(...)");
        f115971c = s0.a.h(aVar, property, false, 1, null);
        ClassLoader classLoader = okio.internal.k.class.getClassLoader();
        Intrinsics.o(classLoader, "getClassLoader(...)");
        f115972d = new okio.internal.k(classLoader, false, null, 4, null);
    }

    public static /* synthetic */ Sequence C(v vVar, s0 s0Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listRecursively");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return vVar.B(s0Var, z10);
    }

    public static /* synthetic */ t I(v vVar, s0 s0Var, boolean z10, boolean z11, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openReadWrite");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return vVar.H(s0Var, z10, z11);
    }

    public static /* synthetic */ a1 L(v vVar, s0 s0Var, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return vVar.K(s0Var, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public static Object c(v vVar, s0 file, boolean z10, Function1 writerAction, int i10, Object obj) throws IOException {
        ?? r32;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        Intrinsics.p(file, "file");
        Intrinsics.p(writerAction, "writerAction");
        m mVarB = o0.b(vVar.K(file, z10));
        Object obj2 = null;
        try {
            Object objInvoke = writerAction.invoke(mVarB);
            try {
                ((v0) mVarB).close();
            } catch (Throwable th) {
                obj2 = th;
            }
            r32 = obj2;
            obj2 = objInvoke;
        } catch (Throwable th2) {
            try {
                ((v0) mVarB).close();
                r32 = th2;
            } catch (Throwable th3) {
                ExceptionsKt.a(th2, th3);
                r32 = th2;
            }
        }
        if (r32 == 0) {
            return obj2;
        }
        throw r32;
    }

    public static /* synthetic */ a1 f(v vVar, s0 s0Var, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendingSink");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return vVar.e(s0Var, z10);
    }

    public static /* synthetic */ void l(v vVar, s0 s0Var, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectories");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        vVar.k(s0Var, z10);
    }

    public static /* synthetic */ void o(v vVar, s0 s0Var, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        vVar.n(s0Var, z10);
    }

    public static /* synthetic */ void s(v vVar, s0 s0Var, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        vVar.r(s0Var, z10);
    }

    public static /* synthetic */ void v(v vVar, s0 s0Var, boolean z10, int i10, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteRecursively");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        vVar.u(s0Var, z10);
    }

    @JvmStatic
    @qd.l
    @JvmName(name = "get")
    public static final v x(@qd.l FileSystem fileSystem) {
        return f115969a.a(fileSystem);
    }

    @qd.l
    public final Sequence<s0> A(@qd.l s0 dir) {
        Intrinsics.p(dir, "dir");
        return B(dir, false);
    }

    @qd.l
    public Sequence<s0> B(@qd.l s0 dir, boolean z10) {
        Intrinsics.p(dir, "dir");
        return okio.internal.d.f(this, dir, z10);
    }

    @qd.l
    public final u D(@qd.l s0 path) throws IOException {
        Intrinsics.p(path, "path");
        return okio.internal.d.g(this, path);
    }

    @qd.m
    public abstract u E(@qd.l s0 s0Var) throws IOException;

    @qd.l
    public abstract t F(@qd.l s0 s0Var) throws IOException;

    @qd.l
    public final t G(@qd.l s0 file) throws IOException {
        Intrinsics.p(file, "file");
        return H(file, false, false);
    }

    @qd.l
    public abstract t H(@qd.l s0 s0Var, boolean z10, boolean z11) throws IOException;

    @qd.l
    public final a1 J(@qd.l s0 file) throws IOException {
        Intrinsics.p(file, "file");
        return K(file, false);
    }

    @qd.l
    public abstract a1 K(@qd.l s0 s0Var, boolean z10) throws IOException;

    @qd.l
    public abstract c1 M(@qd.l s0 s0Var) throws IOException;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @JvmName(name = "-read")
    public final <T> T a(@qd.l s0 file, @qd.l Function1<? super n, ? extends T> readerAction) throws IOException {
        ?? r42;
        Intrinsics.p(file, "file");
        Intrinsics.p(readerAction, "readerAction");
        n nVarC = o0.c(M(file));
        T t10 = null;
        try {
            Object objInvoke = readerAction.invoke(nVarC);
            try {
                ((w0) nVarC).close();
            } catch (Throwable th) {
                t10 = th;
            }
            T t11 = t10;
            t10 = (T) objInvoke;
            r42 = t11;
        } catch (Throwable th2) {
            try {
                ((w0) nVarC).close();
                r42 = th2;
            } catch (Throwable th3) {
                ExceptionsKt.a(th2, th3);
                r42 = th2;
            }
        }
        if (r42 == 0) {
            return t10;
        }
        throw r42;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @JvmName(name = "-write")
    public final <T> T b(@qd.l s0 file, boolean z10, @qd.l Function1<? super m, ? extends T> writerAction) throws IOException {
        ?? r52;
        Intrinsics.p(file, "file");
        Intrinsics.p(writerAction, "writerAction");
        m mVarB = o0.b(K(file, z10));
        T t10 = null;
        try {
            Object objInvoke = writerAction.invoke(mVarB);
            try {
                ((v0) mVarB).close();
            } catch (Throwable th) {
                t10 = th;
            }
            r52 = t10;
            t10 = (T) objInvoke;
        } catch (Throwable th2) {
            try {
                ((v0) mVarB).close();
                r52 = th2;
            } catch (Throwable th3) {
                ExceptionsKt.a(th2, th3);
                r52 = th2;
            }
        }
        if (r52 == 0) {
            return t10;
        }
        throw r52;
    }

    @qd.l
    public final a1 d(@qd.l s0 file) throws IOException {
        Intrinsics.p(file, "file");
        return e(file, false);
    }

    @qd.l
    public abstract a1 e(@qd.l s0 s0Var, boolean z10) throws IOException;

    public abstract void g(@qd.l s0 s0Var, @qd.l s0 s0Var2) throws IOException;

    @qd.l
    public abstract s0 h(@qd.l s0 s0Var) throws IOException;

    public void i(@qd.l s0 source, @qd.l s0 target) throws Throwable {
        Intrinsics.p(source, "source");
        Intrinsics.p(target, "target");
        okio.internal.d.b(this, source, target);
    }

    public final void j(@qd.l s0 dir) throws IOException {
        Intrinsics.p(dir, "dir");
        okio.internal.d.c(this, dir, false);
    }

    public final void k(@qd.l s0 dir, boolean z10) throws IOException {
        Intrinsics.p(dir, "dir");
        okio.internal.d.c(this, dir, z10);
    }

    public final void m(@qd.l s0 dir) throws IOException {
        Intrinsics.p(dir, "dir");
        n(dir, false);
    }

    public abstract void n(@qd.l s0 s0Var, boolean z10) throws IOException;

    public abstract void p(@qd.l s0 s0Var, @qd.l s0 s0Var2) throws IOException;

    public final void q(@qd.l s0 path) throws IOException {
        Intrinsics.p(path, "path");
        r(path, false);
    }

    public abstract void r(@qd.l s0 s0Var, boolean z10) throws IOException;

    public final void t(@qd.l s0 fileOrDirectory) throws IOException {
        Intrinsics.p(fileOrDirectory, "fileOrDirectory");
        u(fileOrDirectory, false);
    }

    public void u(@qd.l s0 fileOrDirectory, boolean z10) throws IOException {
        Intrinsics.p(fileOrDirectory, "fileOrDirectory");
        okio.internal.d.d(this, fileOrDirectory, z10);
    }

    public final boolean w(@qd.l s0 path) throws IOException {
        Intrinsics.p(path, "path");
        return okio.internal.d.e(this, path);
    }

    @qd.l
    public abstract List<s0> y(@qd.l s0 s0Var) throws IOException;

    @qd.m
    public abstract List<s0> z(@qd.l s0 s0Var);
}