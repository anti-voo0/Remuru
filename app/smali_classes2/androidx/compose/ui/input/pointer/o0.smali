.class public final Landroidx/compose/ui/input/pointer/o0;
.super Ljava/lang/Object;
.source "PointerInputTestUtil.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPointerInputTestUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInputTestUtil.kt\nandroidx/compose/ui/input/pointer/PointerInputTestUtilKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,147:1\n30#2:148\n30#2:152\n30#2:156\n30#2:165\n53#3,3:149\n53#3,3:153\n53#3,3:157\n60#3:161\n70#3:164\n53#3,3:166\n80#3:170\n80#3:172\n80#3:174\n80#3:182\n65#4:160\n69#4:163\n23#5:162\n30#6:169\n30#6:171\n30#6:173\n30#6:181\n1#7:175\n35#8,5:176\n*S KotlinDebug\n*F\n+ 1 PointerInputTestUtil.kt\nandroidx/compose/ui/input/pointer/PointerInputTestUtilKt\n*L\n38#1:148\n42#1:152\n63#1:156\n76#1:165\n38#1:149,3\n42#1:153,3\n63#1:157,3\n76#1:161\n76#1:164\n76#1:166,3\n102#1:170\n119#1:172\n130#1:174\n141#1:182\n76#1:160\n76#1:163\n76#1:162\n102#1:169\n119#1:171\n130#1:173\n141#1:181\n145#1:176,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0011\n\u0002\u0008\u0007\u001aG\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00032\u0010\u0008\u0002\u0010\u0008\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a/\u0010\u000c\u001a\u00020\t*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a/\u0010\u0010\u001a\u00020\t*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\t*\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001aA\u0010\u001b\u001a\u00020\u0017*\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0013j\u0002`\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0016H\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001aI\u0010\u001e\u001a\u00020\u0017*\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0013j\u0002`\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0016H\u0000\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001aU\u0010\"\u001a\u00020\u0017*\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0013j\u0002`\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u0012\u0010!\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00150 \"\u00020\u00152\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0016H\u0000\u00a2\u0006\u0004\u0008\"\u0010#\u001aO\u0010$\u001a\u00020\u0017*\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0013j\u0002`\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u00062\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u0016H\u0000\u00a2\u0006\u0004\u0008$\u0010%*<\u0008\u0000\u0010&\"\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00132\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0013\u00a8\u0006\'"
    }
    d2 = {
        "",
        "id",
        "durationMillis",
        "",
        "x",
        "y",
        "",
        "Landroidx/compose/ui/input/pointer/e;",
        "historicalData",
        "Landroidx/compose/ui/input/pointer/f0;",
        "a",
        "(JJFFLjava/util/List;)Landroidx/compose/ui/input/pointer/f0;",
        "m",
        "(Landroidx/compose/ui/input/pointer/f0;JFF)Landroidx/compose/ui/input/pointer/f0;",
        "dx",
        "dy",
        "k",
        "o",
        "(Landroidx/compose/ui/input/pointer/f0;J)Landroidx/compose/ui/input/pointer/f0;",
        "Lkotlin/Function3;",
        "Landroidx/compose/ui/input/pointer/s;",
        "Landroidx/compose/ui/input/pointer/u;",
        "Landroidx/compose/ui/unit/v;",
        "",
        "Landroidx/compose/ui/input/pointer/PointerInputHandler;",
        "pointerEvent",
        "size",
        "c",
        "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;J)V",
        "pointerEventPass",
        "e",
        "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "",
        "pointerEventPasses",
        "h",
        "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;[Landroidx/compose/ui/input/pointer/u;J)V",
        "g",
        "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Ljava/util/List;J)V",
        "PointerInputHandler",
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
        "SMAP\nPointerInputTestUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInputTestUtil.kt\nandroidx/compose/ui/input/pointer/PointerInputTestUtilKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,147:1\n30#2:148\n30#2:152\n30#2:156\n30#2:165\n53#3,3:149\n53#3,3:153\n53#3,3:157\n60#3:161\n70#3:164\n53#3,3:166\n80#3:170\n80#3:172\n80#3:174\n80#3:182\n65#4:160\n69#4:163\n23#5:162\n30#6:169\n30#6:171\n30#6:173\n30#6:181\n1#7:175\n35#8,5:176\n*S KotlinDebug\n*F\n+ 1 PointerInputTestUtil.kt\nandroidx/compose/ui/input/pointer/PointerInputTestUtilKt\n*L\n38#1:148\n42#1:152\n63#1:156\n76#1:165\n38#1:149,3\n42#1:153,3\n63#1:157,3\n76#1:161\n76#1:164\n76#1:166,3\n102#1:170\n119#1:172\n130#1:174\n141#1:182\n76#1:160\n76#1:163\n76#1:162\n102#1:169\n119#1:171\n130#1:173\n141#1:181\n145#1:176,5\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(JJFFLjava/util/List;)Landroidx/compose/ui/input/pointer/f0;
    .locals 23
    .param p6    # Ljava/util/List;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJFF",
            "Ljava/util/List<",
            "Landroidx/compose/ui/input/pointer/e;",
            ">;)",
            "Landroidx/compose/ui/input/pointer/f0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/input/pointer/f0;

    .line 3
    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 6
    move-result v1

    .line 7
    int-to-long v1, v1

    .line 8
    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 11
    move-result v3

    .line 12
    int-to-long v3, v3

    .line 13
    const/16 v5, 0x20

    .line 15
    shl-long/2addr v1, v5

    .line 16
    const-wide v6, 0xffffffffL

    .line 21
    and-long/2addr v3, v6

    .line 22
    or-long/2addr v1, v3

    .line 23
    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 26
    move-result v3

    .line 27
    int-to-long v3, v3

    .line 28
    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 31
    move-result v8

    .line 32
    int-to-long v8, v8

    .line 33
    shl-long/2addr v3, v5

    .line 34
    and-long v5, v8, v6

    .line 36
    or-long v11, v3, v5

    .line 38
    const/16 v21, 0x1e00

    .line 40
    const/16 v22, 0x0

    .line 42
    const/4 v7, 0x1

    .line 43
    const/high16 v8, 0x3f800000    # 1.0f

    .line 45
    const/4 v13, 0x0

    .line 46
    const/4 v14, 0x0

    .line 47
    const/4 v15, 0x0

    .line 48
    const-wide/16 v16, 0x0

    .line 50
    const/16 v18, 0x0

    .line 52
    const-wide/16 v19, 0x0

    .line 54
    move-wide/from16 v9, p2

    .line 56
    move-wide/from16 v3, p2

    .line 58
    move-wide v5, v1

    .line 59
    move-wide/from16 v1, p0

    .line 61
    invoke-direct/range {v0 .. v22}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJFJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 64
    move-object/from16 v1, p6

    .line 66
    check-cast v1, Ljava/util/Collection;

    .line 68
    if-eqz v1, :cond_1

    .line 70
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_0

    .line 76
    goto :goto_0

    .line 77
    :cond_0
    const/16 v18, 0x2ff

    .line 79
    const/16 v19, 0x0

    .line 81
    const-wide/16 v2, 0x0

    .line 83
    const-wide/16 v4, 0x0

    .line 85
    const-wide/16 v6, 0x0

    .line 87
    const/4 v8, 0x0

    .line 88
    const-wide/16 v9, 0x0

    .line 90
    const-wide/16 v11, 0x0

    .line 92
    const/4 v13, 0x0

    .line 93
    const/4 v14, 0x0

    .line 94
    const-wide/16 v16, 0x0

    .line 96
    move-object/from16 v15, p6

    .line 98
    move-object v1, v0

    .line 99
    invoke-static/range {v1 .. v19}, Landroidx/compose/ui/input/pointer/f0;->i(Landroidx/compose/ui/input/pointer/f0;JJJZJJZILjava/util/List;JILjava/lang/Object;)Landroidx/compose/ui/input/pointer/f0;

    .line 102
    move-result-object v0

    .line 103
    :cond_1
    :goto_0
    return-object v0
.end method

.method public static synthetic b(JJFFLjava/util/List;ILjava/lang/Object;)Landroidx/compose/ui/input/pointer/f0;
    .locals 7

    .prologue
    .line 1
    and-int/lit8 p8, p7, 0x2

    .line 3
    if-eqz p8, :cond_0

    .line 5
    const-wide/16 p2, 0x0

    .line 7
    :cond_0
    move-wide v2, p2

    .line 8
    and-int/lit8 p2, p7, 0x4

    .line 10
    const/4 p3, 0x0

    .line 11
    if-eqz p2, :cond_1

    .line 13
    move v4, p3

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    move v4, p4

    .line 16
    :goto_0
    and-int/lit8 p2, p7, 0x8

    .line 18
    if-eqz p2, :cond_2

    .line 20
    move v5, p3

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    move v5, p5

    .line 23
    :goto_1
    and-int/lit8 p2, p7, 0x10

    .line 25
    if-eqz p2, :cond_3

    .line 27
    const/4 p6, 0x0

    .line 28
    :cond_3
    move-wide v0, p0

    .line 29
    move-object v6, p6

    .line 30
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/input/pointer/o0;->a(JJFFLjava/util/List;)Landroidx/compose/ui/input/pointer/f0;

    .line 33
    move-result-object p0

    .line 34
    return-object p0
.end method

.method public static final c(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;J)V
    .locals 3
    .param p0    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/input/pointer/s;",
            "-",
            "Landroidx/compose/ui/input/pointer/u;",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/input/pointer/s;",
            "J)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 3
    sget-object v1, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 5
    sget-object v2, Landroidx/compose/ui/input/pointer/u;->Final:Landroidx/compose/ui/input/pointer/u;

    .line 7
    filled-new-array {v0, v1, v2}, [Landroidx/compose/ui/input/pointer/u;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->Q([Ljava/lang/Object;)Ljava/util/List;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {p0, p1, v0, p2, p3}, Landroidx/compose/ui/input/pointer/o0;->g(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Ljava/util/List;J)V

    .line 18
    return-void
.end method

.method public static d(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;JILjava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const p2, 0x7fffffff

    .line 8
    int-to-long p2, p2

    .line 9
    const/16 p4, 0x20

    .line 11
    shl-long p4, p2, p4

    .line 13
    const-wide v0, 0xffffffffL

    .line 18
    and-long/2addr p2, v0

    .line 19
    or-long/2addr p2, p4

    .line 20
    :cond_0
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/input/pointer/o0;->c(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;J)V

    .line 23
    return-void
.end method

.method public static final e(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 0
    .param p0    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/input/pointer/s;",
            "-",
            "Landroidx/compose/ui/input/pointer/u;",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/input/pointer/s;",
            "Landroidx/compose/ui/input/pointer/u;",
            "J)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Lkotlin/collections/CollectionsKt;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 4
    move-result-object p2

    .line 5
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/input/pointer/o0;->g(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Ljava/util/List;J)V

    .line 8
    return-void
.end method

.method public static f(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;JILjava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const p3, 0x7fffffff

    .line 8
    int-to-long p3, p3

    .line 9
    const/16 p5, 0x20

    .line 11
    shl-long p5, p3, p5

    .line 13
    const-wide v0, 0xffffffffL

    .line 18
    and-long/2addr p3, v0

    .line 19
    or-long/2addr p3, p5

    .line 20
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/input/pointer/o0;->e(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 23
    return-void
.end method

.method public static final g(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Ljava/util/List;J)V
    .locals 4
    .param p0    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/input/pointer/s;",
            "-",
            "Landroidx/compose/ui/input/pointer/u;",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/input/pointer/s;",
            "Ljava/util/List<",
            "+",
            "Landroidx/compose/ui/input/pointer/u;",
            ">;J)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/util/Collection;

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 13
    move-object v0, p2

    .line 14
    check-cast v0, Ljava/util/Collection;

    .line 16
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_1

    .line 22
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 25
    move-result v0

    .line 26
    const/4 v1, 0x0

    .line 27
    :goto_0
    if-ge v1, v0, :cond_0

    .line 29
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Landroidx/compose/ui/input/pointer/u;

    .line 35
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 38
    move-result-object v3

    .line 39
    invoke-interface {p0, p1, v2, v3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    add-int/lit8 v1, v1, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    return-void

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 48
    const-string p1, "invokeOverPasses called with no passes"

    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p0

    .line 54
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 56
    const-string p1, "invokeOverPasses called with no changes"

    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p0
.end method

.method public static final h(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;[Landroidx/compose/ui/input/pointer/u;J)V
    .locals 0
    .param p0    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/ui/input/pointer/s;",
            "-",
            "Landroidx/compose/ui/input/pointer/u;",
            "-",
            "Landroidx/compose/ui/unit/v;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/input/pointer/s;",
            "[",
            "Landroidx/compose/ui/input/pointer/u;",
            "J)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Lkotlin/collections/ArraysKt;->cz([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    move-result-object p2

    .line 5
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/input/pointer/o0;->g(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Ljava/util/List;J)V

    .line 8
    return-void
.end method

.method public static i(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Ljava/util/List;JILjava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const p3, 0x7fffffff

    .line 8
    int-to-long p3, p3

    .line 9
    const/16 p5, 0x20

    .line 11
    shl-long p5, p3, p5

    .line 13
    const-wide v0, 0xffffffffL

    .line 18
    and-long/2addr p3, v0

    .line 19
    or-long/2addr p3, p5

    .line 20
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/input/pointer/o0;->g(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;Ljava/util/List;J)V

    .line 23
    return-void
.end method

.method public static j(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;[Landroidx/compose/ui/input/pointer/u;JILjava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const p3, 0x7fffffff

    .line 8
    int-to-long p3, p3

    .line 9
    const/16 p5, 0x20

    .line 11
    shl-long p5, p3, p5

    .line 13
    const-wide v0, 0xffffffffL

    .line 18
    and-long/2addr p3, v0

    .line 19
    or-long/2addr p3, p5

    .line 20
    :cond_0
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/input/pointer/o0;->h(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/input/pointer/s;[Landroidx/compose/ui/input/pointer/u;J)V

    .line 23
    return-void
.end method

.method public static final k(Landroidx/compose/ui/input/pointer/f0;JFF)Landroidx/compose/ui/input/pointer/f0;
    .locals 23
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 4
    move-result-wide v1

    .line 5
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 8
    move-result-wide v9

    .line 9
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 12
    move-result v13

    .line 13
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 16
    move-result-wide v11

    .line 17
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 20
    move-result-wide v3

    .line 21
    add-long v3, v3, p1

    .line 23
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 26
    move-result-wide v5

    .line 27
    const/16 v0, 0x20

    .line 29
    shr-long/2addr v5, v0

    .line 30
    long-to-int v5, v5

    .line 31
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 34
    move-result v5

    .line 35
    add-float v5, v5, p3

    .line 37
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 40
    move-result-wide v6

    .line 41
    const-wide v14, 0xffffffffL

    .line 46
    and-long/2addr v6, v14

    .line 47
    long-to-int v6, v6

    .line 48
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 51
    move-result v6

    .line 52
    add-float v6, v6, p4

    .line 54
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 57
    move-result v5

    .line 58
    int-to-long v7, v5

    .line 59
    invoke-static {v6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 62
    move-result v5

    .line 63
    int-to-long v5, v5

    .line 64
    shl-long/2addr v7, v0

    .line 65
    and-long/2addr v5, v14

    .line 66
    or-long/2addr v5, v7

    .line 67
    new-instance v0, Landroidx/compose/ui/input/pointer/f0;

    .line 69
    const/16 v21, 0x1e00

    .line 71
    const/16 v22, 0x0

    .line 73
    const/4 v7, 0x1

    .line 74
    const/high16 v8, 0x3f800000    # 1.0f

    .line 76
    const/4 v14, 0x0

    .line 77
    const/4 v15, 0x0

    .line 78
    const-wide/16 v16, 0x0

    .line 80
    const/16 v18, 0x0

    .line 82
    const-wide/16 v19, 0x0

    .line 84
    invoke-direct/range {v0 .. v22}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJFJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 87
    return-object v0
.end method

.method public static synthetic l(Landroidx/compose/ui/input/pointer/f0;JFFILjava/lang/Object;)Landroidx/compose/ui/input/pointer/f0;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 6
    move p3, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x4

    .line 9
    if-eqz p5, :cond_1

    .line 11
    move p4, v0

    .line 12
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/input/pointer/o0;->k(Landroidx/compose/ui/input/pointer/f0;JFF)Landroidx/compose/ui/input/pointer/f0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final m(Landroidx/compose/ui/input/pointer/f0;JFF)Landroidx/compose/ui/input/pointer/f0;
    .locals 23
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 4
    move-result-wide v1

    .line 5
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 8
    move-result-wide v9

    .line 9
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 12
    move-result v13

    .line 13
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 16
    move-result-wide v11

    .line 17
    invoke-static/range {p3 .. p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 20
    move-result v0

    .line 21
    int-to-long v3, v0

    .line 22
    invoke-static/range {p4 .. p4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 25
    move-result v0

    .line 26
    int-to-long v5, v0

    .line 27
    const/16 v0, 0x20

    .line 29
    shl-long/2addr v3, v0

    .line 30
    const-wide v7, 0xffffffffL

    .line 35
    and-long/2addr v5, v7

    .line 36
    or-long/2addr v5, v3

    .line 37
    new-instance v0, Landroidx/compose/ui/input/pointer/f0;

    .line 39
    const/16 v21, 0x1e00

    .line 41
    const/16 v22, 0x0

    .line 43
    const/4 v7, 0x1

    .line 44
    const/high16 v8, 0x3f800000    # 1.0f

    .line 46
    const/4 v14, 0x0

    .line 47
    const/4 v15, 0x0

    .line 48
    const-wide/16 v16, 0x0

    .line 50
    const/16 v18, 0x0

    .line 52
    const-wide/16 v19, 0x0

    .line 54
    move-wide/from16 v3, p1

    .line 56
    invoke-direct/range {v0 .. v22}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJFJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 59
    return-object v0
.end method

.method public static synthetic n(Landroidx/compose/ui/input/pointer/f0;JFFILjava/lang/Object;)Landroidx/compose/ui/input/pointer/f0;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p6, :cond_0

    .line 6
    move p3, v0

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x4

    .line 9
    if-eqz p5, :cond_1

    .line 11
    move p4, v0

    .line 12
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/input/pointer/o0;->m(Landroidx/compose/ui/input/pointer/f0;JFF)Landroidx/compose/ui/input/pointer/f0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final o(Landroidx/compose/ui/input/pointer/f0;J)Landroidx/compose/ui/input/pointer/f0;
    .locals 23
    .param p0    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 4
    move-result-wide v1

    .line 5
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 8
    move-result-wide v9

    .line 9
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 12
    move-result v13

    .line 13
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 16
    move-result-wide v11

    .line 17
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 20
    move-result-wide v5

    .line 21
    new-instance v0, Landroidx/compose/ui/input/pointer/f0;

    .line 23
    const/16 v21, 0x1e00

    .line 25
    const/16 v22, 0x0

    .line 27
    const/4 v7, 0x0

    .line 28
    const/high16 v8, 0x3f800000    # 1.0f

    .line 30
    const/4 v14, 0x0

    .line 31
    const/4 v15, 0x0

    .line 32
    const-wide/16 v16, 0x0

    .line 34
    const/16 v18, 0x0

    .line 36
    const-wide/16 v19, 0x0

    .line 38
    move-wide/from16 v3, p1

    .line 40
    invoke-direct/range {v0 .. v22}, Landroidx/compose/ui/input/pointer/f0;-><init>(JJJZFJJZZIJFJILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 43
    return-object v0
.end method
