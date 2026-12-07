.class public final Landroidx/compose/foundation/lazy/layout/b;
.super Ljava/lang/Object;
.source "PrefetchScheduler.android.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/h3;
.implements Landroidx/compose/foundation/lazy/layout/j3;
.implements Landroid/view/View$OnAttachStateChangeListener;
.implements Ljava/lang/Runnable;
.implements Landroid/view/Choreographer$FrameCallback;


# annotations
.annotation build Landroidx/compose/foundation/w2;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/lazy/layout/b$a;,
        Landroidx/compose/foundation/lazy/layout/b$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPrefetchScheduler.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n27#2,5:303\n1#3:308\n*S KotlinDebug\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler\n*L\n158#1:303,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0001\u0018\u0000 \u000b2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u0019\u001dB\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\tJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\tR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001eR\u001a\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010!R\u0016\u0010$\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010#R\u001c\u0010)\u001a\n &*\u0004\u0018\u00010%0%8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010,R\u0016\u0010/\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010#R\u0016\u00102\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u00101\u00a8\u00063"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/b;",
        "Landroidx/compose/foundation/lazy/layout/h3;",
        "Landroidx/compose/foundation/lazy/layout/j3;",
        "Landroid/view/View$OnAttachStateChangeListener;",
        "Ljava/lang/Runnable;",
        "Landroid/view/Choreographer$FrameCallback;",
        "Landroid/view/View;",
        "view",
        "<init>",
        "(Landroid/view/View;)V",
        "",
        "h",
        "()Z",
        "",
        "i",
        "()V",
        "run",
        "",
        "frameTimeNanos",
        "doFrame",
        "(J)V",
        "Landroidx/compose/foundation/lazy/layout/f3;",
        "prefetchRequest",
        "c",
        "(Landroidx/compose/foundation/lazy/layout/f3;)V",
        "b",
        "v",
        "onViewAttachedToWindow",
        "onViewDetachedFromWindow",
        "a",
        "Landroid/view/View;",
        "Ljava/util/PriorityQueue;",
        "Landroidx/compose/foundation/lazy/layout/k3;",
        "Ljava/util/PriorityQueue;",
        "prefetchRequests",
        "Z",
        "prefetchScheduled",
        "Landroid/view/Choreographer;",
        "kotlin.jvm.PlatformType",
        "d",
        "Landroid/view/Choreographer;",
        "choreographer",
        "Landroidx/compose/foundation/lazy/layout/b$b;",
        "e",
        "Landroidx/compose/foundation/lazy/layout/b$b;",
        "scope",
        "f",
        "isActive",
        "g",
        "J",
        "frameStartTimeNanos",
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
        "SMAP\nPrefetchScheduler.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n27#2,5:303\n1#3:308\n*S KotlinDebug\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler\n*L\n158#1:303,5\n*E\n"
    }
.end annotation


# static fields
.field public static final h:Landroidx/compose/foundation/lazy/layout/b$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final i:I = 0x8

.field private static j:J


# instance fields
.field private final a:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/util/PriorityQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/PriorityQueue<",
            "Landroidx/compose/foundation/lazy/layout/k3;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Z

.field private final d:Landroid/view/Choreographer;

.field private final e:Landroidx/compose/foundation/lazy/layout/b$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Z

