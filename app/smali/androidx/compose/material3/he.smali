.class public final Landroidx/compose/material3/he;
.super Ljava/lang/Object;
.source "NavigationDrawer.kt"


# annotations
.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/material3/he$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavigationDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/DrawerState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1315:1\n85#2:1316\n117#2,2:1317\n1#3:1319\n*S KotlinDebug\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/DrawerState\n*L\n251#1:1316\n251#1:1317,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008#\u0008\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u001eB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0008\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ0\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\u00022\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J&\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\u00022\u000c\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rH\u0087@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u000c\u001a\u00020\u0002H\u0086@\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0000\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!R(\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\"8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&\"\u0004\u0008\'\u0010(R&\u00101\u001a\u0008\u0012\u0004\u0012\u00020\u00020*8\u0000X\u0080\u0004\u00a2\u0006\u0012\n\u0004\u0008+\u0010,\u0012\u0004\u0008/\u00100\u001a\u0004\u0008-\u0010.R&\u00108\u001a\u0008\u0012\u0004\u0012\u00020\u000e028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u00083\u00104\u0012\u0004\u00087\u00100\u001a\u0004\u00085\u00106R/\u0010?\u001a\u0004\u0018\u00010\t2\u0008\u00109\u001a\u0004\u0018\u00010\t8@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010\u000b\"\u0004\u0008=\u0010>R(\u0010C\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\"8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008@\u0010$\u001a\u0004\u0008A\u0010&\"\u0004\u0008B\u0010(R(\u0010G\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\"8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008D\u0010$\u001a\u0004\u0008E\u0010&\"\u0004\u0008F\u0010(R\u0011\u0010J\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\u0008H\u0010IR\u0011\u0010L\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\u0008K\u0010IR\u0011\u0010O\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008M\u0010NR\u0011\u0010Q\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\u0008P\u0010IR\u0011\u0010\u000c\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008R\u0010NR\u0011\u0010T\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010\u001d\u00a8\u0006U"
    }
    d2 = {
        "Landroidx/compose/material3/he;",
        "",
        "Landroidx/compose/material3/je;",
        "initialValue",
        "Lkotlin/Function1;",
        "",
        "confirmStateChange",
        "<init>",
        "(Landroidx/compose/material3/je;Lkotlin/jvm/functions/Function1;)V",
        "Landroidx/compose/ui/unit/e;",
        "B",
        "()Landroidx/compose/ui/unit/e;",
        "targetValue",
        "Landroidx/compose/animation/core/n;",
        "",
        "animationSpec",
        "velocity",
        "",
        "h",
        "(Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "A",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "k",
        "anim",
        "i",
        "(Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "H",
        "(Landroidx/compose/material3/je;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "C",
        "()F",
        "a",
        "Lkotlin/jvm/functions/Function1;",
        "p",
        "()Lkotlin/jvm/functions/Function1;",
        "Landroidx/compose/animation/core/z0;",
        "b",
        "Landroidx/compose/animation/core/z0;",
        "l",
        "()Landroidx/compose/animation/core/z0;",
        "D",
        "(Landroidx/compose/animation/core/z0;)V",
        "anchoredDraggableMotionSpec",
        "Landroidx/compose/foundation/gestures/y;",
        "c",
        "Landroidx/compose/foundation/gestures/y;",
        "m",
        "()Landroidx/compose/foundation/gestures/y;",
        "n",
        "()V",
        "anchoredDraggableState",
        "Landroidx/compose/runtime/d9;",
        "d",
        "Landroidx/compose/runtime/d9;",
        "t",
        "()Landroidx/compose/runtime/d9;",
        "u",
        "offset",
        "<set-?>",
        "e",
        "Landroidx/compose/runtime/e5;",
        "s",
        "F",
        "(Landroidx/compose/ui/unit/e;)V",
        "density",
        "f",
        "v",
        "G",
        "openDrawerMotionSpec",
        "g",
        "o",
        "E",
        "closeDrawerMotionSpec",
        "z",
        "()Z",
        "isOpen",
        "y",
        "isClosed",
        "r",
        "()Landroidx/compose/material3/je;",
        "currentValue",
        "x",
        "isAnimationRunning",
        "w",
        "q",
        "currentOffset",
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
        "SMAP\nNavigationDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/DrawerState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1315:1\n85#2:1316\n117#2,2:1317\n1#3:1319\n*S KotlinDebug\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/DrawerState\n*L\n251#1:1316\n251#1:1317,2\n*E\n"
    }
.end annotation


# static fields
.field public static final h:Landroidx/compose/material3/he$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final i:I


# instance fields
.field private final a:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/material3/je;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/animation/core/z0;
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

