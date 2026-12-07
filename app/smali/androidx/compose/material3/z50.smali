.class public final Landroidx/compose/material3/z50;
.super Ljava/lang/Object;
.source "TimePickerDialog.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,336:1\n113#2:337\n113#2:340\n240#3:338\n243#3:339\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogDefaults\n*L\n297#1:337\n250#1:340\n302#1:338\n304#1:339\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u00052\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\r\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0014\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013R\u0011\u0010\u0018\u001a\u00020\u00158G\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u00198G\u00a2\u0006\u0006\u001a\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/material3/z50;",
        "",
        "<init>",
        "()V",
        "Lkotlin/Function0;",
        "",
        "onDisplayModeChange",
        "Landroidx/compose/material3/f60;",
        "displayMode",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "c",
        "(Lkotlin/jvm/functions/Function0;ILandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V",
        "e",
        "(ILandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/unit/i;",
        "b",
        "F",
        "h",
        "()F",
        "MinHeightForTimePicker",
        "Landroidx/compose/ui/graphics/h2;",
        "g",
        "(Landroidx/compose/runtime/h0;I)J",
        "containerColor",
        "Landroidx/compose/ui/graphics/j5;",
        "i",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;",
        "shape",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTimePickerDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,336:1\n113#2:337\n113#2:340\n240#3:338\n243#3:339\n*S KotlinDebug\n*F\n+ 1 TimePickerDialog.kt\nandroidx/compose/material3/TimePickerDialogDefaults\n*L\n297#1:337\n250#1:340\n302#1:338\n304#1:339\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/z50;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field public static final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/z50;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/z50;->a:Landroidx/compose/material3/z50;

    .line 8
    const/16 v0, 0x12c

    .line 10
    int-to-float v0, v0

    .line 11
    sput v0, Landroidx/compose/material3/z50;->b:F

    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Landroidx/compose/material3/z50;ILandroidx/compose/ui/g0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/z50;->f(Landroidx/compose/material3/z50;ILandroidx/compose/ui/g0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material3/z50;Lkotlin/jvm/functions/Function0;ILandroidx/compose/ui/g0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material3/z50;->d(Landroidx/compose/material3/z50;Lkotlin/jvm/functions/Function0;ILandroidx/compose/ui/g0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d(Landroidx/compose/material3/z50;Lkotlin/jvm/functions/Function0;ILandroidx/compose/ui/g0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 3
    invoke-static {p4}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-object v1, p1

    .line 9
    move v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/material3/z50;->c(Lkotlin/jvm/functions/Function0;ILandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private static final f(Landroidx/compose/material3/z50;ILandroidx/compose/ui/g0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move v5, p4

    .line 11
    move-object v3, p5

    .line 12
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/material3/z50;->e(ILandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method


# virtual methods
.method public final c(Lkotlin/jvm/functions/Function0;ILandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V
    .locals 16
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;I",
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v3, p2

    .line 3
    move/from16 v5, p5

    .line 5
    const v0, -0x4c824c53

    .line 8
    move-object/from16 v1, p4

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v13

    .line 14
    and-int/lit8 v1, p6, 0x1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    or-int/lit8 v1, v5, 0x6

    .line 20
    move-object/from16 v2, p1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v1, v5, 0x6

    .line 25
    move-object/from16 v2, p1

    .line 27
    if-nez v1, :cond_2

    .line 29
    invoke-interface {v13, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 35
    const/4 v1, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v1, 0x2

    .line 38
    :goto_0
    or-int/2addr v1, v5

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v1, v5

    .line 41
    :goto_1
    and-int/lit8 v4, p6, 0x2

    .line 43
    if-eqz v4, :cond_3

    .line 45
    or-int/lit8 v1, v1, 0x30

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v4, v5, 0x30

    .line 50
    if-nez v4, :cond_5

    .line 52
    invoke-interface {v13, v3}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 55
    move-result v4

    .line 56
    if-eqz v4, :cond_4

    .line 58
    const/16 v4, 0x20

    .line 60
    goto :goto_2

    .line 61
    :cond_4
    const/16 v4, 0x10

    .line 63
    :goto_2
    or-int/2addr v1, v4

    .line 64
    :cond_5
    :goto_3
    and-int/lit8 v4, p6, 0x4

    .line 66
    if-eqz v4, :cond_7

    .line 68
    or-int/lit16 v1, v1, 0x180

    .line 70
    :cond_6
    move-object/from16 v6, p3

    .line 72
    goto :goto_5

    .line 73
    :cond_7
    and-int/lit16 v6, v5, 0x180

    .line 75
    if-nez v6, :cond_6

    .line 77
    move-object/from16 v6, p3

    .line 79
    invoke-interface {v13, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 82
    move-result v7

    .line 83
    if-eqz v7, :cond_8

    .line 85
    const/16 v7, 0x100

    .line 87
    goto :goto_4

    .line 88
    :cond_8
    const/16 v7, 0x80

    .line 90
    :goto_4
    or-int/2addr v1, v7

    .line 91
    :goto_5
    and-int/lit16 v7, v1, 0x93

    .line 93
    const/16 v8, 0x92

    .line 95
    const/4 v9, 0x1

    .line 96
    if-eq v7, v8, :cond_9

    .line 98
    move v7, v9

    .line 99
    goto :goto_6

    .line 100
    :cond_9
    const/4 v7, 0x0

    .line 101
    :goto_6
    and-int/lit8 v8, v1, 0x1

    .line 103
    invoke-interface {v13, v7, v8}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 106
    move-result v7

    .line 107
    if-eqz v7, :cond_d

    .line 109
    if-eqz v4, :cond_a

    .line 111
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 113
    move-object v7, v4

    .line 114
    goto :goto_7

    .line 115
    :cond_a
    move-object v7, v6

    .line 116
    :goto_7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 119
    move-result v4

    .line 120
    if-eqz v4, :cond_b

    .line 122
    const/4 v4, -0x1

    .line 123
    const-string v6, "androidx.compose.material3.TimePickerDialogDefaults.DisplayModeToggle (TimePickerDialog.kt:264)"

    .line 125
    invoke-static {v0, v1, v4, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 128
    :cond_b
    new-instance v0, Landroidx/compose/material3/z50$a;

    .line 130
    invoke-direct {v0, v3}, Landroidx/compose/material3/z50$a;-><init>(I)V

    .line 133
    const/16 v4, 0x36

    .line 135
    const v6, -0x299b08b1

    .line 138
    invoke-static {v6, v9, v0, v13, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 141
    move-result-object v12

    .line 142
    and-int/lit8 v0, v1, 0xe

    .line 144
    const/high16 v4, 0x180000

    .line 146
    or-int/2addr v0, v4

    .line 147
    shr-int/lit8 v1, v1, 0x3

    .line 149
    and-int/lit8 v1, v1, 0x70

    .line 151
    or-int v14, v0, v1

    .line 153
    const/4 v10, 0x0

    .line 154
    const/4 v11, 0x0

    .line 155
    const/4 v8, 0x0

    .line 156
    const/4 v9, 0x0

    .line 157
    const/16 v15, 0x3c

    .line 159
    move-object v6, v2

    .line 160
    invoke-static/range {v6 .. v15}, Landroidx/compose/material3/ei;->D(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 163
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_c

    .line 169
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 172
    :cond_c
    move-object v4, v7

    .line 173
    goto :goto_8

    .line 174
    :cond_d
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->E()V

    .line 177
    move-object v4, v6

    .line 178
    :goto_8
    invoke-interface {v13}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 181
    move-result-object v7

    .line 182
    if-eqz v7, :cond_e

    .line 184
    new-instance v0, Landroidx/compose/material3/y50;

    .line 186
    move-object/from16 v1, p0

    .line 188
    move-object/from16 v2, p1

    .line 190
    move/from16 v6, p6

    .line 192
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/y50;-><init>(Landroidx/compose/material3/z50;Lkotlin/jvm/functions/Function0;ILandroidx/compose/ui/g0;II)V

    .line 195
    check-cast v7, Landroidx/compose/runtime/m6;

    .line 197
    invoke-virtual {v7, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 200
    :cond_e
    return-void
.end method

.method public final e(ILandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;II)V
    .locals 29
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move/from16 v2, p1

    .line 3
    const v0, 0x5c2eb57a

    .line 6
    move-object/from16 v1, p3

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v3, p5, 0x1

    .line 14
    if-eqz v3, :cond_0

    .line 16
    or-int/lit8 v3, p4, 0x6

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    and-int/lit8 v3, p4, 0x6

    .line 21
    if-nez v3, :cond_2

    .line 23
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_1

    .line 29
    const/4 v3, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v3, 0x2

    .line 32
    :goto_0
    or-int v3, p4, v3

    .line 34
    goto :goto_1

    .line 35
    :cond_2
    move/from16 v3, p4

    .line 37
    :goto_1
    and-int/lit8 v4, p5, 0x2

    .line 39
    if-eqz v4, :cond_4

    .line 41
    or-int/lit8 v3, v3, 0x30

    .line 43
    :cond_3
    move-object/from16 v5, p2

    .line 45
    goto :goto_3

    .line 46
    :cond_4
    and-int/lit8 v5, p4, 0x30

    .line 48
    if-nez v5, :cond_3

    .line 50
    move-object/from16 v5, p2

    .line 52
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 55
    move-result v6

    .line 56
    if-eqz v6, :cond_5

    .line 58
    const/16 v6, 0x20

    .line 60
    goto :goto_2

    .line 61
    :cond_5
    const/16 v6, 0x10

    .line 63
    :goto_2
    or-int/2addr v3, v6

    .line 64
    :goto_3
    and-int/lit8 v6, v3, 0x13

    .line 66
    const/16 v7, 0x12

    .line 68
    const/4 v8, 0x0

    .line 69
    if-eq v6, v7, :cond_6

    .line 71
    const/4 v6, 0x1

    .line 72
    goto :goto_4

    .line 73
    :cond_6
    move v6, v8

    .line 74
    :goto_4
    and-int/lit8 v7, v3, 0x1

    .line 76
    invoke-interface {v1, v6, v7}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 79
    move-result v6

    .line 80
    if-eqz v6, :cond_b

    .line 82
    if-eqz v4, :cond_7

    .line 84
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 86
    move-object v9, v4

    .line 87
    goto :goto_5

    .line 88
    :cond_7
    move-object v9, v5

    .line 89
    :goto_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_8

    .line 95
    const/4 v4, -0x1

    .line 96
    const-string v5, "androidx.compose.material3.TimePickerDialogDefaults.Title (TimePickerDialog.kt:294)"

    .line 98
    invoke-static {v0, v3, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 101
    :cond_8
    const/16 v0, 0x14

    .line 103
    int-to-float v13, v0

    .line 104
    const/4 v11, 0x0

    .line 105
    const/4 v12, 0x0

    .line 106
    const/4 v10, 0x0

    .line 107
    const/4 v14, 0x7

    .line 108
    const/4 v15, 0x0

    .line 109
    invoke-static/range {v9 .. v15}, Landroidx/compose/foundation/layout/d8;->w(Landroidx/compose/ui/g0;FFFFILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 112
    move-result-object v4

    .line 113
    move-object v0, v9

    .line 114
    sget-object v3, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 116
    const/4 v5, 0x6

    .line 117
    invoke-virtual {v3, v1, v5}, Landroidx/compose/material3/qj;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/ka0;

    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v3}, Landroidx/compose/material3/ka0;->y()Landroidx/compose/ui/text/v4;

    .line 124
    move-result-object v24

    .line 125
    sget-object v3, Landroidx/compose/material3/f60;->b:Landroidx/compose/material3/f60$a;

    .line 127
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    invoke-static {}, Landroidx/compose/material3/f60;->b()I

    .line 133
    move-result v3

    .line 134
    if-ne v2, v3, :cond_9

    .line 136
    sget v3, Landroidx/compose/material3/qs$b;->W:I

    .line 138
    goto :goto_6

    .line 139
    :cond_9
    sget v3, Landroidx/compose/material3/qs$b;->U:I

    .line 141
    :goto_6
    invoke-static {v3, v1, v8}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 144
    move-result-object v3

    .line 145
    const/16 v23, 0x0

    .line 147
    const/16 v26, 0x0

    .line 149
    const-wide/16 v5, 0x0

    .line 151
    const/4 v7, 0x0

    .line 152
    const-wide/16 v8, 0x0

    .line 154
    const/4 v10, 0x0

    .line 155
    const/4 v11, 0x0

    .line 156
    const/4 v12, 0x0

    .line 157
    const-wide/16 v13, 0x0

    .line 159
    const/4 v15, 0x0

    .line 160
    const/16 v16, 0x0

    .line 162
    const-wide/16 v17, 0x0

    .line 164
    const/16 v19, 0x0

    .line 166
    const/16 v20, 0x0

    .line 168
    const/16 v21, 0x0

    .line 170
    const/16 v22, 0x0

    .line 172
    const/16 v27, 0x0

    .line 174
    const v28, 0x1fffc

    .line 177
    move-object/from16 v25, v1

    .line 179
    invoke-static/range {v3 .. v28}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 182
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 185
    move-result v1

    .line 186
    if-eqz v1, :cond_a

    .line 188
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 191
    :cond_a
    move-object v3, v0

    .line 192
    goto :goto_7

    .line 193
    :cond_b
    move-object/from16 v25, v1

    .line 195
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/h0;->E()V

    .line 198
    move-object v3, v5

    .line 199
    :goto_7
    invoke-interface/range {v25 .. v25}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 202
    move-result-object v6

    .line 203
    if-eqz v6, :cond_c

    .line 205
    new-instance v0, Landroidx/compose/material3/x50;

    .line 207
    move-object/from16 v1, p0

    .line 209
    move/from16 v4, p4

    .line 211
    move/from16 v5, p5

    .line 213
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/x50;-><init>(Landroidx/compose/material3/z50;ILandroidx/compose/ui/g0;II)V

    .line 216
    check-cast v6, Landroidx/compose/runtime/m6;

    .line 218
    invoke-virtual {v6, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 221
    :cond_c
    return-void
.end method

.method public final g(Landroidx/compose/runtime/h0;I)J
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getContainerColor"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.TimePickerDialogDefaults.<get-containerColor> (TimePickerDialog.kt:242)"

    .line 10
    const v2, -0x1a7379d9

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/y;->a:Lc0/y;

    .line 18
    invoke-virtual {p2}, Lc0/y;->f()Lc0/u;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/r6;->r(Lc0/u;Landroidx/compose/runtime/h0;I)J

    .line 26
    move-result-wide p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-wide p1
.end method

.method public final h()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/z50;->b:F

    .line 3
    return v0
.end method

.method public final i(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getShape"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.TimePickerDialogDefaults.<get-shape> (TimePickerDialog.kt:246)"

    .line 10
    const v2, 0x49f9a213

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Lc0/y;->a:Lc0/y;

    .line 18
    invoke-virtual {p2}, Lc0/y;->h()Lc0/j2;

    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x6

    .line 23
    invoke-static {p2, p1, v0}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-object p1
.end method
