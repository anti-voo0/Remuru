.class final Landroidx/work/impl/k1$e;
.super Lkotlin/jvm/internal/Lambda;
.source "WorkerWrapper.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/work/impl/k1;->v(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "",
        "d",
        "(Ljava/lang/Throwable;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/work/c0;

.field final synthetic c:Z

.field final synthetic d:Ljava/lang/String;

.field final synthetic e:Landroidx/work/impl/k1;


# direct methods
.method constructor <init>(Landroidx/work/c0;ZLjava/lang/String;Landroidx/work/impl/k1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/work/impl/k1$e;->b:Landroidx/work/c0;

    .line 3
    iput-boolean p2, p0, Landroidx/work/impl/k1$e;->c:Z

    .line 5
    iput-object p3, p0, Landroidx/work/impl/k1$e;->d:Ljava/lang/String;

    .line 7
    iput-object p4, p0, Landroidx/work/impl/k1$e;->e:Landroidx/work/impl/k1;

    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 13
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Throwable;)V
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/work/impl/WorkerStoppedException;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/work/impl/k1$e;->b:Landroidx/work/c0;

    .line 7
    check-cast p1, Landroidx/work/impl/WorkerStoppedException;

    .line 9
    invoke-virtual {p1}, Landroidx/work/impl/WorkerStoppedException;->a()I

    .line 12
    move-result p1

    .line 13
    invoke-virtual {v0, p1}, Landroidx/work/c0;->v(I)V

    .line 16
    :cond_0
    iget-boolean p1, p0, Landroidx/work/impl/k1$e;->c:Z

    .line 18
    if-eqz p1, :cond_1

    .line 20
    iget-object p1, p0, Landroidx/work/impl/k1$e;->d:Ljava/lang/String;

    .line 22
    if-eqz p1, :cond_1

    .line 24
    iget-object p1, p0, Landroidx/work/impl/k1$e;->e:Landroidx/work/impl/k1;

    .line 26
    invoke-static {p1}, Landroidx/work/impl/k1;->d(Landroidx/work/impl/k1;)Landroidx/work/c;

    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Landroidx/work/c;->n()Landroidx/work/w0;

    .line 33
    move-result-object p1

    .line 34
    iget-object v0, p0, Landroidx/work/impl/k1$e;->d:Ljava/lang/String;

    .line 36
    iget-object v1, p0, Landroidx/work/impl/k1$e;->e:Landroidx/work/impl/k1;

    .line 38
    invoke-virtual {v1}, Landroidx/work/impl/k1;->m()Landroidx/work/impl/model/x;

    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v1}, Landroidx/work/impl/model/x;->hashCode()I

    .line 45
    move-result v1

    .line 46
    invoke-interface {p1, v0, v1}, Landroidx/work/w0;->b(Ljava/lang/String;I)V

    .line 49
    :cond_1
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/work/impl/k1$e;->d(Ljava/lang/Throwable;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
