.class public final synthetic Landroidx/compose/foundation/text/selection/d1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/selection/u0;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/selection/u0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/d1;->a:Landroidx/compose/foundation/text/selection/u0;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/text/selection/d1;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/d1;->a:Landroidx/compose/foundation/text/selection/u0;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/selection/d1;->b:I

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/f1;->a(Landroidx/compose/foundation/text/selection/u0;I)I

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
