.class final Landroidx/compose/material3/cb$g$a$a;
.super Ljava/lang/Object;
.source "DateRangePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/cb$g$a;->d(Landroidx/compose/foundation/lazy/i;ILandroidx/compose/runtime/h0;I)V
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
    value = "SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1118:1\n1282#2,6:1119\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1\n*L\n867#1:1119,6\n*E\n"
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
        "SMAP\nDateRangePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1118:1\n1282#2,6:1119\n*S KotlinDebug\n*F\n+ 1 DateRangePicker.kt\nandroidx/compose/material3/DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1\n*L\n867#1:1119,6\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/material3/b8;

.field final synthetic b:Landroidx/compose/material3/internal/l1;

.field final synthetic c:Landroidx/compose/material3/internal/h1;

.field final synthetic d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/g;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/material3/u7;


# direct methods
.method constructor <init>(Landroidx/compose/material3/b8;Landroidx/compose/material3/internal/l1;Landroidx/compose/material3/internal/h1;Ljava/util/List;Landroidx/compose/material3/u7;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/b8;",
            "Landroidx/compose/material3/internal/l1;",
            "Landroidx/compose/material3/internal/h1;",
            "Ljava/util/List<",
            "Landroidx/compose/ui/semantics/g;",
            ">;",
            "Landroidx/compose/material3/u7;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/cb$g$a$a;->a:Landroidx/compose/material3/b8;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/cb$g$a$a;->b:Landroidx/compose/material3/internal/l1;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/cb$g$a$a;->c:Landroidx/compose/material3/internal/h1;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/cb$g$a$a;->d:Ljava/util/List;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/cb$g$a$a;->e:Landroidx/compose/material3/u7;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method

.method public static d(Ljava/util/List;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p0}, Landroidx/compose/ui/semantics/h0;->F1(Landroidx/compose/ui/semantics/k0;Ljava/util/List;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final h(Ljava/util/List;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p0}, Landroidx/compose/ui/semantics/h0;->F1(Landroidx/compose/ui/semantics/k0;Ljava/util/List;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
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
    if-eqz v3, :cond_6

    .line 25
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 31
    const-string v3, "androidx.compose.material3.VerticalMonthsList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DateRangePicker.kt:858)"

    .line 33
    const v4, -0x2264cd2d

    .line 36
    const/4 v7, -0x1

    .line 37
    invoke-static {v4, v2, v7, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 40
    :cond_1
    iget-object v2, v0, Landroidx/compose/material3/cb$g$a$a;->a:Landroidx/compose/material3/b8;

    .line 42
    iget-object v3, v0, Landroidx/compose/material3/cb$g$a$a;->b:Landroidx/compose/material3/internal/l1;

    .line 44
    invoke-virtual {v3}, Landroidx/compose/material3/internal/l1;->m()J

    .line 47
    move-result-wide v3

    .line 48
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 51
    move-result-object v3

    .line 52
    iget-object v4, v0, Landroidx/compose/material3/cb$g$a$a;->c:Landroidx/compose/material3/internal/h1;

    .line 54
    invoke-virtual {v4}, Landroidx/compose/material3/internal/h1;->l()Ljava/util/Locale;

    .line 57
    move-result-object v4

    .line 58
    invoke-interface {v2, v3, v4}, Landroidx/compose/material3/b8;->a(Ljava/lang/Long;Ljava/util/Locale;)Ljava/lang/String;

    .line 61
    move-result-object v2

    .line 62
    if-nez v2, :cond_2

    .line 64
    const-string v2, "-"

    .line 66
    :cond_2
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 68
    invoke-static {}, Landroidx/compose/material3/cb;->D()Landroidx/compose/foundation/layout/g8;

    .line 71
    move-result-object v4

    .line 72
    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/d8;->q(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/ui/g0;

    .line 75
    move-result-object v3

    .line 76
    iget-object v4, v0, Landroidx/compose/material3/cb$g$a$a;->d:Ljava/util/List;

    .line 78
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 81
    move-result v4

    .line 82
    iget-object v7, v0, Landroidx/compose/material3/cb$g$a$a;->d:Ljava/util/List;

    .line 84
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 87
    move-result-object v8

    .line 88
    if-nez v4, :cond_3

    .line 90
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 92
    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 95
    move-result-object v4

    .line 96
    if-ne v8, v4, :cond_4

    .line 98
    :cond_3
    new-instance v8, Landroidx/compose/material3/jb;

    .line 100
    invoke-direct {v8, v7}, Landroidx/compose/material3/jb;-><init>(Ljava/util/List;)V

    .line 103
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 106
    :cond_4
    check-cast v8, Lkotlin/jvm/functions/Function1;

    .line 108
    const/4 v4, 0x0

    .line 109
    invoke-static {v3, v5, v8, v6, v4}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 112
    move-result-object v3

    .line 113
    iget-object v4, v0, Landroidx/compose/material3/cb$g$a$a;->e:Landroidx/compose/material3/u7;

    .line 115
    invoke-virtual {v4}, Landroidx/compose/material3/u7;->z()J

    .line 118
    move-result-wide v4

    .line 119
    const/16 v22, 0x0

    .line 121
    const/16 v24, 0x0

    .line 123
    move-object v1, v2

    .line 124
    move-object v2, v3

    .line 125
    move-wide v3, v4

    .line 126
    const/4 v5, 0x0

    .line 127
    const-wide/16 v6, 0x0

    .line 129
    const/4 v8, 0x0

    .line 130
    const/4 v9, 0x0

    .line 131
    const/4 v10, 0x0

    .line 132
    const-wide/16 v11, 0x0

    .line 134
    const/4 v13, 0x0

    .line 135
    const/4 v14, 0x0

    .line 136
    const-wide/16 v15, 0x0

    .line 138
    const/16 v17, 0x0

    .line 140
    const/16 v18, 0x0

    .line 142
    const/16 v19, 0x0

    .line 144
    const/16 v20, 0x0

    .line 146
    const/16 v21, 0x0

    .line 148
    const/16 v25, 0x0

    .line 150
    const v26, 0x3fff8

    .line 153
    move-object/from16 v23, p1

    .line 155
    invoke-static/range {v1 .. v26}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 158
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 161
    move-result v1

    .line 162
    if-eqz v1, :cond_5

    .line 164
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 167
    :cond_5
    return-void

    .line 168
    :cond_6
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

    .line 171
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/cb$g$a$a;->e(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
