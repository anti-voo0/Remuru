.class public final synthetic Landroidx/compose/material3/fw;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Landroidx/compose/ui/layout/h1;

.field public final synthetic c:Landroidx/compose/material3/gw;

.field public final synthetic d:I

.field public final synthetic e:Ljava/util/List;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Landroidx/compose/ui/layout/h1;Landroidx/compose/material3/gw;ILjava/util/List;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/fw;->a:Ljava/util/List;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/fw;->b:Landroidx/compose/ui/layout/h1;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/fw;->c:Landroidx/compose/material3/gw;

    .line 10
    iput p4, p0, Landroidx/compose/material3/fw;->d:I

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/fw;->e:Ljava/util/List;

    .line 14
    iput p6, p0, Landroidx/compose/material3/fw;->f:I

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/fw;->a:Ljava/util/List;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/fw;->b:Landroidx/compose/ui/layout/h1;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/fw;->c:Landroidx/compose/material3/gw;

    .line 7
    iget v3, p0, Landroidx/compose/material3/fw;->d:I

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/fw;->e:Ljava/util/List;

    .line 11
    iget v5, p0, Landroidx/compose/material3/fw;->f:I

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/ui/layout/t2$a;

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/gw;->f(Ljava/util/List;Landroidx/compose/ui/layout/h1;Landroidx/compose/material3/gw;ILjava/util/List;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
