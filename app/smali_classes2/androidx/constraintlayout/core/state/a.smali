.class public Landroidx/constraintlayout/core/state/a;
.super Ljava/lang/Object;
.source "ConstraintReference.java"

# interfaces
.implements Landroidx/constraintlayout/core/state/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/state/a$c;,
        Landroidx/constraintlayout/core/state/a$b;
    }
.end annotation


# instance fields
.field A:F

.field B:F

.field C:F

.field D:F

.field E:F

.field F:F

.field G:F

.field H:F

.field I:F

.field J:I

.field protected K:Ljava/lang/Object;

.field protected L:Ljava/lang/Object;

.field protected M:Ljava/lang/Object;

.field protected N:Ljava/lang/Object;

.field protected O:Ljava/lang/Object;

.field protected P:Ljava/lang/Object;

.field protected Q:Ljava/lang/Object;

.field protected R:Ljava/lang/Object;

.field protected S:Ljava/lang/Object;

.field protected T:Ljava/lang/Object;

.field U:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field protected V:Ljava/lang/Object;

.field protected W:Ljava/lang/Object;

.field X:Ljava/lang/Object;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field Y:Ljava/lang/Object;

.field Z:Ljava/lang/Object;

.field private a:Ljava/lang/Object;

.field a0:Ljava/lang/Object;

.field final b:Landroidx/constraintlayout/core/state/k;

.field b0:Ljava/lang/Object;

.field c:Ljava/lang/String;

.field private c0:F

.field d:Landroidx/constraintlayout/core/state/helpers/e;

.field private d0:F

.field e:I

.field e0:Landroidx/constraintlayout/core/state/k$b;

.field f:I

.field f0:Landroidx/constraintlayout/core/state/e;

.field g:F

.field g0:Landroidx/constraintlayout/core/state/e;

.field h:F

.field private h0:Ljava/lang/Object;

.field protected i:F

.field private i0:Landroidx/constraintlayout/core/widgets/e;

.field protected j:F

.field private j0:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected k:I

.field private k0:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field protected l:I

.field l0:Landroidx/constraintlayout/core/motion/utils/u;

.field protected m:I

.field protected n:I

.field protected o:I

.field protected p:I

.field protected q:I

.field protected r:I

.field protected s:I

.field protected t:I

.field protected u:I

.field protected v:I

.field w:I

.field x:I

.field y:F

