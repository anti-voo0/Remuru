.class final Landroidx/compose/material3/i00$f;
.super Ljava/lang/Object;
.source "Slider.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/i00;->z(Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/material3/jy;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/material3/ct;",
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

.field final synthetic b:Landroidx/compose/material3/jy;

.field final synthetic c:Z


# direct methods
.method constructor <init>(Landroidx/compose/foundation/interaction/j;Landroidx/compose/material3/jy;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/i00$f;->a:Landroidx/compose/foundation/interaction/j;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/i00$f;->b:Landroidx/compose/material3/jy;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/i00$f;->c:Z

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/material3/ct;Landroidx/compose/runtime/h0;I)V
    .locals 12
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 p1, -0x1

    .line 8
    const-string v0, "androidx.compose.material3.RangeSlider.<anonymous> (Slider.kt:520)"

    .line 10
    const v1, -0x6d330461

    .line 13
    invoke-static {v1, p3, p1, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object v2, Landroidx/compose/material3/jz;->a:Landroidx/compose/material3/jz;

    .line 18
    iget-object v3, p0, Landroidx/compose/material3/i00$f;->a:Landroidx/compose/foundation/interaction/j;

    .line 20
    iget-object v5, p0, Landroidx/compose/material3/i00$f;->b:Landroidx/compose/material3/jy;

    .line 22
    iget-boolean v6, p0, Landroidx/compose/material3/i00$f;->c:Z

    .line 24
    const v10, 0x30006

    .line 27
    const/16 v11, 0x12

    .line 29
    const/4 v4, 0x0

    .line 30
    const-wide/16 v7, 0x0

    .line 32
    move-object v9, p2

    .line 33
    invoke-virtual/range {v2 .. v11}, Landroidx/compose/material3/jz;->B(Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/g0;Landroidx/compose/material3/jy;ZJLandroidx/compose/runtime/h0;II)V

    .line 36
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 42
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 45
    :cond_1
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/material3/ct;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/i00$f;->d(Landroidx/compose/material3/ct;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
