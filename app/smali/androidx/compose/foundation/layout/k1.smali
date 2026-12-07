.class public final synthetic Landroidx/compose/foundation/layout/k1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function4;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/k1;->a:Lkotlin/jvm/functions/Function4;

    .line 6
    return-void
.end method


# virtual methods
.method public final H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/k1;->a:Lkotlin/jvm/functions/Function4;

    .line 3
    check-cast p1, Ljava/lang/Integer;

    .line 5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    move-result p1

    .line 9
    check-cast p2, Landroidx/compose/foundation/layout/u4;

    .line 11
    check-cast p3, Landroidx/compose/runtime/h0;

    .line 13
    check-cast p4, Ljava/lang/Integer;

    .line 15
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 18
    move-result p4

    .line 19
    invoke-static {v0, p1, p2, p3, p4}, Landroidx/compose/foundation/layout/o1;->c(Lkotlin/jvm/functions/Function4;ILandroidx/compose/foundation/layout/u4;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
