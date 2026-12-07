.class public final Lokhttp3/internal/connection/e;
.super Ljava/lang/Object;
.source "RealCall.kt"

# interfaces
.implements Lokhttp3/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/internal/connection/e$a;,
        Lokhttp3/internal/connection/e$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRealCall.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealCall.kt\nokhttp3/internal/connection/RealCall\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,551:1\n1#2:552\n608#3,4:553\n615#3,4:557\n615#3,4:561\n608#3,4:565\n350#4,7:569\n*S KotlinDebug\n*F\n+ 1 RealCall.kt\nokhttp3/internal/connection/RealCall\n*L\n269#1:553,4\n344#1:557,4\n348#1:561,4\n375#1:565,4\n378#1:569,7\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a7\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0013*\u0001[\u0018\u00002\u00020\u0001:\u0002JNB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ#\u0010\u000f\u001a\u00028\u0000\"\n\u0008\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J#\u0010\u0012\u001a\u00028\u0000\"\n\u0008\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0000H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\"\u0010\u000cJ\u000f\u0010#\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020(H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010,\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008,\u0010$J\u000f\u0010-\u001a\u00020%H\u0000\u00a2\u0006\u0004\u0008-\u0010\'J\u001d\u00100\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0006\u00a2\u0006\u0004\u00080\u00101J\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u000202H\u0000\u00a2\u0006\u0004\u00085\u00106J\u0015\u00109\u001a\u00020\n2\u0006\u00108\u001a\u000207\u00a2\u0006\u0004\u00089\u0010:J;\u0010>\u001a\u00028\u0000\"\n\u0008\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010;\u001a\u0002042\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0000\u00a2\u0006\u0004\u0008>\u0010?J\u001b\u0010@\u001a\u0004\u0018\u00010\r2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\rH\u0000\u00a2\u0006\u0004\u0008@\u0010\u0010J\u0011\u0010B\u001a\u0004\u0018\u00010AH\u0000\u00a2\u0006\u0004\u0008B\u0010CJ\r\u0010D\u001a\u00020\n\u00a2\u0006\u0004\u0008D\u0010\u000cJ\u0017\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008F\u0010GJ\r\u0010H\u001a\u00020\u0006\u00a2\u0006\u0004\u0008H\u0010$J\u000f\u0010I\u001a\u00020\u0018H\u0000\u00a2\u0006\u0004\u0008I\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010MR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008N\u0010O\u001a\u0004\u0008P\u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u00089\u0010Q\u001a\u0004\u0008R\u0010$R\u0014\u0010U\u001a\u00020S8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010TR\u001a\u0010Z\u001a\u00020V8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010W\u001a\u0004\u0008X\u0010YR\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\\R\u0014\u0010`\u001a\u00020^8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010bR\u0018\u0010f\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008F\u0010eR(\u00108\u001a\u0004\u0018\u0001072\u0008\u0010g\u001a\u0004\u0018\u0001078\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008L\u0010h\u001a\u0004\u0008i\u0010jR\u0016\u0010k\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008i\u0010QR(\u0010p\u001a\u0004\u0018\u0001042\u0008\u0010g\u001a\u0004\u0018\u0001048\u0000@BX\u0080\u000e\u00a2\u0006\u000c\n\u0004\u0008l\u0010m\u001a\u0004\u0008n\u0010oR\u0016\u0010q\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008X\u0010QR\u0016\u0010r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008R\u0010QR\u0016\u0010s\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008n\u0010QR\u0016\u0010t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u0010QR\u0018\u0010;\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008-\u0010mR$\u0010v\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00085\u0010h\u001a\u0004\u0008l\u0010j\"\u0004\u0008u\u0010:\u00a8\u0006w"
    }
    d2 = {
        "Lokhttp3/internal/connection/e;",
        "Lokhttp3/e;",
        "Lokhttp3/b0;",
        "client",
        "Lokhttp3/d0;",
        "originalRequest",
        "",
        "forWebSocket",
        "<init>",
        "(Lokhttp3/b0;Lokhttp3/d0;Z)V",
        "",
        "e",
        "()V",
        "Ljava/io/IOException;",
        "E",
        "d",
        "(Ljava/io/IOException;)Ljava/io/IOException;",
        "cause",
        "B",
        "Lokhttp3/v;",
        "url",
        "Lokhttp3/a;",
        "g",
        "(Lokhttp3/v;)Lokhttp3/a;",
        "",
        "C",
        "()Ljava/lang/String;",
        "Lokio/j;",
        "y",
        "()Lokio/j;",
        "f",
        "()Lokhttp3/internal/connection/e;",
        "z",
        "()Lokhttp3/d0;",
        "cancel",
        "g1",
        "()Z",
        "Lokhttp3/f0;",
        "F",
        "()Lokhttp3/f0;",
        "Lokhttp3/f;",
        "responseCallback",
        "j7",
        "(Lokhttp3/f;)V",
        "y1",
        "q",
        "request",
        "newExchangeFinder",
        "h",
        "(Lokhttp3/d0;Z)V",
        "Lokhttp3/internal/http/g;",
        "chain",
        "Lokhttp3/internal/connection/c;",
        "r",
        "(Lokhttp3/internal/http/g;)Lokhttp3/internal/connection/c;",
        "Lokhttp3/internal/connection/f;",
        "connection",
        "c",
        "(Lokhttp3/internal/connection/f;)V",
        "exchange",
        "requestDone",
        "responseDone",
        "s",
        "(Lokhttp3/internal/connection/c;ZZLjava/io/IOException;)Ljava/io/IOException;",
        "t",
        "Ljava/net/Socket;",
        "v",
        "()Ljava/net/Socket;",
        "A",
        "closeExchange",
        "i",
        "(Z)V",
        "w",
        "u",
        "a",
        "Lokhttp3/b0;",
        "j",
        "()Lokhttp3/b0;",
        "b",
        "Lokhttp3/d0;",
        "p",
        "Z",
        "n",
        "Lokhttp3/internal/connection/g;",
        "Lokhttp3/internal/connection/g;",
        "connectionPool",
        "Lokhttp3/r;",
        "Lokhttp3/r;",
        "m",
        "()Lokhttp3/r;",
        "eventListener",
        "okhttp3/internal/connection/e$c",
        "Lokhttp3/internal/connection/e$c;",
        "timeout",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "Ljava/util/concurrent/atomic/AtomicBoolean;",
        "executed",
        "",
        "Ljava/lang/Object;",
        "callStackTrace",
        "Lokhttp3/internal/connection/d;",
        "Lokhttp3/internal/connection/d;",
        "exchangeFinder",
        "<set-?>",
        "Lokhttp3/internal/connection/f;",
        "k",
        "()Lokhttp3/internal/connection/f;",
        "timeoutEarlyExit",
        "l",
        "Lokhttp3/internal/connection/c;",
        "o",
        "()Lokhttp3/internal/connection/c;",
        "interceptorScopedExchange",
        "requestBodyOpen",
        "responseBodyOpen",
        "expectMoreExchanges",
        "canceled",
        "x",
        "connectionToCancel",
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
        "SMAP\nRealCall.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealCall.kt\nokhttp3/internal/connection/RealCall\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,551:1\n1#2:552\n608#3,4:553\n615#3,4:557\n615#3,4:561\n608#3,4:565\n350#4,7:569\n*S KotlinDebug\n*F\n+ 1 RealCall.kt\nokhttp3/internal/connection/RealCall\n*L\n269#1:553,4\n344#1:557,4\n348#1:561,4\n375#1:565,4\n378#1:569,7\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lokhttp3/b0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lokhttp3/d0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Z

.field private final d:Lokhttp3/internal/connection/g;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Lokhttp3/r;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Lokhttp3/internal/connection/e$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Ljava/util/concurrent/atomic/AtomicBoolean;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Ljava/lang/Object;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:Lokhttp3/internal/connection/d;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Lokhttp3/internal/connection/f;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:Z

.field private l:Lokhttp3/internal/connection/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private m:Z

.field private n:Z

.field private o:Z

.field private volatile p:Z

.field private volatile q:Lokhttp3/internal/connection/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private volatile r:Lokhttp3/internal/connection/f;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lokhttp3/b0;Lokhttp3/d0;Z)V
    .locals 2
    .param p1    # Lokhttp3/b0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lokhttp3/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "client"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "originalRequest"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 16
    iput-object p2, p0, Lokhttp3/internal/connection/e;->b:Lokhttp3/d0;

    .line 18
    iput-boolean p3, p0, Lokhttp3/internal/connection/e;->c:Z

    .line 20
    invoke-virtual {p1}, Lokhttp3/b0;->O()Lokhttp3/k;

    .line 23
    move-result-object p2

    .line 24
    invoke-virtual {p2}, Lokhttp3/k;->c()Lokhttp3/internal/connection/g;

    .line 27
    move-result-object p2

    .line 28
    iput-object p2, p0, Lokhttp3/internal/connection/e;->d:Lokhttp3/internal/connection/g;

    .line 30
    invoke-virtual {p1}, Lokhttp3/b0;->T()Lokhttp3/r$c;

    .line 33
    move-result-object p2

    .line 34
    invoke-interface {p2, p0}, Lokhttp3/r$c;->a(Lokhttp3/e;)Lokhttp3/r;

    .line 37
    move-result-object p2

    .line 38
    iput-object p2, p0, Lokhttp3/internal/connection/e;->e:Lokhttp3/r;

    .line 40
    new-instance p2, Lokhttp3/internal/connection/e$c;

    .line 42
    invoke-direct {p2, p0}, Lokhttp3/internal/connection/e$c;-><init>(Lokhttp3/internal/connection/e;)V

    .line 45
    invoke-virtual {p1}, Lokhttp3/b0;->K()I

    .line 48
    move-result p1

    .line 49
    int-to-long v0, p1

    .line 50
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 52
    invoke-virtual {p2, v0, v1, p1}, Lokio/f1;->k(JLjava/util/concurrent/TimeUnit;)Lokio/f1;

    .line 55
    iput-object p2, p0, Lokhttp3/internal/connection/e;->f:Lokhttp3/internal/connection/e$c;

    .line 57
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 59
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 62
    iput-object p1, p0, Lokhttp3/internal/connection/e;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 64
    const/4 p1, 0x1

    .line 65
    iput-boolean p1, p0, Lokhttp3/internal/connection/e;->o:Z

    .line 67
    return-void
