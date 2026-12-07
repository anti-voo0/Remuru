.class final Landroidx/compose/material3/l9$q;
.super Ljava/lang/Object;
.source "DatePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/l9;->m0(Landroidx/compose/ui/g0;ZZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/u7;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$1\n*L\n2208#1:2306,6\n*E\n"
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
        "SMAP\nDatePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2305:1\n1282#2,6:2306\n*S KotlinDebug\n*F\n+ 1 DatePicker.kt\nandroidx/compose/material3/DatePickerKt$MonthsNavigation$1$1\n*L\n2208#1:2306,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Landroidx/compose/material3/u7;


# direct methods
.method constructor <init>(Ljava/lang/String;Landroidx/compose/material3/u7;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/l9$q;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/l9$q;->b:Landroidx/compose/material3/u7;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method

.method public static synthetic d(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/l9$q;->h(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final h(Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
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
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->O1(Landroidx/compose/ui/semantics/k0;I)V

    .line 13
    invoke-static {p1, p0}, Landroidx/compose/ui/semantics/h0;->D1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;)V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method


# virtual methods
.method public final e(Landroidx/compose/runtime/h0;I)V
    .locals 27
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    and-int/lit8 v3, v2, 0x3

    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x1

    .line 12
    if-eq v3, v4, :cond_0

    .line 14
    move v3, v6

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move v3, v5

    .line 17
    :goto_0
    and-int/lit8 v4, v2, 0x1

    .line 19
    invoke-interface {v1, v3, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_5

    .line 25
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 31
    const-string v3, "androidx.compose.material3.MonthsNavigation.<anonymous>.<anonymous> (DatePicker.kt:2204)"

    .line 33
    const v4, 0x24e659a6

    .line 36
    const/4 v7, -0x1

    .line 37
    invoke-static {v4, v2, v7, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 40
    :cond_1
    iget-object v2, v0, Landroidx/compose/material3/l9$q;->a:Ljava/lang/String;

    .line 42
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 44
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 47
    move-result v4

    .line 48
    iget-object v7, v0, Landroidx/compose/material3/l9$q;->a:Ljava/lang/String;

    .line 50
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 53
    move-result-object v8

    .line 54
    if-nez v4, :cond_2

    .line 56
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 58
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 61
    move-result-object v4

    .line 62
    if-ne v8, v4, :cond_3

    .line 64
    :cond_2
    new-instance v8, Landroidx/compose/material3/x9;

    .line 66
    invoke-direct {v8, v7}, Landroidx/compose/material3/x9;-><init>(Ljava/lang/String;)V

    .line 69
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 72
    :cond_3
    check-cast v8, Lkotlin/jvm/functions/Function1;

    .line 74
    const/4 v4, 0x0

    .line 75
    invoke-static {v3, v5, v8, v6, v4}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 78
    move-result-object v3

    .line 79
    iget-object v4, v0, Landroidx/compose/material3/l9$q;->b:Landroidx/compose/material3/u7;

    .line 81
    invoke-virtual {v4}, Landroidx/compose/material3/u7;->u()J

    .line 84
    move-result-wide v4

    .line 85
    const/16 v22, 0x0

    .line 87
    const/16 v24, 0x0

    .line 89
    move-object v1, v2

    .line 90
    move-object v2, v3

    .line 91
    move-wide v3, v4

    .line 92
    const/4 v5, 0x0

    .line 93
    const-wide/16 v6, 0x0

    .line 95
    const/4 v8, 0x0

    .line 96
    const/4 v9, 0x0

    .line 97
    const/4 v10, 0x0

    .line 98
    const-wide/16 v11, 0x0

    .line 100
    const/4 v13, 0x0

    .line 101
    const/4 v14, 0x0

    .line 102
    const-wide/16 v15, 0x0

    .line 104
    const/16 v17, 0x0

    .line 106
    const/16 v18, 0x0

    .line 108
    const/16 v19, 0x0

    .line 110
    const/16 v20, 0x0

    .line 112
    const/16 v21, 0x0

    .line 114
    const/16 v25, 0x0

    .line 116
    const v26, 0x3fff8

    .line 119
    move-object/from16 v23, p1

    .line 121
    invoke-static/range {v1 .. v26}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 124
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_4

    .line 130
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 133
    :cond_4
    return-void

    .line 134
    :cond_5
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

    .line 137
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 8
    move-result p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/l9$q;->e(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
