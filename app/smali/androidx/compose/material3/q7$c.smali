.class final Landroidx/compose/material3/q7$c;
.super Ljava/lang/Object;
.source "DateInput.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/q7;->i(Landroidx/compose/ui/g0;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/h1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/material3/s7;Landroidx/compose/material3/internal/t1;Ljava/util/Locale;Landroidx/compose/material3/u7;Landroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;II)V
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

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/runtime/e5;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/q7$c;->a:Landroidx/compose/runtime/e5;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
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
    if-eq v3, v4, :cond_0

    .line 12
    const/4 v3, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v3, 0x0

    .line 15
    :goto_0
    and-int/lit8 v4, v2, 0x1

    .line 17
    invoke-interface {v1, v3, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 20
    move-result v3

    .line 21
    if-eqz v3, :cond_4

    .line 23
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_1

    .line 29
    const-string v3, "androidx.compose.material3.DateInputTextField.<anonymous> (DateInput.kt:215)"

    .line 31
    const v4, -0x1554d7ee

    .line 34
    const/4 v5, -0x1

    .line 35
    invoke-static {v4, v2, v5, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    iget-object v2, v0, Landroidx/compose/material3/q7$c;->a:Landroidx/compose/runtime/e5;

    .line 40
    invoke-interface {v2}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Ljava/lang/CharSequence;

    .line 46
    invoke-static {v2}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_2

    .line 52
    const v2, -0x137e8fd9

    .line 55
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 58
    iget-object v2, v0, Landroidx/compose/material3/q7$c;->a:Landroidx/compose/runtime/e5;

    .line 60
    invoke-interface {v2}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 63
    move-result-object v2

    .line 64
    check-cast v2, Ljava/lang/String;

    .line 66
    const/16 v22, 0x0

    .line 68
    const/16 v24, 0x0

    .line 70
    move-object v1, v2

    .line 71
    const/4 v2, 0x0

    .line 72
    const-wide/16 v3, 0x0

    .line 74
    const/4 v5, 0x0

    .line 75
    const-wide/16 v6, 0x0

    .line 77
    const/4 v8, 0x0

    .line 78
    const/4 v9, 0x0

    .line 79
    const/4 v10, 0x0

    .line 80
    const-wide/16 v11, 0x0

    .line 82
    const/4 v13, 0x0

    .line 83
    const/4 v14, 0x0

    .line 84
    const-wide/16 v15, 0x0

    .line 86
    const/16 v17, 0x0

    .line 88
    const/16 v18, 0x0

    .line 90
    const/16 v19, 0x0

    .line 92
    const/16 v20, 0x0

    .line 94
    const/16 v21, 0x0

    .line 96
    const/16 v25, 0x0

    .line 98
    const v26, 0x3fffe

    .line 101
    move-object/from16 v23, p1

    .line 103
    invoke-static/range {v1 .. v26}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 106
    move-object/from16 v1, v23

    .line 108
    :goto_1
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 111
    goto :goto_2

    .line 112
    :cond_2
    const v2, -0x5c531c70

    .line 115
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 118
    goto :goto_1

    .line 119
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 122
    move-result v1

    .line 123
    if-eqz v1, :cond_3

    .line 125
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 128
    :cond_3
    return-void

    .line 129
    :cond_4
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 132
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/q7$c;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
