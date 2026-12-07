.class public final Landroidx/compose/animation/t;
.super Ljava/lang/Object;
.source "BoundsAnimation.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBoundsAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoundsAnimation.kt\nandroidx/compose/animation/BoundsAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,117:1\n85#2:118\n117#2,2:119\n85#2:121\n117#2,2:122\n85#2:124\n117#2,2:125\n*S KotlinDebug\n*F\n+ 1 BoundsAnimation.kt\nandroidx/compose/animation/BoundsAnimation\n*L\n40#1:118\n40#1:119,2\n55#1:121\n55#1:122,2\n70#1:124\n70#1:125,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u001d\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0001\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007R\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J3\u0010\u0013\u001a\u00020\u00122\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007R\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J)\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00082\u0006\u0010\u0016\u001a\u00020\u00082\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001cR\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R\u001d\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010\"\u001a\u0004\u0008#\u0010$RW\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007R\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u001c\u0010%\u001a\u0018\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u0007R\u0008\u0012\u0004\u0012\u00020\u00050\u00048F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008&\u0010\'\u001a\u0004\u0008!\u0010(\"\u0004\u0008)\u0010*R+\u0010\u000c\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008+\u0010\'\u001a\u0004\u0008,\u0010-\"\u0004\u0008.\u0010/R(\u00105\u001a\u0008\u0012\u0004\u0012\u00020\u0008008\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008,\u00101\u001a\u0004\u0008&\u00102\"\u0004\u00083\u00104R;\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u0001062\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u0001068F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008#\u0010\'\u001a\u0004\u0008+\u00107\"\u0004\u00088\u00109R\u0011\u0010=\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\u0008;\u0010<R\u0013\u0010@\u001a\u0004\u0018\u00010\u00088F\u00a2\u0006\u0006\u001a\u0004\u0008>\u0010?R\u0011\u0010B\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\u0008A\u0010<\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/animation/t;",
        "",
        "Landroidx/compose/animation/b2;",
        "transitionScope",
        "Landroidx/compose/animation/core/n3;",
        "",
        "transition",
        "Landroidx/compose/animation/core/n3$a;",
        "Lo0/j;",
        "Landroidx/compose/animation/core/u;",
        "animation",
        "Landroidx/compose/animation/y;",
        "boundsTransform",
        "Lkotlin/Function0;",
        "Lo0/g;",
        "momentumOffset",
        "<init>",
        "(Landroidx/compose/animation/b2;Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/y;Lkotlin/jvm/functions/Function0;)V",
        "",
        "q",
        "(Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/y;)V",
        "currentBounds",
        "targetBounds",
        "forcedBoundsTransform",
        "a",
        "(Lo0/j;Lo0/j;Landroidx/compose/animation/y;)V",
        "Landroidx/compose/animation/b2;",
        "j",
        "()Landroidx/compose/animation/b2;",
        "b",
        "Landroidx/compose/animation/core/n3;",
        "i",
        "()Landroidx/compose/animation/core/n3;",
        "c",
        "Lkotlin/jvm/functions/Function0;",
        "g",
        "()Lkotlin/jvm/functions/Function0;",
        "<set-?>",
        "d",
        "Landroidx/compose/runtime/e5;",
        "()Landroidx/compose/animation/core/n3$a;",
        "m",
        "(Landroidx/compose/animation/core/n3$a;)V",
        "e",
        "f",
        "()Landroidx/compose/animation/y;",
        "p",
        "(Landroidx/compose/animation/y;)V",
        "Landroidx/compose/animation/core/z0;",
        "Landroidx/compose/animation/core/z0;",
        "()Landroidx/compose/animation/core/z0;",
        "n",
        "(Landroidx/compose/animation/core/z0;)V",
        "animationSpec",
        "Landroidx/compose/runtime/d9;",
        "()Landroidx/compose/runtime/d9;",
        "o",
        "(Landroidx/compose/runtime/d9;)V",
        "animationState",
        "l",
        "()Z",
        "isRunning",
        "k",
        "()Lo0/j;",
        "value",
        "h",
        "target"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBoundsAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoundsAnimation.kt\nandroidx/compose/animation/BoundsAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,117:1\n85#2:118\n117#2,2:119\n85#2:121\n117#2,2:122\n85#2:124\n117#2,2:125\n*S KotlinDebug\n*F\n+ 1 BoundsAnimation.kt\nandroidx/compose/animation/BoundsAnimation\n*L\n40#1:118\n40#1:119,2\n55#1:121\n55#1:122,2\n70#1:124\n70#1:125,2\n*E\n"
    }
