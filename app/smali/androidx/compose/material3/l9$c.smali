.class final Landroidx/compose/material3/l9$c;
.super Ljava/lang/Object;
.source "DatePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/l9;->L(Landroidx/compose/material3/ba;Landroidx/compose/ui/g0;Landroidx/compose/material3/b8;Landroidx/compose/material3/u7;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;II)V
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
.field final synthetic a:Landroidx/compose/material3/ba;

.field final synthetic b:Landroidx/compose/material3/b8;

.field final synthetic c:Landroidx/compose/material3/u7;


# direct methods
.method constructor <init>(Landroidx/compose/material3/ba;Landroidx/compose/material3/b8;Landroidx/compose/material3/u7;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/l9$c;->a:Landroidx/compose/material3/ba;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/l9$c;->b:Landroidx/compose/material3/b8;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/l9$c;->c:Landroidx/compose/material3/u7;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 13
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 11
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_3

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const/4 v0, -0x1

    .line 24
    const-string v1, "androidx.compose.material3.DatePicker.<anonymous> (DatePicker.kt:180)"

    .line 26
    const v2, 0x55c9a7bd

    .line 29
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    sget-object v3, Landroidx/compose/material3/y7;->a:Landroidx/compose/material3/y7;

    .line 34
    iget-object p2, p0, Landroidx/compose/material3/l9$c;->a:Landroidx/compose/material3/ba;

    .line 36
    invoke-interface {p2}, Landroidx/compose/material3/ba;->j()Ljava/lang/Long;

    .line 39
    move-result-object v4

    .line 40
    iget-object p2, p0, Landroidx/compose/material3/l9$c;->a:Landroidx/compose/material3/ba;

    .line 42
    invoke-interface {p2}, Landroidx/compose/material3/ba;->e()I

    .line 45
    move-result v5

    .line 46
    iget-object v6, p0, Landroidx/compose/material3/l9$c;->b:Landroidx/compose/material3/b8;

    .line 48
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 50
    invoke-static {}, Landroidx/compose/material3/l9;->O0()Landroidx/compose/foundation/layout/g8;

    .line 53
    move-result-object v0

    .line 54
    invoke-static {p2, v0}, Landroidx/compose/foundation/layout/d8;->q(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/ui/g0;

    .line 57
    move-result-object v7

    .line 58
    iget-object p2, p0, Landroidx/compose/material3/l9$c;->c:Landroidx/compose/material3/u7;

    .line 60
    invoke-virtual {p2}, Landroidx/compose/material3/u7;->t()J

    .line 63
    move-result-wide v8

    .line 64
    const v11, 0x30c00

    .line 67
    const/4 v12, 0x0

    .line 68
    move-object v10, p1

    .line 69
    invoke-virtual/range {v3 .. v12}, Landroidx/compose/material3/y7;->d(Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V

    .line 72
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 75
    move-result p1

    .line 76
    if-eqz p1, :cond_2

    .line 78
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 81
    :cond_2
    return-void

    .line 82
    :cond_3
    move-object v10, p1

    .line 83
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->E()V

    .line 86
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/l9$c;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
