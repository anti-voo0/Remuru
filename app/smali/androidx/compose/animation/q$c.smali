.class final Landroidx/compose/animation/q$c;
.super Lkotlin/jvm/internal/Lambda;
.source "AnimatedVisibility.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/q;->d(Landroidx/compose/ui/g0;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Landroidx/compose/ui/g0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "d",
        "(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/animation/q;

.field final synthetic c:Landroidx/compose/animation/n0;

.field final synthetic d:Landroidx/compose/animation/p0;

.field final synthetic e:Ljava/lang/String;


# direct methods
.method constructor <init>(Landroidx/compose/animation/q;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/q$c;->b:Landroidx/compose/animation/q;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/q$c;->c:Landroidx/compose/animation/n0;

    .line 5
    iput-object p3, p0, Landroidx/compose/animation/q$c;->d:Landroidx/compose/animation/p0;

    .line 7
    iput-object p4, p0, Landroidx/compose/animation/q$c;->e:Ljava/lang/String;

    .line 9
    const/4 p1, 0x3

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 9
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x9427
        key = 0x6dade1af
        startOffset = 0x93cf
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const v0, 0x6dade1af

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.animation.AnimatedVisibilityScope.animateEnterExit.<anonymous> (AnimatedVisibility.kt:655)"

    .line 16
    invoke-static {v0, p3, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    iget-object p3, p0, Landroidx/compose/animation/q$c;->b:Landroidx/compose/animation/q;

    .line 21
    invoke-interface {p3}, Landroidx/compose/animation/q;->b()Landroidx/compose/animation/core/n3;

    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Landroidx/compose/animation/q$c;->c:Landroidx/compose/animation/n0;

    .line 27
    iget-object v2, p0, Landroidx/compose/animation/q$c;->d:Landroidx/compose/animation/p0;

    .line 29
    iget-object v5, p0, Landroidx/compose/animation/q$c;->e:Ljava/lang/String;

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    const/16 v8, 0xc

    .line 36
    move-object v6, p2

    .line 37
    invoke-static/range {v0 .. v8}, Landroidx/compose/animation/l0;->h(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;ZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/ui/g0;

    .line 40
    move-result-object p2

    .line 41
    invoke-interface {p1, p2}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 44
    move-result-object p1

    .line 45
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 48
    move-result p2

    .line 49
    if-eqz p2, :cond_1

    .line 51
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 54
    :cond_1
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 57
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/g0;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/animation/q$c;->d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
