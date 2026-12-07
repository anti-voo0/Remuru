.class public final Landroidx/compose/material3/k2;
.super Ljava/lang/Object;
.source "Badge.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,235:1\n1282#2,6:236\n79#3,6:242\n86#3,3:257\n89#3,2:266\n79#3,6:278\n86#3,3:293\n89#3,2:302\n93#3:307\n79#3,6:319\n86#3,3:334\n89#3,2:343\n93#3:348\n93#3:352\n79#3,6:359\n86#3,3:374\n89#3,2:383\n93#3:388\n347#4,9:248\n356#4:268\n347#4,9:284\n356#4,3:304\n347#4,9:325\n356#4,3:345\n357#4,2:350\n347#4,9:365\n356#4,3:385\n4206#5,6:260\n4206#5,6:296\n4206#5,6:337\n4206#5,6:377\n70#6:269\n68#6,8:270\n77#6:308\n70#6:309\n67#6,9:310\n77#6:349\n99#7,6:353\n106#7:389\n54#8:390\n85#9:391\n113#10:392\n113#10:393\n113#10:394\n113#10:395\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt\n*L\n79#1:236,6\n69#1:242,6\n69#1:257,3\n69#1:266,2\n72#1:278,6\n72#1:293,3\n72#1:302,2\n72#1:307\n77#1:319,6\n77#1:334,3\n77#1:343,2\n77#1:348\n69#1:352\n166#1:359,6\n166#1:374,3\n166#1:383,2\n166#1:388\n69#1:248,9\n69#1:268\n72#1:284,9\n72#1:304,3\n77#1:325,9\n77#1:345,3\n69#1:350,2\n166#1:365,9\n166#1:385,3\n69#1:260,6\n72#1:296,6\n77#1:337,6\n166#1:377,6\n72#1:269\n72#1:270,8\n72#1:308\n77#1:309\n77#1:310,9\n77#1:349\n166#1:353,6\n166#1:389\n228#1:390\n228#1:391\n201#1:392\n207#1:393\n208#1:394\n214#1:395\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001aU\u0010\t\u001a\u00020\u00022\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000\u00a2\u0006\u0002\u0008\u0003\u00a2\u0006\u0002\u0008\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u0008\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000\u00a2\u0006\u0002\u0008\u0003\u00a2\u0006\u0002\u0008\u0004H\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u001aO\u0010\u000f\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000b2 \u0008\u0002\u0010\u0008\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u0003\u00a2\u0006\u0002\u0008\u0004H\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u00020\u0006*\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\"\u001a\u0010\u0018\u001a\u00020\u00138\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\"\u001a\u0010\u001b\u001a\u00020\u00138\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u0015\u001a\u0004\u0008\u001a\u0010\u0017\"\u001a\u0010\u001e\u001a\u00020\u00138\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u0015\u001a\u0004\u0008\u001d\u0010\u0017\"\u001a\u0010!\u001a\u00020\u00138\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010\u0015\u001a\u0004\u0008 \u0010\u0017\"\u001a\u0010\'\u001a\u00020\"8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&\"\u001a\u0010,\u001a\u00020(8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010)\u001a\u0004\u0008*\u0010+\u00a8\u0006-"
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
        "h",
        "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "contentColor",
        "Landroidx/compose/foundation/layout/f9;",
        "f",
        "(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "j",
        "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/unit/i;",
        "a",
        "F",
        "r",
        "()F",
        "BadgeWithContentHorizontalPadding",
        "b",
        "q",
        "BadgeWithContentHorizontalOffset",
        "c",
        "s",
        "BadgeWithContentVerticalOffset",
        "d",
        "o",
        "BadgeOffset",
        "Landroidx/compose/ui/layout/v;",
        "e",
        "Landroidx/compose/ui/layout/v;",
        "p",
        "()Landroidx/compose/ui/layout/v;",
        "BadgeTopRuler",
        "Landroidx/compose/ui/layout/u3;",
        "Landroidx/compose/ui/layout/u3;",
        "n",
        "()Landroidx/compose/ui/layout/u3;",
        "BadgeEndRuler",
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
        "SMAP\nBadge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,235:1\n1282#2,6:236\n79#3,6:242\n86#3,3:257\n89#3,2:266\n79#3,6:278\n86#3,3:293\n89#3,2:302\n93#3:307\n79#3,6:319\n86#3,3:334\n89#3,2:343\n93#3:348\n93#3:352\n79#3,6:359\n86#3,3:374\n89#3,2:383\n93#3:388\n347#4,9:248\n356#4:268\n347#4,9:284\n356#4,3:304\n347#4,9:325\n356#4,3:345\n357#4,2:350\n347#4,9:365\n356#4,3:385\n4206#5,6:260\n4206#5,6:296\n4206#5,6:337\n4206#5,6:377\n70#6:269\n68#6,8:270\n77#6:308\n70#6:309\n67#6,9:310\n77#6:349\n99#7,6:353\n106#7:389\n54#8:390\n85#9:391\n113#10:392\n113#10:393\n113#10:394\n113#10:395\n*S KotlinDebug\n*F\n+ 1 Badge.kt\nandroidx/compose/material3/BadgeKt\n*L\n79#1:236,6\n69#1:242,6\n69#1:257,3\n69#1:266,2\n72#1:278,6\n72#1:293,3\n72#1:302,2\n72#1:307\n77#1:319,6\n77#1:334,3\n77#1:343,2\n77#1:348\n69#1:352\n166#1:359,6\n166#1:374,3\n166#1:383,2\n166#1:388\n69#1:248,9\n69#1:268\n72#1:284,9\n72#1:304,3\n77#1:325,9\n77#1:345,3\n69#1:350,2\n166#1:365,9\n166#1:385,3\n69#1:260,6\n72#1:296,6\n77#1:337,6\n166#1:377,6\n72#1:269\n72#1:270,8\n72#1:308\n77#1:309\n77#1:310,9\n77#1:349\n166#1:353,6\n166#1:389\n228#1:390\n228#1:391\n201#1:392\n207#1:393\n208#1:394\n214#1:395\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:Landroidx/compose/ui/layout/v;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Landroidx/compose/ui/layout/u3;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    int-to-float v0, v0

    .line 3
    sput v0, Landroidx/compose/material3/k2;->a:F

    .line 5
    const/16 v0, 0xc

    .line 7
    int-to-float v0, v0

    .line 8
    sput v0, Landroidx/compose/material3/k2;->b:F

    .line 10
    const/16 v0, 0xe

    .line 12
    int-to-float v0, v0

    .line 13
    sput v0, Landroidx/compose/material3/k2;->c:F

    .line 15
    const/4 v0, 0x6

    .line 16
    int-to-float v0, v0

    .line 17
    sput v0, Landroidx/compose/material3/k2;->d:F

    .line 19
    new-instance v0, Landroidx/compose/ui/layout/v;

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, v1, v1}, Landroidx/compose/ui/layout/d3;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    sput-object v0, Landroidx/compose/material3/k2;->e:Landroidx/compose/ui/layout/v;

    .line 27
    new-instance v0, Landroidx/compose/ui/layout/u3;

    .line 29
    invoke-direct {v0, v1, v1}, Landroidx/compose/ui/layout/d3;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 32
    sput-object v0, Landroidx/compose/material3/k2;->f:Landroidx/compose/ui/layout/u3;

    .line 34
    return-void
