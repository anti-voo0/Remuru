package q1;

import android.view.autofill.AutofillId;
import androidx.annotation.x0;

/* JADX INFO: compiled from: AutofillIdCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f118217a;

    @x0(26)
    private a(AutofillId autofillId) {
        this.f118217a = autofillId;
    }

    @x0(26)
    public static a b(AutofillId autofillId) {
        return new a(autofillId);
    }

    @x0(26)
    public AutofillId a() {
        return (AutofillId) this.f118217a;
    }
}