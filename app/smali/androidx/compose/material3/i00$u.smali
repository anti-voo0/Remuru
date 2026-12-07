.class final Landroidx/compose/material3/i00$u;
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
.field final synthetic a:Z

.field final synthetic b:Landroidx/compose/material3/jy;


# direct methods
.method constructor <init>(ZLandroidx/compose/material3/jy;)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/i00$u;->a:Z

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/i00$u;->b:Landroidx/compose/material3/jy;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/material3/s00;Landroidx/compose/runtime/h0;I)V
    .locals 18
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
    const-string v3, "androidx.compose.material3.VerticalSlider.<anonymous> (Slider.kt:431)"

    .line 14
    const v4, -0x65794ba3

    .line 17
    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 20
    :cond_0
    sget-object v5, Landroidx/compose/material3/jz;->a:Landroidx/compose/material3/jz;

    .line 22
    sget-object v2, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 24
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    .line 30
    move-result v7

    .line 31
    iget-boolean v9, v0, Landroidx/compose/material3/i00$u;->a:Z

    .line 33
    iget-object v10, v0, Landroidx/compose/material3/i00$u;->b:Landroidx/compose/material3/jy;

    .line 35
    and-int/lit8 v1, v1, 0xe

    .line 37
    const v2, 0x30000030

    .line 40
    or-int v16, v1, v2

    .line 42
    const/16 v17, 0x1e4

    .line 44
    const/4 v8, 0x0

    .line 45
    const/4 v11, 0x0

    .line 46
    const/4 v12, 0x0

    .line 47
    const/4 v13, 0x0

    .line 48
    const/4 v14, 0x0

    .line 49
    move-object/from16 v6, p1

    .line 51
    move-object/from16 v15, p2

    .line 53
    invoke-virtual/range {v5 .. v17}, Landroidx/compose/material3/jz;->P(Landroidx/compose/material3/s00;FLandroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/runtime/h0;II)V

    .line 56
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_1

    .line 62
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 65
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
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/i00$u;->d(Landroidx/compose/material3/s00;Landroidx/compose/runtime/h0;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
