.class public final synthetic Landroidx/compose/foundation/lazy/layout/p2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/saveable/w;

.field public final synthetic b:Landroidx/compose/runtime/saveable/n;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/saveable/w;Landroidx/compose/runtime/saveable/n;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/p2;->a:Landroidx/compose/runtime/saveable/w;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/p2;->b:Landroidx/compose/runtime/saveable/n;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/p2;->a:Landroidx/compose/runtime/saveable/w;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/p2;->b:Landroidx/compose/runtime/saveable/n;

    .line 5
    check-cast p1, Ljava/util/Map;

    .line 7
    new-instance v2, Landroidx/compose/foundation/lazy/layout/q2;

    .line 9
    invoke-direct {v2, v0, p1, v1}, Landroidx/compose/foundation/lazy/layout/q2;-><init>(Landroidx/compose/runtime/saveable/w;Ljava/util/Map;Landroidx/compose/runtime/saveable/n;)V

    .line 12
    return-object v2
.end method
