.class final synthetic Landroidx/room/util/e;
.super Ljava/lang/Object;
.source "DBUtil.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n115#1,2:260\n118#1:264\n115#1,2:265\n118#1:269\n48#2:262\n67#2:263\n48#2:267\n67#2:268\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n53#1:260,2\n53#1:264\n101#1:265,2\n101#1:269\n54#1:262\n54#1:263\n102#1:267\n102#1:268\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u001aB\u0010\t\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0087@\u00a2\u0006\u0004\u0008\t\u0010\n\u001aA\u0010\u000b\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a<\u0010\u000f\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u001c\u0010\u0008\u001a\u0018\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0006H\u0087@\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001aB\u0010\u0011\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00032\u001e\u0008\u0004\u0010\u0008\u001a\u0018\u0008\u0001\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0006H\u0082H\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u001c\u0010\u0014\u001a\u00020\u0013*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0003H\u0080@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a\'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a1\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00032\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001a\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0002\u001a\u00020 H\u0007\u00a2\u0006\u0004\u0008\"\u0010#\u001a\u001f\u0010&\u001a\u00020!2\u0006\u0010\u0002\u001a\u00020 2\u0006\u0010%\u001a\u00020$H\u0007\u00a2\u0006\u0004\u0008&\u0010\'\u001a\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0007\u00a2\u0006\u0004\u0008+\u0010,\u001a\u000f\u0010-\u001a\u00020\u001cH\u0007\u00a2\u0006\u0004\u0008-\u0010.\u001a\u0017\u0010/\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020 H\u0007\u00a2\u0006\u0004\u0008/\u00100\u00a8\u00061"
    }
    d2 = {
        "R",
        "Landroidx/room/u1;",
        "db",
        "",
        "isReadOnly",
        "inTransaction",
        "Lkotlin/Function1;",
        "Lu3/c;",
        "block",
        "h",
        "(Landroidx/room/u1;ZZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "f",
        "(Landroidx/room/u1;ZZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation;",
        "",
        "g",
        "(Landroidx/room/u1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "a",
        "(Landroidx/room/u1;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlin/coroutines/CoroutineContext;",
        "e",
        "(Landroidx/room/u1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lv3/g;",
        "sqLiteQuery",
        "maybeCopy",
        "Landroid/database/Cursor;",
        "i",
        "(Landroidx/room/u1;Lv3/g;Z)Landroid/database/Cursor;",
        "Landroid/os/CancellationSignal;",
        "signal",
        "j",
        "(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;",
        "Lv3/d;",
        "",
        "c",
        "(Lv3/d;)V",
        "",
        "tableName",
        "d",
        "(Lv3/d;Ljava/lang/String;)V",
        "Ljava/io/File;",
        "databaseFile",
        "",
        "k",
        "(Ljava/io/File;)I",
        "b",
        "()Landroid/os/CancellationSignal;",
        "l",
        "(Lv3/d;)Lu3/c;",
        "room-runtime"
    }
    k = 0x5
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
    xs = "androidx/room/util/DBUtil"
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n115#1,2:260\n118#1:264\n115#1,2:265\n118#1:269\n48#2:262\n67#2:263\n48#2:267\n67#2:268\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n53#1:260,2\n53#1:264\n101#1:265,2\n101#1:269\n54#1:262\n54#1:263\n102#1:267\n102#1:268\n*E\n"
    }
.end annotation


