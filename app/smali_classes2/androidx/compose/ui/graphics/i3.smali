.class public final Landroidx/compose/ui/graphics/i3;
.super Ljava/lang/Object;
.source "GraphicsLayerModifier.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0095\u0001\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00012\u0008\u0008\u0002\u0010\t\u001a\u00020\u00012\u0008\u0008\u0002\u0010\n\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a\u00a1\u0001\u0010\u0016\u001a\u00020\u0000*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00012\u0008\u0008\u0002\u0010\t\u001a\u00020\u00012\u0008\u0008\u0002\u0010\n\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a\u00b5\u0001\u0010\u001b\u001a\u00020\u0000*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00012\u0008\u0008\u0002\u0010\t\u001a\u00020\u00012\u0008\u0008\u0002\u0010\n\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0018H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a\u00bf\u0001\u0010\u001f\u001a\u00020\u0000*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00012\u0008\u0008\u0002\u0010\t\u001a\u00020\u00012\u0008\u0008\u0002\u0010\n\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001dH\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 \u001a\u00d5\u0001\u0010%\u001a\u00020\u0000*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00012\u0008\u0008\u0002\u0010\t\u001a\u00020\u00012\u0008\u0008\u0002\u0010\n\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00012\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00182\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u001d2\u0008\u0008\u0002\u0010\"\u001a\u00020!2\n\u0008\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0007\u00a2\u0006\u0004\u0008%\u0010&\u001a,\u0010,\u001a\u00020\u0000*\u00020\u00002\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0\'\u00a2\u0006\u0002\u0008*H\u0007\u00a2\u0006\u0004\u0008,\u0010-\u001a\u0013\u0010.\u001a\u00020\u0000*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008.\u0010/\"\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102\u00a8\u00064"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "",
        "scaleX",
        "scaleY",
        "alpha",
        "translationX",
        "translationY",
        "shadowElevation",
        "rotationX",
        "rotationY",
        "rotationZ",
        "cameraDistance",
        "Landroidx/compose/ui/graphics/s5;",
        "transformOrigin",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "",
        "clip",
        "l",
        "(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;Z)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/graphics/x4;",
        "renderEffect",
        "d",
        "(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/graphics/h2;",
        "ambientShadowColor",
        "spotShadowColor",
        "j",
        "(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJ)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/graphics/y2;",
        "compositingStrategy",
        "f",
        "(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJI)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "Landroidx/compose/ui/graphics/i2;",
        "colorFilter",
        "h",
        "(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/g0;",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/graphics/j3;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "c",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;",
        "n",
        "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/graphics/e5;",
        "a",
        "Landroidx/compose/ui/graphics/e5;",
        "reusableGraphicsLayerScope",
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


# static fields
.field private static a:Landroidx/compose/ui/graphics/e5;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static final synthetic a()Landroidx/compose/ui/graphics/e5;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/i3;->a:Landroidx/compose/ui/graphics/e5;

    .line 3
    return-object v0
.end method

.method public static final synthetic b(Landroidx/compose/ui/graphics/e5;)V
    .locals 0

    .prologue
    .line 1
    sput-object p0, Landroidx/compose/ui/graphics/i3;->a:Landroidx/compose/ui/graphics/e5;

    .line 3
    return-void
.end method

