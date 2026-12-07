.class public Landroidx/constraintlayout/core/dsl/c;
.super Ljava/lang/Object;
.source "Constraint.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/dsl/c$d;,
        Landroidx/constraintlayout/core/dsl/c$e;,
        Landroidx/constraintlayout/core/dsl/c$g;,
        Landroidx/constraintlayout/core/dsl/c$h;,
        Landroidx/constraintlayout/core/dsl/c$c;,
        Landroidx/constraintlayout/core/dsl/c$b;,
        Landroidx/constraintlayout/core/dsl/c$a;,
        Landroidx/constraintlayout/core/dsl/c$f;
    }
.end annotation


# static fields
.field public static final J:Landroidx/constraintlayout/core/dsl/c;

.field static K:I

.field static L:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/constraintlayout/core/dsl/c$c;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private A:I

.field private B:I

.field private C:I

.field private D:I

.field private E:F

.field private F:F

.field private G:[Ljava/lang/String;

.field private H:Z

.field private I:Z

.field private final a:Ljava/lang/String;

.field b:Ljava/lang/String;

.field c:Ljava/lang/String;

.field private d:Landroidx/constraintlayout/core/dsl/c$d;

.field private e:Landroidx/constraintlayout/core/dsl/c$d;

.field private f:Landroidx/constraintlayout/core/dsl/c$g;

.field private g:Landroidx/constraintlayout/core/dsl/c$g;

.field private h:Landroidx/constraintlayout/core/dsl/c$d;

.field private i:Landroidx/constraintlayout/core/dsl/c$d;

.field private j:Landroidx/constraintlayout/core/dsl/c$g;

.field private k:I

.field private l:I

.field private m:F

.field private n:F

.field private o:Ljava/lang/String;

.field private p:Ljava/lang/String;

.field private q:I

.field private r:F

.field private s:I

.field private t:I

.field private u:F

.field private v:F

.field private w:Landroidx/constraintlayout/core/dsl/c$c;

.field private x:Landroidx/constraintlayout/core/dsl/c$c;

.field private y:Landroidx/constraintlayout/core/dsl/c$b;

.field private z:Landroidx/constraintlayout/core/dsl/c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/dsl/c;

    .line 3
    const-string v1, "parent"

    .line 5
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/dsl/c;-><init>(Ljava/lang/String;)V

    .line 8
    sput-object v0, Landroidx/constraintlayout/core/dsl/c;->J:Landroidx/constraintlayout/core/dsl/c;

    .line 10
    const/high16 v0, -0x80000000

    .line 12
    sput v0, Landroidx/constraintlayout/core/dsl/c;->K:I

    .line 14
    new-instance v0, Ljava/util/HashMap;

    .line 16
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 19
    sput-object v0, Landroidx/constraintlayout/core/dsl/c;->L:Ljava/util/Map;

    .line 21
    sget-object v1, Landroidx/constraintlayout/core/dsl/c$c;->SPREAD:Landroidx/constraintlayout/core/dsl/c$c;

    .line 23
    const-string v2, "spread"

    .line 25
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    sget-object v0, Landroidx/constraintlayout/core/dsl/c;->L:Ljava/util/Map;

    .line 30
    sget-object v1, Landroidx/constraintlayout/core/dsl/c$c;->SPREAD_INSIDE:Landroidx/constraintlayout/core/dsl/c$c;

    .line 32
    const-string v2, "spread_inside"

    .line 34
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    sget-object v0, Landroidx/constraintlayout/core/dsl/c;->L:Ljava/util/Map;

    .line 39
    sget-object v1, Landroidx/constraintlayout/core/dsl/c$c;->PACKED:Landroidx/constraintlayout/core/dsl/c$c;

    .line 41
    const-string v2, "packed"

    .line 43
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->b:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->c:Ljava/lang/String;

    .line 9
    new-instance v1, Landroidx/constraintlayout/core/dsl/c$d;

    .line 11
    sget-object v2, Landroidx/constraintlayout/core/dsl/c$e;->LEFT:Landroidx/constraintlayout/core/dsl/c$e;

    .line 13
    invoke-direct {v1, p0, v2}, Landroidx/constraintlayout/core/dsl/c$d;-><init>(Landroidx/constraintlayout/core/dsl/c;Landroidx/constraintlayout/core/dsl/c$e;)V

    .line 16
    iput-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->d:Landroidx/constraintlayout/core/dsl/c$d;

    .line 18
    new-instance v1, Landroidx/constraintlayout/core/dsl/c$d;

    .line 20
    sget-object v2, Landroidx/constraintlayout/core/dsl/c$e;->RIGHT:Landroidx/constraintlayout/core/dsl/c$e;

    .line 22
    invoke-direct {v1, p0, v2}, Landroidx/constraintlayout/core/dsl/c$d;-><init>(Landroidx/constraintlayout/core/dsl/c;Landroidx/constraintlayout/core/dsl/c$e;)V

    .line 25
    iput-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->e:Landroidx/constraintlayout/core/dsl/c$d;

    .line 27
    new-instance v1, Landroidx/constraintlayout/core/dsl/c$g;

    .line 29
    sget-object v2, Landroidx/constraintlayout/core/dsl/c$h;->TOP:Landroidx/constraintlayout/core/dsl/c$h;

    .line 31
    invoke-direct {v1, p0, v2}, Landroidx/constraintlayout/core/dsl/c$g;-><init>(Landroidx/constraintlayout/core/dsl/c;Landroidx/constraintlayout/core/dsl/c$h;)V

    .line 34
    iput-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->f:Landroidx/constraintlayout/core/dsl/c$g;

    .line 36
    new-instance v1, Landroidx/constraintlayout/core/dsl/c$g;

    .line 38
    sget-object v2, Landroidx/constraintlayout/core/dsl/c$h;->BOTTOM:Landroidx/constraintlayout/core/dsl/c$h;

    .line 40
    invoke-direct {v1, p0, v2}, Landroidx/constraintlayout/core/dsl/c$g;-><init>(Landroidx/constraintlayout/core/dsl/c;Landroidx/constraintlayout/core/dsl/c$h;)V

    .line 43
    iput-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->g:Landroidx/constraintlayout/core/dsl/c$g;

    .line 45
    new-instance v1, Landroidx/constraintlayout/core/dsl/c$d;

    .line 47
    sget-object v2, Landroidx/constraintlayout/core/dsl/c$e;->START:Landroidx/constraintlayout/core/dsl/c$e;

    .line 49
    invoke-direct {v1, p0, v2}, Landroidx/constraintlayout/core/dsl/c$d;-><init>(Landroidx/constraintlayout/core/dsl/c;Landroidx/constraintlayout/core/dsl/c$e;)V

    .line 52
    iput-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->h:Landroidx/constraintlayout/core/dsl/c$d;

    .line 54
    new-instance v1, Landroidx/constraintlayout/core/dsl/c$d;

    .line 56
    sget-object v2, Landroidx/constraintlayout/core/dsl/c$e;->END:Landroidx/constraintlayout/core/dsl/c$e;

    .line 58
    invoke-direct {v1, p0, v2}, Landroidx/constraintlayout/core/dsl/c$d;-><init>(Landroidx/constraintlayout/core/dsl/c;Landroidx/constraintlayout/core/dsl/c$e;)V

    .line 61
    iput-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->i:Landroidx/constraintlayout/core/dsl/c$d;

    .line 63
    new-instance v1, Landroidx/constraintlayout/core/dsl/c$g;

    .line 65
    sget-object v2, Landroidx/constraintlayout/core/dsl/c$h;->BASELINE:Landroidx/constraintlayout/core/dsl/c$h;

    .line 67
    invoke-direct {v1, p0, v2}, Landroidx/constraintlayout/core/dsl/c$g;-><init>(Landroidx/constraintlayout/core/dsl/c;Landroidx/constraintlayout/core/dsl/c$h;)V

    .line 70
    iput-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->j:Landroidx/constraintlayout/core/dsl/c$g;

    .line 72
    sget v1, Landroidx/constraintlayout/core/dsl/c;->K:I

    .line 74
    iput v1, p0, Landroidx/constraintlayout/core/dsl/c;->k:I

    .line 76
    iput v1, p0, Landroidx/constraintlayout/core/dsl/c;->l:I

    .line 78
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 80
    iput v2, p0, Landroidx/constraintlayout/core/dsl/c;->m:F

    .line 82
    iput v2, p0, Landroidx/constraintlayout/core/dsl/c;->n:F

    .line 84
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->o:Ljava/lang/String;

    .line 86
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->p:Ljava/lang/String;

    .line 88
    const/high16 v3, -0x80000000

    .line 90
    iput v3, p0, Landroidx/constraintlayout/core/dsl/c;->q:I

    .line 92
    iput v2, p0, Landroidx/constraintlayout/core/dsl/c;->r:F

    .line 94
    iput v3, p0, Landroidx/constraintlayout/core/dsl/c;->s:I

    .line 96
    iput v3, p0, Landroidx/constraintlayout/core/dsl/c;->t:I

    .line 98
    iput v2, p0, Landroidx/constraintlayout/core/dsl/c;->u:F

    .line 100
    iput v2, p0, Landroidx/constraintlayout/core/dsl/c;->v:F

    .line 102
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->w:Landroidx/constraintlayout/core/dsl/c$c;

    .line 104
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->x:Landroidx/constraintlayout/core/dsl/c$c;

    .line 106
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->y:Landroidx/constraintlayout/core/dsl/c$b;

    .line 108
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->z:Landroidx/constraintlayout/core/dsl/c$b;

    .line 110
    iput v1, p0, Landroidx/constraintlayout/core/dsl/c;->A:I

    .line 112
    iput v1, p0, Landroidx/constraintlayout/core/dsl/c;->B:I

    .line 114
    iput v1, p0, Landroidx/constraintlayout/core/dsl/c;->C:I

    .line 116
    iput v1, p0, Landroidx/constraintlayout/core/dsl/c;->D:I

    .line 118
    iput v2, p0, Landroidx/constraintlayout/core/dsl/c;->E:F

    .line 120
    iput v2, p0, Landroidx/constraintlayout/core/dsl/c;->F:F

    .line 122
    iput-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->G:[Ljava/lang/String;

    .line 124
    const/4 v0, 0x0

    .line 125
    iput-boolean v0, p0, Landroidx/constraintlayout/core/dsl/c;->H:Z

    .line 127
    iput-boolean v0, p0, Landroidx/constraintlayout/core/dsl/c;->I:Z

    .line 129
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/c;->a:Ljava/lang/String;

    .line 131
    return-void
.end method

.method static synthetic a(Landroidx/constraintlayout/core/dsl/c;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/constraintlayout/core/dsl/c;->a:Ljava/lang/String;

    .line 3
    return-object p0
.end method


# virtual methods
.method public A()Landroidx/constraintlayout/core/dsl/c$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->x:Landroidx/constraintlayout/core/dsl/c$c;

    .line 3
    return-object v0
.end method

.method public A0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->A:I

    .line 3
    return-void
.end method

.method public B()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->u:F

    .line 3
    return v0
.end method

.method public B0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->C:I

    .line 3
    return-void
.end method

.method public C()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->k:I

    .line 3
    return v0
.end method

.method public C0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->E:F

    .line 3
    return-void
.end method

.method public D()Landroidx/constraintlayout/core/dsl/c$b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->y:Landroidx/constraintlayout/core/dsl/c$b;

    .line 3
    return-object v0
.end method

.method public E()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->A:I

    .line 3
    return v0
.end method

.method public F()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->C:I

    .line 3
    return v0
.end method

.method public G()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->E:F

    .line 3
    return v0
.end method

.method public H()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/dsl/c;->I:Z

    .line 3
    return v0
.end method

.method public I()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/dsl/c;->H:Z

    .line 3
    return v0
.end method

.method public J(Landroidx/constraintlayout/core/dsl/c$g;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/dsl/c;->K(Landroidx/constraintlayout/core/dsl/c$g;I)V

    .line 5
    return-void
.end method

.method public K(Landroidx/constraintlayout/core/dsl/c$g;I)V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Landroidx/constraintlayout/core/dsl/c;->L(Landroidx/constraintlayout/core/dsl/c$g;II)V

    .line 6
    return-void
.end method

.method public L(Landroidx/constraintlayout/core/dsl/c$g;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->j:Landroidx/constraintlayout/core/dsl/c$g;

    .line 3
    iput-object p1, v0, Landroidx/constraintlayout/core/dsl/c$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 5
    iput p2, v0, Landroidx/constraintlayout/core/dsl/c$a;->c:I

    .line 7
    iput p3, v0, Landroidx/constraintlayout/core/dsl/c$a;->d:I

    .line 9
    return-void
.end method

.method public M(Landroidx/constraintlayout/core/dsl/c$g;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/dsl/c;->N(Landroidx/constraintlayout/core/dsl/c$g;I)V

    .line 5
    return-void
.end method

.method public N(Landroidx/constraintlayout/core/dsl/c$g;I)V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Landroidx/constraintlayout/core/dsl/c;->O(Landroidx/constraintlayout/core/dsl/c$g;II)V

    .line 6
    return-void
.end method

.method public O(Landroidx/constraintlayout/core/dsl/c$g;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->g:Landroidx/constraintlayout/core/dsl/c$g;

    .line 3
    iput-object p1, v0, Landroidx/constraintlayout/core/dsl/c$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 5
    iput p2, v0, Landroidx/constraintlayout/core/dsl/c$a;->c:I

    .line 7
    iput p3, v0, Landroidx/constraintlayout/core/dsl/c$a;->d:I

    .line 9
    return-void
.end method

.method public P(Landroidx/constraintlayout/core/dsl/c$d;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/dsl/c;->Q(Landroidx/constraintlayout/core/dsl/c$d;I)V

    .line 5
    return-void
.end method

.method public Q(Landroidx/constraintlayout/core/dsl/c$d;I)V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Landroidx/constraintlayout/core/dsl/c;->R(Landroidx/constraintlayout/core/dsl/c$d;II)V

    .line 6
    return-void
.end method

.method public R(Landroidx/constraintlayout/core/dsl/c$d;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->i:Landroidx/constraintlayout/core/dsl/c$d;

    .line 3
    iput-object p1, v0, Landroidx/constraintlayout/core/dsl/c$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 5
    iput p2, v0, Landroidx/constraintlayout/core/dsl/c$a;->c:I

    .line 7
    iput p3, v0, Landroidx/constraintlayout/core/dsl/c$a;->d:I

    .line 9
    return-void
.end method

.method public S(Landroidx/constraintlayout/core/dsl/c$d;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/dsl/c;->T(Landroidx/constraintlayout/core/dsl/c$d;I)V

    .line 5
    return-void
.end method

.method public T(Landroidx/constraintlayout/core/dsl/c$d;I)V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Landroidx/constraintlayout/core/dsl/c;->U(Landroidx/constraintlayout/core/dsl/c$d;II)V

    .line 6
    return-void
.end method

.method public U(Landroidx/constraintlayout/core/dsl/c$d;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->d:Landroidx/constraintlayout/core/dsl/c$d;

    .line 3
    iput-object p1, v0, Landroidx/constraintlayout/core/dsl/c$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 5
    iput p2, v0, Landroidx/constraintlayout/core/dsl/c$a;->c:I

    .line 7
    iput p3, v0, Landroidx/constraintlayout/core/dsl/c$a;->d:I

    .line 9
    return-void
.end method

.method public V(Landroidx/constraintlayout/core/dsl/c$d;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/dsl/c;->W(Landroidx/constraintlayout/core/dsl/c$d;I)V

    .line 5
    return-void
.end method

.method public W(Landroidx/constraintlayout/core/dsl/c$d;I)V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Landroidx/constraintlayout/core/dsl/c;->X(Landroidx/constraintlayout/core/dsl/c$d;II)V

    .line 6
    return-void
.end method

.method public X(Landroidx/constraintlayout/core/dsl/c$d;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->e:Landroidx/constraintlayout/core/dsl/c$d;

    .line 3
    iput-object p1, v0, Landroidx/constraintlayout/core/dsl/c$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 5
    iput p2, v0, Landroidx/constraintlayout/core/dsl/c$a;->c:I

    .line 7
    iput p3, v0, Landroidx/constraintlayout/core/dsl/c$a;->d:I

    .line 9
    return-void
.end method

.method public Y(Landroidx/constraintlayout/core/dsl/c$d;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/dsl/c;->Z(Landroidx/constraintlayout/core/dsl/c$d;I)V

    .line 5
    return-void
.end method

.method public Z(Landroidx/constraintlayout/core/dsl/c$d;I)V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Landroidx/constraintlayout/core/dsl/c;->a0(Landroidx/constraintlayout/core/dsl/c$d;II)V

    .line 6
    return-void
.end method

.method public a0(Landroidx/constraintlayout/core/dsl/c$d;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->h:Landroidx/constraintlayout/core/dsl/c$d;

    .line 3
    iput-object p1, v0, Landroidx/constraintlayout/core/dsl/c$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 5
    iput p2, v0, Landroidx/constraintlayout/core/dsl/c$a;->c:I

    .line 7
    iput p3, v0, Landroidx/constraintlayout/core/dsl/c$a;->d:I

    .line 9
    return-void
.end method

.method protected b(Ljava/lang/StringBuilder;Ljava/lang/String;F)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const-string p2, ":"

    .line 13
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 19
    const-string p2, ",\n"

    .line 21
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    return-void
.end method

.method public b0(Landroidx/constraintlayout/core/dsl/c$g;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/dsl/c;->c0(Landroidx/constraintlayout/core/dsl/c$g;I)V

    .line 5
    return-void
.end method

.method public c([Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "["

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    array-length v2, p1

    .line 10
    if-ge v1, v2, :cond_1

    .line 12
    const-string v2, "\'"

    .line 14
    if-nez v1, :cond_0

    .line 16
    move-object v3, v2

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const-string v3, ",\'"

    .line 20
    :goto_1
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    aget-object v3, p1, v1

    .line 25
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const-string p1, "]"

    .line 36
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method public c0(Landroidx/constraintlayout/core/dsl/c$g;I)V
    .locals 1

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    invoke-virtual {p0, p1, p2, v0}, Landroidx/constraintlayout/core/dsl/c;->d0(Landroidx/constraintlayout/core/dsl/c$g;II)V

    .line 6
    return-void
.end method

.method public d()Landroidx/constraintlayout/core/dsl/c$g;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->j:Landroidx/constraintlayout/core/dsl/c$g;

    .line 3
    return-object v0
.end method

.method public d0(Landroidx/constraintlayout/core/dsl/c$g;II)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->f:Landroidx/constraintlayout/core/dsl/c$g;

    .line 3
    iput-object p1, v0, Landroidx/constraintlayout/core/dsl/c$a;->b:Landroidx/constraintlayout/core/dsl/c$a;

    .line 5
    iput p2, v0, Landroidx/constraintlayout/core/dsl/c$a;->c:I

    .line 7
    iput p3, v0, Landroidx/constraintlayout/core/dsl/c$a;->d:I

    .line 9
    return-void
.end method

.method public e()Landroidx/constraintlayout/core/dsl/c$g;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->g:Landroidx/constraintlayout/core/dsl/c$g;

    .line 3
    return-object v0
.end method

.method public e0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->r:F

    .line 3
    return-void
.end method

.method public f()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->r:F

    .line 3
    return v0
.end method

.method public f0(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/c;->p:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public g()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->p:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public g0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->q:I

    .line 3
    return-void
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->q:I

    .line 3
    return v0
.end method

.method public h0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/constraintlayout/core/dsl/c;->I:Z

    .line 3
    return-void
.end method

.method public i()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->o:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public i0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/constraintlayout/core/dsl/c;->H:Z

    .line 3
    return-void
.end method

.method public j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->s:I

    .line 3
    return v0
.end method

.method public j0(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/c;->o:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->t:I

    .line 3
    return v0
.end method

.method public k0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->s:I

    .line 3
    return-void
.end method

.method public l()Landroidx/constraintlayout/core/dsl/c$d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->i:Landroidx/constraintlayout/core/dsl/c$d;

    .line 3
    return-object v0
.end method

.method public l0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->t:I

    .line 3
    return-void
.end method

.method public m()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->l:I

    .line 3
    return v0
.end method

.method public m0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->l:I

    .line 3
    return-void
.end method

.method public n()Landroidx/constraintlayout/core/dsl/c$b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->z:Landroidx/constraintlayout/core/dsl/c$b;

    .line 3
    return-object v0
.end method

.method public n0(Landroidx/constraintlayout/core/dsl/c$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/c;->z:Landroidx/constraintlayout/core/dsl/c$b;

    .line 3
    return-void
.end method

.method public o()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->B:I

    .line 3
    return v0
.end method

.method public o0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->B:I

    .line 3
    return-void
.end method

.method public p()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->D:I

    .line 3
    return v0
.end method

.method public p0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->D:I

    .line 3
    return-void
.end method

.method public q()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->F:F

    .line 3
    return v0
.end method

.method public q0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->F:F

    .line 3
    return-void
.end method

.method public r()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->m:F

    .line 3
    return v0
.end method

.method public r0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->m:F

    .line 3
    return-void
.end method

.method public s()Landroidx/constraintlayout/core/dsl/c$c;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->w:Landroidx/constraintlayout/core/dsl/c$c;

    .line 3
    return-object v0
.end method

.method public s0(Landroidx/constraintlayout/core/dsl/c$c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/c;->w:Landroidx/constraintlayout/core/dsl/c$c;

    .line 3
    return-void
.end method

.method public t()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->v:F

    .line 3
    return v0
.end method

.method public t0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->v:F

    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 11

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    iget-object v2, p0, Landroidx/constraintlayout/core/dsl/c;->a:Ljava/lang/String;

    .line 10
    const-string v3, ":{\n"

    .line 12
    invoke-static {v1, v2, v3}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->d:Landroidx/constraintlayout/core/dsl/c$d;

    .line 21
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/dsl/c$a;->a(Ljava/lang/StringBuilder;)V

    .line 24
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->e:Landroidx/constraintlayout/core/dsl/c$d;

    .line 26
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/dsl/c$a;->a(Ljava/lang/StringBuilder;)V

    .line 29
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->f:Landroidx/constraintlayout/core/dsl/c$g;

    .line 31
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/dsl/c$a;->a(Ljava/lang/StringBuilder;)V

    .line 34
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->g:Landroidx/constraintlayout/core/dsl/c$g;

    .line 36
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/dsl/c$a;->a(Ljava/lang/StringBuilder;)V

    .line 39
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->h:Landroidx/constraintlayout/core/dsl/c$d;

    .line 41
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/dsl/c$a;->a(Ljava/lang/StringBuilder;)V

    .line 44
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->i:Landroidx/constraintlayout/core/dsl/c$d;

    .line 46
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/dsl/c$a;->a(Ljava/lang/StringBuilder;)V

    .line 49
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->j:Landroidx/constraintlayout/core/dsl/c$g;

    .line 51
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/dsl/c$a;->a(Ljava/lang/StringBuilder;)V

    .line 54
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->k:I

    .line 56
    sget v2, Landroidx/constraintlayout/core/dsl/c;->K:I

    .line 58
    const-string v3, ",\n"

    .line 60
    if-eq v1, v2, :cond_0

    .line 62
    const-string v1, "width:"

    .line 64
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->k:I

    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    :cond_0
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->l:I

    .line 77
    sget v2, Landroidx/constraintlayout/core/dsl/c;->K:I

    .line 79
    if-eq v1, v2, :cond_1

    .line 81
    const-string v1, "height:"

    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->l:I

    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 91
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    :cond_1
    const-string v1, "horizontalBias"

    .line 96
    iget v2, p0, Landroidx/constraintlayout/core/dsl/c;->m:F

    .line 98
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/dsl/c;->b(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 101
    const-string v1, "verticalBias"

    .line 103
    iget v2, p0, Landroidx/constraintlayout/core/dsl/c;->n:F

    .line 105
    invoke-virtual {p0, v0, v1, v2}, Landroidx/constraintlayout/core/dsl/c;->b(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 108
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->o:Ljava/lang/String;

    .line 110
    const-string v2, "\',\n"

    .line 112
    if-eqz v1, :cond_2

    .line 114
    const-string v1, "dimensionRatio:\'"

    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->o:Ljava/lang/String;

    .line 121
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    :cond_2
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->p:Ljava/lang/String;

    .line 129
    const-string v4, "\'"

    .line 131
    if-eqz v1, :cond_7

    .line 133
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->r:F

    .line 135
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 138
    move-result v1

    .line 139
    const/high16 v5, -0x80000000

    .line 141
    if-eqz v1, :cond_3

    .line 143
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->q:I

    .line 145
    if-eq v1, v5, :cond_7

    .line 147
    :cond_3
    const-string v1, "circular:[\'"

    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->p:Ljava/lang/String;

    .line 154
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->r:F

    .line 162
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 165
    move-result v1

    .line 166
    const-string v6, ","

    .line 168
    if-nez v1, :cond_4

    .line 170
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->r:F

    .line 175
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 178
    :cond_4
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->q:I

    .line 180
    if-eq v1, v5, :cond_6

    .line 182
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->r:F

    .line 184
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 187
    move-result v1

    .line 188
    if-eqz v1, :cond_5

    .line 190
    const-string v1, ",0,"

    .line 192
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 195
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->q:I

    .line 197
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 200
    goto :goto_0

    .line 201
    :cond_5
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->q:I

    .line 206
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 209
    :cond_6
    :goto_0
    const-string v1, "],\n"

    .line 211
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    :cond_7
    const-string v1, "verticalWeight"

    .line 216
    iget v5, p0, Landroidx/constraintlayout/core/dsl/c;->u:F

    .line 218
    invoke-virtual {p0, v0, v1, v5}, Landroidx/constraintlayout/core/dsl/c;->b(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 221
    const-string v1, "horizontalWeight"

    .line 223
    iget v5, p0, Landroidx/constraintlayout/core/dsl/c;->v:F

    .line 225
    invoke-virtual {p0, v0, v1, v5}, Landroidx/constraintlayout/core/dsl/c;->b(Ljava/lang/StringBuilder;Ljava/lang/String;F)V

    .line 228
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->w:Landroidx/constraintlayout/core/dsl/c$c;

    .line 230
    if-eqz v1, :cond_8

    .line 232
    const-string v1, "horizontalChainStyle:\'"

    .line 234
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 237
    sget-object v1, Landroidx/constraintlayout/core/dsl/c;->L:Ljava/util/Map;

    .line 239
    iget-object v5, p0, Landroidx/constraintlayout/core/dsl/c;->w:Landroidx/constraintlayout/core/dsl/c$c;

    .line 241
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    move-result-object v1

    .line 245
    check-cast v1, Ljava/lang/String;

    .line 247
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    :cond_8
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->x:Landroidx/constraintlayout/core/dsl/c$c;

    .line 255
    if-eqz v1, :cond_9

    .line 257
    const-string v1, "verticalChainStyle:\'"

    .line 259
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    sget-object v1, Landroidx/constraintlayout/core/dsl/c;->L:Ljava/util/Map;

    .line 264
    iget-object v5, p0, Landroidx/constraintlayout/core/dsl/c;->x:Landroidx/constraintlayout/core/dsl/c$c;

    .line 266
    invoke-interface {v1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    move-result-object v1

    .line 270
    check-cast v1, Ljava/lang/String;

    .line 272
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    :cond_9
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->y:Landroidx/constraintlayout/core/dsl/c$b;

    .line 280
    const-string v5, ",min:"

    .line 282
    const-string v6, ",max:"

    .line 284
    const-string v7, "width:\'"

    .line 286
    const-string v8, "},\n"

    .line 288
    if-eqz v1, :cond_d

    .line 290
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->A:I

    .line 292
    sget v9, Landroidx/constraintlayout/core/dsl/c;->K:I

    .line 294
    if-ne v1, v9, :cond_a

    .line 296
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->C:I

    .line 298
    if-ne v1, v9, :cond_a

    .line 300
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 303
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->y:Landroidx/constraintlayout/core/dsl/c$b;

    .line 305
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 308
    move-result-object v1

    .line 309
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 312
    move-result-object v1

    .line 313
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 319
    goto :goto_1

    .line 320
    :cond_a
    const-string v1, "width:{value:\'"

    .line 322
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 325
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->y:Landroidx/constraintlayout/core/dsl/c$b;

    .line 327
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 330
    move-result-object v1

    .line 331
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 334
    move-result-object v1

    .line 335
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 338
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 341
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->A:I

    .line 343
    sget v9, Landroidx/constraintlayout/core/dsl/c;->K:I

    .line 345
    if-eq v1, v9, :cond_b

    .line 347
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 350
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->A:I

    .line 352
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 355
    :cond_b
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->C:I

    .line 357
    sget v9, Landroidx/constraintlayout/core/dsl/c;->K:I

    .line 359
    if-eq v1, v9, :cond_c

    .line 361
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 364
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->C:I

    .line 366
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 369
    :cond_c
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 372
    :cond_d
    :goto_1
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->z:Landroidx/constraintlayout/core/dsl/c$b;

    .line 374
    const-string v9, "height:\'"

    .line 376
    if-eqz v1, :cond_11

    .line 378
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->B:I

    .line 380
    sget v10, Landroidx/constraintlayout/core/dsl/c;->K:I

    .line 382
    if-ne v1, v10, :cond_e

    .line 384
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->D:I

    .line 386
    if-ne v1, v10, :cond_e

    .line 388
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 391
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->z:Landroidx/constraintlayout/core/dsl/c$b;

    .line 393
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 396
    move-result-object v1

    .line 397
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 400
    move-result-object v1

    .line 401
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 404
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 407
    goto :goto_2

    .line 408
    :cond_e
    const-string v1, "height:{value:\'"

    .line 410
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 413
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->z:Landroidx/constraintlayout/core/dsl/c$b;

    .line 415
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 418
    move-result-object v1

    .line 419
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 422
    move-result-object v1

    .line 423
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 426
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 429
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->B:I

    .line 431
    sget v2, Landroidx/constraintlayout/core/dsl/c;->K:I

    .line 433
    if-eq v1, v2, :cond_f

    .line 435
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 438
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->B:I

    .line 440
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 443
    :cond_f
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->D:I

    .line 445
    sget v2, Landroidx/constraintlayout/core/dsl/c;->K:I

    .line 447
    if-eq v1, v2, :cond_10

    .line 449
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 452
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->D:I

    .line 454
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 457
    :cond_10
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 460
    :cond_11
    :goto_2
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->E:F

    .line 462
    float-to-double v1, v1

    .line 463
    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    .line 466
    move-result v1

    .line 467
    const-string v2, "%\',\n"

    .line 469
    if-nez v1, :cond_12

    .line 471
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 474
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->E:F

    .line 476
    float-to-int v1, v1

    .line 477
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 480
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 483
    :cond_12
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->F:F

    .line 485
    float-to-double v4, v1

    .line 486
    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    .line 489
    move-result v1

    .line 490
    if-nez v1, :cond_13

    .line 492
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 495
    iget v1, p0, Landroidx/constraintlayout/core/dsl/c;->F:F

    .line 497
    float-to-int v1, v1

    .line 498
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 501
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 504
    :cond_13
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->G:[Ljava/lang/String;

    .line 506
    if-eqz v1, :cond_14

    .line 508
    const-string v1, "referenceIds:"

    .line 510
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 513
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/c;->G:[Ljava/lang/String;

    .line 515
    invoke-virtual {p0, v1}, Landroidx/constraintlayout/core/dsl/c;->c([Ljava/lang/String;)Ljava/lang/String;

    .line 518
    move-result-object v1

    .line 519
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 522
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 525
    :cond_14
    iget-boolean v1, p0, Landroidx/constraintlayout/core/dsl/c;->H:Z

    .line 527
    if-eqz v1, :cond_15

    .line 529
    const-string v1, "constrainedWidth:"

    .line 531
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 534
    iget-boolean v1, p0, Landroidx/constraintlayout/core/dsl/c;->H:Z

    .line 536
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 539
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 542
    :cond_15
    iget-boolean v1, p0, Landroidx/constraintlayout/core/dsl/c;->I:Z

    .line 544
    if-eqz v1, :cond_16

    .line 546
    const-string v1, "constrainedHeight:"

    .line 548
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 551
    iget-boolean v1, p0, Landroidx/constraintlayout/core/dsl/c;->I:Z

    .line 553
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 556
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 559
    :cond_16
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 562
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 565
    move-result-object v0

    .line 566
    return-object v0
.end method

.method public u()Landroidx/constraintlayout/core/dsl/c$d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->d:Landroidx/constraintlayout/core/dsl/c$d;

    .line 3
    return-object v0
.end method

.method public u0([Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/c;->G:[Ljava/lang/String;

    .line 3
    return-void
.end method

.method public v()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->G:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public v0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->n:F

    .line 3
    return-void
.end method

.method public w()Landroidx/constraintlayout/core/dsl/c$d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->e:Landroidx/constraintlayout/core/dsl/c$d;

    .line 3
    return-object v0
.end method

.method public w0(Landroidx/constraintlayout/core/dsl/c$c;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/c;->x:Landroidx/constraintlayout/core/dsl/c$c;

    .line 3
    return-void
.end method

.method public x()Landroidx/constraintlayout/core/dsl/c$d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->h:Landroidx/constraintlayout/core/dsl/c$d;

    .line 3
    return-object v0
.end method

.method public x0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->u:F

    .line 3
    return-void
.end method

.method public y()Landroidx/constraintlayout/core/dsl/c$g;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/c;->f:Landroidx/constraintlayout/core/dsl/c$g;

    .line 3
    return-object v0
.end method

.method public y0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/dsl/c;->k:I

    .line 3
    return-void
.end method

.method public z()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/dsl/c;->n:F

    .line 3
    return v0
.end method

.method public z0(Landroidx/constraintlayout/core/dsl/c$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/c;->y:Landroidx/constraintlayout/core/dsl/c$b;

    .line 3
    return-void
.end method
