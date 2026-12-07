.class public final synthetic Landroidx/compose/material3/c40;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:Landroidx/compose/material3/st;

.field public final synthetic e:I

.field public final synthetic f:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/st;ILkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/c40;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/c40;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/c40;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/c40;->d:Landroidx/compose/material3/st;

    .line 12
    iput p5, p0, Landroidx/compose/material3/c40;->e:I

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/c40;->f:Lkotlin/jvm/functions/Function3;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/c40;->a:F

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/c40;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/c40;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/c40;->d:Landroidx/compose/material3/st;

    .line 9
    iget v4, p0, Landroidx/compose/material3/c40;->e:I

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/c40;->f:Lkotlin/jvm/functions/Function3;

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/ui/layout/n3;

    .line 16
    move-object v7, p2

    .line 17
    check-cast v7, Landroidx/compose/ui/unit/c;

    .line 19
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/y30$f;->e(FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/st;ILkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
