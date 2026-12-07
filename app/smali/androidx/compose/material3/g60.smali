.class public final synthetic Landroidx/compose/material3/g60;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Landroidx/compose/material3/k;

.field public final synthetic c:Landroidx/compose/material3/v50;

.field public final synthetic d:Z

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/material3/k;Landroidx/compose/material3/v50;ZI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/g60;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/g60;->b:Landroidx/compose/material3/k;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/g60;->c:Landroidx/compose/material3/v50;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/g60;->d:Z

    .line 12
    iput p5, p0, Landroidx/compose/material3/g60;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/g60;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/g60;->b:Landroidx/compose/material3/k;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/g60;->c:Landroidx/compose/material3/v50;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/g60;->d:Z

    .line 9
    iget v4, p0, Landroidx/compose/material3/g60;->e:I

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    move-result v6

    .line 20
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/t70;->q(Landroidx/compose/ui/g0;Landroidx/compose/material3/k;Landroidx/compose/material3/v50;ZILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
