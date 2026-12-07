.class public final Lcoil3/compose/h;
.super Ljava/lang/Object;
.source "AsyncImagePainter.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAsyncImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainterKt\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,427:1\n26#2,3:428\n30#2:452\n1225#3,6:431\n1225#3,3:442\n1228#3,3:448\n481#4:437\n480#4,4:438\n484#4,2:445\n488#4:451\n480#5:447\n77#6:453\n77#6:454\n*S KotlinDebug\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainterKt\n*L\n140#1:428,3\n140#1:452\n145#1:431,6\n146#1:442,3\n146#1:448,3\n146#1:437\n146#1:438,4\n146#1:445,2\n146#1:451\n146#1:447\n393#1:453\n394#1:454\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0001\n\u0002\u0008\u0003\u001a\u00a1\u0001\u0010\u0015\u001a\u00020\u00142\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0016\u0008\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u00082\u0016\u0008\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\n\u0018\u00010\u00082\u0016\u0008\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n\u0018\u00010\u00082\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001ac\u0010\u001a\u001a\u00020\u00142\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0008\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00082\u0016\u0008\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n\u0018\u00010\u00082\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001aQ\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u00082\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\n\u0018\u00010\u00082\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0003\u00a2\u0006\u0004\u0008!\u0010\"\u001a\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008%\u0010&\u001a!\u0010+\u001a\u00020*2\u0006\u0010(\u001a\u00020\'2\u0008\u0008\u0002\u0010)\u001a\u00020\'H\u0002\u00a2\u0006\u0004\u0008+\u0010,\u00a8\u0006-"
    }
    d2 = {
        "",
        "model",
        "Lcoil3/t;",
        "imageLoader",
        "Landroidx/compose/ui/graphics/painter/e;",
        "placeholder",
        "error",
        "fallback",
        "Lkotlin/Function1;",
        "Lcoil3/compose/g$c$c;",
        "",
        "onLoading",
        "Lcoil3/compose/g$c$d;",
        "onSuccess",
        "Lcoil3/compose/g$c$b;",
        "onError",
        "Landroidx/compose/ui/layout/n;",
        "contentScale",
        "Landroidx/compose/ui/graphics/c3;",
        "filterQuality",
        "Lcoil3/compose/g;",
        "b",
        "(Ljava/lang/Object;Lcoil3/t;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;II)Lcoil3/compose/g;",
        "Lcoil3/compose/g$c;",
        "transform",
        "onState",
        "c",
        "(Ljava/lang/Object;Lcoil3/t;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;II)Lcoil3/compose/g;",
        "Lcoil3/compose/internal/a;",
        "state",
        "d",
        "(Lcoil3/compose/internal/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;I)Lcoil3/compose/g;",
        "Lcoil3/compose/j;",
        "a",
        "(Landroidx/compose/runtime/h0;I)Lcoil3/compose/j;",
        "Lcoil3/request/f;",
        "request",
        "g",
        "(Lcoil3/request/f;)V",
        "",
        "name",
        "description",
        "",
        "e",
        "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;",
        "coil-compose-core_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAsyncImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainterKt\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,427:1\n26#2,3:428\n30#2:452\n1225#3,6:431\n1225#3,3:442\n1228#3,3:448\n481#4:437\n480#4,4:438\n484#4,2:445\n488#4:451\n480#5:447\n77#6:453\n77#6:454\n*S KotlinDebug\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainterKt\n*L\n140#1:428,3\n140#1:452\n145#1:431,6\n146#1:442,3\n146#1:448,3\n146#1:437\n146#1:438,4\n146#1:445,2\n146#1:451\n146#1:447\n393#1:453\n394#1:454\n*E\n"
    }
.end annotation


