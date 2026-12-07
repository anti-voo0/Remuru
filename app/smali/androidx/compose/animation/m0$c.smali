.class final Landroidx/compose/animation/m0$c;
.super Lkotlin/jvm/internal/Lambda;
.source "EnterExitTransition.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/m0;->i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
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

.field final synthetic c:J

.field final synthetic d:J

.field final synthetic e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/t2;JJLkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/t2;",
            "JJ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/m0$c;->b:Landroidx/compose/ui/layout/t2;

    .line 3
    iput-wide p2, p0, Landroidx/compose/animation/m0$c;->c:J

    .line 5
    iput-wide p4, p0, Landroidx/compose/animation/m0$c;->d:J

    .line 7
    iput-object p6, p0, Landroidx/compose/animation/m0$c;->e:Lkotlin/jvm/functions/Function1;

    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/t2$a;)V
    .locals 9

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/animation/m0$c;->b:Landroidx/compose/ui/layout/t2;

    .line 3
    iget-wide v2, p0, Landroidx/compose/animation/m0$c;->c:J

    .line 5
    const/16 v0, 0x20

    .line 7
    shr-long v4, v2, v0

    .line 9
    long-to-int v4, v4

    .line 10
    iget-wide v5, p0, Landroidx/compose/animation/m0$c;->d:J

    .line 12
    shr-long v7, v5, v0

    .line 14
    long-to-int v0, v7

    .line 15
    add-int/2addr v4, v0

    .line 16
    const-wide v7, 0xffffffffL

    .line 21
    and-long/2addr v2, v7

    .line 22
    long-to-int v0, v2

    .line 23
    and-long v2, v5, v7

    .line 25
    long-to-int v2, v2

    .line 26
    add-int v3, v0, v2

    .line 28
    move v2, v4

    .line 29
    const/4 v4, 0x0

    .line 30
    iget-object v5, p0, Landroidx/compose/animation/m0$c;->e:Lkotlin/jvm/functions/Function1;

    .line 32
    move-object v0, p1

    .line 33
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/ui/layout/t2$a;->C0(Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;)V

    .line 36
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/m0$c;->d(Landroidx/compose/ui/layout/t2$a;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
