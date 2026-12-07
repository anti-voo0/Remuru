.class final Landroidx/compose/animation/m0$i;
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
        "Landroidx/compose/ui/unit/v;",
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
        "Landroidx/compose/ui/unit/v;",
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
    iput-object p1, p0, Landroidx/compose/animation/m0$i;->b:Landroidx/compose/animation/m0;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3$b<",
            "Landroidx/compose/animation/i0;",
            ">;)",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/v;",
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
    const/4 v2, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    iget-object p1, p0, Landroidx/compose/animation/m0$i;->b:Landroidx/compose/animation/m0;

    .line 14
    invoke-virtual {p1}, Landroidx/compose/animation/m0;->ic()Landroidx/compose/animation/n0;

    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Landroidx/compose/animation/n0;->b()Landroidx/compose/animation/z2;

    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p1}, Landroidx/compose/animation/z2;->j()Landroidx/compose/animation/b0;

    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_2

    .line 28
    invoke-virtual {p1}, Landroidx/compose/animation/b0;->h()Landroidx/compose/animation/core/z0;

    .line 31
    move-result-object v2

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-object v0, Landroidx/compose/animation/i0;->PostExit:Landroidx/compose/animation/i0;

    .line 35
    invoke-interface {p1, v1, v0}, Landroidx/compose/animation/core/n3$b;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_1

    .line 41
    iget-object p1, p0, Landroidx/compose/animation/m0$i;->b:Landroidx/compose/animation/m0;

    .line 43
    invoke-virtual {p1}, Landroidx/compose/animation/m0;->jc()Landroidx/compose/animation/p0;

    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Landroidx/compose/animation/p0;->c()Landroidx/compose/animation/z2;

    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Landroidx/compose/animation/z2;->j()Landroidx/compose/animation/b0;

    .line 54
    move-result-object p1

    .line 55
    if-eqz p1, :cond_2

    .line 57
    invoke-virtual {p1}, Landroidx/compose/animation/b0;->h()Landroidx/compose/animation/core/z0;

    .line 60
    move-result-object v2

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    invoke-static {}, Landroidx/compose/animation/l0;->e()Landroidx/compose/animation/core/s2;

    .line 65
    move-result-object v2

    .line 66
    :cond_2
    :goto_0
    if-nez v2, :cond_3

    .line 68
    invoke-static {}, Landroidx/compose/animation/l0;->e()Landroidx/compose/animation/core/s2;

    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :cond_3
    return-object v2
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/core/n3$b;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/m0$i;->d(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
