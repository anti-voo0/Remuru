.class public final Landroidx/compose/ui/v;
.super Ljava/lang/Object;
.source "FrameRate.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0004\u001a\u001b\u0010\u0008\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\u0004\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "",
        "frameRate",
        "b",
        "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/t;",
        "frameRateCategory",
        "c",
        "a",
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
.method private static final a(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/u;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/ui/u;-><init>(F)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;
    .locals 26
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 360.0
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const v24, 0x7ffff

    .line 4
    const/16 v25, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v7, 0x0

    .line 12
    const/4 v8, 0x0

    .line 13
    const/4 v9, 0x0

    .line 14
    const/4 v10, 0x0

    .line 15
    const/4 v11, 0x0

    .line 16
    const-wide/16 v12, 0x0

    .line 18
    const/4 v14, 0x0

    .line 19
    const/4 v15, 0x0

    .line 20
    const/16 v16, 0x0

    .line 22
    const-wide/16 v17, 0x0

    .line 24
    const-wide/16 v19, 0x0

    .line 26
    const/16 v21, 0x0

    .line 28
    const/16 v22, 0x0

    .line 30
    const/16 v23, 0x0

    .line 32
    move-object/from16 v1, p0

    .line 34
    invoke-static/range {v1 .. v25}, Landroidx/compose/ui/graphics/i3;->i(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 37
    move-result-object v0

    .line 38
    move/from16 v1, p1

    .line 40
    invoke-static {v0, v1}, Landroidx/compose/ui/v;->a(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 43
    move-result-object v0

    .line 44
    return-object v0
.end method

.method public static final c(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;
    .locals 26
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const v24, 0x7ffff

    .line 4
    const/16 v25, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v7, 0x0

    .line 12
    const/4 v8, 0x0

    .line 13
    const/4 v9, 0x0

    .line 14
    const/4 v10, 0x0

    .line 15
    const/4 v11, 0x0

    .line 16
    const-wide/16 v12, 0x0

    .line 18
    const/4 v14, 0x0

    .line 19
    const/4 v15, 0x0

    .line 20
    const/16 v16, 0x0

    .line 22
    const-wide/16 v17, 0x0

    .line 24
    const-wide/16 v19, 0x0

    .line 26
    const/16 v21, 0x0

    .line 28
    const/16 v22, 0x0

    .line 30
    const/16 v23, 0x0

    .line 32
    move-object/from16 v1, p0

    .line 34
    invoke-static/range {v1 .. v25}, Landroidx/compose/ui/graphics/i3;->i(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 37
    move-result-object v0

    .line 38
    move/from16 v1, p1

    .line 40
    invoke-static {v0, v1}, Landroidx/compose/ui/v;->a(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 43
    move-result-object v0

    .line 44
    return-object v0
.end method