.end method

.method private final B(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/io/IOException;",
            ">(TE;)TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->k:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lokhttp3/internal/connection/e;->f:Lokhttp3/internal/connection/e$c;

    .line 8
    invoke-virtual {v0}, Lokio/j;->B()Z

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 14
    :goto_0
    return-object p1

    .line 15
    :cond_1
    new-instance v0, Ljava/io/InterruptedIOException;

    .line 17
    const-string v1, "timeout"

    .line 19
    invoke-direct {v0, v1}, Ljava/io/InterruptedIOException;-><init>(Ljava/lang/String;)V

    .line 22
    if-eqz p1, :cond_2

    .line 24
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 27
    :cond_2
    return-object v0
.end method

.method private final C()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-boolean v1, p0, Lokhttp3/internal/connection/e;->p:Z

    .line 8
    if-eqz v1, :cond_0

    .line 10
    const-string v1, "canceled "

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-string v1, ""

    .line 15
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-boolean v1, p0, Lokhttp3/internal/connection/e;->c:Z

    .line 20
    if-eqz v1, :cond_1

    .line 22
    const-string v1, "web socket"

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    const-string v1, "call"

    .line 27
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    const-string v1, " to "

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {p0}, Lokhttp3/internal/connection/e;->u()Ljava/lang/String;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v0

    .line 46
    return-object v0
.end method

.method public static final synthetic a(Lokhttp3/internal/connection/e;)Lokhttp3/internal/connection/e$c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lokhttp3/internal/connection/e;->f:Lokhttp3/internal/connection/e$c;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Lokhttp3/internal/connection/e;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lokhttp3/internal/connection/e;->C()Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final d(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/io/IOException;",
            ">(TE;)TE;"
        }
    .end annotation

    .prologue
    .line 1
    sget-boolean v0, Lgc/f;->h:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-static {p0}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/AssertionError;

    .line 14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    const-string v1, "Thread "

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 21
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    const-string v1, " MUST NOT hold lock on "

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    move-result-object v0

    .line 44
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 47
    throw p1

    .line 48
    :cond_1
    :goto_0
    iget-object v1, p0, Lokhttp3/internal/connection/e;->j:Lokhttp3/internal/connection/f;

    .line 50
    if-eqz v1, :cond_7

    .line 52
    if-eqz v0, :cond_3

    .line 54
    invoke-static {v1}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    .line 57
    move-result v0

    .line 58
    if-nez v0, :cond_2

    .line 60
    goto :goto_1

    .line 61
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 63
    new-instance v0, Ljava/lang/StringBuilder;

    .line 65
    const-string v2, "Thread "

    .line 67
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    const-string v2, " MUST NOT hold lock on "

    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 89
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 92
    move-result-object v0

    .line 93
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 96
    throw p1

    .line 97
    :cond_3
    :goto_1
    monitor-enter v1

    .line 98
    :try_start_0
    invoke-virtual {p0}, Lokhttp3/internal/connection/e;->v()Ljava/net/Socket;

    .line 101
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    monitor-exit v1

    .line 103
    iget-object v2, p0, Lokhttp3/internal/connection/e;->j:Lokhttp3/internal/connection/f;

    .line 105
    if-nez v2, :cond_5

    .line 107
    if-eqz v0, :cond_4

    .line 109
    invoke-static {v0}, Lgc/f;->q(Ljava/net/Socket;)V

    .line 112
    :cond_4
    iget-object v0, p0, Lokhttp3/internal/connection/e;->e:Lokhttp3/r;

    .line 114
    invoke-virtual {v0, p0, v1}, Lokhttp3/r;->l(Lokhttp3/e;Lokhttp3/j;)V

    .line 117
    goto :goto_2

    .line 118
    :cond_5
    if-nez v0, :cond_6

    .line 120
    goto :goto_2

    .line 121
    :cond_6
    const-string p1, "Check failed."

    .line 123
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 125
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 128
    throw v0

    .line 129
    :catchall_0
    move-exception p1

    .line 130
    monitor-exit v1

    .line 131
    throw p1

    .line 132
    :cond_7
    :goto_2
    invoke-direct {p0, p1}, Lokhttp3/internal/connection/e;->B(Ljava/io/IOException;)Ljava/io/IOException;

    .line 135
    move-result-object v0

    .line 136
    if-eqz p1, :cond_8

    .line 138
    iget-object p1, p0, Lokhttp3/internal/connection/e;->e:Lokhttp3/r;

    .line 140
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 143
    invoke-virtual {p1, p0, v0}, Lokhttp3/r;->e(Lokhttp3/e;Ljava/io/IOException;)V

    .line 146
    return-object v0

    .line 147
    :cond_8
    iget-object p1, p0, Lokhttp3/internal/connection/e;->e:Lokhttp3/r;

    .line 149
    invoke-virtual {p1, p0}, Lokhttp3/r;->d(Lokhttp3/e;)V

    .line 152
    return-object v0
.end method

.method private final e()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lokhttp3/internal/platform/j;->a:Lokhttp3/internal/platform/j$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Lokhttp3/internal/platform/j;->a()Lokhttp3/internal/platform/j;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "response.body().close()"

    .line 12
    invoke-virtual {v0, v1}, Lokhttp3/internal/platform/j;->k(Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lokhttp3/internal/connection/e;->h:Ljava/lang/Object;

    .line 18
    iget-object v0, p0, Lokhttp3/internal/connection/e;->e:Lokhttp3/r;

    .line 20
    invoke-virtual {v0, p0}, Lokhttp3/r;->f(Lokhttp3/e;)V

    .line 23
    return-void
.end method

.method private final g(Lokhttp3/v;)Lokhttp3/a;
    .locals 14

    .prologue
    .line 1
    invoke-virtual {p1}, Lokhttp3/v;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 9
    invoke-virtual {v0}, Lokhttp3/b0;->k0()Ljavax/net/ssl/SSLSocketFactory;

    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 15
    invoke-virtual {v1}, Lokhttp3/b0;->X()Ljavax/net/ssl/HostnameVerifier;

    .line 18
    move-result-object v1

    .line 19
    iget-object v2, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 21
    invoke-virtual {v2}, Lokhttp3/b0;->M()Lokhttp3/g;

    .line 24
    move-result-object v2

    .line 25
    move-object v6, v0

    .line 26
    move-object v7, v1

    .line 27
    move-object v8, v2

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    move-object v6, v0

    .line 31
    move-object v7, v6

    .line 32
    move-object v8, v7

    .line 33
    :goto_0
    new-instance v1, Lokhttp3/a;

    .line 35
    invoke-virtual {p1}, Lokhttp3/v;->F()Ljava/lang/String;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {p1}, Lokhttp3/v;->N()I

    .line 42
    move-result v3

    .line 43
    iget-object p1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 45
    invoke-virtual {p1}, Lokhttp3/b0;->S()Lokhttp3/q;

    .line 48
    move-result-object v4

    .line 49
    iget-object p1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 51
    invoke-virtual {p1}, Lokhttp3/b0;->j0()Ljavax/net/SocketFactory;

    .line 54
    move-result-object v5

    .line 55
    iget-object p1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 57
    invoke-virtual {p1}, Lokhttp3/b0;->f0()Lokhttp3/b;

    .line 60
    move-result-object v9

    .line 61
    iget-object p1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 63
    invoke-virtual {p1}, Lokhttp3/b0;->e0()Ljava/net/Proxy;

    .line 66
    move-result-object v10

    .line 67
    iget-object p1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 69
    invoke-virtual {p1}, Lokhttp3/b0;->d0()Ljava/util/List;

    .line 72
    move-result-object v11

    .line 73
    iget-object p1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 75
    invoke-virtual {p1}, Lokhttp3/b0;->P()Ljava/util/List;

    .line 78
    move-result-object v12

    .line 79
    iget-object p1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 81
    invoke-virtual {p1}, Lokhttp3/b0;->g0()Ljava/net/ProxySelector;

    .line 84
    move-result-object v13

    .line 85
    invoke-direct/range {v1 .. v13}, Lokhttp3/a;-><init>(Ljava/lang/String;ILokhttp3/q;Ljavax/net/SocketFactory;Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/HostnameVerifier;Lokhttp3/g;Lokhttp3/b;Ljava/net/Proxy;Ljava/util/List;Ljava/util/List;Ljava/net/ProxySelector;)V

    .line 88
    return-object v1
.end method


# virtual methods
.method public final A()V
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->k:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lokhttp3/internal/connection/e;->k:Z

    .line 8
    iget-object v0, p0, Lokhttp3/internal/connection/e;->f:Lokhttp3/internal/connection/e$c;

    .line 10
    invoke-virtual {v0}, Lokio/j;->B()Z

    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    const-string v1, "Check failed."

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw v0
.end method

.method public F()Lokhttp3/f0;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object v0, p0, Lokhttp3/internal/connection/e;->f:Lokhttp3/internal/connection/e$c;

    .line 13
    invoke-virtual {v0}, Lokio/j;->A()V

    .line 16
    invoke-direct {p0}, Lokhttp3/internal/connection/e;->e()V

    .line 19
    :try_start_0
    iget-object v0, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 21
    invoke-virtual {v0}, Lokhttp3/b0;->R()Lokhttp3/p;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, p0}, Lokhttp3/p;->d(Lokhttp3/internal/connection/e;)V

    .line 28
    invoke-virtual {p0}, Lokhttp3/internal/connection/e;->q()Lokhttp3/f0;

    .line 31
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    iget-object v1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 34
    invoke-virtual {v1}, Lokhttp3/b0;->R()Lokhttp3/p;

    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1, p0}, Lokhttp3/p;->i(Lokhttp3/internal/connection/e;)V

    .line 41
    return-object v0

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    iget-object v1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 45
    invoke-virtual {v1}, Lokhttp3/b0;->R()Lokhttp3/p;

    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1, p0}, Lokhttp3/p;->i(Lokhttp3/internal/connection/e;)V

    .line 52
    throw v0

    .line 53
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 55
    const-string v1, "Already Executed"

    .line 57
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 60
    throw v0
