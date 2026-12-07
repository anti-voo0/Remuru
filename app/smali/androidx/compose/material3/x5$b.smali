.class final Landroidx/compose/material3/x5$b;
.super Ljava/lang/Object;
.source "Chip.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/x5;->x(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/e5;Landroidx/compose/material3/f5;Landroidx/compose/foundation/l1;FLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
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
.field final synthetic a:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/compose/ui/text/v4;

.field final synthetic c:J

.field final synthetic d:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:Landroidx/compose/material3/e5;

.field final synthetic g:Z

.field final synthetic h:F

.field final synthetic i:Landroidx/compose/foundation/layout/g8;


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/e5;ZFLandroidx/compose/foundation/layout/g8;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/text/v4;",
            "J",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/material3/e5;",
            "ZF",
            "Landroidx/compose/foundation/layout/g8;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/x5$b;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/x5$b;->b:Landroidx/compose/ui/text/v4;

    .line 5
    iput-wide p3, p0, Landroidx/compose/material3/x5$b;->c:J

    .line 7
    iput-object p5, p0, Landroidx/compose/material3/x5$b;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iput-object p6, p0, Landroidx/compose/material3/x5$b;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    iput-object p7, p0, Landroidx/compose/material3/x5$b;->f:Landroidx/compose/material3/e5;

    .line 13
    iput-boolean p8, p0, Landroidx/compose/material3/x5$b;->g:Z

    .line 15
    iput p9, p0, Landroidx/compose/material3/x5$b;->h:F

    .line 17
    iput-object p10, p0, Landroidx/compose/material3/x5$b;->i:Landroidx/compose/foundation/layout/g8;

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 19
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
    move-object/from16 v4, p1

    .line 17
    invoke-interface {v4, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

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
    const-string v3, "androidx.compose.material3.Chip.<anonymous> (Chip.kt:1970)"

    .line 32
    const v5, -0x43a1515

    .line 35
    invoke-static {v5, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    iget-object v4, v0, Landroidx/compose/material3/x5$b;->a:Lkotlin/jvm/functions/Function2;

    .line 40
    iget-object v5, v0, Landroidx/compose/material3/x5$b;->b:Landroidx/compose/ui/text/v4;

    .line 42
    iget-wide v6, v0, Landroidx/compose/material3/x5$b;->c:J

    .line 44
    iget-object v8, v0, Landroidx/compose/material3/x5$b;->d:Lkotlin/jvm/functions/Function2;

    .line 46
    iget-object v10, v0, Landroidx/compose/material3/x5$b;->e:Lkotlin/jvm/functions/Function2;

    .line 48
    iget-object v1, v0, Landroidx/compose/material3/x5$b;->f:Landroidx/compose/material3/e5;

    .line 50
    iget-boolean v2, v0, Landroidx/compose/material3/x5$b;->g:Z

    .line 52
    invoke-virtual {v1, v2}, Landroidx/compose/material3/e5;->m(Z)J

    .line 55
    move-result-wide v11

    .line 56
    iget-object v1, v0, Landroidx/compose/material3/x5$b;->f:Landroidx/compose/material3/e5;

    .line 58
    iget-boolean v2, v0, Landroidx/compose/material3/x5$b;->g:Z

    .line 60
    invoke-virtual {v1, v2}, Landroidx/compose/material3/e5;->n(Z)J

    .line 63
    move-result-wide v13

    .line 64
    iget v15, v0, Landroidx/compose/material3/x5$b;->h:F

    .line 66
    iget-object v1, v0, Landroidx/compose/material3/x5$b;->i:Landroidx/compose/foundation/layout/g8;

    .line 68
    const/16 v18, 0x6000

    .line 70
    const/4 v9, 0x0

    .line 71
    move-object/from16 v17, p1

    .line 73
    move-object/from16 v16, v1

    .line 75
    invoke-static/range {v4 .. v18}, Landroidx/compose/material3/x5;->Y(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/runtime/h0;I)V

    .line 78
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 81
    move-result v1

    .line 82
    if-eqz v1, :cond_2

    .line 84
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 87
    :cond_2
    return-void

    .line 88
    :cond_3
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

    .line 91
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/x5$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
