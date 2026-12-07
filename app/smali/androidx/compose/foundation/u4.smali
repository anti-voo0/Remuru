.class public final synthetic Landroidx/compose/foundation/u4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/y4;

.field public final synthetic b:Landroidx/compose/foundation/v4;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/y4;Landroidx/compose/foundation/v4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/u4;->a:Landroidx/compose/foundation/y4;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/u4;->b:Landroidx/compose/foundation/v4;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/u4;->a:Landroidx/compose/foundation/y4;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/u4;->b:Landroidx/compose/foundation/v4;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/v4;->ic(Landroidx/compose/foundation/y4;Landroidx/compose/foundation/v4;)I

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