# direct methods
.method private static final a(Landroidx/compose/runtime/h0;I)Lcoil3/compose/j;
    .locals 3
    .annotation build Landroidx/compose/runtime/j6;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "coil3.compose.previewHandler (AsyncImagePainter.kt:391)"

    .line 9
    const v1, -0x2f49f689

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p1, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-static {}, Landroidx/compose/ui/platform/m2;->a()Landroidx/compose/runtime/g6;

    .line 19
    move-result-object p1

    .line 20
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/lang/Boolean;

    .line 26
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 32
    const p1, -0x371bd0bb

    .line 35
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 38
    invoke-static {}, Lcoil3/compose/v;->d()Landroidx/compose/runtime/g6;

    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lcoil3/compose/j;

    .line 48
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->J()V

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const p1, -0x371af01a

    .line 55
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 58
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->J()V

    .line 61
    const/4 p1, 0x0

    .line 62
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_2

    .line 68
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 71
    :cond_2
    return-object p1
.end method

.method public static final b(Ljava/lang/Object;Lcoil3/t;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;II)Lcoil3/compose/g;
    .locals 11
    .param p0    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lcoil3/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/painter/e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/graphics/painter/e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/painter/e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/layout/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcoil3/t;",
            "Landroidx/compose/ui/graphics/painter/e;",
            "Landroidx/compose/ui/graphics/painter/e;",
            "Landroidx/compose/ui/graphics/painter/e;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcoil3/compose/g$c$c;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcoil3/compose/g$c$d;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcoil3/compose/g$c$b;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/layout/n;",
            "I",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Lcoil3/compose/g;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p11

    .line 3
    move/from16 v1, p12

    .line 5
    and-int/lit8 v2, v1, 0x4

    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v2, :cond_0

    .line 10
    move-object p2, v3

    .line 11
    :cond_0
    and-int/lit8 v2, v1, 0x8

    .line 13
    if-eqz v2, :cond_1

    .line 15
    move-object v2, v3

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    move-object v2, p3

    .line 18
    :goto_0
    and-int/lit8 v4, v1, 0x10

    .line 20
    if-eqz v4, :cond_2

    .line 22
    move-object v4, v2

    .line 23
    goto :goto_1

    .line 24
    :cond_2
    move-object v4, p4

    .line 25
    :goto_1
    and-int/lit8 v5, v1, 0x20

    .line 27
    if-eqz v5, :cond_3

    .line 29
    move-object v5, v3

    .line 30
    goto :goto_2

    .line 31
    :cond_3
    move-object/from16 v5, p5

    .line 33
    :goto_2
    and-int/lit8 v6, v1, 0x40

    .line 35
    if-eqz v6, :cond_4

    .line 37
    move-object v6, v3

    .line 38
    goto :goto_3

    .line 39
    :cond_4
    move-object/from16 v6, p6

    .line 41
    :goto_3
    and-int/lit16 v7, v1, 0x80

    .line 43
    if-eqz v7, :cond_5

    .line 45
    goto :goto_4

    .line 46
    :cond_5
    move-object/from16 v3, p7

    .line 48
    :goto_4
    and-int/lit16 v7, v1, 0x100

    .line 50
    if-eqz v7, :cond_6

    .line 52
    sget-object v7, Landroidx/compose/ui/layout/n;->a:Landroidx/compose/ui/layout/n$a;

    .line 54
    invoke-virtual {v7}, Landroidx/compose/ui/layout/n$a;->i()Landroidx/compose/ui/layout/n;

    .line 57
    move-result-object v7

    .line 58
    goto :goto_5

    .line 59
    :cond_6
    move-object/from16 v7, p8

    .line 61
    :goto_5
    and-int/lit16 v1, v1, 0x200

    .line 63
    if-eqz v1, :cond_7

    .line 65
    sget-object v1, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 67
    invoke-virtual {v1}, Landroidx/compose/ui/graphics/drawscope/f$a;->b()I

    .line 70
    move-result v1

    .line 71
    goto :goto_6

    .line 72
    :cond_7
    move/from16 v1, p9

    .line 74
    :goto_6
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_8

    .line 80
    const/4 v8, -0x1

    .line 81
    const-string v9, "coil3.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:91)"

    .line 83
    const v10, 0x48b20025

    .line 86
    invoke-static {v10, v0, v8, v9}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 89
    :cond_8
    and-int/lit8 v8, v0, 0x7e

    .line 91
    move-object/from16 v9, p10

    .line 93
    invoke-static {p0, p1, v9, v8}, Lcoil3/compose/internal/i;->d(Ljava/lang/Object;Lcoil3/t;Landroidx/compose/runtime/h0;I)Lcoil3/compose/internal/a;

    .line 96
    move-result-object p0

    .line 97
    invoke-static {p2, v2, v4}, Lcoil3/compose/internal/i;->v(Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/graphics/painter/e;)Lkotlin/jvm/functions/Function1;

    .line 100
    move-result-object p1

    .line 101
    invoke-static {v5, v6, v3}, Lcoil3/compose/internal/i;->k(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;

    .line 104
    move-result-object p2

    .line 105
    shr-int/lit8 v0, v0, 0xf

    .line 107
    const v2, 0xfc00

    .line 110
    and-int/2addr v0, v2

    .line 111
    move-object p3, p0

    .line 112
    move-object p4, p1

    .line 113
    move-object/from16 p5, p2

    .line 115
    move/from16 p9, v0

    .line 117
    move/from16 p7, v1

    .line 119
    move-object/from16 p6, v7

    .line 121
    move-object/from16 p8, v9

    .line 123
    invoke-static/range {p3 .. p9}, Lcoil3/compose/h;->d(Lcoil3/compose/internal/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;I)Lcoil3/compose/g;

    .line 126
    move-result-object p0

    .line 127
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 130
    move-result p1

    .line 131
    if-eqz p1, :cond_9

    .line 133
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 136
    :cond_9
    return-object p0
.end method

.method public static final c(Ljava/lang/Object;Lcoil3/t;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;II)Lcoil3/compose/g;
    .locals 7
    .param p0    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lcoil3/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/layout/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lcoil3/t;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcoil3/compose/g$c;",
            "+",
            "Lcoil3/compose/g$c;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcoil3/compose/g$c;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/layout/n;",
            "I",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Lcoil3/compose/g;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p8, 0x4

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p2, Lcoil3/compose/g;->x:Lcoil3/compose/g$a;

    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lcoil3/compose/g;->o()Lkotlin/jvm/functions/Function1;

    .line 13
    move-result-object p2

    .line 14
    :cond_0
    move-object v1, p2

    .line 15
    and-int/lit8 p2, p8, 0x8

    .line 17
    if-eqz p2, :cond_1

    .line 19
    const/4 p3, 0x0

    .line 20
    :cond_1
    move-object v2, p3

    .line 21
    and-int/lit8 p2, p8, 0x10

    .line 23
    if-eqz p2, :cond_2

    .line 25
    sget-object p2, Landroidx/compose/ui/layout/n;->a:Landroidx/compose/ui/layout/n$a;

    .line 27
    invoke-virtual {p2}, Landroidx/compose/ui/layout/n$a;->i()Landroidx/compose/ui/layout/n;

    .line 30
    move-result-object p4

    .line 31
    :cond_2
    move-object v3, p4

    .line 32
    and-int/lit8 p2, p8, 0x20

    .line 34
    if-eqz p2, :cond_3

    .line 36
    sget-object p2, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 38
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/drawscope/f$a;->b()I

    .line 41
    move-result p5

    .line 42
    :cond_3
    move v4, p5

    .line 43
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 46
    move-result p2

    .line 47
    if-eqz p2, :cond_4

    .line 49
    const/4 p2, -0x1

    .line 50
    const-string p3, "coil3.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:124)"

    .line 52
    const p4, 0x3f8b48af

    .line 55
    invoke-static {p4, p7, p2, p3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 58
    :cond_4
    and-int/lit8 p2, p7, 0x7e

    .line 60
    invoke-static {p0, p1, p6, p2}, Lcoil3/compose/internal/i;->d(Ljava/lang/Object;Lcoil3/t;Landroidx/compose/runtime/h0;I)Lcoil3/compose/internal/a;

    .line 63
    move-result-object v0

    .line 64
    shr-int/lit8 p0, p7, 0x3

    .line 66
    const p1, 0xfff0

    .line 69
    and-int v6, p0, p1

    .line 71
    move-object v5, p6

    .line 72
    invoke-static/range {v0 .. v6}, Lcoil3/compose/h;->d(Lcoil3/compose/internal/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;I)Lcoil3/compose/g;

    .line 75
    move-result-object p0

    .line 76
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_5

    .line 82
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 85
    :cond_5
    return-object p0
.end method

.method private static final d(Lcoil3/compose/internal/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/layout/n;ILandroidx/compose/runtime/h0;I)Lcoil3/compose/g;
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcoil3/compose/internal/a;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcoil3/compose/g$c;",
            "+",
            "Lcoil3/compose/g$c;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lcoil3/compose/g$c;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/layout/n;",
            "I",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Lcoil3/compose/g;"
        }
    .end annotation

    .prologue
    .line 1
    const v0, -0x4a168af5

    .line 4
    invoke-interface {p5, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "coil3.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:139)"

    .line 16
    invoke-static {v0, p6, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    const-string p6, "rememberAsyncImagePainter"

    .line 21
    invoke-static {p6}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 24
    :try_start_0
    invoke-virtual {p0}, Lcoil3/compose/internal/a;->b()Ljava/lang/Object;

    .line 27
    move-result-object p6

    .line 28
    const/4 v0, 0x0

    .line 29
    invoke-static {p6, p5, v0}, Lcoil3/compose/internal/i;->m(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Lcoil3/request/f;

    .line 32
    move-result-object p6

    .line 33
    invoke-static {p6}, Lcoil3/compose/h;->g(Lcoil3/request/f;)V

    .line 36
    new-instance v1, Lcoil3/compose/g$b;

    .line 38
    invoke-virtual {p0}, Lcoil3/compose/internal/a;->a()Lcoil3/t;

    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {p0}, Lcoil3/compose/internal/a;->c()Lcoil3/compose/e;

    .line 45
    move-result-object p0

    .line 46
    invoke-direct {v1, v2, p6, p0}, Lcoil3/compose/g$b;-><init>(Lcoil3/t;Lcoil3/request/f;Lcoil3/compose/e;)V

    .line 49
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 52
    move-result-object p0

    .line 53
    sget-object p6, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 55
    invoke-virtual {p6}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 58
    move-result-object v2

    .line 59
    if-ne p0, v2, :cond_1

    .line 61
    new-instance p0, Lcoil3/compose/g;

    .line 63
    invoke-direct {p0, v1}, Lcoil3/compose/g;-><init>(Lcoil3/compose/g$b;)V

    .line 66
    invoke-interface {p5, p0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 69
    :cond_1
    check-cast p0, Lcoil3/compose/g;

    .line 71
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {p6}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 78
    move-result-object p6

    .line 79
    if-ne v2, p6, :cond_2

    .line 81
    sget-object p6, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 83
    invoke-static {p6, p5}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    .line 86
    move-result-object p6

    .line 87
    new-instance v2, Landroidx/compose/runtime/c1;

    .line 89
    invoke-direct {v2, p6}, Landroidx/compose/runtime/c1;-><init>(Lkotlinx/coroutines/r0;)V

    .line 92
    invoke-interface {p5, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 95
    :cond_2
    check-cast v2, Landroidx/compose/runtime/c1;

    .line 97
    invoke-virtual {v2}, Landroidx/compose/runtime/c1;->a()Lkotlinx/coroutines/r0;

    .line 100
    move-result-object p6

    .line 101
    iput-object p6, p0, Lcoil3/compose/g;->n:Lkotlinx/coroutines/r0;

    .line 103
    invoke-virtual {p0, p1}, Lcoil3/compose/g;->R(Lkotlin/jvm/functions/Function1;)V

    .line 106
    invoke-virtual {p0, p2}, Lcoil3/compose/g;->M(Lkotlin/jvm/functions/Function1;)V

    .line 109
    invoke-virtual {p0, p3}, Lcoil3/compose/g;->K(Landroidx/compose/ui/layout/n;)V

    .line 112
    invoke-virtual {p0, p4}, Lcoil3/compose/g;->L(I)V

    .line 115
    invoke-static {p5, v0}, Lcoil3/compose/h;->a(Landroidx/compose/runtime/h0;I)Lcoil3/compose/j;

    .line 118
    move-result-object p1

    .line 119
    invoke-virtual {p0, p1}, Lcoil3/compose/g;->O(Lcoil3/compose/j;)V

    .line 122
    invoke-virtual {p0}, Lcoil3/compose/g;->G()Lkotlinx/coroutines/flow/i0;

    .line 125
    move-result-object p1

    .line 126
    invoke-interface {p1, v1}, Lkotlinx/coroutines/flow/i0;->setValue(Ljava/lang/Object;)V

    .line 129
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 132
    move-result p1

    .line 133
    if-eqz p1, :cond_3

    .line 135
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 138
    :cond_3
    invoke-interface {p5}, Landroidx/compose/runtime/h0;->J()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 141
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 144
    return-object p0

    .line 145
    :catchall_0
    move-exception p0

    .line 146
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 149
    throw p0
.end method

.method private static final e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 3
    const-string v1, "Unsupported type: "

    .line 5
    const-string v2, ". "

    .line 7
    invoke-static {v1, p0, v2, p1}, Landroidx/camera/core/impl/utils/m;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object p0

    .line 11
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 14
    throw v0
.end method

.method static synthetic f(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p2, p2, 0x2

    .line 3
    if-eqz p2, :cond_0

    .line 5
    const-string p1, "If you wish to display this "

    .line 7
    const-string p2, ", use androidx.compose.foundation.Image."

    .line 9
    invoke-static {p1, p0, p2}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    :cond_0
    invoke-static {p0, p1}, Lcoil3/compose/h;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;

    .line 16
    const/4 p0, 0x0

    .line 17
    throw p0
.end method

.method private static final g(Lcoil3/request/f;)V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lcoil3/request/f;->d()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Lcoil3/request/f$a;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_3

    .line 10
    instance-of v1, v0, Landroidx/compose/ui/graphics/l3;

    .line 12
    const/4 v3, 0x2

    .line 13
    if-nez v1, :cond_2

    .line 15
    instance-of v1, v0, Landroidx/compose/ui/graphics/vector/d;

    .line 17
    if-nez v1, :cond_1

    .line 19
    instance-of v0, v0, Landroidx/compose/ui/graphics/painter/e;

    .line 21
    if-nez v0, :cond_0

    .line 23
    invoke-static {p0}, Lcoil3/compose/i;->b(Lcoil3/request/f;)V

    .line 26
    return-void

    .line 27
    :cond_0
    const-string p0, "Painter"

    .line 29
    invoke-static {p0, v2, v3, v2}, Lcoil3/compose/h;->f(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;

    .line 32
    throw v2

    .line 33
    :cond_1
    const-string p0, "ImageVector"

    .line 35
    invoke-static {p0, v2, v3, v2}, Lcoil3/compose/h;->f(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;

    .line 38
    throw v2

    .line 39
    :cond_2
    const-string p0, "ImageBitmap"

    .line 41
    invoke-static {p0, v2, v3, v2}, Lcoil3/compose/h;->f(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Void;

    .line 44
    throw v2

    .line 45
    :cond_3
    const-string p0, "ImageRequest.Builder"

    .line 47
    const-string v0, "Did you forget to call ImageRequest.Builder.build()?"

    .line 49
    invoke-static {p0, v0}, Lcoil3/compose/h;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Void;

    .line 52
    throw v2
.end method
