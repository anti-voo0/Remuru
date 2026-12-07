.class public final Lokhttp3/g0$b$a;
.super Lokhttp3/g0;
.source "ResponseBody.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/g0$b;->f(Lokio/n;Lokhttp3/x;J)Lokhttp3/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "okhttp3/g0$b$a",
        "Lokhttp3/g0;",
        "Lokhttp3/x;",
        "h",
        "()Lokhttp3/x;",
        "",
        "g",
        "()J",
        "Lokio/n;",
        "source",
        "()Lokio/n;",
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
.field final synthetic c:Lokhttp3/x;

.field final synthetic d:J

.field final synthetic e:Lokio/n;


# direct methods
.method constructor <init>(Lokhttp3/x;JLokio/n;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lokhttp3/g0$b$a;->c:Lokhttp3/x;

    .line 3
    iput-wide p2, p0, Lokhttp3/g0$b$a;->d:J

    .line 5
    iput-object p4, p0, Lokhttp3/g0$b$a;->e:Lokio/n;

    .line 7
    invoke-direct {p0}, Lokhttp3/g0;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public g()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lokhttp3/g0$b$a;->d:J

    .line 3
    return-wide v0
.end method

.method public h()Lokhttp3/x;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/g0$b$a;->c:Lokhttp3/x;

    .line 3
    return-object v0
.end method

.method public source()Lokio/n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokhttp3/g0$b$a;->e:Lokio/n;

    .line 3
    return-object v0
.end method
