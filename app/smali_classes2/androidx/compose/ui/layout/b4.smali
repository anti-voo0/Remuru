.class public final Landroidx/compose/ui/layout/b4;
.super Ljava/lang/Object;
.source "WindowInsetsRulers.android.kt"

# interfaces
.implements Landroidx/compose/ui/layout/w2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWindowInsetsRulers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/WindowWindowInsetsAnimationValues\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n*L\n1#1,477:1\n85#2:478\n117#2,2:479\n85#2:481\n117#2,2:482\n80#3:484\n113#3,2:485\n80#3:490\n113#3,2:491\n79#4:487\n112#4,2:488\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/WindowWindowInsetsAnimationValues\n*L\n60#1:478\n60#1:479,2\n61#1:481\n61#1:482,2\n62#1:484\n62#1:485,2\n64#1:490\n64#1:491,2\n63#1:487\n63#1:488,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0010\u0007\n\u0002\u0008\u0007\n\u0002\u0010\t\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R+\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000b\"\u0004\u0008\u000c\u0010\rR+\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\t\u001a\u0004\u0008\u000e\u0010\u000b\"\u0004\u0008\u000f\u0010\rR+\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00118V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R+\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00198V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010\u001a\u001a\u0004\u0008\u0008\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR+\u0010\"\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00118V@VX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010\u0013\u001a\u0004\u0008 \u0010\u0015\"\u0004\u0008!\u0010\u0017R\u001a\u0010(\u001a\u00020#8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u001a\u0010*\u001a\u00020#8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008)\u0010%\u001a\u0004\u0008\u0012\u0010\'R\"\u0010/\u001a\u00020+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008,\u0010-\u001a\u0004\u0008\u001f\u0010\u001b\"\u0004\u0008.\u0010\u001dR\"\u00101\u001a\u00020+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010-\u001a\u0004\u0008$\u0010\u001b\"\u0004\u00080\u0010\u001dR\"\u00103\u001a\u00020+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010-\u001a\u0004\u0008)\u0010\u001b\"\u0004\u00082\u0010\u001dR\"\u00105\u001a\u00020+8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u0010-\u001a\u0004\u0008,\u0010\u001b\"\u0004\u00084\u0010\u001d\u00a8\u00066"
    }
    d2 = {
        "Landroidx/compose/ui/layout/b4;",
        "Landroidx/compose/ui/layout/w2;",
        "",
        "name",
        "<init>",
        "(Ljava/lang/String;)V",
        "",
        "<set-?>",
        "a",
        "Landroidx/compose/runtime/e5;",
        "isVisible",
        "()Z",
        "q",
        "(Z)V",
        "b",
        "j",
        "isAnimating",
        "",
        "c",
        "Landroidx/compose/runtime/b5;",
        "d",
        "()F",
        "m",
        "(F)V",
        "fraction",
        "",
        "Landroidx/compose/runtime/d5;",
        "()J",
        "l",
        "(J)V",
        "durationMillis",
        "e",
        "getAlpha",
        "i",
        "alpha",
        "Landroidx/compose/ui/layout/x2;",
        "f",
        "Landroidx/compose/ui/layout/x2;",
        "getSource",
        "()Landroidx/compose/ui/layout/x2;",
        "source",
        "g",
        "target",
        "Landroidx/compose/ui/layout/r3;",
        "h",
        "J",
        "k",
        "current",
        "n",
        "maximum",
        "o",
        "sourceValueInsets",
        "p",
        "targetValueInsets",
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
        "SMAP\nWindowInsetsRulers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/WindowWindowInsetsAnimationValues\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n*L\n1#1,477:1\n85#2:478\n117#2,2:479\n85#2:481\n117#2,2:482\n80#3:484\n113#3,2:485\n80#3:490\n113#3,2:491\n79#4:487\n112#4,2:488\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/WindowWindowInsetsAnimationValues\n*L\n60#1:478\n60#1:479,2\n61#1:481\n61#1:482,2\n62#1:484\n62#1:485,2\n64#1:490\n64#1:491,2\n63#1:487\n63#1:488,2\n*E\n"
    }
.end annotation


# static fields
.field public static final l:I = 0x8


# instance fields
.field private final a:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/d5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/ui/layout/x2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/ui/layout/x2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:J

.field private i:J

.field private j:J

