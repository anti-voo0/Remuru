.class public final synthetic Landroidx/compose/foundation/lazy/layout/i0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/layout/f0;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/f0;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/i0;->a:Landroidx/compose/foundation/lazy/layout/f0;

    .line 6
    iput-wide p2, p0, Landroidx/compose/foundation/lazy/layout/i0;->b:J

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/i0;->a:Landroidx/compose/foundation/lazy/layout/f0;

    .line 3
    iget-wide v1, p0, Landroidx/compose/foundation/lazy/layout/i0;->b:J

    .line 5
    check-cast p1, Landroidx/compose/animation/core/c;

    .line 7
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/lazy/layout/f0$e;->j(Landroidx/compose/foundation/lazy/layout/f0;JLandroidx/compose/animation/core/c;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
