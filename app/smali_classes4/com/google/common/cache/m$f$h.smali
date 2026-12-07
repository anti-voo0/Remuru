.class final enum Lcom/google/common/cache/m$f$h;
.super Lcom/google/common/cache/m$f;
.source "LocalCache.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/cache/m$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4010
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            "$enum$name",
            "$enum$ordinal"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method


# virtual methods
.method c(Lcom/google/common/cache/m$r;Lcom/google/common/cache/t;Lcom/google/common/cache/t;Ljava/lang/Object;)Lcom/google/common/cache/t;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "segment",
            "original",
            "newNext",
            "key"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/common/cache/m$r<",
            "TK;TV;>;",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;TK;)",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Lcom/google/common/cache/m$f;->c(Lcom/google/common/cache/m$r;Lcom/google/common/cache/t;Lcom/google/common/cache/t;Ljava/lang/Object;)Lcom/google/common/cache/t;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p2, p1}, Lcom/google/common/cache/m$f;->b(Lcom/google/common/cache/t;Lcom/google/common/cache/t;)V

    .line 8
    invoke-virtual {p0, p2, p1}, Lcom/google/common/cache/m$f;->d(Lcom/google/common/cache/t;Lcom/google/common/cache/t;)V

    .line 11
    return-object p1
.end method

.method f(Lcom/google/common/cache/m$r;Ljava/lang/Object;ILcom/google/common/cache/t;)Lcom/google/common/cache/t;
    .locals 1
    .param p4    # Lcom/google/common/cache/t;
        .annotation runtime Ltb/a;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "segment",
            "key",
            "hash",
            "next"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/google/common/cache/m$r<",
            "TK;TV;>;TK;I",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;)",
            "Lcom/google/common/cache/t<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/cache/m$d0;

    .line 3
    iget-object p1, p1, Lcom/google/common/cache/m$r;->h:Ljava/lang/ref/ReferenceQueue;

    .line 5
    invoke-direct {v0, p1, p2, p3, p4}, Lcom/google/common/cache/m$d0;-><init>(Ljava/lang/ref/ReferenceQueue;Ljava/lang/Object;ILcom/google/common/cache/t;)V

    .line 8
    return-object v0
.end method
