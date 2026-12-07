.class public final Landroidx/camera/camera2/internal/k5;
.super Ljava/lang/Object;
.source "StreamUseCaseUtil.java"


# static fields
.field private static final a:Ljava/lang/String;

.field public static final b:Landroidx/camera/core/impl/w0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/w0$a<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private static final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Ljava/util/Set<",
            "Landroidx/camera/core/impl/t3$b;",
            ">;>;"
        }
    .end annotation
.end field

.field private static final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Ljava/util/Set<",
            "Landroidx/camera/core/impl/t3$b;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .prologue
    const-string v0, "StreamUseCaseUtil"

    sput-object v0, Landroidx/camera/camera2/internal/k5;->a:Ljava/lang/String;

    .line 1
    const-string v0, "camera2.streamSpec.streamUseCase"

    .line 3
    sget-object v1, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 5
    invoke-static {v0, v1}, Landroidx/camera/core/impl/w0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/w0$a;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Landroidx/camera/camera2/internal/k5;->b:Landroidx/camera/core/impl/w0$a;

    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 16
    sput-object v0, Landroidx/camera/camera2/internal/k5;->c:Ljava/util/Map;

    .line 18
    new-instance v1, Ljava/util/HashMap;

    .line 20
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 23
    sput-object v1, Landroidx/camera/camera2/internal/k5;->d:Ljava/util/Map;

    .line 25
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 27
    const/16 v3, 0x21

    .line 29
    if-lt v2, v3, :cond_0

    .line 31
    new-instance v2, Ljava/util/HashSet;

    .line 33
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 36
    sget-object v3, Landroidx/camera/core/impl/t3$b;->PREVIEW:Landroidx/camera/core/impl/t3$b;

    .line 38
    invoke-virtual {v2, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 41
    sget-object v4, Landroidx/camera/core/impl/t3$b;->METERING_REPEATING:Landroidx/camera/core/impl/t3$b;

    .line 43
    invoke-virtual {v2, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 46
    const-wide/16 v5, 0x4

    .line 48
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 51
    move-result-object v7

    .line 52
    invoke-interface {v0, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    new-instance v2, Ljava/util/HashSet;

    .line 57
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 60
    invoke-virtual {v2, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 63
    invoke-virtual {v2, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 66
    sget-object v4, Landroidx/camera/core/impl/t3$b;->IMAGE_ANALYSIS:Landroidx/camera/core/impl/t3$b;

    .line 68
    invoke-virtual {v2, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 71
    const-wide/16 v7, 0x1

    .line 73
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 76
    move-result-object v4

    .line 77
    invoke-interface {v0, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    new-instance v2, Ljava/util/HashSet;

    .line 82
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 85
    sget-object v4, Landroidx/camera/core/impl/t3$b;->IMAGE_CAPTURE:Landroidx/camera/core/impl/t3$b;

    .line 87
    invoke-virtual {v2, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 90
    const-wide/16 v7, 0x2

    .line 92
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 95
    move-result-object v7

    .line 96
    invoke-interface {v0, v7, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    new-instance v2, Ljava/util/HashSet;

    .line 101
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 104
    sget-object v7, Landroidx/camera/core/impl/t3$b;->VIDEO_CAPTURE:Landroidx/camera/core/impl/t3$b;

    .line 106
    invoke-virtual {v2, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 109
    const-wide/16 v8, 0x3

    .line 111
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 114
    move-result-object v10

    .line 115
    invoke-interface {v0, v10, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    new-instance v0, Ljava/util/HashSet;

    .line 120
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 123
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 126
    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 129
    invoke-virtual {v0, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 132
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 135
    move-result-object v2

    .line 136
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 139
    new-instance v0, Ljava/util/HashSet;

    .line 141
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 144
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 147
    invoke-virtual {v0, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 150
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 153
    move-result-object v2

    .line 154
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    :cond_0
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

.method public static a(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)Z
    .locals 8
    .param p0    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroidx/camera/core/impl/a;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroidx/camera/core/impl/s3<",
            "*>;>;",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/h3;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 6
    move-result v2

    .line 7
    const/4 v3, 0x1

    .line 8
    if-ge v1, v2, :cond_5

    .line 10
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Landroidx/camera/core/impl/h3;

    .line 16
    invoke-virtual {v2}, Landroidx/camera/core/impl/h3;->f()J

    .line 19
    move-result-wide v4

    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    move-result-object v2

    .line 24
    invoke-interface {p0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 30
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    move-result-object v2

    .line 34
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Landroidx/camera/core/impl/a;

    .line 40
    invoke-virtual {v2}, Landroidx/camera/core/impl/a;->b()Ljava/util/List;

    .line 43
    move-result-object v6

    .line 44
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 47
    move-result v6

    .line 48
    if-ne v6, v3, :cond_0

    .line 50
    invoke-virtual {v2}, Landroidx/camera/core/impl/a;->b()Ljava/util/List;

    .line 53
    move-result-object v3

    .line 54
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Landroidx/camera/core/impl/t3$b;

    .line 60
    goto :goto_1

    .line 61
    :cond_0
    sget-object v3, Landroidx/camera/core/impl/t3$b;->STREAM_SHARING:Landroidx/camera/core/impl/t3$b;

    .line 63
    :goto_1
    invoke-virtual {v2}, Landroidx/camera/core/impl/a;->b()Ljava/util/List;

    .line 66
    move-result-object v2

    .line 67
    invoke-static {v3, v4, v5, v2}, Landroidx/camera/camera2/internal/k5;->g(Landroidx/camera/core/impl/t3$b;JLjava/util/List;)Z

    .line 70
    move-result v2

    .line 71
    if-nez v2, :cond_3

    .line 73
    goto :goto_3

    .line 74
    :cond_1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    move-result-object v2

    .line 78
    invoke-interface {p1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 81
    move-result v2

    .line 82
    if-eqz v2, :cond_4

    .line 84
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 87
    move-result-object v2

    .line 88
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    move-result-object v2

    .line 92
    check-cast v2, Landroidx/camera/core/impl/s3;

    .line 94
    invoke-interface {v2}, Landroidx/camera/core/impl/s3;->l0()Landroidx/camera/core/impl/t3$b;

    .line 97
    move-result-object v3

    .line 98
    invoke-interface {v2}, Landroidx/camera/core/impl/s3;->l0()Landroidx/camera/core/impl/t3$b;

    .line 101
    move-result-object v6

    .line 102
    sget-object v7, Landroidx/camera/core/impl/t3$b;->STREAM_SHARING:Landroidx/camera/core/impl/t3$b;

    .line 104
    if-ne v6, v7, :cond_2

    .line 106
    check-cast v2, Landroidx/camera/core/streamsharing/h;

    .line 108
    invoke-virtual {v2}, Landroidx/camera/core/streamsharing/h;->p0()Ljava/util/List;

    .line 111
    move-result-object v2

    .line 112
    goto :goto_2

    .line 113
    :cond_2
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 115
    :goto_2
    invoke-static {v3, v4, v5, v2}, Landroidx/camera/camera2/internal/k5;->g(Landroidx/camera/core/impl/t3$b;JLjava/util/List;)Z

    .line 118
    move-result v2

    .line 119
    if-nez v2, :cond_3

    .line 121
    :goto_3
    return v0

    .line 122
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 124
    goto :goto_0

    .line 125
    :cond_4
    new-instance p0, Ljava/lang/AssertionError;

    .line 127
    const-string p1, "SurfaceConfig does not map to any use case"

    .line 129
    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 132
    throw p0

    .line 133
    :cond_5
    return v3
.end method

.method private static b(Ljava/util/Set;Ljava/util/Set;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p1

    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/Long;

    .line 17
    invoke-interface {p0, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    const/4 p0, 0x0

    .line 24
    return p0

    .line 25
    :cond_1
    const/4 p0, 0x1

    .line 26
    return p0
.end method

.method public static c(Landroidx/camera/camera2/internal/compat/w;Ljava/util/List;)Z
    .locals 6
    .param p0    # Landroidx/camera/camera2/internal/compat/w;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/camera2/internal/compat/w;",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/h3;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x21

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    invoke-static {}, Landroidx/camera/camera2/internal/j5;->a()Landroid/hardware/camera2/CameraCharacteristics$Key;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, Landroidx/camera/camera2/internal/compat/w;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    .line 16
    move-result-object p0

    .line 17
    check-cast p0, [J

    .line 19
    if-eqz p0, :cond_5

    .line 21
    array-length v0, p0

    .line 22
    if-nez v0, :cond_1

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    new-instance v0, Ljava/util/HashSet;

    .line 27
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 30
    array-length v1, p0

    .line 31
    move v3, v2

    .line 32
    :goto_0
    if-ge v3, v1, :cond_2

    .line 34
    aget-wide v4, p0, v3

    .line 36
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 43
    add-int/lit8 v3, v3, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 49
    move-result-object p0

    .line 50
    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_4

    .line 56
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Landroidx/camera/core/impl/h3;

    .line 62
    invoke-virtual {p1}, Landroidx/camera/core/impl/h3;->f()J

    .line 65
    move-result-wide v3

    .line 66
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_3

    .line 76
    goto :goto_1

    .line 77
    :cond_4
    const/4 p0, 0x1

    .line 78
    return p0

    .line 79
    :cond_5
    :goto_1
    return v2
.end method

.method public static d(Ljava/util/List;Ljava/util/List;)Z
    .locals 3
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/a;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/s3<",
            "*>;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroidx/camera/core/impl/a;

    .line 18
    invoke-virtual {v0}, Landroidx/camera/core/impl/a;->b()Ljava/util/List;

    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Landroidx/camera/core/impl/t3$b;

    .line 28
    invoke-virtual {v0}, Landroidx/camera/core/impl/a;->e()Landroidx/camera/core/impl/w0;

    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0, v1}, Landroidx/camera/camera2/internal/k5;->j(Landroidx/camera/core/impl/w0;Landroidx/camera/core/impl/t3$b;)Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_0

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 42
    move-result-object p0

    .line 43
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_3

    .line 49
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    move-result-object p1

    .line 53
    check-cast p1, Landroidx/camera/core/impl/s3;

    .line 55
    invoke-interface {p1}, Landroidx/camera/core/impl/s3;->l0()Landroidx/camera/core/impl/t3$b;

    .line 58
    move-result-object v0

    .line 59
    invoke-static {p1, v0}, Landroidx/camera/camera2/internal/k5;->j(Landroidx/camera/core/impl/w0;Landroidx/camera/core/impl/t3$b;)Z

    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_2

    .line 65
    :goto_0
    const/4 p0, 0x1

    .line 66
    return p0

    .line 67
    :cond_3
    return v1
.end method

.method public static e(Landroidx/camera/core/impl/s3;)Landroidx/camera/camera2/impl/a;
    .locals 3
    .param p0    # Landroidx/camera/core/impl/s3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation build Landroidx/annotation/s0;
        markerClass = {
            Landroidx/camera/camera2/interop/n;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/s3<",
            "*>;)",
            "Landroidx/camera/camera2/impl/a;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/camera/core/impl/h2;->s0()Landroidx/camera/core/impl/h2;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/camera/camera2/impl/a;->P:Landroidx/camera/core/impl/w0$a;

    .line 7
    invoke-interface {p0, v1}, Landroidx/camera/core/impl/u2;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 13
    invoke-interface {p0, v1}, Landroidx/camera/core/impl/u2;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/lang/Long;

    .line 19
    invoke-virtual {v0, v1, v2}, Landroidx/camera/core/impl/h2;->U(Landroidx/camera/core/impl/w0$a;Ljava/lang/Object;)V

    .line 22
    :cond_0
    sget-object v1, Landroidx/camera/core/impl/s3;->D:Landroidx/camera/core/impl/w0$a;

    .line 24
    invoke-interface {p0, v1}, Landroidx/camera/core/impl/u2;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_1

    .line 30
    invoke-interface {p0, v1}, Landroidx/camera/core/impl/u2;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 33
    move-result-object v2

    .line 34
    check-cast v2, Ljava/lang/Boolean;

    .line 36
    invoke-virtual {v0, v1, v2}, Landroidx/camera/core/impl/h2;->U(Landroidx/camera/core/impl/w0$a;Ljava/lang/Object;)V

    .line 39
    :cond_1
    sget-object v1, Landroidx/camera/core/impl/q1;->N:Landroidx/camera/core/impl/w0$a;

    .line 41
    invoke-interface {p0, v1}, Landroidx/camera/core/impl/u2;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 44
    move-result v2

    .line 45
    if-eqz v2, :cond_2

    .line 47
    invoke-interface {p0, v1}, Landroidx/camera/core/impl/u2;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 50
    move-result-object v2

    .line 51
    check-cast v2, Ljava/lang/Integer;

    .line 53
    invoke-virtual {v0, v1, v2}, Landroidx/camera/core/impl/h2;->U(Landroidx/camera/core/impl/w0$a;Ljava/lang/Object;)V

    .line 56
    :cond_2
    sget-object v1, Landroidx/camera/core/impl/t1;->j:Landroidx/camera/core/impl/w0$a;

    .line 58
    invoke-interface {p0, v1}, Landroidx/camera/core/impl/u2;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_3

    .line 64
    invoke-interface {p0, v1}, Landroidx/camera/core/impl/u2;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 67
    move-result-object p0

    .line 68
    check-cast p0, Ljava/lang/Integer;

    .line 70
    invoke-virtual {v0, v1, p0}, Landroidx/camera/core/impl/h2;->U(Landroidx/camera/core/impl/w0$a;Ljava/lang/Object;)V

    .line 73
    :cond_3
    new-instance p0, Landroidx/camera/camera2/impl/a;

    .line 75
    invoke-direct {p0, v0}, Landroidx/camera/camera2/interop/m;-><init>(Landroidx/camera/core/impl/w0;)V

    .line 78
    return-object p0
.end method

.method private static f(Landroidx/camera/core/impl/w0;J)Landroidx/camera/core/impl/w0;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/annotation/s0;
        markerClass = {
            Landroidx/camera/camera2/interop/n;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/camera2/internal/k5;->b:Landroidx/camera/core/impl/w0$a;

    .line 3
    invoke-interface {p0, v0}, Landroidx/camera/core/impl/w0;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-interface {p0, v0}, Landroidx/camera/core/impl/w0;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Ljava/lang/Long;

    .line 15
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 18
    move-result-wide v1

    .line 19
    cmp-long v1, v1, p1

    .line 21
    if-nez v1, :cond_0

    .line 23
    const/4 p0, 0x0

    .line 24
    return-object p0

    .line 25
    :cond_0
    invoke-static {p0}, Landroidx/camera/core/impl/h2;->t0(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/h2;

    .line 28
    move-result-object p0

    .line 29
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p0, v0, p1}, Landroidx/camera/core/impl/h2;->U(Landroidx/camera/core/impl/w0$a;Ljava/lang/Object;)V

    .line 36
    new-instance p1, Landroidx/camera/camera2/impl/a;

    .line 38
    invoke-direct {p1, p0}, Landroidx/camera/camera2/interop/m;-><init>(Landroidx/camera/core/impl/w0;)V

    .line 41
    return-object p1
.end method

.method private static g(Landroidx/camera/core/impl/t3$b;JLjava/util/List;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/t3$b;",
            "J",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/t3$b;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x21

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    return v2

    .line 9
    :cond_0
    sget-object v0, Landroidx/camera/core/impl/t3$b;->STREAM_SHARING:Landroidx/camera/core/impl/t3$b;

    .line 11
    const/4 v1, 0x1

    .line 12
    if-ne p0, v0, :cond_5

    .line 14
    sget-object p0, Landroidx/camera/camera2/internal/k5;->d:Ljava/util/Map;

    .line 16
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    move-result-object v0

    .line 20
    invoke-interface {p0, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_1

    .line 26
    return v2

    .line 27
    :cond_1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 30
    move-result-object p1

    .line 31
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object p0

    .line 35
    check-cast p0, Ljava/util/Set;

    .line 37
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 40
    move-result p1

    .line 41
    invoke-interface {p0}, Ljava/util/Set;->size()I

    .line 44
    move-result p2

    .line 45
    if-eq p1, p2, :cond_2

    .line 47
    return v2

    .line 48
    :cond_2
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 51
    move-result-object p1

    .line 52
    :cond_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    move-result p2

    .line 56
    if-eqz p2, :cond_4

    .line 58
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    move-result-object p2

    .line 62
    check-cast p2, Landroidx/camera/core/impl/t3$b;

    .line 64
    invoke-interface {p0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 67
    move-result p2

    .line 68
    if-nez p2, :cond_3

    .line 70
    return v2

    .line 71
    :cond_4
    return v1

    .line 72
    :cond_5
    sget-object p3, Landroidx/camera/camera2/internal/k5;->c:Ljava/util/Map;

    .line 74
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 77
    move-result-object v0

    .line 78
    invoke-interface {p3, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_6

    .line 84
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 87
    move-result-object p1

    .line 88
    invoke-interface {p3, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    move-result-object p1

    .line 92
    check-cast p1, Ljava/util/Set;

    .line 94
    invoke-interface {p1, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 97
    move-result p0

    .line 98
    if-eqz p0, :cond_6

    .line 100
    return v1

    .line 101
    :cond_6
    return v2
.end method

.method public static h(Landroidx/camera/camera2/internal/compat/w;)Z
    .locals 2
    .param p0    # Landroidx/camera/camera2/internal/compat/w;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/s0;
        markerClass = {
            Landroidx/camera/camera2/interop/n;
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x21

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {}, Landroidx/camera/camera2/internal/j5;->a()Landroid/hardware/camera2/CameraCharacteristics$Key;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0}, Landroidx/camera/camera2/internal/compat/w;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    .line 15
    move-result-object p0

    .line 16
    check-cast p0, [J

    .line 18
    if-eqz p0, :cond_2

    .line 20
    array-length p0, p0

    .line 21
    if-nez p0, :cond_1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    const/4 p0, 0x1

    .line 25
    return p0

    .line 26
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 27
    return p0
.end method

.method private static i(Ljava/util/List;Ljava/util/List;Ljava/util/Set;)Z
    .locals 10
    .annotation build Landroidx/annotation/s0;
        markerClass = {
            Landroidx/camera/camera2/interop/n;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/a;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/s3<",
            "*>;>;",
            "Ljava/util/Set<",
            "Ljava/lang/Long;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v1

    .line 14
    const-wide/16 v2, 0x0

    .line 16
    const/4 v4, 0x1

    .line 17
    const/4 v5, 0x0

    .line 18
    if-eqz v1, :cond_2

    .line 20
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Landroidx/camera/core/impl/a;

    .line 26
    invoke-virtual {p0}, Landroidx/camera/core/impl/a;->e()Landroidx/camera/core/impl/w0;

    .line 29
    move-result-object v1

    .line 30
    sget-object v6, Landroidx/camera/camera2/impl/a;->P:Landroidx/camera/core/impl/w0$a;

    .line 32
    invoke-interface {v1, v6}, Landroidx/camera/core/impl/w0;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_0

    .line 38
    :goto_0
    move v1, v4

    .line 39
    move p0, v5

    .line 40
    goto :goto_1

    .line 41
    :cond_0
    invoke-virtual {p0}, Landroidx/camera/core/impl/a;->e()Landroidx/camera/core/impl/w0;

    .line 44
    move-result-object p0

    .line 45
    invoke-interface {p0, v6}, Landroidx/camera/core/impl/w0;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Ljava/lang/Long;

    .line 51
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 54
    move-result-wide v6

    .line 55
    cmp-long p0, v6, v2

    .line 57
    if-nez p0, :cond_1

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    move p0, v4

    .line 61
    move v1, v5

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    move p0, v5

    .line 64
    move v1, p0

    .line 65
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 68
    move-result-object p1

    .line 69
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 72
    move-result v6

    .line 73
    if-eqz v6, :cond_8

    .line 75
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 78
    move-result-object v6

    .line 79
    check-cast v6, Landroidx/camera/core/impl/s3;

    .line 81
    sget-object v7, Landroidx/camera/camera2/impl/a;->P:Landroidx/camera/core/impl/w0$a;

    .line 83
    invoke-interface {v6, v7}, Landroidx/camera/core/impl/u2;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 86
    move-result v8

    .line 87
    const/4 v9, 0x0

    .line 88
    if-nez v8, :cond_4

    .line 90
    if-nez p0, :cond_3

    .line 92
    :goto_3
    move v1, v4

    .line 93
    goto :goto_2

    .line 94
    :cond_3
    invoke-static {}, Landroidx/camera/camera2/internal/k5;->o()V

    .line 97
    throw v9

    .line 98
    :cond_4
    invoke-interface {v6, v7}, Landroidx/camera/core/impl/u2;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 101
    move-result-object v6

    .line 102
    check-cast v6, Ljava/lang/Long;

    .line 104
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 107
    move-result-wide v7

    .line 108
    cmp-long v7, v7, v2

    .line 110
    if-nez v7, :cond_6

    .line 112
    if-nez p0, :cond_5

    .line 114
    goto :goto_3

    .line 115
    :cond_5
    invoke-static {}, Landroidx/camera/camera2/internal/k5;->o()V

    .line 118
    throw v9

    .line 119
    :cond_6
    if-nez v1, :cond_7

    .line 121
    invoke-virtual {v0, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 124
    move p0, v4

    .line 125
    goto :goto_2

    .line 126
    :cond_7
    invoke-static {}, Landroidx/camera/camera2/internal/k5;->o()V

    .line 129
    throw v9

    .line 130
    :cond_8
    if-nez v1, :cond_9

    .line 132
    invoke-static {p2, v0}, Landroidx/camera/camera2/internal/k5;->b(Ljava/util/Set;Ljava/util/Set;)Z

    .line 135
    move-result p0

    .line 136
    if-eqz p0, :cond_9

    .line 138
    return v4

    .line 139
    :cond_9
    return v5
.end method

.method private static j(Landroidx/camera/core/impl/w0;Landroidx/camera/core/impl/t3$b;)Z
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/core/impl/s3;->D:Landroidx/camera/core/impl/w0$a;

    .line 3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 5
    invoke-interface {p0, v0, v1}, Landroidx/camera/core/impl/w0;->f(Landroidx/camera/core/impl/w0$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ljava/lang/Boolean;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    return v1

    .line 19
    :cond_0
    sget-object v0, Landroidx/camera/core/impl/q1;->N:Landroidx/camera/core/impl/w0$a;

    .line 21
    invoke-interface {p0, v0}, Landroidx/camera/core/impl/w0;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_1

    .line 27
    return v1

    .line 28
    :cond_1
    invoke-interface {p0, v0}, Landroidx/camera/core/impl/w0;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 31
    move-result-object p0

    .line 32
    check-cast p0, Ljava/lang/Integer;

    .line 34
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 37
    move-result p0

    .line 38
    invoke-static {p1, p0}, Landroidx/camera/camera2/internal/z5;->b(Landroidx/camera/core/impl/t3$b;I)I

    .line 41
    move-result p0

    .line 42
    const/4 p1, 0x5

    .line 43
    if-ne p0, p1, :cond_2

    .line 45
    const/4 p0, 0x1

    .line 46
    return p0

    .line 47
    :cond_2
    return v1
.end method

.method public static k(Landroidx/camera/camera2/internal/compat/w;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)Z
    .locals 7
    .param p0    # Landroidx/camera/camera2/internal/compat/w;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/s0;
        markerClass = {
            Landroidx/camera/camera2/interop/n;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/camera2/internal/compat/w;",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/a;",
            ">;",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/s3<",
            "*>;",
            "Landroidx/camera/core/impl/f3;",
            ">;",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/a;",
            "Landroidx/camera/core/impl/f3;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x21

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v0, v1, :cond_0

    .line 8
    goto/16 :goto_5

    .line 10
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    invoke-interface {p2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 19
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object v1

    .line 23
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_1

    .line 29
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Landroidx/camera/core/impl/a;

    .line 35
    invoke-virtual {v3}, Landroidx/camera/core/impl/a;->e()Landroidx/camera/core/impl/w0;

    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 46
    move-result v1

    .line 47
    move v3, v2

    .line 48
    :goto_1
    if-ge v3, v1, :cond_2

    .line 50
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    move-result-object v4

    .line 54
    add-int/lit8 v3, v3, 0x1

    .line 56
    check-cast v4, Landroidx/camera/core/impl/s3;

    .line 58
    invoke-interface {p2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    move-result-object v4

    .line 62
    check-cast v4, Landroidx/camera/core/impl/f3;

    .line 64
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    invoke-virtual {v4}, Landroidx/camera/core/impl/f3;->d()Landroidx/camera/core/impl/w0;

    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    goto :goto_1

    .line 75
    :cond_2
    invoke-static {}, Landroidx/camera/camera2/internal/j5;->a()Landroid/hardware/camera2/CameraCharacteristics$Key;

    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {p0, v1}, Landroidx/camera/camera2/internal/compat/w;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    .line 82
    move-result-object p0

    .line 83
    check-cast p0, [J

    .line 85
    if-eqz p0, :cond_9

    .line 87
    array-length v1, p0

    .line 88
    if-nez v1, :cond_3

    .line 90
    goto/16 :goto_5

    .line 92
    :cond_3
    new-instance v1, Ljava/util/HashSet;

    .line 94
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 97
    array-length v3, p0

    .line 98
    move v4, v2

    .line 99
    :goto_2
    if-ge v4, v3, :cond_4

    .line 101
    aget-wide v5, p0, v4

    .line 103
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 106
    move-result-object v5

    .line 107
    invoke-virtual {v1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 110
    add-int/lit8 v4, v4, 0x1

    .line 112
    goto :goto_2

    .line 113
    :cond_4
    invoke-static {p1, v0, v1}, Landroidx/camera/camera2/internal/k5;->i(Ljava/util/List;Ljava/util/List;Ljava/util/Set;)Z

    .line 116
    move-result p0

    .line 117
    if-eqz p0, :cond_9

    .line 119
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 122
    move-result-object p0

    .line 123
    :cond_5
    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    move-result p1

    .line 127
    if-eqz p1, :cond_6

    .line 129
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    move-result-object p1

    .line 133
    check-cast p1, Landroidx/camera/core/impl/a;

    .line 135
    invoke-virtual {p1}, Landroidx/camera/core/impl/a;->e()Landroidx/camera/core/impl/w0;

    .line 138
    move-result-object v1

    .line 139
    sget-object v3, Landroidx/camera/camera2/impl/a;->P:Landroidx/camera/core/impl/w0$a;

    .line 141
    invoke-interface {v1, v3}, Landroidx/camera/core/impl/w0;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 144
    move-result-object v3

    .line 145
    check-cast v3, Ljava/lang/Long;

    .line 147
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 150
    move-result-wide v3

    .line 151
    invoke-static {v1, v3, v4}, Landroidx/camera/camera2/internal/k5;->f(Landroidx/camera/core/impl/w0;J)Landroidx/camera/core/impl/w0;

    .line 154
    move-result-object v1

    .line 155
    if-eqz v1, :cond_5

    .line 157
    invoke-virtual {p1, v1}, Landroidx/camera/core/impl/a;->i(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/f3;

    .line 160
    move-result-object v1

    .line 161
    invoke-interface {p3, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    goto :goto_3

    .line 165
    :cond_6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 168
    move-result p0

    .line 169
    :cond_7
    :goto_4
    if-ge v2, p0, :cond_8

    .line 171
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 174
    move-result-object p1

    .line 175
    add-int/lit8 v2, v2, 0x1

    .line 177
    check-cast p1, Landroidx/camera/core/impl/s3;

    .line 179
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    move-result-object p3

    .line 183
    check-cast p3, Landroidx/camera/core/impl/f3;

    .line 185
    invoke-virtual {p3}, Landroidx/camera/core/impl/f3;->d()Landroidx/camera/core/impl/w0;

    .line 188
    move-result-object v1

    .line 189
    sget-object v3, Landroidx/camera/camera2/impl/a;->P:Landroidx/camera/core/impl/w0$a;

    .line 191
    invoke-interface {v1, v3}, Landroidx/camera/core/impl/w0;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 194
    move-result-object v3

    .line 195
    check-cast v3, Ljava/lang/Long;

    .line 197
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 200
    move-result-wide v3

    .line 201
    invoke-static {v1, v3, v4}, Landroidx/camera/camera2/internal/k5;->f(Landroidx/camera/core/impl/w0;J)Landroidx/camera/core/impl/w0;

    .line 204
    move-result-object v1

    .line 205
    if-eqz v1, :cond_7

    .line 207
    invoke-virtual {p3}, Landroidx/camera/core/impl/f3;->g()Landroidx/camera/core/impl/f3$a;

    .line 210
    move-result-object p3

    .line 211
    invoke-virtual {p3, v1}, Landroidx/camera/core/impl/f3$a;->d(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/f3$a;

    .line 214
    invoke-virtual {p3}, Landroidx/camera/core/impl/f3$a;->a()Landroidx/camera/core/impl/f3;

    .line 217
    move-result-object p3

    .line 218
    invoke-interface {p2, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    goto :goto_4

    .line 222
    :cond_8
    const/4 p0, 0x1

    .line 223
    return p0

    .line 224
    :cond_9
    :goto_5
    return v2
.end method

.method public static l(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V
    .locals 6
    .param p0    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/s3<",
            "*>;",
            "Landroidx/camera/core/impl/f3;",
            ">;",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/a;",
            "Landroidx/camera/core/impl/f3;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroidx/camera/core/impl/a;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroidx/camera/core/impl/s3<",
            "*>;>;",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/h3;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_3

    .line 8
    invoke-interface {p4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object v1

    .line 12
    check-cast v1, Landroidx/camera/core/impl/h3;

    .line 14
    invoke-virtual {v1}, Landroidx/camera/core/impl/h3;->f()J

    .line 17
    move-result-wide v1

    .line 18
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    move-result-object v3

    .line 22
    invoke-interface {p2, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_0

    .line 28
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 31
    move-result-object v3

    .line 32
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Landroidx/camera/core/impl/a;

    .line 38
    invoke-virtual {v3}, Landroidx/camera/core/impl/a;->e()Landroidx/camera/core/impl/w0;

    .line 41
    move-result-object v4

    .line 42
    invoke-static {v4, v1, v2}, Landroidx/camera/camera2/internal/k5;->f(Landroidx/camera/core/impl/w0;J)Landroidx/camera/core/impl/w0;

    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_1

    .line 48
    invoke-virtual {v3, v1}, Landroidx/camera/core/impl/a;->i(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/f3;

    .line 51
    move-result-object v1

    .line 52
    invoke-interface {p1, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    goto :goto_1

    .line 56
    :cond_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    move-result-object v3

    .line 60
    invoke-interface {p3, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_2

    .line 66
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    move-result-object v3

    .line 70
    invoke-interface {p3, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    move-result-object v3

    .line 74
    check-cast v3, Landroidx/camera/core/impl/s3;

    .line 76
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    move-result-object v4

    .line 80
    check-cast v4, Landroidx/camera/core/impl/f3;

    .line 82
    invoke-virtual {v4}, Landroidx/camera/core/impl/f3;->d()Landroidx/camera/core/impl/w0;

    .line 85
    move-result-object v5

    .line 86
    invoke-static {v5, v1, v2}, Landroidx/camera/camera2/internal/k5;->f(Landroidx/camera/core/impl/w0;J)Landroidx/camera/core/impl/w0;

    .line 89
    move-result-object v1

    .line 90
    if-eqz v1, :cond_1

    .line 92
    invoke-virtual {v4}, Landroidx/camera/core/impl/f3;->g()Landroidx/camera/core/impl/f3$a;

    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v2, v1}, Landroidx/camera/core/impl/f3$a;->d(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/f3$a;

    .line 99
    invoke-virtual {v2}, Landroidx/camera/core/impl/f3$a;->a()Landroidx/camera/core/impl/f3;

    .line 102
    move-result-object v1

    .line 103
    invoke-interface {p0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 108
    goto :goto_0

    .line 109
    :cond_2
    new-instance p0, Ljava/lang/AssertionError;

    .line 111
    const-string p1, "SurfaceConfig does not map to any use case"

    .line 113
    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 116
    throw p0

    .line 117
    :cond_3
    return-void
.end method

.method public static m(Ljava/util/Collection;Ljava/util/Collection;Ljava/util/Map;)V
    .locals 7
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/s0;
        markerClass = {
            Landroidx/camera/camera2/interop/n;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/impl/z2;",
            ">;",
            "Ljava/util/Collection<",
            "Landroidx/camera/core/impl/s3<",
            "*>;>;",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/DeferrableSurface;",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 6
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object p1

    .line 10
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_4

    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroidx/camera/core/impl/z2;

    .line 22
    invoke-virtual {v1}, Landroidx/camera/core/impl/z2;->g()Landroidx/camera/core/impl/w0;

    .line 25
    move-result-object v2

    .line 26
    sget-object v3, Landroidx/camera/camera2/internal/k5;->b:Landroidx/camera/core/impl/w0$a;

    .line 28
    invoke-interface {v2, v3}, Landroidx/camera/core/impl/w0;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 31
    move-result v2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_1

    .line 35
    invoke-virtual {v1}, Landroidx/camera/core/impl/z2;->p()Ljava/util/List;

    .line 38
    move-result-object v2

    .line 39
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 42
    move-result v2

    .line 43
    if-eq v2, v4, :cond_1

    .line 45
    invoke-virtual {v1}, Landroidx/camera/core/impl/z2;->p()Ljava/util/List;

    .line 48
    move-result-object p0

    .line 49
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 52
    move-result p0

    .line 53
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 56
    move-result-object p0

    .line 57
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 60
    move-result-object p0

    .line 61
    const-string p1, "SessionConfig has stream use case but also contains %d surfaces, abort populateSurfaceToStreamUseCaseMapping()."

    .line 63
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 66
    move-result-object p0

    .line 67
    const-string p1, "StreamUseCaseUtil"

    .line 69
    invoke-static {p1, p0}, Landroidx/camera/core/j2;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 72
    return-void

    .line 73
    :cond_1
    invoke-virtual {v1}, Landroidx/camera/core/impl/z2;->g()Landroidx/camera/core/impl/w0;

    .line 76
    move-result-object v1

    .line 77
    invoke-interface {v1, v3}, Landroidx/camera/core/impl/w0;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_0

    .line 83
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 86
    move-result-object p0

    .line 87
    const/4 p1, 0x0

    .line 88
    move v1, p1

    .line 89
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    move-result v2

    .line 93
    if-eqz v2, :cond_4

    .line 95
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 98
    move-result-object v2

    .line 99
    check-cast v2, Landroidx/camera/core/impl/z2;

    .line 101
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 104
    move-result-object v3

    .line 105
    check-cast v3, Landroidx/camera/core/impl/s3;

    .line 107
    invoke-interface {v3}, Landroidx/camera/core/impl/s3;->l0()Landroidx/camera/core/impl/t3$b;

    .line 110
    move-result-object v3

    .line 111
    sget-object v5, Landroidx/camera/core/impl/t3$b;->METERING_REPEATING:Landroidx/camera/core/impl/t3$b;

    .line 113
    if-ne v3, v5, :cond_2

    .line 115
    invoke-virtual {v2}, Landroidx/camera/core/impl/z2;->p()Ljava/util/List;

    .line 118
    move-result-object v3

    .line 119
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 122
    move-result v3

    .line 123
    xor-int/2addr v3, v4

    .line 124
    const-string v5, "MeteringRepeating should contain a surface"

    .line 126
    invoke-static {v3, v5}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 129
    invoke-virtual {v2}, Landroidx/camera/core/impl/z2;->p()Ljava/util/List;

    .line 132
    move-result-object v2

    .line 133
    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 136
    move-result-object v2

    .line 137
    check-cast v2, Landroidx/camera/core/impl/DeferrableSurface;

    .line 139
    const-wide/16 v5, 0x1

    .line 141
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 144
    move-result-object v3

    .line 145
    invoke-interface {p2, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    goto :goto_1

    .line 149
    :cond_2
    invoke-virtual {v2}, Landroidx/camera/core/impl/z2;->g()Landroidx/camera/core/impl/w0;

    .line 152
    move-result-object v3

    .line 153
    sget-object v5, Landroidx/camera/camera2/internal/k5;->b:Landroidx/camera/core/impl/w0$a;

    .line 155
    invoke-interface {v3, v5}, Landroidx/camera/core/impl/w0;->g(Landroidx/camera/core/impl/w0$a;)Z

    .line 158
    move-result v3

    .line 159
    if-eqz v3, :cond_3

    .line 161
    invoke-virtual {v2}, Landroidx/camera/core/impl/z2;->p()Ljava/util/List;

    .line 164
    move-result-object v3

    .line 165
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 168
    move-result v3

    .line 169
    if-nez v3, :cond_3

    .line 171
    invoke-virtual {v2}, Landroidx/camera/core/impl/z2;->p()Ljava/util/List;

    .line 174
    move-result-object v3

    .line 175
    invoke-interface {v3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 178
    move-result-object v3

    .line 179
    check-cast v3, Landroidx/camera/core/impl/DeferrableSurface;

    .line 181
    invoke-virtual {v2}, Landroidx/camera/core/impl/z2;->g()Landroidx/camera/core/impl/w0;

    .line 184
    move-result-object v2

    .line 185
    invoke-interface {v2, v5}, Landroidx/camera/core/impl/w0;->c(Landroidx/camera/core/impl/w0$a;)Ljava/lang/Object;

    .line 188
    move-result-object v2

    .line 189
    check-cast v2, Ljava/lang/Long;

    .line 191
    invoke-interface {p2, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 196
    goto :goto_0

    .line 197
    :cond_4
    return-void
.end method

.method public static n(Landroidx/camera/camera2/internal/m5$b;)Z
    .locals 1
    .param p0    # Landroidx/camera/camera2/internal/m5$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/camera2/internal/m5$b;->a()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/camera/camera2/internal/m5$b;->b()I

    .line 10
    move-result p0

    .line 11
    const/16 v0, 0x8

    .line 13
    if-ne p0, v0, :cond_0

    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method private static o()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 3
    const-string v1, "Either all use cases must have non-default stream use case assigned or none should have it"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method
