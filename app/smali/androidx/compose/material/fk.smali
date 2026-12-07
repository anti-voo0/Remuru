.class public final Landroidx/compose/material/fk;
.super Ljava/lang/Object;
.source "SnackbarHost.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material/fk$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,362:1\n75#2:363\n1047#3,6:364\n1047#3,6:370\n1047#3,6:442\n1047#3,6:448\n1047#3,6:454\n1047#3,6:460\n1047#3,6:466\n1047#3,6:472\n1047#3,6:478\n150#4,3:376\n34#4,6:379\n153#4:385\n197#4,2:386\n34#4,6:388\n199#4:394\n34#4,6:432\n70#5:395\n67#5,9:396\n77#5:441\n70#5:484\n67#5,9:485\n77#5:524\n79#6,6:405\n86#6,3:420\n89#6,2:429\n93#6:440\n79#6,6:494\n86#6,3:509\n89#6,2:518\n93#6:523\n347#7,9:411\n356#7:431\n357#7,2:438\n347#7,9:500\n356#7,3:520\n4206#8,6:423\n4206#8,6:512\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt\n*L\n158#1:363\n159#1:364,6\n247#1:370,6\n340#1:442,6\n342#1:448,6\n343#1:454,6\n352#1:460,6\n353#1:466,6\n276#1:472,6\n300#1:478,6\n251#1:376,3\n251#1:379,6\n251#1:385\n256#1:386,2\n256#1:388,6\n256#1:394\n318#1:432,6\n316#1:395\n316#1:396,9\n316#1:441\n294#1:484\n294#1:485,9\n294#1:524\n316#1:405,6\n316#1:420,3\n316#1:429,2\n316#1:440\n294#1:494,6\n294#1:509,3\n294#1:518,2\n294#1:523\n316#1:411,9\n316#1:431\n316#1:438,2\n294#1:500,9\n294#1:520,3\n316#1:423,6\n294#1:512,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a<\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0019\u0008\u0002\u0010\u0008\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0008\u0007H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001a%\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a<\u0010\u0015\u001a\u00020\u00062\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0008\u0007H\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a;\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001d2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u000c2\u000e\u0008\u0002\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u001bH\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a+\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001d2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u000cH\u0003\u00a2\u0006\u0004\u0008 \u0010!\"\u0014\u0010%\u001a\u00020\"8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008#\u0010$\"\u0014\u0010\'\u001a\u00020\"8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008&\u0010$\"\u0014\u0010)\u001a\u00020\"8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008(\u0010$*b\u0008\u0002\u0010,\"-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b\u00a2\u0006\u0002\u0008\u0007\u00a2\u0006\u000c\u0008*\u0012\u0008\u0008+\u0012\u0004\u0008\u0008(\u0014\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0008\u00072-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b\u00a2\u0006\u0002\u0008\u0007\u00a2\u0006\u000c\u0008*\u0012\u0008\u0008+\u0012\u0004\u0008\u0008(\u0014\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0008\u0007\u00a8\u0006-"
    }
    d2 = {
        "Landroidx/compose/material/gk;",
        "hostState",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Lkotlin/Function1;",
        "Landroidx/compose/material/tj;",
        "",
        "Landroidx/compose/runtime/q;",
        "snackbar",
        "r",
        "(Landroidx/compose/material/gk;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/material/vj;",
        "",
        "hasAction",
        "Landroidx/compose/ui/platform/c;",
        "accessibilityManager",
        "",
        "w",
        "(Landroidx/compose/material/vj;ZLandroidx/compose/ui/platform/c;)J",
        "current",
        "content",
        "j",
        "(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/animation/core/n;",
        "",
        "animation",
        "visible",
        "Lkotlin/Function0;",
        "onAnimationFinish",
        "Landroidx/compose/runtime/d9;",
        "t",
        "(Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;",
        "v",
        "(Landroidx/compose/animation/core/n;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "",
        "a",
        "I",
        "SnackbarFadeInMillis",
        "b",
        "SnackbarFadeOutMillis",
        "c",
        "SnackbarInBetweenDelayMillis",
        "Lkotlin/ParameterName;",
        "name",
        "FadeInFadeOutTransition",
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
        "SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,362:1\n75#2:363\n1047#3,6:364\n1047#3,6:370\n1047#3,6:442\n1047#3,6:448\n1047#3,6:454\n1047#3,6:460\n1047#3,6:466\n1047#3,6:472\n1047#3,6:478\n150#4,3:376\n34#4,6:379\n153#4:385\n197#4,2:386\n34#4,6:388\n199#4:394\n34#4,6:432\n70#5:395\n67#5,9:396\n77#5:441\n70#5:484\n67#5,9:485\n77#5:524\n79#6,6:405\n86#6,3:420\n89#6,2:429\n93#6:440\n79#6,6:494\n86#6,3:509\n89#6,2:518\n93#6:523\n347#7,9:411\n356#7:431\n357#7,2:438\n347#7,9:500\n356#7,3:520\n4206#8,6:423\n4206#8,6:512\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material/SnackbarHostKt\n*L\n158#1:363\n159#1:364,6\n247#1:370,6\n340#1:442,6\n342#1:448,6\n343#1:454,6\n352#1:460,6\n353#1:466,6\n276#1:472,6\n300#1:478,6\n251#1:376,3\n251#1:379,6\n251#1:385\n256#1:386,2\n256#1:388,6\n256#1:394\n318#1:432,6\n316#1:395\n316#1:396,9\n316#1:441\n294#1:484\n294#1:485,9\n294#1:524\n316#1:405,6\n316#1:420,3\n316#1:429,2\n316#1:440\n294#1:494,6\n294#1:509,3\n294#1:518,2\n294#1:523\n316#1:411,9\n316#1:431\n316#1:438,2\n294#1:500,9\n294#1:520,3\n316#1:423,6\n294#1:512,6\n*E\n"
    }
