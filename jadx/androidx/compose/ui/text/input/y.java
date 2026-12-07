package androidx.compose.ui.text.input;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.m1;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: InputMethodManager.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this class in foundation is used by the legacy BasicTextField.")
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u001b\u0010#\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/ui/text/input/y;", "Landroidx/compose/ui/text/input/x;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "", "isActive", "()Z", "", "b", "()V", "f", "c", "", "token", "Landroid/view/inputmethod/ExtractedText;", "extractedText", "e", "(ILandroid/view/inputmethod/ExtractedText;)V", "selectionStart", "selectionEnd", "compositionStart", "compositionEnd", "a", "(IIII)V", "Landroid/view/inputmethod/CursorAnchorInfo;", "cursorAnchorInfo", "d", "(Landroid/view/inputmethod/CursorAnchorInfo;)V", "Landroid/view/View;", "Landroid/view/inputmethod/InputMethodManager;", "Lkotlin/Lazy;", "h", "()Landroid/view/inputmethod/InputMethodManager;", "imm", "Landroidx/core/view/m1;", "Landroidx/core/view/m1;", "softwareKeyboardControllerCompat", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class y implements x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f36788d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f36789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Lazy f36790b = LazyKt.b(LazyThreadSafetyMode.NONE, new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final m1 f36791c;

    /* JADX INFO: compiled from: InputMethodManager.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/view/inputmethod/InputMethodManager;", "d", "()Landroid/view/inputmethod/InputMethodManager;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<InputMethodManager> {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final InputMethodManager invoke() {
            Object systemService = y.this.f36789a.getContext().getSystemService("input_method");
            Intrinsics.n(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    }

    public y(@qd.l View view) {
        this.f36789a = view;
        this.f36791c = new m1(view);
    }

    private final InputMethodManager h() {
        return (InputMethodManager) this.f36790b.getValue();
    }

    @Override // androidx.compose.ui.text.input.x
    public void a(int i10, int i11, int i12, int i13) {
        h().updateSelection(this.f36789a, i10, i11, i12, i13);
    }

    @Override // androidx.compose.ui.text.input.x
    public void b() {
        h().restartInput(this.f36789a);
    }

    @Override // androidx.compose.ui.text.input.x
    public void c() {
        this.f36791c.a();
    }

    @Override // androidx.compose.ui.text.input.x
    public void d(@qd.l CursorAnchorInfo cursorAnchorInfo) {
        h().updateCursorAnchorInfo(this.f36789a, cursorAnchorInfo);
    }

    @Override // androidx.compose.ui.text.input.x
    public void e(int i10, @qd.l ExtractedText extractedText) {
        h().updateExtractedText(this.f36789a, i10, extractedText);
    }

    @Override // androidx.compose.ui.text.input.x
    public void f() {
        this.f36791c.b();
    }

    @Override // androidx.compose.ui.text.input.x
    public boolean isActive() {
        return h().isActive(this.f36789a);
    }
}