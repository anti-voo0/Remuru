.class public final synthetic Landroidx/compose/runtime/m4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function6;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/c4;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/c4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/m4;->a:Landroidx/compose/runtime/c4;

    .line 6
    return-void
.end method


# virtual methods
.method public final K(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/m4;->a:Landroidx/compose/runtime/c4;

    .line 3
    move-object v5, p5

    .line 4
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 6
    check-cast p6, Ljava/lang/Integer;

    .line 8
    invoke-virtual {p6}, Ljava/lang/Integer;->intValue()I

    .line 11
    move-result v6

    .line 12
    move-object v1, p1

    .line 13
    move-object v2, p2

    .line 14
    move-object v3, p3

    .line 15
    move-object v4, p4

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/runtime/t4;->c(Landroidx/compose/runtime/c4;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
