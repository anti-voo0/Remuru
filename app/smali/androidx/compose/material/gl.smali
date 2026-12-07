.class public final synthetic Landroidx/compose/material/gl;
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

.field public final synthetic g:Landroidx/compose/foundation/interaction/j;

.field public final synthetic h:Z

.field public final synthetic i:Lkotlin/jvm/functions/Function0;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/gl;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/gl;->b:Landroidx/compose/ui/graphics/j5;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material/gl;->c:J

    .line 10
    iput p5, p0, Landroidx/compose/material/gl;->d:F

    .line 12
    iput-object p6, p0, Landroidx/compose/material/gl;->e:Landroidx/compose/foundation/l1;

    .line 14
    iput p7, p0, Landroidx/compose/material/gl;->f:F

    .line 16
    iput-object p8, p0, Landroidx/compose/material/gl;->g:Landroidx/compose/foundation/interaction/j;

    .line 18
    iput-boolean p9, p0, Landroidx/compose/material/gl;->h:Z

    .line 20
    iput-object p10, p0, Landroidx/compose/material/gl;->i:Lkotlin/jvm/functions/Function0;

    .line 22
    iput-object p11, p0, Landroidx/compose/material/gl;->j:Lkotlin/jvm/functions/Function2;

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/gl;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/gl;->b:Landroidx/compose/ui/graphics/j5;

    .line 5
    iget-wide v2, p0, Landroidx/compose/material/gl;->c:J

    .line 7
    iget v4, p0, Landroidx/compose/material/gl;->d:F

    .line 9
    iget-object v5, p0, Landroidx/compose/material/gl;->e:Landroidx/compose/foundation/l1;

    .line 11
    iget v6, p0, Landroidx/compose/material/gl;->f:F

    .line 13
    iget-object v7, p0, Landroidx/compose/material/gl;->g:Landroidx/compose/foundation/interaction/j;

    .line 15
    iget-boolean v8, p0, Landroidx/compose/material/gl;->h:Z

    .line 17
    iget-object v9, p0, Landroidx/compose/material/gl;->i:Lkotlin/jvm/functions/Function0;

    .line 19
    iget-object v10, p0, Landroidx/compose/material/gl;->j:Lkotlin/jvm/functions/Function2;

    .line 21
    move-object v11, p1

    .line 22
    check-cast v11, Landroidx/compose/runtime/h0;

    .line 24
    check-cast p2, Ljava/lang/Integer;

    .line 26
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 29
    move-result v12

    .line 30
    invoke-static/range {v0 .. v12}, Landroidx/compose/material/il;->e(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JFLandroidx/compose/foundation/l1;FLandroidx/compose/foundation/interaction/j;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method
