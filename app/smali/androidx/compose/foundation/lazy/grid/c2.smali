.class public final synthetic Landroidx/compose/foundation/lazy/grid/c2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Landroidx/compose/foundation/lazy/grid/e1;


# direct methods
.method public synthetic constructor <init>(IILandroidx/compose/foundation/lazy/grid/e1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/c2;->a:I

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/grid/c2;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/grid/c2;->c:Landroidx/compose/foundation/lazy/grid/e1;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/c2;->a:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/c2;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/grid/c2;->c:Landroidx/compose/foundation/lazy/grid/e1;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/lazy/grid/f2;->c(IILandroidx/compose/foundation/lazy/grid/e1;)Landroidx/compose/foundation/lazy/grid/y1;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
