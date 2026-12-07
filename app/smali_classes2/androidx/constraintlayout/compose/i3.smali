.class public final Landroidx/constraintlayout/compose/i3;
.super Ljava/lang/Object;
.source "TransitionScope.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a<\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00002\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "",
        "from",
        "to",
        "Lkotlin/Function1;",
        "Landroidx/constraintlayout/compose/h3;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "Landroidx/constraintlayout/compose/d3;",
        "a",
        "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/d3;",
        "constraintlayout-compose_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/d3;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/constraintlayout/compose/s0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/constraintlayout/compose/h3;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/constraintlayout/compose/d3;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/h3;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/constraintlayout/compose/h3;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    new-instance p0, Landroidx/constraintlayout/compose/f3;

    .line 11
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/h3;->g()Landroidx/constraintlayout/core/parser/h;

    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p0, p1}, Landroidx/constraintlayout/compose/f3;-><init>(Landroidx/constraintlayout/core/parser/h;)V

    .line 18
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/constraintlayout/compose/d3;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const-string p0, "start"

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 9
    if-eqz p3, :cond_1

    .line 11
    const-string p1, "end"

    .line 13
    :cond_1
    invoke-static {p0, p1, p2}, Landroidx/constraintlayout/compose/i3;->a(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/d3;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
