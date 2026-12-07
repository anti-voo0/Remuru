.class public final Lokhttp3/f0;
.super Ljava/lang/Object;
.source "Response.kt"

# interfaces
.implements Ljava/io/Closeable;
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/f0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Response.kt\nokhttp3/Response\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,455:1\n1#2:456\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010 \n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008!\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001:\u00011B}\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0000\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0000\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008 \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\nH\u0007\u00a2\u0006\u0004\u0008\"\u0010#J\u001b\u0010&\u001a\u0008\u0012\u0004\u0012\u00020\u00060%2\u0006\u0010$\u001a\u00020\u0006\u00a2\u0006\u0004\u0008&\u0010\'J%\u0010)\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020\u00062\n\u0008\u0002\u0010(\u001a\u0004\u0018\u00010\u0006H\u0007\u00a2\u0006\u0004\u0008)\u0010*J\u000f\u0010+\u001a\u00020\u000cH\u0007\u00a2\u0006\u0004\u0008+\u0010,J\r\u0010-\u001a\u00020\u000c\u00a2\u0006\u0004\u0008-\u0010,J\u0015\u0010/\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u0013\u00a2\u0006\u0004\u0008/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u000eH\u0007\u00a2\u0006\u0004\u00081\u00102J\r\u00104\u001a\u000203\u00a2\u0006\u0004\u00084\u00105J\u0011\u00106\u001a\u0004\u0018\u00010\u0000H\u0007\u00a2\u0006\u0004\u00086\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0000H\u0007\u00a2\u0006\u0004\u00088\u00107J\u0011\u00109\u001a\u0004\u0018\u00010\u0000H\u0007\u00a2\u0006\u0004\u00089\u00107J\u0013\u0010;\u001a\u0008\u0012\u0004\u0012\u00020:0%\u00a2\u0006\u0004\u0008;\u0010<J\u000f\u0010>\u001a\u00020=H\u0007\u00a2\u0006\u0004\u0008>\u0010?J\u000f\u0010@\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008@\u0010AJ\u000f\u0010B\u001a\u00020\u0013H\u0007\u00a2\u0006\u0004\u0008B\u0010AJ\u000f\u0010D\u001a\u00020CH\u0016\u00a2\u0006\u0004\u0008D\u0010EJ\u000f\u0010F\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008F\u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0007\u00a2\u0006\u000c\n\u0004\u00081\u0010G\u001a\u0004\u0008H\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0007\u00a2\u0006\u000c\n\u0004\u0008>\u0010I\u001a\u0004\u0008J\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0007\u00a2\u0006\u000c\n\u0004\u00088\u0010K\u001a\u0004\u0008L\u0010!R\u0017\u0010\t\u001a\u00020\u00088\u0007\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010M\u001a\u0004\u0008N\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007\u00a2\u0006\u000c\n\u0004\u0008\"\u0010O\u001a\u0004\u0008P\u0010#R\u0017\u0010\r\u001a\u00020\u000c8\u0007\u00a2\u0006\u000c\n\u0004\u0008+\u0010Q\u001a\u0004\u0008R\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007\u00a2\u0006\u000c\n\u0004\u0008 \u0010S\u001a\u0004\u0008T\u00102R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00008\u0007\u00a2\u0006\u000c\n\u0004\u00086\u0010U\u001a\u0004\u0008V\u00107R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00008\u0007\u00a2\u0006\u000c\n\u0004\u00089\u0010U\u001a\u0004\u0008W\u00107R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00008\u0007\u00a2\u0006\u000c\n\u0004\u0008X\u0010U\u001a\u0004\u0008Y\u00107R\u0017\u0010\u0014\u001a\u00020\u00138\u0007\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010Z\u001a\u0004\u0008[\u0010AR\u0017\u0010\u0015\u001a\u00020\u00138\u0007\u00a2\u0006\u000c\n\u0004\u0008\\\u0010Z\u001a\u0004\u0008]\u0010AR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0001X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008^\u0010_\u001a\u0004\u0008`\u0010aR\u0018\u0010d\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008b\u0010cR\u0011\u0010h\u001a\u00020e8F\u00a2\u0006\u0006\u001a\u0004\u0008f\u0010gR\u0011\u0010j\u001a\u00020e8F\u00a2\u0006\u0006\u001a\u0004\u0008i\u0010gR\u0011\u0010l\u001a\u00020=8G\u00a2\u0006\u0006\u001a\u0004\u0008k\u0010?\u00a8\u0006m"
    }
    d2 = {
        "Lokhttp3/f0;",
        "Ljava/io/Closeable;",
        "Lokhttp3/d0;",
        "request",
        "Lokhttp3/c0;",
        "protocol",
        "",
        "message",
        "",
        "code",
        "Lokhttp3/t;",
        "handshake",
        "Lokhttp3/u;",
        "headers",
        "Lokhttp3/g0;",
        "body",
        "networkResponse",
        "cacheResponse",
        "priorResponse",
        "",
        "sentRequestAtMillis",
        "receivedResponseAtMillis",
        "Lokhttp3/internal/connection/c;",
        "exchange",
        "<init>",
        "(Lokhttp3/d0;Lokhttp3/c0;Ljava/lang/String;ILokhttp3/t;Lokhttp3/u;Lokhttp3/g0;Lokhttp3/f0;Lokhttp3/f0;Lokhttp3/f0;JJLokhttp3/internal/connection/c;)V",
        "p",
        "()Lokhttp3/d0;",
        "k",
        "()Lokhttp3/c0;",
        "d",
        "()I",
        "g",
        "()Ljava/lang/String;",
        "e",
        "()Lokhttp3/t;",
        "name",
        "",
        "K",
        "(Ljava/lang/String;)Ljava/util/List;",
        "defaultValue",
        "D",
        "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;",
        "f",
        "()Lokhttp3/u;",
        "c0",
        "byteCount",
        "T",
        "(J)Lokhttp3/g0;",
        "a",
        "()Lokhttp3/g0;",
        "Lokhttp3/f0$a;",
        "R",
        "()Lokhttp3/f0$a;",
        "h",
        "()Lokhttp3/f0;",
        "c",
        "i",
        "Lokhttp3/h;",
        "x",
        "()Ljava/util/List;",
        "Lokhttp3/d;",
        "b",
        "()Lokhttp3/d;",
        "r",
        "()J",
        "o",
        "",
        "close",
        "()V",
        "toString",
        "Lokhttp3/d0;",
        "a0",
        "Lokhttp3/c0;",
        "W",
        "Ljava/lang/String;",
        "P",
        "I",
        "y",
        "Lokhttp3/t;",
        "A",
        "Lokhttp3/u;",
        "L",
        "Lokhttp3/g0;",
        "t",
        "Lokhttp3/f0;",
        "Q",
        "v",
        "j",
        "V",
        "J",
        "b0",
        "l",
        "Z",
        "m",
        "Lokhttp3/internal/connection/c;",
        "z",
        "()Lokhttp3/internal/connection/c;",
        "n",
        "Lokhttp3/d;",
        "lazyCacheControl",
        "",
        "z3",
        "()Z",
        "isSuccessful",
        "N",
        "isRedirect",
        "u",
        "cacheControl",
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
        "SMAP\nResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Response.kt\nokhttp3/Response\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,455:1\n1#2:456\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lokhttp3/d0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lokhttp3/c0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:I

.field private final e:Lokhttp3/t;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final f:Lokhttp3/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Lokhttp3/g0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final h:Lokhttp3/f0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final i:Lokhttp3/f0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final j:Lokhttp3/f0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final k:J

.field private final l:J

.field private final m:Lokhttp3/internal/connection/c;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private n:Lokhttp3/d;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lokhttp3/d0;Lokhttp3/c0;Ljava/lang/String;ILokhttp3/t;Lokhttp3/u;Lokhttp3/g0;Lokhttp3/f0;Lokhttp3/f0;Lokhttp3/f0;JJLokhttp3/internal/connection/c;)V
    .locals 1
    .param p1    # Lokhttp3/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lokhttp3/c0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lokhttp3/t;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lokhttp3/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Lokhttp3/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lokhttp3/f0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lokhttp3/f0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Lokhttp3/f0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p15    # Lokhttp3/internal/connection/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "request"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "protocol"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "message"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "headers"

    .line 18
    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    iput-object p1, p0, Lokhttp3/f0;->a:Lokhttp3/d0;

    .line 26
    iput-object p2, p0, Lokhttp3/f0;->b:Lokhttp3/c0;

    .line 28
    iput-object p3, p0, Lokhttp3/f0;->c:Ljava/lang/String;

    .line 30
    iput p4, p0, Lokhttp3/f0;->d:I

    .line 32
    iput-object p5, p0, Lokhttp3/f0;->e:Lokhttp3/t;

    .line 34
    iput-object p6, p0, Lokhttp3/f0;->f:Lokhttp3/u;

    .line 36
    iput-object p7, p0, Lokhttp3/f0;->g:Lokhttp3/g0;

    .line 38
    iput-object p8, p0, Lokhttp3/f0;->h:Lokhttp3/f0;

    .line 40
    iput-object p9, p0, Lokhttp3/f0;->i:Lokhttp3/f0;

    .line 42
    iput-object p10, p0, Lokhttp3/f0;->j:Lokhttp3/f0;

    .line 44
    iput-wide p11, p0, Lokhttp3/f0;->k:J

    .line 46
    iput-wide p13, p0, Lokhttp3/f0;->l:J

    .line 48
    move-object/from16 p1, p15

    .line 50
    iput-object p1, p0, Lokhttp3/f0;->m:Lokhttp3/internal/connection/c;

    .line 52
    return-void
