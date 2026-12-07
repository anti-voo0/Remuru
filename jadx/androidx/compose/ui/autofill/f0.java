package androidx.compose.ui.autofill;

import android.os.Build;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import androidx.annotation.x0;
import androidx.collection.r2;
import androidx.compose.material3.ob;
import androidx.compose.ui.platform.t4;
import androidx.compose.ui.semantics.j0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PopulateViewStructure.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a5\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroid/view/ViewStructure;", "Landroidx/compose/ui/semantics/u;", "semanticsInfo", "Landroid/view/autofill/AutofillId;", "rootAutofillId", "", "packageName", "Landroidx/compose/ui/spatial/j;", "rectManager", "", "a", "(Landroid/view/ViewStructure;Landroidx/compose/ui/semantics/u;Landroid/view/autofill/AutofillId;Ljava/lang/String;Landroidx/compose/ui/spatial/j;)V", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPopulateViewStructure.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PopulateViewStructure.android.kt\nandroidx/compose/ui/autofill/PopulateViewStructure_androidKt\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,202:1\n357#2,4:203\n329#2,6:207\n339#2,3:214\n342#2,9:218\n361#2:227\n357#2,4:228\n329#2,6:232\n339#2,3:239\n342#2,9:243\n361#2:252\n1399#3:213\n1270#3:217\n1399#3:238\n1270#3:242\n1#4:253\n35#5,5:254\n*S KotlinDebug\n*F\n+ 1 PopulateViewStructure.android.kt\nandroidx/compose/ui/autofill/PopulateViewStructure_androidKt\n*L\n76#1:203,4\n76#1:207,6\n76#1:214,3\n76#1:218,9\n76#1:227\n101#1:228,4\n101#1:232,6\n101#1:239,3\n101#1:243,9\n101#1:252\n76#1:213\n76#1:217\n101#1:238\n101#1:242\n175#1:254,5\n*E\n"})
public final class f0 {

