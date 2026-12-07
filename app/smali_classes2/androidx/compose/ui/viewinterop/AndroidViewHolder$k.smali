.class final Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;
.super Lkotlin/jvm/internal/Lambda;
.source "AndroidViewHolder.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/viewinterop/AndroidViewHolder;-><init>(Landroid/content/Context;Landroidx/compose/runtime/m0;ILandroidx/compose/ui/input/nestedscroll/b;Landroid/view/View;Landroidx/compose/ui/node/z1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/layout/j0;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/compose/ui/layout/j0;",
        "it",
        "",
        "d",
        "(Landroidx/compose/ui/layout/j0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

.field final synthetic c:Landroidx/compose/ui/node/l0;


# direct methods
.method constructor <init>(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroidx/compose/ui/node/l0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->c:Landroidx/compose/ui/node/l0;

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/j0;)V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 3
    iget-object v1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->c:Landroidx/compose/ui/node/l0;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/ui/viewinterop/n;->b(Landroid/view/View;Landroidx/compose/ui/node/l0;)V

    .line 8
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 10
    invoke-static {v0}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->l(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)Landroidx/compose/ui/node/z1;

    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 16
    invoke-interface {v0, v1}, Landroidx/compose/ui/node/z1;->q(Landroid/view/View;)V

    .line 19
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 21
    invoke-static {v0}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->m(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)[I

    .line 24
    move-result-object v0

    .line 25
    const/4 v1, 0x0

    .line 26
    aget v0, v0, v1

    .line 28
    iget-object v2, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 30
    invoke-static {v2}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->m(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)[I

    .line 33
    move-result-object v2

    .line 34
    const/4 v3, 0x1

    .line 35
    aget v2, v2, v3

    .line 37
    iget-object v4, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 39
    invoke-virtual {v4}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->Q()Landroid/view/View;

    .line 42
    move-result-object v4

    .line 43
    iget-object v5, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 45
    invoke-static {v5}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->m(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)[I

    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v4, v5}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 52
    iget-object v4, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 54
    invoke-static {v4}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->r(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)J

    .line 57
    move-result-wide v4

    .line 58
    iget-object v6, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 60
    invoke-interface {p1}, Landroidx/compose/ui/layout/j0;->b()J

    .line 63
    move-result-wide v7

    .line 64
    invoke-static {v6, v7, v8}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->C(Landroidx/compose/ui/viewinterop/AndroidViewHolder;J)V

    .line 67
    iget-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 69
    invoke-static {p1}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->j(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)Landroidx/core/view/o3;

    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_1

    .line 75
    iget-object v6, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 77
    invoke-static {v6}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->m(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)[I

    .line 80
    move-result-object v6

    .line 81
    aget v1, v6, v1

    .line 83
    if-ne v0, v1, :cond_0

    .line 85
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 87
    invoke-static {v0}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->m(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)[I

    .line 90
    move-result-object v0

    .line 91
    aget v0, v0, v3

    .line 93
    if-ne v2, v0, :cond_0

    .line 95
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 97
    invoke-static {v0}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->r(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)J

    .line 100
    move-result-wide v0

    .line 101
    invoke-static {v4, v5, v0, v1}, Landroidx/compose/ui/unit/v;->h(JJ)Z

    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_1

    .line 107
    :cond_0
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 109
    invoke-static {v0, p1}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->y(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroidx/core/view/o3;)Landroidx/core/view/o3;

    .line 112
    move-result-object p1

    .line 113
    invoke-virtual {p1}, Landroidx/core/view/o3;->K()Landroid/view/WindowInsets;

    .line 116
    move-result-object p1

    .line 117
    if-eqz p1, :cond_1

    .line 119
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->b:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 121
    invoke-virtual {v0}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->Q()Landroid/view/View;

    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0, p1}, Landroid/view/View;->dispatchApplyWindowInsets(Landroid/view/WindowInsets;)Landroid/view/WindowInsets;

    .line 128
    :cond_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/j0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/viewinterop/AndroidViewHolder$k;->d(Landroidx/compose/ui/layout/j0;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
