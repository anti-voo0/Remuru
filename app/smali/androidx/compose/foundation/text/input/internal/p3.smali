.class public final synthetic Landroidx/compose/foundation/text/input/internal/p3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Landroidx/compose/foundation/text/input/internal/i3;


# direct methods
.method public synthetic constructor <init>(IILandroidx/compose/foundation/text/input/internal/i3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/text/input/internal/p3;->a:I

    .line 6
    iput p2, p0, Landroidx/compose/foundation/text/input/internal/p3;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/p3;->c:Landroidx/compose/foundation/text/input/internal/i3;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/text/input/internal/p3;->a:I

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/input/internal/p3;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/p3;->c:Landroidx/compose/foundation/text/input/internal/i3;

    .line 7
    check-cast p1, Landroidx/compose/foundation/text/input/k;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/text/input/internal/q3;->a(IILandroidx/compose/foundation/text/input/internal/i3;Landroidx/compose/foundation/text/input/k;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
