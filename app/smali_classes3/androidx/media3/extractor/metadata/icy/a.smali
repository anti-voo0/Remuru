.class public final Landroidx/media3/extractor/metadata/icy/a;
.super Landroidx/media3/extractor/metadata/d;
.source "IcyDecoder.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field private static final c:Ljava/util/regex/Pattern;

.field private static final d:Ljava/lang/String;

.field private static final e:Ljava/lang/String;


# instance fields
.field private final a:Ljava/nio/charset/CharsetDecoder;

.field private final b:Ljava/nio/charset/CharsetDecoder;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "streamtitle"

    sput-object v0, Landroidx/media3/extractor/metadata/icy/a;->d:Ljava/lang/String;

    const-string v0, "streamurl"

    sput-object v0, Landroidx/media3/extractor/metadata/icy/a;->e:Ljava/lang/String;

    .line 1
    const-string v0, "(.+?)=\'(.*?)\';"

    .line 3
    const/16 v1, 0x20

    .line 5
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Landroidx/media3/extractor/metadata/icy/a;->c:Ljava/util/regex/Pattern;

    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 6
    invoke-virtual {v0}, Ljava/nio/charset/Charset;->newDecoder()Ljava/nio/charset/CharsetDecoder;

    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Landroidx/media3/extractor/metadata/icy/a;->a:Ljava/nio/charset/CharsetDecoder;

    .line 12
    sget-object v0, Ljava/nio/charset/StandardCharsets;->ISO_8859_1:Ljava/nio/charset/Charset;

    .line 14
    invoke-virtual {v0}, Ljava/nio/charset/Charset;->newDecoder()Ljava/nio/charset/CharsetDecoder;

    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Landroidx/media3/extractor/metadata/icy/a;->b:Ljava/nio/charset/CharsetDecoder;

    .line 20
    return-void
.end method

.method private c(Ljava/nio/ByteBuffer;)Ljava/lang/String;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/extractor/metadata/icy/a;->a:Ljava/nio/charset/CharsetDecoder;

    .line 3
    invoke-virtual {v0, p1}, Ljava/nio/charset/CharsetDecoder;->decode(Ljava/nio/ByteBuffer;)Ljava/nio/CharBuffer;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/nio/CharBuffer;->toString()Ljava/lang/String;

    .line 10
    move-result-object v0
    :try_end_0
    .catch Ljava/nio/charset/CharacterCodingException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v1, p0, Landroidx/media3/extractor/metadata/icy/a;->a:Ljava/nio/charset/CharsetDecoder;

    .line 13
    invoke-virtual {v1}, Ljava/nio/charset/CharsetDecoder;->reset()Ljava/nio/charset/CharsetDecoder;

    .line 16
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 19
    return-object v0

    .line 20
    :catchall_0
    move-exception v0

    .line 21
    iget-object v1, p0, Landroidx/media3/extractor/metadata/icy/a;->a:Ljava/nio/charset/CharsetDecoder;

    .line 23
    invoke-virtual {v1}, Ljava/nio/charset/CharsetDecoder;->reset()Ljava/nio/charset/CharsetDecoder;

    .line 26
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 29
    throw v0

    .line 30
    :catch_0
    iget-object v0, p0, Landroidx/media3/extractor/metadata/icy/a;->a:Ljava/nio/charset/CharsetDecoder;

    .line 32
    invoke-virtual {v0}, Ljava/nio/charset/CharsetDecoder;->reset()Ljava/nio/charset/CharsetDecoder;

    .line 35
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 38
    :try_start_1
    iget-object v0, p0, Landroidx/media3/extractor/metadata/icy/a;->b:Ljava/nio/charset/CharsetDecoder;

    .line 40
    invoke-virtual {v0, p1}, Ljava/nio/charset/CharsetDecoder;->decode(Ljava/nio/ByteBuffer;)Ljava/nio/CharBuffer;

    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ljava/nio/CharBuffer;->toString()Ljava/lang/String;

    .line 47
    move-result-object v0
    :try_end_1
    .catch Ljava/nio/charset/CharacterCodingException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 48
    iget-object v1, p0, Landroidx/media3/extractor/metadata/icy/a;->b:Ljava/nio/charset/CharsetDecoder;

    .line 50
    invoke-virtual {v1}, Ljava/nio/charset/CharsetDecoder;->reset()Ljava/nio/charset/CharsetDecoder;

    .line 53
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 56
    return-object v0

    .line 57
    :catchall_1
    move-exception v0

    .line 58
    iget-object v1, p0, Landroidx/media3/extractor/metadata/icy/a;->b:Ljava/nio/charset/CharsetDecoder;

    .line 60
    invoke-virtual {v1}, Ljava/nio/charset/CharsetDecoder;->reset()Ljava/nio/charset/CharsetDecoder;

    .line 63
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 66
    throw v0

    .line 67
    :catch_1
    iget-object v0, p0, Landroidx/media3/extractor/metadata/icy/a;->b:Ljava/nio/charset/CharsetDecoder;

    .line 69
    invoke-virtual {v0}, Ljava/nio/charset/CharsetDecoder;->reset()Ljava/nio/charset/CharsetDecoder;

    .line 72
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    .line 75
    const/4 p1, 0x0

    .line 76
    return-object p1
