.class public final Landroidx/paging/compose/e;
.super Ljava/lang/Object;
.source "LazyPagingItems.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyPagingItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItemsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,211:1\n1128#2,6:212\n1128#2,6:218\n1128#2,6:224\n*S KotlinDebug\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItemsKt\n*L\n191#1:212,6\n193#1:218,6\n201#1:224,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a9\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0006\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\"\u0014\u0010\u000c\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "",
        "T",
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/paging/d3;",
        "Lkotlin/coroutines/CoroutineContext;",
        "context",
        "Landroidx/paging/compose/d;",
        "b",
        "(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;II)Landroidx/paging/compose/d;",
        "Landroidx/paging/o1$c;",
        "a",
        "Landroidx/paging/o1$c;",
        "IncompleteLoadState",
        "Landroidx/paging/q1;",
        "Landroidx/paging/q1;",
        "InitialLoadStates",
        "paging-compose"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLazyPagingItems.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItemsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,211:1\n1128#2,6:212\n1128#2,6:218\n1128#2,6:224\n*S KotlinDebug\n*F\n+ 1 LazyPagingItems.kt\nandroidx/paging/compose/LazyPagingItemsKt\n*L\n191#1:212,6\n193#1:218,6\n201#1:224,6\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/paging/o1$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/paging/q1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/o1$c;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v2, v1}, Landroidx/paging/o1;-><init>(ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    sput-object v0, Landroidx/paging/compose/e;->a:Landroidx/paging/o1$c;

    .line 10
    new-instance v1, Landroidx/paging/q1;

    .line 12
    sget-object v2, Landroidx/paging/o1$b;->b:Landroidx/paging/o1$b;

    .line 14
    invoke-direct {v1, v2, v0, v0}, Landroidx/paging/q1;-><init>(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;)V

    .line 17
    sput-object v1, Landroidx/paging/compose/e;->b:Landroidx/paging/q1;

    .line 19
    return-void
.end method

.method public static final synthetic a()Landroidx/paging/q1;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/paging/compose/e;->b:Landroidx/paging/q1;

    .line 3
    return-object v0
.end method

.method public static final b(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;II)Landroidx/paging/compose/d;
    .locals 2
    .param p0    # Lkotlinx/coroutines/flow/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/paging/d3<",
            "TT;>;>;",
            "Lkotlin/coroutines/CoroutineContext;",
            "Landroidx/compose/runtime/h0;",
            "II)",
            "Landroidx/paging/compose/d<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x1

    .line 3
    if-eqz p4, :cond_0

    .line 5
    sget-object p1, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 7
    :cond_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result p4

    .line 11
    if-eqz p4, :cond_1

    .line 13
    const-string p4, "androidx.paging.compose.collectAsLazyPagingItems (LazyPagingItems.kt:188)"

    .line 15
    const v0, 0x172138fe

    .line 18
    const/4 v1, -0x1

    .line 19
    invoke-static {v0, p3, v1, p4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 22
    :cond_1
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 25
    move-result p3

    .line 26
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 29
    move-result-object p4

    .line 30
    if-nez p3, :cond_2

    .line 32
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 34
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 37
    move-result-object p3

    .line 38
    if-ne p4, p3, :cond_3

    .line 40
    :cond_2
    new-instance p4, Landroidx/paging/compose/d;

    .line 42
    invoke-direct {p4, p0}, Landroidx/paging/compose/d;-><init>(Lkotlinx/coroutines/flow/i;)V

    .line 45
    invoke-interface {p2, p4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 48
    :cond_3
    check-cast p4, Landroidx/paging/compose/d;

    .line 50
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 53
    move-result p0

    .line 54
    invoke-interface {p2, p4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 57
    move-result p3

    .line 58
    or-int/2addr p0, p3

    .line 59
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 62
    move-result-object p3

    .line 63
    const/4 v0, 0x0

    .line 64
    if-nez p0, :cond_4

    .line 66
    sget-object p0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 68
    invoke-virtual {p0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 71
    move-result-object p0

    .line 72
    if-ne p3, p0, :cond_5

    .line 74
    :cond_4
    new-instance p3, Landroidx/paging/compose/e$a;

    .line 76
    invoke-direct {p3, p1, p4, v0}, Landroidx/paging/compose/e$a;-><init>(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/compose/d;Lkotlin/coroutines/Continuation;)V

    .line 79
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 82
    :cond_5
    check-cast p3, Lkotlin/jvm/functions/Function2;

    .line 84
    const/4 p0, 0x0

    .line 85
    invoke-static {p4, p3, p2, p0}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 88
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 91
    move-result p3

    .line 92
    invoke-interface {p2, p4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 95
    move-result v1

    .line 96
    or-int/2addr p3, v1

    .line 97
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 100
    move-result-object v1

    .line 101
    if-nez p3, :cond_6

    .line 103
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 105
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 108
    move-result-object p3

    .line 109
    if-ne v1, p3, :cond_7

    .line 111
    :cond_6
    new-instance v1, Landroidx/paging/compose/e$b;

    .line 113
    invoke-direct {v1, p1, p4, v0}, Landroidx/paging/compose/e$b;-><init>(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/compose/d;Lkotlin/coroutines/Continuation;)V

    .line 116
    invoke-interface {p2, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 119
    :cond_7
    check-cast v1, Lkotlin/jvm/functions/Function2;

    .line 121
    invoke-static {p4, v1, p2, p0}, Landroidx/compose/runtime/y1;->i(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 124
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 127
    move-result p0

    .line 128
    if-eqz p0, :cond_8

    .line 130
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 133
    :cond_8
    return-object p4
.end method
