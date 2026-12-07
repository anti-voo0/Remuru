.class public final Landroidx/compose/animation/n;
.super Ljava/lang/Object;
.source "AnimatedContent.kt"

# interfaces
.implements Landroidx/compose/animation/m;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/animation/n$a;,
        Landroidx/compose/animation/n$b;,
        Landroidx/compose/animation/n$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/compose/animation/m<",
        "TS;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,959:1\n1#2:960\n85#3:961\n117#3,2:962\n85#3:976\n117#3,2:977\n1047#4,6:964\n1047#4,6:970\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl\n*L\n547#1:961\n547#1:962,2\n559#1:976\n559#1:977,2\n559#1:964,6\n572#1:970,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u000b\n\u0002\u0008\r\u0008\u0001\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0002:\u0003+/%B\'\u0008\u0000\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001e\u0010\u0014\u001a\u00020\u0011*\u00020\u00112\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0004\u00a2\u0006\u0004\u0008\u0014\u0010\u0015JH\u0010!\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00162\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u00182!\u0010\u001f\u001a\u001d\u0012\u0013\u0012\u00110\u001b\u00a2\u0006\u000c\u0008\u001c\u0012\u0008\u0008\u001d\u0012\u0004\u0008\u0008(\u001e\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016\u00a2\u0006\u0004\u0008!\u0010\"JH\u0010%\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u00162\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\u00182!\u0010#\u001a\u001d\u0012\u0013\u0012\u00110\u001b\u00a2\u0006\u000c\u0008\u001c\u0012\u0008\u0008\u001d\u0012\u0004\u0008\u0008(\u001e\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010)\u001a\u00020(2\u0006\u0010\'\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008)\u0010*R \u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010.R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102\"\u0004\u00083\u00104R\"\u0010\u0008\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008%\u00105\u001a\u0004\u00086\u00107\"\u0004\u00088\u00109R+\u0010A\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000b8@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008;\u0010<\u001a\u0004\u0008=\u0010>\"\u0004\u0008?\u0010@R,\u0010H\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000b0C0B8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008D\u0010E\u001a\u0004\u0008F\u0010GR*\u0010O\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010C8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008I\u0010J\u001a\u0004\u0008K\u0010L\"\u0004\u0008M\u0010NR\u0018\u0010S\u001a\u00020P*\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Q\u0010RR\u0018\u0010U\u001a\u00020P*\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008T\u0010RR\u0014\u0010\r\u001a\u00020\u000b8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008V\u0010>R\u0014\u0010Y\u001a\u00028\u00008VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008W\u0010XR\u0014\u0010[\u001a\u00028\u00008VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008Z\u0010X\u00a8\u0006]\u00b2\u0006\u000e\u0010\\\u001a\u00020P8\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Landroidx/compose/animation/n;",
        "S",
        "Landroidx/compose/animation/m;",
        "Landroidx/compose/animation/core/n3;",
        "transition",
        "Landroidx/compose/ui/e;",
        "contentAlignment",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "<init>",
        "(Landroidx/compose/animation/core/n3;Landroidx/compose/ui/e;Landroidx/compose/ui/unit/x;)V",
        "Landroidx/compose/ui/unit/v;",
        "fullSize",
        "currentSize",
        "Landroidx/compose/ui/unit/r;",
        "o",
        "(JJ)J",
        "Landroidx/compose/animation/f0;",
        "Landroidx/compose/animation/l2;",
        "sizeTransform",
        "k",
        "(Landroidx/compose/animation/f0;Landroidx/compose/animation/l2;)Landroidx/compose/animation/f0;",
        "Landroidx/compose/animation/m$a;",
        "towards",
        "Landroidx/compose/animation/core/z0;",
        "animationSpec",
        "Lkotlin/Function1;",
        "",
        "Lkotlin/ParameterName;",
        "name",
        "offsetForFullSlide",
        "initialOffset",
        "Landroidx/compose/animation/n0;",
        "h",
        "(ILandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;",
        "targetOffset",
        "Landroidx/compose/animation/p0;",
        "c",
        "(ILandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;",
        "contentTransform",
        "Landroidx/compose/ui/g0;",
        "p",
        "(Landroidx/compose/animation/f0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;",
        "a",
        "Landroidx/compose/animation/core/n3;",
        "x",
        "()Landroidx/compose/animation/core/n3;",
        "b",
        "Landroidx/compose/ui/e;",
        "g",
        "()Landroidx/compose/ui/e;",
        "B",
        "(Landroidx/compose/ui/e;)V",
        "Landroidx/compose/ui/unit/x;",
        "u",
        "()Landroidx/compose/ui/unit/x;",
        "C",
        "(Landroidx/compose/ui/unit/x;)V",
        "<set-?>",
        "d",
        "Landroidx/compose/runtime/e5;",
        "v",
        "()J",
        "D",
        "(J)V",
        "measuredSize",
        "Landroidx/collection/r2;",
        "Landroidx/compose/runtime/d9;",
        "e",
        "Landroidx/collection/r2;",
        "w",
        "()Landroidx/collection/r2;",
        "targetSizeMap",
        "f",
        "Landroidx/compose/runtime/d9;",
        "s",
        "()Landroidx/compose/runtime/d9;",
        "A",
        "(Landroidx/compose/runtime/d9;)V",
        "animatedSize",
        "",
        "y",
        "(I)Z",
        "isLeft",
        "z",
        "isRight",
        "t",
        "l",
        "()Ljava/lang/Object;",
        "initialState",
        "j",
        "targetState",
        "shouldAnimateSize",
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
        "SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,959:1\n1#2:960\n85#3:961\n117#3,2:962\n85#3:976\n117#3,2:977\n1047#4,6:964\n1047#4,6:970\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl\n*L\n547#1:961\n547#1:962,2\n559#1:976\n559#1:977,2\n559#1:964,6\n572#1:970,6\n*E\n"
    }
