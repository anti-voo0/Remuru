.class public final synthetic Landroidx/compose/foundation/lazy/staggeredgrid/b1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/b1;->a:I

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/b1;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/b1;->a:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/b1;->b:I

    .line 5
    new-instance v2, Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 7
    invoke-direct {v2, v0, v1}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;-><init>(II)V

    .line 10
    return-object v2
.end method