.end method

.method public I()Lokio/f1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->f:Lokhttp3/internal/connection/e$c;

    .line 3
    return-object v0
.end method

.method public final c(Lokhttp3/internal/connection/f;)V
    .locals 3
    .param p1    # Lokhttp3/internal/connection/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "connection"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-boolean v0, Lgc/f;->h:Z

    .line 8
    if-eqz v0, :cond_1

    .line 10
    invoke-static {p1}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/AssertionError;

    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 21
    const-string v2, "Thread "

    .line 23
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    const-string v2, " MUST hold lock on "

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    move-result-object p1

    .line 49
    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 52
    throw v0

    .line 53
    :cond_1
    :goto_0
    iget-object v0, p0, Lokhttp3/internal/connection/e;->j:Lokhttp3/internal/connection/f;

    .line 55
    if-nez v0, :cond_2

    .line 57
    iput-object p1, p0, Lokhttp3/internal/connection/e;->j:Lokhttp3/internal/connection/f;

    .line 59
    invoke-virtual {p1}, Lokhttp3/internal/connection/f;->r()Ljava/util/List;

    .line 62
    move-result-object p1

    .line 63
    new-instance v0, Lokhttp3/internal/connection/e$b;

    .line 65
    iget-object v1, p0, Lokhttp3/internal/connection/e;->h:Ljava/lang/Object;

    .line 67
    invoke-direct {v0, p0, v1}, Lokhttp3/internal/connection/e$b;-><init>(Lokhttp3/internal/connection/e;Ljava/lang/Object;)V

    .line 70
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 73
    return-void

    .line 74
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 76
    const-string v0, "Check failed."

    .line 78
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    throw p1
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->p:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lokhttp3/internal/connection/e;->p:Z

    .line 9
    iget-object v0, p0, Lokhttp3/internal/connection/e;->q:Lokhttp3/internal/connection/c;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    invoke-virtual {v0}, Lokhttp3/internal/connection/c;->b()V

    .line 16
    :cond_1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->r:Lokhttp3/internal/connection/f;

    .line 18
    if-eqz v0, :cond_2

    .line 20
    invoke-virtual {v0}, Lokhttp3/internal/connection/f;->h()V

    .line 23
    :cond_2
    iget-object v0, p0, Lokhttp3/internal/connection/e;->e:Lokhttp3/r;

    .line 25
    invoke-virtual {v0, p0}, Lokhttp3/r;->g(Lokhttp3/e;)V

    .line 28
    return-void
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lokhttp3/internal/connection/e;->f()Lokhttp3/internal/connection/e;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic clone()Lokhttp3/e;
    .locals 1

    .prologue
    .line 2
    invoke-virtual {p0}, Lokhttp3/internal/connection/e;->f()Lokhttp3/internal/connection/e;

    move-result-object v0

    return-object v0
