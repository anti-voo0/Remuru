.class public Landroidx/constraintlayout/core/state/e;
.super Ljava/lang/Object;
.source "Dimension.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/state/e$a;
    }
.end annotation


# static fields
.field public static final i:Ljava/lang/Object;

.field public static final j:Ljava/lang/Object;

.field public static final k:Ljava/lang/Object;

.field public static final l:Ljava/lang/Object;

.field public static final m:Ljava/lang/Object;

.field public static final n:Ljava/lang/Object;


# instance fields
.field private final a:I

.field b:I

.field c:I

.field d:F

.field e:I

.field f:Ljava/lang/String;

.field g:Ljava/lang/Object;

.field h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/String;

    .line 3
    const-string v1, "FIXED_DIMENSION"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 8
    sput-object v0, Landroidx/constraintlayout/core/state/e;->i:Ljava/lang/Object;

    .line 10
    new-instance v0, Ljava/lang/String;

    .line 12
    const-string v1, "WRAP_DIMENSION"

    .line 14
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 17
    sput-object v0, Landroidx/constraintlayout/core/state/e;->j:Ljava/lang/Object;

    .line 19
    new-instance v0, Ljava/lang/String;

    .line 21
    const-string v1, "SPREAD_DIMENSION"

    .line 23
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 26
    sput-object v0, Landroidx/constraintlayout/core/state/e;->k:Ljava/lang/Object;

    .line 28
    new-instance v0, Ljava/lang/String;

    .line 30
    const-string v1, "PARENT_DIMENSION"

    .line 32
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 35
    sput-object v0, Landroidx/constraintlayout/core/state/e;->l:Ljava/lang/Object;

    .line 37
    new-instance v0, Ljava/lang/String;

    .line 39
    const-string v1, "PERCENT_DIMENSION"

    .line 41
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 44
    sput-object v0, Landroidx/constraintlayout/core/state/e;->m:Ljava/lang/Object;

    .line 46
    new-instance v0, Ljava/lang/String;

    .line 48
    const-string v1, "RATIO_DIMENSION"

    .line 50
    invoke-direct {v0, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    .line 53
    sput-object v0, Landroidx/constraintlayout/core/state/e;->n:Ljava/lang/Object;

    .line 55
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x2

    .line 2
    iput v0, p0, Landroidx/constraintlayout/core/state/e;->a:I

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Landroidx/constraintlayout/core/state/e;->b:I

    const v1, 0x7fffffff

    .line 4
    iput v1, p0, Landroidx/constraintlayout/core/state/e;->c:I

    const/high16 v1, 0x3f800000    # 1.0f

    .line 5
    iput v1, p0, Landroidx/constraintlayout/core/state/e;->d:F

    .line 6
    iput v0, p0, Landroidx/constraintlayout/core/state/e;->e:I

    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Landroidx/constraintlayout/core/state/e;->f:Ljava/lang/String;

    .line 8
    sget-object v1, Landroidx/constraintlayout/core/state/e;->j:Ljava/lang/Object;

    iput-object v1, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    .line 9
    iput-boolean v0, p0, Landroidx/constraintlayout/core/state/e;->h:Z

    return-void
.end method

.method private constructor <init>(Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x2

    .line 11
    iput v0, p0, Landroidx/constraintlayout/core/state/e;->a:I

    const/4 v0, 0x0

    .line 12
    iput v0, p0, Landroidx/constraintlayout/core/state/e;->b:I

    const v1, 0x7fffffff

    .line 13
    iput v1, p0, Landroidx/constraintlayout/core/state/e;->c:I

    const/high16 v1, 0x3f800000    # 1.0f

    .line 14
    iput v1, p0, Landroidx/constraintlayout/core/state/e;->d:F

    .line 15
    iput v0, p0, Landroidx/constraintlayout/core/state/e;->e:I

    const/4 v1, 0x0

    .line 16
    iput-object v1, p0, Landroidx/constraintlayout/core/state/e;->f:Ljava/lang/String;

    .line 17
    iput-boolean v0, p0, Landroidx/constraintlayout/core/state/e;->h:Z

    .line 18
    iput-object p1, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    return-void
.end method

.method public static a(I)Landroidx/constraintlayout/core/state/e;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/constraintlayout/core/state/e;->k(I)Landroidx/constraintlayout/core/state/e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/state/e;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/state/e;->i:Ljava/lang/Object;

    .line 5
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/state/e;-><init>(Ljava/lang/Object;)V

    .line 8
    invoke-virtual {v0, p0}, Landroidx/constraintlayout/core/state/e;->v(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;

    .line 11
    return-object v0
.end method

.method public static c()Landroidx/constraintlayout/core/state/e;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/constraintlayout/core/state/e;->m()Landroidx/constraintlayout/core/state/e;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static d(Ljava/lang/Object;F)Landroidx/constraintlayout/core/state/e;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/constraintlayout/core/state/e;->n(Ljava/lang/Object;F)Landroidx/constraintlayout/core/state/e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static e(Ljava/lang/String;)Landroidx/constraintlayout/core/state/e;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/constraintlayout/core/state/e;->o(Ljava/lang/String;)Landroidx/constraintlayout/core/state/e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static f()Landroidx/constraintlayout/core/state/e;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/constraintlayout/core/state/e;->p()Landroidx/constraintlayout/core/state/e;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static g(I)Landroidx/constraintlayout/core/state/e;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/constraintlayout/core/state/e;->q(I)Landroidx/constraintlayout/core/state/e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static h(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/constraintlayout/core/state/e;->r(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static i()Landroidx/constraintlayout/core/state/e;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/constraintlayout/core/state/e;->s()Landroidx/constraintlayout/core/state/e;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static k(I)Landroidx/constraintlayout/core/state/e;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/state/e;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/state/e;->i:Ljava/lang/Object;

    .line 5
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/state/e;-><init>(Ljava/lang/Object;)V

    .line 8
    invoke-virtual {v0, p0}, Landroidx/constraintlayout/core/state/e;->u(I)Landroidx/constraintlayout/core/state/e;

    .line 11
    return-object v0
.end method

.method public static l(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/state/e;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/state/e;->i:Ljava/lang/Object;

    .line 5
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/state/e;-><init>(Ljava/lang/Object;)V

    .line 8
    invoke-virtual {v0, p0}, Landroidx/constraintlayout/core/state/e;->v(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;

    .line 11
    return-object v0
.end method

.method public static m()Landroidx/constraintlayout/core/state/e;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/state/e;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/state/e;->l:Ljava/lang/Object;

    .line 5
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/state/e;-><init>(Ljava/lang/Object;)V

    .line 8
    return-object v0
.end method

.method public static n(Ljava/lang/Object;F)Landroidx/constraintlayout/core/state/e;
    .locals 1

    .prologue
    .line 1
    new-instance p0, Landroidx/constraintlayout/core/state/e;

    .line 3
    sget-object v0, Landroidx/constraintlayout/core/state/e;->m:Ljava/lang/Object;

    .line 5
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/e;-><init>(Ljava/lang/Object;)V

    .line 8
    iput p1, p0, Landroidx/constraintlayout/core/state/e;->d:F

    .line 10
    return-object p0
.end method

.method public static o(Ljava/lang/String;)Landroidx/constraintlayout/core/state/e;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/state/e;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/state/e;->n:Ljava/lang/Object;

    .line 5
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/state/e;-><init>(Ljava/lang/Object;)V

    .line 8
    iput-object p0, v0, Landroidx/constraintlayout/core/state/e;->f:Ljava/lang/String;

    .line 10
    return-object v0
.end method

.method public static p()Landroidx/constraintlayout/core/state/e;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/state/e;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/state/e;->k:Ljava/lang/Object;

    .line 5
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/state/e;-><init>(Ljava/lang/Object;)V

    .line 8
    return-object v0
.end method

.method public static q(I)Landroidx/constraintlayout/core/state/e;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/state/e;

    .line 3
    invoke-direct {v0}, Landroidx/constraintlayout/core/state/e;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Landroidx/constraintlayout/core/state/e;->E(I)Landroidx/constraintlayout/core/state/e;

    .line 9
    return-object v0
.end method

.method public static r(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/state/e;

    .line 3
    invoke-direct {v0}, Landroidx/constraintlayout/core/state/e;-><init>()V

    .line 6
    invoke-virtual {v0, p0}, Landroidx/constraintlayout/core/state/e;->F(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;

    .line 9
    return-object v0
.end method

.method public static s()Landroidx/constraintlayout/core/state/e;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/state/e;

    .line 3
    sget-object v1, Landroidx/constraintlayout/core/state/e;->j:Ljava/lang/Object;

    .line 5
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/state/e;-><init>(Ljava/lang/Object;)V

    .line 8
    return-object v0
.end method


# virtual methods
.method public A(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/e;->j:Ljava/lang/Object;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    const/4 p1, -0x2

    .line 6
    iput p1, p0, Landroidx/constraintlayout/core/state/e;->b:I

    .line 8
    :cond_0
    return-object p0
.end method

.method public B(Ljava/lang/Object;F)Landroidx/constraintlayout/core/state/e;
    .locals 0

    .prologue
    .line 1
    iput p2, p0, Landroidx/constraintlayout/core/state/e;->d:F

    .line 3
    return-object p0
.end method

.method public C(Ljava/lang/String;)Landroidx/constraintlayout/core/state/e;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/e;->f:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method D(I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/core/state/e;->h:Z

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    .line 7
    iput p1, p0, Landroidx/constraintlayout/core/state/e;->e:I

    .line 9
    return-void
.end method

.method public E(I)Landroidx/constraintlayout/core/state/e;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/core/state/e;->h:Z

    .line 4
    if-ltz p1, :cond_0

    .line 6
    iput p1, p0, Landroidx/constraintlayout/core/state/e;->c:I

    .line 8
    :cond_0
    return-object p0
.end method

.method public F(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/constraintlayout/core/state/e;->h:Z

    .line 6
    return-object p0
.end method

.method public j(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/widgets/e;I)V
    .locals 3

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/constraintlayout/core/state/e;->f:Ljava/lang/String;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->o1(Ljava/lang/String;)V

    .line 8
    :cond_0
    const p1, 0x7fffffff

    .line 11
    const/4 v0, 0x2

    .line 12
    const/4 v1, 0x1

    .line 13
    const/4 v2, 0x0

    .line 14
    if-nez p3, :cond_8

    .line 16
    iget-boolean p3, p0, Landroidx/constraintlayout/core/state/e;->h:Z

    .line 18
    if-eqz p3, :cond_3

    .line 20
    sget-object p1, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 22
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->E1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 25
    iget-object p1, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    .line 27
    sget-object p3, Landroidx/constraintlayout/core/state/e;->j:Ljava/lang/Object;

    .line 29
    if-ne p1, p3, :cond_1

    .line 31
    move v0, v1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    sget-object p3, Landroidx/constraintlayout/core/state/e;->m:Ljava/lang/Object;

    .line 35
    if-ne p1, p3, :cond_2

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move v0, v2

    .line 39
    :goto_0
    iget p1, p0, Landroidx/constraintlayout/core/state/e;->b:I

    .line 41
    iget p3, p0, Landroidx/constraintlayout/core/state/e;->c:I

    .line 43
    iget v1, p0, Landroidx/constraintlayout/core/state/e;->d:F

    .line 45
    invoke-virtual {p2, v0, p1, p3, v1}, Landroidx/constraintlayout/core/widgets/e;->F1(IIIF)V

    .line 48
    return-void

    .line 49
    :cond_3
    iget p3, p0, Landroidx/constraintlayout/core/state/e;->b:I

    .line 51
    if-lez p3, :cond_4

    .line 53
    invoke-virtual {p2, p3}, Landroidx/constraintlayout/core/widgets/e;->Q1(I)V

    .line 56
    :cond_4
    iget p3, p0, Landroidx/constraintlayout/core/state/e;->c:I

    .line 58
    if-ge p3, p1, :cond_5

    .line 60
    invoke-virtual {p2, p3}, Landroidx/constraintlayout/core/widgets/e;->N1(I)V

    .line 63
    :cond_5
    iget-object p1, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    .line 65
    sget-object p3, Landroidx/constraintlayout/core/state/e;->j:Ljava/lang/Object;

    .line 67
    if-ne p1, p3, :cond_6

    .line 69
    sget-object p1, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 71
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->E1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 74
    return-void

    .line 75
    :cond_6
    sget-object p3, Landroidx/constraintlayout/core/state/e;->l:Ljava/lang/Object;

    .line 77
    if-ne p1, p3, :cond_7

    .line 79
    sget-object p1, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_PARENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 81
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->E1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 84
    return-void

    .line 85
    :cond_7
    if-nez p1, :cond_10

    .line 87
    sget-object p1, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 89
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->E1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 92
    iget p1, p0, Landroidx/constraintlayout/core/state/e;->e:I

    .line 94
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 97
    return-void

    .line 98
    :cond_8
    iget-boolean p3, p0, Landroidx/constraintlayout/core/state/e;->h:Z

    .line 100
    if-eqz p3, :cond_b

    .line 102
    sget-object p1, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 104
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->Z1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 107
    iget-object p1, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    .line 109
    sget-object p3, Landroidx/constraintlayout/core/state/e;->j:Ljava/lang/Object;

    .line 111
    if-ne p1, p3, :cond_9

    .line 113
    move v0, v1

    .line 114
    goto :goto_1

    .line 115
    :cond_9
    sget-object p3, Landroidx/constraintlayout/core/state/e;->m:Ljava/lang/Object;

    .line 117
    if-ne p1, p3, :cond_a

    .line 119
    goto :goto_1

    .line 120
    :cond_a
    move v0, v2

    .line 121
    :goto_1
    iget p1, p0, Landroidx/constraintlayout/core/state/e;->b:I

    .line 123
    iget p3, p0, Landroidx/constraintlayout/core/state/e;->c:I

    .line 125
    iget v1, p0, Landroidx/constraintlayout/core/state/e;->d:F

    .line 127
    invoke-virtual {p2, v0, p1, p3, v1}, Landroidx/constraintlayout/core/widgets/e;->a2(IIIF)V

    .line 130
    return-void

    .line 131
    :cond_b
    iget p3, p0, Landroidx/constraintlayout/core/state/e;->b:I

    .line 133
    if-lez p3, :cond_c

    .line 135
    invoke-virtual {p2, p3}, Landroidx/constraintlayout/core/widgets/e;->P1(I)V

    .line 138
    :cond_c
    iget p3, p0, Landroidx/constraintlayout/core/state/e;->c:I

    .line 140
    if-ge p3, p1, :cond_d

    .line 142
    invoke-virtual {p2, p3}, Landroidx/constraintlayout/core/widgets/e;->M1(I)V

    .line 145
    :cond_d
    iget-object p1, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    .line 147
    sget-object p3, Landroidx/constraintlayout/core/state/e;->j:Ljava/lang/Object;

    .line 149
    if-ne p1, p3, :cond_e

    .line 151
    sget-object p1, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 153
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->Z1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 156
    return-void

    .line 157
    :cond_e
    sget-object p3, Landroidx/constraintlayout/core/state/e;->l:Ljava/lang/Object;

    .line 159
    if-ne p1, p3, :cond_f

    .line 161
    sget-object p1, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_PARENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 163
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->Z1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 166
    return-void

    .line 167
    :cond_f
    if-nez p1, :cond_10

    .line 169
    sget-object p1, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 171
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->Z1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 174
    iget p1, p0, Landroidx/constraintlayout/core/state/e;->e:I

    .line 176
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 179
    :cond_10
    return-void
.end method

.method public t(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/constraintlayout/core/state/e;->e:I

    .line 7
    if-ne v0, p1, :cond_0

    .line 9
    const/4 p1, 0x1

    .line 10
    return p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return p1
.end method

.method public u(I)Landroidx/constraintlayout/core/state/e;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    .line 4
    iput p1, p0, Landroidx/constraintlayout/core/state/e;->e:I

    .line 6
    return-object p0
.end method

.method public v(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    .line 3
    instance-of v0, p1, Ljava/lang/Integer;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    check-cast p1, Ljava/lang/Integer;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 12
    move-result p1

    .line 13
    iput p1, p0, Landroidx/constraintlayout/core/state/e;->e:I

    .line 15
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    .line 18
    :cond_0
    return-object p0
.end method

.method w()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/e;->e:I

    .line 3
    return v0
.end method

.method public x(I)Landroidx/constraintlayout/core/state/e;
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/e;->c:I

    .line 3
    if-ltz v0, :cond_0

    .line 5
    iput p1, p0, Landroidx/constraintlayout/core/state/e;->c:I

    .line 7
    :cond_0
    return-object p0
.end method

.method public y(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/e;->j:Ljava/lang/Object;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    iget-boolean p1, p0, Landroidx/constraintlayout/core/state/e;->h:Z

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/core/state/e;->g:Ljava/lang/Object;

    .line 11
    const p1, 0x7fffffff

    .line 14
    iput p1, p0, Landroidx/constraintlayout/core/state/e;->c:I

    .line 16
    :cond_0
    return-object p0
.end method

.method public z(I)Landroidx/constraintlayout/core/state/e;
    .locals 0

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    iput p1, p0, Landroidx/constraintlayout/core/state/e;->b:I

    .line 5
    :cond_0
    return-object p0
.end method
