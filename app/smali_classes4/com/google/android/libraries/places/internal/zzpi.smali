.class public final Lcom/google/android/libraries/places/internal/zzpi;
.super Ljava/lang/Object;
.source "com.google.android.libraries.places:places@@5.0.0"


# instance fields
.field private final zza:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "context"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lcom/google/android/libraries/places/internal/zzpi;->zza:Landroid/content/Context;

    .line 11
    return-void
.end method


# virtual methods
.method public final zza(Landroid/net/Uri;Lcom/google/android/libraries/places/internal/zzpk;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p1    # Landroid/net/Uri;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/google/android/libraries/places/internal/zzpk;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlinx/coroutines/p;

    .line 3
    invoke-static {p3}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    move-result-object p3

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, p3, v1}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 11
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->j0()V

    .line 14
    iget-object p3, p0, Lcom/google/android/libraries/places/internal/zzpi;->zza:Landroid/content/Context;

    .line 16
    invoke-static {p3}, Lcom/bumptech/glide/b;->D(Landroid/content/Context;)Lcom/bumptech/glide/k;

    .line 19
    move-result-object p3

    .line 20
    invoke-virtual {p3}, Lcom/bumptech/glide/k;->l()Lcom/bumptech/glide/j;

    .line 23
    move-result-object p3

    .line 24
    invoke-virtual {p3, p1}, Lcom/bumptech/glide/j;->s1(Landroid/net/Uri;)Lcom/bumptech/glide/j;

    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Lcom/bumptech/glide/request/a;->r()Lcom/bumptech/glide/request/a;

    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Lcom/bumptech/glide/j;

    .line 34
    invoke-virtual {p1, p2}, Lcom/bumptech/glide/j;->k1(Lcom/bumptech/glide/request/target/p;)Lcom/bumptech/glide/request/target/p;

    .line 37
    move-result-object p1

    .line 38
    const-string p2, "into(...)"

    .line 40
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    check-cast p1, Lcom/google/android/libraries/places/internal/zzpk;

    .line 45
    invoke-virtual {v0}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 48
    move-result-object p1

    .line 49
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 51
    if-ne p1, p2, :cond_0

    .line 53
    return-object p1

    .line 54
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    return-object p1
.end method
