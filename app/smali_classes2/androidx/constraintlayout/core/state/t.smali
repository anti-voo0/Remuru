.class public Landroidx/constraintlayout/core/state/t;
.super Ljava/lang/Object;
.source "Transition.java"

# interfaces
.implements Landroidx/constraintlayout/core/motion/utils/v;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/state/t$b;,
        Landroidx/constraintlayout/core/state/t$c;,
        Landroidx/constraintlayout/core/state/t$a;
    }
.end annotation


# static fields
.field public static final A:I = 0x0

.field public static final B:I = 0x1

.field public static final C:I = 0x2

.field static final D:I = 0x0

.field static final E:I = 0x1

.field static final F:I = 0x2

.field static final G:I = 0x3

.field static final H:I = 0x4

.field static final I:I = 0x5

.field static final J:I = 0x6

.field private static final K:I = -0x1

.field private static final L:I = -0x2

.field private static final z:Z


# instance fields
.field private h:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/core/state/t$a;",
            ">;>;"
        }
    .end annotation
.end field

.field private i:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Landroidx/constraintlayout/core/state/t$c;",
            ">;"
        }
    .end annotation
.end field

.field private j:Landroidx/constraintlayout/core/motion/utils/u;

.field private k:I

.field private l:Ljava/lang/String;

.field private m:Landroidx/constraintlayout/core/motion/utils/d;

.field private n:I

.field private o:I

.field private p:F

.field private q:Landroidx/constraintlayout/core/state/t$b;

.field final r:Landroidx/constraintlayout/core/state/d;

.field s:I

.field t:I

.field u:I

.field v:I

.field w:I

.field x:I

.field y:Z


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/core/state/d;)V
    .locals 2
    .param p1    # Landroidx/constraintlayout/core/state/d;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/core/state/t;->h:Ljava/util/HashMap;

    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 16
    iput-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 18
    new-instance v0, Landroidx/constraintlayout/core/motion/utils/u;

    .line 20
    invoke-direct {v0}, Landroidx/constraintlayout/core/motion/utils/u;-><init>()V

    .line 23
    iput-object v0, p0, Landroidx/constraintlayout/core/state/t;->j:Landroidx/constraintlayout/core/motion/utils/u;

    .line 25
    const/4 v0, 0x0

    .line 26
    iput v0, p0, Landroidx/constraintlayout/core/state/t;->k:I

    .line 28
    const/4 v1, 0x0

    .line 29
    iput-object v1, p0, Landroidx/constraintlayout/core/state/t;->l:Ljava/lang/String;

    .line 31
    iput-object v1, p0, Landroidx/constraintlayout/core/state/t;->m:Landroidx/constraintlayout/core/motion/utils/d;

    .line 33
    iput v0, p0, Landroidx/constraintlayout/core/state/t;->n:I

    .line 35
    const/16 v0, 0x190

    .line 37
    iput v0, p0, Landroidx/constraintlayout/core/state/t;->o:I

    .line 39
    const/4 v0, 0x0

    .line 40
    iput v0, p0, Landroidx/constraintlayout/core/state/t;->p:F

    .line 42
    iput-object v1, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 44
    iput-object p1, p0, Landroidx/constraintlayout/core/state/t;->r:Landroidx/constraintlayout/core/state/d;

    .line 46
    return-void
.end method

.method public static L(ILjava/lang/String;)Landroidx/constraintlayout/core/state/g;
    .locals 0

    .prologue
    .line 1
    packed-switch p0, :pswitch_data_0

    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0

    .line 6
    :pswitch_0
    new-instance p0, Landroidx/constraintlayout/core/state/q;

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    return-object p0

    .line 12
    :pswitch_1
    new-instance p0, Landroidx/constraintlayout/core/state/r;

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    return-object p0

    .line 18
    :pswitch_2
    new-instance p0, Landroidx/constraintlayout/core/state/s;

    .line 20
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 23
    return-object p0

    .line 24
    :pswitch_3
    new-instance p0, Landroidx/constraintlayout/core/state/p;

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    return-object p0

    .line 30
    :pswitch_4
    new-instance p0, Landroidx/constraintlayout/core/state/o;

    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    return-object p0

    .line 36
    :pswitch_5
    new-instance p0, Landroidx/constraintlayout/core/state/n;

    .line 38
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    return-object p0

    .line 42
    :pswitch_6
    new-instance p0, Landroidx/constraintlayout/core/state/m;

    .line 44
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 47
    return-object p0

    .line 48
    :pswitch_7
    new-instance p0, Landroidx/constraintlayout/core/state/l;

    .line 50
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/state/l;-><init>(Ljava/lang/String;)V

    .line 53
    return-object p0

    .line 1
    nop

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private T(Ljava/lang/String;)Landroidx/constraintlayout/core/state/t$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/core/state/t$c;

    .line 9
    return-object p1
.end method

.method public static synthetic f(F)F
    .locals 3

    .prologue
    .line 1
    const-string v0, "standard"

    .line 3
    invoke-static {v0}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method public static synthetic g(F)F
    .locals 3

    .prologue
    .line 1
    const-string v0, "spline(0.0, 0.2, 0.4, 0.6, 0.8 ,1.0, 0.8, 1.0, 0.9, 1.0)"

    .line 3
    invoke-static {v0}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method public static synthetic h(F)F
    .locals 3

    .prologue
    .line 1
    const-string v0, "anticipate"

    .line 3
    invoke-static {v0}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method public static synthetic i(Ljava/lang/String;F)F
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 4
    move-result-object p0

    .line 5
    float-to-double v0, p1

    .line 6
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 9
    move-result-wide p0

    .line 10
    double-to-float p0, p0

    .line 11
    return p0
