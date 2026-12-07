.class public final synthetic Landroidx/compose/foundation/lazy/layout/c1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/layout/t1;

.field public final synthetic b:Landroidx/compose/foundation/lazy/layout/p0;

.field public final synthetic c:Landroidx/compose/ui/layout/m3;

.field public final synthetic d:Landroidx/compose/foundation/lazy/layout/h3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/t1;Landroidx/compose/foundation/lazy/layout/p0;Landroidx/compose/ui/layout/m3;Landroidx/compose/foundation/lazy/layout/h3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/c1;->a:Landroidx/compose/foundation/lazy/layout/t1;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/c1;->b:Landroidx/compose/foundation/lazy/layout/p0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/layout/c1;->c:Landroidx/compose/ui/layout/m3;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/lazy/layout/c1;->d:Landroidx/compose/foundation/lazy/layout/h3;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/c1;->a:Landroidx/compose/foundation/lazy/layout/t1;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/c1;->b:Landroidx/compose/foundation/lazy/layout/p0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/c1;->c:Landroidx/compose/ui/layout/m3;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/c1;->d:Landroidx/compose/foundation/lazy/layout/h3;

    .line 9
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/lazy/layout/e1;->e(Landroidx/compose/foundation/lazy/layout/t1;Landroidx/compose/foundation/lazy/layout/p0;Landroidx/compose/ui/layout/m3;Landroidx/compose/foundation/lazy/layout/h3;Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
