package androidx.paging;

import androidx.paging.b2;
import androidx.paging.m3;
import androidx.paging.o1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PagingDataPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u00019B#\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJX\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\u00070\u0016¢\u0006\u0002\b\u001f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH¦@¢\u0006\u0004\b \u0010!J#\u0010#\u001a\u00070\u0016¢\u0006\u0002\b\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@¢\u0006\u0004\b#\u0010$J\u001c\u0010&\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010%\u001a\u00020\fH\u0087\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010%\u001a\u00020\fH\u0007¢\u0006\u0004\b(\u0010'J\u0013\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0016¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0016¢\u0006\u0004\b.\u0010-J\u001b\u00101\u001a\u00020\u00162\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00160/¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\u00020\u00162\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00160/¢\u0006\u0004\b3\u00102J&\u00106\u001a\u00020\u00162\u0017\u00100\u001a\u0013\u0012\t\u0012\u000705¢\u0006\u0002\b\u001f\u0012\u0004\u0012\u00020\u001604¢\u0006\u0004\b6\u00107J&\u00108\u001a\u00020\u00162\u0017\u00100\u001a\u0013\u0012\t\u0012\u000705¢\u0006\u0002\b\u001f\u0012\u0004\u0012\u00020\u001604¢\u0006\u0004\b8\u00107R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR \u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160/0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010S\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u000f0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001f\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050[8\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00160a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0011\u0010g\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00160h8F¢\u0006\u0006\u001a\u0004\bi\u0010j¨\u0006l"}, d2 = {"Landroidx/paging/o3;", "", "T", "Lkotlin/coroutines/CoroutineContext;", "mainContext", "Landroidx/paging/d3;", "cachedPagingData", "<init>", "(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d3;)V", "", "Landroidx/paging/h5;", "pages", "", "placeholdersBefore", "placeholdersAfter", "", "dispatchLoadStates", "Landroidx/paging/q1;", "sourceLoadStates", "mediatorLoadStates", "Landroidx/paging/t0;", "newHintReceiver", "", "v", "(Ljava/util/List;IIZLandroidx/paging/q1;Landroidx/paging/q1;Landroidx/paging/t0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/i5;", "receiver", "B", "(Landroidx/paging/i5;)V", "Landroidx/paging/m3;", "event", "Lkotlin/jvm/JvmSuppressWildcards;", "w", "(Landroidx/paging/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pagingData", "p", "(Landroidx/paging/d3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "index", "q", "(I)Ljava/lang/Object;", "u", "Landroidx/paging/c1;", "C", "()Landroidx/paging/c1;", "A", "()V", "x", "Lkotlin/Function0;", "listener", "o", "(Lkotlin/jvm/functions/Function0;)V", "z", "Lkotlin/Function1;", "Landroidx/paging/t;", "n", "(Lkotlin/jvm/functions/Function1;)V", "y", "a", "Lkotlin/coroutines/CoroutineContext;", "b", "Landroidx/paging/t0;", "hintReceiver", "c", "Landroidx/paging/i5;", "uiReceiver", "Landroidx/paging/m2;", "d", "Landroidx/paging/m2;", "pageStore", "Landroidx/paging/x1;", "e", "Landroidx/paging/x1;", "combinedLoadStatesCollection", "Lh3/c;", "f", "Lh3/c;", "onPagesUpdatedListeners", "Landroidx/paging/d5;", "g", "Landroidx/paging/d5;", "collectFromRunner", "h", "Z", "lastAccessedIndexUnfulfilled", "i", "I", "lastAccessedIndex", "Lkotlinx/coroutines/flow/i0;", "j", "Lkotlinx/coroutines/flow/i0;", "inGetItem", "Lkotlinx/coroutines/flow/x0;", "k", "Lkotlinx/coroutines/flow/x0;", "r", "()Lkotlinx/coroutines/flow/x0;", "loadStateFlow", "Lkotlinx/coroutines/flow/h0;", "l", "Lkotlinx/coroutines/flow/h0;", "_onPagesUpdatedFlow", "t", "()I", "size", "Lkotlinx/coroutines/flow/i;", "s", "()Lkotlinx/coroutines/flow/i;", "onPagesUpdatedFlow", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n+ 5 LogUtil.kt\nandroidx/paging/internal/LogUtilKt\n*L\n1#1,554:1\n1#2:555\n230#3,5:556\n230#3,5:571\n33#4,10:561\n33#4,10:576\n33#4,10:586\n33#4,8:596\n42#4:609\n27#5,5:604\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter\n*L\n270#1:556,5\n276#1:571,5\n274#1:561,10\n309#1:576,10\n329#1:586,10\n475#1:596,8\n475#1:609\n476#1:604,5\n*E\n"})
public abstract class o3<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f60534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private t0 f60535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private i5 f60536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private m2<T> f60537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final x1 f60538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final h3.c<Function0<Unit>> f60539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final d5 f60540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f60541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile int f60542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i0<Boolean> f60543j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.x0<t> f60544k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.h0<Unit> f60545l;

    /* JADX INFO: compiled from: PagingDataPresenter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003R\"\u0010\r\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\b\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u0011"}, d2 = {"Landroidx/paging/o3$a;", "Landroidx/paging/i5;", "<init>", "()V", "", "a", "b", "", "Z", "d", "()Z", "f", "(Z)V", "shouldRetry", "c", "e", "shouldRefresh", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a implements i5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f60546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f60547b;

        @Override // androidx.paging.i5
        public void a() {
            this.f60546a = true;
        }

        @Override // androidx.paging.i5
        public void b() {
            this.f60547b = true;
        }

        public final boolean c() {
            return this.f60547b;
        }

        public final boolean d() {
            return this.f60546a;
        }

        public final void e(boolean z10) {
            this.f60547b = z10;
        }

        public final void f(boolean z10) {
            this.f60546a = z10;
        }
    }

    /* JADX INFO: compiled from: PagingDataPresenter.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PagingDataPresenter$collectFrom$2", f = "PagingDataPresenter.kt", i = {}, l = {org.objectweb.asm.w.f117665f2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ o3<T> f60549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d3<T> f60550c;

        /* JADX INFO: compiled from: PagingDataPresenter.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,554:1\n33#2,10:555\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1\n*L\n120#1:555,10\n*E\n"})
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o3<T> f60551a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ d3<T> f60552b;

            /* JADX INFO: renamed from: androidx.paging.o3$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PagingDataPresenter.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.paging.PagingDataPresenter$collectFrom$2$1$2", f = "PagingDataPresenter.kt", i = {}, l = {org.objectweb.asm.w.f117755x2, 153, org.objectweb.asm.w.Z2, 168, 223, 226}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @SourceDebugExtension({"SMAP\nPagingDataPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,554:1\n1740#2,3:555\n1869#2,2:558\n*S KotlinDebug\n*F\n+ 1 PagingDataPresenter.kt\nandroidx/paging/PagingDataPresenter$collectFrom$2$1$2\n*L\n198#1:555,3\n252#1:558,2\n*E\n"})
            static final class C0525a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f60553a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ b2<T> f60554b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ o3<T> f60555c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ d3<T> f60556d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0525a(b2<T> b2Var, o3<T> o3Var, d3<T> d3Var, Continuation<? super C0525a> continuation) {
                    super(2, continuation);
                    this.f60554b = b2Var;
                    this.f60555c = o3Var;
                    this.f60556d = d3Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0525a(this.f60554b, this.f60555c, this.f60556d, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:21:0x008f, code lost:
                
                    if (r14 == r0) goto L91;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:28:0x00da, code lost:
                
                    if (r1.v(r2, r3, r4, true, r6, r7, r8, r9) == r0) goto L91;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:38:0x0114, code lost:
                
                    if (r14.w(r1, r13) != r0) goto L40;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x0252, code lost:
                
                    if (r14.w(r1, r13) != r0) goto L92;
                 */
                /* JADX WARN: Removed duplicated region for block: B:102:0x02a0  */
                /* JADX WARN: Removed duplicated region for block: B:105:0x02b0 A[LOOP:0: B:103:0x02aa->B:105:0x02b0, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:37:0x0101 A[PHI: r9
                  0x0101: PHI (r9v4 androidx.paging.o3$b$a$a) = (r9v0 androidx.paging.o3$b$a$a), (r9v0 androidx.paging.o3$b$a$a), (r9v5 androidx.paging.o3$b$a$a) binds: [B:33:0x00f4, B:35:0x00fd, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:77:0x01fa  */
                /* JADX WARN: Removed duplicated region for block: B:89:0x023f A[PHI: r9
                  0x023f: PHI (r9v8 androidx.paging.o3$b$a$a) = (r9v0 androidx.paging.o3$b$a$a), (r9v0 androidx.paging.o3$b$a$a), (r9v9 androidx.paging.o3$b$a$a) binds: [B:85:0x0233, B:87:0x023c, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:98:0x0298  */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    C0525a c0525a;
                    b2<T> b2Var;
                    Iterator<T> it;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z10 = true;
                    switch (this.f60553a) {
                        case 0:
                            ResultKt.n(obj);
                            b2<T> b2Var2 = this.f60554b;
                            if (!(b2Var2 instanceof b2.d)) {
                                c0525a = this;
                                if (!(b2Var2 instanceof b2.b) || ((b2.b) b2Var2).o() != r1.REFRESH) {
                                    b2<T> b2Var3 = c0525a.f60554b;
                                    if (b2Var3 instanceof b2.b) {
                                        if (((Boolean) ((o3) c0525a.f60555c).f60543j.getValue()).booleanValue()) {
                                            c0525a.f60553a = 3;
                                            if (kotlinx.coroutines.c4.a(this) != coroutineSingletons) {
                                                o3<T> o3Var = c0525a.f60555c;
                                                m3<T> m3VarP = ((o3) o3Var).f60537d.p(c0525a.f60554b);
                                                c0525a.f60553a = 4;
                                            }
                                            break;
                                        }
                                        b2Var = c0525a.f60554b;
                                        if (!(b2Var instanceof b2.b) || (b2Var instanceof b2.a) || (b2Var instanceof b2.d)) {
                                            it = ((o3) c0525a.f60555c).f60539f.iterator();
                                            while (it.hasNext()) {
                                                ((Function0) it.next()).invoke();
                                            }
                                        }
                                        return Unit.f107790a;
                                    }
                                    if (!(b2Var3 instanceof b2.a)) {
                                        if (b2Var3 instanceof b2.c) {
                                            ((o3) c0525a.f60555c).f60538e.h(((b2.c) c0525a.f60554b).l(), ((b2.c) c0525a.f60554b).k());
                                        }
                                        b2Var = c0525a.f60554b;
                                        if (!(b2Var instanceof b2.b)) {
                                        }
                                        return Unit.f107790a;
                                    }
                                    if (((Boolean) ((o3) c0525a.f60555c).f60543j.getValue()).booleanValue()) {
                                        c0525a.f60553a = 5;
                                        if (kotlinx.coroutines.c4.a(this) != coroutineSingletons) {
                                            o3<T> o3Var2 = c0525a.f60555c;
                                            m3<T> m3VarP2 = ((o3) o3Var2).f60537d.p(c0525a.f60554b);
                                            c0525a.f60553a = 6;
                                        }
                                        break;
                                    }
                                    b2Var = c0525a.f60554b;
                                    if (!(b2Var instanceof b2.b)) {
                                        it = ((o3) c0525a.f60555c).f60539f.iterator();
                                        while (it.hasNext()) {
                                        }
                                    }
                                    return Unit.f107790a;
                                    return coroutineSingletons;
                                }
                                o3<T> o3Var3 = c0525a.f60555c;
                                List listQ = ((b2.b) c0525a.f60554b).q();
                                int iS = ((b2.b) c0525a.f60554b).s();
                                int iR = ((b2.b) c0525a.f60554b).r();
                                q1 q1VarT = ((b2.b) c0525a.f60554b).t();
                                q1 q1VarP = ((b2.b) c0525a.f60554b).p();
                                t0 t0VarO = c0525a.f60556d.o();
                                c0525a.f60553a = 2;
                            } else {
                                o3<T> o3Var4 = this.f60555c;
                                List listL = CollectionsKt.l(new h5(0, ((b2.d) b2Var2).n()));
                                int iQ = ((b2.d) this.f60554b).q();
                                int iP = ((b2.d) this.f60554b).p();
                                boolean z11 = (((b2.d) this.f60554b).r() == null && ((b2.d) this.f60554b).o() == null) ? false : true;
                                q1 q1VarR = ((b2.d) this.f60554b).r();
                                q1 q1VarO = ((b2.d) this.f60554b).o();
                                t0 t0VarO2 = this.f60556d.o();
                                this.f60553a = 1;
                                Object objV = o3Var4.v(listL, iQ, iP, z11, q1VarR, q1VarO, t0VarO2, this);
                                c0525a = this;
                            }
                            break;
                        case 1:
                        case 2:
                            ResultKt.n(obj);
                            c0525a = this;
                            b2Var = c0525a.f60554b;
                            if (!(b2Var instanceof b2.b)) {
                            }
                            return Unit.f107790a;
                        case 3:
                            ResultKt.n(obj);
                            c0525a = this;
                            o3<T> o3Var5 = c0525a.f60555c;
                            m3<T> m3VarP3 = ((o3) o3Var5).f60537d.p(c0525a.f60554b);
                            c0525a.f60553a = 4;
                            break;
                        case 4:
                            ResultKt.n(obj);
                            c0525a = this;
                            ((o3) c0525a.f60555c).f60538e.h(((b2.b) c0525a.f60554b).t(), ((b2.b) c0525a.f60554b).p());
                            t value = ((o3) c0525a.f60555c).f60538e.f().getValue();
                            q1 q1VarF = value != null ? value.f() : null;
                            if (q1VarF == null) {
                                throw new IllegalStateException("PagingDataPresenter.combinedLoadStatesCollection.stateFlow should not hold null CombinedLoadStates after Insert event.");
                            }
                            boolean z12 = ((((b2.b) c0525a.f60554b).o() == r1.PREPEND && q1VarF.j().a()) || (((b2.b) c0525a.f60554b).o() == r1.APPEND && q1VarF.i().a())) ? false : true;
                            List listQ2 = ((b2.b) c0525a.f60554b).q();
                            if (!(listQ2 instanceof Collection) || !listQ2.isEmpty()) {
                                Iterator<T> it2 = listQ2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (!((h5) it2.next()).g().isEmpty()) {
                                            z10 = false;
                                        }
                                    }
                                }
                            }
                            if (!z12) {
                                ((o3) c0525a.f60555c).f60541h = false;
                            } else if (((o3) c0525a.f60555c).f60541h || z10) {
                                if (z10 || ((o3) c0525a.f60555c).f60542i < ((o3) c0525a.f60555c).f60537d.c()) {
                                    t0 t0Var = ((o3) c0525a.f60555c).f60535b;
                                    if (t0Var != null) {
                                        t0Var.a(((o3) c0525a.f60555c).f60537d.f(((o3) c0525a.f60555c).f60542i));
                                    }
                                } else if (((o3) c0525a.f60555c).f60542i <= ((o3) c0525a.f60555c).f60537d.b() + ((o3) c0525a.f60555c).f60537d.c()) {
                                    ((o3) c0525a.f60555c).f60541h = false;
                                }
                            }
                            b2Var = c0525a.f60554b;
                            if (!(b2Var instanceof b2.b)) {
                            }
                            return Unit.f107790a;
                        case 5:
                            ResultKt.n(obj);
                            c0525a = this;
                            o3<T> o3Var22 = c0525a.f60555c;
                            m3<T> m3VarP22 = ((o3) o3Var22).f60537d.p(c0525a.f60554b);
                            c0525a.f60553a = 6;
                            break;
                        case 6:
                            ResultKt.n(obj);
                            c0525a = this;
                            x1 x1Var = ((o3) c0525a.f60555c).f60538e;
                            r1 r1VarM = ((b2.a) c0525a.f60554b).m();
                            o1.c.f60530b.getClass();
                            x1Var.i(r1VarM, false, o1.c.f60532d);
                            ((o3) c0525a.f60555c).f60541h = false;
                            b2Var = c0525a.f60554b;
                            if (!(b2Var instanceof b2.b)) {
                            }
                            return Unit.f107790a;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0525a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            a(o3<T> o3Var, d3<T> d3Var) {
                this.f60551a = o3Var;
                this.f60552b = d3Var;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(b2<T> b2Var, Continuation<? super Unit> continuation) {
                if (t3.f60761a.a(2)) {
                    String message = "Collected " + b2Var;
                    Intrinsics.p(message, "message");
                }
                Object objH = kotlinx.coroutines.i.h(((o3) this.f60551a).f60534a, new C0525a(b2Var, this.f60551a, this.f60552b, null), continuation);
                return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o3<T> o3Var, d3<T> d3Var, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f60549b = o3Var;
            this.f60550c = d3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new b(this.f60549b, this.f60550c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60548a;
            if (i10 == 0) {
                ResultKt.n(obj);
                this.f60549b.B(this.f60550c.p());
                kotlinx.coroutines.flow.i<b2<T>> iVarN = this.f60550c.n();
                a aVar = new a(this.f60549b, this.f60550c);
                this.f60548a = 1;
                if (iVarN.collect(aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PagingDataPresenter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PagingDataPresenter", f = "PagingDataPresenter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {468}, m = "presentNewList", n = {"pages", "sourceLoadStates", "mediatorLoadStates", "newHintReceiver", "currentPageStore", "currentHintReceiver", "newPageStore", "placeholdersBefore", "placeholdersAfter", "dispatchLoadStates"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "Z$0"}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f60558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f60559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f60560d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f60561e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f60562f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f60563g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f60564h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f60565i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f60566j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f60567k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ o3<T> f60568l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f60569m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(o3<T> o3Var, Continuation<? super c> continuation) {
            super(continuation);
            this.f60568l = o3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f60567k = obj;
            this.f60569m |= Integer.MIN_VALUE;
            return this.f60568l.v(null, 0, 0, false, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o3() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(i5 i5Var) {
        i5 i5Var2 = this.f60536c;
        this.f60536c = i5Var;
        if (i5Var2 instanceof a) {
            a aVar = (a) i5Var2;
            if (aVar.d()) {
                i5Var.a();
            }
            if (aVar.c()) {
                i5Var.b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(o3 o3Var) {
        kotlinx.coroutines.flow.h0<Unit> h0Var = o3Var.f60545l;
        Unit unit = Unit.f107790a;
        h0Var.e(unit);
        return unit;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(List<h5<T>> list, int i10, int i11, boolean z10, q1 q1Var, q1 q1Var2, t0 t0Var, Continuation<? super Unit> continuation) {
        c cVar;
        m2<T> m2Var;
        t0 t0Var2;
        List<h5<T>> list2;
        boolean z11;
        t0 t0Var3;
        m2<T> m2Var2;
        q1 q1Var3;
        q1 q1Var4;
        t0 t0Var4;
        List<T> listG;
        List<T> listG2;
        int i12 = i10;
        int i13 = i11;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i14 = cVar.f60569m;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                cVar.f60569m = i14 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, continuation);
            }
        }
        Object obj = cVar.f60567k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i15 = cVar.f60569m;
        if (i15 == 0) {
            ResultKt.n(obj);
            if (z10 && q1Var == null) {
                throw new IllegalArgumentException("Cannot dispatch LoadStates in PagingDataPresenter without source LoadStates set.");
            }
            this.f60541h = false;
            m2<T> m2Var3 = this.f60537d;
            t0 t0Var5 = this.f60535b;
            m2<T> m2Var4 = new m2<>(list, i12, i13);
            m2<T> m2Var5 = this.f60537d;
            Intrinsics.n(m2Var5, "null cannot be cast to non-null type androidx.paging.PlaceholderPaddedList<T of androidx.paging.PagingDataPresenter>");
            this.f60537d = m2Var4;
            this.f60535b = t0Var;
            try {
                m3<T> eVar = new m3.e<>(m2Var4, m2Var5);
                cVar.f60557a = list;
                cVar.f60558b = q1Var;
                cVar.f60559c = q1Var2;
                cVar.f60560d = t0Var;
                cVar.f60561e = m2Var3;
                cVar.f60562f = t0Var5;
                cVar.f60563g = m2Var4;
                cVar.f60564h = i12;
                cVar.f60565i = i13;
                cVar.f60566j = z10;
                cVar.f60569m = 1;
                if (w(eVar, cVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                list2 = list;
                z11 = z10;
                t0Var3 = t0Var;
                m2Var = m2Var3;
                m2Var2 = m2Var4;
                q1Var3 = q1Var;
                t0Var2 = t0Var5;
                q1Var4 = q1Var2;
            } catch (CancellationException e10) {
                e = e10;
                m2Var = m2Var3;
                t0Var2 = t0Var5;
                this.f60537d = m2Var;
                this.f60535b = t0Var2;
                throw e;
            }
        } else {
            if (i15 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z11 = cVar.f60566j;
            int i16 = cVar.f60565i;
            int i17 = cVar.f60564h;
            m2Var2 = (m2) cVar.f60563g;
            t0Var2 = (t0) cVar.f60562f;
            m2Var = (m2) cVar.f60561e;
            t0Var3 = (t0) cVar.f60560d;
            q1Var4 = (q1) cVar.f60559c;
            q1Var3 = (q1) cVar.f60558b;
            list2 = (List) cVar.f60557a;
            try {
                ResultKt.n(obj);
                i13 = i16;
                i12 = i17;
            } catch (CancellationException e11) {
                e = e11;
                this.f60537d = m2Var;
                this.f60535b = t0Var2;
                throw e;
            }
        }
        if (t3.f60761a.a(3)) {
            StringBuilder sb2 = new StringBuilder("Presenting data (\n                            |   first item: ");
            h5 h5Var = (h5) CollectionsKt.L2(list2);
            sb2.append((h5Var == null || (listG2 = h5Var.g()) == null) ? null : CollectionsKt.L2(listG2));
            sb2.append("\n                            |   last item: ");
            h5 h5Var2 = (h5) CollectionsKt.A3(list2);
            sb2.append((h5Var2 == null || (listG = h5Var2.g()) == null) ? null : CollectionsKt.A3(listG));
            sb2.append("\n                            |   placeholdersBefore: ");
            sb2.append(i12);
            sb2.append("\n                            |   placeholdersAfter: ");
            sb2.append(i13);
            sb2.append("\n                            |   hintReceiver: ");
            sb2.append(t0Var3);
            sb2.append("\n                            |   sourceLoadStates: ");
            sb2.append(q1Var3);
            sb2.append("\n                        ");
            String string = sb2.toString();
            if (q1Var4 != null) {
                string = string + "|   mediatorLoadStates: " + q1Var4 + '\n';
            }
            String message = StringsKt.x(string + "|)", null, 1, null);
            Intrinsics.p(message, "message");
        }
        if (z11) {
            x1 x1Var = this.f60538e;
            Intrinsics.m(q1Var3);
            x1Var.h(q1Var3, q1Var4);
        }
        if (m2Var2.m() == 0 && (t0Var4 = this.f60535b) != null) {
            t0Var4.a(m2Var2.n());
        }
        return Unit.f107790a;
    }

    public final void A() {
        t3.f60761a.a(3);
        this.f60536c.a();
    }

    @qd.l
    public final c1<T> C() {
        return this.f60537d.q();
    }

    public final void n(@qd.l Function1<t, Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60538e.c(listener);
    }

    public final void o(@qd.l Function0<Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60539f.add(listener);
    }

    @qd.m
    public final Object p(@qd.l d3<T> d3Var, @qd.l Continuation<Unit> continuation) {
        Object objC = d5.c(this.f60540g, 0, new b(this, d3Var, null), continuation, 1, null);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    @qd.m
    @androidx.annotation.l0
    public final T q(@androidx.annotation.g0(from = 0) int i10) {
        Boolean value;
        Boolean value2;
        kotlinx.coroutines.flow.i0<Boolean> i0Var = this.f60543j;
        do {
            value = i0Var.getValue();
            value.getClass();
        } while (!i0Var.compareAndSet(value, Boolean.TRUE));
        this.f60541h = true;
        this.f60542i = i10;
        if (t3.f60761a.a(2)) {
            String message = "Accessing item index[" + i10 + ']';
            Intrinsics.p(message, "message");
        }
        t0 t0Var = this.f60535b;
        if (t0Var != null) {
            t0Var.a(this.f60537d.f(i10));
        }
        T tJ = this.f60537d.j(i10);
        kotlinx.coroutines.flow.i0<Boolean> i0Var2 = this.f60543j;
        do {
            value2 = i0Var2.getValue();
            value2.getClass();
        } while (!i0Var2.compareAndSet(value2, Boolean.FALSE));
        return tJ;
    }

    @qd.l
    public final kotlinx.coroutines.flow.x0<t> r() {
        return this.f60544k;
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<Unit> s() {
        return kotlinx.coroutines.flow.k.k(this.f60545l);
    }

    public final int t() {
        return this.f60537d.m();
    }

    @qd.m
    @androidx.annotation.l0
    public final T u(@androidx.annotation.g0(from = 0) int i10) {
        return this.f60537d.j(i10);
    }

    @qd.m
    public abstract Object w(@qd.l m3<T> m3Var, @qd.l Continuation<Unit> continuation);

    public final void x() {
        t3.f60761a.a(3);
        this.f60536c.b();
    }

    public final void y(@qd.l Function1<t, Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60538e.g(listener);
    }

    public final void z(@qd.l Function0<Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60539f.remove(listener);
    }

    public o3(@qd.l CoroutineContext mainContext, @qd.m d3<T> d3Var) {
        b2.b<T> bVarC;
        Intrinsics.p(mainContext, "mainContext");
        this.f60534a = mainContext;
        this.f60536c = new a();
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.f60537d = m2.f60349e.a(d3Var != null ? d3Var.c() : null);
        x1 x1Var = new x1();
        if (d3Var != null && (bVarC = d3Var.c()) != null) {
            x1Var.h(bVarC.t(), bVarC.p());
        }
        this.f60538e = x1Var;
        this.f60539f = new h3.c<>();
        this.f60540g = new d5(false, 1, defaultConstructorMarker);
        this.f60543j = kotlinx.coroutines.flow.z0.a(Boolean.FALSE);
        this.f60544k = x1Var.f();
        this.f60545l = kotlinx.coroutines.flow.o0.a(0, 64, kotlinx.coroutines.channels.j.DROP_OLDEST);
        o(new Function0() { // from class: androidx.paging.n3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return o3.b(this.f60474a);
            }
        });
    }

    public /* synthetic */ o3(CoroutineContext coroutineContext, d3 d3Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? kotlinx.coroutines.j1.e() : coroutineContext, (i10 & 2) != 0 ? null : d3Var);
    }
}