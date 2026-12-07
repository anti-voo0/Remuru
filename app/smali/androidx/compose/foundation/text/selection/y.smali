.class public final Landroidx/compose/foundation/text/selection/y;
.super Ljava/lang/Object;
.source "MultiWidgetSelectionDelegate.kt"

# interfaces
.implements Landroidx/compose/foundation/text/selection/t0;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMultiWidgetSelectionDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiWidgetSelectionDelegate.kt\nandroidx/compose/foundation/text/selection/MultiWidgetSelectionDelegate\n+ 2 Synchronization.android.kt\nandroidx/compose/foundation/platform/Synchronization_androidKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,366:1\n26#2:367\n32#2:368\n59#3:369\n59#3:371\n90#4:370\n90#4:372\n278#5:373\n*S KotlinDebug\n*F\n+ 1 MultiWidgetSelectionDelegate.kt\nandroidx/compose/foundation/text/selection/MultiWidgetSelectionDelegate\n*L\n36#1:367\n52#1:368\n59#1:369\n68#1:371\n59#1:370\n68#1:372\n87#1:373\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\u0008\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010(\u001a\u00020%2\u0006\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008(\u0010\'J\u0017\u0010)\u001a\u00020%2\u0006\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008)\u0010\'J\u0017\u0010+\u001a\u00020*2\u0006\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u000f\u0010-\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u0017\u0010/\u001a\u00020%2\u0006\u0010!\u001a\u00020 H\u0016\u00a2\u0006\u0004\u0008/\u0010\'R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008/\u00100\u001a\u0004\u00081\u00102R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u00103R\u001c\u0010\u0008\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u00103R\u0018\u00107\u001a\u000604j\u0002`58\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u00109R\u0016\u0010<\u001a\u00020 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u0010;R\u0018\u0010>\u001a\u00020 *\u00020\u00078BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00088\u0010=\u00a8\u0006?"
    }
    d2 = {
        "Landroidx/compose/foundation/text/selection/y;",
        "Landroidx/compose/foundation/text/selection/t0;",
        "",
        "selectableId",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/layout/j0;",
        "coordinatesCallback",
        "Landroidx/compose/ui/text/m4;",
        "layoutResultCallback",
        "<init>",
        "(JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/foundation/text/selection/g2;",
        "builder",
        "",
        "m",
        "(Landroidx/compose/foundation/text/selection/g2;)V",
        "Landroidx/compose/foundation/text/selection/w0;",
        "l",
        "()Landroidx/compose/foundation/text/selection/w0;",
        "selection",
        "",
        "isStartHandle",
        "Lo0/g;",
        "h",
        "(Landroidx/compose/foundation/text/selection/w0;Z)J",
        "O",
        "()Landroidx/compose/ui/layout/j0;",
        "g",
        "()Landroidx/compose/ui/text/m4;",
        "Landroidx/compose/ui/text/f;",
        "b",
        "()Landroidx/compose/ui/text/f;",
        "",
        "offset",
        "Lo0/j;",
        "f",
        "(I)Lo0/j;",
        "",
        "c",
        "(I)F",
        "d",
        "j",
        "Landroidx/compose/ui/text/t4;",
        "n",
        "(I)J",
        "i",
        "()I",
        "a",
        "J",
        "k",
        "()J",
        "Lkotlin/jvm/functions/Function0;",
        "",
        "Landroidx/compose/foundation/platform/SynchronizedObject;",
        "Ljava/lang/Object;",
        "lock",
        "e",
        "Landroidx/compose/ui/text/m4;",
        "_previousTextLayoutResult",
        "I",
        "_previousLastVisibleOffset",
        "(Landroidx/compose/ui/text/m4;)I",
        "lastVisibleOffset",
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
        "SMAP\nMultiWidgetSelectionDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiWidgetSelectionDelegate.kt\nandroidx/compose/foundation/text/selection/MultiWidgetSelectionDelegate\n+ 2 Synchronization.android.kt\nandroidx/compose/foundation/platform/Synchronization_androidKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,366:1\n26#2:367\n32#2:368\n59#3:369\n59#3:371\n90#4:370\n90#4:372\n278#5:373\n*S KotlinDebug\n*F\n+ 1 MultiWidgetSelectionDelegate.kt\nandroidx/compose/foundation/text/selection/MultiWidgetSelectionDelegate\n*L\n36#1:367\n52#1:368\n59#1:369\n68#1:371\n59#1:370\n68#1:372\n87#1:373\n*E\n"
    }
