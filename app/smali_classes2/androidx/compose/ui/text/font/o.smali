.class public final Landroidx/compose/ui/text/font/o;
.super Ljava/lang/Object;
.source "FontListFontFamilyTypefaceAdapter.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/text/font/o$a;,
        Landroidx/compose/ui/text/font/o$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n28#2:445\n35#2:446\n35#2:447\n35#2:448\n35#2:449\n35#2:450\n1#3:451\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n*L\n370#1:445\n379#1:446\n396#1:447\n406#1:448\n413#1:449\n434#1:450\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001:\u0002\u0019\u001eB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J1\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u00012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001f\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000f\u0010\u0010JJ\u0010\u0014\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u001e\u0010\u0013\u001a\u001a\u0008\u0001\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011H\u0086@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J2\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0086\u0008\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR \u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000e0\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR \u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u000e0!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u0014\u0010\'\u001a\u00020%8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010&\u00a8\u0006("
    }
    d2 = {
        "Landroidx/compose/ui/text/font/o;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/text/font/x;",
        "font",
        "Landroidx/compose/ui/text/font/d1;",
        "platformFontLoader",
        "result",
        "",
        "forever",
        "",
        "e",
        "(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;Ljava/lang/Object;Z)V",
        "Landroidx/compose/ui/text/font/o$a;",
        "d",
        "(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;)Landroidx/compose/ui/text/font/o$a;",
        "Lkotlin/Function1;",
        "Lkotlin/coroutines/Continuation;",
        "block",
        "g",
        "(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Lkotlin/Function0;",
        "h",
        "(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;",
        "a",
        "Ljava/lang/Object;",
        "PermanentFailure",
        "Landroidx/collection/k1;",
        "Landroidx/compose/ui/text/font/o$b;",
        "b",
        "Landroidx/collection/k1;",
        "resultCache",
        "Landroidx/collection/r2;",
        "c",
        "Landroidx/collection/r2;",
        "permanentCache",
        "Landroidx/compose/ui/text/platform/c0;",
        "Landroidx/compose/ui/text/platform/c0;",
        "cacheLock",
        "ui-text"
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
        "SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n28#2:445\n35#2:446\n35#2:447\n35#2:448\n35#2:449\n35#2:450\n1#3:451\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n*L\n370#1:445\n379#1:446\n396#1:447\n406#1:448\n413#1:449\n434#1:450\n*E\n"
    }
.end annotation


# static fields
.field public static final e:I = 0x8


