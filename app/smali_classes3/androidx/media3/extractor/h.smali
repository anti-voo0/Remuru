.class public final Landroidx/media3/extractor/h;
.super Ljava/lang/Object;
.source "ChunkIndexMerger.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field private final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Landroidx/media3/extractor/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/media3/extractor/h;->a:Ljava/util/Map;

    .line 11
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/extractor/g;)V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/extractor/g;->e:[J

    .line 3
    array-length v1, v0

    .line 4
    if-lez v1, :cond_0

    .line 6
    iget-object v1, p0, Landroidx/media3/extractor/h;->a:Ljava/util/Map;

    .line 8
    const/4 v2, 0x0

    .line 9
    aget-wide v3, v0, v2

    .line 11
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 21
    iget-object v0, p0, Landroidx/media3/extractor/h;->a:Ljava/util/Map;

    .line 23
    iget-object v1, p1, Landroidx/media3/extractor/g;->e:[J

    .line 25
    aget-wide v2, v1, v2

    .line 27
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    :cond_0
    return-void
.end method

.method public b()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/h;->a:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 6
    return-void
.end method

.method public c()Landroidx/media3/extractor/g;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    new-instance v2, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 16
    new-instance v3, Ljava/util/ArrayList;

    .line 18
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 21
    iget-object v4, p0, Landroidx/media3/extractor/h;->a:Ljava/util/Map;

    .line 23
    invoke-interface {v4}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 26
    move-result-object v4

    .line 27
    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object v4

    .line 31
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_0

    .line 37
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    move-result-object v5

    .line 41
    check-cast v5, Landroidx/media3/extractor/g;

    .line 43
    iget-object v6, v5, Landroidx/media3/extractor/g;->b:[I

    .line 45
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    iget-object v6, v5, Landroidx/media3/extractor/g;->c:[J

    .line 50
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    iget-object v6, v5, Landroidx/media3/extractor/g;->d:[J

    .line 55
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    iget-object v5, v5, Landroidx/media3/extractor/g;->e:[J

    .line 60
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    new-instance v4, Landroidx/media3/extractor/g;

    .line 66
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 69
    move-result v5

    .line 70
    new-array v5, v5, [[I

    .line 72
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 75
    move-result-object v0

    .line 76
    check-cast v0, [[I

    .line 78
    invoke-static {v0}, Lcom/google/common/primitives/l;->g([[I)[I

    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 85
    move-result v5

    .line 86
    new-array v5, v5, [[J

    .line 88
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 91
    move-result-object v1

    .line 92
    check-cast v1, [[J

    .line 94
    invoke-static {v1}, Lcom/google/common/primitives/n;->f([[J)[J

    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 101
    move-result v5

    .line 102
    new-array v5, v5, [[J

    .line 104
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 107
    move-result-object v2

    .line 108
    check-cast v2, [[J

    .line 110
    invoke-static {v2}, Lcom/google/common/primitives/n;->f([[J)[J

    .line 113
    move-result-object v2

    .line 114
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 117
    move-result v5

    .line 118
    new-array v5, v5, [[J

    .line 120
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 123
    move-result-object v3

    .line 124
    check-cast v3, [[J

    .line 126
    invoke-static {v3}, Lcom/google/common/primitives/n;->f([[J)[J

    .line 129
    move-result-object v3

    .line 130
    invoke-direct {v4, v0, v1, v2, v3}, Landroidx/media3/extractor/g;-><init>([I[J[J[J)V

    .line 133
    return-object v4
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/h;->a:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
