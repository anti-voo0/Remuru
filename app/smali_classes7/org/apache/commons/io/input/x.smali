.class public Lorg/apache/commons/io/input/x;
.super Ljava/io/Reader;
.source "XmlStreamReader.java"

# interfaces
.implements Ljava/lang/AutoCloseable;


# static fields
.field private static final d:I = 0x1000

.field private static final e:Ljava/lang/String;

.field private static final f:Ljava/lang/String;

.field private static final g:Ljava/lang/String;

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/lang/String;

.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;

.field private static final l:Ljava/lang/String;

.field private static final m:Ljava/lang/String;

.field private static final n:[Lorg/apache/commons/io/a;

.field private static final o:[Lorg/apache/commons/io/a;

.field private static final p:Ljava/util/regex/Pattern;

.field public static final q:Ljava/util/regex/Pattern;

.field private static final r:Ljava/lang/String;

.field private static final s:Ljava/lang/String;

.field private static final t:Ljava/lang/String;

.field private static final u:Ljava/lang/String;

.field private static final v:Ljava/lang/String;


# instance fields
.field private final a:Ljava/io/Reader;

.field private final b:Ljava/lang/String;

.field private final c:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .prologue
    const-string v0, "UTF-8"

    sput-object v0, Lorg/apache/commons/io/input/x;->e:Ljava/lang/String;

    const-string v0, "US-ASCII"

    sput-object v0, Lorg/apache/commons/io/input/x;->f:Ljava/lang/String;

    const-string v0, "UTF-16BE"

    sput-object v0, Lorg/apache/commons/io/input/x;->g:Ljava/lang/String;

    const-string v0, "UTF-16LE"

    sput-object v0, Lorg/apache/commons/io/input/x;->h:Ljava/lang/String;

    const-string v0, "UTF-32BE"

    sput-object v0, Lorg/apache/commons/io/input/x;->i:Ljava/lang/String;

    const-string v0, "UTF-32LE"

    sput-object v0, Lorg/apache/commons/io/input/x;->j:Ljava/lang/String;

    const-string v0, "UTF-16"

    sput-object v0, Lorg/apache/commons/io/input/x;->k:Ljava/lang/String;

    const-string v0, "UTF-32"

    sput-object v0, Lorg/apache/commons/io/input/x;->l:Ljava/lang/String;

    const-string v0, "CP1047"

    sput-object v0, Lorg/apache/commons/io/input/x;->m:Ljava/lang/String;

    const-string v0, "Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch"

    sput-object v0, Lorg/apache/commons/io/input/x;->r:Ljava/lang/String;

    const-string v0, "Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] unknown BOM"

    sput-object v0, Lorg/apache/commons/io/input/x;->s:Ljava/lang/String;

    const-string v0, "Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], BOM must be NULL"

    sput-object v0, Lorg/apache/commons/io/input/x;->t:Ljava/lang/String;

    const-string v0, "Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], encoding mismatch"

    sput-object v0, Lorg/apache/commons/io/input/x;->u:Ljava/lang/String;

    const-string v0, "Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], Invalid MIME"

    sput-object v0, Lorg/apache/commons/io/input/x;->v:Ljava/lang/String;

    .line 1
    sget-object v0, Lorg/apache/commons/io/a;->d:Lorg/apache/commons/io/a;

    .line 3
    sget-object v1, Lorg/apache/commons/io/a;->e:Lorg/apache/commons/io/a;

    .line 5
    sget-object v2, Lorg/apache/commons/io/a;->f:Lorg/apache/commons/io/a;

    .line 7
    sget-object v3, Lorg/apache/commons/io/a;->g:Lorg/apache/commons/io/a;

    .line 9
    sget-object v4, Lorg/apache/commons/io/a;->h:Lorg/apache/commons/io/a;

    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lorg/apache/commons/io/a;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lorg/apache/commons/io/input/x;->n:[Lorg/apache/commons/io/a;

    .line 17
    new-instance v1, Lorg/apache/commons/io/a;

    .line 19
    const/16 v0, 0x78

    .line 21
    const/16 v2, 0x6d

    .line 23
    const/16 v3, 0x3c

    .line 25
    const/16 v4, 0x3f

    .line 27
    filled-new-array {v3, v4, v0, v2}, [I

    .line 30
    move-result-object v0

    .line 31
    const-string v2, "UTF-8"

    .line 33
    invoke-direct {v1, v2, v0}, Lorg/apache/commons/io/a;-><init>(Ljava/lang/String;[I)V

    .line 36
    new-instance v2, Lorg/apache/commons/io/a;

    .line 38
    const/4 v0, 0x0

    .line 39
    filled-new-array {v0, v3, v0, v4}, [I

    .line 42
    move-result-object v5

    .line 43
    const-string v6, "UTF-16BE"

    .line 45
    invoke-direct {v2, v6, v5}, Lorg/apache/commons/io/a;-><init>(Ljava/lang/String;[I)V

    .line 48
    move v5, v3

    .line 49
    new-instance v3, Lorg/apache/commons/io/a;

    .line 51
    const-string v6, "UTF-16LE"

    .line 53
    filled-new-array {v5, v0, v4, v0}, [I

    .line 56
    move-result-object v0

    .line 57
    invoke-direct {v3, v6, v0}, Lorg/apache/commons/io/a;-><init>(Ljava/lang/String;[I)V

    .line 60
    new-instance v4, Lorg/apache/commons/io/a;

    .line 62
    const/16 v0, 0x10

    .line 64
    new-array v5, v0, [I

    .line 66
    fill-array-data v5, :array_0

    .line 69
    const-string v6, "UTF-32BE"

    .line 71
    invoke-direct {v4, v6, v5}, Lorg/apache/commons/io/a;-><init>(Ljava/lang/String;[I)V

    .line 74
    new-instance v5, Lorg/apache/commons/io/a;

    .line 76
    new-array v0, v0, [I

    .line 78
    fill-array-data v0, :array_1

    .line 81
    const-string v6, "UTF-32LE"

    .line 83
    invoke-direct {v5, v6, v0}, Lorg/apache/commons/io/a;-><init>(Ljava/lang/String;[I)V

    .line 86
    new-instance v6, Lorg/apache/commons/io/a;

    .line 88
    const/16 v0, 0xa7

    .line 90
    const/16 v7, 0x94

    .line 92
    const/16 v8, 0x4c

    .line 94
    const/16 v9, 0x6f

    .line 96
    filled-new-array {v8, v9, v0, v7}, [I

    .line 99
    move-result-object v0

    .line 100
    const-string v7, "CP1047"

    .line 102
    invoke-direct {v6, v7, v0}, Lorg/apache/commons/io/a;-><init>(Ljava/lang/String;[I)V

    .line 105
    filled-new-array/range {v1 .. v6}, [Lorg/apache/commons/io/a;

    .line 108
    move-result-object v0

    .line 109
    sput-object v0, Lorg/apache/commons/io/input/x;->o:[Lorg/apache/commons/io/a;

    .line 111
    const-string v0, "charset=[\"\']?([.[^; \"\']]*)[\"\']?"

    .line 113
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 116
    move-result-object v0

    .line 117
    sput-object v0, Lorg/apache/commons/io/input/x;->p:Ljava/util/regex/Pattern;

    .line 119
    const-string v0, "<\\?xml.*encoding[\\s]*=[\\s]*((?:\".[^\"]*\")|(?:\'.[^\']*\'))"

    .line 121
    const/16 v1, 0x8

    .line 123
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 126
    move-result-object v0

    .line 127
    sput-object v0, Lorg/apache/commons/io/input/x;->q:Ljava/util/regex/Pattern;

    .line 129
    return-void

    .line 66
    nop

    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x3c
        0x0
        0x0
        0x0
        0x3f
        0x0
        0x0
        0x0
        0x78
        0x0
        0x0
        0x0
        0x6d
    .end array-data

    .line 78
    :array_1
    .array-data 4
        0x3c
        0x0
        0x0
        0x0
        0x3f
        0x0
        0x0
        0x0
        0x78
        0x0
        0x0
        0x0
        0x6d
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public constructor <init>(Ljava/io/File;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/io/FileInputStream;

    invoke-direct {v0, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    invoke-direct {p0, v0}, Lorg/apache/commons/io/input/x;-><init>(Ljava/io/InputStream;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 2
    invoke-direct {p0, p1, v1, v0}, Lorg/apache/commons/io/input/x;-><init>(Ljava/io/InputStream;ZLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 27
    invoke-direct {p0, p1, p2, v1, v0}, Lorg/apache/commons/io/input/x;-><init>(Ljava/io/InputStream;Ljava/lang/String;ZLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;Ljava/lang/String;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 28
    invoke-direct {p0, p1, p2, p3, v0}, Lorg/apache/commons/io/input/x;-><init>(Ljava/io/InputStream;Ljava/lang/String;ZLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;Ljava/lang/String;ZLjava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 21
    invoke-direct {p0}, Ljava/io/Reader;-><init>()V

    .line 22
    iput-object p4, p0, Lorg/apache/commons/io/input/x;->c:Ljava/lang/String;

    .line 23
    new-instance p4, Lorg/apache/commons/io/input/b;

    new-instance v0, Ljava/io/BufferedInputStream;

    const/16 v1, 0x1000

    invoke-direct {v0, p1, v1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    const/4 p1, 0x0

    sget-object v1, Lorg/apache/commons/io/input/x;->n:[Lorg/apache/commons/io/a;

    invoke-direct {p4, v0, p1, v1}, Lorg/apache/commons/io/input/b;-><init>(Ljava/io/InputStream;Z[Lorg/apache/commons/io/a;)V

    .line 24
    new-instance p1, Lorg/apache/commons/io/input/b;

    const/4 v0, 0x1

    sget-object v1, Lorg/apache/commons/io/input/x;->o:[Lorg/apache/commons/io/a;

    invoke-direct {p1, p4, v0, v1}, Lorg/apache/commons/io/input/b;-><init>(Ljava/io/InputStream;Z[Lorg/apache/commons/io/a;)V

    .line 25
    invoke-direct {p0, p4, p1, p2, p3}, Lorg/apache/commons/io/input/x;->c(Lorg/apache/commons/io/input/b;Lorg/apache/commons/io/input/b;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lorg/apache/commons/io/input/x;->b:Ljava/lang/String;

    .line 26
    new-instance p3, Ljava/io/InputStreamReader;

    invoke-direct {p3, p1, p2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    iput-object p3, p0, Lorg/apache/commons/io/input/x;->a:Ljava/io/Reader;

    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, p2, v0}, Lorg/apache/commons/io/input/x;-><init>(Ljava/io/InputStream;ZLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/io/InputStream;ZLjava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/io/Reader;-><init>()V

    .line 5
    iput-object p3, p0, Lorg/apache/commons/io/input/x;->c:Ljava/lang/String;

    .line 6
    new-instance p3, Lorg/apache/commons/io/input/b;

    new-instance v0, Ljava/io/BufferedInputStream;

    const/16 v1, 0x1000

    invoke-direct {v0, p1, v1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    const/4 p1, 0x0

    sget-object v1, Lorg/apache/commons/io/input/x;->n:[Lorg/apache/commons/io/a;

    invoke-direct {p3, v0, p1, v1}, Lorg/apache/commons/io/input/b;-><init>(Ljava/io/InputStream;Z[Lorg/apache/commons/io/a;)V

    .line 7
    new-instance p1, Lorg/apache/commons/io/input/b;

    const/4 v0, 0x1

    sget-object v1, Lorg/apache/commons/io/input/x;->o:[Lorg/apache/commons/io/a;

    invoke-direct {p1, p3, v0, v1}, Lorg/apache/commons/io/input/b;-><init>(Ljava/io/InputStream;Z[Lorg/apache/commons/io/a;)V

    .line 8
    invoke-direct {p0, p3, p1, p2}, Lorg/apache/commons/io/input/x;->e(Lorg/apache/commons/io/input/b;Lorg/apache/commons/io/input/b;Z)Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lorg/apache/commons/io/input/x;->b:Ljava/lang/String;

    .line 9
    new-instance p3, Ljava/io/InputStreamReader;

    invoke-direct {p3, p1, p2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    iput-object p3, p0, Lorg/apache/commons/io/input/x;->a:Ljava/io/Reader;

    return-void
.end method

.method public constructor <init>(Ljava/net/URL;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 10
    invoke-virtual {p1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lorg/apache/commons/io/input/x;-><init>(Ljava/net/URLConnection;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/net/URLConnection;Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 11
    invoke-direct {p0}, Ljava/io/Reader;-><init>()V

    .line 12
    iput-object p2, p0, Lorg/apache/commons/io/input/x;->c:Ljava/lang/String;

    .line 13
    invoke-virtual {p1}, Ljava/net/URLConnection;->getContentType()Ljava/lang/String;

    move-result-object p2

    .line 14
    invoke-virtual {p1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    .line 15
    new-instance v1, Lorg/apache/commons/io/input/b;

    new-instance v2, Ljava/io/BufferedInputStream;

    const/16 v3, 0x1000

    invoke-direct {v2, v0, v3}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;I)V

    const/4 v0, 0x0

    sget-object v3, Lorg/apache/commons/io/input/x;->n:[Lorg/apache/commons/io/a;

    invoke-direct {v1, v2, v0, v3}, Lorg/apache/commons/io/input/b;-><init>(Ljava/io/InputStream;Z[Lorg/apache/commons/io/a;)V

    .line 16
    new-instance v0, Lorg/apache/commons/io/input/b;

    sget-object v2, Lorg/apache/commons/io/input/x;->o:[Lorg/apache/commons/io/a;

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3, v2}, Lorg/apache/commons/io/input/b;-><init>(Ljava/io/InputStream;Z[Lorg/apache/commons/io/a;)V

    .line 17
    instance-of p1, p1, Ljava/net/HttpURLConnection;

    if-nez p1, :cond_1

    if-eqz p2, :cond_0

    goto :goto_0

    .line 18
    :cond_0
    invoke-direct {p0, v1, v0, v3}, Lorg/apache/commons/io/input/x;->e(Lorg/apache/commons/io/input/b;Lorg/apache/commons/io/input/b;Z)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/apache/commons/io/input/x;->b:Ljava/lang/String;

    goto :goto_1

    .line 19
    :cond_1
    :goto_0
    invoke-direct {p0, v1, v0, p2, v3}, Lorg/apache/commons/io/input/x;->c(Lorg/apache/commons/io/input/b;Lorg/apache/commons/io/input/b;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/apache/commons/io/input/x;->b:Ljava/lang/String;

    .line 20
    :goto_1
    new-instance p1, Ljava/io/InputStreamReader;

    iget-object p2, p0, Lorg/apache/commons/io/input/x;->b:Ljava/lang/String;

    invoke-direct {p1, v0, p2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    iput-object p1, p0, Lorg/apache/commons/io/input/x;->a:Ljava/io/Reader;

    return-void
.end method

.method private c(Lorg/apache/commons/io/input/b;Lorg/apache/commons/io/input/b;Ljava/lang/String;Z)Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lorg/apache/commons/io/input/b;->f()Ljava/lang/String;

    .line 4
    move-result-object v3

    .line 5
    invoke-virtual {p2}, Lorg/apache/commons/io/input/b;->f()Ljava/lang/String;

    .line 8
    move-result-object v4

    .line 9
    invoke-static {p2, v4}, Lorg/apache/commons/io/input/x;->k(Ljava/io/InputStream;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    move-result-object v5

    .line 13
    move-object v1, p0

    .line 14
    move-object v2, p3

    .line 15
    move v6, p4

    .line 16
    :try_start_0
    invoke-virtual/range {v1 .. v6}, Lorg/apache/commons/io/input/x;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    .line 19
    move-result-object p1
    :try_end_0
    .catch Lorg/apache/commons/io/input/XmlStreamReaderException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    return-object p1

    .line 21
    :catch_0
    move-exception v0

    .line 22
    move-object p1, v0

    .line 23
    if-eqz v6, :cond_0

    .line 25
    invoke-direct {p0, v2, p1}, Lorg/apache/commons/io/input/x;->d(Ljava/lang/String;Lorg/apache/commons/io/input/XmlStreamReaderException;)Ljava/lang/String;

    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_0
    throw p1
.end method

.method private d(Ljava/lang/String;Lorg/apache/commons/io/input/XmlStreamReaderException;)Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    const-string v0, "text/html"

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/16 v0, 0x9

    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    const-string v0, "text/xml"

    .line 19
    invoke-static {v0, p1}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    move-result-object v2

    .line 23
    :try_start_0
    invoke-virtual {p2}, Lorg/apache/commons/io/input/XmlStreamReaderException;->a()Ljava/lang/String;

    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {p2}, Lorg/apache/commons/io/input/XmlStreamReaderException;->e()Ljava/lang/String;

    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {p2}, Lorg/apache/commons/io/input/XmlStreamReaderException;->d()Ljava/lang/String;

    .line 34
    move-result-object v5
    :try_end_0
    .catch Lorg/apache/commons/io/input/XmlStreamReaderException; {:try_start_0 .. :try_end_0} :catch_1

    .line 35
    const/4 v6, 0x1

    .line 36
    move-object v1, p0

    .line 37
    :try_start_1
    invoke-virtual/range {v1 .. v6}, Lorg/apache/commons/io/input/x;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;

    .line 40
    move-result-object p1
    :try_end_1
    .catch Lorg/apache/commons/io/input/XmlStreamReaderException; {:try_start_1 .. :try_end_1} :catch_0

    .line 41
    return-object p1

    .line 42
    :catch_0
    move-exception v0

    .line 43
    :goto_0
    move-object p1, v0

    .line 44
    move-object p2, p1

    .line 45
    goto :goto_1

    .line 46
    :catch_1
    move-exception v0

    .line 47
    move-object v1, p0

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    move-object v1, p0

    .line 50
    :goto_1
    invoke-virtual {p2}, Lorg/apache/commons/io/input/XmlStreamReaderException;->d()Ljava/lang/String;

    .line 53
    move-result-object p1

    .line 54
    if-nez p1, :cond_1

    .line 56
    invoke-virtual {p2}, Lorg/apache/commons/io/input/XmlStreamReaderException;->b()Ljava/lang/String;

    .line 59
    move-result-object p1

    .line 60
    :cond_1
    if-nez p1, :cond_2

    .line 62
    iget-object p1, v1, Lorg/apache/commons/io/input/x;->c:Ljava/lang/String;

    .line 64
    if-nez p1, :cond_2

    .line 66
    const-string p1, "UTF-8"

    .line 68
    :cond_2
    return-object p1
.end method

.method private e(Lorg/apache/commons/io/input/b;Lorg/apache/commons/io/input/b;Z)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lorg/apache/commons/io/input/b;->f()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p2}, Lorg/apache/commons/io/input/b;->f()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {p2, v0}, Lorg/apache/commons/io/input/x;->k(Ljava/io/InputStream;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    move-result-object p2

    .line 13
    :try_start_0
    invoke-virtual {p0, p1, v0, p2}, Lorg/apache/commons/io/input/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    move-result-object p1
    :try_end_0
    .catch Lorg/apache/commons/io/input/XmlStreamReaderException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    return-object p1

    .line 18
    :catch_0
    move-exception p1

    .line 19
    if-eqz p3, :cond_0

    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-direct {p0, p2, p1}, Lorg/apache/commons/io/input/x;->d(Ljava/lang/String;Lorg/apache/commons/io/input/XmlStreamReaderException;)Ljava/lang/String;

    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_0
    throw p1
.end method

.method static f(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 4
    const-string v1, ";"

    .line 6
    invoke-virtual {p0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 9
    move-result v1

    .line 10
    const/4 v2, -0x1

    .line 11
    if-le v1, v2, :cond_1

    .line 13
    const/4 v2, 0x1

    .line 14
    add-int/2addr v1, v2

    .line 15
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 18
    move-result-object p0

    .line 19
    sget-object v1, Lorg/apache/commons/io/input/x;->p:Ljava/util/regex/Pattern;

    .line 21
    invoke-virtual {v1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 31
    invoke-virtual {p0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 34
    move-result-object p0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object p0, v0

    .line 37
    :goto_0
    if-eqz p0, :cond_1

    .line 39
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 41
    invoke-virtual {p0, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 44
    move-result-object p0

    .line 45
    return-object p0

    .line 46
    :cond_1
    return-object v0
.end method

.method static g(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    const-string v0, ";"

    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 8
    move-result v0

    .line 9
    if-ltz v0, :cond_0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 15
    move-result-object p0

    .line 16
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method private static k(Ljava/io/InputStream;Ljava/lang/String;)Ljava/lang/String;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_4

    .line 4
    const/16 v1, 0x1000

    .line 6
    new-array v2, v1, [B

    .line 8
    invoke-virtual {p0, v1}, Ljava/io/InputStream;->mark(I)V

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {p0, v2, v3, v1}, Ljava/io/InputStream;->read([BII)I

    .line 15
    move-result v4

    .line 16
    const/4 v5, -0x1

    .line 17
    move-object v8, v0

    .line 18
    move v9, v1

    .line 19
    move v7, v3

    .line 20
    move v6, v5

    .line 21
    :goto_0
    if-eq v4, v5, :cond_0

    .line 23
    if-ne v6, v5, :cond_0

    .line 25
    if-ge v7, v1, :cond_0

    .line 27
    add-int/2addr v7, v4

    .line 28
    sub-int/2addr v9, v4

    .line 29
    invoke-virtual {p0, v2, v7, v9}, Ljava/io/InputStream;->read([BII)I

    .line 32
    move-result v4

    .line 33
    new-instance v8, Ljava/lang/String;

    .line 35
    invoke-direct {v8, v2, v3, v7, p1}, Ljava/lang/String;-><init>([BIILjava/lang/String;)V

    .line 38
    const/16 v6, 0x3e

    .line 40
    invoke-virtual {v8, v6}, Ljava/lang/String;->indexOf(I)I

    .line 43
    move-result v6

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    if-ne v6, v5, :cond_2

    .line 47
    if-ne v4, v5, :cond_1

    .line 49
    new-instance p0, Ljava/io/IOException;

    .line 51
    const-string p1, "Unexpected end of XML stream"

    .line 53
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 56
    throw p0

    .line 57
    :cond_1
    new-instance p0, Ljava/io/IOException;

    .line 59
    const-string p1, "XML prolog or ROOT element not found on first "

    .line 61
    const-string v0, " bytes"

    .line 63
    invoke-static {p1, v7, v0}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 66
    move-result-object p1

    .line 67
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 70
    throw p0

    .line 71
    :cond_2
    if-lez v7, :cond_4

    .line 73
    invoke-virtual {p0}, Ljava/io/InputStream;->reset()V

    .line 76
    new-instance p0, Ljava/io/BufferedReader;

    .line 78
    new-instance p1, Ljava/io/StringReader;

    .line 80
    const/4 v1, 0x1

    .line 81
    add-int/2addr v6, v1

    .line 82
    invoke-virtual {v8, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 85
    move-result-object v2

    .line 86
    invoke-direct {p1, v2}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 89
    invoke-direct {p0, p1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 92
    new-instance p1, Ljava/lang/StringBuffer;

    .line 94
    invoke-direct {p1}, Ljava/lang/StringBuffer;-><init>()V

    .line 97
    invoke-virtual {p0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 100
    move-result-object v2

    .line 101
    :goto_1
    if-eqz v2, :cond_3

    .line 103
    invoke-virtual {p1, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 106
    invoke-virtual {p0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    .line 109
    move-result-object v2

    .line 110
    goto :goto_1

    .line 111
    :cond_3
    sget-object p0, Lorg/apache/commons/io/input/x;->q:Ljava/util/regex/Pattern;

    .line 113
    invoke-virtual {p0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 116
    move-result-object p0

    .line 117
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 120
    move-result p1

    .line 121
    if-eqz p1, :cond_4

    .line 123
    invoke-virtual {p0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 126
    move-result-object p0

    .line 127
    invoke-virtual {p0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 130
    move-result-object p0

    .line 131
    invoke-static {p0, v1, v1}, Landroidx/core/content/g;->a(Ljava/lang/String;II)Ljava/lang/String;

    .line 134
    move-result-object p0

    .line 135
    return-object p0

    .line 136
    :cond_4
    return-object v0
.end method

.method static o(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    const-string v0, "application/xml"

    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const-string v0, "application/xml-dtd"

    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    const-string v0, "application/xml-external-parsed-entity"

    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 27
    const-string v0, "application/"

    .line 29
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 35
    const-string v0, "+xml"

    .line 37
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_1

    .line 43
    :cond_0
    const/4 p0, 0x1

    .line 44
    return p0

    .line 45
    :cond_1
    const/4 p0, 0x0

    .line 46
    return p0
.end method

.method static p(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    if-eqz p0, :cond_1

    .line 3
    const-string v0, "text/xml"

    .line 5
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const-string v0, "text/xml-external-parsed-entity"

    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    const-string v0, "text/"

    .line 21
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 27
    const-string v0, "+xml"

    .line 29
    invoke-virtual {p0, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 32
    move-result p0

    .line 33
    if-eqz p0, :cond_1

    .line 35
    :cond_0
    const/4 p0, 0x1

    .line 36
    return p0

    .line 37
    :cond_1
    const/4 p0, 0x0

    .line 38
    return p0
.end method


# virtual methods
.method a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p5, :cond_0

    .line 3
    if-eqz p4, :cond_0

    .line 5
    return-object p4

    .line 6
    :cond_0
    invoke-static {p1}, Lorg/apache/commons/io/input/x;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    move-result-object v2

    .line 10
    invoke-static {p1}, Lorg/apache/commons/io/input/x;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    move-result-object v3

    .line 14
    invoke-static {v2}, Lorg/apache/commons/io/input/x;->o(Ljava/lang/String;)Z

    .line 17
    move-result p1

    .line 18
    invoke-static {v2}, Lorg/apache/commons/io/input/x;->p(Ljava/lang/String;)Z

    .line 21
    move-result p5

    .line 22
    if-nez p1, :cond_1

    .line 24
    if-eqz p5, :cond_2

    .line 26
    :cond_1
    move-object v4, p2

    .line 27
    move-object v5, p3

    .line 28
    move-object v6, p4

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    const-string p1, "Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], Invalid MIME"

    .line 32
    filled-new-array {v2, v3, p2, p3, p4}, [Ljava/lang/Object;

    .line 35
    move-result-object p5

    .line 36
    invoke-static {p1, p5}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 39
    move-result-object v1

    .line 40
    new-instance v0, Lorg/apache/commons/io/input/XmlStreamReaderException;

    .line 42
    move-object v4, p2

    .line 43
    move-object v5, p3

    .line 44
    move-object v6, p4

    .line 45
    invoke-direct/range {v0 .. v6}, Lorg/apache/commons/io/input/XmlStreamReaderException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    throw v0

    .line 49
    :goto_0
    if-nez v3, :cond_5

    .line 51
    if-eqz p1, :cond_3

    .line 53
    invoke-virtual {p0, v4, v5, v6}, Lorg/apache/commons/io/input/x;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    move-result-object p1

    .line 57
    return-object p1

    .line 58
    :cond_3
    iget-object p1, p0, Lorg/apache/commons/io/input/x;->c:Ljava/lang/String;

    .line 60
    if-nez p1, :cond_4

    .line 62
    const-string p1, "US-ASCII"

    .line 64
    :cond_4
    return-object p1

    .line 65
    :cond_5
    const-string p1, "UTF-16BE"

    .line 67
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    move-result p1

    .line 71
    const-string p2, "Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], BOM must be NULL"

    .line 73
    if-nez p1, :cond_d

    .line 75
    const-string p1, "UTF-16LE"

    .line 77
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    move-result p1

    .line 81
    if-eqz p1, :cond_6

    .line 83
    goto :goto_2

    .line 84
    :cond_6
    const-string p1, "UTF-16"

    .line 86
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 89
    move-result p3

    .line 90
    const-string p4, "Invalid encoding, CT-MIME [{0}] CT-Enc [{1}] BOM [{2}] XML guess [{3}] XML prolog [{4}], encoding mismatch"

    .line 92
    if-eqz p3, :cond_8

    .line 94
    if-eqz v4, :cond_7

    .line 96
    invoke-virtual {v4, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 99
    move-result p1

    .line 100
    if-eqz p1, :cond_7

    .line 102
    return-object v4

    .line 103
    :cond_7
    filled-new-array {v2, v3, v4, v5, v6}, [Ljava/lang/Object;

    .line 106
    move-result-object p1

    .line 107
    invoke-static {p4, p1}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 110
    move-result-object v1

    .line 111
    new-instance v0, Lorg/apache/commons/io/input/XmlStreamReaderException;

    .line 113
    invoke-direct/range {v0 .. v6}, Lorg/apache/commons/io/input/XmlStreamReaderException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    throw v0

    .line 117
    :cond_8
    const-string p1, "UTF-32BE"

    .line 119
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    move-result p1

    .line 123
    if-nez p1, :cond_b

    .line 125
    const-string p1, "UTF-32LE"

    .line 127
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 130
    move-result p1

    .line 131
    if-eqz p1, :cond_9

    .line 133
    goto :goto_1

    .line 134
    :cond_9
    const-string p1, "UTF-32"

    .line 136
    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    move-result p2

    .line 140
    if-eqz p2, :cond_e

    .line 142
    if-eqz v4, :cond_a

    .line 144
    invoke-virtual {v4, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 147
    move-result p1

    .line 148
    if-eqz p1, :cond_a

    .line 150
    return-object v4

    .line 151
    :cond_a
    filled-new-array {v2, v3, v4, v5, v6}, [Ljava/lang/Object;

    .line 154
    move-result-object p1

    .line 155
    invoke-static {p4, p1}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 158
    move-result-object v1

    .line 159
    new-instance v0, Lorg/apache/commons/io/input/XmlStreamReaderException;

    .line 161
    invoke-direct/range {v0 .. v6}, Lorg/apache/commons/io/input/XmlStreamReaderException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 164
    throw v0

    .line 165
    :cond_b
    :goto_1
    if-nez v4, :cond_c

    .line 167
    goto :goto_3

    .line 168
    :cond_c
    filled-new-array {v2, v3, v4, v5, v6}, [Ljava/lang/Object;

    .line 171
    move-result-object p1

    .line 172
    invoke-static {p2, p1}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 175
    move-result-object v1

    .line 176
    new-instance v0, Lorg/apache/commons/io/input/XmlStreamReaderException;

    .line 178
    invoke-direct/range {v0 .. v6}, Lorg/apache/commons/io/input/XmlStreamReaderException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 181
    throw v0

    .line 182
    :cond_d
    :goto_2
    if-nez v4, :cond_f

    .line 184
    :cond_e
    :goto_3
    return-object v3

    .line 185
    :cond_f
    filled-new-array {v2, v3, v4, v5, v6}, [Ljava/lang/Object;

    .line 188
    move-result-object p1

    .line 189
    invoke-static {p2, p1}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 192
    move-result-object v1

    .line 193
    new-instance v0, Lorg/apache/commons/io/input/XmlStreamReaderException;

    .line 195
    invoke-direct/range {v0 .. v6}, Lorg/apache/commons/io/input/XmlStreamReaderException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 198
    throw v0
.end method

.method b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "UTF-16LE"

    .line 3
    const-string v1, "UTF-16BE"

    .line 5
    const-string v2, "UTF-16"

    .line 7
    const-string v3, "UTF-8"

    .line 9
    if-nez p1, :cond_5

    .line 11
    if-eqz p2, :cond_3

    .line 13
    if-nez p3, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_2

    .line 22
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_1

    .line 28
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_2

    .line 34
    :cond_1
    return-object p2

    .line 35
    :cond_2
    return-object p3

    .line 36
    :cond_3
    :goto_0
    iget-object p1, p0, Lorg/apache/commons/io/input/x;->c:Ljava/lang/String;

    .line 38
    if-nez p1, :cond_4

    .line 40
    return-object v3

    .line 41
    :cond_4
    return-object p1

    .line 42
    :cond_5
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    move-result v4

    .line 46
    const-string v5, "Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] encoding mismatch"

    .line 48
    if-eqz v4, :cond_9

    .line 50
    if-eqz p2, :cond_7

    .line 52
    invoke-virtual {p2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_6

    .line 58
    goto :goto_1

    .line 59
    :cond_6
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 62
    move-result-object v0

    .line 63
    invoke-static {v5, v0}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    move-result-object v0

    .line 67
    new-instance v1, Lorg/apache/commons/io/input/XmlStreamReaderException;

    .line 69
    invoke-direct {v1, v0, p1, p2, p3}, Lorg/apache/commons/io/input/XmlStreamReaderException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    throw v1

    .line 73
    :cond_7
    :goto_1
    if-eqz p3, :cond_14

    .line 75
    invoke-virtual {p3, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_8

    .line 81
    goto/16 :goto_6

    .line 83
    :cond_8
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 86
    move-result-object v0

    .line 87
    invoke-static {v5, v0}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 90
    move-result-object v0

    .line 91
    new-instance v1, Lorg/apache/commons/io/input/XmlStreamReaderException;

    .line 93
    invoke-direct {v1, v0, p1, p2, p3}, Lorg/apache/commons/io/input/XmlStreamReaderException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 96
    throw v1

    .line 97
    :cond_9
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    move-result v1

    .line 101
    if-nez v1, :cond_10

    .line 103
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_a

    .line 109
    goto :goto_4

    .line 110
    :cond_a
    const-string v0, "UTF-32BE"

    .line 112
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    move-result v0

    .line 116
    if-nez v0, :cond_c

    .line 118
    const-string v0, "UTF-32LE"

    .line 120
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_b

    .line 126
    goto :goto_2

    .line 127
    :cond_b
    const-string v0, "Invalid encoding, BOM [{0}] XML guess [{1}] XML prolog [{2}] unknown BOM"

    .line 129
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 132
    move-result-object v1

    .line 133
    invoke-static {v0, v1}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 136
    move-result-object v0

    .line 137
    new-instance v1, Lorg/apache/commons/io/input/XmlStreamReaderException;

    .line 139
    invoke-direct {v1, v0, p1, p2, p3}, Lorg/apache/commons/io/input/XmlStreamReaderException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 142
    throw v1

    .line 143
    :cond_c
    :goto_2
    if-eqz p2, :cond_e

    .line 145
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_d

    .line 151
    goto :goto_3

    .line 152
    :cond_d
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 155
    move-result-object v0

    .line 156
    invoke-static {v5, v0}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 159
    move-result-object v0

    .line 160
    new-instance v1, Lorg/apache/commons/io/input/XmlStreamReaderException;

    .line 162
    invoke-direct {v1, v0, p1, p2, p3}, Lorg/apache/commons/io/input/XmlStreamReaderException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 165
    throw v1

    .line 166
    :cond_e
    :goto_3
    if-eqz p3, :cond_14

    .line 168
    const-string v0, "UTF-32"

    .line 170
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 173
    move-result v0

    .line 174
    if-nez v0, :cond_14

    .line 176
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 179
    move-result v0

    .line 180
    if-eqz v0, :cond_f

    .line 182
    goto :goto_6

    .line 183
    :cond_f
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 186
    move-result-object v0

    .line 187
    invoke-static {v5, v0}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 190
    move-result-object v0

    .line 191
    new-instance v1, Lorg/apache/commons/io/input/XmlStreamReaderException;

    .line 193
    invoke-direct {v1, v0, p1, p2, p3}, Lorg/apache/commons/io/input/XmlStreamReaderException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 196
    throw v1

    .line 197
    :cond_10
    :goto_4
    if-eqz p2, :cond_12

    .line 199
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_11

    .line 205
    goto :goto_5

    .line 206
    :cond_11
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 209
    move-result-object v0

    .line 210
    invoke-static {v5, v0}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 213
    move-result-object v0

    .line 214
    new-instance v1, Lorg/apache/commons/io/input/XmlStreamReaderException;

    .line 216
    invoke-direct {v1, v0, p1, p2, p3}, Lorg/apache/commons/io/input/XmlStreamReaderException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 219
    throw v1

    .line 220
    :cond_12
    :goto_5
    if-eqz p3, :cond_14

    .line 222
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    move-result v0

    .line 226
    if-nez v0, :cond_14

    .line 228
    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_13

    .line 234
    goto :goto_6

    .line 235
    :cond_13
    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    .line 238
    move-result-object v0

    .line 239
    invoke-static {v5, v0}, Ljava/text/MessageFormat;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 242
    move-result-object v0

    .line 243
    new-instance v1, Lorg/apache/commons/io/input/XmlStreamReaderException;

    .line 245
    invoke-direct {v1, v0, p1, p2, p3}, Lorg/apache/commons/io/input/XmlStreamReaderException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 248
    throw v1

    .line 249
    :cond_14
    :goto_6
    return-object p1
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/commons/io/input/x;->a:Ljava/io/Reader;

    .line 3
    invoke-virtual {v0}, Ljava/io/Reader;->close()V

    .line 6
    return-void
.end method

.method public h()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/commons/io/input/x;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public i()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/commons/io/input/x;->b:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public read([CII)I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/commons/io/input/x;->a:Ljava/io/Reader;

    .line 3
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/Reader;->read([CII)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method
