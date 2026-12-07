.class public Landroidx/camera/core/streamsharing/b;
.super Ljava/lang/Object;
.source "ResolutionsMerger.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/streamsharing/b$a;
    }
.end annotation


# static fields
.field private static final h:Ljava/lang/String;

.field private static final i:D


# instance fields
.field private final a:Landroid/util/Size;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final b:Landroid/util/Rational;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final c:Landroid/util/Rational;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final d:Ljava/util/Set;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/camera/core/impl/s3<",
            "*>;>;"
        }
    .end annotation
.end field

.field private final e:Landroidx/camera/core/internal/k;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final f:Landroidx/camera/core/impl/h0;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final g:Ljava/util/Map;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/camera/core/impl/s3<",
            "*>;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "ResolutionsMerger"

    sput-object v0, Landroidx/camera/core/streamsharing/b;->h:Ljava/lang/String;

    .line 1
    const-wide v0, 0x4002f684bda12f68L    # 2.3703703703703702

    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 9
    move-result-wide v0

    .line 10
    sput-wide v0, Landroidx/camera/core/streamsharing/b;->i:D

    .line 12
    return-void
.end method

.method private constructor <init>(Landroid/util/Size;Landroidx/camera/core/impl/h0;Ljava/util/Set;)V
    .locals 1
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/h0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Size;",
            "Landroidx/camera/core/impl/h0;",
            "Ljava/util/Set<",
            "Landroidx/camera/core/impl/s3<",
            "*>;>;)V"
        }
    .end annotation

    .prologue
    .line 4
    new-instance v0, Landroidx/camera/core/internal/k;

    invoke-direct {v0, p2, p1}, Landroidx/camera/core/internal/k;-><init>(Landroidx/camera/core/impl/h0;Landroid/util/Size;)V

    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/camera/core/streamsharing/b;-><init>(Landroid/util/Size;Landroidx/camera/core/impl/h0;Ljava/util/Set;Landroidx/camera/core/internal/k;)V

    return-void
.end method

.method constructor <init>(Landroid/util/Size;Landroidx/camera/core/impl/h0;Ljava/util/Set;Landroidx/camera/core/internal/k;)V
    .locals 1
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/h0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/Set;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroidx/camera/core/internal/k;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Size;",
            "Landroidx/camera/core/impl/h0;",
            "Ljava/util/Set<",
            "Landroidx/camera/core/impl/s3<",
            "*>;>;",
            "Landroidx/camera/core/internal/k;",
            ")V"
        }
    .end annotation

    .prologue
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Landroidx/camera/core/streamsharing/b;->g:Ljava/util/Map;

    .line 7
    iput-object p1, p0, Landroidx/camera/core/streamsharing/b;->a:Landroid/util/Size;

    .line 8
    invoke-static {p1}, Landroidx/camera/core/streamsharing/b;->u(Landroid/util/Size;)Landroid/util/Rational;

    move-result-object p1

    iput-object p1, p0, Landroidx/camera/core/streamsharing/b;->b:Landroid/util/Rational;

    .line 9
    invoke-static {p1}, Landroidx/camera/core/streamsharing/b;->n(Landroid/util/Rational;)Landroid/util/Rational;

    move-result-object p1

    iput-object p1, p0, Landroidx/camera/core/streamsharing/b;->c:Landroid/util/Rational;

    .line 10
    iput-object p2, p0, Landroidx/camera/core/streamsharing/b;->f:Landroidx/camera/core/impl/h0;

    .line 11
    iput-object p3, p0, Landroidx/camera/core/streamsharing/b;->d:Ljava/util/Set;

    .line 12
    iput-object p4, p0, Landroidx/camera/core/streamsharing/b;->e:Landroidx/camera/core/internal/k;

    return-void
.end method

.method constructor <init>(Landroidx/camera/core/impl/i0;Ljava/util/Set;)V
    .locals 1
    .param p1    # Landroidx/camera/core/impl/i0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/Set;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/i0;",
            "Ljava/util/Set<",
            "Landroidx/camera/core/impl/s3<",
            "*>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/camera/core/impl/i0;->m()Landroidx/camera/core/impl/CameraControlInternal;

    move-result-object v0

    invoke-interface {v0}, Landroidx/camera/core/impl/CameraControlInternal;->p()Landroid/graphics/Rect;

    move-result-object v0

    invoke-static {v0}, Landroidx/camera/core/impl/utils/y;->p(Landroid/graphics/Rect;)Landroid/util/Size;

    move-result-object v0

    .line 2
    invoke-interface {p1}, Landroidx/camera/core/impl/i0;->f()Landroidx/camera/core/impl/h0;

    move-result-object p1

    .line 3
    invoke-direct {p0, v0, p1, p2}, Landroidx/camera/core/streamsharing/b;-><init>(Landroid/util/Size;Landroidx/camera/core/impl/h0;Ljava/util/Set;)V

    return-void
.end method

.method private static A(Ljava/util/Collection;Landroid/util/Size;)Z
    .locals 1
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroid/util/Size;",
            ">;",
            "Landroid/util/Size;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/util/Size;

    .line 17
    invoke-static {v0, p1}, Landroidx/camera/core/streamsharing/b;->y(Landroid/util/Size;Landroid/util/Size;)Z

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    return p0
.end method

