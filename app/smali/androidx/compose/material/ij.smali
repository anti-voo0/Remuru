.class public final synthetic Landroidx/compose/material/ij;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/layout/h0;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:F

.field public final synthetic d:Landroidx/compose/foundation/interaction/j;

.field public final synthetic e:Landroidx/compose/material/oi;

.field public final synthetic f:Z

.field public final synthetic g:F

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/h0;Landroidx/compose/ui/g0;FLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/oi;ZFI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/ij;->a:Landroidx/compose/foundation/layout/h0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/ij;->b:Landroidx/compose/ui/g0;

    .line 8
    iput p3, p0, Landroidx/compose/material/ij;->c:F

    .line 10
    iput-object p4, p0, Landroidx/compose/material/ij;->d:Landroidx/compose/foundation/interaction/j;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/ij;->e:Landroidx/compose/material/oi;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material/ij;->f:Z

    .line 16
    iput p7, p0, Landroidx/compose/material/ij;->g:F

    .line 18
    iput p8, p0, Landroidx/compose/material/ij;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ij;->a:Landroidx/compose/foundation/layout/h0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/ij;->b:Landroidx/compose/ui/g0;

    .line 5
    iget v2, p0, Landroidx/compose/material/ij;->c:F

    .line 7
    iget-object v3, p0, Landroidx/compose/material/ij;->d:Landroidx/compose/foundation/interaction/j;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/ij;->e:Landroidx/compose/material/oi;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material/ij;->f:Z

    .line 13
    iget v6, p0, Landroidx/compose/material/ij;->g:F

    .line 15
    iget v7, p0, Landroidx/compose/material/ij;->h:I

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
    invoke-static/range {v0 .. v9}, Landroidx/compose/material/oj;->b(Landroidx/compose/foundation/layout/h0;Landroidx/compose/ui/g0;FLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/oi;ZFILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