.field private g:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/layout/b$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/lazy/layout/b;->h:Landroidx/compose/foundation/lazy/layout/b$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/view/View;)V
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/b;->a:Landroid/view/View;

    .line 6
    new-instance v0, Ljava/util/PriorityQueue;

    .line 8
    new-instance v1, Landroidx/compose/foundation/lazy/layout/a;

    .line 10
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 13
    const/16 v2, 0xb

    .line 15
    invoke-direct {v0, v2, v1}, Ljava/util/PriorityQueue;-><init>(ILjava/util/Comparator;)V

    .line 18
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->b:Ljava/util/PriorityQueue;

    .line 20
    invoke-static {}, Landroid/view/Choreographer;->getInstance()Landroid/view/Choreographer;

    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->d:Landroid/view/Choreographer;

    .line 26
    new-instance v0, Landroidx/compose/foundation/lazy/layout/b$b;

    .line 28
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 31
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->e:Landroidx/compose/foundation/lazy/layout/b$b;

    .line 33
    sget-object v0, Landroidx/compose/foundation/lazy/layout/b;->h:Landroidx/compose/foundation/lazy/layout/b$a;

    .line 35
    invoke-static {v0, p1}, Landroidx/compose/foundation/lazy/layout/b$a;->a(Landroidx/compose/foundation/lazy/layout/b$a;Landroid/view/View;)V

    .line 38
    invoke-virtual {p1, p0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 41
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_0

    .line 47
    const/4 p1, 0x1

    .line 48
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/layout/b;->f:Z

    .line 50
    :cond_0
    return-void
.end method

.method public static synthetic d(Landroidx/compose/foundation/lazy/layout/k3;Landroidx/compose/foundation/lazy/layout/k3;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/layout/b;->g(Landroidx/compose/foundation/lazy/layout/k3;Landroidx/compose/foundation/lazy/layout/k3;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic e()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Landroidx/compose/foundation/lazy/layout/b;->j:J

    .line 3
    return-wide v0
.end method

.method public static final synthetic f(J)V
    .locals 0

    .prologue
    .line 1
    sput-wide p0, Landroidx/compose/foundation/lazy/layout/b;->j:J

    .line 3
    return-void
.end method

.method private static final g(Landroidx/compose/foundation/lazy/layout/k3;Landroidx/compose/foundation/lazy/layout/k3;)I
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/foundation/lazy/layout/k3;->c()I

    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/lazy/layout/k3;->c()I

    .line 8
    move-result p0

    .line 9
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private final h()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->e:Landroidx/compose/foundation/lazy/layout/b$b;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/b$b;->a()J

    .line 6
    move-result-wide v0

    .line 7
    const-string v2, "compose:lazy:prefetch:available_time_nanos"

    .line 9
    invoke-static {v2, v0, v1}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 12
    const-wide/16 v2, 0x0

    .line 14
    cmp-long v0, v0, v2

    .line 16
    const/4 v1, 0x1

    .line 17
    if-lez v0, :cond_1

    .line 19
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->b:Ljava/util/PriorityQueue;

    .line 21
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->peek()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 28
    check-cast v0, Landroidx/compose/foundation/lazy/layout/k3;

    .line 30
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/k3;->d()Landroidx/compose/foundation/lazy/layout/f3;

    .line 33
    move-result-object v0

    .line 34
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/b;->e:Landroidx/compose/foundation/lazy/layout/b$b;

    .line 36
    invoke-interface {v0, v2}, Landroidx/compose/foundation/lazy/layout/f3;->d(Landroidx/compose/foundation/lazy/layout/g3;)Z

    .line 39
    move-result v0

    .line 40
    const/4 v2, 0x0

    .line 41
    if-eqz v0, :cond_0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->b:Ljava/util/PriorityQueue;

    .line 46
    invoke-virtual {v0}, Ljava/util/PriorityQueue;->poll()Ljava/lang/Object;

    .line 49
    move v1, v2

    .line 50
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->e:Landroidx/compose/foundation/lazy/layout/b$b;

    .line 52
    invoke-virtual {v0, v2}, Landroidx/compose/foundation/lazy/layout/b$b;->d(Z)V

    .line 55
    :cond_1
    return v1
.end method

.method private final i()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/b;->c:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/b;->c:Z

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->a:Landroid/view/View;

    .line 10
    invoke-virtual {v0, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 13
    :cond_0
    return-void
.end method


# virtual methods
.method public b(Landroidx/compose/foundation/lazy/layout/f3;)V
    .locals 3
    .param p1    # Landroidx/compose/foundation/lazy/layout/f3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->b:Ljava/util/PriorityQueue;

    .line 3
    new-instance v1, Landroidx/compose/foundation/lazy/layout/k3;

    .line 5
    sget-object v2, Landroidx/compose/foundation/lazy/layout/k3;->c:Landroidx/compose/foundation/lazy/layout/k3$a;

    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/foundation/lazy/layout/k3;->a()I

    .line 13
    move-result v2

    .line 14
    invoke-direct {v1, v2, p1}, Landroidx/compose/foundation/lazy/layout/k3;-><init>(ILandroidx/compose/foundation/lazy/layout/f3;)V

    .line 17
    invoke-virtual {v0, v1}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 20
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/b;->i()V

    .line 23
    return-void
.end method

.method public c(Landroidx/compose/foundation/lazy/layout/f3;)V
    .locals 3
    .param p1    # Landroidx/compose/foundation/lazy/layout/f3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->b:Ljava/util/PriorityQueue;

    .line 3
    new-instance v1, Landroidx/compose/foundation/lazy/layout/k3;

    .line 5
    sget-object v2, Landroidx/compose/foundation/lazy/layout/k3;->c:Landroidx/compose/foundation/lazy/layout/k3$a;

    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/foundation/lazy/layout/k3;->b()I

    .line 13
    move-result v2

    .line 14
    invoke-direct {v1, v2, p1}, Landroidx/compose/foundation/lazy/layout/k3;-><init>(ILandroidx/compose/foundation/lazy/layout/f3;)V

    .line 17
    invoke-virtual {v0, v1}, Ljava/util/PriorityQueue;->add(Ljava/lang/Object;)Z

    .line 20
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/b;->i()V

    .line 23
    return-void
.end method

.method public doFrame(J)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/b;->f:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iput-wide p1, p0, Landroidx/compose/foundation/lazy/layout/b;->g:J

    .line 7
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/b;->a:Landroid/view/View;

    .line 9
    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 12
    :cond_0
    return-void
.end method

.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/layout/b;->f:Z

    .line 4
    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Landroidx/compose/foundation/lazy/layout/b;->f:Z

    .line 4
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/b;->a:Landroid/view/View;

    .line 6
    invoke-virtual {p1, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 9
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/b;->d:Landroid/view/Choreographer;

    .line 11
    invoke-virtual {p1, p0}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 14
    return-void
.end method

.method public run()V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->b:Ljava/util/PriorityQueue;

    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_5

    .line 10
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/b;->c:Z

    .line 12
    if-eqz v0, :cond_5

    .line 14
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/b;->f:Z

    .line 16
    if-eqz v0, :cond_5

    .line 18
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->a:Landroid/view/View;

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getWindowVisibility()I

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 26
    goto/16 :goto_3

    .line 28
    :cond_0
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 30
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/b;->a:Landroid/view/View;

    .line 32
    invoke-virtual {v2}, Landroid/view/View;->getDrawingTime()J

    .line 35
    move-result-wide v2

    .line 36
    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 39
    move-result-wide v2

    .line 40
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->e:Landroidx/compose/foundation/lazy/layout/b$b;

    .line 42
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 45
    move-result-wide v4

    .line 46
    const/4 v6, 0x2

    .line 47
    int-to-long v6, v6

    .line 48
    sget-wide v8, Landroidx/compose/foundation/lazy/layout/b;->j:J

    .line 50
    mul-long/2addr v6, v8

    .line 51
    add-long/2addr v6, v2

    .line 52
    cmp-long v4, v4, v6

    .line 54
    if-lez v4, :cond_1

    .line 56
    const/4 v4, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    move v4, v1

    .line 59
    :goto_0
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/lazy/layout/b$b;->d(Z)V

    .line 62
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->e:Landroidx/compose/foundation/lazy/layout/b$b;

    .line 64
    iget-wide v4, p0, Landroidx/compose/foundation/lazy/layout/b;->g:J

    .line 66
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 69
    move-result-wide v2

    .line 70
    sget-wide v4, Landroidx/compose/foundation/lazy/layout/b;->j:J

    .line 72
    add-long/2addr v2, v4

    .line 73
    invoke-virtual {v0, v2, v3}, Landroidx/compose/foundation/lazy/layout/b$b;->e(J)V

    .line 76
    move v0, v1

    .line 77
    :goto_1
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/b;->b:Ljava/util/PriorityQueue;

    .line 79
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 82
    move-result v2

    .line 83
    if-nez v2, :cond_3

    .line 85
    if-nez v0, :cond_3

    .line 87
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->e:Landroidx/compose/foundation/lazy/layout/b$b;

    .line 89
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/layout/b$b;->c()Z

    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_2

    .line 95
    const-string v0, "compose:lazy:prefetch:idle_frame"

    .line 97
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 100
    :try_start_0
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/b;->h()Z

    .line 103
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 107
    goto :goto_1

    .line 108
    :catchall_0
    move-exception v0

    .line 109
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 112
    throw v0

    .line 113
    :cond_2
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/b;->h()Z

    .line 116
    move-result v0

    .line 117
    goto :goto_1

    .line 118
    :cond_3
    if-eqz v0, :cond_4

    .line 120
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/b;->d:Landroid/view/Choreographer;

    .line 122
    invoke-virtual {v0, p0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    .line 125
    goto :goto_2

    .line 126
    :cond_4
    iput-boolean v1, p0, Landroidx/compose/foundation/lazy/layout/b;->c:Z

    .line 128
    :goto_2
    const-string v0, "compose:lazy:prefetch:available_time_nanos"

    .line 130
    const-wide/16 v1, 0x0

    .line 132
    invoke-static {v0, v1, v2}, Landroidx/compose/ui/util/b;->b(Ljava/lang/String;J)V

    .line 135
    return-void

    .line 136
    :cond_5
    :goto_3
    iput-boolean v1, p0, Landroidx/compose/foundation/lazy/layout/b;->c:Z

    .line 138
    return-void
.end method
