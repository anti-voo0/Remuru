.class public Landroidx/constraintlayout/core/widgets/d;
.super Ljava/lang/Object;
.source "ConstraintAnchor.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/widgets/d$a;
    }
.end annotation


# static fields
.field private static final j:Z = false

.field private static final k:I = -0x80000000


# instance fields
.field private a:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Landroidx/constraintlayout/core/widgets/d;",
            ">;"
        }
    .end annotation
.end field

.field private b:I

.field private c:Z

.field public final d:Landroidx/constraintlayout/core/widgets/e;

.field public final e:Landroidx/constraintlayout/core/widgets/d$a;

.field public f:Landroidx/constraintlayout/core/widgets/d;

.field public g:I

.field h:I

.field i:Landroidx/constraintlayout/core/i;


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/d$a;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Landroidx/constraintlayout/core/widgets/d;->g:I

    .line 10
    const/high16 v0, -0x80000000

    .line 12
    iput v0, p0, Landroidx/constraintlayout/core/widgets/d;->h:I

    .line 14
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 16
    iput-object p2, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 18
    return-void
.end method

.method private s(Landroidx/constraintlayout/core/widgets/e;Ljava/util/HashSet;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/core/widgets/e;",
            "Ljava/util/HashSet<",
            "Landroidx/constraintlayout/core/widgets/e;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    goto :goto_2

    .line 9
    :cond_0
    invoke-virtual {p2, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 12
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/d;->i()Landroidx/constraintlayout/core/widgets/e;

    .line 15
    move-result-object v0

    .line 16
    if-ne p1, v0, :cond_1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->s()Ljava/util/ArrayList;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 26
    move-result v0

    .line 27
    move v2, v1

    .line 28
    :goto_0
    if-ge v2, v0, :cond_3

    .line 30
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Landroidx/constraintlayout/core/widgets/d;

    .line 36
    invoke-virtual {v3, p0}, Landroidx/constraintlayout/core/widgets/d;->u(Landroidx/constraintlayout/core/widgets/d;)Z

    .line 39
    move-result v4

    .line 40
    if-eqz v4, :cond_2

    .line 42
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->p()Z

    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_2

    .line 48
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->k()Landroidx/constraintlayout/core/widgets/d;

    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/d;->i()Landroidx/constraintlayout/core/widgets/e;

    .line 55
    move-result-object v3

    .line 56
    invoke-direct {p0, v3, p2}, Landroidx/constraintlayout/core/widgets/d;->s(Landroidx/constraintlayout/core/widgets/e;Ljava/util/HashSet;)Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_2

    .line 62
    :goto_1
    const/4 p1, 0x1

    .line 63
    return p1

    .line 64
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    :goto_2
    return v1
.end method


# virtual methods
.method public A(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/widgets/d;->b:I

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/constraintlayout/core/widgets/d;->c:Z

    .line 6
    return-void
.end method

.method public B(I)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/d;->p()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput p1, p0, Landroidx/constraintlayout/core/widgets/d;->h:I

    .line 9
    :cond_0
    return-void
.end method

.method public C(I)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/d;->p()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput p1, p0, Landroidx/constraintlayout/core/widgets/d;->g:I

    .line 9
    :cond_0
    return-void
.end method

.method public a(Landroidx/constraintlayout/core/widgets/d;I)Z
    .locals 2

    .prologue
    .line 1
    const/high16 v0, -0x80000000

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, p1, p2, v0, v1}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 7
    move-result p1

    .line 8
    return p1
.end method

.method public b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p1, :cond_0

    .line 4
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/d;->x()V

    .line 7
    return v0

    .line 8
    :cond_0
    if-nez p4, :cond_1

    .line 10
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/widgets/d;->v(Landroidx/constraintlayout/core/widgets/d;)Z

    .line 13
    move-result p4

    .line 14
    if-nez p4, :cond_1

    .line 16
    const/4 p1, 0x0

    .line 17
    return p1

    .line 18
    :cond_1
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 20
    iget-object p4, p1, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 22
    if-nez p4, :cond_2

    .line 24
    new-instance p4, Ljava/util/HashSet;

    .line 26
    invoke-direct {p4}, Ljava/util/HashSet;-><init>()V

    .line 29
    iput-object p4, p1, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 31
    :cond_2
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 33
    iget-object p1, p1, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 35
    if-eqz p1, :cond_3

    .line 37
    invoke-virtual {p1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 40
    :cond_3
    iput p2, p0, Landroidx/constraintlayout/core/widgets/d;->g:I

    .line 42
    iput p3, p0, Landroidx/constraintlayout/core/widgets/d;->h:I

    .line 44
    return v0
.end method

.method public c(Landroidx/constraintlayout/core/widgets/d;Ljava/util/HashMap;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/constraintlayout/core/widgets/d;",
            "Ljava/util/HashMap<",
            "Landroidx/constraintlayout/core/widgets/e;",
            "Landroidx/constraintlayout/core/widgets/e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 12
    :cond_0
    iget-object v0, p1, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/d;->l()Landroidx/constraintlayout/core/widgets/d$a;

    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p1, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 22
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 24
    invoke-virtual {p2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    move-result-object p2

    .line 28
    check-cast p2, Landroidx/constraintlayout/core/widgets/e;

    .line 30
    invoke-virtual {p2, v0}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 33
    move-result-object p2

    .line 34
    iput-object p2, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 p2, 0x0

    .line 38
    iput-object p2, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 40
    :goto_0
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 42
    if-eqz p2, :cond_3

    .line 44
    iget-object v0, p2, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 46
    if-nez v0, :cond_2

    .line 48
    new-instance v0, Ljava/util/HashSet;

    .line 50
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 53
    iput-object v0, p2, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 55
    :cond_2
    iget-object p2, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 57
    iget-object p2, p2, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 59
    invoke-virtual {p2, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 62
    :cond_3
    iget p2, p1, Landroidx/constraintlayout/core/widgets/d;->g:I

    .line 64
    iput p2, p0, Landroidx/constraintlayout/core/widgets/d;->g:I

    .line 66
    iget p1, p1, Landroidx/constraintlayout/core/widgets/d;->h:I

    .line 68
    iput p1, p0, Landroidx/constraintlayout/core/widgets/d;->h:I

    .line 70
    return-void
.end method

.method public d(ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/analyzer/o;",
            ">;",
            "Landroidx/constraintlayout/core/widgets/analyzer/o;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Landroidx/constraintlayout/core/widgets/d;

    .line 21
    iget-object v1, v1, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 23
    invoke-static {v1, p1, p2, p3}, Landroidx/constraintlayout/core/widgets/analyzer/i;->a(Landroidx/constraintlayout/core/widgets/e;ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/o;)Landroidx/constraintlayout/core/widgets/analyzer/o;

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public e()Ljava/util/HashSet;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashSet<",
            "Landroidx/constraintlayout/core/widgets/d;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 3
    return-object v0
.end method

.method public f()I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/widgets/d;->c:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/widgets/d;->b:I

    .line 9
    return v0
.end method

.method public g()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x8

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    iget v0, p0, Landroidx/constraintlayout/core/widgets/d;->h:I

    .line 15
    const/high16 v2, -0x80000000

    .line 17
    if-eq v0, v2, :cond_1

    .line 19
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 21
    if-eqz v0, :cond_1

    .line 23
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 25
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 28
    move-result v0

    .line 29
    if-ne v0, v1, :cond_1

    .line 31
    iget v0, p0, Landroidx/constraintlayout/core/widgets/d;->h:I

    .line 33
    return v0

    .line 34
    :cond_1
    iget v0, p0, Landroidx/constraintlayout/core/widgets/d;->g:I

    .line 36
    return v0
.end method

.method public final h()Landroidx/constraintlayout/core/widgets/d;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v0

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 10
    new-instance v0, Ljava/lang/AssertionError;

    .line 12
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 14
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 21
    throw v0

    .line 22
    :pswitch_0
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 24
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 26
    return-object v0

    .line 27
    :pswitch_1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 29
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 31
    return-object v0

    .line 32
    :pswitch_2
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 34
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 36
    return-object v0

    .line 37
    :pswitch_3
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 39
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 41
    return-object v0

    .line 42
    :pswitch_4
    const/4 v0, 0x0

    .line 43
    return-object v0

    .line 7
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch
.end method

.method public i()Landroidx/constraintlayout/core/widgets/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 3
    return-object v0
.end method

.method public j()Landroidx/constraintlayout/core/i;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 3
    return-object v0
.end method

.method public k()Landroidx/constraintlayout/core/widgets/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 3
    return-object v0
.end method

.method public l()Landroidx/constraintlayout/core/widgets/d$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 3
    return-object v0
.end method

.method public m()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 9
    move-result-object v0

    .line 10
    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_2

    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroidx/constraintlayout/core/widgets/d;

    .line 22
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->h()Landroidx/constraintlayout/core/widgets/d;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->p()Z

    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 32
    const/4 v0, 0x1

    .line 33
    return v0

    .line 34
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 35
    return v0
.end method

.method public n()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_1

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_1
    return v1
.end method

.method public o()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/widgets/d;->c:Z

    .line 3
    return v0
.end method

.method public p()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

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

.method public q(Landroidx/constraintlayout/core/widgets/e;)Z
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 6
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/core/widgets/d;->s(Landroidx/constraintlayout/core/widgets/e;Ljava/util/HashSet;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    goto :goto_1

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/d;->i()Landroidx/constraintlayout/core/widgets/e;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 20
    move-result-object v0

    .line 21
    if-ne v0, p1, :cond_1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->U()Landroidx/constraintlayout/core/widgets/e;

    .line 27
    move-result-object p1

    .line 28
    if-ne p1, v0, :cond_2

    .line 30
    :goto_0
    const/4 p1, 0x1

    .line 31
    return p1

    .line 32
    :cond_2
    :goto_1
    const/4 p1, 0x0

    .line 33
    return p1
.end method

.method public r(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/d;)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/widgets/d;->q(Landroidx/constraintlayout/core/widgets/e;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public t()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v0

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 10
    new-instance v0, Ljava/lang/AssertionError;

    .line 12
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 14
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 21
    throw v0

    .line 22
    :pswitch_0
    const/4 v0, 0x1

    .line 23
    return v0

    .line 24
    :pswitch_1
    const/4 v0, 0x0

    .line 25
    return v0

    .line 7
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/d;->d:Landroidx/constraintlayout/core/widgets/e;

    .line 8
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->y()Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, ":"

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public u(Landroidx/constraintlayout/core/widgets/d;)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/d;->l()Landroidx/constraintlayout/core/widgets/d$a;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 13
    move-result v0

    .line 14
    packed-switch v0, :pswitch_data_0

    .line 17
    new-instance p1, Ljava/lang/AssertionError;

    .line 19
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 21
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 28
    throw p1

    .line 29
    :pswitch_0
    sget-object v0, Landroidx/constraintlayout/core/widgets/d$a;->BASELINE:Landroidx/constraintlayout/core/widgets/d$a;

    .line 31
    if-eq p1, v0, :cond_2

    .line 33
    goto :goto_0

    .line 34
    :pswitch_1
    sget-object v0, Landroidx/constraintlayout/core/widgets/d$a;->TOP:Landroidx/constraintlayout/core/widgets/d$a;

    .line 36
    if-eq p1, v0, :cond_1

    .line 38
    sget-object v0, Landroidx/constraintlayout/core/widgets/d$a;->BOTTOM:Landroidx/constraintlayout/core/widgets/d$a;

    .line 40
    if-eq p1, v0, :cond_1

    .line 42
    sget-object v0, Landroidx/constraintlayout/core/widgets/d$a;->CENTER_Y:Landroidx/constraintlayout/core/widgets/d$a;

    .line 44
    if-eq p1, v0, :cond_1

    .line 46
    sget-object v0, Landroidx/constraintlayout/core/widgets/d$a;->BASELINE:Landroidx/constraintlayout/core/widgets/d$a;

    .line 48
    if-ne p1, v0, :cond_2

    .line 50
    goto :goto_0

    .line 51
    :pswitch_2
    sget-object v0, Landroidx/constraintlayout/core/widgets/d$a;->LEFT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 53
    if-eq p1, v0, :cond_1

    .line 55
    sget-object v0, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 57
    if-eq p1, v0, :cond_1

    .line 59
    sget-object v0, Landroidx/constraintlayout/core/widgets/d$a;->CENTER_X:Landroidx/constraintlayout/core/widgets/d$a;

    .line 61
    if-ne p1, v0, :cond_2

    .line 63
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 64
    return p1

    .line 65
    :cond_2
    :pswitch_3
    const/4 p1, 0x0

    .line 66
    return p1

    .line 14
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public v(Landroidx/constraintlayout/core/widgets/d;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    goto/16 :goto_5

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/d;->l()Landroidx/constraintlayout/core/widgets/d$a;

    .line 9
    move-result-object v1

    .line 10
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 12
    const/4 v3, 0x1

    .line 13
    if-ne v1, v2, :cond_1

    .line 15
    sget-object v1, Landroidx/constraintlayout/core/widgets/d$a;->BASELINE:Landroidx/constraintlayout/core/widgets/d$a;

    .line 17
    if-ne v2, v1, :cond_7

    .line 19
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/d;->i()Landroidx/constraintlayout/core/widgets/e;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->q0()Z

    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_9

    .line 29
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/d;->i()Landroidx/constraintlayout/core/widgets/e;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->q0()Z

    .line 36
    move-result p1

    .line 37
    if-nez p1, :cond_7

    .line 39
    goto/16 :goto_5

    .line 41
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 44
    move-result v2

    .line 45
    packed-switch v2, :pswitch_data_0

    .line 48
    new-instance p1, Ljava/lang/AssertionError;

    .line 50
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 52
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 55
    move-result-object v0

    .line 56
    invoke-direct {p1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 59
    throw p1

    .line 60
    :pswitch_0
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->BASELINE:Landroidx/constraintlayout/core/widgets/d$a;

    .line 62
    if-eq v1, p1, :cond_9

    .line 64
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->CENTER_X:Landroidx/constraintlayout/core/widgets/d$a;

    .line 66
    if-eq v1, p1, :cond_9

    .line 68
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->CENTER_Y:Landroidx/constraintlayout/core/widgets/d$a;

    .line 70
    if-eq v1, p1, :cond_9

    .line 72
    goto :goto_4

    .line 73
    :pswitch_1
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->LEFT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 75
    if-eq v1, p1, :cond_9

    .line 77
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 79
    if-ne v1, p1, :cond_7

    .line 81
    goto :goto_5

    .line 82
    :pswitch_2
    sget-object v2, Landroidx/constraintlayout/core/widgets/d$a;->TOP:Landroidx/constraintlayout/core/widgets/d$a;

    .line 84
    if-eq v1, v2, :cond_3

    .line 86
    sget-object v2, Landroidx/constraintlayout/core/widgets/d$a;->BOTTOM:Landroidx/constraintlayout/core/widgets/d$a;

    .line 88
    if-ne v1, v2, :cond_2

    .line 90
    goto :goto_0

    .line 91
    :cond_2
    move v2, v0

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    :goto_0
    move v2, v3

    .line 94
    :goto_1
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/d;->i()Landroidx/constraintlayout/core/widgets/e;

    .line 97
    move-result-object p1

    .line 98
    instance-of p1, p1, Landroidx/constraintlayout/core/widgets/h;

    .line 100
    if-eqz p1, :cond_4

    .line 102
    if-nez v2, :cond_7

    .line 104
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->CENTER_Y:Landroidx/constraintlayout/core/widgets/d$a;

    .line 106
    if-ne v1, p1, :cond_9

    .line 108
    goto :goto_4

    .line 109
    :cond_4
    return v2

    .line 110
    :pswitch_3
    sget-object v2, Landroidx/constraintlayout/core/widgets/d$a;->LEFT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 112
    if-eq v1, v2, :cond_6

    .line 114
    sget-object v2, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 116
    if-ne v1, v2, :cond_5

    .line 118
    goto :goto_2

    .line 119
    :cond_5
    move v2, v0

    .line 120
    goto :goto_3

    .line 121
    :cond_6
    :goto_2
    move v2, v3

    .line 122
    :goto_3
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/d;->i()Landroidx/constraintlayout/core/widgets/e;

    .line 125
    move-result-object p1

    .line 126
    instance-of p1, p1, Landroidx/constraintlayout/core/widgets/h;

    .line 128
    if-eqz p1, :cond_8

    .line 130
    if-nez v2, :cond_7

    .line 132
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->CENTER_X:Landroidx/constraintlayout/core/widgets/d$a;

    .line 134
    if-ne v1, p1, :cond_9

    .line 136
    :cond_7
    :goto_4
    return v3

    .line 137
    :cond_8
    return v2

    .line 138
    :cond_9
    :goto_5
    :pswitch_4
    return v0

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_4
        :pswitch_4
    .end packed-switch
.end method

.method public w()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v0

    .line 7
    packed-switch v0, :pswitch_data_0

    .line 10
    new-instance v0, Ljava/lang/AssertionError;

    .line 12
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/d;->e:Landroidx/constraintlayout/core/widgets/d$a;

    .line 14
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 21
    throw v0

    .line 22
    :pswitch_0
    const/4 v0, 0x0

    .line 23
    return v0

    .line 24
    :pswitch_1
    const/4 v0, 0x1

    .line 25
    return v0

    .line 7
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public x()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    invoke-virtual {v0, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 13
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 15
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 17
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 25
    iput-object v1, v0, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 27
    :cond_0
    iput-object v1, p0, Landroidx/constraintlayout/core/widgets/d;->a:Ljava/util/HashSet;

    .line 29
    iput-object v1, p0, Landroidx/constraintlayout/core/widgets/d;->f:Landroidx/constraintlayout/core/widgets/d;

    .line 31
    const/4 v0, 0x0

    .line 32
    iput v0, p0, Landroidx/constraintlayout/core/widgets/d;->g:I

    .line 34
    const/high16 v1, -0x80000000

    .line 36
    iput v1, p0, Landroidx/constraintlayout/core/widgets/d;->h:I

    .line 38
    iput-boolean v0, p0, Landroidx/constraintlayout/core/widgets/d;->c:Z

    .line 40
    iput v0, p0, Landroidx/constraintlayout/core/widgets/d;->b:I

    .line 42
    return-void
.end method

.method public y()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/constraintlayout/core/widgets/d;->c:Z

    .line 4
    iput v0, p0, Landroidx/constraintlayout/core/widgets/d;->b:I

    .line 6
    return-void
.end method

.method public z(Landroidx/constraintlayout/core/c;)V
    .locals 2

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 3
    if-nez p1, :cond_0

    .line 5
    new-instance p1, Landroidx/constraintlayout/core/i;

    .line 7
    sget-object v0, Landroidx/constraintlayout/core/i$a;->UNRESTRICTED:Landroidx/constraintlayout/core/i$a;

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {p1, v0, v1}, Landroidx/constraintlayout/core/i;-><init>(Landroidx/constraintlayout/core/i$a;Ljava/lang/String;)V

    .line 13
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/d;->i:Landroidx/constraintlayout/core/i;

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p1}, Landroidx/constraintlayout/core/i;->h()V

    .line 19
    return-void
.end method
