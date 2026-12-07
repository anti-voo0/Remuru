.class final Landroidx/compose/material3/c5$a;
.super Ljava/lang/Object;
.source "Checkbox.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/c5;->o(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material3/s4;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/animation/core/n3$b<",
        "Lx0/a;",
        ">;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Landroidx/compose/animation/core/z0<",
        "Ljava/lang/Float;",
        ">;>;"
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
.field final synthetic a:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/z0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/c5$a;->a:Landroidx/compose/animation/core/z0;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3$b<",
            "Lx0/a;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x25991aaf

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.material3.CheckboxImpl.<anonymous> (Checkbox.kt:425)"

    .line 16
    invoke-static {v0, p3, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    invoke-interface {p1}, Landroidx/compose/animation/core/n3$b;->l()Ljava/lang/Object;

    .line 22
    move-result-object p3

    .line 23
    sget-object v0, Lx0/a;->Off:Lx0/a;

    .line 25
    if-ne p3, v0, :cond_1

    .line 27
    const/4 p1, 0x0

    .line 28
    const/4 p3, 0x0

    .line 29
    const/4 v0, 0x1

    .line 30
    invoke-static {p3, v0, p1}, Landroidx/compose/animation/core/o;->p(IILjava/lang/Object;)Landroidx/compose/animation/core/m2;

    .line 33
    move-result-object p1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-interface {p1}, Landroidx/compose/animation/core/n3$b;->j()Ljava/lang/Object;

    .line 38
    move-result-object p1

    .line 39
    if-ne p1, v0, :cond_2

    .line 41
    new-instance p1, Landroidx/compose/animation/core/m2;

    .line 43
    const/16 p3, 0x64

    .line 45
    invoke-direct {p1, p3}, Landroidx/compose/animation/core/m2;-><init>(I)V

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    iget-object p1, p0, Landroidx/compose/material3/c5$a;->a:Landroidx/compose/animation/core/z0;

    .line 51
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 54
    move-result p3

    .line 55
    if-eqz p3, :cond_3

    .line 57
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 60
    :cond_3
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 63
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/animation/core/n3$b;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/c5$a;->d(Landroidx/compose/animation/core/n3$b;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
