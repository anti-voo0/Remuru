.class public final synthetic Landroidx/compose/material/ej;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:F

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Landroidx/compose/material/oi;

.field public final synthetic e:F

.field public final synthetic f:Landroidx/compose/foundation/interaction/j;

.field public final synthetic g:Landroidx/compose/ui/g0;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(ZFLjava/util/List;Landroidx/compose/material/oi;FLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/g0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/ej;->a:Z

    .line 6
    iput p2, p0, Landroidx/compose/material/ej;->b:F

    .line 8
    iput-object p3, p0, Landroidx/compose/material/ej;->c:Ljava/util/List;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/ej;->d:Landroidx/compose/material/oi;

    .line 12
    iput p5, p0, Landroidx/compose/material/ej;->e:F

    .line 14
    iput-object p6, p0, Landroidx/compose/material/ej;->f:Landroidx/compose/foundation/interaction/j;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/ej;->g:Landroidx/compose/ui/g0;

    .line 18
    iput p8, p0, Landroidx/compose/material/ej;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/ej;->a:Z

    .line 3
    iget v1, p0, Landroidx/compose/material/ej;->b:F

    .line 5
    iget-object v2, p0, Landroidx/compose/material/ej;->c:Ljava/util/List;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/ej;->d:Landroidx/compose/material/oi;

    .line 9
    iget v4, p0, Landroidx/compose/material/ej;->e:F

    .line 11
    iget-object v5, p0, Landroidx/compose/material/ej;->f:Landroidx/compose/foundation/interaction/j;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/ej;->g:Landroidx/compose/ui/g0;

    .line 15
    iget v7, p0, Landroidx/compose/material/ej;->h:I

    .line 17
    move-object v8, p1

    .line 18
    check-cast v8, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v9

    .line 26
    invoke-static/range {v0 .. v9}, Landroidx/compose/material/oj;->k(ZFLjava/util/List;Landroidx/compose/material/oi;FLandroidx/compose/foundation/interaction/j;Landroidx/compose/ui/g0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
