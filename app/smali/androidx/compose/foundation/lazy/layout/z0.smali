.class public final synthetic Landroidx/compose/foundation/lazy/layout/z0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/layout/t1;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:Landroidx/compose/foundation/lazy/layout/f1;

.field public final synthetic d:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/t1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/layout/f1;Landroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/z0;->a:Landroidx/compose/foundation/lazy/layout/t1;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/z0;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/layout/z0;->c:Landroidx/compose/foundation/lazy/layout/f1;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/lazy/layout/z0;->d:Landroidx/compose/runtime/d9;

    .line 12
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/z0;->a:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/z0;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/z0;->c:Landroidx/compose/foundation/lazy/layout/f1;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/z0;->d:Landroidx/compose/runtime/d9;

    .line 9
    move-object v4, p1

    .line 10
    check-cast v4, Landroidx/compose/runtime/saveable/n;

    .line 12
    move-object v5, p2

    .line 13
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 15
    check-cast p3, Ljava/lang/Integer;

    .line 17
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 20
    move-result v6

    .line 21
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/lazy/layout/e1;->a(Landroidx/compose/foundation/lazy/layout/t1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/lazy/layout/f1;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/saveable/n;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method
