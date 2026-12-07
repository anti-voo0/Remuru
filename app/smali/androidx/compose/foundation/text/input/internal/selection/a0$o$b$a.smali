.class final Landroidx/compose/foundation/text/input/internal/selection/a0$o$b$a;
.super Ljava/lang/Object;
.source "TextFieldSelectionState.kt"

# interfaces
.implements Landroidx/compose/foundation/text/input/internal/selection/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/input/internal/selection/a0$o$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/foundation/text/input/internal/selection/a0;

.field final synthetic b:Z


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/input/internal/selection/a0;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o$b$a;->a:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o$b$a;->b:Z

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 3

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o$b$a;->a:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 3
    invoke-static {p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->s(Landroidx/compose/foundation/text/input/internal/selection/a0;)V

    .line 6
    iget-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o$b$a;->a:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 8
    iget-boolean p2, p0, Landroidx/compose/foundation/text/input/internal/selection/a0$o$b$a;->b:Z

    .line 10
    if-eqz p2, :cond_0

    .line 12
    sget-object v0, Landroidx/compose/foundation/text/m4;->SelectionStart:Landroidx/compose/foundation/text/m4;

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object v0, Landroidx/compose/foundation/text/m4;->SelectionEnd:Landroidx/compose/foundation/text/m4;

    .line 17
    :goto_0
    invoke-static {p1, p2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->o(Landroidx/compose/foundation/text/input/internal/selection/a0;Z)J

    .line 20
    move-result-wide v1

    .line 21
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/selection/d2;->a(J)J

    .line 24
    move-result-wide v1

    .line 25
    invoke-virtual {p1, v0, v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->u1(Landroidx/compose/foundation/text/m4;J)V

    .line 28
    return-void
.end method
