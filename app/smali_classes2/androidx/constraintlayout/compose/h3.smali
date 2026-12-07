.class public final Landroidx/constraintlayout/compose/h3;
.super Ljava/lang/Object;
.source "TransitionScope.kt"


# annotations
.annotation runtime Landroidx/compose/foundation/layout/f7;
.end annotation

.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation build Landroidx/constraintlayout/compose/s0;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/TransitionScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,969:1\n1#2:970\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0019\u0008\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\tJ\u000f\u0010\u000c\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\tJ:\u0010\u0014\u001a\u00020\u00072\u0012\u0010\u000f\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u000e0\r\"\u00020\u000e2\u0017\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070\u0010\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J:\u0010\u0018\u001a\u00020\u00072\u0012\u0010\u000f\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u000e0\r\"\u00020\u000e2\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00070\u0010\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0004\u0008\u0018\u0010\u0015J:\u0010\u001b\u001a\u00020\u00072\u0012\u0010\u000f\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u000e0\r\"\u00020\u000e2\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\u0010\u00a2\u0006\u0002\u0008\u0012\u00a2\u0006\u0004\u0008\u001b\u0010\u0015J\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0000\u00a2\u0006\u0004\u0008 \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\"R\u0014\u0010$\u001a\u00020\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010#R\u0014\u0010%\u001a\u00020\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010#R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\'\u0010(R\u0014\u0010+\u001a\u00020&8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008*\u0010(R\u0014\u0010,\u001a\u00020&8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010(R\u0014\u0010.\u001a\u00020\u001f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010#R\"\u00104\u001a\u00020/8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0014\u00100\u001a\u0004\u0008*\u00101\"\u0004\u00082\u00103R$\u0010:\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001b\u00106\u001a\u0004\u0008-\u00107\"\u0004\u00088\u00109R\"\u0010@\u001a\u00020;8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010<\u001a\u0004\u0008\'\u0010=\"\u0004\u0008>\u0010?\u00a8\u0006A"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/h3;",
        "",
        "",
        "from",
        "to",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "",
        "a",
        "()V",
        "c",
        "b",
        "l",
        "",
        "Landroidx/constraintlayout/compose/q;",
        "targets",
        "Lkotlin/Function1;",
        "Landroidx/constraintlayout/compose/h1;",
        "Lkotlin/ExtensionFunctionType;",
        "keyAttributesContent",
        "i",
        "([Landroidx/constraintlayout/compose/q;Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/constraintlayout/compose/l1;",
        "keyPositionsContent",
        "k",
        "Landroidx/constraintlayout/compose/j1;",
        "keyCyclesContent",
        "j",
        "id",
        "d",
        "(Ljava/lang/Object;)Landroidx/constraintlayout/compose/q;",
        "Landroidx/constraintlayout/core/parser/h;",
        "g",
        "()Landroidx/constraintlayout/core/parser/h;",
        "Ljava/lang/String;",
        "Landroidx/constraintlayout/core/parser/h;",
        "containerObject",
        "keyFramesObject",
        "Landroidx/constraintlayout/core/parser/a;",
        "e",
        "Landroidx/constraintlayout/core/parser/a;",
        "keyAttributesArray",
        "f",
        "keyPositionsArray",
        "keyCyclesArray",
        "h",
        "onSwipeObject",
        "Landroidx/constraintlayout/compose/c;",
        "Landroidx/constraintlayout/compose/c;",
        "()Landroidx/constraintlayout/compose/c;",
        "n",
        "(Landroidx/constraintlayout/compose/c;)V",
        "motionArc",
        "Landroidx/constraintlayout/compose/o2;",
        "Landroidx/constraintlayout/compose/o2;",
        "()Landroidx/constraintlayout/compose/o2;",
        "o",
        "(Landroidx/constraintlayout/compose/o2;)V",
        "onSwipe",
        "",
        "F",
        "()F",
        "m",
        "(F)V",
        "maxStaggerDelay",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransitionScope.kt\nandroidx/constraintlayout/compose/TransitionScope\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,969:1\n1#2:970\n*E\n"
    }
.end annotation


# static fields
.field public static final l:I = 0x8


