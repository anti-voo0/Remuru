.class public final Lt0/b;
.super Ljava/lang/Object;
.source "PlatformVelocityTracker.kt"

# interfaces
.implements Lt0/d;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPlatformVelocityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformVelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/DefaultVelocityTracker\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,170:1\n65#2:171\n69#2:174\n60#3:172\n70#3:175\n23#4:173\n23#4:176\n57#5,4:177\n35#6,5:181\n35#6,5:186\n*S KotlinDebug\n*F\n+ 1 PlatformVelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/DefaultVelocityTracker\n*L\n75#1:171\n76#1:174\n75#1:172\n76#1:175\n75#1:173\n76#1:176\n80#1:177,4\n116#1:181,5\n154#1:186,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00082\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0003R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u001bR\"\u0010#\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"R\"\u0010&\u001a\u00020\u000c8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u0010\u001e\u001a\u0004\u0008$\u0010 \"\u0004\u0008%\u0010\"\u00a8\u0006\'"
    }
    d2 = {
        "Lt0/b;",
        "Lt0/d;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/input/pointer/f0;",
        "event",
        "Lo0/g;",
        "offset",
        "",
        "e",
        "(Landroidx/compose/ui/input/pointer/f0;J)V",
        "f",
        "",
        "timeMillis",
        "position",
        "b",
        "(JJ)V",
        "Landroidx/compose/ui/unit/d0;",
        "maximumVelocity",
        "a",
        "(J)J",
        "c",
        "d",
        "Lt0/g$a;",
        "Lt0/g$a;",
        "strategy",
        "Lt0/g;",
        "Lt0/g;",
        "xVelocityTracker",
        "yVelocityTracker",
        "J",
        "g",
        "()J",
        "i",
        "(J)V",
        "currentPointerPositionAccumulator",
        "h",
        "j",
        "lastMoveEventTimeStamp",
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
        "SMAP\nPlatformVelocityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformVelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/DefaultVelocityTracker\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,170:1\n65#2:171\n69#2:174\n60#3:172\n70#3:175\n23#4:173\n23#4:176\n57#5,4:177\n35#6,5:181\n35#6,5:186\n*S KotlinDebug\n*F\n+ 1 PlatformVelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/DefaultVelocityTracker\n*L\n75#1:171\n76#1:174\n75#1:172\n76#1:175\n75#1:173\n76#1:176\n80#1:177,4\n116#1:181,5\n154#1:186,5\n*E\n"
    }
.end annotation


# static fields
.field public static final f:I = 0x8


# instance fields
.field private final a:Lt0/g$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lt0/g;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lt0/g;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:J

