.class public final synthetic Landroidx/compose/runtime/retain/t;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/retain/t;->a:Lkotlin/jvm/functions/Function1;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/retain/t;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    new-instance v1, Landroidx/compose/runtime/retain/q;

    .line 5
    invoke-direct {v1, v0}, Landroidx/compose/runtime/retain/q;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 8
    return-object v1
.end method
