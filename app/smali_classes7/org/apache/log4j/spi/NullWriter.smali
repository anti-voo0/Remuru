.class Lorg/apache/log4j/spi/NullWriter;
.super Ljava/io/Writer;
.source "NullWriter.java"

# interfaces
.implements Ljava/lang/AutoCloseable;


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/io/Writer;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public close()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public flush()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public write([CII)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
