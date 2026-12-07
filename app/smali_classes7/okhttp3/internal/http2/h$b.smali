.class public final Lokhttp3/internal/http2/h$b;
.super Ljava/lang/Object;
.source "Http2Stream.kt"

# interfaces
.implements Lokio/a1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/internal/http2/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nHttp2Stream.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream$FramingSink\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,688:1\n615#2,4:689\n615#2,4:693\n615#2,4:697\n*S KotlinDebug\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream$FramingSink\n*L\n528#1:689,4\n573#1:693,4\n589#1:697,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0080\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\"\u0004\u0008\u0019\u0010\tR\u0014\u0010\u001c\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"R\"\u0010%\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010\u0016\u001a\u0004\u0008\u001a\u0010\u0018\"\u0004\u0008$\u0010\t\u00a8\u0006&"
    }
    d2 = {
        "Lokhttp3/internal/http2/h$b;",
        "Lokio/a1;",
        "",
        "finished",
        "<init>",
        "(Lokhttp3/internal/http2/h;Z)V",
        "outFinishedOnLastFrame",
        "",
        "a",
        "(Z)V",
        "Lokio/l;",
        "source",
        "",
        "byteCount",
        "m3",
        "(Lokio/l;J)V",
        "flush",
        "()V",
        "Lokio/f1;",
        "I",
        "()Lokio/f1;",
        "close",
        "Z",
        "c",
        "()Z",
        "f",
        "b",
        "Lokio/l;",
        "sendBuffer",
        "Lokhttp3/u;",
        "Lokhttp3/u;",
        "d",
        "()Lokhttp3/u;",
        "g",
        "(Lokhttp3/u;)V",
        "trailers",
        "e",
        "closed",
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
        "SMAP\nHttp2Stream.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream$FramingSink\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,688:1\n615#2,4:689\n615#2,4:693\n615#2,4:697\n*S KotlinDebug\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream$FramingSink\n*L\n528#1:689,4\n573#1:693,4\n589#1:697,4\n*E\n"
    }
.end annotation


# instance fields
.field private a:Z

.field private final b:Lokio/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Lokhttp3/u;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private d:Z

.field final synthetic e:Lokhttp3/internal/http2/h;


