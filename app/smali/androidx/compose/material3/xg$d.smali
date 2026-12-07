.class final Landroidx/compose/material3/xg$d;
.super Ljava/lang/Object;
.source "FloatingActionButton.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/xg;->p(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/text/v4;FFLandroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/material3/ng;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function2<",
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
.field final synthetic a:J

.field final synthetic b:Landroidx/compose/ui/text/v4;

.field final synthetic c:F

.field final synthetic d:F

.field final synthetic e:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(JLandroidx/compose/ui/text/v4;FFLkotlin/jvm/functions/Function2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/ui/text/v4;",
            "FF",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/material3/xg$d;->a:J

    .line 3
    iput-object p3, p0, Landroidx/compose/material3/xg$d;->b:Landroidx/compose/ui/text/v4;

    .line 5
    iput p4, p0, Landroidx/compose/material3/xg$d;->c:F

    .line 7
    iput p5, p0, Landroidx/compose/material3/xg$d;->d:F

    .line 9
    iput-object p6, p0, Landroidx/compose/material3/xg$d;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 10
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 12
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_3

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const/4 v0, -0x1

    .line 25
    const-string v1, "androidx.compose.material3.FloatingActionButton.<anonymous> (FloatingActionButton.kt:158)"

    .line 27
    const v3, -0x6a129809

    .line 30
    invoke-static {v3, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    iget-wide v4, p0, Landroidx/compose/material3/xg$d;->a:J

    .line 35
    iget-object v6, p0, Landroidx/compose/material3/xg$d;->b:Landroidx/compose/ui/text/v4;

    .line 37
    new-instance p2, Landroidx/compose/material3/xg$d$a;

    .line 39
    iget v0, p0, Landroidx/compose/material3/xg$d;->c:F

    .line 41
    iget v1, p0, Landroidx/compose/material3/xg$d;->d:F

    .line 43
    iget-object v3, p0, Landroidx/compose/material3/xg$d;->e:Lkotlin/jvm/functions/Function2;

    .line 45
    invoke-direct {p2, v0, v1, v3}, Landroidx/compose/material3/xg$d$a;-><init>(FFLkotlin/jvm/functions/Function2;)V

    .line 48
    const/16 v0, 0x36

    .line 50
    const v1, -0x6957d1e1

    .line 53
    invoke-static {v1, v2, p2, p1, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 56
    move-result-object v7

    .line 57
    const/16 v9, 0x180

    .line 59
    move-object v8, p1

    .line 60
    invoke-static/range {v4 .. v9}, Landroidx/compose/material3/internal/k3;->b(JLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 63
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 66
    move-result p1

    .line 67
    if-eqz p1, :cond_2

    .line 69
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 72
    :cond_2
    return-void

    .line 73
    :cond_3
    move-object v8, p1

    .line 74
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 77
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/xg$d;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
