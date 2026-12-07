.class public final Landroidx/compose/animation/n1;
.super Landroidx/compose/ui/g0$d;
.source "RenderInTransitionOverlayNodeElement.kt"

# interfaces
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/modifier/j;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/animation/n1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRenderInTransitionOverlayNodeElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,192:1\n80#2:193\n113#2,2:194\n1#3:196\n*S KotlinDebug\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode\n*L\n87#1:193\n87#1:194,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u001e\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001HB%\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ#\u0010\u0014\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"R(\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00080\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&\"\u0004\u0008\'\u0010(R+\u0010\u000b\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-\"\u0004\u0008.\u0010/R$\u00105\u001a\u00020\u00082\u0006\u00100\u001a\u00020\u00088\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u00081\u00102\"\u0004\u00083\u00104R$\u0010;\u001a\u0002062\u0006\u00100\u001a\u0002068\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u00087\u00108\"\u0004\u00089\u0010:R\u001c\u0010?\u001a\u0008\u0018\u00010<R\u00020\u00008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u0013\u0010C\u001a\u0004\u0018\u00010@8F\u00a2\u0006\u0006\u001a\u0004\u0008A\u0010BR\u0013\u0010G\u001a\u0004\u0018\u00010D8F\u00a2\u0006\u0006\u001a\u0004\u0008E\u0010F\u00a8\u0006I"
    }
    d2 = {
        "Landroidx/compose/animation/n1;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/modifier/j;",
        "Landroidx/compose/animation/c2;",
        "sharedScope",
        "Lkotlin/Function0;",
        "",
        "renderInOverlay",
        "",
        "zIndexInOverlay",
        "<init>",
        "(Landroidx/compose/animation/c2;Lkotlin/jvm/functions/Function0;F)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "Pb",
        "()V",
        "Qb",
        "p",
        "Landroidx/compose/animation/c2;",
        "nc",
        "()Landroidx/compose/animation/c2;",
        "sc",
        "(Landroidx/compose/animation/c2;)V",
        "q",
        "Lkotlin/jvm/functions/Function0;",
        "mc",
        "()Lkotlin/jvm/functions/Function0;",
        "rc",
        "(Lkotlin/jvm/functions/Function0;)V",
        "<set-?>",
        "r",
        "Landroidx/compose/runtime/b5;",
        "oc",
        "()F",
        "tc",
        "(F)V",
        "value",
        "s",
        "Z",
        "pc",
        "(Z)V",
        "enabled",
        "Lo0/g;",
        "t",
        "J",
        "qc",
        "(J)V",
        "positionInOverlay",
        "Landroidx/compose/animation/n1$a;",
        "u",
        "Landroidx/compose/animation/n1$a;",
        "layerWithRenderer",
        "Landroidx/compose/animation/x1;",
        "lc",
        "()Landroidx/compose/animation/x1;",
        "parentState",
        "Landroidx/compose/ui/graphics/layer/c;",
        "kc",
        "()Landroidx/compose/ui/graphics/layer/c;",
        "layer",
        "a",
        "animation"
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
        "SMAP\nRenderInTransitionOverlayNodeElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,192:1\n80#2:193\n113#2,2:194\n1#3:196\n*S KotlinDebug\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode\n*L\n87#1:193\n87#1:194,2\n*E\n"
    }
.end annotation


# static fields
.field public static final v:I = 0x8


# instance fields
.field private p:Landroidx/compose/animation/c2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Z

.field private t:J

.field private u:Landroidx/compose/animation/n1$a;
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

.method public constructor <init>(Landroidx/compose/animation/c2;Lkotlin/jvm/functions/Function0;F)V
    .locals 0
    .param p1    # Landroidx/compose/animation/c2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/c2;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;F)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/n1;->p:Landroidx/compose/animation/c2;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/n1;->q:Lkotlin/jvm/functions/Function0;

    .line 8
    invoke-static {p3}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Landroidx/compose/animation/n1;->r:Landroidx/compose/runtime/b5;

    .line 14
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 16
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Lo0/g;->c()J

    .line 22
    move-result-wide p1

    .line 23
    iput-wide p1, p0, Landroidx/compose/animation/n1;->t:J

    .line 25
    return-void
.end method

