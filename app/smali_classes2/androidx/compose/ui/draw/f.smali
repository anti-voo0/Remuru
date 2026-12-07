.class public final Landroidx/compose/ui/draw/f;
.super Ljava/lang/Object;
.source "Blur.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBlur.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Blur.kt\nandroidx/compose/ui/draw/BlurKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,148:1\n118#2:149\n*S KotlinDebug\n*F\n+ 1 Blur.kt\nandroidx/compose/ui/draw/BlurKt\n*L\n107#1:149\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a-\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a%\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/unit/i;",
        "radiusX",
        "radiusY",
        "Landroidx/compose/ui/draw/g;",
        "edgeTreatment",
        "a",
        "(Landroidx/compose/ui/g0;FFLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;",
        "radius",
        "c",
        "(Landroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBlur.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Blur.kt\nandroidx/compose/ui/draw/BlurKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,148:1\n118#2:149\n*S KotlinDebug\n*F\n+ 1 Blur.kt\nandroidx/compose/ui/draw/BlurKt\n*L\n107#1:149\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/g0;FFLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;
    .locals 8
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p3, :cond_0

    .line 4
    sget-object v1, Landroidx/compose/ui/graphics/q5;->b:Landroidx/compose/ui/graphics/q5$a;

    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Landroidx/compose/ui/graphics/q5;->a()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    move v7, v2

    .line 15
    :goto_0
    move v5, v1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    sget-object v1, Landroidx/compose/ui/graphics/q5;->b:Landroidx/compose/ui/graphics/q5$a;

    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/ui/graphics/q5;->b()I

    .line 25
    move-result v1

    .line 26
    move v7, v0

    .line 27
    goto :goto_0

    .line 28
    :goto_1
    int-to-float v0, v0

    .line 29
    invoke-static {p1, v0}, Landroidx/compose/ui/unit/i;->f(FF)I

    .line 32
    move-result v1

    .line 33
    if-lez v1, :cond_1

    .line 35
    invoke-static {p2, v0}, Landroidx/compose/ui/unit/i;->f(FF)I

    .line 38
    move-result v0

    .line 39
    if-gtz v0, :cond_2

    .line 41
    :cond_1
    if-eqz v7, :cond_3

    .line 43
    :cond_2
    new-instance v2, Landroidx/compose/ui/draw/f$a;

    .line 45
    move v3, p1

    .line 46
    move v4, p2

    .line 47
    move-object v6, p3

    .line 48
    invoke-direct/range {v2 .. v7}, Landroidx/compose/ui/draw/f$a;-><init>(FFILandroidx/compose/ui/graphics/j5;Z)V

    .line 51
    invoke-static {p0, v2}, Landroidx/compose/ui/graphics/i3;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 54
    move-result-object p0

    .line 55
    :cond_3
    return-object p0
.end method

.method public static b(Landroidx/compose/ui/g0;FFLandroidx/compose/ui/draw/g;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object p3, Landroidx/compose/ui/draw/g;->b:Landroidx/compose/ui/draw/g$a;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/draw/g;->a()Landroidx/compose/ui/graphics/j5;

    .line 13
    move-result-object p3

    .line 14
    invoke-static {p3}, Landroidx/compose/ui/draw/g;->c(Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/draw/g;

    .line 17
    move-result-object p3

    .line 18
    :cond_0
    invoke-virtual {p3}, Landroidx/compose/ui/draw/g;->j()Landroidx/compose/ui/graphics/j5;

    .line 21
    move-result-object p3

    .line 22
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/draw/f;->a(Landroidx/compose/ui/g0;FFLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;
    .locals 0
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p1, p2}, Landroidx/compose/ui/draw/f;->a(Landroidx/compose/ui/g0;FFLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d(Landroidx/compose/ui/g0;FLandroidx/compose/ui/draw/g;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p2, Landroidx/compose/ui/draw/g;->b:Landroidx/compose/ui/draw/g$a;

    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/draw/g;->a()Landroidx/compose/ui/graphics/j5;

    .line 13
    move-result-object p2

    .line 14
    invoke-static {p2}, Landroidx/compose/ui/draw/g;->c(Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/draw/g;

    .line 17
    move-result-object p2

    .line 18
    :cond_0
    invoke-virtual {p2}, Landroidx/compose/ui/draw/g;->j()Landroidx/compose/ui/graphics/j5;

    .line 21
    move-result-object p2

    .line 22
    invoke-static {p0, p1, p1, p2}, Landroidx/compose/ui/draw/f;->a(Landroidx/compose/ui/g0;FFLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method
