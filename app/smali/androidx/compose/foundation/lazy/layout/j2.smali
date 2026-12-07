.class final Landroidx/compose/foundation/lazy/layout/j2;
.super Landroidx/compose/ui/g0$d;
.source "LazyLayoutSemantics.kt"

# interfaces
.implements Landroidx/compose/ui/node/k2;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyLayoutSemantics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutSemantics.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,269:1\n1#2:270\n97#3,4:271\n*S KotlinDebug\n*F\n+ 1 LazyLayoutSemantics.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode\n*L\n209#1:271,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J;\u0010\u0012\u001a\u00020\u000f2\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0012\u0010\u000eJ\u0013\u0010\u0014\u001a\u00020\u000f*\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0016\u0010\t\u001a\u00020\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0016\u0010\u000c\u001a\u00020\n8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008 \u0010!R \u0010(\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R$\u0010*\u001a\u0010\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\n\u0018\u00010#8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008)\u0010\'R\u0014\u0010-\u001a\u00020\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008+\u0010,R\u0014\u00101\u001a\u00020.8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008/\u00100R\u0014\u00103\u001a\u00020\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u00082\u0010,\u00a8\u00064"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/layout/j2;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/node/k2;",
        "Lkotlin/Function0;",
        "Landroidx/compose/foundation/lazy/layout/t0;",
        "itemProviderLambda",
        "Landroidx/compose/foundation/lazy/layout/b2;",
        "state",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "",
        "userScrollEnabled",
        "reverseScrolling",
        "<init>",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/b2;Landroidx/compose/foundation/gestures/u3;ZZ)V",
        "",
        "rc",
        "()V",
        "qc",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "p",
        "Lkotlin/jvm/functions/Function0;",
        "q",
        "Landroidx/compose/foundation/lazy/layout/b2;",
        "r",
        "Landroidx/compose/foundation/gestures/u3;",
        "s",
        "Z",
        "t",
        "Landroidx/compose/ui/semantics/p;",
        "u",
        "Landroidx/compose/ui/semantics/p;",
        "scrollAxisRange",
        "Lkotlin/Function1;",
        "",
        "",
        "v",
        "Lkotlin/jvm/functions/Function1;",
        "indexForKeyMapping",
        "w",
        "scrollToIndexAction",
        "pc",
        "()Z",
        "isVertical",
        "Landroidx/compose/ui/semantics/d;",
        "nc",
        "()Landroidx/compose/ui/semantics/d;",
        "collectionInfo",
        "Ib",
        "shouldAutoInvalidate",
        "foundation"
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
        "SMAP\nLazyLayoutSemantics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutSemantics.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,269:1\n1#2:270\n97#3,4:271\n*S KotlinDebug\n*F\n+ 1 LazyLayoutSemantics.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode\n*L\n209#1:271,4\n*E\n"
    }
.end annotation


# instance fields
.field private p:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/foundation/lazy/layout/t0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private q:Landroidx/compose/foundation/lazy/layout/b2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private r:Landroidx/compose/foundation/gestures/u3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private s:Z

.field private t:Z

.field private u:Landroidx/compose/ui/semantics/p;

.field private final v:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private w:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/b2;Landroidx/compose/foundation/gestures/u3;ZZ)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/lazy/layout/b2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/foundation/lazy/layout/t0;",
            ">;",
            "Landroidx/compose/foundation/lazy/layout/b2;",
            "Landroidx/compose/foundation/gestures/u3;",
            "ZZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/j2;->p:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/j2;->q:Landroidx/compose/foundation/lazy/layout/b2;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/layout/j2;->r:Landroidx/compose/foundation/gestures/u3;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/lazy/layout/j2;->s:Z

    .line 12
    iput-boolean p5, p0, Landroidx/compose/foundation/lazy/layout/j2;->t:Z

    .line 14
    new-instance p1, Landroidx/compose/foundation/lazy/layout/e2;

    .line 16
    invoke-direct {p1, p0}, Landroidx/compose/foundation/lazy/layout/e2;-><init>(Landroidx/compose/foundation/lazy/layout/j2;)V

    .line 19
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/j2;->v:Lkotlin/jvm/functions/Function1;

    .line 21
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/j2;->rc()V

    .line 24
    return-void
.end method

.method public static synthetic gc(Landroidx/compose/foundation/lazy/layout/j2;I)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/layout/j2;->uc(Landroidx/compose/foundation/lazy/layout/j2;I)Z

    .line 4
    const/4 p0, 0x1

    .line 5
    return p0
.end method

