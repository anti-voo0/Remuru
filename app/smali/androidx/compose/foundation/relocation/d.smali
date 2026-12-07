.class final Landroidx/compose/foundation/relocation/d;
.super Ljava/lang/Object;
.source "BringIntoViewRequester.kt"

# interfaces
.implements Landroidx/compose/foundation/relocation/a;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBringIntoViewRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterImpl\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,161:1\n1107#2:162\n1085#2,2:163\n424#3,8:165\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterImpl\n*L\n99#1:162\n99#1:163,2\n102#1:165,8\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0096@\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001d\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\n0\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/foundation/relocation/d;",
        "Landroidx/compose/foundation/relocation/a;",
        "<init>",
        "()V",
        "Lo0/j;",
        "rect",
        "",
        "b",
        "(Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/runtime/collection/d;",
        "Landroidx/compose/foundation/relocation/h;",
        "a",
        "Landroidx/compose/runtime/collection/d;",
        "e",
        "()Landroidx/compose/runtime/collection/d;",
        "nodes",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBringIntoViewRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterImpl\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,161:1\n1107#2:162\n1085#2,2:163\n424#3,8:165\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequester.kt\nandroidx/compose/foundation/relocation/BringIntoViewRequesterImpl\n*L\n99#1:162\n99#1:163,2\n102#1:165,8\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/foundation/relocation/h;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 6
    const/16 v1, 0x10

    .line 8
    new-array v1, v1, [Landroidx/compose/foundation/relocation/h;

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/relocation/d;->a:Landroidx/compose/runtime/collection/d;

    .line 16
    return-void
.end method

.method public static c(Lo0/j;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method private static final d(Lo0/j;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method


# virtual methods
.method public b(Lo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .param p1    # Lo0/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo0/j;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/compose/foundation/relocation/d$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/compose/foundation/relocation/d$a;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/relocation/d$a;->g:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/relocation/d$a;->g:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/relocation/d$a;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/compose/foundation/relocation/d$a;-><init>(Landroidx/compose/foundation/relocation/d;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/compose/foundation/relocation/d$a;->e:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/relocation/d$a;->g:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget p1, v0, Landroidx/compose/foundation/relocation/d$a;->d:I

    .line 38
    iget v2, v0, Landroidx/compose/foundation/relocation/d$a;->c:I

    .line 40
    iget-object v4, v0, Landroidx/compose/foundation/relocation/d$a;->b:Ljava/lang/Object;

    .line 42
    check-cast v4, [Ljava/lang/Object;

    .line 44
    iget-object v5, v0, Landroidx/compose/foundation/relocation/d$a;->a:Ljava/lang/Object;

    .line 46
    check-cast v5, Lo0/j;

    .line 48
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    move-object p2, v5

    .line 52
    goto :goto_2

    .line 53
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 55
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 57
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p1

    .line 61
    :cond_2
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 64
    iget-object p2, p0, Landroidx/compose/foundation/relocation/d;->a:Landroidx/compose/runtime/collection/d;

    .line 66
    iget-object v2, p2, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 68
    invoke-virtual {p2}, Landroidx/compose/runtime/collection/d;->J()I

    .line 71
    move-result p2

    .line 72
    const/4 v4, 0x0

    .line 73
    move v7, p2

    .line 74
    move-object p2, p1

    .line 75
    move p1, v7

    .line 76
    move v7, v4

    .line 77
    move-object v4, v2

    .line 78
    move v2, v7

    .line 79
    :goto_1
    if-ge v2, p1, :cond_4

    .line 81
    aget-object v5, v4, v2

    .line 83
    check-cast v5, Landroidx/compose/foundation/relocation/h;

    .line 85
    new-instance v6, Landroidx/compose/foundation/relocation/c;

    .line 87
    invoke-direct {v6, p2}, Landroidx/compose/foundation/relocation/c;-><init>(Lo0/j;)V

    .line 90
    iput-object p2, v0, Landroidx/compose/foundation/relocation/d$a;->a:Ljava/lang/Object;

    .line 92
    iput-object v4, v0, Landroidx/compose/foundation/relocation/d$a;->b:Ljava/lang/Object;

    .line 94
    iput v2, v0, Landroidx/compose/foundation/relocation/d$a;->c:I

    .line 96
    iput p1, v0, Landroidx/compose/foundation/relocation/d$a;->d:I

    .line 98
    iput v3, v0, Landroidx/compose/foundation/relocation/d$a;->g:I

    .line 100
    invoke-static {v5, v6, v0}, Landroidx/compose/ui/relocation/b;->a(Landroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 103
    move-result-object v5

    .line 104
    if-ne v5, v1, :cond_3

    .line 106
    return-object v1

    .line 107
    :cond_3
    :goto_2
    add-int/2addr v2, v3

    .line 108
    goto :goto_1

    .line 109
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    return-object p1
.end method

.method public final e()Landroidx/compose/runtime/collection/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/foundation/relocation/h;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/relocation/d;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    return-object v0
.end method
