package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002Bg\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012H\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\u00020\u0017*\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%RV\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/compose/material/f8;", "T", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/material/h8;", "Landroidx/compose/material/z;", "state", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/v;", "Lkotlin/ParameterName;", "name", "size", "Landroidx/compose/ui/unit/c;", "constraints", "Lkotlin/Pair;", "Landroidx/compose/material/d8;", "anchors", "Landroidx/compose/foundation/gestures/u3;", "orientation", "<init>", "(Landroidx/compose/material/z;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/gestures/u3;)V", "h", "()Landroidx/compose/material/h8;", "node", "", "j", "(Landroidx/compose/material/h8;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/material/z;", "d", "Lkotlin/jvm/functions/Function2;", "e", "Landroidx/compose/foundation/gestures/u3;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material/DraggableAnchorsElement\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,875:1\n110#2:876\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material/DraggableAnchorsElement\n*L\n827#1:876\n*E\n"})
final class f8<T> extends androidx.compose.ui.node.g1<h8<T>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final z<T> f17076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.c, Pair<d8<T>, T>> f17077d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.u3 f17078e;

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AnchoredDraggable.kt\nandroidx/compose/material/DraggableAnchorsElement\n*L\n1#1,110:1\n828#2,4:111\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {
        public a() {
            super(1);
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.b().c("state", f8.this.f17076c);
            n2Var.b().c("anchors", f8.this.f17077d);
            n2Var.b().c("orientation", f8.this.f17078e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f8(@qd.l z<T> zVar, @qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.c, ? extends Pair<? extends d8<T>, ? extends T>> function2, @qd.l androidx.compose.foundation.gestures.u3 u3Var) {
        this.f17076c = zVar;
        this.f17077d = function2;
        this.f17078e = u3Var;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        if (androidx.compose.ui.platform.l2.e()) {
            return;
        }
        androidx.compose.ui.platform.l2.b();
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8)) {
            return false;
        }
        f8 f8Var = (f8) obj;
        return Intrinsics.g(this.f17076c, f8Var.f17076c) && this.f17077d == f8Var.f17077d && this.f17078e == f8Var.f17078e;
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public h8<T> a() {
        return new h8<>(this.f17076c, this.f17077d, this.f17078e);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f17078e.hashCode() + ((this.f17077d.hashCode() + (this.f17076c.hashCode() * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l h8<T> h8Var) {
        h8Var.nc(this.f17076c);
        h8Var.lc(this.f17077d);
        h8Var.mc(this.f17078e);
    }
}