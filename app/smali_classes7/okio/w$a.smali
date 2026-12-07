.class final Lokio/w$a;
.super Lkotlin/jvm/internal/Lambda;
.source "ForwardingFileSystem.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokio/w;->B(Lokio/s0;Z)Lkotlin/sequences/Sequence;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Lokio/s0;",
        "Lokio/s0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lokio/s0;",
        "it",
        "d",
        "(Lokio/s0;)Lokio/s0;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Lokio/w;


# direct methods
.method constructor <init>(Lokio/w;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lokio/w$a;->b:Lokio/w;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Lokio/s0;)Lokio/s0;
    .locals 2
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "it"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokio/w$a;->b:Lokio/w;

    .line 8
    const-string v1, "listRecursively"

    .line 10
    invoke-virtual {v0, p1, v1}, Lokio/w;->P(Lokio/s0;Ljava/lang/String;)Lokio/s0;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lokio/s0;

    .line 3
    invoke-virtual {p0, p1}, Lokio/w$a;->d(Lokio/s0;)Lokio/s0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
