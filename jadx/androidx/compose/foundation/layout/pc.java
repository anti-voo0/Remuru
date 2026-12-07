package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.pc;
import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u0015*\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006*"}, d2 = {"Landroidx/compose/foundation/layout/pc;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/layout/rc;", "Landroidx/compose/foundation/layout/j2;", "direction", "", "unbounded", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/v;", "Landroidx/compose/ui/unit/x;", "Landroidx/compose/ui/unit/r;", "alignmentCallback", "", "align", "", "inspectorName", "<init>", "(Landroidx/compose/foundation/layout/j2;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V", "e", "()Landroidx/compose/foundation/layout/rc;", "node", "", "f", "(Landroidx/compose/foundation/layout/rc;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/layout/j2;", "d", "Z", "Lkotlin/jvm/functions/Function2;", "Ljava/lang/Object;", "g", "Ljava/lang/String;", "h", "a", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class pc extends androidx.compose.ui.node.g1<rc> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f10332h = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final j2 f10333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f10334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.x, androidx.compose.ui.unit.r> f10335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Object f10336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final String f10337g;

    /* JADX INFO: compiled from: Size.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/layout/pc$a;", "", "<init>", "()V", "Landroidx/compose/ui/e$b;", "align", "", "unbounded", "Landroidx/compose/foundation/layout/pc;", "h", "(Landroidx/compose/ui/e$b;Z)Landroidx/compose/foundation/layout/pc;", "Landroidx/compose/ui/e$c;", "d", "(Landroidx/compose/ui/e$c;Z)Landroidx/compose/foundation/layout/pc;", "Landroidx/compose/ui/e;", "f", "(Landroidx/compose/ui/e;Z)Landroidx/compose/foundation/layout/pc;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/WrapContentElement$Companion\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1134:1\n54#2:1135\n59#2:1139\n85#3:1136\n80#3:1138\n90#3:1140\n80#3:1142\n32#4:1137\n32#4:1141\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/WrapContentElement$Companion\n*L\n973#1:1135\n984#1:1139\n973#1:1136\n973#1:1138\n984#1:1140\n984#1:1142\n973#1:1137\n984#1:1141\n*E\n"})
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.ui.unit.r e(e.c cVar, androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.x xVar) {
            return androidx.compose.ui.unit.r.c((((long) 0) << 32) | (4294967295L & ((long) cVar.a(0, (int) (vVar.q() & 4294967295L)))));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.ui.unit.r g(androidx.compose.ui.e eVar, androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.x xVar) {
            androidx.compose.ui.unit.v.f37266b.getClass();
            return androidx.compose.ui.unit.r.c(eVar.a(androidx.compose.ui.unit.v.f37267c, vVar.q(), xVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final androidx.compose.ui.unit.r i(e.b bVar, androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.x xVar) {
            return androidx.compose.ui.unit.r.c((((long) bVar.a(0, (int) (vVar.q() >> 32), xVar)) << 32) | (((long) 0) & 4294967295L));
        }

        @androidx.compose.runtime.a9
        @qd.l
        public final pc d(@qd.l final e.c cVar, boolean z10) {
            return new pc(j2.Vertical, z10, new Function2() { // from class: androidx.compose.foundation.layout.nc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pc.a.e(cVar, (androidx.compose.ui.unit.v) obj, (androidx.compose.ui.unit.x) obj2);
                }
            }, cVar, "wrapContentHeight");
        }

        @androidx.compose.runtime.a9
        @qd.l
        public final pc f(@qd.l final androidx.compose.ui.e eVar, boolean z10) {
            return new pc(j2.Both, z10, new Function2() { // from class: androidx.compose.foundation.layout.oc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pc.a.g(eVar, (androidx.compose.ui.unit.v) obj, (androidx.compose.ui.unit.x) obj2);
                }
            }, eVar, "wrapContentSize");
        }

        @androidx.compose.runtime.a9
        @qd.l
        public final pc h(@qd.l final e.b bVar, boolean z10) {
            return new pc(j2.Horizontal, z10, new Function2() { // from class: androidx.compose.foundation.layout.mc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return pc.a.i(bVar, (androidx.compose.ui.unit.v) obj, (androidx.compose.ui.unit.x) obj2);
                }
            }, bVar, "wrapContentWidth");
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pc(@qd.l j2 j2Var, boolean z10, @qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.x, androidx.compose.ui.unit.r> function2, @qd.l Object obj, @qd.l String str) {
        this.f10333c = j2Var;
        this.f10334d = z10;
        this.f10335e = function2;
        this.f10336f = obj;
        this.f10337g = str;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d(this.f10337g);
        n2Var.b().c("align", this.f10336f);
        n2Var.b().c("unbounded", Boolean.valueOf(this.f10334d));
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public rc a() {
        return new rc(this.f10333c, this.f10334d, this.f10335e);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pc.class != obj.getClass()) {
            return false;
        }
        pc pcVar = (pc) obj;
        return this.f10333c == pcVar.f10333c && this.f10334d == pcVar.f10334d && Intrinsics.g(this.f10336f, pcVar.f10336f);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l rc rcVar) {
        rcVar.mc(this.f10333c);
        rcVar.nc(this.f10334d);
        rcVar.lc(this.f10335e);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f10336f.hashCode() + androidx.compose.animation.y2.a(this.f10334d, this.f10333c.hashCode() * 31, 31);
    }
}