.class public final Landroidx/compose/ui/text/s4;
.super Ljava/lang/Object;
.source "TextPainter.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainterKt\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n1#1,389:1\n249#2,8:390\n257#2,6:403\n249#2,8:409\n257#2,6:422\n249#2,8:428\n257#2:441\n259#2,4:445\n249#2,8:449\n257#2,6:462\n65#3:398\n69#3:401\n65#3:417\n69#3:420\n65#3:436\n69#3:439\n65#3:457\n69#3:460\n65#3:479\n69#3:495\n60#4:399\n70#4:402\n60#4:418\n70#4:421\n60#4:437\n70#4:440\n60#4:458\n70#4:461\n85#4:469\n90#4:471\n60#4:474\n60#4:477\n60#4:482\n70#4:490\n70#4:493\n70#4:498\n23#5:400\n23#5:419\n23#5:438\n23#5:459\n23#5:475\n23#5:478\n27#5:480\n23#5,5:483\n23#5:491\n23#5:494\n27#5:496\n23#5,5:499\n640#6:442\n646#6:443\n635#6:444\n54#7:468\n59#7:470\n141#8:472\n141#8:488\n57#9:473\n57#9:476\n57#9:481\n61#9:489\n61#9:492\n61#9:497\n*S KotlinDebug\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainterKt\n*L\n168#1:390,8\n168#1:403,6\n231#1:409,8\n231#1:422,6\n271#1:428,8\n271#1:441\n271#1:445,4\n331#1:449,8\n331#1:462,6\n169#1:398\n169#1:401\n232#1:417\n232#1:420\n272#1:436\n272#1:439\n332#1:457\n332#1:460\n368#1:479\n380#1:495\n169#1:399\n169#1:402\n232#1:418\n232#1:421\n272#1:437\n272#1:440\n332#1:458\n332#1:461\n355#1:469\n356#1:471\n365#1:474\n368#1:477\n370#1:482\n377#1:490\n380#1:493\n382#1:498\n169#1:400\n232#1:419\n272#1:438\n332#1:459\n365#1:475\n368#1:478\n368#1:480\n370#1:483,5\n377#1:491\n380#1:494\n380#1:496\n382#1:499,5\n278#1:442\n291#1:443\n291#1:444\n355#1:468\n356#1:470\n365#1:472\n377#1:488\n365#1:473\n368#1:476\n370#1:481\n377#1:489\n380#1:492\n382#1:497\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a}\u0010\u0018\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0014\u0008\u0002\u0010\u0012\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001ag\u0010\u001b\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00132\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001ae\u0010)\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0008\u0008\u0002\u0010 \u001a\u00020\u001f2\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\"\u001a\u00020!2\n\u0008\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\u0008\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\u0008\u0002\u0010(\u001a\u0004\u0018\u00010\'2\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008)\u0010*\u001ac\u0010-\u001a\u00020\u0017*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020+2\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\"\u001a\u00020!2\n\u0008\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\u0008\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\u0008\u0002\u0010(\u001a\u0004\u0018\u00010\'2\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u0015\u00a2\u0006\u0004\u0008-\u0010.\u001a\u001b\u00100\u001a\u00020\u0017*\u00020/2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u00080\u00101\u001a#\u00103\u001a\u000202*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u00083\u00104\u00a8\u00065"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Landroidx/compose/ui/text/o4;",
        "textMeasurer",
        "Landroidx/compose/ui/text/f;",
        "text",
        "Lo0/g;",
        "topLeft",
        "Landroidx/compose/ui/text/v4;",
        "style",
        "Landroidx/compose/ui/text/style/z;",
        "overflow",
        "",
        "softWrap",
        "",
        "maxLines",
        "",
        "Landroidx/compose/ui/text/f$e;",
        "Landroidx/compose/ui/text/w0;",
        "placeholders",
        "Lo0/n;",
        "size",
        "Landroidx/compose/ui/graphics/n1;",
        "blendMode",
        "",
        "b",
        "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/o4;Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/v4;IZILjava/util/List;JI)V",
        "",
        "f",
        "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/o4;Ljava/lang/String;JLandroidx/compose/ui/text/v4;IZIJI)V",
        "Landroidx/compose/ui/text/m4;",
        "textLayoutResult",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "",
        "alpha",
        "Landroidx/compose/ui/graphics/h5;",
        "shadow",
        "Landroidx/compose/ui/text/style/n;",
        "textDecoration",
        "Landroidx/compose/ui/graphics/drawscope/i;",
        "drawStyle",
        "h",
        "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;JJFLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V",
        "Landroidx/compose/ui/graphics/x1;",
        "brush",
        "d",
        "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;Landroidx/compose/ui/graphics/x1;JFLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V",
        "Landroidx/compose/ui/graphics/drawscope/j;",
        "a",
        "(Landroidx/compose/ui/graphics/drawscope/j;Landroidx/compose/ui/text/m4;)V",
        "Landroidx/compose/ui/unit/c;",
        "j",
        "(Landroidx/compose/ui/graphics/drawscope/f;JJ)J",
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
        "SMAP\nTextPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainterKt\n+ 2 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 7 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n1#1,389:1\n249#2,8:390\n257#2,6:403\n249#2,8:409\n257#2,6:422\n249#2,8:428\n257#2:441\n259#2,4:445\n249#2,8:449\n257#2,6:462\n65#3:398\n69#3:401\n65#3:417\n69#3:420\n65#3:436\n69#3:439\n65#3:457\n69#3:460\n65#3:479\n69#3:495\n60#4:399\n70#4:402\n60#4:418\n70#4:421\n60#4:437\n70#4:440\n60#4:458\n70#4:461\n85#4:469\n90#4:471\n60#4:474\n60#4:477\n60#4:482\n70#4:490\n70#4:493\n70#4:498\n23#5:400\n23#5:419\n23#5:438\n23#5:459\n23#5:475\n23#5:478\n27#5:480\n23#5,5:483\n23#5:491\n23#5:494\n27#5:496\n23#5,5:499\n640#6:442\n646#6:443\n635#6:444\n54#7:468\n59#7:470\n141#8:472\n141#8:488\n57#9:473\n57#9:476\n57#9:481\n61#9:489\n61#9:492\n61#9:497\n*S KotlinDebug\n*F\n+ 1 TextPainter.kt\nandroidx/compose/ui/text/TextPainterKt\n*L\n168#1:390,8\n168#1:403,6\n231#1:409,8\n231#1:422,6\n271#1:428,8\n271#1:441\n271#1:445,4\n331#1:449,8\n331#1:462,6\n169#1:398\n169#1:401\n232#1:417\n232#1:420\n272#1:436\n272#1:439\n332#1:457\n332#1:460\n368#1:479\n380#1:495\n169#1:399\n169#1:402\n232#1:418\n232#1:421\n272#1:437\n272#1:440\n332#1:458\n332#1:461\n355#1:469\n356#1:471\n365#1:474\n368#1:477\n370#1:482\n377#1:490\n380#1:493\n382#1:498\n169#1:400\n232#1:419\n272#1:438\n332#1:459\n365#1:475\n368#1:478\n368#1:480\n370#1:483,5\n377#1:491\n380#1:494\n380#1:496\n382#1:499,5\n278#1:442\n291#1:443\n291#1:444\n355#1:468\n356#1:470\n365#1:472\n377#1:488\n365#1:473\n368#1:476\n370#1:481\n377#1:489\n380#1:492\n382#1:497\n*E\n"
    }
