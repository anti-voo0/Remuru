package kotlin.io.path;

import java.nio.file.FileSystemLoopException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: PathTreeWalk.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJD\u0010\u0012\u001a\u00020\u0010*\b\u0012\u0004\u0012\u00020\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0082H¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001fR\u0014\u0010(\u001a\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u001f¨\u0006)"}, d2 = {"Lkotlin/io/path/PathTreeWalk;", "Lkotlin/sequences/Sequence;", "Ljava/nio/file/Path;", "start", "", "Lkotlin/io/path/PathWalkOption;", "options", "<init>", "(Ljava/nio/file/Path;[Lkotlin/io/path/PathWalkOption;)V", "Lkotlin/sequences/SequenceScope;", "Lkotlin/io/path/e;", "node", "Lkotlin/io/path/b;", "entriesReader", "Lkotlin/Function1;", "", "", "entriesAction", "m", "(Lkotlin/sequences/SequenceScope;Lkotlin/io/path/e;Lkotlin/io/path/b;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "h", "()Ljava/util/Iterator;", "g", "iterator", "a", "Ljava/nio/file/Path;", "b", "[Lkotlin/io/path/PathWalkOption;", "", "i", "()Z", "followLinks", "Ljava/nio/file/LinkOption;", "k", "()[Ljava/nio/file/LinkOption;", "linkOptions", "j", "includeDirectories", "l", "isBFS", "kotlin-stdlib-jdk7"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PathTreeWalk implements Sequence<Path> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Path f108175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final PathWalkOption[] f108176b;

    /* JADX INFO: compiled from: PathTreeWalk.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Ljava/nio/file/Path;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "kotlin.io.path.PathTreeWalk$bfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {w.f117766z3, w.E3}, m = "invokeSuspend", n = {"$this$iterator", "queue", "entriesReader", "pathNode", "this_$iv", "$this$yieldIfNeeded$iv", "node$iv", "entriesReader$iv", "path$iv", "$i$f$yieldIfNeeded", "$this$iterator", "queue", "entriesReader", "pathNode", "this_$iv", "$this$yieldIfNeeded$iv", "node$iv", "entriesReader$iv", "path$iv", "$i$f$yieldIfNeeded"}, nl = {w.B3, 199}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0"}, v = 2)
    @SourceDebugExtension({"SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,180:1\n44#2,19:181\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$bfsIterator$1\n*L\n101#1:181,19\n*E\n"})
    static final class a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f108177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f108178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f108179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f108180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f108181f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f108182g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f108183h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f108184i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f108185j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f108186k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f108187l;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = PathTreeWalk.this.new a(continuation);
            aVar.f108187l = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x0094, code lost:
        
            r2 = r9;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0113  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x011a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.io.path.b bVar;
            ArrayDeque arrayDeque;
            Path pathD;
            kotlin.io.path.b bVar2;
            PathTreeWalk pathTreeWalk;
            e eVar;
            LinkOption[] linkOptionArr;
            ArrayDeque arrayDeque2;
            kotlin.io.path.b bVar3;
            Path path;
            SequenceScope sequenceScope = (SequenceScope) this.f108187l;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f108186k;
            if (i10 == 0) {
                ResultKt.n(obj);
                ArrayDeque arrayDeque3 = new ArrayDeque();
                bVar = new kotlin.io.path.b(PathTreeWalk.this.i());
                arrayDeque3.addLast(new e(PathTreeWalk.this.f108175a, PathTreeWalkKt.d(PathTreeWalk.this.f108175a, PathTreeWalk.this.k()), null));
                arrayDeque = arrayDeque3;
            } else if (i10 == 1) {
                path = (Path) this.f108184i;
                bVar3 = (kotlin.io.path.b) this.f108183h;
                eVar = (e) this.f108182g;
                pathTreeWalk = (PathTreeWalk) this.f108180e;
                bVar2 = (kotlin.io.path.b) this.f108178c;
                arrayDeque2 = (ArrayDeque) this.f108177b;
                ResultKt.n(obj);
                pathD = path;
                bVar = bVar3;
                arrayDeque = arrayDeque2;
                LinkOption[] linkOptionArrK = pathTreeWalk.k();
                linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrK, linkOptionArrK.length);
                if (Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
                    arrayDeque.addAll(bVar.c(eVar));
                    bVar = bVar2;
                } else {
                    bVar = bVar2;
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (kotlin.io.path.b) this.f108178c;
                arrayDeque = (ArrayDeque) this.f108177b;
                ResultKt.n(obj);
            }
            while (!arrayDeque.isEmpty()) {
                eVar = (e) arrayDeque.removeFirst();
                pathTreeWalk = PathTreeWalk.this;
                pathD = eVar.d();
                if (eVar.c() != null) {
                    PathsKt__PathRecursiveFunctionsKt.O(pathD);
                }
                LinkOption[] linkOptionArrK2 = pathTreeWalk.k();
                LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(linkOptionArrK2, linkOptionArrK2.length);
                if (Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length))) {
                    if (PathTreeWalkKt.c(eVar)) {
                        throw new FileSystemLoopException(pathD.toString());
                    }
                    if (pathTreeWalk.j()) {
                        this.f108187l = sequenceScope;
                        this.f108177b = arrayDeque;
                        this.f108178c = bVar;
                        this.f108179d = null;
                        this.f108180e = pathTreeWalk;
                        this.f108181f = null;
                        this.f108182g = eVar;
                        this.f108183h = bVar;
                        this.f108184i = pathD;
                        this.f108185j = 0;
                        this.f108186k = 1;
                        if (sequenceScope.a(pathD, this) != coroutineSingletons) {
                            bVar2 = bVar;
                            arrayDeque2 = arrayDeque;
                            path = pathD;
                            bVar3 = bVar2;
                            pathD = path;
                            bVar = bVar3;
                            arrayDeque = arrayDeque2;
                            LinkOption[] linkOptionArrK3 = pathTreeWalk.k();
                            linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrK3, linkOptionArrK3.length);
                            if (Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
                            }
                            while (!arrayDeque.isEmpty()) {
                            }
                        }
                    } else {
                        bVar2 = bVar;
                        LinkOption[] linkOptionArrK32 = pathTreeWalk.k();
                        linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrK32, linkOptionArrK32.length);
                        if (Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
                        }
                        while (!arrayDeque.isEmpty()) {
                        }
                    }
                } else if (Files.exists(pathD, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                    this.f108187l = sequenceScope;
                    this.f108177b = arrayDeque;
                    this.f108178c = bVar;
                    this.f108179d = null;
                    this.f108180e = null;
                    this.f108181f = null;
                    this.f108182g = null;
                    this.f108183h = null;
                    this.f108184i = null;
                    this.f108185j = 0;
                    this.f108186k = 2;
                    if (sequenceScope.a(pathD, this) == coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SequenceScope<? super Path> sequenceScope, Continuation<? super Unit> continuation) {
            return ((a) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PathTreeWalk.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Ljava/nio/file/Path;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {w.f117766z3, w.E3, 210, 216}, m = "invokeSuspend", n = {"$this$iterator", "stack", "entriesReader", "startNode", "this_$iv", "$this$yieldIfNeeded$iv", "node$iv", "entriesReader$iv", "path$iv", "$i$f$yieldIfNeeded", "$this$iterator", "stack", "entriesReader", "startNode", "this_$iv", "$this$yieldIfNeeded$iv", "node$iv", "entriesReader$iv", "path$iv", "$i$f$yieldIfNeeded", "$this$iterator", "stack", "entriesReader", "startNode", "topNode", "topIterator", "pathNode", "this_$iv", "$this$yieldIfNeeded$iv", "node$iv", "entriesReader$iv", "path$iv", "$i$f$yieldIfNeeded", "$this$iterator", "stack", "entriesReader", "startNode", "topNode", "topIterator", "pathNode", "this_$iv", "$this$yieldIfNeeded$iv", "node$iv", "entriesReader$iv", "path$iv", "$i$f$yieldIfNeeded"}, nl = {w.B3, 199, 212, 218}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0"}, v = 2)
    @SourceDebugExtension({"SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n+ 2 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk\n*L\n1#1,180:1\n44#2,19:181\n44#2,19:200\n*S KotlinDebug\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/PathTreeWalk$dfsIterator$1\n*L\n70#1:181,19\n81#1:200,19\n*E\n"})
    static final class b extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Path>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f108189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f108190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f108191d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f108192e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f108193f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f108194g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f108195h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f108196i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f108197j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f108198k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Object f108199l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f108200m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f108201n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private /* synthetic */ Object f108202o;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = PathTreeWalk.this.new b(continuation);
            bVar.f108202o = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x01a9, code lost:
        
            if (r0.a(r11, r14) == r1) goto L71;
         */
        /* JADX WARN: Path cross not found for [B:4:0x0010, B:15:0x00bc], limit reached: 83 */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0160  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x01b4  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0248  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0171 -> B:43:0x01ae). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            ArrayDeque arrayDeque;
            kotlin.io.path.b bVar;
            e eVar;
            PathTreeWalk pathTreeWalk;
            ArrayDeque arrayDeque2;
            kotlin.io.path.b bVar2;
            Path path;
            e eVar2;
            ArrayDeque arrayDeque3;
            kotlin.io.path.b bVar3;
            Path path2;
            LinkOption[] linkOptionArr;
            SequenceScope sequenceScope = (SequenceScope) this.f108202o;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f108201n;
            if (i10 == 0) {
                ResultKt.n(obj);
                arrayDeque = new ArrayDeque();
                bVar = new kotlin.io.path.b(PathTreeWalk.this.i());
                eVar = new e(PathTreeWalk.this.f108175a, PathTreeWalkKt.d(PathTreeWalk.this.f108175a, PathTreeWalk.this.k()), null);
                pathTreeWalk = PathTreeWalk.this;
                Path pathD = eVar.d();
                if (eVar.c() != null) {
                    PathsKt__PathRecursiveFunctionsKt.O(pathD);
                }
                LinkOption[] linkOptionArrK = pathTreeWalk.k();
                LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(linkOptionArrK, linkOptionArrK.length);
                if (!Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length))) {
                    if (Files.exists(pathD, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                        this.f108202o = sequenceScope;
                        this.f108189b = arrayDeque;
                        this.f108190c = bVar;
                        this.f108191d = null;
                        this.f108192e = null;
                        this.f108193f = null;
                        this.f108194g = null;
                        this.f108195h = null;
                        this.f108196i = null;
                        this.f108200m = 0;
                        this.f108201n = 2;
                    }
                    arrayDeque2 = arrayDeque;
                    while (!arrayDeque2.isEmpty()) {
                    }
                    return Unit.f107790a;
                }
                if (PathTreeWalkKt.c(eVar)) {
                    throw new FileSystemLoopException(pathD.toString());
                }
                if (!pathTreeWalk.j()) {
                    bVar2 = bVar;
                    path = pathD;
                    eVar2 = eVar;
                    LinkOption[] linkOptionArrK2 = pathTreeWalk.k();
                    linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrK2, linkOptionArrK2.length);
                    if (Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
                    }
                    arrayDeque2 = arrayDeque;
                    bVar = bVar2;
                    while (!arrayDeque2.isEmpty()) {
                    }
                    return Unit.f107790a;
                }
                this.f108202o = sequenceScope;
                this.f108189b = arrayDeque;
                this.f108190c = bVar;
                this.f108191d = eVar;
                this.f108192e = pathTreeWalk;
                this.f108193f = null;
                this.f108194g = eVar;
                this.f108195h = bVar;
                this.f108196i = pathD;
                this.f108200m = 0;
                this.f108201n = 1;
                if (sequenceScope.a(pathD, this) != coroutineSingletons) {
                    arrayDeque3 = arrayDeque;
                    bVar3 = bVar;
                    bVar2 = bVar3;
                    path2 = pathD;
                    eVar2 = eVar;
                    kotlin.io.path.b bVar4 = bVar3;
                    path = path2;
                    bVar = bVar4;
                    arrayDeque = arrayDeque3;
                    LinkOption[] linkOptionArrK22 = pathTreeWalk.k();
                    linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrK22, linkOptionArrK22.length);
                    if (Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
                    }
                    arrayDeque2 = arrayDeque;
                    bVar = bVar2;
                    while (!arrayDeque2.isEmpty()) {
                    }
                    return Unit.f107790a;
                }
                return coroutineSingletons;
            }
            if (i10 == 1) {
                path2 = (Path) this.f108196i;
                bVar3 = (kotlin.io.path.b) this.f108195h;
                eVar = (e) this.f108194g;
                pathTreeWalk = (PathTreeWalk) this.f108192e;
                eVar2 = (e) this.f108191d;
                bVar2 = (kotlin.io.path.b) this.f108190c;
                arrayDeque3 = (ArrayDeque) this.f108189b;
                ResultKt.n(obj);
                kotlin.io.path.b bVar42 = bVar3;
                path = path2;
                bVar = bVar42;
                arrayDeque = arrayDeque3;
                LinkOption[] linkOptionArrK222 = pathTreeWalk.k();
                linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrK222, linkOptionArrK222.length);
                if (Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
                    eVar2.e(((AbstractList) bVar.c(eVar)).iterator());
                    arrayDeque.addLast(eVar2);
                }
                arrayDeque2 = arrayDeque;
                bVar = bVar2;
                while (!arrayDeque2.isEmpty()) {
                }
                return Unit.f107790a;
            }
            if (i10 == 2) {
            } else {
                if (i10 == 3) {
                    Path path3 = (Path) this.f108199l;
                    kotlin.io.path.b bVar5 = (kotlin.io.path.b) this.f108198k;
                    e next = (e) this.f108197j;
                    PathTreeWalk pathTreeWalk2 = (PathTreeWalk) this.f108195h;
                    e eVar3 = (e) this.f108194g;
                    bVar2 = (kotlin.io.path.b) this.f108190c;
                    ArrayDeque arrayDeque4 = (ArrayDeque) this.f108189b;
                    ResultKt.n(obj);
                    Path pathD2 = path3;
                    bVar = bVar5;
                    arrayDeque2 = arrayDeque4;
                    LinkOption[] linkOptionArrK3 = pathTreeWalk2.k();
                    LinkOption[] linkOptionArr3 = (LinkOption[]) Arrays.copyOf(linkOptionArrK3, linkOptionArrK3.length);
                    if (Files.isDirectory(pathD2, (LinkOption[]) Arrays.copyOf(linkOptionArr3, linkOptionArr3.length))) {
                        eVar3.e(((AbstractList) bVar.c(next)).iterator());
                        arrayDeque2.addLast(eVar3);
                    }
                    bVar = bVar2;
                    while (!arrayDeque2.isEmpty()) {
                        Iterator<e> itA = ((e) arrayDeque2.last()).a();
                        Intrinsics.m(itA);
                        if (itA.hasNext()) {
                            next = itA.next();
                            pathTreeWalk2 = PathTreeWalk.this;
                            pathD2 = next.d();
                            if (next.c() != null) {
                                PathsKt__PathRecursiveFunctionsKt.O(pathD2);
                            }
                            LinkOption[] linkOptionArrK4 = pathTreeWalk2.k();
                            LinkOption[] linkOptionArr4 = (LinkOption[]) Arrays.copyOf(linkOptionArrK4, linkOptionArrK4.length);
                            if (Files.isDirectory(pathD2, (LinkOption[]) Arrays.copyOf(linkOptionArr4, linkOptionArr4.length))) {
                                if (PathTreeWalkKt.c(next)) {
                                    throw new FileSystemLoopException(pathD2.toString());
                                }
                                if (pathTreeWalk2.j()) {
                                    this.f108202o = sequenceScope;
                                    this.f108189b = arrayDeque2;
                                    this.f108190c = bVar;
                                    this.f108191d = null;
                                    this.f108192e = null;
                                    this.f108193f = null;
                                    this.f108194g = next;
                                    this.f108195h = pathTreeWalk2;
                                    this.f108196i = null;
                                    this.f108197j = next;
                                    this.f108198k = bVar;
                                    this.f108199l = pathD2;
                                    this.f108200m = 0;
                                    this.f108201n = 3;
                                    if (sequenceScope.a(pathD2, this) != coroutineSingletons) {
                                        bVar2 = bVar;
                                        arrayDeque4 = arrayDeque2;
                                        eVar3 = next;
                                        path3 = pathD2;
                                        bVar5 = bVar2;
                                        Path pathD22 = path3;
                                        bVar = bVar5;
                                        arrayDeque2 = arrayDeque4;
                                        LinkOption[] linkOptionArrK32 = pathTreeWalk2.k();
                                        LinkOption[] linkOptionArr32 = (LinkOption[]) Arrays.copyOf(linkOptionArrK32, linkOptionArrK32.length);
                                        if (Files.isDirectory(pathD22, (LinkOption[]) Arrays.copyOf(linkOptionArr32, linkOptionArr32.length))) {
                                        }
                                        bVar = bVar2;
                                        while (!arrayDeque2.isEmpty()) {
                                        }
                                    }
                                } else {
                                    bVar2 = bVar;
                                    eVar3 = next;
                                    LinkOption[] linkOptionArrK322 = pathTreeWalk2.k();
                                    LinkOption[] linkOptionArr322 = (LinkOption[]) Arrays.copyOf(linkOptionArrK322, linkOptionArrK322.length);
                                    if (Files.isDirectory(pathD22, (LinkOption[]) Arrays.copyOf(linkOptionArr322, linkOptionArr322.length))) {
                                    }
                                    bVar = bVar2;
                                    while (!arrayDeque2.isEmpty()) {
                                    }
                                }
                            } else if (Files.exists(pathD22, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
                                this.f108202o = sequenceScope;
                                this.f108189b = arrayDeque2;
                                this.f108190c = bVar;
                                this.f108191d = null;
                                this.f108192e = null;
                                this.f108193f = null;
                                this.f108194g = null;
                                this.f108195h = null;
                                this.f108196i = null;
                                this.f108197j = null;
                                this.f108198k = null;
                                this.f108199l = null;
                                this.f108200m = 0;
                                this.f108201n = 4;
                                if (sequenceScope.a(pathD22, this) == coroutineSingletons) {
                                }
                            } else {
                                continue;
                            }
                            return coroutineSingletons;
                        }
                        arrayDeque2.removeLast();
                    }
                    return Unit.f107790a;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            bVar = (kotlin.io.path.b) this.f108190c;
            arrayDeque2 = (ArrayDeque) this.f108189b;
            ResultKt.n(obj);
            while (!arrayDeque2.isEmpty()) {
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SequenceScope<? super Path> sequenceScope, Continuation<? super Unit> continuation) {
            return ((b) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public PathTreeWalk(@qd.l Path start, @qd.l PathWalkOption[] options) {
        Intrinsics.p(start, "start");
        Intrinsics.p(options, "options");
        this.f108175a = start;
        this.f108176b = options;
    }

    private final Iterator<Path> g() {
        return SequencesKt.a(new a(null));
    }

    private final Iterator<Path> h() {
        return SequencesKt.a(new b(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i() {
        return ArraysKt.B8(this.f108176b, PathWalkOption.FOLLOW_LINKS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean j() {
        return ArraysKt.B8(this.f108176b, PathWalkOption.INCLUDE_DIRECTORIES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinkOption[] k() {
        return LinkFollowing.f108170a.a(i());
    }

    private final boolean l() {
        return ArraysKt.B8(this.f108176b, PathWalkOption.BREADTH_FIRST);
    }

    private final Object m(SequenceScope<? super Path> sequenceScope, e eVar, kotlin.io.path.b bVar, Function1<? super List<e>, Unit> function1, Continuation<? super Unit> continuation) throws IllegalFileNameException, FileSystemLoopException {
        Path pathD = eVar.d();
        if (eVar.c() != null) {
            PathsKt__PathRecursiveFunctionsKt.O(pathD);
        }
        LinkOption[] linkOptionArrK = k();
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrK, linkOptionArrK.length);
        if (Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
            if (PathTreeWalkKt.c(eVar)) {
                throw new FileSystemLoopException(pathD.toString());
            }
            if (j()) {
                sequenceScope.a(pathD, continuation);
            }
            LinkOption[] linkOptionArrK2 = k();
            LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(linkOptionArrK2, linkOptionArrK2.length);
            if (Files.isDirectory(pathD, (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length))) {
                function1.invoke(bVar.c(eVar));
            }
        } else if (Files.exists(pathD, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            sequenceScope.a(pathD, continuation);
            return Unit.f107790a;
        }
        return Unit.f107790a;
    }

    @Override // kotlin.sequences.Sequence
    @qd.l
    public Iterator<Path> iterator() {
        return l() ? g() : h();
    }
}