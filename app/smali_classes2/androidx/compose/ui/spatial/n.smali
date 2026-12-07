.class public final Landroidx/compose/ui/spatial/n;
.super Ljava/lang/Object;
.source "ThrottledCallbacks.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nThrottledCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacksKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,535:1\n83#2:536\n159#3:537\n32#3:546\n30#4:538\n53#5,3:539\n85#5:543\n90#5:545\n80#5:547\n54#6:542\n59#6:544\n*S KotlinDebug\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacksKt\n*L\n499#1:536\n509#1:537\n517#1:546\n509#1:538\n509#1:539,3\n517#1:543\n517#1:545\n517#1:547\n517#1:542\n517#1:544\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001aK\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00022\u0008\u0010\n\u001a\u0004\u0018\u00010\tH\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/compose/ui/node/j;",
        "node",
        "",
        "topLeft",
        "bottomRight",
        "Landroidx/compose/ui/unit/r;",
        "windowOffset",
        "screenOffset",
        "windowSize",
        "Landroidx/compose/ui/graphics/v3;",
        "viewToWindowMatrix",
        "Landroidx/compose/ui/spatial/l;",
        "a",
        "(Landroidx/compose/ui/node/j;JJJJJ[F)Landroidx/compose/ui/spatial/l;",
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
        "SMAP\nThrottledCallbacks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacksKt\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,535:1\n83#2:536\n159#3:537\n32#3:546\n30#4:538\n53#5,3:539\n85#5:543\n90#5:545\n80#5:547\n54#6:542\n59#6:544\n*S KotlinDebug\n*F\n+ 1 ThrottledCallbacks.kt\nandroidx/compose/ui/spatial/ThrottledCallbacksKt\n*L\n499#1:536\n509#1:537\n517#1:546\n509#1:538\n509#1:539,3\n517#1:543\n517#1:545\n517#1:547\n517#1:542\n517#1:544\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/node/j;JJJJJ[F)Landroidx/compose/ui/spatial/l;
    .locals 17
    .param p0    # Landroidx/compose/ui/node/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # [F
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    move-object/from16 v13, p0

    .line 4
    invoke-static {v13, v0}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 7
    move-result-object v0

    .line 8
    invoke-static {v13}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->b0()Z

    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_0

    .line 18
    const/4 v0, 0x0

    .line 19
    return-object v0

    .line 20
    :cond_0
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 23
    move-result-object v2

    .line 24
    if-eq v2, v0, :cond_1

    .line 26
    const/16 v2, 0x20

    .line 28
    shr-long v3, p1, v2

    .line 30
    long-to-int v3, v3

    .line 31
    int-to-float v3, v3

    .line 32
    const-wide v4, 0xffffffffL

    .line 37
    and-long v6, p1, v4

    .line 39
    long-to-int v6, v6

    .line 40
    int-to-float v6, v6

    .line 41
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 44
    move-result v3

    .line 45
    int-to-long v7, v3

    .line 46
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 49
    move-result v3

    .line 50
    int-to-long v9, v3

    .line 51
    shl-long v6, v7, v2

    .line 53
    and-long v8, v9, v4

    .line 55
    or-long/2addr v6, v8

    .line 56
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->X()Landroidx/compose/ui/layout/j0;

    .line 59
    move-result-object v3

    .line 60
    invoke-interface {v3}, Landroidx/compose/ui/layout/j0;->b()J

    .line 63
    move-result-wide v8

    .line 64
    invoke-virtual {v1}, Landroidx/compose/ui/node/l0;->H0()Landroidx/compose/ui/node/m1;

    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v1}, Landroidx/compose/ui/node/m1;->X()Landroidx/compose/ui/layout/j0;

    .line 71
    move-result-object v1

    .line 72
    invoke-interface {v1, v0, v6, v7}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 75
    move-result-wide v0

    .line 76
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/s;->g(J)J

    .line 79
    move-result-wide v0

    .line 80
    move-wide v15, v0

    .line 81
    move v0, v2

    .line 82
    move-wide v2, v15

    .line 83
    new-instance v1, Landroidx/compose/ui/spatial/l;

    .line 85
    shr-long v6, v2, v0

    .line 87
    long-to-int v6, v6

    .line 88
    shr-long v10, v8, v0

    .line 90
    long-to-int v7, v10

    .line 91
    add-int/2addr v6, v7

    .line 92
    and-long v10, v2, v4

    .line 94
    long-to-int v7, v10

    .line 95
    and-long/2addr v8, v4

    .line 96
    long-to-int v8, v8

    .line 97
    add-int/2addr v7, v8

    .line 98
    int-to-long v8, v6

    .line 99
    shl-long/2addr v8, v0

    .line 100
    int-to-long v6, v7

    .line 101
    and-long/2addr v4, v6

    .line 102
    or-long/2addr v4, v8

    .line 103
    const/4 v14, 0x0

    .line 104
    move-wide/from16 v6, p5

    .line 106
    move-wide/from16 v8, p7

    .line 108
    move-wide/from16 v10, p9

    .line 110
    move-object/from16 v12, p11

    .line 112
    invoke-direct/range {v1 .. v14}, Landroidx/compose/ui/spatial/l;-><init>(JJJJJ[FLandroidx/compose/ui/node/j;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 115
    return-object v1

    .line 116
    :cond_1
    new-instance v1, Landroidx/compose/ui/spatial/l;

    .line 118
    const/4 v14, 0x0

    .line 119
    move-object/from16 v13, p0

    .line 121
    move-wide/from16 v2, p1

    .line 123
    move-wide/from16 v4, p3

    .line 125
    move-wide/from16 v6, p5

    .line 127
    move-wide/from16 v8, p7

    .line 129
    move-wide/from16 v10, p9

    .line 131
    move-object/from16 v12, p11

    .line 133
    invoke-direct/range {v1 .. v14}, Landroidx/compose/ui/spatial/l;-><init>(JJJJJ[FLandroidx/compose/ui/node/j;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 136
    return-object v1
.end method
