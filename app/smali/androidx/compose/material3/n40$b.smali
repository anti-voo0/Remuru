.class final Landroidx/compose/material3/n40$b;
.super Ljava/lang/Object;
.source "TextFieldDefaults.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/n40;->h(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/interaction/h;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V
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
.field final synthetic a:Z

.field final synthetic b:Z

.field final synthetic c:Landroidx/compose/foundation/interaction/h;

.field final synthetic d:Landroidx/compose/material3/j40;

.field final synthetic e:Landroidx/compose/ui/graphics/j5;


# direct methods
.method constructor <init>(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/n40$b;->a:Z

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material3/n40$b;->b:Z

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/n40$b;->c:Landroidx/compose/foundation/interaction/h;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/n40$b;->d:Landroidx/compose/material3/j40;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/n40$b;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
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
    move/from16 v1, p2

    .line 5
    and-int/lit8 v2, v1, 0x3

    .line 7
    const/4 v3, 0x2

    .line 8
    if-eq v2, v3, :cond_0

    .line 10
    const/4 v2, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v2, 0x0

    .line 13
    :goto_0
    and-int/lit8 v3, v1, 0x1

    .line 15
    move-object/from16 v13, p1

    .line 17
    invoke-interface {v13, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_3

    .line 23
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    const/4 v2, -0x1

    .line 30
    const-string v3, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)"

    .line 32
    const v4, 0x18e8c5b6

    .line 35
    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    sget-object v4, Landroidx/compose/material3/n40;->a:Landroidx/compose/material3/n40;

    .line 40
    iget-boolean v5, v0, Landroidx/compose/material3/n40$b;->a:Z

    .line 42
    iget-boolean v6, v0, Landroidx/compose/material3/n40$b;->b:Z

    .line 44
    iget-object v7, v0, Landroidx/compose/material3/n40$b;->c:Landroidx/compose/foundation/interaction/h;

    .line 46
    sget-object v8, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 48
    iget-object v9, v0, Landroidx/compose/material3/n40$b;->d:Landroidx/compose/material3/j40;

    .line 50
    iget-object v10, v0, Landroidx/compose/material3/n40$b;->e:Landroidx/compose/ui/graphics/j5;

    .line 52
    invoke-virtual {v4}, Landroidx/compose/material3/n40;->v()F

    .line 55
    move-result v11

    .line 56
    invoke-virtual {v4}, Landroidx/compose/material3/n40;->D()F

    .line 59
    move-result v12

    .line 60
    const v14, 0x6d80c00

    .line 63
    const/4 v15, 0x0

    .line 64
    invoke-virtual/range {v4 .. v15}, Landroidx/compose/material3/n40;->d(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/ui/g0;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFLandroidx/compose/runtime/h0;II)V

    .line 67
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_2

    .line 73
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 76
    :cond_2
    return-void

    .line 77
    :cond_3
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

    .line 80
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/n40$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
