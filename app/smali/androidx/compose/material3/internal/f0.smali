.class public final Landroidx/compose/material3/internal/f0;
.super Ljava/lang/Object;
.source "AnimatedShape.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnimatedShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedShape.kt\nandroidx/compose/material3/internal/AnimatedShapeState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,148:1\n1#2:149\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J!\u0010\r\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ!\u0010\u000f\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u0011\u0010\u000eJ\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#R\"\u0010\u000c\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'\"\u0004\u0008(\u0010)R$\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010,R$\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010,R$\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u0010,R$\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020+\u0018\u00010*8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010,\u00a8\u00062"
    }
    d2 = {
        "Landroidx/compose/material3/internal/f0;",
        "",
        "Landroidx/compose/foundation/shape/n;",
        "shape",
        "Landroidx/compose/animation/core/z0;",
        "",
        "spec",
        "<init>",
        "(Landroidx/compose/foundation/shape/n;Landroidx/compose/animation/core/z0;)V",
        "Lo0/n;",
        "size",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "r",
        "(JLandroidx/compose/ui/unit/e;)F",
        "p",
        "h",
        "f",
        "Landroidx/compose/foundation/shape/e;",
        "Lkotlinx/coroutines/m2;",
        "e",
        "(Landroidx/compose/foundation/shape/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "a",
        "Landroidx/compose/foundation/shape/n;",
        "k",
        "()Landroidx/compose/foundation/shape/n;",
        "b",
        "Landroidx/compose/animation/core/z0;",
        "m",
        "()Landroidx/compose/animation/core/z0;",
        "c",
        "J",
        "l",
        "()J",
        "o",
        "(J)V",
        "d",
        "Landroidx/compose/ui/unit/e;",
        "j",
        "()Landroidx/compose/ui/unit/e;",
        "n",
        "(Landroidx/compose/ui/unit/e;)V",
        "Landroidx/compose/animation/core/c;",
        "Landroidx/compose/animation/core/r;",
        "Landroidx/compose/animation/core/c;",
        "topStart",
        "topEnd",
        "g",
        "bottomStart",
        "bottomEnd",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAnimatedShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedShape.kt\nandroidx/compose/material3/internal/AnimatedShapeState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,148:1\n1#2:149\n*E\n"
    }
.end annotation


# static fields
.field public static final i:I


# instance fields
.field private final a:Landroidx/compose/foundation/shape/n;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:J