.method public static synthetic hc(Landroidx/compose/foundation/lazy/layout/j2;)Ljava/lang/Float;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/lazy/layout/j2;->mc(Landroidx/compose/foundation/lazy/layout/j2;)Ljava/lang/Float;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static ic(Landroidx/compose/foundation/lazy/layout/j2;)F
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/j2;->q:Landroidx/compose/foundation/lazy/layout/b2;

    .line 3
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/b2;->d()F

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static jc(Landroidx/compose/foundation/lazy/layout/j2;)F
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/j2;->q:Landroidx/compose/foundation/lazy/layout/b2;

    .line 3
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/b2;->b()F

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static synthetic kc(Landroidx/compose/foundation/lazy/layout/j2;Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/layout/j2;->oc(Landroidx/compose/foundation/lazy/layout/j2;Ljava/lang/Object;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic lc(Landroidx/compose/foundation/lazy/layout/j2;)Landroidx/compose/foundation/lazy/layout/b2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/j2;->q:Landroidx/compose/foundation/lazy/layout/b2;

    .line 3
    return-object p0
.end method

.method private static final mc(Landroidx/compose/foundation/lazy/layout/j2;)Ljava/lang/Float;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/j2;->q:Landroidx/compose/foundation/lazy/layout/b2;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/b2;->f()I

    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/j2;->q:Landroidx/compose/foundation/lazy/layout/b2;

    .line 9
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/b2;->a()I

    .line 12
    move-result p0

    .line 13
    sub-int/2addr v0, p0

    .line 14
    int-to-float p0, v0

    .line 15
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private final nc()Landroidx/compose/ui/semantics/d;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/j2;->q:Landroidx/compose/foundation/lazy/layout/b2;

    .line 3
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/b2;->e()Landroidx/compose/ui/semantics/d;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private static final oc(Landroidx/compose/foundation/lazy/layout/j2;Ljava/lang/Object;)I
    .locals 3

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/j2;->p:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/compose/foundation/lazy/layout/t0;

    .line 9
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/t0;->a()I

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-ge v1, v0, :cond_1

    .line 16
    invoke-interface {p0, v1}, Landroidx/compose/foundation/lazy/layout/t0;->g0(I)Ljava/lang/Object;

    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 26
    return v1

    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 p0, -0x1

    .line 31
    return p0
.end method

.method private final pc()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/j2;->r:Landroidx/compose/foundation/gestures/u3;

    .line 3
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method private final rc()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/semantics/p;

    .line 3
    new-instance v1, Landroidx/compose/foundation/lazy/layout/f2;

    .line 5
    invoke-direct {v1, p0}, Landroidx/compose/foundation/lazy/layout/f2;-><init>(Landroidx/compose/foundation/lazy/layout/j2;)V

    .line 8
    new-instance v2, Landroidx/compose/foundation/lazy/layout/g2;

    .line 10
    invoke-direct {v2, p0}, Landroidx/compose/foundation/lazy/layout/g2;-><init>(Landroidx/compose/foundation/lazy/layout/j2;)V

    .line 13
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/layout/j2;->t:Z

    .line 15
    invoke-direct {v0, v1, v2, v3}, Landroidx/compose/ui/semantics/p;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Z)V

    .line 18
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/j2;->u:Landroidx/compose/ui/semantics/p;

    .line 20
    iget-boolean v0, p0, Landroidx/compose/foundation/lazy/layout/j2;->s:Z

    .line 22
    if-eqz v0, :cond_0

    .line 24
    new-instance v0, Landroidx/compose/foundation/lazy/layout/h2;

    .line 26
    invoke-direct {v0, p0}, Landroidx/compose/foundation/lazy/layout/h2;-><init>(Landroidx/compose/foundation/lazy/layout/j2;)V

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v0, 0x0

    .line 31
    :goto_0
    iput-object v0, p0, Landroidx/compose/foundation/lazy/layout/j2;->w:Lkotlin/jvm/functions/Function1;

    .line 33
    return-void
.end method

.method private static final sc(Landroidx/compose/foundation/lazy/layout/j2;)F
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/j2;->q:Landroidx/compose/foundation/lazy/layout/b2;

    .line 3
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/b2;->b()F

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static final tc(Landroidx/compose/foundation/lazy/layout/j2;)F
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/lazy/layout/j2;->q:Landroidx/compose/foundation/lazy/layout/b2;

    .line 3
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/layout/b2;->d()F

    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method private static final uc(Landroidx/compose/foundation/lazy/layout/j2;I)Z
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/j2;->p:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/lazy/layout/t0;

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ltz p1, :cond_0

    .line 12
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/t0;->a()I

    .line 15
    move-result v2

    .line 16
    if-ge p1, v2, :cond_0

    .line 18
    move v2, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v2, 0x0

    .line 21
    :goto_0
    if-nez v2, :cond_1

    .line 23
    const-string v2, "Can\'t scroll to index "

    .line 25
    const-string v3, ", it is out of bounds [0, "

    .line 27
    invoke-static {v2, p1, v3}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    move-result-object v2

    .line 31
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/t0;->a()I

    .line 34
    move-result v0

    .line 35
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    const/16 v0, 0x29

    .line 40
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 50
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->Bb()Lkotlinx/coroutines/r0;

    .line 53
    move-result-object v2

    .line 54
    new-instance v5, Landroidx/compose/foundation/lazy/layout/j2$a;

    .line 56
    const/4 v0, 0x0

    .line 57
    invoke-direct {v5, p0, p1, v0}, Landroidx/compose/foundation/lazy/layout/j2$a;-><init>(Landroidx/compose/foundation/lazy/layout/j2;ILkotlin/coroutines/Continuation;)V

    .line 60
    const/4 v6, 0x3

    .line 61
    const/4 v7, 0x0

    .line 62
    const/4 v3, 0x0

    .line 63
    const/4 v4, 0x0

    .line 64
    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 67
    return v1
.end method


# virtual methods
.method public Ib()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final qc(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/b2;Landroidx/compose/foundation/gestures/u3;ZZ)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/lazy/layout/b2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/foundation/lazy/layout/t0;",
            ">;",
            "Landroidx/compose/foundation/lazy/layout/b2;",
            "Landroidx/compose/foundation/gestures/u3;",
            "ZZ)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/j2;->p:Lkotlin/jvm/functions/Function0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/j2;->q:Landroidx/compose/foundation/lazy/layout/b2;

    .line 5
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/j2;->r:Landroidx/compose/foundation/gestures/u3;

    .line 7
    if-eq p1, p3, :cond_0

    .line 9
    iput-object p3, p0, Landroidx/compose/foundation/lazy/layout/j2;->r:Landroidx/compose/foundation/gestures/u3;

    .line 11
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->i1()V

    .line 18
    :cond_0
    iget-boolean p1, p0, Landroidx/compose/foundation/lazy/layout/j2;->s:Z

    .line 20
    if-ne p1, p4, :cond_2

    .line 22
    iget-boolean p1, p0, Landroidx/compose/foundation/lazy/layout/j2;->t:Z

    .line 24
    if-eq p1, p5, :cond_1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-void

    .line 28
    :cond_2
    :goto_0
    iput-boolean p4, p0, Landroidx/compose/foundation/lazy/layout/j2;->s:Z

    .line 30
    iput-boolean p5, p0, Landroidx/compose/foundation/lazy/layout/j2;->t:Z

    .line 32
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/j2;->rc()V

    .line 35
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Landroidx/compose/ui/node/l0;->i1()V

    .line 42
    return-void
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->m2(Landroidx/compose/ui/semantics/k0;Z)V

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/j2;->v:Lkotlin/jvm/functions/Function1;

    .line 7
    invoke-static {p1, v1}, Landroidx/compose/ui/semantics/h0;->E0(Landroidx/compose/ui/semantics/k0;Lkotlin/jvm/functions/Function1;)V

    .line 10
    invoke-direct {p0}, Landroidx/compose/foundation/lazy/layout/j2;->pc()Z

    .line 13
    move-result v1

    .line 14
    const-string v2, "scrollAxisRange"

    .line 16
    const/4 v3, 0x0

    .line 17
    if-eqz v1, :cond_1

    .line 19
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/j2;->u:Landroidx/compose/ui/semantics/p;

    .line 21
    if-eqz v1, :cond_0

    .line 23
    invoke-static {p1, v1}, Landroidx/compose/ui/semantics/h0;->o2(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/semantics/p;)V

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 30
    throw v3

    .line 31
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/j2;->u:Landroidx/compose/ui/semantics/p;

    .line 33
    if-eqz v1, :cond_3

    .line 35
    invoke-static {p1, v1}, Landroidx/compose/ui/semantics/h0;->K1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/semantics/p;)V

    .line 38
    :goto_0
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/j2;->w:Lkotlin/jvm/functions/Function1;

    .line 40
    if-eqz v1, :cond_2

    .line 42
    invoke-static {p1, v3, v1, v0, v3}, Landroidx/compose/ui/semantics/h0;->x1(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 45
    :cond_2
    new-instance v1, Landroidx/compose/foundation/lazy/layout/i2;

    .line 47
    invoke-direct {v1, p0}, Landroidx/compose/foundation/lazy/layout/i2;-><init>(Landroidx/compose/foundation/lazy/layout/j2;)V

    .line 50
    invoke-static {p1, v3, v1, v0, v3}, Landroidx/compose/ui/semantics/h0;->e0(Landroidx/compose/ui/semantics/k0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 53
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/j2;->q:Landroidx/compose/foundation/lazy/layout/b2;

    .line 55
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/layout/b2;->e()Landroidx/compose/ui/semantics/d;

    .line 58
    move-result-object v0

    .line 59
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->z1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/semantics/d;)V

    .line 62
    return-void

    .line 63
    :cond_3
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 66
    throw v3
.end method
