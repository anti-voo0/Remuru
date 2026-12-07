package kotlin.io.path;

import java.nio.file.FileSystemException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PathRecursiveFunctions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000f\u001a\u00020\b2\n\u0010\u000e\u001a\u00060\fj\u0002`\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R$\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0013\u0010\u0014R!\u0010\u001a\u001a\f\u0012\b\u0012\u00060\fj\u0002`\r0\u00168\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\n¨\u0006 "}, d2 = {"Lkotlin/io/path/c;", "", "", "limit", "<init>", "(I)V", "Ljava/nio/file/Path;", "name", "", "b", "(Ljava/nio/file/Path;)V", "c", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "a", "(Ljava/lang/Exception;)V", "I", "value", "f", "()I", "totalExceptions", "", "Ljava/util/List;", "d", "()Ljava/util/List;", "collectedExceptions", "Ljava/nio/file/Path;", "e", "()Ljava/nio/file/Path;", "g", "path", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f108222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f108223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<Exception> f108224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Path f108225d;

    public c() {
        this(0, 1, null);
    }

    public final void a(@qd.l Exception exception) {
        Intrinsics.p(exception, "exception");
        this.f108223b++;
        if (this.f108224c.size() < this.f108222a) {
            if (this.f108225d != null) {
                Throwable thInitCause = new FileSystemException(String.valueOf(this.f108225d)).initCause(exception);
                Intrinsics.n(thInitCause, "null cannot be cast to non-null type java.nio.file.FileSystemException");
                exception = (FileSystemException) thInitCause;
            }
            this.f108224c.add(exception);
        }
    }

    public final void b(@qd.l Path name) {
        Intrinsics.p(name, "name");
        Path path = this.f108225d;
        this.f108225d = path != null ? path.resolve(name) : null;
    }

    public final void c(@qd.l Path name) {
        Intrinsics.p(name, "name");
        Path path = this.f108225d;
        if (!name.equals(path != null ? path.getFileName() : null)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        Path path2 = this.f108225d;
        this.f108225d = path2 != null ? path2.getParent() : null;
    }

    @qd.l
    public final List<Exception> d() {
        return this.f108224c;
    }

    @qd.m
    public final Path e() {
        return this.f108225d;
    }

    public final int f() {
        return this.f108223b;
    }

    public final void g(@qd.m Path path) {
        this.f108225d = path;
    }

    public c(int i10) {
        this.f108222a = i10;
        this.f108224c = new ArrayList();
    }

    public /* synthetic */ c(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 64 : i10);
    }
}