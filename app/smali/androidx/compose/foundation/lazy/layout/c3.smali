.class public final synthetic Landroidx/compose/foundation/lazy/layout/c3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/compose/runtime/p7;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/layout/d3$a;

.field public final synthetic b:Landroidx/compose/foundation/lazy/layout/c;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/d3$a;Landroidx/compose/foundation/lazy/layout/c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/c3;->a:Landroidx/compose/foundation/lazy/layout/d3$a;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/c3;->b:Landroidx/compose/foundation/lazy/layout/c;

    .line 8
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/c3;->a:Landroidx/compose/foundation/lazy/layout/d3$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/c3;->b:Landroidx/compose/foundation/lazy/layout/c;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/lazy/layout/d3$a;->f(Landroidx/compose/foundation/lazy/layout/d3$a;Landroidx/compose/foundation/lazy/layout/c;)Z

    .line 8
    move-result v0

    .line 9
    return v0
.end method
