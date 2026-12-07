.class public final synthetic Landroidx/compose/foundation/lazy/grid/m0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/layout/g1;

.field public final synthetic b:J

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/g1;JII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/m0;->a:Landroidx/compose/foundation/lazy/layout/g1;

    .line 6
    iput-wide p2, p0, Landroidx/compose/foundation/lazy/grid/m0;->b:J

    .line 8
    iput p4, p0, Landroidx/compose/foundation/lazy/grid/m0;->c:I

    .line 10
    iput p5, p0, Landroidx/compose/foundation/lazy/grid/m0;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/m0;->a:Landroidx/compose/foundation/lazy/layout/g1;

    .line 3
    iget-wide v1, p0, Landroidx/compose/foundation/lazy/grid/m0;->b:J

    .line 5
    iget v3, p0, Landroidx/compose/foundation/lazy/grid/m0;->c:I

    .line 7
    iget v4, p0, Landroidx/compose/foundation/lazy/grid/m0;->d:I

    .line 9
    check-cast p1, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result v5

    .line 15
    check-cast p2, Ljava/lang/Integer;

    .line 17
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 20
    move-result v6

    .line 21
    move-object v7, p3

    .line 22
    check-cast v7, Lkotlin/jvm/functions/Function1;

    .line 24
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/lazy/grid/n0$a;->c(Landroidx/compose/foundation/lazy/layout/g1;JIIIILkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
