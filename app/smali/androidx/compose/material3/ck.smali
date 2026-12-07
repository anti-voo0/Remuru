.class public final Landroidx/compose/material3/ck;
.super Ljava/lang/Object;
.source "Menu.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,535:1\n1925#2:536\n1923#2:537\n1832#2,7:538\n1925#2:545\n1923#2:546\n1832#2,7:547\n75#3:554\n1282#4,6:555\n99#5:561\n96#5,9:562\n106#5:601\n79#6,6:571\n86#6,3:586\n89#6,2:595\n93#6:600\n347#7,9:577\n356#7,3:597\n4206#8,6:589\n85#9:602\n85#9:603\n113#10:604\n113#10:605\n113#10:606\n113#10:607\n113#10:608\n113#10:609\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt\n*L\n377#1:536\n377#1:537\n377#1:538,7\n382#1:545\n382#1:546\n382#1:547,7\n386#1:554\n389#1:555,6\n430#1:561\n430#1:562,9\n430#1:601\n430#1:571,6\n430#1:586,3\n430#1:595,2\n430#1:600\n430#1:577,9\n430#1:597,3\n430#1:589,6\n377#1:602\n382#1:603\n523#1:604\n524#1:605\n525#1:606\n526#1:607\n527#1:608\n528#1:609\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0010\u0007\n\u0002\u0008\n\u001a\u0083\u0001\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013\u00a2\u0006\u0002\u0008\u0016\u00a2\u0006\u0002\u0008\u0017H\u0001\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a\u0084\u0001\u0010\'\u001a\u00020\u00152\u0011\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\u00150\u001b\u00a2\u0006\u0002\u0008\u00162\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u001b2\u0006\u0010\u0001\u001a\u00020\u00002\u0013\u0010\u001e\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001b\u00a2\u0006\u0002\u0008\u00162\u0013\u0010\u001f\u001a\u000f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001b\u00a2\u0006\u0002\u0008\u00162\u0006\u0010 \u001a\u00020\u00032\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0008\u0010&\u001a\u0004\u0018\u00010%H\u0001\u00a2\u0006\u0004\u0008\'\u0010(\u001a\u001f\u0010,\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)H\u0000\u00a2\u0006\u0004\u0008,\u0010-\"\u001a\u00102\u001a\u00020\u000e8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008.\u0010/\u001a\u0004\u00080\u00101\"\u0014\u00104\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010/\"\u0014\u00106\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u0010/\"\u001a\u00108\u001a\u00020\u000e8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010/\u001a\u0004\u00087\u00101\"\u0014\u0010:\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u0010/\"\u0014\u0010<\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010/\"\u0014\u0010?\u001a\u00020=8\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008>\u0010/\"\u0014\u0010A\u001a\u00020=8\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008@\u0010/\"\u0014\u0010B\u001a\u00020=8\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\'\u0010/\"\u0014\u0010D\u001a\u00020=8\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008C\u0010/\u00a8\u0006G\u00b2\u0006\u000c\u0010E\u001a\u00020=8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010F\u001a\u00020=8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/animation/core/y1;",
        "",
        "expandedState",
        "Landroidx/compose/runtime/e5;",
        "Landroidx/compose/ui/graphics/s5;",
        "transformOriginState",
        "Landroidx/compose/foundation/m6;",
        "scrollState",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "Landroidx/compose/ui/unit/i;",
        "tonalElevation",
        "shadowElevation",
        "Landroidx/compose/foundation/l1;",
        "border",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/s0;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "d",
        "(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V",
        "Lkotlin/Function0;",
        "text",
        "onClick",
        "leadingIcon",
        "trailingIcon",
        "enabled",
        "Landroidx/compose/material3/yj;",
        "colors",
        "Landroidx/compose/foundation/layout/g8;",
        "contentPadding",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "i",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/yj;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/unit/t;",
        "anchorBounds",
        "menuBounds",
        "l",
        "(Landroidx/compose/ui/unit/t;Landroidx/compose/ui/unit/t;)J",
        "a",
        "F",
        "n",
        "()F",
        "MenuVerticalMargin",
        "b",
        "MenuListItemContainerHeight",
        "c",
        "DropdownMenuItemHorizontalPadding",
        "m",
        "DropdownMenuVerticalPadding",
        "e",
        "DropdownMenuItemDefaultMinWidth",
        "f",
        "DropdownMenuItemDefaultMaxWidth",
        "",
        "g",
        "ExpandedScaleTarget",
        "h",
        "ClosedScaleTarget",
        "ExpandedAlphaTarget",
        "j",
        "ClosedAlphaTarget",
        "scale",
        "alpha",
        "material3"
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
        "SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,535:1\n1925#2:536\n1923#2:537\n1832#2,7:538\n1925#2:545\n1923#2:546\n1832#2,7:547\n75#3:554\n1282#4,6:555\n99#5:561\n96#5,9:562\n106#5:601\n79#6,6:571\n86#6,3:586\n89#6,2:595\n93#6:600\n347#7,9:577\n356#7,3:597\n4206#8,6:589\n85#9:602\n85#9:603\n113#10:604\n113#10:605\n113#10:606\n113#10:607\n113#10:608\n113#10:609\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/compose/material3/MenuKt\n*L\n377#1:536\n377#1:537\n377#1:538,7\n382#1:545\n382#1:546\n382#1:547,7\n386#1:554\n389#1:555,6\n430#1:561\n430#1:562,9\n430#1:601\n430#1:571,6\n430#1:586,3\n430#1:595,2\n430#1:600\n430#1:577,9\n430#1:597,3\n430#1:589,6\n377#1:602\n382#1:603\n523#1:604\n524#1:605\n525#1:606\n526#1:607\n527#1:608\n528#1:609\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:F

