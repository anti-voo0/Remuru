.class public final synthetic Landroidx/compose/material3/d80;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/i80;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/i80;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/d80;->a:Landroidx/compose/material3/i80;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/d80;->a:Landroidx/compose/material3/i80;

    .line 3
    check-cast p1, Landroidx/compose/foundation/text/j5;

    .line 5
    invoke-static {v0, p1}, Landroidx/compose/material3/t70$g;->i(Landroidx/compose/material3/i80;Landroidx/compose/foundation/text/j5;)Lkotlin/Unit;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
