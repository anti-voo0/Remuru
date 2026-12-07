package androidx.compose.ui.autofill;

import android.graphics.Rect;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import androidx.annotation.x0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidAutofill.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/compose/ui/autofill/b;", "Landroidx/compose/ui/autofill/j;", "Landroid/view/View;", "view", "Landroidx/compose/ui/autofill/u;", "autofillTree", "<init>", "(Landroid/view/View;Landroidx/compose/ui/autofill/u;)V", "Landroidx/compose/ui/autofill/s;", "autofillNode", "", "a", "(Landroidx/compose/ui/autofill/s;)V", "b", "Landroid/view/View;", "f", "()Landroid/view/View;", "Landroidx/compose/ui/autofill/u;", "d", "()Landroidx/compose/ui/autofill/u;", "Landroid/view/autofill/AutofillManager;", "c", "Landroid/view/autofill/AutofillManager;", "()Landroid/view/autofill/AutofillManager;", "autofillManager", "Landroid/view/autofill/AutofillId;", "Landroid/view/autofill/AutofillId;", "e", "()Landroid/view/autofill/AutofillId;", "g", "(Landroid/view/autofill/AutofillId;)V", "rootAutofillId", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@x0(26)
@SourceDebugExtension({"SMAP\nAndroidAutofill.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,148:1\n91#2,5:149\n27#3:154\n27#3:155\n27#3:156\n27#3:157\n*S KotlinDebug\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill\n*L\n53#1:149,5\n67#1:154\n68#1:155\n69#1:156\n70#1:157\n*E\n"})
public final class b implements j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31700e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f31701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final u f31702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final AutofillManager f31703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private AutofillId f31704d;

    public b(@qd.l View view, @qd.l u uVar) {
        this.f31701a = view;
        this.f31702b = uVar;
        AutofillManager autofillManager = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.");
        }
        this.f31703c = autofillManager;
        view.setImportantForAutofill(1);
        AutofillId autofillIdA = androidx.compose.ui.platform.coreshims.d.a(view).a();
        if (autofillIdA == null) {
            throw a.a("Required value was null.");
        }
        this.f31704d = autofillIdA;
    }

    @Override // androidx.compose.ui.autofill.j
    public void a(@qd.l s sVar) {
        o0.j jVarB = sVar.b();
        if (jVarB == null) {
            throw new IllegalStateException("requestAutofill called before onChildPositioned()");
        }
        this.f31703c.notifyViewEntered(this.f31701a, sVar.c(), new Rect(Math.round(jVarB.t()), Math.round(jVarB.B()), Math.round(jVarB.x()), Math.round(jVarB.j())));
    }

    @Override // androidx.compose.ui.autofill.j
    public void b(@qd.l s sVar) {
        this.f31703c.notifyViewExited(this.f31701a, sVar.c());
    }

    @qd.l
    public final AutofillManager c() {
        return this.f31703c;
    }

    @qd.l
    public final u d() {
        return this.f31702b;
    }

    @qd.l
    public final AutofillId e() {
        return this.f31704d;
    }

    @qd.l
    public final View f() {
        return this.f31701a;
    }

    public final void g(@qd.l AutofillId autofillId) {
        this.f31704d = autofillId;
    }
}