.method public static final c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/graphics/j3;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/u1;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/ui/graphics/u1;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final d(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;)Landroidx/compose/ui/g0;
    .locals 24
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Replace with graphicsLayer that consumes shadow color parameters"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, null, DefaultShadowColor, DefaultShadowColor)"
            imports = {
                "androidx.compose.ui.graphics"
            }
        .end subannotation
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 4
    move-result-wide v17

    .line 5
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 8
    move-result-wide v19

    .line 9
    sget-object v0, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->a()I

    .line 17
    move-result v21

    .line 18
    sget-object v0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 26
    move-result v22

    .line 27
    const/16 v23, 0x0

    .line 29
    move-object/from16 v1, p0

    .line 31
    move/from16 v2, p1

    .line 33
    move/from16 v3, p2

    .line 35
    move/from16 v4, p3

    .line 37
    move/from16 v5, p4

    .line 39
    move/from16 v6, p5

    .line 41
    move/from16 v7, p6

    .line 43
    move/from16 v8, p7

    .line 45
    move/from16 v9, p8

    .line 47
    move/from16 v10, p9

    .line 49
    move/from16 v11, p10

    .line 51
    move-wide/from16 v12, p11

    .line 53
    move-object/from16 v14, p13

    .line 55
    move/from16 v15, p14

    .line 57
    move-object/from16 v16, p15

    .line 59
    invoke-static/range {v1 .. v23}, Landroidx/compose/ui/graphics/i3;->h(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/g0;

    .line 62
    move-result-object v0

    .line 63
    return-object v0
.end method

.method public static e(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 15

    .prologue
    .line 1
    move/from16 v0, p16

    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 7
    if-eqz v1, :cond_0

    .line 9
    move v1, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move/from16 v1, p1

    .line 13
    :goto_0
    and-int/lit8 v3, v0, 0x2

    .line 15
    if-eqz v3, :cond_1

    .line 17
    move v3, v2

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move/from16 v3, p2

    .line 21
    :goto_1
    and-int/lit8 v4, v0, 0x4

    .line 23
    if-eqz v4, :cond_2

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    move/from16 v2, p3

    .line 28
    :goto_2
    and-int/lit8 v4, v0, 0x8

    .line 30
    const/4 v5, 0x0

    .line 31
    if-eqz v4, :cond_3

    .line 33
    move v4, v5

    .line 34
    goto :goto_3

    .line 35
    :cond_3
    move/from16 v4, p4

    .line 37
    :goto_3
    and-int/lit8 v6, v0, 0x10

    .line 39
    if-eqz v6, :cond_4

    .line 41
    move v6, v5

    .line 42
    goto :goto_4

    .line 43
    :cond_4
    move/from16 v6, p5

    .line 45
    :goto_4
    and-int/lit8 v7, v0, 0x20

    .line 47
    if-eqz v7, :cond_5

    .line 49
    move v7, v5

    .line 50
    goto :goto_5

    .line 51
    :cond_5
    move/from16 v7, p6

    .line 53
    :goto_5
    and-int/lit8 v8, v0, 0x40

    .line 55
    if-eqz v8, :cond_6

    .line 57
    move v8, v5

    .line 58
    goto :goto_6

    .line 59
    :cond_6
    move/from16 v8, p7

    .line 61
    :goto_6
    and-int/lit16 v9, v0, 0x80

    .line 63
    if-eqz v9, :cond_7

    .line 65
    move v9, v5

    .line 66
    goto :goto_7

    .line 67
    :cond_7
    move/from16 v9, p8

    .line 69
    :goto_7
    and-int/lit16 v10, v0, 0x100

    .line 71
    if-eqz v10, :cond_8

    .line 73
    goto :goto_8

    .line 74
    :cond_8
    move/from16 v5, p9

    .line 76
    :goto_8
    and-int/lit16 v10, v0, 0x200

    .line 78
    if-eqz v10, :cond_9

    .line 80
    const/high16 v10, 0x41000000    # 8.0f

    .line 82
    goto :goto_9

    .line 83
    :cond_9
    move/from16 v10, p10

    .line 85
    :goto_9
    and-int/lit16 v11, v0, 0x400

    .line 87
    if-eqz v11, :cond_a

    .line 89
    sget-object v11, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 91
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 97
    move-result-wide v11

    .line 98
    goto :goto_a

    .line 99
    :cond_a
    move-wide/from16 v11, p11

    .line 101
    :goto_a
    and-int/lit16 v13, v0, 0x800

    .line 103
    if-eqz v13, :cond_b

    .line 105
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 108
    move-result-object v13

    .line 109
    goto :goto_b

    .line 110
    :cond_b
    move-object/from16 v13, p13

    .line 112
    :goto_b
    and-int/lit16 v14, v0, 0x1000

    .line 114
    if-eqz v14, :cond_c

    .line 116
    const/4 v14, 0x0

    .line 117
    goto :goto_c

    .line 118
    :cond_c
    move/from16 v14, p14

    .line 120
    :goto_c
    and-int/lit16 v0, v0, 0x2000

    .line 122
    if-eqz v0, :cond_d

    .line 124
    const/4 v0, 0x0

    .line 125
    move-object/from16 p16, v0

    .line 127
    :goto_d
    move-object/from16 p1, p0

    .line 129
    move/from16 p2, v1

    .line 131
    move/from16 p4, v2

    .line 133
    move/from16 p3, v3

    .line 135
    move/from16 p5, v4

    .line 137
    move/from16 p10, v5

    .line 139
    move/from16 p6, v6

    .line 141
    move/from16 p7, v7

    .line 143
    move/from16 p8, v8

    .line 145
    move/from16 p9, v9

    .line 147
    move/from16 p11, v10

    .line 149
    move-wide/from16 p12, v11

    .line 151
    move-object/from16 p14, v13

    .line 153
    move/from16 p15, v14

    .line 155
    goto :goto_e

    .line 156
    :cond_d
    move-object/from16 p16, p15

    .line 158
    goto :goto_d

    .line 159
    :goto_e
    invoke-static/range {p1 .. p16}, Landroidx/compose/ui/graphics/i3;->d(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;)Landroidx/compose/ui/g0;

    .line 162
    move-result-object p0

    .line 163
    return-object p0
.end method

.method public static final f(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJI)Landroidx/compose/ui/g0;
    .locals 24
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Replace with graphicsLayer that consumes a blend mode and a color filter"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, renderEffect, ambientShadowColor, spotShadowColor, compositingStrategy, BlendMode.SrcOver, null)"
            imports = {
                "androidx.compose.ui.graphics"
            }
        .end subannotation
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 9
    move-result v22

    .line 10
    const/16 v23, 0x0

    .line 12
    move-object/from16 v1, p0

    .line 14
    move/from16 v2, p1

    .line 16
    move/from16 v3, p2

    .line 18
    move/from16 v4, p3

    .line 20
    move/from16 v5, p4

    .line 22
    move/from16 v6, p5

    .line 24
    move/from16 v7, p6

    .line 26
    move/from16 v8, p7

    .line 28
    move/from16 v9, p8

    .line 30
    move/from16 v10, p9

    .line 32
    move/from16 v11, p10

    .line 34
    move-wide/from16 v12, p11

    .line 36
    move-object/from16 v14, p13

    .line 38
    move/from16 v15, p14

    .line 40
    move-object/from16 v16, p15

    .line 42
    move-wide/from16 v17, p16

    .line 44
    move-wide/from16 v19, p18

    .line 46
    move/from16 v21, p20

    .line 48
    invoke-static/range {v1 .. v23}, Landroidx/compose/ui/graphics/i3;->h(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/g0;

    .line 51
    move-result-object v0

    .line 52
    return-object v0
.end method

.method public static g(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 20

    .prologue
    .line 1
    move/from16 v0, p21

    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 7
    if-eqz v1, :cond_0

    .line 9
    move v1, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move/from16 v1, p1

    .line 13
    :goto_0
    and-int/lit8 v3, v0, 0x2

    .line 15
    if-eqz v3, :cond_1

    .line 17
    move v3, v2

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move/from16 v3, p2

    .line 21
    :goto_1
    and-int/lit8 v4, v0, 0x4

    .line 23
    if-eqz v4, :cond_2

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    move/from16 v2, p3

    .line 28
    :goto_2
    and-int/lit8 v4, v0, 0x8

    .line 30
    const/4 v5, 0x0

    .line 31
    if-eqz v4, :cond_3

    .line 33
    move v4, v5

    .line 34
    goto :goto_3

    .line 35
    :cond_3
    move/from16 v4, p4

    .line 37
    :goto_3
    and-int/lit8 v6, v0, 0x10

    .line 39
    if-eqz v6, :cond_4

    .line 41
    move v6, v5

    .line 42
    goto :goto_4

    .line 43
    :cond_4
    move/from16 v6, p5

    .line 45
    :goto_4
    and-int/lit8 v7, v0, 0x20

    .line 47
    if-eqz v7, :cond_5

    .line 49
    move v7, v5

    .line 50
    goto :goto_5

    .line 51
    :cond_5
    move/from16 v7, p6

    .line 53
    :goto_5
    and-int/lit8 v8, v0, 0x40

    .line 55
    if-eqz v8, :cond_6

    .line 57
    move v8, v5

    .line 58
    goto :goto_6

    .line 59
    :cond_6
    move/from16 v8, p7

    .line 61
    :goto_6
    and-int/lit16 v9, v0, 0x80

    .line 63
    if-eqz v9, :cond_7

    .line 65
    move v9, v5

    .line 66
    goto :goto_7

    .line 67
    :cond_7
    move/from16 v9, p8

    .line 69
    :goto_7
    and-int/lit16 v10, v0, 0x100

    .line 71
    if-eqz v10, :cond_8

    .line 73
    goto :goto_8

    .line 74
    :cond_8
    move/from16 v5, p9

    .line 76
    :goto_8
    and-int/lit16 v10, v0, 0x200

    .line 78
    if-eqz v10, :cond_9

    .line 80
    const/high16 v10, 0x41000000    # 8.0f

    .line 82
    goto :goto_9

    .line 83
    :cond_9
    move/from16 v10, p10

    .line 85
    :goto_9
    and-int/lit16 v11, v0, 0x400

    .line 87
    if-eqz v11, :cond_a

    .line 89
    sget-object v11, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 91
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 97
    move-result-wide v11

    .line 98
    goto :goto_a

    .line 99
    :cond_a
    move-wide/from16 v11, p11

    .line 101
    :goto_a
    and-int/lit16 v13, v0, 0x800

    .line 103
    if-eqz v13, :cond_b

    .line 105
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 108
    move-result-object v13

    .line 109
    goto :goto_b

    .line 110
    :cond_b
    move-object/from16 v13, p13

    .line 112
    :goto_b
    and-int/lit16 v14, v0, 0x1000

    .line 114
    if-eqz v14, :cond_c

    .line 116
    const/4 v14, 0x0

    .line 117
    goto :goto_c

    .line 118
    :cond_c
    move/from16 v14, p14

    .line 120
    :goto_c
    and-int/lit16 v15, v0, 0x2000

    .line 122
    if-eqz v15, :cond_d

    .line 124
    const/4 v15, 0x0

    .line 125
    goto :goto_d

    .line 126
    :cond_d
    move-object/from16 v15, p15

    .line 128
    :goto_d
    move/from16 p1, v1

    .line 130
    and-int/lit16 v1, v0, 0x4000

    .line 132
    if-eqz v1, :cond_e

    .line 134
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 137
    move-result-wide v16

    .line 138
    goto :goto_e

    .line 139
    :cond_e
    move-wide/from16 v16, p16

    .line 141
    :goto_e
    const v1, 0x8000

    .line 144
    and-int/2addr v1, v0

    .line 145
    if-eqz v1, :cond_f

    .line 147
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 150
    move-result-wide v18

    .line 151
    goto :goto_f

    .line 152
    :cond_f
    move-wide/from16 v18, p18

    .line 154
    :goto_f
    const/high16 v1, 0x10000

    .line 156
    and-int/2addr v0, v1

    .line 157
    if-eqz v0, :cond_10

    .line 159
    sget-object v0, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 161
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 164
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->a()I

    .line 167
    move-result v0

    .line 168
    move/from16 p21, v0

    .line 170
    :goto_10
    move/from16 p2, p1

    .line 172
    move/from16 p4, v2

    .line 174
    move/from16 p3, v3

    .line 176
    move/from16 p5, v4

    .line 178
    move/from16 p10, v5

    .line 180
    move/from16 p6, v6

    .line 182
    move/from16 p7, v7

    .line 184
    move/from16 p8, v8

    .line 186
    move/from16 p9, v9

    .line 188
    move/from16 p11, v10

    .line 190
    move-wide/from16 p12, v11

    .line 192
    move-object/from16 p14, v13

    .line 194
    move/from16 p15, v14

    .line 196
    move-object/from16 p16, v15

    .line 198
    move-wide/from16 p17, v16

    .line 200
    move-wide/from16 p19, v18

    .line 202
    move-object/from16 p1, p0

    .line 204
    goto :goto_11

    .line 205
    :cond_10
    move/from16 p21, p20

    .line 207
    goto :goto_10

    .line 208
    :goto_11
    invoke-static/range {p1 .. p21}, Landroidx/compose/ui/graphics/i3;->f(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJI)Landroidx/compose/ui/g0;

    .line 211
    move-result-object v0

    .line 212
    return-object v0
.end method

.method public static final h(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/g0;
    .locals 24
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p15    # Landroidx/compose/ui/graphics/x4;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p22    # Landroidx/compose/ui/graphics/i2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/h3;

    .line 3
    const/16 v23, 0x0

    .line 5
    move/from16 v1, p1

    .line 7
    move/from16 v2, p2

    .line 9
    move/from16 v3, p3

    .line 11
    move/from16 v4, p4

    .line 13
    move/from16 v5, p5

    .line 15
    move/from16 v6, p6

    .line 17
    move/from16 v7, p7

    .line 19
    move/from16 v8, p8

    .line 21
    move/from16 v9, p9

    .line 23
    move/from16 v10, p10

    .line 25
    move-wide/from16 v11, p11

    .line 27
    move-object/from16 v13, p13

    .line 29
    move/from16 v14, p14

    .line 31
    move-object/from16 v15, p15

    .line 33
    move-wide/from16 v16, p16

    .line 35
    move-wide/from16 v18, p18

    .line 37
    move/from16 v20, p20

    .line 39
    move/from16 v21, p21

    .line 41
    move-object/from16 v22, p22

    .line 43
    invoke-direct/range {v0 .. v23}, Landroidx/compose/ui/graphics/h3;-><init>(FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 46
    move-object v1, v0

    .line 47
    move-object/from16 v0, p0

    .line 49
    invoke-interface {v0, v1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 52
    move-result-object v0

    .line 53
    return-object v0
.end method

.method public static i(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 23

    .prologue
    move/from16 v0, p23

    and-int/lit8 v1, v0, 0x1

    const/high16 v2, 0x3f800000    # 1.0f

    if-eqz v1, :cond_0

    move v1, v2

    goto :goto_0

    :cond_0
    move/from16 v1, p1

    :goto_0
    and-int/lit8 v3, v0, 0x2

    if-eqz v3, :cond_1

    move v3, v2

    goto :goto_1

    :cond_1
    move/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v0, 0x4

    if-eqz v4, :cond_2

    goto :goto_2

    :cond_2
    move/from16 v2, p3

    :goto_2
    and-int/lit8 v4, v0, 0x8

    const/4 v5, 0x0

    if-eqz v4, :cond_3

    move v4, v5

    goto :goto_3

    :cond_3
    move/from16 v4, p4

    :goto_3
    and-int/lit8 v6, v0, 0x10

    if-eqz v6, :cond_4

    move v6, v5

    goto :goto_4

    :cond_4
    move/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v0, 0x20

    if-eqz v7, :cond_5

    move v7, v5

    goto :goto_5

    :cond_5
    move/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v0, 0x40

    if-eqz v8, :cond_6

    move v8, v5

    goto :goto_6

    :cond_6
    move/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v0, 0x80

    if-eqz v9, :cond_7

    move v9, v5

    goto :goto_7

    :cond_7
    move/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v0, 0x100

    if-eqz v10, :cond_8

    goto :goto_8

    :cond_8
    move/from16 v5, p9

    :goto_8
    and-int/lit16 v10, v0, 0x200

    if-eqz v10, :cond_9

    const/high16 v10, 0x41000000    # 8.0f

    goto :goto_9

    :cond_9
    move/from16 v10, p10

    :goto_9
    and-int/lit16 v11, v0, 0x400

    if-eqz v11, :cond_a

    .line 1
    sget-object v11, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    move-result-wide v11

    goto :goto_a

    :cond_a
    move-wide/from16 v11, p11

    :goto_a
    and-int/lit16 v13, v0, 0x800

    if-eqz v13, :cond_b

    .line 3
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    move-result-object v13

    goto :goto_b

    :cond_b
    move-object/from16 v13, p13

    :goto_b
    and-int/lit16 v14, v0, 0x1000

    if-eqz v14, :cond_c

    const/4 v14, 0x0

    goto :goto_c

    :cond_c
    move/from16 v14, p14

    :goto_c
    and-int/lit16 v15, v0, 0x2000

    const/16 v16, 0x0

    if-eqz v15, :cond_d

    move-object/from16 v15, v16

    goto :goto_d

    :cond_d
    move-object/from16 v15, p15

    :goto_d
    move/from16 p1, v1

    and-int/lit16 v1, v0, 0x4000

    if-eqz v1, :cond_e

    .line 4
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    move-result-wide v17

    goto :goto_e

    :cond_e
    move-wide/from16 v17, p16

    :goto_e
    const v1, 0x8000

    and-int/2addr v1, v0

    if-eqz v1, :cond_f

    .line 5
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    move-result-wide v19

    goto :goto_f

    :cond_f
    move-wide/from16 v19, p18

    :goto_f
    const/high16 v1, 0x10000

    and-int/2addr v1, v0

    if-eqz v1, :cond_10

    .line 6
    sget-object v1, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->a()I

    move-result v1

    goto :goto_10

    :cond_10
    move/from16 v1, p20

    :goto_10
    const/high16 v21, 0x20000

    and-int v21, v0, v21

    if-eqz v21, :cond_11

    .line 8
    sget-object v21, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    move-result v21

    goto :goto_11

    :cond_11
    move/from16 v21, p21

    :goto_11
    const/high16 v22, 0x40000

    and-int v0, v0, v22

    if-eqz v0, :cond_12

    move-object/from16 p23, v16

    :goto_12
    move/from16 p2, p1

    move/from16 p21, v1

    move/from16 p4, v2

    move/from16 p3, v3

    move/from16 p5, v4

    move/from16 p10, v5

    move/from16 p6, v6

    move/from16 p7, v7

    move/from16 p8, v8

    move/from16 p9, v9

    move/from16 p11, v10

    move-wide/from16 p12, v11

    move-object/from16 p14, v13

    move/from16 p15, v14

    move-object/from16 p16, v15

    move-wide/from16 p17, v17

    move-wide/from16 p19, v19

    move/from16 p22, v21

    move-object/from16 p1, p0

    goto :goto_13

    :cond_12
    move-object/from16 p23, p22

    goto :goto_12

    .line 10
    :goto_13
    invoke-static/range {p1 .. p23}, Landroidx/compose/ui/graphics/i3;->h(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/g0;

    move-result-object v0

    return-object v0
.end method

.method public static final j(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJ)Landroidx/compose/ui/g0;
    .locals 24
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Replace with graphicsLayer that consumes a compositing strategy"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, renderEffect, ambientShadowColor, spotShadowColor, CompositingStrategy.Auto)"
            imports = {
                "androidx.compose.ui.graphics"
            }
        .end subannotation
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/y2;->b:Landroidx/compose/ui/graphics/y2$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/y2;->a()I

    .line 9
    move-result v21

    .line 10
    sget-object v0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 18
    move-result v22

    .line 19
    const/16 v23, 0x0

    .line 21
    move-object/from16 v1, p0

    .line 23
    move/from16 v2, p1

    .line 25
    move/from16 v3, p2

    .line 27
    move/from16 v4, p3

    .line 29
    move/from16 v5, p4

    .line 31
    move/from16 v6, p5

    .line 33
    move/from16 v7, p6

    .line 35
    move/from16 v8, p7

    .line 37
    move/from16 v9, p8

    .line 39
    move/from16 v10, p9

    .line 41
    move/from16 v11, p10

    .line 43
    move-wide/from16 v12, p11

    .line 45
    move-object/from16 v14, p13

    .line 47
    move/from16 v15, p14

    .line 49
    move-object/from16 v16, p15

    .line 51
    move-wide/from16 v17, p16

    .line 53
    move-wide/from16 v19, p18

    .line 55
    invoke-static/range {v1 .. v23}, Landroidx/compose/ui/graphics/i3;->h(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/g0;

    .line 58
    move-result-object v0

    .line 59
    return-object v0
.end method

.method public static k(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 18

    .prologue
    .line 1
    move/from16 v0, p20

    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 7
    if-eqz v1, :cond_0

    .line 9
    move v1, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move/from16 v1, p1

    .line 13
    :goto_0
    and-int/lit8 v3, v0, 0x2

    .line 15
    if-eqz v3, :cond_1

    .line 17
    move v3, v2

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move/from16 v3, p2

    .line 21
    :goto_1
    and-int/lit8 v4, v0, 0x4

    .line 23
    if-eqz v4, :cond_2

    .line 25
    goto :goto_2

    .line 26
    :cond_2
    move/from16 v2, p3

    .line 28
    :goto_2
    and-int/lit8 v4, v0, 0x8

    .line 30
    const/4 v5, 0x0

    .line 31
    if-eqz v4, :cond_3

    .line 33
    move v4, v5

    .line 34
    goto :goto_3

    .line 35
    :cond_3
    move/from16 v4, p4

    .line 37
    :goto_3
    and-int/lit8 v6, v0, 0x10

    .line 39
    if-eqz v6, :cond_4

    .line 41
    move v6, v5

    .line 42
    goto :goto_4

    .line 43
    :cond_4
    move/from16 v6, p5

    .line 45
    :goto_4
    and-int/lit8 v7, v0, 0x20

    .line 47
    if-eqz v7, :cond_5

    .line 49
    move v7, v5

    .line 50
    goto :goto_5

    .line 51
    :cond_5
    move/from16 v7, p6

    .line 53
    :goto_5
    and-int/lit8 v8, v0, 0x40

    .line 55
    if-eqz v8, :cond_6

    .line 57
    move v8, v5

    .line 58
    goto :goto_6

    .line 59
    :cond_6
    move/from16 v8, p7

    .line 61
    :goto_6
    and-int/lit16 v9, v0, 0x80

    .line 63
    if-eqz v9, :cond_7

    .line 65
    move v9, v5

    .line 66
    goto :goto_7

    .line 67
    :cond_7
    move/from16 v9, p8

    .line 69
    :goto_7
    and-int/lit16 v10, v0, 0x100

    .line 71
    if-eqz v10, :cond_8

    .line 73
    goto :goto_8

    .line 74
    :cond_8
    move/from16 v5, p9

    .line 76
    :goto_8
    and-int/lit16 v10, v0, 0x200

    .line 78
    if-eqz v10, :cond_9

    .line 80
    const/high16 v10, 0x41000000    # 8.0f

    .line 82
    goto :goto_9

    .line 83
    :cond_9
    move/from16 v10, p10

    .line 85
    :goto_9
    and-int/lit16 v11, v0, 0x400

    .line 87
    if-eqz v11, :cond_a

    .line 89
    sget-object v11, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 91
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 97
    move-result-wide v11

    .line 98
    goto :goto_a

    .line 99
    :cond_a
    move-wide/from16 v11, p11

    .line 101
    :goto_a
    and-int/lit16 v13, v0, 0x800

    .line 103
    if-eqz v13, :cond_b

    .line 105
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 108
    move-result-object v13

    .line 109
    goto :goto_b

    .line 110
    :cond_b
    move-object/from16 v13, p13

    .line 112
    :goto_b
    and-int/lit16 v14, v0, 0x1000

    .line 114
    if-eqz v14, :cond_c

    .line 116
    const/4 v14, 0x0

    .line 117
    goto :goto_c

    .line 118
    :cond_c
    move/from16 v14, p14

    .line 120
    :goto_c
    and-int/lit16 v15, v0, 0x2000

    .line 122
    if-eqz v15, :cond_d

    .line 124
    const/4 v15, 0x0

    .line 125
    goto :goto_d

    .line 126
    :cond_d
    move-object/from16 v15, p15

    .line 128
    :goto_d
    move/from16 p1, v1

    .line 130
    and-int/lit16 v1, v0, 0x4000

    .line 132
    if-eqz v1, :cond_e

    .line 134
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 137
    move-result-wide v16

    .line 138
    goto :goto_e

    .line 139
    :cond_e
    move-wide/from16 v16, p16

    .line 141
    :goto_e
    const v1, 0x8000

    .line 144
    and-int/2addr v0, v1

    .line 145
    if-eqz v0, :cond_f

    .line 147
    invoke-static {}, Landroidx/compose/ui/graphics/k3;->b()J

    .line 150
    move-result-wide v0

    .line 151
    move-wide/from16 p19, v0

    .line 153
    :goto_f
    move/from16 p2, p1

    .line 155
    move/from16 p4, v2

    .line 157
    move/from16 p3, v3

    .line 159
    move/from16 p5, v4

    .line 161
    move/from16 p10, v5

    .line 163
    move/from16 p6, v6

    .line 165
    move/from16 p7, v7

    .line 167
    move/from16 p8, v8

    .line 169
    move/from16 p9, v9

    .line 171
    move/from16 p11, v10

    .line 173
    move-wide/from16 p12, v11

    .line 175
    move-object/from16 p14, v13

    .line 177
    move/from16 p15, v14

    .line 179
    move-object/from16 p16, v15

    .line 181
    move-wide/from16 p17, v16

    .line 183
    move-object/from16 p1, p0

    .line 185
    goto :goto_10

    .line 186
    :cond_f
    move-wide/from16 p19, p18

    .line 188
    goto :goto_f

    .line 189
    :goto_10
    invoke-static/range {p1 .. p20}, Landroidx/compose/ui/graphics/i3;->j(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJ)Landroidx/compose/ui/g0;

    .line 192
    move-result-object v0

    .line 193
    return-object v0
.end method

.method public static final l(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;Z)Landroidx/compose/ui/g0;
    .locals 26
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Replace with graphicsLayer that consumes an optional RenderEffect parameter and shadow color parameters"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Modifier.graphicsLayer(scaleX, scaleY, alpha, translationX, translationY, shadowElevation, rotationX, rotationY, rotationZ, cameraDistance, transformOrigin, shape, clip, null, DefaultShadowColor, DefaultShadowColor)"
            imports = {
                "androidx.compose.ui.graphics"
            }
        .end subannotation
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/n1;->b:Landroidx/compose/ui/graphics/n1$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/n1;->B()I

    .line 9
    move-result v22

    .line 10
    const v24, 0x1c000

    .line 13
    const/16 v25, 0x0

    .line 15
    const/16 v16, 0x0

    .line 17
    const-wide/16 v17, 0x0

    .line 19
    const-wide/16 v19, 0x0

    .line 21
    const/16 v21, 0x0

    .line 23
    const/16 v23, 0x0

    .line 25
    move-object/from16 v1, p0

    .line 27
    move/from16 v2, p1

    .line 29
    move/from16 v3, p2

    .line 31
    move/from16 v4, p3

    .line 33
    move/from16 v5, p4

    .line 35
    move/from16 v6, p5

    .line 37
    move/from16 v7, p6

    .line 39
    move/from16 v8, p7

    .line 41
    move/from16 v9, p8

    .line 43
    move/from16 v10, p9

    .line 45
    move/from16 v11, p10

    .line 47
    move-wide/from16 v12, p11

    .line 49
    move-object/from16 v14, p13

    .line 51
    move/from16 v15, p14

    .line 53
    invoke-static/range {v1 .. v25}, Landroidx/compose/ui/graphics/i3;->i(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 56
    move-result-object v0

    .line 57
    return-object v0
.end method

.method public static m(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 13

    .prologue
    .line 1
    move/from16 v0, p15

    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 7
    if-eqz v1, :cond_0

    .line 9
    move p1, v2

    .line 10
    :cond_0
    and-int/lit8 v1, v0, 0x2

    .line 12
    if-eqz v1, :cond_1

    .line 14
    move v1, v2

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move v1, p2

    .line 17
    :goto_0
    and-int/lit8 v3, v0, 0x4

    .line 19
    if-eqz v3, :cond_2

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    move/from16 v2, p3

    .line 24
    :goto_1
    and-int/lit8 v3, v0, 0x8

    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v3, :cond_3

    .line 29
    move v3, v4

    .line 30
    goto :goto_2

    .line 31
    :cond_3
    move/from16 v3, p4

    .line 33
    :goto_2
    and-int/lit8 v5, v0, 0x10

    .line 35
    if-eqz v5, :cond_4

    .line 37
    move v5, v4

    .line 38
    goto :goto_3

    .line 39
    :cond_4
    move/from16 v5, p5

    .line 41
    :goto_3
    and-int/lit8 v6, v0, 0x20

    .line 43
    if-eqz v6, :cond_5

    .line 45
    move v6, v4

    .line 46
    goto :goto_4

    .line 47
    :cond_5
    move/from16 v6, p6

    .line 49
    :goto_4
    and-int/lit8 v7, v0, 0x40

    .line 51
    if-eqz v7, :cond_6

    .line 53
    move v7, v4

    .line 54
    goto :goto_5

    .line 55
    :cond_6
    move/from16 v7, p7

    .line 57
    :goto_5
    and-int/lit16 v8, v0, 0x80

    .line 59
    if-eqz v8, :cond_7

    .line 61
    move v8, v4

    .line 62
    goto :goto_6

    .line 63
    :cond_7
    move/from16 v8, p8

    .line 65
    :goto_6
    and-int/lit16 v9, v0, 0x100

    .line 67
    if-eqz v9, :cond_8

    .line 69
    goto :goto_7

    .line 70
    :cond_8
    move/from16 v4, p9

    .line 72
    :goto_7
    and-int/lit16 v9, v0, 0x200

    .line 74
    if-eqz v9, :cond_9

    .line 76
    const/high16 v9, 0x41000000    # 8.0f

    .line 78
    goto :goto_8

    .line 79
    :cond_9
    move/from16 v9, p10

    .line 81
    :goto_8
    and-int/lit16 v10, v0, 0x400

    .line 83
    if-eqz v10, :cond_a

    .line 85
    sget-object v10, Landroidx/compose/ui/graphics/s5;->b:Landroidx/compose/ui/graphics/s5$a;

    .line 87
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    invoke-static {}, Landroidx/compose/ui/graphics/s5;->a()J

    .line 93
    move-result-wide v10

    .line 94
    goto :goto_9

    .line 95
    :cond_a
    move-wide/from16 v10, p11

    .line 97
    :goto_9
    and-int/lit16 v12, v0, 0x800

    .line 99
    if-eqz v12, :cond_b

    .line 101
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 104
    move-result-object v12

    .line 105
    goto :goto_a

    .line 106
    :cond_b
    move-object/from16 v12, p13

    .line 108
    :goto_a
    and-int/lit16 v0, v0, 0x1000

    .line 110
    if-eqz v0, :cond_c

    .line 112
    const/4 v0, 0x0

    .line 113
    move/from16 p15, v0

    .line 115
    :goto_b
    move p2, p1

    .line 116
    move/from16 p3, v1

    .line 118
    move/from16 p4, v2

    .line 120
    move/from16 p5, v3

    .line 122
    move/from16 p10, v4

    .line 124
    move/from16 p6, v5

    .line 126
    move/from16 p7, v6

    .line 128
    move/from16 p8, v7

    .line 130
    move/from16 p9, v8

    .line 132
    move/from16 p11, v9

    .line 134
    move-wide/from16 p12, v10

    .line 136
    move-object/from16 p14, v12

    .line 138
    move-object p1, p0

    .line 139
    goto :goto_c

    .line 140
    :cond_c
    move/from16 p15, p14

    .line 142
    goto :goto_b

    .line 143
    :goto_c
    invoke-static/range {p1 .. p15}, Landroidx/compose/ui/graphics/i3;->l(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;Z)Landroidx/compose/ui/g0;

    .line 146
    move-result-object p0

    .line 147
    return-object p0
.end method

.method public static final n(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;
    .locals 27
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-static {}, Landroidx/compose/ui/platform/l2;->e()Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 11
    const/16 v23, 0x0

    .line 13
    const/16 v24, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v7, 0x0

    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v11, 0x0

    .line 24
    const/4 v12, 0x0

    .line 25
    const-wide/16 v13, 0x0

    .line 27
    const/4 v15, 0x0

    .line 28
    const/16 v16, 0x0

    .line 30
    const/16 v17, 0x0

    .line 32
    const-wide/16 v18, 0x0

    .line 34
    const-wide/16 v20, 0x0

    .line 36
    const/16 v22, 0x0

    .line 38
    const v25, 0x7ffff

    .line 41
    const/16 v26, 0x0

    .line 43
    invoke-static/range {v2 .. v26}, Landroidx/compose/ui/graphics/i3;->i(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 46
    move-result-object v1

    .line 47
    invoke-interface {v0, v1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 50
    move-result-object v0

    .line 51
    :cond_0
    return-object v0
.end method
