.class final Landroidx/compose/material3/nv$p;
.super Ljava/lang/Object;
.source "SearchBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/nv;->d0(Landroidx/compose/animation/core/c;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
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
.field final synthetic a:Landroidx/compose/ui/graphics/j5;

.field final synthetic b:Landroidx/compose/material3/tt;

.field final synthetic c:F

.field final synthetic d:F


# direct methods
.method constructor <init>(Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FF)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/nv$p;->a:Landroidx/compose/ui/graphics/j5;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/nv$p;->b:Landroidx/compose/material3/tt;

    .line 5
    iput p3, p0, Landroidx/compose/material3/nv$p;->c:F

    .line 7
    iput p4, p0, Landroidx/compose/material3/nv$p;->d:F

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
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
    move-object/from16 v11, p1

    .line 5
    move/from16 v1, p2

    .line 7
    and-int/lit8 v2, v1, 0x3

    .line 9
    const/4 v3, 0x2

    .line 10
    const/4 v4, 0x0

    .line 11
    if-eq v2, v3, :cond_0

    .line 13
    const/4 v2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v2, v4

    .line 16
    :goto_0
    and-int/lit8 v3, v1, 0x1

    .line 18
    invoke-interface {v11, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_3

    .line 24
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 30
    const/4 v2, -0x1

    .line 31
    const-string v3, "androidx.compose.material3.SearchBarImpl.<anonymous> (SearchBar.kt:2119)"

    .line 33
    const v5, -0x4dbf7515

    .line 36
    invoke-static {v5, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 39
    :cond_1
    iget-object v2, v0, Landroidx/compose/material3/nv$p;->a:Landroidx/compose/ui/graphics/j5;

    .line 41
    iget-object v1, v0, Landroidx/compose/material3/nv$p;->b:Landroidx/compose/material3/tt;

    .line 43
    invoke-virtual {v1}, Landroidx/compose/material3/tt;->a()J

    .line 46
    move-result-wide v5

    .line 47
    iget-object v1, v0, Landroidx/compose/material3/nv$p;->b:Landroidx/compose/material3/tt;

    .line 49
    invoke-virtual {v1}, Landroidx/compose/material3/tt;->a()J

    .line 52
    move-result-wide v7

    .line 53
    invoke-static {v7, v8, v11, v4}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 56
    move-result-wide v3

    .line 57
    iget v7, v0, Landroidx/compose/material3/nv$p;->c:F

    .line 59
    iget v8, v0, Landroidx/compose/material3/nv$p;->d:F

    .line 61
    sget-object v1, Landroidx/compose/material3/y6;->a:Landroidx/compose/material3/y6;

    .line 63
    invoke-virtual {v1}, Landroidx/compose/material3/y6;->b()Lkotlin/jvm/functions/Function2;

    .line 66
    move-result-object v10

    .line 67
    const/high16 v12, 0xc00000

    .line 69
    const/16 v13, 0x41

    .line 71
    const/4 v1, 0x0

    .line 72
    const/4 v9, 0x0

    .line 73
    move-wide v14, v5

    .line 74
    move-wide v5, v3

    .line 75
    move-wide v3, v14

    .line 76
    invoke-static/range {v1 .. v13}, Landroidx/compose/material3/t10;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 79
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_2

    .line 85
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 88
    :cond_2
    return-void

    .line 89
    :cond_3
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/nv$p;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
