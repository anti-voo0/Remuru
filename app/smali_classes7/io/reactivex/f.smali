.class public interface abstract Lio/reactivex/f;
.super Ljava/lang/Object;
.source "CompletableObserver.java"


# virtual methods
.method public abstract onComplete()V
.end method

.method public abstract onError(Ljava/lang/Throwable;)V
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lpb/f;
        .end annotation
    .end param
.end method

.method public abstract onSubscribe(Lio/reactivex/disposables/c;)V
    .param p1    # Lio/reactivex/disposables/c;
        .annotation build Lpb/f;
        .end annotation
    .end param
.end method
