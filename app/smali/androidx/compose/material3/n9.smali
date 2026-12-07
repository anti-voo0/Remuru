.class public final synthetic Landroidx/compose/material3/n9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/ba;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/ba;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/n9;->a:Landroidx/compose/material3/ba;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/n9;->a:Landroidx/compose/material3/ba;

    .line 3
    check-cast p1, Ljava/lang/Long;

    .line 5
    invoke-interface {v0, p1}, Landroidx/compose/material3/ba;->g(Ljava/lang/Long;)V

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p1
.end method
