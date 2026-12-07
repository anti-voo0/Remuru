package androidx.compose.foundation.text.input.internal;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.PreviewableHandwritingGesture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RecordingInputConnection.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010!\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0013\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0082\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00112\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010'\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00022\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u001aJ\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u001aJ\u000f\u0010+\u001a\u00020\u0011H\u0016¢\u0006\u0004\b+\u0010,J!\u00100\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u001cH\u0016¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001cH\u0016¢\u0006\u0004\b4\u00105J!\u00106\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010/\u001a\u00020\u001cH\u0016¢\u0006\u0004\b6\u00101J\u001f\u00109\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u001cH\u0016¢\u0006\u0004\b9\u00105J\u001f\u0010:\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u001cH\u0016¢\u0006\u0004\b:\u00105J\u001f\u0010;\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001cH\u0016¢\u0006\u0004\b;\u00105J\u000f\u0010<\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\u001aJ\u0017\u0010?\u001a\u00020\u00062\u0006\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00020-2\u0006\u0010A\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020\u001cH\u0016¢\u0006\u0004\bC\u0010DJ\u001f\u0010E\u001a\u00020-2\u0006\u0010A\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020\u001cH\u0016¢\u0006\u0004\bE\u0010DJ\u0019\u0010F\u001a\u0004\u0018\u00010-2\u0006\u0010B\u001a\u00020\u001cH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u001cH\u0016¢\u0006\u0004\bI\u0010JJ!\u0010N\u001a\u00020M2\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010B\u001a\u00020\u001cH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\u001cH\u0016¢\u0006\u0004\bQ\u0010JJ\u0017\u0010S\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u001cH\u0016¢\u0006\u0004\bS\u0010JJ+\u0010Z\u001a\u00020\u00112\u0006\u0010U\u001a\u00020T2\b\u0010W\u001a\u0004\u0018\u00010V2\b\u0010Y\u001a\u0004\u0018\u00010XH\u0016¢\u0006\u0004\bZ\u0010[J!\u0010_\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\\2\b\u0010^\u001a\u0004\u0018\u00010]H\u0016¢\u0006\u0004\b_\u0010`J\u0019\u0010b\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bb\u0010cJ\u0019\u0010f\u001a\u00020\u00062\b\u0010e\u001a\u0004\u0018\u00010dH\u0016¢\u0006\u0004\bf\u0010gJ\u0011\u0010i\u001a\u0004\u0018\u00010hH\u0016¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\u00062\u0006\u0010k\u001a\u00020\u001cH\u0016¢\u0006\u0004\bl\u0010JJ\u0017\u0010n\u001a\u00020\u00062\u0006\u0010m\u001a\u00020\u0006H\u0016¢\u0006\u0004\bn\u0010oJ\u0017\u0010q\u001a\u00020\u001c2\u0006\u0010p\u001a\u00020\u001cH\u0016¢\u0006\u0004\bq\u0010rJ#\u0010v\u001a\u00020\u00062\b\u0010s\u001a\u0004\u0018\u00010 2\b\u0010u\u001a\u0004\u0018\u00010tH\u0016¢\u0006\u0004\bv\u0010wJ)\u0010{\u001a\u00020\u00062\u0006\u0010y\u001a\u00020x2\u0006\u0010B\u001a\u00020\u001c2\b\u0010z\u001a\u0004\u0018\u00010tH\u0016¢\u0006\u0004\b{\u0010|R\u0018\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001a\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000f\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0005\b\u0083\u0001\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\u000f\n\u0005\b\u0017\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\u000f\n\u0005\b\u0019\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u000f\n\u0005\b\u001b\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u008e\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0013\u0010\u008d\u0001R2\u0010\u0095\u0001\u001a\u00020\u00022\u0007\u0010\u008f\u0001\u001a\u00020\u00028\u0000@@X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0096\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u008d\u0001R\u0019\u0010\u0097\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0082\u0001R\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00150\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0099\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0082\u0001¨\u0006\u009c\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/internal/s4;", "Landroid/view/inputmethod/InputConnection;", "Landroidx/compose/ui/text/input/y0;", "initState", "Landroidx/compose/foundation/text/input/internal/s3;", "eventCallback", "", "autoCorrect", "Landroidx/compose/foundation/text/s5;", "legacyTextFieldState", "Landroidx/compose/foundation/text/selection/s4;", "textFieldSelectionManager", "Landroidx/compose/ui/platform/l5;", "viewConfiguration", "<init>", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/input/internal/s3;ZLandroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/platform/l5;)V", "Lkotlin/Function0;", "", "block", "f", "(Lkotlin/jvm/functions/Function0;)Z", "Landroidx/compose/ui/text/input/j;", "editCommand", "c", "(Landroidx/compose/ui/text/input/j;)V", "d", "()Z", "e", "", "code", "o", "(I)V", "", "message", "m", "(Ljava/lang/String;)V", "state", "Landroidx/compose/foundation/text/input/internal/t3;", "inputMethodManager", "q", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/text/input/internal/t3;)V", "beginBatchEdit", "endBatchEdit", "closeConnection", "()V", "", "text", "newCursorPosition", "commitText", "(Ljava/lang/CharSequence;I)Z", "start", "end", "setComposingRegion", "(II)Z", "setComposingText", "beforeLength", "afterLength", "deleteSurroundingTextInCodePoints", "deleteSurroundingText", "setSelection", "finishComposingText", "Landroid/view/KeyEvent;", "event", "sendKeyEvent", "(Landroid/view/KeyEvent;)Z", "maxChars", "flags", "getTextBeforeCursor", "(II)Ljava/lang/CharSequence;", "getTextAfterCursor", "getSelectedText", "(I)Ljava/lang/CharSequence;", "cursorUpdateMode", "requestCursorUpdates", "(I)Z", "Landroid/view/inputmethod/ExtractedTextRequest;", "request", "Landroid/view/inputmethod/ExtractedText;", "getExtractedText", "(Landroid/view/inputmethod/ExtractedTextRequest;I)Landroid/view/inputmethod/ExtractedText;", "id", "performContextMenuAction", "editorAction", "performEditorAction", "Landroid/view/inputmethod/HandwritingGesture;", "gesture", "Ljava/util/concurrent/Executor;", "executor", "Ljava/util/function/IntConsumer;", "consumer", "performHandwritingGesture", "(Landroid/view/inputmethod/HandwritingGesture;Ljava/util/concurrent/Executor;Ljava/util/function/IntConsumer;)V", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "Landroid/os/CancellationSignal;", "cancellationSignal", "previewHandwritingGesture", "(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z", "Landroid/view/inputmethod/CompletionInfo;", "commitCompletion", "(Landroid/view/inputmethod/CompletionInfo;)Z", "Landroid/view/inputmethod/CorrectionInfo;", "correctionInfo", "commitCorrection", "(Landroid/view/inputmethod/CorrectionInfo;)Z", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "states", "clearMetaKeyStates", "enabled", "reportFullscreenMode", "(Z)Z", "reqModes", "getCursorCapsMode", "(I)I", "action", "Landroid/os/Bundle;", "data", "performPrivateCommand", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "Landroid/view/inputmethod/InputContentInfo;", "inputContentInfo", "opts", "commitContent", "(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z", "a", "Landroidx/compose/foundation/text/input/internal/s3;", "h", "()Landroidx/compose/foundation/text/input/internal/s3;", "b", "Z", "g", "Landroidx/compose/foundation/text/s5;", "i", "()Landroidx/compose/foundation/text/s5;", "Landroidx/compose/foundation/text/selection/s4;", "j", "()Landroidx/compose/foundation/text/selection/s4;", "Landroidx/compose/ui/platform/l5;", "l", "()Landroidx/compose/ui/platform/l5;", "I", "batchDepth", "value", "Landroidx/compose/ui/text/input/y0;", "k", "()Landroidx/compose/ui/text/input/y0;", "p", "(Landroidx/compose/ui/text/input/y0;)V", "textFieldValue", "currentExtractedTextRequestToken", "extractedTextMonitorMode", "", "Ljava/util/List;", "editCommands", "isActive", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRecordingInputConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordingInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/RecordingInputConnection\n*L\n1#1,625:1\n110#1,5:626\n110#1,5:631\n110#1,5:636\n110#1,5:641\n110#1,5:646\n110#1,5:651\n110#1,5:656\n110#1,5:661\n110#1,5:666\n110#1,5:671\n110#1,5:676\n110#1,5:681\n110#1,5:686\n110#1,5:691\n110#1,5:696\n110#1,5:701\n110#1,5:706\n*S KotlinDebug\n*F\n+ 1 RecordingInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/RecordingInputConnection\n*L\n169#1:626,5\n210#1:631,5\n217#1:636,5\n225#1:641,5\n233#1:646,5\n244#1:651,5\n252#1:656,5\n260#1:661,5\n268#1:666,5\n312#1:671,5\n396#1:676,5\n424#1:681,5\n489#1:686,5\n502#1:691,5\n518#1:696,5\n545#1:701,5\n556#1:706,5\n*E\n"})
public final class s4 implements InputConnection {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f14184l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final s3 f14185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f14186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.text.s5 f14187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final androidx.compose.foundation.text.selection.s4 f14188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.platform.l5 f14189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.input.y0 f14191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f14192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f14193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final List<androidx.compose.ui.text.input.j> f14194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14195k;

