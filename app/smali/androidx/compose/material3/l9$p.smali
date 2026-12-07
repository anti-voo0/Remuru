.class final Landroidx/compose/material3/l9$p;
.super Ljava/lang/Object;
.source "DatePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/l9;->g0(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/vector/d;Ljava/lang/String;Landroidx/compose/ui/g0;ZLandroidx/compose/runtime/h0;II)V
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
.field final synthetic a:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/ui/g0;

.field final synthetic c:Z

.field final synthetic d:Landroidx/compose/ui/graphics/vector/d;

.field final synthetic e:Ljava/lang/String;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/vector/d;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/ui/graphics/vector/d;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/l9$p;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/l9$p;->b:Landroidx/compose/ui/g0;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/l9$p;->c:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/l9$p;->d:Landroidx/compose/ui/graphics/vector/d;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/l9$p;->e:Ljava/lang/String;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 10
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
    const/4 v3, 0x1

    .line 5
    if-eq v1, v2, :cond_0

    .line 7
    move v1, v3

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    and-int/lit8 v2, p2, 0x1

    .line 12
    invoke-interface {p1, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_3

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 24
    const/4 v1, -0x1

    .line 25
    const-string v2, "androidx.compose.material3.IconButtonWithTooltip.<anonymous> (DatePicker.kt:2286)"

    .line 27
    const v4, -0x430cbc9a

    .line 30
    invoke-static {v4, p2, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    iget-object v0, p0, Landroidx/compose/material3/l9$p;->a:Lkotlin/jvm/functions/Function0;

    .line 35
    iget-object v1, p0, Landroidx/compose/material3/l9$p;->b:Landroidx/compose/ui/g0;

    .line 37
    iget-boolean v2, p0, Landroidx/compose/material3/l9$p;->c:Z

    .line 39
    new-instance v4, Landroidx/compose/material3/l9$p$a;

    .line 41
    iget-object v5, p0, Landroidx/compose/material3/l9$p;->d:Landroidx/compose/ui/graphics/vector/d;

    .line 43
    iget-object v6, p0, Landroidx/compose/material3/l9$p;->e:Ljava/lang/String;

    .line 45
    invoke-direct {v4, v5, v6}, Landroidx/compose/material3/l9$p$a;-><init>(Landroidx/compose/ui/graphics/vector/d;Ljava/lang/String;)V

    .line 48
    const/16 v5, 0x36

    .line 50
    const v6, -0x4d8cfcf8

    .line 53
    invoke-static {v6, v3, v4, p1, v5}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 56
    move-result-object v6

    .line 57
    const/high16 v8, 0x180000

    .line 59
    const/16 v9, 0x38

    .line 61
    const/4 v3, 0x0

    .line 62
    const/4 v4, 0x0

    .line 63
    const/4 v5, 0x0

    .line 64
    move-object v7, p1

    .line 65
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/ei;->D(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jh;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 68
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_2

    .line 74
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 77
    :cond_2
    return-void

    .line 78
    :cond_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 81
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/l9$p;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
