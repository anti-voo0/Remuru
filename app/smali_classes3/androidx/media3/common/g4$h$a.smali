.class public final Landroidx/media3/common/g4$h$a;
.super Ljava/lang/Object;
.source "SimpleBasePlayer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/g4$h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private A:Lcom/google/common/collect/k6;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/common/g4$c;",
            ">;"
        }
    .end annotation
.end field

.field private B:Landroidx/media3/common/o4;

.field private C:Landroidx/media3/common/x4;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private D:Landroidx/media3/common/f1;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private E:Landroidx/media3/common/f1;

.field private F:I

.field private G:I

.field private H:I

.field private I:Ljava/lang/Long;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private J:Landroidx/media3/common/g4$g;

.field private K:Ljava/lang/Long;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private L:Landroidx/media3/common/g4$g;

.field private M:Landroidx/media3/common/g4$g;

.field private N:Landroidx/media3/common/g4$g;

.field private O:Landroidx/media3/common/g4$g;

.field private P:Z

.field private Q:I

.field private R:J

.field private a:Landroidx/media3/common/m1$c;

.field private b:Z

.field private c:I

.field private d:I

.field private e:I

.field private f:Landroidx/media3/common/PlaybackException;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private g:I

.field private h:Z

.field private i:Z

.field private j:J

.field private k:J

.field private l:J

.field private m:Landroidx/media3/common/l1;

.field private n:Landroidx/media3/common/t4;

.field private o:Landroidx/media3/common/h;

.field private p:I

.field private q:F

.field private r:F

.field private s:Landroidx/media3/common/b5;

.field private t:Landroidx/media3/common/text/e;

.field private u:Landroidx/media3/common/e0;

.field private v:I

.field private w:Z

.field private x:Landroidx/media3/common/util/v0;

.field private y:Z

.field private z:Landroidx/media3/common/g1;


