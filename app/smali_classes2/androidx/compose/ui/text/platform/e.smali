.class public final Landroidx/compose/ui/text/platform/e;
.super Ljava/lang/Object;
.source "AndroidMultiParagraphDraw.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidMultiParagraphDraw.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidMultiParagraphDraw.android.kt\nandroidx/compose/ui/text/platform/AndroidMultiParagraphDraw_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,95:1\n35#2,5:96\n35#2,5:105\n35#2,5:110\n33#3:101\n53#4,3:102\n*S KotlinDebug\n*F\n+ 1 AndroidMultiParagraphDraw.android.kt\nandroidx/compose/ui/text/platform/AndroidMultiParagraphDraw_androidKt\n*L\n53#1:96,5\n60#1:105,5\n90#1:110,5\n57#1:101\n57#1:102,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u001a[\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001aQ\u0010\u0012\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00072\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/ui/text/g0;",
        "Landroidx/compose/ui/graphics/z1;",
        "canvas",
        "Landroidx/compose/ui/graphics/x1;",
        "brush",
        "",
        "alpha",
        "Landroidx/compose/ui/graphics/h5;",
        "shadow",
        "Landroidx/compose/ui/text/style/n;",
        "decoration",
        "Landroidx/compose/ui/graphics/drawscope/i;",
        "drawStyle",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "",
        "a",
        "(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V",
        "c",
        "ui-text"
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
        "SMAP\nAndroidMultiParagraphDraw.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidMultiParagraphDraw.android.kt\nandroidx/compose/ui/text/platform/AndroidMultiParagraphDraw_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,95:1\n35#2,5:96\n35#2,5:105\n35#2,5:110\n33#3:101\n53#4,3:102\n*S KotlinDebug\n*F\n+ 1 AndroidMultiParagraphDraw.android.kt\nandroidx/compose/ui/text/platform/AndroidMultiParagraphDraw_androidKt\n*L\n53#1:96,5\n60#1:105,5\n90#1:110,5\n57#1:101\n57#1:102,3\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V
    .locals 14
    .param p0    # Landroidx/compose/ui/text/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/z1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/h5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/style/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 6
    invoke-virtual {p0}, Landroidx/compose/ui/text/g0;->G()Ljava/util/List;

    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x1

    .line 15
    if-gt v1, v2, :cond_0

    .line 17
    invoke-static/range {p0 .. p7}, Landroidx/compose/ui/text/platform/e;->c(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V

    .line 20
    goto/16 :goto_2

    .line 22
    :cond_0
    instance-of v1, v0, Landroidx/compose/ui/graphics/l5;

    .line 24
    if-eqz v1, :cond_1

    .line 26
    invoke-static/range {p0 .. p7}, Landroidx/compose/ui/text/platform/e;->c(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V

    .line 29
    goto/16 :goto_2

    .line 31
    :cond_1
    instance-of v1, v0, Landroidx/compose/ui/graphics/f5;

    .line 33
    if-eqz v1, :cond_4

    .line 35
    invoke-virtual {p0}, Landroidx/compose/ui/text/g0;->G()Ljava/util/List;

    .line 38
    move-result-object v1

    .line 39
    move-object v2, v1

    .line 40
    check-cast v2, Ljava/util/Collection;

    .line 42
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 45
    move-result v2

    .line 46
    const/4 v3, 0x0

    .line 47
    const/4 v4, 0x0

    .line 48
    move v5, v3

    .line 49
    move v6, v4

    .line 50
    move v7, v6

    .line 51
    :goto_0
    if-ge v5, v2, :cond_2

    .line 53
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    move-result-object v8

    .line 57
    check-cast v8, Landroidx/compose/ui/text/p0;

    .line 59
    invoke-virtual {v8}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 62
    move-result-object v9

    .line 63
    invoke-interface {v9}, Landroidx/compose/ui/text/o0;->getHeight()F

    .line 66
    move-result v9

    .line 67
    add-float/2addr v7, v9

    .line 68
    invoke-virtual {v8}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 71
    move-result-object v8

    .line 72
    invoke-interface {v8}, Landroidx/compose/ui/text/o0;->getWidth()F

    .line 75
    move-result v8

    .line 76
    invoke-static {v6, v8}, Ljava/lang/Math;->max(FF)F

    .line 79
    move-result v6

    .line 80
    add-int/lit8 v5, v5, 0x1

    .line 82
    goto :goto_0

    .line 83
    :cond_2
    check-cast v0, Landroidx/compose/ui/graphics/f5;

    .line 85
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 88
    move-result v1

    .line 89
    int-to-long v1, v1

    .line 90
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 93
    move-result v5

    .line 94
    int-to-long v5, v5

    .line 95
    const/16 v7, 0x20

    .line 97
    shl-long/2addr v1, v7

    .line 98
    const-wide v7, 0xffffffffL

    .line 103
    and-long/2addr v5, v7

    .line 104
    or-long/2addr v1, v5

    .line 105
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/graphics/f5;->d(J)Landroid/graphics/Shader;

    .line 108
    move-result-object v0

    .line 109
    new-instance v1, Landroid/graphics/Matrix;

    .line 111
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 114
    invoke-virtual {v0, v1}, Landroid/graphics/Shader;->getLocalMatrix(Landroid/graphics/Matrix;)Z

    .line 117
    invoke-virtual {p0}, Landroidx/compose/ui/text/g0;->G()Ljava/util/List;

    .line 120
    move-result-object p0

    .line 121
    move-object v2, p0

    .line 122
    check-cast v2, Ljava/util/Collection;

    .line 124
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 127
    move-result v2

    .line 128
    :goto_1
    if-ge v3, v2, :cond_3

    .line 130
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 133
    move-result-object v5

    .line 134
    check-cast v5, Landroidx/compose/ui/text/p0;

    .line 136
    invoke-virtual {v5}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 139
    move-result-object v6

    .line 140
    invoke-static {v0}, Landroidx/compose/ui/graphics/y1;->a(Landroid/graphics/Shader;)Landroidx/compose/ui/graphics/f5;

    .line 143
    move-result-object v8

    .line 144
    move-object v7, p1

    .line 145
    move/from16 v9, p3

    .line 147
    move-object/from16 v10, p4

    .line 149
    move-object/from16 v11, p5

    .line 151
    move-object/from16 v12, p6

    .line 153
    move/from16 v13, p7

    .line 155
    invoke-interface/range {v6 .. v13}, Landroidx/compose/ui/text/o0;->D(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V

    .line 158
    invoke-virtual {v5}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 161
    move-result-object v6

    .line 162
    invoke-interface {v6}, Landroidx/compose/ui/text/o0;->getHeight()F

    .line 165
    move-result v6

    .line 166
    invoke-interface {p1, v4, v6}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 169
    invoke-virtual {v5}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 172
    move-result-object v5

    .line 173
    invoke-interface {v5}, Landroidx/compose/ui/text/o0;->getHeight()F

    .line 176
    move-result v5

    .line 177
    neg-float v5, v5

    .line 178
    invoke-virtual {v1, v4, v5}, Landroid/graphics/Matrix;->setTranslate(FF)V

    .line 181
    invoke-virtual {v0, v1}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 184
    add-int/lit8 v3, v3, 0x1

    .line 186
    goto :goto_1

    .line 187
    :cond_3
    :goto_2
    invoke-interface {p1}, Landroidx/compose/ui/graphics/z1;->x()V

    .line 190
    return-void

    .line 191
    :cond_4
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 193
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 196
    throw p0
.end method

.method public static b(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V
    .locals 8

    .prologue
    .line 1
    and-int/lit8 v0, p8, 0x4

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/high16 p3, 0x7fc00000    # Float.NaN

    .line 7
    :cond_0
    move v3, p3

    .line 8
    and-int/lit8 p3, p8, 0x8

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p3, :cond_1

    .line 13
    move-object v4, v0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move-object v4, p4

    .line 16
    :goto_0
    and-int/lit8 p3, p8, 0x10

    .line 18
    if-eqz p3, :cond_2

    .line 20
    move-object v5, v0

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    move-object v5, p5

    .line 23
    :goto_1
    and-int/lit8 p3, p8, 0x20

    .line 25
    if-eqz p3, :cond_3

    .line 27
    move-object v6, v0

    .line 28
    goto :goto_2

    .line 29
    :cond_3
    move-object v6, p6

    .line 30
    :goto_2
    and-int/lit8 p3, p8, 0x40

    .line 32
    if-eqz p3, :cond_4

    .line 34
    sget-object p3, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 36
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 42
    move-result p3

    .line 43
    move v7, p3

    .line 44
    :goto_3
    move-object v0, p0

    .line 45
    move-object v1, p1

    .line 46
    move-object v2, p2

    .line 47
    goto :goto_4

    .line 48
    :cond_4
    move v7, p7

    .line 49
    goto :goto_3

    .line 50
    :goto_4
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/text/platform/e;->a(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V

    .line 53
    return-void
.end method

.method private static final c(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V
    .locals 11

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/text/g0;->G()Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Ljava/util/Collection;

    .line 8
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    :goto_0
    if-ge v1, v0, :cond_0

    .line 15
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroidx/compose/ui/text/p0;

    .line 21
    invoke-virtual {v2}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 24
    move-result-object v3

    .line 25
    move-object v4, p1

    .line 26
    move-object v5, p2

    .line 27
    move v6, p3

    .line 28
    move-object v7, p4

    .line 29
    move-object/from16 v8, p5

    .line 31
    move-object/from16 v9, p6

    .line 33
    move/from16 v10, p7

    .line 35
    invoke-interface/range {v3 .. v10}, Landroidx/compose/ui/text/o0;->D(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V

    .line 38
    invoke-virtual {v2}, Landroidx/compose/ui/text/p0;->n()Landroidx/compose/ui/text/o0;

    .line 41
    move-result-object v2

    .line 42
    invoke-interface {v2}, Landroidx/compose/ui/text/o0;->getHeight()F

    .line 45
    move-result v2

    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-interface {p1, v3, v2}, Landroidx/compose/ui/graphics/z1;->c(FF)V

    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    return-void
.end method
