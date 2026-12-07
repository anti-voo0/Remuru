.class public final synthetic Landroidx/compose/material3/g00;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/ct;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/material3/jy;

.field public final synthetic e:Landroidx/compose/foundation/interaction/j;

.field public final synthetic f:Landroidx/compose/foundation/interaction/j;

.field public final synthetic g:Lkotlin/jvm/functions/Function3;

.field public final synthetic h:Lkotlin/jvm/functions/Function3;

.field public final synthetic i:Lkotlin/jvm/functions/Function3;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/ct;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/g00;->a:Landroidx/compose/material3/ct;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/g00;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/g00;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/g00;->d:Landroidx/compose/material3/jy;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/g00;->e:Landroidx/compose/foundation/interaction/j;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/g00;->f:Landroidx/compose/foundation/interaction/j;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/g00;->g:Lkotlin/jvm/functions/Function3;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/g00;->h:Lkotlin/jvm/functions/Function3;

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/g00;->i:Lkotlin/jvm/functions/Function3;

    .line 22
    iput p10, p0, Landroidx/compose/material3/g00;->j:I

    .line 24
    iput p11, p0, Landroidx/compose/material3/g00;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/g00;->a:Landroidx/compose/material3/ct;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/g00;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/g00;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/g00;->d:Landroidx/compose/material3/jy;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/g00;->e:Landroidx/compose/foundation/interaction/j;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/g00;->f:Landroidx/compose/foundation/interaction/j;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/g00;->g:Lkotlin/jvm/functions/Function3;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/g00;->h:Lkotlin/jvm/functions/Function3;

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/g00;->i:Lkotlin/jvm/functions/Function3;

    .line 19
    iget v9, p0, Landroidx/compose/material3/g00;->j:I

    .line 21
    iget v10, p0, Landroidx/compose/material3/g00;->k:I

    .line 23
    move-object v11, p1

    .line 24
    check-cast v11, Landroidx/compose/runtime/h0;

    .line 26
    check-cast p2, Ljava/lang/Integer;

    .line 28
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 31
    move-result v12

    .line 32
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/i00;->g(Landroidx/compose/material3/ct;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
