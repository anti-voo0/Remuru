.class public final synthetic Landroidx/compose/material3/d8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/ba;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Landroidx/compose/material3/b8;

.field public final synthetic d:Landroidx/compose/material3/u7;

.field public final synthetic e:Lkotlin/jvm/functions/Function2;

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:Z

.field public final synthetic h:Landroidx/compose/ui/focus/k0;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/ba;Landroidx/compose/ui/g0;Landroidx/compose/material3/b8;Landroidx/compose/material3/u7;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/focus/k0;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/d8;->a:Landroidx/compose/material3/ba;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/d8;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/d8;->c:Landroidx/compose/material3/b8;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/d8;->d:Landroidx/compose/material3/u7;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/d8;->e:Lkotlin/jvm/functions/Function2;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/d8;->f:Lkotlin/jvm/functions/Function2;

    .line 16
    iput-boolean p7, p0, Landroidx/compose/material3/d8;->g:Z

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/d8;->h:Landroidx/compose/ui/focus/k0;

    .line 20
    iput p9, p0, Landroidx/compose/material3/d8;->i:I

    .line 22
    iput p10, p0, Landroidx/compose/material3/d8;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/d8;->a:Landroidx/compose/material3/ba;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/d8;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/d8;->c:Landroidx/compose/material3/b8;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/d8;->d:Landroidx/compose/material3/u7;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/d8;->e:Lkotlin/jvm/functions/Function2;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/d8;->f:Lkotlin/jvm/functions/Function2;

    .line 13
    iget-boolean v6, p0, Landroidx/compose/material3/d8;->g:Z

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/d8;->h:Landroidx/compose/ui/focus/k0;

    .line 17
    iget v8, p0, Landroidx/compose/material3/d8;->i:I

    .line 19
    iget v9, p0, Landroidx/compose/material3/d8;->j:I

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
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/l9;->D(Landroidx/compose/material3/ba;Landroidx/compose/ui/g0;Landroidx/compose/material3/b8;Landroidx/compose/material3/u7;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/focus/k0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method
