.class public final Landroidx/compose/animation/core/c2;
.super Ljava/lang/Object;
.source "PathEasing.kt"

# interfaces
.implements Landroidx/compose/animation/core/l0;


# annotations
.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPathEasing.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathEasing.kt\nandroidx/compose/animation/core/PathEasing\n+ 2 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 3 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n+ 4 PackingHelpers.jvm.kt\nandroidx/collection/internal/PackingHelpers_jvmKt\n*L\n1#1,116:1\n64#2,4:117\n53#2,4:121\n34#2,4:125\n34#2,4:132\n51#3:129\n55#3:131\n22#4:130\n*S KotlinDebug\n*F\n+ 1 PathEasing.kt\nandroidx/compose/animation/core/PathEasing\n*L\n69#1:117,4\n74#1:121,4\n96#1:125,4\n109#1:132,4\n104#1:129\n104#1:131\n104#1:130\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\rR\u001c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/animation/core/c2;",
        "Landroidx/compose/animation/core/l0;",
        "Landroidx/compose/ui/graphics/d4;",
        "path",
        "<init>",
        "(Landroidx/compose/ui/graphics/d4;)V",
        "",
        "b",
        "()V",
        "",
        "fraction",
        "a",
        "(F)F",
        "Landroidx/compose/ui/graphics/d4;",
        "Landroidx/compose/ui/graphics/r3;",
        "Landroidx/compose/ui/graphics/o4;",
        "Landroidx/compose/ui/graphics/r3;",
        "intervals",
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
        "SMAP\nPathEasing.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathEasing.kt\nandroidx/compose/animation/core/PathEasing\n+ 2 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 3 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n+ 4 PackingHelpers.jvm.kt\nandroidx/collection/internal/PackingHelpers_jvmKt\n*L\n1#1,116:1\n64#2,4:117\n53#2,4:121\n34#2,4:125\n34#2,4:132\n51#3:129\n55#3:131\n22#4:130\n*S KotlinDebug\n*F\n+ 1 PathEasing.kt\nandroidx/compose/animation/core/PathEasing\n*L\n69#1:117,4\n74#1:121,4\n96#1:125,4\n109#1:132,4\n104#1:129\n104#1:131\n104#1:130\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I


# instance fields
.field private final a:Landroidx/compose/ui/graphics/d4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Landroidx/compose/ui/graphics/r3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/ui/graphics/r3<",
            "Landroidx/compose/ui/graphics/o4;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/graphics/d4;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/core/c2;->a:Landroidx/compose/ui/graphics/d4;

    .line 6
    return-void
.end method

