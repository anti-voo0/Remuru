.class public enum Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;
.super Ljava/lang/Enum;
.source "HttpStatusClass.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

.field public static final enum CLIENT_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

.field public static final enum INFORMATIONAL:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

.field public static final enum REDIRECTION:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

.field public static final enum SERVER_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

.field public static final enum SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

.field public static final enum UNKNOWN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

.field private static final statusArray:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;


# instance fields
.field private final defaultReasonPhrase:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

.field private final max:I

.field private final min:I


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 3
    const/16 v4, 0xc8

    .line 5
    const-string v5, "Informational"

    .line 7
    const-string v1, "INFORMATIONAL"

    .line 9
    const/4 v2, 0x0

    .line 10
    const/16 v3, 0x64

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;-><init>(Ljava/lang/String;IIILjava/lang/String;)V

    .line 15
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->INFORMATIONAL:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 17
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 19
    const/16 v5, 0x12c

    .line 21
    const-string v6, "Success"

    .line 23
    const-string v2, "SUCCESS"

    .line 25
    const/4 v3, 0x1

    .line 26
    invoke-direct/range {v1 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;-><init>(Ljava/lang/String;IIILjava/lang/String;)V

    .line 29
    sput-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->SUCCESS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 31
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 33
    const/16 v6, 0x190

    .line 35
    const-string v7, "Redirection"

    .line 37
    const-string v3, "REDIRECTION"

    .line 39
    const/4 v4, 0x2

    .line 40
    invoke-direct/range {v2 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;-><init>(Ljava/lang/String;IIILjava/lang/String;)V

    .line 43
    sput-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->REDIRECTION:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 45
    new-instance v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 47
    const/16 v7, 0x1f4

    .line 49
    const-string v8, "Client Error"

    .line 51
    const-string v4, "CLIENT_ERROR"

    .line 53
    const/4 v5, 0x3

    .line 54
    invoke-direct/range {v3 .. v8}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;-><init>(Ljava/lang/String;IIILjava/lang/String;)V

    .line 57
    sput-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->CLIENT_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 59
    new-instance v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 61
    const/16 v8, 0x258

    .line 63
    const-string v9, "Server Error"

    .line 65
    const-string v5, "SERVER_ERROR"

    .line 67
    const/4 v6, 0x4

    .line 68
    invoke-direct/range {v4 .. v9}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;-><init>(Ljava/lang/String;IIILjava/lang/String;)V

    .line 71
    sput-object v4, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->SERVER_ERROR:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 73
    new-instance v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass$1;

    .line 75
    const/4 v9, 0x0

    .line 76
    const-string v10, "Unknown Status"

    .line 78
    const-string v6, "UNKNOWN"

    .line 80
    const/4 v7, 0x5

    .line 81
    const/4 v8, 0x0

    .line 82
    invoke-direct/range {v5 .. v10}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass$1;-><init>(Ljava/lang/String;IIILjava/lang/String;)V

    .line 85
    sput-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->UNKNOWN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 87
    const/4 v6, 0x6

    .line 88
    new-array v7, v6, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 90
    aput-object v0, v7, v8

    .line 92
    const/4 v8, 0x1

    .line 93
    aput-object v1, v7, v8

    .line 95
    const/4 v9, 0x2

    .line 96
    aput-object v2, v7, v9

    .line 98
    const/4 v10, 0x3

    .line 99
    aput-object v3, v7, v10

    .line 101
    const/4 v11, 0x4

    .line 102
    aput-object v4, v7, v11

    .line 104
    const/4 v12, 0x5

    .line 105
    aput-object v5, v7, v12

    .line 107
    sput-object v7, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 109
    new-array v5, v6, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 111
    sput-object v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->statusArray:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 113
    aput-object v0, v5, v8

    .line 115
    aput-object v1, v5, v9

    .line 117
    aput-object v2, v5, v10

    .line 119
    aput-object v3, v5, v11

    .line 121
    aput-object v4, v5, v12

    .line 123
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IIILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 3
    iput p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->min:I

    .line 4
    iput p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->max:I

    .line 5
    invoke-static {p5}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->cached(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->defaultReasonPhrase:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;IIILjava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;-><init>(Ljava/lang/String;IIILjava/lang/String;)V

    return-void
.end method

.method private static digit(C)I
    .locals 0

    .prologue
    .line 1
    add-int/lit8 p0, p0, -0x30

    .line 3
    return p0
.end method

.method private static fast_div100(I)I
    .locals 4

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    const-wide/32 v2, 0x51eb851f

    .line 5
    mul-long/2addr v0, v2

    .line 6
    const/16 p0, 0x25

    .line 8
    shr-long/2addr v0, p0

    .line 9
    long-to-int p0, v0

    .line 10
    return p0
.end method

.method private static isDigit(C)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x30

    .line 3
    if-lt p0, v0, :cond_0

    .line 5
    const/16 v0, 0x39

    .line 7
    if-gt p0, v0, :cond_0

    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public static valueOf(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;
    .locals 2

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->UNKNOWN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->contains(I)Z

    move-result v1

    if-eqz v1, :cond_0

    return-object v0

    .line 3
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->statusArray:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->fast_div100(I)I

    move-result p0

    aget-object p0, v0, p0

    return-object p0
.end method

.method public static valueOf(Ljava/lang/CharSequence;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;
    .locals 2

    .prologue
    if-eqz p0, :cond_1

    .line 4
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v1, 0x3

    if-ne v0, v1, :cond_1

    const/4 v0, 0x0

    .line 5
    invoke-interface {p0, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->isDigit(C)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    invoke-interface {p0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->isDigit(C)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x2

    invoke-interface {p0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result p0

    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->isDigit(C)Z

    move-result p0

    if-eqz p0, :cond_0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->digit(C)I

    move-result p0

    mul-int/lit8 p0, p0, 0x64

    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->valueOf(I)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    move-result-object p0

    return-object p0

    :cond_0
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->UNKNOWN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    return-object p0

    .line 7
    :cond_1
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->UNKNOWN:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;
    .locals 1

    .prologue
    .line 1
    const-class v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    return-object p0
.end method

.method public static values()[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->$VALUES:[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 3
    invoke-virtual {v0}, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;

    .line 9
    return-object v0
.end method


# virtual methods
.method public contains(I)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->min:I

    .line 3
    if-lt p1, v0, :cond_0

    .line 5
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->max:I

    .line 7
    if-ge p1, v0, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method defaultReasonPhrase()Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpStatusClass;->defaultReasonPhrase:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 3
    return-object v0
.end method
