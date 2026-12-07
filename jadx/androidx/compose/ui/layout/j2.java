package androidx.compose.ui.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OnRemeasuredModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/layout/j2;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/e1;", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/v;", "", "onSizeChanged", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "gc", "size", "w", "(J)V", "p", "Lkotlin/jvm/functions/Function1;", "", "q", "Z", "Ib", "()Z", "shouldAutoInvalidate", "r", "J", "previousSize", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nOnRemeasuredModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnRemeasuredModifier.kt\nandroidx/compose/ui/layout/OnSizeChangedNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,108:1\n30#2:109\n30#2:111\n80#3:110\n80#3:112\n*S KotlinDebug\n*F\n+ 1 OnRemeasuredModifier.kt\nandroidx/compose/ui/layout/OnSizeChangedNode\n*L\n78#1:109\n84#1:111\n78#1:110\n84#1:112\n*E\n"})
public final class j2 extends g0.d implements androidx.compose.ui.node.e1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f34170s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.unit.v, Unit> f34171p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f34172q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f34173r;

    public j2(@qd.l Function1<? super androidx.compose.ui.unit.v, Unit> function1) {
        this.f34171p = function1;
        long j10 = Integer.MIN_VALUE;
        this.f34173r = (j10 & 4294967295L) | (j10 << 32);
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f34172q;
    }

    public final void gc(@qd.l Function1<? super androidx.compose.ui.unit.v, Unit> function1) {
        this.f34171p = function1;
        long j10 = Integer.MIN_VALUE;
        this.f34173r = (j10 & 4294967295L) | (j10 << 32);
    }

    @Override // androidx.compose.ui.node.e1
    public void w(long j10) {
        if (androidx.compose.ui.unit.v.h(this.f34173r, j10)) {
            return;
        }
        this.f34171p.invoke(androidx.compose.ui.unit.v.b(j10));
        this.f34173r = j10;
    }
}