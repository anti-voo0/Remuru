package androidx.compose.animation;

import androidx.compose.animation.n;
import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnimatedContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u0018\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/animation/j;", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/animation/n;", "rootScope", "<init>", "(Landroidx/compose/animation/n;)V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "c", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "width", "b", "e", "d", "Landroidx/compose/animation/n;", "f", "()Landroidx/compose/animation/n;", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,959:1\n71#2,3:960\n75#2:965\n71#2,5:966\n321#2,7:1005\n321#2,7:1012\n321#2,7:1019\n321#2,7:1026\n30#3:963\n30#3:1003\n80#4:964\n85#4:972\n90#4:988\n80#4:1004\n54#5:971\n59#5:987\n14151#6,14:973\n14151#6,14:989\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy\n*L\n888#1:960,3\n888#1:965\n901#1:966,5\n942#1:1005,7\n947#1:1012,7\n952#1:1019,7\n957#1:1026,7\n895#1:963\n920#1:1003\n895#1:964\n908#1:972\n914#1:988\n920#1:1004\n908#1:971\n914#1:987\n910#1:973,14\n916#1:989,14\n*E\n"})
final class j implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n<?> f7250a;

    /* JADX INFO: compiled from: AnimatedContent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy$measure$3\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,959:1\n13472#2:960\n13473#2:965\n30#3:961\n30#3:963\n80#4:962\n80#4:964\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy$measure$3\n*L\n925#1:960\n925#1:965\n929#1:961\n930#1:963\n929#1:962\n930#1:964\n*E\n"})
    static final class a extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2[] f7251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f7252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f7253d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f7254e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.layout.t2[] t2VarArr, j jVar, int i10, int i11) {
            super(1);
            this.f7251b = t2VarArr;
            this.f7252c = jVar;
            this.f7253d = i10;
            this.f7254e = i11;
        }

        public final void d(t2.a aVar) {
            androidx.compose.ui.layout.t2[] t2VarArr = this.f7251b;
            j jVar = this.f7252c;
            int i10 = this.f7253d;
            int i11 = this.f7254e;
            for (androidx.compose.ui.layout.t2 t2Var : t2VarArr) {
                if (t2Var != null) {
                    long jA = jVar.f().g().a((((long) t2Var.w1()) << 32) | (((long) t2Var.t1()) & 4294967295L), (((long) i10) << 32) | (((long) i11) & 4294967295L), androidx.compose.ui.unit.x.Ltr);
                    t2.a.P(aVar, t2Var, (int) (jA >> 32), (int) (jA & 4294967295L), 0.0f, 4, null);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    public j(@qd.l n<?> nVar) {
        this.f7250a = nVar;
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        int i10;
        androidx.compose.ui.layout.t2 t2Var;
        androidx.compose.ui.layout.t2 t2Var2;
        int iW1;
        int iT1;
        int size = list.size();
        androidx.compose.ui.layout.t2[] t2VarArr = new androidx.compose.ui.layout.t2[size];
        androidx.compose.ui.unit.v.f37266b.getClass();
        long j11 = androidx.compose.ui.unit.v.f37267c;
        List<? extends androidx.compose.ui.layout.e1> list2 = list;
        int size2 = list2.size();
        int i11 = 0;
        while (true) {
            i10 = 1;
            t2Var = null;
            if (i11 >= size2) {
                break;
            }
            androidx.compose.ui.layout.e1 e1Var = list.get(i11);
            Object objI = e1Var.i();
            n.a aVar = objI instanceof n.a ? (n.a) objI : null;
            if (aVar != null && aVar.a()) {
                androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
                long jW1 = (((long) t2VarZ0.w1()) << 32) | (((long) t2VarZ0.t1()) & 4294967295L);
                Unit unit = Unit.f107790a;
                t2VarArr[i11] = t2VarZ0;
                j11 = jW1;
            }
            i11++;
        }
        int size3 = list2.size();
        for (int i12 = 0; i12 < size3; i12++) {
            androidx.compose.ui.layout.e1 e1Var2 = list.get(i12);
            if (t2VarArr[i12] == null) {
                t2VarArr[i12] = e1Var2.Z0(j10);
            }
        }
        if (h1Var.M7()) {
            iW1 = (int) (j11 >> 32);
        } else {
            if (size == 0) {
                t2Var2 = null;
            } else {
                t2Var2 = t2VarArr[0];
                int iOe = ArraysKt.Oe(t2VarArr);
                if (iOe != 0) {
                    int iW12 = t2Var2 != null ? t2Var2.w1() : 0;
                    if (1 <= iOe) {
                        int i13 = 1;
                        while (true) {
                            androidx.compose.ui.layout.t2 t2Var3 = t2VarArr[i13];
                            int iW13 = t2Var3 != null ? t2Var3.w1() : 0;
                            if (iW12 < iW13) {
                                t2Var2 = t2Var3;
                                iW12 = iW13;
                            }
                            if (i13 == iOe) {
                                break;
                            }
                            i13++;
                        }
                    }
                }
            }
            iW1 = t2Var2 != null ? t2Var2.w1() : 0;
        }
        if (h1Var.M7()) {
            iT1 = (int) (j11 & 4294967295L);
        } else {
            if (size != 0) {
                t2Var = t2VarArr[0];
                int iOe2 = ArraysKt.Oe(t2VarArr);
                if (iOe2 != 0) {
                    int iT12 = t2Var != null ? t2Var.t1() : 0;
                    if (1 <= iOe2) {
                        while (true) {
                            androidx.compose.ui.layout.t2 t2Var4 = t2VarArr[i10];
                            int iT13 = t2Var4 != null ? t2Var4.t1() : 0;
                            if (iT12 < iT13) {
                                t2Var = t2Var4;
                                iT12 = iT13;
                            }
                            if (i10 == iOe2) {
                                break;
                            }
                            i10++;
                        }
                    }
                }
            }
            iT1 = t2Var != null ? t2Var.t1() : 0;
        }
        if (!h1Var.M7()) {
            this.f7250a.D((((long) iW1) << 32) | (((long) iT1) & 4294967295L));
        }
        return androidx.compose.ui.layout.h1.h8(h1Var, iW1, iT1, null, new a(t2VarArr, this, iW1, iT1), 4, null);
    }

    @Override // androidx.compose.ui.layout.f1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.get(0).K0(i10));
            int iL = CollectionsKt.L(list);
            int i11 = 1;
            if (1 <= iL) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).K0(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iL) {
                        break;
                    }
                    i11++;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.f1
    public int c(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.get(0).U0(i10));
            int iL = CollectionsKt.L(list);
            int i11 = 1;
            if (1 <= iL) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).U0(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iL) {
                        break;
                    }
                    i11++;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.f1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.get(0).r0(i10));
            int iL = CollectionsKt.L(list);
            int i11 = 1;
            if (1 <= iL) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).r0(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iL) {
                        break;
                    }
                    i11++;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.f1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        Integer numValueOf;
        if (list.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(list.get(0).Y0(i10));
            int iL = CollectionsKt.L(list);
            int i11 = 1;
            if (1 <= iL) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).Y0(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iL) {
                        break;
                    }
                    i11++;
                }
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @qd.l
    public final n<?> f() {
        return this.f7250a;
    }
}