.end annotation


# direct methods
.method private static final a(Landroidx/compose/ui/graphics/drawscope/j;Landroidx/compose/ui/text/m4;)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->i()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->h()I

    .line 14
    move-result v0

    .line 15
    sget-object v1, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    invoke-static {}, Landroidx/compose/ui/text/style/z;->e()I

    .line 23
    move-result v1

    .line 24
    if-ne v0, v1, :cond_0

    .line 26
    return-void

    .line 27
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->C()J

    .line 30
    move-result-wide v0

    .line 31
    const/16 v2, 0x20

    .line 33
    shr-long/2addr v0, v2

    .line 34
    long-to-int v0, v0

    .line 35
    int-to-float v4, v0

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->C()J

    .line 39
    move-result-wide v0

    .line 40
    const-wide v2, 0xffffffffL

    .line 45
    and-long/2addr v0, v2

    .line 46
    long-to-int p1, v0

    .line 47
    int-to-float v5, p1

    .line 48
    const/16 v7, 0x10

    .line 50
    const/4 v8, 0x0

    .line 51
    const/4 v2, 0x0

    .line 52
    const/4 v3, 0x0

    .line 53
    const/4 v6, 0x0

    .line 54
    move-object v1, p0

    .line 55
    invoke-static/range {v1 .. v8}, Landroidx/compose/ui/graphics/drawscope/j;->l(Landroidx/compose/ui/graphics/drawscope/j;FFFFIILjava/lang/Object;)V

    .line 58
    :cond_1
    return-void
.end method

