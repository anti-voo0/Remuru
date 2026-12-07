.class public final Landroidx/compose/foundation/text/input/internal/e$c$c;
.super Ljava/lang/Object;
.source "AndroidTextInputSession.android.kt"

# interfaces
.implements Landroidx/compose/foundation/text/input/internal/b7;
.implements Landroidx/compose/foundation/text/input/internal/i3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/e$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000m\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007*\u0001\u0000\u0008\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u000bJ\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00182\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0096\u0001\u00a2\u0006\u0004\u0008\"\u0010#J\u0018\u0010$\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0096\u0001\u00a2\u0006\u0004\u0008$\u0010#J\u0010\u0010%\u001a\u00020\u000eH\u0096\u0001\u00a2\u0006\u0004\u0008%\u0010&J)\u0010+\u001a\u00020\u00052\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00050\'\u00a2\u0006\u0002\u0008)H\u0096\u0001\u00a2\u0006\u0004\u0008+\u0010,J\u0010\u0010-\u001a\u00020\u000eH\u0096\u0001\u00a2\u0006\u0004\u0008-\u0010&R\u0014\u00101\u001a\u00020.8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008/\u00100R\u0014\u00104\u001a\u00020\u00118VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00082\u00103\u00a8\u00065"
    }
    d2 = {
        "androidx/compose/foundation/text/input/internal/e$c$c",
        "Landroidx/compose/foundation/text/input/internal/b7;",
        "Landroidx/compose/foundation/text/input/internal/i3;",
        "Landroid/view/KeyEvent;",
        "keyEvent",
        "",
        "sendKeyEvent",
        "(Landroid/view/KeyEvent;)V",
        "Landroidx/compose/ui/text/input/t;",
        "imeAction",
        "a",
        "(I)V",
        "Lv/h;",
        "transferableContent",
        "",
        "f",
        "(Lv/h;)Z",
        "",
        "cursorUpdateMode",
        "requestCursorUpdates",
        "Landroid/view/inputmethod/HandwritingGesture;",
        "gesture",
        "g",
        "(Landroid/view/inputmethod/HandwritingGesture;)I",
        "Landroid/view/inputmethod/PreviewableHandwritingGesture;",
        "Landroid/os/CancellationSignal;",
        "cancellationSignal",
        "previewHandwritingGesture",
        "(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z",
        "isInTouchMode",
        "d",
        "(Z)V",
        "Landroidx/compose/ui/text/t4;",
        "range",
        "i",
        "(J)J",
        "h",
        "beginBatchEdit",
        "()Z",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/text/input/k;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "c",
        "(Lkotlin/jvm/functions/Function1;)V",
        "endBatchEdit",
        "Landroidx/compose/foundation/text/input/m;",
        "b",
        "()Landroidx/compose/foundation/text/input/m;",
        "text",
        "e",
        "()I",
        "transformedLength",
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


# instance fields
.field private final synthetic a:Landroidx/compose/foundation/text/input/internal/e1;

.field final synthetic b:Landroidx/compose/foundation/text/input/internal/e1;

.field final synthetic c:Landroidx/compose/foundation/text/input/internal/n7;

.field final synthetic d:Landroidx/compose/foundation/text/input/internal/u;

.field final synthetic e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/text/input/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:Landroidx/compose/foundation/content/internal/c;

.field final synthetic g:Landroidx/compose/foundation/text/input/internal/c1;

.field final synthetic h:Landroidx/compose/foundation/text/input/internal/d7;

.field final synthetic i:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic j:Landroidx/compose/ui/platform/l5;

.field final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/e1;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/u;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/content/internal/c;Landroidx/compose/foundation/text/input/internal/c1;Landroidx/compose/foundation/text/input/internal/d7;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/platform/l5;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/input/internal/e1;",
            "Landroidx/compose/foundation/text/input/internal/n7;",
            "Landroidx/compose/foundation/text/input/internal/u;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/input/t;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/content/internal/c;",
            "Landroidx/compose/foundation/text/input/internal/c1;",
            "Landroidx/compose/foundation/text/input/internal/d7;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/platform/l5;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->b:Landroidx/compose/foundation/text/input/internal/e1;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->d:Landroidx/compose/foundation/text/input/internal/u;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->e:Lkotlin/jvm/functions/Function1;

    .line 9
    iput-object p5, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->f:Landroidx/compose/foundation/content/internal/c;

    .line 11
    iput-object p6, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->g:Landroidx/compose/foundation/text/input/internal/c1;

    .line 13
    iput-object p7, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->h:Landroidx/compose/foundation/text/input/internal/d7;

    .line 15
    iput-object p8, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->i:Lkotlin/jvm/functions/Function0;

    .line 17
    iput-object p9, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->j:Landroidx/compose/ui/platform/l5;

    .line 19
    iput-object p10, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->k:Lkotlin/jvm/functions/Function1;

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->a:Landroidx/compose/foundation/text/input/internal/e1;

    .line 26
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->e:Lkotlin/jvm/functions/Function1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1}, Landroidx/compose/ui/text/input/t;->j(I)Landroidx/compose/ui/text/input/t;

    .line 8
    move-result-object p1

    .line 9
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    :cond_0
    return-void
