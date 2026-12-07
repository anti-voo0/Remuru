.class public final Landroidx/compose/foundation/text/input/internal/w4;
.super Ljava/lang/Object;
.source "StatelessInputConnection.android.kt"

# interfaces
.implements Landroid/view/inputmethod/InputConnection;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nStatelessInputConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatelessInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/StatelessInputConnection\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,661:1\n1107#2:662\n1085#2,2:663\n*S KotlinDebug\n*F\n+ 1 StatelessInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/StatelessInputConnection\n*L\n112#1:662\n112#1:663,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00bd\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\r\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001u\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u00082\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00082\u0006\u0010\u001e\u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008 \u0010!J!\u0010\"\u001a\u00020\u00082\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\"\u0010\u001dJ\u001f\u0010%\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\u000c2\u0006\u0010$\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008%\u0010!J\u001f\u0010&\u001a\u00020\u00082\u0006\u0010#\u001a\u00020\u000c2\u0006\u0010$\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008&\u0010!J\u001f\u0010\'\u001a\u00020\u00082\u0006\u0010\u001e\u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\'\u0010!J\u000f\u0010(\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008(\u0010\nJ\u0017\u0010+\u001a\u00020\u00082\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u001f\u0010/\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u000c2\u0006\u0010.\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008/\u00100J\u001f\u00101\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u000c2\u0006\u0010.\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u00081\u00100J\u0019\u00102\u001a\u0004\u0018\u00010\u00192\u0006\u0010.\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u00082\u00103J\u0017\u00105\u001a\u00020\u00082\u0006\u00104\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u00085\u00106J+\u0010=\u001a\u00020\u000e2\u0006\u00108\u001a\u0002072\u0008\u0010:\u001a\u0004\u0018\u0001092\u0008\u0010<\u001a\u0004\u0018\u00010;H\u0016\u00a2\u0006\u0004\u0008=\u0010>J!\u0010B\u001a\u00020\u00082\u0006\u00108\u001a\u00020?2\u0008\u0010A\u001a\u0004\u0018\u00010@H\u0016\u00a2\u0006\u0004\u0008B\u0010CJ!\u0010G\u001a\u00020F2\u0008\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010.\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008G\u0010HJ\u0017\u0010J\u001a\u00020\u000c2\u0006\u0010I\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008J\u0010KJ\u0017\u0010M\u001a\u00020\u00082\u0006\u0010L\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008M\u00106J\u0017\u0010O\u001a\u00020\u00082\u0006\u0010N\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008O\u00106J\u0019\u0010Q\u001a\u00020\u00082\u0008\u0010\u001a\u001a\u0004\u0018\u00010PH\u0016\u00a2\u0006\u0004\u0008Q\u0010RJ\u0019\u0010U\u001a\u00020\u00082\u0008\u0010T\u001a\u0004\u0018\u00010SH\u0016\u00a2\u0006\u0004\u0008U\u0010VJ\u0011\u0010X\u001a\u0004\u0018\u00010WH\u0016\u00a2\u0006\u0004\u0008X\u0010YJ\u0017\u0010[\u001a\u00020\u00082\u0006\u0010Z\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008[\u00106J\u0017\u0010]\u001a\u00020\u00082\u0006\u0010\\\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008]\u0010^J#\u0010b\u001a\u00020\u00082\u0008\u0010_\u001a\u0004\u0018\u00010\u00112\u0008\u0010a\u001a\u0004\u0018\u00010`H\u0016\u00a2\u0006\u0004\u0008b\u0010cJ)\u0010g\u001a\u00020\u00082\u0006\u0010e\u001a\u00020d2\u0006\u0010.\u001a\u00020\u000c2\u0008\u0010f\u001a\u0004\u0018\u00010`H\u0016\u00a2\u0006\u0004\u0008g\u0010hR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008i\u0010jR\u0016\u0010m\u001a\u00020\u000c8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008k\u0010lR+\u0010t\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u00020\u000e0o\u00a2\u0006\u0002\u0008q0n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008r\u0010sR\u0014\u0010w\u001a\u00020u8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010vR\u001a\u0010z\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010x\u0012\u0004\u0008y\u0010\u0018R\u0014\u0010\u001a\u001a\u00020{8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008|\u0010}\u00a8\u0006~"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/w4;",
        "Landroid/view/inputmethod/InputConnection;",
        "Landroidx/compose/foundation/text/input/internal/b7;",
        "session",
        "Landroid/view/inputmethod/EditorInfo;",
        "editorInfo",
        "<init>",
        "(Landroidx/compose/foundation/text/input/internal/b7;Landroid/view/inputmethod/EditorInfo;)V",
        "",
        "d",
        "()Z",
        "e",
        "",
        "code",
        "",
        "i",
        "(I)V",
        "",
        "message",
        "h",
        "(Ljava/lang/String;)V",
        "beginBatchEdit",
        "endBatchEdit",
        "closeConnection",
        "()V",
        "",
        "text",
        "newCursorPosition",
        "commitText",
        "(Ljava/lang/CharSequence;I)Z",
        "start",
        "end",
        "setComposingRegion",
        "(II)Z",
        "setComposingText",
        "beforeLength",
        "afterLength",
        "deleteSurroundingTextInCodePoints",
        "deleteSurroundingText",
        "setSelection",
        "finishComposingText",
        "Landroid/view/KeyEvent;",
        "event",
        "sendKeyEvent",
        "(Landroid/view/KeyEvent;)Z",
        "maxChars",
        "flags",
        "getTextBeforeCursor",
        "(II)Ljava/lang/CharSequence;",
        "getTextAfterCursor",
        "getSelectedText",
        "(I)Ljava/lang/CharSequence;",
        "cursorUpdateMode",
        "requestCursorUpdates",
        "(I)Z",
        "Landroid/view/inputmethod/HandwritingGesture;",
        "gesture",
        "Ljava/util/concurrent/Executor;",
        "executor",
        "Ljava/util/function/IntConsumer;",
        "consumer",
        "performHandwritingGesture",
        "(Landroid/view/inputmethod/HandwritingGesture;Ljava/util/concurrent/Executor;Ljava/util/function/IntConsumer;)V",
        "Landroid/view/inputmethod/PreviewableHandwritingGesture;",
        "Landroid/os/CancellationSignal;",
        "cancellationSignal",
        "previewHandwritingGesture",
        "(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z",
        "Landroid/view/inputmethod/ExtractedTextRequest;",
        "request",
        "Landroid/view/inputmethod/ExtractedText;",
        "getExtractedText",
        "(Landroid/view/inputmethod/ExtractedTextRequest;I)Landroid/view/inputmethod/ExtractedText;",
        "reqModes",
        "getCursorCapsMode",
        "(I)I",
        "id",
        "performContextMenuAction",
        "editorAction",
        "performEditorAction",
        "Landroid/view/inputmethod/CompletionInfo;",
        "commitCompletion",
        "(Landroid/view/inputmethod/CompletionInfo;)Z",
        "Landroid/view/inputmethod/CorrectionInfo;",
        "correctionInfo",
        "commitCorrection",
        "(Landroid/view/inputmethod/CorrectionInfo;)Z",
        "Landroid/os/Handler;",
        "getHandler",
        "()Landroid/os/Handler;",
        "states",
        "clearMetaKeyStates",
        "enabled",
        "reportFullscreenMode",
        "(Z)Z",
        "action",
        "Landroid/os/Bundle;",
        "data",
        "performPrivateCommand",
        "(Ljava/lang/String;Landroid/os/Bundle;)Z",
        "Landroid/view/inputmethod/InputContentInfo;",
        "inputContentInfo",
        "opts",
        "commitContent",
        "(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z",
        "a",
        "Landroidx/compose/foundation/text/input/internal/b7;",
        "b",
        "I",
        "batchDepth",
        "Landroidx/compose/runtime/collection/d;",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/text/input/internal/i3;",
        "Lkotlin/ExtensionFunctionType;",
        "c",
        "Landroidx/compose/runtime/collection/d;",
        "editCommands",
        "androidx/compose/foundation/text/input/internal/w4$b",
        "Landroidx/compose/foundation/text/input/internal/w4$b;",
        "terminalInputConnection",
        "Landroid/view/inputmethod/InputConnection;",
        "f",
        "commitContentDelegateInputConnection",
        "Landroidx/compose/foundation/text/input/m;",
        "g",
        "()Landroidx/compose/foundation/text/input/m;",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nStatelessInputConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatelessInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/StatelessInputConnection\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,661:1\n1107#2:662\n1085#2,2:663\n*S KotlinDebug\n*F\n+ 1 StatelessInputConnection.android.kt\nandroidx/compose/foundation/text/input/internal/StatelessInputConnection\n*L\n112#1:662\n112#1:663,2\n*E\n"
    }
