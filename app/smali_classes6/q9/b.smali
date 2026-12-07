.class public Lq9/b;
.super Lq9/e;
.source "LocalServerCollector.java"


# static fields
.field private static c:Lorg/apache/log4j/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/sand/airdroidkid/common/configs/log/e;->c:Lcom/sand/airdroidkid/common/configs/log/e$a;

    .line 3
    const-string v1, "LocalServerCollector"

    .line 5
    invoke-virtual {v0, v1}, Lcom/sand/airdroidkid/common/configs/log/e$a;->f(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lq9/b;->c:Lorg/apache/log4j/Logger;

    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lq9/e;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public b()J
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Lq9/d;->g:J

    .line 3
    return-wide v0
.end method
