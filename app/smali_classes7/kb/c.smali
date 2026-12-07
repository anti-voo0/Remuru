.class public interface abstract Lkb/c;
.super Ljava/lang/Object;
.source "SocketFactory.java"


# virtual methods
.method public abstract a(Ljava/net/ServerSocket;)Ljava/net/Socket;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract b(I)Ljava/net/ServerSocket;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/sand/server/http/HttpException;
        }
    .end annotation
.end method
