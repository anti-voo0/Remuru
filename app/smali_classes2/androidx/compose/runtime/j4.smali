.class public final synthetic Landroidx/compose/runtime/j4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/c4;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/c4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/j4;->a:Landroidx/compose/runtime/c4;

    .line 6
    return-void
.end method


# virtual methods
.method public final H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/j4;->a:Landroidx/compose/runtime/c4;

    .line 3
    check-cast p3, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p4, Ljava/lang/Integer;

    .line 7
    invoke-virtual {p4}, Ljava/lang/Integer;->intValue()I

    .line 10
    move-result p4

    .line 11
    invoke-static {v0, p1, p2, p3, p4}, Landroidx/compose/runtime/t4;->m(Landroidx/compose/runtime/c4;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
