.class final Landroidx/compose/material3/pulltorefresh/q$a;
.super Ljava/lang/Object;
.source "PullToRefresh.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/pulltorefresh/q;->n(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/pulltorefresh/s;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/foundation/layout/h0;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/pulltorefresh/s;

.field final synthetic b:Z


# direct methods
.method constructor <init>(Landroidx/compose/material3/pulltorefresh/s;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/q$a;->a:Landroidx/compose/material3/pulltorefresh/s;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material3/pulltorefresh/q$a;->b:Z

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/foundation/layout/h0;Landroidx/compose/runtime/h0;I)V
    .locals 12
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v1, p3, 0x6

    .line 3
    if-nez v1, :cond_1

    .line 5
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    const/4 v1, 0x4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x2

    .line 14
    :goto_0
    or-int/2addr v1, p3

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move v1, p3

    .line 17
    :goto_1
    and-int/lit8 v2, v1, 0x13

    .line 19
    const/16 v3, 0x12

    .line 21
    if-eq v2, v3, :cond_2

    .line 23
    const/4 v2, 0x1

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    const/4 v2, 0x0

    .line 26
    :goto_2
    and-int/lit8 v3, v1, 0x1

    .line 28
    invoke-interface {p2, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_5

    .line 34
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_3

    .line 40
    const/4 v2, -0x1

    .line 41
    const-string v3, "androidx.compose.material3.pulltorefresh.PullToRefreshBox.<anonymous> (PullToRefresh.kt:126)"

    .line 43
    const v4, 0x3d46983f

    .line 46
    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 49
    :cond_3
    sget-object v1, Landroidx/compose/material3/pulltorefresh/i;->a:Landroidx/compose/material3/pulltorefresh/i;

    .line 51
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 53
    sget-object v3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 55
    invoke-virtual {v3}, Landroidx/compose/ui/e$a;->y()Landroidx/compose/ui/e;

    .line 58
    move-result-object v3

    .line 59
    invoke-interface {p1, v2, v3}, Landroidx/compose/foundation/layout/h0;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;

    .line 62
    move-result-object v3

    .line 63
    move-object v0, v1

    .line 64
    iget-object v1, p0, Landroidx/compose/material3/pulltorefresh/q$a;->a:Landroidx/compose/material3/pulltorefresh/s;

    .line 66
    iget-boolean v2, p0, Landroidx/compose/material3/pulltorefresh/q$a;->b:Z

    .line 68
    const/high16 v10, 0x180000

    .line 70
    const/16 v11, 0x38

    .line 72
    const-wide/16 v4, 0x0

    .line 74
    const-wide/16 v6, 0x0

    .line 76
    const/4 v8, 0x0

    .line 77
    move-object v9, p2

    .line 78
    invoke-virtual/range {v0 .. v11}, Landroidx/compose/material3/pulltorefresh/i;->g(Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;JJFLandroidx/compose/runtime/h0;II)V

    .line 81
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_4

    .line 87
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 90
    :cond_4
    return-void

    .line 91
    :cond_5
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 94
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/layout/h0;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/pulltorefresh/q$a;->d(Landroidx/compose/foundation/layout/h0;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
