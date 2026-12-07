.class public final Landroidx/compose/foundation/text/modifiers/o0;
.super Ljava/lang/Object;
.source "TextStyleProviderNode.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a#\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Landroidx/compose/ui/node/j;",
        "Landroidx/compose/foundation/text/modifiers/u;",
        "phase",
        "Landroidx/compose/ui/text/v4;",
        "fallback",
        "b",
        "(Landroidx/compose/ui/node/j;ILandroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic a(Lkotlin/jvm/internal/Ref$ObjectRef;ILandroidx/compose/ui/text/v4;Landroidx/compose/ui/node/r2;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/modifiers/o0;->c(Lkotlin/jvm/internal/Ref$ObjectRef;ILandroidx/compose/ui/text/v4;Landroidx/compose/ui/node/r2;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final b(Landroidx/compose/ui/node/j;ILandroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;
    .locals 2
    .param p0    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 6
    iput-object p2, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 8
    new-instance v1, Landroidx/compose/foundation/text/modifiers/n0;

    .line 10
    invoke-direct {v1, v0, p1, p2}, Landroidx/compose/foundation/text/modifiers/n0;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;ILandroidx/compose/ui/text/v4;)V

    .line 13
    const-string p1, "StyleOuterNode"

    .line 15
    invoke-static {p0, p1, v1}, Landroidx/compose/ui/node/s2;->c(Landroidx/compose/ui/node/j;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 18
    iget-object p0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 20
    check-cast p0, Landroidx/compose/ui/text/v4;

    .line 22
    return-object p0
.end method

.method private static final c(Lkotlin/jvm/internal/Ref$ObjectRef;ILandroidx/compose/ui/text/v4;Landroidx/compose/ui/node/r2;)Z
    .locals 1

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/style/z;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p3, Landroidx/compose/foundation/style/z;

    .line 7
    invoke-virtual {p3, p1, p2}, Landroidx/compose/foundation/style/z;->j6(ILandroidx/compose/ui/text/v4;)Landroidx/compose/ui/text/v4;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 13
    const/4 p0, 0x0

    .line 14
    return p0

    .line 15
    :cond_0
    const/4 p0, 0x1

    .line 16
    return p0
.end method