.end method

.method public f()Lokhttp3/internal/connection/e;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lokhttp3/internal/connection/e;

    .line 3
    iget-object v1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 5
    iget-object v2, p0, Lokhttp3/internal/connection/e;->b:Lokhttp3/d0;

    .line 7
    iget-boolean v3, p0, Lokhttp3/internal/connection/e;->c:Z

    .line 9
    invoke-direct {v0, v1, v2, v3}, Lokhttp3/internal/connection/e;-><init>(Lokhttp3/b0;Lokhttp3/d0;Z)V

    .line 12
    return-object v0
.end method

.method public g1()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->p:Z

    .line 3
    return v0
.end method

.method public final h(Lokhttp3/d0;Z)V
    .locals 2
    .param p1    # Lokhttp3/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "request"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokhttp3/internal/connection/e;->l:Lokhttp3/internal/connection/c;

    .line 8
    if-nez v0, :cond_3

    .line 10
    monitor-enter p0

    .line 11
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->n:Z

    .line 13
    if-nez v0, :cond_2

    .line 15
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->m:Z

    .line 17
    if-nez v0, :cond_1

    .line 19
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    monitor-exit p0

    .line 22
    if-eqz p2, :cond_0

    .line 24
    new-instance p2, Lokhttp3/internal/connection/d;

    .line 26
    iget-object v0, p0, Lokhttp3/internal/connection/e;->d:Lokhttp3/internal/connection/g;

    .line 28
    invoke-virtual {p1}, Lokhttp3/d0;->q()Lokhttp3/v;

    .line 31
    move-result-object p1

    .line 32
    invoke-direct {p0, p1}, Lokhttp3/internal/connection/e;->g(Lokhttp3/v;)Lokhttp3/a;

    .line 35
    move-result-object p1

    .line 36
    iget-object v1, p0, Lokhttp3/internal/connection/e;->e:Lokhttp3/r;

    .line 38
    invoke-direct {p2, v0, p1, p0, v1}, Lokhttp3/internal/connection/d;-><init>(Lokhttp3/internal/connection/g;Lokhttp3/a;Lokhttp3/internal/connection/e;Lokhttp3/r;)V

    .line 41
    iput-object p2, p0, Lokhttp3/internal/connection/e;->i:Lokhttp3/internal/connection/d;

    .line 43
    :cond_0
    return-void

    .line 44
    :catchall_0
    move-exception p1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    :try_start_1
    const-string p1, "Check failed."

    .line 48
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 50
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p2

    .line 54
    :cond_2
    const-string p1, "cannot make a new request because the previous response is still open: please call response.close()"

    .line 56
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 58
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 62
    :goto_0
    monitor-exit p0

    .line 63
    throw p1

    .line 64
    :cond_3
    const-string p1, "Check failed."

    .line 66
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 68
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 71
    throw p2