.end method

.method public static synthetic a(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/k2;->g(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/k2;->i(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/k2;->k(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/k2;->m(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/ui/layout/f3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/k2;->l(Landroidx/compose/ui/layout/f3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final f(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 18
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
    const v0, 0x552176fc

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
    if-eq v13, v15, :cond_a

    .line 126
    const/4 v13, 0x1

    .line 127
    goto :goto_8

    .line 128
    :cond_a
    const/4 v13, 0x0

    .line 129
    :goto_8
    and-int/lit8 v15, v5, 0x1

    .line 131
    invoke-interface {v1, v13, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 134
    move-result v13

    .line 135
    if-eqz v13, :cond_1d

    .line 137
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 140
    and-int/lit8 v13, v7, 0x1

    .line 142
    const/4 v15, 0x0

    .line 143
    const/4 v14, 0x6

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
    sget-object v4, Landroidx/compose/material3/e2;->a:Landroidx/compose/material3/e2;

    .line 182
    invoke-virtual {v4, v1, v14}, Landroidx/compose/material3/e2;->a(Landroidx/compose/runtime/h0;I)J

    .line 185
    move-result-wide v8

    .line 186
    and-int/lit8 v5, v5, -0x71

    .line 188
    :cond_10
    and-int/lit8 v4, p8, 0x4

    .line 190
    if-eqz v4, :cond_11

    .line 192
    shr-int/lit8 v4, v5, 0x3

    .line 194
    and-int/lit8 v4, v4, 0xe

    .line 196
    invoke-static {v8, v9, v1, v4}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 199
    move-result-wide v10

    .line 200
    and-int/lit16 v4, v5, -0x381

    .line 202
    move v5, v4

    .line 203
    :cond_11
    if-eqz v6, :cond_12

    .line 205
    move-object v12, v15

    .line 206
    :cond_12
    :goto_b
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 209
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 212
    move-result v4

    .line 213
    if-eqz v4, :cond_13

    .line 215
    const/4 v4, -0x1

    .line 216
    const-string v6, "androidx.compose.material3.Badge (Badge.kt:155)"

    .line 218
    invoke-static {v0, v5, v4, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 221
    :cond_13
    sget-object v0, Lc0/h;->a:Lc0/h;

    .line 223
    if-eqz v12, :cond_14

    .line 225
    invoke-virtual {v0}, Lc0/h;->f()F

    .line 228
    move-result v0

    .line 229
    goto :goto_c

    .line 230
    :cond_14
    invoke-virtual {v0}, Lc0/h;->h()F

    .line 233
    move-result v0

    .line 234
    :goto_c
    if-eqz v12, :cond_15

    .line 236
    const v4, -0x3ea52f2e

    .line 239
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 242
    sget-object v4, Lc0/h;->a:Lc0/h;

    .line 244
    invoke-virtual {v4}, Lc0/h;->e()Lc0/j2;

    .line 247
    move-result-object v4

    .line 248
    invoke-static {v4, v1, v14}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 251
    move-result-object v4

    .line 252
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 255
    goto :goto_d

    .line 256
    :cond_15
    const v4, -0x3ea44f09

    .line 259
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 262
    sget-object v4, Lc0/h;->a:Lc0/h;

    .line 264
    invoke-virtual {v4}, Lc0/h;->g()Lc0/j2;

    .line 267
    move-result-object v4

    .line 268
    invoke-static {v4, v1, v14}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 271
    move-result-object v4

    .line 272
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 275
    :goto_d
    invoke-static {v2, v0, v0}, Landroidx/compose/foundation/layout/u9;->a(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 278
    move-result-object v0

    .line 279
    invoke-static {v0, v8, v9, v4}, Landroidx/compose/foundation/y;->c(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 282
    move-result-object v0

    .line 283
    if-eqz v12, :cond_16

    .line 285
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 287
    sget v6, Landroidx/compose/material3/k2;->a:F

    .line 289
    const/4 v13, 0x0

    .line 290
    invoke-static {v4, v6, v13, v3, v15}, Landroidx/compose/foundation/layout/d8;->u(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 293
    move-result-object v3

    .line 294
    goto :goto_e

    .line 295
    :cond_16
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 297
    :goto_e
    invoke-interface {v0, v3}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 300
    move-result-object v0

    .line 301
    sget-object v3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 303
    invoke-virtual {v3}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 306
    move-result-object v3

    .line 307
    sget-object v4, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 309
    invoke-virtual {v4}, Landroidx/compose/foundation/layout/t;->m()Landroidx/compose/foundation/layout/t$f;

    .line 312
    move-result-object v4

    .line 313
    const/16 v6, 0x36

    .line 315
    invoke-static {v4, v3, v1, v6}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 318
    move-result-object v3

    .line 319
    const/4 v4, 0x0

    .line 320
    invoke-static {v1, v4}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 323
    move-result v4

    .line 324
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 327
    move-result-object v13

    .line 328
    invoke-static {v1, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 331
    move-result-object v0

    .line 332
    move-object/from16 v16, v15

    .line 334
    sget-object v15, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 336
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 339
    move-result-object v6

    .line 340
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 343
    move-result-object v17

    .line 344
    if-eqz v17, :cond_1c

    .line 346
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->A()V

    .line 349
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 352
    move-result v16

    .line 353
    if-eqz v16, :cond_17

    .line 355
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 358
    goto :goto_f

    .line 359
    :cond_17
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->v()V

    .line 362
    :goto_f
    invoke-static {v15, v1, v3, v1, v13}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 365
    move-result-object v3

    .line 366
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 369
    move-result v6

    .line 370
    if-nez v6, :cond_18

    .line 372
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 375
    move-result-object v6

    .line 376
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 379
    move-result-object v13

    .line 380
    invoke-static {v6, v13}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 383
    move-result v6

    .line 384
    if-nez v6, :cond_19

    .line 386
    :cond_18
    invoke-static {v4, v1, v4, v3}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 389
    :cond_19
    invoke-virtual {v15}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 392
    move-result-object v3

    .line 393
    invoke-static {v1, v0, v3}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 396
    sget-object v0, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 398
    if-eqz v12, :cond_1a

    .line 400
    const v3, 0x50378236

    .line 403
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 406
    sget-object v3, Lc0/h;->a:Lc0/h;

    .line 408
    invoke-virtual {v3}, Lc0/h;->d()Lc0/f3;

    .line 411
    move-result-object v3

    .line 412
    invoke-static {v3, v1, v14}, Landroidx/compose/material3/ma0;->e(Lc0/f3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;

    .line 415
    move-result-object v3

    .line 416
    new-instance v4, Landroidx/compose/material3/k2$a;

    .line 418
    invoke-direct {v4, v12, v0}, Landroidx/compose/material3/k2$a;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f9;)V

    .line 421
    const v0, 0x2049e075

    .line 424
    const/4 v6, 0x1

    .line 425
    const/16 v13, 0x36

    .line 427
    invoke-static {v0, v6, v4, v1, v13}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 430
    move-result-object v0

    .line 431
    shr-int/lit8 v4, v5, 0x6

    .line 433
    and-int/lit8 v4, v4, 0xe

    .line 435
    or-int/lit16 v4, v4, 0x180

    .line 437
    move-object/from16 p3, v0

    .line 439
    move-object/from16 p4, v1

    .line 441
    move-object/from16 p2, v3

    .line 443
    move/from16 p5, v4

    .line 445
    move-wide/from16 p0, v10

    .line 447
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/internal/k3;->b(JLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 450
    move-object/from16 v0, p4

    .line 452
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 455
    goto :goto_10

    .line 456
    :cond_1a
    move-object v0, v1

    .line 457
    const v1, 0x503c7e8a

    .line 460
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 463
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 466
    :goto_10
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->y()V

    .line 469
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 472
    move-result v1

    .line 473
    if-eqz v1, :cond_1b

    .line 475
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 478
    :cond_1b
    move-object v1, v2

    .line 479
    :goto_11
    move-wide v2, v8

    .line 480
    move-wide v4, v10

    .line 481
    move-object v6, v12

    .line 482
    goto :goto_12

    .line 483
    :cond_1c
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 486
    throw v16

    .line 487
    :cond_1d
    move-object v0, v1

    .line 488
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 491
    move-object v1, v4

    .line 492
    goto :goto_11

    .line 493
    :goto_12
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 496
    move-result-object v9

    .line 497
    if-eqz v9, :cond_1e

    .line 499
    new-instance v0, Landroidx/compose/material3/h2;

    .line 501
    move/from16 v8, p8

    .line 503
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/h2;-><init>(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;II)V

    .line 506
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 508
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 511
    :cond_1e
    return-void
.end method

.method private static final g(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v1 .. v9}, Landroidx/compose/material3/k2;->f(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    return-object p0
.end method

.method public static final h(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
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
    const v0, -0x64f5bb99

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
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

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
    const/16 v9, 0x92

    .line 93
    const/4 v10, 0x0

    .line 94
    if-eq v8, v9, :cond_9

    .line 96
    const/4 v8, 0x1

    .line 97
    goto :goto_6

    .line 98
    :cond_9
    move v8, v10

    .line 99
    :goto_6
    and-int/lit8 v9, v5, 0x1

    .line 101
    invoke-interface {v2, v8, v9}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 104
    move-result v8

    .line 105
    if-eqz v8, :cond_19

    .line 107
    if-eqz v6, :cond_a

    .line 109
    sget-object v6, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 111
    goto :goto_7

    .line 112
    :cond_a
    move-object v6, v7

    .line 113
    :goto_7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 116
    move-result v7

    .line 117
    if-eqz v7, :cond_b

    .line 119
    const/4 v7, -0x1

    .line 120
    const-string v8, "androidx.compose.material3.BadgedBox (Badge.kt:67)"

    .line 122
    invoke-static {v0, v5, v7, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 125
    :cond_b
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 128
    move-result-object v0

    .line 129
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 131
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 134
    move-result-object v7

    .line 135
    if-ne v0, v7, :cond_c

    .line 137
    sget-object v0, Landroidx/compose/material3/k2$b;->a:Landroidx/compose/material3/k2$b;

    .line 139
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 142
    :cond_c
    check-cast v0, Landroidx/compose/ui/layout/f1;

    .line 144
    invoke-static {v2, v10}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 147
    move-result v7

    .line 148
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 151
    move-result-object v8

    .line 152
    invoke-static {v2, v6}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 155
    move-result-object v9

    .line 156
    sget-object v11, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 158
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 161
    move-result-object v12

    .line 162
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 165
    move-result-object v13

    .line 166
    if-eqz v13, :cond_18

    .line 168
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->A()V

    .line 171
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 174
    move-result v13

    .line 175
    if-eqz v13, :cond_d

    .line 177
    invoke-interface {v2, v12}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 180
    goto :goto_8

    .line 181
    :cond_d
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->v()V

    .line 184
    :goto_8
    invoke-static {v11, v2, v0, v2, v8}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 187
    move-result-object v0

    .line 188
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 191
    move-result v8

    .line 192
    if-nez v8, :cond_e

    .line 194
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 197
    move-result-object v8

    .line 198
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 201
    move-result-object v12

    .line 202
    invoke-static {v8, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 205
    move-result v8

    .line 206
    if-nez v8, :cond_f

    .line 208
    :cond_e
    invoke-static {v7, v2, v7, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 211
    :cond_f
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 214
    move-result-object v0

    .line 215
    invoke-static {v2, v9, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 218
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 220
    const-string v7, "anchor"

    .line 222
    invoke-static {v0, v7}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 225
    move-result-object v7

    .line 226
    sget-object v8, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 228
    invoke-virtual {v8}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 231
    move-result-object v9

    .line 232
    shl-int/lit8 v12, v5, 0x3

    .line 234
    and-int/lit16 v12, v12, 0x1c00

    .line 236
    or-int/lit8 v12, v12, 0x36

    .line 238
    invoke-static {v9, v10}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 241
    move-result-object v9

    .line 242
    invoke-static {v2, v10}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 245
    move-result v13

    .line 246
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 249
    move-result-object v15

    .line 250
    invoke-static {v2, v7}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 253
    move-result-object v7

    .line 254
    const/16 p1, 0x0

    .line 256
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 259
    move-result-object v14

    .line 260
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 263
    move-result-object v16

    .line 264
    if-eqz v16, :cond_17

    .line 266
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->A()V

    .line 269
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 272
    move-result v16

    .line 273
    if-eqz v16, :cond_10

    .line 275
    invoke-interface {v2, v14}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 278
    goto :goto_9

    .line 279
    :cond_10
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->v()V

    .line 282
    :goto_9
    invoke-static {v11, v2, v9, v2, v15}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 285
    move-result-object v9

    .line 286
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 289
    move-result v14

    .line 290
    if-nez v14, :cond_11

    .line 292
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 295
    move-result-object v14

    .line 296
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 299
    move-result-object v15

    .line 300
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 303
    move-result v14

    .line 304
    if-nez v14, :cond_12

    .line 306
    :cond_11
    invoke-static {v13, v2, v13, v9}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 309
    :cond_12
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 312
    move-result-object v9

    .line 313
    invoke-static {v2, v7, v9}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 316
    sget-object v7, Landroidx/compose/foundation/layout/i0;->a:Landroidx/compose/foundation/layout/i0;

    .line 318
    shr-int/lit8 v9, v12, 0x6

    .line 320
    and-int/lit8 v9, v9, 0x70

    .line 322
    or-int/lit8 v9, v9, 0x6

    .line 324
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 327
    move-result-object v9

    .line 328
    invoke-interface {v3, v7, v2, v9}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 331
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->y()V

    .line 334
    const-string v9, "badge"

    .line 336
    invoke-static {v0, v9}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 339
    move-result-object v0

    .line 340
    shl-int/lit8 v5, v5, 0x9

    .line 342
    and-int/lit16 v5, v5, 0x1c00

    .line 344
    or-int/lit8 v5, v5, 0x6

    .line 346
    invoke-virtual {v8}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 349
    move-result-object v8

    .line 350
    invoke-static {v8, v10}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 353
    move-result-object v8

    .line 354
    invoke-static {v2, v10}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 357
    move-result v9

    .line 358
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 361
    move-result-object v10

    .line 362
    invoke-static {v2, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 365
    move-result-object v0

    .line 366
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 369
    move-result-object v12

    .line 370
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 373
    move-result-object v13

    .line 374
    if-eqz v13, :cond_16

    .line 376
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->A()V

    .line 379
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 382
    move-result v13

    .line 383
    if-eqz v13, :cond_13

    .line 385
    invoke-interface {v2, v12}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 388
    goto :goto_a

    .line 389
    :cond_13
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->v()V

    .line 392
    :goto_a
    invoke-static {v11, v2, v8, v2, v10}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 395
    move-result-object v8

    .line 396
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->Y()Z

    .line 399
    move-result v10

    .line 400
    if-nez v10, :cond_14

    .line 402
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 405
    move-result-object v10

    .line 406
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 409
    move-result-object v12

    .line 410
    invoke-static {v10, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 413
    move-result v10

    .line 414
    if-nez v10, :cond_15

    .line 416
    :cond_14
    invoke-static {v9, v2, v9, v8}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 419
    :cond_15
    invoke-virtual {v11}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 422
    move-result-object v8

    .line 423
    invoke-static {v2, v0, v8}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 426
    shr-int/lit8 v0, v5, 0x6

    .line 428
    and-int/lit8 v0, v0, 0x70

    .line 430
    or-int/lit8 v0, v0, 0x6

    .line 432
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 435
    move-result-object v0

    .line 436
    invoke-interface {v1, v7, v2, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 439
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->y()V

    .line 442
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->y()V

    .line 445
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 448
    move-result v0

    .line 449
    if-eqz v0, :cond_1a

    .line 451
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 454
    goto :goto_b

    .line 455
    :cond_16
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 458
    throw p1

    .line 459
    :cond_17
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 462
    throw p1

    .line 463
    :cond_18
    const/16 p1, 0x0

    .line 465
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 468
    throw p1

    .line 469
    :cond_19
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 472
    move-object v6, v7

    .line 473
    :cond_1a
    :goto_b
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 476
    move-result-object v7

    .line 477
    if-eqz v7, :cond_1b

    .line 479
    new-instance v0, Landroidx/compose/material3/f2;

    .line 481
    move/from16 v5, p5

    .line 483
    move-object v2, v6

    .line 484
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/f2;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;II)V

    .line 487
    check-cast v7, Landroidx/compose/runtime/m6;

    .line 489
    invoke-virtual {v7, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 492
    :cond_1b
    return-void
.end method

.method private static final i(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/k2;->h(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method

.method public static final j(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/g2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {p0, v0}, Landroidx/compose/ui/layout/v0;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final k(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/compose/ui/unit/c;->x()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p1, v0, v1}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 12
    move-result v1

    .line 13
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 16
    move-result v2

    .line 17
    new-instance v4, Landroidx/compose/material3/i2;

    .line 19
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 22
    new-instance v5, Landroidx/compose/material3/j2;

    .line 24
    invoke-direct {v5, p1}, Landroidx/compose/material3/j2;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v6, 0x4

    .line 30
    move-object v0, p0

    .line 31
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/layout/h1;->m6(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method private static final l(Landroidx/compose/ui/layout/f3;)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/k2;->f:Landroidx/compose/ui/layout/u3;

    .line 3
    invoke-interface {p0}, Landroidx/compose/ui/layout/f3;->X()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Landroidx/compose/ui/layout/j0;->b()J

    .line 10
    move-result-wide v1

    .line 11
    const/16 v3, 0x20

    .line 13
    shr-long/2addr v1, v3

    .line 14
    long-to-int v1, v1

    .line 15
    int-to-float v1, v1

    .line 16
    invoke-interface {p0, v0, v1}, Landroidx/compose/ui/layout/f3;->Q2(Landroidx/compose/ui/layout/d3;F)V

    .line 19
    sget-object v0, Landroidx/compose/material3/k2;->e:Landroidx/compose/ui/layout/v;

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-interface {p0, v0, v1}, Landroidx/compose/ui/layout/f3;->Q2(Landroidx/compose/ui/layout/d3;F)V

    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p0
.end method

.method private static final m(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v1, p0

    .line 7
    move-object v0, p1

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->P(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    return-object p0
.end method

.method public static final n()Landroidx/compose/ui/layout/u3;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/k2;->f:Landroidx/compose/ui/layout/u3;

    .line 3
    return-object v0
.end method

.method public static final o()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/k2;->d:F

    .line 3
    return v0
.end method

.method public static final p()Landroidx/compose/ui/layout/v;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/k2;->e:Landroidx/compose/ui/layout/v;

    .line 3
    return-object v0
.end method

.method public static final q()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/k2;->b:F

    .line 3
    return v0
.end method

.method public static final r()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/k2;->a:F

    .line 3
    return v0
.end method

.method public static final s()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/k2;->c:F

    .line 3
    return v0
.end method
