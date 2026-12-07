package kotlin.io;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import qd.l;

/* JADX INFO: compiled from: FilePathComponents.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0018\u0010\u000e\u001a\u00020\u0000*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0018\u0010\u0011\u001a\u00020\u0004*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0015\u001a\u00020\u0012*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"", "", "b", "(Ljava/lang/String;)I", "Ljava/io/File;", "Lkotlin/io/FilePathComponents;", "f", "(Ljava/io/File;)Lkotlin/io/FilePathComponents;", "beginIndex", "endIndex", "e", "(Ljava/io/File;II)Ljava/io/File;", "c", "(Ljava/io/File;)Ljava/lang/String;", "rootName", "a", "(Ljava/io/File;)Ljava/io/File;", "root", "", "d", "(Ljava/io/File;)Z", "isRooted", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/io/FilesKt")
@SourceDebugExtension({"SMAP\nFilePathComponents.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilePathComponents.kt\nkotlin/io/FilesKt__FilePathComponentsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,149:1\n1563#2:150\n1634#2,3:151\n*S KotlinDebug\n*F\n+ 1 FilePathComponents.kt\nkotlin/io/FilesKt__FilePathComponentsKt\n*L\n134#1:150\n134#1:151,3\n*E\n"})
class b {
    @l
    public static final File a(@l File file) {
        Intrinsics.p(file, "<this>");
        return new File(c(file));
    }

    private static final int b(String str) {
        int iI3;
        char c10 = File.separatorChar;
        int iI32 = StringsKt.I3(str, c10, 0, false, 4, null);
        if (iI32 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c10 || (iI3 = StringsKt.I3(str, c10, 2, false, 4, null)) < 0) {
                return 1;
            }
            int iI33 = StringsKt.I3(str, c10, iI3 + 1, false, 4, null);
            return iI33 >= 0 ? iI33 + 1 : str.length();
        }
        if (iI32 > 0 && str.charAt(iI32 - 1) == ':') {
            return iI32 + 1;
        }
        if (iI32 == -1 && StringsKt.s3(str, ':', false, 2, null)) {
            return str.length();
        }
        return 0;
    }

    @l
    public static final String c(@l File file) {
        Intrinsics.p(file, "<this>");
        String path = file.getPath();
        Intrinsics.o(path, "getPath(...)");
        String path2 = file.getPath();
        Intrinsics.o(path2, "getPath(...)");
        String strSubstring = path.substring(0, b(path2));
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean d(@l File file) {
        Intrinsics.p(file, "<this>");
        String path = file.getPath();
        Intrinsics.o(path, "getPath(...)");
        return b(path) > 0;
    }

    @l
    public static final File e(@l File file, int i10, int i11) {
        Intrinsics.p(file, "<this>");
        return f(file).j(i10, i11);
    }

    @l
    public static final FilePathComponents f(@l File file) {
        List list;
        Intrinsics.p(file, "<this>");
        String path = file.getPath();
        Intrinsics.m(path);
        int iB = b(path);
        String strSubstring = path.substring(0, iB);
        Intrinsics.o(strSubstring, "substring(...)");
        String strSubstring2 = path.substring(iB);
        Intrinsics.o(strSubstring2, "substring(...)");
        if (strSubstring2.length() == 0) {
            list = EmptyList.f107855a;
        } else {
            List listN5 = StringsKt.n5(strSubstring2, new char[]{File.separatorChar}, false, 0, 6, null);
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(listN5, 10));
            Iterator it = listN5.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new FilePathComponents(new File(strSubstring), list);
    }
}