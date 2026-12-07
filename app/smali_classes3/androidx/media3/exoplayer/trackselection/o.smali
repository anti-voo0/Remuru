.class public Landroidx/media3/exoplayer/trackselection/o;
.super Landroidx/media3/exoplayer/trackselection/y;
.source "DefaultTrackSelector.java"

# interfaces
.implements Landroidx/media3/exoplayer/i5$f;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/trackselection/o$e;,
        Landroidx/media3/exoplayer/trackselection/o$f;,
        Landroidx/media3/exoplayer/trackselection/o$i;,
        Landroidx/media3/exoplayer/trackselection/o$d;,
        Landroidx/media3/exoplayer/trackselection/o$g;,
        Landroidx/media3/exoplayer/trackselection/o$c;,
        Landroidx/media3/exoplayer/trackselection/o$h;,
        Landroidx/media3/exoplayer/trackselection/o$b;,
        Landroidx/media3/exoplayer/trackselection/o$j;
    }
.end annotation


# static fields
.field private static final l:Ljava/lang/String;

.field private static final m:Ljava/lang/String;

.field protected static final n:I = 0x0

.field protected static final o:I = 0x1

.field protected static final p:I = 0x2

.field private static final q:F = 0.98f

.field private static final r:Lcom/google/common/collect/z8;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/z8<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final d:Ljava/lang/Object;

.field public final e:Landroid/content/Context;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final f:Landroidx/media3/exoplayer/trackselection/v$b;

.field private g:Landroidx/media3/exoplayer/trackselection/o$e;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation
.end field

.field private h:Ljava/lang/Thread;
    .annotation build Landroidx/annotation/b0;
        value = "lock"
    .end annotation

    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private i:Landroidx/media3/exoplayer/util/n;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private j:Landroidx/media3/common/h;

