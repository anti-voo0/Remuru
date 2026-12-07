.class public final Landroidx/media3/exoplayer/trackselection/o$e$a;
.super Landroidx/media3/common/t4$c;
.source "DefaultTrackSelector.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/trackselection/o$e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private J:Z

.field private K:Z

.field private L:Z

.field private M:Z

.field private N:Z

.field private O:Z

.field private P:Z

.field private Q:Z

.field private R:Z

.field private S:Z

.field private T:Z

.field private U:Z

.field private V:Z

.field private W:Z

.field private X:Z

.field private final Y:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Ljava/util/Map<",
            "Landroidx/media3/exoplayer/source/f2;",
            "Landroidx/media3/exoplayer/trackselection/o$g;",
            ">;>;"
        }
    .end annotation
.end field

.field private final Z:Landroid/util/SparseBooleanArray;


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 3
    invoke-direct {p0}, Landroidx/media3/common/t4$c;-><init>()V

    .line 4
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y:Landroid/util/SparseArray;

    .line 5
    new-instance v0, Landroid/util/SparseBooleanArray;

    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Z:Landroid/util/SparseBooleanArray;

    .line 6
    invoke-direct {p0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->k1()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/l;
        replacement = "this()"
    .end annotation

    .prologue
    .line 7
    invoke-direct {p0}, Landroidx/media3/exoplayer/trackselection/o$e$a;-><init>()V

    return-void
.end method

.method private constructor <init>(Landroid/os/Bundle;)V
    .locals 3

    .prologue
    .line 26
    invoke-direct {p0, p1}, Landroidx/media3/common/t4$c;-><init>(Landroid/os/Bundle;)V

    .line 27
    invoke-direct {p0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->k1()V

    .line 28
    sget-object v0, Landroidx/media3/exoplayer/trackselection/o$e;->P0:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 29
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->m()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->y0:Z

    .line 30
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 31
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->J:Z

    .line 32
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->x()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->z0:Z

    .line 33
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 34
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->K:Z

    .line 35
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->G()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->A0:Z

    .line 36
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 37
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->L:Z

    .line 38
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->H()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->B0:Z

    .line 39
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 40
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->M:Z

    .line 41
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->I()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->C0:Z

    .line 42
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 43
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->N:Z

    .line 44
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->J()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->D0:Z

    .line 45
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 46
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->O:Z

    .line 47
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->K()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->E0:Z

    .line 48
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 49
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->P:Z

    .line 50
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->L()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->F0:Z

    .line 51
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 52
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Q:Z

    .line 53
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->c()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->G0:Z

    .line 54
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 55
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->R:Z

    .line 56
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->d()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->H0:Z

    .line 57
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 58
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->S:Z

    .line 59
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->e()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->I0:Z

    .line 60
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 61
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->T:Z

    .line 62
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->f()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->J0:Z

    .line 63
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 64
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->U:Z

    .line 65
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->g()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->K0:Z

    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 66
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->V:Z

    .line 67
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->h()Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, v0, Landroidx/media3/exoplayer/trackselection/o$e;->L0:Z

    .line 68
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    .line 69
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->W:Z

    .line 70
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->i()Ljava/lang/String;

    move-result-object v1

    iget-boolean v0, v0, Landroidx/media3/exoplayer/trackselection/o$e;->M0:Z

    .line 71
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    .line 72
    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->X:Z

    .line 73
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y:Landroid/util/SparseArray;

    .line 74
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->o2(Landroid/os/Bundle;)V

    .line 75
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->j()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    move-result-object p1

    .line 76
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;->l1([I)Landroid/util/SparseBooleanArray;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Z:Landroid/util/SparseBooleanArray;

    return-void
.end method

.method synthetic constructor <init>(Landroid/os/Bundle;Landroidx/media3/exoplayer/trackselection/o$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;-><init>(Landroid/os/Bundle;)V

    return-void
.end method

.method private constructor <init>(Landroidx/media3/exoplayer/trackselection/o$e;)V
    .locals 1

    .prologue
    .line 8
    invoke-direct {p0, p1}, Landroidx/media3/common/t4$c;-><init>(Landroidx/media3/common/t4;)V

    .line 9
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->y0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->J:Z

    .line 10
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->z0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->K:Z

    .line 11
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->A0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->L:Z

    .line 12
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->B0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->M:Z

    .line 13
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->C0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->N:Z

    .line 14
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->D0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->O:Z

    .line 15
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->E0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->P:Z

    .line 16
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->F0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Q:Z

    .line 17
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->G0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->R:Z

    .line 18
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->H0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->S:Z

    .line 19
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->I0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->T:Z

    .line 20
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->J0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->U:Z

    .line 21
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->K0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->V:Z

    .line 22
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->L0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->W:Z

    .line 23
    iget-boolean v0, p1, Landroidx/media3/exoplayer/trackselection/o$e;->M0:Z

    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->X:Z

    .line 24
    invoke-static {p1}, Landroidx/media3/exoplayer/trackselection/o$e;->Q(Landroidx/media3/exoplayer/trackselection/o$e;)Landroid/util/SparseArray;

    move-result-object v0

    invoke-static {v0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->j1(Landroid/util/SparseArray;)Landroid/util/SparseArray;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y:Landroid/util/SparseArray;

    .line 25
    invoke-static {p1}, Landroidx/media3/exoplayer/trackselection/o$e;->R(Landroidx/media3/exoplayer/trackselection/o$e;)Landroid/util/SparseBooleanArray;

    move-result-object p1

    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clone()Landroid/util/SparseBooleanArray;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Z:Landroid/util/SparseBooleanArray;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/trackselection/o$e;Landroidx/media3/exoplayer/trackselection/o$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/trackselection/o$e$a;-><init>(Landroidx/media3/exoplayer/trackselection/o$e;)V

    return-void
.end method

.method static synthetic I0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->J:Z

    .line 3
    return p0
.end method

.method static synthetic J0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->K:Z

    .line 3
    return p0
.end method

.method static synthetic K0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->L:Z

    .line 3
    return p0
.end method

.method static synthetic L0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->M:Z

    .line 3
    return p0
.end method

.method static synthetic M0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->N:Z

    .line 3
    return p0
.end method

.method static synthetic N0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->O:Z

    .line 3
    return p0
.end method

.method static synthetic O0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->P:Z

    .line 3
    return p0
.end method

.method static synthetic P0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Q:Z

    .line 3
    return p0
.end method

.method static synthetic Q0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->R:Z

    .line 3
    return p0
.end method

.method static synthetic R0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->S:Z

    .line 3
    return p0
.end method

.method static synthetic S0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->T:Z

    .line 3
    return p0
.end method

.method static synthetic T0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->U:Z

    .line 3
    return p0
.end method

.method static synthetic U0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->V:Z

    .line 3
    return p0
.end method

.method static synthetic V0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->W:Z

    .line 3
    return p0
.end method

.method static synthetic W0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->X:Z

    .line 3
    return p0
.end method

.method static synthetic X0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Landroid/util/SparseArray;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y:Landroid/util/SparseArray;

    .line 3
    return-object p0
.end method

.method static synthetic Y0(Landroidx/media3/exoplayer/trackselection/o$e$a;)Landroid/util/SparseBooleanArray;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Z:Landroid/util/SparseBooleanArray;

    .line 3
    return-object p0
.end method

.method private static j1(Landroid/util/SparseArray;)Landroid/util/SparseArray;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/SparseArray<",
            "Ljava/util/Map<",
            "Landroidx/media3/exoplayer/source/f2;",
            "Landroidx/media3/exoplayer/trackselection/o$g;",
            ">;>;)",
            "Landroid/util/SparseArray<",
            "Ljava/util/Map<",
            "Landroidx/media3/exoplayer/source/f2;",
            "Landroidx/media3/exoplayer/trackselection/o$g;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/util/SparseArray;

    .line 3
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_0

    .line 13
    invoke-virtual {p0, v1}, Landroid/util/SparseArray;->keyAt(I)I

    .line 16
    move-result v2

    .line 17
    new-instance v3, Ljava/util/HashMap;

    .line 19
    invoke-virtual {p0, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 22
    move-result-object v4

    .line 23
    check-cast v4, Ljava/util/Map;

    .line 25
    invoke-direct {v3, v4}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 28
    invoke-virtual {v0, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-object v0
.end method

.method private k1()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->J:Z

    .line 4
    const/4 v1, 0x0

    .line 5
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->K:Z

    .line 7
    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->L:Z

    .line 9
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->M:Z

    .line 11
    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->N:Z

    .line 13
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->O:Z

    .line 15
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->P:Z

    .line 17
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Q:Z

    .line 19
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->R:Z

    .line 21
    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->S:Z

    .line 23
    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->T:Z

    .line 25
    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->U:Z

    .line 27
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->V:Z

    .line 29
    iput-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->W:Z

    .line 31
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->X:Z

    .line 33
    return-void
.end method

.method private l1([I)Landroid/util/SparseBooleanArray;
    .locals 5
    .param p1    # [I
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    new-instance p1, Landroid/util/SparseBooleanArray;

    .line 5
    invoke-direct {p1}, Landroid/util/SparseBooleanArray;-><init>()V

    .line 8
    return-object p1

    .line 9
    :cond_0
    new-instance v0, Landroid/util/SparseBooleanArray;

    .line 11
    array-length v1, p1

    .line 12
    invoke-direct {v0, v1}, Landroid/util/SparseBooleanArray;-><init>(I)V

    .line 15
    array-length v1, p1

    .line 16
    const/4 v2, 0x0

    .line 17
    :goto_0
    if-ge v2, v1, :cond_1

    .line 19
    aget v3, p1, v2

    .line 21
    const/4 v4, 0x1

    .line 22
    invoke-virtual {v0, v3, v4}, Landroid/util/SparseBooleanArray;->append(IZ)V

    .line 25
    add-int/lit8 v2, v2, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return-object v0
.end method

.method private o2(Landroid/os/Bundle;)V
    .locals 6

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->l()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->n()Ljava/lang/String;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getParcelableArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 16
    move-result-object v1

    .line 17
    if-nez v1, :cond_0

    .line 19
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 22
    move-result-object v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v2, Landroidx/media3/exoplayer/trackselection/r;

    .line 26
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 29
    invoke-static {v2, v1}, Landroidx/media3/common/util/i;->d(Lcom/google/common/base/t;Ljava/util/List;)Lcom/google/common/collect/k6;

    .line 32
    move-result-object v1

    .line 33
    :goto_0
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o$e;->o()Ljava/lang/String;

    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {p1, v2}, Landroid/os/Bundle;->getSparseParcelableArray(Ljava/lang/String;)Landroid/util/SparseArray;

    .line 40
    move-result-object p1

    .line 41
    if-nez p1, :cond_1

    .line 43
    new-instance p1, Landroid/util/SparseArray;

    .line 45
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    new-instance v2, Landroidx/media3/exoplayer/trackselection/s;

    .line 51
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 54
    invoke-static {v2, p1}, Landroidx/media3/common/util/i;->e(Lcom/google/common/base/t;Landroid/util/SparseArray;)Landroid/util/SparseArray;

    .line 57
    move-result-object p1

    .line 58
    :goto_1
    if-eqz v0, :cond_3

    .line 60
    array-length v2, v0

    .line 61
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 64
    move-result v3

    .line 65
    if-eq v2, v3, :cond_2

    .line 67
    goto :goto_3

    .line 68
    :cond_2
    const/4 v2, 0x0

    .line 69
    :goto_2
    array-length v3, v0

    .line 70
    if-ge v2, v3, :cond_3

    .line 72
    aget v3, v0, v2

    .line 74
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 77
    move-result-object v4

    .line 78
    check-cast v4, Landroidx/media3/exoplayer/source/f2;

    .line 80
    invoke-virtual {p1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 83
    move-result-object v5

    .line 84
    check-cast v5, Landroidx/media3/exoplayer/trackselection/o$g;

    .line 86
    invoke-virtual {p0, v3, v4, v5}, Landroidx/media3/exoplayer/trackselection/o$e$a;->n2(ILandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/o$g;)Landroidx/media3/exoplayer/trackselection/o$e$a;

    .line 89
    add-int/lit8 v2, v2, 0x1

    .line 91
    goto :goto_2

    .line 92
    :cond_3
    :goto_3
    return-void
.end method


# virtual methods
.method public A0(I)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->A0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public A1(Ljava/util/Set;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/media3/exoplayer/trackselection/o$e$a;"
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->V(Ljava/util/Set;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public B0(Z)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->B0(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public B1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->N:Z

    .line 3
    return-object p0
.end method

.method public C0(Z)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->C0(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public C1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->U:Z

    .line 3
    return-object p0
.end method

.method public D0(Z)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->D0(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public D1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->J:Z

    .line 3
    return-object p0
.end method

.method public E0(IZ)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/media3/common/t4$c;->E0(IZ)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public E1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->W(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public F0(IIZ)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000,
            0x1000
        }
        names = {
            null,
            null,
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/media3/common/t4$c;->F0(IIZ)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public F1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->X(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public G0(Landroid/content/Context;Z)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p2}, Landroidx/media3/common/t4$c;->H0(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public G1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->Y(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public H0(Z)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->H0(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public H1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->Z(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public I1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->a0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public J(Landroidx/media3/common/r4;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->J(Landroidx/media3/common/r4;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public J1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->b0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public bridge synthetic K()Landroidx/media3/common/t4;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/trackselection/o$e$a;->a1()Landroidx/media3/exoplayer/trackselection/o$e;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public K1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->c0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public L(Landroidx/media3/common/q4;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->L(Landroidx/media3/common/q4;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public L1(II)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/media3/common/t4$c;->d0(II)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public M()Landroidx/media3/common/t4$c;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/t4$c;->M()Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public M1()Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/t4$c;->e0()Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public N(I)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->N(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public N1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->f0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public O()Landroidx/media3/common/t4$c;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/t4$c;->O()Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public O1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->g0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public P()Landroidx/media3/common/t4$c;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/t4$c;->P()Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public P1(II)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/media3/common/t4$c;->h0(II)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public Q1(Landroidx/media3/common/r4;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->i0(Landroidx/media3/common/r4;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public varargs R1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->j0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public S1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->k0(Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method protected T(Landroidx/media3/common/t4;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->T(Landroidx/media3/common/t4;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public varargs T1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->l0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public U(Landroidx/media3/common/t4$b;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->U(Landroidx/media3/common/t4$b;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public U1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->m0(Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public V(Ljava/util/Set;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->V(Ljava/util/Set;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public varargs V1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->n0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public W(Z)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->W(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public W1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->o0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public X(Z)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->X(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public varargs X1([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->p0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public Y(I)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->Y(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public Y1(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->q0(Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public Z(I)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->Z(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public Z0(Landroidx/media3/common/r4;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->J(Landroidx/media3/common/r4;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public Z1()Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/t4$c;->r0()Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public a0(I)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->a0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public a1()Landroidx/media3/exoplayer/trackselection/o$e;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/trackselection/o$e;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/trackselection/o$e;-><init>(Landroidx/media3/exoplayer/trackselection/o$e$a;Landroidx/media3/exoplayer/trackselection/o$a;)V

    .line 7
    return-object v0
.end method

.method public a2(Landroid/content/Context;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/t4$c;->r0()Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public b0(I)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->b0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public b1(Landroidx/media3/common/q4;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->L(Landroidx/media3/common/q4;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public varargs b2([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->t0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public c0(I)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->c0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public c1()Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/t4$c;->M()Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public c2(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->u0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public d0(II)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/media3/common/t4$c;->d0(II)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public d1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->N(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public varargs d2([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->v0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public e0()Landroidx/media3/common/t4$c;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/t4$c;->e0()Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public e1(ILandroidx/media3/exoplayer/source/f2;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {v0, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-interface {v0, p2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 24
    move-result p2

    .line 25
    if-eqz p2, :cond_1

    .line 27
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y:Landroid/util/SparseArray;

    .line 29
    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->remove(I)V

    .line 32
    :cond_1
    :goto_0
    return-object p0
.end method

.method public e2(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->w0(Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public f0(I)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->f0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public f1()Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-object p0

    .line 10
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y:Landroid/util/SparseArray;

    .line 12
    invoke-virtual {v0}, Landroid/util/SparseArray;->clear()V

    .line 15
    return-object p0
.end method

.method public varargs f2([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->x0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public g0(I)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->g0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public g1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y:Landroid/util/SparseArray;

    .line 20
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->remove(I)V

    .line 23
    :cond_1
    :goto_0
    return-object p0
.end method

.method public g2(Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->y0(Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public h0(II)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/media3/common/t4$c;->h0(II)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public h1()Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/t4$c;->O()Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public varargs h2([Ljava/lang/String;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->z0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public i0(Landroidx/media3/common/r4;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->i0(Landroidx/media3/common/r4;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public i1()Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/t4$c;->P()Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public i2(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->A0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public j0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->j0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public j2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->B0(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public k0(Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->k0(Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public k2(IZ)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Z:Landroid/util/SparseBooleanArray;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseBooleanArray;->get(I)Z

    .line 6
    move-result v0

    .line 7
    if-ne v0, p2, :cond_0

    .line 9
    return-object p0

    .line 10
    :cond_0
    if-eqz p2, :cond_1

    .line 12
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Z:Landroid/util/SparseBooleanArray;

    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-virtual {p2, p1, v0}, Landroid/util/SparseBooleanArray;->put(IZ)V

    .line 18
    return-object p0

    .line 19
    :cond_1
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Z:Landroid/util/SparseBooleanArray;

    .line 21
    invoke-virtual {p2, p1}, Landroid/util/SparseBooleanArray;->delete(I)V

    .line 24
    return-object p0
.end method

.method public l0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->l0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public l2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->C0(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public m0(Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->m0(Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method protected m1(Landroidx/media3/common/t4;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->T(Landroidx/media3/common/t4;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public m2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->D0(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public n0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->n0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public n1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Q:Z

    .line 3
    return-object p0
.end method

.method public n2(ILandroidx/media3/exoplayer/source/f2;Landroidx/media3/exoplayer/trackselection/o$g;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 2
    .param p3    # Landroidx/media3/exoplayer/trackselection/o$g;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y:Landroid/util/SparseArray;

    .line 3
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 9
    if-nez v0, :cond_0

    .line 11
    new-instance v0, Ljava/util/HashMap;

    .line 13
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 16
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->Y:Landroid/util/SparseArray;

    .line 18
    invoke-virtual {v1, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 21
    :cond_0
    invoke-interface {v0, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 27
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    invoke-static {p1, p3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 37
    return-object p0

    .line 38
    :cond_1
    invoke-interface {v0, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    return-object p0
.end method

.method public o0(I)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->o0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public o1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->R:Z

    .line 3
    return-object p0
.end method

.method public p0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->p0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public p1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->O:Z

    .line 3
    return-object p0
.end method

.method public p2(IZ)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/media3/common/t4$c;->E0(IZ)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public q0(Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->q0(Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public q1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->P:Z

    .line 3
    return-object p0
.end method

.method public q2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->V:Z

    .line 3
    return-object p0
.end method

.method public r0()Landroidx/media3/common/t4$c;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/t4$c;->r0()Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public r1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->S:Z

    .line 3
    return-object p0
.end method

.method public r2(IIZ)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/media3/common/t4$c;->F0(IIZ)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public s0(Landroid/content/Context;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0}, Landroidx/media3/common/t4$c;->r0()Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public s1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->X:Z

    .line 3
    return-object p0
.end method

.method public s2(Landroid/content/Context;Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p2}, Landroidx/media3/common/t4$c;->H0(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public t0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->t0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public t1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->W:Z

    .line 3
    return-object p0
.end method

.method public t2(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->H0(Z)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public u0(I)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->u0(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public u1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->M:Z

    .line 3
    return-object p0
.end method

.method public v0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->v0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public v1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->K:Z

    .line 3
    return-object p0
.end method

.method public w0(Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->w0(Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public w1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->L:Z

    .line 3
    return-object p0
.end method

.method public x0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->x0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public x1(Landroidx/media3/common/t4$b;)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->U(Landroidx/media3/common/t4$b;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public y0(Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->y0(Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public y1(Z)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/media3/exoplayer/trackselection/o$e$a;->T:Z

    .line 3
    return-object p0
.end method

.method public z0([Ljava/lang/String;)Landroidx/media3/common/t4$c;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->z0([Ljava/lang/String;)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method

.method public z1(I)Landroidx/media3/exoplayer/trackselection/o$e$a;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/media3/common/t4$c;->Y(I)Landroidx/media3/common/t4$c;

    .line 4
    return-object p0
.end method
