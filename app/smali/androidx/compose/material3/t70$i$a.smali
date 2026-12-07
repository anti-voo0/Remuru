.class final Landroidx/compose/material3/t70$i$a;
.super Ljava/lang/Object;
.source "TimePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/t70$i;->d(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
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
.field final synthetic a:Landroidx/compose/foundation/interaction/j;

.field final synthetic b:Landroidx/compose/material3/j40;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/material3/j40;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/t70$i$a;->a:Landroidx/compose/foundation/interaction/j;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/t70$i$a;->b:Landroidx/compose/material3/j40;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 12
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v1, p2, 0x3

    .line 3
    const/4 v2, 0x2

    .line 4
    if-eq v1, v2, :cond_0

    .line 6
    const/4 v1, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    :goto_0
    and-int/lit8 v2, p2, 0x1

    .line 11
    invoke-interface {p1, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_3

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 23
    const/4 v1, -0x1

    .line 24
    const-string v2, "androidx.compose.material3.TimePickerTextField.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1935)"

    .line 26
    const v3, 0x2de0318a

    .line 29
    invoke-static {v3, p2, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    sget-object v0, Landroidx/compose/material3/nq;->a:Landroidx/compose/material3/nq;

    .line 34
    sget-object v1, Lc0/a3;->a:Lc0/a3;

    .line 36
    invoke-virtual {v1}, Lc0/a3;->x()Lc0/j2;

    .line 39
    move-result-object v1

    .line 40
    const/4 v2, 0x6

    .line 41
    invoke-static {v1, p1, v2}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 44
    move-result-object v6

    .line 45
    iget-object v3, p0, Landroidx/compose/material3/t70$i$a;->a:Landroidx/compose/foundation/interaction/j;

    .line 47
    iget-object v5, p0, Landroidx/compose/material3/t70$i$a;->b:Landroidx/compose/material3/j40;

    .line 49
    const v10, 0x60001b6

    .line 52
    const/16 v11, 0xc8

    .line 54
    const/4 v1, 0x1

    .line 55
    const/4 v2, 0x0

    .line 56
    const/4 v4, 0x0

    .line 57
    const/4 v7, 0x0

    .line 58
    const/4 v8, 0x0

    .line 59
    move-object v9, p1

    .line 60
    invoke-virtual/range {v0 .. v11}, Landroidx/compose/material3/nq;->d(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/ui/g0;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFLandroidx/compose/runtime/h0;II)V

    .line 63
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_2

    .line 69
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 72
    :cond_2
    return-void

    .line 73
    :cond_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 76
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/t70$i$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
