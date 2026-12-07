.class public final Lcom/bumptech/glide/disklrucache/a$c;
.super Ljava/lang/Object;
.source "DiskLruCache.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/bumptech/glide/disklrucache/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field private final a:Lcom/bumptech/glide/disklrucache/a$d;

.field private final b:[Z

.field private c:Z

.field final synthetic d:Lcom/bumptech/glide/disklrucache/a;


# direct methods
.method private constructor <init>(Lcom/bumptech/glide/disklrucache/a;Lcom/bumptech/glide/disklrucache/a$d;)V
    .locals 0

    .prologue
    .line 2
    iput-object p1, p0, Lcom/bumptech/glide/disklrucache/a$c;->d:Lcom/bumptech/glide/disklrucache/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Lcom/bumptech/glide/disklrucache/a$c;->a:Lcom/bumptech/glide/disklrucache/a$d;

    .line 4
    invoke-static {p2}, Lcom/bumptech/glide/disklrucache/a$d;->e(Lcom/bumptech/glide/disklrucache/a$d;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lcom/bumptech/glide/disklrucache/a;->d(Lcom/bumptech/glide/disklrucache/a;)I

    move-result p1

    new-array p1, p1, [Z

    :goto_0
    iput-object p1, p0, Lcom/bumptech/glide/disklrucache/a$c;->b:[Z

    return-void
.end method

.method synthetic constructor <init>(Lcom/bumptech/glide/disklrucache/a;Lcom/bumptech/glide/disklrucache/a$d;Lcom/bumptech/glide/disklrucache/a$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/bumptech/glide/disklrucache/a$c;-><init>(Lcom/bumptech/glide/disklrucache/a;Lcom/bumptech/glide/disklrucache/a$d;)V

    return-void
.end method

.method static synthetic c(Lcom/bumptech/glide/disklrucache/a$c;)Lcom/bumptech/glide/disklrucache/a$d;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/bumptech/glide/disklrucache/a$c;->a:Lcom/bumptech/glide/disklrucache/a$d;

    .line 3
    return-object p0
.end method

.method static synthetic d(Lcom/bumptech/glide/disklrucache/a$c;)[Z
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/bumptech/glide/disklrucache/a$c;->b:[Z

    .line 3
    return-object p0
.end method

.method private h(I)Ljava/io/InputStream;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/disklrucache/a$c;->d:Lcom/bumptech/glide/disklrucache/a;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/disklrucache/a$c;->a:Lcom/bumptech/glide/disklrucache/a$d;

    .line 6
    invoke-static {v1}, Lcom/bumptech/glide/disklrucache/a$d;->g(Lcom/bumptech/glide/disklrucache/a$d;)Lcom/bumptech/glide/disklrucache/a$c;

    .line 9
    move-result-object v1

    .line 10
    if-ne v1, p0, :cond_1

    .line 12
    iget-object v1, p0, Lcom/bumptech/glide/disklrucache/a$c;->a:Lcom/bumptech/glide/disklrucache/a$d;

    .line 14
    invoke-static {v1}, Lcom/bumptech/glide/disklrucache/a$d;->e(Lcom/bumptech/glide/disklrucache/a$d;)Z

    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    if-nez v1, :cond_0

    .line 21
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    return-object v2

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    :try_start_1
    new-instance v1, Ljava/io/FileInputStream;

    .line 27
    iget-object v3, p0, Lcom/bumptech/glide/disklrucache/a$c;->a:Lcom/bumptech/glide/disklrucache/a$d;

    .line 29
    iget-object v3, v3, Lcom/bumptech/glide/disklrucache/a$d;->c:[Ljava/io/File;

    .line 31
    aget-object p1, v3, p1

    .line 33
    invoke-direct {v1, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    :try_start_2
    monitor-exit v0

    .line 37
    return-object v1

    .line 38
    :catch_0
    monitor-exit v0

    .line 39
    return-object v2

    .line 40
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 42
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 45
    throw p1

    .line 46
    :goto_0
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    throw p1
.end method


# virtual methods
.method public a()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/disklrucache/a$c;->d:Lcom/bumptech/glide/disklrucache/a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p0, v1}, Lcom/bumptech/glide/disklrucache/a;->g(Lcom/bumptech/glide/disklrucache/a;Lcom/bumptech/glide/disklrucache/a$c;Z)V

    .line 7
    return-void
.end method

.method public b()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/bumptech/glide/disklrucache/a$c;->c:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/bumptech/glide/disklrucache/a$c;->a()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    :catch_0
    :cond_0
    return-void
.end method

.method public e()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/disklrucache/a$c;->d:Lcom/bumptech/glide/disklrucache/a;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, p0, v1}, Lcom/bumptech/glide/disklrucache/a;->g(Lcom/bumptech/glide/disklrucache/a;Lcom/bumptech/glide/disklrucache/a$c;Z)V

    .line 7
    iput-boolean v1, p0, Lcom/bumptech/glide/disklrucache/a$c;->c:Z

    .line 9
    return-void
.end method

.method public f(I)Ljava/io/File;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/bumptech/glide/disklrucache/a$c;->d:Lcom/bumptech/glide/disklrucache/a;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/bumptech/glide/disklrucache/a$c;->a:Lcom/bumptech/glide/disklrucache/a$d;

    .line 6
    invoke-static {v1}, Lcom/bumptech/glide/disklrucache/a$d;->g(Lcom/bumptech/glide/disklrucache/a$d;)Lcom/bumptech/glide/disklrucache/a$c;

    .line 9
    move-result-object v1

    .line 10
    if-ne v1, p0, :cond_2

    .line 12
    iget-object v1, p0, Lcom/bumptech/glide/disklrucache/a$c;->a:Lcom/bumptech/glide/disklrucache/a$d;

    .line 14
    invoke-static {v1}, Lcom/bumptech/glide/disklrucache/a$d;->e(Lcom/bumptech/glide/disklrucache/a$d;)Z

    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_0

    .line 20
    iget-object v1, p0, Lcom/bumptech/glide/disklrucache/a$c;->b:[Z

    .line 22
    const/4 v2, 0x1

    .line 23
    aput-boolean v2, v1, p1

    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    iget-object v1, p0, Lcom/bumptech/glide/disklrucache/a$c;->a:Lcom/bumptech/glide/disklrucache/a$d;

    .line 30
    iget-object v1, v1, Lcom/bumptech/glide/disklrucache/a$d;->d:[Ljava/io/File;

    .line 32
    aget-object p1, v1, p1

    .line 34
    iget-object v1, p0, Lcom/bumptech/glide/disklrucache/a$c;->d:Lcom/bumptech/glide/disklrucache/a;

    .line 36
    invoke-static {v1}, Lcom/bumptech/glide/disklrucache/a;->f(Lcom/bumptech/glide/disklrucache/a;)Ljava/io/File;

    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_1

    .line 46
    iget-object v1, p0, Lcom/bumptech/glide/disklrucache/a$c;->d:Lcom/bumptech/glide/disklrucache/a;

    .line 48
    invoke-static {v1}, Lcom/bumptech/glide/disklrucache/a;->f(Lcom/bumptech/glide/disklrucache/a;)Ljava/io/File;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 55
    :cond_1
    monitor-exit v0

    .line 56
    return-object p1

    .line 57
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 59
    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 62
    throw p1

    .line 63
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    throw p1
.end method

.method public g(I)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/bumptech/glide/disklrucache/a$c;->h(I)Ljava/io/InputStream;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-static {p1}, Lcom/bumptech/glide/disklrucache/a;->c(Ljava/io/InputStream;)Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public i(ILjava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/io/FileOutputStream;

    .line 4
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/disklrucache/a$c;->f(I)Ljava/io/File;

    .line 7
    move-result-object p1

    .line 8
    invoke-direct {v1, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 11
    new-instance p1, Ljava/io/OutputStreamWriter;

    .line 13
    sget-object v2, Lcom/bumptech/glide/disklrucache/c;->b:Ljava/nio/charset/Charset;

    .line 15
    invoke-direct {p1, v1, v2}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 18
    :try_start_1
    invoke-virtual {p1, p2}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    invoke-static {p1}, Lcom/bumptech/glide/disklrucache/c;->a(Ljava/io/Closeable;)V

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception p2

    .line 26
    move-object v0, p1

    .line 27
    goto :goto_0

    .line 28
    :catchall_1
    move-exception p2

    .line 29
    :goto_0
    invoke-static {v0}, Lcom/bumptech/glide/disklrucache/c;->a(Ljava/io/Closeable;)V

    .line 32
    throw p2
.end method
