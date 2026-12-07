package androidx.compose.runtime;

import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MovableContent.kt */
/* JADX INFO: loaded from: classes2.dex */
@c3
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001Bo\b\u0000\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0017\u0010'R6\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f0\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b!\u0010*\"\u0004\b+\u0010,R\u001a\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010-\u001a\u0004\b%\u0010.R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b(\u0010*¨\u0006/"}, d2 = {"Landroidx/compose/runtime/v4;", "", "Landroidx/compose/runtime/c4;", "content", "parameter", "Landroidx/compose/runtime/j1;", "composition", "Landroidx/compose/runtime/u7;", "slotStorage", "Landroidx/compose/runtime/g;", "anchor", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/m6;", "invalidations", "Landroidx/compose/runtime/y5;", "locals", "nestedReferences", "<init>", "(Landroidx/compose/runtime/c4;Ljava/lang/Object;Landroidx/compose/runtime/j1;Landroidx/compose/runtime/u7;Landroidx/compose/runtime/g;Ljava/util/List;Landroidx/compose/runtime/y5;Ljava/util/List;)V", "", "j", "()V", "a", "Landroidx/compose/runtime/c4;", "c", "()Landroidx/compose/runtime/c4;", "b", "Ljava/lang/Object;", "g", "()Ljava/lang/Object;", "Landroidx/compose/runtime/j1;", "()Landroidx/compose/runtime/j1;", "d", "Landroidx/compose/runtime/u7;", "h", "()Landroidx/compose/runtime/u7;", "e", "Landroidx/compose/runtime/g;", "()Landroidx/compose/runtime/g;", "f", "Ljava/util/List;", "()Ljava/util/List;", "i", "(Ljava/util/List;)V", "Landroidx/compose/runtime/y5;", "()Landroidx/compose/runtime/y5;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class v4 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f31484i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c4<Object> f31485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Object f31486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final j1 f31487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final u7 f31488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final g f31489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private List<? extends Pair<m6, ? extends Object>> f31490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final y5 f31491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final List<v4> f31492h;

    public v4(@qd.l c4<Object> c4Var, @qd.m Object obj, @qd.l j1 j1Var, @qd.l u7 u7Var, @qd.l g gVar, @qd.l List<? extends Pair<m6, ? extends Object>> list, @qd.l y5 y5Var, @qd.m List<v4> list2) {
        this.f31485a = c4Var;
        this.f31486b = obj;
        this.f31487c = j1Var;
        this.f31488d = u7Var;
        this.f31489e = gVar;
        this.f31490f = list;
        this.f31491g = y5Var;
        this.f31492h = list2;
    }

    @qd.l
    public final g a() {
        return this.f31489e;
    }

    @qd.l
    public final j1 b() {
        return this.f31487c;
    }

    @qd.l
    public final c4<Object> c() {
        return this.f31485a;
    }

    @qd.l
    public final List<Pair<m6, Object>> d() {
        return this.f31490f;
    }

    @qd.l
    public final y5 e() {
        return this.f31491g;
    }

    @qd.m
    public final List<v4> f() {
        return this.f31492h;
    }

    @qd.m
    public final Object g() {
        return this.f31486b;
    }

    @qd.l
    public final u7 h() {
        return this.f31488d;
    }

    public final void i(@qd.l List<? extends Pair<m6, ? extends Object>> list) {
        this.f31490f = list;
    }

    public final void j() {
        if (this.f31489e.a()) {
            List<? extends Pair<m6, ? extends Object>> list = this.f31490f;
            j1 j1Var = this.f31487c;
            Intrinsics.n(j1Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
            this.f31490f = CollectionsKt.I4(list, ((p0) j1Var).D(this.f31489e));
        }
    }
}