# direct methods
.method public constructor <init>()V
    .locals 6

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    sget-object v0, Landroidx/media3/common/m1$c;->b:Landroidx/media3/common/m1$c;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->a:Landroidx/media3/common/m1$c;

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->b:Z

    const/4 v1, 0x1

    .line 5
    iput v1, p0, Landroidx/media3/common/g4$h$a;->c:I

    .line 6
    iput v1, p0, Landroidx/media3/common/g4$h$a;->d:I

    .line 7
    iput v0, p0, Landroidx/media3/common/g4$h$a;->e:I

    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Landroidx/media3/common/g4$h$a;->f:Landroidx/media3/common/PlaybackException;

    .line 9
    iput v0, p0, Landroidx/media3/common/g4$h$a;->g:I

    .line 10
    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->h:Z

    .line 11
    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->i:Z

    const-wide/16 v2, 0x1388

    .line 12
    iput-wide v2, p0, Landroidx/media3/common/g4$h$a;->j:J

    const-wide/16 v2, 0x3a98

    .line 13
    iput-wide v2, p0, Landroidx/media3/common/g4$h$a;->k:J

    const-wide/16 v2, 0xbb8

    .line 14
    iput-wide v2, p0, Landroidx/media3/common/g4$h$a;->l:J

    .line 15
    sget-object v2, Landroidx/media3/common/l1;->d:Landroidx/media3/common/l1;

    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->m:Landroidx/media3/common/l1;

    .line 16
    sget-object v2, Landroidx/media3/common/t4;->J:Landroidx/media3/common/t4;

    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->n:Landroidx/media3/common/t4;

    .line 17
    sget-object v2, Landroidx/media3/common/h;->i:Landroidx/media3/common/h;

    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->o:Landroidx/media3/common/h;

    .line 18
    iput v0, p0, Landroidx/media3/common/g4$h$a;->p:I

    const/high16 v2, 0x3f800000    # 1.0f

    .line 19
    iput v2, p0, Landroidx/media3/common/g4$h$a;->q:F

    .line 20
    iput v2, p0, Landroidx/media3/common/g4$h$a;->r:F

    .line 21
    sget-object v2, Landroidx/media3/common/b5;->h:Landroidx/media3/common/b5;

    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->s:Landroidx/media3/common/b5;

    .line 22
    sget-object v2, Landroidx/media3/common/text/e;->d:Landroidx/media3/common/text/e;

    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->t:Landroidx/media3/common/text/e;

    .line 23
    sget-object v2, Landroidx/media3/common/e0;->g:Landroidx/media3/common/e0;

    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->u:Landroidx/media3/common/e0;

    .line 24
    iput v0, p0, Landroidx/media3/common/g4$h$a;->v:I

    .line 25
    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->w:Z

    .line 26
    sget-object v2, Landroidx/media3/common/util/v0;->c:Landroidx/media3/common/util/v0;

    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->x:Landroidx/media3/common/util/v0;

    .line 27
    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->y:Z

    .line 28
    new-instance v2, Landroidx/media3/common/g1;

    new-array v3, v0, [Landroidx/media3/common/g1$a;

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct {v2, v4, v5, v3}, Landroidx/media3/common/g1;-><init>(J[Landroidx/media3/common/g1$a;)V

    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->z:Landroidx/media3/common/g1;

    .line 29
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    move-result-object v2

    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->A:Lcom/google/common/collect/k6;

    .line 30
    sget-object v2, Landroidx/media3/common/o4;->a:Landroidx/media3/common/o4;

    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->B:Landroidx/media3/common/o4;

    .line 31
    iput-object v1, p0, Landroidx/media3/common/g4$h$a;->C:Landroidx/media3/common/x4;

    .line 32
    iput-object v1, p0, Landroidx/media3/common/g4$h$a;->D:Landroidx/media3/common/f1;

    .line 33
    sget-object v2, Landroidx/media3/common/f1;->Z0:Landroidx/media3/common/f1;

    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->E:Landroidx/media3/common/f1;

    const/4 v2, -0x1

    .line 34
    iput v2, p0, Landroidx/media3/common/g4$h$a;->F:I

    .line 35
    iput v2, p0, Landroidx/media3/common/g4$h$a;->G:I

    .line 36
    iput v2, p0, Landroidx/media3/common/g4$h$a;->H:I

    .line 37
    iput-object v1, p0, Landroidx/media3/common/g4$h$a;->I:Ljava/lang/Long;

    .line 38
    new-instance v2, Landroidx/media3/common/i4;

    invoke-direct {v2, v4, v5}, Landroidx/media3/common/i4;-><init>(J)V

    .line 39
    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->J:Landroidx/media3/common/g4$g;

    .line 40
    iput-object v1, p0, Landroidx/media3/common/g4$h$a;->K:Ljava/lang/Long;

    .line 41
    sget-object v1, Landroidx/media3/common/g4$g;->a:Landroidx/media3/common/g4$g;

    iput-object v1, p0, Landroidx/media3/common/g4$h$a;->L:Landroidx/media3/common/g4$g;

    .line 42
    new-instance v2, Landroidx/media3/common/i4;

    invoke-direct {v2, v4, v5}, Landroidx/media3/common/i4;-><init>(J)V

    .line 43
    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->M:Landroidx/media3/common/g4$g;

    .line 44
    iput-object v1, p0, Landroidx/media3/common/g4$h$a;->N:Landroidx/media3/common/g4$g;

    .line 45
    iput-object v1, p0, Landroidx/media3/common/g4$h$a;->O:Landroidx/media3/common/g4$g;

    .line 46
    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->P:Z

    const/4 v0, 0x5

    .line 47
    iput v0, p0, Landroidx/media3/common/g4$h$a;->Q:I

    const-wide/16 v0, 0x0

    .line 48
    iput-wide v0, p0, Landroidx/media3/common/g4$h$a;->R:J

    return-void
.end method

.method private constructor <init>(Landroidx/media3/common/g4$h;)V
    .locals 3

    .prologue
    .line 49
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 50
    iget-object v0, p1, Landroidx/media3/common/g4$h;->a:Landroidx/media3/common/m1$c;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->a:Landroidx/media3/common/m1$c;

    .line 51
    iget-boolean v0, p1, Landroidx/media3/common/g4$h;->b:Z

    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->b:Z

    .line 52
    iget v0, p1, Landroidx/media3/common/g4$h;->c:I

    iput v0, p0, Landroidx/media3/common/g4$h$a;->c:I

    .line 53
    iget v0, p1, Landroidx/media3/common/g4$h;->d:I

    iput v0, p0, Landroidx/media3/common/g4$h$a;->d:I

    .line 54
    iget v0, p1, Landroidx/media3/common/g4$h;->e:I

    iput v0, p0, Landroidx/media3/common/g4$h$a;->e:I

    .line 55
    iget-object v0, p1, Landroidx/media3/common/g4$h;->f:Landroidx/media3/common/PlaybackException;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->f:Landroidx/media3/common/PlaybackException;

    .line 56
    iget v0, p1, Landroidx/media3/common/g4$h;->g:I

    iput v0, p0, Landroidx/media3/common/g4$h$a;->g:I

    .line 57
    iget-boolean v0, p1, Landroidx/media3/common/g4$h;->h:Z

    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->h:Z

    .line 58
    iget-boolean v0, p1, Landroidx/media3/common/g4$h;->i:Z

    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->i:Z

    .line 59
    iget-wide v0, p1, Landroidx/media3/common/g4$h;->j:J

    iput-wide v0, p0, Landroidx/media3/common/g4$h$a;->j:J

    .line 60
    iget-wide v0, p1, Landroidx/media3/common/g4$h;->k:J

    iput-wide v0, p0, Landroidx/media3/common/g4$h$a;->k:J

    .line 61
    iget-wide v0, p1, Landroidx/media3/common/g4$h;->l:J

    iput-wide v0, p0, Landroidx/media3/common/g4$h$a;->l:J

    .line 62
    iget-object v0, p1, Landroidx/media3/common/g4$h;->m:Landroidx/media3/common/l1;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->m:Landroidx/media3/common/l1;

    .line 63
    iget-object v0, p1, Landroidx/media3/common/g4$h;->n:Landroidx/media3/common/t4;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->n:Landroidx/media3/common/t4;

    .line 64
    iget-object v0, p1, Landroidx/media3/common/g4$h;->o:Landroidx/media3/common/h;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->o:Landroidx/media3/common/h;

    .line 65
    iget v0, p1, Landroidx/media3/common/g4$h;->p:I

    iput v0, p0, Landroidx/media3/common/g4$h$a;->p:I

    .line 66
    iget v0, p1, Landroidx/media3/common/g4$h;->q:F

    iput v0, p0, Landroidx/media3/common/g4$h$a;->q:F

    .line 67
    iget v0, p1, Landroidx/media3/common/g4$h;->r:F

    iput v0, p0, Landroidx/media3/common/g4$h$a;->r:F

    .line 68
    iget-object v0, p1, Landroidx/media3/common/g4$h;->s:Landroidx/media3/common/b5;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->s:Landroidx/media3/common/b5;

    .line 69
    iget-object v0, p1, Landroidx/media3/common/g4$h;->t:Landroidx/media3/common/text/e;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->t:Landroidx/media3/common/text/e;

    .line 70
    iget-object v0, p1, Landroidx/media3/common/g4$h;->u:Landroidx/media3/common/e0;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->u:Landroidx/media3/common/e0;

    .line 71
    iget v0, p1, Landroidx/media3/common/g4$h;->v:I

    iput v0, p0, Landroidx/media3/common/g4$h$a;->v:I

    .line 72
    iget-boolean v0, p1, Landroidx/media3/common/g4$h;->w:Z

    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->w:Z

    .line 73
    iget-object v0, p1, Landroidx/media3/common/g4$h;->x:Landroidx/media3/common/util/v0;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->x:Landroidx/media3/common/util/v0;

    .line 74
    iget-boolean v0, p1, Landroidx/media3/common/g4$h;->y:Z

    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->y:Z

    .line 75
    iget-object v0, p1, Landroidx/media3/common/g4$h;->z:Landroidx/media3/common/g1;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->z:Landroidx/media3/common/g1;

    .line 76
    iget-object v0, p1, Landroidx/media3/common/g4$h;->A:Landroidx/media3/common/o4;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->B:Landroidx/media3/common/o4;

    .line 77
    instance-of v1, v0, Landroidx/media3/common/g4$f;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 78
    check-cast v0, Landroidx/media3/common/g4$f;

    invoke-static {v0}, Landroidx/media3/common/g4$f;->D(Landroidx/media3/common/g4$f;)Lcom/google/common/collect/k6;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->A:Lcom/google/common/collect/k6;

    goto :goto_1

    .line 79
    :cond_0
    iget-object v0, p1, Landroidx/media3/common/g4$h;->B:Landroidx/media3/common/x4;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->C:Landroidx/media3/common/x4;

    .line 80
    invoke-static {p1}, Landroidx/media3/common/g4$h;->a(Landroidx/media3/common/g4$h;)Z

    move-result v0

    if-eqz v0, :cond_1

    move-object v0, v2

    goto :goto_0

    :cond_1
    iget-object v0, p1, Landroidx/media3/common/g4$h;->C:Landroidx/media3/common/f1;

    :goto_0
    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->D:Landroidx/media3/common/f1;

    .line 81
    :goto_1
    iget-object v0, p1, Landroidx/media3/common/g4$h;->D:Landroidx/media3/common/f1;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->E:Landroidx/media3/common/f1;

    .line 82
    iget v0, p1, Landroidx/media3/common/g4$h;->E:I

    iput v0, p0, Landroidx/media3/common/g4$h$a;->F:I

    .line 83
    iget v0, p1, Landroidx/media3/common/g4$h;->F:I

    iput v0, p0, Landroidx/media3/common/g4$h$a;->G:I

    .line 84
    iget v0, p1, Landroidx/media3/common/g4$h;->G:I

    iput v0, p0, Landroidx/media3/common/g4$h$a;->H:I

    .line 85
    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->I:Ljava/lang/Long;

    .line 86
    iget-object v0, p1, Landroidx/media3/common/g4$h;->H:Landroidx/media3/common/g4$g;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->J:Landroidx/media3/common/g4$g;

    .line 87
    iput-object v2, p0, Landroidx/media3/common/g4$h$a;->K:Ljava/lang/Long;

    .line 88
    iget-object v0, p1, Landroidx/media3/common/g4$h;->I:Landroidx/media3/common/g4$g;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->L:Landroidx/media3/common/g4$g;

    .line 89
    iget-object v0, p1, Landroidx/media3/common/g4$h;->J:Landroidx/media3/common/g4$g;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->M:Landroidx/media3/common/g4$g;

    .line 90
    iget-object v0, p1, Landroidx/media3/common/g4$h;->K:Landroidx/media3/common/g4$g;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->N:Landroidx/media3/common/g4$g;

    .line 91
    iget-object v0, p1, Landroidx/media3/common/g4$h;->L:Landroidx/media3/common/g4$g;

    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->O:Landroidx/media3/common/g4$g;

    .line 92
    iget-boolean v0, p1, Landroidx/media3/common/g4$h;->M:Z

    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->P:Z

    .line 93
    iget v0, p1, Landroidx/media3/common/g4$h;->N:I

    iput v0, p0, Landroidx/media3/common/g4$h$a;->Q:I

    .line 94
    iget-wide v0, p1, Landroidx/media3/common/g4$h;->O:J

    iput-wide v0, p0, Landroidx/media3/common/g4$h$a;->R:J

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/common/g4$h;Landroidx/media3/common/g4$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/g4$h$a;-><init>(Landroidx/media3/common/g4$h;)V

    return-void
.end method

.method static synthetic A(Landroidx/media3/common/g4$h$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h$a;->v:I

    .line 3
    return p0
.end method

.method static synthetic B(Landroidx/media3/common/g4$h$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/g4$h$a;->w:Z

    .line 3
    return p0
.end method

.method static synthetic C(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/util/v0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->x:Landroidx/media3/common/util/v0;

    .line 3
    return-object p0
.end method

.method static synthetic D(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/f1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->D:Landroidx/media3/common/f1;

    .line 3
    return-object p0
.end method

.method static synthetic E(Landroidx/media3/common/g4$h$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/g4$h$a;->y:Z

    .line 3
    return p0
.end method

.method static synthetic F(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->z:Landroidx/media3/common/g1;

    .line 3
    return-object p0
.end method

.method static synthetic G(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/f1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->E:Landroidx/media3/common/f1;

    .line 3
    return-object p0
.end method

.method static synthetic H(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g4$g;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->M:Landroidx/media3/common/g4$g;

    .line 3
    return-object p0
.end method

.method static synthetic I(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g4$g;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->N:Landroidx/media3/common/g4$g;

    .line 3
    return-object p0
.end method

.method static synthetic J(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g4$g;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->O:Landroidx/media3/common/g4$g;

    .line 3
    return-object p0
.end method

.method static synthetic K(Landroidx/media3/common/g4$h$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/g4$h$a;->P:Z

    .line 3
    return p0
.end method

.method static synthetic L(Landroidx/media3/common/g4$h$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h$a;->Q:I

    .line 3
    return p0
.end method

.method static synthetic M(Landroidx/media3/common/g4$h$a;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/g4$h$a;->R:J

    .line 3
    return-wide v0
.end method

.method static synthetic N(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/o4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->B:Landroidx/media3/common/o4;

    .line 3
    return-object p0
.end method

.method static synthetic O(Landroidx/media3/common/g4$h$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h$a;->d:I

    .line 3
    return p0
.end method

.method static synthetic P(Landroidx/media3/common/g4$h$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h$a;->G:I

    .line 3
    return p0
.end method

.method static synthetic Q(Landroidx/media3/common/g4$h$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h$a;->H:I

    .line 3
    return p0
.end method

.method static synthetic R(Landroidx/media3/common/g4$h$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h$a;->F:I

    .line 3
    return p0
.end method

.method static synthetic a(Landroidx/media3/common/g4$h$a;)Ljava/lang/Long;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->I:Ljava/lang/Long;

    .line 3
    return-object p0
.end method

.method static synthetic b(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g4$g;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->J:Landroidx/media3/common/g4$g;

    .line 3
    return-object p0
.end method

.method static synthetic c(Landroidx/media3/common/g4$h$a;)Lcom/google/common/collect/k6;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->A:Lcom/google/common/collect/k6;

    .line 3
    return-object p0
.end method

.method static synthetic d(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/PlaybackException;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->f:Landroidx/media3/common/PlaybackException;

    .line 3
    return-object p0
.end method

.method static synthetic e(Landroidx/media3/common/g4$h$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/g4$h$a;->i:Z

    .line 3
    return p0
.end method

.method static synthetic f(Landroidx/media3/common/g4$h$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/g4$h$a;->b:Z

    .line 3
    return p0
.end method

.method static synthetic g(Landroidx/media3/common/g4$h$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h$a;->e:I

    .line 3
    return p0
.end method

.method static synthetic h(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/l1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->m:Landroidx/media3/common/l1;

    .line 3
    return-object p0
.end method

.method static synthetic i(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/g4$g;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->L:Landroidx/media3/common/g4$g;

    .line 3
    return-object p0
.end method

.method static synthetic j(Landroidx/media3/common/g4$h$a;)Ljava/lang/Long;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->K:Ljava/lang/Long;

    .line 3
    return-object p0
.end method

.method static synthetic k(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/m1$c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->a:Landroidx/media3/common/m1$c;

    .line 3
    return-object p0
.end method

.method static synthetic l(Landroidx/media3/common/g4$h$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h$a;->c:I

    .line 3
    return p0
.end method

.method static synthetic m(Landroidx/media3/common/g4$h$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h$a;->g:I

    .line 3
    return p0
.end method

.method static synthetic n(Landroidx/media3/common/g4$h$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/common/g4$h$a;->h:Z

    .line 3
    return p0
.end method

.method static synthetic o(Landroidx/media3/common/g4$h$a;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/g4$h$a;->j:J

    .line 3
    return-wide v0
.end method

.method static synthetic p(Landroidx/media3/common/g4$h$a;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/g4$h$a;->k:J

    .line 3
    return-wide v0
.end method

.method static synthetic q(Landroidx/media3/common/g4$h$a;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/media3/common/g4$h$a;->l:J

    .line 3
    return-wide v0
.end method

.method static synthetic r(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/t4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->n:Landroidx/media3/common/t4;

    .line 3
    return-object p0
.end method

.method static synthetic s(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/x4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->C:Landroidx/media3/common/x4;

    .line 3
    return-object p0
.end method

.method static synthetic t(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/h;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->o:Landroidx/media3/common/h;

    .line 3
    return-object p0
.end method

.method static synthetic u(Landroidx/media3/common/g4$h$a;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h$a;->p:I

    .line 3
    return p0
.end method

.method static synthetic v(Landroidx/media3/common/g4$h$a;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h$a;->q:F

    .line 3
    return p0
.end method

.method static synthetic w(Landroidx/media3/common/g4$h$a;)F
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Landroidx/media3/common/g4$h$a;->r:F

    .line 3
    return p0
.end method

.method static synthetic x(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/b5;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->s:Landroidx/media3/common/b5;

    .line 3
    return-object p0
.end method

.method static synthetic y(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/text/e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->t:Landroidx/media3/common/text/e;

    .line 3
    return-object p0
.end method

.method static synthetic z(Landroidx/media3/common/g4$h$a;)Landroidx/media3/common/e0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/g4$h$a;->u:Landroidx/media3/common/e0;

    .line 3
    return-object p0
.end method


# virtual methods
.method public A0(Landroidx/media3/common/g1;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->z:Landroidx/media3/common/g1;

    .line 3
    return-object p0
.end method

.method public B0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->O:Landroidx/media3/common/g4$g;

    .line 3
    return-object p0
.end method

.method public C0(Landroidx/media3/common/t4;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->n:Landroidx/media3/common/t4;

    .line 3
    return-object p0
.end method

.method public D0(F)Landroidx/media3/common/g4$h$a;
    .locals 1
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-ltz v0, :cond_0

    .line 6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 8
    cmpg-float v0, p1, v0

    .line 10
    if-gtz v0, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 18
    iput p1, p0, Landroidx/media3/common/g4$h$a;->r:F

    .line 20
    return-object p0
.end method

.method public E0(Landroidx/media3/common/b5;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->s:Landroidx/media3/common/b5;

    .line 3
    return-object p0
.end method

.method public F0(F)Landroidx/media3/common/g4$h$a;
    .locals 2
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-ltz v0, :cond_0

    .line 6
    const/high16 v1, 0x3f800000    # 1.0f

    .line 8
    cmpg-float v1, p1, v1

    .line 10
    if-gtz v1, :cond_0

    .line 12
    const/4 v1, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x0

    .line 15
    :goto_0
    invoke-static {v1}, Lcom/google/common/base/j0;->d(Z)V

    .line 18
    if-eqz v0, :cond_1

    .line 20
    move v0, p1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    iget v0, p0, Landroidx/media3/common/g4$h$a;->q:F

    .line 24
    :goto_1
    iput v0, p0, Landroidx/media3/common/g4$h$a;->r:F

    .line 26
    iput p1, p0, Landroidx/media3/common/g4$h$a;->q:F

    .line 28
    return-object p0
.end method

.method public S()Landroidx/media3/common/g4$h;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/g4$h;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/common/g4$h;-><init>(Landroidx/media3/common/g4$h$a;Landroidx/media3/common/g4$a;)V

    .line 7
    return-object v0
.end method

.method public T()Landroidx/media3/common/g4$h$a;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->P:Z

    .line 4
    return-object p0
.end method

.method public U(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->N:Landroidx/media3/common/g4$g;

    .line 3
    return-object p0
.end method

.method public V(J)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->K:Ljava/lang/Long;

    .line 7
    return-object p0
.end method

.method public W(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->K:Ljava/lang/Long;

    .line 4
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->L:Landroidx/media3/common/g4$g;

    .line 6
    return-object p0
.end method

.method public X(Landroidx/media3/common/h;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->o:Landroidx/media3/common/h;

    .line 3
    return-object p0
.end method

.method public Y(I)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/g4$h$a;->p:I

    .line 3
    return-object p0
.end method

.method public Z(Landroidx/media3/common/m1$c;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->a:Landroidx/media3/common/m1$c;

    .line 3
    return-object p0
.end method

.method public a0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->M:Landroidx/media3/common/g4$g;

    .line 3
    return-object p0
.end method

.method public b0(J)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->I:Ljava/lang/Long;

    .line 7
    return-object p0
.end method

.method public c0(Landroidx/media3/common/g4$g;)Landroidx/media3/common/g4$h$a;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->I:Ljava/lang/Long;

    .line 4
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->J:Landroidx/media3/common/g4$g;

    .line 6
    return-object p0
.end method

.method public d0(II)Landroidx/media3/common/g4$h$a;
    .locals 4
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, -0x1

    .line 4
    if-ne p1, v2, :cond_0

    .line 6
    move v3, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v3, v0

    .line 9
    :goto_0
    if-ne p2, v2, :cond_1

    .line 11
    move v2, v1

    .line 12
    goto :goto_1

    .line 13
    :cond_1
    move v2, v0

    .line 14
    :goto_1
    if-ne v3, v2, :cond_2

    .line 16
    move v0, v1

    .line 17
    :cond_2
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 20
    iput p1, p0, Landroidx/media3/common/g4$h$a;->G:I

    .line 22
    iput p2, p0, Landroidx/media3/common/g4$h$a;->H:I

    .line 24
    return-object p0
.end method

.method public e0(Landroidx/media3/common/text/e;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->t:Landroidx/media3/common/text/e;

    .line 3
    return-object p0
.end method

.method public f0(I)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/g4$h$a;->F:I

    .line 3
    return-object p0
.end method

.method public g0(Landroidx/media3/common/e0;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->u:Landroidx/media3/common/e0;

    .line 3
    return-object p0
.end method

.method public h0(I)Landroidx/media3/common/g4$h$a;
    .locals 1
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 9
    iput p1, p0, Landroidx/media3/common/g4$h$a;->v:I

    .line 11
    return-object p0
.end method

.method public i0(Z)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/g4$h$a;->w:Z

    .line 3
    return-object p0
.end method

.method public j0(Z)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/g4$h$a;->i:Z

    .line 3
    return-object p0
.end method

.method public k0(J)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/common/g4$h$a;->l:J

    .line 3
    return-object p0
.end method

.method public l0(Z)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/g4$h$a;->y:Z

    .line 3
    return-object p0
.end method

.method public m0(ZI)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/g4$h$a;->b:Z

    .line 3
    iput p2, p0, Landroidx/media3/common/g4$h$a;->c:I

    .line 5
    return-object p0
.end method

.method public n0(Landroidx/media3/common/l1;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->m:Landroidx/media3/common/l1;

    .line 3
    return-object p0
.end method

.method public o0(I)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/g4$h$a;->d:I

    .line 3
    return-object p0
.end method

.method public p0(I)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/g4$h$a;->e:I

    .line 3
    return-object p0
.end method

.method public q0(Landroidx/media3/common/PlaybackException;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .param p1    # Landroidx/media3/common/PlaybackException;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->f:Landroidx/media3/common/PlaybackException;

    .line 3
    return-object p0
.end method

.method public r0(Landroidx/media3/common/o4;Landroidx/media3/common/x4;Landroidx/media3/common/f1;)Landroidx/media3/common/g4$h$a;
    .locals 1
    .param p3    # Landroidx/media3/common/f1;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/common/g4$h$a;->A:Lcom/google/common/collect/k6;

    .line 4
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->B:Landroidx/media3/common/o4;

    .line 6
    iput-object p2, p0, Landroidx/media3/common/g4$h$a;->C:Landroidx/media3/common/x4;

    .line 8
    iput-object p3, p0, Landroidx/media3/common/g4$h$a;->D:Landroidx/media3/common/f1;

    .line 10
    return-object p0
.end method

.method public s0(Ljava/util/List;)Landroidx/media3/common/g4$h$a;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/common/g4$c;",
            ">;)",
            "Landroidx/media3/common/g4$h$a;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_0

    .line 13
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Landroidx/media3/common/g4$c;

    .line 19
    iget-object v2, v2, Landroidx/media3/common/g4$c;->a:Ljava/lang/Object;

    .line 21
    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 24
    move-result v2

    .line 25
    const-string v3, "Duplicate MediaItemData UID in playlist"

    .line 27
    invoke-static {v2, v3}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-static {p1}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->A:Lcom/google/common/collect/k6;

    .line 39
    new-instance p1, Landroidx/media3/common/g4$f;

    .line 41
    iget-object v0, p0, Landroidx/media3/common/g4$h$a;->A:Lcom/google/common/collect/k6;

    .line 43
    invoke-direct {p1, v0}, Landroidx/media3/common/g4$f;-><init>(Ljava/util/List;)V

    .line 46
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->B:Landroidx/media3/common/o4;

    .line 48
    const/4 p1, 0x0

    .line 49
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->C:Landroidx/media3/common/x4;

    .line 51
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->D:Landroidx/media3/common/f1;

    .line 53
    return-object p0
.end method

.method public t0(Landroidx/media3/common/f1;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->E:Landroidx/media3/common/f1;

    .line 3
    return-object p0
.end method

.method public u0(IJ)Landroidx/media3/common/g4$h$a;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/common/g4$h$a;->P:Z

    .line 4
    iput p1, p0, Landroidx/media3/common/g4$h$a;->Q:I

    .line 6
    iput-wide p2, p0, Landroidx/media3/common/g4$h$a;->R:J

    .line 8
    return-object p0
.end method

.method public v0(I)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/common/g4$h$a;->g:I

    .line 3
    return-object p0
.end method

.method public w0(J)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/common/g4$h$a;->j:J

    .line 3
    return-object p0
.end method

.method public x0(J)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/media3/common/g4$h$a;->k:J

    .line 3
    return-object p0
.end method

.method public y0(Z)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/common/g4$h$a;->h:Z

    .line 3
    return-object p0
.end method

.method public z0(Landroidx/media3/common/util/v0;)Landroidx/media3/common/g4$h$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/common/g4$h$a;->x:Landroidx/media3/common/util/v0;

    .line 3
    return-object p0
.end method