.end method

.method public final i(Z)V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->o:Z

    .line 4
    if-eqz v0, :cond_1

    .line 6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    if-eqz p1, :cond_0

    .line 11
    iget-object p1, p0, Lokhttp3/internal/connection/e;->q:Lokhttp3/internal/connection/c;

    .line 13
    if-eqz p1, :cond_0

    .line 15
    invoke-virtual {p1}, Lokhttp3/internal/connection/c;->d()V

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    iput-object p1, p0, Lokhttp3/internal/connection/e;->l:Lokhttp3/internal/connection/c;

    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    :try_start_1
    const-string p1, "released"

    .line 26
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 28
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    :goto_0
    monitor-exit p0

    .line 33
    throw p1
.end method

.method public final j()Lokhttp3/b0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 3
    return-object v0
.end method

.method public j7(Lokhttp3/f;)V
    .locals 3
    .param p1    # Lokhttp3/f;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "responseCallback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokhttp3/internal/connection/e;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    invoke-direct {p0}, Lokhttp3/internal/connection/e;->e()V

    .line 19
    iget-object v0, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 21
    invoke-virtual {v0}, Lokhttp3/b0;->R()Lokhttp3/p;

    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Lokhttp3/internal/connection/e$a;

    .line 27
    invoke-direct {v1, p0, p1}, Lokhttp3/internal/connection/e$a;-><init>(Lokhttp3/internal/connection/e;Lokhttp3/f;)V

    .line 30
    invoke-virtual {v0, v1}, Lokhttp3/p;->c(Lokhttp3/internal/connection/e$a;)V

    .line 33
    return-void

    .line 34
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 36
    const-string v0, "Already Executed"

    .line 38
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    throw p1
.end method

