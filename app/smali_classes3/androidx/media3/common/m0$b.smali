.class public final Landroidx/media3/common/m0$b;
.super Ljava/lang/Object;
.source "Format.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/m0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private A:I

.field private B:F

.field private C:[B
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private D:I

.field private E:Landroidx/media3/common/a0;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private F:I

.field private G:I

.field private H:I

.field private I:I

.field private J:I

.field private K:I

.field private L:I

.field private M:I
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation
.end field

.field private N:I

.field private O:I

.field private P:I

.field private a:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private b:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroidx/media3/common/y0;",
            ">;"
        }
    .end annotation
.end field

.field private d:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private k:Landroidx/media3/common/g1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private l:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private m:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private n:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private o:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p:I

.field private q:I

.field private r:Ljava/util/List;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[B>;"
        }
    .end annotation
.end field

.field private s:Landroidx/media3/common/DrmInitData;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private t:J

.field private u:Z

.field private v:I

.field private w:I

.field private x:I

.field private y:I

.field private z:F


# direct methods
.method public constructor <init>()V
    .locals 3

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/m0$b;->c:Ljava/util/List;

    const/4 v0, -0x1

    .line 4
    iput v0, p0, Landroidx/media3/common/m0$b;->h:I

    .line 5
    iput v0, p0, Landroidx/media3/common/m0$b;->i:I

    .line 6
    iput v0, p0, Landroidx/media3/common/m0$b;->p:I

    .line 7
    iput v0, p0, Landroidx/media3/common/m0$b;->q:I

    const-wide v1, 0x7fffffffffffffffL

    .line 8
    iput-wide v1, p0, Landroidx/media3/common/m0$b;->t:J

    .line 9
    iput v0, p0, Landroidx/media3/common/m0$b;->v:I

    .line 10
    iput v0, p0, Landroidx/media3/common/m0$b;->w:I

    .line 11
    iput v0, p0, Landroidx/media3/common/m0$b;->x:I

    .line 12
    iput v0, p0, Landroidx/media3/common/m0$b;->y:I

    const/high16 v1, -0x40800000    # -1.0f

    .line 13
    iput v1, p0, Landroidx/media3/common/m0$b;->z:F

    const/high16 v1, 0x3f800000    # 1.0f

    .line 14
    iput v1, p0, Landroidx/media3/common/m0$b;->B:F

    .line 15
    iput v0, p0, Landroidx/media3/common/m0$b;->D:I

    .line 16
    iput v0, p0, Landroidx/media3/common/m0$b;->F:I

    .line 17
    iput v0, p0, Landroidx/media3/common/m0$b;->G:I

    .line 18
    iput v0, p0, Landroidx/media3/common/m0$b;->H:I

    .line 19
    iput v0, p0, Landroidx/media3/common/m0$b;->I:I

    .line 20
    iput v0, p0, Landroidx/media3/common/m0$b;->L:I

    const/4 v1, 0x1

    .line 21
    iput v1, p0, Landroidx/media3/common/m0$b;->M:I

    .line 22
    iput v0, p0, Landroidx/media3/common/m0$b;->N:I

    .line 23
    iput v0, p0, Landroidx/media3/common/m0$b;->O:I

    const/4 v0, 0x0

    .line 24
    iput v0, p0, Landroidx/media3/common/m0$b;->P:I

    .line 25
    iput v0, p0, Landroidx/media3/common/m0$b;->g:I

    return-void
.end method