    public s4(@qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l s3 s3Var, boolean z10, @qd.m androidx.compose.foundation.text.s5 s5Var, @qd.m androidx.compose.foundation.text.selection.s4 s4Var, @qd.m androidx.compose.ui.platform.l5 l5Var) {
        this.f14185a = s3Var;
        this.f14186b = z10;
        this.f14187c = s5Var;
        this.f14188d = s4Var;
        this.f14189e = l5Var;
        this.f14191g = y0Var;
        this.f14194j = new ArrayList();
        this.f14195k = true;
    }

    public static Unit b(s4 s4Var, androidx.compose.ui.text.input.j jVar) {
        s4Var.c(jVar);
        return Unit.f107790a;
    }

    private final void c(androidx.compose.ui.text.input.j jVar) {
        d();
        try {
            this.f14194j.add(jVar);
        } finally {
            e();
        }
    }

    private final boolean d() {
        this.f14190f++;
        return true;
    }

    private final boolean e() {
        int i10 = this.f14190f - 1;
        this.f14190f = i10;
        if (i10 == 0 && !this.f14194j.isEmpty()) {
            this.f14185a.b(CollectionsKt.d6(this.f14194j));
            this.f14194j.clear();
        }
        return this.f14190f > 0;
    }

    private final boolean f(Function0<Unit> function0) {
        boolean z10 = this.f14195k;
        if (z10) {
            function0.invoke();
        }
        return z10;
    }

