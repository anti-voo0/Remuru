.class public final synthetic Landroidx/compose/material3/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Landroidx/compose/ui/layout/h1;

.field public final synthetic c:F

.field public final synthetic d:I

.field public final synthetic e:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Landroidx/compose/ui/layout/h1;FILjava/util/List;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/j;->a:Ljava/util/List;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/j;->b:Landroidx/compose/ui/layout/h1;

    .line 8
    iput p3, p0, Landroidx/compose/material3/j;->c:F

    .line 10
    iput p4, p0, Landroidx/compose/material3/j;->d:I

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/j;->e:Ljava/util/List;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/j;->a:Ljava/util/List;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/j;->b:Landroidx/compose/ui/layout/h1;

    .line 5
    iget v2, p0, Landroidx/compose/material3/j;->c:F

    .line 7
    iget v3, p0, Landroidx/compose/material3/j;->d:I

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/j;->e:Ljava/util/List;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/ui/layout/t2$a;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/i$b;->f(Ljava/util/List;Landroidx/compose/ui/layout/h1;FILjava/util/List;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
