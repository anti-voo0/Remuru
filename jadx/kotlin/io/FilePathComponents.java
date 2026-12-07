package kotlin.io;

import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: FilePathComponents.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÀ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u0011\u0010!\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b \u0010\u0015R\u0011\u0010$\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010&\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b%\u0010\u0017¨\u0006'"}, d2 = {"Lkotlin/io/FilePathComponents;", "", "Ljava/io/File;", "root", "", "segments", "<init>", "(Ljava/io/File;Ljava/util/List;)V", "", "beginIndex", "endIndex", "j", "(II)Ljava/io/File;", "a", "()Ljava/io/File;", "b", "()Ljava/util/List;", "c", "(Ljava/io/File;Ljava/util/List;)Lkotlin/io/FilePathComponents;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/io/File;", "e", "Ljava/util/List;", "g", "f", "rootName", "i", "()Z", "isRooted", "h", "size", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FilePathComponents {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final File f108085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final List<File> f108086b;

    /* JADX WARN: Multi-variable type inference failed */
    public FilePathComponents(@l File root, @l List<? extends File> segments) {
        Intrinsics.p(root, "root");
        Intrinsics.p(segments, "segments");
        this.f108085a = root;
        this.f108086b = segments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FilePathComponents d(FilePathComponents filePathComponents, File file, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            file = filePathComponents.f108085a;
        }
        if ((i10 & 2) != 0) {
            list = filePathComponents.f108086b;
        }
        return filePathComponents.c(file, list);
    }

    @l
    public final File a() {
        return this.f108085a;
    }

    @l
    public final List<File> b() {
        return this.f108086b;
    }

    @l
    public final FilePathComponents c(@l File root, @l List<? extends File> segments) {
        Intrinsics.p(root, "root");
        Intrinsics.p(segments, "segments");
        return new FilePathComponents(root, segments);
    }

    @l
    public final File e() {
        return this.f108085a;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilePathComponents)) {
            return false;
        }
        FilePathComponents filePathComponents = (FilePathComponents) obj;
        return Intrinsics.g(this.f108085a, filePathComponents.f108085a) && Intrinsics.g(this.f108086b, filePathComponents.f108086b);
    }

    @l
    public final String f() {
        String path = this.f108085a.getPath();
        Intrinsics.o(path, "getPath(...)");
        return path;
    }

    @l
    public final List<File> g() {
        return this.f108086b;
    }

    public final int h() {
        return this.f108086b.size();
    }

    public int hashCode() {
        return this.f108086b.hashCode() + (this.f108085a.hashCode() * 31);
    }

    public final boolean i() {
        String path = this.f108085a.getPath();
        Intrinsics.o(path, "getPath(...)");
        return path.length() > 0;
    }

    @l
    public final File j(int i10, int i11) {
        if (i10 < 0 || i10 > i11 || i11 > this.f108086b.size()) {
            throw new IllegalArgumentException();
        }
        List<File> listSubList = this.f108086b.subList(i10, i11);
        String separator = File.separator;
        Intrinsics.o(separator, "separator");
        return new File(CollectionsKt.r3(listSubList, separator, null, null, 0, null, null, 62, null));
    }

    @l
    public String toString() {
        return "FilePathComponents(root=" + this.f108085a + ", segments=" + this.f108086b + ')';
    }
}