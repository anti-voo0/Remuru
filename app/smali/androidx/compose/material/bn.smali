.class public final synthetic Landroidx/compose/material/bn;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/foundation/interaction/j;

.field public final synthetic d:Landroidx/compose/foundation/e4;

.field public final synthetic e:Z

.field public final synthetic f:Lkotlin/jvm/functions/Function0;

.field public final synthetic g:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/bn;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/bn;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material/bn;->c:Landroidx/compose/foundation/interaction/j;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/bn;->d:Landroidx/compose/foundation/e4;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material/bn;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/material/bn;->f:Lkotlin/jvm/functions/Function0;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/bn;->g:Lkotlin/jvm/functions/Function3;

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/bn;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material/bn;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material/bn;->c:Landroidx/compose/foundation/interaction/j;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/bn;->d:Landroidx/compose/foundation/e4;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material/bn;->e:Z

    .line 11
    iget-object v5, p0, Landroidx/compose/material/bn;->f:Lkotlin/jvm/functions/Function0;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/bn;->g:Lkotlin/jvm/functions/Function3;

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 18
    check-cast p2, Ljava/lang/Integer;

    .line 20
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v8

    .line 24
    invoke-static/range {v0 .. v8}, Landroidx/compose/material/en;->c(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
