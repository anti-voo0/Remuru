.class public final Landroidx/compose/material/rl;
.super Ljava/lang/Object;
.source "SwipeToDismiss.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSwipeToDismiss.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwipeToDismiss.kt\nandroidx/compose/material/SwipeToDismissKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,227:1\n1047#2,6:228\n1047#2,6:234\n1047#2,6:240\n1047#2,6:249\n1047#2,6:333\n32#3:246\n80#4:247\n75#5:248\n70#6:255\n67#6,9:256\n77#6:383\n79#7,6:265\n86#7,3:280\n89#7,2:289\n79#7,6:302\n86#7,3:317\n89#7,2:326\n93#7:331\n79#7,6:349\n86#7,3:364\n89#7,2:373\n93#7:378\n93#7:382\n347#8,9:271\n356#8:291\n347#8,9:308\n356#8,3:328\n347#8,9:355\n356#8,3:375\n357#8,2:380\n4206#9,6:283\n4206#9,6:320\n4206#9,6:367\n99#10:292\n96#10,9:293\n106#10:332\n99#10:339\n96#10,9:340\n106#10:379\n113#11:384\n*S KotlinDebug\n*F\n+ 1 SwipeToDismiss.kt\nandroidx/compose/material/SwipeToDismissKt\n*L\n135#1:228,6\n137#1:234,6\n161#1:240,6\n175#1:249,6\n201#1:333,6\n201#1:246\n201#1:247\n169#1:248\n182#1:255\n182#1:256,9\n182#1:383\n182#1:265,6\n182#1:280,3\n182#1:289,2\n198#1:302,6\n198#1:317,3\n198#1:326,2\n198#1:331\n199#1:349,6\n199#1:364,3\n199#1:373,2\n199#1:378\n182#1:382\n182#1:271,9\n182#1:291\n198#1:308,9\n198#1:328,3\n199#1:355,9\n199#1:375,3\n182#1:380,2\n182#1:283,6\n198#1:320,6\n199#1:367,6\n198#1:292\n198#1:293,9\n198#1:332\n199#1:339\n199#1:340,9\n199#1:379\n226#1:384\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a/\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0014\u0008\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u0083\u0001\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0008\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u000e\u0008\u0002\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0014\u0008\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u000e0\u00022\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0002\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0002\u0008\u00132\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u0002\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0002\u0008\u0013H\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a!\u0010\u001a\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0000H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\"\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/compose/material/z7;",
        "initialValue",
        "Lkotlin/Function1;",
        "",
        "confirmStateChange",
        "Landroidx/compose/material/y7;",
        "o",
        "(Landroidx/compose/material/z7;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/y7;",
        "state",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "",
        "Landroidx/compose/material/u7;",
        "directions",
        "Landroidx/compose/material/lq;",
        "dismissThresholds",
        "Landroidx/compose/foundation/layout/f9;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "background",
        "dismissContent",
        "h",
        "(Landroidx/compose/material/y7;Landroidx/compose/ui/g0;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "from",
        "to",
        "n",
        "(Landroidx/compose/material/z7;Landroidx/compose/material/z7;)Landroidx/compose/material/u7;",
        "Landroidx/compose/ui/unit/i;",
        "a",
        "F",
        "DISMISS_THRESHOLD",
        "material"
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
        "SMAP\nSwipeToDismiss.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwipeToDismiss.kt\nandroidx/compose/material/SwipeToDismissKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,227:1\n1047#2,6:228\n1047#2,6:234\n1047#2,6:240\n1047#2,6:249\n1047#2,6:333\n32#3:246\n80#4:247\n75#5:248\n70#6:255\n67#6,9:256\n77#6:383\n79#7,6:265\n86#7,3:280\n89#7,2:289\n79#7,6:302\n86#7,3:317\n89#7,2:326\n93#7:331\n79#7,6:349\n86#7,3:364\n89#7,2:373\n93#7:378\n93#7:382\n347#8,9:271\n356#8:291\n347#8,9:308\n356#8,3:328\n347#8,9:355\n356#8,3:375\n357#8,2:380\n4206#9,6:283\n4206#9,6:320\n4206#9,6:367\n99#10:292\n96#10,9:293\n106#10:332\n99#10:339\n96#10,9:340\n106#10:379\n113#11:384\n*S KotlinDebug\n*F\n+ 1 SwipeToDismiss.kt\nandroidx/compose/material/SwipeToDismissKt\n*L\n135#1:228,6\n137#1:234,6\n161#1:240,6\n175#1:249,6\n201#1:333,6\n201#1:246\n201#1:247\n169#1:248\n182#1:255\n182#1:256,9\n182#1:383\n182#1:265,6\n182#1:280,3\n182#1:289,2\n198#1:302,6\n198#1:317,3\n198#1:326,2\n198#1:331\n199#1:349,6\n199#1:364,3\n199#1:373,2\n199#1:378\n182#1:382\n182#1:271,9\n182#1:291\n198#1:308,9\n198#1:328,3\n199#1:355,9\n199#1:375,3\n182#1:380,2\n182#1:283,6\n198#1:320,6\n199#1:367,6\n198#1:292\n198#1:293,9\n198#1:332\n199#1:339\n199#1:340,9\n199#1:379\n226#1:384\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x38

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material/rl;->a:F

    .line 6
    return-void
