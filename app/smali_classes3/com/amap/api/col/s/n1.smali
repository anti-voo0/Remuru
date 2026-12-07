.class public final Lcom/amap/api/col/s/n1;
.super Lcom/amap/api/col/s/p1;
.source "ADDNumEncryptProcessor.java"


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/amap/api/col/s/p1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/amap/api/col/s/p1;-><init>(Lcom/amap/api/col/s/p1;)V

    return-void
.end method


# virtual methods
.method protected final a([B)[B
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Lcom/amap/api/col/s/u0;->g([B)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    const-string v0, "||1"

    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1}, Lcom/amap/api/col/s/u0;->p(Ljava/lang/String;)[B

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
