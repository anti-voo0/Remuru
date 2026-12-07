package androidx.compose.material3;

import androidx.compose.material3.oj;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\u000f\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\t\u001a\u00020\b2,\u0010\u000e\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\b\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J]\u0010\u0012\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\u0011\u001a\u00020\b2,\u0010\u000e\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\b\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J/\u0010\u0018\u001a\u00020\u0017*\u00020\u00132\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00050\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010\u001a\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\u001c\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ/\u0010\u001d\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ/\u0010\u001e\u001a\u00020\b*\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001b¨\u0006\u001f"}, d2 = {"Landroidx/compose/material3/nj;", "Landroidx/compose/ui/layout/m1;", "<init>", "()V", "Landroidx/compose/ui/layout/b0;", "", "Landroidx/compose/ui/layout/a0;", "measurables", "", "height", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lkotlin/ExtensionFunctionType;", "intrinsicMeasure", "g", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "width", "f", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "d", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "e", "b", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemMeasurePolicy\n+ 2 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,769:1\n49#2:770\n68#2:771\n68#2:772\n49#2:773\n49#2:774\n68#2:775\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemMeasurePolicy\n*L\n208#1:770\n238#1:771\n294#1:772\n371#1:773\n390#1:774\n428#1:775\n*E\n"})
final class nj implements androidx.compose.ui.layout.m1 {

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function2<androidx.compose.ui.layout.a0, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f25188a = new a();

        a() {
            super(2, androidx.compose.ui.layout.a0.class, "maxIntrinsicHeight", "maxIntrinsicHeight(I)I", 0);
        }

