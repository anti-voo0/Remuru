.class public final Landroidx/compose/material/internal/n;
.super Ljava/lang/Object;
.source "ExposedDropdownMenuPopup.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nExposedDropdownMenuPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,460:1\n175#1,2:585\n201#1:623\n75#2:461\n75#2:462\n75#2:463\n75#2:464\n1047#3,6:465\n1047#3,6:471\n1047#3,6:477\n1047#3,6:483\n1047#3,6:489\n1047#3,6:495\n1047#3,6:501\n1047#3,6:537\n1047#3,6:573\n1047#3,6:579\n1047#3,6:587\n79#4,6:507\n86#4,3:522\n89#4,2:531\n93#4:536\n79#4,6:543\n86#4,3:558\n89#4,2:567\n93#4:572\n79#4,6:593\n86#4,3:608\n89#4,2:617\n93#4:622\n347#5,9:513\n356#5,3:533\n347#5,9:549\n356#5,3:569\n347#5,9:599\n356#5,3:619\n4206#6,6:525\n4206#6,6:561\n4206#6,6:611\n68#7,5:624\n68#7,5:629\n65#8:634\n69#8:637\n60#9:635\n70#9:638\n80#9:640\n22#10:636\n32#11:639\n85#12:641\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt\n*L\n100#1:585,2\n100#1:623\n82#1:461\n83#1:462\n84#1:463\n85#1:464\n88#1:465,6\n89#1:471,6\n115#1:477,6\n129#1:483,6\n137#1:489,6\n149#1:495,6\n160#1:501,6\n176#1:537,6\n101#1:573,6\n103#1:579,6\n100#1:587,6\n146#1:507,6\n146#1:522,3\n146#1:531,2\n146#1:536\n176#1:543,6\n176#1:558,3\n176#1:567,2\n176#1:572\n100#1:593,6\n100#1:608,3\n100#1:617,2\n100#1:622\n146#1:513,9\n146#1:533,3\n176#1:549,9\n176#1:569,3\n100#1:599,9\n100#1:619,3\n146#1:525,6\n176#1:561,6\n100#1:611,6\n122#1:624,5\n140#1:629,5\n154#1:634\n154#1:637\n154#1:635\n154#1:638\n154#1:640\n154#1:636\n154#1:639\n87#1:641\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0007\u001a<\u0010\u0007\u001a\u00020\u00012\u0010\u0008\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u0005H\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a-\u0010\u000b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0013\u0008\u0008\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u0005H\u0083\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\" \u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0015\u00b2\u0006\u0017\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u00058\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
        "Landroidx/compose/ui/window/v;",
        "popupPositionProvider",
        "Landroidx/compose/runtime/q;",
        "content",
        "k",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "w",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/runtime/g6;",
        "",
        "a",
        "Landroidx/compose/runtime/g6;",
        "x",
        "()Landroidx/compose/runtime/g6;",
        "LocalPopupTestTag",
        "currentContent",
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
        "SMAP\nExposedDropdownMenuPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,460:1\n175#1,2:585\n201#1:623\n75#2:461\n75#2:462\n75#2:463\n75#2:464\n1047#3,6:465\n1047#3,6:471\n1047#3,6:477\n1047#3,6:483\n1047#3,6:489\n1047#3,6:495\n1047#3,6:501\n1047#3,6:537\n1047#3,6:573\n1047#3,6:579\n1047#3,6:587\n79#4,6:507\n86#4,3:522\n89#4,2:531\n93#4:536\n79#4,6:543\n86#4,3:558\n89#4,2:567\n93#4:572\n79#4,6:593\n86#4,3:608\n89#4,2:617\n93#4:622\n347#5,9:513\n356#5,3:533\n347#5,9:549\n356#5,3:569\n347#5,9:599\n356#5,3:619\n4206#6,6:525\n4206#6,6:561\n4206#6,6:611\n68#7,5:624\n68#7,5:629\n65#8:634\n69#8:637\n60#9:635\n70#9:638\n80#9:640\n22#10:636\n32#11:639\n85#12:641\n*S KotlinDebug\n*F\n+ 1 ExposedDropdownMenuPopup.android.kt\nandroidx/compose/material/internal/ExposedDropdownMenuPopup_androidKt\n*L\n100#1:585,2\n100#1:623\n82#1:461\n83#1:462\n84#1:463\n85#1:464\n88#1:465,6\n89#1:471,6\n115#1:477,6\n129#1:483,6\n137#1:489,6\n149#1:495,6\n160#1:501,6\n176#1:537,6\n101#1:573,6\n103#1:579,6\n100#1:587,6\n146#1:507,6\n146#1:522,3\n146#1:531,2\n146#1:536\n176#1:543,6\n176#1:558,3\n176#1:567,2\n176#1:572\n100#1:593,6\n100#1:608,3\n100#1:617,2\n100#1:622\n146#1:513,9\n146#1:533,3\n176#1:549,9\n176#1:569,3\n100#1:599,9\n100#1:619,3\n146#1:525,6\n176#1:561,6\n100#1:611,6\n122#1:624,5\n140#1:629,5\n154#1:634\n154#1:637\n154#1:635\n154#1:638\n154#1:640\n154#1:636\n154#1:639\n87#1:641\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/internal/l;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v2, v0, v1, v2}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Landroidx/compose/material/internal/n;->a:Landroidx/compose/runtime/g6;

    .line 14
    return-void
