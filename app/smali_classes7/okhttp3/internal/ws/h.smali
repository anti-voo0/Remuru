.class public final Lokhttp3/internal/ws/h;
.super Ljava/lang/Object;
.source "WebSocketReader.kt"

# interfaces
.implements Ljava/io/Closeable;
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/internal/ws/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWebSocketReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebSocketReader.kt\nokhttp3/internal/ws/WebSocketReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,298:1\n1#2:299\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u000e\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001:\u0001\u0015B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\r\u0010\u0013\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0013\u0010\u000eJ\u000f\u0010\u0014\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0017\u001a\u0004\u0008\u0015\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0019R\u0014\u0010\u0008\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0016R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0016R\u0016\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\"\u0010\u0016R\u0016\u0010%\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010\u0016R\u0016\u0010\'\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010\u0016R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u0014\u0010-\u001a\u00020(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010*R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0016\u00105\u001a\u0004\u0018\u0001028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0016\u00109\u001a\u0004\u0018\u0001068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00108\u00a8\u0006:"
    }
    d2 = {
        "Lokhttp3/internal/ws/h;",
        "Ljava/io/Closeable;",
        "",
        "isClient",
        "Lokio/n;",
        "source",
        "Lokhttp3/internal/ws/h$a;",
        "frameCallback",
        "perMessageDeflate",
        "noContextTakeover",
        "<init>",
        "(ZLokio/n;Lokhttp3/internal/ws/h$a;ZZ)V",
        "",
        "d",
        "()V",
        "c",
        "f",
        "g",
        "e",
        "b",
        "close",
        "a",
        "Z",
        "Lokio/n;",
        "()Lokio/n;",
        "Lokhttp3/internal/ws/h$a;",
        "closed",
        "",
        "I",
        "opcode",
        "",
        "h",
        "J",
        "frameLength",
        "i",
        "isFinalFrame",
        "j",
        "isControlFrame",
        "k",
        "readingCompressedMessage",
        "Lokio/l;",
        "l",
        "Lokio/l;",
        "controlFrameBuffer",
        "m",
        "messageFrameBuffer",
        "Lokhttp3/internal/ws/c;",
        "n",
        "Lokhttp3/internal/ws/c;",
        "messageInflater",
        "",
        "o",
        "[B",
        "maskKey",
        "Lokio/l$a;",
        "p",
        "Lokio/l$a;",
        "maskCursor",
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
        "SMAP\nWebSocketReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebSocketReader.kt\nokhttp3/internal/ws/WebSocketReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,298:1\n1#2:299\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Z

.field private final b:Lokio/n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lokhttp3/internal/ws/h$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Z

.field private final e:Z

.field private f:Z

.field private g:I

.field private h:J

.field private i:Z

.field private j:Z

.field private k:Z

.field private final l:Lokio/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Lokio/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private n:Lokhttp3/internal/ws/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final o:[B
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final p:Lokio/l$a;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLokio/n;Lokhttp3/internal/ws/h$a;ZZ)V
    .locals 1
    .param p2    # Lokio/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lokhttp3/internal/ws/h$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "frameCallback"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-boolean p1, p0, Lokhttp3/internal/ws/h;->a:Z

    .line 16
    iput-object p2, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 18
    iput-object p3, p0, Lokhttp3/internal/ws/h;->c:Lokhttp3/internal/ws/h$a;

    .line 20
    iput-boolean p4, p0, Lokhttp3/internal/ws/h;->d:Z

    .line 22
    iput-boolean p5, p0, Lokhttp3/internal/ws/h;->e:Z

    .line 24
    new-instance p2, Lokio/l;

    .line 26
    invoke-direct {p2}, Lokio/l;-><init>()V

    .line 29
    iput-object p2, p0, Lokhttp3/internal/ws/h;->l:Lokio/l;

    .line 31
    new-instance p2, Lokio/l;

    .line 33
    invoke-direct {p2}, Lokio/l;-><init>()V

    .line 36
    iput-object p2, p0, Lokhttp3/internal/ws/h;->m:Lokio/l;

    .line 38
    const/4 p2, 0x0

    .line 39
    if-eqz p1, :cond_0

    .line 41
    move-object p3, p2

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 p3, 0x4

    .line 44
    new-array p3, p3, [B

    .line 46
    :goto_0
    iput-object p3, p0, Lokhttp3/internal/ws/h;->o:[B

    .line 48
    if-eqz p1, :cond_1

    .line 50
    goto :goto_1

    .line 51
    :cond_1
    new-instance p2, Lokio/l$a;

    .line 53
    invoke-direct {p2}, Lokio/l$a;-><init>()V

    .line 56
    :goto_1
    iput-object p2, p0, Lokhttp3/internal/ws/h;->p:Lokio/l$a;

    .line 58
    return-void
.end method

.method private final c()V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokhttp3/internal/ws/h;->h:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v4, v0, v2

    .line 7
    if-lez v4, :cond_0

    .line 9
    iget-object v4, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 11
    iget-object v5, p0, Lokhttp3/internal/ws/h;->l:Lokio/l;

    .line 13
    invoke-interface {v4, v5, v0, v1}, Lokio/n;->T2(Lokio/l;J)V

    .line 16
    iget-boolean v0, p0, Lokhttp3/internal/ws/h;->a:Z

    .line 18
    if-nez v0, :cond_0

    .line 20
    iget-object v0, p0, Lokhttp3/internal/ws/h;->l:Lokio/l;

    .line 22
    iget-object v1, p0, Lokhttp3/internal/ws/h;->p:Lokio/l$a;

    .line 24
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {v0, v1}, Lokio/internal/a;->s(Lokio/l;Lokio/l$a;)Lokio/l$a;

    .line 33
    iget-object v0, p0, Lokhttp3/internal/ws/h;->p:Lokio/l$a;

    .line 35
    invoke-virtual {v0, v2, v3}, Lokio/l$a;->e(J)I

    .line 38
    sget-object v0, Lokhttp3/internal/ws/g;->a:Lokhttp3/internal/ws/g;

    .line 40
    iget-object v1, p0, Lokhttp3/internal/ws/h;->p:Lokio/l$a;

    .line 42
    iget-object v4, p0, Lokhttp3/internal/ws/h;->o:[B

    .line 44
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 47
    invoke-virtual {v0, v1, v4}, Lokhttp3/internal/ws/g;->c(Lokio/l$a;[B)V

    .line 50
    iget-object v0, p0, Lokhttp3/internal/ws/h;->p:Lokio/l$a;

    .line 52
    invoke-virtual {v0}, Lokio/l$a;->close()V

    .line 55
    :cond_0
    iget v0, p0, Lokhttp3/internal/ws/h;->g:I

    .line 57
    packed-switch v0, :pswitch_data_0

    .line 60
    new-instance v0, Ljava/net/ProtocolException;

    .line 62
    iget v1, p0, Lokhttp3/internal/ws/h;->g:I

    .line 64
    invoke-static {v1}, Lgc/f;->d0(I)Ljava/lang/String;

    .line 67
    move-result-object v1

    .line 68
    const-string v2, "Unknown control opcode: "

    .line 70
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    move-result-object v1

    .line 74
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 77
    throw v0

    .line 78
    :pswitch_0
    iget-object v0, p0, Lokhttp3/internal/ws/h;->c:Lokhttp3/internal/ws/h$a;

    .line 80
    iget-object v1, p0, Lokhttp3/internal/ws/h;->l:Lokio/l;

    .line 82
    invoke-virtual {v1}, Lokio/l;->j2()Lokio/o;

    .line 85
    move-result-object v1

    .line 86
    invoke-interface {v0, v1}, Lokhttp3/internal/ws/h$a;->e(Lokio/o;)V

    .line 89
    return-void

    .line 90
    :pswitch_1
    iget-object v0, p0, Lokhttp3/internal/ws/h;->c:Lokhttp3/internal/ws/h$a;

    .line 92
    iget-object v1, p0, Lokhttp3/internal/ws/h;->l:Lokio/l;

    .line 94
    invoke-virtual {v1}, Lokio/l;->j2()Lokio/o;

    .line 97
    move-result-object v1

    .line 98
    invoke-interface {v0, v1}, Lokhttp3/internal/ws/h$a;->c(Lokio/o;)V

    .line 101
    return-void

    .line 102
    :pswitch_2
    iget-object v0, p0, Lokhttp3/internal/ws/h;->l:Lokio/l;

    .line 104
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 107
    move-result-wide v0

    .line 108
    const-wide/16 v4, 0x1

    .line 110
    cmp-long v4, v0, v4

    .line 112
    if-eqz v4, :cond_3

    .line 114
    cmp-long v0, v0, v2

    .line 116
    if-eqz v0, :cond_2

    .line 118
    iget-object v0, p0, Lokhttp3/internal/ws/h;->l:Lokio/l;

    .line 120
    invoke-virtual {v0}, Lokio/l;->readShort()S

    .line 123
    move-result v0

    .line 124
    iget-object v1, p0, Lokhttp3/internal/ws/h;->l:Lokio/l;

    .line 126
    invoke-virtual {v1}, Lokio/l;->r2()Ljava/lang/String;

    .line 129
    move-result-object v1

    .line 130
    sget-object v2, Lokhttp3/internal/ws/g;->a:Lokhttp3/internal/ws/g;

    .line 132
    invoke-virtual {v2, v0}, Lokhttp3/internal/ws/g;->b(I)Ljava/lang/String;

    .line 135
    move-result-object v2

    .line 136
    if-nez v2, :cond_1

    .line 138
    goto :goto_0

    .line 139
    :cond_1
    new-instance v0, Ljava/net/ProtocolException;

    .line 141
    invoke-direct {v0, v2}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 144
    throw v0

    .line 145
    :cond_2
    const/16 v0, 0x3ed

    .line 147
    const-string v1, ""

    .line 149
    :goto_0
    iget-object v2, p0, Lokhttp3/internal/ws/h;->c:Lokhttp3/internal/ws/h$a;

    .line 151
    invoke-interface {v2, v0, v1}, Lokhttp3/internal/ws/h$a;->f(ILjava/lang/String;)V

    .line 154
    const/4 v0, 0x1

    .line 155
    iput-boolean v0, p0, Lokhttp3/internal/ws/h;->f:Z

    .line 157
    return-void

    .line 158
    :cond_3
    new-instance v0, Ljava/net/ProtocolException;

    .line 160
    const-string v1, "Malformed close payload length of 1."

    .line 162
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 165
    throw v0

    .line 57
    nop

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private final d()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/net/ProtocolException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lokhttp3/internal/ws/h;->f:Z

    .line 3
    if-nez v0, :cond_14

    .line 5
    iget-object v0, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 7
    invoke-interface {v0}, Lokio/c1;->I()Lokio/f1;

    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lokio/f1;->l()J

    .line 14
    move-result-wide v0

    .line 15
    iget-object v2, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 17
    invoke-interface {v2}, Lokio/c1;->I()Lokio/f1;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Lokio/f1;->d()Lokio/f1;

    .line 24
    :try_start_0
    iget-object v2, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 26
    invoke-interface {v2}, Lokio/n;->readByte()B

    .line 29
    move-result v2

    .line 30
    const/16 v3, 0xff

    .line 32
    invoke-static {v2, v3}, Lgc/f;->d(BI)I

    .line 35
    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    iget-object v3, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 38
    invoke-interface {v3}, Lokio/c1;->I()Lokio/f1;

    .line 41
    move-result-object v3

    .line 42
    sget-object v4, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 44
    invoke-virtual {v3, v0, v1, v4}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 47
    and-int/lit8 v0, v2, 0xf

    .line 49
    iput v0, p0, Lokhttp3/internal/ws/h;->g:I

    .line 51
    and-int/lit16 v1, v2, 0x80

    .line 53
    const/4 v3, 0x0

    .line 54
    const/4 v4, 0x1

    .line 55
    if-eqz v1, :cond_0

    .line 57
    move v1, v4

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    move v1, v3

    .line 60
    :goto_0
    iput-boolean v1, p0, Lokhttp3/internal/ws/h;->i:Z

    .line 62
    and-int/lit8 v5, v2, 0x8

    .line 64
    if-eqz v5, :cond_1

    .line 66
    move v5, v4

    .line 67
    goto :goto_1

    .line 68
    :cond_1
    move v5, v3

    .line 69
    :goto_1
    iput-boolean v5, p0, Lokhttp3/internal/ws/h;->j:Z

    .line 71
    if-eqz v5, :cond_3

    .line 73
    if-eqz v1, :cond_2

    .line 75
    goto :goto_2

    .line 76
    :cond_2
    new-instance v0, Ljava/net/ProtocolException;

    .line 78
    const-string v1, "Control frames must be final."

    .line 80
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 83
    throw v0

    .line 84
    :cond_3
    :goto_2
    and-int/lit8 v1, v2, 0x40

    .line 86
    if-eqz v1, :cond_4

    .line 88
    move v1, v4

    .line 89
    goto :goto_3

    .line 90
    :cond_4
    move v1, v3

    .line 91
    :goto_3
    const-string v5, "Unexpected rsv1 flag"

    .line 93
    if-eq v0, v4, :cond_6

    .line 95
    const/4 v6, 0x2

    .line 96
    if-eq v0, v6, :cond_6

    .line 98
    if-nez v1, :cond_5

    .line 100
    goto :goto_5

    .line 101
    :cond_5
    new-instance v0, Ljava/net/ProtocolException;

    .line 103
    invoke-direct {v0, v5}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 106
    throw v0

    .line 107
    :cond_6
    if-eqz v1, :cond_8

    .line 109
    iget-boolean v0, p0, Lokhttp3/internal/ws/h;->d:Z

    .line 111
    if-eqz v0, :cond_7

    .line 113
    move v0, v4

    .line 114
    goto :goto_4

    .line 115
    :cond_7
    new-instance v0, Ljava/net/ProtocolException;

    .line 117
    invoke-direct {v0, v5}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 120
    throw v0

    .line 121
    :cond_8
    move v0, v3

    .line 122
    :goto_4
    iput-boolean v0, p0, Lokhttp3/internal/ws/h;->k:Z

    .line 124
    :goto_5
    and-int/lit8 v0, v2, 0x20

    .line 126
    if-nez v0, :cond_13

    .line 128
    and-int/lit8 v0, v2, 0x10

    .line 130
    if-nez v0, :cond_12

    .line 132
    iget-object v0, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 134
    invoke-interface {v0}, Lokio/n;->readByte()B

    .line 137
    move-result v0

    .line 138
    and-int/lit16 v1, v0, 0x80

    .line 140
    if-eqz v1, :cond_9

    .line 142
    move v3, v4

    .line 143
    :cond_9
    iget-boolean v1, p0, Lokhttp3/internal/ws/h;->a:Z

    .line 145
    if-ne v3, v1, :cond_b

    .line 147
    new-instance v0, Ljava/net/ProtocolException;

    .line 149
    iget-boolean v1, p0, Lokhttp3/internal/ws/h;->a:Z

    .line 151
    if-eqz v1, :cond_a

    .line 153
    const-string v1, "Server-sent frames must not be masked."

    .line 155
    goto :goto_6

    .line 156
    :cond_a
    const-string v1, "Client-sent frames must be masked."

    .line 158
    :goto_6
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 161
    throw v0

    .line 162
    :cond_b
    and-int/lit8 v0, v0, 0x7f

    .line 164
    int-to-long v0, v0

    .line 165
    iput-wide v0, p0, Lokhttp3/internal/ws/h;->h:J

    .line 167
    const-wide/16 v4, 0x7e

    .line 169
    cmp-long v2, v0, v4

    .line 171
    if-nez v2, :cond_c

    .line 173
    iget-object v0, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 175
    invoke-interface {v0}, Lokio/n;->readShort()S

    .line 178
    move-result v0

    .line 179
    const v1, 0xffff

    .line 182
    and-int/2addr v0, v1

    .line 183
    int-to-long v0, v0

    .line 184
    iput-wide v0, p0, Lokhttp3/internal/ws/h;->h:J

    .line 186
    goto :goto_7

    .line 187
    :cond_c
    const-wide/16 v4, 0x7f

    .line 189
    cmp-long v0, v0, v4

    .line 191
    if-nez v0, :cond_e

    .line 193
    iget-object v0, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 195
    invoke-interface {v0}, Lokio/n;->readLong()J

    .line 198
    move-result-wide v0

    .line 199
    iput-wide v0, p0, Lokhttp3/internal/ws/h;->h:J

    .line 201
    const-wide/16 v4, 0x0

    .line 203
    cmp-long v0, v0, v4

    .line 205
    if-ltz v0, :cond_d

    .line 207
    goto :goto_7

    .line 208
    :cond_d
    new-instance v0, Ljava/net/ProtocolException;

    .line 210
    new-instance v1, Ljava/lang/StringBuilder;

    .line 212
    const-string v2, "Frame length 0x"

    .line 214
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 217
    iget-wide v2, p0, Lokhttp3/internal/ws/h;->h:J

    .line 219
    invoke-static {v2, v3}, Lgc/f;->e0(J)Ljava/lang/String;

    .line 222
    move-result-object v2

    .line 223
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    const-string v2, " > 0x7FFFFFFFFFFFFFFF"

    .line 228
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    move-result-object v1

    .line 235
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 238
    throw v0

    .line 239
    :cond_e
    :goto_7
    iget-boolean v0, p0, Lokhttp3/internal/ws/h;->j:Z

    .line 241
    if-eqz v0, :cond_10

    .line 243
    iget-wide v0, p0, Lokhttp3/internal/ws/h;->h:J

    .line 245
    const-wide/16 v4, 0x7d

    .line 247
    cmp-long v0, v0, v4

    .line 249
    if-gtz v0, :cond_f

    .line 251
    goto :goto_8

    .line 252
    :cond_f
    new-instance v0, Ljava/net/ProtocolException;

    .line 254
    const-string v1, "Control frame must be less than 125B."

    .line 256
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 259
    throw v0

    .line 260
    :cond_10
    :goto_8
    if-eqz v3, :cond_11

    .line 262
    iget-object v0, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 264
    iget-object v1, p0, Lokhttp3/internal/ws/h;->o:[B

    .line 266
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 269
    invoke-interface {v0, v1}, Lokio/n;->readFully([B)V

    .line 272
    :cond_11
    return-void

    .line 273
    :cond_12
    new-instance v0, Ljava/net/ProtocolException;

    .line 275
    const-string v1, "Unexpected rsv3 flag"

    .line 277
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 280
    throw v0

    .line 281
    :cond_13
    new-instance v0, Ljava/net/ProtocolException;

    .line 283
    const-string v1, "Unexpected rsv2 flag"

    .line 285
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 288
    throw v0

    .line 289
    :catchall_0
    move-exception v2

    .line 290
    iget-object v3, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 292
    invoke-interface {v3}, Lokio/c1;->I()Lokio/f1;

    .line 295
    move-result-object v3

    .line 296
    sget-object v4, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 298
    invoke-virtual {v3, v0, v1, v4}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 301
    throw v2

    .line 302
    :cond_14
    new-instance v0, Ljava/io/IOException;

    .line 304
    const-string v1, "closed"

    .line 306
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 309
    throw v0
.end method

.method private final e()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    iget-boolean v0, p0, Lokhttp3/internal/ws/h;->f:Z

    .line 3
    if-nez v0, :cond_3

    .line 5
    iget-wide v0, p0, Lokhttp3/internal/ws/h;->h:J

    .line 7
    const-wide/16 v2, 0x0

    .line 9
    cmp-long v2, v0, v2

    .line 11
    if-lez v2, :cond_0

    .line 13
    iget-object v2, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 15
    iget-object v3, p0, Lokhttp3/internal/ws/h;->m:Lokio/l;

    .line 17
    invoke-interface {v2, v3, v0, v1}, Lokio/n;->T2(Lokio/l;J)V

    .line 20
    iget-boolean v0, p0, Lokhttp3/internal/ws/h;->a:Z

    .line 22
    if-nez v0, :cond_0

    .line 24
    iget-object v0, p0, Lokhttp3/internal/ws/h;->m:Lokio/l;

    .line 26
    iget-object v1, p0, Lokhttp3/internal/ws/h;->p:Lokio/l$a;

    .line 28
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 31
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    invoke-static {v0, v1}, Lokio/internal/a;->s(Lokio/l;Lokio/l$a;)Lokio/l$a;

    .line 37
    iget-object v0, p0, Lokhttp3/internal/ws/h;->p:Lokio/l$a;

    .line 39
    iget-object v1, p0, Lokhttp3/internal/ws/h;->m:Lokio/l;

    .line 41
    invoke-virtual {v1}, Lokio/l;->size()J

    .line 44
    move-result-wide v1

    .line 45
    iget-wide v3, p0, Lokhttp3/internal/ws/h;->h:J

    .line 47
    sub-long/2addr v1, v3

    .line 48
    invoke-virtual {v0, v1, v2}, Lokio/l$a;->e(J)I

    .line 51
    sget-object v0, Lokhttp3/internal/ws/g;->a:Lokhttp3/internal/ws/g;

    .line 53
    iget-object v1, p0, Lokhttp3/internal/ws/h;->p:Lokio/l$a;

    .line 55
    iget-object v2, p0, Lokhttp3/internal/ws/h;->o:[B

    .line 57
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 60
    invoke-virtual {v0, v1, v2}, Lokhttp3/internal/ws/g;->c(Lokio/l$a;[B)V

    .line 63
    iget-object v0, p0, Lokhttp3/internal/ws/h;->p:Lokio/l$a;

    .line 65
    invoke-virtual {v0}, Lokio/l$a;->close()V

    .line 68
    :cond_0
    iget-boolean v0, p0, Lokhttp3/internal/ws/h;->i:Z

    .line 70
    if-nez v0, :cond_2

    .line 72
    invoke-direct {p0}, Lokhttp3/internal/ws/h;->g()V

    .line 75
    iget v0, p0, Lokhttp3/internal/ws/h;->g:I

    .line 77
    if-nez v0, :cond_1

    .line 79
    goto :goto_0

    .line 80
    :cond_1
    new-instance v0, Ljava/net/ProtocolException;

    .line 82
    iget v1, p0, Lokhttp3/internal/ws/h;->g:I

    .line 84
    invoke-static {v1}, Lgc/f;->d0(I)Ljava/lang/String;

    .line 87
    move-result-object v1

    .line 88
    const-string v2, "Expected continuation opcode. Got: "

    .line 90
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 93
    move-result-object v1

    .line 94
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 97
    throw v0

    .line 98
    :cond_2
    return-void

    .line 99
    :cond_3
    new-instance v0, Ljava/io/IOException;

    .line 101
    const-string v1, "closed"

    .line 103
    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 106
    throw v0
.end method

.method private final f()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lokhttp3/internal/ws/h;->g:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eq v0, v1, :cond_1

    .line 6
    const/4 v2, 0x2

    .line 7
    if-ne v0, v2, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v1, Ljava/net/ProtocolException;

    .line 12
    invoke-static {v0}, Lgc/f;->d0(I)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    const-string v2, "Unknown opcode: "

    .line 18
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    invoke-direct {v1, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_0
    invoke-direct {p0}, Lokhttp3/internal/ws/h;->e()V

    .line 29
    iget-boolean v2, p0, Lokhttp3/internal/ws/h;->k:Z

    .line 31
    if-eqz v2, :cond_3

    .line 33
    iget-object v2, p0, Lokhttp3/internal/ws/h;->n:Lokhttp3/internal/ws/c;

    .line 35
    if-nez v2, :cond_2

    .line 37
    new-instance v2, Lokhttp3/internal/ws/c;

    .line 39
    iget-boolean v3, p0, Lokhttp3/internal/ws/h;->e:Z

    .line 41
    invoke-direct {v2, v3}, Lokhttp3/internal/ws/c;-><init>(Z)V

    .line 44
    iput-object v2, p0, Lokhttp3/internal/ws/h;->n:Lokhttp3/internal/ws/c;

    .line 46
    :cond_2
    iget-object v3, p0, Lokhttp3/internal/ws/h;->m:Lokio/l;

    .line 48
    invoke-virtual {v2, v3}, Lokhttp3/internal/ws/c;->a(Lokio/l;)V

    .line 51
    :cond_3
    if-ne v0, v1, :cond_4

    .line 53
    iget-object v0, p0, Lokhttp3/internal/ws/h;->c:Lokhttp3/internal/ws/h$a;

    .line 55
    iget-object v1, p0, Lokhttp3/internal/ws/h;->m:Lokio/l;

    .line 57
    invoke-virtual {v1}, Lokio/l;->r2()Ljava/lang/String;

    .line 60
    move-result-object v1

    .line 61
    invoke-interface {v0, v1}, Lokhttp3/internal/ws/h$a;->i(Ljava/lang/String;)V

    .line 64
    return-void

    .line 65
    :cond_4
    iget-object v0, p0, Lokhttp3/internal/ws/h;->c:Lokhttp3/internal/ws/h$a;

    .line 67
    iget-object v1, p0, Lokhttp3/internal/ws/h;->m:Lokio/l;

    .line 69
    invoke-virtual {v1}, Lokio/l;->j2()Lokio/o;

    .line 72
    move-result-object v1

    .line 73
    invoke-interface {v0, v1}, Lokhttp3/internal/ws/h$a;->h(Lokio/o;)V

    .line 76
    return-void
.end method

.method private final g()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    iget-boolean v0, p0, Lokhttp3/internal/ws/h;->f:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-direct {p0}, Lokhttp3/internal/ws/h;->d()V

    .line 8
    iget-boolean v0, p0, Lokhttp3/internal/ws/h;->j:Z

    .line 10
    if-nez v0, :cond_0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-direct {p0}, Lokhttp3/internal/ws/h;->c()V

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    :goto_1
    return-void
.end method


# virtual methods
.method public final a()Lokio/n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/ws/h;->b:Lokio/n;

    .line 3
    return-object v0
.end method

.method public final b()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lokhttp3/internal/ws/h;->d()V

    .line 4
    iget-boolean v0, p0, Lokhttp3/internal/ws/h;->j:Z

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-direct {p0}, Lokhttp3/internal/ws/h;->c()V

    .line 11
    return-void

    .line 12
    :cond_0
    invoke-direct {p0}, Lokhttp3/internal/ws/h;->f()V

    .line 15
    return-void
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/ws/h;->n:Lokhttp3/internal/ws/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lokhttp3/internal/ws/c;->close()V

    .line 8
    :cond_0
    return-void
.end method
