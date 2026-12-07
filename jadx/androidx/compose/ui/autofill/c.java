package androidx.compose.ui.autofill;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import androidx.annotation.x0;
import androidx.collection.a3;
import androidx.collection.b2;
import androidx.collection.n2;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.node.l0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidAutofillManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B/\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J#\u0010\u0017\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u001b\u0010&\u001a\u00020\u00102\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b*\u0010)J\u001f\u0010-\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b/\u0010)J\u0017\u00100\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b0\u0010)J\u000f\u00101\u001a\u00020\u0010H\u0000¢\u0006\u0004\b1\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00107R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010<R\u0016\u0010?\u001a\u00020=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010>R\u0016\u0010B\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010AR\u0016\u0010E\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010DR\u0016\u0010H\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010G¨\u0006I"}, d2 = {"Landroidx/compose/ui/autofill/c;", "Landroidx/compose/ui/autofill/q;", "Landroidx/compose/ui/semantics/w;", "Landroidx/compose/ui/focus/r;", "Landroidx/compose/ui/autofill/d0;", "platformAutofillManager", "Landroidx/compose/ui/semantics/d0;", "semanticsOwner", "Landroid/view/View;", "view", "Landroidx/compose/ui/spatial/j;", "rectManager", "", "packageName", "<init>", "(Landroidx/compose/ui/autofill/d0;Landroidx/compose/ui/semantics/d0;Landroid/view/View;Landroidx/compose/ui/spatial/j;Ljava/lang/String;)V", "", "c", "()V", "b", "Landroidx/compose/ui/focus/x0;", "previous", "current", "T", "(Landroidx/compose/ui/focus/x0;Landroidx/compose/ui/focus/x0;)V", "Landroidx/compose/ui/semantics/u;", "semanticsInfo", "Landroidx/compose/ui/semantics/s;", "previousSemanticsConfiguration", "a", "(Landroidx/compose/ui/semantics/u;Landroidx/compose/ui/semantics/s;)V", "Landroid/view/ViewStructure;", "rootViewStructure", "m", "(Landroid/view/ViewStructure;)V", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "values", "l", "(Landroid/util/SparseArray;)V", "n", "(Landroidx/compose/ui/semantics/u;)V", "j", "", "previousSemanticsId", "k", "(Landroidx/compose/ui/semantics/u;I)V", "i", "g", "h", "Landroidx/compose/ui/autofill/d0;", "f", "()Landroidx/compose/ui/autofill/d0;", "o", "(Landroidx/compose/ui/autofill/d0;)V", "Landroidx/compose/ui/semantics/d0;", "d", "Landroid/view/View;", "e", "Landroidx/compose/ui/spatial/j;", "Ljava/lang/String;", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "reusableRect", "Landroid/view/autofill/AutofillId;", "Landroid/view/autofill/AutofillId;", "rootAutofillId", "Landroidx/collection/b2;", "Landroidx/collection/b2;", "currentlyDisplayedIDs", "", "Z", "pendingAutofillCommit", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@x0(26)
@SourceDebugExtension({"SMAP\nAndroidAutofillManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofillManager.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillManager\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectList\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n*L\n1#1,346:1\n91#2,5:347\n80#3:352\n80#3:353\n35#4,5:354\n24#5:359\n*S KotlinDebug\n*F\n+ 1 AndroidAutofillManager.android.kt\nandroidx/compose/ui/autofill/AndroidAutofillManager\n*L\n68#1:347,5\n208#1:352\n209#1:353\n211#1:354,5\n236#1:359\n*E\n"})
public final class c extends q implements androidx.compose.ui.semantics.w, androidx.compose.ui.focus.r {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f31707k = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private d0 f31708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.semantics.d0 f31709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final View f31710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.spatial.j f31711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final String f31712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private Rect f31713g = new Rect();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private AutofillId f31714h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private b2 f31715i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f31716j;

