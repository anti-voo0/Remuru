.class Lcom/squareup/okhttp/internal/c;
.super Lokio/x;
.source "FaultHidingSink.java"


# instance fields
.field private b:Z


# direct methods
.method public constructor <init>(Lokio/a1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lokio/x;-><init>(Lokio/a1;)V

    .line 4
    return-void
.end method


# virtual methods
.method protected c(Ljava/io/IOException;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/internal/c;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-super {p0}, Lokio/x;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-void

    .line 10
    :catch_0
    move-exception v0

    .line 11
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, p0, Lcom/squareup/okhttp/internal/c;->b:Z

    .line 14
    invoke-virtual {p0, v0}, Lcom/squareup/okhttp/internal/c;->c(Ljava/io/IOException;)V

    .line 17
    :goto_0
    return-void
.end method

.method public flush()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/internal/c;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-super {p0}, Lokio/x;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    return-void

    .line 10
    :catch_0
    move-exception v0

    .line 11
    const/4 v1, 0x1

    .line 12
    iput-boolean v1, p0, Lcom/squareup/okhttp/internal/c;->b:Z

    .line 14
    invoke-virtual {p0, v0}, Lcom/squareup/okhttp/internal/c;->c(Ljava/io/IOException;)V

    .line 17
    :goto_0
    return-void
.end method

.method public m3(Lokio/l;J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/internal/c;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p1, p2, p3}, Lokio/l;->skip(J)V

    .line 8
    return-void

    .line 9
    :cond_0
    :try_start_0
    invoke-super {p0, p1, p2, p3}, Lokio/x;->m3(Lokio/l;J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 12
    return-void

    .line 13
    :catch_0
    move-exception p1

    .line 14
    const/4 p2, 0x1

    .line 15
    iput-boolean p2, p0, Lcom/squareup/okhttp/internal/c;->b:Z

    .line 17
    invoke-virtual {p0, p1}, Lcom/squareup/okhttp/internal/c;->c(Ljava/io/IOException;)V

    .line 20
    return-void
.end method