.method public final k()Lokhttp3/internal/connection/f;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->j:Lokhttp3/internal/connection/f;

    .line 3
    return-object v0
.end method

.method public final l()Lokhttp3/internal/connection/f;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->r:Lokhttp3/internal/connection/f;

    .line 3
    return-object v0
.end method

.method public final m()Lokhttp3/r;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->e:Lokhttp3/r;

    .line 3
    return-object v0
.end method

.method public final n()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->c:Z

    .line 3
    return v0
.end method

.method public final o()Lokhttp3/internal/connection/c;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->l:Lokhttp3/internal/connection/c;

    .line 3
    return-object v0
.end method

.method public final p()Lokhttp3/d0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->b:Lokhttp3/d0;

    .line 3
    return-object v0
.end method

.method public final q()Lokhttp3/f0;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v2, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object v0, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 8
    invoke-virtual {v0}, Lokhttp3/b0;->Y()Ljava/util/List;

    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/lang/Iterable;

    .line 14
    invoke-static {v2, v0}, Lkotlin/collections/CollectionsKt;->s0(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 17
    new-instance v0, Lokhttp3/internal/http/j;

    .line 19
    iget-object v1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 21
    invoke-direct {v0, v1}, Lokhttp3/internal/http/j;-><init>(Lokhttp3/b0;)V

    .line 24
    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 27
    new-instance v0, Lokhttp3/internal/http/a;

    .line 29
    iget-object v1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 31
    invoke-virtual {v1}, Lokhttp3/b0;->Q()Lokhttp3/n;

    .line 34
    move-result-object v1

    .line 35
    invoke-direct {v0, v1}, Lokhttp3/internal/http/a;-><init>(Lokhttp3/n;)V

    .line 38
    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 41
    new-instance v0, Lokhttp3/internal/cache/a;

    .line 43
    iget-object v1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 45
    invoke-virtual {v1}, Lokhttp3/b0;->J()Lokhttp3/c;

    .line 48
    move-result-object v1

    .line 49
    invoke-direct {v0, v1}, Lokhttp3/internal/cache/a;-><init>(Lokhttp3/c;)V

    .line 52
    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 55
    sget-object v0, Lokhttp3/internal/connection/a;->b:Lokhttp3/internal/connection/a;

    .line 57
    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 60
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->c:Z

    .line 62
    if-nez v0, :cond_0

    .line 64
    iget-object v0, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 66
    invoke-virtual {v0}, Lokhttp3/b0;->a0()Ljava/util/List;

    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Ljava/lang/Iterable;

    .line 72
    invoke-static {v2, v0}, Lkotlin/collections/CollectionsKt;->s0(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 75
    :cond_0
    new-instance v0, Lokhttp3/internal/http/b;

    .line 77
    iget-boolean v1, p0, Lokhttp3/internal/connection/e;->c:Z

    .line 79
    invoke-direct {v0, v1}, Lokhttp3/internal/http/b;-><init>(Z)V

    .line 82
    invoke-interface {v2, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 85
    new-instance v0, Lokhttp3/internal/http/g;

    .line 87
    iget-object v5, p0, Lokhttp3/internal/connection/e;->b:Lokhttp3/d0;

    .line 89
    iget-object v1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 91
    invoke-virtual {v1}, Lokhttp3/b0;->N()I

    .line 94
    move-result v6

    .line 95
    iget-object v1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 97
    invoke-virtual {v1}, Lokhttp3/b0;->h0()I

    .line 100
    move-result v7

    .line 101
    iget-object v1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 103
    invoke-virtual {v1}, Lokhttp3/b0;->m0()I

    .line 106
    move-result v8

    .line 107
    const/4 v3, 0x0

    .line 108
    const/4 v4, 0x0

    .line 109
    move-object v1, p0

    .line 110
    invoke-direct/range {v0 .. v8}, Lokhttp3/internal/http/g;-><init>(Lokhttp3/internal/connection/e;Ljava/util/List;ILokhttp3/internal/connection/c;Lokhttp3/d0;III)V

    .line 113
    const/4 v2, 0x0

    .line 114
    const/4 v3, 0x0

    .line 115
    :try_start_0
    iget-object v4, v1, Lokhttp3/internal/connection/e;->b:Lokhttp3/d0;

    .line 117
    invoke-virtual {v0, v4}, Lokhttp3/internal/http/g;->c(Lokhttp3/d0;)Lokhttp3/f0;

    .line 120
    move-result-object v0

    .line 121
    iget-boolean v4, v1, Lokhttp3/internal/connection/e;->p:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 123
    if-nez v4, :cond_1

    .line 125
    invoke-virtual {p0, v2}, Lokhttp3/internal/connection/e;->t(Ljava/io/IOException;)Ljava/io/IOException;

    .line 128
    return-object v0

    .line 129
    :cond_1
    :try_start_1
    invoke-static {v0}, Lgc/f;->o(Ljava/io/Closeable;)V

    .line 132
    new-instance v0, Ljava/io/IOException;

    .line 134
    const-string v4, "Canceled"

    .line 136
    invoke-direct {v0, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 139
    throw v0
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 140
    :catchall_0
    move-exception v0

    .line 141
    goto :goto_0

    .line 142
    :catch_0
    move-exception v0

    .line 143
    const/4 v3, 0x1

    .line 144
    :try_start_2
    invoke-virtual {p0, v0}, Lokhttp3/internal/connection/e;->t(Ljava/io/IOException;)Ljava/io/IOException;

    .line 147
    move-result-object v0

    .line 148
    const-string v4, "null cannot be cast to non-null type kotlin.Throwable"

    .line 150
    invoke-static {v0, v4}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 154
    :goto_0
    if-nez v3, :cond_2

    .line 156
    invoke-virtual {p0, v2}, Lokhttp3/internal/connection/e;->t(Ljava/io/IOException;)Ljava/io/IOException;

    .line 159
    :cond_2
    throw v0
.end method

.method public final r(Lokhttp3/internal/http/g;)Lokhttp3/internal/connection/c;
    .locals 3
    .param p1    # Lokhttp3/internal/http/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "chain"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->o:Z

    .line 9
    if-eqz v0, :cond_3

    .line 11
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->n:Z

    .line 13
    if-nez v0, :cond_2

    .line 15
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->m:Z

    .line 17
    if-nez v0, :cond_1

    .line 19
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 21
    monitor-exit p0

    .line 22
    iget-object v0, p0, Lokhttp3/internal/connection/e;->i:Lokhttp3/internal/connection/d;

    .line 24
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 27
    iget-object v1, p0, Lokhttp3/internal/connection/e;->a:Lokhttp3/b0;

    .line 29
    invoke-virtual {v0, v1, p1}, Lokhttp3/internal/connection/d;->a(Lokhttp3/b0;Lokhttp3/internal/http/g;)Lokhttp3/internal/http/d;

    .line 32
    move-result-object p1

    .line 33
    new-instance v1, Lokhttp3/internal/connection/c;

    .line 35
    iget-object v2, p0, Lokhttp3/internal/connection/e;->e:Lokhttp3/r;

    .line 37
    invoke-direct {v1, p0, v2, v0, p1}, Lokhttp3/internal/connection/c;-><init>(Lokhttp3/internal/connection/e;Lokhttp3/r;Lokhttp3/internal/connection/d;Lokhttp3/internal/http/d;)V

    .line 40
    iput-object v1, p0, Lokhttp3/internal/connection/e;->l:Lokhttp3/internal/connection/c;

    .line 42
    iput-object v1, p0, Lokhttp3/internal/connection/e;->q:Lokhttp3/internal/connection/c;

    .line 44
    monitor-enter p0

    .line 45
    const/4 p1, 0x1

    .line 46
    :try_start_1
    iput-boolean p1, p0, Lokhttp3/internal/connection/e;->m:Z

    .line 48
    iput-boolean p1, p0, Lokhttp3/internal/connection/e;->n:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    monitor-exit p0

    .line 51
    iget-boolean p1, p0, Lokhttp3/internal/connection/e;->p:Z

    .line 53
    if-nez p1, :cond_0

    .line 55
    return-object v1

    .line 56
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 58
    const-string v0, "Canceled"

    .line 60
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p1

    .line 64
    :catchall_0
    move-exception p1

    .line 65
    monitor-exit p0

    .line 66
    throw p1

    .line 67
    :catchall_1
    move-exception p1

    .line 68
    goto :goto_0

    .line 69
    :cond_1
    :try_start_2
    const-string p1, "Check failed."

    .line 71
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 73
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    throw v0

    .line 77
    :cond_2
    const-string p1, "Check failed."

    .line 79
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 81
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 84
    throw v0

    .line 85
    :cond_3
    const-string p1, "released"

    .line 87
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 89
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 92
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 93
    :goto_0
    monitor-exit p0

    .line 94
    throw p1
.end method

.method public final s(Lokhttp3/internal/connection/c;ZZLjava/io/IOException;)Ljava/io/IOException;
    .locals 1
    .param p1    # Lokhttp3/internal/connection/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/io/IOException;",
            ">(",
            "Lokhttp3/internal/connection/c;",
            "ZZTE;)TE;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "exchange"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokhttp3/internal/connection/e;->q:Lokhttp3/internal/connection/c;

    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 11
    move-result p1

    .line 12
    if-nez p1, :cond_0

    .line 14
    goto :goto_3

    .line 15
    :cond_0
    monitor-enter p0

    .line 16
    const/4 p1, 0x0

    .line 17
    if-eqz p2, :cond_1

    .line 19
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->m:Z

    .line 21
    if-nez v0, :cond_2

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_4

    .line 26
    :cond_1
    :goto_0
    if-eqz p3, :cond_7

    .line 28
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->n:Z

    .line 30
    if-eqz v0, :cond_7

    .line 32
    :cond_2
    if-eqz p2, :cond_3

    .line 34
    iput-boolean p1, p0, Lokhttp3/internal/connection/e;->m:Z

    .line 36
    :cond_3
    if-eqz p3, :cond_4

    .line 38
    iput-boolean p1, p0, Lokhttp3/internal/connection/e;->n:Z

    .line 40
    :cond_4
    iget-boolean p2, p0, Lokhttp3/internal/connection/e;->m:Z

    .line 42
    const/4 p3, 0x1

    .line 43
    if-nez p2, :cond_5

    .line 45
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->n:Z

    .line 47
    if-nez v0, :cond_5

    .line 49
    move v0, p3

    .line 50
    goto :goto_1

    .line 51
    :cond_5
    move v0, p1

    .line 52
    :goto_1
    if-nez p2, :cond_6

    .line 54
    iget-boolean p2, p0, Lokhttp3/internal/connection/e;->n:Z

    .line 56
    if-nez p2, :cond_6

    .line 58
    iget-boolean p2, p0, Lokhttp3/internal/connection/e;->o:Z

    .line 60
    if-nez p2, :cond_6

    .line 62
    move p1, p3

    .line 63
    :cond_6
    move p2, p1

    .line 64
    move p1, v0

    .line 65
    goto :goto_2

    .line 66
    :cond_7
    move p2, p1

    .line 67
    :goto_2
    sget-object p3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    monitor-exit p0

    .line 70
    if-eqz p1, :cond_8

    .line 72
    const/4 p1, 0x0

    .line 73
    iput-object p1, p0, Lokhttp3/internal/connection/e;->q:Lokhttp3/internal/connection/c;

    .line 75
    iget-object p1, p0, Lokhttp3/internal/connection/e;->j:Lokhttp3/internal/connection/f;

    .line 77
    if-eqz p1, :cond_8

    .line 79
    invoke-virtual {p1}, Lokhttp3/internal/connection/f;->w()V

    .line 82
    :cond_8
    if-eqz p2, :cond_9

    .line 84
    invoke-direct {p0, p4}, Lokhttp3/internal/connection/e;->d(Ljava/io/IOException;)Ljava/io/IOException;

    .line 87
    move-result-object p1

    .line 88
    return-object p1

    .line 89
    :cond_9
    :goto_3
    return-object p4

    .line 90
    :goto_4
    monitor-exit p0

    .line 91
    throw p1
.end method

.method public final t(Ljava/io/IOException;)Ljava/io/IOException;
    .locals 2
    .param p1    # Ljava/io/IOException;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->o:Z

    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput-boolean v1, p0, Lokhttp3/internal/connection/e;->o:Z

    .line 9
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->m:Z

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-boolean v0, p0, Lokhttp3/internal/connection/e;->n:Z

    .line 15
    if-nez v0, :cond_0

    .line 17
    const/4 v1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :catchall_0
    move-exception p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    monitor-exit p0

    .line 24
    if-eqz v1, :cond_1

    .line 26
    invoke-direct {p0, p1}, Lokhttp3/internal/connection/e;->d(Ljava/io/IOException;)Ljava/io/IOException;

    .line 29
    move-result-object p1

    .line 30
    :cond_1
    return-object p1

    .line 31
    :goto_1
    monitor-exit p0

    .line 32
    throw p1
.end method

.method public final u()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->b:Lokhttp3/d0;

    .line 3
    invoke-virtual {v0}, Lokhttp3/d0;->q()Lokhttp3/v;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lokhttp3/v;->V()Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final v()Ljava/net/Socket;
    .locals 6
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->j:Lokhttp3/internal/connection/f;

    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 6
    sget-boolean v1, Lgc/f;->h:Z

    .line 8
    if-eqz v1, :cond_1

    .line 10
    invoke-static {v0}, Ljava/lang/Thread;->holdsLock(Ljava/lang/Object;)Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance v1, Ljava/lang/AssertionError;

    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    .line 21
    const-string v3, "Thread "

    .line 23
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    const-string v3, " MUST hold lock on "

    .line 39
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    move-result-object v0

    .line 49
    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 52
    throw v1

    .line 53
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lokhttp3/internal/connection/f;->r()Ljava/util/List;

    .line 56
    move-result-object v1

    .line 57
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 60
    move-result-object v2

    .line 61
    const/4 v3, 0x0

    .line 62
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    move-result v4

    .line 66
    const/4 v5, -0x1

    .line 67
    if-eqz v4, :cond_3

    .line 69
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    move-result-object v4

    .line 73
    check-cast v4, Ljava/lang/ref/Reference;

    .line 75
    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 78
    move-result-object v4

    .line 79
    invoke-static {v4, p0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    move-result v4

    .line 83
    if-eqz v4, :cond_2

    .line 85
    goto :goto_2

    .line 86
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    move v3, v5

    .line 90
    :goto_2
    if-eq v3, v5, :cond_5

    .line 92
    invoke-interface {v1, v3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 95
    const/4 v2, 0x0

    .line 96
    iput-object v2, p0, Lokhttp3/internal/connection/e;->j:Lokhttp3/internal/connection/f;

    .line 98
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_4

    .line 104
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 107
    move-result-wide v3

    .line 108
    invoke-virtual {v0, v3, v4}, Lokhttp3/internal/connection/f;->F(J)V

    .line 111
    iget-object v1, p0, Lokhttp3/internal/connection/e;->d:Lokhttp3/internal/connection/g;

    .line 113
    invoke-virtual {v1, v0}, Lokhttp3/internal/connection/g;->c(Lokhttp3/internal/connection/f;)Z

    .line 116
    move-result v1

    .line 117
    if-eqz v1, :cond_4

    .line 119
    invoke-virtual {v0}, Lokhttp3/internal/connection/f;->c()Ljava/net/Socket;

    .line 122
    move-result-object v0

    .line 123
    return-object v0

    .line 124
    :cond_4
    return-object v2

    .line 125
    :cond_5
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 127
    const-string v1, "Check failed."

    .line 129
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 132
    throw v0
.end method

.method public final w()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->i:Lokhttp3/internal/connection/d;

    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 6
    invoke-virtual {v0}, Lokhttp3/internal/connection/d;->e()Z

    .line 9
    move-result v0

    .line 10
    return v0
.end method

.method public final x(Lokhttp3/internal/connection/f;)V
    .locals 0
    .param p1    # Lokhttp3/internal/connection/f;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lokhttp3/internal/connection/e;->r:Lokhttp3/internal/connection/f;

    .line 3
    return-void
.end method

.method public y()Lokio/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->f:Lokhttp3/internal/connection/e$c;

    .line 3
    return-object v0
.end method

.method public y1()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public z()Lokhttp3/d0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/e;->b:Lokhttp3/d0;

    .line 3
    return-object v0
.end method
