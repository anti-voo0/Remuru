.class public final synthetic Landroidx/compose/foundation/text/p4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/text/v4;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/text/v4;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/p4;->a:Landroidx/compose/ui/text/v4;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/text/p4;->b:I

    .line 8
    iput p3, p0, Landroidx/compose/foundation/text/p4;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/p4;->a:Landroidx/compose/ui/text/v4;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/p4;->b:I

    .line 5
    iget v2, p0, Landroidx/compose/foundation/text/p4;->c:I

    .line 7
    move-object v3, p1

    .line 8
    check-cast v3, Landroidx/compose/ui/g0;

    .line 10
    move-object v4, p2

    .line 11
    check-cast v4, Landroidx/compose/runtime/h0;

    .line 13
    check-cast p3, Ljava/lang/Integer;

    .line 15
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 18
    move-result v5

    .line 19
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/text/q4;->a(Landroidx/compose/ui/text/v4;IILandroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
