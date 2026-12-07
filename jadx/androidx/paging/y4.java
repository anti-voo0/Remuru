package androidx.paging;

import androidx.paging.b2;
import androidx.paging.o1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: Separators.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00028\u00002\u00020\u0001B]\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012L\u0010\f\u001aH\b\u0001\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00020\u000f\"\b\b\u0002\u0010\u0003*\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017*\b\u0012\u0004\u0012\u00028\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001b\u001a\u00020\u001a\"\b\b\u0002\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001d\u001a\u00020\u001a\"\b\b\u0002\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001cJ$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0017H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010 ¢\u0006\u0004\b!\u0010\"J$\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010#H\u0086@¢\u0006\u0004\b$\u0010%J$\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010&H\u0086@¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R]\u0010\f\u001aH\b\u0001\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00018\u0001¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010-\u001a\u0004\b.\u0010/R#\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000f008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\"\u0010;\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b1\u00108\"\u0004\b9\u0010:R\"\u0010>\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u00107\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R\u0017\u0010D\u001a\u00020?8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR$\u0010K\u001a\u0004\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bF\u0010H\"\u0004\bI\u0010JR\"\u0010R\u001a\u00020L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010U\u001a\u00020L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010M\u001a\u0004\bS\u0010O\"\u0004\bT\u0010QR\"\u0010W\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u00107\u001a\u0004\b6\u00108\"\u0004\bV\u0010:R\"\u0010Y\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u00107\u001a\u0004\b@\u00108\"\u0004\bX\u0010:¨\u0006Z"}, d2 = {"Landroidx/paging/y4;", "", "R", "T", "Landroidx/paging/g5;", "terminalSeparatorType", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "before", "after", "Lkotlin/coroutines/Continuation;", "generator", "<init>", "(Landroidx/paging/g5;Lkotlin/jvm/functions/Function3;)V", "Landroidx/paging/h5;", "originalPage", "C", "(Landroidx/paging/h5;)Landroidx/paging/h5;", "Landroidx/paging/b2;", "event", "p", "(Landroidx/paging/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/b2$b;", "b", "(Landroidx/paging/b2$b;)Landroidx/paging/b2$b;", "", "B", "(Landroidx/paging/b2$b;Landroidx/paging/g5;)Z", "A", "q", "(Landroidx/paging/b2$b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/b2$a;", "n", "(Landroidx/paging/b2$a;)Landroidx/paging/b2$a;", "Landroidx/paging/b2$c;", "r", "(Landroidx/paging/b2$c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/b2$d;", "s", "(Landroidx/paging/b2$d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/paging/g5;", "m", "()Landroidx/paging/g5;", "Lkotlin/jvm/functions/Function3;", "e", "()Lkotlin/jvm/functions/Function3;", "", "c", "Ljava/util/List;", "h", "()Ljava/util/List;", "pageStash", "d", "Z", "()Z", "t", "(Z)V", "endTerminalSeparatorDeferred", "l", "z", "startTerminalSeparatorDeferred", "Landroidx/paging/z1;", "f", "Landroidx/paging/z1;", "k", "()Landroidx/paging/z1;", "sourceStates", "Landroidx/paging/q1;", "g", "Landroidx/paging/q1;", "()Landroidx/paging/q1;", "w", "(Landroidx/paging/q1;)V", "mediatorStates", "", "I", "j", "()I", "y", "(I)V", "placeholdersBefore", "i", "x", "placeholdersAfter", "u", "footerAdded", "v", "headerAdded", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSeparators.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Separators.kt\nandroidx/paging/SeparatorState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 PageEvent.kt\nandroidx/paging/PageEvent$Insert\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,619:1\n1#2:620\n1740#3,3:621\n2783#3,7:632\n128#4,8:624\n128#4,8:639\n12667#5,2:647\n*S KotlinDebug\n*F\n+ 1 Separators.kt\nandroidx/paging/SeparatorState\n*L\n267#1:621,3\n409#1:632,7\n318#1:624,8\n488#1:639,8\n513#1:647,2\n*E\n"})
final class y4<R, T extends R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final g5 f60857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function3<T, T, Continuation<? super R>, Object> f60858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<h5<T>> f60859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f60860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f60861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final z1 f60862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private q1 f60863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f60864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f60865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f60866j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f60867k;

    /* JADX INFO: compiled from: Separators.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60868a;

        static {
            int[] iArr = new int[g5.values().length];
            try {
                iArr[g5.FULLY_COMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g5.SOURCE_COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f60868a = iArr;
        }
    }

    /* JADX INFO: compiled from: Separators.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.SeparatorState", f = "Separators.kt", i = {}, l = {217, 219, 220}, m = "onEvent", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f60869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y4<R, T> f60870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f60871c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(y4<R, T> y4Var, Continuation<? super b> continuation) {
            super(continuation);
            this.f60870b = y4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f60869a = obj;
            this.f60871c |= Integer.MIN_VALUE;
            return this.f60870b.p(null, this);
        }
    }

    /* JADX INFO: compiled from: Separators.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.SeparatorState", f = "Separators.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9}, l = {310, 373, 385, 391, 403, HttpStatus.SC_PRECONDITION_FAILED, 437, 446, 460, 471}, m = "onInsert", n = {"event", "event", "outList", "stashOutList", "firstNonEmptyPage", "firstNonEmptyPageIndex", "lastNonEmptyPage", "lastNonEmptyPageIndex", "pageAfter", "eventTerminatesEnd", "eventEmpty", "event", "outList", "stashOutList", "firstNonEmptyPage", "firstNonEmptyPageIndex", "lastNonEmptyPage", "lastNonEmptyPageIndex", "eventTerminatesEnd", "eventEmpty", "pageIndex", "event", "outList", "stashOutList", "firstNonEmptyPage", "firstNonEmptyPageIndex", "lastNonEmptyPage", "lastNonEmptyPageIndex", "lastStash", "eventTerminatesEnd", "eventEmpty", "event", "outList", "stashOutList", "firstNonEmptyPageIndex", "lastNonEmptyPage", "lastNonEmptyPageIndex", "eventTerminatesEnd", "eventEmpty", "event", "outList", "stashOutList", "lastNonEmptyPage", "lastNonEmptyPageIndex", "iterator$iv", "page", "pageBefore", "eventTerminatesEnd", "eventEmpty", "event", "outList", "stashOutList", "lastNonEmptyPage", "lastNonEmptyPageIndex", "iterator$iv", "page", "pageBefore", "eventTerminatesEnd", "eventEmpty", "event", "outList", "stashOutList", "lastNonEmptyPage", "lastNonEmptyPageIndex", "pageAfter", "eventTerminatesEnd", "eventEmpty", "event", "outList", "stashOutList", "lastNonEmptyPage", "eventTerminatesEnd", "eventEmpty", "pageIndex", "event", "outList", "stashOutList", "pageBefore"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60872a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f60873b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f60874c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f60875d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f60876e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f60877f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f60878g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f60879h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f60880i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f60881j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f60882k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f60883l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f60884m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f60885n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ y4<R, T> f60886o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f60887p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(y4<R, T> y4Var, Continuation<? super c> continuation) {
            super(continuation);
            this.f60886o = y4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f60885n = obj;
            this.f60887p |= Integer.MIN_VALUE;
            return this.f60886o.q(null, this);
        }
    }

    /* JADX INFO: compiled from: Separators.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.SeparatorState", f = "Separators.kt", i = {0, 0, 0, 0}, l = {575}, m = "onStaticList", n = {"event", "data", "item", "i"}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f60888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f60889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f60890c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f60891d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f60892e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f60893f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ y4<R, T> f60894g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f60895h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(y4<R, T> y4Var, Continuation<? super d> continuation) {
            super(continuation);
            this.f60894g = y4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f60893f = obj;
            this.f60895h |= Integer.MIN_VALUE;
            return this.f60894g.s(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y4(@qd.l g5 terminalSeparatorType, @qd.l Function3<? super T, ? super T, ? super Continuation<? super R>, ? extends Object> generator) {
        Intrinsics.p(terminalSeparatorType, "terminalSeparatorType");
        Intrinsics.p(generator, "generator");
        this.f60857a = terminalSeparatorType;
        this.f60858b = generator;
        this.f60859c = new ArrayList();
        this.f60862f = new z1();
    }

    private final <T> h5<T> C(h5<T> h5Var) {
        int[] iArrJ = h5Var.j();
        List listQ = CollectionsKt.Q(CollectionsKt.G2(h5Var.g()), CollectionsKt.u3(h5Var.g()));
        int i10 = h5Var.i();
        List listH = h5Var.h();
        Integer numValueOf = Integer.valueOf(listH != null ? ((Number) CollectionsKt.G2(listH)).intValue() : 0);
        List listH2 = h5Var.h();
        return new h5<>(iArrJ, listQ, i10, CollectionsKt.Q(numValueOf, Integer.valueOf(listH2 != null ? ((Number) CollectionsKt.u3(listH2)).intValue() : CollectionsKt.L(h5Var.g()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(IntRange intRange, h5 stash) {
        Intrinsics.p(stash, "stash");
        for (int i10 : stash.j()) {
            if (intRange.q(i10)) {
                return true;
            }
        }
        return false;
    }

    public final <T> boolean A(@qd.l b2.b<T> bVar, @qd.l g5 terminalSeparatorType) {
        o1 o1VarI;
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(terminalSeparatorType, "terminalSeparatorType");
        if (bVar.o() == r1.PREPEND) {
            return this.f60860d;
        }
        int i10 = a.f60868a[terminalSeparatorType.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return bVar.t().i().a();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!bVar.t().i().a()) {
            return false;
        }
        q1 q1VarP = bVar.p();
        return q1VarP == null || (o1VarI = q1VarP.i()) == null || o1VarI.a();
    }

    public final <T> boolean B(@qd.l b2.b<T> bVar, @qd.l g5 terminalSeparatorType) {
        o1 o1VarJ;
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(terminalSeparatorType, "terminalSeparatorType");
        if (bVar.o() == r1.APPEND) {
            return this.f60861e;
        }
        int i10 = a.f60868a[terminalSeparatorType.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return bVar.t().j().a();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!bVar.t().j().a()) {
            return false;
        }
        q1 q1VarP = bVar.p();
        return q1VarP == null || (o1VarJ = q1VarP.j()) == null || o1VarJ.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final b2.b<R> b(@qd.l b2.b<T> bVar) {
        Intrinsics.p(bVar, "<this>");
        return bVar;
    }

    public final boolean c() {
        return this.f60860d;
    }

    public final boolean d() {
        return this.f60866j;
    }

    @qd.l
    public final Function3<T, T, Continuation<? super R>, Object> e() {
        return this.f60858b;
    }

    public final boolean f() {
        return this.f60867k;
    }

    @qd.m
    public final q1 g() {
        return this.f60863g;
    }

    @qd.l
    public final List<h5<T>> h() {
        return this.f60859c;
    }

    public final int i() {
        return this.f60865i;
    }

    public final int j() {
        return this.f60864h;
    }

    @qd.l
    public final z1 k() {
        return this.f60862f;
    }

    public final boolean l() {
        return this.f60861e;
    }

    @qd.l
    public final g5 m() {
        return this.f60857a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final b2.a<R> n(@qd.l b2.a<T> event) {
        Intrinsics.p(event, "event");
        z1 z1Var = this.f60862f;
        r1 r1VarM = event.m();
        o1.c.f60530b.getClass();
        z1Var.f(r1VarM, o1.c.c());
        r1 r1VarM2 = event.m();
        r1 r1Var = r1.PREPEND;
        if (r1VarM2 == r1Var) {
            this.f60864h = event.q();
            this.f60867k = false;
        } else if (event.m() == r1.APPEND) {
            this.f60865i = event.q();
            this.f60866j = false;
        }
        if (this.f60859c.isEmpty()) {
            if (event.m() == r1Var) {
                this.f60861e = false;
            } else {
                this.f60860d = false;
            }
        }
        final IntRange intRange = new IntRange(event.o(), event.n(), 1);
        CollectionsKt.N0(this.f60859c, new Function1() { // from class: androidx.paging.x4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(y4.o(intRange, (h5) obj));
            }
        });
        return event;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        if (r8 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
    
        if (r8 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007b, code lost:
    
        if (r8 == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(@qd.l b2<T> b2Var, @qd.l Continuation<? super b2<R>> continuation) {
        b bVar;
        Object obj;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f60871c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f60871c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, continuation);
            }
        }
        Object objS = bVar.f60869a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f60871c;
        if (i11 == 0) {
            ResultKt.n(objS);
            if (b2Var instanceof b2.b) {
                bVar.f60871c = 1;
                objS = q((b2.b) b2Var, bVar);
            } else if (b2Var instanceof b2.a) {
                obj = (b2.a) b2Var;
                n(obj);
            } else if (b2Var instanceof b2.c) {
                bVar.f60871c = 2;
                objS = r((b2.c) b2Var, bVar);
            } else {
                if (!(b2Var instanceof b2.d)) {
                    throw new NoWhenBranchMatchedException();
                }
                bVar.f60871c = 3;
                objS = s((b2.d) b2Var, bVar);
            }
            return coroutineSingletons;
        }
        if (i11 == 1) {
            ResultKt.n(objS);
            obj = (b2) objS;
        } else if (i11 == 2) {
            ResultKt.n(objS);
            obj = (b2) objS;
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objS);
            obj = (b2) objS;
        }
        if (this.f60860d && !this.f60859c.isEmpty()) {
            throw new IllegalStateException("deferred endTerm, page stash should be empty");
        }
        if (!this.f60861e || this.f60859c.isEmpty()) {
            return obj;
        }
        throw new IllegalStateException("deferred startTerm, page stash should be empty");
    }

    /* JADX WARN: Code restructure failed: missing block: B:199:0x0676, code lost:
    
        if (r2 == r4) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0289, code lost:
    
        if (r2 == r4) goto L233;
     */
    /* JADX WARN: Path cross not found for [B:31:0x01e5, B:30:0x01e3], limit reached: 243 */
    /* JADX WARN: Path cross not found for [B:60:0x025b, B:95:0x02d8], limit reached: 243 */
    /* JADX WARN: Path cross not found for [B:95:0x02d8, B:60:0x025b], limit reached: 243 */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02f4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:133:0x041a -> B:134:0x0420). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:189:0x060c -> B:190:0x060d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:214:0x06ee -> B:215:0x06ef). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(@qd.l b2.b<T> bVar, @qd.l Continuation<? super b2.b<R>> continuation) {
        c cVar;
        boolean zA;
        int i10;
        ArrayList arrayList;
        ArrayList arrayList2;
        h5<T> h5Var;
        Integer num;
        h5 h5Var2;
        Integer num2;
        b2.b<T> bVar2;
        h5<T> h5Var3;
        int i11;
        ArrayList arrayList3;
        h5<T> h5Var4;
        ArrayList arrayList4;
        Object obj;
        h5<T> h5Var5;
        boolean z10;
        List list;
        Integer num3;
        h5 h5Var6;
        boolean z11;
        boolean z12;
        c cVar2;
        ArrayList arrayList5;
        int iIntValue;
        h5<T> h5Var7;
        Integer num4;
        Integer num5;
        h5 h5Var8;
        boolean z13;
        ArrayList arrayList6;
        int i12;
        Integer num6;
        int i13;
        h5<T> h5Var9;
        ArrayList arrayList7;
        ArrayList arrayList8;
        Object obj2;
        h5 h5Var10;
        h5<T> h5Var11;
        ArrayList arrayList9;
        h5 h5Var12;
        Integer num7;
        boolean z14;
        ArrayList arrayList10;
        h5<T> h5Var13;
        h5 h5Var14;
        ArrayList arrayList11;
        b2.b<T> bVar3;
        Integer num8;
        ArrayList arrayList12;
        Iterator it;
        Object next;
        Integer num9;
        ArrayList arrayList13;
        h5 h5Var15;
        Iterator it2;
        h5<T> h5Var16;
        h5<T> h5Var17;
        b2.b<T> bVar4;
        Object obj3;
        boolean z15;
        ArrayList arrayList14;
        ArrayList arrayList15;
        Integer num10;
        h5 h5Var18;
        Iterator it3;
        ArrayList arrayList16;
        h5 h5Var19;
        Integer num11;
        Iterator it4;
        h5<T> h5Var20;
        h5<T> h5Var21;
        ArrayList arrayList17;
        b2.b<T> bVar5;
        ArrayList arrayList18;
        r1 r1Var;
        int i14;
        int iIntValue2;
        h5 h5Var22;
        h5 h5Var23;
        b2.b<T> bVar6;
        int iIntValue3;
        int iL;
        boolean z16;
        int i15;
        ArrayList arrayList19;
        b2.b<T> bVar7;
        int i16;
        int i17;
        ArrayList arrayList20;
        h5 h5Var24;
        h5 h5Var25;
        List list2;
        h5 h5Var26;
        ArrayList arrayList21;
        ArrayList arrayList22;
        b2.b<T> bVar8 = bVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i18 = cVar.f60887p;
            if ((i18 & Integer.MIN_VALUE) != 0) {
                cVar.f60887p = i18 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, continuation);
            }
        }
        Object objR = cVar.f60885n;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (cVar.f60887p) {
            case 0:
                ResultKt.n(objR);
                boolean zB = B(bVar8, this.f60857a);
                zA = A(bVar8, this.f60857a);
                List listQ = bVar8.q();
                if (!(listQ instanceof Collection) || !listQ.isEmpty()) {
                    Iterator it5 = listQ.iterator();
                    while (it5.hasNext()) {
                        if (!((h5) it5.next()).g().isEmpty()) {
                            i10 = 0;
                            if (!this.f60867k && bVar8.o() == r1.PREPEND && i10 == 0) {
                                throw new IllegalArgumentException("Additional prepend event after prepend state is done");
                            }
                            if (!this.f60866j && bVar8.o() == r1.APPEND && i10 == 0) {
                                throw new IllegalArgumentException("Additional append event after append state is done");
                            }
                            this.f60862f.e(bVar8.t());
                            this.f60863g = bVar8.p();
                            if (bVar8.o() != r1.APPEND) {
                                this.f60864h = bVar8.s();
                            }
                            if (bVar8.o() != r1.PREPEND) {
                                this.f60865i = bVar8.r();
                            }
                            if (i10 != 0) {
                                if (!zB && !zA) {
                                    return bVar8;
                                }
                                if (this.f60867k && this.f60866j) {
                                    return bVar8;
                                }
                                if (this.f60859c.isEmpty()) {
                                    if (!zB || !zA || this.f60867k || this.f60866j) {
                                        if (!zA || this.f60866j) {
                                            z11 = true;
                                        } else {
                                            z11 = true;
                                            this.f60860d = true;
                                        }
                                        if (zB && !this.f60867k) {
                                            this.f60861e = z11;
                                        }
                                        return bVar8;
                                    }
                                    Function3<T, T, Continuation<? super R>, Object> function3 = this.f60858b;
                                    cVar.f60872a = bVar8;
                                    z12 = true;
                                    cVar.f60887p = 1;
                                    objR = function3.r(null, null, cVar);
                                    break;
                                }
                                return coroutineSingletons;
                            }
                            arrayList = new ArrayList(bVar8.q().size());
                            arrayList2 = new ArrayList(bVar8.q().size());
                            if (i10 != 0) {
                                int i19 = 0;
                                while (i19 < CollectionsKt.L(bVar8.q()) && ((h5) bVar8.q().get(i19)).g().isEmpty()) {
                                    i19++;
                                }
                                num = new Integer(i19);
                                h5Var = (h5) bVar8.q().get(i19);
                                int iL2 = CollectionsKt.L(bVar8.q());
                                while (iL2 > 0 && ((h5) bVar8.q().get(iL2)).g().isEmpty()) {
                                    iL2--;
                                }
                                num2 = new Integer(iL2);
                                h5Var2 = (h5) bVar8.q().get(iL2);
                            } else {
                                h5Var = null;
                                num = null;
                                h5Var2 = null;
                                num2 = null;
                            }
                            if (!zB && !this.f60867k) {
                                this.f60867k = true;
                                if (i10 != 0) {
                                    h5Var3 = (h5) CollectionsKt.G2(this.f60859c);
                                } else {
                                    Intrinsics.m(h5Var);
                                    h5Var3 = h5Var;
                                }
                                Function3<T, T, Continuation<? super R>, Object> function32 = this.f60858b;
                                Object objG2 = CollectionsKt.G2(h5Var3.g());
                                cVar.f60872a = bVar8;
                                cVar.f60873b = arrayList;
                                cVar.f60874c = arrayList2;
                                cVar.f60875d = h5Var;
                                cVar.f60876e = num;
                                cVar.f60877f = h5Var2;
                                cVar.f60878g = num2;
                                cVar.f60879h = h5Var3;
                                cVar.f60880i = arrayList;
                                cVar.f60881j = zA;
                                cVar.f60882k = i10;
                                cVar.f60887p = 2;
                                Object objR2 = function32.r(null, (T) objG2, cVar);
                                if (objR2 != coroutineSingletons) {
                                    bVar2 = bVar8;
                                    i11 = i10;
                                    arrayList3 = arrayList;
                                    h5Var4 = h5Var;
                                    arrayList4 = arrayList2;
                                    obj = objR2;
                                    h5Var5 = h5Var3;
                                    z10 = zA;
                                    list = arrayList3;
                                    num3 = num;
                                    h5Var6 = h5Var2;
                                    int i20 = h5Var5.i();
                                    List listH = h5Var5.h();
                                    z4.a(list, obj, null, h5Var5, i20, listH == null ? ((Number) CollectionsKt.G2(listH)).intValue() : 0);
                                    i10 = i11;
                                    zA = z10;
                                    h5Var2 = h5Var6;
                                    num = num3;
                                    h5Var = h5Var4;
                                    arrayList2 = arrayList4;
                                    arrayList = arrayList3;
                                    if (i10 == 0) {
                                    }
                                }
                                return coroutineSingletons;
                            }
                            bVar2 = bVar8;
                            if (i10 == 0) {
                                cVar2 = cVar;
                                arrayList5 = arrayList;
                                bVar6 = bVar2;
                                if (zA) {
                                }
                                ArrayList arrayList23 = arrayList5;
                                this.f60860d = false;
                                this.f60861e = false;
                                if (bVar6.o() != r1.APPEND) {
                                }
                                return new b2.b(bVar6.o(), arrayList23, bVar6.s(), bVar6.r(), bVar6.t(), bVar6.p(), null);
                            }
                            Intrinsics.m(num);
                            iIntValue = num.intValue();
                            Integer num12 = num2;
                            h5Var7 = h5Var;
                            num4 = num12;
                            h5 h5Var27 = h5Var2;
                            num5 = num;
                            h5Var8 = h5Var27;
                            z13 = zA;
                            arrayList6 = arrayList;
                            i12 = 0;
                            if (i12 < iIntValue) {
                                h5 h5Var28 = (h5) bVar2.q().get(i12);
                                Function3<T, T, Continuation<? super R>, Object> function33 = this.f60858b;
                                cVar.f60872a = bVar2;
                                cVar.f60873b = arrayList6;
                                cVar.f60874c = arrayList2;
                                cVar.f60875d = h5Var7;
                                cVar.f60876e = num5;
                                cVar.f60877f = h5Var8;
                                cVar.f60878g = num4;
                                cVar.f60879h = arrayList6;
                                num7 = num4;
                                cVar.f60880i = null;
                                cVar.f60881j = z13;
                                cVar.f60882k = i10;
                                cVar.f60883l = i12;
                                cVar.f60884m = iIntValue;
                                cVar.f60887p = 3;
                                Object objD = z4.d(h5Var28, function33, cVar);
                                if (objD != coroutineSingletons) {
                                    z14 = z13;
                                    objR = objD;
                                    arrayList10 = arrayList6;
                                    h5Var13 = h5Var7;
                                    h5Var14 = h5Var8;
                                    arrayList11 = arrayList10;
                                    arrayList11.add(objR);
                                    i12++;
                                    z13 = z14;
                                    h5Var8 = h5Var14;
                                    h5Var7 = h5Var13;
                                    arrayList6 = arrayList10;
                                    num4 = num7;
                                    if (i12 < iIntValue) {
                                        Integer num13 = num4;
                                        if (bVar2.o() != r1.APPEND || this.f60859c.isEmpty()) {
                                            num6 = num13;
                                            zA = z13;
                                            i13 = i10;
                                            h5Var9 = h5Var7;
                                            arrayList7 = arrayList2;
                                            arrayList8 = arrayList6;
                                            bVar3 = bVar2;
                                            num8 = num6;
                                            Intrinsics.m(h5Var9);
                                            arrayList7.add(C(h5Var9));
                                            Function3<T, T, Continuation<? super R>, Object> function34 = this.f60858b;
                                            cVar.f60872a = bVar3;
                                            cVar.f60873b = arrayList8;
                                            cVar.f60874c = arrayList7;
                                            cVar.f60875d = num5;
                                            cVar.f60876e = h5Var8;
                                            cVar.f60877f = num8;
                                            cVar.f60878g = arrayList8;
                                            cVar.f60879h = null;
                                            cVar.f60880i = null;
                                            cVar.f60881j = zA;
                                            cVar.f60882k = i13;
                                            cVar.f60887p = 5;
                                            objR = z4.d(h5Var9, function34, cVar);
                                            if (objR != coroutineSingletons) {
                                                arrayList12 = arrayList8;
                                                arrayList8.add(objR);
                                                List listQ2 = bVar3.q();
                                                int iIntValue4 = num5.intValue();
                                                Intrinsics.m(num8);
                                                it = listQ2.subList(iIntValue4, num8.intValue() + 1).iterator();
                                                if (it.hasNext()) {
                                                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                                                }
                                                next = it.next();
                                                num9 = num8;
                                                bVar2 = bVar3;
                                                arrayList13 = arrayList12;
                                                arrayList2 = arrayList7;
                                                h5Var15 = h5Var8;
                                                it2 = it;
                                                if (it2.hasNext()) {
                                                    h5Var16 = (h5) it2.next();
                                                    h5<T> h5Var29 = (h5) next;
                                                    if (h5Var16.g().isEmpty()) {
                                                        h5 h5Var30 = h5Var15;
                                                        h5Var20 = h5Var16;
                                                        bVar5 = bVar2;
                                                        h5Var19 = h5Var30;
                                                        arrayList16 = arrayList2;
                                                        it4 = it2;
                                                        arrayList17 = arrayList13;
                                                        num11 = num9;
                                                        h5Var21 = h5Var29;
                                                        if (!h5Var20.g().isEmpty()) {
                                                        }
                                                        Function3<T, T, Continuation<? super R>, Object> function35 = this.f60858b;
                                                        cVar.f60872a = bVar5;
                                                        cVar.f60873b = arrayList17;
                                                        cVar.f60874c = arrayList16;
                                                        cVar.f60875d = h5Var19;
                                                        cVar.f60876e = num11;
                                                        cVar.f60877f = it4;
                                                        cVar.f60878g = h5Var20;
                                                        cVar.f60879h = h5Var21;
                                                        cVar.f60880i = arrayList17;
                                                        cVar.f60881j = zA;
                                                        cVar.f60882k = i13;
                                                        cVar.f60887p = 7;
                                                        objR = z4.d(h5Var20, function35, cVar);
                                                        if (objR != coroutineSingletons) {
                                                        }
                                                    } else {
                                                        Function3<T, T, Continuation<? super R>, Object> function36 = this.f60858b;
                                                        Object objU3 = CollectionsKt.u3(h5Var29.g());
                                                        Object objG22 = CollectionsKt.G2(h5Var16.g());
                                                        cVar.f60872a = bVar2;
                                                        cVar.f60873b = arrayList13;
                                                        cVar.f60874c = arrayList2;
                                                        cVar.f60875d = h5Var15;
                                                        cVar.f60876e = num9;
                                                        cVar.f60877f = it2;
                                                        cVar.f60878g = h5Var16;
                                                        cVar.f60879h = h5Var29;
                                                        cVar.f60880i = null;
                                                        cVar.f60881j = zA;
                                                        cVar.f60882k = i13;
                                                        cVar.f60887p = 6;
                                                        Object objR3 = function36.r((T) objU3, (T) objG22, cVar);
                                                        if (objR3 != coroutineSingletons) {
                                                            h5Var17 = h5Var29;
                                                            obj3 = objR3;
                                                            z15 = zA;
                                                            arrayList15 = arrayList13;
                                                            bVar4 = bVar2;
                                                            h5Var18 = h5Var15;
                                                            arrayList14 = arrayList2;
                                                            it3 = it2;
                                                            num10 = num9;
                                                            r1 r1VarO = bVar4.o();
                                                            r1Var = r1.PREPEND;
                                                            int i21 = r1VarO != r1Var ? h5Var17.i() : h5Var16.i();
                                                            int i22 = i13;
                                                            if (bVar4.o() != r1Var) {
                                                                List listH2 = h5Var16.h();
                                                                if (listH2 != null) {
                                                                    iIntValue2 = ((Number) CollectionsKt.G2(listH2)).intValue();
                                                                } else {
                                                                    i14 = 0;
                                                                    z4.a(arrayList15, obj3, h5Var17, h5Var16, i21, i14);
                                                                    Iterator it6 = it3;
                                                                    h5Var20 = h5Var16;
                                                                    bVar5 = bVar4;
                                                                    arrayList16 = arrayList14;
                                                                    h5Var19 = h5Var18;
                                                                    num11 = num10;
                                                                    it4 = it6;
                                                                    i13 = i22;
                                                                    arrayList17 = arrayList15;
                                                                    h5Var21 = h5Var17;
                                                                    zA = z15;
                                                                    if (!h5Var20.g().isEmpty()) {
                                                                        arrayList16.add(C(h5Var20));
                                                                    }
                                                                    Function3<T, T, Continuation<? super R>, Object> function352 = this.f60858b;
                                                                    cVar.f60872a = bVar5;
                                                                    cVar.f60873b = arrayList17;
                                                                    cVar.f60874c = arrayList16;
                                                                    cVar.f60875d = h5Var19;
                                                                    cVar.f60876e = num11;
                                                                    cVar.f60877f = it4;
                                                                    cVar.f60878g = h5Var20;
                                                                    cVar.f60879h = h5Var21;
                                                                    cVar.f60880i = arrayList17;
                                                                    cVar.f60881j = zA;
                                                                    cVar.f60882k = i13;
                                                                    cVar.f60887p = 7;
                                                                    objR = z4.d(h5Var20, function352, cVar);
                                                                    if (objR != coroutineSingletons) {
                                                                        arrayList18 = arrayList17;
                                                                        arrayList17.add(objR);
                                                                        if (!h5Var20.g().isEmpty()) {
                                                                            h5Var21 = h5Var20;
                                                                        }
                                                                        Integer num14 = num11;
                                                                        arrayList13 = arrayList18;
                                                                        next = h5Var21;
                                                                        num9 = num14;
                                                                        it2 = it4;
                                                                        h5Var15 = h5Var19;
                                                                        arrayList2 = arrayList16;
                                                                        bVar2 = bVar5;
                                                                        if (it2.hasNext()) {
                                                                            if (bVar2.o() == r1.PREPEND && !this.f60859c.isEmpty()) {
                                                                                h5Var23 = (h5) CollectionsKt.G2(this.f60859c);
                                                                                Function3<T, T, Continuation<? super R>, Object> function37 = this.f60858b;
                                                                                Intrinsics.m(h5Var15);
                                                                                Object objU32 = CollectionsKt.u3(h5Var15.g());
                                                                                Object objG23 = CollectionsKt.G2(h5Var23.g());
                                                                                cVar.f60872a = bVar2;
                                                                                cVar.f60873b = arrayList13;
                                                                                cVar.f60874c = arrayList2;
                                                                                cVar.f60875d = h5Var15;
                                                                                cVar.f60876e = num9;
                                                                                cVar.f60877f = h5Var23;
                                                                                cVar.f60878g = null;
                                                                                cVar.f60879h = null;
                                                                                cVar.f60880i = null;
                                                                                cVar.f60881j = zA;
                                                                                cVar.f60882k = i13;
                                                                                cVar.f60887p = 8;
                                                                                objR = function37.r((T) objU32, (T) objG23, cVar);
                                                                                break;
                                                                            } else {
                                                                                h5Var22 = h5Var15;
                                                                                i10 = i13;
                                                                                iIntValue3 = num9.intValue() + 1;
                                                                                iL = CollectionsKt.L(bVar2.q());
                                                                                if (iIntValue3 <= iL) {
                                                                                    cVar2 = cVar;
                                                                                    h5Var2 = h5Var22;
                                                                                    arrayList5 = arrayList13;
                                                                                    bVar6 = bVar2;
                                                                                    if (zA) {
                                                                                        this.f60866j = true;
                                                                                        if (i10 == 0) {
                                                                                        }
                                                                                        Function3<T, T, Continuation<? super R>, Object> function38 = this.f60858b;
                                                                                        Object objU33 = CollectionsKt.u3(h5Var25.g());
                                                                                        cVar2.f60872a = bVar6;
                                                                                        cVar2.f60873b = arrayList5;
                                                                                        cVar2.f60874c = arrayList2;
                                                                                        cVar2.f60875d = h5Var25;
                                                                                        cVar2.f60876e = arrayList5;
                                                                                        cVar2.f60877f = null;
                                                                                        cVar2.f60878g = null;
                                                                                        cVar2.f60879h = null;
                                                                                        cVar2.f60880i = null;
                                                                                        cVar2.f60887p = 10;
                                                                                        objR = function38.r((T) objU33, null, cVar2);
                                                                                        if (objR != coroutineSingletons) {
                                                                                        }
                                                                                    }
                                                                                    ArrayList arrayList232 = arrayList5;
                                                                                    this.f60860d = false;
                                                                                    this.f60861e = false;
                                                                                    if (bVar6.o() != r1.APPEND) {
                                                                                    }
                                                                                    return new b2.b(bVar6.o(), arrayList232, bVar6.s(), bVar6.r(), bVar6.t(), bVar6.p(), null);
                                                                                }
                                                                                z16 = zA;
                                                                                i15 = i10;
                                                                                arrayList19 = arrayList13;
                                                                                bVar7 = bVar2;
                                                                                i16 = iIntValue3;
                                                                                i17 = iL;
                                                                                arrayList20 = arrayList2;
                                                                                h5Var24 = h5Var22;
                                                                                h5 h5Var31 = (h5) bVar7.q().get(i16);
                                                                                Function3<T, T, Continuation<? super R>, Object> function39 = this.f60858b;
                                                                                cVar.f60872a = bVar7;
                                                                                cVar.f60873b = arrayList19;
                                                                                cVar.f60874c = arrayList20;
                                                                                cVar.f60875d = h5Var24;
                                                                                cVar.f60876e = arrayList19;
                                                                                cVar.f60877f = null;
                                                                                cVar.f60878g = null;
                                                                                cVar.f60879h = null;
                                                                                cVar.f60880i = null;
                                                                                cVar.f60881j = z16;
                                                                                cVar.f60882k = i15;
                                                                                cVar.f60883l = i16;
                                                                                cVar.f60884m = i17;
                                                                                cVar.f60887p = 9;
                                                                                objR = z4.d(h5Var31, function39, cVar);
                                                                                if (objR != coroutineSingletons) {
                                                                                    arrayList22 = arrayList19;
                                                                                    arrayList19.add(objR);
                                                                                    if (i16 != i17) {
                                                                                        cVar2 = cVar;
                                                                                        i10 = i15;
                                                                                        zA = z16;
                                                                                        h5Var2 = h5Var24;
                                                                                        arrayList2 = arrayList20;
                                                                                        arrayList5 = arrayList22;
                                                                                        bVar6 = bVar7;
                                                                                        if (zA && !this.f60866j) {
                                                                                            this.f60866j = true;
                                                                                            if (i10 == 0) {
                                                                                                h5Var25 = (h5) CollectionsKt.u3(this.f60859c);
                                                                                            } else {
                                                                                                Intrinsics.m(h5Var2);
                                                                                                h5Var25 = h5Var2;
                                                                                            }
                                                                                            Function3<T, T, Continuation<? super R>, Object> function382 = this.f60858b;
                                                                                            Object objU332 = CollectionsKt.u3(h5Var25.g());
                                                                                            cVar2.f60872a = bVar6;
                                                                                            cVar2.f60873b = arrayList5;
                                                                                            cVar2.f60874c = arrayList2;
                                                                                            cVar2.f60875d = h5Var25;
                                                                                            cVar2.f60876e = arrayList5;
                                                                                            cVar2.f60877f = null;
                                                                                            cVar2.f60878g = null;
                                                                                            cVar2.f60879h = null;
                                                                                            cVar2.f60880i = null;
                                                                                            cVar2.f60887p = 10;
                                                                                            objR = function382.r((T) objU332, null, cVar2);
                                                                                            if (objR != coroutineSingletons) {
                                                                                                list2 = arrayList5;
                                                                                                h5Var26 = h5Var25;
                                                                                                arrayList21 = arrayList2;
                                                                                                Object obj4 = objR;
                                                                                                int i23 = h5Var26.i();
                                                                                                List listH3 = h5Var26.h();
                                                                                                z4.a(list2, obj4, h5Var26, null, i23, listH3 == null ? ((Number) CollectionsKt.u3(listH3)).intValue() : CollectionsKt.L(h5Var26.g()));
                                                                                                arrayList2 = arrayList21;
                                                                                            }
                                                                                        }
                                                                                        ArrayList arrayList2322 = arrayList5;
                                                                                        this.f60860d = false;
                                                                                        this.f60861e = false;
                                                                                        if (bVar6.o() != r1.APPEND) {
                                                                                            this.f60859c.addAll(arrayList2);
                                                                                        } else {
                                                                                            this.f60859c.addAll(0, arrayList2);
                                                                                        }
                                                                                        return new b2.b(bVar6.o(), arrayList2322, bVar6.s(), bVar6.r(), bVar6.t(), bVar6.p(), null);
                                                                                    }
                                                                                    i16++;
                                                                                    arrayList19 = arrayList22;
                                                                                    h5 h5Var312 = (h5) bVar7.q().get(i16);
                                                                                    Function3<T, T, Continuation<? super R>, Object> function392 = this.f60858b;
                                                                                    cVar.f60872a = bVar7;
                                                                                    cVar.f60873b = arrayList19;
                                                                                    cVar.f60874c = arrayList20;
                                                                                    cVar.f60875d = h5Var24;
                                                                                    cVar.f60876e = arrayList19;
                                                                                    cVar.f60877f = null;
                                                                                    cVar.f60878g = null;
                                                                                    cVar.f60879h = null;
                                                                                    cVar.f60880i = null;
                                                                                    cVar.f60881j = z16;
                                                                                    cVar.f60882k = i15;
                                                                                    cVar.f60883l = i16;
                                                                                    cVar.f60884m = i17;
                                                                                    cVar.f60887p = 9;
                                                                                    objR = z4.d(h5Var312, function392, cVar);
                                                                                    if (objR != coroutineSingletons) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                List listH4 = h5Var17.h();
                                                                iIntValue2 = listH4 != null ? ((Number) CollectionsKt.u3(listH4)).intValue() : CollectionsKt.L(h5Var17.g());
                                                            }
                                                            i14 = iIntValue2;
                                                            z4.a(arrayList15, obj3, h5Var17, h5Var16, i21, i14);
                                                            Iterator it62 = it3;
                                                            h5Var20 = h5Var16;
                                                            bVar5 = bVar4;
                                                            arrayList16 = arrayList14;
                                                            h5Var19 = h5Var18;
                                                            num11 = num10;
                                                            it4 = it62;
                                                            i13 = i22;
                                                            arrayList17 = arrayList15;
                                                            h5Var21 = h5Var17;
                                                            zA = z15;
                                                            if (!h5Var20.g().isEmpty()) {
                                                            }
                                                            Function3<T, T, Continuation<? super R>, Object> function3522 = this.f60858b;
                                                            cVar.f60872a = bVar5;
                                                            cVar.f60873b = arrayList17;
                                                            cVar.f60874c = arrayList16;
                                                            cVar.f60875d = h5Var19;
                                                            cVar.f60876e = num11;
                                                            cVar.f60877f = it4;
                                                            cVar.f60878g = h5Var20;
                                                            cVar.f60879h = h5Var21;
                                                            cVar.f60880i = arrayList17;
                                                            cVar.f60881j = zA;
                                                            cVar.f60882k = i13;
                                                            cVar.f60887p = 7;
                                                            objR = z4.d(h5Var20, function3522, cVar);
                                                            if (objR != coroutineSingletons) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            h5 h5Var32 = (h5) CollectionsKt.u3(this.f60859c);
                                            Function3<T, T, Continuation<? super R>, Object> function310 = this.f60858b;
                                            Object objU34 = CollectionsKt.u3(h5Var32.g());
                                            Intrinsics.m(h5Var7);
                                            Object objG24 = CollectionsKt.G2(h5Var7.g());
                                            cVar.f60872a = bVar2;
                                            cVar.f60873b = arrayList6;
                                            cVar.f60874c = arrayList2;
                                            cVar.f60875d = h5Var7;
                                            cVar.f60876e = num5;
                                            cVar.f60877f = h5Var8;
                                            num6 = num13;
                                            cVar.f60878g = num6;
                                            cVar.f60879h = h5Var32;
                                            cVar.f60880i = null;
                                            cVar.f60881j = z13;
                                            cVar.f60882k = i10;
                                            cVar.f60887p = 4;
                                            Object objR4 = function310.r((T) objU34, (T) objG24, cVar);
                                            if (objR4 != coroutineSingletons) {
                                                int i24 = i10;
                                                obj2 = objR4;
                                                i13 = i24;
                                                h5Var10 = h5Var32;
                                                h5Var11 = h5Var7;
                                                arrayList9 = arrayList6;
                                                h5Var12 = h5Var8;
                                                ArrayList arrayList24 = arrayList2;
                                                Integer num15 = num5;
                                                int i25 = h5Var11.i();
                                                List listH5 = h5Var11.h();
                                                z4.a(arrayList9, obj2, h5Var10, h5Var11, i25, listH5 == null ? ((Number) CollectionsKt.G2(listH5)).intValue() : 0);
                                                arrayList8 = arrayList9;
                                                h5Var8 = h5Var12;
                                                num5 = num15;
                                                arrayList7 = arrayList24;
                                                zA = z13;
                                                h5Var9 = h5Var11;
                                                bVar3 = bVar2;
                                                num8 = num6;
                                                Intrinsics.m(h5Var9);
                                                arrayList7.add(C(h5Var9));
                                                Function3<T, T, Continuation<? super R>, Object> function342 = this.f60858b;
                                                cVar.f60872a = bVar3;
                                                cVar.f60873b = arrayList8;
                                                cVar.f60874c = arrayList7;
                                                cVar.f60875d = num5;
                                                cVar.f60876e = h5Var8;
                                                cVar.f60877f = num8;
                                                cVar.f60878g = arrayList8;
                                                cVar.f60879h = null;
                                                cVar.f60880i = null;
                                                cVar.f60881j = zA;
                                                cVar.f60882k = i13;
                                                cVar.f60887p = 5;
                                                objR = z4.d(h5Var9, function342, cVar);
                                                if (objR != coroutineSingletons) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return coroutineSingletons;
                        }
                    }
                }
                i10 = 1;
                if (!this.f60867k) {
                }
                if (!this.f60866j) {
                }
                this.f60862f.e(bVar8.t());
                this.f60863g = bVar8.p();
                if (bVar8.o() != r1.APPEND) {
                }
                if (bVar8.o() != r1.PREPEND) {
                }
                if (i10 != 0) {
                }
                arrayList = new ArrayList(bVar8.q().size());
                arrayList2 = new ArrayList(bVar8.q().size());
                if (i10 != 0) {
                }
                if (!zB) {
                }
                bVar2 = bVar8;
                if (i10 == 0) {
                }
                break;
            case 1:
                bVar8 = (b2.b) cVar.f60872a;
                ResultKt.n(objR);
                z12 = true;
                this.f60860d = false;
                this.f60861e = false;
                this.f60867k = z12;
                this.f60866j = z12;
                if (objR != null) {
                    return new b2.b(bVar8.o(), CollectionsKt.l(z4.e(objR, new int[]{0}, 0, 0)), bVar8.s(), bVar8.r(), bVar8.t(), bVar8.p(), null);
                }
                Intrinsics.p(bVar8, "<this>");
                return bVar8;
            case 2:
                i11 = cVar.f60882k;
                boolean z17 = cVar.f60881j;
                List list3 = (List) cVar.f60880i;
                h5<T> h5Var33 = (h5) cVar.f60879h;
                Integer num16 = (Integer) cVar.f60878g;
                h5 h5Var34 = (h5) cVar.f60877f;
                Integer num17 = (Integer) cVar.f60876e;
                h5<T> h5Var35 = (h5) cVar.f60875d;
                ArrayList arrayList25 = (ArrayList) cVar.f60874c;
                ArrayList arrayList26 = (ArrayList) cVar.f60873b;
                bVar2 = (b2.b) cVar.f60872a;
                ResultKt.n(objR);
                obj = objR;
                z10 = z17;
                list = list3;
                h5Var4 = h5Var35;
                arrayList4 = arrayList25;
                arrayList3 = arrayList26;
                num2 = num16;
                h5Var6 = h5Var34;
                num3 = num17;
                h5Var5 = h5Var33;
                int i202 = h5Var5.i();
                List listH6 = h5Var5.h();
                z4.a(list, obj, null, h5Var5, i202, listH6 == null ? ((Number) CollectionsKt.G2(listH6)).intValue() : 0);
                i10 = i11;
                zA = z10;
                h5Var2 = h5Var6;
                num = num3;
                h5Var = h5Var4;
                arrayList2 = arrayList4;
                arrayList = arrayList3;
                if (i10 == 0) {
                }
                break;
            case 3:
                iIntValue = cVar.f60884m;
                i12 = cVar.f60883l;
                i10 = cVar.f60882k;
                z14 = cVar.f60881j;
                arrayList11 = (ArrayList) cVar.f60879h;
                Integer num18 = (Integer) cVar.f60878g;
                h5Var14 = (h5) cVar.f60877f;
                Integer num19 = (Integer) cVar.f60876e;
                h5Var13 = (h5) cVar.f60875d;
                ArrayList arrayList27 = (ArrayList) cVar.f60874c;
                arrayList10 = (ArrayList) cVar.f60873b;
                b2.b<T> bVar9 = (b2.b) cVar.f60872a;
                ResultKt.n(objR);
                num7 = num18;
                num5 = num19;
                arrayList2 = arrayList27;
                bVar2 = bVar9;
                arrayList11.add(objR);
                i12++;
                z13 = z14;
                h5Var8 = h5Var14;
                h5Var7 = h5Var13;
                arrayList6 = arrayList10;
                num4 = num7;
                if (i12 < iIntValue) {
                }
                return coroutineSingletons;
            case 4:
                i13 = cVar.f60882k;
                boolean z18 = cVar.f60881j;
                h5 h5Var36 = (h5) cVar.f60879h;
                Integer num20 = (Integer) cVar.f60878g;
                h5 h5Var37 = (h5) cVar.f60877f;
                num5 = (Integer) cVar.f60876e;
                h5<T> h5Var38 = (h5) cVar.f60875d;
                arrayList2 = (ArrayList) cVar.f60874c;
                ArrayList arrayList28 = (ArrayList) cVar.f60873b;
                bVar2 = (b2.b) cVar.f60872a;
                ResultKt.n(objR);
                h5Var10 = h5Var36;
                num6 = num20;
                obj2 = objR;
                z13 = z18;
                h5Var11 = h5Var38;
                h5Var12 = h5Var37;
                arrayList9 = arrayList28;
                ArrayList arrayList242 = arrayList2;
                Integer num152 = num5;
                int i252 = h5Var11.i();
                List listH52 = h5Var11.h();
                z4.a(arrayList9, obj2, h5Var10, h5Var11, i252, listH52 == null ? ((Number) CollectionsKt.G2(listH52)).intValue() : 0);
                arrayList8 = arrayList9;
                h5Var8 = h5Var12;
                num5 = num152;
                arrayList7 = arrayList242;
                zA = z13;
                h5Var9 = h5Var11;
                bVar3 = bVar2;
                num8 = num6;
                Intrinsics.m(h5Var9);
                arrayList7.add(C(h5Var9));
                Function3<T, T, Continuation<? super R>, Object> function3422 = this.f60858b;
                cVar.f60872a = bVar3;
                cVar.f60873b = arrayList8;
                cVar.f60874c = arrayList7;
                cVar.f60875d = num5;
                cVar.f60876e = h5Var8;
                cVar.f60877f = num8;
                cVar.f60878g = arrayList8;
                cVar.f60879h = null;
                cVar.f60880i = null;
                cVar.f60881j = zA;
                cVar.f60882k = i13;
                cVar.f60887p = 5;
                objR = z4.d(h5Var9, function3422, cVar);
                if (objR != coroutineSingletons) {
                }
                return coroutineSingletons;
            case 5:
                i13 = cVar.f60882k;
                zA = cVar.f60881j;
                arrayList8 = (ArrayList) cVar.f60878g;
                num8 = (Integer) cVar.f60877f;
                h5Var8 = (h5) cVar.f60876e;
                num5 = (Integer) cVar.f60875d;
                arrayList7 = (ArrayList) cVar.f60874c;
                arrayList12 = (ArrayList) cVar.f60873b;
                bVar3 = (b2.b) cVar.f60872a;
                ResultKt.n(objR);
                arrayList8.add(objR);
                List listQ22 = bVar3.q();
                int iIntValue42 = num5.intValue();
                Intrinsics.m(num8);
                it = listQ22.subList(iIntValue42, num8.intValue() + 1).iterator();
                if (it.hasNext()) {
                }
                break;
            case 6:
                i13 = cVar.f60882k;
                boolean z19 = cVar.f60881j;
                h5<T> h5Var39 = (h5) cVar.f60879h;
                h5Var16 = (h5) cVar.f60878g;
                Iterator it7 = (Iterator) cVar.f60877f;
                Integer num21 = (Integer) cVar.f60876e;
                h5 h5Var40 = (h5) cVar.f60875d;
                ArrayList arrayList29 = (ArrayList) cVar.f60874c;
                ArrayList arrayList30 = (ArrayList) cVar.f60873b;
                b2.b<T> bVar10 = (b2.b) cVar.f60872a;
                ResultKt.n(objR);
                h5Var17 = h5Var39;
                bVar4 = bVar10;
                obj3 = objR;
                z15 = z19;
                arrayList14 = arrayList29;
                arrayList15 = arrayList30;
                num10 = num21;
                h5Var18 = h5Var40;
                it3 = it7;
                r1 r1VarO2 = bVar4.o();
                r1Var = r1.PREPEND;
                if (r1VarO2 != r1Var) {
                }
                int i222 = i13;
                if (bVar4.o() != r1Var) {
                }
                i14 = iIntValue2;
                z4.a(arrayList15, obj3, h5Var17, h5Var16, i21, i14);
                Iterator it622 = it3;
                h5Var20 = h5Var16;
                bVar5 = bVar4;
                arrayList16 = arrayList14;
                h5Var19 = h5Var18;
                num11 = num10;
                it4 = it622;
                i13 = i222;
                arrayList17 = arrayList15;
                h5Var21 = h5Var17;
                zA = z15;
                if (!h5Var20.g().isEmpty()) {
                }
                Function3<T, T, Continuation<? super R>, Object> function35222 = this.f60858b;
                cVar.f60872a = bVar5;
                cVar.f60873b = arrayList17;
                cVar.f60874c = arrayList16;
                cVar.f60875d = h5Var19;
                cVar.f60876e = num11;
                cVar.f60877f = it4;
                cVar.f60878g = h5Var20;
                cVar.f60879h = h5Var21;
                cVar.f60880i = arrayList17;
                cVar.f60881j = zA;
                cVar.f60882k = i13;
                cVar.f60887p = 7;
                objR = z4.d(h5Var20, function35222, cVar);
                if (objR != coroutineSingletons) {
                }
                return coroutineSingletons;
            case 7:
                i13 = cVar.f60882k;
                zA = cVar.f60881j;
                arrayList17 = (ArrayList) cVar.f60880i;
                h5Var21 = (h5) cVar.f60879h;
                h5Var20 = (h5) cVar.f60878g;
                it4 = (Iterator) cVar.f60877f;
                num11 = (Integer) cVar.f60876e;
                h5Var19 = (h5) cVar.f60875d;
                arrayList16 = (ArrayList) cVar.f60874c;
                arrayList18 = (ArrayList) cVar.f60873b;
                bVar5 = (b2.b) cVar.f60872a;
                ResultKt.n(objR);
                arrayList17.add(objR);
                if (!h5Var20.g().isEmpty()) {
                }
                Integer num142 = num11;
                arrayList13 = arrayList18;
                next = h5Var21;
                num9 = num142;
                it2 = it4;
                h5Var15 = h5Var19;
                arrayList2 = arrayList16;
                bVar2 = bVar5;
                if (it2.hasNext()) {
                }
                return coroutineSingletons;
            case 8:
                i13 = cVar.f60882k;
                zA = cVar.f60881j;
                h5Var23 = (h5) cVar.f60877f;
                num9 = (Integer) cVar.f60876e;
                h5Var15 = (h5) cVar.f60875d;
                arrayList2 = (ArrayList) cVar.f60874c;
                arrayList13 = (ArrayList) cVar.f60873b;
                bVar2 = (b2.b) cVar.f60872a;
                ResultKt.n(objR);
                Object obj5 = objR;
                boolean z20 = zA;
                h5 h5Var41 = h5Var23;
                h5Var22 = h5Var15;
                ArrayList arrayList31 = arrayList13;
                Integer num22 = num9;
                int i26 = h5Var22.i();
                List listH7 = h5Var22.h();
                z4.a(arrayList31, obj5, h5Var22, h5Var41, i26, listH7 != null ? ((Number) CollectionsKt.u3(listH7)).intValue() : CollectionsKt.L(h5Var22.g()));
                arrayList13 = arrayList31;
                num9 = num22;
                zA = z20;
                i10 = i13;
                iIntValue3 = num9.intValue() + 1;
                iL = CollectionsKt.L(bVar2.q());
                if (iIntValue3 <= iL) {
                }
                break;
            case 9:
                i17 = cVar.f60884m;
                i16 = cVar.f60883l;
                i15 = cVar.f60882k;
                z16 = cVar.f60881j;
                arrayList19 = (ArrayList) cVar.f60876e;
                h5Var24 = (h5) cVar.f60875d;
                arrayList20 = (ArrayList) cVar.f60874c;
                arrayList22 = (ArrayList) cVar.f60873b;
                bVar7 = (b2.b) cVar.f60872a;
                ResultKt.n(objR);
                arrayList19.add(objR);
                if (i16 != i17) {
                }
                break;
            case 10:
                List list4 = (List) cVar.f60876e;
                h5 h5Var42 = (h5) cVar.f60875d;
                arrayList21 = (ArrayList) cVar.f60874c;
                ArrayList arrayList32 = (ArrayList) cVar.f60873b;
                bVar6 = (b2.b) cVar.f60872a;
                ResultKt.n(objR);
                list2 = list4;
                h5Var26 = h5Var42;
                arrayList5 = arrayList32;
                Object obj42 = objR;
                int i232 = h5Var26.i();
                List listH32 = h5Var26.h();
                z4.a(list2, obj42, h5Var26, null, i232, listH32 == null ? ((Number) CollectionsKt.u3(listH32)).intValue() : CollectionsKt.L(h5Var26.g()));
                arrayList2 = arrayList21;
                ArrayList arrayList23222 = arrayList5;
                this.f60860d = false;
                this.f60861e = false;
                if (bVar6.o() != r1.APPEND) {
                }
                return new b2.b(bVar6.o(), arrayList23222, bVar6.s(), bVar6.r(), bVar6.t(), bVar6.p(), null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @qd.m
    public final Object r(@qd.l b2.c<T> cVar, @qd.l Continuation<? super b2<R>> continuation) {
        q1 q1Var = this.f60863g;
        if (this.f60862f.j().equals(cVar.l()) && Intrinsics.g(q1Var, cVar.k())) {
            return cVar;
        }
        this.f60862f.e(cVar.l());
        this.f60863g = cVar.k();
        if (cVar.k() != null && cVar.k().j().a()) {
            if (!Intrinsics.g(q1Var != null ? q1Var.j() : null, cVar.k().j())) {
                return q(b2.b.f59641g.c(EmptyList.f107855a, this.f60864h, cVar.l(), cVar.k()), continuation);
            }
        }
        if (cVar.k() == null || !cVar.k().i().a()) {
            return cVar;
        }
        return !Intrinsics.g(q1Var != null ? q1Var.i() : null, cVar.k().i()) ? q(b2.b.f59641g.a(EmptyList.f107855a, this.f60865i, cVar.l(), cVar.k()), continuation) : cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x007c -> B:21:0x007f). Please report as a decompilation issue!!! */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(@qd.l b2.d<T> dVar, @qd.l Continuation<? super b2<R>> continuation) {
        d dVar2;
        int size;
        List list;
        int i10;
        List list2;
        Object objB3;
        if (continuation instanceof d) {
            dVar2 = (d) continuation;
            int i11 = dVar2.f60895h;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                dVar2.f60895h = i11 - Integer.MIN_VALUE;
            } else {
                dVar2 = new d(this, continuation);
            }
        }
        Object objR = dVar2.f60893f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = dVar2.f60895h;
        if (i12 == 0) {
            ResultKt.n(objR);
            ArrayList arrayList = new ArrayList();
            size = dVar.n().size();
            if (size < 0) {
                list = arrayList;
                return new b2.d(list, dVar.r(), dVar.o(), 0, 0, 24, null);
            }
            i10 = 0;
            list2 = arrayList;
            Object objB32 = CollectionsKt.b3(dVar.n(), i10 - 1);
            objB3 = CollectionsKt.b3(dVar.n(), i10);
            Function3<T, T, Continuation<? super R>, Object> function3 = this.f60858b;
            dVar2.f60888a = dVar;
            dVar2.f60889b = list2;
            dVar2.f60890c = objB3;
            dVar2.f60891d = i10;
            dVar2.f60892e = size;
            dVar2.f60895h = 1;
            objR = function3.r((T) objB32, (T) objB3, dVar2);
            if (objR != coroutineSingletons) {
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i13 = dVar2.f60892e;
            int i14 = dVar2.f60891d;
            Object obj = dVar2.f60890c;
            list2 = (List) dVar2.f60889b;
            b2.d<T> dVar3 = (b2.d) dVar2.f60888a;
            ResultKt.n(objR);
            int i15 = i13;
            dVar = dVar3;
            objB3 = obj;
            if (objR != null) {
                list2.add(objR);
            }
            if (objB3 != null) {
                list2.add(objB3);
            }
            if (i14 == i15) {
                int i16 = i14 + 1;
                size = i15;
                i10 = i16;
                Object objB322 = CollectionsKt.b3(dVar.n(), i10 - 1);
                objB3 = CollectionsKt.b3(dVar.n(), i10);
                Function3<T, T, Continuation<? super R>, Object> function32 = this.f60858b;
                dVar2.f60888a = dVar;
                dVar2.f60889b = list2;
                dVar2.f60890c = objB3;
                dVar2.f60891d = i10;
                dVar2.f60892e = size;
                dVar2.f60895h = 1;
                objR = function32.r((T) objB322, (T) objB3, dVar2);
                if (objR != coroutineSingletons) {
                    return coroutineSingletons;
                }
                int i17 = i10;
                i15 = size;
                i14 = i17;
                if (objR != null) {
                }
                if (objB3 != null) {
                }
                if (i14 == i15) {
                    list = list2;
                    return new b2.d(list, dVar.r(), dVar.o(), 0, 0, 24, null);
                }
            }
        }
    }

    public final void t(boolean z10) {
        this.f60860d = z10;
    }

    public final void u(boolean z10) {
        this.f60866j = z10;
    }

    public final void v(boolean z10) {
        this.f60867k = z10;
    }

    public final void w(@qd.m q1 q1Var) {
        this.f60863g = q1Var;
    }

    public final void x(int i10) {
        this.f60865i = i10;
    }

    public final void y(int i10) {
        this.f60864h = i10;
    }

    public final void z(boolean z10) {
        this.f60861e = z10;
    }
}