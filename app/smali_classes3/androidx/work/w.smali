.class public final synthetic Landroidx/work/w;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/concurrent/futures/d$c;


# instance fields
.field public final synthetic a:Lkotlin/coroutines/CoroutineContext;

.field public final synthetic b:Lkotlinx/coroutines/t0;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;


# direct methods
.method public synthetic constructor <init>(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/w;->a:Lkotlin/coroutines/CoroutineContext;

    .line 6
    iput-object p2, p0, Landroidx/work/w;->b:Lkotlinx/coroutines/t0;

    .line 8
    iput-object p3, p0, Landroidx/work/w;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    return-void
.end method


# virtual methods
.method public final a(Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/w;->a:Lkotlin/coroutines/CoroutineContext;

    .line 3
    iget-object v1, p0, Landroidx/work/w;->b:Lkotlinx/coroutines/t0;

    .line 5
    iget-object v2, p0, Landroidx/work/w;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    invoke-static {v0, v1, v2, p1}, Landroidx/work/a0;->b(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
