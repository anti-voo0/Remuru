.class final Landroidx/compose/animation/n1$c;
.super Lkotlin/jvm/internal/Lambda;
.source "RenderInTransitionOverlayNodeElement.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/n1;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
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

.field final synthetic c:Landroidx/compose/animation/n1;

.field final synthetic d:Landroidx/compose/ui/layout/t2;


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/h1;Landroidx/compose/animation/n1;Landroidx/compose/ui/layout/t2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/n1$c;->b:Landroidx/compose/ui/layout/h1;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/n1$c;->c:Landroidx/compose/animation/n1;

    .line 5
    iput-object p3, p0, Landroidx/compose/animation/n1$c;->d:Landroidx/compose/ui/layout/t2;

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
    iget-object v0, p0, Landroidx/compose/animation/n1$c;->b:Landroidx/compose/ui/layout/h1;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/layout/b0;->M7()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/animation/n1$c;->c:Landroidx/compose/animation/n1;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/animation/n1;->mc()Lkotlin/jvm/functions/Function0;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Ljava/lang/Boolean;

    .line 21
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 27
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2$a;->X()Landroidx/compose/ui/layout/j0;

    .line 30
    move-result-object v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    iget-object v0, p0, Landroidx/compose/animation/n1$c;->c:Landroidx/compose/animation/n1;

    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-static {v0, v1}, Landroidx/compose/animation/n1;->ic(Landroidx/compose/animation/n1;Z)V

    .line 39
    invoke-virtual {v0}, Landroidx/compose/animation/n1;->nc()Landroidx/compose/animation/c2;

    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1}, Landroidx/compose/animation/c2;->n()Landroidx/compose/ui/layout/j0;

    .line 46
    move-result-object v1

    .line 47
    invoke-static {v0}, Landroidx/compose/ui/node/k;->x(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/layout/j0;

    .line 50
    move-result-object v2

    .line 51
    sget-object v3, Lo0/g;->b:Lo0/g$a;

    .line 53
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    invoke-static {}, Lo0/g;->c()J

    .line 59
    move-result-wide v3

    .line 60
    invoke-interface {v1, v2, v3, v4}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 63
    move-result-wide v1

    .line 64
    invoke-static {v0, v1, v2}, Landroidx/compose/animation/n1;->jc(Landroidx/compose/animation/n1;J)V

    .line 67
    goto :goto_0

    .line 68
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/n1$c;->c:Landroidx/compose/animation/n1;

    .line 70
    const/4 v1, 0x0

    .line 71
    invoke-static {v0, v1}, Landroidx/compose/animation/n1;->ic(Landroidx/compose/animation/n1;Z)V

    .line 74
    :cond_1
    :goto_0
    iget-object v3, p0, Landroidx/compose/animation/n1$c;->d:Landroidx/compose/ui/layout/t2;

    .line 76
    const/4 v5, 0x0

    .line 77
    const/4 v6, 0x0

    .line 78
    const/4 v4, 0x0

    .line 79
    const/4 v7, 0x4

    .line 80
    const/4 v8, 0x0

    .line 81
    move-object v2, p1

    .line 82
    invoke-static/range {v2 .. v8}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 85
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/n1$c;->d(Landroidx/compose/ui/layout/t2$a;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
