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
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0015\u001a\u00020\u0014*\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001b\u001a\u00020\u0019*\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b(\u0010'R\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b+\u0010'¨\u0006,"}, d2 = {"Landroidx/compose/material3/ha0;", "Landroidx/compose/ui/layout/f1;", "", "hasLabel", "Lkotlin/Function0;", "", "indicatorAnimationProgress", "Landroidx/compose/ui/unit/i;", "indicatorHorizontalPadding", "indicatorVerticalPadding", "indicatorToLabelVerticalPadding", "topIconItemVerticalPadding", "<init>", "(ZLkotlin/jvm/functions/Function0;FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "width", "d", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "Z", "f", "()Z", "b", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "c", "F", "h", "()F", "j", "e", "i", "k", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/TopIconOrIconOnlyMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1129:1\n563#2,2:1130\n34#2,6:1132\n565#2:1138\n563#2,2:1143\n34#2,6:1145\n565#2:1151\n563#2,2:1152\n34#2,6:1154\n565#2:1160\n563#2,2:1161\n34#2,6:1163\n565#2:1169\n563#2,2:1170\n34#2,6:1172\n565#2:1178\n117#2,2:1179\n34#2,6:1181\n119#2:1187\n68#3:1139\n68#3:1140\n68#3:1141\n68#3:1142\n68#3:1188\n68#3:1189\n49#3:1190\n*S KotlinDebug\n*F\n+ 1 NavigationItem.kt\nandroidx/compose/material3/TopIconOrIconOnlyMeasurePolicy\n*L\n570#1:1130,2\n570#1:1132,6\n570#1:1138\n583#1:1143,2\n583#1:1145,6\n583#1:1151\n591#1:1152,2\n591#1:1154,6\n591#1:1160\n603#1:1161,2\n603#1:1163,6\n603#1:1169\n632#1:1170,2\n632#1:1172,6\n632#1:1178\n635#1:1179,2\n635#1:1181,6\n635#1:1187\n573#1:1139\n574#1:1140\n578#1:1141\n579#1:1142\n638#1:1188\n639#1:1189\n638#1:1190\n*E\n"})
final class ha0 implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f22480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<Float> f22481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f22482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f22483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f22484e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f22485f;

    public /* synthetic */ ha0(boolean z10, Function0 function0, float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, function0, f10, f11, f12, f13);
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        androidx.compose.ui.layout.h1 h1Var2 = h1Var;
        float fFloatValue = this.f22481b.invoke().floatValue();
        long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            androidx.compose.ui.layout.e1 e1Var = list.get(i10);
            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "icon")) {
                float f10 = 2;
                androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.d.q(jD, -h1Var2.f8(this.f22482c * f10), -h1Var2.f8(this.f22483d * f10)));
                int iF8 = h1Var2.f8(this.f22482c * f10) + t2VarZ0.w1();
                int iF82 = h1Var2.f8(this.f22483d * f10) + t2VarZ0.t1();
                int iL0 = MathKt.L0(iF8 * fFloatValue);
                List<? extends androidx.compose.ui.layout.e1> list2 = list;
                int size2 = list2.size();
                int i11 = 0;
                while (i11 < size2) {
                    androidx.compose.ui.layout.e1 e1Var2 = list.get(i11);
                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "indicatorRipple")) {
                        androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(androidx.compose.ui.unit.d.g(jD, androidx.compose.ui.unit.c.f37204b.c(iF8, iF82)));
                        int size3 = list2.size();
                        int i12 = 0;
                        while (i12 < size3) {
                            androidx.compose.ui.layout.e1 e1Var3 = list.get(i12);
                            if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var3), "indicator")) {
                                androidx.compose.ui.layout.t2 t2VarZ03 = e1Var3.Z0(androidx.compose.ui.unit.d.g(jD, androidx.compose.ui.unit.c.f37204b.c(iL0, iF82)));
                                if (!this.f22480a) {
                                    return sp.e0(h1Var2, t2VarZ0, t2VarZ02, t2VarZ03, j10);
                                }
                                int size4 = list2.size();
                                int i13 = 0;
                                while (i13 < size4) {
                                    androidx.compose.ui.layout.e1 e1Var4 = list.get(i13);
                                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var4), "label")) {
                                        return sp.i0(h1Var2, e1Var4.Z0(androidx.compose.ui.unit.d.r(jD, 0, -(h1Var2.f8(this.f22484e) + t2VarZ03.t1()), 1, null)), t2VarZ0, t2VarZ02, t2VarZ03, j10, this.f22484e, this.f22483d, this.f22485f);
                                    }
                                    i13++;
                                    t2VarZ0 = t2VarZ0;
                                    t2VarZ03 = t2VarZ03;
                                    t2VarZ02 = t2VarZ02;
                                    h1Var2 = h1Var;
                                }
                                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                            }
                            i12++;
                            t2VarZ0 = t2VarZ0;
                            h1Var2 = h1Var;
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
        androidx.compose.ui.layout.a0 a0Var;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            androidx.compose.ui.layout.a0 a0Var2 = list.get(i11);
            if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var2), "icon")) {
                int iR0 = a0Var2.r0(i10);
                int size2 = list.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size2) {
                        a0Var = null;
                        break;
                    }
                    a0Var = list.get(i12);
                    if (Intrinsics.g(androidx.compose.material3.internal.u2.b(a0Var), "label")) {
                        break;
                    }
                    i12++;
                }
                androidx.compose.ui.layout.a0 a0Var3 = a0Var;
                int iR02 = a0Var3 != null ? a0Var3.r0(i10) : 0;
                float f10 = 2;
                return iR0 + iR02 + b0Var.f8((this.f22483d * f10) + (this.f22485f * f10) + this.f22484e);
            }
        }
        throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
    }

    public final boolean f() {
        return this.f22480a;
    }

    @qd.l
    public final Function0<Float> g() {
        return this.f22481b;
    }

    public final float h() {
        return this.f22482c;
    }

    public final float i() {
        return this.f22484e;
    }

    public final float j() {
        return this.f22483d;
    }

    public final float k() {
        return this.f22485f;
    }

    private ha0(boolean z10, Function0<Float> function0, float f10, float f11, float f12, float f13) {
        this.f22480a = z10;
        this.f22481b = function0;
        this.f22482c = f10;
        this.f22483d = f11;
        this.f22484e = f12;
        this.f22485f = f13;
    }
}