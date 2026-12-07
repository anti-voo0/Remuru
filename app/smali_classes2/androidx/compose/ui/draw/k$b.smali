.class final Landroidx/compose/ui/draw/k$b;
.super Lkotlin/jvm/internal/Lambda;
.source "DrawModifier.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/draw/k;->P(Landroidx/compose/ui/graphics/layer/c;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;JLkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "",
        "d",
        "(Landroidx/compose/ui/graphics/drawscope/f;)V"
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
            "Landroidx/compose/ui/graphics/drawscope/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/ui/graphics/drawscope/c;

.field final synthetic d:Landroidx/compose/ui/unit/e;

.field final synthetic e:Landroidx/compose/ui/unit/x;

.field final synthetic f:Landroidx/compose/ui/unit/e;

.field final synthetic g:Landroidx/compose/ui/unit/x;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/drawscope/c;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/drawscope/c;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/graphics/drawscope/c;",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/unit/x;",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/unit/x;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/draw/k$b;->b:Lkotlin/jvm/functions/Function1;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/draw/k$b;->c:Landroidx/compose/ui/graphics/drawscope/c;

    .line 5
    iput-object p3, p0, Landroidx/compose/ui/draw/k$b;->d:Landroidx/compose/ui/unit/e;

    .line 7
    iput-object p4, p0, Landroidx/compose/ui/draw/k$b;->e:Landroidx/compose/ui/unit/x;

    .line 9
    iput-object p5, p0, Landroidx/compose/ui/draw/k$b;->f:Landroidx/compose/ui/unit/e;

    .line 11
    iput-object p6, p0, Landroidx/compose/ui/draw/k$b;->g:Landroidx/compose/ui/unit/x;

    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 17
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/graphics/drawscope/f;)V
    .locals 3

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/draw/k$b;->d:Landroidx/compose/ui/unit/e;

    .line 7
    iget-object v2, p0, Landroidx/compose/ui/draw/k$b;->e:Landroidx/compose/ui/unit/x;

    .line 9
    invoke-interface {v0, v1}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 12
    invoke-interface {v0, v2}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 15
    :try_start_0
    iget-object v0, p0, Landroidx/compose/ui/draw/k$b;->b:Lkotlin/jvm/functions/Function1;

    .line 17
    iget-object v1, p0, Landroidx/compose/ui/draw/k$b;->c:Landroidx/compose/ui/graphics/drawscope/c;

    .line 19
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 25
    move-result-object p1

    .line 26
    iget-object v0, p0, Landroidx/compose/ui/draw/k$b;->f:Landroidx/compose/ui/unit/e;

    .line 28
    iget-object v1, p0, Landroidx/compose/ui/draw/k$b;->g:Landroidx/compose/ui/unit/x;

    .line 30
    invoke-interface {p1, v0}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 33
    invoke-interface {p1, v1}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 41
    move-result-object p1

    .line 42
    iget-object v1, p0, Landroidx/compose/ui/draw/k$b;->f:Landroidx/compose/ui/unit/e;

    .line 44
    iget-object v2, p0, Landroidx/compose/ui/draw/k$b;->g:Landroidx/compose/ui/unit/x;

    .line 46
    invoke-interface {p1, v1}, Landroidx/compose/ui/graphics/drawscope/d;->f(Landroidx/compose/ui/unit/e;)V

    .line 49
    invoke-interface {p1, v2}, Landroidx/compose/ui/graphics/drawscope/d;->d(Landroidx/compose/ui/unit/x;)V

    .line 52
    throw v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/f;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/draw/k$b;->d(Landroidx/compose/ui/graphics/drawscope/f;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
