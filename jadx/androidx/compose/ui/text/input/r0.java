package androidx.compose.ui.text.input;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import androidx.compose.ui.text.t4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RecordingInputConnection.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\r\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u0014J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u0014J\u000f\u0010%\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010&J!\u0010*\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\u0016H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0016H\u0016¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\u0016H\u0016¢\u0006\u0004\b0\u0010+J\u001f\u00103\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0016H\u0016¢\u0006\u0004\b3\u0010/J\u001f\u00104\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0016H\u0016¢\u0006\u0004\b4\u0010/J\u001f\u00105\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0016H\u0016¢\u0006\u0004\b5\u0010/J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0014J\u0017\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020'2\u0006\u0010;\u001a\u00020\u00162\u0006\u0010<\u001a\u00020\u0016H\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020'2\u0006\u0010;\u001a\u00020\u00162\u0006\u0010<\u001a\u00020\u0016H\u0016¢\u0006\u0004\b?\u0010>J\u0019\u0010@\u001a\u0004\u0018\u00010'2\u0006\u0010<\u001a\u00020\u0016H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u0016H\u0016¢\u0006\u0004\bC\u0010DJ!\u0010H\u001a\u00020G2\b\u0010F\u001a\u0004\u0018\u00010E2\u0006\u0010<\u001a\u00020\u0016H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0016H\u0016¢\u0006\u0004\bK\u0010DJ\u0017\u0010M\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\u0016H\u0016¢\u0006\u0004\bM\u0010DJ\u0019\u0010O\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bO\u0010PJ\u0019\u0010S\u001a\u00020\u00062\b\u0010R\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bS\u0010TJ\u0011\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\u0016H\u0016¢\u0006\u0004\bY\u0010DJ\u0017\u0010[\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020\u0006H\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u00162\u0006\u0010]\u001a\u00020\u0016H\u0016¢\u0006\u0004\b^\u0010_J#\u0010c\u001a\u00020\u00062\b\u0010`\u001a\u0004\u0018\u00010\u001a2\b\u0010b\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bc\u0010dJ)\u0010h\u001a\u00020\u00062\u0006\u0010f\u001a\u00020e2\u0006\u0010<\u001a\u00020\u00162\b\u0010g\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bh\u0010iR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010n\u001a\u0004\bo\u0010\u0014R\u0016\u0010q\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010pR*\u0010x\u001a\u00020\u00022\u0006\u0010r\u001a\u00020\u00028\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\u0016\u0010y\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010pR\u0016\u0010z\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010nR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\u000f0{8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010|R\u0016\u0010~\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010n¨\u0006\u007f"}, d2 = {"Landroidx/compose/ui/text/input/r0;", "Landroid/view/inputmethod/InputConnection;", "Landroidx/compose/ui/text/input/y0;", "initState", "Landroidx/compose/ui/text/input/v;", "eventCallback", "", "autoCorrect", "<init>", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/v;Z)V", "Lkotlin/Function0;", "", "block", "e", "(Lkotlin/jvm/functions/Function0;)Z", "Landroidx/compose/ui/text/input/j;", "editCommand", "b", "(Landroidx/compose/ui/text/input/j;)V", "c", "()Z", "d", "", "code", "j", "(I)V", "", "message", "i", "(Ljava/lang/String;)V", "state", "Landroidx/compose/ui/text/input/x;", "inputMethodManager", "l", "(Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/x;)V", "beginBatchEdit", "endBatchEdit", "closeConnection", "()V", "", "text", "newCursorPosition", "commitText", "(Ljava/lang/CharSequence;I)Z", "start", "end", "setComposingRegion", "(II)Z", "setComposingText", "beforeLength", "afterLength", "deleteSurroundingTextInCodePoints", "deleteSurroundingText", "setSelection", "finishComposingText", "Landroid/view/KeyEvent;", "event", "sendKeyEvent", "(Landroid/view/KeyEvent;)Z", "maxChars", "flags", "getTextBeforeCursor", "(II)Ljava/lang/CharSequence;", "getTextAfterCursor", "getSelectedText", "(I)Ljava/lang/CharSequence;", "cursorUpdateMode", "requestCursorUpdates", "(I)Z", "Landroid/view/inputmethod/ExtractedTextRequest;", "request", "Landroid/view/inputmethod/ExtractedText;", "getExtractedText", "(Landroid/view/inputmethod/ExtractedTextRequest;I)Landroid/view/inputmethod/ExtractedText;", "id", "performContextMenuAction", "editorAction", "performEditorAction", "Landroid/view/inputmethod/CompletionInfo;", "commitCompletion", "(Landroid/view/inputmethod/CompletionInfo;)Z", "Landroid/view/inputmethod/CorrectionInfo;", "correctionInfo", "commitCorrection", "(Landroid/view/inputmethod/CorrectionInfo;)Z", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "states", "clearMetaKeyStates", "enabled", "reportFullscreenMode", "(Z)Z", "reqModes", "getCursorCapsMode", "(I)I", "action", "Landroid/os/Bundle;", "data", "performPrivateCommand", "(Ljava/lang/String;Landroid/os/Bundle;)Z", "Landroid/view/inputmethod/InputContentInfo;", "inputContentInfo", "opts", "commitContent", "(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z", "a", "Landroidx/compose/ui/text/input/v;", "g", "()Landroidx/compose/ui/text/input/v;", "Z", "f", "I", "batchDepth", "value", "Landroidx/compose/ui/text/input/y0;", "h", "()Landroidx/compose/ui/text/input/y0;", "k", "(Landroidx/compose/ui/text/input/y0;)V", "mTextFieldValue", "currentExtractedTextRequestToken", "extractedTextMonitorMode", "", "Ljava/util/List;", "editCommands", "isActive", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@Deprecated(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this class in foundation is used by the legacy BasicTextField.")
@SourceDebugExtension({"SMAP\nRecordingInputConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecordingInputConnection.android.kt\nandroidx/compose/ui/text/input/RecordingInputConnection\n*L\n1#1,515:1\n87#1,5:516\n87#1,5:521\n87#1,5:526\n87#1,5:531\n87#1,5:536\n87#1,5:541\n87#1,5:546\n87#1,5:551\n87#1,5:556\n87#1,5:561\n87#1,5:566\n87#1,5:571\n87#1,5:576\n87#1,5:581\n87#1,5:586\n87#1,5:591\n87#1,5:596\n*S KotlinDebug\n*F\n+ 1 RecordingInputConnection.android.kt\nandroidx/compose/ui/text/input/RecordingInputConnection\n*L\n151#1:516,5\n193#1:521,5\n200#1:526,5\n208#1:531,5\n216#1:536,5\n227#1:541,5\n235#1:546,5\n243#1:551,5\n251#1:556,5\n296#1:561,5\n381#1:566,5\n409#1:571,5\n435#1:576,5\n448#1:581,5\n464#1:586,5\n491#1:591,5\n502#1:596,5\n*E\n"})
public final class r0 implements InputConnection {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f36746i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final v f36747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f36748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f36749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private y0 f36750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f36751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f36752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final List<j> f36753g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f36754h = true;

