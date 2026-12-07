package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.d0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: LazyListIntervalContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0084\u0001\u0012#\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012#\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u00121\u0010\u000f\u001a-\u0012\u0004\u0012\u00020\u000b\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0010\u0010\u0011R7\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R7\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015RB\u0010\u000f\u001a-\u0012\u0004\u0012\u00020\u000b\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\b\u000e8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/lazy/s;", "Landroidx/compose/foundation/lazy/layout/d0$a;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "index", "", "key", "type", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/i;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "item", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "a", "Lkotlin/jvm/functions/Function1;", "getKey", "()Lkotlin/jvm/functions/Function1;", "b", "getType", "c", "Lkotlin/jvm/functions/Function4;", "()Lkotlin/jvm/functions/Function4;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class s implements d0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11846d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Function1<Integer, Object> f11847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<Integer, Object> f11848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function4<i, Integer, androidx.compose.runtime.h0, Integer, Unit> f11849c;

    /* JADX WARN: Multi-variable type inference failed */
    public s(@qd.m Function1<? super Integer, ? extends Object> function1, @qd.l Function1<? super Integer, ? extends Object> function12, @qd.l Function4<? super i, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
        this.f11847a = function1;
        this.f11848b = function12;
        this.f11849c = function4;
    }

    @qd.l
    public final Function4<i, Integer, androidx.compose.runtime.h0, Integer, Unit> a() {
        return this.f11849c;
    }

    @Override // androidx.compose.foundation.lazy.layout.d0.a
    @qd.m
    public Function1<Integer, Object> getKey() {
        return this.f11847a;
    }

    @Override // androidx.compose.foundation.lazy.layout.d0.a
    @qd.l
    public Function1<Integer, Object> getType() {
        return this.f11848b;
    }
}