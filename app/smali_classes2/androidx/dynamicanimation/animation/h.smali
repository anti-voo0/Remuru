.class public abstract Landroidx/dynamicanimation/animation/h;
.super Ljava/lang/Object;
.source "DynamicAnimation.java"

# interfaces
.implements Landroidx/dynamicanimation/animation/c$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/dynamicanimation/animation/h$s;,
        Landroidx/dynamicanimation/animation/h$q;,
        Landroidx/dynamicanimation/animation/h$r;,
        Landroidx/dynamicanimation/animation/h$p;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroidx/dynamicanimation/animation/h<",
        "TT;>;>",
        "Ljava/lang/Object;",
        "Landroidx/dynamicanimation/animation/c$c;"
    }
.end annotation


# static fields
.field public static final A:Landroidx/dynamicanimation/animation/h$s;

.field public static final B:F = 1.0f
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MinMaxConstant"
        }
    .end annotation
.end field

.field public static final C:F = 0.1f
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MinMaxConstant"
        }
    .end annotation
.end field

.field public static final D:F = 0.00390625f
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MinMaxConstant"
        }
    .end annotation
.end field

.field public static final E:F = 0.002f
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MinMaxConstant"
        }
    .end annotation
.end field

.field private static final F:F = 3.4028235E38f

.field private static final G:F = 0.75f

.field public static final n:Landroidx/dynamicanimation/animation/h$s;

.field public static final o:Landroidx/dynamicanimation/animation/h$s;

.field public static final p:Landroidx/dynamicanimation/animation/h$s;

.field public static final q:Landroidx/dynamicanimation/animation/h$s;

.field public static final r:Landroidx/dynamicanimation/animation/h$s;

.field public static final s:Landroidx/dynamicanimation/animation/h$s;

.field public static final t:Landroidx/dynamicanimation/animation/h$s;

.field public static final u:Landroidx/dynamicanimation/animation/h$s;

.field public static final v:Landroidx/dynamicanimation/animation/h$s;

.field public static final w:Landroidx/dynamicanimation/animation/h$s;

.field public static final x:Landroidx/dynamicanimation/animation/h$s;

.field public static final y:Landroidx/dynamicanimation/animation/h$s;

.field public static final z:Landroidx/dynamicanimation/animation/h$s;


# instance fields
.field a:F

.field b:F

.field c:Z

.field final d:Ljava/lang/Object;

.field final e:Landroidx/dynamicanimation/animation/j;

.field f:Z

.field g:F

.field h:F

.field private i:J

.field private j:F

.field private final k:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/dynamicanimation/animation/h$q;",
            ">;"
        }
    .end annotation
.end field

.field private final l:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/dynamicanimation/animation/h$r;",
            ">;"
        }
    .end annotation
.end field

