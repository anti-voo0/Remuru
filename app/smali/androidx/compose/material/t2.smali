.class public final Landroidx/compose/material/t2;
.super Ljava/lang/Object;
.source "Badge.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material/BadgeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,173:1\n1047#2,6:174\n79#3,6:180\n86#3,3:195\n89#3,2:204\n79#3,6:216\n86#3,3:231\n89#3,2:240\n93#3:245\n79#3,6:257\n86#3,3:272\n89#3,2:281\n93#3:286\n93#3:290\n79#3,6:298\n86#3,3:313\n89#3,2:322\n93#3:327\n347#4,9:186\n356#4:206\n347#4,9:222\n356#4,3:242\n347#4,9:263\n356#4,3:283\n357#4,2:288\n347#4,9:304\n356#4,3:324\n4206#5,6:198\n4206#5,6:234\n4206#5,6:275\n4206#5,6:316\n70#6:207\n68#6,8:208\n77#6:246\n70#6:247\n67#6,9:248\n77#6:287\n68#7:291\n55#7:333\n55#7:335\n99#8,6:292\n106#8:328\n113#9:329\n113#9:330\n113#9:331\n113#9:332\n113#9:334\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material/BadgeKt\n*L\n73#1:174,6\n63#1:180,6\n63#1:195,3\n63#1:204,2\n65#1:216,6\n65#1:231,3\n65#1:240,2\n65#1:245\n70#1:257,6\n70#1:272,3\n70#1:281,2\n70#1:286\n63#1:290\n135#1:298,6\n135#1:313,3\n135#1:322,2\n135#1:327\n63#1:186,9\n63#1:206\n65#1:222,9\n65#1:242,3\n70#1:263,9\n70#1:283,3\n63#1:288,2\n135#1:304,9\n135#1:324,3\n63#1:198,6\n65#1:234,6\n70#1:275,6\n135#1:316,6\n65#1:207\n65#1:208,8\n65#1:246\n70#1:247\n70#1:248,9\n70#1:287\n138#1:291\n168#1:333\n172#1:335\n135#1:292,6\n135#1:328\n155#1:329\n158#1:330\n164#1:331\n168#1:332\n172#1:334\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u001aU\u0010\t\u001a\u00020\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000\u00a2\u0006\u0002\u0008\u0003\u00a2\u0006\u0002\u0008\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u0008\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000\u00a2\u0006\u0002\u0008\u0003\u00a2\u0006\u0002\u0008\u0004H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001aO\u0010\u000f\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000b2 \u0008\u0002\u0010\u0008\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u0003\u00a2\u0006\u0002\u0008\u0004H\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\"\u001a\u0010\u0016\u001a\u00020\u00118\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u001a\u0010\u0019\u001a\u00020\u00118\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0013\u001a\u0004\u0008\u0018\u0010\u0015\"\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001c\"\u001a\u0010 \u001a\u00020\u00118\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u0013\u001a\u0004\u0008\u001f\u0010\u0015\"\u001a\u0010\"\u001a\u00020\u00118\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0013\u001a\u0004\u0008!\u0010\u0015\"\u001a\u0010%\u001a\u00020\u00118\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008#\u0010\u0013\u001a\u0004\u0008$\u0010\u0015\u00a8\u0006&"
    }
    d2 = {
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/h0;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "badge",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "content",
        "i",
        "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/graphics/h2;",
        "backgroundColor",
        "contentColor",
        "Landroidx/compose/foundation/layout/f9;",
        "e",
        "(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/unit/i;",
        "a",
        "F",
        "l",
        "()F",
        "BadgeRadius",
        "b",
        "o",
        "BadgeWithContentRadius",
        "Landroidx/compose/ui/unit/a0;",
        "c",
        "J",
        "BadgeContentFontSize",
        "d",
        "n",
        "BadgeWithContentHorizontalPadding",
        "m",
        "BadgeWithContentHorizontalOffset",
        "f",
        "k",
        "BadgeHorizontalOffset",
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
        "SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material/BadgeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,173:1\n1047#2,6:174\n79#3,6:180\n86#3,3:195\n89#3,2:204\n79#3,6:216\n86#3,3:231\n89#3,2:240\n93#3:245\n79#3,6:257\n86#3,3:272\n89#3,2:281\n93#3:286\n93#3:290\n79#3,6:298\n86#3,3:313\n89#3,2:322\n93#3:327\n347#4,9:186\n356#4:206\n347#4,9:222\n356#4,3:242\n347#4,9:263\n356#4,3:283\n357#4,2:288\n347#4,9:304\n356#4,3:324\n4206#5,6:198\n4206#5,6:234\n4206#5,6:275\n4206#5,6:316\n70#6:207\n68#6,8:208\n77#6:246\n70#6:247\n67#6,9:248\n77#6:287\n68#7:291\n55#7:333\n55#7:335\n99#8,6:292\n106#8:328\n113#9:329\n113#9:330\n113#9:331\n113#9:332\n113#9:334\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material/BadgeKt\n*L\n73#1:174,6\n63#1:180,6\n63#1:195,3\n63#1:204,2\n65#1:216,6\n65#1:231,3\n65#1:240,2\n65#1:245\n70#1:257,6\n70#1:272,3\n70#1:281,2\n70#1:286\n63#1:290\n135#1:298,6\n135#1:313,3\n135#1:322,2\n135#1:327\n63#1:186,9\n63#1:206\n65#1:222,9\n65#1:242,3\n70#1:263,9\n70#1:283,3\n63#1:288,2\n135#1:304,9\n135#1:324,3\n63#1:198,6\n65#1:234,6\n70#1:275,6\n135#1:316,6\n65#1:207\n65#1:208,8\n65#1:246\n70#1:247\n70#1:248,9\n70#1:287\n138#1:291\n168#1:333\n172#1:335\n135#1:292,6\n135#1:328\n155#1:329\n158#1:330\n164#1:331\n168#1:332\n172#1:334\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:J

.field private static final d:F

.field private static final e:F

.field private static final f:F


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    int-to-float v0, v0

    .line 3
    sput v0, Landroidx/compose/material/t2;->a:F

    .line 5
    const/16 v1, 0x8

    .line 7
    int-to-float v1, v1

    .line 8
    sput v1, Landroidx/compose/material/t2;->b:F

    .line 10
    const/16 v1, 0xa

    .line 12
    invoke-static {v1}, Landroidx/compose/ui/unit/b0;->m(I)J

    .line 15
    move-result-wide v1

    .line 16
    sput-wide v1, Landroidx/compose/material/t2;->c:J

    .line 18
    sput v0, Landroidx/compose/material/t2;->d:F

    .line 20
    const/4 v1, 0x6

    .line 21
    int-to-float v1, v1

    .line 22
    neg-float v1, v1

    .line 23
    sput v1, Landroidx/compose/material/t2;->e:F

    .line 25
    neg-float v0, v0

    .line 26
    sput v0, Landroidx/compose/material/t2;->f:F

    .line 28
    return-void
.end method

.method public static synthetic a(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/t2;->h(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material/t2;->j(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/t2;->f(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/t2;->g(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final e(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 17
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x185a
        key = -0x50d5843d
        startOffset = 0x140c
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
            "JJ",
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
    const v0, -0x50d5843d

    .line 6
    move-object/from16 v1, p6

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p8, 0x1

    .line 14
    const/4 v3, 0x2

    .line 15
    if-eqz v2, :cond_0

    .line 17
    or-int/lit8 v4, v7, 0x6

    .line 19
    move v5, v4

    .line 20
    move-object/from16 v4, p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v4, v7, 0x6

    .line 25
    if-nez v4, :cond_2

    .line 27
    move-object/from16 v4, p0

    .line 29
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_1

    .line 35
    const/4 v5, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move v5, v3

    .line 38
    :goto_0
    or-int/2addr v5, v7

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move-object/from16 v4, p0

    .line 42
    move v5, v7

    .line 43
    :goto_1
    and-int/lit8 v6, v7, 0x30

    .line 45
    if-nez v6, :cond_4

    .line 47
    and-int/lit8 v6, p8, 0x2

    .line 49
    move-wide/from16 v8, p1

    .line 51
    if-nez v6, :cond_3

    .line 53
    invoke-interface {v1, v8, v9}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_3

    .line 59
    const/16 v6, 0x20

    .line 61
    goto :goto_2

    .line 62
    :cond_3
    const/16 v6, 0x10

    .line 64
    :goto_2
    or-int/2addr v5, v6

    .line 65
    goto :goto_3

    .line 66
    :cond_4
    move-wide/from16 v8, p1

    .line 68
    :goto_3
    and-int/lit16 v6, v7, 0x180

    .line 70
    if-nez v6, :cond_6

    .line 72
    and-int/lit8 v6, p8, 0x4

    .line 74
    move-wide/from16 v10, p3

    .line 76
    if-nez v6, :cond_5

    .line 78
    invoke-interface {v1, v10, v11}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 81
    move-result v6

    .line 82
    if-eqz v6, :cond_5

    .line 84
    const/16 v6, 0x100

    .line 86
    goto :goto_4

    .line 87
    :cond_5
    const/16 v6, 0x80

    .line 89
    :goto_4
    or-int/2addr v5, v6

    .line 90
    goto :goto_5

    .line 91
    :cond_6
    move-wide/from16 v10, p3

    .line 93
    :goto_5
    and-int/lit8 v6, p8, 0x8

    .line 95
    if-eqz v6, :cond_8

    .line 97
    or-int/lit16 v5, v5, 0xc00

    .line 99
    :cond_7
    move-object/from16 v12, p5

    .line 101
    goto :goto_7

    .line 102
    :cond_8
    and-int/lit16 v12, v7, 0xc00

    .line 104
    if-nez v12, :cond_7

    .line 106
    move-object/from16 v12, p5

    .line 108
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 111
    move-result v13

    .line 112
    if-eqz v13, :cond_9

    .line 114
    const/16 v13, 0x800

    .line 116
    goto :goto_6

    .line 117
    :cond_9
    const/16 v13, 0x400

    .line 119
    :goto_6
    or-int/2addr v5, v13

    .line 120
    :goto_7
    and-int/lit16 v13, v5, 0x493

    .line 122
    const/16 v15, 0x492

    .line 124
    const/4 v14, 0x0

    .line 125
    if-eq v13, v15, :cond_a

    .line 127
    const/4 v13, 0x1

    .line 128
    goto :goto_8

    .line 129
    :cond_a
    move v13, v14

    .line 130
    :goto_8
    and-int/lit8 v15, v5, 0x1

    .line 132
    invoke-interface {v1, v13, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 135
    move-result v13

    .line 136
    if-eqz v13, :cond_1b

    .line 138
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 141
    and-int/lit8 v13, v7, 0x1

    .line 143
    const/4 v15, 0x0

    .line 144
    if-eqz v13, :cond_e

    .line 146
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 149
    move-result v13

    .line 150
    if-eqz v13, :cond_b

    .line 152
    goto :goto_9

    .line 153
    :cond_b
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 156
    and-int/lit8 v2, p8, 0x2

    .line 158
    if-eqz v2, :cond_c

    .line 160
    and-int/lit8 v5, v5, -0x71

    .line 162
    :cond_c
    and-int/lit8 v2, p8, 0x4

    .line 164
    if-eqz v2, :cond_d

    .line 166
    and-int/lit16 v5, v5, -0x381

    .line 168
    :cond_d
    move-object v2, v4

    .line 169
    goto :goto_b

    .line 170
    :cond_e
    :goto_9
    if-eqz v2, :cond_f

    .line 172
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 174
    goto :goto_a

    .line 175
    :cond_f
    move-object v2, v4

    .line 176
    :goto_a
    and-int/lit8 v4, p8, 0x2

    .line 178
    if-eqz v4, :cond_10

    .line 180
    sget-object v4, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 182
    const/4 v8, 0x6

    .line 183
    invoke-virtual {v4, v1, v8}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 186
    move-result-object v4

    .line 187
    invoke-virtual {v4}, Landroidx/compose/material/a6;->d()J

    .line 190
    move-result-wide v8

    .line 191
    and-int/lit8 v5, v5, -0x71

    .line 193
    :cond_10
    and-int/lit8 v4, p8, 0x4

    .line 195
    if-eqz v4, :cond_11

    .line 197
    shr-int/lit8 v4, v5, 0x3

    .line 199
    and-int/lit8 v4, v4, 0xe

    .line 201
    invoke-static {v8, v9, v1, v4}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 204
    move-result-wide v10

    .line 205
    and-int/lit16 v4, v5, -0x381

    .line 207
    move v5, v4

    .line 208
    :cond_11
    if-eqz v6, :cond_12

    .line 210
    move-object v12, v15

    .line 211
    :cond_12
    :goto_b
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 214
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 217
    move-result v4

    .line 218
    if-eqz v4, :cond_13

    .line 220
    const/4 v4, -0x1

    .line 221
    const-string v6, "androidx.compose.material.Badge (Badge.kt:129)"

    .line 223
    invoke-static {v0, v5, v4, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 226
    :cond_13
    if-eqz v12, :cond_14

    .line 228
    sget v0, Landroidx/compose/material/t2;->b:F

    .line 230
    goto :goto_c

    .line 231
    :cond_14
    sget v0, Landroidx/compose/material/t2;->a:F

    .line 233
    :goto_c
    invoke-static {v0}, Landroidx/compose/foundation/shape/o;->h(F)Landroidx/compose/foundation/shape/n;

    .line 236
    move-result-object v4

    .line 237
    int-to-float v5, v3

    .line 238
    mul-float/2addr v0, v5

    .line 239
    invoke-static {v2, v0, v0}, Landroidx/compose/foundation/layout/u9;->a(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 242
    move-result-object v0

    .line 243
    invoke-static {v0, v8, v9, v4}, Landroidx/compose/foundation/y;->c(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 246
    move-result-object v0

    .line 247
    invoke-static {v0, v4}, Landroidx/compose/ui/draw/l;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 250
    move-result-object v0

    .line 251
    sget v4, Landroidx/compose/material/t2;->d:F

    .line 253
    const/4 v5, 0x0

    .line 254
    invoke-static {v0, v4, v5, v3, v15}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 257
    move-result-object v0

    .line 258
    sget-object v3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 260
    invoke-virtual {v3}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 263
    move-result-object v3

    .line 264
    sget-object v4, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 266
    invoke-virtual {v4}, Landroidx/compose/foundation/layout/t;->m()Landroidx/compose/foundation/layout/t$f;

    .line 269
    move-result-object v4

    .line 270
    const/16 v5, 0x36

    .line 272
    invoke-static {v4, v3, v1, v5}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 275
    move-result-object v3

    .line 276
    invoke-static {v1, v14}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 279
    move-result v4

    .line 280
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 283
    move-result-object v6

    .line 284
    invoke-static {v1, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 287
    move-result-object v0

    .line 288
    sget-object v13, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 290
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 293
    move-result-object v14

    .line 294
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 297
    move-result-object v16

    .line 298
    if-eqz v16, :cond_1a

    .line 300
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->A()V

    .line 303
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 306
    move-result v15

    .line 307
    if-eqz v15, :cond_15

    .line 309
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 312
    goto :goto_d

    .line 313
    :cond_15
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->v()V

    .line 316
    :goto_d
    invoke-static {v13, v1, v3, v1, v6}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 319
    move-result-object v3

    .line 320
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 323
    move-result v6

    .line 324
    if-nez v6, :cond_16

    .line 326
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 329
    move-result-object v6

    .line 330
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 333
    move-result-object v14

    .line 334
    invoke-static {v6, v14}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 337
    move-result v6

    .line 338
    if-nez v6, :cond_17

    .line 340
    :cond_16
    invoke-static {v4, v1, v4, v3}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 343
    :cond_17
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 346
    move-result-object v3

    .line 347
    invoke-static {v1, v0, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 350
    sget-object v0, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 352
    if-eqz v12, :cond_18

    .line 354
    const v3, 0x2cae9d07

    .line 357
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 360
    invoke-static {}, Landroidx/compose/material/d7;->a()Landroidx/compose/runtime/g6;

    .line 363
    move-result-object v3

    .line 364
    invoke-static {v10, v11}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 367
    move-result-object v4

    .line 368
    invoke-virtual {v3, v4}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 371
    move-result-object v3

    .line 372
    new-instance v4, Landroidx/compose/material/p2;

    .line 374
    invoke-direct {v4, v12, v0}, Landroidx/compose/material/p2;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f9;)V

    .line 377
    const v0, 0x46a6f5c2

    .line 380
    const/4 v6, 0x1

    .line 381
    invoke-static {v0, v6, v4, v1, v5}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 384
    move-result-object v0

    .line 385
    sget v4, Landroidx/compose/runtime/h6;->i:I

    .line 387
    or-int/lit8 v4, v4, 0x30

    .line 389
    invoke-static {v3, v0, v1, v4}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 392
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 395
    goto :goto_e

    .line 396
    :cond_18
    const v0, 0x2cb2a91b

    .line 399
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 402
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 405
    :goto_e
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->y()V

    .line 408
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 411
    move-result v0

    .line 412
    if-eqz v0, :cond_19

    .line 414
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 417
    :cond_19
    :goto_f
    move-wide v4, v10

    .line 418
    move-object v6, v12

    .line 419
    goto :goto_10

    .line 420
    :cond_1a
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 423
    throw v15

    .line 424
    :cond_1b
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 427
    move-object v2, v4

    .line 428
    goto :goto_f

    .line 429
    :goto_10
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 432
    move-result-object v10

    .line 433
    if-eqz v10, :cond_1c

    .line 435
    new-instance v0, Landroidx/compose/material/q2;

    .line 437
    move-object v1, v2

    .line 438
    move-wide v2, v8

    .line 439
    move/from16 v8, p8

    .line 441
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material/q2;-><init>(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;II)V

    .line 444
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 446
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 449
    :cond_1c
    return-void
.end method

.method private static final f(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 37
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1848
        key = 0x46a6f5c2
        startOffset = 0x178e
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    move/from16 v1, p3

    .line 5
    and-int/lit8 v2, v1, 0x3

    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eq v2, v3, :cond_0

    .line 11
    move v2, v4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v2, 0x0

    .line 14
    :goto_0
    and-int/lit8 v3, v1, 0x1

    .line 16
    invoke-interface {v0, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_2

    .line 22
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_1

    .line 28
    const/4 v2, -0x1

    .line 29
    const-string v3, "androidx.compose.material.Badge.<anonymous>.<anonymous> (Badge.kt:146)"

    .line 31
    const v5, 0x46a6f5c2

    .line 34
    invoke-static {v5, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 37
    :cond_1
    sget-object v1, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 39
    const/4 v2, 0x6

    .line 40
    invoke-virtual {v1, v0, v2}, Landroidx/compose/material/sc;->c(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/rq;

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v1}, Landroidx/compose/material/rq;->e()Landroidx/compose/ui/text/v4;

    .line 47
    move-result-object v5

    .line 48
    sget-wide v8, Landroidx/compose/material/t2;->c:J

    .line 50
    const v35, 0xfffffd

    .line 53
    const/16 v36, 0x0

    .line 55
    const-wide/16 v6, 0x0

    .line 57
    const/4 v10, 0x0

    .line 58
    const/4 v11, 0x0

    .line 59
    const/4 v12, 0x0

    .line 60
    const/4 v13, 0x0

    .line 61
    const/4 v14, 0x0

    .line 62
    const-wide/16 v15, 0x0

    .line 64
    const/16 v17, 0x0

    .line 66
    const/16 v18, 0x0

    .line 68
    const/16 v19, 0x0

    .line 70
    const-wide/16 v20, 0x0

    .line 72
    const/16 v22, 0x0

    .line 74
    const/16 v23, 0x0

    .line 76
    const/16 v24, 0x0

    .line 78
    const/16 v25, 0x0

    .line 80
    const/16 v26, 0x0

    .line 82
    const-wide/16 v27, 0x0

    .line 84
    const/16 v29, 0x0

    .line 86
    const/16 v30, 0x0

    .line 88
    const/16 v31, 0x0

    .line 90
    const/16 v32, 0x0

    .line 92
    const/16 v33, 0x0

    .line 94
    const/16 v34, 0x0

    .line 96
    invoke-static/range {v5 .. v36}, Landroidx/compose/ui/text/v4;->m(Landroidx/compose/ui/text/v4;JJLandroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/r0;Landroidx/compose/ui/text/font/y;Ljava/lang/String;JLandroidx/compose/ui/text/style/a;Landroidx/compose/ui/text/style/u;La1/e;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/h5;Landroidx/compose/ui/graphics/drawscope/i;IIJLandroidx/compose/ui/text/style/w;Landroidx/compose/ui/text/b1;Landroidx/compose/ui/text/style/j;IILandroidx/compose/ui/text/style/y;ILjava/lang/Object;)Landroidx/compose/ui/text/v4;

    .line 99
    move-result-object v1

    .line 100
    new-instance v2, Landroidx/compose/material/o2;

    .line 102
    move-object/from16 v3, p0

    .line 104
    move-object/from16 v5, p1

    .line 106
    invoke-direct {v2, v3, v5}, Landroidx/compose/material/o2;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f9;)V

    .line 109
    const/16 v3, 0x36

    .line 111
    const v5, -0x774ae14d

    .line 114
    invoke-static {v5, v4, v2, v0, v3}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 117
    move-result-object v2

    .line 118
    const/16 v3, 0x30

    .line 120
    invoke-static {v1, v2, v0, v3}, Landroidx/compose/material/hq;->l(Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 123
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_3

    .line 129
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 132
    goto :goto_1

    .line 133
    :cond_2
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 136
    :cond_3
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    return-object v0
.end method

.method private static final g(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1839
        key = -0x774ae14d
        startOffset = 0x182c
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
    const-string v1, "androidx.compose.material.Badge.<anonymous>.<anonymous>.<anonymous> (Badge.kt:147)"

    .line 27
    const v3, -0x774ae14d

    .line 30
    invoke-static {v3, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object p3

    .line 37
    invoke-interface {p0, p1, p2, p3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_3

    .line 46
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 53
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-wide v2, p1

    .line 9
    move-wide v4, p3

    .line 10
    move-object v6, p5

    .line 11
    move/from16 v9, p7

    .line 13
    move-object/from16 v7, p8

    .line 15
    invoke-static/range {v1 .. v9}, Landroidx/compose/material/t2;->e(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p0
.end method

.method public static final i(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 17
    .param p0    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x11bd
        key = 0x358cd4f8
        startOffset = 0x961
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/h0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/h0;",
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
    const v0, 0x358cd4f8

    .line 10
    move-object/from16 v2, p3

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v2

    .line 16
    and-int/lit8 v5, v4, 0x6

    .line 18
    if-nez v5, :cond_1

    .line 20
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_0

    .line 26
    const/4 v5, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v5, 0x2

    .line 29
    :goto_0
    or-int/2addr v5, v4

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v5, v4

    .line 32
    :goto_1
    and-int/lit8 v6, p5, 0x2

    .line 34
    if-eqz v6, :cond_3

    .line 36
    or-int/lit8 v5, v5, 0x30

    .line 38
    :cond_2
    move-object/from16 v7, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v7, v4, 0x30

    .line 43
    if-nez v7, :cond_2

    .line 45
    move-object/from16 v7, p1

    .line 47
    invoke-interface {v2, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v8

    .line 51
    if-eqz v8, :cond_4

    .line 53
    const/16 v8, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v8, 0x10

    .line 58
    :goto_2
    or-int/2addr v5, v8

    .line 59
    :goto_3
    and-int/lit16 v8, v4, 0x180

    .line 61
    if-nez v8, :cond_6

    .line 63
    invoke-interface {v2, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 66
    move-result v8

    .line 67
    if-eqz v8, :cond_5

    .line 69
    const/16 v8, 0x100

    .line 71
    goto :goto_4

    .line 72
    :cond_5
    const/16 v8, 0x80

    .line 74
    :goto_4
    or-int/2addr v5, v8

    .line 75
    :cond_6
    and-int/lit16 v8, v5, 0x93

    .line 77
    const/16 v9, 0x92

    .line 79
    const/4 v10, 0x0

    .line 80
    if-eq v8, v9, :cond_7

    .line 82
    const/4 v8, 0x1

    .line 83
    goto :goto_5

    .line 84
    :cond_7
    move v8, v10

    .line 85
    :goto_5
    and-int/lit8 v9, v5, 0x1

    .line 87
    invoke-interface {v2, v8, v9}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 90
    move-result v8

    .line 91
    if-eqz v8, :cond_17

    .line 93
    if-eqz v6, :cond_8

    .line 95
    sget-object v6, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 97
    goto :goto_6

    .line 98
    :cond_8
    move-object v6, v7

    .line 99
    :goto_6
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 102
    move-result v7

    .line 103
    if-eqz v7, :cond_9

    .line 105
    const/4 v7, -0x1

    .line 106
    const-string v8, "androidx.compose.material.BadgedBox (Badge.kt:61)"

    .line 108
    invoke-static {v0, v5, v7, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 111
    :cond_9
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 114
    move-result-object v0

    .line 115
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 117
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 120
    move-result-object v7

    .line 121
    if-ne v0, v7, :cond_a

    .line 123
    sget-object v0, Landroidx/compose/material/t2$a;->a:Landroidx/compose/material/t2$a;

    .line 125
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 128
    :cond_a
    check-cast v0, Landroidx/compose/ui/layout/f1;

    .line 130
    invoke-static {v2, v10}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 133
    move-result v7

    .line 134
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 137
    move-result-object v8

    .line 138
    invoke-static {v2, v6}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 141
    move-result-object v9

    .line 142
    sget-object v11, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 144
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 147
    move-result-object v12

    .line 148
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 151
    move-result-object v13

    .line 152
    if-eqz v13, :cond_16

    .line 154
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->A()V

    .line 157
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 160
    move-result v13

    .line 161
    if-eqz v13, :cond_b

    .line 163
    invoke-interface {v2, v12}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 166
    goto :goto_7

    .line 167
    :cond_b
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->v()V

    .line 170
    :goto_7
    invoke-static {v11, v2, v0, v2, v8}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 173
    move-result-object v0

    .line 174
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 177
    move-result v8

    .line 178
    if-nez v8, :cond_c

    .line 180
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 183
    move-result-object v8

    .line 184
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    move-result-object v12

    .line 188
    invoke-static {v8, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 191
    move-result v8

    .line 192
    if-nez v8, :cond_d

    .line 194
    :cond_c
    invoke-static {v7, v2, v7, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 197
    :cond_d
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 200
    move-result-object v0

    .line 201
    invoke-static {v2, v9, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 204
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 206
    const-string v7, "anchor"

    .line 208
    invoke-static {v0, v7}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 211
    move-result-object v7

    .line 212
    sget-object v8, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 214
    invoke-virtual {v8}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 217
    move-result-object v9

    .line 218
    shl-int/lit8 v12, v5, 0x3

    .line 220
    and-int/lit16 v12, v12, 0x1c00

    .line 222
    or-int/lit8 v12, v12, 0x36

    .line 224
    invoke-static {v9, v10}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 227
    move-result-object v9

    .line 228
    invoke-static {v2, v10}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 231
    move-result v13

    .line 232
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 235
    move-result-object v15

    .line 236
    invoke-static {v2, v7}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 239
    move-result-object v7

    .line 240
    const/16 p1, 0x0

    .line 242
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 245
    move-result-object v14

    .line 246
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 249
    move-result-object v16

    .line 250
    if-eqz v16, :cond_15

    .line 252
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->A()V

    .line 255
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 258
    move-result v16

    .line 259
    if-eqz v16, :cond_e

    .line 261
    invoke-interface {v2, v14}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 264
    goto :goto_8

    .line 265
    :cond_e
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->v()V

    .line 268
    :goto_8
    invoke-static {v11, v2, v9, v2, v15}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 271
    move-result-object v9

    .line 272
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 275
    move-result v14

    .line 276
    if-nez v14, :cond_f

    .line 278
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 281
    move-result-object v14

    .line 282
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 285
    move-result-object v15

    .line 286
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 289
    move-result v14

    .line 290
    if-nez v14, :cond_10

    .line 292
    :cond_f
    invoke-static {v13, v2, v13, v9}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 295
    :cond_10
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 298
    move-result-object v9

    .line 299
    invoke-static {v2, v7, v9}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 302
    sget-object v7, Landroidx/compose/foundation/layout/i0;->a:Landroidx/compose/foundation/layout/i0;

    .line 304
    shr-int/lit8 v9, v12, 0x6

    .line 306
    and-int/lit8 v9, v9, 0x70

    .line 308
    or-int/lit8 v9, v9, 0x6

    .line 310
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 313
    move-result-object v9

    .line 314
    invoke-interface {v3, v7, v2, v9}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 317
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->y()V

    .line 320
    const-string v9, "badge"

    .line 322
    invoke-static {v0, v9}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 325
    move-result-object v0

    .line 326
    shl-int/lit8 v5, v5, 0x9

    .line 328
    and-int/lit16 v5, v5, 0x1c00

    .line 330
    or-int/lit8 v5, v5, 0x6

    .line 332
    invoke-virtual {v8}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 335
    move-result-object v8

    .line 336
    invoke-static {v8, v10}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 339
    move-result-object v8

    .line 340
    invoke-static {v2, v10}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 343
    move-result v9

    .line 344
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 347
    move-result-object v10

    .line 348
    invoke-static {v2, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 351
    move-result-object v0

    .line 352
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 355
    move-result-object v12

    .line 356
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 359
    move-result-object v13

    .line 360
    if-eqz v13, :cond_14

    .line 362
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->A()V

    .line 365
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 368
    move-result v13

    .line 369
    if-eqz v13, :cond_11

    .line 371
    invoke-interface {v2, v12}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 374
    goto :goto_9

    .line 375
    :cond_11
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->v()V

    .line 378
    :goto_9
    invoke-static {v11, v2, v8, v2, v10}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 381
    move-result-object v8

    .line 382
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 385
    move-result v10

    .line 386
    if-nez v10, :cond_12

    .line 388
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 391
    move-result-object v10

    .line 392
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 395
    move-result-object v12

    .line 396
    invoke-static {v10, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 399
    move-result v10

    .line 400
    if-nez v10, :cond_13

    .line 402
    :cond_12
    invoke-static {v9, v2, v9, v8}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 405
    :cond_13
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 408
    move-result-object v8

    .line 409
    invoke-static {v2, v0, v8}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 412
    shr-int/lit8 v0, v5, 0x6

    .line 414
    and-int/lit8 v0, v0, 0x70

    .line 416
    or-int/lit8 v0, v0, 0x6

    .line 418
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 421
    move-result-object v0

    .line 422
    invoke-interface {v1, v7, v2, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 425
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->y()V

    .line 428
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->y()V

    .line 431
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 434
    move-result v0

    .line 435
    if-eqz v0, :cond_18

    .line 437
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 440
    goto :goto_a

    .line 441
    :cond_14
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 444
    throw p1

    .line 445
    :cond_15
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 448
    throw p1

    .line 449
    :cond_16
    const/16 p1, 0x0

    .line 451
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 454
    throw p1

    .line 455
    :cond_17
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 458
    move-object v6, v7

    .line 459
    :cond_18
    :goto_a
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 462
    move-result-object v7

    .line 463
    if-eqz v7, :cond_19

    .line 465
    new-instance v0, Landroidx/compose/material/n2;

    .line 467
    move/from16 v5, p5

    .line 469
    move-object v2, v6

    .line 470
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/n2;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;II)V

    .line 473
    check-cast v7, Landroidx/compose/runtime/m6;

    .line 475
    invoke-virtual {v7, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 478
    :cond_19
    return-void
.end method

.method private static final j(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/t2;->i(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final k()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/t2;->f:F

    .line 3
    return v0
.end method

.method public static final l()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/t2;->a:F

    .line 3
    return v0
.end method

.method public static final m()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/t2;->e:F

    .line 3
    return v0
.end method

.method public static final n()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/t2;->d:F

    .line 3
    return v0
.end method

.method public static final o()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/t2;->b:F

    .line 3
    return v0
.end method