.field private k:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-static {v0, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Landroidx/compose/ui/layout/b4;->a:Landroidx/compose/runtime/e5;

    .line 14
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 16
    invoke-static {v0, v1, v2, v1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Landroidx/compose/ui/layout/b4;->b:Landroidx/compose/runtime/e5;

    .line 22
    const/4 v0, 0x0

    .line 23
    invoke-static {v0}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Landroidx/compose/ui/layout/b4;->c:Landroidx/compose/runtime/b5;

    .line 29
    const-wide/16 v0, 0x0

    .line 31
    invoke-static {v0, v1}, Landroidx/compose/runtime/e8;->b(J)Landroidx/compose/runtime/d5;

    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, Landroidx/compose/ui/layout/b4;->d:Landroidx/compose/runtime/d5;

    .line 37
    const/high16 v0, 0x3f800000    # 1.0f

    .line 39
    invoke-static {v0}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    .line 42
    move-result-object v0

    .line 43
    iput-object v0, p0, Landroidx/compose/ui/layout/b4;->e:Landroidx/compose/runtime/b5;

    .line 45
    const-string v0, " source"

    .line 47
    invoke-static {p1, v0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    move-result-object v0

    .line 51
    new-instance v1, Landroidx/compose/ui/layout/y2;

    .line 53
    invoke-direct {v1, v0}, Landroidx/compose/ui/layout/y2;-><init>(Ljava/lang/String;)V

    .line 56
    iput-object v1, p0, Landroidx/compose/ui/layout/b4;->f:Landroidx/compose/ui/layout/x2;

    .line 58
    const-string v0, " target"

    .line 60
    invoke-static {p1, v0}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 63
    move-result-object p1

    .line 64
    new-instance v0, Landroidx/compose/ui/layout/y2;

    .line 66
    invoke-direct {v0, p1}, Landroidx/compose/ui/layout/y2;-><init>(Ljava/lang/String;)V

    .line 69
    iput-object v0, p0, Landroidx/compose/ui/layout/b4;->g:Landroidx/compose/ui/layout/x2;

    .line 71
    invoke-static {}, Landroidx/compose/ui/layout/s3;->c()J

    .line 74
    move-result-wide v0

    .line 75
    iput-wide v0, p0, Landroidx/compose/ui/layout/b4;->h:J

    .line 77
    invoke-static {}, Landroidx/compose/ui/layout/s3;->c()J

    .line 80
    move-result-wide v0

    .line 81
    iput-wide v0, p0, Landroidx/compose/ui/layout/b4;->i:J

    .line 83
    invoke-static {}, Landroidx/compose/ui/layout/s3;->c()J

    .line 86
    move-result-wide v0

    .line 87
    iput-wide v0, p0, Landroidx/compose/ui/layout/b4;->j:J

    .line 89
    invoke-static {}, Landroidx/compose/ui/layout/s3;->c()J

    .line 92
    move-result-wide v0

    .line 93
    iput-wide v0, p0, Landroidx/compose/ui/layout/b4;->k:J

    .line 95
    return-void
.end method


# virtual methods
.method public a()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/b4;->d:Landroidx/compose/runtime/d5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/z3;->j()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/b4;->b:Landroidx/compose/runtime/e5;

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

.method public c()Landroidx/compose/ui/layout/x2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/b4;->g:Landroidx/compose/ui/layout/x2;

    .line 3
    return-object v0
.end method

.method public d()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/b4;->c:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/layout/b4;->h:J

    .line 3
    return-wide v0
.end method

.method public final f()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/layout/b4;->i:J

    .line 3
    return-wide v0
.end method

.method public final g()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/layout/b4;->j:J

    .line 3
    return-wide v0
.end method

.method public getAlpha()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/b4;->e:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getSource()Landroidx/compose/ui/layout/x2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/b4;->f:Landroidx/compose/ui/layout/x2;

    .line 3
    return-object v0
.end method

.method public final h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/ui/layout/b4;->k:J

    .line 3
    return-wide v0
.end method

.method public i(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/b4;->e:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public isVisible()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/b4;->a:Landroidx/compose/runtime/e5;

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

.method public j(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/b4;->b:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final k(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/layout/b4;->h:J

    .line 3
    return-void
.end method

.method public l(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/b4;->d:Landroidx/compose/runtime/d5;

    .line 3
    invoke-interface {v0, p1, p2}, Landroidx/compose/runtime/d5;->U(J)V

    .line 6
    return-void
.end method

.method public m(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/b4;->c:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method public final n(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/layout/b4;->i:J

    .line 3
    return-void
.end method

.method public final o(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/layout/b4;->j:J

    .line 3
    return-void
.end method

.method public final p(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/ui/layout/b4;->k:J

    .line 3
    return-void
.end method

.method public q(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/b4;->a:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method
