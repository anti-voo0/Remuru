.class public final Lokhttp3/internal/ws/e$f;
.super Ljava/lang/Object;
.source "RealWebSocket.kt"

# interfaces
.implements Lokhttp3/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/internal/ws/e;->q(Lokhttp3/b0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "okhttp3/internal/ws/e$f",
        "Lokhttp3/f;",
        "Lokhttp3/e;",
        "call",
        "Lokhttp3/f0;",
        "response",
        "",
        "e",
        "(Lokhttp3/e;Lokhttp3/f0;)V",
        "Ljava/io/IOException;",
        "d",
        "(Lokhttp3/e;Ljava/io/IOException;)V",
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


# instance fields
.field final synthetic a:Lokhttp3/internal/ws/e;

.field final synthetic b:Lokhttp3/d0;


# direct methods
.method constructor <init>(Lokhttp3/internal/ws/e;Lokhttp3/d0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lokhttp3/internal/ws/e$f;->a:Lokhttp3/internal/ws/e;

    .line 3
    iput-object p2, p0, Lokhttp3/internal/ws/e$f;->b:Lokhttp3/d0;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public d(Lokhttp3/e;Ljava/io/IOException;)V
    .locals 1
    .param p1    # Lokhttp3/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/io/IOException;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "call"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p1, "e"

    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object p1, p0, Lokhttp3/internal/ws/e$f;->a:Lokhttp3/internal/ws/e;

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, p2, v0}, Lokhttp3/internal/ws/e;->r(Ljava/lang/Exception;Lokhttp3/f0;)V

    .line 17
    return-void
.end method

.method public e(Lokhttp3/e;Lokhttp3/f0;)V
    .locals 3
    .param p1    # Lokhttp3/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lokhttp3/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "call"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p1, "response"

    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p2}, Lokhttp3/f0;->z()Lokhttp3/internal/connection/c;

    .line 14
    move-result-object p1

    .line 15
    :try_start_0
    iget-object v0, p0, Lokhttp3/internal/ws/e$f;->a:Lokhttp3/internal/ws/e;

    .line 17
    invoke-virtual {v0, p2, p1}, Lokhttp3/internal/ws/e;->o(Lokhttp3/f0;Lokhttp3/internal/connection/c;)V

    .line 20
    invoke-virtual {p1}, Lokhttp3/internal/connection/c;->n()Lokhttp3/internal/ws/e$d;

    .line 23
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 24
    sget-object v0, Lokhttp3/internal/ws/f;->g:Lokhttp3/internal/ws/f$a;

    .line 26
    invoke-virtual {p2}, Lokhttp3/f0;->L()Lokhttp3/u;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lokhttp3/internal/ws/f$a;->a(Lokhttp3/u;)Lokhttp3/internal/ws/f;

    .line 33
    move-result-object v0

    .line 34
    iget-object v1, p0, Lokhttp3/internal/ws/e$f;->a:Lokhttp3/internal/ws/e;

    .line 36
    invoke-static {v1, v0}, Lokhttp3/internal/ws/e;->m(Lokhttp3/internal/ws/e;Lokhttp3/internal/ws/f;)V

    .line 39
    iget-object v1, p0, Lokhttp3/internal/ws/e$f;->a:Lokhttp3/internal/ws/e;

    .line 41
    invoke-static {v1, v0}, Lokhttp3/internal/ws/e;->l(Lokhttp3/internal/ws/e;Lokhttp3/internal/ws/f;)Z

    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_0

    .line 47
    iget-object v0, p0, Lokhttp3/internal/ws/e$f;->a:Lokhttp3/internal/ws/e;

    .line 49
    monitor-enter v0

    .line 50
    :try_start_1
    invoke-static {v0}, Lokhttp3/internal/ws/e;->j(Lokhttp3/internal/ws/e;)Ljava/util/ArrayDeque;

    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->clear()V

    .line 57
    const-string v1, "unexpected Sec-WebSocket-Extensions in response header"

    .line 59
    const/16 v2, 0x3f2

    .line 61
    invoke-virtual {v0, v2, v1}, Lokhttp3/internal/ws/e;->b(ILjava/lang/String;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 64
    monitor-exit v0

    .line 65
    goto :goto_0

    .line 66
    :catchall_0
    move-exception p1

    .line 67
    monitor-exit v0

    .line 68
    throw p1

    .line 69
    :cond_0
    :goto_0
    :try_start_2
    new-instance v0, Ljava/lang/StringBuilder;

    .line 71
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 74
    sget-object v1, Lgc/f;->i:Ljava/lang/String;

    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    const-string v1, " WebSocket "

    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    iget-object v1, p0, Lokhttp3/internal/ws/e$f;->b:Lokhttp3/d0;

    .line 86
    invoke-virtual {v1}, Lokhttp3/d0;->q()Lokhttp3/v;

    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1}, Lokhttp3/v;->V()Ljava/lang/String;

    .line 93
    move-result-object v1

    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    move-result-object v0

    .line 101
    iget-object v1, p0, Lokhttp3/internal/ws/e$f;->a:Lokhttp3/internal/ws/e;

    .line 103
    invoke-virtual {v1, v0, p1}, Lokhttp3/internal/ws/e;->t(Ljava/lang/String;Lokhttp3/internal/ws/e$d;)V

    .line 106
    iget-object p1, p0, Lokhttp3/internal/ws/e$f;->a:Lokhttp3/internal/ws/e;

    .line 108
    invoke-virtual {p1}, Lokhttp3/internal/ws/e;->s()Lokhttp3/k0;

    .line 111
    move-result-object p1

    .line 112
    iget-object v0, p0, Lokhttp3/internal/ws/e$f;->a:Lokhttp3/internal/ws/e;

    .line 114
    invoke-virtual {p1, v0, p2}, Lokhttp3/k0;->j(Lokhttp3/j0;Lokhttp3/f0;)V

    .line 117
    iget-object p1, p0, Lokhttp3/internal/ws/e$f;->a:Lokhttp3/internal/ws/e;

    .line 119
    invoke-virtual {p1}, Lokhttp3/internal/ws/e;->v()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 122
    return-void

    .line 123
    :catch_0
    move-exception p1

    .line 124
    iget-object p2, p0, Lokhttp3/internal/ws/e$f;->a:Lokhttp3/internal/ws/e;

    .line 126
    const/4 v0, 0x0

    .line 127
    invoke-virtual {p2, p1, v0}, Lokhttp3/internal/ws/e;->r(Ljava/lang/Exception;Lokhttp3/f0;)V

    .line 130
    goto :goto_1

    .line 131
    :catch_1
    move-exception v0

    .line 132
    iget-object v1, p0, Lokhttp3/internal/ws/e$f;->a:Lokhttp3/internal/ws/e;

    .line 134
    invoke-virtual {v1, v0, p2}, Lokhttp3/internal/ws/e;->r(Ljava/lang/Exception;Lokhttp3/f0;)V

    .line 137
    invoke-static {p2}, Lgc/f;->o(Ljava/io/Closeable;)V

    .line 140
    if-eqz p1, :cond_1

    .line 142
    invoke-virtual {p1}, Lokhttp3/internal/connection/c;->w()V

    .line 145
    :cond_1
    :goto_1
    return-void
.end method
