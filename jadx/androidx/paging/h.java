package androidx.paging;

import androidx.paging.h;
import androidx.paging.o1;
import androidx.paging.r2;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.k;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: AsyncPagedListDiffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0002=6B#\b\u0017\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001f\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u0007\u0010\rJ9\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00132\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001d\u001a\u00020\u00132\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJM\u0010&\u001a\u00020\u00132\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b&\u0010'J\u001d\u0010*\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(H\u0016¢\u0006\u0004\b*\u0010+J7\u0010.\u001a\u00020\u00132(\u0010-\u001a$\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00130,¢\u0006\u0004\b.\u0010/J\u001d\u00100\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(H\u0016¢\u0006\u0004\b0\u0010+J7\u00101\u001a\u00020\u00132(\u0010-\u001a$\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00130,¢\u0006\u0004\b1\u0010/J)\u00104\u001a\u00020\u00132\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00130,H\u0016¢\u0006\u0004\b4\u0010/J)\u00105\u001a\u00020\u00132\u0018\u0010)\u001a\u0014\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00130,H\u0016¢\u0006\u0004\b5\u0010/R\"\u0010<\u001a\u00020\t8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R&\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b=\u0010>\u0012\u0004\bA\u0010B\u001a\u0004\b?\u0010@R\"\u0010J\u001a\u00020C8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR,\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000(0K8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b4\u0010L\u0012\u0004\bO\u0010B\u001a\u0004\bM\u0010NR$\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b*\u0010Q\u0012\u0004\bR\u0010BR$\u0010T\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b.\u0010Q\u0012\u0004\bS\u0010BR(\u0010[\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\b?\u0010U\u0012\u0004\bZ\u0010B\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001a\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bA\u0010]\u0012\u0004\b^\u0010BRD\u0010g\u001a2\u0012\u0013\u0012\u001102¢\u0006\f\ba\u0012\b\bb\u0012\u0004\b\b(c\u0012\u0013\u0012\u001103¢\u0006\f\ba\u0012\b\bb\u0012\u0004\b\b(d\u0012\u0004\u0012\u00020\u00130`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR2\u0010m\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00130,0h8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u001a\u0010q\u001a\u00020n8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0018\u0010o\u0012\u0004\bp\u0010BR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\f\u0012\u0004\bi\u0010B\u001a\u0004\be\u0010rR\u0014\u0010t\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bs\u0010W¨\u0006u"}, d2 = {"Landroidx/paging/h;", "", "T", "Landroidx/recyclerview/widget/RecyclerView$h;", "adapter", "Landroidx/recyclerview/widget/k$f;", "diffCallback", "<init>", "(Landroidx/recyclerview/widget/RecyclerView$h;Landroidx/recyclerview/widget/k$f;)V", "Landroidx/recyclerview/widget/v;", "listUpdateCallback", "Landroidx/recyclerview/widget/c;", "config", "(Landroidx/recyclerview/widget/v;Landroidx/recyclerview/widget/c;)V", "Landroidx/paging/r2;", "previousList", "currentList", "Ljava/lang/Runnable;", "commitCallback", "", "y", "(Landroidx/paging/r2;Landroidx/paging/r2;Ljava/lang/Runnable;)V", "", "index", "k", "(I)Ljava/lang/Object;", "pagedList", "G", "(Landroidx/paging/r2;)V", "H", "(Landroidx/paging/r2;Ljava/lang/Runnable;)V", "newList", "diffSnapshot", "Landroidx/paging/z3;", "diffResult", "Landroidx/paging/g4;", "recordingCallback", "lastAccessIndex", "x", "(Landroidx/paging/r2;Landroidx/paging/r2;Landroidx/paging/z3;Landroidx/paging/g4;ILjava/lang/Runnable;)V", "Landroidx/paging/h$b;", "listener", "e", "(Landroidx/paging/h$b;)V", "Lkotlin/Function2;", "callback", "f", "(Lkotlin/jvm/functions/Function2;)V", "A", "B", "Landroidx/paging/r1;", "Landroidx/paging/o1;", "d", "z", "a", "Landroidx/recyclerview/widget/v;", "w", "()Landroidx/recyclerview/widget/v;", "F", "(Landroidx/recyclerview/widget/v;)V", "updateCallback", "b", "Landroidx/recyclerview/widget/c;", "g", "()Landroidx/recyclerview/widget/c;", "h", "()V", "Ljava/util/concurrent/Executor;", "c", "Ljava/util/concurrent/Executor;", "q", "()Ljava/util/concurrent/Executor;", "D", "(Ljava/util/concurrent/Executor;)V", "mainThreadExecutor", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "m", "()Ljava/util/concurrent/CopyOnWriteArrayList;", "n", "listeners", "Landroidx/paging/r2;", "t", "v", "snapshot", "I", "r", "()I", "E", "(I)V", "s", "maxScheduledGeneration", "Landroidx/paging/r2$f;", "Landroidx/paging/r2$f;", "p", "loadStateManager", "Lkotlin/reflect/KFunction2;", "Lkotlin/ParameterName;", "name", "type", "state", "i", "Lkotlin/reflect/KFunction;", "loadStateListener", "", "j", "Ljava/util/List;", "o", "()Ljava/util/List;", "loadStateListeners", "Landroidx/paging/r2$c;", "Landroidx/paging/r2$c;", "u", "pagedListCallback", "()Landroidx/paging/r2;", "l", "itemCount", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "AsyncPagedListDiffer is deprecated and has been replaced by AsyncPagingDataDiffer", replaceWith = @ReplaceWith(expression = "AsyncPagingDataDiffer<T>", imports = {"androidx.paging.AsyncPagingDataDiffer"}))
@SourceDebugExtension({"SMAP\nAsyncPagedListDiffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncPagedListDiffer.kt\nandroidx/paging/AsyncPagedListDiffer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,585:1\n1869#2,2:586\n*S KotlinDebug\n*F\n+ 1 AsyncPagedListDiffer.kt\nandroidx/paging/AsyncPagedListDiffer\n*L\n502#1:586,2\n*E\n"})
public class h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.recyclerview.widget.v f60168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.recyclerview.widget.c<T> f60169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private Executor f60170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final CopyOnWriteArrayList<b<T>> f60171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private r2<T> f60172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private r2<T> f60173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f60174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final r2.f f60175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final KFunction<Unit> f60176i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final List<Function2<r1, o1, Unit>> f60177j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final r2.c f60178k;

    /* JADX INFO: compiled from: AsyncPagedListDiffer.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B1\u0012(\u0010\u0007\u001a$\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ/\u0010\f\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00052\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR9\u0010\u0007\u001a$\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/paging/h$a;", "", "T", "Landroidx/paging/h$b;", "Lkotlin/Function2;", "Landroidx/paging/r2;", "", "callback", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "previousList", "currentList", "a", "(Landroidx/paging/r2;Landroidx/paging/r2;)V", "Lkotlin/jvm/functions/Function2;", "b", "()Lkotlin/jvm/functions/Function2;", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Function2<r2<T>, r2<T>, Unit> f60179a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l Function2<? super r2<T>, ? super r2<T>, Unit> callback) {
            Intrinsics.p(callback, "callback");
            this.f60179a = callback;
        }

        @Override // androidx.paging.h.b
        public void a(@qd.m r2<T> r2Var, @qd.m r2<T> r2Var2) {
            this.f60179a.invoke(r2Var, r2Var2);
        }

        @qd.l
        public final Function2<r2<T>, r2<T>, Unit> b() {
            return this.f60179a;
        }
    }

    /* JADX INFO: compiled from: AsyncPagedListDiffer.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bg\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0001J/\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00032\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/paging/h$b;", "", "T", "Landroidx/paging/r2;", "previousList", "currentList", "", "a", "(Landroidx/paging/r2;Landroidx/paging/r2;)V", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData")
    public interface b<T> {
        void a(@qd.m r2<T> r2Var, @qd.m r2<T> r2Var2);
    }

    /* JADX INFO: compiled from: AsyncPagedListDiffer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function2<r1, o1, Unit> {
        c(Object obj) {
            super(2, obj, r2.f.class, "setState", "setState(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)V", 0);
        }

        public final void i(r1 p02, o1 p12) {
            Intrinsics.p(p02, "p0");
            Intrinsics.p(p12, "p1");
            ((r2.f) this.receiver).i(p02, p12);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(r1 r1Var, o1 o1Var) {
            i(r1Var, o1Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AsyncPagedListDiffer.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/paging/h$d", "Landroidx/paging/r2$f;", "Landroidx/paging/r1;", "type", "Landroidx/paging/o1;", "state", "", "e", "(Landroidx/paging/r1;Landroidx/paging/o1;)V", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAsyncPagedListDiffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncPagedListDiffer.kt\nandroidx/paging/AsyncPagedListDiffer$loadStateManager$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,585:1\n1869#2,2:586\n*S KotlinDebug\n*F\n+ 1 AsyncPagedListDiffer.kt\nandroidx/paging/AsyncPagedListDiffer$loadStateManager$1\n*L\n150#1:586,2\n*E\n"})
    public static final class d extends r2.f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ h<T> f60180d;

        d(h<T> hVar) {
            this.f60180d = hVar;
        }

        @Override // androidx.paging.r2.f
        public void e(r1 type, o1 state) {
            Intrinsics.p(type, "type");
            Intrinsics.p(state, "state");
            Iterator<T> it = this.f60180d.o().iterator();
            while (it.hasNext()) {
                ((Function2) it.next()).invoke(type, state);
            }
        }
    }

    /* JADX INFO: compiled from: AsyncPagedListDiffer.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"androidx/paging/h$e", "Landroidx/paging/r2$c;", "", "position", "count", "", "b", "(II)V", "c", "a", "paging-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends r2.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h<T> f60181a;

        e(h<T> hVar) {
            this.f60181a = hVar;
        }

        @Override // androidx.paging.r2.c
        public void a(int i10, int i11) {
            this.f60181a.w().a(i10, i11, null);
        }

        @Override // androidx.paging.r2.c
        public void b(int i10, int i11) {
            this.f60181a.w().d(i10, i11);
        }

        @Override // androidx.paging.r2.c
        public void c(int i10, int i11) {
            this.f60181a.w().g(i10, i11);
        }
    }

    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData", replaceWith = @ReplaceWith(expression = "AsyncPagingDataDiffer(\n                Dispatchers.Main,\n                Dispatchers.IO,\n                diffCallback,\n                listUpdateCallback\n            )", imports = {"androidx.paging.AsyncPagingDataDiffer", "kotlinx.coroutines.Dispatchers"}))
    public h(@qd.l RecyclerView.h<?> adapter, @qd.l k.f<T> diffCallback) {
        Intrinsics.p(adapter, "adapter");
        Intrinsics.p(diffCallback, "diffCallback");
        Executor executorI = androidx.arch.core.executor.c.i();
        Intrinsics.o(executorI, "getMainThreadExecutor(...)");
        this.f60170c = executorI;
        this.f60171d = new CopyOnWriteArrayList<>();
        d dVar = new d(this);
        this.f60175h = dVar;
        this.f60176i = new c(dVar);
        this.f60177j = new CopyOnWriteArrayList();
        this.f60178k = new e(this);
        this.f60168a = new androidx.recyclerview.widget.b(adapter);
        this.f60169b = new c.a(diffCallback).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C(Function2 function2, b bVar) {
        return (bVar instanceof a) && ((a) bVar).b() == function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(final r2 r2Var, final r2 r2Var2, final h hVar, final int i10, final r2 r2Var3, final g4 g4Var, final Runnable runnable) {
        a4<T> a4VarY = r2Var.Y();
        a4<T> a4VarY2 = r2Var2.Y();
        k.f<T> fVarB = hVar.f60169b.b();
        Intrinsics.o(fVarB, "getDiffCallback(...)");
        final z3 z3VarA = b4.a(a4VarY, a4VarY2, fVarB);
        hVar.f60170c.execute(new Runnable() { // from class: androidx.paging.f
            @Override // java.lang.Runnable
            public final void run() {
                h.J(this.f60062a, i10, r2Var3, r2Var2, z3VarA, g4Var, r2Var, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(h hVar, int i10, r2 r2Var, r2 r2Var2, z3 z3Var, g4 g4Var, r2 r2Var3, Runnable runnable) {
        if (hVar.f60174g == i10) {
            hVar.x(r2Var, r2Var2, z3Var, g4Var, r2Var3.l0(), runnable);
        }
    }

    public static /* synthetic */ void h() {
    }

    public static /* synthetic */ void j() {
    }

    @androidx.annotation.m1
    public static /* synthetic */ void n() {
    }

    private static /* synthetic */ void p() {
    }

    public static /* synthetic */ void s() {
    }

    private static /* synthetic */ void t() {
    }

    private static /* synthetic */ void u() {
    }

    private static /* synthetic */ void v() {
    }

    private final void y(r2<T> r2Var, r2<T> r2Var2, Runnable runnable) {
        Iterator<T> it = this.f60171d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(r2Var, r2Var2);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void A(@qd.l b<T> listener) {
        Intrinsics.p(listener, "listener");
        this.f60171d.remove(listener);
    }

    public final void B(@qd.l final Function2<? super r2<T>, ? super r2<T>, Unit> callback) {
        Intrinsics.p(callback, "callback");
        CollectionsKt.N0(this.f60171d, new Function1() { // from class: androidx.paging.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(h.C(callback, (h.b) obj));
            }
        });
    }

    public final void D(@qd.l Executor executor) {
        Intrinsics.p(executor, "<set-?>");
        this.f60170c = executor;
    }

    public final void E(int i10) {
        this.f60174g = i10;
    }

    public final void F(@qd.l androidx.recyclerview.widget.v vVar) {
        Intrinsics.p(vVar, "<set-?>");
        this.f60168a = vVar;
    }

    public void G(@qd.m r2<T> r2Var) {
        H(r2Var, null);
    }

    public void H(@qd.m final r2<T> r2Var, @qd.m final Runnable runnable) {
        final int i10 = this.f60174g + 1;
        this.f60174g = i10;
        r2<T> r2Var2 = this.f60172e;
        if (r2Var == r2Var2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        boolean z10 = false;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (r2Var2 != null && (r2Var instanceof v0)) {
            r2Var2.s0(this.f60178k);
            r2Var2.v0((Function2) this.f60176i);
            this.f60175h.i(r1.REFRESH, o1.b.f60529b);
            this.f60175h.i(r1.PREPEND, new o1.c(z10, defaultConstructorMarker));
            this.f60175h.i(r1.APPEND, new o1.c(z10, defaultConstructorMarker));
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        r2<T> r2VarI = i();
        if (r2Var == null) {
            int iL = l();
            if (r2Var2 != null) {
                r2Var2.s0(this.f60178k);
                r2Var2.v0((Function2) this.f60176i);
                this.f60172e = null;
            } else if (this.f60173f != null) {
                this.f60173f = null;
            }
            w().g(0, iL);
            y(r2VarI, null, runnable);
            return;
        }
        if (i() == null) {
            this.f60172e = r2Var;
            r2Var.z((Function2) this.f60176i);
            r2Var.t(this.f60178k);
            w().d(0, r2Var.f0());
            y(null, r2Var, runnable);
            return;
        }
        r2<T> r2Var3 = this.f60172e;
        if (r2Var3 != null) {
            r2Var3.s0(this.f60178k);
            r2Var3.v0((Function2) this.f60176i);
            this.f60173f = (r2) r2Var3.B0();
            this.f60172e = null;
        }
        final r2<T> r2Var4 = this.f60173f;
        if (r2Var4 == null || this.f60172e != null) {
            throw new IllegalStateException("must be in snapshot state to diff");
        }
        final r2 r2Var5 = (r2) r2Var.B0();
        final g4 g4Var = new g4();
        r2Var.t(g4Var);
        this.f60169b.a().execute(new Runnable() { // from class: androidx.paging.g
            @Override // java.lang.Runnable
            public final void run() {
                h.I(r2Var4, r2Var5, this, i10, r2Var, g4Var, runnable);
            }
        });
    }

    public void d(@qd.l Function2<? super r1, ? super o1, Unit> listener) {
        Intrinsics.p(listener, "listener");
        r2<T> r2Var = this.f60172e;
        if (r2Var != null) {
            r2Var.z(listener);
        } else {
            this.f60175h.a(listener);
        }
        this.f60177j.add(listener);
    }

    public void e(@qd.l b<T> listener) {
        Intrinsics.p(listener, "listener");
        this.f60171d.add(listener);
    }

    public final void f(@qd.l Function2<? super r2<T>, ? super r2<T>, Unit> callback) {
        Intrinsics.p(callback, "callback");
        this.f60171d.add(new a(callback));
    }

    @qd.l
    public final androidx.recyclerview.widget.c<T> g() {
        return this.f60169b;
    }

    @qd.m
    public r2<T> i() {
        r2<T> r2Var = this.f60173f;
        return r2Var == null ? this.f60172e : r2Var;
    }

    @qd.m
    public T k(int i10) {
        r2<T> r2Var = this.f60173f;
        r2<T> r2Var2 = this.f60172e;
        if (r2Var != null) {
            return r2Var.get(i10);
        }
        if (r2Var2 == null) {
            throw new IndexOutOfBoundsException("Item count is zero, getItem() call is invalid");
        }
        r2Var2.m0(i10);
        return r2Var2.get(i10);
    }

    public int l() {
        r2<T> r2VarI = i();
        if (r2VarI != null) {
            return r2VarI.f0();
        }
        return 0;
    }

    @qd.l
    public final CopyOnWriteArrayList<b<T>> m() {
        return this.f60171d;
    }

    @qd.l
    public final List<Function2<r1, o1, Unit>> o() {
        return this.f60177j;
    }

    @qd.l
    public final Executor q() {
        return this.f60170c;
    }

    public final int r() {
        return this.f60174g;
    }

    @qd.l
    public final androidx.recyclerview.widget.v w() {
        androidx.recyclerview.widget.v vVar = this.f60168a;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.S("updateCallback");
        throw null;
    }

    public final void x(@qd.l r2<T> newList, @qd.l r2<T> diffSnapshot, @qd.l z3 diffResult, @qd.l g4 recordingCallback, int i10, @qd.m Runnable runnable) {
        Intrinsics.p(newList, "newList");
        Intrinsics.p(diffSnapshot, "diffSnapshot");
        Intrinsics.p(diffResult, "diffResult");
        Intrinsics.p(recordingCallback, "recordingCallback");
        r2<T> r2Var = this.f60173f;
        if (r2Var == null || this.f60172e != null) {
            throw new IllegalStateException("must be in snapshot state to apply diff");
        }
        this.f60172e = newList;
        newList.z((Function2) this.f60176i);
        this.f60173f = null;
        b4.b(r2Var.Y(), w(), diffSnapshot.Y(), diffResult);
        recordingCallback.d(this.f60178k);
        newList.t(this.f60178k);
        if (!newList.isEmpty()) {
            newList.m0(RangesKt.I(b4.c(r2Var.Y(), diffResult, diffSnapshot.Y(), i10), 0, newList.f0() - 1));
        }
        y(r2Var, this.f60172e, runnable);
    }

    public void z(@qd.l Function2<? super r1, ? super o1, Unit> listener) {
        Intrinsics.p(listener, "listener");
        this.f60177j.remove(listener);
        r2<T> r2Var = this.f60172e;
        if (r2Var != null) {
            r2Var.v0(listener);
        }
    }

    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData", replaceWith = @ReplaceWith(expression = "AsyncPagingDataDiffer(\n                Dispatchers.Main,\n                Dispatchers.IO,\n                config.diffCallback,\n                listUpdateCallback\n            )", imports = {"androidx.paging.AsyncPagingDataDiffer", "kotlinx.coroutines.Dispatchers"}))
    public h(@qd.l androidx.recyclerview.widget.v listUpdateCallback, @qd.l androidx.recyclerview.widget.c<T> config) {
        Intrinsics.p(listUpdateCallback, "listUpdateCallback");
        Intrinsics.p(config, "config");
        Executor executorI = androidx.arch.core.executor.c.i();
        Intrinsics.o(executorI, "getMainThreadExecutor(...)");
        this.f60170c = executorI;
        this.f60171d = new CopyOnWriteArrayList<>();
        d dVar = new d(this);
        this.f60175h = dVar;
        this.f60176i = new c(dVar);
        this.f60177j = new CopyOnWriteArrayList();
        this.f60178k = new e(this);
        this.f60168a = listUpdateCallback;
        this.f60169b = config;
    }
}