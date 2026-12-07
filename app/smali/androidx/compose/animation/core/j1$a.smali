.class public final Landroidx/compose/animation/core/j1$a;
.super Ljava/lang/Object;
.source "InfiniteTransition.kt"

# interfaces
.implements Landroidx/compose/runtime/d9;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/animation/core/j1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "V:",
        "Landroidx/compose/animation/core/v;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/compose/runtime/d9<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,345:1\n85#2:346\n117#2,2:347\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState\n*L\n79#1:346\n79#1:347,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008!\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u000c\u0008\u0086\u0004\u0018\u0000*\u0004\u0008\u0000\u0010\u0001*\u0008\u0008\u0001\u0010\u0003*\u00020\u00022\u0008\u0012\u0004\u0012\u00028\u00000\u0004BC\u0008\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00002\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00000\tH\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0017R\"\u0010\u0005\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010\u001a\u001a\u0004\u0008 \u0010\u001c\"\u0004\u0008!\u0010\u001eR#\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%R\u0017\u0010\u000c\u001a\u00020\u000b8\u0006\u00a2\u0006\u000c\n\u0004\u0008&\u0010\'\u001a\u0004\u0008(\u0010)R+\u0010/\u001a\u00028\u00002\u0006\u0010*\u001a\u00028\u00008V@PX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008+\u0010,\u001a\u0004\u0008-\u0010\u001c\"\u0004\u0008.\u0010\u001eR0\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00000\t2\u000c\u0010/\u001a\u0008\u0012\u0004\u0012\u00028\u00000\t8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u00080\u00101\u001a\u0004\u00082\u00103RB\u0010:\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001042\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001048\u0006@@X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u00085\u00106\u001a\u0004\u0008\"\u00107\"\u0004\u00088\u00109R\"\u0010A\u001a\u00020;8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008<\u0010\u0014\u001a\u0004\u0008=\u0010>\"\u0004\u0008?\u0010@R\u0016\u0010C\u001a\u00020;8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008B\u0010\u0014R\u0016\u0010F\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008D\u0010E\u00a8\u0006G"
    }
    d2 = {
        "Landroidx/compose/animation/core/j1$a;",
        "T",
        "Landroidx/compose/animation/core/v;",
        "V",
        "Landroidx/compose/runtime/d9;",
        "initialValue",
        "targetValue",
        "Landroidx/compose/animation/core/b4;",
        "typeConverter",
        "Landroidx/compose/animation/core/n;",
        "animationSpec",
        "",
        "label",
        "<init>",
        "(Landroidx/compose/animation/core/j1;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/b4;Landroidx/compose/animation/core/n;Ljava/lang/String;)V",
        "",
        "h0",
        "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/n;)V",
        "",
        "playTimeNanos",
        "Z",
        "(J)V",
        "g0",
        "()V",
        "a0",
        "a",
        "Ljava/lang/Object;",
        "z",
        "()Ljava/lang/Object;",
        "d0",
        "(Ljava/lang/Object;)V",
        "b",
        "Q",
        "e0",
        "c",
        "Landroidx/compose/animation/core/b4;",
        "X",
        "()Landroidx/compose/animation/core/b4;",
        "d",
        "Ljava/lang/String;",
        "M",
        "()Ljava/lang/String;",
        "<set-?>",
        "e",
        "Landroidx/compose/runtime/e5;",
        "getValue",
        "f0",
        "value",
        "f",
        "Landroidx/compose/animation/core/n;",
        "w",
        "()Landroidx/compose/animation/core/n;",
        "Landroidx/compose/animation/core/i3;",
        "g",
        "Landroidx/compose/animation/core/i3;",
        "()Landroidx/compose/animation/core/i3;",
        "b0",
        "(Landroidx/compose/animation/core/i3;)V",
        "animation",
        "",
        "h",
        "Y",
        "()Z",
        "c0",
        "(Z)V",
        "isFinished",
        "i",
        "startOnTheNextFrame",
        "j",
        "J",
        "playTimeNanosOffset",
        "animation-core"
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
        "SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,345:1\n85#2:346\n117#2,2:347\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState\n*L\n79#1:346\n79#1:347,2\n*E\n"
    }