.field private d:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/shape/n;Landroidx/compose/animation/core/z0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/shape/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/shape/n;",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/internal/f0;->a:Landroidx/compose/foundation/shape/n;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/internal/f0;->b:Landroidx/compose/animation/core/z0;

    .line 8
    sget-object p1, Lo0/n;->b:Lo0/n$a;

    .line 10
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    invoke-static {}, Lo0/n;->b()J

    .line 16
    move-result-wide p1

    .line 17
    iput-wide p1, p0, Landroidx/compose/material3/internal/f0;->c:J

    .line 19
    const/4 p1, 0x0

    .line 20
    invoke-static {p1, p1}, Landroidx/compose/ui/unit/g;->a(FF)Landroidx/compose/ui/unit/e;

    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Landroidx/compose/material3/internal/f0;->d:Landroidx/compose/ui/unit/e;

    .line 26
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/material3/internal/f0;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/internal/f0;->h:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic b(Landroidx/compose/material3/internal/f0;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/internal/f0;->g:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/material3/internal/f0;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/internal/f0;->f:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic d(Landroidx/compose/material3/internal/f0;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material3/internal/f0;->e:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/material3/internal/f0;JLandroidx/compose/ui/unit/e;ILjava/lang/Object;)F
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    iget-wide p1, p0, Landroidx/compose/material3/internal/f0;->c:J

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 9
    if-eqz p4, :cond_1

    .line 11
    iget-object p3, p0, Landroidx/compose/material3/internal/f0;->d:Landroidx/compose/ui/unit/e;

    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/internal/f0;->f(JLandroidx/compose/ui/unit/e;)F

    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static synthetic i(Landroidx/compose/material3/internal/f0;JLandroidx/compose/ui/unit/e;ILjava/lang/Object;)F
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    iget-wide p1, p0, Landroidx/compose/material3/internal/f0;->c:J

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 9
    if-eqz p4, :cond_1

    .line 11
    iget-object p3, p0, Landroidx/compose/material3/internal/f0;->d:Landroidx/compose/ui/unit/e;

    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/internal/f0;->h(JLandroidx/compose/ui/unit/e;)F

    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static synthetic q(Landroidx/compose/material3/internal/f0;JLandroidx/compose/ui/unit/e;ILjava/lang/Object;)F
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    iget-wide p1, p0, Landroidx/compose/material3/internal/f0;->c:J

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 9
    if-eqz p4, :cond_1

    .line 11
    iget-object p3, p0, Landroidx/compose/material3/internal/f0;->d:Landroidx/compose/ui/unit/e;

    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/internal/f0;->p(JLandroidx/compose/ui/unit/e;)F

    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public static synthetic s(Landroidx/compose/material3/internal/f0;JLandroidx/compose/ui/unit/e;ILjava/lang/Object;)F
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    iget-wide p1, p0, Landroidx/compose/material3/internal/f0;->c:J

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 9
    if-eqz p4, :cond_1

    .line 11
    iget-object p3, p0, Landroidx/compose/material3/internal/f0;->d:Landroidx/compose/ui/unit/e;

    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/internal/f0;->r(JLandroidx/compose/ui/unit/e;)F

    .line 16
    move-result p0

    .line 17
    return p0
.end method


# virtual methods
.method public final e(Landroidx/compose/foundation/shape/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p1    # Landroidx/compose/foundation/shape/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/shape/e;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlinx/coroutines/m2;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/internal/f0$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Landroidx/compose/material3/internal/f0$a;-><init>(Landroidx/compose/material3/internal/f0;Landroidx/compose/foundation/shape/e;Lkotlin/coroutines/Continuation;)V

    .line 7
    invoke-static {v0, p2}, Lkotlinx/coroutines/s0;->g(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public final f(JLandroidx/compose/ui/unit/e;)F
    .locals 1
    .param p3    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/f0;->h:Landroidx/compose/animation/core/c;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/material3/internal/f0;->a:Landroidx/compose/foundation/shape/n;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/shape/e;->g()Landroidx/compose/foundation/shape/f;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/foundation/shape/f;->a(JLandroidx/compose/ui/unit/e;)F

    .line 14
    move-result p1

    .line 15
    const/4 p2, 0x0

    .line 16
    const/4 p3, 0x0

    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-static {p1, p3, v0, p2}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Landroidx/compose/material3/internal/f0;->h:Landroidx/compose/animation/core/c;

    .line 24
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/Number;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 33
    move-result p1

    .line 34
    return p1
.end method

.method public final h(JLandroidx/compose/ui/unit/e;)F
    .locals 1
    .param p3    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/f0;->g:Landroidx/compose/animation/core/c;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/material3/internal/f0;->a:Landroidx/compose/foundation/shape/n;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/shape/e;->h()Landroidx/compose/foundation/shape/f;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/foundation/shape/f;->a(JLandroidx/compose/ui/unit/e;)F

    .line 14
    move-result p1

    .line 15
    const/4 p2, 0x0

    .line 16
    const/4 p3, 0x0

    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-static {p1, p3, v0, p2}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Landroidx/compose/material3/internal/f0;->g:Landroidx/compose/animation/core/c;

    .line 24
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/Number;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 33
    move-result p1

    .line 34
    return p1
.end method

.method public final j()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/f0;->d:Landroidx/compose/ui/unit/e;

    .line 3
    return-object v0
.end method

.method public final k()Landroidx/compose/foundation/shape/n;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/f0;->a:Landroidx/compose/foundation/shape/n;

    .line 3
    return-object v0
.end method

.method public final l()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material3/internal/f0;->c:J

    .line 3
    return-wide v0
.end method

.method public final m()Landroidx/compose/animation/core/z0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/f0;->b:Landroidx/compose/animation/core/z0;

    .line 3
    return-object v0
.end method

.method public final n(Landroidx/compose/ui/unit/e;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/internal/f0;->d:Landroidx/compose/ui/unit/e;

    .line 3
    return-void
.end method

.method public final o(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/material3/internal/f0;->c:J

    .line 3
    return-void
.end method

.method public final p(JLandroidx/compose/ui/unit/e;)F
    .locals 1
    .param p3    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/f0;->f:Landroidx/compose/animation/core/c;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/material3/internal/f0;->a:Landroidx/compose/foundation/shape/n;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/shape/e;->i()Landroidx/compose/foundation/shape/f;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/foundation/shape/f;->a(JLandroidx/compose/ui/unit/e;)F

    .line 14
    move-result p1

    .line 15
    const/4 p2, 0x0

    .line 16
    const/4 p3, 0x0

    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-static {p1, p3, v0, p2}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Landroidx/compose/material3/internal/f0;->f:Landroidx/compose/animation/core/c;

    .line 24
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/Number;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 33
    move-result p1

    .line 34
    return p1
.end method

.method public final r(JLandroidx/compose/ui/unit/e;)F
    .locals 1
    .param p3    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/f0;->e:Landroidx/compose/animation/core/c;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/compose/material3/internal/f0;->a:Landroidx/compose/foundation/shape/n;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/shape/e;->j()Landroidx/compose/foundation/shape/f;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/foundation/shape/f;->a(JLandroidx/compose/ui/unit/e;)F

    .line 14
    move-result p1

    .line 15
    const/4 p2, 0x0

    .line 16
    const/4 p3, 0x0

    .line 17
    const/4 v0, 0x2

    .line 18
    invoke-static {p1, p3, v0, p2}, Landroidx/compose/animation/core/d;->b(FFILjava/lang/Object;)Landroidx/compose/animation/core/c;

    .line 21
    move-result-object v0

    .line 22
    iput-object v0, p0, Landroidx/compose/material3/internal/f0;->e:Landroidx/compose/animation/core/c;

    .line 24
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    check-cast p1, Ljava/lang/Number;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 33
    move-result p1

    .line 34
    return p1
.end method