# instance fields
.field private final a:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/k1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/k1<",
            "Landroidx/compose/ui/text/font/o$b;",
            "Landroidx/compose/ui/text/font/o$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Landroidx/compose/ui/text/font/o$b;",
            "Landroidx/compose/ui/text/font/o$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/ui/text/platform/c0;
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
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/compose/ui/text/font/o;->a:Ljava/lang/Object;

    .line 7
    new-instance v0, Landroidx/collection/k1;

    .line 9
    const/16 v1, 0x10

    .line 11
    invoke-direct {v0, v1}, Landroidx/collection/k1;-><init>(I)V

    .line 14
    iput-object v0, p0, Landroidx/compose/ui/text/font/o;->b:Landroidx/collection/k1;

    .line 16
    invoke-static {}, Landroidx/collection/i3;->u()Landroidx/collection/r2;

    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Landroidx/compose/ui/text/font/o;->c:Landroidx/collection/r2;

    .line 22
    new-instance v0, Landroidx/compose/ui/text/platform/c0;

    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    iput-object v0, p0, Landroidx/compose/ui/text/font/o;->d:Landroidx/compose/ui/text/platform/c0;

    .line 29
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/ui/text/font/o;)Landroidx/compose/ui/text/platform/c0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/text/font/o;->d:Landroidx/compose/ui/text/platform/c0;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/ui/text/font/o;)Landroidx/collection/r2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/text/font/o;->c:Landroidx/collection/r2;

    .line 3
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/ui/text/font/o;)Landroidx/collection/k1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/text/font/o;->b:Landroidx/collection/k1;

    .line 3
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/ui/text/font/o;Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;Ljava/lang/Object;ZILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x8

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/ui/text/font/o;->e(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;Ljava/lang/Object;Z)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;)Landroidx/compose/ui/text/font/o$a;
    .locals 1
    .param p1    # Landroidx/compose/ui/text/font/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/font/d1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/font/o$b;

    .line 3
    invoke-interface {p2}, Landroidx/compose/ui/text/font/d1;->a()Ljava/lang/Object;

    .line 6
    move-result-object p2

    .line 7
    invoke-direct {v0, p1, p2}, Landroidx/compose/ui/text/font/o$b;-><init>(Landroidx/compose/ui/text/font/x;Ljava/lang/Object;)V

    .line 10
    iget-object p1, p0, Landroidx/compose/ui/text/font/o;->d:Landroidx/compose/ui/text/platform/c0;

    .line 12
    monitor-enter p1

    .line 13
    :try_start_0
    iget-object p2, p0, Landroidx/compose/ui/text/font/o;->b:Landroidx/collection/k1;

    .line 15
    invoke-virtual {p2, v0}, Landroidx/collection/k1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Landroidx/compose/ui/text/font/o$a;

    .line 21
    if-nez p2, :cond_0

    .line 23
    iget-object p2, p0, Landroidx/compose/ui/text/font/o;->c:Landroidx/collection/r2;

    .line 25
    invoke-virtual {p2, v0}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Landroidx/compose/ui/text/font/o$a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p2

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :goto_0
    monitor-exit p1

    .line 35
    return-object p2

    .line 36
    :goto_1
    monitor-exit p1

    .line 37
    throw p2
.end method

.method public final e(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;Ljava/lang/Object;Z)V
    .locals 1
    .param p1    # Landroidx/compose/ui/text/font/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/font/d1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/text/font/o$b;

    .line 3
    invoke-interface {p2}, Landroidx/compose/ui/text/font/d1;->a()Ljava/lang/Object;

    .line 6
    move-result-object p2

    .line 7
    invoke-direct {v0, p1, p2}, Landroidx/compose/ui/text/font/o$b;-><init>(Landroidx/compose/ui/text/font/x;Ljava/lang/Object;)V

    .line 10
    iget-object p1, p0, Landroidx/compose/ui/text/font/o;->d:Landroidx/compose/ui/text/platform/c0;

    .line 12
    monitor-enter p1

    .line 13
    if-nez p3, :cond_0

    .line 15
    :try_start_0
    iget-object p2, p0, Landroidx/compose/ui/text/font/o;->c:Landroidx/collection/r2;

    .line 17
    iget-object p3, p0, Landroidx/compose/ui/text/font/o;->a:Ljava/lang/Object;

    .line 19
    invoke-static {p3}, Landroidx/compose/ui/text/font/o$a;->a(Ljava/lang/Object;)Landroidx/compose/ui/text/font/o$a;

    .line 22
    move-result-object p3

    .line 23
    invoke-virtual {p2, v0, p3}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 26
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p2

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    if-eqz p4, :cond_1

    .line 33
    iget-object p2, p0, Landroidx/compose/ui/text/font/o;->c:Landroidx/collection/r2;

    .line 35
    invoke-static {p3}, Landroidx/compose/ui/text/font/o$a;->a(Ljava/lang/Object;)Landroidx/compose/ui/text/font/o$a;

    .line 38
    move-result-object p3

    .line 39
    invoke-virtual {p2, v0, p3}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 42
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object p2, p0, Landroidx/compose/ui/text/font/o;->b:Landroidx/collection/k1;

    .line 47
    invoke-static {p3}, Landroidx/compose/ui/text/font/o$a;->a(Ljava/lang/Object;)Landroidx/compose/ui/text/font/o$a;

    .line 50
    move-result-object p3

    .line 51
    invoke-virtual {p2, v0, p3}, Landroidx/collection/k1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    :goto_0
    monitor-exit p1

    .line 55
    return-void

    .line 56
    :goto_1
    monitor-exit p1

    .line 57
    throw p2
