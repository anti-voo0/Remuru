.class final Landroidx/camera/camera2/internal/m5;
.super Ljava/lang/Object;
.source "SupportedSurfaceCombination.java"


# annotations
.annotation build Landroidx/annotation/s0;
    markerClass = {
        Landroidx/camera/camera2/interop/n;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/camera2/internal/m5$b;,
        Landroidx/camera/camera2/internal/m5$a;
    }
.end annotation


# static fields
.field private static final z:Ljava/lang/String;


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/g3;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/g3;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/g3;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/g3;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/camera/camera2/internal/m5$b;",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/g3;",
            ">;>;"
        }
    .end annotation
.end field

.field private final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/g3;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/g3;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/g3;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Ljava/lang/String;

.field private final j:Landroidx/camera/camera2/internal/h;

.field private final k:Landroidx/camera/camera2/internal/compat/w;

.field private final l:Landroidx/camera/camera2/internal/compat/workaround/f;

.field private final m:I

.field private n:Z

.field private o:Z

.field private p:Z

.field private q:Z

.field private r:Z

.field private s:Z

.field t:Landroidx/camera/core/impl/i3;
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field u:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final v:Landroidx/camera/camera2/internal/v3;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final w:Landroidx/camera/camera2/internal/compat/workaround/x;

.field private final x:Landroidx/camera/camera2/internal/compat/workaround/t;

.field private final y:Landroidx/camera/camera2/internal/w3;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "SupportedSurfaceCombination"

    sput-object v0, Landroidx/camera/camera2/internal/m5;->z:Ljava/lang/String;

    return-void
.end method

