package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.d0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: LazyStaggeredGridIntervalContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u009a\u0001\u0012#\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012#\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012#\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002\u0012\"\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u0010¢\u0006\u0004\b\u0012\u0010\u0013R7\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R7\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R4\u0010\u000b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R3\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0002\b\u00108\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/l;", "Landroidx/compose/foundation/lazy/layout/d0$a;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "index", "", "key", "type", "Landroidx/compose/foundation/lazy/staggeredgrid/f1;", "span", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/staggeredgrid/x;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "item", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "a", "Lkotlin/jvm/functions/Function1;", "getKey", "()Lkotlin/jvm/functions/Function1;", "b", "getType", "c", "d", "Lkotlin/jvm/functions/Function4;", "()Lkotlin/jvm/functions/Function4;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class l implements d0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f12094e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Function1<Integer, Object> f12095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<Integer, Object> f12096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Function1<Integer, f1> f12097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function4<x, Integer, androidx.compose.runtime.h0, Integer, Unit> f12098d;

    /* JADX WARN: Multi-variable type inference failed */
    public l(@qd.m Function1<? super Integer, ? extends Object> function1, @qd.l Function1<? super Integer, ? extends Object> function12, @qd.m Function1<? super Integer, f1> function13, @qd.l Function4<? super x, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        this.f12095a = function1;
        this.f12096b = function12;
        this.f12097c = function13;
        this.f12098d = function4;
    }

    @qd.l
    public final Function4<x, Integer, androidx.compose.runtime.h0, Integer, Unit> a() {
        return this.f12098d;
    }

    @qd.m
    public final Function1<Integer, f1> b() {
        return this.f12097c;
    }

    @Override // androidx.compose.foundation.lazy.layout.d0.a
    @qd.m
    public Function1<Integer, Object> getKey() {
        return this.f12095a;
    }

    @Override // androidx.compose.foundation.lazy.layout.d0.a
    @qd.l
    public Function1<Integer, Object> getType() {
        return this.f12096b;
    }
}