.end annotation


# static fields
.field public static final g:I = 0x8


# instance fields
.field private final a:J

.field private final b:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/layout/j0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/text/m4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/compose/ui/text/m4;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/j0;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/text/m4;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/foundation/text/selection/y;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/foundation/text/selection/y;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p4, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-object p0, p0, Landroidx/compose/foundation/text/selection/y;->d:Ljava/lang/Object;

    .line 12
    const/4 p1, -0x1

    .line 13
    iput p1, p0, Landroidx/compose/foundation/text/selection/y;->f:I

    .line 15
    return-void
.end method

.method private final e(Landroidx/compose/ui/text/m4;)I
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->d:Ljava/lang/Object;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/y;->e:Landroidx/compose/ui/text/m4;

    .line 6
    if-eq v1, p1, :cond_5

    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->f()Z

    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v1, :cond_3

    .line 15
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->x()Landroidx/compose/ui/text/g0;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v1}, Landroidx/compose/ui/text/g0;->i()Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->C()J

    .line 29
    move-result-wide v3

    .line 30
    const-wide v5, 0xffffffffL

    .line 35
    and-long/2addr v3, v5

    .line 36
    long-to-int v1, v3

    .line 37
    int-to-float v1, v1

    .line 38
    invoke-virtual {p1, v1}, Landroidx/compose/ui/text/m4;->s(F)I

    .line 41
    move-result v1

    .line 42
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->o()I

    .line 45
    move-result v3

    .line 46
    sub-int/2addr v3, v2

    .line 47
    if-le v1, v3, :cond_1

    .line 49
    move v1, v3

    .line 50
    :cond_1
    :goto_0
    if-ltz v1, :cond_2

    .line 52
    invoke-virtual {p1, v1}, Landroidx/compose/ui/text/m4;->w(I)F

    .line 55
    move-result v3

    .line 56
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->C()J

    .line 59
    move-result-wide v7

    .line 60
    and-long/2addr v7, v5

    .line 61
    long-to-int v4, v7

    .line 62
    int-to-float v4, v4

    .line 63
    cmpl-float v3, v3, v4

    .line 65
    if-ltz v3, :cond_2

    .line 67
    add-int/lit8 v1, v1, -0x1

    .line 69
    goto :goto_0

    .line 70
    :catchall_0
    move-exception p1

    .line 71
    goto :goto_3

    .line 72
    :cond_2
    if-gez v1, :cond_4

    .line 74
    const/4 v1, 0x0

    .line 75
    goto :goto_2

    .line 76
    :cond_3
    :goto_1
    invoke-virtual {p1}, Landroidx/compose/ui/text/m4;->o()I

    .line 79
    move-result v1

    .line 80
    sub-int/2addr v1, v2

    .line 81
    :cond_4
    :goto_2
    invoke-virtual {p1, v1, v2}, Landroidx/compose/ui/text/m4;->p(IZ)I

    .line 84
    move-result v1

    .line 85
    iput v1, p0, Landroidx/compose/foundation/text/selection/y;->f:I

    .line 87
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/y;->e:Landroidx/compose/ui/text/m4;

    .line 89
    :cond_5
    iget p1, p0, Landroidx/compose/foundation/text/selection/y;->f:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 91
    monitor-exit v0

    .line 92
    return p1

    .line 93
    :goto_3
    monitor-exit v0

    .line 94
    throw p1
.end method