.end annotation


# static fields
.field public static final f:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/text/input/internal/b7;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:I

.field private final c:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/foundation/text/input/internal/i3;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/foundation/text/input/internal/w4$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroid/view/inputmethod/InputConnection;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/text/input/internal/b7;Landroid/view/inputmethod/EditorInfo;)V
    .locals 2
    .param p1    # Landroidx/compose/foundation/text/input/internal/b7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/inputmethod/EditorInfo;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 6
    new-instance p1, Landroidx/compose/runtime/collection/d;

    .line 8
    const/16 v0, 0x10

    .line 10
    new-array v0, v0, [Lkotlin/jvm/functions/Function1;

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {p1, v0, v1}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 16
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/w4;->c:Landroidx/compose/runtime/collection/d;

    .line 18
    new-instance p1, Landroidx/compose/foundation/text/input/internal/w4$b;

    .line 20
    invoke-direct {p1, p0, v1}, Landroid/view/inputmethod/InputConnectionWrapper;-><init>(Landroid/view/inputmethod/InputConnection;Z)V

    .line 23
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/w4;->d:Landroidx/compose/foundation/text/input/internal/w4$b;

    .line 25
    new-instance v0, Landroidx/compose/foundation/text/input/internal/w4$a;

    .line 27
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/w4$a;-><init>(Landroidx/compose/foundation/text/input/internal/w4;)V

    .line 30
    invoke-static {p1, p2, v0}, Landroidx/core/view/inputmethod/c;->e(Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;Landroidx/core/view/inputmethod/c$d;)Landroid/view/inputmethod/InputConnection;

    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/w4;->e:Landroid/view/inputmethod/InputConnection;

    .line 36
    return-void
.end method

.method public static final synthetic b(Landroidx/compose/foundation/text/input/internal/w4;)Landroidx/compose/foundation/text/input/internal/b7;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/foundation/text/input/internal/w4;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    return-void
.end method

.method private final d()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/text/input/internal/i3;->beginBatchEdit()Z

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0
.end method

.method private final e()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/text/input/internal/i3;->endBatchEdit()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private static synthetic f()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final g()Landroidx/compose/foundation/text/input/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/text/input/internal/b7;->b()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final h(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private final i(I)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroid/view/KeyEvent;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p1}, Landroid/view/KeyEvent;-><init>(II)V

    .line 7
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w4;->sendKeyEvent(Landroid/view/KeyEvent;)Z

    .line 10
    new-instance v0, Landroid/view/KeyEvent;

    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, v1, p1}, Landroid/view/KeyEvent;-><init>(II)V

    .line 16
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/input/internal/w4;->sendKeyEvent(Landroid/view/KeyEvent;)Z

    .line 19
    return-void