# direct methods
.method private static final a(Landroidx/room/u1;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/room/u1;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/room/u1;->Q()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/room/u1;->Z()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/room/u1;->R()Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-interface {p2, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-static {p0, p1, p3}, Landroidx/room/util/e;->e(Landroidx/room/u1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Lkotlin/coroutines/CoroutineContext;

    .line 30
    new-instance p1, Landroidx/room/util/e$a;

    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-direct {p1, p2, v0}, Landroidx/room/util/e$a;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 36
    invoke-static {p0, p1, p3}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static final b()Landroid/os/CancellationSignal;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Use constructor"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "CancellationSignal()"
            imports = {
                "android.os.CancellationSignal"
            }
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/os/CancellationSignal;

    .line 3
    invoke-direct {v0}, Landroid/os/CancellationSignal;-><init>()V

    .line 6
    return-object v0
.end method

.method public static final c(Lv3/d;)V
    .locals 1
    .param p0    # Lv3/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Replaced by dropFtsSyncTriggers(connection: SQLiteConnection)"
    .end annotation

    .prologue
    .line 1
    const-string v0, "db"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/sqlite/driver/d;

    .line 8
    invoke-direct {v0, p0}, Landroidx/sqlite/driver/d;-><init>(Lv3/d;)V

    .line 11
    invoke-static {v0}, Landroidx/room/util/d;->a(Lu3/c;)V

    .line 14
    return-void
.end method

.method public static final d(Lv3/d;Ljava/lang/String;)V
    .locals 1
    .param p0    # Lv3/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "db"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "tableName"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Landroidx/sqlite/driver/d;

    .line 13
    invoke-direct {v0, p0}, Landroidx/sqlite/driver/d;-><init>(Lv3/d;)V

    .line 16
    invoke-static {v0, p1}, Landroidx/room/util/d;->b(Lu3/c;Ljava/lang/String;)V

    .line 19
    return-void
.end method

.method public static final e(Landroidx/room/u1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p0    # Landroidx/room/u1;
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
            "Landroidx/room/u1;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/coroutines/CoroutineContext;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 4
    move-result-object p2

    .line 5
    sget-object v0, Landroidx/room/r2;->b:Landroidx/room/r2$a;

    .line 7
    invoke-interface {p2, v0}, Lkotlin/coroutines/CoroutineContext;->e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Landroidx/room/r2;

    .line 13
    if-eqz p2, :cond_0

    .line 15
    invoke-virtual {p2}, Landroidx/room/r2;->c()Lkotlin/coroutines/ContinuationInterceptor;

    .line 18
    move-result-object p2

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p2, 0x0

    .line 21
    :goto_0
    invoke-virtual {p0}, Landroidx/room/u1;->Q()Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_3

    .line 27
    if-eqz p2, :cond_1

    .line 29
    invoke-virtual {p0}, Landroidx/room/u1;->D()Lkotlin/coroutines/CoroutineContext;

    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p0, p2}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 36
    move-result-object p0

    .line 37
    return-object p0

    .line 38
    :cond_1
    if-eqz p1, :cond_2

    .line 40
    invoke-virtual {p0}, Landroidx/room/u1;->L()Lkotlin/coroutines/CoroutineContext;

    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_2
    invoke-virtual {p0}, Landroidx/room/u1;->D()Lkotlin/coroutines/CoroutineContext;

    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_3
    invoke-virtual {p0}, Landroidx/room/u1;->D()Lkotlin/coroutines/CoroutineContext;

    .line 53
    move-result-object p0

    .line 54
    if-eqz p2, :cond_4

    .line 56
    goto :goto_1

    .line 57
    :cond_4
    sget-object p2, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 59
    :goto_1
    invoke-interface {p0, p2}, Lkotlin/coroutines/CoroutineContext;->P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method public static final f(Landroidx/room/u1;ZZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 8
    .param p0    # Landroidx/room/u1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/room/u1;",
            "ZZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lu3/c;",
            "+TR;>;)TR;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "db"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "block"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0}, Landroidx/room/u1;->h()V

    .line 14
    invoke-virtual {p0}, Landroidx/room/u1;->i()V

    .line 17
    invoke-virtual {p0}, Landroidx/room/u1;->K()Ljava/lang/ThreadLocal;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lkotlin/coroutines/CoroutineContext;

    .line 27
    if-nez v0, :cond_0

    .line 29
    sget-object v0, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 31
    :cond_0
    move-object v2, v0

    .line 32
    new-instance v1, Landroidx/room/util/e$b;

    .line 34
    const/4 v7, 0x0

    .line 35
    move-object v3, p0

    .line 36
    move v5, p1

    .line 37
    move v4, p2

    .line 38
    move-object v6, p3

    .line 39
    invoke-direct/range {v1 .. v7}, Landroidx/room/util/e$b;-><init>(Lkotlin/coroutines/CoroutineContext;Landroidx/room/u1;ZZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 42
    invoke-static {v1}, Landroidx/room/coroutines/t;->a(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method

.method public static final g(Landroidx/room/u1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .param p0    # Landroidx/room/u1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/room/u1;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v1, p2, Landroidx/room/util/e$d;

    .line 3
    if-eqz v1, :cond_0

    .line 5
    move-object v1, p2

    .line 6
    check-cast v1, Landroidx/room/util/e$d;

    .line 8
    iget v2, v1, Landroidx/room/util/e$d;->d:I

    .line 10
    const/high16 v4, -0x80000000

    .line 12
    and-int v6, v2, v4

    .line 14
    if-eqz v6, :cond_0

    .line 16
    sub-int/2addr v2, v4

    .line 17
    iput v2, v1, Landroidx/room/util/e$d;->d:I

    .line 19
    :goto_0
    move-object v6, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v1, Landroidx/room/util/e$d;

    .line 23
    invoke-direct {v1, p2}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object v0, v6, Landroidx/room/util/e$d;->c:Ljava/lang/Object;

    .line 29
    sget-object v7, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 31
    iget v1, v6, Landroidx/room/util/e$d;->d:I

    .line 33
    const/4 v2, 0x4

    .line 34
    const/4 v4, 0x3

    .line 35
    const/4 v8, 0x2

    .line 36
    const/4 v9, 0x1

    .line 37
    const/4 v10, 0x0

    .line 38
    if-eqz v1, :cond_5

    .line 40
    if-eq v1, v9, :cond_4

    .line 42
    if-eq v1, v8, :cond_3

    .line 44
    if-eq v1, v4, :cond_2

    .line 46
    if-ne v1, v2, :cond_1

    .line 48
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 51
    return-object v0

    .line 52
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 54
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 56
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 59
    throw v0

    .line 60
    :cond_2
    iget-object v1, v6, Landroidx/room/util/e$d;->b:Ljava/lang/Object;

    .line 62
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 64
    iget-object v3, v6, Landroidx/room/util/e$d;->a:Ljava/lang/Object;

    .line 66
    check-cast v3, Landroidx/room/u1;

    .line 68
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 75
    return-object v0

    .line 76
    :cond_4
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 79
    return-object v0

    .line 80
    :cond_5
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 83
    invoke-virtual {p0}, Landroidx/room/u1;->Q()Z

    .line 86
    move-result v0

    .line 87
    if-eqz v0, :cond_7

    .line 89
    new-instance v0, Landroidx/room/util/e$e;

    .line 91
    invoke-direct {v0, p0, p1, v10}, Landroidx/room/util/e$e;-><init>(Landroidx/room/u1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 94
    iput v9, v6, Landroidx/room/util/e$d;->d:I

    .line 96
    invoke-static {p0, v0, v6}, Landroidx/room/w1;->j(Landroidx/room/u1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 99
    move-result-object v0

    .line 100
    if-ne v0, v7, :cond_6

    .line 102
    goto :goto_3

    .line 103
    :cond_6
    return-object v0

    .line 104
    :cond_7
    invoke-virtual {p0}, Landroidx/room/u1;->Q()Z

    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_9

    .line 110
    invoke-virtual {p0}, Landroidx/room/u1;->Z()Z

    .line 113
    move-result v0

    .line 114
    if-eqz v0, :cond_9

    .line 116
    invoke-virtual {p0}, Landroidx/room/u1;->R()Z

    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_9

    .line 122
    new-instance v0, Landroidx/room/util/e$f;

    .line 124
    const/4 v2, 0x0

    .line 125
    const/4 v4, 0x0

    .line 126
    const/4 v1, 0x1

    .line 127
    move-object v3, p0

    .line 128
    move-object v5, p1

    .line 129
    invoke-direct/range {v0 .. v5}, Landroidx/room/util/e$f;-><init>(ZZLandroidx/room/u1;Lkotlin/coroutines/Continuation;Lkotlin/jvm/functions/Function1;)V

    .line 132
    iput v8, v6, Landroidx/room/util/e$d;->d:I

    .line 134
    const/4 v1, 0x0

    .line 135
    invoke-virtual {p0, v1, v0, v6}, Landroidx/room/u1;->q0(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 138
    move-result-object v0

    .line 139
    if-ne v0, v7, :cond_8

    .line 141
    goto :goto_3

    .line 142
    :cond_8
    return-object v0

    .line 143
    :cond_9
    iput-object p0, v6, Landroidx/room/util/e$d;->a:Ljava/lang/Object;

    .line 145
    iput-object p1, v6, Landroidx/room/util/e$d;->b:Ljava/lang/Object;

    .line 147
    iput v4, v6, Landroidx/room/util/e$d;->d:I

    .line 149
    invoke-static {p0, v9, v6}, Landroidx/room/util/e;->e(Landroidx/room/u1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 152
    move-result-object v0

    .line 153
    if-ne v0, v7, :cond_a

    .line 155
    goto :goto_3

    .line 156
    :cond_a
    move-object v3, p0

    .line 157
    move-object v1, p1

    .line 158
    :goto_2
    check-cast v0, Lkotlin/coroutines/CoroutineContext;

    .line 160
    new-instance v4, Landroidx/room/util/e$c;

    .line 162
    invoke-direct {v4, v10, v3, v1}, Landroidx/room/util/e$c;-><init>(Lkotlin/coroutines/Continuation;Landroidx/room/u1;Lkotlin/jvm/functions/Function1;)V

    .line 165
    iput-object v10, v6, Landroidx/room/util/e$d;->a:Ljava/lang/Object;

    .line 167
    iput-object v10, v6, Landroidx/room/util/e$d;->b:Ljava/lang/Object;

    .line 169
    iput v2, v6, Landroidx/room/util/e$d;->d:I

    .line 171
    invoke-static {v0, v4, v6}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 174
    move-result-object v0

    .line 175
    if-ne v0, v7, :cond_b

    .line 177
    :goto_3
    return-object v7

    .line 178
    :cond_b
    return-object v0
.end method

.method public static final h(Landroidx/room/u1;ZZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 14
    .param p0    # Landroidx/room/u1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/room/u1;",
            "ZZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lu3/c;",
            "+TR;>;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    instance-of v1, v0, Landroidx/room/util/e$h;

    .line 5
    if-eqz v1, :cond_0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Landroidx/room/util/e$h;

    .line 10
    iget v2, v1, Landroidx/room/util/e$h;->f:I

    .line 12
    const/high16 v3, -0x80000000

    .line 14
    and-int v4, v2, v3

    .line 16
    if-eqz v4, :cond_0

    .line 18
    sub-int/2addr v2, v3

    .line 19
    iput v2, v1, Landroidx/room/util/e$h;->f:I

    .line 21
    :goto_0
    move-object v6, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v1, Landroidx/room/util/e$h;

    .line 25
    invoke-direct {v1, v0}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object v0, v6, Landroidx/room/util/e$h;->e:Ljava/lang/Object;

    .line 31
    sget-object v7, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 33
    iget v1, v6, Landroidx/room/util/e$h;->f:I

    .line 35
    const/4 v2, 0x3

    .line 36
    const/4 v3, 0x2

    .line 37
    const/4 v8, 0x1

    .line 38
    if-eqz v1, :cond_4

    .line 40
    if-eq v1, v8, :cond_3

    .line 42
    if-eq v1, v3, :cond_2

    .line 44
    if-ne v1, v2, :cond_1

    .line 46
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 49
    return-object v0

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 52
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 54
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p0

    .line 58
    :cond_2
    iget-boolean p0, v6, Landroidx/room/util/e$h;->d:Z

    .line 60
    iget-boolean p1, v6, Landroidx/room/util/e$h;->c:Z

    .line 62
    iget-object v1, v6, Landroidx/room/util/e$h;->b:Ljava/lang/Object;

    .line 64
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 66
    iget-object v3, v6, Landroidx/room/util/e$h;->a:Ljava/lang/Object;

    .line 68
    check-cast v3, Landroidx/room/u1;

    .line 70
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 73
    move v12, p0

    .line 74
    move-object v13, v1

    .line 75
    move-object v10, v3

    .line 76
    :goto_2
    move v11, p1

    .line 77
    goto :goto_3

    .line 78
    :cond_3
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 81
    return-object v0

    .line 82
    :cond_4
    invoke-static {v0}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 85
    invoke-virtual {p0}, Landroidx/room/u1;->Q()Z

    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_6

    .line 91
    invoke-virtual {p0}, Landroidx/room/u1;->Z()Z

    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_6

    .line 97
    invoke-virtual {p0}, Landroidx/room/u1;->R()Z

    .line 100
    move-result v0

    .line 101
    if-eqz v0, :cond_6

    .line 103
    new-instance v0, Landroidx/room/util/e$i;

    .line 105
    const/4 v4, 0x0

    .line 106
    move-object v3, p0

    .line 107
    move v2, p1

    .line 108
    move/from16 v1, p2

    .line 110
    move-object/from16 v5, p3

    .line 112
    invoke-direct/range {v0 .. v5}, Landroidx/room/util/e$i;-><init>(ZZLandroidx/room/u1;Lkotlin/coroutines/Continuation;Lkotlin/jvm/functions/Function1;)V

    .line 115
    move-object v2, v0

    .line 116
    iput v8, v6, Landroidx/room/util/e$h;->f:I

    .line 118
    invoke-virtual {p0, p1, v2, v6}, Landroidx/room/u1;->q0(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 121
    move-result-object p0

    .line 122
    if-ne p0, v7, :cond_5

    .line 124
    goto :goto_4

    .line 125
    :cond_5
    return-object p0

    .line 126
    :cond_6
    move/from16 v4, p2

    .line 128
    iput-object p0, v6, Landroidx/room/util/e$h;->a:Ljava/lang/Object;

    .line 130
    move-object/from16 v5, p3

    .line 132
    iput-object v5, v6, Landroidx/room/util/e$h;->b:Ljava/lang/Object;

    .line 134
    iput-boolean p1, v6, Landroidx/room/util/e$h;->c:Z

    .line 136
    iput-boolean v4, v6, Landroidx/room/util/e$h;->d:Z

    .line 138
    iput v3, v6, Landroidx/room/util/e$h;->f:I

    .line 140
    invoke-static {p0, v4, v6}, Landroidx/room/util/e;->e(Landroidx/room/u1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 143
    move-result-object v3

    .line 144
    if-ne v3, v7, :cond_7

    .line 146
    goto :goto_4

    .line 147
    :cond_7
    move-object v10, p0

    .line 148
    move-object v0, v3

    .line 149
    move v12, v4

    .line 150
    move-object v13, v5

    .line 151
    goto :goto_2

    .line 152
    :goto_3
    check-cast v0, Lkotlin/coroutines/CoroutineContext;

    .line 154
    new-instance v8, Landroidx/room/util/e$g;

    .line 156
    const/4 v9, 0x0

    .line 157
    invoke-direct/range {v8 .. v13}, Landroidx/room/util/e$g;-><init>(Lkotlin/coroutines/Continuation;Landroidx/room/u1;ZZLkotlin/jvm/functions/Function1;)V

    .line 160
    const/4 p0, 0x0

    .line 161
    iput-object p0, v6, Landroidx/room/util/e$h;->a:Ljava/lang/Object;

    .line 163
    iput-object p0, v6, Landroidx/room/util/e$h;->b:Ljava/lang/Object;

    .line 165
    iput v2, v6, Landroidx/room/util/e$h;->f:I

    .line 167
    invoke-static {v0, v8, v6}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 170
    move-result-object p0

    .line 171
    if-ne p0, v7, :cond_8

    .line 173
    :goto_4
    return-object v7

    .line 174
    :cond_8
    return-object p0
.end method

.method public static final i(Landroidx/room/u1;Lv3/g;Z)Landroid/database/Cursor;
    .locals 1
    .param p0    # Landroidx/room/u1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lv3/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "This is only used in the generated code and shouldn\'t be called directly."
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "db"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "sqLiteQuery"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {p0, p1, p2, v0}, Landroidx/room/util/e;->j(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static final j(Landroidx/room/u1;Lv3/g;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;
    .locals 1
    .param p0    # Landroidx/room/u1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lv3/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/os/CancellationSignal;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "db"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "sqLiteQuery"

    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, p1, p3}, Landroidx/room/u1;->f0(Lv3/g;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 14
    move-result-object p0

    .line 15
    if-eqz p2, :cond_1

    .line 17
    instance-of p1, p0, Landroid/database/AbstractWindowedCursor;

    .line 19
    if-eqz p1, :cond_1

    .line 21
    move-object p1, p0

    .line 22
    check-cast p1, Landroid/database/AbstractWindowedCursor;

    .line 24
    invoke-virtual {p1}, Landroid/database/AbstractCursor;->getCount()I

    .line 27
    move-result p2

    .line 28
    invoke-virtual {p1}, Landroid/database/AbstractWindowedCursor;->hasWindow()Z

    .line 31
    move-result p3

    .line 32
    if-eqz p3, :cond_0

    .line 34
    invoke-virtual {p1}, Landroid/database/AbstractWindowedCursor;->getWindow()Landroid/database/CursorWindow;

    .line 37
    move-result-object p1

    .line 38
    invoke-virtual {p1}, Landroid/database/CursorWindow;->getNumRows()I

    .line 41
    move-result p1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move p1, p2

    .line 44
    :goto_0
    if-ge p1, p2, :cond_1

    .line 46
    invoke-static {p0}, Landroidx/room/util/b;->a(Landroid/database/Cursor;)Landroid/database/Cursor;

    .line 49
    move-result-object p0

    .line 50
    :cond_1
    return-object p0
.end method

.method public static final k(Ljava/io/File;)I
    .locals 7
    .param p0    # Ljava/io/File;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "databaseFile"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ljava/io/FileInputStream;

    .line 8
    invoke-direct {v0, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 11
    invoke-virtual {v0}, Ljava/io/FileInputStream;->getChannel()Ljava/nio/channels/FileChannel;

    .line 14
    move-result-object v1

    .line 15
    const/4 p0, 0x4

    .line 16
    :try_start_0
    invoke-static {p0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 19
    move-result-object v0

    .line 20
    const-wide/16 v4, 0x4

    .line 22
    const/4 v6, 0x1

    .line 23
    const-wide/16 v2, 0x3c

    .line 25
    invoke-virtual/range {v1 .. v6}, Ljava/nio/channels/FileChannel;->tryLock(JJZ)Ljava/nio/channels/FileLock;

    .line 28
    const-wide/16 v2, 0x3c

    .line 30
    invoke-virtual {v1, v2, v3}, Ljava/nio/channels/FileChannel;->position(J)Ljava/nio/channels/FileChannel;

    .line 33
    invoke-virtual {v1, v0}, Ljava/nio/channels/FileChannel;->read(Ljava/nio/ByteBuffer;)I

    .line 36
    move-result v2

    .line 37
    if-ne v2, p0, :cond_0

    .line 39
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 42
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getInt()I

    .line 45
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-static {v1, v0}, Lkotlin/io/CloseableKt;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 50
    return p0

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    move-object p0, v0

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    :try_start_1
    new-instance p0, Ljava/io/IOException;

    .line 56
    const-string v0, "Bad database header, unable to read 4 bytes at offset 60"

    .line 58
    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    :goto_0
    :try_start_2
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 63
    :catchall_1
    move-exception v0

    .line 64
    invoke-static {v1, p0}, Lkotlin/io/CloseableKt;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 67
    throw v0
.end method

.method public static final l(Lv3/d;)Lu3/c;
    .locals 1
    .param p0    # Lv3/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "db"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/sqlite/driver/d;

    .line 8
    invoke-direct {v0, p0}, Landroidx/sqlite/driver/d;-><init>(Lv3/d;)V

    .line 11
    return-object v0
.end method