.method public static final b(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/o4;Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/v4;IZILjava/util/List;JI)V
    .locals 17
    .param p0    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/o4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/v4;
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
            "Landroidx/compose/ui/graphics/drawscope/f;",
            "Landroidx/compose/ui/text/o4;",
            "Landroidx/compose/ui/text/f;",
            "J",
            "Landroidx/compose/ui/text/v4;",
            "IZI",
            "Ljava/util/List<",
            "Landroidx/compose/ui/text/f$e<",
            "Landroidx/compose/ui/text/w0;",
            ">;>;JI)V"
        }
    .end annotation

    .prologue
    .line 1
    move-wide/from16 v0, p3

    .line 3
    move-object/from16 v12, p0

    .line 5
    move-wide/from16 v2, p10

    .line 7
    invoke-static {v12, v2, v3, v0, v1}, Landroidx/compose/ui/text/s4;->j(Landroidx/compose/ui/graphics/drawscope/f;JJ)J

    .line 10
    move-result-wide v9

    .line 11
    invoke-interface {v12}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 14
    move-result-object v11

    .line 15
    const/4 v13, 0x0

    .line 16
    const/4 v14, 0x0

    .line 17
    const/16 v15, 0x600

    .line 19
    const/16 v16, 0x0

    .line 21
    move-object/from16 v2, p1

    .line 23
    move-object/from16 v3, p2

    .line 25
    move-object/from16 v4, p5

    .line 27
    move/from16 v5, p6

    .line 29
    move/from16 v6, p7

    .line 31
    move/from16 v7, p8

    .line 33
    move-object/from16 v8, p9

    .line 35
    invoke-static/range {v2 .. v16}, Landroidx/compose/ui/text/o4;->d(Landroidx/compose/ui/text/o4;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IZILjava/util/List;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;ZILjava/lang/Object;)Landroidx/compose/ui/text/m4;

    .line 38
    move-result-object v2

    .line 39
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 42
    move-result-object v3

    .line 43
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 46
    move-result-wide v4

    .line 47
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 50
    move-result-object v6

    .line 51
    invoke-interface {v6}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 54
    :try_start_0
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 57
    move-result-object v6

    .line 58
    const/16 v7, 0x20

    .line 60
    shr-long v7, v0, v7

    .line 62
    long-to-int v7, v7

    .line 63
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 66
    move-result v7

    .line 67
    const-wide v8, 0xffffffffL

    .line 72
    and-long/2addr v0, v8

    .line 73
    long-to-int v0, v0

    .line 74
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 77
    move-result v0

    .line 78
    invoke-interface {v6, v7, v0}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 81
    invoke-static {v6, v2}, Landroidx/compose/ui/text/s4;->a(Landroidx/compose/ui/graphics/drawscope/j;Landroidx/compose/ui/text/m4;)V

    .line 84
    invoke-virtual {v2}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 87
    move-result-object v0

    .line 88
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 91
    move-result-object v1

    .line 92
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 95
    move-result-object v1

    .line 96
    const/4 v2, 0x0

    .line 97
    const/4 v6, 0x0

    .line 98
    const/16 v7, 0x1e

    .line 100
    const/4 v8, 0x0

    .line 101
    const-wide/16 v9, 0x0

    .line 103
    const/4 v11, 0x0

    .line 104
    move/from16 p7, p12

    .line 106
    move-object/from16 p0, v0

    .line 108
    move-object/from16 p1, v1

    .line 110
    move-object/from16 p5, v2

    .line 112
    move-object/from16 p6, v6

    .line 114
    move/from16 p8, v7

    .line 116
    move-object/from16 p9, v8

    .line 118
    move-wide/from16 p2, v9

    .line 120
    move-object/from16 p4, v11

    .line 122
    invoke-static/range {p0 .. p9}, Landroidx/compose/ui/text/g0;->P(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 125
    invoke-static {v3, v4, v5}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 128
    return-void

    .line 129
    :catchall_0
    move-exception v0

    .line 130
    invoke-static {v3, v4, v5}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 133
    throw v0
.end method

.method public static c(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/o4;Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/v4;IZILjava/util/List;JIILjava/lang/Object;)V
    .locals 16

    .prologue
    .line 1
    move/from16 v0, p13

    .line 3
    and-int/lit8 v1, v0, 0x4

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->c()J

    .line 15
    move-result-wide v1

    .line 16
    move-wide v6, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-wide/from16 v6, p3

    .line 20
    :goto_0
    and-int/lit8 v1, v0, 0x8

    .line 22
    if-eqz v1, :cond_1

    .line 24
    sget-object v1, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 32
    move-result-object v1

    .line 33
    move-object v8, v1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-object/from16 v8, p5

    .line 37
    :goto_1
    and-int/lit8 v1, v0, 0x10

    .line 39
    if-eqz v1, :cond_2

    .line 41
    sget-object v1, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 49
    move-result v1

    .line 50
    move v9, v1

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    move/from16 v9, p6

    .line 54
    :goto_2
    and-int/lit8 v1, v0, 0x20

    .line 56
    if-eqz v1, :cond_3

    .line 58
    const/4 v1, 0x1

    .line 59
    move v10, v1

    .line 60
    goto :goto_3

    .line 61
    :cond_3
    move/from16 v10, p7

    .line 63
    :goto_3
    and-int/lit8 v1, v0, 0x40

    .line 65
    if-eqz v1, :cond_4

    .line 67
    const v1, 0x7fffffff

    .line 70
    move v11, v1

    .line 71
    goto :goto_4

    .line 72
    :cond_4
    move/from16 v11, p8

    .line 74
    :goto_4
    and-int/lit16 v1, v0, 0x80

    .line 76
    if-eqz v1, :cond_5

    .line 78
    sget-object v1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 80
    move-object v12, v1

    .line 81
    goto :goto_5

    .line 82
    :cond_5
    move-object/from16 v12, p9

    .line 84
    :goto_5
    and-int/lit16 v1, v0, 0x100

    .line 86
    if-eqz v1, :cond_6

    .line 88
    sget-object v1, Lo0/n;->b:Lo0/n$a;

    .line 90
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    invoke-static {}, Lo0/n;->a()J

    .line 96
    move-result-wide v1

    .line 97
    move-wide v13, v1

    .line 98
    goto :goto_6

    .line 99
    :cond_6
    move-wide/from16 v13, p10

    .line 101
    :goto_6
    and-int/lit16 v0, v0, 0x200

    .line 103
    if-eqz v0, :cond_7

    .line 105
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 107
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 110
    move-result v0

    .line 111
    move v15, v0

    .line 112
    :goto_7
    move-object/from16 v3, p0

    .line 114
    move-object/from16 v4, p1

    .line 116
    move-object/from16 v5, p2

    .line 118
    goto :goto_8

    .line 119
    :cond_7
    move/from16 v15, p12

    .line 121
    goto :goto_7

    .line 122
    :goto_8
    invoke-static/range {v3 .. v15}, Landroidx/compose/ui/text/s4;->b(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/o4;Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/v4;IZILjava/util/List;JI)V

    .line 125
    return-void
.end method

.method public static final d(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;Landroidx/compose/ui/graphics/x1;JFLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V
    .locals 12
    .param p0    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/h5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/text/style/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p6, :cond_0

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->N()Landroidx/compose/ui/graphics/h5;

    .line 14
    move-result-object v0

    .line 15
    move-object v5, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object/from16 v5, p6

    .line 19
    :goto_0
    if-nez p7, :cond_1

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->S()Landroidx/compose/ui/text/style/n;

    .line 32
    move-result-object v0

    .line 33
    move-object v6, v0

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-object/from16 v6, p7

    .line 37
    :goto_1
    if-nez p8, :cond_2

    .line 39
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->u()Landroidx/compose/ui/graphics/drawscope/i;

    .line 50
    move-result-object v0

    .line 51
    move-object v7, v0

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    move-object/from16 v7, p8

    .line 55
    :goto_2
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 58
    move-result-object v9

    .line 59
    invoke-interface {v9}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 62
    move-result-wide v10

    .line 63
    invoke-interface {v9}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 66
    move-result-object v0

    .line 67
    invoke-interface {v0}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 70
    :try_start_0
    invoke-interface {v9}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 73
    move-result-object v0

    .line 74
    const/16 v1, 0x20

    .line 76
    shr-long v1, p3, v1

    .line 78
    long-to-int v1, v1

    .line 79
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 82
    move-result v1

    .line 83
    const-wide v2, 0xffffffffL

    .line 88
    and-long/2addr v2, p3

    .line 89
    long-to-int v2, v2

    .line 90
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 93
    move-result v2

    .line 94
    invoke-interface {v0, v1, v2}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 97
    invoke-static {v0, p1}, Landroidx/compose/ui/text/s4;->a(Landroidx/compose/ui/graphics/drawscope/j;Landroidx/compose/ui/text/m4;)V

    .line 100
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 103
    move-result-object v1

    .line 104
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 107
    move-result-object p0

    .line 108
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 111
    move-result-object v2

    .line 112
    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->isNaN(F)Z

    .line 115
    move-result p0

    .line 116
    if-nez p0, :cond_3

    .line 118
    move/from16 v4, p5

    .line 120
    goto :goto_3

    .line 121
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 124
    move-result-object p0

    .line 125
    invoke-virtual {p0}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 128
    move-result-object p0

    .line 129
    invoke-virtual {p0}, Landroidx/compose/ui/text/v4;->p()F

    .line 132
    move-result p0

    .line 133
    move v4, p0

    .line 134
    :goto_3
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    move-object v3, p2

    .line 138
    move/from16 v8, p9

    .line 140
    invoke-static/range {v1 .. v8}, Landroidx/compose/ui/text/platform/e;->a(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 143
    invoke-static {v9, v10, v11}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 146
    return-void

    .line 147
    :catchall_0
    move-exception v0

    .line 148
    move-object p0, v0

    .line 149
    invoke-static {v9, v10, v11}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 152
    throw p0
.end method

.method public static e(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;Landroidx/compose/ui/graphics/x1;JFLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V
    .locals 13

    .prologue
    .line 1
    move/from16 v0, p10

    .line 3
    and-int/lit8 v1, v0, 0x4

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->c()J

    .line 15
    move-result-wide v1

    .line 16
    move-wide v6, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-wide/from16 v6, p3

    .line 20
    :goto_0
    and-int/lit8 v1, v0, 0x8

    .line 22
    if-eqz v1, :cond_1

    .line 24
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 26
    move v8, v1

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move/from16 v8, p5

    .line 30
    :goto_1
    and-int/lit8 v1, v0, 0x10

    .line 32
    const/4 v2, 0x0

    .line 33
    if-eqz v1, :cond_2

    .line 35
    move-object v9, v2

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    move-object/from16 v9, p6

    .line 39
    :goto_2
    and-int/lit8 v1, v0, 0x20

    .line 41
    if-eqz v1, :cond_3

    .line 43
    move-object v10, v2

    .line 44
    goto :goto_3

    .line 45
    :cond_3
    move-object/from16 v10, p7

    .line 47
    :goto_3
    and-int/lit8 v1, v0, 0x40

    .line 49
    if-eqz v1, :cond_4

    .line 51
    move-object v11, v2

    .line 52
    goto :goto_4

    .line 53
    :cond_4
    move-object/from16 v11, p8

    .line 55
    :goto_4
    and-int/lit16 v0, v0, 0x80

    .line 57
    if-eqz v0, :cond_5

    .line 59
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 61
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 64
    move-result v0

    .line 65
    move v12, v0

    .line 66
    :goto_5
    move-object v3, p0

    .line 67
    move-object v4, p1

    .line 68
    move-object v5, p2

    .line 69
    goto :goto_6

    .line 70
    :cond_5
    move/from16 v12, p9

    .line 72
    goto :goto_5

    .line 73
    :goto_6
    invoke-static/range {v3 .. v12}, Landroidx/compose/ui/text/s4;->d(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;Landroidx/compose/ui/graphics/x1;JFLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V

    .line 76
    return-void
.end method

.method public static final f(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/o4;Ljava/lang/String;JLandroidx/compose/ui/text/v4;IZIJI)V
    .locals 17
    .param p0    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/o4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/text/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    move-wide/from16 v0, p3

    .line 3
    new-instance v3, Landroidx/compose/ui/text/f;

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v4, 0x2

    .line 7
    move-object/from16 v5, p2

    .line 9
    invoke-direct {v3, v5, v2, v4, v2}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    move-object/from16 v12, p0

    .line 14
    move-wide/from16 v4, p9

    .line 16
    invoke-static {v12, v4, v5, v0, v1}, Landroidx/compose/ui/text/s4;->j(Landroidx/compose/ui/graphics/drawscope/f;JJ)J

    .line 19
    move-result-wide v9

    .line 20
    invoke-interface {v12}, Landroidx/compose/ui/graphics/drawscope/f;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 23
    move-result-object v11

    .line 24
    const/4 v13, 0x0

    .line 25
    const/4 v14, 0x0

    .line 26
    const/4 v8, 0x0

    .line 27
    const/16 v15, 0x620

    .line 29
    const/16 v16, 0x0

    .line 31
    move-object/from16 v2, p1

    .line 33
    move-object/from16 v4, p5

    .line 35
    move/from16 v5, p6

    .line 37
    move/from16 v6, p7

    .line 39
    move/from16 v7, p8

    .line 41
    invoke-static/range {v2 .. v16}, Landroidx/compose/ui/text/o4;->d(Landroidx/compose/ui/text/o4;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;IZILjava/util/List;JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;ZILjava/lang/Object;)Landroidx/compose/ui/text/m4;

    .line 44
    move-result-object v2

    .line 45
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 48
    move-result-object v3

    .line 49
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 52
    move-result-wide v4

    .line 53
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 56
    move-result-object v6

    .line 57
    invoke-interface {v6}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 60
    :try_start_0
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 63
    move-result-object v6

    .line 64
    const/16 v7, 0x20

    .line 66
    shr-long v7, v0, v7

    .line 68
    long-to-int v7, v7

    .line 69
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 72
    move-result v7

    .line 73
    const-wide v8, 0xffffffffL

    .line 78
    and-long/2addr v0, v8

    .line 79
    long-to-int v0, v0

    .line 80
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 83
    move-result v0

    .line 84
    invoke-interface {v6, v7, v0}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 87
    invoke-static {v6, v2}, Landroidx/compose/ui/text/s4;->a(Landroidx/compose/ui/graphics/drawscope/j;Landroidx/compose/ui/text/m4;)V

    .line 90
    invoke-virtual {v2}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 93
    move-result-object v0

    .line 94
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 97
    move-result-object v1

    .line 98
    invoke-interface {v1}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 101
    move-result-object v1

    .line 102
    const/4 v2, 0x0

    .line 103
    const/4 v6, 0x0

    .line 104
    const/16 v7, 0x1e

    .line 106
    const/4 v8, 0x0

    .line 107
    const-wide/16 v9, 0x0

    .line 109
    const/4 v11, 0x0

    .line 110
    move/from16 p7, p11

    .line 112
    move-object/from16 p0, v0

    .line 114
    move-object/from16 p1, v1

    .line 116
    move-object/from16 p5, v2

    .line 118
    move-object/from16 p6, v6

    .line 120
    move/from16 p8, v7

    .line 122
    move-object/from16 p9, v8

    .line 124
    move-wide/from16 p2, v9

    .line 126
    move-object/from16 p4, v11

    .line 128
    invoke-static/range {p0 .. p9}, Landroidx/compose/ui/text/g0;->P(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 131
    invoke-static {v3, v4, v5}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 134
    return-void

    .line 135
    :catchall_0
    move-exception v0

    .line 136
    invoke-static {v3, v4, v5}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 139
    throw v0
.end method

.method public static g(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/o4;Ljava/lang/String;JLandroidx/compose/ui/text/v4;IZIJIILjava/lang/Object;)V
    .locals 15

    .prologue
    .line 1
    move/from16 v0, p12

    .line 3
    and-int/lit8 v1, v0, 0x4

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->c()J

    .line 15
    move-result-wide v1

    .line 16
    move-wide v6, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-wide/from16 v6, p3

    .line 20
    :goto_0
    and-int/lit8 v1, v0, 0x8

    .line 22
    if-eqz v1, :cond_1

    .line 24
    sget-object v1, Landroidx/compose/ui/text/v4;->d:Landroidx/compose/ui/text/v4$a;

    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Landroidx/compose/ui/text/v4;->a()Landroidx/compose/ui/text/v4;

    .line 32
    move-result-object v1

    .line 33
    move-object v8, v1

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move-object/from16 v8, p5

    .line 37
    :goto_1
    and-int/lit8 v1, v0, 0x10

    .line 39
    if-eqz v1, :cond_2

    .line 41
    sget-object v1, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 43
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/text/style/z;->a()I

    .line 49
    move-result v1

    .line 50
    move v9, v1

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    move/from16 v9, p6

    .line 54
    :goto_2
    and-int/lit8 v1, v0, 0x20

    .line 56
    if-eqz v1, :cond_3

    .line 58
    const/4 v1, 0x1

    .line 59
    move v10, v1

    .line 60
    goto :goto_3

    .line 61
    :cond_3
    move/from16 v10, p7

    .line 63
    :goto_3
    and-int/lit8 v1, v0, 0x40

    .line 65
    if-eqz v1, :cond_4

    .line 67
    const v1, 0x7fffffff

    .line 70
    move v11, v1

    .line 71
    goto :goto_4

    .line 72
    :cond_4
    move/from16 v11, p8

    .line 74
    :goto_4
    and-int/lit16 v1, v0, 0x80

    .line 76
    if-eqz v1, :cond_5

    .line 78
    sget-object v1, Lo0/n;->b:Lo0/n$a;

    .line 80
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    invoke-static {}, Lo0/n;->a()J

    .line 86
    move-result-wide v1

    .line 87
    move-wide v12, v1

    .line 88
    goto :goto_5

    .line 89
    :cond_5
    move-wide/from16 v12, p9

    .line 91
    :goto_5
    and-int/lit16 v0, v0, 0x100

    .line 93
    if-eqz v0, :cond_6

    .line 95
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 97
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 100
    move-result v0

    .line 101
    move v14, v0

    .line 102
    :goto_6
    move-object v3, p0

    .line 103
    move-object/from16 v4, p1

    .line 105
    move-object/from16 v5, p2

    .line 107
    goto :goto_7

    .line 108
    :cond_6
    move/from16 v14, p11

    .line 110
    goto :goto_6

    .line 111
    :goto_7
    invoke-static/range {v3 .. v14}, Landroidx/compose/ui/text/s4;->f(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/o4;Ljava/lang/String;JLandroidx/compose/ui/text/v4;IZIJI)V

    .line 114
    return-void
.end method

.method public static final h(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;JJFLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V
    .locals 10
    .param p0    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/ui/graphics/h5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/ui/text/style/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/ui/graphics/drawscope/i;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p7, :cond_0

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/text/v4;->N()Landroidx/compose/ui/graphics/h5;

    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object/from16 v0, p7

    .line 18
    :goto_0
    if-nez p8, :cond_1

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroidx/compose/ui/text/v4;->S()Landroidx/compose/ui/text/style/n;

    .line 31
    move-result-object v1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move-object/from16 v1, p8

    .line 35
    :goto_1
    if-nez p9, :cond_2

    .line 37
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v2}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v2}, Landroidx/compose/ui/text/v4;->u()Landroidx/compose/ui/graphics/drawscope/i;

    .line 48
    move-result-object v2

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    move-object/from16 v2, p9

    .line 52
    :goto_2
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 55
    move-result-object v3

    .line 56
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 59
    move-result-wide v4

    .line 60
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 63
    move-result-object v6

    .line 64
    invoke-interface {v6}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 67
    :try_start_0
    invoke-interface {v3}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 70
    move-result-object v6

    .line 71
    const/16 v7, 0x20

    .line 73
    shr-long v7, p4, v7

    .line 75
    long-to-int v7, v7

    .line 76
    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 79
    move-result v7

    .line 80
    const-wide v8, 0xffffffffL

    .line 85
    and-long/2addr v8, p4

    .line 86
    long-to-int v8, v8

    .line 87
    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 90
    move-result v8

    .line 91
    invoke-interface {v6, v7, v8}, Landroidx/compose/ui/graphics/drawscope/j;->c(FF)V

    .line 94
    invoke-static {v6, p1}, Landroidx/compose/ui/text/s4;->a(Landroidx/compose/ui/graphics/drawscope/j;Landroidx/compose/ui/text/m4;)V

    .line 97
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 100
    move-result-object v6

    .line 101
    invoke-virtual {v6}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 104
    move-result-object v6

    .line 105
    invoke-virtual {v6}, Landroidx/compose/ui/text/v4;->s()Landroidx/compose/ui/graphics/x1;

    .line 108
    move-result-object v6

    .line 109
    const-wide/16 v7, 0x10

    .line 111
    if-eqz v6, :cond_4

    .line 113
    cmp-long v9, p2, v7

    .line 115
    if-nez v9, :cond_4

    .line 117
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 120
    move-result-object p2

    .line 121
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 124
    move-result-object p0

    .line 125
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 128
    move-result-object p0

    .line 129
    invoke-static/range {p6 .. p6}, Ljava/lang/Float;->isNaN(F)Z

    .line 132
    move-result p3

    .line 133
    if-nez p3, :cond_3

    .line 135
    move/from16 p3, p6

    .line 137
    goto :goto_3

    .line 138
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 145
    move-result-object p1

    .line 146
    invoke-virtual {p1}, Landroidx/compose/ui/text/v4;->p()F

    .line 149
    move-result p1

    .line 150
    move p3, p1

    .line 151
    :goto_3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    move-object p1, p0

    .line 155
    move-object p0, p2

    .line 156
    move/from16 p7, p10

    .line 158
    move-object p4, v0

    .line 159
    move-object p5, v1

    .line 160
    move-object/from16 p6, v2

    .line 162
    move-object p2, v6

    .line 163
    invoke-static/range {p0 .. p7}, Landroidx/compose/ui/text/platform/e;->a(Landroidx/compose/ui/text/g0;Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V

    .line 166
    goto :goto_6

    .line 167
    :catchall_0
    move-exception v0

    .line 168
    move-object p0, v0

    .line 169
    goto :goto_7

    .line 170
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 173
    move-result-object v6

    .line 174
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 177
    move-result-object p0

    .line 178
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 181
    move-result-object p0

    .line 182
    cmp-long v7, p2, v7

    .line 184
    if-eqz v7, :cond_5

    .line 186
    :goto_4
    move/from16 p1, p6

    .line 188
    goto :goto_5

    .line 189
    :cond_5
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 192
    move-result-object p1

    .line 193
    invoke-virtual {p1}, Landroidx/compose/ui/text/l4;->m()Landroidx/compose/ui/text/v4;

    .line 196
    move-result-object p1

    .line 197
    invoke-virtual {p1}, Landroidx/compose/ui/text/v4;->t()J

    .line 200
    move-result-wide p2

    .line 201
    goto :goto_4

    .line 202
    :goto_5
    invoke-static {p2, p3, p1}, Landroidx/compose/ui/text/style/q;->c(JF)J

    .line 205
    move-result-wide p2

    .line 206
    move-object p1, p0

    .line 207
    move/from16 p7, p10

    .line 209
    move-object p4, v0

    .line 210
    move-object p5, v1

    .line 211
    move-object/from16 p6, v2

    .line 213
    move-object p0, v6

    .line 214
    invoke-virtual/range {p0 .. p7}, Landroidx/compose/ui/text/g0;->O(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 217
    :goto_6
    invoke-static {v3, v4, v5}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 220
    return-void

    .line 221
    :goto_7
    invoke-static {v3, v4, v5}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 224
    throw p0
.end method

.method public static i(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;JJFLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;IILjava/lang/Object;)V
    .locals 10

    .prologue
    .line 1
    move/from16 v0, p11

    .line 3
    and-int/lit8 v1, v0, 0x2

    .line 5
    if-eqz v1, :cond_0

    .line 7
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 15
    move-result-wide v1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-wide v1, p2

    .line 18
    :goto_0
    and-int/lit8 v3, v0, 0x4

    .line 20
    if-eqz v3, :cond_1

    .line 22
    sget-object v3, Lo0/g;->b:Lo0/g$a;

    .line 24
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Lo0/g;->c()J

    .line 30
    move-result-wide v3

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move-wide v3, p4

    .line 33
    :goto_1
    and-int/lit8 v5, v0, 0x8

    .line 35
    if-eqz v5, :cond_2

    .line 37
    const/high16 v5, 0x7fc00000    # Float.NaN

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move/from16 v5, p6

    .line 42
    :goto_2
    and-int/lit8 v6, v0, 0x10

    .line 44
    const/4 v7, 0x0

    .line 45
    if-eqz v6, :cond_3

    .line 47
    move-object v6, v7

    .line 48
    goto :goto_3

    .line 49
    :cond_3
    move-object/from16 v6, p7

    .line 51
    :goto_3
    and-int/lit8 v8, v0, 0x20

    .line 53
    if-eqz v8, :cond_4

    .line 55
    move-object v8, v7

    .line 56
    goto :goto_4

    .line 57
    :cond_4
    move-object/from16 v8, p8

    .line 59
    :goto_4
    and-int/lit8 v9, v0, 0x40

    .line 61
    if-eqz v9, :cond_5

    .line 63
    goto :goto_5

    .line 64
    :cond_5
    move-object/from16 v7, p9

    .line 66
    :goto_5
    and-int/lit16 v0, v0, 0x80

    .line 68
    if-eqz v0, :cond_6

    .line 70
    sget-object v0, Landroidx/compose/ui/graphics/drawscope/f;->R:Landroidx/compose/ui/graphics/drawscope/f$a;

    .line 72
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/drawscope/f$a;->a()I

    .line 75
    move-result v0

    .line 76
    move/from16 p12, v0

    .line 78
    :goto_6
    move-object p2, p0

    .line 79
    move-object p3, p1

    .line 80
    move-wide p4, v1

    .line 81
    move-wide/from16 p6, v3

    .line 83
    move/from16 p8, v5

    .line 85
    move-object/from16 p9, v6

    .line 87
    move-object/from16 p11, v7

    .line 89
    move-object/from16 p10, v8

    .line 91
    goto :goto_7

    .line 92
    :cond_6
    move/from16 p12, p10

    .line 94
    goto :goto_6

    .line 95
    :goto_7
    invoke-static/range {p2 .. p12}, Landroidx/compose/ui/text/s4;->h(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/text/m4;JJFLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V

    .line 98
    return-void
.end method

.method private static final j(Landroidx/compose/ui/graphics/drawscope/f;JJ)J
    .locals 8

    .prologue
    .line 1
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 6
    cmp-long v0, p1, v0

    .line 8
    const/4 v1, 0x0

    .line 9
    const/16 v2, 0x20

    .line 11
    if-nez v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    shr-long v3, p1, v2

    .line 16
    long-to-int v3, v3

    .line 17
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    move-result v3

    .line 21
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 24
    move-result v3

    .line 25
    if-eqz v3, :cond_2

    .line 27
    :goto_0
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 30
    move-result-wide v3

    .line 31
    shr-long/2addr v3, v2

    .line 32
    long-to-int v3, v3

    .line 33
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 36
    move-result v3

    .line 37
    shr-long v4, p3, v2

    .line 39
    long-to-int v2, v4

    .line 40
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 43
    move-result v2

    .line 44
    sub-float/2addr v3, v2

    .line 45
    float-to-double v2, v3

    .line 46
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 49
    move-result-wide v2

    .line 50
    double-to-float v2, v2

    .line 51
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 54
    move-result v2

    .line 55
    if-gez v2, :cond_1

    .line 57
    move v2, v1

    .line 58
    :cond_1
    move v3, v2

    .line 59
    move v2, v1

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    shr-long v2, p1, v2

    .line 63
    long-to-int v2, v2

    .line 64
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 67
    move-result v2

    .line 68
    float-to-double v2, v2

    .line 69
    invoke-static {v2, v3}, Ljava/lang/Math;->ceil(D)D

    .line 72
    move-result-wide v2

    .line 73
    double-to-float v2, v2

    .line 74
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 77
    move-result v2

    .line 78
    move v3, v2

    .line 79
    :goto_1
    const-wide v4, 0xffffffffL

    .line 84
    if-nez v0, :cond_3

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    and-long v6, p1, v4

    .line 89
    long-to-int v0, v6

    .line 90
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 93
    move-result v0

    .line 94
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_4

    .line 100
    :goto_2
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 103
    move-result-wide p0

    .line 104
    and-long/2addr p0, v4

    .line 105
    long-to-int p0, p0

    .line 106
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 109
    move-result p0

    .line 110
    and-long p1, p3, v4

    .line 112
    long-to-int p1, p1

    .line 113
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 116
    move-result p1

    .line 117
    sub-float/2addr p0, p1

    .line 118
    float-to-double p0, p0

    .line 119
    invoke-static {p0, p1}, Ljava/lang/Math;->ceil(D)D

    .line 122
    move-result-wide p0

    .line 123
    double-to-float p0, p0

    .line 124
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 127
    move-result p0

    .line 128
    if-gez p0, :cond_5

    .line 130
    goto :goto_3

    .line 131
    :cond_4
    and-long p0, p1, v4

    .line 133
    long-to-int p0, p0

    .line 134
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 137
    move-result p0

    .line 138
    float-to-double p0, p0

    .line 139
    invoke-static {p0, p1}, Ljava/lang/Math;->ceil(D)D

    .line 142
    move-result-wide p0

    .line 143
    double-to-float p0, p0

    .line 144
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 147
    move-result v1

    .line 148
    :goto_3
    move p0, v1

    .line 149
    :cond_5
    invoke-static {v2, v3, v1, p0}, Landroidx/compose/ui/unit/d;->a(IIII)J

    .line 152
    move-result-wide p0

    .line 153
    return-wide p0
.end method
