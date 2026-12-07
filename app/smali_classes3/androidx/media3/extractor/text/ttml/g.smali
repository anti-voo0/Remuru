.class final Landroidx/media3/extractor/text/ttml/g;
.super Ljava/lang/Object;
.source "TtmlStyle.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/text/ttml/g$b;,
        Landroidx/media3/extractor/text/ttml/g$a;,
        Landroidx/media3/extractor/text/ttml/g$c;
    }
.end annotation


# static fields
.field public static final A:I = 0x3

.field public static final B:I = 0x1

.field public static final C:I = 0x2

.field public static final D:I = 0x3

.field private static final E:I = 0x0

.field private static final F:I = 0x1

.field public static final G:I = 0x1

.field public static final H:I = 0x2

.field public static final I:I = 0x3

.field public static final J:I = 0x4

.field public static final v:I = -0x1

.field public static final w:F = 3.4028235E38f

.field public static final x:I = 0x0

.field public static final y:I = 0x1

.field public static final z:I = 0x2


# instance fields
.field private a:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private b:I

.field private c:Z

.field private d:I

.field private e:Z

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:I

.field private k:F

.field private l:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private m:I

.field private n:I

.field private o:Landroid/text/Layout$Alignment;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private p:Landroid/text/Layout$Alignment;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private q:I

.field private r:Landroidx/media3/extractor/text/ttml/b;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private s:F

.field private t:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private u:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->f:I

    .line 7
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->g:I

    .line 9
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->h:I

    .line 11
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->i:I

    .line 13
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->j:I

    .line 15
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->m:I

    .line 17
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->n:I

    .line 19
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->q:I

    .line 21
    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 24
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->s:F

    .line 26
    return-void
.end method

