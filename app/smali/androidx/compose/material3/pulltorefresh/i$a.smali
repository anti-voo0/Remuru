.class final Landroidx/compose/material3/pulltorefresh/i$a;
.super Ljava/lang/Object;
.source "PullToRefresh.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/pulltorefresh/i;->g(Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;JJFLandroidx/compose/runtime/h0;II)V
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
.field final synthetic a:Z

.field final synthetic b:J

.field final synthetic c:Landroidx/compose/material3/pulltorefresh/s;


# direct methods
.method constructor <init>(ZJLandroidx/compose/material3/pulltorefresh/s;)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/pulltorefresh/i$a;->a:Z

    .line 3
    iput-wide p2, p0, Landroidx/compose/material3/pulltorefresh/i$a;->b:J

    .line 5
    iput-object p4, p0, Landroidx/compose/material3/pulltorefresh/i$a;->c:Landroidx/compose/material3/pulltorefresh/s;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/foundation/layout/h0;Landroidx/compose/runtime/h0;I)V
    .locals 10
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p1, p3, 0x11

    .line 3
    const/16 v0, 0x10

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq p1, v0, :cond_0

    .line 8
    move p1, v1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    and-int/lit8 v0, p3, 0x1

    .line 13
    invoke-interface {p2, p1, v0}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_3

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_1

    .line 25
    const-string p1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator.<anonymous> (PullToRefresh.kt:524)"

    .line 27
    const v0, 0x11c6ab49

    .line 30
    const/4 v2, -0x1

    .line 31
    invoke-static {v0, p3, v2, p1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    iget-boolean p1, p0, Landroidx/compose/material3/pulltorefresh/i$a;->a:Z

    .line 36
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 39
    move-result-object v2

    .line 40
    sget-object p1, Lc0/h1;->DefaultEffects:Lc0/h1;

    .line 42
    const/4 p3, 0x6

    .line 43
    invoke-static {p1, p2, p3}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 46
    move-result-object v4

    .line 47
    new-instance p1, Landroidx/compose/material3/pulltorefresh/i$a$a;

    .line 49
    iget-wide v5, p0, Landroidx/compose/material3/pulltorefresh/i$a;->b:J

    .line 51
    iget-object p3, p0, Landroidx/compose/material3/pulltorefresh/i$a;->c:Landroidx/compose/material3/pulltorefresh/s;

    .line 53
    invoke-direct {p1, v5, v6, p3}, Landroidx/compose/material3/pulltorefresh/i$a$a;-><init>(JLandroidx/compose/material3/pulltorefresh/s;)V

    .line 56
    const/16 p3, 0x36

    .line 58
    const v0, -0x7b07a338

    .line 61
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 64
    move-result-object v6

    .line 65
    const/4 v3, 0x0

    .line 66
    const/4 v5, 0x0

    .line 67
    const/16 v8, 0x6000

    .line 69
    const/16 v9, 0xa

    .line 71
    move-object v7, p2

    .line 72
    invoke-static/range {v2 .. v9}, Landroidx/compose/animation/g0;->b(Ljava/lang/Object;Landroidx/compose/ui/g0;Landroidx/compose/animation/core/z0;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 75
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_2

    .line 81
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 84
    :cond_2
    return-void

    .line 85
    :cond_3
    move-object v7, p2

    .line 86
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 89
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
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/pulltorefresh/i$a;->d(Landroidx/compose/foundation/layout/h0;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
