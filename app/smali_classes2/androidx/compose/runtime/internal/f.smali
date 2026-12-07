.class public final Landroidx/compose/runtime/internal/f;
.super Ljava/lang/Object;
.source "AwaiterQueue.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/internal/f$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<A:",
        "Landroidx/compose/runtime/internal/f$a;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAwaiterQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AwaiterQueue.kt\nandroidx/compose/runtime/internal/AwaiterQueue\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 4 AwaiterQueue.kt\nandroidx/compose/runtime/internal/AtomicAwaitersCount\n+ 5 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,191:1\n26#2,4:192\n33#2:200\n33#2:221\n33#2:232\n1516#3:196\n1516#3:197\n134#4:198\n179#4:199\n143#4,17:201\n179#4:218\n145#4:219\n176#4:220\n137#4:222\n153#4,5:223\n176#4:228\n158#4,2:229\n138#4:231\n137#4:239\n153#4,5:240\n176#4:245\n158#4,2:246\n138#4:248\n149#4,9:249\n176#4:258\n158#4,2:259\n150#4:261\n287#5,6:233\n*S KotlinDebug\n*F\n+ 1 AwaiterQueue.kt\nandroidx/compose/runtime/internal/AwaiterQueue\n*L\n35#1:192,4\n51#1:200\n79#1:221\n96#1:232\n38#1:196\n39#1:197\n46#1:198\n46#1:199\n58#1:201,17\n58#1:218\n58#1:219\n58#1:220\n86#1:222\n86#1:223,5\n86#1:228\n86#1:229,2\n86#1:231\n101#1:239\n101#1:240,5\n101#1:245\n101#1:246,2\n101#1:248\n74#1:249,9\n74#1:258\n74#1:259,2\n74#1:261\n99#1:233,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0003\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0001\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0016B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00028\u00002\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u000f\u001a\u00020\u00082\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00080\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00082\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u00060\u0003j\u0002`\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u001c\u0010!\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010 R\u001c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010 R\u0011\u0010&\u001a\u00020#8F\u00a2\u0006\u0006\u001a\u0004\u0008$\u0010%\u00a8\u0006\'"
    }
    d2 = {
        "Landroidx/compose/runtime/internal/f;",
        "Landroidx/compose/runtime/internal/f$a;",
        "A",
        "",
        "<init>",
        "()V",
        "awaiter",
        "Lkotlin/Function0;",
        "",
        "onFirstAwaiter",
        "Landroidx/compose/runtime/m;",
        "b",
        "(Landroidx/compose/runtime/internal/f$a;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;",
        "Lkotlin/Function1;",
        "resume",
        "e",
        "(Lkotlin/jvm/functions/Function1;)V",
        "",
        "cause",
        "d",
        "(Ljava/lang/Throwable;)V",
        "Landroidx/compose/runtime/platform/SynchronizedObject;",
        "a",
        "Ljava/lang/Object;",
        "lock",
        "Ljava/lang/Throwable;",
        "failureCause",
        "Landroidx/compose/runtime/internal/a;",
        "c",
        "Landroidx/compose/runtime/internal/c;",
        "pendingAwaitersCountUnlocked",
        "Landroidx/collection/n2;",
        "Landroidx/collection/n2;",
        "awaiters",
        "spareList",
        "",
        "f",
        "()Z",
        "hasAwaiters",
        "runtime"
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
        "SMAP\nAwaiterQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AwaiterQueue.kt\nandroidx/compose/runtime/internal/AwaiterQueue\n+ 2 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 4 AwaiterQueue.kt\nandroidx/compose/runtime/internal/AtomicAwaitersCount\n+ 5 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,191:1\n26#2,4:192\n33#2:200\n33#2:221\n33#2:232\n1516#3:196\n1516#3:197\n134#4:198\n179#4:199\n143#4,17:201\n179#4:218\n145#4:219\n176#4:220\n137#4:222\n153#4,5:223\n176#4:228\n158#4,2:229\n138#4:231\n137#4:239\n153#4,5:240\n176#4:245\n158#4,2:246\n138#4:248\n149#4,9:249\n176#4:258\n158#4,2:259\n150#4:261\n287#5,6:233\n*S KotlinDebug\n*F\n+ 1 AwaiterQueue.kt\nandroidx/compose/runtime/internal/AwaiterQueue\n*L\n35#1:192,4\n51#1:200\n79#1:221\n96#1:232\n38#1:196\n39#1:197\n46#1:198\n46#1:199\n58#1:201,17\n58#1:218\n58#1:219\n58#1:220\n86#1:222\n86#1:223,5\n86#1:228\n86#1:229,2\n86#1:231\n101#1:239\n101#1:240,5\n101#1:245\n101#1:246,2\n101#1:248\n74#1:249,9\n74#1:258\n74#1:259,2\n74#1:261\n99#1:233,6\n*E\n"
    }
