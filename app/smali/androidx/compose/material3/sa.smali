.class public final Landroidx/compose/material3/sa;
.super Ljava/lang/Object;
.source "DateRangePicker.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerDefaults\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1118:1\n156#2:1119\n174#2:1120\n159#2:1121\n162#2:1122\n114#2:1123\n138#2:1124\n114#2:1125\n138#2:1126\n1282#3,6:1127\n113#4:1133\n99#5,6:1134\n106#5:1170\n79#6,6:1140\n86#6,3:1155\n89#6,2:1164\n93#6:1169\n347#7,9:1146\n356#7,3:1166\n4206#8,6:1158\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerDefaults\n*L\n376#1:1119\n382#1:1120\n411#1:1121\n412#1:1122\n483#1:1123\n484#1:1124\n495#1:1125\n496#1:1126\n505#1:1127,6\n510#1:1133\n503#1:1134,6\n503#1:1170\n503#1:1140,6\n503#1:1155,3\n503#1:1164,2\n503#1:1169\n503#1:1146,9\n503#1:1166,3\n503#1:1158,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0098\u0001\u0010\u001b\u001a\u00020\u00132\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012\u00a2\u0006\u0002\u0008\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012\u00a2\u0006\u0002\u0008\u00142\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012\u00a2\u0006\u0002\u0008\u00142\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u0019H\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ+\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\rH\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJG\u0010\u001f\u001a\u00020\u00132\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\rH\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 \u00a8\u0006!"
    }
    d2 = {
        "Landroidx/compose/material3/sa;",
        "",
        "<init>",
        "()V",
        "",
        "selectedStartDateMillis",
        "selectedEndDateMillis",
        "Landroidx/compose/material3/hd;",
        "displayMode",
        "Landroidx/compose/material3/b8;",
        "dateFormatter",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/graphics/h2;",
        "contentColor",
        "",
        "startDateText",
        "endDateText",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "startDatePlaceholder",
        "endDatePlaceholder",
        "datesDelimiter",
        "Ljava/util/Locale;",
        "Landroidx/compose/material3/CalendarLocale;",
        "locale",
        "e",
        "(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/Locale;Landroidx/compose/runtime/h0;II)V",
        "j",
        "(ILandroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V",
        "f",
        "(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V",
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
        "SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerDefaults\n+ 2 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1118:1\n156#2:1119\n174#2:1120\n159#2:1121\n162#2:1122\n114#2:1123\n138#2:1124\n114#2:1125\n138#2:1126\n1282#3,6:1127\n113#4:1133\n99#5,6:1134\n106#5:1170\n79#6,6:1140\n86#6,3:1155\n89#6,2:1164\n93#6:1169\n347#7,9:1146\n356#7,3:1166\n4206#8,6:1158\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerDefaults\n*L\n376#1:1119\n382#1:1120\n411#1:1121\n412#1:1122\n483#1:1123\n484#1:1124\n495#1:1125\n496#1:1126\n505#1:1127,6\n510#1:1133\n503#1:1134,6\n503#1:1170\n503#1:1140,6\n503#1:1155,3\n503#1:1164,2\n503#1:1169\n503#1:1146,9\n503#1:1166,3\n503#1:1158,6\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/sa;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/sa;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/sa;->a:Landroidx/compose/material3/sa;

    .line 8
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

.method public static synthetic a(Landroidx/compose/material3/sa;ILandroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/sa;->k(Landroidx/compose/material3/sa;ILandroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material3/sa;Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/Locale;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p17}, Landroidx/compose/material3/sa;->h(Landroidx/compose/material3/sa;Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/Locale;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/material3/sa;Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/sa;->i(Landroidx/compose/material3/sa;Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/sa;->g(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final e(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/Locale;Landroidx/compose/runtime/h0;II)V
    .locals 44
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            "I",
            "Landroidx/compose/material3/b8;",
            "Landroidx/compose/ui/g0;",
            "J",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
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
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/util/Locale;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p1

    .line 3
    move-object/from16 v6, p2

    .line 5
    move/from16 v7, p3

    .line 7
    move-object/from16 v0, p4

    .line 9
    move-object/from16 v8, p5

    .line 11
    move-object/from16 v9, p8

    .line 13
    move-object/from16 v10, p9

    .line 15
    move-object/from16 v11, p10

    .line 17
    move-object/from16 v12, p11

    .line 19
    move-object/from16 v13, p12

    .line 21
    move-object/from16 v2, p13

    .line 23
    move/from16 v15, p15

    .line 25
    const v3, 0x52552ab0

    .line 28
    move-object/from16 v4, p14

    .line 30
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 33
    move-result-object v14

    .line 34
    and-int/lit8 v4, v15, 0x6

    .line 36
    move/from16 p14, v4

    .line 38
    if-nez p14, :cond_1

    .line 40
    invoke-interface {v14, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 43
    move-result v16

    .line 44
    if-eqz v16, :cond_0

    .line 46
    const/16 v16, 0x4

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/16 v16, 0x2

    .line 51
    :goto_0
    or-int v16, v15, v16

    .line 53
    goto :goto_1

    .line 54
    :cond_1
    move/from16 v16, v15

    .line 56
    :goto_1
    and-int/lit8 v17, v15, 0x30

    .line 58
    const/16 v18, 0x10

    .line 60
    const/16 v19, 0x20

    .line 62
    if-nez v17, :cond_3

    .line 64
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 67
    move-result v17

    .line 68
    if-eqz v17, :cond_2

    .line 70
    move/from16 v17, v19

    .line 72
    goto :goto_2

    .line 73
    :cond_2
    move/from16 v17, v18

    .line 75
    :goto_2
    or-int v16, v16, v17

    .line 77
    :cond_3
    and-int/lit16 v4, v15, 0x180

    .line 79
    if-nez v4, :cond_5

    .line 81
    invoke-interface {v14, v7}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_4

    .line 87
    const/16 v4, 0x100

    .line 89
    goto :goto_3

    .line 90
    :cond_4
    const/16 v4, 0x80

    .line 92
    :goto_3
    or-int v16, v16, v4

    .line 94
    :cond_5
    and-int/lit16 v4, v15, 0xc00

    .line 96
    if-nez v4, :cond_8

    .line 98
    and-int/lit16 v4, v15, 0x1000

    .line 100
    if-nez v4, :cond_6

    .line 102
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 105
    move-result v4

    .line 106
    goto :goto_4

    .line 107
    :cond_6
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 110
    move-result v4

    .line 111
    :goto_4
    if-eqz v4, :cond_7

    .line 113
    const/16 v4, 0x800

    .line 115
    goto :goto_5

    .line 116
    :cond_7
    const/16 v4, 0x400

    .line 118
    :goto_5
    or-int v16, v16, v4

    .line 120
    :cond_8
    and-int/lit16 v4, v15, 0x6000

    .line 122
    if-nez v4, :cond_a

    .line 124
    invoke-interface {v14, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 127
    move-result v4

    .line 128
    if-eqz v4, :cond_9

    .line 130
    const/16 v4, 0x4000

    .line 132
    goto :goto_6

    .line 133
    :cond_9
    const/16 v4, 0x2000

    .line 135
    :goto_6
    or-int v16, v16, v4

    .line 137
    :cond_a
    const/high16 v4, 0x30000

    .line 139
    and-int/2addr v4, v15

    .line 140
    if-nez v4, :cond_c

    .line 142
    move-wide/from16 v4, p6

    .line 144
    invoke-interface {v14, v4, v5}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 147
    move-result v20

    .line 148
    if-eqz v20, :cond_b

    .line 150
    const/high16 v20, 0x20000

    .line 152
    goto :goto_7

    .line 153
    :cond_b
    const/high16 v20, 0x10000

    .line 155
    :goto_7
    or-int v16, v16, v20

    .line 157
    goto :goto_8

    .line 158
    :cond_c
    move-wide/from16 v4, p6

    .line 160
    :goto_8
    const/high16 v20, 0x180000

    .line 162
    and-int v20, v15, v20

    .line 164
    if-nez v20, :cond_e

    .line 166
    invoke-interface {v14, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 169
    move-result v20

    .line 170
    if-eqz v20, :cond_d

    .line 172
    const/high16 v20, 0x100000

    .line 174
    goto :goto_9

    .line 175
    :cond_d
    const/high16 v20, 0x80000

    .line 177
    :goto_9
    or-int v16, v16, v20

    .line 179
    :cond_e
    const/high16 v20, 0xc00000

    .line 181
    and-int v20, v15, v20

    .line 183
    if-nez v20, :cond_10

    .line 185
    invoke-interface {v14, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 188
    move-result v20

    .line 189
    if-eqz v20, :cond_f

    .line 191
    const/high16 v20, 0x800000

    .line 193
    goto :goto_a

    .line 194
    :cond_f
    const/high16 v20, 0x400000

    .line 196
    :goto_a
    or-int v16, v16, v20

    .line 198
    :cond_10
    const/high16 v20, 0x6000000

    .line 200
    and-int v20, v15, v20

    .line 202
    if-nez v20, :cond_12

    .line 204
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 207
    move-result v20

    .line 208
    if-eqz v20, :cond_11

    .line 210
    const/high16 v20, 0x4000000

    .line 212
    goto :goto_b

    .line 213
    :cond_11
    const/high16 v20, 0x2000000

    .line 215
    :goto_b
    or-int v16, v16, v20

    .line 217
    :cond_12
    const/high16 v20, 0x30000000

    .line 219
    and-int v20, v15, v20

    .line 221
    if-nez v20, :cond_14

    .line 223
    invoke-interface {v14, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 226
    move-result v20

    .line 227
    if-eqz v20, :cond_13

    .line 229
    const/high16 v20, 0x20000000

    .line 231
    goto :goto_c

    .line 232
    :cond_13
    const/high16 v20, 0x10000000

    .line 234
    :goto_c
    or-int v16, v16, v20

    .line 236
    :cond_14
    move/from16 v4, v16

    .line 238
    and-int/lit8 v5, p16, 0x6

    .line 240
    if-nez v5, :cond_16

    .line 242
    invoke-interface {v14, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 245
    move-result v5

    .line 246
    if-eqz v5, :cond_15

    .line 248
    const/4 v5, 0x4

    .line 249
    goto :goto_d

    .line 250
    :cond_15
    const/4 v5, 0x2

    .line 251
    :goto_d
    or-int v5, p16, v5

    .line 253
    goto :goto_e

    .line 254
    :cond_16
    move/from16 v5, p16

    .line 256
    :goto_e
    and-int/lit8 v16, p16, 0x30

    .line 258
    if-nez v16, :cond_18

    .line 260
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 263
    move-result v16

    .line 264
    if-eqz v16, :cond_17

    .line 266
    move/from16 v18, v19

    .line 268
    :cond_17
    or-int v5, v5, v18

    .line 270
    :cond_18
    const v16, 0x12492493

    .line 273
    and-int v3, v4, v16

    .line 275
    const v6, 0x12492492

    .line 278
    const/4 v15, 0x0

    .line 279
    if-ne v3, v6, :cond_1a

    .line 281
    and-int/lit8 v3, v5, 0x13

    .line 283
    const/16 v6, 0x12

    .line 285
    if-eq v3, v6, :cond_19

    .line 287
    goto :goto_f

    .line 288
    :cond_19
    move v3, v15

    .line 289
    goto :goto_10

    .line 290
    :cond_1a
    :goto_f
    const/4 v3, 0x1

    .line 291
    :goto_10
    and-int/lit8 v6, v4, 0x1

    .line 293
    invoke-interface {v14, v3, v6}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 296
    move-result v3

    .line 297
    if-eqz v3, :cond_2e

    .line 299
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 302
    move-result v3

    .line 303
    if-eqz v3, :cond_1b

    .line 305
    const-string v3, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:468)"

    .line 307
    const v6, 0x52552ab0

    .line 310
    invoke-static {v6, v4, v5, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 313
    :cond_1b
    move v3, v5

    .line 314
    const/4 v5, 0x0

    .line 315
    move v6, v3

    .line 316
    const/4 v3, 0x0

    .line 317
    move/from16 v17, v4

    .line 319
    const/4 v4, 0x4

    .line 320
    move/from16 v43, v6

    .line 322
    move/from16 v42, v17

    .line 324
    const/4 v6, 0x4

    .line 325
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/b8;->b(Landroidx/compose/material3/b8;Ljava/lang/Long;Ljava/util/Locale;ZILjava/lang/Object;)Ljava/lang/String;

    .line 328
    move-result-object v17

    .line 329
    move-object/from16 v6, p1

    .line 331
    move-object/from16 v1, p2

    .line 333
    move-object/from16 v0, p4

    .line 335
    move-object/from16 v2, p13

    .line 337
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/b8;->b(Landroidx/compose/material3/b8;Ljava/lang/Long;Ljava/util/Locale;ZILjava/lang/Object;)Ljava/lang/String;

    .line 340
    move-result-object v3

    .line 341
    const/4 v4, 0x1

    .line 342
    invoke-interface {v0, v6, v2, v4}, Landroidx/compose/material3/b8;->c(Ljava/lang/Long;Ljava/util/Locale;Z)Ljava/lang/String;

    .line 345
    move-result-object v5

    .line 346
    const-string v4, ""

    .line 348
    if-nez v5, :cond_20

    .line 350
    const v5, 0x25020ef7

    .line 353
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 356
    sget-object v5, Landroidx/compose/material3/hd;->b:Landroidx/compose/material3/hd$a;

    .line 358
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 361
    invoke-static {}, Landroidx/compose/material3/hd;->b()I

    .line 364
    move-result v5

    .line 365
    if-ne v7, v5, :cond_1c

    .line 367
    const/4 v5, 0x1

    .line 368
    goto :goto_11

    .line 369
    :cond_1c
    move v5, v15

    .line 370
    :goto_11
    if-eqz v5, :cond_1d

    .line 372
    const v5, 0x11b5c583

    .line 375
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 378
    sget v5, Landroidx/compose/material3/qs$b;->q:I

    .line 380
    invoke-static {v5, v14, v15}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 383
    move-result-object v5

    .line 384
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 387
    goto :goto_13

    .line 388
    :cond_1d
    invoke-static {}, Landroidx/compose/material3/hd;->a()I

    .line 391
    move-result v5

    .line 392
    if-ne v7, v5, :cond_1e

    .line 394
    const/4 v5, 0x1

    .line 395
    goto :goto_12

    .line 396
    :cond_1e
    move v5, v15

    .line 397
    :goto_12
    if-eqz v5, :cond_1f

    .line 399
    const v5, 0x11b5d11e

    .line 402
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 405
    sget v5, Landroidx/compose/material3/qs$b;->l:I

    .line 407
    invoke-static {v5, v14, v15}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 410
    move-result-object v5

    .line 411
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 414
    goto :goto_13

    .line 415
    :cond_1f
    const v5, 0x25056fee

    .line 418
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 421
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 424
    move-object v5, v4

    .line 425
    :goto_13
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 428
    :goto_14
    move-object v15, v5

    .line 429
    const/4 v5, 0x1

    .line 430
    goto :goto_15

    .line 431
    :cond_20
    const v15, 0x11b5a72b

    .line 434
    invoke-interface {v14, v15}, Landroidx/compose/runtime/h0;->N(I)V

    .line 437
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 440
    goto :goto_14

    .line 441
    :goto_15
    invoke-interface {v0, v1, v2, v5}, Landroidx/compose/material3/b8;->c(Ljava/lang/Long;Ljava/util/Locale;Z)Ljava/lang/String;

    .line 444
    move-result-object v16

    .line 445
    if-nez v16, :cond_25

    .line 447
    const v5, 0x25098d17

    .line 450
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 453
    sget-object v5, Landroidx/compose/material3/hd;->b:Landroidx/compose/material3/hd$a;

    .line 455
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 458
    invoke-static {}, Landroidx/compose/material3/hd;->b()I

    .line 461
    move-result v5

    .line 462
    if-ne v7, v5, :cond_21

    .line 464
    const/4 v5, 0x1

    .line 465
    goto :goto_16

    .line 466
    :cond_21
    const/4 v5, 0x0

    .line 467
    :goto_16
    if-eqz v5, :cond_22

    .line 469
    const v4, 0x11b60363

    .line 472
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 475
    sget v4, Landroidx/compose/material3/qs$b;->q:I

    .line 477
    const/4 v5, 0x0

    .line 478
    invoke-static {v4, v14, v5}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 481
    move-result-object v4

    .line 482
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 485
    goto :goto_18

    .line 486
    :cond_22
    invoke-static {}, Landroidx/compose/material3/hd;->a()I

    .line 489
    move-result v5

    .line 490
    if-ne v7, v5, :cond_23

    .line 492
    const/16 v19, 0x1

    .line 494
    goto :goto_17

    .line 495
    :cond_23
    const/16 v19, 0x0

    .line 497
    :goto_17
    if-eqz v19, :cond_24

    .line 499
    const v4, 0x11b60efe

    .line 502
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 505
    sget v4, Landroidx/compose/material3/qs$b;->l:I

    .line 507
    const/4 v5, 0x0

    .line 508
    invoke-static {v4, v14, v5}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 511
    move-result-object v4

    .line 512
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 515
    goto :goto_18

    .line 516
    :cond_24
    const v5, 0x250cee0e

    .line 519
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 522
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 525
    :goto_18
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 528
    goto :goto_19

    .line 529
    :cond_25
    const v4, 0x11b5e549

    .line 532
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 535
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->J()V

    .line 538
    move-object/from16 v4, v16

    .line 540
    :goto_19
    const-string v5, ": "

    .line 542
    invoke-static {v9, v5, v15}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 545
    move-result-object v15

    .line 546
    invoke-static {v10, v5, v4}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 549
    move-result-object v4

    .line 550
    invoke-interface {v14, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 553
    move-result v5

    .line 554
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 557
    move-result v16

    .line 558
    or-int v5, v5, v16

    .line 560
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 563
    move-result-object v0

    .line 564
    if-nez v5, :cond_26

    .line 566
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 568
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 571
    move-result-object v5

    .line 572
    if-ne v0, v5, :cond_27

    .line 574
    :cond_26
    new-instance v0, Landroidx/compose/material3/oa;

    .line 576
    invoke-direct {v0, v15, v4}, Landroidx/compose/material3/oa;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 579
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 582
    :cond_27
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 584
    invoke-static {v8, v0}, Landroidx/compose/ui/semantics/y;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 587
    move-result-object v0

    .line 588
    sget-object v4, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 590
    invoke-virtual {v4}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 593
    move-result-object v4

    .line 594
    sget-object v5, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 596
    const/4 v15, 0x4

    .line 597
    int-to-float v15, v15

    .line 598
    invoke-virtual {v5, v15}, Landroidx/compose/foundation/layout/t;->G(F)Landroidx/compose/foundation/layout/t$f;

    .line 601
    move-result-object v5

    .line 602
    const/16 v15, 0x36

    .line 604
    invoke-static {v5, v4, v14, v15}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 607
    move-result-object v4

    .line 608
    const/4 v5, 0x0

    .line 609
    invoke-static {v14, v5}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 612
    move-result v5

    .line 613
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 616
    move-result-object v15

    .line 617
    invoke-static {v14, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 620
    move-result-object v0

    .line 621
    sget-object v1, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 623
    invoke-virtual {v1}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 626
    move-result-object v2

    .line 627
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 630
    move-result-object v16

    .line 631
    if-eqz v16, :cond_2d

    .line 633
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->A()V

    .line 636
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->Y()Z

    .line 639
    move-result v16

    .line 640
    if-eqz v16, :cond_28

    .line 642
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 645
    goto :goto_1a

    .line 646
    :cond_28
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->v()V

    .line 649
    :goto_1a
    invoke-static {v1, v14, v4, v14, v15}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 652
    move-result-object v2

    .line 653
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->Y()Z

    .line 656
    move-result v4

    .line 657
    if-nez v4, :cond_29

    .line 659
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 662
    move-result-object v4

    .line 663
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 666
    move-result-object v15

    .line 667
    invoke-static {v4, v15}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 670
    move-result v4

    .line 671
    if-nez v4, :cond_2a

    .line 673
    :cond_29
    invoke-static {v5, v14, v5, v2}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 676
    :cond_2a
    invoke-virtual {v1}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 679
    move-result-object v1

    .line 680
    invoke-static {v14, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 683
    if-eqz v17, :cond_2b

    .line 685
    const v0, -0xa92b407

    .line 688
    invoke-interface {v14, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 691
    shr-int/lit8 v0, v42, 0x9

    .line 693
    and-int/lit16 v0, v0, 0x380

    .line 695
    const/16 v36, 0x0

    .line 697
    const/16 v37, 0x0

    .line 699
    move-object/from16 v16, v17

    .line 701
    const/16 v17, 0x0

    .line 703
    const/16 v20, 0x0

    .line 705
    const-wide/16 v21, 0x0

    .line 707
    const/16 v23, 0x0

    .line 709
    const/16 v24, 0x0

    .line 711
    const/16 v25, 0x0

    .line 713
    const-wide/16 v26, 0x0

    .line 715
    const/16 v28, 0x0

    .line 717
    const/16 v29, 0x0

    .line 719
    const-wide/16 v30, 0x0

    .line 721
    const/16 v32, 0x0

    .line 723
    const/16 v33, 0x0

    .line 725
    const/16 v34, 0x0

    .line 727
    const/16 v35, 0x0

    .line 729
    const/16 v40, 0x0

    .line 731
    const v41, 0x3fffa

    .line 734
    move-wide/from16 v18, p6

    .line 736
    move/from16 v39, v0

    .line 738
    move-object/from16 v38, v14

    .line 740
    invoke-static/range {v16 .. v41}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 743
    move-object/from16 v0, v38

    .line 745
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 748
    goto :goto_1b

    .line 749
    :cond_2b
    move-object v0, v14

    .line 750
    const v1, -0xa915728

    .line 753
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 756
    shr-int/lit8 v1, v42, 0x18

    .line 758
    and-int/lit8 v1, v1, 0xe

    .line 760
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 763
    move-result-object v1

    .line 764
    invoke-interface {v11, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 767
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 770
    :goto_1b
    and-int/lit8 v1, v43, 0xe

    .line 772
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 775
    move-result-object v1

    .line 776
    invoke-interface {v13, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 779
    if-eqz v3, :cond_2c

    .line 781
    const v1, -0xa8f6b65

    .line 784
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 787
    shr-int/lit8 v1, v42, 0x9

    .line 789
    and-int/lit16 v1, v1, 0x380

    .line 791
    const/16 v36, 0x0

    .line 793
    const/16 v37, 0x0

    .line 795
    const/16 v17, 0x0

    .line 797
    const/16 v20, 0x0

    .line 799
    const-wide/16 v21, 0x0

    .line 801
    const/16 v23, 0x0

    .line 803
    const/16 v24, 0x0

    .line 805
    const/16 v25, 0x0

    .line 807
    const-wide/16 v26, 0x0

    .line 809
    const/16 v28, 0x0

    .line 811
    const/16 v29, 0x0

    .line 813
    const-wide/16 v30, 0x0

    .line 815
    const/16 v32, 0x0

    .line 817
    const/16 v33, 0x0

    .line 819
    const/16 v34, 0x0

    .line 821
    const/16 v35, 0x0

    .line 823
    const/16 v40, 0x0

    .line 825
    const v41, 0x3fffa

    .line 828
    move-wide/from16 v18, p6

    .line 830
    move-object/from16 v38, v0

    .line 832
    move/from16 v39, v1

    .line 834
    move-object/from16 v16, v3

    .line 836
    invoke-static/range {v16 .. v41}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 839
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 842
    goto :goto_1c

    .line 843
    :cond_2c
    const v1, -0xa8e1646

    .line 846
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 849
    shr-int/lit8 v1, v42, 0x1b

    .line 851
    and-int/lit8 v1, v1, 0xe

    .line 853
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 856
    move-result-object v1

    .line 857
    invoke-interface {v12, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 860
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 863
    :goto_1c
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->y()V

    .line 866
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 869
    move-result v1

    .line 870
    if-eqz v1, :cond_2f

    .line 872
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 875
    goto :goto_1d

    .line 876
    :cond_2d
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 879
    const/4 v0, 0x0

    .line 880
    throw v0

    .line 881
    :cond_2e
    move-object v6, v1

    .line 882
    move-object v0, v14

    .line 883
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 886
    :cond_2f
    :goto_1d
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 889
    move-result-object v17

    .line 890
    if-eqz v17, :cond_30

    .line 892
    new-instance v0, Landroidx/compose/material3/pa;

    .line 894
    move-object/from16 v1, p0

    .line 896
    move-object/from16 v3, p2

    .line 898
    move-object/from16 v5, p4

    .line 900
    move-object/from16 v14, p13

    .line 902
    move/from16 v15, p15

    .line 904
    move/from16 v16, p16

    .line 906
    move-object v2, v6

    .line 907
    move v4, v7

    .line 908
    move-object v6, v8

    .line 909
    move-wide/from16 v7, p6

    .line 911
    invoke-direct/range {v0 .. v16}, Landroidx/compose/material3/pa;-><init>(Landroidx/compose/material3/sa;Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/Locale;II)V

    .line 914
    move-object/from16 v1, v17

    .line 916
    check-cast v1, Landroidx/compose/runtime/m6;

    .line 918
    invoke-virtual {v1, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 921
    :cond_30
    return-void
.end method

.method private static final g(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/k;->b:Landroidx/compose/ui/semantics/k$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/semantics/k;->b()I

    .line 9
    move-result v0

    .line 10
    invoke-static {p2, v0}, Landroidx/compose/ui/semantics/h0;->O1(Landroidx/compose/ui/semantics/k0;I)V

    .line 13
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    const-string p0, ", "

    .line 23
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    move-result-object p0

    .line 33
    invoke-static {p2, p0}, Landroidx/compose/ui/semantics/h0;->D1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    return-object p0
.end method

.method private static final h(Landroidx/compose/material3/sa;Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/Locale;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 18

    .prologue
    .line 1
    or-int/lit8 v0, p14, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v16

    .line 7
    invoke-static/range {p15 .. p15}, Landroidx/compose/runtime/n6;->a(I)I

    .line 10
    move-result v17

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
    move-wide/from16 v7, p6

    .line 25
    move-object/from16 v9, p8

    .line 27
    move-object/from16 v10, p9

    .line 29
    move-object/from16 v11, p10

    .line 31
    move-object/from16 v12, p11

    .line 33
    move-object/from16 v13, p12

    .line 35
    move-object/from16 v14, p13

    .line 37
    move-object/from16 v15, p16

    .line 39
    invoke-direct/range {v1 .. v17}, Landroidx/compose/material3/sa;->e(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/Locale;Landroidx/compose/runtime/h0;II)V

    .line 42
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    return-object v0
.end method

.method private static final i(Landroidx/compose/material3/sa;Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 13
    move-object/from16 v6, p5

    .line 15
    move-wide/from16 v7, p6

    .line 17
    move/from16 v11, p9

    .line 19
    move-object/from16 v9, p10

    .line 21
    invoke-virtual/range {v1 .. v11}, Landroidx/compose/material3/sa;->f(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V

    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    return-object p0
.end method

.method private static final k(Landroidx/compose/material3/sa;ILandroidx/compose/ui/g0;JIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    or-int/lit8 p5, p5, 0x1

    .line 3
    invoke-static {p5}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v6

    .line 7
    move-object v0, p0

    .line 8
    move v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-wide v3, p3

    .line 11
    move v7, p6

    .line 12
    move-object v5, p7

    .line 13
    invoke-virtual/range {v0 .. v7}, Landroidx/compose/material3/sa;->j(ILandroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method


# virtual methods
.method public final f(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V
    .locals 17
    .param p1    # Ljava/lang/Long;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Long;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/material3/b8;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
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
    move-object/from16 v5, p4

    .line 3
    move/from16 v0, p9

    .line 5
    const v1, 0x62a8c6f7

    .line 8
    move-object/from16 v2, p8

    .line 10
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v14

    .line 14
    and-int/lit8 v2, p10, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v2, v0, 0x6

    .line 20
    move v3, v2

    .line 21
    move-object/from16 v2, p1

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v2, v0, 0x6

    .line 26
    if-nez v2, :cond_2

    .line 28
    move-object/from16 v2, p1

    .line 30
    invoke-interface {v14, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 36
    const/4 v3, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v3, 0x2

    .line 39
    :goto_0
    or-int/2addr v3, v0

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object/from16 v2, p1

    .line 43
    move v3, v0

    .line 44
    :goto_1
    and-int/lit8 v4, p10, 0x2

    .line 46
    if-eqz v4, :cond_4

    .line 48
    or-int/lit8 v3, v3, 0x30

    .line 50
    :cond_3
    move-object/from16 v4, p2

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    and-int/lit8 v4, v0, 0x30

    .line 55
    if-nez v4, :cond_3

    .line 57
    move-object/from16 v4, p2

    .line 59
    invoke-interface {v14, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_5

    .line 65
    const/16 v6, 0x20

    .line 67
    goto :goto_2

    .line 68
    :cond_5
    const/16 v6, 0x10

    .line 70
    :goto_2
    or-int/2addr v3, v6

    .line 71
    :goto_3
    and-int/lit8 v6, p10, 0x4

    .line 73
    if-eqz v6, :cond_7

    .line 75
    or-int/lit16 v3, v3, 0x180

    .line 77
    :cond_6
    move/from16 v6, p3

    .line 79
    goto :goto_5

    .line 80
    :cond_7
    and-int/lit16 v6, v0, 0x180

    .line 82
    if-nez v6, :cond_6

    .line 84
    move/from16 v6, p3

    .line 86
    invoke-interface {v14, v6}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 89
    move-result v7

    .line 90
    if-eqz v7, :cond_8

    .line 92
    const/16 v7, 0x100

    .line 94
    goto :goto_4

    .line 95
    :cond_8
    const/16 v7, 0x80

    .line 97
    :goto_4
    or-int/2addr v3, v7

    .line 98
    :goto_5
    and-int/lit8 v7, p10, 0x8

    .line 100
    if-eqz v7, :cond_9

    .line 102
    or-int/lit16 v3, v3, 0xc00

    .line 104
    goto :goto_8

    .line 105
    :cond_9
    and-int/lit16 v7, v0, 0xc00

    .line 107
    if-nez v7, :cond_c

    .line 109
    and-int/lit16 v7, v0, 0x1000

    .line 111
    if-nez v7, :cond_a

    .line 113
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 116
    move-result v7

    .line 117
    goto :goto_6

    .line 118
    :cond_a
    invoke-interface {v14, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 121
    move-result v7

    .line 122
    :goto_6
    if-eqz v7, :cond_b

    .line 124
    const/16 v7, 0x800

    .line 126
    goto :goto_7

    .line 127
    :cond_b
    const/16 v7, 0x400

    .line 129
    :goto_7
    or-int/2addr v3, v7

    .line 130
    :cond_c
    :goto_8
    and-int/lit8 v7, p10, 0x10

    .line 132
    if-eqz v7, :cond_e

    .line 134
    or-int/lit16 v3, v3, 0x6000

    .line 136
    :cond_d
    move-object/from16 v8, p5

    .line 138
    goto :goto_a

    .line 139
    :cond_e
    and-int/lit16 v8, v0, 0x6000

    .line 141
    if-nez v8, :cond_d

    .line 143
    move-object/from16 v8, p5

    .line 145
    invoke-interface {v14, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 148
    move-result v9

    .line 149
    if-eqz v9, :cond_f

    .line 151
    const/16 v9, 0x4000

    .line 153
    goto :goto_9

    .line 154
    :cond_f
    const/16 v9, 0x2000

    .line 156
    :goto_9
    or-int/2addr v3, v9

    .line 157
    :goto_a
    const/high16 v9, 0x30000

    .line 159
    and-int/2addr v9, v0

    .line 160
    if-nez v9, :cond_12

    .line 162
    and-int/lit8 v9, p10, 0x20

    .line 164
    if-nez v9, :cond_10

    .line 166
    move-wide/from16 v9, p6

    .line 168
    invoke-interface {v14, v9, v10}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 171
    move-result v11

    .line 172
    if-eqz v11, :cond_11

    .line 174
    const/high16 v11, 0x20000

    .line 176
    goto :goto_b

    .line 177
    :cond_10
    move-wide/from16 v9, p6

    .line 179
    :cond_11
    const/high16 v11, 0x10000

    .line 181
    :goto_b
    or-int/2addr v3, v11

    .line 182
    goto :goto_c

    .line 183
    :cond_12
    move-wide/from16 v9, p6

    .line 185
    :goto_c
    and-int/lit8 v11, p10, 0x40

    .line 187
    const/high16 v12, 0x180000

    .line 189
    if-eqz v11, :cond_14

    .line 191
    or-int/2addr v3, v12

    .line 192
    :cond_13
    move-object/from16 v11, p0

    .line 194
    goto :goto_e

    .line 195
    :cond_14
    and-int v11, v0, v12

    .line 197
    if-nez v11, :cond_13

    .line 199
    move-object/from16 v11, p0

    .line 201
    invoke-interface {v14, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 204
    move-result v12

    .line 205
    if-eqz v12, :cond_15

    .line 207
    const/high16 v12, 0x100000

    .line 209
    goto :goto_d

    .line 210
    :cond_15
    const/high16 v12, 0x80000

    .line 212
    :goto_d
    or-int/2addr v3, v12

    .line 213
    :goto_e
    const v12, 0x92493

    .line 216
    and-int/2addr v12, v3

    .line 217
    const v15, 0x92492

    .line 220
    const/4 v13, 0x0

    .line 221
    if-eq v12, v15, :cond_16

    .line 223
    const/4 v12, 0x1

    .line 224
    goto :goto_f

    .line 225
    :cond_16
    move v12, v13

    .line 226
    :goto_f
    and-int/lit8 v15, v3, 0x1

    .line 228
    invoke-interface {v14, v12, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 231
    move-result v12

    .line 232
    if-eqz v12, :cond_1e

    .line 234
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->u0()V

    .line 237
    and-int/lit8 v12, v0, 0x1

    .line 239
    const/4 v15, 0x6

    .line 240
    const v16, -0x70001

    .line 243
    if-eqz v12, :cond_19

    .line 245
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->H()Z

    .line 248
    move-result v12

    .line 249
    if-eqz v12, :cond_17

    .line 251
    goto :goto_10

    .line 252
    :cond_17
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 255
    and-int/lit8 v7, p10, 0x20

    .line 257
    if-eqz v7, :cond_18

    .line 259
    and-int v3, v3, v16

    .line 261
    :cond_18
    move-object v7, v8

    .line 262
    goto :goto_12

    .line 263
    :cond_19
    :goto_10
    if-eqz v7, :cond_1a

    .line 265
    sget-object v7, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 267
    goto :goto_11

    .line 268
    :cond_1a
    move-object v7, v8

    .line 269
    :goto_11
    and-int/lit8 v8, p10, 0x20

    .line 271
    if-eqz v8, :cond_1b

    .line 273
    sget-object v8, Landroidx/compose/material3/y7;->a:Landroidx/compose/material3/y7;

    .line 275
    invoke-virtual {v8, v14, v15}, Landroidx/compose/material3/y7;->i(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/u7;

    .line 278
    move-result-object v8

    .line 279
    invoke-virtual {v8}, Landroidx/compose/material3/u7;->t()J

    .line 282
    move-result-wide v8

    .line 283
    and-int v3, v3, v16

    .line 285
    move-wide v9, v8

    .line 286
    :cond_1b
    :goto_12
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->i0()V

    .line 289
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 292
    move-result v8

    .line 293
    if-eqz v8, :cond_1c

    .line 295
    const/4 v8, -0x1

    .line 296
    const-string v12, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline (DateRangePicker.kt:409)"

    .line 298
    invoke-static {v1, v3, v8, v12}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 301
    :cond_1c
    sget v1, Landroidx/compose/material3/qs$b;->I:I

    .line 303
    invoke-static {v1, v14, v13}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 306
    move-result-object v8

    .line 307
    sget v1, Landroidx/compose/material3/qs$b;->F:I

    .line 309
    invoke-static {v1, v14, v13}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 312
    move-result-object v1

    .line 313
    new-instance v12, Landroidx/compose/material3/sa$a;

    .line 315
    invoke-direct {v12, v8, v9, v10}, Landroidx/compose/material3/sa$a;-><init>(Ljava/lang/String;J)V

    .line 318
    move/from16 v16, v15

    .line 320
    const v15, 0x32ad14d9

    .line 323
    const/16 v13, 0x36

    .line 325
    const/4 v0, 0x1

    .line 326
    invoke-static {v15, v0, v12, v14, v13}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 329
    move-result-object v12

    .line 330
    new-instance v15, Landroidx/compose/material3/sa$b;

    .line 332
    invoke-direct {v15, v1, v9, v10}, Landroidx/compose/material3/sa$b;-><init>(Ljava/lang/String;J)V

    .line 335
    move-object/from16 p5, v1

    .line 337
    const v1, 0x10d2835a

    .line 340
    invoke-static {v1, v0, v15, v14, v13}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 343
    move-result-object v1

    .line 344
    new-instance v15, Landroidx/compose/material3/sa$c;

    .line 346
    invoke-direct {v15, v9, v10}, Landroidx/compose/material3/sa$c;-><init>(J)V

    .line 349
    move-object/from16 p6, v1

    .line 351
    const v1, -0x131cd158

    .line 354
    invoke-static {v1, v0, v15, v14, v13}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 357
    move-result-object v0

    .line 358
    const/4 v1, 0x0

    .line 359
    invoke-static {v14, v1}, Landroidx/compose/material3/c4;->a(Landroidx/compose/runtime/h0;I)Ljava/util/Locale;

    .line 362
    move-result-object v13

    .line 363
    and-int/lit8 v1, v3, 0xe

    .line 365
    const/high16 v15, 0x36000000

    .line 367
    or-int/2addr v1, v15

    .line 368
    and-int/lit8 v15, v3, 0x70

    .line 370
    or-int/2addr v1, v15

    .line 371
    and-int/lit16 v15, v3, 0x380

    .line 373
    or-int/2addr v1, v15

    .line 374
    and-int/lit16 v15, v3, 0x1c00

    .line 376
    or-int/2addr v1, v15

    .line 377
    const v15, 0xe000

    .line 380
    and-int/2addr v15, v3

    .line 381
    or-int/2addr v1, v15

    .line 382
    const/high16 v15, 0x70000

    .line 384
    and-int/2addr v15, v3

    .line 385
    or-int/2addr v15, v1

    .line 386
    shr-int/lit8 v1, v3, 0xc

    .line 388
    and-int/lit16 v1, v1, 0x380

    .line 390
    or-int/lit8 v16, v1, 0x6

    .line 392
    move-object v1, v2

    .line 393
    move-object v2, v4

    .line 394
    move-object v4, v5

    .line 395
    move v3, v6

    .line 396
    move-object v5, v7

    .line 397
    move-wide v6, v9

    .line 398
    move-object v10, v12

    .line 399
    move-object/from16 v9, p5

    .line 401
    move-object v12, v0

    .line 402
    move-object v0, v11

    .line 403
    move-object/from16 v11, p6

    .line 405
    invoke-direct/range {v0 .. v16}, Landroidx/compose/material3/sa;->e(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ljava/util/Locale;Landroidx/compose/runtime/h0;II)V

    .line 408
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 411
    move-result v0

    .line 412
    if-eqz v0, :cond_1d

    .line 414
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 417
    :cond_1d
    move-wide v7, v6

    .line 418
    move-object v6, v5

    .line 419
    goto :goto_13

    .line 420
    :cond_1e
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->E()V

    .line 423
    move-object v6, v8

    .line 424
    move-wide v7, v9

    .line 425
    :goto_13
    invoke-interface {v14}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 428
    move-result-object v11

    .line 429
    if-eqz v11, :cond_1f

    .line 431
    new-instance v0, Landroidx/compose/material3/ra;

    .line 433
    move-object/from16 v1, p0

    .line 435
    move-object/from16 v2, p1

    .line 437
    move-object/from16 v3, p2

    .line 439
    move/from16 v4, p3

    .line 441
    move-object/from16 v5, p4

    .line 443
    move/from16 v9, p9

    .line 445
    move/from16 v10, p10

    .line 447
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/ra;-><init>(Landroidx/compose/material3/sa;Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JII)V

    .line 450
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 452
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 455
    :cond_1f
    return-void
.end method

.method public final j(ILandroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V
    .locals 33
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/runtime/h0;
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
    move/from16 v6, p6

    .line 5
    const v0, 0x29682cf3

    .line 8
    move-object/from16 v1, p5

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v3, p7, 0x1

    .line 16
    if-eqz v3, :cond_0

    .line 18
    or-int/lit8 v3, v6, 0x6

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v3, v6, 0x6

    .line 23
    if-nez v3, :cond_2

    .line 25
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 31
    const/4 v3, 0x4

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 v3, 0x2

    .line 34
    :goto_0
    or-int/2addr v3, v6

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    move v3, v6

    .line 37
    :goto_1
    and-int/lit8 v4, p7, 0x2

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
    and-int/lit8 v5, v6, 0x30

    .line 48
    if-nez v5, :cond_3

    .line 50
    move-object/from16 v5, p2

    .line 52
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 55
    move-result v7

    .line 56
    if-eqz v7, :cond_5

    .line 58
    const/16 v7, 0x20

    .line 60
    goto :goto_2

    .line 61
    :cond_5
    const/16 v7, 0x10

    .line 63
    :goto_2
    or-int/2addr v3, v7

    .line 64
    :goto_3
    and-int/lit16 v7, v6, 0x180

    .line 66
    if-nez v7, :cond_8

    .line 68
    and-int/lit8 v7, p7, 0x4

    .line 70
    if-nez v7, :cond_6

    .line 72
    move-wide/from16 v7, p3

    .line 74
    invoke-interface {v1, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 77
    move-result v9

    .line 78
    if-eqz v9, :cond_7

    .line 80
    const/16 v9, 0x100

    .line 82
    goto :goto_4

    .line 83
    :cond_6
    move-wide/from16 v7, p3

    .line 85
    :cond_7
    const/16 v9, 0x80

    .line 87
    :goto_4
    or-int/2addr v3, v9

    .line 88
    goto :goto_5

    .line 89
    :cond_8
    move-wide/from16 v7, p3

    .line 91
    :goto_5
    and-int/lit16 v9, v3, 0x93

    .line 93
    const/16 v10, 0x92

    .line 95
    const/4 v11, 0x0

    .line 96
    if-eq v9, v10, :cond_9

    .line 98
    const/4 v9, 0x1

    .line 99
    goto :goto_6

    .line 100
    :cond_9
    move v9, v11

    .line 101
    :goto_6
    and-int/lit8 v10, v3, 0x1

    .line 103
    invoke-interface {v1, v9, v10}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 106
    move-result v9

    .line 107
    if-eqz v9, :cond_13

    .line 109
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 112
    and-int/lit8 v9, v6, 0x1

    .line 114
    if-eqz v9, :cond_c

    .line 116
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 119
    move-result v9

    .line 120
    if-eqz v9, :cond_a

    .line 122
    goto :goto_7

    .line 123
    :cond_a
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 126
    and-int/lit8 v4, p7, 0x4

    .line 128
    if-eqz v4, :cond_b

    .line 130
    and-int/lit16 v3, v3, -0x381

    .line 132
    :cond_b
    move-wide v9, v7

    .line 133
    move-object v8, v5

    .line 134
    goto :goto_9

    .line 135
    :cond_c
    :goto_7
    if-eqz v4, :cond_d

    .line 137
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 139
    goto :goto_8

    .line 140
    :cond_d
    move-object v4, v5

    .line 141
    :goto_8
    and-int/lit8 v5, p7, 0x4

    .line 143
    if-eqz v5, :cond_e

    .line 145
    sget-object v5, Landroidx/compose/material3/y7;->a:Landroidx/compose/material3/y7;

    .line 147
    const/4 v7, 0x6

    .line 148
    invoke-virtual {v5, v1, v7}, Landroidx/compose/material3/y7;->i(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/u7;

    .line 151
    move-result-object v5

    .line 152
    invoke-virtual {v5}, Landroidx/compose/material3/u7;->A()J

    .line 155
    move-result-wide v7

    .line 156
    and-int/lit16 v3, v3, -0x381

    .line 158
    :cond_e
    move-wide v9, v7

    .line 159
    move-object v8, v4

    .line 160
    :goto_9
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 163
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 166
    move-result v4

    .line 167
    if-eqz v4, :cond_f

    .line 169
    const/4 v4, -0x1

    .line 170
    const-string v5, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerTitle (DateRangePicker.kt:371)"

    .line 172
    invoke-static {v0, v3, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 175
    :cond_f
    sget-object v0, Landroidx/compose/material3/hd;->b:Landroidx/compose/material3/hd$a;

    .line 177
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    invoke-static {}, Landroidx/compose/material3/hd;->b()I

    .line 183
    move-result v0

    .line 184
    if-ne v2, v0, :cond_10

    .line 186
    const v0, 0x7010dfc3

    .line 189
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 192
    sget v0, Landroidx/compose/material3/qs$b;->J:I

    .line 194
    invoke-static {v0, v1, v11}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 197
    move-result-object v7

    .line 198
    and-int/lit16 v0, v3, 0x3f0

    .line 200
    const/16 v27, 0x0

    .line 202
    const/16 v28, 0x0

    .line 204
    const/4 v11, 0x0

    .line 205
    const-wide/16 v12, 0x0

    .line 207
    const/4 v14, 0x0

    .line 208
    const/4 v15, 0x0

    .line 209
    const/16 v16, 0x0

    .line 211
    const-wide/16 v17, 0x0

    .line 213
    const/16 v19, 0x0

    .line 215
    const/16 v20, 0x0

    .line 217
    const-wide/16 v21, 0x0

    .line 219
    const/16 v23, 0x0

    .line 221
    const/16 v24, 0x0

    .line 223
    const/16 v25, 0x0

    .line 225
    const/16 v26, 0x0

    .line 227
    const/16 v31, 0x0

    .line 229
    const v32, 0x3fff8

    .line 232
    move/from16 v30, v0

    .line 234
    move-object/from16 v29, v1

    .line 236
    invoke-static/range {v7 .. v32}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 239
    move-object/from16 v0, v29

    .line 241
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 244
    goto :goto_a

    .line 245
    :cond_10
    move-object v0, v1

    .line 246
    invoke-static {}, Landroidx/compose/material3/hd;->a()I

    .line 249
    move-result v1

    .line 250
    if-ne v2, v1, :cond_11

    .line 252
    const v1, 0x7010fc02    # 1.79482E29f

    .line 255
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 258
    sget v1, Landroidx/compose/material3/qs$b;->D:I

    .line 260
    invoke-static {v1, v0, v11}, Landroidx/compose/material3/internal/m3;->b(ILandroidx/compose/runtime/h0;I)Ljava/lang/String;

    .line 263
    move-result-object v7

    .line 264
    and-int/lit16 v1, v3, 0x3f0

    .line 266
    const/16 v27, 0x0

    .line 268
    const/16 v28, 0x0

    .line 270
    const/4 v11, 0x0

    .line 271
    const-wide/16 v12, 0x0

    .line 273
    const/4 v14, 0x0

    .line 274
    const/4 v15, 0x0

    .line 275
    const/16 v16, 0x0

    .line 277
    const-wide/16 v17, 0x0

    .line 279
    const/16 v19, 0x0

    .line 281
    const/16 v20, 0x0

    .line 283
    const-wide/16 v21, 0x0

    .line 285
    const/16 v23, 0x0

    .line 287
    const/16 v24, 0x0

    .line 289
    const/16 v25, 0x0

    .line 291
    const/16 v26, 0x0

    .line 293
    const/16 v31, 0x0

    .line 295
    const v32, 0x3fff8

    .line 298
    move-object/from16 v29, v0

    .line 300
    move/from16 v30, v1

    .line 302
    invoke-static/range {v7 .. v32}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 305
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 308
    goto :goto_a

    .line 309
    :cond_11
    const v1, -0x6deec411

    .line 312
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 315
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 318
    :goto_a
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 321
    move-result v1

    .line 322
    if-eqz v1, :cond_12

    .line 324
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 327
    :cond_12
    move-object v3, v8

    .line 328
    move-wide v4, v9

    .line 329
    goto :goto_b

    .line 330
    :cond_13
    move-object v0, v1

    .line 331
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 334
    move-object v3, v5

    .line 335
    move-wide v4, v7

    .line 336
    :goto_b
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 339
    move-result-object v8

    .line 340
    if-eqz v8, :cond_14

    .line 342
    new-instance v0, Landroidx/compose/material3/qa;

    .line 344
    move-object/from16 v1, p0

    .line 346
    move/from16 v7, p7

    .line 348
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material3/qa;-><init>(Landroidx/compose/material3/sa;ILandroidx/compose/ui/g0;JII)V

    .line 351
    check-cast v8, Landroidx/compose/runtime/m6;

    .line 353
    invoke-virtual {v8, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 356
    :cond_14
    return-void
.end method
