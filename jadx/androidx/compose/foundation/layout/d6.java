package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B&\u0012\u001d\u0010\u0007\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00060\u0002¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u00020\u0010*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R+\u0010\u0007\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/layout/d6;", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/runtime/d9;", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/v5;", "", "Lkotlin/ExtensionFunctionType;", "configState", "<init>", "(Landroidx/compose/runtime/d9;)V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/runtime/d9;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@PublishedApi
@n2
@SourceDebugExtension({"SMAP\nGrid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridMeasurePolicy\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,2182:1\n54#2:2183\n59#2:2185\n85#3:2184\n90#3:2186\n287#4,6:2187\n*S KotlinDebug\n*F\n+ 1 Grid.kt\nandroidx/compose/foundation/layout/GridMeasurePolicy\n*L\n751#1:2183\n752#1:2185\n751#1:2184\n752#1:2186\n776#1:2187,6\n*E\n"})
public final class d6 implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9871b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9<Function1<v5, Unit>> f9872a;

    /* JADX WARN: Multi-variable type inference failed */
    public d6(@qd.l androidx.compose.runtime.d9<? extends Function1<? super v5, Unit>> d9Var) {
        this.f9872a = d9Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(h6 h6Var, x8 x8Var, t2.a aVar) {
        t2.a aVar2;
        int[] iArrC = b6.c(h6Var.b(), h6Var.a());
        int[] iArrC2 = b6.c(h6Var.d(), h6Var.c());
        androidx.collection.n2<y5> n2VarA = x8Var.a();
        Object[] objArr = n2VarA.f6297a;
        int i10 = n2VarA.f6298b;
        int i11 = 0;
        while (i11 < i10) {
            y5 y5Var = (y5) objArr[i11];
            androidx.compose.ui.layout.t2 t2VarG = y5Var.g();
            if (t2VarG != null) {
                aVar2 = aVar;
                t2.a.P(aVar2, t2VarG, y5Var.e() + iArrC[y5Var.b()], iArrC2[y5Var.h()] + y5Var.f(), 0.0f, 4, null);
            } else {
                aVar2 = aVar;
            }
            i11++;
            aVar = aVar2;
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        w5 w5Var = new w5(h1Var, j10, null);
        this.f9872a.getValue().invoke(w5Var);
        final x8 x8VarE = b6.e(list, w5Var.o(), w5Var.z(), w5Var.fb());
        final h6 h6VarB = b6.b(h1Var, x8VarE.a(), w5Var.o(), w5Var.z(), (int) (x8VarE.b() >> 32), (int) (x8VarE.b() & 4294967295L), j10, w5Var.i(), w5Var.w());
        b6.d(x8VarE.a(), h6VarB, h1Var.getLayoutDirection());
        return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.d.i(j10, h6VarB.f()), androidx.compose.ui.unit.d.h(j10, h6VarB.e()), null, new Function1() { // from class: androidx.compose.foundation.layout.c6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return d6.g(h6VarB, x8VarE, (t2.a) obj);
            }
        }, 4, null);
    }
}