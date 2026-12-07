.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;
.super Ljava/lang/Object;
.source "ByteProcessor.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexNotOfProcessor;,
        Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;
    }
.end annotation


# static fields
.field public static final FIND_ASCII_SPACE:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field public static final FIND_COMMA:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field public static final FIND_CR:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field public static final FIND_CRLF:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field public static final FIND_LF:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field public static final FIND_LINEAR_WHITESPACE:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field public static final FIND_NON_CR:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field public static final FIND_NON_CRLF:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field public static final FIND_NON_LF:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field public static final FIND_NON_LINEAR_WHITESPACE:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field public static final FIND_NON_NUL:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field public static final FIND_NUL:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

.field public static final FIND_SEMI_COLON:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;-><init>(B)V

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_NUL:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexNotOfProcessor;

    .line 11
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexNotOfProcessor;-><init>(B)V

    .line 14
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_NON_NUL:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 16
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;

    .line 18
    const/16 v1, 0xd

    .line 20
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;-><init>(B)V

    .line 23
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_CR:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 25
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexNotOfProcessor;

    .line 27
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexNotOfProcessor;-><init>(B)V

    .line 30
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_NON_CR:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 32
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;

    .line 34
    const/16 v1, 0xa

    .line 36
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;-><init>(B)V

    .line 39
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_LF:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 41
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexNotOfProcessor;

    .line 43
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexNotOfProcessor;-><init>(B)V

    .line 46
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_NON_LF:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 48
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;

    .line 50
    const/16 v1, 0x3b

    .line 52
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;-><init>(B)V

    .line 55
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_SEMI_COLON:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 57
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;

    .line 59
    const/16 v1, 0x2c

    .line 61
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;-><init>(B)V

    .line 64
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_COMMA:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 66
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;

    .line 68
    const/16 v1, 0x20

    .line 70
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$IndexOfProcessor;-><init>(B)V

    .line 73
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_ASCII_SPACE:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 75
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$1;

    .line 77
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$1;-><init>()V

    .line 80
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_CRLF:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 82
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$2;

    .line 84
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$2;-><init>()V

    .line 87
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_NON_CRLF:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 89
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$3;

    .line 91
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$3;-><init>()V

    .line 94
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_LINEAR_WHITESPACE:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 96
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$4;

    .line 98
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor$4;-><init>()V

    .line 101
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;->FIND_NON_LINEAR_WHITESPACE:Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;

    .line 103
    return-void
.end method


# virtual methods
.method public abstract process(B)Z
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method
