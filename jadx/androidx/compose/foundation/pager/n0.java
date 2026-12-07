package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.w2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bg\u00121\u0010\f\u001a-\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b\u0012#\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r\u0012\u0006\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013RB\u0010\f\u001a-\u0012\u0004\u0012\u00020\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R4\u0010\u0010\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020 8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/foundation/pager/n0;", "Landroidx/compose/foundation/lazy/layout/d0;", "Landroidx/compose/foundation/pager/a0;", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/a1;", "", "Lkotlin/ParameterName;", "name", "page", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "pageContent", "Lkotlin/Function1;", "index", "", "key", "pageCount", "<init>", "(Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;I)V", "b", "Lkotlin/jvm/functions/Function4;", "N", "()Lkotlin/jvm/functions/Function4;", "c", "Lkotlin/jvm/functions/Function1;", "M", "()Lkotlin/jvm/functions/Function1;", "d", "I", "O", "()I", "Landroidx/compose/foundation/lazy/layout/p;", "e", "Landroidx/compose/foundation/lazy/layout/p;", "()Landroidx/compose/foundation/lazy/layout/p;", "intervals", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class n0 extends androidx.compose.foundation.lazy.layout.d0<a0> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function4<a1, Integer, androidx.compose.runtime.h0, Integer, Unit> f12493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Function1<Integer, Object> f12494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.p<a0> f12496e;

    /* JADX WARN: Multi-variable type inference failed */
    public n0(@qd.l Function4<? super a1, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m Function1<? super Integer, ? extends Object> function1, int i10) {
        this.f12493b = function4;
        this.f12494c = function1;
        this.f12495d = i10;
        w2 w2Var = new w2();
        w2Var.c(i10, new a0(function1, function4));
        this.f12496e = w2Var;
    }

    @Override // androidx.compose.foundation.lazy.layout.d0
    @qd.l
    public androidx.compose.foundation.lazy.layout.p<a0> I() {
        return this.f12496e;
    }

    @qd.m
    public final Function1<Integer, Object> M() {
        return this.f12494c;
    }

    @qd.l
    public final Function4<a1, Integer, androidx.compose.runtime.h0, Integer, Unit> N() {
        return this.f12493b;
    }

    public final int O() {
        return this.f12495d;
    }
}