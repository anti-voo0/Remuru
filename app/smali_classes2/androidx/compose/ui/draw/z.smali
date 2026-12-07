.class public final Landroidx/compose/ui/draw/z;
.super Ljava/lang/Object;
.source "PainterModifier.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001aM\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/graphics/painter/e;",
        "painter",
        "",
        "sizeToIntrinsics",
        "Landroidx/compose/ui/e;",
        "alignment",
        "Landroidx/compose/ui/layout/n;",
        "contentScale",
        "",
        "alpha",
        "Landroidx/compose/ui/graphics/i2;",
        "colorFilter",
        "a",
        "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/g0;",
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


# direct methods
.method public static final a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/g0;
    .locals 7
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/painter/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/layout/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/draw/y;

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move-object v3, p3

    .line 6
    move-object v4, p4

    .line 7
    move v5, p5

    .line 8
    move-object v6, p6

    .line 9
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/draw/y;-><init>(Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)V

    .line 12
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p8, p7, 0x2

    .line 3
    if-eqz p8, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    move v2, p2

    .line 7
    and-int/lit8 p2, p7, 0x4

    .line 9
    if-eqz p2, :cond_1

    .line 11
    sget-object p2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 13
    invoke-virtual {p2}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 16
    move-result-object p3

    .line 17
    :cond_1
    move-object v3, p3

    .line 18
    and-int/lit8 p2, p7, 0x8

    .line 20
    if-eqz p2, :cond_2

    .line 22
    sget-object p2, Landroidx/compose/ui/layout/n;->a:Landroidx/compose/ui/layout/n$a;

    .line 24
    invoke-virtual {p2}, Landroidx/compose/ui/layout/n$a;->k()Landroidx/compose/ui/layout/n;

    .line 27
    move-result-object p4

    .line 28
    :cond_2
    move-object v4, p4

    .line 29
    and-int/lit8 p2, p7, 0x10

    .line 31
    if-eqz p2, :cond_3

    .line 33
    const/high16 p5, 0x3f800000    # 1.0f

    .line 35
    :cond_3
    move v5, p5

    .line 36
    and-int/lit8 p2, p7, 0x20

    .line 38
    if-eqz p2, :cond_4

    .line 40
    const/4 p6, 0x0

    .line 41
    :cond_4
    move-object v0, p0

    .line 42
    move-object v1, p1

    .line 43
    move-object v6, p6

    .line 44
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/draw/z;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/painter/e;ZLandroidx/compose/ui/e;Landroidx/compose/ui/layout/n;FLandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/g0;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method
