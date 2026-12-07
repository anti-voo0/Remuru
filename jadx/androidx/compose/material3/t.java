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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0017\b\u0002\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0019\u001a\u00020\u0018*\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001f\u001a\u00020\u001d*\u00020\u001b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010+\u001a\u0004\b.\u0010-R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010+\u001a\u0004\b/\u0010-R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010+\u001a\u0004\b0\u0010-R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b1\u0010-R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b2\u0010+\u001a\u0004\b3\u0010-R\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u0010+\u001a\u0004\b2\u0010-¨\u00064"}, d2 = {"Landroidx/compose/material3/t;", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/material3/yo;", "iconPosition", "Lkotlin/Function0;", "", "iconPositionProgress", "indicatorAnimationProgress", "Landroidx/compose/ui/unit/i;", "topIconIndicatorHorizontalPadding", "topIconIndicatorVerticalPadding", "topIconIndicatorToLabelVerticalPadding", "startIconIndicatorHorizontalPadding", "startIconIndicatorVerticalPadding", "startIconToLabelHorizontalPadding", "itemHorizontalPadding", "<init>", "(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;FFFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "e", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "I", "f", "()I", "b", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "c", "h", "d", "F", "n", "()F", "q", "p", "j", "k", "i", "l", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/AnimatedMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1129:1\n563#2,2:1130\n34#2,6:1132\n565#2:1138\n563#2,2:1139\n34#2,6:1141\n565#2:1147\n563#2,2:1153\n34#2,6:1155\n565#2:1161\n563#2,2:1162\n34#2,6:1164\n565#2:1170\n563#2,2:1171\n34#2,6:1173\n565#2:1179\n563#2,2:1180\n34#2,6:1182\n565#2:1188\n68#3:1148\n68#3:1149\n68#3:1150\n49#3:1151\n68#3:1152\n68#3:1189\n49#3:1190\n68#3:1191\n49#3:1192\n*S KotlinDebug\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/AnimatedMeasurePolicy\n*L\n759#1:1130,2\n759#1:1132,6\n759#1:1138\n762#1:1139,2\n762#1:1141,6\n762#1:1147\n787#1:1153,2\n787#1:1155,6\n787#1:1161\n798#1:1162,2\n798#1:1164,6\n798#1:1170\n832#1:1171,2\n832#1:1173,6\n832#1:1179\n834#1:1180,2\n834#1:1182,6\n834#1:1188\n765#1:1148\n767#1:1149\n772#1:1150\n772#1:1151\n776#1:1152\n838#1:1189\n838#1:1190\n842#1:1191\n842#1:1192\n*E\n"})
final class t implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<Float> f27303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function0<Float> f27304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f27305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f27306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f27307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f27308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f27309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f27310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f27311j;

    public /* synthetic */ t(int i10, Function0 function0, Function0 function02, float f10, float f11, float f12, float f13, float f14, float f15, float f16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, function0, function02, f10, f11, f12, f13, f14, f15, f16);
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        androidx.compose.ui.layout.h1 h1Var2 = h1Var;
        float fFloatValue = this.f27304c.invoke().floatValue();
        float fFloatValue2 = this.f27303b.invoke().floatValue();
        long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
        int size = list.size();
        int i10 = 0;
        while (true) {
            String str = "Collection contains no element matching the predicate.";
            if (i10 >= size) {
                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
            }
            androidx.compose.ui.layout.e1 e1Var = list.get(i10);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "icon")) {
                androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(jD);
                List<? extends androidx.compose.ui.layout.e1> list2 = list;
                int size2 = list2.size();
                int i11 = 0;
                while (i11 < size2) {
                    androidx.compose.ui.layout.e1 e1Var2 = list.get(i11);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "label")) {
                        androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(jD);
                        float f10 = 2;
                        int iF8 = h1Var2.f8(this.f27305d * f10) + t2VarZ0.w1();
                        int iF82 = h1Var2.f8(this.f27306e * f10) + t2VarZ0.t1();
                        int iF83 = h1Var2.f8((this.f27308g * f10) + this.f27310i) + t2VarZ02.w1() + t2VarZ0.w1();
                        int iF84 = h1Var2.f8(this.f27309h * f10) + Math.max(t2VarZ0.t1(), t2VarZ02.t1());
                        int iS = androidx.compose.ui.util.f.s(iF8, iF83, fFloatValue2);
                        int iL0 = MathKt.L0(iS * fFloatValue);
                        int iS2 = androidx.compose.ui.util.f.s(iF82, iF84, fFloatValue2);
                        int size3 = list2.size();
                        int i12 = 0;
                        while (i12 < size3) {
                            androidx.compose.ui.layout.e1 e1Var3 = list.get(i12);
                            androidx.compose.ui.layout.t2 t2Var = t2VarZ0;
                            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var3), "indicatorRipple")) {
                                String str2 = str;
                                androidx.compose.ui.layout.t2 t2VarZ03 = e1Var3.Z0(androidx.compose.ui.unit.d.g(jD, androidx.compose.ui.unit.c.f37204b.c(iS, iS2)));
                                int size4 = list2.size();
                                int i13 = 0;
                                while (i13 < size4) {
                                    androidx.compose.ui.layout.e1 e1Var4 = list.get(i13);
                                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var4), "indicator")) {
                                        return sp.b0(h1Var, this.f27302a, this.f27303b, t2VarZ02, t2Var, t2VarZ03, e1Var4.Z0(androidx.compose.ui.unit.d.g(jD, androidx.compose.ui.unit.c.f37204b.c(iL0, iS2))), iF8, jD, this.f27307f, this.f27306e, this.f27305d, this.f27308g, this.f27309h, this.f27310i, this.f27311j);
                                    }
                                    i13++;
                                    t2VarZ03 = t2VarZ03;
                                    t2VarZ02 = t2VarZ02;
                                }
                                throw androidx.compose.material.s2.a(str2);
                            }
                            i12++;
                            str = str;
                            list2 = list2;
                            t2VarZ0 = t2Var;
                        }
                        throw androidx.compose.material.s2.a(str);
                    }
                    i11++;
                    t2VarZ0 = t2VarZ0;
                    h1Var2 = h1Var;
                }
                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
            }
            i10++;
            h1Var2 = h1Var;
        }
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
                        int iY02 = a0Var2.Y0(i10);
                        int i13 = this.f27302a;
                        yo.f29214b.getClass();
                        if (i13 != yo.f29215c) {
                            return iY0 + iY02 + b0Var.f8((this.f27308g * 2) + this.f27310i + this.f27311j);
                        }
                        float f10 = 2;
                        return Math.max(iY02, b0Var.f8((this.f27311j * f10) + (this.f27305d * f10)) + iY0);
                    }
                }
                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
            }
        }
        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
    }

    public final int f() {
        return this.f27302a;
    }

    @qd.l
    public final Function0<Float> g() {
        return this.f27303b;
    }

    @qd.l
    public final Function0<Float> h() {
        return this.f27304c;
    }

    public final float i() {
        return this.f27311j;
    }

    public final float j() {
        return this.f27308g;
    }

    public final float k() {
        return this.f27309h;
    }

    public final float l() {
        return this.f27310i;
    }

    public final float n() {
        return this.f27305d;
    }

    public final float p() {
        return this.f27307f;
    }

    public final float q() {
        return this.f27306e;
    }

    private t(int i10, Function0<Float> function0, Function0<Float> function02, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        this.f27302a = i10;
        this.f27303b = function0;
        this.f27304c = function02;
        this.f27305d = f10;
        this.f27306e = f11;
        this.f27307f = f12;
        this.f27308g = f13;
        this.f27309h = f14;
        this.f27310i = f15;
        this.f27311j = f16;
    }
}