.field private e:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, Lt0/g$a;->Lsq2:Lt0/g$a;

    .line 6
    iput-object v0, p0, Lt0/b;->a:Lt0/g$a;

    .line 8
    new-instance v1, Lt0/g;

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    invoke-direct {v1, v2, v0, v3, v4}, Lt0/g;-><init>(ZLt0/g$a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    iput-object v1, p0, Lt0/b;->b:Lt0/g;

    .line 18
    new-instance v1, Lt0/g;

    .line 20
    invoke-direct {v1, v2, v0, v3, v4}, Lt0/g;-><init>(ZLt0/g$a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 23
    iput-object v1, p0, Lt0/b;->c:Lt0/g;

    .line 25
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Lo0/g;->c()J

    .line 33
    move-result-wide v0

    .line 34
    iput-wide v0, p0, Lt0/b;->d:J

    .line 36
    return-void
.end method

.method private final e(Landroidx/compose/ui/input/pointer/f0;J)V
    .locals 10

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/t;->c(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 10
    move-result-wide v0

    .line 11
    iput-wide v0, p0, Lt0/b;->d:J

    .line 13
    invoke-virtual {p0}, Lt0/b;->d()V

    .line 16
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->B()J

    .line 19
    move-result-wide v0

    .line 20
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 23
    move-result-object v2

    .line 24
    move-object v3, v2

    .line 25
    check-cast v3, Ljava/util/Collection;

    .line 27
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 30
    move-result v3

    .line 31
    const/4 v4, 0x0

    .line 32
    :goto_0
    if-ge v4, v3, :cond_1

    .line 34
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    move-result-object v5

    .line 38
    check-cast v5, Landroidx/compose/ui/input/pointer/e;

    .line 40
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/e;->c()J

    .line 43
    move-result-wide v6

    .line 44
    invoke-static {v6, v7, v0, v1}, Lo0/g;->v(JJ)J

    .line 47
    move-result-wide v0

    .line 48
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/e;->c()J

    .line 51
    move-result-wide v6

    .line 52
    iget-wide v8, p0, Lt0/b;->d:J

    .line 54
    invoke-static {v8, v9, v0, v1}, Lo0/g;->w(JJ)J

    .line 57
    move-result-wide v0

    .line 58
    iput-wide v0, p0, Lt0/b;->d:J

    .line 60
    invoke-virtual {v5}, Landroidx/compose/ui/input/pointer/e;->e()J

    .line 63
    move-result-wide v0

    .line 64
    iget-wide v8, p0, Lt0/b;->d:J

    .line 66
    invoke-static {v8, v9, p2, p3}, Lo0/g;->w(JJ)J

    .line 69
    move-result-wide v8

    .line 70
    invoke-virtual {p0, v0, v1, v8, v9}, Lt0/b;->b(JJ)V

    .line 73
    add-int/lit8 v4, v4, 0x1

    .line 75
    move-wide v0, v6

    .line 76
    goto :goto_0

    .line 77
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 80
    move-result-wide v2

    .line 81
    invoke-static {v2, v3, v0, v1}, Lo0/g;->v(JJ)J

    .line 84
    move-result-wide v0

    .line 85
    iget-wide v2, p0, Lt0/b;->d:J

    .line 87
    invoke-static {v2, v3, v0, v1}, Lo0/g;->w(JJ)J

    .line 90
    move-result-wide v0

    .line 91
    iput-wide v0, p0, Lt0/b;->d:J

    .line 93
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 96
    move-result-wide v0

    .line 97
    iget-wide v2, p0, Lt0/b;->d:J

    .line 99
    invoke-static {v2, v3, p2, p3}, Lo0/g;->w(JJ)J

    .line 102
    move-result-wide p1

    .line 103
    invoke-virtual {p0, v0, v1, p1, p2}, Lt0/b;->b(JJ)V

    .line 106
    return-void
.end method

.method private final f(Landroidx/compose/ui/input/pointer/f0;J)V
    .locals 8

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/t;->c(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Lt0/b;->d()V

    .line 10
    :cond_0
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/t;->e(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_2

    .line 16
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 19
    move-result-object v0

    .line 20
    move-object v1, v0

    .line 21
    check-cast v1, Ljava/util/Collection;

    .line 23
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x0

    .line 28
    :goto_0
    if-ge v2, v1, :cond_1

    .line 30
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Landroidx/compose/ui/input/pointer/e;

    .line 36
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/e;->e()J

    .line 39
    move-result-wide v4

    .line 40
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/e;->a()J

    .line 43
    move-result-wide v6

    .line 44
    invoke-static {v6, v7, p2, p3}, Lo0/g;->w(JJ)J

    .line 47
    move-result-wide v6

    .line 48
    invoke-virtual {p0, v4, v5, v6, v7}, Lt0/b;->b(JJ)V

    .line 51
    add-int/lit8 v2, v2, 0x1

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 57
    move-result-wide v0

    .line 58
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->v()J

    .line 61
    move-result-wide v2

    .line 62
    invoke-static {v2, v3, p2, p3}, Lo0/g;->w(JJ)J

    .line 65
    move-result-wide p2

    .line 66
    invoke-virtual {p0, v0, v1, p2, p3}, Lt0/b;->b(JJ)V

    .line 69
    :cond_2
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/t;->e(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 72
    move-result p2

    .line 73
    if-eqz p2, :cond_3

    .line 75
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 78
    move-result-wide p2

    .line 79
    iget-wide v0, p0, Lt0/b;->e:J

    .line 81
    sub-long/2addr p2, v0

    .line 82
    const-wide/16 v0, 0x28

    .line 84
    cmp-long p2, p2, v0

    .line 86
    if-lez p2, :cond_3

    .line 88
    invoke-virtual {p0}, Lt0/b;->d()V

    .line 91
    :cond_3
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 94
    move-result-wide p1

    .line 95
    iput-wide p1, p0, Lt0/b;->e:J

    .line 97
    return-void
.end method


# virtual methods
.method public a(J)J
    .locals 2

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->l(J)F

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpl-float v0, v0, v1

    .line 8
    if-lez v0, :cond_0

    .line 10
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 13
    move-result v0

    .line 14
    cmpl-float v0, v0, v1

    .line 16
    if-lez v0, :cond_0

    .line 18
    const/4 v0, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    :goto_0
    if-nez v0, :cond_1

    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 25
    const-string v1, "maximumVelocity should be a positive value. You specified="

    .line 27
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->t(J)Ljava/lang/String;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 44
    :cond_1
    iget-object v0, p0, Lt0/b;->b:Lt0/g;

    .line 46
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->l(J)F

    .line 49
    move-result v1

    .line 50
    invoke-virtual {v0, v1}, Lt0/g;->d(F)F

    .line 53
    move-result v0

    .line 54
    iget-object v1, p0, Lt0/b;->c:Lt0/g;

    .line 56
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 59
    move-result p1

    .line 60
    invoke-virtual {v1, p1}, Lt0/g;->d(F)F

    .line 63
    move-result p1

    .line 64
    invoke-static {v0, p1}, Landroidx/compose/ui/unit/e0;->a(FF)J

    .line 67
    move-result-wide p1

    .line 68
    return-wide p1
.end method

.method public b(JJ)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lt0/b;->b:Lt0/g;

    .line 3
    const/16 v1, 0x20

    .line 5
    shr-long v1, p3, v1

    .line 7
    long-to-int v1, v1

    .line 8
    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 11
    move-result v1

    .line 12
    invoke-virtual {v0, p1, p2, v1}, Lt0/g;->a(JF)V

    .line 15
    iget-object v0, p0, Lt0/b;->c:Lt0/g;

    .line 17
    const-wide v1, 0xffffffffL

    .line 22
    and-long/2addr p3, v1

    .line 23
    long-to-int p3, p3

    .line 24
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    move-result p3

    .line 28
    invoke-virtual {v0, p1, p2, p3}, Lt0/g;->a(JF)V

    .line 31
    return-void
.end method

.method public c(Landroidx/compose/ui/input/pointer/f0;J)V
    .locals 1
    .param p1    # Landroidx/compose/ui/input/pointer/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {}, Lt0/i;->i()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-direct {p0, p1, p2, p3}, Lt0/b;->f(Landroidx/compose/ui/input/pointer/f0;J)V

    .line 10
    return-void

    .line 11
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lt0/b;->e(Landroidx/compose/ui/input/pointer/f0;J)V

    .line 14
    return-void
.end method

.method public d()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lt0/b;->b:Lt0/g;

    .line 3
    invoke-virtual {v0}, Lt0/g;->f()V

    .line 6
    iget-object v0, p0, Lt0/b;->c:Lt0/g;

    .line 8
    invoke-virtual {v0}, Lt0/g;->f()V

    .line 11
    const-wide/16 v0, 0x0

    .line 13
    iput-wide v0, p0, Lt0/b;->e:J

    .line 15
    return-void
.end method

.method public final g()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lt0/b;->d:J

    .line 3
    return-wide v0
.end method

.method public final h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lt0/b;->e:J

    .line 3
    return-wide v0
.end method

.method public final i(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Lt0/b;->d:J

    .line 3
    return-void
.end method

.method public final j(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Lt0/b;->e:J

    .line 3
    return-void
.end method
