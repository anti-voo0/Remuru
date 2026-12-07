package kotlin.io.path;

import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: PathRecursiveFunctions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\r\u001a~\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002Q\b\u0002\u0010\n\u001aK\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0001\u0012\u0017\u0012\u00150\u0006j\u0002`\u0007¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a»\u0001\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002Q\b\u0002\u0010\n\u001aK\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0001\u0012\u0017\u0012\u00150\u0006j\u0002`\u0007¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00022\u0006\u0010\f\u001a\u00020\u000b2C\b\u0002\u0010\u0013\u001a=\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u00110\u0002¢\u0006\u0002\b\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0011H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u0019\u001a\u00020\u0016*\u00020\tH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0000H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001d\u0010\u001f\u001a\f\u0012\b\u0012\u00060\u0006j\u0002`\u00070\u001e*\u00020\u0000H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a&\u0010%\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0#H\u0082\b¢\u0006\u0004\b%\u0010&\u001a&\u0010'\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00142\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0082\b¢\u0006\u0004\b'\u0010(\u001a3\u0010+\u001a\u00020\u001b*\b\u0012\u0004\u0012\u00020\u00000)2\u0006\u0010\u0004\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\u00002\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b+\u0010,\u001a)\u0010-\u001a\u00020\u001b*\b\u0012\u0004\u0012\u00020\u00000)2\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b-\u0010.\u001a5\u00103\u001a\u00020\u000b*\b\u0012\u0004\u0012\u00020\u00000)2\u0006\u0010/\u001a\u00020\u00002\u0012\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u00020100\"\u000201H\u0002¢\u0006\u0004\b3\u00104\u001a)\u00106\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\u00002\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b6\u00107\u001a\u001f\u00109\u001a\u00020\u001b2\u0006\u00108\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b9\u0010:\u001a\u0013\u0010;\u001a\u00020\u001b*\u00020\u0000H\u0000¢\u0006\u0004\b;\u0010\u001d\u001a\u001b\u0010<\u001a\u00020\u001b*\u00020\u00002\u0006\u0010*\u001a\u00020\u0000H\u0002¢\u0006\u0004\b<\u0010=¨\u0006>"}, d2 = {"Ljava/nio/file/Path;", "target", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "source", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Lkotlin/io/path/OnErrorResult;", "onError", "", "followLinks", "overwrite", "S", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;ZZ)Ljava/nio/file/Path;", "Lkotlin/io/path/CopyActionContext;", "Lkotlin/io/path/CopyActionResult;", "Lkotlin/ExtensionFunctionType;", "copyAction", "R", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function3;)Ljava/nio/file/Path;", "Ljava/nio/file/FileVisitResult;", "k0", "(Lkotlin/io/path/CopyActionResult;)Ljava/nio/file/FileVisitResult;", "l0", "(Lkotlin/io/path/OnErrorResult;)Ljava/nio/file/FileVisitResult;", "", "d0", "(Ljava/nio/file/Path;)V", "", "e0", "(Ljava/nio/file/Path;)Ljava/util/List;", "Lkotlin/io/path/c;", "collector", "Lkotlin/Function0;", "function", "Q", "(Lkotlin/io/path/c;Lkotlin/jvm/functions/Function0;)V", "m0", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Ljava/nio/file/SecureDirectoryStream;", "parent", "g0", "(Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/io/path/c;)V", "f0", "(Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;Lkotlin/io/path/c;)V", "entryName", "", "Ljava/nio/file/LinkOption;", "options", "j0", "(Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z", "entry", "i0", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/io/path/c;)V", "path", "h0", "(Ljava/nio/file/Path;Lkotlin/io/path/c;)V", "O", "P", "(Ljava/nio/file/Path;Ljava/nio/file/Path;)V", "kotlin-stdlib-jdk7"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/io/path/PathsKt")
@SourceDebugExtension({"SMAP\nPathRecursiveFunctions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathRecursiveFunctions.kt\nkotlin/io/path/PathsKt__PathRecursiveFunctionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,532:1\n378#1,2:536\n386#1:538\n386#1:539\n380#1,4:540\n378#1,2:544\n386#1:546\n380#1,4:547\n386#1:551\n378#1,6:552\n378#1,2:558\n386#1:560\n380#1,4:561\n1#2:533\n1869#3,2:534\n*S KotlinDebug\n*F\n+ 1 PathRecursiveFunctions.kt\nkotlin/io/path/PathsKt__PathRecursiveFunctionsKt\n*L\n394#1:536,2\n409#1:538\n412#1:539\n394#1:540,4\n420#1:544,2\n421#1:546\n420#1:547,4\n432#1:551\n440#1:552,6\n463#1:558,2\n464#1:560\n463#1:561,4\n314#1:534,2\n*E\n"})
class PathsKt__PathRecursiveFunctionsKt extends g {

    /* JADX INFO: compiled from: PathRecursiveFunctions.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f108204a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f108205b;

        static {
            int[] iArr = new int[CopyActionResult.values().length];
            try {
                iArr[CopyActionResult.CONTINUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CopyActionResult.TERMINATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CopyActionResult.SKIP_SUBTREE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f108204a = iArr;
            int[] iArr2 = new int[OnErrorResult.values().length];
            try {
                iArr2[OnErrorResult.TERMINATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OnErrorResult.SKIP_SUBTREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f108205b = iArr2;
        }
    }

    /* JADX INFO: compiled from: PathRecursiveFunctions.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements Function3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f108206a = new a();

        a() {
        }

        public final Void d(Path path, Path path2, Exception exception) throws Exception {
            Intrinsics.p(path, "<unused var>");
            Intrinsics.p(path2, "<unused var>");
            Intrinsics.p(exception, "exception");
            throw exception;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) throws Exception {
            d((Path) obj, (Path) obj2, (Exception) obj3);
            throw null;
        }
    }

    /* JADX INFO: compiled from: PathRecursiveFunctions.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements Function3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f108207a = new b();

        b() {
        }

        public final Void d(Path path, Path path2, Exception exception) throws Exception {
            Intrinsics.p(path, "<unused var>");
            Intrinsics.p(path2, "<unused var>");
            Intrinsics.p(exception, "exception");
            throw exception;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) throws Exception {
            d((Path) obj, (Path) obj2, (Exception) obj3);
            throw null;
        }
    }

    /* JADX INFO: compiled from: PathRecursiveFunctions.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function2<Path, BasicFileAttributes, FileVisitResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList<Path> f108208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function3<CopyActionContext, Path, Path, CopyActionResult> f108209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Path f108210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Path f108211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Path f108212e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function3<Path, Path, Exception, OnErrorResult> f108213f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(ArrayList<Path> arrayList, Function3<? super CopyActionContext, ? super Path, ? super Path, ? extends CopyActionResult> function3, Path path, Path path2, Path path3, Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> function32) {
            super(2, Intrinsics.Kotlin.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
            this.f108208a = arrayList;
            this.f108209b = function3;
            this.f108210c = path;
            this.f108211d = path2;
            this.f108212e = path3;
            this.f108213f = function32;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final FileVisitResult invoke(Path p02, BasicFileAttributes p12) {
            Intrinsics.p(p02, "p0");
            Intrinsics.p(p12, "p1");
            return PathsKt__PathRecursiveFunctionsKt.T(this.f108208a, this.f108209b, this.f108210c, this.f108211d, this.f108212e, this.f108213f, p02, p12);
        }
    }

    /* JADX INFO: compiled from: PathRecursiveFunctions.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function2<Path, Exception, FileVisitResult> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<Path, Path, Exception, OnErrorResult> f108214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Path f108215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Path f108216c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Path f108217d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> function3, Path path, Path path2, Path path3) {
            super(2, Intrinsics.Kotlin.class, "error", "copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;", 0);
            this.f108214a = function3;
            this.f108215b = path;
            this.f108216c = path2;
            this.f108217d = path3;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final FileVisitResult invoke(Path p02, Exception p12) {
            Intrinsics.p(p02, "p0");
            Intrinsics.p(p12, "p1");
            return PathsKt__PathRecursiveFunctionsKt.X(this.f108214a, this.f108215b, this.f108216c, this.f108217d, p02, p12);
        }
    }

    public static final void O(@qd.l Path path) throws IllegalFileNameException {
        Intrinsics.p(path, "<this>");
        String strD1 = m.d1(path);
        int iHashCode = strD1.hashCode();
        if (iHashCode != 46) {
            if (iHashCode != 1518) {
                if (iHashCode != 45679) {
                    if (iHashCode != 45724) {
                        if (iHashCode != 1472) {
                            if (iHashCode != 1473 || !strD1.equals("./")) {
                                return;
                            }
                        } else if (!strD1.equals("..")) {
                            return;
                        }
                    } else if (!strD1.equals("..\\")) {
                        return;
                    }
                } else if (!strD1.equals("../")) {
                    return;
                }
            } else if (!strD1.equals(".\\")) {
                return;
            }
        } else if (!strD1.equals(".")) {
            return;
        }
        throw new IllegalFileNameException(path);
    }

    private static final void P(Path path, Path path2) throws FileSystemLoopException {
        if (!Files.isSymbolicLink(path) && Files.isSameFile(path, path2)) {
            throw new FileSystemLoopException(path.toString());
        }
    }

    private static final void Q(kotlin.io.path.c cVar, Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Exception e10) {
            cVar.a(e10);
        }
    }

    @SinceKotlin(version = "1.8")
    @qd.l
    @ExperimentalPathApi
    public static final Path R(@qd.l final Path path, @qd.l final Path target, @qd.l final Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> onError, boolean z10, @qd.l final Function3<? super CopyActionContext, ? super Path, ? super Path, ? extends CopyActionResult> copyAction) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(target, "target");
        Intrinsics.p(onError, "onError");
        Intrinsics.p(copyAction, "copyAction");
        LinkOption[] linkOptionArrA = LinkFollowing.f108170a.a(z10);
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrA, linkOptionArrA.length);
        if (!Files.exists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
            throw new NoSuchFileException(path.toString(), target.toString(), "The source file doesn't exist.");
        }
        boolean zStartsWith = false;
        if (Files.exists(path, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && (z10 || !Files.isSymbolicLink(path))) {
            boolean z11 = Files.exists(target, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && !Files.isSymbolicLink(target);
            if (!z11 || !Files.isSameFile(path, target)) {
                if (Intrinsics.g(path.getFileSystem(), target.getFileSystem())) {
                    if (z11) {
                        zStartsWith = target.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]));
                    } else {
                        Path parent = target.getParent();
                        if (parent != null && Files.exists(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && parent.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]))) {
                            zStartsWith = true;
                        }
                    }
                }
                if (zStartsWith) {
                    throw new FileSystemException(path.toString(), target.toString(), "Recursively copying a directory into its subdirectory is prohibited.");
                }
            }
        }
        final Path pathNormalize = target.normalize();
        final ArrayList arrayList = new ArrayList();
        m.O1(path, 0, z10, new Function1() { // from class: kotlin.io.path.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PathsKt__PathRecursiveFunctionsKt.c0(arrayList, copyAction, path, target, pathNormalize, onError, (FileVisitorBuilder) obj);
            }
        }, 1, null);
        return target;
    }

    @SinceKotlin(version = "1.8")
    @qd.l
    @ExperimentalPathApi
    public static final Path S(@qd.l Path path, @qd.l Path target, @qd.l Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> onError, final boolean z10, boolean z11) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(target, "target");
        Intrinsics.p(onError, "onError");
        if (z11) {
            R(path, target, onError, z10, new Function3() { // from class: kotlin.io.path.i
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj, Object obj2, Object obj3) {
                    return PathsKt__PathRecursiveFunctionsKt.Y(z10, (CopyActionContext) obj, (Path) obj2, (Path) obj3);
                }
            });
            return target;
        }
        U(path, target, onError, z10, null, 8, null);
        return target;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult T(ArrayList<Path> arrayList, Function3<? super CopyActionContext, ? super Path, ? super Path, ? extends CopyActionResult> function3, Path path, Path path2, Path path3, Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> function32, Path path4, BasicFileAttributes basicFileAttributes) {
        try {
            if (!arrayList.isEmpty()) {
                O(path4);
                Object objU3 = CollectionsKt.u3(arrayList);
                Intrinsics.o(objU3, "last(...)");
                P(path4, (Path) objU3);
            }
            return k0(function3.r(kotlin.io.path.a.f108218a, path4, W(path, path2, path3, path4)));
        } catch (Exception e10) {
            return X(function32, path, path2, path3, path4, e10);
        }
    }

    public static /* synthetic */ Path U(Path path, Path path2, Function3 function3, final boolean z10, Function3 function32, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            function3 = b.f108207a;
        }
        if ((i10 & 8) != 0) {
            function32 = new Function3() { // from class: kotlin.io.path.h
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj2, Object obj3, Object obj4) {
                    return PathsKt__PathRecursiveFunctionsKt.Z(z10, (CopyActionContext) obj2, (Path) obj3, (Path) obj4);
                }
            };
        }
        R(path, path2, function3, z10, function32);
        return path2;
    }

    public static /* synthetic */ Path V(Path path, Path path2, Function3 function3, boolean z10, boolean z11, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            function3 = a.f108206a;
        }
        S(path, path2, function3, z10, z11);
        return path2;
    }

    private static final Path W(Path path, Path path2, Path path3, Path path4) throws IllegalFileNameException {
        Path pathResolve = path2.resolve(m.C1(path4, path).toString());
        if (pathResolve.normalize().startsWith(path3)) {
            return pathResolve;
        }
        throw new IllegalFileNameException(path4, pathResolve, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult X(Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> function3, Path path, Path path2, Path path3, Path path4, Exception exc) {
        return l0(function3.r(path4, W(path, path2, path3, path4), exc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CopyActionResult Y(boolean z10, CopyActionContext copyToRecursively, Path src, Path dst) throws IOException {
        Intrinsics.p(copyToRecursively, "$this$copyToRecursively");
        Intrinsics.p(src, "src");
        Intrinsics.p(dst, "dst");
        LinkOption[] linkOptionArrA = LinkFollowing.f108170a.a(z10);
        boolean zIsDirectory = Files.isDirectory(dst, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1));
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrA, linkOptionArrA.length);
        if (!Files.isDirectory(src, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length)) || !zIsDirectory) {
            if (zIsDirectory) {
                d0(dst);
            }
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.b(linkOptionArrA);
            spreadBuilder.a(StandardCopyOption.REPLACE_EXISTING);
            CopyOption[] copyOptionArr = (CopyOption[]) spreadBuilder.d(new CopyOption[spreadBuilder.c()]);
            Intrinsics.o(Files.copy(src, dst, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "copy(...)");
        }
        return CopyActionResult.CONTINUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CopyActionResult Z(boolean z10, CopyActionContext copyActionContext, Path src, Path dst) {
        Intrinsics.p(copyActionContext, "<this>");
        Intrinsics.p(src, "src");
        Intrinsics.p(dst, "dst");
        return copyActionContext.a(src, dst, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult a0(ArrayList arrayList, Function3 function3, Path path, Path path2, Path path3, Function3 function32, Path directory, BasicFileAttributes attributes) {
        Intrinsics.p(directory, "directory");
        Intrinsics.p(attributes, "attributes");
        FileVisitResult fileVisitResultT = T(arrayList, function3, path, path2, path3, function32, directory, attributes);
        if (fileVisitResultT == FileVisitResult.CONTINUE) {
            arrayList.add(directory);
        }
        return fileVisitResultT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult b0(ArrayList arrayList, Function3 function3, Path path, Path path2, Path path3, Path directory, IOException iOException) {
        Intrinsics.p(directory, "directory");
        CollectionsKt.Q0(arrayList);
        return iOException == null ? FileVisitResult.CONTINUE : X(function3, path, path2, path3, directory, iOException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(final ArrayList arrayList, final Function3 function3, final Path path, final Path path2, final Path path3, final Function3 function32, FileVisitorBuilder visitFileTree) {
        Intrinsics.p(visitFileTree, "$this$visitFileTree");
        visitFileTree.c(new Function2() { // from class: kotlin.io.path.k
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PathsKt__PathRecursiveFunctionsKt.a0(arrayList, function3, path, path2, path3, function32, (Path) obj, (BasicFileAttributes) obj2);
            }
        });
        visitFileTree.b(new c(arrayList, function3, path, path2, path3, function32));
        visitFileTree.d(new d(function32, path, path2, path3));
        visitFileTree.a(new Function2() { // from class: kotlin.io.path.l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PathsKt__PathRecursiveFunctionsKt.b0(arrayList, function32, path, path2, path3, (Path) obj, (IOException) obj2);
            }
        });
        return Unit.f107790a;
    }

    @SinceKotlin(version = "1.8")
    @ExperimentalPathApi
    public static final void d0(@qd.l Path path) throws IOException {
        Intrinsics.p(path, "<this>");
        List<Exception> listE0 = e0(path);
        if (listE0.isEmpty()) {
            return;
        }
        FileSystemException fileSystemException = new FileSystemException("Failed to delete one or more files. See suppressed exceptions for details.");
        Iterator<T> it = listE0.iterator();
        while (it.hasNext()) {
            ExceptionsKt.a(fileSystemException, (Exception) it.next());
        }
        throw fileSystemException;
    }

    private static final List<Exception> e0(Path path) throws IOException {
        DirectoryStream<Path> directoryStreamNewDirectoryStream;
        int i10 = 0;
        int i11 = 1;
        kotlin.io.path.c cVar = new kotlin.io.path.c(i10, i11, null);
        Path fileName = path.getFileName();
        if (fileName != null) {
            Path parent = path.getParent();
            if (parent == null) {
                parent = path.getFileSystem().getPath("", new String[0]);
            }
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(parent);
            } catch (Throwable unused) {
                directoryStreamNewDirectoryStream = null;
            }
            if (directoryStreamNewDirectoryStream != null) {
                try {
                    if (directoryStreamNewDirectoryStream instanceof SecureDirectoryStream) {
                        cVar.g(parent);
                        g0((SecureDirectoryStream) directoryStreamNewDirectoryStream, fileName, null, cVar);
                    } else {
                        i10 = 1;
                    }
                    Unit unit = Unit.f107790a;
                    directoryStreamNewDirectoryStream.close();
                    i11 = i10;
                } finally {
                }
            }
        }
        if (i11 != 0) {
            i0(path, null, cVar);
        }
        return cVar.d();
    }

    private static final void f0(SecureDirectoryStream<Path> secureDirectoryStream, Path path, kotlin.io.path.c cVar) {
        SecureDirectoryStream<Path> secureDirectoryStreamNewDirectoryStream;
        try {
            try {
                secureDirectoryStreamNewDirectoryStream = secureDirectoryStream.newDirectoryStream(path, LinkOption.NOFOLLOW_LINKS);
            } catch (NoSuchFileException unused) {
                secureDirectoryStreamNewDirectoryStream = null;
            }
            if (secureDirectoryStreamNewDirectoryStream == null) {
                return;
            }
            try {
                Iterator<Path> it = secureDirectoryStreamNewDirectoryStream.iterator();
                Intrinsics.o(it, "iterator(...)");
                while (it.hasNext()) {
                    Path fileName = it.next().getFileName();
                    Intrinsics.o(fileName, "getFileName(...)");
                    g0(secureDirectoryStreamNewDirectoryStream, fileName, cVar.e(), cVar);
                }
                Unit unit = Unit.f107790a;
                secureDirectoryStreamNewDirectoryStream.close();
            } finally {
            }
        } catch (Exception e10) {
            cVar.a(e10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[Catch: Exception -> 0x0013, NoSuchFileException -> 0x003d, TRY_LEAVE, TryCatch #0 {NoSuchFileException -> 0x003d, blocks: (B:11:0x002e, B:12:0x0034), top: B:19:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[Catch: Exception -> 0x0013, TRY_LEAVE, TryCatch #1 {Exception -> 0x0013, blocks: (B:4:0x0005, B:7:0x0015, B:9:0x0021, B:11:0x002e, B:12:0x0034), top: B:21:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void g0(SecureDirectoryStream<Path> secureDirectoryStream, Path path, Path path2, kotlin.io.path.c cVar) {
        cVar.b(path);
        if (path2 != null) {
            try {
                Path pathE = cVar.e();
                Intrinsics.m(pathE);
                O(pathE);
                P(pathE, path2);
                try {
                    if (j0(secureDirectoryStream, path, LinkOption.NOFOLLOW_LINKS)) {
                        secureDirectoryStream.deleteFile(path);
                        Unit unit = Unit.f107790a;
                    } else {
                        int iF = cVar.f();
                        f0(secureDirectoryStream, path, cVar);
                        if (iF == cVar.f()) {
                            secureDirectoryStream.deleteDirectory(path);
                            Unit unit2 = Unit.f107790a;
                        }
                    }
                } catch (NoSuchFileException unused) {
                }
            } catch (Exception e10) {
                cVar.a(e10);
            }
        } else if (j0(secureDirectoryStream, path, LinkOption.NOFOLLOW_LINKS)) {
        }
        cVar.c(path);
    }

    private static final void h0(Path path, kotlin.io.path.c cVar) {
        DirectoryStream<Path> directoryStreamNewDirectoryStream;
        try {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
            } catch (Exception e10) {
                cVar.a(e10);
                return;
            }
        } catch (NoSuchFileException unused) {
            directoryStreamNewDirectoryStream = null;
        }
        if (directoryStreamNewDirectoryStream == null) {
            return;
        }
        try {
            Iterator<Path> it = directoryStreamNewDirectoryStream.iterator();
            Intrinsics.o(it, "iterator(...)");
            while (it.hasNext()) {
                Path next = it.next();
                Intrinsics.m(next);
                i0(next, path, cVar);
            }
            Unit unit = Unit.f107790a;
            directoryStreamNewDirectoryStream.close();
        } finally {
        }
    }

    private static final void i0(Path path, Path path2, kotlin.io.path.c cVar) {
        if (path2 != null) {
            try {
                O(path);
                P(path, path2);
            } catch (Exception e10) {
                cVar.a(e10);
                return;
            }
        }
        if (!Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            Files.deleteIfExists(path);
            return;
        }
        int iF = cVar.f();
        h0(path, cVar);
        if (iF == cVar.f()) {
            Files.deleteIfExists(path);
        }
    }

    private static final boolean j0(SecureDirectoryStream<Path> secureDirectoryStream, Path path, LinkOption... linkOptionArr) {
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf(((BasicFileAttributeView) secureDirectoryStream.getFileAttributeView(path, BasicFileAttributeView.class, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))).readAttributes().isDirectory());
        } catch (NoSuchFileException unused) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @ExperimentalPathApi
    private static final FileVisitResult k0(CopyActionResult copyActionResult) {
        int i10 = WhenMappings.f108204a[copyActionResult.ordinal()];
        if (i10 == 1) {
            return FileVisitResult.CONTINUE;
        }
        if (i10 == 2) {
            return FileVisitResult.TERMINATE;
        }
        if (i10 == 3) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }

    @ExperimentalPathApi
    private static final FileVisitResult l0(OnErrorResult onErrorResult) {
        int i10 = WhenMappings.f108205b[onErrorResult.ordinal()];
        if (i10 == 1) {
            return FileVisitResult.TERMINATE;
        }
        if (i10 == 2) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final <R> R m0(Function0<? extends R> function0) {
        try {
            return function0.invoke();
        } catch (NoSuchFileException unused) {
            return null;
        }
    }
}