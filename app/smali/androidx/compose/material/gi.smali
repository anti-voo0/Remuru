.class public final synthetic Landroidx/compose/material/gi;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/foundation/interaction/j;

.field public final synthetic d:Landroidx/compose/material/zn;

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;


# direct methods
.method public synthetic constructor <init>(ZZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/zn;Landroidx/compose/ui/graphics/j5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/gi;->a:Z

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/gi;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material/gi;->c:Landroidx/compose/foundation/interaction/j;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/gi;->d:Landroidx/compose/material/zn;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/gi;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/gi;->a:Z

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material/gi;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material/gi;->c:Landroidx/compose/foundation/interaction/j;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/gi;->d:Landroidx/compose/material/zn;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/gi;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    move-result v6

    .line 20
    invoke-static/range {v0 .. v6}, Landroidx/compose/material/ii$a;->b(ZZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/zn;Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
