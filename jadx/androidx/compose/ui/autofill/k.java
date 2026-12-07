package androidx.compose.ui.autofill;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.annotation.x0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: AutofillUtils.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b5\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fJ=\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014JG\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b%\u0010$J\u0017\u0010&\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b&\u0010$J\u0017\u0010'\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b'\u0010$J\u001f\u0010*\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b*\u0010+J%\u0010.\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0,H\u0007¢\u0006\u0004\b.\u0010/J'\u00102\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u0006H\u0007¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0006H\u0007¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00109\u001a\u00020\"H\u0007¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\"H\u0007¢\u0006\u0004\b=\u0010;J\u001f\u0010?\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u0006H\u0007¢\u0006\u0004\b?\u00106J\u001f\u0010A\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u000eH\u0007¢\u0006\u0004\bA\u0010BJ\u001f\u0010D\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\"H\u0007¢\u0006\u0004\bD\u0010;J\u001f\u0010F\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\"H\u0007¢\u0006\u0004\bF\u0010;J\u001f\u0010H\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010G\u001a\u00020\"H\u0007¢\u0006\u0004\bH\u0010;J\u001f\u0010J\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010I\u001a\u00020\"H\u0007¢\u0006\u0004\bJ\u0010;J\u001f\u0010L\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010K\u001a\u00020\"H\u0007¢\u0006\u0004\bL\u0010;J\u001f\u0010M\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0006H\u0007¢\u0006\u0004\bM\u00106J\u001f\u0010O\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010N\u001a\u00020\"H\u0007¢\u0006\u0004\bO\u0010;J\u001f\u0010Q\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010P\u001a\u00020\"H\u0007¢\u0006\u0004\bQ\u0010;J\u001f\u0010S\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\"H\u0007¢\u0006\u0004\bS\u0010;J\u001f\u0010U\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010T\u001a\u00020(H\u0007¢\u0006\u0004\bU\u0010+J\u001f\u0010W\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010V\u001a\u00020\u0006H\u0007¢\u0006\u0004\bW\u00106J\u0017\u0010X\u001a\u00020(2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\bZ\u0010$J\u0017\u0010[\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020 2\u0006\u0010!\u001a\u00020\u000eH\u0007¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0007¢\u0006\u0004\b_\u0010`¨\u0006a"}, d2 = {"Landroidx/compose/ui/autofill/k;", "", "<init>", "()V", "Landroid/view/ViewStructure;", "structure", "", "index", "k", "(Landroid/view/ViewStructure;I)Landroid/view/ViewStructure;", "num", "a", "(Landroid/view/ViewStructure;I)I", "id", "", "packageName", "typeName", "entryName", "", "A", "(Landroid/view/ViewStructure;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "left", "top", "scrollX", "scrollY", "width", "height", "w", "(Landroid/view/ViewStructure;IIIIII)V", "Landroid/view/autofill/AutofillId;", "c", "(Landroid/view/ViewStructure;)Landroid/view/autofill/AutofillId;", "Landroid/view/autofill/AutofillValue;", "value", "", "f", "(Landroid/view/autofill/AutofillValue;)Z", "g", "h", "i", "", "contentDescription", "u", "(Landroid/view/ViewStructure;Ljava/lang/CharSequence;)V", "", "hints", "l", "(Landroid/view/ViewStructure;[Ljava/lang/String;)V", "parent", "virtualId", "m", "(Landroid/view/ViewStructure;Landroid/view/autofill/AutofillId;I)V", "type", "n", "(Landroid/view/ViewStructure;I)V", "o", "(Landroid/view/ViewStructure;Landroid/view/autofill/AutofillValue;)V", "checkable", "p", "(Landroid/view/ViewStructure;Z)V", "checked", "q", "numChildren", "r", "classname", "s", "(Landroid/view/ViewStructure;Ljava/lang/String;)V", "clickable", "t", "isSensitive", "v", "enabled", "x", "focusable", "y", "focused", "z", "B", "longClickable", "C", "isOpaque", "D", "isSelected", "E", "text", "F", "visibility", "G", "H", "(Landroid/view/autofill/AutofillValue;)Ljava/lang/CharSequence;", "b", "j", "(Landroid/view/autofill/AutofillValue;)I", "d", "(Ljava/lang/String;)Landroid/view/autofill/AutofillValue;", "e", "(Z)Landroid/view/autofill/AutofillValue;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@x0(26)
@y0(parameters = 1)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final k f31732a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31733b = 0;

    private k() {
    }

    @x0(26)
    public final void A(@qd.l ViewStructure viewStructure, int i10, @qd.m String str, @qd.m String str2, @qd.m String str3) {
        viewStructure.setId(i10, str, str2, str3);
    }

    @x0(26)
    public final void B(@qd.l ViewStructure viewStructure, int i10) {
        viewStructure.setInputType(i10);
    }

    @x0(26)
    public final void C(@qd.l ViewStructure viewStructure, boolean z10) {
        viewStructure.setLongClickable(z10);
    }

    @x0(26)
    public final void D(@qd.l ViewStructure viewStructure, boolean z10) {
        viewStructure.setOpaque(z10);
    }

    @x0(26)
    public final void E(@qd.l ViewStructure viewStructure, boolean z10) {
        viewStructure.setSelected(z10);
    }

    @x0(26)
    public final void F(@qd.l ViewStructure viewStructure, @qd.l CharSequence charSequence) {
        viewStructure.setText(charSequence);
    }

    @x0(26)
    public final void G(@qd.l ViewStructure viewStructure, int i10) {
        viewStructure.setVisibility(i10);
    }

    @qd.l
    @x0(26)
    public final CharSequence H(@qd.l AutofillValue autofillValue) {
        return autofillValue.getTextValue();
    }

    @x0(26)
    public final int a(@qd.l ViewStructure viewStructure, int i10) {
        return viewStructure.addChildCount(i10);
    }

    @x0(26)
    public final boolean b(@qd.l AutofillValue autofillValue) {
        return autofillValue.getToggleValue();
    }

    @qd.m
    @x0(26)
    public final AutofillId c(@qd.l ViewStructure viewStructure) {
        return viewStructure.getAutofillId();
    }

    @qd.l
    @x0(26)
    public final AutofillValue d(@qd.l String str) {
        return AutofillValue.forText(w.b(str));
    }

    @qd.l
    @x0(26)
    public final AutofillValue e(boolean z10) {
        return AutofillValue.forToggle(z10);
    }

    @x0(26)
    public final boolean f(@qd.l AutofillValue autofillValue) {
        return autofillValue.isDate();
    }

    @x0(26)
    public final boolean g(@qd.l AutofillValue autofillValue) {
        return autofillValue.isList();
    }

    @x0(26)
    public final boolean h(@qd.l AutofillValue autofillValue) {
        return autofillValue.isText();
    }

    @x0(26)
    public final boolean i(@qd.l AutofillValue autofillValue) {
        return autofillValue.isToggle();
    }

    @x0(26)
    public final int j(@qd.l AutofillValue autofillValue) {
        return autofillValue.getListValue();
    }

    @qd.l
    @x0(26)
    public final ViewStructure k(@qd.l ViewStructure viewStructure, int i10) {
        return viewStructure.newChild(i10);
    }

    @x0(26)
    public final void l(@qd.l ViewStructure viewStructure, @qd.l String[] strArr) {
        viewStructure.setAutofillHints(strArr);
    }

    @x0(26)
    public final void m(@qd.l ViewStructure viewStructure, @qd.l AutofillId autofillId, int i10) {
        viewStructure.setAutofillId(autofillId, i10);
    }

    @x0(26)
    public final void n(@qd.l ViewStructure viewStructure, int i10) {
        viewStructure.setAutofillType(i10);
    }

    @x0(26)
    public final void o(@qd.l ViewStructure viewStructure, @qd.l AutofillValue autofillValue) {
        viewStructure.setAutofillValue(autofillValue);
    }

    @x0(26)
    public final void p(@qd.l ViewStructure viewStructure, boolean z10) {
        viewStructure.setCheckable(z10);
    }

    @x0(26)
    public final void q(@qd.l ViewStructure viewStructure, boolean z10) {
        viewStructure.setChecked(z10);
    }

    @x0(26)
    public final void r(@qd.l ViewStructure viewStructure, int i10) {
        viewStructure.setChildCount(i10);
    }

    @x0(26)
    public final void s(@qd.l ViewStructure viewStructure, @qd.l String str) {
        viewStructure.setClassName(str);
    }

    @x0(26)
    public final void t(@qd.l ViewStructure viewStructure, boolean z10) {
        viewStructure.setClickable(z10);
    }

    @x0(26)
    public final void u(@qd.l ViewStructure viewStructure, @qd.l CharSequence charSequence) {
        viewStructure.setContentDescription(charSequence);
    }

    @x0(26)
    public final void v(@qd.l ViewStructure viewStructure, boolean z10) {
        viewStructure.setDataIsSensitive(z10);
    }

    @x0(26)
    public final void w(@qd.l ViewStructure viewStructure, int i10, int i11, int i12, int i13, int i14, int i15) {
        viewStructure.setDimens(i10, i11, i12, i13, i14, i15);
    }

    @x0(26)
    public final void x(@qd.l ViewStructure viewStructure, boolean z10) {
        viewStructure.setEnabled(z10);
    }

    @x0(26)
    public final void y(@qd.l ViewStructure viewStructure, boolean z10) {
        viewStructure.setFocusable(z10);
    }

    @x0(26)
    public final void z(@qd.l ViewStructure viewStructure, boolean z10) {
        viewStructure.setFocused(z10);
    }
}