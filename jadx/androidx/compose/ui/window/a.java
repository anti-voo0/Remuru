package androidx.compose.ui.window;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.unit.v;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Popup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/window/a;", "Landroidx/compose/ui/window/v;", "Landroidx/compose/ui/e;", "alignment", "Landroidx/compose/ui/unit/r;", "offset", "<init>", "(Landroidx/compose/ui/e;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "popupContentSize", "a", "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J", "Landroidx/compose/ui/e;", "b", "()Landroidx/compose/ui/e;", "J", "c", "()J", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Popup.kt\nandroidx/compose/ui/window/AlignmentOffsetPositionProvider\n+ 2 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,164:1\n32#2:165\n80#3:166\n*S KotlinDebug\n*F\n+ 1 Popup.kt\nandroidx/compose/ui/window/AlignmentOffsetPositionProvider\n*L\n109#1:165\n109#1:166\n*E\n"})
public final class a implements v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f37441c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.e f37442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f37443b;

    public /* synthetic */ a(androidx.compose.ui.e eVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, j10);
    }

    @Override // androidx.compose.ui.window.v
    public long a(@qd.l androidx.compose.ui.unit.t tVar, long j10, @qd.l androidx.compose.ui.unit.x xVar, long j11) {
        androidx.compose.ui.e eVar = this.f37442a;
        v.a aVar = androidx.compose.ui.unit.v.f37266b;
        aVar.getClass();
        long jA = eVar.a(androidx.compose.ui.unit.v.a(), tVar.z(), xVar);
        androidx.compose.ui.e eVar2 = this.f37442a;
        aVar.getClass();
        long jW = androidx.compose.ui.unit.r.w(eVar2.a(androidx.compose.ui.unit.v.a(), j11, xVar));
        long j12 = this.f37443b;
        return androidx.compose.ui.unit.r.s(androidx.compose.ui.unit.r.s(androidx.compose.ui.unit.r.s(tVar.E(), jA), jW), (((long) (((int) (j12 >> 32)) * (xVar == androidx.compose.ui.unit.x.Ltr ? 1 : -1))) << 32) | (4294967295L & ((long) ((int) (j12 & 4294967295L)))));
    }

    @qd.l
    public final androidx.compose.ui.e b() {
        return this.f37442a;
    }

    public final long c() {
        return this.f37443b;
    }

    private a(androidx.compose.ui.e eVar, long j10) {
        this.f37442a = eVar;
        this.f37443b = j10;
    }
}