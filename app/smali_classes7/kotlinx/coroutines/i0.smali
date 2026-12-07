.class public final synthetic Lkotlinx/coroutines/i0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lkotlinx/coroutines/i0;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 6
    iput-boolean p2, p0, Lkotlinx/coroutines/i0;->b:Z

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/i0;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    iget-boolean v1, p0, Lkotlinx/coroutines/i0;->b:Z

    .line 5
    check-cast p1, Lkotlin/coroutines/CoroutineContext;

    .line 7
    check-cast p2, Lkotlin/coroutines/CoroutineContext$Element;

    .line 9
    invoke-static {v0, v1, p1, p2}, Lkotlinx/coroutines/k0;->a(Lkotlin/jvm/internal/Ref$ObjectRef;ZLkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext$Element;)Lkotlin/coroutines/CoroutineContext;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
