package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.a9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001:\u0003 ,\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B2\b\u0017\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u001b\b\u0002\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u0002\u0010\u000bB&\b\u0017\u0012\u001b\b\u0002\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u0002\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J<\u0010\u001a\u001a\u00020\u000f2\b\b\u0001\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u001b\b\u0002\u0010\u0019\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u001a\u0010\u001bJD\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u001b\b\u0002\u0010\u0019\u001a\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\tH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0000¢\u0006\u0004\b \u0010!R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\b\"\u0010#\u0012\u0004\b(\u0010\u0003\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R/\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\t8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b \u0010)\u0012\u0004\b*\u0010\u0003R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R*\u00107\u001a\u0004\u0018\u00010/8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b6\u0010\u0003\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010=\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010?\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00108\u001a\u0004\b,\u0010:\"\u0004\b>\u0010<R\"\u0010A\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b6\u00108\u001a\u0004\b0\u0010:\"\u0004\b@\u0010<¨\u0006B"}, d2 = {"Landroidx/compose/foundation/lazy/layout/t1;", "", "<init>", "()V", "Landroidx/compose/foundation/lazy/layout/h3;", "prefetchScheduler", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/layout/z2;", "", "Lkotlin/ExtensionFunctionType;", "onNestedPrefetch", "(Landroidx/compose/foundation/lazy/layout/h3;Lkotlin/jvm/functions/Function1;)V", "(Lkotlin/jvm/functions/Function1;)V", "", "index", "Landroidx/compose/foundation/lazy/layout/t1$b;", "k", "(I)Landroidx/compose/foundation/lazy/layout/t1$b;", "", "isHighPriority", "l", "(IZ)Landroidx/compose/foundation/lazy/layout/t1$b;", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/foundation/lazy/layout/t1$c;", "onItemPremeasured", "m", "(IJLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;", "o", "(IJZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;", "", "Landroidx/compose/foundation/lazy/layout/f3;", "b", "()Ljava/util/List;", "a", "Landroidx/compose/foundation/lazy/layout/h3;", "h", "()Landroidx/compose/foundation/lazy/layout/h3;", "t", "(Landroidx/compose/foundation/lazy/layout/h3;)V", "i", "Lkotlin/jvm/functions/Function1;", "e", "Landroidx/compose/foundation/lazy/layout/e3;", "c", "Landroidx/compose/foundation/lazy/layout/e3;", "prefetchMetrics", "Landroidx/compose/foundation/lazy/layout/d3;", "d", "Landroidx/compose/foundation/lazy/layout/d3;", "f", "()Landroidx/compose/foundation/lazy/layout/d3;", "s", "(Landroidx/compose/foundation/lazy/layout/d3;)V", "g", "prefetchHandleProvider", "I", "j", "()I", "u", "(I)V", "realizedNestedPrefetchCount", "q", "idealNestedPrefetchCount", "r", "lastNumberOfNestedPrefetchItems", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f11647h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private h3 f11648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Function1<? super z2, Unit> f11649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e3 f11650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private d3 f11651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f11654g;

    /* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/lazy/layout/t1$a;", "Landroidx/compose/foundation/lazy/layout/z2;", "", "nestedPrefetchItemCount", "<init>", "(Landroidx/compose/foundation/lazy/layout/t1;I)V", "index", "", "d", "(I)V", "Landroidx/compose/ui/unit/c;", "constraints", "b", "(IJ)V", "a", "I", "e", "()I", "", "Landroidx/compose/foundation/lazy/layout/f3;", "Ljava/util/List;", "_requests", "", "f", "()Ljava/util/List;", "requests", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a implements z2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final List<f3> f11656b = new ArrayList();

        public a(int i10) {
            this.f11655a = i10;
        }

        @Override // androidx.compose.foundation.lazy.layout.z2
        public void b(int i10, long j10) {
            d3 d3VarF = t1.this.f();
            if (d3VarF == null) {
                return;
            }
            this.f11656b.add(d3VarF.e(i10, j10, t1.this.f11650c));
        }

        @Override // androidx.compose.foundation.lazy.layout.z2
        public void d(int i10) {
            d3 d3VarF = t1.this.f();
            if (d3VarF == null) {
                return;
            }
            this.f11656b.add(d3VarF.d(i10, t1.this.f11650c));
        }

        @Override // androidx.compose.foundation.lazy.layout.z2
        public int e() {
            return this.f11655a;
        }

        @qd.l
        public final List<f3> f() {
            return this.f11656b;
        }
    }

    /* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004\u0082\u0001\u0002\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/t1$b;", "", "", "cancel", "()V", "c", "Landroidx/compose/foundation/lazy/layout/n;", "Landroidx/compose/foundation/lazy/layout/d3$a;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
        void c();

        void cancel();
    }

    /* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b\u0082\u0001\u0001\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/t1$c;", "", "", "placeableIndex", "Landroidx/compose/ui/unit/v;", "b", "(I)J", "a", "()I", "placeablesCount", "getIndex", "index", "Landroidx/compose/foundation/lazy/layout/d3$a;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface c {
        int a();

        long b(@androidx.annotation.g0(from = 0) int i10);

        int getIndex();
    }

    public t1() {
        this.f11650c = new e3();
        this.f11652e = -1;
        this.f11653f = -1;
    }

    private static /* synthetic */ void e() {
    }

    public static /* synthetic */ void g() {
    }

    public static /* synthetic */ void i() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static b n(t1 t1Var, int i10, long j10, Function1 function1, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            function1 = null;
        }
        return t1Var.o(i10, j10, true, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ b p(t1 t1Var, int i10, long j10, boolean z10, Function1 function1, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        return t1Var.o(i10, j10, z10, function1);
    }

    @qd.l
    public final List<f3> b() {
        Function1<? super z2, Unit> function1 = this.f11649b;
        if (function1 == null) {
            return EmptyList.f107855a;
        }
        a aVar = new a(this.f11652e);
        function1.invoke(aVar);
        List<f3> listF = aVar.f();
        this.f11654g = listF.size();
        return listF;
    }

    public final int c() {
        return this.f11653f;
    }

    public final int d() {
        return this.f11654g;
    }

    @qd.m
    public final d3 f() {
        return this.f11651d;
    }

    @qd.m
    public final h3 h() {
        return this.f11648a;
    }

    public final int j() {
        return this.f11652e;
    }

    @qd.l
    public final b k(@androidx.annotation.g0(from = 0) int i10) {
        return l(i10, true);
    }

    @qd.l
    public final b l(int i10, boolean z10) {
        d3 d3Var = this.f11651d;
        return d3Var != null ? d3Var.j(i10, z10, this.f11650c) : n.f11568a;
    }

    @qd.l
    public final b m(@androidx.annotation.g0(from = 0) int i10, long j10, @qd.m Function1<? super c, Unit> function1) {
        return o(i10, j10, true, function1);
    }

    @qd.l
    public final b o(int i10, long j10, boolean z10, @qd.m Function1<? super c, Unit> function1) {
        d3 d3Var = this.f11651d;
        return d3Var != null ? d3Var.k(i10, j10, this.f11650c, z10, function1) : n.f11568a;
    }

    public final void q(int i10) {
        this.f11653f = i10;
    }

    public final void r(int i10) {
        this.f11654g = i10;
    }

    public final void s(@qd.m d3 d3Var) {
        this.f11651d = d3Var;
    }

    public final void t(@qd.m h3 h3Var) {
        this.f11648a = h3Var;
    }

    public final void u(int i10) {
        this.f11652e = i10;
    }

    public /* synthetic */ t1(h3 h3Var, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : h3Var, (i10 & 2) != 0 ? null : function1);
    }

    @Deprecated(message = "Please use overload without Prefetch Scheduler.")
    @androidx.compose.foundation.w2
    public t1(@qd.m h3 h3Var, @qd.m Function1<? super z2, Unit> function1) {
        this();
        this.f11648a = h3Var;
        this.f11649b = function1;
    }

    @androidx.compose.foundation.w2
    public t1(@qd.m Function1<? super z2, Unit> function1) {
        this();
        this.f11649b = function1;
    }

    public /* synthetic */ t1(Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function1);
    }
}