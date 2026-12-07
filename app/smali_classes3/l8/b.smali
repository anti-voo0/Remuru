.class public final Ll8/b;
.super Ljava/lang/Object;
.source "Log4jUtils.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0006\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\u0008\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000e\u0010\tR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u000f\u00a8\u0006\u001a"
    }
    d2 = {
        "Ll8/b;",
        "",
        "<init>",
        "()V",
        "",
        "name",
        "Lorg/apache/log4j/Logger;",
        "kotlin.jvm.PlatformType",
        "b",
        "(Ljava/lang/String;)Lorg/apache/log4j/Logger;",
        "fileName",
        "Lorg/apache/log4j/RollingFileAppender;",
        "a",
        "(Ljava/lang/String;)Lorg/apache/log4j/RollingFileAppender;",
        "c",
        "Ljava/lang/String;",
        "LOG4J_FILE_PATTERN",
        "",
        "I",
        "LOG4J_FILE_MAX_COUNT",
        "",
        "d",
        "J",
        "LOG4J_FILE_MAX_SIZE",
        "e",
        "LOG4J_PEER_CONNECTION_FILE_NAME",
        "libjingle_peerconnection_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Ll8/b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:I = 0x2

.field private static final d:J = 0x500000L

.field private static final e:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "%d - [%-6p-%c] - %m%n"

    sput-object v0, Ll8/b;->b:Ljava/lang/String;

    const-string v0, "PeerConnection.log"

    sput-object v0, Ll8/b;->e:Ljava/lang/String;

    .line 1
    new-instance v0, Ll8/b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Ll8/b;->a:Ll8/b;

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

.method private final a(Ljava/lang/String;)Lorg/apache/log4j/RollingFileAppender;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lorg/apache/log4j/RollingFileAppender;

    .line 3
    invoke-direct {v0}, Lorg/apache/log4j/RollingFileAppender;-><init>()V

    .line 6
    new-instance v1, Lorg/apache/log4j/PatternLayout;

    .line 8
    invoke-direct {v1}, Lorg/apache/log4j/PatternLayout;-><init>()V

    .line 11
    const-string v2, "%d - [%-6p-%c] - %m%n"

    .line 13
    invoke-virtual {v1, v2}, Lorg/apache/log4j/PatternLayout;->setConversionPattern(Ljava/lang/String;)V

    .line 16
    invoke-virtual {v0, v1}, Lorg/apache/log4j/AppenderSkeleton;->setLayout(Lorg/apache/log4j/Layout;)V

    .line 19
    new-instance v1, Ljava/io/File;

    .line 21
    invoke-static {}, Lorg/webrtc/ContextUtils;->getApplicationContext()Landroid/content/Context;

    .line 24
    move-result-object v2

    .line 25
    const/4 v3, 0x0

    .line 26
    invoke-virtual {v2, v3}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    .line 29
    move-result-object v2

    .line 30
    invoke-direct {v1, v2, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 33
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {v0, p1}, Lorg/apache/log4j/FileAppender;->setFile(Ljava/lang/String;)V

    .line 40
    const/4 p1, 0x2

    .line 41
    invoke-virtual {v0, p1}, Lorg/apache/log4j/RollingFileAppender;->setMaxBackupIndex(I)V

    .line 44
    const-wide/32 v1, 0x500000

    .line 47
    invoke-virtual {v0, v1, v2}, Lorg/apache/log4j/RollingFileAppender;->setMaximumFileSize(J)V

    .line 50
    const-string p1, "UTF-8"

    .line 52
    invoke-virtual {v0, p1}, Lorg/apache/log4j/WriterAppender;->setEncoding(Ljava/lang/String;)V

    .line 55
    const/4 p1, 0x1

    .line 56
    invoke-virtual {v0, p1}, Lorg/apache/log4j/FileAppender;->setAppend(Z)V

    .line 59
    invoke-virtual {v0}, Lorg/apache/log4j/FileAppender;->activateOptions()V

    .line 62
    return-object v0
.end method

.method private final b(Ljava/lang/String;)Lorg/apache/log4j/Logger;
    .locals 1

    .prologue
    .line 1
    invoke-static {p1}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Lorg/apache/log4j/Category;->removeAllAppenders()V

    .line 8
    sget-object v0, Lorg/apache/log4j/Level;->ALL:Lorg/apache/log4j/Level;

    .line 10
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->setLevel(Lorg/apache/log4j/Level;)V

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->setAdditivity(Z)V

    .line 17
    new-instance v0, Lde/mindpipe/android/logging/log4j/LogCatAppender;

    .line 19
    invoke-direct {v0}, Lde/mindpipe/android/logging/log4j/LogCatAppender;-><init>()V

    .line 22
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->addAppender(Lorg/apache/log4j/Appender;)V

    .line 25
    return-object p1
.end method


# virtual methods
.method public final c(Ljava/lang/String;)Lorg/apache/log4j/Logger;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "name"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0, p1}, Ll8/b;->b(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 9
    move-result-object p1

    .line 10
    sget-object v0, Ll8/b;->a:Ll8/b;

    .line 12
    const-string v1, "PeerConnection.log"

    .line 14
    invoke-direct {v0, v1}, Ll8/b;->a(Ljava/lang/String;)Lorg/apache/log4j/RollingFileAppender;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1, v0}, Lorg/apache/log4j/Category;->addAppender(Lorg/apache/log4j/Appender;)V

    .line 21
    return-object p1
.end method
