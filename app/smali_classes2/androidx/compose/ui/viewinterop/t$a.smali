.class final Landroidx/compose/ui/viewinterop/t$a;
.super Lkotlin/jvm/internal/Lambda;
.source "FocusGroupNode.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/viewinterop/t;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/focus/i;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/focus/i;",
        "",
        "d",
        "(Landroidx/compose/ui/focus/i;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/viewinterop/t;


# direct methods
.method constructor <init>(Landroidx/compose/ui/viewinterop/t;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/viewinterop/t$a;->b:Landroidx/compose/ui/viewinterop/t;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/focus/i;)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/t$a;->b:Landroidx/compose/ui/viewinterop/t;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/viewinterop/r;->c(Landroidx/compose/ui/g0$d;)Landroid/view/View;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/View;->isFocused()Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 13
    invoke-virtual {v0}, Landroid/view/View;->hasFocus()Z

    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 19
    iget-object v1, p0, Landroidx/compose/ui/viewinterop/t$a;->b:Landroidx/compose/ui/viewinterop/t;

    .line 21
    invoke-static {v1}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 24
    move-result-object v1

    .line 25
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 28
    move-result-object v1

    .line 29
    iget-object v2, p0, Landroidx/compose/ui/viewinterop/t$a;->b:Landroidx/compose/ui/viewinterop/t;

    .line 31
    invoke-static {v2}, Landroidx/compose/ui/node/l;->a(Landroidx/compose/ui/node/j;)Landroid/view/View;

    .line 34
    move-result-object v2

    .line 35
    invoke-interface {p1}, Landroidx/compose/ui/focus/i;->c()I

    .line 38
    move-result v3

    .line 39
    invoke-static {v3}, Landroidx/compose/ui/focus/p;->c(I)Ljava/lang/Integer;

    .line 42
    move-result-object v3

    .line 43
    invoke-static {v1, v2, v0}, Landroidx/compose/ui/viewinterop/r;->b(Landroidx/compose/ui/focus/y;Landroid/view/View;Landroid/view/View;)Landroid/graphics/Rect;

    .line 46
    move-result-object v1

    .line 47
    invoke-static {v0, v3, v1}, Landroidx/compose/ui/focus/p;->b(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z

    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_0

    .line 53
    invoke-interface {p1}, Landroidx/compose/ui/focus/i;->a()V

    .line 56
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/focus/i;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/viewinterop/t$a;->d(Landroidx/compose/ui/focus/i;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
