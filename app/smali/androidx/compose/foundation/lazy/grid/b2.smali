.class public final synthetic Landroidx/compose/foundation/lazy/grid/b2;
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
    iput p1, p0, Landroidx/compose/foundation/lazy/grid/b2;->a:I

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/grid/b2;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/lazy/grid/b2;->a:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/b2;->b:I

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/lazy/grid/f2;->e(II)Landroidx/compose/foundation/lazy/grid/y1;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