.end method

.method public static synthetic j(F)F
    .locals 3

    .prologue
    .line 1
    const-string v0, "linear"

    .line 3
    invoke-static {v0}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method public static synthetic k(F)F
    .locals 3

    .prologue
    .line 1
    const-string v0, "decelerate"

    .line 3
    invoke-static {v0}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method public static synthetic l(F)F
    .locals 3

    .prologue
    .line 1
    const-string v0, "overshoot"

    .line 3
    invoke-static {v0}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method public static synthetic m(F)F
    .locals 3

    .prologue
    .line 1
    const-string v0, "accelerate"

    .line 3
    invoke-static {v0}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 6
    move-result-object v0

    .line 7
    float-to-double v1, p0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 11
    move-result-wide v0

    .line 12
    double-to-float p0, v0

    .line 13
    return p0
.end method

.method private v(F)V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/t;->s:I

    .line 3
    int-to-float v1, v0

    .line 4
    const/high16 v2, 0x3f000000    # 0.5f

    .line 6
    add-float/2addr v1, v2

    .line 7
    iget v3, p0, Landroidx/constraintlayout/core/state/t;->u:I

    .line 9
    sub-int/2addr v3, v0

    .line 10
    int-to-float v0, v3

    .line 11
    mul-float/2addr v0, p1

    .line 12
    add-float/2addr v0, v1

    .line 13
    float-to-int v0, v0

    .line 14
    iput v0, p0, Landroidx/constraintlayout/core/state/t;->w:I

    .line 16
    iget v0, p0, Landroidx/constraintlayout/core/state/t;->t:I

    .line 18
    int-to-float v1, v0

    .line 19
    add-float/2addr v1, v2

    .line 20
    iget v2, p0, Landroidx/constraintlayout/core/state/t;->v:I

    .line 22
    sub-int/2addr v2, v0

    .line 23
    int-to-float v0, v2

    .line 24
    mul-float/2addr v0, p1

    .line 25
    add-float/2addr v0, v1

    .line 26
    float-to-int p1, v0

    .line 27
    iput p1, p0, Landroidx/constraintlayout/core/state/t;->x:I

    .line 29
    return-void
.end method


