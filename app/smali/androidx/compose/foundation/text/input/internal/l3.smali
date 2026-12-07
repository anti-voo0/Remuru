.class public final synthetic Landroidx/compose/foundation/text/input/internal/l3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/util/List;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/l3;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/l3;->b:Ljava/util/List;

    .line 8
    iput p3, p0, Landroidx/compose/foundation/text/input/internal/l3;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/l3;->a:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/l3;->b:Ljava/util/List;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/text/input/internal/l3;->c:I

    .line 7
    check-cast p1, Landroidx/compose/foundation/text/input/k;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/text/input/internal/q3;->c(Ljava/lang/String;Ljava/util/List;ILandroidx/compose/foundation/text/input/k;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
