.class final Landroidx/compose/material3/i00$t;
.super Ljava/lang/Object;
.source "Slider.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/i00;->W(Landroidx/compose/material3/s00;Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/material3/s00;",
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
    iput-object p1, p0, Landroidx/compose/material3/i00$t;->a:Landroidx/compose/foundation/interaction/j;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/i00$t;->b:Landroidx/compose/material3/jy;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/i00$t;->c:Z

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/material3/s00;Landroidx/compose/runtime/h0;I)V
    .locals 16
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p3

    .line 5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 11
    const/4 v2, -0x1

    .line 12
    const-string v3, "androidx.compose.material3.VerticalSlider.<anonymous> (Slider.kt:422)"

    .line 14
    const v4, 0x710c3232

    .line 17
    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 20
    :cond_0
    sget-object v5, Landroidx/compose/material3/jz;->a:Landroidx/compose/material3/jz;

    .line 22
    iget-object v6, v0, Landroidx/compose/material3/i00$t;->a:Landroidx/compose/foundation/interaction/j;

    .line 24
    iget-object v9, v0, Landroidx/compose/material3/i00$t;->b:Landroidx/compose/material3/jy;

    .line 26
    iget-boolean v10, v0, Landroidx/compose/material3/i00$t;->c:Z

    .line 28
    invoke-static {}, Landroidx/compose/material3/i00;->d0()J

    .line 31
    move-result-wide v11

    .line 32
    shl-int/lit8 v1, v1, 0x3

    .line 34
    and-int/lit8 v1, v1, 0x70

    .line 36
    const/high16 v2, 0x1b0000

    .line 38
    or-int v14, v1, v2

    .line 40
    const/4 v15, 0x4

    .line 41
    const/4 v8, 0x0

    .line 42
    move-object/from16 v7, p1

    .line 44
    move-object/from16 v13, p2

    .line 46
    invoke-virtual/range {v5 .. v15}, Landroidx/compose/material3/jz;->C(Landroidx/compose/foundation/interaction/j;Landroidx/compose/material3/s00;Landroidx/compose/ui/g0;Landroidx/compose/material3/jy;ZJLandroidx/compose/runtime/h0;II)V

    .line 49
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_1

    .line 55
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 58
    :cond_1
    return-void
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/material3/s00;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/i00$t;->d(Landroidx/compose/material3/s00;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
