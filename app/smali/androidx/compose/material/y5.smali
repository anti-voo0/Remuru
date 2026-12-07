.class public final synthetic Landroidx/compose/material/y5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/foundation/interaction/j;

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:Landroidx/compose/foundation/l1;

.field public final synthetic g:Landroidx/compose/material/n5;

.field public final synthetic h:Lkotlin/jvm/functions/Function2;

.field public final synthetic i:Lkotlin/jvm/functions/Function3;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/n5;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/y5;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/y5;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material/y5;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material/y5;->d:Landroidx/compose/foundation/interaction/j;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/y5;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/y5;->f:Landroidx/compose/foundation/l1;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/y5;->g:Landroidx/compose/material/n5;

    .line 18
    iput-object p8, p0, Landroidx/compose/material/y5;->h:Lkotlin/jvm/functions/Function2;

    .line 20
    iput-object p9, p0, Landroidx/compose/material/y5;->i:Lkotlin/jvm/functions/Function3;

    .line 22
    iput p10, p0, Landroidx/compose/material/y5;->j:I

    .line 24
    iput p11, p0, Landroidx/compose/material/y5;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/y5;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/y5;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material/y5;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material/y5;->d:Landroidx/compose/foundation/interaction/j;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/y5;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/y5;->f:Landroidx/compose/foundation/l1;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/y5;->g:Landroidx/compose/material/n5;

    .line 15
    iget-object v7, p0, Landroidx/compose/material/y5;->h:Lkotlin/jvm/functions/Function2;

    .line 17
    iget-object v8, p0, Landroidx/compose/material/y5;->i:Lkotlin/jvm/functions/Function3;

    .line 19
    iget v9, p0, Landroidx/compose/material/y5;->j:I

    .line 21
    iget v10, p0, Landroidx/compose/material/y5;->k:I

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
    invoke-static/range {v0 .. v12}, Landroidx/compose/material/z5;->c(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/l1;Landroidx/compose/material/n5;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
