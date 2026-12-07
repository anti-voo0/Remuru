.class final Landroidx/compose/animation/i$f$a$a;
.super Lkotlin/jvm/internal/Lambda;
.source "AnimatedContent.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/i$f$a;->d(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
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
.field final synthetic b:Landroidx/compose/ui/layout/t2;

.field final synthetic c:Landroidx/compose/animation/f0;


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/animation/f0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/i$f$a$a;->b:Landroidx/compose/ui/layout/t2;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/i$f$a$a;->c:Landroidx/compose/animation/f0;

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/t2$a;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/i$f$a$a;->b:Landroidx/compose/ui/layout/t2;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/i$f$a$a;->c:Landroidx/compose/animation/f0;

    .line 5
    invoke-virtual {v1}, Landroidx/compose/animation/f0;->d()F

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {p1, v0, v2, v2, v1}, Landroidx/compose/ui/layout/t2$a;->O(Landroidx/compose/ui/layout/t2;IIF)V

    .line 13
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/i$f$a$a;->d(Landroidx/compose/ui/layout/t2$a;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