.end method

.method public final g(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .param p1    # Landroidx/compose/ui/text/font/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/font/d1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/font/x;",
            "Landroidx/compose/ui/text/font/d1;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p5, Landroidx/compose/ui/text/font/o$c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Landroidx/compose/ui/text/font/o$c;

    .line 8
    iget v1, v0, Landroidx/compose/ui/text/font/o$c;->e:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/ui/text/font/o$c;->e:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/ui/text/font/o$c;

    .line 22
    invoke-direct {v0, p0, p5}, Landroidx/compose/ui/text/font/o$c;-><init>(Landroidx/compose/ui/text/font/o;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p5, v0, Landroidx/compose/ui/text/font/o$c;->c:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/ui/text/font/o$c;->e:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-boolean p3, v0, Landroidx/compose/ui/text/font/o$c;->a:Z

    .line 38
    iget-object p1, v0, Landroidx/compose/ui/text/font/o$c;->b:Ljava/lang/Object;

    .line 40
    check-cast p1, Landroidx/compose/ui/text/font/o$b;

    .line 42
    invoke-static {p5}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 48
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p1

    .line 54
    :cond_2
    invoke-static {p5}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 57
    new-instance p5, Landroidx/compose/ui/text/font/o$b;

    .line 59
    invoke-interface {p2}, Landroidx/compose/ui/text/font/d1;->a()Ljava/lang/Object;

    .line 62
    move-result-object p2

    .line 63
    invoke-direct {p5, p1, p2}, Landroidx/compose/ui/text/font/o$b;-><init>(Landroidx/compose/ui/text/font/x;Ljava/lang/Object;)V

    .line 66
    iget-object p1, p0, Landroidx/compose/ui/text/font/o;->d:Landroidx/compose/ui/text/platform/c0;

    .line 68
    monitor-enter p1

    .line 69
    :try_start_0
    iget-object p2, p0, Landroidx/compose/ui/text/font/o;->b:Landroidx/collection/k1;

    .line 71
    invoke-virtual {p2, p5}, Landroidx/collection/k1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    move-result-object p2

    .line 75
    check-cast p2, Landroidx/compose/ui/text/font/o$a;

    .line 77
    if-nez p2, :cond_3

    .line 79
    iget-object p2, p0, Landroidx/compose/ui/text/font/o;->c:Landroidx/collection/r2;

    .line 81
    invoke-virtual {p2, p5}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    move-result-object p2

    .line 85
    check-cast p2, Landroidx/compose/ui/text/font/o$a;

    .line 87
    goto :goto_1

    .line 88
    :catchall_0
    move-exception p2

    .line 89
    goto :goto_5

    .line 90
    :cond_3
    :goto_1
    if-eqz p2, :cond_4

    .line 92
    invoke-virtual {p2}, Landroidx/compose/ui/text/font/o$a;->i()Ljava/lang/Object;

    .line 95
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    monitor-exit p1

    .line 97
    return-object p2

    .line 98
    :cond_4
    :try_start_1
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 100
    monitor-exit p1

    .line 101
    iput-object p5, v0, Landroidx/compose/ui/text/font/o$c;->b:Ljava/lang/Object;

    .line 103
    iput-boolean p3, v0, Landroidx/compose/ui/text/font/o$c;->a:Z

    .line 105
    iput v3, v0, Landroidx/compose/ui/text/font/o$c;->e:I

    .line 107
    invoke-interface {p4, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    move-result-object p1

    .line 111
    if-ne p1, v1, :cond_5

    .line 113
    return-object v1

    .line 114
    :cond_5
    move-object v4, p5

    .line 115
    move-object p5, p1

    .line 116
    move-object p1, v4

    .line 117
    :goto_2
    iget-object p2, p0, Landroidx/compose/ui/text/font/o;->d:Landroidx/compose/ui/text/platform/c0;

    .line 119
    monitor-enter p2

    .line 120
    if-nez p5, :cond_6

    .line 122
    :try_start_2
    iget-object p3, p0, Landroidx/compose/ui/text/font/o;->c:Landroidx/collection/r2;

    .line 124
    iget-object p4, p0, Landroidx/compose/ui/text/font/o;->a:Ljava/lang/Object;

    .line 126
    invoke-static {p4}, Landroidx/compose/ui/text/font/o$a;->a(Ljava/lang/Object;)Landroidx/compose/ui/text/font/o$a;

    .line 129
    move-result-object p4

    .line 130
    invoke-virtual {p3, p1, p4}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 133
    goto :goto_3

    .line 134
    :catchall_1
    move-exception p1

    .line 135
    goto :goto_4

    .line 136
    :cond_6
    if-eqz p3, :cond_7

    .line 138
    iget-object p3, p0, Landroidx/compose/ui/text/font/o;->c:Landroidx/collection/r2;

    .line 140
    invoke-static {p5}, Landroidx/compose/ui/text/font/o$a;->a(Ljava/lang/Object;)Landroidx/compose/ui/text/font/o$a;

    .line 143
    move-result-object p4

    .line 144
    invoke-virtual {p3, p1, p4}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    goto :goto_3

    .line 148
    :cond_7
    iget-object p3, p0, Landroidx/compose/ui/text/font/o;->b:Landroidx/collection/k1;

    .line 150
    invoke-static {p5}, Landroidx/compose/ui/text/font/o$a;->a(Ljava/lang/Object;)Landroidx/compose/ui/text/font/o$a;

    .line 153
    move-result-object p4

    .line 154
    invoke-virtual {p3, p1, p4}, Landroidx/collection/k1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    :goto_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 159
    monitor-exit p2

    .line 160
    return-object p5

    .line 161
    :goto_4
    monitor-exit p2

    .line 162
    throw p1

    .line 163
    :goto_5
    monitor-exit p1

    .line 164
    throw p2
.end method

.method public final h(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 3
    .param p1    # Landroidx/compose/ui/text/font/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/text/font/d1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/text/font/x;",
            "Landroidx/compose/ui/text/font/d1;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/text/font/o;->d:Landroidx/compose/ui/text/platform/c0;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    new-instance v1, Landroidx/compose/ui/text/font/o$b;

    .line 6
    invoke-interface {p2}, Landroidx/compose/ui/text/font/d1;->a()Ljava/lang/Object;

    .line 9
    move-result-object v2

    .line 10
    invoke-direct {v1, p1, v2}, Landroidx/compose/ui/text/font/o$b;-><init>(Landroidx/compose/ui/text/font/x;Ljava/lang/Object;)V

    .line 13
    iget-object v2, p0, Landroidx/compose/ui/text/font/o;->b:Landroidx/collection/k1;

    .line 15
    invoke-virtual {v2, v1}, Landroidx/collection/k1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroidx/compose/ui/text/font/o$a;

    .line 21
    if-nez v2, :cond_0

    .line 23
    iget-object v2, p0, Landroidx/compose/ui/text/font/o;->c:Landroidx/collection/r2;

    .line 25
    invoke-virtual {v2, v1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    move-object v2, v1

    .line 30
    check-cast v2, Landroidx/compose/ui/text/font/o$a;

    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    :goto_0
    if-eqz v2, :cond_1

    .line 37
    invoke-virtual {v2}, Landroidx/compose/ui/text/font/o$a;->i()Ljava/lang/Object;

    .line 40
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    monitor-exit v0

    .line 42
    return-object p1

    .line 43
    :cond_1
    :try_start_1
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    monitor-exit v0

    .line 46
    invoke-interface {p3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 49
    move-result-object p3

    .line 50
    const/4 v0, 0x0

    .line 51
    invoke-virtual {p0, p1, p2, p3, v0}, Landroidx/compose/ui/text/font/o;->e(Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/d1;Ljava/lang/Object;Z)V

    .line 54
    return-object p3

    .line 55
    :goto_1
    monitor-exit v0

    .line 56
    throw p1
.end method
