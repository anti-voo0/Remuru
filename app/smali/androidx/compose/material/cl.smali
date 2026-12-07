.class public final synthetic Landroidx/compose/material/cl;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Landroidx/compose/ui/graphics/j5;

.field public final synthetic c:J

.field public final synthetic d:F

.field public final synthetic e:Landroidx/compose/foundation/l1;

.field public final synthetic f:F

.field public final synthetic g:Z

.field public final synthetic h:Landroidx/compose/foundation/interaction/j;

.field public final synthetic i:Z

.field public final synthetic j:Lkotlin/jvm/functions/Function0;

.field public final synthetic k:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/cl;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/cl;->b:Landroidx/compose/ui/graphics/j5;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material/cl;->c:J

    .line 10
    iput p5, p0, Landroidx/compose/material/cl;->d:F

    .line 12
    iput-object p6, p0, Landroidx/compose/material/cl;->e:Landroidx/compose/foundation/l1;

    .line 14
    iput p7, p0, Landroidx/compose/material/cl;->f:F

    .line 16
    iput-boolean p8, p0, Landroidx/compose/material/cl;->g:Z

    .line 18
    iput-object p9, p0, Landroidx/compose/material/cl;->h:Landroidx/compose/foundation/interaction/j;

    .line 20
    iput-boolean p10, p0, Landroidx/compose/material/cl;->i:Z

    .line 22
    iput-object p11, p0, Landroidx/compose/material/cl;->j:Lkotlin/jvm/functions/Function0;

    .line 24
    iput-object p12, p0, Landroidx/compose/material/cl;->k:Lkotlin/jvm/functions/Function2;

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/cl;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/cl;->b:Landroidx/compose/ui/graphics/j5;

    .line 5
    iget-wide v2, p0, Landroidx/compose/material/cl;->c:J

    .line 7
    iget v4, p0, Landroidx/compose/material/cl;->d:F

    .line 9
    iget-object v5, p0, Landroidx/compose/material/cl;->e:Landroidx/compose/foundation/l1;

    .line 11
    iget v6, p0, Landroidx/compose/material/cl;->f:F

    .line 13
    iget-boolean v7, p0, Landroidx/compose/material/cl;->g:Z

    .line 15
    iget-object v8, p0, Landroidx/compose/material/cl;->h:Landroidx/compose/foundation/interaction/j;

    .line 17
    iget-boolean v9, p0, Landroidx/compose/material/cl;->i:Z

    .line 19
    iget-object v10, p0, Landroidx/compose/material/cl;->j:Lkotlin/jvm/functions/Function0;

    .line 21
    iget-object v11, p0, Landroidx/compose/material/cl;->k:Lkotlin/jvm/functions/Function2;

    .line 23
    move-object v12, p1

    .line 24
    check-cast v12, Landroidx/compose/runtime/h0;

    .line 26
    move-object/from16 p1, p2

    .line 28
    check-cast p1, Ljava/lang/Integer;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 33
    move-result v13

    .line 34
    invoke-static/range {v0 .. v13}, Landroidx/compose/material/il;->g(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FZLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method
