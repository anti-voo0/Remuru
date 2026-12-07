.class public final Landroidx/paging/i1;
.super Landroidx/paging/w3;
.source "LegacyPagingSource.jvmAndAndroid.kt"

# interfaces
.implements Landroidx/paging/v;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/i1$c;,
        Landroidx/paging/i1$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/w3<",
        "TKey;TValue;>;",
        "Landroidx/paging/v;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLegacyPagingSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyPagingSource.jvmAndAndroid.kt\nandroidx/paging/LegacyPagingSource\n+ 2 PagingState.kt\nandroidx/paging/PagingState\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n257#2,8:143\n1#3:151\n*S KotlinDebug\n*F\n+ 1 LegacyPagingSource.jvmAndAndroid.kt\nandroidx/paging/LegacyPagingSource\n*L\n122#1:143,8\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 %*\u0008\u0008\u0000\u0010\u0002*\u00020\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u0005:\u0001\u001eB#\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000eH\u0017\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J*\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00152\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000cH\u0096@\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J%\u0010\u001a\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0018H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00088\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u0014\u0010\'\u001a\u00020$8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008%\u0010&\u00a8\u0006("
    }
    d2 = {
        "Landroidx/paging/i1;",
        "",
        "Key",
        "Value",
        "Landroidx/paging/w3;",
        "Landroidx/paging/v;",
        "Lkotlin/coroutines/CoroutineContext;",
        "fetchContext",
        "Landroidx/paging/d0;",
        "dataSource",
        "<init>",
        "(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d0;)V",
        "Landroidx/paging/w3$a;",
        "params",
        "",
        "p",
        "(Landroidx/paging/w3$a;)I",
        "pageSize",
        "",
        "a",
        "(I)V",
        "Landroidx/paging/w3$b;",
        "j",
        "(Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/paging/y3;",
        "state",
        "g",
        "(Landroidx/paging/y3;)Ljava/lang/Object;",
        "b",
        "Lkotlin/coroutines/CoroutineContext;",
        "c",
        "Landroidx/paging/d0;",
        "o",
        "()Landroidx/paging/d0;",
        "d",
        "I",
        "",
        "e",
        "()Z",
        "jumpingSupported",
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
        "SMAP\nLegacyPagingSource.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyPagingSource.jvmAndAndroid.kt\nandroidx/paging/LegacyPagingSource\n+ 2 PagingState.kt\nandroidx/paging/PagingState\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n257#2,8:143\n1#3:151\n*S KotlinDebug\n*F\n+ 1 LegacyPagingSource.jvmAndAndroid.kt\nandroidx/paging/LegacyPagingSource\n*L\n122#1:143,8\n*E\n"
    }
.end annotation


# static fields
.field private static final e:Landroidx/paging/i1$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:I = -0x80000000


# instance fields
.field private final b:Lkotlin/coroutines/CoroutineContext;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/paging/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/d0<",
            "TKey;TValue;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/i1$c;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/paging/i1;->e:Landroidx/paging/i1$c;

    .line 8
    return-void
.end method

.method public constructor <init>(Lkotlin/coroutines/CoroutineContext;Landroidx/paging/d0;)V
    .locals 1
    .param p1    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/CoroutineContext;",
            "Landroidx/paging/d0<",
            "TKey;TValue;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "fetchContext"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "dataSource"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Landroidx/paging/w3;-><init>()V

    .line 14
    iput-object p1, p0, Landroidx/paging/i1;->b:Lkotlin/coroutines/CoroutineContext;

    .line 16
    iput-object p2, p0, Landroidx/paging/i1;->c:Landroidx/paging/d0;

    .line 18
    const/high16 p1, -0x80000000

    .line 20
    iput p1, p0, Landroidx/paging/i1;->d:I

    .line 22
    new-instance p1, Landroidx/paging/i1$a;

    .line 24
    invoke-direct {p1, p0}, Landroidx/paging/i1$a;-><init>(Landroidx/paging/i1;)V

    .line 27
    invoke-virtual {p2, p1}, Landroidx/paging/d0;->f(Landroidx/paging/d0$d;)V

    .line 30
    new-instance p1, Landroidx/paging/h1;

    .line 32
    invoke-direct {p1, p0}, Landroidx/paging/h1;-><init>(Landroidx/paging/i1;)V

    .line 35
    invoke-virtual {p0, p1}, Landroidx/paging/w3;->k(Lkotlin/jvm/functions/Function0;)V

    .line 38
    return-void
.end method