.method private u(Landroidx/media3/extractor/text/ttml/g;Z)Landroidx/media3/extractor/text/ttml/g;
    .locals 3
    .param p1    # Landroidx/media3/extractor/text/ttml/g;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_10

    .line 3
    iget-boolean v0, p0, Landroidx/media3/extractor/text/ttml/g;->c:Z

    .line 5
    if-nez v0, :cond_0

    .line 7
    iget-boolean v0, p1, Landroidx/media3/extractor/text/ttml/g;->c:Z

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget v0, p1, Landroidx/media3/extractor/text/ttml/g;->b:I

    .line 13
    invoke-virtual {p0, v0}, Landroidx/media3/extractor/text/ttml/g;->A(I)Landroidx/media3/extractor/text/ttml/g;

    .line 16
    :cond_0
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->h:I

    .line 18
    const/4 v1, -0x1

    .line 19
    if-ne v0, v1, :cond_1

    .line 21
    iget v0, p1, Landroidx/media3/extractor/text/ttml/g;->h:I

    .line 23
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->h:I

    .line 25
    :cond_1
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->i:I

    .line 27
    if-ne v0, v1, :cond_2

    .line 29
    iget v0, p1, Landroidx/media3/extractor/text/ttml/g;->i:I

    .line 31
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->i:I

    .line 33
    :cond_2
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->a:Ljava/lang/String;

    .line 35
    if-nez v0, :cond_3

    .line 37
    iget-object v0, p1, Landroidx/media3/extractor/text/ttml/g;->a:Ljava/lang/String;

    .line 39
    if-eqz v0, :cond_3

    .line 41
    iput-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->a:Ljava/lang/String;

    .line 43
    :cond_3
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->f:I

    .line 45
    if-ne v0, v1, :cond_4

    .line 47
    iget v0, p1, Landroidx/media3/extractor/text/ttml/g;->f:I

    .line 49
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->f:I

    .line 51
    :cond_4
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->g:I

    .line 53
    if-ne v0, v1, :cond_5

    .line 55
    iget v0, p1, Landroidx/media3/extractor/text/ttml/g;->g:I

    .line 57
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->g:I

    .line 59
    :cond_5
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->n:I

    .line 61
    if-ne v0, v1, :cond_6

    .line 63
    iget v0, p1, Landroidx/media3/extractor/text/ttml/g;->n:I

    .line 65
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->n:I

    .line 67
    :cond_6
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->o:Landroid/text/Layout$Alignment;

    .line 69
    if-nez v0, :cond_7

    .line 71
    iget-object v0, p1, Landroidx/media3/extractor/text/ttml/g;->o:Landroid/text/Layout$Alignment;

    .line 73
    if-eqz v0, :cond_7

    .line 75
    iput-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->o:Landroid/text/Layout$Alignment;

    .line 77
    :cond_7
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->p:Landroid/text/Layout$Alignment;

    .line 79
    if-nez v0, :cond_8

    .line 81
    iget-object v0, p1, Landroidx/media3/extractor/text/ttml/g;->p:Landroid/text/Layout$Alignment;

    .line 83
    if-eqz v0, :cond_8

    .line 85
    iput-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->p:Landroid/text/Layout$Alignment;

    .line 87
    :cond_8
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->q:I

    .line 89
    if-ne v0, v1, :cond_9

    .line 91
    iget v0, p1, Landroidx/media3/extractor/text/ttml/g;->q:I

    .line 93
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->q:I

    .line 95
    :cond_9
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->j:I

    .line 97
    if-ne v0, v1, :cond_a

    .line 99
    iget v0, p1, Landroidx/media3/extractor/text/ttml/g;->j:I

    .line 101
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->j:I

    .line 103
    iget v0, p1, Landroidx/media3/extractor/text/ttml/g;->k:F

    .line 105
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->k:F

    .line 107
    :cond_a
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->r:Landroidx/media3/extractor/text/ttml/b;

    .line 109
    if-nez v0, :cond_b

    .line 111
    iget-object v0, p1, Landroidx/media3/extractor/text/ttml/g;->r:Landroidx/media3/extractor/text/ttml/b;

    .line 113
    iput-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->r:Landroidx/media3/extractor/text/ttml/b;

    .line 115
    :cond_b
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->s:F

    .line 117
    const v2, 0x7f7fffff    # Float.MAX_VALUE

    .line 120
    cmpl-float v0, v0, v2

    .line 122
    if-nez v0, :cond_c

    .line 124
    iget v0, p1, Landroidx/media3/extractor/text/ttml/g;->s:F

    .line 126
    iput v0, p0, Landroidx/media3/extractor/text/ttml/g;->s:F

    .line 128
    :cond_c
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->t:Ljava/lang/String;

    .line 130
    if-nez v0, :cond_d

    .line 132
    iget-object v0, p1, Landroidx/media3/extractor/text/ttml/g;->t:Ljava/lang/String;

    .line 134
    iput-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->t:Ljava/lang/String;

    .line 136
    :cond_d
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->u:Ljava/lang/String;

    .line 138
    if-nez v0, :cond_e

    .line 140
    iget-object v0, p1, Landroidx/media3/extractor/text/ttml/g;->u:Ljava/lang/String;

    .line 142
    iput-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->u:Ljava/lang/String;

    .line 144
    :cond_e
    if-eqz p2, :cond_f

    .line 146
    iget-boolean v0, p0, Landroidx/media3/extractor/text/ttml/g;->e:Z

    .line 148
    if-nez v0, :cond_f

    .line 150
    iget-boolean v0, p1, Landroidx/media3/extractor/text/ttml/g;->e:Z

    .line 152
    if-eqz v0, :cond_f

    .line 154
    iget v0, p1, Landroidx/media3/extractor/text/ttml/g;->d:I

    .line 156
    invoke-virtual {p0, v0}, Landroidx/media3/extractor/text/ttml/g;->x(I)Landroidx/media3/extractor/text/ttml/g;

    .line 159
    :cond_f
    if-eqz p2, :cond_10

    .line 161
    iget p2, p0, Landroidx/media3/extractor/text/ttml/g;->m:I

    .line 163
    if-ne p2, v1, :cond_10

    .line 165
    iget p1, p1, Landroidx/media3/extractor/text/ttml/g;->m:I

    .line 167
    if-eq p1, v1, :cond_10

    .line 169
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->m:I

    .line 171
    :cond_10
    return-object p0
.end method


# virtual methods
.method public A(I)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->b:I

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/media3/extractor/text/ttml/g;->c:Z

    .line 6
    return-object p0
.end method

.method public B(Ljava/lang/String;)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/text/ttml/g;->a:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public C(F)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->k:F

    .line 3
    return-object p0
.end method

.method public D(I)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->j:I

    .line 3
    return-object p0
.end method

.method public E(Ljava/lang/String;)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/text/ttml/g;->l:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public F(Z)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->i:I

    .line 3
    return-object p0
.end method

.method public G(Z)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->f:I

    .line 3
    return-object p0
.end method

