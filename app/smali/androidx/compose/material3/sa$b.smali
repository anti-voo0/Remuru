.class final Landroidx/compose/material3/sa$b;
.super Ljava/lang/Object;
.source "DateRangePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/sa;->f(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V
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
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:J


# direct methods
.method constructor <init>(Ljava/lang/String;J)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/sa$b;->a:Ljava/lang/String;

    .line 3
    iput-wide p2, p0, Landroidx/compose/material3/sa$b;->b:J

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 30
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p2

    .line 5
    and-int/lit8 v2, v1, 0x3

    .line 7
    const/4 v3, 0x2

    .line 8
    if-eq v2, v3, :cond_0

    .line 10
    const/4 v2, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v2, 0x0

    .line 13
    :goto_0
    and-int/lit8 v3, v1, 0x1

    .line 15
    move-object/from16 v4, p1

    .line 17
    invoke-interface {v4, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_3

    .line 23
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    const/4 v2, -0x1

    .line 30
    const-string v3, "androidx.compose.material3.DateRangePickerDefaults.DateRangePickerHeadline.<anonymous> (DateRangePicker.kt:422)"

    .line 32
    const v5, 0x10d2835a

    .line 35
    invoke-static {v5, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    iget-object v4, v0, Landroidx/compose/material3/sa$b;->a:Ljava/lang/String;

    .line 40
    iget-wide v6, v0, Landroidx/compose/material3/sa$b;->b:J

    .line 42
    const/16 v28, 0x0

    .line 44
    const v29, 0x3fffa

    .line 47
    const/4 v5, 0x0

    .line 48
    const/4 v8, 0x0

    .line 49
    const-wide/16 v9, 0x0

    .line 51
    const/4 v11, 0x0

    .line 52
    const/4 v12, 0x0

    .line 53
    const/4 v13, 0x0

    .line 54
    const-wide/16 v14, 0x0

    .line 56
    const/16 v16, 0x0

    .line 58
    const/16 v17, 0x0

    .line 60
    const-wide/16 v18, 0x0

    .line 62
    const/16 v20, 0x0

    .line 64
    const/16 v21, 0x0

    .line 66
    const/16 v22, 0x0

    .line 68
    const/16 v23, 0x0

    .line 70
    const/16 v24, 0x0

    .line 72
    const/16 v25, 0x0

    .line 74
    const/16 v27, 0x0

    .line 76
    move-object/from16 v26, p1

    .line 78
    invoke-static/range {v4 .. v29}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 81
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_2

    .line 87
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 90
    :cond_2
    return-void

    .line 91
    :cond_3
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

    .line 94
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/sa$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
