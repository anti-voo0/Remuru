.class final Landroidx/compose/ui/draw/j;
.super Landroidx/compose/ui/g0$d;
.source "DrawModifier.kt"

# interfaces
.implements Landroidx/compose/ui/draw/i;
.implements Landroidx/compose/ui/node/s1;
.implements Landroidx/compose/ui/draw/h;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawModifierNodeImpl\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,475:1\n87#2:476\n1#3:477\n78#4,5:478\n*S KotlinDebug\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawModifierNodeImpl\n*L\n266#1:476\n322#1:478,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B(\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0002\u0008\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\rH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0013J\u0013\u0010\u001a\u001a\u00020\u0011*\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010$RL\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0002\u0008\t2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0002\u0008\t8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*\"\u0004\u0008+\u0010,R\u0014\u00100\u001a\u00020-8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008.\u0010/R\u0014\u00104\u001a\u0002018VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00082\u00103R\u0014\u00108\u001a\u0002058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00086\u00107R\u0011\u0010<\u001a\u0002098F\u00a2\u0006\u0006\u001a\u0004\u0008:\u0010;\u00a8\u0006="
    }
    d2 = {
        "Landroidx/compose/ui/draw/j;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/draw/i;",
        "Landroidx/compose/ui/node/s1;",
        "Landroidx/compose/ui/draw/h;",
        "Landroidx/compose/ui/draw/k;",
        "cacheDrawScope",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/draw/r;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "<init>",
        "(Landroidx/compose/ui/draw/k;Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "contentDrawScope",
        "ic",
        "(Landroidx/compose/ui/graphics/drawscope/c;)Landroidx/compose/ui/draw/r;",
        "",
        "Qb",
        "()V",
        "Rb",
        "C4",
        "X7",
        "d9",
        "r0",
        "u7",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "p",
        "Landroidx/compose/ui/draw/k;",
        "",
        "q",
        "Z",
        "isCacheValid",
        "Landroidx/compose/ui/draw/d0;",
        "r",
        "Landroidx/compose/ui/draw/d0;",
        "cachedGraphicsContext",
        "value",
        "s",
        "Lkotlin/jvm/functions/Function1;",
        "gc",
        "()Lkotlin/jvm/functions/Function1;",
        "jc",
        "(Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/unit/e;",
        "a",
        "()Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/unit/x;",
        "getLayoutDirection",
        "()Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Lo0/n;",
        "e",
        "()J",
        "size",
        "Landroidx/compose/ui/graphics/f3;",
        "hc",
        "()Landroidx/compose/ui/graphics/f3;",
        "graphicsContext",
        "ui"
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
        "SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawModifierNodeImpl\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,475:1\n87#2:476\n1#3:477\n78#4,5:478\n*S KotlinDebug\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawModifierNodeImpl\n*L\n266#1:476\n322#1:478,5\n*E\n"
    }
.end annotation


# instance fields
.field private final p:Landroidx/compose/ui/draw/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Z

.field private r:Landroidx/compose/ui/draw/d0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private s:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/draw/k;",
            "Landroidx/compose/ui/draw/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/compose/ui/draw/k;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/draw/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/draw/k;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/draw/k;",
            "Landroidx/compose/ui/draw/r;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/draw/j;->p:Landroidx/compose/ui/draw/k;

    .line 6
    iput-object p2, p0, Landroidx/compose/ui/draw/j;->s:Lkotlin/jvm/functions/Function1;

    .line 8
    invoke-virtual {p1, p0}, Landroidx/compose/ui/draw/k;->T(Landroidx/compose/ui/draw/h;)V

    .line 11
    new-instance p2, Landroidx/compose/ui/draw/j$a;

    .line 13
    invoke-direct {p2, p0}, Landroidx/compose/ui/draw/j$a;-><init>(Landroidx/compose/ui/draw/j;)V

    .line 16
    invoke-virtual {p1, p2}, Landroidx/compose/ui/draw/k;->Z(Lkotlin/jvm/functions/Function0;)V

    .line 19
    return-void
.end method