.field private m:Landroidx/dynamicanimation/animation/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/dynamicanimation/animation/h$g;

    .line 3
    const-string v1, "translationX"

    .line 5
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 8
    sput-object v0, Landroidx/dynamicanimation/animation/h;->n:Landroidx/dynamicanimation/animation/h$s;

    .line 10
    new-instance v0, Landroidx/dynamicanimation/animation/h$h;

    .line 12
    const-string v1, "translationY"

    .line 14
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 17
    sput-object v0, Landroidx/dynamicanimation/animation/h;->o:Landroidx/dynamicanimation/animation/h$s;

    .line 19
    new-instance v0, Landroidx/dynamicanimation/animation/h$i;

    .line 21
    const-string v1, "translationZ"

    .line 23
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 26
    sput-object v0, Landroidx/dynamicanimation/animation/h;->p:Landroidx/dynamicanimation/animation/h$s;

    .line 28
    new-instance v0, Landroidx/dynamicanimation/animation/h$j;

    .line 30
    const-string v1, "scaleX"

    .line 32
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 35
    sput-object v0, Landroidx/dynamicanimation/animation/h;->q:Landroidx/dynamicanimation/animation/h$s;

    .line 37
    new-instance v0, Landroidx/dynamicanimation/animation/h$k;

    .line 39
    const-string v1, "scaleY"

    .line 41
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 44
    sput-object v0, Landroidx/dynamicanimation/animation/h;->r:Landroidx/dynamicanimation/animation/h$s;

    .line 46
    new-instance v0, Landroidx/dynamicanimation/animation/h$l;

    .line 48
    const-string v1, "rotation"

    .line 50
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 53
    sput-object v0, Landroidx/dynamicanimation/animation/h;->s:Landroidx/dynamicanimation/animation/h$s;

    .line 55
    new-instance v0, Landroidx/dynamicanimation/animation/h$m;

    .line 57
    const-string v1, "rotationX"

    .line 59
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 62
    sput-object v0, Landroidx/dynamicanimation/animation/h;->t:Landroidx/dynamicanimation/animation/h$s;

    .line 64
    new-instance v0, Landroidx/dynamicanimation/animation/h$n;

    .line 66
    const-string v1, "rotationY"

    .line 68
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 71
    sput-object v0, Landroidx/dynamicanimation/animation/h;->u:Landroidx/dynamicanimation/animation/h$s;

    .line 73
    new-instance v0, Landroidx/dynamicanimation/animation/h$o;

    .line 75
    const-string v1, "x"

    .line 77
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 80
    sput-object v0, Landroidx/dynamicanimation/animation/h;->v:Landroidx/dynamicanimation/animation/h$s;

    .line 82
    new-instance v0, Landroidx/dynamicanimation/animation/h$a;

    .line 84
    const-string v1, "y"

    .line 86
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 89
    sput-object v0, Landroidx/dynamicanimation/animation/h;->w:Landroidx/dynamicanimation/animation/h$s;

    .line 91
    new-instance v0, Landroidx/dynamicanimation/animation/h$b;

    .line 93
    const-string v1, "z"

    .line 95
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 98
    sput-object v0, Landroidx/dynamicanimation/animation/h;->x:Landroidx/dynamicanimation/animation/h$s;

    .line 100
    new-instance v0, Landroidx/dynamicanimation/animation/h$c;

    .line 102
    const-string v1, "alpha"

    .line 104
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 107
    sput-object v0, Landroidx/dynamicanimation/animation/h;->y:Landroidx/dynamicanimation/animation/h$s;

    .line 109
    new-instance v0, Landroidx/dynamicanimation/animation/h$d;

    .line 111
    const-string v1, "scrollX"

    .line 113
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 116
    sput-object v0, Landroidx/dynamicanimation/animation/h;->z:Landroidx/dynamicanimation/animation/h$s;

    .line 118
    new-instance v0, Landroidx/dynamicanimation/animation/h$e;

    .line 120
    const-string v1, "scrollY"

    .line 122
    invoke-direct {v0, v1}, Landroidx/dynamicanimation/animation/j;-><init>(Ljava/lang/String;)V

    .line 125
    sput-object v0, Landroidx/dynamicanimation/animation/h;->A:Landroidx/dynamicanimation/animation/h$s;

    .line 127
    return-void
.end method

