package androidx.compose.ui.platform.coreshims;

import android.view.autofill.AutofillId;
import androidx.annotation.c1;
import androidx.annotation.x0;

/* JADX INFO: compiled from: AutofillIdCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f35208a;

    @x0(26)
    private a(AutofillId autofillId) {
        this.f35208a = autofillId;
    }

    @x0(26)
    public static a b(AutofillId autofillId) {
        return new a(autofillId);
    }

    @x0(26)
    public AutofillId a() {
        return (AutofillId) this.f35208a;
    }
}