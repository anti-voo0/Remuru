package kotlin.io.path;

import java.nio.file.Path;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PathTreeWalk.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010(\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R*\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0013\u001a\u0004\b\b\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lkotlin/io/path/e;", "", "Ljava/nio/file/Path;", "path", "key", "parent", "<init>", "(Ljava/nio/file/Path;Ljava/lang/Object;Lkotlin/io/path/e;)V", "a", "Ljava/nio/file/Path;", "d", "()Ljava/nio/file/Path;", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "c", "Lkotlin/io/path/e;", "()Lkotlin/io/path/e;", "", "Ljava/util/Iterator;", "()Ljava/util/Iterator;", "e", "(Ljava/util/Iterator;)V", "contentIterator", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Path f108230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Object f108231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final e f108232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Iterator<e> f108233d;

    public e(@qd.l Path path, @qd.m Object obj, @qd.m e eVar) {
        Intrinsics.p(path, "path");
        this.f108230a = path;
        this.f108231b = obj;
        this.f108232c = eVar;
    }

    @qd.m
    public final Iterator<e> a() {
        return this.f108233d;
    }

    @qd.m
    public final Object b() {
        return this.f108231b;
    }

    @qd.m
    public final e c() {
        return this.f108232c;
    }

    @qd.l
    public final Path d() {
        return this.f108230a;
    }

    public final void e(@qd.m Iterator<e> it) {
        this.f108233d = it;
    }
}