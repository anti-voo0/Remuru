.class public final synthetic Landroidx/compose/foundation/text/input/internal/d5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/input/internal/e5;

.field public final synthetic b:Lkotlin/jvm/internal/Ref$IntRef;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/input/internal/e5;Lkotlin/jvm/internal/Ref$IntRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/d5;->a:Landroidx/compose/foundation/text/input/internal/e5;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/d5;->b:Lkotlin/jvm/internal/Ref$IntRef;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/d5;->a:Landroidx/compose/foundation/text/input/internal/e5;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/d5;->b:Lkotlin/jvm/internal/Ref$IntRef;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/input/internal/e5$a;->j(Landroidx/compose/foundation/text/input/internal/e5;Lkotlin/jvm/internal/Ref$IntRef;)I

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