# instance fields
.field private final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/constraintlayout/core/parser/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/constraintlayout/core/parser/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/constraintlayout/core/parser/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/constraintlayout/core/parser/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/constraintlayout/core/parser/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/constraintlayout/core/parser/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Landroidx/constraintlayout/compose/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private j:Landroidx/constraintlayout/compose/o2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:F
    .annotation build Landroidx/annotation/x;
        from = -1.0
        fromInclusive = false
        to = 1.0
        toInclusive = false
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/compose/h3;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Landroidx/constraintlayout/compose/h3;->b:Ljava/lang/String;

    .line 8
    new-instance p1, Landroidx/constraintlayout/core/parser/h;

    .line 10
    const/4 p2, 0x0

    .line 11
    new-array v0, p2, [C

    .line 13
    invoke-direct {p1, v0}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 16
    iput-object p1, p0, Landroidx/constraintlayout/compose/h3;->c:Landroidx/constraintlayout/core/parser/h;

    .line 18
    new-instance p1, Landroidx/constraintlayout/core/parser/h;

    .line 20
    new-array v0, p2, [C

    .line 22
    invoke-direct {p1, v0}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 25
    iput-object p1, p0, Landroidx/constraintlayout/compose/h3;->d:Landroidx/constraintlayout/core/parser/h;

    .line 27
    new-instance p1, Landroidx/constraintlayout/core/parser/a;

    .line 29
    new-array v0, p2, [C

    .line 31
    invoke-direct {p1, v0}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 34
    iput-object p1, p0, Landroidx/constraintlayout/compose/h3;->e:Landroidx/constraintlayout/core/parser/a;

    .line 36
    new-instance p1, Landroidx/constraintlayout/core/parser/a;

    .line 38
    new-array v0, p2, [C

    .line 40
    invoke-direct {p1, v0}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 43
    iput-object p1, p0, Landroidx/constraintlayout/compose/h3;->f:Landroidx/constraintlayout/core/parser/a;

    .line 45
    new-instance p1, Landroidx/constraintlayout/core/parser/a;

    .line 47
    new-array v0, p2, [C

    .line 49
    invoke-direct {p1, v0}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 52
    iput-object p1, p0, Landroidx/constraintlayout/compose/h3;->g:Landroidx/constraintlayout/core/parser/a;

    .line 54
    new-instance p1, Landroidx/constraintlayout/core/parser/h;

    .line 56
    new-array p2, p2, [C

    .line 58
    invoke-direct {p1, p2}, Landroidx/constraintlayout/core/parser/c;-><init>([C)V

    .line 61
    iput-object p1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 63
    sget-object p1, Landroidx/constraintlayout/compose/c;->b:Landroidx/constraintlayout/compose/c$a;

    .line 65
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    invoke-static {}, Landroidx/constraintlayout/compose/c;->d()Landroidx/constraintlayout/compose/c;

    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Landroidx/constraintlayout/compose/h3;->i:Landroidx/constraintlayout/compose/c;

    .line 74
    return-void
.end method

.method private final a()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->c:Landroidx/constraintlayout/core/parser/h;

    .line 3
    const-string v1, "KeyFrames"

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/compose/h3;->d:Landroidx/constraintlayout/core/parser/h;

    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 10
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->d:Landroidx/constraintlayout/core/parser/h;

    .line 12
    const-string v1, "KeyAttributes"

    .line 14
    iget-object v2, p0, Landroidx/constraintlayout/compose/h3;->e:Landroidx/constraintlayout/core/parser/a;

    .line 16
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 19
    return-void
.end method

.method private final b()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->c:Landroidx/constraintlayout/core/parser/h;

    .line 3
    const-string v1, "KeyFrames"

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/compose/h3;->d:Landroidx/constraintlayout/core/parser/h;

    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 10
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->d:Landroidx/constraintlayout/core/parser/h;

    .line 12
    const-string v1, "KeyCycles"

    .line 14
    iget-object v2, p0, Landroidx/constraintlayout/compose/h3;->g:Landroidx/constraintlayout/core/parser/a;

    .line 16
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 19
    return-void
.end method

.method private final c()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->c:Landroidx/constraintlayout/core/parser/h;

    .line 3
    const-string v1, "KeyFrames"

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/compose/h3;->d:Landroidx/constraintlayout/core/parser/h;

    .line 7
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 10
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->d:Landroidx/constraintlayout/core/parser/h;

    .line 12
    const-string v1, "KeyPositions"

    .line 14
    iget-object v2, p0, Landroidx/constraintlayout/compose/h3;->f:Landroidx/constraintlayout/core/parser/a;

    .line 16
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 19
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;)Landroidx/constraintlayout/compose/q;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/q;

    .line 3
    invoke-direct {v0, p1}, Landroidx/constraintlayout/compose/q;-><init>(Ljava/lang/Object;)V

    .line 6
    return-object v0
.end method

.method public final e()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/constraintlayout/compose/h3;->k:F

    .line 3
    return v0
.end method

.method public final f()Landroidx/constraintlayout/compose/c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->i:Landroidx/constraintlayout/compose/c;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/constraintlayout/core/parser/h;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->c:Landroidx/constraintlayout/core/parser/h;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->i:Landroidx/constraintlayout/compose/c;

    .line 5
    invoke-virtual {v1}, Landroidx/constraintlayout/compose/c;->g()Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "pathMotionArc"

    .line 11
    invoke-virtual {v0, v2, v1}, Landroidx/constraintlayout/core/parser/c;->z0(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->c:Landroidx/constraintlayout/core/parser/h;

    .line 16
    const-string v1, "from"

    .line 18
    iget-object v2, p0, Landroidx/constraintlayout/compose/h3;->a:Ljava/lang/String;

    .line 20
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/parser/c;->z0(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->c:Landroidx/constraintlayout/core/parser/h;

    .line 25
    const-string v1, "to"

    .line 27
    iget-object v2, p0, Landroidx/constraintlayout/compose/h3;->b:Ljava/lang/String;

    .line 29
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/parser/c;->z0(Ljava/lang/String;Ljava/lang/String;)V

    .line 32
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->c:Landroidx/constraintlayout/core/parser/h;

    .line 34
    const-string v1, "staggered"

    .line 36
    iget v2, p0, Landroidx/constraintlayout/compose/h3;->k:F

    .line 38
    invoke-virtual {v0, v1, v2}, Landroidx/constraintlayout/core/parser/c;->y0(Ljava/lang/String;F)V

    .line 41
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->j:Landroidx/constraintlayout/compose/o2;

    .line 43
    if-eqz v0, :cond_2

    .line 45
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->c:Landroidx/constraintlayout/core/parser/h;

    .line 47
    const-string v2, "onSwipe"

    .line 49
    iget-object v3, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 51
    invoke-virtual {v1, v2, v3}, Landroidx/constraintlayout/core/parser/c;->x0(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 54
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 56
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->b()Landroidx/constraintlayout/compose/y2;

    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/y2;->i()Ljava/lang/String;

    .line 63
    move-result-object v2

    .line 64
    const-string v3, "direction"

    .line 66
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/core/parser/c;->z0(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 71
    const-string v2, "scale"

    .line 73
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->d()F

    .line 76
    move-result v3

    .line 77
    invoke-virtual {v1, v2, v3}, Landroidx/constraintlayout/core/parser/c;->y0(Ljava/lang/String;F)V

    .line 80
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->c()Landroidx/constraintlayout/compose/q;

    .line 83
    move-result-object v1

    .line 84
    if-eqz v1, :cond_0

    .line 86
    invoke-virtual {v1}, Landroidx/constraintlayout/compose/q;->c()Ljava/lang/Object;

    .line 89
    move-result-object v1

    .line 90
    if-eqz v1, :cond_0

    .line 92
    iget-object v2, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 94
    const-string v3, "around"

    .line 96
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 99
    move-result-object v1

    .line 100
    invoke-virtual {v2, v3, v1}, Landroidx/constraintlayout/core/parser/c;->z0(Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    :cond_0
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->f()Landroidx/constraintlayout/compose/q;

    .line 106
    move-result-object v1

    .line 107
    if-eqz v1, :cond_1

    .line 109
    invoke-virtual {v1}, Landroidx/constraintlayout/compose/q;->c()Ljava/lang/Object;

    .line 112
    move-result-object v1

    .line 113
    if-eqz v1, :cond_1

    .line 115
    iget-object v2, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 117
    const-string v3, "limitBounds"

    .line 119
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v2, v3, v1}, Landroidx/constraintlayout/core/parser/c;->z0(Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    :cond_1
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 128
    const-string v2, "threshold"

    .line 130
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->e()F

    .line 133
    move-result v3

    .line 134
    invoke-virtual {v1, v2, v3}, Landroidx/constraintlayout/core/parser/c;->y0(Ljava/lang/String;F)V

    .line 137
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 139
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->a()Landroidx/constraintlayout/compose/q;

    .line 142
    move-result-object v2

    .line 143
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/q;->c()Ljava/lang/Object;

    .line 146
    move-result-object v2

    .line 147
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 150
    move-result-object v2

    .line 151
    const-string v3, "anchor"

    .line 153
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/core/parser/c;->z0(Ljava/lang/String;Ljava/lang/String;)V

    .line 156
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 158
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->i()Landroidx/constraintlayout/compose/a3;

    .line 161
    move-result-object v2

    .line 162
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/a3;->h()Ljava/lang/String;

    .line 165
    move-result-object v2

    .line 166
    const-string v3, "side"

    .line 168
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/core/parser/c;->z0(Ljava/lang/String;Ljava/lang/String;)V

    .line 171
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 173
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->h()Landroidx/constraintlayout/compose/b3;

    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/b3;->h()Ljava/lang/String;

    .line 180
    move-result-object v2

    .line 181
    const-string v3, "touchUp"

    .line 183
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/core/parser/c;->z0(Ljava/lang/String;Ljava/lang/String;)V

    .line 186
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 188
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->g()Landroidx/constraintlayout/compose/z2;

    .line 191
    move-result-object v2

    .line 192
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/z2;->e()Ljava/lang/String;

    .line 195
    move-result-object v2

    .line 196
    const-string v3, "mode"

    .line 198
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/core/parser/c;->z0(Ljava/lang/String;Ljava/lang/String;)V

    .line 201
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 203
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->g()Landroidx/constraintlayout/compose/z2;

    .line 206
    move-result-object v2

    .line 207
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/z2;->d()F

    .line 210
    move-result v2

    .line 211
    const-string v3, "maxVelocity"

    .line 213
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/core/parser/c;->y0(Ljava/lang/String;F)V

    .line 216
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 218
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->g()Landroidx/constraintlayout/compose/z2;

    .line 221
    move-result-object v2

    .line 222
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/z2;->c()F

    .line 225
    move-result v2

    .line 226
    const-string v3, "maxAccel"

    .line 228
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/core/parser/c;->y0(Ljava/lang/String;F)V

    .line 231
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 233
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->g()Landroidx/constraintlayout/compose/z2;

    .line 236
    move-result-object v2

    .line 237
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/z2;->h()F

    .line 240
    move-result v2

    .line 241
    const-string v3, "springMass"

    .line 243
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/core/parser/c;->y0(Ljava/lang/String;F)V

    .line 246
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 248
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->g()Landroidx/constraintlayout/compose/z2;

    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/z2;->i()F

    .line 255
    move-result v2

    .line 256
    const-string v3, "springStiffness"

    .line 258
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/core/parser/c;->y0(Ljava/lang/String;F)V

    .line 261
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 263
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->g()Landroidx/constraintlayout/compose/z2;

    .line 266
    move-result-object v2

    .line 267
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/z2;->g()F

    .line 270
    move-result v2

    .line 271
    const-string v3, "springDamping"

    .line 273
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/core/parser/c;->y0(Ljava/lang/String;F)V

    .line 276
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 278
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->g()Landroidx/constraintlayout/compose/z2;

    .line 281
    move-result-object v2

    .line 282
    invoke-virtual {v2}, Landroidx/constraintlayout/compose/z2;->j()F

    .line 285
    move-result v2

    .line 286
    const-string v3, "stopThreshold"

    .line 288
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/core/parser/c;->y0(Ljava/lang/String;F)V

    .line 291
    iget-object v1, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 293
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/o2;->g()Landroidx/constraintlayout/compose/z2;

    .line 296
    move-result-object v0

    .line 297
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/z2;->f()Landroidx/constraintlayout/compose/v2;

    .line 300
    move-result-object v0

    .line 301
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/v2;->e()Ljava/lang/String;

    .line 304
    move-result-object v0

    .line 305
    const-string v2, "springBoundary"

    .line 307
    invoke-virtual {v1, v2, v0}, Landroidx/constraintlayout/core/parser/c;->z0(Ljava/lang/String;Ljava/lang/String;)V

    .line 310
    :cond_2
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->c:Landroidx/constraintlayout/core/parser/h;

    .line 312
    return-object v0
.end method

.method public final h()Landroidx/constraintlayout/compose/o2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->j:Landroidx/constraintlayout/compose/o2;

    .line 3
    return-object v0
.end method

.method public final i([Landroidx/constraintlayout/compose/q;Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p1    # [Landroidx/constraintlayout/compose/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Landroidx/constraintlayout/compose/q;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/constraintlayout/compose/h1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/h1;

    .line 3
    array-length v1, p1

    .line 4
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 7
    move-result-object p1

    .line 8
    check-cast p1, [Landroidx/constraintlayout/compose/q;

    .line 10
    invoke-direct {v0, p1}, Landroidx/constraintlayout/compose/h1;-><init>([Landroidx/constraintlayout/compose/q;)V

    .line 13
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    invoke-direct {p0}, Landroidx/constraintlayout/compose/h3;->a()V

    .line 19
    iget-object p1, p0, Landroidx/constraintlayout/compose/h3;->e:Landroidx/constraintlayout/core/parser/a;

    .line 21
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/g;->e()Landroidx/constraintlayout/core/parser/h;

    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 28
    return-void
.end method

.method public final j([Landroidx/constraintlayout/compose/q;Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p1    # [Landroidx/constraintlayout/compose/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Landroidx/constraintlayout/compose/q;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/constraintlayout/compose/j1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/j1;

    .line 3
    array-length v1, p1

    .line 4
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 7
    move-result-object p1

    .line 8
    check-cast p1, [Landroidx/constraintlayout/compose/q;

    .line 10
    invoke-direct {v0, p1}, Landroidx/constraintlayout/compose/j1;-><init>([Landroidx/constraintlayout/compose/q;)V

    .line 13
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    invoke-direct {p0}, Landroidx/constraintlayout/compose/h3;->b()V

    .line 19
    iget-object p1, p0, Landroidx/constraintlayout/compose/h3;->g:Landroidx/constraintlayout/core/parser/a;

    .line 21
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/g;->e()Landroidx/constraintlayout/core/parser/h;

    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 28
    return-void
.end method

.method public final k([Landroidx/constraintlayout/compose/q;Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p1    # [Landroidx/constraintlayout/compose/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Landroidx/constraintlayout/compose/q;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/constraintlayout/compose/l1;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/compose/l1;

    .line 3
    array-length v1, p1

    .line 4
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 7
    move-result-object p1

    .line 8
    check-cast p1, [Landroidx/constraintlayout/compose/q;

    .line 10
    invoke-direct {v0, p1}, Landroidx/constraintlayout/compose/l1;-><init>([Landroidx/constraintlayout/compose/q;)V

    .line 13
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    invoke-direct {p0}, Landroidx/constraintlayout/compose/h3;->c()V

    .line 19
    iget-object p1, p0, Landroidx/constraintlayout/compose/h3;->f:Landroidx/constraintlayout/core/parser/a;

    .line 21
    invoke-virtual {v0}, Landroidx/constraintlayout/compose/g;->e()Landroidx/constraintlayout/core/parser/h;

    .line 24
    move-result-object p2

    .line 25
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/core/parser/c;->Q(Landroidx/constraintlayout/core/parser/e;)V

    .line 28
    return-void
.end method

.method public final l()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->c:Landroidx/constraintlayout/core/parser/h;

    .line 3
    invoke-virtual {v0}, Landroidx/constraintlayout/core/parser/c;->clear()V

    .line 6
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->d:Landroidx/constraintlayout/core/parser/h;

    .line 8
    invoke-virtual {v0}, Landroidx/constraintlayout/core/parser/c;->clear()V

    .line 11
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->e:Landroidx/constraintlayout/core/parser/a;

    .line 13
    invoke-virtual {v0}, Landroidx/constraintlayout/core/parser/c;->clear()V

    .line 16
    iget-object v0, p0, Landroidx/constraintlayout/compose/h3;->h:Landroidx/constraintlayout/core/parser/h;

    .line 18
    invoke-virtual {v0}, Landroidx/constraintlayout/core/parser/c;->clear()V

    .line 21
    return-void
.end method

.method public final m(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/constraintlayout/compose/h3;->k:F

    .line 3
    return-void
.end method

.method public final n(Landroidx/constraintlayout/compose/c;)V
    .locals 0
    .param p1    # Landroidx/constraintlayout/compose/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/h3;->i:Landroidx/constraintlayout/compose/c;

    .line 3
    return-void
.end method

.method public final o(Landroidx/constraintlayout/compose/o2;)V
    .locals 0
    .param p1    # Landroidx/constraintlayout/compose/o2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/h3;->j:Landroidx/constraintlayout/compose/o2;

    .line 3
    return-void
.end method
