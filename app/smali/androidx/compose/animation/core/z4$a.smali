.class public final Landroidx/compose/animation/core/z4$a;
.super Ljava/lang/Object;
.source "VectorizedAnimationSpec.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/animation/core/z4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static a(Landroidx/compose/animation/core/z4;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J
    .locals 0
    .param p0    # Landroidx/compose/animation/core/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Landroidx/compose/animation/core/v;",
            ">(",
            "Landroidx/compose/animation/core/z4<",
            "TV;>;TV;TV;TV;)J"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/animation/core/z4;->j(Landroidx/compose/animation/core/z4;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static b(Landroidx/compose/animation/core/z4;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;
    .locals 0
    .param p0    # Landroidx/compose/animation/core/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Landroidx/compose/animation/core/v;",
            ">(",
            "Landroidx/compose/animation/core/z4<",
            "TV;>;TV;TV;TV;)TV;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/animation/core/z4;->h(Landroidx/compose/animation/core/z4;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Landroidx/compose/animation/core/z4;)Z
    .locals 0
    .param p0    # Landroidx/compose/animation/core/z4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Landroidx/compose/animation/core/v;",
            ">(",
            "Landroidx/compose/animation/core/z4<",
            "TV;>;)Z"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    const/4 p0, 0x0

    .line 5
    return p0
.end method
