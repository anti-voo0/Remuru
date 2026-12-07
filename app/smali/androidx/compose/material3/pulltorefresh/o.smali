.class public final synthetic Landroidx/compose/material3/pulltorefresh/o;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Landroidx/compose/material3/pulltorefresh/s;

.field public final synthetic e:Landroidx/compose/ui/e;

.field public final synthetic f:Lkotlin/jvm/functions/Function3;

.field public final synthetic g:Lkotlin/jvm/functions/Function3;

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/pulltorefresh/s;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/pulltorefresh/o;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/pulltorefresh/o;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/pulltorefresh/o;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/pulltorefresh/o;->d:Landroidx/compose/material3/pulltorefresh/s;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/pulltorefresh/o;->e:Landroidx/compose/ui/e;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/pulltorefresh/o;->f:Lkotlin/jvm/functions/Function3;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/pulltorefresh/o;->g:Lkotlin/jvm/functions/Function3;

    .line 18
    iput p8, p0, Landroidx/compose/material3/pulltorefresh/o;->h:I

    .line 20
    iput p9, p0, Landroidx/compose/material3/pulltorefresh/o;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/pulltorefresh/o;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/pulltorefresh/o;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/pulltorefresh/o;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/pulltorefresh/o;->d:Landroidx/compose/material3/pulltorefresh/s;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/pulltorefresh/o;->e:Landroidx/compose/ui/e;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/pulltorefresh/o;->f:Lkotlin/jvm/functions/Function3;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/pulltorefresh/o;->g:Lkotlin/jvm/functions/Function3;

    .line 15
    iget v7, p0, Landroidx/compose/material3/pulltorefresh/o;->h:I

    .line 17
    iget v8, p0, Landroidx/compose/material3/pulltorefresh/o;->i:I

    .line 19
    move-object v9, p1

    .line 20
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v10

    .line 28
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/pulltorefresh/q;->a(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/pulltorefresh/s;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
