.class public final synthetic Landroidx/compose/foundation/text/input/internal/f7;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Landroidx/compose/foundation/text/input/internal/h7;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Landroidx/compose/foundation/text/input/internal/h7;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/f7;->a:Ljava/util/List;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/f7;->b:Landroidx/compose/foundation/text/input/internal/h7;

    .line 8
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/f7;->a:Ljava/util/List;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/f7;->b:Landroidx/compose/foundation/text/input/internal/h7;

    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 7
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 10
    move-result p2

    .line 11
    check-cast p3, Ljava/lang/Integer;

    .line 13
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 16
    move-result p3

    .line 17
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/h7;->b(Ljava/util/List;Landroidx/compose/foundation/text/input/internal/h7;Ljava/lang/Object;II)Lkotlin/Unit;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method
