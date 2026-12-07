.class public final Landroidx/media3/common/util/y0;
.super Ljava/lang/Object;
.source "StuckPlayerDetector.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/common/util/y0$b;,
        Landroidx/media3/common/util/y0$c;,
        Landroidx/media3/common/util/y0$d;,
        Landroidx/media3/common/util/y0$e;,
        Landroidx/media3/common/util/y0$f;
    }
.end annotation


# static fields
.field private static final k:I = 0x1

.field private static final l:I = 0x2

.field private static final m:I = 0x3

.field private static final n:I = 0x4


# instance fields
.field private final a:Landroidx/media3/common/m1;

.field private final b:Landroidx/media3/common/m1$g;

.field private final c:Landroidx/media3/common/util/y0$b;

.field private final d:Landroidx/media3/common/util/k;

.field private final e:Landroidx/media3/common/o4$b;

.field private final f:Landroidx/media3/common/util/x;

.field private final g:Landroidx/media3/common/util/y0$c;

.field private final h:Landroidx/media3/common/util/y0$d;

.field private final i:Landroidx/media3/common/util/y0$e;

.field private final j:Landroidx/media3/common/util/y0$f;


# direct methods
.method public constructor <init>(Landroidx/media3/common/m1;Landroidx/media3/common/util/y0$b;Landroidx/media3/common/util/k;IIII)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/util/y0;->a:Landroidx/media3/common/m1;

    .line 6
    iput-object p2, p0, Landroidx/media3/common/util/y0;->c:Landroidx/media3/common/util/y0$b;

    .line 8
    iput-object p3, p0, Landroidx/media3/common/util/y0;->d:Landroidx/media3/common/util/k;

    .line 10
    new-instance p2, Landroidx/media3/common/o4$b;

    .line 12
    invoke-direct {p2}, Landroidx/media3/common/o4$b;-><init>()V

    .line 15
    iput-object p2, p0, Landroidx/media3/common/util/y0;->e:Landroidx/media3/common/o4$b;

    .line 17
    invoke-interface {p1}, Landroidx/media3/common/m1;->O1()Landroid/os/Looper;

    .line 20
    move-result-object p2

    .line 21
    new-instance v0, Landroidx/media3/common/util/x0;

    .line 23
    invoke-direct {v0, p0}, Landroidx/media3/common/util/x0;-><init>(Landroidx/media3/common/util/y0;)V

    .line 26
    invoke-interface {p3, p2, v0}, Landroidx/media3/common/util/k;->c(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroidx/media3/common/util/x;

    .line 29
    move-result-object p2

    .line 30
    iput-object p2, p0, Landroidx/media3/common/util/y0;->f:Landroidx/media3/common/util/x;

    .line 32
    new-instance p2, Landroidx/media3/common/util/y0$c;

    .line 34
    invoke-direct {p2, p0, p4}, Landroidx/media3/common/util/y0$c;-><init>(Landroidx/media3/common/util/y0;I)V

    .line 37
    iput-object p2, p0, Landroidx/media3/common/util/y0;->g:Landroidx/media3/common/util/y0$c;

    .line 39
    new-instance p2, Landroidx/media3/common/util/y0$d;

    .line 41
    invoke-direct {p2, p0, p5}, Landroidx/media3/common/util/y0$d;-><init>(Landroidx/media3/common/util/y0;I)V

    .line 44
    iput-object p2, p0, Landroidx/media3/common/util/y0;->h:Landroidx/media3/common/util/y0$d;

    .line 46
    new-instance p2, Landroidx/media3/common/util/y0$e;

    .line 48
    invoke-direct {p2, p0, p6}, Landroidx/media3/common/util/y0$e;-><init>(Landroidx/media3/common/util/y0;I)V

    .line 51
    iput-object p2, p0, Landroidx/media3/common/util/y0;->i:Landroidx/media3/common/util/y0$e;

    .line 53
    new-instance p2, Landroidx/media3/common/util/y0$f;

    .line 55
    invoke-direct {p2, p0, p7}, Landroidx/media3/common/util/y0$f;-><init>(Landroidx/media3/common/util/y0;I)V

    .line 58
    iput-object p2, p0, Landroidx/media3/common/util/y0;->j:Landroidx/media3/common/util/y0$f;

    .line 60
    new-instance p2, Landroidx/media3/common/util/y0$a;

    .line 62
    invoke-direct {p2, p0}, Landroidx/media3/common/util/y0$a;-><init>(Landroidx/media3/common/util/y0;)V

    .line 65
    iput-object p2, p0, Landroidx/media3/common/util/y0;->b:Landroidx/media3/common/m1$g;

    .line 67
    invoke-interface {p1, p2}, Landroidx/media3/common/m1;->L1(Landroidx/media3/common/m1$g;)V

    .line 70
    return-void
.end method

.method public static synthetic a(Landroidx/media3/common/util/y0;Landroid/os/Message;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/util/y0;->h(Landroid/os/Message;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method static synthetic b(Landroidx/media3/common/util/y0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/common/util/y0;->i()V

    .line 4
    return-void
.end method

.method static synthetic c(Landroidx/media3/common/util/y0;)Landroidx/media3/common/m1;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/util/y0;->a:Landroidx/media3/common/m1;

    .line 3
    return-object p0
.end method

.method static synthetic d(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/x;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/util/y0;->f:Landroidx/media3/common/util/x;

    .line 3
    return-object p0
.end method

.method static synthetic e(Landroidx/media3/common/util/y0;)Landroidx/media3/common/o4$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/util/y0;->e:Landroidx/media3/common/o4$b;

    .line 3
    return-object p0
.end method

.method static synthetic f(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/k;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/util/y0;->d:Landroidx/media3/common/util/k;

    .line 3
    return-object p0
.end method

.method static synthetic g(Landroidx/media3/common/util/y0;)Landroidx/media3/common/util/y0$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/common/util/y0;->c:Landroidx/media3/common/util/y0$b;

    .line 3
    return-object p0
.end method

.method private h(Landroid/os/Message;)Z
    .locals 2

    .prologue
    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_3

    .line 6
    const/4 v1, 0x2

    .line 7
    if-eq p1, v1, :cond_2

    .line 9
    const/4 v1, 0x3

    .line 10
    if-eq p1, v1, :cond_1

    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq p1, v1, :cond_0

    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_0
    iget-object p1, p0, Landroidx/media3/common/util/y0;->j:Landroidx/media3/common/util/y0$f;

    .line 19
    invoke-virtual {p1}, Landroidx/media3/common/util/y0$f;->a()V

    .line 22
    return v0

    .line 23
    :cond_1
    iget-object p1, p0, Landroidx/media3/common/util/y0;->i:Landroidx/media3/common/util/y0$e;

    .line 25
    invoke-virtual {p1}, Landroidx/media3/common/util/y0$e;->a()V

    .line 28
    return v0

    .line 29
    :cond_2
    iget-object p1, p0, Landroidx/media3/common/util/y0;->h:Landroidx/media3/common/util/y0$d;

    .line 31
    invoke-virtual {p1}, Landroidx/media3/common/util/y0$d;->a()V

    .line 34
    return v0

    .line 35
    :cond_3
    iget-object p1, p0, Landroidx/media3/common/util/y0;->g:Landroidx/media3/common/util/y0$c;

    .line 37
    invoke-virtual {p1}, Landroidx/media3/common/util/y0$c;->a()V

    .line 40
    return v0
.end method

.method private i()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/y0;->g:Landroidx/media3/common/util/y0$c;

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/y0$c;->a()V

    .line 6
    iget-object v0, p0, Landroidx/media3/common/util/y0;->h:Landroidx/media3/common/util/y0$d;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/common/util/y0$d;->a()V

    .line 11
    iget-object v0, p0, Landroidx/media3/common/util/y0;->i:Landroidx/media3/common/util/y0$e;

    .line 13
    invoke-virtual {v0}, Landroidx/media3/common/util/y0$e;->a()V

    .line 16
    iget-object v0, p0, Landroidx/media3/common/util/y0;->j:Landroidx/media3/common/util/y0$f;

    .line 18
    invoke-virtual {v0}, Landroidx/media3/common/util/y0$f;->a()V

    .line 21
    return-void
.end method


# virtual methods
.method public j()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/y0;->f:Landroidx/media3/common/util/x;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Landroidx/media3/common/util/x;->f(Ljava/lang/Object;)V

    .line 7
    iget-object v0, p0, Landroidx/media3/common/util/y0;->a:Landroidx/media3/common/m1;

    .line 9
    iget-object v1, p0, Landroidx/media3/common/util/y0;->b:Landroidx/media3/common/m1$g;

    .line 11
    invoke-interface {v0, v1}, Landroidx/media3/common/m1;->H1(Landroidx/media3/common/m1$g;)V

    .line 14
    return-void
.end method
