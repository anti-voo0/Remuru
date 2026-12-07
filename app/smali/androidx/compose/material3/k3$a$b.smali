.class final Landroidx/compose/material3/k3$a$b;
.super Ljava/lang/Object;
.source "BottomSheetScaffold.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/k3$a;->e(Landroidx/compose/runtime/h0;I)V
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
.field final synthetic a:Landroidx/compose/material3/r3;

.field final synthetic b:F

.field final synthetic c:F

.field final synthetic d:Z

.field final synthetic e:Landroidx/compose/ui/graphics/j5;

.field final synthetic f:J

.field final synthetic g:J

.field final synthetic h:F

.field final synthetic i:F

.field final synthetic j:Lkotlin/jvm/functions/Function2;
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

.field final synthetic k:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/layout/s0;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/material3/r3;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/r3;",
            "FFZ",
            "Landroidx/compose/ui/graphics/j5;",
            "JJFF",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/k3$a$b;->a:Landroidx/compose/material3/r3;

    .line 3
    iput p2, p0, Landroidx/compose/material3/k3$a$b;->b:F

    .line 5
    iput p3, p0, Landroidx/compose/material3/k3$a$b;->c:F

    .line 7
    iput-boolean p4, p0, Landroidx/compose/material3/k3$a$b;->d:Z

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/k3$a$b;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    iput-wide p6, p0, Landroidx/compose/material3/k3$a$b;->f:J

    .line 13
    iput-wide p8, p0, Landroidx/compose/material3/k3$a$b;->g:J

    .line 15
    iput p10, p0, Landroidx/compose/material3/k3$a$b;->h:F

    .line 17
    iput p11, p0, Landroidx/compose/material3/k3$a$b;->i:F

    .line 19
    iput-object p12, p0, Landroidx/compose/material3/k3$a$b;->j:Lkotlin/jvm/functions/Function2;

    .line 21
    iput-object p13, p0, Landroidx/compose/material3/k3$a$b;->k:Lkotlin/jvm/functions/Function3;

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 26
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 20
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
    const-string v3, "androidx.compose.material3.BottomSheetScaffold.<anonymous>.<anonymous>.<anonymous> (BottomSheetScaffold.kt:147)"

    .line 32
    const v5, -0x309d717b

    .line 35
    invoke-static {v5, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    iget-object v1, v0, Landroidx/compose/material3/k3$a$b;->a:Landroidx/compose/material3/r3;

    .line 40
    invoke-virtual {v1}, Landroidx/compose/material3/r3;->a()Landroidx/compose/material3/sx;

    .line 43
    move-result-object v1

    .line 44
    iget v5, v0, Landroidx/compose/material3/k3$a$b;->b:F

    .line 46
    iget v6, v0, Landroidx/compose/material3/k3$a$b;->c:F

    .line 48
    iget-boolean v7, v0, Landroidx/compose/material3/k3$a$b;->d:Z

    .line 50
    iget-object v8, v0, Landroidx/compose/material3/k3$a$b;->e:Landroidx/compose/ui/graphics/j5;

    .line 52
    iget-wide v9, v0, Landroidx/compose/material3/k3$a$b;->f:J

    .line 54
    iget-wide v11, v0, Landroidx/compose/material3/k3$a$b;->g:J

    .line 56
    iget v13, v0, Landroidx/compose/material3/k3$a$b;->h:F

    .line 58
    iget v14, v0, Landroidx/compose/material3/k3$a$b;->i:F

    .line 60
    iget-object v15, v0, Landroidx/compose/material3/k3$a$b;->j:Lkotlin/jvm/functions/Function2;

    .line 62
    iget-object v2, v0, Landroidx/compose/material3/k3$a$b;->k:Lkotlin/jvm/functions/Function3;

    .line 64
    const/16 v18, 0x0

    .line 66
    const/16 v19, 0x0

    .line 68
    move-object/from16 v16, v2

    .line 70
    move-object/from16 v17, v4

    .line 72
    move-object v4, v1

    .line 73
    invoke-static/range {v4 .. v19}, Landroidx/compose/material3/k3;->v(Landroidx/compose/material3/sx;FFZLandroidx/compose/ui/graphics/j5;JJFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 76
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_2

    .line 82
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 85
    :cond_2
    return-void

    .line 86
    :cond_3
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

    .line 89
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/k3$a$b;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
