.class public final synthetic Landroidx/compose/material/pl;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/pl;->a:Lkotlin/jvm/functions/Function1;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/pl;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    check-cast p1, Landroidx/compose/material/z7;

    .line 5
    check-cast p2, Landroidx/compose/material/z7;

    .line 7
    invoke-static {v0, p1, p2}, Landroidx/compose/material/rl;->g(Lkotlin/jvm/functions/Function1;Landroidx/compose/material/z7;Landroidx/compose/material/z7;)Landroidx/compose/material/lq;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
