package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContextMenuPopupPositionProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001BQ\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eBM\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012:\b\u0002\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u0010J/\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019RF\u0010\f\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/contextmenu/o;", "Landroidx/compose/ui/window/v;", "Lkotlin/Function0;", "Landroidx/compose/ui/unit/r;", "anchorPositionBlock", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "position", "Landroidx/compose/ui/unit/t;", "menuBounds", "", "onPositionCalculated", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "anchorPosition", "(JLkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "popupContentSize", "a", "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J", "Lkotlin/jvm/functions/Function0;", "b", "Lkotlin/jvm/functions/Function2;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nContextMenuPopupPositionProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextMenuPopupPositionProvider.kt\nandroidx/compose/foundation/contextmenu/ContextMenuPopupPositionProvider\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,159:1\n54#2:160\n54#2:162\n59#2:164\n59#2:166\n85#3:161\n85#3:163\n90#3:165\n90#3:167\n80#3:169\n32#4:168\n*S KotlinDebug\n*F\n+ 1 ContextMenuPopupPositionProvider.kt\nandroidx/compose/foundation/contextmenu/ContextMenuPopupPositionProvider\n*L\n80#1:160\n81#1:162\n87#1:164\n88#1:166\n80#1:161\n81#1:163\n87#1:165\n88#1:167\n76#1:169\n76#1:168\n*E\n"})
public final class o implements androidx.compose.ui.window.v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7925c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<androidx.compose.ui.unit.r> f7926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Function2<androidx.compose.ui.unit.r, androidx.compose.ui.unit.t, Unit> f7927b;

    public /* synthetic */ o(long j10, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (Function2<? super androidx.compose.ui.unit.r, ? super androidx.compose.ui.unit.t, Unit>) ((i10 & 2) != 0 ? null : function2));
    }

    public static androidx.compose.ui.unit.r b(long j10) {
        return androidx.compose.ui.unit.r.c(j10);
    }

    private static final androidx.compose.ui.unit.r c(long j10) {
        return androidx.compose.ui.unit.r.c(j10);
    }

    @Override // androidx.compose.ui.window.v
    public long a(@qd.l androidx.compose.ui.unit.t tVar, long j10, @qd.l androidx.compose.ui.unit.x xVar, long j11) {
        long jX = this.f7926a.invoke().x();
        long jB = (((long) p.b(tVar.t() + ((int) (jX >> 32)), (int) (j11 >> 32), (int) (j10 >> 32), xVar == androidx.compose.ui.unit.x.Ltr)) << 32) | (((long) p.c(tVar.B() + ((int) (jX & 4294967295L)), (int) (j11 & 4294967295L), (int) (j10 & 4294967295L), false, 8, null)) & 4294967295L);
        Function2<androidx.compose.ui.unit.r, androidx.compose.ui.unit.t, Unit> function2 = this.f7927b;
        if (function2 != null) {
            function2.invoke(androidx.compose.ui.unit.r.c(jX), androidx.compose.ui.unit.u.b(jB, j11));
        }
        return jB;
    }

    public /* synthetic */ o(long j10, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, (Function2<? super androidx.compose.ui.unit.r, ? super androidx.compose.ui.unit.t, Unit>) function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o(@qd.l Function0<androidx.compose.ui.unit.r> function0, @qd.m Function2<? super androidx.compose.ui.unit.r, ? super androidx.compose.ui.unit.t, Unit> function2) {
        this.f7926a = function0;
        this.f7927b = function2;
    }

    public /* synthetic */ o(Function0 function0, Function2 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((Function0<androidx.compose.ui.unit.r>) function0, (Function2<? super androidx.compose.ui.unit.r, ? super androidx.compose.ui.unit.t, Unit>) ((i10 & 2) != 0 ? null : function2));
    }

    private o(final long j10, Function2<? super androidx.compose.ui.unit.r, ? super androidx.compose.ui.unit.t, Unit> function2) {
        this((Function0<androidx.compose.ui.unit.r>) new Function0() { // from class: androidx.compose.foundation.contextmenu.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return androidx.compose.ui.unit.r.c(j10);
            }
        }, function2);
    }
}