# direct methods
.method public constructor <init>(Lokhttp3/internal/http2/h;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-boolean p2, p0, Lokhttp3/internal/http2/h$b;->a:Z

    .line 3
    new-instance p1, Lokio/l;

    invoke-direct {p1}, Lokio/l;-><init>()V

    iput-object p1, p0, Lokhttp3/internal/http2/h$b;->b:Lokio/l;

    return-void
.end method

.method public synthetic constructor <init>(Lokhttp3/internal/http2/h;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    const/4 p2, 0x0

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2}, Lokhttp3/internal/http2/h$b;-><init>(Lokhttp3/internal/http2/h;Z)V

    return-void
.end method

.method private final a(Z)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v1, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->u()Lokhttp3/internal/http2/h$d;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lokio/j;->A()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    :goto_0
    :try_start_1
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->t()J

    .line 14
    move-result-wide v2

    .line 15
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->s()J

    .line 18
    move-result-wide v4

    .line 19
    cmp-long v0, v2, v4

    .line 21
    if-ltz v0, :cond_0

    .line 23
    iget-boolean v0, p0, Lokhttp3/internal/http2/h$b;->a:Z

    .line 25
    if-nez v0, :cond_0

    .line 27
    iget-boolean v0, p0, Lokhttp3/internal/http2/h$b;->d:Z

    .line 29
    if-nez v0, :cond_0

    .line 31
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->i()Lokhttp3/internal/http2/a;

    .line 34
    move-result-object v0

    .line 35
    if-nez v0, :cond_0

    .line 37
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->J()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    move-object p1, v0

    .line 43
    goto :goto_3

    .line 44
    :cond_0
    :try_start_2
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->u()Lokhttp3/internal/http2/h$d;

    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0}, Lokhttp3/internal/http2/h$d;->I()V

    .line 51
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->c()V

    .line 54
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->s()J

    .line 57
    move-result-wide v2

    .line 58
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->t()J

    .line 61
    move-result-wide v4

    .line 62
    sub-long/2addr v2, v4

    .line 63
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->b:Lokio/l;

    .line 65
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 68
    move-result-wide v4

    .line 69
    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    .line 72
    move-result-wide v10

    .line 73
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->t()J

    .line 76
    move-result-wide v2

    .line 77
    add-long/2addr v2, v10

    .line 78
    invoke-virtual {v1, v2, v3}, Lokhttp3/internal/http2/h;->G(J)V

    .line 81
    if-eqz p1, :cond_1

    .line 83
    iget-object p1, p0, Lokhttp3/internal/http2/h$b;->b:Lokio/l;

    .line 85
    invoke-virtual {p1}, Lokio/l;->size()J

    .line 88
    move-result-wide v2

    .line 89
    cmp-long p1, v10, v2

    .line 91
    if-nez p1, :cond_1

    .line 93
    const/4 p1, 0x1

    .line 94
    :goto_1
    move v8, p1

    .line 95
    goto :goto_2

    .line 96
    :catchall_1
    move-exception v0

    .line 97
    move-object p1, v0

    .line 98
    goto :goto_4

    .line 99
    :cond_1
    const/4 p1, 0x0

    .line 100
    goto :goto_1

    .line 101
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 103
    monitor-exit v1

    .line 104
    iget-object p1, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 106
    invoke-virtual {p1}, Lokhttp3/internal/http2/h;->u()Lokhttp3/internal/http2/h$d;

    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p1}, Lokio/j;->A()V

    .line 113
    :try_start_3
    iget-object p1, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 115
    invoke-virtual {p1}, Lokhttp3/internal/http2/h;->h()Lokhttp3/internal/http2/e;

    .line 118
    move-result-object v6

    .line 119
    iget-object p1, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 121
    invoke-virtual {p1}, Lokhttp3/internal/http2/h;->k()I

    .line 124
    move-result v7

    .line 125
    iget-object v9, p0, Lokhttp3/internal/http2/h$b;->b:Lokio/l;

    .line 127
    invoke-virtual/range {v6 .. v11}, Lokhttp3/internal/http2/e;->W0(IZLokio/l;J)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 130
    iget-object p1, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 132
    invoke-virtual {p1}, Lokhttp3/internal/http2/h;->u()Lokhttp3/internal/http2/h$d;

    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p1}, Lokhttp3/internal/http2/h$d;->I()V

    .line 139
    return-void

    .line 140
    :catchall_2
    move-exception v0

    .line 141
    move-object p1, v0

    .line 142
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 144
    invoke-virtual {v0}, Lokhttp3/internal/http2/h;->u()Lokhttp3/internal/http2/h$d;

    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {v0}, Lokhttp3/internal/http2/h$d;->I()V

    .line 151
    throw p1

    .line 152
    :goto_3
    :try_start_4
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->u()Lokhttp3/internal/http2/h$d;

    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {v0}, Lokhttp3/internal/http2/h$d;->I()V

    .line 159
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 160
    :goto_4
    monitor-exit v1

    .line 161
    throw p1
.end method


# virtual methods
.method public I()Lokio/f1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 3
    invoke-virtual {v0}, Lokhttp3/internal/http2/h;->u()Lokhttp3/internal/http2/h$d;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lokhttp3/internal/http2/h$b;->d:Z

    .line 3
    return v0
.end method

.method public final c()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lokhttp3/internal/http2/h$b;->a:Z

    .line 3
    return v0
.end method

