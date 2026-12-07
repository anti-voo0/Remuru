.class final Landroidx/compose/animation/f2$a;
.super Lkotlin/jvm/internal/Lambda;
.source "SharedTransitionScope.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/f2;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/layout/t2$a;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/layout/t2$a;",
        "",
        "d",
        "(Landroidx/compose/ui/layout/t2$a;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/layout/h1;

.field final synthetic c:Landroidx/compose/animation/f2;

.field final synthetic d:Landroidx/compose/ui/layout/t2;


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/h1;Landroidx/compose/animation/f2;Landroidx/compose/ui/layout/t2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/f2$a;->b:Landroidx/compose/ui/layout/h1;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/f2$a;->c:Landroidx/compose/animation/f2;

    .line 5
    iput-object p3, p0, Landroidx/compose/animation/f2$a;->d:Landroidx/compose/ui/layout/t2;

    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 11
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/t2$a;)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2$a;->X()Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-object v1, p0, Landroidx/compose/animation/f2$a;->b:Landroidx/compose/ui/layout/h1;

    .line 9
    invoke-interface {v1}, Landroidx/compose/ui/layout/b0;->M7()Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 15
    iget-object v1, p0, Landroidx/compose/animation/f2$a;->c:Landroidx/compose/animation/f2;

    .line 17
    invoke-virtual {v1}, Landroidx/compose/animation/f2;->gc()Landroidx/compose/animation/c2;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1, v0}, Landroidx/compose/animation/c2;->C(Landroidx/compose/ui/layout/j0;)V

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v1, p0, Landroidx/compose/animation/f2$a;->c:Landroidx/compose/animation/f2;

    .line 27
    invoke-virtual {v1}, Landroidx/compose/animation/f2;->gc()Landroidx/compose/animation/c2;

    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v1, v0}, Landroidx/compose/animation/c2;->B(Landroidx/compose/ui/layout/j0;)V

    .line 34
    :cond_1
    :goto_0
    iget-object v3, p0, Landroidx/compose/animation/f2$a;->d:Landroidx/compose/ui/layout/t2;

    .line 36
    const/4 v7, 0x4

    .line 37
    const/4 v8, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    const/4 v5, 0x0

    .line 40
    const/4 v6, 0x0

    .line 41
    move-object v2, p1

    .line 42
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 45
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/f2$a;->d(Landroidx/compose/ui/layout/t2$a;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