.end method

.method public static synthetic H(Lokhttp3/f0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokhttp3/f0;->D(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public final A()Lokhttp3/t;
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "handshake"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->e:Lokhttp3/t;

    .line 3
    return-object v0
.end method

.method public final C(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "name"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, Lokhttp3/f0;->D(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final D(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "name"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokhttp3/f0;->f:Lokhttp3/u;

    .line 8
    invoke-virtual {v0, p1}, Lokhttp3/u;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object p1

    .line 12
    if-nez p1, :cond_0

    .line 14
    return-object p2

    .line 15
    :cond_0
    return-object p1
.end method

.method public final K(Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "name"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokhttp3/f0;->f:Lokhttp3/u;

    .line 8
    invoke-virtual {v0, p1}, Lokhttp3/u;->t(Ljava/lang/String;)Ljava/util/List;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final L()Lokhttp3/u;
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "headers"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->f:Lokhttp3/u;

    .line 3
    return-object v0
.end method

.method public final N()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lokhttp3/f0;->d:I

    .line 3
    const/16 v1, 0x133

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/16 v1, 0x134

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    packed-switch v0, :pswitch_data_0

    .line 14
    const/4 v0, 0x0

    .line 15
    return v0

    .line 16
    :cond_0
    :pswitch_0
    const/4 v0, 0x1

    .line 17
    return v0

    .line 11
    nop

    :pswitch_data_0
    .packed-switch 0x12c
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final P()Ljava/lang/String;
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "message"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final Q()Lokhttp3/f0;
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "networkResponse"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->h:Lokhttp3/f0;

    .line 3
    return-object v0
.end method

.method public final R()Lokhttp3/f0$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lokhttp3/f0$a;

    .line 3
    invoke-direct {v0, p0}, Lokhttp3/f0$a;-><init>(Lokhttp3/f0;)V

    .line 6
    return-object v0
.end method

.method public final T(J)Lokhttp3/g0;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->g:Lokhttp3/g0;

    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 6
    invoke-virtual {v0}, Lokhttp3/g0;->source()Lokio/n;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0}, Lokio/n;->peek()Lokio/n;

    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lokio/l;

    .line 16
    invoke-direct {v1}, Lokio/l;-><init>()V

    .line 19
    move-object v2, v0

    .line 20
    check-cast v2, Lokio/w0;

    .line 22
    invoke-virtual {v2, p1, p2}, Lokio/w0;->request(J)Z

    .line 25
    iget-object v2, v2, Lokio/w0;->b:Lokio/l;

    .line 27
    invoke-virtual {v2}, Lokio/l;->size()J

    .line 30
    move-result-wide v2

    .line 31
    invoke-static {p1, p2, v2, v3}, Ljava/lang/Math;->min(JJ)J

    .line 34
    move-result-wide p1

    .line 35
    invoke-virtual {v1, v0, p1, p2}, Lokio/l;->m0(Lokio/c1;J)Lokio/l;

    .line 38
    sget-object p1, Lokhttp3/g0;->b:Lokhttp3/g0$b;

    .line 40
    iget-object p2, p0, Lokhttp3/f0;->g:Lokhttp3/g0;

    .line 42
    invoke-virtual {p2}, Lokhttp3/g0;->h()Lokhttp3/x;

    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {v1}, Lokio/l;->size()J

    .line 49
    move-result-wide v2

    .line 50
    invoke-virtual {p1, v1, p2, v2, v3}, Lokhttp3/g0$b;->f(Lokio/n;Lokhttp3/x;J)Lokhttp3/g0;

    .line 53
    move-result-object p1

    .line 54
    return-object p1
.end method

.method public final V()Lokhttp3/f0;
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "priorResponse"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->j:Lokhttp3/f0;

    .line 3
    return-object v0
.end method

.method public final W()Lokhttp3/c0;
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "protocol"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->b:Lokhttp3/c0;

    .line 3
    return-object v0
.end method

.method public final Z()J
    .locals 2
    .annotation build Lkotlin/jvm/JvmName;
        name = "receivedResponseAtMillis"
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokhttp3/f0;->l:J

    .line 3
    return-wide v0
.end method

.method public final a()Lokhttp3/g0;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "body"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_body"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->g:Lokhttp3/g0;

    .line 3
    return-object v0
.end method

.method public final a0()Lokhttp3/d0;
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "request"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->a:Lokhttp3/d0;

    .line 3
    return-object v0
.end method

.method public final b()Lokhttp3/d;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "cacheControl"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_cacheControl"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokhttp3/f0;->u()Lokhttp3/d;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final b0()J
    .locals 2
    .annotation build Lkotlin/jvm/JvmName;
        name = "sentRequestAtMillis"
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokhttp3/f0;->k:J

    .line 3
    return-wide v0
.end method

.method public final c()Lokhttp3/f0;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "cacheResponse"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_cacheResponse"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->i:Lokhttp3/f0;

    .line 3
    return-object v0
.end method

.method public final c0()Lokhttp3/u;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->m:Lokhttp3/internal/connection/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lokhttp3/internal/connection/c;->v()Lokhttp3/u;

    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 12
    const-string v1, "trailers not available"

    .line 14
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    throw v0
.end method

.method public close()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->g:Lokhttp3/g0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lokhttp3/g0;->close()V

    .line 8
    return-void

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    const-string v1, "response is not eligible for a body and must not be closed"

    .line 13
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    throw v0
.end method

.method public final d()I
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "code"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_code"
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lokhttp3/f0;->d:I

    .line 3
    return v0
.end method

.method public final e()Lokhttp3/t;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "handshake"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_handshake"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->e:Lokhttp3/t;

    .line 3
    return-object v0
.end method

.method public final f()Lokhttp3/u;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "headers"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_headers"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->f:Lokhttp3/u;

    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "message"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_message"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final h()Lokhttp3/f0;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "networkResponse"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_networkResponse"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->h:Lokhttp3/f0;

    .line 3
    return-object v0
.end method

.method public final i()Lokhttp3/f0;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "priorResponse"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_priorResponse"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->j:Lokhttp3/f0;

    .line 3
    return-object v0
.end method

.method public final k()Lokhttp3/c0;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "protocol"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_protocol"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->b:Lokhttp3/c0;

    .line 3
    return-object v0
.end method

.method public final o()J
    .locals 2
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "receivedResponseAtMillis"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_receivedResponseAtMillis"
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokhttp3/f0;->l:J

    .line 3
    return-wide v0
.end method

.method public final p()Lokhttp3/d0;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "request"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_request"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->a:Lokhttp3/d0;

    .line 3
    return-object v0
.end method

.method public final r()J
    .locals 2
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "sentRequestAtMillis"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_sentRequestAtMillis"
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lokhttp3/f0;->k:J

    .line 3
    return-wide v0
.end method

.method public final t()Lokhttp3/g0;
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "body"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->g:Lokhttp3/g0;

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Response{protocol="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lokhttp3/f0;->b:Lokhttp3/c0;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", code="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Lokhttp3/f0;->d:I

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", message="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Lokhttp3/f0;->c:Ljava/lang/String;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", url="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-object v1, p0, Lokhttp3/f0;->a:Lokhttp3/d0;

    .line 40
    invoke-virtual {v1}, Lokhttp3/d0;->q()Lokhttp3/v;

    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    const/16 v1, 0x7d

    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 52
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    move-result-object v0

    .line 56
    return-object v0
.end method

.method public final u()Lokhttp3/d;
    .locals 2
    .annotation build Lkotlin/jvm/JvmName;
        name = "cacheControl"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->n:Lokhttp3/d;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Lokhttp3/d;->n:Lokhttp3/d$b;

    .line 7
    iget-object v1, p0, Lokhttp3/f0;->f:Lokhttp3/u;

    .line 9
    invoke-virtual {v0, v1}, Lokhttp3/d$b;->c(Lokhttp3/u;)Lokhttp3/d;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lokhttp3/f0;->n:Lokhttp3/d;

    .line 15
    :cond_0
    return-object v0
.end method

.method public final v()Lokhttp3/f0;
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "cacheResponse"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->i:Lokhttp3/f0;

    .line 3
    return-object v0
.end method

.method public final x()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lokhttp3/h;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->f:Lokhttp3/u;

    .line 3
    iget v1, p0, Lokhttp3/f0;->d:I

    .line 5
    const/16 v2, 0x191

    .line 7
    if-eq v1, v2, :cond_1

    .line 9
    const/16 v2, 0x197

    .line 11
    if-eq v1, v2, :cond_0

    .line 13
    sget-object v0, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 15
    return-object v0

    .line 16
    :cond_0
    const-string v1, "Proxy-Authenticate"

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const-string v1, "WWW-Authenticate"

    .line 21
    :goto_0
    invoke-static {v0, v1}, Lokhttp3/internal/http/e;->b(Lokhttp3/u;Ljava/lang/String;)Ljava/util/List;

    .line 24
    move-result-object v0

    .line 25
    return-object v0
.end method

.method public final y()I
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "code"
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lokhttp3/f0;->d:I

    .line 3
    return v0
.end method

.method public final z()Lokhttp3/internal/connection/c;
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "exchange"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/f0;->m:Lokhttp3/internal/connection/c;

    .line 3
    return-object v0
.end method

.method public final z3()Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lokhttp3/f0;->d:I

    .line 3
    const/16 v1, 0xc8

    .line 5
    const/4 v2, 0x0

    .line 6
    if-gt v1, v0, :cond_0

    .line 8
    const/16 v1, 0x12c

    .line 10
    if-ge v0, v1, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    return v2
.end method
