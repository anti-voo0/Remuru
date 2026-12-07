.class public final Landroidx/compose/foundation/gestures/j0;
.super Ljava/lang/Object;
.source "BringIntoViewRequestPriorityQueue.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBringIntoViewRequestPriorityQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,137:1\n1107#2:138\n1085#2,2:139\n516#3:141\n48#3:142\n472#3:143\n472#3:144\n448#3,8:145\n48#3:153\n472#3:154\n519#3:155\n44#3:156\n588#3:157\n472#3:158\n516#3:161\n13472#4,2:159\n51#5,4:162\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n*L\n43#1:138\n43#1:139,2\n48#1:141\n72#1:142\n73#1:143\n92#1:144\n108#1:145,8\n112#1:153\n113#1:154\n120#1:155\n122#1:156\n133#1:157\n133#1:158\n134#1:161\n133#1:159,2\n134#1:162,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0003\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ@\u0010\u0012\u001a\u00020\u00102#\u0010\u0011\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000c\u00a2\u0006\u000c\u0008\r\u0012\u0008\u0008\u000e\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u00100\u000bH\u0086\u0008\u0082\u0002\u0008\n\u0006\u0008\u0001\u0012\u0002\u0010\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0014\u0010\u0003J@\u0010\u0015\u001a\u00020\u00102#\u0010\u0011\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000c\u00a2\u0006\u000c\u0008\r\u0012\u0008\u0008\u000e\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u00040\u000bH\u0086\u0008\u0082\u0002\u0008\n\u0006\u0008\u0001\u0012\u0002\u0010\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\u00102\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u0011\u0010!\u001a\u00020\u001e8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010 \u00a8\u0006\""
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/j0;",
        "",
        "<init>",
        "()V",
        "",
        "h",
        "()Z",
        "Landroidx/compose/foundation/gestures/n0$a;",
        "request",
        "d",
        "(Landroidx/compose/foundation/gestures/n0$a;)Z",
        "Lkotlin/Function1;",
        "Lo0/j;",
        "Lkotlin/ParameterName;",
        "name",
        "bounds",
        "",
        "block",
        "f",
        "(Lkotlin/jvm/functions/Function1;)V",
        "i",
        "j",
        "",
        "cause",
        "c",
        "(Ljava/lang/Throwable;)V",
        "Landroidx/compose/runtime/collection/d;",
        "a",
        "Landroidx/compose/runtime/collection/d;",
        "requests",
        "",
        "g",
        "()I",
        "size",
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
        "SMAP\nBringIntoViewRequestPriorityQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,137:1\n1107#2:138\n1085#2,2:139\n516#3:141\n48#3:142\n472#3:143\n472#3:144\n448#3,8:145\n48#3:153\n472#3:154\n519#3:155\n44#3:156\n588#3:157\n472#3:158\n516#3:161\n13472#4,2:159\n51#5,4:162\n*S KotlinDebug\n*F\n+ 1 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n*L\n43#1:138\n43#1:139,2\n48#1:141\n72#1:142\n73#1:143\n92#1:144\n108#1:145,8\n112#1:153\n113#1:154\n120#1:155\n122#1:156\n133#1:157\n133#1:158\n134#1:161\n133#1:159,2\n134#1:162,4\n*E\n"
    }
.end annotation


# static fields
.field public static final b:I


# instance fields
.field private final a:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/foundation/gestures/n0$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/runtime/collection/d;->d:I

    .line 3
    sput v0, Landroidx/compose/foundation/gestures/j0;->b:I

    .line 5
    return-void
