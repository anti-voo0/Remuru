.class public final Landroidx/compose/foundation/text/q6;
.super Ljava/lang/Object;
.source "TextDelegate.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegateKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,356:1\n27#2:357\n*S KotlinDebug\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegateKt\n*L\n310#1:357\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0010\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001as\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00160\u00150\u0014H\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "",
        "",
        "a",
        "(F)I",
        "Landroidx/compose/foundation/text/p6;",
        "current",
        "Landroidx/compose/ui/text/f;",
        "text",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/text/font/y$b;",
        "fontFamilyResolver",
        "",
        "softWrap",
        "Landroidx/compose/ui/text/style/z;",
        "overflow",
        "maxLines",
        "minLines",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "b",
        "(Landroidx/compose/foundation/text/p6;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;ZIIILjava/util/List;)Landroidx/compose/foundation/text/p6;",
        "foundation"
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
        "SMAP\nTextDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegateKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,356:1\n27#2:357\n*S KotlinDebug\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegateKt\n*L\n310#1:357\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(F)I
    .locals 2

    .prologue
    .line 1
    float-to-double v0, p0

    .line 2
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 5
    move-result-wide v0

    .line 6
    double-to-float p0, v0

    .line 7
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static final b(Landroidx/compose/foundation/text/p6;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;ZIIILjava/util/List;)Landroidx/compose/foundation/text/p6;
    .locals 12
    .param p0    # Landroidx/compose/foundation/text/p6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/text/font/y$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/p6;",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/v4;",
            "Landroidx/compose/ui/unit/e;",
            "Landroidx/compose/ui/text/font/y$b;",
            "ZIII",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;)",
            "Landroidx/compose/foundation/text/p6;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/p6;->n()Landroidx/compose/ui/text/f;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_6

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/text/p6;->m()Landroidx/compose/ui/text/v4;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_6

    .line 21
    invoke-virtual {p0}, Landroidx/compose/foundation/text/p6;->l()Z

    .line 24
    move-result v0

    .line 25
    move/from16 v6, p5

    .line 27
    if-ne v0, v6, :cond_5

    .line 29
    invoke-virtual {p0}, Landroidx/compose/foundation/text/p6;->i()I

    .line 32
    move-result v0

    .line 33
    move/from16 v7, p6

    .line 35
    if-ne v0, v7, :cond_4

    .line 37
    invoke-virtual {p0}, Landroidx/compose/foundation/text/p6;->e()I

    .line 40
    move-result v0

    .line 41
    move/from16 v4, p7

    .line 43
    if-ne v0, v4, :cond_3

    .line 45
    invoke-virtual {p0}, Landroidx/compose/foundation/text/p6;->g()I

    .line 48
    move-result v0

    .line 49
    move/from16 v5, p8

    .line 51
    if-ne v0, v5, :cond_2

    .line 53
    invoke-virtual {p0}, Landroidx/compose/foundation/text/p6;->a()Landroidx/compose/ui/unit/e;

    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0, p3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_2

    .line 63
    invoke-virtual {p0}, Landroidx/compose/foundation/text/p6;->k()Ljava/util/List;

    .line 66
    move-result-object v0

    .line 67
    move-object/from16 v10, p9

    .line 69
    invoke-static {v0, v10}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_1

    .line 75
    invoke-virtual {p0}, Landroidx/compose/foundation/text/p6;->b()Landroidx/compose/ui/text/font/y$b;

    .line 78
    move-result-object v0

    .line 79
    move-object/from16 v9, p4

    .line 81
    if-eq v0, v9, :cond_0

    .line 83
    goto :goto_4

    .line 84
    :cond_0
    return-object p0

    .line 85
    :cond_1
    move-object/from16 v9, p4

    .line 87
    goto :goto_4

    .line 88
    :cond_2
    move-object/from16 v9, p4

    .line 90
    :goto_0
    move-object/from16 v10, p9

    .line 92
    goto :goto_4

    .line 93
    :cond_3
    move-object/from16 v9, p4

    .line 95
    :goto_1
    move/from16 v5, p8

    .line 97
    goto :goto_0

    .line 98
    :cond_4
    move-object/from16 v9, p4

    .line 100
    :goto_2
    move/from16 v4, p7

    .line 102
    goto :goto_1

    .line 103
    :cond_5
    move-object/from16 v9, p4

    .line 105
    :goto_3
    move/from16 v7, p6

    .line 107
    goto :goto_2

    .line 108
    :cond_6
    move-object/from16 v9, p4

    .line 110
    move/from16 v6, p5

    .line 112
    goto :goto_3

    .line 113
    :goto_4
    new-instance v1, Landroidx/compose/foundation/text/p6;

    .line 115
    const/4 v11, 0x0

    .line 116
    move-object v2, p1

    .line 117
    move-object v3, p2

    .line 118
    move-object v8, p3

    .line 119
    invoke-direct/range {v1 .. v11}, Landroidx/compose/foundation/text/p6;-><init>(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IIZILandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 122
    return-object v1
.end method

.method public static c(Landroidx/compose/foundation/text/p6;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;ZIIILjava/util/List;ILjava/lang/Object;)Landroidx/compose/foundation/text/p6;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p11, p10, 0x20

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p11, :cond_0

    .line 6
    move p5, v0

    .line 7
    :cond_0
    and-int/lit8 p11, p10, 0x40

    .line 9
    if-eqz p11, :cond_1

    .line 11
    sget-object p6, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 13
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 19
    move-result p6

    .line 20
    :cond_1
    and-int/lit16 p11, p10, 0x80

    .line 22
    if-eqz p11, :cond_2

    .line 24
    const p7, 0x7fffffff

    .line 27
    :cond_2
    and-int/lit16 p10, p10, 0x100

    .line 29
    if-eqz p10, :cond_3

    .line 31
    move p8, v0

    .line 32
    :cond_3
    invoke-static/range {p0 .. p9}, Landroidx/compose/foundation/text/q6;->b(Landroidx/compose/foundation/text/p6;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;ZIIILjava/util/List;)Landroidx/compose/foundation/text/p6;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method