.end annotation


# static fields
.field public static final h:I = 0x8


# instance fields
.field private final a:Landroidx/compose/animation/b2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/animation/core/n3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n3<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Lo0/j;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/animation/b2;Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/y;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/b2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/core/n3$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/b2;",
            "Landroidx/compose/animation/core/n3<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/animation/core/n3<",
            "Ljava/lang/Boolean;",
            ">.a<",
            "Lo0/j;",
            "Landroidx/compose/animation/core/u;",
            ">;",
            "Landroidx/compose/animation/y;",
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/t;->a:Landroidx/compose/animation/b2;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/t;->b:Landroidx/compose/animation/core/n3;

    .line 8
    iput-object p5, p0, Landroidx/compose/animation/t;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 p2, 0x2

    .line 12
    invoke-static {p3, p1, p2, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 15
    move-result-object p3

    .line 16
    iput-object p3, p0, Landroidx/compose/animation/t;->d:Landroidx/compose/runtime/e5;

    .line 18
    invoke-static {p4, p1, p2, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 21
    move-result-object p3

    .line 22
    iput-object p3, p0, Landroidx/compose/animation/t;->e:Landroidx/compose/runtime/e5;

    .line 24
    invoke-static {}, Landroidx/compose/animation/v;->a()Landroidx/compose/animation/core/s2;

    .line 27
    move-result-object p3

    .line 28
    iput-object p3, p0, Landroidx/compose/animation/t;->f:Landroidx/compose/animation/core/z0;

    .line 30
    invoke-static {p1, p1, p2, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Landroidx/compose/animation/t;->g:Landroidx/compose/runtime/e5;

    .line 36
    return-void
.end method

.method public static synthetic b(Landroidx/compose/animation/t;Lo0/j;Lo0/j;Landroidx/compose/animation/y;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x4

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/animation/t;->a(Lo0/j;Lo0/j;Landroidx/compose/animation/y;)V

    .line 9
    return-void
.end method

.method private final f()Landroidx/compose/animation/y;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/animation/y;

    .line 9
    return-object v0
.end method

.method private final m(Landroidx/compose/animation/core/n3$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Ljava/lang/Boolean;",
            ">.a<",
            "Lo0/j;",
            "Landroidx/compose/animation/core/u;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final p(Landroidx/compose/animation/y;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lo0/j;Lo0/j;Landroidx/compose/animation/y;)V
    .locals 2
    .param p1    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lo0/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/y;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->a:Landroidx/compose/animation/b2;

    .line 3
    invoke-interface {v0}, Landroidx/compose/animation/b2;->o()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    invoke-virtual {p0}, Landroidx/compose/animation/t;->e()Landroidx/compose/runtime/d9;

    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_1

    .line 15
    if-nez p3, :cond_0

    .line 17
    invoke-direct {p0}, Landroidx/compose/animation/t;->f()Landroidx/compose/animation/y;

    .line 20
    move-result-object p3

    .line 21
    :cond_0
    invoke-interface {p3, p1, p2}, Landroidx/compose/animation/y;->a(Lo0/j;Lo0/j;)Landroidx/compose/animation/core/z0;

    .line 24
    move-result-object p3

    .line 25
    iput-object p3, p0, Landroidx/compose/animation/t;->f:Landroidx/compose/animation/core/z0;

    .line 27
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/animation/t;->c()Landroidx/compose/animation/core/n3$a;

    .line 30
    move-result-object p3

    .line 31
    new-instance v0, Landroidx/compose/animation/t$a;

    .line 33
    invoke-direct {v0, p0}, Landroidx/compose/animation/t$a;-><init>(Landroidx/compose/animation/t;)V

    .line 36
    new-instance v1, Landroidx/compose/animation/t$b;

    .line 38
    invoke-direct {v1, p0, p2, p1}, Landroidx/compose/animation/t$b;-><init>(Landroidx/compose/animation/t;Lo0/j;Lo0/j;)V

    .line 41
    invoke-virtual {p3, v0, v1}, Landroidx/compose/animation/core/n3$a;->a(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/d9;

    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p0, p1}, Landroidx/compose/animation/t;->o(Landroidx/compose/runtime/d9;)V

    .line 48
    :cond_2
    return-void
.end method

.method public final c()Landroidx/compose/animation/core/n3$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n3<",
            "Ljava/lang/Boolean;",
            ">.a<",
            "Lo0/j;",
            "Landroidx/compose/animation/core/u;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/animation/core/n3$a;

    .line 9
    return-object v0
.end method

.method public final d()Landroidx/compose/animation/core/z0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/z0<",
            "Lo0/j;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->f:Landroidx/compose/animation/core/z0;

    .line 3
    return-object v0
.end method

.method public final e()Landroidx/compose/runtime/d9;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/d9<",
            "Lo0/j;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/runtime/d9;

    .line 9
    return-object v0
.end method

.method public final g()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->b:Landroidx/compose/animation/core/n3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final i()Landroidx/compose/animation/core/n3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n3<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->b:Landroidx/compose/animation/core/n3;

    .line 3
    return-object v0
.end method

.method public final j()Landroidx/compose/animation/b2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->a:Landroidx/compose/animation/b2;

    .line 3
    return-object v0
.end method

.method public final k()Lo0/j;
    .locals 5
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->a:Landroidx/compose/animation/b2;

    .line 3
    invoke-interface {v0}, Landroidx/compose/animation/b2;->o()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/animation/t;->e()Landroidx/compose/runtime/d9;

    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lo0/j;

    .line 21
    if-eqz v0, :cond_1

    .line 23
    iget-object v1, p0, Landroidx/compose/animation/t;->c:Lkotlin/jvm/functions/Function0;

    .line 25
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lo0/g;

    .line 31
    invoke-virtual {v1}, Lo0/g;->B()J

    .line 34
    move-result-wide v1

    .line 35
    sget-object v3, Lo0/g;->b:Lo0/g$a;

    .line 37
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-static {}, Lo0/g;->c()J

    .line 43
    move-result-wide v3

    .line 44
    invoke-static {v1, v2, v3, v4}, Lo0/g;->l(JJ)Z

    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_0

    .line 50
    invoke-virtual {v0, v1, v2}, Lo0/j;->T(J)Lo0/j;

    .line 53
    move-result-object v0

    .line 54
    :cond_0
    return-object v0

    .line 55
    :cond_1
    const/4 v0, 0x0

    .line 56
    return-object v0
.end method

.method public final l()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->b:Landroidx/compose/animation/core/n3;

    .line 3
    :goto_0
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->u()Landroidx/compose/animation/core/n3;

    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->u()Landroidx/compose/animation/core/n3;

    .line 12
    move-result-object v0

    .line 13
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    xor-int/lit8 v0, v0, 0x1

    .line 31
    return v0
.end method

.method public final n(Landroidx/compose/animation/core/z0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Lo0/j;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/t;->f:Landroidx/compose/animation/core/z0;

    .line 3
    return-void
.end method

.method public final o(Landroidx/compose/runtime/d9;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/d9;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Lo0/j;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/t;->g:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final q(Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/y;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/core/n3$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Ljava/lang/Boolean;",
            ">.a<",
            "Lo0/j;",
            "Landroidx/compose/animation/core/u;",
            ">;",
            "Landroidx/compose/animation/y;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/t;->c()Landroidx/compose/animation/core/n3$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-direct {p0, p1}, Landroidx/compose/animation/t;->m(Landroidx/compose/animation/core/n3$a;)V

    .line 14
    const/4 p1, 0x0

    .line 15
    invoke-virtual {p0, p1}, Landroidx/compose/animation/t;->o(Landroidx/compose/runtime/d9;)V

    .line 18
    invoke-static {}, Landroidx/compose/animation/v;->a()Landroidx/compose/animation/core/s2;

    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Landroidx/compose/animation/t;->f:Landroidx/compose/animation/core/z0;

    .line 24
    :cond_0
    invoke-direct {p0, p2}, Landroidx/compose/animation/t;->p(Landroidx/compose/animation/y;)V

    .line 27
    return-void
.end method
