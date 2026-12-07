.class public final Landroidx/media3/exoplayer/upstream/contentsteering/d;
.super Ljava/lang/Object;
.source "SteeringManifestParser.java"

# interfaces
.implements Landroidx/media3/exoplayer/upstream/p$a;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/upstream/contentsteering/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/media3/exoplayer/upstream/p$a<",
        "Landroidx/media3/exoplayer/upstream/contentsteering/a;",
        ">;"
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;

.field private static final b:Ljava/lang/String;

.field private static final c:Ljava/lang/String;

.field private static final d:Ljava/lang/String;

.field private static final e:Ljava/lang/String;

.field private static final f:Ljava/lang/String;

.field private static final g:Ljava/lang/String;

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/lang/String;

.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;

.field private static final l:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "VERSION"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/d;->a:Ljava/lang/String;

    const-string v0, "TTL"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/d;->b:Ljava/lang/String;

    const-string v0, "RELOAD-URI"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/d;->c:Ljava/lang/String;

    const-string v0, "PATHWAY-PRIORITY"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/d;->d:Ljava/lang/String;

    const-string v0, "PATHWAY-CLONES"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/d;->e:Ljava/lang/String;

    const-string v0, "BASE-ID"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/d;->f:Ljava/lang/String;

    const-string v0, "ID"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/d;->g:Ljava/lang/String;

    const-string v0, "URI-REPLACEMENT"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/d;->h:Ljava/lang/String;

    const-string v0, "HOST"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/d;->i:Ljava/lang/String;

    const-string v0, "PARAMS"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/d;->j:Ljava/lang/String;

    const-string v0, "PER-VARIANT-URIS"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/d;->k:Ljava/lang/String;

    const-string v0, "PER-RENDITION-URIS"

    sput-object v0, Landroidx/media3/exoplayer/upstream/contentsteering/d;->l:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic b(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method private static d(Landroid/util/JsonReader;Landroidx/media3/exoplayer/upstream/contentsteering/d$a;Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/util/JsonReader;",
            "Landroidx/media3/exoplayer/upstream/contentsteering/d$a<",
            "TT;>;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "TT;>;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 4
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_1

    .line 10
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 17
    move-result-object v1

    .line 18
    sget-object v2, Landroid/util/JsonToken;->STRING:Landroid/util/JsonToken;

    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 26
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 29
    move-result-object v1

    .line 30
    invoke-interface {p1, v1}, Landroidx/media3/exoplayer/upstream/contentsteering/d$a;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    invoke-interface {p2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 45
    return-void
.end method

.method private static e(Landroid/util/JsonReader;)Landroidx/media3/exoplayer/upstream/contentsteering/a$a;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 4
    const/4 v0, 0x0

    .line 5
    move-object v1, v0

    .line 6
    move-object v2, v1

    .line 7
    move-object v3, v2

    .line 8
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 11
    move-result v4

    .line 12
    if-eqz v4, :cond_3

    .line 14
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 17
    move-result-object v4

    .line 18
    const-string v5, "BASE-ID"

    .line 20
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result v5

    .line 24
    if-eqz v5, :cond_0

    .line 26
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 29
    move-result-object v5

    .line 30
    sget-object v6, Landroid/util/JsonToken;->STRING:Landroid/util/JsonToken;

    .line 32
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_0

    .line 38
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 41
    move-result-object v1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const-string v5, "ID"

    .line 45
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_1

    .line 51
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 54
    move-result-object v5

    .line 55
    sget-object v6, Landroid/util/JsonToken;->STRING:Landroid/util/JsonToken;

    .line 57
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_1

    .line 63
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 66
    move-result-object v2

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const-string v5, "URI-REPLACEMENT"

    .line 70
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    move-result v4

    .line 74
    if-eqz v4, :cond_2

    .line 76
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 79
    move-result-object v4

    .line 80
    sget-object v5, Landroid/util/JsonToken;->BEGIN_OBJECT:Landroid/util/JsonToken;

    .line 82
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_2

    .line 88
    invoke-static {p0}, Landroidx/media3/exoplayer/upstream/contentsteering/d;->h(Landroid/util/JsonReader;)Landroidx/media3/exoplayer/upstream/contentsteering/a$b;

    .line 91
    move-result-object v3

    .line 92
    goto :goto_0

    .line 93
    :cond_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 96
    goto :goto_0

    .line 97
    :cond_3
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 100
    if-eqz v1, :cond_6

    .line 102
    if-eqz v2, :cond_5

    .line 104
    if-eqz v3, :cond_4

    .line 106
    new-instance p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;

    .line 108
    invoke-direct {p0, v1, v2, v3}, Landroidx/media3/exoplayer/upstream/contentsteering/a$a;-><init>(Ljava/lang/String;Ljava/lang/String;Landroidx/media3/exoplayer/upstream/contentsteering/a$b;)V

    .line 111
    return-object p0

    .line 112
    :cond_4
    const-string p0, "URI-REPLACEMENT field is missing in a PATHWAY-CLONE object"

    .line 114
    invoke-static {p0, v0}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 117
    move-result-object p0

    .line 118
    throw p0

    .line 119
    :cond_5
    const-string p0, "ID field is missing in a PATHWAY-CLONE object"

    .line 121
    invoke-static {p0, v0}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 124
    move-result-object p0

    .line 125
    throw p0

    .line 126
    :cond_6
    const-string p0, "BASE-ID field is missing in a PATHWAY-CLONE object"

    .line 128
    invoke-static {p0, v0}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 131
    move-result-object p0

    .line 132
    throw p0
.end method

.method private static f(Landroid/util/JsonReader;Lcom/google/common/collect/k6$a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/JsonReader;",
            "Lcom/google/common/collect/k6$a<",
            "Landroidx/media3/exoplayer/upstream/contentsteering/a$a;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginArray()V

    .line 4
    const/4 v0, 0x0

    .line 5
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_1

    .line 11
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Landroid/util/JsonToken;->BEGIN_OBJECT:Landroid/util/JsonToken;

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 23
    invoke-static {p0}, Landroidx/media3/exoplayer/upstream/contentsteering/d;->e(Landroid/util/JsonReader;)Landroidx/media3/exoplayer/upstream/contentsteering/a$a;

    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {p1, v0}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 30
    const/4 v0, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->endArray()V

    .line 39
    if-eqz v0, :cond_2

    .line 41
    return-void

    .line 42
    :cond_2
    const-string p0, "The PATHWAY-CLONES array is present but empty"

    .line 44
    const/4 p1, 0x0

    .line 45
    invoke-static {p0, p1}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 48
    move-result-object p0

    .line 49
    throw p0
.end method

.method private static g(Landroid/util/JsonReader;Lcom/google/common/collect/k6$a;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/JsonReader;",
            "Lcom/google/common/collect/k6$a<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginArray()V

    .line 9
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_2

    .line 16
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 19
    move-result-object v1

    .line 20
    sget-object v3, Landroid/util/JsonToken;->STRING:Landroid/util/JsonToken;

    .line 22
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 28
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 38
    invoke-virtual {p1, v1}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 44
    const-string p1, "The pathway ID ("

    .line 46
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 49
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    const-string p1, ") appears more than once in the PATHWAY-PRIORITY array"

    .line 54
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    move-result-object p0

    .line 61
    invoke-static {p0, v2}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 64
    move-result-object p0

    .line 65
    throw p0

    .line 66
    :cond_1
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    invoke-virtual {p0}, Landroid/util/JsonReader;->endArray()V

    .line 73
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 76
    move-result p0

    .line 77
    if-nez p0, :cond_3

    .line 79
    return-void

    .line 80
    :cond_3
    const-string p0, "The PATHWAY-PRIORITY array is present but empty"

    .line 82
    invoke-static {p0, v2}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 85
    move-result-object p0

    .line 86
    throw p0
.end method

.method private static h(Landroid/util/JsonReader;)Landroidx/media3/exoplayer/upstream/contentsteering/a$b;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/util/JsonReader;->beginObject()V

    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    new-instance v1, Ljava/util/HashMap;

    .line 11
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 14
    new-instance v2, Ljava/util/HashMap;

    .line 16
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 19
    const/4 v3, 0x0

    .line 20
    move-object v4, v3

    .line 21
    :goto_0
    invoke-virtual {p0}, Landroid/util/JsonReader;->hasNext()Z

    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_5

    .line 27
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 30
    move-result-object v5

    .line 31
    const-string v6, "HOST"

    .line 33
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result v6

    .line 37
    if-eqz v6, :cond_1

    .line 39
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 42
    move-result-object v6

    .line 43
    sget-object v7, Landroid/util/JsonToken;->STRING:Landroid/util/JsonToken;

    .line 45
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_1

    .line 51
    invoke-virtual {p0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 54
    move-result-object v4

    .line 55
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 58
    move-result v5

    .line 59
    if-nez v5, :cond_0

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    const-string p0, "The HOST string is present but empty"

    .line 64
    invoke-static {p0, v3}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 67
    move-result-object p0

    .line 68
    throw p0

    .line 69
    :cond_1
    const-string v6, "PARAMS"

    .line 71
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    move-result v6

    .line 75
    if-eqz v6, :cond_2

    .line 77
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 80
    move-result-object v6

    .line 81
    sget-object v7, Landroid/util/JsonToken;->BEGIN_OBJECT:Landroid/util/JsonToken;

    .line 83
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 86
    move-result v6

    .line 87
    if-eqz v6, :cond_2

    .line 89
    new-instance v5, Landroidx/media3/exoplayer/upstream/contentsteering/b;

    .line 91
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 94
    invoke-static {p0, v5, v0}, Landroidx/media3/exoplayer/upstream/contentsteering/d;->d(Landroid/util/JsonReader;Landroidx/media3/exoplayer/upstream/contentsteering/d$a;Ljava/util/Map;)V

    .line 97
    goto :goto_0

    .line 98
    :cond_2
    const-string v6, "PER-VARIANT-URIS"

    .line 100
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    move-result v6

    .line 104
    if-eqz v6, :cond_3

    .line 106
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 109
    move-result-object v6

    .line 110
    sget-object v7, Landroid/util/JsonToken;->BEGIN_OBJECT:Landroid/util/JsonToken;

    .line 112
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 115
    move-result v6

    .line 116
    if-eqz v6, :cond_3

    .line 118
    new-instance v5, Landroidx/media3/exoplayer/upstream/contentsteering/c;

    .line 120
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 123
    invoke-static {p0, v5, v1}, Landroidx/media3/exoplayer/upstream/contentsteering/d;->d(Landroid/util/JsonReader;Landroidx/media3/exoplayer/upstream/contentsteering/d$a;Ljava/util/Map;)V

    .line 126
    goto :goto_0

    .line 127
    :cond_3
    const-string v6, "PER-RENDITION-URIS"

    .line 129
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 132
    move-result v5

    .line 133
    if-eqz v5, :cond_4

    .line 135
    invoke-virtual {p0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 138
    move-result-object v5

    .line 139
    sget-object v6, Landroid/util/JsonToken;->BEGIN_OBJECT:Landroid/util/JsonToken;

    .line 141
    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 144
    move-result v5

    .line 145
    if-eqz v5, :cond_4

    .line 147
    new-instance v5, Landroidx/media3/exoplayer/upstream/contentsteering/c;

    .line 149
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 152
    invoke-static {p0, v5, v2}, Landroidx/media3/exoplayer/upstream/contentsteering/d;->d(Landroid/util/JsonReader;Landroidx/media3/exoplayer/upstream/contentsteering/d$a;Ljava/util/Map;)V

    .line 155
    goto/16 :goto_0

    .line 157
    :cond_4
    invoke-virtual {p0}, Landroid/util/JsonReader;->skipValue()V

    .line 160
    goto/16 :goto_0

    .line 162
    :cond_5
    invoke-virtual {p0}, Landroid/util/JsonReader;->endObject()V

    .line 165
    new-instance p0, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;

    .line 167
    invoke-direct {p0, v4, v0, v1, v2}, Landroidx/media3/exoplayer/upstream/contentsteering/a$b;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V

    .line 170
    return-object p0
.end method


# virtual methods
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
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/upstream/contentsteering/d;->c(Landroid/net/Uri;Ljava/io/InputStream;)Landroidx/media3/exoplayer/upstream/contentsteering/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c(Landroid/net/Uri;Ljava/io/InputStream;)Landroidx/media3/exoplayer/upstream/contentsteering/a;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Landroid/util/JsonReader;

    .line 3
    new-instance v0, Ljava/io/InputStreamReader;

    .line 5
    invoke-direct {v0, p2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 8
    invoke-direct {p1, v0}, Landroid/util/JsonReader;-><init>(Ljava/io/Reader;)V

    .line 11
    :try_start_0
    invoke-virtual {p1}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 14
    move-result-object p2

    .line 15
    sget-object v0, Landroid/util/JsonToken;->BEGIN_OBJECT:Landroid/util/JsonToken;

    .line 17
    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result p2

    .line 21
    const/4 v0, 0x0

    .line 22
    if-eqz p2, :cond_7

    .line 24
    new-instance p2, Lcom/google/common/collect/k6$a;

    .line 26
    invoke-direct {p2}, Lcom/google/common/collect/k6$a;-><init>()V

    .line 29
    new-instance v1, Lcom/google/common/collect/k6$a;

    .line 31
    invoke-direct {v1}, Lcom/google/common/collect/k6$a;-><init>()V

    .line 34
    invoke-virtual {p1}, Landroid/util/JsonReader;->beginObject()V

    .line 37
    const/4 v2, 0x1

    .line 38
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 43
    move-object v9, v0

    .line 44
    move v6, v2

    .line 45
    move-wide v7, v3

    .line 46
    :goto_0
    invoke-virtual {p1}, Landroid/util/JsonReader;->hasNext()Z

    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_5

    .line 52
    invoke-virtual {p1}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 55
    move-result-object v2

    .line 56
    const-string v3, "VERSION"

    .line 58
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    move-result v3

    .line 62
    if-eqz v3, :cond_0

    .line 64
    invoke-virtual {p1}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 67
    move-result-object v3

    .line 68
    sget-object v4, Landroid/util/JsonToken;->NUMBER:Landroid/util/JsonToken;

    .line 70
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 73
    move-result v3

    .line 74
    if-eqz v3, :cond_0

    .line 76
    invoke-virtual {p1}, Landroid/util/JsonReader;->nextInt()I

    .line 79
    move-result v2

    .line 80
    move v6, v2

    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception v0

    .line 83
    move-object p2, v0

    .line 84
    goto/16 :goto_1

    .line 86
    :cond_0
    const-string v3, "TTL"

    .line 88
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result v3

    .line 92
    if-eqz v3, :cond_1

    .line 94
    invoke-virtual {p1}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 97
    move-result-object v3

    .line 98
    sget-object v4, Landroid/util/JsonToken;->NUMBER:Landroid/util/JsonToken;

    .line 100
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 103
    move-result v3

    .line 104
    if-eqz v3, :cond_1

    .line 106
    invoke-virtual {p1}, Landroid/util/JsonReader;->nextInt()I

    .line 109
    move-result v2

    .line 110
    int-to-long v2, v2

    .line 111
    const-wide/16 v4, 0x3e8

    .line 113
    mul-long/2addr v2, v4

    .line 114
    move-wide v7, v2

    .line 115
    goto :goto_0

    .line 116
    :cond_1
    const-string v3, "RELOAD-URI"

    .line 118
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    move-result v3

    .line 122
    if-eqz v3, :cond_2

    .line 124
    invoke-virtual {p1}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 127
    move-result-object v3

    .line 128
    sget-object v4, Landroid/util/JsonToken;->STRING:Landroid/util/JsonToken;

    .line 130
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 133
    move-result v3

    .line 134
    if-eqz v3, :cond_2

    .line 136
    invoke-virtual {p1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 139
    move-result-object v2

    .line 140
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 143
    move-result-object v9

    .line 144
    goto :goto_0

    .line 145
    :cond_2
    const-string v3, "PATHWAY-PRIORITY"

    .line 147
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    move-result v3

    .line 151
    if-eqz v3, :cond_3

    .line 153
    invoke-virtual {p1}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 156
    move-result-object v3

    .line 157
    sget-object v4, Landroid/util/JsonToken;->BEGIN_ARRAY:Landroid/util/JsonToken;

    .line 159
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 162
    move-result v3

    .line 163
    if-eqz v3, :cond_3

    .line 165
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/upstream/contentsteering/d;->g(Landroid/util/JsonReader;Lcom/google/common/collect/k6$a;)V

    .line 168
    goto :goto_0

    .line 169
    :cond_3
    const-string v3, "PATHWAY-CLONES"

    .line 171
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 174
    move-result v2

    .line 175
    if-eqz v2, :cond_4

    .line 177
    invoke-virtual {p1}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 180
    move-result-object v2

    .line 181
    sget-object v3, Landroid/util/JsonToken;->BEGIN_ARRAY:Landroid/util/JsonToken;

    .line 183
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 186
    move-result v2

    .line 187
    if-eqz v2, :cond_4

    .line 189
    invoke-static {p1, v1}, Landroidx/media3/exoplayer/upstream/contentsteering/d;->f(Landroid/util/JsonReader;Lcom/google/common/collect/k6$a;)V

    .line 192
    goto/16 :goto_0

    .line 194
    :cond_4
    invoke-virtual {p1}, Landroid/util/JsonReader;->skipValue()V

    .line 197
    goto/16 :goto_0

    .line 199
    :cond_5
    invoke-virtual {p1}, Landroid/util/JsonReader;->endObject()V

    .line 202
    invoke-virtual {p2}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 205
    move-result-object v10

    .line 206
    invoke-virtual {v10}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 209
    move-result p2

    .line 210
    if-nez p2, :cond_6

    .line 212
    new-instance v5, Landroidx/media3/exoplayer/upstream/contentsteering/a;

    .line 214
    invoke-virtual {v1}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 217
    move-result-object v11

    .line 218
    invoke-direct/range {v5 .. v11}, Landroidx/media3/exoplayer/upstream/contentsteering/a;-><init>(IJLandroid/net/Uri;Ljava/util/List;Ljava/util/List;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 221
    invoke-virtual {p1}, Landroid/util/JsonReader;->close()V

    .line 224
    return-object v5

    .line 225
    :cond_6
    :try_start_1
    const-string p2, "PATHWAY-PRIORITY field is missing"

    .line 227
    invoke-static {p2, v0}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 230
    move-result-object p2

    .line 231
    throw p2

    .line 232
    :cond_7
    const-string p2, "Steering manifest JSON should be an object at root"

    .line 234
    invoke-static {p2, v0}, Landroidx/media3/common/ParserException;->d(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 237
    move-result-object p2

    .line 238
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 239
    :goto_1
    :try_start_2
    invoke-virtual {p1}, Landroid/util/JsonReader;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 242
    goto :goto_2

    .line 243
    :catchall_1
    move-exception v0

    .line 244
    move-object p1, v0

    .line 245
    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 248
    :goto_2
    throw p2
.end method
