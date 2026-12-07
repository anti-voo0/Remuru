.class final Landroidx/compose/ui/node/u0$d;
.super Lkotlin/jvm/internal/Lambda;
.source "LookaheadDelegate.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/node/u0;->S1(Landroidx/compose/ui/node/e2;JJ)V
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
.field final synthetic b:Landroidx/compose/ui/node/u0;

.field final synthetic c:J

.field final synthetic d:J

.field final synthetic e:Landroidx/compose/ui/node/e2;


# direct methods
.method constructor <init>(Landroidx/compose/ui/node/u0;JJLandroidx/compose/ui/node/e2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/node/u0$d;->b:Landroidx/compose/ui/node/u0;

    .line 3
    iput-wide p2, p0, Landroidx/compose/ui/node/u0$d;->c:J

    .line 5
    iput-wide p4, p0, Landroidx/compose/ui/node/u0$d;->d:J

    .line 7
    iput-object p6, p0, Landroidx/compose/ui/node/u0$d;->e:Landroidx/compose/ui/node/e2;

    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/node/u0$d;->b:Landroidx/compose/ui/node/u0;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/node/u0;->N1(Landroidx/compose/ui/node/u0;)Landroidx/compose/ui/node/u0$c;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroidx/compose/ui/node/u0$c;->w(Z)V

    .line 11
    iget-object v0, p0, Landroidx/compose/ui/node/u0$d;->b:Landroidx/compose/ui/node/u0;

    .line 13
    invoke-static {v0}, Landroidx/compose/ui/node/u0;->N1(Landroidx/compose/ui/node/u0;)Landroidx/compose/ui/node/u0$c;

    .line 16
    move-result-object v0

    .line 17
    iget-wide v1, p0, Landroidx/compose/ui/node/u0$d;->c:J

    .line 19
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/node/u0$c;->z(J)V

    .line 22
    iget-object v0, p0, Landroidx/compose/ui/node/u0$d;->b:Landroidx/compose/ui/node/u0;

    .line 24
    invoke-static {v0}, Landroidx/compose/ui/node/u0;->N1(Landroidx/compose/ui/node/u0;)Landroidx/compose/ui/node/u0$c;

    .line 27
    move-result-object v0

    .line 28
    iget-wide v1, p0, Landroidx/compose/ui/node/u0$d;->d:J

    .line 30
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/node/u0$c;->G(J)V

    .line 33
    iget-object v0, p0, Landroidx/compose/ui/node/u0$d;->e:Landroidx/compose/ui/node/e2;

    .line 35
    invoke-virtual {v0}, Landroidx/compose/ui/node/e2;->b()Landroidx/compose/ui/layout/g1;

    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v0}, Landroidx/compose/ui/layout/g1;->x()Lkotlin/jvm/functions/Function1;

    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_0

    .line 45
    iget-object v1, p0, Landroidx/compose/ui/node/u0$d;->b:Landroidx/compose/ui/node/u0;

    .line 47
    invoke-static {v1}, Landroidx/compose/ui/node/u0;->N1(Landroidx/compose/ui/node/u0;)Landroidx/compose/ui/node/u0$c;

    .line 50
    move-result-object v1

    .line 51
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/node/u0$d;->d()V

    .line 4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object v0
.end method
