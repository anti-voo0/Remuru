.class public final Landroidx/compose/ui/platform/r2;
.super Ljava/lang/Object;
.source "LayerMatrixCache.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLayerMatrixCache.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayerMatrixCache.android.kt\nandroidx/compose/ui/platform/LayerMatrixCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008\u0001\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u0002B?\u00126\u0010\n\u001a2\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u0006\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u0008\u0012\u0004\u0012\u00020\t0\u0003\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\t\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0006\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001d\u0010\u001cRD\u0010\n\u001a2\u0012\u0013\u0012\u00118\u0000\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u0006\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u0008\u0012\u0004\u0012\u00020\t0\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010!R\u0016\u0010#\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010!R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010%R\u0016\u0010\'\u001a\u00020$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010%R\u0016\u0010(\u001a\u00020$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010%R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010%\u00a8\u0006*"
    }
    d2 = {
        "Landroidx/compose/ui/platform/r2;",
        "T",
        "",
        "Lkotlin/Function2;",
        "Lkotlin/ParameterName;",
        "name",
        "target",
        "Landroid/graphics/Matrix;",
        "matrix",
        "",
        "getMatrix",
        "<init>",
        "(Lkotlin/jvm/functions/Function2;)V",
        "h",
        "()V",
        "c",
        "Landroidx/compose/ui/graphics/v3;",
        "b",
        "(Ljava/lang/Object;)[F",
        "a",
        "Lo0/e;",
        "rect",
        "d",
        "(Ljava/lang/Object;Lo0/e;)V",
        "f",
        "Lo0/g;",
        "offset",
        "e",
        "(Ljava/lang/Object;J)J",
        "g",
        "Lkotlin/jvm/functions/Function2;",
        "Landroid/graphics/Matrix;",
        "androidMatrixCache",
        "[F",
        "matrixCache",
        "inverseMatrixCache",
        "",
        "Z",
        "isDirty",
        "isInverseDirty",
        "isInverseValid",
        "isIdentity",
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
        "SMAP\nLayerMatrixCache.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayerMatrixCache.android.kt\nandroidx/compose/ui/platform/LayerMatrixCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"
    }
.end annotation


# static fields
.field public static final i:I = 0x8


