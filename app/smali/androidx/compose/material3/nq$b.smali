.class final Landroidx/compose/material3/nq$b;
.super Ljava/lang/Object;
.source "TextFieldDefaults.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/nq;->h(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/j1;Landroidx/compose/foundation/interaction/h;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/j40;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V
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


# direct methods
.method constructor <init>(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/nq$b;->a:Z

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material3/nq$b;->b:Z

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/nq$b;->c:Landroidx/compose/foundation/interaction/h;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/nq$b;->d:Landroidx/compose/material3/j40;

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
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
    const-string v2, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)"

    .line 26
    const v3, -0x356bff5d    # -4849745.5f

    .line 29
    invoke-static {v3, p2, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    sget-object v0, Landroidx/compose/material3/nq;->a:Landroidx/compose/material3/nq;

    .line 34
    iget-boolean v1, p0, Landroidx/compose/material3/nq$b;->a:Z

    .line 36
    iget-boolean v2, p0, Landroidx/compose/material3/nq$b;->b:Z

    .line 38
    iget-object v3, p0, Landroidx/compose/material3/nq$b;->c:Landroidx/compose/foundation/interaction/h;

    .line 40
    sget-object v4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 42
    iget-object v5, p0, Landroidx/compose/material3/nq$b;->d:Landroidx/compose/material3/j40;

    .line 44
    const/4 v6, 0x6

    .line 45
    invoke-virtual {v0, p1, v6}, Landroidx/compose/material3/nq;->s(Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 48
    move-result-object v6

    .line 49
    invoke-virtual {v0}, Landroidx/compose/material3/nq;->p()F

    .line 52
    move-result v7

    .line 53
    invoke-virtual {v0}, Landroidx/compose/material3/nq;->t()F

    .line 56
    move-result v8

    .line 57
    const v10, 0x6d80c00

    .line 60
    const/4 v11, 0x0

    .line 61
    move-object v9, p1

    .line 62
    invoke-virtual/range {v0 .. v11}, Landroidx/compose/material3/nq;->d(ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/ui/g0;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFLandroidx/compose/runtime/h0;II)V

    .line 65
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_2

    .line 71
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 74
    :cond_2
    return-void

    .line 75
    :cond_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 78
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/nq$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