    private final void m(String str) {
    }

    private static final Unit n(s4 s4Var, androidx.compose.ui.text.input.j jVar) {
        s4Var.c(jVar);
        return Unit.f107790a;
    }

    private final void o(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        boolean z10 = this.f14195k;
        if (!z10) {
            return z10;
        }
        d();
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i10) {
        boolean z10 = this.f14195k;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.f14194j.clear();
        this.f14190f = 0;
        this.f14195k = false;
        this.f14185a.e(this);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(@qd.m CompletionInfo completionInfo) {
        boolean z10 = this.f14195k;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(@qd.l InputContentInfo inputContentInfo, int i10, @qd.m Bundle bundle) {
        boolean z10 = this.f14195k;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(@qd.m CorrectionInfo correctionInfo) {
        boolean z10 = this.f14195k;
        return z10 ? this.f14186b : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(@qd.m CharSequence charSequence, int i10) {
        boolean z10 = this.f14195k;
        if (z10) {
            c(new androidx.compose.ui.text.input.b(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        boolean z10 = this.f14195k;
        if (!z10) {
            return z10;
        }
        c(new androidx.compose.ui.text.input.h(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z10 = this.f14195k;
        if (!z10) {
            return z10;
        }
        c(new androidx.compose.ui.text.input.i(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return e();
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        boolean z10 = this.f14195k;
        if (!z10) {
            return z10;
        }
        c(new androidx.compose.ui.text.input.p());
        return true;
    }

    public final boolean g() {
        return this.f14186b;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i10) {
        return TextUtils.getCapsMode(this.f14191g.m(), androidx.compose.ui.text.t4.l(this.f14191g.l()), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.l
    public ExtractedText getExtractedText(@qd.m ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f14193i = z10;
        if (z10) {
            this.f14192h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return t4.b(this.f14191g);
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.m
    public Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.m
    public CharSequence getSelectedText(int i10) {
        if (androidx.compose.ui.text.t4.h(this.f14191g.l())) {
            return null;
        }
        return androidx.compose.ui.text.input.z0.a(this.f14191g).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.l
    public CharSequence getTextAfterCursor(int i10, int i11) {
        return androidx.compose.ui.text.input.z0.b(this.f14191g, i10).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.l
    public CharSequence getTextBeforeCursor(int i10, int i11) {
        return androidx.compose.ui.text.input.z0.c(this.f14191g, i10).toString();
    }

    @qd.l
    public final s3 h() {
        return this.f14185a;
    }

    @qd.m
    public final androidx.compose.foundation.text.s5 i() {
        return this.f14187c;
    }

    @qd.m
    public final androidx.compose.foundation.text.selection.s4 j() {
        return this.f14188d;
    }

    @qd.l
    public final androidx.compose.ui.text.input.y0 k() {
        return this.f14191g;
    }

    @qd.m
    public final androidx.compose.ui.platform.l5 l() {
        return this.f14189e;
    }

    public final void p(@qd.l androidx.compose.ui.text.input.y0 y0Var) {
        this.f14191g = y0Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i10) {
        boolean z10 = this.f14195k;
        if (z10) {
            z10 = false;
            switch (i10) {
                case R.id.selectAll:
                    c(new androidx.compose.ui.text.input.v0(0, this.f14191g.m().length()));
                    break;
                case R.id.cut:
                    o(277);
                    break;
                case R.id.copy:
                    o(278);
                    break;
                case R.id.paste:
                    o(279);
                    break;
            }
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i10) {
        int i11;
        boolean z10 = this.f14195k;
        if (!z10) {
            return z10;
        }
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
        this.f14185a.a(i11);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public void performHandwritingGesture(@qd.l HandwritingGesture handwritingGesture, @qd.m Executor executor, @qd.m IntConsumer intConsumer) {
        if (Build.VERSION.SDK_INT >= 34) {
            k.f14070a.b(this.f14187c, this.f14188d, handwritingGesture, this.f14189e, executor, intConsumer, new Function1() { // from class: androidx.compose.foundation.text.input.internal.r4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return s4.b(this.f14180a, (androidx.compose.ui.text.input.j) obj);
                }
            });
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(@qd.m String str, @qd.m Bundle bundle) {
        boolean z10 = this.f14195k;
        if (z10) {
            return true;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean previewHandwritingGesture(@qd.l PreviewableHandwritingGesture previewableHandwritingGesture, @qd.m CancellationSignal cancellationSignal) {
        if (Build.VERSION.SDK_INT >= 34) {
            return k.f14070a.d(this.f14187c, this.f14188d, previewableHandwritingGesture, cancellationSignal);
        }
        return false;
    }

    public final void q(@qd.l androidx.compose.ui.text.input.y0 y0Var, @qd.l t3 t3Var) {
        if (this.f14195k) {
            this.f14191g = y0Var;
            if (this.f14193i) {
                t3Var.e(this.f14192h, t4.b(y0Var));
            }
            androidx.compose.ui.text.t4 t4VarK = y0Var.k();
            int iL = t4VarK != null ? androidx.compose.ui.text.t4.l(t4VarK.r()) : -1;
            androidx.compose.ui.text.t4 t4VarK2 = y0Var.k();
            t3Var.a(androidx.compose.ui.text.t4.l(y0Var.l()), androidx.compose.ui.text.t4.k(y0Var.l()), iL, t4VarK2 != null ? androidx.compose.ui.text.t4.k(t4VarK2.r()) : -1);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean reportFullscreenMode(boolean z10) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14 = this.f14195k;
        if (!z14) {
            return z14;
        }
        boolean z15 = false;
        boolean z16 = (i10 & 1) != 0;
        boolean z17 = (i10 & 2) != 0;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            boolean z18 = (i10 & 16) != 0;
            boolean z19 = (i10 & 8) != 0;
            boolean z20 = (i10 & 4) != 0;
            if (i11 >= 34 && (i10 & 32) != 0) {
                z15 = true;
            }
            if (z18 || z19 || z20 || z15) {
                z11 = z15;
                z10 = z20;
                z13 = z19;
                z12 = z18;
            } else if (i11 >= 34) {
                z12 = true;
                z13 = true;
                z10 = true;
                z11 = true;
            } else {
                z11 = z15;
                z12 = true;
                z13 = true;
                z10 = true;
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
            z13 = true;
        }
        this.f14185a.d(z16, z17, z12, z13, z10, z11);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(@qd.l KeyEvent keyEvent) {
        boolean z10 = this.f14195k;
        if (!z10) {
            return z10;
        }
        this.f14185a.c(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i10, int i11) {
        boolean z10 = this.f14195k;
        if (z10) {
            c(new androidx.compose.ui.text.input.t0(i10, i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(@qd.m CharSequence charSequence, int i10) {
        boolean z10 = this.f14195k;
        if (z10) {
            c(new androidx.compose.ui.text.input.u0(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i10, int i11) {
        boolean z10 = this.f14195k;
        if (!z10) {
            return z10;
        }
        c(new androidx.compose.ui.text.input.v0(i10, i11));
        return true;
    }

    public /* synthetic */ s4(androidx.compose.ui.text.input.y0 y0Var, s3 s3Var, boolean z10, androidx.compose.foundation.text.s5 s5Var, androidx.compose.foundation.text.selection.s4 s4Var, androidx.compose.ui.platform.l5 l5Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(y0Var, s3Var, z10, (i10 & 8) != 0 ? null : s5Var, (i10 & 16) != 0 ? null : s4Var, (i10 & 32) != 0 ? null : l5Var);
    }
}