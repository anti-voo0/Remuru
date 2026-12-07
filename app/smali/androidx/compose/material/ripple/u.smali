.class public abstract Landroidx/compose/material/ripple/u;
.super Landroidx/compose/ui/g0$d;
.source "Ripple.kt"

# interfaces
.implements Landroidx/compose/ui/node/h;
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/node/f0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleNode\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,530:1\n1516#2:531\n132#3:532\n287#4,6:533\n1#5:539\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleNode\n*L\n338#1:531\n346#1:532\n358#1:533,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B5\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u0012\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0013\u0010$\u001a\u00020\u0014*\u00020#H\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u0013\u0010\'\u001a\u00020\u0014*\u00020&H&\u00a2\u0006\u0004\u0008\'\u0010(J\'\u0010-\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020*2\u0006\u0010,\u001a\u00020+H&\u00a2\u0006\u0004\u0008-\u0010.J\u0017\u0010/\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020)H&\u00a2\u0006\u0004\u0008/\u00100R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u001a\u0010\u0008\u001a\u00020\u00078\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u00083\u00104\u001a\u0004\u00085\u00106R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00108R\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00089\u0010:R \u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>R\u001a\u0010A\u001a\u00020\u00078\u0006X\u0086D\u00a2\u0006\u000c\n\u0004\u0008?\u00104\u001a\u0004\u0008@\u00106R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008C\u0010DR\"\u0010,\u001a\u00020+8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u00108\u001a\u0004\u0008F\u0010G\"\u0004\u0008H\u0010IR$\u0010O\u001a\u00020*2\u0006\u0010J\u001a\u00020*8\u0004@BX\u0084\u000e\u00a2\u0006\u000c\n\u0004\u0008K\u0010L\u001a\u0004\u0008M\u0010NR\u0016\u0010Q\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008P\u00104R\u001a\u0010U\u001a\u0008\u0012\u0004\u0012\u00020\u00120R8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008S\u0010TR\u0011\u0010X\u001a\u00020V8F\u00a2\u0006\u0006\u001a\u0004\u0008W\u0010N\u00a8\u0006Y"
    }
    d2 = {
        "Landroidx/compose/material/ripple/u;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/h;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/node/f0;",
        "Landroidx/compose/foundation/interaction/h;",
        "interactionSource",
        "",
        "bounded",
        "Landroidx/compose/ui/unit/i;",
        "radius",
        "Landroidx/compose/ui/graphics/o2;",
        "color",
        "Lkotlin/Function0;",
        "Landroidx/compose/material/ripple/l;",
        "rippleAlpha",
        "<init>",
        "(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/foundation/interaction/l;",
        "pressInteraction",
        "",
        "sc",
        "(Landroidx/compose/foundation/interaction/l;)V",
        "Landroidx/compose/foundation/interaction/g;",
        "interaction",
        "Lkotlinx/coroutines/r0;",
        "scope",
        "vc",
        "(Landroidx/compose/foundation/interaction/g;Lkotlinx/coroutines/r0;)V",
        "Landroidx/compose/ui/unit/v;",
        "size",
        "w",
        "(J)V",
        "Pb",
        "()V",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "mc",
        "(Landroidx/compose/ui/graphics/drawscope/f;)V",
        "Landroidx/compose/foundation/interaction/l$b;",
        "Lo0/n;",
        "",
        "targetRadius",
        "lc",
        "(Landroidx/compose/foundation/interaction/l$b;JF)V",
        "tc",
        "(Landroidx/compose/foundation/interaction/l$b;)V",
        "p",
        "Landroidx/compose/foundation/interaction/h;",
        "q",
        "Z",
        "nc",
        "()Z",
        "r",
        "F",
        "s",
        "Landroidx/compose/ui/graphics/o2;",
        "t",
        "Lkotlin/jvm/functions/Function0;",
        "oc",
        "()Lkotlin/jvm/functions/Function0;",
        "u",
        "Ib",
        "shouldAutoInvalidate",
        "Landroidx/compose/material/ripple/z;",
        "v",
        "Landroidx/compose/material/ripple/z;",
        "stateLayer",
        "rc",
        "()F",
        "uc",
        "(F)V",
        "value",
        "x",
        "J",
        "qc",
        "()J",
        "rippleSize",
        "y",
        "hasValidSize",
        "Landroidx/collection/n2;",
        "z",
        "Landroidx/collection/n2;",
        "pendingInteractions",
        "Landroidx/compose/ui/graphics/h2;",
        "pc",
        "rippleColor",
        "material-ripple"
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
        "SMAP\nRipple.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleNode\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,530:1\n1516#2:531\n132#3:532\n287#4,6:533\n1#5:539\n*S KotlinDebug\n*F\n+ 1 Ripple.kt\nandroidx/compose/material/ripple/RippleNode\n*L\n338#1:531\n346#1:532\n358#1:533,6\n*E\n"
    }
.end annotation


# static fields
.field public static final A:I = 0x8


# instance fields
.field private final p:Landroidx/compose/foundation/interaction/h;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Z

