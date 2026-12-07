.class final Landroidx/compose/animation/t$a;
.super Lkotlin/jvm/internal/Lambda;
.source "BoundsAnimation.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/t;->a(Lo0/j;Lo0/j;Landroidx/compose/animation/y;)V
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
        "Ljava/lang/Boolean;",
        ">;",
        "Landroidx/compose/animation/core/z0<",
        "Lo0/j;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Landroidx/compose/animation/core/n3$b;",
        "",
        "Landroidx/compose/animation/core/z0;",
        "Lo0/j;",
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
.field final synthetic b:Landroidx/compose/animation/t;


# direct methods
.method constructor <init>(Landroidx/compose/animation/t;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/t$a;->b:Landroidx/compose/animation/t;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3$b<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/animation/core/z0<",
            "Lo0/j;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/animation/t$a;->b:Landroidx/compose/animation/t;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/animation/t;->d()Landroidx/compose/animation/core/z0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/core/n3$b;

    .line 3
    iget-object p1, p0, Landroidx/compose/animation/t$a;->b:Landroidx/compose/animation/t;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/animation/t;->d()Landroidx/compose/animation/core/z0;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