        public final Integer i(androidx.compose.ui.layout.a0 a0Var, int i10) {
            return Integer.valueOf(a0Var.r0(i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.a0 a0Var, Integer num) {
            return i(a0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class b extends FunctionReferenceImpl implements Function2<androidx.compose.ui.layout.a0, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f25189a = new b();

        b() {
            super(2, androidx.compose.ui.layout.a0.class, "maxIntrinsicWidth", "maxIntrinsicWidth(I)I", 0);
        }

        public final Integer i(androidx.compose.ui.layout.a0 a0Var, int i10) {
            return Integer.valueOf(a0Var.Y0(i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.a0 a0Var, Integer num) {
            return i(a0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class c extends FunctionReferenceImpl implements Function2<androidx.compose.ui.layout.a0, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f25190a = new c();

        c() {
            super(2, androidx.compose.ui.layout.a0.class, "minIntrinsicHeight", "minIntrinsicHeight(I)I", 0);
        }

        public final Integer i(androidx.compose.ui.layout.a0 a0Var, int i10) {
            return Integer.valueOf(a0Var.K0(i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.a0 a0Var, Integer num) {
            return i(a0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: ListItem.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class d extends FunctionReferenceImpl implements Function2<androidx.compose.ui.layout.a0, Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f25191a = new d();

        d() {
            super(2, androidx.compose.ui.layout.a0.class, "minIntrinsicWidth", "minIntrinsicWidth(I)I", 0);
        }

        public final Integer i(androidx.compose.ui.layout.a0 a0Var, int i10) {
            return Integer.valueOf(a0Var.U0(i10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Integer invoke(androidx.compose.ui.layout.a0 a0Var, Integer num) {
            return i(a0Var, num.intValue());
        }
    }

    private final int f(androidx.compose.ui.layout.b0 b0Var, List<? extends List<? extends androidx.compose.ui.layout.a0>> list, int i10, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2) {
        int iIntValue;
        int iIntValue2;
        List<? extends androidx.compose.ui.layout.a0> list2 = list.get(0);
        List<? extends androidx.compose.ui.layout.a0> list3 = list.get(1);
        List<? extends androidx.compose.ui.layout.a0> list4 = list.get(2);
        List<? extends androidx.compose.ui.layout.a0> list5 = list.get(3);
        List<? extends androidx.compose.ui.layout.a0> list6 = list.get(4);
        int iD = androidx.compose.material3.internal.u2.d(i10, b0Var.f8(mj.x() + mj.z()));
        androidx.compose.ui.layout.a0 a0Var = (androidx.compose.ui.layout.a0) CollectionsKt.L2(list5);
        if (a0Var != null) {
            iIntValue = function2.invoke(a0Var, Integer.valueOf(iD)).intValue();
            iD = androidx.compose.material3.internal.u2.d(iD, a0Var.Y0(Integer.MAX_VALUE));
        } else {
            iIntValue = 0;
        }
        androidx.compose.ui.layout.a0 a0Var2 = (androidx.compose.ui.layout.a0) CollectionsKt.L2(list6);
        if (a0Var2 != null) {
            iIntValue2 = function2.invoke(a0Var2, Integer.valueOf(iD)).intValue();
            iD = androidx.compose.material3.internal.u2.d(iD, a0Var2.Y0(Integer.MAX_VALUE));
        } else {
            iIntValue2 = 0;
        }
        androidx.compose.ui.layout.a0 a0Var3 = (androidx.compose.ui.layout.a0) CollectionsKt.L2(list3);
        int iIntValue3 = a0Var3 != null ? function2.invoke(a0Var3, Integer.valueOf(iD)).intValue() : 0;
        androidx.compose.ui.layout.a0 a0Var4 = (androidx.compose.ui.layout.a0) CollectionsKt.L2(list2);
        int iIntValue4 = a0Var4 != null ? function2.invoke(a0Var4, Integer.valueOf(iD)).intValue() : 0;
        androidx.compose.ui.layout.a0 a0Var5 = (androidx.compose.ui.layout.a0) CollectionsKt.L2(list4);
        int iIntValue5 = a0Var5 != null ? function2.invoke(a0Var5, Integer.valueOf(iD)).intValue() : 0;
        int iD2 = oj.f25658b.d(iIntValue3 > 0, iIntValue5 > 0, mj.q(b0Var, iIntValue5));
        return mj.o(b0Var, iIntValue, iIntValue2, iIntValue4, iIntValue3, iIntValue5, iD2, b0Var.f8(mj.s(iD2) * 2), androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null));
    }

    private final int g(androidx.compose.ui.layout.b0 b0Var, List<? extends List<? extends androidx.compose.ui.layout.a0>> list, int i10, Function2<? super androidx.compose.ui.layout.a0, ? super Integer, Integer> function2) {
        List<? extends androidx.compose.ui.layout.a0> list2 = list.get(0);
        List<? extends androidx.compose.ui.layout.a0> list3 = list.get(1);
        List<? extends androidx.compose.ui.layout.a0> list4 = list.get(2);
        List<? extends androidx.compose.ui.layout.a0> list5 = list.get(3);
        List<? extends androidx.compose.ui.layout.a0> list6 = list.get(4);
        androidx.compose.ui.layout.a0 a0Var = (androidx.compose.ui.layout.a0) CollectionsKt.L2(list5);
        int iIntValue = a0Var != null ? function2.invoke(a0Var, Integer.valueOf(i10)).intValue() : 0;
        androidx.compose.ui.layout.a0 a0Var2 = (androidx.compose.ui.layout.a0) CollectionsKt.L2(list6);
        int iIntValue2 = a0Var2 != null ? function2.invoke(a0Var2, Integer.valueOf(i10)).intValue() : 0;
        androidx.compose.ui.layout.a0 a0Var3 = (androidx.compose.ui.layout.a0) CollectionsKt.L2(list2);
        int iIntValue3 = a0Var3 != null ? function2.invoke(a0Var3, Integer.valueOf(i10)).intValue() : 0;
        androidx.compose.ui.layout.a0 a0Var4 = (androidx.compose.ui.layout.a0) CollectionsKt.L2(list3);
        int iIntValue4 = a0Var4 != null ? function2.invoke(a0Var4, Integer.valueOf(i10)).intValue() : 0;
        androidx.compose.ui.layout.a0 a0Var5 = (androidx.compose.ui.layout.a0) CollectionsKt.L2(list4);
        return mj.p(b0Var, iIntValue, iIntValue2, iIntValue3, iIntValue4, a0Var5 != null ? function2.invoke(a0Var5, Integer.valueOf(i10)).intValue() : 0, b0Var.f8(mj.x() + mj.z()), androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null));
    }

    @Override // androidx.compose.ui.layout.m1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends List<? extends androidx.compose.ui.layout.e1>> list, long j10) {
        long j11;
        androidx.compose.ui.layout.t2 t2VarZ0;
        androidx.compose.ui.layout.t2 t2Var;
        long j12;
        androidx.compose.ui.layout.t2 t2VarZ02;
        List<? extends androidx.compose.ui.layout.e1> list2 = list.get(0);
        List<? extends androidx.compose.ui.layout.e1> list3 = list.get(1);
        List<? extends androidx.compose.ui.layout.e1> list4 = list.get(2);
        List<? extends androidx.compose.ui.layout.e1> list5 = list.get(3);
        List<? extends androidx.compose.ui.layout.e1> list6 = list.get(4);
        long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
        float fZ = mj.z();
        float fX = mj.x();
        int iF8 = h1Var.f8(fZ + fX);
        androidx.compose.ui.layout.e1 e1Var = (androidx.compose.ui.layout.e1) CollectionsKt.L2(list5);
        int iU0 = e1Var != null ? e1Var.U0(androidx.compose.ui.unit.c.o(j10)) : 0;
        androidx.compose.ui.layout.e1 e1Var2 = (androidx.compose.ui.layout.e1) CollectionsKt.L2(list6);
        int iD = androidx.compose.material3.internal.u2.d(androidx.compose.ui.unit.c.p(jD), iU0 + (e1Var2 != null ? e1Var2.U0(androidx.compose.ui.unit.c.o(j10)) : 0) + iF8);
        androidx.compose.ui.layout.e1 e1Var3 = (androidx.compose.ui.layout.e1) CollectionsKt.L2(list4);
        boolean zQ = mj.q(h1Var, e1Var3 != null ? e1Var3.K0(iD) : 0);
        oj.a aVar = oj.f25658b;
        float f10 = 2;
        long jQ = androidx.compose.ui.unit.d.q(jD, -iF8, -h1Var.f8(mj.s(aVar.d(CollectionsKt.L2(list3) != null, CollectionsKt.L2(list4) != null, zQ)) * f10));
        androidx.compose.ui.layout.e1 e1Var4 = (androidx.compose.ui.layout.e1) CollectionsKt.L2(list5);
        androidx.compose.ui.layout.t2 t2VarZ03 = e1Var4 != null ? e1Var4.Z0(jQ) : null;
        int iC = androidx.compose.material3.internal.u2.c(t2VarZ03);
        androidx.compose.ui.layout.e1 e1Var5 = (androidx.compose.ui.layout.e1) CollectionsKt.L2(list6);
        if (e1Var5 != null) {
            j11 = jQ;
            t2VarZ0 = e1Var5.Z0(androidx.compose.ui.unit.d.r(j11, -iC, 0, 2, null));
        } else {
            j11 = jQ;
            t2VarZ0 = null;
        }
        int iC2 = androidx.compose.material3.internal.u2.c(t2VarZ0) + iC;
        androidx.compose.ui.layout.e1 e1Var6 = (androidx.compose.ui.layout.e1) CollectionsKt.L2(list2);
        if (e1Var6 != null) {
            t2Var = t2VarZ03;
            j12 = j11;
            t2VarZ02 = e1Var6.Z0(androidx.compose.ui.unit.d.r(j11, -iC2, 0, 2, null));
        } else {
            t2Var = t2VarZ03;
            j12 = j11;
            t2VarZ02 = null;
        }
        int iA = androidx.compose.material3.internal.u2.a(t2VarZ02);
        androidx.compose.ui.layout.e1 e1Var7 = (androidx.compose.ui.layout.e1) CollectionsKt.L2(list4);
        androidx.compose.ui.layout.t2 t2VarZ04 = e1Var7 != null ? e1Var7.Z0(androidx.compose.ui.unit.d.q(j12, -iC2, -iA)) : null;
        int iA2 = androidx.compose.material3.internal.u2.a(t2VarZ04) + iA;
        boolean z10 = (t2VarZ04 == null || t2VarZ04.L(androidx.compose.ui.layout.b.a()) == t2VarZ04.L(androidx.compose.ui.layout.b.b())) ? false : true;
        androidx.compose.ui.layout.e1 e1Var8 = (androidx.compose.ui.layout.e1) CollectionsKt.L2(list3);
        androidx.compose.ui.layout.t2 t2VarZ05 = e1Var8 != null ? e1Var8.Z0(androidx.compose.ui.unit.d.q(j12, -iC2, -iA2)) : null;
        int iD2 = aVar.d(t2VarZ05 != null, t2VarZ04 != null, z10);
        float fS = mj.s(iD2);
        androidx.compose.ui.layout.t2 t2Var2 = t2VarZ04;
        return mj.r(h1Var, mj.p(h1Var, androidx.compose.material3.internal.u2.c(t2Var), androidx.compose.material3.internal.u2.c(t2VarZ0), androidx.compose.material3.internal.u2.c(t2VarZ02), androidx.compose.material3.internal.u2.c(t2VarZ05), androidx.compose.material3.internal.u2.c(t2Var2), iF8, j10), mj.o(h1Var, androidx.compose.material3.internal.u2.a(t2Var), androidx.compose.material3.internal.u2.a(t2VarZ0), androidx.compose.material3.internal.u2.a(t2VarZ02), androidx.compose.material3.internal.u2.a(t2VarZ05), androidx.compose.material3.internal.u2.a(t2Var2), iD2, h1Var.f8(f10 * fS), j10), t2Var, t2VarZ0, t2VarZ02, t2VarZ05, t2Var2, iD2 == oj.f25661e, h1Var.f8(fZ), h1Var.f8(fX), h1Var.f8(fS));
    }

    @Override // androidx.compose.ui.layout.m1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends List<? extends androidx.compose.ui.layout.a0>> list, int i10) {
        return f(b0Var, list, i10, c.f25190a);
    }

    @Override // androidx.compose.ui.layout.m1
    public int c(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends List<? extends androidx.compose.ui.layout.a0>> list, int i10) {
        return g(b0Var, list, i10, d.f25191a);
    }

    @Override // androidx.compose.ui.layout.m1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends List<? extends androidx.compose.ui.layout.a0>> list, int i10) {
        return f(b0Var, list, i10, a.f25188a);
    }

    @Override // androidx.compose.ui.layout.m1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends List<? extends androidx.compose.ui.layout.a0>> list, int i10) {
        return g(b0Var, list, i10, b.f25189a);
    }
}