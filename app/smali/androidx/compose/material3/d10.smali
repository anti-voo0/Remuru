.class public final Landroidx/compose/material3/d10;
.super Ljava/lang/Object;
.source "SnackbarHost.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/d10$d;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,423:1\n75#2:424\n1282#3,6:425\n1282#3,6:432\n1282#3,6:504\n1282#3,6:510\n1282#3,6:516\n1282#3,6:522\n1282#3,6:528\n78#4:431\n150#5,3:438\n34#5,6:441\n153#5:447\n197#5,2:448\n34#5,6:450\n199#5:456\n34#5,6:494\n70#6:457\n67#6,9:458\n77#6:503\n79#7,6:467\n86#7,3:482\n89#7,2:491\n93#7:502\n347#8,9:473\n356#8:493\n357#8,2:500\n4206#9,6:485\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt\n*L\n223#1:424\n224#1:425,6\n329#1:432,6\n405#1:504,6\n407#1:510,6\n408#1:516,6\n417#1:522,6\n418#1:528,6\n328#1:431\n332#1:438,3\n332#1:441,6\n332#1:447\n337#1:448,2\n337#1:450,6\n337#1:456\n383#1:494,6\n381#1:457\n381#1:458,9\n381#1:503\n381#1:467,6\n381#1:482,3\n381#1:491,2\n381#1:502\n381#1:473,9\n381#1:493\n381#1:500,2\n381#1:485,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a<\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0019\u0008\u0002\u0010\u0008\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0008\u0007H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001a%\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a<\u0010\u0015\u001a\u00020\u00062\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0008\u0007H\u0003\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u001a;\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001d2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u000c2\u000e\u0008\u0002\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u001bH\u0003\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a+\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u00180\u001d2\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u000cH\u0003\u00a2\u0006\u0004\u0008 \u0010!*b\u0008\u0002\u0010$\"-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b\u00a2\u0006\u0002\u0008\u0007\u00a2\u0006\u000c\u0008\"\u0012\u0008\u0008#\u0012\u0004\u0008\u0008(\u0014\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0008\u00072-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00060\u001b\u00a2\u0006\u0002\u0008\u0007\u00a2\u0006\u000c\u0008\"\u0012\u0008\u0008#\u0012\u0004\u0008\u0008(\u0014\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0002\u0008\u0007\u00a8\u0006%"
    }
    d2 = {
        "Landroidx/compose/material3/e10;",
        "hostState",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Lkotlin/Function1;",
        "Landroidx/compose/material3/t00;",
        "",
        "Landroidx/compose/runtime/q;",
        "snackbar",
        "f",
        "(Landroidx/compose/material3/e10;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/material3/v00;",
        "",
        "hasAction",
        "Landroidx/compose/ui/platform/c;",
        "accessibilityManager",
        "",
        "m",
        "(Landroidx/compose/material3/v00;ZLandroidx/compose/ui/platform/c;)J",
        "current",
        "content",
        "d",
        "(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/animation/core/n;",
        "",
        "animation",
        "visible",
        "Lkotlin/Function0;",
        "onAnimationFinish",
        "Landroidx/compose/runtime/d9;",
        "j",
        "(Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;",
        "l",
        "(Landroidx/compose/animation/core/n;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;",
        "Lkotlin/ParameterName;",
        "name",
        "FadeInFadeOutTransition",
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
        "SMAP\nSnackbarHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,423:1\n75#2:424\n1282#3,6:425\n1282#3,6:432\n1282#3,6:504\n1282#3,6:510\n1282#3,6:516\n1282#3,6:522\n1282#3,6:528\n78#4:431\n150#5,3:438\n34#5,6:441\n153#5:447\n197#5,2:448\n34#5,6:450\n199#5:456\n34#5,6:494\n70#6:457\n67#6,9:458\n77#6:503\n79#7,6:467\n86#7,3:482\n89#7,2:491\n93#7:502\n347#8,9:473\n356#8:493\n357#8,2:500\n4206#9,6:485\n*S KotlinDebug\n*F\n+ 1 SnackbarHost.kt\nandroidx/compose/material3/SnackbarHostKt\n*L\n223#1:424\n224#1:425,6\n329#1:432,6\n405#1:504,6\n407#1:510,6\n408#1:516,6\n417#1:522,6\n418#1:528,6\n328#1:431\n332#1:438,3\n332#1:441,6\n332#1:447\n337#1:448,2\n337#1:450,6\n337#1:456\n383#1:494,6\n381#1:457\n381#1:458,9\n381#1:503\n381#1:467,6\n381#1:482,3\n381#1:491,2\n381#1:502\n381#1:473,9\n381#1:493\n381#1:500,2\n381#1:485,6\n*E\n"
    }
