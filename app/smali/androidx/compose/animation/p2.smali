.class public final Landroidx/compose/animation/p2;
.super Ljava/lang/Object;
.source "SkipToLookaheadSizeNode.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u001a)\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\"\u001a\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/animation/q1;",
        "scaleToBounds",
        "Lkotlin/Function0;",
        "",
        "isEnabled",
        "b",
        "(Landroidx/compose/ui/g0;Landroidx/compose/animation/q1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
        "a",
        "Lkotlin/jvm/functions/Function0;",
        "DefaultEnabled",
        "animation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/p2$a;->b:Landroidx/compose/animation/p2$a;

    .line 3
    sput-object v0, Landroidx/compose/animation/p2;->a:Lkotlin/jvm/functions/Function0;

    .line 5
    return-void
.end method

.method public static final synthetic a()Lkotlin/jvm/functions/Function0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/p2;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public static final b(Landroidx/compose/ui/g0;Landroidx/compose/animation/q1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 2
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/q1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/q1;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/animation/q1;->b()Landroidx/compose/ui/layout/n;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/ui/layout/n;->a:Landroidx/compose/ui/layout/n$a;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/layout/n$a;->a()Landroidx/compose/ui/layout/n;

    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 19
    new-instance v1, Landroidx/compose/animation/p2$b;

    .line 21
    invoke-direct {v1, p2}, Landroidx/compose/animation/p2$b;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 24
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/i3;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 31
    :goto_0
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 34
    move-result-object p0

    .line 35
    new-instance v0, Landroidx/compose/animation/n2;

    .line 37
    invoke-direct {v0, p1, p2}, Landroidx/compose/animation/n2;-><init>(Landroidx/compose/animation/q1;Lkotlin/jvm/functions/Function0;)V

    .line 40
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method
