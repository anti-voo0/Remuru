.class final Lretrofit2/m$c;
.super Lokhttp3/g0;
.source "OkHttpCall.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lretrofit2/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "c"
.end annotation


# instance fields
.field private final c:Lokhttp3/x;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private final d:J


# direct methods
.method constructor <init>(Lokhttp3/x;J)V
    .locals 0
    .param p1    # Lokhttp3/x;
        .annotation runtime Ltb/h;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Lokhttp3/g0;-><init>()V

    .line 4
    iput-object p1, p0, Lretrofit2/m$c;->c:Lokhttp3/x;

    .line 6
    iput-wide p2, p0, Lretrofit2/m$c;->d:J

    .line 8
    return-void
.end method


# virtual methods
.method public g()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lretrofit2/m$c;->d:J

    .line 3
    return-wide v0
.end method

.method public h()Lokhttp3/x;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lretrofit2/m$c;->c:Lokhttp3/x;

    .line 3
    return-object v0
.end method

.method public source()Lokio/n;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "Cannot read raw response body of a converted body."

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method
