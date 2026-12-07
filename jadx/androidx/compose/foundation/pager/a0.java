package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.d0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B_\u0012#\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u00121\u0010\u000e\u001a-\u0012\u0004\u0012\u00020\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010R7\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014RB\u0010\u000e\u001a-\u0012\u0004\u0012\u00020\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\b\r8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/pager/a0;", "Landroidx/compose/foundation/lazy/layout/d0$a;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "page", "", "key", "Lkotlin/Function2;", "Landroidx/compose/foundation/pager/a1;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "item", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "a", "Lkotlin/jvm/functions/Function1;", "getKey", "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function4;", "()Lkotlin/jvm/functions/Function4;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class a0 implements d0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12328c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Function1<Integer, Object> f12329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function4<a1, Integer, androidx.compose.runtime.h0, Integer, Unit> f12330b;

    /* JADX WARN: Multi-variable type inference failed */
    public a0(@qd.m Function1<? super Integer, ? extends Object> function1, @qd.l Function4<? super a1, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        this.f12329a = function1;
        this.f12330b = function4;
    }

    @qd.l
    public final Function4<a1, Integer, androidx.compose.runtime.h0, Integer, Unit> a() {
        return this.f12330b;
    }

    @Override // androidx.compose.foundation.lazy.layout.d0.a
    @qd.m
    public Function1<Integer, Object> getKey() {
        return this.f12329a;
    }
}