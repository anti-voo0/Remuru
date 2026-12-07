.class public final Landroidx/media3/exoplayer/upstream/h;
.super Ljava/lang/Object;
.source "CmcdData.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/upstream/h$b;,
        Landroidx/media3/exoplayer/upstream/h$c;,
        Landroidx/media3/exoplayer/upstream/h$d;,
        Landroidx/media3/exoplayer/upstream/h$e;,
        Landroidx/media3/exoplayer/upstream/h$g;,
        Landroidx/media3/exoplayer/upstream/h$h;,
        Landroidx/media3/exoplayer/upstream/h$i;,
        Landroidx/media3/exoplayer/upstream/h$f;
    }
.end annotation


# static fields
.field public static final f:Ljava/lang/String;

.field public static final g:Ljava/lang/String;

.field public static final h:Ljava/lang/String;

.field public static final i:Ljava/lang/String;

.field public static final j:Ljava/lang/String;

.field public static final k:Ljava/lang/String;

.field public static final l:Ljava/lang/String;

.field public static final m:Ljava/lang/String;

.field public static final n:Ljava/lang/String;

.field public static final o:Ljava/lang/String;

.field private static final p:Lcom/google/common/base/a0;


# instance fields
.field private final a:Landroidx/media3/exoplayer/upstream/h$b;

.field private final b:Landroidx/media3/exoplayer/upstream/h$c;

.field private final c:Landroidx/media3/exoplayer/upstream/h$d;

.field private final d:Landroidx/media3/exoplayer/upstream/h$e;

.field private final e:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "d"

    sput-object v0, Landroidx/media3/exoplayer/upstream/h;->f:Ljava/lang/String;

    const-string v0, "h"

    sput-object v0, Landroidx/media3/exoplayer/upstream/h;->g:Ljava/lang/String;

    const-string v0, "s"

    sput-object v0, Landroidx/media3/exoplayer/upstream/h;->h:Ljava/lang/String;

    const-string v0, "v"

    sput-object v0, Landroidx/media3/exoplayer/upstream/h;->i:Ljava/lang/String;

    const-string v0, "l"

    sput-object v0, Landroidx/media3/exoplayer/upstream/h;->j:Ljava/lang/String;

    const-string v0, "i"

    sput-object v0, Landroidx/media3/exoplayer/upstream/h;->k:Ljava/lang/String;

    const-string v0, "a"

    sput-object v0, Landroidx/media3/exoplayer/upstream/h;->l:Ljava/lang/String;

    const-string v0, "v"

    sput-object v0, Landroidx/media3/exoplayer/upstream/h;->m:Ljava/lang/String;

    const-string v0, "av"

    sput-object v0, Landroidx/media3/exoplayer/upstream/h;->n:Ljava/lang/String;

    const-string v0, "m"

    sput-object v0, Landroidx/media3/exoplayer/upstream/h;->o:Ljava/lang/String;

    .line 1
    const-string v0, ","

    .line 3
    invoke-static {v0}, Lcom/google/common/base/a0;->p(Ljava/lang/String;)Lcom/google/common/base/a0;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/media3/exoplayer/upstream/h;->p:Lcom/google/common/base/a0;

    .line 9
    return-void
.end method

.method private constructor <init>(Landroidx/media3/exoplayer/upstream/h$b;Landroidx/media3/exoplayer/upstream/h$c;Landroidx/media3/exoplayer/upstream/h$d;Landroidx/media3/exoplayer/upstream/h$e;I)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/media3/exoplayer/upstream/h;->a:Landroidx/media3/exoplayer/upstream/h$b;

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/upstream/h;->b:Landroidx/media3/exoplayer/upstream/h$c;

    .line 5
    iput-object p3, p0, Landroidx/media3/exoplayer/upstream/h;->c:Landroidx/media3/exoplayer/upstream/h$d;

    .line 6
    iput-object p4, p0, Landroidx/media3/exoplayer/upstream/h;->d:Landroidx/media3/exoplayer/upstream/h$e;

    .line 7
    iput p5, p0, Landroidx/media3/exoplayer/upstream/h;->e:I

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/upstream/h$b;Landroidx/media3/exoplayer/upstream/h$c;Landroidx/media3/exoplayer/upstream/h$d;Landroidx/media3/exoplayer/upstream/h$e;ILandroidx/media3/exoplayer/upstream/h$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/media3/exoplayer/upstream/h;-><init>(Landroidx/media3/exoplayer/upstream/h$b;Landroidx/media3/exoplayer/upstream/h$c;Landroidx/media3/exoplayer/upstream/h$d;Landroidx/media3/exoplayer/upstream/h$e;I)V

    return-void