    /* JADX INFO: compiled from: PopulateViewStructure.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "left", "top", "right", "bottom", "", "d", "(IIII)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function4<Integer, Integer, Integer, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ k f31726b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewStructure f31727c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, ViewStructure viewStructure) {
            super(4);
            this.f31726b = kVar;
            this.f31727c = viewStructure;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(Integer num, Integer num2, Integer num3, Integer num4) {
            d(num.intValue(), num2.intValue(), num3.intValue(), num4.intValue());
            return Unit.f107790a;
        }

        public final void d(int i10, int i11, int i12, int i13) {
            this.f31726b.getClass();
            this.f31727c.setDimens(i10, i11, 0, 0, i12 - i10, i13 - i11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:211:? A[RETURN, SYNTHETIC] */
    @x0(26)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(@qd.l ViewStructure viewStructure, @qd.l androidx.compose.ui.semantics.u uVar, @qd.l AutofillId autofillId, @qd.m String str, @qd.l androidx.compose.ui.spatial.j jVar) {
        androidx.compose.ui.semantics.f0 f0Var;
        int i10;
        long j10;
        char c10;
        long j11;
        boolean z10;
        x0.a aVar;
        x xVar;
        boolean z11;
        androidx.compose.ui.text.f fVar;
        i iVar;
        z zVar;
        Boolean bool;
        androidx.compose.ui.semantics.n nVar;
        boolean z12;
        Integer num;
        boolean z13;
        List list;
        boolean z14;
        String strE;
        String[] strArrB;
        String[] strArrB2;
        r2<j0<?>, Object> r2VarQ;
        boolean z15;
        r2<j0<?>, Object> r2VarQ2;
        x0.a aVar2;
        boolean zBooleanValue;
        androidx.compose.ui.semantics.f0 f0Var2;
        int i11;
        k kVar = k.f31732a;
        androidx.compose.ui.semantics.f0 f0Var3 = androidx.compose.ui.semantics.f0.f35911a;
        androidx.compose.ui.semantics.r rVar = androidx.compose.ui.semantics.r.f36017a;
        androidx.compose.ui.semantics.s sVarX0 = uVar.x0();
        int i12 = 8;
        if (sVarX0 == null || (r2VarQ2 = sVarX0.q()) == null) {
            f0Var = f0Var3;
            i10 = 2;
            j10 = 255;
            c10 = 7;
            j11 = -9187201950435737472L;
            z10 = true;
            aVar = null;
            xVar = null;
            z11 = false;
            fVar = null;
            iVar = null;
            zVar = null;
            bool = null;
            nVar = null;
            z12 = false;
            num = null;
        } else {
            Object[] objArr = r2VarQ2.f6001b;
            j10 = 255;
            Object[] objArr2 = r2VarQ2.f6002c;
            long[] jArr = r2VarQ2.f6000a;
            int length = jArr.length - 2;
            if (length >= 0) {
                i10 = 2;
                int i13 = 0;
                c10 = 7;
                xVar = null;
                z11 = false;
                aVar2 = null;
                fVar = null;
                iVar = null;
                zVar = null;
                bool = null;
                nVar = null;
                z12 = false;
                zBooleanValue = true;
                num = null;
                j11 = -9187201950435737472L;
                while (true) {
                    long j12 = jArr[i13];
                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8 - ((~(i13 - length)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j12 & 255) < 128) {
                                int i16 = (i13 << 3) + i15;
                                Object obj = objArr[i16];
                                Object obj2 = objArr2[i16];
                                i11 = i12;
                                j0 j0Var = (j0) obj;
                                if (Intrinsics.g(j0Var, f0Var3.c())) {
                                    Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentDataType");
                                    xVar = (x) obj2;
                                } else if (Intrinsics.g(j0Var, f0Var3.d())) {
                                    Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                    CharSequence charSequence = (String) CollectionsKt.L2((List) obj2);
                                    if (charSequence != null) {
                                        kVar.getClass();
                                        viewStructure.setContentDescription(charSequence);
                                    }
                                } else if (Intrinsics.g(j0Var, f0Var3.e())) {
                                    Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentType");
                                    zVar = (z) obj2;
                                } else if (Intrinsics.g(j0Var, f0Var3.i())) {
                                    Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidFillableData");
                                    iVar = (i) obj2;
                                } else if (Intrinsics.g(j0Var, f0Var3.g())) {
                                    Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString");
                                    fVar = (androidx.compose.ui.text.f) obj2;
                                } else {
                                    f0Var2 = f0Var3;
                                    if (Intrinsics.g(j0Var, f0Var3.j())) {
                                        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                                        kVar.getClass();
                                        viewStructure.setFocused(zBooleanValue2);
                                    } else if (Intrinsics.g(j0Var, f0Var2.D())) {
                                        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Int");
                                        num = (Integer) obj2;
                                    } else if (Intrinsics.g(j0Var, f0Var2.F())) {
                                        z12 = true;
                                    } else if (Intrinsics.g(j0Var, f0Var2.y())) {
                                        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                        zBooleanValue = ((Boolean) obj2).booleanValue();
                                    } else if (Intrinsics.g(j0Var, f0Var2.H())) {
                                        Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.Role");
                                        nVar = (androidx.compose.ui.semantics.n) obj2;
                                    } else if (Intrinsics.g(j0Var, f0Var2.J())) {
                                        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                        bool = (Boolean) obj2;
                                    } else if (Intrinsics.g(j0Var, f0Var2.S())) {
                                        Intrinsics.n(obj2, "null cannot be cast to non-null type androidx.compose.ui.state.ToggleableState");
                                        aVar2 = (x0.a) obj2;
                                    } else if (Intrinsics.g(j0Var, rVar.m())) {
                                        kVar.getClass();
                                        viewStructure.setClickable(true);
                                    } else if (Intrinsics.g(j0Var, rVar.p())) {
                                        kVar.getClass();
                                        viewStructure.setLongClickable(true);
                                    } else if (Intrinsics.g(j0Var, rVar.x())) {
                                        kVar.getClass();
                                        viewStructure.setFocusable(true);
                                    } else if (Intrinsics.g(j0Var, rVar.D())) {
                                        z11 = true;
                                    }
                                }
                                f0Var2 = f0Var3;
                            } else {
                                f0Var2 = f0Var3;
                                i11 = i12;
                            }
                            j12 >>= i11;
                            i15++;
                            i12 = i11;
                            f0Var3 = f0Var2;
                        }
                        f0Var = f0Var3;
                        if (i14 != i12) {
                            break;
                        }
                    } else {
                        f0Var = f0Var3;
                    }
                    if (i13 == length) {
                        break;
                    }
                    i13++;
                    f0Var3 = f0Var;
                    i12 = 8;
                }
            } else {
                f0Var = f0Var3;
                i10 = 2;
                c10 = 7;
                j11 = -9187201950435737472L;
                xVar = null;
                z11 = false;
                aVar2 = null;
                fVar = null;
                iVar = null;
                zVar = null;
                bool = null;
                nVar = null;
                z12 = false;
                zBooleanValue = true;
                num = null;
            }
            aVar = aVar2;
            z10 = zBooleanValue;
        }
        androidx.compose.ui.semantics.s sVarB = androidx.compose.ui.semantics.v.b(uVar);
        if (sVarB == null || (r2VarQ = sVarB.q()) == null) {
            z13 = z10;
            list = null;
        } else {
            Object[] objArr3 = r2VarQ.f6001b;
            Object[] objArr4 = r2VarQ.f6002c;
            long[] jArr2 = r2VarQ.f6000a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i17 = 0;
                list = null;
                while (true) {
                    long j13 = jArr2[i17];
                    if ((((~j13) << c10) & j13 & j11) != j11) {
                        int i18 = 8 - ((~(i17 - length2)) >>> 31);
                        int i19 = 0;
                        while (i19 < i18) {
                            if ((j13 & j10) < 128) {
                                int i20 = (i17 << 3) + i19;
                                Object obj3 = objArr3[i20];
                                Object obj4 = objArr4[i20];
                                j0 j0Var2 = (j0) obj3;
                                z15 = z10;
                                if (Intrinsics.g(j0Var2, f0Var.f())) {
                                    kVar.getClass();
                                    viewStructure.setEnabled(false);
                                } else if (Intrinsics.g(j0Var2, f0Var.N())) {
                                    Intrinsics.n(obj4, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString>");
                                    list = (List) obj4;
                                }
                            } else {
                                z15 = z10;
                            }
                            j13 >>= 8;
                            i19++;
                            z10 = z15;
                        }
                        z13 = z10;
                        if (i18 != 8) {
                            break;
                        }
                    } else {
                        z13 = z10;
                    }
                    if (i17 == length2) {
                        break;
                    }
                    i17++;
                    z10 = z13;
                }
            }
        }
        Integer numValueOf = Integer.valueOf(uVar.Z());
        if (uVar.Y() == null) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : -1;
        kVar.getClass();
        viewStructure.setAutofillId(autofillId, iIntValue);
        viewStructure.setId(iIntValue, str, null, null);
        Integer numValueOf2 = xVar != null ? Integer.valueOf(y.b(xVar)) : z11 ? 1 : aVar != null ? Integer.valueOf(i10) : null;
        if (numValueOf2 != null) {
            viewStructure.setAutofillType(numValueOf2.intValue());
        }
        if (fVar != null) {
            viewStructure.setAutofillValue(kVar.d(fVar.m()));
        }
        if (iVar != null) {
            viewStructure.setAutofillValue(iVar.g());
        }
        if (zVar != null && (strArrB2 = a0.b(zVar)) != null) {
            viewStructure.setAutofillHints(strArrB2);
        }
        jVar.f().G(uVar.Z(), new a(kVar, viewStructure));
        if (bool != null) {
            viewStructure.setSelected(bool.booleanValue());
        }
        if (aVar != null) {
            viewStructure.setCheckable(true);
            viewStructure.setChecked(aVar == x0.a.On);
        } else if (bool != null) {
            androidx.compose.ui.semantics.n.f35988b.getClass();
            int i21 = androidx.compose.ui.semantics.n.f35993g;
            if (nVar == null || nVar.p() != i21) {
                viewStructure.setCheckable(true);
                viewStructure.setChecked(bool.booleanValue());
            }
        }
        String str2 = (String) ArraysKt.jc(a0.b(z.f31759a.t()));
        if (zVar != null && (strArrB = a0.b(zVar)) != null) {
            boolean zB8 = ArraysKt.B8(strArrB, str2);
            z14 = true;
            boolean z16 = zB8;
            boolean z17 = (!z12 || z16) ? z14 : false;
            viewStructure.setDataIsSensitive((!z17 || z13) ? z14 : false);
            viewStructure.setVisibility(!uVar.z0() ? 4 : 0);
            if (list != null) {
                int size = list.size();
                String string = "";
                for (int i22 = 0; i22 < size; i22++) {
                    androidx.compose.ui.text.f fVar2 = (androidx.compose.ui.text.f) list.get(i22);
                    StringBuilder sbA = ob.a(string);
                    sbA.append(fVar2.m());
                    sbA.append('\n');
                    string = sbA.toString();
                }
                viewStructure.setText(string);
                viewStructure.setClassName("android.widget.TextView");
            }
            if (uVar.y0().isEmpty() && nVar != null && (strE = t4.e(nVar.p())) != null) {
                viewStructure.setClassName(strE);
            }
            if (z11) {
                return;
            }
            viewStructure.setClassName("android.widget.EditText");
            if (Build.VERSION.SDK_INT >= 28 && num != null) {
                int iIntValue2 = num.intValue();
                o.f31736a.getClass();
                viewStructure.setMaxTextLength(iIntValue2);
            }
            if (z17) {
                viewStructure.setInputType(129);
                return;
            }
            return;
        }
        z14 = true;
        if (z12) {
        }
        viewStructure.setDataIsSensitive((!z17 || z13) ? z14 : false);
        viewStructure.setVisibility(!uVar.z0() ? 4 : 0);
        if (list != null) {
        }
        if (uVar.y0().isEmpty()) {
            viewStructure.setClassName(strE);
        }
        if (z11) {
        }
    }
}