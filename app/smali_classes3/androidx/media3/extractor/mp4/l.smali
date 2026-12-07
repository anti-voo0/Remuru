.class final Landroidx/media3/extractor/mp4/l;
.super Ljava/lang/Object;
.source "MimeTypeResolver.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroidx/media3/common/m0;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    invoke-static {p0}, Landroidx/media3/common/h1;->w(Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-string p0, "video/mp4"

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-static {p0}, Landroidx/media3/common/h1;->r(Ljava/lang/String;)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    const-string p0, "audio/mp4"

    .line 20
    return-object p0

    .line 21
    :cond_1
    invoke-static {p0}, Landroidx/media3/common/h1;->t(Ljava/lang/String;)Z

    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_3

    .line 27
    const-string v0, "image/heic"

    .line 29
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 35
    const-string p0, "image/heif"

    .line 37
    return-object p0

    .line 38
    :cond_2
    const-string v0, "image/avif"

    .line 40
    invoke-static {p0, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_3

    .line 46
    return-object v0

    .line 47
    :cond_3
    const-string p0, "application/mp4"

    .line 49
    return-object p0
.end method

.method public static b(Ljava/util/List;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/mp4/b0;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_4

    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroidx/media3/extractor/mp4/b0;

    .line 19
    iget-object v2, v2, Landroidx/media3/extractor/mp4/b0;->a:Landroidx/media3/extractor/mp4/y;

    .line 21
    iget-object v2, v2, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 23
    iget-object v2, v2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 25
    invoke-static {v2}, Landroidx/media3/common/h1;->w(Ljava/lang/String;)Z

    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_1

    .line 31
    const-string p0, "video/mp4"

    .line 33
    return-object p0

    .line 34
    :cond_1
    invoke-static {v2}, Landroidx/media3/common/h1;->r(Ljava/lang/String;)Z

    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_2

    .line 40
    const/4 v0, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    invoke-static {v2}, Landroidx/media3/common/h1;->t(Ljava/lang/String;)Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_0

    .line 48
    const-string v3, "image/heic"

    .line 50
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_3

    .line 56
    const-string v1, "image/heif"

    .line 58
    goto :goto_0

    .line 59
    :cond_3
    const-string v3, "image/avif"

    .line 61
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_0

    .line 67
    move-object v1, v3

    .line 68
    goto :goto_0

    .line 69
    :cond_4
    if-eqz v0, :cond_5

    .line 71
    const-string p0, "audio/mp4"

    .line 73
    return-object p0

    .line 74
    :cond_5
    if-eqz v1, :cond_6

    .line 76
    return-object v1

    .line 77
    :cond_6
    const-string p0, "application/mp4"

    .line 79
    return-object p0
.end method
