package androidx.compose.material3;

import androidx.compose.ui.layout.t2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AppBarDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u0010*\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/material3/hr;", "Landroidx/compose/ui/layout/m1;", "Landroidx/compose/material3/r1;", "overflowState", "", "maxItemCount", "", "isVertical", "<init>", "(Landroidx/compose/material3/r1;IZ)V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/material3/r1;", "b", "I", "h", "()I", "c", "Z", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAppBarDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/OverflowMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,403:1\n320#2,8:404\n320#2,8:412\n150#2,3:420\n34#2,6:423\n153#2:429\n320#2,8:430\n320#2,8:438\n320#2,8:446\n320#2,8:454\n320#2,8:462\n320#2,8:470\n34#2,6:478\n34#2,6:484\n34#2,6:490\n34#2,6:496\n*S KotlinDebug\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/OverflowMeasurePolicy\n*L\n304#1:404,8\n307#1:412,8\n348#1:420,3\n348#1:423,6\n348#1:429\n355#1:430,8\n357#1:438,8\n364#1:446,8\n365#1:454,8\n369#1:462,8\n370#1:470,8\n382#1:478,6\n386#1:484,6\n394#1:490,6\n398#1:496,6\n*E\n"})
public final class hr implements androidx.compose.ui.layout.m1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f22571d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r1 f22572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f22574c;

    public hr(@qd.l r1 r1Var, int i10, boolean z10) {
        this.f22572a = r1Var;
        this.f22573b = i10;
        this.f22574c = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(List list, List list2, t2.a aVar) {
        int size = list.size();
        int i10 = 0;
        int iT1 = 0;
        while (i10 < size) {
            androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) list.get(i10);
            t2.a aVar2 = aVar;
            t2.a.e0(aVar2, t2Var, 0, iT1, 0.0f, 4, null);
            iT1 += t2Var.t1();
            i10++;
            aVar = aVar2;
        }
        t2.a aVar3 = aVar;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                t2.a.e0(aVar3, (androidx.compose.ui.layout.t2) list2.get(i11), 0, iT1, 0.0f, 4, null);
            }
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(List list, List list2, t2.a aVar) {
        int size = list.size();
        int i10 = 0;
        int iW1 = 0;
        while (i10 < size) {
            androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) list.get(i10);
            t2.a aVar2 = aVar;
            t2.a.e0(aVar2, t2Var, iW1, 0, 0.0f, 4, null);
            iW1 += t2Var.w1();
            i10++;
            aVar = aVar2;
        }
        t2.a aVar3 = aVar;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                t2.a.e0(aVar3, (androidx.compose.ui.layout.t2) list2.get(i11), iW1, 0, 0.0f, 4, null);
            }
        }
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01bb  */
    @Override // androidx.compose.ui.layout.m1
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends List<? extends androidx.compose.ui.layout.e1>> list, long j10) {
        Integer numValueOf;
        int iIntValue;
        int i10;
        final ArrayList arrayList;
        final ArrayList arrayList2;
        Integer numValueOf2;
        int iIntValue2;
        Integer numValueOf3;
        int iMax;
        Integer num;
        Integer numValueOf4;
        Integer num2;
        Integer numValueOf5;
        long jD;
        Integer numValueOf6;
        int iIntValue3 = 0;
        long jD2 = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
        List<? extends androidx.compose.ui.layout.e1> list2 = list.get(0);
        int i11 = 1;
        List<? extends androidx.compose.ui.layout.e1> list3 = list.get(1);
        this.f22572a.c(list2.size());
        if (this.f22574c) {
            if (list3.isEmpty()) {
                numValueOf6 = null;
            } else {
                numValueOf6 = Integer.valueOf(list3.get(0).r0(androidx.compose.ui.unit.c.p(j10)));
                int iL = CollectionsKt.L(list3);
                if (1 <= iL) {
                    int i12 = 1;
                    while (true) {
                        Integer numValueOf7 = Integer.valueOf(list3.get(i12).r0(androidx.compose.ui.unit.c.p(j10)));
                        if (numValueOf7.compareTo(numValueOf6) > 0) {
                            numValueOf6 = numValueOf7;
                        }
                        if (i12 == iL) {
                            break;
                        }
                        i12++;
                    }
                }
            }
            iIntValue = numValueOf6 != null ? numValueOf6.intValue() : 0;
        } else {
            if (list3.isEmpty()) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(list3.get(0).Y0(androidx.compose.ui.unit.c.o(j10)));
                int iL2 = CollectionsKt.L(list3);
                if (1 <= iL2) {
                    int i13 = 1;
                    while (true) {
                        Integer numValueOf8 = Integer.valueOf(list3.get(i13).Y0(androidx.compose.ui.unit.c.o(j10)));
                        if (numValueOf8.compareTo(numValueOf) > 0) {
                            numValueOf = numValueOf8;
                        }
                        if (i13 == iL2) {
                            break;
                        }
                        i13++;
                    }
                }
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            }
        }
        int iD = androidx.compose.material3.internal.u2.d(this.f22574c ? androidx.compose.ui.unit.c.o(j10) : androidx.compose.ui.unit.c.p(j10), iIntValue);
        ArrayList arrayList3 = new ArrayList();
        int size = list2.size();
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i14 >= size) {
                i10 = i11;
                break;
            }
            androidx.compose.ui.layout.t2 t2VarZ0 = list2.get(i14).Z0(jD2);
            int i16 = i14 == CollectionsKt.L(list2) ? i11 : 0;
            i10 = i11;
            if (i16 == 0 && i14 == this.f22573b - 1) {
                break;
            }
            int iT1 = this.f22574c ? t2VarZ0.t1() : t2VarZ0.w1();
            if (iT1 > iD && (i16 == 0 || iT1 > iD + iIntValue)) {
                break;
            }
            arrayList3.add(t2VarZ0);
            i15 += iT1;
            iD = androidx.compose.material3.internal.u2.d(iD, iT1);
            i14++;
            i11 = i10;
        }
        this.f22572a.b(arrayList3.size());
        if (arrayList3.size() != list2.size()) {
            if (this.f22574c) {
                arrayList = arrayList3;
                jD = androidx.compose.ui.unit.c.d(jD2, 0, 0, 0, iD + iIntValue, 7, null);
            } else {
                arrayList = arrayList3;
                jD = androidx.compose.ui.unit.c.d(jD2, 0, iD + iIntValue, 0, 0, 13, null);
            }
            long j11 = jD;
            arrayList2 = new ArrayList(list3.size());
            int size2 = list3.size();
            for (int iA = 0; iA < size2; iA = androidx.compose.foundation.lazy.layout.h1.a(list3.get(iA), j11, arrayList2, iA, 1)) {
            }
        } else {
            arrayList = arrayList3;
            arrayList2 = null;
        }
        if (this.f22574c) {
            if (arrayList2 == null) {
                iIntValue2 = 0;
            } else {
                if (arrayList2.isEmpty()) {
                    numValueOf5 = null;
                } else {
                    numValueOf5 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList2.get(0)).t1());
                    int iL3 = CollectionsKt.L(arrayList2);
                    if (i10 <= iL3) {
                        int i17 = 1;
                        while (true) {
                            Integer numValueOf9 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList2.get(i17)).t1());
                            if (numValueOf9.compareTo(numValueOf5) > 0) {
                                numValueOf5 = numValueOf9;
                            }
                            if (i17 == iL3) {
                                break;
                            }
                            i17++;
                        }
                    }
                }
                if (numValueOf5 != null) {
                    iIntValue2 = numValueOf5.intValue();
                }
            }
        } else if (arrayList2 != null) {
            if (arrayList2.isEmpty()) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList2.get(0)).w1());
                int iL4 = CollectionsKt.L(arrayList2);
                if (1 <= iL4) {
                    int i18 = 1;
                    while (true) {
                        Integer numValueOf10 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList2.get(i18)).w1());
                        if (numValueOf10.compareTo(numValueOf2) > 0) {
                            numValueOf2 = numValueOf10;
                        }
                        if (i18 == iL4) {
                            break;
                        }
                        i18++;
                    }
                }
            }
            if (numValueOf2 != null) {
                iIntValue2 = numValueOf2.intValue();
            }
        }
        int i19 = i15 + iIntValue2;
        if (this.f22574c) {
            if (arrayList.isEmpty()) {
                numValueOf4 = null;
            } else {
                numValueOf4 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(0)).w1());
                int iL5 = CollectionsKt.L(arrayList);
                if (1 <= iL5) {
                    int i20 = 1;
                    while (true) {
                        Integer numValueOf11 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(i20)).w1());
                        if (numValueOf11.compareTo(numValueOf4) > 0) {
                            numValueOf4 = numValueOf11;
                        }
                        if (i20 == iL5) {
                            break;
                        }
                        i20++;
                    }
                }
            }
            int iIntValue4 = numValueOf4 != null ? numValueOf4.intValue() : 0;
            if (arrayList2 != null) {
                if (arrayList2.isEmpty()) {
                    num2 = null;
                } else {
                    Integer numValueOf12 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList2.get(0)).w1());
                    int iL6 = CollectionsKt.L(arrayList2);
                    if (1 <= iL6) {
                        Integer num3 = numValueOf12;
                        int i21 = 1;
                        while (true) {
                            Integer numValueOf13 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList2.get(i21)).w1());
                            if (numValueOf13.compareTo(num3) > 0) {
                                num3 = numValueOf13;
                            }
                            if (i21 == iL6) {
                                break;
                            }
                            i21++;
                        }
                        num2 = num3;
                    } else {
                        num2 = numValueOf12;
                    }
                }
                if (num2 != null) {
                    iIntValue3 = num2.intValue();
                }
            }
            iMax = Math.max(iIntValue4, iIntValue3);
        } else {
            if (arrayList.isEmpty()) {
                numValueOf3 = null;
            } else {
                numValueOf3 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(0)).t1());
                int iL7 = CollectionsKt.L(arrayList);
                if (1 <= iL7) {
                    int i22 = 1;
                    while (true) {
                        Integer numValueOf14 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(i22)).t1());
                        if (numValueOf14.compareTo(numValueOf3) > 0) {
                            numValueOf3 = numValueOf14;
                        }
                        if (i22 == iL7) {
                            break;
                        }
                        i22++;
                    }
                }
            }
            int iIntValue5 = numValueOf3 != null ? numValueOf3.intValue() : 0;
            if (arrayList2 != null) {
                if (arrayList2.isEmpty()) {
                    num = null;
                } else {
                    Integer numValueOf15 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList2.get(0)).t1());
                    int iL8 = CollectionsKt.L(arrayList2);
                    int i23 = 1;
                    if (1 <= iL8) {
                        while (true) {
                            Integer numValueOf16 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList2.get(i23)).t1());
                            if (numValueOf16.compareTo(numValueOf15) > 0) {
                                numValueOf15 = numValueOf16;
                            }
                            if (i23 == iL8) {
                                break;
                            }
                            i23++;
                        }
                    }
                    num = numValueOf15;
                }
                if (num != null) {
                    iIntValue3 = num.intValue();
                }
            }
            iMax = Math.max(iIntValue5, iIntValue3);
        }
        return this.f22574c ? androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.d.i(j10, iMax), androidx.compose.ui.unit.d.h(j10, i19), null, new Function1() { // from class: androidx.compose.material3.fr
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hr.i(arrayList, arrayList2, (t2.a) obj);
            }
        }, 4, null) : androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.d.i(j10, i19), androidx.compose.ui.unit.d.h(j10, iMax), null, new Function1() { // from class: androidx.compose.material3.gr
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return hr.j(arrayList, arrayList2, (t2.a) obj);
            }
        }, 4, null);
    }

    public final int h() {
        return this.f22573b;
    }

    public /* synthetic */ hr(r1 r1Var, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(r1Var, i10, (i11 & 4) != 0 ? false : z10);
    }
}