.method constructor <init>(Landroidx/dynamicanimation/animation/k;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/dynamicanimation/animation/h;->a:F

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 3
    iput v0, p0, Landroidx/dynamicanimation/animation/h;->b:F

    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Landroidx/dynamicanimation/animation/h;->c:Z

    .line 5
    iput-boolean v1, p0, Landroidx/dynamicanimation/animation/h;->f:Z

    .line 6
    iput v0, p0, Landroidx/dynamicanimation/animation/h;->g:F

    neg-float v0, v0

    .line 7
    iput v0, p0, Landroidx/dynamicanimation/animation/h;->h:F

    const-wide/16 v0, 0x0

    .line 8
    iput-wide v0, p0, Landroidx/dynamicanimation/animation/h;->i:J

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/dynamicanimation/animation/h;->k:Ljava/util/ArrayList;

    .line 10
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/dynamicanimation/animation/h;->l:Ljava/util/ArrayList;

    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Landroidx/dynamicanimation/animation/h;->d:Ljava/lang/Object;

    .line 12
    new-instance v0, Landroidx/dynamicanimation/animation/h$f;

    const-string v1, "FloatValueHolder"

    invoke-direct {v0, p0, v1, p1}, Landroidx/dynamicanimation/animation/h$f;-><init>(Landroidx/dynamicanimation/animation/h;Ljava/lang/String;Landroidx/dynamicanimation/animation/k;)V

    iput-object v0, p0, Landroidx/dynamicanimation/animation/h;->e:Landroidx/dynamicanimation/animation/j;

    const/high16 p1, 0x3f800000    # 1.0f

    .line 13
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->j:F

    return-void
.end method

.method constructor <init>(Ljava/lang/Object;Landroidx/dynamicanimation/animation/j;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(TK;",
            "Landroidx/dynamicanimation/animation/j<",
            "TK;>;)V"
        }
    .end annotation

    .prologue
    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 15
    iput v0, p0, Landroidx/dynamicanimation/animation/h;->a:F

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 16
    iput v0, p0, Landroidx/dynamicanimation/animation/h;->b:F

    const/4 v1, 0x0

    .line 17
    iput-boolean v1, p0, Landroidx/dynamicanimation/animation/h;->c:Z

    .line 18
    iput-boolean v1, p0, Landroidx/dynamicanimation/animation/h;->f:Z

    .line 19
    iput v0, p0, Landroidx/dynamicanimation/animation/h;->g:F

    neg-float v0, v0

    .line 20
    iput v0, p0, Landroidx/dynamicanimation/animation/h;->h:F

    const-wide/16 v0, 0x0

    .line 21
    iput-wide v0, p0, Landroidx/dynamicanimation/animation/h;->i:J

    .line 22
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/dynamicanimation/animation/h;->k:Ljava/util/ArrayList;

    .line 23
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/dynamicanimation/animation/h;->l:Ljava/util/ArrayList;

    .line 24
    iput-object p1, p0, Landroidx/dynamicanimation/animation/h;->d:Ljava/lang/Object;

    .line 25
    iput-object p2, p0, Landroidx/dynamicanimation/animation/h;->e:Landroidx/dynamicanimation/animation/j;

    .line 26
    sget-object p1, Landroidx/dynamicanimation/animation/h;->s:Landroidx/dynamicanimation/animation/h$s;

    if-eq p2, p1, :cond_4

    sget-object p1, Landroidx/dynamicanimation/animation/h;->t:Landroidx/dynamicanimation/animation/h$s;

    if-eq p2, p1, :cond_4

    sget-object p1, Landroidx/dynamicanimation/animation/h;->u:Landroidx/dynamicanimation/animation/h$s;

    if-ne p2, p1, :cond_0

    goto :goto_1

    .line 27
    :cond_0
    sget-object p1, Landroidx/dynamicanimation/animation/h;->y:Landroidx/dynamicanimation/animation/h$s;

    if-ne p2, p1, :cond_1

    const/high16 p1, 0x3b800000    # 0.00390625f

    .line 28
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->j:F

    return-void

    .line 29
    :cond_1
    sget-object p1, Landroidx/dynamicanimation/animation/h;->q:Landroidx/dynamicanimation/animation/h$s;

    if-eq p2, p1, :cond_3

    sget-object p1, Landroidx/dynamicanimation/animation/h;->r:Landroidx/dynamicanimation/animation/h$s;

    if-ne p2, p1, :cond_2

    goto :goto_0

    :cond_2
    const/high16 p1, 0x3f800000    # 1.0f

    .line 30
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->j:F

    return-void

    :cond_3
    :goto_0
    const p1, 0x3b03126f    # 0.002f

    .line 31
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->j:F

    return-void

    :cond_4
    :goto_1
    const p1, 0x3dcccccd    # 0.1f

    .line 32
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->j:F

    return-void
.end method

.method private A()V
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/dynamicanimation/animation/h;->f:Z

    .line 3
    if-nez v0, :cond_2

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Landroidx/dynamicanimation/animation/h;->f:Z

    .line 8
    iget-boolean v0, p0, Landroidx/dynamicanimation/animation/h;->c:Z

    .line 10
    if-nez v0, :cond_0

    .line 12
    invoke-direct {p0}, Landroidx/dynamicanimation/animation/h;->i()F

    .line 15
    move-result v0

    .line 16
    iput v0, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 18
    :cond_0
    iget v0, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 20
    iget v1, p0, Landroidx/dynamicanimation/animation/h;->g:F

    .line 22
    cmpl-float v1, v0, v1

    .line 24
    if-gtz v1, :cond_1

    .line 26
    iget v1, p0, Landroidx/dynamicanimation/animation/h;->h:F

    .line 28
    cmpg-float v0, v0, v1

    .line 30
    if-ltz v0, :cond_1

    .line 32
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/h;->g()Landroidx/dynamicanimation/animation/c;

    .line 35
    move-result-object v0

    .line 36
    const-wide/16 v1, 0x0

    .line 38
    invoke-virtual {v0, p0, v1, v2}, Landroidx/dynamicanimation/animation/c;->d(Landroidx/dynamicanimation/animation/c$c;J)V

    .line 41
    return-void

    .line 42
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 44
    const-string v1, "Starting value need to be in between min value and max value"

    .line 46
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 49
    throw v0

    .line 50
    :cond_2
    return-void
.end method

.method private e(Z)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/dynamicanimation/animation/h;->f:Z

    .line 4
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/h;->g()Landroidx/dynamicanimation/animation/c;

    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1, p0}, Landroidx/dynamicanimation/animation/c;->l(Landroidx/dynamicanimation/animation/c$c;)V

    .line 11
    const-wide/16 v1, 0x0

    .line 13
    iput-wide v1, p0, Landroidx/dynamicanimation/animation/h;->i:J

    .line 15
    iput-boolean v0, p0, Landroidx/dynamicanimation/animation/h;->c:Z

    .line 17
    :goto_0
    iget-object v1, p0, Landroidx/dynamicanimation/animation/h;->k:Ljava/util/ArrayList;

    .line 19
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 22
    move-result v1

    .line 23
    if-ge v0, v1, :cond_1

    .line 25
    iget-object v1, p0, Landroidx/dynamicanimation/animation/h;->k:Ljava/util/ArrayList;

    .line 27
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_0

    .line 33
    iget-object v1, p0, Landroidx/dynamicanimation/animation/h;->k:Ljava/util/ArrayList;

    .line 35
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Landroidx/dynamicanimation/animation/h$q;

    .line 41
    iget v2, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 43
    iget v3, p0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 45
    invoke-interface {v1, p0, p1, v2, v3}, Landroidx/dynamicanimation/animation/h$q;->a(Landroidx/dynamicanimation/animation/h;ZFF)V

    .line 48
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iget-object p1, p0, Landroidx/dynamicanimation/animation/h;->k:Ljava/util/ArrayList;

    .line 53
    invoke-static {p1}, Landroidx/dynamicanimation/animation/h;->p(Ljava/util/ArrayList;)V

    .line 56
    return-void
.end method

.method private i()F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->e:Landroidx/dynamicanimation/animation/j;

    .line 3
    iget-object v1, p0, Landroidx/dynamicanimation/animation/h;->d:Ljava/lang/Object;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/dynamicanimation/animation/j;->b(Ljava/lang/Object;)F

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method private static o(Ljava/util/ArrayList;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/ArrayList<",
            "TT;>;TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 4
    move-result p1

    .line 5
    if-ltz p1, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, p1, v0}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 11
    :cond_0
    return-void
.end method

.method private static p(Ljava/util/ArrayList;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/ArrayList<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 7
    :goto_0
    if-ltz v0, :cond_1

    .line 9
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    if-nez v1, :cond_0

    .line 15
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 18
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-void
.end method


# virtual methods
.method abstract B(J)Z
.end method

.method public a(J)Z
    .locals 4
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY:Landroidx/annotation/c1$a;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/dynamicanimation/animation/h;->i:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v2, v0, v2

    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_0

    .line 10
    iput-wide p1, p0, Landroidx/dynamicanimation/animation/h;->i:J

    .line 12
    iget p1, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 14
    invoke-virtual {p0, p1}, Landroidx/dynamicanimation/animation/h;->u(F)V

    .line 17
    return v3

    .line 18
    :cond_0
    sub-long v0, p1, v0

    .line 20
    iput-wide p1, p0, Landroidx/dynamicanimation/animation/h;->i:J

    .line 22
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/h;->g()Landroidx/dynamicanimation/animation/c;

    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Landroidx/dynamicanimation/animation/c;->g()F

    .line 29
    move-result p1

    .line 30
    const/4 p2, 0x0

    .line 31
    cmpl-float p2, p1, p2

    .line 33
    if-nez p2, :cond_1

    .line 35
    const-wide/32 p1, 0x7fffffff

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    long-to-float p2, v0

    .line 40
    div-float/2addr p2, p1

    .line 41
    float-to-long p1, p2

    .line 42
    :goto_0
    invoke-virtual {p0, p1, p2}, Landroidx/dynamicanimation/animation/h;->B(J)Z

    .line 45
    move-result p1

    .line 46
    iget p2, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 48
    iget v0, p0, Landroidx/dynamicanimation/animation/h;->g:F

    .line 50
    invoke-static {p2, v0}, Ljava/lang/Math;->min(FF)F

    .line 53
    move-result p2

    .line 54
    iput p2, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 56
    iget v0, p0, Landroidx/dynamicanimation/animation/h;->h:F

    .line 58
    invoke-static {p2, v0}, Ljava/lang/Math;->max(FF)F

    .line 61
    move-result p2

    .line 62
    iput p2, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 64
    invoke-virtual {p0, p2}, Landroidx/dynamicanimation/animation/h;->u(F)V

    .line 67
    if-eqz p1, :cond_2

    .line 69
    invoke-direct {p0, v3}, Landroidx/dynamicanimation/animation/h;->e(Z)V

    .line 72
    :cond_2
    return p1
.end method

.method public b(Landroidx/dynamicanimation/animation/h$q;)Landroidx/dynamicanimation/animation/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/dynamicanimation/animation/h$q;",
            ")TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->k:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->k:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    :cond_0
    return-object p0
.end method

.method public c(Landroidx/dynamicanimation/animation/h$r;)Landroidx/dynamicanimation/animation/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/dynamicanimation/animation/h$r;",
            ")TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/h;->m()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->l:Ljava/util/ArrayList;

    .line 9
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->l:Ljava/util/ArrayList;

    .line 17
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    :cond_0
    return-object p0

    .line 21
    :cond_1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 23
    const-string v0, "Error: Update listeners must be added beforethe animation."

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1
.end method

.method public d()V
    .locals 2
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/h;->g()Landroidx/dynamicanimation/animation/c;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/dynamicanimation/animation/c;->k()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-boolean v0, p0, Landroidx/dynamicanimation/animation/h;->f:Z

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    invoke-direct {p0, v0}, Landroidx/dynamicanimation/animation/h;->e(Z)V

    .line 19
    :cond_0
    return-void

    .line 20
    :cond_1
    new-instance v0, Landroid/util/AndroidRuntimeException;

    .line 22
    const-string v1, "Animations may only be canceled from the same thread as the animation handler"

    .line 24
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 27
    throw v0
.end method

.method abstract f(FF)F
.end method

.method public g()Landroidx/dynamicanimation/animation/c;
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->m:Landroidx/dynamicanimation/animation/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-static {}, Landroidx/dynamicanimation/animation/c;->h()Landroidx/dynamicanimation/animation/c;

    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public h()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/dynamicanimation/animation/h;->j:F

    .line 3
    return v0
.end method

.method public j()Landroidx/dynamicanimation/animation/m;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->m:Landroidx/dynamicanimation/animation/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/dynamicanimation/animation/c;->i()Landroidx/dynamicanimation/animation/m;

    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-static {}, Landroidx/dynamicanimation/animation/c;->h()Landroidx/dynamicanimation/animation/c;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/dynamicanimation/animation/c;->i()Landroidx/dynamicanimation/animation/m;

    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method k()F
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/dynamicanimation/animation/h;->j:F

    .line 3
    const/high16 v1, 0x3f400000    # 0.75f

    .line 5
    mul-float/2addr v0, v1

    .line 6
    return v0
.end method

.method abstract l(FF)Z
.end method

.method public m()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/dynamicanimation/animation/h;->f:Z

    .line 3
    return v0
.end method

.method public n(Landroidx/dynamicanimation/animation/h$q;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->k:Ljava/util/ArrayList;

    .line 3
    invoke-static {v0, p1}, Landroidx/dynamicanimation/animation/h;->o(Ljava/util/ArrayList;Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public q(Landroidx/dynamicanimation/animation/h$r;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->l:Ljava/util/ArrayList;

    .line 3
    invoke-static {v0, p1}, Landroidx/dynamicanimation/animation/h;->o(Ljava/util/ArrayList;Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public r(F)Landroidx/dynamicanimation/animation/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TT;"
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->g:F

    .line 3
    return-object p0
.end method

.method public s(F)Landroidx/dynamicanimation/animation/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TT;"
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->h:F

    .line 3
    return-object p0
.end method

.method public t(F)Landroidx/dynamicanimation/animation/h;
    .locals 1
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            fromInclusive = false
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TT;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, p1, v0

    .line 4
    if-lez v0, :cond_0

    .line 6
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->j:F

    .line 8
    const/high16 v0, 0x3f400000    # 0.75f

    .line 10
    mul-float/2addr p1, v0

    .line 11
    invoke-virtual {p0, p1}, Landroidx/dynamicanimation/animation/h;->y(F)V

    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 17
    const-string v0, "Minimum visible change must be positive."

    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    throw p1
.end method

.method u(F)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->e:Landroidx/dynamicanimation/animation/j;

    .line 3
    iget-object v1, p0, Landroidx/dynamicanimation/animation/h;->d:Ljava/lang/Object;

    .line 5
    invoke-virtual {v0, v1, p1}, Landroidx/dynamicanimation/animation/j;->c(Ljava/lang/Object;F)V

    .line 8
    const/4 p1, 0x0

    .line 9
    :goto_0
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->l:Ljava/util/ArrayList;

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 14
    move-result v0

    .line 15
    if-ge p1, v0, :cond_1

    .line 17
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->l:Ljava/util/ArrayList;

    .line 19
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->l:Ljava/util/ArrayList;

    .line 27
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroidx/dynamicanimation/animation/h$r;

    .line 33
    iget v1, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 35
    iget v2, p0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 37
    invoke-interface {v0, p0, v1, v2}, Landroidx/dynamicanimation/animation/h$r;->h(Landroidx/dynamicanimation/animation/h;FF)V

    .line 40
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    iget-object p1, p0, Landroidx/dynamicanimation/animation/h;->l:Ljava/util/ArrayList;

    .line 45
    invoke-static {p1}, Landroidx/dynamicanimation/animation/h;->p(Ljava/util/ArrayList;)V

    .line 48
    return-void
.end method

.method public v(Landroidx/dynamicanimation/animation/m;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/dynamicanimation/animation/h;->m:Landroidx/dynamicanimation/animation/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/dynamicanimation/animation/c;->i()Landroidx/dynamicanimation/animation/m;

    .line 8
    move-result-object v0

    .line 9
    if-ne v0, p1, :cond_0

    .line 11
    return-void

    .line 12
    :cond_0
    iget-boolean v0, p0, Landroidx/dynamicanimation/animation/h;->f:Z

    .line 14
    if-nez v0, :cond_1

    .line 16
    new-instance v0, Landroidx/dynamicanimation/animation/c;

    .line 18
    invoke-direct {v0, p1}, Landroidx/dynamicanimation/animation/c;-><init>(Landroidx/dynamicanimation/animation/m;)V

    .line 21
    iput-object v0, p0, Landroidx/dynamicanimation/animation/h;->m:Landroidx/dynamicanimation/animation/c;

    .line 23
    return-void

    .line 24
    :cond_1
    new-instance p1, Landroid/util/AndroidRuntimeException;

    .line 26
    const-string v0, "Animations are still running and the animationhandler should not be set at this timming"

    .line 28
    invoke-direct {p1, v0}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 31
    throw p1
.end method

.method public w(F)Landroidx/dynamicanimation/animation/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TT;"
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->b:F

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/dynamicanimation/animation/h;->c:Z

    .line 6
    return-object p0
.end method

.method public x(F)Landroidx/dynamicanimation/animation/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(F)TT;"
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/dynamicanimation/animation/h;->a:F

    .line 3
    return-object p0
.end method

.method abstract y(F)V
.end method

.method public z()V
    .locals 2
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/dynamicanimation/animation/h;->g()Landroidx/dynamicanimation/animation/c;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/dynamicanimation/animation/c;->k()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    iget-boolean v0, p0, Landroidx/dynamicanimation/animation/h;->f:Z

    .line 13
    if-nez v0, :cond_0

    .line 15
    invoke-direct {p0}, Landroidx/dynamicanimation/animation/h;->A()V

    .line 18
    :cond_0
    return-void

    .line 19
    :cond_1
    new-instance v0, Landroid/util/AndroidRuntimeException;

    .line 21
    const-string v1, "Animations may only be started on the same thread as the animation handler"

    .line 23
    invoke-direct {v0, v1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    .line 26
    throw v0
.end method