.end method


# virtual methods
.method public beginBatchEdit()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/text/input/internal/i3;->beginBatchEdit()Z

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0
.end method

.method public clearMetaKeyStates(I)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public closeConnection()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->c:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->b:I

    .line 9
    return-void
.end method

.method public commitCompletion(Landroid/view/inputmethod/CompletionInfo;)Z
    .locals 0
    .param p1    # Landroid/view/inputmethod/CompletionInfo;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Landroid/view/inputmethod/CompletionInfo;->getText()Ljava/lang/CharSequence;

    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method public commitContent(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z
    .locals 2
    .param p1    # Landroid/view/inputmethod/InputContentInfo;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    sget-object v0, Landroidx/compose/foundation/text/input/internal/i;->a:Landroidx/compose/foundation/text/input/internal/i;

    .line 9
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/w4;->e:Landroid/view/inputmethod/InputConnection;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-interface {v1, p1, p2, p3}, Landroid/view/inputmethod/InputConnection;->commitContent(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z

    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public commitCorrection(Landroid/view/inputmethod/CorrectionInfo;)Z
    .locals 0
    .param p1    # Landroid/view/inputmethod/CorrectionInfo;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public commitText(Ljava/lang/CharSequence;I)Z
    .locals 2
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    const/4 v0, 0x1

    .line 5
    if-nez p1, :cond_0

    .line 7
    return v0

    .line 8
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    invoke-static {v1, p1, p2}, Landroidx/compose/foundation/text/input/internal/q3;->h(Landroidx/compose/foundation/text/input/internal/i3;Ljava/lang/String;I)V

    .line 17
    return v0
.end method

.method public deleteSurroundingText(II)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/input/internal/q3;->j(Landroidx/compose/foundation/text/input/internal/i3;II)V

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public deleteSurroundingTextInCodePoints(II)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/input/internal/q3;->l(Landroidx/compose/foundation/text/input/internal/i3;II)V

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public endBatchEdit()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/text/input/internal/i3;->endBatchEdit()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public finishComposingText()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/text/input/internal/q3;->n(Landroidx/compose/foundation/text/input/internal/i3;)V

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0
.end method

.method public getCursorCapsMode(I)I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/text/input/internal/b7;->b()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 9
    invoke-interface {v1}, Landroidx/compose/foundation/text/input/internal/b7;->b()Landroidx/compose/foundation/text/input/m;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 16
    move-result-wide v1

    .line 17
    invoke-static {v1, v2}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 20
    move-result v1

    .line 21
    invoke-static {v0, v1, p1}, Landroid/text/TextUtils;->getCapsMode(Ljava/lang/CharSequence;II)I

    .line 24
    move-result p1

    .line 25
    return p1
.end method

.method public getExtractedText(Landroid/view/inputmethod/ExtractedTextRequest;I)Landroid/view/inputmethod/ExtractedText;
    .locals 0
    .param p1    # Landroid/view/inputmethod/ExtractedTextRequest;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 6
    invoke-interface {p1}, Landroidx/compose/foundation/text/input/internal/b7;->b()Landroidx/compose/foundation/text/input/m;

    .line 9
    move-result-object p1

    .line 10
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/x4;->a(Landroidx/compose/foundation/text/input/m;)Landroid/view/inputmethod/ExtractedText;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public getHandler()Landroid/os/Handler;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public getSelectedText(I)Ljava/lang/CharSequence;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-interface {p1}, Landroidx/compose/foundation/text/input/internal/b7;->b()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/text/input/m;->h()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->h(J)Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    const/4 p1, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 21
    invoke-interface {p1}, Landroidx/compose/foundation/text/input/internal/b7;->b()Landroidx/compose/foundation/text/input/m;

    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1}, Landroidx/compose/foundation/text/input/n;->a(Landroidx/compose/foundation/text/input/m;)Ljava/lang/CharSequence;

    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 32
    move-result-object p1

    .line 33
    :goto_0
    return-object p1
.end method

.method public getTextAfterCursor(II)Ljava/lang/CharSequence;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-interface {p2}, Landroidx/compose/foundation/text/input/internal/b7;->b()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object p2

    .line 7
    invoke-static {p2, p1}, Landroidx/compose/foundation/text/input/n;->b(Landroidx/compose/foundation/text/input/m;I)Ljava/lang/CharSequence;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public getTextBeforeCursor(II)Ljava/lang/CharSequence;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-interface {p2}, Landroidx/compose/foundation/text/input/internal/b7;->b()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object p2

    .line 7
    invoke-static {p2, p1}, Landroidx/compose/foundation/text/input/n;->c(Landroidx/compose/foundation/text/input/m;I)Ljava/lang/CharSequence;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public performContextMenuAction(I)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    packed-switch p1, :pswitch_data_0

    .line 5
    goto :goto_0

    .line 6
    :pswitch_0
    const/16 p1, 0x117

    .line 8
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/w4;->i(I)V

    .line 11
    goto :goto_0

    .line 12
    :pswitch_1
    const/16 p1, 0x116

    .line 14
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/w4;->i(I)V

    .line 17
    goto :goto_0

    .line 18
    :pswitch_2
    const/16 p1, 0x115

    .line 20
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/input/internal/w4;->i(I)V

    .line 23
    goto :goto_0

    .line 24
    :pswitch_3
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 26
    invoke-interface {p1}, Landroidx/compose/foundation/text/input/internal/b7;->b()Landroidx/compose/foundation/text/input/m;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1}, Landroidx/compose/foundation/text/input/m;->length()I

    .line 33
    move-result v1

    .line 34
    invoke-static {p1, v0, v1}, Landroidx/compose/foundation/text/input/internal/q3;->x(Landroidx/compose/foundation/text/input/internal/i3;II)V

    .line 37
    :goto_0
    return v0

    .line 2
    nop

    :pswitch_data_0
    .packed-switch 0x102001f
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public performEditorAction(I)Z
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    packed-switch p1, :pswitch_data_0

    .line 6
    sget-object p1, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    .line 14
    move-result p1

    .line 15
    goto :goto_0

    .line 16
    :pswitch_0
    sget-object p1, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/text/input/t;->f()I

    .line 24
    move-result p1

    .line 25
    goto :goto_0

    .line 26
    :pswitch_1
    sget-object p1, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {}, Landroidx/compose/ui/text/input/t;->b()I

    .line 34
    move-result p1

    .line 35
    goto :goto_0

    .line 36
    :pswitch_2
    sget-object p1, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 38
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-static {}, Landroidx/compose/ui/text/input/t;->d()I

    .line 44
    move-result p1

    .line 45
    goto :goto_0

    .line 46
    :pswitch_3
    sget-object p1, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 48
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    invoke-static {}, Landroidx/compose/ui/text/input/t;->h()I

    .line 54
    move-result p1

    .line 55
    goto :goto_0

    .line 56
    :pswitch_4
    sget-object p1, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 58
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 61
    invoke-static {}, Landroidx/compose/ui/text/input/t;->g()I

    .line 64
    move-result p1

    .line 65
    goto :goto_0

    .line 66
    :pswitch_5
    sget-object p1, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 68
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    invoke-static {}, Landroidx/compose/ui/text/input/t;->c()I

    .line 74
    move-result p1

    .line 75
    goto :goto_0

    .line 76
    :cond_0
    sget-object p1, Landroidx/compose/ui/text/input/t;->b:Landroidx/compose/ui/text/input/t$a;

    .line 78
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 81
    invoke-static {}, Landroidx/compose/ui/text/input/t;->a()I

    .line 84
    move-result p1

    .line 85
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 87
    invoke-interface {v0, p1}, Landroidx/compose/foundation/text/input/internal/b7;->a(I)V

    .line 90
    const/4 p1, 0x1

    .line 91
    return p1

    .line 3
    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public performHandwritingGesture(Landroid/view/inputmethod/HandwritingGesture;Ljava/util/concurrent/Executor;Ljava/util/function/IntConsumer;)V
    .locals 2
    .param p1    # Landroid/view/inputmethod/HandwritingGesture;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Ljava/util/function/IntConsumer;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    const/16 v1, 0x22

    .line 14
    if-ge v0, v1, :cond_0

    .line 16
    return-void

    .line 17
    :cond_0
    sget-object v0, Landroidx/compose/foundation/text/input/internal/m;->a:Landroidx/compose/foundation/text/input/internal/m;

    .line 19
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 21
    invoke-virtual {v0, v1, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/m;->b(Landroidx/compose/foundation/text/input/internal/b7;Landroid/view/inputmethod/HandwritingGesture;Ljava/util/concurrent/Executor;Ljava/util/function/IntConsumer;)V

    .line 24
    return-void
.end method

.method public performPrivateCommand(Ljava/lang/String;Landroid/os/Bundle;)Z
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->e:Landroid/view/inputmethod/InputConnection;

    .line 6
    invoke-interface {v0, p1, p2}, Landroid/view/inputmethod/InputConnection;->performPrivateCommand(Ljava/lang/String;Landroid/os/Bundle;)Z

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public previewHandwritingGesture(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z
    .locals 2
    .param p1    # Landroid/view/inputmethod/PreviewableHandwritingGesture;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/os/CancellationSignal;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    const/16 v1, 0x22

    .line 11
    if-ge v0, v1, :cond_0

    .line 13
    const/4 p1, 0x0

    .line 14
    return p1

    .line 15
    :cond_0
    sget-object v0, Landroidx/compose/foundation/text/input/internal/m;->a:Landroidx/compose/foundation/text/input/internal/m;

    .line 17
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-interface {v1, p1, p2}, Landroidx/compose/foundation/text/input/internal/b7;->previewHandwritingGesture(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z

    .line 25
    move-result p1

    .line 26
    return p1
.end method

.method public reportFullscreenMode(Z)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public requestCursorUpdates(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/foundation/text/input/internal/b7;->requestCursorUpdates(I)V

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public sendKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 6
    invoke-interface {v0, p1}, Landroidx/compose/foundation/text/input/internal/b7;->sendKeyEvent(Landroid/view/KeyEvent;)V

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1
.end method

.method public setComposingRegion(II)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/input/internal/q3;->s(Landroidx/compose/foundation/text/input/internal/i3;II)V

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public setComposingText(Ljava/lang/CharSequence;I)Z
    .locals 5
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    const/4 v0, 0x1

    .line 5
    if-nez p1, :cond_0

    .line 7
    return v0

    .line 8
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 13
    move-result-object v2

    .line 14
    instance-of v3, p1, Landroid/text/Spanned;

    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz v3, :cond_1

    .line 19
    check-cast p1, Landroid/text/Spanned;

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move-object p1, v4

    .line 23
    :goto_0
    if-eqz p1, :cond_2

    .line 25
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/x4;->e(Landroid/text/Spanned;)Ljava/util/List;

    .line 28
    move-result-object v4

    .line 29
    :cond_2
    invoke-static {v1, v2, p2, v4}, Landroidx/compose/foundation/text/input/internal/q3;->u(Landroidx/compose/foundation/text/input/internal/i3;Ljava/lang/String;ILjava/util/List;)V

    .line 32
    return v0
.end method

.method public setSelection(II)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 3
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/input/internal/q3;->x(Landroidx/compose/foundation/text/input/internal/i3;II)V

    .line 6
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/w4;->a:Landroidx/compose/foundation/text/input/internal/b7;

    .line 8
    const/4 p2, 0x0

    .line 9
    invoke-interface {p1, p2}, Landroidx/compose/foundation/text/input/internal/b7;->d(Z)V

    .line 12
    const/4 p1, 0x1

    .line 13
    return p1
.end method
