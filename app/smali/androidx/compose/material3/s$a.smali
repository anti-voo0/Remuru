.class final Landroidx/compose/material3/s$a;
.super Ljava/lang/Object;
.source "AndroidMenu.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/s;->h(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JLandroidx/compose/foundation/m6;Landroidx/compose/ui/window/w;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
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
.field final synthetic a:Landroidx/compose/ui/g0;

.field final synthetic b:Landroidx/compose/animation/core/y1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/y1<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/ui/graphics/s5;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/foundation/m6;

.field final synthetic e:Landroidx/compose/ui/graphics/j5;

.field final synthetic f:J

.field final synthetic g:F

.field final synthetic h:F

.field final synthetic i:Landroidx/compose/foundation/l1;

.field final synthetic j:Lkotlin/jvm/functions/Function3;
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
.method constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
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
    iput-object p1, p0, Landroidx/compose/material3/s$a;->a:Landroidx/compose/ui/g0;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/s$a;->b:Landroidx/compose/animation/core/y1;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/s$a;->c:Landroidx/compose/runtime/e5;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/s$a;->d:Landroidx/compose/foundation/m6;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/s$a;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    iput-wide p6, p0, Landroidx/compose/material3/s$a;->f:J

    .line 13
    iput p8, p0, Landroidx/compose/material3/s$a;->g:F

    .line 15
    iput p9, p0, Landroidx/compose/material3/s$a;->h:F

    .line 17
    iput-object p10, p0, Landroidx/compose/material3/s$a;->i:Landroidx/compose/foundation/l1;

    .line 19
    iput-object p11, p0, Landroidx/compose/material3/s$a;->j:Lkotlin/jvm/functions/Function3;

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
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
    const-string v3, "androidx.compose.material3.DropdownMenu.<anonymous> (AndroidMenu.android.kt:73)"

    .line 32
    const v4, -0x36afd328    # -852685.5f

    .line 35
    invoke-static {v4, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    iget-object v4, v0, Landroidx/compose/material3/s$a;->a:Landroidx/compose/ui/g0;

    .line 40
    iget-object v5, v0, Landroidx/compose/material3/s$a;->b:Landroidx/compose/animation/core/y1;

    .line 42
    iget-object v6, v0, Landroidx/compose/material3/s$a;->c:Landroidx/compose/runtime/e5;

    .line 44
    iget-object v7, v0, Landroidx/compose/material3/s$a;->d:Landroidx/compose/foundation/m6;

    .line 46
    iget-object v8, v0, Landroidx/compose/material3/s$a;->e:Landroidx/compose/ui/graphics/j5;

    .line 48
    iget-wide v9, v0, Landroidx/compose/material3/s$a;->f:J

    .line 50
    iget v11, v0, Landroidx/compose/material3/s$a;->g:F

    .line 52
    iget v12, v0, Landroidx/compose/material3/s$a;->h:F

    .line 54
    iget-object v13, v0, Landroidx/compose/material3/s$a;->i:Landroidx/compose/foundation/l1;

    .line 56
    iget-object v14, v0, Landroidx/compose/material3/s$a;->j:Lkotlin/jvm/functions/Function3;

    .line 58
    sget v1, Landroidx/compose/animation/core/y1;->e:I

    .line 60
    shl-int/lit8 v1, v1, 0x3

    .line 62
    or-int/lit16 v1, v1, 0x180

    .line 64
    move/from16 v16, v1

    .line 66
    invoke-static/range {v4 .. v16}, Landroidx/compose/material3/ck;->d(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/ui/graphics/j5;JFFLandroidx/compose/foundation/l1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V

    .line 69
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_2

    .line 75
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 78
    :cond_2
    return-void

    .line 79
    :cond_3
    invoke-interface/range {p1 .. p1}, Landroidx/compose/runtime/h0;->E()V

    .line 82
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/s$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