# virtual methods
.method public O()Landroidx/compose/ui/layout/j0;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->b:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/layout/j0;

    .line 9
    if-eqz v0, :cond_1

    .line 11
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-object v0

    .line 19
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 20
    return-object v0
.end method

.method public a(I)F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/m4;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/q8;->b(Landroidx/compose/ui/text/m4;I)F

    .line 14
    move-result p1

    .line 15
    return p1

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1
.end method

.method public b()Landroidx/compose/ui/text/f;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/m4;

    .line 9
    if-nez v0, :cond_0

    .line 11
    new-instance v0, Landroidx/compose/ui/text/f;

    .line 13
    const-string v1, ""

    .line 15
    const/4 v2, 0x2

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-direct {v0, v1, v3, v2, v3}, Landroidx/compose/ui/text/f;-><init>(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 20
    return-object v0

    .line 21
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public c(I)F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/m4;

    .line 9
    const/high16 v1, -0x40800000    # -1.0f

    .line 11
    if-nez v0, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 17
    move-result p1

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/m4;->o()I

    .line 21
    move-result v2

    .line 22
    if-lt p1, v2, :cond_1

    .line 24
    return v1

    .line 25
    :cond_1
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->t(I)F

    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public d(I)F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/m4;

    .line 9
    const/high16 v1, -0x40800000    # -1.0f

    .line 11
    if-nez v0, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 17
    move-result p1

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/m4;->o()I

    .line 21
    move-result v2

    .line 22
    if-lt p1, v2, :cond_1

    .line 24
    return v1

    .line 25
    :cond_1
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->u(I)F

    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public f(I)Lo0/j;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/m4;

    .line 9
    if-nez v0, :cond_0

    .line 11
    sget-object p1, Lo0/j;->e:Lo0/j$a;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 19
    move-result-object p1

    .line 20
    return-object p1

    .line 21
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, Landroidx/compose/ui/text/f;->length()I

    .line 32
    move-result v1

    .line 33
    const/4 v2, 0x1

    .line 34
    if-ge v1, v2, :cond_1

    .line 36
    sget-object p1, Lo0/j;->e:Lo0/j$a;

    .line 38
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    invoke-static {}, Lo0/j;->a()Lo0/j;

    .line 44
    move-result-object p1

    .line 45
    return-object p1

    .line 46
    :cond_1
    const/4 v3, 0x0

    .line 47
    sub-int/2addr v1, v2

    .line 48
    invoke-static {p1, v3, v1}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 51
    move-result p1

    .line 52
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->d(I)Lo0/j;

    .line 55
    move-result-object p1

    .line 56
    return-object p1
.end method

.method public g()Landroidx/compose/ui/text/m4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/m4;

    .line 9
    return-object v0
.end method

.method public h(Landroidx/compose/foundation/text/selection/w0;Z)J
    .locals 4
    .param p1    # Landroidx/compose/foundation/text/selection/w0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 10
    move-result-wide v0

    .line 11
    iget-wide v2, p0, Landroidx/compose/foundation/text/selection/y;->a:J

    .line 13
    cmp-long v0, v0, v2

    .line 15
    if-nez v0, :cond_1

    .line 17
    :cond_0
    if-nez p2, :cond_2

    .line 19
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 26
    move-result-wide v0

    .line 27
    iget-wide v2, p0, Landroidx/compose/foundation/text/selection/y;->a:J

    .line 29
    cmp-long v0, v0, v2

    .line 31
    if-eqz v0, :cond_2

    .line 33
    :cond_1
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Lo0/g;->b()J

    .line 41
    move-result-wide p1

    .line 42
    return-wide p1

    .line 43
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/y;->O()Landroidx/compose/ui/layout/j0;

    .line 46
    move-result-object v0

    .line 47
    if-nez v0, :cond_3

    .line 49
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 51
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Lo0/g;->b()J

    .line 57
    move-result-wide p1

    .line 58
    return-wide p1

    .line 59
    :cond_3
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 61
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Landroidx/compose/ui/text/m4;

    .line 67
    if-nez v0, :cond_4

    .line 69
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    invoke-static {}, Lo0/g;->b()J

    .line 77
    move-result-wide p1

    .line 78
    return-wide p1

    .line 79
    :cond_4
    if-eqz p2, :cond_5

    .line 81
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 84
    move-result-object v1

    .line 85
    :goto_0
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 88
    move-result v1

    .line 89
    goto :goto_1

    .line 90
    :cond_5
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 93
    move-result-object v1

    .line 94
    goto :goto_0

    .line 95
    :goto_1
    const/4 v2, 0x0

    .line 96
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/selection/y;->e(Landroidx/compose/ui/text/m4;)I

    .line 99
    move-result v3

    .line 100
    invoke-static {v1, v2, v3}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 103
    move-result v1

    .line 104
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0;->g()Z

    .line 107
    move-result p1

    .line 108
    invoke-static {v0, v1, p2, p1}, Landroidx/compose/foundation/text/selection/y5;->b(Landroidx/compose/ui/text/m4;IZZ)J

    .line 111
    move-result-wide p1

    .line 112
    return-wide p1
.end method

.method public i()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/m4;

    .line 9
    if-nez v0, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/selection/y;->e(Landroidx/compose/ui/text/m4;)I

    .line 16
    move-result v0

    .line 17
    return v0
.end method

.method public j(I)F
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/m4;

    .line 9
    const/high16 v1, -0x40800000    # -1.0f

    .line 11
    if-nez v0, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 17
    move-result p1

    .line 18
    invoke-virtual {v0}, Landroidx/compose/ui/text/m4;->o()I

    .line 21
    move-result v2

    .line 22
    if-lt p1, v2, :cond_1

    .line 24
    return v1

    .line 25
    :cond_1
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->w(I)F

    .line 28
    move-result v1

    .line 29
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->n(I)F

    .line 32
    move-result p1

    .line 33
    sub-float/2addr p1, v1

    .line 34
    const/4 v0, 0x2

    .line 35
    int-to-float v0, v0

    .line 36
    div-float/2addr p1, v0

    .line 37
    add-float/2addr p1, v1

    .line 38
    return p1
.end method

.method public k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/selection/y;->a:J

    .line 3
    return-wide v0
.end method

.method public l()Landroidx/compose/foundation/text/selection/w0;
    .locals 8
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/m4;

    .line 9
    if-nez v0, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return-object v0

    .line 13
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Landroidx/compose/ui/text/f;->length()I

    .line 24
    move-result v1

    .line 25
    new-instance v2, Landroidx/compose/foundation/text/selection/w0;

    .line 27
    new-instance v3, Landroidx/compose/foundation/text/selection/w0$a;

    .line 29
    const/4 v4, 0x0

    .line 30
    invoke-virtual {v0, v4}, Landroidx/compose/ui/text/m4;->c(I)Landroidx/compose/ui/text/style/k;

    .line 33
    move-result-object v5

    .line 34
    iget-wide v6, p0, Landroidx/compose/foundation/text/selection/y;->a:J

    .line 36
    invoke-direct {v3, v5, v4, v6, v7}, Landroidx/compose/foundation/text/selection/w0$a;-><init>(Landroidx/compose/ui/text/style/k;IJ)V

    .line 39
    new-instance v5, Landroidx/compose/foundation/text/selection/w0$a;

    .line 41
    add-int/lit8 v6, v1, -0x1

    .line 43
    invoke-static {v6, v4}, Ljava/lang/Math;->max(II)I

    .line 46
    move-result v6

    .line 47
    invoke-virtual {v0, v6}, Landroidx/compose/ui/text/m4;->c(I)Landroidx/compose/ui/text/style/k;

    .line 50
    move-result-object v0

    .line 51
    iget-wide v6, p0, Landroidx/compose/foundation/text/selection/y;->a:J

    .line 53
    invoke-direct {v5, v0, v1, v6, v7}, Landroidx/compose/foundation/text/selection/w0$a;-><init>(Landroidx/compose/ui/text/style/k;IJ)V

    .line 56
    invoke-direct {v2, v3, v5, v4}, Landroidx/compose/foundation/text/selection/w0;-><init>(Landroidx/compose/foundation/text/selection/w0$a;Landroidx/compose/foundation/text/selection/w0$a;Z)V

    .line 59
    return-object v2
.end method

.method public m(Landroidx/compose/foundation/text/selection/g2;)V
    .locals 10
    .param p1    # Landroidx/compose/foundation/text/selection/g2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/y;->O()Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 13
    move-result-object v1

    .line 14
    move-object v3, v1

    .line 15
    check-cast v3, Landroidx/compose/ui/text/m4;

    .line 17
    if-nez v3, :cond_1

    .line 19
    :goto_0
    return-void

    .line 20
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/g2;->c()Landroidx/compose/ui/layout/j0;

    .line 23
    move-result-object v1

    .line 24
    sget-object v2, Lo0/g;->b:Lo0/g$a;

    .line 26
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    invoke-static {}, Lo0/g;->c()J

    .line 32
    move-result-wide v4

    .line 33
    invoke-interface {v1, v0, v4, v5}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 36
    move-result-wide v0

    .line 37
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/g2;->d()J

    .line 40
    move-result-wide v4

    .line 41
    invoke-static {v4, v5, v0, v1}, Lo0/g;->v(JJ)J

    .line 44
    move-result-wide v4

    .line 45
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/g2;->e()J

    .line 48
    move-result-wide v6

    .line 49
    const-wide v8, 0x7fffffff7fffffffL

    .line 54
    and-long/2addr v6, v8

    .line 55
    const-wide v8, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 60
    cmp-long v6, v6, v8

    .line 62
    if-nez v6, :cond_2

    .line 64
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    invoke-static {}, Lo0/g;->b()J

    .line 70
    move-result-wide v0

    .line 71
    :goto_1
    move-wide v6, v0

    .line 72
    goto :goto_2

    .line 73
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/g2;->e()J

    .line 76
    move-result-wide v6

    .line 77
    invoke-static {v6, v7, v0, v1}, Lo0/g;->v(JJ)J

    .line 80
    move-result-wide v0

    .line 81
    goto :goto_1

    .line 82
    :goto_2
    iget-wide v8, p0, Landroidx/compose/foundation/text/selection/y;->a:J

    .line 84
    move-object v2, p1

    .line 85
    invoke-static/range {v2 .. v9}, Landroidx/compose/foundation/text/selection/z;->a(Landroidx/compose/foundation/text/selection/g2;Landroidx/compose/ui/text/m4;JJJ)V

    .line 88
    return-void
.end method

.method public n(I)J
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y;->c:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/ui/text/m4;

    .line 9
    if-nez v0, :cond_0

    .line 11
    sget-object p1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 19
    move-result-wide v0

    .line 20
    return-wide v0

    .line 21
    :cond_0
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/selection/y;->e(Landroidx/compose/ui/text/m4;)I

    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x1

    .line 26
    if-ge v1, v2, :cond_1

    .line 28
    sget-object p1, Landroidx/compose/ui/text/t4;->b:Landroidx/compose/ui/text/t4$a;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Landroidx/compose/ui/text/t4;->a()J

    .line 36
    move-result-wide v0

    .line 37
    return-wide v0

    .line 38
    :cond_1
    const/4 v3, 0x0

    .line 39
    sub-int/2addr v1, v2

    .line 40
    invoke-static {p1, v3, v1}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 43
    move-result p1

    .line 44
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 47
    move-result p1

    .line 48
    invoke-virtual {v0, p1}, Landroidx/compose/ui/text/m4;->v(I)I

    .line 51
    move-result v1

    .line 52
    invoke-virtual {v0, p1, v2}, Landroidx/compose/ui/text/m4;->p(IZ)I

    .line 55
    move-result p1

    .line 56
    invoke-static {v1, p1}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 59
    move-result-wide v0

    .line 60
    return-wide v0
.end method