.end annotation


# direct methods
.method public static synthetic a(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/d10;->e(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method public static synthetic c(Landroidx/compose/material3/e10;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/d10;->g(Landroidx/compose/material3/e10;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 16
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/t00;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material3/t00;",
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
    move-object/from16 v3, p2

    .line 5
    move/from16 v4, p4

    .line 7
    const v0, -0x3a448173    # -5999.819f

    .line 10
    move-object/from16 v2, p3

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v2

    .line 16
    and-int/lit8 v5, p5, 0x1

    .line 18
    if-eqz v5, :cond_0

    .line 20
    or-int/lit8 v5, v4, 0x6

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v5, v4, 0x6

    .line 25
    if-nez v5, :cond_2

    .line 27
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 30
    move-result v5

    .line 31
    if-eqz v5, :cond_1

    .line 33
    const/4 v5, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v5, 0x2

    .line 36
    :goto_0
    or-int/2addr v5, v4

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v5, v4

    .line 39
    :goto_1
    and-int/lit8 v6, p5, 0x2

    .line 41
    if-eqz v6, :cond_4

    .line 43
    or-int/lit8 v5, v5, 0x30

    .line 45
    :cond_3
    move-object/from16 v7, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v7, v4, 0x30

    .line 50
    if-nez v7, :cond_3

    .line 52
    move-object/from16 v7, p1

    .line 54
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v8

    .line 58
    if-eqz v8, :cond_5

    .line 60
    const/16 v8, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v8, 0x10

    .line 65
    :goto_2
    or-int/2addr v5, v8

    .line 66
    :goto_3
    and-int/lit8 v8, p5, 0x4

    .line 68
    if-eqz v8, :cond_6

    .line 70
    or-int/lit16 v5, v5, 0x180

    .line 72
    goto :goto_5

    .line 73
    :cond_6
    and-int/lit16 v8, v4, 0x180

    .line 75
    if-nez v8, :cond_8

    .line 77
    invoke-interface {v2, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 80
    move-result v8

    .line 81
    if-eqz v8, :cond_7

    .line 83
    const/16 v8, 0x100

    .line 85
    goto :goto_4

    .line 86
    :cond_7
    const/16 v8, 0x80

    .line 88
    :goto_4
    or-int/2addr v5, v8

    .line 89
    :cond_8
    :goto_5
    and-int/lit16 v8, v5, 0x93

    .line 91
    const/4 v9, 0x1

    .line 92
    const/16 v10, 0x92

    .line 94
    const/4 v11, 0x0

    .line 95
    if-eq v8, v10, :cond_9

    .line 97
    move v8, v9

    .line 98
    goto :goto_6

    .line 99
    :cond_9
    move v8, v11

    .line 100
    :goto_6
    and-int/lit8 v10, v5, 0x1

    .line 102
    invoke-interface {v2, v8, v10}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 105
    move-result v8

    .line 106
    if-eqz v8, :cond_16

    .line 108
    if-eqz v6, :cond_a

    .line 110
    sget-object v6, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 112
    goto :goto_7

    .line 113
    :cond_a
    move-object v6, v7

    .line 114
    :goto_7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 117
    move-result v7

    .line 118
    if-eqz v7, :cond_b

    .line 120
    const/4 v7, -0x1

    .line 121
    const-string v8, "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:326)"

    .line 123
    invoke-static {v0, v5, v7, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 126
    :cond_b
    sget v0, Landroidx/compose/material3/qs$b;->S:I

    .line 128
    invoke-static {v0, v2, v11}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 131
    move-result-object v0

    .line 132
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 135
    move-result-object v5

    .line 136
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 138
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 141
    move-result-object v7

    .line 142
    if-ne v5, v7, :cond_c

    .line 144
    new-instance v5, Landroidx/compose/material3/kg;

    .line 146
    invoke-direct {v5}, Landroidx/compose/material3/kg;-><init>()V

    .line 149
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 152
    :cond_c
    check-cast v5, Landroidx/compose/material3/kg;

    .line 154
    invoke-virtual {v5}, Landroidx/compose/material3/kg;->a()Ljava/lang/Object;

    .line 157
    move-result-object v7

    .line 158
    invoke-static {v1, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 161
    move-result v7

    .line 162
    const/16 v8, 0x36

    .line 164
    if-nez v7, :cond_10

    .line 166
    const v7, 0x44d63ff1

    .line 169
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->N(I)V

    .line 172
    invoke-virtual {v5, v1}, Landroidx/compose/material3/kg;->d(Ljava/lang/Object;)V

    .line 175
    invoke-virtual {v5}, Landroidx/compose/material3/kg;->b()Ljava/util/List;

    .line 178
    move-result-object v7

    .line 179
    new-instance v10, Ljava/util/ArrayList;

    .line 181
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 184
    move-result v12

    .line 185
    invoke-direct {v10, v12}, Ljava/util/ArrayList;-><init>(I)V

    .line 188
    move-object v12, v7

    .line 189
    check-cast v12, Ljava/util/Collection;

    .line 191
    invoke-interface {v12}, Ljava/util/Collection;->size()I

    .line 194
    move-result v12

    .line 195
    move v13, v11

    .line 196
    :goto_8
    if-ge v13, v12, :cond_d

    .line 198
    invoke-interface {v7, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 201
    move-result-object v14

    .line 202
    check-cast v14, Landroidx/compose/material3/jg;

    .line 204
    invoke-virtual {v14}, Landroidx/compose/material3/jg;->e()Ljava/lang/Object;

    .line 207
    move-result-object v14

    .line 208
    check-cast v14, Landroidx/compose/material3/t00;

    .line 210
    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 213
    add-int/lit8 v13, v13, 0x1

    .line 215
    goto :goto_8

    .line 216
    :cond_d
    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->d6(Ljava/util/Collection;)Ljava/util/List;

    .line 219
    move-result-object v7

    .line 220
    move-object v10, v7

    .line 221
    check-cast v10, Ljava/util/ArrayList;

    .line 223
    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 226
    move-result v12

    .line 227
    if-nez v12, :cond_e

    .line 229
    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 232
    :cond_e
    invoke-virtual {v5}, Landroidx/compose/material3/kg;->b()Ljava/util/List;

    .line 235
    move-result-object v10

    .line 236
    invoke-interface {v10}, Ljava/util/List;->clear()V

    .line 239
    invoke-static {v7}, Landroidx/compose/ui/util/e;->f(Ljava/util/List;)Ljava/util/List;

    .line 242
    move-result-object v7

    .line 243
    invoke-virtual {v5}, Landroidx/compose/material3/kg;->b()Ljava/util/List;

    .line 246
    move-result-object v10

    .line 247
    check-cast v10, Ljava/util/Collection;

    .line 249
    check-cast v7, Ljava/util/ArrayList;

    .line 251
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 254
    move-result v12

    .line 255
    move v13, v11

    .line 256
    :goto_9
    if-ge v13, v12, :cond_f

    .line 258
    invoke-virtual {v7, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 261
    move-result-object v14

    .line 262
    check-cast v14, Landroidx/compose/material3/t00;

    .line 264
    new-instance v15, Landroidx/compose/material3/jg;

    .line 266
    new-instance v11, Landroidx/compose/material3/d10$a;

    .line 268
    invoke-direct {v11, v14, v1, v5, v0}, Landroidx/compose/material3/d10$a;-><init>(Landroidx/compose/material3/t00;Landroidx/compose/material3/t00;Landroidx/compose/material3/kg;Ljava/lang/String;)V

    .line 271
    move-object/from16 p1, v0

    .line 273
    const v0, -0x745f45a5

    .line 276
    invoke-static {v0, v9, v11, v2, v8}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 279
    move-result-object v0

    .line 280
    invoke-direct {v15, v14, v0}, Landroidx/compose/material3/jg;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V

    .line 283
    invoke-interface {v10, v15}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 286
    add-int/lit8 v13, v13, 0x1

    .line 288
    move-object/from16 v0, p1

    .line 290
    const/4 v11, 0x0

    .line 291
    goto :goto_9

    .line 292
    :cond_f
    check-cast v10, Ljava/util/List;

    .line 294
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 297
    goto :goto_a

    .line 298
    :cond_10
    const v0, 0x56104d55

    .line 301
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 304
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 307
    :goto_a
    sget-object v0, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 309
    invoke-virtual {v0}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 312
    move-result-object v0

    .line 313
    const/4 v7, 0x0

    .line 314
    invoke-static {v0, v7}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 317
    move-result-object v0

    .line 318
    invoke-static {v2, v7}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 321
    move-result v10

    .line 322
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 325
    move-result-object v7

    .line 326
    invoke-static {v2, v6}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 329
    move-result-object v11

    .line 330
    sget-object v12, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 332
    invoke-virtual {v12}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 335
    move-result-object v13

    .line 336
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 339
    move-result-object v14

    .line 340
    if-eqz v14, :cond_15

    .line 342
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->A()V

    .line 345
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 348
    move-result v14

    .line 349
    if-eqz v14, :cond_11

    .line 351
    invoke-interface {v2, v13}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 354
    goto :goto_b

    .line 355
    :cond_11
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->v()V

    .line 358
    :goto_b
    invoke-static {v12, v2, v0, v2, v7}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 361
    move-result-object v0

    .line 362
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 365
    move-result v7

    .line 366
    if-nez v7, :cond_12

    .line 368
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 371
    move-result-object v7

    .line 372
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 375
    move-result-object v13

    .line 376
    invoke-static {v7, v13}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 379
    move-result v7

    .line 380
    if-nez v7, :cond_13

    .line 382
    :cond_12
    invoke-static {v10, v2, v10, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 385
    :cond_13
    invoke-virtual {v12}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 388
    move-result-object v0

    .line 389
    invoke-static {v2, v11, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 392
    const/4 v7, 0x0

    .line 393
    invoke-static {v2, v7}, Landroidx/compose/runtime/a0;->q(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/k6;

    .line 396
    move-result-object v0

    .line 397
    invoke-virtual {v5, v0}, Landroidx/compose/material3/kg;->f(Landroidx/compose/runtime/k6;)V

    .line 400
    const v0, -0x708b5fa1

    .line 403
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 406
    invoke-virtual {v5}, Landroidx/compose/material3/kg;->b()Ljava/util/List;

    .line 409
    move-result-object v0

    .line 410
    move-object v5, v0

    .line 411
    check-cast v5, Ljava/util/Collection;

    .line 413
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 416
    move-result v5

    .line 417
    move v11, v7

    .line 418
    :goto_c
    if-ge v11, v5, :cond_14

    .line 420
    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 423
    move-result-object v7

    .line 424
    check-cast v7, Landroidx/compose/material3/jg;

    .line 426
    invoke-virtual {v7}, Landroidx/compose/material3/jg;->a()Ljava/lang/Object;

    .line 429
    move-result-object v10

    .line 430
    check-cast v10, Landroidx/compose/material3/t00;

    .line 432
    invoke-virtual {v7}, Landroidx/compose/material3/jg;->b()Lkotlin/jvm/functions/Function3;

    .line 435
    move-result-object v7

    .line 436
    const v12, 0x4efa0ca5

    .line 439
    invoke-interface {v2, v12, v10}, Landroidx/compose/runtime/h0;->v0(ILjava/lang/Object;)V

    .line 442
    new-instance v12, Landroidx/compose/material3/d10$b;

    .line 444
    invoke-direct {v12, v3, v10}, Landroidx/compose/material3/d10$b;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/material3/t00;)V

    .line 447
    const v10, -0x70e0f892

    .line 450
    invoke-static {v10, v9, v12, v2, v8}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 453
    move-result-object v10

    .line 454
    const/4 v12, 0x6

    .line 455
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 458
    move-result-object v12

    .line 459
    invoke-interface {v7, v10, v2, v12}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 462
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E0()V

    .line 465
    add-int/lit8 v11, v11, 0x1

    .line 467
    goto :goto_c

    .line 468
    :cond_14
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->J()V

    .line 471
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->y()V

    .line 474
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 477
    move-result v0

    .line 478
    if-eqz v0, :cond_17

    .line 480
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 483
    goto :goto_d

    .line 484
    :cond_15
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 487
    const/4 v0, 0x0

    .line 488
    throw v0

    .line 489
    :cond_16
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 492
    move-object v6, v7

    .line 493
    :cond_17
    :goto_d
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 496
    move-result-object v7

    .line 497
    if-eqz v7, :cond_18

    .line 499
    new-instance v0, Landroidx/compose/material3/y00;

    .line 501
    move/from16 v5, p5

    .line 503
    move-object v2, v6

    .line 504
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/y00;-><init>(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;II)V

    .line 507
    check-cast v7, Landroidx/compose/runtime/m6;

    .line 509
    invoke-virtual {v7, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 512
    :cond_18
    return-void
.end method

.method private static final e(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/d10;->d(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final f(Landroidx/compose/material3/e10;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 11
    .param p0    # Landroidx/compose/material3/e10;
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
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/e10;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/material3/t00;",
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
    const v0, -0x4032f612

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object v8

    .line 8
    and-int/lit8 v1, p5, 0x1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    or-int/lit8 v1, p4, 0x6

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    and-int/lit8 v1, p4, 0x6

    .line 17
    if-nez v1, :cond_2

    .line 19
    invoke-interface {v8, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 25
    const/4 v1, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 v1, 0x2

    .line 28
    :goto_0
    or-int/2addr v1, p4

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    move v1, p4

    .line 31
    :goto_1
    and-int/lit8 v2, p5, 0x2

    .line 33
    if-eqz v2, :cond_3

    .line 35
    or-int/lit8 v1, v1, 0x30

    .line 37
    goto :goto_3

    .line 38
    :cond_3
    and-int/lit8 v3, p4, 0x30

    .line 40
    if-nez v3, :cond_5

    .line 42
    invoke-interface {v8, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_4

    .line 48
    const/16 v3, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_4
    const/16 v3, 0x10

    .line 53
    :goto_2
    or-int/2addr v1, v3

    .line 54
    :cond_5
    :goto_3
    and-int/lit8 v3, p5, 0x4

    .line 56
    if-eqz v3, :cond_6

    .line 58
    or-int/lit16 v1, v1, 0x180

    .line 60
    goto :goto_5

    .line 61
    :cond_6
    and-int/lit16 v5, p4, 0x180

    .line 63
    if-nez v5, :cond_8

    .line 65
    invoke-interface {v8, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_7

    .line 71
    const/16 v5, 0x100

    .line 73
    goto :goto_4

    .line 74
    :cond_7
    const/16 v5, 0x80

    .line 76
    :goto_4
    or-int/2addr v1, v5

    .line 77
    :cond_8
    :goto_5
    and-int/lit16 v5, v1, 0x93

    .line 79
    const/16 v6, 0x92

    .line 81
    const/4 v7, 0x0

    .line 82
    if-eq v5, v6, :cond_9

    .line 84
    const/4 v5, 0x1

    .line 85
    goto :goto_6

    .line 86
    :cond_9
    move v5, v7

    .line 87
    :goto_6
    and-int/lit8 v6, v1, 0x1

    .line 89
    invoke-interface {v8, v5, v6}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 92
    move-result v5

    .line 93
    if-eqz v5, :cond_10

    .line 95
    if-eqz v2, :cond_a

    .line 97
    sget-object p1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 99
    :cond_a
    move-object v6, p1

    .line 100
    if-eqz v3, :cond_b

    .line 102
    sget-object p1, Landroidx/compose/material3/a7;->a:Landroidx/compose/material3/a7;

    .line 104
    invoke-virtual {p1}, Landroidx/compose/material3/a7;->a()Lkotlin/jvm/functions/Function3;

    .line 107
    move-result-object p2

    .line 108
    :cond_b
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 111
    move-result p1

    .line 112
    if-eqz p1, :cond_c

    .line 114
    const/4 p1, -0x1

    .line 115
    const-string v2, "androidx.compose.material3.SnackbarHost (SnackbarHost.kt:220)"

    .line 117
    invoke-static {v0, v1, p1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 120
    :cond_c
    invoke-virtual {p0}, Landroidx/compose/material3/e10;->b()Landroidx/compose/material3/t00;

    .line 123
    move-result-object p1

    .line 124
    invoke-static {}, Landroidx/compose/ui/platform/o1;->c()Landroidx/compose/runtime/g6;

    .line 127
    move-result-object v0

    .line 128
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 131
    move-result-object v0

    .line 132
    check-cast v0, Landroidx/compose/ui/platform/c;

    .line 134
    invoke-interface {v8, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 137
    move-result v2

    .line 138
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 141
    move-result v3

    .line 142
    or-int/2addr v2, v3

    .line 143
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 146
    move-result-object v3

    .line 147
    if-nez v2, :cond_d

    .line 149
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 151
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 154
    move-result-object v2

    .line 155
    if-ne v3, v2, :cond_e

    .line 157
    :cond_d
    new-instance v3, Landroidx/compose/material3/d10$c;

    .line 159
    const/4 v2, 0x0

    .line 160
    invoke-direct {v3, p1, v0, v2}, Landroidx/compose/material3/d10$c;-><init>(Landroidx/compose/material3/t00;Landroidx/compose/ui/platform/c;Lkotlin/coroutines/Continuation;)V

    .line 163
    invoke-interface {v8, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 166
    :cond_e
    check-cast v3, Lkotlin/jvm/functions/Function2;

    .line 168
    invoke-static {p1, v3, v8, v7}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 171
    invoke-virtual {p0}, Landroidx/compose/material3/e10;->b()Landroidx/compose/material3/t00;

    .line 174
    move-result-object v5

    .line 175
    and-int/lit16 v9, v1, 0x3f0

    .line 177
    const/4 v10, 0x0

    .line 178
    move-object v7, p2

    .line 179
    invoke-static/range {v5 .. v10}, Landroidx/compose/material3/d10;->d(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 182
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 185
    move-result p1

    .line 186
    if-eqz p1, :cond_f

    .line 188
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 191
    :cond_f
    move-object v2, v6

    .line 192
    move-object v3, v7

    .line 193
    goto :goto_7

    .line 194
    :cond_10
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 197
    move-object v2, p1

    .line 198
    move-object v3, p2

    .line 199
    :goto_7
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 202
    move-result-object p1

    .line 203
    if-eqz p1, :cond_11

    .line 205
    new-instance v0, Landroidx/compose/material3/w00;

    .line 207
    move-object v1, p0

    .line 208
    move v4, p4

    .line 209
    move/from16 v5, p5

    .line 211
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/w00;-><init>(Landroidx/compose/material3/e10;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;II)V

    .line 214
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 216
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 219
    :cond_11
    return-void
.end method

.method private static final g(Landroidx/compose/material3/e10;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/d10;->f(Landroidx/compose/material3/e10;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final synthetic h(Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/d10;->j(Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic i(Landroidx/compose/animation/core/n;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/d10;->l(Landroidx/compose/animation/core/n;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final j(Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;
    .locals 7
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
    new-instance p2, Landroidx/compose/material3/x00;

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
    const-string p2, "androidx.compose.material3.animatedOpacity (SnackbarHost.kt:405)"

    .line 36
    const p5, 0x5558e4ee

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
    new-instance v0, Landroidx/compose/material3/d10$e;

    .line 145
    const/4 v5, 0x0

    .line 146
    move-object v3, p0

    .line 147
    move v2, p1

    .line 148
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/d10$e;-><init>(Landroidx/compose/animation/core/c;ZLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V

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

.method private static final k()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method private static final l(Landroidx/compose/animation/core/n;ZLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
    .locals 7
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
    const-string v0, "androidx.compose.material3.animatedScale (SnackbarHost.kt:415)"

    .line 9
    const v1, 0x753b22a1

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
    new-instance v5, Landroidx/compose/material3/d10$f;

    .line 97
    invoke-direct {v5, v0, p1, p0, v3}, Landroidx/compose/material3/d10$f;-><init>(Landroidx/compose/animation/core/c;ZLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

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

.method public static final m(Landroidx/compose/material3/v00;ZLandroidx/compose/ui/platform/c;)J
    .locals 8
    .param p0    # Landroidx/compose/material3/v00;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/platform/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/d10$d;->a:[I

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
