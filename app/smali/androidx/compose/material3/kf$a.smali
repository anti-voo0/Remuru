.class final Landroidx/compose/material3/kf$a;
.super Ljava/lang/Object;
.source "ExposedDropdownMenu.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/kf;->i(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;ZLandroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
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
.field final synthetic a:Landroidx/compose/material3/kf;

.field final synthetic b:Landroidx/compose/ui/g0;

.field final synthetic c:Z

.field final synthetic d:Landroidx/compose/animation/core/y1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/y1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/graphics/s5;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:Landroidx/compose/foundation/m6;

.field final synthetic g:Landroidx/compose/ui/graphics/j5;

.field final synthetic h:J

.field final synthetic i:F

.field final synthetic j:F

.field final synthetic k:Landroidx/compose/foundation/l1;

.field final synthetic l:Lkotlin/jvm/functions/Function3;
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
.method constructor <init>(Landroidx/compose/material3/kf;Landroidx/compose/ui/g0;ZLandroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/kf;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/animation/core/y1<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/graphics/s5;",
            ">;",
            "Landroidx/compose/foundation/m6;",
            "Landroidx/compose/ui/graphics/j5;",
            "JFF",
            "Landroidx/compose/foundation/l1;",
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
    iput-object p1, p0, Landroidx/compose/material3/kf$a;->a:Landroidx/compose/material3/kf;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/kf$a;->b:Landroidx/compose/ui/g0;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/kf$a;->c:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/kf$a;->d:Landroidx/compose/animation/core/y1;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/kf$a;->e:Landroidx/compose/runtime/e5;

    .line 11
    iput-object p6, p0, Landroidx/compose/material3/kf$a;->f:Landroidx/compose/foundation/m6;

    .line 13
    iput-object p7, p0, Landroidx/compose/material3/kf$a;->g:Landroidx/compose/ui/graphics/j5;

    .line 15
    iput-wide p8, p0, Landroidx/compose/material3/kf$a;->h:J

    .line 17
    iput p10, p0, Landroidx/compose/material3/kf$a;->i:F

    .line 19
    iput p11, p0, Landroidx/compose/material3/kf$a;->j:F

    .line 21
    iput-object p12, p0, Landroidx/compose/material3/kf$a;->k:Landroidx/compose/foundation/l1;

    .line 23
    iput-object p13, p0, Landroidx/compose/material3/kf$a;->l:Lkotlin/jvm/functions/Function3;

    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 28
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 17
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
    move-object/from16 v15, p1

    .line 17
    invoke-interface {v15, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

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
    const-string v3, "androidx.compose.material3.ExposedDropdownMenuBoxScope.ExposedDropdownMenu.<anonymous> (ExposedDropdownMenu.kt:355)"

    .line 32
    const v4, 0x7af8b32d

    .line 35
    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    iget-object v1, v0, Landroidx/compose/material3/kf$a;->a:Landroidx/compose/material3/kf;

    .line 40
    iget-object v2, v0, Landroidx/compose/material3/kf$a;->b:Landroidx/compose/ui/g0;

    .line 42
    iget-boolean v3, v0, Landroidx/compose/material3/kf$a;->c:Z

    .line 44
    invoke-virtual {v1, v2, v3}, Landroidx/compose/material3/kf;->n(Landroidx/compose/ui/g0;Z)Landroidx/compose/ui/g0;

    .line 47
    move-result-object v4

    .line 48
    iget-object v5, v0, Landroidx/compose/material3/kf$a;->d:Landroidx/compose/animation/core/y1;

    .line 50
    iget-object v6, v0, Landroidx/compose/material3/kf$a;->e:Landroidx/compose/runtime/e5;

    .line 52
    iget-object v7, v0, Landroidx/compose/material3/kf$a;->f:Landroidx/compose/foundation/m6;

    .line 54
    iget-object v8, v0, Landroidx/compose/material3/kf$a;->g:Landroidx/compose/ui/graphics/j5;

    .line 56
    iget-wide v9, v0, Landroidx/compose/material3/kf$a;->h:J

    .line 58
    iget v11, v0, Landroidx/compose/material3/kf$a;->i:F

    .line 60
    iget v12, v0, Landroidx/compose/material3/kf$a;->j:F

    .line 62
    iget-object v13, v0, Landroidx/compose/material3/kf$a;->k:Landroidx/compose/foundation/l1;

    .line 64
    iget-object v14, v0, Landroidx/compose/material3/kf$a;->l:Lkotlin/jvm/functions/Function3;

    .line 66
    sget v1, Landroidx/compose/animation/core/y1;->e:I

    .line 68
    shl-int/lit8 v1, v1, 0x3

    .line 70
    or-int/lit16 v1, v1, 0x180

    .line 72
    move/from16 v16, v1

    .line 74
    invoke-static/range {v4 .. v16}, Landroidx/compose/material3/ck;->d(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 77
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_2

    .line 83
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 86
    :cond_2
    return-void

    .line 87
    :cond_3
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

    .line 90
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/kf$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