# instance fields
.field private final a:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "TT;",
            "Landroid/graphics/Matrix;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroid/graphics/Matrix;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private c:[F
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:[F
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Z

.field private f:Z

.field private g:Z

.field private h:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function2;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-TT;-",
            "Landroid/graphics/Matrix;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/r2;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    const/4 p1, 0x0

    .line 7
    const/4 v0, 0x1

    .line 8
    invoke-static {p1, v0, p1}, Landroidx/compose/ui/graphics/v3;->c([FILkotlin/jvm/internal/DefaultConstructorMarker;)[F

    .line 11
    move-result-object v1

    .line 12
    iput-object v1, p0, Landroidx/compose/ui/platform/r2;->c:[F

    .line 14
    invoke-static {p1, v0, p1}, Landroidx/compose/ui/graphics/v3;->c([FILkotlin/jvm/internal/DefaultConstructorMarker;)[F

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Landroidx/compose/ui/platform/r2;->d:[F

    .line 20
    iput-boolean v0, p0, Landroidx/compose/ui/platform/r2;->g:Z

    .line 22
    iput-boolean v0, p0, Landroidx/compose/ui/platform/r2;->h:Z

    .line 24
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)[F
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)[F"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/r2;->d:[F

    .line 3
    iget-boolean v1, p0, Landroidx/compose/ui/platform/r2;->f:Z

    .line 5
    if-eqz v1, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/r2;->b(Ljava/lang/Object;)[F

    .line 10
    move-result-object p1

    .line 11
    invoke-static {p1, v0}, Landroidx/compose/ui/platform/p2;->a([F[F)Z

    .line 14
    move-result p1

    .line 15
    iput-boolean p1, p0, Landroidx/compose/ui/platform/r2;->g:Z

    .line 17
    const/4 p1, 0x0

    .line 18
    iput-boolean p1, p0, Landroidx/compose/ui/platform/r2;->f:Z

    .line 20
    :cond_0
    iget-boolean p1, p0, Landroidx/compose/ui/platform/r2;->g:Z

    .line 22
    if-eqz p1, :cond_1

    .line 24
    return-object v0

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    return-object p1
.end method

.method public final b(Ljava/lang/Object;)[F
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)[F"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/r2;->c:[F

    .line 3
    iget-boolean v1, p0, Landroidx/compose/ui/platform/r2;->e:Z

    .line 5
    if-nez v1, :cond_0

    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v1, p0, Landroidx/compose/ui/platform/r2;->b:Landroid/graphics/Matrix;

    .line 10
    if-nez v1, :cond_1

    .line 12
    new-instance v1, Landroid/graphics/Matrix;

    .line 14
    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 17
    iput-object v1, p0, Landroidx/compose/ui/platform/r2;->b:Landroid/graphics/Matrix;

    .line 19
    :cond_1
    iget-object v2, p0, Landroidx/compose/ui/platform/r2;->a:Lkotlin/jvm/functions/Function2;

    .line 21
    invoke-interface {v2, p1, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/s0;->b([FLandroid/graphics/Matrix;)V

    .line 27
    const/4 p1, 0x0

    .line 28
    iput-boolean p1, p0, Landroidx/compose/ui/platform/r2;->e:Z

    .line 30
    invoke-static {v0}, Landroidx/compose/ui/graphics/w3;->b([F)Z

    .line 33
    move-result p1

    .line 34
    iput-boolean p1, p0, Landroidx/compose/ui/platform/r2;->h:Z

    .line 36
    return-object v0
.end method

.method public final c()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/platform/r2;->e:Z

    .line 4
    iput-boolean v0, p0, Landroidx/compose/ui/platform/r2;->f:Z

    .line 6
    return-void
.end method

.method public final d(Ljava/lang/Object;Lo0/e;)V
    .locals 1
    .param p2    # Lo0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lo0/e;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/r2;->b(Ljava/lang/Object;)[F

    .line 4
    move-result-object p1

    .line 5
    iget-boolean v0, p0, Landroidx/compose/ui/platform/r2;->h:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-static {p1, p2}, Landroidx/compose/ui/graphics/v3;->l([FLo0/e;)V

    .line 12
    :cond_0
    return-void
.end method

.method public final e(Ljava/lang/Object;J)J
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;J)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/r2;->b(Ljava/lang/Object;)[F

    .line 4
    move-result-object p1

    .line 5
    iget-boolean v0, p0, Landroidx/compose/ui/platform/r2;->h:Z

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-static {p1, p2, p3}, Landroidx/compose/ui/graphics/v3;->j([FJ)J

    .line 12
    move-result-wide p1

    .line 13
    return-wide p1

    .line 14
    :cond_0
    return-wide p2
.end method

.method public final f(Ljava/lang/Object;Lo0/e;)V
    .locals 1
    .param p2    # Lo0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lo0/e;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/r2;->a(Ljava/lang/Object;)[F

    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p2, p1, p1, p1, p1}, Lo0/e;->B(FFFF)V

    .line 11
    return-void

    .line 12
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/ui/platform/r2;->h:Z

    .line 14
    if-nez v0, :cond_1

    .line 16
    invoke-static {p1, p2}, Landroidx/compose/ui/graphics/v3;->l([FLo0/e;)V

    .line 19
    :cond_1
    return-void
.end method

.method public final g(Ljava/lang/Object;J)J
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;J)J"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/r2;->a(Ljava/lang/Object;)[F

    .line 4
    move-result-object p1

    .line 5
    if-nez p1, :cond_0

    .line 7
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->a()J

    .line 15
    move-result-wide p1

    .line 16
    return-wide p1

    .line 17
    :cond_0
    iget-boolean v0, p0, Landroidx/compose/ui/platform/r2;->h:Z

    .line 19
    if-nez v0, :cond_1

    .line 21
    invoke-static {p1, p2, p3}, Landroidx/compose/ui/graphics/v3;->j([FJ)J

    .line 24
    move-result-wide p1

    .line 25
    return-wide p1

    .line 26
    :cond_1
    return-wide p2
.end method

.method public final h()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/platform/r2;->e:Z

    .line 4
    iput-boolean v0, p0, Landroidx/compose/ui/platform/r2;->f:Z

    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Landroidx/compose/ui/platform/r2;->h:Z

    .line 9
    iput-boolean v0, p0, Landroidx/compose/ui/platform/r2;->g:Z

    .line 11
    iget-object v0, p0, Landroidx/compose/ui/platform/r2;->c:[F

    .line 13
    invoke-static {v0}, Landroidx/compose/ui/graphics/v3;->m([F)V

    .line 16
    iget-object v0, p0, Landroidx/compose/ui/platform/r2;->d:[F

    .line 18
    invoke-static {v0}, Landroidx/compose/ui/graphics/v3;->m([F)V

    .line 21
    return-void
.end method
