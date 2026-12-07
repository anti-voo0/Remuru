.class final Landroidx/compose/material3/k10$c;
.super Ljava/lang/Object;
.source "Snackbar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/k10;->j(Landroidx/compose/material3/t00;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;JJJJJLandroidx/compose/runtime/h0;II)V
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
.field final synthetic a:Landroidx/compose/material3/t00;


# direct methods
.method constructor <init>(Landroidx/compose/material3/t00;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/k10$c;->a:Landroidx/compose/material3/t00;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 29
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p2

    .line 3
    and-int/lit8 v1, v0, 0x3

    .line 5
    const/4 v2, 0x2

    .line 6
    if-eq v1, v2, :cond_0

    .line 8
    const/4 v1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    and-int/lit8 v2, v0, 0x1

    .line 13
    move-object/from16 v3, p1

    .line 15
    invoke-interface {v3, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_3

    .line 21
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 27
    const-string v1, "androidx.compose.material3.Snackbar.<anonymous> (Snackbar.kt:246)"

    .line 29
    const v2, -0x4b7b9086

    .line 32
    const/4 v4, -0x1

    .line 33
    invoke-static {v2, v0, v4, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 36
    :cond_1
    move-object/from16 v0, p0

    .line 38
    iget-object v1, v0, Landroidx/compose/material3/k10$c;->a:Landroidx/compose/material3/t00;

    .line 40
    invoke-interface {v1}, Landroidx/compose/material3/t00;->a()Landroidx/compose/material3/o10;

    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v1}, Landroidx/compose/material3/o10;->a()Ljava/lang/String;

    .line 47
    move-result-object v1

    .line 48
    const/16 v24, 0x0

    .line 50
    const/16 v26, 0x0

    .line 52
    const/4 v4, 0x0

    .line 53
    const-wide/16 v5, 0x0

    .line 55
    const/4 v7, 0x0

    .line 56
    const-wide/16 v8, 0x0

    .line 58
    const/4 v10, 0x0

    .line 59
    const/4 v11, 0x0

    .line 60
    const/4 v12, 0x0

    .line 61
    const-wide/16 v13, 0x0

    .line 63
    const/4 v15, 0x0

    .line 64
    const/16 v16, 0x0

    .line 66
    const-wide/16 v17, 0x0

    .line 68
    const/16 v19, 0x0

    .line 70
    const/16 v20, 0x0

    .line 72
    const/16 v21, 0x0

    .line 74
    const/16 v22, 0x0

    .line 76
    const/16 v23, 0x0

    .line 78
    const/16 v27, 0x0

    .line 80
    const v28, 0x3fffe

    .line 83
    move-object/from16 v25, v3

    .line 85
    move-object v3, v1

    .line 86
    invoke-static/range {v3 .. v28}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

    .line 89
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_2

    .line 95
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 98
    :cond_2
    return-void

    .line 99
    :cond_3
    move-object/from16 v0, p0

    .line 101
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

    .line 104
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/k10$c;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
