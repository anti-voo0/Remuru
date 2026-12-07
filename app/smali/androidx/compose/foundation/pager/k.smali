.class public final Landroidx/compose/foundation/pager/k;
.super Ljava/lang/Object;
.source "LazyLayoutPager.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/LazyLayoutPagerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,513:1\n118#2:514\n97#3,4:515\n1047#4,6:519\n1047#4,3:532\n1050#4,3:536\n1047#4,6:539\n1047#4,6:545\n1047#4,6:553\n1047#4,6:559\n1047#4,6:565\n615#5:525\n612#5,6:526\n613#6:535\n75#7:551\n75#7:552\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/LazyLayoutPagerKt\n*L\n92#1:514\n108#1:515,4\n114#1:519,6\n118#1:532,3\n118#1:536,3\n134#1:539,6\n140#1:545,6\n146#1:553,6\n150#1:559,6\n272#1:565,6\n118#1:525\n118#1:526,6\n118#1:535\n142#1:551\n143#1:552\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u00e5\u0001\u0010*\u001a\u00020&2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\u00062\u0008\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152#\u0010\u001c\u001a\u001f\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\u000c\u0008\u0018\u0012\u0008\u0008\u0019\u0012\u0004\u0008\u0008(\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00172\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!21\u0010)\u001a-\u0012\u0004\u0012\u00020$\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\u000c\u0008\u0018\u0012\u0008\u0008\u0019\u0012\u0004\u0008\u0008(%\u0012\u0004\u0012\u00020&0#\u00a2\u0006\u0002\u0008\'\u00a2\u0006\u0002\u0008(H\u0001\u00a2\u0006\u0004\u0008*\u0010+\u001a\u0083\u0001\u0010/\u001a\u0008\u0012\u0004\u0012\u00020.0,2\u0006\u0010\u0003\u001a\u00020\u000221\u0010)\u001a-\u0012\u0004\u0012\u00020$\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\u000c\u0008\u0018\u0012\u0008\u0008\u0019\u0012\u0004\u0008\u0008(%\u0012\u0004\u0012\u00020&0#\u00a2\u0006\u0002\u0008\'\u00a2\u0006\u0002\u0008(2#\u0010\u001c\u001a\u001f\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\u000c\u0008\u0018\u0012\u0008\u0008\u0019\u0012\u0004\u0008\u0008(\u001a\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00172\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020\u000f0,H\u0003\u00a2\u0006\u0004\u0008/\u00100\u001a\u001b\u00101\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u00081\u00102\u00a8\u00063"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/foundation/pager/o1;",
        "state",
        "Landroidx/compose/foundation/layout/g8;",
        "contentPadding",
        "",
        "reverseLayout",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "Landroidx/compose/foundation/gestures/l5;",
        "flingBehavior",
        "userScrollEnabled",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "",
        "beyondViewportPageCount",
        "Landroidx/compose/ui/unit/i;",
        "pageSpacing",
        "Landroidx/compose/foundation/pager/q;",
        "pageSize",
        "Landroidx/compose/ui/input/nestedscroll/a;",
        "pageNestedScrollConnection",
        "Lkotlin/Function1;",
        "Lkotlin/ParameterName;",
        "name",
        "index",
        "",
        "key",
        "Landroidx/compose/ui/e$b;",
        "horizontalAlignment",
        "Landroidx/compose/ui/e$c;",
        "verticalAlignment",
        "Landroidx/compose/foundation/gestures/snapping/o;",
        "snapPosition",
        "Lkotlin/Function2;",
        "Landroidx/compose/foundation/pager/a1;",
        "page",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "pageContent",
        "f",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/f5;IFLandroidx/compose/foundation/pager/q;Landroidx/compose/ui/input/nestedscroll/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V",
        "Lkotlin/Function0;",
        "pageCount",
        "Landroidx/compose/foundation/pager/q0;",
        "k",
        "(Landroidx/compose/foundation/pager/o1;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;",
        "j",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;)Landroidx/compose/ui/g0;",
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
        "SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/LazyLayoutPagerKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,513:1\n118#2:514\n97#3,4:515\n1047#4,6:519\n1047#4,3:532\n1050#4,3:536\n1047#4,6:539\n1047#4,6:545\n1047#4,6:553\n1047#4,6:559\n1047#4,6:565\n615#5:525\n612#5,6:526\n613#6:535\n75#7:551\n75#7:552\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/LazyLayoutPagerKt\n*L\n92#1:514\n108#1:515,4\n114#1:519,6\n118#1:532,3\n118#1:536,3\n134#1:539,6\n140#1:545,6\n146#1:553,6\n150#1:559,6\n272#1:565,6\n118#1:525\n118#1:526,6\n118#1:535\n142#1:551\n143#1:552\n*E\n"
    }
.end annotation


