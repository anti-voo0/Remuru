.class public final Lokhttp3/internal/http2/e$e;
.super Lokhttp3/internal/concurrent/a;
.source "TaskQueue.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/internal/http2/e;->l0(ILokio/n;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n+ 3 Util.kt\nokhttp3/internal/Util\n*L\n1#1,218:1\n939#2:219\n940#2,8:222\n948#2:233\n402#3,2:220\n404#3,3:230\n*S KotlinDebug\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n*L\n939#1:220,2\n939#1:230,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005\u00b8\u0006\u0000"
    }
    d2 = {
        "okhttp3/internal/concurrent/c$b",
        "Lokhttp3/internal/concurrent/a;",
        "",
        "f",
        "()J",
        "okhttp"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n+ 3 Util.kt\nokhttp3/internal/Util\n*L\n1#1,218:1\n939#2:219\n940#2,8:222\n948#2:233\n402#3,2:220\n404#3,3:230\n*S KotlinDebug\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n*L\n939#1:220,2\n939#1:230,3\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic e:Lokhttp3/internal/http2/e;

.field final synthetic f:I

.field final synthetic g:Lokio/l;

.field final synthetic h:I

.field final synthetic i:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLokhttp3/internal/http2/e;ILokio/l;IZ)V
    .locals 0

    .prologue
    .line 1
    iput-object p3, p0, Lokhttp3/internal/http2/e$e;->e:Lokhttp3/internal/http2/e;

    .line 3
    iput p4, p0, Lokhttp3/internal/http2/e$e;->f:I

    .line 5
    iput-object p5, p0, Lokhttp3/internal/http2/e$e;->g:Lokio/l;

    .line 7
    iput p6, p0, Lokhttp3/internal/http2/e$e;->h:I

    .line 9
    iput-boolean p7, p0, Lokhttp3/internal/http2/e$e;->i:Z

    .line 11
    invoke-direct {p0, p1, p2}, Lokhttp3/internal/concurrent/a;-><init>(Ljava/lang/String;Z)V

    .line 14
    return-void
.end method


# virtual methods
.method public f()J
    .locals 5

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lokhttp3/internal/http2/e$e;->e:Lokhttp3/internal/http2/e;

    .line 3
    invoke-static {v0}, Lokhttp3/internal/http2/e;->h(Lokhttp3/internal/http2/e;)Lokhttp3/internal/http2/k;

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lokhttp3/internal/http2/e$e;->f:I

    .line 9
    iget-object v2, p0, Lokhttp3/internal/http2/e$e;->g:Lokio/l;

    .line 11
    iget v3, p0, Lokhttp3/internal/http2/e$e;->h:I

    .line 13
    iget-boolean v4, p0, Lokhttp3/internal/http2/e$e;->i:Z

    .line 15
    invoke-interface {v0, v1, v2, v3, v4}, Lokhttp3/internal/http2/k;->c(ILokio/n;IZ)Z

    .line 18
    iget-object v0, p0, Lokhttp3/internal/http2/e$e;->e:Lokhttp3/internal/http2/e;

    .line 20
    invoke-virtual {v0}, Lokhttp3/internal/http2/e;->d0()Lokhttp3/internal/http2/i;

    .line 23
    move-result-object v0

    .line 24
    iget v1, p0, Lokhttp3/internal/http2/e$e;->f:I

    .line 26
    sget-object v2, Lokhttp3/internal/http2/a;->CANCEL:Lokhttp3/internal/http2/a;

    .line 28
    invoke-virtual {v0, v1, v2}, Lokhttp3/internal/http2/i;->g(ILokhttp3/internal/http2/a;)V

    .line 31
    iget-object v0, p0, Lokhttp3/internal/http2/e$e;->e:Lokhttp3/internal/http2/e;

    .line 33
    monitor-enter v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    :try_start_1
    iget-object v1, p0, Lokhttp3/internal/http2/e$e;->e:Lokhttp3/internal/http2/e;

    .line 36
    invoke-static {v1}, Lokhttp3/internal/http2/e;->c(Lokhttp3/internal/http2/e;)Ljava/util/Set;

    .line 39
    move-result-object v1

    .line 40
    iget v2, p0, Lokhttp3/internal/http2/e$e;->f:I

    .line 42
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object v2

    .line 46
    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    :try_start_2
    monitor-exit v0

    .line 50
    goto :goto_0

    .line 51
    :catchall_0
    move-exception v1

    .line 52
    monitor-exit v0

    .line 53
    throw v1
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 54
    :catch_0
    :goto_0
    const-wide/16 v0, -0x1

    .line 56
    return-wide v0
.end method