.method public static final synthetic gc(Landroidx/compose/animation/n1;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/animation/n1;->s:Z

    .line 3
    return p0
.end method

.method public static final synthetic hc(Landroidx/compose/animation/n1;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/n1;->t:J

    .line 3
    return-wide v0
.end method

.method public static final synthetic ic(Landroidx/compose/animation/n1;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/n1;->pc(Z)V

    .line 4
    return-void
.end method

.method public static final synthetic jc(Landroidx/compose/animation/n1;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/animation/n1;->qc(J)V

    .line 4
    return-void
.end method

.method private final pc(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/animation/n1;->s:Z

    .line 3
    if-eq p1, v0, :cond_1

    .line 5
    iget-object v0, p0, Landroidx/compose/animation/n1;->p:Landroidx/compose/animation/c2;

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->h()Lkotlin/jvm/functions/Function0;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 16
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 19
    iput-boolean p1, p0, Landroidx/compose/animation/n1;->s:Z

    .line 21
    :cond_1
    return-void
.end method

.method private final qc(J)V
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/n1;->t:J

    .line 3
    invoke-static {p1, p2, v0, v1}, Lo0/g;->l(JJ)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/animation/n1;->p:Landroidx/compose/animation/c2;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->h()Lkotlin/jvm/functions/Function0;

    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 20
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/node/u;->b(Landroidx/compose/ui/node/t;)V

    .line 23
    iput-wide p1, p0, Landroidx/compose/animation/n1;->t:J

    .line 25
    :cond_1
    return-void
.end method


# virtual methods
.method public Pb()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/n1$a;

    .line 3
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Landroidx/compose/ui/graphics/f3;->b()Landroidx/compose/ui/graphics/layer/c;

    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, p0, v1}, Landroidx/compose/animation/n1$a;-><init>(Landroidx/compose/animation/n1;Landroidx/compose/ui/graphics/layer/c;)V

    .line 18
    iget-object v1, p0, Landroidx/compose/animation/n1;->p:Landroidx/compose/animation/c2;

    .line 20
    invoke-virtual {v1, v0}, Landroidx/compose/animation/c2;->u(Landroidx/compose/animation/a1;)V

    .line 23
    iput-object v0, p0, Landroidx/compose/animation/n1;->u:Landroidx/compose/animation/n1$a;

    .line 25
    return-void
.end method

.method public Qb()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n1;->u:Landroidx/compose/animation/n1$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/compose/animation/n1;->p:Landroidx/compose/animation/c2;

    .line 7
    invoke-virtual {v1, v0}, Landroidx/compose/animation/c2;->v(Landroidx/compose/animation/a1;)V

    .line 10
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->q0()Landroidx/compose/ui/graphics/f3;

    .line 17
    move-result-object v1

    .line 18
    invoke-virtual {v0}, Landroidx/compose/animation/n1$a;->c()Landroidx/compose/ui/graphics/layer/c;

    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v1, v0}, Landroidx/compose/ui/graphics/f3;->c(Landroidx/compose/ui/graphics/layer/c;)V

    .line 25
    :cond_0
    return-void
.end method

.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 7
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/n1;->kc()Landroidx/compose/ui/graphics/layer/c;

    .line 4
    move-result-object v1

    .line 5
    if-eqz v1, :cond_1

    .line 7
    new-instance v4, Landroidx/compose/animation/n1$b;

    .line 9
    invoke-direct {v4, p1}, Landroidx/compose/animation/n1$b;-><init>(Landroidx/compose/ui/graphics/drawscope/c;)V

    .line 12
    const/4 v5, 0x1

    .line 13
    const/4 v6, 0x0

    .line 14
    const-wide/16 v2, 0x0

    .line 16
    move-object v0, p1

    .line 17
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/graphics/drawscope/f;->G5(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;JLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 20
    iget-boolean p1, p0, Landroidx/compose/animation/n1;->s:Z

    .line 22
    if-nez p1, :cond_0

    .line 24
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/layer/e;->a(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/layer/c;)V

    .line 27
    :cond_0
    return-void

    .line 28
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 30
    const-string v0, "Error: layer never initialized"

    .line 32
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    throw p1
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 7
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 12
    move-result v2

    .line 13
    new-instance v4, Landroidx/compose/animation/n1$c;

    .line 15
    invoke-direct {v4, p1, p0, p2}, Landroidx/compose/animation/n1$c;-><init>(Landroidx/compose/ui/layout/h1;Landroidx/compose/animation/n1;Landroidx/compose/ui/layout/t2;)V

    .line 18
    const/4 v6, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v5, 0x4

    .line 21
    move-object v0, p1

    .line 22
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public final kc()Landroidx/compose/ui/graphics/layer/c;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n1;->u:Landroidx/compose/animation/n1$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/animation/n1$a;->c()Landroidx/compose/ui/graphics/layer/c;

    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return-object v0
.end method

.method public final lc()Landroidx/compose/animation/x1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/animation/v1;->a()Landroidx/compose/ui/modifier/p;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0, v0}, Landroidx/compose/ui/modifier/j;->L(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/animation/x1;

    .line 11
    return-object v0
.end method

.method public final mc()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n1;->q:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final nc()Landroidx/compose/animation/c2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n1;->p:Landroidx/compose/animation/c2;

    .line 3
    return-object v0
.end method

.method public final oc()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n1;->r:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final rc(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/n1;->q:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method

.method public final sc(Landroidx/compose/animation/c2;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/c2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/n1;->p:Landroidx/compose/animation/c2;

    .line 3
    return-void
.end method

.method public final tc(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n1;->r:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method