.field private final c:Landroidx/compose/foundation/gestures/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/foundation/gestures/y<",
            "Landroidx/compose/material3/je;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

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
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Landroidx/compose/animation/core/z0;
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


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/he$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/he;->h:Landroidx/compose/material3/he$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/compose/material3/je;Lkotlin/jvm/functions/Function1;)V
    .locals 6
    .param p1    # Landroidx/compose/material3/je;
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
            "Landroidx/compose/material3/je;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/material3/je;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Landroidx/compose/material3/he;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    invoke-static {}, Landroidx/compose/material3/po;->G0()Landroidx/compose/animation/core/a4;

    move-result-object v3

    iput-object v3, p0, Landroidx/compose/material3/he;->b:Landroidx/compose/animation/core/z0;

    .line 4
    sget-object v0, Landroidx/compose/foundation/gestures/c;->a:Landroidx/compose/foundation/gestures/c;

    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/c;->d()Landroidx/compose/animation/core/g0;

    move-result-object v4

    .line 5
    new-instance v1, Landroidx/compose/material3/de;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v2, Landroidx/compose/material3/ee;

    invoke-direct {v2, p0}, Landroidx/compose/material3/ee;-><init>(Landroidx/compose/material3/he;)V

    move-object v0, p1

    move-object v5, p2

    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/k;->j(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/y;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/he;->c:Landroidx/compose/foundation/gestures/y;

    .line 7
    new-instance p1, Landroidx/compose/material3/he$c;

    invoke-direct {p1, p0}, Landroidx/compose/material3/he$c;-><init>(Landroidx/compose/material3/he;)V

    iput-object p1, p0, Landroidx/compose/material3/he;->d:Landroidx/compose/runtime/d9;

    const/4 p1, 0x2

    const/4 p2, 0x0

    .line 8
    invoke-static {p2, p2, p1, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/he;->e:Landroidx/compose/runtime/e5;

    const/4 p1, 0x0

    const/4 v0, 0x1

    .line 9
    invoke-static {p1, v0, p2}, Landroidx/compose/animation/core/o;->p(IILjava/lang/Object;)Landroidx/compose/animation/core/m2;

    move-result-object v1

    iput-object v1, p0, Landroidx/compose/material3/he;->f:Landroidx/compose/animation/core/z0;

    .line 10
    invoke-static {p1, v0, p2}, Landroidx/compose/animation/core/o;->p(IILjava/lang/Object;)Landroidx/compose/animation/core/m2;

    move-result-object p1

    iput-object p1, p0, Landroidx/compose/material3/he;->g:Landroidx/compose/animation/core/z0;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/compose/material3/je;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 11
    new-instance p2, Landroidx/compose/material3/ce;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 12
    :cond_0
    invoke-direct {p0, p1, p2}, Landroidx/compose/material3/he;-><init>(Landroidx/compose/material3/je;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private final B()Landroidx/compose/ui/unit/e;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/he;->s()Landroidx/compose/ui/unit/e;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    const-string v1, "The density on DrawerState ("

    .line 12
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 18
    const-string v1, ") was not set. Did you use DrawerState with the ModalNavigationDrawer or DismissibleNavigationDrawer composables?"

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 29
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    throw v1
.end method

.method public static a(F)F
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/material3/po;->H0()F

    .line 4
    move-result v0

    .line 5
    mul-float/2addr v0, p0

    .line 6
    return v0
.end method

.method public static synthetic b(Landroidx/compose/material3/je;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static synthetic c(Landroidx/compose/material3/he;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/he;->g(Landroidx/compose/material3/he;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final d(Landroidx/compose/material3/je;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static final synthetic e(Landroidx/compose/material3/he;Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/material3/he;->h(Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final f(F)F
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/material3/po;->H0()F

    .line 4
    move-result v0

    .line 5
    mul-float/2addr v0, p0

    .line 6
    return v0
.end method

.method private static final g(Landroidx/compose/material3/he;)F
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/material3/he;->B()Landroidx/compose/ui/unit/e;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {}, Landroidx/compose/material3/po;->I0()F

    .line 8
    move-result v0

    .line 9
    invoke-interface {p0, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method private final h(Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/je;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;F",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/he;->c:Landroidx/compose/foundation/gestures/y;

    .line 3
    new-instance v3, Landroidx/compose/material3/he$b;

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v3, p0, p3, p2, v1}, Landroidx/compose/material3/he$b;-><init>(Landroidx/compose/material3/he;FLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    move-object v1, p1

    .line 13
    move-object v4, p4

    .line 14
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/gestures/y;->o(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object p1

    .line 18
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 20
    if-ne p1, p2, :cond_0

    .line 22
    return-object p1

    .line 23
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p1
.end method

.method static synthetic j(Landroidx/compose/material3/he;Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;FLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 3
    if-eqz p5, :cond_0

    .line 5
    iget-object p3, p0, Landroidx/compose/material3/he;->c:Landroidx/compose/foundation/gestures/y;

    .line 7
    invoke-virtual {p3}, Landroidx/compose/foundation/gestures/y;->z()F

    .line 10
    move-result p3

    .line 11
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/material3/he;->h(Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic n()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic u()V
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        message = "Please access the offset through currentOffset, which returns the value directly instead of wrapping it in a state object."
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "currentOffset"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final A(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v1, Landroidx/compose/material3/je;->Open:Landroidx/compose/material3/je;

    .line 3
    iget-object v2, p0, Landroidx/compose/material3/he;->f:Landroidx/compose/animation/core/z0;

    .line 5
    const/4 v5, 0x4

    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v4, p1

    .line 10
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/he;->j(Landroidx/compose/material3/he;Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;FLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 16
    if-ne p1, v0, :cond_0

    .line 18
    return-object p1

    .line 19
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    return-object p1
.end method

.method public final C()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/he;->c:Landroidx/compose/foundation/gestures/y;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->P()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final D(Landroidx/compose/animation/core/z0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/he;->b:Landroidx/compose/animation/core/z0;

    .line 3
    return-void
.end method

.method public final E(Landroidx/compose/animation/core/z0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/he;->g:Landroidx/compose/animation/core/z0;

    .line 3
    return-void
.end method

.method public final F(Landroidx/compose/ui/unit/e;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/he;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final G(Landroidx/compose/animation/core/z0;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/he;->f:Landroidx/compose/animation/core/z0;

    .line 3
    return-void
.end method

.method public final H(Landroidx/compose/material3/je;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .param p1    # Landroidx/compose/material3/je;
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
            "Landroidx/compose/material3/je;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/he;->c:Landroidx/compose/foundation/gestures/y;

    .line 3
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/gestures/k;->U(Landroidx/compose/foundation/gestures/y;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 9
    if-ne p1, p2, :cond_0

    .line 11
    return-object p1

    .line 12
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p1
.end method

.method public final i(Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p1    # Landroidx/compose/material3/je;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/je;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "This method has been replaced by the open and close methods. The animation spec is now an implementation detail of ModalDrawer."
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v5, 0x4

    .line 2
    const/4 v6, 0x0

    .line 3
    const/4 v3, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-object v2, p2

    .line 7
    move-object v4, p3

    .line 8
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/he;->j(Landroidx/compose/material3/he;Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;FLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 14
    if-ne p1, p2, :cond_0

    .line 16
    return-object p1

    .line 17
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p1
.end method

.method public final k(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p1    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v1, Landroidx/compose/material3/je;->Closed:Landroidx/compose/material3/je;

    .line 3
    iget-object v2, p0, Landroidx/compose/material3/he;->g:Landroidx/compose/animation/core/z0;

    .line 5
    const/4 v5, 0x4

    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    move-object v0, p0

    .line 9
    move-object v4, p1

    .line 10
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/he;->j(Landroidx/compose/material3/he;Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;FLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 16
    if-ne p1, v0, :cond_0

    .line 18
    return-object p1

    .line 19
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    return-object p1
.end method

.method public final l()Landroidx/compose/animation/core/z0;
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
    iget-object v0, p0, Landroidx/compose/material3/he;->b:Landroidx/compose/animation/core/z0;

    .line 3
    return-object v0
.end method

.method public final m()Landroidx/compose/foundation/gestures/y;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/foundation/gestures/y<",
            "Landroidx/compose/material3/je;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/he;->c:Landroidx/compose/foundation/gestures/y;

    .line 3
    return-object v0
.end method

.method public final o()Landroidx/compose/animation/core/z0;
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
    iget-object v0, p0, Landroidx/compose/material3/he;->g:Landroidx/compose/animation/core/z0;

    .line 3
    return-object v0
.end method

.method public final p()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/material3/je;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/he;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final q()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/he;->c:Landroidx/compose/foundation/gestures/y;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->A()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final r()Landroidx/compose/material3/je;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/he;->c:Landroidx/compose/foundation/gestures/y;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->E()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/material3/je;

    .line 9
    return-object v0
.end method

.method public final s()Landroidx/compose/ui/unit/e;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/he;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/unit/e;

    .line 9
    return-object v0
.end method

.method public final t()Landroidx/compose/runtime/d9;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/he;->d:Landroidx/compose/runtime/d9;

    .line 3
    return-object v0
.end method

.method public final v()Landroidx/compose/animation/core/z0;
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
    iget-object v0, p0, Landroidx/compose/material3/he;->f:Landroidx/compose/animation/core/z0;

    .line 3
    return-object v0
.end method

.method public final w()Landroidx/compose/material3/je;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/he;->c:Landroidx/compose/foundation/gestures/y;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->H()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/material3/je;

    .line 9
    return-object v0
.end method

.method public final x()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/he;->c:Landroidx/compose/foundation/gestures/y;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/y;->L()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final y()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/he;->r()Landroidx/compose/material3/je;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/material3/je;->Closed:Landroidx/compose/material3/je;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public final z()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/he;->r()Landroidx/compose/material3/je;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Landroidx/compose/material3/je;->Open:Landroidx/compose/material3/je;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method
