.class final Landroidx/room/coroutines/r$a;
.super Ljava/lang/Object;
.source "ConnectionPoolImpl.kt"

# interfaces
.implements Lu3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/room/coroutines/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$StatementWrapper\n*L\n1#1,624:1\n611#1,10:625\n611#1,10:635\n611#1,10:645\n611#1,10:655\n611#1,10:665\n611#1,10:675\n611#1,10:685\n611#1,10:695\n611#1,10:705\n611#1,10:715\n611#1,10:725\n611#1,10:735\n611#1,10:745\n611#1,10:755\n611#1,10:765\n611#1,10:775\n611#1,10:785\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$StatementWrapper\n*L\n568#1:625,10\n572#1:635,10\n576#1:645,10\n580#1:655,10\n584#1:665,10\n586#1:675,10\n588#1:685,10\n590#1:695,10\n592#1:705,10\n594#1:715,10\n596#1:725,10\n598#1:735,10\n600#1:745,10\n602#1:755,10\n604#1:765,10\n606#1:775,10\n608#1:785,10\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\u0011\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J$\u0010\u0008\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00052\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0006H\u0082\u0008\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010\"\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010)\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008)\u0010#J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010,\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010.\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008.\u0010/J\u000f\u00100\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u00080\u0010/J\u000f\u00101\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u00081\u0010/R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u00102R\u0014\u00104\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u0010\u000f\u00a8\u00065"
    }
    d2 = {
        "Landroidx/room/coroutines/r$a;",
        "Lu3/f;",
        "delegate",
        "<init>",
        "(Landroidx/room/coroutines/r;Lu3/f;)V",
        "R",
        "Lkotlin/Function0;",
        "block",
        "a",
        "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;",
        "",
        "index",
        "",
        "value",
        "",
        "J",
        "(I[B)V",
        "",
        "S",
        "(ID)V",
        "",
        "G",
        "(IJ)V",
        "",
        "X2",
        "(ILjava/lang/String;)V",
        "M",
        "(I)V",
        "getBlob",
        "(I)[B",
        "getDouble",
        "(I)D",
        "getLong",
        "(I)J",
        "r4",
        "(I)Ljava/lang/String;",
        "",
        "isNull",
        "(I)Z",
        "getColumnCount",
        "()I",
        "getColumnName",
        "A2",
        "(I)I",
        "y2",
        "()Z",
        "reset",
        "()V",
        "j0",
        "close",
        "Lu3/f;",
        "b",
        "threadId",
        "room-runtime"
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
        "SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$StatementWrapper\n*L\n1#1,624:1\n611#1,10:625\n611#1,10:635\n611#1,10:645\n611#1,10:655\n611#1,10:665\n611#1,10:675\n611#1,10:685\n611#1,10:695\n611#1,10:705\n611#1,10:715\n611#1,10:725\n611#1,10:735\n611#1,10:745\n611#1,10:755\n611#1,10:765\n611#1,10:775\n611#1,10:785\n*S KotlinDebug\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/PooledConnectionImpl$StatementWrapper\n*L\n568#1:625,10\n572#1:635,10\n576#1:645,10\n580#1:655,10\n584#1:665,10\n586#1:675,10\n588#1:685,10\n590#1:695,10\n592#1:705,10\n594#1:715,10\n596#1:725,10\n598#1:735,10\n600#1:745,10\n602#1:755,10\n604#1:765,10\n606#1:775,10\n608#1:785,10\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lu3/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:J

.field final synthetic c:Landroidx/room/coroutines/r;


# direct methods
.method public constructor <init>(Landroidx/room/coroutines/r;Lu3/f;)V
    .locals 1
    .param p1    # Landroidx/room/coroutines/r;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu3/f;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "delegate"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p2, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 13
    invoke-static {}, Lo3/j;->c()J

    .line 16
    move-result-wide p1

    .line 17
    iput-wide p1, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 19
    return-void
.end method

.method private final a(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function0<",
            "+TR;>;)TR;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 29
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 32
    throw v1

    .line 33
    :cond_1
    const-string p1, "Statement is recycled"

    .line 35
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 38
    throw v1
.end method


# virtual methods
.method public A2(I)I
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0, p1}, Lu3/f;->A2(I)I

    .line 27
    move-result p1

    .line 28
    return p1

    .line 29
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 31
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 34
    throw v1

    .line 35
    :cond_1
    const-string p1, "Statement is recycled"

    .line 37
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 40
    throw v1
.end method

.method public G(IJ)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0, p1, p2, p3}, Lu3/f;->G(IJ)V

    .line 27
    return-void

    .line 28
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 30
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 33
    throw v1

    .line 34
    :cond_1
    const-string p1, "Statement is recycled"

    .line 36
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 39
    throw v1
.end method

.method public J(I[B)V
    .locals 7
    .param p2    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "value"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 8
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    const/16 v2, 0x15

    .line 15
    if-nez v0, :cond_1

    .line 17
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 19
    invoke-static {}, Lo3/j;->c()J

    .line 22
    move-result-wide v5

    .line 23
    cmp-long v0, v3, v5

    .line 25
    if-nez v0, :cond_0

    .line 27
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 29
    invoke-interface {v0, p1, p2}, Lu3/f;->J(I[B)V

    .line 32
    return-void

    .line 33
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 35
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 38
    throw v1

    .line 39
    :cond_1
    const-string p1, "Statement is recycled"

    .line 41
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 44
    throw v1
.end method

.method public M(I)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0, p1}, Lu3/f;->M(I)V

    .line 27
    return-void

    .line 28
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 30
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 33
    throw v1

    .line 34
    :cond_1
    const-string p1, "Statement is recycled"

    .line 36
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 39
    throw v1
.end method

.method public S(ID)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0, p1, p2, p3}, Lu3/f;->S(ID)V

    .line 27
    return-void

    .line 28
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 30
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 33
    throw v1

    .line 34
    :cond_1
    const-string p1, "Statement is recycled"

    .line 36
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 39
    throw v1
