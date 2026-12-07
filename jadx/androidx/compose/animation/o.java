package androidx.compose.animation;

import androidx.compose.ui.layout.t2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimatedVisibility.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u0018\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\"\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/compose/animation/o;", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/animation/r;", "scope", "<init>", "(Landroidx/compose/animation/r;)V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "c", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "width", "b", "e", "d", "Landroidx/compose/animation/r;", "g", "()Landroidx/compose/animation/r;", "", "Z", "f", "()Z", "h", "(Z)V", "hasLookaheadOccurred", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedEnterExitMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,877:1\n151#2,2:878\n35#2,5:880\n153#2:885\n345#2,7:890\n345#2,7:897\n345#2,7:904\n345#2,7:911\n30#3:886\n30#3:888\n80#4:887\n80#4:889\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedEnterExitMeasurePolicy\n*L\n805#1:878,2\n805#1:880,5\n805#1:885\n825#1:890,7\n830#1:897,7\n835#1:904,7\n840#1:911,7\n814#1:886\n817#1:888\n814#1:887\n817#1:889\n*E\n"})
final class o implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r f7438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7439b;

    /* JADX INFO: compiled from: AnimatedVisibility.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedEnterExitMeasurePolicy$measure$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,877:1\n35#2,5:878\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedEnterExitMeasurePolicy$measure$1\n*L\n819#1:878,5\n*E\n"})
    static final class a extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<androidx.compose.ui.layout.t2> f7440b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(List<? extends androidx.compose.ui.layout.t2> list) {
            super(1);
            this.f7440b = list;
        }

        public final void d(t2.a aVar) {
            List<androidx.compose.ui.layout.t2> list = this.f7440b;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                t2.a.P(aVar, list.get(i10), 0, 0, 0.0f, 4, null);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    public o(@qd.l r rVar) {
        this.f7438a = rVar;
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.layout.t2 t2VarZ0 = list.get(i10).Z0(j10);
            iMax = Math.max(iMax, t2VarZ0.w1());
            iMax2 = Math.max(iMax2, t2VarZ0.t1());
            arrayList.add(t2VarZ0);
        }
        if (h1Var.M7()) {
            this.f7439b = true;
            this.f7438a.a().setValue(androidx.compose.ui.unit.v.b((4294967295L & ((long) iMax2)) | (((long) iMax) << 32)));
        } else if (!this.f7439b) {
            this.f7438a.a().setValue(androidx.compose.ui.unit.v.b((4294967295L & ((long) iMax2)) | (((long) iMax) << 32)));
        }
        return androidx.compose.ui.layout.h1.h8(h1Var, iMax, iMax2, null, new a(arrayList), 4, null);
    }

    @Override // androidx.compose.ui.layout.f1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int iK0 = list.get(0).K0(i10);
        int iL = CollectionsKt.L(list);
        int i11 = 1;
        if (1 <= iL) {
            while (true) {
                int iK02 = list.get(i11).K0(i10);
                if (iK02 > iK0) {
                    iK0 = iK02;
                }
                if (i11 == iL) {
                    break;
                }
                i11++;
            }
        }
        return iK0;
    }

    @Override // androidx.compose.ui.layout.f1
    public int c(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int iU0 = list.get(0).U0(i10);
        int iL = CollectionsKt.L(list);
        int i11 = 1;
        if (1 <= iL) {
            while (true) {
                int iU02 = list.get(i11).U0(i10);
                if (iU02 > iU0) {
                    iU0 = iU02;
                }
                if (i11 == iL) {
                    break;
                }
                i11++;
            }
        }
        return iU0;
    }

    @Override // androidx.compose.ui.layout.f1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int iR0 = list.get(0).r0(i10);
        int iL = CollectionsKt.L(list);
        int i11 = 1;
        if (1 <= iL) {
            while (true) {
                int iR02 = list.get(i11).r0(i10);
                if (iR02 > iR0) {
                    iR0 = iR02;
                }
                if (i11 == iL) {
                    break;
                }
                i11++;
            }
        }
        return iR0;
    }

    @Override // androidx.compose.ui.layout.f1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int iY0 = list.get(0).Y0(i10);
        int iL = CollectionsKt.L(list);
        int i11 = 1;
        if (1 <= iL) {
            while (true) {
                int iY02 = list.get(i11).Y0(i10);
                if (iY02 > iY0) {
                    iY0 = iY02;
                }
                if (i11 == iL) {
                    break;
                }
                i11++;
            }
        }
        return iY0;
    }

    public final boolean f() {
        return this.f7439b;
    }

    @qd.l
    public final r g() {
        return this.f7438a;
    }

    public final void h(boolean z10) {
        this.f7439b = z10;
    }
}