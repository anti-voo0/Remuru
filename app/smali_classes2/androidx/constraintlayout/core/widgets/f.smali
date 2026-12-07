.class public Landroidx/constraintlayout/core/widgets/f;
.super Landroidx/constraintlayout/core/widgets/o;
.source "ConstraintWidgetContainer.java"


# static fields
.field private static final h2:I = 0x8

.field private static final i2:Z

.field private static final j2:Z

.field static final k2:Z

.field static l2:I


# instance fields
.field C1:Landroidx/constraintlayout/core/widgets/analyzer/b;

.field public D1:Landroidx/constraintlayout/core/widgets/analyzer/e;

.field private E1:I

.field protected F1:Landroidx/constraintlayout/core/widgets/analyzer/b$b;

.field private G1:Z

.field public H1:Landroidx/constraintlayout/core/f;

.field protected I1:Landroidx/constraintlayout/core/e;

.field J1:I

.field K1:I

.field L1:I

.field M1:I

.field public N1:I

.field public O1:I

.field P1:[Landroidx/constraintlayout/core/widgets/c;

.field Q1:[Landroidx/constraintlayout/core/widgets/c;

.field public R1:Z

.field public S1:Z

.field public T1:Z

.field public U1:I

.field public V1:I

.field private W1:I

.field public X1:Z

.field private Y1:Z

.field private Z1:Z

.field a2:I

.field private b2:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/constraintlayout/core/widgets/d;",
            ">;"
        }
    .end annotation
.end field

.field private c2:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/constraintlayout/core/widgets/d;",
            ">;"
        }
    .end annotation
.end field

.field private d2:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/constraintlayout/core/widgets/d;",
            ">;"
        }
    .end annotation
.end field

.field private e2:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Landroidx/constraintlayout/core/widgets/d;",
            ">;"
        }
    .end annotation
.end field

.field f2:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Landroidx/constraintlayout/core/widgets/e;",
            ">;"
        }
    .end annotation
.end field

