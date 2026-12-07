.class final Landroidx/compose/material3/k10$d$a;
.super Ljava/lang/Object;
.source "Snackbar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/k10$d;->e(Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/foundation/layout/f9;",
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


# direct methods
.method constructor <init>(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/k10$d$a;->a:Ljava/lang/String;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)V
    .locals 29
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p3

    .line 3
    and-int/lit8 v1, v0, 0x11

    .line 5
    const/16 v2, 0x10

    .line 7
    if-eq v1, v2, :cond_0

    .line 9
    const/4 v1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    and-int/lit8 v2, v0, 0x1

    .line 14
    move-object/from16 v3, p2

    .line 16
    invoke-interface {v3, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_3

    .line 22
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 28
    const/4 v1, -0x1

    .line 29
    const-string v2, "androidx.compose.material3.Snackbar.<anonymous>.<anonymous> (Snackbar.kt:214)"

    .line 31
    const v4, 0x1f0f8424

    .line 34
    invoke-static {v4, v0, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 37
    :cond_1
    move-object/from16 v0, p0

    .line 39
    iget-object v3, v0, Landroidx/compose/material3/k10$d$a;->a:Ljava/lang/String;

    .line 41
    const/16 v27, 0x0

    .line 43
    const v28, 0x3fffe

    .line 46
    const/4 v4, 0x0

    .line 47
    const-wide/16 v5, 0x0

    .line 49
    const/4 v7, 0x0

    .line 50
    const-wide/16 v8, 0x0

    .line 52
    const/4 v10, 0x0

    .line 53
    const/4 v11, 0x0

    .line 54
    const/4 v12, 0x0

    .line 55
    const-wide/16 v13, 0x0

    .line 57
    const/4 v15, 0x0

    .line 58
    const/16 v16, 0x0

    .line 60
    const-wide/16 v17, 0x0

    .line 62
    const/16 v19, 0x0

    .line 64
    const/16 v20, 0x0

    .line 66
    const/16 v21, 0x0

    .line 68
    const/16 v22, 0x0

    .line 70
    const/16 v23, 0x0

    .line 72
    const/16 v24, 0x0

    .line 74
    const/16 v26, 0x0

    .line 76
    move-object/from16 v25, p2

    .line 78
    invoke-static/range {v3 .. v28}, Landroidx/compose/material3/q50;->t(Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/text/m6;JLandroidx/compose/ui/text/font/q0;Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/y;JLandroidx/compose/ui/text/style/n;Landroidx/compose/ui/text/style/l;JIZIILkotlin/jvm/functions/Function1;Landroidx/compose/ui/text/v4;Landroidx/compose/runtime/h0;III)V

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
    move-object/from16 v0, p0

    .line 93
    invoke-interface/range {p2 .. p2}, Landroidx/compose/runtime/h0;->E()V

    .line 96
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/layout/f9;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/k10$d$a;->d(Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
