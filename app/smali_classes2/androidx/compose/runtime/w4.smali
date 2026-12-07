.class public final synthetic Landroidx/compose/runtime/w4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/z4;

.field public final synthetic b:Lkotlinx/coroutines/channels/m0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/z4;Lkotlinx/coroutines/channels/m0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/w4;->a:Landroidx/compose/runtime/z4;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/w4;->b:Lkotlinx/coroutines/channels/m0;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/w4;->a:Landroidx/compose/runtime/z4;

    .line 3
    iget-object v1, p0, Landroidx/compose/runtime/w4;->b:Lkotlinx/coroutines/channels/m0;

    .line 5
    invoke-virtual {v0, v1, p1}, Landroidx/compose/runtime/z4;->h(Lkotlinx/coroutines/channels/m0;Ljava/lang/Object;)V

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p1
.end method
