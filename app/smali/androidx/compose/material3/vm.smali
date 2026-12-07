.class public final synthetic Landroidx/compose/material3/vm;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/layout/f9;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:Landroidx/compose/ui/g0;

.field public final synthetic f:Z

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:Z

.field public final synthetic i:Landroidx/compose/material3/nm;

.field public final synthetic j:Landroidx/compose/foundation/interaction/j;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/nm;Landroidx/compose/foundation/interaction/j;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/vm;->a:Landroidx/compose/foundation/layout/f9;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/vm;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/vm;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/vm;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/vm;->e:Landroidx/compose/ui/g0;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material3/vm;->f:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/vm;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput-boolean p8, p0, Landroidx/compose/material3/vm;->h:Z

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/vm;->i:Landroidx/compose/material3/nm;

    .line 22
    iput-object p10, p0, Landroidx/compose/material3/vm;->j:Landroidx/compose/foundation/interaction/j;

    .line 24
    iput p11, p0, Landroidx/compose/material3/vm;->k:I

    .line 26
    iput p12, p0, Landroidx/compose/material3/vm;->l:I

    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/vm;->a:Landroidx/compose/foundation/layout/f9;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/vm;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/vm;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/vm;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/vm;->e:Landroidx/compose/ui/g0;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material3/vm;->f:Z

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/vm;->g:Lkotlin/jvm/functions/Function2;

    .line 15
    iget-boolean v7, p0, Landroidx/compose/material3/vm;->h:Z

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/vm;->i:Landroidx/compose/material3/nm;

    .line 19
    iget-object v9, p0, Landroidx/compose/material3/vm;->j:Landroidx/compose/foundation/interaction/j;

    .line 21
    iget v10, p0, Landroidx/compose/material3/vm;->k:I

    .line 23
    iget v11, p0, Landroidx/compose/material3/vm;->l:I

    .line 25
    move-object v12, p1

    .line 26
    check-cast v12, Landroidx/compose/runtime/h0;

    .line 28
    move-object/from16 p1, p2

    .line 30
    check-cast p1, Ljava/lang/Integer;

    .line 32
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 35
    move-result v13

    .line 36
    invoke-static/range {v0 .. v13}, Landroidx/compose/material3/an;->c(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/nm;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method
