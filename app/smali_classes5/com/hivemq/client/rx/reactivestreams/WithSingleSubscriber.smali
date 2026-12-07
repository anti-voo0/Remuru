.class public interface abstract Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;
.super Ljava/lang/Object;
.source "WithSingleSubscriber.java"

# interfaces
.implements Lorg/reactivestreams/v;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "S:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lorg/reactivestreams/v<",
        "TT;>;"
    }
.end annotation


# virtual methods
.method public abstract onSingle(Ljava/lang/Object;)V
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation
.end method
