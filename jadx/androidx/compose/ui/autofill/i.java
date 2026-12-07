package androidx.compose.ui.autofill;

import android.view.autofill.AutofillValue;
import androidx.annotation.x0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: FillableData.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0013R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/autofill/i;", "Landroidx/compose/ui/autofill/b0;", "Landroid/view/autofill/AutofillValue;", "autofillValue", "<init>", "(Landroid/view/autofill/AutofillValue;)V", "", "defaultValue", "a", "(I)I", "b", "Landroid/view/autofill/AutofillValue;", "g", "()Landroid/view/autofill/AutofillValue;", "", "c", "()Ljava/lang/CharSequence;", "textValue", "", "()Ljava/lang/Boolean;", "booleanValue", "d", "()Ljava/lang/Integer;", "listIndexValue", "", "f", "()Ljava/lang/Long;", "dateMillisValue", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@x0(26)
@y0(parameters = 0)
public final class i implements b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f31730c = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final AutofillValue f31731b;

    public i(@qd.l AutofillValue autofillValue) {
        this.f31731b = autofillValue;
    }

    @Override // androidx.compose.ui.autofill.b0
    public int a(int i10) {
        return this.f31731b.isList() ? this.f31731b.getListValue() : i10;
    }

    @Override // androidx.compose.ui.autofill.b0
    @qd.m
    public Boolean b() {
        if (this.f31731b.isToggle()) {
            return Boolean.valueOf(this.f31731b.getToggleValue());
        }
        return null;
    }

    @Override // androidx.compose.ui.autofill.b0
    @qd.m
    public CharSequence c() {
        if (this.f31731b.isText()) {
            return this.f31731b.getTextValue();
        }
        return null;
    }

    @Override // androidx.compose.ui.autofill.b0
    @qd.m
    public Integer d() {
        if (this.f31731b.isList()) {
            return Integer.valueOf(this.f31731b.getListValue());
        }
        return null;
    }

    @Override // androidx.compose.ui.autofill.b0
    @qd.m
    public Long f() {
        if (this.f31731b.isDate()) {
            return Long.valueOf(this.f31731b.getDateValue());
        }
        return null;
    }

    @qd.l
    public final AutofillValue g() {
        return this.f31731b;
    }
}