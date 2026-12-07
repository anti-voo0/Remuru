.class final Lcom/loc/bm$a$a;
.super Ljava/io/FilterOutputStream;
.source "DiskLruCache.java"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/loc/bm$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "a"
.end annotation


# instance fields
.field final synthetic a:Lcom/loc/bm$a;


# direct methods
.method private constructor <init>(Lcom/loc/bm$a;Ljava/io/OutputStream;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/loc/bm$a$a;->a:Lcom/loc/bm$a;

    invoke-direct {p0, p2}, Ljava/io/FilterOutputStream;-><init>(Ljava/io/OutputStream;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/loc/bm$a;Ljava/io/OutputStream;B)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Lcom/loc/bm$a$a;-><init>(Lcom/loc/bm$a;Ljava/io/OutputStream;)V

    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Ljava/io/FilterOutputStream;->out:Ljava/io/OutputStream;

    .line 3
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    iget-object v0, p0, Lcom/loc/bm$a$a;->a:Lcom/loc/bm$a;

    .line 9
    invoke-static {v0}, Lcom/loc/bm$a;->c(Lcom/loc/bm$a;)Z

    .line 12
    return-void
.end method

.method public final flush()V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Ljava/io/FilterOutputStream;->out:Ljava/io/OutputStream;

    .line 3
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-void

    .line 7
    :catch_0
    iget-object v0, p0, Lcom/loc/bm$a$a;->a:Lcom/loc/bm$a;

    .line 9
    invoke-static {v0}, Lcom/loc/bm$a;->c(Lcom/loc/bm$a;)Z

    .line 12
    return-void
.end method

.method public final write(I)V
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Ljava/io/FilterOutputStream;->out:Ljava/io/OutputStream;

    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    iget-object p1, p0, Lcom/loc/bm$a$a;->a:Lcom/loc/bm$a;

    invoke-static {p1}, Lcom/loc/bm$a;->c(Lcom/loc/bm$a;)Z

    return-void
.end method

.method public final write([BII)V
    .locals 1

    .prologue
    .line 2
    :try_start_0
    iget-object v0, p0, Ljava/io/FilterOutputStream;->out:Ljava/io/OutputStream;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/OutputStream;->write([BII)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    iget-object p1, p0, Lcom/loc/bm$a$a;->a:Lcom/loc/bm$a;

    invoke-static {p1}, Lcom/loc/bm$a;->c(Lcom/loc/bm$a;)Z

    return-void
.end method