.method constructor <init>(Landroid/content/Context;Ljava/lang/String;Landroidx/camera/camera2/internal/compat/k0;Landroidx/camera/camera2/internal/h;)V
    .locals 4
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroidx/camera/camera2/internal/compat/k0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroidx/camera/camera2/internal/h;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/camera/core/CameraUnavailableException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/camera/camera2/internal/m5;->a:Ljava/util/List;

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/camera/camera2/internal/m5;->b:Ljava/util/List;

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    iput-object v0, p0, Landroidx/camera/camera2/internal/m5;->c:Ljava/util/List;

    .line 25
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    iput-object v0, p0, Landroidx/camera/camera2/internal/m5;->d:Ljava/util/List;

    .line 32
    new-instance v0, Ljava/util/HashMap;

    .line 34
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 37
    iput-object v0, p0, Landroidx/camera/camera2/internal/m5;->e:Ljava/util/Map;

    .line 39
    new-instance v0, Ljava/util/ArrayList;

    .line 41
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 44
    iput-object v0, p0, Landroidx/camera/camera2/internal/m5;->f:Ljava/util/List;

    .line 46
    new-instance v0, Ljava/util/ArrayList;

    .line 48
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 51
    iput-object v0, p0, Landroidx/camera/camera2/internal/m5;->g:Ljava/util/List;

    .line 53
    new-instance v0, Ljava/util/ArrayList;

    .line 55
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 58
    iput-object v0, p0, Landroidx/camera/camera2/internal/m5;->h:Ljava/util/List;

    .line 60
    const/4 v0, 0x0

    .line 61
    iput-boolean v0, p0, Landroidx/camera/camera2/internal/m5;->n:Z

    .line 63
    iput-boolean v0, p0, Landroidx/camera/camera2/internal/m5;->o:Z

    .line 65
    iput-boolean v0, p0, Landroidx/camera/camera2/internal/m5;->p:Z

    .line 67
    iput-boolean v0, p0, Landroidx/camera/camera2/internal/m5;->q:Z

    .line 69
    iput-boolean v0, p0, Landroidx/camera/camera2/internal/m5;->r:Z

    .line 71
    iput-boolean v0, p0, Landroidx/camera/camera2/internal/m5;->s:Z

    .line 73
    new-instance v1, Ljava/util/ArrayList;

    .line 75
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 78
    iput-object v1, p0, Landroidx/camera/camera2/internal/m5;->u:Ljava/util/List;

    .line 80
    new-instance v1, Landroidx/camera/camera2/internal/compat/workaround/x;

    .line 82
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 85
    iput-object v1, p0, Landroidx/camera/camera2/internal/m5;->w:Landroidx/camera/camera2/internal/compat/workaround/x;

    .line 87
    new-instance v1, Landroidx/camera/camera2/internal/compat/workaround/t;

    .line 89
    invoke-direct {v1}, Landroidx/camera/camera2/internal/compat/workaround/t;-><init>()V

    .line 92
    iput-object v1, p0, Landroidx/camera/camera2/internal/m5;->x:Landroidx/camera/camera2/internal/compat/workaround/t;

    .line 94
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    iput-object p2, p0, Landroidx/camera/camera2/internal/m5;->i:Ljava/lang/String;

    .line 99
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    iput-object p4, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 104
    new-instance p4, Landroidx/camera/camera2/internal/compat/workaround/f;

    .line 106
    invoke-direct {p4}, Landroidx/camera/camera2/internal/compat/workaround/f;-><init>()V

    .line 109
    iput-object p4, p0, Landroidx/camera/camera2/internal/m5;->l:Landroidx/camera/camera2/internal/compat/workaround/f;

    .line 111
    invoke-static {p1}, Landroidx/camera/camera2/internal/v3;->c(Landroid/content/Context;)Landroidx/camera/camera2/internal/v3;

    .line 114
    move-result-object p4

    .line 115
    iput-object p4, p0, Landroidx/camera/camera2/internal/m5;->v:Landroidx/camera/camera2/internal/v3;

    .line 117
    :try_start_0
    invoke-virtual {p3, p2}, Landroidx/camera/camera2/internal/compat/k0;->d(Ljava/lang/String;)Landroidx/camera/camera2/internal/compat/w;

    .line 120
    move-result-object p2

    .line 121
    iput-object p2, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 123
    sget-object p3, Landroid/hardware/camera2/CameraCharacteristics;->INFO_SUPPORTED_HARDWARE_LEVEL:Landroid/hardware/camera2/CameraCharacteristics$Key;

    .line 125
    invoke-virtual {p2, p3}, Landroidx/camera/camera2/internal/compat/w;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    .line 128
    move-result-object p3

    .line 129
    check-cast p3, Ljava/lang/Integer;

    .line 131
    if-eqz p3, :cond_0

    .line 133
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 136
    move-result p3

    .line 137
    goto :goto_0

    .line 138
    :catch_0
    move-exception p1

    .line 139
    goto/16 :goto_3

    .line 141
    :cond_0
    const/4 p3, 0x2

    .line 142
    :goto_0
    iput p3, p0, Landroidx/camera/camera2/internal/m5;->m:I
    :try_end_0
    .catch Landroidx/camera/camera2/internal/compat/CameraAccessExceptionCompat; {:try_start_0 .. :try_end_0} :catch_0

    .line 144
    sget-object p3, Landroid/hardware/camera2/CameraCharacteristics;->REQUEST_AVAILABLE_CAPABILITIES:Landroid/hardware/camera2/CameraCharacteristics$Key;

    .line 146
    invoke-virtual {p2, p3}, Landroidx/camera/camera2/internal/compat/w;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    .line 149
    move-result-object p2

    .line 150
    check-cast p2, [I

    .line 152
    if-eqz p2, :cond_4

    .line 154
    array-length p3, p2

    .line 155
    :goto_1
    if-ge v0, p3, :cond_4

    .line 157
    aget p4, p2, v0

    .line 159
    const/4 v1, 0x3

    .line 160
    const/4 v2, 0x1

    .line 161
    if-ne p4, v1, :cond_1

    .line 163
    iput-boolean v2, p0, Landroidx/camera/camera2/internal/m5;->n:Z

    .line 165
    goto :goto_2

    .line 166
    :cond_1
    const/4 v1, 0x6

    .line 167
    if-ne p4, v1, :cond_2

    .line 169
    iput-boolean v2, p0, Landroidx/camera/camera2/internal/m5;->o:Z

    .line 171
    goto :goto_2

    .line 172
    :cond_2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 174
    const/16 v3, 0x1f

    .line 176
    if-lt v1, v3, :cond_3

    .line 178
    const/16 v1, 0x10

    .line 180
    if-ne p4, v1, :cond_3

    .line 182
    iput-boolean v2, p0, Landroidx/camera/camera2/internal/m5;->r:Z

    .line 184
    :cond_3
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 186
    goto :goto_1

    .line 187
    :cond_4
    new-instance p2, Landroidx/camera/camera2/internal/w3;

    .line 189
    iget-object p3, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 191
    invoke-direct {p2, p3}, Landroidx/camera/camera2/internal/w3;-><init>(Landroidx/camera/camera2/internal/compat/w;)V

    .line 194
    iput-object p2, p0, Landroidx/camera/camera2/internal/m5;->y:Landroidx/camera/camera2/internal/w3;

    .line 196
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5;->k()V

    .line 199
    iget-boolean p3, p0, Landroidx/camera/camera2/internal/m5;->r:Z

    .line 201
    if-eqz p3, :cond_5

    .line 203
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5;->n()V

    .line 206
    :cond_5
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 209
    move-result-object p1

    .line 210
    const-string p3, "android.hardware.camera.concurrent"

    .line 212
    invoke-virtual {p1, p3}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 215
    move-result p1

    .line 216
    iput-boolean p1, p0, Landroidx/camera/camera2/internal/m5;->p:Z

    .line 218
    if-eqz p1, :cond_6

    .line 220
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5;->h()V

    .line 223
    :cond_6
    invoke-virtual {p2}, Landroidx/camera/camera2/internal/w3;->d()Z

    .line 226
    move-result p1

    .line 227
    if-eqz p1, :cond_7

    .line 229
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5;->g()V

    .line 232
    :cond_7
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5;->M()Z

    .line 235
    move-result p1

    .line 236
    if-eqz p1, :cond_8

    .line 238
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5;->m()V

    .line 241
    :cond_8
    iget-object p1, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 243
    invoke-static {p1}, Landroidx/camera/camera2/internal/k5;->h(Landroidx/camera/camera2/internal/compat/w;)Z

    .line 246
    move-result p1

    .line 247
    iput-boolean p1, p0, Landroidx/camera/camera2/internal/m5;->q:Z

    .line 249
    if-eqz p1, :cond_9

    .line 251
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5;->j()V

    .line 254
    :cond_9
    iget-object p1, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 256
    invoke-static {p1}, Landroidx/camera/camera2/internal/e6;->a(Landroidx/camera/camera2/internal/compat/w;)Z

    .line 259
    move-result p1

    .line 260
    iput-boolean p1, p0, Landroidx/camera/camera2/internal/m5;->s:Z

    .line 262
    if-eqz p1, :cond_a

    .line 264
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5;->i()V

    .line 267
    :cond_a
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5;->l()V

    .line 270
    return-void

    .line 271
    :goto_3
    invoke-static {p1}, Landroidx/camera/camera2/internal/e3;->a(Landroidx/camera/camera2/internal/compat/CameraAccessExceptionCompat;)Landroidx/camera/core/CameraUnavailableException;

    .line 274
    move-result-object p1

    .line 275
    throw p1
.end method

.method private static A(Ljava/util/Map;)I
    .locals 2
    .param p0    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/s3<",
            "*>;",
            "Landroidx/camera/core/m0;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object p0

    .line 9
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroidx/camera/core/m0;

    .line 21
    invoke-virtual {v0}, Landroidx/camera/core/m0;->a()I

    .line 24
    move-result v0

    .line 25
    const/16 v1, 0xa

    .line 27
    if-ne v0, v1, :cond_0

    .line 29
    return v1

    .line 30
    :cond_1
    const/16 p0, 0x8

    .line 32
    return p0
.end method

.method private C(Landroidx/camera/camera2/internal/m5$b;)Ljava/util/List;
    .locals 3
    .param p1    # Landroidx/camera/camera2/internal/m5$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/camera2/internal/m5$b;",
            ")",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/g3;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->e:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->e:Ljava/util/Map;

    .line 11
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/util/List;

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/m5$b;->d()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 29
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/m5$b;->a()I

    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_6

    .line 35
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->g:Ljava/util/List;

    .line 37
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/m5$b;->b()I

    .line 44
    move-result v1

    .line 45
    const/16 v2, 0x8

    .line 47
    if-ne v1, v2, :cond_5

    .line 49
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/m5$b;->a()I

    .line 52
    move-result v1

    .line 53
    const/4 v2, 0x1

    .line 54
    if-eq v1, v2, :cond_4

    .line 56
    const/4 v2, 0x2

    .line 57
    if-eq v1, v2, :cond_3

    .line 59
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/m5$b;->c()Z

    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_2

    .line 65
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->d:Ljava/util/List;

    .line 67
    goto :goto_0

    .line 68
    :cond_2
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->a:Ljava/util/List;

    .line 70
    :goto_0
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->b:Ljava/util/List;

    .line 76
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 79
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->a:Ljava/util/List;

    .line 81
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 84
    goto :goto_1

    .line 85
    :cond_4
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->c:Ljava/util/List;

    .line 87
    goto :goto_1

    .line 88
    :cond_5
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/m5$b;->b()I

    .line 91
    move-result v1

    .line 92
    const/16 v2, 0xa

    .line 94
    if-ne v1, v2, :cond_6

    .line 96
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/m5$b;->a()I

    .line 99
    move-result v1

    .line 100
    if-nez v1, :cond_6

    .line 102
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->f:Ljava/util/List;

    .line 104
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 107
    :cond_6
    :goto_1
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->e:Ljava/util/Map;

    .line 109
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    return-object v0
.end method

.method private D(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/util/Map;Ljava/util/Map;)Landroid/util/Pair;
    .locals 4
    .param p7    # Ljava/util/Map;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p8    # Ljava/util/Map;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/a;",
            ">;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/s3<",
            "*>;>;",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;I",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroidx/camera/core/impl/a;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroidx/camera/core/impl/s3<",
            "*>;>;)",
            "Landroid/util/Pair<",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/h3;",
            ">;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object p2

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 16
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroidx/camera/core/impl/a;

    .line 22
    invoke-virtual {v1}, Landroidx/camera/core/impl/a;->g()Landroidx/camera/core/impl/h3;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    if-eqz p7, :cond_0

    .line 31
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 34
    move-result v2

    .line 35
    add-int/lit8 v2, v2, -0x1

    .line 37
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    move-result-object v2

    .line 41
    invoke-interface {p7, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    const/4 p2, 0x0

    .line 46
    :goto_1
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 49
    move-result p7

    .line 50
    if-ge p2, p7, :cond_3

    .line 52
    invoke-interface {p3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    move-result-object p7

    .line 56
    check-cast p7, Landroid/util/Size;

    .line 58
    invoke-interface {p5, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    move-result-object v1

    .line 62
    check-cast v1, Ljava/lang/Integer;

    .line 64
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 67
    move-result v1

    .line 68
    invoke-interface {p4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 71
    move-result-object v1

    .line 72
    check-cast v1, Landroidx/camera/core/impl/s3;

    .line 74
    invoke-interface {v1}, Landroidx/camera/core/impl/t1;->getInputFormat()I

    .line 77
    move-result v2

    .line 78
    invoke-virtual {p0, v2}, Landroidx/camera/camera2/internal/m5;->G(I)Landroidx/camera/core/impl/i3;

    .line 81
    move-result-object v3

    .line 82
    invoke-static {p1, v2, p7, v3}, Landroidx/camera/core/impl/h3;->h(IILandroid/util/Size;Landroidx/camera/core/impl/i3;)Landroidx/camera/core/impl/h3;

    .line 85
    move-result-object v2

    .line 86
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    if-eqz p8, :cond_2

    .line 91
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 94
    move-result v2

    .line 95
    add-int/lit8 v2, v2, -0x1

    .line 97
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    move-result-object v2

    .line 101
    invoke-interface {p8, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    :cond_2
    invoke-interface {v1}, Landroidx/camera/core/impl/t1;->getInputFormat()I

    .line 107
    move-result v1

    .line 108
    invoke-direct {p0, p6, v1, p7}, Landroidx/camera/camera2/internal/m5;->F(IILandroid/util/Size;)I

    .line 111
    move-result p6

    .line 112
    add-int/lit8 p2, p2, 0x1

    .line 114
    goto :goto_1

    .line 115
    :cond_3
    new-instance p1, Landroid/util/Pair;

    .line 117
    invoke-static {p6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    move-result-object p2

    .line 121
    invoke-direct {p1, v0, p2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 124
    return-object p1
.end method

.method private E(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Landroid/util/Range;
    .locals 3
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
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
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    move-object v1, v0

    .line 7
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 13
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroidx/camera/core/impl/a;

    .line 19
    invoke-virtual {v2}, Landroidx/camera/core/impl/a;->h()Landroid/util/Range;

    .line 22
    move-result-object v2

    .line 23
    invoke-direct {p0, v2, v1}, Landroidx/camera/camera2/internal/m5;->H(Landroid/util/Range;Landroid/util/Range;)Landroid/util/Range;

    .line 26
    move-result-object v1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    move-result-object p1

    .line 32
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    move-result p3

    .line 36
    if-eqz p3, :cond_1

    .line 38
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    move-result-object p3

    .line 42
    check-cast p3, Ljava/lang/Integer;

    .line 44
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 47
    move-result p3

    .line 48
    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 51
    move-result-object p3

    .line 52
    check-cast p3, Landroidx/camera/core/impl/s3;

    .line 54
    invoke-interface {p3, v0}, Landroidx/camera/core/impl/s3;->b0(Landroid/util/Range;)Landroid/util/Range;

    .line 57
    move-result-object p3

    .line 58
    invoke-direct {p0, p3, v1}, Landroidx/camera/camera2/internal/m5;->H(Landroid/util/Range;Landroid/util/Range;)Landroid/util/Range;

    .line 61
    move-result-object v1

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    return-object v1
.end method

.method private F(IILandroid/util/Size;)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 3
    invoke-static {v0, p2, p3}, Landroidx/camera/camera2/internal/m5;->r(Landroidx/camera/camera2/internal/compat/w;ILandroid/util/Size;)I

    .line 6
    move-result p2

    .line 7
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method private H(Landroid/util/Range;Landroid/util/Range;)Landroid/util/Range;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    return-object p1

    .line 4
    :cond_0
    if-eqz p1, :cond_1

    .line 6
    :try_start_0
    invoke-virtual {p2, p1}, Landroid/util/Range;->intersect(Landroid/util/Range;)Landroid/util/Range;

    .line 9
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p1

    .line 11
    :catch_0
    :cond_1
    return-object p2
.end method

.method private static I(Ljava/util/List;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/s3<",
            "*>;>;)",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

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
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object v2

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    move-result v3

    .line 19
    const/4 v4, 0x0

    .line 20
    if-eqz v3, :cond_1

    .line 22
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Landroidx/camera/core/impl/s3;

    .line 28
    invoke-interface {v3, v4}, Landroidx/camera/core/impl/s3;->w(I)I

    .line 31
    move-result v3

    .line 32
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    move-result-object v4

    .line 36
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_0

    .line 42
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    invoke-static {v1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 53
    invoke-static {v1}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    .line 56
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 59
    move-result v2

    .line 60
    move v3, v4

    .line 61
    :cond_2
    if-ge v3, v2, :cond_4

    .line 63
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 66
    move-result-object v5

    .line 67
    add-int/lit8 v3, v3, 0x1

    .line 69
    check-cast v5, Ljava/lang/Integer;

    .line 71
    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    .line 74
    move-result v5

    .line 75
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 78
    move-result-object v6

    .line 79
    :cond_3
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    move-result v7

    .line 83
    if-eqz v7, :cond_2

    .line 85
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    move-result-object v7

    .line 89
    check-cast v7, Landroidx/camera/core/impl/s3;

    .line 91
    invoke-interface {v7, v4}, Landroidx/camera/core/impl/s3;->w(I)I

    .line 94
    move-result v8

    .line 95
    if-ne v5, v8, :cond_3

    .line 97
    invoke-interface {p0, v7}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    .line 100
    move-result v7

    .line 101
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 104
    move-result-object v7

    .line 105
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    goto :goto_1

    .line 109
    :cond_4
    return-object v0
.end method

.method private static L(Ljava/util/List;Ljava/util/Map;)Z
    .locals 2
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/a;",
            ">;",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/s3<",
            "*>;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;)Z"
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
    const/16 v1, 0x1005

    .line 11
    if-eqz v0, :cond_1

    .line 13
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/camera/core/impl/a;

    .line 19
    invoke-virtual {v0}, Landroidx/camera/core/impl/a;->d()I

    .line 22
    move-result v0

    .line 23
    if-ne v0, v1, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 29
    move-result-object p0

    .line 30
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 33
    move-result-object p0

    .line 34
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_3

    .line 40
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    move-result-object p1

    .line 44
    check-cast p1, Landroidx/camera/core/impl/s3;

    .line 46
    invoke-interface {p1}, Landroidx/camera/core/impl/t1;->getInputFormat()I

    .line 49
    move-result p1

    .line 50
    if-ne p1, v1, :cond_2

    .line 52
    :goto_0
    const/4 p0, 0x1

    .line 53
    return p0

    .line 54
    :cond_3
    const/4 p0, 0x0

    .line 55
    return p0
.end method

.method private M()Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 3
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/compat/w;->c()Landroidx/camera/camera2/internal/compat/p0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/compat/p0;->b()[I

    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-nez v0, :cond_0

    .line 14
    return v1

    .line 15
    :cond_0
    array-length v2, v0

    .line 16
    move v3, v1

    .line 17
    :goto_0
    if-ge v3, v2, :cond_2

    .line 19
    aget v4, v0, v3

    .line 21
    const/16 v5, 0x1005

    .line 23
    if-ne v4, v5, :cond_1

    .line 25
    const/4 v0, 0x1

    .line 26
    return v0

    .line 27
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_2
    return v1
.end method

.method private N(Landroidx/camera/camera2/internal/m5$b;Ljava/util/List;Ljava/util/Map;)Z
    .locals 8
    .param p1    # Landroidx/camera/camera2/internal/m5$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/camera2/internal/m5$b;",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/a;",
            ">;",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/s3<",
            "*>;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object p2

    .line 10
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroidx/camera/core/impl/a;

    .line 22
    invoke-virtual {v1}, Landroidx/camera/core/impl/a;->g()Landroidx/camera/core/impl/h3;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    new-instance p2, Landroidx/camera/core/impl/utils/g;

    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-direct {p2, v1}, Landroidx/camera/core/impl/utils/g;-><init>(Z)V

    .line 36
    invoke-interface {p3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 39
    move-result-object v2

    .line 40
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 43
    move-result-object v2

    .line 44
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    move-result v3

    .line 48
    if-eqz v3, :cond_2

    .line 50
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    move-result-object v3

    .line 54
    check-cast v3, Landroidx/camera/core/impl/s3;

    .line 56
    invoke-interface {p3, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Ljava/util/List;

    .line 62
    if-eqz v4, :cond_1

    .line 64
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 67
    move-result v5

    .line 68
    if-nez v5, :cond_1

    .line 70
    const/4 v5, 0x1

    .line 71
    goto :goto_2

    .line 72
    :cond_1
    move v5, v1

    .line 73
    :goto_2
    new-instance v6, Ljava/lang/StringBuilder;

    .line 75
    const-string v7, "No available output size is found for "

    .line 77
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 80
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 83
    const-string v7, "."

    .line 85
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    move-result-object v6

    .line 92
    invoke-static {v5, v6}, Landroidx/core/util/t;->b(ZLjava/lang/Object;)V

    .line 95
    invoke-static {v4, p2}, Ljava/util/Collections;->min(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 98
    move-result-object v4

    .line 99
    check-cast v4, Landroid/util/Size;

    .line 101
    invoke-interface {v3}, Landroidx/camera/core/impl/t1;->getInputFormat()I

    .line 104
    move-result v3

    .line 105
    invoke-virtual {p1}, Landroidx/camera/camera2/internal/m5$b;->a()I

    .line 108
    move-result v5

    .line 109
    invoke-virtual {p0, v3}, Landroidx/camera/camera2/internal/m5;->G(I)Landroidx/camera/core/impl/i3;

    .line 112
    move-result-object v6

    .line 113
    invoke-static {v5, v3, v4, v6}, Landroidx/camera/core/impl/h3;->h(IILandroid/util/Size;Landroidx/camera/core/impl/i3;)Landroidx/camera/core/impl/h3;

    .line 116
    move-result-object v3

    .line 117
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 120
    goto :goto_1

    .line 121
    :cond_2
    invoke-virtual {p0, p1, v0}, Landroidx/camera/camera2/internal/m5;->c(Landroidx/camera/camera2/internal/m5$b;Ljava/util/List;)Z

    .line 124
    move-result p1

    .line 125
    return p1
.end method

.method private O()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->v:Landroidx/camera/camera2/internal/v3;

    .line 3
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/v3;->g()V

    .line 6
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 8
    if-nez v0, :cond_0

    .line 10
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5;->l()V

    .line 13
    return-void

    .line 14
    :cond_0
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->v:Landroidx/camera/camera2/internal/v3;

    .line 16
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/v3;->f()Landroid/util/Size;

    .line 19
    move-result-object v3

    .line 20
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 22
    invoke-virtual {v0}, Landroidx/camera/core/impl/i3;->b()Landroid/util/Size;

    .line 25
    move-result-object v1

    .line 26
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 28
    invoke-virtual {v0}, Landroidx/camera/core/impl/i3;->j()Ljava/util/Map;

    .line 31
    move-result-object v2

    .line 32
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 34
    invoke-virtual {v0}, Landroidx/camera/core/impl/i3;->h()Ljava/util/Map;

    .line 37
    move-result-object v4

    .line 38
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 40
    invoke-virtual {v0}, Landroidx/camera/core/impl/i3;->f()Landroid/util/Size;

    .line 43
    move-result-object v5

    .line 44
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 46
    invoke-virtual {v0}, Landroidx/camera/core/impl/i3;->d()Ljava/util/Map;

    .line 49
    move-result-object v6

    .line 50
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 52
    invoke-virtual {v0}, Landroidx/camera/core/impl/i3;->l()Ljava/util/Map;

    .line 55
    move-result-object v7

    .line 56
    invoke-static/range {v1 .. v7}, Landroidx/camera/core/impl/i3;->a(Landroid/util/Size;Ljava/util/Map;Landroid/util/Size;Ljava/util/Map;Landroid/util/Size;Ljava/util/Map;Ljava/util/Map;)Landroidx/camera/core/impl/i3;

    .line 59
    move-result-object v0

    .line 60
    iput-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 62
    return-void
.end method

.method private Q(Ljava/util/Map;I)V
    .locals 2
    .param p1    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroid/util/Size;",
            ">;I)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 3
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/compat/w;->c()Landroidx/camera/camera2/internal/compat/p0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/compat/p0;->e()Landroid/hardware/camera2/params/StreamConfigurationMap;

    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {p0, v0, p2, v1}, Landroidx/camera/camera2/internal/m5;->s(Landroid/hardware/camera2/params/StreamConfigurationMap;IZ)Landroid/util/Size;

    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    move-result-object p2

    .line 22
    invoke-interface {p1, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    :cond_0
    return-void
.end method

.method private R(Ljava/util/Map;Landroid/util/Size;I)V
    .locals 2
    .param p1    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroid/util/Size;",
            ">;",
            "Landroid/util/Size;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/m5;->p:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 8
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/compat/w;->c()Landroidx/camera/camera2/internal/compat/p0;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/compat/p0;->e()Landroid/hardware/camera2/params/StreamConfigurationMap;

    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    invoke-direct {p0, v0, p3, v1}, Landroidx/camera/camera2/internal/m5;->s(Landroid/hardware/camera2/params/StreamConfigurationMap;IZ)Landroid/util/Size;

    .line 20
    move-result-object v0

    .line 21
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    move-result-object p3

    .line 25
    if-nez v0, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    filled-new-array {p2, v0}, [Landroid/util/Size;

    .line 31
    move-result-object p2

    .line 32
    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 35
    move-result-object p2

    .line 36
    new-instance v0, Landroidx/camera/core/impl/utils/g;

    .line 38
    invoke-direct {v0, v1}, Landroidx/camera/core/impl/utils/g;-><init>(Z)V

    .line 41
    invoke-static {p2, v0}, Ljava/util/Collections;->min(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 44
    move-result-object p2

    .line 45
    check-cast p2, Landroid/util/Size;

    .line 47
    :goto_0
    invoke-interface {p1, p3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    return-void
.end method

.method private S(Ljava/util/Map;I)V
    .locals 3
    .param p1    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroid/util/Size;",
            ">;I)V"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x1f

    .line 5
    if-lt v0, v1, :cond_2

    .line 7
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/m5;->r:Z

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 14
    invoke-static {}, Landroidx/camera/camera2/internal/l5;->a()Landroid/hardware/camera2/CameraCharacteristics$Key;

    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/compat/w;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/hardware/camera2/params/StreamConfigurationMap;

    .line 24
    if-nez v0, :cond_1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    move-result-object v1

    .line 31
    const/4 v2, 0x1

    .line 32
    invoke-direct {p0, v0, p2, v2}, Landroidx/camera/camera2/internal/m5;->s(Landroid/hardware/camera2/params/StreamConfigurationMap;IZ)Landroid/util/Size;

    .line 35
    move-result-object p2

    .line 36
    invoke-interface {p1, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    :cond_2
    :goto_0
    return-void
.end method

.method private b()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static d(Landroid/util/Range;Landroid/util/Range;Landroid/util/Range;)Landroid/util/Range;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Landroid/util/Range;->intersect(Landroid/util/Range;)Landroid/util/Range;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/camera/camera2/internal/m5;->w(Landroid/util/Range;)I

    .line 8
    move-result v0

    .line 9
    int-to-double v0, v0

    .line 10
    invoke-virtual {p2, p0}, Landroid/util/Range;->intersect(Landroid/util/Range;)Landroid/util/Range;

    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Landroidx/camera/camera2/internal/m5;->w(Landroid/util/Range;)I

    .line 17
    move-result p0

    .line 18
    int-to-double v2, p0

    .line 19
    invoke-static {p2}, Landroidx/camera/camera2/internal/m5;->w(Landroid/util/Range;)I

    .line 22
    move-result p0

    .line 23
    int-to-double v4, p0

    .line 24
    div-double v4, v2, v4

    .line 26
    invoke-static {p1}, Landroidx/camera/camera2/internal/m5;->w(Landroid/util/Range;)I

    .line 29
    move-result p0

    .line 30
    int-to-double v6, p0

    .line 31
    div-double v6, v0, v6

    .line 33
    cmpl-double p0, v2, v0

    .line 35
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 37
    if-lez p0, :cond_0

    .line 39
    cmpl-double p0, v4, v0

    .line 41
    if-gez p0, :cond_3

    .line 43
    cmpl-double p0, v4, v6

    .line 45
    if-ltz p0, :cond_4

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    if-nez p0, :cond_2

    .line 50
    cmpl-double p0, v4, v6

    .line 52
    if-lez p0, :cond_1

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    if-nez p0, :cond_4

    .line 57
    invoke-virtual {p2}, Landroid/util/Range;->getLower()Ljava/lang/Comparable;

    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Ljava/lang/Integer;

    .line 63
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 66
    move-result p0

    .line 67
    invoke-virtual {p1}, Landroid/util/Range;->getLower()Ljava/lang/Comparable;

    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Ljava/lang/Integer;

    .line 73
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 76
    move-result v0

    .line 77
    if-le p0, v0, :cond_4

    .line 79
    goto :goto_0

    .line 80
    :cond_2
    cmpg-double p0, v6, v0

    .line 82
    if-gez p0, :cond_4

    .line 84
    cmpl-double p0, v4, v6

    .line 86
    if-lez p0, :cond_4

    .line 88
    :cond_3
    :goto_0
    return-object p2

    .line 89
    :cond_4
    return-object p1
.end method

.method private e(ILjava/util/Map;ZZ)Landroidx/camera/camera2/internal/m5$b;
    .locals 1
    .param p2    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/s3<",
            "*>;",
            "Landroidx/camera/core/m0;",
            ">;ZZ)",
            "Landroidx/camera/camera2/internal/m5$b;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Landroidx/camera/camera2/internal/m5;->A(Ljava/util/Map;)I

    .line 4
    move-result p2

    .line 5
    if-eqz p1, :cond_1

    .line 7
    if-nez p4, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 12
    iget-object p3, p0, Landroidx/camera/camera2/internal/m5;->i:Ljava/lang/String;

    .line 14
    invoke-static {p1}, Landroidx/camera/core/impl/j0;->a(I)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    filled-new-array {p3, p1}, [Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    const-string p3, "Camera device id is %s. Ultra HDR is not currently supported in %s camera mode."

    .line 24
    invoke-static {p3, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 31
    throw p2

    .line 32
    :cond_1
    :goto_0
    if-eqz p1, :cond_3

    .line 34
    const/16 v0, 0xa

    .line 36
    if-eq p2, v0, :cond_2

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 41
    iget-object p3, p0, Landroidx/camera/camera2/internal/m5;->i:Ljava/lang/String;

    .line 43
    invoke-static {p1}, Landroidx/camera/core/impl/j0;->a(I)Ljava/lang/String;

    .line 46
    move-result-object p1

    .line 47
    filled-new-array {p3, p1}, [Ljava/lang/Object;

    .line 50
    move-result-object p1

    .line 51
    const-string p3, "Camera device id is %s. 10 bit dynamic range is not currently supported in %s camera mode."

    .line 53
    invoke-static {p3, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    move-result-object p1

    .line 57
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p2

    .line 61
    :cond_3
    :goto_1
    new-instance v0, Landroidx/camera/camera2/internal/g;

    .line 63
    invoke-direct {v0, p1, p2, p3, p4}, Landroidx/camera/camera2/internal/g;-><init>(IIZZ)V

    .line 66
    return-object v0
.end method

.method private f(Ljava/util/Map;Landroidx/camera/camera2/internal/m5$b;Landroid/util/Range;)Ljava/util/Map;
    .locals 10
    .param p1    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/camera2/internal/m5$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/util/Range;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/s3<",
            "*>;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;",
            "Landroidx/camera/camera2/internal/m5$b;",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/s3<",
            "*>;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 9
    move-result-object v1

    .line 10
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    move-result-object v1

    .line 14
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_4

    .line 20
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    move-result-object v2

    .line 24
    check-cast v2, Landroidx/camera/core/impl/s3;

    .line 26
    new-instance v3, Ljava/util/ArrayList;

    .line 28
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 31
    new-instance v4, Ljava/util/HashMap;

    .line 33
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 36
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    move-result-object v5

    .line 40
    check-cast v5, Ljava/util/List;

    .line 42
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 45
    move-result-object v5

    .line 46
    :cond_0
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    move-result v6

    .line 50
    if-eqz v6, :cond_3

    .line 52
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 55
    move-result-object v6

    .line 56
    check-cast v6, Landroid/util/Size;

    .line 58
    invoke-interface {v2}, Landroidx/camera/core/impl/t1;->getInputFormat()I

    .line 61
    move-result v7

    .line 62
    invoke-virtual {p2}, Landroidx/camera/camera2/internal/m5$b;->a()I

    .line 65
    move-result v8

    .line 66
    invoke-virtual {p0, v7}, Landroidx/camera/camera2/internal/m5;->G(I)Landroidx/camera/core/impl/i3;

    .line 69
    move-result-object v9

    .line 70
    invoke-static {v8, v7, v6, v9}, Landroidx/camera/core/impl/h3;->h(IILandroid/util/Size;Landroidx/camera/core/impl/i3;)Landroidx/camera/core/impl/h3;

    .line 73
    move-result-object v8

    .line 74
    invoke-virtual {v8}, Landroidx/camera/core/impl/h3;->c()Landroidx/camera/core/impl/h3$a;

    .line 77
    move-result-object v8

    .line 78
    if-eqz p3, :cond_1

    .line 80
    iget-object v9, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 82
    invoke-static {v9, v7, v6}, Landroidx/camera/camera2/internal/m5;->r(Landroidx/camera/camera2/internal/compat/w;ILandroid/util/Size;)I

    .line 85
    move-result v7

    .line 86
    goto :goto_2

    .line 87
    :cond_1
    const v7, 0x7fffffff

    .line 90
    :goto_2
    invoke-virtual {v4, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    move-result-object v9

    .line 94
    check-cast v9, Ljava/util/Set;

    .line 96
    if-nez v9, :cond_2

    .line 98
    new-instance v9, Ljava/util/HashSet;

    .line 100
    invoke-direct {v9}, Ljava/util/HashSet;-><init>()V

    .line 103
    invoke-virtual {v4, v8, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    :cond_2
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    move-result-object v8

    .line 110
    invoke-interface {v9, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 113
    move-result v8

    .line 114
    if-nez v8, :cond_0

    .line 116
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 119
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    move-result-object v6

    .line 123
    invoke-interface {v9, v6}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 126
    goto :goto_1

    .line 127
    :cond_3
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    goto :goto_0

    .line 131
    :cond_4
    return-object v0
.end method

.method private g()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->f:Ljava/util/List;

    .line 3
    invoke-static {}, Landroidx/camera/camera2/internal/w4;->b()Ljava/util/List;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 10
    return-void
.end method

.method private h()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->c:Ljava/util/List;

    .line 3
    invoke-static {}, Landroidx/camera/camera2/internal/w4;->d()Ljava/util/List;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 10
    return-void
.end method

.method private i()V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x21

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->d:Ljava/util/List;

    .line 9
    invoke-static {}, Landroidx/camera/camera2/internal/w4;->i()Ljava/util/List;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 16
    :cond_0
    return-void
.end method

.method private j()V
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x21

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->h:Ljava/util/List;

    .line 9
    invoke-static {}, Landroidx/camera/camera2/internal/w4;->k()Ljava/util/List;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 16
    :cond_0
    return-void
.end method

.method private k()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->a:Ljava/util/List;

    .line 3
    iget v1, p0, Landroidx/camera/camera2/internal/m5;->m:I

    .line 5
    iget-boolean v2, p0, Landroidx/camera/camera2/internal/m5;->n:Z

    .line 7
    iget-boolean v3, p0, Landroidx/camera/camera2/internal/m5;->o:Z

    .line 9
    invoke-static {v1, v2, v3}, Landroidx/camera/camera2/internal/w4;->a(IZZ)Ljava/util/List;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 16
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->a:Ljava/util/List;

    .line 18
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->l:Landroidx/camera/camera2/internal/compat/workaround/f;

    .line 20
    iget-object v2, p0, Landroidx/camera/camera2/internal/m5;->i:Ljava/lang/String;

    .line 22
    invoke-virtual {v1, v2}, Landroidx/camera/camera2/internal/compat/workaround/f;->a(Ljava/lang/String;)Ljava/util/List;

    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 29
    return-void
.end method

.method private l()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->v:Landroidx/camera/camera2/internal/v3;

    .line 3
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/v3;->f()Landroid/util/Size;

    .line 6
    move-result-object v3

    .line 7
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5;->x()Landroid/util/Size;

    .line 10
    move-result-object v5

    .line 11
    sget-object v1, Landroidx/camera/core/internal/utils/c;->c:Landroid/util/Size;

    .line 13
    new-instance v2, Ljava/util/HashMap;

    .line 15
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 18
    new-instance v4, Ljava/util/HashMap;

    .line 20
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 23
    new-instance v6, Ljava/util/HashMap;

    .line 25
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 28
    new-instance v7, Ljava/util/HashMap;

    .line 30
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 33
    invoke-static/range {v1 .. v7}, Landroidx/camera/core/impl/i3;->a(Landroid/util/Size;Ljava/util/Map;Landroid/util/Size;Ljava/util/Map;Landroid/util/Size;Ljava/util/Map;Ljava/util/Map;)Landroidx/camera/core/impl/i3;

    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 39
    return-void
.end method

.method private m()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->g:Ljava/util/List;

    .line 3
    invoke-static {}, Landroidx/camera/camera2/internal/w4;->l()Ljava/util/List;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 10
    return-void
.end method

.method private n()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->b:Ljava/util/List;

    .line 3
    invoke-static {}, Landroidx/camera/camera2/internal/w4;->m()Ljava/util/List;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 10
    return-void
.end method

.method private o(Ljava/util/List;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;)",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    move v2, v1

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v3

    .line 11
    if-eqz v3, :cond_0

    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Ljava/util/List;

    .line 19
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 22
    move-result v3

    .line 23
    mul-int/2addr v2, v3

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    if-eqz v2, :cond_5

    .line 27
    new-instance v0, Ljava/util/ArrayList;

    .line 29
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 32
    const/4 v3, 0x0

    .line 33
    move v4, v3

    .line 34
    :goto_1
    if-ge v4, v2, :cond_1

    .line 36
    new-instance v5, Ljava/util/ArrayList;

    .line 38
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 41
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    add-int/lit8 v4, v4, 0x1

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    move-result-object v4

    .line 51
    check-cast v4, Ljava/util/List;

    .line 53
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 56
    move-result v4

    .line 57
    div-int v4, v2, v4

    .line 59
    move v6, v2

    .line 60
    move v5, v3

    .line 61
    :goto_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 64
    move-result v7

    .line 65
    if-ge v5, v7, :cond_4

    .line 67
    invoke-interface {p1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 70
    move-result-object v7

    .line 71
    check-cast v7, Ljava/util/List;

    .line 73
    move v8, v3

    .line 74
    :goto_3
    if-ge v8, v2, :cond_2

    .line 76
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 79
    move-result-object v9

    .line 80
    check-cast v9, Ljava/util/List;

    .line 82
    rem-int v10, v8, v6

    .line 84
    div-int/2addr v10, v4

    .line 85
    invoke-interface {v7, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 88
    move-result-object v10

    .line 89
    check-cast v10, Landroid/util/Size;

    .line 91
    invoke-interface {v9, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 94
    add-int/lit8 v8, v8, 0x1

    .line 96
    goto :goto_3

    .line 97
    :cond_2
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 100
    move-result v7

    .line 101
    sub-int/2addr v7, v1

    .line 102
    if-ge v5, v7, :cond_3

    .line 104
    add-int/lit8 v6, v5, 0x1

    .line 106
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 109
    move-result-object v6

    .line 110
    check-cast v6, Ljava/util/List;

    .line 112
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 115
    move-result v6

    .line 116
    div-int v6, v4, v6

    .line 118
    move v11, v6

    .line 119
    move v6, v4

    .line 120
    move v4, v11

    .line 121
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 123
    goto :goto_2

    .line 124
    :cond_4
    return-object v0

    .line 125
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 127
    const-string v0, "Failed to find supported resolutions."

    .line 129
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 132
    throw p1
.end method

.method private q(Landroid/util/Range;I)Landroid/util/Range;
    .locals 8
    .param p1    # Landroid/util/Range;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;I)",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_a

    .line 3
    sget-object v0, Landroidx/camera/core/impl/f3;->a:Landroid/util/Range;

    .line 5
    invoke-virtual {p1, v0}, Landroid/util/Range;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    goto/16 :goto_5

    .line 13
    :cond_0
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 15
    sget-object v2, Landroid/hardware/camera2/CameraCharacteristics;->CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES:Landroid/hardware/camera2/CameraCharacteristics$Key;

    .line 17
    invoke-virtual {v1, v2}, Landroidx/camera/camera2/internal/compat/w;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, [Landroid/util/Range;

    .line 23
    if-nez v1, :cond_1

    .line 25
    return-object v0

    .line 26
    :cond_1
    new-instance v2, Landroid/util/Range;

    .line 28
    invoke-virtual {p1}, Landroid/util/Range;->getLower()Ljava/lang/Comparable;

    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/lang/Integer;

    .line 34
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 37
    move-result v3

    .line 38
    invoke-static {v3, p2}, Ljava/lang/Math;->min(II)I

    .line 41
    move-result v3

    .line 42
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object v3

    .line 46
    invoke-virtual {p1}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Ljava/lang/Integer;

    .line 52
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 55
    move-result p1

    .line 56
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 59
    move-result p1

    .line 60
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    move-result-object p1

    .line 64
    invoke-direct {v2, v3, p1}, Landroid/util/Range;-><init>(Ljava/lang/Comparable;Ljava/lang/Comparable;)V

    .line 67
    array-length p1, v1

    .line 68
    const/4 v3, 0x0

    .line 69
    move v4, v3

    .line 70
    :goto_0
    if-ge v3, p1, :cond_9

    .line 72
    aget-object v5, v1, v3

    .line 74
    invoke-virtual {v5}, Landroid/util/Range;->getLower()Ljava/lang/Comparable;

    .line 77
    move-result-object v6

    .line 78
    check-cast v6, Ljava/lang/Integer;

    .line 80
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 83
    move-result v6

    .line 84
    if-lt p2, v6, :cond_8

    .line 86
    sget-object v6, Landroidx/camera/core/impl/f3;->a:Landroid/util/Range;

    .line 88
    invoke-virtual {v0, v6}, Landroid/util/Range;->equals(Ljava/lang/Object;)Z

    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_2

    .line 94
    move-object v0, v5

    .line 95
    :cond_2
    invoke-virtual {v5, v2}, Landroid/util/Range;->equals(Ljava/lang/Object;)Z

    .line 98
    move-result v6

    .line 99
    if-eqz v6, :cond_3

    .line 101
    move-object v0, v5

    .line 102
    goto :goto_4

    .line 103
    :cond_3
    :try_start_0
    invoke-virtual {v5, v2}, Landroid/util/Range;->intersect(Landroid/util/Range;)Landroid/util/Range;

    .line 106
    move-result-object v6

    .line 107
    invoke-static {v6}, Landroidx/camera/camera2/internal/m5;->w(Landroid/util/Range;)I

    .line 110
    move-result v6

    .line 111
    if-nez v4, :cond_4

    .line 113
    move v4, v6

    .line 114
    goto :goto_1

    .line 115
    :cond_4
    if-lt v6, v4, :cond_5

    .line 117
    invoke-static {v2, v0, v5}, Landroidx/camera/camera2/internal/m5;->d(Landroid/util/Range;Landroid/util/Range;Landroid/util/Range;)Landroid/util/Range;

    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {v2, v0}, Landroid/util/Range;->intersect(Landroid/util/Range;)Landroid/util/Range;

    .line 124
    move-result-object v6

    .line 125
    invoke-static {v6}, Landroidx/camera/camera2/internal/m5;->w(Landroid/util/Range;)I

    .line 128
    move-result v4
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 129
    :cond_5
    move-object v5, v0

    .line 130
    :goto_1
    move-object v0, v5

    .line 131
    goto :goto_3

    .line 132
    :catch_0
    if-nez v4, :cond_8

    .line 134
    invoke-static {v5, v2}, Landroidx/camera/camera2/internal/m5;->v(Landroid/util/Range;Landroid/util/Range;)I

    .line 137
    move-result v6

    .line 138
    invoke-static {v0, v2}, Landroidx/camera/camera2/internal/m5;->v(Landroid/util/Range;Landroid/util/Range;)I

    .line 141
    move-result v7

    .line 142
    if-ge v6, v7, :cond_6

    .line 144
    goto :goto_2

    .line 145
    :cond_6
    invoke-static {v5, v2}, Landroidx/camera/camera2/internal/m5;->v(Landroid/util/Range;Landroid/util/Range;)I

    .line 148
    move-result v6

    .line 149
    invoke-static {v0, v2}, Landroidx/camera/camera2/internal/m5;->v(Landroid/util/Range;Landroid/util/Range;)I

    .line 152
    move-result v7

    .line 153
    if-ne v6, v7, :cond_8

    .line 155
    invoke-virtual {v5}, Landroid/util/Range;->getLower()Ljava/lang/Comparable;

    .line 158
    move-result-object v6

    .line 159
    check-cast v6, Ljava/lang/Integer;

    .line 161
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 164
    move-result v6

    .line 165
    invoke-virtual {v0}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 168
    move-result-object v7

    .line 169
    check-cast v7, Ljava/lang/Integer;

    .line 171
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 174
    move-result v7

    .line 175
    if-le v6, v7, :cond_7

    .line 177
    goto :goto_2

    .line 178
    :cond_7
    invoke-static {v5}, Landroidx/camera/camera2/internal/m5;->w(Landroid/util/Range;)I

    .line 181
    move-result v6

    .line 182
    invoke-static {v0}, Landroidx/camera/camera2/internal/m5;->w(Landroid/util/Range;)I

    .line 185
    move-result v7

    .line 186
    if-ge v6, v7, :cond_8

    .line 188
    :goto_2
    goto :goto_1

    .line 189
    :cond_8
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 191
    goto :goto_0

    .line 192
    :cond_9
    :goto_4
    return-object v0

    .line 193
    :cond_a
    :goto_5
    sget-object p1, Landroidx/camera/core/impl/f3;->a:Landroid/util/Range;

    .line 195
    return-object p1
.end method

.method static r(Landroidx/camera/camera2/internal/compat/w;ILandroid/util/Size;)I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    sget-object v0, Landroid/hardware/camera2/CameraCharacteristics;->SCALER_STREAM_CONFIGURATION_MAP:Landroid/hardware/camera2/CameraCharacteristics$Key;

    .line 3
    invoke-virtual {p0, v0}, Landroidx/camera/camera2/internal/compat/w;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/hardware/camera2/params/StreamConfigurationMap;

    .line 9
    invoke-virtual {p0, p1, p2}, Landroid/hardware/camera2/params/StreamConfigurationMap;->getOutputMinFrameDuration(ILandroid/util/Size;)J

    .line 12
    move-result-wide p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    long-to-double p0, p0

    .line 14
    const-wide v0, 0x41cdcd6500000000L    # 1.0E9

    .line 19
    div-double/2addr v0, p0

    .line 20
    double-to-int p0, v0

    .line 21
    return p0

    .line 22
    :catch_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method private s(Landroid/hardware/camera2/params/StreamConfigurationMap;IZ)Landroid/util/Size;
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x22

    .line 3
    if-ne p2, v0, :cond_0

    .line 5
    const-class v0, Landroid/graphics/SurfaceTexture;

    .line 7
    invoke-virtual {p1, v0}, Landroid/hardware/camera2/params/StreamConfigurationMap;->getOutputSizes(Ljava/lang/Class;)[Landroid/util/Size;

    .line 10
    move-result-object v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p1, p2}, Landroid/hardware/camera2/params/StreamConfigurationMap;->getOutputSizes(I)[Landroid/util/Size;

    .line 15
    move-result-object v0

    .line 16
    :goto_0
    if-eqz v0, :cond_3

    .line 18
    array-length v1, v0

    .line 19
    if-nez v1, :cond_1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    new-instance v1, Landroidx/camera/core/impl/utils/g;

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-direct {v1, v2}, Landroidx/camera/core/impl/utils/g;-><init>(Z)V

    .line 28
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/util/Size;

    .line 38
    sget-object v2, Landroidx/camera/core/internal/utils/c;->a:Landroid/util/Size;

    .line 40
    if-eqz p3, :cond_2

    .line 42
    invoke-virtual {p1, p2}, Landroid/hardware/camera2/params/StreamConfigurationMap;->getHighResolutionOutputSizes(I)[Landroid/util/Size;

    .line 45
    move-result-object p1

    .line 46
    if-eqz p1, :cond_2

    .line 48
    array-length p2, p1

    .line 49
    if-lez p2, :cond_2

    .line 51
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 54
    move-result-object p1

    .line 55
    invoke-static {p1, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 58
    move-result-object p1

    .line 59
    move-object v2, p1

    .line 60
    check-cast v2, Landroid/util/Size;

    .line 62
    :cond_2
    filled-new-array {v0, v2}, [Landroid/util/Size;

    .line 65
    move-result-object p1

    .line 66
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 69
    move-result-object p1

    .line 70
    invoke-static {p1, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Landroid/util/Size;

    .line 76
    return-object p1

    .line 77
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 78
    return-object p1
.end method

.method private t(Ljava/util/List;)I
    .locals 3
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/a;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7fffffff

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 14
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroidx/camera/core/impl/a;

    .line 20
    invoke-virtual {v1}, Landroidx/camera/core/impl/a;->d()I

    .line 23
    move-result v2

    .line 24
    invoke-virtual {v1}, Landroidx/camera/core/impl/a;->f()Landroid/util/Size;

    .line 27
    move-result-object v1

    .line 28
    invoke-direct {p0, v0, v2, v1}, Landroidx/camera/camera2/internal/m5;->F(IILandroid/util/Size;)I

    .line 31
    move-result v0

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return v0
.end method

.method private static v(Landroid/util/Range;Landroid/util/Range;)I
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Integer;

    .line 7
    invoke-virtual {p0, v0}, Landroid/util/Range;->contains(Ljava/lang/Comparable;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    invoke-virtual {p1}, Landroid/util/Range;->getLower()Ljava/lang/Comparable;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Ljava/lang/Integer;

    .line 19
    invoke-virtual {p0, v0}, Landroid/util/Range;->contains(Ljava/lang/Comparable;)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 25
    const/4 v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 v0, 0x0

    .line 28
    :goto_0
    const-string v1, "Ranges must not intersect"

    .line 30
    invoke-static {v0, v1}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 33
    invoke-virtual {p0}, Landroid/util/Range;->getLower()Ljava/lang/Comparable;

    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/Integer;

    .line 39
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 42
    move-result v0

    .line 43
    invoke-virtual {p1}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Ljava/lang/Integer;

    .line 49
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 52
    move-result v1

    .line 53
    if-le v0, v1, :cond_1

    .line 55
    invoke-virtual {p0}, Landroid/util/Range;->getLower()Ljava/lang/Comparable;

    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Ljava/lang/Integer;

    .line 61
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 64
    move-result p0

    .line 65
    invoke-virtual {p1}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Ljava/lang/Integer;

    .line 71
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 74
    move-result p1

    .line 75
    sub-int/2addr p0, p1

    .line 76
    return p0

    .line 77
    :cond_1
    invoke-virtual {p1}, Landroid/util/Range;->getLower()Ljava/lang/Comparable;

    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Ljava/lang/Integer;

    .line 83
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 86
    move-result p1

    .line 87
    invoke-virtual {p0}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 90
    move-result-object p0

    .line 91
    check-cast p0, Ljava/lang/Integer;

    .line 93
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 96
    move-result p0

    .line 97
    sub-int/2addr p1, p0

    .line 98
    return p1
.end method

.method private static w(Landroid/util/Range;)I
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/util/Range;->getUpper()Ljava/lang/Comparable;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Integer;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Landroid/util/Range;->getLower()Ljava/lang/Comparable;

    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Integer;

    .line 17
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 20
    move-result p0

    .line 21
    sub-int/2addr v0, p0

    .line 22
    add-int/lit8 v0, v0, 0x1

    .line 24
    return v0
.end method

.method private x()Landroid/util/Size;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->i:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 6
    move-result v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-interface {v1, v0, v2}, Landroidx/camera/camera2/internal/h;->b(II)Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 18
    invoke-interface {v1, v0, v2}, Landroidx/camera/camera2/internal/h;->a(II)Landroid/media/CamcorderProfile;

    .line 21
    move-result-object v1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v1, 0x0

    .line 24
    :goto_0
    if-eqz v1, :cond_1

    .line 26
    new-instance v0, Landroid/util/Size;

    .line 28
    iget v2, v1, Landroid/media/CamcorderProfile;->videoFrameWidth:I

    .line 30
    iget v1, v1, Landroid/media/CamcorderProfile;->videoFrameHeight:I

    .line 32
    invoke-direct {v0, v2, v1}, Landroid/util/Size;-><init>(II)V

    .line 35
    return-object v0

    .line 36
    :cond_1
    invoke-direct {p0, v0}, Landroidx/camera/camera2/internal/m5;->y(I)Landroid/util/Size;

    .line 39
    move-result-object v0

    .line 40
    return-object v0

    .line 41
    :catch_0
    invoke-direct {p0}, Landroidx/camera/camera2/internal/m5;->z()Landroid/util/Size;

    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method

.method private y(I)Landroid/util/Size;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/core/internal/utils/c;->d:Landroid/util/Size;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 5
    const/16 v2, 0xa

    .line 7
    invoke-interface {v1, p1, v2}, Landroidx/camera/camera2/internal/h;->b(II)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 15
    invoke-interface {v1, p1, v2}, Landroidx/camera/camera2/internal/h;->a(II)Landroid/media/CamcorderProfile;

    .line 18
    move-result-object p1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 22
    const/16 v2, 0x8

    .line 24
    invoke-interface {v1, p1, v2}, Landroidx/camera/camera2/internal/h;->b(II)Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 30
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 32
    invoke-interface {v1, p1, v2}, Landroidx/camera/camera2/internal/h;->a(II)Landroid/media/CamcorderProfile;

    .line 35
    move-result-object p1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 39
    const/16 v2, 0xc

    .line 41
    invoke-interface {v1, p1, v2}, Landroidx/camera/camera2/internal/h;->b(II)Z

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_2

    .line 47
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 49
    invoke-interface {v1, p1, v2}, Landroidx/camera/camera2/internal/h;->a(II)Landroid/media/CamcorderProfile;

    .line 52
    move-result-object p1

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 56
    const/4 v2, 0x6

    .line 57
    invoke-interface {v1, p1, v2}, Landroidx/camera/camera2/internal/h;->b(II)Z

    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_3

    .line 63
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 65
    invoke-interface {v1, p1, v2}, Landroidx/camera/camera2/internal/h;->a(II)Landroid/media/CamcorderProfile;

    .line 68
    move-result-object p1

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 72
    const/4 v2, 0x5

    .line 73
    invoke-interface {v1, p1, v2}, Landroidx/camera/camera2/internal/h;->b(II)Z

    .line 76
    move-result v1

    .line 77
    if-eqz v1, :cond_4

    .line 79
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 81
    invoke-interface {v1, p1, v2}, Landroidx/camera/camera2/internal/h;->a(II)Landroid/media/CamcorderProfile;

    .line 84
    move-result-object p1

    .line 85
    goto :goto_0

    .line 86
    :cond_4
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 88
    const/4 v2, 0x4

    .line 89
    invoke-interface {v1, p1, v2}, Landroidx/camera/camera2/internal/h;->b(II)Z

    .line 92
    move-result v1

    .line 93
    if-eqz v1, :cond_5

    .line 95
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->j:Landroidx/camera/camera2/internal/h;

    .line 97
    invoke-interface {v1, p1, v2}, Landroidx/camera/camera2/internal/h;->a(II)Landroid/media/CamcorderProfile;

    .line 100
    move-result-object p1

    .line 101
    goto :goto_0

    .line 102
    :cond_5
    const/4 p1, 0x0

    .line 103
    :goto_0
    if-eqz p1, :cond_6

    .line 105
    new-instance v0, Landroid/util/Size;

    .line 107
    iget v1, p1, Landroid/media/CamcorderProfile;->videoFrameWidth:I

    .line 109
    iget p1, p1, Landroid/media/CamcorderProfile;->videoFrameHeight:I

    .line 111
    invoke-direct {v0, v1, p1}, Landroid/util/Size;-><init>(II)V

    .line 114
    :cond_6
    return-object v0
.end method

.method private z()Landroid/util/Size;
    .locals 7
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 3
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/compat/w;->c()Landroidx/camera/camera2/internal/compat/p0;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/camera/camera2/internal/compat/p0;->e()Landroid/hardware/camera2/params/StreamConfigurationMap;

    .line 10
    move-result-object v0

    .line 11
    const-class v1, Landroid/media/MediaRecorder;

    .line 13
    invoke-virtual {v0, v1}, Landroid/hardware/camera2/params/StreamConfigurationMap;->getOutputSizes(Ljava/lang/Class;)[Landroid/util/Size;

    .line 16
    move-result-object v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    sget-object v0, Landroidx/camera/core/internal/utils/c;->d:Landroid/util/Size;

    .line 21
    return-object v0

    .line 22
    :cond_0
    new-instance v1, Landroidx/camera/core/impl/utils/g;

    .line 24
    const/4 v2, 0x1

    .line 25
    invoke-direct {v1, v2}, Landroidx/camera/core/impl/utils/g;-><init>(Z)V

    .line 28
    invoke-static {v0, v1}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    .line 31
    array-length v1, v0

    .line 32
    const/4 v2, 0x0

    .line 33
    :goto_0
    if-ge v2, v1, :cond_2

    .line 35
    aget-object v3, v0, v2

    .line 37
    invoke-virtual {v3}, Landroid/util/Size;->getWidth()I

    .line 40
    move-result v4

    .line 41
    sget-object v5, Landroidx/camera/core/internal/utils/c;->f:Landroid/util/Size;

    .line 43
    invoke-virtual {v5}, Landroid/util/Size;->getWidth()I

    .line 46
    move-result v6

    .line 47
    if-gt v4, v6, :cond_1

    .line 49
    invoke-virtual {v3}, Landroid/util/Size;->getHeight()I

    .line 52
    move-result v4

    .line 53
    invoke-virtual {v5}, Landroid/util/Size;->getHeight()I

    .line 56
    move-result v5

    .line 57
    if-gt v4, v5, :cond_1

    .line 59
    return-object v3

    .line 60
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_2
    sget-object v0, Landroidx/camera/core/internal/utils/c;->d:Landroid/util/Size;

    .line 65
    return-object v0
.end method


# virtual methods
.method B(ILjava/util/List;Ljava/util/Map;ZZ)Landroid/util/Pair;
    .locals 31
    .param p2    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/Map;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/a;",
            ">;",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/s3<",
            "*>;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;ZZ)",
            "Landroid/util/Pair<",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/s3<",
            "*>;",
            "Landroidx/camera/core/impl/f3;",
            ">;",
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/a;",
            "Landroidx/camera/core/impl/f3;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v2, p2

    .line 5
    move-object/from16 v1, p3

    .line 7
    invoke-direct {v0}, Landroidx/camera/camera2/internal/m5;->O()V

    .line 10
    new-instance v4, Ljava/util/ArrayList;

    .line 12
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 15
    move-result-object v3

    .line 16
    invoke-direct {v4, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 19
    invoke-static {v4}, Landroidx/camera/camera2/internal/m5;->I(Ljava/util/List;)Ljava/util/List;

    .line 22
    move-result-object v5

    .line 23
    iget-object v3, v0, Landroidx/camera/camera2/internal/m5;->y:Landroidx/camera/camera2/internal/w3;

    .line 25
    invoke-virtual {v3, v2, v4, v5}, Landroidx/camera/camera2/internal/w3;->g(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Ljava/util/Map;

    .line 28
    move-result-object v9

    .line 29
    invoke-static/range {p2 .. p3}, Landroidx/camera/camera2/internal/m5;->L(Ljava/util/List;Ljava/util/Map;)Z

    .line 32
    move-result v3

    .line 33
    move/from16 v6, p1

    .line 35
    move/from16 v7, p4

    .line 37
    invoke-direct {v0, v6, v9, v7, v3}, Landroidx/camera/camera2/internal/m5;->e(ILjava/util/Map;ZZ)Landroidx/camera/camera2/internal/m5$b;

    .line 40
    move-result-object v10

    .line 41
    invoke-direct {v0, v10, v2, v1}, Landroidx/camera/camera2/internal/m5;->N(Landroidx/camera/camera2/internal/m5$b;Ljava/util/List;Ljava/util/Map;)Z

    .line 44
    move-result v11

    .line 45
    const-string v12, ".  May be attempting to bind too many use cases. Existing surfaces: "

    .line 47
    const-string v13, " New configs: "

    .line 49
    const-string v14, "No supported surface combination is found for camera device - Id : "

    .line 51
    if-eqz v11, :cond_1c

    .line 53
    invoke-direct {v0, v2, v4, v5}, Landroidx/camera/camera2/internal/m5;->E(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Landroid/util/Range;

    .line 56
    move-result-object v15

    .line 57
    invoke-direct {v0, v1, v10, v15}, Landroidx/camera/camera2/internal/m5;->f(Ljava/util/Map;Landroidx/camera/camera2/internal/m5$b;Landroid/util/Range;)Ljava/util/Map;

    .line 60
    move-result-object v1

    .line 61
    new-instance v3, Ljava/util/ArrayList;

    .line 63
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 66
    move-object v7, v5

    .line 67
    check-cast v7, Ljava/util/ArrayList;

    .line 69
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 72
    move-result v8

    .line 73
    const/16 v16, 0x0

    .line 75
    move-object/from16 p3, v1

    .line 77
    move/from16 v1, v16

    .line 79
    :goto_0
    if-ge v1, v8, :cond_0

    .line 81
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 84
    move-result-object v17

    .line 85
    add-int/lit8 v1, v1, 0x1

    .line 87
    check-cast v17, Ljava/lang/Integer;

    .line 89
    move/from16 p4, v1

    .line 91
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 94
    move-result v1

    .line 95
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 98
    move-result-object v1

    .line 99
    check-cast v1, Landroidx/camera/core/impl/s3;

    .line 101
    move-object/from16 v17, v5

    .line 103
    move-object/from16 v5, p3

    .line 105
    check-cast v5, Ljava/util/HashMap;

    .line 107
    invoke-virtual {v5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    move-result-object v5

    .line 111
    check-cast v5, Ljava/util/List;

    .line 113
    invoke-interface {v1}, Landroidx/camera/core/impl/t1;->getInputFormat()I

    .line 116
    move-result v1

    .line 117
    invoke-virtual {v0, v5, v1}, Landroidx/camera/camera2/internal/m5;->a(Ljava/util/List;I)Ljava/util/List;

    .line 120
    move-result-object v1

    .line 121
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 124
    move/from16 v1, p4

    .line 126
    move-object/from16 v5, v17

    .line 128
    goto :goto_0

    .line 129
    :cond_0
    move-object/from16 v17, v5

    .line 131
    invoke-direct {v0, v3}, Landroidx/camera/camera2/internal/m5;->o(Ljava/util/List;)Ljava/util/List;

    .line 134
    move-result-object v18

    .line 135
    new-instance v1, Ljava/util/HashMap;

    .line 137
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 140
    new-instance v3, Ljava/util/HashMap;

    .line 142
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 145
    move-object v5, v7

    .line 146
    new-instance v7, Ljava/util/HashMap;

    .line 148
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 151
    new-instance v8, Ljava/util/HashMap;

    .line 153
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 156
    invoke-static {v2, v4}, Landroidx/camera/camera2/internal/k5;->d(Ljava/util/List;Ljava/util/List;)Z

    .line 159
    move-result v19

    .line 160
    invoke-direct {v0, v2}, Landroidx/camera/camera2/internal/m5;->t(Ljava/util/List;)I

    .line 163
    move-result v6

    .line 164
    move-object/from16 p3, v1

    .line 166
    iget-boolean v1, v0, Landroidx/camera/camera2/internal/m5;->q:Z

    .line 168
    const/16 v20, 0x0

    .line 170
    if-eqz v1, :cond_7

    .line 172
    if-nez v19, :cond_7

    .line 174
    move-object/from16 v1, v18

    .line 176
    check-cast v1, Ljava/util/ArrayList;

    .line 178
    move-object/from16 v19, v9

    .line 180
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 183
    move-result v9

    .line 184
    move/from16 v0, v16

    .line 186
    move-object/from16 v21, v20

    .line 188
    :goto_1
    if-ge v0, v9, :cond_4

    .line 190
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 193
    move-result-object v21

    .line 194
    add-int/lit8 v22, v0, 0x1

    .line 196
    check-cast v21, Ljava/util/List;

    .line 198
    move-object/from16 v0, p0

    .line 200
    move-object/from16 v23, v1

    .line 202
    move/from16 p4, v9

    .line 204
    move/from16 v1, p1

    .line 206
    move-object v9, v5

    .line 207
    move-object/from16 v5, v17

    .line 209
    move/from16 v17, v11

    .line 211
    move-object v11, v3

    .line 212
    move-object/from16 v3, v21

    .line 214
    invoke-direct/range {v0 .. v8}, Landroidx/camera/camera2/internal/m5;->D(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/util/Map;Ljava/util/Map;)Landroid/util/Pair;

    .line 217
    move-result-object v3

    .line 218
    move-object v1, v7

    .line 219
    move v7, v6

    .line 220
    move-object v6, v8

    .line 221
    iget-object v3, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 223
    check-cast v3, Ljava/util/List;

    .line 225
    invoke-virtual {v0, v10, v3}, Landroidx/camera/camera2/internal/m5;->u(Landroidx/camera/camera2/internal/m5$b;Ljava/util/List;)Ljava/util/List;

    .line 228
    move-result-object v3

    .line 229
    if-eqz v3, :cond_1

    .line 231
    invoke-static {v1, v6, v3}, Landroidx/camera/camera2/internal/k5;->a(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)Z

    .line 234
    move-result v8

    .line 235
    if-nez v8, :cond_1

    .line 237
    move-object/from16 v3, v20

    .line 239
    :cond_1
    if-eqz v3, :cond_3

    .line 241
    iget-object v8, v0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 243
    invoke-static {v8, v3}, Landroidx/camera/camera2/internal/k5;->c(Landroidx/camera/camera2/internal/compat/w;Ljava/util/List;)Z

    .line 246
    move-result v8

    .line 247
    if-eqz v8, :cond_2

    .line 249
    move-object/from16 v21, v3

    .line 251
    goto :goto_3

    .line 252
    :cond_2
    move-object/from16 v21, v20

    .line 254
    goto :goto_2

    .line 255
    :cond_3
    move-object/from16 v21, v3

    .line 257
    :goto_2
    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 260
    invoke-virtual {v6}, Ljava/util/HashMap;->clear()V

    .line 263
    move-object v8, v6

    .line 264
    move v6, v7

    .line 265
    move-object v3, v11

    .line 266
    move/from16 v11, v17

    .line 268
    move/from16 v0, v22

    .line 270
    move-object v7, v1

    .line 271
    move-object/from16 v17, v5

    .line 273
    move-object v5, v9

    .line 274
    move-object/from16 v1, v23

    .line 276
    move/from16 v9, p4

    .line 278
    goto :goto_1

    .line 279
    :cond_4
    move-object/from16 v0, p0

    .line 281
    move-object v9, v5

    .line 282
    move-object v1, v7

    .line 283
    move-object/from16 v5, v17

    .line 285
    move v7, v6

    .line 286
    move-object v6, v8

    .line 287
    move/from16 v17, v11

    .line 289
    move-object v11, v3

    .line 290
    :goto_3
    if-nez v21, :cond_6

    .line 292
    if-eqz v17, :cond_5

    .line 294
    goto :goto_4

    .line 295
    :cond_5
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 297
    new-instance v3, Ljava/lang/StringBuilder;

    .line 299
    invoke-direct {v3, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 302
    iget-object v5, v0, Landroidx/camera/camera2/internal/m5;->i:Ljava/lang/String;

    .line 304
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 307
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 310
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 313
    invoke-virtual {v3, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 319
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    move-result-object v2

    .line 323
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 326
    throw v1

    .line 327
    :cond_6
    :goto_4
    move-object/from16 v12, v21

    .line 329
    goto :goto_5

    .line 330
    :cond_7
    move-object v11, v3

    .line 331
    move-object v1, v7

    .line 332
    move-object/from16 v19, v9

    .line 334
    move-object v9, v5

    .line 335
    move v7, v6

    .line 336
    move-object v6, v8

    .line 337
    move-object/from16 v5, v17

    .line 339
    move-object/from16 v12, v20

    .line 341
    :goto_5
    move-object/from16 v3, v18

    .line 343
    check-cast v3, Ljava/util/ArrayList;

    .line 345
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 348
    move-result v8

    .line 349
    move/from16 p4, v7

    .line 351
    move/from16 v7, v16

    .line 353
    move/from16 v17, v7

    .line 355
    move/from16 v18, v17

    .line 357
    move-object/from16 v21, v20

    .line 359
    move-object/from16 v22, v21

    .line 361
    const v24, 0x7fffffff

    .line 364
    const v25, 0x7fffffff

    .line 367
    :goto_6
    if-ge v7, v8, :cond_13

    .line 369
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 372
    move-result-object v26

    .line 373
    add-int/lit8 v27, v7, 0x1

    .line 375
    check-cast v26, Ljava/util/List;

    .line 377
    const/4 v7, 0x0

    .line 378
    move/from16 v28, v8

    .line 380
    const/4 v8, 0x0

    .line 381
    move-object/from16 v23, v6

    .line 383
    move/from16 v6, p4

    .line 385
    move-object/from16 p4, v14

    .line 387
    move-object/from16 v14, v23

    .line 389
    move-object/from16 v23, v3

    .line 391
    move-object/from16 v29, v13

    .line 393
    move-object/from16 v3, v26

    .line 395
    move-object v13, v1

    .line 396
    move-object/from16 v26, v12

    .line 398
    const v12, 0x7fffffff

    .line 401
    move/from16 v1, p1

    .line 403
    invoke-direct/range {v0 .. v8}, Landroidx/camera/camera2/internal/m5;->D(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/util/Map;Ljava/util/Map;)Landroid/util/Pair;

    .line 406
    move-result-object v7

    .line 407
    iget-object v1, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 409
    check-cast v1, Ljava/util/List;

    .line 411
    iget-object v7, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 413
    check-cast v7, Ljava/lang/Integer;

    .line 415
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 418
    move-result v7

    .line 419
    if-eqz v15, :cond_8

    .line 421
    if-le v6, v7, :cond_8

    .line 423
    invoke-virtual {v15}, Landroid/util/Range;->getLower()Ljava/lang/Comparable;

    .line 426
    move-result-object v30

    .line 427
    check-cast v30, Ljava/lang/Integer;

    .line 429
    invoke-virtual/range {v30 .. v30}, Ljava/lang/Integer;->intValue()I

    .line 432
    move-result v8

    .line 433
    if-ge v7, v8, :cond_8

    .line 435
    move/from16 v8, v16

    .line 437
    goto :goto_7

    .line 438
    :cond_8
    const/4 v8, 0x1

    .line 439
    :goto_7
    if-nez v17, :cond_c

    .line 441
    invoke-virtual {v0, v10, v1}, Landroidx/camera/camera2/internal/m5;->c(Landroidx/camera/camera2/internal/m5$b;Ljava/util/List;)Z

    .line 444
    move-result v30

    .line 445
    if-eqz v30, :cond_c

    .line 447
    move-object/from16 v30, v3

    .line 449
    move/from16 v3, v24

    .line 451
    if-ne v3, v12, :cond_9

    .line 453
    goto :goto_8

    .line 454
    :cond_9
    if-ge v3, v7, :cond_a

    .line 456
    :goto_8
    move/from16 v24, v7

    .line 458
    move-object/from16 v21, v30

    .line 460
    goto :goto_9

    .line 461
    :cond_a
    move/from16 v24, v3

    .line 463
    :goto_9
    if-eqz v8, :cond_d

    .line 465
    if-eqz v18, :cond_b

    .line 467
    move-object/from16 v3, v22

    .line 469
    move/from16 v5, v25

    .line 471
    move-object/from16 v1, v30

    .line 473
    goto/16 :goto_e

    .line 475
    :cond_b
    move/from16 v24, v7

    .line 477
    move-object/from16 v21, v30

    .line 479
    const/16 v17, 0x1

    .line 481
    goto :goto_a

    .line 482
    :cond_c
    move-object/from16 v30, v3

    .line 484
    move/from16 v3, v24

    .line 486
    move/from16 v24, v3

    .line 488
    :cond_d
    :goto_a
    if-eqz v26, :cond_11

    .line 490
    if-nez v18, :cond_11

    .line 492
    invoke-virtual {v0, v10, v1}, Landroidx/camera/camera2/internal/m5;->u(Landroidx/camera/camera2/internal/m5$b;Ljava/util/List;)Ljava/util/List;

    .line 495
    move-result-object v1

    .line 496
    if-eqz v1, :cond_11

    .line 498
    move/from16 v1, v25

    .line 500
    if-ne v1, v12, :cond_e

    .line 502
    goto :goto_b

    .line 503
    :cond_e
    if-ge v1, v7, :cond_f

    .line 505
    :goto_b
    move/from16 v25, v7

    .line 507
    move-object/from16 v22, v30

    .line 509
    goto :goto_c

    .line 510
    :cond_f
    move/from16 v25, v1

    .line 512
    :goto_c
    if-eqz v8, :cond_12

    .line 514
    if-eqz v17, :cond_10

    .line 516
    move v5, v7

    .line 517
    move-object/from16 v1, v21

    .line 519
    move/from16 v7, v24

    .line 521
    move-object/from16 v3, v30

    .line 523
    goto :goto_e

    .line 524
    :cond_10
    move/from16 v25, v7

    .line 526
    move-object/from16 v22, v30

    .line 528
    const/16 v18, 0x1

    .line 530
    goto :goto_d

    .line 531
    :cond_11
    move/from16 v1, v25

    .line 533
    move/from16 v25, v1

    .line 535
    :cond_12
    :goto_d
    move-object v1, v14

    .line 536
    move-object/from16 v14, p4

    .line 538
    move/from16 p4, v6

    .line 540
    move-object v6, v1

    .line 541
    move-object v1, v13

    .line 542
    move-object/from16 v3, v23

    .line 544
    move-object/from16 v12, v26

    .line 546
    move/from16 v7, v27

    .line 548
    move/from16 v8, v28

    .line 550
    move-object/from16 v13, v29

    .line 552
    goto/16 :goto_6

    .line 554
    :cond_13
    move-object/from16 v26, v12

    .line 556
    move-object/from16 v29, v13

    .line 558
    move-object/from16 p4, v14

    .line 560
    move/from16 v3, v24

    .line 562
    move-object v13, v1

    .line 563
    move-object v14, v6

    .line 564
    move/from16 v1, v25

    .line 566
    move v5, v1

    .line 567
    move v7, v3

    .line 568
    move-object/from16 v1, v21

    .line 570
    move-object/from16 v3, v22

    .line 572
    :goto_e
    if-eqz v1, :cond_1b

    .line 574
    if-eqz v15, :cond_14

    .line 576
    invoke-direct {v0, v15, v7}, Landroidx/camera/camera2/internal/m5;->q(Landroid/util/Range;I)Landroid/util/Range;

    .line 579
    move-result-object v20

    .line 580
    :cond_14
    move-object/from16 v6, v20

    .line 582
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 585
    move-result v8

    .line 586
    move/from16 v10, v16

    .line 588
    :goto_f
    if-ge v10, v8, :cond_16

    .line 590
    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 593
    move-result-object v12

    .line 594
    add-int/lit8 v10, v10, 0x1

    .line 596
    check-cast v12, Landroidx/camera/core/impl/s3;

    .line 598
    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 601
    move-result v15

    .line 602
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 605
    move-result-object v15

    .line 606
    invoke-virtual {v9, v15}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 609
    move-result v15

    .line 610
    invoke-interface {v1, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 613
    move-result-object v15

    .line 614
    check-cast v15, Landroid/util/Size;

    .line 616
    invoke-static {v15}, Landroidx/camera/core/impl/f3;->a(Landroid/util/Size;)Landroidx/camera/core/impl/f3$a;

    .line 619
    move-result-object v15

    .line 620
    move/from16 p1, v8

    .line 622
    move-object/from16 v8, v19

    .line 624
    check-cast v8, Ljava/util/HashMap;

    .line 626
    invoke-virtual {v8, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 629
    move-result-object v8

    .line 630
    check-cast v8, Landroidx/camera/core/m0;

    .line 632
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 635
    invoke-virtual {v15, v8}, Landroidx/camera/core/impl/f3$a;->b(Landroidx/camera/core/m0;)Landroidx/camera/core/impl/f3$a;

    .line 638
    invoke-static {v12}, Landroidx/camera/camera2/internal/k5;->e(Landroidx/camera/core/impl/s3;)Landroidx/camera/camera2/impl/a;

    .line 641
    move-result-object v8

    .line 642
    invoke-virtual {v15, v8}, Landroidx/camera/core/impl/f3$a;->d(Landroidx/camera/core/impl/w0;)Landroidx/camera/core/impl/f3$a;

    .line 645
    move/from16 v8, p5

    .line 647
    invoke-virtual {v15, v8}, Landroidx/camera/core/impl/f3$a;->f(Z)Landroidx/camera/core/impl/f3$a;

    .line 650
    if-eqz v6, :cond_15

    .line 652
    invoke-virtual {v15, v6}, Landroidx/camera/core/impl/f3$a;->c(Landroid/util/Range;)Landroidx/camera/core/impl/f3$a;

    .line 655
    :cond_15
    invoke-virtual {v15}, Landroidx/camera/core/impl/f3$a;->a()Landroidx/camera/core/impl/f3;

    .line 658
    move-result-object v15

    .line 659
    invoke-virtual {v11, v12, v15}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 662
    move/from16 v8, p1

    .line 664
    goto :goto_f

    .line 665
    :cond_16
    if-eqz v26, :cond_17

    .line 667
    if-ne v7, v5, :cond_17

    .line 669
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 672
    move-result v4

    .line 673
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 676
    move-result v5

    .line 677
    if-ne v4, v5, :cond_17

    .line 679
    move/from16 v4, v16

    .line 681
    :goto_10
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 684
    move-result v5

    .line 685
    if-ge v4, v5, :cond_19

    .line 687
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 690
    move-result-object v5

    .line 691
    check-cast v5, Landroid/util/Size;

    .line 693
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 696
    move-result-object v6

    .line 697
    invoke-virtual {v5, v6}, Landroid/util/Size;->equals(Ljava/lang/Object;)Z

    .line 700
    move-result v5

    .line 701
    if-nez v5, :cond_18

    .line 703
    :cond_17
    move-object/from16 v3, p3

    .line 705
    goto :goto_11

    .line 706
    :cond_18
    add-int/lit8 v4, v4, 0x1

    .line 708
    goto :goto_10

    .line 709
    :cond_19
    iget-object v1, v0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 711
    move-object/from16 v3, p3

    .line 713
    invoke-static {v1, v2, v11, v3}, Landroidx/camera/camera2/internal/k5;->k(Landroidx/camera/camera2/internal/compat/w;Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)Z

    .line 716
    move-result v1

    .line 717
    if-nez v1, :cond_1a

    .line 719
    move-object/from16 v1, v26

    .line 721
    invoke-static {v11, v3, v13, v14, v1}, Landroidx/camera/camera2/internal/k5;->l(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V

    .line 724
    :cond_1a
    :goto_11
    new-instance v1, Landroid/util/Pair;

    .line 726
    invoke-direct {v1, v11, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 729
    return-object v1

    .line 730
    :cond_1b
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 732
    new-instance v3, Ljava/lang/StringBuilder;

    .line 734
    move-object/from16 v5, p4

    .line 736
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 739
    iget-object v5, v0, Landroidx/camera/camera2/internal/m5;->i:Ljava/lang/String;

    .line 741
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 744
    const-string v5, " and Hardware level: "

    .line 746
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 749
    iget v5, v0, Landroidx/camera/camera2/internal/m5;->m:I

    .line 751
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 754
    const-string v5, ". May be the specified resolution is too large and not supported. Existing surfaces: "

    .line 756
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 759
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 762
    move-object/from16 v6, v29

    .line 764
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 767
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 770
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 773
    move-result-object v2

    .line 774
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 777
    throw v1

    .line 778
    :cond_1c
    move-object v6, v13

    .line 779
    move-object v5, v14

    .line 780
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 782
    new-instance v3, Ljava/lang/StringBuilder;

    .line 784
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 787
    iget-object v5, v0, Landroidx/camera/camera2/internal/m5;->i:Ljava/lang/String;

    .line 789
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 792
    invoke-virtual {v3, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 795
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 798
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 801
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 804
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 807
    move-result-object v2

    .line 808
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 811
    throw v1
.end method

.method G(I)Landroidx/camera/core/impl/i3;
    .locals 2
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->u:Ljava/util/List;

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 15
    invoke-virtual {v0}, Landroidx/camera/core/impl/i3;->j()Ljava/util/Map;

    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Landroidx/camera/core/internal/utils/c;->e:Landroid/util/Size;

    .line 21
    invoke-direct {p0, v0, v1, p1}, Landroidx/camera/camera2/internal/m5;->R(Ljava/util/Map;Landroid/util/Size;I)V

    .line 24
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 26
    invoke-virtual {v0}, Landroidx/camera/core/impl/i3;->h()Ljava/util/Map;

    .line 29
    move-result-object v0

    .line 30
    sget-object v1, Landroidx/camera/core/internal/utils/c;->g:Landroid/util/Size;

    .line 32
    invoke-direct {p0, v0, v1, p1}, Landroidx/camera/camera2/internal/m5;->R(Ljava/util/Map;Landroid/util/Size;I)V

    .line 35
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 37
    invoke-virtual {v0}, Landroidx/camera/core/impl/i3;->d()Ljava/util/Map;

    .line 40
    move-result-object v0

    .line 41
    invoke-direct {p0, v0, p1}, Landroidx/camera/camera2/internal/m5;->Q(Ljava/util/Map;I)V

    .line 44
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 46
    invoke-virtual {v0}, Landroidx/camera/core/impl/i3;->l()Ljava/util/Map;

    .line 49
    move-result-object v0

    .line 50
    invoke-direct {p0, v0, p1}, Landroidx/camera/camera2/internal/m5;->S(Ljava/util/Map;I)V

    .line 53
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->u:Ljava/util/List;

    .line 55
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    move-result-object p1

    .line 59
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    :cond_0
    iget-object p1, p0, Landroidx/camera/camera2/internal/m5;->t:Landroidx/camera/core/impl/i3;

    .line 64
    return-object p1
.end method

.method J()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/m5;->o:Z

    .line 3
    return v0
.end method

.method K()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/camera/camera2/internal/m5;->n:Z

    .line 3
    return v0
.end method

.method P(IILandroid/util/Size;)Landroidx/camera/core/impl/h3;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Landroidx/camera/camera2/internal/m5;->G(I)Landroidx/camera/core/impl/i3;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p1, p2, p3, v0}, Landroidx/camera/core/impl/h3;->h(IILandroid/util/Size;Landroidx/camera/core/impl/i3;)Landroidx/camera/core/impl/h3;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method a(Ljava/util/List;I)Ljava/util/List;
    .locals 5
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;I)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->w:Landroidx/camera/camera2/internal/compat/workaround/x;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/m5;->i:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/camera/camera2/internal/m5;->k:Landroidx/camera/camera2/internal/compat/w;

    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/camera/camera2/internal/compat/workaround/x;->a(Ljava/lang/String;Landroidx/camera/camera2/internal/compat/w;)I

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_2

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_1

    .line 16
    const/4 v1, 0x2

    .line 17
    if-eq v0, v1, :cond_0

    .line 19
    const/4 v0, 0x0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/16 v0, 0x100

    .line 23
    invoke-virtual {p0, v0}, Landroidx/camera/camera2/internal/m5;->G(I)Landroidx/camera/core/impl/i3;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, v0}, Landroidx/camera/core/impl/i3;->c(I)Landroid/util/Size;

    .line 30
    move-result-object v0

    .line 31
    new-instance v1, Landroid/util/Rational;

    .line 33
    invoke-virtual {v0}, Landroid/util/Size;->getWidth()I

    .line 36
    move-result v2

    .line 37
    invoke-virtual {v0}, Landroid/util/Size;->getHeight()I

    .line 40
    move-result v0

    .line 41
    invoke-direct {v1, v2, v0}, Landroid/util/Rational;-><init>(II)V

    .line 44
    move-object v0, v1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    sget-object v0, Landroidx/camera/core/impl/utils/b;->c:Landroid/util/Rational;

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    sget-object v0, Landroidx/camera/core/impl/utils/b;->a:Landroid/util/Rational;

    .line 51
    :goto_0
    if-nez v0, :cond_3

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    new-instance v1, Ljava/util/ArrayList;

    .line 56
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 59
    new-instance v2, Ljava/util/ArrayList;

    .line 61
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 64
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 67
    move-result-object p1

    .line 68
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 71
    move-result v3

    .line 72
    if-eqz v3, :cond_5

    .line 74
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 77
    move-result-object v3

    .line 78
    check-cast v3, Landroid/util/Size;

    .line 80
    invoke-static {v3, v0}, Landroidx/camera/core/impl/utils/b;->a(Landroid/util/Size;Landroid/util/Rational;)Z

    .line 83
    move-result v4

    .line 84
    if-eqz v4, :cond_4

    .line 86
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    goto :goto_1

    .line 90
    :cond_4
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    goto :goto_1

    .line 94
    :cond_5
    const/4 p1, 0x0

    .line 95
    invoke-virtual {v2, p1, v1}, Ljava/util/ArrayList;->addAll(ILjava/util/Collection;)Z

    .line 98
    move-object p1, v2

    .line 99
    :goto_2
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->x:Landroidx/camera/camera2/internal/compat/workaround/t;

    .line 101
    invoke-static {p2}, Landroidx/camera/core/impl/h3;->e(I)Landroidx/camera/core/impl/h3$b;

    .line 104
    move-result-object p2

    .line 105
    invoke-virtual {v0, p2, p1}, Landroidx/camera/camera2/internal/compat/workaround/t;->a(Landroidx/camera/core/impl/h3$b;Ljava/util/List;)Ljava/util/List;

    .line 108
    move-result-object p1

    .line 109
    return-object p1
.end method

.method c(Landroidx/camera/camera2/internal/m5$b;Ljava/util/List;)Z
    .locals 3
    .param p1    # Landroidx/camera/camera2/internal/m5$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/camera2/internal/m5$b;",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/h3;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/camera/camera2/internal/m5;->C(Landroidx/camera/camera2/internal/m5$b;)Ljava/util/List;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x0

    .line 10
    move v1, v0

    .line 11
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_2

    .line 17
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/camera/core/impl/g3;

    .line 23
    invoke-virtual {v1, p2}, Landroidx/camera/core/impl/g3;->d(Ljava/util/List;)Ljava/util/List;

    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_1

    .line 29
    const/4 v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    move v1, v0

    .line 32
    :goto_0
    if-eqz v1, :cond_0

    .line 34
    :cond_2
    return v1
.end method

.method p()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/m5;->i:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method u(Landroidx/camera/camera2/internal/m5$b;Ljava/util/List;)Ljava/util/List;
    .locals 2
    .param p1    # Landroidx/camera/camera2/internal/m5$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/camera2/internal/m5$b;",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/h3;",
            ">;)",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/h3;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/camera/camera2/internal/k5;->n(Landroidx/camera/camera2/internal/m5$b;)Z

    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 8
    return-object v0

    .line 9
    :cond_0
    iget-object p1, p0, Landroidx/camera/camera2/internal/m5;->h:Ljava/util/List;

    .line 11
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object p1

    .line 15
    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_2

    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Landroidx/camera/core/impl/g3;

    .line 27
    invoke-virtual {v1, p2}, Landroidx/camera/core/impl/g3;->d(Ljava/util/List;)Ljava/util/List;

    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_1

    .line 33
    return-object v1

    .line 34
    :cond_2
    return-object v0
.end method
