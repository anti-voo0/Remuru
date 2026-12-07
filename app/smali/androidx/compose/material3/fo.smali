.class public final synthetic Landroidx/compose/material3/fo;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function2;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Landroidx/compose/material3/he;

.field public final synthetic d:Z

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/material3/he;ZLkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/fo;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/fo;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/fo;->c:Landroidx/compose/material3/he;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/fo;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/fo;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput p6, p0, Landroidx/compose/material3/fo;->f:I

    .line 16
    iput p7, p0, Landroidx/compose/material3/fo;->g:I

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/fo;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/fo;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/fo;->c:Landroidx/compose/material3/he;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/fo;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/fo;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    iget v5, p0, Landroidx/compose/material3/fo;->f:I

    .line 13
    iget v6, p0, Landroidx/compose/material3/fo;->g:I

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 18
    check-cast p2, Ljava/lang/Integer;

    .line 20
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v8

    .line 24
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/po;->g(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/material3/he;ZLkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