.field private static final f:F

.field public static final g:F = 1.0f

.field public static final h:F = 0.8f

.field public static final i:F = 1.0f

.field public static final j:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x30

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material3/ck;->a:F

    .line 6
    sput v0, Landroidx/compose/material3/ck;->b:F

    .line 8
    const/16 v0, 0xc

    .line 10
    int-to-float v0, v0

    .line 11
    sput v0, Landroidx/compose/material3/ck;->c:F

    .line 13
    const/16 v0, 0x8

    .line 15
    int-to-float v0, v0

    .line 16
    sput v0, Landroidx/compose/material3/ck;->d:F

    .line 18
    const/16 v0, 0x70

    .line 20
    int-to-float v0, v0

    .line 21
    sput v0, Landroidx/compose/material3/ck;->e:F

    .line 23
    const/16 v0, 0x118

    .line 25
    int-to-float v0, v0

    .line 26
    sput v0, Landroidx/compose/material3/ck;->f:F

    .line 28
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/yj;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/ck;->j(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/yj;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material3/ck;->h(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(ZLandroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/ck;->g(ZLandroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final d(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V
    .locals 28
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/animation/core/y1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/e5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/l1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p11    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/animation/core/y1<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/graphics/s5;",
            ">;",
            "Landroidx/compose/foundation/m6;",
            "Landroidx/compose/ui/graphics/j5;",
            "JFF",
            "Landroidx/compose/foundation/l1;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    move-object/from16 v1, p0

    move-object/from16 v4, p1

    move-object/from16 v0, p3

    move-object/from16 v11, p10

    move/from16 v12, p12

    const v2, 0x329a8275

    move-object/from16 v3, p11

    .line 1
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    move-result-object v3

    and-int/lit8 v5, v12, 0x6

    if-nez v5, :cond_1

    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v5, 0x4

    goto :goto_0

    :cond_0
    const/4 v5, 0x2

    :goto_0
    or-int/2addr v5, v12

    goto :goto_1

    :cond_1
    move v5, v12

    :goto_1
    and-int/lit8 v6, v12, 0x30

    if-nez v6, :cond_4

    and-int/lit8 v6, v12, 0x40

    if-nez v6, :cond_2

    invoke-interface {v3, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v6

    goto :goto_2

    :cond_2
    invoke-interface {v3, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v6

    :goto_2
    if-eqz v6, :cond_3

    const/16 v6, 0x20

    goto :goto_3

    :cond_3
    const/16 v6, 0x10

    :goto_3
    or-int/2addr v5, v6

    :cond_4
    and-int/lit16 v6, v12, 0x180

    if-nez v6, :cond_6

    move-object/from16 v6, p2

    invoke-interface {v3, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_5

    const/16 v9, 0x100

    goto :goto_4

    :cond_5
    const/16 v9, 0x80

    :goto_4
    or-int/2addr v5, v9

    goto :goto_5

    :cond_6
    move-object/from16 v6, p2

    :goto_5
    and-int/lit16 v9, v12, 0xc00

    if-nez v9, :cond_8

    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_7

    const/16 v9, 0x800

    goto :goto_6

    :cond_7
    const/16 v9, 0x400

    :goto_6
    or-int/2addr v5, v9

    :cond_8
    and-int/lit16 v9, v12, 0x6000

    if-nez v9, :cond_a

    move-object/from16 v9, p4

    invoke-interface {v3, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_9

    const/16 v10, 0x4000

    goto :goto_7

    :cond_9
    const/16 v10, 0x2000

    :goto_7
    or-int/2addr v5, v10

    goto :goto_8

    :cond_a
    move-object/from16 v9, p4

    :goto_8
    const/high16 v10, 0x30000

    and-int/2addr v10, v12

    move-wide/from16 v13, p5

    if-nez v10, :cond_c

    invoke-interface {v3, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    move-result v10

    if-eqz v10, :cond_b

    const/high16 v10, 0x20000

    goto :goto_9

    :cond_b
    const/high16 v10, 0x10000

    :goto_9
    or-int/2addr v5, v10

    :cond_c
    const/high16 v10, 0x180000

    and-int/2addr v10, v12

    if-nez v10, :cond_e

    move/from16 v10, p7

    invoke-interface {v3, v10}, Landroidx/compose/runtime/h0;->R(F)Z

    move-result v15

    if-eqz v15, :cond_d

    const/high16 v15, 0x100000

    goto :goto_a

    :cond_d
    const/high16 v15, 0x80000

    :goto_a
    or-int/2addr v5, v15

    goto :goto_b

    :cond_e
    move/from16 v10, p7

    :goto_b
    const/high16 v21, 0xc00000

    and-int v15, v12, v21

    if-nez v15, :cond_10

    move/from16 v15, p8

    invoke-interface {v3, v15}, Landroidx/compose/runtime/h0;->R(F)Z

    move-result v16

    if-eqz v16, :cond_f

    const/high16 v16, 0x800000

    goto :goto_c

    :cond_f
    const/high16 v16, 0x400000

    :goto_c
    or-int v5, v5, v16

    goto :goto_d

    :cond_10
    move/from16 v15, p8

    :goto_d
    const/high16 v16, 0x6000000

    and-int v16, v12, v16

    move-object/from16 v8, p9

    if-nez v16, :cond_12

    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_11

    const/high16 v16, 0x4000000

    goto :goto_e

    :cond_11
    const/high16 v16, 0x2000000

    :goto_e
    or-int v5, v5, v16

    :cond_12
    const/high16 v16, 0x30000000

    and-int v16, v12, v16

    if-nez v16, :cond_14

    invoke-interface {v3, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_13

    const/high16 v16, 0x20000000

    goto :goto_f

    :cond_13
    const/high16 v16, 0x10000000

    :goto_f
    or-int v5, v5, v16

    :cond_14
    const v16, 0x12492493

    and-int v7, v5, v16

    const v2, 0x12492492

    if-eq v7, v2, :cond_15

    const/4 v2, 0x1

    goto :goto_10

    :cond_15
    const/4 v2, 0x0

    :goto_10
    and-int/lit8 v7, v5, 0x1

    invoke-interface {v3, v2, v7}, Landroidx/compose/runtime/h0;->r(ZI)Z

    move-result v2

    if-eqz v2, :cond_28

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v2

    const/4 v7, -0x1

    if-eqz v2, :cond_16

    const-string v2, "androidx.compose.material3.DropdownMenuContent (Menu.kt:369)"

    const v6, 0x329a8275

    invoke-static {v6, v5, v7, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 2
    :cond_16
    sget v2, Landroidx/compose/animation/core/y1;->e:I

    or-int/lit8 v2, v2, 0x30

    shr-int/lit8 v6, v5, 0x3

    and-int/lit8 v6, v6, 0xe

    or-int/2addr v2, v6

    const-string v6, "DropDownMenu"

    const/4 v7, 0x0

    invoke-static {v4, v6, v3, v2, v7}, Landroidx/compose/animation/core/y3;->H(Landroidx/compose/animation/core/y1;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;

    move-result-object v2

    .line 3
    sget-object v6, Lc0/h1;->FastSpatial:Lc0/h1;

    const/4 v7, 0x6

    invoke-static {v6, v3, v7}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    move-result-object v6

    move-object/from16 v16, v2

    .line 4
    sget-object v2, Lc0/h1;->FastEffects:Lc0/h1;

    invoke-static {v2, v3, v7}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    move-result-object v2

    .line 5
    new-instance v7, Landroidx/compose/material3/ck$c;

    invoke-direct {v7, v6}, Landroidx/compose/material3/ck$c;-><init>(Landroidx/compose/animation/core/z0;)V

    .line 6
    sget-object v6, Lkotlin/jvm/internal/FloatCompanionObject;->a:Lkotlin/jvm/internal/FloatCompanionObject;

    invoke-static {v6}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    move-result-object v17

    .line 7
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Ljava/lang/Boolean;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v18

    move-object/from16 v27, v6

    const v6, 0x894b891

    invoke-interface {v3, v6}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v19

    const-string v8, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:377)"

    if-eqz v19, :cond_17

    const/4 v9, 0x0

    const/4 v10, -0x1

    invoke-static {v6, v9, v10, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    :cond_17
    if-eqz v18, :cond_18

    const/high16 v18, 0x3f800000    # 1.0f

    goto :goto_11

    :cond_18
    const v18, 0x3f4ccccd    # 0.8f

    .line 8
    :goto_11
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v19

    if-eqz v19, :cond_19

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_19
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    invoke-static/range {v18 .. v18}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v18

    .line 9
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Ljava/lang/Boolean;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v19

    invoke-interface {v3, v6}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v20

    if-eqz v20, :cond_1a

    const/4 v9, 0x0

    const/4 v10, -0x1

    invoke-static {v6, v9, v10, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    :cond_1a
    if-eqz v19, :cond_1b

    const/high16 v9, 0x3f800000    # 1.0f

    goto :goto_12

    :cond_1b
    const v9, 0x3f4ccccd    # 0.8f

    .line 10
    :goto_12
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v6

    if-eqz v6, :cond_1c

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_1c
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    .line 11
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/animation/core/n3;->w()Landroidx/compose/animation/core/n3$b;

    move-result-object v8

    const/16 v24, 0x0

    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v7, v8, v3, v9}, Landroidx/compose/material3/ck$c;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/compose/animation/core/z0;

    move-object/from16 v14, v18

    .line 12
    const-string v18, "FloatAnimation"

    const/16 v20, 0x0

    move-object/from16 v19, v3

    move-object v15, v6

    move-object/from16 v13, v16

    move-object/from16 v16, v7

    invoke-static/range {v13 .. v20}, Landroidx/compose/animation/core/y3;->B(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    move-result-object v6

    .line 13
    new-instance v7, Landroidx/compose/material3/ck$b;

    invoke-direct {v7, v2}, Landroidx/compose/material3/ck$b;-><init>(Landroidx/compose/animation/core/z0;)V

    .line 14
    invoke-static/range {v27 .. v27}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    move-result-object v17

    .line 15
    invoke-virtual {v13}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const v8, 0x353675a5

    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v9

    const-string v10, "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:382)"

    if-eqz v9, :cond_1d

    const/4 v9, 0x0

    const/4 v14, -0x1

    invoke-static {v8, v9, v14, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    :cond_1d
    if-eqz v2, :cond_1e

    const/high16 v2, 0x3f800000    # 1.0f

    goto :goto_13

    :cond_1e
    const/4 v2, 0x0

    .line 16
    :goto_13
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v14

    if-eqz v14, :cond_1f

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_1f
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v14

    .line 17
    invoke-virtual {v13}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v15

    if-eqz v15, :cond_20

    const/4 v9, -0x1

    const/4 v15, 0x0

    invoke-static {v8, v15, v9, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    :cond_20
    if-eqz v2, :cond_21

    const/high16 v10, 0x3f800000    # 1.0f

    goto :goto_14

    :cond_21
    const/4 v10, 0x0

    .line 18
    :goto_14
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v2

    if-eqz v2, :cond_22

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_22
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v15

    .line 19
    invoke-virtual {v13}, Landroidx/compose/animation/core/n3;->w()Landroidx/compose/animation/core/n3$b;

    move-result-object v2

    const/16 v24, 0x0

    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v7, v2, v3, v8}, Landroidx/compose/material3/ck$b;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v16, v2

    check-cast v16, Landroidx/compose/animation/core/z0;

    .line 20
    const-string v18, "FloatAnimation"

    move-object/from16 v19, v3

    invoke-static/range {v13 .. v20}, Landroidx/compose/animation/core/y3;->B(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    move-result-object v7

    move-object/from16 v8, v19

    .line 21
    invoke-static {}, Landroidx/compose/ui/platform/m2;->a()Landroidx/compose/runtime/g6;

    move-result-object v2

    .line 22
    invoke-interface {v8, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    move-result-object v2

    .line 23
    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    .line 24
    sget-object v9, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    invoke-interface {v8, v3}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v2

    invoke-interface {v8, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v10

    or-int/2addr v2, v10

    and-int/lit8 v10, v5, 0x70

    const/16 v13, 0x20

    if-eq v10, v13, :cond_24

    and-int/lit8 v10, v5, 0x40

    if-eqz v10, :cond_23

    invoke-interface {v8, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_23

    goto :goto_15

    :cond_23
    move/from16 v10, v24

    goto :goto_16

    :cond_24
    :goto_15
    const/4 v10, 0x1

    :goto_16
    or-int/2addr v2, v10

    invoke-interface {v8, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v10

    or-int/2addr v2, v10

    and-int/lit16 v10, v5, 0x380

    const/16 v13, 0x100

    if-ne v10, v13, :cond_25

    const/16 v24, 0x1

    :cond_25
    or-int v2, v2, v24

    .line 25
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v10

    if-nez v2, :cond_27

    .line 26
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v2

    if-ne v10, v2, :cond_26

    goto :goto_17

    :cond_26
    move-object v2, v10

    const/4 v13, 0x1

    const/16 v26, 0x6

    move v10, v5

    goto :goto_18

    .line 27
    :cond_27
    :goto_17
    new-instance v2, Landroidx/compose/material3/ak;

    move v10, v5

    const/4 v13, 0x1

    const/16 v26, 0x6

    move-object/from16 v5, p2

    invoke-direct/range {v2 .. v7}, Landroidx/compose/material3/ak;-><init>(ZLandroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V

    .line 28
    invoke-interface {v8, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 29
    :goto_18
    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v9, v2}, Landroidx/compose/ui/graphics/i3;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    move-result-object v2

    .line 30
    new-instance v3, Landroidx/compose/material3/ck$a;

    invoke-direct {v3, v1, v0, v11}, Landroidx/compose/material3/ck$a;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;Lkotlin/jvm/functions/Function3;)V

    const/16 v4, 0x36

    const v5, -0x5739c786

    invoke-static {v5, v13, v3, v8, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v22

    shr-int/lit8 v3, v10, 0x9

    and-int/lit8 v4, v3, 0x70

    or-int v4, v4, v21

    and-int/lit16 v3, v3, 0x380

    or-int/2addr v3, v4

    shr-int/lit8 v4, v10, 0x6

    const v5, 0xe000

    and-int/2addr v5, v4

    or-int/2addr v3, v5

    const/high16 v5, 0x70000

    and-int/2addr v5, v4

    or-int/2addr v3, v5

    const/high16 v5, 0x380000

    and-int/2addr v4, v5

    or-int v24, v3, v4

    const/16 v25, 0x8

    const-wide/16 v17, 0x0

    move-object/from16 v14, p4

    move-wide/from16 v15, p5

    move/from16 v19, p7

    move/from16 v20, p8

    move-object/from16 v21, p9

    move-object v13, v2

    move-object/from16 v23, v8

    .line 31
    invoke-static/range {v13 .. v25}, Landroidx/compose/material3/t10;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    move-object/from16 v19, v23

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v2

    if-eqz v2, :cond_29

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    goto :goto_19

    :cond_28
    move-object/from16 v19, v3

    .line 32
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->E()V

    .line 33
    :cond_29
    :goto_19
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    move-result-object v13

    if-eqz v13, :cond_2a

    new-instance v0, Landroidx/compose/material3/bk;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-wide/from16 v6, p5

    move/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v10, p9

    invoke-direct/range {v0 .. v12}, Landroidx/compose/material3/bk;-><init>(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;I)V

    check-cast v13, Landroidx/compose/runtime/m6;

    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_2a
    return-void
.end method

.method private static final e(Landroidx/compose/runtime/d9;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final f(Landroidx/compose/runtime/d9;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final g(ZLandroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    const v0, 0x3f4ccccd    # 0.8f

    .line 4
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    if-nez p0, :cond_0

    .line 8
    invoke-static {p3}, Landroidx/compose/material3/ck;->e(Landroidx/compose/runtime/d9;)F

    .line 11
    move-result v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/animation/core/y1;->b()Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/lang/Boolean;

    .line 19
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 25
    move v2, v1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move v2, v0

    .line 28
    :goto_0
    invoke-interface {p5, v2}, Landroidx/compose/ui/graphics/j3;->A(F)V

    .line 31
    if-nez p0, :cond_2

    .line 33
    invoke-static {p3}, Landroidx/compose/material3/ck;->e(Landroidx/compose/runtime/d9;)F

    .line 36
    move-result v0

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/animation/core/y1;->b()Ljava/lang/Object;

    .line 41
    move-result-object p3

    .line 42
    check-cast p3, Ljava/lang/Boolean;

    .line 44
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 47
    move-result p3

    .line 48
    if-eqz p3, :cond_3

    .line 50
    move v0, v1

    .line 51
    :cond_3
    :goto_1
    invoke-interface {p5, v0}, Landroidx/compose/ui/graphics/j3;->D(F)V

    .line 54
    if-nez p0, :cond_4

    .line 56
    invoke-static {p4}, Landroidx/compose/material3/ck;->f(Landroidx/compose/runtime/d9;)F

    .line 59
    move-result v1

    .line 60
    goto :goto_2

    .line 61
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/animation/core/y1;->b()Ljava/lang/Object;

    .line 64
    move-result-object p0

    .line 65
    check-cast p0, Ljava/lang/Boolean;

    .line 67
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    move-result p0

    .line 71
    if-eqz p0, :cond_5

    .line 73
    goto :goto_2

    .line 74
    :cond_5
    const/4 v1, 0x0

    .line 75
    :goto_2
    invoke-interface {p5, v1}, Landroidx/compose/ui/graphics/j3;->setAlpha(F)V

    .line 78
    invoke-interface {p2}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 81
    move-result-object p0

    .line 82
    check-cast p0, Landroidx/compose/ui/graphics/s5;

    .line 84
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/s5;->o()J

    .line 87
    move-result-wide p0

    .line 88
    invoke-interface {p5, p0, p1}, Landroidx/compose/ui/graphics/j3;->D2(J)V

    .line 91
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    or-int/lit8 v0, p11, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v13

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object/from16 v3, p2

    .line 11
    move-object/from16 v4, p3

    .line 13
    move-object/from16 v5, p4

    .line 15
    move-wide/from16 v6, p5

    .line 17
    move/from16 v8, p7

    .line 19
    move/from16 v9, p8

    .line 21
    move-object/from16 v10, p9

    .line 23
    move-object/from16 v11, p10

    .line 25
    move-object/from16 v12, p12

    .line 27
    invoke-static/range {v1 .. v13}, Landroidx/compose/material3/ck;->d(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    return-object p0
.end method

.method public static final i(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/yj;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;I)V
    .locals 22
    .param p0    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/material3/yj;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/material3/yj;",
            "Landroidx/compose/foundation/layout/g8;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v8, p7

    .line 3
    move/from16 v10, p10

    .line 5
    const v0, -0x4efcd6dc

    .line 8
    move-object/from16 v1, p9

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v10, 0x6

    .line 16
    if-nez v2, :cond_1

    .line 18
    move-object/from16 v2, p0

    .line 20
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x2

    .line 29
    :goto_0
    or-int/2addr v3, v10

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move-object/from16 v2, p0

    .line 33
    move v3, v10

    .line 34
    :goto_1
    and-int/lit8 v4, v10, 0x30

    .line 36
    if-nez v4, :cond_3

    .line 38
    move-object/from16 v4, p1

    .line 40
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 43
    move-result v5

    .line 44
    if-eqz v5, :cond_2

    .line 46
    const/16 v5, 0x20

    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v5, 0x10

    .line 51
    :goto_2
    or-int/2addr v3, v5

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move-object/from16 v4, p1

    .line 55
    :goto_3
    and-int/lit16 v5, v10, 0x180

    .line 57
    move-object/from16 v11, p2

    .line 59
    if-nez v5, :cond_5

    .line 61
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_4

    .line 67
    const/16 v5, 0x100

    .line 69
    goto :goto_4

    .line 70
    :cond_4
    const/16 v5, 0x80

    .line 72
    :goto_4
    or-int/2addr v3, v5

    .line 73
    :cond_5
    and-int/lit16 v5, v10, 0xc00

    .line 75
    if-nez v5, :cond_7

    .line 77
    move-object/from16 v5, p3

    .line 79
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 82
    move-result v6

    .line 83
    if-eqz v6, :cond_6

    .line 85
    const/16 v6, 0x800

    .line 87
    goto :goto_5

    .line 88
    :cond_6
    const/16 v6, 0x400

    .line 90
    :goto_5
    or-int/2addr v3, v6

    .line 91
    goto :goto_6

    .line 92
    :cond_7
    move-object/from16 v5, p3

    .line 94
    :goto_6
    and-int/lit16 v6, v10, 0x6000

    .line 96
    if-nez v6, :cond_9

    .line 98
    move-object/from16 v6, p4

    .line 100
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 103
    move-result v7

    .line 104
    if-eqz v7, :cond_8

    .line 106
    const/16 v7, 0x4000

    .line 108
    goto :goto_7

    .line 109
    :cond_8
    const/16 v7, 0x2000

    .line 111
    :goto_7
    or-int/2addr v3, v7

    .line 112
    goto :goto_8

    .line 113
    :cond_9
    move-object/from16 v6, p4

    .line 115
    :goto_8
    const/high16 v7, 0x30000

    .line 117
    and-int/2addr v7, v10

    .line 118
    move/from16 v14, p5

    .line 120
    if-nez v7, :cond_b

    .line 122
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 125
    move-result v7

    .line 126
    if-eqz v7, :cond_a

    .line 128
    const/high16 v7, 0x20000

    .line 130
    goto :goto_9

    .line 131
    :cond_a
    const/high16 v7, 0x10000

    .line 133
    :goto_9
    or-int/2addr v3, v7

    .line 134
    :cond_b
    const/high16 v7, 0x180000

    .line 136
    and-int/2addr v7, v10

    .line 137
    if-nez v7, :cond_d

    .line 139
    move-object/from16 v7, p6

    .line 141
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 144
    move-result v9

    .line 145
    if-eqz v9, :cond_c

    .line 147
    const/high16 v9, 0x100000

    .line 149
    goto :goto_a

    .line 150
    :cond_c
    const/high16 v9, 0x80000

    .line 152
    :goto_a
    or-int/2addr v3, v9

    .line 153
    goto :goto_b

    .line 154
    :cond_d
    move-object/from16 v7, p6

    .line 156
    :goto_b
    const/high16 v9, 0xc00000

    .line 158
    and-int/2addr v9, v10

    .line 159
    if-nez v9, :cond_f

    .line 161
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 164
    move-result v9

    .line 165
    if-eqz v9, :cond_e

    .line 167
    const/high16 v9, 0x800000

    .line 169
    goto :goto_c

    .line 170
    :cond_e
    const/high16 v9, 0x400000

    .line 172
    :goto_c
    or-int/2addr v3, v9

    .line 173
    :cond_f
    const/high16 v9, 0x6000000

    .line 175
    and-int/2addr v9, v10

    .line 176
    if-nez v9, :cond_11

    .line 178
    move-object/from16 v9, p8

    .line 180
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 183
    move-result v12

    .line 184
    if-eqz v12, :cond_10

    .line 186
    const/high16 v12, 0x4000000

    .line 188
    goto :goto_d

    .line 189
    :cond_10
    const/high16 v12, 0x2000000

    .line 191
    :goto_d
    or-int/2addr v3, v12

    .line 192
    goto :goto_e

    .line 193
    :cond_11
    move-object/from16 v9, p8

    .line 195
    :goto_e
    const v12, 0x2492493

    .line 198
    and-int/2addr v12, v3

    .line 199
    const v15, 0x2492492

    .line 202
    const/4 v0, 0x0

    .line 203
    if-eq v12, v15, :cond_12

    .line 205
    const/4 v12, 0x1

    .line 206
    goto :goto_f

    .line 207
    :cond_12
    move v12, v0

    .line 208
    :goto_f
    and-int/lit8 v15, v3, 0x1

    .line 210
    invoke-interface {v1, v12, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 213
    move-result v12

    .line 214
    if-eqz v12, :cond_18

    .line 216
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 219
    move-result v12

    .line 220
    if-eqz v12, :cond_13

    .line 222
    const/4 v12, -0x1

    .line 223
    const-string v15, "androidx.compose.material3.DropdownMenuItemContent (Menu.kt:428)"

    .line 225
    const v13, -0x4efcd6dc

    .line 228
    invoke-static {v13, v3, v12, v15}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 231
    :cond_13
    const/16 v17, 0x0

    .line 233
    const-wide/16 v18, 0x0

    .line 235
    const/16 v16, 0x1

    .line 237
    const/16 v20, 0x6

    .line 239
    const/16 v21, 0x0

    .line 241
    invoke-static/range {v16 .. v21}, Landroidx/compose/material3/ht;->e(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 244
    move-result-object v13

    .line 245
    const/4 v15, 0x0

    .line 246
    const/16 v16, 0x0

    .line 248
    const/16 v18, 0x18

    .line 250
    const/16 v19, 0x0

    .line 252
    move-object/from16 v17, v4

    .line 254
    move-object v12, v9

    .line 255
    const/4 v3, 0x1

    .line 256
    invoke-static/range {v11 .. v19}, Landroidx/compose/foundation/a2;->o(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 259
    move-result-object v4

    .line 260
    const/4 v9, 0x0

    .line 261
    const/4 v11, 0x0

    .line 262
    invoke-static {v4, v9, v3, v11}, Landroidx/compose/foundation/layout/u9;->h(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 265
    move-result-object v12

    .line 266
    sget v13, Landroidx/compose/material3/ck;->e:F

    .line 268
    sget v15, Landroidx/compose/material3/ck;->f:F

    .line 270
    sget v14, Landroidx/compose/material3/ck;->b:F

    .line 272
    const/16 v18, 0x0

    .line 274
    const/16 v16, 0x0

    .line 276
    const/16 v17, 0x8

    .line 278
    invoke-static/range {v12 .. v18}, Landroidx/compose/foundation/layout/u9;->A(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 281
    move-result-object v4

    .line 282
    invoke-static {v4, v8}, Landroidx/compose/foundation/layout/d8;->q(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/ui/g0;

    .line 285
    move-result-object v4

    .line 286
    sget-object v9, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 288
    invoke-virtual {v9}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 291
    move-result-object v9

    .line 292
    sget-object v12, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 294
    invoke-virtual {v12}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 297
    move-result-object v12

    .line 298
    const/16 v13, 0x30

    .line 300
    invoke-static {v12, v9, v1, v13}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 303
    move-result-object v9

    .line 304
    invoke-static {v1, v0}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 307
    move-result v0

    .line 308
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 311
    move-result-object v12

    .line 312
    invoke-static {v1, v4}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 315
    move-result-object v4

    .line 316
    sget-object v14, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 318
    invoke-virtual {v14}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 321
    move-result-object v15

    .line 322
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 325
    move-result-object v16

    .line 326
    if-eqz v16, :cond_17

    .line 328
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->A()V

    .line 331
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 334
    move-result v11

    .line 335
    if-eqz v11, :cond_14

    .line 337
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 340
    goto :goto_10

    .line 341
    :cond_14
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->v()V

    .line 344
    :goto_10
    invoke-static {v14, v1, v9, v1, v12}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 347
    move-result-object v9

    .line 348
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 351
    move-result v11

    .line 352
    if-nez v11, :cond_15

    .line 354
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 357
    move-result-object v11

    .line 358
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 361
    move-result-object v12

    .line 362
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 365
    move-result v11

    .line 366
    if-nez v11, :cond_16

    .line 368
    :cond_15
    invoke-static {v0, v1, v0, v9}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 371
    :cond_16
    invoke-virtual {v14}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 374
    move-result-object v0

    .line 375
    invoke-static {v1, v4, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 378
    sget-object v16, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 380
    sget-object v0, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 382
    const/4 v4, 0x6

    .line 383
    invoke-virtual {v0, v1, v4}, Landroidx/compose/material3/qj;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/ka0;

    .line 386
    move-result-object v0

    .line 387
    invoke-virtual {v0}, Landroidx/compose/material3/ka0;->w()Landroidx/compose/ui/text/v4;

    .line 390
    move-result-object v0

    .line 391
    new-instance v11, Landroidx/compose/material3/ck$d;

    .line 393
    move/from16 v14, p5

    .line 395
    move-object/from16 v17, v2

    .line 397
    move-object v12, v5

    .line 398
    move-object v15, v6

    .line 399
    move v2, v13

    .line 400
    move-object v13, v7

    .line 401
    invoke-direct/range {v11 .. v17}, Landroidx/compose/material3/ck$d;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/yj;ZLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/f9;Lkotlin/jvm/functions/Function2;)V

    .line 404
    const/16 v4, 0x36

    .line 406
    const v5, 0x339e1c39

    .line 409
    invoke-static {v5, v3, v11, v1, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 412
    move-result-object v3

    .line 413
    invoke-static {v0, v3, v1, v2}, Landroidx/compose/material3/q50;->o(Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 416
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->y()V

    .line 419
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 422
    move-result v0

    .line 423
    if-eqz v0, :cond_19

    .line 425
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 428
    goto :goto_11

    .line 429
    :cond_17
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 432
    throw v11

    .line 433
    :cond_18
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 436
    :cond_19
    :goto_11
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 439
    move-result-object v11

    .line 440
    if-eqz v11, :cond_1a

    .line 442
    new-instance v0, Landroidx/compose/material3/zj;

    .line 444
    move-object/from16 v1, p0

    .line 446
    move-object/from16 v2, p1

    .line 448
    move-object/from16 v3, p2

    .line 450
    move-object/from16 v4, p3

    .line 452
    move-object/from16 v5, p4

    .line 454
    move/from16 v6, p5

    .line 456
    move-object/from16 v7, p6

    .line 458
    move-object/from16 v9, p8

    .line 460
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/zj;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/yj;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;I)V

    .line 463
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 465
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 468
    :cond_1a
    return-void
.end method

.method private static final j(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/yj;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p9, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v11

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 13
    move/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move-object/from16 v9, p8

    .line 21
    move-object/from16 v10, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/ck;->i(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/yj;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;I)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method public static final synthetic k()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/ck;->c:F

    .line 3
    return v0
.end method

.method public static final l(Landroidx/compose/ui/unit/t;Landroidx/compose/ui/unit/t;)J
    .locals 5
    .param p0    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->x()I

    .line 8
    move-result v1

    .line 9
    const/high16 v2, 0x3f800000    # 1.0f

    .line 11
    const/4 v3, 0x0

    .line 12
    if-lt v0, v1, :cond_0

    .line 14
    :goto_0
    move v0, v3

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 19
    move-result v0

    .line 20
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->t()I

    .line 23
    move-result v1

    .line 24
    if-gt v0, v1, :cond_1

    .line 26
    move v0, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->G()I

    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_2

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->t()I

    .line 38
    move-result v0

    .line 39
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 42
    move-result v1

    .line 43
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 46
    move-result v0

    .line 47
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->x()I

    .line 50
    move-result v1

    .line 51
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 54
    move-result v4

    .line 55
    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    .line 58
    move-result v1

    .line 59
    add-int/2addr v1, v0

    .line 60
    div-int/lit8 v1, v1, 0x2

    .line 62
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 65
    move-result v0

    .line 66
    sub-int/2addr v1, v0

    .line 67
    int-to-float v0, v1

    .line 68
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->G()I

    .line 71
    move-result v1

    .line 72
    int-to-float v1, v1

    .line 73
    div-float/2addr v0, v1

    .line 74
    :goto_1
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 77
    move-result v1

    .line 78
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->j()I

    .line 81
    move-result v4

    .line 82
    if-lt v1, v4, :cond_3

    .line 84
    :goto_2
    move v2, v3

    .line 85
    goto :goto_3

    .line 86
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 89
    move-result v1

    .line 90
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->B()I

    .line 93
    move-result v4

    .line 94
    if-gt v1, v4, :cond_4

    .line 96
    goto :goto_3

    .line 97
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->r()I

    .line 100
    move-result v1

    .line 101
    if-nez v1, :cond_5

    .line 103
    goto :goto_2

    .line 104
    :cond_5
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->B()I

    .line 107
    move-result v1

    .line 108
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 111
    move-result v2

    .line 112
    invoke-static {v1, v2}, Ljava/lang/Math;->max(II)I

    .line 115
    move-result v1

    .line 116
    invoke-virtual {p0}, Landroidx/compose/ui/unit/t;->j()I

    .line 119
    move-result p0

    .line 120
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 123
    move-result v2

    .line 124
    invoke-static {p0, v2}, Ljava/lang/Math;->min(II)I

    .line 127
    move-result p0

    .line 128
    add-int/2addr p0, v1

    .line 129
    div-int/lit8 p0, p0, 0x2

    .line 131
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 134
    move-result v1

    .line 135
    sub-int/2addr p0, v1

    .line 136
    int-to-float p0, p0

    .line 137
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->r()I

    .line 140
    move-result p1

    .line 141
    int-to-float p1, p1

    .line 142
    div-float v2, p0, p1

    .line 144
    :goto_3
    invoke-static {v0, v2}, Landroidx/compose/ui/graphics/t5;->a(FF)J

    .line 147
    move-result-wide p0

    .line 148
    return-wide p0
.end method

.method public static final m()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/ck;->d:F

    .line 3
    return v0
.end method

.method public static final n()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/ck;->a:F

    .line 3
    return v0
.end method