# virtual methods
.method public A(Landroidx/constraintlayout/core/state/v;[F[F[F)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/16 v2, 0x64

    .line 5
    if-gt v0, v2, :cond_1

    .line 7
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t;->h:Ljava/util/HashMap;

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/util/HashMap;

    .line 19
    if-eqz v2, :cond_0

    .line 21
    iget-object v3, p1, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 23
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 25
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Landroidx/constraintlayout/core/state/t$a;

    .line 31
    if-eqz v2, :cond_0

    .line 33
    iget v3, v2, Landroidx/constraintlayout/core/state/t$a;->d:F

    .line 35
    aput v3, p2, v1

    .line 37
    iget v3, v2, Landroidx/constraintlayout/core/state/t$a;->e:F

    .line 39
    aput v3, p3, v1

    .line 41
    iget v2, v2, Landroidx/constraintlayout/core/state/t$a;->a:I

    .line 43
    int-to-float v2, v2

    .line 44
    aput v2, p4, v1

    .line 46
    add-int/lit8 v1, v1, 0x1

    .line 48
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-void
.end method

.method public B(Ljava/lang/String;I)Landroidx/constraintlayout/core/state/t$a;
    .locals 2

    .prologue
    .line 1
    :goto_0
    const/16 v0, 0x64

    .line 3
    if-gt p2, v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->h:Ljava/util/HashMap;

    .line 7
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/util/HashMap;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Landroidx/constraintlayout/core/state/t$a;

    .line 25
    if-eqz v0, :cond_0

    .line 27
    return-object v0

    .line 28
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    return-object p1
.end method

.method public C(Ljava/lang/String;I)Landroidx/constraintlayout/core/state/t$a;
    .locals 2

    .prologue
    .line 1
    :goto_0
    if-ltz p2, :cond_1

    .line 3
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->h:Ljava/util/HashMap;

    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/util/HashMap;

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/constraintlayout/core/state/t$a;

    .line 23
    if-eqz v0, :cond_0

    .line 25
    return-object v0

    .line 26
    :cond_0
    add-int/lit8 p2, p2, -0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    return-object p1
.end method

.method public D()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/t;->n:I

    .line 3
    return v0
.end method

.method public E(Landroidx/constraintlayout/core/widgets/e;)Landroidx/constraintlayout/core/state/v;
    .locals 2

    .prologue
    .line 1
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 8
    move-result-object p1

    .line 9
    iget-object p1, p1, Landroidx/constraintlayout/core/state/t$c;->b:Landroidx/constraintlayout/core/state/v;

    .line 11
    return-object p1
.end method

.method public F(Ljava/lang/String;)Landroidx/constraintlayout/core/state/v;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/core/state/t$c;

    .line 9
    if-nez p1, :cond_0

    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    iget-object p1, p1, Landroidx/constraintlayout/core/state/t$c;->b:Landroidx/constraintlayout/core/state/v;

    .line 15
    return-object p1
.end method

.method public G(Landroidx/constraintlayout/core/widgets/e;)Landroidx/constraintlayout/core/state/v;
    .locals 2

    .prologue
    .line 1
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x2

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 8
    move-result-object p1

    .line 9
    iget-object p1, p1, Landroidx/constraintlayout/core/state/t$c;->c:Landroidx/constraintlayout/core/state/v;

    .line 11
    return-object p1
.end method

.method public H(Ljava/lang/String;)Landroidx/constraintlayout/core/state/v;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/core/state/t$c;

    .line 9
    if-nez p1, :cond_0

    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    iget-object p1, p1, Landroidx/constraintlayout/core/state/t$c;->c:Landroidx/constraintlayout/core/state/v;

    .line 15
    return-object p1
.end method

.method public I()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/t;->x:I

    .line 3
    return v0
.end method

.method public J()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/t;->w:I

    .line 3
    return v0
.end method

.method public K()Landroidx/constraintlayout/core/state/g;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/t;->k:I

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/core/state/t;->l:Ljava/lang/String;

    .line 5
    invoke-static {v0, v1}, Landroidx/constraintlayout/core/state/t;->L(ILjava/lang/String;)Landroidx/constraintlayout/core/state/g;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public M(Ljava/lang/String;[F[I[I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/core/state/t$c;

    .line 9
    iget-object p1, p1, Landroidx/constraintlayout/core/state/t$c;->d:Landroidx/constraintlayout/core/motion/c;

    .line 11
    invoke-virtual {p1, p2, p3, p4}, Landroidx/constraintlayout/core/motion/c;->j([F[I[I)I

    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public N(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/c;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 6
    move-result-object p1

    .line 7
    iget-object p1, p1, Landroidx/constraintlayout/core/state/t$c;->d:Landroidx/constraintlayout/core/motion/c;

    .line 9
    return-object p1
.end method

.method public O(Landroidx/constraintlayout/core/state/v;)I
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/16 v2, 0x64

    .line 5
    if-gt v0, v2, :cond_1

    .line 7
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t;->h:Ljava/util/HashMap;

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Ljava/util/HashMap;

    .line 19
    if-eqz v2, :cond_0

    .line 21
    iget-object v3, p1, Landroidx/constraintlayout/core/state/v;->a:Landroidx/constraintlayout/core/widgets/e;

    .line 23
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 25
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Landroidx/constraintlayout/core/state/t$a;

    .line 31
    if-eqz v2, :cond_0

    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 35
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return v1
.end method

.method public P(Ljava/lang/String;)[F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/core/state/t$c;

    .line 9
    const/16 v0, 0x7c

    .line 11
    new-array v0, v0, [F

    .line 13
    iget-object p1, p1, Landroidx/constraintlayout/core/state/t$c;->d:Landroidx/constraintlayout/core/motion/c;

    .line 15
    const/16 v1, 0x3e

    .line 17
    invoke-virtual {p1, v0, v1}, Landroidx/constraintlayout/core/motion/c;->k([FI)V

    .line 20
    return-object v0
.end method

.method public Q(Landroidx/constraintlayout/core/widgets/e;)Landroidx/constraintlayout/core/state/v;
    .locals 2

    .prologue
    .line 1
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 8
    move-result-object p1

    .line 9
    iget-object p1, p1, Landroidx/constraintlayout/core/state/t$c;->a:Landroidx/constraintlayout/core/state/v;

    .line 11
    return-object p1
.end method

.method public R(Ljava/lang/String;)Landroidx/constraintlayout/core/state/v;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/core/state/t$c;

    .line 9
    if-nez p1, :cond_0

    .line 11
    const/4 p1, 0x0

    .line 12
    return-object p1

    .line 13
    :cond_0
    iget-object p1, p1, Landroidx/constraintlayout/core/state/t$c;->a:Landroidx/constraintlayout/core/state/v;

    .line 15
    return-object p1
.end method

.method public S(J)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2}, Landroidx/constraintlayout/core/state/t$b;->f(J)F

    .line 8
    move-result p1

    .line 9
    return p1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method public U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/constraintlayout/core/state/t$c;

    .line 9
    if-nez v0, :cond_0

    .line 11
    new-instance v0, Landroidx/constraintlayout/core/state/t$c;

    .line 13
    invoke-direct {v0}, Landroidx/constraintlayout/core/state/t$c;-><init>()V

    .line 16
    iget-object v1, p0, Landroidx/constraintlayout/core/state/t;->j:Landroidx/constraintlayout/core/motion/utils/u;

    .line 18
    iget-object v2, v0, Landroidx/constraintlayout/core/state/t$c;->d:Landroidx/constraintlayout/core/motion/c;

    .line 20
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/motion/utils/u;->g(Landroidx/constraintlayout/core/motion/utils/v;)V

    .line 23
    iget-object v1, v0, Landroidx/constraintlayout/core/state/t$c;->f:Landroidx/constraintlayout/core/motion/f;

    .line 25
    iget-object v2, v0, Landroidx/constraintlayout/core/state/t$c;->d:Landroidx/constraintlayout/core/motion/c;

    .line 27
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/motion/f;->c0(Landroidx/constraintlayout/core/motion/utils/v;)V

    .line 30
    iget-object v1, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 32
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    if-eqz p2, :cond_0

    .line 37
    invoke-virtual {v0, p2, p3}, Landroidx/constraintlayout/core/state/t$c;->i(Landroidx/constraintlayout/core/widgets/e;I)V

    .line 40
    :cond_0
    return-object v0
.end method

.method public V()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public W()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->h:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    .line 6
    move-result v0

    .line 7
    if-lez v0, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public X(IIF)V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/state/t;->y:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-direct {p0, p3}, Landroidx/constraintlayout/core/state/t;->v(F)V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->m:Landroidx/constraintlayout/core/motion/utils/d;

    .line 10
    if-eqz v0, :cond_1

    .line 12
    float-to-double v1, p3

    .line 13
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/motion/utils/d;->a(D)D

    .line 16
    move-result-wide v0

    .line 17
    double-to-float p3, v0

    .line 18
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 20
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 27
    move-result-object v0

    .line 28
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ljava/lang/String;

    .line 40
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 42
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    move-result-object v1

    .line 46
    check-cast v1, Landroidx/constraintlayout/core/state/t$c;

    .line 48
    invoke-virtual {v1, p1, p2, p3, p0}, Landroidx/constraintlayout/core/state/t$c;->c(IIFLandroidx/constraintlayout/core/state/t;)V

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    return-void
.end method

.method public Y()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public Z(FF)Z
    .locals 3
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, v0, Landroidx/constraintlayout/core/state/t$b;->e:Ljava/lang/String;

    .line 9
    if-eqz v0, :cond_3

    .line 11
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 13
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Landroidx/constraintlayout/core/state/t$c;

    .line 19
    if-nez v0, :cond_1

    .line 21
    sget-object p1, Ljava/lang/System;->err:Ljava/io/PrintStream;

    .line 23
    const-string p2, "mLimitBoundsTo target is null"

    .line 25
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 28
    return v1

    .line 29
    :cond_1
    const/4 v2, 0x2

    .line 30
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/core/state/t$c;->a(I)Landroidx/constraintlayout/core/state/v;

    .line 33
    move-result-object v0

    .line 34
    iget v2, v0, Landroidx/constraintlayout/core/state/v;->b:I

    .line 36
    int-to-float v2, v2

    .line 37
    cmpl-float v2, p1, v2

    .line 39
    if-ltz v2, :cond_2

    .line 41
    iget v2, v0, Landroidx/constraintlayout/core/state/v;->d:I

    .line 43
    int-to-float v2, v2

    .line 44
    cmpg-float p1, p1, v2

    .line 46
    if-gez p1, :cond_2

    .line 48
    iget p1, v0, Landroidx/constraintlayout/core/state/v;->c:I

    .line 50
    int-to-float p1, p1

    .line 51
    cmpl-float p1, p2, p1

    .line 53
    if-ltz p1, :cond_2

    .line 55
    iget p1, v0, Landroidx/constraintlayout/core/state/v;->e:I

    .line 57
    int-to-float p1, p1

    .line 58
    cmpg-float p1, p2, p1

    .line 60
    if-gez p1, :cond_2

    .line 62
    goto :goto_1

    .line 63
    :cond_2
    :goto_0
    return v1

    .line 64
    :cond_3
    :goto_1
    const/4 p1, 0x1

    .line 65
    return p1
.end method

.method public a(Ljava/lang/String;)I
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public a0(F)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/t$b;->g(F)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b(II)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method b0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 4
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->j:Landroidx/constraintlayout/core/motion/utils/u;

    .line 6
    invoke-virtual {v0}, Landroidx/constraintlayout/core/motion/utils/u;->h()V

    .line 9
    return-void
.end method

.method public c(IF)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x2c2

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    iput p2, p0, Landroidx/constraintlayout/core/state/t;->p:F

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    return p1
.end method

.method public c0(FJFF)V
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget-object v1, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 7
    iget-object v0, v0, Landroidx/constraintlayout/core/state/t$b;->a:Ljava/lang/String;

    .line 9
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/constraintlayout/core/state/t$c;

    .line 15
    const/4 v1, 0x2

    .line 16
    new-array v1, v1, [F

    .line 18
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 20
    invoke-virtual {v2}, Landroidx/constraintlayout/core/state/t$b;->c()[F

    .line 23
    move-result-object v2

    .line 24
    iget-object v3, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 26
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/t$b;->e()[F

    .line 29
    move-result-object v3

    .line 30
    iget-object v0, v0, Landroidx/constraintlayout/core/state/t$c;->d:Landroidx/constraintlayout/core/motion/c;

    .line 32
    const/4 v4, 0x0

    .line 33
    aget v5, v3, v4

    .line 35
    const/4 v6, 0x1

    .line 36
    aget v3, v3, v6

    .line 38
    invoke-virtual {v0, p1, v5, v3, v1}, Landroidx/constraintlayout/core/motion/c;->u(FFF[F)V

    .line 41
    aget v0, v2, v4

    .line 43
    aget v3, v1, v4

    .line 45
    mul-float/2addr v0, v3

    .line 46
    aget v3, v2, v6

    .line 48
    aget v5, v1, v6

    .line 50
    mul-float/2addr v3, v5

    .line 51
    add-float/2addr v3, v0

    .line 52
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 55
    move-result v0

    .line 56
    float-to-double v7, v0

    .line 57
    const-wide v9, 0x3f847ae147ae147bL    # 0.01

    .line 62
    cmpg-double v0, v7, v9

    .line 64
    if-gez v0, :cond_0

    .line 66
    const v0, 0x3c23d70a    # 0.01f

    .line 69
    aput v0, v1, v4

    .line 71
    aput v0, v1, v6

    .line 73
    :cond_0
    aget v0, v2, v4

    .line 75
    const/4 v2, 0x0

    .line 76
    cmpl-float v0, v0, v2

    .line 78
    if-eqz v0, :cond_1

    .line 80
    aget v0, v1, v4

    .line 82
    div-float v0, p4, v0

    .line 84
    goto :goto_0

    .line 85
    :cond_1
    aget v0, v1, v6

    .line 87
    div-float v0, p5, v0

    .line 89
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 91
    invoke-virtual {v1}, Landroidx/constraintlayout/core/state/t$b;->d()F

    .line 94
    move-result v1

    .line 95
    mul-float v4, v0, v1

    .line 97
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 99
    iget v0, p0, Landroidx/constraintlayout/core/state/t;->o:I

    .line 101
    int-to-float v0, v0

    .line 102
    const v1, 0x3a83126f    # 0.001f

    .line 105
    mul-float v7, v0, v1

    .line 107
    move v3, p1

    .line 108
    move-wide v5, p2

    .line 109
    invoke-virtual/range {v2 .. v7}, Landroidx/constraintlayout/core/state/t$b;->a(FFJF)V

    .line 112
    :cond_2
    return-void
.end method

.method public d(IZ)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public d0(Landroidx/constraintlayout/core/motion/utils/u;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->j:Landroidx/constraintlayout/core/motion/utils/u;

    .line 3
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/motion/utils/u;->f(Landroidx/constraintlayout/core/motion/utils/u;)V

    .line 6
    invoke-virtual {p1, p0}, Landroidx/constraintlayout/core/motion/utils/u;->g(Landroidx/constraintlayout/core/motion/utils/v;)V

    .line 9
    return-void
.end method

.method public e(ILjava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x2c1

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    iput-object p2, p0, Landroidx/constraintlayout/core/state/t;->l:Ljava/lang/String;

    .line 7
    invoke-static {p2}, Landroidx/constraintlayout/core/motion/utils/d;->c(Ljava/lang/String;)Landroidx/constraintlayout/core/motion/utils/d;

    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Landroidx/constraintlayout/core/state/t;->m:Landroidx/constraintlayout/core/motion/utils/d;

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    return p1
.end method

.method public e0(Landroidx/constraintlayout/core/widgets/f;I)V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    aget-object v2, v0, v1

    .line 6
    sget-object v3, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 8
    const/4 v4, 0x1

    .line 9
    if-ne v2, v3, :cond_0

    .line 11
    move v2, v4

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v2, v1

    .line 14
    :goto_0
    iput-boolean v2, p0, Landroidx/constraintlayout/core/state/t;->y:Z

    .line 16
    aget-object v0, v0, v4

    .line 18
    if-ne v0, v3, :cond_1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move v4, v1

    .line 22
    :goto_1
    or-int v0, v2, v4

    .line 24
    iput-boolean v0, p0, Landroidx/constraintlayout/core/state/t;->y:Z

    .line 26
    if-nez p2, :cond_2

    .line 28
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 31
    move-result v0

    .line 32
    iput v0, p0, Landroidx/constraintlayout/core/state/t;->s:I

    .line 34
    iput v0, p0, Landroidx/constraintlayout/core/state/t;->w:I

    .line 36
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 39
    move-result v0

    .line 40
    iput v0, p0, Landroidx/constraintlayout/core/state/t;->t:I

    .line 42
    iput v0, p0, Landroidx/constraintlayout/core/state/t;->x:I

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 48
    move-result v0

    .line 49
    iput v0, p0, Landroidx/constraintlayout/core/state/t;->u:I

    .line 51
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 54
    move-result v0

    .line 55
    iput v0, p0, Landroidx/constraintlayout/core/state/t;->v:I

    .line 57
    :goto_2
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/o;->m2()Ljava/util/ArrayList;

    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 64
    move-result v0

    .line 65
    new-array v2, v0, [Landroidx/constraintlayout/core/state/t$c;

    .line 67
    :goto_3
    if-ge v1, v0, :cond_4

    .line 69
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Landroidx/constraintlayout/core/widgets/e;

    .line 75
    iget-object v4, v3, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 77
    const/4 v5, 0x0

    .line 78
    invoke-virtual {p0, v4, v5, p2}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 81
    move-result-object v4

    .line 82
    aput-object v4, v2, v1

    .line 84
    invoke-virtual {v4, v3, p2}, Landroidx/constraintlayout/core/state/t$c;->i(Landroidx/constraintlayout/core/widgets/e;I)V

    .line 87
    invoke-virtual {v4}, Landroidx/constraintlayout/core/state/t$c;->b()Ljava/lang/String;

    .line 90
    move-result-object v3

    .line 91
    if-eqz v3, :cond_3

    .line 93
    invoke-virtual {p0, v3, v5, p2}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 96
    move-result-object v3

    .line 97
    invoke-virtual {v4, v3}, Landroidx/constraintlayout/core/state/t$c;->h(Landroidx/constraintlayout/core/state/t$c;)V

    .line 100
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 102
    goto :goto_3

    .line 103
    :cond_4
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/t;->u()V

    .line 106
    return-void
.end method

.method public n(ILjava/lang/String;Ljava/lang/String;I)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p2, v0, p1}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 5
    move-result-object p2

    .line 6
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/state/t$c;->a(I)Landroidx/constraintlayout/core/state/v;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1, p3, p4}, Landroidx/constraintlayout/core/state/v;->c(Ljava/lang/String;I)V

    .line 13
    return-void
.end method

.method public o(ILjava/lang/String;Ljava/lang/String;F)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p2, v0, p1}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 5
    move-result-object p2

    .line 6
    invoke-virtual {p2, p1}, Landroidx/constraintlayout/core/state/t$c;->a(I)Landroidx/constraintlayout/core/state/v;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p1, p3, p4}, Landroidx/constraintlayout/core/state/v;->d(Ljava/lang/String;F)V

    .line 13
    return-void
.end method

.method public p(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/u;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/state/t$c;->d(Landroidx/constraintlayout/core/motion/utils/u;)V

    .line 10
    return-void
.end method

.method public q(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/u;[Landroidx/constraintlayout/core/motion/b;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2, p3}, Landroidx/constraintlayout/core/state/t$c;->e(Landroidx/constraintlayout/core/motion/utils/u;[Landroidx/constraintlayout/core/motion/b;)V

    .line 10
    return-void
.end method

.method public r(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/u;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/state/t$c;->f(Landroidx/constraintlayout/core/motion/utils/u;)V

    .line 10
    return-void
.end method

.method public s(Ljava/lang/String;IIFF)V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/motion/utils/u;

    .line 3
    invoke-direct {v0}, Landroidx/constraintlayout/core/motion/utils/u;-><init>()V

    .line 6
    const/16 v1, 0x1fe

    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 12
    const/16 v1, 0x64

    .line 14
    invoke-virtual {v0, v1, p2}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 17
    const/16 v1, 0x1fa

    .line 19
    invoke-virtual {v0, v1, p4}, Landroidx/constraintlayout/core/motion/utils/u;->a(IF)V

    .line 22
    const/16 v1, 0x1fb

    .line 24
    invoke-virtual {v0, v1, p5}, Landroidx/constraintlayout/core/motion/utils/u;->a(IF)V

    .line 27
    const/4 v1, 0x0

    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-virtual {p0, p1, v1, v2}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/state/t$c;->g(Landroidx/constraintlayout/core/motion/utils/u;)V

    .line 36
    new-instance v2, Landroidx/constraintlayout/core/state/t$a;

    .line 38
    move-object v3, p1

    .line 39
    move v4, p2

    .line 40
    move v5, p3

    .line 41
    move v6, p4

    .line 42
    move v7, p5

    .line 43
    invoke-direct/range {v2 .. v7}, Landroidx/constraintlayout/core/state/t$a;-><init>(Ljava/lang/String;IIFF)V

    .line 46
    iget-object p1, p0, Landroidx/constraintlayout/core/state/t;->h:Ljava/util/HashMap;

    .line 48
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    move-result-object p2

    .line 52
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Ljava/util/HashMap;

    .line 58
    if-nez p1, :cond_0

    .line 60
    new-instance p1, Ljava/util/HashMap;

    .line 62
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 65
    iget-object p2, p0, Landroidx/constraintlayout/core/state/t;->h:Ljava/util/HashMap;

    .line 67
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    move-result-object p3

    .line 71
    invoke-virtual {p2, p3, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    :cond_0
    invoke-virtual {p1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    return-void
.end method

.method public t(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/u;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v0, v1}, Landroidx/constraintlayout/core/state/t;->U(Ljava/lang/String;Landroidx/constraintlayout/core/widgets/e;I)Landroidx/constraintlayout/core/state/t$c;

    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/state/t$c;->g(Landroidx/constraintlayout/core/motion/utils/u;)V

    .line 10
    return-void
.end method

.method public u()V
    .locals 11

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/t;->p:F

    .line 3
    const/4 v1, 0x0

    .line 4
    cmpl-float v1, v0, v1

    .line 6
    if-nez v1, :cond_0

    .line 8
    goto/16 :goto_5

    .line 10
    :cond_0
    float-to-double v1, v0

    .line 11
    const-wide/16 v3, 0x0

    .line 13
    cmpg-double v1, v1, v3

    .line 15
    if-gez v1, :cond_1

    .line 17
    const/4 v1, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v1, 0x0

    .line 20
    :goto_0
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 23
    move-result v0

    .line 24
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 26
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 33
    move-result-object v2

    .line 34
    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    move-result v3

    .line 38
    const/high16 v4, 0x3f800000    # 1.0f

    .line 40
    const v5, 0x7f7fffff    # Float.MAX_VALUE

    .line 43
    const v6, -0x800001

    .line 46
    if-eqz v3, :cond_7

    .line 48
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    move-result-object v3

    .line 52
    check-cast v3, Ljava/lang/String;

    .line 54
    iget-object v7, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 56
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-result-object v3

    .line 60
    check-cast v3, Landroidx/constraintlayout/core/state/t$c;

    .line 62
    iget-object v3, v3, Landroidx/constraintlayout/core/state/t$c;->d:Landroidx/constraintlayout/core/motion/c;

    .line 64
    invoke-virtual {v3}, Landroidx/constraintlayout/core/motion/c;->F()F

    .line 67
    move-result v3

    .line 68
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 71
    move-result v3

    .line 72
    if-nez v3, :cond_2

    .line 74
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 76
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 79
    move-result-object v2

    .line 80
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 83
    move-result-object v2

    .line 84
    :cond_3
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_4

    .line 90
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 93
    move-result-object v3

    .line 94
    check-cast v3, Ljava/lang/String;

    .line 96
    iget-object v7, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 98
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    move-result-object v3

    .line 102
    check-cast v3, Landroidx/constraintlayout/core/state/t$c;

    .line 104
    iget-object v3, v3, Landroidx/constraintlayout/core/state/t$c;->d:Landroidx/constraintlayout/core/motion/c;

    .line 106
    invoke-virtual {v3}, Landroidx/constraintlayout/core/motion/c;->F()F

    .line 109
    move-result v3

    .line 110
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 113
    move-result v7

    .line 114
    if-nez v7, :cond_3

    .line 116
    invoke-static {v5, v3}, Ljava/lang/Math;->min(FF)F

    .line 119
    move-result v5

    .line 120
    invoke-static {v6, v3}, Ljava/lang/Math;->max(FF)F

    .line 123
    move-result v3

    .line 124
    move v6, v3

    .line 125
    goto :goto_1

    .line 126
    :cond_4
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 128
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 131
    move-result-object v2

    .line 132
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 135
    move-result-object v2

    .line 136
    :cond_5
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 139
    move-result v3

    .line 140
    if-eqz v3, :cond_a

    .line 142
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 145
    move-result-object v3

    .line 146
    check-cast v3, Ljava/lang/String;

    .line 148
    iget-object v7, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 150
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    move-result-object v3

    .line 154
    check-cast v3, Landroidx/constraintlayout/core/state/t$c;

    .line 156
    iget-object v3, v3, Landroidx/constraintlayout/core/state/t$c;->d:Landroidx/constraintlayout/core/motion/c;

    .line 158
    invoke-virtual {v3}, Landroidx/constraintlayout/core/motion/c;->F()F

    .line 161
    move-result v7

    .line 162
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 165
    move-result v8

    .line 166
    if-nez v8, :cond_5

    .line 168
    sub-float v8, v4, v0

    .line 170
    div-float v8, v4, v8

    .line 172
    sub-float v9, v7, v5

    .line 174
    mul-float/2addr v9, v0

    .line 175
    sub-float v10, v6, v5

    .line 177
    div-float/2addr v9, v10

    .line 178
    sub-float v9, v0, v9

    .line 180
    if-eqz v1, :cond_6

    .line 182
    sub-float v7, v6, v7

    .line 184
    div-float/2addr v7, v10

    .line 185
    mul-float/2addr v7, v0

    .line 186
    sub-float v9, v0, v7

    .line 188
    :cond_6
    invoke-virtual {v3, v8}, Landroidx/constraintlayout/core/motion/c;->c0(F)V

    .line 191
    invoke-virtual {v3, v9}, Landroidx/constraintlayout/core/motion/c;->b0(F)V

    .line 194
    goto :goto_2

    .line 195
    :cond_7
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 197
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 200
    move-result-object v2

    .line 201
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 204
    move-result-object v2

    .line 205
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 208
    move-result v3

    .line 209
    if-eqz v3, :cond_8

    .line 211
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 214
    move-result-object v3

    .line 215
    check-cast v3, Ljava/lang/String;

    .line 217
    iget-object v7, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 219
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    move-result-object v3

    .line 223
    check-cast v3, Landroidx/constraintlayout/core/state/t$c;

    .line 225
    iget-object v3, v3, Landroidx/constraintlayout/core/state/t$c;->d:Landroidx/constraintlayout/core/motion/c;

    .line 227
    invoke-virtual {v3}, Landroidx/constraintlayout/core/motion/c;->y()F

    .line 230
    move-result v7

    .line 231
    invoke-virtual {v3}, Landroidx/constraintlayout/core/motion/c;->z()F

    .line 234
    move-result v3

    .line 235
    add-float/2addr v3, v7

    .line 236
    invoke-static {v5, v3}, Ljava/lang/Math;->min(FF)F

    .line 239
    move-result v5

    .line 240
    invoke-static {v6, v3}, Ljava/lang/Math;->max(FF)F

    .line 243
    move-result v6

    .line 244
    goto :goto_3

    .line 245
    :cond_8
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 247
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 250
    move-result-object v2

    .line 251
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 254
    move-result-object v2

    .line 255
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 258
    move-result v3

    .line 259
    if-eqz v3, :cond_a

    .line 261
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 264
    move-result-object v3

    .line 265
    check-cast v3, Ljava/lang/String;

    .line 267
    iget-object v7, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 269
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 272
    move-result-object v3

    .line 273
    check-cast v3, Landroidx/constraintlayout/core/state/t$c;

    .line 275
    iget-object v3, v3, Landroidx/constraintlayout/core/state/t$c;->d:Landroidx/constraintlayout/core/motion/c;

    .line 277
    invoke-virtual {v3}, Landroidx/constraintlayout/core/motion/c;->y()F

    .line 280
    move-result v7

    .line 281
    invoke-virtual {v3}, Landroidx/constraintlayout/core/motion/c;->z()F

    .line 284
    move-result v8

    .line 285
    add-float/2addr v8, v7

    .line 286
    sub-float v7, v8, v5

    .line 288
    mul-float/2addr v7, v0

    .line 289
    sub-float v9, v6, v5

    .line 291
    div-float/2addr v7, v9

    .line 292
    sub-float v7, v0, v7

    .line 294
    if-eqz v1, :cond_9

    .line 296
    sub-float v7, v6, v8

    .line 298
    div-float/2addr v7, v9

    .line 299
    mul-float/2addr v7, v0

    .line 300
    sub-float v7, v0, v7

    .line 302
    :cond_9
    sub-float v8, v4, v0

    .line 304
    div-float v8, v4, v8

    .line 306
    invoke-virtual {v3, v8}, Landroidx/constraintlayout/core/motion/c;->c0(F)V

    .line 309
    invoke-virtual {v3, v7}, Landroidx/constraintlayout/core/motion/c;->b0(F)V

    .line 312
    goto :goto_4

    .line 313
    :cond_a
    :goto_5
    return-void
.end method

.method public w()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 6
    return-void
.end method

.method public x(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method y()Landroidx/constraintlayout/core/state/t$b;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/state/t$b;

    .line 3
    invoke-direct {v0}, Landroidx/constraintlayout/core/state/t$b;-><init>()V

    .line 6
    iput-object v0, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 8
    return-object v0
.end method

.method public z(FIIFF)F
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroidx/constraintlayout/core/state/t$c;

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    iget-object v1, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 27
    if-eqz v1, :cond_5

    .line 29
    if-nez v0, :cond_1

    .line 31
    goto :goto_5

    .line 32
    :cond_1
    iget-object v2, v1, Landroidx/constraintlayout/core/state/t$b;->a:Ljava/lang/String;

    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x1

    .line 36
    const/4 v5, 0x0

    .line 37
    if-nez v2, :cond_3

    .line 39
    invoke-virtual {v1}, Landroidx/constraintlayout/core/state/t$b;->c()[F

    .line 42
    move-result-object p1

    .line 43
    iget p2, v0, Landroidx/constraintlayout/core/state/t$c;->j:I

    .line 45
    int-to-float p2, p2

    .line 46
    aget p3, p1, v5

    .line 48
    cmpl-float v0, p3, v3

    .line 50
    if-eqz v0, :cond_2

    .line 52
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 55
    move-result p1

    .line 56
    mul-float/2addr p1, p4

    .line 57
    :goto_1
    div-float/2addr p1, p2

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    aget p1, p1, v4

    .line 61
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 64
    move-result p1

    .line 65
    mul-float/2addr p1, p5

    .line 66
    goto :goto_1

    .line 67
    :goto_2
    iget-object p2, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 69
    invoke-virtual {p2}, Landroidx/constraintlayout/core/state/t$b;->d()F

    .line 72
    move-result p2

    .line 73
    mul-float/2addr p1, p2

    .line 74
    return p1

    .line 75
    :cond_3
    iget-object v0, p0, Landroidx/constraintlayout/core/state/t;->i:Ljava/util/HashMap;

    .line 77
    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Landroidx/constraintlayout/core/state/t$c;

    .line 83
    iget-object v1, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 85
    invoke-virtual {v1}, Landroidx/constraintlayout/core/state/t$b;->c()[F

    .line 88
    move-result-object v1

    .line 89
    iget-object v2, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 91
    invoke-virtual {v2}, Landroidx/constraintlayout/core/state/t$b;->e()[F

    .line 94
    move-result-object v2

    .line 95
    const/4 v6, 0x2

    .line 96
    new-array v6, v6, [F

    .line 98
    invoke-virtual {v0, p2, p3, p1, p0}, Landroidx/constraintlayout/core/state/t$c;->c(IIFLandroidx/constraintlayout/core/state/t;)V

    .line 101
    iget-object p2, v0, Landroidx/constraintlayout/core/state/t$c;->d:Landroidx/constraintlayout/core/motion/c;

    .line 103
    aget p3, v2, v5

    .line 105
    aget v0, v2, v4

    .line 107
    invoke-virtual {p2, p1, p3, v0, v6}, Landroidx/constraintlayout/core/motion/c;->u(FFF[F)V

    .line 110
    aget p1, v1, v5

    .line 112
    cmpl-float p2, p1, v3

    .line 114
    if-eqz p2, :cond_4

    .line 116
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 119
    move-result p1

    .line 120
    mul-float/2addr p1, p4

    .line 121
    aget p2, v6, v5

    .line 123
    :goto_3
    div-float/2addr p1, p2

    .line 124
    goto :goto_4

    .line 125
    :cond_4
    aget p1, v1, v4

    .line 127
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 130
    move-result p1

    .line 131
    mul-float/2addr p1, p5

    .line 132
    aget p2, v6, v4

    .line 134
    goto :goto_3

    .line 135
    :goto_4
    iget-object p2, p0, Landroidx/constraintlayout/core/state/t;->q:Landroidx/constraintlayout/core/state/t$b;

    .line 137
    invoke-virtual {p2}, Landroidx/constraintlayout/core/state/t$b;->d()F

    .line 140
    move-result p2

    .line 141
    mul-float/2addr p1, p2

    .line 142
    return p1

    .line 143
    :cond_5
    :goto_5
    if-eqz v0, :cond_6

    .line 145
    neg-float p1, p5

    .line 146
    iget p2, v0, Landroidx/constraintlayout/core/state/t$c;->j:I

    .line 148
    int-to-float p2, p2

    .line 149
    div-float/2addr p1, p2

    .line 150
    return p1

    .line 151
    :cond_6
    const/high16 p1, 0x3f800000    # 1.0f

    .line 153
    return p1
.end method
