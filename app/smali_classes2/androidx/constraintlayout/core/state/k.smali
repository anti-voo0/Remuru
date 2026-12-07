.class public Landroidx/constraintlayout/core/state/k;
.super Ljava/lang/Object;
.source "State.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/state/k$d;,
        Landroidx/constraintlayout/core/state/k$c;,
        Landroidx/constraintlayout/core/state/k$e;,
        Landroidx/constraintlayout/core/state/k$a;,
        Landroidx/constraintlayout/core/state/k$b;
    }
.end annotation


# static fields
.field static final k:I = -0x1

.field static final l:I = 0x0

.field static final m:I = 0x1

.field static final n:I = 0x2

.field public static final o:Ljava/lang/Integer;


# instance fields
.field private a:Landroidx/constraintlayout/core/state/d;

.field private b:Z

.field protected c:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Object;",
            "Landroidx/constraintlayout/core/state/h;",
            ">;"
        }
    .end annotation
.end field

.field protected d:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Object;",
            "Landroidx/constraintlayout/core/state/f;",
            ">;"
        }
    .end annotation
.end field

.field e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public final f:Landroidx/constraintlayout/core/state/a;

.field private g:I

.field h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field i:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/e;",
            ">;"
        }
    .end annotation
.end field

.field j:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    move-result-object v0

    .line 6
    sput-object v0, Landroidx/constraintlayout/core/state/k;->o:Ljava/lang/Integer;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Landroidx/constraintlayout/core/state/k;->b:Z

    .line 7
    new-instance v1, Ljava/util/HashMap;

    .line 9
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 12
    iput-object v1, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 14
    new-instance v1, Ljava/util/HashMap;

    .line 16
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 19
    iput-object v1, p0, Landroidx/constraintlayout/core/state/k;->d:Ljava/util/HashMap;

    .line 21
    new-instance v1, Ljava/util/HashMap;

    .line 23
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 26
    iput-object v1, p0, Landroidx/constraintlayout/core/state/k;->e:Ljava/util/HashMap;

    .line 28
    new-instance v1, Landroidx/constraintlayout/core/state/a;

    .line 30
    invoke-direct {v1, p0}, Landroidx/constraintlayout/core/state/a;-><init>(Landroidx/constraintlayout/core/state/k;)V

    .line 33
    iput-object v1, p0, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 35
    const/4 v2, 0x0

    .line 36
    iput v2, p0, Landroidx/constraintlayout/core/state/k;->g:I

    .line 38
    new-instance v2, Ljava/util/ArrayList;

    .line 40
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 43
    iput-object v2, p0, Landroidx/constraintlayout/core/state/k;->h:Ljava/util/ArrayList;

    .line 45
    new-instance v2, Ljava/util/ArrayList;

    .line 47
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 50
    iput-object v2, p0, Landroidx/constraintlayout/core/state/k;->i:Ljava/util/ArrayList;

    .line 52
    iput-boolean v0, p0, Landroidx/constraintlayout/core/state/k;->j:Z

    .line 54
    sget-object v0, Landroidx/constraintlayout/core/state/k;->o:Ljava/lang/Integer;

    .line 56
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/state/a;->c(Ljava/lang/Object;)V

    .line 59
    iget-object v2, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 61
    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    return-void
.end method

.method private i()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "__HELPER_KEY_"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/constraintlayout/core/state/k;->g:I

    .line 10
    add-int/lit8 v2, v1, 0x1

    .line 12
    iput v2, p0, Landroidx/constraintlayout/core/state/k;->g:I

    .line 14
    const-string v2, "__"

    .line 16
    invoke-static {v0, v1, v2}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method


# virtual methods
.method public A()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/state/k;->b:Z

    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 5
    return v0
.end method

