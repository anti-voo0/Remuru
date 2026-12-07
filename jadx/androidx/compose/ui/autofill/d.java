package androidx.compose.ui.autofill;

import androidx.collection.r2;
import androidx.compose.ui.semantics.j0;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidAutofillManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0003\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Landroidx/compose/ui/semantics/s;", "", "d", "(Landroidx/compose/ui/semantics/s;)Z", "e", "f", "", "a", "Ljava/lang/String;", "logTag", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f31722a = "ComposeAutofillManager";

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(androidx.compose.ui.semantics.s sVar) {
        r2<j0<?>, Object> r2VarQ = sVar.q();
        androidx.compose.ui.semantics.r rVar = androidx.compose.ui.semantics.r.f36017a;
        return r2VarQ.f(rVar.k()) || sVar.q().f(rVar.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(androidx.compose.ui.semantics.s sVar) {
        return sVar.q().f(androidx.compose.ui.semantics.f0.f35911a.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(androidx.compose.ui.semantics.s sVar) {
        r2<j0<?>, Object> r2VarQ = sVar.q();
        androidx.compose.ui.semantics.r rVar = androidx.compose.ui.semantics.r.f36017a;
        if (r2VarQ.f(rVar.k()) || sVar.q().f(rVar.n())) {
            return true;
        }
        r2<j0<?>, Object> r2VarQ2 = sVar.q();
        androidx.compose.ui.semantics.f0 f0Var = androidx.compose.ui.semantics.f0.f35911a;
        return r2VarQ2.f(f0Var.e()) || sVar.q().f(f0Var.c());
    }
}