.class Landroidx/core/provider/e;
.super Ljava/lang/Object;
.source "FontProvider.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/provider/e$d;,
        Landroidx/core/provider/e$a;,
        Landroidx/core/provider/e$c;,
        Landroidx/core/provider/e$b;
    }
.end annotation


# static fields
.field private static final a:Landroidx/collection/k1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/k1<",
            "Landroidx/core/provider/e$d;",
            "Landroid/content/pm/ProviderInfo;",
            ">;"
        }
    .end annotation
.end field

.field private static final b:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "[B>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/collection/k1;

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Landroidx/collection/k1;-><init>(I)V

    .line 7
    sput-object v0, Landroidx/core/provider/e;->a:Landroidx/collection/k1;

    .line 9
    new-instance v0, Landroidx/core/provider/d;

    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    sput-object v0, Landroidx/core/provider/e;->b:Ljava/util/Comparator;

    .line 16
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

.method public static synthetic a([B[B)I
    .locals 4

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    array-length v1, p1

    .line 3
    if-eq v0, v1, :cond_0

    .line 5
    array-length p0, p0

    .line 6
    array-length p1, p1

    .line 7
    sub-int/2addr p0, p1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    move v1, v0

    .line 11
    :goto_0
    array-length v2, p0

    .line 12
    if-ge v1, v2, :cond_2

    .line 14
    aget-byte v2, p0, v1

    .line 16
    aget-byte v3, p1, v1

    .line 18
    if-eq v2, v3, :cond_1

    .line 20
    sub-int/2addr v2, v3

    .line 21
    return v2

    .line 22
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_2
    return v0
.end method

.method static b()V
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/core/provider/e;->a:Landroidx/collection/k1;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/k1;->evictAll()V

    .line 6
    return-void
.end method

.method private static c([Landroid/content/pm/Signature;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Landroid/content/pm/Signature;",
            ")",
            "Ljava/util/List<",
            "[B>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 10
    aget-object v3, p0, v2

    .line 12
    invoke-virtual {v3}, Landroid/content/pm/Signature;->toByteArray()[B

    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return-object v0
.end method

.method private static d(Ljava/util/List;Ljava/util/List;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[B>;",
            "Ljava/util/List<",
            "[B>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eq v0, v1, :cond_0

    .line 12
    return v2

    .line 13
    :cond_0
    move v0, v2

    .line 14
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 17
    move-result v1

    .line 18
    if-ge v0, v1, :cond_2

    .line 20
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, [B

    .line 26
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    move-result-object v3

    .line 30
    check-cast v3, [B

    .line 32
    invoke-static {v1, v3}, Ljava/util/Arrays;->equals([B[B)Z

    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_1

    .line 38
    return v2

    .line 39
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const/4 p0, 0x1

    .line 43
    return p0
.end method

.method private static e(Landroidx/core/provider/f;Landroid/content/res/Resources;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/provider/f;",
            "Landroid/content/res/Resources;",
            ")",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "[B>;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/core/provider/f;->b()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/core/provider/f;->b()Ljava/util/List;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/core/provider/f;->c()I

    .line 15
    move-result p0

    .line 16
    invoke-static {p1, p0}, Landroidx/core/content/res/f;->c(Landroid/content/res/Resources;I)Ljava/util/List;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method static f(Landroid/content/Context;Ljava/util/List;Landroid/os/CancellationSignal;)Landroidx/core/provider/h$b;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Landroidx/core/provider/f;",
            ">;",
            "Landroid/os/CancellationSignal;",
            ")",
            "Landroidx/core/provider/h$b;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/pm/PackageManager$NameNotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "FontProvider.getFontFamilyResult"

    .line 3
    invoke-static {v0}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 6
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    const/4 v1, 0x0

    .line 12
    move v2, v1

    .line 13
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    move-result v3

    .line 17
    if-ge v2, v3, :cond_1

    .line 19
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Landroidx/core/provider/f;

    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 32
    move-result-object v5

    .line 33
    invoke-static {v4, v3, v5}, Landroidx/core/provider/e;->g(Landroid/content/pm/PackageManager;Landroidx/core/provider/f;Landroid/content/res/Resources;)Landroid/content/pm/ProviderInfo;

    .line 36
    move-result-object v4

    .line 37
    if-nez v4, :cond_0

    .line 39
    new-instance p0, Landroidx/core/provider/h$b;

    .line 41
    const/4 p1, 0x1

    .line 42
    const/4 p2, 0x0

    .line 43
    invoke-direct {p0, p1, p2}, Landroidx/core/provider/h$b;-><init>(I[Landroidx/core/provider/h$c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 49
    return-object p0

    .line 50
    :cond_0
    :try_start_1
    iget-object v4, v4, Landroid/content/pm/ProviderInfo;->authority:Ljava/lang/String;

    .line 52
    invoke-static {p0, v3, v4, p2}, Landroidx/core/provider/e;->h(Landroid/content/Context;Landroidx/core/provider/f;Ljava/lang/String;Landroid/os/CancellationSignal;)[Landroidx/core/provider/h$c;

    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    add-int/lit8 v2, v2, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_1
    new-instance p0, Landroidx/core/provider/h$b;

    .line 64
    invoke-direct {p0, v1, v0}, Landroidx/core/provider/h$b;-><init>(ILjava/util/List;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 70
    return-object p0

    .line 71
    :catchall_0
    move-exception p0

    .line 72
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 75
    throw p0
.end method

.method static g(Landroid/content/pm/PackageManager;Landroidx/core/provider/f;Landroid/content/res/Resources;)Landroid/content/pm/ProviderInfo;
    .locals 7
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/content/pm/PackageManager$NameNotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Found content provider "

    .line 3
    const-string v1, "No package found for authority: "

    .line 5
    const-string v2, "FontProvider.getProvider"

    .line 7
    invoke-static {v2}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 10
    :try_start_0
    invoke-static {p1, p2}, Landroidx/core/provider/e;->e(Landroidx/core/provider/f;Landroid/content/res/Resources;)Ljava/util/List;

    .line 13
    move-result-object p2

    .line 14
    new-instance v2, Landroidx/core/provider/e$d;

    .line 16
    invoke-virtual {p1}, Landroidx/core/provider/f;->f()Ljava/lang/String;

    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {p1}, Landroidx/core/provider/f;->g()Ljava/lang/String;

    .line 23
    move-result-object v4

    .line 24
    invoke-direct {v2, v3, v4, p2}, Landroidx/core/provider/e$d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    .line 27
    sget-object v3, Landroidx/core/provider/e;->a:Landroidx/collection/k1;

    .line 29
    invoke-virtual {v3, v2}, Landroidx/collection/k1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Landroid/content/pm/ProviderInfo;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    if-eqz v3, :cond_0

    .line 37
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 40
    return-object v3

    .line 41
    :cond_0
    :try_start_1
    invoke-virtual {p1}, Landroidx/core/provider/f;->f()Ljava/lang/String;

    .line 44
    move-result-object v3

    .line 45
    const/4 v4, 0x0

    .line 46
    invoke-virtual {p0, v3, v4}, Landroid/content/pm/PackageManager;->resolveContentProvider(Ljava/lang/String;I)Landroid/content/pm/ProviderInfo;

    .line 49
    move-result-object v5

    .line 50
    if-eqz v5, :cond_4

    .line 52
    iget-object v1, v5, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;

    .line 54
    invoke-virtual {p1}, Landroidx/core/provider/f;->g()Ljava/lang/String;

    .line 57
    move-result-object v6

    .line 58
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_3

    .line 64
    iget-object p1, v5, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;

    .line 66
    const/16 v0, 0x40

    .line 68
    invoke-virtual {p0, p1, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 71
    move-result-object p0

    .line 72
    iget-object p0, p0, Landroid/content/pm/PackageInfo;->signatures:[Landroid/content/pm/Signature;

    .line 74
    invoke-static {p0}, Landroidx/core/provider/e;->c([Landroid/content/pm/Signature;)Ljava/util/List;

    .line 77
    move-result-object p0

    .line 78
    sget-object p1, Landroidx/core/provider/e;->b:Ljava/util/Comparator;

    .line 80
    invoke-static {p0, p1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 83
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 86
    move-result p1

    .line 87
    if-ge v4, p1, :cond_2

    .line 89
    new-instance p1, Ljava/util/ArrayList;

    .line 91
    invoke-interface {p2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Ljava/util/Collection;

    .line 97
    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 100
    sget-object v0, Landroidx/core/provider/e;->b:Ljava/util/Comparator;

    .line 102
    invoke-static {p1, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 105
    invoke-static {p0, p1}, Landroidx/core/provider/e;->d(Ljava/util/List;Ljava/util/List;)Z

    .line 108
    move-result p1

    .line 109
    if-eqz p1, :cond_1

    .line 111
    sget-object p0, Landroidx/core/provider/e;->a:Landroidx/collection/k1;

    .line 113
    invoke-virtual {p0, v2, v5}, Landroidx/collection/k1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 116
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 119
    return-object v5

    .line 120
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 122
    goto :goto_0

    .line 123
    :cond_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 126
    const/4 p0, 0x0

    .line 127
    return-object p0

    .line 128
    :cond_3
    :try_start_2
    new-instance p0, Landroid/content/pm/PackageManager$NameNotFoundException;

    .line 130
    new-instance p2, Ljava/lang/StringBuilder;

    .line 132
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 135
    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    const-string v0, ", but package was not "

    .line 140
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    invoke-virtual {p1}, Landroidx/core/provider/f;->g()Ljava/lang/String;

    .line 146
    move-result-object p1

    .line 147
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    move-result-object p1

    .line 154
    invoke-direct {p0, p1}, Landroid/content/pm/PackageManager$NameNotFoundException;-><init>(Ljava/lang/String;)V

    .line 157
    throw p0

    .line 158
    :cond_4
    new-instance p0, Landroid/content/pm/PackageManager$NameNotFoundException;

    .line 160
    new-instance p1, Ljava/lang/StringBuilder;

    .line 162
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 165
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 171
    move-result-object p1

    .line 172
    invoke-direct {p0, p1}, Landroid/content/pm/PackageManager$NameNotFoundException;-><init>(Ljava/lang/String;)V

    .line 175
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 176
    :catchall_0
    move-exception p0

    .line 177
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 180
    throw p0
.end method

.method static h(Landroid/content/Context;Landroidx/core/provider/f;Ljava/lang/String;Landroid/os/CancellationSignal;)[Landroidx/core/provider/h$c;
    .locals 18
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    const-string v1, "content"

    .line 5
    const-string v2, "FontProvider.query"

    .line 7
    invoke-static {v2}, Landroidx/tracing/b;->c(Ljava/lang/String;)V

    .line 10
    :try_start_0
    new-instance v2, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 15
    new-instance v3, Landroid/net/Uri$Builder;

    .line 17
    invoke-direct {v3}, Landroid/net/Uri$Builder;-><init>()V

    .line 20
    invoke-virtual {v3, v1}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {v3, v0}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v3}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 31
    move-result-object v5

    .line 32
    new-instance v3, Landroid/net/Uri$Builder;

    .line 34
    invoke-direct {v3}, Landroid/net/Uri$Builder;-><init>()V

    .line 37
    invoke-virtual {v3, v1}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1, v0}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 44
    move-result-object v0

    .line 45
    const-string v1, "file"

    .line 47
    invoke-virtual {v0, v1}, Landroid/net/Uri$Builder;->appendPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 54
    move-result-object v0

    .line 55
    new-instance v4, Landroidx/core/provider/e$c;

    .line 57
    move-object/from16 v1, p0

    .line 59
    invoke-direct {v4, v1, v5}, Landroidx/core/provider/e$c;-><init>(Landroid/content/Context;Landroid/net/Uri;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 62
    const/4 v1, 0x0

    .line 63
    :try_start_1
    const-string v6, "_id"

    .line 65
    const-string v7, "file_id"

    .line 67
    const-string v8, "font_ttc_index"

    .line 69
    const-string v9, "font_variation_settings"

    .line 71
    const-string v10, "font_weight"

    .line 73
    const-string v11, "font_italic"

    .line 75
    const-string v12, "result_code"

    .line 77
    filled-new-array/range {v6 .. v12}, [Ljava/lang/String;

    .line 80
    move-result-object v6

    .line 81
    const-string v3, "ContentQueryWrapper.query"

    .line 83
    invoke-static {v3}, Landroidx/tracing/b;->c(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    :try_start_2
    const-string v7, "query = ?"

    .line 88
    invoke-virtual/range {p1 .. p1}, Landroidx/core/provider/f;->h()Ljava/lang/String;

    .line 91
    move-result-object v3

    .line 92
    filled-new-array {v3}, [Ljava/lang/String;

    .line 95
    move-result-object v8

    .line 96
    const/4 v9, 0x0

    .line 97
    move-object/from16 v10, p3

    .line 99
    invoke-virtual/range {v4 .. v10}, Landroidx/core/provider/e$c;->b(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 102
    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 103
    :try_start_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 106
    if-eqz v1, :cond_6

    .line 108
    invoke-interface {v1}, Landroid/database/Cursor;->getCount()I

    .line 111
    move-result v6

    .line 112
    if-lez v6, :cond_6

    .line 114
    const-string v2, "result_code"

    .line 116
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 119
    move-result v2

    .line 120
    new-instance v6, Ljava/util/ArrayList;

    .line 122
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 125
    const-string v7, "_id"

    .line 127
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 130
    move-result v7

    .line 131
    const-string v8, "file_id"

    .line 133
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 136
    move-result v8

    .line 137
    const-string v9, "font_ttc_index"

    .line 139
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 142
    move-result v9

    .line 143
    const-string v10, "font_weight"

    .line 145
    invoke-interface {v1, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 148
    move-result v10

    .line 149
    const-string v11, "font_italic"

    .line 151
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 154
    move-result v11

    .line 155
    :goto_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    .line 158
    move-result v12

    .line 159
    if-eqz v12, :cond_5

    .line 161
    const/4 v12, -0x1

    .line 162
    if-eq v2, v12, :cond_0

    .line 164
    invoke-interface {v1, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 167
    move-result v13

    .line 168
    move/from16 v17, v13

    .line 170
    goto :goto_1

    .line 171
    :catchall_0
    move-exception v0

    .line 172
    move-object/from16 p0, v4

    .line 174
    goto/16 :goto_9

    .line 176
    :cond_0
    const/16 v17, 0x0

    .line 178
    :goto_1
    if-eq v9, v12, :cond_1

    .line 180
    invoke-interface {v1, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 183
    move-result v13
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 184
    move v14, v13

    .line 185
    goto :goto_2

    .line 186
    :cond_1
    const/4 v14, 0x0

    .line 187
    :goto_2
    if-ne v8, v12, :cond_2

    .line 189
    move-object/from16 p0, v4

    .line 191
    :try_start_4
    invoke-interface {v1, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 194
    move-result-wide v3

    .line 195
    invoke-static {v5, v3, v4}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 198
    move-result-object v3

    .line 199
    :goto_3
    move-object v13, v3

    .line 200
    goto :goto_4

    .line 201
    :catchall_1
    move-exception v0

    .line 202
    goto :goto_9

    .line 203
    :cond_2
    move-object/from16 p0, v4

    .line 205
    invoke-interface {v1, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 208
    move-result-wide v3

    .line 209
    invoke-static {v0, v3, v4}, Landroid/content/ContentUris;->withAppendedId(Landroid/net/Uri;J)Landroid/net/Uri;

    .line 212
    move-result-object v3

    .line 213
    goto :goto_3

    .line 214
    :goto_4
    if-eq v10, v12, :cond_3

    .line 216
    invoke-interface {v1, v10}, Landroid/database/Cursor;->getInt(I)I

    .line 219
    move-result v3

    .line 220
    :goto_5
    move v15, v3

    .line 221
    goto :goto_6

    .line 222
    :cond_3
    const/16 v3, 0x190

    .line 224
    goto :goto_5

    .line 225
    :goto_6
    if-eq v11, v12, :cond_4

    .line 227
    invoke-interface {v1, v11}, Landroid/database/Cursor;->getInt(I)I

    .line 230
    move-result v3

    .line 231
    const/4 v4, 0x1

    .line 232
    if-ne v3, v4, :cond_4

    .line 234
    move/from16 v16, v4

    .line 236
    goto :goto_7

    .line 237
    :cond_4
    const/16 v16, 0x0

    .line 239
    :goto_7
    new-instance v12, Landroidx/core/provider/h$c;

    .line 241
    invoke-direct/range {v12 .. v17}, Landroidx/core/provider/h$c;-><init>(Landroid/net/Uri;IIZI)V

    .line 244
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 247
    move-object/from16 v4, p0

    .line 249
    goto :goto_0

    .line 250
    :cond_5
    move-object/from16 p0, v4

    .line 252
    move-object v2, v6

    .line 253
    goto :goto_8

    .line 254
    :cond_6
    move-object/from16 p0, v4

    .line 256
    :goto_8
    if-eqz v1, :cond_7

    .line 258
    :try_start_5
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 261
    :cond_7
    invoke-virtual/range {p0 .. p0}, Landroidx/core/provider/e$c;->close()V

    .line 264
    const/4 v0, 0x0

    .line 265
    new-array v0, v0, [Landroidx/core/provider/h$c;

    .line 267
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 270
    move-result-object v0

    .line 271
    check-cast v0, [Landroidx/core/provider/h$c;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 273
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 276
    return-object v0

    .line 277
    :catchall_2
    move-exception v0

    .line 278
    move-object/from16 p0, v4

    .line 280
    :try_start_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 283
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 284
    :goto_9
    if-eqz v1, :cond_8

    .line 286
    :try_start_7
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 289
    :cond_8
    invoke-virtual/range {p0 .. p0}, Landroidx/core/provider/e$c;->close()V

    .line 292
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 293
    :catchall_3
    move-exception v0

    .line 294
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 297
    throw v0
.end method