.method public static synthetic m(Landroidx/paging/i1;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/paging/i1;->n(Landroidx/paging/i1;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/paging/i1;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/i1;->c:Landroidx/paging/d0;

    .line 3
    new-instance v1, Landroidx/paging/i1$b;

    .line 5
    invoke-direct {v1, p0}, Landroidx/paging/i1$b;-><init>(Landroidx/paging/i1;)V

    .line 8
    invoke-virtual {v0, v1}, Landroidx/paging/d0;->x(Landroidx/paging/d0$d;)V

    .line 11
    iget-object p0, p0, Landroidx/paging/i1;->c:Landroidx/paging/d0;

    .line 13
    invoke-virtual {p0}, Landroidx/paging/d0;->k()V

    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object p0
.end method

.method private final p(Landroidx/paging/w3$a;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/w3$a<",
            "TKey;>;)I"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/paging/w3$a$d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/paging/w3$a$d;

    .line 8
    invoke-virtual {v0}, Landroidx/paging/w3$a;->b()I

    .line 11
    move-result v1

    .line 12
    rem-int/lit8 v1, v1, 0x3

    .line 14
    if-nez v1, :cond_0

    .line 16
    invoke-virtual {v0}, Landroidx/paging/w3$a;->b()I

    .line 19
    move-result p1

    .line 20
    div-int/lit8 p1, p1, 0x3

    .line 22
    return p1

    .line 23
    :cond_0
    invoke-virtual {p1}, Landroidx/paging/w3$a;->b()I

    .line 26
    move-result p1

    .line 27
    return p1
.end method


# virtual methods
.method public a(I)V
    .locals 2
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/paging/i1;->d:I

    .line 3
    const/high16 v1, -0x80000000

    .line 5
    if-eq v0, v1, :cond_1

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 12
    const-string v0, "Page size is already set to "

    .line 14
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    iget v0, p0, Landroidx/paging/i1;->d:I

    .line 19
    const/16 v1, 0x2e

    .line 21
    invoke-static {p1, v0, v1}, Landroidx/collection/j0;->a(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 24
    move-result-object p1

    .line 25
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 30
    move-result-object p1

    .line 31
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    throw v0

    .line 35
    :cond_1
    :goto_0
    iput p1, p0, Landroidx/paging/i1;->d:I

    .line 37
    return-void
.end method

.method public e()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/i1;->c:Landroidx/paging/d0;

    .line 3
    invoke-virtual {v0}, Landroidx/paging/d0;->j()Landroidx/paging/d0$e;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Landroidx/paging/d0$e;->POSITIONAL:Landroidx/paging/d0$e;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public g(Landroidx/paging/y3;)Ljava/lang/Object;
    .locals 5
    .param p1    # Landroidx/paging/y3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/y3<",
            "TKey;TValue;>;)TKey;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "state"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/paging/i1;->c:Landroidx/paging/d0;

    .line 8
    invoke-virtual {v0}, Landroidx/paging/d0;->j()Landroidx/paging/d0$e;

    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Landroidx/paging/i1$d;->a:[I

    .line 14
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 17
    move-result v0

    .line 18
    aget v0, v1, v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-eq v0, v1, :cond_1

    .line 23
    const/4 v1, 0x2

    .line 24
    if-eq v0, v1, :cond_5

    .line 26
    const/4 v1, 0x3

    .line 27
    if-ne v0, v1, :cond_0

    .line 29
    invoke-virtual {p1}, Landroidx/paging/y3;->g()Ljava/lang/Integer;

    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_5

    .line 35
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 38
    move-result v0

    .line 39
    invoke-virtual {p1, v0}, Landroidx/paging/y3;->d(I)Ljava/lang/Object;

    .line 42
    move-result-object p1

    .line 43
    if-eqz p1, :cond_5

    .line 45
    iget-object v0, p0, Landroidx/paging/i1;->c:Landroidx/paging/d0;

    .line 47
    invoke-virtual {v0, p1}, Landroidx/paging/d0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 54
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 57
    throw p1

    .line 58
    :cond_1
    invoke-virtual {p1}, Landroidx/paging/y3;->g()Ljava/lang/Integer;

    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_5

    .line 64
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 67
    move-result v0

    .line 68
    invoke-static {p1}, Landroidx/paging/y3;->a(Landroidx/paging/y3;)I

    .line 71
    move-result v1

    .line 72
    sub-int v1, v0, v1

    .line 74
    const/4 v2, 0x0

    .line 75
    move v3, v2

    .line 76
    :goto_0
    invoke-virtual {p1}, Landroidx/paging/y3;->i()Ljava/util/List;

    .line 79
    move-result-object v4

    .line 80
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 83
    move-result v4

    .line 84
    if-ge v3, v4, :cond_2

    .line 86
    invoke-virtual {p1}, Landroidx/paging/y3;->i()Ljava/util/List;

    .line 89
    move-result-object v4

    .line 90
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    move-result-object v4

    .line 94
    check-cast v4, Landroidx/paging/w3$b$c;

    .line 96
    invoke-virtual {v4}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 99
    move-result-object v4

    .line 100
    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 103
    move-result v4

    .line 104
    if-le v1, v4, :cond_2

    .line 106
    invoke-virtual {p1}, Landroidx/paging/y3;->i()Ljava/util/List;

    .line 109
    move-result-object v4

    .line 110
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 113
    move-result-object v4

    .line 114
    check-cast v4, Landroidx/paging/w3$b$c;

    .line 116
    invoke-virtual {v4}, Landroidx/paging/w3$b$c;->o()Ljava/util/List;

    .line 119
    move-result-object v4

    .line 120
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 123
    move-result v4

    .line 124
    sub-int/2addr v1, v4

    .line 125
    add-int/lit8 v3, v3, 0x1

    .line 127
    goto :goto_0

    .line 128
    :cond_2
    invoke-virtual {p1, v0}, Landroidx/paging/y3;->e(I)Landroidx/paging/w3$b$c;

    .line 131
    move-result-object p1

    .line 132
    if-eqz p1, :cond_3

    .line 134
    invoke-virtual {p1}, Landroidx/paging/w3$b$c;->w()Ljava/lang/Object;

    .line 137
    move-result-object p1

    .line 138
    if-nez p1, :cond_4

    .line 140
    :cond_3
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    move-result-object p1

    .line 144
    :cond_4
    check-cast p1, Ljava/lang/Integer;

    .line 146
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 149
    move-result p1

    .line 150
    add-int/2addr p1, v1

    .line 151
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    move-result-object p1

    .line 155
    return-object p1

    .line 156
    :cond_5
    const/4 p1, 0x0

    .line 157
    return-object p1
.end method

.method public j(Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p1    # Landroidx/paging/w3$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/w3$a<",
            "TKey;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/w3$b<",
            "TKey;TValue;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/paging/w3$a$d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 7
    :goto_0
    move-object v2, v0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    instance-of v0, p1, Landroidx/paging/w3$a$a;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    sget-object v0, Landroidx/paging/r1;->APPEND:Landroidx/paging/r1;

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    instance-of v0, p1, Landroidx/paging/w3$a$c;

    .line 18
    if-eqz v0, :cond_3

    .line 20
    sget-object v0, Landroidx/paging/r1;->PREPEND:Landroidx/paging/r1;

    .line 22
    goto :goto_0

    .line 23
    :goto_1
    iget v0, p0, Landroidx/paging/i1;->d:I

    .line 25
    const/high16 v1, -0x80000000

    .line 27
    if-ne v0, v1, :cond_2

    .line 29
    const-string v0, "WARNING: pageSize on the LegacyPagingSource is not set.\nWhen using legacy DataSource / DataSourceFactory with Paging3, page size\nshould\'ve been set by the paging library but it is not set yet.\n\nIf you are seeing this message in tests where you are testing DataSource\nin isolation (without a Pager), it is expected and page size will be estimated\nbased on parameters.\n\nIf you are seeing this message despite using a Pager, please file a bug:\nhttps://issuetracker.google.com/issues/new?component=413106"

    .line 31
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 33
    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 36
    invoke-direct {p0, p1}, Landroidx/paging/i1;->p(Landroidx/paging/w3$a;)I

    .line 39
    move-result v0

    .line 40
    iput v0, p0, Landroidx/paging/i1;->d:I

    .line 42
    :cond_2
    new-instance v1, Landroidx/paging/d0$f;

    .line 44
    invoke-virtual {p1}, Landroidx/paging/w3$a;->a()Ljava/lang/Object;

    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {p1}, Landroidx/paging/w3$a;->b()I

    .line 51
    move-result v4

    .line 52
    invoke-virtual {p1}, Landroidx/paging/w3$a;->c()Z

    .line 55
    move-result v5

    .line 56
    iget v6, p0, Landroidx/paging/i1;->d:I

    .line 58
    invoke-direct/range {v1 .. v6}, Landroidx/paging/d0$f;-><init>(Landroidx/paging/r1;Ljava/lang/Object;IZI)V

    .line 61
    iget-object v0, p0, Landroidx/paging/i1;->b:Lkotlin/coroutines/CoroutineContext;

    .line 63
    new-instance v2, Landroidx/paging/i1$e;

    .line 65
    const/4 v3, 0x0

    .line 66
    invoke-direct {v2, p0, v1, p1, v3}, Landroidx/paging/i1$e;-><init>(Landroidx/paging/i1;Landroidx/paging/d0$f;Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)V

    .line 69
    invoke-static {v0, v2, p2}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 72
    move-result-object p1

    .line 73
    return-object p1

    .line 74
    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 76
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 79
    throw p1
.end method

.method public final o()Landroidx/paging/d0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/d0<",
            "TKey;TValue;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/paging/i1;->c:Landroidx/paging/d0;

    .line 3
    return-object v0
.end method
