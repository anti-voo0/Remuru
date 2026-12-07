.class public final synthetic Landroidx/compose/animation/core/w3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/animation/core/n3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/n3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/core/w3;->a:Landroidx/compose/animation/core/n3;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/w3;->a:Landroidx/compose/animation/core/n3;

    .line 3
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 5
    new-instance p1, Landroidx/compose/animation/core/y3$s;

    .line 7
    invoke-direct {p1, v0}, Landroidx/compose/animation/core/y3$s;-><init>(Landroidx/compose/animation/core/n3;)V

    .line 10
    return-object p1
.end method
