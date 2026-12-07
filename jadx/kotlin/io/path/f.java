package kotlin.io.path;

import java.nio.file.Path;
import java.nio.file.Paths;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PathUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\n \t*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n \t*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000f"}, d2 = {"Lkotlin/io/path/f;", "", "<init>", "()V", "Ljava/nio/file/Path;", "path", "base", "a", "(Ljava/nio/file/Path;Ljava/nio/file/Path;)Ljava/nio/file/Path;", "kotlin.jvm.PlatformType", "b", "Ljava/nio/file/Path;", "emptyPath", "c", "parentPath", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final f f108234a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Path f108235b = Paths.get("", new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Path f108236c = Paths.get("..", new String[0]);

    private f() {
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Path a(@qd.l Path path, @qd.l Path base) {
        Path path2;
        Intrinsics.p(path, "path");
        Intrinsics.p(base, "base");
        Path pathNormalize = base.normalize();
        Path pathNormalize2 = path.normalize();
        Path pathRelativize = pathNormalize.relativize(pathNormalize2);
        int iMin = Math.min(pathNormalize.getNameCount(), pathNormalize2.getNameCount());
        for (int i10 = 0; i10 < iMin; i10++) {
            Path name = pathNormalize.getName(i10);
            Path path3 = f108236c;
            if (!Intrinsics.g(name, path3)) {
                break;
            }
            if (!Intrinsics.g(pathNormalize2.getName(i10), path3)) {
                throw new IllegalArgumentException("Unable to compute relative path");
            }
        }
        if (!pathNormalize2.equals(pathNormalize)) {
            path2 = pathNormalize2;
            if (!pathNormalize.equals(f108235b)) {
                String string = pathRelativize.toString();
                String separator = pathRelativize.getFileSystem().getSeparator();
                Intrinsics.o(separator, "getSeparator(...)");
                path2 = StringsKt.b2(string, separator, false, 2, null) ? pathRelativize.getFileSystem().getPath(StringsKt.f7(string, pathRelativize.getFileSystem().getSeparator().length()), new String[0]) : pathRelativize;
            }
        }
        Intrinsics.m(path2);
        return path2;
    }
}