    /* JADX INFO: compiled from: AndroidAutofillManager.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31717a;

        static {
            int[] iArr = new int[x0.a.values().length];
            try {
                iArr[x0.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x0.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f31717a = iArr;
        }
    }

    /* JADX INFO: compiled from: AndroidAutofillManager.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "l", "t", "r", "b", "", "d", "(IIII)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function4<Integer, Integer, Integer, Integer, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f31719c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10) {
            super(4);
            this.f31719c = i10;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(Integer num, Integer num2, Integer num3, Integer num4) {
            d(num.intValue(), num2.intValue(), num3.intValue(), num4.intValue());
            return Unit.f107790a;
        }

        public final void d(int i10, int i11, int i12, int i13) {
            c.this.f().b(c.this.f31710d, this.f31719c, new Rect(i10, i11, i12, i13));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.autofill.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidAutofillManager.android.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "left", "top", "right", "bottom", "", "d", "(IIII)V"}, k = 3, mv = {2, 1, 0})
    static final class C0225c extends Lambda implements Function4<Integer, Integer, Integer, Integer, Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.semantics.u f31721c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0225c(androidx.compose.ui.semantics.u uVar) {
            super(4);
            this.f31721c = uVar;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(Integer num, Integer num2, Integer num3, Integer num4) {
            d(num.intValue(), num2.intValue(), num3.intValue(), num4.intValue());
            return Unit.f107790a;
        }

        public final void d(int i10, int i11, int i12, int i13) {
            c.this.f31713g.set(i10, i11, i12, i13);
            c.this.f().d(c.this.f31710d, this.f31721c.Z(), c.this.f31713g);
        }
    }

    public c(@qd.l d0 d0Var, @qd.l androidx.compose.ui.semantics.d0 d0Var2, @qd.l View view, @qd.l androidx.compose.ui.spatial.j jVar, @qd.l String str) {
        this.f31708b = d0Var;
        this.f31709c = d0Var2;
        this.f31710d = view;
        this.f31711e = jVar;
        this.f31712f = str;
        view.setImportantForAutofill(1);
        AutofillId autofillIdA = androidx.compose.ui.platform.coreshims.d.a(view).a();
        if (autofillIdA == null) {
            throw androidx.compose.ui.autofill.a.a("Required value was null.");
        }
        this.f31714h = autofillIdA;
        this.f31715i = new b2(0, 1, null);
    }

    @Override // androidx.compose.ui.focus.r
    public void T(@qd.m androidx.compose.ui.focus.x0 x0Var, @qd.m androidx.compose.ui.focus.x0 x0Var2) {
        l0 l0VarZ;
        androidx.compose.ui.semantics.s sVarX0;
        l0 l0VarZ2;
        androidx.compose.ui.semantics.s sVarX02;
        if (x0Var != null && (l0VarZ2 = androidx.compose.ui.node.k.z(x0Var)) != null && (sVarX02 = l0VarZ2.x0()) != null && d.d(sVarX02)) {
            this.f31708b.c(this.f31710d, l0VarZ2.Z());
        }
        if (x0Var2 == null || (l0VarZ = androidx.compose.ui.node.k.z(x0Var2)) == null || (sVarX0 = l0VarZ.x0()) == null || !d.d(sVarX0)) {
            return;
        }
        int iZ = l0VarZ.Z();
        this.f31711e.f().G(iZ, new b(iZ));
    }

    @Override // androidx.compose.ui.semantics.w
    public void a(@qd.l androidx.compose.ui.semantics.u uVar, @qd.m androidx.compose.ui.semantics.s sVar) {
        androidx.compose.ui.text.f fVar;
        androidx.compose.ui.text.f fVar2;
        androidx.compose.ui.semantics.s sVarX0 = uVar.x0();
        int iZ = uVar.Z();
        String strM = (sVar == null || (fVar2 = (androidx.compose.ui.text.f) androidx.compose.ui.semantics.t.a(sVar, androidx.compose.ui.semantics.f0.f35911a.p())) == null) ? null : fVar2.m();
        String strM2 = (sVarX0 == null || (fVar = (androidx.compose.ui.text.f) androidx.compose.ui.semantics.t.a(sVarX0, androidx.compose.ui.semantics.f0.f35911a.p())) == null) ? null : fVar.m();
        boolean z10 = false;
        if (strM != strM2) {
            if (strM == null) {
                this.f31708b.e(this.f31710d, iZ, true);
            } else if (strM2 == null) {
                this.f31708b.e(this.f31710d, iZ, false);
            } else if (Intrinsics.g((x) androidx.compose.ui.semantics.t.a(sVarX0, androidx.compose.ui.semantics.f0.f35911a.c()), x.f31752a.d())) {
                d0 d0Var = this.f31708b;
                View view = this.f31710d;
                k.f31732a.getClass();
                d0Var.a(view, iZ, AutofillValue.forText(w.b(strM2)));
            }
        }
        x0.a aVar = sVar != null ? (x0.a) androidx.compose.ui.semantics.t.a(sVar, androidx.compose.ui.semantics.f0.f35911a.S()) : null;
        x0.a aVar2 = sVarX0 != null ? (x0.a) androidx.compose.ui.semantics.t.a(sVarX0, androidx.compose.ui.semantics.f0.f35911a.S()) : null;
        if (aVar != aVar2) {
            if (aVar == null) {
                this.f31708b.e(this.f31710d, iZ, true);
            } else if (aVar2 == null) {
                this.f31708b.e(this.f31710d, iZ, false);
            } else if (Intrinsics.g((x) androidx.compose.ui.semantics.t.a(sVarX0, androidx.compose.ui.semantics.f0.f35911a.c()), x.f31752a.e())) {
                int i10 = a.f31717a[aVar2.ordinal()];
                Boolean bool = i10 != 1 ? i10 != 2 ? null : Boolean.FALSE : Boolean.TRUE;
                if (bool != null) {
                    d0 d0Var2 = this.f31708b;
                    View view2 = this.f31710d;
                    k kVar = k.f31732a;
                    boolean zBooleanValue = bool.booleanValue();
                    kVar.getClass();
                    d0Var2.a(view2, iZ, AutofillValue.forToggle(zBooleanValue));
                }
            }
        }
        b0 b0Var = sVar != null ? (b0) androidx.compose.ui.semantics.t.a(sVar, androidx.compose.ui.semantics.f0.f35911a.i()) : null;
        b0 b0Var2 = sVarX0 != null ? (b0) androidx.compose.ui.semantics.t.a(sVarX0, androidx.compose.ui.semantics.f0.f35911a.i()) : null;
        if (!Intrinsics.g(b0Var, b0Var2)) {
            if (b0Var == null) {
                this.f31708b.e(this.f31710d, iZ, true);
            } else if (b0Var2 == null) {
                this.f31708b.e(this.f31710d, iZ, false);
            } else {
                this.f31708b.a(this.f31710d, iZ, ((i) b0Var2).g());
            }
        }
        boolean z11 = sVar != null && d.e(sVar);
        if (sVarX0 != null && d.e(sVarX0)) {
            z10 = true;
        }
        if (z11 != z10) {
            if (z10) {
                this.f31715i.G(iZ);
            } else {
                this.f31715i.X(iZ);
            }
        }
    }

    @Override // androidx.compose.ui.autofill.q
    public void b() {
        this.f31708b.cancel();
    }

    @Override // androidx.compose.ui.autofill.q
    public void c() {
        this.f31708b.commit();
    }

    @qd.l
    public final d0 f() {
        return this.f31708b;
    }

    public final void g(@qd.l androidx.compose.ui.semantics.u uVar) {
        if (this.f31715i.X(uVar.Z())) {
            this.f31708b.e(this.f31710d, uVar.Z(), false);
        }
    }

    public final void h() {
        if (this.f31715i.p() && this.f31716j) {
            this.f31708b.commit();
            this.f31716j = false;
        }
        if (this.f31715i.q()) {
            this.f31716j = true;
        }
    }

    public final void i(@qd.l androidx.compose.ui.semantics.u uVar) {
        if (this.f31715i.X(uVar.Z())) {
            this.f31708b.e(this.f31710d, uVar.Z(), false);
        }
    }

    public final void j(@qd.l androidx.compose.ui.semantics.u uVar) {
        androidx.compose.ui.semantics.s sVarX0 = uVar.x0();
        if (sVarX0 == null || !d.e(sVarX0)) {
            return;
        }
        this.f31715i.G(uVar.Z());
        this.f31708b.e(this.f31710d, uVar.Z(), true);
    }

    public final void k(@qd.l androidx.compose.ui.semantics.u uVar, int i10) {
        if (this.f31715i.X(i10)) {
            this.f31708b.e(this.f31710d, i10, false);
        }
        androidx.compose.ui.semantics.s sVarX0 = uVar.x0();
        if (sVarX0 == null || !d.e(sVarX0)) {
            return;
        }
        this.f31715i.G(uVar.Z());
        this.f31708b.e(this.f31710d, uVar.Z(), true);
    }

    public final void l(@qd.l SparseArray<AutofillValue> sparseArray) {
        androidx.compose.ui.semantics.s sVarX0;
        Function1 function1;
        Function1 function12;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            AutofillValue autofillValue = sparseArray.get(iKeyAt);
            androidx.compose.ui.semantics.u uVarA = this.f31709c.a(iKeyAt);
            if (uVarA != null && (sVarX0 = uVarA.x0()) != null) {
                androidx.compose.ui.semantics.r rVar = androidx.compose.ui.semantics.r.f36017a;
                androidx.compose.ui.semantics.a aVar = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(sVarX0, rVar.k());
                if (aVar != null && (function12 = (Function1) aVar.a()) != null) {
                    k.f31732a.getClass();
                }
                androidx.compose.ui.semantics.a aVar2 = (androidx.compose.ui.semantics.a) androidx.compose.ui.semantics.t.a(sVarX0, rVar.n());
                if (aVar2 != null && (function1 = (Function1) aVar2.a()) != null) {
                }
            }
        }
    }

    public final void m(@qd.l ViewStructure viewStructure) {
        k kVar = k.f31732a;
        androidx.compose.ui.semantics.u uVarC = this.f31709c.c();
        f0.a(viewStructure, uVarC, this.f31714h, this.f31712f, this.f31711e);
        n2 n2VarI = a3.i(uVarC, viewStructure);
        while (n2VarI.I()) {
            Object objJ0 = n2VarI.J0(n2VarI.f6298b - 1);
            Intrinsics.n(objJ0, "null cannot be cast to non-null type android.view.ViewStructure");
            ViewStructure viewStructure2 = (ViewStructure) objJ0;
            Object objJ02 = n2VarI.J0(n2VarI.f6298b - 1);
            Intrinsics.n(objJ02, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo");
            List<androidx.compose.ui.semantics.u> listY0 = ((androidx.compose.ui.semantics.u) objJ02).y0();
            int size = listY0.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.semantics.u uVar = listY0.get(i10);
                if (!uVar.c0() && uVar.z() && uVar.b0()) {
                    androidx.compose.ui.semantics.s sVarX0 = uVar.x0();
                    if (sVarX0 == null || !d.f(sVarX0)) {
                        n2VarI.a0(uVar);
                        n2VarI.a0(viewStructure2);
                    } else {
                        kVar.getClass();
                        ViewStructure viewStructureNewChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                        f0.a(viewStructureNewChild, uVar, this.f31714h, this.f31712f, this.f31711e);
                        n2VarI.a0(uVar);
                        n2VarI.a0(viewStructureNewChild);
                    }
                }
            }
        }
    }

    public final void n(@qd.l androidx.compose.ui.semantics.u uVar) {
        this.f31711e.f().G(uVar.Z(), new C0225c(uVar));
    }

    public final void o(@qd.l d0 d0Var) {
        this.f31708b = d0Var;
    }
}