.end annotation


# instance fields
.field private a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private final c:Landroidx/compose/animation/core/b4;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/b4<",
            "TT;TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Landroidx/compose/animation/core/i3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/i3<",
            "TT;TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Z

.field private i:Z

.field private j:J

.field final synthetic k:Landroidx/compose/animation/core/j1;


# direct methods
.method public constructor <init>(Landroidx/compose/animation/core/j1;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/b4;Landroidx/compose/animation/core/n;Ljava/lang/String;)V
    .locals 8
    .param p3    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/animation/core/b4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;",
            "Landroidx/compose/animation/core/b4<",
            "TT;TV;>;",
            "Landroidx/compose/animation/core/n<",
            "TT;>;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/j1$a;->k:Landroidx/compose/animation/core/j1;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/core/j1$a;->a:Ljava/lang/Object;

    .line 8
    iput-object p3, p0, Landroidx/compose/animation/core/j1$a;->b:Ljava/lang/Object;

    .line 10
    iput-object p4, p0, Landroidx/compose/animation/core/j1$a;->c:Landroidx/compose/animation/core/b4;

    .line 12
    iput-object p6, p0, Landroidx/compose/animation/core/j1$a;->d:Ljava/lang/String;

    .line 14
    const/4 p1, 0x0

    .line 15
    const/4 p3, 0x2

    .line 16
    invoke-static {p2, p1, p3, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Landroidx/compose/animation/core/j1$a;->e:Landroidx/compose/runtime/e5;

    .line 22
    iput-object p5, p0, Landroidx/compose/animation/core/j1$a;->f:Landroidx/compose/animation/core/n;

    .line 24
    new-instance v0, Landroidx/compose/animation/core/i3;

    .line 26
    iget-object v3, p0, Landroidx/compose/animation/core/j1$a;->a:Ljava/lang/Object;

    .line 28
    iget-object v4, p0, Landroidx/compose/animation/core/j1$a;->b:Ljava/lang/Object;

    .line 30
    const/16 v6, 0x10

    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    move-object v2, p4

    .line 35
    move-object v1, p5

    .line 36
    invoke-direct/range {v0 .. v7}, Landroidx/compose/animation/core/i3;-><init>(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/v;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 39
    iput-object v0, p0, Landroidx/compose/animation/core/j1$a;->g:Landroidx/compose/animation/core/i3;

    .line 41
    return-void
.end method


# virtual methods
.method public final M()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/j1$a;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final Q()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/j1$a;->b:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final X()Landroidx/compose/animation/core/b4;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/b4<",
            "TT;TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/j1$a;->c:Landroidx/compose/animation/core/b4;

    .line 3
    return-object v0
.end method

.method public final Y()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/animation/core/j1$a;->h:Z

    .line 3
    return v0
.end method

.method public final Z(J)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/j1$a;->k:Landroidx/compose/animation/core/j1;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Landroidx/compose/animation/core/j1;->e(Landroidx/compose/animation/core/j1;Z)V

    .line 7
    iget-boolean v0, p0, Landroidx/compose/animation/core/j1$a;->i:Z

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iput-boolean v1, p0, Landroidx/compose/animation/core/j1$a;->i:Z

    .line 13
    iput-wide p1, p0, Landroidx/compose/animation/core/j1$a;->j:J

    .line 15
    :cond_0
    iget-wide v0, p0, Landroidx/compose/animation/core/j1$a;->j:J

    .line 17
    sub-long/2addr p1, v0

    .line 18
    iget-object v0, p0, Landroidx/compose/animation/core/j1$a;->g:Landroidx/compose/animation/core/i3;

    .line 20
    invoke-virtual {v0, p1, p2}, Landroidx/compose/animation/core/i3;->g(J)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {p0, v0}, Landroidx/compose/animation/core/j1$a;->f0(Ljava/lang/Object;)V

    .line 27
    iget-object v0, p0, Landroidx/compose/animation/core/j1$a;->g:Landroidx/compose/animation/core/i3;

    .line 29
    invoke-interface {v0, p1, p2}, Landroidx/compose/animation/core/g;->d(J)Z

    .line 32
    move-result p1

    .line 33
    iput-boolean p1, p0, Landroidx/compose/animation/core/j1$a;->h:Z

    .line 35
    return-void
.end method

.method public final a0()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/animation/core/j1$a;->i:Z

    .line 4
    return-void
.end method

.method public final b0(Landroidx/compose/animation/core/i3;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/core/i3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/i3<",
            "TT;TV;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/j1$a;->g:Landroidx/compose/animation/core/i3;

    .line 3
    return-void
.end method

.method public final c()Landroidx/compose/animation/core/i3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/i3<",
            "TT;TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/j1$a;->g:Landroidx/compose/animation/core/i3;

    .line 3
    return-object v0
.end method

.method public final c0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/animation/core/j1$a;->h:Z

    .line 3
    return-void
.end method

.method public final d0(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/j1$a;->a:Ljava/lang/Object;

    .line 3
    return-void
.end method

.method public final e0(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/j1$a;->b:Ljava/lang/Object;

    .line 3
    return-void
.end method

.method public f0(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/j1$a;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public final g0()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/j1$a;->g:Landroidx/compose/animation/core/i3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/core/i3;->c()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0, v0}, Landroidx/compose/animation/core/j1$a;->f0(Ljava/lang/Object;)V

    .line 10
    const/4 v0, 0x1

    .line 11
    iput-boolean v0, p0, Landroidx/compose/animation/core/j1$a;->i:Z

    .line 13
    return-void
.end method

.method public getValue()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/j1$a;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final h0(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/n;)V
    .locals 8
    .param p3    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;TT;",
            "Landroidx/compose/animation/core/n<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/j1$a;->a:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/core/j1$a;->b:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, Landroidx/compose/animation/core/j1$a;->f:Landroidx/compose/animation/core/n;

    .line 7
    new-instance v0, Landroidx/compose/animation/core/i3;

    .line 9
    iget-object v2, p0, Landroidx/compose/animation/core/j1$a;->c:Landroidx/compose/animation/core/b4;

    .line 11
    const/16 v6, 0x10

    .line 13
    const/4 v7, 0x0

    .line 14
    const/4 v5, 0x0

    .line 15
    move-object v3, p1

    .line 16
    move-object v4, p2

    .line 17
    move-object v1, p3

    .line 18
    invoke-direct/range {v0 .. v7}, Landroidx/compose/animation/core/i3;-><init>(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/v;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 21
    iput-object v0, p0, Landroidx/compose/animation/core/j1$a;->g:Landroidx/compose/animation/core/i3;

    .line 23
    iget-object p1, p0, Landroidx/compose/animation/core/j1$a;->k:Landroidx/compose/animation/core/j1;

    .line 25
    const/4 p2, 0x1

    .line 26
    invoke-static {p1, p2}, Landroidx/compose/animation/core/j1;->e(Landroidx/compose/animation/core/j1;Z)V

    .line 29
    const/4 p1, 0x0

    .line 30
    iput-boolean p1, p0, Landroidx/compose/animation/core/j1$a;->h:Z

    .line 32
    iput-boolean p2, p0, Landroidx/compose/animation/core/j1$a;->i:Z

    .line 34
    return-void
.end method

.method public final w()Landroidx/compose/animation/core/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/animation/core/n<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/j1$a;->f:Landroidx/compose/animation/core/n;

    .line 3
    return-object v0
.end method

.method public final z()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/j1$a;->a:Ljava/lang/Object;

    .line 3
    return-object v0
.end method
