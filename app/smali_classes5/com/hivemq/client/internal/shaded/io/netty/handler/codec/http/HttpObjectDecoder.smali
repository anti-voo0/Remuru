.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;
.source "HttpObjectDecoder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field public static final DEFAULT_ALLOW_DUPLICATE_CONTENT_LENGTHS:Z = false

.field public static final DEFAULT_ALLOW_PARTIAL_CHUNKS:Z = true

.field public static final DEFAULT_CHUNKED_SUPPORTED:Z = true

.field public static final DEFAULT_INITIAL_BUFFER_SIZE:I = 0x80

.field public static final DEFAULT_MAX_CHUNK_SIZE:I = 0x2000

.field public static final DEFAULT_MAX_HEADER_SIZE:I = 0x2000

.field public static final DEFAULT_MAX_INITIAL_LINE_LENGTH:I = 0x1000

.field public static final DEFAULT_VALIDATE_HEADERS:Z = true

.field private static final ISO_CONTROL_OR_WHITESPACE:[Z

.field private static final LATIN_WHITESPACE:[Z

.field private static final SKIP_CONTROL_CHARS_BYTES:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field private static final SP_LENIENT_BYTES:[Z


# instance fields
.field private final allowDuplicateContentLengths:Z

.field private final allowPartialChunks:Z

.field private chunkSize:J

.field private final chunkedSupported:Z

.field private contentLength:J

.field private currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

.field private final headerParser:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;

.field private final lineParser:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;

.field private final maxChunkSize:I

.field private message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

.field private name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

.field private final parserScratchBuffer:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

.field private final resetRequested:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private trailer:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

.field protected final validateHeaders:Z

.field private value:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    const/16 v0, 0x100

    .line 3
    new-array v1, v0, [Z

    .line 5
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->SP_LENIENT_BYTES:[Z

    .line 7
    const/16 v2, 0xa0

    .line 9
    const/4 v3, 0x1

    .line 10
    aput-boolean v3, v1, v2

    .line 12
    const/16 v2, 0x89

    .line 14
    aput-boolean v3, v1, v2

    .line 16
    const/16 v2, 0x8b

    .line 18
    aput-boolean v3, v1, v2

    .line 20
    const/16 v2, 0x8c

    .line 22
    aput-boolean v3, v1, v2

    .line 24
    const/16 v2, 0x8d

    .line 26
    aput-boolean v3, v1, v2

    .line 28
    new-array v1, v0, [Z

    .line 30
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->LATIN_WHITESPACE:[Z

    .line 32
    const/16 v1, -0x80

    .line 34
    move v2, v1

    .line 35
    :goto_0
    const/16 v4, 0x7f

    .line 37
    if-ge v2, v4, :cond_0

    .line 39
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->LATIN_WHITESPACE:[Z

    .line 41
    add-int/lit16 v5, v2, 0x80

    .line 43
    invoke-static {v2}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 46
    move-result v6

    .line 47
    aput-boolean v6, v4, v5

    .line 49
    add-int/lit8 v2, v2, 0x1

    .line 51
    int-to-byte v2, v2

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    new-array v0, v0, [Z

    .line 55
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->ISO_CONTROL_OR_WHITESPACE:[Z

    .line 57
    :goto_1
    if-ge v1, v4, :cond_3

    .line 59
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->ISO_CONTROL_OR_WHITESPACE:[Z

    .line 61
    add-int/lit16 v2, v1, 0x80

    .line 63
    invoke-static {v1}, Ljava/lang/Character;->isISOControl(I)Z

    .line 66
    move-result v5

    .line 67
    if-nez v5, :cond_2

    .line 69
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isWhitespace(B)Z

    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_1

    .line 75
    goto :goto_2

    .line 76
    :cond_1
    const/4 v5, 0x0

    .line 77
    goto :goto_3

    .line 78
    :cond_2
    :goto_2
    move v5, v3

    .line 79
    :goto_3
    aput-boolean v5, v0, v2

    .line 81
    add-int/lit8 v1, v1, 0x1

    .line 83
    int-to-byte v1, v1

    .line 84
    goto :goto_1

    .line 85
    :cond_3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$1;

    .line 87
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$1;-><init>()V

    .line 90
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->SKIP_CONTROL_CHARS_BYTES:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 92
    return-void
.end method

.method protected constructor <init>()V
    .locals 3

    .prologue
    const/16 v0, 0x2000

    const/4 v1, 0x1

    const/16 v2, 0x1000

    .line 1
    invoke-direct {p0, v2, v0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;-><init>(IIIZ)V

    return-void
.end method

.method protected constructor <init>(IIIZ)V
    .locals 6

    .prologue
    const/4 v5, 0x1

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    .line 2
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;-><init>(IIIZZ)V

    return-void
.end method

.method protected constructor <init>(IIIZZ)V
    .locals 7

    .prologue
    const/16 v6, 0x80

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    .line 3
    invoke-direct/range {v0 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;-><init>(IIIZZI)V

    return-void
.end method

.method protected constructor <init>(IIIZZI)V
    .locals 8

    .prologue
    const/4 v7, 0x0

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    move v6, p6

    .line 4
    invoke-direct/range {v0 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;-><init>(IIIZZIZ)V

    return-void
.end method

.method protected constructor <init>(IIIZZIZ)V
    .locals 9

    .prologue
    const/4 v8, 0x1

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    move v5, p5

    move v6, p6

    move/from16 v7, p7

    .line 5
    invoke-direct/range {v0 .. v8}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;-><init>(IIIZZIZZ)V

    return-void
.end method

.method protected constructor <init>(IIIZZIZZ)V
    .locals 2

    .prologue
    .line 6
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;-><init>()V

    const-wide/high16 v0, -0x8000000000000000L

    .line 7
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->contentLength:J

    .line 8
    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetRequested:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 9
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->SKIP_CONTROL_CHARS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 10
    const-string v0, "maxInitialLineLength"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositive(ILjava/lang/String;)I

    .line 11
    const-string v0, "maxHeaderSize"

    invoke-static {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositive(ILjava/lang/String;)I

    .line 12
    const-string v0, "maxChunkSize"

    invoke-static {p3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositive(ILjava/lang/String;)I

    .line 13
    invoke-static {p6}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->buffer(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    move-result-object p6

    iput-object p6, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->parserScratchBuffer:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 14
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;

    invoke-direct {v0, p0, p6, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->lineParser:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;

    .line 15
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;

    invoke-direct {p1, p6, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;I)V

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->headerParser:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;

    .line 16
    iput p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->maxChunkSize:I

    .line 17
    iput-boolean p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->chunkedSupported:Z

    .line 18
    iput-boolean p5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->validateHeaders:Z

    .line 19
    iput-boolean p7, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->allowDuplicateContentLengths:Z

    .line 20
    iput-boolean p8, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->allowPartialChunks:Z

    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 3
    return-object p0
.end method

.method static synthetic access$002(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 3
    return-object p1
.end method

.method static synthetic access$100()Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->SKIP_CONTROL_CHARS_BYTES:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 3
    return-object v0
.end method

.method static synthetic access$200()[Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->ISO_CONTROL_OR_WHITESPACE:[Z

    .line 3
    return-object v0
.end method

.method private contentLength()J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->contentLength:J

    .line 3
    const-wide/high16 v2, -0x8000000000000000L

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 11
    const-wide/16 v1, -0x1

    .line 13
    invoke-static {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->getContentLength(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;J)J

    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->contentLength:J

    .line 19
    :cond_0
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->contentLength:J

    .line 21
    return-wide v0
.end method

.method private static findEndOfString([BII)I
    .locals 1

    .prologue
    .line 1
    add-int/lit8 p2, p2, -0x1

    .line 3
    :goto_0
    if-le p2, p1, :cond_1

    .line 5
    aget-byte v0, p0, p2

    .line 7
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isWhitespace(B)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    add-int/lit8 p2, p2, 0x1

    .line 15
    return p2

    .line 16
    :cond_0
    add-int/lit8 p2, p2, -0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p0, 0x0

    .line 20
    return p0
.end method

.method private static findNonSPLenient([BII)I
    .locals 2

    .prologue
    .line 1
    :goto_0
    if-ge p1, p2, :cond_2

    .line 3
    aget-byte v0, p0, p1

    .line 5
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isSPLenient(B)Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    add-int/lit8 p1, p1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isWhitespace(B)Z

    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_1

    .line 20
    return p1

    .line 21
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 23
    const-string p1, "Invalid separator"

    .line 25
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p0

    .line 29
    :cond_2
    return p2
.end method

.method private static findNonWhitespace([BII)I
    .locals 2

    .prologue
    .line 1
    :goto_0
    if-ge p1, p2, :cond_2

    .line 3
    aget-byte v0, p0, p1

    .line 5
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isWhitespace(B)Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isOWS(B)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 18
    add-int/lit8 p1, p1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 23
    const-string p1, "Invalid separator, only a single space or horizontal tab allowed, but received a \'"

    .line 25
    const-string p2, "\' (0x"

    .line 27
    invoke-static {p1, v0, p2}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    move-result-object p1

    .line 31
    invoke-static {v0}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 34
    move-result-object p2

    .line 35
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    const-string p2, ")"

    .line 40
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    move-result-object p1

    .line 47
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p0

    .line 51
    :cond_2
    return p2
.end method

.method private static findSPLenient([BII)I
    .locals 1

    .prologue
    .line 1
    :goto_0
    if-ge p1, p2, :cond_1

    .line 3
    aget-byte v0, p0, p1

    .line 5
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isSPLenient(B)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return p1

    .line 12
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    return p2
.end method

.method private static getChunkSize([BII)I
    .locals 5

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->skipWhiteSpaces([BII)I

    .line 4
    move-result v0

    .line 5
    if-eq v0, p2, :cond_5

    .line 7
    add-int/2addr p1, v0

    .line 8
    sub-int/2addr p2, v0

    .line 9
    const/4 v0, 0x0

    .line 10
    move v1, v0

    .line 11
    :goto_0
    if-ge v0, p2, :cond_4

    .line 13
    add-int v2, p1, v0

    .line 15
    aget-byte v3, p0, v2

    .line 17
    invoke-static {v3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/StringUtil;->decodeHexNibble(B)I

    .line 20
    move-result v3

    .line 21
    const/4 v4, -0x1

    .line 22
    if-ne v3, v4, :cond_3

    .line 24
    aget-byte p0, p0, v2

    .line 26
    const/16 p1, 0x3b

    .line 28
    if-eq p0, p1, :cond_1

    .line 30
    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isControlOrWhitespaceAsciiChar(B)Z

    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_0

    .line 36
    goto :goto_1

    .line 37
    :cond_0
    new-instance p0, Ljava/lang/NumberFormatException;

    .line 39
    invoke-direct {p0}, Ljava/lang/NumberFormatException;-><init>()V

    .line 42
    throw p0

    .line 43
    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    new-instance p0, Ljava/lang/NumberFormatException;

    .line 48
    invoke-direct {p0}, Ljava/lang/NumberFormatException;-><init>()V

    .line 51
    throw p0

    .line 52
    :cond_3
    mul-int/lit8 v1, v1, 0x10

    .line 54
    add-int/2addr v1, v3

    .line 55
    add-int/lit8 v0, v0, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_4
    :goto_2
    return v1

    .line 59
    :cond_5
    new-instance p0, Ljava/lang/NumberFormatException;

    .line 61
    invoke-direct {p0}, Ljava/lang/NumberFormatException;-><init>()V

    .line 64
    throw p0
.end method

.method private invalidChunk(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/Exception;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->BAD_MESSAGE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 3
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent;

    .line 14
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 16
    invoke-direct {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 19
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->failure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 22
    move-result-object p2

    .line 23
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->setDecoderResult(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V

    .line 26
    const/4 p2, 0x0

    .line 27
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 29
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->trailer:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 31
    return-object p1
.end method

.method private invalidMessage(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/Exception;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->BAD_MESSAGE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 3
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 8
    move-result v0

    .line 9
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 14
    if-nez p1, :cond_0

    .line 16
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->createInvalidMessage()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 22
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 24
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;->failure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;

    .line 27
    move-result-object p2

    .line 28
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->setDecoderResult(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V

    .line 31
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 33
    const/4 p2, 0x0

    .line 34
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 36
    return-object p1
.end method

.method private static isControlOrWhitespaceAsciiChar(B)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->ISO_CONTROL_OR_WHITESPACE:[Z

    .line 3
    add-int/lit16 p0, p0, 0x80

    .line 5
    aget-boolean p0, v0, p0

    .line 7
    return p0
.end method

.method private static isOWS(B)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    if-eq p0, v0, :cond_1

    .line 5
    const/16 v0, 0x9

    .line 7
    if-ne p0, v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 13
    return p0
.end method

.method private static isSPLenient(B)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->SP_LENIENT_BYTES:[Z

    .line 3
    add-int/lit16 p0, p0, 0x80

    .line 5
    aget-boolean p0, v0, p0

    .line 7
    return p0
.end method

.method private static isWhitespace(B)Z
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->LATIN_WHITESPACE:[Z

    .line 3
    add-int/lit16 p0, p0, 0x80

    .line 5
    aget-boolean p0, v0, p0

    .line 7
    return p0
.end method

.method private static langAsciiString([BII)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    const-string p0, ""

    .line 5
    return-object p0

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    if-nez p1, :cond_2

    .line 9
    array-length p1, p0

    .line 10
    if-ne p2, p1, :cond_1

    .line 12
    new-instance p1, Ljava/lang/String;

    .line 14
    array-length p2, p0

    .line 15
    invoke-direct {p1, p0, v0, v0, p2}, Ljava/lang/String;-><init>([BIII)V

    .line 18
    return-object p1

    .line 19
    :cond_1
    new-instance p1, Ljava/lang/String;

    .line 21
    invoke-direct {p1, p0, v0, v0, p2}, Ljava/lang/String;-><init>([BIII)V

    .line 24
    return-object p1

    .line 25
    :cond_2
    new-instance v1, Ljava/lang/String;

    .line 27
    invoke-direct {v1, p0, v0, p1, p2}, Ljava/lang/String;-><init>([BIII)V

    .line 30
    return-object v1
.end method

.method private readHeaders(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 6
    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->headerParser:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;

    .line 9
    invoke-virtual {v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;->parse(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 12
    move-result-object v3

    .line 13
    const/4 v4, 0x0

    .line 14
    if-nez v3, :cond_0

    .line 16
    return-object v4

    .line 17
    :cond_0
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 20
    move-result v5

    .line 21
    :goto_0
    if-lez v5, :cond_5

    .line 23
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->array()[B

    .line 26
    move-result-object v6

    .line 27
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->arrayOffset()I

    .line 30
    move-result v7

    .line 31
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 34
    move-result v3

    .line 35
    add-int/2addr v3, v7

    .line 36
    aget-byte v7, v6, v3

    .line 38
    iget-object v8, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 40
    if-eqz v8, :cond_2

    .line 42
    const/16 v9, 0x20

    .line 44
    if-eq v7, v9, :cond_1

    .line 46
    const/16 v10, 0x9

    .line 48
    if-ne v7, v10, :cond_2

    .line 50
    :cond_1
    invoke-static {v6, v3, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->langAsciiString([BII)Ljava/lang/String;

    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 57
    move-result-object v3

    .line 58
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->value:Ljava/lang/String;

    .line 60
    new-instance v6, Ljava/lang/StringBuilder;

    .line 62
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 71
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    move-result-object v3

    .line 78
    iput-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->value:Ljava/lang/String;

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    if-eqz v8, :cond_3

    .line 83
    iget-object v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->value:Ljava/lang/String;

    .line 85
    invoke-virtual {v1, v8, v7}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->add(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 88
    :cond_3
    invoke-direct {p0, v6, v3, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->splitHeader([BII)V

    .line 91
    :goto_1
    invoke-virtual {v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;->parse(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 94
    move-result-object v3

    .line 95
    if-nez v3, :cond_4

    .line 97
    return-object v4

    .line 98
    :cond_4
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 101
    move-result v5

    .line 102
    goto :goto_0

    .line 103
    :cond_5
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 105
    if-eqz p1, :cond_6

    .line 107
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->value:Ljava/lang/String;

    .line 109
    invoke-virtual {v1, p1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->add(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 112
    :cond_6
    iput-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 114
    iput-object v4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->value:Ljava/lang/String;

    .line 116
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessageDecoderResult;

    .line 118
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->lineParser:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;

    .line 120
    iget v3, v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;->size:I

    .line 122
    iget v2, v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;->size:I

    .line 124
    invoke-direct {p1, v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessageDecoderResult;-><init>(II)V

    .line 127
    invoke-interface {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResultProvider;->setDecoderResult(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DecoderResult;)V

    .line 130
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->CONTENT_LENGTH:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 132
    invoke-virtual {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->getAll(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 135
    move-result-object v2

    .line 136
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 139
    move-result v3

    .line 140
    const/4 v4, 0x0

    .line 141
    if-nez v3, :cond_a

    .line 143
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->protocolVersion()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    .line 146
    move-result-object v3

    .line 147
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;->majorVersion()I

    .line 150
    move-result v5

    .line 151
    const/4 v6, 0x1

    .line 152
    if-lt v5, v6, :cond_8

    .line 154
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;->majorVersion()I

    .line 157
    move-result v5

    .line 158
    if-ne v5, v6, :cond_7

    .line 160
    invoke-virtual {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;->minorVersion()I

    .line 163
    move-result v3

    .line 164
    if-nez v3, :cond_7

    .line 166
    goto :goto_2

    .line 167
    :cond_7
    move v3, v4

    .line 168
    goto :goto_3

    .line 169
    :cond_8
    :goto_2
    move v3, v6

    .line 170
    :goto_3
    iget-boolean v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->allowDuplicateContentLengths:Z

    .line 172
    invoke-static {v2, v3, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->normalizeAndGetContentLength(Ljava/util/List;ZZ)J

    .line 175
    move-result-wide v7

    .line 176
    iput-wide v7, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->contentLength:J

    .line 178
    const-wide/16 v9, -0x1

    .line 180
    cmp-long v3, v7, v9

    .line 182
    if-eqz v3, :cond_a

    .line 184
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 187
    move-result-object v3

    .line 188
    check-cast v3, Ljava/lang/String;

    .line 190
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 193
    move-result-object v3

    .line 194
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 197
    move-result v5

    .line 198
    if-gt v5, v6, :cond_9

    .line 200
    iget-wide v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->contentLength:J

    .line 202
    invoke-static {v5, v6}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 205
    move-result-object v5

    .line 206
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    move-result v3

    .line 210
    if-nez v3, :cond_a

    .line 212
    :cond_9
    iget-wide v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->contentLength:J

    .line 214
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 217
    move-result-object v3

    .line 218
    invoke-virtual {v1, p1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 221
    :cond_a
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isContentAlwaysEmpty(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)Z

    .line 224
    move-result p1

    .line 225
    if-eqz p1, :cond_b

    .line 227
    invoke-static {v0, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->setTransferEncodingChunked(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;Z)V

    .line 230
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->SKIP_CONTROL_CHARS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 232
    return-object p1

    .line 233
    :cond_b
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->isTransferEncodingChunked(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)Z

    .line 236
    move-result p1

    .line 237
    if-eqz p1, :cond_d

    .line 239
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 242
    move-result p1

    .line 243
    if-nez p1, :cond_c

    .line 245
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->protocolVersion()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    .line 248
    move-result-object p1

    .line 249
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;->HTTP_1_1:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    .line 251
    if-ne p1, v1, :cond_c

    .line 253
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->handleTransferEncodingChunkedWithContentLength(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)V

    .line 256
    :cond_c
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_CHUNK_SIZE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 258
    return-object p1

    .line 259
    :cond_d
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->contentLength()J

    .line 262
    move-result-wide v0

    .line 263
    const-wide/16 v2, 0x0

    .line 265
    cmp-long p1, v0, v2

    .line 267
    if-ltz p1, :cond_e

    .line 269
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_FIXED_LENGTH_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 271
    return-object p1

    .line 272
    :cond_e
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_VARIABLE_LENGTH_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 274
    return-object p1
.end method

.method private readTrailingHeaders(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->headerParser:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;->parse(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 10
    return-object v2

    .line 11
    :cond_0
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->trailer:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 13
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 16
    move-result v4

    .line 17
    if-nez v4, :cond_1

    .line 19
    if-nez v3, :cond_1

    .line 21
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->EMPTY_LAST_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 23
    return-object p1

    .line 24
    :cond_1
    if-nez v3, :cond_2

    .line 26
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent;

    .line 28
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 30
    iget-boolean v6, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->validateHeaders:Z

    .line 32
    invoke-direct {v3, v5, v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Z)V

    .line 35
    iput-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->trailer:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 37
    :cond_2
    move-object v5, v2

    .line 38
    :goto_0
    if-lez v4, :cond_8

    .line 40
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->array()[B

    .line 43
    move-result-object v6

    .line 44
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->arrayOffset()I

    .line 47
    move-result v7

    .line 48
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 51
    move-result v8

    .line 52
    add-int/2addr v8, v7

    .line 53
    aget-byte v7, v6, v8

    .line 55
    if-eqz v5, :cond_4

    .line 57
    const/16 v9, 0x20

    .line 59
    if-eq v7, v9, :cond_3

    .line 61
    const/16 v9, 0x9

    .line 63
    if-ne v7, v9, :cond_4

    .line 65
    :cond_3
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 68
    move-result-object v4

    .line 69
    invoke-virtual {v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->getAll(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 72
    move-result-object v4

    .line 73
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 76
    move-result v7

    .line 77
    if-nez v7, :cond_6

    .line 79
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 82
    move-result v7

    .line 83
    add-int/lit8 v7, v7, -0x1

    .line 85
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 88
    move-result v1

    .line 89
    invoke-static {v6, v8, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->langAsciiString([BII)Ljava/lang/String;

    .line 92
    move-result-object v1

    .line 93
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 96
    move-result-object v1

    .line 97
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 100
    move-result-object v6

    .line 101
    check-cast v6, Ljava/lang/String;

    .line 103
    new-instance v8, Ljava/lang/StringBuilder;

    .line 105
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 108
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    move-result-object v1

    .line 118
    invoke-interface {v4, v7, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 121
    goto :goto_1

    .line 122
    :cond_4
    invoke-direct {p0, v6, v8, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->splitHeader([BII)V

    .line 125
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 127
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->CONTENT_LENGTH:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 129
    invoke-virtual {v4, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->contentEqualsIgnoreCase(Ljava/lang/CharSequence;)Z

    .line 132
    move-result v4

    .line 133
    if-nez v4, :cond_5

    .line 135
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->TRANSFER_ENCODING:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 137
    invoke-virtual {v4, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->contentEqualsIgnoreCase(Ljava/lang/CharSequence;)Z

    .line 140
    move-result v4

    .line 141
    if-nez v4, :cond_5

    .line 143
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->TRAILER:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 145
    invoke-virtual {v4, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->contentEqualsIgnoreCase(Ljava/lang/CharSequence;)Z

    .line 148
    move-result v4

    .line 149
    if-nez v4, :cond_5

    .line 151
    invoke-interface {v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->trailingHeaders()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 154
    move-result-object v4

    .line 155
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->value:Ljava/lang/String;

    .line 157
    invoke-virtual {v4, v1, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->add(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 160
    :cond_5
    iget-object v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 162
    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 164
    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->value:Ljava/lang/String;

    .line 166
    :cond_6
    :goto_1
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;->parse(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 169
    move-result-object v1

    .line 170
    if-nez v1, :cond_7

    .line 172
    return-object v2

    .line 173
    :cond_7
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 176
    move-result v4

    .line 177
    goto/16 :goto_0

    .line 179
    :cond_8
    iput-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->trailer:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 181
    return-object v3
.end method

.method private resetNow()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 6
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 8
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->value:Ljava/lang/String;

    .line 10
    const-wide/high16 v2, -0x8000000000000000L

    .line 12
    iput-wide v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->contentLength:J

    .line 14
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->lineParser:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;

    .line 16
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;->reset()V

    .line 19
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->headerParser:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;

    .line 21
    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$HeaderParser;->reset()V

    .line 24
    iput-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->trailer:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 26
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isDecodingRequest()Z

    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_0

    .line 32
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    .line 34
    if-eqz v0, :cond_0

    .line 36
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isSwitchingToNonHttp1Protocol(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;)Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 42
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->UPGRADED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 44
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 46
    return-void

    .line 47
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetRequested:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 49
    const/4 v1, 0x0

    .line 50
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->lazySet(Z)V

    .line 53
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->SKIP_CONTROL_CHARS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 55
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 57
    return-void
.end method

.method private static skipWhiteSpaces([BII)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge v0, p2, :cond_1

    .line 4
    add-int v1, p1, v0

    .line 6
    aget-byte v1, p0, v1

    .line 8
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isWhitespace(B)Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    return v0

    .line 15
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    return p2
.end method

.method private splitHeader([BII)V
    .locals 5

    .prologue
    .line 1
    add-int/2addr p3, p2

    .line 2
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->findNonWhitespace([BII)I

    .line 5
    move-result v0

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isDecodingRequest()Z

    .line 9
    move-result v1

    .line 10
    move v2, v0

    .line 11
    :goto_0
    const/16 v3, 0x3a

    .line 13
    if-ge v2, p3, :cond_1

    .line 15
    aget-byte v4, p1, v2

    .line 17
    if-eq v4, v3, :cond_1

    .line 19
    if-nez v1, :cond_0

    .line 21
    invoke-static {v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isOWS(B)Z

    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    :goto_1
    if-eq v2, p3, :cond_5

    .line 33
    move v1, v2

    .line 34
    :goto_2
    if-ge v1, p3, :cond_3

    .line 36
    aget-byte v4, p1, v1

    .line 38
    if-ne v4, v3, :cond_2

    .line 40
    add-int/lit8 v1, v1, 0x1

    .line 42
    goto :goto_3

    .line 43
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 45
    goto :goto_2

    .line 46
    :cond_3
    :goto_3
    sub-int/2addr v2, v0

    .line 47
    invoke-virtual {p0, p1, v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->splitHeaderName([BII)Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 50
    move-result-object v0

    .line 51
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->name:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 53
    invoke-static {p1, v1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->findNonWhitespace([BII)I

    .line 56
    move-result v0

    .line 57
    if-ne v0, p3, :cond_4

    .line 59
    const-string p1, ""

    .line 61
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->value:Ljava/lang/String;

    .line 63
    return-void

    .line 64
    :cond_4
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->findEndOfString([BII)I

    .line 67
    move-result p2

    .line 68
    sub-int/2addr p2, v0

    .line 69
    invoke-static {p1, v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->langAsciiString([BII)Ljava/lang/String;

    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->value:Ljava/lang/String;

    .line 75
    return-void

    .line 76
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 78
    const-string p2, "No colon found"

    .line 80
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 83
    throw p1
.end method

.method private splitInitialLine(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)[Ljava/lang/String;
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->array()[B

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->arrayOffset()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 12
    move-result v2

    .line 13
    add-int/2addr v2, v1

    .line 14
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 17
    move-result p1

    .line 18
    add-int/2addr p1, v2

    .line 19
    invoke-static {v0, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->findNonSPLenient([BII)I

    .line 22
    move-result v1

    .line 23
    invoke-static {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->findSPLenient([BII)I

    .line 26
    move-result v3

    .line 27
    invoke-static {v0, v3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->findNonSPLenient([BII)I

    .line 30
    move-result v4

    .line 31
    invoke-static {v0, v4, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->findSPLenient([BII)I

    .line 34
    move-result v5

    .line 35
    invoke-static {v0, v5, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->findNonSPLenient([BII)I

    .line 38
    move-result v6

    .line 39
    add-int/lit8 v7, v6, -0x1

    .line 41
    invoke-static {v7, v2}, Ljava/lang/Math;->max(II)I

    .line 44
    move-result v2

    .line 45
    invoke-static {v0, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->findEndOfString([BII)I

    .line 48
    move-result p1

    .line 49
    sub-int/2addr v3, v1

    .line 50
    invoke-virtual {p0, v0, v1, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->splitFirstWordInitialLine([BII)Ljava/lang/String;

    .line 53
    move-result-object v1

    .line 54
    sub-int/2addr v5, v4

    .line 55
    invoke-virtual {p0, v0, v4, v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->splitSecondWordInitialLine([BII)Ljava/lang/String;

    .line 58
    move-result-object v2

    .line 59
    if-ge v6, p1, :cond_0

    .line 61
    sub-int/2addr p1, v6

    .line 62
    invoke-virtual {p0, v0, v6, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->splitThirdWordInitialLine([BII)Ljava/lang/String;

    .line 65
    move-result-object p1

    .line 66
    goto :goto_0

    .line 67
    :cond_0
    const-string p1, ""

    .line 69
    :goto_0
    filled-new-array {v1, v2, p1}, [Ljava/lang/String;

    .line 72
    move-result-object p1

    .line 73
    return-object p1
.end method


# virtual methods
.method protected abstract createInvalidMessage()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;
.end method

.method protected abstract createMessage([Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method

.method protected decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetRequested:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetNow()V

    .line 12
    :cond_0
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$2;->$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State:[I

    .line 14
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 19
    move-result v0

    .line 20
    aget v0, p1, v0

    .line 22
    const-wide/16 v1, 0x0

    .line 24
    packed-switch v0, :pswitch_data_0

    .line 27
    goto/16 :goto_3

    .line 29
    :pswitch_0
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 32
    move-result p1

    .line 33
    if-lez p1, :cond_f

    .line 35
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 38
    move-result-object p1

    .line 39
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    return-void

    .line 43
    :pswitch_1
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 46
    move-result p1

    .line 47
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->skipBytes(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 50
    return-void

    .line 51
    :pswitch_2
    :try_start_0
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->readTrailingHeaders(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 54
    move-result-object p1

    .line 55
    if-nez p1, :cond_1

    .line 57
    goto/16 :goto_3

    .line 59
    :cond_1
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetNow()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    return-void

    .line 66
    :catch_0
    move-exception p1

    .line 67
    invoke-direct {p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->invalidChunk(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/Exception;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;

    .line 70
    move-result-object p1

    .line 71
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 74
    return-void

    .line 75
    :pswitch_3
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 78
    move-result p1

    .line 79
    if-nez p1, :cond_2

    .line 81
    goto/16 :goto_3

    .line 83
    :cond_2
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->maxChunkSize:I

    .line 85
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 88
    move-result p1

    .line 89
    int-to-long v3, p1

    .line 90
    iget-wide v5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->chunkSize:J

    .line 92
    cmp-long v0, v3, v5

    .line 94
    if-lez v0, :cond_3

    .line 96
    long-to-int p1, v5

    .line 97
    :cond_3
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 100
    move-result-object p2

    .line 101
    iget-wide v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->chunkSize:J

    .line 103
    int-to-long v5, p1

    .line 104
    sub-long/2addr v3, v5

    .line 105
    iput-wide v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->chunkSize:J

    .line 107
    cmp-long p1, v3, v1

    .line 109
    if-nez p1, :cond_4

    .line 111
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent;

    .line 113
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->validateHeaders:Z

    .line 115
    invoke-direct {p1, p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultLastHttpContent;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Z)V

    .line 118
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 121
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetNow()V

    .line 124
    return-void

    .line 125
    :cond_4
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpContent;

    .line 127
    invoke-direct {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpContent;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 130
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 133
    return-void

    .line 134
    :pswitch_4
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 137
    move-result p1

    .line 138
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->maxChunkSize:I

    .line 140
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 143
    move-result p1

    .line 144
    if-lez p1, :cond_f

    .line 146
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 149
    move-result-object p1

    .line 150
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpContent;

    .line 152
    invoke-direct {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpContent;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 155
    invoke-interface {p3, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 158
    return-void

    .line 159
    :pswitch_5
    :try_start_1
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->lineParser:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;

    .line 161
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;->parse(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 164
    move-result-object p1

    .line 165
    if-nez p1, :cond_5

    .line 167
    goto/16 :goto_3

    .line 169
    :cond_5
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->array()[B

    .line 172
    move-result-object v0

    .line 173
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->arrayOffset()I

    .line 176
    move-result v3

    .line 177
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 180
    move-result v4

    .line 181
    add-int/2addr v3, v4

    .line 182
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 185
    move-result p1

    .line 186
    invoke-static {v0, v3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->getChunkSize([BII)I

    .line 189
    move-result p1

    .line 190
    int-to-long v3, p1

    .line 191
    iput-wide v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->chunkSize:J

    .line 193
    if-nez p1, :cond_6

    .line 195
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_CHUNK_FOOTER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 197
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 199
    return-void

    .line 200
    :catch_1
    move-exception p1

    .line 201
    goto :goto_2

    .line 202
    :cond_6
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_CHUNKED_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 204
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 206
    :pswitch_6
    iget-wide v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->chunkSize:J

    .line 208
    long-to-int p1, v3

    .line 209
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->maxChunkSize:I

    .line 211
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 214
    move-result p1

    .line 215
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->allowPartialChunks:Z

    .line 217
    if-nez v0, :cond_7

    .line 219
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 222
    move-result v0

    .line 223
    if-ge v0, p1, :cond_7

    .line 225
    goto/16 :goto_3

    .line 227
    :cond_7
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readableBytes()I

    .line 230
    move-result v0

    .line 231
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 234
    move-result p1

    .line 235
    if-nez p1, :cond_8

    .line 237
    goto/16 :goto_3

    .line 239
    :cond_8
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpContent;

    .line 241
    invoke-virtual {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readRetainedSlice(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 244
    move-result-object v3

    .line 245
    invoke-direct {v0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/DefaultHttpContent;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V

    .line 248
    iget-wide v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->chunkSize:J

    .line 250
    int-to-long v5, p1

    .line 251
    sub-long/2addr v3, v5

    .line 252
    iput-wide v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->chunkSize:J

    .line 254
    invoke-interface {p3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 257
    iget-wide v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->chunkSize:J

    .line 259
    cmp-long p1, v3, v1

    .line 261
    if-eqz p1, :cond_9

    .line 263
    goto/16 :goto_3

    .line 265
    :cond_9
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_CHUNK_DELIMITER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 267
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 269
    :pswitch_7
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->writerIndex()I

    .line 272
    move-result p1

    .line 273
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex()I

    .line 276
    move-result p3

    .line 277
    :goto_0
    if-le p1, p3, :cond_b

    .line 279
    add-int/lit8 v0, p3, 0x1

    .line 281
    invoke-virtual {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->getByte(I)B

    .line 284
    move-result p3

    .line 285
    const/16 v1, 0xa

    .line 287
    if-ne p3, v1, :cond_a

    .line 289
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_CHUNK_SIZE:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 291
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 293
    move p3, v0

    .line 294
    goto :goto_1

    .line 295
    :cond_a
    move p3, v0

    .line 296
    goto :goto_0

    .line 297
    :cond_b
    :goto_1
    invoke-virtual {p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->readerIndex(I)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 300
    return-void

    .line 301
    :goto_2
    invoke-direct {p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->invalidChunk(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/Exception;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpContent;

    .line 304
    move-result-object p1

    .line 305
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 308
    return-void

    .line 309
    :pswitch_8
    :try_start_2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->lineParser:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;

    .line 311
    invoke-virtual {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$LineParser;->parse(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 314
    move-result-object v0

    .line 315
    if-nez v0, :cond_c

    .line 317
    goto :goto_3

    .line 318
    :cond_c
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->splitInitialLine(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)[Ljava/lang/String;

    .line 321
    move-result-object v0

    .line 322
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->createMessage([Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 325
    move-result-object v0

    .line 326
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 328
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_HEADER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 330
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3

    .line 332
    :pswitch_9
    :try_start_3
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->readHeaders(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 335
    move-result-object v0

    .line 336
    if-nez v0, :cond_d

    .line 338
    goto :goto_3

    .line 339
    :cond_d
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 341
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 344
    move-result v3

    .line 345
    aget p1, p1, v3

    .line 347
    const/4 v3, 0x1

    .line 348
    if-eq p1, v3, :cond_13

    .line 350
    const/4 v3, 0x2

    .line 351
    if-eq p1, v3, :cond_11

    .line 353
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->contentLength()J

    .line 356
    move-result-wide v3

    .line 357
    cmp-long p1, v3, v1

    .line 359
    if-eqz p1, :cond_10

    .line 361
    const-wide/16 v1, -0x1

    .line 363
    cmp-long p1, v3, v1

    .line 365
    if-nez p1, :cond_e

    .line 367
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isDecodingRequest()Z

    .line 370
    move-result p1

    .line 371
    if-eqz p1, :cond_e

    .line 373
    goto :goto_4

    .line 374
    :catch_2
    move-exception p1

    .line 375
    goto :goto_5

    .line 376
    :cond_e
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 378
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 381
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_FIXED_LENGTH_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 383
    if-ne v0, p1, :cond_f

    .line 385
    iput-wide v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->chunkSize:J

    .line 387
    :cond_f
    :goto_3
    return-void

    .line 388
    :cond_10
    :goto_4
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 390
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 393
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->EMPTY_LAST_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 395
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 398
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetNow()V

    .line 401
    return-void

    .line 402
    :cond_11
    iget-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->chunkedSupported:Z

    .line 404
    if-eqz p1, :cond_12

    .line 406
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 408
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 411
    return-void

    .line 412
    :cond_12
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 414
    const-string v0, "Chunked messages not supported"

    .line 416
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 419
    throw p1

    .line 420
    :cond_13
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 422
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 425
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->EMPTY_LAST_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 427
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 430
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetNow()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 433
    return-void

    .line 434
    :goto_5
    invoke-direct {p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->invalidMessage(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/Exception;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 437
    move-result-object p1

    .line 438
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 441
    return-void

    .line 442
    :catch_3
    move-exception p1

    .line 443
    invoke-direct {p0, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->invalidMessage(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/Exception;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 446
    move-result-object p1

    .line 447
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 450
    return-void

    .line 24
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_5
        :pswitch_8
        :pswitch_9
        :pswitch_4
        :pswitch_3
        :pswitch_6
        :pswitch_7
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected decodeLast(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->decodeLast(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/util/List;)V

    .line 4
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetRequested:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 12
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetNow()V

    .line 15
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->message:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 17
    if-eqz p1, :cond_6

    .line 19
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpUtil;->isTransferEncodingChunked(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)Z

    .line 22
    move-result p1

    .line 23
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 25
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_VARIABLE_LENGTH_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 27
    if-ne v0, v1, :cond_1

    .line 29
    invoke-virtual {p2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;->isReadable()Z

    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_1

    .line 35
    if-nez p1, :cond_1

    .line 37
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->EMPTY_LAST_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 39
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 42
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetNow()V

    .line 45
    return-void

    .line 46
    :cond_1
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 48
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;->READ_HEADER:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 50
    if-ne p2, v0, :cond_2

    .line 52
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/buffer/Unpooled;->EMPTY_BUFFER:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 54
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/PrematureChannelClosureException;

    .line 56
    const-string v0, "Connection closed before received headers"

    .line 58
    invoke-direct {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/PrematureChannelClosureException;-><init>(Ljava/lang/String;)V

    .line 61
    invoke-direct {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->invalidMessage(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;Ljava/lang/Exception;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;

    .line 64
    move-result-object p1

    .line 65
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 68
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetNow()V

    .line 71
    return-void

    .line 72
    :cond_2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->isDecodingRequest()Z

    .line 75
    move-result p2

    .line 76
    if-nez p2, :cond_5

    .line 78
    if-eqz p1, :cond_3

    .line 80
    goto :goto_0

    .line 81
    :cond_3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->contentLength()J

    .line 84
    move-result-wide p1

    .line 85
    const-wide/16 v0, 0x0

    .line 87
    cmp-long p1, p1, v0

    .line 89
    if-lez p1, :cond_4

    .line 91
    goto :goto_0

    .line 92
    :cond_4
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;->EMPTY_LAST_CONTENT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 94
    invoke-interface {p3, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 97
    :cond_5
    :goto_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetNow()V

    .line 100
    :cond_6
    return-void
.end method

.method protected handleTransferEncodingChunkedWithContentLength(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)V
    .locals 2

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->CONTENT_LENGTH:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 7
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->remove(Ljava/lang/CharSequence;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 10
    const-wide/high16 v0, -0x8000000000000000L

    .line 12
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->contentLength:J

    .line 14
    return-void
.end method

.method protected handlerRemoved0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->parserScratchBuffer:Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 3
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->handlerRemoved0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->handlerRemoved0(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 14
    throw v0
.end method

.method protected isContentAlwaysEmpty(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;)Z
    .locals 5

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_4

    .line 6
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    .line 8
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->code()I

    .line 15
    move-result v2

    .line 16
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->codeClass()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 19
    move-result-object v0

    .line 20
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->INFORMATIONAL:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 22
    const/4 v4, 0x1

    .line 23
    if-ne v0, v3, :cond_2

    .line 25
    const/16 v0, 0x65

    .line 27
    if-ne v2, v0, :cond_1

    .line 29
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 32
    move-result-object v0

    .line 33
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->SEC_WEBSOCKET_ACCEPT:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 35
    invoke-virtual {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->contains(Ljava/lang/CharSequence;)Z

    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_1

    .line 41
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 44
    move-result-object p1

    .line 45
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->UPGRADE:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 47
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderValues;->WEBSOCKET:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 49
    invoke-virtual {p1, v0, v2, v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->contains(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 52
    move-result p1

    .line 53
    if-nez p1, :cond_0

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    return v1

    .line 57
    :cond_1
    :goto_0
    return v4

    .line 58
    :cond_2
    const/16 p1, 0xcc

    .line 60
    if-eq v2, p1, :cond_3

    .line 62
    const/16 p1, 0x130

    .line 64
    if-eq v2, p1, :cond_3

    .line 66
    return v1

    .line 67
    :cond_3
    return v4

    .line 68
    :cond_4
    return v1
.end method

.method protected abstract isDecodingRequest()Z
.end method

.method protected isSwitchingToNonHttp1Protocol(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;)Z
    .locals 3

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->code()I

    .line 8
    move-result v0

    .line 9
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->SWITCHING_PROTOCOLS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    .line 11
    invoke-virtual {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->code()I

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eq v0, v1, :cond_0

    .line 18
    return v2

    .line 19
    :cond_0
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 22
    move-result-object p1

    .line 23
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->UPGRADE:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 25
    invoke-virtual {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->get(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_2

    .line 31
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;->HTTP_1_0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    .line 33
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;->text()Ljava/lang/String;

    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_1

    .line 43
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;->HTTP_1_1:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;

    .line 45
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;->text()Ljava/lang/String;

    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 52
    move-result p1

    .line 53
    if-nez p1, :cond_1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    return v2

    .line 57
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 58
    return p1
.end method

.method public reset()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->resetRequested:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->lazySet(Z)V

    .line 7
    return-void
.end method

.method protected splitFirstWordInitialLine([BII)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->langAsciiString([BII)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected splitHeaderName([BII)Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p1, p2, p3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;-><init>([BIIZ)V

    .line 7
    return-object v0
.end method

.method protected splitSecondWordInitialLine([BII)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->langAsciiString([BII)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected splitThirdWordInitialLine([BII)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->langAsciiString([BII)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public userEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpExpectationFailedEvent;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$2;->$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State:[I

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->currentState:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder$State;

    .line 9
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 12
    move-result v1

    .line 13
    aget v0, v0, v1

    .line 15
    const/4 v1, 0x2

    .line 16
    if-eq v0, v1, :cond_0

    .line 18
    const/4 v1, 0x5

    .line 19
    if-eq v0, v1, :cond_0

    .line 21
    const/4 v1, 0x6

    .line 22
    if-eq v0, v1, :cond_0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectDecoder;->reset()V

    .line 28
    :cond_1
    :goto_0
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/ByteToMessageDecoder;->userEventTriggered(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;)V

    .line 31
    return-void
.end method
