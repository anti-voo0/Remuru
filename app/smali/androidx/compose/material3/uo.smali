.class public final synthetic Landroidx/compose/material3/uo;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/he;

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Landroidx/compose/runtime/e5;

.field public final synthetic e:Landroidx/compose/runtime/b5;

.field public final synthetic f:F


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/he;ILjava/util/List;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/b5;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/uo;->a:Landroidx/compose/material3/he;

    .line 6
    iput p2, p0, Landroidx/compose/material3/uo;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/uo;->c:Ljava/util/List;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/uo;->d:Landroidx/compose/runtime/e5;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/uo;->e:Landroidx/compose/runtime/b5;

    .line 14
    iput p6, p0, Landroidx/compose/material3/uo;->f:F

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/uo;->a:Landroidx/compose/material3/he;

    .line 3
    iget v1, p0, Landroidx/compose/material3/uo;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/uo;->c:Ljava/util/List;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/uo;->d:Landroidx/compose/runtime/e5;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/uo;->e:Landroidx/compose/runtime/b5;

    .line 11
    iget v5, p0, Landroidx/compose/material3/uo;->f:F

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/ui/layout/t2$a;

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/po$j;->g(Landroidx/compose/material3/he;ILjava/util/List;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/b5;FLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
