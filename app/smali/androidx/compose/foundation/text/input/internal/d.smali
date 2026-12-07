.class public final Landroidx/compose/foundation/text/input/internal/d;
.super Landroidx/compose/foundation/text/input/internal/s6;
.source "TextFieldKeyEventHandler.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J]\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u0013H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/d;",
        "Landroidx/compose/foundation/text/input/internal/s6;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/input/key/c;",
        "event",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "textLayoutState",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "textFieldSelectionState",
        "Landroidx/compose/foundation/text/input/internal/q;",
        "clipboardKeyCommandsHandler",
        "Landroidx/compose/ui/platform/v4;",
        "keyboardController",
        "",
        "editable",
        "singleLine",
        "Lkotlin/Function0;",
        "onSubmit",
        "d",
        "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/v4;ZZLkotlin/jvm/functions/Function0;)Z",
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


# static fields
.field public static final f:I = 0x8


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/input/internal/s6;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public d(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/v4;ZZLkotlin/jvm/functions/Function0;)Z
    .locals 2
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/platform/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/KeyEvent;",
            "Landroidx/compose/foundation/text/input/internal/n7;",
            "Landroidx/compose/foundation/text/input/internal/d7;",
            "Landroidx/compose/foundation/text/input/internal/selection/a0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/b5;",
            "+",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/platform/v4;",
            "ZZ",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->b(Landroid/view/KeyEvent;)I

    .line 4
    move-result v0

    .line 5
    sget-object v1, Landroidx/compose/ui/input/key/d;->b:Landroidx/compose/ui/input/key/d$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/input/key/d;->a()I

    .line 13
    move-result v1

    .line 14
    if-ne v0, v1, :cond_1

    .line 16
    const/16 v0, 0x101

    .line 18
    invoke-virtual {p1, v0}, Landroid/view/InputEvent;->isFromSource(I)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/t6;->b(Landroid/view/KeyEvent;)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 30
    invoke-static {p1}, Landroidx/compose/foundation/text/q7;->a(Landroid/view/KeyEvent;)Z

    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_1

    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    invoke-virtual {p4, v0}, Landroidx/compose/foundation/text/input/internal/selection/a0;->g1(Z)V

    .line 40
    :cond_1
    invoke-super/range {p0 .. p9}, Landroidx/compose/foundation/text/input/internal/s6;->d(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/d7;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/platform/v4;ZZLkotlin/jvm/functions/Function0;)Z

    .line 43
    move-result p1

    .line 44
    return p1
.end method
