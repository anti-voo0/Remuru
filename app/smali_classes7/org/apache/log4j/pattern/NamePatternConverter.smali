.class public abstract Lorg/apache/log4j/pattern/NamePatternConverter;
.super Lorg/apache/log4j/pattern/LoggingEventPatternConverter;
.source "NamePatternConverter.java"


# instance fields
.field private final abbreviator:Lorg/apache/log4j/pattern/NameAbbreviator;


# direct methods
.method protected constructor <init>(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lorg/apache/log4j/pattern/LoggingEventPatternConverter;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    if-eqz p3, :cond_0

    .line 6
    array-length p1, p3

    .line 7
    if-lez p1, :cond_0

    .line 9
    const/4 p1, 0x0

    .line 10
    aget-object p1, p3, p1

    .line 12
    invoke-static {p1}, Lorg/apache/log4j/pattern/NameAbbreviator;->getAbbreviator(Ljava/lang/String;)Lorg/apache/log4j/pattern/NameAbbreviator;

    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lorg/apache/log4j/pattern/NamePatternConverter;->abbreviator:Lorg/apache/log4j/pattern/NameAbbreviator;

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-static {}, Lorg/apache/log4j/pattern/NameAbbreviator;->getDefaultAbbreviator()Lorg/apache/log4j/pattern/NameAbbreviator;

    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, Lorg/apache/log4j/pattern/NamePatternConverter;->abbreviator:Lorg/apache/log4j/pattern/NameAbbreviator;

    .line 25
    return-void
.end method


# virtual methods
.method protected final abbreviate(ILjava/lang/StringBuffer;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/log4j/pattern/NamePatternConverter;->abbreviator:Lorg/apache/log4j/pattern/NameAbbreviator;

    .line 3
    invoke-virtual {v0, p1, p2}, Lorg/apache/log4j/pattern/NameAbbreviator;->abbreviate(ILjava/lang/StringBuffer;)V

    .line 6
    return-void
.end method