.method public B(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/state/a;->z0(Ljava/lang/Object;)V

    .line 10
    :cond_0
    return-void
.end method

.method C(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/h;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/constraintlayout/core/state/h;

    .line 9
    return-object p1
.end method

.method public D()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 23
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Landroidx/constraintlayout/core/state/h;

    .line 29
    invoke-interface {v1}, Landroidx/constraintlayout/core/state/h;->a()Landroidx/constraintlayout/core/widgets/e;

    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->R0()V

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 39
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 42
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 44
    sget-object v1, Landroidx/constraintlayout/core/state/k;->o:Ljava/lang/Integer;

    .line 46
    iget-object v2, p0, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 48
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->d:Ljava/util/HashMap;

    .line 53
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 56
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->e:Ljava/util/HashMap;

    .line 58
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 61
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->h:Ljava/util/ArrayList;

    .line 63
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 66
    const/4 v0, 0x1

    .line 67
    iput-boolean v0, p0, Landroidx/constraintlayout/core/state/k;->j:Z

    .line 69
    return-void
.end method

.method public E(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->G()Landroidx/constraintlayout/core/state/e;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/e;->t(I)Z

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public F(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->Y()Landroidx/constraintlayout/core/state/e;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/e;->t(I)Z

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public G(Landroidx/constraintlayout/core/state/d;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/k;->a:Landroidx/constraintlayout/core/state/d;

    .line 3
    return-void
.end method

.method public H(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/k;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/a;->t0(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/a;

    .line 6
    return-object p0
.end method

.method public I(Z)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/constraintlayout/core/state/k;->b:Z

    .line 3
    return-void
.end method

.method public J(Z)V
    .locals 0

    .prologue
    .line 1
    xor-int/lit8 p1, p1, 0x1

    .line 3
    iput-boolean p1, p0, Landroidx/constraintlayout/core/state/k;->b:Z

    .line 5
    return-void
.end method

.method public K(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {v0, p2}, Landroidx/constraintlayout/core/state/a;->w0(Ljava/lang/String;)V

    .line 10
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->e:Ljava/util/HashMap;

    .line 12
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    iget-object v1, p0, Landroidx/constraintlayout/core/state/k;->e:Ljava/util/HashMap;

    .line 25
    invoke-virtual {v1, p2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->e:Ljava/util/HashMap;

    .line 31
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object p2

    .line 35
    move-object v0, p2

    .line 36
    check-cast v0, Ljava/util/ArrayList;

    .line 38
    :goto_0
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    :cond_1
    return-void
.end method

.method public L(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/k;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/a;->A0(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/a;

    .line 6
    return-object p0
.end method

.method public M()Landroidx/constraintlayout/core/state/helpers/j;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Landroidx/constraintlayout/core/state/k$d;->VERTICAL_CHAIN:Landroidx/constraintlayout/core/state/k$d;

    .line 4
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/core/state/k;->u(Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$d;)Landroidx/constraintlayout/core/state/f;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/constraintlayout/core/state/helpers/j;

    .line 10
    return-object v0
.end method

.method public varargs N([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/j;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Landroidx/constraintlayout/core/state/k$d;->VERTICAL_CHAIN:Landroidx/constraintlayout/core/state/k$d;

    .line 4
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/core/state/k;->u(Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$d;)Landroidx/constraintlayout/core/state/f;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/constraintlayout/core/state/helpers/j;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/f;->P0([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/f;

    .line 13
    return-object v0
.end method

.method public O(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/h;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/state/k;->s(Ljava/lang/Object;I)Landroidx/constraintlayout/core/state/helpers/h;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public P(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/k;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/k;->L(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/k;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public a(Landroidx/constraintlayout/core/widgets/f;)V
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/o;->q2()V

    .line 4
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 6
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->Y()Landroidx/constraintlayout/core/state/e;

    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, p0, p1, v1}, Landroidx/constraintlayout/core/state/e;->j(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/widgets/e;I)V

    .line 14
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 16
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->G()Landroidx/constraintlayout/core/state/e;

    .line 19
    move-result-object v0

    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-virtual {v0, p0, p1, v2}, Landroidx/constraintlayout/core/state/e;->j(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/widgets/e;I)V

    .line 24
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->d:Ljava/util/HashMap;

    .line 26
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 29
    move-result-object v0

    .line 30
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 33
    move-result-object v0

    .line 34
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_2

    .line 40
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    move-result-object v2

    .line 44
    iget-object v3, p0, Landroidx/constraintlayout/core/state/k;->d:Ljava/util/HashMap;

    .line 46
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    move-result-object v3

    .line 50
    check-cast v3, Landroidx/constraintlayout/core/state/f;

    .line 52
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/f;->R0()Landroidx/constraintlayout/core/widgets/j;

    .line 55
    move-result-object v3

    .line 56
    if-eqz v3, :cond_0

    .line 58
    iget-object v4, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 60
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    move-result-object v4

    .line 64
    check-cast v4, Landroidx/constraintlayout/core/state/h;

    .line 66
    if-nez v4, :cond_1

    .line 68
    invoke-virtual {p0, v2}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 71
    move-result-object v4

    .line 72
    :cond_1
    invoke-interface {v4, v3}, Landroidx/constraintlayout/core/state/h;->b(Landroidx/constraintlayout/core/widgets/e;)V

    .line 75
    goto :goto_0

    .line 76
    :cond_2
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 78
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 81
    move-result-object v0

    .line 82
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 85
    move-result-object v0

    .line 86
    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 89
    move-result v2

    .line 90
    if-eqz v2, :cond_5

    .line 92
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 95
    move-result-object v2

    .line 96
    iget-object v3, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 98
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    move-result-object v3

    .line 102
    check-cast v3, Landroidx/constraintlayout/core/state/h;

    .line 104
    iget-object v4, p0, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 106
    if-eq v3, v4, :cond_3

    .line 108
    invoke-interface {v3}, Landroidx/constraintlayout/core/state/h;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 111
    move-result-object v4

    .line 112
    instance-of v4, v4, Landroidx/constraintlayout/core/state/f;

    .line 114
    if-eqz v4, :cond_3

    .line 116
    invoke-interface {v3}, Landroidx/constraintlayout/core/state/h;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 119
    move-result-object v3

    .line 120
    check-cast v3, Landroidx/constraintlayout/core/state/f;

    .line 122
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/f;->R0()Landroidx/constraintlayout/core/widgets/j;

    .line 125
    move-result-object v3

    .line 126
    if-eqz v3, :cond_3

    .line 128
    iget-object v4, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 130
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    move-result-object v4

    .line 134
    check-cast v4, Landroidx/constraintlayout/core/state/h;

    .line 136
    if-nez v4, :cond_4

    .line 138
    invoke-virtual {p0, v2}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 141
    move-result-object v4

    .line 142
    :cond_4
    invoke-interface {v4, v3}, Landroidx/constraintlayout/core/state/h;->b(Landroidx/constraintlayout/core/widgets/e;)V

    .line 145
    goto :goto_1

    .line 146
    :cond_5
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 148
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 151
    move-result-object v0

    .line 152
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 155
    move-result-object v0

    .line 156
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 159
    move-result v2

    .line 160
    if-eqz v2, :cond_8

    .line 162
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 165
    move-result-object v2

    .line 166
    iget-object v3, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 168
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 171
    move-result-object v2

    .line 172
    check-cast v2, Landroidx/constraintlayout/core/state/h;

    .line 174
    iget-object v3, p0, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 176
    if-eq v2, v3, :cond_7

    .line 178
    invoke-interface {v2}, Landroidx/constraintlayout/core/state/h;->a()Landroidx/constraintlayout/core/widgets/e;

    .line 181
    move-result-object v3

    .line 182
    invoke-interface {v2}, Landroidx/constraintlayout/core/state/h;->getKey()Ljava/lang/Object;

    .line 185
    move-result-object v4

    .line 186
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 189
    move-result-object v4

    .line 190
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/core/widgets/e;->k1(Ljava/lang/String;)V

    .line 193
    const/4 v4, 0x0

    .line 194
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/core/widgets/e;->T1(Landroidx/constraintlayout/core/widgets/e;)V

    .line 197
    invoke-interface {v2}, Landroidx/constraintlayout/core/state/h;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 200
    move-result-object v4

    .line 201
    instance-of v4, v4, Landroidx/constraintlayout/core/state/helpers/h;

    .line 203
    if-eqz v4, :cond_6

    .line 205
    invoke-interface {v2}, Landroidx/constraintlayout/core/state/h;->apply()V

    .line 208
    :cond_6
    invoke-virtual {p1, v3}, Landroidx/constraintlayout/core/widgets/o;->a(Landroidx/constraintlayout/core/widgets/e;)V

    .line 211
    goto :goto_2

    .line 212
    :cond_7
    invoke-interface {v2, p1}, Landroidx/constraintlayout/core/state/h;->b(Landroidx/constraintlayout/core/widgets/e;)V

    .line 215
    goto :goto_2

    .line 216
    :cond_8
    iget-object p1, p0, Landroidx/constraintlayout/core/state/k;->d:Ljava/util/HashMap;

    .line 218
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 221
    move-result-object p1

    .line 222
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 225
    move-result-object p1

    .line 226
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 229
    move-result v0

    .line 230
    if-eqz v0, :cond_b

    .line 232
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 235
    move-result-object v0

    .line 236
    iget-object v2, p0, Landroidx/constraintlayout/core/state/k;->d:Ljava/util/HashMap;

    .line 238
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 241
    move-result-object v0

    .line 242
    check-cast v0, Landroidx/constraintlayout/core/state/f;

    .line 244
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/f;->R0()Landroidx/constraintlayout/core/widgets/j;

    .line 247
    move-result-object v2

    .line 248
    if-eqz v2, :cond_a

    .line 250
    iget-object v2, v0, Landroidx/constraintlayout/core/state/f;->o0:Ljava/util/ArrayList;

    .line 252
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 255
    move-result v3

    .line 256
    move v4, v1

    .line 257
    :goto_4
    if-ge v4, v3, :cond_9

    .line 259
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 262
    move-result-object v5

    .line 263
    add-int/lit8 v4, v4, 0x1

    .line 265
    iget-object v6, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 267
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 270
    move-result-object v5

    .line 271
    check-cast v5, Landroidx/constraintlayout/core/state/h;

    .line 273
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/f;->R0()Landroidx/constraintlayout/core/widgets/j;

    .line 276
    move-result-object v6

    .line 277
    invoke-interface {v5}, Landroidx/constraintlayout/core/state/h;->a()Landroidx/constraintlayout/core/widgets/e;

    .line 280
    move-result-object v5

    .line 281
    invoke-virtual {v6, v5}, Landroidx/constraintlayout/core/widgets/j;->a(Landroidx/constraintlayout/core/widgets/e;)V

    .line 284
    goto :goto_4

    .line 285
    :cond_9
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/f;->apply()V

    .line 288
    goto :goto_3

    .line 289
    :cond_a
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/f;->apply()V

    .line 292
    goto :goto_3

    .line 293
    :cond_b
    iget-object p1, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 295
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 298
    move-result-object p1

    .line 299
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 302
    move-result-object p1

    .line 303
    :cond_c
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 306
    move-result v0

    .line 307
    if-eqz v0, :cond_10

    .line 309
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 312
    move-result-object v0

    .line 313
    iget-object v2, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 315
    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 318
    move-result-object v0

    .line 319
    check-cast v0, Landroidx/constraintlayout/core/state/h;

    .line 321
    iget-object v2, p0, Landroidx/constraintlayout/core/state/k;->f:Landroidx/constraintlayout/core/state/a;

    .line 323
    if-eq v0, v2, :cond_c

    .line 325
    invoke-interface {v0}, Landroidx/constraintlayout/core/state/h;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 328
    move-result-object v2

    .line 329
    instance-of v2, v2, Landroidx/constraintlayout/core/state/f;

    .line 331
    if-eqz v2, :cond_c

    .line 333
    invoke-interface {v0}, Landroidx/constraintlayout/core/state/h;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 336
    move-result-object v2

    .line 337
    check-cast v2, Landroidx/constraintlayout/core/state/f;

    .line 339
    invoke-virtual {v2}, Landroidx/constraintlayout/core/state/f;->R0()Landroidx/constraintlayout/core/widgets/j;

    .line 342
    move-result-object v3

    .line 343
    if-eqz v3, :cond_c

    .line 345
    iget-object v2, v2, Landroidx/constraintlayout/core/state/f;->o0:Ljava/util/ArrayList;

    .line 347
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 350
    move-result v4

    .line 351
    move v5, v1

    .line 352
    :goto_6
    if-ge v5, v4, :cond_f

    .line 354
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 357
    move-result-object v6

    .line 358
    add-int/lit8 v5, v5, 0x1

    .line 360
    iget-object v7, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 362
    invoke-virtual {v7, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 365
    move-result-object v7

    .line 366
    check-cast v7, Landroidx/constraintlayout/core/state/h;

    .line 368
    if-eqz v7, :cond_d

    .line 370
    invoke-interface {v7}, Landroidx/constraintlayout/core/state/h;->a()Landroidx/constraintlayout/core/widgets/e;

    .line 373
    move-result-object v6

    .line 374
    invoke-virtual {v3, v6}, Landroidx/constraintlayout/core/widgets/j;->a(Landroidx/constraintlayout/core/widgets/e;)V

    .line 377
    goto :goto_6

    .line 378
    :cond_d
    instance-of v7, v6, Landroidx/constraintlayout/core/state/h;

    .line 380
    if-eqz v7, :cond_e

    .line 382
    check-cast v6, Landroidx/constraintlayout/core/state/h;

    .line 384
    invoke-interface {v6}, Landroidx/constraintlayout/core/state/h;->a()Landroidx/constraintlayout/core/widgets/e;

    .line 387
    move-result-object v6

    .line 388
    invoke-virtual {v3, v6}, Landroidx/constraintlayout/core/widgets/j;->a(Landroidx/constraintlayout/core/widgets/e;)V

    .line 391
    goto :goto_6

    .line 392
    :cond_e
    sget-object v7, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 394
    new-instance v8, Ljava/lang/StringBuilder;

    .line 396
    const-string v9, "couldn\'t find reference for "

    .line 398
    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 401
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 404
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 407
    move-result-object v6

    .line 408
    invoke-virtual {v7, v6}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 411
    goto :goto_6

    .line 412
    :cond_f
    invoke-interface {v0}, Landroidx/constraintlayout/core/state/h;->apply()V

    .line 415
    goto :goto_5

    .line 416
    :cond_10
    iget-object p1, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 418
    invoke-virtual {p1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 421
    move-result-object p1

    .line 422
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 425
    move-result-object p1

    .line 426
    :cond_11
    :goto_7
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 429
    move-result v0

    .line 430
    if-eqz v0, :cond_12

    .line 432
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 435
    move-result-object v0

    .line 436
    iget-object v1, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 438
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 441
    move-result-object v1

    .line 442
    check-cast v1, Landroidx/constraintlayout/core/state/h;

    .line 444
    invoke-interface {v1}, Landroidx/constraintlayout/core/state/h;->apply()V

    .line 447
    invoke-interface {v1}, Landroidx/constraintlayout/core/state/h;->a()Landroidx/constraintlayout/core/widgets/e;

    .line 450
    move-result-object v1

    .line 451
    if-eqz v1, :cond_11

    .line 453
    if-eqz v0, :cond_11

    .line 455
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 458
    move-result-object v0

    .line 459
    iput-object v0, v1, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 461
    goto :goto_7

    .line 462
    :cond_12
    return-void
.end method

.method public b(Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$c;)Landroidx/constraintlayout/core/state/helpers/c;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroidx/constraintlayout/core/state/a;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/constraintlayout/core/state/a;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 14
    move-result-object v0

    .line 15
    instance-of v0, v0, Landroidx/constraintlayout/core/state/helpers/c;

    .line 17
    if-nez v0, :cond_1

    .line 19
    :cond_0
    new-instance v0, Landroidx/constraintlayout/core/state/helpers/c;

    .line 21
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/state/helpers/c;-><init>(Landroidx/constraintlayout/core/state/k;)V

    .line 24
    invoke-virtual {v0, p2}, Landroidx/constraintlayout/core/state/helpers/c;->U0(Landroidx/constraintlayout/core/state/k$c;)V

    .line 27
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/state/a;->s0(Landroidx/constraintlayout/core/state/helpers/e;)V

    .line 30
    :cond_1
    invoke-virtual {p1}, Landroidx/constraintlayout/core/state/a;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 33
    move-result-object p1

    .line 34
    check-cast p1, Landroidx/constraintlayout/core/state/helpers/c;

    .line 36
    return-object p1
.end method

.method public c(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->h:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Landroidx/constraintlayout/core/state/k;->j:Z

    .line 9
    return-void
.end method

.method public varargs d([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/a;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Landroidx/constraintlayout/core/state/k$d;->ALIGN_HORIZONTALLY:Landroidx/constraintlayout/core/state/k$d;

    .line 4
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/core/state/k;->u(Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$d;)Landroidx/constraintlayout/core/state/f;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/constraintlayout/core/state/helpers/a;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/f;->P0([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/f;

    .line 13
    return-object v0
.end method

.method public varargs e([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/b;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Landroidx/constraintlayout/core/state/k$d;->ALIGN_VERTICALLY:Landroidx/constraintlayout/core/state/k$d;

    .line 4
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/core/state/k;->u(Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$d;)Landroidx/constraintlayout/core/state/f;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/constraintlayout/core/state/helpers/b;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/f;->P0([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/f;

    .line 13
    return-object v0
.end method

.method public f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/constraintlayout/core/state/h;

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/k;->h(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 17
    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/a;->c(Ljava/lang/Object;)V

    .line 23
    :cond_0
    instance-of p1, v0, Landroidx/constraintlayout/core/state/a;

    .line 25
    if-eqz p1, :cond_1

    .line 27
    check-cast v0, Landroidx/constraintlayout/core/state/a;

    .line 29
    return-object v0

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    return-object p1
.end method

.method public g(Ljava/lang/Object;)I
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Ljava/lang/Float;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    instance-of v0, p1, Ljava/lang/Integer;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    check-cast p1, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method public h(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    new-instance p1, Landroidx/constraintlayout/core/state/a;

    .line 3
    invoke-direct {p1, p0}, Landroidx/constraintlayout/core/state/a;-><init>(Landroidx/constraintlayout/core/state/k;)V

    .line 6
    return-object p1
.end method

.method public j()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 10
    move-result-object v0

    .line 11
    :goto_0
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
    invoke-virtual {p0, v1}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 24
    move-result-object v2

    .line 25
    if-nez v2, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v2, v1}, Landroidx/constraintlayout/core/state/a;->z0(Ljava/lang/Object;)V

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    return-void
.end method

.method k()Landroidx/constraintlayout/core/state/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->a:Landroidx/constraintlayout/core/state/d;

    .line 3
    return-object v0
.end method

.method public l(Ljava/lang/Object;Z)Landroidx/constraintlayout/core/state/helpers/f;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroidx/constraintlayout/core/state/a;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/constraintlayout/core/state/a;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 14
    move-result-object v0

    .line 15
    instance-of v0, v0, Landroidx/constraintlayout/core/state/helpers/f;

    .line 17
    if-nez v0, :cond_2

    .line 19
    :cond_0
    if-eqz p2, :cond_1

    .line 21
    new-instance p2, Landroidx/constraintlayout/core/state/helpers/f;

    .line 23
    sget-object v0, Landroidx/constraintlayout/core/state/k$d;->VERTICAL_FLOW:Landroidx/constraintlayout/core/state/k$d;

    .line 25
    invoke-direct {p2, p0, v0}, Landroidx/constraintlayout/core/state/helpers/f;-><init>(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/state/k$d;)V

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    new-instance p2, Landroidx/constraintlayout/core/state/helpers/f;

    .line 31
    sget-object v0, Landroidx/constraintlayout/core/state/k$d;->HORIZONTAL_FLOW:Landroidx/constraintlayout/core/state/k$d;

    .line 33
    invoke-direct {p2, p0, v0}, Landroidx/constraintlayout/core/state/helpers/f;-><init>(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/state/k$d;)V

    .line 36
    :goto_0
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/state/a;->s0(Landroidx/constraintlayout/core/state/helpers/e;)V

    .line 39
    :cond_2
    invoke-virtual {p1}, Landroidx/constraintlayout/core/state/a;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Landroidx/constraintlayout/core/state/helpers/f;

    .line 45
    return-object p1
.end method

.method public m(Ljava/lang/Object;Ljava/lang/String;)Landroidx/constraintlayout/core/state/helpers/g;
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Landroidx/constraintlayout/core/state/a;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/constraintlayout/core/state/a;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 14
    move-result-object v0

    .line 15
    instance-of v0, v0, Landroidx/constraintlayout/core/state/helpers/g;

    .line 17
    if-nez v0, :cond_3

    .line 19
    :cond_0
    sget-object v0, Landroidx/constraintlayout/core/state/k$d;->GRID:Landroidx/constraintlayout/core/state/k$d;

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p2, v1}, Ljava/lang/String;->charAt(I)C

    .line 25
    move-result v2

    .line 26
    const/16 v3, 0x72

    .line 28
    if-ne v2, v3, :cond_1

    .line 30
    sget-object v0, Landroidx/constraintlayout/core/state/k$d;->ROW:Landroidx/constraintlayout/core/state/k$d;

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {p2, v1}, Ljava/lang/String;->charAt(I)C

    .line 36
    move-result p2

    .line 37
    const/16 v1, 0x63

    .line 39
    if-ne p2, v1, :cond_2

    .line 41
    sget-object v0, Landroidx/constraintlayout/core/state/k$d;->COLUMN:Landroidx/constraintlayout/core/state/k$d;

    .line 43
    :cond_2
    :goto_0
    new-instance p2, Landroidx/constraintlayout/core/state/helpers/g;

    .line 45
    invoke-direct {p2, p0, v0}, Landroidx/constraintlayout/core/state/helpers/g;-><init>(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/state/k$d;)V

    .line 48
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/state/a;->s0(Landroidx/constraintlayout/core/state/helpers/e;)V

    .line 51
    :cond_3
    invoke-virtual {p1}, Landroidx/constraintlayout/core/state/a;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Landroidx/constraintlayout/core/state/helpers/g;

    .line 57
    return-object p1
.end method

.method public n()Landroidx/constraintlayout/core/state/helpers/f;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Landroidx/constraintlayout/core/state/k$d;->HORIZONTAL_FLOW:Landroidx/constraintlayout/core/state/k$d;

    .line 4
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/core/state/k;->u(Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$d;)Landroidx/constraintlayout/core/state/f;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/constraintlayout/core/state/helpers/f;

    .line 10
    return-object v0
.end method

.method public varargs o([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/f;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Landroidx/constraintlayout/core/state/k$d;->HORIZONTAL_FLOW:Landroidx/constraintlayout/core/state/k$d;

    .line 4
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/core/state/k;->u(Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$d;)Landroidx/constraintlayout/core/state/f;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/constraintlayout/core/state/helpers/f;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/f;->P0([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/f;

    .line 13
    return-object v0
.end method

.method public p(Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->e:Ljava/util/HashMap;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->e:Ljava/util/HashMap;

    .line 11
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/util/ArrayList;

    .line 17
    return-object p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return-object p1
.end method

.method public q()Landroidx/constraintlayout/core/state/helpers/f;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Landroidx/constraintlayout/core/state/k$d;->VERTICAL_FLOW:Landroidx/constraintlayout/core/state/k$d;

    .line 4
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/core/state/k;->u(Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$d;)Landroidx/constraintlayout/core/state/f;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/constraintlayout/core/state/helpers/f;

    .line 10
    return-object v0
.end method

.method public varargs r([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/f;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Landroidx/constraintlayout/core/state/k$d;->VERTICAL_FLOW:Landroidx/constraintlayout/core/state/k$d;

    .line 4
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/core/state/k;->u(Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$d;)Landroidx/constraintlayout/core/state/f;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/constraintlayout/core/state/helpers/f;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/f;->P0([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/f;

    .line 13
    return-object v0
.end method

.method public s(Ljava/lang/Object;I)Landroidx/constraintlayout/core/state/helpers/h;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 14
    move-result-object v1

    .line 15
    instance-of v1, v1, Landroidx/constraintlayout/core/state/helpers/h;

    .line 17
    if-nez v1, :cond_1

    .line 19
    :cond_0
    new-instance v1, Landroidx/constraintlayout/core/state/helpers/h;

    .line 21
    invoke-direct {v1, p0}, Landroidx/constraintlayout/core/state/helpers/h;-><init>(Landroidx/constraintlayout/core/state/k;)V

    .line 24
    invoke-virtual {v1, p2}, Landroidx/constraintlayout/core/state/helpers/h;->h(I)V

    .line 27
    invoke-virtual {v1, p1}, Landroidx/constraintlayout/core/state/helpers/h;->c(Ljava/lang/Object;)V

    .line 30
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->s0(Landroidx/constraintlayout/core/state/helpers/e;)V

    .line 33
    :cond_1
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->d()Landroidx/constraintlayout/core/state/helpers/e;

    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroidx/constraintlayout/core/state/helpers/h;

    .line 39
    return-object p1
.end method

.method public t(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/k;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/k;->H(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/k;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public u(Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$d;)Landroidx/constraintlayout/core/state/f;
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    invoke-direct {p0}, Landroidx/constraintlayout/core/state/k;->i()Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->d:Ljava/util/HashMap;

    .line 9
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroidx/constraintlayout/core/state/f;

    .line 15
    if-nez v0, :cond_1

    .line 17
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 20
    move-result v0

    .line 21
    packed-switch v0, :pswitch_data_0

    .line 24
    :pswitch_0
    new-instance v0, Landroidx/constraintlayout/core/state/f;

    .line 26
    invoke-direct {v0, p0, p2}, Landroidx/constraintlayout/core/state/f;-><init>(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/state/k$d;)V

    .line 29
    goto :goto_0

    .line 30
    :pswitch_1
    new-instance v0, Landroidx/constraintlayout/core/state/helpers/g;

    .line 32
    invoke-direct {v0, p0, p2}, Landroidx/constraintlayout/core/state/helpers/g;-><init>(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/state/k$d;)V

    .line 35
    goto :goto_0

    .line 36
    :pswitch_2
    new-instance v0, Landroidx/constraintlayout/core/state/helpers/f;

    .line 38
    invoke-direct {v0, p0, p2}, Landroidx/constraintlayout/core/state/helpers/f;-><init>(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/state/k$d;)V

    .line 41
    goto :goto_0

    .line 42
    :pswitch_3
    new-instance v0, Landroidx/constraintlayout/core/state/helpers/c;

    .line 44
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/state/helpers/c;-><init>(Landroidx/constraintlayout/core/state/k;)V

    .line 47
    goto :goto_0

    .line 48
    :pswitch_4
    new-instance v0, Landroidx/constraintlayout/core/state/helpers/b;

    .line 50
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/state/helpers/b;-><init>(Landroidx/constraintlayout/core/state/k;)V

    .line 53
    goto :goto_0

    .line 54
    :pswitch_5
    new-instance v0, Landroidx/constraintlayout/core/state/helpers/a;

    .line 56
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/state/helpers/a;-><init>(Landroidx/constraintlayout/core/state/k;)V

    .line 59
    goto :goto_0

    .line 60
    :pswitch_6
    new-instance v0, Landroidx/constraintlayout/core/state/helpers/j;

    .line 62
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/state/helpers/j;-><init>(Landroidx/constraintlayout/core/state/k;)V

    .line 65
    goto :goto_0

    .line 66
    :pswitch_7
    new-instance v0, Landroidx/constraintlayout/core/state/helpers/i;

    .line 68
    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/state/helpers/i;-><init>(Landroidx/constraintlayout/core/state/k;)V

    .line 71
    :goto_0
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/a;->c(Ljava/lang/Object;)V

    .line 74
    iget-object p2, p0, Landroidx/constraintlayout/core/state/k;->d:Ljava/util/HashMap;

    .line 76
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    :cond_1
    return-object v0

    .line 21
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public v()Landroidx/constraintlayout/core/state/helpers/i;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Landroidx/constraintlayout/core/state/k$d;->HORIZONTAL_CHAIN:Landroidx/constraintlayout/core/state/k$d;

    .line 4
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/core/state/k;->u(Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$d;)Landroidx/constraintlayout/core/state/f;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/constraintlayout/core/state/helpers/i;

    .line 10
    return-object v0
.end method

.method public varargs w([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/i;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    sget-object v1, Landroidx/constraintlayout/core/state/k$d;->HORIZONTAL_CHAIN:Landroidx/constraintlayout/core/state/k$d;

    .line 4
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/core/state/k;->u(Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$d;)Landroidx/constraintlayout/core/state/f;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroidx/constraintlayout/core/state/helpers/i;

    .line 10
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/f;->P0([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/f;

    .line 13
    return-object v0
.end method

.method public x(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/h;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/state/k;->s(Ljava/lang/Object;I)Landroidx/constraintlayout/core/state/helpers/h;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public y(Landroidx/constraintlayout/core/widgets/e;)Z
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/state/k;->j:Z

    .line 3
    if-eqz v0, :cond_2

    .line 5
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->i:Ljava/util/ArrayList;

    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 10
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->h:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    move v3, v2

    .line 18
    :cond_0
    :goto_0
    if-ge v3, v1, :cond_1

    .line 20
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object v4

    .line 24
    add-int/lit8 v3, v3, 0x1

    .line 26
    iget-object v5, p0, Landroidx/constraintlayout/core/state/k;->c:Ljava/util/HashMap;

    .line 28
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    move-result-object v4

    .line 32
    check-cast v4, Landroidx/constraintlayout/core/state/h;

    .line 34
    invoke-interface {v4}, Landroidx/constraintlayout/core/state/h;->a()Landroidx/constraintlayout/core/widgets/e;

    .line 37
    move-result-object v4

    .line 38
    if-eqz v4, :cond_0

    .line 40
    iget-object v5, p0, Landroidx/constraintlayout/core/state/k;->i:Ljava/util/ArrayList;

    .line 42
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iput-boolean v2, p0, Landroidx/constraintlayout/core/state/k;->j:Z

    .line 48
    :cond_2
    iget-object v0, p0, Landroidx/constraintlayout/core/state/k;->i:Ljava/util/ArrayList;

    .line 50
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 53
    move-result p1

    .line 54
    return p1
.end method

.method public z()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/state/k;->b:Z

    .line 3
    return v0
.end method
