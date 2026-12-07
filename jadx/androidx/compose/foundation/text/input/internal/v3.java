package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InputMethodManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010&¨\u0006("}, d2 = {"Landroidx/compose/foundation/text/input/internal/v3;", "Landroidx/compose/foundation/text/input/internal/t3;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "isActive", "()Z", "", "b", "()V", "f", "c", "", "token", "Landroid/view/inputmethod/ExtractedText;", "extractedText", "e", "(ILandroid/view/inputmethod/ExtractedText;)V", "selectionStart", "selectionEnd", "compositionStart", "compositionEnd", "a", "(IIII)V", "Landroid/view/inputmethod/CursorAnchorInfo;", "cursorAnchorInfo", "d", "(Landroid/view/inputmethod/CursorAnchorInfo;)V", "g", "Landroid/view/View;", "Landroid/view/inputmethod/InputMethodManager;", "Lkotlin/Lazy;", "i", "()Landroid/view/inputmethod/InputMethodManager;", "imm", "Landroidx/core/view/m1;", "Landroidx/core/view/m1;", "softwareKeyboardControllerCompat", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class v3 implements t3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14519d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f14520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Lazy f14521b = LazyKt.b(LazyThreadSafetyMode.NONE, new Function0() { // from class: androidx.compose.foundation.text.input.internal.u3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return v3.j(this.f14462a);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.core.view.m1 f14522c;

    public v3(@qd.l View view) {
        this.f14520a = view;
        this.f14522c = new androidx.core.view.m1(view);
    }

    private final InputMethodManager i() {
        return (InputMethodManager) this.f14521b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InputMethodManager j(v3 v3Var) {
        Object systemService = v3Var.f14520a.getContext().getSystemService("input_method");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) systemService;
    }

    @Override // androidx.compose.foundation.text.input.internal.t3
    public void a(int i10, int i11, int i12, int i13) {
        i().updateSelection(this.f14520a, i10, i11, i12, i13);
    }

    @Override // androidx.compose.foundation.text.input.internal.t3
    public void b() {
        i().restartInput(this.f14520a);
    }

    @Override // androidx.compose.foundation.text.input.internal.t3
    public void c() {
        this.f14522c.a();
    }

    @Override // androidx.compose.foundation.text.input.internal.t3
    public void d(@qd.l CursorAnchorInfo cursorAnchorInfo) {
        i().updateCursorAnchorInfo(this.f14520a, cursorAnchorInfo);
    }

    @Override // androidx.compose.foundation.text.input.internal.t3
    public void e(int i10, @qd.l ExtractedText extractedText) {
        i().updateExtractedText(this.f14520a, i10, extractedText);
    }

    @Override // androidx.compose.foundation.text.input.internal.t3
    public void f() {
        this.f14522c.b();
    }

    @Override // androidx.compose.foundation.text.input.internal.t3
    public void g() {
        if (Build.VERSION.SDK_INT >= 34) {
            o oVar = o.f14133a;
            InputMethodManager inputMethodManagerI = i();
            View view = this.f14520a;
            oVar.getClass();
            inputMethodManagerI.startStylusHandwriting(view);
        }
    }

    @Override // androidx.compose.foundation.text.input.internal.t3
    public boolean isActive() {
        return i().isActive(this.f14520a);
    }
}