.end method

.method public static synthetic a(Ljava/util/Set;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/y7;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/n0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material/rl;->j(Ljava/util/Set;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/y7;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/n0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material/u7;)Landroidx/compose/material/hb;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/rl;->i(Landroidx/compose/material/u7;)Landroidx/compose/material/hb;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/material/y7;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/unit/r;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/rl;->l(Landroidx/compose/material/y7;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/unit/r;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/material/z7;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static e(Landroidx/compose/material/z7;Lkotlin/jvm/functions/Function1;)Landroidx/compose/material/y7;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/y7;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/material/y7;-><init>(Landroidx/compose/material/z7;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method

.method public static synthetic f(Landroidx/compose/material/y7;Landroidx/compose/ui/g0;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/rl;->m(Landroidx/compose/material/y7;Landroidx/compose/ui/g0;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Lkotlin/jvm/functions/Function1;Landroidx/compose/material/z7;Landroidx/compose/material/z7;)Landroidx/compose/material/lq;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/rl;->k(Lkotlin/jvm/functions/Function1;Landroidx/compose/material/z7;Landroidx/compose/material/z7;)Landroidx/compose/material/lq;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final h(Landroidx/compose/material/y7;Landroidx/compose/ui/g0;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 20
    .param p0    # Landroidx/compose/material/y7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/util/Set;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1fc4
        key = -0x94b7eb
        startOffset = 0x1841
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material/y7;",
            "Landroidx/compose/ui/g0;",
            "Ljava/util/Set<",
            "+",
            "Landroidx/compose/material/u7;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/material/u7;",
            "+",
            "Landroidx/compose/material/lq;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/f9;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/f9;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v7, p7

    .line 3
    const v0, -0x94b7eb

    .line 6
    move-object/from16 v1, p6

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v12

    .line 12
    and-int/lit8 v1, v7, 0x6

    .line 14
    if-nez v1, :cond_1

    .line 16
    move-object/from16 v1, p0

    .line 18
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v7

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object/from16 v1, p0

    .line 31
    move v2, v7

    .line 32
    :goto_1
    and-int/lit8 v3, p8, 0x2

    .line 34
    if-eqz v3, :cond_3

    .line 36
    or-int/lit8 v2, v2, 0x30

    .line 38
    :cond_2
    move-object/from16 v4, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v4, v7, 0x30

    .line 43
    if-nez v4, :cond_2

    .line 45
    move-object/from16 v4, p1

    .line 47
    invoke-interface {v12, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_4

    .line 53
    const/16 v5, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v5, 0x10

    .line 58
    :goto_2
    or-int/2addr v2, v5

    .line 59
    :goto_3
    and-int/lit8 v5, p8, 0x4

    .line 61
    if-eqz v5, :cond_6

    .line 63
    or-int/lit16 v2, v2, 0x180

    .line 65
    :cond_5
    move-object/from16 v6, p2

    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v6, v7, 0x180

    .line 70
    if-nez v6, :cond_5

    .line 72
    move-object/from16 v6, p2

    .line 74
    invoke-interface {v12, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_7

    .line 80
    const/16 v8, 0x100

    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v8, 0x80

    .line 85
    :goto_4
    or-int/2addr v2, v8

    .line 86
    :goto_5
    and-int/lit8 v8, p8, 0x8

    .line 88
    if-eqz v8, :cond_9

    .line 90
    or-int/lit16 v2, v2, 0xc00

    .line 92
    :cond_8
    move-object/from16 v9, p3

    .line 94
    goto :goto_7

    .line 95
    :cond_9
    and-int/lit16 v9, v7, 0xc00

    .line 97
    if-nez v9, :cond_8

    .line 99
    move-object/from16 v9, p3

    .line 101
    invoke-interface {v12, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 104
    move-result v10

    .line 105
    if-eqz v10, :cond_a

    .line 107
    const/16 v10, 0x800

    .line 109
    goto :goto_6

    .line 110
    :cond_a
    const/16 v10, 0x400

    .line 112
    :goto_6
    or-int/2addr v2, v10

    .line 113
    :goto_7
    and-int/lit16 v10, v7, 0x6000

    .line 115
    if-nez v10, :cond_c

    .line 117
    move-object/from16 v10, p4

    .line 119
    invoke-interface {v12, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 122
    move-result v11

    .line 123
    if-eqz v11, :cond_b

    .line 125
    const/16 v11, 0x4000

    .line 127
    goto :goto_8

    .line 128
    :cond_b
    const/16 v11, 0x2000

    .line 130
    :goto_8
    or-int/2addr v2, v11

    .line 131
    goto :goto_9

    .line 132
    :cond_c
    move-object/from16 v10, p4

    .line 134
    :goto_9
    const/high16 v11, 0x30000

    .line 136
    and-int/2addr v11, v7

    .line 137
    if-nez v11, :cond_e

    .line 139
    move-object/from16 v11, p5

    .line 141
    invoke-interface {v12, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 144
    move-result v13

    .line 145
    if-eqz v13, :cond_d

    .line 147
    const/high16 v13, 0x20000

    .line 149
    goto :goto_a

    .line 150
    :cond_d
    const/high16 v13, 0x10000

    .line 152
    :goto_a
    or-int/2addr v2, v13

    .line 153
    goto :goto_b

    .line 154
    :cond_e
    move-object/from16 v11, p5

    .line 156
    :goto_b
    const v13, 0x12493

    .line 159
    and-int/2addr v13, v2

    .line 160
    const v14, 0x12492

    .line 163
    const/4 v15, 0x1

    .line 164
    if-eq v13, v14, :cond_f

    .line 166
    move v13, v15

    .line 167
    goto :goto_c

    .line 168
    :cond_f
    const/4 v13, 0x0

    .line 169
    :goto_c
    and-int/lit8 v14, v2, 0x1

    .line 171
    invoke-interface {v12, v13, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 174
    move-result v13

    .line 175
    if-eqz v13, :cond_16

    .line 177
    if-eqz v3, :cond_10

    .line 179
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 181
    move/from16 v19, v8

    .line 183
    move-object v8, v3

    .line 184
    move/from16 v3, v19

    .line 186
    goto :goto_d

    .line 187
    :cond_10
    move v3, v8

    .line 188
    move-object v8, v4

    .line 189
    :goto_d
    if-eqz v5, :cond_11

    .line 191
    sget-object v4, Landroidx/compose/material/u7;->EndToStart:Landroidx/compose/material/u7;

    .line 193
    sget-object v5, Landroidx/compose/material/u7;->StartToEnd:Landroidx/compose/material/u7;

    .line 195
    filled-new-array {v4, v5}, [Landroidx/compose/material/u7;

    .line 198
    move-result-object v4

    .line 199
    invoke-static {v4}, Lkotlin/collections/SetsKt;->u([Ljava/lang/Object;)Ljava/util/Set;

    .line 202
    move-result-object v4

    .line 203
    move-object v14, v4

    .line 204
    goto :goto_e

    .line 205
    :cond_11
    move-object v14, v6

    .line 206
    :goto_e
    if-eqz v3, :cond_13

    .line 208
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 211
    move-result-object v3

    .line 212
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 214
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 217
    move-result-object v4

    .line 218
    if-ne v3, v4, :cond_12

    .line 220
    new-instance v3, Landroidx/compose/material/ml;

    .line 222
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 225
    invoke-interface {v12, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 228
    :cond_12
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 230
    move/from16 v19, v15

    .line 232
    move-object v15, v3

    .line 233
    move/from16 v3, v19

    .line 235
    goto :goto_f

    .line 236
    :cond_13
    move v3, v15

    .line 237
    move-object v15, v9

    .line 238
    :goto_f
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 241
    move-result v4

    .line 242
    if-eqz v4, :cond_14

    .line 244
    const/4 v4, -0x1

    .line 245
    const-string v5, "androidx.compose.material.SwipeToDismiss (SwipeToDismiss.kt:166)"

    .line 247
    invoke-static {v0, v2, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 250
    :cond_14
    new-instance v13, Landroidx/compose/material/nl;

    .line 252
    move-object/from16 v16, v1

    .line 254
    move-object/from16 v17, v10

    .line 256
    move-object/from16 v18, v11

    .line 258
    invoke-direct/range {v13 .. v18}, Landroidx/compose/material/nl;-><init>(Ljava/util/Set;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/y7;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;)V

    .line 261
    move-object v4, v14

    .line 262
    const/16 v0, 0x36

    .line 264
    const v1, -0x4c659a01

    .line 267
    invoke-static {v1, v3, v13, v12, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 270
    move-result-object v11

    .line 271
    shr-int/lit8 v0, v2, 0x3

    .line 273
    and-int/lit8 v0, v0, 0xe

    .line 275
    or-int/lit16 v13, v0, 0xc00

    .line 277
    const/4 v9, 0x0

    .line 278
    const/4 v10, 0x0

    .line 279
    const/4 v14, 0x6

    .line 280
    invoke-static/range {v8 .. v14}, Landroidx/compose/foundation/layout/m0;->d(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 283
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_15

    .line 289
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 292
    :cond_15
    move-object v3, v4

    .line 293
    move-object v2, v8

    .line 294
    move-object v4, v15

    .line 295
    goto :goto_10

    .line 296
    :cond_16
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 299
    move-object v2, v4

    .line 300
    move-object v3, v6

    .line 301
    move-object v4, v9

    .line 302
    :goto_10
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 305
    move-result-object v9

    .line 306
    if-eqz v9, :cond_17

    .line 308
    new-instance v0, Landroidx/compose/material/ol;

    .line 310
    move-object/from16 v1, p0

    .line 312
    move-object/from16 v5, p4

    .line 314
    move-object/from16 v6, p5

    .line 316
    move/from16 v8, p8

    .line 318
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material/ol;-><init>(Landroidx/compose/material/y7;Landroidx/compose/ui/g0;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;II)V

    .line 321
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 323
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 326
    :cond_17
    return-void
.end method

.method private static final i(Landroidx/compose/material/u7;)Landroidx/compose/material/hb;
    .locals 2

    .prologue
    .line 1
    new-instance p0, Landroidx/compose/material/hb;

    .line 3
    sget v0, Landroidx/compose/material/rl;->a:F

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {p0, v0, v1}, Landroidx/compose/material/hb;-><init>(FLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 9
    return-object p0
.end method

.method private static final j(Ljava/util/Set;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/y7;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/n0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1fc4
        key = -0x4c659a01
        startOffset = 0x19d5
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v12, p6

    .line 3
    and-int/lit8 v0, p7, 0x6

    .line 5
    if-nez v0, :cond_1

    .line 7
    move-object/from16 v0, p5

    .line 9
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    const/4 v1, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x2

    .line 18
    :goto_0
    or-int v1, p7, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move-object/from16 v0, p5

    .line 23
    move/from16 v1, p7

    .line 25
    :goto_1
    and-int/lit8 v2, v1, 0x13

    .line 27
    const/4 v3, 0x1

    .line 28
    const/16 v4, 0x12

    .line 30
    const/4 v13, 0x0

    .line 31
    if-eq v2, v4, :cond_2

    .line 33
    move v2, v3

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    move v2, v13

    .line 36
    :goto_2
    and-int/lit8 v4, v1, 0x1

    .line 38
    invoke-interface {v12, v2, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_1a

    .line 44
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_3

    .line 50
    const-string v2, "androidx.compose.material.SwipeToDismiss.<anonymous> (SwipeToDismiss.kt:167)"

    .line 52
    const v4, -0x4c659a01

    .line 55
    const/4 v5, -0x1

    .line 56
    invoke-static {v4, v1, v5, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 59
    :cond_3
    invoke-interface {v0}, Landroidx/compose/foundation/layout/n0;->j()J

    .line 62
    move-result-wide v0

    .line 63
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 66
    move-result v0

    .line 67
    int-to-float v0, v0

    .line 68
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 71
    move-result-object v1

    .line 72
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 75
    move-result-object v1

    .line 76
    sget-object v2, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 78
    if-ne v1, v2, :cond_4

    .line 80
    move v5, v3

    .line 81
    goto :goto_3

    .line 82
    :cond_4
    move v5, v13

    .line 83
    :goto_3
    const/4 v1, 0x0

    .line 84
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 87
    move-result-object v1

    .line 88
    sget-object v2, Landroidx/compose/material/z7;->Default:Landroidx/compose/material/z7;

    .line 90
    new-instance v4, Lkotlin/Pair;

    .line 92
    invoke-direct {v4, v1, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 95
    filled-new-array {v4}, [Lkotlin/Pair;

    .line 98
    move-result-object v1

    .line 99
    invoke-static {v1}, Lkotlin/collections/MapsKt;->j0([Lkotlin/Pair;)Ljava/util/Map;

    .line 102
    move-result-object v1

    .line 103
    sget-object v4, Landroidx/compose/material/u7;->StartToEnd:Landroidx/compose/material/u7;

    .line 105
    invoke-interface {p0, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 108
    move-result v6

    .line 109
    if-eqz v6, :cond_5

    .line 111
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 114
    move-result-object v6

    .line 115
    sget-object v7, Landroidx/compose/material/z7;->DismissedToEnd:Landroidx/compose/material/z7;

    .line 117
    new-instance v8, Lkotlin/Pair;

    .line 119
    invoke-direct {v8, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 122
    invoke-virtual {v8}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 125
    move-result-object v6

    .line 126
    invoke-virtual {v8}, Lkotlin/Pair;->f()Ljava/lang/Object;

    .line 129
    move-result-object v7

    .line 130
    invoke-interface {v1, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    :cond_5
    sget-object v6, Landroidx/compose/material/u7;->EndToStart:Landroidx/compose/material/u7;

    .line 135
    invoke-interface {p0, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 138
    move-result v7

    .line 139
    if-eqz v7, :cond_6

    .line 141
    neg-float v7, v0

    .line 142
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 145
    move-result-object v7

    .line 146
    sget-object v8, Landroidx/compose/material/z7;->DismissedToStart:Landroidx/compose/material/z7;

    .line 148
    new-instance v9, Lkotlin/Pair;

    .line 150
    invoke-direct {v9, v7, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 153
    invoke-virtual {v9}, Lkotlin/Pair;->e()Ljava/lang/Object;

    .line 156
    move-result-object v7

    .line 157
    invoke-virtual {v9}, Lkotlin/Pair;->f()Ljava/lang/Object;

    .line 160
    move-result-object v8

    .line 161
    invoke-interface {v1, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    :cond_6
    invoke-interface {v12, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 167
    move-result v7

    .line 168
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 171
    move-result-object v8

    .line 172
    if-nez v7, :cond_7

    .line 174
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 176
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 179
    move-result-object v7

    .line 180
    if-ne v8, v7, :cond_8

    .line 182
    :cond_7
    new-instance v8, Landroidx/compose/material/pl;

    .line 184
    invoke-direct {v8, p1}, Landroidx/compose/material/pl;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 187
    invoke-interface {v12, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 190
    :cond_8
    move-object v7, v8

    .line 191
    check-cast v7, Lkotlin/jvm/functions/Function2;

    .line 193
    invoke-interface {p0, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 196
    move-result p1

    .line 197
    const/high16 v6, 0x41a00000    # 20.0f

    .line 199
    const/high16 v8, 0x41200000    # 10.0f

    .line 201
    if-eqz p1, :cond_9

    .line 203
    move p1, v8

    .line 204
    goto :goto_4

    .line 205
    :cond_9
    move p1, v6

    .line 206
    :goto_4
    invoke-interface {p0, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 209
    move-result p0

    .line 210
    if-eqz p0, :cond_a

    .line 212
    move v6, v8

    .line 213
    :cond_a
    sget-object p0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 215
    move v4, v3

    .line 216
    sget-object v3, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 218
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/material/em;->t()Ljava/lang/Object;

    .line 221
    move-result-object v8

    .line 222
    if-ne v8, v2, :cond_b

    .line 224
    goto :goto_5

    .line 225
    :cond_b
    move v4, v13

    .line 226
    :goto_5
    new-instance v8, Landroidx/compose/material/fh;

    .line 228
    invoke-direct {v8, v0, p1, v6}, Landroidx/compose/material/fh;-><init>(FFF)V

    .line 231
    const/4 v6, 0x0

    .line 232
    const/4 v9, 0x0

    .line 233
    const/16 v10, 0x120

    .line 235
    const/4 v11, 0x0

    .line 236
    move-object v0, p0

    .line 237
    move-object v2, v1

    .line 238
    move-object/from16 v1, p2

    .line 240
    invoke-static/range {v0 .. v11}, Landroidx/compose/material/xl;->v(Landroidx/compose/ui/g0;Landroidx/compose/material/em;Ljava/util/Map;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/fh;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 243
    move-result-object p0

    .line 244
    sget-object p1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 246
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 249
    move-result-object v2

    .line 250
    invoke-static {v2, v13}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 253
    move-result-object v2

    .line 254
    invoke-static {v12, v13}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 257
    move-result v3

    .line 258
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 261
    move-result-object v4

    .line 262
    invoke-static {v12, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 265
    move-result-object p0

    .line 266
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 268
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 271
    move-result-object v6

    .line 272
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 275
    move-result-object v7

    .line 276
    const/4 v8, 0x0

    .line 277
    if-eqz v7, :cond_19

    .line 279
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->A()V

    .line 282
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->Y()Z

    .line 285
    move-result v7

    .line 286
    if-eqz v7, :cond_c

    .line 288
    invoke-interface {v12, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 291
    goto :goto_6

    .line 292
    :cond_c
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->v()V

    .line 295
    :goto_6
    invoke-static {v5, v12, v2, v12, v4}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 298
    move-result-object v2

    .line 299
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->Y()Z

    .line 302
    move-result v4

    .line 303
    if-nez v4, :cond_d

    .line 305
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 308
    move-result-object v4

    .line 309
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 312
    move-result-object v6

    .line 313
    invoke-static {v4, v6}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 316
    move-result v4

    .line 317
    if-nez v4, :cond_e

    .line 319
    :cond_d
    invoke-static {v3, v12, v3, v2}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 322
    :cond_e
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 325
    move-result-object v2

    .line 326
    invoke-static {v12, p0, v2}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 329
    sget-object p0, Landroidx/compose/foundation/layout/i0;->a:Landroidx/compose/foundation/layout/i0;

    .line 331
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/layout/i0;->f(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 334
    move-result-object p0

    .line 335
    sget-object v2, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 337
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 340
    move-result-object v3

    .line 341
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 344
    move-result-object v4

    .line 345
    invoke-static {v3, v4, v12, v13}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 348
    move-result-object v3

    .line 349
    invoke-static {v12, v13}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 352
    move-result v4

    .line 353
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 356
    move-result-object v6

    .line 357
    invoke-static {v12, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 360
    move-result-object p0

    .line 361
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 364
    move-result-object v7

    .line 365
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 368
    move-result-object v9

    .line 369
    if-eqz v9, :cond_18

    .line 371
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->A()V

    .line 374
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->Y()Z

    .line 377
    move-result v9

    .line 378
    if-eqz v9, :cond_f

    .line 380
    invoke-interface {v12, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 383
    goto :goto_7

    .line 384
    :cond_f
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->v()V

    .line 387
    :goto_7
    invoke-static {v5, v12, v3, v12, v6}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 390
    move-result-object v3

    .line 391
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->Y()Z

    .line 394
    move-result v6

    .line 395
    if-nez v6, :cond_10

    .line 397
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 400
    move-result-object v6

    .line 401
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 404
    move-result-object v7

    .line 405
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 408
    move-result v6

    .line 409
    if-nez v6, :cond_11

    .line 411
    :cond_10
    invoke-static {v4, v12, v4, v3}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 414
    :cond_11
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 417
    move-result-object v3

    .line 418
    invoke-static {v12, p0, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 421
    sget-object p0, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 423
    const/4 v3, 0x6

    .line 424
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 427
    move-result-object v4

    .line 428
    move-object/from16 v6, p3

    .line 430
    invoke-interface {v6, p0, v12, v4}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 433
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->y()V

    .line 436
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 439
    move-result v4

    .line 440
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 443
    move-result-object v6

    .line 444
    if-nez v4, :cond_12

    .line 446
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 448
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 451
    move-result-object v4

    .line 452
    if-ne v6, v4, :cond_13

    .line 454
    :cond_12
    new-instance v6, Landroidx/compose/material/ql;

    .line 456
    invoke-direct {v6, v1}, Landroidx/compose/material/ql;-><init>(Landroidx/compose/material/y7;)V

    .line 459
    invoke-interface {v12, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 462
    :cond_13
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 464
    invoke-static {v0, v6}, Landroidx/compose/foundation/layout/q7;->j(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 467
    move-result-object v0

    .line 468
    invoke-virtual {v2}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 471
    move-result-object v1

    .line 472
    invoke-virtual {p1}, Landroidx/compose/ui/e$a;->w()Landroidx/compose/ui/e$c;

    .line 475
    move-result-object p1

    .line 476
    invoke-static {v1, p1, v12, v13}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 479
    move-result-object p1

    .line 480
    invoke-static {v12, v13}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 483
    move-result v1

    .line 484
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 487
    move-result-object v2

    .line 488
    invoke-static {v12, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 491
    move-result-object v0

    .line 492
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 495
    move-result-object v4

    .line 496
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 499
    move-result-object v6

    .line 500
    if-eqz v6, :cond_17

    .line 502
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->A()V

    .line 505
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->Y()Z

    .line 508
    move-result v6

    .line 509
    if-eqz v6, :cond_14

    .line 511
    invoke-interface {v12, v4}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 514
    goto :goto_8

    .line 515
    :cond_14
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->v()V

    .line 518
    :goto_8
    invoke-static {v5, v12, p1, v12, v2}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 521
    move-result-object p1

    .line 522
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->Y()Z

    .line 525
    move-result v2

    .line 526
    if-nez v2, :cond_15

    .line 528
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 531
    move-result-object v2

    .line 532
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 535
    move-result-object v4

    .line 536
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 539
    move-result v2

    .line 540
    if-nez v2, :cond_16

    .line 542
    :cond_15
    invoke-static {v1, v12, v1, p1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 545
    :cond_16
    invoke-static {v5, v12, v0, v3}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 548
    move-result-object p1

    .line 549
    move-object/from16 v0, p4

    .line 551
    invoke-interface {v0, p0, v12, p1}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 554
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->y()V

    .line 557
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->y()V

    .line 560
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 563
    move-result p0

    .line 564
    if-eqz p0, :cond_1b

    .line 566
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 569
    goto :goto_9

    .line 570
    :cond_17
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 573
    throw v8

    .line 574
    :cond_18
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 577
    throw v8

    .line 578
    :cond_19
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 581
    throw v8

    .line 582
    :cond_1a
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 585
    :cond_1b
    :goto_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 587
    return-object p0
.end method

.method private static final k(Lkotlin/jvm/functions/Function1;Landroidx/compose/material/z7;Landroidx/compose/material/z7;)Landroidx/compose/material/lq;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/material/rl;->n(Landroidx/compose/material/z7;Landroidx/compose/material/z7;)Landroidx/compose/material/u7;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Landroidx/compose/material/lq;

    .line 14
    return-object p0
.end method

.method private static final l(Landroidx/compose/material/y7;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/unit/r;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material/em;->z()Landroidx/compose/runtime/d9;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Number;

    .line 11
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 14
    move-result p0

    .line 15
    invoke-static {p0}, Lkotlin/math/MathKt;->L0(F)I

    .line 18
    move-result p0

    .line 19
    int-to-long p0, p0

    .line 20
    const/16 v0, 0x20

    .line 22
    shl-long/2addr p0, v0

    .line 23
    const/4 v0, 0x0

    .line 24
    int-to-long v0, v0

    .line 25
    const-wide v2, 0xffffffffL

    .line 30
    and-long/2addr v0, v2

    .line 31
    or-long/2addr p0, v0

    .line 32
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private static final m(Landroidx/compose/material/y7;Landroidx/compose/ui/g0;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    or-int/lit8 v0, p6, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v8

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move/from16 v9, p7

    .line 15
    move-object/from16 v7, p8

    .line 17
    invoke-static/range {v1 .. v9}, Landroidx/compose/material/rl;->h(Landroidx/compose/material/y7;Landroidx/compose/ui/g0;Ljava/util/Set;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final n(Landroidx/compose/material/z7;Landroidx/compose/material/z7;)Landroidx/compose/material/u7;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    sget-object v1, Landroidx/compose/material/z7;->Default:Landroidx/compose/material/z7;

    .line 6
    if-ne p0, v1, :cond_0

    .line 8
    return-object v0

    .line 9
    :cond_0
    if-ne p0, p1, :cond_1

    .line 11
    sget-object v1, Landroidx/compose/material/z7;->DismissedToEnd:Landroidx/compose/material/z7;

    .line 13
    if-ne p0, v1, :cond_1

    .line 15
    sget-object p0, Landroidx/compose/material/u7;->StartToEnd:Landroidx/compose/material/u7;

    .line 17
    return-object p0

    .line 18
    :cond_1
    if-ne p0, p1, :cond_2

    .line 20
    sget-object v1, Landroidx/compose/material/z7;->DismissedToStart:Landroidx/compose/material/z7;

    .line 22
    if-ne p0, v1, :cond_2

    .line 24
    sget-object p0, Landroidx/compose/material/u7;->EndToStart:Landroidx/compose/material/u7;

    .line 26
    return-object p0

    .line 27
    :cond_2
    sget-object v1, Landroidx/compose/material/z7;->Default:Landroidx/compose/material/z7;

    .line 29
    if-ne p0, v1, :cond_3

    .line 31
    sget-object v2, Landroidx/compose/material/z7;->DismissedToEnd:Landroidx/compose/material/z7;

    .line 33
    if-ne p1, v2, :cond_3

    .line 35
    sget-object p0, Landroidx/compose/material/u7;->StartToEnd:Landroidx/compose/material/u7;

    .line 37
    return-object p0

    .line 38
    :cond_3
    if-ne p0, v1, :cond_4

    .line 40
    sget-object v2, Landroidx/compose/material/z7;->DismissedToStart:Landroidx/compose/material/z7;

    .line 42
    if-ne p1, v2, :cond_4

    .line 44
    sget-object p0, Landroidx/compose/material/u7;->EndToStart:Landroidx/compose/material/u7;

    .line 46
    return-object p0

    .line 47
    :cond_4
    sget-object v2, Landroidx/compose/material/z7;->DismissedToEnd:Landroidx/compose/material/z7;

    .line 49
    if-ne p0, v2, :cond_5

    .line 51
    if-ne p1, v1, :cond_5

    .line 53
    sget-object p0, Landroidx/compose/material/u7;->StartToEnd:Landroidx/compose/material/u7;

    .line 55
    return-object p0

    .line 56
    :cond_5
    sget-object v2, Landroidx/compose/material/z7;->DismissedToStart:Landroidx/compose/material/z7;

    .line 58
    if-ne p0, v2, :cond_6

    .line 60
    if-ne p1, v1, :cond_6

    .line 62
    sget-object p0, Landroidx/compose/material/u7;->EndToStart:Landroidx/compose/material/u7;

    .line 64
    return-object p0

    .line 65
    :cond_6
    return-object v0
.end method

.method public static final o(Landroidx/compose/material/z7;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/y7;
    .locals 6
    .param p0    # Landroidx/compose/material/z7;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material/ga;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x154f
        key = -0x6884a20e
        startOffset = 0x142f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material/z7;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/material/z7;",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/material/y7;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x1

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object p0, Landroidx/compose/material/z7;->Default:Landroidx/compose/material/z7;

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 9
    if-eqz p4, :cond_2

    .line 11
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    sget-object p4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 17
    invoke-virtual {p4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 20
    move-result-object p4

    .line 21
    if-ne p1, p4, :cond_1

    .line 23
    new-instance p1, Landroidx/compose/material/kl;

    .line 25
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 28
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 31
    :cond_1
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 33
    :cond_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 36
    move-result p4

    .line 37
    if-eqz p4, :cond_3

    .line 39
    const-string p4, "androidx.compose.material.rememberDismissState (SwipeToDismiss.kt:135)"

    .line 41
    const v0, -0x6884a20e

    .line 44
    const/4 v1, -0x1

    .line 45
    invoke-static {v0, p3, v1, p4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 48
    :cond_3
    const/4 p4, 0x0

    .line 49
    new-array v0, p4, [Ljava/lang/Object;

    .line 51
    sget-object v1, Landroidx/compose/material/y7;->s:Landroidx/compose/material/y7$a;

    .line 53
    invoke-virtual {v1, p1}, Landroidx/compose/material/y7$a;->c(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 56
    move-result-object v1

    .line 57
    and-int/lit8 v2, p3, 0xe

    .line 59
    xor-int/lit8 v2, v2, 0x6

    .line 61
    const/4 v3, 0x1

    .line 62
    const/4 v4, 0x4

    .line 63
    if-le v2, v4, :cond_4

    .line 65
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 68
    move-result v2

    .line 69
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 72
    move-result v2

    .line 73
    if-nez v2, :cond_5

    .line 75
    :cond_4
    and-int/lit8 v2, p3, 0x6

    .line 77
    if-ne v2, v4, :cond_6

    .line 79
    :cond_5
    move v2, v3

    .line 80
    goto :goto_0

    .line 81
    :cond_6
    move v2, p4

    .line 82
    :goto_0
    and-int/lit8 v4, p3, 0x70

    .line 84
    xor-int/lit8 v4, v4, 0x30

    .line 86
    const/16 v5, 0x20

    .line 88
    if-le v4, v5, :cond_7

    .line 90
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 93
    move-result v4

    .line 94
    if-nez v4, :cond_9

    .line 96
    :cond_7
    and-int/lit8 p3, p3, 0x30

    .line 98
    if-ne p3, v5, :cond_8

    .line 100
    goto :goto_1

    .line 101
    :cond_8
    move v3, p4

    .line 102
    :cond_9
    :goto_1
    or-int p3, v2, v3

    .line 104
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 107
    move-result-object v2

    .line 108
    if-nez p3, :cond_a

    .line 110
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 112
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 115
    move-result-object p3

    .line 116
    if-ne v2, p3, :cond_b

    .line 118
    :cond_a
    new-instance v2, Landroidx/compose/material/ll;

    .line 120
    invoke-direct {v2, p0, p1}, Landroidx/compose/material/ll;-><init>(Landroidx/compose/material/z7;Lkotlin/jvm/functions/Function1;)V

    .line 123
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 126
    :cond_b
    check-cast v2, Lkotlin/jvm/functions/Function0;

    .line 128
    invoke-static {v0, v1, v2, p2, p4}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 131
    move-result-object p0

    .line 132
    check-cast p0, Landroidx/compose/material/y7;

    .line 134
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 137
    move-result p1

    .line 138
    if-eqz p1, :cond_c

    .line 140
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 143
    :cond_c
    return-object p0
.end method

.method private static final p(Landroidx/compose/material/z7;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method private static final q(Landroidx/compose/material/z7;Lkotlin/jvm/functions/Function1;)Landroidx/compose/material/y7;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/y7;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/material/y7;-><init>(Landroidx/compose/material/z7;Lkotlin/jvm/functions/Function1;)V

    .line 6
    return-object v0
.end method
