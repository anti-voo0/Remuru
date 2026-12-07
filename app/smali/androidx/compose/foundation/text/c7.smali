.class public final synthetic Landroidx/compose/foundation/text/c7;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/b5;

.field public final synthetic b:Landroidx/compose/foundation/text/m7;

.field public final synthetic c:Lkotlin/jvm/internal/Ref$BooleanRef;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/b5;Landroidx/compose/foundation/text/m7;Lkotlin/jvm/internal/Ref$BooleanRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/c7;->a:Landroidx/compose/foundation/text/b5;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/c7;->b:Landroidx/compose/foundation/text/m7;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/c7;->c:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/c7;->a:Landroidx/compose/foundation/text/b5;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/c7;->b:Landroidx/compose/foundation/text/m7;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/c7;->c:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 7
    check-cast p1, Landroidx/compose/foundation/text/selection/p4;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/text/m7;->g(Landroidx/compose/foundation/text/b5;Landroidx/compose/foundation/text/m7;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/foundation/text/selection/p4;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
