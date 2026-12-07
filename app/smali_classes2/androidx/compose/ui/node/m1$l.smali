.class final Landroidx/compose/ui/node/m1$l;
.super Lkotlin/jvm/internal/Lambda;
.source "NodeCoordinator.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/node/m1;->S9(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "d",
        "()V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/ui/node/m1;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/node/m1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/node/m1;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/m1$l;->b:Lkotlin/jvm/functions/Function1;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/node/m1$l;->c:Landroidx/compose/ui/node/m1;

    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/m1$l;->b:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-static {}, Landroidx/compose/ui/node/m1;->b4()Landroidx/compose/ui/graphics/e5;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    iget-object v0, p0, Landroidx/compose/ui/node/m1$l;->c:Landroidx/compose/ui/node/m1;

    .line 12
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->Q5()Landroidx/compose/ui/graphics/j5;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {}, Landroidx/compose/ui/node/m1;->b4()Landroidx/compose/ui/graphics/e5;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/e5;->w4()Landroidx/compose/ui/graphics/j5;

    .line 23
    move-result-object v1

    .line 24
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    iget-object v1, p0, Landroidx/compose/ui/node/m1$l;->c:Landroidx/compose/ui/node/m1;

    .line 30
    invoke-virtual {v1}, Landroidx/compose/ui/node/m1;->v5()Z

    .line 33
    move-result v1

    .line 34
    invoke-static {}, Landroidx/compose/ui/node/m1;->b4()Landroidx/compose/ui/graphics/e5;

    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2}, Landroidx/compose/ui/graphics/e5;->d()Z

    .line 41
    move-result v2

    .line 42
    const/4 v3, 0x1

    .line 43
    if-eq v1, v2, :cond_0

    .line 45
    move v1, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v1, 0x0

    .line 48
    :goto_0
    if-eqz v0, :cond_1

    .line 50
    if-eqz v1, :cond_3

    .line 52
    :cond_1
    iget-object v2, p0, Landroidx/compose/ui/node/m1$l;->c:Landroidx/compose/ui/node/m1;

    .line 54
    invoke-static {}, Landroidx/compose/ui/node/m1;->b4()Landroidx/compose/ui/graphics/e5;

    .line 57
    move-result-object v4

    .line 58
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/e5;->w4()Landroidx/compose/ui/graphics/j5;

    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v2, v4}, Landroidx/compose/ui/node/m1;->L8(Landroidx/compose/ui/graphics/j5;)V

    .line 65
    iget-object v2, p0, Landroidx/compose/ui/node/m1$l;->c:Landroidx/compose/ui/node/m1;

    .line 67
    invoke-static {}, Landroidx/compose/ui/node/m1;->b4()Landroidx/compose/ui/graphics/e5;

    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {v4}, Landroidx/compose/ui/graphics/e5;->d()Z

    .line 74
    move-result v4

    .line 75
    invoke-virtual {v2, v4}, Landroidx/compose/ui/node/m1;->H8(Z)V

    .line 78
    iget-object v2, p0, Landroidx/compose/ui/node/m1$l;->c:Landroidx/compose/ui/node/m1;

    .line 80
    invoke-virtual {v2}, Landroidx/compose/ui/node/m1;->u6()Z

    .line 83
    move-result v2

    .line 84
    if-eqz v2, :cond_3

    .line 86
    if-nez v1, :cond_2

    .line 88
    iget-object v1, p0, Landroidx/compose/ui/node/m1$l;->c:Landroidx/compose/ui/node/m1;

    .line 90
    invoke-virtual {v1}, Landroidx/compose/ui/node/m1;->v5()Z

    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_3

    .line 96
    if-nez v0, :cond_3

    .line 98
    :cond_2
    iget-object v0, p0, Landroidx/compose/ui/node/m1$l;->c:Landroidx/compose/ui/node/m1;

    .line 100
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->C5()Landroidx/compose/ui/node/l0;

    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->i1()V

    .line 107
    :cond_3
    iget-object v0, p0, Landroidx/compose/ui/node/m1$l;->c:Landroidx/compose/ui/node/m1;

    .line 109
    invoke-virtual {v0, v3}, Landroidx/compose/ui/node/m1;->c9(Z)V

    .line 112
    invoke-static {}, Landroidx/compose/ui/node/m1;->b4()Landroidx/compose/ui/graphics/e5;

    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/e5;->T()V

    .line 119
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/m1$l;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
