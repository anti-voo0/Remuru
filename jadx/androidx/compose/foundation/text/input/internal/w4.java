package androidx.compose.foundation.text.input.internal;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Parcelable;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import androidx.core.view.inputmethod.c;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StatelessInputConnection.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000½\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001u\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u001f\u0010%\u001a\u00020\b2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010!J\u001f\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH\u0016¢\u0006\u0004\b&\u0010!J\u001f\u0010'\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010!J\u000f\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\nJ\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\fH\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\fH\u0016¢\u0006\u0004\b1\u00100J\u0019\u00102\u001a\u0004\u0018\u00010\u00192\u0006\u0010.\u001a\u00020\fH\u0016¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\b2\u0006\u00104\u001a\u00020\fH\u0016¢\u0006\u0004\b5\u00106J+\u0010=\u001a\u00020\u000e2\u0006\u00108\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u0001092\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J!\u0010B\u001a\u00020\b2\u0006\u00108\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ!\u0010G\u001a\u00020F2\b\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010.\u001a\u00020\fH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\f2\u0006\u0010I\u001a\u00020\fH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\b2\u0006\u0010L\u001a\u00020\fH\u0016¢\u0006\u0004\bM\u00106J\u0017\u0010O\u001a\u00020\b2\u0006\u0010N\u001a\u00020\fH\u0016¢\u0006\u0004\bO\u00106J\u0019\u0010Q\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010PH\u0016¢\u0006\u0004\bQ\u0010RJ\u0019\u0010U\u001a\u00020\b2\b\u0010T\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0004\bU\u0010VJ\u0011\u0010X\u001a\u0004\u0018\u00010WH\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010[\u001a\u00020\b2\u0006\u0010Z\u001a\u00020\fH\u0016¢\u0006\u0004\b[\u00106J\u0017\u0010]\u001a\u00020\b2\u0006\u0010\\\u001a\u00020\bH\u0016¢\u0006\u0004\b]\u0010^J#\u0010b\u001a\u00020\b2\b\u0010_\u001a\u0004\u0018\u00010\u00112\b\u0010a\u001a\u0004\u0018\u00010`H\u0016¢\u0006\u0004\bb\u0010cJ)\u0010g\u001a\u00020\b2\u0006\u0010e\u001a\u00020d2\u0006\u0010.\u001a\u00020\f2\b\u0010f\u001a\u0004\u0018\u00010`H\u0016¢\u0006\u0004\bg\u0010hR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR+\u0010t\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u00020\u000e0o¢\u0006\u0002\bq0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010w\u001a\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010vR\u001a\u0010z\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u000b\u0010x\u0012\u0004\by\u0010\u0018R\u0014\u0010\u001a\u001a\u00020{8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}¨\u0006~"}, d2 = {"Landroidx/compose/foundation/text/input/internal/w4;", "Landroid/view/inputmethod/InputConnection;", "Landroidx/compose/foundation/text/input/internal/b7;", "session", "Landroid/view/inputmethod/EditorInfo;", "editorInfo", "<init>", "(Landroidx/compose/foundation/text/input/internal/b7;Landroid/view/inputmethod/EditorInfo;)V", "", "d", "()Z", "e", "", "code", "", "i", "(I)V", "", "message", "h", "(Ljava/lang/String;)V", "beginBatchEdit", "endBatchEdit", "closeConnection", "()V", "", "text", "newCursorPosition", "commitText", "(Ljava/lang/CharSequence;I)Z", "start", "end", "setComposingRegion", "(II)Z", "setComposingText", "beforeLength", "afterLength", "deleteSurroundingTextInCodePoints", "deleteSurroundingText", "setSelection", "finishComposingText", "Landroid/view/KeyEvent;", "event", "sendKeyEvent", "(Landroid/view/KeyEvent;)Z", "maxChars", "flags", "getTextBeforeCursor", "(II)Ljava/lang/CharSequence;", "getTextAfterCursor", "getSelectedText", "(I)Ljava/lang/CharSequence;", "cursorUpdateMode", "requestCursorUpdates", "(I)Z", "Landroid/view/inputmethod/HandwritingGesture;", "gesture", "Ljava/util/concurrent/Executor;", "executor", "Ljava/util/function/IntConsumer;", "consumer", "performHandwritingGesture", "(Landroid/view/inputmethod/HandwritingGesture;Ljava/util/concurrent/Executor;Ljava/util/function/IntConsumer;)V", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "Landroid/os/CancellationSignal;", "cancellationSignal", "previewHandwritingGesture", "(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z", "Landroid/view/inputmethod/ExtractedTextRequest;", "request", "Landroid/view/inputmethod/ExtractedText;", "getExtractedText", "(Landroid/view/inputmethod/ExtractedTextRequest;I)Landroid/view/inputmethod/ExtractedText;", "reqModes", "getCursorCapsMode", "(I)I", "id", "performContextMenuAction", "editorAction", "performEditorAction", "Landroid/view/inputmethod/CompletionInfo;", "commitCompletion", "(Landroid/view/inputmethod/CompletionInfo;)Z", "Landroid/view/inputmethod/CorrectionInfo;", "correctionInfo", "commitCorrection", "(Landroid/view/inputmethod/CorrectionInfo;)Z", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "states", "clearMetaKeyStates", "enabled", "reportFullscreenMode", "(Z)Z", "action", "Landroid/os/Bundle;", "data", "performPrivateCommand", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "Landroid/view/inputmethod/InputContentInfo;", "inputContentInfo", "opts", "commitContent", "(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z", "a", "Landroidx/compose/foundation/text/input/internal/b7;", "b", "I", "batchDepth", "Landroidx/compose/runtime/collection/d;", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/input/internal/i3;", "Lkotlin/ExtensionFunctionType;", "c", "Landroidx/compose/runtime/collection/d;", "editCommands", "androidx/compose/foundation/text/input/internal/w4$b", "Landroidx/compose/foundation/text/input/internal/w4$b;", "terminalInputConnection", "Landroid/view/inputmethod/InputConnection;", "f", "commitContentDelegateInputConnection", "Landroidx/compose/foundation/text/input/m;", "g", "()Landroidx/compose/foundation/text/input/m;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nStatelessInputConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatelessInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/StatelessInputConnection\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,661:1\n1107#2:662\n1085#2,2:663\n*S KotlinDebug\n*F\n+ 1 StatelessInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/StatelessInputConnection\n*L\n112#1:662\n112#1:663,2\n*E\n"})
public final class w4 implements InputConnection {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f14549f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b7 f14550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<Function1<i3, Unit>> f14552c = new androidx.compose.runtime.collection.d<>(new Function1[16], 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final b f14553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final InputConnection f14554e;

    /* JADX INFO: compiled from: StatelessInputConnection.android.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/foundation/text/input/internal/w4$a", "Landroidx/core/view/inputmethod/c$d;", "Landroidx/core/view/inputmethod/d;", "inputContentInfo", "", "flags", "Landroid/os/Bundle;", "opts", "", "a", "(Landroidx/core/view/inputmethod/d;ILandroid/os/Bundle;)Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements c.d {
        a() {
        }

        @Override // androidx.core.view.inputmethod.c.d
        public boolean a(androidx.core.view.inputmethod.d dVar, int i10, Bundle bundle) {
            if ((i10 & 1) != 0) {
                try {
                    dVar.e();
                    Object objF = dVar.f();
                    Intrinsics.n(objF, "null cannot be cast to non-null type android.os.Parcelable");
                    Parcelable parcelable = (Parcelable) objF;
                    bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                    bundle.putParcelable("EXTRA_INPUT_CONTENT_INFO", parcelable);
                } catch (Exception e10) {
                    w4 w4Var = w4.this;
                    e10.toString();
                    w4Var.getClass();
                    return false;
                }
            }
            return w4.this.f14550a.f(x4.i(dVar, bundle));
        }
    }

    /* JADX INFO: compiled from: StatelessInputConnection.android.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/compose/foundation/text/input/internal/w4$b", "Landroid/view/inputmethod/InputConnectionWrapper;", "Landroid/view/inputmethod/InputContentInfo;", "inputContentInfo", "", "flags", "Landroid/os/Bundle;", "opts", "", "commitContent", "(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z", "", "action", "data", "performPrivateCommand", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends InputConnectionWrapper {
        b(w4 w4Var) {
            super(w4Var, false);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
            return false;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String str, Bundle bundle) {
            return true;
        }
    }

    public w4(@qd.l b7 b7Var, @qd.l EditorInfo editorInfo) {
        this.f14550a = b7Var;
        b bVar = new b(this, false);
        this.f14553d = bVar;
        this.f14554e = androidx.core.view.inputmethod.c.e(bVar, editorInfo, new a());
    }

    private final boolean d() {
        this.f14550a.beginBatchEdit();
        return true;
    }

    private final boolean e() {
        return this.f14550a.endBatchEdit();
    }

    private static /* synthetic */ void f() {
    }

    private final androidx.compose.foundation.text.input.m g() {
        return this.f14550a.b();
    }

    private final void h(String str) {
    }

    private final void i(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        this.f14550a.beginBatchEdit();
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i10) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.f14552c.clear();
        this.f14551b = 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(@qd.m CompletionInfo completionInfo) {
        Objects.toString(completionInfo != null ? completionInfo.getText() : null);
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(@qd.l InputContentInfo inputContentInfo, int i10, @qd.m Bundle bundle) {
        Objects.toString(inputContentInfo);
        Objects.toString(bundle);
        i iVar = i.f13986a;
        InputConnection inputConnection = this.f14554e;
        iVar.getClass();
        return inputConnection.commitContent(inputContentInfo, i10, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(@qd.m CorrectionInfo correctionInfo) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(@qd.m CharSequence charSequence, int i10) {
        Objects.toString(charSequence);
        if (charSequence == null) {
            return true;
        }
        q3.h(this.f14550a, charSequence.toString(), i10);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        q3.j(this.f14550a, i10, i11);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        q3.l(this.f14550a, i10, i11);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return this.f14550a.endBatchEdit();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        q3.n(this.f14550a);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i10) {
        return TextUtils.getCapsMode(this.f14550a.b(), androidx.compose.ui.text.t4.l(this.f14550a.b().h()), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.l
    public ExtractedText getExtractedText(@qd.m ExtractedTextRequest extractedTextRequest, int i10) {
        Objects.toString(extractedTextRequest);
        return x4.f(this.f14550a.b());
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.m
    public Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.m
    public CharSequence getSelectedText(int i10) {
        if (androidx.compose.ui.text.t4.h(this.f14550a.b().h())) {
            return null;
        }
        return androidx.compose.foundation.text.input.n.a(this.f14550a.b()).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.l
    public CharSequence getTextAfterCursor(int i10, int i11) {
        return androidx.compose.foundation.text.input.n.b(this.f14550a.b(), i10).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.l
    public CharSequence getTextBeforeCursor(int i10, int i11) {
        return androidx.compose.foundation.text.input.n.c(this.f14550a.b(), i10).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i10) {
        switch (i10) {
            case R.id.selectAll:
                b7 b7Var = this.f14550a;
                q3.x(b7Var, 0, b7Var.b().length());
                return false;
            case R.id.cut:
                i(277);
                return false;
            case R.id.copy:
                i(278);
                return false;
            case R.id.paste:
                i(279);
                return false;
            default:
                return false;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i10) {
        int i11;
        if (i10 != 0) {
            switch (i10) {
                case 2:
                    androidx.compose.ui.text.input.t.f36758b.getClass();
                    i11 = androidx.compose.ui.text.input.t.f36762f;
                    break;
                case 3:
                    androidx.compose.ui.text.input.t.f36758b.getClass();
                    i11 = androidx.compose.ui.text.input.t.f36763g;
                    break;
                case 4:
                    androidx.compose.ui.text.input.t.f36758b.getClass();
                    i11 = androidx.compose.ui.text.input.t.f36764h;
                    break;
                case 5:
                    androidx.compose.ui.text.input.t.f36758b.getClass();
                    i11 = androidx.compose.ui.text.input.t.f36766j;
                    break;
                case 6:
                    androidx.compose.ui.text.input.t.f36758b.getClass();
                    i11 = androidx.compose.ui.text.input.t.f36767k;
                    break;
                case 7:
                    androidx.compose.ui.text.input.t.f36758b.getClass();
                    i11 = androidx.compose.ui.text.input.t.f36765i;
                    break;
                default:
                    androidx.compose.ui.text.input.t.f36758b.getClass();
                    i11 = androidx.compose.ui.text.input.t.f36760d;
                    break;
            }
        } else {
            androidx.compose.ui.text.input.t.f36758b.getClass();
            i11 = androidx.compose.ui.text.input.t.f36760d;
        }
        this.f14550a.a(i11);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public void performHandwritingGesture(@qd.l HandwritingGesture handwritingGesture, @qd.m Executor executor, @qd.m IntConsumer intConsumer) {
        Objects.toString(handwritingGesture);
        Objects.toString(executor);
        Objects.toString(intConsumer);
        if (Build.VERSION.SDK_INT < 34) {
            return;
        }
        m.f14096a.b(this.f14550a, handwritingGesture, executor, intConsumer);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(@qd.m String str, @qd.m Bundle bundle) {
        Objects.toString(bundle);
        return this.f14554e.performPrivateCommand(str, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean previewHandwritingGesture(@qd.l PreviewableHandwritingGesture previewableHandwritingGesture, @qd.m CancellationSignal cancellationSignal) {
        Objects.toString(previewableHandwritingGesture);
        Objects.toString(cancellationSignal);
        if (Build.VERSION.SDK_INT < 34) {
            return false;
        }
        m mVar = m.f14096a;
        b7 b7Var = this.f14550a;
        mVar.getClass();
        return b7Var.previewHandwritingGesture(previewableHandwritingGesture, cancellationSignal);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z10) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i10) {
        this.f14550a.requestCursorUpdates(i10);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(@qd.l KeyEvent keyEvent) {
        Objects.toString(keyEvent);
        this.f14550a.sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i10, int i11) {
        q3.s(this.f14550a, i10, i11);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(@qd.m CharSequence charSequence, int i10) {
        Objects.toString(charSequence);
        if (charSequence == null) {
            return true;
        }
        b7 b7Var = this.f14550a;
        String string = charSequence.toString();
        Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        q3.u(b7Var, string, i10, spanned != null ? x4.e(spanned) : null);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i10, int i11) {
        q3.x(this.f14550a, i10, i11);
        this.f14550a.d(false);
        return true;
    }
}