.method public close()V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 3
    sget-boolean v1, Lgc/f;->h:Z

    .line 5
    if-eqz v1, :cond_1

    .line 7
    invoke-static {v0}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v1, Ljava/lang/AssertionError;

    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    const-string v3, "Thread "

    .line 20
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    const-string v3, " MUST NOT hold lock on "

    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 49
    throw v1

    .line 50
    :cond_1
    :goto_0
    iget-object v1, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 52
    monitor-enter v1

    .line 53
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/internal/http2/h$b;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 55
    if-eqz v0, :cond_2

    .line 57
    monitor-exit v1

    .line 58
    return-void

    .line 59
    :cond_2
    :try_start_1
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->i()Lokhttp3/internal/http2/a;

    .line 62
    move-result-object v0

    .line 63
    const/4 v2, 0x0

    .line 64
    const/4 v3, 0x1

    .line 65
    if-nez v0, :cond_3

    .line 67
    move v0, v3

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    move v0, v2

    .line 70
    :goto_1
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 72
    monitor-exit v1

    .line 73
    iget-object v1, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 75
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->p()Lokhttp3/internal/http2/h$b;

    .line 78
    move-result-object v1

    .line 79
    iget-boolean v1, v1, Lokhttp3/internal/http2/h$b;->a:Z

    .line 81
    if-nez v1, :cond_8

    .line 83
    iget-object v1, p0, Lokhttp3/internal/http2/h$b;->b:Lokio/l;

    .line 85
    invoke-virtual {v1}, Lokio/l;->size()J

    .line 88
    move-result-wide v4

    .line 89
    const-wide/16 v6, 0x0

    .line 91
    cmp-long v1, v4, v6

    .line 93
    if-lez v1, :cond_4

    .line 95
    move v1, v3

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    move v1, v2

    .line 98
    :goto_2
    iget-object v4, p0, Lokhttp3/internal/http2/h$b;->c:Lokhttp3/u;

    .line 100
    if-eqz v4, :cond_6

    .line 102
    :goto_3
    iget-object v1, p0, Lokhttp3/internal/http2/h$b;->b:Lokio/l;

    .line 104
    invoke-virtual {v1}, Lokio/l;->size()J

    .line 107
    move-result-wide v4

    .line 108
    cmp-long v1, v4, v6

    .line 110
    if-lez v1, :cond_5

    .line 112
    invoke-direct {p0, v2}, Lokhttp3/internal/http2/h$b;->a(Z)V

    .line 115
    goto :goto_3

    .line 116
    :cond_5
    iget-object v1, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 118
    invoke-virtual {v1}, Lokhttp3/internal/http2/h;->h()Lokhttp3/internal/http2/e;

    .line 121
    move-result-object v1

    .line 122
    iget-object v2, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 124
    invoke-virtual {v2}, Lokhttp3/internal/http2/h;->k()I

    .line 127
    move-result v2

    .line 128
    iget-object v4, p0, Lokhttp3/internal/http2/h$b;->c:Lokhttp3/u;

    .line 130
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 133
    invoke-static {v4}, Lgc/f;->b0(Lokhttp3/u;)Ljava/util/List;

    .line 136
    move-result-object v4

    .line 137
    invoke-virtual {v1, v2, v0, v4}, Lokhttp3/internal/http2/e;->b1(IZLjava/util/List;)V

    .line 140
    goto :goto_5

    .line 141
    :cond_6
    if-eqz v1, :cond_7

    .line 143
    :goto_4
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->b:Lokio/l;

    .line 145
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 148
    move-result-wide v0

    .line 149
    cmp-long v0, v0, v6

    .line 151
    if-lez v0, :cond_8

    .line 153
    invoke-direct {p0, v3}, Lokhttp3/internal/http2/h$b;->a(Z)V

    .line 156
    goto :goto_4

    .line 157
    :cond_7
    if-eqz v0, :cond_8

    .line 159
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 161
    invoke-virtual {v0}, Lokhttp3/internal/http2/h;->h()Lokhttp3/internal/http2/e;

    .line 164
    move-result-object v4

    .line 165
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 167
    invoke-virtual {v0}, Lokhttp3/internal/http2/h;->k()I

    .line 170
    move-result v5

    .line 171
    const/4 v7, 0x0

    .line 172
    const-wide/16 v8, 0x0

    .line 174
    const/4 v6, 0x1

    .line 175
    invoke-virtual/range {v4 .. v9}, Lokhttp3/internal/http2/e;->W0(IZLokio/l;J)V

    .line 178
    :cond_8
    :goto_5
    iget-object v1, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 180
    monitor-enter v1

    .line 181
    :try_start_2
    iput-boolean v3, p0, Lokhttp3/internal/http2/h$b;->d:Z

    .line 183
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 185
    monitor-exit v1

    .line 186
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 188
    invoke-virtual {v0}, Lokhttp3/internal/http2/h;->h()Lokhttp3/internal/http2/e;

    .line 191
    move-result-object v0

    .line 192
    invoke-virtual {v0}, Lokhttp3/internal/http2/e;->flush()V

    .line 195
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 197
    invoke-virtual {v0}, Lokhttp3/internal/http2/h;->b()V

    .line 200
    return-void

    .line 201
    :catchall_0
    move-exception v0

    .line 202
    monitor-exit v1

    .line 203
    throw v0

    .line 204
    :catchall_1
    move-exception v0

    .line 205
    monitor-exit v1

    .line 206
    throw v0
