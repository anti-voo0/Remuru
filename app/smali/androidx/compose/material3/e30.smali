.class public final synthetic Landroidx/compose/material3/e30;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/layout/t2;

.field public final synthetic b:Landroidx/compose/ui/layout/t2;

.field public final synthetic c:Landroidx/compose/ui/layout/h1;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Integer;

.field public final synthetic g:Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;IILjava/lang/Integer;Ljava/lang/Integer;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/e30;->a:Landroidx/compose/ui/layout/t2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/e30;->b:Landroidx/compose/ui/layout/t2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/e30;->c:Landroidx/compose/ui/layout/h1;

    .line 10
    iput p4, p0, Landroidx/compose/material3/e30;->d:I

    .line 12
    iput p5, p0, Landroidx/compose/material3/e30;->e:I

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/e30;->f:Ljava/lang/Integer;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/e30;->g:Ljava/lang/Integer;

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/e30;->a:Landroidx/compose/ui/layout/t2;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/e30;->b:Landroidx/compose/ui/layout/t2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/e30;->c:Landroidx/compose/ui/layout/h1;

    .line 7
    iget v3, p0, Landroidx/compose/material3/e30;->d:I

    .line 9
    iget v4, p0, Landroidx/compose/material3/e30;->e:I

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/e30;->f:Ljava/lang/Integer;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/e30;->g:Ljava/lang/Integer;

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/ui/layout/t2$a;

    .line 18
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/d30$e;->f(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;IILjava/lang/Integer;Ljava/lang/Integer;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
