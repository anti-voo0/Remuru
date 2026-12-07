.class final Landroidx/compose/material3/sp$a;
.super Ljava/lang/Object;
.source "NavigationItem.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/sp;->t(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;FLandroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;FFFFFFFFLandroidx/compose/material3/xo;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ILandroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;III)V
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

.field final synthetic b:Landroidx/compose/material3/xo;

.field final synthetic c:Z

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

.field final synthetic e:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/text/v4;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(ZLandroidx/compose/material3/xo;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/d9;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroidx/compose/material3/xo;",
            "Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/text/v4;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/material3/sp$a;->a:Z

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/sp$a;->b:Landroidx/compose/material3/xo;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/sp$a;->c:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/sp$a;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/sp$a;->e:Landroidx/compose/runtime/d9;

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/h0;I)V
    .locals 10
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 11
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_3

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const-string v0, "androidx.compose.material3.AnimatedNavigationItem.<anonymous>.<anonymous> (NavigationItem.kt:387)"

    .line 25
    const v1, 0x156f40d

    .line 28
    const/4 v2, -0x1

    .line 29
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    iget-boolean v3, p0, Landroidx/compose/material3/sp$a;->a:Z

    .line 34
    iget-object p2, p0, Landroidx/compose/material3/sp$a;->e:Landroidx/compose/runtime/d9;

    .line 36
    invoke-static {p2}, Landroidx/compose/material3/sp;->U(Landroidx/compose/runtime/d9;)Landroidx/compose/ui/text/v4;

    .line 39
    move-result-object v4

    .line 40
    iget-object v5, p0, Landroidx/compose/material3/sp$a;->b:Landroidx/compose/material3/xo;

    .line 42
    iget-boolean v6, p0, Landroidx/compose/material3/sp$a;->c:Z

    .line 44
    iget-object v7, p0, Landroidx/compose/material3/sp$a;->d:Lkotlin/jvm/functions/Function2;

    .line 46
    const/4 v9, 0x0

    .line 47
    move-object v8, p1

    .line 48
    invoke-static/range {v3 .. v9}, Landroidx/compose/material3/sp;->V(ZLandroidx/compose/ui/text/v4;Landroidx/compose/material3/xo;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 51
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_2

    .line 57
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 60
    :cond_2
    return-void

    .line 61
    :cond_3
    move-object v8, p1

    .line 62
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    .line 65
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/sp$a;->d(Landroidx/compose/runtime/h0;I)V

    .line 12
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method
