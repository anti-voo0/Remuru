.class public final Landroidx/paging/r2$d;
.super Ljava/lang/Object;
.source "PagedList.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/paging/r2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u008d\u0001\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u0014\"\u0008\u0008\u0001\u0010\u0004*\u00020\u0001\"\u0008\u0008\u0002\u0010\u0005*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0013\u001a\u0004\u0018\u00018\u0001H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0000\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u00a8\u0006\u001f"
    }
    d2 = {
        "Landroidx/paging/r2$d;",
        "",
        "<init>",
        "()V",
        "K",
        "T",
        "Landroidx/paging/w3;",
        "pagingSource",
        "Landroidx/paging/w3$b$c;",
        "initialPage",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "Lkotlinx/coroutines/m0;",
        "notifyDispatcher",
        "fetchDispatcher",
        "Landroidx/paging/r2$a;",
        "boundaryCallback",
        "Landroidx/paging/r2$e;",
        "config",
        "key",
        "Landroidx/paging/r2;",
        "a",
        "(Landroidx/paging/w3;Landroidx/paging/w3$b$c;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;Landroidx/paging/r2$a;Landroidx/paging/r2$e;Ljava/lang/Object;)Landroidx/paging/r2;",
        "",
        "currentSize",
        "snapshotSize",
        "Landroidx/paging/r2$c;",
        "callback",
        "",
        "b",
        "(IILandroidx/paging/r2$c;)V",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Landroidx/paging/w3;Landroidx/paging/w3$b$c;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;Landroidx/paging/r2$a;Landroidx/paging/r2$e;Ljava/lang/Object;)Landroidx/paging/r2;
    .locals 9
    .param p1    # Landroidx/paging/w3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/w3$b$c;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlinx/coroutines/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlinx/coroutines/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Landroidx/paging/r2$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/paging/r2$e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/paging/w3<",
            "TK;TT;>;",
            "Landroidx/paging/w3$b$c<",
            "TK;TT;>;",
            "Lkotlinx/coroutines/r0;",
            "Lkotlinx/coroutines/m0;",
            "Lkotlinx/coroutines/m0;",
            "Landroidx/paging/r2$a<",
            "TT;>;",
            "Landroidx/paging/r2$e;",
            "TK;)",
            "Landroidx/paging/r2<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v6, p7

    .line 3
    const-string v0, "pagingSource"

    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v0, "coroutineScope"

    .line 10
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string v0, "notifyDispatcher"

    .line 15
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    const-string v0, "fetchDispatcher"

    .line 20
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    const-string v0, "config"

    .line 25
    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    if-nez p2, :cond_0

    .line 30
    new-instance p2, Landroidx/paging/w3$a$d;

    .line 32
    iget v0, v6, Landroidx/paging/r2$e;->d:I

    .line 34
    iget-boolean v1, v6, Landroidx/paging/r2$e;->c:Z

    .line 36
    move-object/from16 v8, p8

    .line 38
    invoke-direct {p2, v8, v0, v1}, Landroidx/paging/w3$a$d;-><init>(Ljava/lang/Object;IZ)V

    .line 41
    new-instance v0, Landroidx/paging/r2$d$a;

    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-direct {v0, p1, p2, v1}, Landroidx/paging/r2$d$a;-><init>(Landroidx/paging/w3;Landroidx/paging/w3$a$d;Lkotlin/coroutines/Continuation;)V

    .line 47
    const/4 p2, 0x1

    .line 48
    invoke-static {v1, v0, p2, v1}, Lkotlinx/coroutines/i;->g(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Ljava/lang/Object;

    .line 51
    move-result-object p2

    .line 52
    check-cast p2, Landroidx/paging/w3$b$c;

    .line 54
    :goto_0
    move-object v7, p2

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    move-object/from16 v8, p8

    .line 58
    goto :goto_0

    .line 59
    :goto_1
    new-instance v0, Landroidx/paging/x;

    .line 61
    move-object v1, p1

    .line 62
    move-object v2, p3

    .line 63
    move-object v3, p4

    .line 64
    move-object v4, p5

    .line 65
    move-object v5, p6

    .line 66
    invoke-direct/range {v0 .. v8}, Landroidx/paging/x;-><init>(Landroidx/paging/w3;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;Landroidx/paging/r2$a;Landroidx/paging/r2$e;Landroidx/paging/w3$b$c;Ljava/lang/Object;)V

    .line 69
    return-object v0
.end method

.method public final b(IILandroidx/paging/r2$c;)V
    .locals 1
    .param p3    # Landroidx/paging/r2$c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "callback"

    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    if-ge p2, p1, :cond_1

    .line 9
    if-lez p2, :cond_0

    .line 11
    invoke-virtual {p3, v0, p2}, Landroidx/paging/r2$c;->a(II)V

    .line 14
    :cond_0
    sub-int/2addr p1, p2

    .line 15
    if-lez p1, :cond_3

    .line 17
    invoke-virtual {p3, p2, p1}, Landroidx/paging/r2$c;->b(II)V

    .line 20
    return-void

    .line 21
    :cond_1
    if-lez p1, :cond_2

    .line 23
    invoke-virtual {p3, v0, p1}, Landroidx/paging/r2$c;->a(II)V

    .line 26
    :cond_2
    sub-int/2addr p2, p1

    .line 27
    if-eqz p2, :cond_3

    .line 29
    invoke-virtual {p3, p1, p2}, Landroidx/paging/r2$c;->c(II)V

    .line 32
    :cond_3
    return-void
.end method
