.class public final Landroidx/media3/common/n1$b;
.super Ljava/lang/Object;
.source "PlayerTransferState.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/n1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:Z

.field private b:I

.field private c:Z

.field private d:I

.field private e:J

.field private f:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/z0;",
            ">;"
        }
    .end annotation
.end field

.field private g:Landroidx/media3/common/l1;

.field private h:Landroidx/media3/common/t4;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Landroidx/media3/common/n1$b;->a:Z

    .line 4
    iput v0, p0, Landroidx/media3/common/n1$b;->b:I

    .line 5
    iput-boolean v0, p0, Landroidx/media3/common/n1$b;->c:Z

    .line 6
    iput v0, p0, Landroidx/media3/common/n1$b;->d:I

    const-wide/16 v0, 0x0

    .line 7
    iput-wide v0, p0, Landroidx/media3/common/n1$b;->e:J

    .line 8
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/n1$b;->f:Lcom/google/common/collect/k6;

    .line 9
    sget-object v0, Landroidx/media3/common/l1;->d:Landroidx/media3/common/l1;

    iput-object v0, p0, Landroidx/media3/common/n1$b;->g:Landroidx/media3/common/l1;

    .line 10
    sget-object v0, Landroidx/media3/common/t4;->J:Landroidx/media3/common/t4;

    iput-object v0, p0, Landroidx/media3/common/n1$b;->h:Landroidx/media3/common/t4;

    return-void
.end method

.method private constructor <init>(Landroidx/media3/common/n1;)V
    .locals 2

    .prologue
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    invoke-static {p1}, Landroidx/media3/common/n1;->a(Landroidx/media3/common/n1;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/common/n1$b;->a:Z

    .line 13
    invoke-static {p1}, Landroidx/media3/common/n1;->b(Landroidx/media3/common/n1;)I

    move-result v0

    iput v0, p0, Landroidx/media3/common/n1$b;->b:I

    .line 14
    invoke-static {p1}, Landroidx/media3/common/n1;->c(Landroidx/media3/common/n1;)Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/common/n1$b;->c:Z

    .line 15
    invoke-static {p1}, Landroidx/media3/common/n1;->d(Landroidx/media3/common/n1;)I

    move-result v0

    iput v0, p0, Landroidx/media3/common/n1$b;->d:I

    .line 16
    invoke-static {p1}, Landroidx/media3/common/n1;->e(Landroidx/media3/common/n1;)J

    move-result-wide v0

    iput-wide v0, p0, Landroidx/media3/common/n1$b;->e:J

    .line 17
    invoke-static {p1}, Landroidx/media3/common/n1;->f(Landroidx/media3/common/n1;)Lcom/google/common/collect/k6;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/n1$b;->f:Lcom/google/common/collect/k6;

    .line 18
    invoke-static {p1}, Landroidx/media3/common/n1;->g(Landroidx/media3/common/n1;)Landroidx/media3/common/l1;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/n1$b;->g:Landroidx/media3/common/l1;

    .line 19
    invoke-static {p1}, Landroidx/media3/common/n1;->h(Landroidx/media3/common/n1;)Landroidx/media3/common/t4;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/common/n1$b;->h:Landroidx/media3/common/t4;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/n1;Landroidx/media3/common/n1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/n1$b;-><init>(Landroidx/media3/common/n1;)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/common/n1$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/n1$b;->b:I

    .line 3
    return p0
.end method

.method static synthetic b(Landroidx/media3/common/n1$b;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/n1$b;->c:Z

    .line 3
    return p0
.end method

.method static synthetic c(Landroidx/media3/common/n1$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/n1$b;->d:I

    .line 3
    return p0
.end method

.method static synthetic d(Landroidx/media3/common/n1$b;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/n1$b;->e:J

    .line 3
    return-wide v0
.end method

.method static synthetic e(Landroidx/media3/common/n1$b;)Lcom/google/common/collect/k6;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/n1$b;->f:Lcom/google/common/collect/k6;

    .line 3
    return-object p0
.end method

.method static synthetic f(Landroidx/media3/common/n1$b;)Landroidx/media3/common/l1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/n1$b;->g:Landroidx/media3/common/l1;

    .line 3
    return-object p0
.end method

.method static synthetic g(Landroidx/media3/common/n1$b;)Landroidx/media3/common/t4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/n1$b;->h:Landroidx/media3/common/t4;

    .line 3
    return-object p0
.end method

.method static synthetic h(Landroidx/media3/common/n1$b;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/n1$b;->a:Z

    .line 3
    return p0
.end method


# virtual methods
.method public i()Landroidx/media3/common/n1;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/n1;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/common/n1;-><init>(Landroidx/media3/common/n1$b;Landroidx/media3/common/n1$a;)V

    .line 7
    return-object v0
.end method

.method public j(I)Landroidx/media3/common/n1$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/n1$b;->d:I

    .line 3
    return-object p0
.end method

.method public k(J)Landroidx/media3/common/n1$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/common/n1$b;->e:J

    .line 3
    return-object p0
.end method

.method public l(Ljava/util/List;)Landroidx/media3/common/n1$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/z0;",
            ">;)",
            "Landroidx/media3/common/n1$b;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/media3/common/n1$b;->f:Lcom/google/common/collect/k6;

    .line 7
    return-object p0
.end method

.method public m(Z)Landroidx/media3/common/n1$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/n1$b;->a:Z

    .line 3
    return-object p0
.end method

.method public n(Landroidx/media3/common/l1;)Landroidx/media3/common/n1$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Landroidx/media3/common/n1$b;->g:Landroidx/media3/common/l1;

    .line 6
    return-object p0
.end method

.method public o(I)Landroidx/media3/common/n1$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/n1$b;->b:I

    .line 3
    return-object p0
.end method

.method public p(Z)Landroidx/media3/common/n1$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/n1$b;->c:Z

    .line 3
    return-object p0
.end method

.method public q(Landroidx/media3/common/t4;)Landroidx/media3/common/n1$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Landroidx/media3/common/n1$b;->h:Landroidx/media3/common/t4;

    .line 6
    return-object p0
.end method