.end method

.method public static b(Landroidx/media3/datasource/v;)Landroidx/media3/datasource/v;
    .locals 8
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 3
    invoke-static {v0}, Landroidx/media3/exoplayer/upstream/h;->c(Landroid/net/Uri;)Landroid/net/Uri;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 9
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 15
    invoke-virtual {p0, v0}, Landroidx/media3/datasource/v;->i(Landroid/net/Uri;)Landroidx/media3/datasource/v;

    .line 18
    move-result-object p0

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/media3/datasource/v;->e:Ljava/util/Map;

    .line 21
    const-string v1, "CMCD-Object"

    .line 23
    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 26
    move-result v0

    .line 27
    const-string v2, "CMCD-Session"

    .line 29
    const-string v3, "CMCD-Status"

    .line 31
    const-string v4, "CMCD-Request"

    .line 33
    if-nez v0, :cond_2

    .line 35
    iget-object v0, p0, Landroidx/media3/datasource/v;->e:Ljava/util/Map;

    .line 37
    invoke-interface {v0, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_2

    .line 43
    iget-object v0, p0, Landroidx/media3/datasource/v;->e:Ljava/util/Map;

    .line 45
    invoke-interface {v0, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 48
    move-result v0

    .line 49
    if-nez v0, :cond_2

    .line 51
    iget-object v0, p0, Landroidx/media3/datasource/v;->e:Ljava/util/Map;

    .line 53
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_1

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    return-object p0

    .line 61
    :cond_2
    :goto_0
    new-instance v0, Lcom/google/common/collect/m6$b;

    .line 63
    invoke-direct {v0}, Lcom/google/common/collect/m6$b;-><init>()V

    .line 66
    iget-object v5, p0, Landroidx/media3/datasource/v;->e:Ljava/util/Map;

    .line 68
    invoke-interface {v5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 71
    move-result-object v5

    .line 72
    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 75
    move-result-object v5

    .line 76
    :cond_3
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    move-result v6

    .line 80
    if-eqz v6, :cond_4

    .line 82
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    move-result-object v6

    .line 86
    check-cast v6, Ljava/util/Map$Entry;

    .line 88
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 91
    move-result-object v7

    .line 92
    check-cast v7, Ljava/lang/String;

    .line 94
    invoke-virtual {v7, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 97
    move-result v7

    .line 98
    if-nez v7, :cond_3

    .line 100
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 103
    move-result-object v7

    .line 104
    check-cast v7, Ljava/lang/String;

    .line 106
    invoke-virtual {v7, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    move-result v7

    .line 110
    if-nez v7, :cond_3

    .line 112
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 115
    move-result-object v7

    .line 116
    check-cast v7, Ljava/lang/String;

    .line 118
    invoke-virtual {v7, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    move-result v7

    .line 122
    if-nez v7, :cond_3

    .line 124
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 127
    move-result-object v7

    .line 128
    check-cast v7, Ljava/lang/String;

    .line 130
    invoke-virtual {v7, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    move-result v7

    .line 134
    if-nez v7, :cond_3

    .line 136
    invoke-virtual {v0, v6}, Lcom/google/common/collect/m6$b;->j(Ljava/util/Map$Entry;)Lcom/google/common/collect/m6$b;

    .line 139
    goto :goto_1

    .line 140
    :cond_4
    invoke-virtual {v0}, Lcom/google/common/collect/m6$b;->d()Lcom/google/common/collect/m6;

    .line 143
    move-result-object v0

    .line 144
    invoke-virtual {p0, v0}, Landroidx/media3/datasource/v;->h(Ljava/util/Map;)Landroidx/media3/datasource/v;

    .line 147
    move-result-object p0

    .line 148
    return-object p0
.end method

.method public static c(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 2
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/net/Uri;->isHierarchical()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "CMCD"

    .line 9
    invoke-virtual {p0, v0}, Landroid/net/Uri;->getQueryParameter(Ljava/lang/String;)Ljava/lang/String;

    .line 12
    move-result-object v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-static {p0, v0}, Landroidx/media3/common/util/i1;->e(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 18
    move-result-object p0

    .line 19
    :cond_0
    return-object p0
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/v;)Landroidx/media3/datasource/v;
    .locals 6
    .annotation build Landroidx/annotation/j;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/collect/s;->I()Lcom/google/common/collect/s;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/h;->a:Landroidx/media3/exoplayer/upstream/h$b;

    .line 7
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/upstream/h$b;->a(Lcom/google/common/collect/s;)V

    .line 10
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/h;->b:Landroidx/media3/exoplayer/upstream/h$c;

    .line 12
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/upstream/h$c;->a(Lcom/google/common/collect/s;)V

    .line 15
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/h;->c:Landroidx/media3/exoplayer/upstream/h$d;

    .line 17
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/upstream/h$d;->a(Lcom/google/common/collect/s;)V

    .line 20
    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/h;->d:Landroidx/media3/exoplayer/upstream/h$e;

    .line 22
    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/upstream/h$e;->a(Lcom/google/common/collect/s;)V

    .line 25
    iget v1, p0, Landroidx/media3/exoplayer/upstream/h;->e:I

    .line 27
    if-nez v1, :cond_1

    .line 29
    new-instance v1, Lcom/google/common/collect/m6$b;

    .line 31
    invoke-direct {v1}, Lcom/google/common/collect/m6$b;-><init>()V

    .line 34
    invoke-virtual {v0}, Lcom/google/common/collect/s;->keySet()Ljava/util/Set;

    .line 37
    move-result-object v2

    .line 38
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 41
    move-result-object v2

    .line 42
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_0

    .line 48
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Ljava/lang/String;

    .line 54
    invoke-virtual {v0, v3}, Lcom/google/common/collect/s;->get(Ljava/lang/Object;)Ljava/util/List;

    .line 57
    move-result-object v4

    .line 58
    invoke-static {v4}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 61
    sget-object v5, Landroidx/media3/exoplayer/upstream/h;->p:Lcom/google/common/base/a0;

    .line 63
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 69
    move-result-object v4

    .line 70
    invoke-virtual {v5, v4}, Lcom/google/common/base/a0;->m(Ljava/util/Iterator;)Ljava/lang/String;

    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v1, v3, v4}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 77
    goto :goto_0

    .line 78
    :cond_0
    invoke-virtual {v1}, Lcom/google/common/collect/m6$b;->d()Lcom/google/common/collect/m6;

    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p1, v0}, Landroidx/media3/datasource/v;->g(Ljava/util/Map;)Landroidx/media3/datasource/v;

    .line 85
    move-result-object p1

    .line 86
    return-object p1

    .line 87
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 89
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 92
    invoke-virtual {v0}, Lcom/google/common/collect/s;->e()Ljava/util/Map;

    .line 95
    move-result-object v0

    .line 96
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 99
    move-result-object v0

    .line 100
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 103
    move-result-object v0

    .line 104
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 107
    move-result v2

    .line 108
    if-eqz v2, :cond_2

    .line 110
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 113
    move-result-object v2

    .line 114
    check-cast v2, Ljava/util/Collection;

    .line 116
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 119
    goto :goto_1

    .line 120
    :cond_2
    invoke-static {v1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 123
    iget-object v0, p1, Landroidx/media3/datasource/v;->a:Landroid/net/Uri;

    .line 125
    invoke-virtual {v0}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 128
    move-result-object v0

    .line 129
    sget-object v2, Landroidx/media3/exoplayer/upstream/h;->p:Lcom/google/common/base/a0;

    .line 131
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 134
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 137
    move-result-object v1

    .line 138
    invoke-virtual {v2, v1}, Lcom/google/common/base/a0;->m(Ljava/util/Iterator;)Ljava/lang/String;

    .line 141
    move-result-object v1

    .line 142
    const-string v2, "CMCD"

    .line 144
    invoke-virtual {v0, v2, v1}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 147
    move-result-object v0

    .line 148
    invoke-virtual {p1}, Landroidx/media3/datasource/v;->a()Landroidx/media3/datasource/v$b;

    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 155
    move-result-object v0

    .line 156
    invoke-virtual {p1, v0}, Landroidx/media3/datasource/v$b;->j(Landroid/net/Uri;)Landroidx/media3/datasource/v$b;

    .line 159
    invoke-virtual {p1}, Landroidx/media3/datasource/v$b;->a()Landroidx/media3/datasource/v;

    .line 162
    move-result-object p1

    .line 163
    return-object p1
.end method