# direct methods
.method public static a(Landroidx/compose/foundation/pager/o1;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static b(Landroidx/compose/foundation/pager/o1;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/f5;IFLandroidx/compose/foundation/pager/q;Landroidx/compose/ui/input/nestedscroll/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p21}, Landroidx/compose/foundation/pager/k;->i(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/f5;IFLandroidx/compose/foundation/pager/q;Landroidx/compose/ui/input/nestedscroll/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/runtime/d9;Landroidx/compose/foundation/pager/o1;)Landroidx/compose/foundation/pager/q0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/pager/k;->m(Landroidx/compose/runtime/d9;Landroidx/compose/foundation/pager/o1;)Landroidx/compose/foundation/pager/q0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/pager/n0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/pager/k;->l(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/pager/n0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final f(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/f5;IFLandroidx/compose/foundation/pager/q;Landroidx/compose/ui/input/nestedscroll/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V
    .locals 35
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/gestures/l5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/foundation/pager/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/ui/input/nestedscroll/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p12    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p13    # Landroidx/compose/ui/e$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p14    # Landroidx/compose/ui/e$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p15    # Landroidx/compose/foundation/gestures/snapping/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p16    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p17    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x23cc
        key = -0x22247a99
        startOffset = 0xdeb
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/foundation/pager/o1;",
            "Landroidx/compose/foundation/layout/g8;",
            "Z",
            "Landroidx/compose/foundation/gestures/u3;",
            "Landroidx/compose/foundation/gestures/l5;",
            "Z",
            "Landroidx/compose/foundation/f5;",
            "IF",
            "Landroidx/compose/foundation/pager/q;",
            "Landroidx/compose/ui/input/nestedscroll/a;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/compose/ui/e$b;",
            "Landroidx/compose/ui/e$c;",
            "Landroidx/compose/foundation/gestures/snapping/o;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/foundation/pager/a1;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "III)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move/from16 v0, p3

    .line 7
    move-object/from16 v8, p5

    .line 9
    move/from16 v9, p6

    .line 11
    move-object/from16 v10, p11

    .line 13
    move/from16 v11, p18

    .line 15
    move/from16 v12, p19

    .line 17
    move/from16 v13, p20

    .line 19
    const v3, -0x22247a99

    .line 22
    move-object/from16 v4, p17

    .line 24
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 27
    move-result-object v15

    .line 28
    and-int/lit8 v4, v11, 0x6

    .line 30
    if-nez v4, :cond_1

    .line 32
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_0

    .line 38
    const/4 v4, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    const/4 v4, 0x2

    .line 41
    :goto_0
    or-int/2addr v4, v11

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    move v4, v11

    .line 44
    :goto_1
    and-int/lit8 v6, v11, 0x30

    .line 46
    if-nez v6, :cond_3

    .line 48
    invoke-interface {v15, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 51
    move-result v6

    .line 52
    if-eqz v6, :cond_2

    .line 54
    const/16 v6, 0x20

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/16 v6, 0x10

    .line 59
    :goto_2
    or-int/2addr v4, v6

    .line 60
    :cond_3
    and-int/lit16 v6, v11, 0x180

    .line 62
    const/16 v17, 0x100

    .line 64
    const/16 v18, 0x80

    .line 66
    if-nez v6, :cond_5

    .line 68
    move-object/from16 v6, p2

    .line 70
    invoke-interface {v15, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 73
    move-result v19

    .line 74
    if-eqz v19, :cond_4

    .line 76
    move/from16 v19, v17

    .line 78
    goto :goto_3

    .line 79
    :cond_4
    move/from16 v19, v18

    .line 81
    :goto_3
    or-int v4, v4, v19

    .line 83
    goto :goto_4

    .line 84
    :cond_5
    move-object/from16 v6, p2

    .line 86
    :goto_4
    and-int/lit16 v5, v11, 0xc00

    .line 88
    const/16 v19, 0x400

    .line 90
    const/16 v20, 0x800

    .line 92
    if-nez v5, :cond_7

    .line 94
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 97
    move-result v5

    .line 98
    if-eqz v5, :cond_6

    .line 100
    move/from16 v5, v20

    .line 102
    goto :goto_5

    .line 103
    :cond_6
    move/from16 v5, v19

    .line 105
    :goto_5
    or-int/2addr v4, v5

    .line 106
    :cond_7
    and-int/lit16 v5, v11, 0x6000

    .line 108
    const/16 v21, 0x2000

    .line 110
    const/16 v22, 0x4000

    .line 112
    if-nez v5, :cond_9

    .line 114
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Enum;->ordinal()I

    .line 117
    move-result v5

    .line 118
    invoke-interface {v15, v5}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 121
    move-result v5

    .line 122
    if-eqz v5, :cond_8

    .line 124
    move/from16 v5, v22

    .line 126
    goto :goto_6

    .line 127
    :cond_8
    move/from16 v5, v21

    .line 129
    :goto_6
    or-int/2addr v4, v5

    .line 130
    :cond_9
    const/high16 v5, 0x30000

    .line 132
    and-int v23, v11, v5

    .line 134
    const/high16 v24, 0x10000

    .line 136
    if-nez v23, :cond_b

    .line 138
    invoke-interface {v15, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 141
    move-result v23

    .line 142
    if-eqz v23, :cond_a

    .line 144
    const/high16 v23, 0x20000

    .line 146
    goto :goto_7

    .line 147
    :cond_a
    move/from16 v23, v24

    .line 149
    :goto_7
    or-int v4, v4, v23

    .line 151
    :cond_b
    const/high16 v23, 0x180000

    .line 153
    and-int v25, v11, v23

    .line 155
    const/high16 v26, 0x80000

    .line 157
    const/high16 v27, 0x100000

    .line 159
    if-nez v25, :cond_d

    .line 161
    invoke-interface {v15, v9}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 164
    move-result v25

    .line 165
    if-eqz v25, :cond_c

    .line 167
    move/from16 v25, v27

    .line 169
    goto :goto_8

    .line 170
    :cond_c
    move/from16 v25, v26

    .line 172
    :goto_8
    or-int v4, v4, v25

    .line 174
    :cond_d
    const/high16 v25, 0xc00000

    .line 176
    and-int v25, v11, v25

    .line 178
    move-object/from16 v0, p7

    .line 180
    if-nez v25, :cond_f

    .line 182
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 185
    move-result v25

    .line 186
    if-eqz v25, :cond_e

    .line 188
    const/high16 v25, 0x800000

    .line 190
    goto :goto_9

    .line 191
    :cond_e
    const/high16 v25, 0x400000

    .line 193
    :goto_9
    or-int v4, v4, v25

    .line 195
    :cond_f
    and-int/lit16 v3, v13, 0x100

    .line 197
    const/high16 v28, 0x6000000

    .line 199
    if-eqz v3, :cond_11

    .line 201
    or-int v4, v4, v28

    .line 203
    :cond_10
    move/from16 v28, v5

    .line 205
    move/from16 v5, p8

    .line 207
    goto :goto_b

    .line 208
    :cond_11
    and-int v28, v11, v28

    .line 210
    if-nez v28, :cond_10

    .line 212
    move/from16 v28, v5

    .line 214
    move/from16 v5, p8

    .line 216
    invoke-interface {v15, v5}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 219
    move-result v29

    .line 220
    if-eqz v29, :cond_12

    .line 222
    const/high16 v29, 0x4000000

    .line 224
    goto :goto_a

    .line 225
    :cond_12
    const/high16 v29, 0x2000000

    .line 227
    :goto_a
    or-int v4, v4, v29

    .line 229
    :goto_b
    and-int/lit16 v7, v13, 0x200

    .line 231
    const/high16 v30, 0x30000000

    .line 233
    if-eqz v7, :cond_13

    .line 235
    or-int v4, v4, v30

    .line 237
    move/from16 v14, p9

    .line 239
    goto :goto_d

    .line 240
    :cond_13
    and-int v30, v11, v30

    .line 242
    move/from16 v14, p9

    .line 244
    if-nez v30, :cond_15

    .line 246
    invoke-interface {v15, v14}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 249
    move-result v31

    .line 250
    if-eqz v31, :cond_14

    .line 252
    const/high16 v31, 0x20000000

    .line 254
    goto :goto_c

    .line 255
    :cond_14
    const/high16 v31, 0x10000000

    .line 257
    :goto_c
    or-int v4, v4, v31

    .line 259
    :cond_15
    :goto_d
    and-int/lit8 v31, v12, 0x6

    .line 261
    move-object/from16 v0, p10

    .line 263
    if-nez v31, :cond_17

    .line 265
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 268
    move-result v31

    .line 269
    if-eqz v31, :cond_16

    .line 271
    const/16 v31, 0x4

    .line 273
    goto :goto_e

    .line 274
    :cond_16
    const/16 v31, 0x2

    .line 276
    :goto_e
    or-int v31, v12, v31

    .line 278
    goto :goto_f

    .line 279
    :cond_17
    move/from16 v31, v12

    .line 281
    :goto_f
    and-int/lit8 v32, v12, 0x30

    .line 283
    if-nez v32, :cond_19

    .line 285
    invoke-interface {v15, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 288
    move-result v32

    .line 289
    if-eqz v32, :cond_18

    .line 291
    const/16 v29, 0x20

    .line 293
    goto :goto_10

    .line 294
    :cond_18
    const/16 v29, 0x10

    .line 296
    :goto_10
    or-int v31, v31, v29

    .line 298
    :cond_19
    and-int/lit16 v0, v12, 0x180

    .line 300
    if-nez v0, :cond_1b

    .line 302
    move-object/from16 v0, p12

    .line 304
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 307
    move-result v29

    .line 308
    if-eqz v29, :cond_1a

    .line 310
    goto :goto_11

    .line 311
    :cond_1a
    move/from16 v17, v18

    .line 313
    :goto_11
    or-int v31, v31, v17

    .line 315
    goto :goto_12

    .line 316
    :cond_1b
    move-object/from16 v0, p12

    .line 318
    :goto_12
    and-int/lit16 v0, v12, 0xc00

    .line 320
    if-nez v0, :cond_1d

    .line 322
    move-object/from16 v0, p13

    .line 324
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 327
    move-result v17

    .line 328
    if-eqz v17, :cond_1c

    .line 330
    move/from16 v19, v20

    .line 332
    :cond_1c
    or-int v31, v31, v19

    .line 334
    goto :goto_13

    .line 335
    :cond_1d
    move-object/from16 v0, p13

    .line 337
    :goto_13
    and-int/lit16 v0, v12, 0x6000

    .line 339
    if-nez v0, :cond_1f

    .line 341
    move-object/from16 v0, p14

    .line 343
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 346
    move-result v17

    .line 347
    if-eqz v17, :cond_1e

    .line 349
    move/from16 v21, v22

    .line 351
    :cond_1e
    or-int v31, v31, v21

    .line 353
    goto :goto_14

    .line 354
    :cond_1f
    move-object/from16 v0, p14

    .line 356
    :goto_14
    and-int v17, v12, v28

    .line 358
    move-object/from16 v0, p15

    .line 360
    if-nez v17, :cond_21

    .line 362
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 365
    move-result v17

    .line 366
    if-eqz v17, :cond_20

    .line 368
    const/high16 v24, 0x20000

    .line 370
    :cond_20
    or-int v31, v31, v24

    .line 372
    :cond_21
    and-int v17, v12, v23

    .line 374
    move-object/from16 v0, p16

    .line 376
    if-nez v17, :cond_23

    .line 378
    invoke-interface {v15, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 381
    move-result v17

    .line 382
    if-eqz v17, :cond_22

    .line 384
    move/from16 v26, v27

    .line 386
    :cond_22
    or-int v31, v31, v26

    .line 388
    :cond_23
    move/from16 v0, v31

    .line 390
    const v17, 0x12492493

    .line 393
    move/from16 v18, v3

    .line 395
    and-int v3, v4, v17

    .line 397
    const/16 v19, 0x1

    .line 399
    const v5, 0x12492492

    .line 402
    const/4 v1, 0x0

    .line 403
    if-ne v3, v5, :cond_25

    .line 405
    const v3, 0x92493

    .line 408
    and-int/2addr v3, v0

    .line 409
    const v5, 0x92492

    .line 412
    if-eq v3, v5, :cond_24

    .line 414
    goto :goto_15

    .line 415
    :cond_24
    move v3, v1

    .line 416
    goto :goto_16

    .line 417
    :cond_25
    :goto_15
    move/from16 v3, v19

    .line 419
    :goto_16
    and-int/lit8 v5, v4, 0x1

    .line 421
    invoke-interface {v15, v3, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 424
    move-result v3

    .line 425
    if-eqz v3, :cond_40

    .line 427
    if-eqz v18, :cond_26

    .line 429
    move v3, v1

    .line 430
    goto :goto_17

    .line 431
    :cond_26
    move/from16 v3, p8

    .line 433
    :goto_17
    if-eqz v7, :cond_27

    .line 435
    int-to-float v5, v1

    .line 436
    move v8, v5

    .line 437
    goto :goto_18

    .line 438
    :cond_27
    move v8, v14

    .line 439
    :goto_18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 442
    move-result v5

    .line 443
    if-eqz v5, :cond_28

    .line 445
    const-string v5, "androidx.compose.foundation.pager.Pager (LazyLayoutPager.kt:106)"

    .line 447
    const v7, -0x22247a99

    .line 450
    invoke-static {v7, v4, v0, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 453
    :cond_28
    if-ltz v3, :cond_29

    .line 455
    goto :goto_19

    .line 456
    :cond_29
    new-instance v5, Ljava/lang/StringBuilder;

    .line 458
    const-string v7, "beyondViewportPageCount should be greater than or equal to 0, you selected "

    .line 460
    invoke-direct {v5, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 463
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 466
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 469
    move-result-object v5

    .line 470
    invoke-static {v5}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 473
    :goto_19
    and-int/lit8 v14, v4, 0x70

    .line 475
    const/16 v5, 0x20

    .line 477
    if-ne v14, v5, :cond_2a

    .line 479
    move/from16 v7, v19

    .line 481
    goto :goto_1a

    .line 482
    :cond_2a
    move v7, v1

    .line 483
    :goto_1a
    invoke-interface {v15}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 486
    move-result-object v1

    .line 487
    if-nez v7, :cond_2b

    .line 489
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 491
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 494
    move-result-object v7

    .line 495
    if-ne v1, v7, :cond_2c

    .line 497
    :cond_2b
    new-instance v1, Landroidx/compose/foundation/pager/f;

    .line 499
    invoke-direct {v1, v2}, Landroidx/compose/foundation/pager/f;-><init>(Landroidx/compose/foundation/pager/o1;)V

    .line 502
    invoke-interface {v15, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 505
    :cond_2c
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 507
    shr-int/lit8 v7, v4, 0x3

    .line 509
    move-object/from16 p8, v1

    .line 511
    and-int/lit8 v1, v7, 0xe

    .line 513
    shr-int/lit8 v16, v0, 0xf

    .line 515
    and-int/lit8 v17, v16, 0x70

    .line 517
    or-int v17, v1, v17

    .line 519
    and-int/lit16 v5, v0, 0x380

    .line 521
    or-int v5, v17, v5

    .line 523
    move/from16 v17, v3

    .line 525
    move/from16 v18, v4

    .line 527
    move/from16 v33, v7

    .line 529
    move-object v6, v15

    .line 530
    const/16 v15, 0x20

    .line 532
    move-object/from16 v4, p12

    .line 534
    move-object/from16 v3, p16

    .line 536
    move v7, v5

    .line 537
    move-object/from16 v5, p8

    .line 539
    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/pager/k;->k(Landroidx/compose/foundation/pager/o1;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;

    .line 542
    move-result-object v5

    .line 543
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 546
    move-result-object v3

    .line 547
    sget-object v20, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 549
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 552
    move-result-object v4

    .line 553
    if-ne v3, v4, :cond_2d

    .line 555
    sget-object v3, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 557
    invoke-static {v3, v6}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    .line 560
    move-result-object v3

    .line 561
    invoke-interface {v6, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 564
    :cond_2d
    check-cast v3, Lkotlinx/coroutines/r0;

    .line 566
    if-ne v14, v15, :cond_2e

    .line 568
    move/from16 v4, v19

    .line 570
    goto :goto_1b

    .line 571
    :cond_2e
    const/4 v4, 0x0

    .line 572
    :goto_1b
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 575
    move-result-object v7

    .line 576
    if-nez v4, :cond_2f

    .line 578
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 581
    move-result-object v4

    .line 582
    if-ne v7, v4, :cond_30

    .line 584
    :cond_2f
    new-instance v7, Landroidx/compose/foundation/pager/g;

    .line 586
    invoke-direct {v7, v2}, Landroidx/compose/foundation/pager/g;-><init>(Landroidx/compose/foundation/pager/o1;)V

    .line 589
    invoke-interface {v6, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 592
    :cond_30
    check-cast v7, Lkotlin/jvm/functions/Function0;

    .line 594
    const v4, 0xfff0

    .line 597
    and-int v4, v18, v4

    .line 599
    shr-int/lit8 v21, v18, 0x9

    .line 601
    const/high16 v22, 0x70000

    .line 603
    and-int v23, v21, v22

    .line 605
    or-int v4, v4, v23

    .line 607
    const/high16 v23, 0x380000

    .line 609
    and-int v21, v21, v23

    .line 611
    or-int v4, v4, v21

    .line 613
    shl-int/lit8 v21, v0, 0x15

    .line 615
    const/high16 v23, 0x1c00000

    .line 617
    and-int v21, v21, v23

    .line 619
    or-int v4, v4, v21

    .line 621
    shl-int/lit8 v0, v0, 0xf

    .line 623
    const/high16 v21, 0xe000000

    .line 625
    and-int v21, v0, v21

    .line 627
    or-int v4, v4, v21

    .line 629
    const/high16 v21, 0x70000000

    .line 631
    and-int v0, v0, v21

    .line 633
    or-int/2addr v0, v4

    .line 634
    and-int/lit8 v4, v16, 0xe

    .line 636
    move-object/from16 v9, p10

    .line 638
    move-object/from16 v10, p13

    .line 640
    move-object/from16 v11, p14

    .line 642
    move-object/from16 v12, p15

    .line 644
    move/from16 v16, v0

    .line 646
    move-object v13, v3

    .line 647
    move/from16 v34, v14

    .line 649
    move v0, v15

    .line 650
    move-object v3, v2

    .line 651
    move-object v2, v5

    .line 652
    move-object v15, v6

    .line 653
    move-object v14, v7

    .line 654
    move/from16 v7, v17

    .line 656
    move/from16 v5, p3

    .line 658
    move-object/from16 v6, p4

    .line 660
    move/from16 v17, v4

    .line 662
    move-object/from16 v4, p2

    .line 664
    invoke-static/range {v2 .. v17}, Landroidx/compose/foundation/pager/y0;->d(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;IFLandroidx/compose/foundation/pager/q;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/snapping/o;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/layout/f1;

    .line 667
    move-result-object v14

    .line 668
    move-object v10, v3

    .line 669
    move v11, v7

    .line 670
    move v12, v8

    .line 671
    move v7, v5

    .line 672
    move-object v5, v6

    .line 673
    move-object v6, v15

    .line 674
    sget-object v15, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 676
    if-ne v5, v15, :cond_31

    .line 678
    move/from16 v3, v19

    .line 680
    goto :goto_1c

    .line 681
    :cond_31
    const/4 v3, 0x0

    .line 682
    :goto_1c
    invoke-static {v10, v3, v6, v1}, Landroidx/compose/foundation/pager/f1;->a(Landroidx/compose/foundation/pager/o1;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/layout/b2;

    .line 685
    move-result-object v4

    .line 686
    move/from16 v3, v34

    .line 688
    if-ne v3, v0, :cond_32

    .line 690
    move/from16 v8, v19

    .line 692
    goto :goto_1d

    .line 693
    :cond_32
    const/4 v8, 0x0

    .line 694
    :goto_1d
    and-int v9, v18, v22

    .line 696
    const/high16 v0, 0x20000

    .line 698
    if-ne v9, v0, :cond_33

    .line 700
    move/from16 v0, v19

    .line 702
    goto :goto_1e

    .line 703
    :cond_33
    const/4 v0, 0x0

    .line 704
    :goto_1e
    or-int/2addr v0, v8

    .line 705
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 708
    move-result-object v8

    .line 709
    if-nez v0, :cond_35

    .line 711
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 714
    move-result-object v0

    .line 715
    if-ne v8, v0, :cond_34

    .line 717
    goto :goto_1f

    .line 718
    :cond_34
    move-object/from16 v0, p5

    .line 720
    goto :goto_20

    .line 721
    :cond_35
    :goto_1f
    new-instance v8, Landroidx/compose/foundation/pager/u1;

    .line 723
    move-object/from16 v0, p5

    .line 725
    invoke-direct {v8, v0, v10}, Landroidx/compose/foundation/pager/u1;-><init>(Landroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/pager/o1;)V

    .line 728
    invoke-interface {v6, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 731
    :goto_20
    move-object/from16 v16, v8

    .line 733
    check-cast v16, Landroidx/compose/foundation/pager/u1;

    .line 735
    invoke-static {}, Landroidx/compose/foundation/gestures/m0;->c()Landroidx/compose/runtime/g6;

    .line 738
    move-result-object v8

    .line 739
    invoke-interface {v6, v8}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 742
    move-result-object v8

    .line 743
    check-cast v8, Landroidx/compose/foundation/gestures/k0;

    .line 745
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 748
    move-result-object v9

    .line 749
    invoke-interface {v6, v9}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 752
    move-result-object v9

    .line 753
    check-cast v9, Landroidx/compose/ui/unit/x;

    .line 755
    sget-boolean v17, Landroidx/compose/foundation/k2;->g:Z

    .line 757
    if-eqz v17, :cond_39

    .line 759
    const v0, -0x32e58e40

    .line 762
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 765
    const/16 v0, 0x20

    .line 767
    if-ne v3, v0, :cond_36

    .line 769
    move/from16 v0, v19

    .line 771
    goto :goto_21

    .line 772
    :cond_36
    const/4 v0, 0x0

    .line 773
    :goto_21
    invoke-interface {v6, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 776
    move-result v3

    .line 777
    or-int/2addr v0, v3

    .line 778
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 781
    move-result v3

    .line 782
    invoke-interface {v6, v3}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 785
    move-result v3

    .line 786
    or-int/2addr v0, v3

    .line 787
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 790
    move-result-object v3

    .line 791
    if-nez v0, :cond_37

    .line 793
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 796
    move-result-object v0

    .line 797
    if-ne v3, v0, :cond_38

    .line 799
    :cond_37
    new-instance v3, Landroidx/compose/foundation/pager/t;

    .line 801
    invoke-direct {v3, v10, v8, v9}, Landroidx/compose/foundation/pager/t;-><init>(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/k0;Landroidx/compose/ui/unit/x;)V

    .line 804
    invoke-interface {v6, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 807
    :cond_38
    check-cast v3, Landroidx/compose/foundation/pager/t;

    .line 809
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 812
    :goto_22
    move-object v0, v3

    .line 813
    goto :goto_24

    .line 814
    :cond_39
    const v0, -0x32e2a5c4

    .line 817
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 820
    const/16 v0, 0x20

    .line 822
    if-ne v3, v0, :cond_3a

    .line 824
    move/from16 v0, v19

    .line 826
    goto :goto_23

    .line 827
    :cond_3a
    const/4 v0, 0x0

    .line 828
    :goto_23
    invoke-interface {v6, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 831
    move-result v3

    .line 832
    or-int/2addr v0, v3

    .line 833
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 836
    move-result-object v3

    .line 837
    if-nez v0, :cond_3b

    .line 839
    invoke-virtual/range {v20 .. v20}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 842
    move-result-object v0

    .line 843
    if-ne v3, v0, :cond_3c

    .line 845
    :cond_3b
    new-instance v3, Landroidx/compose/foundation/pager/m;

    .line 847
    invoke-direct {v3, v10, v8}, Landroidx/compose/foundation/pager/m;-><init>(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/gestures/k0;)V

    .line 850
    invoke-interface {v6, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 853
    :cond_3c
    check-cast v3, Landroidx/compose/foundation/pager/m;

    .line 855
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 858
    goto :goto_22

    .line 859
    :goto_24
    if-eqz p6, :cond_3d

    .line 861
    const v3, -0x32df239d

    .line 864
    invoke-interface {v6, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 867
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 869
    shr-int/lit8 v8, v18, 0x15

    .line 871
    and-int/lit8 v8, v8, 0x70

    .line 873
    or-int/2addr v1, v8

    .line 874
    invoke-static {v10, v11, v6, v1}, Landroidx/compose/foundation/pager/r;->a(Landroidx/compose/foundation/pager/o1;ILandroidx/compose/runtime/h0;I)Landroidx/compose/foundation/lazy/layout/z;

    .line 877
    move-result-object v1

    .line 878
    invoke-virtual {v10}, Landroidx/compose/foundation/pager/o1;->J()Landroidx/compose/foundation/lazy/layout/u;

    .line 881
    move-result-object v8

    .line 882
    invoke-static {v3, v1, v8, v7, v5}, Landroidx/compose/foundation/lazy/layout/w;->b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/layout/z;Landroidx/compose/foundation/lazy/layout/u;ZLandroidx/compose/foundation/gestures/u3;)Landroidx/compose/ui/g0;

    .line 885
    move-result-object v1

    .line 886
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 889
    goto :goto_25

    .line 890
    :cond_3d
    const v1, -0x32d894c5

    .line 893
    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 896
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 899
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 901
    :goto_25
    invoke-virtual {v10}, Landroidx/compose/foundation/pager/o1;->p0()Landroidx/compose/ui/layout/b3;

    .line 904
    move-result-object v3

    .line 905
    move-object/from16 v8, p0

    .line 907
    invoke-interface {v8, v3}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 910
    move-result-object v3

    .line 911
    invoke-virtual {v10}, Landroidx/compose/foundation/pager/o1;->I()Landroidx/compose/foundation/lazy/layout/e;

    .line 914
    move-result-object v9

    .line 915
    invoke-interface {v3, v9}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 918
    move-result-object v3

    .line 919
    move/from16 v9, v33

    .line 921
    and-int/lit16 v9, v9, 0x1c00

    .line 923
    shr-int/lit8 v17, v18, 0x6

    .line 925
    const v20, 0xe000

    .line 928
    and-int v17, v17, v20

    .line 930
    or-int v9, v9, v17

    .line 932
    shl-int/lit8 v17, v18, 0x6

    .line 934
    and-int v17, v17, v22

    .line 936
    or-int v9, v9, v17

    .line 938
    move-object v8, v3

    .line 939
    move-object v3, v2

    .line 940
    move-object v2, v8

    .line 941
    move-object v8, v6

    .line 942
    move/from16 v6, p6

    .line 944
    invoke-static/range {v2 .. v9}, Landroidx/compose/foundation/lazy/layout/c2;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/b2;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 947
    move-result-object v2

    .line 948
    move-object/from16 v18, v3

    .line 950
    move-object/from16 v17, v8

    .line 952
    if-ne v5, v15, :cond_3e

    .line 954
    move/from16 v3, v19

    .line 956
    goto :goto_26

    .line 957
    :cond_3e
    const/4 v3, 0x0

    .line 958
    :goto_26
    invoke-static {v2, v10, v3, v13, v6}, Landroidx/compose/foundation/pager/k0;->t(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;ZLkotlinx/coroutines/r0;Z)Landroidx/compose/ui/g0;

    .line 961
    move-result-object v2

    .line 962
    invoke-interface {v2, v1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 965
    move-result-object v2

    .line 966
    invoke-virtual {v10}, Landroidx/compose/foundation/pager/o1;->S()Landroidx/compose/foundation/interaction/j;

    .line 969
    move-result-object v9

    .line 970
    move/from16 v7, p3

    .line 972
    move-object v4, v5

    .line 973
    move-object v3, v10

    .line 974
    move-object/from16 v8, v16

    .line 976
    move-object/from16 v5, p7

    .line 978
    move-object v10, v0

    .line 979
    invoke-static/range {v2 .. v10}, Landroidx/compose/foundation/o6;->a(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/f5;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;)Landroidx/compose/ui/g0;

    .line 982
    move-result-object v0

    .line 983
    move-object v2, v3

    .line 984
    invoke-static {v0, v2}, Landroidx/compose/foundation/pager/k;->j(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;)Landroidx/compose/ui/g0;

    .line 987
    move-result-object v0

    .line 988
    const/4 v1, 0x0

    .line 989
    move-object/from16 v3, p11

    .line 991
    const/4 v4, 0x2

    .line 992
    invoke-static {v0, v3, v1, v4, v1}, Landroidx/compose/ui/input/nestedscroll/d;->b(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 995
    move-result-object v5

    .line 996
    invoke-virtual {v2}, Landroidx/compose/foundation/pager/o1;->k0()Landroidx/compose/foundation/lazy/layout/t1;

    .line 999
    move-result-object v6

    .line 1000
    const/4 v9, 0x0

    .line 1001
    const/4 v10, 0x0

    .line 1002
    move-object v7, v14

    .line 1003
    move-object/from16 v8, v17

    .line 1005
    move-object/from16 v4, v18

    .line 1007
    invoke-static/range {v4 .. v10}, Landroidx/compose/foundation/lazy/layout/e1;->g(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/layout/t1;Landroidx/compose/foundation/lazy/layout/f1;Landroidx/compose/runtime/h0;II)V

    .line 1010
    move-object v6, v8

    .line 1011
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 1014
    move-result v0

    .line 1015
    if-eqz v0, :cond_3f

    .line 1017
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 1020
    :cond_3f
    move v9, v11

    .line 1021
    move v10, v12

    .line 1022
    goto :goto_27

    .line 1023
    :cond_40
    move-object v3, v10

    .line 1024
    move-object v6, v15

    .line 1025
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->E()V

    .line 1028
    move/from16 v9, p8

    .line 1030
    move v10, v14

    .line 1031
    :goto_27
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 1034
    move-result-object v21

    .line 1035
    if-eqz v21, :cond_41

    .line 1037
    new-instance v0, Landroidx/compose/foundation/pager/h;

    .line 1039
    move-object/from16 v1, p0

    .line 1041
    move/from16 v4, p3

    .line 1043
    move-object/from16 v5, p4

    .line 1045
    move-object/from16 v6, p5

    .line 1047
    move/from16 v7, p6

    .line 1049
    move-object/from16 v8, p7

    .line 1051
    move-object/from16 v11, p10

    .line 1053
    move-object/from16 v13, p12

    .line 1055
    move-object/from16 v14, p13

    .line 1057
    move-object/from16 v15, p14

    .line 1059
    move-object/from16 v16, p15

    .line 1061
    move-object/from16 v17, p16

    .line 1063
    move/from16 v18, p18

    .line 1065
    move/from16 v19, p19

    .line 1067
    move/from16 v20, p20

    .line 1069
    move-object v12, v3

    .line 1070
    move-object/from16 v3, p2

    .line 1072
    invoke-direct/range {v0 .. v20}, Landroidx/compose/foundation/pager/h;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/f5;IFLandroidx/compose/foundation/pager/q;Landroidx/compose/ui/input/nestedscroll/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;III)V

    .line 1075
    move-object/from16 v1, v21

    .line 1077
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 1079
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 1082
    :cond_41
    return-void
.end method

.method private static final g(Landroidx/compose/foundation/pager/o1;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final h(Landroidx/compose/foundation/pager/o1;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final i(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/f5;IFLandroidx/compose/foundation/pager/q;Landroidx/compose/ui/input/nestedscroll/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 22

    .prologue
    .line 1
    or-int/lit8 v0, p17, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v19

    .line 7
    invoke-static/range {p18 .. p18}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v20

    .line 11
    move-object/from16 v1, p0

    .line 13
    move-object/from16 v2, p1

    .line 15
    move-object/from16 v3, p2

    .line 17
    move/from16 v4, p3

    .line 19
    move-object/from16 v5, p4

    .line 21
    move-object/from16 v6, p5

    .line 23
    move/from16 v7, p6

    .line 25
    move-object/from16 v8, p7

    .line 27
    move/from16 v9, p8

    .line 29
    move/from16 v10, p9

    .line 31
    move-object/from16 v11, p10

    .line 33
    move-object/from16 v12, p11

    .line 35
    move-object/from16 v13, p12

    .line 37
    move-object/from16 v14, p13

    .line 39
    move-object/from16 v15, p14

    .line 41
    move-object/from16 v16, p15

    .line 43
    move-object/from16 v17, p16

    .line 45
    move/from16 v21, p19

    .line 47
    move-object/from16 v18, p20

    .line 49
    invoke-static/range {v1 .. v21}, Landroidx/compose/foundation/pager/k;->f(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/layout/g8;ZLandroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/f5;IFLandroidx/compose/foundation/pager/q;Landroidx/compose/ui/input/nestedscroll/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/snapping/o;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V

    .line 52
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    return-object v0
.end method

.method private static final j(Landroidx/compose/ui/g0;Landroidx/compose/foundation/pager/o1;)Landroidx/compose/ui/g0;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 3
    new-instance v1, Landroidx/compose/foundation/pager/k$a;

    .line 5
    invoke-direct {v1, p1}, Landroidx/compose/foundation/pager/k$a;-><init>(Landroidx/compose/foundation/pager/o1;)V

    .line 8
    invoke-static {v0, p1, v1}, Landroidx/compose/ui/input/pointer/a1;->e(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p0, p1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static final k(Landroidx/compose/foundation/pager/o1;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Lkotlin/jvm/functions/Function0;
    .locals 5
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2fb3
        key = 0x3eb9cd79
        startOffset = 0x2b7d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/pager/o1;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/foundation/pager/a1;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Integer;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/foundation/pager/q0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.foundation.pager.rememberPagerItemProviderLambda (LazyLayoutPager.kt:268)"

    .line 9
    const v1, 0x3eb9cd79

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p5, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    shr-int/lit8 v0, p5, 0x3

    .line 18
    and-int/lit8 v0, v0, 0xe

    .line 20
    invoke-static {p1, p4, v0}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 23
    move-result-object p1

    .line 24
    shr-int/lit8 v0, p5, 0x6

    .line 26
    and-int/lit8 v0, v0, 0xe

    .line 28
    invoke-static {p2, p4, v0}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 31
    move-result-object p2

    .line 32
    and-int/lit8 v0, p5, 0xe

    .line 34
    xor-int/lit8 v0, v0, 0x6

    .line 36
    const/4 v1, 0x0

    .line 37
    const/4 v2, 0x1

    .line 38
    const/4 v3, 0x4

    .line 39
    if-le v0, v3, :cond_1

    .line 41
    invoke-interface {p4, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_2

    .line 47
    :cond_1
    and-int/lit8 v0, p5, 0x6

    .line 49
    if-ne v0, v3, :cond_3

    .line 51
    :cond_2
    move v0, v2

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    move v0, v1

    .line 54
    :goto_0
    invoke-interface {p4, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v3

    .line 58
    or-int/2addr v0, v3

    .line 59
    invoke-interface {p4, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 62
    move-result v3

    .line 63
    or-int/2addr v0, v3

    .line 64
    and-int/lit16 v3, p5, 0x1c00

    .line 66
    xor-int/lit16 v3, v3, 0xc00

    .line 68
    const/16 v4, 0x800

    .line 70
    if-le v3, v4, :cond_4

    .line 72
    invoke-interface {p4, p3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 75
    move-result v3

    .line 76
    if-nez v3, :cond_5

    .line 78
    :cond_4
    and-int/lit16 p5, p5, 0xc00

    .line 80
    if-ne p5, v4, :cond_6

    .line 82
    :cond_5
    move v1, v2

    .line 83
    :cond_6
    or-int p5, v0, v1

    .line 85
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 88
    move-result-object v0

    .line 89
    if-nez p5, :cond_7

    .line 91
    sget-object p5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 93
    invoke-virtual {p5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 96
    move-result-object p5

    .line 97
    if-ne v0, p5, :cond_8

    .line 99
    :cond_7
    invoke-static {}, Landroidx/compose/runtime/t8;->v()Landroidx/compose/runtime/r8;

    .line 102
    move-result-object p5

    .line 103
    new-instance v0, Landroidx/compose/foundation/pager/i;

    .line 105
    invoke-direct {v0, p1, p2, p3}, Landroidx/compose/foundation/pager/i;-><init>(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function0;)V

    .line 108
    invoke-static {p5, v0}, Landroidx/compose/runtime/t8;->d(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 111
    move-result-object p1

    .line 112
    invoke-static {}, Landroidx/compose/runtime/t8;->v()Landroidx/compose/runtime/r8;

    .line 115
    move-result-object p2

    .line 116
    new-instance p3, Landroidx/compose/foundation/pager/j;

    .line 118
    invoke-direct {p3, p1, p0}, Landroidx/compose/foundation/pager/j;-><init>(Landroidx/compose/runtime/d9;Landroidx/compose/foundation/pager/o1;)V

    .line 121
    invoke-static {p2, p3}, Landroidx/compose/runtime/t8;->d(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 124
    move-result-object p0

    .line 125
    new-instance v0, Landroidx/compose/foundation/pager/k$b;

    .line 127
    invoke-direct {v0, p0}, Landroidx/compose/foundation/pager/k$b;-><init>(Ljava/lang/Object;)V

    .line 130
    invoke-interface {p4, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 133
    :cond_8
    check-cast v0, Lkotlin/reflect/KProperty0;

    .line 135
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 138
    move-result p0

    .line 139
    if-eqz p0, :cond_9

    .line 141
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 144
    :cond_9
    return-object v0
.end method

.method private static final l(Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Lkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/pager/n0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/pager/n0;

    .line 3
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lkotlin/jvm/functions/Function4;

    .line 9
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lkotlin/jvm/functions/Function1;

    .line 15
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Ljava/lang/Number;

    .line 21
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 24
    move-result p2

    .line 25
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/foundation/pager/n0;-><init>(Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;I)V

    .line 28
    return-object v0
.end method

.method private static final m(Landroidx/compose/runtime/d9;Landroidx/compose/foundation/pager/o1;)Landroidx/compose/foundation/pager/q0;
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/foundation/pager/n0;

    .line 7
    new-instance v0, Landroidx/compose/foundation/lazy/layout/y2;

    .line 9
    invoke-virtual {p1}, Landroidx/compose/foundation/pager/o1;->Z()Lkotlin/ranges/IntRange;

    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1, p0}, Landroidx/compose/foundation/lazy/layout/y2;-><init>(Lkotlin/ranges/IntRange;Landroidx/compose/foundation/lazy/layout/d0;)V

    .line 16
    new-instance v1, Landroidx/compose/foundation/pager/q0;

    .line 18
    invoke-direct {v1, p1, p0, v0}, Landroidx/compose/foundation/pager/q0;-><init>(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/lazy/layout/d0;Landroidx/compose/foundation/lazy/layout/w0;)V

    .line 21
    return-object v1
.end method