.method private final ic(Landroidx/compose/ui/graphics/drawscope/c;)Landroidx/compose/ui/draw/r;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/draw/j;->q:Z

    .line 3
    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/draw/j;->p:Landroidx/compose/ui/draw/k;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroidx/compose/ui/draw/k;->Y(Landroidx/compose/ui/draw/r;)V

    .line 11
    invoke-virtual {v0, p1}, Landroidx/compose/ui/draw/k;->W(Landroidx/compose/ui/graphics/drawscope/c;)V

    .line 14
    new-instance p1, Landroidx/compose/ui/draw/j$b;

    .line 16
    invoke-direct {p1, p0, v0}, Landroidx/compose/ui/draw/j$b;-><init>(Landroidx/compose/ui/draw/j;Landroidx/compose/ui/draw/k;)V

    .line 19
    invoke-static {p0, p1}, Landroidx/compose/ui/node/t1;->a(Landroidx/compose/ui/g0$d;Lkotlin/jvm/functions/Function0;)V

    .line 22
    invoke-virtual {v0}, Landroidx/compose/ui/draw/k;->w()Landroidx/compose/ui/draw/r;

    .line 25
    move-result-object p1

    .line 26
    if-eqz p1, :cond_0

    .line 28
    const/4 p1, 0x1

    .line 29
    iput-boolean p1, p0, Landroidx/compose/ui/draw/j;->q:Z

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const-string p1, "DrawResult not defined, did you forget to call onDraw?"

    .line 34
    invoke-static {p1}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 37
    move-result-object p1

    .line 38
    throw p1

    .line 39
    :cond_1
    :goto_0
    iget-object p1, p0, Landroidx/compose/ui/draw/j;->p:Landroidx/compose/ui/draw/k;

    .line 41
    invoke-virtual {p1}, Landroidx/compose/ui/draw/k;->w()Landroidx/compose/ui/draw/r;

    .line 44
    move-result-object p1

    .line 45
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 48
    return-object p1
.end method


# virtual methods
.method public C4()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/draw/j;->d9()V

    .line 4
    return-void
.end method

.method public Qb()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/j;->r:Landroidx/compose/ui/draw/d0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/draw/d0;->e()V

    .line 8
    :cond_0
    return-void
.end method

.method public Rb()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/draw/j;->d9()V

    .line 4
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/ui/draw/j;->ic(Landroidx/compose/ui/graphics/drawscope/c;)Landroidx/compose/ui/draw/r;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/draw/r;->a()Lkotlin/jvm/functions/Function1;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    return-void
.end method

.method public X7()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/draw/j;->d9()V

    .line 4
    return-void
.end method

.method public a()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public d9()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/j;->r:Landroidx/compose/ui/draw/d0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/draw/d0;->e()V

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Landroidx/compose/ui/draw/j;->q:Z

    .line 11
    iget-object v0, p0, Landroidx/compose/ui/draw/j;->p:Landroidx/compose/ui/draw/k;

    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroidx/compose/ui/draw/k;->Y(Landroidx/compose/ui/draw/r;)V

    .line 17
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 20
    return-void
.end method

.method public e()J
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-static {p0, v0}, Landroidx/compose/ui/node/k;->u(Landroidx/compose/ui/node/j;I)Landroidx/compose/ui/node/m1;

    .line 5
    move-result-object v0

    .line 6
    invoke-virtual {v0}, Landroidx/compose/ui/node/m1;->b()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 13
    move-result-wide v0

    .line 14
    return-wide v0
.end method

.method public final gc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/draw/k;",
            "Landroidx/compose/ui/draw/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/j;->s:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public getLayoutDirection()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final hc()Landroidx/compose/ui/graphics/f3;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/draw/j;->r:Landroidx/compose/ui/draw/d0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/ui/draw/d0;

    .line 7
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object v0, p0, Landroidx/compose/ui/draw/j;->r:Landroidx/compose/ui/draw/d0;

    .line 12
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/draw/d0;->d()Landroidx/compose/ui/graphics/f3;

    .line 15
    move-result-object v1

    .line 16
    if-nez v1, :cond_1

    .line 18
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 21
    move-result-object v1

    .line 22
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Landroidx/compose/ui/draw/d0;->f(Landroidx/compose/ui/graphics/f3;)V

    .line 29
    :cond_1
    return-object v0
.end method

.method public final jc(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/draw/k;",
            "Landroidx/compose/ui/draw/r;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/draw/j;->s:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/draw/j;->d9()V

    .line 6
    return-void
.end method

.method public r0()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/draw/j;->d9()V

    .line 4
    return-void
.end method

.method public u7()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/draw/j;->d9()V

    .line 4
    return-void
.end method
