.class final Landroidx/compose/material3/y30$b;
.super Ljava/lang/Object;
.source "TabRow.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/y30;->n(ILandroidx/compose/ui/g0;Landroidx/compose/foundation/m6;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/material3/x20;",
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
.field final synthetic a:I


# direct methods
.method constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material3/y30$b;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/material3/x20;Landroidx/compose/runtime/h0;I)V
    .locals 10
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v1, p3, 0x6

    .line 3
    if-nez v1, :cond_2

    .line 5
    and-int/lit8 v1, p3, 0x8

    .line 7
    if-nez v1, :cond_0

    .line 9
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 12
    move-result v1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 17
    move-result v1

    .line 18
    :goto_0
    if-eqz v1, :cond_1

    .line 20
    const/4 v1, 0x4

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 v1, 0x2

    .line 23
    :goto_1
    or-int/2addr v1, p3

    .line 24
    goto :goto_2

    .line 25
    :cond_2
    move v1, p3

    .line 26
    :goto_2
    and-int/lit8 v2, v1, 0x13

    .line 28
    const/16 v3, 0x12

    .line 30
    const/4 v4, 0x1

    .line 31
    if-eq v2, v3, :cond_3

    .line 33
    move v2, v4

    .line 34
    goto :goto_3

    .line 35
    :cond_3
    const/4 v2, 0x0

    .line 36
    :goto_3
    and-int/lit8 v3, v1, 0x1

    .line 38
    invoke-interface {p2, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 41
    move-result v2

    .line 42
    if-eqz v2, :cond_6

    .line 44
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 47
    move-result v2

    .line 48
    if-eqz v2, :cond_4

    .line 50
    const-string v2, "androidx.compose.material3.PrimaryScrollableTabRow.<anonymous> (TabRow.kt:1197)"

    .line 52
    const v3, -0x6f947da1

    .line 55
    const/4 v5, -0x1

    .line 56
    invoke-static {v3, v1, v5, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 59
    :cond_4
    sget-object v1, Landroidx/compose/material3/k30;->a:Landroidx/compose/material3/k30;

    .line 61
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 63
    iget v3, p0, Landroidx/compose/material3/y30$b;->a:I

    .line 65
    invoke-interface {p1, v2, v3, v4}, Landroidx/compose/material3/x20;->b(Landroidx/compose/ui/g0;IZ)Landroidx/compose/ui/g0;

    .line 68
    move-result-object v0

    .line 69
    sget-object v2, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 71
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    .line 77
    move-result v2

    .line 78
    const-wide/16 v4, 0x0

    .line 80
    const/4 v6, 0x0

    .line 81
    const/4 v3, 0x0

    .line 82
    const v8, 0x30030

    .line 85
    const/16 v9, 0x1c

    .line 87
    move-object v7, v1

    .line 88
    move-object v1, v0

    .line 89
    move-object v0, v7

    .line 90
    move-object v7, p2

    .line 91
    invoke-virtual/range {v0 .. v9}, Landroidx/compose/material3/k30;->f(Landroidx/compose/ui/g0;FFJLandroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;II)V

    .line 94
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_5

    .line 100
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 103
    :cond_5
    return-void

    .line 104
    :cond_6
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 107
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/material3/x20;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/y30$b;->d(Landroidx/compose/material3/x20;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