    public r0(@qd.l y0 y0Var, @qd.l v vVar, boolean z10) {
        this.f36747a = vVar;
        this.f36748b = z10;
        this.f36750d = y0Var;
    }

    private final void b(j jVar) {
        c();
        try {
            this.f36753g.add(jVar);
        } finally {
            d();
        }
    }

    private final boolean c() {
        this.f36749c++;
        return true;
    }

    private final boolean d() {
        int i10 = this.f36749c - 1;
        this.f36749c = i10;
        if (i10 == 0 && !this.f36753g.isEmpty()) {
            this.f36747a.b(CollectionsKt.d6(this.f36753g));
            this.f36753g.clear();
        }
        return this.f36749c > 0;
    }

    private final boolean e(Function0<Unit> function0) {
        boolean z10 = this.f36754h;
        if (z10) {
            function0.invoke();
        }
        return z10;
    }

    private final void i(String str) {
    }

    private final void j(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean beginBatchEdit() {
        boolean z10 = this.f36754h;
        if (!z10) {
            return z10;
        }
        c();
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean clearMetaKeyStates(int i10) {
        boolean z10 = this.f36754h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public void closeConnection() {
        this.f36753g.clear();
        this.f36749c = 0;
        this.f36754h = false;
        this.f36747a.e(this);
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCompletion(@qd.m CompletionInfo completionInfo) {
        boolean z10 = this.f36754h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitContent(@qd.l InputContentInfo inputContentInfo, int i10, @qd.m Bundle bundle) {
        boolean z10 = this.f36754h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitCorrection(@qd.m CorrectionInfo correctionInfo) {
        boolean z10 = this.f36754h;
        return z10 ? this.f36748b : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean commitText(@qd.m CharSequence charSequence, int i10) {
        boolean z10 = this.f36754h;
        if (z10) {
            b(new b(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingText(int i10, int i11) {
        boolean z10 = this.f36754h;
        if (!z10) {
            return z10;
        }
        b(new h(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z10 = this.f36754h;
        if (!z10) {
            return z10;
        }
        b(new i(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean endBatchEdit() {
        return d();
    }

    public final boolean f() {
        return this.f36748b;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean finishComposingText() {
        boolean z10 = this.f36754h;
        if (!z10) {
            return z10;
        }
        b(new p());
        return true;
    }

    @qd.l
    public final v g() {
        return this.f36747a;
    }

    @Override // android.view.inputmethod.InputConnection
    public int getCursorCapsMode(int i10) {
        return TextUtils.getCapsMode(this.f36750d.m(), t4.l(this.f36750d.l()), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.l
    public ExtractedText getExtractedText(@qd.m ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f36752f = z10;
        if (z10) {
            this.f36751e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return z.a(this.f36750d);
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.m
    public Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.m
    public CharSequence getSelectedText(int i10) {
        if (t4.h(this.f36750d.l())) {
            return null;
        }
        return z0.a(this.f36750d).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.l
    public CharSequence getTextAfterCursor(int i10, int i11) {
        return z0.b(this.f36750d, i10).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    @qd.l
    public CharSequence getTextBeforeCursor(int i10, int i11) {
        return z0.c(this.f36750d, i10).toString();
    }

    @qd.l
    public final y0 h() {
        return this.f36750d;
    }

    public final void k(@qd.l y0 y0Var) {
        this.f36750d = y0Var;
    }

    public final void l(@qd.l y0 y0Var, @qd.l x xVar) {
        if (this.f36754h) {
            this.f36750d = y0Var;
            if (this.f36752f) {
                xVar.e(this.f36751e, z.a(y0Var));
            }
            t4 t4VarK = y0Var.k();
            int iL = t4VarK != null ? t4.l(t4VarK.r()) : -1;
            t4 t4VarK2 = y0Var.k();
            xVar.a(t4.l(y0Var.l()), t4.k(y0Var.l()), iL, t4VarK2 != null ? t4.k(t4VarK2.r()) : -1);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i10) {
        boolean z10 = this.f36754h;
        if (z10) {
            z10 = false;
            switch (i10) {
                case R.id.selectAll:
                    b(new v0(0, this.f36750d.m().length()));
                    break;
                case R.id.cut:
                    j(277);
                    break;
                case R.id.copy:
                    j(278);
                    break;
                case R.id.paste:
                    j(279);
                    break;
            }
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i10) {
        int i11;
        boolean z10 = this.f36754h;
        if (!z10) {
            return z10;
        }
        if (i10 != 0) {
            switch (i10) {
                case 2:
                    t.f36758b.getClass();
                    i11 = t.f36762f;
                    break;
                case 3:
                    t.f36758b.getClass();
                    i11 = t.f36763g;
                    break;
                case 4:
                    t.f36758b.getClass();
                    i11 = t.f36764h;
                    break;
                case 5:
                    t.f36758b.getClass();
                    i11 = t.f36766j;
                    break;
                case 6:
                    t.f36758b.getClass();
                    i11 = t.f36767k;
                    break;
                case 7:
                    t.f36758b.getClass();
                    i11 = t.f36765i;
                    break;
                default:
                    t.f36758b.getClass();
                    i11 = t.f36760d;
                    break;
            }
        } else {
            t.f36758b.getClass();
            i11 = t.f36760d;
        }
        this.f36747a.a(i11);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean performPrivateCommand(@qd.m String str, @qd.m Bundle bundle) {
        boolean z10 = this.f36754h;
        if (z10) {
            return true;
        }
        return z10;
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
        boolean z14 = this.f36754h;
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
        this.f36747a.d(z16, z17, z12, z13, z10, z11);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(@qd.l KeyEvent keyEvent) {
        boolean z10 = this.f36754h;
        if (!z10) {
            return z10;
        }
        this.f36747a.c(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingRegion(int i10, int i11) {
        boolean z10 = this.f36754h;
        if (z10) {
            b(new t0(i10, i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setComposingText(@qd.m CharSequence charSequence, int i10) {
        boolean z10 = this.f36754h;
        if (z10) {
            b(new u0(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public boolean setSelection(int i10, int i11) {
        boolean z10 = this.f36754h;
        if (!z10) {
            return z10;
        }
        b(new v0(i10, i11));
        return true;
    }
}