.end annotation


# static fields
.field public static final g:I = 0x8


# instance fields
.field private final a:Landroidx/compose/animation/core/n3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n3<",
            "TS;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/ui/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Landroidx/compose/ui/unit/x;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "TS;",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/unit/v;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/unit/v;",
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

.method public constructor <init>(Landroidx/compose/animation/core/n3;Landroidx/compose/ui/e;Landroidx/compose/ui/unit/x;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "TS;>;",
            "Landroidx/compose/ui/e;",
            "Landroidx/compose/ui/unit/x;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/n;->a:Landroidx/compose/animation/core/n3;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/n;->b:Landroidx/compose/ui/e;

    .line 8
    iput-object p3, p0, Landroidx/compose/animation/n;->c:Landroidx/compose/ui/unit/x;

    .line 10
    sget-object p1, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/unit/v;->a()J

    .line 18
    move-result-wide p1

    .line 19
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 22
    move-result-object p1

    .line 23
    const/4 p2, 0x2

    .line 24
    const/4 p3, 0x0

    .line 25
    invoke-static {p1, p3, p2, p3}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Landroidx/compose/animation/n;->d:Landroidx/compose/runtime/e5;

    .line 31
    invoke-static {}, Landroidx/collection/i3;->u()Landroidx/collection/r2;

    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Landroidx/compose/animation/n;->e:Landroidx/collection/r2;

    .line 37
    return-void
.end method

.method public static final synthetic m(Landroidx/compose/animation/n;JJ)J
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/animation/n;->o(JJ)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final synthetic n(Landroidx/compose/animation/n;)J
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/animation/n;->t()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method private final o(JJ)J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n;->b:Landroidx/compose/ui/e;

    .line 3
    sget-object v5, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 5
    move-wide v1, p1

    .line 6
    move-wide v3, p3

    .line 7
    invoke-interface/range {v0 .. v5}, Landroidx/compose/ui/e;->a(JJLandroidx/compose/ui/unit/x;)J

    .line 10
    move-result-wide p1

    .line 11
    return-wide p1
.end method

.method private static final q(Landroidx/compose/runtime/e5;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Boolean;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final r(Landroidx/compose/runtime/e5;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 8
    return-void
.end method

.method private final t()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n;->f:Landroidx/compose/runtime/d9;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Landroidx/compose/ui/unit/v;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/unit/v;->q()J

    .line 14
    move-result-wide v0

    .line 15
    return-wide v0

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/animation/n;->v()J

    .line 19
    move-result-wide v0

    .line 20
    return-wide v0
.end method

.method private final y(I)Z
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/m$a;->b:Landroidx/compose/animation/m$a$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/animation/m$a;->c()I

    .line 9
    move-result v1

    .line 10
    if-ne p1, v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/animation/m$a;->e()I

    .line 19
    move-result v1

    .line 20
    if-ne p1, v1, :cond_1

    .line 22
    iget-object v1, p0, Landroidx/compose/animation/n;->c:Landroidx/compose/ui/unit/x;

    .line 24
    sget-object v2, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 26
    if-eq v1, v2, :cond_2

    .line 28
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {}, Landroidx/compose/animation/m$a;->b()I

    .line 34
    move-result v0

    .line 35
    if-ne p1, v0, :cond_3

    .line 37
    iget-object p1, p0, Landroidx/compose/animation/n;->c:Landroidx/compose/ui/unit/x;

    .line 39
    sget-object v0, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 41
    if-ne p1, v0, :cond_3

    .line 43
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_3
    const/4 p1, 0x0

    .line 46
    return p1
.end method

.method private final z(I)Z
    .locals 3

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/m$a;->b:Landroidx/compose/animation/m$a$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/animation/m$a;->d()I

    .line 9
    move-result v1

    .line 10
    if-ne p1, v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/animation/m$a;->e()I

    .line 19
    move-result v1

    .line 20
    if-ne p1, v1, :cond_1

    .line 22
    iget-object v1, p0, Landroidx/compose/animation/n;->c:Landroidx/compose/ui/unit/x;

    .line 24
    sget-object v2, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 26
    if-eq v1, v2, :cond_2

    .line 28
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {}, Landroidx/compose/animation/m$a;->b()I

    .line 34
    move-result v0

    .line 35
    if-ne p1, v0, :cond_3

    .line 37
    iget-object p1, p0, Landroidx/compose/animation/n;->c:Landroidx/compose/ui/unit/x;

    .line 39
    sget-object v0, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 41
    if-ne p1, v0, :cond_3

    .line 43
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 44
    return p1

    .line 45
    :cond_3
    const/4 p1, 0x0

    .line 46
    return p1
.end method


# virtual methods
.method public final A(Landroidx/compose/runtime/d9;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/d9;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/unit/v;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/n;->f:Landroidx/compose/runtime/d9;

    .line 3
    return-void
.end method

.method public B(Landroidx/compose/ui/e;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/n;->b:Landroidx/compose/ui/e;

    .line 3
    return-void
.end method

.method public final C(Landroidx/compose/ui/unit/x;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/n;->c:Landroidx/compose/ui/unit/x;

    .line 3
    return-void
.end method

.method public final D(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/v;->b(J)Landroidx/compose/ui/unit/v;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public c(ILandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;
    .locals 2
    .param p2    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/animation/p0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/n;->y(I)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance p1, Landroidx/compose/animation/n$h;

    .line 9
    invoke-direct {p1, p0, p3}, Landroidx/compose/animation/n$h;-><init>(Landroidx/compose/animation/n;Lkotlin/jvm/functions/Function1;)V

    .line 12
    invoke-static {p2, p1}, Landroidx/compose/animation/l0;->M(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/animation/n;->z(I)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    new-instance p1, Landroidx/compose/animation/n$i;

    .line 25
    invoke-direct {p1, p0, p3}, Landroidx/compose/animation/n$i;-><init>(Landroidx/compose/animation/n;Lkotlin/jvm/functions/Function1;)V

    .line 28
    invoke-static {p2, p1}, Landroidx/compose/animation/l0;->M(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_1
    sget-object v0, Landroidx/compose/animation/m$a;->b:Landroidx/compose/animation/m$a$a;

    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/animation/m$a;->f()I

    .line 41
    move-result v1

    .line 42
    if-ne p1, v1, :cond_2

    .line 44
    new-instance p1, Landroidx/compose/animation/n$j;

    .line 46
    invoke-direct {p1, p0, p3}, Landroidx/compose/animation/n$j;-><init>(Landroidx/compose/animation/n;Lkotlin/jvm/functions/Function1;)V

    .line 49
    invoke-static {p2, p1}, Landroidx/compose/animation/l0;->O(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    invoke-static {}, Landroidx/compose/animation/m$a;->a()I

    .line 60
    move-result v0

    .line 61
    if-ne p1, v0, :cond_3

    .line 63
    new-instance p1, Landroidx/compose/animation/n$k;

    .line 65
    invoke-direct {p1, p0, p3}, Landroidx/compose/animation/n$k;-><init>(Landroidx/compose/animation/n;Lkotlin/jvm/functions/Function1;)V

    .line 68
    invoke-static {p2, p1}, Landroidx/compose/animation/l0;->O(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/p0;

    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :cond_3
    sget-object p1, Landroidx/compose/animation/p0;->a:Landroidx/compose/animation/p0$a;

    .line 75
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    invoke-static {}, Landroidx/compose/animation/p0;->b()Landroidx/compose/animation/p0;

    .line 81
    move-result-object p1

    .line 82
    return-object p1
.end method

.method public g()Landroidx/compose/ui/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n;->b:Landroidx/compose/ui/e;

    .line 3
    return-object v0
.end method

.method public h(ILandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;
    .locals 2
    .param p2    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroidx/compose/animation/n0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/n;->y(I)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance p1, Landroidx/compose/animation/n$d;

    .line 9
    invoke-direct {p1, p3, p0}, Landroidx/compose/animation/n$d;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/n;)V

    .line 12
    invoke-static {p2, p1}, Landroidx/compose/animation/l0;->G(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1

    .line 17
    :cond_0
    invoke-direct {p0, p1}, Landroidx/compose/animation/n;->z(I)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    new-instance p1, Landroidx/compose/animation/n$e;

    .line 25
    invoke-direct {p1, p3, p0}, Landroidx/compose/animation/n$e;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/n;)V

    .line 28
    invoke-static {p2, p1}, Landroidx/compose/animation/l0;->G(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_1
    sget-object v0, Landroidx/compose/animation/m$a;->b:Landroidx/compose/animation/m$a$a;

    .line 35
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/animation/m$a;->f()I

    .line 41
    move-result v1

    .line 42
    if-ne p1, v1, :cond_2

    .line 44
    new-instance p1, Landroidx/compose/animation/n$f;

    .line 46
    invoke-direct {p1, p3, p0}, Landroidx/compose/animation/n$f;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/n;)V

    .line 49
    invoke-static {p2, p1}, Landroidx/compose/animation/l0;->I(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    invoke-static {}, Landroidx/compose/animation/m$a;->a()I

    .line 60
    move-result v0

    .line 61
    if-ne p1, v0, :cond_3

    .line 63
    new-instance p1, Landroidx/compose/animation/n$g;

    .line 65
    invoke-direct {p1, p3, p0}, Landroidx/compose/animation/n$g;-><init>(Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/n;)V

    .line 68
    invoke-static {p2, p1}, Landroidx/compose/animation/l0;->I(Landroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/n0;

    .line 71
    move-result-object p1

    .line 72
    return-object p1

    .line 73
    :cond_3
    sget-object p1, Landroidx/compose/animation/n0;->a:Landroidx/compose/animation/n0$a;

    .line 75
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    invoke-static {}, Landroidx/compose/animation/n0;->a()Landroidx/compose/animation/n0;

    .line 81
    move-result-object p1

    .line 82
    return-object p1
.end method

.method public j()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TS;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n;->a:Landroidx/compose/animation/core/n3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->w()Landroidx/compose/animation/core/n3$b;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/animation/core/n3$b;->j()Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public k(Landroidx/compose/animation/f0;Landroidx/compose/animation/l2;)Landroidx/compose/animation/f0;
    .locals 0
    .param p1    # Landroidx/compose/animation/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/l2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1, p2}, Landroidx/compose/animation/f0;->e(Landroidx/compose/animation/l2;)V

    .line 4
    return-object p1
.end method

.method public l()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TS;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n;->a:Landroidx/compose/animation/core/n3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->w()Landroidx/compose/animation/core/n3$b;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/animation/core/n3$b;->l()Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final p(Landroidx/compose/animation/f0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 6
    .param p1    # Landroidx/compose/animation/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x71fb
        key = 0x59699de
        startOffset = 0x6c9f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.animation.AnimatedContentTransitionScopeImpl.createSizeAnimationModifier (AnimatedContent.kt:557)"

    .line 9
    const v1, 0x59699de

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-interface {p2, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 19
    move-result p3

    .line 20
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x0

    .line 25
    if-nez p3, :cond_1

    .line 27
    sget-object p3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 29
    invoke-virtual {p3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 32
    move-result-object p3

    .line 33
    if-ne v0, p3, :cond_2

    .line 35
    :cond_1
    sget-object p3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 37
    const/4 v0, 0x2

    .line 38
    invoke-static {p3, v1, v0, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 41
    move-result-object v0

    .line 42
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 45
    :cond_2
    check-cast v0, Landroidx/compose/runtime/e5;

    .line 47
    invoke-virtual {p1}, Landroidx/compose/animation/f0;->b()Landroidx/compose/animation/l2;

    .line 50
    move-result-object p1

    .line 51
    const/4 p3, 0x0

    .line 52
    invoke-static {p1, p2, p3}, Landroidx/compose/runtime/t8;->w(Ljava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 55
    move-result-object p1

    .line 56
    iget-object v2, p0, Landroidx/compose/animation/n;->a:Landroidx/compose/animation/core/n3;

    .line 58
    invoke-virtual {v2}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 61
    move-result-object v2

    .line 62
    iget-object v3, p0, Landroidx/compose/animation/n;->a:Landroidx/compose/animation/core/n3;

    .line 64
    invoke-virtual {v3}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 67
    move-result-object v3

    .line 68
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 71
    move-result v2

    .line 72
    if-eqz v2, :cond_3

    .line 74
    invoke-static {v0, p3}, Landroidx/compose/animation/n;->r(Landroidx/compose/runtime/e5;Z)V

    .line 77
    goto :goto_0

    .line 78
    :cond_3
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 81
    move-result-object p3

    .line 82
    if-eqz p3, :cond_4

    .line 84
    const/4 p3, 0x1

    .line 85
    invoke-static {v0, p3}, Landroidx/compose/animation/n;->r(Landroidx/compose/runtime/e5;Z)V

    .line 88
    :cond_4
    :goto_0
    invoke-static {v0}, Landroidx/compose/animation/n;->q(Landroidx/compose/runtime/e5;)Z

    .line 91
    move-result p3

    .line 92
    if-eqz p3, :cond_8

    .line 94
    const p3, 0x50a652f9

    .line 97
    invoke-interface {p2, p3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 100
    iget-object v0, p0, Landroidx/compose/animation/n;->a:Landroidx/compose/animation/core/n3;

    .line 102
    sget-object p3, Landroidx/compose/ui/unit/v;->b:Landroidx/compose/ui/unit/v$a;

    .line 104
    invoke-static {p3}, Landroidx/compose/animation/core/v4;->O(Landroidx/compose/ui/unit/v$a;)Landroidx/compose/animation/core/b4;

    .line 107
    move-result-object v1

    .line 108
    const/4 v5, 0x2

    .line 109
    const/4 v2, 0x0

    .line 110
    const/4 v4, 0x0

    .line 111
    move-object v3, p2

    .line 112
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/y3;->z(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/compose/animation/core/n3$a;

    .line 115
    move-result-object v1

    .line 116
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 119
    move-result p2

    .line 120
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 123
    move-result-object p3

    .line 124
    if-nez p2, :cond_5

    .line 126
    sget-object p2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 128
    invoke-virtual {p2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 131
    move-result-object p2

    .line 132
    if-ne p3, p2, :cond_7

    .line 134
    :cond_5
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 137
    move-result-object p2

    .line 138
    check-cast p2, Landroidx/compose/animation/l2;

    .line 140
    if-eqz p2, :cond_6

    .line 142
    invoke-interface {p2}, Landroidx/compose/animation/l2;->d()Z

    .line 145
    move-result p2

    .line 146
    if-nez p2, :cond_6

    .line 148
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 150
    :goto_1
    move-object p3, p2

    .line 151
    goto :goto_2

    .line 152
    :cond_6
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 154
    invoke-static {p2}, Landroidx/compose/ui/draw/l;->b(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 157
    move-result-object p2

    .line 158
    goto :goto_1

    .line 159
    :goto_2
    invoke-interface {v3, p3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 162
    :cond_7
    check-cast p3, Landroidx/compose/ui/g0;

    .line 164
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 167
    goto :goto_3

    .line 168
    :cond_8
    move-object v3, p2

    .line 169
    const p2, 0x50aa6233

    .line 172
    invoke-interface {v3, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 175
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 178
    iput-object v1, p0, Landroidx/compose/animation/n;->f:Landroidx/compose/runtime/d9;

    .line 180
    sget-object p3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 182
    :goto_3
    new-instance p2, Landroidx/compose/animation/n$b;

    .line 184
    invoke-direct {p2, v1, p1, p0}, Landroidx/compose/animation/n$b;-><init>(Landroidx/compose/animation/core/n3$a;Landroidx/compose/runtime/d9;Landroidx/compose/animation/n;)V

    .line 187
    invoke-interface {p3, p2}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 190
    move-result-object p1

    .line 191
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 194
    move-result p2

    .line 195
    if-eqz p2, :cond_9

    .line 197
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 200
    :cond_9
    return-object p1
.end method

.method public final s()Landroidx/compose/runtime/d9;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/unit/v;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n;->f:Landroidx/compose/runtime/d9;

    .line 3
    return-object v0
.end method

.method public final u()Landroidx/compose/ui/unit/x;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n;->c:Landroidx/compose/ui/unit/x;

    .line 3
    return-object v0
.end method

.method public final v()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/unit/v;

    .line 9
    invoke-virtual {v0}, Landroidx/compose/ui/unit/v;->q()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final w()Landroidx/collection/r2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/r2<",
            "TS;",
            "Landroidx/compose/runtime/d9<",
            "Landroidx/compose/ui/unit/v;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n;->e:Landroidx/collection/r2;

    .line 3
    return-object v0
.end method

.method public final x()Landroidx/compose/animation/core/n3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n3<",
            "TS;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/n;->a:Landroidx/compose/animation/core/n3;

    .line 3
    return-object v0
.end method
