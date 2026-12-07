.class public final synthetic Landroidx/compose/foundation/lazy/d0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/d9;

.field public final synthetic b:Landroidx/compose/foundation/lazy/o1;

.field public final synthetic c:Landroidx/compose/foundation/lazy/j;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/d9;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/lazy/j;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/d0;->a:Landroidx/compose/runtime/d9;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/d0;->b:Landroidx/compose/foundation/lazy/o1;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/d0;->c:Landroidx/compose/foundation/lazy/j;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/d0;->a:Landroidx/compose/runtime/d9;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/d0;->b:Landroidx/compose/foundation/lazy/o1;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/d0;->c:Landroidx/compose/foundation/lazy/j;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/lazy/e0;->b(Landroidx/compose/runtime/d9;Landroidx/compose/foundation/lazy/o1;Landroidx/compose/foundation/lazy/j;)Landroidx/compose/foundation/lazy/b0;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
