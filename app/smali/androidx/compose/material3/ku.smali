.class public final synthetic Landroidx/compose/material3/ku;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/input/q;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/input/q;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/ku;->a:Landroidx/compose/foundation/text/input/q;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ku;->a:Landroidx/compose/foundation/text/input/q;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/input/q;->q()Ljava/lang/CharSequence;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