.end method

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
    new-array v1, v1, [Landroidx/compose/foundation/gestures/n0$a;

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 14
    iput-object v0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 16
    return-void
.end method

.method public static synthetic a(Landroidx/compose/foundation/gestures/j0;Landroidx/compose/foundation/gestures/n0$a;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/j0;->e(Landroidx/compose/foundation/gestures/j0;Landroidx/compose/foundation/gestures/n0$a;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/foundation/gestures/j0;)Landroidx/compose/runtime/collection/d;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    return-object p0
.end method

.method private static final e(Landroidx/compose/foundation/gestures/j0;Landroidx/compose/foundation/gestures/n0$a;Ljava/lang/Throwable;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/collection/d;->remove(Ljava/lang/Object;)Z

    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p0
.end method


# virtual methods
.method public final c(Ljava/lang/Throwable;)V
    .locals 6
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 6
    move-result v1

    .line 7
    new-array v2, v1, [Lkotlinx/coroutines/n;

    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    if-ge v4, v1, :cond_0

    .line 13
    iget-object v5, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 15
    aget-object v5, v5, v4

    .line 17
    check-cast v5, Landroidx/compose/foundation/gestures/n0$a;

    .line 19
    invoke-virtual {v5}, Landroidx/compose/foundation/gestures/n0$a;->a()Lkotlinx/coroutines/n;

    .line 22
    move-result-object v5

    .line 23
    aput-object v5, v2, v4

    .line 25
    add-int/lit8 v4, v4, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v0, v3

    .line 29
    :goto_1
    if-ge v0, v1, :cond_1

    .line 31
    aget-object v4, v2, v0

    .line 33
    invoke-interface {v4, p1}, Lkotlinx/coroutines/n;->i(Ljava/lang/Throwable;)Z

    .line 36
    add-int/lit8 v0, v0, 0x1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    iget-object p1, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 41
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 44
    move-result p1

    .line 45
    if-nez p1, :cond_2

    .line 47
    const/4 v3, 0x1

    .line 48
    :cond_2
    if-nez v3, :cond_3

    .line 50
    const-string p1, "uncancelled requests present"

    .line 52
    invoke-static {p1}, Landroidx/compose/foundation/internal/g;->i(Ljava/lang/String;)V

    .line 55
    :cond_3
    return-void
.end method

.method public final d(Landroidx/compose/foundation/gestures/n0$a;)Z
    .locals 8
    .param p1    # Landroidx/compose/foundation/gestures/n0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/n0$a;->b()Lkotlin/jvm/functions/Function0;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lo0/j;

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 14
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/n0$a;->a()Lkotlinx/coroutines/n;

    .line 17
    move-result-object p1

    .line 18
    sget-object v0, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 20
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    invoke-interface {p1, v0}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 25
    return v1

    .line 26
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/n0$a;->a()Lkotlinx/coroutines/n;

    .line 29
    move-result-object v2

    .line 30
    new-instance v3, Landroidx/compose/foundation/gestures/h0;

    .line 32
    invoke-direct {v3, p0, p1}, Landroidx/compose/foundation/gestures/h0;-><init>(Landroidx/compose/foundation/gestures/j0;Landroidx/compose/foundation/gestures/n0$a;)V

    .line 35
    invoke-interface {v2, v3}, Lkotlinx/coroutines/n;->Y(Lkotlin/jvm/functions/Function1;)V

    .line 38
    iget-object v2, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 40
    invoke-virtual {v2}, Landroidx/compose/runtime/collection/d;->J()I

    .line 43
    move-result v2

    .line 44
    invoke-static {v1, v2}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->j()I

    .line 51
    move-result v3

    .line 52
    invoke-virtual {v2}, Lkotlin/ranges/IntProgression;->l()I

    .line 55
    move-result v2

    .line 56
    const/4 v4, 0x1

    .line 57
    if-gt v3, v2, :cond_4

    .line 59
    :goto_0
    iget-object v5, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 61
    iget-object v5, v5, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 63
    aget-object v5, v5, v2

    .line 65
    check-cast v5, Landroidx/compose/foundation/gestures/n0$a;

    .line 67
    invoke-virtual {v5}, Landroidx/compose/foundation/gestures/n0$a;->b()Lkotlin/jvm/functions/Function0;

    .line 70
    move-result-object v5

    .line 71
    invoke-interface {v5}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 74
    move-result-object v5

    .line 75
    check-cast v5, Lo0/j;

    .line 77
    if-nez v5, :cond_1

    .line 79
    goto :goto_2

    .line 80
    :cond_1
    invoke-virtual {v0, v5}, Lo0/j;->K(Lo0/j;)Lo0/j;

    .line 83
    move-result-object v6

    .line 84
    invoke-virtual {v6, v0}, Lo0/j;->equals(Ljava/lang/Object;)Z

    .line 87
    move-result v7

    .line 88
    if-eqz v7, :cond_2

    .line 90
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 92
    add-int/2addr v2, v4

    .line 93
    invoke-virtual {v0, v2, p1}, Landroidx/compose/runtime/collection/d;->add(ILjava/lang/Object;)V

    .line 96
    return v4

    .line 97
    :cond_2
    invoke-virtual {v6, v5}, Lo0/j;->equals(Ljava/lang/Object;)Z

    .line 100
    move-result v5

    .line 101
    if-nez v5, :cond_3

    .line 103
    new-instance v5, Ljava/util/concurrent/CancellationException;

    .line 105
    const-string v6, "bringIntoView call interrupted by a newer, non-overlapping call"

    .line 107
    invoke-direct {v5, v6}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 110
    iget-object v6, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 112
    invoke-virtual {v6}, Landroidx/compose/runtime/collection/d;->J()I

    .line 115
    move-result v6

    .line 116
    sub-int/2addr v6, v4

    .line 117
    if-gt v6, v2, :cond_3

    .line 119
    :goto_1
    iget-object v7, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 121
    iget-object v7, v7, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 123
    aget-object v7, v7, v2

    .line 125
    check-cast v7, Landroidx/compose/foundation/gestures/n0$a;

    .line 127
    invoke-virtual {v7}, Landroidx/compose/foundation/gestures/n0$a;->a()Lkotlinx/coroutines/n;

    .line 130
    move-result-object v7

    .line 131
    invoke-interface {v7, v5}, Lkotlinx/coroutines/n;->i(Ljava/lang/Throwable;)Z

    .line 134
    if-eq v6, v2, :cond_3

    .line 136
    add-int/lit8 v6, v6, 0x1

    .line 138
    goto :goto_1

    .line 139
    :cond_3
    :goto_2
    if-eq v2, v3, :cond_4

    .line 141
    add-int/lit8 v2, v2, -0x1

    .line 143
    goto :goto_0

    .line 144
    :cond_4
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 146
    invoke-virtual {v0, v1, p1}, Landroidx/compose/runtime/collection/d;->add(ILjava/lang/Object;)V

    .line 149
    return v4
.end method

.method public final f(Lkotlin/jvm/functions/Function1;)V
    .locals 3
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/j;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 9
    iget-object v0, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 11
    array-length v2, v0

    .line 12
    if-ge v1, v2, :cond_0

    .line 14
    :goto_0
    if-ltz v1, :cond_0

    .line 16
    aget-object v2, v0, v1

    .line 18
    check-cast v2, Landroidx/compose/foundation/gestures/n0$a;

    .line 20
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/n0$a;->b()Lkotlin/jvm/functions/Function0;

    .line 23
    move-result-object v2

    .line 24
    invoke-interface {v2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 27
    move-result-object v2

    .line 28
    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    add-int/lit8 v1, v1, -0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-void
.end method

.method public final g()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public final i()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 7
    move-result v0

    .line 8
    invoke-static {v1, v0}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lkotlin/ranges/IntProgression;->j()I

    .line 15
    move-result v1

    .line 16
    invoke-virtual {v0}, Lkotlin/ranges/IntProgression;->l()I

    .line 19
    move-result v0

    .line 20
    if-gt v1, v0, :cond_0

    .line 22
    :goto_0
    iget-object v2, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 24
    iget-object v2, v2, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 26
    aget-object v2, v2, v1

    .line 28
    check-cast v2, Landroidx/compose/foundation/gestures/n0$a;

    .line 30
    invoke-virtual {v2}, Landroidx/compose/foundation/gestures/n0$a;->a()Lkotlinx/coroutines/n;

    .line 33
    move-result-object v2

    .line 34
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    sget-object v4, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 38
    invoke-interface {v2, v3}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 41
    if-eq v1, v0, :cond_0

    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 48
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 51
    return-void
.end method

.method public final j(Lkotlin/jvm/functions/Function1;)V
    .locals 3
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/j;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->Q()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/compose/foundation/gestures/n0$a;

    .line 17
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/n0$a;->b()Lkotlin/jvm/functions/Function0;

    .line 20
    move-result-object v0

    .line 21
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Ljava/lang/Boolean;

    .line 31
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 37
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j0;->a:Landroidx/compose/runtime/collection/d;

    .line 39
    const/4 v1, 0x1

    .line 40
    invoke-static {v0, v1}, Landroidx/compose/foundation/gestures/i0;->a(Landroidx/compose/runtime/collection/d;I)Ljava/lang/Object;

    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroidx/compose/foundation/gestures/n0$a;

    .line 46
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/n0$a;->a()Lkotlinx/coroutines/n;

    .line 49
    move-result-object v0

    .line 50
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    sget-object v2, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 54
    invoke-interface {v0, v1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 57
    goto :goto_0

    .line 58
    :cond_0
    return-void
.end method
