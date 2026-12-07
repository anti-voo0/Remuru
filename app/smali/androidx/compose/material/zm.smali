.class public final synthetic Landroidx/compose/material/zm;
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

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/zm;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/zm;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material/zm;->c:Landroidx/compose/foundation/interaction/j;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/zm;->d:Landroidx/compose/foundation/e4;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material/zm;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/material/zm;->f:Lkotlin/jvm/functions/Function0;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/zm;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput-object p8, p0, Landroidx/compose/material/zm;->h:Lkotlin/jvm/functions/Function2;

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/zm;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material/zm;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material/zm;->c:Landroidx/compose/foundation/interaction/j;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/zm;->d:Landroidx/compose/foundation/e4;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material/zm;->e:Z

    .line 11
    iget-object v5, p0, Landroidx/compose/material/zm;->f:Lkotlin/jvm/functions/Function0;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/zm;->g:Lkotlin/jvm/functions/Function2;

    .line 15
    iget-object v7, p0, Landroidx/compose/material/zm;->h:Lkotlin/jvm/functions/Function2;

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
    invoke-static/range {v0 .. v9}, Landroidx/compose/material/en;->d(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
