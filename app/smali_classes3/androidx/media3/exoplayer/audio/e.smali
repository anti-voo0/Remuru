.class public final Landroidx/media3/exoplayer/audio/e;
.super Ljava/lang/Object;
.source "AudioCapabilities.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/e$c;,
        Landroidx/media3/exoplayer/audio/e$d;,
        Landroidx/media3/exoplayer/audio/e$b;
    }
.end annotation


# static fields
.field static final e:I = 0xa
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field static final f:I = 0xbb80
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field private static final g:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private static final h:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:Landroidx/media3/exoplayer/audio/e;

.field private static final j:Lcom/google/common/collect/k6;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field static final k:Lcom/google/common/collect/m6;
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/m6<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private static final l:Ljava/lang/String;

.field private static final m:Ljava/lang/String;


# instance fields
.field private final a:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/exoplayer/audio/e$d;",
            ">;"
        }
    .end annotation
.end field

.field private final b:I

.field private final c:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    const-string v0, "external_surround_sound_enabled"

    sput-object v0, Landroidx/media3/exoplayer/audio/e;->l:Ljava/lang/String;

    const-string v0, "use_external_surround_sound_flag"

    sput-object v0, Landroidx/media3/exoplayer/audio/e;->m:Ljava/lang/String;

    .line 1
    const/16 v0, 0xc

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Landroidx/media3/exoplayer/audio/e;->g:Lcom/google/common/collect/k6;

    .line 13
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 16
    move-result-object v1

    .line 17
    sput-object v1, Landroidx/media3/exoplayer/audio/e;->h:Lcom/google/common/collect/k6;

    .line 19
    new-instance v2, Landroidx/media3/exoplayer/audio/e;

    .line 21
    sget-object v3, Landroidx/media3/exoplayer/audio/e$d;->d:Landroidx/media3/exoplayer/audio/e$d;

    .line 23
    invoke-static {v3}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 26
    move-result-object v3

    .line 27
    invoke-direct {v2, v3, v0, v1}, Landroidx/media3/exoplayer/audio/e;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 30
    sput-object v2, Landroidx/media3/exoplayer/audio/e;->i:Landroidx/media3/exoplayer/audio/e;

    .line 32
    const/4 v0, 0x2

    .line 33
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object v0

    .line 37
    const/4 v1, 0x5

    .line 38
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    move-result-object v1

    .line 42
    const/4 v2, 0x6

    .line 43
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 46
    move-result-object v2

    .line 47
    invoke-static {v0, v1, v2}, Lcom/google/common/collect/k6;->O(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Landroidx/media3/exoplayer/audio/e;->j:Lcom/google/common/collect/k6;

    .line 53
    new-instance v0, Lcom/google/common/collect/m6$b;

    .line 55
    invoke-direct {v0}, Lcom/google/common/collect/m6$b;-><init>()V

    .line 58
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 61
    const/16 v1, 0x11

    .line 63
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 70
    const/4 v1, 0x7

    .line 71
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 78
    const/16 v1, 0x1e

    .line 80
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    move-result-object v1

    .line 84
    const/16 v3, 0xa

    .line 86
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v0, v1, v3}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 93
    const/16 v1, 0x12

    .line 95
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    move-result-object v1

    .line 99
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 102
    const/16 v1, 0x8

    .line 104
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 107
    move-result-object v1

    .line 108
    invoke-virtual {v0, v2, v1}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 111
    invoke-virtual {v0, v1, v1}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 114
    const/16 v2, 0xe

    .line 116
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v0, v2, v1}, Lcom/google/common/collect/m6$b;->i(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/m6$b;

    .line 123
    invoke-virtual {v0}, Lcom/google/common/collect/m6$b;->d()Lcom/google/common/collect/m6;

    .line 126
    move-result-object v0

    .line 127
    sput-object v0, Landroidx/media3/exoplayer/audio/e;->k:Lcom/google/common/collect/m6;

    .line 129
    return-void
.end method

.method private constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/audio/e$d;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    const/4 v0, 0x0

    move v1, v0

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_0

    .line 9
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/exoplayer/audio/e$d;

    .line 10
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    iget v4, v2, Landroidx/media3/exoplayer/audio/e$d;->a:I

    invoke-virtual {v3, v4, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    move p1, v0

    .line 11
    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    .line 12
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/audio/e$d;

    iget v1, v1, Landroidx/media3/exoplayer/audio/e$d;->b:I

    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    move-result p1

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 13
    :cond_1
    iput p1, p0, Landroidx/media3/exoplayer/audio/e;->b:I

    .line 14
    invoke-static {p2}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e;->c:Lcom/google/common/collect/k6;

    .line 15
    invoke-static {p3}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e;->d:Lcom/google/common/collect/k6;

    return-void
.end method

.method synthetic constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/media3/exoplayer/audio/e$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/audio/e;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>([II)V
    .locals 1
    .param p1    # [I
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/audio/e;->d([II)Lcom/google/common/collect/k6;

    move-result-object p1

    sget-object p2, Landroidx/media3/exoplayer/audio/e;->g:Lcom/google/common/collect/k6;

    sget-object v0, Landroidx/media3/exoplayer/audio/e;->h:Lcom/google/common/collect/k6;

    .line 3
    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/exoplayer/audio/e;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method constructor <init>([IILjava/util/List;Ljava/util/List;)V
    .locals 0
    .param p1    # [I
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([II",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 4
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/audio/e;->d([II)Lcom/google/common/collect/k6;

    move-result-object p1

    .line 5
    invoke-direct {p0, p1, p3, p4}, Landroidx/media3/exoplayer/audio/e;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method static synthetic a(Ljava/util/List;)Lcom/google/common/collect/k6;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/audio/e;->c(Ljava/util/List;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static b()Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 3
    const-string v1, "Amazon"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_1

    .line 11
    const-string v1, "Xiaomi"

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return v0

    .line 22
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 23
    return v0
.end method

.method private static c(Ljava/util/List;)Lcom/google/common/collect/k6;
    .locals 6
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .annotation build Landroidx/annotation/x0;
        value = 0x21
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/media/AudioProfile;",
            ">;)",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/exoplayer/audio/e$d;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    const/4 v1, 0x2

    .line 7
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Ljava/util/HashSet;

    .line 13
    const/16 v3, 0xc

    .line 15
    filled-new-array {v3}, [I

    .line 18
    move-result-object v3

    .line 19
    invoke-static {v3}, Lcom/google/common/primitives/l;->c([I)Ljava/util/List;

    .line 22
    move-result-object v3

    .line 23
    invoke-direct {v2, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 26
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    const/4 v1, 0x0

    .line 30
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 33
    move-result v2

    .line 34
    if-ge v1, v2, :cond_3

    .line 36
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object v2

    .line 40
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/a;->a(Ljava/lang/Object;)Landroid/media/AudioProfile;

    .line 43
    move-result-object v2

    .line 44
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/b;->a(Landroid/media/AudioProfile;)I

    .line 47
    move-result v3

    .line 48
    const/4 v4, 0x1

    .line 49
    if-ne v3, v4, :cond_0

    .line 51
    goto :goto_1

    .line 52
    :cond_0
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/c;->a(Landroid/media/AudioProfile;)I

    .line 55
    move-result v3

    .line 56
    invoke-static {v3}, Landroidx/media3/common/util/r1;->p1(I)Z

    .line 59
    move-result v4

    .line 60
    if-nez v4, :cond_1

    .line 62
    sget-object v4, Landroidx/media3/exoplayer/audio/e;->k:Lcom/google/common/collect/m6;

    .line 64
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    move-result-object v5

    .line 68
    invoke-virtual {v4, v5}, Lcom/google/common/collect/m6;->containsKey(Ljava/lang/Object;)Z

    .line 71
    move-result v4

    .line 72
    if-nez v4, :cond_1

    .line 74
    goto :goto_1

    .line 75
    :cond_1
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 82
    move-result v4

    .line 83
    if-eqz v4, :cond_2

    .line 85
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    move-result-object v3

    .line 93
    check-cast v3, Ljava/util/Set;

    .line 95
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    check-cast v3, Ljava/util/Set;

    .line 100
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/d;->a(Landroid/media/AudioProfile;)[I

    .line 103
    move-result-object v2

    .line 104
    invoke-static {v2}, Lcom/google/common/primitives/l;->c([I)Ljava/util/List;

    .line 107
    move-result-object v2

    .line 108
    invoke-interface {v3, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 111
    goto :goto_1

    .line 112
    :cond_2
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    move-result-object v3

    .line 116
    new-instance v4, Ljava/util/HashSet;

    .line 118
    invoke-static {v2}, Landroidx/media3/exoplayer/audio/d;->a(Landroid/media/AudioProfile;)[I

    .line 121
    move-result-object v2

    .line 122
    invoke-static {v2}, Lcom/google/common/primitives/l;->c([I)Ljava/util/List;

    .line 125
    move-result-object v2

    .line 126
    invoke-direct {v4, v2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 129
    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 134
    goto :goto_0

    .line 135
    :cond_3
    invoke-static {}, Lcom/google/common/collect/k6;->s()Lcom/google/common/collect/k6$a;

    .line 138
    move-result-object p0

    .line 139
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    .line 142
    move-result-object v0

    .line 143
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 146
    move-result-object v0

    .line 147
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 150
    move-result v1

    .line 151
    if-eqz v1, :cond_4

    .line 153
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 156
    move-result-object v1

    .line 157
    check-cast v1, Ljava/util/Map$Entry;

    .line 159
    new-instance v2, Landroidx/media3/exoplayer/audio/e$d;

    .line 161
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 164
    move-result-object v3

    .line 165
    check-cast v3, Ljava/lang/Integer;

    .line 167
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 170
    move-result v3

    .line 171
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 174
    move-result-object v1

    .line 175
    check-cast v1, Ljava/util/Set;

    .line 177
    invoke-direct {v2, v3, v1}, Landroidx/media3/exoplayer/audio/e$d;-><init>(ILjava/util/Set;)V

    .line 180
    invoke-virtual {p0, v2}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 183
    goto :goto_2

    .line 184
    :cond_4
    invoke-virtual {p0}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 187
    move-result-object p0

    .line 188
    return-object p0
.end method

.method private static d([II)Lcom/google/common/collect/k6;
    .locals 4
    .param p0    # [I
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([II)",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/exoplayer/audio/e$d;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/collect/k6;->s()Lcom/google/common/collect/k6$a;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 8
    new-array p0, v1, [I

    .line 10
    :cond_0
    :goto_0
    array-length v2, p0

    .line 11
    if-ge v1, v2, :cond_1

    .line 13
    aget v2, p0, v1

    .line 15
    new-instance v3, Landroidx/media3/exoplayer/audio/e$d;

    .line 17
    invoke-direct {v3, v2, p1}, Landroidx/media3/exoplayer/audio/e$d;-><init>(II)V

    .line 20
    invoke-virtual {v0, v3}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-virtual {v0}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method

.method public static e(Landroid/content/Context;)Landroidx/media3/exoplayer/audio/e;
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/h;->i:Landroidx/media3/common/h;

    .line 3
    sget-object v1, Landroidx/media3/exoplayer/audio/e;->h:Lcom/google/common/collect/k6;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {p0, v0, v2, v1}, Landroidx/media3/exoplayer/audio/e;->i(Landroid/content/Context;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static f(Landroid/content/Context;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;)Landroidx/media3/exoplayer/audio/e;
    .locals 1
    .param p2    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/audio/e;->h:Lcom/google/common/collect/k6;

    .line 3
    invoke-static {p0, p1, p2, v0}, Landroidx/media3/exoplayer/audio/e;->i(Landroid/content/Context;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static g(Landroid/content/Context;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;
    .locals 0
    .param p2    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/media3/common/h;",
            "Landroid/media/AudioDeviceInfo;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/media3/exoplayer/audio/e;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/media3/exoplayer/audio/e;->i(Landroid/content/Context;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static h(Landroid/content/Context;Landroid/content/Intent;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;
    .locals 5
    .param p1    # Landroid/content/Intent;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "InlinedApi"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/content/Intent;",
            "Landroidx/media3/common/h;",
            "Landroid/media/AudioDeviceInfo;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/media3/exoplayer/audio/e;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/audio/m;->c(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0x21

    .line 7
    if-eqz p3, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    if-lt p3, v1, :cond_1

    .line 14
    invoke-static {v0, p2}, Landroidx/media3/exoplayer/audio/e$c;->b(Landroid/media/AudioManager;Landroidx/media3/common/h;)Landroid/media/AudioDeviceInfo;

    .line 17
    move-result-object p3

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p3, 0x0

    .line 20
    :goto_0
    if-eqz p3, :cond_2

    .line 22
    invoke-static {p3}, Landroidx/media3/exoplayer/audio/d2;->g(Landroid/media/AudioDeviceInfo;)Lcom/google/common/collect/k6;

    .line 25
    move-result-object v2

    .line 26
    goto :goto_1

    .line 27
    :cond_2
    sget-object v2, Landroidx/media3/exoplayer/audio/e;->g:Lcom/google/common/collect/k6;

    .line 29
    :goto_1
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 31
    const-string v4, "android.hardware.type.automotive"

    .line 33
    if-lt v3, v1, :cond_4

    .line 35
    invoke-static {p0}, Landroidx/media3/common/util/r1;->y1(Landroid/content/Context;)Z

    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_3

    .line 41
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1, v4}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_4

    .line 51
    :cond_3
    invoke-static {v0, p2, v2, p4}, Landroidx/media3/exoplayer/audio/e$c;->a(Landroid/media/AudioManager;Landroidx/media3/common/h;Ljava/util/List;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;

    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :cond_4
    invoke-static {v0, p3}, Landroidx/media3/exoplayer/audio/e;->q(Landroid/media/AudioManager;Landroid/media/AudioDeviceInfo;)Z

    .line 59
    move-result p3

    .line 60
    if-eqz p3, :cond_5

    .line 62
    new-instance p0, Landroidx/media3/exoplayer/audio/e;

    .line 64
    sget-object p1, Landroidx/media3/exoplayer/audio/e$d;->d:Landroidx/media3/exoplayer/audio/e$d;

    .line 66
    invoke-static {p1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 69
    move-result-object p1

    .line 70
    invoke-direct {p0, p1, v2, p4}, Landroidx/media3/exoplayer/audio/e;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 73
    return-object p0

    .line 74
    :cond_5
    new-instance p3, Lcom/google/common/collect/y6$a;

    .line 76
    invoke-direct {p3}, Lcom/google/common/collect/y6$a;-><init>()V

    .line 79
    const/4 v0, 0x2

    .line 80
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {p3, v0}, Lcom/google/common/collect/y6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/y6$a;

    .line 87
    const/16 v0, 0x1d

    .line 89
    const/16 v1, 0xa

    .line 91
    if-lt v3, v0, :cond_7

    .line 93
    invoke-static {p0}, Landroidx/media3/common/util/r1;->y1(Landroid/content/Context;)Z

    .line 96
    move-result v0

    .line 97
    if-nez v0, :cond_6

    .line 99
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 102
    move-result-object v0

    .line 103
    invoke-virtual {v0, v4}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_7

    .line 109
    :cond_6
    invoke-static {p2}, Landroidx/media3/exoplayer/audio/e$b;->a(Landroidx/media3/common/h;)Lcom/google/common/collect/k6;

    .line 112
    move-result-object p0

    .line 113
    invoke-virtual {p3, p0}, Lcom/google/common/collect/y6$a;->l(Ljava/lang/Iterable;)Lcom/google/common/collect/y6$a;

    .line 116
    new-instance p0, Landroidx/media3/exoplayer/audio/e;

    .line 118
    invoke-virtual {p3}, Lcom/google/common/collect/y6$a;->o()Lcom/google/common/collect/y6;

    .line 121
    move-result-object p1

    .line 122
    invoke-static {p1}, Lcom/google/common/primitives/l;->E(Ljava/util/Collection;)[I

    .line 125
    move-result-object p1

    .line 126
    invoke-static {p1, v1}, Landroidx/media3/exoplayer/audio/e;->d([II)Lcom/google/common/collect/k6;

    .line 129
    move-result-object p1

    .line 130
    invoke-direct {p0, p1, v2, p4}, Landroidx/media3/exoplayer/audio/e;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 133
    return-object p0

    .line 134
    :cond_7
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 137
    move-result-object p0

    .line 138
    const-string p2, "use_external_surround_sound_flag"

    .line 140
    const/4 v0, 0x0

    .line 141
    invoke-static {p0, p2, v0}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 144
    move-result p2

    .line 145
    const/4 v3, 0x1

    .line 146
    if-ne p2, v3, :cond_8

    .line 148
    move p2, v3

    .line 149
    goto :goto_2

    .line 150
    :cond_8
    move p2, v0

    .line 151
    :goto_2
    if-nez p2, :cond_9

    .line 153
    invoke-static {}, Landroidx/media3/exoplayer/audio/e;->b()Z

    .line 156
    move-result v4

    .line 157
    if-eqz v4, :cond_a

    .line 159
    :cond_9
    const-string v4, "external_surround_sound_enabled"

    .line 161
    invoke-static {p0, v4, v0}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 164
    move-result p0

    .line 165
    if-ne p0, v3, :cond_a

    .line 167
    sget-object p0, Landroidx/media3/exoplayer/audio/e;->j:Lcom/google/common/collect/k6;

    .line 169
    invoke-virtual {p3, p0}, Lcom/google/common/collect/y6$a;->l(Ljava/lang/Iterable;)Lcom/google/common/collect/y6$a;

    .line 172
    :cond_a
    if-eqz p1, :cond_c

    .line 174
    if-nez p2, :cond_c

    .line 176
    const-string p0, "android.media.extra.AUDIO_PLUG_STATE"

    .line 178
    invoke-virtual {p1, p0, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 181
    move-result p0

    .line 182
    if-ne p0, v3, :cond_c

    .line 184
    const-string p0, "android.media.extra.ENCODINGS"

    .line 186
    invoke-virtual {p1, p0}, Landroid/content/Intent;->getIntArrayExtra(Ljava/lang/String;)[I

    .line 189
    move-result-object p0

    .line 190
    if-eqz p0, :cond_b

    .line 192
    invoke-static {p0}, Lcom/google/common/primitives/l;->c([I)Ljava/util/List;

    .line 195
    move-result-object p0

    .line 196
    invoke-virtual {p3, p0}, Lcom/google/common/collect/y6$a;->l(Ljava/lang/Iterable;)Lcom/google/common/collect/y6$a;

    .line 199
    :cond_b
    new-instance p0, Landroidx/media3/exoplayer/audio/e;

    .line 201
    invoke-virtual {p3}, Lcom/google/common/collect/y6$a;->o()Lcom/google/common/collect/y6;

    .line 204
    move-result-object p2

    .line 205
    invoke-static {p2}, Lcom/google/common/primitives/l;->E(Ljava/util/Collection;)[I

    .line 208
    move-result-object p2

    .line 209
    const-string p3, "android.media.extra.MAX_CHANNEL_COUNT"

    .line 211
    invoke-virtual {p1, p3, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 214
    move-result p1

    .line 215
    invoke-static {p2, p1}, Landroidx/media3/exoplayer/audio/e;->d([II)Lcom/google/common/collect/k6;

    .line 218
    move-result-object p1

    .line 219
    invoke-direct {p0, p1, v2, p4}, Landroidx/media3/exoplayer/audio/e;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 222
    return-object p0

    .line 223
    :cond_c
    new-instance p0, Landroidx/media3/exoplayer/audio/e;

    .line 225
    invoke-virtual {p3}, Lcom/google/common/collect/y6$a;->o()Lcom/google/common/collect/y6;

    .line 228
    move-result-object p1

    .line 229
    invoke-static {p1}, Lcom/google/common/primitives/l;->E(Ljava/util/Collection;)[I

    .line 232
    move-result-object p1

    .line 233
    invoke-static {p1, v1}, Landroidx/media3/exoplayer/audio/e;->d([II)Lcom/google/common/collect/k6;

    .line 236
    move-result-object p1

    .line 237
    invoke-direct {p0, p1, v2, p4}, Landroidx/media3/exoplayer/audio/e;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 240
    return-object p0
.end method

.method static i(Landroid/content/Context;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;
    .locals 2
    .param p2    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "UnprotectedReceiver"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroidx/media3/common/h;",
            "Landroid/media/AudioDeviceInfo;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/media3/exoplayer/audio/e;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/content/IntentFilter;

    .line 3
    const-string v1, "android.media.action.HDMI_AUDIO_PLUG"

    .line 5
    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p0, v1, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {p0, v0, p1, p2, p3}, Landroidx/media3/exoplayer/audio/e;->h(Landroid/content/Context;Landroid/content/Intent;Landroidx/media3/common/h;Landroid/media/AudioDeviceInfo;Ljava/util/List;)Landroidx/media3/exoplayer/audio/e;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private static j(I)I
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1c

    .line 5
    if-gt v0, v1, :cond_2

    .line 7
    const/4 v1, 0x7

    .line 8
    if-ne p0, v1, :cond_0

    .line 10
    const/16 p0, 0x8

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x3

    .line 14
    if-eq p0, v1, :cond_1

    .line 16
    const/4 v1, 0x4

    .line 17
    if-eq p0, v1, :cond_1

    .line 19
    const/4 v1, 0x5

    .line 20
    if-ne p0, v1, :cond_2

    .line 22
    :cond_1
    const/4 p0, 0x6

    .line 23
    :cond_2
    :goto_0
    const/16 v1, 0x1a

    .line 25
    if-gt v0, v1, :cond_3

    .line 27
    const-string v0, "fugu"

    .line 29
    sget-object v1, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_3

    .line 37
    const/4 v0, 0x1

    .line 38
    if-ne p0, v0, :cond_3

    .line 40
    const/4 p0, 0x2

    .line 41
    :cond_3
    invoke-static {p0}, Landroidx/media3/common/util/r1;->d0(I)I

    .line 44
    move-result p0

    .line 45
    return p0
.end method

.method static m()Landroid/net/Uri;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/exoplayer/audio/e;->b()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "external_surround_sound_enabled"

    .line 9
    invoke-static {v0}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return-object v0
.end method

.method private static q(Landroid/media/AudioManager;Landroid/media/AudioDeviceInfo;)Z
    .locals 4
    .param p1    # Landroid/media/AudioDeviceInfo;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    if-nez p1, :cond_0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    const/4 p1, 0x2

    .line 9
    invoke-virtual {p0, p1}, Landroid/media/AudioManager;->getDevices(I)[Landroid/media/AudioDeviceInfo;

    .line 12
    move-result-object p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-array p0, v1, [Landroid/media/AudioDeviceInfo;

    .line 16
    aput-object p1, p0, v0

    .line 18
    :goto_0
    array-length p1, p0

    .line 19
    move v2, v0

    .line 20
    :goto_1
    if-ge v2, p1, :cond_2

    .line 22
    aget-object v3, p0, v2

    .line 24
    invoke-virtual {v3}, Landroid/media/AudioDeviceInfo;->getType()I

    .line 27
    move-result v3

    .line 28
    invoke-static {v3}, Landroidx/media3/exoplayer/audio/r1;->a(I)Z

    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_1

    .line 34
    return v1

    .line 35
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    return v0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Landroidx/media3/exoplayer/audio/e;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/media3/exoplayer/audio/e;

    .line 13
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    .line 15
    iget-object v3, p1, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    .line 17
    invoke-static {v1, v3}, Landroidx/media3/common/util/r1;->B(Landroid/util/SparseArray;Landroid/util/SparseArray;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 23
    iget v1, p0, Landroidx/media3/exoplayer/audio/e;->b:I

    .line 25
    iget v3, p1, Landroidx/media3/exoplayer/audio/e;->b:I

    .line 27
    if-ne v1, v3, :cond_2

    .line 29
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e;->c:Lcom/google/common/collect/k6;

    .line 31
    iget-object v3, p1, Landroidx/media3/exoplayer/audio/e;->c:Lcom/google/common/collect/k6;

    .line 33
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_2

    .line 39
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e;->d:Lcom/google/common/collect/k6;

    .line 41
    iget-object p1, p1, Landroidx/media3/exoplayer/audio/e;->d:Lcom/google/common/collect/k6;

    .line 43
    invoke-static {v1, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_2

    .line 49
    return v0

    .line 50
    :cond_2
    return v2
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/audio/e;->b:I

    .line 3
    mul-int/lit8 v0, v0, 0x1f

    .line 5
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    .line 7
    invoke-static {v1}, Landroidx/media3/common/util/r1;->C(Landroid/util/SparseArray;)I

    .line 10
    move-result v1

    .line 11
    add-int/2addr v1, v0

    .line 12
    mul-int/lit8 v1, v1, 0x1f

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e;->c:Lcom/google/common/collect/k6;

    .line 16
    invoke-static {v0}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 19
    move-result v0

    .line 20
    add-int/2addr v0, v1

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 23
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e;->d:Lcom/google/common/collect/k6;

    .line 25
    invoke-static {v1}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, v0

    .line 30
    return v1
.end method

.method public k(Landroidx/media3/common/m0;)Landroid/util/Pair;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/m0;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/h;->i:Landroidx/media3/common/h;

    .line 3
    invoke-virtual {p0, p1, v0}, Landroidx/media3/exoplayer/audio/e;->l(Landroidx/media3/common/m0;Landroidx/media3/common/h;)Landroid/util/Pair;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public l(Landroidx/media3/common/m0;Landroidx/media3/common/h;)Landroid/util/Pair;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/m0;",
            "Landroidx/media3/common/h;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iget-object v1, p1, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    .line 8
    invoke-static {v0, v1}, Landroidx/media3/common/h1;->g(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    move-result v0

    .line 12
    sget-object v1, Landroidx/media3/exoplayer/audio/e;->k:Lcom/google/common/collect/m6;

    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v1, v2}, Lcom/google/common/collect/m6;->containsKey(Ljava/lang/Object;)Z

    .line 21
    move-result v1

    .line 22
    const/4 v2, 0x0

    .line 23
    if-nez v1, :cond_0

    .line 25
    return-object v2

    .line 26
    :cond_0
    const/16 v1, 0x12

    .line 28
    if-ne v0, v1, :cond_1

    .line 30
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    .line 32
    invoke-static {v3, v1}, Landroidx/media3/common/util/r1;->z(Landroid/util/SparseArray;I)Z

    .line 35
    move-result v3

    .line 36
    if-nez v3, :cond_1

    .line 38
    const/4 v0, 0x6

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/16 v3, 0x8

    .line 42
    if-ne v0, v3, :cond_2

    .line 44
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    .line 46
    invoke-static {v4, v3}, Landroidx/media3/common/util/r1;->z(Landroid/util/SparseArray;I)Z

    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_3

    .line 52
    :cond_2
    const/16 v3, 0x1e

    .line 54
    if-ne v0, v3, :cond_4

    .line 56
    iget-object v4, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    .line 58
    invoke-static {v4, v3}, Landroidx/media3/common/util/r1;->z(Landroid/util/SparseArray;I)Z

    .line 61
    move-result v3

    .line 62
    if-nez v3, :cond_4

    .line 64
    :cond_3
    const/4 v0, 0x7

    .line 65
    :cond_4
    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    .line 67
    invoke-static {v3, v0}, Landroidx/media3/common/util/r1;->z(Landroid/util/SparseArray;I)Z

    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_5

    .line 73
    return-object v2

    .line 74
    :cond_5
    iget-object v3, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    .line 76
    invoke-virtual {v3, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 79
    move-result-object v3

    .line 80
    check-cast v3, Landroidx/media3/exoplayer/audio/e$d;

    .line 82
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    iget v4, p1, Landroidx/media3/common/m0;->H:I

    .line 87
    const/4 v5, -0x1

    .line 88
    if-eq v4, v5, :cond_8

    .line 90
    if-ne v0, v1, :cond_6

    .line 92
    goto :goto_1

    .line 93
    :cond_6
    iget-object p1, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 95
    const-string p2, "audio/vnd.dts.uhd;profile=p2"

    .line 97
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    move-result p1

    .line 101
    if-eqz p1, :cond_7

    .line 103
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 105
    const/16 p2, 0x21

    .line 107
    if-ge p1, p2, :cond_7

    .line 109
    const/16 p1, 0xa

    .line 111
    if-le v4, p1, :cond_a

    .line 113
    return-object v2

    .line 114
    :cond_7
    invoke-virtual {v3, v4}, Landroidx/media3/exoplayer/audio/e$d;->c(I)Z

    .line 117
    move-result p1

    .line 118
    if-nez p1, :cond_a

    .line 120
    return-object v2

    .line 121
    :cond_8
    :goto_1
    iget p1, p1, Landroidx/media3/common/m0;->I:I

    .line 123
    if-eq p1, v5, :cond_9

    .line 125
    goto :goto_2

    .line 126
    :cond_9
    const p1, 0xbb80

    .line 129
    :goto_2
    invoke-virtual {v3, p1, p2}, Landroidx/media3/exoplayer/audio/e$d;->b(ILandroidx/media3/common/h;)I

    .line 132
    move-result v4

    .line 133
    :cond_a
    invoke-static {v4}, Landroidx/media3/exoplayer/audio/e;->j(I)I

    .line 136
    move-result p1

    .line 137
    if-nez p1, :cond_b

    .line 139
    return-object v2

    .line 140
    :cond_b
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    move-result-object p2

    .line 144
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 147
    move-result-object p1

    .line 148
    invoke-static {p2, p1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 151
    move-result-object p1

    .line 152
    return-object p1
.end method

.method public n()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/audio/e;->b:I

    .line 3
    return v0
.end method

.method public o()Lcom/google/common/collect/k6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e;->d:Lcom/google/common/collect/k6;

    .line 3
    return-object v0
.end method

.method public p()Lcom/google/common/collect/k6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e;->c:Lcom/google/common/collect/k6;

    .line 3
    return-object v0
.end method

.method public r(Landroidx/media3/common/m0;)Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/common/h;->i:Landroidx/media3/common/h;

    .line 3
    invoke-virtual {p0, p1, v0}, Landroidx/media3/exoplayer/audio/e;->s(Landroidx/media3/common/m0;Landroidx/media3/common/h;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public s(Landroidx/media3/common/m0;Landroidx/media3/common/h;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/audio/e;->l(Landroidx/media3/common/m0;Landroidx/media3/common/h;)Landroid/util/Pair;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/4 p1, 0x1

    .line 8
    return p1

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    return p1
.end method

.method public t(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    .line 3
    invoke-static {v0, p1}, Landroidx/media3/common/util/r1;->z(Landroid/util/SparseArray;I)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "AudioCapabilities[maxChannelCount="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/media3/exoplayer/audio/e;->b:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", audioProfiles="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e;->a:Landroid/util/SparseArray;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", speakerLayoutChannelMasks="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e;->c:Lcom/google/common/collect/k6;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    const-string v1, ", spatializerChannelMasks="

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/e;->d:Lcom/google/common/collect/k6;

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    const-string v1, "]"

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object v0

    .line 52
    return-object v0
.end method