.field z:F


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/core/state/k;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->c:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->d:Landroidx/constraintlayout/core/state/helpers/e;

    .line 9
    const/4 v1, 0x0

    .line 10
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->e:I

    .line 12
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->f:I

    .line 14
    const/high16 v2, -0x40800000    # -1.0f

    .line 16
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->g:F

    .line 18
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->h:F

    .line 20
    const/high16 v2, 0x3f000000    # 0.5f

    .line 22
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->i:F

    .line 24
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->j:F

    .line 26
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->k:I

    .line 28
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->l:I

    .line 30
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->m:I

    .line 32
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->n:I

    .line 34
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->o:I

    .line 36
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->p:I

    .line 38
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->q:I

    .line 40
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->r:I

    .line 42
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->s:I

    .line 44
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->t:I

    .line 46
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->u:I

    .line 48
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->v:I

    .line 50
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->w:I

    .line 52
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->x:I

    .line 54
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 56
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->y:F

    .line 58
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->z:F

    .line 60
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->A:F

    .line 62
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->B:F

    .line 64
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->C:F

    .line 66
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->D:F

    .line 68
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->E:F

    .line 70
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->F:F

    .line 72
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->G:F

    .line 74
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->H:F

    .line 76
    iput v2, p0, Landroidx/constraintlayout/core/state/a;->I:F

    .line 78
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->J:I

    .line 80
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->K:Ljava/lang/Object;

    .line 82
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->L:Ljava/lang/Object;

    .line 84
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->M:Ljava/lang/Object;

    .line 86
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->N:Ljava/lang/Object;

    .line 88
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 90
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->P:Ljava/lang/Object;

    .line 92
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->Q:Ljava/lang/Object;

    .line 94
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->R:Ljava/lang/Object;

    .line 96
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->S:Ljava/lang/Object;

    .line 98
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->T:Ljava/lang/Object;

    .line 100
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->U:Ljava/lang/Object;

    .line 102
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->V:Ljava/lang/Object;

    .line 104
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->W:Ljava/lang/Object;

    .line 106
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->X:Ljava/lang/Object;

    .line 108
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->Y:Ljava/lang/Object;

    .line 110
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->Z:Ljava/lang/Object;

    .line 112
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->a0:Ljava/lang/Object;

    .line 114
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->b0:Ljava/lang/Object;

    .line 116
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 118
    sget-object v1, Landroidx/constraintlayout/core/state/e;->j:Ljava/lang/Object;

    .line 120
    invoke-static {v1}, Landroidx/constraintlayout/core/state/e;->l(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;

    .line 123
    move-result-object v2

    .line 124
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->f0:Landroidx/constraintlayout/core/state/e;

    .line 126
    invoke-static {v1}, Landroidx/constraintlayout/core/state/e;->l(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/e;

    .line 129
    move-result-object v1

    .line 130
    iput-object v1, p0, Landroidx/constraintlayout/core/state/a;->g0:Landroidx/constraintlayout/core/state/e;

    .line 132
    new-instance v1, Ljava/util/HashMap;

    .line 134
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 137
    iput-object v1, p0, Landroidx/constraintlayout/core/state/a;->j0:Ljava/util/HashMap;

    .line 139
    new-instance v1, Ljava/util/HashMap;

    .line 141
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 144
    iput-object v1, p0, Landroidx/constraintlayout/core/state/a;->k0:Ljava/util/HashMap;

    .line 146
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->l0:Landroidx/constraintlayout/core/motion/utils/u;

    .line 148
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->b:Landroidx/constraintlayout/core/state/k;

    .line 150
    return-void
.end method

.method private A()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->K:Ljava/lang/Object;

    .line 3
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->K:Ljava/lang/Object;

    .line 9
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->L:Ljava/lang/Object;

    .line 11
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->L:Ljava/lang/Object;

    .line 17
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->M:Ljava/lang/Object;

    .line 19
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object v0

    .line 23
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->M:Ljava/lang/Object;

    .line 25
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->N:Ljava/lang/Object;

    .line 27
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->N:Ljava/lang/Object;

    .line 33
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 35
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 41
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->P:Ljava/lang/Object;

    .line 43
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->P:Ljava/lang/Object;

    .line 49
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->Q:Ljava/lang/Object;

    .line 51
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    move-result-object v0

    .line 55
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->Q:Ljava/lang/Object;

    .line 57
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->R:Ljava/lang/Object;

    .line 59
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    move-result-object v0

    .line 63
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->R:Ljava/lang/Object;

    .line 65
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->S:Ljava/lang/Object;

    .line 67
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    move-result-object v0

    .line 71
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->S:Ljava/lang/Object;

    .line 73
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->T:Ljava/lang/Object;

    .line 75
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    move-result-object v0

    .line 79
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->T:Ljava/lang/Object;

    .line 81
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->V:Ljava/lang/Object;

    .line 83
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    move-result-object v0

    .line 87
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->V:Ljava/lang/Object;

    .line 89
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->W:Ljava/lang/Object;

    .line 91
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    move-result-object v0

    .line 95
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->W:Ljava/lang/Object;

    .line 97
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->Y:Ljava/lang/Object;

    .line 99
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    move-result-object v0

    .line 103
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->Y:Ljava/lang/Object;

    .line 105
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->Z:Ljava/lang/Object;

    .line 107
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    move-result-object v0

    .line 111
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->Z:Ljava/lang/Object;

    .line 113
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->a0:Ljava/lang/Object;

    .line 115
    invoke-direct {p0, v0}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    move-result-object v0

    .line 119
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->a0:Ljava/lang/Object;

    .line 121
    return-void
.end method

.method private E(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    instance-of v0, p1, Landroidx/constraintlayout/core/state/a;

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->b:Landroidx/constraintlayout/core/state/k;

    .line 11
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/k;->C(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/h;

    .line 14
    move-result-object p1

    .line 15
    :cond_1
    return-object p1
.end method

.method private R(Ljava/lang/Object;)Landroidx/constraintlayout/core/widgets/e;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/constraintlayout/core/state/h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/constraintlayout/core/state/h;

    .line 7
    invoke-interface {p1}, Landroidx/constraintlayout/core/state/h;->a()Landroidx/constraintlayout/core/widgets/e;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method private h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0, p2}, Landroidx/constraintlayout/core/state/a;->R(Ljava/lang/Object;)Landroidx/constraintlayout/core/widgets/e;

    .line 4
    move-result-object v2

    .line 5
    if-nez v2, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-object p2, Landroidx/constraintlayout/core/state/a$a;->a:[I

    .line 10
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 13
    move-result v0

    .line 14
    aget v0, p2, v0

    .line 16
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 19
    move-result p3

    .line 20
    aget p2, p2, p3

    .line 22
    const/4 p3, 0x0

    .line 23
    packed-switch p2, :pswitch_data_0

    .line 26
    :goto_0
    return-void

    .line 27
    :pswitch_0
    iget p2, p0, Landroidx/constraintlayout/core/state/a;->c0:F

    .line 29
    iget p3, p0, Landroidx/constraintlayout/core/state/a;->d0:F

    .line 31
    float-to-int p3, p3

    .line 32
    invoke-virtual {p1, v2, p2, p3}, Landroidx/constraintlayout/core/widgets/e;->m(Landroidx/constraintlayout/core/widgets/e;FI)V

    .line 35
    return-void

    .line 36
    :pswitch_1
    sget-object v1, Landroidx/constraintlayout/core/widgets/d$a;->BASELINE:Landroidx/constraintlayout/core/widgets/d$a;

    .line 38
    iget v4, p0, Landroidx/constraintlayout/core/state/a;->w:I

    .line 40
    iget v5, p0, Landroidx/constraintlayout/core/state/a;->x:I

    .line 42
    move-object v3, v1

    .line 43
    move-object v0, p1

    .line 44
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/core/widgets/e;->v0(Landroidx/constraintlayout/core/widgets/d$a;Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/d$a;II)V

    .line 47
    return-void

    .line 48
    :pswitch_2
    move-object v0, p1

    .line 49
    sget-object v1, Landroidx/constraintlayout/core/widgets/d$a;->BASELINE:Landroidx/constraintlayout/core/widgets/d$a;

    .line 51
    sget-object v3, Landroidx/constraintlayout/core/widgets/d$a;->TOP:Landroidx/constraintlayout/core/widgets/d$a;

    .line 53
    iget v4, p0, Landroidx/constraintlayout/core/state/a;->w:I

    .line 55
    iget v5, p0, Landroidx/constraintlayout/core/state/a;->x:I

    .line 57
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/core/widgets/e;->v0(Landroidx/constraintlayout/core/widgets/d$a;Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/d$a;II)V

    .line 60
    return-void

    .line 61
    :pswitch_3
    move-object v0, p1

    .line 62
    sget-object v1, Landroidx/constraintlayout/core/widgets/d$a;->BASELINE:Landroidx/constraintlayout/core/widgets/d$a;

    .line 64
    sget-object v3, Landroidx/constraintlayout/core/widgets/d$a;->BOTTOM:Landroidx/constraintlayout/core/widgets/d$a;

    .line 66
    iget v4, p0, Landroidx/constraintlayout/core/state/a;->w:I

    .line 68
    iget v5, p0, Landroidx/constraintlayout/core/state/a;->x:I

    .line 70
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/core/widgets/e;->v0(Landroidx/constraintlayout/core/widgets/d$a;Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/d$a;II)V

    .line 73
    return-void

    .line 74
    :pswitch_4
    move-object v0, p1

    .line 75
    sget-object v1, Landroidx/constraintlayout/core/widgets/d$a;->BOTTOM:Landroidx/constraintlayout/core/widgets/d$a;

    .line 77
    sget-object v3, Landroidx/constraintlayout/core/widgets/d$a;->BASELINE:Landroidx/constraintlayout/core/widgets/d$a;

    .line 79
    iget v4, p0, Landroidx/constraintlayout/core/state/a;->p:I

    .line 81
    iget v5, p0, Landroidx/constraintlayout/core/state/a;->v:I

    .line 83
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/core/widgets/e;->v0(Landroidx/constraintlayout/core/widgets/d$a;Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/d$a;II)V

    .line 86
    return-void

    .line 87
    :pswitch_5
    move-object v0, p1

    .line 88
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->BOTTOM:Landroidx/constraintlayout/core/widgets/d$a;

    .line 90
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 93
    move-result-object p2

    .line 94
    invoke-virtual {v2, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 97
    move-result-object p1

    .line 98
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->p:I

    .line 100
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->v:I

    .line 102
    invoke-virtual {p2, p1, v0, v1, p3}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 105
    return-void

    .line 106
    :pswitch_6
    move-object v0, p1

    .line 107
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->BOTTOM:Landroidx/constraintlayout/core/widgets/d$a;

    .line 109
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 112
    move-result-object p1

    .line 113
    sget-object p2, Landroidx/constraintlayout/core/widgets/d$a;->TOP:Landroidx/constraintlayout/core/widgets/d$a;

    .line 115
    invoke-virtual {v2, p2}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 118
    move-result-object p2

    .line 119
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->p:I

    .line 121
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->v:I

    .line 123
    invoke-virtual {p1, p2, v0, v1, p3}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 126
    return-void

    .line 127
    :pswitch_7
    move-object v0, p1

    .line 128
    sget-object v1, Landroidx/constraintlayout/core/widgets/d$a;->TOP:Landroidx/constraintlayout/core/widgets/d$a;

    .line 130
    sget-object v3, Landroidx/constraintlayout/core/widgets/d$a;->BASELINE:Landroidx/constraintlayout/core/widgets/d$a;

    .line 132
    iget v4, p0, Landroidx/constraintlayout/core/state/a;->o:I

    .line 134
    iget v5, p0, Landroidx/constraintlayout/core/state/a;->u:I

    .line 136
    invoke-virtual/range {v0 .. v5}, Landroidx/constraintlayout/core/widgets/e;->v0(Landroidx/constraintlayout/core/widgets/d$a;Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/d$a;II)V

    .line 139
    return-void

    .line 140
    :pswitch_8
    move-object v0, p1

    .line 141
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->TOP:Landroidx/constraintlayout/core/widgets/d$a;

    .line 143
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 146
    move-result-object p1

    .line 147
    sget-object p2, Landroidx/constraintlayout/core/widgets/d$a;->BOTTOM:Landroidx/constraintlayout/core/widgets/d$a;

    .line 149
    invoke-virtual {v2, p2}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 152
    move-result-object p2

    .line 153
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->o:I

    .line 155
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->u:I

    .line 157
    invoke-virtual {p1, p2, v0, v1, p3}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 160
    return-void

    .line 161
    :pswitch_9
    move-object v0, p1

    .line 162
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->TOP:Landroidx/constraintlayout/core/widgets/d$a;

    .line 164
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 167
    move-result-object p2

    .line 168
    invoke-virtual {v2, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 171
    move-result-object p1

    .line 172
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->o:I

    .line 174
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->u:I

    .line 176
    invoke-virtual {p2, p1, v0, v1, p3}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 179
    return-void

    .line 180
    :pswitch_a
    move-object v0, p1

    .line 181
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 183
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 186
    move-result-object p2

    .line 187
    invoke-virtual {v2, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 190
    move-result-object p1

    .line 191
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->n:I

    .line 193
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->t:I

    .line 195
    invoke-virtual {p2, p1, v0, v1, p3}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 198
    return-void

    .line 199
    :pswitch_b
    move-object v0, p1

    .line 200
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 202
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 205
    move-result-object p1

    .line 206
    sget-object p2, Landroidx/constraintlayout/core/widgets/d$a;->LEFT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 208
    invoke-virtual {v2, p2}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 211
    move-result-object p2

    .line 212
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->n:I

    .line 214
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->t:I

    .line 216
    invoke-virtual {p1, p2, v0, v1, p3}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 219
    return-void

    .line 220
    :pswitch_c
    move-object v0, p1

    .line 221
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->LEFT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 223
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 226
    move-result-object p1

    .line 227
    sget-object p2, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 229
    invoke-virtual {v2, p2}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 232
    move-result-object p2

    .line 233
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->m:I

    .line 235
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->s:I

    .line 237
    invoke-virtual {p1, p2, v0, v1, p3}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 240
    return-void

    .line 241
    :pswitch_d
    move-object v0, p1

    .line 242
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->LEFT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 244
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 247
    move-result-object p2

    .line 248
    invoke-virtual {v2, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 251
    move-result-object p1

    .line 252
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->m:I

    .line 254
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->s:I

    .line 256
    invoke-virtual {p2, p1, v0, v1, p3}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 259
    return-void

    .line 260
    :pswitch_e
    move-object v0, p1

    .line 261
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 263
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 266
    move-result-object p2

    .line 267
    invoke-virtual {v2, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 270
    move-result-object p1

    .line 271
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->l:I

    .line 273
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->r:I

    .line 275
    invoke-virtual {p2, p1, v0, v1, p3}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 278
    return-void

    .line 279
    :pswitch_f
    move-object v0, p1

    .line 280
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 282
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 285
    move-result-object p1

    .line 286
    sget-object p2, Landroidx/constraintlayout/core/widgets/d$a;->LEFT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 288
    invoke-virtual {v2, p2}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 291
    move-result-object p2

    .line 292
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->l:I

    .line 294
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->r:I

    .line 296
    invoke-virtual {p1, p2, v0, v1, p3}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 299
    return-void

    .line 300
    :pswitch_10
    move-object v0, p1

    .line 301
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->LEFT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 303
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 306
    move-result-object p1

    .line 307
    sget-object p2, Landroidx/constraintlayout/core/widgets/d$a;->RIGHT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 309
    invoke-virtual {v2, p2}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 312
    move-result-object p2

    .line 313
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->k:I

    .line 315
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->q:I

    .line 317
    invoke-virtual {p1, p2, v0, v1, p3}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 320
    return-void

    .line 321
    :pswitch_11
    move-object v0, p1

    .line 322
    sget-object p1, Landroidx/constraintlayout/core/widgets/d$a;->LEFT:Landroidx/constraintlayout/core/widgets/d$a;

    .line 324
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 327
    move-result-object p2

    .line 328
    invoke-virtual {v2, p1}, Landroidx/constraintlayout/core/widgets/e;->r(Landroidx/constraintlayout/core/widgets/d$a;)Landroidx/constraintlayout/core/widgets/d;

    .line 331
    move-result-object p1

    .line 332
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->k:I

    .line 334
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->q:I

    .line 336
    invoke-virtual {p2, p1, v0, v1, p3}, Landroidx/constraintlayout/core/widgets/d;->b(Landroidx/constraintlayout/core/widgets/d;IIZ)Z

    .line 339
    return-void

    .line 23
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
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


# virtual methods
.method public A0(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->f0:Landroidx/constraintlayout/core/state/e;

    .line 3
    return-object p0
.end method

.method public B()Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->Q:Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->END_TO_START:Landroidx/constraintlayout/core/state/k$b;

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->END_TO_END:Landroidx/constraintlayout/core/state/k$b;

    .line 12
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 14
    return-object p0
.end method

.method public B0()Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->START_TO_START:Landroidx/constraintlayout/core/state/k$b;

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->START_TO_END:Landroidx/constraintlayout/core/state/k$b;

    .line 12
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 14
    return-object p0
.end method

.method public C(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->END_TO_END:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->R:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public C0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->START_TO_END:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->P:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public D(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->END_TO_START:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->Q:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public D0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->START_TO_START:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public E0()Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->S:Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 12
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 14
    return-object p0
.end method

.method public F()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->G:F

    .line 3
    return v0
.end method

.method F0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->U:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public G()Landroidx/constraintlayout/core/state/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->g0:Landroidx/constraintlayout/core/state/e;

    .line 3
    return-object v0
.end method

.method public G0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->T:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public H()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->e:I

    .line 3
    return v0
.end method

.method public H0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->S:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public I()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->g:F

    .line 3
    return v0
.end method

.method public I0(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->D:F

    .line 3
    return-object p0
.end method

.method public J()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->y:F

    .line 3
    return v0
.end method

.method public J0(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->E:F

    .line 3
    return-object p0
.end method

.method public K()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->z:F

    .line 3
    return v0
.end method

.method public K0(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->F:F

    .line 3
    return-object p0
.end method

.method public L()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->A:F

    .line 3
    return v0
.end method

.method public L0()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/state/a$c;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->K:Ljava/lang/Object;

    .line 8
    if-eqz v1, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->L:Ljava/lang/Object;

    .line 12
    if-eqz v1, :cond_0

    .line 14
    const-string v1, "LeftToLeft and LeftToRight both defined"

    .line 16
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 19
    :cond_0
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->M:Ljava/lang/Object;

    .line 21
    if-eqz v1, :cond_1

    .line 23
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->N:Ljava/lang/Object;

    .line 25
    if-eqz v1, :cond_1

    .line 27
    const-string v1, "RightToLeft and RightToRight both defined"

    .line 29
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    :cond_1
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 34
    if-eqz v1, :cond_2

    .line 36
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->P:Ljava/lang/Object;

    .line 38
    if-eqz v1, :cond_2

    .line 40
    const-string v1, "StartToStart and StartToEnd both defined"

    .line 42
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    :cond_2
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->Q:Ljava/lang/Object;

    .line 47
    if-eqz v1, :cond_3

    .line 49
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->R:Ljava/lang/Object;

    .line 51
    if-eqz v1, :cond_3

    .line 53
    const-string v1, "EndToStart and EndToEnd both defined"

    .line 55
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    :cond_3
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->K:Ljava/lang/Object;

    .line 60
    if-nez v1, :cond_4

    .line 62
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->L:Ljava/lang/Object;

    .line 64
    if-nez v1, :cond_4

    .line 66
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->M:Ljava/lang/Object;

    .line 68
    if-nez v1, :cond_4

    .line 70
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->N:Ljava/lang/Object;

    .line 72
    if-eqz v1, :cond_6

    .line 74
    :cond_4
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 76
    if-nez v1, :cond_5

    .line 78
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->P:Ljava/lang/Object;

    .line 80
    if-nez v1, :cond_5

    .line 82
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->Q:Ljava/lang/Object;

    .line 84
    if-nez v1, :cond_5

    .line 86
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->R:Ljava/lang/Object;

    .line 88
    if-eqz v1, :cond_6

    .line 90
    :cond_5
    const-string v1, "Both left/right and start/end constraints defined"

    .line 92
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 95
    :cond_6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 98
    move-result v1

    .line 99
    if-gtz v1, :cond_7

    .line 101
    return-void

    .line 102
    :cond_7
    new-instance v1, Landroidx/constraintlayout/core/state/a$c;

    .line 104
    invoke-direct {v1, v0}, Landroidx/constraintlayout/core/state/a$c;-><init>(Ljava/util/ArrayList;)V

    .line 107
    throw v1
.end method

.method public M()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->B:F

    .line 3
    return v0
.end method

.method public M0(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->j:F

    .line 3
    return-object p0
.end method

.method public N()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->C:F

    .line 3
    return v0
.end method

.method public N0(I)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->J:I

    .line 3
    return-object p0
.end method

.method public O()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->H:F

    .line 3
    return v0
.end method

.method public O0(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/a;->A0(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public P()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->I:F

    .line 3
    return v0
.end method

.method public Q()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public S()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->D:F

    .line 3
    return v0
.end method

.method public T()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->E:F

    .line 3
    return v0
.end method

.method public U()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->F:F

    .line 3
    return v0
.end method

.method public V(I)I
    .locals 0

    .prologue
    .line 1
    iget p1, p0, Landroidx/constraintlayout/core/state/a;->f:I

    .line 3
    return p1
.end method

.method public W()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->h:F

    .line 3
    return v0
.end method

.method public X()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->h0:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public Y()Landroidx/constraintlayout/core/state/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->f0:Landroidx/constraintlayout/core/state/e;

    .line 3
    return-object v0
.end method

.method public Z(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/a;->t0(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public a()Landroidx/constraintlayout/core/widgets/e;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/a;->z()Landroidx/constraintlayout/core/widgets/e;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 11
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->h0:Ljava/lang/Object;

    .line 13
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/e;->i1(Ljava/lang/Object;)V

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 18
    return-object v0
.end method

.method public a0(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->i:F

    .line 3
    return-object p0
.end method

.method public apply()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto/16 :goto_2

    .line 7
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->d:Landroidx/constraintlayout/core/state/helpers/e;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {v0}, Landroidx/constraintlayout/core/state/helpers/e;->apply()V

    .line 14
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->f0:Landroidx/constraintlayout/core/state/e;

    .line 16
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->b:Landroidx/constraintlayout/core/state/k;

    .line 18
    iget-object v2, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 20
    const/4 v3, 0x0

    .line 21
    invoke-virtual {v0, v1, v2, v3}, Landroidx/constraintlayout/core/state/e;->j(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/widgets/e;I)V

    .line 24
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->g0:Landroidx/constraintlayout/core/state/e;

    .line 26
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->b:Landroidx/constraintlayout/core/state/k;

    .line 28
    iget-object v2, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 30
    const/4 v3, 0x1

    .line 31
    invoke-virtual {v0, v1, v2, v3}, Landroidx/constraintlayout/core/state/e;->j(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/widgets/e;I)V

    .line 34
    invoke-direct {p0}, Landroidx/constraintlayout/core/state/a;->A()V

    .line 37
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/a;->i()V

    .line 40
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->e:I

    .line 42
    if-eqz v0, :cond_2

    .line 44
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 46
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/widgets/e;->C1(I)V

    .line 49
    :cond_2
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->f:I

    .line 51
    if-eqz v0, :cond_3

    .line 53
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 55
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/widgets/e;->X1(I)V

    .line 58
    :cond_3
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->g:F

    .line 60
    const/high16 v1, -0x40800000    # -1.0f

    .line 62
    cmpl-float v2, v0, v1

    .line 64
    if-eqz v2, :cond_4

    .line 66
    iget-object v2, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 68
    invoke-virtual {v2, v0}, Landroidx/constraintlayout/core/widgets/e;->G1(F)V

    .line 71
    :cond_4
    iget v0, p0, Landroidx/constraintlayout/core/state/a;->h:F

    .line 73
    cmpl-float v1, v0, v1

    .line 75
    if-eqz v1, :cond_5

    .line 77
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 79
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/widgets/e;->b2(F)V

    .line 82
    :cond_5
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 84
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->i:F

    .line 86
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/e;->B1(F)V

    .line 89
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 91
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->j:F

    .line 93
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/widgets/e;->W1(F)V

    .line 96
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 98
    iget-object v1, v0, Landroidx/constraintlayout/core/widgets/e;->n:Landroidx/constraintlayout/core/state/v;

    .line 100
    iget v2, p0, Landroidx/constraintlayout/core/state/a;->y:F

    .line 102
    iput v2, v1, Landroidx/constraintlayout/core/state/v;->f:F

    .line 104
    iget v2, p0, Landroidx/constraintlayout/core/state/a;->z:F

    .line 106
    iput v2, v1, Landroidx/constraintlayout/core/state/v;->g:F

    .line 108
    iget v2, p0, Landroidx/constraintlayout/core/state/a;->A:F

    .line 110
    iput v2, v1, Landroidx/constraintlayout/core/state/v;->h:F

    .line 112
    iget v2, p0, Landroidx/constraintlayout/core/state/a;->B:F

    .line 114
    iput v2, v1, Landroidx/constraintlayout/core/state/v;->i:F

    .line 116
    iget v2, p0, Landroidx/constraintlayout/core/state/a;->C:F

    .line 118
    iput v2, v1, Landroidx/constraintlayout/core/state/v;->j:F

    .line 120
    iget v2, p0, Landroidx/constraintlayout/core/state/a;->D:F

    .line 122
    iput v2, v1, Landroidx/constraintlayout/core/state/v;->k:F

    .line 124
    iget v2, p0, Landroidx/constraintlayout/core/state/a;->E:F

    .line 126
    iput v2, v1, Landroidx/constraintlayout/core/state/v;->l:F

    .line 128
    iget v2, p0, Landroidx/constraintlayout/core/state/a;->F:F

    .line 130
    iput v2, v1, Landroidx/constraintlayout/core/state/v;->m:F

    .line 132
    iget v2, p0, Landroidx/constraintlayout/core/state/a;->H:F

    .line 134
    iput v2, v1, Landroidx/constraintlayout/core/state/v;->n:F

    .line 136
    iget v2, p0, Landroidx/constraintlayout/core/state/a;->I:F

    .line 138
    iput v2, v1, Landroidx/constraintlayout/core/state/v;->o:F

    .line 140
    iget v2, p0, Landroidx/constraintlayout/core/state/a;->G:F

    .line 142
    iput v2, v1, Landroidx/constraintlayout/core/state/v;->p:F

    .line 144
    iget v2, p0, Landroidx/constraintlayout/core/state/a;->J:I

    .line 146
    iput v2, v1, Landroidx/constraintlayout/core/state/v;->r:I

    .line 148
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/core/widgets/e;->c2(I)V

    .line 151
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 153
    iget-object v0, v0, Landroidx/constraintlayout/core/widgets/e;->n:Landroidx/constraintlayout/core/state/v;

    .line 155
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->l0:Landroidx/constraintlayout/core/motion/utils/u;

    .line 157
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/v;->C(Landroidx/constraintlayout/core/motion/utils/u;)V

    .line 160
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->j0:Ljava/util/HashMap;

    .line 162
    if-eqz v0, :cond_6

    .line 164
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 167
    move-result-object v0

    .line 168
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 171
    move-result-object v0

    .line 172
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 175
    move-result v1

    .line 176
    if-eqz v1, :cond_6

    .line 178
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 181
    move-result-object v1

    .line 182
    check-cast v1, Ljava/lang/String;

    .line 184
    iget-object v2, p0, Landroidx/constraintlayout/core/state/a;->j0:Ljava/util/HashMap;

    .line 186
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    move-result-object v2

    .line 190
    check-cast v2, Ljava/lang/Integer;

    .line 192
    iget-object v3, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 194
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->n:Landroidx/constraintlayout/core/state/v;

    .line 196
    const/16 v4, 0x386

    .line 198
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 201
    move-result v2

    .line 202
    invoke-virtual {v3, v1, v4, v2}, Landroidx/constraintlayout/core/state/v;->y(Ljava/lang/String;II)V

    .line 205
    goto :goto_0

    .line 206
    :cond_6
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->k0:Ljava/util/HashMap;

    .line 208
    if-eqz v0, :cond_7

    .line 210
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 213
    move-result-object v0

    .line 214
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 217
    move-result-object v0

    .line 218
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 221
    move-result v1

    .line 222
    if-eqz v1, :cond_7

    .line 224
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 227
    move-result-object v1

    .line 228
    check-cast v1, Ljava/lang/String;

    .line 230
    iget-object v2, p0, Landroidx/constraintlayout/core/state/a;->k0:Ljava/util/HashMap;

    .line 232
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 235
    move-result-object v2

    .line 236
    check-cast v2, Ljava/lang/Float;

    .line 238
    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    .line 241
    move-result v2

    .line 242
    iget-object v3, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 244
    iget-object v3, v3, Landroidx/constraintlayout/core/widgets/e;->n:Landroidx/constraintlayout/core/state/v;

    .line 246
    const/16 v4, 0x385

    .line 248
    invoke-virtual {v3, v1, v4, v2}, Landroidx/constraintlayout/core/state/v;->x(Ljava/lang/String;IF)V

    .line 251
    goto :goto_1

    .line 252
    :cond_7
    :goto_2
    return-void
.end method

.method public b(Landroidx/constraintlayout/core/widgets/e;)V
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->h0:Ljava/lang/Object;

    .line 8
    invoke-virtual {p1, v0}, Landroidx/constraintlayout/core/widgets/e;->i1(Ljava/lang/Object;)V

    .line 11
    return-void
.end method

.method public b0()Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->K:Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->LEFT_TO_LEFT:Landroidx/constraintlayout/core/state/k$b;

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->LEFT_TO_RIGHT:Landroidx/constraintlayout/core/state/k$b;

    .line 12
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 14
    return-object p0
.end method

.method public c(Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->a:Ljava/lang/Object;

    .line 3
    return-void
.end method

.method public c0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->LEFT_TO_LEFT:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->K:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public d()Landroidx/constraintlayout/core/state/helpers/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->d:Landroidx/constraintlayout/core/state/helpers/e;

    .line 3
    return-object v0
.end method

.method public d0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->LEFT_TO_RIGHT:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->L:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public e(Ljava/lang/String;I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->j0:Ljava/util/HashMap;

    .line 3
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    return-void
.end method

.method public e0(I)Landroidx/constraintlayout/core/state/a;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v1, Landroidx/constraintlayout/core/state/a$a;->a:[I

    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 13
    packed-switch v0, :pswitch_data_0

    .line 16
    return-object p0

    .line 17
    :pswitch_0
    int-to-float p1, p1

    .line 18
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->d0:F

    .line 20
    return-object p0

    .line 21
    :pswitch_1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->w:I

    .line 23
    return-object p0

    .line 24
    :pswitch_2
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->p:I

    .line 26
    return-object p0

    .line 27
    :pswitch_3
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->o:I

    .line 29
    return-object p0

    .line 30
    :pswitch_4
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->n:I

    .line 32
    return-object p0

    .line 33
    :pswitch_5
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->m:I

    .line 35
    return-object p0

    .line 36
    :pswitch_6
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->l:I

    .line 38
    return-object p0

    .line 39
    :pswitch_7
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->k:I

    .line 41
    return-object p0

    .line 42
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->k:I

    .line 44
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->l:I

    .line 46
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->m:I

    .line 48
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->n:I

    .line 50
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->o:I

    .line 52
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->p:I

    .line 54
    return-object p0

    .line 13
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public f(Ljava/lang/String;F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->k0:Ljava/util/HashMap;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->k0:Ljava/util/HashMap;

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->k0:Ljava/util/HashMap;

    .line 14
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    return-void
.end method

.method public f0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->b:Landroidx/constraintlayout/core/state/k;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/k;->g(Ljava/lang/Object;)I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public g(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->G:F

    .line 3
    return-object p0
.end method

.method public g0(I)Landroidx/constraintlayout/core/state/a;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v1, Landroidx/constraintlayout/core/state/a$a;->a:[I

    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 13
    packed-switch v0, :pswitch_data_0

    .line 16
    return-object p0

    .line 17
    :pswitch_0
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->x:I

    .line 19
    return-object p0

    .line 20
    :pswitch_1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->v:I

    .line 22
    return-object p0

    .line 23
    :pswitch_2
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->u:I

    .line 25
    return-object p0

    .line 26
    :pswitch_3
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->t:I

    .line 28
    return-object p0

    .line 29
    :pswitch_4
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->s:I

    .line 31
    return-object p0

    .line 32
    :pswitch_5
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->r:I

    .line 34
    return-object p0

    .line 35
    :pswitch_6
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->q:I

    .line 37
    return-object p0

    .line 38
    :cond_0
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->q:I

    .line 40
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->r:I

    .line 42
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->s:I

    .line 44
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->t:I

    .line 46
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->u:I

    .line 48
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->v:I

    .line 50
    return-object p0

    .line 13
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public getKey()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->a:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public h0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->b:Landroidx/constraintlayout/core/state/k;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/state/k;->g(Ljava/lang/Object;)I

    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public i()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->K:Ljava/lang/Object;

    .line 5
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->LEFT_TO_LEFT:Landroidx/constraintlayout/core/state/k$b;

    .line 7
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 10
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 12
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->L:Ljava/lang/Object;

    .line 14
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->LEFT_TO_RIGHT:Landroidx/constraintlayout/core/state/k$b;

    .line 16
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 19
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 21
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->M:Ljava/lang/Object;

    .line 23
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->RIGHT_TO_LEFT:Landroidx/constraintlayout/core/state/k$b;

    .line 25
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 28
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 30
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->N:Ljava/lang/Object;

    .line 32
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->RIGHT_TO_RIGHT:Landroidx/constraintlayout/core/state/k$b;

    .line 34
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 37
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 39
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 41
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->START_TO_START:Landroidx/constraintlayout/core/state/k$b;

    .line 43
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 46
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 48
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->P:Ljava/lang/Object;

    .line 50
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->START_TO_END:Landroidx/constraintlayout/core/state/k$b;

    .line 52
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 55
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 57
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->Q:Ljava/lang/Object;

    .line 59
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->END_TO_START:Landroidx/constraintlayout/core/state/k$b;

    .line 61
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 64
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 66
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->R:Ljava/lang/Object;

    .line 68
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->END_TO_END:Landroidx/constraintlayout/core/state/k$b;

    .line 70
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 73
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 75
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->S:Ljava/lang/Object;

    .line 77
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 79
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 82
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 84
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->T:Ljava/lang/Object;

    .line 86
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 88
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 91
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 93
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->U:Ljava/lang/Object;

    .line 95
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->TOP_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 97
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 100
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 102
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->V:Ljava/lang/Object;

    .line 104
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 106
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 109
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 111
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->W:Ljava/lang/Object;

    .line 113
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 115
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 118
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 120
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->X:Ljava/lang/Object;

    .line 122
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 124
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 127
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 129
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->Y:Ljava/lang/Object;

    .line 131
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 133
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 136
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 138
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->Z:Ljava/lang/Object;

    .line 140
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 142
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 145
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 147
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->a0:Ljava/lang/Object;

    .line 149
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 151
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 154
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 156
    iget-object v1, p0, Landroidx/constraintlayout/core/state/a;->b0:Ljava/lang/Object;

    .line 158
    sget-object v2, Landroidx/constraintlayout/core/state/k$b;->CIRCULAR_CONSTRAINT:Landroidx/constraintlayout/core/state/k$b;

    .line 160
    invoke-direct {p0, v0, v1, v2}, Landroidx/constraintlayout/core/state/a;->h(Landroidx/constraintlayout/core/widgets/e;Ljava/lang/Object;Landroidx/constraintlayout/core/state/k$b;)V

    .line 163
    return-void
.end method

.method public i0(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->y:F

    .line 3
    return-object p0
.end method

.method public j()Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    return-object p0
.end method

.method public j0(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->z:F

    .line 3
    return-object p0
.end method

.method public k(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->Y:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public k0()Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->M:Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->RIGHT_TO_LEFT:Landroidx/constraintlayout/core/state/k$b;

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->RIGHT_TO_RIGHT:Landroidx/constraintlayout/core/state/k$b;

    .line 12
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 14
    return-object p0
.end method

.method public l(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->a0:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public l0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->RIGHT_TO_LEFT:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->M:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public m(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->BASELINE_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->Z:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public m0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->RIGHT_TO_RIGHT:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->N:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public n(F)Landroidx/constraintlayout/core/state/a;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v1, Landroidx/constraintlayout/core/state/a$a;->a:[I

    .line 8
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 11
    move-result v0

    .line 12
    aget v0, v1, v0

    .line 14
    const/16 v1, 0x13

    .line 16
    if-eq v0, v1, :cond_2

    .line 18
    const/16 v1, 0x14

    .line 20
    if-eq v0, v1, :cond_1

    .line 22
    packed-switch v0, :pswitch_data_0

    .line 25
    :goto_0
    return-object p0

    .line 26
    :cond_1
    :pswitch_0
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->j:F

    .line 28
    return-object p0

    .line 29
    :cond_2
    :pswitch_1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->i:F

    .line 31
    return-object p0

    .line 22
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public n0(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->A:F

    .line 3
    return-object p0
.end method

.method public o()Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->V:Ljava/lang/Object;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 7
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 12
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 14
    return-object p0
.end method

.method public o0(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->B:F

    .line 3
    return-object p0
.end method

.method p(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_BASELINE:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->X:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public p0(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->C:F

    .line 3
    return-object p0
.end method

.method public q(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_BOTTOM:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->W:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public q0(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->H:F

    .line 3
    return-object p0
.end method

.method public r(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$b;->BOTTOM_TO_TOP:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->V:Ljava/lang/Object;

    .line 7
    return-object p0
.end method

.method public r0(F)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->I:F

    .line 3
    return-object p0
.end method

.method public s(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 7
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->R:Ljava/lang/Object;

    .line 9
    sget-object p1, Landroidx/constraintlayout/core/state/k$b;->CENTER_HORIZONTALLY:Landroidx/constraintlayout/core/state/k$b;

    .line 11
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 13
    const/high16 p1, 0x3f000000    # 0.5f

    .line 15
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->i:F

    .line 17
    return-object p0
.end method

.method public s0(Landroidx/constraintlayout/core/state/helpers/e;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->d:Landroidx/constraintlayout/core/state/helpers/e;

    .line 3
    if-eqz p1, :cond_0

    .line 5
    invoke-interface {p1}, Landroidx/constraintlayout/core/state/helpers/e;->a()Landroidx/constraintlayout/core/widgets/e;

    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/state/a;->b(Landroidx/constraintlayout/core/widgets/e;)V

    .line 12
    :cond_0
    return-void
.end method

.method public t(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->S:Ljava/lang/Object;

    .line 7
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->W:Ljava/lang/Object;

    .line 9
    sget-object p1, Landroidx/constraintlayout/core/state/k$b;->CENTER_VERTICALLY:Landroidx/constraintlayout/core/state/k$b;

    .line 11
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 13
    const/high16 p1, 0x3f000000    # 0.5f

    .line 15
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->j:F

    .line 17
    return-object p0
.end method

.method public t0(Landroidx/constraintlayout/core/state/e;)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->g0:Landroidx/constraintlayout/core/state/e;

    .line 3
    return-object p0
.end method

.method public u(Ljava/lang/Object;FF)Landroidx/constraintlayout/core/state/a;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/state/a;->E(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->b0:Ljava/lang/Object;

    .line 7
    iput p2, p0, Landroidx/constraintlayout/core/state/a;->c0:F

    .line 9
    iput p3, p0, Landroidx/constraintlayout/core/state/a;->d0:F

    .line 11
    sget-object p1, Landroidx/constraintlayout/core/state/k$b;->CIRCULAR_CONSTRAINT:Landroidx/constraintlayout/core/state/k$b;

    .line 13
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 15
    return-object p0
.end method

.method public u0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->e:I

    .line 3
    return-void
.end method

.method public v()Landroidx/constraintlayout/core/state/a;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->e0:Landroidx/constraintlayout/core/state/k$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v1, Landroidx/constraintlayout/core/state/a$a;->a:[I

    .line 7
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 10
    move-result v0

    .line 11
    aget v0, v1, v0

    .line 13
    const/4 v1, 0x0

    .line 14
    const/4 v2, 0x0

    .line 15
    packed-switch v0, :pswitch_data_0

    .line 18
    :pswitch_0
    return-object p0

    .line 19
    :pswitch_1
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->b0:Ljava/lang/Object;

    .line 21
    return-object p0

    .line 22
    :pswitch_2
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->Y:Ljava/lang/Object;

    .line 24
    return-object p0

    .line 25
    :pswitch_3
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->V:Ljava/lang/Object;

    .line 27
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->W:Ljava/lang/Object;

    .line 29
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->X:Ljava/lang/Object;

    .line 31
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->p:I

    .line 33
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->v:I

    .line 35
    return-object p0

    .line 36
    :pswitch_4
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->S:Ljava/lang/Object;

    .line 38
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->T:Ljava/lang/Object;

    .line 40
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->U:Ljava/lang/Object;

    .line 42
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->o:I

    .line 44
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->u:I

    .line 46
    return-object p0

    .line 47
    :pswitch_5
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->Q:Ljava/lang/Object;

    .line 49
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->R:Ljava/lang/Object;

    .line 51
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->n:I

    .line 53
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->t:I

    .line 55
    return-object p0

    .line 56
    :pswitch_6
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 58
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->P:Ljava/lang/Object;

    .line 60
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->m:I

    .line 62
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->s:I

    .line 64
    return-object p0

    .line 65
    :pswitch_7
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->M:Ljava/lang/Object;

    .line 67
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->N:Ljava/lang/Object;

    .line 69
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->l:I

    .line 71
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->r:I

    .line 73
    return-object p0

    .line 74
    :pswitch_8
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->K:Ljava/lang/Object;

    .line 76
    iput-object v2, p0, Landroidx/constraintlayout/core/state/a;->L:Ljava/lang/Object;

    .line 78
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->k:I

    .line 80
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->q:I

    .line 82
    return-object p0

    .line 83
    :cond_0
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/a;->w()Landroidx/constraintlayout/core/state/a;

    .line 86
    return-object p0

    .line 15
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public v0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->g:F

    .line 3
    return-void
.end method

.method public w()Landroidx/constraintlayout/core/state/a;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->K:Ljava/lang/Object;

    .line 4
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->L:Ljava/lang/Object;

    .line 6
    const/4 v1, 0x0

    .line 7
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->k:I

    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->M:Ljava/lang/Object;

    .line 11
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->N:Ljava/lang/Object;

    .line 13
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->l:I

    .line 15
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->O:Ljava/lang/Object;

    .line 17
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->P:Ljava/lang/Object;

    .line 19
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->m:I

    .line 21
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->Q:Ljava/lang/Object;

    .line 23
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->R:Ljava/lang/Object;

    .line 25
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->n:I

    .line 27
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->S:Ljava/lang/Object;

    .line 29
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->T:Ljava/lang/Object;

    .line 31
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->o:I

    .line 33
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->V:Ljava/lang/Object;

    .line 35
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->W:Ljava/lang/Object;

    .line 37
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->p:I

    .line 39
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->Y:Ljava/lang/Object;

    .line 41
    iput-object v0, p0, Landroidx/constraintlayout/core/state/a;->b0:Ljava/lang/Object;

    .line 43
    const/high16 v0, 0x3f000000    # 0.5f

    .line 45
    iput v0, p0, Landroidx/constraintlayout/core/state/a;->i:F

    .line 47
    iput v0, p0, Landroidx/constraintlayout/core/state/a;->j:F

    .line 49
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->q:I

    .line 51
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->r:I

    .line 53
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->s:I

    .line 55
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->t:I

    .line 57
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->u:I

    .line 59
    iput v1, p0, Landroidx/constraintlayout/core/state/a;->v:I

    .line 61
    return-object p0
.end method

.method public w0(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->c:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public x()Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/a;->B0()Landroidx/constraintlayout/core/state/a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->v()Landroidx/constraintlayout/core/state/a;

    .line 8
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/a;->B()Landroidx/constraintlayout/core/state/a;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->v()Landroidx/constraintlayout/core/state/a;

    .line 15
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/a;->b0()Landroidx/constraintlayout/core/state/a;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->v()Landroidx/constraintlayout/core/state/a;

    .line 22
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/a;->k0()Landroidx/constraintlayout/core/state/a;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->v()Landroidx/constraintlayout/core/state/a;

    .line 29
    return-object p0
.end method

.method public x0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->f:I

    .line 3
    return-void
.end method

.method public y()Landroidx/constraintlayout/core/state/a;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/a;->E0()Landroidx/constraintlayout/core/state/a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->v()Landroidx/constraintlayout/core/state/a;

    .line 8
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/a;->j()Landroidx/constraintlayout/core/state/a;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->v()Landroidx/constraintlayout/core/state/a;

    .line 15
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/a;->o()Landroidx/constraintlayout/core/state/a;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/constraintlayout/core/state/a;->v()Landroidx/constraintlayout/core/state/a;

    .line 22
    return-object p0
.end method

.method public y0(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/state/a;->h:F

    .line 3
    return-void
.end method

.method public z()Landroidx/constraintlayout/core/widgets/e;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/widgets/e;

    .line 3
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/a;->Y()Landroidx/constraintlayout/core/state/e;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroidx/constraintlayout/core/state/e;->w()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {p0}, Landroidx/constraintlayout/core/state/a;->G()Landroidx/constraintlayout/core/state/e;

    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Landroidx/constraintlayout/core/state/e;->w()I

    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-direct {v0, v3, v3, v1, v2}, Landroidx/constraintlayout/core/widgets/e;-><init>(IIII)V

    .line 23
    return-object v0
.end method

.method public z0(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/state/a;->h0:Ljava/lang/Object;

    .line 3
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->i0:Landroidx/constraintlayout/core/widgets/e;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/e;->i1(Ljava/lang/Object;)V

    .line 10
    :cond_0
    return-void
.end method