.method private constructor <init>(Landroidx/media3/common/m0;)V
    .locals 2

    .prologue
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    iget-object v0, p1, Landroidx/media3/common/m0;->a:Ljava/lang/String;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->a:Ljava/lang/String;

    .line 28
    iget-object v0, p1, Landroidx/media3/common/m0;->b:Ljava/lang/String;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->b:Ljava/lang/String;

    .line 29
    iget-object v0, p1, Landroidx/media3/common/m0;->c:Ljava/util/List;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->c:Ljava/util/List;

    .line 30
    iget-object v0, p1, Landroidx/media3/common/m0;->d:Ljava/lang/String;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->d:Ljava/lang/String;

    .line 31
    iget v0, p1, Landroidx/media3/common/m0;->e:I

    iput v0, p0, Landroidx/media3/common/m0$b;->e:I

    .line 32
    iget v0, p1, Landroidx/media3/common/m0;->f:I

    iput v0, p0, Landroidx/media3/common/m0$b;->f:I

    .line 33
    iget v0, p1, Landroidx/media3/common/m0;->h:I

    iput v0, p0, Landroidx/media3/common/m0$b;->h:I

    .line 34
    iget v0, p1, Landroidx/media3/common/m0;->i:I

    iput v0, p0, Landroidx/media3/common/m0$b;->i:I

    .line 35
    iget-object v0, p1, Landroidx/media3/common/m0;->k:Ljava/lang/String;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->j:Ljava/lang/String;

    .line 36
    iget-object v0, p1, Landroidx/media3/common/m0;->l:Landroidx/media3/common/g1;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->k:Landroidx/media3/common/g1;

    .line 37
    iget-object v0, p1, Landroidx/media3/common/m0;->m:Ljava/lang/Object;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->l:Ljava/lang/Object;

    .line 38
    iget-object v0, p1, Landroidx/media3/common/m0;->n:Ljava/lang/String;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->m:Ljava/lang/String;

    .line 39
    iget-object v0, p1, Landroidx/media3/common/m0;->o:Ljava/lang/String;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->n:Ljava/lang/String;

    .line 40
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->o:Ljava/lang/String;

    .line 41
    iget v0, p1, Landroidx/media3/common/m0;->q:I

    iput v0, p0, Landroidx/media3/common/m0$b;->p:I

    .line 42
    iget v0, p1, Landroidx/media3/common/m0;->r:I

    iput v0, p0, Landroidx/media3/common/m0$b;->q:I

    .line 43
    iget-object v0, p1, Landroidx/media3/common/m0;->s:Ljava/util/List;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->r:Ljava/util/List;

    .line 44
    iget-object v0, p1, Landroidx/media3/common/m0;->t:Landroidx/media3/common/DrmInitData;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->s:Landroidx/media3/common/DrmInitData;

    .line 45
    iget-wide v0, p1, Landroidx/media3/common/m0;->u:J

    iput-wide v0, p0, Landroidx/media3/common/m0$b;->t:J

    .line 46
    iget-boolean v0, p1, Landroidx/media3/common/m0;->v:Z

    iput-boolean v0, p0, Landroidx/media3/common/m0$b;->u:Z

    .line 47
    iget v0, p1, Landroidx/media3/common/m0;->w:I

    iput v0, p0, Landroidx/media3/common/m0$b;->v:I

    .line 48
    iget v0, p1, Landroidx/media3/common/m0;->x:I

    iput v0, p0, Landroidx/media3/common/m0$b;->w:I

    .line 49
    iget v0, p1, Landroidx/media3/common/m0;->y:I

    iput v0, p0, Landroidx/media3/common/m0$b;->x:I

    .line 50
    iget v0, p1, Landroidx/media3/common/m0;->z:I

    iput v0, p0, Landroidx/media3/common/m0$b;->y:I

    .line 51
    iget v0, p1, Landroidx/media3/common/m0;->A:F

    iput v0, p0, Landroidx/media3/common/m0$b;->z:F

    .line 52
    iget v0, p1, Landroidx/media3/common/m0;->B:I

    iput v0, p0, Landroidx/media3/common/m0$b;->A:I

    .line 53
    iget v0, p1, Landroidx/media3/common/m0;->C:F

    iput v0, p0, Landroidx/media3/common/m0$b;->B:F

    .line 54
    iget-object v0, p1, Landroidx/media3/common/m0;->D:[B

    iput-object v0, p0, Landroidx/media3/common/m0$b;->C:[B

    .line 55
    iget v0, p1, Landroidx/media3/common/m0;->E:I

    iput v0, p0, Landroidx/media3/common/m0$b;->D:I

    .line 56
    iget-object v0, p1, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    iput-object v0, p0, Landroidx/media3/common/m0$b;->E:Landroidx/media3/common/a0;

    .line 57
    iget v0, p1, Landroidx/media3/common/m0;->G:I

    iput v0, p0, Landroidx/media3/common/m0$b;->F:I

    .line 58
    iget v0, p1, Landroidx/media3/common/m0;->H:I

    iput v0, p0, Landroidx/media3/common/m0$b;->G:I

    .line 59
    iget v0, p1, Landroidx/media3/common/m0;->I:I

    iput v0, p0, Landroidx/media3/common/m0$b;->H:I

    .line 60
    iget v0, p1, Landroidx/media3/common/m0;->J:I

    iput v0, p0, Landroidx/media3/common/m0$b;->I:I

    .line 61
    iget v0, p1, Landroidx/media3/common/m0;->K:I

    iput v0, p0, Landroidx/media3/common/m0$b;->J:I

    .line 62
    iget v0, p1, Landroidx/media3/common/m0;->L:I

    iput v0, p0, Landroidx/media3/common/m0$b;->K:I

    .line 63
    iget v0, p1, Landroidx/media3/common/m0;->M:I

    iput v0, p0, Landroidx/media3/common/m0$b;->L:I

    .line 64
    iget v0, p1, Landroidx/media3/common/m0;->N:I

    iput v0, p0, Landroidx/media3/common/m0$b;->M:I

    .line 65
    iget v0, p1, Landroidx/media3/common/m0;->O:I

    iput v0, p0, Landroidx/media3/common/m0$b;->N:I

    .line 66
    iget v0, p1, Landroidx/media3/common/m0;->P:I

    iput v0, p0, Landroidx/media3/common/m0$b;->O:I

    .line 67
    iget p1, p1, Landroidx/media3/common/m0;->Q:I

    iput p1, p0, Landroidx/media3/common/m0$b;->P:I

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/m0;Landroidx/media3/common/m0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/m0$b;-><init>(Landroidx/media3/common/m0;)V

    return-void
.end method

.method static synthetic A(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->G:I

    .line 3
    return p0
.end method

.method static synthetic B(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->H:I

    .line 3
    return p0
.end method

.method static synthetic C(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->I:I

    .line 3
    return p0
.end method

.method static synthetic D(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->J:I

    .line 3
    return p0
.end method

.method static synthetic E(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->K:I

    .line 3
    return p0
.end method

.method static synthetic F(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->L:I

    .line 3
    return p0
.end method

.method static synthetic G(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->M:I

    .line 3
    return p0
.end method

.method static synthetic H(Landroidx/media3/common/m0$b;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->d:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic I(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->N:I

    .line 3
    return p0
.end method

.method static synthetic J(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->O:I

    .line 3
    return p0
.end method

.method static synthetic K(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->P:I

    .line 3
    return p0
.end method

.method static synthetic L(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->e:I

    .line 3
    return p0
.end method

.method static synthetic M(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->g:I

    .line 3
    return p0
.end method

.method static synthetic N(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->f:I

    .line 3
    return p0
.end method

.method static synthetic O(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->h:I

    .line 3
    return p0
.end method

.method static synthetic P(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->i:I

    .line 3
    return p0
.end method

.method static synthetic a(Landroidx/media3/common/m0$b;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->c:Ljava/util/List;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/common/m0$b;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->j:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/common/m0$b;)Landroidx/media3/common/g1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->k:Landroidx/media3/common/g1;

    .line 3
    return-object p0
.end method

.method static synthetic d(Landroidx/media3/common/m0$b;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->l:Ljava/lang/Object;

    .line 3
    return-object p0
.end method

.method static synthetic e(Landroidx/media3/common/m0$b;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->m:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic f(Landroidx/media3/common/m0$b;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->n:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic g(Landroidx/media3/common/m0$b;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->o:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic h(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->p:I

    .line 3
    return p0
.end method

.method static synthetic i(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->q:I

    .line 3
    return p0
.end method

.method static synthetic j(Landroidx/media3/common/m0$b;)Ljava/util/List;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->r:Ljava/util/List;

    .line 3
    return-object p0
.end method

.method static synthetic k(Landroidx/media3/common/m0$b;)Landroidx/media3/common/DrmInitData;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->s:Landroidx/media3/common/DrmInitData;

    .line 3
    return-object p0
.end method

.method static synthetic l(Landroidx/media3/common/m0$b;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->b:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic m(Landroidx/media3/common/m0$b;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/m0$b;->t:J

    .line 3
    return-wide v0
.end method

.method static synthetic n(Landroidx/media3/common/m0$b;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/m0$b;->u:Z

    .line 3
    return p0
.end method

.method static synthetic o(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->v:I

    .line 3
    return p0
.end method

.method static synthetic p(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->w:I

    .line 3
    return p0
.end method

.method static synthetic q(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->x:I

    .line 3
    return p0
.end method

.method static synthetic r(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->y:I

    .line 3
    return p0
.end method

.method static synthetic s(Landroidx/media3/common/m0$b;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->z:F

    .line 3
    return p0
.end method

.method static synthetic t(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->A:I

    .line 3
    return p0
.end method

.method static synthetic u(Landroidx/media3/common/m0$b;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->B:F

    .line 3
    return p0
.end method

.method static synthetic v(Landroidx/media3/common/m0$b;)[B
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->C:[B

    .line 3
    return-object p0
.end method

.method static synthetic w(Landroidx/media3/common/m0$b;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->a:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic x(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->D:I

    .line 3
    return p0
.end method

.method static synthetic y(Landroidx/media3/common/m0$b;)Landroidx/media3/common/a0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/m0$b;->E:Landroidx/media3/common/a0;

    .line 3
    return-object p0
.end method

.method static synthetic z(Landroidx/media3/common/m0$b;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/m0$b;->F:I

    .line 3
    return p0
.end method


# virtual methods
.method public A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/common/h1;->x(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/media3/common/m0$b;->o:Ljava/lang/String;

    .line 7
    return-object p0
.end method

.method public B0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->H:I

    .line 3
    return-object p0
.end method

.method public C0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->e:I

    .line 3
    return-object p0
.end method

.method public D0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->D:I

    .line 3
    return-object p0
.end method

.method public E0(J)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/common/m0$b;->t:J

    .line 3
    return-object p0
.end method

.method public F0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->N:I

    .line 3
    return-object p0
.end method

.method public G0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->O:I

    .line 3
    return-object p0
.end method

.method public H0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->v:I

    .line 3
    return-object p0
.end method

.method public Q()Landroidx/media3/common/m0;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/m0;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/common/m0;-><init>(Landroidx/media3/common/m0$b;Landroidx/media3/common/m0$a;)V

    .line 7
    return-object v0
.end method

.method public R(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->L:I

    .line 3
    return-object p0
.end method

.method public S(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->g:I

    .line 3
    return-object p0
.end method

.method public T(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->h:I

    .line 3
    return-object p0
.end method

.method public U(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->G:I

    .line 3
    return-object p0
.end method

.method public V(Ljava/lang/String;)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/m0$b;->j:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public W(Landroidx/media3/common/a0;)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # Landroidx/media3/common/a0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/m0$b;->E:Landroidx/media3/common/a0;

    .line 3
    return-object p0
.end method

.method public X(Ljava/lang/String;)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/common/h1;->x(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/media3/common/m0$b;->n:Ljava/lang/String;

    .line 7
    return-object p0
.end method

.method public Y(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->P:I

    .line 3
    return-object p0
.end method

.method public Z(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->M:I

    .line 3
    return-object p0
.end method

.method public a0(Ljava/lang/Object;)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/m0$b;->l:Ljava/lang/Object;

    .line 3
    return-object p0
.end method

.method public b0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->y:I

    .line 3
    return-object p0
.end method

.method public c0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->x:I

    .line 3
    return-object p0
.end method

.method public d0(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # Landroidx/media3/common/DrmInitData;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/m0$b;->s:Landroidx/media3/common/DrmInitData;

    .line 3
    return-object p0
.end method

.method public e0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->J:I

    .line 3
    return-object p0
.end method

.method public f0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->K:I

    .line 3
    return-object p0
.end method

.method public g0(F)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->z:F

    .line 3
    return-object p0
.end method

.method public h0(Z)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/m0$b;->u:Z

    .line 3
    return-object p0
.end method

.method public i0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->w:I

    .line 3
    return-object p0
.end method

.method public j0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/media3/common/m0$b;->a:Ljava/lang/String;

    .line 7
    return-object p0
.end method

.method public k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/m0$b;->a:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public l0(Ljava/util/List;)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[B>;)",
            "Landroidx/media3/common/m0$b;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/m0$b;->r:Ljava/util/List;

    .line 3
    return-object p0
.end method

.method public m0(Ljava/lang/String;)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/m0$b;->b:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public n0(Ljava/util/List;)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/y0;",
            ">;)",
            "Landroidx/media3/common/m0$b;"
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
    iput-object p1, p0, Landroidx/media3/common/m0$b;->c:Ljava/util/List;

    .line 7
    return-object p0
.end method

.method public o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/m0$b;->d:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public p0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->p:I

    .line 3
    return-object p0
.end method

.method public q0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->q:I

    .line 3
    return-object p0
.end method

.method public r0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->F:I

    .line 3
    return-object p0
.end method

.method public s0(Landroidx/media3/common/g1;)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # Landroidx/media3/common/g1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/m0$b;->k:Landroidx/media3/common/g1;

    .line 3
    return-object p0
.end method

.method public t0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->I:I

    .line 3
    return-object p0
.end method

.method public u0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->i:I

    .line 3
    return-object p0
.end method

.method public v0(F)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->B:F

    .line 3
    return-object p0
.end method

.method public w0(Ljava/lang/String;)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/media3/common/util/h1;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/m0$b;->m:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public x0([B)Landroidx/media3/common/m0$b;
    .locals 0
    .param p1    # [B
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/m0$b;->C:[B

    .line 3
    return-object p0
.end method

.method public y0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->f:I

    .line 3
    return-object p0
.end method

.method public z0(I)Landroidx/media3/common/m0$b;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/m0$b;->A:I

    .line 3
    return-object p0
.end method