.field public g2:Landroidx/constraintlayout/core/widgets/analyzer/b$a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/constraintlayout/core/widgets/o;-><init>()V

    .line 2
    new-instance v0, Landroidx/constraintlayout/core/widgets/analyzer/b;

    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/widgets/analyzer/b;-><init>(Landroidx/constraintlayout/core/widgets/f;)V

    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->C1:Landroidx/constraintlayout/core/widgets/analyzer/b;

    .line 3
    new-instance v0, Landroidx/constraintlayout/core/widgets/analyzer/e;

    invoke-direct {v0, p0}, Landroidx/constraintlayout/core/widgets/analyzer/e;-><init>(Landroidx/constraintlayout/core/widgets/f;)V

    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->D1:Landroidx/constraintlayout/core/widgets/analyzer/e;

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->F1:Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    const/4 v1, 0x0

    .line 5
    iput-boolean v1, p0, Landroidx/constraintlayout/core/widgets/f;->G1:Z

    .line 6
    new-instance v2, Landroidx/constraintlayout/core/e;

    invoke-direct {v2}, Landroidx/constraintlayout/core/e;-><init>()V

    iput-object v2, p0, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 7
    iput v1, p0, Landroidx/constraintlayout/core/widgets/f;->N1:I

    .line 8
    iput v1, p0, Landroidx/constraintlayout/core/widgets/f;->O1:I

    const/4 v2, 0x4

    .line 9
    new-array v3, v2, [Landroidx/constraintlayout/core/widgets/c;

    iput-object v3, p0, Landroidx/constraintlayout/core/widgets/f;->P1:[Landroidx/constraintlayout/core/widgets/c;

    .line 10
    new-array v2, v2, [Landroidx/constraintlayout/core/widgets/c;

    iput-object v2, p0, Landroidx/constraintlayout/core/widgets/f;->Q1:[Landroidx/constraintlayout/core/widgets/c;

    .line 11
    iput-boolean v1, p0, Landroidx/constraintlayout/core/widgets/f;->R1:Z

    .line 12
    iput-boolean v1, p0, Landroidx/constraintlayout/core/widgets/f;->S1:Z

    .line 13
    iput-boolean v1, p0, Landroidx/constraintlayout/core/widgets/f;->T1:Z

    .line 14
    iput v1, p0, Landroidx/constraintlayout/core/widgets/f;->U1:I

    .line 15
    iput v1, p0, Landroidx/constraintlayout/core/widgets/f;->V1:I

    const/16 v2, 0x101

    .line 16
    iput v2, p0, Landroidx/constraintlayout/core/widgets/f;->W1:I

    .line 17
    iput-boolean v1, p0, Landroidx/constraintlayout/core/widgets/f;->X1:Z

    .line 18
    iput-boolean v1, p0, Landroidx/constraintlayout/core/widgets/f;->Y1:Z

    .line 19
    iput-boolean v1, p0, Landroidx/constraintlayout/core/widgets/f;->Z1:Z

    .line 20
    iput v1, p0, Landroidx/constraintlayout/core/widgets/f;->a2:I

    .line 21
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->b2:Ljava/lang/ref/WeakReference;

    .line 22
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->c2:Ljava/lang/ref/WeakReference;

    .line 23
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->d2:Ljava/lang/ref/WeakReference;

    .line 24
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->e2:Ljava/lang/ref/WeakReference;

    .line 25
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 26
    new-instance v0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 27
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 28
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->g2:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    return-void
.end method

.method public constructor <init>(II)V
    .locals 2

    .prologue
    .line 57
    invoke-direct {p0, p1, p2}, Landroidx/constraintlayout/core/widgets/o;-><init>(II)V

    .line 58
    new-instance p1, Landroidx/constraintlayout/core/widgets/analyzer/b;

    invoke-direct {p1, p0}, Landroidx/constraintlayout/core/widgets/analyzer/b;-><init>(Landroidx/constraintlayout/core/widgets/f;)V

    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->C1:Landroidx/constraintlayout/core/widgets/analyzer/b;

    .line 59
    new-instance p1, Landroidx/constraintlayout/core/widgets/analyzer/e;

    invoke-direct {p1, p0}, Landroidx/constraintlayout/core/widgets/analyzer/e;-><init>(Landroidx/constraintlayout/core/widgets/f;)V

    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->D1:Landroidx/constraintlayout/core/widgets/analyzer/e;

    const/4 p1, 0x0

    .line 60
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->F1:Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    const/4 p2, 0x0

    .line 61
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->G1:Z

    .line 62
    new-instance v0, Landroidx/constraintlayout/core/e;

    invoke-direct {v0}, Landroidx/constraintlayout/core/e;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 63
    iput p2, p0, Landroidx/constraintlayout/core/widgets/f;->N1:I

    .line 64
    iput p2, p0, Landroidx/constraintlayout/core/widgets/f;->O1:I

    const/4 v0, 0x4

    .line 65
    new-array v1, v0, [Landroidx/constraintlayout/core/widgets/c;

    iput-object v1, p0, Landroidx/constraintlayout/core/widgets/f;->P1:[Landroidx/constraintlayout/core/widgets/c;

    .line 66
    new-array v0, v0, [Landroidx/constraintlayout/core/widgets/c;

    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->Q1:[Landroidx/constraintlayout/core/widgets/c;

    .line 67
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->R1:Z

    .line 68
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->S1:Z

    .line 69
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->T1:Z

    .line 70
    iput p2, p0, Landroidx/constraintlayout/core/widgets/f;->U1:I

    .line 71
    iput p2, p0, Landroidx/constraintlayout/core/widgets/f;->V1:I

    const/16 v0, 0x101

    .line 72
    iput v0, p0, Landroidx/constraintlayout/core/widgets/f;->W1:I

    .line 73
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->X1:Z

    .line 74
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->Y1:Z

    .line 75
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->Z1:Z

    .line 76
    iput p2, p0, Landroidx/constraintlayout/core/widgets/f;->a2:I

    .line 77
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->b2:Ljava/lang/ref/WeakReference;

    .line 78
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->c2:Ljava/lang/ref/WeakReference;

    .line 79
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->d2:Ljava/lang/ref/WeakReference;

    .line 80
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->e2:Ljava/lang/ref/WeakReference;

    .line 81
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 82
    new-instance p1, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 83
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 84
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->g2:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    return-void
.end method

.method public constructor <init>(IIII)V
    .locals 0

    .prologue
    .line 29
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/constraintlayout/core/widgets/o;-><init>(IIII)V

    .line 30
    new-instance p1, Landroidx/constraintlayout/core/widgets/analyzer/b;

    invoke-direct {p1, p0}, Landroidx/constraintlayout/core/widgets/analyzer/b;-><init>(Landroidx/constraintlayout/core/widgets/f;)V

    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->C1:Landroidx/constraintlayout/core/widgets/analyzer/b;

    .line 31
    new-instance p1, Landroidx/constraintlayout/core/widgets/analyzer/e;

    invoke-direct {p1, p0}, Landroidx/constraintlayout/core/widgets/analyzer/e;-><init>(Landroidx/constraintlayout/core/widgets/f;)V

    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->D1:Landroidx/constraintlayout/core/widgets/analyzer/e;

    const/4 p1, 0x0

    .line 32
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->F1:Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    const/4 p2, 0x0

    .line 33
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->G1:Z

    .line 34
    new-instance p3, Landroidx/constraintlayout/core/e;

    invoke-direct {p3}, Landroidx/constraintlayout/core/e;-><init>()V

    iput-object p3, p0, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 35
    iput p2, p0, Landroidx/constraintlayout/core/widgets/f;->N1:I

    .line 36
    iput p2, p0, Landroidx/constraintlayout/core/widgets/f;->O1:I

    const/4 p3, 0x4

    .line 37
    new-array p4, p3, [Landroidx/constraintlayout/core/widgets/c;

    iput-object p4, p0, Landroidx/constraintlayout/core/widgets/f;->P1:[Landroidx/constraintlayout/core/widgets/c;

    .line 38
    new-array p3, p3, [Landroidx/constraintlayout/core/widgets/c;

    iput-object p3, p0, Landroidx/constraintlayout/core/widgets/f;->Q1:[Landroidx/constraintlayout/core/widgets/c;

    .line 39
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->R1:Z

    .line 40
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->S1:Z

    .line 41
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->T1:Z

    .line 42
    iput p2, p0, Landroidx/constraintlayout/core/widgets/f;->U1:I

    .line 43
    iput p2, p0, Landroidx/constraintlayout/core/widgets/f;->V1:I

    const/16 p3, 0x101

    .line 44
    iput p3, p0, Landroidx/constraintlayout/core/widgets/f;->W1:I

    .line 45
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->X1:Z

    .line 46
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->Y1:Z

    .line 47
    iput-boolean p2, p0, Landroidx/constraintlayout/core/widgets/f;->Z1:Z

    .line 48
    iput p2, p0, Landroidx/constraintlayout/core/widgets/f;->a2:I

    .line 49
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->b2:Ljava/lang/ref/WeakReference;

    .line 50
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->c2:Ljava/lang/ref/WeakReference;

    .line 51
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->d2:Ljava/lang/ref/WeakReference;

    .line 52
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->e2:Ljava/lang/ref/WeakReference;

    .line 53
    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 54
    new-instance p1, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 55
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 56
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->g2:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 2

    .prologue
    .line 85
    invoke-direct {p0, p2, p3}, Landroidx/constraintlayout/core/widgets/o;-><init>(II)V

    .line 86
    new-instance p2, Landroidx/constraintlayout/core/widgets/analyzer/b;

    invoke-direct {p2, p0}, Landroidx/constraintlayout/core/widgets/analyzer/b;-><init>(Landroidx/constraintlayout/core/widgets/f;)V

    iput-object p2, p0, Landroidx/constraintlayout/core/widgets/f;->C1:Landroidx/constraintlayout/core/widgets/analyzer/b;

    .line 87
    new-instance p2, Landroidx/constraintlayout/core/widgets/analyzer/e;

    invoke-direct {p2, p0}, Landroidx/constraintlayout/core/widgets/analyzer/e;-><init>(Landroidx/constraintlayout/core/widgets/f;)V

    iput-object p2, p0, Landroidx/constraintlayout/core/widgets/f;->D1:Landroidx/constraintlayout/core/widgets/analyzer/e;

    const/4 p2, 0x0

    .line 88
    iput-object p2, p0, Landroidx/constraintlayout/core/widgets/f;->F1:Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    const/4 p3, 0x0

    .line 89
    iput-boolean p3, p0, Landroidx/constraintlayout/core/widgets/f;->G1:Z

    .line 90
    new-instance v0, Landroidx/constraintlayout/core/e;

    invoke-direct {v0}, Landroidx/constraintlayout/core/e;-><init>()V

    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 91
    iput p3, p0, Landroidx/constraintlayout/core/widgets/f;->N1:I

    .line 92
    iput p3, p0, Landroidx/constraintlayout/core/widgets/f;->O1:I

    const/4 v0, 0x4

    .line 93
    new-array v1, v0, [Landroidx/constraintlayout/core/widgets/c;

    iput-object v1, p0, Landroidx/constraintlayout/core/widgets/f;->P1:[Landroidx/constraintlayout/core/widgets/c;

    .line 94
    new-array v0, v0, [Landroidx/constraintlayout/core/widgets/c;

    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->Q1:[Landroidx/constraintlayout/core/widgets/c;

    .line 95
    iput-boolean p3, p0, Landroidx/constraintlayout/core/widgets/f;->R1:Z

    .line 96
    iput-boolean p3, p0, Landroidx/constraintlayout/core/widgets/f;->S1:Z

    .line 97
    iput-boolean p3, p0, Landroidx/constraintlayout/core/widgets/f;->T1:Z

    .line 98
    iput p3, p0, Landroidx/constraintlayout/core/widgets/f;->U1:I

    .line 99
    iput p3, p0, Landroidx/constraintlayout/core/widgets/f;->V1:I

    const/16 v0, 0x101

    .line 100
    iput v0, p0, Landroidx/constraintlayout/core/widgets/f;->W1:I

    .line 101
    iput-boolean p3, p0, Landroidx/constraintlayout/core/widgets/f;->X1:Z

    .line 102
    iput-boolean p3, p0, Landroidx/constraintlayout/core/widgets/f;->Y1:Z

    .line 103
    iput-boolean p3, p0, Landroidx/constraintlayout/core/widgets/f;->Z1:Z

    .line 104
    iput p3, p0, Landroidx/constraintlayout/core/widgets/f;->a2:I

    .line 105
    iput-object p2, p0, Landroidx/constraintlayout/core/widgets/f;->b2:Ljava/lang/ref/WeakReference;

    .line 106
    iput-object p2, p0, Landroidx/constraintlayout/core/widgets/f;->c2:Ljava/lang/ref/WeakReference;

    .line 107
    iput-object p2, p0, Landroidx/constraintlayout/core/widgets/f;->d2:Ljava/lang/ref/WeakReference;

    .line 108
    iput-object p2, p0, Landroidx/constraintlayout/core/widgets/f;->e2:Ljava/lang/ref/WeakReference;

    .line 109
    new-instance p2, Ljava/util/HashSet;

    invoke-direct {p2}, Ljava/util/HashSet;-><init>()V

    iput-object p2, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 110
    new-instance p2, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 111
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 112
    iput-object p2, p0, Landroidx/constraintlayout/core/widgets/f;->g2:Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 113
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/widgets/e;->k1(Ljava/lang/String;)V

    return-void
.end method

.method public static S2(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/analyzer/b$a;I)Z
    .locals 5

    .prologue
    .line 1
    const/4 p0, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 4
    return p0

    .line 5
    :cond_0
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->l0()I

    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x8

    .line 11
    if-eq v0, v1, :cond_13

    .line 13
    instance-of v0, p1, Landroidx/constraintlayout/core/widgets/h;

    .line 15
    if-nez v0, :cond_13

    .line 17
    instance-of v0, p1, Landroidx/constraintlayout/core/widgets/a;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    goto/16 :goto_8

    .line 23
    :cond_1
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 29
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 35
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 38
    move-result v0

    .line 39
    iput v0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->c:I

    .line 41
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 44
    move-result v0

    .line 45
    iput v0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->d:I

    .line 47
    iput-boolean p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->i:Z

    .line 49
    iput p4, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->j:I

    .line 51
    iget-object p4, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 53
    sget-object v0, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 55
    const/4 v1, 0x1

    .line 56
    if-ne p4, v0, :cond_2

    .line 58
    move p4, v1

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    move p4, p0

    .line 61
    :goto_0
    iget-object v2, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 63
    if-ne v2, v0, :cond_3

    .line 65
    move v0, v1

    .line 66
    goto :goto_1

    .line 67
    :cond_3
    move v0, p0

    .line 68
    :goto_1
    const/4 v2, 0x0

    .line 69
    if-eqz p4, :cond_4

    .line 71
    iget v3, p1, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 73
    cmpl-float v3, v3, v2

    .line 75
    if-lez v3, :cond_4

    .line 77
    move v3, v1

    .line 78
    goto :goto_2

    .line 79
    :cond_4
    move v3, p0

    .line 80
    :goto_2
    if-eqz v0, :cond_5

    .line 82
    iget v4, p1, Landroidx/constraintlayout/core/widgets/e;->f0:F

    .line 84
    cmpl-float v2, v4, v2

    .line 86
    if-lez v2, :cond_5

    .line 88
    move v2, v1

    .line 89
    goto :goto_3

    .line 90
    :cond_5
    move v2, p0

    .line 91
    :goto_3
    if-eqz p4, :cond_7

    .line 93
    invoke-virtual {p1, p0}, Landroidx/constraintlayout/core/widgets/e;->r0(I)Z

    .line 96
    move-result v4

    .line 97
    if-eqz v4, :cond_7

    .line 99
    iget v4, p1, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 101
    if-nez v4, :cond_7

    .line 103
    if-nez v3, :cond_7

    .line 105
    sget-object p4, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 107
    iput-object p4, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 109
    if-eqz v0, :cond_6

    .line 111
    iget p4, p1, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 113
    if-nez p4, :cond_6

    .line 115
    sget-object p4, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 117
    iput-object p4, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 119
    :cond_6
    move p4, p0

    .line 120
    :cond_7
    if-eqz v0, :cond_9

    .line 122
    invoke-virtual {p1, v1}, Landroidx/constraintlayout/core/widgets/e;->r0(I)Z

    .line 125
    move-result v4

    .line 126
    if-eqz v4, :cond_9

    .line 128
    iget v4, p1, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 130
    if-nez v4, :cond_9

    .line 132
    if-nez v2, :cond_9

    .line 134
    sget-object v0, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 136
    iput-object v0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 138
    if-eqz p4, :cond_8

    .line 140
    iget v0, p1, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 142
    if-nez v0, :cond_8

    .line 144
    sget-object v0, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 146
    iput-object v0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 148
    :cond_8
    move v0, p0

    .line 149
    :cond_9
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->G0()Z

    .line 152
    move-result v4

    .line 153
    if-eqz v4, :cond_a

    .line 155
    sget-object p4, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 157
    iput-object p4, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 159
    move p4, p0

    .line 160
    :cond_a
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->H0()Z

    .line 163
    move-result v4

    .line 164
    if-eqz v4, :cond_b

    .line 166
    sget-object v0, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 168
    iput-object v0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 170
    move v0, p0

    .line 171
    :cond_b
    const/4 v4, 0x4

    .line 172
    if-eqz v3, :cond_e

    .line 174
    iget-object v3, p1, Landroidx/constraintlayout/core/widgets/e;->y:[I

    .line 176
    aget p0, v3, p0

    .line 178
    if-ne p0, v4, :cond_c

    .line 180
    sget-object p0, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 182
    iput-object p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 184
    goto :goto_5

    .line 185
    :cond_c
    if-nez v0, :cond_e

    .line 187
    iget-object p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 189
    sget-object v0, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 191
    if-ne p0, v0, :cond_d

    .line 193
    iget p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->d:I

    .line 195
    goto :goto_4

    .line 196
    :cond_d
    sget-object p0, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 198
    iput-object p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 200
    invoke-interface {p2, p1, p3}, Landroidx/constraintlayout/core/widgets/analyzer/b$b;->c(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V

    .line 203
    iget p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->f:I

    .line 205
    :goto_4
    iput-object v0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 207
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 210
    move-result v0

    .line 211
    int-to-float p0, p0

    .line 212
    mul-float/2addr v0, p0

    .line 213
    float-to-int p0, v0

    .line 214
    iput p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->c:I

    .line 216
    :cond_e
    :goto_5
    if-eqz v2, :cond_12

    .line 218
    iget-object p0, p1, Landroidx/constraintlayout/core/widgets/e;->y:[I

    .line 220
    aget p0, p0, v1

    .line 222
    if-ne p0, v4, :cond_f

    .line 224
    sget-object p0, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 226
    iput-object p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 228
    goto :goto_7

    .line 229
    :cond_f
    if-nez p4, :cond_12

    .line 231
    iget-object p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->a:Landroidx/constraintlayout/core/widgets/e$b;

    .line 233
    sget-object p4, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 235
    if-ne p0, p4, :cond_10

    .line 237
    iget p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->c:I

    .line 239
    goto :goto_6

    .line 240
    :cond_10
    sget-object p0, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 242
    iput-object p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 244
    invoke-interface {p2, p1, p3}, Landroidx/constraintlayout/core/widgets/analyzer/b$b;->c(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V

    .line 247
    iget p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->e:I

    .line 249
    :goto_6
    iput-object p4, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->b:Landroidx/constraintlayout/core/widgets/e$b;

    .line 251
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->B()I

    .line 254
    move-result p4

    .line 255
    const/4 v0, -0x1

    .line 256
    if-ne p4, v0, :cond_11

    .line 258
    int-to-float p0, p0

    .line 259
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 262
    move-result p4

    .line 263
    div-float/2addr p0, p4

    .line 264
    float-to-int p0, p0

    .line 265
    iput p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->d:I

    .line 267
    goto :goto_7

    .line 268
    :cond_11
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/e;->A()F

    .line 271
    move-result p4

    .line 272
    int-to-float p0, p0

    .line 273
    mul-float/2addr p4, p0

    .line 274
    float-to-int p0, p4

    .line 275
    iput p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->d:I

    .line 277
    :cond_12
    :goto_7
    invoke-interface {p2, p1, p3}, Landroidx/constraintlayout/core/widgets/analyzer/b$b;->c(Landroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$a;)V

    .line 280
    iget p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->e:I

    .line 282
    invoke-virtual {p1, p0}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 285
    iget p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->f:I

    .line 287
    invoke-virtual {p1, p0}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 290
    iget-boolean p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->h:Z

    .line 292
    invoke-virtual {p1, p0}, Landroidx/constraintlayout/core/widgets/e;->y1(Z)V

    .line 295
    iget p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->g:I

    .line 297
    invoke-virtual {p1, p0}, Landroidx/constraintlayout/core/widgets/e;->h1(I)V

    .line 300
    sget p0, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 302
    iput p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->j:I

    .line 304
    iget-boolean p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->i:Z

    .line 306
    return p0

    .line 307
    :cond_13
    :goto_8
    iput p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->e:I

    .line 309
    iput p0, p3, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->f:I

    .line 311
    return p0
.end method

.method private U2()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/constraintlayout/core/widgets/f;->N1:I

    .line 4
    iput v0, p0, Landroidx/constraintlayout/core/widgets/f;->O1:I

    .line 6
    return-void
.end method

.method private t2(Landroidx/constraintlayout/core/widgets/e;)V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/widgets/f;->N1:I

    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 5
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/f;->Q1:[Landroidx/constraintlayout/core/widgets/c;

    .line 7
    array-length v2, v1

    .line 8
    if-lt v0, v2, :cond_0

    .line 10
    array-length v0, v1

    .line 11
    mul-int/lit8 v0, v0, 0x2

    .line 13
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, [Landroidx/constraintlayout/core/widgets/c;

    .line 19
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->Q1:[Landroidx/constraintlayout/core/widgets/c;

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->Q1:[Landroidx/constraintlayout/core/widgets/c;

    .line 23
    iget v1, p0, Landroidx/constraintlayout/core/widgets/f;->N1:I

    .line 25
    new-instance v2, Landroidx/constraintlayout/core/widgets/c;

    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/f;->P2()Z

    .line 31
    move-result v4

    .line 32
    invoke-direct {v2, p1, v3, v4}, Landroidx/constraintlayout/core/widgets/c;-><init>(Landroidx/constraintlayout/core/widgets/e;IZ)V

    .line 35
    aput-object v2, v0, v1

    .line 37
    iget p1, p0, Landroidx/constraintlayout/core/widgets/f;->N1:I

    .line 39
    add-int/lit8 p1, p1, 0x1

    .line 41
    iput p1, p0, Landroidx/constraintlayout/core/widgets/f;->N1:I

    .line 43
    return-void
.end method

.method private w2(Landroidx/constraintlayout/core/widgets/d;Landroidx/constraintlayout/core/i;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/e;->s(Ljava/lang/Object;)Landroidx/constraintlayout/core/i;

    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x5

    .line 11
    invoke-virtual {v0, p2, p1, v1, v2}, Landroidx/constraintlayout/core/e;->h(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 14
    return-void
.end method

.method private x2(Landroidx/constraintlayout/core/widgets/d;Landroidx/constraintlayout/core/i;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/e;->s(Ljava/lang/Object;)Landroidx/constraintlayout/core/i;

    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x5

    .line 11
    invoke-virtual {v0, p1, p2, v1, v2}, Landroidx/constraintlayout/core/e;->h(Landroidx/constraintlayout/core/i;Landroidx/constraintlayout/core/i;II)V

    .line 14
    return-void
.end method

.method private y2(Landroidx/constraintlayout/core/widgets/e;)V
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/widgets/f;->O1:I

    .line 3
    const/4 v1, 0x1

    .line 4
    add-int/2addr v0, v1

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/f;->P1:[Landroidx/constraintlayout/core/widgets/c;

    .line 7
    array-length v3, v2

    .line 8
    if-lt v0, v3, :cond_0

    .line 10
    array-length v0, v2

    .line 11
    mul-int/lit8 v0, v0, 0x2

    .line 13
    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, [Landroidx/constraintlayout/core/widgets/c;

    .line 19
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->P1:[Landroidx/constraintlayout/core/widgets/c;

    .line 21
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->P1:[Landroidx/constraintlayout/core/widgets/c;

    .line 23
    iget v2, p0, Landroidx/constraintlayout/core/widgets/f;->O1:I

    .line 25
    new-instance v3, Landroidx/constraintlayout/core/widgets/c;

    .line 27
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/f;->P2()Z

    .line 30
    move-result v4

    .line 31
    invoke-direct {v3, p1, v1, v4}, Landroidx/constraintlayout/core/widgets/c;-><init>(Landroidx/constraintlayout/core/widgets/e;IZ)V

    .line 34
    aput-object v3, v0, v2

    .line 36
    iget p1, p0, Landroidx/constraintlayout/core/widgets/f;->O1:I

    .line 38
    add-int/2addr p1, v1

    .line 39
    iput p1, p0, Landroidx/constraintlayout/core/widgets/f;->O1:I

    .line 41
    return-void
.end method


# virtual methods
.method A2(Landroidx/constraintlayout/core/widgets/d;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->b2:Ljava/lang/ref/WeakReference;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/f;->b2:Ljava/lang/ref/WeakReference;

    .line 17
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/constraintlayout/core/widgets/d;

    .line 23
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 26
    move-result v1

    .line 27
    if-le v0, v1, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void

    .line 31
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 33
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 36
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->b2:Ljava/lang/ref/WeakReference;

    .line 38
    return-void
.end method

.method public B2()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->D1:Landroidx/constraintlayout/core/widgets/analyzer/e;

    .line 3
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/widgets/analyzer/e;->f(Landroidx/constraintlayout/core/widgets/e$b;Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 14
    return-void
.end method

.method public C2(Z)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->D1:Landroidx/constraintlayout/core/widgets/analyzer/e;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/e;->g(Z)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public D2(Z)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->D1:Landroidx/constraintlayout/core/widgets/analyzer/e;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/e;->h(Z)Z

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public E2(ZI)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->D1:Landroidx/constraintlayout/core/widgets/analyzer/e;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/constraintlayout/core/widgets/analyzer/e;->i(ZI)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public F2(Landroidx/constraintlayout/core/f;)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->H1:Landroidx/constraintlayout/core/f;

    .line 3
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 5
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/e;->D(Landroidx/constraintlayout/core/f;)V

    .line 8
    return-void
.end method

.method public G2()Ljava/util/ArrayList;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/h;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_1

    .line 15
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 17
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Landroidx/constraintlayout/core/widgets/e;

    .line 23
    instance-of v4, v3, Landroidx/constraintlayout/core/widgets/h;

    .line 25
    if-eqz v4, :cond_0

    .line 27
    check-cast v3, Landroidx/constraintlayout/core/widgets/h;

    .line 29
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/h;->o2()I

    .line 32
    move-result v4

    .line 33
    if-nez v4, :cond_0

    .line 35
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    return-object v0
.end method

.method public H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->F1:Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 3
    return-object v0
.end method

.method public I2()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/widgets/f;->W1:I

    .line 3
    return v0
.end method

.method public J2()Landroidx/constraintlayout/core/e;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 3
    return-object v0
.end method

.method public K2()Ljava/util/ArrayList;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/widgets/h;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_1

    .line 15
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 17
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Landroidx/constraintlayout/core/widgets/e;

    .line 23
    instance-of v4, v3, Landroidx/constraintlayout/core/widgets/h;

    .line 25
    if-eqz v4, :cond_0

    .line 27
    check-cast v3, Landroidx/constraintlayout/core/widgets/h;

    .line 29
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/h;->o2()I

    .line 32
    move-result v4

    .line 33
    const/4 v5, 0x1

    .line 34
    if-ne v4, v5, :cond_0

    .line 36
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return-object v0
.end method

.method public L2()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public M2()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->D1:Landroidx/constraintlayout/core/widgets/analyzer/e;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/e;->o()V

    .line 6
    return-void
.end method

.method public N2()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->D1:Landroidx/constraintlayout/core/widgets/analyzer/e;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/widgets/analyzer/e;->p()V

    .line 6
    return-void
.end method

.method public O2()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/widgets/f;->Z1:Z

    .line 3
    return v0
.end method

.method public P2()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/widgets/f;->G1:Z

    .line 3
    return v0
.end method

.method public Q2()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/constraintlayout/core/widgets/f;->Y1:Z

    .line 3
    return v0
.end method

.method public R0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/e;->W()V

    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Landroidx/constraintlayout/core/widgets/f;->J1:I

    .line 9
    iput v0, p0, Landroidx/constraintlayout/core/widgets/f;->L1:I

    .line 11
    iput v0, p0, Landroidx/constraintlayout/core/widgets/f;->K1:I

    .line 13
    iput v0, p0, Landroidx/constraintlayout/core/widgets/f;->M1:I

    .line 15
    iput-boolean v0, p0, Landroidx/constraintlayout/core/widgets/f;->X1:Z

    .line 17
    invoke-super {p0}, Landroidx/constraintlayout/core/widgets/o;->R0()V

    .line 20
    return-void
.end method

.method public R2(IIIIIIIII)J
    .locals 11

    .prologue
    .line 1
    move/from16 v3, p8

    .line 3
    iput v3, p0, Landroidx/constraintlayout/core/widgets/f;->J1:I

    .line 5
    move/from16 v4, p9

    .line 7
    iput v4, p0, Landroidx/constraintlayout/core/widgets/f;->K1:I

    .line 9
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->C1:Landroidx/constraintlayout/core/widgets/analyzer/b;

    .line 11
    move-object v1, p0

    .line 12
    move v2, p1

    .line 13
    move v5, p2

    .line 14
    move v6, p3

    .line 15
    move v7, p4

    .line 16
    move/from16 v8, p5

    .line 18
    move/from16 v9, p6

    .line 20
    move/from16 v10, p7

    .line 22
    invoke-virtual/range {v0 .. v10}, Landroidx/constraintlayout/core/widgets/analyzer/b;->d(Landroidx/constraintlayout/core/widgets/f;IIIIIIIII)J

    .line 25
    move-result-wide p1

    .line 26
    return-wide p1
.end method

.method public T2(I)Z
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/core/widgets/f;->W1:I

    .line 3
    and-int/2addr v0, p1

    .line 4
    if-ne v0, p1, :cond_0

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    return p1
.end method

.method public V2(Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V
    .locals 1

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/widgets/f;->F1:Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 3
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->D1:Landroidx/constraintlayout/core/widgets/analyzer/e;

    .line 5
    invoke-virtual {v0, p1}, Landroidx/constraintlayout/core/widgets/analyzer/e;->u(Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 8
    return-void
.end method

.method public W2(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/widgets/f;->W1:I

    .line 3
    const/16 p1, 0x200

    .line 5
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/widgets/f;->T2(I)Z

    .line 8
    move-result p1

    .line 9
    sput-boolean p1, Landroidx/constraintlayout/core/e;->w:Z

    .line 11
    return-void
.end method

.method public X2(IIII)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/widgets/f;->J1:I

    .line 3
    iput p2, p0, Landroidx/constraintlayout/core/widgets/f;->K1:I

    .line 5
    iput p3, p0, Landroidx/constraintlayout/core/widgets/f;->L1:I

    .line 7
    iput p4, p0, Landroidx/constraintlayout/core/widgets/f;->M1:I

    .line 9
    return-void
.end method

.method public Y2(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/core/widgets/f;->E1:I

    .line 3
    return-void
.end method

.method public Z2(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/constraintlayout/core/widgets/f;->G1:Z

    .line 3
    return-void
.end method

.method public a3(Landroidx/constraintlayout/core/e;[Z)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    aput-boolean v1, p2, v0

    .line 5
    const/16 p2, 0x40

    .line 7
    invoke-virtual {p0, p2}, Landroidx/constraintlayout/core/widgets/f;->T2(I)Z

    .line 10
    move-result p2

    .line 11
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/core/widgets/e;->k2(Landroidx/constraintlayout/core/e;Z)V

    .line 14
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 16
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 19
    move-result v0

    .line 20
    move v2, v1

    .line 21
    :goto_0
    if-ge v1, v0, :cond_1

    .line 23
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 25
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Landroidx/constraintlayout/core/widgets/e;

    .line 31
    invoke-virtual {v3, p1, p2}, Landroidx/constraintlayout/core/widgets/e;->k2(Landroidx/constraintlayout/core/e;Z)V

    .line 34
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/e;->t0()Z

    .line 37
    move-result v3

    .line 38
    if-eqz v3, :cond_0

    .line 40
    const/4 v2, 0x1

    .line 41
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    return v2
.end method

.method public b0(Ljava/lang/StringBuilder;)V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/e;->o:Ljava/lang/String;

    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const-string v1, ":{\n"

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    const-string v1, "  actualWidth:"

    .line 27
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    iget v1, p0, Landroidx/constraintlayout/core/widgets/e;->d0:I

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    const-string v0, "\n"

    .line 44
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    new-instance v1, Ljava/lang/StringBuilder;

    .line 49
    const-string v2, "  actualHeight:"

    .line 51
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    iget v2, p0, Landroidx/constraintlayout/core/widgets/e;->e0:I

    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/o;->m2()Ljava/util/ArrayList;

    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 76
    move-result v1

    .line 77
    const/4 v2, 0x0

    .line 78
    :goto_0
    if-ge v2, v1, :cond_0

    .line 80
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 83
    move-result-object v3

    .line 84
    add-int/lit8 v2, v2, 0x1

    .line 86
    check-cast v3, Landroidx/constraintlayout/core/widgets/e;

    .line 88
    invoke-virtual {v3, p1}, Landroidx/constraintlayout/core/widgets/e;->b0(Ljava/lang/StringBuilder;)V

    .line 91
    const-string v3, ",\n"

    .line 93
    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    goto :goto_0

    .line 97
    :cond_0
    const-string v0, "}"

    .line 99
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    return-void
.end method

.method public b3()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->C1:Landroidx/constraintlayout/core/widgets/analyzer/b;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/constraintlayout/core/widgets/analyzer/b;->e(Landroidx/constraintlayout/core/widgets/f;)V

    .line 6
    return-void
.end method

.method public f0()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "ConstraintLayout"

    .line 3
    return-object v0
.end method

.method public j2(ZZ)V
    .locals 3

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/constraintlayout/core/widgets/e;->j2(ZZ)V

    .line 4
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 13
    iget-object v2, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 15
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroidx/constraintlayout/core/widgets/e;

    .line 21
    invoke-virtual {v2, p1, p2}, Landroidx/constraintlayout/core/widgets/e;->j2(ZZ)V

    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-void
.end method

.method public o2()V
    .locals 21

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    const/4 v2, 0x0

    .line 4
    iput v2, v1, Landroidx/constraintlayout/core/widgets/e;->h0:I

    .line 6
    iput v2, v1, Landroidx/constraintlayout/core/widgets/e;->i0:I

    .line 8
    iput-boolean v2, v1, Landroidx/constraintlayout/core/widgets/f;->Y1:Z

    .line 10
    iput-boolean v2, v1, Landroidx/constraintlayout/core/widgets/f;->Z1:Z

    .line 12
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 17
    move-result v3

    .line 18
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 21
    move-result v0

    .line 22
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 25
    move-result v0

    .line 26
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 29
    move-result v4

    .line 30
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 33
    move-result v4

    .line 34
    iget-object v5, v1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 36
    const/4 v6, 0x1

    .line 37
    aget-object v7, v5, v6

    .line 39
    aget-object v5, v5, v2

    .line 41
    iget-object v8, v1, Landroidx/constraintlayout/core/widgets/f;->H1:Landroidx/constraintlayout/core/f;

    .line 43
    if-eqz v8, :cond_0

    .line 45
    iget-wide v9, v8, Landroidx/constraintlayout/core/f;->K:J

    .line 47
    const-wide/16 v11, 0x1

    .line 49
    add-long/2addr v9, v11

    .line 50
    iput-wide v9, v8, Landroidx/constraintlayout/core/f;->K:J

    .line 52
    :cond_0
    iget v8, v1, Landroidx/constraintlayout/core/widgets/f;->E1:I

    .line 54
    if-nez v8, :cond_3

    .line 56
    iget v8, v1, Landroidx/constraintlayout/core/widgets/f;->W1:I

    .line 58
    invoke-static {v8, v6}, Landroidx/constraintlayout/core/widgets/k;->b(II)Z

    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_3

    .line 64
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 67
    move-result-object v8

    .line 68
    invoke-static {v1, v8}, Landroidx/constraintlayout/core/widgets/analyzer/h;->j(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)V

    .line 71
    move v8, v2

    .line 72
    :goto_0
    if-ge v8, v3, :cond_3

    .line 74
    iget-object v9, v1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 76
    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 79
    move-result-object v9

    .line 80
    check-cast v9, Landroidx/constraintlayout/core/widgets/e;

    .line 82
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/e;->F0()Z

    .line 85
    move-result v10

    .line 86
    if-eqz v10, :cond_2

    .line 88
    instance-of v10, v9, Landroidx/constraintlayout/core/widgets/h;

    .line 90
    if-nez v10, :cond_2

    .line 92
    instance-of v10, v9, Landroidx/constraintlayout/core/widgets/a;

    .line 94
    if-nez v10, :cond_2

    .line 96
    instance-of v10, v9, Landroidx/constraintlayout/core/widgets/n;

    .line 98
    if-nez v10, :cond_2

    .line 100
    invoke-virtual {v9}, Landroidx/constraintlayout/core/widgets/e;->E0()Z

    .line 103
    move-result v10

    .line 104
    if-nez v10, :cond_2

    .line 106
    invoke-virtual {v9, v2}, Landroidx/constraintlayout/core/widgets/e;->z(I)Landroidx/constraintlayout/core/widgets/e$b;

    .line 109
    move-result-object v10

    .line 110
    invoke-virtual {v9, v6}, Landroidx/constraintlayout/core/widgets/e;->z(I)Landroidx/constraintlayout/core/widgets/e$b;

    .line 113
    move-result-object v11

    .line 114
    sget-object v12, Landroidx/constraintlayout/core/widgets/e$b;->MATCH_CONSTRAINT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 116
    if-ne v10, v12, :cond_1

    .line 118
    iget v10, v9, Landroidx/constraintlayout/core/widgets/e;->w:I

    .line 120
    if-eq v10, v6, :cond_1

    .line 122
    if-ne v11, v12, :cond_1

    .line 124
    iget v10, v9, Landroidx/constraintlayout/core/widgets/e;->x:I

    .line 126
    if-eq v10, v6, :cond_1

    .line 128
    goto :goto_1

    .line 129
    :cond_1
    new-instance v10, Landroidx/constraintlayout/core/widgets/analyzer/b$a;

    .line 131
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 134
    iget-object v11, v1, Landroidx/constraintlayout/core/widgets/f;->F1:Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 136
    sget v12, Landroidx/constraintlayout/core/widgets/analyzer/b$a;->k:I

    .line 138
    invoke-static {v2, v9, v11, v10, v12}, Landroidx/constraintlayout/core/widgets/f;->S2(ILandroidx/constraintlayout/core/widgets/e;Landroidx/constraintlayout/core/widgets/analyzer/b$b;Landroidx/constraintlayout/core/widgets/analyzer/b$a;I)Z

    .line 141
    :cond_2
    :goto_1
    add-int/lit8 v8, v8, 0x1

    .line 143
    goto :goto_0

    .line 144
    :cond_3
    const/4 v8, 0x2

    .line 145
    if-le v3, v8, :cond_9

    .line 147
    sget-object v9, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 149
    if-eq v5, v9, :cond_4

    .line 151
    if-ne v7, v9, :cond_9

    .line 153
    :cond_4
    iget v10, v1, Landroidx/constraintlayout/core/widgets/f;->W1:I

    .line 155
    const/16 v11, 0x400

    .line 157
    invoke-static {v10, v11}, Landroidx/constraintlayout/core/widgets/k;->b(II)Z

    .line 160
    move-result v10

    .line 161
    if-eqz v10, :cond_9

    .line 163
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/f;->H2()Landroidx/constraintlayout/core/widgets/analyzer/b$b;

    .line 166
    move-result-object v10

    .line 167
    invoke-static {v1, v10}, Landroidx/constraintlayout/core/widgets/analyzer/i;->c(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/widgets/analyzer/b$b;)Z

    .line 170
    move-result v10

    .line 171
    if-eqz v10, :cond_9

    .line 173
    if-ne v5, v9, :cond_6

    .line 175
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 178
    move-result v10

    .line 179
    if-ge v0, v10, :cond_5

    .line 181
    if-lez v0, :cond_5

    .line 183
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 186
    iput-boolean v6, v1, Landroidx/constraintlayout/core/widgets/f;->Y1:Z

    .line 188
    goto :goto_2

    .line 189
    :cond_5
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 192
    move-result v0

    .line 193
    :cond_6
    :goto_2
    if-ne v7, v9, :cond_8

    .line 195
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 198
    move-result v9

    .line 199
    if-ge v4, v9, :cond_7

    .line 201
    if-lez v4, :cond_7

    .line 203
    invoke-virtual {v1, v4}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 206
    iput-boolean v6, v1, Landroidx/constraintlayout/core/widgets/f;->Z1:Z

    .line 208
    goto :goto_3

    .line 209
    :cond_7
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 212
    move-result v4

    .line 213
    :cond_8
    :goto_3
    move v9, v4

    .line 214
    move v4, v0

    .line 215
    move v0, v6

    .line 216
    goto :goto_4

    .line 217
    :cond_9
    move v9, v4

    .line 218
    move v4, v0

    .line 219
    move v0, v2

    .line 220
    :goto_4
    const/16 v10, 0x40

    .line 222
    invoke-virtual {v1, v10}, Landroidx/constraintlayout/core/widgets/f;->T2(I)Z

    .line 225
    move-result v11

    .line 226
    if-nez v11, :cond_b

    .line 228
    const/16 v11, 0x80

    .line 230
    invoke-virtual {v1, v11}, Landroidx/constraintlayout/core/widgets/f;->T2(I)Z

    .line 233
    move-result v11

    .line 234
    if-eqz v11, :cond_a

    .line 236
    goto :goto_5

    .line 237
    :cond_a
    move v11, v2

    .line 238
    goto :goto_6

    .line 239
    :cond_b
    :goto_5
    move v11, v6

    .line 240
    :goto_6
    iget-object v12, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 242
    iput-boolean v2, v12, Landroidx/constraintlayout/core/e;->i:Z

    .line 244
    iput-boolean v2, v12, Landroidx/constraintlayout/core/e;->j:Z

    .line 246
    iget v13, v1, Landroidx/constraintlayout/core/widgets/f;->W1:I

    .line 248
    if-eqz v13, :cond_c

    .line 250
    if-eqz v11, :cond_c

    .line 252
    iput-boolean v6, v12, Landroidx/constraintlayout/core/e;->j:Z

    .line 254
    :cond_c
    iget-object v11, v1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 256
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 259
    move-result-object v12

    .line 260
    sget-object v13, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 262
    if-eq v12, v13, :cond_e

    .line 264
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->j0()Landroidx/constraintlayout/core/widgets/e$b;

    .line 267
    move-result-object v12

    .line 268
    if-ne v12, v13, :cond_d

    .line 270
    goto :goto_7

    .line 271
    :cond_d
    move v12, v2

    .line 272
    goto :goto_8

    .line 273
    :cond_e
    :goto_7
    move v12, v6

    .line 274
    :goto_8
    invoke-direct {v1}, Landroidx/constraintlayout/core/widgets/f;->U2()V

    .line 277
    move v13, v2

    .line 278
    :goto_9
    if-ge v13, v3, :cond_10

    .line 280
    iget-object v14, v1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 282
    invoke-virtual {v14, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 285
    move-result-object v14

    .line 286
    check-cast v14, Landroidx/constraintlayout/core/widgets/e;

    .line 288
    instance-of v15, v14, Landroidx/constraintlayout/core/widgets/o;

    .line 290
    if-eqz v15, :cond_f

    .line 292
    check-cast v14, Landroidx/constraintlayout/core/widgets/o;

    .line 294
    invoke-virtual {v14}, Landroidx/constraintlayout/core/widgets/o;->o2()V

    .line 297
    :cond_f
    add-int/lit8 v13, v13, 0x1

    .line 299
    goto :goto_9

    .line 300
    :cond_10
    invoke-virtual {v1, v10}, Landroidx/constraintlayout/core/widgets/f;->T2(I)Z

    .line 303
    move-result v10

    .line 304
    move v13, v0

    .line 305
    move v0, v2

    .line 306
    move v14, v6

    .line 307
    :goto_a
    if-eqz v14, :cond_21

    .line 309
    add-int/lit8 v15, v0, 0x1

    .line 311
    :try_start_0
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 313
    invoke-virtual {v0}, Landroidx/constraintlayout/core/e;->W()V

    .line 316
    invoke-direct {v1}, Landroidx/constraintlayout/core/widgets/f;->U2()V

    .line 319
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 321
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/widgets/e;->o(Landroidx/constraintlayout/core/e;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    .line 324
    move v0, v2

    .line 325
    :goto_b
    if-ge v0, v3, :cond_11

    .line 327
    move/from16 v16, v2

    .line 329
    :try_start_1
    iget-object v2, v1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 331
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 334
    move-result-object v2

    .line 335
    check-cast v2, Landroidx/constraintlayout/core/widgets/e;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 337
    move/from16 v17, v8

    .line 339
    :try_start_2
    iget-object v8, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 341
    invoke-virtual {v2, v8}, Landroidx/constraintlayout/core/widgets/e;->o(Landroidx/constraintlayout/core/e;)V

    .line 344
    add-int/lit8 v0, v0, 0x1

    .line 346
    move/from16 v2, v16

    .line 348
    move/from16 v8, v17

    .line 350
    goto :goto_b

    .line 351
    :catch_0
    move-exception v0

    .line 352
    goto/16 :goto_e

    .line 354
    :catch_1
    move-exception v0

    .line 355
    :goto_c
    move/from16 v17, v8

    .line 357
    goto/16 :goto_e

    .line 359
    :cond_11
    move/from16 v16, v2

    .line 361
    move/from16 v17, v8

    .line 363
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 365
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/widgets/f;->s2(Landroidx/constraintlayout/core/e;)Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 368
    :try_start_3
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->b2:Ljava/lang/ref/WeakReference;

    .line 370
    const/4 v2, 0x0

    .line 371
    if-eqz v0, :cond_12

    .line 373
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 376
    move-result-object v0

    .line 377
    if-eqz v0, :cond_12

    .line 379
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->b2:Ljava/lang/ref/WeakReference;

    .line 381
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 384
    move-result-object v0

    .line 385
    check-cast v0, Landroidx/constraintlayout/core/widgets/d;

    .line 387
    iget-object v8, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 389
    iget-object v14, v1, Landroidx/constraintlayout/core/widgets/e;->R:Landroidx/constraintlayout/core/widgets/d;

    .line 391
    invoke-virtual {v8, v14}, Landroidx/constraintlayout/core/e;->s(Ljava/lang/Object;)Landroidx/constraintlayout/core/i;

    .line 394
    move-result-object v8

    .line 395
    invoke-direct {v1, v0, v8}, Landroidx/constraintlayout/core/widgets/f;->x2(Landroidx/constraintlayout/core/widgets/d;Landroidx/constraintlayout/core/i;)V

    .line 398
    iput-object v2, v1, Landroidx/constraintlayout/core/widgets/f;->b2:Ljava/lang/ref/WeakReference;

    .line 400
    goto :goto_d

    .line 401
    :catch_2
    move-exception v0

    .line 402
    move v14, v6

    .line 403
    goto :goto_e

    .line 404
    :cond_12
    :goto_d
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->d2:Ljava/lang/ref/WeakReference;

    .line 406
    if-eqz v0, :cond_13

    .line 408
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 411
    move-result-object v0

    .line 412
    if-eqz v0, :cond_13

    .line 414
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->d2:Ljava/lang/ref/WeakReference;

    .line 416
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 419
    move-result-object v0

    .line 420
    check-cast v0, Landroidx/constraintlayout/core/widgets/d;

    .line 422
    iget-object v8, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 424
    iget-object v14, v1, Landroidx/constraintlayout/core/widgets/e;->T:Landroidx/constraintlayout/core/widgets/d;

    .line 426
    invoke-virtual {v8, v14}, Landroidx/constraintlayout/core/e;->s(Ljava/lang/Object;)Landroidx/constraintlayout/core/i;

    .line 429
    move-result-object v8

    .line 430
    invoke-direct {v1, v0, v8}, Landroidx/constraintlayout/core/widgets/f;->w2(Landroidx/constraintlayout/core/widgets/d;Landroidx/constraintlayout/core/i;)V

    .line 433
    iput-object v2, v1, Landroidx/constraintlayout/core/widgets/f;->d2:Ljava/lang/ref/WeakReference;

    .line 435
    :cond_13
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->c2:Ljava/lang/ref/WeakReference;

    .line 437
    if-eqz v0, :cond_14

    .line 439
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 442
    move-result-object v0

    .line 443
    if-eqz v0, :cond_14

    .line 445
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->c2:Ljava/lang/ref/WeakReference;

    .line 447
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 450
    move-result-object v0

    .line 451
    check-cast v0, Landroidx/constraintlayout/core/widgets/d;

    .line 453
    iget-object v8, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 455
    iget-object v14, v1, Landroidx/constraintlayout/core/widgets/e;->Q:Landroidx/constraintlayout/core/widgets/d;

    .line 457
    invoke-virtual {v8, v14}, Landroidx/constraintlayout/core/e;->s(Ljava/lang/Object;)Landroidx/constraintlayout/core/i;

    .line 460
    move-result-object v8

    .line 461
    invoke-direct {v1, v0, v8}, Landroidx/constraintlayout/core/widgets/f;->x2(Landroidx/constraintlayout/core/widgets/d;Landroidx/constraintlayout/core/i;)V

    .line 464
    iput-object v2, v1, Landroidx/constraintlayout/core/widgets/f;->c2:Ljava/lang/ref/WeakReference;

    .line 466
    :cond_14
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->e2:Ljava/lang/ref/WeakReference;

    .line 468
    if-eqz v0, :cond_15

    .line 470
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 473
    move-result-object v0

    .line 474
    if-eqz v0, :cond_15

    .line 476
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->e2:Ljava/lang/ref/WeakReference;

    .line 478
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 481
    move-result-object v0

    .line 482
    check-cast v0, Landroidx/constraintlayout/core/widgets/d;

    .line 484
    iget-object v8, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 486
    iget-object v14, v1, Landroidx/constraintlayout/core/widgets/e;->S:Landroidx/constraintlayout/core/widgets/d;

    .line 488
    invoke-virtual {v8, v14}, Landroidx/constraintlayout/core/e;->s(Ljava/lang/Object;)Landroidx/constraintlayout/core/i;

    .line 491
    move-result-object v8

    .line 492
    invoke-direct {v1, v0, v8}, Landroidx/constraintlayout/core/widgets/f;->w2(Landroidx/constraintlayout/core/widgets/d;Landroidx/constraintlayout/core/i;)V

    .line 495
    iput-object v2, v1, Landroidx/constraintlayout/core/widgets/f;->e2:Ljava/lang/ref/WeakReference;

    .line 497
    :cond_15
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 499
    invoke-virtual {v0}, Landroidx/constraintlayout/core/e;->R()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    .line 502
    move v14, v6

    .line 503
    move/from16 v18, v14

    .line 505
    goto :goto_f

    .line 506
    :catch_3
    move-exception v0

    .line 507
    move/from16 v16, v2

    .line 509
    goto/16 :goto_c

    .line 511
    :goto_e
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 514
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 516
    new-instance v8, Ljava/lang/StringBuilder;

    .line 518
    move/from16 v18, v6

    .line 520
    const-string v6, "EXCEPTION : "

    .line 522
    invoke-direct {v8, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 525
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 528
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 531
    move-result-object v0

    .line 532
    invoke-virtual {v2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 535
    :goto_f
    if-eqz v14, :cond_16

    .line 537
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 539
    sget-object v2, Landroidx/constraintlayout/core/widgets/k;->n:[Z

    .line 541
    invoke-virtual {v1, v0, v2}, Landroidx/constraintlayout/core/widgets/f;->a3(Landroidx/constraintlayout/core/e;[Z)Z

    .line 544
    move-result v0

    .line 545
    goto :goto_11

    .line 546
    :cond_16
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 548
    invoke-virtual {v1, v0, v10}, Landroidx/constraintlayout/core/widgets/e;->k2(Landroidx/constraintlayout/core/e;Z)V

    .line 551
    move/from16 v0, v16

    .line 553
    :goto_10
    if-ge v0, v3, :cond_17

    .line 555
    iget-object v2, v1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 557
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 560
    move-result-object v2

    .line 561
    check-cast v2, Landroidx/constraintlayout/core/widgets/e;

    .line 563
    iget-object v6, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 565
    invoke-virtual {v2, v6, v10}, Landroidx/constraintlayout/core/widgets/e;->k2(Landroidx/constraintlayout/core/e;Z)V

    .line 568
    add-int/lit8 v0, v0, 0x1

    .line 570
    goto :goto_10

    .line 571
    :cond_17
    move/from16 v0, v16

    .line 573
    :goto_11
    const/16 v2, 0x8

    .line 575
    if-eqz v12, :cond_1a

    .line 577
    if-ge v15, v2, :cond_1a

    .line 579
    sget-object v6, Landroidx/constraintlayout/core/widgets/k;->n:[Z

    .line 581
    aget-boolean v6, v6, v17

    .line 583
    if-eqz v6, :cond_1a

    .line 585
    move/from16 v6, v16

    .line 587
    move v8, v6

    .line 588
    move v14, v8

    .line 589
    :goto_12
    if-ge v6, v3, :cond_18

    .line 591
    iget-object v2, v1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 593
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 596
    move-result-object v2

    .line 597
    check-cast v2, Landroidx/constraintlayout/core/widgets/e;

    .line 599
    move/from16 v19, v0

    .line 601
    iget v0, v2, Landroidx/constraintlayout/core/widgets/e;->h0:I

    .line 603
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 606
    move-result v20

    .line 607
    add-int v0, v20, v0

    .line 609
    invoke-static {v8, v0}, Ljava/lang/Math;->max(II)I

    .line 612
    move-result v8

    .line 613
    iget v0, v2, Landroidx/constraintlayout/core/widgets/e;->i0:I

    .line 615
    invoke-virtual {v2}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 618
    move-result v2

    .line 619
    add-int/2addr v2, v0

    .line 620
    invoke-static {v14, v2}, Ljava/lang/Math;->max(II)I

    .line 623
    move-result v14

    .line 624
    add-int/lit8 v6, v6, 0x1

    .line 626
    move/from16 v0, v19

    .line 628
    const/16 v2, 0x8

    .line 630
    goto :goto_12

    .line 631
    :cond_18
    move/from16 v19, v0

    .line 633
    iget v0, v1, Landroidx/constraintlayout/core/widgets/e;->o0:I

    .line 635
    invoke-static {v0, v8}, Ljava/lang/Math;->max(II)I

    .line 638
    move-result v0

    .line 639
    iget v2, v1, Landroidx/constraintlayout/core/widgets/e;->p0:I

    .line 641
    invoke-static {v2, v14}, Ljava/lang/Math;->max(II)I

    .line 644
    move-result v2

    .line 645
    sget-object v6, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 647
    if-ne v5, v6, :cond_19

    .line 649
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 652
    move-result v8

    .line 653
    if-ge v8, v0, :cond_19

    .line 655
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 658
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 660
    aput-object v6, v0, v16

    .line 662
    move/from16 v13, v18

    .line 664
    move/from16 v19, v13

    .line 666
    :cond_19
    if-ne v7, v6, :cond_1b

    .line 668
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 671
    move-result v0

    .line 672
    if-ge v0, v2, :cond_1b

    .line 674
    invoke-virtual {v1, v2}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 677
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 679
    aput-object v6, v0, v18

    .line 681
    move/from16 v13, v18

    .line 683
    move/from16 v19, v13

    .line 685
    goto :goto_13

    .line 686
    :cond_1a
    move/from16 v19, v0

    .line 688
    :cond_1b
    :goto_13
    iget v0, v1, Landroidx/constraintlayout/core/widgets/e;->o0:I

    .line 690
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 693
    move-result v2

    .line 694
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 697
    move-result v0

    .line 698
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 701
    move-result v2

    .line 702
    if-le v0, v2, :cond_1c

    .line 704
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 707
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 709
    sget-object v2, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 711
    aput-object v2, v0, v16

    .line 713
    move/from16 v13, v18

    .line 715
    move/from16 v19, v13

    .line 717
    :cond_1c
    iget v0, v1, Landroidx/constraintlayout/core/widgets/e;->p0:I

    .line 719
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 722
    move-result v2

    .line 723
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 726
    move-result v0

    .line 727
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 730
    move-result v2

    .line 731
    if-le v0, v2, :cond_1d

    .line 733
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 736
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 738
    sget-object v2, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 740
    aput-object v2, v0, v18

    .line 742
    move/from16 v13, v18

    .line 744
    move/from16 v19, v13

    .line 746
    :cond_1d
    if-nez v13, :cond_1f

    .line 748
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 750
    aget-object v0, v0, v16

    .line 752
    sget-object v2, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 754
    if-ne v0, v2, :cond_1e

    .line 756
    if-lez v4, :cond_1e

    .line 758
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->m0()I

    .line 761
    move-result v0

    .line 762
    if-le v0, v4, :cond_1e

    .line 764
    move/from16 v6, v18

    .line 766
    iput-boolean v6, v1, Landroidx/constraintlayout/core/widgets/f;->Y1:Z

    .line 768
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 770
    sget-object v8, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 772
    aput-object v8, v0, v16

    .line 774
    invoke-virtual {v1, v4}, Landroidx/constraintlayout/core/widgets/e;->d2(I)V

    .line 777
    move v13, v6

    .line 778
    move/from16 v19, v13

    .line 780
    goto :goto_14

    .line 781
    :cond_1e
    move/from16 v6, v18

    .line 783
    :goto_14
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 785
    aget-object v0, v0, v6

    .line 787
    if-ne v0, v2, :cond_1f

    .line 789
    if-lez v9, :cond_1f

    .line 791
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/e;->D()I

    .line 794
    move-result v0

    .line 795
    if-le v0, v9, :cond_1f

    .line 797
    iput-boolean v6, v1, Landroidx/constraintlayout/core/widgets/f;->Z1:Z

    .line 799
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 801
    sget-object v2, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 803
    aput-object v2, v0, v6

    .line 805
    invoke-virtual {v1, v9}, Landroidx/constraintlayout/core/widgets/e;->z1(I)V

    .line 808
    const/16 v0, 0x8

    .line 810
    const/4 v13, 0x1

    .line 811
    const/16 v19, 0x1

    .line 813
    goto :goto_15

    .line 814
    :cond_1f
    const/16 v0, 0x8

    .line 816
    :goto_15
    if-le v15, v0, :cond_20

    .line 818
    move/from16 v14, v16

    .line 820
    goto :goto_16

    .line 821
    :cond_20
    move/from16 v14, v19

    .line 823
    :goto_16
    move v0, v15

    .line 824
    move/from16 v2, v16

    .line 826
    move/from16 v8, v17

    .line 828
    const/4 v6, 0x1

    .line 829
    goto/16 :goto_a

    .line 831
    :cond_21
    move/from16 v16, v2

    .line 833
    iput-object v11, v1, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 835
    if-eqz v13, :cond_22

    .line 837
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 839
    aput-object v5, v0, v16

    .line 841
    const/16 v18, 0x1

    .line 843
    aput-object v7, v0, v18

    .line 845
    :cond_22
    iget-object v0, v1, Landroidx/constraintlayout/core/widgets/f;->I1:Landroidx/constraintlayout/core/e;

    .line 847
    invoke-virtual {v0}, Landroidx/constraintlayout/core/e;->E()Landroidx/constraintlayout/core/c;

    .line 850
    move-result-object v0

    .line 851
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/widgets/o;->W0(Landroidx/constraintlayout/core/c;)V

    .line 854
    return-void
.end method

.method r2(Landroidx/constraintlayout/core/widgets/e;I)V
    .locals 1

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/widgets/f;->t2(Landroidx/constraintlayout/core/widgets/e;)V

    .line 6
    return-void

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    if-ne p2, v0, :cond_1

    .line 10
    invoke-direct {p0, p1}, Landroidx/constraintlayout/core/widgets/f;->y2(Landroidx/constraintlayout/core/widgets/e;)V

    .line 13
    :cond_1
    return-void
.end method

.method public s2(Landroidx/constraintlayout/core/e;)Z
    .locals 12

    .prologue
    .line 1
    const/16 v0, 0x40

    .line 3
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/widgets/f;->T2(I)Z

    .line 6
    move-result v0

    .line 7
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/widgets/e;->g(Landroidx/constraintlayout/core/e;Z)V

    .line 10
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 12
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    move v3, v2

    .line 18
    move v4, v3

    .line 19
    :goto_0
    const/4 v5, 0x1

    .line 20
    if-ge v3, v1, :cond_1

    .line 22
    iget-object v6, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 24
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v6

    .line 28
    check-cast v6, Landroidx/constraintlayout/core/widgets/e;

    .line 30
    invoke-virtual {v6, v2, v2}, Landroidx/constraintlayout/core/widgets/e;->H1(IZ)V

    .line 33
    invoke-virtual {v6, v5, v2}, Landroidx/constraintlayout/core/widgets/e;->H1(IZ)V

    .line 36
    instance-of v6, v6, Landroidx/constraintlayout/core/widgets/a;

    .line 38
    if-eqz v6, :cond_0

    .line 40
    move v4, v5

    .line 41
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    if-eqz v4, :cond_3

    .line 46
    move v3, v2

    .line 47
    :goto_1
    if-ge v3, v1, :cond_3

    .line 49
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 51
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 54
    move-result-object v4

    .line 55
    check-cast v4, Landroidx/constraintlayout/core/widgets/e;

    .line 57
    instance-of v6, v4, Landroidx/constraintlayout/core/widgets/a;

    .line 59
    if-eqz v6, :cond_2

    .line 61
    check-cast v4, Landroidx/constraintlayout/core/widgets/a;

    .line 63
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/a;->t2()V

    .line 66
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 71
    invoke-virtual {v3}, Ljava/util/HashSet;->clear()V

    .line 74
    move v3, v2

    .line 75
    :goto_2
    if-ge v3, v1, :cond_6

    .line 77
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 79
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 82
    move-result-object v4

    .line 83
    check-cast v4, Landroidx/constraintlayout/core/widgets/e;

    .line 85
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->f()Z

    .line 88
    move-result v6

    .line 89
    if-eqz v6, :cond_5

    .line 91
    instance-of v6, v4, Landroidx/constraintlayout/core/widgets/n;

    .line 93
    if-eqz v6, :cond_4

    .line 95
    iget-object v6, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 97
    invoke-virtual {v6, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 100
    goto :goto_3

    .line 101
    :cond_4
    invoke-virtual {v4, p1, v0}, Landroidx/constraintlayout/core/widgets/e;->g(Landroidx/constraintlayout/core/e;Z)V

    .line 104
    :cond_5
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 106
    goto :goto_2

    .line 107
    :cond_6
    :goto_4
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 109
    invoke-virtual {v3}, Ljava/util/HashSet;->size()I

    .line 112
    move-result v3

    .line 113
    if-lez v3, :cond_a

    .line 115
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 117
    invoke-virtual {v3}, Ljava/util/HashSet;->size()I

    .line 120
    move-result v3

    .line 121
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 123
    invoke-virtual {v4}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 126
    move-result-object v4

    .line 127
    :cond_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 130
    move-result v6

    .line 131
    if-eqz v6, :cond_8

    .line 133
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 136
    move-result-object v6

    .line 137
    check-cast v6, Landroidx/constraintlayout/core/widgets/e;

    .line 139
    check-cast v6, Landroidx/constraintlayout/core/widgets/n;

    .line 141
    iget-object v7, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 143
    invoke-virtual {v6, v7}, Landroidx/constraintlayout/core/widgets/n;->p2(Ljava/util/HashSet;)Z

    .line 146
    move-result v7

    .line 147
    if-eqz v7, :cond_7

    .line 149
    invoke-virtual {v6, p1, v0}, Landroidx/constraintlayout/core/widgets/e;->g(Landroidx/constraintlayout/core/e;Z)V

    .line 152
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 154
    invoke-virtual {v4, v6}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 157
    :cond_8
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 159
    invoke-virtual {v4}, Ljava/util/HashSet;->size()I

    .line 162
    move-result v4

    .line 163
    if-ne v3, v4, :cond_6

    .line 165
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 167
    invoke-virtual {v3}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 170
    move-result-object v3

    .line 171
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 174
    move-result v4

    .line 175
    if-eqz v4, :cond_9

    .line 177
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 180
    move-result-object v4

    .line 181
    check-cast v4, Landroidx/constraintlayout/core/widgets/e;

    .line 183
    invoke-virtual {v4, p1, v0}, Landroidx/constraintlayout/core/widgets/e;->g(Landroidx/constraintlayout/core/e;Z)V

    .line 186
    goto :goto_5

    .line 187
    :cond_9
    iget-object v3, p0, Landroidx/constraintlayout/core/widgets/f;->f2:Ljava/util/HashSet;

    .line 189
    invoke-virtual {v3}, Ljava/util/HashSet;->clear()V

    .line 192
    goto :goto_4

    .line 193
    :cond_a
    sget-boolean v3, Landroidx/constraintlayout/core/e;->w:Z

    .line 195
    if-eqz v3, :cond_e

    .line 197
    new-instance v9, Ljava/util/HashSet;

    .line 199
    invoke-direct {v9}, Ljava/util/HashSet;-><init>()V

    .line 202
    move v3, v2

    .line 203
    :goto_6
    if-ge v3, v1, :cond_c

    .line 205
    iget-object v4, p0, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 207
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 210
    move-result-object v4

    .line 211
    check-cast v4, Landroidx/constraintlayout/core/widgets/e;

    .line 213
    invoke-virtual {v4}, Landroidx/constraintlayout/core/widgets/e;->f()Z

    .line 216
    move-result v6

    .line 217
    if-nez v6, :cond_b

    .line 219
    invoke-virtual {v9, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 222
    :cond_b
    add-int/lit8 v3, v3, 0x1

    .line 224
    goto :goto_6

    .line 225
    :cond_c
    invoke-virtual {p0}, Landroidx/constraintlayout/core/widgets/e;->H()Landroidx/constraintlayout/core/widgets/e$b;

    .line 228
    move-result-object v1

    .line 229
    sget-object v3, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 231
    if-ne v1, v3, :cond_d

    .line 233
    move v10, v2

    .line 234
    goto :goto_7

    .line 235
    :cond_d
    move v10, v5

    .line 236
    :goto_7
    const/4 v11, 0x0

    .line 237
    move-object v7, p0

    .line 238
    move-object v6, p0

    .line 239
    move-object v8, p1

    .line 240
    invoke-virtual/range {v6 .. v11}, Landroidx/constraintlayout/core/widgets/e;->e(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/e;Ljava/util/HashSet;IZ)V

    .line 243
    invoke-virtual {v9}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 246
    move-result-object p1

    .line 247
    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 250
    move-result v1

    .line 251
    if-eqz v1, :cond_14

    .line 253
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 256
    move-result-object v1

    .line 257
    check-cast v1, Landroidx/constraintlayout/core/widgets/e;

    .line 259
    invoke-static {p0, v8, v1}, Landroidx/constraintlayout/core/widgets/k;->a(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/e;Landroidx/constraintlayout/core/widgets/e;)V

    .line 262
    invoke-virtual {v1, v8, v0}, Landroidx/constraintlayout/core/widgets/e;->g(Landroidx/constraintlayout/core/e;Z)V

    .line 265
    goto :goto_8

    .line 266
    :cond_e
    move-object v6, p0

    .line 267
    move-object v8, p1

    .line 268
    move p1, v2

    .line 269
    :goto_9
    if-ge p1, v1, :cond_14

    .line 271
    iget-object v3, v6, Landroidx/constraintlayout/core/widgets/o;->B1:Ljava/util/ArrayList;

    .line 273
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 276
    move-result-object v3

    .line 277
    check-cast v3, Landroidx/constraintlayout/core/widgets/e;

    .line 279
    instance-of v4, v3, Landroidx/constraintlayout/core/widgets/f;

    .line 281
    if-eqz v4, :cond_12

    .line 283
    iget-object v4, v3, Landroidx/constraintlayout/core/widgets/e;->b0:[Landroidx/constraintlayout/core/widgets/e$b;

    .line 285
    aget-object v7, v4, v2

    .line 287
    aget-object v4, v4, v5

    .line 289
    sget-object v9, Landroidx/constraintlayout/core/widgets/e$b;->WRAP_CONTENT:Landroidx/constraintlayout/core/widgets/e$b;

    .line 291
    if-ne v7, v9, :cond_f

    .line 293
    sget-object v10, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 295
    invoke-virtual {v3, v10}, Landroidx/constraintlayout/core/widgets/e;->E1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 298
    :cond_f
    if-ne v4, v9, :cond_10

    .line 300
    sget-object v10, Landroidx/constraintlayout/core/widgets/e$b;->FIXED:Landroidx/constraintlayout/core/widgets/e$b;

    .line 302
    invoke-virtual {v3, v10}, Landroidx/constraintlayout/core/widgets/e;->Z1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 305
    :cond_10
    invoke-virtual {v3, v8, v0}, Landroidx/constraintlayout/core/widgets/e;->g(Landroidx/constraintlayout/core/e;Z)V

    .line 308
    if-ne v7, v9, :cond_11

    .line 310
    invoke-virtual {v3, v7}, Landroidx/constraintlayout/core/widgets/e;->E1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 313
    :cond_11
    if-ne v4, v9, :cond_13

    .line 315
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/core/widgets/e;->Z1(Landroidx/constraintlayout/core/widgets/e$b;)V

    .line 318
    goto :goto_a

    .line 319
    :cond_12
    invoke-static {p0, v8, v3}, Landroidx/constraintlayout/core/widgets/k;->a(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/e;Landroidx/constraintlayout/core/widgets/e;)V

    .line 322
    invoke-virtual {v3}, Landroidx/constraintlayout/core/widgets/e;->f()Z

    .line 325
    move-result v4

    .line 326
    if-nez v4, :cond_13

    .line 328
    invoke-virtual {v3, v8, v0}, Landroidx/constraintlayout/core/widgets/e;->g(Landroidx/constraintlayout/core/e;Z)V

    .line 331
    :cond_13
    :goto_a
    add-int/lit8 p1, p1, 0x1

    .line 333
    goto :goto_9

    .line 334
    :cond_14
    iget p1, v6, Landroidx/constraintlayout/core/widgets/f;->N1:I

    .line 336
    const/4 v0, 0x0

    .line 337
    if-lez p1, :cond_15

    .line 339
    invoke-static {p0, v8, v0, v2}, Landroidx/constraintlayout/core/widgets/b;->b(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/e;Ljava/util/ArrayList;I)V

    .line 342
    :cond_15
    iget p1, v6, Landroidx/constraintlayout/core/widgets/f;->O1:I

    .line 344
    if-lez p1, :cond_16

    .line 346
    invoke-static {p0, v8, v0, v5}, Landroidx/constraintlayout/core/widgets/b;->b(Landroidx/constraintlayout/core/widgets/f;Landroidx/constraintlayout/core/e;Ljava/util/ArrayList;I)V

    .line 349
    :cond_16
    return v5
.end method

.method public u2(Landroidx/constraintlayout/core/widgets/d;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->e2:Ljava/lang/ref/WeakReference;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/f;->e2:Ljava/lang/ref/WeakReference;

    .line 17
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/constraintlayout/core/widgets/d;

    .line 23
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 26
    move-result v1

    .line 27
    if-le v0, v1, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void

    .line 31
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 33
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 36
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->e2:Ljava/lang/ref/WeakReference;

    .line 38
    return-void
.end method

.method public v2(Landroidx/constraintlayout/core/widgets/d;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->c2:Ljava/lang/ref/WeakReference;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/f;->c2:Ljava/lang/ref/WeakReference;

    .line 17
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/constraintlayout/core/widgets/d;

    .line 23
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 26
    move-result v1

    .line 27
    if-le v0, v1, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void

    .line 31
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 33
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 36
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->c2:Ljava/lang/ref/WeakReference;

    .line 38
    return-void
.end method

.method z2(Landroidx/constraintlayout/core/widgets/d;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->d2:Ljava/lang/ref/WeakReference;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-virtual {p1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 14
    move-result v0

    .line 15
    iget-object v1, p0, Landroidx/constraintlayout/core/widgets/f;->d2:Ljava/lang/ref/WeakReference;

    .line 17
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    check-cast v1, Landroidx/constraintlayout/core/widgets/d;

    .line 23
    invoke-virtual {v1}, Landroidx/constraintlayout/core/widgets/d;->f()I

    .line 26
    move-result v1

    .line 27
    if-le v0, v1, :cond_0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    return-void

    .line 31
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 33
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 36
    iput-object v0, p0, Landroidx/constraintlayout/core/widgets/f;->d2:Ljava/lang/ref/WeakReference;

    .line 38
    return-void
.end method
