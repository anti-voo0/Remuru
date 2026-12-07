.class public final synthetic Landroidx/compose/foundation/text/o0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlinx/coroutines/flow/h0;


# direct methods
.method public synthetic constructor <init>(ZLkotlinx/coroutines/flow/h0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/foundation/text/o0;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/o0;->b:Lkotlinx/coroutines/flow/h0;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/o0;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/o0;->b:Lkotlinx/coroutines/flow/h0;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/b1;->m(ZLkotlinx/coroutines/flow/h0;)Lkotlin/Unit;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
