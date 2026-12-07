package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SelectionHandles.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/text/selection/u;", "Landroidx/compose/ui/window/v;", "Landroidx/compose/ui/e;", "handleReferencePoint", "Landroidx/compose/foundation/text/selection/a0;", "positionProvider", "<init>", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/text/selection/a0;)V", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "popupContentSize", "Landroidx/compose/ui/unit/r;", "a", "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J", "Landroidx/compose/ui/e;", "b", "Landroidx/compose/foundation/text/selection/a0;", "Lo0/g;", "c", "J", "prevPosition", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nSelectionHandles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionHandles.kt\nandroidx/compose/foundation/text/selection/HandlePositionProvider\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,164:1\n284#2:165\n273#2:166\n*S KotlinDebug\n*F\n+ 1 SelectionHandles.kt\nandroidx/compose/foundation/text/selection/HandlePositionProvider\n*L\n126#1:165\n126#1:166\n*E\n"})
public final class u implements androidx.compose.ui.window.v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15706d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.e f15707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final a0 f15708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15709c;

    public u(@qd.l androidx.compose.ui.e eVar, @qd.l a0 a0Var) {
        this.f15707a = eVar;
        this.f15708b = a0Var;
        o0.g.f114490b.getClass();
        this.f15709c = o0.g.f114491c;
    }

    @Override // androidx.compose.ui.window.v
    public long a(@qd.l androidx.compose.ui.unit.t tVar, long j10, @qd.l androidx.compose.ui.unit.x xVar, long j11) {
        long jA = this.f15708b.a();
        if ((9223372034707292159L & jA) == o0.d.f114479d) {
            jA = this.f15709c;
        }
        this.f15709c = jA;
        androidx.compose.ui.e eVar = this.f15707a;
        androidx.compose.ui.unit.v.f37266b.getClass();
        return androidx.compose.ui.unit.r.s(androidx.compose.ui.unit.r.s(tVar.E(), androidx.compose.ui.unit.s.g(jA)), eVar.a(j11, androidx.compose.ui.unit.v.f37267c, xVar));
    }
}