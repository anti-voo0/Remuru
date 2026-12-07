.class public final synthetic Landroidx/compose/material3/l3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Landroidx/compose/material3/sx;

.field public final synthetic e:Lkotlin/jvm/functions/Function0;

.field public final synthetic f:I

.field public final synthetic g:Ljava/util/List;

.field public final synthetic h:Ljava/util/List;

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;ILjava/util/List;Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;ILjava/util/List;Ljava/util/List;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/l3;->a:Ljava/util/List;

    .line 6
    iput p2, p0, Landroidx/compose/material3/l3;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/l3;->c:Ljava/util/List;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/l3;->d:Landroidx/compose/material3/sx;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/l3;->e:Lkotlin/jvm/functions/Function0;

    .line 14
    iput p6, p0, Landroidx/compose/material3/l3;->f:I

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/l3;->g:Ljava/util/List;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/l3;->h:Ljava/util/List;

    .line 20
    iput p9, p0, Landroidx/compose/material3/l3;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/l3;->a:Ljava/util/List;

    .line 3
    iget v1, p0, Landroidx/compose/material3/l3;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/l3;->c:Ljava/util/List;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/l3;->d:Landroidx/compose/material3/sx;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/l3;->e:Lkotlin/jvm/functions/Function0;

    .line 11
    iget v5, p0, Landroidx/compose/material3/l3;->f:I

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/l3;->g:Ljava/util/List;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/l3;->h:Ljava/util/List;

    .line 17
    iget v8, p0, Landroidx/compose/material3/l3;->i:I

    .line 19
    move-object v9, p1

    .line 20
    check-cast v9, Landroidx/compose/ui/layout/t2$a;

    .line 22
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/k3$b;->f(Ljava/util/List;ILjava/util/List;Landroidx/compose/material3/sx;Lkotlin/jvm/functions/Function0;ILjava/util/List;Ljava/util/List;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