.method private B(Landroid/util/Rational;Landroid/util/Size;)Z
    .locals 1
    .param p1    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/streamsharing/b;->b:Landroid/util/Rational;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/Rational;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    invoke-static {p2, p1}, Landroidx/camera/core/impl/utils/b;->a(Landroid/util/Size;Landroid/util/Rational;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/camera/core/streamsharing/b;->b:Landroid/util/Rational;

    .line 18
    invoke-virtual {v0}, Landroid/util/Rational;->floatValue()F

    .line 21
    move-result v0

    .line 22
    invoke-virtual {p1}, Landroid/util/Rational;->floatValue()F

    .line 25
    move-result p1

    .line 26
    invoke-static {p2}, Landroidx/camera/core/streamsharing/b;->N(Landroid/util/Size;)Landroid/util/Rational;

    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p2}, Landroid/util/Rational;->floatValue()F

    .line 33
    move-result p2

    .line 34
    invoke-direct {p0, v0, p1, p2}, Landroidx/camera/core/streamsharing/b;->b(FFF)Z

    .line 37
    move-result p1

    .line 38
    return p1

    .line 39
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 40
    return p1
.end method

.method private C(Landroid/util/Size;Landroid/util/Size;)Z
    .locals 0
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/camera/core/streamsharing/b;->N(Landroid/util/Size;)Landroid/util/Rational;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1, p2}, Landroidx/camera/core/streamsharing/b;->B(Landroid/util/Rational;Landroid/util/Size;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method private D()Z
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/camera/core/streamsharing/b;->l()Ljava/util/Set;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/util/HashSet;

    .line 7
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_1

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroid/util/Size;

    .line 23
    iget-object v2, p0, Landroidx/camera/core/streamsharing/b;->c:Landroid/util/Rational;

    .line 25
    invoke-static {v1, v2}, Landroidx/camera/core/impl/utils/b;->a(Landroid/util/Size;Landroid/util/Rational;)Z

    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 31
    const/4 v0, 0x1

    .line 32
    return v0

    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    return v0
.end method

.method private static E(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    new-instance v1, Ljava/util/LinkedHashSet;

    .line 12
    invoke-direct {v1, p0}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 15
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 18
    return-object v0
.end method

.method static F(Landroid/graphics/Rect;)Landroid/graphics/Rect;
    .locals 4
    .param p0    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 3
    iget v1, p0, Landroid/graphics/Rect;->top:I

    .line 5
    iget v2, p0, Landroid/graphics/Rect;->left:I

    .line 7
    iget v3, p0, Landroid/graphics/Rect;->bottom:I

    .line 9
    iget p0, p0, Landroid/graphics/Rect;->right:I

    .line 11
    invoke-direct {v0, v1, v2, v3, p0}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 14
    return-object v0
.end method

.method private G(Ljava/util/List;Z)Ljava/util/List;
    .locals 6
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;Z)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/camera/core/streamsharing/b;->x(Ljava/util/List;)Ljava/util/Map;

    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    check-cast p1, Ljava/util/HashMap;

    .line 9
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 12
    move-result-object v1

    .line 13
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 16
    invoke-direct {p0, v0}, Landroidx/camera/core/streamsharing/b;->K(Ljava/util/List;)V

    .line 19
    new-instance v1, Ljava/util/ArrayList;

    .line 21
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 24
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x0

    .line 29
    :cond_0
    :goto_0
    if-ge v3, v2, :cond_2

    .line 31
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v4

    .line 35
    add-int/lit8 v3, v3, 0x1

    .line 37
    check-cast v4, Landroid/util/Rational;

    .line 39
    sget-object v5, Landroidx/camera/core/impl/utils/b;->c:Landroid/util/Rational;

    .line 41
    invoke-virtual {v4, v5}, Landroid/util/Rational;->equals(Ljava/lang/Object;)Z

    .line 44
    move-result v5

    .line 45
    if-nez v5, :cond_0

    .line 47
    sget-object v5, Landroidx/camera/core/impl/utils/b;->a:Landroid/util/Rational;

    .line 49
    invoke-virtual {v4, v5}, Landroid/util/Rational;->equals(Ljava/lang/Object;)Z

    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {p1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object v5

    .line 60
    check-cast v5, Ljava/util/List;

    .line 62
    invoke-static {v5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 65
    check-cast v5, Ljava/util/List;

    .line 67
    invoke-direct {p0, v4, v5, p2}, Landroidx/camera/core/streamsharing/b;->I(Landroid/util/Rational;Ljava/util/List;Z)Ljava/util/List;

    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    return-object v1
.end method

.method private H(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-direct {p0}, Landroidx/camera/core/streamsharing/b;->D()Z

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 13
    iget-object v1, p0, Landroidx/camera/core/streamsharing/b;->b:Landroid/util/Rational;

    .line 15
    invoke-direct {p0, v1, p1, v2}, Landroidx/camera/core/streamsharing/b;->I(Landroid/util/Rational;Ljava/util/List;Z)Ljava/util/List;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 22
    :cond_0
    iget-object v1, p0, Landroidx/camera/core/streamsharing/b;->c:Landroid/util/Rational;

    .line 24
    invoke-direct {p0, v1, p1, v2}, Landroidx/camera/core/streamsharing/b;->I(Landroid/util/Rational;Ljava/util/List;Z)Ljava/util/List;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 31
    invoke-direct {p0, p1, v2}, Landroidx/camera/core/streamsharing/b;->G(Ljava/util/List;Z)Ljava/util/List;

    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 38
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 41
    move-result v1

    .line 42
    const-string v2, "ResolutionsMerger"

    .line 44
    if-eqz v1, :cond_1

    .line 46
    const-string v1, "Failed to find a parent resolution that does not result in double-cropping, this might due to camera not supporting 4:3 and 16:9resolutions or a strict ResolutionSelector settings. Starting resolution selection process with resolutions that might have a smaller FOV."

    .line 48
    invoke-static {v2, v1}, Landroidx/camera/core/j2;->q(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    const/4 v1, 0x1

    .line 52
    invoke-direct {p0, p1, v1}, Landroidx/camera/core/streamsharing/b;->G(Ljava/util/List;Z)Ljava/util/List;

    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 59
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 61
    const-string v1, "Parent resolutions: "

    .line 63
    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 66
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 69
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 72
    move-result-object p1

    .line 73
    invoke-static {v2, p1}, Landroidx/camera/core/j2;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    return-object v0
.end method

.method private I(Landroid/util/Rational;Ljava/util/List;Z)Ljava/util/List;
    .locals 4
    .param p1    # Landroid/util/Rational;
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
            "Landroid/util/Rational;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;Z)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/camera/core/streamsharing/b;->g(Landroid/util/Rational;Ljava/util/List;)Ljava/util/List;

    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Landroidx/camera/core/streamsharing/b;->L(Ljava/util/List;)V

    .line 8
    new-instance v0, Ljava/util/HashSet;

    .line 10
    invoke-direct {v0, p2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 13
    iget-object v1, p0, Landroidx/camera/core/streamsharing/b;->d:Ljava/util/Set;

    .line 15
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 18
    move-result-object v1

    .line 19
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_2

    .line 25
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Landroidx/camera/core/impl/s3;

    .line 31
    invoke-direct {p0, v2}, Landroidx/camera/core/streamsharing/b;->v(Landroidx/camera/core/impl/s3;)Ljava/util/List;

    .line 34
    move-result-object v2

    .line 35
    if-nez p3, :cond_0

    .line 37
    invoke-direct {p0, p1, v2}, Landroidx/camera/core/streamsharing/b;->d(Landroid/util/Rational;Ljava/util/List;)Ljava/util/List;

    .line 40
    move-result-object v2

    .line 41
    :cond_0
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_1

    .line 47
    new-instance p1, Ljava/util/ArrayList;

    .line 49
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 52
    return-object p1

    .line 53
    :cond_1
    invoke-static {v2, p2}, Landroidx/camera/core/streamsharing/b;->f(Ljava/util/Collection;Ljava/util/List;)Ljava/util/List;

    .line 56
    move-result-object p2

    .line 57
    invoke-static {v2, p2}, Landroidx/camera/core/streamsharing/b;->p(Ljava/util/Collection;Ljava/util/List;)Ljava/util/List;

    .line 60
    move-result-object v2

    .line 61
    invoke-interface {v0, v2}, Ljava/util/Set;->retainAll(Ljava/util/Collection;)Z

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    new-instance p1, Ljava/util/ArrayList;

    .line 67
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 70
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 73
    move-result-object p2

    .line 74
    :cond_3
    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 77
    move-result p3

    .line 78
    if-eqz p3, :cond_4

    .line 80
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 83
    move-result-object p3

    .line 84
    check-cast p3, Landroid/util/Size;

    .line 86
    invoke-virtual {v0, p3}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 89
    move-result v1

    .line 90
    if-nez v1, :cond_3

    .line 92
    invoke-virtual {p1, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 95
    goto :goto_1

    .line 96
    :cond_4
    return-object p1
.end method

.method private J()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/streamsharing/b;->d:Ljava/util/Set;

    .line 3
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 6
    move-result-object v0

    .line 7
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_2

    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroidx/camera/core/impl/s3;

    .line 20
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/s3;->M(Z)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    instance-of v2, v1, Landroidx/camera/core/impl/u1;

    .line 29
    if-eqz v2, :cond_0

    .line 31
    check-cast v1, Landroidx/camera/core/impl/u1;

    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-interface {v1, v2}, Landroidx/camera/core/impl/u1;->a0(Landroidx/camera/core/resolutionselector/c;)Landroidx/camera/core/resolutionselector/c;

    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_0

    .line 40
    invoke-virtual {v1}, Landroidx/camera/core/resolutionselector/c;->a()I

    .line 43
    move-result v1

    .line 44
    const/4 v2, 0x1

    .line 45
    if-ne v1, v2, :cond_0

    .line 47
    :cond_2
    return v2
.end method

.method private K(Ljava/util/List;)V
    .locals 3
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Rational;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/streamsharing/b;->a:Landroid/util/Size;

    .line 3
    invoke-static {v0}, Landroidx/camera/core/streamsharing/b;->M(Landroid/util/Size;)Landroid/util/Rational;

    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Landroidx/camera/core/streamsharing/b$a;

    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, v0, v2}, Landroidx/camera/core/streamsharing/b$a;-><init>(Landroid/util/Rational;Z)V

    .line 13
    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 16
    return-void
.end method

.method static L(Ljava/util/List;)V
    .locals 2
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/impl/utils/g;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Landroidx/camera/core/impl/utils/g;-><init>(Z)V

    .line 7
    invoke-static {p0, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 10
    return-void
.end method

.method private static M(Landroid/util/Size;)Landroid/util/Rational;
    .locals 2
    .param p0    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/util/Rational;

    .line 3
    invoke-virtual {p0}, Landroid/util/Size;->getWidth()I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0}, Landroid/util/Size;->getHeight()I

    .line 10
    move-result p0

    .line 11
    invoke-direct {v0, v1, p0}, Landroid/util/Rational;-><init>(II)V

    .line 14
    return-object v0
.end method

.method private static N(Landroid/util/Size;)Landroid/util/Rational;
    .locals 3
    .param p0    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/core/impl/utils/b;->a:Landroid/util/Rational;

    .line 3
    sget-object v1, Landroidx/camera/core/internal/utils/c;->c:Landroid/util/Size;

    .line 5
    invoke-static {p0, v0, v1}, Landroidx/camera/core/impl/utils/b;->b(Landroid/util/Size;Landroid/util/Rational;Landroid/util/Size;)Z

    .line 8
    move-result v2

    .line 9
    if-eqz v2, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    sget-object v0, Landroidx/camera/core/impl/utils/b;->c:Landroid/util/Rational;

    .line 14
    invoke-static {p0, v0, v1}, Landroidx/camera/core/impl/utils/b;->b(Landroid/util/Size;Landroid/util/Rational;Landroid/util/Size;)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    return-object v0

    .line 21
    :cond_1
    invoke-static {p0}, Landroidx/camera/core/streamsharing/b;->M(Landroid/util/Size;)Landroid/util/Rational;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method static synthetic a(Landroid/util/Rational;Landroid/util/Rational;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/camera/core/streamsharing/b;->c(Landroid/util/Rational;Landroid/util/Rational;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private b(FFF)Z
    .locals 3

    .prologue
    .line 1
    cmpl-float p1, p1, p2

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_3

    .line 6
    cmpl-float v1, p2, p3

    .line 8
    if-nez v1, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v2, 0x1

    .line 12
    if-lez p1, :cond_2

    .line 14
    cmpg-float p1, p2, p3

    .line 16
    if-gez p1, :cond_1

    .line 18
    return v2

    .line 19
    :cond_1
    return v0

    .line 20
    :cond_2
    if-lez v1, :cond_3

    .line 22
    return v2

    .line 23
    :cond_3
    :goto_0
    return v0
.end method

.method private static c(Landroid/util/Rational;Landroid/util/Rational;)F
    .locals 1
    .param p0    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/util/Rational;->floatValue()F

    .line 4
    move-result p0

    .line 5
    invoke-virtual {p1}, Landroid/util/Rational;->floatValue()F

    .line 8
    move-result p1

    .line 9
    cmpl-float v0, p0, p1

    .line 11
    if-lez v0, :cond_0

    .line 13
    div-float/2addr p1, p0

    .line 14
    return p1

    .line 15
    :cond_0
    div-float/2addr p0, p1

    .line 16
    return p0
.end method

.method private d(Landroid/util/Rational;Ljava/util/List;)Ljava/util/List;
    .locals 3
    .param p1    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Rational;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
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
    check-cast v1, Landroid/util/Size;

    .line 22
    invoke-direct {p0, p1, v1}, Landroidx/camera/core/streamsharing/b;->B(Landroid/util/Rational;Landroid/util/Size;)Z

    .line 25
    move-result v2

    .line 26
    if-nez v2, :cond_0

    .line 28
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-object v0
.end method

.method private static e(Ljava/util/List;)Ljava/util/List;
    .locals 7
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    new-instance v1, Ljava/util/ArrayList;

    .line 8
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 11
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object p0

    .line 15
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_5

    .line 21
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroid/util/Size;

    .line 27
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 30
    move-result-object v3

    .line 31
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 34
    move-result-object v3

    .line 35
    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_2

    .line 41
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    move-result-object v4

    .line 45
    check-cast v4, Landroid/util/Rational;

    .line 47
    invoke-static {v2, v4}, Landroidx/camera/core/impl/utils/b;->a(Landroid/util/Size;Landroid/util/Rational;)Z

    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_1

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    const/4 v4, 0x0

    .line 55
    :goto_1
    if-eqz v4, :cond_3

    .line 57
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Landroid/util/Size;

    .line 63
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    invoke-virtual {v2}, Landroid/util/Size;->getHeight()I

    .line 69
    move-result v5

    .line 70
    invoke-virtual {v3}, Landroid/util/Size;->getHeight()I

    .line 73
    move-result v6

    .line 74
    if-gt v5, v6, :cond_0

    .line 76
    invoke-virtual {v2}, Landroid/util/Size;->getWidth()I

    .line 79
    move-result v5

    .line 80
    invoke-virtual {v3}, Landroid/util/Size;->getWidth()I

    .line 83
    move-result v6

    .line 84
    if-gt v5, v6, :cond_0

    .line 86
    invoke-virtual {v2}, Landroid/util/Size;->getWidth()I

    .line 89
    move-result v5

    .line 90
    invoke-virtual {v3}, Landroid/util/Size;->getWidth()I

    .line 93
    move-result v6

    .line 94
    if-ne v5, v6, :cond_4

    .line 96
    invoke-virtual {v2}, Landroid/util/Size;->getHeight()I

    .line 99
    move-result v5

    .line 100
    invoke-virtual {v3}, Landroid/util/Size;->getHeight()I

    .line 103
    move-result v3

    .line 104
    if-ne v5, v3, :cond_4

    .line 106
    goto :goto_0

    .line 107
    :cond_3
    invoke-static {v2}, Landroidx/camera/core/streamsharing/b;->M(Landroid/util/Size;)Landroid/util/Rational;

    .line 110
    move-result-object v4

    .line 111
    :cond_4
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 114
    invoke-virtual {v0, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    goto :goto_0

    .line 118
    :cond_5
    return-object v1
.end method

.method static f(Ljava/util/Collection;Ljava/util/List;)Ljava/util/List;
    .locals 3
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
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
            "Ljava/util/Collection<",
            "Landroid/util/Size;",
            ">;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_3

    .line 7
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 22
    move-result-object p1

    .line 23
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroid/util/Size;

    .line 35
    invoke-static {p0, v1}, Landroidx/camera/core/streamsharing/b;->A(Ljava/util/Collection;Landroid/util/Size;)Z

    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_1

    .line 41
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    return-object v0

    .line 46
    :cond_3
    :goto_1
    new-instance p0, Ljava/util/ArrayList;

    .line 48
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 51
    return-object p0
.end method

.method static g(Landroid/util/Rational;Ljava/util/List;)Ljava/util/List;
    .locals 3
    .param p0    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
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
            "Landroid/util/Rational;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object p1

    .line 10
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_1

    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroid/util/Size;

    .line 22
    invoke-static {v1, p0}, Landroidx/camera/core/impl/utils/b;->a(Landroid/util/Size;Landroid/util/Rational;)Z

    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_0

    .line 28
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-object v0
.end method

.method private static h(Landroid/util/Size;)Landroid/util/Rational;
    .locals 4
    .param p0    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/util/Size;->getWidth()I

    .line 4
    move-result v0

    .line 5
    int-to-double v0, v0

    .line 6
    invoke-virtual {p0}, Landroid/util/Size;->getHeight()I

    .line 9
    move-result p0

    .line 10
    int-to-double v2, p0

    .line 11
    div-double/2addr v0, v2

    .line 12
    sget-wide v2, Landroidx/camera/core/streamsharing/b;->i:D

    .line 14
    cmpl-double p0, v0, v2

    .line 16
    if-lez p0, :cond_0

    .line 18
    sget-object p0, Landroidx/camera/core/impl/utils/b;->c:Landroid/util/Rational;

    .line 20
    return-object p0

    .line 21
    :cond_0
    sget-object p0, Landroidx/camera/core/impl/utils/b;->a:Landroid/util/Rational;

    .line 23
    return-object p0
.end method

.method private i()Ljava/util/List;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/streamsharing/b;->f:Landroidx/camera/core/impl/h0;

    .line 3
    const/16 v1, 0x22

    .line 5
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/h0;->x(I)Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private j()Ljava/util/List;
    .locals 2
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/streamsharing/b;->f:Landroidx/camera/core/impl/h0;

    .line 3
    const/16 v1, 0x22

    .line 5
    invoke-interface {v0, v1}, Landroidx/camera/core/impl/h0;->B(I)Ljava/util/List;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method private static k(Landroid/util/Rational;Landroid/util/Size;)Landroid/graphics/Rect;
    .locals 4
    .param p0    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/util/Size;->getWidth()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    .line 8
    move-result v1

    .line 9
    invoke-static {p1}, Landroidx/camera/core/streamsharing/b;->M(Landroid/util/Size;)Landroid/util/Rational;

    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p0}, Landroid/util/Rational;->floatValue()F

    .line 16
    move-result v2

    .line 17
    invoke-virtual {p1}, Landroid/util/Rational;->floatValue()F

    .line 20
    move-result v3

    .line 21
    cmpl-float v2, v2, v3

    .line 23
    const/4 v3, 0x0

    .line 24
    if-nez v2, :cond_0

    .line 26
    new-instance p0, Landroid/graphics/RectF;

    .line 28
    int-to-float p1, v0

    .line 29
    int-to-float v0, v1

    .line 30
    invoke-direct {p0, v3, v3, p1, v0}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    invoke-virtual {p0}, Landroid/util/Rational;->floatValue()F

    .line 37
    move-result v2

    .line 38
    invoke-virtual {p1}, Landroid/util/Rational;->floatValue()F

    .line 41
    move-result p1

    .line 42
    cmpl-float p1, v2, p1

    .line 44
    const/high16 v2, 0x40000000    # 2.0f

    .line 46
    if-lez p1, :cond_1

    .line 48
    int-to-float p1, v0

    .line 49
    invoke-virtual {p0}, Landroid/util/Rational;->floatValue()F

    .line 52
    move-result p0

    .line 53
    div-float p0, p1, p0

    .line 55
    int-to-float v0, v1

    .line 56
    sub-float/2addr v0, p0

    .line 57
    div-float/2addr v0, v2

    .line 58
    new-instance v1, Landroid/graphics/RectF;

    .line 60
    add-float/2addr p0, v0

    .line 61
    invoke-direct {v1, v3, v0, p1, p0}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 64
    :goto_0
    move-object p0, v1

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    int-to-float p1, v1

    .line 67
    invoke-virtual {p0}, Landroid/util/Rational;->floatValue()F

    .line 70
    move-result p0

    .line 71
    mul-float/2addr p0, p1

    .line 72
    int-to-float v0, v0

    .line 73
    sub-float/2addr v0, p0

    .line 74
    div-float/2addr v0, v2

    .line 75
    new-instance v1, Landroid/graphics/RectF;

    .line 77
    add-float/2addr p0, v0

    .line 78
    invoke-direct {v1, v0, v3, p0, p1}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 81
    goto :goto_0

    .line 82
    :goto_1
    new-instance p1, Landroid/graphics/Rect;

    .line 84
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 87
    invoke-virtual {p0, p1}, Landroid/graphics/RectF;->round(Landroid/graphics/Rect;)V

    .line 90
    return-object p1
.end method

.method private l()Ljava/util/Set;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/camera/core/streamsharing/b;->d:Ljava/util/Set;

    .line 8
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_0

    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Landroidx/camera/core/impl/s3;

    .line 24
    invoke-direct {p0, v2}, Landroidx/camera/core/streamsharing/b;->v(Landroidx/camera/core/impl/s3;)Ljava/util/List;

    .line 27
    move-result-object v2

    .line 28
    invoke-interface {v0, v2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-object v0
.end method

.method static m(Landroid/util/Size;Landroid/util/Size;)Landroid/graphics/Rect;
    .locals 0
    .param p0    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/camera/core/streamsharing/b;->M(Landroid/util/Size;)Landroid/util/Rational;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1, p0}, Landroidx/camera/core/streamsharing/b;->k(Landroid/util/Rational;Landroid/util/Size;)Landroid/graphics/Rect;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static n(Landroid/util/Rational;)Landroid/util/Rational;
    .locals 3
    .param p0    # Landroid/util/Rational;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/core/impl/utils/b;->a:Landroid/util/Rational;

    .line 3
    invoke-virtual {p0, v0}, Landroid/util/Rational;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    sget-object p0, Landroidx/camera/core/impl/utils/b;->c:Landroid/util/Rational;

    .line 11
    return-object p0

    .line 12
    :cond_0
    sget-object v1, Landroidx/camera/core/impl/utils/b;->c:Landroid/util/Rational;

    .line 14
    invoke-virtual {p0, v1}, Landroid/util/Rational;->equals(Ljava/lang/Object;)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    return-object v0

    .line 21
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    .line 25
    const-string v2, "Invalid sensor aspect-ratio: "

    .line 27
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    move-result-object p0

    .line 37
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 40
    throw v0
.end method

.method static p(Ljava/util/Collection;Ljava/util/List;)Ljava/util/List;
    .locals 3
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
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
            "Ljava/util/Collection<",
            "Landroid/util/Size;",
            ">;",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_4

    .line 7
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-static {p1}, Landroidx/camera/core/streamsharing/b;->E(Ljava/util/List;)Ljava/util/List;

    .line 17
    move-result-object p1

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 26
    move-result-object p1

    .line 27
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 33
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Landroid/util/Size;

    .line 39
    invoke-static {p0, v1}, Landroidx/camera/core/streamsharing/b;->z(Ljava/util/Collection;Landroid/util/Size;)Z

    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_1

    .line 45
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 52
    move-result p0

    .line 53
    if-nez p0, :cond_3

    .line 55
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 58
    move-result p0

    .line 59
    add-int/lit8 p0, p0, -0x1

    .line 61
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 64
    :cond_3
    return-object v0

    .line 65
    :cond_4
    :goto_1
    new-instance p0, Ljava/util/ArrayList;

    .line 67
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 70
    return-object p0
.end method

.method private t(Landroid/graphics/Rect;Landroidx/camera/core/impl/s3;Z)Landroid/util/Pair;
    .locals 0
    .param p1    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/s3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/graphics/Rect;",
            "Landroidx/camera/core/impl/s3<",
            "*>;Z)",
            "Landroid/util/Pair<",
            "Landroid/graphics/Rect;",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    invoke-static {p1}, Landroidx/camera/core/impl/utils/y;->p(Landroid/graphics/Rect;)Landroid/util/Size;

    .line 6
    move-result-object p3

    .line 7
    invoke-virtual {p0, p3, p2}, Landroidx/camera/core/streamsharing/b;->r(Landroid/util/Size;Landroidx/camera/core/impl/s3;)Landroid/util/Size;

    .line 10
    move-result-object p2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p1}, Landroidx/camera/core/impl/utils/y;->p(Landroid/graphics/Rect;)Landroid/util/Size;

    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1, p2}, Landroidx/camera/core/streamsharing/b;->q(Landroid/util/Size;Landroidx/camera/core/impl/s3;)Landroid/util/Size;

    .line 19
    move-result-object p2

    .line 20
    invoke-static {p1, p2}, Landroidx/camera/core/streamsharing/b;->m(Landroid/util/Size;Landroid/util/Size;)Landroid/graphics/Rect;

    .line 23
    move-result-object p1

    .line 24
    :goto_0
    new-instance p3, Landroid/util/Pair;

    .line 26
    invoke-direct {p3, p1, p2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 29
    return-object p3
.end method

.method private static u(Landroid/util/Size;)Landroid/util/Rational;
    .locals 3
    .param p0    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/camera/core/streamsharing/b;->h(Landroid/util/Size;)Landroid/util/Rational;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    const-string v2, "The closer aspect ratio to the sensor size ("

    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 15
    const-string p0, ") is "

    .line 17
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string p0, "."

    .line 25
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object p0

    .line 32
    const-string v1, "ResolutionsMerger"

    .line 34
    invoke-static {v1, p0}, Landroidx/camera/core/j2;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    return-object v0
.end method

.method private v(Landroidx/camera/core/impl/s3;)Ljava/util/List;
    .locals 3
    .param p1    # Landroidx/camera/core/impl/s3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/s3<",
            "*>;)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/streamsharing/b;->d:Ljava/util/Set;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/camera/core/streamsharing/b;->g:Ljava/util/Map;

    .line 11
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/camera/core/streamsharing/b;->g:Ljava/util/Map;

    .line 19
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Ljava/util/List;

    .line 25
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    check-cast p1, Ljava/util/List;

    .line 30
    return-object p1

    .line 31
    :cond_0
    iget-object v0, p0, Landroidx/camera/core/streamsharing/b;->e:Landroidx/camera/core/internal/k;

    .line 33
    invoke-virtual {v0, p1}, Landroidx/camera/core/internal/k;->m(Landroidx/camera/core/impl/s3;)Ljava/util/List;

    .line 36
    move-result-object v0

    .line 37
    invoke-static {v0}, Landroidx/camera/core/streamsharing/b;->e(Ljava/util/List;)Ljava/util/List;

    .line 40
    move-result-object v0

    .line 41
    iget-object v1, p0, Landroidx/camera/core/streamsharing/b;->g:Ljava/util/Map;

    .line 43
    invoke-interface {v1, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    return-object v0

    .line 47
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 49
    new-instance v1, Ljava/lang/StringBuilder;

    .line 51
    const-string v2, "Invalid child config: "

    .line 53
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    move-result-object p1

    .line 63
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    throw v0
.end method

.method private static w(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .param p0    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "[",
            "Landroid/util/Size;",
            ">;>;)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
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
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/util/Pair;

    .line 17
    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 19
    check-cast v1, Ljava/lang/Integer;

    .line 21
    const/16 v2, 0x22

    .line 23
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_0

    .line 33
    iget-object p0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 35
    check-cast p0, [Landroid/util/Size;

    .line 37
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_1
    new-instance p0, Ljava/util/ArrayList;

    .line 44
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 47
    return-object p0
.end method

.method private x(Ljava/util/List;)Ljava/util/Map;
    .locals 7
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;)",
            "Ljava/util/Map<",
            "Landroid/util/Rational;",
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
    sget-object v1, Landroidx/camera/core/impl/utils/b;->a:Landroid/util/Rational;

    .line 8
    new-instance v2, Ljava/util/ArrayList;

    .line 10
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    sget-object v2, Landroidx/camera/core/impl/utils/b;->c:Landroid/util/Rational;

    .line 18
    new-instance v3, Ljava/util/ArrayList;

    .line 20
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 23
    invoke-virtual {v0, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    new-instance v3, Ljava/util/ArrayList;

    .line 28
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 31
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 34
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    move-result-object p1

    .line 41
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_4

    .line 47
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Landroid/util/Size;

    .line 53
    invoke-virtual {v1}, Landroid/util/Size;->getHeight()I

    .line 56
    move-result v2

    .line 57
    if-gtz v2, :cond_0

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 63
    move-result v2

    .line 64
    const/4 v4, 0x0

    .line 65
    :cond_1
    if-ge v4, v2, :cond_2

    .line 67
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 70
    move-result-object v5

    .line 71
    add-int/lit8 v4, v4, 0x1

    .line 73
    check-cast v5, Landroid/util/Rational;

    .line 75
    sget-object v6, Landroidx/camera/core/internal/utils/c;->c:Landroid/util/Size;

    .line 77
    invoke-static {v1, v5, v6}, Landroidx/camera/core/impl/utils/b;->b(Landroid/util/Size;Landroid/util/Rational;Landroid/util/Size;)Z

    .line 80
    move-result v6

    .line 81
    if-eqz v6, :cond_1

    .line 83
    invoke-virtual {v0, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    move-result-object v2

    .line 87
    check-cast v2, Ljava/util/List;

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    const/4 v2, 0x0

    .line 91
    :goto_1
    if-nez v2, :cond_3

    .line 93
    new-instance v2, Ljava/util/ArrayList;

    .line 95
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 98
    invoke-static {v1}, Landroidx/camera/core/streamsharing/b;->M(Landroid/util/Size;)Landroid/util/Rational;

    .line 101
    move-result-object v4

    .line 102
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 105
    invoke-virtual {v0, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    :cond_3
    check-cast v2, Ljava/util/List;

    .line 110
    invoke-interface {v2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 113
    goto :goto_0

    .line 114
    :cond_4
    return-object v0
.end method

.method static y(Landroid/util/Size;Landroid/util/Size;)Z
    .locals 2
    .param p0    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/util/Size;->getHeight()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/util/Size;->getHeight()I

    .line 8
    move-result v1

    .line 9
    if-gt v0, v1, :cond_1

    .line 11
    invoke-virtual {p0}, Landroid/util/Size;->getWidth()I

    .line 14
    move-result p0

    .line 15
    invoke-virtual {p1}, Landroid/util/Size;->getWidth()I

    .line 18
    move-result p1

    .line 19
    if-le p0, p1, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method

.method private static z(Ljava/util/Collection;Landroid/util/Size;)Z
    .locals 1
    .param p0    # Ljava/util/Collection;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Landroid/util/Size;",
            ">;",
            "Landroid/util/Size;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object p0

    .line 5
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/util/Size;

    .line 17
    invoke-static {v0, p1}, Landroidx/camera/core/streamsharing/b;->y(Landroid/util/Size;Landroid/util/Size;)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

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


# virtual methods
.method o(Landroidx/camera/core/impl/g2;)Ljava/util/List;
    .locals 3
    .param p1    # Landroidx/camera/core/impl/g2;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/g2;",
            ")",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/camera/core/streamsharing/b;->j()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0}, Landroidx/camera/core/streamsharing/b;->J()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 13
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 16
    invoke-direct {p0}, Landroidx/camera/core/streamsharing/b;->i()Ljava/util/List;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 23
    move-object v0, v1

    .line 24
    :cond_0
    sget-object v1, Landroidx/camera/core/impl/u1;->u:Landroidx/camera/core/impl/w0$a;

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-interface {p1, v1, v2}, Landroidx/camera/core/impl/w0;->f(Landroidx/camera/core/impl/w0$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Ljava/util/List;

    .line 33
    if-eqz p1, :cond_1

    .line 35
    invoke-static {p1}, Landroidx/camera/core/streamsharing/b;->w(Ljava/util/List;)Ljava/util/List;

    .line 38
    move-result-object v0

    .line 39
    :cond_1
    invoke-direct {p0, v0}, Landroidx/camera/core/streamsharing/b;->H(Ljava/util/List;)Ljava/util/List;

    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method q(Landroid/util/Size;Landroidx/camera/core/impl/s3;)Landroid/util/Size;
    .locals 3
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/s3;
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
            "Landroid/util/Size;",
            "Landroidx/camera/core/impl/s3<",
            "*>;)",
            "Landroid/util/Size;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/camera/core/streamsharing/b;->v(Landroidx/camera/core/impl/s3;)Ljava/util/List;

    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object v0

    .line 9
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_2

    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroid/util/Size;

    .line 21
    invoke-direct {p0, p1, v1}, Landroidx/camera/core/streamsharing/b;->C(Landroid/util/Size;Landroid/util/Size;)Z

    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static {v1, p1}, Landroidx/camera/core/streamsharing/b;->y(Landroid/util/Size;Landroid/util/Size;)Z

    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_0

    .line 34
    return-object v1

    .line 35
    :cond_2
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    move-result-object p2

    .line 39
    :cond_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_4

    .line 45
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/util/Size;

    .line 51
    invoke-static {v0, p1}, Landroidx/camera/core/streamsharing/b;->y(Landroid/util/Size;Landroid/util/Size;)Z

    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_3

    .line 57
    return-object v0

    .line 58
    :cond_4
    return-object p1
.end method

.method r(Landroid/util/Size;Landroidx/camera/core/impl/s3;)Landroid/util/Size;
    .locals 2
    .param p1    # Landroid/util/Size;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroidx/camera/core/impl/s3;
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
            "Landroid/util/Size;",
            "Landroidx/camera/core/impl/s3<",
            "*>;)",
            "Landroid/util/Size;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/camera/core/streamsharing/b;->v(Landroidx/camera/core/impl/s3;)Ljava/util/List;

    .line 4
    move-result-object p2

    .line 5
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object p2

    .line 9
    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/util/Size;

    .line 21
    invoke-static {v0, p1}, Landroidx/camera/core/streamsharing/b;->m(Landroid/util/Size;Landroid/util/Size;)Landroid/graphics/Rect;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Landroidx/camera/core/impl/utils/y;->p(Landroid/graphics/Rect;)Landroid/util/Size;

    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0, p1}, Landroidx/camera/core/streamsharing/b;->y(Landroid/util/Size;Landroid/util/Size;)Z

    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_0

    .line 35
    return-object v0

    .line 36
    :cond_1
    return-object p1
.end method

.method s(Landroidx/camera/core/impl/s3;Landroid/graphics/Rect;IZ)Landroid/util/Pair;
    .locals 0
    .param p1    # Landroidx/camera/core/impl/s3;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/s3<",
            "*>;",
            "Landroid/graphics/Rect;",
            "IZ)",
            "Landroid/util/Pair<",
            "Landroid/graphics/Rect;",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p3}, Landroidx/camera/core/impl/utils/y;->j(I)Z

    .line 4
    move-result p3

    .line 5
    if-eqz p3, :cond_0

    .line 7
    invoke-static {p2}, Landroidx/camera/core/streamsharing/b;->F(Landroid/graphics/Rect;)Landroid/graphics/Rect;

    .line 10
    move-result-object p2

    .line 11
    const/4 p3, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p3, 0x0

    .line 14
    :goto_0
    invoke-direct {p0, p2, p1, p4}, Landroidx/camera/core/streamsharing/b;->t(Landroid/graphics/Rect;Landroidx/camera/core/impl/s3;Z)Landroid/util/Pair;

    .line 17
    move-result-object p1

    .line 18
    iget-object p2, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 20
    check-cast p2, Landroid/graphics/Rect;

    .line 22
    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 24
    check-cast p1, Landroid/util/Size;

    .line 26
    if-eqz p3, :cond_1

    .line 28
    invoke-static {p1}, Landroidx/camera/core/impl/utils/y;->s(Landroid/util/Size;)Landroid/util/Size;

    .line 31
    move-result-object p1

    .line 32
    invoke-static {p2}, Landroidx/camera/core/streamsharing/b;->F(Landroid/graphics/Rect;)Landroid/graphics/Rect;

    .line 35
    move-result-object p2

    .line 36
    :cond_1
    new-instance p3, Landroid/util/Pair;

    .line 38
    invoke-direct {p3, p2, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 41
    return-object p3
.end method
