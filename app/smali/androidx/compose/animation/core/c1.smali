.class public final Landroidx/compose/animation/core/c1;
.super Ljava/lang/Object;
.source "FloatDecayAnimationSpec.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a1\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/animation/core/b1;",
        "",
        "startValue",
        "startVelocity",
        "Landroidx/compose/animation/core/g;",
        "Landroidx/compose/animation/core/r;",
        "a",
        "(Landroidx/compose/animation/core/b1;FF)Landroidx/compose/animation/core/g;",
        "F",
        "ExponentialDecayFriction",
        "animation-core"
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
.field private static final a:F = -4.2f


# direct methods
.method public static final a(Landroidx/compose/animation/core/b1;FF)Landroidx/compose/animation/core/g;
    .locals 0
    .param p0    # Landroidx/compose/animation/core/b1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/b1;",
            "FF)",
            "Landroidx/compose/animation/core/g<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/animation/core/k;->c(Landroidx/compose/animation/core/b1;FF)Landroidx/compose/animation/core/f0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Landroidx/compose/animation/core/b1;FFILjava/lang/Object;)Landroidx/compose/animation/core/g;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/animation/core/k;->c(Landroidx/compose/animation/core/b1;FF)Landroidx/compose/animation/core/f0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
