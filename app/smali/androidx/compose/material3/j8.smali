.class public final synthetic Landroidx/compose/material3/j8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lkotlin/jvm/functions/Function0;

.field public final synthetic g:Lkotlin/jvm/functions/Function0;

.field public final synthetic h:Lkotlin/jvm/functions/Function0;

.field public final synthetic i:Landroidx/compose/material3/u7;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;ZZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/u7;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/j8;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/j8;->b:Z

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/j8;->c:Z

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/j8;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/j8;->e:Ljava/lang/String;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/j8;->f:Lkotlin/jvm/functions/Function0;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/j8;->g:Lkotlin/jvm/functions/Function0;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/j8;->h:Lkotlin/jvm/functions/Function0;

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/j8;->i:Landroidx/compose/material3/u7;

    .line 22
    iput p10, p0, Landroidx/compose/material3/j8;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/j8;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/j8;->b:Z

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/j8;->c:Z

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/j8;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/j8;->e:Ljava/lang/String;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/j8;->f:Lkotlin/jvm/functions/Function0;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/j8;->g:Lkotlin/jvm/functions/Function0;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/j8;->h:Lkotlin/jvm/functions/Function0;

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/j8;->i:Landroidx/compose/material3/u7;

    .line 19
    iget v9, p0, Landroidx/compose/material3/j8;->j:I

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
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/l9;->p(Landroidx/compose/ui/g0;ZZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/u7;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method
