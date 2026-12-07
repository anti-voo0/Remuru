.class public final synthetic Landroidx/compose/material3/c20;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/m20;

.field public final synthetic b:Lkotlin/jvm/functions/Function3;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Lkotlin/jvm/functions/Function1;

.field public final synthetic h:Lkotlin/jvm/functions/Function3;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/c20;->a:Landroidx/compose/material3/m20;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/c20;->b:Lkotlin/jvm/functions/Function3;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/c20;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/c20;->d:Z

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material3/c20;->e:Z

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material3/c20;->f:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/c20;->g:Lkotlin/jvm/functions/Function1;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/c20;->h:Lkotlin/jvm/functions/Function3;

    .line 20
    iput p9, p0, Landroidx/compose/material3/c20;->i:I

    .line 22
    iput p10, p0, Landroidx/compose/material3/c20;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/c20;->a:Landroidx/compose/material3/m20;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/c20;->b:Lkotlin/jvm/functions/Function3;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/c20;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/c20;->d:Z

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material3/c20;->e:Z

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material3/c20;->f:Z

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/c20;->g:Lkotlin/jvm/functions/Function1;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/c20;->h:Lkotlin/jvm/functions/Function3;

    .line 17
    iget v8, p0, Landroidx/compose/material3/c20;->i:I

    .line 19
    iget v9, p0, Landroidx/compose/material3/c20;->j:I

    .line 21
    move-object v10, p1

    .line 22
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 24
    check-cast p2, Ljava/lang/Integer;

    .line 26
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 29
    move-result v11

    .line 30
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/f20;->e(Landroidx/compose/material3/m20;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;ZZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method