.end method


# virtual methods
.method protected b(Landroidx/media3/extractor/metadata/b;Ljava/nio/ByteBuffer;)Landroidx/media3/common/g1;
    .locals 7

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    const/4 v0, 0x1

    .line 3
    invoke-direct {p0, p2}, Landroidx/media3/extractor/metadata/icy/a;->c(Ljava/nio/ByteBuffer;)Ljava/lang/String;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p2}, Ljava/nio/Buffer;->limit()I

    .line 10
    move-result v2

    .line 11
    new-array v2, v2, [B

    .line 13
    invoke-virtual {p2, v2}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 16
    const/4 p2, 0x0

    .line 17
    if-nez v1, :cond_0

    .line 19
    new-instance v1, Landroidx/media3/common/g1;

    .line 21
    new-instance v3, Landroidx/media3/extractor/metadata/icy/c;

    .line 23
    invoke-direct {v3, v2, p2, p2}, Landroidx/media3/extractor/metadata/icy/c;-><init>([BLjava/lang/String;Ljava/lang/String;)V

    .line 26
    new-array p2, v0, [Landroidx/media3/common/g1$a;

    .line 28
    aput-object v3, p2, p1

    .line 30
    invoke-direct {v1, p2}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 33
    return-object v1

    .line 34
    :cond_0
    sget-object v3, Landroidx/media3/extractor/metadata/icy/a;->c:Ljava/util/regex/Pattern;

    .line 36
    invoke-virtual {v3, v1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 39
    move-result-object v1

    .line 40
    move v4, p1

    .line 41
    move-object v3, p2

    .line 42
    :goto_0
    invoke-virtual {v1, v4}, Ljava/util/regex/Matcher;->find(I)Z

    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_4

    .line 48
    invoke-virtual {v1, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 51
    move-result-object v4

    .line 52
    const/4 v5, 0x2

    .line 53
    invoke-virtual {v1, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 56
    move-result-object v5

    .line 57
    if-eqz v4, :cond_3

    .line 59
    invoke-static {v4}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    const-string v6, "streamurl"

    .line 68
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    move-result v6

    .line 72
    if-nez v6, :cond_2

    .line 74
    const-string v6, "streamtitle"

    .line 76
    invoke-virtual {v4, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    move-result v4

    .line 80
    if-nez v4, :cond_1

    .line 82
    goto :goto_1

    .line 83
    :cond_1
    move-object p2, v5

    .line 84
    goto :goto_1

    .line 85
    :cond_2
    move-object v3, v5

    .line 86
    :cond_3
    :goto_1
    invoke-virtual {v1}, Ljava/util/regex/Matcher;->end()I

    .line 89
    move-result v4

    .line 90
    goto :goto_0

    .line 91
    :cond_4
    new-instance v1, Landroidx/media3/common/g1;

    .line 93
    new-instance v4, Landroidx/media3/extractor/metadata/icy/c;

    .line 95
    invoke-direct {v4, v2, p2, v3}, Landroidx/media3/extractor/metadata/icy/c;-><init>([BLjava/lang/String;Ljava/lang/String;)V

    .line 98
    new-array p2, v0, [Landroidx/media3/common/g1$a;

    .line 100
    aput-object v4, p2, p1

    .line 102
    invoke-direct {v1, p2}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 105
    return-object v1
.end method
