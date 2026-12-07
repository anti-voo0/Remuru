.class final Landroidx/compose/material3/an$b;
.super Ljava/lang/Object;
.source "NavigationBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/an;->m(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/nm;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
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
.field final synthetic a:Landroidx/compose/material3/internal/z2;


# direct methods
.method constructor <init>(Landroidx/compose/material3/internal/z2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/an$b;->a:Landroidx/compose/material3/internal/z2;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 9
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
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 12
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_3

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const/4 v0, -0x1

    .line 25
    const-string v1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)"

    .line 27
    const v3, -0x7c1b956b

    .line 30
    invoke-static {v3, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 35
    const-string v0, "indicatorRipple"

    .line 37
    invoke-static {p2, v0}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 40
    move-result-object p2

    .line 41
    sget-object v0, Lc0/k1;->a:Lc0/k1;

    .line 43
    invoke-virtual {v0}, Lc0/k1;->g()Lc0/j2;

    .line 46
    move-result-object v0

    .line 47
    const/4 v1, 0x6

    .line 48
    invoke-static {v0, p1, v1}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 51
    move-result-object v0

    .line 52
    invoke-static {p2, v0}, Landroidx/compose/ui/draw/l;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 55
    move-result-object p2

    .line 56
    iget-object v0, p0, Landroidx/compose/material3/an$b;->a:Landroidx/compose/material3/internal/z2;

    .line 58
    const/4 v7, 0x7

    .line 59
    const/4 v8, 0x0

    .line 60
    const/4 v3, 0x0

    .line 61
    const/4 v4, 0x0

    .line 62
    const-wide/16 v5, 0x0

    .line 64
    invoke-static/range {v3 .. v8}, Landroidx/compose/material3/ht;->e(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 67
    move-result-object v1

    .line 68
    invoke-static {p2, v0, v1}, Landroidx/compose/foundation/a4;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/w3;)Landroidx/compose/ui/g0;

    .line 71
    move-result-object p2

    .line 72
    invoke-static {p2, p1, v2}, Landroidx/compose/foundation/layout/c0;->b(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 75
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_2

    .line 81
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 84
    :cond_2
    return-void

    .line 85
    :cond_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 88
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/an$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
