package androidx.compose.ui.autofill;

import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.annotation.x0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidAutofill.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\t\u001a\u00020\u0003*\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/autofill/b;", "Landroid/view/ViewStructure;", "root", "", "b", "(Landroidx/compose/ui/autofill/b;Landroid/view/ViewStructure;)V", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "values", "a", "(Landroidx/compose/ui/autofill/b;Landroid/util/SparseArray;)V", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidAutofill.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,148:1\n151#2,2:149\n35#2,5:151\n153#2:156\n37#3:157\n36#3,3:158\n27#4:161\n27#4:162\n27#4:163\n27#4:164\n*S KotlinDebug\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill_androidKt\n*L\n101#1:149,2\n101#1:151,5\n101#1:156\n101#1:157\n101#1:158,3\n114#1:161\n115#1:162\n116#1:163\n117#1:164\n*E\n"})
public final class f {
    @x0(26)
    public static final void a(@qd.l b bVar, @qd.l SparseArray<AutofillValue> sparseArray) {
        if (bVar.d().a().isEmpty()) {
            return;
        }
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            AutofillValue autofillValue = sparseArray.get(iKeyAt);
            k kVar = k.f31732a;
            kVar.getClass();
            if (autofillValue.isText()) {
                u uVarD = bVar.d();
                kVar.getClass();
                uVarD.b(iKeyAt, autofillValue.getTextValue().toString());
            } else {
                kVar.getClass();
                if (autofillValue.isDate()) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                kVar.getClass();
                if (autofillValue.isList()) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                kVar.getClass();
                if (autofillValue.isToggle()) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    @x0(26)
    public static final void b(@qd.l b bVar, @qd.l ViewStructure viewStructure) {
        if (bVar.d().a().isEmpty()) {
            return;
        }
        k kVar = k.f31732a;
        int size = bVar.d().a().size();
        kVar.getClass();
        int iAddChildCount = viewStructure.addChildCount(size);
        for (Map.Entry<Integer, s> entry : bVar.d().a().entrySet()) {
            int iIntValue = entry.getKey().intValue();
            s value = entry.getValue();
            k kVar2 = k.f31732a;
            kVar2.getClass();
            ViewStructure viewStructureNewChild = viewStructure.newChild(iAddChildCount);
            AutofillId autofillIdE = bVar.e();
            kVar2.getClass();
            viewStructureNewChild.setAutofillId(autofillIdE, iIntValue);
            String packageName = bVar.f().getContext().getPackageName();
            kVar2.getClass();
            viewStructureNewChild.setId(iIntValue, packageName, null, null);
            int iB = y.b(x.f31752a.d());
            kVar2.getClass();
            viewStructureNewChild.setAutofillType(iB);
            List<v> listA = value.a();
            ArrayList arrayList = new ArrayList(listA.size());
            int size2 = listA.size();
            for (int i10 = 0; i10 < size2; i10++) {
                arrayList.add(e.b(listA.get(i10)));
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            kVar2.getClass();
            viewStructureNewChild.setAutofillHints(strArr);
            o0.j jVarB = value.b();
            if (jVarB != null) {
                int iRound = Math.round(jVarB.t());
                int iRound2 = Math.round(jVarB.B());
                int iRound3 = Math.round(jVarB.x());
                int iRound4 = Math.round(jVarB.j()) - iRound2;
                k.f31732a.getClass();
                viewStructureNewChild.setDimens(iRound, iRound2, 0, 0, iRound3 - iRound, iRound4);
            }
            iAddChildCount++;
        }
    }
}