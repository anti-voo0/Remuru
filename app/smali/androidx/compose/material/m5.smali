.class public final Landroidx/compose/material/m5;
.super Ljava/lang/Object;
.source "Checkbox.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material/m5$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material/CheckboxKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 8 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,482:1\n1047#2,6:483\n1047#2,6:507\n1047#2,6:513\n1925#3:489\n1923#3:490\n1832#3,7:491\n1925#3:498\n1923#3:499\n1832#3,7:500\n57#4:519\n57#4:554\n60#5:520\n53#5,3:523\n53#5,3:527\n53#5,3:531\n53#5,3:535\n53#5,3:539\n53#5,3:543\n53#5,3:547\n53#5,3:551\n60#5:555\n22#6:521\n22#6:556\n33#7:522\n33#7:534\n33#7:546\n33#8:526\n33#8:538\n33#8:550\n30#9:530\n30#9:542\n85#10:557\n85#10:558\n85#10:559\n85#10:560\n85#10:561\n113#11:562\n113#11:563\n113#11:564\n113#11:565\n113#11:566\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material/CheckboxKt\n*L\n96#1:483,6\n292#1:507,6\n296#1:513,6\n260#1:489\n260#1:490\n260#1:491,7\n277#1:498\n277#1:499\n277#1:500,7\n322#1:519\n356#1:554\n322#1:520\n326#1:523,3\n327#1:527,3\n333#1:531,3\n334#1:535,3\n335#1:539,3\n340#1:543,3\n341#1:547,3\n342#1:551,3\n356#1:555\n322#1:521\n356#1:556\n326#1:522\n334#1:534\n341#1:546\n327#1:526\n335#1:538\n342#1:550\n333#1:530\n340#1:542\n260#1:557\n277#1:558\n293#1:559\n294#1:560\n295#1:561\n477#1:562\n478#1:563\n479#1:564\n480#1:565\n481#1:566\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\r\u001aW\u0010\u000c\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00002\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001aQ\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00102\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00002\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a/\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a3\u0010\u001e\u001a\u00020\u0003*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a;\u0010&\u001a\u00020\u0003*\u00020\u00172\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$H\u0002\u00a2\u0006\u0004\u0008&\u0010\'\"\u0014\u0010+\u001a\u00020(8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008)\u0010*\"\u0014\u0010-\u001a\u00020(8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008,\u0010*\"\u0014\u0010/\u001a\u00020(8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008.\u0010*\"\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00102\"\u0014\u00105\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00084\u00102\"\u0014\u00107\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u00102\"\u0014\u00109\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00102\"\u0014\u0010:\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u00102\u00a8\u0006=\u00b2\u0006\u000c\u0010;\u001a\u00020\u001b8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010<\u001a\u00020\u001b8\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010 \u001a\u00020\u00188\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u001a\u001a\u00020\u00188\nX\u008a\u0084\u0002"
    }
    d2 = {
        "",
        "checked",
        "Lkotlin/Function1;",
        "",
        "onCheckedChange",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "enabled",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "Landroidx/compose/material/d5;",
        "colors",
        "h",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;II)V",
        "Lx0/a;",
        "state",
        "Lkotlin/Function0;",
        "onClick",
        "u",
        "(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;II)V",
        "value",
        "k",
        "(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "Landroidx/compose/ui/graphics/h2;",
        "boxColor",
        "borderColor",
        "",
        "radius",
        "strokeWidth",
        "w",
        "(Landroidx/compose/ui/graphics/drawscope/f;JJFF)V",
        "checkColor",
        "checkFraction",
        "crossCenterGravitation",
        "strokeWidthPx",
        "Landroidx/compose/material/c5;",
        "drawingCache",
        "x",
        "(Landroidx/compose/ui/graphics/drawscope/f;JFFFLandroidx/compose/material/c5;)V",
        "",
        "a",
        "I",
        "BoxInDuration",
        "b",
        "BoxOutDuration",
        "c",
        "CheckAnimationDuration",
        "Landroidx/compose/ui/unit/i;",
        "d",
        "F",
        "CheckboxRippleRadius",
        "e",
        "CheckboxDefaultPadding",
        "f",
        "CheckboxSize",
        "g",
        "StrokeWidth",
        "RadiusSize",
        "checkDrawFraction",
        "checkCenterGravitationShiftFraction",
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
        "SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material/CheckboxKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 8 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,482:1\n1047#2,6:483\n1047#2,6:507\n1047#2,6:513\n1925#3:489\n1923#3:490\n1832#3,7:491\n1925#3:498\n1923#3:499\n1832#3,7:500\n57#4:519\n57#4:554\n60#5:520\n53#5,3:523\n53#5,3:527\n53#5,3:531\n53#5,3:535\n53#5,3:539\n53#5,3:543\n53#5,3:547\n53#5,3:551\n60#5:555\n22#6:521\n22#6:556\n33#7:522\n33#7:534\n33#7:546\n33#8:526\n33#8:538\n33#8:550\n30#9:530\n30#9:542\n85#10:557\n85#10:558\n85#10:559\n85#10:560\n85#10:561\n113#11:562\n113#11:563\n113#11:564\n113#11:565\n113#11:566\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material/CheckboxKt\n*L\n96#1:483,6\n292#1:507,6\n296#1:513,6\n260#1:489\n260#1:490\n260#1:491,7\n277#1:498\n277#1:499\n277#1:500,7\n322#1:519\n356#1:554\n322#1:520\n326#1:523,3\n327#1:527,3\n333#1:531,3\n334#1:535,3\n335#1:539,3\n340#1:543,3\n341#1:547,3\n342#1:551,3\n356#1:555\n322#1:521\n356#1:556\n326#1:522\n334#1:534\n341#1:546\n327#1:526\n335#1:538\n342#1:550\n333#1:530\n340#1:542\n260#1:557\n277#1:558\n293#1:559\n294#1:560\n295#1:561\n477#1:562\n478#1:563\n479#1:564\n480#1:565\n481#1:566\n*E\n"
    }
.end annotation


# static fields
.field private static final a:I = 0x32

.field private static final b:I = 0x64

.field private static final c:I = 0x64

.field private static final d:F

.field private static final e:F

.field private static final f:F

.field private static final g:F

.field private static final h:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x18

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material/m5;->d:F

    .line 6
    const/4 v0, 0x2

    .line 7
    int-to-float v0, v0

    .line 8
    sput v0, Landroidx/compose/material/m5;->e:F

    .line 10
    const/16 v1, 0x14

    .line 12
    int-to-float v1, v1

    .line 13
    sput v1, Landroidx/compose/material/m5;->f:F

    .line 15
    sput v0, Landroidx/compose/material/m5;->g:F

    .line 17
    sput v0, Landroidx/compose/material/m5;->h:F

    .line 19
    return-void
.end method

