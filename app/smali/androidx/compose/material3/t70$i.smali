.class final Landroidx/compose/material3/t70$i;
.super Ljava/lang/Object;
.source "TimePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/t70;->J0(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/input/y0;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/i80;ILandroidx/compose/foundation/text/m5;Landroidx/compose/foundation/text/k5;Landroidx/compose/material3/v50;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Lkotlin/jvm/functions/Function2<",
        "-",
        "Landroidx/compose/runtime/h0;",
        "-",
        "Ljava/lang/Integer;",
        "+",
        "Lkotlin/Unit;",
        ">;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimePickerTextField$1$1$2\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,2144:1\n113#2:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimePickerTextField$1$1$2\n*L\n1934#1:2145\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimePickerTextField$1$1$2\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,2144:1\n113#2:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimePickerTextField$1$1$2\n*L\n1934#1:2145\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/ui/text/input/y0;

.field final synthetic b:Landroidx/compose/foundation/interaction/j;

.field final synthetic c:Landroidx/compose/material3/j40;


# direct methods
.method constructor <init>(Landroidx/compose/ui/text/input/y0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/material3/j40;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/t70$i;->a:Landroidx/compose/ui/text/input/y0;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/t70$i;->b:Landroidx/compose/foundation/interaction/j;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/t70$i;->c:Landroidx/compose/material3/j40;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final d(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 23
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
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
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    and-int/lit8 v2, p3, 0x6

    .line 7
    move-object/from16 v3, p1

    .line 9
    if-nez v2, :cond_1

    .line 11
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 17
    const/4 v2, 0x4

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x2

    .line 20
    :goto_0
    or-int v2, p3, v2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move/from16 v2, p3

    .line 25
    :goto_1
    and-int/lit8 v4, v2, 0x13

    .line 27
    const/16 v5, 0x12

    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x1

    .line 31
    if-eq v4, v5, :cond_2

    .line 33
    move v4, v7

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    move v4, v6

    .line 36
    :goto_2
    and-int/lit8 v5, v2, 0x1

    .line 38
    invoke-interface {v1, v4, v5}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 41
    move-result v4

    .line 42
    if-eqz v4, :cond_5

    .line 44
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_3

    .line 50
    const/4 v4, -0x1

    .line 51
    const-string v5, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1925)"

    .line 53
    const v8, 0x3c13ea37

    .line 56
    invoke-static {v8, v2, v4, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 59
    :cond_3
    sget-object v4, Landroidx/compose/material3/nq;->a:Landroidx/compose/material3/nq;

    .line 61
    iget-object v5, v0, Landroidx/compose/material3/t70$i;->a:Landroidx/compose/ui/text/input/y0;

    .line 63
    invoke-virtual {v5}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 66
    move-result-object v5

    .line 67
    sget-object v8, Landroidx/compose/ui/text/input/j1;->a:Landroidx/compose/ui/text/input/j1$a;

    .line 69
    invoke-virtual {v8}, Landroidx/compose/ui/text/input/j1$a;->c()Landroidx/compose/ui/text/input/j1;

    .line 72
    move-result-object v8

    .line 73
    int-to-float v6, v6

    .line 74
    invoke-static {v6}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 77
    move-result-object v17

    .line 78
    iget-object v6, v0, Landroidx/compose/material3/t70$i;->b:Landroidx/compose/foundation/interaction/j;

    .line 80
    iget-object v9, v0, Landroidx/compose/material3/t70$i;->c:Landroidx/compose/material3/j40;

    .line 82
    new-instance v10, Landroidx/compose/material3/t70$i$a;

    .line 84
    invoke-direct {v10, v6, v9}, Landroidx/compose/material3/t70$i$a;-><init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/material3/j40;)V

    .line 87
    const/16 v11, 0x36

    .line 89
    const v12, 0x2de0318a

    .line 92
    invoke-static {v12, v7, v10, v1, v11}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 95
    move-result-object v18

    .line 96
    shl-int/lit8 v2, v2, 0x3

    .line 98
    and-int/lit8 v2, v2, 0x70

    .line 100
    const v7, 0x36d80

    .line 103
    or-int v20, v2, v7

    .line 105
    const/high16 v21, 0xdb0000

    .line 107
    const/16 v22, 0x3fc0

    .line 109
    move-object v1, v4

    .line 110
    const/4 v4, 0x1

    .line 111
    move-object v2, v5

    .line 112
    const/4 v5, 0x1

    .line 113
    move-object v7, v6

    .line 114
    move-object v6, v8

    .line 115
    const/4 v8, 0x0

    .line 116
    move-object/from16 v16, v9

    .line 118
    const/4 v9, 0x0

    .line 119
    const/4 v10, 0x0

    .line 120
    const/4 v11, 0x0

    .line 121
    const/4 v12, 0x0

    .line 122
    const/4 v13, 0x0

    .line 123
    const/4 v14, 0x0

    .line 124
    const/4 v15, 0x0

    .line 125
    move-object/from16 v19, p2

    .line 127
    invoke-virtual/range {v1 .. v22}, Landroidx/compose/material3/nq;->h(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/interaction/h;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V

    .line 130
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 133
    move-result v1

    .line 134
    if-eqz v1, :cond_4

    .line 136
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 139
    :cond_4
    return-void

    .line 140
    :cond_5
    invoke-interface/range {p2 .. p2}, Landroidx/compose/runtime/h0;->E()V

    .line 143
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/jvm/functions/Function2;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/t70$i;->d(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
