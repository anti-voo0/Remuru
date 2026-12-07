.class final Lio/reactivex/internal/operators/flowable/t1$p;
.super Ljava/lang/Object;
.source "FlowableInternalHelper.java"

# interfaces
.implements Lqb/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/t1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "p"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lqb/o<",
        "Ljava/util/List<",
        "Lorg/reactivestreams/u<",
        "+TT;>;>;",
        "Lorg/reactivestreams/u<",
        "+TR;>;>;"
    }
.end annotation


# instance fields
.field private final a:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lqb/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/t1$p;->a:Lqb/o;

    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)Lorg/reactivestreams/u;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lorg/reactivestreams/u<",
            "+TT;>;>;)",
            "Lorg/reactivestreams/u<",
            "+TR;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/t1$p;->a:Lqb/o;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 7
    move-result v2

    .line 8
    invoke-static {p1, v0, v1, v2}, Lio/reactivex/l;->zipIterable(Ljava/lang/Iterable;Lqb/o;ZI)Lio/reactivex/l;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Ljava/util/List;

    .line 3
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/t1$p;->a(Ljava/util/List;)Lorg/reactivestreams/u;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
