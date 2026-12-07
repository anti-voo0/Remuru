.class final Landroidx/compose/animation/t$b;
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
        "Ljava/lang/Boolean;",
        "Lo0/j;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "Lo0/j;",
        "d",
        "(Z)Lo0/j;"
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

.field final synthetic c:Lo0/j;

.field final synthetic d:Lo0/j;


# direct methods
.method constructor <init>(Landroidx/compose/animation/t;Lo0/j;Lo0/j;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/t$b;->b:Landroidx/compose/animation/t;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/t$b;->c:Lo0/j;

    .line 5
    iput-object p3, p0, Landroidx/compose/animation/t$b;->d:Lo0/j;

    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method


# virtual methods
.method public final d(Z)Lo0/j;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t$b;->b:Landroidx/compose/animation/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/t;->i()Landroidx/compose/animation/core/n3;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Boolean;

    .line 13
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 16
    move-result v0

    .line 17
    if-ne p1, v0, :cond_0

    .line 19
    iget-object p1, p0, Landroidx/compose/animation/t$b;->c:Lo0/j;

    .line 21
    return-object p1

    .line 22
    :cond_0
    iget-object p1, p0, Landroidx/compose/animation/t$b;->d:Lo0/j;

    .line 24
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/animation/t$b;->d(Z)Lo0/j;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