.end annotation


# static fields
.field public static final f:I = 0x8


# instance fields
.field private final a:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Ljava/lang/Throwable;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/internal/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "TA;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "TA;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/compose/runtime/internal/f;->a:Ljava/lang/Object;

    .line 11
    invoke-static {}, Landroidx/compose/runtime/internal/a;->c()Landroidx/compose/runtime/internal/c;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/compose/runtime/internal/f;->c:Landroidx/compose/runtime/internal/c;

    .line 17
    new-instance v0, Landroidx/collection/n2;

    .line 19
    const/4 v1, 0x0

    .line 20
    const/4 v2, 0x1

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 25
    iput-object v0, p0, Landroidx/compose/runtime/internal/f;->d:Landroidx/collection/n2;

    .line 27
    new-instance v0, Landroidx/collection/n2;

    .line 29
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 32
    iput-object v0, p0, Landroidx/compose/runtime/internal/f;->e:Landroidx/collection/n2;

    .line 34
    return-void
.end method

.method public static synthetic a(Landroidx/compose/runtime/internal/f$a;Landroidx/compose/runtime/internal/f;Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/runtime/internal/f;->c(Landroidx/compose/runtime/internal/f$a;Landroidx/compose/runtime/internal/f;Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Landroidx/compose/runtime/internal/f$a;Landroidx/compose/runtime/internal/f;Lkotlin/jvm/internal/Ref$IntRef;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/internal/f$a;->a()V

    .line 4
    iget-object p0, p1, Landroidx/compose/runtime/internal/f;->c:Landroidx/compose/runtime/internal/c;

    .line 6
    iget p1, p2, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 8
    :cond_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 11
    move-result p2

    .line 12
    ushr-int/lit8 v0, p2, 0x1b

    .line 14
    and-int/lit8 v0, v0, 0xf

    .line 16
    if-ne v0, p1, :cond_1

    .line 18
    add-int/lit8 v0, p2, -0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    move v0, p2

    .line 22
    :goto_0
    invoke-virtual {p0, p2, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 25
    move-result p2

    .line 26
    if-eqz p2, :cond_0

    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    return-object p0
.end method


# virtual methods
.method public final b(Landroidx/compose/runtime/internal/f$a;Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/m;
    .locals 5
    .param p1    # Landroidx/compose/runtime/internal/f$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TA;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/runtime/m;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/Ref$IntRef;

    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 6
    const/4 v1, -0x1

    .line 7
    iput v1, v0, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 9
    iget-object v1, p0, Landroidx/compose/runtime/internal/f;->a:Ljava/lang/Object;

    .line 11
    monitor-enter v1

    .line 12
    :try_start_0
    iget-object v2, p0, Landroidx/compose/runtime/internal/f;->b:Ljava/lang/Throwable;

    .line 14
    if-eqz v2, :cond_0

    .line 16
    invoke-virtual {p1, v2}, Landroidx/compose/runtime/internal/f$a;->b(Ljava/lang/Throwable;)V

    .line 19
    sget-object p1, Landroidx/compose/runtime/m;->a:Landroidx/compose/runtime/m$a;

    .line 21
    invoke-virtual {p1}, Landroidx/compose/runtime/m$a;->c()Landroidx/compose/runtime/m;

    .line 24
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    monitor-exit v1

    .line 26
    return-object p1

    .line 27
    :catchall_0
    move-exception p1

    .line 28
    goto :goto_2

    .line 29
    :cond_0
    :try_start_1
    iget-object v2, p0, Landroidx/compose/runtime/internal/f;->c:Landroidx/compose/runtime/internal/c;

    .line 31
    :cond_1
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 34
    move-result v3

    .line 35
    add-int/lit8 v4, v3, 0x1

    .line 37
    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 43
    const v2, 0x7ffffff

    .line 46
    and-int/2addr v2, v4

    .line 47
    const/4 v3, 0x1

    .line 48
    if-ne v2, v3, :cond_2

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    const/4 v3, 0x0

    .line 52
    :goto_0
    ushr-int/lit8 v2, v4, 0x1b

    .line 54
    and-int/lit8 v2, v2, 0xf

    .line 56
    iput v2, v0, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 58
    iget-object v2, p0, Landroidx/compose/runtime/internal/f;->d:Landroidx/collection/n2;

    .line 60
    invoke-virtual {v2, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    monitor-exit v1

    .line 64
    if-eqz v3, :cond_3

    .line 66
    if-eqz p2, :cond_3

    .line 68
    :try_start_2
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 71
    goto :goto_1

    .line 72
    :catchall_1
    move-exception p2

    .line 73
    invoke-virtual {p0, p2}, Landroidx/compose/runtime/internal/f;->d(Ljava/lang/Throwable;)V

    .line 76
    :cond_3
    :goto_1
    new-instance p2, Landroidx/compose/runtime/q5;

    .line 78
    new-instance v1, Landroidx/compose/runtime/internal/e;

    .line 80
    invoke-direct {v1, p1, p0, v0}, Landroidx/compose/runtime/internal/e;-><init>(Landroidx/compose/runtime/internal/f$a;Landroidx/compose/runtime/internal/f;Lkotlin/jvm/internal/Ref$IntRef;)V

    .line 83
    invoke-direct {p2, v1}, Landroidx/compose/runtime/q5;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 86
    return-object p2

    .line 87
    :goto_2
    monitor-exit v1

    .line 88
    throw p1
.end method

.method public final d(Ljava/lang/Throwable;)V
    .locals 6
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/f;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/compose/runtime/internal/f;->b:Ljava/lang/Throwable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    if-eqz v1, :cond_0

    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :cond_0
    :try_start_1
    iput-object p1, p0, Landroidx/compose/runtime/internal/f;->b:Ljava/lang/Throwable;

    .line 12
    iget-object v1, p0, Landroidx/compose/runtime/internal/f;->d:Landroidx/collection/n2;

    .line 14
    iget-object v2, v1, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 16
    iget v1, v1, Landroidx/collection/z2;->b:I

    .line 18
    const/4 v3, 0x0

    .line 19
    move v4, v3

    .line 20
    :goto_0
    if-ge v4, v1, :cond_1

    .line 22
    aget-object v5, v2, v4

    .line 24
    check-cast v5, Landroidx/compose/runtime/internal/f$a;

    .line 26
    invoke-virtual {v5, p1}, Landroidx/compose/runtime/internal/f$a;->b(Ljava/lang/Throwable;)V

    .line 29
    add-int/lit8 v4, v4, 0x1

    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object p1, p0, Landroidx/compose/runtime/internal/f;->d:Landroidx/collection/n2;

    .line 36
    invoke-virtual {p1}, Landroidx/collection/n2;->l0()V

    .line 39
    iget-object p1, p0, Landroidx/compose/runtime/internal/f;->c:Landroidx/compose/runtime/internal/c;

    .line 41
    :cond_2
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 44
    move-result v1

    .line 45
    ushr-int/lit8 v2, v1, 0x1b

    .line 47
    and-int/lit8 v2, v2, 0xf

    .line 49
    add-int/lit8 v2, v2, 0x1

    .line 51
    invoke-static {p1, v2, v3}, Landroidx/compose/runtime/internal/a;->a(Landroidx/compose/runtime/internal/c;II)I

    .line 54
    move-result v2

    .line 55
    invoke-virtual {p1, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_2

    .line 61
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    monitor-exit v0

    .line 64
    return-void

    .line 65
    :goto_1
    monitor-exit v0

    .line 66
    throw p1
.end method

.method public final e(Lkotlin/jvm/functions/Function1;)V
    .locals 6
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-TA;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/f;->a:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/compose/runtime/internal/f;->d:Landroidx/collection/n2;

    .line 6
    iget-object v2, p0, Landroidx/compose/runtime/internal/f;->e:Landroidx/collection/n2;

    .line 8
    iput-object v2, p0, Landroidx/compose/runtime/internal/f;->d:Landroidx/collection/n2;

    .line 10
    iput-object v1, p0, Landroidx/compose/runtime/internal/f;->e:Landroidx/collection/n2;

    .line 12
    iget-object v2, p0, Landroidx/compose/runtime/internal/f;->c:Landroidx/compose/runtime/internal/c;

    .line 14
    :cond_0
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 17
    move-result v3

    .line 18
    ushr-int/lit8 v4, v3, 0x1b

    .line 20
    and-int/lit8 v4, v4, 0xf

    .line 22
    add-int/lit8 v4, v4, 0x1

    .line 24
    const/4 v5, 0x0

    .line 25
    invoke-static {v2, v4, v5}, Landroidx/compose/runtime/internal/a;->a(Landroidx/compose/runtime/internal/c;II)I

    .line 28
    move-result v4

    .line 29
    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_0

    .line 35
    iget v2, v1, Landroidx/collection/z2;->b:I

    .line 37
    :goto_0
    if-ge v5, v2, :cond_1

    .line 39
    invoke-virtual {v1, v5}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 42
    move-result-object v3

    .line 43
    invoke-interface {p1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    add-int/lit8 v5, v5, 0x1

    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    invoke-virtual {v1}, Landroidx/collection/n2;->l0()V

    .line 54
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    monitor-exit v0

    .line 57
    return-void

    .line 58
    :goto_1
    monitor-exit v0

    .line 59
    throw p1
.end method

.method public final f()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/f;->c:Landroidx/compose/runtime/internal/c;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 6
    move-result v0

    .line 7
    const v1, 0x7ffffff

    .line 10
    and-int/2addr v0, v1

    .line 11
    if-lez v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method