.end method

.method public X2(ILjava/lang/String;)V
    .locals 7
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "value"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 8
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    const/16 v2, 0x15

    .line 15
    if-nez v0, :cond_1

    .line 17
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 19
    invoke-static {}, Lo3/j;->c()J

    .line 22
    move-result-wide v5

    .line 23
    cmp-long v0, v3, v5

    .line 25
    if-nez v0, :cond_0

    .line 27
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 29
    invoke-interface {v0, p1, p2}, Lu3/f;->X2(ILjava/lang/String;)V

    .line 32
    return-void

    .line 33
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 35
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 38
    throw v1

    .line 39
    :cond_1
    const-string p1, "Statement is recycled"

    .line 41
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 44
    throw v1
.end method

.method public close()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0}, Lu3/f;->close()V

    .line 27
    return-void

    .line 28
    :cond_0
    const-string v0, "Attempted to use statement on a different thread"

    .line 30
    invoke-static {v2, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 33
    throw v1

    .line 34
    :cond_1
    const-string v0, "Statement is recycled"

    .line 36
    invoke-static {v2, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 39
    throw v1
.end method

.method public getBlob(I)[B
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0, p1}, Lu3/f;->getBlob(I)[B

    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 31
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 34
    throw v1

    .line 35
    :cond_1
    const-string p1, "Statement is recycled"

    .line 37
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 40
    throw v1
.end method

.method public getColumnCount()I
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0}, Lu3/f;->getColumnCount()I

    .line 27
    move-result v0

    .line 28
    return v0

    .line 29
    :cond_0
    const-string v0, "Attempted to use statement on a different thread"

    .line 31
    invoke-static {v2, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 34
    throw v1

    .line 35
    :cond_1
    const-string v0, "Statement is recycled"

    .line 37
    invoke-static {v2, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 40
    throw v1
.end method

.method public getColumnName(I)Ljava/lang/String;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0, p1}, Lu3/f;->getColumnName(I)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 31
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 34
    throw v1

    .line 35
    :cond_1
    const-string p1, "Statement is recycled"

    .line 37
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 40
    throw v1
.end method

.method public getDouble(I)D
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0, p1}, Lu3/f;->getDouble(I)D

    .line 27
    move-result-wide v0

    .line 28
    return-wide v0

    .line 29
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 31
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 34
    throw v1

    .line 35
    :cond_1
    const-string p1, "Statement is recycled"

    .line 37
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 40
    throw v1
.end method

.method public getLong(I)J
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0, p1}, Lu3/f;->getLong(I)J

    .line 27
    move-result-wide v0

    .line 28
    return-wide v0

    .line 29
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 31
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 34
    throw v1

    .line 35
    :cond_1
    const-string p1, "Statement is recycled"

    .line 37
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 40
    throw v1
.end method

.method public isNull(I)Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0, p1}, Lu3/f;->isNull(I)Z

    .line 27
    move-result p1

    .line 28
    return p1

    .line 29
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 31
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 34
    throw v1

    .line 35
    :cond_1
    const-string p1, "Statement is recycled"

    .line 37
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 40
    throw v1
.end method

.method public j0()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0}, Lu3/f;->j0()V

    .line 27
    return-void

    .line 28
    :cond_0
    const-string v0, "Attempted to use statement on a different thread"

    .line 30
    invoke-static {v2, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 33
    throw v1

    .line 34
    :cond_1
    const-string v0, "Statement is recycled"

    .line 36
    invoke-static {v2, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 39
    throw v1
.end method

.method public r4(I)Ljava/lang/String;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0, p1}, Lu3/f;->r4(I)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    const-string p1, "Attempted to use statement on a different thread"

    .line 31
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 34
    throw v1

    .line 35
    :cond_1
    const-string p1, "Statement is recycled"

    .line 37
    invoke-static {v2, p1}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 40
    throw v1
.end method

.method public reset()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0}, Lu3/f;->reset()V

    .line 27
    return-void

    .line 28
    :cond_0
    const-string v0, "Attempted to use statement on a different thread"

    .line 30
    invoke-static {v2, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 33
    throw v1

    .line 34
    :cond_1
    const-string v0, "Statement is recycled"

    .line 36
    invoke-static {v2, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 39
    throw v1
.end method

.method public y2()Z
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->c:Landroidx/room/coroutines/r;

    .line 3
    invoke-static {v0}, Landroidx/room/coroutines/r;->j(Landroidx/room/coroutines/r;)Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x15

    .line 10
    if-nez v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/room/coroutines/r$a;->b:J

    .line 14
    invoke-static {}, Lo3/j;->c()J

    .line 17
    move-result-wide v5

    .line 18
    cmp-long v0, v3, v5

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Landroidx/room/coroutines/r$a;->a:Lu3/f;

    .line 24
    invoke-interface {v0}, Lu3/f;->y2()Z

    .line 27
    move-result v0

    .line 28
    return v0

    .line 29
    :cond_0
    const-string v0, "Attempted to use statement on a different thread"

    .line 31
    invoke-static {v2, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 34
    throw v1

    .line 35
    :cond_1
    const-string v0, "Statement is recycled"

    .line 37
    invoke-static {v2, v0}, Lu3/b;->b(ILjava/lang/String;)Ljava/lang/Void;

    .line 40
    throw v1
.end method
