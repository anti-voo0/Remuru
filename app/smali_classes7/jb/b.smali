.class public Ljb/b;
.super Ljava/lang/Object;
.source "DefaultAuthorizer.java"

# interfaces
.implements Ljb/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Lcom/sand/server/http/query/f;Lcom/sand/server/http/query/h;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/sand/server/http/HttpException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public b(Lcom/sand/server/http/query/f;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public c(Lcom/sand/server/http/query/h;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/sand/server/http/HttpException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "{\"err\": \"Request Denied.\"}"

    .line 3
    const-string v1, "text/javascript; charset=UTF-8"

    .line 5
    invoke-static {p1, v0, v1}, Lcom/sand/server/http/query/o;->d(Lcom/sand/server/http/query/h;Ljava/lang/String;Ljava/lang/String;)Z

    .line 8
    return-void
.end method
