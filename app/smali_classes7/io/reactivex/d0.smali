.class public interface abstract Lio/reactivex/d0;
.super Ljava/lang/Object;
.source "ObservableEmitter.java"

# interfaces
.implements Lio/reactivex/k;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lio/reactivex/k<",
        "TT;>;"
    }
.end annotation


# virtual methods
.method public abstract a(Lqb/f;)V
    .param p1    # Lqb/f;
        .annotation build Lpb/g;
        .end annotation
    .end param
.end method

.method public abstract b(Ljava/lang/Throwable;)Z
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lpb/f;
        .end annotation
    .end param
.end method

.method public abstract c(Lio/reactivex/disposables/c;)V
    .param p1    # Lio/reactivex/disposables/c;
        .annotation build Lpb/g;
        .end annotation
    .end param
.end method

.method public abstract isDisposed()Z
.end method

.method public abstract serialize()Lio/reactivex/d0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/d0<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lpb/f;
    .end annotation
.end method
