.class public final Lo0/m;
.super Ljava/lang/Object;
.source "RoundRect.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRoundRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundRect.kt\nandroidx/compose/ui/geometry/RoundRectKt\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,423:1\n33#2:424\n53#3,3:425\n60#3:429\n70#3:432\n60#3:434\n70#3:437\n60#3:439\n70#3:442\n60#3:445\n70#3:448\n60#3:451\n70#3:454\n60#3:457\n70#3:460\n60#3:472\n70#3:475\n53#3,3:478\n48#4:428\n53#4:431\n48#4:433\n53#4:436\n48#4:450\n53#4:453\n48#4:456\n53#4:459\n79#4,2:463\n79#4,2:465\n79#4,2:467\n79#4,2:469\n48#4:471\n53#4:474\n86#4:481\n23#5:430\n23#5:435\n23#5:440\n23#5:443\n23#5:446\n23#5:449\n23#5:452\n23#5:455\n23#5:458\n23#5:461\n23#5:473\n23#5:476\n65#6:438\n69#6:441\n65#6:444\n69#6:447\n139#7:462\n30#8:477\n*S KotlinDebug\n*F\n+ 1 RoundRect.kt\nandroidx/compose/ui/geometry/RoundRectKt\n*L\n235#1:424\n235#1:425,3\n253#1:429\n253#1:432\n273#1:434\n273#1:437\n302#1:439\n303#1:442\n304#1:445\n305#1:448\n325#1:451\n326#1:454\n327#1:457\n328#1:460\n361#1:472\n362#1:475\n383#1:478,3\n253#1:428\n253#1:431\n273#1:433\n273#1:436\n325#1:450\n326#1:453\n327#1:456\n328#1:459\n350#1:463,2\n351#1:465,2\n352#1:467,2\n353#1:469,2\n361#1:471\n362#1:474\n391#1:481\n253#1:430\n273#1:435\n302#1:440\n303#1:443\n304#1:446\n305#1:449\n325#1:452\n326#1:455\n327#1:458\n328#1:461\n361#1:473\n362#1:476\n302#1:438\n303#1:441\n304#1:444\n305#1:447\n345#1:462\n383#1:477\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0010\u0007\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0010\u000b\n\u0002\u0008\u0016\u001a=\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a5\u0010\u000c\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a%\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a\u001d\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a=\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0014\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0015\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0016\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0017\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u0019\u0010\u001c\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a%\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0000\u00a2\u0006\u0004\u0008!\u0010\"\"\u0015\u0010%\u001a\u00020\u000e*\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008#\u0010$\"\u0015\u0010\'\u001a\u00020\u000e*\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008&\u0010$\"\u0015\u0010+\u001a\u00020(*\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008)\u0010*\"\u0015\u0010-\u001a\u00020(*\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008,\u0010*\"\u0015\u0010/\u001a\u00020(*\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010*\"\u0015\u00101\u001a\u00020(*\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u00080\u0010*\"\u0015\u00103\u001a\u00020(*\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u00082\u0010*\"\u0015\u00106\u001a\u00020\u0000*\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u00084\u00105\"\u0015\u00108\u001a\u00020\u0000*\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u00087\u00105\"\u0015\u0010;\u001a\u00020\u001a*\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u00089\u0010:\"\u0015\u0010=\u001a\u00020(*\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008<\u0010*\u00a8\u0006>"
    }
    d2 = {
        "",
        "left",
        "top",
        "right",
        "bottom",
        "radiusX",
        "radiusY",
        "Lo0/l;",
        "a",
        "(FFFFFF)Lo0/l;",
        "Lo0/a;",
        "cornerRadius",
        "e",
        "(FFFFJ)Lo0/l;",
        "Lo0/j;",
        "rect",
        "b",
        "(Lo0/j;FF)Lo0/l;",
        "f",
        "(Lo0/j;J)Lo0/l;",
        "topLeft",
        "topRight",
        "bottomRight",
        "bottomLeft",
        "c",
        "(Lo0/j;JJJJ)Lo0/l;",
        "Lo0/g;",
        "offset",
        "s",
        "(Lo0/l;J)Lo0/l;",
        "start",
        "stop",
        "fraction",
        "r",
        "(Lo0/l;Lo0/l;F)Lo0/l;",
        "g",
        "(Lo0/l;)Lo0/j;",
        "boundingRect",
        "k",
        "safeInnerRect",
        "",
        "n",
        "(Lo0/l;)Z",
        "isEmpty",
        "o",
        "isFinite",
        "p",
        "isRect",
        "m",
        "isEllipse",
        "l",
        "isCircle",
        "j",
        "(Lo0/l;)F",
        "minDimension",
        "i",
        "maxDimension",
        "h",
        "(Lo0/l;)J",
        "center",
        "q",
        "isSimple",
        "ui-geometry"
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
        "SMAP\nRoundRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundRect.kt\nandroidx/compose/ui/geometry/RoundRectKt\n+ 2 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,423:1\n33#2:424\n53#3,3:425\n60#3:429\n70#3:432\n60#3:434\n70#3:437\n60#3:439\n70#3:442\n60#3:445\n70#3:448\n60#3:451\n70#3:454\n60#3:457\n70#3:460\n60#3:472\n70#3:475\n53#3,3:478\n48#4:428\n53#4:431\n48#4:433\n53#4:436\n48#4:450\n53#4:453\n48#4:456\n53#4:459\n79#4,2:463\n79#4,2:465\n79#4,2:467\n79#4,2:469\n48#4:471\n53#4:474\n86#4:481\n23#5:430\n23#5:435\n23#5:440\n23#5:443\n23#5:446\n23#5:449\n23#5:452\n23#5:455\n23#5:458\n23#5:461\n23#5:473\n23#5:476\n65#6:438\n69#6:441\n65#6:444\n69#6:447\n139#7:462\n30#8:477\n*S KotlinDebug\n*F\n+ 1 RoundRect.kt\nandroidx/compose/ui/geometry/RoundRectKt\n*L\n235#1:424\n235#1:425,3\n253#1:429\n253#1:432\n273#1:434\n273#1:437\n302#1:439\n303#1:442\n304#1:445\n305#1:448\n325#1:451\n326#1:454\n327#1:457\n328#1:460\n361#1:472\n362#1:475\n383#1:478,3\n253#1:428\n253#1:431\n273#1:433\n273#1:436\n325#1:450\n326#1:453\n327#1:456\n328#1:459\n350#1:463,2\n351#1:465,2\n352#1:467,2\n353#1:469,2\n361#1:471\n362#1:474\n391#1:481\n253#1:430\n273#1:435\n302#1:440\n303#1:443\n304#1:446\n305#1:449\n325#1:452\n326#1:455\n327#1:458\n328#1:461\n361#1:473\n362#1:476\n302#1:438\n303#1:441\n304#1:444\n305#1:447\n345#1:462\n383#1:477\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(FFFFFF)Lo0/l;
    .locals 18
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 4
    move-result v0

    .line 5
    int-to-long v0, v0

    .line 6
    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 9
    move-result v2

    .line 10
    int-to-long v2, v2

    .line 11
    const/16 v4, 0x20

    .line 13
    shl-long/2addr v0, v4

    .line 14
    const-wide v4, 0xffffffffL

    .line 19
    and-long/2addr v2, v4

    .line 20
    or-long v9, v0, v2

    .line 22
    new-instance v4, Lo0/l;

    .line 24
    const/16 v17, 0x0

    .line 26
    move-wide v11, v9

    .line 27
    move-wide v13, v9

    .line 28
    move-wide v15, v9

    .line 29
    move/from16 v5, p0

    .line 31
    move/from16 v6, p1

    .line 33
    move/from16 v7, p2

    .line 35
    move/from16 v8, p3

    .line 37
    invoke-direct/range {v4 .. v17}, Lo0/l;-><init>(FFFFJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 40
    return-object v4
.end method

.method public static final b(Lo0/j;FF)Lo0/l;
    .locals 6
    .param p0    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 12
    move-result v2

    .line 13
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 16
    move-result v3

    .line 17
    move v4, p1

    .line 18
    move v5, p2

    .line 19
    invoke-static/range {v0 .. v5}, Lo0/m;->a(FFFFFF)Lo0/l;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static final c(Lo0/j;JJJJ)Lo0/l;
    .locals 14
    .param p0    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lo0/l;

    .line 3
    invoke-virtual {p0}, Lo0/j;->t()F

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Lo0/j;->B()F

    .line 10
    move-result v2

    .line 11
    invoke-virtual {p0}, Lo0/j;->x()F

    .line 14
    move-result v3

    .line 15
    invoke-virtual {p0}, Lo0/j;->j()F

    .line 18
    move-result v4

    .line 19
    const/4 v13, 0x0

    .line 20
    move-wide v5, p1

    .line 21
    move-wide/from16 v7, p3

    .line 23
    move-wide/from16 v9, p5

    .line 25
    move-wide/from16 v11, p7

    .line 27
    invoke-direct/range {v0 .. v13}, Lo0/l;-><init>(FFFFJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 30
    return-object v0
.end method

.method public static d(Lo0/j;JJJJILjava/lang/Object;)Lo0/l;
    .locals 8

    .prologue
    .line 1
    and-int/lit8 v0, p9, 0x2

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Lo0/a;->b:Lo0/a$a;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Lo0/a;->a()J

    .line 13
    move-result-wide v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move-wide v0, p1

    .line 16
    :goto_0
    and-int/lit8 v2, p9, 0x4

    .line 18
    if-eqz v2, :cond_1

    .line 20
    sget-object v2, Lo0/a;->b:Lo0/a$a;

    .line 22
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Lo0/a;->a()J

    .line 28
    move-result-wide v2

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-wide v2, p3

    .line 31
    :goto_1
    and-int/lit8 v4, p9, 0x8

    .line 33
    if-eqz v4, :cond_2

    .line 35
    sget-object v4, Lo0/a;->b:Lo0/a$a;

    .line 37
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-static {}, Lo0/a;->a()J

    .line 43
    move-result-wide v4

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    move-wide v4, p5

    .line 46
    :goto_2
    and-int/lit8 v6, p9, 0x10

    .line 48
    if-eqz v6, :cond_3

    .line 50
    sget-object v6, Lo0/a;->b:Lo0/a$a;

    .line 52
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Lo0/a;->a()J

    .line 58
    move-result-wide v6

    .line 59
    move-wide/from16 p8, v6

    .line 61
    :goto_3
    move-object p1, p0

    .line 62
    move-wide p2, v0

    .line 63
    move-wide p4, v2

    .line 64
    move-wide p6, v4

    .line 65
    goto :goto_4

    .line 66
    :cond_3
    move-wide/from16 p8, p7

    .line 68
    goto :goto_3

    .line 69
    :goto_4
    invoke-static/range {p1 .. p9}, Lo0/m;->c(Lo0/j;JJJJ)Lo0/l;

    .line 72
    move-result-object v0

    .line 73
    return-object v0
.end method

.method public static final e(FFFFJ)Lo0/l;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v0, p4, v0

    .line 5
    long-to-int v0, v0

    .line 6
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v0

    .line 10
    const-wide v1, 0xffffffffL

    .line 15
    and-long/2addr p4, v1

    .line 16
    long-to-int p4, p4

    .line 17
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    move-result p5

    .line 21
    move p4, v0

    .line 22
    invoke-static/range {p0 .. p5}, Lo0/m;->a(FFFFFF)Lo0/l;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static final f(Lo0/j;J)Lo0/l;
    .locals 3
    .param p0    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shr-long v0, p1, v0

    .line 5
    long-to-int v0, v0

    .line 6
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 9
    move-result v0

    .line 10
    const-wide v1, 0xffffffffL

    .line 15
    and-long/2addr p1, v1

    .line 16
    long-to-int p1, p1

    .line 17
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    move-result p1

    .line 21
    invoke-static {p0, v0, p1}, Lo0/m;->b(Lo0/j;FF)Lo0/l;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static final g(Lo0/l;)Lo0/j;
    .locals 4
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lo0/j;

    .line 3
    invoke-virtual {p0}, Lo0/l;->q()F

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Lo0/l;->s()F

    .line 10
    move-result v2

    .line 11
    invoke-virtual {p0}, Lo0/l;->r()F

    .line 14
    move-result v3

    .line 15
    invoke-virtual {p0}, Lo0/l;->m()F

    .line 18
    move-result p0

    .line 19
    invoke-direct {v0, v1, v2, v3, p0}, Lo0/j;-><init>(FFFF)V

    .line 22
    return-object v0
.end method

.method public static final h(Lo0/l;)J
    .locals 6
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/l;->q()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lo0/l;->v()F

    .line 8
    move-result v1

    .line 9
    const/high16 v2, 0x40000000    # 2.0f

    .line 11
    div-float/2addr v1, v2

    .line 12
    add-float/2addr v1, v0

    .line 13
    invoke-virtual {p0}, Lo0/l;->s()F

    .line 16
    move-result v0

    .line 17
    invoke-virtual {p0}, Lo0/l;->p()F

    .line 20
    move-result p0

    .line 21
    div-float/2addr p0, v2

    .line 22
    add-float/2addr p0, v0

    .line 23
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 26
    move-result v0

    .line 27
    int-to-long v0, v0

    .line 28
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 31
    move-result p0

    .line 32
    int-to-long v2, p0

    .line 33
    const/16 p0, 0x20

    .line 35
    shl-long/2addr v0, p0

    .line 36
    const-wide v4, 0xffffffffL

    .line 41
    and-long/2addr v2, v4

    .line 42
    or-long/2addr v0, v2

    .line 43
    return-wide v0
.end method

.method public static final i(Lo0/l;)F
    .locals 1
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/l;->v()F

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Lo0/l;->p()F

    .line 12
    move-result p0

    .line 13
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 16
    move-result p0

    .line 17
    invoke-static {v0, p0}, Ljava/lang/Math;->max(FF)F

    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public static final j(Lo0/l;)F
    .locals 1
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/l;->v()F

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p0}, Lo0/l;->p()F

    .line 12
    move-result p0

    .line 13
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 16
    move-result p0

    .line 17
    invoke-static {v0, p0}, Ljava/lang/Math;->min(FF)F

    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public static final k(Lo0/l;)Lo0/j;
    .locals 9
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/l;->n()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 7
    shr-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Lo0/l;->t()J

    .line 16
    move-result-wide v3

    .line 17
    shr-long/2addr v3, v2

    .line 18
    long-to-int v1, v3

    .line 19
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 22
    move-result v1

    .line 23
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0}, Lo0/l;->t()J

    .line 30
    move-result-wide v3

    .line 31
    const-wide v5, 0xffffffffL

    .line 36
    and-long/2addr v3, v5

    .line 37
    long-to-int v1, v3

    .line 38
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    move-result v1

    .line 42
    invoke-virtual {p0}, Lo0/l;->u()J

    .line 45
    move-result-wide v3

    .line 46
    and-long/2addr v3, v5

    .line 47
    long-to-int v3, v3

    .line 48
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    move-result v3

    .line 52
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 55
    move-result v1

    .line 56
    invoke-virtual {p0}, Lo0/l;->u()J

    .line 59
    move-result-wide v3

    .line 60
    shr-long/2addr v3, v2

    .line 61
    long-to-int v3, v3

    .line 62
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 65
    move-result v3

    .line 66
    invoke-virtual {p0}, Lo0/l;->o()J

    .line 69
    move-result-wide v7

    .line 70
    shr-long/2addr v7, v2

    .line 71
    long-to-int v2, v7

    .line 72
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 75
    move-result v2

    .line 76
    invoke-static {v3, v2}, Ljava/lang/Math;->max(FF)F

    .line 79
    move-result v2

    .line 80
    invoke-virtual {p0}, Lo0/l;->o()J

    .line 83
    move-result-wide v3

    .line 84
    and-long/2addr v3, v5

    .line 85
    long-to-int v3, v3

    .line 86
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 89
    move-result v3

    .line 90
    invoke-virtual {p0}, Lo0/l;->n()J

    .line 93
    move-result-wide v7

    .line 94
    and-long v4, v7, v5

    .line 96
    long-to-int v4, v4

    .line 97
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 100
    move-result v4

    .line 101
    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    .line 104
    move-result v3

    .line 105
    new-instance v4, Lo0/j;

    .line 107
    invoke-virtual {p0}, Lo0/l;->q()F

    .line 110
    move-result v5

    .line 111
    const v6, 0x3e95f61a

    .line 114
    mul-float/2addr v0, v6

    .line 115
    add-float/2addr v0, v5

    .line 116
    invoke-virtual {p0}, Lo0/l;->s()F

    .line 119
    move-result v5

    .line 120
    mul-float/2addr v1, v6

    .line 121
    add-float/2addr v1, v5

    .line 122
    invoke-virtual {p0}, Lo0/l;->r()F

    .line 125
    move-result v5

    .line 126
    mul-float/2addr v2, v6

    .line 127
    sub-float/2addr v5, v2

    .line 128
    invoke-virtual {p0}, Lo0/l;->m()F

    .line 131
    move-result p0

    .line 132
    mul-float/2addr v3, v6

    .line 133
    sub-float/2addr p0, v3

    .line 134
    invoke-direct {v4, v0, v1, v5, p0}, Lo0/j;-><init>(FFFF)V

    .line 137
    return-object v4
.end method

.method public static final l(Lo0/l;)Z
    .locals 2
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/l;->v()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lo0/l;->p()F

    .line 8
    move-result v1

    .line 9
    cmpg-float v0, v0, v1

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-static {p0}, Lo0/m;->m(Lo0/l;)Z

    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 19
    const/4 p0, 0x1

    .line 20
    return p0

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method

.method public static final m(Lo0/l;)Z
    .locals 8
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/l;->t()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Lo0/l;->u()J

    .line 8
    move-result-wide v2

    .line 9
    cmp-long v0, v0, v2

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-virtual {p0}, Lo0/l;->u()J

    .line 16
    move-result-wide v0

    .line 17
    invoke-virtual {p0}, Lo0/l;->o()J

    .line 20
    move-result-wide v2

    .line 21
    cmp-long v0, v0, v2

    .line 23
    if-nez v0, :cond_0

    .line 25
    invoke-virtual {p0}, Lo0/l;->o()J

    .line 28
    move-result-wide v0

    .line 29
    invoke-virtual {p0}, Lo0/l;->n()J

    .line 32
    move-result-wide v2

    .line 33
    cmp-long v0, v0, v2

    .line 35
    if-nez v0, :cond_0

    .line 37
    invoke-virtual {p0}, Lo0/l;->v()F

    .line 40
    move-result v0

    .line 41
    float-to-double v0, v0

    .line 42
    invoke-virtual {p0}, Lo0/l;->t()J

    .line 45
    move-result-wide v2

    .line 46
    const/16 v4, 0x20

    .line 48
    shr-long/2addr v2, v4

    .line 49
    long-to-int v2, v2

    .line 50
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 53
    move-result v2

    .line 54
    float-to-double v2, v2

    .line 55
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    .line 57
    mul-double/2addr v2, v4

    .line 58
    cmpg-double v0, v0, v2

    .line 60
    if-gtz v0, :cond_0

    .line 62
    invoke-virtual {p0}, Lo0/l;->p()F

    .line 65
    move-result v0

    .line 66
    float-to-double v0, v0

    .line 67
    invoke-virtual {p0}, Lo0/l;->t()J

    .line 70
    move-result-wide v2

    .line 71
    const-wide v6, 0xffffffffL

    .line 76
    and-long/2addr v2, v6

    .line 77
    long-to-int p0, v2

    .line 78
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 81
    move-result p0

    .line 82
    float-to-double v2, p0

    .line 83
    mul-double/2addr v2, v4

    .line 84
    cmpg-double p0, v0, v2

    .line 86
    if-gtz p0, :cond_0

    .line 88
    const/4 p0, 0x1

    .line 89
    return p0

    .line 90
    :cond_0
    const/4 p0, 0x0

    .line 91
    return p0
.end method

.method public static final n(Lo0/l;)Z
    .locals 2
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/l;->q()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lo0/l;->r()F

    .line 8
    move-result v1

    .line 9
    cmpl-float v0, v0, v1

    .line 11
    if-gez v0, :cond_1

    .line 13
    invoke-virtual {p0}, Lo0/l;->s()F

    .line 16
    move-result v0

    .line 17
    invoke-virtual {p0}, Lo0/l;->m()F

    .line 20
    move-result p0

    .line 21
    cmpl-float p0, v0, p0

    .line 23
    if-ltz p0, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0

    .line 28
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 29
    return p0
.end method

.method public static final o(Lo0/l;)Z
    .locals 3
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/l;->q()F

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 8
    move-result v0

    .line 9
    const v1, 0x7fffffff

    .line 12
    and-int/2addr v0, v1

    .line 13
    const/high16 v2, 0x7f800000    # Float.POSITIVE_INFINITY

    .line 15
    if-ge v0, v2, :cond_0

    .line 17
    invoke-virtual {p0}, Lo0/l;->s()F

    .line 20
    move-result v0

    .line 21
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 24
    move-result v0

    .line 25
    and-int/2addr v0, v1

    .line 26
    if-ge v0, v2, :cond_0

    .line 28
    invoke-virtual {p0}, Lo0/l;->r()F

    .line 31
    move-result v0

    .line 32
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 35
    move-result v0

    .line 36
    and-int/2addr v0, v1

    .line 37
    if-ge v0, v2, :cond_0

    .line 39
    invoke-virtual {p0}, Lo0/l;->m()F

    .line 42
    move-result p0

    .line 43
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 46
    move-result p0

    .line 47
    and-int/2addr p0, v1

    .line 48
    if-ge p0, v2, :cond_0

    .line 50
    const/4 p0, 0x1

    .line 51
    return p0

    .line 52
    :cond_0
    const/4 p0, 0x0

    .line 53
    return p0
.end method

.method public static final p(Lo0/l;)Z
    .locals 12
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/l;->t()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide v2, 0x7fffffff7fffffffL

    .line 10
    and-long/2addr v0, v2

    .line 11
    const-wide v4, 0x100000001L

    .line 16
    sub-long v6, v0, v4

    .line 18
    not-long v0, v0

    .line 19
    and-long/2addr v0, v6

    .line 20
    const-wide v6, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 25
    and-long/2addr v0, v6

    .line 26
    const-wide/16 v8, 0x0

    .line 28
    cmp-long v0, v0, v8

    .line 30
    if-eqz v0, :cond_0

    .line 32
    invoke-virtual {p0}, Lo0/l;->u()J

    .line 35
    move-result-wide v0

    .line 36
    and-long/2addr v0, v2

    .line 37
    sub-long v10, v0, v4

    .line 39
    not-long v0, v0

    .line 40
    and-long/2addr v0, v10

    .line 41
    and-long/2addr v0, v6

    .line 42
    cmp-long v0, v0, v8

    .line 44
    if-eqz v0, :cond_0

    .line 46
    invoke-virtual {p0}, Lo0/l;->n()J

    .line 49
    move-result-wide v0

    .line 50
    and-long/2addr v0, v2

    .line 51
    sub-long v10, v0, v4

    .line 53
    not-long v0, v0

    .line 54
    and-long/2addr v0, v10

    .line 55
    and-long/2addr v0, v6

    .line 56
    cmp-long v0, v0, v8

    .line 58
    if-eqz v0, :cond_0

    .line 60
    invoke-virtual {p0}, Lo0/l;->o()J

    .line 63
    move-result-wide v0

    .line 64
    and-long/2addr v0, v2

    .line 65
    sub-long v2, v0, v4

    .line 67
    not-long v0, v0

    .line 68
    and-long/2addr v0, v2

    .line 69
    and-long/2addr v0, v6

    .line 70
    cmp-long p0, v0, v8

    .line 72
    if-eqz p0, :cond_0

    .line 74
    const/4 p0, 0x1

    .line 75
    return p0

    .line 76
    :cond_0
    const/4 p0, 0x0

    .line 77
    return p0
.end method

.method public static final q(Lo0/l;)Z
    .locals 6
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Lo0/l;->t()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 v2, 0x20

    .line 7
    ushr-long v2, v0, v2

    .line 9
    const-wide v4, 0xffffffffL

    .line 14
    and-long/2addr v0, v4

    .line 15
    cmp-long v0, v2, v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    invoke-virtual {p0}, Lo0/l;->t()J

    .line 22
    move-result-wide v0

    .line 23
    invoke-virtual {p0}, Lo0/l;->u()J

    .line 26
    move-result-wide v2

    .line 27
    cmp-long v0, v0, v2

    .line 29
    if-nez v0, :cond_0

    .line 31
    invoke-virtual {p0}, Lo0/l;->t()J

    .line 34
    move-result-wide v0

    .line 35
    invoke-virtual {p0}, Lo0/l;->o()J

    .line 38
    move-result-wide v2

    .line 39
    cmp-long v0, v0, v2

    .line 41
    if-nez v0, :cond_0

    .line 43
    invoke-virtual {p0}, Lo0/l;->t()J

    .line 46
    move-result-wide v0

    .line 47
    invoke-virtual {p0}, Lo0/l;->n()J

    .line 50
    move-result-wide v2

    .line 51
    cmp-long p0, v0, v2

    .line 53
    if-nez p0, :cond_0

    .line 55
    const/4 p0, 0x1

    .line 56
    return p0

    .line 57
    :cond_0
    const/4 p0, 0x0

    .line 58
    return p0
.end method

.method public static final r(Lo0/l;Lo0/l;F)Lo0/l;
    .locals 16
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p2

    .line 3
    new-instance v1, Lo0/l;

    .line 5
    invoke-virtual/range {p0 .. p0}, Lo0/l;->q()F

    .line 8
    move-result v2

    .line 9
    invoke-virtual/range {p1 .. p1}, Lo0/l;->q()F

    .line 12
    move-result v3

    .line 13
    invoke-static {v2, v3, v0}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 16
    move-result v2

    .line 17
    invoke-virtual/range {p0 .. p0}, Lo0/l;->s()F

    .line 20
    move-result v3

    .line 21
    invoke-virtual/range {p1 .. p1}, Lo0/l;->s()F

    .line 24
    move-result v4

    .line 25
    invoke-static {v3, v4, v0}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 28
    move-result v3

    .line 29
    invoke-virtual/range {p0 .. p0}, Lo0/l;->r()F

    .line 32
    move-result v4

    .line 33
    invoke-virtual/range {p1 .. p1}, Lo0/l;->r()F

    .line 36
    move-result v5

    .line 37
    invoke-static {v4, v5, v0}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 40
    move-result v4

    .line 41
    invoke-virtual/range {p0 .. p0}, Lo0/l;->m()F

    .line 44
    move-result v5

    .line 45
    invoke-virtual/range {p1 .. p1}, Lo0/l;->m()F

    .line 48
    move-result v6

    .line 49
    invoke-static {v5, v6, v0}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 52
    move-result v5

    .line 53
    invoke-virtual/range {p0 .. p0}, Lo0/l;->t()J

    .line 56
    move-result-wide v6

    .line 57
    invoke-virtual/range {p1 .. p1}, Lo0/l;->t()J

    .line 60
    move-result-wide v8

    .line 61
    invoke-static {v6, v7, v8, v9, v0}, Lo0/b;->c(JJF)J

    .line 64
    move-result-wide v6

    .line 65
    invoke-virtual/range {p0 .. p0}, Lo0/l;->u()J

    .line 68
    move-result-wide v8

    .line 69
    invoke-virtual/range {p1 .. p1}, Lo0/l;->u()J

    .line 72
    move-result-wide v10

    .line 73
    invoke-static {v8, v9, v10, v11, v0}, Lo0/b;->c(JJF)J

    .line 76
    move-result-wide v8

    .line 77
    invoke-virtual/range {p0 .. p0}, Lo0/l;->o()J

    .line 80
    move-result-wide v10

    .line 81
    invoke-virtual/range {p1 .. p1}, Lo0/l;->o()J

    .line 84
    move-result-wide v12

    .line 85
    invoke-static {v10, v11, v12, v13, v0}, Lo0/b;->c(JJF)J

    .line 88
    move-result-wide v10

    .line 89
    invoke-virtual/range {p0 .. p0}, Lo0/l;->n()J

    .line 92
    move-result-wide v12

    .line 93
    invoke-virtual/range {p1 .. p1}, Lo0/l;->n()J

    .line 96
    move-result-wide v14

    .line 97
    invoke-static {v12, v13, v14, v15, v0}, Lo0/b;->c(JJF)J

    .line 100
    move-result-wide v12

    .line 101
    move-object v0, v1

    .line 102
    move v1, v2

    .line 103
    move v2, v3

    .line 104
    move v3, v4

    .line 105
    move v4, v5

    .line 106
    move-wide v5, v6

    .line 107
    move-wide v7, v8

    .line 108
    move-wide v9, v10

    .line 109
    move-wide v11, v12

    .line 110
    const/4 v13, 0x0

    .line 111
    invoke-direct/range {v0 .. v13}, Lo0/l;-><init>(FFFFJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 114
    return-object v0
.end method

.method public static final s(Lo0/l;J)Lo0/l;
    .locals 14
    .param p0    # Lo0/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lo0/l;

    .line 3
    invoke-virtual {p0}, Lo0/l;->q()F

    .line 6
    move-result v1

    .line 7
    const/16 v2, 0x20

    .line 9
    shr-long v2, p1, v2

    .line 11
    long-to-int v2, v2

    .line 12
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 15
    move-result v3

    .line 16
    add-float/2addr v1, v3

    .line 17
    invoke-virtual {p0}, Lo0/l;->s()F

    .line 20
    move-result v3

    .line 21
    const-wide v4, 0xffffffffL

    .line 26
    and-long/2addr v4, p1

    .line 27
    long-to-int v4, v4

    .line 28
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 31
    move-result v5

    .line 32
    add-float/2addr v5, v3

    .line 33
    invoke-virtual {p0}, Lo0/l;->r()F

    .line 36
    move-result v3

    .line 37
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 40
    move-result v2

    .line 41
    add-float/2addr v3, v2

    .line 42
    invoke-virtual {p0}, Lo0/l;->m()F

    .line 45
    move-result v2

    .line 46
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 49
    move-result v4

    .line 50
    add-float/2addr v4, v2

    .line 51
    move v2, v5

    .line 52
    invoke-virtual {p0}, Lo0/l;->t()J

    .line 55
    move-result-wide v5

    .line 56
    invoke-virtual {p0}, Lo0/l;->u()J

    .line 59
    move-result-wide v7

    .line 60
    invoke-virtual {p0}, Lo0/l;->o()J

    .line 63
    move-result-wide v9

    .line 64
    invoke-virtual {p0}, Lo0/l;->n()J

    .line 67
    move-result-wide v11

    .line 68
    const/4 v13, 0x0

    .line 69
    invoke-direct/range {v0 .. v13}, Lo0/l;-><init>(FFFFJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 72
    return-object v0
.end method
