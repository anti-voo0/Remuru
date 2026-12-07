package androidx.paging;

import androidx.paging.b2;
import androidx.paging.k5;
import androidx.paging.o1;
import androidx.paging.w3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.w;

/* JADX INFO: compiled from: PageFetcherSnapshotState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0001+B\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0004\b\u0010\u0010\u000fJ#\u0010\u0013\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00112\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J=\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010 \u001a\u00020\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001d¢\u0006\u0004\b \u0010!J%\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J%\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0000¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R&\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00110-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R,\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00104R\"\u00109\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00018\u0000068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R$\u0010>\u001a\u00020\n2\u0006\u0010:\u001a\u00020\n8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0010\u0010;\u001a\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010;R\u0016\u0010@\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010;R\u0016\u0010A\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010;R\u0016\u0010B\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010;R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\n0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\n0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010DR&\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\"068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\bF\u0010HR$\u0010N\u001a\u00020J2\u0006\u0010:\u001a\u00020J8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0013\u0010K\u001a\u0004\bL\u0010MR\u0014\u0010P\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bO\u0010=R$\u0010T\u001a\u00020\n2\u0006\u0010:\u001a\u00020\n8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bQ\u0010=\"\u0004\bR\u0010SR$\u0010W\u001a\u00020\n2\u0006\u0010:\u001a\u00020\n8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\bU\u0010=\"\u0004\bV\u0010S¨\u0006X"}, d2 = {"Landroidx/paging/g2;", "", "Key", "Value", "Landroidx/paging/c3;", "config", "<init>", "(Landroidx/paging/c3;)V", "Landroidx/paging/r1;", "loadType", "", "j", "(Landroidx/paging/r1;)I", "Lkotlinx/coroutines/flow/i;", "f", "()Lkotlinx/coroutines/flow/i;", "e", "Landroidx/paging/w3$b$c;", "page", "m", "(Landroidx/paging/w3$b$c;)Ljava/lang/Object;", "Landroidx/paging/b2;", "v", "(Landroidx/paging/w3$b$c;Landroidx/paging/r1;)Landroidx/paging/b2;", "loadId", "loadKey", "", "s", "(ILandroidx/paging/r1;Landroidx/paging/w3$b$c;Ljava/lang/Object;)Z", "Landroidx/paging/b2$a;", "event", "", "h", "(Landroidx/paging/b2$a;)V", "Landroidx/paging/k5;", "hint", "i", "(Landroidx/paging/r1;Landroidx/paging/k5;)Landroidx/paging/b2$a;", "Landroidx/paging/k5$a;", "viewportHint", "Landroidx/paging/y3;", "g", "(Landroidx/paging/k5$a;)Landroidx/paging/y3;", "a", "Landroidx/paging/c3;", "", "b", "Ljava/util/List;", "_pages", "", "c", "n", "()Ljava/util/List;", "pages", "", "d", "Ljava/util/Map;", "pageKeys", "value", "I", "l", "()I", "initialPageIndex", "_placeholdersBefore", "_placeholdersAfter", "prependGenerationId", "appendGenerationId", "Lkotlinx/coroutines/channels/p;", "Lkotlinx/coroutines/channels/p;", "prependGenerationIdCh", "k", "appendGenerationIdCh", "()Ljava/util/Map;", "failedHintsByLoadType", "Landroidx/paging/z1;", "Landroidx/paging/z1;", "q", "()Landroidx/paging/z1;", "sourceLoadStates", "r", "storageCount", "p", "u", "(I)V", "placeholdersBefore", "o", "t", "placeholdersAfter", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageFetcherSnapshotState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,475:1\n1#2:476\n*E\n"})
public final class g2<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c3 f60134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<w3.b.c<Key, Value>> f60135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<w3.b.c<Key, Value>> f60136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Map<Integer, Key> f60137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f60138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f60139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f60140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f60141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f60142i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.channels.p<Integer> f60143j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.channels.p<Integer> f60144k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final Map<r1, k5> f60145l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private z1 f60146m;

    /* JADX INFO: compiled from: PageFetcherSnapshotState.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JE\u0010\u000f\u001a\u00028\u0004\"\u0004\b\u0004\u0010\b2-\u0010\u000e\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00028\u00040\tH\u0086H¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/paging/g2$a;", "", "Key", "Value", "Landroidx/paging/c3;", "config", "<init>", "(Landroidx/paging/c3;)V", "T", "Lkotlin/Function1;", "Landroidx/paging/g2;", "Lkotlin/ParameterName;", "name", "state", "block", "c", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/paging/c3;", "Lkotlinx/coroutines/sync/a;", "b", "Lkotlinx/coroutines/sync/a;", "lock", "Landroidx/paging/g2;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPageFetcherSnapshotState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,475:1\n116#2,11:476\n*S KotlinDebug\n*F\n+ 1 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder\n*L\n471#1:476,11\n*E\n"})
    public static final class a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final c3 f60147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.sync.a f60148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final g2<Key, Value> f60149c;

        /* JADX INFO: renamed from: androidx.paging.g2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PageFetcherSnapshotState.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
        @DebugMetadata(c = "androidx.paging.PageFetcherSnapshotState$Holder", f = "PageFetcherSnapshotState.kt", i = {0, 0}, l = {481}, m = "withLock", n = {"block", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"}, v = 1)
        @SourceDebugExtension({"SMAP\nPageFetcherSnapshotState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcherSnapshotState.kt\nandroidx/paging/PageFetcherSnapshotState$Holder$withLock$1\n*L\n1#1,475:1\n*E\n"})
        static final class C0511a<T> extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f60150a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f60151b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f60152c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a<Key, Value> f60153d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f60154e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0511a(a<Key, Value> aVar, Continuation<? super C0511a> continuation) {
                super(continuation);
                this.f60153d = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f60152c = obj;
                this.f60154e |= Integer.MIN_VALUE;
                return this.f60153d.c(null, this);
            }
        }

        public a(@qd.l c3 config) {
            Intrinsics.p(config, "config");
            this.f60147a = config;
            this.f60148b = kotlinx.coroutines.sync.g.b(false, 1, null);
            this.f60149c = new g2<>(config, null);
        }

        private final <T> Object d(Function1<? super g2<Key, Value>, ? extends T> function1, Continuation<? super T> continuation) {
            kotlinx.coroutines.sync.a aVar = this.f60148b;
            aVar.h(null, continuation);
            try {
                return function1.invoke(this.f60149c);
            } finally {
                aVar.i(null);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final <T> Object c(@qd.l Function1<? super g2<Key, Value>, ? extends T> function1, @qd.l Continuation<? super T> continuation) {
            C0511a c0511a;
            kotlinx.coroutines.sync.a aVar;
            if (continuation instanceof C0511a) {
                c0511a = (C0511a) continuation;
                int i10 = c0511a.f60154e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0511a.f60154e = i10 - Integer.MIN_VALUE;
                } else {
                    c0511a = new C0511a(this, continuation);
                }
            }
            Object obj = c0511a.f60152c;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0511a.f60154e;
            if (i11 == 0) {
                ResultKt.n(obj);
                aVar = this.f60148b;
                c0511a.f60150a = function1;
                c0511a.f60151b = aVar;
                c0511a.f60154e = 1;
                if (aVar.h(null, c0511a) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) c0511a.f60151b;
                Function1<? super g2<Key, Value>, ? extends T> function12 = (Function1) c0511a.f60150a;
                ResultKt.n(obj);
                aVar = aVar2;
                function1 = function12;
            }
            try {
                return function1.invoke(this.f60149c);
            } finally {
                aVar.i(null);
            }
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshotState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60155a;

        static {
            int[] iArr = new int[r1.values().length];
            try {
                iArr[r1.REFRESH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r1.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r1.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f60155a = iArr;
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshotState.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/j;", "", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshotState$consumeAppendGenerationIdAsFlow$1", f = "PageFetcherSnapshotState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super Integer>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2<Key, Value> f60157b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g2<Key, Value> g2Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f60157b = g2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f60157b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f60156a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            ((g2) this.f60157b).f60144k.n(new Integer(((g2) this.f60157b).f60142i));
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.j<? super Integer> jVar, Continuation<? super Unit> continuation) {
            return ((c) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PageFetcherSnapshotState.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/j;", "", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcherSnapshotState$consumePrependGenerationIdAsFlow$1", f = "PageFetcherSnapshotState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super Integer>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g2<Key, Value> f60159b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(g2<Key, Value> g2Var, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f60159b = g2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f60159b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f60158a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            ((g2) this.f60159b).f60143j.n(new Integer(((g2) this.f60159b).f60141h));
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.j<? super Integer> jVar, Continuation<? super Unit> continuation) {
            return ((d) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ g2(c3 c3Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(c3Var);
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<Integer> e() {
        return new w.e(new c(this, null), kotlinx.coroutines.flow.k.X(this.f60144k));
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<Integer> f() {
        return new w.e(new d(this, null), kotlinx.coroutines.flow.k.X(this.f60143j));
    }

    @qd.l
    public final y3<Key, Value> g(@qd.m k5.a aVar) {
        Integer numValueOf;
        List listA6 = CollectionsKt.a6(this.f60136c);
        if (aVar != null) {
            int iP = p();
            int i10 = -this.f60138e;
            int iL = CollectionsKt.L(this.f60136c) - this.f60138e;
            int iG = aVar.g();
            int i11 = i10;
            while (i11 < iG) {
                iP += i11 > iL ? this.f60134a.f59819a : this.f60136c.get(this.f60138e + i11).o().size();
                i11++;
            }
            int iF = aVar.f() + iP;
            if (aVar.g() < i10) {
                iF -= this.f60134a.f59819a;
            }
            numValueOf = Integer.valueOf(iF);
        } else {
            numValueOf = null;
        }
        return new y3<>(listA6, numValueOf, this.f60134a, p());
    }

    public final void h(@qd.l b2.a<Value> event) {
        Intrinsics.p(event, "event");
        if (event.p() > this.f60136c.size()) {
            throw new IllegalStateException(("invalid drop count. have " + this.f60136c.size() + " but wanted to drop " + event.p()).toString());
        }
        this.f60145l.remove(event.m());
        z1 z1Var = this.f60146m;
        r1 r1VarM = event.m();
        o1.c.f60530b.getClass();
        z1Var.f(r1VarM, o1.c.f60532d);
        int i10 = b.f60155a[event.m().ordinal()];
        if (i10 == 2) {
            int iP = event.p();
            for (int i11 = 0; i11 < iP; i11++) {
                this.f60137d.remove(Integer.valueOf(this.f60135b.remove(0).hashCode()));
            }
            this.f60138e -= event.p();
            u(event.q());
            int i12 = this.f60141h + 1;
            this.f60141h = i12;
            this.f60143j.n(Integer.valueOf(i12));
            return;
        }
        if (i10 != 3) {
            throw new IllegalArgumentException("cannot drop " + event.m());
        }
        int iP2 = event.p();
        for (int i13 = 0; i13 < iP2; i13++) {
            this.f60137d.remove(Integer.valueOf(this.f60135b.remove(this.f60136c.size() - 1).hashCode()));
        }
        t(event.q());
        int i14 = this.f60142i + 1;
        this.f60142i = i14;
        this.f60144k.n(Integer.valueOf(i14));
    }

    @qd.m
    public final b2.a<Value> i(@qd.l r1 loadType, @qd.l k5 hint) {
        int size;
        Intrinsics.p(loadType, "loadType");
        Intrinsics.p(hint, "hint");
        if (this.f60134a.f59823e == Integer.MAX_VALUE || this.f60136c.size() <= 2 || r() <= this.f60134a.f59823e) {
            return null;
        }
        if (loadType == r1.REFRESH) {
            throw new IllegalArgumentException(("Drop LoadType must be PREPEND or APPEND, but got " + loadType).toString());
        }
        int iP = 0;
        int i10 = 0;
        int i11 = 0;
        while (i10 < this.f60136c.size() && r() - i11 > this.f60134a.f59823e) {
            int[] iArr = b.f60155a;
            if (iArr[loadType.ordinal()] == 2) {
                size = this.f60136c.get(i10).o().size();
            } else {
                List<w3.b.c<Key, Value>> list = this.f60136c;
                size = list.get(CollectionsKt.L(list) - i10).o().size();
            }
            if (((iArr[loadType.ordinal()] == 2 ? hint.d() : hint.c()) - i11) - size < this.f60134a.f59820b) {
                break;
            }
            i11 += size;
            i10++;
        }
        if (i10 == 0) {
            return null;
        }
        int[] iArr2 = b.f60155a;
        int iL = iArr2[loadType.ordinal()] == 2 ? -this.f60138e : (CollectionsKt.L(this.f60136c) - this.f60138e) - (i10 - 1);
        int iL2 = iArr2[loadType.ordinal()] == 2 ? (i10 - 1) - this.f60138e : CollectionsKt.L(this.f60136c) - this.f60138e;
        if (this.f60134a.f59821c) {
            iP = (loadType == r1.PREPEND ? p() : o()) + i11;
        }
        return new b2.a<>(loadType, iL, iL2, iP);
    }

    public final int j(@qd.l r1 loadType) {
        Intrinsics.p(loadType, "loadType");
        int i10 = b.f60155a[loadType.ordinal()];
        if (i10 == 1) {
            throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
        }
        if (i10 == 2) {
            return this.f60141h;
        }
        if (i10 == 3) {
            return this.f60142i;
        }
        throw new NoWhenBranchMatchedException();
    }

    @qd.l
    public final Map<r1, k5> k() {
        return this.f60145l;
    }

    public final int l() {
        return this.f60138e;
    }

    @qd.m
    public final Key m(@qd.l w3.b.c<Key, Value> page) {
        Intrinsics.p(page, "page");
        int iHashCode = page.hashCode();
        if (this.f60137d.containsKey(Integer.valueOf(iHashCode))) {
            return this.f60137d.get(Integer.valueOf(iHashCode));
        }
        throw new IllegalArgumentException("Load key not found for Page " + page + ". This likely indicates an error in the library. Please file a bug in the Buganizer.");
    }

    @qd.l
    public final List<w3.b.c<Key, Value>> n() {
        return this.f60136c;
    }

    public final int o() {
        if (this.f60134a.f59821c) {
            return this.f60140g;
        }
        return 0;
    }

    public final int p() {
        if (this.f60134a.f59821c) {
            return this.f60139f;
        }
        return 0;
    }

    @qd.l
    public final z1 q() {
        return this.f60146m;
    }

    public final int r() {
        Iterator<T> it = this.f60136c.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((w3.b.c) it.next()).o().size();
        }
        return size;
    }

    @androidx.annotation.j
    public final boolean s(int i10, @qd.l r1 loadType, @qd.l w3.b.c<Key, Value> page, @qd.m Key key) {
        Intrinsics.p(loadType, "loadType");
        Intrinsics.p(page, "page");
        int i11 = b.f60155a[loadType.ordinal()];
        int iS = 0;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                if (this.f60136c.isEmpty()) {
                    throw new IllegalStateException("should've received an init before append");
                }
                if (i10 != this.f60142i) {
                    return false;
                }
                this.f60135b.add(page);
                this.f60137d.put(Integer.valueOf(page.hashCode()), key);
                if (page.q() == Integer.MIN_VALUE) {
                    int iO = o() - page.o().size();
                    if (iO >= 0) {
                        iS = iO;
                    }
                } else {
                    iS = page.q();
                }
                t(iS);
                this.f60145l.remove(r1.APPEND);
            } else {
                if (this.f60136c.isEmpty()) {
                    throw new IllegalStateException("should've received an init before prepend");
                }
                if (i10 != this.f60141h) {
                    return false;
                }
                this.f60135b.add(0, page);
                this.f60137d.put(Integer.valueOf(page.hashCode()), key);
                this.f60138e++;
                if (page.s() == Integer.MIN_VALUE) {
                    int iP = p() - page.o().size();
                    if (iP >= 0) {
                        iS = iP;
                    }
                } else {
                    iS = page.s();
                }
                u(iS);
                this.f60145l.remove(r1.PREPEND);
            }
        } else {
            if (!this.f60136c.isEmpty()) {
                throw new IllegalStateException("cannot receive multiple init calls");
            }
            if (i10 != 0) {
                throw new IllegalStateException("init loadId must be the initial value, 0");
            }
            this.f60135b.add(page);
            this.f60137d.put(Integer.valueOf(page.hashCode()), key);
            this.f60138e = 0;
            t(page.q());
            u(page.s());
            Unit unit = Unit.f107790a;
        }
        return true;
    }

    public final void t(int i10) {
        if (i10 == Integer.MIN_VALUE) {
            i10 = 0;
        }
        this.f60140g = i10;
    }

    public final void u(int i10) {
        if (i10 == Integer.MIN_VALUE) {
            i10 = 0;
        }
        this.f60139f = i10;
    }

    @qd.l
    public final b2<Value> v(@qd.l w3.b.c<Key, Value> cVar, @qd.l r1 loadType) {
        Intrinsics.p(cVar, "<this>");
        Intrinsics.p(loadType, "loadType");
        int[] iArr = b.f60155a;
        int i10 = iArr[loadType.ordinal()];
        int size = 0;
        if (i10 != 1) {
            if (i10 == 2) {
                size = 0 - this.f60138e;
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                size = (this.f60136c.size() - this.f60138e) - 1;
            }
        }
        List listL = CollectionsKt.l(new h5(size, cVar.o()));
        int i11 = iArr[loadType.ordinal()];
        if (i11 == 1) {
            return b2.b.f59641g.e(listL, p(), o(), this.f60146m.j(), null);
        }
        if (i11 == 2) {
            return b2.b.f59641g.c(listL, p(), this.f60146m.j(), null);
        }
        if (i11 == 3) {
            return b2.b.f59641g.a(listL, o(), this.f60146m.j(), null);
        }
        throw new NoWhenBranchMatchedException();
    }

    private g2(c3 c3Var) {
        this.f60134a = c3Var;
        ArrayList arrayList = new ArrayList();
        this.f60135b = arrayList;
        this.f60136c = arrayList;
        this.f60137d = new LinkedHashMap();
        this.f60143j = kotlinx.coroutines.channels.s.d(-1, null, null, 6, null);
        this.f60144k = kotlinx.coroutines.channels.s.d(-1, null, null, 6, null);
        this.f60145l = new LinkedHashMap();
        z1 z1Var = new z1();
        z1Var.f(r1.REFRESH, o1.b.f60529b);
        this.f60146m = z1Var;
    }
}