.class final Landroidx/compose/material3/t70$c$a;
.super Ljava/lang/Object;
.source "TimePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/t70$c;->e(Landroidx/collection/m0;Landroidx/compose/runtime/h0;I)V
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
.field final synthetic a:Landroidx/compose/material3/v50;

.field final synthetic b:Landroidx/collection/m0;

.field final synthetic c:Landroidx/compose/material3/k;

.field final synthetic d:Z


# direct methods
.method constructor <init>(Landroidx/compose/material3/v50;Landroidx/collection/m0;Landroidx/compose/material3/k;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/t70$c$a;->a:Landroidx/compose/material3/v50;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/t70$c$a;->b:Landroidx/collection/m0;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/t70$c$a;->c:Landroidx/compose/material3/k;

    .line 7
    iput-boolean p4, p0, Landroidx/compose/material3/t70$c$a;->d:Z

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 5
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
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    move v0, v3

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v2

    .line 11
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 13
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_3

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous> (TimePicker.kt:1613)"

    .line 27
    const v1, -0x5e79827

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p2, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 37
    move-result-object p2

    .line 38
    iget-object v0, p0, Landroidx/compose/material3/t70$c$a;->a:Landroidx/compose/material3/v50;

    .line 40
    invoke-virtual {v0, v2}, Landroidx/compose/material3/v50;->a(Z)J

    .line 43
    move-result-wide v0

    .line 44
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 51
    move-result-object p2

    .line 52
    new-instance v0, Landroidx/compose/material3/t70$c$a$a;

    .line 54
    iget-object v1, p0, Landroidx/compose/material3/t70$c$a;->b:Landroidx/collection/m0;

    .line 56
    iget-object v2, p0, Landroidx/compose/material3/t70$c$a;->c:Landroidx/compose/material3/k;

    .line 58
    iget-boolean v4, p0, Landroidx/compose/material3/t70$c$a;->d:Z

    .line 60
    invoke-direct {v0, v1, v2, v4}, Landroidx/compose/material3/t70$c$a$a;-><init>(Landroidx/collection/m0;Landroidx/compose/material3/k;Z)V

    .line 63
    const/16 v1, 0x36

    .line 65
    const v2, -0x239494e7

    .line 68
    invoke-static {v2, v3, v0, p1, v1}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 71
    move-result-object v0

    .line 72
    sget v1, Landroidx/compose/runtime/h6;->i:I

    .line 74
    or-int/lit8 v1, v1, 0x30

    .line 76
    invoke-static {p2, v0, p1, v1}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 79
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_2

    .line 85
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 88
    :cond_2
    return-void

    .line 89
    :cond_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 92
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/t70$c$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
