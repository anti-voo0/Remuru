.class public interface abstract Lcom/google/firebase/concurrent/k0;
.super Ljava/lang/Object;
.source "PausableScheduledExecutorService.java"

# interfaces
.implements Ljava/util/concurrent/ScheduledExecutorService;
.implements Lcom/google/firebase/concurrent/g0;
.implements Ljava/lang/AutoCloseable;


# virtual methods
.method public synthetic close()V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/activity/d1;->a(Ljava/util/concurrent/ExecutorService;)V

    .line 4
    return-void
.end method
