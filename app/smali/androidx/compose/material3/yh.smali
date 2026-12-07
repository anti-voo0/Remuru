.class public final synthetic Landroidx/compose/material3/yh;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/ui/graphics/j5;

.field public final synthetic e:Landroidx/compose/material3/jh;

.field public final synthetic f:Landroidx/compose/foundation/l1;

.field public final synthetic g:Landroidx/compose/foundation/interaction/j;

.field public final synthetic h:Lkotlin/jvm/functions/Function2;

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/yh;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/yh;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/yh;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/yh;->d:Landroidx/compose/ui/graphics/j5;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/yh;->e:Landroidx/compose/material3/jh;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/yh;->f:Landroidx/compose/foundation/l1;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/yh;->g:Landroidx/compose/foundation/interaction/j;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/yh;->h:Lkotlin/jvm/functions/Function2;

    .line 20
    iput p9, p0, Landroidx/compose/material3/yh;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/yh;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/yh;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/yh;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/yh;->d:Landroidx/compose/ui/graphics/j5;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/yh;->e:Landroidx/compose/material3/jh;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/yh;->f:Landroidx/compose/foundation/l1;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/yh;->g:Landroidx/compose/foundation/interaction/j;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/yh;->h:Lkotlin/jvm/functions/Function2;

    .line 17
    iget v8, p0, Landroidx/compose/material3/yh;->i:I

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
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/ei;->q(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/material3/jh;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
