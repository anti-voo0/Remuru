.class public final synthetic Landroidx/compose/runtime/s4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function5;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/c4;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/c4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/s4;->a:Landroidx/compose/runtime/c4;

    .line 6
    return-void
.end method


# virtual methods
.method public final v(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/s4;->a:Landroidx/compose/runtime/c4;

    .line 3
    move-object v4, p4

    .line 4
    check-cast v4, Landroidx/compose/runtime/h0;

    .line 6
    check-cast p5, Ljava/lang/Integer;

    .line 8
    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    .line 11
    move-result v5

    .line 12
    move-object v1, p1

    .line 13
    move-object v2, p2

    .line 14
    move-object v3, p3

    .line 15
    invoke-static/range {v0 .. v5}, Landroidx/compose/runtime/t4;->l(Landroidx/compose/runtime/c4;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
