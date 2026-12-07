.class public final Landroidx/compose/material/ripple/b;
.super Landroidx/compose/material/ripple/s;
.source "Ripple.android.kt"

# interfaces
.implements Landroidx/compose/runtime/f7;
.implements Landroidx/compose/material/ripple/o;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRipple.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/AndroidRippleIndicationInstance\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,362:1\n85#2:363\n117#2,2:364\n85#2:366\n117#2,2:367\n132#3:369\n256#4:370\n1#5:371\n*S KotlinDebug\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/AndroidRippleIndicationInstance\n*L\n215#1:363\n215#1:364,2\n223#1:366\n223#1:367,2\n244#1:369\n258#1:370\n*E\n"
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "Replaced by the new RippleNode implementation"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B;\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008\u0012\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u0008\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0011*\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\"\u0010\u0013J\u000f\u0010#\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008#\u0010\u0013J\u000f\u0010$\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008$\u0010\u0013J\u000f\u0010%\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008%\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010\'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010(R\u001a\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R\u001a\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010*R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010.R/\u00107\u001a\u0004\u0018\u0001002\u0008\u00101\u001a\u0004\u0018\u0001008B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\"\u00102\u001a\u0004\u00083\u00104\"\u0004\u00085\u00106R+\u0010<\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00048B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00088\u00102\u001a\u0004\u00088\u00109\"\u0004\u0008:\u0010;R\u0016\u0010?\u001a\u00020=8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010>R\u0016\u0010B\u001a\u00020@8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u0010AR\u001a\u0010F\u001a\u0008\u0012\u0004\u0012\u00020\u00110C8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010E\u00a8\u0006G"
    }
    d2 = {
        "Landroidx/compose/material/ripple/b;",
        "Landroidx/compose/material/ripple/s;",
        "Landroidx/compose/runtime/f7;",
        "Landroidx/compose/material/ripple/o;",
        "",
        "bounded",
        "Landroidx/compose/ui/unit/i;",
        "radius",
        "Landroidx/compose/runtime/d9;",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Landroidx/compose/material/ripple/l;",
        "rippleAlpha",
        "Landroid/view/ViewGroup;",
        "view",
        "<init>",
        "(ZFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroid/view/ViewGroup;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "",
        "i",
        "()V",
        "Landroidx/compose/material/ripple/RippleContainer;",
        "l",
        "()Landroidx/compose/material/ripple/RippleContainer;",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "a",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "Landroidx/compose/foundation/interaction/l$b;",
        "interaction",
        "Lkotlinx/coroutines/r0;",
        "scope",
        "c",
        "(Landroidx/compose/foundation/interaction/l$b;Lkotlinx/coroutines/r0;)V",
        "e",
        "(Landroidx/compose/foundation/interaction/l$b;)V",
        "j",
        "w",
        "q",
        "X9",
        "d",
        "Z",
        "F",
        "f",
        "Landroidx/compose/runtime/d9;",
        "g",
        "h",
        "Landroid/view/ViewGroup;",
        "Landroidx/compose/material/ripple/RippleContainer;",
        "rippleContainer",
        "Landroidx/compose/material/ripple/RippleHostView;",
        "<set-?>",
        "Landroidx/compose/runtime/e5;",
        "m",
        "()Landroidx/compose/material/ripple/RippleHostView;",
        "p",
        "(Landroidx/compose/material/ripple/RippleHostView;)V",
        "rippleHostView",
        "k",
        "()Z",
        "o",
        "(Z)V",
        "invalidateTick",
        "Lo0/n;",
        "J",
        "rippleSize",
        "",
        "I",
        "rippleRadius",
        "Lkotlin/Function0;",
        "n",
        "Lkotlin/jvm/functions/Function0;",
        "onInvalidateRipple",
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
        "SMAP\nRipple.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/AndroidRippleIndicationInstance\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,362:1\n85#2:363\n117#2,2:364\n85#2:366\n117#2,2:367\n132#3:369\n256#4:370\n1#5:371\n*S KotlinDebug\n*F\n+ 1 Ripple.android.kt\nandroidx/compose/material/ripple/AndroidRippleIndicationInstance\n*L\n215#1:363\n215#1:364,2\n223#1:366\n223#1:367,2\n244#1:369\n258#1:370\n*E\n"
    }
.end annotation


# static fields
.field public static final o:I = 0x8


# instance fields
.field private final d:Z

.field private final e:F

.field private final f:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/material/ripple/l;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroid/view/ViewGroup;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Landroidx/compose/material/ripple/RippleContainer;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final j:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private l:J

.field private m:I

.field private final n:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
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