.method private final b()V
    .locals 9

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    new-array v0, v0, [F

    .line 4
    new-instance v1, Landroidx/compose/ui/graphics/r3;

    .line 6
    invoke-direct {v1}, Landroidx/compose/ui/graphics/r3;-><init>()V

    .line 9
    iget-object v2, p0, Landroidx/compose/animation/core/c2;->a:Landroidx/compose/ui/graphics/d4;

    .line 11
    sget-object v3, Landroidx/compose/ui/graphics/j4$a;->AsQuadratics:Landroidx/compose/ui/graphics/j4$a;

    .line 13
    const v4, 0x3951b717    # 2.0E-4f

    .line 16
    invoke-interface {v2, v3, v4}, Landroidx/compose/ui/graphics/d4;->M(Landroidx/compose/ui/graphics/j4$a;F)Landroidx/compose/ui/graphics/j4;

    .line 19
    move-result-object v2

    .line 20
    :cond_0
    :goto_0
    invoke-interface {v2}, Landroidx/compose/ui/graphics/j4;->hasNext()Z

    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_2

    .line 26
    invoke-interface {v2}, Landroidx/compose/ui/graphics/j4;->next()Landroidx/compose/ui/graphics/o4;

    .line 29
    move-result-object v3

    .line 30
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/o4;->b()Landroidx/compose/ui/graphics/o4$a;

    .line 33
    move-result-object v4

    .line 34
    sget-object v5, Landroidx/compose/ui/graphics/o4$a;->Close:Landroidx/compose/ui/graphics/o4$a;

    .line 36
    if-eq v4, v5, :cond_1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const-string v4, "The path cannot contain a close() command."

    .line 41
    invoke-static {v4}, Landroidx/compose/animation/core/d2;->d(Ljava/lang/String;)V

    .line 44
    :goto_1
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/o4;->b()Landroidx/compose/ui/graphics/o4$a;

    .line 47
    move-result-object v4

    .line 48
    sget-object v5, Landroidx/compose/ui/graphics/o4$a;->Move:Landroidx/compose/ui/graphics/o4$a;

    .line 50
    if-eq v4, v5, :cond_0

    .line 52
    invoke-virtual {v3}, Landroidx/compose/ui/graphics/o4;->b()Landroidx/compose/ui/graphics/o4$a;

    .line 55
    move-result-object v4

    .line 56
    sget-object v5, Landroidx/compose/ui/graphics/o4$a;->Done:Landroidx/compose/ui/graphics/o4$a;

    .line 58
    if-eq v4, v5, :cond_0

    .line 60
    const/4 v4, 0x4

    .line 61
    const/4 v5, 0x0

    .line 62
    const/4 v6, 0x0

    .line 63
    invoke-static {v3, v0, v6, v4, v5}, Landroidx/compose/ui/graphics/m1;->h(Landroidx/compose/ui/graphics/o4;[FIILjava/lang/Object;)J

    .line 66
    move-result-wide v4

    .line 67
    const/16 v6, 0x20

    .line 69
    shr-long v6, v4, v6

    .line 71
    long-to-int v6, v6

    .line 72
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 75
    move-result v6

    .line 76
    const-wide v7, 0xffffffffL

    .line 81
    and-long/2addr v4, v7

    .line 82
    long-to-int v4, v4

    .line 83
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 86
    move-result v4

    .line 87
    invoke-virtual {v1, v6, v4, v3}, Landroidx/compose/ui/graphics/r3;->a(FFLjava/lang/Object;)V

    .line 90
    goto :goto_0

    .line 91
    :cond_2
    const/4 v0, 0x0

    .line 92
    invoke-virtual {v1, v0}, Landroidx/compose/ui/graphics/r3;->c(F)Z

    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_3

    .line 98
    const/high16 v0, 0x3f800000    # 1.0f

    .line 100
    invoke-virtual {v1, v0}, Landroidx/compose/ui/graphics/r3;->c(F)Z

    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_3

    .line 106
    goto :goto_2

    .line 107
    :cond_3
    const-string v0, "The easing path must start at 0.0f and end at 1.0f."

    .line 109
    invoke-static {v0}, Landroidx/compose/animation/core/d2;->d(Ljava/lang/String;)V

    .line 112
    :goto_2
    iput-object v1, p0, Landroidx/compose/animation/core/c2;->b:Landroidx/compose/ui/graphics/r3;

    .line 114
    return-void
.end method


# virtual methods
.method public a(F)F
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p1, v0

    .line 4
    if-gtz v1, :cond_0

    .line 6
    return v0

    .line 7
    :cond_0
    const/high16 v1, 0x3f800000    # 1.0f

    .line 9
    cmpl-float v2, p1, v1

    .line 11
    if-ltz v2, :cond_1

    .line 13
    return v1

    .line 14
    :cond_1
    iget-object v1, p0, Landroidx/compose/animation/core/c2;->b:Landroidx/compose/ui/graphics/r3;

    .line 16
    if-nez v1, :cond_2

    .line 18
    invoke-direct {p0}, Landroidx/compose/animation/core/c2;->b()V

    .line 21
    :cond_2
    iget-object v1, p0, Landroidx/compose/animation/core/c2;->b:Landroidx/compose/ui/graphics/r3;

    .line 23
    const/4 v2, 0x0

    .line 24
    if-eqz v1, :cond_5

    .line 26
    const/4 v3, 0x2

    .line 27
    invoke-static {v1, p1, v0, v3, v2}, Landroidx/compose/ui/graphics/r3;->g(Landroidx/compose/ui/graphics/r3;FFILjava/lang/Object;)Landroidx/compose/ui/graphics/q3;

    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/q3;->b()Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_4

    .line 37
    check-cast v0, Landroidx/compose/ui/graphics/o4;

    .line 39
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/m1;->y(Landroidx/compose/ui/graphics/o4;F)F

    .line 42
    move-result p1

    .line 43
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_3

    .line 49
    const-string v1, "The easing path is invalid. Make sure it does not contain NaN/Infinity values."

    .line 51
    invoke-static {v1}, Landroidx/compose/animation/core/d2;->e(Ljava/lang/String;)V

    .line 54
    :cond_3
    invoke-static {v0, p1}, Landroidx/compose/ui/graphics/m1;->s(Landroidx/compose/ui/graphics/o4;F)F

    .line 57
    move-result p1

    .line 58
    return p1

    .line 59
    :cond_4
    const-string p1, "The easing path is invalid. Make sure it is continuous on the x axis."

    .line 61
    invoke-static {p1}, Landroidx/compose/animation/core/d2;->f(Ljava/lang/String;)Ljava/lang/Void;

    .line 64
    new-instance p1, Lkotlin/KotlinNothingValueException;

    .line 66
    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 69
    throw p1

    .line 70
    :cond_5
    const-string p1, "intervals"

    .line 72
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->S(Ljava/lang/String;)V

    .line 75
    throw v2
.end method