.method public H(Landroid/text/Layout$Alignment;)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .param p1    # Landroid/text/Layout$Alignment;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/text/ttml/g;->p:Landroid/text/Layout$Alignment;

    .line 3
    return-object p0
.end method

.method public I(Ljava/lang/String;)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/text/ttml/g;->t:Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method public J(I)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->n:I

    .line 3
    return-object p0
.end method

.method public K(I)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->m:I

    .line 3
    return-object p0
.end method

.method public L(F)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->s:F

    .line 3
    return-object p0
.end method

.method public M(Landroid/text/Layout$Alignment;)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .param p1    # Landroid/text/Layout$Alignment;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/text/ttml/g;->o:Landroid/text/Layout$Alignment;

    .line 3
    return-object p0
.end method

.method public N(Z)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->q:I

    .line 3
    return-object p0
.end method

.method public O(Landroidx/media3/extractor/text/ttml/b;)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .param p1    # Landroidx/media3/extractor/text/ttml/b;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/text/ttml/g;->r:Landroidx/media3/extractor/text/ttml/b;

    .line 3
    return-object p0
.end method

.method public P(Z)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->g:I

    .line 3
    return-object p0
.end method

.method public a(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;
    .locals 1
    .param p1    # Landroidx/media3/extractor/text/ttml/g;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/media3/extractor/text/ttml/g;->u(Landroidx/media3/extractor/text/ttml/g;Z)Landroidx/media3/extractor/text/ttml/g;

    .line 5
    return-object p0
.end method

.method public b()I
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/text/ttml/g;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->d:I

    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 10
    const-string v1, "Background color has not been defined."

    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    throw v0
.end method

.method public c()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->u:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public d()I
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/text/ttml/g;->c:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->b:I

    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 10
    const-string v1, "Font color has not been defined."

    .line 12
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    throw v0
.end method

.method public e()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->a:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public f()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->k:F

    .line 3
    return v0
.end method

.method public g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->j:I

    .line 3
    return v0
.end method

.method public h()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->l:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public i()Landroid/text/Layout$Alignment;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->p:Landroid/text/Layout$Alignment;

    .line 3
    return-object v0
.end method

.method public j()Ljava/lang/String;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->t:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->n:I

    .line 3
    return v0
.end method

.method public l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->m:I

    .line 3
    return v0
.end method

.method public m()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->s:F

    .line 3
    return v0
.end method

.method public n()I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->h:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    iget v2, p0, Landroidx/media3/extractor/text/ttml/g;->i:I

    .line 8
    if-ne v2, v1, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v0, v2, :cond_1

    .line 15
    move v0, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    move v0, v1

    .line 18
    :goto_0
    iget v3, p0, Landroidx/media3/extractor/text/ttml/g;->i:I

    .line 20
    if-ne v3, v2, :cond_2

    .line 22
    const/4 v1, 0x2

    .line 23
    :cond_2
    or-int/2addr v0, v1

    .line 24
    return v0
.end method

.method public o()Landroid/text/Layout$Alignment;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->o:Landroid/text/Layout$Alignment;

    .line 3
    return-object v0
.end method

.method public p()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->q:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public q()Landroidx/media3/extractor/text/ttml/b;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/text/ttml/g;->r:Landroidx/media3/extractor/text/ttml/b;

    .line 3
    return-object v0
.end method

.method public r()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/text/ttml/g;->e:Z

    .line 3
    return v0
.end method

.method public s()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/text/ttml/g;->c:Z

    .line 3
    return v0
.end method

.method public t(Landroidx/media3/extractor/text/ttml/g;)Landroidx/media3/extractor/text/ttml/g;
    .locals 1
    .param p1    # Landroidx/media3/extractor/text/ttml/g;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Landroidx/media3/extractor/text/ttml/g;->u(Landroidx/media3/extractor/text/ttml/g;Z)Landroidx/media3/extractor/text/ttml/g;

    .line 5
    return-object p0
.end method

.method public v()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->f:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public w()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/text/ttml/g;->g:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public x(I)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->d:I

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Landroidx/media3/extractor/text/ttml/g;->e:Z

    .line 6
    return-object p0
.end method

.method public y(Z)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Landroidx/media3/extractor/text/ttml/g;->h:I

    .line 3
    return-object p0
.end method

.method public z(Ljava/lang/String;)Landroidx/media3/extractor/text/ttml/g;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/extractor/text/ttml/g;->u:Ljava/lang/String;

    .line 3
    return-object p0
.end method
