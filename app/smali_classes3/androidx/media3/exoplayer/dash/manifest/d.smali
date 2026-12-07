.class public Landroidx/media3/exoplayer/dash/manifest/d;
.super Lorg/xml/sax/helpers/DefaultHandler;
.source "DashManifestParser.java"

# interfaces
.implements Landroidx/media3/exoplayer/upstream/p$a;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/dash/manifest/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lorg/xml/sax/helpers/DefaultHandler;",
        "Landroidx/media3/exoplayer/upstream/p$a<",
        "Landroidx/media3/exoplayer/dash/manifest/c;",
        ">;"
    }
.end annotation


# static fields
.field private static final b:Ljava/lang/String;

.field private static final c:Ljava/util/regex/Pattern;

.field private static final d:Ljava/util/regex/Pattern;

.field private static final e:Ljava/util/regex/Pattern;

.field private static final f:[I

.field private static final g:[I


# instance fields
.field private final a:Lorg/xmlpull/v1/XmlPullParserFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "MpdParser"

    sput-object v0, Landroidx/media3/exoplayer/dash/manifest/d;->b:Ljava/lang/String;

    .line 1
    const-string v0, "(\\d+)(?:/(\\d+))?"

    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/media3/exoplayer/dash/manifest/d;->c:Ljava/util/regex/Pattern;

    .line 9
    const-string v0, "CC([1-4])=.*"

    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Landroidx/media3/exoplayer/dash/manifest/d;->d:Ljava/util/regex/Pattern;

    .line 17
    const-string v0, "([1-9]|[1-5][0-9]|6[0-3])=.*"

    .line 19
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Landroidx/media3/exoplayer/dash/manifest/d;->e:Ljava/util/regex/Pattern;

    .line 25
    const/16 v0, 0x13

    .line 27
    new-array v0, v0, [I

    .line 29
    fill-array-data v0, :array_0

    .line 32
    sput-object v0, Landroidx/media3/exoplayer/dash/manifest/d;->f:[I

    .line 34
    const/16 v0, 0x15

    .line 36
    new-array v0, v0, [I

    .line 38
    fill-array-data v0, :array_1

    .line 41
    sput-object v0, Landroidx/media3/exoplayer/dash/manifest/d;->g:[I

    .line 43
    return-void

    .line 29
    nop

    :array_0
    .array-data 4
        0x2
        0x1
        0x2
        0x2
        0x2
        0x2
        0x1
        0x2
        0x2
        0x1
        0x1
        0x1
        0x1
        0x2
        0x1
        0x1
        0x2
        0x2
        0x2
    .end array-data

    .line 38
    :array_1
    .array-data 4
        -0x1
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
        0x8
        0x2
        0x3
        0x4
        0x7
        0x8
        0x18
        0x8
        0xc
        0xa
        0xc
        0xe
        0xc
        0xe
    .end array-data
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Lorg/xml/sax/helpers/DefaultHandler;-><init>()V

    .line 4
    :try_start_0
    invoke-static {}, Lorg/xmlpull/v1/XmlPullParserFactory;->newInstance()Lorg/xmlpull/v1/XmlPullParserFactory;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/media3/exoplayer/dash/manifest/d;->a:Lorg/xmlpull/v1/XmlPullParserFactory;
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-void

    .line 11
    :catch_0
    move-exception v0

    .line 12
    new-instance v1, Ljava/lang/RuntimeException;

    .line 14
    const-string v2, "Couldn\'t create XmlPullParserFactory instance"

    .line 16
    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    throw v1
.end method

.method protected static D(Ljava/util/List;)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_2

    .line 8
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroidx/media3/exoplayer/dash/manifest/e;

    .line 14
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 16
    const-string v3, "urn:scte:dash:cc:cea-608:2015"

    .line 18
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 24
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 26
    if-eqz v2, :cond_1

    .line 28
    sget-object v3, Landroidx/media3/exoplayer/dash/manifest/d;->d:Ljava/util/regex/Pattern;

    .line 30
    invoke-virtual {v3, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 40
    const/4 p0, 0x1

    .line 41
    invoke-virtual {v2, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 48
    move-result p0

    .line 49
    return p0

    .line 50
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 52
    const-string v3, "Unable to parse CEA-608 channel number from: "

    .line 54
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    iget-object v1, v1, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 59
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    move-result-object v1

    .line 66
    const-string v2, "MpdParser"

    .line 68
    invoke-static {v2, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    const/4 p0, -0x1

    .line 75
    return p0
.end method

.method protected static E(Ljava/util/List;)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_2

    .line 8
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroidx/media3/exoplayer/dash/manifest/e;

    .line 14
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 16
    const-string v3, "urn:scte:dash:cc:cea-708:2015"

    .line 18
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_1

    .line 24
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 26
    if-eqz v2, :cond_1

    .line 28
    sget-object v3, Landroidx/media3/exoplayer/dash/manifest/d;->e:Ljava/util/regex/Pattern;

    .line 30
    invoke-virtual {v3, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->matches()Z

    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 40
    const/4 p0, 0x1

    .line 41
    invoke-virtual {v2, p0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 48
    move-result p0

    .line 49
    return p0

    .line 50
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 52
    const-string v3, "Unable to parse CEA-708 service block number from: "

    .line 54
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    iget-object v1, v1, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 59
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 65
    move-result-object v1

    .line 66
    const-string v2, "MpdParser"

    .line 68
    invoke-static {v2, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    const/4 p0, -0x1

    .line 75
    return p0
.end method

.method protected static H(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;J)J
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0, p1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    move-result-object p0

    .line 6
    if-nez p0, :cond_0

    .line 8
    return-wide p2

    .line 9
    :cond_0
    invoke-static {p0}, Landroidx/media3/common/util/r1;->W1(Ljava/lang/String;)J

    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method protected static I(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "schemeIdUri"

    .line 3
    const-string v1, ""

    .line 5
    invoke-static {p0, v0, v1}, Landroidx/media3/exoplayer/dash/manifest/d;->u0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const-string v2, "value"

    .line 12
    invoke-interface {p0, v1, v2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object v2

    .line 16
    if-nez v2, :cond_0

    .line 18
    move-object v2, v1

    .line 19
    :cond_0
    const-string v3, "id"

    .line 21
    invoke-interface {p0, v1, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object v3

    .line 25
    if-nez v3, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object v1, v3

    .line 29
    :cond_2
    :goto_0
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 32
    invoke-static {p0, p1}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_2

    .line 38
    new-instance p0, Landroidx/media3/exoplayer/dash/manifest/e;

    .line 40
    invoke-direct {p0, v0, v2, v1}, Landroidx/media3/exoplayer/dash/manifest/e;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    return-object p0
.end method

.method protected static J(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "value"

    .line 4
    invoke-interface {p0, v0, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_2

    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x6

    .line 15
    if-eq v0, v1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 v0, 0x10

    .line 20
    invoke-static {p0, v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 23
    move-result p0

    .line 24
    const/high16 v0, 0x800000

    .line 26
    and-int/2addr v0, p0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    invoke-static {p1}, Landroidx/media3/exoplayer/dash/manifest/d;->L(Ljava/lang/String;)I

    .line 32
    move-result p0

    .line 33
    return p0

    .line 34
    :cond_1
    invoke-static {p0}, Landroidx/media3/exoplayer/dash/manifest/d;->K(I)I

    .line 37
    move-result p0

    .line 38
    return p0

    .line 39
    :cond_2
    :goto_0
    const/4 p0, -0x1

    .line 40
    return p0
.end method

.method private static K(I)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    sget-object v2, Landroidx/media3/exoplayer/dash/manifest/d;->f:[I

    .line 5
    array-length v3, v2

    .line 6
    if-ge v0, v3, :cond_0

    .line 8
    shr-int v3, p0, v0

    .line 10
    and-int/lit8 v3, v3, 0x1

    .line 12
    aget v2, v2, v0

    .line 14
    mul-int/2addr v3, v2

    .line 15
    add-int/2addr v1, v3

    .line 16
    add-int/lit8 v0, v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    if-nez v1, :cond_1

    .line 21
    const/4 p0, -0x1

    .line 22
    return p0

    .line 23
    :cond_1
    return v1
.end method

.method private static L(Ljava/lang/String;)I
    .locals 4

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/util/r1;->B2(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    array-length v0, p0

    .line 6
    const/4 v1, -0x1

    .line 7
    if-nez v0, :cond_0

    .line 9
    return v1

    .line 10
    :cond_0
    const/16 v0, 0x2e

    .line 12
    invoke-static {v0}, Lcom/google/common/base/o0;->h(C)Lcom/google/common/base/o0;

    .line 15
    move-result-object v0

    .line 16
    const/4 v2, 0x0

    .line 17
    aget-object p0, p0, v2

    .line 19
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {v0, p0}, Lcom/google/common/base/o0;->o(Ljava/lang/CharSequence;)Ljava/util/List;

    .line 30
    move-result-object p0

    .line 31
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 34
    move-result v0

    .line 35
    const/4 v3, 0x4

    .line 36
    if-ne v0, v3, :cond_4

    .line 38
    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Ljava/lang/String;

    .line 44
    const-string v2, "ac-4"

    .line 46
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    const/4 v0, 0x3

    .line 54
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Ljava/lang/String;

    .line 60
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    const-string v0, "03"

    .line 65
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_3

    .line 71
    const-string v0, "04"

    .line 73
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    move-result p0

    .line 77
    if-nez p0, :cond_2

    .line 79
    return v1

    .line 80
    :cond_2
    const/16 p0, 0x15

    .line 82
    return p0

    .line 83
    :cond_3
    const/16 p0, 0x12

    .line 85
    return p0

    .line 86
    :cond_4
    :goto_0
    return v1
.end method

.method protected static M(Lorg/xmlpull/v1/XmlPullParser;)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    const-string v3, "value"

    .line 6
    invoke-interface {p0, v2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    move-result-object p0

    .line 10
    const/4 v2, -0x1

    .line 11
    if-nez p0, :cond_0

    .line 13
    return v2

    .line 14
    :cond_0
    invoke-static {p0}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 24
    move-result v3

    .line 25
    sparse-switch v3, :sswitch_data_0

    .line 28
    :goto_0
    move p0, v2

    .line 29
    goto :goto_1

    .line 30
    :sswitch_0
    const-string v3, "fa01"

    .line 32
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 p0, 0x4

    .line 40
    goto :goto_1

    .line 41
    :sswitch_1
    const-string v3, "f801"

    .line 43
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    move-result p0

    .line 47
    if-nez p0, :cond_2

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 p0, 0x3

    .line 51
    goto :goto_1

    .line 52
    :sswitch_2
    const-string v3, "f800"

    .line 54
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    move-result p0

    .line 58
    if-nez p0, :cond_3

    .line 60
    goto :goto_0

    .line 61
    :cond_3
    move p0, v0

    .line 62
    goto :goto_1

    .line 63
    :sswitch_3
    const-string v3, "a000"

    .line 65
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    move-result p0

    .line 69
    if-nez p0, :cond_4

    .line 71
    goto :goto_0

    .line 72
    :cond_4
    move p0, v1

    .line 73
    goto :goto_1

    .line 74
    :sswitch_4
    const-string v3, "4000"

    .line 76
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 79
    move-result p0

    .line 80
    if-nez p0, :cond_5

    .line 82
    goto :goto_0

    .line 83
    :cond_5
    const/4 p0, 0x0

    .line 84
    :goto_1
    packed-switch p0, :pswitch_data_0

    .line 87
    return v2

    .line 88
    :pswitch_0
    const/16 p0, 0x8

    .line 90
    return p0

    .line 91
    :pswitch_1
    const/4 p0, 0x6

    .line 92
    return p0

    .line 93
    :pswitch_2
    const/4 p0, 0x5

    .line 94
    return p0

    .line 95
    :pswitch_3
    return v0

    .line 96
    :pswitch_4
    return v1

    .line 25
    :sswitch_data_0
    .sparse-switch
        0x185d7c -> :sswitch_4
        0x2cd22f -> :sswitch_3
        0x2f3612 -> :sswitch_2
        0x2f3613 -> :sswitch_1
        0x2fcffc -> :sswitch_0
    .end sparse-switch

    .line 84
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected static N(Lorg/xmlpull/v1/XmlPullParser;)I
    .locals 2

    .prologue
    .line 1
    const-string v0, "value"

    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-static {p0, v0, v1}, Landroidx/media3/exoplayer/dash/manifest/d;->X(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)I

    .line 7
    move-result p0

    .line 8
    if-lez p0, :cond_0

    .line 10
    const/16 v0, 0x21

    .line 12
    if-ge p0, v0, :cond_0

    .line 14
    return p0

    .line 15
    :cond_0
    return v1
.end method

.method protected static O(Lorg/xmlpull/v1/XmlPullParser;)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "value"

    .line 4
    invoke-interface {p0, v0, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    move-result-object p0

    .line 8
    const/4 v0, -0x1

    .line 9
    if-nez p0, :cond_0

    .line 11
    return v0

    .line 12
    :cond_0
    const/16 v1, 0x10

    .line 14
    invoke-static {p0, v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 17
    move-result p0

    .line 18
    invoke-static {p0}, Ljava/lang/Integer;->bitCount(I)I

    .line 21
    move-result p0

    .line 22
    if-nez p0, :cond_1

    .line 24
    return v0

    .line 25
    :cond_1
    return p0
.end method

.method protected static P(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;J)J
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0, p1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    move-result-object p0

    .line 6
    if-nez p0, :cond_0

    .line 8
    return-wide p2

    .line 9
    :cond_0
    invoke-static {p0}, Landroidx/media3/common/util/r1;->X1(Ljava/lang/String;)J

    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method protected static Q(Ljava/util/List;)Ljava/lang/String;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_3

    .line 8
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroidx/media3/exoplayer/dash/manifest/e;

    .line 14
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 16
    const-string v3, "tag:dolby.com,2018:dash:EC3_ExtensionType:2018"

    .line 18
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 24
    const-string v3, "JOC"

    .line 26
    iget-object v4, v1, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 28
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_1

    .line 34
    :cond_0
    const-string v3, "tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014"

    .line 36
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 42
    const-string v2, "ec+3"

    .line 44
    iget-object v1, v1, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 46
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 52
    :cond_1
    const-string p0, "audio/eac3-joc"

    .line 54
    return-object p0

    .line 55
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_3
    const-string p0, "audio/eac3"

    .line 60
    return-object p0
.end method

.method protected static U(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;F)F
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0, p1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    move-result-object p0

    .line 6
    if-nez p0, :cond_0

    .line 8
    return p2

    .line 9
    :cond_0
    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method protected static V(Lorg/xmlpull/v1/XmlPullParser;F)F
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "frameRate"

    .line 4
    invoke-interface {p0, v0, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_1

    .line 10
    sget-object v0, Landroidx/media3/exoplayer/dash/manifest/d;->c:Ljava/util/regex/Pattern;

    .line 12
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    const/4 p1, 0x1

    .line 23
    invoke-virtual {p0, p1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 30
    move-result p1

    .line 31
    const/4 v0, 0x2

    .line 32
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 39
    move-result v0

    .line 40
    if-nez v0, :cond_0

    .line 42
    int-to-float p1, p1

    .line 43
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 46
    move-result p0

    .line 47
    int-to-float p0, p0

    .line 48
    div-float/2addr p1, p0

    .line 49
    return p1

    .line 50
    :cond_0
    int-to-float p0, p1

    .line 51
    return p0

    .line 52
    :cond_1
    return p1
.end method

.method protected static X(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0, p1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    move-result-object p0

    .line 6
    if-nez p0, :cond_0

    .line 8
    return p2

    .line 9
    :cond_0
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method protected static Z(Ljava/util/List;)J
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 8
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroidx/media3/exoplayer/dash/manifest/e;

    .line 14
    iget-object v2, v1, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 16
    const-string v3, "http://dashif.org/guidelines/last-segment-number"

    .line 18
    invoke-static {v3, v2}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    iget-object p0, v1, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 26
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 29
    move-result-wide v0

    .line 30
    return-wide v0

    .line 31
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const-wide/16 v0, -0x1

    .line 36
    return-wide v0
.end method

.method protected static a0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;J)J
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0, p1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    move-result-object p0

    .line 6
    if-nez p0, :cond_0

    .line 8
    return-wide p2

    .line 9
    :cond_0
    invoke-static {p0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method private b(Ljava/util/List;JJIJ)J
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/k$d;",
            ">;JJIJ)J"
        }
    .end annotation

    .prologue
    .line 1
    if-ltz p6, :cond_0

    .line 3
    add-int/lit8 p6, p6, 0x1

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sub-long/2addr p7, p2

    .line 7
    invoke-static {p7, p8, p4, p5}, Landroidx/media3/common/util/r1;->r(JJ)J

    .line 10
    move-result-wide p6

    .line 11
    long-to-int p6, p6

    .line 12
    :goto_0
    const/4 p7, 0x0

    .line 13
    :goto_1
    if-ge p7, p6, :cond_1

    .line 15
    invoke-virtual {p0, p2, p3, p4, p5}, Landroidx/media3/exoplayer/dash/manifest/d;->m(JJ)Landroidx/media3/exoplayer/dash/manifest/k$d;

    .line 18
    move-result-object p8

    .line 19
    invoke-interface {p1, p8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    add-long/2addr p2, p4

    .line 23
    add-int/lit8 p7, p7, 0x1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    return-wide p2
.end method

.method protected static c0(Lorg/xmlpull/v1/XmlPullParser;)I
    .locals 3

    .prologue
    .line 1
    const-string v0, "value"

    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-static {p0, v0, v1}, Landroidx/media3/exoplayer/dash/manifest/d;->X(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;I)I

    .line 7
    move-result p0

    .line 8
    if-ltz p0, :cond_0

    .line 10
    sget-object v0, Landroidx/media3/exoplayer/dash/manifest/d;->g:[I

    .line 12
    array-length v2, v0

    .line 13
    if-ge p0, v2, :cond_0

    .line 15
    aget p0, v0, p0

    .line 17
    return p0

    .line 18
    :cond_0
    return v1
.end method

.method private static p(II)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p0, v0, :cond_0

    .line 4
    return p1

    .line 5
    :cond_0
    if-ne p1, v0, :cond_1

    .line 7
    return p0

    .line 8
    :cond_1
    if-ne p0, p1, :cond_2

    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_2
    const/4 p1, 0x0

    .line 13
    :goto_0
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 16
    return p0
.end method

.method private static q(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    return-object p1

    .line 4
    :cond_0
    if-nez p1, :cond_1

    .line 6
    return-object p0

    .line 7
    :cond_1
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Lcom/google/common/base/j0;->g0(Z)V

    .line 14
    return-object p0
.end method

.method private static r(Ljava/util/ArrayList;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/common/DrmInitData$SchemeData;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_1

    .line 9
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Landroidx/media3/common/DrmInitData$SchemeData;

    .line 15
    sget-object v3, Landroidx/media3/common/z;->u2:Ljava/util/UUID;

    .line 17
    iget-object v4, v2, Landroidx/media3/common/DrmInitData$SchemeData;->b:Ljava/util/UUID;

    .line 19
    invoke-virtual {v3, v4}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 25
    iget-object v2, v2, Landroidx/media3/common/DrmInitData$SchemeData;->c:Ljava/lang/String;

    .line 27
    if-eqz v2, :cond_0

    .line 29
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 32
    goto :goto_1

    .line 33
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v2, 0x0

    .line 37
    :goto_1
    if-nez v2, :cond_2

    .line 39
    goto :goto_3

    .line 40
    :cond_2
    :goto_2
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 43
    move-result v1

    .line 44
    if-ge v0, v1, :cond_4

    .line 46
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Landroidx/media3/common/DrmInitData$SchemeData;

    .line 52
    sget-object v3, Landroidx/media3/common/z;->t2:Ljava/util/UUID;

    .line 54
    iget-object v4, v1, Landroidx/media3/common/DrmInitData$SchemeData;->b:Ljava/util/UUID;

    .line 56
    invoke-virtual {v3, v4}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_3

    .line 62
    iget-object v3, v1, Landroidx/media3/common/DrmInitData$SchemeData;->c:Ljava/lang/String;

    .line 64
    if-nez v3, :cond_3

    .line 66
    new-instance v3, Landroidx/media3/common/DrmInitData$SchemeData;

    .line 68
    sget-object v4, Landroidx/media3/common/z;->u2:Ljava/util/UUID;

    .line 70
    iget-object v5, v1, Landroidx/media3/common/DrmInitData$SchemeData;->d:Ljava/lang/String;

    .line 72
    iget-object v1, v1, Landroidx/media3/common/DrmInitData$SchemeData;->e:[B

    .line 74
    invoke-direct {v3, v4, v2, v5, v1}, Landroidx/media3/common/DrmInitData$SchemeData;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 77
    invoke-virtual {p0, v0, v3}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 80
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 82
    goto :goto_2

    .line 83
    :cond_4
    :goto_3
    return-void
.end method

.method private static s(Ljava/util/ArrayList;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/common/DrmInitData$SchemeData;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    :goto_0
    if-ltz v0, :cond_2

    .line 9
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Landroidx/media3/common/DrmInitData$SchemeData;

    .line 15
    invoke-virtual {v1}, Landroidx/media3/common/DrmInitData$SchemeData;->c()Z

    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_1

    .line 21
    const/4 v2, 0x0

    .line 22
    :goto_1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 25
    move-result v3

    .line 26
    if-ge v2, v3, :cond_1

    .line 28
    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Landroidx/media3/common/DrmInitData$SchemeData;

    .line 34
    invoke-virtual {v3, v1}, Landroidx/media3/common/DrmInitData$SchemeData;->a(Landroidx/media3/common/DrmInitData$SchemeData;)Z

    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 40
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 43
    goto :goto_2

    .line 44
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    :goto_2
    add-int/lit8 v0, v0, -0x1

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return-void
.end method

.method private static t(JJ)J
    .locals 3

    .prologue
    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    cmp-long v2, p2, v0

    .line 8
    if-nez v2, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-wide p0, p2

    .line 12
    :goto_0
    const-wide p2, 0x7fffffffffffffffL

    .line 17
    cmp-long p2, p0, p2

    .line 19
    if-nez p2, :cond_1

    .line 21
    return-wide v0

    .line 22
    :cond_1
    return-wide p0
.end method

.method private static u(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/h1;->r(Ljava/lang/String;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-static {p1}, Landroidx/media3/common/h1;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-static {p0}, Landroidx/media3/common/h1;->w(Ljava/lang/String;)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-static {p1}, Landroidx/media3/common/h1;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_1
    invoke-static {p0}, Landroidx/media3/common/h1;->v(Ljava/lang/String;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_2

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    invoke-static {p0}, Landroidx/media3/common/h1;->t(Ljava/lang/String;)Z

    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_3

    .line 36
    :goto_0
    return-object p0

    .line 37
    :cond_3
    const-string v0, "application/mp4"

    .line 39
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    move-result p0

    .line 43
    if-eqz p0, :cond_5

    .line 45
    invoke-static {p1}, Landroidx/media3/common/h1;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 48
    move-result-object p0

    .line 49
    const-string p1, "text/vtt"

    .line 51
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    move-result p1

    .line 55
    if-eqz p1, :cond_4

    .line 57
    const-string p0, "application/x-mp4-vtt"

    .line 59
    :cond_4
    return-object p0

    .line 60
    :cond_5
    const/4 p0, 0x0

    .line 61
    return-object p0
.end method

.method protected static u0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, v0, p1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    move-result-object p0

    .line 6
    if-nez p0, :cond_0

    .line 8
    return-object p2

    .line 9
    :cond_0
    return-object p0
.end method

.method private v([Ljava/lang/String;)Z
    .locals 5

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    if-ge v2, v0, :cond_1

    .line 6
    aget-object v3, p1, v2

    .line 8
    const-string v4, "urn:dvb:dash:profile:dvb-dash:"

    .line 10
    invoke-virtual {v3, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_0

    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return v1
.end method

.method protected static v0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, ""

    .line 3
    :cond_0
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 6
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x4

    .line 11
    if-ne v1, v2, :cond_1

    .line 13
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getText()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    invoke-static {p0}, Landroidx/media3/exoplayer/dash/manifest/d;->w(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 21
    :goto_0
    invoke-static {p0, p1}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 27
    return-object v0
.end method

.method public static w(Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/util/d2;->e(Lorg/xmlpull/v1/XmlPullParser;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/4 v0, 0x1

    .line 9
    :cond_1
    :goto_0
    if-eqz v0, :cond_3

    .line 11
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 14
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x2

    .line 19
    if-ne v1, v2, :cond_2

    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_2
    invoke-interface {p0}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 27
    move-result v1

    .line 28
    const/4 v2, 0x3

    .line 29
    if-ne v1, v2, :cond_1

    .line 31
    add-int/lit8 v0, v0, -0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_3
    :goto_1
    return-void
.end method


# virtual methods
.method protected A(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "schemeIdUri"

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, v0, v1}, Landroidx/media3/exoplayer/dash/manifest/d;->u0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    const/4 v2, -0x1

    .line 12
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 15
    move-result v3

    .line 16
    sparse-switch v3, :sswitch_data_0

    .line 19
    :goto_0
    move v0, v2

    .line 20
    goto/16 :goto_1

    .line 22
    :sswitch_0
    const-string v3, "urn:dolby:dash:audio_channel_configuration:2011"

    .line 24
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    if-nez v0, :cond_0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v0, 0x7

    .line 32
    goto :goto_1

    .line 33
    :sswitch_1
    const-string v3, "tag:dts.com,2018:uhd:audio_channel_configuration"

    .line 35
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v0, 0x6

    .line 43
    goto :goto_1

    .line 44
    :sswitch_2
    const-string v3, "tag:dts.com,2014:dash:audio_channel_configuration:2012"

    .line 46
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_2

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const/4 v0, 0x5

    .line 54
    goto :goto_1

    .line 55
    :sswitch_3
    const-string v3, "urn:mpeg:mpegB:cicp:ChannelConfiguration"

    .line 57
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_3

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    const/4 v0, 0x4

    .line 65
    goto :goto_1

    .line 66
    :sswitch_4
    const-string v3, "tag:dolby.com,2014:dash:audio_channel_configuration:2011"

    .line 68
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 71
    move-result v0

    .line 72
    if-nez v0, :cond_4

    .line 74
    goto :goto_0

    .line 75
    :cond_4
    const/4 v0, 0x3

    .line 76
    goto :goto_1

    .line 77
    :sswitch_5
    const-string v3, "urn:mpeg:dash:23003:3:audio_channel_configuration:2011"

    .line 79
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    move-result v0

    .line 83
    if-nez v0, :cond_5

    .line 85
    goto :goto_0

    .line 86
    :cond_5
    const/4 v0, 0x2

    .line 87
    goto :goto_1

    .line 88
    :sswitch_6
    const-string v3, "tag:dolby.com,2015:dash:audio_channel_configuration:2015"

    .line 90
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    move-result v0

    .line 94
    if-nez v0, :cond_6

    .line 96
    goto :goto_0

    .line 97
    :cond_6
    const/4 v0, 0x1

    .line 98
    goto :goto_1

    .line 99
    :sswitch_7
    const-string v3, "urn:dts:dash:audio_channel_configuration:2012"

    .line 101
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_7

    .line 107
    goto :goto_0

    .line 108
    :cond_7
    const/4 v0, 0x0

    .line 109
    :goto_1
    packed-switch v0, :pswitch_data_0

    .line 112
    goto :goto_2

    .line 113
    :pswitch_0
    invoke-static {p1}, Landroidx/media3/exoplayer/dash/manifest/d;->O(Lorg/xmlpull/v1/XmlPullParser;)I

    .line 116
    move-result v2

    .line 117
    goto :goto_2

    .line 118
    :pswitch_1
    invoke-static {p1}, Landroidx/media3/exoplayer/dash/manifest/d;->c0(Lorg/xmlpull/v1/XmlPullParser;)I

    .line 121
    move-result v2

    .line 122
    goto :goto_2

    .line 123
    :pswitch_2
    invoke-static {p1}, Landroidx/media3/exoplayer/dash/manifest/d;->M(Lorg/xmlpull/v1/XmlPullParser;)I

    .line 126
    move-result v2

    .line 127
    goto :goto_2

    .line 128
    :pswitch_3
    const-string p2, "value"

    .line 130
    invoke-interface {p1, v1, p2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 133
    move-result-object p2

    .line 134
    if-nez p2, :cond_8

    .line 136
    goto :goto_2

    .line 137
    :cond_8
    invoke-static {p2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 140
    move-result v2

    .line 141
    goto :goto_2

    .line 142
    :pswitch_4
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/dash/manifest/d;->J(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)I

    .line 145
    move-result v2

    .line 146
    goto :goto_2

    .line 147
    :pswitch_5
    invoke-static {p1}, Landroidx/media3/exoplayer/dash/manifest/d;->N(Lorg/xmlpull/v1/XmlPullParser;)I

    .line 150
    move-result v2

    .line 151
    :cond_9
    :goto_2
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 154
    const-string p2, "AudioChannelConfiguration"

    .line 156
    invoke-static {p1, p2}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 159
    move-result p2

    .line 160
    if-eqz p2, :cond_9

    .line 162
    return v2

    .line 16
    :sswitch_data_0
    .sparse-switch
        -0x7ee09c90 -> :sswitch_7
        -0x7ad5b1c4 -> :sswitch_6
        -0x50a2db6e -> :sswitch_5
        -0x43d6a909 -> :sswitch_4
        -0x3aced4cf -> :sswitch_3
        -0x4b58cf3 -> :sswitch_2
        0x129b7989 -> :sswitch_1
        0x79657164 -> :sswitch_0
    .end sparse-switch

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_5
        :pswitch_0
        :pswitch_2
    .end packed-switch
.end method

.method protected B(Lorg/xmlpull/v1/XmlPullParser;J)J
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "availabilityTimeOffset"

    .line 4
    invoke-interface {p1, v0, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    move-result-object p1

    .line 8
    if-nez p1, :cond_0

    .line 10
    return-wide p2

    .line 11
    :cond_0
    const-string p2, "INF"

    .line 13
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_1

    .line 19
    const-wide p1, 0x7fffffffffffffffL

    .line 24
    return-wide p1

    .line 25
    :cond_1
    invoke-static {p1}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 28
    move-result p1

    .line 29
    const p2, 0x49742400    # 1000000.0f

    .line 32
    mul-float/2addr p1, p2

    .line 33
    float-to-long p1, p1

    .line 34
    return-wide p1
.end method

.method protected C(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/List;Z)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/xmlpull/v1/XmlPullParser;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/b;",
            ">;Z)",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/b;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "dvb:priority"

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {p1, v1, v0}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    if-eqz p3, :cond_1

    .line 18
    move v0, v2

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const/high16 v0, -0x80000000

    .line 22
    :goto_0
    const-string v3, "dvb:weight"

    .line 24
    invoke-interface {p1, v1, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object v3

    .line 28
    if-eqz v3, :cond_2

    .line 30
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 33
    move-result v2

    .line 34
    :cond_2
    const-string v3, "serviceLocation"

    .line 36
    invoke-interface {p1, v1, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 39
    move-result-object v1

    .line 40
    const-string v3, "BaseURL"

    .line 42
    invoke-static {p1, v3}, Landroidx/media3/exoplayer/dash/manifest/d;->v0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1}, Landroidx/media3/common/util/i1;->c(Ljava/lang/String;)Z

    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_4

    .line 52
    if-nez v1, :cond_3

    .line 54
    move-object v1, p1

    .line 55
    :cond_3
    new-instance p2, Landroidx/media3/exoplayer/dash/manifest/b;

    .line 57
    invoke-direct {p2, p1, v1, v0, v2}, Landroidx/media3/exoplayer/dash/manifest/b;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    .line 60
    filled-new-array {p2}, [Landroidx/media3/exoplayer/dash/manifest/b;

    .line 63
    move-result-object p1

    .line 64
    invoke-static {p1}, Lcom/google/common/collect/w7;->t([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 67
    move-result-object p1

    .line 68
    return-object p1

    .line 69
    :cond_4
    new-instance v3, Ljava/util/ArrayList;

    .line 71
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 74
    const/4 v4, 0x0

    .line 75
    :goto_1
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 78
    move-result v5

    .line 79
    if-ge v4, v5, :cond_7

    .line 81
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    move-result-object v5

    .line 85
    check-cast v5, Landroidx/media3/exoplayer/dash/manifest/b;

    .line 87
    iget-object v6, v5, Landroidx/media3/exoplayer/dash/manifest/b;->a:Ljava/lang/String;

    .line 89
    invoke-static {v6, p1}, Landroidx/media3/common/util/i1;->f(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 92
    move-result-object v6

    .line 93
    if-nez v1, :cond_5

    .line 95
    move-object v7, v6

    .line 96
    goto :goto_2

    .line 97
    :cond_5
    move-object v7, v1

    .line 98
    :goto_2
    if-eqz p3, :cond_6

    .line 100
    iget v0, v5, Landroidx/media3/exoplayer/dash/manifest/b;->c:I

    .line 102
    iget v2, v5, Landroidx/media3/exoplayer/dash/manifest/b;->d:I

    .line 104
    iget-object v7, v5, Landroidx/media3/exoplayer/dash/manifest/b;->b:Ljava/lang/String;

    .line 106
    :cond_6
    new-instance v5, Landroidx/media3/exoplayer/dash/manifest/b;

    .line 108
    invoke-direct {v5, v6, v7, v0, v2}, Landroidx/media3/exoplayer/dash/manifest/b;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    .line 111
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 114
    add-int/lit8 v4, v4, 0x1

    .line 116
    goto :goto_1

    .line 117
    :cond_7
    return-object v3
.end method

.method protected F(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/Pair;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/xmlpull/v1/XmlPullParser;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/String;",
            "Landroidx/media3/common/DrmInitData$SchemeData;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "schemeIdUri"

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-interface {p1, v2, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    const-string v3, "MpdParser"

    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz v1, :cond_6

    .line 14
    invoke-static {v1}, Lcom/google/common/base/c;->g(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    const/4 v5, -0x1

    .line 22
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 25
    move-result v6

    .line 26
    sparse-switch v6, :sswitch_data_0

    .line 29
    goto :goto_0

    .line 30
    :sswitch_0
    const-string v6, "urn:mpeg:dash:mp4protection:2011"

    .line 32
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 v5, 0x3

    .line 40
    goto :goto_0

    .line 41
    :sswitch_1
    const-string v6, "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed"

    .line 43
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 46
    move-result v1

    .line 47
    if-nez v1, :cond_1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const/4 v5, 0x2

    .line 51
    goto :goto_0

    .line 52
    :sswitch_2
    const-string v6, "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95"

    .line 54
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_2

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    move v5, v0

    .line 62
    goto :goto_0

    .line 63
    :sswitch_3
    const-string v6, "urn:uuid:e2719d58-a985-b3c9-781a-b030af78d30e"

    .line 65
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    move-result v1

    .line 69
    if-nez v1, :cond_3

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    move v5, v4

    .line 73
    :goto_0
    packed-switch v5, :pswitch_data_0

    .line 76
    goto :goto_5

    .line 77
    :pswitch_0
    const-string v1, "value"

    .line 79
    invoke-interface {p1, v2, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 82
    move-result-object v1

    .line 83
    const-string v5, "default_KID"

    .line 85
    invoke-static {p1, v5}, Landroidx/media3/common/util/d2;->b(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 88
    move-result-object v5

    .line 89
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 92
    move-result v6

    .line 93
    if-nez v6, :cond_5

    .line 95
    const-string v6, "00000000-0000-0000-0000-000000000000"

    .line 97
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    move-result v6

    .line 101
    if-nez v6, :cond_5

    .line 103
    const-string v6, "\\s+"

    .line 105
    invoke-virtual {v5, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 108
    move-result-object v5

    .line 109
    array-length v6, v5

    .line 110
    new-array v6, v6, [Ljava/util/UUID;

    .line 112
    move v7, v4

    .line 113
    :goto_1
    array-length v8, v5

    .line 114
    if-ge v7, v8, :cond_4

    .line 116
    aget-object v8, v5, v7

    .line 118
    invoke-static {v8}, Ljava/util/UUID;->fromString(Ljava/lang/String;)Ljava/util/UUID;

    .line 121
    move-result-object v8

    .line 122
    aput-object v8, v6, v7

    .line 124
    add-int/2addr v7, v0

    .line 125
    goto :goto_1

    .line 126
    :cond_4
    sget-object v0, Landroidx/media3/common/z;->t2:Ljava/util/UUID;

    .line 128
    invoke-static {v0, v6, v2}, Landroidx/media3/extractor/mp4/u;->b(Ljava/util/UUID;[Ljava/util/UUID;[B)[B

    .line 131
    move-result-object v5

    .line 132
    move-object v6, v2

    .line 133
    goto :goto_6

    .line 134
    :cond_5
    const-string v0, "Ignoring <ContentProtection> with schemeIdUri=\"urn:mpeg:dash:mp4protection:2011\" (ClearKey) due to missing required default_KID attribute."

    .line 136
    invoke-static {v3, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 139
    move-object v0, v2

    .line 140
    move-object v5, v0

    .line 141
    :goto_2
    move-object v6, v5

    .line 142
    goto :goto_6

    .line 143
    :pswitch_1
    sget-object v0, Landroidx/media3/common/z;->v2:Ljava/util/UUID;

    .line 145
    :goto_3
    move-object v1, v2

    .line 146
    :goto_4
    move-object v5, v1

    .line 147
    goto :goto_2

    .line 148
    :pswitch_2
    sget-object v0, Landroidx/media3/common/z;->w2:Ljava/util/UUID;

    .line 150
    goto :goto_3

    .line 151
    :pswitch_3
    sget-object v0, Landroidx/media3/common/z;->u2:Ljava/util/UUID;

    .line 153
    goto :goto_3

    .line 154
    :cond_6
    :goto_5
    move-object v0, v2

    .line 155
    move-object v1, v0

    .line 156
    goto :goto_4

    .line 157
    :cond_7
    :goto_6
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 160
    const-string v7, "clearkey:Laurl"

    .line 162
    invoke-static {p1, v7}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 165
    move-result v7

    .line 166
    const/4 v8, 0x4

    .line 167
    if-nez v7, :cond_8

    .line 169
    const-string v7, "dashif:Laurl"

    .line 171
    invoke-static {p1, v7}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 174
    move-result v7

    .line 175
    if-eqz v7, :cond_9

    .line 177
    :cond_8
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 180
    move-result v7

    .line 181
    if-ne v7, v8, :cond_9

    .line 183
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getText()Ljava/lang/String;

    .line 186
    move-result-object v6

    .line 187
    goto :goto_7

    .line 188
    :cond_9
    const-string v7, "ms:laurl"

    .line 190
    invoke-static {p1, v7}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 193
    move-result v7

    .line 194
    if-eqz v7, :cond_a

    .line 196
    const-string v6, "licenseUrl"

    .line 198
    invoke-interface {p1, v2, v6}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 201
    move-result-object v6

    .line 202
    goto :goto_7

    .line 203
    :cond_a
    if-nez v5, :cond_c

    .line 205
    const-string v7, "pssh"

    .line 207
    invoke-static {p1, v7}, Landroidx/media3/common/util/d2;->g(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 210
    move-result v7

    .line 211
    if-eqz v7, :cond_c

    .line 213
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 216
    move-result v7

    .line 217
    if-ne v7, v8, :cond_c

    .line 219
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getText()Ljava/lang/String;

    .line 222
    move-result-object v0

    .line 223
    invoke-static {v0, v4}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 226
    move-result-object v0

    .line 227
    invoke-static {v0}, Landroidx/media3/extractor/mp4/u;->f([B)Ljava/util/UUID;

    .line 230
    move-result-object v5

    .line 231
    if-nez v5, :cond_b

    .line 233
    const-string v0, "Skipping malformed cenc:pssh data"

    .line 235
    invoke-static {v3, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 238
    move-object v0, v5

    .line 239
    move-object v5, v2

    .line 240
    goto :goto_7

    .line 241
    :cond_b
    move-object v10, v5

    .line 242
    move-object v5, v0

    .line 243
    move-object v0, v10

    .line 244
    goto :goto_7

    .line 245
    :cond_c
    if-nez v5, :cond_d

    .line 247
    sget-object v7, Landroidx/media3/common/z;->w2:Ljava/util/UUID;

    .line 249
    invoke-virtual {v7, v0}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    .line 252
    move-result v9

    .line 253
    if-eqz v9, :cond_d

    .line 255
    const-string v9, "mspr:pro"

    .line 257
    invoke-static {p1, v9}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 260
    move-result v9

    .line 261
    if-eqz v9, :cond_d

    .line 263
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 266
    move-result v9

    .line 267
    if-ne v9, v8, :cond_d

    .line 269
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getText()Ljava/lang/String;

    .line 272
    move-result-object v5

    .line 273
    invoke-static {v5, v4}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 276
    move-result-object v5

    .line 277
    invoke-static {v7, v2, v5}, Landroidx/media3/extractor/mp4/u;->b(Ljava/util/UUID;[Ljava/util/UUID;[B)[B

    .line 280
    move-result-object v5

    .line 281
    goto :goto_7

    .line 282
    :cond_d
    invoke-static {p1}, Landroidx/media3/exoplayer/dash/manifest/d;->w(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 285
    :goto_7
    const-string v7, "ContentProtection"

    .line 287
    invoke-static {p1, v7}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 290
    move-result v7

    .line 291
    if-eqz v7, :cond_7

    .line 293
    if-eqz v0, :cond_e

    .line 295
    new-instance v2, Landroidx/media3/common/DrmInitData$SchemeData;

    .line 297
    const-string p1, "video/mp4"

    .line 299
    invoke-direct {v2, v0, v6, p1, v5}, Landroidx/media3/common/DrmInitData$SchemeData;-><init>(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;[B)V

    .line 302
    :cond_e
    invoke-static {v1, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 305
    move-result-object p1

    .line 306
    return-object p1

    .line 26
    :sswitch_data_0
    .sparse-switch
        -0x7610741f -> :sswitch_3
        0x1d2c5beb -> :sswitch_2
        0x2d06c692 -> :sswitch_1
        0x6c0c9d2a -> :sswitch_0
    .end sparse-switch

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected G(Lorg/xmlpull/v1/XmlPullParser;)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "contentType"

    .line 4
    invoke-interface {p1, v0, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    move-result-object p1

    .line 8
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 11
    move-result v0

    .line 12
    const/4 v1, -0x1

    .line 13
    if-eqz v0, :cond_0

    .line 15
    return v1

    .line 16
    :cond_0
    const-string v0, "audio"

    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_1
    const-string v0, "video"

    .line 28
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 34
    const/4 p1, 0x2

    .line 35
    return p1

    .line 36
    :cond_2
    const-string v0, "text"

    .line 38
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_3

    .line 44
    const/4 p1, 0x3

    .line 45
    return p1

    .line 46
    :cond_3
    const-string v0, "image"

    .line 48
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    move-result p1

    .line 52
    if-eqz p1, :cond_4

    .line 54
    const/4 p1, 0x4

    .line 55
    return p1

    .line 56
    :cond_4
    return v1
.end method

.method protected R(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;JJLjava/io/ByteArrayOutputStream;)Landroid/util/Pair;
    .locals 18
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/xmlpull/v1/XmlPullParser;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "JJ",
            "Ljava/io/ByteArrayOutputStream;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Long;",
            "Landroidx/media3/extractor/metadata/emsg/a;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    const-string v1, "id"

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    invoke-static {v0, v1, v2, v3}, Landroidx/media3/exoplayer/dash/manifest/d;->a0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;J)J

    .line 10
    move-result-wide v7

    .line 11
    const-string v1, "duration"

    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-interface {v0, v4, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object v1

    .line 18
    if-nez v1, :cond_0

    .line 20
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 25
    :goto_0
    move-wide v9, v5

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 30
    move-result-wide v5

    .line 31
    goto :goto_0

    .line 32
    :goto_1
    const-string v1, "presentationTime"

    .line 34
    invoke-interface {v0, v4, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    move-result-object v1

    .line 38
    if-nez v1, :cond_1

    .line 40
    goto :goto_2

    .line 41
    :cond_1
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 44
    move-result-wide v2

    .line 45
    :goto_2
    const-wide/16 v11, 0x3e8

    .line 47
    move-wide/from16 v13, p4

    .line 49
    invoke-static/range {v9 .. v14}, Landroidx/media3/common/util/r1;->l2(JJJ)J

    .line 52
    move-result-wide v9

    .line 53
    sub-long v11, v2, p6

    .line 55
    sget-object v17, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 57
    const-wide/32 v13, 0xf4240

    .line 60
    move-wide/from16 v15, p4

    .line 62
    invoke-static/range {v11 .. v17}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 65
    move-result-wide v1

    .line 66
    const-string v3, "messageData"

    .line 68
    invoke-interface {v0, v4, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    move-result-object v3

    .line 72
    if-nez v3, :cond_2

    .line 74
    move-object/from16 v3, p0

    .line 76
    move-object/from16 v5, p8

    .line 78
    goto :goto_3

    .line 79
    :cond_2
    move-object v4, v3

    .line 80
    move-object/from16 v5, p8

    .line 82
    move-object/from16 v3, p0

    .line 84
    :goto_3
    invoke-virtual {v3, v0, v5}, Landroidx/media3/exoplayer/dash/manifest/d;->S(Lorg/xmlpull/v1/XmlPullParser;Ljava/io/ByteArrayOutputStream;)[B

    .line 87
    move-result-object v0

    .line 88
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 91
    move-result-object v1

    .line 92
    if-nez v4, :cond_3

    .line 94
    :goto_4
    move-object/from16 v5, p2

    .line 96
    move-object/from16 v6, p3

    .line 98
    move-object v11, v0

    .line 99
    move-object v4, v3

    .line 100
    goto :goto_5

    .line 101
    :cond_3
    sget-object v0, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 103
    invoke-virtual {v4, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 106
    move-result-object v0

    .line 107
    goto :goto_4

    .line 108
    :goto_5
    invoke-virtual/range {v4 .. v11}, Landroidx/media3/exoplayer/dash/manifest/d;->d(Ljava/lang/String;Ljava/lang/String;JJ[B)Landroidx/media3/extractor/metadata/emsg/a;

    .line 111
    move-result-object v0

    .line 112
    invoke-static {v1, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 115
    move-result-object v0

    .line 116
    return-object v0
.end method

.method protected S(Lorg/xmlpull/v1/XmlPullParser;Ljava/io/ByteArrayOutputStream;)[B
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2}, Ljava/io/ByteArrayOutputStream;->reset()V

    .line 4
    invoke-static {}, Landroid/util/Xml;->newSerializer()Lorg/xmlpull/v1/XmlSerializer;

    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 10
    invoke-virtual {v1}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v0, p2, v1}, Lorg/xmlpull/v1/XmlSerializer;->setOutput(Ljava/io/OutputStream;Ljava/lang/String;)V

    .line 17
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->nextToken()I

    .line 20
    :goto_0
    const-string v1, "Event"

    .line 22
    invoke-static {p1, v1}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_1

    .line 28
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 31
    move-result v1

    .line 32
    packed-switch v1, :pswitch_data_0

    .line 35
    goto/16 :goto_2

    .line 37
    :pswitch_0
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getText()Ljava/lang/String;

    .line 40
    move-result-object v1

    .line 41
    invoke-interface {v0, v1}, Lorg/xmlpull/v1/XmlSerializer;->docdecl(Ljava/lang/String;)V

    .line 44
    goto/16 :goto_2

    .line 46
    :pswitch_1
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getText()Ljava/lang/String;

    .line 49
    move-result-object v1

    .line 50
    invoke-interface {v0, v1}, Lorg/xmlpull/v1/XmlSerializer;->comment(Ljava/lang/String;)V

    .line 53
    goto :goto_2

    .line 54
    :pswitch_2
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getText()Ljava/lang/String;

    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v0, v1}, Lorg/xmlpull/v1/XmlSerializer;->processingInstruction(Ljava/lang/String;)V

    .line 61
    goto :goto_2

    .line 62
    :pswitch_3
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getText()Ljava/lang/String;

    .line 65
    move-result-object v1

    .line 66
    invoke-interface {v0, v1}, Lorg/xmlpull/v1/XmlSerializer;->ignorableWhitespace(Ljava/lang/String;)V

    .line 69
    goto :goto_2

    .line 70
    :pswitch_4
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getText()Ljava/lang/String;

    .line 73
    move-result-object v1

    .line 74
    invoke-interface {v0, v1}, Lorg/xmlpull/v1/XmlSerializer;->entityRef(Ljava/lang/String;)V

    .line 77
    goto :goto_2

    .line 78
    :pswitch_5
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getText()Ljava/lang/String;

    .line 81
    move-result-object v1

    .line 82
    invoke-interface {v0, v1}, Lorg/xmlpull/v1/XmlSerializer;->cdsect(Ljava/lang/String;)V

    .line 85
    goto :goto_2

    .line 86
    :pswitch_6
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getText()Ljava/lang/String;

    .line 89
    move-result-object v1

    .line 90
    invoke-interface {v0, v1}, Lorg/xmlpull/v1/XmlSerializer;->text(Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 93
    goto :goto_2

    .line 94
    :pswitch_7
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getNamespace()Ljava/lang/String;

    .line 97
    move-result-object v1

    .line 98
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 101
    move-result-object v2

    .line 102
    invoke-interface {v0, v1, v2}, Lorg/xmlpull/v1/XmlSerializer;->endTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 105
    goto :goto_2

    .line 106
    :pswitch_8
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getNamespace()Ljava/lang/String;

    .line 109
    move-result-object v1

    .line 110
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 113
    move-result-object v2

    .line 114
    invoke-interface {v0, v1, v2}, Lorg/xmlpull/v1/XmlSerializer;->startTag(Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 117
    const/4 v1, 0x0

    .line 118
    :goto_1
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeCount()I

    .line 121
    move-result v2

    .line 122
    if-ge v1, v2, :cond_0

    .line 124
    invoke-interface {p1, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeNamespace(I)Ljava/lang/String;

    .line 127
    move-result-object v2

    .line 128
    invoke-interface {p1, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeName(I)Ljava/lang/String;

    .line 131
    move-result-object v3

    .line 132
    invoke-interface {p1, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(I)Ljava/lang/String;

    .line 135
    move-result-object v4

    .line 136
    invoke-interface {v0, v2, v3, v4}, Lorg/xmlpull/v1/XmlSerializer;->attribute(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lorg/xmlpull/v1/XmlSerializer;

    .line 139
    add-int/lit8 v1, v1, 0x1

    .line 141
    goto :goto_1

    .line 142
    :pswitch_9
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlSerializer;->endDocument()V

    .line 145
    goto :goto_2

    .line 146
    :pswitch_a
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 148
    const/4 v2, 0x0

    .line 149
    invoke-interface {v0, v2, v1}, Lorg/xmlpull/v1/XmlSerializer;->startDocument(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 152
    :cond_0
    :goto_2
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->nextToken()I

    .line 155
    goto/16 :goto_0

    .line 157
    :cond_1
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlSerializer;->flush()V

    .line 160
    invoke-virtual {p2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 163
    move-result-object p1

    .line 164
    return-object p1

    .line 32
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected T(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/f;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "schemeIdUri"

    .line 3
    const-string v1, ""

    .line 5
    invoke-static {p1, v0, v1}, Landroidx/media3/exoplayer/dash/manifest/d;->u0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object v3

    .line 9
    const-string v0, "value"

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-interface {p1, v2, v0}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    move-object v4, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object v4, v0

    .line 21
    :goto_0
    const-string v0, "timescale"

    .line 23
    invoke-interface {p1, v2, v0}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_1

    .line 29
    const-wide/16 v0, 0x1

    .line 31
    :goto_1
    move-wide v5, v0

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 36
    move-result-wide v0

    .line 37
    goto :goto_1

    .line 38
    :goto_2
    const-string v0, "presentationTimeOffset"

    .line 40
    invoke-interface {p1, v2, v0}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    move-result-object v0

    .line 44
    if-nez v0, :cond_2

    .line 46
    const-wide/16 v0, 0x0

    .line 48
    :goto_3
    move-wide v8, v0

    .line 49
    goto :goto_4

    .line 50
    :cond_2
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 53
    move-result-wide v0

    .line 54
    goto :goto_3

    .line 55
    :goto_4
    new-instance v0, Ljava/util/ArrayList;

    .line 57
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 60
    new-instance v10, Ljava/io/ByteArrayOutputStream;

    .line 62
    const/16 v1, 0x200

    .line 64
    invoke-direct {v10, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 67
    :goto_5
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 70
    const-string v1, "Event"

    .line 72
    invoke-static {p1, v1}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_3

    .line 78
    move-object v2, p0

    .line 79
    move-wide v6, v5

    .line 80
    move-object v5, v4

    .line 81
    move-object v4, v3

    .line 82
    move-object v3, p1

    .line 83
    invoke-virtual/range {v2 .. v10}, Landroidx/media3/exoplayer/dash/manifest/d;->R(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;JJLjava/io/ByteArrayOutputStream;)Landroid/util/Pair;

    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 90
    goto :goto_6

    .line 91
    :cond_3
    move-wide v6, v5

    .line 92
    move-object v5, v4

    .line 93
    move-object v4, v3

    .line 94
    move-object v3, p1

    .line 95
    invoke-static {v3}, Landroidx/media3/exoplayer/dash/manifest/d;->w(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 98
    :goto_6
    const-string p1, "EventStream"

    .line 100
    invoke-static {v3, p1}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 103
    move-result p1

    .line 104
    if-eqz p1, :cond_5

    .line 106
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 109
    move-result p1

    .line 110
    new-array p1, p1, [J

    .line 112
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 115
    move-result v1

    .line 116
    new-array v8, v1, [Landroidx/media3/extractor/metadata/emsg/a;

    .line 118
    const/4 v1, 0x0

    .line 119
    :goto_7
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 122
    move-result v2

    .line 123
    if-ge v1, v2, :cond_4

    .line 125
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 128
    move-result-object v2

    .line 129
    check-cast v2, Landroid/util/Pair;

    .line 131
    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 133
    check-cast v3, Ljava/lang/Long;

    .line 135
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 138
    move-result-wide v9

    .line 139
    aput-wide v9, p1, v1

    .line 141
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 143
    check-cast v2, Landroidx/media3/extractor/metadata/emsg/a;

    .line 145
    aput-object v2, v8, v1

    .line 147
    add-int/lit8 v1, v1, 0x1

    .line 149
    goto :goto_7

    .line 150
    :cond_4
    move-object v2, p0

    .line 151
    move-object v3, v4

    .line 152
    move-object v4, v5

    .line 153
    move-wide v5, v6

    .line 154
    move-object v7, p1

    .line 155
    invoke-virtual/range {v2 .. v8}, Landroidx/media3/exoplayer/dash/manifest/d;->e(Ljava/lang/String;Ljava/lang/String;J[J[Landroidx/media3/extractor/metadata/emsg/a;)Landroidx/media3/exoplayer/dash/manifest/f;

    .line 158
    move-result-object p1

    .line 159
    return-object p1

    .line 160
    :cond_5
    move-object p1, v3

    .line 161
    move-object v3, v4

    .line 162
    move-object v4, v5

    .line 163
    move-wide v5, v6

    .line 164
    goto :goto_5
.end method

.method protected W(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/i;
    .locals 2

    .prologue
    .line 1
    const-string v0, "sourceURL"

    .line 3
    const-string v1, "range"

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Landroidx/media3/exoplayer/dash/manifest/d;->g0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method protected Y(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/common/y0;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "lang"

    .line 4
    invoke-interface {p1, v0, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    move-result-object v0

    .line 8
    const-string v1, "Label"

    .line 10
    invoke-static {p1, v1}, Landroidx/media3/exoplayer/dash/manifest/d;->v0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    new-instance v1, Landroidx/media3/common/y0;

    .line 16
    invoke-direct {v1, v0, p1}, Landroidx/media3/common/y0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    return-object v1
.end method

.method public bridge synthetic a(Landroid/net/Uri;Ljava/io/InputStream;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/dash/manifest/d;->x(Landroid/net/Uri;Ljava/io/InputStream;)Landroidx/media3/exoplayer/dash/manifest/c;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method protected b0(Lorg/xmlpull/v1/XmlPullParser;Landroid/net/Uri;)Landroidx/media3/exoplayer/dash/manifest/c;
    .locals 39
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const/4 v2, 0x0

    .line 6
    new-array v3, v2, [Ljava/lang/String;

    .line 8
    const-string v4, "profiles"

    .line 10
    invoke-virtual {v0, v1, v4, v3}, Landroidx/media3/exoplayer/dash/manifest/d;->e0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;[Ljava/lang/String;)[Ljava/lang/String;

    .line 13
    move-result-object v3

    .line 14
    invoke-direct {v0, v3}, Landroidx/media3/exoplayer/dash/manifest/d;->v([Ljava/lang/String;)Z

    .line 17
    move-result v11

    .line 18
    const/4 v12, 0x0

    .line 19
    const-string v3, "availabilityStartTime"

    .line 21
    invoke-interface {v1, v12, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object v3

    .line 25
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    if-nez v3, :cond_0

    .line 32
    move-wide v7, v13

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {v3}, Landroidx/media3/common/util/r1;->W1(Ljava/lang/String;)J

    .line 37
    move-result-wide v3

    .line 38
    move-wide v7, v3

    .line 39
    :goto_0
    const-string v3, "mediaPresentationDuration"

    .line 41
    invoke-interface {v1, v12, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 44
    move-result-object v3

    .line 45
    if-nez v3, :cond_1

    .line 47
    move-wide v15, v13

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-static {v3}, Landroidx/media3/common/util/r1;->X1(Ljava/lang/String;)J

    .line 52
    move-result-wide v3

    .line 53
    move-wide v15, v3

    .line 54
    :goto_1
    const-string v3, "minBufferTime"

    .line 56
    invoke-interface {v1, v12, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 59
    move-result-object v3

    .line 60
    if-nez v3, :cond_2

    .line 62
    move-wide/from16 v17, v13

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    invoke-static {v3}, Landroidx/media3/common/util/r1;->X1(Ljava/lang/String;)J

    .line 68
    move-result-wide v3

    .line 69
    move-wide/from16 v17, v3

    .line 71
    :goto_2
    const-string v3, "type"

    .line 73
    invoke-interface {v1, v12, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 76
    move-result-object v3

    .line 77
    const-string v4, "dynamic"

    .line 79
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    move-result v19

    .line 83
    if-eqz v19, :cond_4

    .line 85
    const-string v3, "minimumUpdatePeriod"

    .line 87
    invoke-interface {v1, v12, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 90
    move-result-object v3

    .line 91
    if-nez v3, :cond_3

    .line 93
    move-wide v3, v13

    .line 94
    goto :goto_3

    .line 95
    :cond_3
    invoke-static {v3}, Landroidx/media3/common/util/r1;->X1(Ljava/lang/String;)J

    .line 98
    move-result-wide v3

    .line 99
    :goto_3
    move-wide/from16 v20, v3

    .line 101
    goto :goto_4

    .line 102
    :cond_4
    move-wide/from16 v20, v13

    .line 104
    :goto_4
    if-eqz v19, :cond_6

    .line 106
    const-string v3, "timeShiftBufferDepth"

    .line 108
    invoke-interface {v1, v12, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 111
    move-result-object v3

    .line 112
    if-nez v3, :cond_5

    .line 114
    move-wide v3, v13

    .line 115
    goto :goto_5

    .line 116
    :cond_5
    invoke-static {v3}, Landroidx/media3/common/util/r1;->X1(Ljava/lang/String;)J

    .line 119
    move-result-wide v3

    .line 120
    :goto_5
    move-wide v9, v3

    .line 121
    goto :goto_6

    .line 122
    :cond_6
    move-wide v9, v13

    .line 123
    :goto_6
    if-eqz v19, :cond_8

    .line 125
    const-string v3, "suggestedPresentationDelay"

    .line 127
    invoke-interface {v1, v12, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 130
    move-result-object v3

    .line 131
    if-nez v3, :cond_7

    .line 133
    move-wide v3, v13

    .line 134
    goto :goto_7

    .line 135
    :cond_7
    invoke-static {v3}, Landroidx/media3/common/util/r1;->X1(Ljava/lang/String;)J

    .line 138
    move-result-wide v3

    .line 139
    :goto_7
    move-wide/from16 v22, v13

    .line 141
    move-wide v13, v3

    .line 142
    goto :goto_8

    .line 143
    :cond_8
    move-wide/from16 v22, v13

    .line 145
    :goto_8
    const-string v3, "publishTime"

    .line 147
    invoke-interface {v1, v12, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 150
    move-result-object v3

    .line 151
    if-nez v3, :cond_9

    .line 153
    move-wide/from16 v24, v22

    .line 155
    goto :goto_9

    .line 156
    :cond_9
    invoke-static {v3}, Landroidx/media3/common/util/r1;->W1(Ljava/lang/String;)J

    .line 159
    move-result-wide v3

    .line 160
    move-wide/from16 v24, v3

    .line 162
    :goto_9
    if-eqz v19, :cond_a

    .line 164
    const-wide/16 v5, 0x0

    .line 166
    goto :goto_a

    .line 167
    :cond_a
    move-wide/from16 v5, v22

    .line 169
    :goto_a
    new-instance v2, Landroidx/media3/exoplayer/dash/manifest/b;

    .line 171
    invoke-virtual/range {p2 .. p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 174
    move-result-object v3

    .line 175
    invoke-virtual/range {p2 .. p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 178
    move-result-object v4

    .line 179
    const/4 v12, 0x1

    .line 180
    if-eqz v11, :cond_b

    .line 182
    move-wide/from16 v31, v5

    .line 184
    move v5, v12

    .line 185
    goto :goto_b

    .line 186
    :cond_b
    const/high16 v30, -0x80000000

    .line 188
    move-wide/from16 v31, v5

    .line 190
    move/from16 v5, v30

    .line 192
    :goto_b
    invoke-direct {v2, v3, v4, v5, v12}, Landroidx/media3/exoplayer/dash/manifest/b;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    .line 195
    filled-new-array {v2}, [Landroidx/media3/exoplayer/dash/manifest/b;

    .line 198
    move-result-object v2

    .line 199
    invoke-static {v2}, Lcom/google/common/collect/w7;->t([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 202
    move-result-object v2

    .line 203
    new-instance v3, Ljava/util/ArrayList;

    .line 205
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 208
    new-instance v4, Ljava/util/ArrayList;

    .line 210
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 213
    if-eqz v19, :cond_c

    .line 215
    move-wide/from16 v27, v22

    .line 217
    goto :goto_c

    .line 218
    :cond_c
    const-wide/16 v27, 0x0

    .line 220
    :goto_c
    move-wide/from16 v5, v31

    .line 222
    const/16 v26, 0x0

    .line 224
    const/16 v32, 0x0

    .line 226
    const/16 v33, 0x0

    .line 228
    const/16 v34, 0x0

    .line 230
    move-wide/from16 v30, v27

    .line 232
    const/16 v27, 0x0

    .line 234
    const/16 v28, 0x0

    .line 236
    :goto_d
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 239
    const-string v12, "BaseURL"

    .line 241
    invoke-static {v1, v12}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 244
    move-result v12

    .line 245
    if-eqz v12, :cond_e

    .line 247
    if-nez v26, :cond_d

    .line 249
    invoke-virtual {v0, v1, v5, v6}, Landroidx/media3/exoplayer/dash/manifest/d;->B(Lorg/xmlpull/v1/XmlPullParser;J)J

    .line 252
    move-result-wide v5

    .line 253
    const/16 v26, 0x1

    .line 255
    :cond_d
    invoke-virtual {v0, v1, v2, v11}, Landroidx/media3/exoplayer/dash/manifest/d;->C(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/List;Z)Ljava/util/List;

    .line 258
    move-result-object v12

    .line 259
    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 262
    :goto_e
    move-object v12, v2

    .line 263
    move-object/from16 v37, v4

    .line 265
    move-object v4, v3

    .line 266
    move-wide/from16 v2, v30

    .line 268
    move-object/from16 v31, v37

    .line 270
    goto/16 :goto_13

    .line 272
    :cond_e
    const-string v12, "ProgramInformation"

    .line 274
    invoke-static {v1, v12}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 277
    move-result v12

    .line 278
    if-eqz v12, :cond_f

    .line 280
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->f0(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/h;

    .line 283
    move-result-object v28

    .line 284
    goto :goto_e

    .line 285
    :cond_f
    const-string v12, "UTCTiming"

    .line 287
    invoke-static {v1, v12}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 290
    move-result v12

    .line 291
    if-eqz v12, :cond_10

    .line 293
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->z0(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/o;

    .line 296
    move-result-object v32

    .line 297
    goto :goto_e

    .line 298
    :cond_10
    const-string v12, "Location"

    .line 300
    invoke-static {v1, v12}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 303
    move-result v12

    .line 304
    if-eqz v12, :cond_11

    .line 306
    invoke-virtual/range {p2 .. p2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 309
    move-result-object v12

    .line 310
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->nextText()Ljava/lang/String;

    .line 313
    move-result-object v0

    .line 314
    invoke-static {v12, v0}, Landroidx/media3/common/util/i1;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 317
    move-result-object v33

    .line 318
    goto :goto_e

    .line 319
    :cond_11
    const-string v0, "ServiceDescription"

    .line 321
    invoke-static {v1, v0}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 324
    move-result v0

    .line 325
    if-eqz v0, :cond_12

    .line 327
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->t0(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/l;

    .line 330
    move-result-object v34

    .line 331
    goto :goto_e

    .line 332
    :cond_12
    const-string v0, "Period"

    .line 334
    invoke-static {v1, v0}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 337
    move-result v0

    .line 338
    if-eqz v0, :cond_17

    .line 340
    if-nez v27, :cond_17

    .line 342
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 345
    move-result v0

    .line 346
    move-object v12, v2

    .line 347
    if-nez v0, :cond_13

    .line 349
    move-object v2, v4

    .line 350
    move-wide/from16 v37, v30

    .line 352
    move-object/from16 v31, v2

    .line 354
    :goto_f
    move-object/from16 v0, p0

    .line 356
    move-object/from16 v30, v3

    .line 358
    move-wide/from16 v3, v37

    .line 360
    goto :goto_10

    .line 361
    :cond_13
    move-wide/from16 v37, v30

    .line 363
    move-object/from16 v31, v4

    .line 365
    goto :goto_f

    .line 366
    :goto_10
    invoke-virtual/range {v0 .. v11}, Landroidx/media3/exoplayer/dash/manifest/d;->d0(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/List;JJJJZ)Landroid/util/Pair;

    .line 369
    move-result-object v2

    .line 370
    iget-object v0, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 372
    check-cast v0, Landroidx/media3/exoplayer/dash/manifest/g;

    .line 374
    move-wide/from16 v35, v3

    .line 376
    iget-wide v3, v0, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 378
    cmp-long v3, v3, v22

    .line 380
    if-nez v3, :cond_15

    .line 382
    if-eqz v19, :cond_14

    .line 384
    move-object/from16 v4, v30

    .line 386
    move-wide/from16 v2, v35

    .line 388
    const/16 v27, 0x1

    .line 390
    goto :goto_13

    .line 391
    :cond_14
    new-instance v0, Ljava/lang/StringBuilder;

    .line 393
    const-string v1, "Unable to determine start of period "

    .line 395
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 398
    invoke-virtual/range {v30 .. v30}, Ljava/util/ArrayList;->size()I

    .line 401
    move-result v1

    .line 402
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 405
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 408
    move-result-object v0

    .line 409
    const/4 v1, 0x0

    .line 410
    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->c(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 413
    move-result-object v0

    .line 414
    throw v0

    .line 415
    :cond_15
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 417
    check-cast v2, Ljava/lang/Long;

    .line 419
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 422
    move-result-wide v2

    .line 423
    cmp-long v4, v2, v22

    .line 425
    if-nez v4, :cond_16

    .line 427
    move-wide/from16 v2, v22

    .line 429
    :goto_11
    move-object/from16 v4, v30

    .line 431
    goto :goto_12

    .line 432
    :cond_16
    move-wide/from16 v35, v2

    .line 434
    iget-wide v2, v0, Landroidx/media3/exoplayer/dash/manifest/g;->b:J

    .line 436
    add-long v2, v2, v35

    .line 438
    goto :goto_11

    .line 439
    :goto_12
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 442
    goto :goto_13

    .line 443
    :cond_17
    move-object v12, v2

    .line 444
    move-wide/from16 v35, v30

    .line 446
    move-object/from16 v31, v4

    .line 448
    move-object v4, v3

    .line 449
    invoke-static {v1}, Landroidx/media3/exoplayer/dash/manifest/d;->w(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 452
    move-wide/from16 v2, v35

    .line 454
    :goto_13
    const-string v0, "MPD"

    .line 456
    invoke-static {v1, v0}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 459
    move-result v0

    .line 460
    if-eqz v0, :cond_1c

    .line 462
    cmp-long v0, v15, v22

    .line 464
    if-nez v0, :cond_18

    .line 466
    cmp-long v0, v2, v22

    .line 468
    if-eqz v0, :cond_19

    .line 470
    move-wide v15, v2

    .line 471
    :cond_18
    :goto_14
    const/4 v1, 0x0

    .line 472
    goto :goto_15

    .line 473
    :cond_19
    if-eqz v19, :cond_1a

    .line 475
    goto :goto_14

    .line 476
    :cond_1a
    const-string v0, "Unable to determine duration of static manifest."

    .line 478
    const/4 v1, 0x0

    .line 479
    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->c(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 482
    move-result-object v0

    .line 483
    throw v0

    .line 484
    :goto_15
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 487
    move-result v0

    .line 488
    if-nez v0, :cond_1b

    .line 490
    move-object/from16 v1, p0

    .line 492
    move-wide v2, v7

    .line 493
    move-wide v11, v9

    .line 494
    move-wide/from16 v6, v17

    .line 496
    move/from16 v8, v19

    .line 498
    move-wide/from16 v9, v20

    .line 500
    move-object/from16 v17, v28

    .line 502
    move-object/from16 v18, v32

    .line 504
    move-object/from16 v20, v33

    .line 506
    move-object/from16 v19, v34

    .line 508
    move-object/from16 v21, v4

    .line 510
    move-wide v4, v15

    .line 511
    move-wide/from16 v15, v24

    .line 513
    invoke-virtual/range {v1 .. v21}, Landroidx/media3/exoplayer/dash/manifest/d;->g(JJJZJJJJLandroidx/media3/exoplayer/dash/manifest/h;Landroidx/media3/exoplayer/dash/manifest/o;Landroidx/media3/exoplayer/dash/manifest/l;Landroid/net/Uri;Ljava/util/List;)Landroidx/media3/exoplayer/dash/manifest/c;

    .line 516
    move-result-object v0

    .line 517
    return-object v0

    .line 518
    :cond_1b
    move-object v0, v1

    .line 519
    const-string v1, "No periods found."

    .line 521
    invoke-static {v1, v0}, Landroidx/media3/common/ParserException;->c(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 524
    move-result-object v0

    .line 525
    throw v0

    .line 526
    :cond_1c
    move-wide/from16 v37, v17

    .line 528
    move-object/from16 v17, v28

    .line 530
    move-wide/from16 v28, v13

    .line 532
    move-wide/from16 v13, v37

    .line 534
    move-object/from16 v30, v4

    .line 536
    move/from16 v4, v19

    .line 538
    move-object/from16 v18, v32

    .line 540
    move-object/from16 v19, v34

    .line 542
    const/4 v0, 0x0

    .line 543
    move-wide/from16 v37, v20

    .line 545
    move-object/from16 v20, v33

    .line 547
    move-wide/from16 v32, v24

    .line 549
    move-wide/from16 v24, v9

    .line 551
    move-wide/from16 v9, v37

    .line 553
    move-wide/from16 v37, v32

    .line 555
    move-object/from16 v33, v20

    .line 557
    move-wide/from16 v20, v9

    .line 559
    move-wide/from16 v9, v24

    .line 561
    move-wide/from16 v24, v37

    .line 563
    move-object/from16 v0, p0

    .line 565
    move-object/from16 v32, v18

    .line 567
    move/from16 v19, v4

    .line 569
    move-object/from16 v4, v31

    .line 571
    move-wide/from16 v37, v2

    .line 573
    move-object v2, v12

    .line 574
    move-object/from16 v3, v30

    .line 576
    const/4 v12, 0x1

    .line 577
    move-wide/from16 v30, v37

    .line 579
    move-wide/from16 v37, v28

    .line 581
    move-object/from16 v28, v17

    .line 583
    move-wide/from16 v17, v13

    .line 585
    move-wide/from16 v13, v37

    .line 587
    goto/16 :goto_d
.end method

.method protected c(JILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Landroidx/media3/exoplayer/dash/manifest/a;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JI",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/j;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)",
            "Landroidx/media3/exoplayer/dash/manifest/a;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/manifest/a;

    .line 3
    move-wide v1, p1

    .line 4
    move v3, p3

    .line 5
    move-object v4, p4

    .line 6
    move-object v5, p5

    .line 7
    move-object v6, p6

    .line 8
    move-object v7, p7

    .line 9
    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/dash/manifest/a;-><init>(JILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 12
    return-object v0
.end method

.method protected d(Ljava/lang/String;Ljava/lang/String;JJ[B)Landroidx/media3/extractor/metadata/emsg/a;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/extractor/metadata/emsg/a;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-wide v5, p3

    .line 6
    move-wide v3, p5

    .line 7
    move-object v7, p7

    .line 8
    invoke-direct/range {v0 .. v7}, Landroidx/media3/extractor/metadata/emsg/a;-><init>(Ljava/lang/String;Ljava/lang/String;JJ[B)V

    .line 11
    return-object v0
.end method

.method protected d0(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/List;JJJJZ)Landroid/util/Pair;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/xmlpull/v1/XmlPullParser;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/b;",
            ">;JJJJZ)",
            "Landroid/util/Pair<",
            "Landroidx/media3/exoplayer/dash/manifest/g;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const/4 v15, 0x0

    .line 6
    const-string v2, "id"

    .line 8
    invoke-interface {v1, v15, v2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object v16

    .line 12
    const-string v2, "start"

    .line 14
    invoke-interface {v1, v15, v2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object v2

    .line 18
    if-nez v2, :cond_0

    .line 20
    move-wide/from16 v17, p3

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {v2}, Landroidx/media3/common/util/r1;->X1(Ljava/lang/String;)J

    .line 26
    move-result-wide v2

    .line 27
    move-wide/from16 v17, v2

    .line 29
    :goto_0
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 34
    cmp-long v4, p7, v2

    .line 36
    if-eqz v4, :cond_1

    .line 38
    add-long v4, p7, v17

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move-wide v4, v2

    .line 42
    :goto_1
    const-string v6, "duration"

    .line 44
    invoke-interface {v1, v15, v6}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object v6

    .line 48
    if-nez v6, :cond_2

    .line 50
    move-wide v6, v2

    .line 51
    goto :goto_2

    .line 52
    :cond_2
    invoke-static {v6}, Landroidx/media3/common/util/r1;->X1(Ljava/lang/String;)J

    .line 55
    move-result-wide v6

    .line 56
    :goto_2
    new-instance v8, Ljava/util/ArrayList;

    .line 58
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 61
    new-instance v9, Ljava/util/ArrayList;

    .line 63
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 66
    new-instance v10, Ljava/util/ArrayList;

    .line 68
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 71
    const/4 v11, 0x0

    .line 72
    move-wide v13, v2

    .line 73
    move-object/from16 v20, v9

    .line 75
    move/from16 v19, v11

    .line 77
    move-object/from16 v21, v15

    .line 79
    move-wide/from16 v11, p5

    .line 81
    move-object v2, v8

    .line 82
    move-object/from16 v3, v21

    .line 84
    move-wide v8, v13

    .line 85
    :goto_3
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 88
    const-string v13, "BaseURL"

    .line 90
    invoke-static {v1, v13}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 93
    move-result v13

    .line 94
    if-eqz v13, :cond_4

    .line 96
    if-nez v19, :cond_3

    .line 98
    invoke-virtual {v0, v1, v11, v12}, Landroidx/media3/exoplayer/dash/manifest/d;->B(Lorg/xmlpull/v1/XmlPullParser;J)J

    .line 101
    move-result-wide v11

    .line 102
    const/16 v19, 0x1

    .line 104
    :cond_3
    move-object/from16 v13, p2

    .line 106
    move/from16 v14, p11

    .line 108
    invoke-virtual {v0, v1, v13, v14}, Landroidx/media3/exoplayer/dash/manifest/d;->C(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/List;Z)Ljava/util/List;

    .line 111
    move-result-object v15

    .line 112
    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 115
    move-object/from16 v24, v2

    .line 117
    move-wide/from16 v26, v8

    .line 119
    move-wide/from16 v28, v11

    .line 121
    move-object/from16 v25, v20

    .line 123
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 128
    const/16 v22, 0x0

    .line 130
    move-wide v8, v4

    .line 131
    move-wide v12, v6

    .line 132
    move-object/from16 v20, v10

    .line 134
    move-object/from16 v6, v21

    .line 136
    move-object v7, v1

    .line 137
    :goto_4
    move-object v10, v3

    .line 138
    goto/16 :goto_a

    .line 140
    :cond_4
    move-object/from16 v13, p2

    .line 142
    move/from16 v14, p11

    .line 144
    const-string v15, "AdaptationSet"

    .line 146
    invoke-static {v1, v15}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 149
    move-result v15

    .line 150
    if-eqz v15, :cond_6

    .line 152
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 155
    move-result v15

    .line 156
    if-nez v15, :cond_5

    .line 158
    move-object v15, v2

    .line 159
    move-object v2, v10

    .line 160
    move-object/from16 v25, v20

    .line 162
    move-object/from16 v20, v2

    .line 164
    :goto_5
    move-wide/from16 v30, v11

    .line 166
    move-wide/from16 v12, p9

    .line 168
    move-wide v10, v4

    .line 169
    move-wide v4, v6

    .line 170
    move-wide/from16 v6, v30

    .line 172
    goto :goto_6

    .line 173
    :cond_5
    move-object v15, v2

    .line 174
    move-object v2, v13

    .line 175
    move-object/from16 v25, v20

    .line 177
    move-object/from16 v20, v10

    .line 179
    goto :goto_5

    .line 180
    :goto_6
    invoke-virtual/range {v0 .. v14}, Landroidx/media3/exoplayer/dash/manifest/d;->y(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;JJJJJZ)Landroidx/media3/exoplayer/dash/manifest/a;

    .line 183
    move-result-object v2

    .line 184
    move-wide/from16 v30, v6

    .line 186
    move-wide v6, v4

    .line 187
    move-wide v4, v10

    .line 188
    move-wide v10, v8

    .line 189
    move-wide/from16 v8, v30

    .line 191
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 194
    :goto_7
    move-object/from16 p3, v3

    .line 196
    move-wide v12, v6

    .line 197
    move-object/from16 v24, v15

    .line 199
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 204
    const/16 v22, 0x0

    .line 206
    move-object v7, v1

    .line 207
    move-wide v0, v8

    .line 208
    move-wide v8, v4

    .line 209
    goto/16 :goto_9

    .line 211
    :cond_6
    move-object v15, v2

    .line 212
    move-object/from16 v25, v20

    .line 214
    move-object/from16 v20, v10

    .line 216
    move-wide/from16 v30, v11

    .line 218
    move-wide v10, v8

    .line 219
    move-wide/from16 v8, v30

    .line 221
    const-string v2, "EventStream"

    .line 223
    invoke-static {v1, v2}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 226
    move-result v2

    .line 227
    if-eqz v2, :cond_7

    .line 229
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->T(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/f;

    .line 232
    move-result-object v2

    .line 233
    move-object/from16 v14, v25

    .line 235
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 238
    goto :goto_7

    .line 239
    :cond_7
    move-object/from16 v14, v25

    .line 241
    const-string v2, "SegmentBase"

    .line 243
    invoke-static {v1, v2}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 246
    move-result v2

    .line 247
    if-eqz v2, :cond_8

    .line 249
    const/4 v13, 0x0

    .line 250
    invoke-virtual {v0, v1, v13}, Landroidx/media3/exoplayer/dash/manifest/d;->m0(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/exoplayer/dash/manifest/k$e;)Landroidx/media3/exoplayer/dash/manifest/k$e;

    .line 253
    move-result-object v3

    .line 254
    move-wide/from16 v28, v8

    .line 256
    move-wide/from16 v26, v10

    .line 258
    move-object/from16 v22, v13

    .line 260
    move-object/from16 v25, v14

    .line 262
    move-object/from16 v24, v15

    .line 264
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 269
    move-object v10, v3

    .line 270
    :goto_8
    move-wide v8, v4

    .line 271
    move-wide v12, v6

    .line 272
    move-object/from16 v6, v21

    .line 274
    move-object v7, v1

    .line 275
    goto/16 :goto_a

    .line 277
    :cond_8
    const/4 v13, 0x0

    .line 278
    const-string v2, "SegmentList"

    .line 280
    invoke-static {v1, v2}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 283
    move-result v2

    .line 284
    if-eqz v2, :cond_9

    .line 286
    move-wide/from16 v22, v4

    .line 288
    move-wide v5, v6

    .line 289
    move-wide v7, v8

    .line 290
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 295
    invoke-virtual {v0, v1, v2, v3}, Landroidx/media3/exoplayer/dash/manifest/d;->B(Lorg/xmlpull/v1/XmlPullParser;J)J

    .line 298
    move-result-wide v9

    .line 299
    move-wide v3, v2

    .line 300
    const/4 v2, 0x0

    .line 301
    move-wide/from16 v11, p9

    .line 303
    move-object/from16 v25, v14

    .line 305
    move-object/from16 v24, v15

    .line 307
    move-wide v14, v3

    .line 308
    move-wide/from16 v3, v22

    .line 310
    invoke-virtual/range {v0 .. v12}, Landroidx/media3/exoplayer/dash/manifest/d;->n0(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/exoplayer/dash/manifest/k$b;JJJJJ)Landroidx/media3/exoplayer/dash/manifest/k$b;

    .line 313
    move-result-object v2

    .line 314
    move-wide v10, v9

    .line 315
    move-wide v8, v7

    .line 316
    move-wide v6, v5

    .line 317
    move-wide v4, v3

    .line 318
    move-wide/from16 v28, v8

    .line 320
    move-wide/from16 v26, v10

    .line 322
    move-object/from16 v22, v13

    .line 324
    move-object v10, v2

    .line 325
    goto :goto_8

    .line 326
    :cond_9
    move-object/from16 p3, v3

    .line 328
    move-object/from16 v25, v14

    .line 330
    move-object/from16 v24, v15

    .line 332
    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    .line 337
    const-string v2, "SegmentTemplate"

    .line 339
    invoke-static {v1, v2}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 342
    move-result v2

    .line 343
    if-eqz v2, :cond_a

    .line 345
    invoke-virtual {v0, v1, v14, v15}, Landroidx/media3/exoplayer/dash/manifest/d;->B(Lorg/xmlpull/v1/XmlPullParser;J)J

    .line 348
    move-result-wide v10

    .line 349
    const/4 v2, 0x0

    .line 350
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 353
    move-result-object v3

    .line 354
    move-object/from16 v22, v13

    .line 356
    move-wide/from16 v12, p9

    .line 358
    invoke-virtual/range {v0 .. v13}, Landroidx/media3/exoplayer/dash/manifest/d;->o0(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/exoplayer/dash/manifest/k$c;Ljava/util/List;JJJJJ)Landroidx/media3/exoplayer/dash/manifest/k$c;

    .line 361
    move-result-object v3

    .line 362
    move-wide v12, v6

    .line 363
    move-object v7, v1

    .line 364
    move-wide v0, v8

    .line 365
    move-wide v8, v4

    .line 366
    move-wide/from16 v28, v0

    .line 368
    move-wide/from16 v26, v10

    .line 370
    move-object/from16 v6, v21

    .line 372
    goto/16 :goto_4

    .line 374
    :cond_a
    move-object/from16 v22, v13

    .line 376
    move-wide v12, v6

    .line 377
    move-object v7, v1

    .line 378
    move-wide v0, v8

    .line 379
    move-wide v8, v4

    .line 380
    const-string v2, "AssetIdentifier"

    .line 382
    invoke-static {v7, v2}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 385
    move-result v3

    .line 386
    if-eqz v3, :cond_b

    .line 388
    invoke-static {v7, v2}, Landroidx/media3/exoplayer/dash/manifest/d;->I(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    .line 391
    move-result-object v21

    .line 392
    :goto_9
    move-wide/from16 v28, v0

    .line 394
    move-wide/from16 v26, v10

    .line 396
    move-object/from16 v6, v21

    .line 398
    move-object/from16 v10, p3

    .line 400
    goto :goto_a

    .line 401
    :cond_b
    invoke-static {v7}, Landroidx/media3/exoplayer/dash/manifest/d;->w(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 404
    goto :goto_9

    .line 405
    :goto_a
    const-string v0, "Period"

    .line 407
    invoke-static {v7, v0}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 410
    move-result v0

    .line 411
    if-eqz v0, :cond_c

    .line 413
    move-object/from16 v0, p0

    .line 415
    move-object/from16 v1, v16

    .line 417
    move-wide/from16 v2, v17

    .line 419
    move-object/from16 v4, v24

    .line 421
    move-object/from16 v5, v25

    .line 423
    invoke-virtual/range {v0 .. v6}, Landroidx/media3/exoplayer/dash/manifest/d;->h(Ljava/lang/String;JLjava/util/List;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/e;)Landroidx/media3/exoplayer/dash/manifest/g;

    .line 426
    move-result-object v1

    .line 427
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 430
    move-result-object v0

    .line 431
    invoke-static {v1, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 434
    move-result-object v0

    .line 435
    return-object v0

    .line 436
    :cond_c
    move-object/from16 v0, p0

    .line 438
    move-object/from16 v21, v6

    .line 440
    move-object v1, v7

    .line 441
    move-wide v4, v8

    .line 442
    move-object v3, v10

    .line 443
    move-wide v6, v12

    .line 444
    move-wide v13, v14

    .line 445
    move-object/from16 v10, v20

    .line 447
    move-object/from16 v15, v22

    .line 449
    move-object/from16 v2, v24

    .line 451
    move-object/from16 v20, v25

    .line 453
    move-wide/from16 v8, v26

    .line 455
    move-wide/from16 v11, v28

    .line 457
    goto/16 :goto_3
.end method

.method protected e(Ljava/lang/String;Ljava/lang/String;J[J[Landroidx/media3/extractor/metadata/emsg/a;)Landroidx/media3/exoplayer/dash/manifest/f;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/manifest/f;

    .line 3
    move-object v1, p1

    .line 4
    move-object v2, p2

    .line 5
    move-wide v3, p3

    .line 6
    move-object v5, p5

    .line 7
    move-object v6, p6

    .line 8
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/dash/manifest/f;-><init>(Ljava/lang/String;Ljava/lang/String;J[J[Landroidx/media3/extractor/metadata/emsg/a;)V

    .line 11
    return-object v0
.end method

.method protected e0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;[Ljava/lang/String;)[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0, p2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    move-result-object p1

    .line 6
    if-nez p1, :cond_0

    .line 8
    return-object p3

    .line 9
    :cond_0
    const-string p2, ","

    .line 11
    invoke-virtual {p1, p2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method protected f(Ljava/lang/String;Ljava/lang/String;IIFIIILjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Landroidx/media3/common/m0;
    .locals 9
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p9    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p13    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p14    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "IIFIII",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)",
            "Landroidx/media3/common/m0;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p10

    .line 3
    move-object/from16 v1, p13

    .line 5
    move-object/from16 v2, p15

    .line 7
    move-object/from16 v3, p12

    .line 9
    invoke-static {p2, v3}, Landroidx/media3/exoplayer/dash/manifest/d;->u(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    move-result-object v4

    .line 13
    const-string v5, "audio/eac3"

    .line 15
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v5

    .line 19
    if-eqz v5, :cond_0

    .line 21
    invoke-static/range {p16 .. p16}, Landroidx/media3/exoplayer/dash/manifest/d;->Q(Ljava/util/List;)Ljava/lang/String;

    .line 24
    move-result-object v4

    .line 25
    const-string v5, "audio/eac3-joc"

    .line 27
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result v5

    .line 31
    if-eqz v5, :cond_0

    .line 33
    const-string v3, "ec+3"

    .line 35
    :cond_0
    invoke-static {v3, v1}, Landroidx/media3/common/h1;->s(Ljava/lang/String;Ljava/lang/String;)Z

    .line 38
    move-result v5

    .line 39
    if-eqz v5, :cond_2

    .line 41
    move-object/from16 v5, p14

    .line 43
    invoke-static {v3, v1, v5}, Landroidx/media3/common/util/r1;->o0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroidx/media3/common/a0;

    .line 46
    move-result-object v4

    .line 47
    if-eqz v1, :cond_1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move-object v1, v3

    .line 51
    :goto_0
    const-string v3, "video/dolby-vision"

    .line 53
    move-object v8, v3

    .line 54
    move-object v3, v1

    .line 55
    move-object v1, v4

    .line 56
    move-object v4, v8

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    const/4 v1, 0x0

    .line 59
    :goto_1
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/dash/manifest/d;->s0(Ljava/util/List;)I

    .line 62
    move-result v5

    .line 63
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/dash/manifest/d;->l0(Ljava/util/List;)I

    .line 66
    move-result v0

    .line 67
    move-object/from16 v6, p11

    .line 69
    invoke-virtual {p0, v6}, Landroidx/media3/exoplayer/dash/manifest/d;->i0(Ljava/util/List;)I

    .line 72
    move-result v7

    .line 73
    or-int/2addr v0, v7

    .line 74
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/dash/manifest/d;->k0(Ljava/util/List;)I

    .line 77
    move-result v7

    .line 78
    or-int/2addr v0, v7

    .line 79
    move-object/from16 v7, p16

    .line 81
    invoke-virtual {p0, v7}, Landroidx/media3/exoplayer/dash/manifest/d;->k0(Ljava/util/List;)I

    .line 84
    move-result v7

    .line 85
    or-int/2addr v0, v7

    .line 86
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/dash/manifest/d;->w0(Ljava/util/List;)Landroid/util/Pair;

    .line 89
    move-result-object v2

    .line 90
    new-instance v7, Landroidx/media3/common/m0$b;

    .line 92
    invoke-direct {v7}, Landroidx/media3/common/m0$b;-><init>()V

    .line 95
    invoke-virtual {v7, p1}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 98
    invoke-virtual {v7, p2}, Landroidx/media3/common/m0$b;->X(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 101
    invoke-virtual {v7, v4}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 104
    invoke-virtual {v7, v3}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 107
    move/from16 p1, p8

    .line 109
    invoke-virtual {v7, p1}, Landroidx/media3/common/m0$b;->u0(I)Landroidx/media3/common/m0$b;

    .line 112
    invoke-virtual {v7, v5}, Landroidx/media3/common/m0$b;->C0(I)Landroidx/media3/common/m0$b;

    .line 115
    invoke-virtual {v7, v0}, Landroidx/media3/common/m0$b;->y0(I)Landroidx/media3/common/m0$b;

    .line 118
    invoke-virtual {v7, v1}, Landroidx/media3/common/m0$b;->W(Landroidx/media3/common/a0;)Landroidx/media3/common/m0$b;

    .line 121
    move-object/from16 p1, p9

    .line 123
    invoke-virtual {v7, p1}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 126
    const/4 p1, -0x1

    .line 127
    if-eqz v2, :cond_3

    .line 129
    iget-object p2, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 131
    check-cast p2, Ljava/lang/Integer;

    .line 133
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 136
    move-result p2

    .line 137
    goto :goto_2

    .line 138
    :cond_3
    move p2, p1

    .line 139
    :goto_2
    invoke-virtual {v7, p2}, Landroidx/media3/common/m0$b;->F0(I)Landroidx/media3/common/m0$b;

    .line 142
    if-eqz v2, :cond_4

    .line 144
    iget-object p2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 146
    check-cast p2, Ljava/lang/Integer;

    .line 148
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 151
    move-result p2

    .line 152
    goto :goto_3

    .line 153
    :cond_4
    move p2, p1

    .line 154
    :goto_3
    invoke-virtual {v7, p2}, Landroidx/media3/common/m0$b;->G0(I)Landroidx/media3/common/m0$b;

    .line 157
    invoke-static {v4}, Landroidx/media3/common/h1;->w(Ljava/lang/String;)Z

    .line 160
    move-result p2

    .line 161
    if-eqz p2, :cond_5

    .line 163
    invoke-virtual {v7, p3}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 166
    invoke-virtual {v7, p4}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 169
    invoke-virtual {v7, p5}, Landroidx/media3/common/m0$b;->g0(F)Landroidx/media3/common/m0$b;

    .line 172
    goto :goto_5

    .line 173
    :cond_5
    invoke-static {v4}, Landroidx/media3/common/h1;->r(Ljava/lang/String;)Z

    .line 176
    move-result p2

    .line 177
    if-eqz p2, :cond_6

    .line 179
    move p2, p6

    .line 180
    invoke-virtual {v7, p6}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 183
    move/from16 p1, p7

    .line 185
    invoke-virtual {v7, p1}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 188
    goto :goto_5

    .line 189
    :cond_6
    invoke-static {v4}, Landroidx/media3/common/h1;->v(Ljava/lang/String;)Z

    .line 192
    move-result p2

    .line 193
    if-eqz p2, :cond_9

    .line 195
    const-string p2, "application/cea-608"

    .line 197
    invoke-virtual {p2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    move-result p2

    .line 201
    if-eqz p2, :cond_7

    .line 203
    invoke-static {v6}, Landroidx/media3/exoplayer/dash/manifest/d;->D(Ljava/util/List;)I

    .line 206
    move-result p1

    .line 207
    goto :goto_4

    .line 208
    :cond_7
    const-string p2, "application/cea-708"

    .line 210
    invoke-virtual {p2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 213
    move-result p2

    .line 214
    if-eqz p2, :cond_8

    .line 216
    invoke-static {v6}, Landroidx/media3/exoplayer/dash/manifest/d;->E(Ljava/util/List;)I

    .line 219
    move-result p1

    .line 220
    :cond_8
    :goto_4
    invoke-virtual {v7, p1}, Landroidx/media3/common/m0$b;->R(I)Landroidx/media3/common/m0$b;

    .line 223
    goto :goto_5

    .line 224
    :cond_9
    invoke-static {v4}, Landroidx/media3/common/h1;->t(Ljava/lang/String;)Z

    .line 227
    move-result p1

    .line 228
    if-eqz p1, :cond_a

    .line 230
    invoke-virtual {v7, p3}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 233
    invoke-virtual {v7, p4}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    .line 236
    :cond_a
    :goto_5
    invoke-virtual {v7}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 239
    move-result-object p1

    .line 240
    return-object p1
.end method

.method protected f0(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/h;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lorg/xmlpull/v1/XmlPullParserException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "moreInformationURL"

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p1, v0, v1}, Landroidx/media3/exoplayer/dash/manifest/d;->u0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    move-result-object v6

    .line 8
    const-string v0, "lang"

    .line 10
    invoke-interface {p1, v1, v0}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    move-result-object v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    move-object v7, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    move-object v7, v0

    .line 19
    :goto_0
    move-object v0, v1

    .line 20
    move-object v2, v0

    .line 21
    :goto_1
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 24
    const-string v3, "Title"

    .line 26
    invoke-static {p1, v3}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_1

    .line 32
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->nextText()Ljava/lang/String;

    .line 35
    move-result-object v1

    .line 36
    :goto_2
    move-object v4, v0

    .line 37
    move-object v3, v1

    .line 38
    move-object v5, v2

    .line 39
    goto :goto_3

    .line 40
    :cond_1
    const-string v3, "Source"

    .line 42
    invoke-static {p1, v3}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_2

    .line 48
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->nextText()Ljava/lang/String;

    .line 51
    move-result-object v0

    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const-string v3, "Copyright"

    .line 55
    invoke-static {p1, v3}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_3

    .line 61
    invoke-interface {p1}, Lorg/xmlpull/v1/XmlPullParser;->nextText()Ljava/lang/String;

    .line 64
    move-result-object v2

    .line 65
    goto :goto_2

    .line 66
    :cond_3
    invoke-static {p1}, Landroidx/media3/exoplayer/dash/manifest/d;->w(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 69
    goto :goto_2

    .line 70
    :goto_3
    const-string v0, "ProgramInformation"

    .line 72
    invoke-static {p1, v0}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_4

    .line 78
    new-instance v2, Landroidx/media3/exoplayer/dash/manifest/h;

    .line 80
    invoke-direct/range {v2 .. v7}, Landroidx/media3/exoplayer/dash/manifest/h;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    return-object v2

    .line 84
    :cond_4
    move-object v1, v3

    .line 85
    move-object v0, v4

    .line 86
    move-object v2, v5

    .line 87
    goto :goto_1
.end method

.method protected g(JJJZJJJJLandroidx/media3/exoplayer/dash/manifest/h;Landroidx/media3/exoplayer/dash/manifest/o;Landroidx/media3/exoplayer/dash/manifest/l;Landroid/net/Uri;Ljava/util/List;)Landroidx/media3/exoplayer/dash/manifest/c;
    .locals 21
    .param p16    # Landroidx/media3/exoplayer/dash/manifest/h;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p17    # Landroidx/media3/exoplayer/dash/manifest/o;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p18    # Landroidx/media3/exoplayer/dash/manifest/l;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p19    # Landroid/net/Uri;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJZJJJJ",
            "Landroidx/media3/exoplayer/dash/manifest/h;",
            "Landroidx/media3/exoplayer/dash/manifest/o;",
            "Landroidx/media3/exoplayer/dash/manifest/l;",
            "Landroid/net/Uri;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/g;",
            ">;)",
            "Landroidx/media3/exoplayer/dash/manifest/c;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/manifest/c;

    .line 3
    move-wide/from16 v1, p1

    .line 5
    move-wide/from16 v3, p3

    .line 7
    move-wide/from16 v5, p5

    .line 9
    move/from16 v7, p7

    .line 11
    move-wide/from16 v8, p8

    .line 13
    move-wide/from16 v10, p10

    .line 15
    move-wide/from16 v12, p12

    .line 17
    move-wide/from16 v14, p14

    .line 19
    move-object/from16 v16, p16

    .line 21
    move-object/from16 v17, p17

    .line 23
    move-object/from16 v18, p18

    .line 25
    move-object/from16 v19, p19

    .line 27
    move-object/from16 v20, p20

    .line 29
    invoke-direct/range {v0 .. v20}, Landroidx/media3/exoplayer/dash/manifest/c;-><init>(JJJZJJJJLandroidx/media3/exoplayer/dash/manifest/h;Landroidx/media3/exoplayer/dash/manifest/o;Landroidx/media3/exoplayer/dash/manifest/l;Landroid/net/Uri;Ljava/util/List;)V

    .line 32
    return-object v0
.end method

.method protected g0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/i;
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0, p2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    move-result-object v2

    .line 6
    invoke-interface {p1, v0, p3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 9
    move-result-object p1

    .line 10
    const-wide/16 p2, -0x1

    .line 12
    if-eqz p1, :cond_1

    .line 14
    const-string v0, "-"

    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 19
    move-result-object p1

    .line 20
    const/4 v0, 0x0

    .line 21
    aget-object v0, p1, v0

    .line 23
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 26
    move-result-wide v0

    .line 27
    array-length v3, p1

    .line 28
    const/4 v4, 0x2

    .line 29
    if-ne v3, v4, :cond_0

    .line 31
    const/4 p2, 0x1

    .line 32
    aget-object p1, p1, p2

    .line 34
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 37
    move-result-wide p1

    .line 38
    sub-long/2addr p1, v0

    .line 39
    const-wide/16 v3, 0x1

    .line 41
    add-long p2, p1, v3

    .line 43
    :cond_0
    :goto_0
    move-wide v5, p2

    .line 44
    move-wide v3, v0

    .line 45
    move-object v1, p0

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const-wide/16 v0, 0x0

    .line 49
    goto :goto_0

    .line 50
    :goto_1
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/dash/manifest/d;->i(Ljava/lang/String;JJ)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 53
    move-result-object p1

    .line 54
    return-object p1
.end method

.method protected h(Ljava/lang/String;JLjava/util/List;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/e;)Landroidx/media3/exoplayer/dash/manifest/g;
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroidx/media3/exoplayer/dash/manifest/e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/a;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/f;",
            ">;",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ")",
            "Landroidx/media3/exoplayer/dash/manifest/g;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/manifest/g;

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-object v4, p4

    .line 6
    move-object v5, p5

    .line 7
    move-object v6, p6

    .line 8
    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/dash/manifest/g;-><init>(Ljava/lang/String;JLjava/util/List;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/e;)V

    .line 11
    return-object v0
.end method

.method protected h0(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIFIILjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;JJJJJZ)Landroidx/media3/exoplayer/dash/manifest/d$a;
    .locals 34
    .param p3    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p17    # Landroidx/media3/exoplayer/dash/manifest/k;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/xmlpull/v1/XmlPullParser;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/b;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "IIFII",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;",
            "Landroidx/media3/exoplayer/dash/manifest/k;",
            "JJJJJZ)",
            "Landroidx/media3/exoplayer/dash/manifest/d$a;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x0

    .line 1
    const-string v3, "id"

    invoke-interface {v1, v2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    .line 2
    const-string v3, "bandwidth"

    invoke-interface {v1, v2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_0

    const/4 v3, -0x1

    :goto_0
    move v15, v3

    goto :goto_1

    .line 3
    :cond_0
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    goto :goto_0

    .line 4
    :goto_1
    const-string v3, "mimeType"

    invoke-interface {v1, v2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_1

    move-object/from16 v16, p3

    goto :goto_2

    :cond_1
    move-object/from16 v16, v3

    .line 5
    :goto_2
    const-string v3, "codecs"

    invoke-interface {v1, v2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_2

    move-object/from16 v13, p4

    goto :goto_3

    :cond_2
    move-object v13, v3

    .line 6
    :goto_3
    const-string v3, "scte214:supplementalCodecs"

    invoke-interface {v1, v2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_3

    move-object/from16 v17, p5

    goto :goto_4

    :cond_3
    move-object/from16 v17, v3

    .line 7
    :goto_4
    const-string v3, "scte214:supplementalProfiles"

    invoke-interface {v1, v2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_4

    move-object/from16 v18, p6

    goto :goto_5

    :cond_4
    move-object/from16 v18, v3

    .line 8
    :goto_5
    const-string v3, "width"

    invoke-interface {v1, v2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_5

    move/from16 v19, p7

    goto :goto_6

    .line 9
    :cond_5
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    move/from16 v19, v3

    .line 10
    :goto_6
    const-string v3, "height"

    invoke-interface {v1, v2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_6

    move/from16 v20, p8

    :goto_7
    move/from16 v3, p9

    goto :goto_8

    .line 11
    :cond_6
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    move/from16 v20, v3

    goto :goto_7

    .line 12
    :goto_8
    invoke-static {v1, v3}, Landroidx/media3/exoplayer/dash/manifest/d;->V(Lorg/xmlpull/v1/XmlPullParser;F)F

    move-result v21

    .line 13
    const-string v3, "audioSamplingRate"

    invoke-interface {v1, v2, v3}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_7

    move/from16 v22, p11

    goto :goto_9

    .line 14
    :cond_7
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    move/from16 v22, v3

    .line 15
    :goto_9
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 16
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 17
    new-instance v5, Ljava/util/ArrayList;

    move-object/from16 v6, p15

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 18
    new-instance v6, Ljava/util/ArrayList;

    move-object/from16 v7, p16

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 19
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    const/4 v9, 0x0

    move/from16 v23, p10

    move-wide/from16 v11, p24

    move-object/from16 v24, v2

    move/from16 v25, v9

    move-object/from16 v2, p17

    move-wide/from16 v9, p22

    .line 20
    :goto_a
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    move-object/from16 p3, v2

    .line 21
    const-string v2, "BaseURL"

    invoke-static {v1, v2}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_9

    if-nez v25, :cond_8

    .line 22
    invoke-virtual {v0, v1, v9, v10}, Landroidx/media3/exoplayer/dash/manifest/d;->B(Lorg/xmlpull/v1/XmlPullParser;J)J

    move-result-wide v9

    const/16 v25, 0x1

    :cond_8
    move-object/from16 v2, p2

    move-object/from16 p6, v3

    move-object/from16 v26, v14

    move/from16 v14, p28

    .line 23
    invoke-virtual {v0, v1, v2, v14}, Landroidx/media3/exoplayer/dash/manifest/d;->C(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/List;Z)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    move-object/from16 v14, p6

    move-object v0, v1

    move-object v2, v5

    move-object v3, v6

    move-object/from16 v30, v8

    move-wide/from16 v28, v11

    move-object/from16 v31, v13

    move/from16 v27, v15

    move/from16 v7, v23

    move-object/from16 v32, v24

    move/from16 v33, v25

    move-object/from16 v23, p3

    :goto_b
    move-object v15, v4

    :goto_c
    move-wide/from16 v24, v9

    goto/16 :goto_10

    :cond_9
    move-object/from16 v2, p2

    move-object/from16 p6, v3

    move-object/from16 v26, v14

    move/from16 v14, p28

    .line 24
    const-string v3, "AudioChannelConfiguration"

    invoke-static {v1, v3}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_a

    .line 25
    invoke-virtual {v0, v1, v13}, Landroidx/media3/exoplayer/dash/manifest/d;->A(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)I

    move-result v3

    move-object/from16 v23, p3

    move-object/from16 v14, p6

    move-object v0, v1

    move v7, v3

    move-object v2, v5

    move-object v3, v6

    move-object/from16 v30, v8

    move-wide/from16 v28, v11

    move-object/from16 v31, v13

    move/from16 v27, v15

    move-object/from16 v32, v24

    move/from16 v33, v25

    goto :goto_b

    .line 26
    :cond_a
    const-string v3, "SegmentBase"

    invoke-static {v1, v3}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_b

    .line 27
    move-object/from16 v3, p3

    check-cast v3, Landroidx/media3/exoplayer/dash/manifest/k$e;

    invoke-virtual {v0, v1, v3}, Landroidx/media3/exoplayer/dash/manifest/d;->m0(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/exoplayer/dash/manifest/k$e;)Landroidx/media3/exoplayer/dash/manifest/k$e;

    move-result-object v3

    move-object/from16 v14, p6

    move-object v0, v1

    move-object v2, v5

    move-object/from16 v30, v8

    move-wide/from16 v28, v11

    move-object/from16 v31, v13

    move/from16 v27, v15

    move/from16 v7, v23

    move-object/from16 v32, v24

    move/from16 v33, v25

    move-object/from16 v23, v3

    move-object v15, v4

    move-object v3, v6

    goto :goto_c

    .line 28
    :cond_b
    const-string v3, "SegmentList"

    invoke-static {v1, v3}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_c

    move-object v3, v8

    move-wide v7, v9

    .line 29
    invoke-virtual {v0, v1, v11, v12}, Landroidx/media3/exoplayer/dash/manifest/d;->B(Lorg/xmlpull/v1/XmlPullParser;J)J

    move-result-wide v9

    .line 30
    move-object/from16 v2, p3

    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/k$b;

    move-object/from16 v14, p6

    move-wide/from16 v11, p26

    move-object/from16 v30, v3

    move-object/from16 v28, v5

    move-object/from16 v29, v6

    move/from16 v27, v15

    move-wide/from16 v5, p20

    move-object v15, v4

    move-wide/from16 v3, p18

    .line 31
    invoke-virtual/range {v0 .. v12}, Landroidx/media3/exoplayer/dash/manifest/d;->n0(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/exoplayer/dash/manifest/k$b;JJJJJ)Landroidx/media3/exoplayer/dash/manifest/k$b;

    move-result-object v2

    move-object v0, v1

    move-object/from16 v31, v13

    move-object/from16 v32, v24

    move/from16 v33, v25

    move-object/from16 v3, v29

    move-wide/from16 v24, v7

    move/from16 v7, v23

    move-object/from16 v23, v2

    move-object/from16 v2, v28

    move-wide/from16 v28, v9

    goto/16 :goto_10

    :cond_c
    move-object/from16 v14, p6

    move-object/from16 v28, v5

    move-object/from16 v29, v6

    move-object/from16 v30, v8

    move-wide v7, v9

    move/from16 v27, v15

    move-object v15, v4

    .line 32
    const-string v2, "SegmentTemplate"

    invoke-static {v1, v2}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 33
    invoke-virtual {v0, v1, v11, v12}, Landroidx/media3/exoplayer/dash/manifest/d;->B(Lorg/xmlpull/v1/XmlPullParser;J)J

    move-result-wide v10

    .line 34
    move-object/from16 v2, p3

    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/k$c;

    move-object/from16 v3, p16

    move-wide/from16 v4, p18

    move-wide v8, v7

    move-object/from16 v31, v13

    move-wide/from16 v6, p20

    move-wide/from16 v12, p26

    .line 35
    invoke-virtual/range {v0 .. v13}, Landroidx/media3/exoplayer/dash/manifest/d;->o0(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/exoplayer/dash/manifest/k$c;Ljava/util/List;JJJJJ)Landroidx/media3/exoplayer/dash/manifest/k$c;

    move-result-object v2

    move-object v0, v1

    move-wide v7, v8

    move-object/from16 v32, v24

    move/from16 v33, v25

    move-object/from16 v3, v29

    move-wide/from16 v24, v7

    move/from16 v7, v23

    move-object/from16 v23, v2

    move-object/from16 v2, v28

    move-wide/from16 v28, v10

    goto/16 :goto_10

    :cond_d
    move-object v0, v1

    move-object/from16 v31, v13

    .line 36
    const-string v1, "ContentProtection"

    invoke-static {v0, v1}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_10

    .line 37
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->F(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/Pair;

    move-result-object v1

    .line 38
    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    if-eqz v2, :cond_e

    .line 39
    move-object/from16 v24, v2

    check-cast v24, Ljava/lang/String;

    .line 40
    :cond_e
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    if-eqz v1, :cond_f

    .line 41
    check-cast v1, Landroidx/media3/common/DrmInitData$SchemeData;

    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_f
    move-object/from16 v32, v24

    move/from16 v33, v25

    move-object/from16 v2, v28

    move-object/from16 v3, v29

    move-wide/from16 v24, v7

    move-wide/from16 v28, v11

    :goto_d
    move/from16 v7, v23

    move-object/from16 v23, p3

    goto :goto_10

    .line 42
    :cond_10
    const-string v1, "InbandEventStream"

    invoke-static {v0, v1}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_11

    .line 43
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/dash/manifest/d;->I(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    move-result-object v1

    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v2, v28

    :goto_e
    move-object/from16 v3, v29

    goto :goto_f

    .line 44
    :cond_11
    const-string v1, "EssentialProperty"

    invoke-static {v0, v1}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_12

    .line 45
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/dash/manifest/d;->I(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    move-result-object v1

    move-object/from16 v2, v28

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_12
    move-object/from16 v2, v28

    .line 46
    const-string v1, "SupplementalProperty"

    invoke-static {v0, v1}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_13

    .line 47
    invoke-static {v0, v1}, Landroidx/media3/exoplayer/dash/manifest/d;->I(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    move-result-object v1

    move-object/from16 v3, v29

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_13
    move-object/from16 v3, v29

    .line 48
    invoke-static {v0}, Landroidx/media3/exoplayer/dash/manifest/d;->w(Lorg/xmlpull/v1/XmlPullParser;)V

    :goto_f
    move-wide/from16 v28, v11

    move-object/from16 v32, v24

    move/from16 v33, v25

    move-wide/from16 v24, v7

    goto :goto_d

    .line 49
    :goto_10
    const-string v1, "Representation"

    invoke-static {v0, v1}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_16

    move-object/from16 v1, p0

    move-object/from16 v10, p12

    move-object/from16 v11, p13

    move-object/from16 v12, p14

    move/from16 v4, v19

    move/from16 v5, v20

    move/from16 v6, v21

    move/from16 v8, v22

    move/from16 v9, v27

    move-object/from16 v13, v31

    move-object/from16 v19, v15

    move-object/from16 v15, v18

    move-object/from16 v18, v14

    move-object/from16 v14, v17

    move-object/from16 v17, v3

    move-object/from16 v3, v16

    move-object/from16 v16, v2

    move-object/from16 v2, v26

    .line 50
    invoke-virtual/range {v1 .. v17}, Landroidx/media3/exoplayer/dash/manifest/d;->f(Ljava/lang/String;Ljava/lang/String;IIFIIILjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Landroidx/media3/common/m0;

    move-result-object v0

    move-object/from16 v28, v16

    move-object/from16 v3, v17

    if-eqz v23, :cond_14

    goto :goto_11

    .line 51
    :cond_14
    new-instance v23, Landroidx/media3/exoplayer/dash/manifest/k$e;

    invoke-direct/range {v23 .. v23}, Landroidx/media3/exoplayer/dash/manifest/k$e;-><init>()V

    .line 52
    :goto_11
    new-instance v1, Landroidx/media3/exoplayer/dash/manifest/d$a;

    .line 53
    invoke-virtual/range {v30 .. v30}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_15

    goto :goto_12

    :cond_15
    move-object/from16 v30, p2

    :goto_12
    const-wide/16 v4, -0x1

    move-object/from16 p2, v0

    move-object/from16 p1, v1

    move-object/from16 p9, v3

    move-wide/from16 p10, v4

    move-object/from16 p6, v18

    move-object/from16 p7, v19

    move-object/from16 p4, v23

    move-object/from16 p8, v28

    move-object/from16 p3, v30

    move-object/from16 p5, v32

    invoke-direct/range {p1 .. p11}, Landroidx/media3/exoplayer/dash/manifest/d$a;-><init>(Landroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/util/List;J)V

    move-object/from16 v0, p1

    return-object v0

    :cond_16
    move/from16 v4, v19

    move-object/from16 v1, v32

    move-object/from16 v19, v15

    move-object/from16 v15, v18

    move-object/from16 v18, v14

    move-object/from16 v14, v17

    move-object/from16 v17, v3

    move-object/from16 v3, v19

    move/from16 v19, v4

    move-object v4, v3

    move-object v5, v2

    move-object/from16 v6, v17

    move-object/from16 v3, v18

    move-object/from16 v2, v23

    move-wide/from16 v9, v24

    move-wide/from16 v11, v28

    move-object/from16 v8, v30

    move-object/from16 v13, v31

    move/from16 v25, v33

    move-object/from16 v24, v1

    move/from16 v23, v7

    move-object/from16 v17, v14

    move-object/from16 v18, v15

    move-object/from16 v14, v26

    move/from16 v15, v27

    move-object/from16 v7, p16

    move-object v1, v0

    move-object/from16 v0, p0

    goto/16 :goto_a
.end method

.method protected i(Ljava/lang/String;JJ)Landroidx/media3/exoplayer/dash/manifest/i;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/manifest/i;

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/dash/manifest/i;-><init>(Ljava/lang/String;JJ)V

    .line 9
    return-object v0
.end method

.method protected i0(Ljava/util/List;)I
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    move-result v2

    .line 7
    if-ge v0, v2, :cond_2

    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/e;

    .line 15
    iget-object v3, v2, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 17
    const-string v4, "urn:mpeg:dash:role:2011"

    .line 19
    invoke-static {v4, v3}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 25
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 27
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/dash/manifest/d;->j0(Ljava/lang/String;)I

    .line 30
    move-result v2

    .line 31
    :goto_1
    or-int/2addr v1, v2

    .line 32
    goto :goto_2

    .line 33
    :cond_0
    const-string v3, "urn:tva:metadata:cs:AudioPurposeCS:2007"

    .line 35
    iget-object v4, v2, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 37
    invoke-static {v3, v4}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_1

    .line 43
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 45
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/dash/manifest/d;->x0(Ljava/lang/String;)I

    .line 48
    move-result v2

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    return v1
.end method

.method protected j(Landroidx/media3/exoplayer/dash/manifest/d$a;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)Landroidx/media3/exoplayer/dash/manifest/j;
    .locals 13
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/dash/manifest/d$a;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Landroidx/media3/common/y0;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/common/DrmInitData$SchemeData;",
            ">;",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)",
            "Landroidx/media3/exoplayer/dash/manifest/j;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v1, p1, Landroidx/media3/exoplayer/dash/manifest/d$a;->a:Landroidx/media3/common/m0;

    .line 3
    invoke-virtual {v1}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 6
    move-result-object v1

    .line 7
    if-eqz p2, :cond_0

    .line 9
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->isEmpty()Z

    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_0

    .line 15
    invoke-virtual {v1, p2}, Landroidx/media3/common/m0$b;->m0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object/from16 v0, p3

    .line 21
    invoke-virtual {v1, v0}, Landroidx/media3/common/m0$b;->n0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 24
    :goto_0
    iget-object v0, p1, Landroidx/media3/exoplayer/dash/manifest/d$a;->d:Ljava/lang/String;

    .line 26
    if-nez v0, :cond_1

    .line 28
    move-object/from16 v0, p4

    .line 30
    :cond_1
    iget-object v2, p1, Landroidx/media3/exoplayer/dash/manifest/d$a;->e:Ljava/util/ArrayList;

    .line 32
    move-object/from16 v3, p5

    .line 34
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 37
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 40
    move-result v3

    .line 41
    if-nez v3, :cond_2

    .line 43
    invoke-static {v2}, Landroidx/media3/exoplayer/dash/manifest/d;->r(Ljava/util/ArrayList;)V

    .line 46
    invoke-static {v2}, Landroidx/media3/exoplayer/dash/manifest/d;->s(Ljava/util/ArrayList;)V

    .line 49
    new-instance v3, Landroidx/media3/common/DrmInitData;

    .line 51
    invoke-direct {v3, v0, v2}, Landroidx/media3/common/DrmInitData;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 54
    invoke-virtual {v1, v3}, Landroidx/media3/common/m0$b;->d0(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0$b;

    .line 57
    :cond_2
    iget-object v9, p1, Landroidx/media3/exoplayer/dash/manifest/d$a;->f:Ljava/util/ArrayList;

    .line 59
    move-object/from16 v0, p6

    .line 61
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 64
    iget-wide v4, p1, Landroidx/media3/exoplayer/dash/manifest/d$a;->g:J

    .line 66
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 69
    move-result-object v6

    .line 70
    iget-object v7, p1, Landroidx/media3/exoplayer/dash/manifest/d$a;->b:Lcom/google/common/collect/k6;

    .line 72
    iget-object v8, p1, Landroidx/media3/exoplayer/dash/manifest/d$a;->c:Landroidx/media3/exoplayer/dash/manifest/k;

    .line 74
    iget-object v10, p1, Landroidx/media3/exoplayer/dash/manifest/d$a;->h:Ljava/util/List;

    .line 76
    iget-object v11, p1, Landroidx/media3/exoplayer/dash/manifest/d$a;->i:Ljava/util/List;

    .line 78
    const/4 v12, 0x0

    .line 79
    invoke-static/range {v4 .. v12}, Landroidx/media3/exoplayer/dash/manifest/j;->p(JLandroidx/media3/common/m0;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/j;

    .line 82
    move-result-object p1

    .line 83
    return-object p1
.end method

.method protected j0(Ljava/lang/String;)I
    .locals 7
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x1

    .line 6
    const/4 v4, 0x0

    .line 7
    if-nez p1, :cond_0

    .line 9
    return v4

    .line 10
    :cond_0
    const/4 v5, -0x1

    .line 11
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 14
    move-result v6

    .line 15
    sparse-switch v6, :sswitch_data_0

    .line 18
    goto/16 :goto_0

    .line 20
    :sswitch_0
    const-string v6, "supplementary"

    .line 22
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_1

    .line 28
    goto/16 :goto_0

    .line 30
    :cond_1
    const/16 v5, 0xc

    .line 32
    goto/16 :goto_0

    .line 34
    :sswitch_1
    const-string v6, "emergency"

    .line 36
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_2

    .line 42
    goto/16 :goto_0

    .line 44
    :cond_2
    const/16 v5, 0xb

    .line 46
    goto/16 :goto_0

    .line 48
    :sswitch_2
    const-string v6, "commentary"

    .line 50
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_3

    .line 56
    goto/16 :goto_0

    .line 58
    :cond_3
    const/16 v5, 0xa

    .line 60
    goto/16 :goto_0

    .line 62
    :sswitch_3
    const-string v6, "caption"

    .line 64
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_4

    .line 70
    goto/16 :goto_0

    .line 72
    :cond_4
    const/16 v5, 0x9

    .line 74
    goto/16 :goto_0

    .line 76
    :sswitch_4
    const-string v6, "sign"

    .line 78
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_5

    .line 84
    goto/16 :goto_0

    .line 86
    :cond_5
    move v5, v0

    .line 87
    goto/16 :goto_0

    .line 89
    :sswitch_5
    const-string v6, "main"

    .line 91
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    move-result p1

    .line 95
    if-nez p1, :cond_6

    .line 97
    goto :goto_0

    .line 98
    :cond_6
    const/4 v5, 0x7

    .line 99
    goto :goto_0

    .line 100
    :sswitch_6
    const-string v6, "dub"

    .line 102
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    move-result p1

    .line 106
    if-nez p1, :cond_7

    .line 108
    goto :goto_0

    .line 109
    :cond_7
    const/4 v5, 0x6

    .line 110
    goto :goto_0

    .line 111
    :sswitch_7
    const-string v6, "forced-subtitle"

    .line 113
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    move-result p1

    .line 117
    if-nez p1, :cond_8

    .line 119
    goto :goto_0

    .line 120
    :cond_8
    const/4 v5, 0x5

    .line 121
    goto :goto_0

    .line 122
    :sswitch_8
    const-string v6, "alternate"

    .line 124
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    move-result p1

    .line 128
    if-nez p1, :cond_9

    .line 130
    goto :goto_0

    .line 131
    :cond_9
    move v5, v1

    .line 132
    goto :goto_0

    .line 133
    :sswitch_9
    const-string v6, "forced_subtitle"

    .line 135
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 138
    move-result p1

    .line 139
    if-nez p1, :cond_a

    .line 141
    goto :goto_0

    .line 142
    :cond_a
    const/4 v5, 0x3

    .line 143
    goto :goto_0

    .line 144
    :sswitch_a
    const-string v6, "enhanced-audio-intelligibility"

    .line 146
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    move-result p1

    .line 150
    if-nez p1, :cond_b

    .line 152
    goto :goto_0

    .line 153
    :cond_b
    move v5, v2

    .line 154
    goto :goto_0

    .line 155
    :sswitch_b
    const-string v6, "description"

    .line 157
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    move-result p1

    .line 161
    if-nez p1, :cond_c

    .line 163
    goto :goto_0

    .line 164
    :cond_c
    move v5, v3

    .line 165
    goto :goto_0

    .line 166
    :sswitch_c
    const-string v6, "subtitle"

    .line 168
    invoke-virtual {p1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    move-result p1

    .line 172
    if-nez p1, :cond_d

    .line 174
    goto :goto_0

    .line 175
    :cond_d
    move v5, v4

    .line 176
    :goto_0
    packed-switch v5, :pswitch_data_0

    .line 179
    return v4

    .line 180
    :pswitch_0
    return v1

    .line 181
    :pswitch_1
    const/16 p1, 0x20

    .line 183
    return p1

    .line 184
    :pswitch_2
    return v0

    .line 185
    :pswitch_3
    const/16 p1, 0x40

    .line 187
    return p1

    .line 188
    :pswitch_4
    const/16 p1, 0x100

    .line 190
    return p1

    .line 191
    :pswitch_5
    return v3

    .line 192
    :pswitch_6
    const/16 p1, 0x10

    .line 194
    return p1

    .line 195
    :pswitch_7
    return v2

    .line 196
    :pswitch_8
    const/16 p1, 0x800

    .line 198
    return p1

    .line 199
    :pswitch_9
    const/16 p1, 0x200

    .line 201
    return p1

    .line 202
    :pswitch_a
    const/16 p1, 0x80

    .line 204
    return p1

    .line 15
    :sswitch_data_0
    .sparse-switch
        -0x7ad0b3e8 -> :sswitch_c
        -0x66ca7c04 -> :sswitch_b
        -0x5e3a5c50 -> :sswitch_a
        -0x5dde3142 -> :sswitch_9
        -0x53ecbf86 -> :sswitch_8
        -0x533bdf74 -> :sswitch_7
        0x185f1 -> :sswitch_6
        0x3305b9 -> :sswitch_5
        0x35ddbd -> :sswitch_4
        0x20ef99e6 -> :sswitch_3
        0x3597fba9 -> :sswitch_2
        0x6118c591 -> :sswitch_1
        0x6e96bb0f -> :sswitch_0
    .end sparse-switch

    .line 176
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_a
        :pswitch_7
        :pswitch_a
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method protected k(Landroidx/media3/exoplayer/dash/manifest/i;JJJJLjava/util/List;JLjava/util/List;JJ)Landroidx/media3/exoplayer/dash/manifest/k$b;
    .locals 18
    .param p10    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p13    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/dash/manifest/i;",
            "JJJJ",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/k$d;",
            ">;J",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/i;",
            ">;JJ)",
            "Landroidx/media3/exoplayer/dash/manifest/k$b;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/manifest/k$b;

    .line 3
    invoke-static/range {p14 .. p15}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 6
    move-result-wide v14

    .line 7
    invoke-static/range {p16 .. p17}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 10
    move-result-wide v16

    .line 11
    move-object/from16 v1, p1

    .line 13
    move-wide/from16 v2, p2

    .line 15
    move-wide/from16 v4, p4

    .line 17
    move-wide/from16 v6, p6

    .line 19
    move-wide/from16 v8, p8

    .line 21
    move-object/from16 v10, p10

    .line 23
    move-wide/from16 v11, p11

    .line 25
    move-object/from16 v13, p13

    .line 27
    invoke-direct/range {v0 .. v17}, Landroidx/media3/exoplayer/dash/manifest/k$b;-><init>(Landroidx/media3/exoplayer/dash/manifest/i;JJJJLjava/util/List;JLjava/util/List;JJ)V

    .line 30
    return-object v0
.end method

.method protected k0(Ljava/util/List;)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    move-result v2

    .line 7
    if-ge v0, v2, :cond_1

    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/e;

    .line 15
    const-string v3, "http://dashif.org/guidelines/trickmode"

    .line 17
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 19
    invoke-static {v3, v2}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_0

    .line 25
    const/16 v1, 0x4000

    .line 27
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return v1
.end method

.method protected l(Landroidx/media3/exoplayer/dash/manifest/i;JJJJJLjava/util/List;JLandroidx/media3/exoplayer/dash/manifest/n;Landroidx/media3/exoplayer/dash/manifest/n;JJ)Landroidx/media3/exoplayer/dash/manifest/k$c;
    .locals 21
    .param p15    # Landroidx/media3/exoplayer/dash/manifest/n;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p16    # Landroidx/media3/exoplayer/dash/manifest/n;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/dash/manifest/i;",
            "JJJJJ",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/k$d;",
            ">;J",
            "Landroidx/media3/exoplayer/dash/manifest/n;",
            "Landroidx/media3/exoplayer/dash/manifest/n;",
            "JJ)",
            "Landroidx/media3/exoplayer/dash/manifest/k$c;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/manifest/k$c;

    .line 3
    invoke-static/range {p17 .. p18}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 6
    move-result-wide v17

    .line 7
    invoke-static/range {p19 .. p20}, Landroidx/media3/common/util/r1;->N1(J)J

    .line 10
    move-result-wide v19

    .line 11
    move-object/from16 v1, p1

    .line 13
    move-wide/from16 v2, p2

    .line 15
    move-wide/from16 v4, p4

    .line 17
    move-wide/from16 v6, p6

    .line 19
    move-wide/from16 v8, p8

    .line 21
    move-wide/from16 v10, p10

    .line 23
    move-object/from16 v12, p12

    .line 25
    move-wide/from16 v13, p13

    .line 27
    move-object/from16 v15, p15

    .line 29
    move-object/from16 v16, p16

    .line 31
    invoke-direct/range {v0 .. v20}, Landroidx/media3/exoplayer/dash/manifest/k$c;-><init>(Landroidx/media3/exoplayer/dash/manifest/i;JJJJJLjava/util/List;JLandroidx/media3/exoplayer/dash/manifest/n;Landroidx/media3/exoplayer/dash/manifest/n;JJ)V

    .line 34
    return-object v0
.end method

.method protected l0(Ljava/util/List;)I
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    move-result v2

    .line 7
    if-ge v0, v2, :cond_1

    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/e;

    .line 15
    iget-object v3, v2, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 17
    const-string v4, "urn:mpeg:dash:role:2011"

    .line 19
    invoke-static {v4, v3}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 25
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 27
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/dash/manifest/d;->j0(Ljava/lang/String;)I

    .line 30
    move-result v2

    .line 31
    or-int/2addr v1, v2

    .line 32
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return v1
.end method

.method protected m(JJ)Landroidx/media3/exoplayer/dash/manifest/k$d;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/manifest/k$d;

    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/dash/manifest/k$d;-><init>(JJ)V

    .line 6
    return-object v0
.end method

.method protected m0(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/exoplayer/dash/manifest/k$e;)Landroidx/media3/exoplayer/dash/manifest/k$e;
    .locals 17
    .param p2    # Landroidx/media3/exoplayer/dash/manifest/k$e;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    const-wide/16 v2, 0x1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    iget-wide v4, v1, Landroidx/media3/exoplayer/dash/manifest/k;->b:J

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide v4, v2

    .line 13
    :goto_0
    const-string v6, "timescale"

    .line 15
    invoke-static {v0, v6, v4, v5}, Landroidx/media3/exoplayer/dash/manifest/d;->a0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;J)J

    .line 18
    move-result-wide v9

    .line 19
    const-wide/16 v4, 0x0

    .line 21
    if-eqz v1, :cond_1

    .line 23
    iget-wide v6, v1, Landroidx/media3/exoplayer/dash/manifest/k;->c:J

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move-wide v6, v4

    .line 27
    :goto_1
    const-string v8, "presentationTimeOffset"

    .line 29
    const/4 v11, 0x0

    .line 30
    invoke-interface {v0, v11, v8}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object v8

    .line 34
    if-nez v8, :cond_2

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 40
    move-result-wide v6

    .line 41
    :goto_2
    if-eqz v1, :cond_3

    .line 43
    iget-wide v12, v1, Landroidx/media3/exoplayer/dash/manifest/k$e;->d:J

    .line 45
    goto :goto_3

    .line 46
    :cond_3
    move-wide v12, v4

    .line 47
    :goto_3
    if-eqz v1, :cond_4

    .line 49
    iget-wide v4, v1, Landroidx/media3/exoplayer/dash/manifest/k$e;->e:J

    .line 51
    :cond_4
    const-string v8, "indexRange"

    .line 53
    invoke-interface {v0, v11, v8}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    move-result-object v8

    .line 57
    if-eqz v8, :cond_5

    .line 59
    const-string v4, "-"

    .line 61
    invoke-virtual {v8, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 64
    move-result-object v4

    .line 65
    const/4 v5, 0x0

    .line 66
    aget-object v5, v4, v5

    .line 68
    invoke-static {v5}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 71
    move-result-wide v12

    .line 72
    const/4 v5, 0x1

    .line 73
    aget-object v4, v4, v5

    .line 75
    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 78
    move-result-wide v4

    .line 79
    sub-long/2addr v4, v12

    .line 80
    add-long/2addr v4, v2

    .line 81
    :cond_5
    move-wide v15, v4

    .line 82
    move-wide v13, v12

    .line 83
    if-eqz v1, :cond_6

    .line 85
    iget-object v11, v1, Landroidx/media3/exoplayer/dash/manifest/k;->a:Landroidx/media3/exoplayer/dash/manifest/i;

    .line 87
    :cond_6
    :goto_4
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 90
    const-string v1, "Initialization"

    .line 92
    invoke-static {v0, v1}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 95
    move-result v1

    .line 96
    if-eqz v1, :cond_7

    .line 98
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->W(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 101
    move-result-object v11

    .line 102
    :goto_5
    move-object v8, v11

    .line 103
    goto :goto_6

    .line 104
    :cond_7
    invoke-static {v0}, Landroidx/media3/exoplayer/dash/manifest/d;->w(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 107
    goto :goto_5

    .line 108
    :goto_6
    const-string v1, "SegmentBase"

    .line 110
    invoke-static {v0, v1}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 113
    move-result v1

    .line 114
    if-eqz v1, :cond_8

    .line 116
    move-wide v11, v6

    .line 117
    move-object/from16 v7, p0

    .line 119
    invoke-virtual/range {v7 .. v16}, Landroidx/media3/exoplayer/dash/manifest/d;->n(Landroidx/media3/exoplayer/dash/manifest/i;JJJJ)Landroidx/media3/exoplayer/dash/manifest/k$e;

    .line 122
    move-result-object v0

    .line 123
    return-object v0

    .line 124
    :cond_8
    move-object v11, v8

    .line 125
    goto :goto_4
.end method

.method protected n(Landroidx/media3/exoplayer/dash/manifest/i;JJJJ)Landroidx/media3/exoplayer/dash/manifest/k$e;
    .locals 10

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/manifest/k$e;

    .line 3
    move-object v1, p1

    .line 4
    move-wide v2, p2

    .line 5
    move-wide v4, p4

    .line 6
    move-wide/from16 v6, p6

    .line 8
    move-wide/from16 v8, p8

    .line 10
    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/dash/manifest/k$e;-><init>(Landroidx/media3/exoplayer/dash/manifest/i;JJJJ)V

    .line 13
    return-object v0
.end method

.method protected n0(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/exoplayer/dash/manifest/k$b;JJJJJ)Landroidx/media3/exoplayer/dash/manifest/k$b;
    .locals 24
    .param p2    # Landroidx/media3/exoplayer/dash/manifest/k$b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p1

    .line 3
    move-object/from16 v6, p2

    .line 5
    const-wide/16 v2, 0x1

    .line 7
    if-eqz v6, :cond_0

    .line 9
    iget-wide v4, v6, Landroidx/media3/exoplayer/dash/manifest/k;->b:J

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-wide v4, v2

    .line 13
    :goto_0
    const-string v0, "timescale"

    .line 15
    invoke-static {v1, v0, v4, v5}, Landroidx/media3/exoplayer/dash/manifest/d;->a0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;J)J

    .line 18
    move-result-wide v8

    .line 19
    if-eqz v6, :cond_1

    .line 21
    iget-wide v4, v6, Landroidx/media3/exoplayer/dash/manifest/k;->c:J

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    const-wide/16 v4, 0x0

    .line 26
    :goto_1
    const-string v0, "presentationTimeOffset"

    .line 28
    const/4 v7, 0x0

    .line 29
    invoke-interface {v1, v7, v0}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    if-nez v0, :cond_2

    .line 35
    :goto_2
    move-wide v10, v4

    .line 36
    goto :goto_3

    .line 37
    :cond_2
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 40
    move-result-wide v4

    .line 41
    goto :goto_2

    .line 42
    :goto_3
    if-eqz v6, :cond_3

    .line 44
    iget-wide v4, v6, Landroidx/media3/exoplayer/dash/manifest/k$a;->e:J

    .line 46
    goto :goto_4

    .line 47
    :cond_3
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 52
    :goto_4
    const-string v0, "duration"

    .line 54
    invoke-interface {v1, v7, v0}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    move-result-object v0

    .line 58
    if-nez v0, :cond_4

    .line 60
    :goto_5
    move-wide v14, v4

    .line 61
    goto :goto_6

    .line 62
    :cond_4
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 65
    move-result-wide v4

    .line 66
    goto :goto_5

    .line 67
    :goto_6
    if-eqz v6, :cond_5

    .line 69
    iget-wide v2, v6, Landroidx/media3/exoplayer/dash/manifest/k$a;->d:J

    .line 71
    :cond_5
    const-string v0, "startNumber"

    .line 73
    invoke-interface {v1, v7, v0}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 76
    move-result-object v0

    .line 77
    if-nez v0, :cond_6

    .line 79
    :goto_7
    move-wide v12, v2

    .line 80
    goto :goto_8

    .line 81
    :cond_6
    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 84
    move-result-wide v2

    .line 85
    goto :goto_7

    .line 86
    :goto_8
    invoke-static/range {p7 .. p10}, Landroidx/media3/exoplayer/dash/manifest/d;->t(JJ)J

    .line 89
    move-result-wide v17

    .line 90
    move-object/from16 v16, v7

    .line 92
    move-object/from16 v19, v16

    .line 94
    :goto_9
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 97
    const-string v0, "Initialization"

    .line 99
    invoke-static {v1, v0}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 102
    move-result v0

    .line 103
    if-eqz v0, :cond_7

    .line 105
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->W(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 108
    move-result-object v0

    .line 109
    move-object/from16 v16, v0

    .line 111
    move-wide v2, v8

    .line 112
    goto :goto_a

    .line 113
    :cond_7
    const-string v0, "SegmentTimeline"

    .line 115
    invoke-static {v1, v0}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_8

    .line 121
    move-object/from16 v0, p0

    .line 123
    move-wide/from16 v4, p5

    .line 125
    move-wide v2, v8

    .line 126
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/dash/manifest/d;->p0(Lorg/xmlpull/v1/XmlPullParser;JJ)Ljava/util/List;

    .line 129
    move-result-object v8

    .line 130
    move-object/from16 v19, v8

    .line 132
    goto :goto_a

    .line 133
    :cond_8
    move-wide v2, v8

    .line 134
    const-string v0, "SegmentURL"

    .line 136
    invoke-static {v1, v0}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 139
    move-result v0

    .line 140
    if-eqz v0, :cond_a

    .line 142
    if-nez v7, :cond_9

    .line 144
    new-instance v7, Ljava/util/ArrayList;

    .line 146
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 149
    :cond_9
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->q0(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 152
    move-result-object v0

    .line 153
    invoke-interface {v7, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 156
    goto :goto_a

    .line 157
    :cond_a
    invoke-static {v1}, Landroidx/media3/exoplayer/dash/manifest/d;->w(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 160
    :goto_a
    const-string v0, "SegmentList"

    .line 162
    invoke-static {v1, v0}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 165
    move-result v0

    .line 166
    if-eqz v0, :cond_f

    .line 168
    if-eqz v6, :cond_e

    .line 170
    if-eqz v16, :cond_b

    .line 172
    goto :goto_b

    .line 173
    :cond_b
    iget-object v0, v6, Landroidx/media3/exoplayer/dash/manifest/k;->a:Landroidx/media3/exoplayer/dash/manifest/i;

    .line 175
    move-object/from16 v16, v0

    .line 177
    :goto_b
    if-eqz v19, :cond_c

    .line 179
    goto :goto_c

    .line 180
    :cond_c
    iget-object v0, v6, Landroidx/media3/exoplayer/dash/manifest/k$a;->f:Ljava/util/List;

    .line 182
    move-object/from16 v19, v0

    .line 184
    :goto_c
    if-eqz v7, :cond_d

    .line 186
    goto :goto_d

    .line 187
    :cond_d
    iget-object v7, v6, Landroidx/media3/exoplayer/dash/manifest/k$b;->j:Ljava/util/List;

    .line 189
    :cond_e
    :goto_d
    move-object/from16 v6, v19

    .line 191
    move-object/from16 v19, v7

    .line 193
    move-object/from16 v7, v16

    .line 195
    move-object/from16 v16, v6

    .line 197
    move-object/from16 v6, p0

    .line 199
    move-wide/from16 v22, p3

    .line 201
    move-wide/from16 v20, p11

    .line 203
    move-wide v8, v2

    .line 204
    invoke-virtual/range {v6 .. v23}, Landroidx/media3/exoplayer/dash/manifest/d;->k(Landroidx/media3/exoplayer/dash/manifest/i;JJJJLjava/util/List;JLjava/util/List;JJ)Landroidx/media3/exoplayer/dash/manifest/k$b;

    .line 207
    move-result-object v0

    .line 208
    return-object v0

    .line 209
    :cond_f
    move-wide v8, v2

    .line 210
    goto :goto_9
.end method

.method protected o(Ljava/lang/String;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/o;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/dash/manifest/o;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/media3/exoplayer/dash/manifest/o;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    return-object v0
.end method

.method protected o0(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/exoplayer/dash/manifest/k$c;Ljava/util/List;JJJJJ)Landroidx/media3/exoplayer/dash/manifest/k$c;
    .locals 24
    .param p2    # Landroidx/media3/exoplayer/dash/manifest/k$c;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/xmlpull/v1/XmlPullParser;",
            "Landroidx/media3/exoplayer/dash/manifest/k$c;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;JJJJJ)",
            "Landroidx/media3/exoplayer/dash/manifest/k$c;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v6, p2

    .line 7
    const-wide/16 v2, 0x1

    .line 9
    if-eqz v6, :cond_0

    .line 11
    iget-wide v4, v6, Landroidx/media3/exoplayer/dash/manifest/k;->b:J

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move-wide v4, v2

    .line 15
    :goto_0
    const-string v7, "timescale"

    .line 17
    invoke-static {v1, v7, v4, v5}, Landroidx/media3/exoplayer/dash/manifest/d;->a0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;J)J

    .line 20
    move-result-wide v4

    .line 21
    if-eqz v6, :cond_1

    .line 23
    iget-wide v7, v6, Landroidx/media3/exoplayer/dash/manifest/k;->c:J

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const-wide/16 v7, 0x0

    .line 28
    :goto_1
    const-string v9, "presentationTimeOffset"

    .line 30
    const/4 v10, 0x0

    .line 31
    invoke-interface {v1, v10, v9}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 34
    move-result-object v9

    .line 35
    if-nez v9, :cond_2

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    invoke-static {v9}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 41
    move-result-wide v7

    .line 42
    :goto_2
    if-eqz v6, :cond_3

    .line 44
    iget-wide v11, v6, Landroidx/media3/exoplayer/dash/manifest/k$a;->e:J

    .line 46
    goto :goto_3

    .line 47
    :cond_3
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 52
    :goto_3
    const-string v9, "duration"

    .line 54
    invoke-interface {v1, v10, v9}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 57
    move-result-object v9

    .line 58
    if-nez v9, :cond_4

    .line 60
    goto :goto_4

    .line 61
    :cond_4
    invoke-static {v9}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 64
    move-result-wide v11

    .line 65
    :goto_4
    if-eqz v6, :cond_5

    .line 67
    iget-wide v2, v6, Landroidx/media3/exoplayer/dash/manifest/k$a;->d:J

    .line 69
    :cond_5
    const-string v9, "startNumber"

    .line 71
    invoke-interface {v1, v10, v9}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 74
    move-result-object v9

    .line 75
    if-nez v9, :cond_6

    .line 77
    :goto_5
    move-wide v13, v2

    .line 78
    goto :goto_6

    .line 79
    :cond_6
    invoke-static {v9}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 82
    move-result-wide v2

    .line 83
    goto :goto_5

    .line 84
    :goto_6
    invoke-static/range {p3 .. p3}, Landroidx/media3/exoplayer/dash/manifest/d;->Z(Ljava/util/List;)J

    .line 87
    move-result-wide v15

    .line 88
    invoke-static/range {p8 .. p11}, Landroidx/media3/exoplayer/dash/manifest/d;->t(JJ)J

    .line 91
    move-result-wide v17

    .line 92
    if-eqz v6, :cond_7

    .line 94
    iget-object v2, v6, Landroidx/media3/exoplayer/dash/manifest/k$c;->k:Landroidx/media3/exoplayer/dash/manifest/n;

    .line 96
    goto :goto_7

    .line 97
    :cond_7
    move-object v2, v10

    .line 98
    :goto_7
    const-string v3, "media"

    .line 100
    invoke-virtual {v0, v1, v3, v2}, Landroidx/media3/exoplayer/dash/manifest/d;->y0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Landroidx/media3/exoplayer/dash/manifest/n;)Landroidx/media3/exoplayer/dash/manifest/n;

    .line 103
    move-result-object v9

    .line 104
    if-eqz v6, :cond_8

    .line 106
    iget-object v2, v6, Landroidx/media3/exoplayer/dash/manifest/k$c;->j:Landroidx/media3/exoplayer/dash/manifest/n;

    .line 108
    goto :goto_8

    .line 109
    :cond_8
    move-object v2, v10

    .line 110
    :goto_8
    const-string v3, "initialization"

    .line 112
    invoke-virtual {v0, v1, v3, v2}, Landroidx/media3/exoplayer/dash/manifest/d;->y0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Landroidx/media3/exoplayer/dash/manifest/n;)Landroidx/media3/exoplayer/dash/manifest/n;

    .line 115
    move-result-object v19

    .line 116
    move-object/from16 v20, v10

    .line 118
    :goto_9
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 121
    const-string v2, "Initialization"

    .line 123
    invoke-static {v1, v2}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 126
    move-result v2

    .line 127
    if-eqz v2, :cond_9

    .line 129
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->W(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 132
    move-result-object v2

    .line 133
    move-object v10, v2

    .line 134
    move-wide v2, v4

    .line 135
    goto :goto_a

    .line 136
    :cond_9
    const-string v2, "SegmentTimeline"

    .line 138
    invoke-static {v1, v2}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 141
    move-result v2

    .line 142
    if-eqz v2, :cond_a

    .line 144
    move-wide v2, v4

    .line 145
    move-wide/from16 v4, p6

    .line 147
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/dash/manifest/d;->p0(Lorg/xmlpull/v1/XmlPullParser;JJ)Ljava/util/List;

    .line 150
    move-result-object v20

    .line 151
    goto :goto_a

    .line 152
    :cond_a
    move-wide v2, v4

    .line 153
    invoke-static {v1}, Landroidx/media3/exoplayer/dash/manifest/d;->w(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 156
    :goto_a
    const-string v0, "SegmentTemplate"

    .line 158
    invoke-static {v1, v0}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 161
    move-result v0

    .line 162
    if-eqz v0, :cond_e

    .line 164
    if-eqz v6, :cond_d

    .line 166
    if-eqz v10, :cond_b

    .line 168
    goto :goto_b

    .line 169
    :cond_b
    iget-object v10, v6, Landroidx/media3/exoplayer/dash/manifest/k;->a:Landroidx/media3/exoplayer/dash/manifest/i;

    .line 171
    :goto_b
    if-eqz v20, :cond_c

    .line 173
    goto :goto_c

    .line 174
    :cond_c
    iget-object v0, v6, Landroidx/media3/exoplayer/dash/manifest/k$a;->f:Ljava/util/List;

    .line 176
    move-object/from16 v20, v0

    .line 178
    :cond_d
    :goto_c
    move-object/from16 v1, p0

    .line 180
    move-wide v3, v2

    .line 181
    move-wide v5, v7

    .line 182
    move-object v2, v10

    .line 183
    move-wide v7, v13

    .line 184
    move-object/from16 v13, v20

    .line 186
    move-wide/from16 v20, p4

    .line 188
    move-wide/from16 v22, v17

    .line 190
    move-object/from16 v17, v9

    .line 192
    move-wide v9, v15

    .line 193
    move-wide/from16 v14, v22

    .line 195
    move-object/from16 v16, v19

    .line 197
    move-wide/from16 v18, p12

    .line 199
    invoke-virtual/range {v1 .. v21}, Landroidx/media3/exoplayer/dash/manifest/d;->l(Landroidx/media3/exoplayer/dash/manifest/i;JJJJJLjava/util/List;JLandroidx/media3/exoplayer/dash/manifest/n;Landroidx/media3/exoplayer/dash/manifest/n;JJ)Landroidx/media3/exoplayer/dash/manifest/k$c;

    .line 202
    move-result-object v0

    .line 203
    return-object v0

    .line 204
    :cond_e
    move-wide v4, v13

    .line 205
    move-wide v13, v15

    .line 206
    move-wide/from16 v15, v17

    .line 208
    move-object/from16 v0, p0

    .line 210
    move-wide v15, v13

    .line 211
    move-wide v13, v4

    .line 212
    move-wide v4, v2

    .line 213
    goto :goto_9
.end method

.method protected p0(Lorg/xmlpull/v1/XmlPullParser;JJ)Ljava/util/List;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/xmlpull/v1/XmlPullParser;",
            "JJ)",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/k$d;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    const-wide/16 v2, 0x0

    .line 10
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 15
    const/4 v12, 0x0

    .line 16
    move-wide v3, v2

    .line 17
    move-wide v5, v10

    .line 18
    move v2, v12

    .line 19
    move v7, v2

    .line 20
    :cond_0
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 23
    const-string v8, "S"

    .line 25
    invoke-static {v0, v8}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 28
    move-result v8

    .line 29
    if-eqz v8, :cond_6

    .line 31
    const/4 v13, 0x0

    .line 32
    const-string v8, "t"

    .line 34
    invoke-interface {v0, v13, v8}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    move-result-object v8

    .line 38
    if-nez v8, :cond_1

    .line 40
    move-wide v8, v10

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 45
    move-result-wide v8

    .line 46
    :goto_0
    if-eqz v2, :cond_2

    .line 48
    move-object v2, v1

    .line 49
    move-object/from16 v1, p0

    .line 51
    invoke-direct/range {v1 .. v9}, Landroidx/media3/exoplayer/dash/manifest/d;->b(Ljava/util/List;JJIJ)J

    .line 54
    move-result-wide v3

    .line 55
    move-object v1, v2

    .line 56
    :cond_2
    cmp-long v2, v8, v10

    .line 58
    if-eqz v2, :cond_3

    .line 60
    move-wide v3, v8

    .line 61
    :cond_3
    const-string v2, "d"

    .line 63
    invoke-interface {v0, v13, v2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    move-result-object v2

    .line 67
    if-nez v2, :cond_4

    .line 69
    move-wide v5, v10

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 74
    move-result-wide v5

    .line 75
    :goto_1
    const-string v2, "r"

    .line 77
    invoke-interface {v0, v13, v2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 80
    move-result-object v2

    .line 81
    if-nez v2, :cond_5

    .line 83
    move v7, v12

    .line 84
    goto :goto_2

    .line 85
    :cond_5
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 88
    move-result v2

    .line 89
    move v7, v2

    .line 90
    :goto_2
    const/4 v2, 0x1

    .line 91
    goto :goto_3

    .line 92
    :cond_6
    invoke-static {v0}, Landroidx/media3/exoplayer/dash/manifest/d;->w(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 95
    :goto_3
    const-string v8, "SegmentTimeline"

    .line 97
    invoke-static {v0, v8}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 100
    move-result v8

    .line 101
    if-eqz v8, :cond_0

    .line 103
    if-eqz v2, :cond_7

    .line 105
    const-wide/16 v17, 0x3e8

    .line 107
    move-wide/from16 v15, p2

    .line 109
    move-wide/from16 v13, p4

    .line 111
    invoke-static/range {v13 .. v18}, Landroidx/media3/common/util/r1;->l2(JJJ)J

    .line 114
    move-result-wide v8

    .line 115
    move-object/from16 v0, p0

    .line 117
    move-wide v2, v3

    .line 118
    move-wide v4, v5

    .line 119
    move v6, v7

    .line 120
    move-wide v7, v8

    .line 121
    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/dash/manifest/d;->b(Ljava/util/List;JJIJ)J

    .line 124
    :cond_7
    return-object v1
.end method

.method protected q0(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/i;
    .locals 2

    .prologue
    .line 1
    const-string v0, "media"

    .line 3
    const-string v1, "mediaRange"

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Landroidx/media3/exoplayer/dash/manifest/d;->g0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/i;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method protected r0(Ljava/lang/String;)I
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const-string v1, "forced_subtitle"

    .line 7
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_1

    .line 13
    const-string v1, "forced-subtitle"

    .line 15
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_1

    .line 21
    return v0

    .line 22
    :cond_1
    const/4 p1, 0x2

    .line 23
    return p1
.end method

.method protected s0(Ljava/util/List;)I
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    move-result v2

    .line 7
    if-ge v0, v2, :cond_1

    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/e;

    .line 15
    iget-object v3, v2, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 17
    const-string v4, "urn:mpeg:dash:role:2011"

    .line 19
    invoke-static {v4, v3}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 22
    move-result v3

    .line 23
    if-eqz v3, :cond_0

    .line 25
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 27
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/dash/manifest/d;->r0(Ljava/lang/String;)I

    .line 30
    move-result v2

    .line 31
    or-int/2addr v1, v2

    .line 32
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return v1
.end method

.method protected t0(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/l;
    .locals 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    const v3, -0x800001

    .line 11
    move-wide v4, v1

    .line 12
    move-wide v6, v4

    .line 13
    move-wide v8, v6

    .line 14
    move v10, v3

    .line 15
    move v11, v10

    .line 16
    :goto_0
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 19
    const-string v12, "Latency"

    .line 21
    invoke-static {v0, v12}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 24
    move-result v12

    .line 25
    const-string v13, "max"

    .line 27
    const-string v14, "min"

    .line 29
    const/4 v15, 0x0

    .line 30
    if-eqz v12, :cond_4

    .line 32
    const-string v4, "target"

    .line 34
    invoke-interface {v0, v15, v4}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 37
    move-result-object v4

    .line 38
    if-nez v4, :cond_0

    .line 40
    move-wide v4, v1

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 45
    move-result-wide v4

    .line 46
    :goto_1
    invoke-interface {v0, v15, v14}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    move-result-object v6

    .line 50
    if-nez v6, :cond_1

    .line 52
    move-wide v6, v1

    .line 53
    goto :goto_2

    .line 54
    :cond_1
    invoke-static {v6}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 57
    move-result-wide v6

    .line 58
    :goto_2
    invoke-interface {v0, v15, v13}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    move-result-object v8

    .line 62
    if-nez v8, :cond_2

    .line 64
    move-wide v8, v1

    .line 65
    goto :goto_3

    .line 66
    :cond_2
    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 69
    move-result-wide v8

    .line 70
    :cond_3
    :goto_3
    move-wide v13, v4

    .line 71
    move-wide v15, v6

    .line 72
    move-wide/from16 v17, v8

    .line 74
    move/from16 v19, v10

    .line 76
    move/from16 v20, v11

    .line 78
    goto :goto_5

    .line 79
    :cond_4
    const-string v12, "PlaybackRate"

    .line 81
    invoke-static {v0, v12}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 84
    move-result v12

    .line 85
    if-eqz v12, :cond_3

    .line 87
    invoke-interface {v0, v15, v14}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 90
    move-result-object v10

    .line 91
    if-nez v10, :cond_5

    .line 93
    move v10, v3

    .line 94
    goto :goto_4

    .line 95
    :cond_5
    invoke-static {v10}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 98
    move-result v10

    .line 99
    :goto_4
    invoke-interface {v0, v15, v13}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 102
    move-result-object v11

    .line 103
    if-nez v11, :cond_6

    .line 105
    move v11, v3

    .line 106
    goto :goto_3

    .line 107
    :cond_6
    invoke-static {v11}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 110
    move-result v11

    .line 111
    goto :goto_3

    .line 112
    :goto_5
    const-string v4, "ServiceDescription"

    .line 114
    invoke-static {v0, v4}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 117
    move-result v4

    .line 118
    if-eqz v4, :cond_7

    .line 120
    new-instance v12, Landroidx/media3/exoplayer/dash/manifest/l;

    .line 122
    invoke-direct/range {v12 .. v20}, Landroidx/media3/exoplayer/dash/manifest/l;-><init>(JJJFF)V

    .line 125
    return-object v12

    .line 126
    :cond_7
    move-wide v4, v13

    .line 127
    move-wide v6, v15

    .line 128
    move-wide/from16 v8, v17

    .line 130
    move/from16 v10, v19

    .line 132
    move/from16 v11, v20

    .line 134
    goto :goto_0
.end method

.method protected w0(Ljava/util/List;)Landroid/util/Pair;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/e;",
            ">;)",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_3

    .line 9
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v2

    .line 13
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/e;

    .line 15
    iget-object v3, v2, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 17
    const-string v4, "http://dashif.org/thumbnail_tile"

    .line 19
    invoke-static {v4, v3}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 22
    move-result v3

    .line 23
    if-nez v3, :cond_0

    .line 25
    const-string v3, "http://dashif.org/guidelines/thumbnail_tile"

    .line 27
    iget-object v4, v2, Landroidx/media3/exoplayer/dash/manifest/e;->a:Ljava/lang/String;

    .line 29
    invoke-static {v3, v4}, Lcom/google/common/base/c;->a(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 32
    move-result v3

    .line 33
    if-eqz v3, :cond_2

    .line 35
    :cond_0
    iget-object v2, v2, Landroidx/media3/exoplayer/dash/manifest/e;->b:Ljava/lang/String;

    .line 37
    if-eqz v2, :cond_2

    .line 39
    const-string v3, "x"

    .line 41
    invoke-static {v2, v3}, Landroidx/media3/common/util/r1;->z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 44
    move-result-object v2

    .line 45
    array-length v3, v2

    .line 46
    const/4 v4, 0x2

    .line 47
    if-eq v3, v4, :cond_1

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :try_start_0
    aget-object v3, v2, v0

    .line 52
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 55
    move-result v3

    .line 56
    const/4 v4, 0x1

    .line 57
    aget-object v2, v2, v4

    .line 59
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 62
    move-result v2

    .line 63
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    move-result-object v3

    .line 67
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    move-result-object v2

    .line 71
    invoke-static {v3, v2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 74
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 75
    return-object p1

    .line 76
    :catch_0
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    const/4 p1, 0x0

    .line 80
    return-object p1
.end method

.method public x(Landroid/net/Uri;Ljava/io/InputStream;)Landroidx/media3/exoplayer/dash/manifest/c;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/dash/manifest/d;->a:Lorg/xmlpull/v1/XmlPullParserFactory;

    .line 4
    invoke-virtual {v1}, Lorg/xmlpull/v1/XmlPullParserFactory;->newPullParser()Lorg/xmlpull/v1/XmlPullParser;

    .line 7
    move-result-object v1

    .line 8
    invoke-interface {v1, p2, v0}, Lorg/xmlpull/v1/XmlPullParser;->setInput(Ljava/io/InputStream;Ljava/lang/String;)V

    .line 11
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 14
    move-result p2

    .line 15
    const/4 v2, 0x2

    .line 16
    if-ne p2, v2, :cond_0

    .line 18
    const-string p2, "MPD"

    .line 20
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_0

    .line 30
    invoke-virtual {p0, v1, p1}, Landroidx/media3/exoplayer/dash/manifest/d;->b0(Lorg/xmlpull/v1/XmlPullParser;Landroid/net/Uri;)Landroidx/media3/exoplayer/dash/manifest/c;

    .line 33
    move-result-object p1

    .line 34
    return-object p1

    .line 35
    :catch_0
    move-exception p1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const-string p1, "inputStream does not contain a valid media presentation description"

    .line 39
    invoke-static {p1, v0}, Landroidx/media3/common/ParserException;->c(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 42
    move-result-object p1

    .line 43
    throw p1
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0

    .line 44
    :goto_0
    invoke-virtual {p1}, Lorg/xmlpull/v1/XmlPullParserException;->getDetail()Ljava/lang/Throwable;

    .line 47
    move-result-object p2

    .line 48
    instance-of p2, p2, Ljava/io/IOException;

    .line 50
    if-eqz p2, :cond_1

    .line 52
    invoke-virtual {p1}, Lorg/xmlpull/v1/XmlPullParserException;->getDetail()Ljava/lang/Throwable;

    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Ljava/io/IOException;

    .line 58
    throw p1

    .line 59
    :cond_1
    invoke-static {v0, p1}, Landroidx/media3/common/ParserException;->c(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 62
    move-result-object p1

    .line 63
    throw p1
.end method

.method protected x0(Ljava/lang/String;)I
    .locals 5
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    if-nez p1, :cond_0

    .line 6
    return v2

    .line 7
    :cond_0
    const/4 v3, -0x1

    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 11
    move-result v4

    .line 12
    packed-switch v4, :pswitch_data_0

    .line 15
    :pswitch_0
    goto :goto_0

    .line 16
    :pswitch_1
    const-string v4, "6"

    .line 18
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    move-result p1

    .line 22
    if-nez p1, :cond_1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move v3, v0

    .line 26
    goto :goto_0

    .line 27
    :pswitch_2
    const-string v4, "4"

    .line 29
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_2

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 v3, 0x3

    .line 37
    goto :goto_0

    .line 38
    :pswitch_3
    const-string v4, "3"

    .line 40
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_3

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    const/4 v3, 0x2

    .line 48
    goto :goto_0

    .line 49
    :pswitch_4
    const-string v4, "2"

    .line 51
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_4

    .line 57
    goto :goto_0

    .line 58
    :cond_4
    move v3, v1

    .line 59
    goto :goto_0

    .line 60
    :pswitch_5
    const-string v4, "1"

    .line 62
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_5

    .line 68
    goto :goto_0

    .line 69
    :cond_5
    move v3, v2

    .line 70
    :goto_0
    packed-switch v3, :pswitch_data_1

    .line 73
    return v2

    .line 74
    :pswitch_6
    return v1

    .line 75
    :pswitch_7
    const/16 p1, 0x8

    .line 77
    return p1

    .line 78
    :pswitch_8
    return v0

    .line 79
    :pswitch_9
    const/16 p1, 0x800

    .line 81
    return p1

    .line 82
    :pswitch_a
    const/16 p1, 0x200

    .line 84
    return p1

    .line 12
    :pswitch_data_0
    .packed-switch 0x31
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch

    .line 70
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch
.end method

.method protected y(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;JJJJJZ)Landroidx/media3/exoplayer/dash/manifest/a;
    .locals 45
    .param p3    # Landroidx/media3/exoplayer/dash/manifest/k;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/xmlpull/v1/XmlPullParser;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/dash/manifest/b;",
            ">;",
            "Landroidx/media3/exoplayer/dash/manifest/k;",
            "JJJJJZ)",
            "Landroidx/media3/exoplayer/dash/manifest/a;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const-string v2, "id"

    .line 7
    const-wide/16 v3, -0x1

    .line 9
    invoke-static {v1, v2, v3, v4}, Landroidx/media3/exoplayer/dash/manifest/d;->a0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;J)J

    .line 12
    move-result-wide v30

    .line 13
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->G(Lorg/xmlpull/v1/XmlPullParser;)I

    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x0

    .line 18
    const-string v4, "mimeType"

    .line 20
    invoke-interface {v1, v3, v4}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 23
    move-result-object v4

    .line 24
    const-string v5, "codecs"

    .line 26
    invoke-interface {v1, v3, v5}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    move-result-object v5

    .line 30
    const-string v6, "scte214:supplementalCodecs"

    .line 32
    invoke-interface {v1, v3, v6}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 35
    move-result-object v6

    .line 36
    const-string v7, "scte214:supplementalProfiles"

    .line 38
    invoke-interface {v1, v3, v7}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 41
    move-result-object v7

    .line 42
    const-string v8, "width"

    .line 44
    invoke-interface {v1, v3, v8}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 47
    move-result-object v8

    .line 48
    if-nez v8, :cond_0

    .line 50
    const/4 v8, -0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 55
    move-result v8

    .line 56
    :goto_0
    const-string v10, "height"

    .line 58
    invoke-interface {v1, v3, v10}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    move-result-object v10

    .line 62
    if-nez v10, :cond_1

    .line 64
    const/4 v10, -0x1

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    invoke-static {v10}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 69
    move-result v10

    .line 70
    :goto_1
    const/high16 v11, -0x40800000    # -1.0f

    .line 72
    invoke-static {v1, v11}, Landroidx/media3/exoplayer/dash/manifest/d;->V(Lorg/xmlpull/v1/XmlPullParser;F)F

    .line 75
    move-result v11

    .line 76
    const-string v12, "audioSamplingRate"

    .line 78
    invoke-interface {v1, v3, v12}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 81
    move-result-object v12

    .line 82
    if-nez v12, :cond_2

    .line 84
    const/4 v12, -0x1

    .line 85
    goto :goto_2

    .line 86
    :cond_2
    invoke-static {v12}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 89
    move-result v12

    .line 90
    :goto_2
    const-string v13, "lang"

    .line 92
    invoke-interface {v1, v3, v13}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 95
    move-result-object v14

    .line 96
    const-string v15, "label"

    .line 98
    invoke-interface {v1, v3, v15}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 101
    move-result-object v32

    .line 102
    new-instance v15, Ljava/util/ArrayList;

    .line 104
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 107
    new-instance v3, Ljava/util/ArrayList;

    .line 109
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 112
    move/from16 v17, v2

    .line 114
    new-instance v2, Ljava/util/ArrayList;

    .line 116
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 119
    move-object/from16 v18, v15

    .line 121
    new-instance v15, Ljava/util/ArrayList;

    .line 123
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 126
    move-object/from16 v19, v14

    .line 128
    new-instance v14, Ljava/util/ArrayList;

    .line 130
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 133
    new-instance v9, Ljava/util/ArrayList;

    .line 135
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 138
    move-object/from16 v21, v2

    .line 140
    new-instance v2, Ljava/util/ArrayList;

    .line 142
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 145
    move-object/from16 v22, v4

    .line 147
    new-instance v4, Ljava/util/ArrayList;

    .line 149
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 152
    move-object/from16 v23, v4

    .line 154
    new-instance v4, Ljava/util/ArrayList;

    .line 156
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 159
    const/16 v33, 0x0

    .line 161
    move-wide/from16 v25, p8

    .line 163
    move-object/from16 v20, v7

    .line 165
    move/from16 v24, v8

    .line 167
    move/from16 v27, v10

    .line 169
    move/from16 v28, v11

    .line 171
    move/from16 v8, v17

    .line 173
    move-object/from16 v10, v19

    .line 175
    move/from16 v34, v33

    .line 177
    const/4 v11, -0x1

    .line 178
    const/16 v35, 0x0

    .line 180
    move-object/from16 v17, p3

    .line 182
    move-object/from16 v19, v6

    .line 184
    move-wide/from16 v6, p6

    .line 186
    :goto_3
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 189
    move/from16 p3, v11

    .line 191
    const-string v11, "BaseURL"

    .line 193
    invoke-static {v1, v11}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 196
    move-result v11

    .line 197
    if-eqz v11, :cond_4

    .line 199
    if-nez v34, :cond_3

    .line 201
    invoke-virtual {v0, v1, v6, v7}, Landroidx/media3/exoplayer/dash/manifest/d;->B(Lorg/xmlpull/v1/XmlPullParser;J)J

    .line 204
    move-result-wide v6

    .line 205
    const/16 v34, 0x1

    .line 207
    :cond_3
    move-object/from16 v11, p2

    .line 209
    move-wide/from16 p6, v6

    .line 211
    move/from16 v6, p14

    .line 213
    invoke-virtual {v0, v1, v11, v6}, Landroidx/media3/exoplayer/dash/manifest/d;->C(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/List;Z)Ljava/util/List;

    .line 216
    move-result-object v7

    .line 217
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 220
    move-object/from16 p9, v18

    .line 222
    move-object/from16 v18, v9

    .line 224
    move-object/from16 v9, p9

    .line 226
    move/from16 v11, p3

    .line 228
    move-wide/from16 v6, p6

    .line 230
    move-object/from16 v39, v3

    .line 232
    move-object/from16 v42, v4

    .line 234
    move-object/from16 v37, v13

    .line 236
    move-object/from16 v16, v15

    .line 238
    move-object/from16 v4, v17

    .line 240
    move-object/from16 p9, v23

    .line 242
    const/16 v36, 0x0

    .line 244
    move-object v3, v2

    .line 245
    move v15, v12

    .line 246
    :goto_4
    move-object/from16 v17, v14

    .line 248
    move-object/from16 v2, v21

    .line 250
    :goto_5
    move-object v14, v5

    .line 251
    goto/16 :goto_d

    .line 253
    :cond_4
    move-object/from16 v11, p2

    .line 255
    move-wide/from16 v36, v6

    .line 257
    move/from16 v6, p14

    .line 259
    const-string v7, "ContentProtection"

    .line 261
    invoke-static {v1, v7}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 264
    move-result v7

    .line 265
    if-eqz v7, :cond_7

    .line 267
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->F(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/Pair;

    .line 270
    move-result-object v7

    .line 271
    move-object/from16 v29, v4

    .line 273
    iget-object v4, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 275
    if-eqz v4, :cond_5

    .line 277
    move-object/from16 v35, v4

    .line 279
    check-cast v35, Ljava/lang/String;

    .line 281
    :cond_5
    iget-object v4, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 283
    if-eqz v4, :cond_6

    .line 285
    check-cast v4, Landroidx/media3/common/DrmInitData$SchemeData;

    .line 287
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 290
    :cond_6
    move-object/from16 p9, v18

    .line 292
    move-object/from16 v18, v9

    .line 294
    move-object/from16 v9, p9

    .line 296
    move/from16 v11, p3

    .line 298
    move-object/from16 v39, v3

    .line 300
    move-object/from16 v16, v15

    .line 302
    move-object/from16 v4, v17

    .line 304
    move-object/from16 p9, v23

    .line 306
    move-object/from16 v42, v29

    .line 308
    move-wide/from16 v6, v36

    .line 310
    const/16 v36, 0x0

    .line 312
    move-object v3, v2

    .line 313
    move v15, v12

    .line 314
    move-object/from16 v37, v13

    .line 316
    goto :goto_4

    .line 317
    :cond_7
    move-object/from16 v29, v4

    .line 319
    const-string v4, "ContentComponent"

    .line 321
    invoke-static {v1, v4}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 324
    move-result v4

    .line 325
    if-eqz v4, :cond_8

    .line 327
    const/4 v4, 0x0

    .line 328
    invoke-interface {v1, v4, v13}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 331
    move-result-object v7

    .line 332
    invoke-static {v10, v7}, Landroidx/media3/exoplayer/dash/manifest/d;->q(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 335
    move-result-object v7

    .line 336
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->G(Lorg/xmlpull/v1/XmlPullParser;)I

    .line 339
    move-result v10

    .line 340
    invoke-static {v8, v10}, Landroidx/media3/exoplayer/dash/manifest/d;->p(II)I

    .line 343
    move-result v8

    .line 344
    move-object/from16 p9, v18

    .line 346
    move-object/from16 v18, v9

    .line 348
    move-object/from16 v9, p9

    .line 350
    move/from16 v11, p3

    .line 352
    move-object/from16 v39, v3

    .line 354
    move-object v10, v7

    .line 355
    :goto_6
    move-object/from16 v16, v15

    .line 357
    move-object/from16 p9, v23

    .line 359
    move-object/from16 v42, v29

    .line 361
    move-wide/from16 v6, v36

    .line 363
    move-object v3, v2

    .line 364
    move-object/from16 v36, v4

    .line 366
    move v15, v12

    .line 367
    move-object/from16 v37, v13

    .line 369
    move-object/from16 v4, v17

    .line 371
    move-object/from16 v2, v21

    .line 373
    move-object/from16 v17, v14

    .line 375
    goto :goto_5

    .line 376
    :cond_8
    const/4 v4, 0x0

    .line 377
    const-string v7, "Role"

    .line 379
    invoke-static {v1, v7}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 382
    move-result v16

    .line 383
    if-eqz v16, :cond_9

    .line 385
    invoke-static {v1, v7}, Landroidx/media3/exoplayer/dash/manifest/d;->I(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    .line 388
    move-result-object v7

    .line 389
    invoke-virtual {v14, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 392
    :goto_7
    move-wide/from16 v43, v36

    .line 394
    move-object/from16 v36, v4

    .line 396
    move-object/from16 v4, v17

    .line 398
    move-object/from16 v17, v14

    .line 400
    move-object v14, v5

    .line 401
    move-wide/from16 v5, v25

    .line 403
    move/from16 v25, v8

    .line 405
    move-wide/from16 v7, v43

    .line 407
    move-object/from16 p9, v18

    .line 409
    move-object/from16 v18, v9

    .line 411
    move-object/from16 v9, p9

    .line 413
    move-object/from16 v39, v3

    .line 415
    move-object/from16 v37, v13

    .line 417
    move-object/from16 v16, v15

    .line 419
    move-object/from16 p9, v23

    .line 421
    move-object/from16 v42, v29

    .line 423
    move/from16 v23, p3

    .line 425
    move-object v3, v2

    .line 426
    move v15, v12

    .line 427
    move-object/from16 v2, v21

    .line 429
    move-object/from16 v21, v10

    .line 431
    goto/16 :goto_c

    .line 433
    :cond_9
    const-string v7, "AudioChannelConfiguration"

    .line 435
    invoke-static {v1, v7}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 438
    move-result v7

    .line 439
    if-eqz v7, :cond_a

    .line 441
    invoke-virtual {v0, v1, v5}, Landroidx/media3/exoplayer/dash/manifest/d;->A(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)I

    .line 444
    move-result v7

    .line 445
    move-object/from16 p9, v18

    .line 447
    move-object/from16 v18, v9

    .line 449
    move-object/from16 v9, p9

    .line 451
    move-object/from16 v39, v3

    .line 453
    move v11, v7

    .line 454
    goto :goto_6

    .line 455
    :cond_a
    const-string v7, "Accessibility"

    .line 457
    invoke-static {v1, v7}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 460
    move-result v16

    .line 461
    if-eqz v16, :cond_b

    .line 463
    invoke-static {v1, v7}, Landroidx/media3/exoplayer/dash/manifest/d;->I(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    .line 466
    move-result-object v7

    .line 467
    invoke-virtual {v15, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 470
    goto :goto_7

    .line 471
    :cond_b
    const-string v7, "EssentialProperty"

    .line 473
    invoke-static {v1, v7}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 476
    move-result v16

    .line 477
    if-eqz v16, :cond_c

    .line 479
    invoke-static {v1, v7}, Landroidx/media3/exoplayer/dash/manifest/d;->I(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    .line 482
    move-result-object v7

    .line 483
    invoke-virtual {v9, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 486
    goto :goto_7

    .line 487
    :cond_c
    const-string v7, "SupplementalProperty"

    .line 489
    invoke-static {v1, v7}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 492
    move-result v16

    .line 493
    if-eqz v16, :cond_d

    .line 495
    invoke-static {v1, v7}, Landroidx/media3/exoplayer/dash/manifest/d;->I(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    .line 498
    move-result-object v7

    .line 499
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 502
    goto :goto_7

    .line 503
    :cond_d
    const-string v7, "Representation"

    .line 505
    invoke-static {v1, v7}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 508
    move-result v7

    .line 509
    if-eqz v7, :cond_f

    .line 511
    invoke-virtual/range {v29 .. v29}, Ljava/util/ArrayList;->isEmpty()Z

    .line 514
    move-result v7

    .line 515
    move-object/from16 v39, v3

    .line 517
    if-nez v7, :cond_e

    .line 519
    move-object/from16 v3, v29

    .line 521
    move-object/from16 v42, v3

    .line 523
    move/from16 v11, p3

    .line 525
    move-object/from16 v16, v9

    .line 527
    move-object/from16 v38, v18

    .line 529
    move-object/from16 v7, v20

    .line 531
    move-object/from16 v40, v21

    .line 533
    move-object/from16 v41, v23

    .line 535
    move/from16 v9, v27

    .line 537
    :goto_8
    move/from16 v29, v6

    .line 539
    move-object/from16 v18, v17

    .line 541
    move-object/from16 v6, v19

    .line 543
    move-wide/from16 v19, p10

    .line 545
    move-object/from16 v17, v2

    .line 547
    move-object v2, v1

    .line 548
    move-object v1, v0

    .line 549
    move v0, v8

    .line 550
    move/from16 v8, v24

    .line 552
    move-wide/from16 v23, v36

    .line 554
    move-object/from16 v36, v4

    .line 556
    move-object/from16 v37, v13

    .line 558
    move-object/from16 v4, v22

    .line 560
    move-wide/from16 v21, p4

    .line 562
    move-object v13, v10

    .line 563
    move/from16 v10, v28

    .line 565
    move-wide/from16 v27, p12

    .line 567
    goto :goto_9

    .line 568
    :cond_e
    move-object v3, v11

    .line 569
    move-object/from16 v42, v29

    .line 571
    move-object/from16 v16, v9

    .line 573
    move-object/from16 v38, v18

    .line 575
    move-object/from16 v7, v20

    .line 577
    move-object/from16 v40, v21

    .line 579
    move-object/from16 v41, v23

    .line 581
    move/from16 v9, v27

    .line 583
    move/from16 v11, p3

    .line 585
    goto :goto_8

    .line 586
    :goto_9
    invoke-virtual/range {v1 .. v29}, Landroidx/media3/exoplayer/dash/manifest/d;->h0(Lorg/xmlpull/v1/XmlPullParser;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIFIILjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/media3/exoplayer/dash/manifest/k;JJJJJZ)Landroidx/media3/exoplayer/dash/manifest/d$a;

    .line 589
    move-result-object v3

    .line 590
    move-object/from16 v22, v4

    .line 592
    move-object/from16 v19, v6

    .line 594
    move-object/from16 v20, v7

    .line 596
    move/from16 v27, v9

    .line 598
    move/from16 v28, v10

    .line 600
    move-object/from16 v21, v13

    .line 602
    move-object/from16 v13, v17

    .line 604
    move-object/from16 v4, v18

    .line 606
    move-object/from16 v17, v14

    .line 608
    move-object/from16 v18, v16

    .line 610
    move-object v14, v5

    .line 611
    move-object/from16 v16, v15

    .line 613
    move-wide/from16 v5, v25

    .line 615
    move v15, v12

    .line 616
    move-wide/from16 v43, v23

    .line 618
    move/from16 v24, v8

    .line 620
    move/from16 v23, v11

    .line 622
    move-wide/from16 v7, v43

    .line 624
    iget-object v9, v3, Landroidx/media3/exoplayer/dash/manifest/d$a;->a:Landroidx/media3/common/m0;

    .line 626
    iget-object v9, v9, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 628
    invoke-static {v9}, Landroidx/media3/common/h1;->n(Ljava/lang/String;)I

    .line 631
    move-result v9

    .line 632
    invoke-static {v0, v9}, Landroidx/media3/exoplayer/dash/manifest/d;->p(II)I

    .line 635
    move-result v0

    .line 636
    move-object/from16 v9, v41

    .line 638
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 641
    move-object v1, v2

    .line 642
    move-wide v6, v7

    .line 643
    move-object/from16 p9, v9

    .line 645
    move-object v3, v13

    .line 646
    move-object/from16 v10, v21

    .line 648
    :goto_a
    move-object/from16 v9, v38

    .line 650
    move-object/from16 v2, v40

    .line 652
    move v8, v0

    .line 653
    goto/16 :goto_d

    .line 655
    :cond_f
    move-object v6, v1

    .line 656
    move-object v1, v0

    .line 657
    move v0, v8

    .line 658
    move-wide/from16 v7, v36

    .line 660
    move-object/from16 v37, v13

    .line 662
    move-object v13, v2

    .line 663
    move-object v2, v6

    .line 664
    move-object/from16 v39, v3

    .line 666
    move-object/from16 v36, v4

    .line 668
    move-object/from16 v16, v15

    .line 670
    move-object/from16 v4, v17

    .line 672
    move-object/from16 v38, v18

    .line 674
    move-object/from16 v40, v21

    .line 676
    move-object/from16 v42, v29

    .line 678
    move-object/from16 v18, v9

    .line 680
    move-object/from16 v21, v10

    .line 682
    move v15, v12

    .line 683
    move-object/from16 v17, v14

    .line 685
    move-object/from16 v9, v23

    .line 687
    move/from16 v23, p3

    .line 689
    move-object v14, v5

    .line 690
    move-wide/from16 v5, v25

    .line 692
    const-string v3, "SegmentBase"

    .line 694
    invoke-static {v2, v3}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 697
    move-result v3

    .line 698
    if-eqz v3, :cond_10

    .line 700
    move-object v3, v4

    .line 701
    check-cast v3, Landroidx/media3/exoplayer/dash/manifest/k$e;

    .line 703
    invoke-virtual {v1, v2, v3}, Landroidx/media3/exoplayer/dash/manifest/d;->m0(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/exoplayer/dash/manifest/k$e;)Landroidx/media3/exoplayer/dash/manifest/k$e;

    .line 706
    move-result-object v3

    .line 707
    move-object v1, v2

    .line 708
    move-object v4, v3

    .line 709
    move-wide/from16 v25, v5

    .line 711
    move-wide v6, v7

    .line 712
    move-object/from16 p9, v9

    .line 714
    move-object v3, v13

    .line 715
    move-object/from16 v10, v21

    .line 717
    move/from16 v11, v23

    .line 719
    goto :goto_a

    .line 720
    :cond_10
    const-string v3, "SegmentList"

    .line 722
    invoke-static {v2, v3}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 725
    move-result v3

    .line 726
    if-eqz v3, :cond_11

    .line 728
    move-object/from16 v41, v9

    .line 730
    invoke-virtual {v1, v2, v5, v6}, Landroidx/media3/exoplayer/dash/manifest/d;->B(Lorg/xmlpull/v1/XmlPullParser;J)J

    .line 733
    move-result-wide v9

    .line 734
    move-object v2, v4

    .line 735
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/k$b;

    .line 737
    move-wide/from16 v5, p4

    .line 739
    move-wide/from16 v3, p10

    .line 741
    move-wide/from16 v11, p12

    .line 743
    move/from16 v25, v0

    .line 745
    move-object v0, v1

    .line 746
    move-object/from16 p9, v41

    .line 748
    move-object/from16 v1, p1

    .line 750
    invoke-virtual/range {v0 .. v12}, Landroidx/media3/exoplayer/dash/manifest/d;->n0(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/exoplayer/dash/manifest/k$b;JJJJJ)Landroidx/media3/exoplayer/dash/manifest/k$b;

    .line 753
    move-result-object v2

    .line 754
    move-object v4, v2

    .line 755
    move-wide v6, v7

    .line 756
    move-object v3, v13

    .line 757
    move/from16 v11, v23

    .line 759
    move/from16 v8, v25

    .line 761
    move-object/from16 v2, v40

    .line 763
    move-wide/from16 v25, v9

    .line 765
    move-object/from16 v10, v21

    .line 767
    move-object/from16 v9, v38

    .line 769
    goto/16 :goto_d

    .line 771
    :cond_11
    move/from16 v25, v0

    .line 773
    move-object v0, v1

    .line 774
    move-object v1, v2

    .line 775
    move-object/from16 p9, v9

    .line 777
    const-string v2, "SegmentTemplate"

    .line 779
    invoke-static {v1, v2}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 782
    move-result v2

    .line 783
    if-eqz v2, :cond_12

    .line 785
    invoke-virtual {v0, v1, v5, v6}, Landroidx/media3/exoplayer/dash/manifest/d;->B(Lorg/xmlpull/v1/XmlPullParser;J)J

    .line 788
    move-result-wide v10

    .line 789
    move-object v2, v4

    .line 790
    check-cast v2, Landroidx/media3/exoplayer/dash/manifest/k$c;

    .line 792
    move-wide/from16 v4, p10

    .line 794
    move-wide v8, v7

    .line 795
    move-object v3, v13

    .line 796
    move-wide/from16 v6, p4

    .line 798
    move-wide/from16 v12, p12

    .line 800
    invoke-virtual/range {v0 .. v13}, Landroidx/media3/exoplayer/dash/manifest/d;->o0(Lorg/xmlpull/v1/XmlPullParser;Landroidx/media3/exoplayer/dash/manifest/k$c;Ljava/util/List;JJJJJ)Landroidx/media3/exoplayer/dash/manifest/k$c;

    .line 803
    move-result-object v2

    .line 804
    move-wide v7, v8

    .line 805
    move-object v4, v2

    .line 806
    move-wide v6, v7

    .line 807
    move/from16 v8, v25

    .line 809
    move-object/from16 v9, v38

    .line 811
    move-object/from16 v2, v40

    .line 813
    move-wide/from16 v25, v10

    .line 815
    :goto_b
    move-object/from16 v10, v21

    .line 817
    move/from16 v11, v23

    .line 819
    goto :goto_d

    .line 820
    :cond_12
    move-object v3, v13

    .line 821
    const-string v0, "InbandEventStream"

    .line 823
    invoke-static {v1, v0}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 826
    move-result v2

    .line 827
    if-eqz v2, :cond_13

    .line 829
    invoke-static {v1, v0}, Landroidx/media3/exoplayer/dash/manifest/d;->I(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/e;

    .line 832
    move-result-object v0

    .line 833
    move-object/from16 v2, v40

    .line 835
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 838
    move-object/from16 v9, v38

    .line 840
    goto :goto_c

    .line 841
    :cond_13
    move-object/from16 v2, v40

    .line 843
    const-string v0, "Label"

    .line 845
    invoke-static {v1, v0}, Landroidx/media3/common/util/d2;->f(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 848
    move-result v0

    .line 849
    if-eqz v0, :cond_14

    .line 851
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->Y(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/common/y0;

    .line 854
    move-result-object v0

    .line 855
    move-object/from16 v9, v38

    .line 857
    invoke-virtual {v9, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 860
    goto :goto_c

    .line 861
    :cond_14
    move-object/from16 v9, v38

    .line 863
    invoke-interface {v1}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 866
    move-result v0

    .line 867
    const/4 v10, 0x2

    .line 868
    if-ne v0, v10, :cond_15

    .line 870
    invoke-virtual/range {p0 .. p1}, Landroidx/media3/exoplayer/dash/manifest/d;->z(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 873
    :cond_15
    :goto_c
    move-wide v10, v7

    .line 874
    move/from16 v8, v25

    .line 876
    move-wide/from16 v25, v5

    .line 878
    move-wide v6, v10

    .line 879
    goto :goto_b

    .line 880
    :goto_d
    const-string v0, "AdaptationSet"

    .line 882
    invoke-static {v1, v0}, Landroidx/media3/common/util/d2;->d(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;)Z

    .line 885
    move-result v0

    .line 886
    if-eqz v0, :cond_17

    .line 888
    new-instance v0, Ljava/util/ArrayList;

    .line 890
    invoke-virtual/range {p9 .. p9}, Ljava/util/ArrayList;->size()I

    .line 893
    move-result v1

    .line 894
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 897
    move/from16 v1, v33

    .line 899
    :goto_e
    invoke-virtual/range {p9 .. p9}, Ljava/util/ArrayList;->size()I

    .line 902
    move-result v4

    .line 903
    if-ge v1, v4, :cond_16

    .line 905
    move-object/from16 v5, p9

    .line 907
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 910
    move-result-object v4

    .line 911
    check-cast v4, Landroidx/media3/exoplayer/dash/manifest/d$a;

    .line 913
    move-object/from16 p1, p0

    .line 915
    move-object/from16 p7, v2

    .line 917
    move-object/from16 p2, v4

    .line 919
    move-object/from16 p4, v9

    .line 921
    move-object/from16 p3, v32

    .line 923
    move-object/from16 p5, v35

    .line 925
    move-object/from16 p6, v39

    .line 927
    invoke-virtual/range {p1 .. p7}, Landroidx/media3/exoplayer/dash/manifest/d;->j(Landroidx/media3/exoplayer/dash/manifest/d$a;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)Landroidx/media3/exoplayer/dash/manifest/j;

    .line 930
    move-result-object v2

    .line 931
    move-object/from16 v9, p3

    .line 933
    move-object/from16 v38, p4

    .line 935
    move-object/from16 v21, p7

    .line 937
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 940
    add-int/lit8 v1, v1, 0x1

    .line 942
    move-object/from16 v32, v9

    .line 944
    move-object/from16 v2, v21

    .line 946
    move-object/from16 v9, v38

    .line 948
    goto :goto_e

    .line 949
    :cond_16
    move-object/from16 p1, p0

    .line 951
    move-object/from16 p5, v0

    .line 953
    move-object/from16 p8, v3

    .line 955
    move/from16 p4, v8

    .line 957
    move-object/from16 p6, v16

    .line 959
    move-object/from16 p7, v18

    .line 961
    move-wide/from16 p2, v30

    .line 963
    invoke-virtual/range {p1 .. p8}, Landroidx/media3/exoplayer/dash/manifest/d;->c(JILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Landroidx/media3/exoplayer/dash/manifest/a;

    .line 966
    move-result-object v0

    .line 967
    return-object v0

    .line 968
    :cond_17
    move-object/from16 v0, v18

    .line 970
    move-object/from16 v18, v9

    .line 972
    move-object v9, v0

    .line 973
    move-object/from16 v0, p0

    .line 975
    move-object/from16 v23, p9

    .line 977
    move-object/from16 v21, v2

    .line 979
    move-object v2, v3

    .line 980
    move-object v5, v14

    .line 981
    move v12, v15

    .line 982
    move-object/from16 v15, v16

    .line 984
    move-object/from16 v14, v17

    .line 986
    move-object/from16 v13, v37

    .line 988
    move-object/from16 v3, v39

    .line 990
    move-object/from16 v17, v4

    .line 992
    move-object/from16 v4, v42

    .line 994
    goto/16 :goto_3
.end method

.method protected y0(Lorg/xmlpull/v1/XmlPullParser;Ljava/lang/String;Landroidx/media3/exoplayer/dash/manifest/n;)Landroidx/media3/exoplayer/dash/manifest/n;
    .locals 1
    .param p3    # Landroidx/media3/exoplayer/dash/manifest/n;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0, p2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 5
    move-result-object p1

    .line 6
    if-eqz p1, :cond_0

    .line 8
    invoke-static {p1}, Landroidx/media3/exoplayer/dash/manifest/n;->b(Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/n;

    .line 11
    move-result-object p1

    .line 12
    return-object p1

    .line 13
    :cond_0
    return-object p3
.end method

.method protected z(Lorg/xmlpull/v1/XmlPullParser;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/xmlpull/v1/XmlPullParserException;,
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/exoplayer/dash/manifest/d;->w(Lorg/xmlpull/v1/XmlPullParser;)V

    .line 4
    return-void
.end method

.method protected z0(Lorg/xmlpull/v1/XmlPullParser;)Landroidx/media3/exoplayer/dash/manifest/o;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "schemeIdUri"

    .line 4
    invoke-interface {p1, v0, v1}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    move-result-object v1

    .line 8
    const-string v2, "value"

    .line 10
    invoke-interface {p1, v0, v2}, Lorg/xmlpull/v1/XmlPullParser;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0, v1, p1}, Landroidx/media3/exoplayer/dash/manifest/d;->o(Ljava/lang/String;Ljava/lang/String;)Landroidx/media3/exoplayer/dash/manifest/o;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