.end annotation


# static fields
.field private static final a:I = 0x96

.field private static final b:I = 0x4b

.field private static final c:I


# direct methods
.method public static synthetic a(Landroidx/compose/material/tj;Landroidx/compose/material/fb;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/fk;->m(Landroidx/compose/material/tj;Landroidx/compose/material/fb;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function3;Landroidx/compose/material/tj;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/fk;->p(Lkotlin/jvm/functions/Function3;Landroidx/compose/material/tj;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c(Landroidx/compose/material/tj;)Z
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/material/tj;->dismiss()V

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic d(ZLjava/lang/String;Landroidx/compose/material/tj;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/fk;->n(ZLjava/lang/String;Landroidx/compose/material/tj;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/material/tj;Landroidx/compose/material/gb;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material/fk;->l(Landroidx/compose/material/tj;Landroidx/compose/material/gb;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material/fk;->q(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static g()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method public static synthetic h(Landroidx/compose/material/gk;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material/fk;->s(Landroidx/compose/material/gk;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/material/tj;Landroidx/compose/material/tj;Ljava/util/List;Landroidx/compose/material/gb;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material/fk;->k(Landroidx/compose/material/tj;Landroidx/compose/material/tj;Ljava/util/List;Landroidx/compose/material/gb;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final j(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 19
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3083
        key = 0x50b985f0
        startOffset = 0x2417
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material/tj;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material/tj;",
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
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v6, p2

    .line 5
    move/from16 v7, p4

    .line 7
    const v0, 0x50b985f0

    .line 10
    move-object/from16 v2, p3

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v8

    .line 16
    and-int/lit8 v2, v7, 0x6

    .line 18
    if-nez v2, :cond_2

    .line 20
    and-int/lit8 v2, v7, 0x8

    .line 22
    if-nez v2, :cond_0

    .line 24
    invoke-interface {v8, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 27
    move-result v2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-interface {v8, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 32
    move-result v2

    .line 33
    :goto_0
    if-eqz v2, :cond_1

    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_1
    or-int/2addr v2, v7

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move v2, v7

    .line 41
    :goto_2
    and-int/lit8 v3, p5, 0x2

    .line 43
    if-eqz v3, :cond_4

    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 47
    :cond_3
    move-object/from16 v4, p1

    .line 49
    goto :goto_4

    .line 50
    :cond_4
    and-int/lit8 v4, v7, 0x30

    .line 52
    if-nez v4, :cond_3

    .line 54
    move-object/from16 v4, p1

    .line 56
    invoke-interface {v8, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_5

    .line 62
    const/16 v5, 0x20

    .line 64
    goto :goto_3

    .line 65
    :cond_5
    const/16 v5, 0x10

    .line 67
    :goto_3
    or-int/2addr v2, v5

    .line 68
    :goto_4
    and-int/lit16 v5, v7, 0x180

    .line 70
    if-nez v5, :cond_7

    .line 72
    invoke-interface {v8, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 75
    move-result v5

    .line 76
    if-eqz v5, :cond_6

    .line 78
    const/16 v5, 0x100

    .line 80
    goto :goto_5

    .line 81
    :cond_6
    const/16 v5, 0x80

    .line 83
    :goto_5
    or-int/2addr v2, v5

    .line 84
    :cond_7
    and-int/lit16 v5, v2, 0x93

    .line 86
    const/4 v9, 0x1

    .line 87
    const/16 v10, 0x92

    .line 89
    const/4 v11, 0x0

    .line 90
    if-eq v5, v10, :cond_8

    .line 92
    move v5, v9

    .line 93
    goto :goto_6

    .line 94
    :cond_8
    move v5, v11

    .line 95
    :goto_6
    and-int/lit8 v10, v2, 0x1

    .line 97
    invoke-interface {v8, v5, v10}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 100
    move-result v5

    .line 101
    if-eqz v5, :cond_16

    .line 103
    if-eqz v3, :cond_9

    .line 105
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 107
    move-object v10, v3

    .line 108
    goto :goto_7

    .line 109
    :cond_9
    move-object v10, v4

    .line 110
    :goto_7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 113
    move-result v3

    .line 114
    if-eqz v3, :cond_a

    .line 116
    const/4 v3, -0x1

    .line 117
    const-string v4, "androidx.compose.material.FadeInFadeOutWithScale (SnackbarHost.kt:245)"

    .line 119
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 122
    :cond_a
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 125
    move-result-object v0

    .line 126
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 128
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 131
    move-result-object v2

    .line 132
    if-ne v0, v2, :cond_b

    .line 134
    new-instance v0, Landroidx/compose/material/gb;

    .line 136
    invoke-direct {v0}, Landroidx/compose/material/gb;-><init>()V

    .line 139
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 142
    :cond_b
    move-object v4, v0

    .line 143
    check-cast v4, Landroidx/compose/material/gb;

    .line 145
    sget-object v0, Landroidx/compose/material/xk;->b:Landroidx/compose/material/xk$a;

    .line 147
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    invoke-static {}, Landroidx/compose/material/xk;->h()I

    .line 153
    move-result v0

    .line 154
    const/4 v12, 0x6

    .line 155
    invoke-static {v0, v8, v12}, Landroidx/compose/material/yk;->a(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 158
    move-result-object v5

    .line 159
    invoke-virtual {v4}, Landroidx/compose/material/gb;->a()Ljava/lang/Object;

    .line 162
    move-result-object v0

    .line 163
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 166
    move-result v0

    .line 167
    const/16 v13, 0x36

    .line 169
    if-nez v0, :cond_f

    .line 171
    const v0, 0x58f55df

    .line 174
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 177
    invoke-virtual {v4, v1}, Landroidx/compose/material/gb;->d(Ljava/lang/Object;)V

    .line 180
    invoke-virtual {v4}, Landroidx/compose/material/gb;->b()Ljava/util/List;

    .line 183
    move-result-object v0

    .line 184
    new-instance v2, Ljava/util/ArrayList;

    .line 186
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 189
    move-result v3

    .line 190
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 193
    move-object v3, v0

    .line 194
    check-cast v3, Ljava/util/Collection;

    .line 196
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 199
    move-result v3

    .line 200
    move v14, v11

    .line 201
    :goto_8
    if-ge v14, v3, :cond_c

    .line 203
    invoke-interface {v0, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 206
    move-result-object v15

    .line 207
    check-cast v15, Landroidx/compose/material/fb;

    .line 209
    invoke-virtual {v15}, Landroidx/compose/material/fb;->e()Ljava/lang/Object;

    .line 212
    move-result-object v15

    .line 213
    check-cast v15, Landroidx/compose/material/tj;

    .line 215
    invoke-virtual {v2, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 218
    add-int/lit8 v14, v14, 0x1

    .line 220
    goto :goto_8

    .line 221
    :cond_c
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->d6(Ljava/util/Collection;)Ljava/util/List;

    .line 224
    move-result-object v3

    .line 225
    move-object v0, v3

    .line 226
    check-cast v0, Ljava/util/ArrayList;

    .line 228
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 231
    move-result v2

    .line 232
    if-nez v2, :cond_d

    .line 234
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 237
    :cond_d
    invoke-virtual {v4}, Landroidx/compose/material/gb;->b()Ljava/util/List;

    .line 240
    move-result-object v0

    .line 241
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 244
    invoke-static {v3}, Landroidx/compose/ui/util/e;->f(Ljava/util/List;)Ljava/util/List;

    .line 247
    move-result-object v0

    .line 248
    invoke-virtual {v4}, Landroidx/compose/material/gb;->b()Ljava/util/List;

    .line 251
    move-result-object v2

    .line 252
    move-object v14, v2

    .line 253
    check-cast v14, Ljava/util/Collection;

    .line 255
    move-object v15, v0

    .line 256
    check-cast v15, Ljava/util/ArrayList;

    .line 258
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 261
    move-result v0

    .line 262
    move v2, v11

    .line 263
    :goto_9
    if-ge v2, v0, :cond_e

    .line 265
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 268
    move-result-object v16

    .line 269
    check-cast v16, Landroidx/compose/material/tj;

    .line 271
    move/from16 p1, v12

    .line 273
    new-instance v12, Landroidx/compose/material/fb;

    .line 275
    move/from16 v17, v0

    .line 277
    new-instance v0, Landroidx/compose/material/bk;

    .line 279
    move/from16 v18, v2

    .line 281
    move-object v2, v1

    .line 282
    move-object/from16 v1, v16

    .line 284
    move/from16 v16, v18

    .line 286
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/bk;-><init>(Landroidx/compose/material/tj;Landroidx/compose/material/tj;Ljava/util/List;Landroidx/compose/material/gb;Ljava/lang/String;)V

    .line 289
    const v2, -0x3d89679e

    .line 292
    invoke-static {v2, v9, v0, v8, v13}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 295
    move-result-object v0

    .line 296
    invoke-direct {v12, v1, v0}, Landroidx/compose/material/fb;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V

    .line 299
    invoke-interface {v14, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 302
    add-int/lit8 v2, v16, 0x1

    .line 304
    move-object/from16 v1, p0

    .line 306
    move/from16 v12, p1

    .line 308
    move/from16 v0, v17

    .line 310
    goto :goto_9

    .line 311
    :cond_e
    move/from16 p1, v12

    .line 313
    check-cast v14, Ljava/util/List;

    .line 315
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 318
    goto :goto_a

    .line 319
    :cond_f
    move/from16 p1, v12

    .line 321
    const v0, 0x5b707b2

    .line 324
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 327
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 330
    :goto_a
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 332
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 335
    move-result-object v0

    .line 336
    invoke-static {v0, v11}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 339
    move-result-object v0

    .line 340
    invoke-static {v8, v11}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 343
    move-result v1

    .line 344
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 347
    move-result-object v2

    .line 348
    invoke-static {v8, v10}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 351
    move-result-object v3

    .line 352
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 354
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 357
    move-result-object v12

    .line 358
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 361
    move-result-object v14

    .line 362
    if-eqz v14, :cond_15

    .line 364
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->A()V

    .line 367
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->Y()Z

    .line 370
    move-result v14

    .line 371
    if-eqz v14, :cond_10

    .line 373
    invoke-interface {v8, v12}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 376
    goto :goto_b

    .line 377
    :cond_10
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->v()V

    .line 380
    :goto_b
    invoke-static {v5, v8, v0, v8, v2}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 383
    move-result-object v0

    .line 384
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->Y()Z

    .line 387
    move-result v2

    .line 388
    if-nez v2, :cond_11

    .line 390
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 393
    move-result-object v2

    .line 394
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 397
    move-result-object v12

    .line 398
    invoke-static {v2, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 401
    move-result v2

    .line 402
    if-nez v2, :cond_12

    .line 404
    :cond_11
    invoke-static {v1, v8, v1, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 407
    :cond_12
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 410
    move-result-object v0

    .line 411
    invoke-static {v8, v3, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 414
    invoke-static {v8, v11}, Landroidx/compose/runtime/a0;->q(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/k6;

    .line 417
    move-result-object v0

    .line 418
    invoke-virtual {v4, v0}, Landroidx/compose/material/gb;->f(Landroidx/compose/runtime/k6;)V

    .line 421
    const v0, -0x68c4deca

    .line 424
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 427
    invoke-virtual {v4}, Landroidx/compose/material/gb;->b()Ljava/util/List;

    .line 430
    move-result-object v0

    .line 431
    move-object v1, v0

    .line 432
    check-cast v1, Ljava/util/Collection;

    .line 434
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 437
    move-result v1

    .line 438
    :goto_c
    if-ge v11, v1, :cond_13

    .line 440
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 443
    move-result-object v2

    .line 444
    check-cast v2, Landroidx/compose/material/fb;

    .line 446
    invoke-virtual {v2}, Landroidx/compose/material/fb;->a()Ljava/lang/Object;

    .line 449
    move-result-object v3

    .line 450
    check-cast v3, Landroidx/compose/material/tj;

    .line 452
    invoke-virtual {v2}, Landroidx/compose/material/fb;->b()Lkotlin/jvm/functions/Function3;

    .line 455
    move-result-object v2

    .line 456
    const v4, -0x5a553bb6

    .line 459
    invoke-interface {v8, v4, v3}, Landroidx/compose/runtime/h0;->v0(ILjava/lang/Object;)V

    .line 462
    new-instance v4, Landroidx/compose/material/ck;

    .line 464
    invoke-direct {v4, v6, v3}, Landroidx/compose/material/ck;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/material/tj;)V

    .line 467
    const v3, 0x7840dcef

    .line 470
    invoke-static {v3, v9, v4, v8, v13}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 473
    move-result-object v3

    .line 474
    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 477
    move-result-object v4

    .line 478
    invoke-interface {v2, v3, v8, v4}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 481
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E0()V

    .line 484
    add-int/lit8 v11, v11, 0x1

    .line 486
    goto :goto_c

    .line 487
    :cond_13
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    .line 490
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->y()V

    .line 493
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 496
    move-result v0

    .line 497
    if-eqz v0, :cond_14

    .line 499
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 502
    :cond_14
    move-object v2, v10

    .line 503
    goto :goto_d

    .line 504
    :cond_15
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 507
    const/4 v0, 0x0

    .line 508
    throw v0

    .line 509
    :cond_16
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 512
    move-object v2, v4

    .line 513
    :goto_d
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 516
    move-result-object v8

    .line 517
    if-eqz v8, :cond_17

    .line 519
    new-instance v0, Landroidx/compose/material/dk;

    .line 521
    move-object/from16 v1, p0

    .line 523
    move/from16 v5, p5

    .line 525
    move-object v3, v6

    .line 526
    move v4, v7

    .line 527
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/dk;-><init>(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;II)V

    .line 530
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 532
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 535
    :cond_17
    return-void
.end method

.method private static final k(Landroidx/compose/material/tj;Landroidx/compose/material/tj;Ljava/util/List;Landroidx/compose/material/gb;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 36
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2fca
        key = -0x3d89679e
        startOffset = 0x2683
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p3

    .line 5
    move-object/from16 v2, p4

    .line 7
    move-object/from16 v3, p5

    .line 9
    move-object/from16 v7, p6

    .line 11
    and-int/lit8 v4, p7, 0x6

    .line 13
    if-nez v4, :cond_1

    .line 15
    invoke-interface {v7, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_0

    .line 21
    const/4 v4, 0x4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v4, 0x2

    .line 24
    :goto_0
    or-int v4, p7, v4

    .line 26
    move v10, v4

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    move/from16 v10, p7

    .line 30
    :goto_1
    and-int/lit8 v4, v10, 0x13

    .line 32
    const/4 v11, 0x1

    .line 33
    const/16 v5, 0x12

    .line 35
    const/4 v12, 0x0

    .line 36
    if-eq v4, v5, :cond_2

    .line 38
    move v4, v11

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move v4, v12

    .line 41
    :goto_2
    and-int/lit8 v5, v10, 0x1

    .line 43
    invoke-interface {v7, v4, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 46
    move-result v4

    .line 47
    if-eqz v4, :cond_e

    .line 49
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 52
    move-result v4

    .line 53
    if-eqz v4, :cond_3

    .line 55
    const-string v4, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous> (SnackbarHost.kt:257)"

    .line 57
    const v5, -0x3d89679e

    .line 60
    const/4 v6, -0x1

    .line 61
    invoke-static {v5, v10, v6, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 64
    :cond_3
    invoke-static/range {p0 .. p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    move-result v5

    .line 68
    const/16 v4, 0x4b

    .line 70
    if-eqz v5, :cond_4

    .line 72
    const/16 v6, 0x96

    .line 74
    move v13, v6

    .line 75
    goto :goto_3

    .line 76
    :cond_4
    move v13, v4

    .line 77
    :goto_3
    if-eqz v5, :cond_5

    .line 79
    invoke-static/range {p2 .. p2}, Landroidx/compose/ui/util/e;->f(Ljava/util/List;)Ljava/util/List;

    .line 82
    move-result-object v6

    .line 83
    check-cast v6, Ljava/util/ArrayList;

    .line 85
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 88
    move-result v6

    .line 89
    if-eq v6, v11, :cond_5

    .line 91
    move v14, v4

    .line 92
    goto :goto_4

    .line 93
    :cond_5
    move v14, v12

    .line 94
    :goto_4
    invoke-static {}, Landroidx/compose/animation/core/v0;->e()Landroidx/compose/animation/core/l0;

    .line 97
    move-result-object v4

    .line 98
    new-instance v6, Landroidx/compose/animation/core/a4;

    .line 100
    invoke-direct {v6, v13, v14, v4}, Landroidx/compose/animation/core/a4;-><init>(IILandroidx/compose/animation/core/l0;)V

    .line 103
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 106
    move-result v4

    .line 107
    invoke-interface {v7, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 110
    move-result v8

    .line 111
    or-int/2addr v4, v8

    .line 112
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 115
    move-result-object v8

    .line 116
    if-nez v4, :cond_6

    .line 118
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 120
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 123
    move-result-object v4

    .line 124
    if-ne v8, v4, :cond_7

    .line 126
    :cond_6
    new-instance v8, Landroidx/compose/material/xj;

    .line 128
    invoke-direct {v8, v0, v1}, Landroidx/compose/material/xj;-><init>(Landroidx/compose/material/tj;Landroidx/compose/material/gb;)V

    .line 131
    invoke-interface {v7, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 134
    :cond_7
    check-cast v8, Lkotlin/jvm/functions/Function0;

    .line 136
    move-object v4, v6

    .line 137
    move-object v6, v8

    .line 138
    const/4 v8, 0x0

    .line 139
    const/4 v9, 0x0

    .line 140
    invoke-static/range {v4 .. v9}, Landroidx/compose/material/fk;->t(Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 143
    move-result-object v1

    .line 144
    invoke-static {}, Landroidx/compose/animation/core/v0;->d()Landroidx/compose/animation/core/l0;

    .line 147
    move-result-object v4

    .line 148
    new-instance v6, Landroidx/compose/animation/core/a4;

    .line 150
    invoke-direct {v6, v13, v14, v4}, Landroidx/compose/animation/core/a4;-><init>(IILandroidx/compose/animation/core/l0;)V

    .line 153
    invoke-static {v6, v5, v7, v12}, Landroidx/compose/material/fk;->v(Landroidx/compose/animation/core/n;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 156
    move-result-object v4

    .line 157
    sget-object v13, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 159
    check-cast v4, Landroidx/compose/animation/core/p;

    .line 161
    invoke-virtual {v4}, Landroidx/compose/animation/core/p;->getValue()Ljava/lang/Object;

    .line 164
    move-result-object v6

    .line 165
    check-cast v6, Ljava/lang/Number;

    .line 167
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 170
    move-result v14

    .line 171
    invoke-virtual {v4}, Landroidx/compose/animation/core/p;->getValue()Ljava/lang/Object;

    .line 174
    move-result-object v4

    .line 175
    check-cast v4, Ljava/lang/Number;

    .line 177
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 180
    move-result v15

    .line 181
    check-cast v1, Landroidx/compose/animation/core/p;

    .line 183
    invoke-virtual {v1}, Landroidx/compose/animation/core/p;->getValue()Ljava/lang/Object;

    .line 186
    move-result-object v1

    .line 187
    check-cast v1, Ljava/lang/Number;

    .line 189
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 192
    move-result v16

    .line 193
    const-wide/16 v31, 0x0

    .line 195
    const/16 v33, 0x0

    .line 197
    const/16 v17, 0x0

    .line 199
    const/16 v18, 0x0

    .line 201
    const/16 v19, 0x0

    .line 203
    const/16 v20, 0x0

    .line 205
    const/16 v21, 0x0

    .line 207
    const/16 v22, 0x0

    .line 209
    const/16 v23, 0x0

    .line 211
    const-wide/16 v24, 0x0

    .line 213
    const/16 v26, 0x0

    .line 215
    const/16 v27, 0x0

    .line 217
    const/16 v28, 0x0

    .line 219
    const-wide/16 v29, 0x0

    .line 221
    const v34, 0x1fff8

    .line 224
    const/16 v35, 0x0

    .line 226
    invoke-static/range {v13 .. v35}, Landroidx/compose/ui/graphics/i3;->g(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 229
    move-result-object v1

    .line 230
    invoke-interface {v7, v5}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 233
    move-result v4

    .line 234
    invoke-interface {v7, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 237
    move-result v6

    .line 238
    or-int/2addr v4, v6

    .line 239
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 242
    move-result v6

    .line 243
    or-int/2addr v4, v6

    .line 244
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 247
    move-result-object v6

    .line 248
    if-nez v4, :cond_8

    .line 250
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 252
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 255
    move-result-object v4

    .line 256
    if-ne v6, v4, :cond_9

    .line 258
    :cond_8
    new-instance v6, Landroidx/compose/material/yj;

    .line 260
    invoke-direct {v6, v5, v2, v0}, Landroidx/compose/material/yj;-><init>(ZLjava/lang/String;Landroidx/compose/material/tj;)V

    .line 263
    invoke-interface {v7, v6}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 266
    :cond_9
    check-cast v6, Lkotlin/jvm/functions/Function1;

    .line 268
    const/4 v0, 0x0

    .line 269
    invoke-static {v1, v12, v6, v11, v0}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 272
    move-result-object v1

    .line 273
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 275
    invoke-virtual {v2}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 278
    move-result-object v2

    .line 279
    invoke-static {v2, v12}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 282
    move-result-object v2

    .line 283
    invoke-static {v7, v12}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 286
    move-result v4

    .line 287
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 290
    move-result-object v5

    .line 291
    invoke-static {v7, v1}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 294
    move-result-object v1

    .line 295
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 297
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 300
    move-result-object v8

    .line 301
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 304
    move-result-object v9

    .line 305
    if-eqz v9, :cond_d

    .line 307
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->A()V

    .line 310
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->Y()Z

    .line 313
    move-result v0

    .line 314
    if-eqz v0, :cond_a

    .line 316
    invoke-interface {v7, v8}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 319
    goto :goto_5

    .line 320
    :cond_a
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->v()V

    .line 323
    :goto_5
    invoke-static {v6, v7, v2, v7, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 326
    move-result-object v0

    .line 327
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->Y()Z

    .line 330
    move-result v2

    .line 331
    if-nez v2, :cond_b

    .line 333
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 336
    move-result-object v2

    .line 337
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 340
    move-result-object v5

    .line 341
    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 344
    move-result v2

    .line 345
    if-nez v2, :cond_c

    .line 347
    :cond_b
    invoke-static {v4, v7, v4, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 350
    :cond_c
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 353
    move-result-object v0

    .line 354
    invoke-static {v7, v1, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 357
    and-int/lit8 v0, v10, 0xe

    .line 359
    invoke-static {v0, v3, v7}, Landroidx/compose/foundation/r0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)Z

    .line 362
    move-result v0

    .line 363
    if-eqz v0, :cond_f

    .line 365
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 368
    goto :goto_6

    .line 369
    :cond_d
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 372
    throw v0

    .line 373
    :cond_e
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 376
    :cond_f
    :goto_6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 378
    return-object v0
.end method

.method private static final l(Landroidx/compose/material/tj;Landroidx/compose/material/gb;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material/gb;->a()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/compose/material/gb;->b()Ljava/util/List;

    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Landroidx/compose/material/ak;

    .line 17
    invoke-direct {v1, p0}, Landroidx/compose/material/ak;-><init>(Landroidx/compose/material/tj;)V

    .line 20
    invoke-static {v0, v1}, Lkotlin/collections/CollectionsKt;->N0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)Z

    .line 23
    invoke-virtual {p1}, Landroidx/compose/material/gb;->c()Landroidx/compose/runtime/k6;

    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_0

    .line 29
    invoke-interface {p0}, Landroidx/compose/runtime/k6;->invalidate()V

    .line 32
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method private static final m(Landroidx/compose/material/tj;Landroidx/compose/material/fb;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material/fb;->e()Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method private static final n(ZLjava/lang/String;Landroidx/compose/material/tj;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    sget-object p0, Landroidx/compose/ui/semantics/k;->b:Landroidx/compose/ui/semantics/k$a;

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/semantics/k;->b()I

    .line 11
    move-result p0

    .line 12
    invoke-static {p3, p0}, Landroidx/compose/ui/semantics/h0;->O1(Landroidx/compose/ui/semantics/k0;I)V

    .line 15
    :cond_0
    invoke-static {p3, p1}, Landroidx/compose/ui/semantics/h0;->Q1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 18
    new-instance p0, Landroidx/compose/material/wj;

    .line 20
    invoke-direct {p0, p2}, Landroidx/compose/material/wj;-><init>(Landroidx/compose/material/tj;)V

    .line 23
    const/4 p1, 0x1

    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-static {p3, p2, p0, p1, p2}, Landroidx/compose/ui/semantics/h0;->p(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    return-object p0
.end method

.method private static final o(Landroidx/compose/material/tj;)Z
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/material/tj;->dismiss()V

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method private static final p(Lkotlin/jvm/functions/Function3;Landroidx/compose/material/tj;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3077
        key = 0x7840dcef
        startOffset = 0x3064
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
    const/4 v2, 0x0

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    and-int/lit8 v1, p3, 0x1

    .line 12
    invoke-interface {p2, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const/4 v0, -0x1

    .line 25
    const-string v1, "androidx.compose.material.FadeInFadeOutWithScale.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SnackbarHost.kt:317)"

    .line 27
    const v3, 0x7840dcef

    .line 30
    invoke-static {v3, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 36
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    move-result-object p3

    .line 40
    invoke-interface {p0, p1, p2, p3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 46
    move-result p0

    .line 47
    if-eqz p0, :cond_3

    .line 49
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 56
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    return-object p0
.end method

.method private static final q(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/fk;->j(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final r(Landroidx/compose/material/gk;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 11
    .param p0    # Landroidx/compose/material/gk;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1c27
        key = 0x50888a6f
        startOffset = 0x1907
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material/gk;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material/tj;",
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
    const v0, 0x50888a6f

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object v8

    .line 8
    and-int/lit8 v1, p4, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {v8, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p4

    .line 24
    :goto_1
    and-int/lit8 v2, p5, 0x2

    .line 26
    if-eqz v2, :cond_2

    .line 28
    or-int/lit8 v1, v1, 0x30

    .line 30
    goto :goto_3

    .line 31
    :cond_2
    and-int/lit8 v3, p4, 0x30

    .line 33
    if-nez v3, :cond_4

    .line 35
    invoke-interface {v8, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_3

    .line 41
    const/16 v3, 0x20

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    const/16 v3, 0x10

    .line 46
    :goto_2
    or-int/2addr v1, v3

    .line 47
    :cond_4
    :goto_3
    and-int/lit8 v3, p5, 0x4

    .line 49
    if-eqz v3, :cond_5

    .line 51
    or-int/lit16 v1, v1, 0x180

    .line 53
    goto :goto_5

    .line 54
    :cond_5
    and-int/lit16 v5, p4, 0x180

    .line 56
    if-nez v5, :cond_7

    .line 58
    invoke-interface {v8, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 61
    move-result v5

    .line 62
    if-eqz v5, :cond_6

    .line 64
    const/16 v5, 0x100

    .line 66
    goto :goto_4

    .line 67
    :cond_6
    const/16 v5, 0x80

    .line 69
    :goto_4
    or-int/2addr v1, v5

    .line 70
    :cond_7
    :goto_5
    and-int/lit16 v5, v1, 0x93

    .line 72
    const/16 v6, 0x92

    .line 74
    const/4 v7, 0x0

    .line 75
    if-eq v5, v6, :cond_8

    .line 77
    const/4 v5, 0x1

    .line 78
    goto :goto_6

    .line 79
    :cond_8
    move v5, v7

    .line 80
    :goto_6
    and-int/lit8 v6, v1, 0x1

    .line 82
    invoke-interface {v8, v5, v6}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 85
    move-result v5

    .line 86
    if-eqz v5, :cond_f

    .line 88
    if-eqz v2, :cond_9

    .line 90
    sget-object p1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 92
    :cond_9
    move-object v6, p1

    .line 93
    if-eqz v3, :cond_a

    .line 95
    sget-object p1, Landroidx/compose/material/w6;->a:Landroidx/compose/material/w6;

    .line 97
    invoke-virtual {p1}, Landroidx/compose/material/w6;->b()Lkotlin/jvm/functions/Function3;

    .line 100
    move-result-object p2

    .line 101
    :cond_a
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_b

    .line 107
    const/4 p1, -0x1

    .line 108
    const-string v2, "androidx.compose.material.SnackbarHost (SnackbarHost.kt:155)"

    .line 110
    invoke-static {v0, v1, p1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 113
    :cond_b
    invoke-virtual {p0}, Landroidx/compose/material/gk;->b()Landroidx/compose/material/tj;

    .line 116
    move-result-object p1

    .line 117
    invoke-static {}, Landroidx/compose/ui/platform/o1;->c()Landroidx/compose/runtime/g6;

    .line 120
    move-result-object v0

    .line 121
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Landroidx/compose/ui/platform/c;

    .line 127
    invoke-interface {v8, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 130
    move-result v2

    .line 131
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 134
    move-result v3

    .line 135
    or-int/2addr v2, v3

    .line 136
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 139
    move-result-object v3

    .line 140
    if-nez v2, :cond_c

    .line 142
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 144
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 147
    move-result-object v2

    .line 148
    if-ne v3, v2, :cond_d

    .line 150
    :cond_c
    new-instance v3, Landroidx/compose/material/fk$a;

    .line 152
    const/4 v2, 0x0

    .line 153
    invoke-direct {v3, p1, v0, v2}, Landroidx/compose/material/fk$a;-><init>(Landroidx/compose/material/tj;Landroidx/compose/ui/platform/c;Lkotlin/coroutines/Continuation;)V

    .line 156
    invoke-interface {v8, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 159
    :cond_d
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 161
    invoke-static {p1, v3, v8, v7}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 164
    invoke-virtual {p0}, Landroidx/compose/material/gk;->b()Landroidx/compose/material/tj;

    .line 167
    move-result-object v5

    .line 168
    and-int/lit16 v9, v1, 0x3f0

    .line 170
    const/4 v10, 0x0

    .line 171
    move-object v7, p2

    .line 172
    invoke-static/range {v5 .. v10}, Landroidx/compose/material/fk;->j(Landroidx/compose/material/tj;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 175
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 178
    move-result p1

    .line 179
    if-eqz p1, :cond_e

    .line 181
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 184
    :cond_e
    move-object v2, v6

    .line 185
    move-object v3, v7

    .line 186
    goto :goto_7

    .line 187
    :cond_f
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 190
    move-object v2, p1

    .line 191
    move-object v3, p2

    .line 192
    :goto_7
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 195
    move-result-object p1

    .line 196
    if-eqz p1, :cond_10

    .line 198
    new-instance v0, Landroidx/compose/material/ek;

    .line 200
    move-object v1, p0

    .line 201
    move v4, p4

    .line 202
    move/from16 v5, p5

    .line 204
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/ek;-><init>(Landroidx/compose/material/gk;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;II)V

    .line 207
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 209
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 212
    :cond_10
    return-void
.end method

.method private static final s(Landroidx/compose/material/gk;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/fk;->r(Landroidx/compose/material/gk;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method private static final t(Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;
    .locals 7
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x33e5
        key = 0x3c954f6f
        startOffset = 0x3271
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 3
    if-eqz p5, :cond_1

    .line 5
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 8
    move-result-object p2

    .line 9
    sget-object p5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 11
    invoke-virtual {p5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 14
    move-result-object p5

    .line 15
    if-ne p2, p5, :cond_0

    .line 17
    new-instance p2, Landroidx/compose/material/zj;

    .line 19
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 22
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 25
    :cond_0
    check-cast p2, Lkotlin/jvm/functions/Function0;

    .line 27
    :cond_1
    move-object v4, p2

    .line 28
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_2

    .line 34
    const-string p2, "androidx.compose.material.animatedOpacity (SnackbarHost.kt:340)"

    .line 36
    const p5, 0x3c954f6f

    .line 39
    const/4 v0, -0x1

    .line 40
    invoke-static {p5, p4, v0, p2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 43
    :cond_2
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 46
    move-result-object p2

    .line 47
    sget-object p5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 49
    invoke-virtual {p5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 52
    move-result-object v0

    .line 53
    if-ne p2, v0, :cond_4

    .line 55
    const/4 p2, 0x0

    .line 56
    if-nez p1, :cond_3

    .line 58
    const/high16 v0, 0x3f800000    # 1.0f

    .line 60
    goto :goto_0

    .line 61
    :cond_3
    move v0, p2

    .line 62
    :goto_0
    const/4 v1, 0x2

    .line 63
    const/4 v2, 0x0

    .line 64
    invoke-static {v0, p2, v1, v2}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 67
    move-result-object p2

    .line 68
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 71
    :cond_4
    move-object v1, p2

    .line 72
    check-cast v1, Landroidx/compose/animation/core/c;

    .line 74
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 77
    move-result-object p2

    .line 78
    invoke-interface {p3, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 81
    move-result v0

    .line 82
    and-int/lit8 v2, p4, 0x70

    .line 84
    xor-int/lit8 v2, v2, 0x30

    .line 86
    const/4 v3, 0x0

    .line 87
    const/4 v5, 0x1

    .line 88
    const/16 v6, 0x20

    .line 90
    if-le v2, v6, :cond_5

    .line 92
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 95
    move-result v2

    .line 96
    if-nez v2, :cond_6

    .line 98
    :cond_5
    and-int/lit8 v2, p4, 0x30

    .line 100
    if-ne v2, v6, :cond_7

    .line 102
    :cond_6
    move v2, v5

    .line 103
    goto :goto_1

    .line 104
    :cond_7
    move v2, v3

    .line 105
    :goto_1
    or-int/2addr v0, v2

    .line 106
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 109
    move-result v2

    .line 110
    or-int/2addr v0, v2

    .line 111
    and-int/lit16 v2, p4, 0x380

    .line 113
    xor-int/lit16 v2, v2, 0x180

    .line 115
    const/16 v6, 0x100

    .line 117
    if-le v2, v6, :cond_8

    .line 119
    invoke-interface {p3, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 122
    move-result v2

    .line 123
    if-nez v2, :cond_9

    .line 125
    :cond_8
    and-int/lit16 v2, p4, 0x180

    .line 127
    if-ne v2, v6, :cond_a

    .line 129
    :cond_9
    move v3, v5

    .line 130
    :cond_a
    or-int/2addr v0, v3

    .line 131
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 134
    move-result-object v2

    .line 135
    if-nez v0, :cond_b

    .line 137
    invoke-virtual {p5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 140
    move-result-object p5

    .line 141
    if-ne v2, p5, :cond_c

    .line 143
    :cond_b
    new-instance v0, Landroidx/compose/material/fk$c;

    .line 145
    const/4 v5, 0x0

    .line 146
    move-object v3, p0

    .line 147
    move v2, p1

    .line 148
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/fk$c;-><init>(Landroidx/compose/animation/core/c;ZLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V

    .line 151
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 154
    move-object v2, v0

    .line 155
    :cond_c
    check-cast v2, Lkotlin/jvm/functions/Function2;

    .line 157
    shr-int/lit8 p0, p4, 0x3

    .line 159
    and-int/lit8 p0, p0, 0xe

    .line 161
    invoke-static {p2, v2, p3, p0}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 164
    invoke-virtual {v1}, Landroidx/compose/animation/core/c;->j()Landroidx/compose/runtime/d9;

    .line 167
    move-result-object p0

    .line 168
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 171
    move-result p1

    .line 172
    if-eqz p1, :cond_d

    .line 174
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 177
    :cond_d
    return-object p0
.end method

.method private static final u()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method private static final v(Landroidx/compose/animation/core/n;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 7
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3522
        key = 0x776b0f5c
        startOffset = 0x33fb
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;Z",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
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
    const-string v0, "androidx.compose.material.animatedScale (SnackbarHost.kt:350)"

    .line 9
    const v1, 0x776b0f5c

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 22
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 25
    move-result-object v2

    .line 26
    const/4 v3, 0x0

    .line 27
    if-ne v0, v2, :cond_2

    .line 29
    if-nez p1, :cond_1

    .line 31
    const/high16 v0, 0x3f800000    # 1.0f

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const v0, 0x3f4ccccd    # 0.8f

    .line 37
    :goto_0
    const/4 v2, 0x0

    .line 38
    const/4 v4, 0x2

    .line 39
    invoke-static {v0, v2, v4, v3}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 42
    move-result-object v0

    .line 43
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 46
    :cond_2
    check-cast v0, Landroidx/compose/animation/core/c;

    .line 48
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    move-result-object v2

    .line 52
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 55
    move-result v4

    .line 56
    and-int/lit8 v5, p3, 0x70

    .line 58
    xor-int/lit8 v5, v5, 0x30

    .line 60
    const/16 v6, 0x20

    .line 62
    if-le v5, v6, :cond_3

    .line 64
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 67
    move-result v5

    .line 68
    if-nez v5, :cond_4

    .line 70
    :cond_3
    and-int/lit8 v5, p3, 0x30

    .line 72
    if-ne v5, v6, :cond_5

    .line 74
    :cond_4
    const/4 v5, 0x1

    .line 75
    goto :goto_1

    .line 76
    :cond_5
    const/4 v5, 0x0

    .line 77
    :goto_1
    or-int/2addr v4, v5

    .line 78
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 81
    move-result v5

    .line 82
    or-int/2addr v4, v5

    .line 83
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 86
    move-result-object v5

    .line 87
    if-nez v4, :cond_6

    .line 89
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 92
    move-result-object v1

    .line 93
    if-ne v5, v1, :cond_7

    .line 95
    :cond_6
    new-instance v5, Landroidx/compose/material/fk$d;

    .line 97
    invoke-direct {v5, v0, p1, p0, v3}, Landroidx/compose/material/fk$d;-><init>(Landroidx/compose/animation/core/c;ZLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 100
    invoke-interface {p2, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 103
    :cond_7
    check-cast v5, Lkotlin/jvm/functions/Function2;

    .line 105
    shr-int/lit8 p0, p3, 0x3

    .line 107
    and-int/lit8 p0, p0, 0xe

    .line 109
    invoke-static {v2, v5, p2, p0}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 112
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->j()Landroidx/compose/runtime/d9;

    .line 115
    move-result-object p0

    .line 116
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_8

    .line 122
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 125
    :cond_8
    return-object p0
.end method

.method public static final w(Landroidx/compose/material/vj;ZLandroidx/compose/ui/platform/c;)J
    .locals 8
    .param p0    # Landroidx/compose/material/vj;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/platform/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/fk$b;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p0, v0, :cond_2

    .line 12
    const/4 v0, 0x2

    .line 13
    if-eq p0, v0, :cond_1

    .line 15
    const/4 v0, 0x3

    .line 16
    if-ne p0, v0, :cond_0

    .line 18
    const-wide/16 v0, 0xfa0

    .line 20
    :goto_0
    move-wide v3, v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    .line 24
    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 27
    throw p0

    .line 28
    :cond_1
    const-wide/16 v0, 0x2710

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const-wide v0, 0x7fffffffffffffffL

    .line 36
    goto :goto_0

    .line 37
    :goto_1
    if-nez p2, :cond_3

    .line 39
    return-wide v3

    .line 40
    :cond_3
    const/4 v5, 0x1

    .line 41
    const/4 v6, 0x1

    .line 42
    move v7, p1

    .line 43
    move-object v2, p2

    .line 44
    invoke-interface/range {v2 .. v7}, Landroidx/compose/ui/platform/c;->a(JZZZ)J

    .line 47
    move-result-wide p0

    .line 48
    return-wide p0
.end method
