.class public final Lio/reactivex/internal/schedulers/s;
.super Lio/reactivex/j0;
.source "TrampolineScheduler.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/schedulers/s$a;,
        Lio/reactivex/internal/schedulers/s$b;,
        Lio/reactivex/internal/schedulers/s$c;
    }
.end annotation


# static fields
.field private static final c:Lio/reactivex/internal/schedulers/s;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/schedulers/s;

    .line 3
    invoke-direct {v0}, Lio/reactivex/j0;-><init>()V

    .line 6
    sput-object v0, Lio/reactivex/internal/schedulers/s;->c:Lio/reactivex/internal/schedulers/s;

    .line 8
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/j0;-><init>()V

    .line 4
    return-void
.end method

.method public static l()Lio/reactivex/internal/schedulers/s;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lio/reactivex/internal/schedulers/s;->c:Lio/reactivex/internal/schedulers/s;

    .line 3
    return-object v0
.end method


# virtual methods
.method public d()Lio/reactivex/j0$c;
    .locals 1
    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/schedulers/s$c;

    .line 3
    invoke-direct {v0}, Lio/reactivex/internal/schedulers/s$c;-><init>()V

    .line 6
    return-object v0
.end method

.method public f(Ljava/lang/Runnable;)Lio/reactivex/disposables/c;
    .locals 0
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lio/reactivex/plugins/a;->b0(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 8
    sget-object p1, Lio/reactivex/internal/disposables/e;->INSTANCE:Lio/reactivex/internal/disposables/e;

    .line 10
    return-object p1
.end method

.method public g(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;
    .locals 0
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lpb/f;
        .end annotation
    .end param
    .annotation build Lpb/f;
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p4, p2, p3}, Ljava/util/concurrent/TimeUnit;->sleep(J)V

    .line 4
    invoke-static {p1}, Lio/reactivex/plugins/a;->b0(Ljava/lang/Runnable;)Ljava/lang/Runnable;

    .line 7
    move-result-object p1

    .line 8
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception p1

    .line 13
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 16
    move-result-object p2

    .line 17
    invoke-virtual {p2}, Ljava/lang/Thread;->interrupt()V

    .line 20
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 23
    :goto_0
    sget-object p1, Lio/reactivex/internal/disposables/e;->INSTANCE:Lio/reactivex/internal/disposables/e;

    .line 25
    return-object p1
.end method