.method public static synthetic a(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/m5;->p(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function1;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/m5;->i(Lkotlin/jvm/functions/Function1;Z)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/material/c5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material/m5;->m(Landroidx/compose/material/c5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/m5;->l(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/m5;->v(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material/d5;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material/m5;->n(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material/d5;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/m5;->j(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final h(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;II)V
    .locals 27
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/material/d5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1165
        key = -0x7e483386
        startOffset = 0xf16
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/material/d5;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move/from16 v7, p7

    .line 7
    const v0, -0x7e483386

    .line 10
    move-object/from16 v3, p6

    .line 12
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v14

    .line 16
    and-int/lit8 v3, v7, 0x6

    .line 18
    if-nez v3, :cond_1

    .line 20
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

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
    or-int/2addr v3, v7

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v3, v7

    .line 32
    :goto_1
    and-int/lit8 v5, v7, 0x30

    .line 34
    const/16 v6, 0x20

    .line 36
    if-nez v5, :cond_3

    .line 38
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_2

    .line 44
    move v5, v6

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    const/16 v5, 0x10

    .line 48
    :goto_2
    or-int/2addr v3, v5

    .line 49
    :cond_3
    and-int/lit8 v5, p8, 0x4

    .line 51
    if-eqz v5, :cond_5

    .line 53
    or-int/lit16 v3, v3, 0x180

    .line 55
    :cond_4
    move-object/from16 v8, p2

    .line 57
    goto :goto_4

    .line 58
    :cond_5
    and-int/lit16 v8, v7, 0x180

    .line 60
    if-nez v8, :cond_4

    .line 62
    move-object/from16 v8, p2

    .line 64
    invoke-interface {v14, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 67
    move-result v9

    .line 68
    if-eqz v9, :cond_6

    .line 70
    const/16 v9, 0x100

    .line 72
    goto :goto_3

    .line 73
    :cond_6
    const/16 v9, 0x80

    .line 75
    :goto_3
    or-int/2addr v3, v9

    .line 76
    :goto_4
    and-int/lit8 v9, p8, 0x8

    .line 78
    if-eqz v9, :cond_8

    .line 80
    or-int/lit16 v3, v3, 0xc00

    .line 82
    :cond_7
    move/from16 v10, p3

    .line 84
    goto :goto_6

    .line 85
    :cond_8
    and-int/lit16 v10, v7, 0xc00

    .line 87
    if-nez v10, :cond_7

    .line 89
    move/from16 v10, p3

    .line 91
    invoke-interface {v14, v10}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 94
    move-result v11

    .line 95
    if-eqz v11, :cond_9

    .line 97
    const/16 v11, 0x800

    .line 99
    goto :goto_5

    .line 100
    :cond_9
    const/16 v11, 0x400

    .line 102
    :goto_5
    or-int/2addr v3, v11

    .line 103
    :goto_6
    and-int/lit8 v11, p8, 0x10

    .line 105
    if-eqz v11, :cond_b

    .line 107
    or-int/lit16 v3, v3, 0x6000

    .line 109
    :cond_a
    move-object/from16 v12, p4

    .line 111
    goto :goto_8

    .line 112
    :cond_b
    and-int/lit16 v12, v7, 0x6000

    .line 114
    if-nez v12, :cond_a

    .line 116
    move-object/from16 v12, p4

    .line 118
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 121
    move-result v13

    .line 122
    if-eqz v13, :cond_c

    .line 124
    const/16 v13, 0x4000

    .line 126
    goto :goto_7

    .line 127
    :cond_c
    const/16 v13, 0x2000

    .line 129
    :goto_7
    or-int/2addr v3, v13

    .line 130
    :goto_8
    const/high16 v13, 0x30000

    .line 132
    and-int/2addr v13, v7

    .line 133
    if-nez v13, :cond_f

    .line 135
    and-int/lit8 v13, p8, 0x20

    .line 137
    if-nez v13, :cond_d

    .line 139
    move-object/from16 v13, p5

    .line 141
    invoke-interface {v14, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 144
    move-result v15

    .line 145
    if-eqz v15, :cond_e

    .line 147
    const/high16 v15, 0x20000

    .line 149
    goto :goto_9

    .line 150
    :cond_d
    move-object/from16 v13, p5

    .line 152
    :cond_e
    const/high16 v15, 0x10000

    .line 154
    :goto_9
    or-int/2addr v3, v15

    .line 155
    goto :goto_a

    .line 156
    :cond_f
    move-object/from16 v13, p5

    .line 158
    :goto_a
    const v15, 0x12493

    .line 161
    and-int/2addr v15, v3

    .line 162
    const/16 v22, 0x1

    .line 164
    const v4, 0x12492

    .line 167
    const/16 v23, 0x0

    .line 169
    if-eq v15, v4, :cond_10

    .line 171
    move/from16 v4, v22

    .line 173
    goto :goto_b

    .line 174
    :cond_10
    move/from16 v4, v23

    .line 176
    :goto_b
    and-int/lit8 v15, v3, 0x1

    .line 178
    invoke-interface {v14, v4, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 181
    move-result v4

    .line 182
    if-eqz v4, :cond_1f

    .line 184
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->u0()V

    .line 187
    and-int/lit8 v4, v7, 0x1

    .line 189
    const/16 v24, 0x0

    .line 191
    const v25, -0x70001

    .line 194
    if-eqz v4, :cond_13

    .line 196
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->H()Z

    .line 199
    move-result v4

    .line 200
    if-eqz v4, :cond_11

    .line 202
    goto :goto_c

    .line 203
    :cond_11
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 206
    and-int/lit8 v4, p8, 0x20

    .line 208
    if-eqz v4, :cond_12

    .line 210
    and-int v3, v3, v25

    .line 212
    :cond_12
    move v11, v10

    .line 213
    move-object v10, v8

    .line 214
    goto :goto_11

    .line 215
    :cond_13
    :goto_c
    if-eqz v5, :cond_14

    .line 217
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 219
    goto :goto_d

    .line 220
    :cond_14
    move-object v4, v8

    .line 221
    :goto_d
    if-eqz v9, :cond_15

    .line 223
    move/from16 v5, v22

    .line 225
    goto :goto_e

    .line 226
    :cond_15
    move v5, v10

    .line 227
    :goto_e
    if-eqz v11, :cond_16

    .line 229
    move-object/from16 v26, v24

    .line 231
    goto :goto_f

    .line 232
    :cond_16
    move-object/from16 v26, v12

    .line 234
    :goto_f
    and-int/lit8 v8, p8, 0x20

    .line 236
    if-eqz v8, :cond_17

    .line 238
    sget-object v8, Landroidx/compose/material/e5;->a:Landroidx/compose/material/e5;

    .line 240
    const-wide/16 v15, 0x0

    .line 242
    const-wide/16 v17, 0x0

    .line 244
    const-wide/16 v9, 0x0

    .line 246
    const-wide/16 v11, 0x0

    .line 248
    move-object/from16 v19, v14

    .line 250
    const-wide/16 v13, 0x0

    .line 252
    const/high16 v20, 0x30000

    .line 254
    const/16 v21, 0x1f

    .line 256
    invoke-virtual/range {v8 .. v21}, Landroidx/compose/material/e5;->a(JJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/d5;

    .line 259
    move-result-object v8

    .line 260
    move-object/from16 v14, v19

    .line 262
    and-int v3, v3, v25

    .line 264
    move-object v10, v4

    .line 265
    move v11, v5

    .line 266
    move-object v13, v8

    .line 267
    :goto_10
    move-object/from16 v12, v26

    .line 269
    goto :goto_11

    .line 270
    :cond_17
    move-object v10, v4

    .line 271
    move v11, v5

    .line 272
    goto :goto_10

    .line 273
    :goto_11
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->i0()V

    .line 276
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 279
    move-result v4

    .line 280
    if-eqz v4, :cond_18

    .line 282
    const/4 v4, -0x1

    .line 283
    const-string v5, "androidx.compose.material.Checkbox (Checkbox.kt:90)"

    .line 285
    invoke-static {v0, v3, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 288
    :cond_18
    invoke-static {v1}, Lx0/b;->a(Z)Lx0/a;

    .line 291
    move-result-object v8

    .line 292
    if-eqz v2, :cond_1d

    .line 294
    const v0, 0x6be1fccb

    .line 297
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 300
    and-int/lit8 v0, v3, 0x70

    .line 302
    if-ne v0, v6, :cond_19

    .line 304
    move/from16 v0, v22

    .line 306
    goto :goto_12

    .line 307
    :cond_19
    move/from16 v0, v23

    .line 309
    :goto_12
    and-int/lit8 v4, v3, 0xe

    .line 311
    const/4 v5, 0x4

    .line 312
    if-ne v4, v5, :cond_1a

    .line 314
    goto :goto_13

    .line 315
    :cond_1a
    move/from16 v22, v23

    .line 317
    :goto_13
    or-int v0, v0, v22

    .line 319
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 322
    move-result-object v4

    .line 323
    if-nez v0, :cond_1b

    .line 325
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 327
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 330
    move-result-object v0

    .line 331
    if-ne v4, v0, :cond_1c

    .line 333
    :cond_1b
    new-instance v4, Landroidx/compose/material/k5;

    .line 335
    invoke-direct {v4, v2, v1}, Landroidx/compose/material/k5;-><init>(Lkotlin/jvm/functions/Function1;Z)V

    .line 338
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 341
    :cond_1c
    move-object/from16 v24, v4

    .line 343
    check-cast v24, Lkotlin/jvm/functions/Function0;

    .line 345
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 348
    :goto_14
    move-object/from16 v9, v24

    .line 350
    goto :goto_15

    .line 351
    :cond_1d
    const v0, 0x6be2f983

    .line 354
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 357
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 360
    goto :goto_14

    .line 361
    :goto_15
    const v0, 0x7ff80

    .line 364
    and-int v15, v3, v0

    .line 366
    const/16 v16, 0x0

    .line 368
    invoke-static/range {v8 .. v16}, Landroidx/compose/material/m5;->u(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;II)V

    .line 371
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 374
    move-result v0

    .line 375
    if-eqz v0, :cond_1e

    .line 377
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 380
    :cond_1e
    move-object v3, v10

    .line 381
    move v4, v11

    .line 382
    :goto_16
    move-object v5, v12

    .line 383
    move-object v6, v13

    .line 384
    goto :goto_17

    .line 385
    :cond_1f
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 388
    move-object v3, v8

    .line 389
    move v4, v10

    .line 390
    goto :goto_16

    .line 391
    :goto_17
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 394
    move-result-object v9

    .line 395
    if-eqz v9, :cond_20

    .line 397
    new-instance v0, Landroidx/compose/material/l5;

    .line 399
    move/from16 v8, p8

    .line 401
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material/l5;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;II)V

    .line 404
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 406
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 409
    :cond_20
    return-void
.end method

.method private static final i(Lkotlin/jvm/functions/Function1;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final j(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    or-int/lit8 v0, p6, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v8

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move/from16 v9, p7

    .line 15
    move-object/from16 v7, p8

    .line 17
    invoke-static/range {v1 .. v9}, Landroidx/compose/material/m5;->h(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;II)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final k(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;I)V
    .locals 32
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x320c
        key = -0x7e4bc86f
        startOffset = 0x29d0
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move-object/from16 v3, p2

    .line 7
    move-object/from16 v4, p3

    .line 9
    move/from16 v5, p5

    .line 11
    const v0, -0x7e4bc86f

    .line 14
    move-object/from16 v6, p4

    .line 16
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 19
    move-result-object v12

    .line 20
    and-int/lit8 v6, v5, 0x6

    .line 22
    const/4 v14, 0x2

    .line 23
    if-nez v6, :cond_1

    .line 25
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 28
    move-result v6

    .line 29
    if-eqz v6, :cond_0

    .line 31
    const/4 v6, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    move v6, v14

    .line 34
    :goto_0
    or-int/2addr v6, v5

    .line 35
    goto :goto_1

    .line 36
    :cond_1
    move v6, v5

    .line 37
    :goto_1
    and-int/lit8 v7, v5, 0x30

    .line 39
    if-nez v7, :cond_3

    .line 41
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 44
    move-result v7

    .line 45
    invoke-interface {v12, v7}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 48
    move-result v7

    .line 49
    if-eqz v7, :cond_2

    .line 51
    const/16 v7, 0x20

    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/16 v7, 0x10

    .line 56
    :goto_2
    or-int/2addr v6, v7

    .line 57
    :cond_3
    and-int/lit16 v7, v5, 0x180

    .line 59
    if-nez v7, :cond_5

    .line 61
    invoke-interface {v12, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 64
    move-result v7

    .line 65
    if-eqz v7, :cond_4

    .line 67
    const/16 v7, 0x100

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    const/16 v7, 0x80

    .line 72
    :goto_3
    or-int/2addr v6, v7

    .line 73
    :cond_5
    and-int/lit16 v7, v5, 0xc00

    .line 75
    if-nez v7, :cond_7

    .line 77
    invoke-interface {v12, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 80
    move-result v7

    .line 81
    if-eqz v7, :cond_6

    .line 83
    const/16 v7, 0x800

    .line 85
    goto :goto_4

    .line 86
    :cond_6
    const/16 v7, 0x400

    .line 88
    :goto_4
    or-int/2addr v6, v7

    .line 89
    :cond_7
    move v15, v6

    .line 90
    and-int/lit16 v6, v15, 0x493

    .line 92
    const/16 v8, 0x492

    .line 94
    const/4 v9, 0x0

    .line 95
    if-eq v6, v8, :cond_8

    .line 97
    const/4 v6, 0x1

    .line 98
    goto :goto_5

    .line 99
    :cond_8
    move v6, v9

    .line 100
    :goto_5
    and-int/lit8 v8, v15, 0x1

    .line 102
    invoke-interface {v12, v6, v8}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 105
    move-result v6

    .line 106
    if-eqz v6, :cond_1f

    .line 108
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 111
    move-result v6

    .line 112
    const/4 v8, -0x1

    .line 113
    if-eqz v6, :cond_9

    .line 115
    const-string v6, "androidx.compose.material.CheckboxImpl (Checkbox.kt:256)"

    .line 117
    invoke-static {v0, v15, v8, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 120
    :cond_9
    shr-int/lit8 v0, v15, 0x3

    .line 122
    and-int/lit8 v6, v0, 0xe

    .line 124
    const/4 v10, 0x0

    .line 125
    move v11, v6

    .line 126
    invoke-static {v2, v10, v12, v11, v14}, Landroidx/compose/animation/core/y3;->I(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3;

    .line 129
    move-result-object v6

    .line 130
    new-instance v13, Landroidx/compose/material/f5;

    .line 132
    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    .line 135
    sget-object v16, Lkotlin/jvm/internal/FloatCompanionObject;->a:Lkotlin/jvm/internal/FloatCompanionObject;

    .line 137
    move-object/from16 v17, v10

    .line 139
    invoke-static/range {v16 .. v16}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 142
    move-result-object v10

    .line 143
    invoke-virtual {v6}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 146
    move-result-object v18

    .line 147
    check-cast v18, Lx0/a;

    .line 149
    const v14, -0x6b309374

    .line 152
    invoke-interface {v12, v14}, Landroidx/compose/runtime/h0;->N(I)V

    .line 155
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 158
    move-result v19

    .line 159
    const-string v7, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:268)"

    .line 161
    if-eqz v19, :cond_a

    .line 163
    invoke-static {v14, v9, v8, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 166
    :cond_a
    sget-object v19, Landroidx/compose/material/m5$a;->a:[I

    .line 168
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Enum;->ordinal()I

    .line 171
    move-result v18

    .line 172
    aget v8, v19, v18

    .line 174
    const/4 v9, 0x3

    .line 175
    const/16 v22, 0x0

    .line 177
    const/high16 v23, 0x3f800000    # 1.0f

    .line 179
    const/4 v14, 0x1

    .line 180
    if-eq v8, v14, :cond_b

    .line 182
    const/4 v14, 0x2

    .line 183
    if-eq v8, v14, :cond_d

    .line 185
    if-ne v8, v9, :cond_c

    .line 187
    :cond_b
    move/from16 v8, v23

    .line 189
    goto :goto_6

    .line 190
    :cond_c
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 192
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 195
    throw v0

    .line 196
    :cond_d
    move/from16 v8, v22

    .line 198
    :goto_6
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 201
    move-result v14

    .line 202
    if-eqz v14, :cond_e

    .line 204
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 207
    :cond_e
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 210
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 213
    move-result-object v8

    .line 214
    invoke-virtual {v6}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 217
    move-result-object v14

    .line 218
    check-cast v14, Lx0/a;

    .line 220
    const v9, -0x6b309374

    .line 223
    invoke-interface {v12, v9}, Landroidx/compose/runtime/h0;->N(I)V

    .line 226
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 229
    move-result v24

    .line 230
    move-object/from16 v21, v6

    .line 232
    if-eqz v24, :cond_f

    .line 234
    const/4 v5, 0x0

    .line 235
    const/4 v6, -0x1

    .line 236
    invoke-static {v9, v5, v6, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 239
    goto :goto_7

    .line 240
    :cond_f
    const/4 v6, -0x1

    .line 241
    :goto_7
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 244
    move-result v5

    .line 245
    aget v5, v19, v5

    .line 247
    const/4 v14, 0x1

    .line 248
    if-eq v5, v14, :cond_12

    .line 250
    const/4 v7, 0x2

    .line 251
    if-eq v5, v7, :cond_11

    .line 253
    const/4 v7, 0x3

    .line 254
    if-ne v5, v7, :cond_10

    .line 256
    :goto_8
    move/from16 v5, v23

    .line 258
    goto :goto_9

    .line 259
    :cond_10
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 261
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 264
    throw v0

    .line 265
    :cond_11
    const/4 v7, 0x3

    .line 266
    move/from16 v5, v22

    .line 268
    goto :goto_9

    .line 269
    :cond_12
    const/4 v7, 0x3

    .line 270
    goto :goto_8

    .line 271
    :goto_9
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 274
    move-result v9

    .line 275
    if-eqz v9, :cond_13

    .line 277
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 280
    :cond_13
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 283
    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 286
    move-result-object v5

    .line 287
    invoke-virtual/range {v21 .. v21}, Landroidx/compose/animation/core/n3;->w()Landroidx/compose/animation/core/n3$b;

    .line 290
    move-result-object v9

    .line 291
    const/16 v18, 0x0

    .line 293
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 296
    move-result-object v6

    .line 297
    invoke-virtual {v13, v9, v12, v6}, Landroidx/compose/material/f5;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 300
    move-result-object v6

    .line 301
    move-object v9, v6

    .line 302
    check-cast v9, Landroidx/compose/animation/core/z0;

    .line 304
    move v6, v11

    .line 305
    const-string v11, "FloatAnimation"

    .line 307
    const/4 v13, 0x0

    .line 308
    move/from16 v17, v6

    .line 310
    move-object v7, v8

    .line 311
    move-object/from16 v6, v21

    .line 313
    const/4 v14, -0x1

    .line 314
    move-object v8, v5

    .line 315
    move/from16 v5, v18

    .line 317
    invoke-static/range {v6 .. v13}, Landroidx/compose/animation/core/y3;->B(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 320
    move-result-object v30

    .line 321
    new-instance v7, Landroidx/compose/material/g5;

    .line 323
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 326
    invoke-static/range {v16 .. v16}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 329
    move-result-object v10

    .line 330
    invoke-virtual {v6}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 333
    move-result-object v8

    .line 334
    check-cast v8, Lx0/a;

    .line 336
    const v9, -0x7d1b526b

    .line 339
    invoke-interface {v12, v9}, Landroidx/compose/runtime/h0;->N(I)V

    .line 342
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 345
    move-result v11

    .line 346
    const-string v13, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:285)"

    .line 348
    if-eqz v11, :cond_14

    .line 350
    invoke-static {v9, v5, v14, v13}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 353
    :cond_14
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 356
    move-result v8

    .line 357
    aget v8, v19, v8

    .line 359
    const/4 v11, 0x1

    .line 360
    if-eq v8, v11, :cond_16

    .line 362
    const/4 v11, 0x2

    .line 363
    if-eq v8, v11, :cond_16

    .line 365
    const/4 v11, 0x3

    .line 366
    if-ne v8, v11, :cond_15

    .line 368
    move/from16 v8, v23

    .line 370
    goto :goto_a

    .line 371
    :cond_15
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 373
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 376
    throw v0

    .line 377
    :cond_16
    const/4 v11, 0x3

    .line 378
    move/from16 v8, v22

    .line 380
    :goto_a
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 383
    move-result v18

    .line 384
    if-eqz v18, :cond_17

    .line 386
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 389
    :cond_17
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 392
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 395
    move-result-object v8

    .line 396
    invoke-virtual {v6}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 399
    move-result-object v18

    .line 400
    check-cast v18, Lx0/a;

    .line 402
    invoke-interface {v12, v9}, Landroidx/compose/runtime/h0;->N(I)V

    .line 405
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 408
    move-result v21

    .line 409
    if-eqz v21, :cond_18

    .line 411
    invoke-static {v9, v5, v14, v13}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 414
    :cond_18
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Enum;->ordinal()I

    .line 417
    move-result v9

    .line 418
    aget v9, v19, v9

    .line 420
    const/4 v14, 0x1

    .line 421
    if-eq v9, v14, :cond_1a

    .line 423
    const/4 v14, 0x2

    .line 424
    if-eq v9, v14, :cond_1a

    .line 426
    if-ne v9, v11, :cond_19

    .line 428
    move/from16 v22, v23

    .line 430
    goto :goto_b

    .line 431
    :cond_19
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 433
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 436
    throw v0

    .line 437
    :cond_1a
    :goto_b
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 440
    move-result v9

    .line 441
    if-eqz v9, :cond_1b

    .line 443
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 446
    :cond_1b
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->J()V

    .line 449
    invoke-static/range {v22 .. v22}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 452
    move-result-object v9

    .line 453
    invoke-virtual {v6}, Landroidx/compose/animation/core/n3;->w()Landroidx/compose/animation/core/n3$b;

    .line 456
    move-result-object v11

    .line 457
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 460
    move-result-object v13

    .line 461
    invoke-virtual {v7, v11, v12, v13}, Landroidx/compose/material/g5;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 464
    move-result-object v7

    .line 465
    check-cast v7, Landroidx/compose/animation/core/z0;

    .line 467
    const-string v11, "FloatAnimation"

    .line 469
    move-object v13, v9

    .line 470
    move-object v9, v7

    .line 471
    move-object v7, v8

    .line 472
    move-object v8, v13

    .line 473
    move-object/from16 v14, v30

    .line 475
    const/4 v13, 0x0

    .line 476
    invoke-static/range {v6 .. v13}, Landroidx/compose/animation/core/y3;->B(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 479
    move-result-object v6

    .line 480
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 483
    move-result-object v7

    .line 484
    sget-object v8, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 486
    invoke-virtual {v8}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 489
    move-result-object v9

    .line 490
    if-ne v7, v9, :cond_1c

    .line 492
    new-instance v18, Landroidx/compose/material/c5;

    .line 494
    const/16 v20, 0x0

    .line 496
    const/16 v21, 0x0

    .line 498
    const/16 v19, 0x0

    .line 500
    const/16 v22, 0x7

    .line 502
    const/16 v23, 0x0

    .line 504
    invoke-direct/range {v18 .. v23}, Landroidx/compose/material/c5;-><init>(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/l4;Landroidx/compose/ui/graphics/d4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 507
    move-object/from16 v7, v18

    .line 509
    invoke-interface {v12, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 512
    :cond_1c
    move-object/from16 v26, v7

    .line 514
    check-cast v26, Landroidx/compose/material/c5;

    .line 516
    shr-int/lit8 v7, v15, 0x6

    .line 518
    and-int/lit8 v7, v7, 0x70

    .line 520
    or-int v7, v17, v7

    .line 522
    invoke-interface {v4, v2, v12, v7}, Landroidx/compose/material/d5;->b(Lx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 525
    move-result-object v7

    .line 526
    and-int/lit8 v9, v15, 0x7e

    .line 528
    and-int/lit16 v0, v0, 0x380

    .line 530
    or-int/2addr v0, v9

    .line 531
    invoke-interface {v4, v1, v2, v12, v0}, Landroidx/compose/material/d5;->a(ZLx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 534
    move-result-object v9

    .line 535
    invoke-interface {v4, v1, v2, v12, v0}, Landroidx/compose/material/d5;->c(ZLx0/a;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 538
    move-result-object v0

    .line 539
    sget-object v10, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 541
    invoke-virtual {v10}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 544
    move-result-object v10

    .line 545
    const/4 v11, 0x2

    .line 546
    const/4 v13, 0x0

    .line 547
    invoke-static {v3, v10, v5, v11, v13}, Landroidx/compose/foundation/layout/u9;->H(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;ZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 550
    move-result-object v10

    .line 551
    sget v11, Landroidx/compose/material/m5;->f:F

    .line 553
    invoke-static {v10, v11}, Landroidx/compose/foundation/layout/u9;->o(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 556
    move-result-object v10

    .line 557
    invoke-interface {v12, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 560
    move-result v11

    .line 561
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 564
    move-result v13

    .line 565
    or-int/2addr v11, v13

    .line 566
    invoke-interface {v12, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 569
    move-result v13

    .line 570
    or-int/2addr v11, v13

    .line 571
    invoke-interface {v12, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 574
    move-result v13

    .line 575
    or-int/2addr v11, v13

    .line 576
    invoke-interface {v12, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 579
    move-result v13

    .line 580
    or-int/2addr v11, v13

    .line 581
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 584
    move-result-object v13

    .line 585
    if-nez v11, :cond_1d

    .line 587
    invoke-virtual {v8}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 590
    move-result-object v8

    .line 591
    if-ne v13, v8, :cond_1e

    .line 593
    :cond_1d
    new-instance v25, Landroidx/compose/material/h5;

    .line 595
    move-object/from16 v28, v0

    .line 597
    move-object/from16 v31, v6

    .line 599
    move-object/from16 v29, v7

    .line 601
    move-object/from16 v27, v9

    .line 603
    move-object/from16 v30, v14

    .line 605
    invoke-direct/range {v25 .. v31}, Landroidx/compose/material/h5;-><init>(Landroidx/compose/material/c5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V

    .line 608
    move-object/from16 v13, v25

    .line 610
    invoke-interface {v12, v13}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 613
    :cond_1e
    check-cast v13, Lkotlin/jvm/functions/Function1;

    .line 615
    invoke-static {v10, v13, v12, v5}, Landroidx/compose/foundation/q1;->e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 618
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 621
    move-result v0

    .line 622
    if-eqz v0, :cond_20

    .line 624
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 627
    goto :goto_c

    .line 628
    :cond_1f
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 631
    :cond_20
    :goto_c
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 634
    move-result-object v6

    .line 635
    if-eqz v6, :cond_21

    .line 637
    new-instance v0, Landroidx/compose/material/i5;

    .line 639
    move/from16 v5, p5

    .line 641
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/i5;-><init>(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material/d5;I)V

    .line 644
    check-cast v6, Landroidx/compose/runtime/m6;

    .line 646
    invoke-virtual {v6, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 649
    :cond_21
    return-void
.end method

.method private static final l(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2bd9
        key = -0x65c97a74
        startOffset = 0x2ad4
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    const v0, -0x65c97a74

    .line 4
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:261)"

    .line 16
    invoke-static {v0, p2, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    invoke-interface {p0}, Landroidx/compose/animation/core/n3$b;->l()Ljava/lang/Object;

    .line 22
    move-result-object p2

    .line 23
    sget-object v0, Lx0/a;->Off:Lx0/a;

    .line 25
    const/16 v1, 0x64

    .line 27
    const/4 v2, 0x0

    .line 28
    if-ne p2, v0, :cond_1

    .line 30
    const/4 p0, 0x0

    .line 31
    const/4 p2, 0x6

    .line 32
    invoke-static {v1, p0, v2, p2, v2}, Landroidx/compose/animation/core/o;->t(IILandroidx/compose/animation/core/l0;ILjava/lang/Object;)Landroidx/compose/animation/core/a4;

    .line 35
    move-result-object p0

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-interface {p0}, Landroidx/compose/animation/core/n3$b;->j()Ljava/lang/Object;

    .line 40
    move-result-object p0

    .line 41
    if-ne p0, v0, :cond_2

    .line 43
    new-instance p0, Landroidx/compose/animation/core/m2;

    .line 45
    invoke-direct {p0, v1}, Landroidx/compose/animation/core/m2;-><init>(I)V

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 p0, 0x7

    .line 50
    const/4 p2, 0x0

    .line 51
    invoke-static {p2, p2, v2, p0, v2}, Landroidx/compose/animation/core/o;->r(FFLjava/lang/Object;ILjava/lang/Object;)Landroidx/compose/animation/core/s2;

    .line 54
    move-result-object p0

    .line 55
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 58
    move-result p2

    .line 59
    if-eqz p2, :cond_3

    .line 61
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 64
    :cond_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 67
    return-object p0
.end method

.method private static final m(Landroidx/compose/material/c5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/m5;->g:F

    .line 3
    invoke-interface {p6, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 6
    move-result v0

    .line 7
    float-to-double v0, v0

    .line 8
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 11
    move-result-wide v0

    .line 12
    double-to-float v8, v0

    .line 13
    invoke-static {p1}, Landroidx/compose/material/m5;->s(Landroidx/compose/runtime/d9;)J

    .line 16
    move-result-wide v3

    .line 17
    invoke-static {p2}, Landroidx/compose/material/m5;->t(Landroidx/compose/runtime/d9;)J

    .line 20
    move-result-wide v5

    .line 21
    sget p1, Landroidx/compose/material/m5;->h:F

    .line 23
    invoke-interface {p6, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 26
    move-result v7

    .line 27
    move-object v2, p6

    .line 28
    invoke-static/range {v2 .. v8}, Landroidx/compose/material/m5;->w(Landroidx/compose/ui/graphics/drawscope/f;JJFF)V

    .line 31
    invoke-static {p3}, Landroidx/compose/material/m5;->r(Landroidx/compose/runtime/d9;)J

    .line 34
    move-result-wide p1

    .line 35
    invoke-static {p4}, Landroidx/compose/material/m5;->o(Landroidx/compose/runtime/d9;)F

    .line 38
    move-result p3

    .line 39
    invoke-static {p5}, Landroidx/compose/material/m5;->q(Landroidx/compose/runtime/d9;)F

    .line 42
    move-result p4

    .line 43
    move-object p6, p0

    .line 44
    move-object p0, v2

    .line 45
    move p5, v8

    .line 46
    invoke-static/range {p0 .. p6}, Landroidx/compose/material/m5;->x(Landroidx/compose/ui/graphics/drawscope/f;JFFFLandroidx/compose/material/c5;)V

    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    return-object p0
.end method

.method private static final n(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material/d5;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 3
    invoke-static {p4}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v5

    .line 7
    move v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move-object v4, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/m5;->k(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;I)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method private static final o(Landroidx/compose/runtime/d9;)F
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

.method private static final p(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2e1f
        key = 0x40178695
        startOffset = 0x2d0b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    const v0, 0x40178695

    .line 4
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material.CheckboxImpl.<anonymous> (Checkbox.kt:278)"

    .line 16
    invoke-static {v0, p2, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    invoke-interface {p0}, Landroidx/compose/animation/core/n3$b;->l()Ljava/lang/Object;

    .line 22
    move-result-object p2

    .line 23
    sget-object v0, Lx0/a;->Off:Lx0/a;

    .line 25
    const/4 v1, 0x0

    .line 26
    const/4 v2, 0x0

    .line 27
    if-ne p2, v0, :cond_1

    .line 29
    const/4 p0, 0x1

    .line 30
    invoke-static {v1, p0, v2}, Landroidx/compose/animation/core/o;->p(IILjava/lang/Object;)Landroidx/compose/animation/core/m2;

    .line 33
    move-result-object p0

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-interface {p0}, Landroidx/compose/animation/core/n3$b;->j()Ljava/lang/Object;

    .line 38
    move-result-object p0

    .line 39
    const/16 p2, 0x64

    .line 41
    if-ne p0, v0, :cond_2

    .line 43
    new-instance p0, Landroidx/compose/animation/core/m2;

    .line 45
    invoke-direct {p0, p2}, Landroidx/compose/animation/core/m2;-><init>(I)V

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 p0, 0x6

    .line 50
    invoke-static {p2, v1, v2, p0, v2}, Landroidx/compose/animation/core/o;->t(IILandroidx/compose/animation/core/l0;ILjava/lang/Object;)Landroidx/compose/animation/core/a4;

    .line 53
    move-result-object p0

    .line 54
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 57
    move-result p2

    .line 58
    if-eqz p2, :cond_3

    .line 60
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 63
    :cond_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 66
    return-object p0
.end method

.method private static final q(Landroidx/compose/runtime/d9;)F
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

.method private static final r(Landroidx/compose/runtime/d9;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method private static final s(Landroidx/compose/runtime/d9;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method private static final t(Landroidx/compose/runtime/d9;)J
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public static final u(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .param p0    # Lx0/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/material/d5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1c6e
        key = 0x79127e9a
        startOffset = 0x17de
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/a;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/material/d5;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v2, p1

    .line 3
    move/from16 v7, p7

    .line 5
    const v0, 0x79127e9a

    .line 8
    move-object/from16 v1, p6

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v5

    .line 14
    and-int/lit8 v1, v7, 0x6

    .line 16
    if-nez v1, :cond_1

    .line 18
    invoke-virtual/range {p0 .. p0}, Ljava/lang/Enum;->ordinal()I

    .line 21
    move-result v1

    .line 22
    invoke-interface {v5, v1}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 28
    const/4 v1, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v1, 0x2

    .line 31
    :goto_0
    or-int/2addr v1, v7

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v1, v7

    .line 34
    :goto_1
    and-int/lit8 v3, v7, 0x30

    .line 36
    if-nez v3, :cond_3

    .line 38
    invoke-interface {v5, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 41
    move-result v3

    .line 42
    if-eqz v3, :cond_2

    .line 44
    const/16 v3, 0x20

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 v3, 0x10

    .line 49
    :goto_2
    or-int/2addr v1, v3

    .line 50
    :cond_3
    and-int/lit8 v3, p8, 0x4

    .line 52
    if-eqz v3, :cond_5

    .line 54
    or-int/lit16 v1, v1, 0x180

    .line 56
    :cond_4
    move-object/from16 v4, p2

    .line 58
    goto :goto_4

    .line 59
    :cond_5
    and-int/lit16 v4, v7, 0x180

    .line 61
    if-nez v4, :cond_4

    .line 63
    move-object/from16 v4, p2

    .line 65
    invoke-interface {v5, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 68
    move-result v6

    .line 69
    if-eqz v6, :cond_6

    .line 71
    const/16 v6, 0x100

    .line 73
    goto :goto_3

    .line 74
    :cond_6
    const/16 v6, 0x80

    .line 76
    :goto_3
    or-int/2addr v1, v6

    .line 77
    :goto_4
    and-int/lit8 v6, p8, 0x8

    .line 79
    if-eqz v6, :cond_8

    .line 81
    or-int/lit16 v1, v1, 0xc00

    .line 83
    :cond_7
    move/from16 v8, p3

    .line 85
    goto :goto_6

    .line 86
    :cond_8
    and-int/lit16 v8, v7, 0xc00

    .line 88
    if-nez v8, :cond_7

    .line 90
    move/from16 v8, p3

    .line 92
    invoke-interface {v5, v8}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 95
    move-result v9

    .line 96
    if-eqz v9, :cond_9

    .line 98
    const/16 v9, 0x800

    .line 100
    goto :goto_5

    .line 101
    :cond_9
    const/16 v9, 0x400

    .line 103
    :goto_5
    or-int/2addr v1, v9

    .line 104
    :goto_6
    and-int/lit8 v9, p8, 0x10

    .line 106
    if-eqz v9, :cond_b

    .line 108
    or-int/lit16 v1, v1, 0x6000

    .line 110
    :cond_a
    move-object/from16 v10, p4

    .line 112
    goto :goto_8

    .line 113
    :cond_b
    and-int/lit16 v10, v7, 0x6000

    .line 115
    if-nez v10, :cond_a

    .line 117
    move-object/from16 v10, p4

    .line 119
    invoke-interface {v5, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 122
    move-result v11

    .line 123
    if-eqz v11, :cond_c

    .line 125
    const/16 v11, 0x4000

    .line 127
    goto :goto_7

    .line 128
    :cond_c
    const/16 v11, 0x2000

    .line 130
    :goto_7
    or-int/2addr v1, v11

    .line 131
    :goto_8
    const/high16 v11, 0x30000

    .line 133
    and-int/2addr v11, v7

    .line 134
    if-nez v11, :cond_f

    .line 136
    and-int/lit8 v11, p8, 0x20

    .line 138
    if-nez v11, :cond_d

    .line 140
    move-object/from16 v11, p5

    .line 142
    invoke-interface {v5, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 145
    move-result v12

    .line 146
    if-eqz v12, :cond_e

    .line 148
    const/high16 v12, 0x20000

    .line 150
    goto :goto_9

    .line 151
    :cond_d
    move-object/from16 v11, p5

    .line 153
    :cond_e
    const/high16 v12, 0x10000

    .line 155
    :goto_9
    or-int/2addr v1, v12

    .line 156
    goto :goto_a

    .line 157
    :cond_f
    move-object/from16 v11, p5

    .line 159
    :goto_a
    const v12, 0x12493

    .line 162
    and-int/2addr v12, v1

    .line 163
    const v13, 0x12492

    .line 166
    const/4 v14, 0x1

    .line 167
    if-eq v12, v13, :cond_10

    .line 169
    move v12, v14

    .line 170
    goto :goto_b

    .line 171
    :cond_10
    const/4 v12, 0x0

    .line 172
    :goto_b
    and-int/lit8 v13, v1, 0x1

    .line 174
    invoke-interface {v5, v12, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 177
    move-result v12

    .line 178
    if-eqz v12, :cond_1c

    .line 180
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->u0()V

    .line 183
    and-int/lit8 v12, v7, 0x1

    .line 185
    const v22, -0x70001

    .line 188
    if-eqz v12, :cond_13

    .line 190
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->H()Z

    .line 193
    move-result v12

    .line 194
    if-eqz v12, :cond_11

    .line 196
    goto :goto_c

    .line 197
    :cond_11
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    .line 200
    and-int/lit8 v3, p8, 0x20

    .line 202
    if-eqz v3, :cond_12

    .line 204
    and-int v1, v1, v22

    .line 206
    :cond_12
    move v9, v1

    .line 207
    move-object/from16 v19, v5

    .line 209
    move v1, v8

    .line 210
    move-object v2, v10

    .line 211
    move-object v8, v4

    .line 212
    goto :goto_11

    .line 213
    :cond_13
    :goto_c
    if-eqz v3, :cond_14

    .line 215
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 217
    goto :goto_d

    .line 218
    :cond_14
    move-object v3, v4

    .line 219
    :goto_d
    if-eqz v6, :cond_15

    .line 221
    move v4, v14

    .line 222
    goto :goto_e

    .line 223
    :cond_15
    move v4, v8

    .line 224
    :goto_e
    if-eqz v9, :cond_16

    .line 226
    const/4 v6, 0x0

    .line 227
    goto :goto_f

    .line 228
    :cond_16
    move-object v6, v10

    .line 229
    :goto_f
    and-int/lit8 v8, p8, 0x20

    .line 231
    if-eqz v8, :cond_17

    .line 233
    sget-object v8, Landroidx/compose/material/e5;->a:Landroidx/compose/material/e5;

    .line 235
    const-wide/16 v15, 0x0

    .line 237
    const-wide/16 v17, 0x0

    .line 239
    const-wide/16 v9, 0x0

    .line 241
    const-wide/16 v11, 0x0

    .line 243
    const-wide/16 v13, 0x0

    .line 245
    const/high16 v20, 0x30000

    .line 247
    const/16 v21, 0x1f

    .line 249
    move-object/from16 v19, v5

    .line 251
    invoke-virtual/range {v8 .. v21}, Landroidx/compose/material/e5;->a(JJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material/d5;

    .line 254
    move-result-object v5

    .line 255
    and-int v1, v1, v22

    .line 257
    move v9, v1

    .line 258
    move-object v8, v3

    .line 259
    move v1, v4

    .line 260
    move-object v11, v5

    .line 261
    :goto_10
    move-object v2, v6

    .line 262
    goto :goto_11

    .line 263
    :cond_17
    move-object/from16 v19, v5

    .line 265
    move v9, v1

    .line 266
    move-object v8, v3

    .line 267
    move v1, v4

    .line 268
    goto :goto_10

    .line 269
    :goto_11
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->i0()V

    .line 272
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 275
    move-result v3

    .line 276
    if-eqz v3, :cond_18

    .line 278
    const/4 v3, -0x1

    .line 279
    const-string v4, "androidx.compose.material.TriStateCheckbox (Checkbox.kt:138)"

    .line 281
    invoke-static {v0, v9, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 284
    :cond_18
    if-eqz p1, :cond_19

    .line 286
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 288
    sget-object v3, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 290
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 293
    invoke-static {}, Landroidx/compose/ui/semantics/n;->c()I

    .line 296
    move-result v3

    .line 297
    sget v13, Landroidx/compose/material/m5;->d:F

    .line 299
    const/4 v12, 0x0

    .line 300
    const-wide/16 v14, 0x0

    .line 302
    const/16 v16, 0x4

    .line 304
    const/16 v17, 0x0

    .line 306
    invoke-static/range {v12 .. v17}, Landroidx/compose/material/jh;->h(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 309
    move-result-object v4

    .line 310
    invoke-static {v3}, Landroidx/compose/ui/semantics/n;->j(I)Landroidx/compose/ui/semantics/n;

    .line 313
    move-result-object v5

    .line 314
    move-object/from16 v6, p1

    .line 316
    move-object v3, v4

    .line 317
    move v4, v1

    .line 318
    move-object/from16 v1, p0

    .line 320
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/selection/j;->j(Landroidx/compose/ui/g0;Lx0/a;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 323
    move-result-object v0

    .line 324
    move-object v10, v2

    .line 325
    move v1, v4

    .line 326
    goto :goto_12

    .line 327
    :cond_19
    move-object v10, v2

    .line 328
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 330
    :goto_12
    if-eqz p1, :cond_1a

    .line 332
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 334
    invoke-static {v2}, Landroidx/compose/material/ec;->h(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 337
    move-result-object v2

    .line 338
    goto :goto_13

    .line 339
    :cond_1a
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 341
    :goto_13
    invoke-interface {v8, v2}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 344
    move-result-object v2

    .line 345
    invoke-interface {v2, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 348
    move-result-object v0

    .line 349
    sget v2, Landroidx/compose/material/m5;->e:F

    .line 351
    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/d8;->s(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 354
    move-result-object v3

    .line 355
    shr-int/lit8 v0, v9, 0x9

    .line 357
    and-int/lit8 v0, v0, 0xe

    .line 359
    shl-int/lit8 v2, v9, 0x3

    .line 361
    and-int/lit8 v2, v2, 0x70

    .line 363
    or-int/2addr v0, v2

    .line 364
    shr-int/lit8 v2, v9, 0x6

    .line 366
    and-int/lit16 v2, v2, 0x1c00

    .line 368
    or-int v6, v0, v2

    .line 370
    move-object/from16 v2, p0

    .line 372
    move-object v4, v11

    .line 373
    move-object/from16 v5, v19

    .line 375
    invoke-static/range {v1 .. v6}, Landroidx/compose/material/m5;->k(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;I)V

    .line 378
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 381
    move-result v0

    .line 382
    if-eqz v0, :cond_1b

    .line 384
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 387
    :cond_1b
    move-object v6, v4

    .line 388
    move-object v3, v8

    .line 389
    move v4, v1

    .line 390
    :goto_14
    move-object v5, v10

    .line 391
    goto :goto_15

    .line 392
    :cond_1c
    move-object/from16 v19, v5

    .line 394
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->E()V

    .line 397
    move-object v3, v4

    .line 398
    move v4, v8

    .line 399
    move-object v6, v11

    .line 400
    goto :goto_14

    .line 401
    :goto_15
    invoke-interface/range {v19 .. v19}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 404
    move-result-object v9

    .line 405
    if-eqz v9, :cond_1d

    .line 407
    new-instance v0, Landroidx/compose/material/j5;

    .line 409
    move-object/from16 v1, p0

    .line 411
    move-object/from16 v2, p1

    .line 413
    move/from16 v8, p8

    .line 415
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material/j5;-><init>(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;II)V

    .line 418
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 420
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 423
    :cond_1d
    return-void
.end method

.method private static final v(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move/from16 v9, p7

    .line 15
    move-object/from16 v7, p8

    .line 17
    invoke-static/range {v1 .. v9}, Landroidx/compose/material/m5;->u(Lx0/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/d5;Landroidx/compose/runtime/h0;II)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final w(Landroidx/compose/ui/graphics/drawscope/f;JJFF)V
    .locals 38

    .prologue
    .line 1
    const/high16 v0, 0x40000000    # 2.0f

    .line 3
    div-float v0, p6, v0

    .line 5
    new-instance v10, Landroidx/compose/ui/graphics/drawscope/n;

    .line 7
    const/16 v7, 0x1e

    .line 9
    const/4 v8, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v6, 0x0

    .line 14
    move/from16 v2, p6

    .line 16
    move-object v1, v10

    .line 17
    invoke-direct/range {v1 .. v8}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 20
    invoke-interface/range {p0 .. p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 23
    move-result-wide v1

    .line 24
    const/16 v3, 0x20

    .line 26
    shr-long/2addr v1, v3

    .line 27
    long-to-int v1, v1

    .line 28
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 31
    move-result v1

    .line 32
    invoke-static/range {p1 .. p4}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 35
    move-result v2

    .line 36
    const-wide v4, 0xffffffffL

    .line 41
    if-eqz v2, :cond_0

    .line 43
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 46
    move-result v0

    .line 47
    int-to-long v6, v0

    .line 48
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 51
    move-result v0

    .line 52
    int-to-long v0, v0

    .line 53
    shl-long/2addr v6, v3

    .line 54
    and-long/2addr v0, v4

    .line 55
    or-long v13, v6, v0

    .line 57
    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 60
    move-result v0

    .line 61
    int-to-long v0, v0

    .line 62
    invoke-static/range {p5 .. p5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 65
    move-result v2

    .line 66
    int-to-long v6, v2

    .line 67
    shl-long/2addr v0, v3

    .line 68
    and-long v2, v6, v4

    .line 70
    or-long v15, v0, v2

    .line 72
    sget-object v17, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 74
    const/16 v21, 0xe2

    .line 76
    const/16 v22, 0x0

    .line 78
    const-wide/16 v11, 0x0

    .line 80
    const/16 v18, 0x0

    .line 82
    const/16 v19, 0x0

    .line 84
    const/16 v20, 0x0

    .line 86
    move-object/from16 v8, p0

    .line 88
    move-wide/from16 v9, p1

    .line 90
    invoke-static/range {v8 .. v22}, Landroidx/compose/ui/graphics/drawscope/f;->hb(Landroidx/compose/ui/graphics/drawscope/f;JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 93
    return-void

    .line 94
    :cond_0
    invoke-static/range {p6 .. p6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 97
    move-result v2

    .line 98
    int-to-long v6, v2

    .line 99
    invoke-static/range {p6 .. p6}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 102
    move-result v2

    .line 103
    int-to-long v8, v2

    .line 104
    shl-long/2addr v6, v3

    .line 105
    and-long/2addr v8, v4

    .line 106
    or-long v26, v6, v8

    .line 108
    const/4 v2, 0x2

    .line 109
    int-to-float v2, v2

    .line 110
    mul-float v2, v2, p6

    .line 112
    sub-float v2, v1, v2

    .line 114
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 117
    move-result v6

    .line 118
    int-to-long v6, v6

    .line 119
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 122
    move-result v2

    .line 123
    int-to-long v8, v2

    .line 124
    shl-long/2addr v6, v3

    .line 125
    and-long/2addr v8, v4

    .line 126
    or-long v28, v6, v8

    .line 128
    const/4 v2, 0x0

    .line 129
    sub-float v6, p5, p6

    .line 131
    invoke-static {v2, v6}, Ljava/lang/Math;->max(FF)F

    .line 134
    move-result v2

    .line 135
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 138
    move-result v6

    .line 139
    int-to-long v6, v6

    .line 140
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 143
    move-result v2

    .line 144
    int-to-long v8, v2

    .line 145
    shl-long/2addr v6, v3

    .line 146
    and-long/2addr v8, v4

    .line 147
    or-long v30, v6, v8

    .line 149
    sget-object v32, Landroidx/compose/ui/graphics/drawscope/m;->b:Landroidx/compose/ui/graphics/drawscope/m;

    .line 151
    const/16 v36, 0xe0

    .line 153
    const/16 v37, 0x0

    .line 155
    const/16 v33, 0x0

    .line 157
    const/16 v34, 0x0

    .line 159
    const/16 v35, 0x0

    .line 161
    move-object/from16 v23, p0

    .line 163
    move-wide/from16 v24, p1

    .line 165
    invoke-static/range {v23 .. v37}, Landroidx/compose/ui/graphics/drawscope/f;->hb(Landroidx/compose/ui/graphics/drawscope/f;JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 168
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 171
    move-result v2

    .line 172
    int-to-long v6, v2

    .line 173
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 176
    move-result v2

    .line 177
    int-to-long v8, v2

    .line 178
    shl-long/2addr v6, v3

    .line 179
    and-long/2addr v8, v4

    .line 180
    or-long/2addr v6, v8

    .line 181
    sub-float v1, v1, p6

    .line 183
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 186
    move-result v2

    .line 187
    int-to-long v8, v2

    .line 188
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 191
    move-result v1

    .line 192
    int-to-long v1, v1

    .line 193
    shl-long/2addr v8, v3

    .line 194
    and-long/2addr v1, v4

    .line 195
    or-long/2addr v1, v8

    .line 196
    sub-float v0, p5, v0

    .line 198
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 201
    move-result v8

    .line 202
    int-to-long v8, v8

    .line 203
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 206
    move-result v0

    .line 207
    int-to-long v11, v0

    .line 208
    shl-long/2addr v8, v3

    .line 209
    and-long v3, v11, v4

    .line 211
    or-long/2addr v8, v3

    .line 212
    const/16 v14, 0xe0

    .line 214
    const/4 v15, 0x0

    .line 215
    const/4 v11, 0x0

    .line 216
    const/4 v12, 0x0

    .line 217
    const/4 v13, 0x0

    .line 218
    move-wide v4, v6

    .line 219
    move-wide v6, v1

    .line 220
    move-object/from16 v1, p0

    .line 222
    move-wide/from16 v2, p3

    .line 224
    invoke-static/range {v1 .. v15}, Landroidx/compose/ui/graphics/drawscope/f;->hb(Landroidx/compose/ui/graphics/drawscope/f;JJJJLandroidx/compose/ui/graphics/drawscope/i;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 227
    return-void
.end method

.method private static final x(Landroidx/compose/ui/graphics/drawscope/f;JFFFLandroidx/compose/material/c5;)V
    .locals 10

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/drawscope/n;

    .line 3
    sget-object v1, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->c()I

    .line 11
    move-result v3

    .line 12
    const/16 v6, 0x1a

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v4, 0x0

    .line 17
    const/4 v5, 0x0

    .line 18
    move v1, p5

    .line 19
    invoke-direct/range {v0 .. v7}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 22
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 25
    move-result-wide v1

    .line 26
    const/16 p5, 0x20

    .line 28
    shr-long/2addr v1, p5

    .line 29
    long-to-int p5, v1

    .line 30
    invoke-static {p5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 33
    move-result p5

    .line 34
    const v1, 0x3ecccccd    # 0.4f

    .line 37
    const/high16 v2, 0x3f000000    # 0.5f

    .line 39
    invoke-static {v1, v2, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 42
    move-result v1

    .line 43
    const v3, 0x3f333333    # 0.7f

    .line 46
    invoke-static {v3, v2, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 49
    move-result v3

    .line 50
    invoke-static {v2, v2, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 53
    move-result v4

    .line 54
    const v5, 0x3e99999a    # 0.3f

    .line 57
    invoke-static {v5, v2, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 60
    move-result p4

    .line 61
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material/c5;->a()Landroidx/compose/ui/graphics/d4;

    .line 64
    move-result-object v2

    .line 65
    invoke-interface {v2}, Landroidx/compose/ui/graphics/d4;->reset()V

    .line 68
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material/c5;->a()Landroidx/compose/ui/graphics/d4;

    .line 71
    move-result-object v2

    .line 72
    const v5, 0x3e4ccccd    # 0.2f

    .line 75
    mul-float/2addr v5, p5

    .line 76
    mul-float/2addr v4, p5

    .line 77
    invoke-interface {v2, v5, v4}, Landroidx/compose/ui/graphics/d4;->E(FF)V

    .line 80
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material/c5;->a()Landroidx/compose/ui/graphics/d4;

    .line 83
    move-result-object v2

    .line 84
    mul-float/2addr v1, p5

    .line 85
    mul-float/2addr v3, p5

    .line 86
    invoke-interface {v2, v1, v3}, Landroidx/compose/ui/graphics/d4;->I(FF)V

    .line 89
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material/c5;->a()Landroidx/compose/ui/graphics/d4;

    .line 92
    move-result-object v1

    .line 93
    const v2, 0x3f4ccccd    # 0.8f

    .line 96
    mul-float/2addr v2, p5

    .line 97
    mul-float/2addr p5, p4

    .line 98
    invoke-interface {v1, v2, p5}, Landroidx/compose/ui/graphics/d4;->I(FF)V

    .line 101
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material/c5;->b()Landroidx/compose/ui/graphics/l4;

    .line 104
    move-result-object p4

    .line 105
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material/c5;->a()Landroidx/compose/ui/graphics/d4;

    .line 108
    move-result-object p5

    .line 109
    const/4 v1, 0x0

    .line 110
    invoke-interface {p4, p5, v1}, Landroidx/compose/ui/graphics/l4;->d(Landroidx/compose/ui/graphics/d4;Z)V

    .line 113
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material/c5;->c()Landroidx/compose/ui/graphics/d4;

    .line 116
    move-result-object p4

    .line 117
    invoke-interface {p4}, Landroidx/compose/ui/graphics/d4;->reset()V

    .line 120
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material/c5;->b()Landroidx/compose/ui/graphics/l4;

    .line 123
    move-result-object p4

    .line 124
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material/c5;->b()Landroidx/compose/ui/graphics/l4;

    .line 127
    move-result-object p5

    .line 128
    invoke-interface {p5}, Landroidx/compose/ui/graphics/l4;->getLength()F

    .line 131
    move-result p5

    .line 132
    mul-float/2addr p5, p3

    .line 133
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material/c5;->c()Landroidx/compose/ui/graphics/d4;

    .line 136
    move-result-object p3

    .line 137
    const/4 v1, 0x1

    .line 138
    const/4 v2, 0x0

    .line 139
    invoke-interface {p4, v2, p5, p3, v1}, Landroidx/compose/ui/graphics/l4;->b(FFLandroidx/compose/ui/graphics/d4;Z)Z

    .line 142
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material/c5;->c()Landroidx/compose/ui/graphics/d4;

    .line 145
    move-result-object v1

    .line 146
    const/16 v8, 0x34

    .line 148
    const/4 v9, 0x0

    .line 149
    const/4 v4, 0x0

    .line 150
    const/4 v6, 0x0

    .line 151
    const/4 v7, 0x0

    .line 152
    move-wide v2, p1

    .line 153
    move-object v5, v0

    .line 154
    move-object v0, p0

    .line 155
    invoke-static/range {v0 .. v9}, Landroidx/compose/ui/graphics/drawscope/f;->m2(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 158
    return-void
.end method
