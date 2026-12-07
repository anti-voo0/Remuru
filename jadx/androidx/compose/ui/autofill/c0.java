package androidx.compose.ui.autofill;

import android.view.autofill.AutofillValue;
import androidx.compose.ui.autofill.b0;
import kotlin.Metadata;

/* JADX INFO: compiled from: FillableData.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\f\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0010\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0012*\u00020\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/autofill/b0$a;", "", "textValue", "Landroidx/compose/ui/autofill/b0;", "e", "(Landroidx/compose/ui/autofill/b0$a;Ljava/lang/CharSequence;)Landroidx/compose/ui/autofill/b0;", "", "booleanValue", "b", "(Landroidx/compose/ui/autofill/b0$a;Z)Landroidx/compose/ui/autofill/b0;", "", "listIndexValue", "d", "(Landroidx/compose/ui/autofill/b0$a;I)Landroidx/compose/ui/autofill/b0;", "", "dateMillisValue", "c", "(Landroidx/compose/ui/autofill/b0$a;J)Landroidx/compose/ui/autofill/b0;", "Landroid/view/autofill/AutofillValue;", "autofillValue", "a", "(Landroidx/compose/ui/autofill/b0$a;Landroid/view/autofill/AutofillValue;)Landroidx/compose/ui/autofill/b0;", "f", "(Landroidx/compose/ui/autofill/b0;)Landroid/view/autofill/AutofillValue;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c0 {
    @qd.m
    public static final b0 a(@qd.l b0.a aVar, @qd.l AutofillValue autofillValue) {
        return new i(autofillValue);
    }

    @qd.m
    public static final b0 b(@qd.l b0.a aVar, boolean z10) {
        return new i(AutofillValue.forToggle(z10));
    }

    @qd.m
    public static final b0 c(@qd.l b0.a aVar, long j10) {
        return new i(AutofillValue.forDate(j10));
    }

    @qd.m
    public static final b0 d(@qd.l b0.a aVar, int i10) {
        return new i(AutofillValue.forList(i10));
    }

    @qd.m
    public static final b0 e(@qd.l b0.a aVar, @qd.l CharSequence charSequence) {
        return new i(AutofillValue.forText(charSequence));
    }

    @qd.m
    public static final AutofillValue f(@qd.l b0 b0Var) {
        i iVar = b0Var instanceof i ? (i) b0Var : null;
        if (iVar != null) {
            return iVar.g();
        }
        return null;
    }
}