.end method

.method public static synthetic a()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "DEFAULT_TEST_TAG"

    .line 3
    return-object v0
.end method

.method public static b()Ljava/util/UUID;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static c(Landroidx/compose/material/internal/v;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material/internal/v;->i0(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/material/internal/v;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material/internal/n;->q(Landroidx/compose/material/internal/v;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static e(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/semantics/h0;->q1(Landroidx/compose/ui/semantics/k0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/material/internal/v;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/internal/n;->t(Landroidx/compose/material/internal/v;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/material/internal/v;Landroidx/compose/ui/unit/v;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/internal/n;->p(Landroidx/compose/material/internal/v;Landroidx/compose/ui/unit/v;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/material/internal/v;Landroidx/compose/ui/window/v;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/internal/n;->s(Landroidx/compose/material/internal/v;Landroidx/compose/ui/window/v;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/material/internal/v;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/internal/n;->n(Landroidx/compose/material/internal/v;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material/internal/n;->u(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final k(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 18
    .param p0    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x186b
        key = 0x65a2f6bf
        startOffset = 0xc44
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/window/v;",
            "Lkotlin/jvm/functions/Function2<",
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
    move-object/from16 v2, p1

    .line 3
    move-object/from16 v7, p2

    .line 5
    move/from16 v8, p4

    .line 7
    const v0, 0x65a2f6bf

    .line 10
    move-object/from16 v1, p3

    .line 12
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v9

    .line 16
    and-int/lit8 v1, p5, 0x1

    .line 18
    if-eqz v1, :cond_0

    .line 20
    or-int/lit8 v3, v8, 0x6

    .line 22
    move v4, v3

    .line 23
    move-object/from16 v3, p0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    and-int/lit8 v3, v8, 0x6

    .line 28
    if-nez v3, :cond_2

    .line 30
    move-object/from16 v3, p0

    .line 32
    invoke-interface {v9, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_1

    .line 38
    const/4 v4, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v4, 0x2

    .line 41
    :goto_0
    or-int/2addr v4, v8

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move-object/from16 v3, p0

    .line 45
    move v4, v8

    .line 46
    :goto_1
    and-int/lit8 v5, v8, 0x30

    .line 48
    if-nez v5, :cond_4

    .line 50
    invoke-interface {v9, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 53
    move-result v5

    .line 54
    if-eqz v5, :cond_3

    .line 56
    const/16 v5, 0x20

    .line 58
    goto :goto_2

    .line 59
    :cond_3
    const/16 v5, 0x10

    .line 61
    :goto_2
    or-int/2addr v4, v5

    .line 62
    :cond_4
    and-int/lit16 v5, v8, 0x180

    .line 64
    if-nez v5, :cond_6

    .line 66
    invoke-interface {v9, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 69
    move-result v5

    .line 70
    if-eqz v5, :cond_5

    .line 72
    const/16 v5, 0x100

    .line 74
    goto :goto_3

    .line 75
    :cond_5
    const/16 v5, 0x80

    .line 77
    :goto_3
    or-int/2addr v4, v5

    .line 78
    :cond_6
    move v12, v4

    .line 79
    and-int/lit16 v4, v12, 0x93

    .line 81
    const/4 v13, 0x1

    .line 82
    const/16 v5, 0x92

    .line 84
    const/4 v14, 0x0

    .line 85
    if-eq v4, v5, :cond_7

    .line 87
    move v4, v13

    .line 88
    goto :goto_4

    .line 89
    :cond_7
    move v4, v14

    .line 90
    :goto_4
    and-int/lit8 v5, v12, 0x1

    .line 92
    invoke-interface {v9, v4, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 95
    move-result v4

    .line 96
    if-eqz v4, :cond_1d

    .line 98
    if-eqz v1, :cond_8

    .line 100
    const/4 v1, 0x0

    .line 101
    goto :goto_5

    .line 102
    :cond_8
    move-object v1, v3

    .line 103
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 106
    move-result v3

    .line 107
    if-eqz v3, :cond_9

    .line 109
    const/4 v3, -0x1

    .line 110
    const-string v4, "androidx.compose.material.internal.ExposedDropdownMenuPopup (ExposedDropdownMenuPopup.android.kt:80)"

    .line 112
    invoke-static {v0, v12, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 115
    :cond_9
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->i()Landroidx/compose/runtime/g6;

    .line 118
    move-result-object v0

    .line 119
    invoke-interface {v9, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 122
    move-result-object v0

    .line 123
    move-object v3, v0

    .line 124
    check-cast v3, Landroid/view/View;

    .line 126
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 129
    move-result-object v0

    .line 130
    invoke-interface {v9, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 133
    move-result-object v0

    .line 134
    move-object v4, v0

    .line 135
    check-cast v4, Landroidx/compose/ui/unit/e;

    .line 137
    sget-object v0, Landroidx/compose/material/internal/n;->a:Landroidx/compose/runtime/g6;

    .line 139
    invoke-interface {v9, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 142
    move-result-object v0

    .line 143
    check-cast v0, Ljava/lang/String;

    .line 145
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 148
    move-result-object v5

    .line 149
    invoke-interface {v9, v5}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 152
    move-result-object v5

    .line 153
    check-cast v5, Landroidx/compose/ui/unit/x;

    .line 155
    invoke-static {v9, v14}, Landroidx/compose/runtime/a0;->y(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/m0;

    .line 158
    move-result-object v6

    .line 159
    shr-int/lit8 v16, v12, 0x6

    .line 161
    const/16 p3, 0x0

    .line 163
    and-int/lit8 v15, v16, 0xe

    .line 165
    invoke-static {v7, v9, v15}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 168
    move-result-object v15

    .line 169
    new-array v11, v14, [Ljava/lang/Object;

    .line 171
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 174
    move-result-object v14

    .line 175
    sget-object v17, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 177
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 180
    move-result-object v10

    .line 181
    if-ne v14, v10, :cond_a

    .line 183
    new-instance v14, Landroidx/compose/material/internal/c;

    .line 185
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 188
    invoke-interface {v9, v14}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 191
    :cond_a
    check-cast v14, Lkotlin/jvm/functions/Function0;

    .line 193
    const/16 v10, 0x30

    .line 195
    invoke-static {v11, v14, v9, v10}, Landroidx/compose/runtime/saveable/j;->m([Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 198
    move-result-object v10

    .line 199
    check-cast v10, Ljava/util/UUID;

    .line 201
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 204
    move-result-object v11

    .line 205
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 208
    move-result-object v14

    .line 209
    if-ne v11, v14, :cond_b

    .line 211
    move-object v2, v0

    .line 212
    new-instance v0, Landroidx/compose/material/internal/v;

    .line 214
    move-object v11, v6

    .line 215
    move-object v6, v10

    .line 216
    move-object v10, v5

    .line 217
    move-object/from16 v5, p1

    .line 219
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material/internal/v;-><init>(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroid/view/View;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/window/v;Ljava/util/UUID;)V

    .line 222
    move-object v3, v2

    .line 223
    move-object v2, v5

    .line 224
    new-instance v4, Landroidx/compose/material/internal/d;

    .line 226
    invoke-direct {v4, v0, v15}, Landroidx/compose/material/internal/d;-><init>(Landroidx/compose/material/internal/v;Landroidx/compose/runtime/d9;)V

    .line 229
    new-instance v5, Landroidx/compose/runtime/internal/z;

    .line 231
    const v6, 0x700e3c54

    .line 234
    invoke-direct {v5, v6, v13, v4}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 237
    invoke-virtual {v0, v11, v5}, Landroidx/compose/material/internal/v;->Y(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V

    .line 240
    invoke-interface {v9, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 243
    move-object v11, v0

    .line 244
    goto :goto_6

    .line 245
    :cond_b
    move-object v3, v0

    .line 246
    move-object v10, v5

    .line 247
    :goto_6
    check-cast v11, Landroidx/compose/material/internal/v;

    .line 249
    invoke-interface {v9, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 252
    move-result v0

    .line 253
    and-int/lit8 v4, v12, 0xe

    .line 255
    const/4 v5, 0x4

    .line 256
    if-ne v4, v5, :cond_c

    .line 258
    move v5, v13

    .line 259
    goto :goto_7

    .line 260
    :cond_c
    const/4 v5, 0x0

    .line 261
    :goto_7
    or-int/2addr v0, v5

    .line 262
    invoke-interface {v9, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 265
    move-result v5

    .line 266
    or-int/2addr v0, v5

    .line 267
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 270
    move-result v5

    .line 271
    invoke-interface {v9, v5}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 274
    move-result v5

    .line 275
    or-int/2addr v0, v5

    .line 276
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 279
    move-result-object v5

    .line 280
    if-nez v0, :cond_d

    .line 282
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 285
    move-result-object v0

    .line 286
    if-ne v5, v0, :cond_e

    .line 288
    :cond_d
    new-instance v5, Landroidx/compose/material/internal/e;

    .line 290
    invoke-direct {v5, v11, v1, v3, v10}, Landroidx/compose/material/internal/e;-><init>(Landroidx/compose/material/internal/v;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V

    .line 293
    invoke-interface {v9, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 296
    :cond_e
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 298
    const/4 v0, 0x0

    .line 299
    invoke-static {v11, v5, v9, v0}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 302
    invoke-interface {v9, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 305
    move-result v0

    .line 306
    const/4 v5, 0x4

    .line 307
    if-ne v4, v5, :cond_f

    .line 309
    move v4, v13

    .line 310
    goto :goto_8

    .line 311
    :cond_f
    const/4 v4, 0x0

    .line 312
    :goto_8
    or-int/2addr v0, v4

    .line 313
    invoke-interface {v9, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 316
    move-result v4

    .line 317
    or-int/2addr v0, v4

    .line 318
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 321
    move-result v4

    .line 322
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 325
    move-result v4

    .line 326
    or-int/2addr v0, v4

    .line 327
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 330
    move-result-object v4

    .line 331
    if-nez v0, :cond_10

    .line 333
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 336
    move-result-object v0

    .line 337
    if-ne v4, v0, :cond_11

    .line 339
    :cond_10
    new-instance v4, Landroidx/compose/material/internal/f;

    .line 341
    invoke-direct {v4, v11, v1, v3, v10}, Landroidx/compose/material/internal/f;-><init>(Landroidx/compose/material/internal/v;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V

    .line 344
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 347
    :cond_11
    check-cast v4, Lkotlin/jvm/functions/Function0;

    .line 349
    const/4 v0, 0x0

    .line 350
    invoke-static {v4, v9, v0}, Landroidx/compose/runtime/y1;->m(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 353
    invoke-interface {v9, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 356
    move-result v0

    .line 357
    and-int/lit8 v3, v12, 0x70

    .line 359
    const/16 v4, 0x20

    .line 361
    if-ne v3, v4, :cond_12

    .line 363
    goto :goto_9

    .line 364
    :cond_12
    const/4 v13, 0x0

    .line 365
    :goto_9
    or-int/2addr v0, v13

    .line 366
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 369
    move-result-object v3

    .line 370
    if-nez v0, :cond_13

    .line 372
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 375
    move-result-object v0

    .line 376
    if-ne v3, v0, :cond_14

    .line 378
    :cond_13
    new-instance v3, Landroidx/compose/material/internal/g;

    .line 380
    invoke-direct {v3, v11, v2}, Landroidx/compose/material/internal/g;-><init>(Landroidx/compose/material/internal/v;Landroidx/compose/ui/window/v;)V

    .line 383
    invoke-interface {v9, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 386
    :cond_14
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 388
    shr-int/lit8 v0, v12, 0x3

    .line 390
    and-int/lit8 v0, v0, 0xe

    .line 392
    invoke-static {v2, v3, v9, v0}, Landroidx/compose/runtime/y1;->d(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 395
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 397
    invoke-interface {v9, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 400
    move-result v3

    .line 401
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 404
    move-result-object v4

    .line 405
    if-nez v3, :cond_15

    .line 407
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 410
    move-result-object v3

    .line 411
    if-ne v4, v3, :cond_16

    .line 413
    :cond_15
    new-instance v4, Landroidx/compose/material/internal/h;

    .line 415
    invoke-direct {v4, v11}, Landroidx/compose/material/internal/h;-><init>(Landroidx/compose/material/internal/v;)V

    .line 418
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 421
    :cond_16
    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 423
    invoke-static {v0, v4}, Landroidx/compose/ui/layout/x1;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 426
    move-result-object v0

    .line 427
    invoke-interface {v9, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 430
    move-result v3

    .line 431
    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    .line 434
    move-result v4

    .line 435
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 438
    move-result v4

    .line 439
    or-int/2addr v3, v4

    .line 440
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 443
    move-result-object v4

    .line 444
    if-nez v3, :cond_17

    .line 446
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 449
    move-result-object v3

    .line 450
    if-ne v4, v3, :cond_18

    .line 452
    :cond_17
    new-instance v4, Landroidx/compose/material/internal/n$a;

    .line 454
    invoke-direct {v4, v11, v10}, Landroidx/compose/material/internal/n$a;-><init>(Landroidx/compose/material/internal/v;Landroidx/compose/ui/unit/x;)V

    .line 457
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 460
    :cond_18
    check-cast v4, Landroidx/compose/ui/layout/f1;

    .line 462
    const/4 v3, 0x0

    .line 463
    invoke-static {v9, v3}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 466
    move-result v3

    .line 467
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 470
    move-result-object v5

    .line 471
    invoke-static {v9, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 474
    move-result-object v0

    .line 475
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 477
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 480
    move-result-object v10

    .line 481
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 484
    move-result-object v11

    .line 485
    if-eqz v11, :cond_1c

    .line 487
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->A()V

    .line 490
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->Y()Z

    .line 493
    move-result v11

    .line 494
    if-eqz v11, :cond_19

    .line 496
    invoke-interface {v9, v10}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 499
    goto :goto_a

    .line 500
    :cond_19
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->v()V

    .line 503
    :goto_a
    invoke-static {v6, v9, v4, v9, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 506
    move-result-object v4

    .line 507
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->Y()Z

    .line 510
    move-result v5

    .line 511
    if-nez v5, :cond_1a

    .line 513
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 516
    move-result-object v5

    .line 517
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 520
    move-result-object v10

    .line 521
    invoke-static {v5, v10}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 524
    move-result v5

    .line 525
    if-nez v5, :cond_1b

    .line 527
    :cond_1a
    invoke-static {v3, v9, v3, v4}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 530
    :cond_1b
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 533
    move-result-object v3

    .line 534
    invoke-static {v9, v0, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 537
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->y()V

    .line 540
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 543
    move-result v0

    .line 544
    if-eqz v0, :cond_1e

    .line 546
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 549
    goto :goto_b

    .line 550
    :cond_1c
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 553
    throw p3

    .line 554
    :cond_1d
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->E()V

    .line 557
    move-object v1, v3

    .line 558
    :cond_1e
    :goto_b
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 561
    move-result-object v6

    .line 562
    if-eqz v6, :cond_1f

    .line 564
    new-instance v0, Landroidx/compose/material/internal/i;

    .line 566
    move/from16 v5, p5

    .line 568
    move-object v3, v7

    .line 569
    move v4, v8

    .line 570
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/internal/i;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;II)V

    .line 573
    check-cast v6, Landroidx/compose/runtime/m6;

    .line 575
    invoke-virtual {v6, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 578
    :cond_1f
    return-void
.end method

.method private static final l(Landroidx/compose/runtime/d9;)Lkotlin/jvm/functions/Function2;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;>;)",
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lkotlin/jvm/functions/Function2;

    .line 7
    return-object p0
.end method

.method private static final m()Ljava/util/UUID;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final n(Landroidx/compose/material/internal/v;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x11f9
        key = 0x700e3c54
        startOffset = 0xfc1
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p3, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    move v0, v2

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v3

    .line 11
    :goto_0
    and-int/lit8 v1, p3, 0x1

    .line 13
    invoke-interface {p2, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_b

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.material.internal.ExposedDropdownMenuPopup.<anonymous>.<anonymous>.<anonymous> (ExposedDropdownMenuPopup.android.kt:99)"

    .line 27
    const v1, 0x700e3c54

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p3, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-object p3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 36
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 42
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 45
    move-result-object v4

    .line 46
    if-ne v0, v4, :cond_2

    .line 48
    new-instance v0, Landroidx/compose/material/internal/j;

    .line 50
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 53
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 56
    :cond_2
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 58
    const/4 v4, 0x0

    .line 59
    invoke-static {p3, v3, v0, v2, v4}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 62
    move-result-object p3

    .line 63
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 66
    move-result v0

    .line 67
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 70
    move-result-object v2

    .line 71
    if-nez v0, :cond_3

    .line 73
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 76
    move-result-object v0

    .line 77
    if-ne v2, v0, :cond_4

    .line 79
    :cond_3
    new-instance v2, Landroidx/compose/material/internal/k;

    .line 81
    invoke-direct {v2, p0}, Landroidx/compose/material/internal/k;-><init>(Landroidx/compose/material/internal/v;)V

    .line 84
    invoke-interface {p2, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 87
    :cond_4
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 89
    invoke-static {p3, v2}, Landroidx/compose/ui/layout/h2;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 92
    move-result-object p3

    .line 93
    invoke-virtual {p0}, Landroidx/compose/material/internal/v;->R()Z

    .line 96
    move-result p0

    .line 97
    if-eqz p0, :cond_5

    .line 99
    const/high16 p0, 0x3f800000    # 1.0f

    .line 101
    goto :goto_1

    .line 102
    :cond_5
    const/4 p0, 0x0

    .line 103
    :goto_1
    invoke-static {p3, p0}, Landroidx/compose/ui/draw/a;->a(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 106
    move-result-object p0

    .line 107
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Lkotlin/jvm/functions/Function2;

    .line 113
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 116
    move-result-object p3

    .line 117
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 120
    move-result-object v0

    .line 121
    if-ne p3, v0, :cond_6

    .line 123
    sget-object p3, Landroidx/compose/material/internal/n$d;->a:Landroidx/compose/material/internal/n$d;

    .line 125
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 128
    :cond_6
    check-cast p3, Landroidx/compose/ui/layout/f1;

    .line 130
    invoke-static {p2, v3}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 133
    move-result v0

    .line 134
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 137
    move-result-object v1

    .line 138
    invoke-static {p2, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 141
    move-result-object p0

    .line 142
    sget-object v2, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 144
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 147
    move-result-object v5

    .line 148
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 151
    move-result-object v6

    .line 152
    if-eqz v6, :cond_a

    .line 154
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->A()V

    .line 157
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 160
    move-result v4

    .line 161
    if-eqz v4, :cond_7

    .line 163
    invoke-interface {p2, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 166
    goto :goto_2

    .line 167
    :cond_7
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->v()V

    .line 170
    :goto_2
    invoke-static {v2, p2, p3, p2, v1}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 173
    move-result-object p3

    .line 174
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 177
    move-result v1

    .line 178
    if-nez v1, :cond_8

    .line 180
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 183
    move-result-object v1

    .line 184
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    move-result-object v4

    .line 188
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 191
    move-result v1

    .line 192
    if-nez v1, :cond_9

    .line 194
    :cond_8
    invoke-static {v0, p2, v0, p3}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 197
    :cond_9
    invoke-static {v2, p2, p0, v3}, Landroidx/compose/material/j;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;I)Ljava/lang/Integer;

    .line 200
    move-result-object p0

    .line 201
    invoke-static {p1, p2, p0}, Landroidx/compose/material/sb;->a(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;Ljava/lang/Integer;)Z

    .line 204
    move-result p0

    .line 205
    if-eqz p0, :cond_c

    .line 207
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 210
    goto :goto_3

    .line 211
    :cond_a
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 214
    throw v4

    .line 215
    :cond_b
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 218
    :cond_c
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 220
    return-object p0
.end method

.method private static final o(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/semantics/h0;->q1(Landroidx/compose/ui/semantics/k0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final p(Landroidx/compose/material/internal/v;Landroidx/compose/ui/unit/v;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/material/internal/v;->c0(Landroidx/compose/ui/unit/v;)V

    .line 4
    invoke-virtual {p0}, Landroidx/compose/material/internal/v;->j0()V

    .line 7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    return-object p0
.end method

.method private static final q(Landroidx/compose/material/internal/v;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material/internal/v;->f0()V

    .line 4
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material/internal/v;->i0(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V

    .line 7
    new-instance p1, Landroidx/compose/material/internal/n$b;

    .line 9
    invoke-direct {p1, p0}, Landroidx/compose/material/internal/n$b;-><init>(Landroidx/compose/material/internal/v;)V

    .line 12
    return-object p1
.end method

.method private static final r(Landroidx/compose/material/internal/v;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material/internal/v;->i0(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final s(Landroidx/compose/material/internal/v;Landroidx/compose/ui/window/v;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/material/internal/v;->d0(Landroidx/compose/ui/window/v;)V

    .line 4
    invoke-virtual {p0}, Landroidx/compose/material/internal/v;->j0()V

    .line 7
    new-instance p0, Landroidx/compose/material/internal/n$c;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-object p0
.end method

.method private static final t(Landroidx/compose/material/internal/v;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/layout/j0;->h0()Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    invoke-interface {p1}, Landroidx/compose/ui/layout/j0;->b()J

    .line 11
    move-result-wide v0

    .line 12
    invoke-static {p1}, Landroidx/compose/ui/layout/k0;->i(Landroidx/compose/ui/layout/j0;)J

    .line 15
    move-result-wide v2

    .line 16
    const/16 p1, 0x20

    .line 18
    shr-long v4, v2, p1

    .line 20
    long-to-int v4, v4

    .line 21
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    move-result v4

    .line 25
    invoke-static {v4}, Lkotlin/math/MathKt;->L0(F)I

    .line 28
    move-result v4

    .line 29
    const-wide v5, 0xffffffffL

    .line 34
    and-long/2addr v2, v5

    .line 35
    long-to-int v2, v2

    .line 36
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 39
    move-result v2

    .line 40
    invoke-static {v2}, Lkotlin/math/MathKt;->L0(F)I

    .line 43
    move-result v2

    .line 44
    int-to-long v3, v4

    .line 45
    shl-long/2addr v3, p1

    .line 46
    int-to-long v7, v2

    .line 47
    and-long/2addr v5, v7

    .line 48
    or-long v2, v3, v5

    .line 50
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/ui/unit/u;->b(JJ)Landroidx/compose/ui/unit/t;

    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p0, p1}, Landroidx/compose/material/internal/v;->a0(Landroidx/compose/ui/unit/t;)V

    .line 57
    invoke-virtual {p0}, Landroidx/compose/material/internal/v;->j0()V

    .line 60
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    return-object p0
.end method

.method private static final u(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v4

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/internal/n;->k(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method private static final v()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "DEFAULT_TEST_TAG"

    .line 3
    return-object v0
.end method

.method private static final w(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 6
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1e3a
        key = -0x2e8b8a44
        startOffset = 0x1a35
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
            "Lkotlin/jvm/functions/Function2<",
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
    .line 1
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 10
    move-result-object v1

    .line 11
    if-ne v0, v1, :cond_0

    .line 13
    sget-object v0, Landroidx/compose/material/internal/n$d;->a:Landroidx/compose/material/internal/n$d;

    .line 15
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 18
    :cond_0
    check-cast v0, Landroidx/compose/ui/layout/f1;

    .line 20
    shr-int/lit8 v1, p3, 0x3

    .line 22
    and-int/lit8 v1, v1, 0xe

    .line 24
    or-int/lit16 v1, v1, 0x180

    .line 26
    shl-int/lit8 p3, p3, 0x3

    .line 28
    and-int/lit8 p3, p3, 0x70

    .line 30
    or-int/2addr p3, v1

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-static {p2, v1}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 35
    move-result v1

    .line 36
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 39
    move-result-object v2

    .line 40
    invoke-static {p2, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 43
    move-result-object p0

    .line 44
    sget-object v3, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 46
    invoke-virtual {v3}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 49
    move-result-object v4

    .line 50
    shl-int/lit8 p3, p3, 0x6

    .line 52
    and-int/lit16 p3, p3, 0x380

    .line 54
    or-int/lit8 p3, p3, 0x6

    .line 56
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 59
    move-result-object v5

    .line 60
    if-eqz v5, :cond_4

    .line 62
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->A()V

    .line 65
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_1

    .line 71
    invoke-interface {p2, v4}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->v()V

    .line 78
    :goto_0
    invoke-static {v3, p2, v0, p2, v2}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 81
    move-result-object v0

    .line 82
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 85
    move-result v2

    .line 86
    if-nez v2, :cond_2

    .line 88
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 91
    move-result-object v2

    .line 92
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 95
    move-result-object v4

    .line 96
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    move-result v2

    .line 100
    if-nez v2, :cond_3

    .line 102
    :cond_2
    invoke-static {v1, p2, v1, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 105
    :cond_3
    invoke-virtual {v3}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 108
    move-result-object v0

    .line 109
    invoke-static {p2, p0, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 112
    shr-int/lit8 p0, p3, 0x6

    .line 114
    and-int/lit8 p0, p0, 0xe

    .line 116
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    move-result-object p0

    .line 120
    invoke-interface {p1, p2, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->y()V

    .line 126
    return-void

    .line 127
    :cond_4
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 130
    const/4 p0, 0x0

    .line 131
    throw p0
.end method

.method public static final x()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/internal/n;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method
