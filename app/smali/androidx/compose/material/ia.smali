.class public final synthetic Landroidx/compose/material/ia;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/animation/core/y1;

.field public final synthetic b:Landroidx/compose/runtime/e5;

.field public final synthetic c:Landroidx/compose/foundation/m6;

.field public final synthetic d:Landroidx/compose/material/ka;

.field public final synthetic e:Landroidx/compose/ui/g0;

.field public final synthetic f:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/material/ka;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/ia;->a:Landroidx/compose/animation/core/y1;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/ia;->b:Landroidx/compose/runtime/e5;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/ia;->c:Landroidx/compose/foundation/m6;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/ia;->d:Landroidx/compose/material/ka;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/ia;->e:Landroidx/compose/ui/g0;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/ia;->f:Lkotlin/jvm/functions/Function3;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ia;->a:Landroidx/compose/animation/core/y1;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/ia;->b:Landroidx/compose/runtime/e5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/ia;->c:Landroidx/compose/foundation/m6;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/ia;->d:Landroidx/compose/material/ka;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/ia;->e:Landroidx/compose/ui/g0;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/ia;->f:Lkotlin/jvm/functions/Function3;

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/runtime/h0;

    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 21
    move-result v7

    .line 22
    invoke-static/range {v0 .. v7}, Landroidx/compose/material/ka;->b(Landroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/foundation/m6;Landroidx/compose/material/ka;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
