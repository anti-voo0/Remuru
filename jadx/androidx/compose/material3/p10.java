package androidx.compose.material3;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: NavigationItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ)\u0010\u0012\u001a\u00020\u0011*\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u00020\u0016*\u00020\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001b\u001a\u00020\u0016*\u00020\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b%\u0010\"¨\u0006&"}, d2 = {"Landroidx/compose/material3/p10;", "Landroidx/compose/ui/layout/f1;", "Lkotlin/Function0;", "", "indicatorAnimationProgress", "Landroidx/compose/ui/unit/i;", "indicatorHorizontalPadding", "indicatorVerticalPadding", "startIconToLabelHorizontalPadding", "<init>", "(Lkotlin/jvm/functions/Function0;FFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "e", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "width", "d", "Lkotlin/jvm/functions/Function0;", "f", "()Lkotlin/jvm/functions/Function0;", "b", "F", "g", "()F", "c", "h", "i", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/StartIconMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1129:1\n563#2,2:1130\n34#2,6:1132\n565#2:1138\n563#2,2:1139\n34#2,6:1141\n565#2:1147\n563#2,2:1151\n34#2,6:1153\n565#2:1159\n563#2,2:1160\n34#2,6:1162\n565#2:1168\n563#2,2:1169\n34#2,6:1171\n565#2:1177\n563#2,2:1178\n34#2,6:1180\n565#2:1186\n563#2,2:1189\n34#2,6:1191\n565#2:1197\n563#2,2:1198\n34#2,6:1200\n565#2:1206\n68#3:1148\n49#3:1149\n68#3:1150\n68#3:1187\n49#3:1188\n68#3:1207\n*S KotlinDebug\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/StartIconMeasurePolicy\n*L\n661#1:1130,2\n661#1:1132,6\n661#1:1138\n666#1:1139,2\n666#1:1141,6\n666#1:1147\n685#1:1151,2\n685#1:1153,6\n685#1:1159\n693#1:1160,2\n693#1:1162,6\n693#1:1168\n715#1:1169,2\n715#1:1171,6\n715#1:1177\n717#1:1178,2\n717#1:1180,6\n717#1:1186\n729#1:1189,2\n729#1:1191,6\n729#1:1197\n731#1:1198,2\n731#1:1200,6\n731#1:1206\n677#1:1148\n677#1:1149\n680#1:1150\n719#1:1187\n719#1:1188\n732#1:1207\n*E\n"})
final class p10 implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<Float> f25788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f25789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f25790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f25791d;

    public /* synthetic */ p10(Function0 function0, float f10, float f11, float f12, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, f10, f11, f12);
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        androidx.compose.ui.layout.h1 h1Var2 = h1Var;
        float fFloatValue = this.f25788a.invoke().floatValue();
        long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            androidx.compose.ui.layout.e1 e1Var = list.get(i10);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "icon")) {
                androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(jD);
                List<? extends androidx.compose.ui.layout.e1> list2 = list;
                int size2 = list2.size();
                int i11 = 0;
                while (i11 < size2) {
                    androidx.compose.ui.layout.e1 e1Var2 = list.get(i11);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "label")) {
                        androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(androidx.compose.ui.unit.d.r(jD, -(h1Var2.f8(this.f25791d) + t2VarZ0.w1()), 0, 2, null));
                        float f10 = 2;
                        int iF8 = h1Var2.f8((this.f25789b * f10) + this.f25791d) + t2VarZ02.w1() + t2VarZ0.w1();
                        int iF82 = h1Var2.f8(this.f25790c * f10) + Math.max(t2VarZ0.t1(), t2VarZ02.t1());
                        int iL0 = MathKt.L0(iF8 * fFloatValue);
                        int size3 = list2.size();
                        int i12 = 0;
                        while (i12 < size3) {
                            androidx.compose.ui.layout.e1 e1Var3 = list.get(i12);
                            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var3), "indicatorRipple")) {
                                androidx.compose.ui.layout.t2 t2VarZ03 = e1Var3.Z0(androidx.compose.ui.unit.d.g(jD, androidx.compose.ui.unit.c.f37204b.c(iF8, iF82)));
                                int size4 = list2.size();
                                int i13 = 0;
                                while (i13 < size4) {
                                    androidx.compose.ui.layout.e1 e1Var4 = list.get(i13);
                                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var4), "indicator")) {
                                        return sp.g0(h1Var, t2VarZ02, t2VarZ0, t2VarZ03, e1Var4.Z0(androidx.compose.ui.unit.d.g(jD, androidx.compose.ui.unit.c.f37204b.c(iL0, iF82))), j10, this.f25791d);
                                    }
                                    i13++;
                                    t2VarZ0 = t2VarZ0;
                                    t2VarZ03 = t2VarZ03;
                                    t2VarZ02 = t2VarZ02;
                                }
                                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                            }
                            i12++;
                            t2VarZ0 = t2VarZ0;
                        }
                        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                    }
                    i11++;
                    h1Var2 = h1Var;
                }
                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
            }
            i10++;
            h1Var2 = h1Var;
        }
        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.f1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.ui.layout.a0 a0Var = list.get(i11);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var), "icon")) {
                int iR0 = a0Var.r0(i10);
                int size2 = list.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    androidx.compose.ui.layout.a0 a0Var2 = list.get(i12);
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var2), "label")) {
                        return Math.max(iR0, a0Var2.r0(i10)) + b0Var.f8(this.f25790c * 2);
                    }
                }
                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
            }
        }
        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.f1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.ui.layout.a0 a0Var = list.get(i11);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var), "icon")) {
                int iY0 = a0Var.Y0(i10);
                int size2 = list.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    androidx.compose.ui.layout.a0 a0Var2 = list.get(i12);
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var2), "label")) {
                        return iY0 + a0Var2.Y0(i10) + b0Var.f8((this.f25789b * 2) + this.f25791d);
                    }
                }
                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
            }
        }
        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
    }

    @qd.l
    public final Function0<Float> f() {
        return this.f25788a;
    }

    public final float g() {
        return this.f25789b;
    }

    public final float h() {
        return this.f25790c;
    }

    public final float i() {
        return this.f25791d;
    }

    private p10(Function0<Float> function0, float f10, float f11, float f12) {
        this.f25788a = function0;
        this.f25789b = f10;
        this.f25790c = f11;
        this.f25791d = f12;
    }
}