package androidx.compose.foundation.text.input.internal;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComposeInputMethodManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\"\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u000bJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u000bJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010!\u001a\u00020\u0006H\u0004¢\u0006\u0004\b!\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0018\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010%R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(¨\u0006*"}, d2 = {"Landroidx/compose/foundation/text/input/internal/v;", "Landroidx/compose/foundation/text/input/internal/u;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Landroid/view/inputmethod/InputMethodManager;", "j", "()Landroid/view/inputmethod/InputMethodManager;", "", "b", "()V", "f", "c", "", "token", "Landroid/view/inputmethod/ExtractedText;", "extractedText", "e", "(ILandroid/view/inputmethod/ExtractedText;)V", "selectionStart", "selectionEnd", "compositionStart", "compositionEnd", "a", "(IIII)V", "Landroid/view/inputmethod/CursorAnchorInfo;", "info", "d", "(Landroid/view/inputmethod/CursorAnchorInfo;)V", "g", "i", "h", "l", "Landroid/view/View;", "k", "()Landroid/view/View;", "Landroid/view/inputmethod/InputMethodManager;", "imm", "Landroidx/core/view/m1;", "Landroidx/core/view/m1;", "softwareKeyboardControllerCompat", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposeInputMethodManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeInputMethodManager.android.kt\nandroidx/compose/foundation/text/input/internal/ComposeInputMethodManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
abstract class v implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final View f14516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private InputMethodManager f14517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.core.view.m1 f14518c;

    public v(@qd.l View view) {
        this.f14516a = view;
        this.f14518c = new androidx.core.view.m1(view);
    }

    private final InputMethodManager j() {
        Object systemService = this.f14516a.getContext().getSystemService("input_method");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) systemService;
    }

    @Override // androidx.compose.foundation.text.input.internal.u
    public void a(int i10, int i11, int i12, int i13) {
        l().updateSelection(this.f14516a, i10, i11, i12, i13);
    }

    @Override // androidx.compose.foundation.text.input.internal.u
    public void b() {
        l().restartInput(this.f14516a);
    }

    @Override // androidx.compose.foundation.text.input.internal.u
    public void c() {
        this.f14518c.a();
    }

    @Override // androidx.compose.foundation.text.input.internal.u
    public void d(@qd.l CursorAnchorInfo cursorAnchorInfo) {
        l().updateCursorAnchorInfo(this.f14516a, cursorAnchorInfo);
    }

    @Override // androidx.compose.foundation.text.input.internal.u
    public void e(int i10, @qd.l ExtractedText extractedText) {
        l().updateExtractedText(this.f14516a, i10, extractedText);
    }

    @Override // androidx.compose.foundation.text.input.internal.u
    public void f() {
        this.f14518c.b();
    }

    @Override // androidx.compose.foundation.text.input.internal.u
    public void g() {
    }

    @Override // androidx.compose.foundation.text.input.internal.u
    public void h() {
    }

    @Override // androidx.compose.foundation.text.input.internal.u
    public void i() {
    }

    @qd.l
    protected final View k() {
        return this.f14516a;
    }

    @qd.l
    protected final InputMethodManager l() {
        InputMethodManager inputMethodManager = this.f14517b;
        if (inputMethodManager != null) {
            return inputMethodManager;
        }
        InputMethodManager inputMethodManagerJ = j();
        this.f14517b = inputMethodManagerJ;
        return inputMethodManagerJ;
    }
}