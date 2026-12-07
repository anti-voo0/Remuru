.class final Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString$AsciiCaseInsensitiveCharEqualityComparator;
.super Ljava/lang/Object;
.source "AsciiString.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString$CharEqualityComparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "AsciiCaseInsensitiveCharEqualityComparator"
.end annotation


# static fields
.field static final INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString$AsciiCaseInsensitiveCharEqualityComparator;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString$AsciiCaseInsensitiveCharEqualityComparator;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString$AsciiCaseInsensitiveCharEqualityComparator;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString$AsciiCaseInsensitiveCharEqualityComparator;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString$AsciiCaseInsensitiveCharEqualityComparator;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public equals(CC)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->access$000(CC)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method
