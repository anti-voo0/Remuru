.class abstract Lorg/jsoup/helper/g;
.super Ljava/lang/Object;
.source "RequestExecutor.java"


# instance fields
.field final a:Lorg/jsoup/helper/d$d;

.field final b:Lorg/jsoup/helper/d$e;


# direct methods
.method constructor <init>(Lorg/jsoup/helper/d$d;Lorg/jsoup/helper/d$e;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lorg/jsoup/helper/g;->a:Lorg/jsoup/helper/d$d;

    .line 6
    iput-object p2, p0, Lorg/jsoup/helper/g;->b:Lorg/jsoup/helper/d$e;

    .line 8
    return-void
.end method


# virtual methods
.method abstract a()Lorg/jsoup/helper/d$e;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method abstract b()Ljava/io/InputStream;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method abstract c()V
.end method
