.class final Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord$1;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;
.source "ResourceLeakDetector.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x66a425649ae293abL


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$TraceRecord;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/ResourceLeakDetector$1;)V

    .line 5
    return-void
.end method


# virtual methods
.method public fillInStackTrace()Ljava/lang/Throwable;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method