.end method

.method public b()Landroidx/compose/foundation/text/input/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/n7;->w()Landroidx/compose/foundation/text/input/m;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public beginBatchEdit()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->a:Landroidx/compose/foundation/text/input/internal/e1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/e1;->beginBatchEdit()Z

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0
.end method

.method public c(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/input/k;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->a:Landroidx/compose/foundation/text/input/internal/e1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/input/internal/e1;->c(Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-void
.end method

.method public d(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->k:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    return-void
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->b:Landroidx/compose/foundation/text/input/internal/e1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/e1;->e()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public endBatchEdit()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->a:Landroidx/compose/foundation/text/input/internal/e1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/internal/e1;->endBatchEdit()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public f(Lv/h;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->f:Landroidx/compose/foundation/content/internal/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/content/internal/c;->b(Lv/h;)Z

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public g(Landroid/view/inputmethod/HandwritingGesture;)I
    .locals 8

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v2, Landroidx/compose/foundation/text/input/internal/g3;->a:Landroidx/compose/foundation/text/input/internal/g3;

    .line 9
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->h:Landroidx/compose/foundation/text/input/internal/d7;

    .line 13
    iget-object v6, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->i:Lkotlin/jvm/functions/Function0;

    .line 15
    iget-object v7, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->j:Landroidx/compose/ui/platform/l5;

    .line 17
    move-object v4, p1

    .line 18
    invoke-virtual/range {v2 .. v7}, Landroidx/compose/foundation/text/input/internal/g3;->o(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/HandwritingGesture;Landroidx/compose/foundation/text/input/internal/d7;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/platform/l5;)I

    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_0
    const/4 p1, 0x2

    .line 24
    return p1
.end method

.method public h(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->a:Landroidx/compose/foundation/text/input/internal/e1;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/text/input/internal/e1;->h(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public i(J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->a:Landroidx/compose/foundation/text/input/internal/e1;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/text/input/internal/e1;->i(J)J

    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public previewHandwritingGesture(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z
    .locals 3

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    sget-object v0, Landroidx/compose/foundation/text/input/internal/g3;->a:Landroidx/compose/foundation/text/input/internal/g3;

    .line 9
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->c:Landroidx/compose/foundation/text/input/internal/n7;

    .line 11
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->h:Landroidx/compose/foundation/text/input/internal/d7;

    .line 13
    invoke-virtual {v0, v1, p1, v2, p2}, Landroidx/compose/foundation/text/input/internal/g3;->I(Landroidx/compose/foundation/text/input/internal/n7;Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroidx/compose/foundation/text/input/internal/d7;Landroid/os/CancellationSignal;)Z

    .line 16
    move-result p1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method public requestCursorUpdates(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->g:Landroidx/compose/foundation/text/input/internal/c1;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/input/internal/c1;->d(I)V

    .line 6
    return-void
.end method

.method public sendKeyEvent(Landroid/view/KeyEvent;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/e$c$c;->d:Landroidx/compose/foundation/text/input/internal/u;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/foundation/text/input/internal/u;->sendKeyEvent(Landroid/view/KeyEvent;)V

    .line 6
    return-void
.end method
