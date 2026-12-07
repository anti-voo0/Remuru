.class final Landroidx/compose/animation/m0$j;
.super Lkotlin/jvm/internal/Lambda;
.source "EnterExitTransition.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/m0;-><init>(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/y0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/animation/core/n3$b<",
        "Landroidx/compose/animation/i0;",
        ">;",
        "Landroidx/compose/animation/core/z0<",
        "Landroidx/compose/ui/unit/r;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Landroidx/compose/animation/core/n3$b;",
        "Landroidx/compose/animation/i0;",
        "Landroidx/compose/animation/core/z0;",
        "Landroidx/compose/ui/unit/r;",
        "d",
        "(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/animation/m0;


# direct methods
.method constructor <init>(Landroidx/compose/animation/m0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/m0$j;->b:Landroidx/compose/animation/m0;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3$b<",
            "Landroidx/compose/animation/i0;",
            ">;)",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/i0;->PreEnter:Landroidx/compose/animation/i0;

    .line 3
    sget-object v1, Landroidx/compose/animation/i0;->Visible:Landroidx/compose/animation/i0;

    .line 5
    invoke-interface {p1, v0, v1}, Landroidx/compose/animation/core/n3$b;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 11
    iget-object p1, p0, Landroidx/compose/animation/m0$j;->b:Landroidx/compose/animation/m0;

    .line 13
    invoke-virtual {p1}, Landroidx/compose/animation/m0;->ic()Landroidx/compose/animation/n0;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Landroidx/compose/animation/z2;->o()Landroidx/compose/animation/q2;

    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 27
    invoke-virtual {p1}, Landroidx/compose/animation/q2;->e()Landroidx/compose/animation/core/z0;

    .line 30
    move-result-object p1

    .line 31
    if-nez p1, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-object p1

    .line 35
    :cond_1
    :goto_0
    invoke-static {}, Landroidx/compose/animation/l0;->d()Landroidx/compose/animation/core/s2;

    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    :cond_2
    sget-object v0, Landroidx/compose/animation/i0;->PostExit:Landroidx/compose/animation/i0;

    .line 42
    invoke-interface {p1, v1, v0}, Landroidx/compose/animation/core/n3$b;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_5

    .line 48
    iget-object p1, p0, Landroidx/compose/animation/m0$j;->b:Landroidx/compose/animation/m0;

    .line 50
    invoke-virtual {p1}, Landroidx/compose/animation/m0;->jc()Landroidx/compose/animation/p0;

    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Landroidx/compose/animation/z2;->o()Landroidx/compose/animation/q2;

    .line 61
    move-result-object p1

    .line 62
    if-eqz p1, :cond_4

    .line 64
    invoke-virtual {p1}, Landroidx/compose/animation/q2;->e()Landroidx/compose/animation/core/z0;

    .line 67
    move-result-object p1

    .line 68
    if-nez p1, :cond_3

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    return-object p1

    .line 72
    :cond_4
    :goto_1
    invoke-static {}, Landroidx/compose/animation/l0;->d()Landroidx/compose/animation/core/s2;

    .line 75
    move-result-object p1

    .line 76
    return-object p1

    .line 77
    :cond_5
    invoke-static {}, Landroidx/compose/animation/l0;->d()Landroidx/compose/animation/core/s2;

    .line 80
    move-result-object p1

    .line 81
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/core/n3$b;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/m0$j;->d(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
