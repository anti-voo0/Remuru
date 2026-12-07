.class Lio/reactivex/internal/subscribers/s;
.super Lio/reactivex/internal/subscribers/o;
.source "QueueDrainSubscriber.java"


# instance fields
.field final p:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 9
    iput-object v0, p0, Lio/reactivex/internal/subscribers/s;->p:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 11
    return-void
.end method
