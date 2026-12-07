.class public final synthetic Landroidx/compose/material/wa;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/node/h2;

.field public final synthetic b:Landroidx/compose/material/uq;

.field public final synthetic c:I

.field public final synthetic d:Landroidx/compose/runtime/c5;

.field public final synthetic e:Landroidx/compose/runtime/c5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/node/h2;Landroidx/compose/material/uq;ILandroidx/compose/runtime/c5;Landroidx/compose/runtime/c5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/wa;->a:Landroidx/compose/ui/node/h2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/wa;->b:Landroidx/compose/material/uq;

    .line 8
    iput p3, p0, Landroidx/compose/material/wa;->c:I

    .line 10
    iput-object p4, p0, Landroidx/compose/material/wa;->d:Landroidx/compose/runtime/c5;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/wa;->e:Landroidx/compose/runtime/c5;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/wa;->a:Landroidx/compose/ui/node/h2;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/wa;->b:Landroidx/compose/material/uq;

    .line 5
    iget v2, p0, Landroidx/compose/material/wa;->c:I

    .line 7
    iget-object v3, p0, Landroidx/compose/material/wa;->d:Landroidx/compose/runtime/c5;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/wa;->e:Landroidx/compose/runtime/c5;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/ui/layout/j0;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/material/cb;->e(Landroidx/compose/ui/node/h2;Landroidx/compose/material/uq;ILandroidx/compose/runtime/c5;Landroidx/compose/runtime/c5;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