.method private constructor <init>(ZFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroid/view/ViewGroup;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZF",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/material/ripple/l;",
            ">;",
            "Landroid/view/ViewGroup;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0, p1, p4}, Landroidx/compose/material/ripple/s;-><init>(ZLandroidx/compose/runtime/d9;)V

    .line 3
    iput-boolean p1, p0, Landroidx/compose/material/ripple/b;->d:Z

    .line 4
    iput p2, p0, Landroidx/compose/material/ripple/b;->e:F

    .line 5
    iput-object p3, p0, Landroidx/compose/material/ripple/b;->f:Landroidx/compose/runtime/d9;

    .line 6
    iput-object p4, p0, Landroidx/compose/material/ripple/b;->g:Landroidx/compose/runtime/d9;

    .line 7
    iput-object p5, p0, Landroidx/compose/material/ripple/b;->h:Landroid/view/ViewGroup;

    const/4 p1, 0x0

    const/4 p2, 0x2

    .line 8
    invoke-static {p1, p1, p2, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p3

    iput-object p3, p0, Landroidx/compose/material/ripple/b;->j:Landroidx/compose/runtime/e5;

    .line 9
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p3, p1, p2, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material/ripple/b;->k:Landroidx/compose/runtime/e5;

    .line 10
    sget-object p1, Lo0/n;->b:Lo0/n$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {}, Lo0/n;->b()J

    move-result-wide p1

    .line 12
    iput-wide p1, p0, Landroidx/compose/material/ripple/b;->l:J

    const/4 p1, -0x1

    .line 13
    iput p1, p0, Landroidx/compose/material/ripple/b;->m:I

    .line 14
    new-instance p1, Landroidx/compose/material/ripple/a;

    invoke-direct {p1, p0}, Landroidx/compose/material/ripple/a;-><init>(Landroidx/compose/material/ripple/b;)V

    iput-object p1, p0, Landroidx/compose/material/ripple/b;->n:Lkotlin/jvm/functions/Function0;

    return-void
.end method

.method public synthetic constructor <init>(ZFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroid/view/ViewGroup;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/material/ripple/b;-><init>(ZFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroid/view/ViewGroup;)V

    return-void
.end method

.method public static synthetic h(Landroidx/compose/material/ripple/b;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material/ripple/b;->n(Landroidx/compose/material/ripple/b;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final i()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/b;->i:Landroidx/compose/material/ripple/RippleContainer;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p0}, Landroidx/compose/material/ripple/RippleContainer;->a(Landroidx/compose/material/ripple/o;)V

    .line 8
    :cond_0
    return-void
.end method

.method private final k()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/b;->k:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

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

.method private final l()Landroidx/compose/material/ripple/RippleContainer;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/b;->i:Landroidx/compose/material/ripple/RippleContainer;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    return-object v0

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/compose/material/ripple/b;->h:Landroid/view/ViewGroup;

    .line 11
    invoke-static {v0}, Landroidx/compose/material/ripple/y;->a(Landroid/view/ViewGroup;)Landroidx/compose/material/ripple/RippleContainer;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/compose/material/ripple/b;->i:Landroidx/compose/material/ripple/RippleContainer;

    .line 17
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 20
    return-object v0
.end method

.method private final m()Landroidx/compose/material/ripple/RippleHostView;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/b;->j:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/material/ripple/RippleHostView;

    .line 9
    return-object v0
.end method

.method private static final n(Landroidx/compose/material/ripple/b;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material/ripple/b;->k()Z

    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 7
    invoke-direct {p0, v0}, Landroidx/compose/material/ripple/b;->o(Z)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private final o(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/b;->k:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final p(Landroidx/compose/material/ripple/RippleHostView;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/ripple/b;->j:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method


# virtual methods
.method public X9()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/material/ripple/b;->p(Landroidx/compose/material/ripple/RippleHostView;)V

    .line 5
    return-void
.end method

.method public a(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 8
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 4
    move-result-wide v0

    .line 5
    iput-wide v0, p0, Landroidx/compose/material/ripple/b;->l:J

    .line 7
    iget v0, p0, Landroidx/compose/material/ripple/b;->e:F

    .line 9
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget-boolean v0, p0, Landroidx/compose/material/ripple/b;->d:Z

    .line 17
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 20
    move-result-wide v1

    .line 21
    invoke-static {p1, v0, v1, v2}, Landroidx/compose/material/ripple/n;->a(Landroidx/compose/ui/unit/e;ZJ)F

    .line 24
    move-result v0

    .line 25
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 28
    move-result v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget v0, p0, Landroidx/compose/material/ripple/b;->e:F

    .line 32
    invoke-interface {p1, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 35
    move-result v0

    .line 36
    :goto_0
    iput v0, p0, Landroidx/compose/material/ripple/b;->m:I

    .line 38
    iget-object v0, p0, Landroidx/compose/material/ripple/b;->f:Landroidx/compose/runtime/d9;

    .line 40
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroidx/compose/ui/graphics/h2;

    .line 46
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 49
    move-result-wide v5

    .line 50
    iget-object v0, p0, Landroidx/compose/material/ripple/b;->g:Landroidx/compose/runtime/d9;

    .line 52
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Landroidx/compose/material/ripple/l;

    .line 58
    invoke-virtual {v0}, Landroidx/compose/material/ripple/l;->d()F

    .line 61
    move-result v7

    .line 62
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 65
    iget v0, p0, Landroidx/compose/material/ripple/b;->e:F

    .line 67
    invoke-virtual {p0, p1, v0, v5, v6}, Landroidx/compose/material/ripple/s;->d(Landroidx/compose/ui/graphics/drawscope/f;FJ)V

    .line 70
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 73
    move-result-object v0

    .line 74
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 77
    move-result-object v0

    .line 78
    invoke-direct {p0}, Landroidx/compose/material/ripple/b;->k()Z

    .line 81
    invoke-direct {p0}, Landroidx/compose/material/ripple/b;->m()Landroidx/compose/material/ripple/RippleHostView;

    .line 84
    move-result-object v1

    .line 85
    if-eqz v1, :cond_1

    .line 87
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 90
    move-result-wide v2

    .line 91
    iget v4, p0, Landroidx/compose/material/ripple/b;->m:I

    .line 93
    invoke-virtual/range {v1 .. v7}, Landroidx/compose/material/ripple/RippleHostView;->f(JIJF)V

    .line 96
    invoke-static {v0}, Landroidx/compose/ui/graphics/h0;->e(Landroidx/compose/ui/graphics/z1;)Landroid/graphics/Canvas;

    .line 99
    move-result-object p1

    .line 100
    invoke-virtual {v1, p1}, Landroidx/compose/material/ripple/RippleHostView;->draw(Landroid/graphics/Canvas;)V

    .line 103
    :cond_1
    return-void
.end method

.method public c(Landroidx/compose/foundation/interaction/l$b;Lkotlinx/coroutines/r0;)V
    .locals 10
    .param p1    # Landroidx/compose/foundation/interaction/l$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material/ripple/b;->l()Landroidx/compose/material/ripple/RippleContainer;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2, p0}, Landroidx/compose/material/ripple/RippleContainer;->b(Landroidx/compose/material/ripple/o;)Landroidx/compose/material/ripple/RippleHostView;

    .line 8
    move-result-object v0

    .line 9
    iget-boolean v2, p0, Landroidx/compose/material/ripple/b;->d:Z

    .line 11
    iget-wide v3, p0, Landroidx/compose/material/ripple/b;->l:J

    .line 13
    iget v5, p0, Landroidx/compose/material/ripple/b;->m:I

    .line 15
    iget-object p2, p0, Landroidx/compose/material/ripple/b;->f:Landroidx/compose/runtime/d9;

    .line 17
    invoke-interface {p2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Landroidx/compose/ui/graphics/h2;

    .line 23
    invoke-virtual {p2}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 26
    move-result-wide v6

    .line 27
    iget-object p2, p0, Landroidx/compose/material/ripple/b;->g:Landroidx/compose/runtime/d9;

    .line 29
    invoke-interface {p2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Landroidx/compose/material/ripple/l;

    .line 35
    invoke-virtual {p2}, Landroidx/compose/material/ripple/l;->d()F

    .line 38
    move-result v8

    .line 39
    iget-object v9, p0, Landroidx/compose/material/ripple/b;->n:Lkotlin/jvm/functions/Function0;

    .line 41
    move-object v1, p1

    .line 42
    invoke-virtual/range {v0 .. v9}, Landroidx/compose/material/ripple/RippleHostView;->b(Landroidx/compose/foundation/interaction/l$b;ZJIJFLkotlin/jvm/functions/Function0;)V

    .line 45
    invoke-direct {p0, v0}, Landroidx/compose/material/ripple/b;->p(Landroidx/compose/material/ripple/RippleHostView;)V

    .line 48
    return-void
.end method

.method public e(Landroidx/compose/foundation/interaction/l$b;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/interaction/l$b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material/ripple/b;->m()Landroidx/compose/material/ripple/RippleHostView;

    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    invoke-virtual {p1}, Landroidx/compose/material/ripple/RippleHostView;->e()V

    .line 10
    :cond_0
    return-void
.end method

.method public j()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public q()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material/ripple/b;->i()V

    .line 4
    return-void
.end method

.method public w()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material/ripple/b;->i()V

    .line 4
    return-void
.end method
