package androidx.paging;

import android.os.Handler;
import android.os.Looper;
import androidx.paging.m3;
import androidx.recyclerview.widget.k;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.e0;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: AsyncPagingDataDiffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000§\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0007*\u0001d\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B3\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bB)\b\u0017\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\f¢\u0006\u0004\b\n\u0010\rB3\b\u0017\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\f\u0012\b\b\u0002\u0010\t\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ\u001e\u0010\u0012\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u0019J\u001b\u0010\u001d\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\u0013\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 ¢\u0006\u0004\b!\u0010\"J\u001b\u0010%\u001a\u00020\u00112\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110#¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\u00112\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110#¢\u0006\u0004\b'\u0010&J!\u0010*\u001a\u00020\u00112\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00110(¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020\u00112\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00110(¢\u0006\u0004\b,\u0010+J#\u0010-\u001a\u00020\u00112\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00110(H\u0000¢\u0006\u0004\b-\u0010+R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00103R \u0010;\u001a\b\u0012\u0004\u0012\u000206058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R \u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR \u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000D8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020)0N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00110N8\u0006¢\u0006\f\n\u0004\bT\u0010P\u001a\u0004\bU\u0010RR(\u0010W\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0011\u0018\u00010(0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010BR&\u0010Z\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00110(0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010YR&\u0010^\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00110(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010[\u001a\u0004\b\\\u0010]R\u001b\u0010c\u001a\u00020_8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010`\u001a\u0004\ba\u0010bR\u0014\u0010f\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010eR\u0011\u0010i\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\bg\u0010h¨\u0006j"}, d2 = {"Landroidx/paging/k;", "", "T", "Landroidx/recyclerview/widget/k$f;", "diffCallback", "Landroidx/recyclerview/widget/v;", "updateCallback", "Lkotlin/coroutines/CoroutineContext;", "mainDispatcher", "workerDispatcher", "<init>", "(Landroidx/recyclerview/widget/k$f;Landroidx/recyclerview/widget/v;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlinx/coroutines/m0;", "(Landroidx/recyclerview/widget/k$f;Landroidx/recyclerview/widget/v;Lkotlinx/coroutines/m0;)V", "(Landroidx/recyclerview/widget/k$f;Landroidx/recyclerview/widget/v;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;)V", "Landroidx/paging/d3;", "pagingData", "", "D", "(Landroidx/paging/d3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/d0;", "lifecycle", "E", "(Landroidx/lifecycle/d0;Landroidx/paging/d3;)V", "B", "()V", "y", "", "index", "q", "(I)Ljava/lang/Object;", "x", "Landroidx/paging/c1;", "C", "()Landroidx/paging/c1;", "Lkotlin/Function0;", "listener", "n", "(Lkotlin/jvm/functions/Function0;)V", "A", "Lkotlin/Function1;", "Landroidx/paging/t;", "l", "(Lkotlin/jvm/functions/Function1;)V", "z", "m", "a", "Landroidx/recyclerview/widget/k$f;", "b", "Landroidx/recyclerview/widget/v;", "c", "Lkotlin/coroutines/CoroutineContext;", "d", "Lkotlinx/coroutines/flow/i0;", "", "e", "Lkotlinx/coroutines/flow/i0;", "o", "()Lkotlinx/coroutines/flow/i0;", "inGetItem", "f", "I", "lastAccessedIndex", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/paging/a4;", "g", "Ljava/util/concurrent/atomic/AtomicReference;", "previousPresenter", "Landroidx/paging/o3;", "h", "Landroidx/paging/o3;", "v", "()Landroidx/paging/o3;", "presenter", "Ljava/util/concurrent/atomic/AtomicInteger;", "i", "Ljava/util/concurrent/atomic/AtomicInteger;", "submitDataId", "Lkotlinx/coroutines/flow/i;", "j", "Lkotlinx/coroutines/flow/i;", "s", "()Lkotlinx/coroutines/flow/i;", "loadStateFlow", "k", "u", "onPagesUpdatedFlow", "parentLoadStateListener", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "childLoadStateListeners", "Lkotlin/jvm/functions/Function1;", "p", "()Lkotlin/jvm/functions/Function1;", "internalLoadStateListener", "Landroid/os/Handler;", "Lkotlin/Lazy;", "t", "()Landroid/os/Handler;", "LoadStateListenerHandler", "androidx/paging/k$a", "Landroidx/paging/k$a;", "LoadStateListenerRunnable", "r", "()I", "itemCount", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncPagingDataDiffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncPagingDataDiffer.kt\nandroidx/paging/AsyncPagingDataDiffer\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,671:1\n35#2,6:672\n230#3,5:678\n230#3,5:683\n1#4:688\n1869#5,2:689\n*S KotlinDebug\n*F\n+ 1 AsyncPagingDataDiffer.kt\nandroidx/paging/AsyncPagingDataDiffer\n*L\n518#1:672,6\n467#1:678,5\n472#1:683,5\n628#1:689,2\n*E\n"})
public final class k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final k.f<T> f60227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.recyclerview.widget.v f60228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f60229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f60230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i0<Boolean> f60231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f60232f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final AtomicReference<a4<T>> f60233g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final o3<T> f60234h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final AtomicInteger f60235i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<t> f60236j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<Unit> f60237k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final AtomicReference<Function1<t, Unit>> f60238l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final CopyOnWriteArrayList<Function1<t, Unit>> f60239m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final Function1<t, Unit> f60240n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final Lazy f60241o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final a f60242p;

    /* JADX INFO: compiled from: AsyncPagingDataDiffer.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"androidx/paging/k$a", "Ljava/lang/Runnable;", "", "run", "()V", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/paging/t;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "()Ljava/util/concurrent/atomic/AtomicReference;", "b", "(Ljava/util/concurrent/atomic/AtomicReference;)V", "loadState", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAsyncPagingDataDiffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncPagingDataDiffer.kt\nandroidx/paging/AsyncPagingDataDiffer$LoadStateListenerRunnable$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,671:1\n1#2:672\n1869#3,2:673\n*S KotlinDebug\n*F\n+ 1 AsyncPagingDataDiffer.kt\nandroidx/paging/AsyncPagingDataDiffer$LoadStateListenerRunnable$1\n*L\n647#1:673,2\n*E\n"})
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AtomicReference<t> f60243a = new AtomicReference<>(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k<T> f60244b;

        a(k<T> kVar) {
            this.f60244b = kVar;
        }

        public final AtomicReference<t> a() {
            return this.f60243a;
        }

        public final void b(AtomicReference<t> atomicReference) {
            Intrinsics.p(atomicReference, "<set-?>");
            this.f60243a = atomicReference;
        }

        @Override // java.lang.Runnable
        public void run() {
            t tVar = this.f60243a.get();
            if (tVar != null) {
                Iterator<T> it = ((k) this.f60244b).f60239m.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(tVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: AsyncPagingDataDiffer.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "isGettingItem"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.AsyncPagingDataDiffer$loadStateFlow$1$1", f = "AsyncPagingDataDiffer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ boolean f60246b;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(2, continuation);
            bVar.f60246b = ((Boolean) obj).booleanValue();
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
            Boolean bool2 = bool;
            bool2.booleanValue();
            return ((b) create(bool2, continuation)).invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f60245a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Boolean.valueOf(!this.f60246b);
        }

        public final Object j(boolean z10, Continuation<? super Boolean> continuation) {
            return ((b) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AsyncPagingDataDiffer.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/paging/k$c", "Landroidx/paging/o3;", "Landroidx/paging/m3;", "event", "", "w", "(Landroidx/paging/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends o3<T> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ k<T> f60247m;

        /* JADX INFO: compiled from: AsyncPagingDataDiffer.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.AsyncPagingDataDiffer$presenter$1", f = "AsyncPagingDataDiffer.kt", i = {0}, l = {org.objectweb.asm.w.f117726r3}, m = "presentPagingDataEvent", n = {"$this$presentPagingDataEvent_u24lambda_u240"}, s = {"L$2"}, v = 1)
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f60248a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f60249b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f60250c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            /* synthetic */ Object f60251d;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f60253f;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f60251d = obj;
                this.f60253f |= Integer.MIN_VALUE;
                return c.this.w(null, this);
            }
        }

        /* JADX INFO: compiled from: AsyncPagingDataDiffer.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/paging/z3;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/paging/z3;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.AsyncPagingDataDiffer$presenter$1$presentPagingDataEvent$2$diffResult$1", f = "AsyncPagingDataDiffer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super z3>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f60254a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m3.e<T> f60255b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ k<T> f60256c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(m3.e<T> eVar, k<T> kVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f60255b = eVar;
                this.f60256c = kVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f60255b, this.f60256c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f60254a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return b4.a(this.f60255b.b(), this.f60255b.a(), ((k) this.f60256c).f60227a);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super z3> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(k<T> kVar, CoroutineContext coroutineContext) {
            super(coroutineContext, null, 2, 0 == true ? 1 : 0);
            this.f60247m = kVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.paging.o3
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object w(m3<T> m3Var, Continuation<? super Unit> continuation) throws Throwable {
            a aVar;
            k<T> kVar;
            m3.e eVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f60253f;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f60253f = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj = aVar.f60251d;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f60253f;
            if (i11 == 0) {
                ResultKt.n(obj);
                if (m3Var instanceof m3.e) {
                    k<T> kVar2 = this.f60247m;
                    m3.e eVar2 = (m3.e) m3Var;
                    if (eVar2.b().m() == 0) {
                        if (eVar2.a().m() > 0) {
                            ((k) kVar2).f60228b.d(0, eVar2.a().m());
                        }
                    } else if (eVar2.a().m() != 0) {
                        ((k) kVar2).f60233g.set(eVar2.b());
                        try {
                            CoroutineContext coroutineContext = ((k) kVar2).f60230d;
                            b bVar = new b(eVar2, kVar2, null);
                            aVar.f60248a = m3Var;
                            aVar.f60249b = kVar2;
                            aVar.f60250c = eVar2;
                            aVar.f60253f = 1;
                            Object objH = kotlinx.coroutines.i.h(coroutineContext, bVar, aVar);
                            if (objH == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            kVar = kVar2;
                            obj = objH;
                            eVar = eVar2;
                        } catch (Throwable th) {
                            th = th;
                            kVar = kVar2;
                            ((k) kVar).f60233g.set(null);
                            throw th;
                        }
                    } else if (eVar2.b().m() > 0) {
                        ((k) kVar2).f60228b.g(0, eVar2.b().m());
                    }
                } else if (m3Var instanceof m3.d) {
                    k<T> kVar3 = this.f60247m;
                    m3.d dVar = (m3.d) m3Var;
                    int size = dVar.a().size();
                    int iMin = Math.min(dVar.c(), size);
                    int iC = dVar.c() - iMin;
                    int i12 = size - iMin;
                    if (iMin > 0) {
                        ((k) kVar3).f60228b.a(iC, iMin, null);
                    }
                    if (i12 > 0) {
                        ((k) kVar3).f60228b.d(0, i12);
                    }
                    int iB = (dVar.b() - dVar.c()) + iMin;
                    if (iB > 0) {
                        ((k) kVar3).f60228b.d(0, iB);
                    } else if (iB < 0) {
                        ((k) kVar3).f60228b.g(0, -iB);
                    }
                } else if (m3Var instanceof m3.a) {
                    k<T> kVar4 = this.f60247m;
                    m3.a aVar2 = (m3.a) m3Var;
                    int size2 = aVar2.a().size();
                    int iMin2 = Math.min(aVar2.c(), size2);
                    int iD = aVar2.d();
                    int i13 = size2 - iMin2;
                    int i14 = iD + iMin2;
                    if (iMin2 > 0) {
                        ((k) kVar4).f60228b.a(iD, iMin2, null);
                    }
                    if (i13 > 0) {
                        ((k) kVar4).f60228b.d(i14, i13);
                    }
                    int iB2 = (aVar2.b() - aVar2.c()) + iMin2;
                    int iB3 = aVar2.b() + aVar2.d() + size2;
                    if (iB2 > 0) {
                        ((k) kVar4).f60228b.d(iB3 - iB2, iB2);
                    } else if (iB2 < 0) {
                        ((k) kVar4).f60228b.g(iB3, -iB2);
                    }
                } else if (m3Var instanceof m3.c) {
                    k<T> kVar5 = this.f60247m;
                    m3.c cVar = (m3.c) m3Var;
                    int iB4 = (cVar.b() - cVar.a()) - cVar.c();
                    if (iB4 > 0) {
                        ((k) kVar5).f60228b.d(0, iB4);
                    } else if (iB4 < 0) {
                        ((k) kVar5).f60228b.g(0, -iB4);
                    }
                    int iMax = Math.max(0, cVar.c() + iB4);
                    int iB5 = cVar.b() - iMax;
                    if (iB5 > 0) {
                        ((k) kVar5).f60228b.a(iMax, iB5, null);
                    }
                } else {
                    if (!(m3Var instanceof m3.b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    k<T> kVar6 = this.f60247m;
                    m3.b bVar2 = (m3.b) m3Var;
                    int iB6 = (bVar2.b() - bVar2.a()) - bVar2.c();
                    int iB7 = bVar2.b() + bVar2.d();
                    if (iB6 > 0) {
                        ((k) kVar6).f60228b.d(iB7 - iB6, iB6);
                    } else if (iB6 < 0) {
                        ((k) kVar6).f60228b.g(iB7, -iB6);
                    }
                    int iB8 = (bVar2.b() - bVar2.c()) + (iB6 < 0 ? Math.min(bVar2.c(), -iB6) : 0);
                    if (iB8 > 0) {
                        ((k) kVar6).f60228b.a(bVar2.d(), iB8, null);
                    }
                }
                return Unit.f107790a;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar = (m3.e) aVar.f60250c;
            kVar = (k) aVar.f60249b;
            try {
                ResultKt.n(obj);
            } catch (Throwable th2) {
                th = th2;
                ((k) kVar).f60233g.set(null);
                throw th;
            }
            z3 z3Var = (z3) obj;
            ((k) kVar).f60233g.set(null);
            b4.b(eVar.b(), ((k) kVar).f60228b, eVar.a(), z3Var);
            int iC2 = b4.c(eVar.b(), z3Var, eVar.a(), ((k) kVar).f60232f);
            ((k) kVar).f60232f = iC2;
            q(iC2);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Emitters.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"R", "Lkotlinx/coroutines/flow/j;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V", "kotlinx/coroutines/flow/w$f"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.AsyncPagingDataDiffer$special$$inlined$transform$1", f = "AsyncPagingDataDiffer.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1\n*L\n1#1,40:1\n*E\n"})
    public static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super t>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f60258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f60259c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k f60260d;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1$1\n+ 2 AsyncPagingDataDiffer.kt\nandroidx/paging/AsyncPagingDataDiffer\n*L\n1#1,38:1\n519#2,6:39\n*E\n"})
        public static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j<t> f60261a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k f60262b;

            /* JADX INFO: renamed from: androidx.paging.k$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.AsyncPagingDataDiffer$special$$inlined$transform$1$1", f = "AsyncPagingDataDiffer.kt", i = {0, 0, 1, 1}, l = {40, 41, 43}, m = "emit", n = {"it", "$this$loadStateFlow_u24lambda_u240", "it", "$this$loadStateFlow_u24lambda_u240"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
            public static final class C0513a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f60263a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f60264b;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                Object f60266d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f60267e;

                public C0513a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f60263a = obj;
                    this.f60264b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.j jVar, k kVar) {
                this.f60262b = kVar;
                this.f60261a = jVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x008c, code lost:
            
                if (kotlinx.coroutines.flow.k.x0(r9, r4, r0) == r1) goto L30;
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x009b, code lost:
            
                if (r9.emit(r8, r0) != r1) goto L31;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t10, Continuation<? super Unit> continuation) {
                C0513a c0513a;
                kotlinx.coroutines.flow.j<t> jVar;
                t tVar;
                t tVar2;
                kotlinx.coroutines.flow.j<t> jVar2;
                if (continuation instanceof C0513a) {
                    c0513a = (C0513a) continuation;
                    int i10 = c0513a.f60264b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0513a.f60264b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0513a = new C0513a(continuation);
                    }
                }
                Object obj = c0513a.f60263a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0513a.f60264b;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    jVar = this.f60261a;
                    tVar = (t) t10;
                    if (this.f60262b.o().getValue().booleanValue()) {
                        c0513a.f60266d = tVar;
                        c0513a.f60267e = jVar;
                        c0513a.f60264b = 1;
                        if (kotlinx.coroutines.c4.a(c0513a) != coroutineSingletons) {
                            tVar2 = tVar;
                            jVar2 = jVar;
                        }
                    } else {
                        c0513a.f60266d = null;
                        c0513a.f60267e = null;
                        c0513a.f60264b = 3;
                    }
                    return coroutineSingletons;
                }
                if (i11 == 1) {
                    jVar2 = (kotlinx.coroutines.flow.j) c0513a.f60267e;
                    tVar2 = (t) c0513a.f60266d;
                    ResultKt.n(obj);
                } else {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        return Unit.f107790a;
                    }
                    jVar2 = (kotlinx.coroutines.flow.j) c0513a.f60267e;
                    tVar2 = (t) c0513a.f60266d;
                    ResultKt.n(obj);
                    jVar = jVar2;
                    tVar = tVar2;
                    c0513a.f60266d = null;
                    c0513a.f60267e = null;
                    c0513a.f60264b = 3;
                }
                kotlinx.coroutines.flow.i0<Boolean> i0VarO = this.f60262b.o();
                b bVar = new b(2, null);
                c0513a.f60266d = tVar2;
                c0513a.f60267e = jVar2;
                c0513a.f60264b = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(kotlinx.coroutines.flow.i iVar, Continuation continuation, k kVar) {
            super(2, continuation);
            this.f60259c = iVar;
            this.f60260d = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f60259c, continuation, this.f60260d);
            dVar.f60258b = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60257a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.j jVar = (kotlinx.coroutines.flow.j) this.f60258b;
                kotlinx.coroutines.flow.i iVar = this.f60259c;
                a aVar = new a(jVar, this.f60260d);
                this.f60257a = 1;
                if (iVar.collect(aVar, this) == coroutineSingletons) {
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

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.j<? super t> jVar, Continuation<? super Unit> continuation) {
            return ((d) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AsyncPagingDataDiffer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.AsyncPagingDataDiffer$submitData$2", f = "AsyncPagingDataDiffer.kt", i = {}, l = {HttpStatus.SC_EXPECTATION_FAILED}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k<T> f60269b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f60270c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d3<T> f60271d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(k<T> kVar, int i10, d3<T> d3Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f60269b = kVar;
            this.f60270c = i10;
            this.f60271d = d3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f60269b, this.f60270c, this.f60271d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f60268a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (((k) this.f60269b).f60235i.get() == this.f60270c) {
                    o3<T> o3VarV = this.f60269b.v();
                    d3<T> d3Var = this.f60271d;
                    this.f60268a = 1;
                    if (o3VarV.p(d3Var, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public k(@qd.l k.f<T> diffCallback, @qd.l androidx.recyclerview.widget.v updateCallback) {
        this(diffCallback, updateCallback, (CoroutineContext) null, (CoroutineContext) null, 12, (DefaultConstructorMarker) null);
        Intrinsics.p(diffCallback, "diffCallback");
        Intrinsics.p(updateCallback, "updateCallback");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler c() {
        return new Handler(Looper.getMainLooper());
    }

    private final Handler t() {
        return (Handler) this.f60241o.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(k kVar, t loadState) {
        Intrinsics.p(loadState, "loadState");
        if (kVar.f60231e.getValue().booleanValue()) {
            Handler handlerT = kVar.t();
            handlerT.removeCallbacks(kVar.f60242p);
            kVar.f60242p.a().set(loadState);
            handlerT.post(kVar.f60242p);
        } else {
            Iterator<T> it = kVar.f60239m.iterator();
            while (it.hasNext()) {
                ((Function1) it.next()).invoke(loadState);
            }
        }
        return Unit.f107790a;
    }

    public final void A(@qd.l Function0<Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60234h.z(listener);
    }

    public final void B() {
        this.f60234h.A();
    }

    @qd.l
    public final c1<T> C() {
        a4<T> a4Var = this.f60233g.get();
        return a4Var != null ? l.f(a4Var) : this.f60234h.C();
    }

    @qd.m
    public final Object D(@qd.l d3<T> d3Var, @qd.l Continuation<? super Unit> continuation) {
        this.f60235i.incrementAndGet();
        Object objP = this.f60234h.p(d3Var, continuation);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : Unit.f107790a;
    }

    public final void E(@qd.l androidx.lifecycle.d0 lifecycle, @qd.l d3<T> pagingData) {
        Intrinsics.p(lifecycle, "lifecycle");
        Intrinsics.p(pagingData, "pagingData");
        kotlinx.coroutines.k.f(androidx.lifecycle.m0.a(lifecycle), null, null, new e(this, this.f60235i.incrementAndGet(), pagingData, null), 3, null);
    }

    public final void l(@qd.l Function1<? super t, Unit> listener) {
        Intrinsics.p(listener, "listener");
        if (this.f60238l.get() == null) {
            m(this.f60240n);
        }
        this.f60239m.add(listener);
    }

    public final void m(@qd.l Function1<? super t, Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60238l.set(listener);
        this.f60234h.n(listener);
    }

    public final void n(@qd.l Function0<Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60234h.o(listener);
    }

    @qd.l
    public final kotlinx.coroutines.flow.i0<Boolean> o() {
        return this.f60231e;
    }

    @qd.l
    public final Function1<t, Unit> p() {
        return this.f60240n;
    }

    @qd.m
    @androidx.annotation.l0
    public final T q(@androidx.annotation.g0(from = 0) int i10) {
        Boolean value;
        Boolean value2;
        Boolean value3;
        try {
            kotlinx.coroutines.flow.i0<Boolean> i0Var = this.f60231e;
            do {
                value2 = i0Var.getValue();
                value2.getClass();
            } while (!i0Var.compareAndSet(value2, Boolean.TRUE));
            this.f60232f = i10;
            a4<T> a4Var = this.f60233g.get();
            T tQ = a4Var != null ? (T) l.d(a4Var, i10) : this.f60234h.q(i10);
            kotlinx.coroutines.flow.i0<Boolean> i0Var2 = this.f60231e;
            do {
                value3 = i0Var2.getValue();
                value3.getClass();
            } while (!i0Var2.compareAndSet(value3, Boolean.FALSE));
            return tQ;
        } catch (Throwable th) {
            kotlinx.coroutines.flow.i0<Boolean> i0Var3 = this.f60231e;
            do {
                value = i0Var3.getValue();
                value.getClass();
            } while (!i0Var3.compareAndSet(value, Boolean.FALSE));
            throw th;
        }
    }

    public final int r() {
        a4<T> a4Var = this.f60233g.get();
        return a4Var != null ? a4Var.m() : this.f60234h.t();
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<t> s() {
        return this.f60236j;
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<Unit> u() {
        return this.f60237k;
    }

    @qd.l
    public final o3<T> v() {
        return this.f60234h;
    }

    @qd.m
    @androidx.annotation.l0
    public final T x(@androidx.annotation.g0(from = 0) int i10) {
        a4<T> a4Var = this.f60233g.get();
        return a4Var != null ? (T) l.b(a4Var, i10) : this.f60234h.u(i10);
    }

    public final void y() {
        this.f60234h.x();
    }

    public final void z(@qd.l Function1<? super t, Unit> listener) {
        Function1<t, Unit> function1;
        Intrinsics.p(listener, "listener");
        this.f60239m.remove(listener);
        if (!this.f60239m.isEmpty() || (function1 = this.f60238l.get()) == null) {
            return;
        }
        this.f60234h.y(function1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public k(@qd.l k.f<T> diffCallback, @qd.l androidx.recyclerview.widget.v updateCallback, @qd.l CoroutineContext mainDispatcher) {
        this(diffCallback, updateCallback, mainDispatcher, (CoroutineContext) null, 8, (DefaultConstructorMarker) null);
        Intrinsics.p(diffCallback, "diffCallback");
        Intrinsics.p(updateCallback, "updateCallback");
        Intrinsics.p(mainDispatcher, "mainDispatcher");
    }

    @JvmOverloads
    public k(@qd.l k.f<T> diffCallback, @qd.l androidx.recyclerview.widget.v updateCallback, @qd.l CoroutineContext mainDispatcher, @qd.l CoroutineContext workerDispatcher) {
        Intrinsics.p(diffCallback, "diffCallback");
        Intrinsics.p(updateCallback, "updateCallback");
        Intrinsics.p(mainDispatcher, "mainDispatcher");
        Intrinsics.p(workerDispatcher, "workerDispatcher");
        this.f60227a = diffCallback;
        this.f60228b = updateCallback;
        this.f60229c = mainDispatcher;
        this.f60230d = workerDispatcher;
        this.f60231e = kotlinx.coroutines.flow.z0.a(Boolean.FALSE);
        this.f60233g = new AtomicReference<>(null);
        c cVar = new c(this, mainDispatcher);
        this.f60234h = cVar;
        this.f60235i = new AtomicInteger(0);
        this.f60236j = kotlinx.coroutines.flow.k.N0(kotlinx.coroutines.flow.k.I0(new d(kotlinx.coroutines.flow.p.d(new e0.g(cVar.r()), -1, null, 2, null), null, this)), kotlinx.coroutines.j1.e());
        this.f60237k = cVar.s();
        this.f60238l = new AtomicReference<>(null);
        this.f60239m = new CopyOnWriteArrayList<>();
        this.f60240n = new Function1() { // from class: androidx.paging.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return k.w(this.f60194a, (t) obj);
            }
        };
        this.f60241o = LazyKt.c(new j());
        this.f60242p = new a(this);
    }

    public /* synthetic */ k(k.f fVar, androidx.recyclerview.widget.v vVar, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, vVar, (i10 & 4) != 0 ? kotlinx.coroutines.j1.e() : coroutineContext, (i10 & 8) != 0 ? kotlinx.coroutines.j1.a() : coroutineContext2);
    }

    public /* synthetic */ k(k.f fVar, androidx.recyclerview.widget.v vVar, kotlinx.coroutines.m0 m0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, vVar, (i10 & 4) != 0 ? kotlinx.coroutines.j1.e() : m0Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Superseded by constructors which accept CoroutineContext")
    public /* synthetic */ k(k.f diffCallback, androidx.recyclerview.widget.v updateCallback, kotlinx.coroutines.m0 mainDispatcher) {
        this(diffCallback, updateCallback, (CoroutineContext) mainDispatcher, (CoroutineContext) kotlinx.coroutines.j1.a());
        Intrinsics.p(diffCallback, "diffCallback");
        Intrinsics.p(updateCallback, "updateCallback");
        Intrinsics.p(mainDispatcher, "mainDispatcher");
    }

    public /* synthetic */ k(k.f fVar, androidx.recyclerview.widget.v vVar, kotlinx.coroutines.m0 m0Var, kotlinx.coroutines.m0 m0Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, vVar, (i10 & 4) != 0 ? kotlinx.coroutines.j1.e() : m0Var, (i10 & 8) != 0 ? kotlinx.coroutines.j1.a() : m0Var2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Superseded by constructors which accept CoroutineContext")
    public /* synthetic */ k(k.f diffCallback, androidx.recyclerview.widget.v updateCallback, kotlinx.coroutines.m0 mainDispatcher, kotlinx.coroutines.m0 workerDispatcher) {
        this(diffCallback, updateCallback, (CoroutineContext) mainDispatcher, (CoroutineContext) workerDispatcher);
        Intrinsics.p(diffCallback, "diffCallback");
        Intrinsics.p(updateCallback, "updateCallback");
        Intrinsics.p(mainDispatcher, "mainDispatcher");
        Intrinsics.p(workerDispatcher, "workerDispatcher");
    }
}