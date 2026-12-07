.class public final synthetic Landroidx/compose/foundation/lazy/p1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function1;

.field public final synthetic b:I

.field public final synthetic c:Landroidx/compose/foundation/lazy/p0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;ILandroidx/compose/foundation/lazy/p0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/p1;->a:Lkotlin/jvm/functions/Function1;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/p1;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/p1;->c:Landroidx/compose/foundation/lazy/p0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/p1;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/p1;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/p1;->c:Landroidx/compose/foundation/lazy/p0;

    .line 7
    check-cast p1, Landroidx/compose/foundation/lazy/layout/t1$c;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/lazy/o1$e;->c(Lkotlin/jvm/functions/Function1;ILandroidx/compose/foundation/lazy/p0;Landroidx/compose/foundation/lazy/layout/t1$c;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