.field private k:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "DefaultTrackSelector"

    sput-object v0, Landroidx/media3/exoplayer/trackselection/o;->l:Ljava/lang/String;

    const-string v0, "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument."

    sput-object v0, Landroidx/media3/exoplayer/trackselection/o;->m:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/media3/exoplayer/trackselection/d;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {v0}, Lcom/google/common/collect/z8;->v(Ljava/util/Comparator;)Lcom/google/common/collect/z8;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Landroidx/media3/exoplayer/trackselection/o;->r:Lcom/google/common/collect/z8;

    .line 12
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    .line 11
    new-instance v0, Landroidx/media3/exoplayer/trackselection/a$b;

    invoke-direct {v0}, Landroidx/media3/exoplayer/trackselection/a$b;-><init>()V

    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/trackselection/o;-><init>(Landroid/content/Context;Landroidx/media3/exoplayer/trackselection/v$b;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/common/t4;)V
    .locals 1

    .prologue
    .line 14
    new-instance v0, Landroidx/media3/exoplayer/trackselection/a$b;

    invoke-direct {v0}, Landroidx/media3/exoplayer/trackselection/a$b;-><init>()V

    .line 15
    invoke-direct {p0, p2, v0, p1}, Landroidx/media3/exoplayer/trackselection/o;-><init>(Landroidx/media3/common/t4;Landroidx/media3/exoplayer/trackselection/v$b;Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/common/t4;Landroidx/media3/exoplayer/trackselection/v$b;)V
    .locals 0

    .prologue
    .line 17
    invoke-direct {p0, p2, p3, p1}, Landroidx/media3/exoplayer/trackselection/o;-><init>(Landroidx/media3/common/t4;Landroidx/media3/exoplayer/trackselection/v$b;Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/media3/exoplayer/trackselection/v$b;)V
    .locals 1

    .prologue
    .line 12
    sget-object v0, Landroidx/media3/exoplayer/trackselection/o$e;->P0:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 13
    invoke-direct {p0, v0, p2, p1}, Landroidx/media3/exoplayer/trackselection/o;-><init>(Landroidx/media3/common/t4;Landroidx/media3/exoplayer/trackselection/v$b;Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/t4;Landroidx/media3/exoplayer/trackselection/v$b;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 16
    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/exoplayer/trackselection/o;-><init>(Landroidx/media3/common/t4;Landroidx/media3/exoplayer/trackselection/v$b;Landroid/content/Context;)V

    return-void
.end method

.method private constructor <init>(Landroidx/media3/common/t4;Landroidx/media3/exoplayer/trackselection/v$b;Landroid/content/Context;)V
    .locals 1
    .param p3    # Landroid/content/Context;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/trackselection/e0;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->d:Ljava/lang/Object;

    if-eqz p3, :cond_0

    .line 3
    invoke-virtual {p3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->e:Landroid/content/Context;

    .line 4
    iput-object p2, p0, Landroidx/media3/exoplayer/trackselection/o;->f:Landroidx/media3/exoplayer/trackselection/v$b;

    .line 5
    instance-of p2, p1, Landroidx/media3/exoplayer/trackselection/o$e;

    if-eqz p2, :cond_1

    .line 6
    check-cast p1, Landroidx/media3/exoplayer/trackselection/o$e;

    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/o;->g:Landroidx/media3/exoplayer/trackselection/o$e;

    goto :goto_1

    .line 7
    :cond_1
    sget-object p2, Landroidx/media3/exoplayer/trackselection/o$e;->P0:Landroidx/media3/exoplayer/trackselection/o$e;

    invoke-virtual {p2}, Landroidx/media3/exoplayer/trackselection/o$e;->V()Landroidx/media3/exoplayer/trackselection/o$e$a;

    move-result-object p2

    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->m1(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    invoke-virtual {p2}, Landroidx/media3/exoplayer/trackselection/o$e$a;->a1()Landroidx/media3/exoplayer/trackselection/o$e;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/o;->g:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 8
    :goto_1
    sget-object p1, Landroidx/media3/common/h;->i:Landroidx/media3/common/h;

    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/o;->j:Landroidx/media3/common/h;

    .line 9
    iget-object p1, p0, Landroidx/media3/exoplayer/trackselection/o;->g:Landroidx/media3/exoplayer/trackselection/o$e;

    iget-boolean p1, p1, Landroidx/media3/exoplayer/trackselection/o$e;->I0:Z

    if-eqz p1, :cond_2

    if-nez p3, :cond_2

    .line 10
    const-string p1, "DefaultTrackSelector"

    const-string p2, "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument."

    invoke-static {p1, p2}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    return-void
.end method

.method static synthetic A(II)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/trackselection/o;->R(II)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic B(Landroidx/media3/common/m0;Lcom/google/common/collect/k6;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/trackselection/o;->M(Landroidx/media3/common/m0;Lcom/google/common/collect/k6;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic C(Ljava/lang/String;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/trackselection/o;->T(Ljava/lang/String;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic D()Lcom/google/common/collect/z8;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/media3/exoplayer/trackselection/o;->r:Lcom/google/common/collect/z8;

    .line 3
    return-object v0
.end method

.method static synthetic E(Landroidx/media3/common/m0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/exoplayer/trackselection/o;->W(Landroidx/media3/common/m0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic F(Landroidx/media3/exoplayer/trackselection/o$e;ILandroidx/media3/common/m0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/media3/exoplayer/trackselection/o;->d0(Landroidx/media3/exoplayer/trackselection/o$e;ILandroidx/media3/common/m0;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static G(Landroidx/media3/exoplayer/trackselection/y$a;Landroidx/media3/exoplayer/trackselection/o$e;[Landroidx/media3/exoplayer/trackselection/v$a;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/y$a;->d()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    if-ge v1, v0, :cond_2

    .line 8
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/trackselection/y$a;->h(I)Landroidx/media3/exoplayer/source/f2;

    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1, v1, v2}, Landroidx/media3/exoplayer/trackselection/o$e;->b0(ILandroidx/media3/exoplayer/source/f2;)Z

    .line 15
    move-result v3

    .line 16
    if-nez v3, :cond_0

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    invoke-virtual {p1, v1, v2}, Landroidx/media3/exoplayer/trackselection/o$e;->a0(ILandroidx/media3/exoplayer/source/f2;)Landroidx/media3/exoplayer/trackselection/o$g;

    .line 22
    move-result-object v3

    .line 23
    if-eqz v3, :cond_1

    .line 25
    iget-object v4, v3, Landroidx/media3/exoplayer/trackselection/o$g;->b:[I

    .line 27
    array-length v4, v4

    .line 28
    if-eqz v4, :cond_1

    .line 30
    new-instance v4, Landroidx/media3/exoplayer/trackselection/v$a;

    .line 32
    iget v5, v3, Landroidx/media3/exoplayer/trackselection/o$g;->a:I

    .line 34
    invoke-virtual {v2, v5}, Landroidx/media3/exoplayer/source/f2;->c(I)Landroidx/media3/common/q4;

    .line 37
    move-result-object v2

    .line 38
    iget-object v5, v3, Landroidx/media3/exoplayer/trackselection/o$g;->b:[I

    .line 40
    iget v3, v3, Landroidx/media3/exoplayer/trackselection/o$g;->d:I

    .line 42
    invoke-direct {v4, v2, v5, v3}, Landroidx/media3/exoplayer/trackselection/v$a;-><init>(Landroidx/media3/common/q4;[II)V

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    const/4 v4, 0x0

    .line 47
    :goto_1
    aput-object v4, p2, v1

    .line 49
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    return-void
.end method

.method private static H(Landroidx/media3/exoplayer/trackselection/y$a;Landroidx/media3/exoplayer/trackselection/o$e;[Landroidx/media3/exoplayer/trackselection/v$a;)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/y$a;->d()I

    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_2

    .line 8
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/trackselection/y$a;->g(I)I

    .line 11
    move-result v1

    .line 12
    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/trackselection/o$e;->Z(I)Z

    .line 15
    move-result v2

    .line 16
    if-nez v2, :cond_0

    .line 18
    iget-object v2, p1, Landroidx/media3/common/t4;->I:Lcom/google/common/collect/y6;

    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v2, v1}, Lcom/google/common/collect/g6;->contains(Ljava/lang/Object;)Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    aput-object v1, p2, v0

    .line 33
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    return-void
.end method

.method private static I(Landroidx/media3/exoplayer/trackselection/y$a;Landroidx/media3/common/t4;[Landroidx/media3/exoplayer/trackselection/v$a;)V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/y$a;->d()I

    .line 4
    move-result v0

    .line 5
    new-instance v1, Ljava/util/HashMap;

    .line 7
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    :goto_0
    if-ge v3, v0, :cond_0

    .line 14
    invoke-virtual {p0, v3}, Landroidx/media3/exoplayer/trackselection/y$a;->h(I)Landroidx/media3/exoplayer/source/f2;

    .line 17
    move-result-object v4

    .line 18
    invoke-static {v4, p1, v1}, Landroidx/media3/exoplayer/trackselection/o;->K(Landroidx/media3/exoplayer/source/f2;Landroidx/media3/common/t4;Ljava/util/Map;)V

    .line 21
    add-int/lit8 v3, v3, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/y$a;->k()Landroidx/media3/exoplayer/source/f2;

    .line 27
    move-result-object v3

    .line 28
    invoke-static {v3, p1, v1}, Landroidx/media3/exoplayer/trackselection/o;->K(Landroidx/media3/exoplayer/source/f2;Landroidx/media3/common/t4;Ljava/util/Map;)V

    .line 31
    move p1, v2

    .line 32
    :goto_1
    if-ge p1, v0, :cond_3

    .line 34
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/trackselection/y$a;->g(I)I

    .line 37
    move-result v3

    .line 38
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    move-result-object v3

    .line 42
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Landroidx/media3/common/r4;

    .line 48
    if-nez v3, :cond_1

    .line 50
    goto :goto_3

    .line 51
    :cond_1
    iget-object v4, v3, Landroidx/media3/common/r4;->b:Lcom/google/common/collect/k6;

    .line 53
    invoke-virtual {v4}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 56
    move-result v4

    .line 57
    if-nez v4, :cond_2

    .line 59
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/trackselection/y$a;->h(I)Landroidx/media3/exoplayer/source/f2;

    .line 62
    move-result-object v4

    .line 63
    iget-object v5, v3, Landroidx/media3/common/r4;->a:Landroidx/media3/common/q4;

    .line 65
    invoke-virtual {v4, v5}, Landroidx/media3/exoplayer/source/f2;->e(Landroidx/media3/common/q4;)I

    .line 68
    move-result v4

    .line 69
    const/4 v5, -0x1

    .line 70
    if-eq v4, v5, :cond_2

    .line 72
    new-instance v4, Landroidx/media3/exoplayer/trackselection/v$a;

    .line 74
    iget-object v5, v3, Landroidx/media3/common/r4;->a:Landroidx/media3/common/q4;

    .line 76
    iget-object v3, v3, Landroidx/media3/common/r4;->b:Lcom/google/common/collect/k6;

    .line 78
    invoke-static {v3}, Lcom/google/common/primitives/l;->E(Ljava/util/Collection;)[I

    .line 81
    move-result-object v3

    .line 82
    invoke-direct {v4, v5, v3, v2}, Landroidx/media3/exoplayer/trackselection/v$a;-><init>(Landroidx/media3/common/q4;[II)V

    .line 85
    goto :goto_2

    .line 86
    :cond_2
    const/4 v4, 0x0

    .line 87
    :goto_2
    aput-object v4, p2, p1

    .line 89
    :goto_3
    add-int/lit8 p1, p1, 0x1

    .line 91
    goto :goto_1

    .line 92
    :cond_3
    return-void
.end method

.method private static K(Landroidx/media3/exoplayer/source/f2;Landroidx/media3/common/t4;Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/source/f2;",
            "Landroidx/media3/common/t4;",
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Landroidx/media3/common/r4;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Landroidx/media3/exoplayer/source/f2;->a:I

    .line 4
    if-ge v0, v1, :cond_3

    .line 6
    invoke-virtual {p0, v0}, Landroidx/media3/exoplayer/source/f2;->c(I)Landroidx/media3/common/q4;

    .line 9
    move-result-object v1

    .line 10
    iget-object v2, p1, Landroidx/media3/common/t4;->H:Lcom/google/common/collect/m6;

    .line 12
    invoke-virtual {v2, v1}, Lcom/google/common/collect/m6;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroidx/media3/common/r4;

    .line 18
    if-nez v1, :cond_0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    iget-object v2, v1, Landroidx/media3/common/r4;->a:Landroidx/media3/common/q4;

    .line 23
    iget v2, v2, Landroidx/media3/common/q4;->c:I

    .line 25
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    move-result-object v2

    .line 29
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    move-result-object v2

    .line 33
    check-cast v2, Landroidx/media3/common/r4;

    .line 35
    if-eqz v2, :cond_1

    .line 37
    iget-object v2, v2, Landroidx/media3/common/r4;->b:Lcom/google/common/collect/k6;

    .line 39
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_2

    .line 45
    iget-object v2, v1, Landroidx/media3/common/r4;->b:Lcom/google/common/collect/k6;

    .line 47
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_2

    .line 53
    :cond_1
    iget-object v2, v1, Landroidx/media3/common/r4;->a:Landroidx/media3/common/q4;

    .line 55
    iget v2, v2, Landroidx/media3/common/q4;->c:I

    .line 57
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    move-result-object v2

    .line 61
    invoke-interface {p2, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    :cond_2
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    return-void
.end method

.method private static L([Landroidx/media3/exoplayer/trackselection/v$a;I)Landroid/util/Pair;
    .locals 3
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Landroidx/media3/exoplayer/trackselection/v$a;",
            "I)",
            "Landroid/util/Pair<",
            "Landroidx/media3/exoplayer/trackselection/v$a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p0

    .line 3
    if-ge v0, v1, :cond_1

    .line 5
    aget-object v1, p0, v0

    .line 7
    if-eqz v1, :cond_0

    .line 9
    iget-object v2, v1, Landroidx/media3/exoplayer/trackselection/v$a;->a:Landroidx/media3/common/q4;

    .line 11
    iget v2, v2, Landroidx/media3/common/q4;->c:I

    .line 13
    if-ne v2, p1, :cond_0

    .line 15
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    move-result-object p0

    .line 19
    invoke-static {v1, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method private static M(Landroidx/media3/common/m0;Lcom/google/common/collect/k6;)I
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/m0;",
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/String;",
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
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->size()I

    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_2

    .line 9
    move v2, v0

    .line 10
    :goto_1
    iget-object v3, p0, Landroidx/media3/common/m0;->c:Ljava/util/List;

    .line 12
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 15
    move-result v3

    .line 16
    if-ge v2, v3, :cond_1

    .line 18
    iget-object v3, p0, Landroidx/media3/common/m0;->c:Ljava/util/List;

    .line 20
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Landroidx/media3/common/y0;

    .line 26
    iget-object v3, v3, Landroidx/media3/common/y0;->b:Ljava/lang/String;

    .line 28
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v4

    .line 32
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    move-result v3

    .line 36
    if-eqz v3, :cond_0

    .line 38
    return v1

    .line 39
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_2
    const p0, 0x7fffffff

    .line 48
    return p0
.end method

.method protected static N(Landroidx/media3/common/m0;Ljava/lang/String;Z)I
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 p0, 0x4

    .line 16
    return p0

    .line 17
    :cond_0
    invoke-static {p1}, Landroidx/media3/exoplayer/trackselection/o;->c0(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object p1

    .line 21
    iget-object p0, p0, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    .line 23
    invoke-static {p0}, Landroidx/media3/exoplayer/trackselection/o;->c0(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    const/4 v0, 0x0

    .line 28
    if-eqz p0, :cond_5

    .line 30
    if-nez p1, :cond_1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 36
    move-result p2

    .line 37
    if-nez p2, :cond_4

    .line 39
    invoke-virtual {p1, p0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_2

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const-string p2, "-"

    .line 48
    invoke-static {p0, p2}, Landroidx/media3/common/util/r1;->A2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 51
    move-result-object p0

    .line 52
    aget-object p0, p0, v0

    .line 54
    const/4 v1, 0x2

    .line 55
    invoke-virtual {p1, p2, v1}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    .line 58
    move-result-object p1

    .line 59
    aget-object p1, p1, v0

    .line 61
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    move-result p0

    .line 65
    if-eqz p0, :cond_3

    .line 67
    return v1

    .line 68
    :cond_3
    return v0

    .line 69
    :cond_4
    :goto_0
    const/4 p0, 0x3

    .line 70
    return p0

    .line 71
    :cond_5
    :goto_1
    if-eqz p2, :cond_6

    .line 73
    if-nez p0, :cond_6

    .line 75
    const/4 p0, 0x1

    .line 76
    return p0

    .line 77
    :cond_6
    return v0
.end method

.method private static O(Landroidx/media3/common/q4;IIZ)I
    .locals 8

    .prologue
    .line 1
    const v0, 0x7fffffff

    .line 4
    if-eq p1, v0, :cond_2

    .line 6
    if-ne p2, v0, :cond_0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const/4 v1, 0x0

    .line 10
    :goto_0
    iget v2, p0, Landroidx/media3/common/q4;->a:I

    .line 12
    if-ge v1, v2, :cond_2

    .line 14
    invoke-virtual {p0, v1}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 17
    move-result-object v2

    .line 18
    iget v3, v2, Landroidx/media3/common/m0;->w:I

    .line 20
    if-lez v3, :cond_1

    .line 22
    iget v4, v2, Landroidx/media3/common/m0;->x:I

    .line 24
    if-lez v4, :cond_1

    .line 26
    invoke-static {p3, p1, p2, v3, v4}, Landroidx/media3/exoplayer/trackselection/d0;->d(ZIIII)Landroid/graphics/Point;

    .line 29
    move-result-object v3

    .line 30
    iget v4, v2, Landroidx/media3/common/m0;->w:I

    .line 32
    iget v2, v2, Landroidx/media3/common/m0;->x:I

    .line 34
    mul-int v5, v4, v2

    .line 36
    iget v6, v3, Landroid/graphics/Point;->x:I

    .line 38
    int-to-float v6, v6

    .line 39
    const v7, 0x3f7ae148    # 0.98f

    .line 42
    mul-float/2addr v6, v7

    .line 43
    float-to-int v6, v6

    .line 44
    if-lt v4, v6, :cond_1

    .line 46
    iget v3, v3, Landroid/graphics/Point;->y:I

    .line 48
    int-to-float v3, v3

    .line 49
    mul-float/2addr v3, v7

    .line 50
    float-to-int v3, v3

    .line 51
    if-lt v2, v3, :cond_1

    .line 53
    if-ge v5, v0, :cond_1

    .line 55
    move v0, v5

    .line 56
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    :goto_1
    return v0
.end method

.method private static Q(Landroid/content/Context;)Ljava/lang/String;
    .locals 2
    .param p0    # Landroid/content/Context;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 4
    return-object v0

    .line 5
    :cond_0
    const-string v1, "captioning"

    .line 7
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroid/view/accessibility/CaptioningManager;

    .line 13
    if-eqz p0, :cond_3

    .line 15
    invoke-virtual {p0}, Landroid/view/accessibility/CaptioningManager;->isEnabled()Z

    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-virtual {p0}, Landroid/view/accessibility/CaptioningManager;->getLocale()Ljava/util/Locale;

    .line 25
    move-result-object p0

    .line 26
    if-nez p0, :cond_2

    .line 28
    return-object v0

    .line 29
    :cond_2
    invoke-static {p0}, Landroidx/media3/common/util/r1;->D0(Ljava/util/Locale;)Ljava/lang/String;

    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_3
    :goto_0
    return-object v0
.end method

.method private static R(II)I
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    if-ne p0, p1, :cond_0

    .line 5
    const p0, 0x7fffffff

    .line 8
    return p0

    .line 9
    :cond_0
    and-int/2addr p0, p1

    .line 10
    invoke-static {p0}, Ljava/lang/Integer;->bitCount(I)I

    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method private static S([Landroidx/media3/exoplayer/trackselection/v$a;Landroidx/media3/exoplayer/trackselection/o$e;)Lcom/google/common/collect/y6;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Landroidx/media3/exoplayer/trackselection/v$a;",
            "Landroidx/media3/exoplayer/trackselection/o$e;",
            ")",
            "Lcom/google/common/collect/y6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/collect/y6;->s()Lcom/google/common/collect/y6$a;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    array-length v3, p0

    .line 8
    if-ge v2, v3, :cond_2

    .line 10
    aget-object v3, p0, v2

    .line 12
    if-eqz v3, :cond_1

    .line 14
    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/trackselection/o$e;->Z(I)Z

    .line 17
    move-result v4

    .line 18
    if-nez v4, :cond_1

    .line 20
    iget-object v4, p1, Landroidx/media3/common/t4;->I:Lcom/google/common/collect/y6;

    .line 22
    iget-object v5, v3, Landroidx/media3/exoplayer/trackselection/v$a;->a:Landroidx/media3/common/q4;

    .line 24
    iget v5, v5, Landroidx/media3/common/q4;->c:I

    .line 26
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    move-result-object v5

    .line 30
    invoke-virtual {v4, v5}, Lcom/google/common/collect/g6;->contains(Ljava/lang/Object;)Z

    .line 33
    move-result v4

    .line 34
    if-nez v4, :cond_1

    .line 36
    iget-object v4, v3, Landroidx/media3/exoplayer/trackselection/v$a;->a:Landroidx/media3/common/q4;

    .line 38
    iget-object v4, v4, Landroidx/media3/common/q4;->b:Ljava/lang/String;

    .line 40
    invoke-virtual {v0, v4}, Lcom/google/common/collect/y6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/y6$a;

    .line 43
    move v4, v1

    .line 44
    :goto_1
    iget-object v5, v3, Landroidx/media3/exoplayer/trackselection/v$a;->b:[I

    .line 46
    array-length v6, v5

    .line 47
    if-ge v4, v6, :cond_1

    .line 49
    iget-object v6, v3, Landroidx/media3/exoplayer/trackselection/v$a;->a:Landroidx/media3/common/q4;

    .line 51
    aget v5, v5, v4

    .line 53
    invoke-virtual {v6, v5}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 56
    move-result-object v5

    .line 57
    iget-object v5, v5, Landroidx/media3/common/m0;->n:Ljava/lang/String;

    .line 59
    if-eqz v5, :cond_0

    .line 61
    invoke-virtual {v0, v5}, Lcom/google/common/collect/y6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/y6$a;

    .line 64
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 69
    goto :goto_0

    .line 70
    :cond_2
    invoke-virtual {v0}, Lcom/google/common/collect/y6$a;->o()Lcom/google/common/collect/y6;

    .line 73
    move-result-object p0

    .line 74
    return-object p0
.end method

.method private static T(Ljava/lang/String;)I
    .locals 7
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x3

    .line 3
    const/4 v2, 0x2

    .line 4
    const/4 v3, 0x1

    .line 5
    const/4 v4, 0x0

    .line 6
    if-nez p0, :cond_0

    .line 8
    return v4

    .line 9
    :cond_0
    const/4 v5, -0x1

    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 13
    move-result v6

    .line 14
    sparse-switch v6, :sswitch_data_0

    .line 17
    goto :goto_0

    .line 18
    :sswitch_0
    const-string v6, "video/x-vnd.on2.vp9"

    .line 20
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result p0

    .line 24
    if-nez p0, :cond_1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move v5, v0

    .line 28
    goto :goto_0

    .line 29
    :sswitch_1
    const-string v6, "video/avc"

    .line 31
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    move-result p0

    .line 35
    if-nez p0, :cond_2

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move v5, v1

    .line 39
    goto :goto_0

    .line 40
    :sswitch_2
    const-string v6, "video/hevc"

    .line 42
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 45
    move-result p0

    .line 46
    if-nez p0, :cond_3

    .line 48
    goto :goto_0

    .line 49
    :cond_3
    move v5, v2

    .line 50
    goto :goto_0

    .line 51
    :sswitch_3
    const-string v6, "video/av01"

    .line 53
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    move-result p0

    .line 57
    if-nez p0, :cond_4

    .line 59
    goto :goto_0

    .line 60
    :cond_4
    move v5, v3

    .line 61
    goto :goto_0

    .line 62
    :sswitch_4
    const-string v6, "video/dolby-vision"

    .line 64
    invoke-virtual {p0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    move-result p0

    .line 68
    if-nez p0, :cond_5

    .line 70
    goto :goto_0

    .line 71
    :cond_5
    move v5, v4

    .line 72
    :goto_0
    packed-switch v5, :pswitch_data_0

    .line 75
    return v4

    .line 76
    :pswitch_0
    return v2

    .line 77
    :pswitch_1
    return v3

    .line 78
    :pswitch_2
    return v1

    .line 79
    :pswitch_3
    return v0

    .line 80
    :pswitch_4
    const/4 p0, 0x5

    .line 81
    return p0

    .line 14
    nop

    :sswitch_data_0
    .sparse-switch
        -0x6e5534ef -> :sswitch_4
        -0x631b55f6 -> :sswitch_3
        -0x63185e82 -> :sswitch_2
        0x4f62373a -> :sswitch_1
        0x5f50bed9 -> :sswitch_0
    .end sparse-switch

    .line 72
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private U(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/trackselection/o$e;)Z
    .locals 1

    .prologue
    .line 1
    iget-boolean p2, p2, Landroidx/media3/exoplayer/trackselection/o$e;->I0:Z

    .line 3
    if-eqz p2, :cond_3

    .line 5
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o;->k:Ljava/lang/Boolean;

    .line 7
    if-eqz p2, :cond_0

    .line 9
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_3

    .line 15
    :cond_0
    iget p2, p1, Landroidx/media3/common/m0;->H:I

    .line 17
    const/4 v0, -0x1

    .line 18
    if-eq p2, v0, :cond_3

    .line 20
    const/4 v0, 0x2

    .line 21
    if-le p2, v0, :cond_3

    .line 23
    invoke-static {p1}, Landroidx/media3/exoplayer/trackselection/o;->V(Landroidx/media3/common/m0;)Z

    .line 26
    move-result p2

    .line 27
    const/16 v0, 0x20

    .line 29
    if-eqz p2, :cond_1

    .line 31
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 33
    if-lt p2, v0, :cond_3

    .line 35
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o;->i:Landroidx/media3/exoplayer/util/n;

    .line 37
    if-eqz p2, :cond_3

    .line 39
    invoke-virtual {p2}, Landroidx/media3/exoplayer/util/n;->e()Z

    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_3

    .line 45
    :cond_1
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 47
    if-lt p2, v0, :cond_2

    .line 49
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o;->i:Landroidx/media3/exoplayer/util/n;

    .line 51
    if-eqz p2, :cond_2

    .line 53
    invoke-virtual {p2}, Landroidx/media3/exoplayer/util/n;->e()Z

    .line 56
    move-result p2

    .line 57
    if-eqz p2, :cond_2

    .line 59
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o;->i:Landroidx/media3/exoplayer/util/n;

    .line 61
    invoke-virtual {p2}, Landroidx/media3/exoplayer/util/n;->c()Z

    .line 64
    move-result p2

    .line 65
    if-eqz p2, :cond_2

    .line 67
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o;->i:Landroidx/media3/exoplayer/util/n;

    .line 69
    invoke-virtual {p2}, Landroidx/media3/exoplayer/util/n;->d()Z

    .line 72
    move-result p2

    .line 73
    if-eqz p2, :cond_2

    .line 75
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o;->i:Landroidx/media3/exoplayer/util/n;

    .line 77
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->j:Landroidx/media3/common/h;

    .line 79
    invoke-virtual {p2, v0, p1}, Landroidx/media3/exoplayer/util/n;->a(Landroidx/media3/common/h;Landroidx/media3/common/m0;)Z

    .line 82
    move-result p1

    .line 83
    if-eqz p1, :cond_2

    .line 85
    goto :goto_0

    .line 86
    :cond_2
    const/4 p1, 0x0

    .line 87
    return p1

    .line 88
    :cond_3
    :goto_0
    const/4 p1, 0x1

    .line 89
    return p1
.end method

.method private static V(Landroidx/media3/common/m0;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object p0, p0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 4
    const/4 v1, 0x0

    .line 5
    if-nez p0, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    const/4 v2, -0x1

    .line 12
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 15
    move-result v3

    .line 16
    sparse-switch v3, :sswitch_data_0

    .line 19
    goto :goto_0

    .line 20
    :sswitch_0
    const-string v3, "audio/eac3"

    .line 22
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v2, 0x3

    .line 30
    goto :goto_0

    .line 31
    :sswitch_1
    const-string v3, "audio/ac4"

    .line 33
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_2

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 v2, 0x2

    .line 41
    goto :goto_0

    .line 42
    :sswitch_2
    const-string v3, "audio/ac3"

    .line 44
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    move-result p0

    .line 48
    if-nez p0, :cond_3

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    move v2, v0

    .line 52
    goto :goto_0

    .line 53
    :sswitch_3
    const-string v3, "audio/eac3-joc"

    .line 55
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    move-result p0

    .line 59
    if-nez p0, :cond_4

    .line 61
    goto :goto_0

    .line 62
    :cond_4
    move v2, v1

    .line 63
    :goto_0
    packed-switch v2, :pswitch_data_0

    .line 66
    return v1

    .line 67
    :pswitch_0
    return v0

    .line 16
    nop

    :sswitch_data_0
    .sparse-switch
        -0x7e929daa -> :sswitch_3
        0xb269698 -> :sswitch_2
        0xb269699 -> :sswitch_1
        0x59ae0c65 -> :sswitch_0
    .end sparse-switch

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method private static W(Landroidx/media3/common/m0;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object p0, p0, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 4
    const/4 v1, 0x0

    .line 5
    if-nez p0, :cond_0

    .line 7
    return v1

    .line 8
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    const/4 v2, -0x1

    .line 12
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 15
    move-result v3

    .line 16
    sparse-switch v3, :sswitch_data_0

    .line 19
    goto :goto_0

    .line 20
    :sswitch_0
    const-string v3, "audio/iamf"

    .line 22
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 v2, 0x2

    .line 30
    goto :goto_0

    .line 31
    :sswitch_1
    const-string v3, "audio/ac4"

    .line 33
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_2

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    move v2, v0

    .line 41
    goto :goto_0

    .line 42
    :sswitch_2
    const-string v3, "audio/eac3-joc"

    .line 44
    invoke-virtual {p0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    move-result p0

    .line 48
    if-nez p0, :cond_3

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    move v2, v1

    .line 52
    :goto_0
    packed-switch v2, :pswitch_data_0

    .line 55
    return v1

    .line 56
    :pswitch_0
    return v0

    .line 16
    :sswitch_data_0
    .sparse-switch
        -0x7e929daa -> :sswitch_2
        0xb269699 -> :sswitch_1
        0x59afdf4a -> :sswitch_0
    .end sparse-switch

    .line 52
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method protected static X(IZ)Z
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/i5;->D(IZ)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static Y(Landroidx/media3/exoplayer/trackselection/o$e;Landroidx/media3/exoplayer/trackselection/y$a;[[[I[Landroidx/media3/exoplayer/k5;[Landroidx/media3/exoplayer/trackselection/v;)V
    .locals 7

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    move v3, v2

    .line 5
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/exoplayer/trackselection/y$a;->d()I

    .line 8
    move-result v4

    .line 9
    const/4 v5, 0x1

    .line 10
    if-ge v2, v4, :cond_2

    .line 12
    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/trackselection/y$a;->g(I)I

    .line 15
    move-result v4

    .line 16
    aget-object v6, p4, v2

    .line 18
    if-eq v4, v5, :cond_0

    .line 20
    if-eqz v6, :cond_0

    .line 22
    return-void

    .line 23
    :cond_0
    if-ne v4, v5, :cond_1

    .line 25
    if-eqz v6, :cond_1

    .line 27
    invoke-interface {v6}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 30
    move-result v4

    .line 31
    if-ne v4, v5, :cond_1

    .line 33
    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/trackselection/y$a;->h(I)Landroidx/media3/exoplayer/source/f2;

    .line 36
    move-result-object v4

    .line 37
    invoke-interface {v6}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 40
    move-result-object v5

    .line 41
    invoke-virtual {v4, v5}, Landroidx/media3/exoplayer/source/f2;->e(Landroidx/media3/common/q4;)I

    .line 44
    move-result v4

    .line 45
    aget-object v5, p2, v2

    .line 47
    aget-object v4, v5, v4

    .line 49
    invoke-interface {v6, v1}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 52
    move-result v5

    .line 53
    aget v4, v4, v5

    .line 55
    invoke-interface {v6}, Landroidx/media3/exoplayer/trackselection/v;->n()Landroidx/media3/common/m0;

    .line 58
    move-result-object v5

    .line 59
    invoke-static {p0, v4, v5}, Landroidx/media3/exoplayer/trackselection/o;->d0(Landroidx/media3/exoplayer/trackselection/o$e;ILandroidx/media3/common/m0;)Z

    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_1

    .line 65
    add-int/lit8 v3, v3, 0x1

    .line 67
    move v0, v2

    .line 68
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 70
    goto :goto_0

    .line 71
    :cond_2
    if-ne v3, v5, :cond_5

    .line 73
    new-instance p1, Landroidx/media3/exoplayer/k5;

    .line 75
    iget-object p0, p0, Landroidx/media3/common/t4;->w:Landroidx/media3/common/t4$b;

    .line 77
    iget-boolean p0, p0, Landroidx/media3/common/t4$b;->b:Z

    .line 79
    if-eqz p0, :cond_3

    .line 81
    move p0, v5

    .line 82
    goto :goto_1

    .line 83
    :cond_3
    const/4 p0, 0x2

    .line 84
    :goto_1
    aget-object p2, p3, v0

    .line 86
    if-eqz p2, :cond_4

    .line 88
    iget-boolean p2, p2, Landroidx/media3/exoplayer/k5;->b:Z

    .line 90
    if-eqz p2, :cond_4

    .line 92
    move v1, v5

    .line 93
    :cond_4
    invoke-direct {p1, p0, v1}, Landroidx/media3/exoplayer/k5;-><init>(IZ)V

    .line 96
    aput-object p1, p3, v0

    .line 98
    :cond_5
    return-void
.end method

.method private static Z(Landroidx/media3/exoplayer/trackselection/y$a;[[[I[Landroidx/media3/exoplayer/k5;[Landroidx/media3/exoplayer/trackselection/v;)V
    .locals 10

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v3, v0

    .line 4
    move v4, v3

    .line 5
    move v2, v1

    .line 6
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/y$a;->d()I

    .line 9
    move-result v5

    .line 10
    const/4 v6, 0x1

    .line 11
    if-ge v2, v5, :cond_5

    .line 13
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/trackselection/y$a;->g(I)I

    .line 16
    move-result v5

    .line 17
    aget-object v7, p3, v2

    .line 19
    if-eq v5, v6, :cond_0

    .line 21
    const/4 v8, 0x2

    .line 22
    if-ne v5, v8, :cond_4

    .line 24
    :cond_0
    if-eqz v7, :cond_4

    .line 26
    aget-object v8, p1, v2

    .line 28
    invoke-virtual {p0, v2}, Landroidx/media3/exoplayer/trackselection/y$a;->h(I)Landroidx/media3/exoplayer/source/f2;

    .line 31
    move-result-object v9

    .line 32
    invoke-static {v8, v9, v7}, Landroidx/media3/exoplayer/trackselection/o;->e0([[ILandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/v;)Z

    .line 35
    move-result v7

    .line 36
    if-eqz v7, :cond_4

    .line 38
    if-ne v5, v6, :cond_2

    .line 40
    if-eq v4, v0, :cond_1

    .line 42
    :goto_1
    move p0, v1

    .line 43
    goto :goto_3

    .line 44
    :cond_1
    move v4, v2

    .line 45
    goto :goto_2

    .line 46
    :cond_2
    if-eq v3, v0, :cond_3

    .line 48
    goto :goto_1

    .line 49
    :cond_3
    move v3, v2

    .line 50
    :cond_4
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_5
    move p0, v6

    .line 54
    :goto_3
    if-eq v4, v0, :cond_6

    .line 56
    if-eq v3, v0, :cond_6

    .line 58
    move p1, v6

    .line 59
    goto :goto_4

    .line 60
    :cond_6
    move p1, v1

    .line 61
    :goto_4
    and-int/2addr p0, p1

    .line 62
    if-eqz p0, :cond_7

    .line 64
    new-instance p0, Landroidx/media3/exoplayer/k5;

    .line 66
    invoke-direct {p0, v1, v6}, Landroidx/media3/exoplayer/k5;-><init>(IZ)V

    .line 69
    aput-object p0, p2, v4

    .line 71
    aput-object p0, p2, v3

    .line 73
    :cond_7
    return-void
.end method

.method private a0()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/o;->g:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 6
    iget-boolean v1, v1, Landroidx/media3/exoplayer/trackselection/o$e;->I0:Z

    .line 8
    if-eqz v1, :cond_0

    .line 10
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 12
    const/16 v2, 0x20

    .line 14
    if-lt v1, v2, :cond_0

    .line 16
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/o;->i:Landroidx/media3/exoplayer/util/n;

    .line 18
    if-eqz v1, :cond_0

    .line 20
    invoke-virtual {v1}, Landroidx/media3/exoplayer/util/n;->e()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 26
    const/4 v1, 0x1

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception v1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const/4 v1, 0x0

    .line 31
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    if-eqz v1, :cond_1

    .line 34
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/e0;->f()V

    .line 37
    :cond_1
    return-void

    .line 38
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw v1
.end method

.method private b0(Landroidx/media3/exoplayer/h5;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/o;->g:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 6
    iget-boolean v1, v1, Landroidx/media3/exoplayer/trackselection/o$e;->M0:Z

    .line 8
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/trackselection/e0;->g(Landroidx/media3/exoplayer/h5;)V

    .line 14
    :cond_0
    return-void

    .line 15
    :catchall_0
    move-exception p1

    .line 16
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 17
    throw p1
.end method

.method protected static c0(Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    const-string v0, "und"

    .line 9
    invoke-static {p0, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-object p0

    .line 17
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method private static d0(Landroidx/media3/exoplayer/trackselection/o$e;ILandroidx/media3/common/m0;)Z
    .locals 2

    .prologue
    .line 1
    and-int/lit16 v0, p1, 0xe00

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    iget-object p0, p0, Landroidx/media3/common/t4;->w:Landroidx/media3/common/t4$b;

    .line 9
    iget-boolean v0, p0, Landroidx/media3/common/t4$b;->c:Z

    .line 11
    if-eqz v0, :cond_1

    .line 13
    and-int/lit16 v0, p1, 0x800

    .line 15
    if-nez v0, :cond_1

    .line 17
    return v1

    .line 18
    :cond_1
    iget-boolean p0, p0, Landroidx/media3/common/t4$b;->b:Z

    .line 20
    const/4 v0, 0x1

    .line 21
    if-eqz p0, :cond_6

    .line 23
    iget p0, p2, Landroidx/media3/common/m0;->K:I

    .line 25
    if-nez p0, :cond_3

    .line 27
    iget p0, p2, Landroidx/media3/common/m0;->L:I

    .line 29
    if-eqz p0, :cond_2

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    move p0, v1

    .line 33
    goto :goto_1

    .line 34
    :cond_3
    :goto_0
    move p0, v0

    .line 35
    :goto_1
    and-int/lit16 p1, p1, 0x400

    .line 37
    if-eqz p1, :cond_4

    .line 39
    move p1, v0

    .line 40
    goto :goto_2

    .line 41
    :cond_4
    move p1, v1

    .line 42
    :goto_2
    if-eqz p0, :cond_6

    .line 44
    if-eqz p1, :cond_5

    .line 46
    goto :goto_3

    .line 47
    :cond_5
    return v1

    .line 48
    :cond_6
    :goto_3
    return v0
.end method

.method private static e0([[ILandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/v;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    invoke-interface {p2}, Landroidx/media3/exoplayer/trackselection/b0;->i()Landroidx/media3/common/q4;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/source/f2;->e(Landroidx/media3/common/q4;)I

    .line 12
    move-result p1

    .line 13
    move v1, v0

    .line 14
    :goto_0
    invoke-interface {p2}, Landroidx/media3/exoplayer/trackselection/b0;->length()I

    .line 17
    move-result v2

    .line 18
    if-ge v1, v2, :cond_2

    .line 20
    aget-object v2, p0, p1

    .line 22
    invoke-interface {p2, v1}, Landroidx/media3/exoplayer/trackselection/b0;->d(I)I

    .line 25
    move-result v3

    .line 26
    aget v2, v2, v3

    .line 28
    const/16 v3, 0x20

    .line 30
    and-int/2addr v2, v3

    .line 31
    if-eq v2, v3, :cond_1

    .line 33
    return v0

    .line 34
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    const/4 p0, 0x1

    .line 38
    return p0
.end method

.method private l0(ILandroidx/media3/exoplayer/trackselection/y$a;[[[ILandroidx/media3/exoplayer/trackselection/o$i$a;Ljava/util/Comparator;)Landroid/util/Pair;
    .locals 19
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/media3/exoplayer/trackselection/o$i<",
            "TT;>;>(I",
            "Landroidx/media3/exoplayer/trackselection/y$a;",
            "[[[I",
            "Landroidx/media3/exoplayer/trackselection/o$i$a<",
            "TT;>;",
            "Ljava/util/Comparator<",
            "Ljava/util/List<",
            "TT;>;>;)",
            "Landroid/util/Pair<",
            "Landroidx/media3/exoplayer/trackselection/v$a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p2

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/y$a;->d()I

    .line 11
    move-result v2

    .line 12
    const/4 v4, 0x0

    .line 13
    :goto_0
    if-ge v4, v2, :cond_7

    .line 15
    invoke-virtual {v0, v4}, Landroidx/media3/exoplayer/trackselection/y$a;->g(I)I

    .line 18
    move-result v5

    .line 19
    move/from16 v6, p1

    .line 21
    if-ne v6, v5, :cond_6

    .line 23
    invoke-virtual {v0, v4}, Landroidx/media3/exoplayer/trackselection/y$a;->h(I)Landroidx/media3/exoplayer/source/f2;

    .line 26
    move-result-object v5

    .line 27
    const/4 v7, 0x0

    .line 28
    :goto_1
    iget v8, v5, Landroidx/media3/exoplayer/source/f2;->a:I

    .line 30
    if-ge v7, v8, :cond_6

    .line 32
    invoke-virtual {v5, v7}, Landroidx/media3/exoplayer/source/f2;->c(I)Landroidx/media3/common/q4;

    .line 35
    move-result-object v8

    .line 36
    aget-object v9, p3, v4

    .line 38
    aget-object v9, v9, v7

    .line 40
    move-object/from16 v10, p4

    .line 42
    invoke-interface {v10, v4, v8, v9}, Landroidx/media3/exoplayer/trackselection/o$i$a;->a(ILandroidx/media3/common/q4;[I)Ljava/util/List;

    .line 45
    move-result-object v9

    .line 46
    iget v11, v8, Landroidx/media3/common/q4;->a:I

    .line 48
    new-array v11, v11, [Z

    .line 50
    const/4 v12, 0x0

    .line 51
    :goto_2
    iget v13, v8, Landroidx/media3/common/q4;->a:I

    .line 53
    if-ge v12, v13, :cond_5

    .line 55
    invoke-interface {v9, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 58
    move-result-object v13

    .line 59
    check-cast v13, Landroidx/media3/exoplayer/trackselection/o$i;

    .line 61
    invoke-virtual {v13}, Landroidx/media3/exoplayer/trackselection/o$i;->a()I

    .line 64
    move-result v14

    .line 65
    aget-boolean v15, v11, v12

    .line 67
    if-nez v15, :cond_0

    .line 69
    if-nez v14, :cond_1

    .line 71
    :cond_0
    move/from16 v18, v2

    .line 73
    goto :goto_6

    .line 74
    :cond_1
    const/4 v15, 0x1

    .line 75
    if-ne v14, v15, :cond_2

    .line 77
    invoke-static {v13}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 80
    move-result-object v13

    .line 81
    :goto_3
    move/from16 v18, v2

    .line 83
    goto :goto_5

    .line 84
    :cond_2
    new-instance v14, Ljava/util/ArrayList;

    .line 86
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 89
    invoke-virtual {v14, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    add-int/lit8 v16, v12, 0x1

    .line 94
    move/from16 v17, v15

    .line 96
    move/from16 v15, v16

    .line 98
    :goto_4
    iget v3, v8, Landroidx/media3/common/q4;->a:I

    .line 100
    if-ge v15, v3, :cond_4

    .line 102
    invoke-interface {v9, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 105
    move-result-object v3

    .line 106
    check-cast v3, Landroidx/media3/exoplayer/trackselection/o$i;

    .line 108
    invoke-virtual {v3}, Landroidx/media3/exoplayer/trackselection/o$i;->a()I

    .line 111
    move-result v0

    .line 112
    move/from16 v18, v2

    .line 114
    const/4 v2, 0x2

    .line 115
    if-ne v0, v2, :cond_3

    .line 117
    invoke-virtual {v13, v3}, Landroidx/media3/exoplayer/trackselection/o$i;->b(Landroidx/media3/exoplayer/trackselection/o$i;)Z

    .line 120
    move-result v0

    .line 121
    if-eqz v0, :cond_3

    .line 123
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 126
    aput-boolean v17, v11, v15

    .line 128
    :cond_3
    add-int/lit8 v15, v15, 0x1

    .line 130
    move-object/from16 v0, p2

    .line 132
    move/from16 v2, v18

    .line 134
    goto :goto_4

    .line 135
    :cond_4
    move-object v13, v14

    .line 136
    goto :goto_3

    .line 137
    :goto_5
    invoke-virtual {v1, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 140
    :goto_6
    add-int/lit8 v12, v12, 0x1

    .line 142
    move-object/from16 v0, p2

    .line 144
    move/from16 v2, v18

    .line 146
    goto :goto_2

    .line 147
    :cond_5
    move/from16 v18, v2

    .line 149
    add-int/lit8 v7, v7, 0x1

    .line 151
    move-object/from16 v0, p2

    .line 153
    goto :goto_1

    .line 154
    :cond_6
    move-object/from16 v10, p4

    .line 156
    move/from16 v18, v2

    .line 158
    add-int/lit8 v4, v4, 0x1

    .line 160
    move-object/from16 v0, p2

    .line 162
    move/from16 v2, v18

    .line 164
    goto/16 :goto_0

    .line 166
    :cond_7
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_8

    .line 172
    const/4 v0, 0x0

    .line 173
    return-object v0

    .line 174
    :cond_8
    move-object/from16 v0, p5

    .line 176
    invoke-static {v1, v0}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 179
    move-result-object v0

    .line 180
    check-cast v0, Ljava/util/List;

    .line 182
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 185
    move-result v1

    .line 186
    new-array v1, v1, [I

    .line 188
    const/4 v2, 0x0

    .line 189
    :goto_7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 192
    move-result v3

    .line 193
    if-ge v2, v3, :cond_9

    .line 195
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 198
    move-result-object v3

    .line 199
    check-cast v3, Landroidx/media3/exoplayer/trackselection/o$i;

    .line 201
    iget v3, v3, Landroidx/media3/exoplayer/trackselection/o$i;->c:I

    .line 203
    aput v3, v1, v2

    .line 205
    add-int/lit8 v2, v2, 0x1

    .line 207
    goto :goto_7

    .line 208
    :cond_9
    const/4 v2, 0x0

    .line 209
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 212
    move-result-object v0

    .line 213
    check-cast v0, Landroidx/media3/exoplayer/trackselection/o$i;

    .line 215
    new-instance v3, Landroidx/media3/exoplayer/trackselection/v$a;

    .line 217
    iget-object v4, v0, Landroidx/media3/exoplayer/trackselection/o$i;->b:Landroidx/media3/common/q4;

    .line 219
    invoke-direct {v3, v4, v1, v2}, Landroidx/media3/exoplayer/trackselection/v$a;-><init>(Landroidx/media3/common/q4;[II)V

    .line 222
    iget v0, v0, Landroidx/media3/exoplayer/trackselection/o$i;->a:I

    .line 224
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 227
    move-result-object v0

    .line 228
    invoke-static {v3, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 231
    move-result-object v0

    .line 232
    return-object v0
.end method

.method private p0(Landroidx/media3/exoplayer/trackselection/o$e;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->d:Ljava/lang/Object;

    .line 6
    monitor-enter v0

    .line 7
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/o;->g:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 9
    invoke-virtual {v1, p1}, Landroidx/media3/exoplayer/trackselection/o$e;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v1

    .line 13
    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/o;->g:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-nez v1, :cond_1

    .line 18
    iget-boolean p1, p1, Landroidx/media3/exoplayer/trackselection/o$e;->I0:Z

    .line 20
    if-eqz p1, :cond_0

    .line 22
    iget-object p1, p0, Landroidx/media3/exoplayer/trackselection/o;->e:Landroid/content/Context;

    .line 24
    if-nez p1, :cond_0

    .line 26
    const-string p1, "DefaultTrackSelector"

    .line 28
    const-string v0, "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument."

    .line 30
    invoke-static {p1, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/e0;->f()V

    .line 36
    :cond_1
    return-void

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    throw p1
.end method

.method public static synthetic s(Landroidx/media3/exoplayer/trackselection/o;Landroidx/media3/exoplayer/trackselection/o$e;Z[IILandroidx/media3/common/q4;[I)Ljava/util/List;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    move-object v0, p0

    .line 5
    move p0, p4

    .line 6
    move p4, p2

    .line 7
    move-object p2, p1

    .line 8
    move-object p1, p5

    .line 9
    new-instance p5, Landroidx/media3/exoplayer/trackselection/i;

    .line 11
    invoke-direct {p5, v0, p2}, Landroidx/media3/exoplayer/trackselection/i;-><init>(Landroidx/media3/exoplayer/trackselection/o;Landroidx/media3/exoplayer/trackselection/o$e;)V

    .line 14
    aget p3, p3, p0

    .line 16
    move-object v1, p6

    .line 17
    move p6, p3

    .line 18
    move-object p3, v1

    .line 19
    invoke-static/range {p0 .. p6}, Landroidx/media3/exoplayer/trackselection/o$b;->e(ILandroidx/media3/common/q4;Landroidx/media3/exoplayer/trackselection/o$e;[IZLcom/google/common/base/k0;I)Lcom/google/common/collect/k6;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static synthetic t(Landroidx/media3/exoplayer/trackselection/o$e;ILandroidx/media3/common/q4;[I)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1, p2, p0, p3}, Landroidx/media3/exoplayer/trackselection/o$c;->e(ILandroidx/media3/common/q4;Landroidx/media3/exoplayer/trackselection/o$e;[I)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic u(Landroidx/media3/exoplayer/trackselection/o;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/exoplayer/trackselection/o;->a0()V

    .line 4
    return-void
.end method

.method public static synthetic v(Landroidx/media3/exoplayer/trackselection/o;Landroidx/media3/exoplayer/trackselection/o$e;Landroidx/media3/common/m0;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p2, p1}, Landroidx/media3/exoplayer/trackselection/o;->U(Landroidx/media3/common/m0;Landroidx/media3/exoplayer/trackselection/o$e;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic w(Landroidx/media3/exoplayer/trackselection/o$e;Ljava/lang/String;[ILandroid/graphics/Point;ILandroidx/media3/common/q4;[I)Ljava/util/List;
    .locals 1

    .prologue
    .line 1
    aget p2, p2, p4

    .line 3
    move v0, p2

    .line 4
    move-object p2, p0

    .line 5
    move p0, p4

    .line 6
    move-object p4, p1

    .line 7
    move-object p1, p5

    .line 8
    move p5, v0

    .line 9
    move-object v0, p6

    .line 10
    move-object p6, p3

    .line 11
    move-object p3, v0

    .line 12
    invoke-static/range {p0 .. p6}, Landroidx/media3/exoplayer/trackselection/o$j;->h(ILandroidx/media3/common/q4;Landroidx/media3/exoplayer/trackselection/o$e;[ILjava/lang/String;ILandroid/graphics/Point;)Lcom/google/common/collect/k6;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static synthetic x(Ljava/lang/Integer;Ljava/lang/Integer;)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_1

    .line 8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 11
    move-result p0

    .line 12
    if-ne p0, v1, :cond_0

    .line 14
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_0
    return v1

    .line 17
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 20
    move-result v0

    .line 21
    if-ne v0, v1, :cond_2

    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_2
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 28
    move-result p0

    .line 29
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 32
    move-result p1

    .line 33
    sub-int/2addr p0, p1

    .line 34
    return p0
.end method

.method public static synthetic y(Landroidx/media3/exoplayer/trackselection/o$e;Ljava/lang/String;Ljava/lang/String;ILandroidx/media3/common/q4;[I)Ljava/util/List;
    .locals 1

    .prologue
    .line 1
    move-object v0, p2

    .line 2
    move-object p2, p0

    .line 3
    move p0, p3

    .line 4
    move-object p3, p5

    .line 5
    move-object p5, v0

    .line 6
    move-object v0, p4

    .line 7
    move-object p4, p1

    .line 8
    move-object p1, v0

    .line 9
    invoke-static/range {p0 .. p5}, Landroidx/media3/exoplayer/trackselection/o$h;->e(ILandroidx/media3/common/q4;Landroidx/media3/exoplayer/trackselection/o$e;[ILjava/lang/String;Ljava/lang/String;)Lcom/google/common/collect/k6;

    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method static synthetic z(Landroidx/media3/common/q4;IIZ)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/media3/exoplayer/trackselection/o;->O(Landroidx/media3/common/q4;IIZ)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method


# virtual methods
.method public J()Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/o;->P()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e;->V()Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public P()Landroidx/media3/exoplayer/trackselection/o$e;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/o;->g:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 6
    monitor-exit v0

    .line 7
    return-object v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v1
.end method

.method public a(Landroidx/media3/exoplayer/h5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/trackselection/o;->b0(Landroidx/media3/exoplayer/h5;)V

    .line 4
    return-void
.end method

.method public bridge synthetic c()Landroidx/media3/common/t4;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/o;->P()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d()Landroidx/media3/exoplayer/i5$f;
    .locals 0
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method protected f0([Landroidx/media3/exoplayer/trackselection/v$a;Landroidx/media3/exoplayer/trackselection/y$a;[[[I[ILandroidx/media3/exoplayer/trackselection/o$e;)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v6, p1

    .line 5
    move-object/from16 v1, p2

    .line 7
    move-object/from16 v2, p3

    .line 9
    move-object/from16 v4, p5

    .line 11
    invoke-virtual {v1}, Landroidx/media3/exoplayer/trackselection/y$a;->d()I

    .line 14
    move-result v7

    .line 15
    const/4 v8, 0x1

    .line 16
    invoke-static {v6, v8}, Landroidx/media3/exoplayer/trackselection/o;->L([Landroidx/media3/exoplayer/trackselection/v$a;I)Landroid/util/Pair;

    .line 19
    move-result-object v3

    .line 20
    move-object/from16 v5, p4

    .line 22
    if-nez v3, :cond_0

    .line 24
    invoke-virtual {v0, v1, v2, v5, v4}, Landroidx/media3/exoplayer/trackselection/o;->g0(Landroidx/media3/exoplayer/trackselection/y$a;[[[I[ILandroidx/media3/exoplayer/trackselection/o$e;)Landroid/util/Pair;

    .line 27
    move-result-object v3

    .line 28
    if-eqz v3, :cond_0

    .line 30
    iget-object v9, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 32
    check-cast v9, Ljava/lang/Integer;

    .line 34
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    .line 37
    move-result v9

    .line 38
    iget-object v10, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 40
    check-cast v10, Landroidx/media3/exoplayer/trackselection/v$a;

    .line 42
    aput-object v10, v6, v9

    .line 44
    :cond_0
    const/4 v9, 0x0

    .line 45
    const/4 v10, 0x0

    .line 46
    if-nez v3, :cond_1

    .line 48
    move-object v3, v10

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object v3, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 52
    check-cast v3, Landroidx/media3/exoplayer/trackselection/v$a;

    .line 54
    iget-object v11, v3, Landroidx/media3/exoplayer/trackselection/v$a;->a:Landroidx/media3/common/q4;

    .line 56
    iget-object v3, v3, Landroidx/media3/exoplayer/trackselection/v$a;->b:[I

    .line 58
    aget v3, v3, v9

    .line 60
    invoke-virtual {v11, v3}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 63
    move-result-object v3

    .line 64
    iget-object v3, v3, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    .line 66
    :goto_0
    const/4 v11, 0x2

    .line 67
    invoke-static {v6, v11}, Landroidx/media3/exoplayer/trackselection/o;->L([Landroidx/media3/exoplayer/trackselection/v$a;I)Landroid/util/Pair;

    .line 70
    move-result-object v12

    .line 71
    const/4 v13, 0x4

    .line 72
    invoke-static {v6, v13}, Landroidx/media3/exoplayer/trackselection/o;->L([Landroidx/media3/exoplayer/trackselection/v$a;I)Landroid/util/Pair;

    .line 75
    move-result-object v14

    .line 76
    if-nez v12, :cond_5

    .line 78
    if-nez v14, :cond_5

    .line 80
    move-object v15, v5

    .line 81
    move-object v5, v3

    .line 82
    move-object v3, v15

    .line 83
    invoke-virtual/range {v0 .. v5}, Landroidx/media3/exoplayer/trackselection/o;->m0(Landroidx/media3/exoplayer/trackselection/y$a;[[[I[ILandroidx/media3/exoplayer/trackselection/o$e;Ljava/lang/String;)Landroid/util/Pair;

    .line 86
    move-result-object v3

    .line 87
    iget-boolean v12, v4, Landroidx/media3/common/t4;->E:Z

    .line 89
    if-nez v12, :cond_2

    .line 91
    if-nez v3, :cond_3

    .line 93
    :cond_2
    invoke-virtual {v0, v1, v2, v4}, Landroidx/media3/exoplayer/trackselection/o;->h0(Landroidx/media3/exoplayer/trackselection/y$a;[[[ILandroidx/media3/exoplayer/trackselection/o$e;)Landroid/util/Pair;

    .line 96
    move-result-object v10

    .line 97
    :cond_3
    if-eqz v10, :cond_4

    .line 99
    iget-object v3, v10, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 101
    check-cast v3, Ljava/lang/Integer;

    .line 103
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 106
    move-result v3

    .line 107
    iget-object v10, v10, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 109
    check-cast v10, Landroidx/media3/exoplayer/trackselection/v$a;

    .line 111
    aput-object v10, v6, v3

    .line 113
    goto :goto_1

    .line 114
    :cond_4
    if-eqz v3, :cond_6

    .line 116
    iget-object v10, v3, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 118
    check-cast v10, Ljava/lang/Integer;

    .line 120
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 123
    move-result v10

    .line 124
    iget-object v3, v3, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 126
    check-cast v3, Landroidx/media3/exoplayer/trackselection/v$a;

    .line 128
    aput-object v3, v6, v10

    .line 130
    goto :goto_1

    .line 131
    :cond_5
    move-object v5, v3

    .line 132
    :cond_6
    :goto_1
    const/4 v3, 0x3

    .line 133
    invoke-static {v6, v3}, Landroidx/media3/exoplayer/trackselection/o;->L([Landroidx/media3/exoplayer/trackselection/v$a;I)Landroid/util/Pair;

    .line 136
    move-result-object v10

    .line 137
    if-nez v10, :cond_7

    .line 139
    invoke-virtual {v0, v1, v2, v4, v5}, Landroidx/media3/exoplayer/trackselection/o;->k0(Landroidx/media3/exoplayer/trackselection/y$a;[[[ILandroidx/media3/exoplayer/trackselection/o$e;Ljava/lang/String;)Landroid/util/Pair;

    .line 142
    move-result-object v5

    .line 143
    if-eqz v5, :cond_7

    .line 145
    iget-object v10, v5, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 147
    check-cast v10, Ljava/lang/Integer;

    .line 149
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 152
    move-result v10

    .line 153
    iget-object v5, v5, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 155
    check-cast v5, Landroidx/media3/exoplayer/trackselection/v$a;

    .line 157
    aput-object v5, v6, v10

    .line 159
    :cond_7
    invoke-virtual {v0, v6, v1, v2, v4}, Landroidx/media3/exoplayer/trackselection/o;->i0([Landroidx/media3/exoplayer/trackselection/v$a;Landroidx/media3/exoplayer/trackselection/y$a;[[[ILandroidx/media3/exoplayer/trackselection/o$e;)V

    .line 162
    :goto_2
    if-ge v9, v7, :cond_9

    .line 164
    invoke-virtual {v1, v9}, Landroidx/media3/exoplayer/trackselection/y$a;->g(I)I

    .line 167
    move-result v5

    .line 168
    if-eq v5, v11, :cond_8

    .line 170
    if-eq v5, v8, :cond_8

    .line 172
    if-eq v5, v3, :cond_8

    .line 174
    if-eq v5, v13, :cond_8

    .line 176
    const/4 v10, 0x5

    .line 177
    if-eq v5, v10, :cond_8

    .line 179
    aget-object v10, v6, v9

    .line 181
    if-nez v10, :cond_8

    .line 183
    invoke-virtual {v1, v9}, Landroidx/media3/exoplayer/trackselection/y$a;->h(I)Landroidx/media3/exoplayer/source/f2;

    .line 186
    move-result-object v10

    .line 187
    aget-object v12, v2, v9

    .line 189
    invoke-virtual {v0, v5, v10, v12, v4}, Landroidx/media3/exoplayer/trackselection/o;->j0(ILandroidx/media3/exoplayer/source/f2;[[ILandroidx/media3/exoplayer/trackselection/o$e;)Landroidx/media3/exoplayer/trackselection/v$a;

    .line 192
    move-result-object v5

    .line 193
    aput-object v5, v6, v9

    .line 195
    :cond_8
    add-int/lit8 v9, v9, 0x1

    .line 197
    goto :goto_2

    .line 198
    :cond_9
    return-void
.end method

.method protected g0(Landroidx/media3/exoplayer/trackselection/y$a;[[[I[ILandroidx/media3/exoplayer/trackselection/o$e;)Landroid/util/Pair;
    .locals 7
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/trackselection/y$a;",
            "[[[I[I",
            "Landroidx/media3/exoplayer/trackselection/o$e;",
            ")",
            "Landroid/util/Pair<",
            "Landroidx/media3/exoplayer/trackselection/v$a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/exoplayer/trackselection/y$a;->d()I

    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_1

    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/trackselection/y$a;->g(I)I

    .line 13
    move-result v3

    .line 14
    if-ne v2, v3, :cond_0

    .line 16
    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/trackselection/y$a;->h(I)Landroidx/media3/exoplayer/source/f2;

    .line 19
    move-result-object v2

    .line 20
    iget v2, v2, Landroidx/media3/exoplayer/source/f2;->a:I

    .line 22
    if-lez v2, :cond_0

    .line 24
    const/4 v0, 0x1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :goto_1
    new-instance v5, Landroidx/media3/exoplayer/trackselection/l;

    .line 31
    invoke-direct {v5, p0, p4, v0, p3}, Landroidx/media3/exoplayer/trackselection/l;-><init>(Landroidx/media3/exoplayer/trackselection/o;Landroidx/media3/exoplayer/trackselection/o$e;Z[I)V

    .line 34
    new-instance v6, Landroidx/media3/exoplayer/trackselection/m;

    .line 36
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 39
    const/4 v2, 0x1

    .line 40
    move-object v1, p0

    .line 41
    move-object v3, p1

    .line 42
    move-object v4, p2

    .line 43
    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/trackselection/o;->l0(ILandroidx/media3/exoplayer/trackselection/y$a;[[[ILandroidx/media3/exoplayer/trackselection/o$i$a;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method protected h0(Landroidx/media3/exoplayer/trackselection/y$a;[[[ILandroidx/media3/exoplayer/trackselection/o$e;)Landroid/util/Pair;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/trackselection/y$a;",
            "[[[I",
            "Landroidx/media3/exoplayer/trackselection/o$e;",
            ")",
            "Landroid/util/Pair<",
            "Landroidx/media3/exoplayer/trackselection/v$a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p3, Landroidx/media3/common/t4;->w:Landroidx/media3/common/t4$b;

    .line 3
    iget v0, v0, Landroidx/media3/common/t4$b;->a:I

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance v4, Landroidx/media3/exoplayer/trackselection/g;

    .line 12
    invoke-direct {v4, p3}, Landroidx/media3/exoplayer/trackselection/g;-><init>(Landroidx/media3/exoplayer/trackselection/o$e;)V

    .line 15
    new-instance v5, Landroidx/media3/exoplayer/trackselection/h;

    .line 17
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 20
    const/4 v1, 0x4

    .line 21
    move-object v0, p0

    .line 22
    move-object v2, p1

    .line 23
    move-object v3, p2

    .line 24
    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/trackselection/o;->l0(ILandroidx/media3/exoplayer/trackselection/y$a;[[[ILandroidx/media3/exoplayer/trackselection/o$i$a;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method protected i0([Landroidx/media3/exoplayer/trackselection/v$a;Landroidx/media3/exoplayer/trackselection/y$a;[[[ILandroidx/media3/exoplayer/trackselection/o$e;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p4, Landroidx/media3/common/t4;->w:Landroidx/media3/common/t4$b;

    .line 3
    iget v0, v0, Landroidx/media3/common/t4$b;->a:I

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    goto/16 :goto_6

    .line 10
    :cond_0
    invoke-static {p1, p4}, Landroidx/media3/exoplayer/trackselection/o;->S([Landroidx/media3/exoplayer/trackselection/v$a;Landroidx/media3/exoplayer/trackselection/o$e;)Lcom/google/common/collect/y6;

    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Ljava/util/ArrayList;

    .line 16
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    new-instance v2, Ljava/util/ArrayList;

    .line 21
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 24
    const/4 v3, 0x0

    .line 25
    move v4, v3

    .line 26
    :goto_0
    invoke-virtual {p2}, Landroidx/media3/exoplayer/trackselection/y$a;->d()I

    .line 29
    move-result v5

    .line 30
    const/4 v6, 0x5

    .line 31
    if-ge v4, v5, :cond_5

    .line 33
    invoke-virtual {p2, v4}, Landroidx/media3/exoplayer/trackselection/y$a;->g(I)I

    .line 36
    move-result v5

    .line 37
    if-eq v5, v6, :cond_1

    .line 39
    goto :goto_3

    .line 40
    :cond_1
    invoke-virtual {p2, v4}, Landroidx/media3/exoplayer/trackselection/y$a;->h(I)Landroidx/media3/exoplayer/source/f2;

    .line 43
    move-result-object v5

    .line 44
    move v6, v3

    .line 45
    :goto_1
    iget v7, v5, Landroidx/media3/exoplayer/source/f2;->a:I

    .line 47
    if-ge v6, v7, :cond_4

    .line 49
    invoke-virtual {v5, v6}, Landroidx/media3/exoplayer/source/f2;->c(I)Landroidx/media3/common/q4;

    .line 52
    move-result-object v7

    .line 53
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 56
    aget-object v8, p3, v4

    .line 58
    aget-object v8, v8, v6

    .line 60
    invoke-virtual {v8}, [I->clone()Ljava/lang/Object;

    .line 63
    move-result-object v8

    .line 64
    check-cast v8, [I

    .line 66
    move v9, v3

    .line 67
    :goto_2
    array-length v10, v8

    .line 68
    if-ge v9, v10, :cond_3

    .line 70
    invoke-virtual {v7, v9}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 73
    move-result-object v10

    .line 74
    iget-object v10, v10, Landroidx/media3/common/m0;->n:Ljava/lang/String;

    .line 76
    if-eqz v10, :cond_2

    .line 78
    invoke-virtual {v0, v10}, Lcom/google/common/collect/g6;->contains(Ljava/lang/Object;)Z

    .line 81
    move-result v10

    .line 82
    if-nez v10, :cond_2

    .line 84
    invoke-static {v3, v3, v3, v3}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 87
    move-result v10

    .line 88
    aput v10, v8, v9

    .line 90
    :cond_2
    add-int/lit8 v9, v9, 0x1

    .line 92
    goto :goto_2

    .line 93
    :cond_3
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    add-int/lit8 v6, v6, 0x1

    .line 98
    goto :goto_1

    .line 99
    :cond_4
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 101
    goto :goto_0

    .line 102
    :cond_5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 105
    move-result p3

    .line 106
    new-array p3, p3, [Landroidx/media3/common/q4;

    .line 108
    invoke-static {v1, p3}, Landroidx/media3/common/util/r1;->V1(Ljava/util/List;[Ljava/lang/Object;)V

    .line 111
    new-instance v0, Landroidx/media3/exoplayer/source/f2;

    .line 113
    invoke-direct {v0, p3}, Landroidx/media3/exoplayer/source/f2;-><init>([Landroidx/media3/common/q4;)V

    .line 116
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 119
    move-result p3

    .line 120
    new-array p3, p3, [[I

    .line 122
    invoke-static {v2, p3}, Landroidx/media3/common/util/r1;->V1(Ljava/util/List;[Ljava/lang/Object;)V

    .line 125
    move v1, v3

    .line 126
    :goto_4
    invoke-virtual {p2}, Landroidx/media3/exoplayer/trackselection/y$a;->d()I

    .line 129
    move-result v2

    .line 130
    if-ge v1, v2, :cond_7

    .line 132
    invoke-virtual {p2, v1}, Landroidx/media3/exoplayer/trackselection/y$a;->g(I)I

    .line 135
    move-result v2

    .line 136
    if-eq v2, v6, :cond_6

    .line 138
    goto :goto_5

    .line 139
    :cond_6
    invoke-virtual {p0, v6, v0, p3, p4}, Landroidx/media3/exoplayer/trackselection/o;->j0(ILandroidx/media3/exoplayer/source/f2;[[ILandroidx/media3/exoplayer/trackselection/o$e;)Landroidx/media3/exoplayer/trackselection/v$a;

    .line 142
    move-result-object v2

    .line 143
    aput-object v2, p1, v1

    .line 145
    if-eqz v2, :cond_7

    .line 147
    iget-object v2, v2, Landroidx/media3/exoplayer/trackselection/v$a;->a:Landroidx/media3/common/q4;

    .line 149
    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/source/f2;->e(Landroidx/media3/common/q4;)I

    .line 152
    move-result v2

    .line 153
    aget-object v2, p3, v2

    .line 155
    invoke-static {v3, v3, v3, v3}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 158
    move-result v4

    .line 159
    invoke-static {v2, v4}, Ljava/util/Arrays;->fill([II)V

    .line 162
    :goto_5
    add-int/lit8 v1, v1, 0x1

    .line 164
    goto :goto_4

    .line 165
    :cond_7
    :goto_6
    return-void
.end method

.method public j()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/o;->h:Ljava/lang/Thread;

    .line 6
    if-eqz v1, :cond_1

    .line 8
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 11
    move-result-object v2

    .line 12
    if-ne v1, v2, :cond_0

    .line 14
    const/4 v1, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    :goto_0
    const-string v2, "DefaultTrackSelector is accessed on the wrong thread."

    .line 19
    invoke-static {v1, v2}, Lcom/google/common/base/j0;->h0(ZLjava/lang/Object;)V

    .line 22
    goto :goto_1

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    goto :goto_2

    .line 25
    :cond_1
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 28
    const/16 v1, 0x20

    .line 30
    if-lt v0, v1, :cond_2

    .line 32
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->i:Landroidx/media3/exoplayer/util/n;

    .line 34
    if-eqz v0, :cond_2

    .line 36
    invoke-virtual {v0}, Landroidx/media3/exoplayer/util/n;->g()V

    .line 39
    const/4 v0, 0x0

    .line 40
    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->i:Landroidx/media3/exoplayer/util/n;

    .line 42
    :cond_2
    invoke-super {p0}, Landroidx/media3/exoplayer/trackselection/e0;->j()V

    .line 45
    return-void

    .line 46
    :goto_2
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    throw v1
.end method

.method protected j0(ILandroidx/media3/exoplayer/source/f2;[[ILandroidx/media3/exoplayer/trackselection/o$e;)Landroidx/media3/exoplayer/trackselection/v$a;
    .locals 11
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object p1, p4, Landroidx/media3/common/t4;->w:Landroidx/media3/common/t4$b;

    .line 3
    iget p1, p1, Landroidx/media3/common/t4$b;->a:I

    .line 5
    const/4 v0, 0x2

    .line 6
    const/4 v1, 0x0

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    return-object v1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    move v0, p1

    .line 12
    move v3, v0

    .line 13
    move-object v2, v1

    .line 14
    move-object v4, v2

    .line 15
    :goto_0
    iget v5, p2, Landroidx/media3/exoplayer/source/f2;->a:I

    .line 17
    if-ge v0, v5, :cond_4

    .line 19
    invoke-virtual {p2, v0}, Landroidx/media3/exoplayer/source/f2;->c(I)Landroidx/media3/common/q4;

    .line 22
    move-result-object v5

    .line 23
    aget-object v6, p3, v0

    .line 25
    move v7, p1

    .line 26
    :goto_1
    iget v8, v5, Landroidx/media3/common/q4;->a:I

    .line 28
    if-ge v7, v8, :cond_3

    .line 30
    aget v8, v6, v7

    .line 32
    iget-boolean v9, p4, Landroidx/media3/exoplayer/trackselection/o$e;->J0:Z

    .line 34
    invoke-static {v8, v9}, Landroidx/media3/exoplayer/i5;->D(IZ)Z

    .line 37
    move-result v8

    .line 38
    if-eqz v8, :cond_2

    .line 40
    invoke-virtual {v5, v7}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 43
    move-result-object v8

    .line 44
    new-instance v9, Landroidx/media3/exoplayer/trackselection/o$d;

    .line 46
    aget v10, v6, v7

    .line 48
    invoke-direct {v9, v8, v10}, Landroidx/media3/exoplayer/trackselection/o$d;-><init>(Landroidx/media3/common/m0;I)V

    .line 51
    if-eqz v4, :cond_1

    .line 53
    invoke-virtual {v9, v4}, Landroidx/media3/exoplayer/trackselection/o$d;->a(Landroidx/media3/exoplayer/trackselection/o$d;)I

    .line 56
    move-result v8

    .line 57
    if-lez v8, :cond_2

    .line 59
    :cond_1
    move-object v2, v5

    .line 60
    move v3, v7

    .line 61
    move-object v4, v9

    .line 62
    :cond_2
    add-int/lit8 v7, v7, 0x1

    .line 64
    goto :goto_1

    .line 65
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 67
    goto :goto_0

    .line 68
    :cond_4
    if-nez v2, :cond_5

    .line 70
    return-object v1

    .line 71
    :cond_5
    new-instance p2, Landroidx/media3/exoplayer/trackselection/v$a;

    .line 73
    filled-new-array {v3}, [I

    .line 76
    move-result-object p3

    .line 77
    invoke-direct {p2, v2, p3, p1}, Landroidx/media3/exoplayer/trackselection/v$a;-><init>(Landroidx/media3/common/q4;[II)V

    .line 80
    return-object p2
.end method

.method protected k0(Landroidx/media3/exoplayer/trackselection/y$a;[[[ILandroidx/media3/exoplayer/trackselection/o$e;Ljava/lang/String;)Landroid/util/Pair;
    .locals 9
    .param p4    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/trackselection/y$a;",
            "[[[I",
            "Landroidx/media3/exoplayer/trackselection/o$e;",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Landroidx/media3/exoplayer/trackselection/v$a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p3, Landroidx/media3/common/t4;->w:Landroidx/media3/common/t4$b;

    .line 3
    iget v0, v0, Landroidx/media3/common/t4$b;->a:I

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    return-object v2

    .line 10
    :cond_0
    iget-boolean v0, p3, Landroidx/media3/common/t4;->B:Z

    .line 12
    if-eqz v0, :cond_1

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->e:Landroid/content/Context;

    .line 16
    invoke-static {v0}, Landroidx/media3/exoplayer/trackselection/o;->Q(Landroid/content/Context;)Ljava/lang/String;

    .line 19
    move-result-object v2

    .line 20
    :cond_1
    new-instance v7, Landroidx/media3/exoplayer/trackselection/n;

    .line 22
    invoke-direct {v7, p3, p4, v2}, Landroidx/media3/exoplayer/trackselection/n;-><init>(Landroidx/media3/exoplayer/trackselection/o$e;Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    new-instance v8, Landroidx/media3/exoplayer/trackselection/e;

    .line 27
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 30
    const/4 v4, 0x3

    .line 31
    move-object v3, p0

    .line 32
    move-object v5, p1

    .line 33
    move-object v6, p2

    .line 34
    invoke-direct/range {v3 .. v8}, Landroidx/media3/exoplayer/trackselection/o;->l0(ILandroidx/media3/exoplayer/trackselection/y$a;[[[ILandroidx/media3/exoplayer/trackselection/o$i$a;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 37
    move-result-object p1

    .line 38
    return-object p1
.end method

.method public l(Landroidx/media3/common/h;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->j:Landroidx/media3/common/h;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/media3/common/h;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/o;->j:Landroidx/media3/common/h;

    .line 12
    invoke-direct {p0}, Landroidx/media3/exoplayer/trackselection/o;->a0()V

    .line 15
    return-void
.end method

.method public m(Landroidx/media3/common/t4;)V
    .locals 3

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/media3/exoplayer/trackselection/o$e;

    .line 8
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/trackselection/o;->p0(Landroidx/media3/exoplayer/trackselection/o$e;)V

    .line 11
    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 13
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/o;->P()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/trackselection/o$e$a;-><init>(Landroidx/media3/exoplayer/trackselection/o$e;Landroidx/media3/exoplayer/trackselection/o$a;)V

    .line 21
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->m1(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 24
    invoke-virtual {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->a1()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 27
    move-result-object p1

    .line 28
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/trackselection/o;->p0(Landroidx/media3/exoplayer/trackselection/o$e;)V

    .line 31
    return-void
.end method

.method protected m0(Landroidx/media3/exoplayer/trackselection/y$a;[[[I[ILandroidx/media3/exoplayer/trackselection/o$e;Ljava/lang/String;)Landroid/util/Pair;
    .locals 9
    .param p5    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/trackselection/y$a;",
            "[[[I[I",
            "Landroidx/media3/exoplayer/trackselection/o$e;",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Landroidx/media3/exoplayer/trackselection/v$a;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p4, Landroidx/media3/common/t4;->w:Landroidx/media3/common/t4$b;

    .line 3
    iget v0, v0, Landroidx/media3/common/t4$b;->a:I

    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    return-object v2

    .line 10
    :cond_0
    iget-boolean v0, p4, Landroidx/media3/common/t4;->k:Z

    .line 12
    if-eqz v0, :cond_1

    .line 14
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->e:Landroid/content/Context;

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-static {v0}, Landroidx/media3/common/util/r1;->q0(Landroid/content/Context;)Landroid/graphics/Point;

    .line 21
    move-result-object v2

    .line 22
    :cond_1
    new-instance v7, Landroidx/media3/exoplayer/trackselection/j;

    .line 24
    invoke-direct {v7, p4, p5, p3, v2}, Landroidx/media3/exoplayer/trackselection/j;-><init>(Landroidx/media3/exoplayer/trackselection/o$e;Ljava/lang/String;[ILandroid/graphics/Point;)V

    .line 27
    new-instance v8, Landroidx/media3/exoplayer/trackselection/k;

    .line 29
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 32
    const/4 v4, 0x2

    .line 33
    move-object v3, p0

    .line 34
    move-object v5, p1

    .line 35
    move-object v6, p2

    .line 36
    invoke-direct/range {v3 .. v8}, Landroidx/media3/exoplayer/trackselection/o;->l0(ILandroidx/media3/exoplayer/trackselection/y$a;[[[ILandroidx/media3/exoplayer/trackselection/o$i$a;Ljava/util/Comparator;)Landroid/util/Pair;

    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method

.method public n0(Landroidx/media3/exoplayer/trackselection/o$e$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->a1()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/trackselection/o;->p0(Landroidx/media3/exoplayer/trackselection/o$e;)V

    .line 8
    return-void
.end method

.method public o0(Landroidx/media3/exoplayer/trackselection/o$f;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/media3/exoplayer/trackselection/o$f;->J0()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 4
    move-result-object p1

    .line 5
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/trackselection/o;->p0(Landroidx/media3/exoplayer/trackselection/o$e;)V

    .line 8
    return-void
.end method

.method protected final r(Landroidx/media3/exoplayer/trackselection/y$a;[[[I[ILandroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/o4;)Landroid/util/Pair;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/exoplayer/trackselection/y$a;",
            "[[[I[I",
            "Landroidx/media3/exoplayer/source/s0$b;",
            "Landroidx/media3/common/o4;",
            ")",
            "Landroid/util/Pair<",
            "[",
            "Landroidx/media3/exoplayer/k5;",
            "[",
            "Landroidx/media3/exoplayer/trackselection/v;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/o;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->h:Ljava/lang/Thread;

    .line 10
    iget-object v7, p0, Landroidx/media3/exoplayer/trackselection/o;->g:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 12
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->k:Ljava/lang/Boolean;

    .line 15
    if-nez v0, :cond_0

    .line 17
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->e:Landroid/content/Context;

    .line 19
    if-eqz v0, :cond_0

    .line 21
    invoke-static {v0}, Landroidx/media3/common/util/r1;->y1(Landroid/content/Context;)Z

    .line 24
    move-result v0

    .line 25
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 28
    move-result-object v0

    .line 29
    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->k:Ljava/lang/Boolean;

    .line 31
    :cond_0
    iget-boolean v0, v7, Landroidx/media3/exoplayer/trackselection/o$e;->I0:Z

    .line 33
    if-eqz v0, :cond_1

    .line 35
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 37
    const/16 v1, 0x20

    .line 39
    if-lt v0, v1, :cond_1

    .line 41
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->i:Landroidx/media3/exoplayer/util/n;

    .line 43
    if-nez v0, :cond_1

    .line 45
    new-instance v0, Landroidx/media3/exoplayer/util/n;

    .line 47
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/o;->e:Landroid/content/Context;

    .line 49
    new-instance v2, Landroidx/media3/exoplayer/trackselection/f;

    .line 51
    invoke-direct {v2, p0}, Landroidx/media3/exoplayer/trackselection/f;-><init>(Landroidx/media3/exoplayer/trackselection/o;)V

    .line 54
    iget-object v3, p0, Landroidx/media3/exoplayer/trackselection/o;->k:Ljava/lang/Boolean;

    .line 56
    invoke-direct {v0, v1, v2, v3}, Landroidx/media3/exoplayer/util/n;-><init>(Landroid/content/Context;Ljava/lang/Runnable;Ljava/lang/Boolean;)V

    .line 59
    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/o;->i:Landroidx/media3/exoplayer/util/n;

    .line 61
    :cond_1
    invoke-virtual {p1}, Landroidx/media3/exoplayer/trackselection/y$a;->d()I

    .line 64
    move-result v0

    .line 65
    new-array v3, v0, [Landroidx/media3/exoplayer/trackselection/v$a;

    .line 67
    invoke-static {p1, v7, v3}, Landroidx/media3/exoplayer/trackselection/o;->I(Landroidx/media3/exoplayer/trackselection/y$a;Landroidx/media3/common/t4;[Landroidx/media3/exoplayer/trackselection/v$a;)V

    .line 70
    invoke-static {p1, v7, v3}, Landroidx/media3/exoplayer/trackselection/o;->G(Landroidx/media3/exoplayer/trackselection/y$a;Landroidx/media3/exoplayer/trackselection/o$e;[Landroidx/media3/exoplayer/trackselection/v$a;)V

    .line 73
    invoke-static {p1, v7, v3}, Landroidx/media3/exoplayer/trackselection/o;->H(Landroidx/media3/exoplayer/trackselection/y$a;Landroidx/media3/exoplayer/trackselection/o$e;[Landroidx/media3/exoplayer/trackselection/v$a;)V

    .line 76
    move-object v2, p0

    .line 77
    move-object v4, p1

    .line 78
    move-object v5, p2

    .line 79
    move-object v6, p3

    .line 80
    invoke-virtual/range {v2 .. v7}, Landroidx/media3/exoplayer/trackselection/o;->f0([Landroidx/media3/exoplayer/trackselection/v$a;Landroidx/media3/exoplayer/trackselection/y$a;[[[I[ILandroidx/media3/exoplayer/trackselection/o$e;)V

    .line 83
    invoke-static {v4, v7, v3}, Landroidx/media3/exoplayer/trackselection/o;->I(Landroidx/media3/exoplayer/trackselection/y$a;Landroidx/media3/common/t4;[Landroidx/media3/exoplayer/trackselection/v$a;)V

    .line 86
    invoke-static {v4, v7, v3}, Landroidx/media3/exoplayer/trackselection/o;->G(Landroidx/media3/exoplayer/trackselection/y$a;Landroidx/media3/exoplayer/trackselection/o$e;[Landroidx/media3/exoplayer/trackselection/v$a;)V

    .line 89
    invoke-static {v4, v7, v3}, Landroidx/media3/exoplayer/trackselection/o;->H(Landroidx/media3/exoplayer/trackselection/y$a;Landroidx/media3/exoplayer/trackselection/o$e;[Landroidx/media3/exoplayer/trackselection/v$a;)V

    .line 92
    iget-object p1, v2, Landroidx/media3/exoplayer/trackselection/o;->f:Landroidx/media3/exoplayer/trackselection/v$b;

    .line 94
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/e0;->b()Landroidx/media3/exoplayer/upstream/d;

    .line 97
    move-result-object p2

    .line 98
    invoke-interface {p1, v3, p2, p4, p5}, Landroidx/media3/exoplayer/trackselection/v$b;->a([Landroidx/media3/exoplayer/trackselection/v$a;Landroidx/media3/exoplayer/upstream/d;Landroidx/media3/exoplayer/source/s0$b;Landroidx/media3/common/o4;)[Landroidx/media3/exoplayer/trackselection/v;

    .line 101
    move-result-object p1

    .line 102
    new-array p2, v0, [Landroidx/media3/exoplayer/k5;

    .line 104
    const/4 p3, 0x0

    .line 105
    :goto_0
    if-ge p3, v0, :cond_5

    .line 107
    invoke-virtual {v4, p3}, Landroidx/media3/exoplayer/trackselection/y$a;->g(I)I

    .line 110
    move-result p4

    .line 111
    invoke-virtual {v7, p3}, Landroidx/media3/exoplayer/trackselection/o$e;->Z(I)Z

    .line 114
    move-result p5

    .line 115
    if-nez p5, :cond_4

    .line 117
    iget-object p5, v7, Landroidx/media3/common/t4;->I:Lcom/google/common/collect/y6;

    .line 119
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    move-result-object p4

    .line 123
    invoke-virtual {p5, p4}, Lcom/google/common/collect/g6;->contains(Ljava/lang/Object;)Z

    .line 126
    move-result p4

    .line 127
    if-eqz p4, :cond_2

    .line 129
    goto :goto_1

    .line 130
    :cond_2
    invoke-virtual {v4, p3}, Landroidx/media3/exoplayer/trackselection/y$a;->g(I)I

    .line 133
    move-result p4

    .line 134
    const/4 p5, -0x2

    .line 135
    if-eq p4, p5, :cond_3

    .line 137
    aget-object p4, p1, p3

    .line 139
    if-eqz p4, :cond_4

    .line 141
    :cond_3
    sget-object p4, Landroidx/media3/exoplayer/k5;->c:Landroidx/media3/exoplayer/k5;

    .line 143
    goto :goto_2

    .line 144
    :cond_4
    :goto_1
    const/4 p4, 0x0

    .line 145
    :goto_2
    aput-object p4, p2, p3

    .line 147
    add-int/lit8 p3, p3, 0x1

    .line 149
    goto :goto_0

    .line 150
    :cond_5
    iget-boolean p3, v7, Landroidx/media3/exoplayer/trackselection/o$e;->K0:Z

    .line 152
    if-eqz p3, :cond_6

    .line 154
    invoke-static {v4, v5, p2, p1}, Landroidx/media3/exoplayer/trackselection/o;->Z(Landroidx/media3/exoplayer/trackselection/y$a;[[[I[Landroidx/media3/exoplayer/k5;[Landroidx/media3/exoplayer/trackselection/v;)V

    .line 157
    :cond_6
    iget-object p3, v7, Landroidx/media3/common/t4;->w:Landroidx/media3/common/t4$b;

    .line 159
    iget p3, p3, Landroidx/media3/common/t4$b;->a:I

    .line 161
    if-eqz p3, :cond_7

    .line 163
    invoke-static {v7, v4, v5, p2, p1}, Landroidx/media3/exoplayer/trackselection/o;->Y(Landroidx/media3/exoplayer/trackselection/o$e;Landroidx/media3/exoplayer/trackselection/y$a;[[[I[Landroidx/media3/exoplayer/k5;[Landroidx/media3/exoplayer/trackselection/v;)V

    .line 166
    :cond_7
    invoke-static {p2, p1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 169
    move-result-object p1

    .line 170
    return-object p1

    .line 171
    :catchall_0
    move-exception v0

    .line 172
    move-object v2, p0

    .line 173
    :goto_3
    move-object p1, v0

    .line 174
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 175
    throw p1

    .line 176
    :catchall_1
    move-exception v0

    .line 177
    goto :goto_3
.end method