.field private final r:F

.field private final s:Landroidx/compose/ui/graphics/o2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/material/ripple/l;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Z

.field private v:Landroidx/compose/material/ripple/z;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:F

.field private x:J

.field private y:Z

.field private final z:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "Landroidx/compose/foundation/interaction/l;",
            ">;"
        }
    .end annotation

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

.method private constructor <init>(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/interaction/h;",
            "ZF",
            "Landroidx/compose/ui/graphics/o2;",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/material/ripple/l;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/material/ripple/u;->p:Landroidx/compose/foundation/interaction/h;

    .line 4
    iput-boolean p2, p0, Landroidx/compose/material/ripple/u;->q:Z

    .line 5
    iput p3, p0, Landroidx/compose/material/ripple/u;->r:F

    .line 6
    iput-object p4, p0, Landroidx/compose/material/ripple/u;->s:Landroidx/compose/ui/graphics/o2;

    .line 7
    iput-object p5, p0, Landroidx/compose/material/ripple/u;->t:Lkotlin/jvm/functions/Function0;

    .line 8
    sget-object p1, Lo0/n;->b:Lo0/n$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Lo0/n;->b()J

    move-result-wide p1

    .line 10
    iput-wide p1, p0, Landroidx/compose/material/ripple/u;->x:J

    .line 11
    new-instance p1, Landroidx/collection/n2;

    const/4 p2, 0x1

    const/4 p3, 0x0

    const/4 p4, 0x0

    invoke-direct {p1, p4, p2, p3}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    iput-object p1, p0, Landroidx/compose/material/ripple/u;->z:Landroidx/collection/n2;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/material/ripple/u;-><init>(Landroidx/compose/foundation/interaction/h;ZFLandroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function0;)V

    return-void
.end method

.method public static final synthetic gc(Landroidx/compose/material/ripple/u;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/material/ripple/u;->y:Z

    .line 3
    return p0
.end method

.method public static final synthetic hc(Landroidx/compose/material/ripple/u;)Landroidx/compose/foundation/interaction/h;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material/ripple/u;->p:Landroidx/compose/foundation/interaction/h;

    .line 3
    return-object p0
.end method

.method public static final synthetic ic(Landroidx/compose/material/ripple/u;)Landroidx/collection/n2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/material/ripple/u;->z:Landroidx/collection/n2;

    .line 3
    return-object p0
.end method

.method public static final synthetic jc(Landroidx/compose/material/ripple/u;Landroidx/compose/foundation/interaction/l;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/material/ripple/u;->sc(Landroidx/compose/foundation/interaction/l;)V

    .line 4
    return-void
.end method

.method public static final synthetic kc(Landroidx/compose/material/ripple/u;Landroidx/compose/foundation/interaction/g;Lkotlinx/coroutines/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/material/ripple/u;->vc(Landroidx/compose/foundation/interaction/g;Lkotlinx/coroutines/r0;)V

    .line 4
    return-void
.end method

.method private final sc(Landroidx/compose/foundation/interaction/l;)V
    .locals 3

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/interaction/l$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Landroidx/compose/foundation/interaction/l$b;

    .line 7
    iget-wide v0, p0, Landroidx/compose/material/ripple/u;->x:J

    .line 9
    iget v2, p0, Landroidx/compose/material/ripple/u;->w:F

    .line 11
    invoke-virtual {p0, p1, v0, v1, v2}, Landroidx/compose/material/ripple/u;->lc(Landroidx/compose/foundation/interaction/l$b;JF)V

    .line 14
    return-void

    .line 15
    :cond_0
    instance-of v0, p1, Landroidx/compose/foundation/interaction/l$c;

    .line 17
    if-eqz v0, :cond_1

    .line 19
    check-cast p1, Landroidx/compose/foundation/interaction/l$c;

    .line 21
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/l$c;->a()Landroidx/compose/foundation/interaction/l$b;

    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0, p1}, Landroidx/compose/material/ripple/u;->tc(Landroidx/compose/foundation/interaction/l$b;)V

    .line 28
    return-void

    .line 29
    :cond_1
    instance-of v0, p1, Landroidx/compose/foundation/interaction/l$a;

    .line 31
    if-eqz v0, :cond_2

    .line 33
    check-cast p1, Landroidx/compose/foundation/interaction/l$a;

    .line 35
    invoke-virtual {p1}, Landroidx/compose/foundation/interaction/l$a;->a()Landroidx/compose/foundation/interaction/l$b;

    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p0, p1}, Landroidx/compose/material/ripple/u;->tc(Landroidx/compose/foundation/interaction/l$b;)V

    .line 42
    :cond_2
    return-void
.end method

.method private final vc(Landroidx/compose/foundation/interaction/g;Lkotlinx/coroutines/r0;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/u;->v:Landroidx/compose/material/ripple/z;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v0, Landroidx/compose/material/ripple/z;

    .line 7
    iget-boolean v1, p0, Landroidx/compose/material/ripple/u;->q:Z

    .line 9
    iget-object v2, p0, Landroidx/compose/material/ripple/u;->t:Lkotlin/jvm/functions/Function0;

    .line 11
    invoke-direct {v0, v1, v2}, Landroidx/compose/material/ripple/z;-><init>(ZLkotlin/jvm/functions/Function0;)V

    .line 14
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 17
    iput-object v0, p0, Landroidx/compose/material/ripple/u;->v:Landroidx/compose/material/ripple/z;

    .line 19
    :cond_0
    invoke-virtual {v0, p1, p2}, Landroidx/compose/material/ripple/z;->c(Landroidx/compose/foundation/interaction/g;Lkotlinx/coroutines/r0;)V

    .line 22
    return-void
.end method


# virtual methods
.method public final Ib()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/ripple/u;->u:Z

    .line 3
    return v0
.end method

.method public Pb()V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v3, Landroidx/compose/material/ripple/u$a;

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v3, p0, v1}, Landroidx/compose/material/ripple/u$a;-><init>(Landroidx/compose/material/ripple/u;Lkotlin/coroutines/Continuation;)V

    .line 11
    const/4 v4, 0x3

    .line 12
    const/4 v5, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 17
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 4
    iget-object v0, p0, Landroidx/compose/material/ripple/u;->v:Landroidx/compose/material/ripple/z;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    iget v1, p0, Landroidx/compose/material/ripple/u;->w:F

    .line 10
    iget-object v2, p0, Landroidx/compose/material/ripple/u;->s:Landroidx/compose/ui/graphics/o2;

    .line 12
    invoke-interface {v2}, Landroidx/compose/ui/graphics/o2;->a()J

    .line 15
    move-result-wide v2

    .line 16
    invoke-virtual {v0, p1, v1, v2, v3}, Landroidx/compose/material/ripple/z;->b(Landroidx/compose/ui/graphics/drawscope/f;FJ)V

    .line 19
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/material/ripple/u;->mc(Landroidx/compose/ui/graphics/drawscope/f;)V

    .line 22
    return-void
.end method

.method public abstract lc(Landroidx/compose/foundation/interaction/l$b;JF)V
    .param p1    # Landroidx/compose/foundation/interaction/l$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract mc(Landroidx/compose/ui/graphics/drawscope/f;)V
    .param p1    # Landroidx/compose/ui/graphics/drawscope/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method protected final nc()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/ripple/u;->q:Z

    .line 3
    return v0
.end method

.method protected final oc()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/material/ripple/l;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/u;->t:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final pc()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/u;->s:Landroidx/compose/ui/graphics/o2;

    .line 3
    invoke-interface {v0}, Landroidx/compose/ui/graphics/o2;->a()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method protected final qc()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/ripple/u;->x:J

    .line 3
    return-wide v0
.end method

.method protected final rc()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/ripple/u;->w:F

    .line 3
    return v0
.end method

.method public abstract tc(Landroidx/compose/foundation/interaction/l$b;)V
    .param p1    # Landroidx/compose/foundation/interaction/l$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method protected final uc(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material/ripple/u;->w:F

    .line 3
    return-void
.end method

.method public w(J)V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/material/ripple/u;->y:Z

    .line 4
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->a()Landroidx/compose/ui/unit/e;

    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 15
    move-result-wide p1

    .line 16
    iput-wide p1, p0, Landroidx/compose/material/ripple/u;->x:J

    .line 18
    iget p1, p0, Landroidx/compose/material/ripple/u;->r:F

    .line 20
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 26
    iget-boolean p1, p0, Landroidx/compose/material/ripple/u;->q:Z

    .line 28
    iget-wide v1, p0, Landroidx/compose/material/ripple/u;->x:J

    .line 30
    invoke-static {v0, p1, v1, v2}, Landroidx/compose/material/ripple/n;->a(Landroidx/compose/ui/unit/e;ZJ)F

    .line 33
    move-result p1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget p1, p0, Landroidx/compose/material/ripple/u;->r:F

    .line 37
    invoke-interface {v0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 40
    move-result p1

    .line 41
    :goto_0
    iput p1, p0, Landroidx/compose/material/ripple/u;->w:F

    .line 43
    iget-object p1, p0, Landroidx/compose/material/ripple/u;->z:Landroidx/collection/n2;

    .line 45
    iget-object p2, p1, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 47
    iget p1, p1, Landroidx/collection/z2;->b:I

    .line 49
    const/4 v0, 0x0

    .line 50
    :goto_1
    if-ge v0, p1, :cond_1

    .line 52
    aget-object v1, p2, v0

    .line 54
    check-cast v1, Landroidx/compose/foundation/interaction/l;

    .line 56
    invoke-direct {p0, v1}, Landroidx/compose/material/ripple/u;->sc(Landroidx/compose/foundation/interaction/l;)V

    .line 59
    add-int/lit8 v0, v0, 0x1

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    iget-object p1, p0, Landroidx/compose/material/ripple/u;->z:Landroidx/collection/n2;

    .line 64
    invoke-virtual {p1}, Landroidx/collection/n2;->l0()V

    .line 67
    return-void
.end method
