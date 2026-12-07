.class final Landroidx/compose/material3/cb$b;
.super Ljava/lang/Object;
.source "DateRangePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/cb;->i(Landroidx/compose/material3/kb;Landroidx/compose/ui/g0;Landroidx/compose/material3/b8;Landroidx/compose/material3/u7;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/focus/k0;Landroidx/compose/runtime/h0;II)V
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
.field final synthetic a:Landroidx/compose/material3/kb;

.field final synthetic b:Landroidx/compose/material3/b8;

.field final synthetic c:Landroidx/compose/material3/u7;


# direct methods
.method constructor <init>(Landroidx/compose/material3/kb;Landroidx/compose/material3/b8;Landroidx/compose/material3/u7;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/cb$b;->a:Landroidx/compose/material3/kb;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/cb$b;->b:Landroidx/compose/material3/b8;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/cb$b;->c:Landroidx/compose/material3/u7;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 14
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p2

    .line 3
    and-int/lit8 v1, v0, 0x3

    .line 5
    const/4 v2, 0x2

    .line 6
    if-eq v1, v2, :cond_0

    .line 8
    const/4 v1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    and-int/lit8 v2, v0, 0x1

    .line 13
    move-object v11, p1

    .line 14
    invoke-interface {p1, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_3

    .line 20
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_1

    .line 26
    const/4 v1, -0x1

    .line 27
    const-string v2, "androidx.compose.material3.DateRangePicker.<anonymous> (DateRangePicker.kt:112)"

    .line 29
    const v3, -0x13c089be

    .line 32
    invoke-static {v3, v0, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 35
    :cond_1
    sget-object v3, Landroidx/compose/material3/sa;->a:Landroidx/compose/material3/sa;

    .line 37
    iget-object v0, p0, Landroidx/compose/material3/cb$b;->a:Landroidx/compose/material3/kb;

    .line 39
    invoke-interface {v0}, Landroidx/compose/material3/kb;->k()Ljava/lang/Long;

    .line 42
    move-result-object v4

    .line 43
    iget-object v0, p0, Landroidx/compose/material3/cb$b;->a:Landroidx/compose/material3/kb;

    .line 45
    invoke-interface {v0}, Landroidx/compose/material3/kb;->h()Ljava/lang/Long;

    .line 48
    move-result-object v5

    .line 49
    iget-object v0, p0, Landroidx/compose/material3/cb$b;->a:Landroidx/compose/material3/kb;

    .line 51
    invoke-interface {v0}, Landroidx/compose/material3/kb;->e()I

    .line 54
    move-result v6

    .line 55
    iget-object v7, p0, Landroidx/compose/material3/cb$b;->b:Landroidx/compose/material3/b8;

    .line 57
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 59
    invoke-static {}, Landroidx/compose/material3/cb;->w()Landroidx/compose/foundation/layout/g8;

    .line 62
    move-result-object v1

    .line 63
    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/d8;->q(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/ui/g0;

    .line 66
    move-result-object v8

    .line 67
    iget-object v0, p0, Landroidx/compose/material3/cb$b;->c:Landroidx/compose/material3/u7;

    .line 69
    invoke-virtual {v0}, Landroidx/compose/material3/u7;->t()J

    .line 72
    move-result-wide v9

    .line 73
    const v12, 0x186000

    .line 76
    const/4 v13, 0x0

    .line 77
    invoke-virtual/range {v3 .. v13}, Landroidx/compose/material3/sa;->f(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/b8;Landroidx/compose/ui/g0;JLandroidx/compose/runtime/h0;II)V

    .line 80
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_2

    .line 86
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 89
    :cond_2
    return-void

    .line 90
    :cond_3
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 93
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/cb$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
