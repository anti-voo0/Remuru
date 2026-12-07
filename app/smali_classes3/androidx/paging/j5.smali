.class public final Landroidx/paging/j5;
.super Ljava/lang/Object;
.source "FlowExt.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T1:",
        "Ljava/lang/Object;",
        "T2:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/UnbatchedFlowCombiner\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,208:1\n116#2,8:209\n125#2,2:221\n12637#3,2:217\n19652#3,2:219\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/paging/UnbatchedFlowCombiner\n*L\n179#1:209,8\n179#1:221,2\n180#1:217,2\n183#1:219,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u0007\u0008\u0000\u0018\u0000*\u0004\u0008\u0000\u0010\u0001*\u0004\u0008\u0001\u0010\u00022\u00020\u0003Bd\u0012[\u0010\r\u001aW\u0008\u0001\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0013\u0012\u00118\u0001\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0008\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\"\u0010\u0013\u001a\u00020\u000c2\u0006\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0086@\u00a2\u0006\u0004\u0008\u0013\u0010\u0014Ri\u0010\r\u001aW\u0008\u0001\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0007\u0012\u0013\u0012\u00118\u0001\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\u0008\u0012\u0013\u0012\u00110\t\u00a2\u0006\u000c\u0008\u0005\u0012\u0008\u0008\u0006\u0012\u0004\u0008\u0008(\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0015R\u001a\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR \u0010!\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u00160\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#\u00a8\u0006%"
    }
    d2 = {
        "Landroidx/paging/j5;",
        "T1",
        "T2",
        "",
        "Lkotlin/Function4;",
        "Lkotlin/ParameterName;",
        "name",
        "t1",
        "t2",
        "Landroidx/paging/s;",
        "updateFrom",
        "Lkotlin/coroutines/Continuation;",
        "",
        "send",
        "<init>",
        "(Lkotlin/jvm/functions/Function4;)V",
        "",
        "index",
        "value",
        "a",
        "(ILjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function4;",
        "Lkotlinx/coroutines/x;",
        "b",
        "Lkotlinx/coroutines/x;",
        "initialDispatched",
        "Lkotlinx/coroutines/sync/a;",
        "c",
        "Lkotlinx/coroutines/sync/a;",
        "lock",
        "",
        "d",
        "[Lkotlinx/coroutines/x;",
        "valueReceived",
        "e",
        "[Ljava/lang/Object;",
        "values",
        "paging-common"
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
        "SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/UnbatchedFlowCombiner\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,208:1\n116#2,8:209\n125#2,2:221\n12637#3,2:217\n19652#3,2:219\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/paging/UnbatchedFlowCombiner\n*L\n179#1:209,8\n179#1:221,2\n180#1:217,2\n183#1:219,2\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lkotlin/jvm/functions/Function4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function4<",
            "TT1;TT2;",
            "Landroidx/paging/s;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlinx/coroutines/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/x<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lkotlinx/coroutines/sync/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:[Lkotlinx/coroutines/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lkotlinx/coroutines/x<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:[Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function4;)V
    .locals 6
    .param p1    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function4<",
            "-TT1;-TT2;-",
            "Landroidx/paging/s;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "send"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/paging/j5;->a:Lkotlin/jvm/functions/Function4;

    .line 11
    const/4 p1, 0x0

    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-static {p1, v0, p1}, Lkotlinx/coroutines/z;->c(Lkotlinx/coroutines/m2;ILjava/lang/Object;)Lkotlinx/coroutines/x;

    .line 16
    move-result-object v1

    .line 17
    iput-object v1, p0, Landroidx/paging/j5;->b:Lkotlinx/coroutines/x;

    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {v1, v0, p1}, Lkotlinx/coroutines/sync/g;->b(ZILjava/lang/Object;)Lkotlinx/coroutines/sync/a;

    .line 23
    move-result-object v2

    .line 24
    iput-object v2, p0, Landroidx/paging/j5;->c:Lkotlinx/coroutines/sync/a;

    .line 26
    const/4 v2, 0x2

    .line 27
    new-array v3, v2, [Lkotlinx/coroutines/x;

    .line 29
    move v4, v1

    .line 30
    :goto_0
    if-ge v4, v2, :cond_0

    .line 32
    invoke-static {p1, v0, p1}, Lkotlinx/coroutines/z;->c(Lkotlinx/coroutines/m2;ILjava/lang/Object;)Lkotlinx/coroutines/x;

    .line 35
    move-result-object v5

    .line 36
    aput-object v5, v3, v4

    .line 38
    add-int/lit8 v4, v4, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iput-object v3, p0, Landroidx/paging/j5;->d:[Lkotlinx/coroutines/x;

    .line 43
    new-array p1, v2, [Ljava/lang/Object;

    .line 45
    :goto_1
    if-ge v1, v2, :cond_1

    .line 47
    invoke-static {}, Landroidx/paging/n0;->a()Ljava/lang/Object;

    .line 50
    move-result-object v0

    .line 51
    aput-object v0, p1, v1

    .line 53
    add-int/lit8 v1, v1, 0x1

    .line 55
    goto :goto_1

    .line 56
    :cond_1
    iput-object p1, p0, Landroidx/paging/j5;->e:[Ljava/lang/Object;

    .line 58
    return-void
.end method


# virtual methods
.method public final a(ILjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/Object;",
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
    instance-of v0, p3, Landroidx/paging/j5$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/paging/j5$a;

    .line 8
    iget v1, v0, Landroidx/paging/j5$a;->f:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/j5$a;->f:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/j5$a;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/paging/j5$a;-><init>(Landroidx/paging/j5;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/paging/j5$a;->d:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/paging/j5$a;->f:I

    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    const/4 v6, 0x0

    .line 35
    if-eqz v2, :cond_4

    .line 37
    if-eq v2, v5, :cond_3

    .line 39
    if-eq v2, v4, :cond_2

    .line 41
    if-ne v2, v3, :cond_1

    .line 43
    iget-object p1, v0, Landroidx/paging/j5$a;->b:Ljava/lang/Object;

    .line 45
    check-cast p1, Lkotlinx/coroutines/sync/a;

    .line 47
    :try_start_0
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    goto/16 :goto_8

    .line 52
    :catchall_0
    move-exception p2

    .line 53
    goto/16 :goto_a

    .line 55
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 57
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 59
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 62
    throw p1

    .line 63
    :cond_2
    iget p1, v0, Landroidx/paging/j5$a;->a:I

    .line 65
    iget-object p2, v0, Landroidx/paging/j5$a;->c:Ljava/lang/Object;

    .line 67
    check-cast p2, Lkotlinx/coroutines/sync/a;

    .line 69
    iget-object v2, v0, Landroidx/paging/j5$a;->b:Ljava/lang/Object;

    .line 71
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 74
    goto :goto_2

    .line 75
    :cond_3
    iget p1, v0, Landroidx/paging/j5$a;->a:I

    .line 77
    iget-object p2, v0, Landroidx/paging/j5$a;->b:Ljava/lang/Object;

    .line 79
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 82
    goto :goto_1

    .line 83
    :cond_4
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 86
    iget-object p3, p0, Landroidx/paging/j5;->d:[Lkotlinx/coroutines/x;

    .line 88
    aget-object p3, p3, p1

    .line 90
    invoke-interface {p3}, Lkotlinx/coroutines/m2;->o()Z

    .line 93
    move-result p3

    .line 94
    if-eqz p3, :cond_5

    .line 96
    iget-object p3, p0, Landroidx/paging/j5;->b:Lkotlinx/coroutines/x;

    .line 98
    iput-object p2, v0, Landroidx/paging/j5$a;->b:Ljava/lang/Object;

    .line 100
    iput p1, v0, Landroidx/paging/j5$a;->a:I

    .line 102
    iput v5, v0, Landroidx/paging/j5$a;->f:I

    .line 104
    invoke-interface {p3, v0}, Lkotlinx/coroutines/z0;->f(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 107
    move-result-object p3

    .line 108
    if-ne p3, v1, :cond_6

    .line 110
    goto/16 :goto_7

    .line 112
    :cond_5
    iget-object p3, p0, Landroidx/paging/j5;->d:[Lkotlinx/coroutines/x;

    .line 114
    aget-object p3, p3, p1

    .line 116
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 118
    invoke-interface {p3, v2}, Lkotlinx/coroutines/x;->h(Ljava/lang/Object;)Z

    .line 121
    :cond_6
    :goto_1
    iget-object p3, p0, Landroidx/paging/j5;->c:Lkotlinx/coroutines/sync/a;

    .line 123
    iput-object p2, v0, Landroidx/paging/j5$a;->b:Ljava/lang/Object;

    .line 125
    iput-object p3, v0, Landroidx/paging/j5$a;->c:Ljava/lang/Object;

    .line 127
    iput p1, v0, Landroidx/paging/j5$a;->a:I

    .line 129
    iput v4, v0, Landroidx/paging/j5$a;->f:I

    .line 131
    invoke-interface {p3, v6, v0}, Lkotlinx/coroutines/sync/a;->h(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 134
    move-result-object v2

    .line 135
    if-ne v2, v1, :cond_7

    .line 137
    goto :goto_7

    .line 138
    :cond_7
    move-object v2, p2

    .line 139
    move-object p2, p3

    .line 140
    :goto_2
    :try_start_1
    iget-object p3, p0, Landroidx/paging/j5;->e:[Ljava/lang/Object;

    .line 142
    array-length v4, p3

    .line 143
    const/4 v7, 0x0

    .line 144
    move v8, v7

    .line 145
    :goto_3
    if-ge v8, v4, :cond_9

    .line 147
    aget-object v9, p3, v8

    .line 149
    invoke-static {}, Landroidx/paging/n0;->a()Ljava/lang/Object;

    .line 152
    move-result-object v10

    .line 153
    if-ne v9, v10, :cond_8

    .line 155
    move p3, v5

    .line 156
    goto :goto_4

    .line 157
    :cond_8
    add-int/lit8 v8, v8, 0x1

    .line 159
    goto :goto_3

    .line 160
    :catchall_1
    move-exception p1

    .line 161
    move-object v11, p2

    .line 162
    move-object p2, p1

    .line 163
    move-object p1, v11

    .line 164
    goto :goto_a

    .line 165
    :cond_9
    move p3, v7

    .line 166
    :goto_4
    iget-object v4, p0, Landroidx/paging/j5;->e:[Ljava/lang/Object;

    .line 168
    aput-object v2, v4, p1

    .line 170
    array-length v2, v4

    .line 171
    move v8, v7

    .line 172
    :goto_5
    if-ge v8, v2, :cond_b

    .line 174
    aget-object v9, v4, v8

    .line 176
    invoke-static {}, Landroidx/paging/n0;->a()Ljava/lang/Object;

    .line 179
    move-result-object v10

    .line 180
    if-ne v9, v10, :cond_a

    .line 182
    move-object p1, p2

    .line 183
    goto :goto_9

    .line 184
    :cond_a
    add-int/lit8 v8, v8, 0x1

    .line 186
    goto :goto_5

    .line 187
    :cond_b
    if-eqz p3, :cond_c

    .line 189
    sget-object p1, Landroidx/paging/s;->INITIAL:Landroidx/paging/s;

    .line 191
    goto :goto_6

    .line 192
    :cond_c
    if-nez p1, :cond_d

    .line 194
    sget-object p1, Landroidx/paging/s;->RECEIVER:Landroidx/paging/s;

    .line 196
    goto :goto_6

    .line 197
    :cond_d
    sget-object p1, Landroidx/paging/s;->OTHER:Landroidx/paging/s;

    .line 199
    :goto_6
    iget-object p3, p0, Landroidx/paging/j5;->a:Lkotlin/jvm/functions/Function4;

    .line 201
    iget-object v2, p0, Landroidx/paging/j5;->e:[Ljava/lang/Object;

    .line 203
    aget-object v4, v2, v7

    .line 205
    aget-object v2, v2, v5

    .line 207
    iput-object p2, v0, Landroidx/paging/j5$a;->b:Ljava/lang/Object;

    .line 209
    iput-object v6, v0, Landroidx/paging/j5$a;->c:Ljava/lang/Object;

    .line 211
    iput v3, v0, Landroidx/paging/j5$a;->f:I

    .line 213
    invoke-interface {p3, v4, v2, p1, v0}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 216
    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 217
    if-ne p1, v1, :cond_e

    .line 219
    :goto_7
    return-object v1

    .line 220
    :cond_e
    move-object p1, p2

    .line 221
    :goto_8
    :try_start_2
    iget-object p2, p0, Landroidx/paging/j5;->b:Lkotlinx/coroutines/x;

    .line 223
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 225
    invoke-interface {p2, p3}, Lkotlinx/coroutines/x;->h(Ljava/lang/Object;)Z

    .line 228
    :goto_9
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 230
    invoke-interface {p1, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 233
    return-object p2

    .line 234
    :goto_a
    invoke-interface {p1, v6}, Lkotlinx/coroutines/sync/a;->i(Ljava/lang/Object;)V

    .line 237
    throw p2
.end method