.end method

.method public final d()Lokhttp3/u;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->c:Lokhttp3/u;

    .line 3
    return-object v0
.end method

.method public final e(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lokhttp3/internal/http2/h$b;->d:Z

    .line 3
    return-void
.end method

.method public final f(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lokhttp3/internal/http2/h$b;->a:Z

    .line 3
    return-void
.end method

.method public flush()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 3
    sget-boolean v1, Lgc/f;->h:Z

    .line 5
    if-eqz v1, :cond_1

    .line 7
    invoke-static {v0}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v1, Ljava/lang/AssertionError;

    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 18
    const-string v3, "Thread "

    .line 20
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 23
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    const-string v3, " MUST NOT hold lock on "

    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 49
    throw v1

    .line 50
    :cond_1
    :goto_0
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 52
    monitor-enter v0

    .line 53
    :try_start_0
    invoke-virtual {v0}, Lokhttp3/internal/http2/h;->c()V

    .line 56
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 58
    monitor-exit v0

    .line 59
    :goto_1
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->b:Lokio/l;

    .line 61
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 64
    move-result-wide v0

    .line 65
    const-wide/16 v2, 0x0

    .line 67
    cmp-long v0, v0, v2

    .line 69
    if-lez v0, :cond_2

    .line 71
    const/4 v0, 0x0

    .line 72
    invoke-direct {p0, v0}, Lokhttp3/internal/http2/h$b;->a(Z)V

    .line 75
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 77
    invoke-virtual {v0}, Lokhttp3/internal/http2/h;->h()Lokhttp3/internal/http2/e;

    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Lokhttp3/internal/http2/e;->flush()V

    .line 84
    goto :goto_1

    .line 85
    :cond_2
    return-void

    .line 86
    :catchall_0
    move-exception v1

    .line 87
    monitor-exit v0

    .line 88
    throw v1
.end method

.method public final g(Lokhttp3/u;)V
    .locals 0
    .param p1    # Lokhttp3/u;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lokhttp3/internal/http2/h$b;->c:Lokhttp3/u;

    .line 3
    return-void
.end method

.method public m3(Lokio/l;J)V
    .locals 2
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->e:Lokhttp3/internal/http2/h;

    .line 8
    sget-boolean v1, Lgc/f;->h:Z

    .line 10
    if-eqz v1, :cond_1

    .line 12
    invoke-static {v0}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 21
    new-instance p2, Ljava/lang/StringBuilder;

    .line 23
    const-string p3, "Thread "

    .line 25
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 28
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 31
    move-result-object p3

    .line 32
    invoke-virtual {p3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 35
    move-result-object p3

    .line 36
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    const-string p3, " MUST NOT hold lock on "

    .line 41
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    move-result-object p2

    .line 51
    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 54
    throw p1

    .line 55
    :cond_1
    :goto_0
    iget-object v0, p0, Lokhttp3/internal/http2/h$b;->b:Lokio/l;

    .line 57
    invoke-virtual {v0, p1, p2, p3}, Lokio/l;->m3(Lokio/l;J)V

    .line 60
    :goto_1
    iget-object p1, p0, Lokhttp3/internal/http2/h$b;->b:Lokio/l;

    .line 62
    invoke-virtual {p1}, Lokio/l;->size()J

    .line 65
    move-result-wide p1

    .line 66
    const-wide/16 v0, 0x4000

    .line 68
    cmp-long p1, p1, v0

    .line 70
    if-ltz p1, :cond_2

    .line 72
    const/4 p1, 0x0

    .line 73
    invoke-direct {p0, p1}, Lokhttp3/internal/http2/h$b;->a(Z)V

    .line 76
    goto :goto_1

    .line 77
    :cond_2
    return-void
.end method
